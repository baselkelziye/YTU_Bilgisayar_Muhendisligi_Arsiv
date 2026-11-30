# Ders 13 Genişletilmiş Notu: Faz Farkı, Fazörler, Sinyal Fonksiyonları ve R, L, C Empedansları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Faz Açısı ve Faz Kayması
- 2. Faz Kaymasının Kaynağı: Türev
- 3. Sinüs ve Kosinüs Sinyallerini Karşılaştırma
- 4. Fazörler
- 5. Sinyal Fonksiyonları
- 6. Sinüzoidal Kaynaklı RL ve RLC Devreleri
- 7. R, L ve C İçin Fazör Gerilim-Akım İlişkisi
- 8. Empedans
- 9. Örnek: Paralel RLC Devresinde Gerilim
- Örnek Sorular

## 1. Faz Açısı ve Faz Kayması

Ders, önceki haftada geçilen faz konusunun bir adım geriden tekrar alınmasıyla başladı. Gerekçe şuydu: RLC devreleri alternatif akımda incelenirken sürekli bir faz kaymasından söz edilecek; bu yüzden fazın ne olduğu, nasıl hesaplandığı ve "ileride/geride" yorumunun nasıl yapıldığı iyi oturmalıdır.

### 1.1 Aynı frekans şartı

Faz açısı yalnız aynı frekansa sahip sinyaller arasında tanımlıdır. Frekansları farklı iki sinyal arasında bir faz farkından söz edilemez. Aynı frekansta iki, üç ya da beş sinyal varsa bunlar faz açısıyla kıyaslanabilir; biri referans seçilir ve diğerlerinin ona göre ileride mi geride mi olduğu yorumlanır.

Ekrandaki "Calculation of Phase" grafiğinde genliği 5 V olan üç sinüs sinyali vardır: Sinyal 1 (mavi), Sinyal 2 (yeşil) ve Sinyal 3 (kırmızı). Yatay eksen saniye cinsinden zamandır (0-700 s), dikey eksen gerilimdir (-6 ile 6 V arası) (ekrandan, 00:05:00). Sinyal 1 sıfırdan başlar; Sinyal 2 sıfırın altında, Sinyal 3 sıfırın üstünde başlar.

Periyot, bir dalga şeklinin kendini tekrar etmesine kadar geçen süredir. Frekans periyodun tersidir: $f = 1/T$. Grafikte mavi sinyalin bir periyodu $500$ s'dir. Hoca, aynı tepe noktasından bir sonrakine olan uzaklığın yeşil ve kırmızı sinyallerde de aynı olduğunu göstererek üçünün de aynı frekansta olduğunu vurguladı. Faz analizi ancak bu sayede yapılabilir.

### 1.2 Faz açısının hesabı

Sinyal 2, Sinyal 1'e göre $40$ s kaymıştır. Sinyal 3 için hoca, tam bir dalganın Sinyal 1'in başlangıcından $480$ s sonra geldiğini söyleyerek $\Delta t = 480$ s aldı.

Referans sinyal $v_1(t) = 5\sin(\omega t)$ V biçimindedir. Burada

$$\omega = 2\pi f = \frac{2\pi}{T} = \frac{2\pi}{500\ \text{s}} \approx 12.6\ \text{mrad/s}.$$

Diğer iki sinyal $v(t) = 5\sin(\omega t + \phi)$ biçiminde yazılır. Üç sinyalde genlik ($A = 5$ V) ve $\omega$ aynıdır; değişen yalnız $\phi$'dir. Faz açısı

$$\phi = -2\pi\,\frac{\Delta t}{T}\ \text{(radyan)}, \qquad \phi = -360^\circ\,\frac{\Delta t}{T}\ \text{(derece)}$$

ile hesaplanır.

Sinyal 2 için:

$$\phi_2 = -\frac{40}{500}\cdot 2\pi \approx -0.502\ \text{rad}, \qquad -\frac{40}{500}\cdot 360^\circ = -28.8^\circ.$$

Bir radyan yaklaşık $57.3^\circ$'dir; $0.5$ radyan da $28.8^\circ$ civarına karşılık gelir.

Sinyal 3 için hoca $-\dfrac{480}{500}\cdot 2\pi$ işlemini yazdı ve sonucu ekrandaki gibi $0.251$ rad, yani $14.4^\circ$ olarak okudu (ekrandan, 00:15:00). Ekranda sonuçlar şöyledir:

- Sinyal 2: $V(t) = 5\text{V}\sin[(12.6\ \text{mrad/s})t - 28.8^\circ]$; $\phi = -0.502$ rad $= -28.8^\circ$.
- Sinyal 3: $V(t) = 5\text{V}\sin[(12.6\ \text{mrad/s})t + 14.4^\circ]$; $\phi = 0.251$ rad $= 14.4^\circ$.

> **Ders sonrası not:** $-\dfrac{480}{500}\cdot 2\pi \approx -6.03$ rad'dır; bu değere $2\pi$ eklenince $+0.251$ rad ($+14.4^\circ$) elde edilir (python ile doğrulandı). Yani bir periyodu 500 s olan sinyalde 480 s geç başlamak, 20 s erken başlamakla aynıdır. Ekrandaki $+14.4^\circ$ bu şekilde $\pm 180^\circ$ aralığına getirilmiş değerdir.

### 1.3 İleride ve geride yorumu

Faz açısının işareti, sinyalin referansa göre ileride mi geride mi olduğunu söyler.

