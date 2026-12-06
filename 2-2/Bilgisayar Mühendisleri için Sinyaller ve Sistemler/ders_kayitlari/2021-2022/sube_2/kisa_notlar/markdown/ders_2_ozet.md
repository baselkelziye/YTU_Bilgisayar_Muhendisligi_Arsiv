# Ders 2 Çalışma Özeti

## Genel Konular

- Fourier serilerine giriş: işareti sinüzoidlerle yazmak
  - Amaç, gerçek dünyadaki karmaşık bir işareti frekansı, genliği ve fazı bilinen kosinüs işaretlerinin toplamı olarak yazmaktır. Böylece işaretin ayırt edici özellikleri bulunabilir ve bazı işlemler (örneğin filtreleme) kolaylaşır.
  - Sentez formülü (ekrandan, 00:20:00): $x(t)=\sum_{k=1}^{N} A_k\cos(2\pi f_k t+\varphi_k)$.
  - Sinüzoidal bir işaretin frekans düzlemindeki karşılığı, kendi frekansında ve onun negatifinde birer dürtüdür. Bir gürültü bileşeninin frekansı biliniyorsa o frekanstaki genlik sıfırlanarak gürültü (örneğin arkadaki bir matkap sesi) silinebilir.
- Harmonik frekanslar ve temel frekans
  - Harmonik işarette bileşen frekansları temel frekansın tam katlarıdır: $f_k=kf_0$ ve $x(t)=A_0+\sum_{k=1}^{N}A_k\cos(2\pi kf_0t+\varphi_k)$ (ekrandan, 00:25:00). $A_0$ sıfır frekanslı DC bileşendir.
  - Temel frekans, bileşen frekanslarının en büyük ortak böleni (OBEB, gcd) ile bulunur: $f_0=\gcd(f_1,f_2,\dots,f_N)$ (ekrandan, 00:40:00).
  - Frekansın zamanla değiştiği işaretler de vardır, örneğin cıvıltı (chirp) $x(t)=\cos(\alpha t^2)$. Bunlar için spektrogram kullanılır; spektrogram zaman ve frekans bilgisini birlikte verir.
- Fourier serisi integrali
  - Periyodik işaretin katsayıları bir periyot üzerinden hesaplanır (ekrandan, 00:30:00): $a_k=\frac{1}{T_0}\int_0^{T_0}x(t)\,e^{-j(2\pi k/T_0)t}\,dt$.
  - Hoca bu integrali, ters çevirme ve kaydırma gerektirmeyen bir konvolüsyon gibi anlattı: işaret, $e^{-jk\omega_0t}$ ile çarpılıp toplanır; işaretin içinde hangi frekansta bileşen varsa o $k$ için büyük katsayı çıkar. Bu işleme Fourier analizi denir. Şart, işaretin periyodik olmasıdır: $x(t+T_0)=x(t)$.
  - Fourier serisi ile Fourier dönüşümü farklıdır. Seri periyodik işaret için bir periyot üzerinden çalışır; dönüşüm $-\infty$'dan $+\infty$'a inceler.
- Euler formülleri ve negatif frekans
  - $e^{j\omega t}=\cos\omega t+j\sin\omega t$, $\cos\omega t=\frac{1}{2}(e^{j\omega t}+e^{-j\omega t})$, $\sin\omega t=\frac{1}{2j}(e^{j\omega t}-e^{-j\omega t})$.
  - Örnek: $A\cos 7t=\frac{A}{2}e^{j7t}+\frac{A}{2}e^{-j7t}$; genlik iki frekansa yarı yarıya bölünür.
  - Negatif frekansa örnek Doppler radarıdır (ekrandan, 00:40:00): yansıyan işaretin frekans kaymasının işareti aracın yaklaştığını ya da uzaklaştığını gösterir. Yaklaşan ve uzaklaşan trenin düdük sesi de aynı ilkeye örnektir.
