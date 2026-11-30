# Ders 12 Genişletilmiş Notu: Karmaşık Sayılar, Sinüzoidal Sinyaller ve Fazörler; Aşırı Sönümlü RLC Problem Çözümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. DC analizden AC analize geçiş
- 2. Karmaşık sayılar ve gösterim biçimleri
- 3. Karmaşık sayılarla işlemler
- 4. Alternatif akımın karakteristik büyüklükleri
- 5. Faz açısı: önde ve geride olma
- 6. Sinüs ve kosinüs arasında dönüşüm, faz karşılaştırma
- 7. Fazör gösterimi
- 8. Sinyallerin fonksiyonlarla ifadesi
- 9. Problem çözümü: aşırı sönümlü paralel RLC devresi
- Örnek Sorular
- Dersin Toparlaması

## 1. DC analizden AC analize geçiş

### 1.1 Önceki derslerin özeti

Ders, önceki haftalarda yapılanların kısa bir tekrarıyla başlar. Enerji depolayan elemanlar (bobin ve kondansatör) önce RL ve RC devrelerinde ayrı ayrı, birinci dereceden devreler olarak incelendi. Sonra RLC devreleri ele alındı. Bütün bu analizlerde kaynak DC idi: devreye bir anahtarla bağlanıyor ya da devreden ayrılıyordu. Başlangıç (initial) ve son (final) durumlar ayrı ayrı bulunuyor, aradaki geçiş üç durumda inceleniyordu: aşırı sönümlü, kritik sönümlü ve az sönümlü. Bu ayrımı belirleyen iki parametre vardı: sönüm etkisini veren $\alpha$ (seri devrede $R/2L$, paralel devrede $1/2RC$) ve salınımı, rezonansı veren $\omega_0 = 1/\sqrt{LC}$ (ekrandan, 00:10:00).

Slayttaki özet tablosu şöyledir:

| Durum | Koşul | Çözüm biçimi |
|---|---|---|
| Aşırı sönümlü | $\alpha > \omega_0$ | $x(t) = X_1e^{s_1t} + X_2e^{s_2t} + X_3$ |
| Kritik sönümlü | $\alpha = \omega_0$ | $x(t) = e^{-\alpha t}(X_1t + X_2) + X_3$ |
| Az sönümlü | $\alpha < \omega_0$ | $x(t) = e^{-\alpha t}[X_1\cos(\omega_d t) + X_2\sin(\omega_d t)] + X_3$ |

DC kaynakta başlangıç durumu kestirilebilir; örneğin uzun süre devrede kalan bir kaynak kondansatörü kaynak gerilimine şarj eder. Bitişte de devrede başka bir DC kaynak varsa nereye gidileceği bilinir.

### 1.2 AC'de neden farklı bir yöntem gerekir?

Kaynak alternatif akım ya da gerilim olunca böyle sabit bir başlangıç ve bitiş noktasından söz edilemez. Alternatif sinyal, zaman içinde sürekli değişen bir sinyaldir. Bu yüzden bir modelleme yapılır: alternatif gerilimin belli bir genliği ve faz açısı vardır ve bu ikisi bir karmaşık sayıyla temsil edilir. Hoca bunu "boyut değiştirme" diye anlatır: sinyal boyutundan sayısal, karmaşık sayı biçimine geçilir. Karmaşık düzlemde gerçek eksen $\pm1$, sanal eksen $\pm j$ ile işaretlenir; kosinüs gerçek eksen, sinüs sanal eksen yönüyle ilişkilendirilir (ekrandan, 00:15:00).

Slayttaki ilke şudur: devredeki tek bağımsız kaynaklar sinüzoidalse ve geçici durumların hepsi (basamaklar, anahtarlar, darbeler) sönmüşse, devre başlangıç ve son koşulları belirlemeden cebirsel olarak (düğüm, çevre analizi) çözülebilir (ekrandan, 00:10:00).

Neden sinüzoidlerle uğraşıldığına dair slaytta üç gerekçe verilir (ekrandan, 00:15:00):

- Analog sinyallerin çoğu tasarım gereği bir ya da daha çok sinüzoidden oluşur: 60 Hz şebeke, 900 MHz hücresel telefon, 2,4 GHz kablosuz internet.
- Analog ya da sayısal bütün sinyaller sinüzoidlerin toplamı olarak incelenebilir (İşaretler ve Sistemler, Mühendislik Matematiği derslerinde görülecek).
- Pratik sistemlerin diferansiyel denklemlerini çıkarmak neredeyse imkânsız, çözmek zaman alıcıdır; karmaşık cebir ise yazılımlarla (ör. Matlab) çok hızlı yapılır.

Aynı slaytta bir kaynak ($V_s = 120\angle0^\circ$ V), $40\angle30^\circ\,\Omega$ empedans, $50\,\Omega$ ile seri $-j30\,\Omega$ ve $30\,\Omega$ ile seri $j40\,\Omega$ kollarından oluşan paralel bir devre, karmaşık empedanslarla çalışmaya örnek olarak gösterilir; derste çözülmez.

### 1.3 Günlük hayatta alternatif akım

Evlerdeki şebeke gerilimi alternatiftir. Hoca, alternatif akımın Tesla, doğru akımın Edison ile anıldığını hatırlatır ve alternatif akımın en büyük avantajını şöyle anlatır: DC gerilim çok uzaklara taşınmak istendiğinde hat boyunca azalır, sönümlenir; 5 V'luk bir sinyali araya tekrarlayıcılar konsa bile çok uzağa göndermek pratikte mümkün değildir. Alternatif sinyalde ise bir yarı periyotta artı, diğerinde eksi polarite vardır ama genlik ($V_m$) aynıdır; yalnız akımın yönü değişir. Bu da sinyalin daha uzağa verimli biçimde taşınmasını sağlar.

> **Ek bilgi (derste anlatılmadı):** Uzun mesafe iletimde AC'nin asıl tarihsel üstünlüğü, transformatörlerle gerilimin kolayca yükseltilip düşürülebilmesidir. Yüksek gerilimde aynı güç daha küçük akımla taşınır ve hattaki $I^2R$ kayıpları azalır.

### 1.4 Frekansın etkisi: osiloskop örneği

Alternatif sinyalin bir frekansı vardır: kabaca saniyede kaç kez yön değiştirdiğidir. Frekans, kondansatör ve bobin içeren devrelerde genlik ve faz bozulmalarına yol açar. Bu etkiyi göstermek için şu devre kullanılır (ekrandan, 00:20:00):

- Kaynak $v_s = \sin(2\pi f t)$ V (genlik $\pm1$ V).
- Kaynaktan sonra seri $235\,\Omega$ direnç.
- Çıkışta birbirine paralel $4{,}7$ nF kondansatör ve $1$ mH bobin; $v_o$ bu paralel kolun gerilimidir.

