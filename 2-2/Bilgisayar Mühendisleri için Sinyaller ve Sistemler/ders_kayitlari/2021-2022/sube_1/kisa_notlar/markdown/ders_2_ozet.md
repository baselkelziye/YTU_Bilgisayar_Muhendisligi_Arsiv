# Ders 2 Çalışma Özeti

## Genel Konular

- Vize sorularının çözümü
  - İşaret dönüşümleri: $f(t)=x(2t-1)$ için önce sağa 1 öteleme, sonra 2 kat sıkıştırma; $g(t)=5x(-t+1)$ için önce sola 1 öteleme, sonra zamanda tersleme, sonra genliği 5 ile çarpma (ekrandan, 00:15:00).
  - Sistem özellikleri: $y(t)=3x(t)^2+5t\,x(t)$ sistemi hafızasız, nedensel, kararsız, doğrusal olmayan ve zamanla değişen bir sistemdir. LTI olmadığı için çıkışı konvolüsyonla hesaplanamaz (ekrandan, 00:20:00 ve 00:25:00).
  - Örnekleme ve sayısal işaret soruları: Nyquist ölçütü, örnekleme frekansı ile kayıp ilişkisi, görüntü dosyası boyutu, $x[n/3]$ ile örnek sayısını artırma, örtüşme (ekrandan, 00:25:00).
  - Sürekli zamanlı konvolüsyon: $x(t)=t/3$ ($0\le t\le 3$) ve $v(t)=1$ ($-1\le t\le 1$) işaretlerinin konvolüsyonu beş bölgeye ayrılarak bulunur (ekrandan, 00:40:00).
- Farklı frekanslı sinüzoidlerin toplamı (sentez)
  - $x(t)=\sum_{k=1}^{N}A_k\cos(2\pi f_k t+\varphi_k)$. Bir sinüzoidi genlik, frekans ve faz belirler (ekrandan, 00:45:00).
  - MATLAB'de 50 Hz, 100 Hz ve 400 Hz kosinüsler toplanınca zaman ekseninde içindeki frekansları gözle ayırt etmek zorlaşır.
- Spektrum gösterimi
  - Zamana bağlı çizim yerine frekansa bağlı çizim; her çizgi bir frekans bileşeninin karmaşık genliğini taşır.
- Harmonik frekanslar
  - $f_k=k f_0$; $x(t)=A_0+\sum_{k=1}^{N}A_k\cos(2\pi k f_0 t+\varphi_k)$. $A_0$ DC bileşen, $f_0$ temel frekans, $2f_0$ ikinci harmonik (ekrandan, 00:55:00).
  - Chirp işareti $x(t)=\cos(\alpha t^2)$: frekansı zamanla artar; ses cihazlarını test etmekte kullanılır.
- Fourier serisi integrali
  - Periyodik işaret ($x(t+T_0)=x(t)$) için $a_k=\dfrac{1}{T_0}\displaystyle\int_0^{T_0}x(t)e^{-j(2\pi k/T_0)t}\,dt$, $f_0=1/T_0$. $a_k$, $k$'ıncı harmoniğin karmaşık genliğidir (ekrandan, 01:00:00).
- Gerçek hayattan spektrum örnekleri
  - Işığın dalga boyları, müzik notaları (La notası 440 Hz), müzik dalga biçimleri, sesli harflerin periyodik yapısı.
- Euler formülleri ve karmaşık sayılar
  - $\cos\omega t=\frac{1}{2}(e^{j\omega t}+e^{-j\omega t})$, $\sin\omega t=\frac{1}{2j}(e^{j\omega t}-e^{-j\omega t})$ (ekrandan, 01:25:00).
  - $j$'nin açısı $90^\circ$, $-j$'nin açısı $270^\circ$ ($-90^\circ$).
- Kosinüs ve sinüsün spektrumu, negatif frekans
  - $A\cos 7t$: $\pm 7$'de $A/2$. $A\sin 7t$: pozitif frekansta faz $-0.5\pi$, negatif frekansta $+0.5\pi$ (ekrandan, 01:35:00).
