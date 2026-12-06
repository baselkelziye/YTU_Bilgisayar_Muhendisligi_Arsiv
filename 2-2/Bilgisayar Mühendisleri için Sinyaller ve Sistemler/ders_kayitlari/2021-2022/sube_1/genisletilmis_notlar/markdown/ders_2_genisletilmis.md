# Ders 2 Genişletilmiş Notu: Vize Çözümleri, Spektrum Gösterimi ve Fourier Serisine Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Vize Sorularının Çözümü
- 2. Önceki Konuların Kısa Tekrarı ve Frekans Uzayına Geçiş
- 3. Farklı Frekanslı Sinüzoidlerin Toplamı ve Spektrum
- 4. Harmonik Frekanslar ve Chirp İşareti
- 5. Fourier Serisi İntegrali ve Spektrumun Anlamı
- 6. Gerçek Hayattan Örnekler: Müzik ve Konuşma
- 7. Euler Formülleri ve Karmaşık Sayılar
- 8. Kosinüs ve Sinüsün Spektrumu, Negatif Frekans
- 9. Spektrumdan Zaman İşaretine
- 10. Genel Form, Sentetik Sesli Harf ve Polar Gösterim
- 11. Fourier Serisinin Motivasyonu: Sinüzoid Girer, Sinüzoid Çıkar
- 12. Temel Frekans, Harmonikler ve Parametrelerin Etkisi
- 13. Fourier Serisinin Üç Formu
- 14. Fourier Katsayılarının Analitik Hesabı
- Örnek Sorular
- Dersin Toparlaması

## 1. Vize Sorularının Çözümü

Ders çevrim içi yapıldı. Hoca derse vize sorularının çözümüyle başladı. Sınavda dört soru vardı. İlk ikisi işaret dönüşümleri ve sistem özellikleri, son ikisi örnekleme ile ilgili kısa sorular ve konvolüsyon üzerineydi. Cevap anahtarı tablet ekranında gösterildi ve üzerine el yazısıyla açıklamalar eklendi.

### 1.1 İşaret dönüşümleri: $x(2t-1)$ ve $5x(-t+1)$

Soruda $-2$ ile $2$ arasında tanımlı parçalı bir $x(t)$ işareti verildi (ekrandan, 00:15:00). Karedeki grafiğe göre işaret şöyledir:

| Aralık | $x(t)$ |
|---|---|
| $-2<t<-1$ | $-1$'den $0$'a doğrusal artar |
| $-1<t<0$ | $1$ |
| $0<t<1$ | $2$ |
| $1<t<2$ | $1$'den $0$'a doğrusal azalır |
| diğer | $0$ |

İstenen işaretler $f(t)=x(2t-1)$ ve $g(t)=5x(-t+1)$ idi.

Hoca önce dersi hiç bilmeyen birinin bile kullanabileceği bir yolu gösterdi: $t$ yerine değer vermek. $t=0$ için $f(0)=x(2\cdot0-1)=x(-1)$ olur. Yani $x$'in $-1$'deki değeri $f$'nin $0$'daki değerine taşınır. $t=-1$ için $f(-1)=x(-3)$ bulunur. Bu yolla istenen kadar nokta eşleştirilebilir.

Derste gösterilen sistematik yol ise şudur. $2t-1$ ifadesindeki $-1$, işaretin bir birim **sağa** ötelenmesi demektir. Ötelemeden sonra eksendeki $-2,-1,0,1,2$ noktaları $-1,0,1,2,3$ olur. Sonra $t$'nin önündeki 2 katsayısı işareti iki kat sıkıştırır. Zaman eksenindeki her değer yarıya bölünür ve noktalar $-0.5,0,0.5,1,1.5$ olur. Sonuç olarak $f(t)$, $-0.5$ ile $1.5$ arasında tanımlı ve genliği aynı kalan bir işarettir (ekrandan, 00:15:00).

**Soru:** Önce 2 ile sıkıştırıp sonra 1 öteleyebilir miyim? **Cevap:** Olur, ama o zaman ifadeyi $x\big(2(t-\tfrac12)\big)$ diye düşünmek gerekir. Önce 2 ile sıkıştırılır, sonra elde edilen işaret $1/2$ birim sağa ötelenir.

> **Hocanın vurgusu:** Bu soruda çok hata yapıldı. Öteleme ve ölçekleme sırası karıştırılırsa ters işlem uygulanmış olur.

$g(t)=5x(-t+1)$ için $+1$ işaretin bir birim **sola** ötelenmesini söyler. Ötelemeden sonra noktalar $-3,-2,-1,0,1$ olur. Sonra zaman ekseninde aynalama yapılır; örneğin $-3$'teki değer $3$'e gelir. En son genlik 5 ile çarpılır. Böylece en büyük genlik 2 iken 10 olur. Sonuçta $g(t)$ işareti $-1$ ile $3$ arasında yer alır (ekrandan, 00:15:00):

| Aralık | $g(t)$ |
|---|---|
| $-1<t<0$ | $0$'dan $5$'e doğrusal artar |
| $0<t<1$ | $10$ |
| $1<t<2$ | $5$ |
| $2<t<3$ | $0$'dan $-5$'e doğrusal azalır |
| diğer | $0$ |

İkinci bir yol olarak önce aynalama yapılabilir: $x(-t)$ bulunur, sonra işaret sağa kaydırılır, çünkü $x(-t+1)=x(-(t-1))$. Hoca iki alternatifi şöyle özetledi: ya öteleyip zamanda terslersiniz ya da önce tersleyip öbür yöne ötelersiniz.

### 1.2 Sistem özellikleri: $y(t)=3x(t)^2+5t\,x(t)$

İkinci soruda giriş-çıkış ilişkisi $y(t)=3x(t)^2+5t\,x(t)$ olan sistemin doğrusallık, zamanla değişmezlik, kararlılık, nedensellik ve hafıza açısından incelenmesi isteniyordu. Ayrıca dürtü yanıtı bilindiğinde çıkışın konvolüsyonla hesaplanıp hesaplanamayacağı soruluyordu (ekrandan, 00:20:00).

**Hafıza ve nedensellik.** $t$ anındaki çıkış yalnız $x(t)$'ye bağlıdır; başka bir andaki değer kullanılmaz. Bu yüzden sistem hafızasızdır. Her hafızasız sistem aynı zamanda nedenseldir. Nedensellik, çıkışın o anki ve önceki girişlere bağlı olmasını ister. Burada önceki değerler kullanılmasa da koşul sağlanır.

**Kararlılık.** Sınırlı bir giriş sınırlı bir çıkış vermelidir. Giriş sınırlı olsa bile, örneğin $t=10^8$ anında $x=0.5$ olsa bile, $5t$ çarpanı çok büyür. Çıkış sınırsızlaşır ve sistem kararsızdır. Zaman sonsuza yaklaştıkça kararsızlık artar. Derste daha önce önünde $t$ olan ve olmayan benzer bir soru çözülmüştü.

**Doğrusallık.** $y_1(t)=3x_1(t)^2+5t\,x_1(t)$ ve $y_2(t)=3x_2(t)^2+5t\,x_2(t)$ olsun. $x_3=ax_1+bx_2$ girişi için:

$$
y_3(t)=3\big(ax_1(t)+bx_2(t)\big)^2+5t\big(ax_1(t)+bx_2(t)\big)
$$

Bu ifade $ay_1+by_2$ ile karşılaştırılır. Parantezin karesi açılınca $6ab\,x_1x_2$ çapraz terimi çıkar. $ay_1+by_2$'de ise kareler ayrı ayrı toplanır. Doğrusallığı bozan bu çapraz terimdir. Sistem doğrusal değildir (ekrandan, 00:20:00).

**Zamanla değişmezlik.** Giriş $t_0$ kadar geciktirilip yeni bir giriş gibi verilirse çıkış $3x(t-t_0)^2+5t\,x(t-t_0)$ olur. Çıkışın kendisi $t_0$ kadar geciktirilirse $3x(t-t_0)^2+5(t-t_0)x(t-t_0)$ elde edilir. Birinde $5t$, diğerinde $5(t-t_0)$ bulunduğu için ikisi eşit değildir. Sistem zamanla değişir.

**Konvolüsyon.** Konvolüsyon formülü doğrusal ve zamanla değişmeyen (LTI) sistemler için türetildi. Sistem doğrusal olmadığı anda konvolüsyon yolu kullanılamaz (ekrandan, 00:25:00).

