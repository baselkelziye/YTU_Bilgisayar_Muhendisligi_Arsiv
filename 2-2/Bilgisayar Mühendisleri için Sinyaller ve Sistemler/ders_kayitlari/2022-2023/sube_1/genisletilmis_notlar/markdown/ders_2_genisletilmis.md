# Ders 2 Genişletilmiş Notu: Ses ve Görüntü İşleme Uygulamaları: Gürültü Süzme ve Konvolüsyonla Filtreleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin amacı ve sistem bakışı
- 2. Gürültü süzme problemi
- 3. Sesin zaman ve frekans düzleminde incelenmesi
- 4. Beyaz Gauss gürültüsü eklemek
- 5. Frekans düzleminde filtreleme
- 6. Zamanda konvolüsyonla filtreleme: ortalama filtresi
- 7. Filter Designer ile FIR filtre tasarımı
- 8. Görüntü: iki boyutlu sinyal
- 9. İki boyutlu ortalama filtresi
- 10. Kenar bulma çekirdekleri
- 11. Delta ile konvolüsyon ve keskinleştirme
- 12. Konvolüsyonel sinir ağları
- Örnek Sorular

## 1. Dersin amacı ve sistem bakışı

Bu ders tamamen uygulamalıdır. Dönem boyunca görülen teorinin pratikte nerede durduğunu göstermek için MATLAB üzerinde iki temel uygulama yapılır: ses işlemede gürültü süzme ve görüntü işlemede filtreleme. Kayıt, Zoom üzerinden ekran paylaşımıyla yapılmıştır; anlatım Microsoft Whiteboard, MATLAB ve slaytlar üzerinden ilerler.

Başlangıç noktası, ders boyunca kullanılan blok diyagramdır (ekrandan, 00:15:00): giriş $x(t)$ bir $S$ sisteminden geçer ve çıkış $y(t)$ elde edilir. Genelde tek girişli, tek çıkışlı sistemler konuşulmuştur.

**Soru:** Sistemin davranışını en iyi ifade eden fonksiyon neydi? **Cevap:** Birim dürtü yanıtı $h(t)$. Bir sistemin ne yaptığı aslında $h(t)$'nin içine gömülüdür.

Örneğin $x(t)$ bizim sesimizse, öyle bir $h(t)$ seçilebilir ki çıkış $y(t)$ yankılı (echo eklenmiş) bir ses olur; bu, birinci ödevde yapılan şeydir. Aynı çerçeve başka amaçlar için de kullanılabilir. Bu dersin konusu gürültü süzmedir.

## 2. Gürültü süzme problemi

Problem bir senaryoyla anlatılır. Telefonun alt kısmında bir hoparlör ve hemen yanında bir mikrofon, kulak kısmında da bir hoparlör vardır. Kontrollü, sessiz bir odada konuşurken ses gürültüden etkilenmez. Ama örneğin bir fabrikada acil bir telefona cevap verdiğinizde sesinizin üstüne arka plan (ortam) gürültüsü eklenir. Karşı taraf bu gürültüyü duymak istemez, sizin sesinizin net gelmesini ister. Bu yüzden telefon bir **gürültü giderme (noise cancellation)** işlemi yapmalıdır; literatürde bu adla geçer.

Durum şu blok diyagramla gösterilir (ekrandan, 00:50:00):

```text
x(t) (temiz ses) ---> (+) ---> y_mic(t) ---> [ sistem, h(t) ] ---> y(t)
                       ^
                       |
                     n(t) (ortam gürültüsü)
```

Ortam gürültüsü sesin üstüne eklendiği için buna **toplamsal gürültü (additive noise)** denir. Mikrofondan alınan sinyal:

$$y_{mic}(t) = x(t) + n(t)$$

Bunu modellemenin bir yolu, hoparlörden ortama sabit bir ses basıp aynı anda mikrofondan dinlemektir. Örneğin (ekrandan, 00:50:00):

$$x(t) = 2\cos(2\pi\,10^3\,t), \qquad 0 \le t \le 3 \text{ s}$$

Mikrofondan duyulan, bu sabit sesin üstüne gürültünün eklenmiş halidir. İstenen, karşı tarafa gidecek sesin gürültüden arındırılmasıdır. Bunun için ses bir sisteme sokulur ve asıl soru bu sistemin $h$'sinin nasıl seçileceğidir.

Uygulamanın adımları tahtada şöyle yazılır (ekrandan, 00:50:00):

- (a) $x(t)$, $y_{mic}(t)$ ve $n(t)$'yi hem zamanda hem frekansta incele. Bu bir "düşünme aşaması"dır: sistemin bütün bileşenleri ayrı ayrı incelenir; giriş sesinin frekansları neler, gürültünün baskın olduğu bir frekans var mı, ona göre nasıl bir süzme yapılabilir?
- (b) Nasıl bir $h(t)$ seçilmeli?
- (c) Zamanda konvolüsyonla çözüm üretme.

Ortamda gerçek gürültü olmadığı (ve kendi sesiyle gürültü yapmak sesi karıştıracağı) için gürültü bilgisayarda rastgele sayılarla sentetik olarak üretilip eklenir. Gürültü $n(t) \sim \mathcal{N}(0,1)$ diye modellenir; tahtadaki çizimde bu, sıfır etrafında yaklaşık $\pm\sigma$ aralığında rastgele salınan bir sinyaldir (ekrandan, 00:50:00).

## 3. Sesin zaman ve frekans düzleminde incelenmesi

### 3.1 Sesi okumak, kırpmak ve çalmak

Bu kısımda kullanılan kod (ekrandan, 00:20:00 ve 00:30:00):

```matlab
clc; clear all;
%%
L = 200000;
[X, fs] = audioread('pno-cs.wav');
X = X(1:L,1);
sound(X,fs);
```

Herhangi bir ses dosyası `audioread` ile okunur. `audioread` ne ile kullanılırsa kullanılsın mutlaka bir `fs` de döndürür: sesin örneklendiği frekans (sampling frequency). Bu örnekte $f_s = 48000$ Hz'dir (ekrandan, 00:25:00, workspace). Ses dosyası çok uzunsa işlemler de uzun sürer; bu yüzden yalnız ilk 200000 örnek alınır.

Kırpma mantığı bir örnekle anlatılır: `c = rand(1,1000)` 0 ile 1 arasında değerler alan 1000 elemanlı rastgele bir vektör üretir. `c = c(1:10)` ile yalnız ilk 10 eleman alınıp tekrar `c`'ye atanabilir; workspace'te uzunluğun 1000'den 10'a düştüğü görülür.

### 3.2 Sesi çizmek

`plot(X)` ile ses çizilince arka planda çalan piyano sesi görülür.

**Soru:** Yatay eksen neyi gösteriyor? **Cevap:** Bir öğrenci "zaman" dedi; hoca, zamandan çok örnek indeksini gösterdiğini söyledi. Eksende $\times 10^5$ gibi bir ölçek çarpanı vardır.

Grafikten okunanlar:

- İlk yaklaşık 10000 örnek sıfırdır; kayıt sessiz bir beklemeyle başlar.
- Sonra şarkıya girilir; her notaya basıldığında farklı bir titreşim oluşur ve bu titreşim giderek azalır. Bir notanın etkisi bir anda kesilmez, zamana yayılır.