- Spektrumdan zaman işaretine geçiş
  - Örnek spektrumdan $x(t)=10+14\cos(2\pi\cdot 100t-\pi/3)+8\cos(2\pi\cdot 250t+\pi/2)$ bulunur (ekrandan, 01:45:00 ve 01:50:00).
- Genel form, sentetik sesli harf ve polar gösterim
  - $x(t)=X_0+\sum \mathrm{Re}\{X_k e^{j2\pi f_k t}\}$, $X_k=A_k e^{j\varphi_k}$ (ekrandan, 01:55:00).
  - 200, 400, 500, 1600, 1700 Hz bileşenlerinden sentetik ses; periyot 10 ms, temel frekans 100 Hz (ekrandan, 02:00:00).
  - Genlik spektrumu ve faz spektrumu (polar gösterim).
- Fourier serisinin motivasyonu
  - Doğrusal devrede "sinüzoid girer, aynı frekansta sinüzoid çıkar"; yalnız genlik ve faz değişir (ekrandan, 02:25:00). Birden fazla frekans süperpozisyonla ayrı ayrı incelenir.
- Fourier serisinin üç formu
  - Karmaşık üstel, sinüs-kosinüs ve genlik-faz formları ile aralarındaki dönüşüm formülleri (ekrandan, 03:10:00).