### 1.3 Kısa sorular: örnekleme, dosya boyutu, örtüşme

Üçüncü soru boşluk doldurma ve doğru/yanlış maddelerinden oluşuyordu (ekrandan, 00:25:00).

**a) Hi-Res ses.** 5 dakikalık bir müzik 96 kHz ile kaydediliyor. Kaydın kayıpsız olması için enstrümanların en fazla 48 kHz frekansa sahip olması gerekir. Nyquist ölçütüne göre en yüksek frekansın en az iki katıyla örnekleme yapılmalıdır. Örneğin 60 kHz'lik bir enstrüman sesi 120 kHz örnekleme isterdi; 96 kHz ile örneklenirse kayıp olur.

**b) Kayıp ve örnekleme frekansı.** "Kayıp miktarı örnekleme frekansı ya da nicemleme seviyesiyle doğru orantılıdır" ifadesi yanlıştır. Örnekleme frekansı arttıkça kayıp azalır, yani ilişki ters yöndedir.

**c) İkon dosyası.** Görüntüler matris olarak düşünülür. 256 renk her pikselin 8 bitle ifade edilmesi demektir. $64\times64$ piksel için toplam bit sayısı $64\cdot64\cdot8=32768$ bittir. Bu da $4096$ bayt, yani 4 KB eder.

**d) Örnek sayısını artırma.** $x[n/3]$ dönüşümü doğrudur. $x(2t)$ işareti sıkıştırırken (örneğin $1$–$3$ aralığını $0.5$–$1.5$'e getirirken) 2'ye bölmek işareti genişletir. Aynı mantıkla $n/3$ işareti üç kat genişletir ve örnek sayısını üçe katlar.

**Soru:** $x[3n]$ yapılsaydı değer kaybı olur muydu? **Cevap:** Olurdu. Bu, derste alt örnekleme (örnek azaltma) diye anılan işlemdir. Gereğinden fazla örnek alındığında, örneğin her iki örnekten biri atılarak ($x[2n]$) yer kazanılabilir.

**f) Örtüşme.** $y(t)=\sin(500\pi t)=\sin(2\pi\cdot250t)$ işaretinin frekansı 250 Hz'dir. $f_s=500$ Hz ile örneklenince $t=n/500$ konur ve $\sin(\pi n)$ elde edilir. Hoca, işaretin en yüksek frekansının iki katıyla örneklendiği için örtüşme oluşmadığını söyledi.

> **Ders sonrası not:** Hoca "iki katıyla örneklersek örtüşme oluşmaz" dedi. Nyquist ölçütü katı eşitsizlikle ifade edilir: $f_s>2f_{max}$. Tam iki katta örneklenen bu sinüste $\sin(\pi n)=0$ olduğundan bütün örnekler sıfır çıkar ve işaret örneklerden geri elde edilemez (python ile doğrulandı).

**Soru:** Örtüşme ile tepe ve çukur noktalarını yakalamak mı kastediliyor? **Cevap:** Amaç, hızlı değişen bir işaretin frekansını öğrenip en az iki katıyla örneklemektir. Daha düşük hızda örneklenirse işaretten az örnek alınır ve bileşenler üst üste çakışır; buna örtüşme denir. Helikopter pervanesinin ya da bir aracın tekerleğinin ters yöne dönüyormuş gibi görünmesi buna örnektir. Bunun nedeni, gözün "örnekleme sıklığının" tekerleğin dönme frekansından düşük olmasıdır.

### 1.4 Sürekli zamanlı konvolüsyon

Dördüncü soruda $x(t)=t/3$ ($0\le t\le3$) ve $v(t)=1$ ($-1\le t\le1$) işaretleri veriliyor ve $y(t)=x(t)*v(t)$ isteniyordu (ekrandan, 00:35:00 ve 00:40:00). $t=3$ için $x=1$ olduğu formülden de görülür.

Hoca önce genel yapıyı hatırlattı. İki işaret de sınırlı bir aralıkta tanımlıysa beş bölge vardır: ikisinde hiç çakışma yoktur, ikisinde kısmi çakışma, birinde tam çakışma. Kısa olan işaretin kaydırılması mantıklıdır; burada kısa olan $v$'dir. Bu yüzden $x(\lambda)$ sabit tutulur ve $v(t-\lambda)$ kaydırılır. $v$ simetrik olduğundan aynalama bir değişiklik yapmaz. Kaydırılan dikdörtgenin kenarları $t-1$ ve $t+1$'dedir.

Dikdörtgen eksi sonsuzdan sağa kaydırılır. Sağ kenarı $t+1=0$ olduğunda, yani $t=-1$'de çakışma başlar. Bölgeler ve integraller (ekrandan, 00:40:00):

- **$t<-1$:** çakışma yok, $y(t)=0$.
- **$-1\le t\le1$:** kısmi çakışma.
  $$y(t)=\int_0^{t+1}1\cdot\frac{\lambda}{3}d\lambda=\left[\frac{\lambda^2}{6}\right]_0^{t+1}=\frac{(t+1)^2}{6}$$
- **$1\le t\le2$:** dikdörtgen tamamen $[0,3]$ içinde.
  $$y(t)=\int_{t-1}^{t+1}\frac{\lambda}{3}d\lambda=\left[\frac{\lambda^2}{6}\right]_{t-1}^{t+1}=\frac{2t}{3}$$
- **$2\le t\le4$:** kısmi çakışma.
  $$y(t)=\int_{t-1}^{3}\frac{\lambda}{3}d\lambda=-\frac{t^2-2t-8}{6}$$
- **$t>4$:** çakışma yok, $y(t)=0$.

Hoca ikinci bölgeyi geometriyle de gösterdi. Çakışan bölge bir üçgendir. Tabanı $t+1$, yüksekliği eğim $1/3$ olduğundan $(t+1)/3$'tür. Alan $\frac12(t+1)\frac{t+1}{3}=\frac{(t+1)^2}{6}$ olur ve integralle aynı sonuç çıkar. Son cevap parçalı fonksiyon olarak yazılmalıdır:

$$
y(t)=\begin{cases}0, & t<-1\\ (t+1)^2/6, & -1\le t\le 1\\ 2t/3, & 1\le t\le 2\\ -(t^2-2t-8)/6, & 2\le t\le 4\\ 0, & t>4\end{cases}
$$

Bölge sınırlarında değerler süreklidir: $t=1$'de $2/3$, $t=2$'de $4/3$. Bu sonuçlar python ile sayısal integralle doğrulandı.

**Soru:** Üçgen alanı yöntemiyle çözerken $t-1$ ve $t+1$ yerine $-1$ ve $1$ koydum. Bu durumda yalnız o değerler için mi sonuç bulmuş olurum? **Cevap:** Evet. Bu, sık yapılan bir hatadır. Sınırlar $t$'ye bağlı tutulmazsa yalnız o andaki değer bulunur. Her bölgede $t$'ye bağlı bir ifade elde edilmelidir.

> **Hocanın vurgusu:** Konvolüsyonda sizden beklenen, her bölge için $t$'ye bağlı ifadeleri bulup çıkışı parçalı fonksiyon olarak yazmanızdır.

## 2. Önceki Konuların Kısa Tekrarı ve Frekans Uzayına Geçiş

Hoca şimdiye kadar işlenenleri özetledi: ayrık ve sürekli işaretler, sistemlerin özellikleri, çok hızlı geçilen diferansiyel denklemler ve hem ayrık hem sürekli zamanda konvolüsyon. Diferansiyel denklemlerin ana fikri şuydu: dünyadaki pek çok sistem diferansiyel denklemlerle modellenir ve bu denklemleri daha kolay çözmenin bir yolu gerekir.

Yeni konu Fourier serileridir; kitapta üçüncü bölüm olarak geçer. Bu kısımda sistemler değil, işaretlerin dönüşümü konuşulur. Zaman eksenindeki bir işaret başka bir uzaya, **frekans uzayına** taşınır. Bu taşıma için kullanılan işlemler Fourier serilerinin hesaplanması ve Fourier dönüşümüdür. Konu frekans bilgisi ve karmaşık sayılarla ilgili matematik içerdiği için öğrenciler başta zorlanabilir.