- Sinyal 2'nin faz açısı eksidir ($-28.8^\circ$). Sinyal 2, Sinyal 1'in gerisindedir (lags): sıfırdan Sinyal 1'den daha geç geçer, Sinyal 1 kendini daha erken tamamlar. Grafikte yeşil sinyalin yaklaşık 40 s sonra başladığı görülür.
- Sinyal 3'ün faz açısı artıdır ($+14.4^\circ$). Sinyal 3, Sinyal 1'in ilerisindedir (leads): sıfırdan daha erken geçer. Başka bir deyişle Sinyal 1, Sinyal 3'ün gerisindedir.

Slaytın başlığındaki uyarı da buydu: eğrilerin grafikteki konumuna aldanmamak, ileri-geri kararını sıfır geçişlerine ve faz açısının işaretine göre vermek gerekir (ekrandan, 00:15:00).

## 2. Faz Kaymasının Kaynağı: Türev

Hoca bu kavramın neden önemli olduğunu öğrencilere sorarak bağladı: bobin gerilimi $v_L = L\,\dfrac{di_L}{dt}$, kondansatör akımı $i_C = C\,\dfrac{dv_C}{dt}$ formülleriyle verilir. İkisinde de türev vardır.

Giriş akımı ya da gerilimi alternatif (örneğin sinüs) olursa türevi kosinüs, kosinüsün türevi de (eksi) sinüs olur. Bu da bobinde gerilim ile akım arasında, kondansatörde akım ile gerilim arasında bir kayma oluşturur. Dersin geri kalanında bu kaymalar "hangisi ileride, hangisi geride" biçiminde artı-eksi işaretleriyle incelendi.

## 3. Sinüs ve Kosinüs Sinyallerini Karşılaştırma

### 3.1 Aynı tabana getirme kuralı

İki sinyalin faz açısı ancak ikisi de aynı fonksiyonla (ikisi de kosinüs ya da ikisi de sinüs) yazıldığında ve önlerindeki genliğin işareti aynı (pozitif) olduğunda doğrudan kıyaslanabilir. Hoca bunu sayı düzlemi benzetmesiyle açıkladı: gerçel bir sayı ile karmaşık bir sayı "hangisi büyük" diye kıyaslanamaz; önce aynı düzleme getirilmeleri gerekir.

Kullanılan dönüşümler:

- Kosinüs, sinüsün $90^\circ$ ilerisindedir. Bu yüzden $\sin x = \cos(x - 90^\circ)$ ve $\cos x = \sin(x + 90^\circ)$.
- Eksi işaret $180^\circ$ kaydırmayla atılır: $-A\cos x = A\cos(x \pm 180^\circ)$, $-A\sin x = A\sin(x \pm 180^\circ)$.
- Hoca birim çember üzerinde yönleri hatırlattı: yatay eksenin artı yönü $+\cos$, eksi yönü $-\cos$; dikey eksenin artı yönü $+\sin$ (ya da $j\sin$), eksi yönü $-\sin$.

$+180^\circ$ mi $-180^\circ$ mi ekleneceği, sonuçtaki faz açısının $-180^\circ$ ile $+180^\circ$ arasında kalmasına göre seçilir.

### 3.2 Örnek: $6\sin(20t + 40^\circ)$ ile $-4\cos(20t + 20^\circ)$

Ekrandaki "Phase between Cosine and Sine" örneğinde (ekrandan, 00:20:00):

$$v_1(t) = 6\ \text{V}\sin(20t + 40^\circ), \qquad v_2(t) = -4\ \text{V}\cos(20t + 20^\circ).$$

**Kosinüs biçimiyle.** $v_1$ kosinüse çevrilir:

$$v_1(t) = 6\cos(20t + 40^\circ - 90^\circ) = 6\cos(20t - 50^\circ)\ \text{V}.$$

$v_2$ zaten kosinüstür ama genliği eksidir. $+180^\circ$ eklenirse açı $200^\circ$ olur ve aralık dışına çıkar; bu yüzden $-180^\circ$ eklenir:

$$v_2(t) = 4\cos(20t + 20^\circ - 180^\circ) = 4\cos(20t - 160^\circ)\ \text{V}.$$

Şimdi ikisi aynı tabandadır. $-160^\circ$ daha eksi olduğu için $v_2$, $v_1$'in gerisindedir; fark $160^\circ - 50^\circ = 110^\circ$'dir. Sonuç: aradaki faz açısı $110^\circ$, $v_1$ önde.

Genlik açısından bir şey yapmadan da $6$ V'un daha büyük olduğu söylenebilirdi; dönüşüm yalnız faz kıyası için gereklidir.

**Sinüs biçimiyle.** Bu kez $v_1$ olduğu gibi kalır, $v_2$ sinüse çevrilir. Hoca işlem akışını şöyle anlattı: eksi işaret $\pm 180^\circ$ ile atılır, kosinüsü sinüse çevirmek için $+90^\circ$ eklenir; ikisi birlikte net $-90^\circ$ eder:

$$v_2(t) = -4\cos(20t + 20^\circ) = 4\sin(20t + 20^\circ - 90^\circ) = 4\sin(20t - 70^\circ)\ \text{V}.$$

Hoca bu adımı tahtada yaparken bir an $+70^\circ$ buldu, sonra düzeltip $-70^\circ$ olması gerektiğini söyledi. Kıyas: $40^\circ - (-70^\circ) = 110^\circ$. Yine $v_1$ önde, fark $110^\circ$.

### 3.3 Sinüs ile eksi sinüs

İki sinyal $v_1(t) = 1\ \text{V}\sin(\omega t)$ ve $v_2(t) = -1\ \text{V}\sin(\omega t)$ olsun (ekrandan, 00:25:00). $v_1$ en büyük değerine $\omega t = 90^\circ$'de, $v_2$ ise $\omega t = 270^\circ$'de ulaşır; iki sinyal birbirinden $180^\circ$ faz farklıdır. Eksi sinüsü pozitif genlikli yazmak için $180^\circ$ eklenir ya da çıkarılır; ikisi de dalgayı aynı oranda kaydırdığı için fark etmez:

