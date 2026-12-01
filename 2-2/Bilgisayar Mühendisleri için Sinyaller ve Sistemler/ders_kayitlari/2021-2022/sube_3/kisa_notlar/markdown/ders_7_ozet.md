# Ders 7 Çalışma Özeti

## Genel Konular

- Fourier analizine giriş ve amaç
  - Şimdiye kadar sinyaller, sistem özellikleri, doğrusal ve zamanla değişmeyen (DZD) sistemler ve konvolüsyon görüldü. Bundan sonra frekans düzlemine geçiren dönüşümler gelecek: Fourier serisi, Fourier dönüşümü, Laplace dönüşümü, ayrık zamanlı Fourier dönüşümü ve Z dönüşümü.
  - Amaç, sürekli zamanlı herhangi bir $x(t)$ işaretini basit ve bilinen kosinüs işaretleri cinsinden yazmaktır. Bunun için her bileşenin genliği $A_k$, frekansı $f_k$ ve fazı $\varphi_k$ bulunur. Bu işleme ayrıştırma (decomposition) denir.
  - Sentez formülü (ekrandan, 00:20:00): $x(t)=\sum_{k=1}^{N}A_k\cos(2\pi f_k t+\varphi_k)$.
  - Kosinüsün seçilme nedeni: en basit ve doğal periyodik işaretlerden biridir; genlik, faz, zaman ve frekans bilgisini birlikte taşır. Frekans düzleminde de çok sade görünür: bir frekanstaki kosinüs, o frekansta duran bir çizgi (dürtü) olarak çizilir.
- Frekans düzleminin kullanım alanları
  - Ses analizi: erkek, kadın, çocuk sesi ya da sağlıklı ve hasta sesi ayırt etmek için kullanılan özellikler (feature) frekans düzleminden çıkarılır.
  - DTMF (telefon tuş sesleri): her tuş iki tonun toplamıdır. Örneğin 9 tuşu 1477 Hz ile 852 Hz'in toplamıdır. Ses parçalara bölünüp her parçanın frekans bileşenlerine bakılarak hangi tuşa basıldığı çözülür.
  - Gürültü giderme: bir konuşmanın arkasında matkap sesi varsa, matkabın frekans bileşeninin katsayısı sıfırlanarak gürültü yok edilir.
  - Dönüşüm, işarete başka bir açıdan bakmaktır. Teknik resimdeki önden, yandan ve üstten görünüşler gibi, zaman düzlemi ile frekans düzlemi de aynı işaretin farklı görünüşleridir.
- Harmonik frekanslar ve temel frekans (ekrandan, 00:25:00)
  - Harmonik işaret: $x(t)=A_0+\sum_{k=1}^{N}A_k\cos(2\pi k f_0 t+\varphi_k)$, yani $f_k=k f_0$.
  - $f_0$ temel frekanstır (fundamental frequency). $f_1=1\cdot f_0$, $f_2=2\cdot f_0$, ... diye gider.
  - Frekansı sıfır olan bileşen DC bileşendir ($A_0$).
  - Temel frekans, frekansların en büyük ortak böleniyle bulunur: $f_0=\gcd(f_1,f_2,\dots,f_n)$. Örneğin 100 Hz ve 250 Hz için $f_0=50$ Hz.
  - Bazı harmoniklerin genliği sıfırdır. Bu bileşenler "vardır ama görünmez".
  - Frekans zamanla da değişebilir. Chirp örneği: $x(t)=\cos(\alpha t^2)$. Bunun incelenmesi (spektrogram) bu dersin değil sayısal işaret işleme dersinin konusudur.
- Nota yazısı bir zaman-frekans diyagramıdır (ekrandan, 00:30:00)
  - Yatay eksen zaman, dikey eksen frekanstır. Karede A notası 440 Hz olarak işaretli.
- Sentez ve analiz
  - Sinüzoitleri toplayarak müzik notası, akor, insan sesi (ünlü harfler) gibi karmaşık sinyaller üretilebilir. Teoride bütün sinyaller bu yolla üretilebilir, pratikte sonuç her zaman kusursuz olmaz.
  - Sentez kolaydır; analiz zordur, çünkü çok matematik ister ve işaret periyodik değilse Fourier serisi uygulanamaz.