Fourier'nin söylediği şudur: pek çok işaret, aslında hepsi, sinüs ve kosinüsler cinsinden yazılabilir. Fourier serileri periyodik işaretler içindir. Fourier dönüşümü ise periyodik olmayan işaretlere de uygulanabilir.

## 3. Farklı Frekanslı Sinüzoidlerin Toplamı ve Spektrum

Sinüs ve kosinüse birlikte **sinüzoid** denir. Bunun sebebi, birinin diğerinin ötelenmiş hali olmasıdır. Bir sinüzoidi üç parametre belirler:

- genlik,
- frekans,
- faz.

Bu üç parametre değiştirilerek sayısız farklı sinüzoid elde edilir. Farklı frekanslardaki sinüzoidlerin toplamı şöyle yazılır (ekrandan, 00:45:00):

$$
x(t)=\sum_{k=1}^{N}A_k\cos(2\pi f_k t+\varphi_k)
$$

Bu toplam zamana karşı çizilebilir. Aynı bilgi frekansa karşı çizilirse buna **spektrum gösterimi** ya da işaretin spektrumu denir.

### 3.1 MATLAB gösterimi

Hoca MATLAB'de bir örnek gösterdi. Önce 50 Hz frekanslı, genliği 5 ve fazı 0 olan bir kosinüs çizdi. Sonra buna 100 Hz frekanslı, genliği 3 olan bir kosinüs ekledi: $5\cos(2\pi\cdot50t)+3\cos(2\pi\cdot100t)$. Toplam bambaşka bir biçim aldı. Ardından genliği $-2$ ve frekansı 400 Hz olan bir bileşen daha ekledi; dalga biçimi yine değişti (ekrandan, 00:50:00). Bir bileşene $\pi/2$ faz eklemek kosinüsü sinüse çevirir ve toplam şekil yine farklılaşır.

<!-- BELİRSİZ: Karede MATLAB satırının ortası grafik penceresinin arkasında kaldığı için kodun tamamı okunamıyor; yalnız "x1 = 5*cos(2*pi..." başlangıcı ve "...pi*400*t);" sonu görünüyor. Bileşenler altyazıdan alındı. -->

Ana fikir şudur: tek bir kosinüs çizildiğinde periyodu ve genliği gözle kestirebiliriz. Birkaç bileşenin toplamında ise içinde hangi frekansların ve fazların bulunduğunu zaman grafiğinden anlayamayız. Bunu görmenin en iyi yolu Fourier dönüşümü ve Fourier serisi katsayılarını bulmaktır.

## 4. Harmonik Frekanslar ve Chirp İşareti

Önceki formülde $f_k$ frekansları rastgele olabilirdi. Şimdi frekanslar düzenli seçilir: her biri **temel frekansın** tam katıdır (ekrandan, 00:55:00).

$$
f_k=k f_0,\qquad x(t)=A_0+\sum_{k=1}^{N}A_k\cos(2\pi k f_0 t+\varphi_k)
$$

Hoca birkaç terimi açık yazdı:

$$
x(t)=A_0+A_1\cos(2\pi f_0 t+\varphi_1)+A_2\cos(2\pi\cdot 2f_0 t+\varphi_2)+A_3\cos(\dots)+\dots
$$

Adlandırmalar şöyledir:

- $A_0$: sabit terim, **DC bileşen**.
- $f_0$: **temel frekans** (fundamental), en düşük frekans.
- $2f_0$: **ikinci harmonik**, $kf_0$: $k$'ıncı harmonik.

MATLAB örneğinde temel frekans 50 Hz'dir. 100 Hz bileşeni ikinci harmonik, 400 Hz bileşeni sekizinci harmoniktir.

### 4.1 Chirp

Frekansı zamanla değişen işaretlere bir örnek **chirp** işaretidir (ekrandan, 00:55:00):

$$
x(t)=\cos(\alpha t^2)
$$

$t=0$'da $\cos0=1$'dir. $t$ büyüdükçe kosinüsün içindeki ifade hızla artar ve işaret giderek daha hızlı salınır. Sıfır anından sonsuza kadar frekansı sürekli artan bir işarettir. Hoca bu işareti MATLAB'de seslendirdi. Ses cihazlarını test etmek için çoğunlukla bu kalıp kullanılır. Çizdirildiğinde ilk kısımda geniş salınımlar, sonra giderek daralan ve hızlanan salınımlar görülür. Hoca, iletişim ortamı frekansları bastırdığı için öğrencilerin duyduğu sesin kendi duyduğundan farklı olabileceğini belirtti.

## 5. Fourier Serisi İntegrali ve Spektrumun Anlamı

> **Hocanın vurgusu:** Fourier serisinden söz ediyorsak işaret periyodik olmak zorundadır. Önce periyodiklik şartına bakılır; sağlanıyorsa işaret Fourier serisiyle analiz edilir.

Bir işareti Fourier serisine açmak, onu farklı parametrelerdeki kosinüs ve sinüslerin toplamı olarak ifade etmek demektir. Konuşma sesi de sonuçta sinüs ve kosinüslerin toplamı şeklinde yazılabilir. Katsayıların hesabı şu integralle yapılır (ekrandan, 01:00:00):

$$
a_k=\frac{1}{T_0}\int_0^{T_0}x(t)\,e^{-j(2\pi k/T_0)t}\,dt,\qquad x(t+T_0)=x(t)
$$

$T_0$ işaretin kendi periyodudur ve **temel periyot** diye adlandırılır. Temel frekansla ilişkisi $f_0=1/T_0$'dır. Bu yüzden integral şöyle de yazılabilir:

$$
a_k=\frac{1}{T_0}\int_0^{T_0}x(t)\,e^{-j2\pi f_0 k t}\,dt
$$

İntegrali alıp periyoda bölünce Fourier serisi katsayıları bulunur. Üstel terim, dönüşümün asıl işini yapan kısımdır. $a_k$'lar gösterildiğinde spektrum bilgisi elde edilir. $a_k$, $k$'ya bağlı bir dizi olduğu için **$k$'ıncı harmoniğin karmaşık genliği** olarak yorumlanır.

Hoca "spektrum" kelimesini günlük hayatta nerede duyduğumuzu sordu. Işığın dalga boyları birer frekansa karşılık gelir; frekansa bağlı değişim spektrumu gösterir. Seste de aynı kavram vardır. "Geniş spektrumlu antibiyotik" ifadesindeki gibi, kelime her yerde kapsanan aralığı anlatır.

### 5.1 Bir spektrum örneği

Ekranda bir spektrum gösterildi (ekrandan, 01:05:00). Yatay eksen Hz cinsinden frekanstır; zaman ekseni yoktur.

| Frekans | $-250$ Hz | $-100$ Hz | $0$ | $100$ Hz | $250$ Hz |
|---|---|---|---|---|---|
| Karmaşık genlik | $4e^{-j\pi/2}$ | $7e^{j\pi/3}$ | $10$ | $7e^{-j\pi/3}$ | $4e^{j\pi/2}$ |

Hoca sıfırdaki bileşenin ne olduğunu sordu. Bu bileşen $A_0$, yani DC bileşendir. Temel frekans verilmediği için kesin söylenemez, ama temel frekans 50 Hz olsaydı 100 Hz ikinci, 250 Hz beşinci harmonik olurdu. İşarette 0 Hz, 100 Hz ve 250 Hz olmak üzere üç bileşen vardır ve bunların genlik ve faz bilgisi spektrumda okunur. İlginç olan, sağdaki pozitif frekansların yanında solda **negatif frekansların** da bulunmasıdır. Bunun nedeni ilerleyen bölümlerde açıklandı.

## 6. Gerçek Hayattan Örnekler: Müzik ve Konuşma

Nota tablolarında yatay eksen zamanı gösterir. Her an hangi notaya basılacağı ve ne kadar süre basılacağı yazılıdır. Örneğin A ile gösterilen La notasının standart frekansı 440 Hz'dir. Yani müzik yazımında zaman ile frekans iç içedir.

Her basılan nota, ilgili frekansta bir kosinüs gibi düşünülebilir; müzik bunların toplamıdır. Akorlarda aynı anda birden fazla notaya basılır. Bu, MATLAB'de birkaç kosinüsü üst üste eklemeye benzer. Hoca bir müzik parçasının (Für Elise) dalga biçimini gösterdi (ekrandan, 01:10:00). Grafik tam sinüs biçiminde değildir, ama giderek artan ve azalan genlikte sinüs benzeri salınımlar görülür.