$$v_2(t) = 1\ \text{V}\sin(\omega t - 180^\circ) = 1\ \text{V}\sin(\omega t + 180^\circ).$$

Aynı slaytta hoca dönüşümleri tekrarladı: sinüsü kosinüse yazarken $-90^\circ$ (kosinüs karşılığı sinüsün $90^\circ$ gerisindedir), kosinüsü sinüse yazarken $+90^\circ$.

### 3.4 Başlangıç açısı olan sinyaller ve $\pm 180^\circ$ seçimi

Sonraki örnekte sinyaller sıfır açıyla başlamıyordu:

$$v_1(t) = 1\ \text{V}\sin(\omega t + 10^\circ), \qquad v_2(t) = -1\ \text{V}\cos(\omega t - 30^\circ).$$

$v_1$ kosinüse çevrilince $\cos(\omega t + 10^\circ - 90^\circ) = \cos(\omega t - 80^\circ)$ olur. $v_2$'nin eksi işaretini atmak için $+180^\circ$ eklenirse $\cos(\omega t + 150^\circ)$ elde edilir; bu durumda iki sinyal arasındaki fark $150^\circ - (-80^\circ) = 230^\circ$ çıkar ve aralık dışıdır. Bu yüzden $-180^\circ$ eklenir: $v_2 = \cos(\omega t - 210^\circ)$. Fark $-80^\circ - (-210^\circ) = 130^\circ$ olur.

Hoca burada önemli noktanın tek tek açıların değil, iki sinyal arasındaki faz farkının $-180^\circ$ ile $+180^\circ$ arasında olması olduğunu vurguladı. Bir sinyalin kendi açısı $180^\circ$'yi aşabilir ($-210^\circ$ gibi); bu çok önemli değildir.

Aynı slaytın bir sonraki satırında, hocanın anlatımına göre $v_1$'in eksi işareti $+180^\circ$ ile atılarak açısı $+100^\circ$'ye getirilmiş ve $-30^\circ$ ile kıyaslanıp yine $130^\circ$ bulunmuştur; $-180^\circ$ seçilseydi açı $-260^\circ$, fark $290^\circ$ olacaktı. <!-- BELİRSİZ: bu slayt karelerde yok; sinyallerin tam ifadesi ve hangi sinyalin önde olduğu yalnız altyazıdan kurulabildi -->

> **Hocanın vurgusu:** Kaç sinyal kıyaslanırsa kıyaslansın önce frekansları eşit olmalıdır. Sonra hepsi ortak tabana getirilir (sinüsler kosinüse ya da tersi, eksi genlikler pozitife) ve faz açısı $-180^\circ$ ile $+180^\circ$ arasında raporlanır.

## 4. Fazörler

### 4.1 Karmaşık sayının üç gösterimi

Fazör, bir sinüzoidin genliğini ve fazını temsil eden karmaşık sayıdır (ekrandan, 00:30:00). Hoca bir $A$ sayısının gösterimlerini tekrarladı:

- Dik koordinat (koordinat düzlemi) gösterimi: $A = x + jy$.
- Kutupsal (fazör) gösterim: $A = V_m\angle\phi$.
- Üstel gösterim: $A = V_m e^{j\phi}$.

Dönüşüm bağıntıları:

$$V_m = \sqrt{x^2 + y^2}, \qquad \phi = \tan^{-1}(y/x) = \arctan(y/x),$$

$$x = V_m\cos\phi, \qquad y = V_m\sin\phi, \qquad V = V_m[\cos\phi + j\sin\phi].$$

$V_m$, noktanın orijine olan Pisagor uzaklığıdır. Kutupsaldan dik koordinata geçmek için $V_m$, $\cos\phi + j\sin\phi$ ile çarpılır; $V_m\cos\phi$ gerçel kısmı ($x$), $V_m\sin\phi$ sanal kısmı ($y$) verir (ekrandan, 00:35:00).

Hoca kutupsal gösterimin avantajını şöyle özetledi: bölme işleminde açılar doğrudan çıkarıldığı için çarpma ve bölme kolaylaşır. Toplama ise kutupsal biçimde doğrudan yapılamaz; eşdeğer bulma gibi toplama gereken işlerde dik koordinatlar kullanılır.

### 4.2 Eksenler üzerindeki sayıların fazörü

- Pozitif gerçel sayı: sanal kısmı olmadığı için $y = 0$, $V_m = x$, açı $0^\circ$. Pozitif bir sayının kutupsal gösterimi kendisidir: $V_m\angle 0^\circ$.
- Negatif gerçel sayı: büyüklük yine $V_m$'dir ama sayı $180^\circ$ yönündedir: $V_m\angle 180^\circ$ (hoca bunu $\pm 180^\circ$ diye de andı).
- Yalnız pozitif sanal kısım ($+jV_m$): $V_m\angle 90^\circ$.
- Yalnız negatif sanal kısım ($-jV_m$): $V_m\angle -90^\circ$.

### 4.3 Zaman fonksiyonundan fazöre

Fazörün temsil ettiği zaman fonksiyonu kosinüs tabanlıdır (ekrandan, 00:35:00):

$$v(t) = V_m\cos(\omega t + \phi) \quad\leftrightarrow\quad V = V_m\angle\phi.$$

Fazöre geçerken devredeki bütün sinyallerin $\omega$'sı aynı kabul edilir; bu yüzden fazörde yalnız genlik ve faz açısı tutulur. Farklı frekanslı kaynakların bulunduğu bir devre bu yolla çözülemez. Hoca bunu RL, RC ve RLC analizinin ön şartı olarak tekrarladı.