Yakınlaşınca (ekrandan, 00:25:00) dalganın 2-3 sinüsün toplamı gibi göründüğü, sağa doğru gidildikçe frekansının değiştiği (yeni notalara basıldığı) fark edilir. Fourier dönüşümünün yapmaya çalıştığı da tam budur: bir işareti sinüslerin toplamı şeklinde bulmak. Ama zaman düzleminde bakarak frekanslarla ilgili bilgi bulunamaz. Zaman düzlemi yalnız hangi noktalarda daha kuvvetli notaya basıldığı, bir notanın ne kadar sürede söndüğü, başta sessiz bir kısım olduğu gibi temel bilgiler verir.

**Soru:** Grafikte değerler neden negatife iniyor? **Cevap:** Ses sinyalleri sinüzoidal bileşenlerden oluşur ve her sinüsün pozitif ve negatif bir alternansı vardır; sinüsü sinüs yapan budur. Bir öğrencinin bunun Doppler'daki gibi yön bilgisi olup olmadığı sorusuna hoca hayır dedi: pozitif ve negatif kısım aynı frekansın parçasıdır.

### 3.3 FFT ile frekans düzlemi

Kod (ekrandan, 00:30:00 ve 00:45:00):

```matlab
Xf = fft(X);
f = (-L/2:L/2-1)*fs/L;
plot(f,abs(fftshift(Xf)));
xlim([-10000 10000]);
ylabel('|X(f)|');
xlabel('f');
title('Orjinal');
```

`fft` hızlı Fourier dönüşümüdür. Derste sürekli zamanda gördüğümüz Fourier dönüşümünü ayrık zamanda yapar, çünkü bilgisayar dijital bir sistemdir.