İnsan sesinde de durum benzerdir. "BAT" gibi bir kelimede sesli harf söylendiği sürece ses dalgası kendini tekrar eden, periyodik bir yapı gösterir; sessiz harfe geçilince bu yapı değişir. Sesli harflerin belirli baskın frekansları vardır. Bilgisayarla üretilen sesler buna göre ayarlanarak insan sesi taklit edilebilir. Sonuçta hiçbir gerçek işaret tek bir bileşenden oluşmaz; her ses birden fazla frekans içerir ve sinüs-kosinüs toplamıyla temsil edilmeye çalışılır.

## 7. Euler Formülleri ve Karmaşık Sayılar

> **Hocanın vurgusu:** Euler formülleri Fourier serileri ve dönüşümlerinde en çok kullanacağımız şeydir. Mutlaka bilin ya da en azından türetmeyi bilin.

Temel eşitlikler şunlardır (ekrandan, 01:25:00):

$$
e^{j\omega t}=\cos\omega t+j\sin\omega t,\qquad e^{-j\omega t}=\cos\omega t-j\sin\omega t
$$

Üstte artı varsa arada da artı, eksi varsa arada da eksi olur; bu yüzden akılda tutmak kolaydır. İki eşitlik alt alta toplanınca $j\sin$ terimleri birbirini götürür:

$$
e^{j\omega t}+e^{-j\omega t}=2\cos\omega t\quad\Rightarrow\quad \cos\omega t=\frac12\left(e^{j\omega t}+e^{-j\omega t}\right)
$$

İkinci eşitlik $-1$ ile çarpılıp toplanırsa bu kez kosinüsler birbirini götürür:

$$
\sin\omega t=\frac{1}{2j}\left(e^{j\omega t}-e^{-j\omega t}\right)
$$

### 7.1 Karmaşık sayının açısı

$a+jb$ karmaşık sayısı düzlemde yatay (gerçel) eksende $a$, dikey (sanal) eksende $b$ ile gösterilir. Aynı sayı genlik ve açıyla da yazılabilir: $C\angle\theta$.

**Soru (derste sözlü):** $a=0$, $b=1$, yani sayı $j$ ise açısı nedir? **Cevap:** $90^\circ$. Gerçel kısmı 0, sanal kısmı 1 olan nokta sanal eksenin üzerindedir.

**Soru (derste sözlü):** $-j$'nin açısı nedir? **Cevap:** $270^\circ$, yani $-90^\circ$. Nokta sanal eksenin negatif yönündedir.

## 8. Kosinüs ve Sinüsün Spektrumu, Negatif Frekans

### 8.1 Kosinüs

Ters Euler formülüyle:

$$
A\cos(7t)=\frac{A}{2}e^{j7t}+\frac{A}{2}e^{-j7t}
$$

$1/2$ katsayıları formülden gelir: genliğin yarısı bir bileşende, yarısı diğerindedir. $e^{j7t}$ pozitif frekansı, $e^{-j7t}$ negatif frekansı gösterir. Spektrumdaki sol taraf bu ikinci bileşenden gelir. Kosinüsün DC bileşeni yoktur. İfade $A\cos(2\pi\cdot7t)$ olsaydı Hz ekseninde $+7$ ve $-7$ Hz'de $A/2$ genlikli iki çizgi bulunurdu.

Negatif frekansı sezgisel olarak anlamak için hoca Doppler etkisini örnek verdi. Sürekli aynı tonu çalan bir polis sireni ya da tren size yaklaşırken ve uzaklaşırken farklı duyulur; ses aynıdır, algı değişir. Yine de derste negatif frekans her durumda Euler açılımının sonucu olarak dikkate alınacaktır.

### 8.2 Sinüs

Ekrandaki slayt (ekrandan, 01:35:00):

$$
A\sin(7t)=\frac{A}{2j}e^{j7t}-\frac{A}{2j}e^{-j7t}=\frac12Ae^{-j0.5\pi}e^{j7t}+\frac12Ae^{j0.5\pi}e^{-j7t}
$$

Paydadaki $j$'den kurtulmak için hoca şu adımı gösterdi:

$$
\frac{-1}{j}=\frac{-1\cdot(-j)}{j\cdot(-j)}=\frac{j}{-j^2}=j=e^{j0.5\pi}
$$

Benzer şekilde $\frac{1}{j}=-j=e^{-j0.5\pi}$'dir. Böylece:

- pozitif frekansta faz $-0.5\pi$,
- negatif frekansta faz $+0.5\pi$.

Kosinüste faz bileşeni çıkmazken sinüste bir faz terimi ortaya çıkar. Bu beklenir, çünkü sinüs kosinüsün $\pi/2$ ötelenmiş halidir. İçine $2\pi$ eklenmiş hali için spektrumda $+7$ Hz'de $\frac{A}{2}e^{-j0.5\pi}$, $-7$ Hz'de $\frac{A}{2}e^{j0.5\pi}$ bulunur (ekrandan, 01:40:00).

> **Ders sonrası not:** Tabletteki el yazısında üsler $e^{\mp j0.5t}$ gibi okunuyor; doğrusu $e^{\mp j0.5\pi}$'dir.

Spektrumun yatay ekseni bazen Hz yerine rad/s ($\omega$) olarak çizilir. $\omega=2\pi f$ olduğundan 7 Hz, $\omega=14\pi$ rad/s'ye karşılık gelir. Slayttaki $A\sin(7t)$ çiziminde eksen $\omega$ olarak düşünülmüştür.

Bir sinüzoidi belirleyen üç parametrenin hepsi spektrumdan okunur. Yatay eksen frekansı, çizginin üzerindeki karmaşık sayının büyüklüğü genliği, açısı fazı verir. Zaman gösterimi ile frekans gösterimi aynı işaretin iki farklı görünüşüdür.

## 9. Spektrumdan Zaman İşaretine

Hoca 5.1'deki spektrumu verip $x(t)$'nin yazılmasını istedi.

**Soru (derste sözlü):** Spektrumu verilen işaretin zaman ifadesi nedir? Bir öğrenci $14\cos(100t)$ yazdı. **Cevap:** Spektrumda frekanslar Hz cinsinden verilmiştir, rad/s değil. Bu yüzden üstel terimde $2\pi f$ yazılmalıdır.

Çözüm adımları şöyledir. Önce bileşenlere bakılır: 0 Hz'de bir DC bileşen, 100 Hz'de ve 250 Hz'de bileşenler var. DC bileşen $10$ olarak doğrudan yazılır; negatif frekansta karşılığı yoktur. 100 Hz için pozitif ve negatif bileşenler, sonra 250 Hz için ikisi eklenir (ekrandan, 01:50:00):

$$
x(t)=10+7e^{-j\pi/3}e^{j2\pi(100)t}+7e^{j\pi/3}e^{-j2\pi(100)t}+4e^{j\pi/2}e^{j2\pi(250)t}+4e^{-j\pi/2}e^{-j2\pi(250)t}
$$

Slaytta bilgiler iki liste olarak da verildi (ekrandan, 01:50:00):

| Frekans | Genlik | Faz |
|---|---|---|
| $-250$ Hz | 4 | $-\pi/2$ |
| $-100$ Hz | 7 | $+\pi/3$ |
| $0$ Hz | 10 | $0$ |
| $100$ Hz | 7 | $-\pi/3$ |
| $250$ Hz | 4 | $+\pi/2$ |

**Soru:** DC bileşenin fazı neden 0? **Cevap:** 10 sayısı karmaşık sayı olarak $10+j\cdot0$'dır. Yalnız gerçel eksende bulunan bir sayının gerçel eksenle yaptığı açı sıfırdır. Ayrıca DC bileşen $\cos(0\cdot t)=1$ ile çarpılmış gibi düşünülebilir.

Aynı frekanstaki iki terim aralarında artı ile birleşiyorsa $\cos\theta=\frac12(e^{j\theta}+e^{-j\theta})$ kalıbına uyar. Arada eksi olsaydı sinüs kalıbı kullanılırdı. Faz açısı varsa kalıp $\cos(\omega t+\varphi)=\frac12(e^{j\varphi}e^{j\omega t}+e^{-j\varphi}e^{-j\omega t})$ olur. Buna göre:

$$
x(t)=10+14\cos(2\pi\cdot100t-\pi/3)+8\cos(2\pi\cdot250t+\pi/2)
$$