- Sinyal kosinüs ise $V_m$ ve $\phi$ doğrudan fazöre yazılır.
- Sinyal sinüs ise önce $-90^\circ$ ile kosinüse çevrilir (kosinüs gerçel kısma, sinüs sanal kısma karşılık gelir), sonra fazöre yazılır.
- Akım için de aynısı geçerlidir.

**Örnek 1.** Devreyi besleyen alternatif gerilim kaynağı $3\sin(100t + 20^\circ)$ V olsun. Kosinüse çevrilince $3\cos(100t + 20^\circ - 90^\circ) = 3\cos(100t - 70^\circ)$ V olur; fazörü $3\angle -70^\circ$ V'tur. $100t$ terimi sistemdeki bütün sinyaller için aynı olmak zorundadır. <!-- BELİRSİZ: bu slayt karelerde yok; altyazıda "sinüs üstte 20" ve "3V 70 faz açısı" geçiyor, işaret ve ω değeri doğrulanamadı -->

**Örnek 2.** $7\sin(\omega t - 100^\circ)$ A akımı. Kosinüse çevirince açı $-100^\circ - 90^\circ = -190^\circ$ olur; bu açı $\pm 180^\circ$ aralığında değildir. Hoca bir kez $180^\circ$ döndürüp $-7\ \text{A}\angle -10^\circ$, bir kez daha döndürüp $7\ \text{A}\angle 170^\circ$ elde etti. Bu, alternatif akım kaynağının fazör gösterimidir. <!-- BELİRSİZ: altyazıda ω "350T" diye geçiyor, kareden doğrulanamadı -->

### 4.4 Dik koordinatlı değerin fazörü

Değer doğrudan karmaşık sayı olarak da verilebilir (ekrandan, 00:40:00). Hoca tablonun ilk satırını çözdü:

$$(5 + 3j)\ \text{V}: \quad V_m = \sqrt{5^2 + 3^2} \approx 5.83\ \text{V}, \quad \phi = \arctan(3/5) \approx 31.0^\circ \;\Rightarrow\; 5.83\ \text{V}\angle 31.0^\circ.$$

Ekrandaki tablonun diğer satırları şöyledir: $(-30 + j100)$ A için $104$ A $\angle -73.3^\circ$; $(-0.4 - 0.25j)\ \Omega$ için $0.472\ \Omega\angle 32.0^\circ$; $(75 - j150)$ A için $168$ A $\angle -63.4^\circ$.

> **Ders sonrası not:** Tablonun 2. ve 3. satırındaki açılar hatalı görünüyor. $\arctan(y/x)$ yalnızca $x > 0$ iken doğru açıyı verir; gerçel kısım negatifse $180^\circ$ eklenmelidir. Python ile: $-30 + j100 = 104.4\angle 106.7^\circ$ ve $-0.4 - 0.25j = 0.472\angle -148.0^\circ$ (ya da $212^\circ$). Tabloda yazan $-73.3^\circ$ ve $32.0^\circ$, sayının tam ters yönünü gösterir. Birinci ve dördüncü satırlar doğrudur.

Gerilim ve akımın yanında direnç benzeri büyüklükler de karmaşık sayı olarak verilebilir; buna empedans denir. Hoca tahtada bir kaynak, bir kondansatör ve bir dirençten oluşan basit bir devre çizerek açıkladı: kaynağın gerilimi ve akımı biliniyorsa $V/I$ oranı devrenin "direnç etkisini", yani empedansını verir. İçinde kondansatör ya da bobin olduğundan bu değer hem gerçel (dirençten) hem sanal (bobin ya da kondansatörden) kısım içerir. Empedans da fazör olarak gösterilebilir.

## 5. Sinyal Fonksiyonları

Hoca, önceki haftalarda anlatılan sinyal türlerini kısaca tekrarladı. Giriş gerilimi ya da akımı yalnız sinüs değil, matematiksel fonksiyonlarla tanımlanan başka biçimlerde de olabilir: dürtü (impulse), darbe (pulse), basamak, kare dalga, rampa.

### 5.1 Birim basamak ve darbe

Birim basamak fonksiyonu belli bir süre sıfırdır, $t_0$ anından sonra bir değere sıçrar. $V_0\,u(t - t_0)$ ifadesi, $t_0$ anında $V_0$ genlikli bir basamak demektir. Bu, kondansatör ya da bobinin anahtarlanmasında daha önce kullanılmıştı.

Darbe (puls) basamakların toplamıyla kurulur. $t_0$'da $V_0$ verilir, $t_1$'de aynı değer eksiyle düşürülerek sıfırlanır:

$$v(t) = V_0\,u(t - t_0) - V_0\,u(t - t_1).$$

Hoca bir örnek dalga şeklini de bu yolla anlattı: $t_0$ anında $3u$'luk bir sinyal başlar; $t_1$ anında $-3$'e inmek için iki katı büyüklükte ters bir basamak ($-6u$) eklenir; $t_2$ anında sıfırlamak için yeniden $+3u$'luk bir basamak eklenir. <!-- BELİRSİZ: bu slayt karelerde yok; ifade altyazıdan kuruldu, "v(t) = 3u(t-t0) - 6u(t-t1) + 3u(t-t2)" biçiminde olması beklenir -->

### 5.2 Birim dürtü ve rampa

Birim dürtü (darbe) fonksiyonu birim basamağın türevidir: basamağın sıçradığı $t_0$ anında türev sonsuza gider.

Rampa fonksiyonu birim basamağın integralidir (ekrandan, 00:45:00):