- Euler formülü ve kosinüsün karmaşık üstel yazımı
  - $e^{j\omega t}=\cos\omega t+j\sin\omega t$, $e^{-j\omega t}=\cos\omega t-j\sin\omega t$.
  - Taraf tarafa toplayıp çıkarınca: $\cos\omega t=\dfrac{e^{j\omega t}+e^{-j\omega t}}{2}$, $\sin\omega t=\dfrac{e^{j\omega t}-e^{-j\omega t}}{2j}$.
  - $A\cos(7t)=\frac{A}{2}e^{j7t}+\frac{A}{2}e^{-j7t}$ (ekrandan, 00:35:00): biri pozitif, biri negatif frekanslı, genliği yarıya inmiş iki karmaşık üstel.
  - Sinüsün spektrumu (ekrandan, 00:40:00): $A\sin(7t)=\frac{A}{2j}e^{j7t}-\frac{A}{2j}e^{-j7t}=\frac12Ae^{-j0.5\pi}e^{j7t}+\frac12Ae^{j0.5\pi}e^{-j7t}$, çünkü $\frac{1}{j}=-j=e^{-j0.5\pi}$. Pozitif frekansın fazı $-0.5\pi$, negatif frekansın fazı $+0.5\pi$ olur.
  - Genel hâl: $A\cos(\omega t+\varphi)=\frac12Ae^{j\varphi}e^{j\omega t}+\frac12Ae^{-j\varphi}e^{-j\omega t}$.
- Negatif frekans
  - Negatif frekans uygulamaya göre anlam taşıyabilir. Derste Doppler radarı ve yaklaşan ya da uzaklaşan tren örneği verildi: yansıyan sinyalin frekans kaymasının işareti hedefin yaklaşıp uzaklaştığını söyler.
- Spektrum: genlik, faz ve frekansı birlikte gösterme
  - Zaman ekseninde genlik, faz ve frekans aynı anda gösterilemez; frekans ekseninde gösterilebilir.
  - Örnek (ekrandan, 00:45:00 ve 00:50:00): $x(t)=10+7e^{-j\pi/3}e^{j2\pi(100)t}+7e^{j\pi/3}e^{-j2\pi(100)t}+4e^{j\pi/2}e^{j2\pi(250)t}+4e^{-j\pi/2}e^{-j2\pi(250)t}$.
  - Gerçel sinüzoitlere dönüşünce: $x(t)=10+14\cos(2\pi\,100\,t-\pi/3)+8\cos(2\pi\,250\,t+\pi/2)$. Temel frekans 50 Hz'dir; 100 Hz ikinci, 250 Hz beşinci harmoniktir.
  - Kısa yol: $\pm f$ çiftindeki katsayının genliği $c$ ise kosinüsün genliği $2c$ olur; faz, pozitif frekanstaki fazdır.
  - DC bileşenin frekansı sıfırdır, fazı derste sıfır denildi (slayt: gerçel $x(t)$ için $0$ ya da $\pi$). Pozitif ve negatif frekanstaki katsayılar birbirinin karmaşık eşleniğidir.
  - $\omega t$ terimi $2\pi f t$ biçiminde değilse frekans $\omega=2\pi f$'den çözülür; örneğin $e^{j500t}$ için $f=250/\pi$ Hz olur.
- Ünlü harf sentezi (ekrandan, 00:55:00)
  - Beş sinüzoit bileşen (frekans, genlik ve faz değerleri verilmiş) toplanarak "ah" sesi üretildi. Genlik ve faz spektrumu çizildi; fazlar $-\pi/2$ ile $\pi/2$ arasındaydı.
  - Faz, $t=0$ anındaki kaymayı anlatır: $5\cos(2\pi100t+90^\circ)$ $t=0$'da $5$ yerine $0$ değerini alır, yani işaret 90 derece kaymıştır.