**Soru:** `Xf`'in içinde nasıl sayılar var? **Cevap:** Karmaşık sayılar. Bu yüzden bir şeyin Fourier'i doğrudan çizilmez; genliği ve fazı ayrı ayrı çizilir. Örnek: komut penceresinde `z = 3 + 4i` tanımlanıp `abs(z)` yazılınca genlik 5 bulunur (ekrandan, 00:30:00, workspace'te `ans = 5`).

**Soru:** `fftshift` neden yapılıyor? **Cevap:** Bir öğrenci önce "frekans düzlemine geçmek için" dedi; hoca frekans düzlemine geçişin `fft` ile yapıldığını belirtti. Sohbetten gelen doğru cevap: sıfır frekansı ortaya almak için. `fftshift` kullanılmadan çizilince (ekrandan, 00:30:00) değerler eksenin iki ucunda toplanır; sanki sinyalin yüksek frekanslarda değeri varmış gibi görünür. Aslında sıfırda olması gereken kısım ortada olmalıdır.

> **Hocanın vurgusu:** Kendi uygulamanızda `fftshift` kullanmadıysanız belki başka kodlarla toparlamış olabilirsiniz, ama normalde bu iş `fftshift` ile yapılmalıdır.

`fftshift` ile çizilen spektrumda (ekrandan, 00:40:00, "Orjinal") değerler sıfır etrafında toplanır. Sinyal nasıl olursa olsun, özellikle insan sesi ya da enstrüman sesiyse, değerleri çoğunlukla düşük frekanslardadır. Hocanın yorumu: piyano sesinde yaklaşık 2000 Hz'e kadar sinüzoidal bileşenler var, 2 kHz'den sonra çok fazla bileşen yok. Fourier dönüşümü böylece iki-üç satır kodla yapılmış olur.

> **Ek bilgi (derste anlatılmadı):** `f = (-L/2:L/2-1)*fs/L` ifadesinde iki komşu frekans noktası arasındaki fark $f_s/L$'dir. Burada $48000/200000 = 0{,}24$ Hz'dir. Eksen $-f_s/2 = -24000$ Hz ile $+24000$ Hz arasını kapsar; `fftshift` olmadan çizimde (00:30:00) eksenin $\pm 2{,}5\times10^4$'e kadar uzaması bundandır.

## 4. Beyaz Gauss gürültüsü eklemek

### 4.1 awgn ve Gauss dağılımı

Gürültü eklemek için `awgn` fonksiyonu kullanılır. Yardım metni "Add White Gaussian Noise to Signal" der: sinyalin üstüne Gauss gürültüsü ekler.

**Soru:** Normal (Gauss) olasılık yoğunluk fonksiyonuna sahip bir işaretin kaç parametresi vardır? **Cevap:** İki: ortalama ve standart sapma.

Ortalaması sıfır, standart sapması bir seçilirse ortaya çıkan işaret zaman içinde rastgele değişir ama sıfır civarında salınır; çoğunlukla $\pm1$ aralığında kalır. Her çalıştırmada rastgelelikten dolayı farklı bir gürültü üretilir. Standart sapma büyük seçilirse gürültünün etkisi artar. Bu gürültünün üstüne kendi sesiniz konunca gürültülü bir ses ortaya çıkar.

Kod (ekrandan, 00:35:00 ve 00:45:00):

```matlab
sound(X,fs);
Y = awgn(X,25); %SNR
sound(Y,fs);
plot(X); hold on;
plot(Y,'r');
```

`awgn`'nin ikinci parametresi **SNR (Signal to Noise Ratio, sinyal gürültü oranı)**'dır. 25 iken gürültü duyulur; parametre düşürülünce ses daha kötü olur, yani sinyalin kalitesi azalır.

### 4.2 Zaman düzleminde etki

Orijinal (mavi) ve gürültülü (kırmızı) sinyal üst üste çizilince ilk bakışta yalnız kırmızı görülür, çünkü gürültülü sinyal çok yoğundur. Yakınlaşınca:

- İlk 10000 örnek orijinalde sıfırdı; gürültü eklenince bu bölgeye yaklaşık $\pm0{,}2$ bandında rastgele değerler gelmiştir.
- Sesin herhangi bir kısmına yakından bakınca mavi orijinal işaretin etrafında, aynı ortalamaya sahip ama altında ve üstünde rastgele değişen kırmızı bir eğri görülür.

### 4.3 Frekans düzleminde etki

Aynı kod `Y` için çalıştırılır (ekrandan, 00:45:00):

```matlab
figure(2);
Yf = fft(Y);
f = (-L/2:L/2-1)*fs/L;
plot(f,abs(fftshift(Yf)));
xlim([-10000 10000]);
ylabel('|Y(f)|');
title('Gurultulu ses');
xlabel('f');
```

İki spektrum yan yana açılır (ekrandan, 00:40:00, "Orjinal" ve "Gurultulu ses").

**Soru:** Nasıl bir etki var? **Cevap (öğrencilerden):** Normalde 2000 Hz dışında değer yoktu, gürültü ekleyince bütün frekanslarda değer oluştu. Ama baskın frekanslar hâlâ baskın duruyor; ses bu yüzden hâlâ duyulabiliyor. Hoca iki gözlemi de doğru buldu.

SNR düşürülüp tekrar çalıştırılınca diğer frekanslardaki salınımların daha da arttığı görülür.

**Soru:** Gürültülü seste 2100 Hz'deki bileşen duyulabilir mi? **Cevap:** Yakınlaşınca 2100 Hz civarında "var gibi de yok gibi de" bir durum görülür, çünkü onunla aynı yükseklikte gürültü bileşenleri oluşmuştur. Yani gürültü sesin bazı bileşenlerini daha fazla etkilemiştir.

Bunun sebebi gürültünün tipidir. AWGN'deki W "white" (beyaz) demektir. Beyaz denmesinin sebebi her frekansı eşit şiddette bozmasıdır; spektrumda bu düz bir taban olarak görülür. Yüksek ve düşük frekanslar aynı ölçüde bozulur. Ama genliği çok küçük olan bir ses bileşeni bu eşit bozulmadan kolayca etkilenirken, büyük genlikli bileşenler kolay bozulmaz.

**Soru:** Bu bir tür yüksek geçiren filtre sayılabilir mi? **Cevap:** Hayır, bu bir filtre değildir; yalnız üstüne gürültü eklenmektedir. Amaç simülasyondur: önce orijinal ses, sonra üstüne bindirilmiş gürültü. Ortam gürültüsü yoktu ama sentetik olarak oluşturulup eklendi. Şimdi bu gürültülü ses bir sisteme sokulacak ve gürültü süzülmeye çalışılacak; (b) şıkkının sorusu budur: nasıl bir $h$ seçilmeli?

## 5. Frekans düzleminde filtreleme

### 5.1 Öğrenci önerisi: eşik frekansı

Önce daha kolay olan veride (SNR = 25) çalışılır.

**Soru:** Bu veride gürültüyü süzmek için pratik bir yöntem söyleyebilir misiniz? **Cevap (bir öğrenci):** Bir eşik frekansı belirlenir; eşiğin altındakiler korunur, üstündekiler atılır. Öğrenci eşik için 2000 Hz civarı önerdi; hoca garantiye almak için 3000 Hz seçti.

Yöntem: sesin Fourier dönüşümü alınır, frekans düzleminde 3 kHz'in sonrası sıfırlanır, öncesi aynen korunur, sonra ters Fourier dönüşümü alınarak süzülmüş ses elde edilir. Spektrum çift yanlı olduğu için simetrik düşünülmelidir: $f < -3000$ Hz **veya** $f > 3000$ Hz olan bileşenler sıfırlanır.

<!-- BELİRSİZ: Sıfırlama ve ters FFT satırlarının tam MATLAB kodu bu bölüme yakın karelerde görünmüyor. Altyazıda yalnız "inverse FFT shift, inverse FFT yapıp sesin kendisini elde etmişiz" deniyor. -->

Süzülmüş spektrum çizilince (eksen limitleri aynı tutularak) gürültünün 3 kHz dışında kalktığı görülür. Ses dinlenir: önce gürültülü ses, sonra süzülmüş ses. Öğrencilerin yorumu: tam olmasa da başarılı. Gürültü tam anlamıyla süzülemedi, çünkü 3 kHz altındaki gürültü olduğu gibi kaldı.

**Soru (bir öğrencinin sohbetten önerisi üzerine):** Düşük frekansları sönümleyen bir filtre kullanılabilir mi? **Cevap:** Bir başka öğrenci bunun orijinal sesteki düşük frekansları da yok edeceğini belirtti; hoca da öyle olacağını onayladı.

### 5.2 Bu işlem teoride neye karşılık geliyor?

Yapılan şey frekans düzleminde filtrelemedir. Aslında bir $H(f)$ oluşturulmuştur (ekrandan, 00:50:00):

$$H(f) = \begin{cases} 1, & -3000 \le f \le 3000 \text{ Hz} \\ 0, & \text{diğer} \end{cases}$$

Yani $-3000$ ile $3000$ Hz arasındaki frekanslar 1 ile çarpılıp aynen geçirilmiş, geri kalanlar 0 ile çarpılmıştır. Bu bir **alçak geçiren filtre**dir.

Açık yazılırsa: gürültülü işaret $y(t)$'nin Fourier dönüşümü alınır, $Y(f)$ elde edilir. Spektrumda gürültünün özellikle $-10000$ ile $-3000$ Hz ve $3000$ ile $10000$ Hz arasında baskın olduğu görülür. Sinyalin spektrumu, kendi oluşturduğumuz frekans yanıtıyla çarpılır:

$$Y_{\text{çıkış}}(f) = X(f)\,H(f)$$

Sonra çıkışın frekans yanıtının ters Fourier dönüşümü (ters FFT) alınarak zamandaki çıkış elde edilir. Böylece derste gördüğümüz "bir sistem frekans ekseninde nasıl uygulanır" konusu pratikte doğrulanmış olur.

## 6. Zamanda konvolüsyonla filtreleme: ortalama filtresi

### 6.1 Fikir

(c) şıkkı: zaman ekseninde aynı işi konvolüsyonla yapmak. Hoca bunun aslında zor bir problem olduğunu da belirtti.

**Soru:** Bu sinyal zamanda nasıl süzülebilir? **Cevap (bir öğrenci):** Verinin genliklerinin belirli aralıklarla ortalaması alınıp yeni bir dizi oluşturulursa, gürültünün ortalaması zaten eski veriye eşit olduğu için sinyal düzelir. Hoca bunu "ortalama filtresi uygularım" diye özetledi ve güzel bir çözüm olarak kabul etti: çıkışın bir noktadaki değerini bulmak için girişin o nokta etrafındaki birkaç değeri alınır, eleman sayısına bölünür; bu bütün sinyal boyunca yapılır.

### 6.2 Ortalama filtresinin denklemi ve dürtü yanıtı

Önce kaç noktanın ortalamasının alınacağına karar verilmelidir. 3 noktalı ortalama alıcı, bir önceki, o anki ve bir sonraki örneği alıp üçe böler (ekrandan, 00:55:00):

$$y[n] = \frac{x[n-1] + x[n] + x[n+1]}{3}$$

Daha büyük pencere de seçilebilir: 5 önceki örnekten 5 sonraki örneğe kadar alınırsa 11 noktalı olur.

Konvolüsyonla uygulamak için dürtü yanıtı gerekir: `conv(x, h)` yazılacak, $x$ belli, $h$ bulunmalıdır. Tahtada (ekrandan, 01:10:00):

$$h[n] = \tfrac13\,\delta[n-1] + \tfrac13\,\delta[n] + \tfrac13\,\delta[n+1]$$

MATLAB'da dizi olarak:

$$h = \left[\tfrac13 \;\; \tfrac13 \;\; \tfrac13\right] = \tfrac13 \times \texttt{ones(1,3)}, \qquad \texttt{ones(1,3)} = [1\;1\;1]$$

Bu yazımda merkez (hangi elemanın $n=0$ olduğu) bilgisi kaybolur; şimdilik merkez önemsenmez. `ones(1,3)` içi tamamen birlerle dolu $1\times3$'lük bir vektördür; bir skalerle çarpılınca aynı sonuca gidilir. Bu yazımın avantajı, uzunluk 21 olunca her elemanı tek tek girmek yerine `1/21*ones(1,21)` yazılabilmesidir.

### 6.3 Uygulama: M = 15 ve M = 57

Kod (ekrandan, 01:00:00 ve 01:05:00; demo3):

```matlab
[X, fs] = audioread('pno-cs.wav');
X = X(1:200000,1);
%%
Y = awgn(X,25);
sound(Y,fs);
%%
h = 1/57*ones(1,57);
Yest = conv(Y,h);
%%
sound(Yest,fs);
plot(X(20000:20500),'--k')
hold on;
plot(Y(20000:20500),'--r')
plot(Yest(20000:20500))
```

Önce `h = 1/15*ones(1,15)` ile denenir.

**Soru:** Bu ortalama filtresinin uzunluğu nedir? **Cevap:** 15. Çalıştırınca $h$'nin bütün elemanlarının $1/15$ olduğu görülür.

Sesler sırayla dinlenir (önce gürültülü, sonra süzülmüş). Sonuç frekans düzlemindeki çözümden biraz daha kötü ama idare eder bulunur. Uzunluk 57'ye çıkarılınca öğrenciler sonucun çok daha iyi olduğunu söyler: ortalamanın daha fazla örnek üzerinden alınması burada işe yaramıştır.

### 6.4 Süzülmüş sinyalin kayması

Orijinal (siyah, `'--k'`), gürültülü (kırmızı, `'--r'`) ve süzülmüş (mavi) sinyal aynı aralıkta çizilir (ekrandan, 01:00:00). Mavi eğri gürültüden arınmış ama orijinalin tam üstüne oturmuyor gibidir.

**Soru:** Bu konuda fikri olan var mı? **Cevap (bir öğrenci):** Ortalaması alınınca biraz geriden geliyor; sola kaydırılırsa üstüne oturabilir, ayrıca biraz genişlemiş gibi.

Hoca iki tepe seçip konumlarını okudu (191 ve 148) ve farkı hesapladı: $191 - 148 = 43$ (ekrandan, 01:05:00). Bir sinyali 43 örnek öteleyip çizdirince tam oturmadığı görüldü. Hocanın genel açıklaması:

- Filtrenin frekans yanıtı hesaplanırsa sinc'e benzer bir şekil çıkar. Çünkü $h[n]$ dikdörtgen bir darbedir ve dikdörtgen darbenin Fourier dönüşümü sinc'tir (tahtada $h[n]$, $|H(f)|$ ve faz çizimi; ekrandan, 01:10:00).
- Sistemin bir de faz yanıtı vardır: giriş frekansına göre farklı faz ekleyebilir; örneğin bir frekansa $\pi/2$, başka bir frekansa $-\pi/2$ ekleyebilir. Hocaya göre bu faz farkları yüzünden işaret sağa sola ötelenmiş görünür.
- Ses bir miktar etkilenir ama temelden bozulmaz; demek ki bu dürtü yanıtının faz kısmının fazla bozucu bir etkisi yoktur. Aksi halde sesler arasında kopukluklar olur, süzmeye çalışırken daha da kötü bir sonuç alınabilirdi.

> **Ders sonrası not:** Simetrik $M$ noktalı ortalama filtresinin fazı doğrusaldır ($\angle H = -\omega (M-1)/2$, işaret değişimlerindeki $\pi$ sıçramaları hariç). Doğrusal faz bütün frekansları aynı miktarda, $(M-1)/2$ örnek geciktirir; frekansa göre farklı kaydırma yapmaz. Kaymanın asıl sebebi `conv(Y,h)`'nin tam çıkış vermesidir: çıkış uzunluğu $200000 + 57 - 1 = 200056$'dır (ekranda `Yest` boyutu $200056\times1$, 01:00:00). Bu yüzden $M=57$ için süzülmüş sinyal 28 örnek geç gelir ($M=15$ için 7). Tepe farkından okunan 43 değeri kaba bir okumadır; gürültülü ve süzülmüş tepeler aynı noktaya karşılık gelmeyebilir. `conv(Y,h,'same')` ile kayma ortadan kalkar.

Bu çözümde frekans hiç işin içinde yoktur: $h[n]$ alınmış, konvolüsyon yapılmış ve sonuç doğrudan bulunmuştur. Bu yüzden buna zamanda filtreleme denir.

> **Ek bilgi (derste anlatılmadı):** $M$ noktalı ortalama filtresinin genlik yanıtı $|H(f)| = \left|\dfrac{\sin(\pi f M/f_s)}{M \sin(\pi f/f_s)}\right|$ biçimindedir ve ilk sıfırı $f_s/M$'dedir. $f_s=48000$ Hz için bu, $M=15$'te 3200 Hz, $M=57$'de yaklaşık 842 Hz'dir. $M=57$'nin daha çok gürültü süzmesinin bir nedeni, geçirme bandının daralmasıdır; bunun bedeli sesin yüksek frekanslı bileşenlerinin de zayıflamasıdır.

## 7. Filter Designer ile FIR filtre tasarımı

### 7.1 Daha güçlü filtre

Basit çözümlerle yetinmeyip gürültünün tamamını süzecek daha güçlü bir filtre istenirse filtre tasarımı konusuna geçilir; bu, daha ileri bir konudur. MATLAB'ın bunun için uygulamaları vardır. APPS sekmesindeki **Filter Designer**, kendi filtrenizi tasarlamanızı sağlayan bir grafik arayüz (GUI) açar. Ama hangi aralığı geçirip hangi aralığı durduracağınızı iyi bilmeniz gerekir.

### 7.2 Geçirme ve durdurma bandı

Alçak geçiren (low pass) bir filtre seçilir. Ayarlar:

- Örnekleme frekansı: 48000 Hz (sesin örnekleme frekansıyla aynı).
- Geçirme bandının sonu: 3000 Hz (0'dan 3000 Hz'e kadar geçirilir).
- Durdurma bandının başı: 5000 Hz (5000 Hz'den sonrası bastırılır).

**Soru:** Geçirme bandına 3000, durdurma bandına 5000 yazmak neyi sağlar? **Cevap (bir öğrenci):** 3000-5000 Hz arasında geçişi yumuşatır. Hoca bunu onayladı.

Tasarlanan filtrenin genlik yanıtı desibel cinsindendir: 0 dB, sinyali aynen geçirdiği (hiçbir şey yapmadığı) anlamına gelir. 5000 Hz sonrası yaklaşık $-80$ dB zayıflatılır, yani süzülür. Grafikte genlik 3000 Hz'den itibaren azalmaya başlar, asıl etkin bastırma 5000 Hz'den sonradır.

Arayüz filtrenin derecesini (order) 61 olarak verir. Hoca bunu dersin diliyle şöyle yorumladı: $h$'nin uzunluğudur; 3 noktalı ortalamada 3 değer vardı, burada çok daha fazla değer vardır.

> **Ders sonrası not:** Hoca 61. dereceden filtre için "61 değer, $1\times61$'lik vektör" dedi. $N$. dereceden bir FIR filtrenin $N+1$ katsayısı vardır; 61. derece için 62 katsayı. Ekranda 1215. dereceden filtre export edildiğinde `h`'nin boyutu $1\times1216$ görünmektedir (ekrandan, 01:15:00).

**Soru:** Uzun $h$ iyi mi kötü mü? **Cevap (bir öğrenci):** Kötü, çünkü işlemler uzar. Hoca açıkladı: konvolüsyonda $h$ sağa doğru kaydırılır ve karşılıklı elemanlar çarpılır; $h$ büyükse çarpma sayısı da artar. Bilgisayarın hesap yükü artar.

Tasarlanan filtre kabaca şöyledir: 3 kHz'e kadar düz, 3 kHz'den 5 kHz'e kadar düşer, 5 kHz'den sonra sönümlü devam eder; negatif frekanslarda simetriği vardır.

### 7.3 Keskin geçişin bedeli

**Soru:** Durdurma bandı 3100 Hz yapılırsa (çok hızlı düşüş) filtrenin derecesi ne olur? **Cevap:** Bir öğrenci "daha düşük olmaz mı?" dedi. Hoca ideal filtreyi hatırlattı: frekansta 3 kHz'de dikey inen ideal bir filtrenin zamandaki karşılığı, dikdörtgen darbenin Fourier dönüşümü olarak sinc'tir ve sinc'in elemanları sonsuza kadar devam eder. Demek ki çok keskin bir geçiş isteniyorsa bir yerden ödün verilir ve çok daha yüksek dereceli bir filtre elde edilir. Denenince derece 61'den **1215**'e çıkar.

### 7.4 Tasarlanan filtreyi kullanmak

Filtre katsayıları `File > Export` ile workspace'e aktarılır ve konvolüsyonla uygulanır (ekrandan, 01:15:00; demo4):

```matlab
% clc; clear all;
% Filter design toolbox
[Y, fs] = audioread('pno-cs.wav');
Y = Y(1:200000,1);
sound(Y,fs);
plot(Y);
%%
X = awgn(Y,25);
Out = conv(X,h);
sound(Out,fs);
```

(Bu kodda değişken adları ters kullanılmıştır: `Y` temiz ses, `X` gürültülü sestir.)

Sonuç beklenen kadar iyi değilse veri iyi çözümlenmemiş demektir; kesim frekansları başka seçilmelidir. Örneğin 3000/3100 yerine 2000/2100 Hz denenir ve sonuç daha iyi bulunur.

## 8. Görüntü: iki boyutlu sinyal

Aradan sonra, ikinci kısımda görüntü işlemenin temel bilgileri ve sinyal işlemeyle bağlantısı gösterilir.

MATLAB'da (ya da ilgili kütüphaneyle Python'da) `imread` ile tek satırda görüntü bir değişkene atanır (ekrandan, 01:30:00):

```matlab
clc; clear all;
I = imread('cameraman.tif');
imshow(I,[]);
```

Workspace'te görüntünün boyutu ve piksel başına ayrılan bit sayısı görülür: $256\times256$ `uint8`. `uint8` işaretsiz (sıfırdan küçük olamayan) 8 bitlik tamsayıdır; değerler 0 ile 255 arasındadır. Matrisin içine bakınca sol üst köşedeki pikselin değeri 156, altındaki 160 gibi değerler görülür.

`imshow` ile görüntü gösterilince yakınlaşılıp piksel değerleri incelenir:

- Gri tonlarda 153-157 gibi değerler görülür; koyulaştıkça değer düşer.
- Kameramanın siyah montunda bir piksel ($[X,Y] = [76, 96]$) 15 değerindedir; komşuları 13, 12 gibidir (ekrandan, 01:30:00). Siyah tonlar düşük değerlidir.
- Montun dışına çıkılınca değerler 160-180 civarına çıkar; parlak bir bölgede 230 gibi, 255'e yakın değerler görülür.

**Soru:** Montun dışına çıkınca ne olmasını beklersiniz? **Cevap:** Bir öğrenci "RGB değerleri 255'e yaklaşır" dedi. Hoca bunun RGB değil gri tonlu bir görüntü olduğunu, araçtaki RGB alanının dikkate alınmaması gerektiğini, "Index" değerine bakılması gerektiğini belirtti.

**Soru:** Ses sinyalinde değerler zamana ya da örneğe göre değişiyordu. Görüntüde neye göre değişiyor? **Cevap:** Aynı görüntü içinde konuma göre. Konum iki eksenlidir: değer hem sağa giderken hem aşağı inerken değişir. Bu yüzden görüntü **iki boyutlu bir sinyal**dir; ses ise tek boyutludur. İkisi arasındaki temel fark budur.

## 9. İki boyutlu ortalama filtresi

### 9.1 Çekirdek

Seste 5 noktalı ortalama için yan yana beş değer alınıyordu. Görüntüde nasıl olmalı?

**Soru:** İki boyutta ortalama nasıl alınır? **Cevap (bir öğrenci):** $3\times3$'lük pencereyle. Hoca birebir doğru buldu.

Seste uygulanan filtre $[1/3,\,1/3,\,1/3]$ idi. Görüntüde pencere boyutu 3 isteniyorsa genişlik 3, yükseklik 3 olur; 9 piksel vardır ve ortalama için 9'a bölünür. Filtre, içi tamamen $1/9$ olan $3\times3$'lük bir matristir (slaytta, ekrandan, 01:35:00):

$$g = \frac19\begin{bmatrix}1&1&1\\1&1&1\\1&1&1\end{bmatrix}$$

Slayttaki formül:

$$h[m,n] = \sum_{k,l} g[k,l]\, f[m+k,\,n+l]$$

İki boyutlu olduğu için toplam hem $k$ hem $l$ üzerinden alınır (iç içe iki toplam). Hoca formülün ayrıntısına girmeden işlemin nasıl yapıldığını gösterdi.

> **Ek bilgi (derste anlatılmadı):** Slayttaki formülde $f[m+k,\,n+l]$ yazıldığı için bu işlem matematiksel olarak korelasyondur; konvolüsyonda çekirdek ters çevrilir ($f[m-k,\,n-l]$). Ortalama çekirdeği simetrik olduğu için iki işlem aynı sonucu verir. Simetrik olmayan çekirdeklerde (ör. kenar çekirdekleri) sonuç işaret ya da yön olarak değişebilir.

### 9.2 Adım adım hesap

Slayttaki görüntü $f$ (ekrandan, 01:35:00) $10\times10$'luk bir matristir: kenarlar 0, ortada 90 değerli bir blok, bloğun içinde 0 değerli bir piksel ve sol altta tek başına 90 değerli bir piksel.

```text
 0  0  0  0  0  0  0  0  0  0
 0  0  0  0  0  0  0  0  0  0
 0  0  0 90 90 90 90 90  0  0
 0  0  0 90 90 90 90 90  0  0
 0  0  0 90 90 90 90 90  0  0
 0  0  0 90  0 90 90 90  0  0
 0  0  0 90 90 90 90 90  0  0
 0  0  0  0  0  0  0  0  0  0
 0  0 90  0  0  0  0  0  0  0
 0  0  0  0  0  0  0  0  0  0
```

Yöntem: filtre sol üst köşeye yerleştirilir, üst üste gelen elemanlar çarpılıp toplanır ve sonuç pencerenin orta pikseline yazılır.

- Sol üst pencerede bütün değerler 0'dır; ortalama 0.
- Bir sağa kaydırınca pencerede bir tane 90 vardır: $90/9 = 10$.
- Bir daha kaydırınca iki tane 90: $180/9 = 20$.
- Bir daha: üç tane 90, $270/9 = 30$ (ekrandan, 01:40:00).

Satır bitince bir alt satıra geçilir ve bütün görüntü böyle taranır. Elde edilen çıkış (python ile doğrulandı; ilk satırı slayttaki 0, 10, 20, 30 ile aynıdır):

```text
 0 10 20 30 30 30 20 10
 0 20 40 60 60 60 40 20
 0 30 60 90 90 90 60 30
 0 30 50 80 80 90 60 30
 0 30 50 80 80 90 60 30
 0 20 30 50 50 60 40 20
10 20 30 30 30 30 20 10
10 10 10  0  0  0  0  0
```

<!-- BELİRSİZ: Slaytın tamamlanmış çıkış tablosu okunan karelerde görünmüyor; yukarıdaki tablo ajan tarafından hesaplandı (yalnız 'valid' bölge, 8x8). -->

### 9.3 MATLAB'da conv2

Tek boyutta `conv` kullanılıyordu; iki boyutta `conv2` kullanılır:

```matlab
h = [1/9 1/9 1/9; 1/9 1/9 1/9; 1/9 1/9 1/9];
sonuc = conv2(double(I), h);
```

> **Hocanın vurgusu:** Sık yapılan hata, `uint8` görüntüyü doğrudan konvolüsyona vermektir; konvolüsyon da işaretsiz tamsayıyla çalışır. Görüntü işlemden önce (tercihen yüklenirken) `double`'a çevrilmelidir.

<!-- BELİRSİZ: conv2 satırının ekrandaki tam hali okunan karelerde görünmüyor; yukarıdaki satır altyazıdaki anlatımdan kurulmuştur. -->

### 9.4 Etkisi: bulanıklaştırma

**Soru:** Bu filtre uygulanırsa görüntüde nasıl bir etki oluşur? **Cevap (bir öğrenci):** Geçişler yumuşar.

Hoca bunu slayttan doğruladı: normalde 0 olan bir noktanın değeri filtreden sonra 30 olmuştur; geçişler yumuşamıştır. Pencere tamamen homojen bir bölgedeyse (hepsi 0 ya da hepsi aynı değer) sonuç değişmez; filtre homojen bölgeleri etkilemez, kenar geçişlerini yumuşatır.

Kameraman görüntüsüne uygulanınca: homojen bölgeler yine homojendir; kenarlarda ise değer 180'den bir anda düşmek yerine 150, 150, 20, 16 gibi kademeli düşer. Kenarlar seçilemez hale gelir, görüntü bulanıklaşır. Televizyonda yüzlerin bulanıklaştırılması da böyle yapılabilir: konvolüsyon bütün görüntüye değil yalnız yüzün bulunduğu bölgeye uygulanır.

**Soru:** Daha bulanık yapmak için nasıl bir filtre seçilmeli? **Cevap:** Filtre boyutu büyütülmeli. Kısa yazım `1/9*ones(3,3)` parametrik yapılır: $k\times k$ çekirdek, elemanları $1/k^2$. $k=3$ aynı sonucu verir; $k=21$ yapılınca bulanıklık belirgin artar ve yalnız kişinin silueti kalır. Ses işlemedeki ortalama filtresiyle tam paralel bir durumdur.

## 10. Kenar bulma çekirdekleri

### 10.1 Yeni bir çekirdek

Görüntü $x$ yerine, sonuç $y$ yerine geçer; sistemin davranışı yine $h$ ile özetlenir (tahtada blok diyagram; ekrandan, 01:45:00). $h$ başka seçilirse başka bir amaca gidilir:

$$h = \begin{bmatrix}-1&-2&-1\\0&0&0\\1&2&1\end{bmatrix}$$

**Soru:** Bu çekirdek ne yapar? **Cevap:** Bir öğrenci "Gauss filtresi mi?" dedi; hoca hayır dedi. Bir başka öğrenci daha önce gördüğü kadarıyla geçişleri belirginleştirdiğini söyledi. Hoca bunu hesapla gösterdi.

### 10.2 Homojen bölge

Bütün değerleri 200 olan $3\times3$'lük bir parça alınır (ekrandan, 01:45:00 ve 01:50:00). Karşılıklı elemanlar çarpılıp toplanır:

$$(-1)(200) + (-2)(200) + (-1)(200) + 0 + 0 + 0 + (1)(200) + (2)(200) + (1)(200) = 0$$

Orta satırdan hiçbir katkı gelmez; üst satırın katkısı alt satırınkini götürür. Homojen bölgede sonuç 0'dır.

### 10.3 Kenar bölgesi

Kenarda değerler aniden düşer. Üst iki satırı 100 (gri), alt satırı 0 (siyah) olan bir parça alınır (ekrandan, 01:50:00):

```text
100 100 100
100 100 100
  0   0   0
```

$$(-1)(100) + (-2)(100) + (-1)(100) + 0 + (1)(0) + (2)(0) + (1)(0) = -400$$

Sonuç $-400$'dür; genliği 400, yani yüksek bir değerdir. Demek ki bu çekirdek kenarları bulur ya da ön plana çıkarır: kenar olan bölgenin tonunu yükseltir, düz bölgeninkini düşürür. (Hoca anlatırken bir an "400 bölü 9" dedi, ama tahtadaki sonuç $-400$'dür; bu çekirdekte 9'a bölme yoktur.)

### 10.4 Yatay ve dikey kenarlar

Çekirdek kameraman görüntüsüne uygulanır; işaret karışmasın diye sonuç mutlak değer içinde gösterilir. Kenarlar bulunur ama bu görüntüde çok belirgin değildir; bu yüzden bir plaka görüntüsüne geçilir.

**Soru:** Bu çekirdek dikey mi yatay kenarları mı buluyor? **Cevap:** Yatay kenarları. Çünkü üst satırlarda gri tonlar varken alt satırda sıfırlar (siyah) vardır; değişim dikey yönde, kenar yataydır.

Dikey kenarları bulmak için aynı mantıkla katsayılar sütunlara yazılır; bu, ilk çekirdeğin transpozudur ve sol taraftaki değerle sağ tarafın farkını alır:

$$h_2 = \begin{bmatrix}-1&0&1\\-2&0&2\\-1&0&1\end{bmatrix}$$

Bununla konvolüsyon yapılınca dikey kenarlar elde edilir. Slaytta da bu tipte bir çekirdeğin ($\begin{bmatrix}1&0&-1\\2&0&-2\\1&0&-1\end{bmatrix}$) bir görüntüye uygulanınca dikey kenarları çıkardığı gösterilir; slayttaki notlar: "Farklı çekirdekler farklı öznitelikler sağlar", "MATLAB → conv2 function" (ekrandan, 01:55:00).

### 10.5 Bütün kenarlar

**Soru:** Plaka tespiti için yatay da dikey de bütün kenarlar önemliyse ne yapılmalı? **Cevap:** En temel yol: biriyle yatay, diğeriyle dikey kenarlar bulunur ve sonuçlar toplanır (doğrusal bir sistem gibi düşünülerek). Yani birinci çekirdekle `islem_sonucu`, ikinci çekirdekle `islem_sonucu2` hesaplanıp ikisi toplanır.

İlk denemede sonuç beklendiği gibi çıkmadı. **Soru:** Hata nerede? **Cevap (bir öğrenci):** $h_2$'nin transpozu bir kez daha alınmış (yani aynı çekirdek iki kez kullanılmış). Düzeltilince bütün kenarlar düzgün görüldü.

<!-- BELİRSİZ: Toplama satırının tam kodu (mutlak değerlerin mi toplandığı) okunan karelerde görünmüyor; hoca daha önce sonuçları mutlak değerle gösterdiğini söylemişti. -->

> **Ek bilgi (derste anlatılmadı):** Derste adı geçmeyen bu iki çekirdek literatürde Sobel operatörü olarak bilinir. Yatay ve dikey yanıtlar $G_y$ ve $G_x$ ise kenar şiddeti genelde $\sqrt{G_x^2+G_y^2}$ ya da yaklaşık olarak $|G_x|+|G_y|$ ile hesaplanır.

Kenar bölgeleri görüntüdeki en anlamlı bölgelerdir. Arka plan sıfır ya da sabitse bilgi taşımaz; bilgi, değişimin olduğu yerlerdedir ve filtre o kısımları ön plana çıkarır. Görüntü de bir sinyaldir ve uygun dürtü yanıtı seçilerek bu sağlanmıştır.

### 10.6 Yüksek geçiren mi, alçak geçiren mi?

**Soru:** Kenar bulma işlemi yüksek geçiren mi alçak geçiren filtre mi? **Cevap (bir öğrenci):** Yüksek geçiren, çünkü keskin geçişleri alıyor, homojen bölgelere etkisi yok. Hoca birebir doğru buldu: düzgün ya da benzer tonlu yerler az değişimin olduğu yerlerdir, yani düşük frekanslardır. Yüksek frekans bölgeleri geçişin olduğu yerlerdir; "frekans" adı üstünde, değişim vardır. Kenar çekirdeği buraları öne çıkarır, geri kalanını sıfırlar.

**Soru:** Ortalama filtresi nasıl bir filtredir? **Cevap:** Kenarları yumuşattığı, yani yüksek frekansları bastırıp düşük frekansları bıraktığı için alçak geçiren bir filtredir. Örneğin $41\times41$'lik ortalama filtresinin çıktısında hiç kenar kalmaz; yalnız alçak frekanslar vardır.

Görüntü işlemede $h$'ye **filtre çekirdeği (kernel)** denir; sinyal işlemede aynı şeyi dürtü yanıtı olarak gördük.

## 11. Delta ile konvolüsyon ve keskinleştirme

**Soru:** Herhangi bir işareti delta ile konvolüsyona sokmak ne anlama geliyordu? **Cevap:** Bir öğrenci önce çarpmayla karıştırdı, sonra "ötelemek" dedi. Hoca iki işlemi ayırdı:

- Delta ile çarpmak: $t=0$ anındaki değeri ortaya çıkarır.
- Delta ile konvolüsyon: işaretin kendisini verir.

$$x(t) * \delta(t) = x(t), \qquad x(t) * \delta(t-2) = x(t-2)$$

Kaydırılmış delta ile konvolüsyon iki birim gecikmiş işareti verir. Bu iki özellik çok önemlidir ve delta ile konvolüsyon kolay yorumlanır.

> **Ders sonrası not:** Hoca delta ile çarpmanın "$x$'in 0 anındaki değerini" verdiğini söyledi. Tam ifadesi $x(t)\,\delta(t) = x(0)\,\delta(t)$'dir; sonuç bir sayı değil, $x(0)$ ağırlıklı bir deltadır. Sayı olarak $x(0)$, ancak integral alınınca elde edilir: $\int x(t)\delta(t)\,dt = x(0)$.

Görüntüde de aynısı görülür: merkezinde 1, geri kalanı 0 olan çekirdekle konvolüsyon yapılınca görüntünün aynısı çıkar. Çekirdek biraz değiştirilirse (ör. bir yere 1, bir yere $-1$ yazılırsa) sonuç değişir ve kenarlar bulunabilir.

<!-- BELİRSİZ: "Köşe/kenar bulmak için buraya 1, buraya -1" ve "k yerine sabit bir değer yazıp kenarı pekiştirme" örneklerindeki çekirdeklerin tam hali altyazıdan anlaşılmıyor ve okunan karelerde görünmüyor. -->

Kenarların nerede işe yaradığına bir örnek: bulanık bir görüntü keskinleştirilmek isteniyorsa, orijinal görüntünün üstüne elde edilen kenar bilgisi eklenir; böylece keskinleştirilmiş görüntü elde edilir. Bu, görüntü işlemedeki yaklaşımlardan biridir.

## 12. Konvolüsyonel sinir ağları

Bu kavramlar artık hayati önemdedir, çünkü derin öğrenme konvolüsyonları kullanır. Bu derste her $h$ elle seçildi.

**Soru:** Derin öğrenme $h$'yi nasıl belirliyor; sabit mi alıyor, yoksa kendi içinde değiştirip en uygununu mu buluyor? **Cevap (bir öğrenci):** Değiştiriyor. Hoca onayladı.

Slayttaki örnek mimari (ekrandan, 02:00:00):

| Katman | İşlem | Çıkış boyutu |
|---|---|---|
| Giriş | el yazısı rakam görüntüsü | $32\times32$ |
| $C_1$ | $5\times5$ konvolüsyon | $28\times28$ öznitelik haritaları |
| $S_1$ | $2\times2$ alt örnekleme | $14\times14$ |
| $C_2$ | $5\times5$ konvolüsyon | $10\times10$ |
| $S_2$ | $2\times2$ alt örnekleme | $5\times5$ |
| $n_1$, $n_2$ | tam bağlı katmanlar | çıkış: 0-9 sınıfları |

Konvolüsyon ve alt örnekleme katmanları "feature extraction" (öznitelik çıkarma), tam bağlı katmanlar "classification" (sınıflandırma) olarak işaretlenmiştir.

Hocanın anlatımı: başlangıçta bütün filtre katsayıları örneğin eşit başlar; istenen çıkışa ulaşmak için konvolüsyon filtrelerinin katsayıları (dürtü yanıtları) sürekli güncellenir. İlk katmanda 6 farklı filtreyle konvolüsyon yapılır. Çıkışlara alt örnekleme (subsampling) uygulanır; bu basit bir işlemdir, bir örneği tutup diğerini atmak gibi düşünülebilir. Sonra yaklaşık 20 farklı çekirdekle tekrar konvolüsyon yapılır. Her filtre farklı bir bilgi verir: ortalama filtresinin yumuşatılmış görüntüyü, kenar filtresinin kenarları verdiği gibi. Yüzlerce farklı filtreyle görüntünün farklı frekanslardaki yanıtları ve gözle görülemeyen bilgileri ortaya çıkar. Böylece görüntüyü ifade eden öznitelikler çıkarılmış olur.

## Örnek Sorular

### Soru 1 (derste sözlü, 00:12:15)

Bir sistemin davranışını en iyi ifade eden fonksiyon hangisidir?

> **Cevap (derste verildi):** Birim dürtü yanıtı $h(t)$. Sistemin ne yaptığı $h(t)$'nin içine gömülüdür; uygun $h$ seçilerek yankı ekleme ya da gürültü süzme yapılabilir.

### Soru 2 (derste sözlü, 00:28:32 ve 00:29:11)

`Xf = fft(X)` ile elde edilen sonuç neden doğrudan `plot(f, Xf)` ile çizilmez ve `fftshift` neden kullanılır?

> **Cevap (derste verildi):** `fft` karmaşık sayılar döndürür; bu yüzden genlik (`abs`) ve faz ayrı ayrı çizilir. `fft` çıktısında sıfır frekans dizinin başındadır; `fftshift` sıfır frekansı ortaya alır. Kullanılmazsa spektrum yüksek frekanslarda değer varmış gibi görünür.

### Soru 3 (derste sözlü, 00:40:56)

Piyano sesine düşük SNR ile beyaz Gauss gürültüsü eklendiğinde, spektrumda genliği küçük olan yaklaşık 2100 Hz'deki bileşen duyulabilir mi? Neden?

> **Cevap (derste verildi):** Duyulması zordur; spektrumda o frekansta, bileşenle aynı yükseklikte gürültü değerleri oluşur. Beyaz gürültü her frekansı eşit şiddette bozar; küçük genlikli bileşenler bu eşit bozulmada kaybolur, büyük genlikli baskın bileşenler korunur.

### Soru 4 (derste sözlü, 00:43:57)

SNR = 25 olan gürültülü piyano sesindeki gürültüyü pratik olarak nasıl süzersiniz? Yönteminiz hangi teorik işleme karşılık gelir?

> **Cevap (derste verildi):** Fourier dönüşümü alınır, $|f| > 3000$ Hz olan bileşenler sıfırlanır, ters FFT ile ses geri elde edilir. Bu, $|f| \le 3000$ Hz'de $H(f)=1$, dışında $0$ olan ideal alçak geçiren filtreyle frekans düzleminde çarpmaktır: $Y(f) = X(f)H(f)$. 3 kHz altındaki gürültü kaldığı için süzme kısmen başarılıdır.

### Soru 5 (ekrandan, 00:55:00 ve 01:10:00)

$y[n] = \dfrac{x[n-1] + x[n] + x[n+1]}{3}$ ile verilen 3 noktalı ortalama filtresinin dürtü yanıtını yazın ve MATLAB'da dizi olarak ifade edin. 21 noktalı filtre nasıl yazılır?

> **Cevap (derste verildi):** $h[n] = \tfrac13\delta[n+1] + \tfrac13\delta[n] + \tfrac13\delta[n-1]$. MATLAB'da `h = [1/3 1/3 1/3] = 1/3*ones(1,3)`. 21 noktalı için `h = 1/21*ones(1,21)`.

### Soru 6 (derste sözlü, 01:07:40 ve 01:10:28)

Filter Designer'da $f_s = 48000$ Hz, geçirme bandı 3000 Hz, durdurma bandı 5000 Hz seçilince 61. dereceden bir alçak geçiren filtre çıkıyor. Durdurma bandı 3100 Hz yapılırsa derece artar mı azalır mı? Neden?

> **Cevap (derste verildi):** Artar; derste 1215 bulundu. Geçiş ne kadar keskinse dürtü yanıtı o kadar uzun olmalıdır. Uç durumda ideal (dikdörtgen) filtrenin zamandaki karşılığı sonsuz uzunlukta bir sinc'tir. Uzun dürtü yanıtı konvolüsyonda daha çok çarpma, yani daha çok hesap yükü demektir.

### Soru 7 (ekrandan, 01:35:00 ve 01:40:00)

Slayttaki $10\times10$'luk görüntüye (bölüm 9.2) $\frac19$ ağırlıklı $3\times3$ ortalama filtresi uygulanıyor. Çıkışın ilk satırındaki ilk dört değeri bulun.

> **Cevap (derste verildi, python ile doğrulandı):** Sol üst pencerede bütün değerler 0'dır: $0$. Kaydırdıkça pencereye giren 90'ların sayısı 1, 2, 3 olur: $90/9 = 10$, $180/9 = 20$, $270/9 = 30$. İlk dört değer $0, 10, 20, 30$'dur.

### Soru 8 (ekrandan, 01:45:00 ve 01:50:00)

$h = \begin{bmatrix}-1&-2&-1\\0&0&0\\1&2&1\end{bmatrix}$ çekirdeği (a) bütün değerleri 200 olan bir bölgeye, (b) üst iki satırı 100, alt satırı 0 olan bir bölgeye uygulanıyor. Sonuçları bulun ve çekirdeğin ne işe yaradığını söyleyin.

> **Cevap (derste verildi, python ile doğrulandı):** (a) $-200-400-200+0+200+400+200 = 0$. (b) $-100-200-100+0+0 = -400$, genliği 400. Homojen bölgede 0, kenarda büyük genlik verdiği için bu çekirdek kenarları (yatay kenarları) bulur. Transpozu dikey kenarları bulur.

### Soru 9 (derste sözlü, 01:53:05 ve 01:54:18)

Kenar bulma çekirdeği ve ortalama filtresi yüksek geçiren mi alçak geçiren filtre midir?

> **Cevap (derste verildi):** Kenar çekirdeği yüksek geçirendir: değişimin olduğu (yüksek frekanslı) bölgeleri öne çıkarır, homojen (düşük frekanslı) bölgeleri sıfırlar. Ortalama filtresi alçak geçirendir: kenarları (yüksek frekansları) bastırır, görüntüyü yumuşatır.

### Soru 10 (derste sözlü, 01:55:20)

Bir işareti $\delta(t)$ ile çarpmak ve $\delta(t)$ ile konvolüsyona sokmak arasındaki fark nedir? $x(t) * \delta(t-2)$ neye eşittir?

> **Cevap (derste verildi):** Çarpma $t=0$ anındaki değeri seçer: $x(t)\delta(t) = x(0)\delta(t)$. Konvolüsyon işaretin kendisini verir: $x(t)*\delta(t) = x(t)$. Kaydırılmış delta ile konvolüsyon işareti kaydırır: $x(t)*\delta(t-2) = x(t-2)$.

### Soru 11 (derste sözlü, 01:58:28)

Derin öğrenmede konvolüsyon çekirdekleri ($h$) nasıl belirlenir?

> **Cevap (derste verildi):** Elle seçilmez; başlangıç değerlerinden başlayarak eğitim sırasında istenen çıkışa ulaşacak şekilde sürekli güncellenir. Her katmanda çok sayıda farklı filtre görüntünün farklı özniteliklerini çıkarır.

## Dersin Toparlaması

Bu derste sinyaller ve sistemler teorisinin temel ilişkisi, yani bir sistemin dürtü yanıtıyla tam olarak tanımlanması, iki pratik uygulamada görüldü. Ses tarafında toplamsal beyaz Gauss gürültüsüyle bozulmuş bir piyano sesi önce zaman ve frekans düzleminde incelendi. Sonra gürültü iki yoldan süzüldü: frekans düzleminde ideal alçak geçiren filtreyle çarparak ($Y(f)=X(f)H(f)$) ve zamanda ortalama filtresiyle konvolüsyon yaparak ($y = x*h$). Filter Designer örneği, keskin bir frekans geçişinin uzun bir dürtü yanıtı ve yüksek hesap yükü gerektirdiğini gösterdi.

Görüntü tarafında aynı fikir iki boyuta taşındı. Görüntü iki boyutlu bir sinyaldir; $3\times3$ ortalama çekirdeği alçak geçiren bir filtre gibi bulanıklaştırır, kenar çekirdekleri yüksek geçiren bir filtre gibi kenarları öne çıkarır. Delta ile konvolüsyonun sinyali değiştirmemesi ve kenar bilgisiyle keskinleştirme de görüldü. Son olarak konvolüsyonel sinir ağlarının, elle seçilen bu çekirdekleri eğitimle öğrenerek öznitelik çıkardığı anlatıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