$$r(t) = \int_{-\infty}^{t} u(t - t_0)\,dt = (t - t_0)\,u(t - t_0), \qquad r(t) = \begin{cases} 0, & t < t_0 \\ t - t_0, & t > t_0 \end{cases}$$

Hoca bunu integralin alan olmasıyla açıkladı: basamağın altında kalan alan zamanla doğrusal artar ve bu artışın grafiği rampadır. $r(t - t_0)$ yazmak, $t_0$ anında başlayan bir rampa demektir; iki gösterim aynıdır.

### 5.3 Testere dişi ve üçgen dalga

Yarım testere dişi, rampa fonksiyonu ile basamak fonksiyonunun çarpımıyla elde edilir: $t_0$'da başlayan bir rampa ile $t_1$'de biten bir basamak çarpılır. $t_0$'dan önce rampa sıfır olduğu için çarpım da sıfırdır; $t_0$ ile $t_1$ arasında basamak bir olduğundan çarpım artar; $t_1$'de basamak sıfıra inince çarpım da sıfırlanır.

Tam testere dişi (üçgen biçimli) yalnız rampalarla tanımlanabilir: $t_0$'da başlayan bir rampa, $t_1$'de ters yönde iki katlık bir rampa (tek kat olsaydı eğim sıfıra iner, dalga yatay giderdi) ve $t_2$'de yeniden artı yönde bir rampa ile sıfırlama. Karmaşık sinyaller böylece iki ya da üç basit sinyalin toplamı ya da çarpımı olarak yazılır.

### 5.4 Harmonikler

Farklı frekanslardaki sinyallerin üst üste bindirilmesiyle yeni sinyaller oluşturulabilir; bunlara harmonik denir. Temel (mavi) sinyalin üzerine daha sönümlü ve farklı frekanslı sinyaller eklenerek ekrandaki kırmızı sinyal oluşturulmuştur; hoca örnekte 20 terimin kullanıldığını tahmin etti. <!-- BELİRSİZ: bu slayt karelerde yok; terim sayısı ve sinyal biçimi doğrulanamadı -->

## 6. Sinüzoidal Kaynaklı RL ve RLC Devreleri

### 6.1 RL devresi

Ekrandaki devrede $V_0\cos(\omega t)$ gerilim kaynağı, $R$ direnci ve $L$ bobini seri bağlıdır; akım $i$ saat yönündedir (ekrandan, 00:50:00). KVL yazılınca kaynak gerilimi direnç ve bobin gerilimlerinin toplamına eşit olur. Her terim $L$'ye bölünerek

$$\frac{d}{dt}i(t) + \frac{R}{L}\,i(t) = \frac{V_0}{L}\cos(\omega t)$$

elde edilir.

DC analizde enerji depolayan eleman bir süre sonra kararlı duruma (steady state) geçer: kondansatör açık devre, bobin kısa devre gibi davranır. Burada ise kaynak sürekli işaret değiştiren bir kosinüstür. Akımın yönü sürekli değiştiği için bobin hiçbir zaman doyuma ulaşmaz; akım salınmaya devam eder ve bir DC değere (örneğin sıfıra) oturmaz.

Bu yüzden akım için kaynağa göre faz kaymalı bir kosinüs önerilir: $i(t) = I_0\cos(\omega t + \theta)$. Denklemde yerine konunca türevden $\omega$ başa gelir ve kosinüsün türevi eksi sinüs olur:

$$-\omega I_0\sin(\omega t + \theta) + \frac{R}{L}\,I_0\cos(\omega t + \theta) = \frac{V_0}{L}\cos(\omega t).$$

$I_0$ çözülüp yerine konunca (ekrandan, 00:50:00):

$$i(t) = \frac{V_0}{\sqrt{R^2 + \omega^2L^2}}\cos\!\left\{\omega t - \tan^{-1}\!\left(\frac{\omega L}{R}\right)\right\}.$$

Slaytta işaretlendiği gibi birinci kesir genliğin ölçeklenmesini, $\tan^{-1}$ terimi faz kaymasını gösterir. Sonuç $L$'ye ve $\omega = 2\pi f$'ye bağlıdır; kaynağın frekansı bobindeki salınımı belirler. Faz kaymasında yalnız türevin değil direncin de etkisi vardır.

Hoca bir sonraki slaytta zaman sabitinin ($\tau = L/R$) beş katının yaklaşık 1 mikrosaniye olduğu bir benzetim grafiğini gösterdi. DC'de $5\tau$ sonra elemanın oturduğu söylenmişti; burada $5\tau$'dan sonra da salınım sürer, yalnız tepe noktaları kaynağa göre kaymıştır. Benzer biçimde sinüzoidal kaynaklı bir RC devresinde kondansatör gerilimi de sinüzoidal değişir ve kaynağa göre kayar. <!-- BELİRSİZ: RL ve RC benzetim slaytları karelerde yok; eleman değerleri doğrulanamadı -->

### 6.2 RLC devresi

Ekrandaki benzetimde (ekrandan, 00:55:00) akım kaynağı $1$ mA genlikli ve $2$ kHz frekanslıdır (IOFF = 0, IAMPL = 1m, FREQ = 2k). Kaynağa paralel olarak $10\ \Omega$ direnç, $1.6$ mH bobin ve $16\ \mu$F kondansatör bağlıdır; ölçülen gerilim kondansatör üzerindeki $v_C$'dir.

$$v_C(t) = e^{-\alpha t}\left[V_1\cos(\omega_d t) + V_2\sin(\omega_d t)\right] + V_3$$

$$\alpha = \frac{1}{2RC} = \frac{1}{2\cdot 10\ \Omega\cdot 16\ \mu\text{F}} = 3125\ \frac{\text{rad}}{\text{s}}, \qquad t_s \approx \frac{5}{\alpha} \approx 1.6\ \text{ms}.$$