- Fourier katsayılarının analitik hesabı
  - $c_k=\frac{1}{T}\int_{t_0}^{t_0+T}x(t)e^{-jk\omega_0 t}dt$; $c_0$ zaman ortalaması (DC seviye).
  - Kare dalga örneği ($T=2$): $c_0=1/2$, çift $k$ için $c_k=0$, tek $k$ için $c_k=-j/(k\pi)$ (ekrandan, 03:05:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Öteleme ve ölçekleme sırası
  - $x(2t-1)$ işaretinde önce sıkıştırma yapılacaksa öteleme $1/2$ birim olmalıdır: $x(2(t-1/2))$. Sıra karışırsa ters işlem uygulanmış olur; sınavda bu konuda çok hata yapılmıştır.
- Konvolüsyon yalnız LTI sistemler için geçerlidir
  - Konvolüsyon formülü doğrusallık ve zamanla değişmezlik varsayımıyla türetildi. Sistem doğrusal değilse dürtü yanıtı bilinse bile çıkış konvolüsyonla bulunamaz.
- Konvolüsyonda sonuç $t$'ye bağlı olmalıdır
  - Sınır noktaları yerine sabit sayılar koyup yalnız o andaki değeri bulmak sık yapılan bir hatadır. Her bölgede $t$'ye bağlı ifade elde edilmeli ve sonuç parçalı fonksiyon olarak yazılmalıdır.
- Fourier serisi yalnız periyodik işaretler içindir
  - Önce işaretin periyodik olup olmadığına bakılmalıdır. Periyodik olmayan işaretler için Fourier dönüşümü kullanılır.
- Euler formülleri bilinmeli ya da türetilebilmeli
  - $e^{\pm j\omega t}=\cos\omega t\pm j\sin\omega t$ eşitliklerinden kosinüs ve sinüsün üstel ifadeleri çıkarılabilmelidir.
- Spektrumda frekans biriminin farkı
  - Eksen Hz ise üstel terimde $2\pi f$ yazılır; eksen rad/s ise doğrudan $\omega$ yazılır. "100 Hz" bileşeni $\cos(100t)$ değil $\cos(2\pi\cdot 100t)$ verir.
- Her parametre işaretin biçimini değiştirir
  - Aynı frekanslarda yalnız genlikler ya da fazlar değişse bile toplam işaretin şekli tamamen farklılaşır. Periyodu ise her zaman en düşük frekanslı bileşen (temel frekans) belirler.
- Katsayılar genelde $c_k$ formunda hesaplanır
  - Genlik-faz formu doğrudan integralle bulunmaz. Önce $c_k$ (ya da $a_k,b_k$) hesaplanır, sonra diğer formlara geçilir.

## Kısa Tekrar Notları

- $x(at-b)$: önce $b$ kadar ötele, sonra $a$ ile ölçekle; ya da önce ölçekle, sonra $b/a$ kadar ötele.
- Hafızasız sistem her zaman nedenseldir.
- $t\,x(t)$ gibi bir terim sınırlı girişte sınırsız çıkış verebilir: kararsızlık.
- Konvolüsyon yalnız LTI sistemlerde kullanılır.
- Kayıpsız örnekleme için en yüksek frekansın en az iki katıyla örnekleme gerekir; 96 kHz örneklemede en fazla 48 kHz.
- $64\times 64$ piksel, 256 renk (8 bit) görüntü: $64\cdot 64\cdot 8$ bit $=4096$ bayt $=4$ KB.
- $x[n/3]$: örnek sayısı üç katına çıkar; $x[3n]$: örnek azaltma, değer kaybı olur.
- $f_k=k f_0$, $T_0=1/f_0$, $\omega_0=2\pi f_0$; $k$ her zaman tam sayıdır.
- DC bileşenin fazı 0'dır; işareti genlik ekseninde yukarı ya da aşağı öteler.
- Gerçel bir işaretin spektrumunda negatif frekanstaki katsayı, pozitif frekanstakinin karmaşık eşleniğidir.
- $-1/j=j=e^{j\pi/2}$.
- Dönüşümler: $c_k=\frac12 A_k e^{j\theta_k}$, $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$, $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$, $A_k=\sqrt{a_k^2+b_k^2}$.
- $c_0=\frac1T\int_T x(t)\,dt$ = bir periyottaki zaman ortalaması.
- İntegral başlangıcı $t_0$ keyfidir; bir tam periyot alınması yeterlidir.

## Detaylı Açıklamalar

- **Vize, 1. soru (işaret çizimi).** Verilen $x(t)$ işareti $-2$ ile $2$ arasında tanımlıdır (ekrandan, 00:15:00). $f(t)=x(2t-1)$ için önce işaret 1 birim sağa ötelenir; $-2,-1,0,1,2$ noktaları $-1,0,1,2,3$ olur. Sonra zaman ekseni ikiye bölünerek sıkıştırılır ve işaret $-0.5$ ile $1.5$ arasına gelir. Sağlamak için $t$ yerine değer verilebilir: $f(0)=x(-1)$, $f(-1)=x(-3)$. $g(t)=5x(-t+1)$ için işaret önce 1 birim sola ötelenir, sonra zamanda aynalanır, sonra genliği 5 ile çarpılır. Böylece en büyük genlik 2'den 10'a çıkar ve işaret $-1$ ile $3$ arasına yerleşir. Önce aynalamak istenirse aynaladıktan sonra işaret sağa kaydırılmalıdır.
- **Vize, 2. soru (sistem özellikleri).** $y(t)=3x(t)^2+5t\,x(t)$ sisteminde çıkış yalnız $x$'in aynı andaki değerine bağlıdır. Bu yüzden sistem hafızasızdır, dolayısıyla nedenseldir. $5t$ çarpanı $t$ büyüdükçe sınırlı bir girişi sınırsız bir çıkışa götürür; sistem kararsızdır. Doğrusallık için $x_3=ax_1+bx_2$ uygulanır. Kare terim $2ab\,x_1x_2$ çapraz terimini doğurduğu için $y_3\neq ay_1+by_2$ olur ve sistem doğrusal değildir. Giriş $t_0$ kadar geciktirilince $5t\,x(t-t_0)$ çıkar. Çıkış geciktirilince $5(t-t_0)\,x(t-t_0)$ çıkar. Bu ikisi farklı olduğundan sistem zamanla değişir. Sistem LTI olmadığı için çıkış konvolüsyonla hesaplanamaz.
- **Vize, 3. soru (kısa sorular).** 96 kHz örneklemede kayıpsızlık için en yüksek frekans 48 kHz olmalıdır. Örneğin 60 kHz'lik bir bileşen 120 kHz örnekleme isterdi. Örnekleme frekansı arttıkça kayıp azalır; bu yüzden "kayıp örnekleme frekansıyla doğru orantılıdır" ifadesi yanlıştır. $x[n/3]$ işareti üç kat genişletir, yani örnek sayısını üç katına çıkarır. $x[3n]$ ise örnek azaltmadır. $\sin(500\pi t)=\sin(2\pi\cdot 250t)$ işaretinin frekansı 250 Hz'dir. 500 Hz ile örneklenince $\sin(\pi n)$ elde edilir.
  - Hoca bu maddede "iki katıyla örneklersek örtüşme oluşmaz" dedi.
  - Ders sonrası not: Nyquist ölçütü katı eşitsizlikle ($f_s>2f_{max}$) ifade edilir. Tam iki katta örneklenen bu sinüste $\sin(\pi n)=0$ olduğundan bütün örnekler sıfır çıkar ve işaret kaybolur.
- **Vize, 4. soru (konvolüsyon).** Kısa olan işaret $v$ olduğundan $v(t-\lambda)$ kaydırılır. $v$ simetrik olduğu için aynalama değişiklik yapmaz. Bölgeler ve sonuçlar (ekrandan, 00:40:00):

$$
x(t)*v(t)=\begin{cases}0, & t<-1\\ (t+1)^2/6, & -1\le t\le 1\\ 2t/3, & 1\le t\le 2\\ -(t^2-2t-8)/6, & 2\le t\le 4\\ 0, & t>4\end{cases}
$$

  - İkinci bölgedeki alan geometriyle de bulunur. Taban $t+1$, yükseklik $(t+1)/3$ olduğundan alan $(t+1)^2/6$ olur.
- **Sinüzoid toplamı ve spektrum.** Aynı işareti iki bakış açısıyla görebiliriz: zaman ekseninde dalga biçimi, frekans ekseninde spektrum. Birkaç kosinüs toplanınca zaman ekseninde hangi frekansların bulunduğu anlaşılmaz. Spektrumda ise her bileşen ayrı bir çizgi olarak görünür. Örnek spektrumda (ekrandan, 01:05:00) 0 Hz'de 10, $\pm 100$ Hz'de $7e^{\mp j\pi/3}$, $\pm 250$ Hz'de $4e^{\pm j\pi/2}$ vardır. Buradan $x(t)=10+14\cos(2\pi\cdot 100t-\pi/3)+8\cos(2\pi\cdot 250t+\pi/2)$ elde edilir. Negatif frekanslar, Euler açılımında her kosinüsün iki üstel terime ayrılmasından gelir. Genlik bu iki terim arasında yarı yarıya paylaşılır.
- **Fourier serisinin formları.** Karmaşık üstel form $x(t)=\sum_{k=-\infty}^{\infty}c_k e^{jk\omega_0 t}$, sinüs-kosinüs formu $x(t)=a_0+\sum_{k=1}^\infty[a_k\cos k\omega_0 t+b_k\sin k\omega_0 t]$, genlik-faz formu ise $x(t)=A_0+\sum A_k\cos(k\omega_0 t+\theta_k)$ biçimindedir. Örnek: $x(t)=\cos t+0.5\cos(4t+\pi/3)+0.25\cos(8t+\pi/2)$ işaretinde $\omega_0=1$'dir. Bu işaret için $c_{\pm1}=0.5$, $c_{\pm4}=0.25e^{\pm j\pi/3}$, $c_{\pm8}=0.125e^{\pm j\pi/2}$ bulunur (ekrandan, 02:45:00).
  - Ders sonrası not: slaytta (ekrandan, 02:50:00) $b_4=0.43$, $b_8=0.25$ ve son terim $+0.25\sin(8t)$ yazıyor. $b_k=-A_k\sin\theta_k$ formülüne göre doğrusu $b_4=-0.433$, $b_8=-0.25$ ve $x(t)=\cos t+0.25\cos 4t-0.433\sin 4t-0.25\sin 8t$'dir (python ile doğrulandı).
- **Kare dalganın Fourier katsayıları.** Periyot $T=2$, $\omega_0=\pi$; işaret $[0,1)$ aralığında 1, $[1,2)$ aralığında 0'dır. $c_k=\frac12\int_0^1 e^{-jk\pi t}dt=\frac{j}{2k\pi}[e^{-jk\pi}-1]$ olur. $e^{-jk\pi}$ çift $k$ için 1, tek $k$ için $-1$ olduğundan çift $k\neq0$ için $c_k=0$, tek $k$ için $c_k=-j/(k\pi)$ çıkar. $c_0$ ayrıca hesaplanır: $c_0=\frac12\int_0^1 1\,dt=\frac12$; bu, işaretin ortalama seviyesidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