- Fourier serisinin motivasyonu (ekrandan, 01:00:00)
  - Gerçek sistemlerin modeli çoğunlukla diferansiyel denklemdir; bunu zaman düzleminde çözmek zordur.
  - Giriş sinüzoitlerin doğrusal birleşimi ise, doğrusallık (süperpozisyon) sayesinde her terim ayrı işlenir ve her sinüzoit giriş bir sinüzoit çıkış verir. Bu, diferansiyel denklemi cebirsel denkleme indirger (Fourier'nin fikri).
  - Kararlılık gibi özellikler zaman düzleminde zor, frekans düzleminde kolay görülebilir.
  - Fourier serisi periyodik işaretlere, Fourier dönüşümü periyodik olmayan işaretlere uygulanır.
  - Genlik ya da faz değiştirilerek işaretin biçimi değiştirilebilir; sinüzoitlerin toplamı yine periyodiktir.
- Fourier serisinin üç eşdeğer biçimi (ekrandan, 01:05:00, 01:15:00, 01:35:00)
  - Genlik-faz biçimi: $x(t)=A_0+\sum_{k=1}^{\infty}A_k\cos(k\omega_0t+\theta_k)$.
  - Karmaşık üstel biçim: $x(t)=\sum_{k=-\infty}^{\infty}c_ke^{jk\omega_0t}$.
  - Sinüs-kosinüs biçimi: $x(t)=a_0+\sum_{k=1}^{\infty}\left[a_k\cos(k\omega_0t)+b_k\sin(k\omega_0t)\right]$.
  - Dönüşümler: $c_0=A_0=a_0$; $c_k=\frac12A_ke^{j\theta_k}$, $c_{-k}=\frac12A_ke^{-j\theta_k}$; $A_k=2|c_k|$, $\theta_k=\angle c_k$; $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$; $c_k=\frac12(a_k-jb_k)$, $c_{-k}=\frac12(a_k+jb_k)$; $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$; $A_k=\sqrt{a_k^2+b_k^2}$, $\theta_k=\tan^{-1}(-b_k/a_k)$.
  - Hesap için en rahatı karmaşık üstel biçimdir ($c_k$'ler fazör gibidir). Derste de bu biçim önerildi.
- Hazır biçimdeki işaretin dönüştürülmesi (ekrandan, 01:30:00)
  - $x(t)=\cos t+0.5\cos(4t+\pi/3)+0.25\cos(8t+\pi/2)$, $\omega_0=1$.
  - $c_{\pm1}=0.5$, $c_{\pm4}=0.25e^{\pm j\pi/3}$, $c_{\pm8}=0.125e^{\pm j\pi/2}$.
  - $a_1=1,\ b_1=0$; $a_4=0.25,\ b_4=-0.433$; $a_8=0,\ b_8=-0.25$.
- Fourier serisi katsayılarının analitik bulunması
  - Adımlar: işaretin periyodik olduğunu göster ($x(t+T)=x(t)$), temel periyodu $T$ bul, $\omega_0=2\pi/T$ hesapla, bir periyot boyunca integral al: $c_k=\frac1T\int_{t_0}^{t_0+T}x(t)e^{-jk\omega_0t}\,dt$.
  - $k=0$ için integral $c_0=\frac1T\int_T x(t)\,dt$ olur: işaretin bir periyottaki ortalaması, yani DC bileşen (DC offset).
  - Sık kullanılan integral: $\int e^{\alpha x}\,dx=\dfrac{e^{\alpha x}}{\alpha}$.
- Örnek: dikdörtgen darbe dizisi (ekrandan, 01:40:00 ve 01:45:00)
  - $x(t)=1$ ($0\le t<1$), $0$ ($1\le t<2$), periyot $T=2$, $\omega_0=\pi$ rad/s.
  - $c_k=\frac{j}{2k\pi}\left[e^{-jk\pi}-1\right]$; $e^{-jk\pi}=(-1)^k$ olduğundan $c_k=0$ ($k$ çift, $k\neq0$), $c_k=-\dfrac{j}{k\pi}$ ($k$ tek), $c_0=\frac12$.
  - $a_k=0$ ($k\ne0$), $b_k=\dfrac{2}{k\pi}$ ($k$ tek), $0$ ($k$ çift).
  - $x(t)=\frac12+\frac{2}{\pi}\sin(\omega_0t)+\frac{2}{3\pi}\sin(3\omega_0t)+\frac{2}{5\pi}\sin(5\omega_0t)+\cdots$. Her bileşenin fazı $-\pi/2$'dir.
- Tek ve çift işaret kolaylığı
  - Çift işaretin sinüs bileşeni olmaz ($b_k=0$, $c_k$ gerçel); tek işaretin kosinüs bileşeni olmaz ($a_k=0$, $c_k$ sanal, faz $\pm\pi/2$).
- Fourier serisi spektrumu (ekrandan, 01:50:00)
  - Genlik-faz biçimi tek taraflı spektrum verir: $A_k\ge0$ ($k>0$), $A_0$ pozitif ya da negatif, $\theta_0=0$.
  - Üstel biçim çift taraflı spektrum verir: $|c_k|\ge0$ ve genlik spektrumu çift simetriktir; $\angle c_k=-\angle c_{-k}$, faz spektrumu tek simetriktir; $\angle c_0=0$ ya da $\pm\pi$.
  - Frekans arttıkça genlik azalır; baskın bileşenler düşük frekanslardadır.
- Parseval teoremi (dersin konusu dışında, kısaca)
  - Ortalama güç frekans düzleminde de hesaplanabilir: Fourier katsayılarının karelerinin toplamı zamandaki ortalama güce eşittir.
- Örnek: $e^{-t}$ parçalı periyodik işaret
  - $x(t)=e^{-t}$ ($0\le t<1$), $0$ ($1\le t<2$), $T=2$, $\omega_0=\pi$.
  - $c_k=\dfrac{1-(-1)^ke^{-1}}{2(1+jk\pi)}$; örneğin $c_1=\dfrac{1+e^{-1}}{2(1+j\pi)}$.
- Vize sorularının çözümü (ekrandan, 01:55:00 ile 02:05:00 arası)
  - Zaman dönüşümü, sistem özellikleri, örnekleme ve bellek hesabı, konvolüsyon soruları çözüldü (ayrıntılar genişletilmiş notta).

## Hocanın Özellikle Vurguladığı Kısımlar

- Euler formülü
  - Dersin bilinmesi gereken en önemli formüllerinden biridir. Sınavda diğer formüller verilse de bu formül verilmez.
- Karmaşık üstel biçim
  - Hesap için en kolay biçimdir; örnekler bu biçim üzerinden çözülür. Biçimler arası dönüşüm formüllerini ezberlemeye gerek yoktur.
- Fourier serisi yalnız periyodik işaretlere uygulanır
  - İlk adım işaretin periyodik olup olmadığına bakmaktır; integral bir periyot boyunca alınır. İntegral sınırları kritik noktalara göre en az parçaya bölünerek seçilir.
- $k=0$ ayrı hesaplanır
  - $c_k$ formülündeki $1/(jk\pi)$ terimi $k=0$ için geçersizdir; $c_0$ ayrıca, işaretin bir periyottaki alanının $T$'ye bölümüyle bulunur.
- Zaman dönüşümünde işlem sırası
  - Önce öteleme, sonra ölçekleme ya da tersleme yapmak hatayı azaltır. $x(2t)$'den $x(2t-1)$'e geçerken $t$ yerine $t-1$ değil $t-0.5$ konmalıdır.
- Konvolüsyon yalnız DZD sistemlerde kullanılır
  - Doğrusal olmayan bir sistemin çıkışı konvolüsyonla hesaplanamaz.

## Kısa Tekrar Notları

- Fourier analizi: işareti kosinüslere ayırıp her bileşenin genliğini, frekansını ve fazını bulmak.
- $\cos\omega t=\frac{e^{j\omega t}+e^{-j\omega t}}{2}$, $\sin\omega t=\frac{e^{j\omega t}-e^{-j\omega t}}{2j}$.
- $A\cos(\omega t+\varphi)=\frac A2e^{j\varphi}e^{j\omega t}+\frac A2e^{-j\varphi}e^{-j\omega t}$; $\pm\omega$ katsayıları karmaşık eşleniktir.
- Temel frekans $f_0=\gcd(f_1,\dots,f_n)$; harmonikler $kf_0$; DC bileşen $f=0$.
- Üç biçim: genlik-faz, karmaşık üstel, sinüs-kosinüs. $A_k=2|c_k|$, $\theta_k=\angle c_k$, $a_k=2\mathrm{Re}\{c_k\}$, $b_k=-2\mathrm{Im}\{c_k\}$.
- $c_k=\frac1T\int_T x(t)e^{-jk\omega_0t}dt$; $c_0$ = bir periyottaki ortalama.
- Dikdörtgen darbe dizisi ($T=2$, darbe genişliği 1): $c_0=\frac12$, tek $k$ için $c_k=-j/(k\pi)$, çift $k$ için $0$.
- Çift işaret: yalnız kosinüs ($b_k=0$). Tek işaret: yalnız sinüs ($a_k=0$).
- Tek taraflı spektrum genlik-faz biçiminden, çift taraflı spektrum üstel biçimden çizilir; $|c_k|$ çift, $\angle c_k$ tek simetriktir.
- Nyquist: 96 kHz örneklemede kayıpsız kayıt için en yüksek frekans 48 kHz.

## Detaylı Açıklamalar

Derste Fourier serisine işaretin "başka bir açıdan" görünüşü olarak girildi. Zaman düzlemi bir sesin ya da bir değerin zamanla değişimini gösterir ama her zaman yeterli bilgi vermez. Frekans düzlemi aynı işaretin hangi frekanslardan oluştuğunu, her frekansın genliğini ve fazını gösterir. Bu bilgiler ses tanıma, telefon tuşu çözme (DTMF) ve gürültü giderme gibi işlerde ayırt edici özellik olarak kullanılır. Gürültü giderme örneğinde, gürültünün frekansındaki katsayı sıfırlanınca o bileşen işaretten çıkar.

Kosinüsün karmaşık üstel karşılığı dersin temelini oluşturur. Euler formülünden $A\cos(7t)=\frac A2e^{j7t}+\frac A2e^{-j7t}$ yazılır; geri açılınca sinüslü terimler birbirini götürür ve $A\cos(7t)$ geri gelir. Sinüs için $\frac1j=-j=e^{-j0.5\pi}$ kullanılarak katsayılar faz cinsinden yazılır; pozitif frekansın fazı $-\pi/2$, negatif frekansınki $+\pi/2$ çıkar. Bu, kosinüsün 90 derece kaydırılınca sinüse dönüşmesinin karmaşık üstel karşılığıdır.

Spektrum örneğinde ($x(t)=10+\dots$) her frekans için genlik ve faz bir tabloya toplandı (ekrandan, 00:45:00):

| Frekans | Genlik | Faz |
|---|---|---|
| $-250$ Hz | 4 | $-\pi/2$ |
| $-100$ Hz | 7 | $+\pi/3$ |
| $0$ Hz | 10 | 0 |
| $100$ Hz | 7 | $-\pi/3$ |
| $250$ Hz | 4 | $+\pi/2$ |

Eşlenik çiftler birleştirilince $10+14\cos(2\pi100t-\pi/3)+8\cos(2\pi250t+\pi/2)$ elde edilir (python ile doğrulandı). Frekansların en büyük ortak böleni 50 Hz olduğundan temel frekans 50 Hz'dir; 150 Hz, 200 Hz gibi harmoniklerin genliği sıfırdır.

Fourier serisinin üç biçimi aynı bilgiyi farklı gösterir. Genlik-faz biçimi gerçek dünyayı düşünmek için, karmaşık üstel biçim matematik yapmak için, sinüs-kosinüs biçimi bazı özel durumlar için uygundur. Katsayılar analitik olarak $c_k=\frac1T\int_T x(t)e^{-jk\omega_0t}dt$ ile bulunur. Hoca bu integrali, dersin başındaki konvolüsyon fikrine bağladı: işaret birçok karmaşık üstelle (yani kosinüs ve sinüslerle) karşılaştırılır, benzerliğin yüksek olduğu frekanslar işaretin içindeki bileşenlerdir.

Dikdörtgen darbe dizisi örneğinde $T=2$, $\omega_0=\pi$ rad/s'dir. İntegral yalnız $[0,1]$ aralığında katkı verir: $c_k=\frac12\int_0^1e^{-jk\pi t}dt=\frac{j}{2k\pi}\left[e^{-jk\pi}-1\right]$. Birim çemberde $e^{-jk\pi}$ tek $k$ için $-1$, çift $k$ için $+1$ olduğundan çift $k$'lerde katsayı sıfır, tek $k$'lerde $-j/(k\pi)$ olur. $c_0=\frac12$, yani işaretin ortalamasıdır. $c_k$'ler saf sanal olduğu için $a_k=0$ ve $b_k=2/(k\pi)$ çıkar: işaret DC bileşen ile tek harmonikli sinüslerin toplamıdır. Terim sayısı arttıkça toplam kare dalgaya yaklaşır (python ile katsayılar doğrulandı).

> **Ders sonrası not:** Hoca 01:41:48 civarında $A_0$ için "sıfır olacak" dedi; slaytta ve hesapta $a_0=c_0=\frac12$'dir (ekrandan, 01:45:00).

> **Ders sonrası not:** Slayttaki genel Euler kutusunda (ekrandan, 00:50:00) $A\cos(\omega t+\varphi)$ açılımının ilk teriminde $e^{-j\varphi}$ yazıyor; doğrusu $\frac12Ae^{j\varphi}e^{j\omega t}+\frac12Ae^{-j\varphi}e^{-j\omega t}$'dir. Aynı slayttaki sayısal örnek doğrudur.

> **Ders sonrası not:** Örnek slaytta (ekrandan, 01:30:00) $b_4=0.43$ ve $b_8=0.25$ yazıyor; $b_k=-A_k\sin\theta_k$ formülüyle $b_4=-0.433$, $b_8=-0.25$ çıkar. Doğru açılım $x(t)=\cos t+0.25\cos4t-0.433\sin4t-0.25\sin8t$'dir (python ile doğrulandı); slaytın son satırındaki $+0.25\sin(8t)$ işareti yanlıştır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