- Grafiksel spektrum
  - $A\sin(7t)=\frac{1}{2}Ae^{-j0.5\pi}e^{j7t}+\frac{1}{2}Ae^{j0.5\pi}e^{-j7t}$ (ekrandan, 00:45:00). $\omega=7$'de $\frac{1}{2}Ae^{-j0.5\pi}$, $\omega=-7$'de $\frac{1}{2}Ae^{j0.5\pi}$ çizgisi vardır. Spektrum genlik, faz ve frekansı birlikte gösterir.
  - Pozitif frekansın fazı negatif, negatif frekansın fazı pozitiftir; iki bileşen birbirinin karmaşık eşleniğidir.
- Spektrum bileşenlerini toplama örneği (ekrandan, 00:50:00)
  - Frekanslar $-250,-100,0,100,250$ Hz; genlik ve fazlar sırasıyla $4\angle{-\pi/2}$, $7\angle{\pi/3}$, $10\angle 0$, $7\angle{-\pi/3}$, $4\angle{\pi/2}$.
  - Sonuç: $x(t)=10+14\cos(2\pi\cdot100t-\pi/3)+8\cos(2\pi\cdot250t+\pi/2)$; temel frekans $\gcd(100,250)=50$ Hz.
- Sentetik sesli harf örneği (ekrandan, 00:55:00)
  - "ah" sesine yaklaşan 5 bileşen: 200, 400, 500, 1600, 1700 Hz. Temel frekans $\gcd=100$ Hz, periyot 10 ms. 300, 600, 700 Hz gibi harmoniklerin genliği sıfırdır.
  - Tablo, her frekans için karmaşık genlik $X_k$, büyüklük $|X_k|$ ve faz (radyan) içerir. Beş kosinüs toplanınca 10 ms'de bir kendini tekrar eden bir dalga elde edilir.
- Sinüzoidlerle ne kurulabilir?
  - Yapı taşları $A_k\cos(k\omega_0t+\theta_k)$; yalnız $\omega_0$'ın tam katları kullanılır (ekrandan, 01:00:00).
  - Fazlar sabit tutulup genlikler değiştirilince dalga biçimi değişir; genlikler sabit tutulup fazlar değiştirilince dalga aynalanmış gibi görünür.
- Fourier serisinin üç eşdeğer formu (ekrandan, 01:05:00, 01:20:00, 01:25:00)
  - Genlik-faz formu: $x(t)=A_0+\sum_{k=1}^{\infty}A_k\cos(k\omega_0t+\theta_k)$.
  - Karmaşık üstel form: $x(t)=\sum_{k=-\infty}^{\infty}c_ke^{jk\omega_0t}$.
  - Sinüs-kosinüs formu: $x(t)=a_0+\sum_{k=1}^{\infty}[a_k\cos(k\omega_0t)+b_k\sin(k\omega_0t)]$.
- Formlar arası dönüşüm (ekrandan, 01:25:00)
  - $c_0=A_0=a_0$; $c_k=\frac{1}{2}A_ke^{j\theta_k}$, $c_{-k}=\frac{1}{2}A_ke^{-j\theta_k}$.
  - $A_k=2|c_k|$, $\theta_k=\angle c_k$.
  - $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$; $A_k=\sqrt{a_k^2+b_k^2}$, $\theta_k=\tan^{-1}(-b_k/a_k)$.
  - $c_k=\frac{1}{2}(a_k-jb_k)$, $c_{-k}=\frac{1}{2}(a_k+jb_k)$; $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$.
- Katsayıların integralle bulunması
  - $c_k=\frac{1}{T}\int_{t_0}^{t_0+T}x(t)e^{-jk\omega_0t}dt$, $\omega_0=2\pi/T$. $c_0$ ayrı hesaplanır, çünkü $k=0$ için integral yalnız bir periyottaki alanı verir.
  - Sinüs-kosinüs formunda $a_k$ kosinüs bileşenlerini, $b_k$ sinüs bileşenlerini arar.
  - Genlik-faz formu doğrudan bulunamaz; önce $c_k$ bulunup dönüştürülür (ekrandan, 01:35:00).