Hoca, RLC derslerindeki $\alpha$ sönüm (damping) parametresini ve $\omega$ rezonans parametresini hatırlattı. DC'de $t_s$'den sonra yanıtın oturması beklenirdi; burada ise geçici (transient) kısım yaklaşık $1.6$ ms sonra ihmal edilebilir hale gelir ve geriye sinüzoidal yanıt kalır. Grafikte $v_C$'nin ilk 1.5 ms'de düzensiz, sonra düzenli salındığı görülür.

## 7. R, L ve C İçin Fazör Gerilim-Akım İlişkisi

Bir devrede gerilim fazörü $V_m\angle\phi_1$, akım fazörü $I_m\angle\phi_2$ olsun. Devrede enerji depolayan elemanlar varsa $\phi_1$ ile $\phi_2$'nin aynı olması beklenmez; bu farkı yaratan üç elemanın her biri ayrı incelendi (ekrandan, 01:00:00):

$$v(t) = V_m\cos(\omega t + \theta_1), \qquad i(t) = I_m\cos(\omega t + \theta_2).$$

İki sinyalin $\omega$'sı aynıdır; aksi halde analiz yapılamaz.

### 7.1 Direnç

$v(t) = R\,i(t)$ eşitliğinin sağlanması için $V_m = I_m R$ ve $\theta_1 = \theta_2$ olmalıdır. Dirençte türev olmadığı için faz farkı oluşmaz; gerilim ile akım aynı fazdadır ($V = RI$). Sinüs gerilim verilirse akım da aynı fazda bir sinüs olur. Yalnız genlik değişir: örneğin $I_m = V_m/R$.

### 7.2 Bobin

$v_L(t) = L\,\dfrac{d}{dt}i_L(t)$. Akım $I_m\cos(\omega t + \theta_2)$ olsun. Hoca tahtada adımları şöyle yazdı (ekrandan, 01:25:00 ve 01:30:00):

$$V_m\cos(\omega t + \theta_1) = L\,\frac{d}{dt}\left[I_m\cos(\omega t + \theta_2)\right] = -\omega L I_m\sin(\omega t + \theta_2).$$

Eksi işaret $+180^\circ$ ile atılır, sinüsü kosinüse çevirmek için $-90^\circ$ eklenir. $-180^\circ$ seçilseydi toplam $-270^\circ$ olurdu; bu yüzden $+180^\circ$ seçilir ve net etki $+90^\circ$ olur:

$$V_m\cos(\omega t + \theta_1) = \omega L I_m\cos(\omega t + \theta_2 + 90^\circ).$$

Fazör biçiminde:

$$V_m\angle\theta_1 = \omega L\,I_m\angle(\theta_2 + 90^\circ) \;\Rightarrow\; \frac{V_m\angle\theta_1}{I_m\angle(\theta_2 + 90^\circ)} = \omega L.$$

Fazör bölmesinde açılar çıkarılır; oranın gerçel olması için $\theta_1 - \theta_2 - 90^\circ = 0$, yani $\theta_1 = \theta_2 + 90^\circ$ olmalıdır. Hoca tahtada işareti bir an karıştırdı, sonra sonucun $+90^\circ$ olduğunu düzeltti.

Sonuç: tek bobinli devrede gerilim akımdan $90^\circ$ öndedir (v leads i by 90°). Ayrıca $V_m/I_m = \omega L$'dir. Bu oran, $V/I$'nın dirençte verdiği şeyin bobindeki karşılığıdır: bobinin direnç benzeri etkisi, yani empedansı. $90^\circ$'lik açıyı da içerecek biçimde $V = j\omega L\,I$ yazılır.

### 7.3 Kondansatör

$i_C(t) = C\,\dfrac{d}{dt}v_C(t)$. Bu kez türev gerilime uygulanır; aynı işlemlerle $\theta_2 = \theta_1 + 90^\circ$ ve $I_m/V_m = \omega C$ bulunur. Tersten yazılınca

$$\frac{V_m}{I_m} = \frac{1}{\omega C}, \qquad I = j\omega C\,V, \qquad \frac{V}{I} = \frac{1}{j\omega C}.$$

Kondansatörde akım gerilimden $90^\circ$ öndedir (i leads v by 90°) (ekrandan, 01:30:00).

### 7.4 Özet

Faz farkı ancak gerilim ile akım arasında bir türev ilişkisi varsa oluşur. Dirençte türev olmadığından faz farkı yoktur ve $V = IR$ hem doğru hem alternatif akımda aynen kullanılır. Bobinli devrede gerilim akımdan $90^\circ$ önde (akım $90^\circ$ geride), kondansatörlü devrede akım gerilimden $90^\circ$ öndedir.

> **Ek bilgi (derste anlatılmadı):** Bu ilişkiyi akılda tutmak için sık kullanılan bir kısaltma "ELI the ICE man"dir: bobinde (L) gerilim (E) akımdan (I) önce, kondansatörde (C) akım (I) gerilimden (E) önce gelir.

## 8. Empedans

Direnç $R = V/I$ ile bulunuyorsa, bobin ve kondansatörde de $V/I$ oranı empedansı verir:

$$Z_R = R, \qquad Z_L = j\omega L, \qquad Z_C = \frac{1}{j\omega C}.$$