Üstel ifade ile bu kosinüslü ifadenin aynı olduğu python ile sayısal olarak doğrulandı. Özetle bir $x(t)$ verildiğinde spektrum çizilebilmeli, bir spektrum verildiğinde $x(t)$ yazılabilmelidir. Bu, zaman gösteriminden frekans gösterimine ve geriye geçiştir.

## 10. Genel Form, Sentetik Sesli Harf ve Polar Gösterim

### 10.1 Genel form

Özet slaytta (ekrandan, 01:55:00):

$$
x(t)=A_0+\sum_{k=1}^{N}A_k\cos(2\pi f_k t+\varphi_k)=X_0+\sum_{k=1}^{N}\mathrm{Re}\left\{X_k e^{j2\pi f_k t}\right\}
$$

$$
X_k=A_ke^{j\varphi_k},\qquad \mathrm{Re}\{z\}=\frac12z+\frac12z^*
$$

$$
x(t)=X_0+\sum_{k=1}^{N}\left\{\frac12X_ke^{j2\pi f_k t}+\frac12X_k^*e^{-j2\pi f_k t}\right\}
$$

Burada en önemli büyüklükler genlik $A_k$, frekans $f_k$ ve faz $\varphi_k$'dir.

### 10.2 Sentetik sesli harf

Bilgisayarda "A" ile "H" seslerinin birlikte söylenmesine benzeyen bir ses üretilmek isteniyor. Önceden yapılmış bir analize göre bu seste 200, 400, 500, 1600 ve 1700 Hz'de bileşenler vardır. Tablodaki sayılarda virgül binlik ayırıcıdır; örneğin "12,226" on iki binden büyük bir genliği gösterir. Hoca bu bileşenleri MATLAB'de topladı ve sesini dinletti (ekrandan, 02:00:00):

```matlab
t = 0:0.0001:2;
x = 12226*cos(2*pi*200*t +1.508)+...
    29416*cos(2*pi*400*t+1.876)+...
    48836*cos(2*pi*500*t-0.185)+...
    13621*cos(2*pi*1600*t-1.449)+...
    4723*cos(2*pi*1700*t);
sound(x);
```

<!-- BELİRSİZ: 500 Hz satırındaki faz değerinin bir kısmı fare imlecinin altında kalıyor; "-0.185" olarak okundu. -->

Ses gerçek insan sesine pek benzemez, ama birden fazla kosinüsün birleşiminin kendine özgü bir karakteri olduğu duyulur.

**Soru:** Tabloda negatif frekanslar yok. Spektrumda onları da gösterecek miyiz? **Cevap:** Kesinlikle. Spektrum çiziliyorsa her zaman negatif frekanslardan söz edilir. Her bileşenin karmaşık eşleniği karşı tarafa yansıtılır. Önceki örnekte de 100 Hz'deki değerin eşleniği $-100$ Hz'deydi.

### 10.3 Polar gösterim

Spektrumdaki $X_k$ değerleri karmaşık sayılardır. Bir karmaşık sayının büyüklüğü ve açısı vardır. Bu yüzden spektrum iki ayrı grafik olarak da çizilebilir: **genlik spektrumu** ve **faz spektrumu**. Buna polar format denir. Stüdyolarda kullanılan donanımsal spektrum analizörleri sesi alıp spektrumunu bu şekilde gösterir.

Örneğin $A\sin(100t)$, $\omega$ eksenine göre çizilirse $\pm100$ rad/s'de genlik $A/2$ olur. Faz spektrumunda sinüs kalıbına göre $+100$'de $-\pi/2$, $-100$'de $+\pi/2$ bulunur (8.2'deki slaytla aynı yapı).

<!-- BELİRSİZ: Altyazıda faz işaretlerinin hangi frekansa konduğu sözlü anlatımda karışık; değerler 8.2'deki slayttaki kuralla yazıldı. -->

### 10.4 Periyot ve harmonikler

Sentetik sesin dalga biçimine bakınca işaret 10 ms'de bir kendini tekrar eder. Temel periyot $T_0=10$ ms'dir.

**Soru (derste sözlü):** 10 ms kaç Hz'e karşılık gelir? **Cevap:** $f_0=1/0.01=100$ Hz.

Buna göre 200 Hz ikinci, 400 Hz dördüncü, 500 Hz beşinci, 1600 Hz on altıncı ve 1700 Hz on yedinci harmoniktir.

## 11. Fourier Serisinin Motivasyonu: Sinüzoid Girer, Sinüzoid Çıkar

Slaytta şu söz vardı: Fourier serisi, gerçek dünyadaki hemen her **periyodik** işareti uygun genlik ve fazlardaki sinüzoidlerin toplamı olarak yazmamızı sağlar (ekrandan, 02:25:00). Periyodik olmayan işaretlere bu haliyle uygulanmaz; bu fikir daha sonra periyodik olmayan işaretlere genişletilecektir.

Neden sinüzoidlere bu kadar önem veriliyor? Devre teorisindeki sinüzoidal analizin temel sonucu şudur: **sinüzoid girer, sinüzoid çıkar**. Frekans aynı kalır, yalnız genlik ve faz değişir. Şebeke gerilimi saniyede 50 periyotluk sinüs biçimindedir. Prizden alınan gerilime direnç, bobin ya da kondansatör bağlansa bile çıkıştaki gerilimin frekansı yine 50 Hz olur.

Slayttaki RL devresinde giriş $A\cos(\omega_0t+\phi)$, çıkış $B\cos(\omega_0t+\theta)$'dır. Bobin gerilimi akımın türevine bağlıdır ($v_L=L\,di/dt$). Bu yüzden devre bir diferansiyel denklemle ifade edilir. Çıkış $y(t)=B\cos(\omega_0t+\theta)$ diye varsayılır ve türevleri alınıp denklemde yerine konur. Örneğin birinci türev $\dot y(t)=-\omega_0B\sin(\omega_0t+\theta)$'dır. Denklem çözülünce $B$ ve $\theta$ bulunur. Bu yol diferansiyel denklem bilgisi ister. Fourier serileri ise aynı işi daha kolay yoldan yapma imkânı verir.

Girişe başka frekanslar da verilebilir, örneğin $A\cos(\omega_1t+\phi)$ ya da çok yüksek frekanslı $A\cos(10^9t+\phi)$. Her frekansta çıkışın genliği ve fazı farklı olur. Bu, devrenin frekansa göre davranışını gösterir. Örneğin bir filtre düşük frekansları geçirip yüksek frekansları bastırabilir.

**Soru (derste sözlü):** Birden fazla kaynak olan bir devre nasıl çözülür? **Cevap:** Süperpozisyonla. Sistem doğrusal olduğu için her giriş ayrı ayrı uygulanıp çıkışlar toplanır. Her frekans kendi frekansında bir çıkış verir; frekanslar korunur, genlik ve faz değişir.

Fourier serisinin mantığı da budur. İşaret bir bütün olarak ele alınmaz. Süperpozisyondaki gibi sinüzoidal parçalara ayrılır ve sonuca bu parçalar üzerinden gidilir. Kosinüsün türevi bilindiği için işlem kolaydır. Bilinmeyen bir fonksiyonun türevini almak zor olabilirdi. Ama her şey kosinüs cinsinden yazılırsa türevler tek bir kalıpla bulunur.

## 12. Temel Frekans, Harmonikler ve Parametrelerin Etkisi

Temel frekans $\omega_0$ rad/s cinsindendir ve $\omega_0=2\pi f_0$ ile hesaplanır; tersine $f_0=\omega_0/2\pi$. $k$ harmonik numarasıdır ve her zaman tam sayıdır. Slayttaki örnekte $\omega_0=30$ rad/s ise kullanılan frekanslar $0,30,60,90,\dots$ olur; $f_0=30/2\pi$'dir (ekrandan, 02:30:00).

Sonra $\omega_0=2\pi$ seçildi, yani $f_0=1$ Hz, $T_0=1$ s. $k=1,2,3$ için:

$$
x(t)=A_1\cos(2\pi t+\phi_1)+A_2\cos(2\times2\pi t+\phi_2)+A_3\cos(3\times2\pi t+\phi_3)
$$