- Örnek: dikdörtgen darbe dizisi (ekrandan, 01:40:00)
  - $x(t)=1$ ($0\le t<1$), $0$ ($1\le t<2$), $T=2$, $\omega_0=\pi$ rad/s.
  - $c_k=-j/(k\pi)$ ($k$ tek), $0$ ($k$ çift, $k\neq0$), $c_0=1/2$.
  - $a_k=0$, $b_k=2/(k\pi)$ ($k$ tek); $x(t)=\frac{1}{2}+\frac{2}{\pi}\sin\pi t+\frac{2}{3\pi}\sin3\pi t+\dots$. Faz, pozitif $k$ için $-\pi/2$.
- Simetri kısayolları
  - Çift işarette $b_k=0$, $c_k$ gerçeldir, yalnız kosinüs bileşenleri vardır.
  - Tek işarette $a_k=0$, $c_k$ sanaldır, faz $\pm\pi/2$'dir.
- Fourier serisi spektrumu ve Parseval teoremi
  - Üstel form spektrumu çift taraflıdır: her frekans için $|c_k|$ (genlik spektrumu) ve $\angle c_k$ (faz spektrumu) çizilir (ekrandan, 01:50:00).
  - Frekans arttıkça genlik genellikle azalır; işaretin büyük kısmı belli bir frekans aralığında (zarf) toplanır.
  - Parseval: işaretin gücü frekans düzleminde de hesaplanabilir, $\frac{1}{T}\int_T|x(t)|^2dt=\sum_k|c_k|^2$.
- Örnek: $e^{-t}$ parçalı periyodik işaret
  - $x(t)=e^{-t}$ ($0\le t<1$), $0$ ($1\le t<2$), $T=2$, $\omega_0=\pi$.
  - $c_k=\dfrac{1-e^{-1}(-1)^k}{2(1+jk\pi)}$; genlik ve faz spektrumu MATLAB ile çizilir (ekrandan, 01:55:00).
- Vize sorularının çözümü (ekrandan, 02:10:00-02:30:00)
  - İşaret dönüşümleri $x(2t-1)$ ve $5x(-t+1)$, bir sistemin özelliklerinin incelenmesi, örnekleme ve bellek soruları, sürekli zaman konvolüsyonu.

## Hocanın Özellikle Vurguladığı Kısımlar

- Euler formülü ezbere bilinmeli
  - Hoca bazı formülleri sınavda verdiğini, ama $e^{j\theta}=\cos\theta+j\sin\theta$ formülünü vermediğini söyledi. Kosinüs ve sinüsün üstel ifadeleri bu formülden türetilir.
- Temel frekansın bulunması
  - Temel frekans bileşen frekanslarının OBEB'idir. Hoca bunun çok iyi bilinmesi gerektiğini söyledi.
- Formların tanınması
  - Formlar arası türetme sorulmayacak, ama bir ifadenin hangi formda (genlik-faz, üstel, sinüs-kosinüs) olduğu görülünce tanınmalı ve katsayılar birinden diğerine geçirilebilmeli.
- Fourier serisi ile Fourier dönüşümü karıştırılmamalı
  - Seri periyodik işaretin bir periyodu üzerinden, dönüşüm tüm zaman ekseni üzerinden çalışır.
- Konvolüsyonun frekans düzleminde çarpma olması
  - Zaman düzlemindeki zahmetli konvolüsyon integrali, işaretlerin frekans düzlemi karşılıkları bulunursa çarpmaya dönüşür. Bu, Fourier analizine geçmenin temel gerekçelerinden biridir.
- İşaret dönüşümlerinde sıra
  - $x(2t-1)$ gibi bileşik dönüşümde her adım bir önceki adımın sonucundaki $t$ üzerine uygulanır. Önce 2 ile ölçekleyen, sonra $t$ yerine $t-0.5$ koymalıdır; $t-1$ koyan $x(2t-2)$ bulur.
- Konvolüsyonda değişken dönüşümü
  - Konvolüsyon integralinde değişken dönüşümünden sonra integrand içinde $t$ değil yeni değişken ($\lambda$) kullanılmalı; örtüşen alan sabit değil hareketlidir, integral yazılmadan sabit bir üçgen alanıyla çözülemez.

## Kısa Tekrar Notları