Empedans karmaşık bir sayıdır: gerçel kısmı dirençten, sanal kısmı ($j$'li kısım) bobin ve kondansatörden gelir. $j$ terimi faz farkını oluşturan şeydir. Bu gösterimin avantajı, birimleri farklı (ohm ve henry gibi) elemanların doğrudan toplanamamasına rağmen empedans biçiminde karmaşık sayı olarak birleştirilebilmesidir.

Hoca tahtada bir örnek verdi: bir elemanın empedansı $-5j\ \Omega$ olsun ve ona seri $3\ \Omega$'luk bir direnç bağlansın. Seri empedans $3 - 5j\ \Omega$ olarak yazılır. Direnç olmasaydı $V_m/I_m$ oranı yalnız $j$'li bir değer verirdi.

> **Ek bilgi (derste anlatılmadı):** Sanal kısmı eksi olan bir empedans (örneğin $-5j$) kondansatörden gelir, çünkü $\dfrac{1}{j\omega C} = -\dfrac{j}{\omega C}$'dir. Bobinin empedansının sanal kısmı ise her zaman artıdır.

## 9. Örnek: Paralel RLC Devresinde Gerilim

Ekrandaki "Example 02" sorusu (ekrandan, 01:35:00):

Bir akım kaynağı $i_s(t) = 8\cos(2\pi\cdot 10^6\,t + 30^\circ)$ mA, üç paralel kola bağlıdır:

- $70\ \Omega$ direnç (akım $I_R$, aşağı yönde),
- $10\ \mu$H bobin (akım $I_L$, aşağı yönde),
- $2$ nF kondansatör (akım $I_C$, aşağı yönde).

Üç elemanın uçlarındaki ortak gerilim $v(t)$'dir (üst uç $+$). İstenen $v(t)$'dir.

Hoca önce devrede tek bir alternatif kaynak olduğunu ve $\omega$'nın tek olduğunu vurguladı: $\omega = 2\pi\cdot 10^6$ rad/s, yani $f = 1$ MHz. Farklı frekansta ikinci bir kaynak olsaydı soru bu yolla çözülemezdi.

**Fazöre çevirme.** Kaynak kosinüs olduğu için doğrudan yazılır: $I_s = 8\angle 30^\circ$ mA.

**KCL.** Kaynak akımı üç kola dağılır; kol akımları toplamı kaynak akımına eşittir. Elemanlar paralel olduğu için her kolun akımı $V$ bölü o kolun empedansıdır:

$$I_s - \frac{V}{R} - \frac{V}{j\omega L} - j\omega C\,V = 0.$$

Kondansatörün empedansı $1/(j\omega C)$ olduğundan $V$'ye bölününce ters döner ve $j\omega C\,V$ olur. Sayılar yerine konunca:

$$8\angle 30^\circ - \frac{V}{70} - \frac{V}{j(2\pi\cdot 10^6)(10\cdot 10^{-6})} - j(2\pi\cdot 10^6)(2\cdot 10^{-9})\,V = 0.$$

Hoca değerleri okurken bobini önce "mili" diye söyledi, sonra $10$ mikrohenri olarak düzeltti.

**Çözüm (ara adımlar eklendi).**

- $\omega L = 2\pi\cdot 10^6\cdot 10\cdot 10^{-6} \approx 62.83\ \Omega$; $\dfrac{1}{j\omega L} \approx -j\,0.01592$ S.
- $\omega C = 2\pi\cdot 10^6\cdot 2\cdot 10^{-9} \approx 0.01257$ S; $j\omega C \approx +j\,0.01257$ S.
- $\dfrac{1}{70} \approx 0.01429$ S.
- $j$'li terimler bir araya toplanınca katsayı karmaşık sayı olur: $Y = 0.01429 - j\,0.00335$ S.
- Kutupsala çevrilir: $|Y| = \sqrt{0.01429^2 + 0.00335^2} \approx 0.0147$ S, açı $\arctan(-0.00335/0.01429) \approx -13.2^\circ$.
- $V = \dfrac{8\angle 30^\circ\ \text{mA}}{0.0147\angle -13^\circ\ \text{S}}$; bölmede büyüklükler bölünür, açılar çıkarılır.

Hoca sonucu $V \approx 544$ mV, açı $43^\circ$ olarak okudu. Python ile kontrol: $V = 0.545\ \text{V}\angle 43.2^\circ$. Buna göre

$$v(t) \approx 0.545\cos(2\pi\cdot 10^6\,t + 43^\circ)\ \text{V}.$$

**Yorum.** Kaynak akımının açısı $30^\circ$, gerilimin açısı $43^\circ$'dir. Aradaki $13^\circ$'lik kayma $L$ ve $C$ değerlerine bağlıdır; bu değerler değişirse kayma da değişir. Gerilim, akımdan yaklaşık $13^\circ$ öndedir (lead).

> **Ek bilgi (derste anlatılmadı):** Bu örnekte $1/(\omega L) > \omega C$ olduğu için paralel kombinasyonda bobin kolu baskındır ve toplam admitansın sanal kısmı eksi çıkar. Bu da devrenin bu frekansta endüktif davrandığını, yani gerilimin akımdan önde olduğunu gösterir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00 ve 00:15:00): Genliği 5 V ve periyodu 500 s olan üç sinüs sinyali veriliyor. Sinyal 1 referanstır ($5\sin\omega t$). Sinyal 2, Sinyal 1'den 40 s sonra; Sinyal 3'ün başlangıcı 480 s farkla geliyor. Her sinyalin $\omega$ değerini ve Sinyal 2 ile Sinyal 3'ün faz açılarını bulun; hangisinin önde, hangisinin geride olduğunu belirtin.

> **Çözüm (derste verildi):** $\omega = 2\pi/500 \approx 12.6$ mrad/s. Sinyal 2: $\phi = -\dfrac{40}{500}\cdot 360^\circ = -28.8^\circ$ ($-0.502$ rad); Sinyal 1'in gerisinde. Sinyal 3: $-\dfrac{480}{500}\cdot 360^\circ = -345.6^\circ \equiv +14.4^\circ$ ($0.251$ rad); Sinyal 1'in ilerisinde.