Bilinmeyen parametreler $A_1,\phi_1,A_2,\phi_2,A_3,\phi_3$'tür. İlk durumda $A_1=1.0$, $A_2=0.5$, $A_3=0.5$, $\theta_1=0$, $\theta_2=\pi/4$, $\theta_3=\pi/2$ alınıp MATLAB'de çizilmiştir (ekrandan, 02:30:00). Sonraki durumlarda önce fazlar sabit tutulup genlikler değiştirildi, sonra genlikler sabit tutulup fazlar değiştirildi.

<!-- BELİRSİZ: Diğer iki durumun parametre değerleri karede görünmüyor. -->

İki sonuç çıkar:

- Çıkışların hiçbiri birbirine benzemez. Her parametre önemlidir; analizde elde edilen değerler kilit rol oynar.
- Katsayılar ne olursa olsun bütün toplamların periyodu aynıdır, 1 saniye. Bunu belirleyen en düşük frekanslı bileşendir. Birinci bileşen 1 saniyede, ikincisi $1/2$ saniyede, üçüncüsü $1/3$ saniyede bir tekrar eder. Toplam ise her zaman temel frekansın belirlediği periyotla tekrar eder. Bu yüzden ona temel frekans denir ve bütün harmonik ilişkileri onun üzerinden tanımlanır.

$A_0$ terimi işareti genlik ekseninde yukarı ya da aşağı öteler. Örneğin $\cos t$ işareti $-1$ ile $1$ arasında salınır. $5+\cos t$ ise ortalaması 5 civarında olan aynı biçimde bir işarettir. DC bileşenin frekans ve faz bilgisi yoktur, ya da ikisi de sıfırdır.

Fourier serisinde amaç, periyodik olduğu bilinen bir işaretin temel frekansını bulmak ve bunun katlarındaki $A_k$ ile $\theta_k$ değerlerini kestirmektir.

## 13. Fourier Serisinin Üç Formu

Kitaplarda Fourier serisi üç farklı biçimde karşınıza çıkabilir. Üçü de birbirine denktir.

**1. Karmaşık üstel form:**

$$
x(t)=\sum_{k=-\infty}^{\infty}c_k e^{jk\omega_0 t}
$$

Genlik-faz formu iki bileşenle açılırsa $A_0+A_1\cos(\omega_0t+\phi_1)+A_2\cos(2\omega_0t+\phi_2)+\dots$ elde edilir. Her kosinüs Euler ile iki üstel terime ayrılır. DC terim $c_0$ olur. Pozitif üstelin katsayısı $c_1$, negatifinki $c_{-1}$ olur. Yani her kosinüsten biri $k$, diğeri $-k$ indisli iki katsayı çıkar.

**2. Sinüs-kosinüs (trigonometrik) form:** $\cos(\alpha+\beta)=\cos\alpha\cos\beta-\sin\alpha\sin\beta$ özdeşliğiyle her terim açılır. Kosinüsün önündeki katsayıya $a_k$, sinüsün önündekine $b_k$ denir:

$$
x(t)=a_0+\sum_{k=1}^{\infty}\left[a_k\cos(k\omega_0t)+b_k\sin(k\omega_0t)\right]
$$

**3. Genlik-faz formu:** Şimdiye kadar kullanılan form, $x(t)=A_0+\sum A_k\cos(k\omega_0t+\theta_k)$.

Genlik-faz formunda $A_0,A_k,\theta_k$; sinüs-kosinüs formunda $a_0,a_k,b_k$; üstel formda yalnız $c_k$ bulunur. Biri bilinince diğerlerine geçmek kolaydır. Dönüşüm formülleri (ekrandan, 03:10:00):

| Hedef | Formül |
|---|---|
| Genlik-faz ← sinüs-kosinüs | $A_0=a_0$, $A_k=\sqrt{a_k^2+b_k^2}$, $\theta_k=\tan^{-1}(-b_k/a_k)$ |
| Sinüs-kosinüs ← genlik-faz | $a_0=c_0$, $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$ |
| Üstel ← genlik-faz | $c_0=A_0$, $c_k=\frac12A_ke^{j\theta_k}$, $c_{-k}=\frac12A_ke^{-j\theta_k}$ ($k=1,2,3,\dots$) |
| Üstel ← sinüs-kosinüs | $c_0=a_0$, $c_k=\frac12(a_k-jb_k)$, $c_{-k}=\frac12(a_k+jb_k)$ |
| Sinüs-kosinüs ← üstel | $a_0=c_0$, $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$ |

Slaytta üstel form "matematik yapmak için en iyisi ($c_k$'lar fazör gibidir)", trigonometrik form ise "bazı özel durumlar için en iyisi" diye nitelendi. Hesaplanmış $c_k$'lardan genlik-faz formuna geçerken $A_k=2|c_k|$, $\theta_k=\angle c_k$ kullanılır.

### 13.1 Örnek: üç form arasında dönüşüm

Slayttaki örnek (ekrandan, 02:45:00):

$$
x(t)=\cos(t)+0.5\cos(4t+\pi/3)+0.25\cos(8t+\pi/2)
$$

Bu işaret zaten genlik-faz formundadır ve $\omega_0=1$'dir. Birinci terim temel bileşen, ikincisi dördüncü harmonik, üçüncüsü sekizinci harmoniktir:

| $k$ | $A_k$ | $\theta_k$ |
|---|---|---|
| 1 | 1 | 0 |
| 4 | 0.5 | $\pi/3$ |
| 8 | 0.25 | $\pi/2$ |

Diğer bütün $A_k$'lar sıfırdır. $A_0$ yoktur.

**Üstel forma geçiş.** $c_k=\frac12A_ke^{j\theta_k}$ formülü kullanılır.

- $c_1=\frac12\cdot1\cdot e^{j0}=0.5$, $c_{-1}=0.5$.
- $c_4=\frac12\cdot0.5\cdot e^{j\pi/3}=0.25e^{j\pi/3}$, $c_{-4}=0.25e^{-j\pi/3}$.
- $c_8=\frac12\cdot0.25\cdot e^{j\pi/2}=0.125e^{j\pi/2}$, $c_{-8}=0.125e^{-j\pi/2}$.

$$
x(t)=\left[0.5e^{jt}+0.5e^{-jt}\right]+\left[0.25e^{j\pi/3}e^{j4t}+0.25e^{-j\pi/3}e^{-j4t}\right]+\left[0.125e^{j\pi/2}e^{j8t}+0.125e^{-j\pi/2}e^{-j8t}\right]
$$

> **Ders sonrası not:** Hoca anlatırken sekizinci harmoniğin genliğini bir yerde 0.5 diye söyledi; slayttaki ve doğru değer 0.25'tir.

**Sinüs-kosinüs formuna geçiş.** $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$ formülleri kullanılır. Faz sıfırsa $\sin\theta=0$ olduğundan sinüs bileşeni çıkmaz; birinci terim olduğu gibi $\cos t$ kalır. Dördüncü harmonikte $\pi/3$'lük faz olduğu için bir sinüs bileşeni ortaya çıkar. Sekizinci harmonikte kosinüs $\pi/2$ ötelenmiştir. Bu yüzden kosinüs katsayısı sıfır, sinüs katsayısı sıfırdan farklıdır.

- $a_1=1$, $b_1=0$.
- $a_4=0.5\cos(\pi/3)=0.25$, $b_4=-0.5\sin(\pi/3)\approx-0.433$.
- $a_8=0.25\cos(\pi/2)=0$, $b_8=-0.25\sin(\pi/2)=-0.25$.

$$
x(t)=\cos t+\left[0.25\cos4t-0.433\sin4t\right]-0.25\sin8t
$$

> **Ders sonrası not:** Slaytta (ekrandan, 02:50:00) $b_4=0.43$, $b_8=0.25$ ve son ifadede $+0.25\sin(8t)$ yazıyor. $b_k=-A_k\sin\theta_k$ formülüne göre doğrusu $b_4\approx-0.433$ ve $b_8=-0.25$'tir. Slayttaki son ifadede $-0.43\sin(4t)$ doğrudur, ama sekizinci harmonik $-0.25\sin(8t)$ olmalıdır, çünkü $\cos(8t+\pi/2)=-\sin(8t)$. Doğru ifade python ile asıl işaretle karşılaştırılarak doğrulandı.

Hoca, dönüşümlerin temelini şöyle hatırlattı: $a$ parametreleri kosinüslerin, $b$ parametreleri sinüslerin katsayılarıdır.

## 14. Fourier Katsayılarının Analitik Hesabı

### 14.1 Genel formüller