- Fourier fikri: periyodik işaret = DC + temel frekansın tam katlarındaki sinüzoidlerin toplamı.
- $f_0=\gcd(f_1,\dots,f_N)$, $T_0=1/f_0$, $\omega_0=2\pi/T_0$.
- $\cos\omega t=\frac{1}{2}(e^{j\omega t}+e^{-j\omega t})$, $\sin\omega t=\frac{1}{2j}(e^{j\omega t}-e^{-j\omega t})$.
- Reel işarette $c_{-k}=c_k^*$; spektrumda pozitif ve negatif frekans çizgileri eşlenik.
- $c_k=\frac{1}{T}\int_T x(t)e^{-jk\omega_0t}dt$; $c_0$ = bir periyottaki ortalama (DC).
- $A_k=2|c_k|$, $\theta_k=\angle c_k$, $a_k=2\mathrm{Re}\{c_k\}$, $b_k=-2\mathrm{Im}\{c_k\}$.
- Çift işaret: yalnız kosinüs, $c_k$ gerçel. Tek işaret: yalnız sinüs, $c_k$ sanal.
- Dikdörtgen darbe dizisi ($T=2$, darbe genişliği 1): $c_0=1/2$, tek $k$ için $c_k=-j/(k\pi)$, çift $k$ için 0.
- Parseval: $\frac{1}{T}\int_T|x|^2dt=\sum|c_k|^2$.
- Konvolüsyon yalnız doğrusal ve zamanla değişmeyen (DZD) sistemlerde tanımlıdır.
- Nyquist: kayıpsız örnekleme için $f_s$ en yüksek frekansın en az iki katı olmalıdır; $f_s=96$ kHz ise en yüksek frekans 48 kHz.

## Detaylı Açıklamalar

- **Fourier analizinin mantığı.** Hoca, sinüs ve kosinüsün periyodik ve doğal işaretler olduğunu, mikrofonu hoparlöre yaklaştırınca duyulan tiz cızırtının neredeyse saf bir sinüzoid olduğunu anlattı. Sinüzoidin frekans düzlemindeki karşılığı, kendi frekansında bir dürtü çiftidir. Karmaşık bir işaret böyle bileşenlere ayrılırsa her bileşen ayrı ayrı incelenebilir, istenmeyen bileşen sıfırlanabilir ya da bileşenler toplanarak yeni sesler sentezlenebilir (telefon tuş sesleri, metro anonsları, müzik notaları). Katsayıları bulmak için işaret $e^{-jk\omega_0t}$ ile çarpılıp bir periyot boyunca integre edilir. Hoca bunu "ters çevirme ve kaydırma olmadan yapılan bir konvolüsyon" olarak tarif etti: işarete en çok benzeyen frekanslarda büyük değerler, işarette bulunmayan frekanslarda sıfıra yakın değerler çıkar. Bu işlemin ayrık karşılığı iki iç içe toplam gerektirir; hoca $n^2$ karmaşıklıktan söz etti.

- **Spektrum bileşenlerinden işaret kurma.** Slayttaki örnekte DC bileşen 10, 100 Hz'de genliği 7 ve fazı $\mp\pi/3$ olan eşlenik çift, 250 Hz'de genliği 4 ve fazı $\pm\pi/2$ olan eşlenik çift vardır (ekrandan, 00:50:00). Eşlenik çiftler Euler formülü tersinden kullanılarak kosinüse toplanır: $7e^{-j\pi/3}e^{j2\pi100t}+7e^{j\pi/3}e^{-j2\pi100t}=14\cos(2\pi100t-\pi/3)$. Böylece $x(t)=10+14\cos(2\pi\cdot100t-\pi/3)+8\cos(2\pi\cdot250t+\pi/2)$ bulunur (python ile doğrulandı). Hoca, kosinüse $90^\circ$ faz uygulanınca sinüs elde edildiğini de hatırlattı.