**Soru 2** (ekrandan, 00:20:00): $v_1(t) = 6\sin(20t + 40^\circ)$ V ve $v_2(t) = -4\cos(20t + 20^\circ)$ V arasındaki faz açısını bulun. Hangisi önde?

> **Çözüm (derste verildi):** Kosinüs biçiminde $v_1 = 6\cos(20t - 50^\circ)$, $v_2 = 4\cos(20t - 160^\circ)$. Sinüs biçiminde $v_2 = 4\sin(20t - 70^\circ)$. İki yolla da faz açısı $110^\circ$'dir ve $v_1$, $v_2$'den öndedir.

**Soru 3** (ekrandan, 00:25:00): $v_1(t) = 1\sin(\omega t)$ V ve $v_2(t) = -1\sin(\omega t)$ V arasındaki faz ilişkisi nedir? $v_2$'yi pozitif genlikle yazın.

> **Çözüm (derste verildi):** İki sinyal $180^\circ$ faz farklıdır ($v_1$ tepeye $\omega t = 90^\circ$'de, $v_2$ ise $270^\circ$'de ulaşır). $v_2(t) = 1\sin(\omega t - 180^\circ) = 1\sin(\omega t + 180^\circ)$.

**Soru 4** (derste sözlü, 00:25:13): $v_1(t) = 1\sin(\omega t + 10^\circ)$ V ve $v_2(t) = -1\cos(\omega t - 30^\circ)$ V arasındaki faz farkını $\pm 180^\circ$ aralığında bulun.

> **Çözüm (derste verildi):** $v_1 = \cos(\omega t - 80^\circ)$. $v_2$ için $+180^\circ$ eklenirse $\cos(\omega t + 150^\circ)$ ve fark $230^\circ$ çıkar (aralık dışı); $-180^\circ$ eklenince $v_2 = \cos(\omega t - 210^\circ)$ ve fark $-80^\circ - (-210^\circ) = 130^\circ$ olur. Buna göre $v_1$, $v_2$'den $130^\circ$ öndedir (ara adım eklendi).

**Soru 5** (ekrandan, 00:40:00): Aşağıdaki dik koordinatlı değerleri fazör biçimine çevirin: $(5 + 3j)$ V, $(-30 + j100)$ A, $(-0.4 - 0.25j)\ \Omega$, $(75 - j150)$ A.

> **Çözüm:** Derste yalnız ilk satır çözüldü: $5.83\ \text{V}\angle 31.0^\circ$. Diğerleri (derste verilmedi, python ile doğrulandı): $104.4\ \text{A}\angle 106.7^\circ$; $0.472\ \Omega\angle -148.0^\circ$; $167.7\ \text{A}\angle -63.4^\circ$. Slayttaki tabloda 2. ve 3. satırın açıları $-73.3^\circ$ ve $32.0^\circ$ yazıyor; bunlar gerçel kısım negatif olduğu için $180^\circ$ eklenmeden bulunmuş hatalı değerlerdir.

**Soru 6** (ekrandan, 01:35:00): $i_s(t) = 8\cos(2\pi\cdot 10^6 t + 30^\circ)$ mA akım kaynağına paralel bağlı $70\ \Omega$, $10\ \mu$H ve $2$ nF için $v(t)$'yi bulun.

> **Çözüm (derste verildi):** $I_s = 8\angle 30^\circ$ mA; KCL ile $I_s = V\left(\dfrac{1}{70} + \dfrac{1}{j\omega L} + j\omega C\right)$; $Y \approx 0.0147\angle -13.2^\circ$ S; $V \approx 0.545\angle 43^\circ$ V; $v(t) \approx 0.545\cos(2\pi\cdot 10^6 t + 43^\circ)$ V. Gerilim akımdan yaklaşık $13^\circ$ öndedir.

## Dersin Toparlaması

Bu derste alternatif akım analizinin temeli kuruldu. Önce faz açısının yalnız aynı frekanstaki sinyaller arasında tanımlı olduğu, $\phi = -360^\circ\,\Delta t/T$ ile hesaplandığı ve işaretinin "ileride/geride" bilgisini taşıdığı gösterildi. Sinüs ile kosinüs sinyallerinin kıyaslanması için ikisinin aynı fonksiyona ve pozitif genliğe getirilmesi, sonucun $\pm 180^\circ$ aralığında raporlanması gerektiği örneklerle işlendi. Ardından karmaşık sayının dik koordinat, kutupsal ve üstel gösterimleri tekrar edildi ve kosinüs tabanlı zaman fonksiyonlarının fazöre nasıl çevrildiği anlatıldı. Kısa bir tekrarla basamak, darbe, dürtü, rampa ve testere dişi fonksiyonları hatırlatıldı.

Dersin ikinci yarısında sinüzoidal kaynaklı RL ve RLC devrelerinin bir DC değere oturmadığı, geçici kısım söndükten sonra kaynakla aynı frekansta ama genliği ölçeklenmiş ve fazı kaymış bir yanıt kaldığı gösterildi. Bu kaymanın kaynağı bobin ve kondansatördeki türev ilişkisidir: dirençte gerilim ile akım aynı fazda, bobinde gerilim akımdan $90^\circ$ önde, kondansatörde akım gerilimden $90^\circ$ öndedir. Buradan $Z_R = R$, $Z_L = j\omega L$ ve $Z_C = 1/(j\omega C)$ empedansları elde edildi ve paralel RLC örneğinde KCL ile fazör gerilim bulunarak yöntem uygulandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