İşaret periyodik olduğu için önce temel periyot bulunur; bunun için en düşük frekanslı bileşene bakılır. İntegral herhangi bir $t_0$'dan $t_0+T$'ye, yani tam bir periyot boyunca alınır:

$$
c_k=\frac{1}{T}\int_{t_0}^{t_0+T}x(t)e^{-jk\omega_0t}\,dt,\qquad k=\dots,-2,-1,0,1,2,\dots
$$

$k=0$ için $e^{0}=1$ olduğundan:

$$
c_0=\frac{1}{T}\int_0^{T}x(t)\,dt
$$

DC bileşen, işaretin bir periyot boyunca **zaman ortalamasıdır**.

**Soru (derste sözlü):** Kosinüsün bir periyot boyunca zaman ortalaması nedir? **Cevap:** Sıfır; pozitif ve negatif alanlar birbirini götürür. Sabit 5'in ortalaması 5'tir. $5+\cos t$'nin ortalaması da yine 5'tir. Bu yüzden şekle bakarak $c_0$'ı kestirmek kolaydır.

Diğer katsayılar için $k$ yerine değer verilir: $c_1$ için $k=1$, $c_2$ için $k=2$ konur. $k$'nın değeri sonucu doğrudan etkiler; Fourier analizinin en önemli kısmı budur.

Sinüs-kosinüs formunda $a_0=c_0$'dır. $a_k$ ve $b_k$ için işaret sırasıyla kosinüs ve sinüsle çarpılıp integral alınır, çünkü $a_k$ kosinüsün, $b_k$ sinüsün katsayısıdır. Örneğin $a_4$ için:

$$
a_4=\frac{2}{T}\int_{t_0}^{t_0+T}x(t)\cos(4\omega_0t)\,dt
$$

Genlik-faz formu doğrudan bir integralle bulunmaz. Önce üstel ya da sinüs-kosinüs formunda hesap yapılır, sonra dönüşüm formülleriyle geçilir. Kitaplarda en çok $c_k$'lar tercih edilir; derste de çoğunlukla onlar kullanılacak.

### 14.2 Örnek: kare dalga

Ekranda periyodik bir kare dalga gösterildi (ekrandan, 03:05:00). İşaret $[0,1)$ aralığında 1, $[1,2)$ aralığında 0'dır ve böyle tekrar eder. Periyot $T=2$ olduğundan $\omega_0=2\pi/2=\pi$ rad/s'dir. Kolaylık için $t_0=0$ seçilir:

$$
c_k=\frac12\int_0^2x(t)e^{-jk\pi t}dt=\frac12\left[\int_0^1 1\cdot e^{-jk\pi t}dt+\int_1^2 0\cdot e^{-jk\pi t}dt\right]=\frac12\int_0^1e^{-jk\pi t}dt
$$

İkinci integral sıfırdır, çünkü işaret o aralıkta sıfırdır. Hesap $k$'ya bağlı genel olarak sürdürülür; her $c_k$'yı ayrı ayrı bulmak zaman alır:

$$
c_k=\frac12\left[\frac{1}{-jk\pi}e^{-jk\pi t}\right]_0^1=\frac{j}{2k\pi}\left[e^{-jk\pi}-1\right]
$$

Şimdi $e^{-jk\pi}$'nin değerine bakılır. Hoca bunu birim çember üzerinde dönen bir fazörle açıkladı.

**Soru (derste sözlü):** Açı $2\pi$ ise $e^{-j2\pi}$ kaçtır? **Cevap:** 1. Açının $2\pi$ olması tam bir tur demektir. Euler ile de görülür: $\cos2\pi-j\sin2\pi=1$.

Çift $k$ için $e^{-jk\pi}=1$ olur ve köşeli parantez $1-1=0$ verir. Tek $k$ için, örneğin $k=1$'de, fazör $\pi$ kadar döner ve gerçel eksenin ters yönüne gelir: $e^{-j\pi}=\cos\pi-j\sin\pi=-1$. Parantez $-1-1=-2$ olur:

$$
c_k=\frac{j}{2k\pi}(-2)=\frac{-j}{k\pi}
$$

Bu formül $k=0$ için geçerli değildir, çünkü paydada $k$ var. $c_0$ ayrıca hesaplanır:

$$
c_0=\frac12\int_0^1 1\,dt=\frac12
$$

Bu değer şekilden de tahmin edilir: işaret periyodun yarısında 1, yarısında 0'dır, ortalaması $1/2$'dir. Buna DC seviye ya da DC ofset denir. Sonuç (ekrandan, 03:05:00):

$$
c_k=\begin{cases}1/2, & k=0\\ 0, & k\ \text{çift},\ k\neq0\\ -j/(k\pi), & k\ \text{tek}\end{cases}
$$

Bu değerler python ile sayısal integralle doğrulandı.

**Soru:** $t_0$'a istediğimiz değeri verebilir miyiz? Neden 0 seçtik? **Cevap:** İşaret periyodik olduğu için integralin nerede başlayıp bittiği önemli değildir; yeter ki bir tam periyot alınsın. Örneğin $0.5$'ten $2.5$'e integral alınsa da zaman ortalaması $0.5$ çıkar ve $c_k$'lar aynı bulunur. 0, hesabı kolaylaştırdığı için seçildi.

### 14.3 İşareti katsayılardan yeniden yazmak

Katsayılar bulununca işaret üstel formda yazılır:

$$
x(t)=\sum_{k=-\infty}^{\infty}c_ke^{jk\pi t}=c_0+c_1e^{j\pi t}+c_2e^{j2\pi t}+c_3e^{j3\pi t}+\dots
$$

Çift indisli katsayılar sıfır olduğu için yazılmaz. Tek indislilerin değeri $k$'ya bağlıdır: $c_1=-j/\pi$, $c_3=-j/(3\pi)$, $c_5=-j/(5\pi)$, ...

> **Ders sonrası not:** Hoca bir yerde "$C_2$ için $-j/2\pi$" dedi; çift indisli katsayılar sıfırdır. Kastedilen sıradaki sıfırdan farklı katsayı $c_3=-j/(3\pi)$'dir.

Üstel formdan sinüs-kosinüs formuna geçiş kolaydır: $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$. Hoca bu dönüşümü öğrencilere bıraktı (bkz. Örnek Sorular).

## Örnek Sorular

**Soru 1 (ekrandan, 00:15:00).** Verilen sürekli zamanlı $x(t)$ işaretine göre $f(t)=x(2t-1)$ ve $g(t)=5x(-t+1)$ işaretlerini çiziniz. ($x(t)$: $-2<t<-1$ aralığında $-1$'den $0$'a doğrusal, $-1<t<0$ aralığında 1, $0<t<1$ aralığında 2, $1<t<2$ aralığında $1$'den $0$'a doğrusal.)

> **Çözüm:** a) Sağa 1 ötele, sonra 2 ile ölçekle: $f(t)$, $-0.5<t<0$ aralığında $-1$'den $0$'a doğrusal, $0<t<0.5$ aralığında 1, $0.5<t<1$ aralığında 2, $1<t<1.5$ aralığında $1$'den $0$'a doğrusal. b) Sola 1 ötele, zamanda tersle, genliği 5 ile çarp: $g(t)$, $-1<t<0$ aralığında $0$'dan $5$'e doğrusal, $0<t<1$ aralığında 10, $1<t<2$ aralığında 5, $2<t<3$ aralığında $0$'dan $-5$'e doğrusal.

**Soru 2 (ekrandan, 00:20:00).** Giriş-çıkış ilişkisi $y(t)=3x(t)^2+5t\,x(t)$ olan sistemi a) doğrusallık, zamanla değişmezlik, kararlılık, nedensellik ve hafıza açısından inceleyiniz. b) Dürtü yanıtı $h(t)$ bilindiğinde çıkış konvolüsyonla hesaplanabilir mi?

> **Çözüm:** a) Doğrusal değil (kare terim çapraz terim doğurur), zamanla değişen ($5t$ ile $5(t-t_0)$ farklı), hafızasız, nedensel, kararsız ($5t$ çarpanı). b) Konvolüsyon yalnız LTI sistemlerde tanımlıdır; bu sistem LTI olmadığı için kullanılamaz.

**Soru 3 (ekrandan, 00:25:00).** Boşlukları doldurunuz ya da doğru seçeneği işaretleyiniz.