- **Üç formun karşılaştırılması.** Genlik-faz formu gerçek dünyayı düşünmek için, üstel form matematik yapmak için ($c_k$'lar fazör gibidir), sinüs-kosinüs formu bazı özel durumlar (simetrik işaretler) için uygundur (ekrandan, 01:25:00). Slayttaki örnek $x(t)=\cos t+0.5\cos(4t+\pi/3)+0.25\cos(8t+\pi/2)$ zaten genlik-faz formundadır ($\omega_0=1$): $A_1=1,\ A_4=0.5,\ A_8=0.25$, $\theta_1=0,\ \theta_4=\pi/3,\ \theta_8=\pi/2$. Üstel formda $c_{\pm1}=0.5$, $c_{\pm4}=0.25e^{\pm j\pi/3}$, $c_{\pm8}=0.125e^{\pm j\pi/2}$ olur (ekrandan, 01:30:00). Sinüs-kosinüs formunda $a_1=1,\ b_1=0$, $a_4=0.25$, $a_8=0$ bulunur.
  - Ders sonrası not: Slaytta $b_4=0.43$ ve $b_8=0.25$ yazıyor, hoca da $b_8$'i $0.25\cdot\sin90^\circ=0.25$ diye hesapladı. $b_k=-A_k\sin\theta_k$ formülüyle doğrusu $b_4=-0.5\sin(\pi/3)\approx-0.433$ ve $b_8=-0.25$'tir. Yani $x(t)=\cos t+0.25\cos4t-0.433\sin4t-0.25\sin8t$ olmalıdır; slayttaki son ifadede $+0.25\sin(8t)$ terimi işaret hatalıdır (python ile doğrulandı: $0.25\cos(8t+\pi/2)=-0.25\sin 8t$).

- **Dikdörtgen darbe dizisi.** $T=2$, $\omega_0=\pi$, $t_0=0$ seçilir: $c_k=\frac{1}{2}\int_0^1e^{-jk\pi t}dt=\frac{1}{2}\cdot\frac{e^{-jk\pi}-1}{-jk\pi}=\frac{j}{2k\pi}(e^{-jk\pi}-1)$ (ekrandan, 01:40:00). $e^{-jk\pi}$ çift $k$ için 1, tek $k$ için $-1$ olduğundan $c_k$ çift $k$'da 0, tek $k$'da $-j/(k\pi)$ olur. Bu ifade $k=0$ için geçerli değildir; $c_0=\frac{1}{2}\int_0^1dt=\frac{1}{2}$ ayrı hesaplanır (DC seviyesi). $c_k$ saf sanal olduğu için $a_k=0$, $b_k=-2\,\mathrm{Im}\{c_k\}=2/(k\pi)$ olur ve işaret yalnız DC ile tek harmonikli sinüslerden oluşur. Bu terimler toplandıkça kare dalgaya yaklaşılır. Faz pozitif $k$ için $-\pi/2$'dir; bu da $\cos(\omega t-\pi/2)=\sin\omega t$ ilişkisiyle tutarlıdır.

- **$e^{-t}$ parçalı işaret.** $c_k=\frac{1}{2}\int_0^1e^{-(1+jk\pi)t}dt=\frac{1-e^{-(1+jk\pi)}}{2(1+jk\pi)}$. $e^{-jk\pi}=(-1)^k$ yazılınca $c_k=\frac{1-e^{-1}(-1)^k}{2(1+jk\pi)}$ bulunur. Python ile: $c_0\approx0.316$, $|c_{\pm1}|\approx0.207$, $|c_{\pm2}|\approx0.050$, $|c_{\pm3}|\approx0.072$; faz pozitif $k$ için $-\pi/2$'ye yaklaşan negatif değerler, negatif $k$ için simetrik pozitif değerlerdir. Bu değerler ekrandaki MATLAB spektrumuyla uyumludur (ekrandan, 01:55:00).

- **Vize çözümünden akademik noktalar.** Bir sistemin doğrusal olmadığı tek bir karşı örnekle gösterilebilir. Zamanla değişmezlik testinde girişi $T$ kadar kaydırmanın çıktısı, çıktının $T$ kadar kaydırılmışıyla karşılaştırılır. Konvolüsyon yalnız DZD sistemlerde tanımlı olduğundan doğrusal olmayan bir sistemin çıkışı dürtü yanıtıyla konvolüsyon yoluyla hesaplanamaz. Sürekli konvolüsyonda örtüşme durumlarına göre parçalı integral kurulur; ayrıntılı çözüm genişletilmiş nottadır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