Osiloskopta sarı eğri giriş $v_s$, mavi eğri çıkış $v_o$'dır. 5 kHz'de (saniyede 5000 periyot) çıkışın genliği küçük kalır ve tepe noktaları girişinkinden farklı zamanlara düşer. 50 kHz'de (saniyede 50 000 periyot) ise çıkış neredeyse giriş genliğine ulaşır ve zamanda girişle örtüşmesi artar. İki durumda da giriş genliği aynıdır ($\pm1$ V); farkı yaratan yalnız frekanstır. Hocanın vardığı sonuç: AC'de kondansatörün şarjı ve bobinin manyetiklenmesi genliğe olduğu kadar frekansa da bağlıdır ve çıkışın girişe göre kayması frekanstan kaynaklanır.

<!-- BELİRSİZ: 50 kHz'lik osiloskop görüntüsü karelerde görülmedi; bu kısım anlatıma dayanır. -->

Sonra 10 kHz'lik bir giriş için tüm süreç gösterilir (ekrandan, 00:25:00):

- Sinüzoid fazöre dönüşür: $v_s = 1\cdot\sin(2\pi\cdot10^4t)$ V $\Rightarrow$ $V_s = 1{,}00e^{j0^\circ}$ V.
- KCL, KVL ve Ohm yasası fazörlerle çözülür: $V_o = 0{,}25e^{j40^\circ}$ V.
- Fazör tekrar sinüzoide döner: $v_o = 250\sin(2\pi\cdot10^4t + 40^\circ)$ mV.

$0^\circ$ ile $40^\circ$ arasındaki fark, giriş ile çıkış arasında $40^\circ$'lik bir kayma olduğunu söyler. Slayttaki vurgu: "Karmaşık cebir, elektrik mühendislerinin AC devreleri analiz etmek için kullandığı matematiktir." Karmaşık sayılar işlem yapmak için bir ara basamaktır; görselleştirmek için sonuç yeniden dalga biçimine çevrilir.

## 2. Karmaşık sayılar ve gösterim biçimleri

Bir karmaşık sayı $z = x + jy$ biçiminde yazılır: $x$ gerçek kısım (real part), $y$ sanal kısım (imaginary part), $j = \sqrt{-1}$. Aynı sayı üç biçimde gösterilebilir:

- Dikdörtgen (rectangular, koordinat düzlemi) form: $z = a + jb$.
- Kutupsal (polar, fazör) form: $z = r\angle\phi$. Burada $r$ noktanın merkezden uzaklığı (Pisagor uzaklığı), $\phi$ gerçek eksenle yaptığı açıdır.
- Üstel (exponential) form: $z = re^{j\phi}$.

Kutupsal ve üstel form aynı bilgiyi taşır; yalnız yazılışları farklıdır. Örnek olarak $M = 3 + 1j$ sayısı düzlemde gerçek kısmı 3, sanal kısmı 1 olan noktadır. Her gösterimin kendine göre avantajı vardır ve bunlar işlemlerde ortaya çıkar.

## 3. Karmaşık sayılarla işlemler

### 3.1 Toplama ve çıkarma (dikdörtgen form)

$X = a + jb$ ve $Y = c + jd$ ise $Z = X + Y$ için gerçek kısımlar ve sanal kısımlar ayrı ayrı toplanır (ekrandan, 00:30:00):

$$Z = (a+c) + j(b+d), \quad \mathrm{Re}(Z) = a+c, \quad \mathrm{Im}(Z) = b+d$$

Çıkarmada da $Z = (a-c) + j(b-d)$ olur. Grafikte bu, iki vektörün uç uca eklenmesidir (tip-to-tail). Örneğin $M = 3 + 1j$ ile $N = 2 - 2j$ toplanınca $5 - 1j$ çıkar.

Eşlenik (konjuge), sanal kısmın işaretinin değiştirilmesidir: $a + jb$'nin eşleniği $a - jb$'dir. Sayının gerçek eksene göre yansımasıdır ve bölmede kullanılır.

### 3.2 Çarpma ve bölme (dikdörtgen form)

Dikdörtgen formda çarpma dağılma ile yapılır:

$$(a+jb)(c+jd) = (ac - bd) + j(bc + ad)$$

Buradaki $-bd$ terimi, iki sanal kısmın çarpımındaki $j^2 = -1$'den gelir. Derste sayısal bir örnekte $3\cdot4 = 12$ teriminin hem normal eksi işaretten hem $j^2$'den gelen eksiyle artıya döndüğü gösterilir. Bölmede pay ve payda paydanın eşleniğiyle çarpılır; amaç paydadaki $j$'den kurtulmaktır:

$$\frac{a+jb}{c+jd} = \frac{(a+jb)(c-jd)}{c^2+d^2}$$

Dikdörtgen formda çarpma ve bölmenin işlem yükü fazladır; kutupsal formda ise çok basitleşir.

### 3.3 Fazörlerde çarpma ve bölme

Fazör gösteriminde toplama ve çıkarma yapılamaz, çünkü gerçek ve sanal kısımlar ayrı ayrı görünmez. Örneğin paralel kollardaki akımlar KCL ile toplanacaksa bunu dikdörtgen formda yapmak gerekir. Buna karşılık çarpma ve bölme çok kolaydır. $V = v\angle\phi$ ve $I = i\angle\theta$ ise (ekrandan, 00:35:00):

- Genlikler çarpılır ya da bölünür.
- Çarpmada açılar toplanır; bölmede paydanın açısı payın açısından çıkarılır.

$$P = VI = vi\angle(\phi+\theta), \qquad Z = \frac{V}{I} = \frac{v}{i}\angle(\phi-\theta)$$

Hoca örnek olarak gerilim ile akım çarpılınca güç, bölününce empedans bulunduğunu söyler.

### 3.4 Formlar arasında dönüşüm

Dikdörtgen formdan kutupsal forma geçiş için (ekrandan, 00:40:00):

$$|z| = \sqrt{a^2+b^2}, \qquad \tan\theta = \frac{b}{a} \;\Rightarrow\; \theta = \arctan\frac{b}{a}$$

Kutupsal ya da üstel formdan dikdörtgen forma geçiş Euler bağıntısıyla yapılır:

$$e^{j\theta} = \cos\theta + j\sin\theta, \qquad |z|e^{j\theta} = |z|\cos\theta + j|z|\sin\theta = a + jb$$

Yani $a = |z|\cos\theta$, $b = |z|\sin\theta$. Bu ifadeler kareleri alınıp toplanınca $a^2 + b^2 = |z|^2(\cos^2\theta + \sin^2\theta) = |z|^2$ çıkar; $|z| = \sqrt{a^2+b^2}$ bağıntısının kanıtı budur.

**Örnek (ekrandan, 00:40:00):** $M = 4 + j3$.