- a) 5 dakikalık bir müzik Hi-Res Audio kalitesinde (96 kHz) kaydedilecektir. Kaydın kayıpsız olması için müzikteki enstrümanların en fazla ____ frekansa sahip olması gerekir.
- b) Analog işaretlerin sayısal işarete dönüştürülmesinde meydana gelen kayıp miktarı örnekleme frekansı ya da nicemleme seviyesi ile doğru orantılıdır. (Doğru/Yanlış)
- c) $64\times64$ boyutlu bir ikon dosyası 256 farklı renk içermektedir. Bu dosya bellekte ____ KB yer kaplar.
- d) Sayısal bir işaretin ($x[n]$) örnek sayısını üç katına çıkarmak için $x[n/3]$ dönüşümü yapılabilir. (Doğru/Yanlış)
- e) $y[n]=y[n+1]+x[n]+x[n-1]$ sistemi bellekli/belleksiz ve nedensel/nedensel olmayan bir sistemdir.
- f) $y(t)=\sin(500\pi t)$ analog işareti $f_s=500$ Hz ile örneklendiğinde ____ sayısal işareti elde edilir. Bu işlem sonunda örtüşme (aliasing) oluşur/oluşmaz.

> **Çözüm:** a) 48 kHz. b) Yanlış; örnekleme frekansı arttıkça kayıp azalır. c) $64\cdot64\cdot8=32768$ bit $=4096$ bayt $=4$ KB. d) Doğru. e) Derste konuşulmadı; anahtarda "belleksiz" ve "nedensel olmayan" işaretli. f) $\sin(\pi n)$; anahtara göre örtüşme oluşmaz.

> **Ders sonrası not:** e maddesinde çıkış $x[n-1]$'e ve $y[n+1]$'e bağlıdır; yani sistem o anki değer dışındaki değerleri kullanır. Tanım gereği sistem **bellekli** ve nedensel olmayandır; anahtardaki "belleksiz" işareti büyük olasılıkla hatalıdır. f maddesi için 1.3'teki nota bakınız: tam iki katta örneklenen bu sinüsün bütün örnekleri sıfırdır.

**Soru 4 (ekrandan, 00:25:00 ve 00:40:00).** $x(t)=t/3$ ($0\le t\le3$, diğer yerlerde 0) ve $v(t)=1$ ($-1\le t\le1$, diğer yerlerde 0) işaretleri için $y(t)=x(t)*v(t)$ sonucunu adım adım hesaplayınız ve yaklaşık olarak çiziniz.

> **Çözüm:** $y(t)=0$ ($t<-1$); $(t+1)^2/6$ ($-1\le t\le1$); $2t/3$ ($1\le t\le2$); $-(t^2-2t-8)/6$ ($2\le t\le4$); $0$ ($t>4$). Ayrıntılar için 1.4'e bakınız. Çizim: $t=-1$'de 0'dan başlayan parabolik artış ($t=1$'de $2/3$), $t=2$'ye kadar doğrusal artış ($4/3$), $t=4$'e kadar parabolik azalış (0).

**Soru 5 (derste sözlü, 00:28:21).** $x[n]$ yerine $x[3n]$ yapılsaydı değer kaybı olur muydu?

> **Çözüm:** Evet. $x[3n]$ örnek azaltmadır (alt örnekleme); her üç örnekten yalnız biri kalır.

**Soru 6 (derste sözlü, 01:04:25).** Spektrumda 0 Hz'deki bileşen neyi gösterir?

> **Çözüm:** DC bileşeni ($A_0$), yani işaretin sabit kısmını.

**Soru 7 (derste sözlü, 01:28:16 ve 01:29:03).** $j$ ve $-j$ karmaşık sayılarının açısı nedir?

> **Çözüm:** $j$: $90^\circ$. $-j$: $270^\circ$ ya da $-90^\circ$.

**Soru 8 (ekrandan, 01:45:00; derste sözlü, 01:42:28).** Spektrumu 0 Hz'de 10, $\pm100$ Hz'de $7e^{\mp j\pi/3}$, $\pm250$ Hz'de $4e^{\pm j\pi/2}$ olan işaretin zaman ifadesini yazınız.

> **Çözüm:** $x(t)=10+14\cos(2\pi\cdot100t-\pi/3)+8\cos(2\pi\cdot250t+\pi/2)$. Frekanslar Hz cinsinden olduğu için $2\pi$ çarpanı unutulmamalıdır.

**Soru 9 (derste sözlü, 02:06:38).** Periyodu 10 ms olan işaretin temel frekansı nedir? 200, 400, 500, 1600 ve 1700 Hz bileşenleri kaçıncı harmoniktir?

> **Çözüm:** $f_0=1/0.01=100$ Hz. Bileşenler sırasıyla 2., 4., 5., 16. ve 17. harmoniktir.

**Soru 10 (derste sözlü, 02:25:08).** Birden fazla kaynak bulunan doğrusal bir devre nasıl analiz edilir?

> **Çözüm:** Süperpozisyonla: her kaynak ayrı uygulanır, çıkışlar toplanır.

**Soru 11 (derste sözlü, 02:55:10).** Kosinüsün bir periyot boyunca zaman ortalaması nedir? Sabit 5'in ve $5+\cos t$'nin ortalaması nedir?

> **Çözüm:** $\cos t$: 0. Sabit 5: 5. $5+\cos t$: 5.

**Soru 12 (derste sözlü, 03:03:45).** $e^{-j2\pi}$ ve $e^{-j\pi}$ kaçtır?

> **Çözüm:** $e^{-j2\pi}=1$ (tam tur), $e^{-j\pi}=-1$.

**Soru 13 (ekrandan, 03:05:00; derste ödev olarak bırakıldı, 03:12:50).** Periyodu 2 olan, $[0,1)$'de 1 ve $[1,2)$'de 0 değerini alan kare dalganın Fourier katsayılarını bulunuz. Bulduğunuz sonucu diğer formlara dönüştürünüz.

> **Çözüm:** Üstel form derste bulundu: $c_0=1/2$, çift $k\neq0$ için $c_k=0$, tek $k$ için $c_k=-j/(k\pi)$.

> **Çözüm (derste verilmedi):** $a_0=c_0=1/2$. Tek $k$ için $a_k=2\,\mathrm{Re}\{c_k\}=0$ ve $b_k=-2\,\mathrm{Im}\{c_k\}=-2\cdot(-1/(k\pi))=2/(k\pi)$; çift $k$ için $a_k=b_k=0$. Sinüs-kosinüs formu:
> $$x(t)=\frac12+\sum_{k\ \text{tek}}\frac{2}{k\pi}\sin(k\pi t)=\frac12+\frac{2}{\pi}\sin(\pi t)+\frac{2}{3\pi}\sin(3\pi t)+\dots$$
> Genlik-faz formu: $A_0=1/2$, tek $k$ için $A_k=2|c_k|=2/(k\pi)$ ve $\theta_k=\angle c_k=-\pi/2$; yani $x(t)=\frac12+\sum_{k\ \text{tek}}\frac{2}{k\pi}\cos(k\pi t-\pi/2)$. Kısmi toplamın işareti $[0,1)$'de 1'e, $[1,2)$'de 0'a yaklaştığı python ile doğrulandı.

## Dersin Toparlaması

Dersin ilk bölümünde vize soruları üzerinden işaret dönüşümleri, sistem özellikleri, örnekleme ve konvolüsyon tekrar edildi. Öteleme ve ölçekleme sırası, konvolüsyonun yalnız LTI sistemlerde geçerli olduğu ve konvolüsyon sonucunun $t$'ye bağlı parçalı fonksiyon olarak yazılması gerektiği öne çıktı.

İkinci bölümde frekans uzayına geçildi. Bir işaretin farklı genlik, frekans ve fazlardaki sinüzoidlerin toplamı olarak yazılabileceği, bunun spektrumla gösterileceği anlatıldı. Harmonik frekanslar ve temel frekans tanıtıldı. Euler formülleri ile kosinüs ve sinüsün spektrumu çıkarıldı. Negatif frekansların Euler açılımından geldiği gösterildi. Spektrum ile zaman ifadesi arasında iki yönde geçiş yapıldı. Fourier serisinin üç formu ve aralarındaki dönüşümler öğrenildi. Son olarak katsayıların integralle hesabı kare dalga örneğiyle gösterildi. Hoca sonraki derslerde daha çok örnek çözüleceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