- $|z| = \sqrt{4^2 + 3^2} = \sqrt{16+9} = 5$. (Hoca burada $b^2$ yazarken $j$'yi almadığını, bu yüzden $+9$ olduğunu vurgular.)
- $\theta = \arctan(3/4) \approx 36{,}87^\circ \approx 37^\circ$ (3-4-5 üçgeni).
- Kutupsal: $M = 5\angle37^\circ$. Üstel: $M = 5e^{j37^\circ}$.
- Sinüs-kosinüs açılımı: $M = 5\cos37^\circ + j\,5\sin37^\circ$.

Derste hoca açıyı önce hatırlayamaz, sonra $37^\circ$ olduğunu doğrular.

Çarpma için dikdörtgen formda $(a_1+jb_1)(a_2+jb_2) = (a_1a_2 - b_1b_2) + j(a_1b_2 + a_2b_1)$ uzun yolu yerine kutupsal formda genlikler çarpılıp açılar toplanır; üstel formda da $e$'nin üsleri toplanır.

<!-- BELİRSİZ: Bu kısımdaki çarpma ve bölme örneklerinin slaytı karelerde görülmedi. Altyazıdan anlaşılan: bir sayı 3 ve 4 bileşenli (açısı arctan(4/3) ≈ 53°), diğeri 3 ve 3 bileşenli (açısı 45°); bölme örneğinde genlik 10/5 = 2 ve açı 53° − 45° = 8° bulunuyor. Çarpma örneğindeki genlik değeri altyazıdan kesin çıkmıyor. -->

> **Ders sonrası not:** Hoca bölme örneğinden sonra, sonuç açısı $-8^\circ$ çıksaydı "fazörde eksi gösterilmez, 180 ile tamamlayıp $172^\circ$ yazmak lazım" dedi. Bu doğru değildir: $-8^\circ$ geçerli bir fazör açısıdır ve $352^\circ$ ile eşdeğerdir. $172^\circ$ ise farklı bir fazördür ($-8^\circ$'nin $180^\circ$ ötesi, yani işaret değiştirilmiş hali).

### 3.5 Örnek: Ohm yasası (fazörle bölme)

Bir kaynak doğrudan bir bobine bağlı. Bobin gerilimi $v_L = -3\sqrt{3} + 3j$ mV, bobin akımı $i_L = 1 + j\sqrt{3}$ mA. İstenen $v_L/i_L$ oranıdır (ekrandan, 00:45:00):

$$\frac{v_L}{i_L} = \frac{|v_L|}{|i_L|}\angle(\theta_{VL} - \theta_{IL})$$

- Pay: $|v_L| = \sqrt{(3\sqrt{3})^2 + 3^2} = \sqrt{27+9} = 6$. Açı $\tan^{-1}\{1/(-\sqrt{3})\}$; gerçek kısım negatif, sanal kısım pozitif olduğundan ikinci çeyrek: $150^\circ$.
- Payda: $|i_L| = \sqrt{1^2 + (\sqrt{3})^2} = 2$. Açı $\tan^{-1}\sqrt{3} = 60^\circ$.
- Oran: $\dfrac{6\angle150^\circ}{2\angle60^\circ} = 3\angle90^\circ$ (mV/mA olduğundan birim Ω).

Hoca bunu fazörde yapmanın eşlenikle çarpmaktan çok daha kolay olduğunu söyler. Sonuçtaki $90^\circ$, gerilim ile akım arasında $90^\circ$'lik faz farkı olduğu anlamına gelir; bunun bobin için anlamı sonraki derste anlatılacaktır (python ile doğrulandı: $3\angle 90^\circ$).

> **Ek bilgi (derste anlatılmadı):** İdeal bir bobinin empedansı $Z_L = j\omega L$ olduğundan gerilimi akımdan her zaman $90^\circ$ öndedir; bu örnekteki $3\angle90^\circ\,\Omega$, $\omega L = 3\,\Omega$ olan bir bobine karşılık gelir.

Bir başka örnekte gerilim ve akım verilip güç isteniyor ve akımın eşleniği (ör. $6 - 7j$) ile çarpılarak hesaplanıyor; hoca bunun önce çarpıp sonra kutupsala geçerek ya da önce ikisini kutupsala çevirip çarparak yapılabileceğini söyler.

<!-- BELİRSİZ: Güç örneğindeki gerilim ve akım değerleri karelerde görülmedi. -->

Özetle: toplama ve çıkarma için dikdörtgen form, çarpma ve bölme için kutupsal form kullanılır.

## 4. Alternatif akımın karakteristik büyüklükleri

### 4.1 Alternatif akım nedir?

Alternatif akım, yönü sürekli değişen akımdır. Slayttaki çizimde A bölgesinde yükler iletkende bir yönde, B bölgesinde ters yönde hareket eder (ekrandan, 00:50:00). Akımın yönünün değişmesi genlikle ilgili değildir; gerilim seviyesi aynı kalır, yalnız yön değişir.

Sinüzoidal gerilim:

$$v(t) = V_m\sin(\omega t + \phi_0)$$

- $V_m$: genlik (V).
- $\phi_0$: faz (radyan); sinyalin faz bilgisini verir.
- $\omega$: açısal frekans (rad/s); frekans bilgisini verir.
- $T$: periyot (s).
- $f$: frekans (çevrim/s) $= 1/T = \omega/2\pi$.

Ayrıca $V_m\sin(\omega t+\phi_0) = V_m\cos(\omega t+\phi_0-\pi/2)$ (ekrandan, 00:50:00).

### 4.2 Frekans ve periyot

Frekans, bir saniye içinde aynı desenin (periyodun) kaç kez görüldüğüdür; saniyede kaç kez tekrar ettiği diye yorumlanır. $\omega = 2\pi f$ olduğundan, sinyal ifadesinde $\omega$ verildiyse $f = \omega/2\pi$ ile frekans bulunur. Frekans doğrudan da verilebilir: saniyede 100 000 kez tekrar eden sinyal 100 kHz'tir.

Periyot, bir desenin (başlangıçtan aynı noktaya dönüşe kadar) kaç saniyede tamamlandığıdır. Periyot 100 ms ise saniyede 10 kez tekrar eder, frekans 10 Hz olur. Periyot illa sıfır geçişinden ölçülmek zorunda değildir; tepeden tepeye de alınabilir, yeter ki başlangıç ve bitiş aynı noktaya denk gelsin.

Hoca sık karıştırılan bir noktayı vurgular: periyodu uzun ($T_1 > T_2$) olan sinyalin frekansı küçüktür ($f_1 < f_2$), çünkü bir saniyede daha az tekrar eder. Frekansı yüksek demek periyodu kısa demektir.

**Örnek (ekrandan, 00:55:00):** $v(t) = 5\sin(377t)$ V.

- $\omega = 377$ rad/s. $2\cdot3{,}14\cdot f = 377 \Rightarrow f \approx 60$ Hz. Bir saniyede bu desenden 60 tane görülür.
- $T = 1/f = 1/60 \approx 0{,}0167$ s $= 16{,}7$ ms. (Hoca önce 0,16 s der, sonra 0,016 s, yani yaklaşık 16 ms diye düzeltir; slayttaki değer 16,7 ms'dir.)

Amerika'da şebeke frekansı 60 Hz, Türkiye ve Avrupa'da 50 Hz'tir; bazı cihazlarda bu fark sorun yarattığı için dönüştürücü adaptörler kullanılır.

### 4.3 Açısal frekans

Açısal frekans $\omega = 2\pi f$, sinüs içindeki $\omega t$ teriminin katsayısıdır; birimi rad/s'dir. Hoca bunu, karmaşık düzlemde saniyede kaç tur atıldığı biçiminde yorumlar. Hesap makineleri çoğunlukla sinüsü derece cinsinden hesaplar; bu durumda radyan dereceye çevrilmelidir: 1 rad $\approx 57{,}3^\circ$. Gerekirse açı $360^\circ$'ye göre (mod 360) indirgenir.

### 4.4 Genlik: tepe ve tepeden tepeye

$5\sin(\cdot)$ V denince tepe (peak) değer 5 V'tur, sinyal $+5$ V ile $-5$ V arasında salınır. Tepeden tepeye (peak-to-peak) değer $2V_m = 10$ V'tur. Sinüs verilirken genelde tepe değer yazılır; tepeden tepeye sorulursa iki katı söylenir.

### 4.5 Ani değer

AC'nin DC gibi analiz edilememesinin nedeni anlık olarak değişen değerler içermesidir. Ani değer, sinüzoidin belirli bir andaki değeridir (ekrandan, 01:05:00).

**Örnek:** $v(t) = 5\,\mathrm{V}\sin[(377\ \mathrm{rad/s})t]$.

- $t = 0$: $377\cdot0 = 0$ rad, $\sin 0 = 0$, $v = 0$ V.
- $t = 10$ ms: $377\cdot0{,}01 = 3{,}77$ rad. Hesap makinesi radyanla çalışmıyorsa dereceye çevrilir: $3{,}77\cdot57{,}3^\circ \approx 216^\circ$. $\sin216^\circ \approx -0{,}588$. $v = 5\cdot(-0{,}588) \approx -2{,}94$ V.

Periyot 16,7 ms, yarısı yaklaşık 8,3 ms olduğundan 10 ms sinyalin negatif yarısına düşer; sonuç grafikle uyumludur (python ile doğrulandı).

> **Ders sonrası not:** Hoca hesap sırasında "bir radyan 53 derece" dedi ve sonucu "2,90" diye okudu. Doğrusu 1 rad $\approx 57{,}3^\circ$ ve $v(10\,\mathrm{ms}) \approx -2{,}94$ V'tur (slayttaki değer de budur).

### 4.6 Ortalama değer ve DC ofset

Saf bir sinüsün ortalaması sıfırdır, çünkü pozitif yarı negatif yarıyı götürür. Devreye sinüs kaynağıyla seri bir DC kaynak (pil) eklenirse gerilim $5\sin(377t) + 5$ gibi olur; DC ofset sinyali yukarı öteler. Bu durumda ortalama yalnız DC ofsete eşit çıkar. Bu yüzden ortalama değer, sinyalde DC ofset olup olmadığını anlamak için kullanılır. Gürültülü bir sinüste ortalama sıfırdan biraz sapabilir.

### 4.7 RMS değer

RMS değer, tepe değerin $1/\sqrt{2} \approx 0{,}707$ katıdır. Ölçü aletleri genellikle RMS değeri okur.

> **Ders sonrası not:** Hoca "220 voltun RMS'i aslında 1,4×220, yaklaşık 310 V" dedi. Doğrusu: evlerdeki 220 V zaten RMS değeridir; tepe değeri $\sqrt{2}\cdot220 \approx 311$ V'tur. Hocanın ardından söylediği "şebekeden gelen yaklaşık 310 V'luk tepe değerin 0,7 katı 220 V eder" ifadesi bu düzeltmeyle uyumludur.

## 5. Faz açısı: önde ve geride olma

### 5.1 Faz açısı ve karşılaştırma koşulu

Hoca faz açısını dersin en önemli kısmı olarak sunar. Kondansatör ya da bobin, kaynaktaki sinyali şarj ve deşarj sırasında kaydırabilir; dersin başındaki osiloskop örneği bunu göstermişti. Kayma sinyali geriye atabilir (lagging) ya da ileri taşıyabilir (leading).

> **Hocanın vurgusu:** AC devre analizinin bütün olayı fazdaki kaymaların nasıl oluştuğudur; kondansatör ve bobin bir kayma yaşatır ve bu kaymanın nasıl analiz edileceği önemlidir.

$\sin(\omega t + \phi)$ ifadesindeki $\phi$ faz açısıdır. $5\sin(377t)$ sinyali sıfırdan başladığı için $\phi = 0$'dır. Kayma olunca sinyal $+\phi$ ya da $-\phi$ kadar sola ya da sağa kayar. İki sinyal (ör. $v_{in}$ ve kondansatör gerilimi $v_C$) karşılaştırılırken ilk koşul frekanslarının aynı olmasıdır. Farklı frekanslı iki sinyal üst üste binerek başka bir dalga biçimi oluşturabilir ama aralarında bir faz açısı tanımlanamaz.

### 5.2 Zaman kaymasından faz açısı

Slayttaki örnekte üç sinyal çizilidir; mavi olan (sinyal 1) referanstır. Önce frekanslar kontrol edilir: üçünün de periyodu 500 birimdir (sinyal 2'nin bir periyodu 40'tan 540'a, sinyal 3'ünki $-20$'den 480'e kadar sürer). Frekanslar aynı olduğundan karşılaştırma yapılabilir (ekrandan, 01:25:00).

Referansın açısal frekansı $\omega = 2\pi/T = 2\pi/500 \approx 12{,}6$ mrad/s. Zaman farkı $\Delta t$ radyana şöyle çevrilir:

$$\phi = -2\pi\frac{\Delta t}{T} \quad \text{(radyan)}, \qquad \phi = -360^\circ\frac{\Delta t}{T} \quad \text{(derece)}$$

- **Sinyal 2:** $\Delta t = 40$. $\phi = -2\pi\cdot40/500 \approx -0{,}502$ rad $= -28{,}8^\circ$. Sinyal: $V(t) = 5\sin[(12{,}6\ \mathrm{mrad/s})t - 28{,}8^\circ]$. Faz negatif olduğundan sinyal 2, sinyal 1'in gerisindedir (lag); sıfıra sinyal 1'den daha geç ulaşır.
- **Sinyal 3:** Sıfır geçişi 480'dedir, yani bir sonraki referans sıfır geçişinden (500) 20 birim öncedir. $\phi = 2\pi\cdot20/500 \approx 0{,}251$ rad $= 14{,}4^\circ$. Sinyal: $V(t) = 5\sin[(12{,}6\ \mathrm{mrad/s})t + 14{,}4^\circ]$. Faz pozitif olduğundan sinyal 3, sinyal 1'in önündedir (lead); sıfıra daha erken ulaşır.

Derste hoca sinyal 3 için önce $\Delta t = 480$ ile hesaplamaya başlar ve sonucun beklenenden farklı çıktığını görür; sonra bunun açının $360^\circ$ ile sınırlandırılmamasından kaynaklandığını söyler. Gerçekten $-2\pi\cdot480/500 \approx -6{,}03$ rad'a $2\pi$ eklenince $0{,}251$ rad elde edilir (ara adım eklendi; python ile doğrulandı).

> **Hocanın vurgusu:** Grafikteki eğrilerin konumuna aldanmayın (slayttaki başlık: "Don't get fooled by the positions of the curves on the graph!").

### 5.3 Önde/geride kuralı

Frekanslar eşitse, ilgili sinyalin faz açısı referansa göre pozitifse sinyal referansın önündedir (lead), negatifse gerisindedir (lag). Ancak karşılaştırmadan önce iki sinyalin aynı fonksiyonla (sinüs ya da kosinüs) ve aynı genlik işaretiyle yazılmış olması gerekir.

## 6. Sinüs ve kosinüs arasında dönüşüm, faz karşılaştırma

### 6.1 Sinüs ile kosinüs arasındaki faz

$v_1(t) = 1\,\mathrm{V}\sin(\omega t)$ ve $v_2(t) = 1\,\mathrm{V}\cos(\omega t)$ alınsın (ekrandan, 01:35:00). Sinüs maksimumuna $\omega t = 90^\circ$'de, kosinüs $\omega t = 0^\circ$'de ulaşır. Kosinüs sıfıra sinüsten önce ulaştığı için sinüs kosinüsün $90^\circ$ gerisindedir. Bu yüzden:

- Sinüsü kosinüsle örtüştürmek için: $v_1(t) = 1\,\mathrm{V}\cos(\omega t - 90^\circ)$.
- Kosinüsü sinüsle örtüştürmek için: $v_2(t) = 1\,\mathrm{V}\sin(\omega t + 90^\circ)$.

Kısacası sinüsten kosinüse geçerken $-90^\circ$, kosinüsten sinüse geçerken $+90^\circ$ eklenir.

### 6.2 Örnek: sinüs ile eksi kosinüsün karşılaştırılması

$v_1(t) = 6\,\mathrm{V}\sin(20t + 40^\circ)$ ve $v_2(t) = -4\,\mathrm{V}\cos(20t + 20^\circ)$ (ekrandan, 01:30:00). Frekanslar aynı (20 rad/s).

**Kosinüs formunu kullanarak:**

- $v_1(t) = 6\cos(20t + 40^\circ - 90^\circ) = 6\cos(20t - 50^\circ)$.
- $v_2$'nin genliği negatif; $180^\circ$ kaydırılarak pozitif yapılır. $+180^\circ$ seçilseydi açı $200^\circ$ olurdu; faz açısı genelde $\pm180^\circ$ içinde tutulduğu için $-180^\circ$ seçilir: $v_2(t) = 4\cos(20t + 20^\circ - 180^\circ) = 4\cos(20t - 160^\circ)$.
- Artık ikisi de pozitif genlikli kosinüstür. $-50^\circ$ ile $-160^\circ$ karşılaştırılır: $v_2$ daha negatif olduğundan $v_2$, $v_1$'in gerisindedir; $v_1$ öndedir. Faz farkı $-50^\circ - (-160^\circ) = 110^\circ$.

**Sinüs formunu kullanarak:**

- $v_1(t) = 6\sin(20t + 40^\circ)$ olduğu gibi kalır.
- $v_2$ kosinüsten sinüse çevrilir: $-4\sin(20t + 20^\circ + 90^\circ) = -4\sin(20t + 110^\circ)$. Eksi işaret için $-180^\circ$: $4\sin(20t + 110^\circ - 180^\circ) = 4\sin(20t - 70^\circ)$.
- Faz farkı $40^\circ - (-70^\circ) = 110^\circ$, $v_1$ öndedir.

İki yol aynı sonucu verir (python ile doğrulandı). Slaytta $v_2$ ayrıca $4\sin(20t + 20^\circ - 90^\circ)$ biçiminde de yazılmıştır; bu da $-\cos x = \sin(x - 90^\circ)$ özdeşliğinden aynı sonuca ($4\sin(20t - 70^\circ)$) götürür.

Aynı genlikli iki sinüsten biri pozitif biri negatifse, işareti düzeltmek için $\pm180^\circ$ eklenir; hangisinin seçileceği, sonuç açının $\pm180^\circ$ aralığında kalmasına göre belirlenir.

### 6.3 Örnek: $\pm180^\circ$ seçiminin önemi

İki sinyal: $v_1 = 1\,\mathrm{V}\sin(\omega t + 10^\circ)$ (sıfıra göre $10^\circ$ önde) ve $v_2 = -1\,\mathrm{V}\cos(\omega t - 30^\circ)$ (sıfıra göre $30^\circ$ geride).

> **Hocanın vurgusu:** Bu açılara doğrudan bakıp "$v_2$, $v_1$'in gerisindedir" denemez; hem fonksiyonlar (sinüs/kosinüs) hem genlik işaretleri uyuşmuyor. Önce birini diğerine çevirmek gerekir.

- $v_1$ kosinüse çevrilir: $v_1 = 1\,\mathrm{V}\cos(\omega t + 10^\circ - 90^\circ) = \cos(\omega t - 80^\circ)$.
- $v_2$'nin eksi işareti için $\pm180^\circ$ gerekir. $+180^\circ$ seçilirse $v_2 = \cos(\omega t + 150^\circ)$ olur; ama bir sonraki adımda fark $150^\circ - (-80^\circ) = 230^\circ$ çıkar, $180^\circ$'yi aşar. Bu yüzden bir sonraki adım düşünülerek $-180^\circ$ seçilir: $v_2 = \cos(\omega t - 210^\circ)$.
- Fark: $-80^\circ - (-210^\circ) = 130^\circ$. $v_2$, $v_1$'in $130^\circ$ gerisindedir; $v_1$ öndedir (python ile doğrulandı).

Aynı örneğin bir değişik biçiminde işaret farkı öteki sinyaldedir: sinüs kosinüse çevrilip ($-90^\circ$) eksi işaret için $+180^\circ$ eklenince açı $100^\circ$ olur ($-180^\circ$ seçilseydi $-260^\circ$ olup sonraki adımda $180^\circ$ sınırı aşılırdı). Diğer sinyal $-30^\circ$'de kalır; fark yine $130^\circ$ ve $v_1$ öndedir.

<!-- BELİRSİZ: Bu iki örneğin slaytları karelerde görülmedi; ifadeler altyazıdan kuruldu. İkinci varyantın tam ifadesi büyük olasılıkla v1 = -1 V sin(ωt + 10°), v2 = 1 V cos(ωt - 30°) biçimindedir. -->

### 6.4 Dönüşüm tablosu ve karşılaştırma adımları

Slayttaki dönüşüm tablosu (ekrandan, 01:40:00):

| İfade | Eşdeğeri |
|---|---|
| $A\sin(\omega t+\phi)$ | $A\cos(\omega t+\phi-90^\circ)$ |
| $-A\sin(\omega t+\phi)$ | $A\sin(\omega t+\phi+180^\circ)$ ya da $A\sin(\omega t+\phi-180^\circ)$ |
| $-A\cos(\omega t+\phi)$ | $A\cos(\omega t+\phi+180^\circ)$ ya da $A\cos(\omega t+\phi-180^\circ)$ |
| $A\sin(\omega t+\phi)$ | $A\sin(\omega t+\phi-360^\circ)$ ya da $A\sin(\omega t+\phi+360^\circ)$ |
| $A\cos(\omega t+\phi)$ | $A\cos(\omega t+\phi-360^\circ)$ ya da $A\cos(\omega t+\phi+360^\circ)$ |

İki sinyali karşılaştırırken izlenecek sıra:

1. Açısal frekansların ($\omega$) eşit olduğu kontrol edilir.
2. İki sinyal aynı trigonometrik fonksiyona (sinüs ya da kosinüs) getirilir.
3. Genliklerin işaretleri aynı yapılır.
4. $\pm180^\circ$ seçimi faz farkı $180^\circ$'yi aşmayacak biçimde yapılır.
5. İki açı birbirinden çıkarılarak faz farkı ve hangi sinyalin önde olduğu bulunur.

## 7. Fazör gösterimi

### 7.1 Dikdörtgen formdan fazöre

Dikdörtgen formdaki $a + jb$ için genlik Pisagor bağıntısından ($V_m = \sqrt{a^2+b^2}$), açı $\arctan(b/a)$'dan bulunur. Özel durumlar:

- Sanal kısım yoksa (yalnız pozitif gerçek sayı) açı $0^\circ$; negatif gerçek sayı için $180^\circ$.
- Yalnız sanal kısım varsa: pozitifse $90^\circ$, negatifse $-90^\circ$ (dikdörtgen karşılığı $\pm jV_m$).

Ters yönde $V_m e^{j\phi} = V_m(\cos\phi + j\sin\phi)$; gerçek kısım $V_m\cos\phi$, sanal kısım $V_m\sin\phi$'dir.

Derste dikdörtgen formda verilen bir gerilim için (gerçek kısım 5, sanal kısım 3 olan) genliğin $\sqrt{5^2+3^2}$, açının $\arctan(3/5)$ olduğu söylenir; akım ve empedans için de hesap aynıdır.

### 7.2 Zaman fonksiyonundan fazöre

> **Hocanın vurgusu:** Fazör gösteriminde açı kosinüs açısı olarak alınır; sinyal önce kosinüse çevrilmeli, kosinüsün açısı kullanılmalıdır.

- $V_m\cos(\omega t + \phi) \rightarrow V_m\angle\phi$.
- $V_m\sin(\omega t + \phi) = V_m\cos(\omega t + \phi - 90^\circ) \rightarrow V_m\angle(\phi - 90^\circ)$.

Fazörde $\omega t$ kısmı yazılmaz; yalnız genlik ve faz açısı taşınır.

**Örnek 1 (ekrandan, 01:45:00):** $3\,\mathrm{V}\sin(100t + 20^\circ)$. Kosinüse çevrilir: $3\cos(100t + 20^\circ - 90^\circ) = 3\cos(100t - 70^\circ)$. Fazör: $3\,\mathrm{V}\angle-70^\circ$.

**Örnek 2 (ekrandan, 01:45:00):** $7\,\mathrm{A}\sin(350t - 100^\circ)$.

- Kosinüse çevirme: $7\cos(350t - 100^\circ - 90^\circ) = 7\cos(350t - 190^\circ)$.
- $-190^\circ$, $\pm180^\circ$ aralığının dışındadır. $180^\circ$ eklenince $-7\cos(350t - 10^\circ)$ olur, ama genlik negatif çıkar.
- Bir $180^\circ$ daha eklenerek işaret düzeltilir: $7\cos(350t + 170^\circ)$.
- Fazör: $7\,\mathrm{A}\angle170^\circ$ (python ile doğrulandı).

## 8. Sinyallerin fonksiyonlarla ifadesi

Önceki derslerde anahtarlamayı modellemek için kullanılan basamak fonksiyonu, sinyalleri matematiksel olarak yazmak için de kullanılır. Örneğin $t_0$ anında 3 birim yükselen bir sinyal $3u(t - t_0)$ ile başlatılır; bu terim tek başına sonsuza kadar sürer. $t_1$ anında sinyal düşürülmek istenirse $-2u(t - t_1)$ gibi bir terim eklenir, $t_2$ anında da başka bir basamakla sıfırlanır.

<!-- BELİRSİZ: Basamak fonksiyonlu örneğin tam sinyal seviyeleri karelerde görülmedi; altyazıda seviyeler net değil. -->

Rampa fonksiyonu $r(t - t_0)$, $t_0$ anından sonra doğrusal artan bir sinyaldir. Bir rampayı durdurmak için $-r(t - t_1)$ eklenirse sinyal sabit kalır; $-2r(t - t_1)$ eklenirse aynı eğimle aşağı inmeye başlar. $t_2$ anında tekrar $+r(t - t_2)$ eklenince sıfırda durur. Böylece üçgen dalga elde edilir (ekrandan, 01:50:00):

$$r(t - t_0) - 2r(t - t_1) + r(t - t_2)$$

Farklı dalga biçimleri bu şekilde fonksiyonların birleşimiyle üretilebilir. Ayrıca birden çok sinüzoid (harmonik) toplanarak, örneğin 20 terim alınarak başka bir dalga biçimi oluşturulabileceği bir örnek gösterilir; hoca bu konuya ayrıntılı girmez. Özetle bir sinyal bir fonksiyonla ifade edilebilir ve fonksiyondan sinyal üretilebilir.

## 9. Problem çözümü: aşırı sönümlü paralel RLC devresi

Dersin ikinci bölümünde önceki haftanın RLC (DC kaynaklı geçici durum) konusuyla ilgili ders kitabından bir örnek, ekran paylaşımıyla adım adım çözülür.

### 9.1 Soru

Devrede 150 V'luk bir kaynak, 300 Ω ve 200 Ω dirençler, 5 mH bobin ve 20 nF kondansatör vardır. Anahtar uzun süre bir konumda kalmış, sonra $t = 0$'da konum değiştirmiştir. Anahtarlamadan sonra bobine ya da kondansatöre bağlı hiçbir kaynak kalmaz; kondansatör 200 Ω direnç ve 5 mH bobinle paralel kalır. İstenen, anahtarlamadan sonra kondansatör gerilimi $v_C(t)$'dir (ekrandan, 02:15:00).

<!-- BELİRSİZ: Devre şeması karelerde görülmedi. Anlatımda anahtarın "uzun süre açık kalıp kapatıldığı" söyleniyor; ekrandaki çözüm metni ise anahtar konum değiştirince kaynağın devreden ayrıldığını belirtiyor. Bağlantılar ekrandaki çözüm metninden çıkarıldı. -->

### 9.2 Sönüm türünün belirlenmesi

RLC sorularında ilk iş sönüm derecesine bakmaktır: aşırı, kritik ya da az sönümlü mü? Bunun için $\alpha$ (sönüm katsayısı) ve $\omega_0$ (rezonans frekansı) hesaplanır (ekrandan, 02:15:00):

$$\alpha = \frac{1}{2RC} = \frac{1}{2\cdot200\cdot20\times10^{-9}} = 125\,000\ \mathrm{s^{-1}}$$

$$\omega_0 = \frac{1}{\sqrt{LC}} = \frac{1}{\sqrt{5\times10^{-3}\cdot20\times10^{-9}}} = 100\,000\ \mathrm{rad/s}$$

$\alpha > \omega_0$ olduğundan devre aşırı sönümlüdür (overdamped). Karakteristik kökler (ikinci dereceden denklemin kök formülünün uyarlanmış hali):

$$s_1 = -\alpha + \sqrt{\alpha^2 - \omega_0^2} = -50\,000\ \mathrm{s^{-1}}, \qquad s_2 = -\alpha - \sqrt{\alpha^2 - \omega_0^2} = -200\,000\ \mathrm{s^{-1}}$$

Beklenen kondansatör gerilimi:

$$v_C(t) = A_1e^{s_1t} + A_2e^{s_2t} = A_1e^{-50\,000t} + A_2e^{-200\,000t}$$

Bu ifadede bilinmeyen yalnız $A_1$ ve $A_2$'dir; bunlar için iki başlangıç koşulu gerekir.

### 9.3 Anahtarlamadan önce ($t = 0^-$)

Anahtarlama anında devredeki değerler bir anda değişmez. Bu yüzden anahtarlamadan hemen önceki ($0^-$), anahtarlama anındaki ($0$) ve hemen sonraki ($0^+$) kondansatör gerilimi ve bobin akımı eşit kabul edilebilir.

$t = 0^-$'da devre uzun süre DC'de kaldığı için "dondurulur": bobin kısa devre, kondansatör açık devre yapılır. 150 V kaynak, seri bağlı 300 Ω ve 200 Ω üzerinden akım sürer (ekrandan, 02:20:00):

$$i_L(0^-) = -\frac{150}{200 + 300} = -300\ \mathrm{mA} = -0{,}3\ \mathrm{A}$$

(Eksi işaret, bobin akımının seçilen referans yönüne göre ters aktığını gösterir.) Kondansatör gerilimi 200 Ω direncin gerilimine eşittir; gerilim bölücüden:

$$v_C(0^-) = 150\cdot\frac{200}{200 + 300} = 60\ \mathrm{V}$$

Süreklilikten $v_C(0^+) = v_C(0^-) = 60$ V ve $i_L(0^+) = i_L(0^-) = -0{,}3$ A.

### 9.4 Kondansatör akımı ve KCL

Kondansatör akımı, kapasite ile gerilimin zamana göre türevinin çarpımıdır: $i_C = C\,dv_C/dt$. Akım birim zamanda geçen yük miktarı olduğundan, biriken gerilimin türevi alınıp $C$ ile çarpılır.

$v_C(t)$ ifadesinin türevi (ekrandan, 02:25:00):

$$\frac{dv_C}{dt} = -50\,000A_1e^{-50\,000t} - 200\,000A_2e^{-200\,000t}$$

$t = 0^+$'daki eşdeğer devrede bobin $-0{,}3$ A'lik akım kaynağı, kondansatör 60 V'luk gerilim kaynağı gibi gösterilir; 200 Ω direnç bunlarla paraleldir. Üst düğüme KCL uygulanır; üç akımın da düğümden çıkan yönde tanımlandığı kabul edilirse $i_C + i_L + i_R = 0$ olur (ekrandan, 02:30:00):

$$i_C(0^+) = -i_L(0^+) - i_R(0^+) = 0{,}3 - \frac{v_C(0^+)}{200} = 0{,}3 - \frac{60}{200} = 0$$

### 9.5 $A_1$ ve $A_2$'nin bulunması

Birinci koşul: $t = 0$'da üstel çarpanların hepsi 1 olur.

$$v_C(0) = A_1 + A_2 = 60$$

İkinci koşul: $i_C(0^+) = C\,(dv_C/dt)|_{t=0} = 0$, $C = 20\ \mathrm{nF} = 20\times10^{-9}$ F sıfırdan farklı olduğundan:

$$-50\,000A_1 - 200\,000A_2 = 0 \;\Rightarrow\; A_1 = -4A_2$$

Yerine konunca $-4A_2 + A_2 = 60 \Rightarrow A_2 = -20$, $A_1 = 80$ (ara adım eklendi; python ile doğrulandı). Sonuç:

$$v_C(t) = 80e^{-50\,000t} - 20e^{-200\,000t}\ \mathrm{V}, \quad t > 0$$

<!-- BELİRSİZ: A1 ve A2'nin sayısal değerleri derste sesli söylenmedi ve bu kısmın karesi görülmedi; değerler iki denklemden hesaplandı. -->

### 9.6 Bu tür soruların adımları

Oturumun sonunda çözüm yolu toparlanır:

1. $\alpha$ ve $\omega_0$ hesaplanıp devrenin sönüm türü belirlenir.
2. Sönüm türüne uygun $v_C(t)$ (ya da istenen büyüklük) ifadesi yazılır, $s_1$ ve $s_2$ yerine konur.
3. Anahtarlamadan hemen önce, anında ve hemen sonra kondansatör gerilimi ve bobin akımının eşit olduğu kabul edilir; $t = 0^-$ devresinden bu değerler bulunur.
4. Devrenin akımları KCL ile yazılır, $i_C = C\,dv_C/dt$ ile türev koşulu elde edilir.
5. İki denklemden $A_1$ ve $A_2$ (ya da istenen diğer parametre) bulunur.

## Örnek Sorular

**Soru 1** (ekrandan, 00:45:00): Bir bobinin gerilimi $v_L = -3\sqrt{3} + 3j$ mV, akımı $i_L = 1 + j\sqrt{3}$ mA'dir. $v_L/i_L$ oranını bulun.

> **Çözüm:** $|v_L| = \sqrt{27 + 9} = 6$, açı ikinci çeyrekte $150^\circ$; $|i_L| = \sqrt{1 + 3} = 2$, açı $60^\circ$. $v_L/i_L = 6\angle150^\circ / 2\angle60^\circ = 3\angle90^\circ\ \Omega$.

**Soru 2** (ekrandan, 00:40:00): $M = 4 + j3$ sayısını kutupsal, üstel ve sinüs-kosinüs biçiminde yazın.

> **Çözüm:** $|z| = \sqrt{16 + 9} = 5$, $\theta = \arctan(3/4) \approx 37^\circ$. $M = 5\angle37^\circ = 5e^{j37^\circ} = 5\cos37^\circ + j\,5\sin37^\circ$.

**Soru 3** (ekrandan, 00:55:00): $v(t) = 5\sin(377t)$ V sinyalinin frekansını ve periyodunu bulun.

> **Çözüm:** $f = 377/(2\pi) \approx 60$ Hz, $T = 1/f \approx 16{,}7$ ms.

**Soru 4** (ekrandan, 01:05:00): $v(t) = 5\sin(377t)$ V için $t = 0$ ve $t = 10$ ms'deki ani değerleri bulun.

> **Çözüm:** $t = 0$'da $0$ V. $t = 10$ ms'de $3{,}77$ rad $\approx 216^\circ$, $5\sin216^\circ \approx -2{,}94$ V.

**Soru 5** (ekrandan, 01:25:00): Periyodu 500 birim olan referans sinyale göre biri 40 birim geç, diğeri 20 birim erken sıfırdan geçen iki sinyalin faz açılarını bulun ve önde/geride olduklarını belirtin.

> **Çözüm:** $\phi_2 = -2\pi\cdot40/500 \approx -0{,}502$ rad $= -28{,}8^\circ$ (geride); $\phi_3 = 2\pi\cdot20/500 \approx 0{,}251$ rad $= 14{,}4^\circ$ (önde).

**Soru 6** (ekrandan, 01:30:00): $v_1(t) = 6\sin(20t + 40^\circ)$ V ve $v_2(t) = -4\cos(20t + 20^\circ)$ V arasındaki faz açısını bulun; hangisi önde?

> **Çözüm:** $v_1 = 6\cos(20t - 50^\circ)$, $v_2 = 4\cos(20t - 160^\circ)$. Faz farkı $110^\circ$, $v_1$ öndedir. Sinüs formunda da $v_2 = 4\sin(20t - 70^\circ)$ ile aynı sonuç çıkar.

**Soru 7** (derste sözlü, 01:35:50): $v_1 = 1\,\mathrm{V}\sin(\omega t + 10^\circ)$ ve $v_2 = -1\,\mathrm{V}\cos(\omega t - 30^\circ)$ sinyallerinden hangisi önde, faz farkı ne kadar?

> **Çözüm:** $v_1 = \cos(\omega t - 80^\circ)$, $v_2 = \cos(\omega t - 210^\circ)$. Faz farkı $130^\circ$, $v_1$ öndedir.

**Soru 8** (ekrandan, 01:45:00): $3\,\mathrm{V}\sin(100t + 20^\circ)$ ve $7\,\mathrm{A}\sin(350t - 100^\circ)$ sinüzoidlerini fazör olarak yazın.

> **Çözüm:** $3\cos(100t - 70^\circ) \rightarrow 3\,\mathrm{V}\angle-70^\circ$; $7\cos(350t + 170^\circ) \rightarrow 7\,\mathrm{A}\angle170^\circ$.

**Soru 9** (ekrandan, 02:15:00): 150 V kaynak, 300 Ω ve 200 Ω dirençler, 5 mH bobin ve 20 nF kondansatörden oluşan devrede anahtar uzun süre bir konumda kaldıktan sonra $t = 0$'da konum değiştiriyor ve kondansatör 200 Ω ile 5 mH'ye paralel, kaynaksız kalıyor. $v_C(t)$'yi bulun.

> **Çözüm:** $\alpha = 125\,000\ \mathrm{s^{-1}}$, $\omega_0 = 100\,000$ rad/s, aşırı sönümlü; $s_1 = -50\,000$, $s_2 = -200\,000$. $i_L(0^-) = -0{,}3$ A, $v_C(0^-) = 60$ V; KCL'den $i_C(0^+) = 0$. $A_1 + A_2 = 60$, $-50\,000A_1 - 200\,000A_2 = 0$ $\Rightarrow$ $A_1 = 80$, $A_2 = -20$. $v_C(t) = 80e^{-50\,000t} - 20e^{-200\,000t}$ V. (Son sayısal değerler derste söylenmedi, iki denklemden hesaplandı.)

## Dersin Toparlaması

Bu derste DC geçici durum analizinden sinüzoidal (AC) analize geçişin temeli atıldı. Sinüzoidal kaynaklı devrelerde başlangıç ve son değerler sabit olmadığı için sinyaller karmaşık sayılarla, yani fazörlerle temsil edilir; böylece KCL, KVL ve Ohm yasası diferansiyel denklem kurmadan cebirsel olarak uygulanabilir. Karmaşık sayıların dikdörtgen, kutupsal ve üstel biçimleri, aralarındaki dönüşümler ve hangi işlemin hangi biçimde kolay olduğu (toplama dikdörtgen, çarpma ve bölme kutupsal) tekrar edildi. Ardından sinüzoidin genlik, frekans, periyot, açısal frekans, tepe ve tepeden tepeye değer, ani değer, ortalama değer ve RMS değeri tanımlandı. Dersin ağırlık noktası faz açısıydı: iki sinyalin fazını karşılaştırmak için frekansların eşit olması, aynı trigonometrik fonksiyonla ve aynı genlik işaretiyle yazılmaları, $\pm180^\circ$ seçiminin faz farkını $180^\circ$ içinde tutacak biçimde yapılması gerekir. Fazör açısının kosinüse göre yazıldığı da örneklerle gösterildi. Bir sonraki adım, kondansatör ve bobinin AC devrelerde fazı nasıl kaydırdığının incelenmesidir.

İkinci bölümde, önceki haftanın konusu olan RLC geçici durumuna ait aşırı sönümlü bir paralel RLC sorusu çözüldü. Çözüm yolu; sönüm türünü $\alpha$ ve $\omega_0$ ile belirlemek, uygun $v_C(t)$ biçimini yazmak, anahtarlama anında kondansatör gerilimi ve bobin akımının sürekliliğini kullanmak, KCL ve $i_C = C\,dv_C/dt$ ile ikinci koşulu bulmak ve iki denklemden katsayıları çözmekti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
