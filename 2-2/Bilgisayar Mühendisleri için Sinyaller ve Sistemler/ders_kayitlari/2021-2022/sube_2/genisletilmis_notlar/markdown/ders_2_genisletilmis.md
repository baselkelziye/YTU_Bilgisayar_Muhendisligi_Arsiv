# Ders 2 Genişletilmiş Notu: Fourier Serileri: Sinüzoidlerle Sentez, Spektrum, Üç Form ve Vize Çözümleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Nereden Nereye: Konvolüsyondan Fourier Serilerine
- 2. İşareti Sinüzoidlerle Yazmak
- 3. Harmonikler, Temel Frekans ve Fourier Serisi İntegrali
- 4. Spektrum, Temel Frekansın Bulunması ve Sentez
- 5. Euler Formülleri, Negatif Frekans ve Grafiksel Spektrum
- 6. Spektrum Bileşenlerini Toplamak
- 7. Sentetik Sesli Harf
- 8. Sinüzoidlerle Ne Kurulabilir?
- 9. Fourier Serisinin Üç Formu
- 10. Katsayıları Analitik Olarak Bulmak
- 11. Simetri Kısayolları
- 12. Fourier Serisi Spektrumu ve Parseval Teoremi
- 13. Örnek: Parçalı Üstel İşaret
- 14. Vize Sorularının Çözümü
- Örnek Sorular

## 1. Nereden Nereye: Konvolüsyondan Fourier Serilerine

Kayıt bir Zoom oturumudur; hoca ekranında İngilizce slaytlar gösterdi ve bazı yerlerde Paint ya da Whiteboard üzerinde fareyle çizdi. Ders, işaretin ne olduğu, sistemin ne olduğu, işaretlerin ve sistemlerin temel özellikleri ve konvolüsyon işleminin konuşulduğu önceki haftaların üzerine kuruldu. Hoca konvolüsyonu tanımlarken sistemin doğrusal ve zamanla değişmeyen (DZD) olması gerektiğini hatırlattı. Bu derste konvolüsyonun özel bir hâli gibi düşünülebilecek ve bizi zaman düzleminden frekans düzlemine götürecek **Fourier serilerine** geçildi; Fourier dönüşümünün sonraki haftada geleceği söylendi.

Doğrusallık ve zamanla değişmezlik gibi sınıflandırmalar bazı sistemleri daha kolay incelemeyi sağlıyordu. Fourier serileri de benzer şekilde işaretleri daha kolay incelenebilecek parçalara ayırır.

## 2. İşareti Sinüzoidlerle Yazmak

### 2.1 Amaç

Hocanın sorusu şuydu: Herhangi bir işareti, frekansı ve fazı bilinen $N$ tane ($N$ sonsuza kadar gidebilir) kosinüs işareti cinsinden yazabilir miyim? Slayttaki sentez formülü (ekrandan, 00:20:00):

$$x(t)=\sum_{k=1}^{N}A_k\cos(2\pi f_kt+\varphi_k)$$

Bu, karmaşık gerçek dünya işaretini bilindik işaretlerle ifade etmeyi sağlar. Böylece işaretin ayırt edici özellikleri bulunabilir ya da bazı işlemler daha kolay yapılabilir. Hoca ayırt edici özelliğe örnek olarak bir sesin erkek, kadın, çocuk ya da yaşlı sesi olup olmadığını, ya da bir sesin hastalık belirtisi taşıyıp taşımadığını anlamaya yönelik uygulamaları verdi. Slaytta ikinci hedef olarak, farklı frekansları grafik olarak gösteren **spektrum** gösterimi yazıyordu.

### 2.2 Neden kosinüs?

Kosinüs periyodik ve doğal bir işarettir. Hoca bunu şöyle test etmeyi önerdi: Mikrofonu hoparlöre çok yaklaştırıp ses kaydı yapın. Duyulan rahatsız edici, çok tiz sesin dalga biçimi çizdirilirse frekansı çok yüksek bir sinüs ya da kosinüs dalgası görülür.

Sinüzoidin frekans düzlemindeki gösterimi çok basittir. Dirac delta işareti $t=0$ anında bir değer veriyordu. Aynı şekilde bir sinüzoidal işaret, frekans düzleminde kendi frekansında bir dürtü verir; hoca Paint'te bunu biri negatif, biri pozitif frekansta olmak üzere iki dürtü olarak çizdi.

Bu basit gösterim filtrelemede çok işe yarar. Bir bileşen gürültüyse onun genlik değeri sıfırlanınca o bileşen silinir ve zaman düzlemindeki karşılığı da yok olur. Hocanın örneği: Konuşma kaydında arkada bir matkap sesi varsa ve matkabın çalışma frekansı biliniyorsa, frekans düzlemine geçip o frekanstaki değeri bastırarak matkap sesi kayıttan temizlenebilir.

## 3. Harmonikler, Temel Frekans ve Fourier Serisi İntegrali

### 3.1 Harmonik frekanslar

Bileşenlere **harmonikler** denir. İşaret bir temel frekanstan başlar ve o temel frekansın tam katlarındaki (bir katı, iki katı, üç katı...) bileşenlerden oluşur. Frekansı sıfır olan bileşene **DC bileşen** ($A_0$) denir. Slayttaki ifade (ekrandan, 00:25:00):

$$x(t)=A_0+\sum_{k=1}^{N}A_k\cos(2\pi kf_0t+\varphi_k),\qquad f_k=kf_0$$

Fourier'nin söylediği şudur: Hangi işaret olursa olsun, sonsuz sayıda sinüs ve kosinüsün toplamı olarak yazılırsa teorik olarak orijinal işaret elde edilir. Uygulamada orijinale çok yakın işaretler elde edilir.

### 3.2 Frekansı zamanla değişen işaretler

Aynı slaytta frekansın zamanla değişebileceği de gösterildi. Örnek **cıvıltı (chirp)** işaretidir: $x(t)=\cos(\alpha t^2)$ (ekrandan, 00:25:00). Bunlar için spektrogram kullanılır (slaytta `specgram.m` ve `plotspec.m` adlı MATLAB dosyaları anılıyor). Normalde $x(t)$ zamana göredir; frekans düzlemine geçince zaman bilgisi kaybolur, frekans bilgisi elde edilir. Hem zamanı hem frekansı kaybetmemek için spektrogram kullanılır.

### 3.3 Fourier serisi ile Fourier dönüşümü farkı

> **Hocanın vurgusu:** Fourier serileri başka, Fourier dönüşümü başkadır.

İşaret periyodikse bir periyodunu incelemek işaretin tamamını incelemek gibidir; $-\infty$'dan $+\infty$'a analiz etmeye gerek kalmaz. Bu durumda Fourier serileri kullanılır. Fourier dönüşümünde işaret periyodik olmadığı için bütün zaman ekseni üzerinden incelenir.

### 3.4 Fourier serisi integrali

Slayttaki katsayı formülü (ekrandan, 00:30:00):

$$a_k=\frac{1}{T_0}\int_0^{T_0}x(t)\,e^{-j(2\pi k/T_0)t}\,dt$$

Hoca bunu şöyle yorumladı: $x(t)$, $e^{-j(2\pi k/T_0)t}$ işaretiyle bir tür konvolüsyona sokuluyor, ama hiç ters çevirme ($-t$ dönüşümü) yapılmıyor. Neden gerek olmadığını açıklamak için önce üstel terimi açtı. Bir öğrenci $e^{j\omega}$'nın "gerçel kısmı kosinüs, sanal kısmı sinüs" olduğunu söyledi. Buna göre:

$$e^{-j(2\pi k/T_0)t}=\cos\!\left(\frac{2\pi k}{T_0}t\right)-j\sin\!\left(\frac{2\pi k}{T_0}t\right)$$

Konvolüsyonda değişken dönüşümü ve ters çevirme yapılıyordu. Kosinüs düşey eksene göre simetrik olduğundan ters çevrilince değişmez; sinüste de yalnız işaret (faz) değişir. Birim basamak gibi bir işaret ters çevrilince ise bambaşka bir işaret olur. Bu yüzden burada ters çevirmeye gerek kalmıyor; sinüzoid $-\infty$'dan $+\infty$'a $x(t)$'nin üzerinden çarpıla çarpıla geçirilir.

Hoca bu integralin ayrık hâlde kodlanmasının iki iç içe toplam gerektirdiğini, yani $n^2$ mertebesinde bir karmaşıklık olduğunu da söyledi.

İki kare dalganın konvolüsyonunda tepe noktası işaretlerin tam örtüştüğü yerde oluşuyordu. Burada da $x(t)$'nin sinüzoide en çok benzediği frekanslarda tepe değerler görülür. $k/T_0=kf_0$ olduğundan, işaretin içinde hangi frekanslarda sinüzoidal bileşen varsa o $k$'larda büyük katsayılar, olmayan frekanslarda sıfıra yakın değerler çıkar. Katsayılar buradan gelir ve bu işleme **Fourier analizi** denir.

> **Ek bilgi (derste anlatılmadı):** Bu integral matematiksel olarak konvolüsyondan çok, $x(t)$ ile $e^{jk\omega_0t}$ arasındaki bir iç çarpım (korelasyon) olarak tanımlanır. Farklı $k$ değerlerindeki karmaşık üsteller bir periyot üzerinde birbirine diktir; integral bu yüzden yalnız ilgili harmoniğin katsayısını ayıklar.

Şart, işaretin periyodik olmasıdır: Her $t$ için $x(t+T_0)=x(t)$ ise işaret periyodiktir ve periyodu $T_0$, yani $1/f_0$'dır. $a_k$ katsayıları bulunursa işaretin frekans bileşenleri bulunmuş olur; buradan spektrum çizilebilir ya da sentez yapılabilir. Hoca sentezin örneği olarak metrolarda ve araçlarda "şu durağa geldik" gibi üretilen sesleri verdi. Bu katsayılar karmaşık sayılardır ve her harmoniğin karşısında bir katsayı vardır.

## 4. Spektrum, Temel Frekansın Bulunması ve Sentez

Fourier serisi uygulanınca frekansa bağlı bir düzleme geçilir. Slayttaki örnek işarette sıfır frekansta (DC) değeri 10 olan bir bileşen, 100 Hz'de ve 250 Hz'de birer bileşen vardır; her biri pozitif ve negatif frekansta görülür. Bunlar $a_k$ katsayılarıdır.

### 4.1 Temel frekansın bulunması

> **Hocanın vurgusu:** Temel frekans $f_0$'ın grafikten nasıl hesaplandığını çok iyi bilmek lazım.

Kaç tane frekans bileşeni varsa temel frekans onların en büyük ortak böleniyle (OBEB, gcd) bulunur (hocanın Paint çizimi, ekrandan, 00:40:00):

$$f_0=\gcd(f_1,f_2,\dots,f_N)$$

Örnekte $\gcd(100,250)=50$ Hz'dir. Bu, işarette 50 Hz'lik bileşenin de "var" olduğu, ama genliği sıfır olduğu için yokmuş gibi göründüğü anlamına gelir. 100 Hz'nin genliği vardır; 150 Hz'de genlik yoktur; 250 Hz'de vardır.

### 4.2 Sinüzoidlerle sentez

Birden fazla sinüzoidal bileşen bir araya getirilerek birçok işaret sentezlenebilir. En basit örnek telefon tuş sesleridir: iki farklı frekansta ve genlikte sinüzoidin toplamı. Müzik notaları da böyledir; örneğin A440 notası belli bir frekansa sahiptir. Nota gösterimi de bir tür frekans diyagramıdır: yatay eksen zaman, düşey eksen (notanın yeri) frekanstır. Bir müzisyen bunu okuyup hangi sesi çıkaracağını bilir.

Slaytın başlığı "karmaşık işaretleri sentezlemek"ti (ekrandan, 00:35:00); örnek olarak müzik notaları (slaytta pianonun birçok nota için 3 tel kullandığı yazıyor) ve insan sesinin sentezi verildi. Hoca slayttaki ses örneklerini çaldı.

**Soru:** Bütün işaretler bu şekilde üretilebilir mi? **Cevap:** Teorik olarak evet, ama gerçekte kusursuz bir şey üretmek pek mümkün değil.

Hoca bir ses örneğinin dalga biçiminde, belli bir noktadan sonra işaretin kendini tekrar ettiğini fareyle gösterdi.

## 5. Euler Formülleri, Negatif Frekans ve Grafiksel Spektrum

### 5.1 Euler formülünden kosinüs ve sinüs

$$e^{j\omega t}=\cos\omega t+j\sin\omega t$$

$\cos(-\omega t)=\cos\omega t$ ve $\sin(-\omega t)=-\sin\omega t$ olduğundan (kosinüs çift, sinüs tek işarettir):

$$e^{-j\omega t}=\cos\omega t-j\sin\omega t$$

Bu iki eşitlik taraf tarafa toplanırsa:

$$\cos\omega t=\frac{1}{2}\left(e^{j\omega t}+e^{-j\omega t}\right)$$

Taraf tarafa çıkarılırsa:

$$\sin\omega t=\frac{1}{2j}\left(e^{j\omega t}-e^{-j\omega t}\right)$$

Kosinüsün bu yazılışı frekans düzlemine geçişi kolaylaştırır: Fourier dönüşümüne bile gerek kalmadan, $\omega$ frekansında ve $-\omega$ frekansında genliği $1/2$ olan iki bileşen elde edilir. Hoca bunun ispatının Fourier dönüşümü konusunda yapılacağını söyledi.

> **Hocanın vurgusu:** Dört formülü ezberlemek belki zor, ama özellikle $e^{j\omega t}=\cos\omega t+j\sin\omega t$ formülünü bilmek lazım. Sınavda bazı formüller verilir, ama bu verilmez; bu dersi alan herkesin bunu adı gibi bilmesi gerekir. Diğerleri buradan türetilir.

Örnek: $A\cos 7t=\frac{A}{2}e^{j7t}+\frac{A}{2}e^{-j7t}$. Biri pozitif, diğeri negatif frekanstır ve genlik yarıya bölünür. Bu dönüşümler her iki yönde de yapılabilmelidir.

### 5.2 Negatif frekans gerçek mi?

Slayttaki soru buydu ve cevap olarak Doppler radarı verildi; polis radarı hızı Doppler kayması ilkesiyle ölçer (ekrandan, 00:40:00). Hareket eden bir araca radar noktasından bir işaret gönderilir; işaret araca çarpıp geri döner. Dönen işaretin frekansı artarak geliyorsa araç yaklaşıyor, azalarak geliyorsa uzaklaşıyor demektir. Frekans kayması pozitifse (örneğin $+400$) işaret kaynağı radara doğru, negatifse ters yönde hareket ediyordur. Hoca tıbbi görüntülemede (ultrason gibi) de gönderilen işaretlerin yansımasından görüntü elde edildiğini söyledi. Günlük hayattan örnek olarak yaklaşan ve uzaklaşan bir trenin düdük sesinin farkını verdi.

### 5.3 Sinüs örneği ve grafiksel spektrum

Slayttaki örnek (ekrandan, 00:45:00):

$$A\sin(7t)=\tfrac{1}{2}Ae^{-j0.5\pi}e^{j7t}+\tfrac{1}{2}Ae^{j0.5\pi}e^{-j7t}$$

Bunun türetilmesi: $A\sin 7t=\frac{A}{2j}e^{j7t}-\frac{A}{2j}e^{-j7t}$. $\frac{1}{j}$ ifadesinde pay ve payda $j$ ile çarpılırsa $\frac{j}{j\cdot j}=\frac{j}{-1}=-j$ bulunur; benzer şekilde $-\frac{1}{j}=j$'dir. Öte yandan $e^{j0.5\pi}=\cos 90^\circ+j\sin 90^\circ=j$ ve $e^{-j0.5\pi}=-j$'dir. Bunlar yerine konunca yukarıdaki ifade çıkar (python ile doğrulandı).

**Soru:** $-\frac{1}{j}$'nin $j$ olduğu kısım tekrar edilebilir mi? **Cevap:** Pay ve payda $j$ ile çarpılırsa değer değişmez. Payda $-j$, paydada $j\cdot j=-1$ kalır. Paydadaki $-1$, paydaki eksiyi götürür ve sonuç $j$ olur.

Spektrumda $\omega=7$'de $\left(\tfrac{1}{2}A\right)e^{-j0.5\pi}$, $\omega=-7$'de $\left(\tfrac{1}{2}A\right)e^{j0.5\pi}$ büyüklüğünde birer çizgi vardır. Slayttaki kutuda "genlik, faz ve frekans gösterilir" yazıyor. Pozitif frekansın fazı negatif, negatif frekansın fazı pozitif çıktı. Hoca bu çizgileri $\omega$ düzleminde $\delta(\omega-7)$ biçiminde, genliği $\tfrac{1}{2}Ae^{-j0.5\pi}$ olan dürtüler olarak yorumladı. Frekans $f$ ya da $\omega$ cinsinden verilebilir, $\omega=2\pi f$ ile birbirine dönüşür.

## 6. Spektrum Bileşenlerini Toplamak

Slayttaki örnek (ekrandan, 00:50:00):

| Frekans | Genlik | Faz |
|---|---|---|
| $-250$ Hz | 4 | $-\pi/2$ |
| $-100$ Hz | 7 | $+\pi/3$ |
| $0$ Hz | 10 | $0$ |
| $100$ Hz | 7 | $-\pi/3$ |
| $250$ Hz | 4 | $+\pi/2$ |

Faz, $t=0$ anında işaretin ne kadar ötelendiğini gösterir. DC bileşenin frekansı sıfır olduğu için doğrudan 10 olarak yazılır. $-100$ Hz ile $+100$ Hz bileşenleri birbirinin eşleniğidir; fazları $+\pi/3$ ve $-\pi/3$'tür. Slayttaki ifade:

$$x(t)=10+7e^{-j\pi/3}e^{j2\pi(100)t}+7e^{j\pi/3}e^{-j2\pi(100)t}+4e^{j\pi/2}e^{j2\pi(250)t}+4e^{-j\pi/2}e^{-j2\pi(250)t}$$

Burada $2\pi$, frekansın Hz cinsinden yazılmasından gelir ($\omega=2\pi f$). Eşlenik çiftlere Euler formülü tersinden uygulanır:

$$x(t)=10+14\cos(2\pi\cdot100t-\pi/3)+8\cos(2\pi\cdot250t+\pi/2)$$

Bu sonuç python ile doğrulandı. Hoca, kosinüse $90^\circ$ faz farkı uygulanınca sinüs elde edildiğini (toplam-fark formüllerinden) hatırlattı; $8\cos(2\pi\cdot250t+\pi/2)$ terimi aslında sinüslü bir terimdir. Temel frekans 50 Hz'dir.

Hoca kısa gösterimi de verdi: $X_k=A_ke^{j\varphi_k}$ karmaşık genliği tanımlanırsa

$$x(t)=A_0+\mathrm{Re}\left\{\sum_k X_ke^{j2\pi f_kt}\right\}$$

olur, çünkü gerçel kısım her zaman kosinüslü terimi verir. Burada karmaşık sayılardan $\mathrm{Re}\{z\}=\frac{1}{2}(z+z^*)$ kuralı kullanılır.

## 7. Sentetik Sesli Harf

Slayttaki örnek: "ah" sesine yaklaşan, 5 frekans bileşeninin toplamı olan harmonik bir işaretin karmaşık genlikleri (ekrandan, 00:55:00):

| $f_k$ (Hz) | $X_k$ | Büyüklük | Faz (rad) |
|---|---|---|---|
| 200 | $771+j12202$ | 12226 | 1.508 |
| 400 | $-8865+j28048$ | 29416 | 1.876 |
| 500 | $48001-j8995$ | 48836 | $-0.185$ |
| 1600 | $1657-j13520$ | 13621 | $-1.449$ |
| 1700 | $4723+j0$ | 4723 | 0 |

Büyüklük, gerçel ve sanal kısımların karelerinin toplamının kareköküdür; faz radyan cinsindendir. Python ile hesaplandığında değerler tabloyla en fazla son basamakta yuvarlama farkıyla uyuşuyor.

**Soru (hocanın sorusu):** Temel frekans kaçtır? **Cevap:** Frekansların OBEB'i alınır: $\gcd(200,400,500,1600,1700)=100$ Hz. Bütün harmonikler tabloda yoktur; örneğin 300, 600, 700 Hz yoktur (genlikleri sıfırdır).

Spektrum çizilince frekansa göre genliğin değiştiği bir frekans spektrumu elde edilir. Bu işarette DC bileşen yoktur. Negatif frekanslardaki çizgiler pozitif frekanstakilerin karmaşık eşlenikleridir ve katsayılar $0.5$ ile çarpılarak yazılır. Ayrıca frekansa göre fazın değişimi de çizilir. Beş kosinüslü işaret toplanınca bir dalga biçimi elde edilir; periyodu $1/f_0=10$ ms'dir ve işaret her 10 ms'de kendini tekrar eder. Hoca bu sesi de çaldı.

## 8. Sinüzoidlerle Ne Kurulabilir?

### 8.1 Diferansiyel denklemler ve sistemler

Fourier serileri basit işaretlerin yanında karmaşık sistemlerin modellenmesinde de kullanılır. Vizeden önce başlanan diferansiyel denklemlerin analizi, örneğin bir sistemin kararlı olup olmadığı, bu yolla incelenebilir. Bir devrenin girişine bir işaret verilip çıkışından başka bir işaret alınıyorsa, ikinci dereceden bir diferansiyel denklemle tanımlanan bu ilişkinin frekans düzlemindeki karşılığı bulunur. Böylece diferansiyel denklem çözülmeden sistemin nasıl davrandığı belirlenebilir.

Giriş ve çıkış sinüzoidlerin toplamı olarak yazılınca ($A_1\cos(\omega_1t+\phi_1)+A_2\cos(\omega_2t+\phi_2)+\dots$) doğrusallık özelliği devreye girer: Doğrusal bir sistemde her bileşenin çıkışı ayrı ayrı bulunup toplanabilir. Konvolüsyon da doğrusal sistemler üzerinde tanımlanmıştı.

> **Hocanın vurgusu:** Sınavda görülen konvolüsyon hesabı zahmetlidir. Konvolüsyon, frekans düzleminde çarpmaya dönüşür. İşaretlerin frekans düzlemindeki karşılıkları elde edilebilirse, konvolüsyon integraline girmeden doğrudan çarpma yaparak sonuç bulunabilir.

### 8.2 Genlik ve fazla oynamak

Slayttaki soru: Temel frekans $\omega_0$ verildiğinde $A_k\cos(k\omega_0t+\theta_k)$ biçimindeki yapı taşlarından ne kurulabilir? Yalnız $\omega_0$'ın tam katı olan frekanslar kullanılır; örneğin $\omega_0=30$ rad/s ise $0, 30, 60, 90,\dots$ (ekrandan, 01:00:00). Slayttaki örnekte $\omega_0=2\pi$ rad/s ve $k=1,2,3$ için:

$$x(t)=A_1\cos(2\pi t+\phi_1)+A_2\cos(2\times2\pi t+\phi_2)+A_3\cos(3\times2\pi t+\phi_3)$$

Hoca sonraki grafiklerde fazlar ($0$, $\pi/4$, $\pi/2$) sabit tutulup yalnız genlikler değiştirildiğinde işaretin birbirine benzediğini, ama bazı bölgelerde davranışın değiştiğini gösterdi. Genlikler sabit tutulup fazlar değiştirildiğinde ise işaretin bir kısmı aynalanmış gibi görünüyordu. Yani içerideki sinüzoidal bileşenlerin genlik ve fazıyla oynayarak istenen işaret sentezlenebilir.

<!-- BELİRSİZ: Genlik ve faz değişimini gösteren slayttaki grafiklerin sayısal değerleri ve slayttaki ikinci örnekteki frekanslar (altyazıda 0.1, 2 ve 3 Hz geçiyor) karelerde görülmedi. -->

Amaç, $a_k$ katsayılarını bulmaktır. Bunun için önce işaretin periyodik olduğu bilinmeli ve periyot $T=2\pi/\omega_0$ ile bulunmalıdır. Periyodik işaret ve bileşenleri verildiyse sentez kolaydır, doğrudan toplanır. İşaret verilip analiz isteniyorsa integral hesabı gerekir.

## 9. Fourier Serisinin Üç Formu

Hoca, formlar arası türetmenin sınavda sorulmayacağını, ama bir ifade görüldüğünde hangi formda olduğunun bilinmesi gerektiğini söyledi. Hangi eşitlik hesabı kolaylaştırıyorsa o kullanılmalıdır; formlar trigonometrik özdeşliklerle birbirine dönüşür.

### 9.1 Genlik-faz formundan karmaşık üstel forma

Slayttaki türetme (ekrandan, 01:05:00): $x(t)=A_0+A_1\cos(1\omega_0t+\phi_1)+A_2\cos(2\omega_0t+\phi_2)+\dots$ ifadesinde Euler formülü $\cos\theta=\frac{1}{2}[e^{j\theta}+e^{-j\theta}]$ uygulanır:

$$x(t)=\underbrace{A_0}_{c_0}+\underbrace{\tfrac{A_1}{2}e^{j\phi_1}}_{c_1}e^{j1\omega_0t}+\underbrace{\tfrac{A_1}{2}e^{-j\phi_1}}_{c_{-1}}e^{j(-1)\omega_0t}+\underbrace{\tfrac{A_2}{2}e^{j\phi_2}}_{c_2}e^{j2\omega_0t}+\underbrace{\tfrac{A_2}{2}e^{-j\phi_2}}_{c_{-2}}e^{j(-2)\omega_0t}+\dots$$

$c_1$ birinci, $c_{-1}$ eksi birinci karmaşık üstelin katsayısıdır. Hepsi toplam sembolüyle yazılınca:

$$x(t)=\sum_{k=-\infty}^{\infty}c_ke^{jk\omega_0t}$$

$c_k$ sabit bir karmaşık sayıdır ve faz ile genlik bilgisini birlikte saklar. İşaret karmaşık üstel formda analiz edilecekse $c_k$ katsayıları bulunmalıdır.

### 9.2 Genlik-faz formundan sinüs-kosinüs formuna

Bu kez $\cos(\alpha+\beta)=\cos\alpha\cos\beta-\sin\alpha\sin\beta$ özdeşliği uygulanır (ekrandan, 01:20:00):

$$x(t)=\underbrace{A_0}_{a_0}+\underbrace{A_1\cos\phi_1}_{a_1}\cos(1\omega_0t)\underbrace{-A_1\sin\phi_1}_{b_1}\sin(1\omega_0t)+\underbrace{A_2\cos\phi_2}_{a_2}\cos(2\omega_0t)\underbrace{-A_2\sin\phi_2}_{b_2}\sin(2\omega_0t)+\dots$$

$A_1\cos\phi_1$ zamana göre değişmez, çünkü $\phi_1$ sabittir; sabitin kosinüsü de sabittir ve önündeki $A_1$ de sabittir. Kosinüslü bileşenlerin katsayılarına $a_k$, sinüslü bileşenlerin katsayılarına $b_k$ denince:

$$x(t)=a_0+\sum_{k=1}^{\infty}\left[a_k\cos(k\omega_0t)+b_k\sin(k\omega_0t)\right]$$

Bir işarette bütün $b_k$'lar sıfırsa işaretin sinüs bileşeni yoktur. Hoca, $x(t)=x(-t)$ olan, yani düşey eksene göre simetrik ve periyodik devam eden bir kare dalga için $b_k$'ların kesinlikle sıfır olacağını ve işaretin yalnız kosinüslerden oluşacağını söyledi.

### 9.3 Üç form ve aralarındaki ilişkiler

Slayttaki özet (ekrandan, 01:25:00):

- Genlik-faz formu (gerçek dünya fikirleri üzerine düşünmek için en iyisi): $x(t)=A_0+\sum_{k=1}^{\infty}A_k\cos(k\omega_0t+\theta_k)$
- Üstel form (matematik yapmak için en iyisi; $c_k$'lar fazör gibidir): $x(t)=\sum_{k=-\infty}^{\infty}c_ke^{jk\omega_0t}$
- Sinüs-kosinüs formu (bazı özel durumlar için en iyisi): $x(t)=a_0+\sum_{k=1}^{\infty}[a_k\cos(k\omega_0t)+b_k\sin(k\omega_0t)]$

Dönüşüm eşitlikleri ($k=1,2,3,\dots$):

| Geçiş | Eşitlikler |
|---|---|
| Sinüs-kosinüs → genlik-faz | $A_0=a_0$, $A_k=\sqrt{a_k^2+b_k^2}$, $\theta_k=\tan^{-1}(-b_k/a_k)$ |
| Genlik-faz → sinüs-kosinüs | $a_0=A_0$, $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$ |
| Genlik-faz → üstel | $c_0=A_0$, $c_k=\frac{1}{2}A_ke^{j\theta_k}$, $c_{-k}=\frac{1}{2}A_ke^{-j\theta_k}$ |
| Üstel → genlik-faz | $A_0=c_0$, $A_k=2\lvert c_k\rvert$, $\theta_k=\angle c_k$ |
| Sinüs-kosinüs → üstel | $c_0=a_0$, $c_k=\frac{1}{2}(a_k-jb_k)$, $c_{-k}=\frac{1}{2}(a_k+jb_k)$ |
| Üstel → sinüs-kosinüs | $a_0=c_0$, $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$ |

Hoca en çok yapılacak geçişin üstel form ile sinüs-kosinüs formu arasında olduğunu söyledi: $c_0$ doğrudan $a_0$'dır, $a_k$'lar $c_k$'nın gerçel kısmının iki katı, $b_k$'lar sanal kısmının eksi iki katıdır.

### 9.4 Örnek: Genlik-faz formundaki bir işaret

Slayttaki örnek (ekrandan, 01:30:00):

$$x(t)=\cos(t)+0.5\cos(4t+\pi/3)+0.25\cos(8t+\pi/2)$$

İlk terimin genliği 1, fazı 0'dır. Frekansı $2\pi f=1$'den $f=\frac{1}{2\pi}$ Hz'dir. Temel frekans $\omega_0=1$ alınırsa ikinci terim 4. harmonik, üçüncü terim 8. harmoniktir; aradaki $A_2, A_3, A_5, A_6, A_7$ sıfırdır. Doğrudan okunur:

| | $k=1$ | $k=4$ | $k=8$ |
|---|---|---|---|
| $A_k$ | 1 | 0.5 | 0.25 |
| $\theta_k$ | 0 | $\pi/3$ | $\pi/2$ |

Faz, $t=0$ anındaki açıdır; örneğin $\cos(8t+\pi/2)$'nin fazı $\pi/2$'dir.

**Üstel form.** $c_k=\frac{1}{2}A_ke^{j\theta_k}$ ile: $c_1=c_{-1}=0.5$ (faz sıfır olduğu için $e^0=1$), $c_{\pm4}=0.25e^{\pm j\pi/3}$, $c_{\pm8}=0.125e^{\pm j\pi/2}$; diğer bütün $c_k$'lar sıfırdır. Buna göre:

$$x(t)=\left[0.5e^{jt}+0.5e^{-jt}\right]+\left[0.25e^{j\pi/3}e^{j4t}+0.25e^{-j\pi/3}e^{-j4t}\right]+\left[0.125e^{j\pi/2}e^{j8t}+0.125e^{-j\pi/2}e^{-j8t}\right]$$

**Sinüs-kosinüs formu.** $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$ ile: $a_1=1$, $b_1=0$; $a_4=0.5\cos(\pi/3)=0.25$; $a_8=0.25\cos(\pi/2)=0$. Hoca $b_8$ için "genlik 0.25 çarpı $\sin 90^\circ=1$, sonuç 0.25" dedi.

> **Ders sonrası not:** Slaytta $b_4=0.43$, $b_8=0.25$ ve son ifadede $+0.25\sin(8t)$ yazıyor; hoca da $b_8=0.25$ buldu. $b_k=-A_k\sin\theta_k$ formülündeki eksi işareti unutulmuş. Doğrusu $b_4=-0.5\sin(\pi/3)\approx-0.433$ ve $b_8=-0.25\sin(\pi/2)=-0.25$'tir; yani $x(t)=\cos t+0.25\cos 4t-0.433\sin 4t-0.25\sin 8t$. Slayttaki son ifadede $-0.43\sin(4t)$ doğru, $+0.25\sin(8t)$ yanlıştır ($0.25\cos(8t+\pi/2)=-0.25\sin 8t$). Python ile doğrulandı: düzeltilmiş ifade orijinal işaretle birebir örtüşüyor, slayttaki ifade 0.5'e varan fark veriyor.

> **Hocanın vurgusu:** Bu tarz sorular sınavda basit, kısa hesaplamalar ya da doğru/yanlış biçiminde gelir.

## 10. Katsayıları Analitik Olarak Bulmak

### 10.1 Genel formüller

İşaret her zaman böyle temiz bir formül olarak verilmez; genelde bir dalga biçimi (örneğin bir basamak ya da başka bir işaret) olarak verilir. Hedef onu bu üç formdan birinde yazmaktır. Bunu tahmin etmek zordur; katsayılar Fourier integraliyle bulunur. Hoca yine dersin başındaki yoruma döndü: işaret sonsuz sayıda sinüzoidle çarpılıp toplanır, hangi noktalarda tepe çıkarsa oradaki $c_k$'lar sıfırdan farklıdır.

$$c_k=\frac{1}{T}\int_{t_0}^{t_0+T}x(t)e^{-jk\omega_0t}dt,\qquad \omega_0=\frac{2\pi}{T}$$

Bir periyot boyunca analiz yeterlidir, çünkü işaret kendini tekrar eder; $t_0$ herhangi bir başlangıç anıdır. $c_0$ ayrı hesaplanır: $k=0$ verilince $e^0=1$ olur ve integral, bir periyot boyunca işaretin alanını hesaplamaya dönüşür.

Sinüs-kosinüs formunda da benzer integraller vardır. $a_0$ yine $c_0$ ile aynıdır. Üstel form tek seferde hem kosinüsleri hem sinüsleri arar; trigonometrik formda $a_k$ integrali işaretin içindeki kosinüs bileşenlerini, $b_k$ integrali sinüs bileşenlerini arar.

<!-- BELİRSİZ: a_k ve b_k için slayttaki integral formüllerinin katsayı çarpanları karelerde görülmedi; bu yüzden formül yazılmadı. -->

### 10.2 Genlik-faz katsayıları nasıl bulunur?

Slayttaki soru-cevap (ekrandan, 01:35:00): Genlik-faz formu katsayılarını bulmanın kolay doğrudan bir yolu yoktur; diğer formlardan biri bulunup dönüştürülür. Slayta göre her zaman önce $c_k$'yı bulup gerekirse diğer formlara geçmek tercih edilir, çünkü yalnız bir integral (karmaşık değerli olsa da) gerekir ve üstel içeren integraller sinüzoid içerenlerden genelde daha kolaydır.

### 10.3 Örnek: Dikdörtgen darbe dizisi

Slayttaki örnek (ekrandan, 01:40:00): $x(t)$, $0\le t<1$ aralığında 1, $1\le t<2$ aralığında 0 olan ve periyodik devam eden darbe dizisidir (grafikte $-2$ ile $-1$ arasında ve $2$'den sonra da darbeler var).

- **Periyot ve temel frekans:** İşaret iki saniyede bir kendini tekrar eder: $T=2$, $\omega_0=2\pi/2=\pi$ rad/s.
- **İntegral sınırları:** Hoca, integrale herhangi bir yerden başlanabileceğini ($-1$'den $1$'e, $1.5$'tan $3.5$'e), önemli olanın bir periyot almak olduğunu, ama integrali en az parçaya bölecek biçimde kritik noktalara göre seçmenin işi kolaylaştırdığını söyledi. Slaytta $t_0=0$ seçildi.

$$c_k=\frac{1}{2}\int_0^2x(t)e^{-jk\pi t}dt=\frac{1}{2}\left[\int_0^1 1\cdot e^{-jk\pi t}dt+\int_1^2 0\cdot e^{-jk\pi t}dt\right]=\frac{1}{2}\int_0^1e^{-jk\pi t}dt$$

Burada en sık karşılaşılan integral formu kullanılır: $\int e^{\alpha x}dx=\frac{1}{\alpha}e^{\alpha x}+C$.

$$c_k=\frac{1}{2}\left[\frac{1}{-jk\pi}e^{-jk\pi t}\right]_0^1=\frac{j}{2(k\pi)}\left[e^{-jk\pi}-1\right]$$

$e^{-jk\pi}$ çift $k$ için $1$, tek $k$ için $-1$'dir (birim çember üzerinde $+1$ ya da $-1$). Bu yüzden:

$$c_k=\begin{cases}0, & k\text{ çift},\ k\neq0\\[4pt] \dfrac{-j}{k\pi}, & k\text{ tek}\end{cases}$$

Bu ifade $k=0$ için geçerli değildir (paydada sıfır çıkar), o durum ayrı yapılır:

$$c_0=\frac{1}{2}\int_0^1 1\cdot e^{-j0\pi t}dt=\frac{1}{2}\int_0^1dt=\frac{1}{2}$$

Bu DC seviyesidir (DC ofset). Alandan da bulunur: 0'dan 2'ye alan 1'dir, $1/T=1/2$ ile çarpılınca $1/2$.

**Soru (hocanın sorusu):** Bu işaret tek mi, çift mi? **Cevap:** İkisi de değil. Ama DC kısmı çıkarıldığında kosinüs bileşeni olmadığı görülür.

**Sinüs-kosinüs formuna geçiş:** $a_0=c_0=\frac{1}{2}$. $a_k=2\,\mathrm{Re}\{c_k\}$: $c_k$'nın ($k\neq0$) gerçel kısmı yoktur, bu yüzden bütün $a_k=0$'dır. $b_k=-2\,\mathrm{Im}\{c_k\}$: tek $k$ için $\mathrm{Im}\{c_k\}=-\frac{1}{k\pi}$, buradan $b_k=\frac{2}{k\pi}$; çift $k$ için 0.

$$x(t)=\frac{1}{2}+\frac{2}{\pi}\sin(\omega_0t)+\frac{2}{3\pi}\sin(3\omega_0t)+\frac{2}{5\pi}\sin(5\omega_0t)+\dots,\qquad \omega_0=\pi$$

Yani $\pi$, $3\pi$, $5\pi$ rad/s frekanslarında bileşen vardır, $2\pi$'de yoktur. Hiç kosinüslü terim görülmedi. Hoca bu terimler toplandıkça kare dalgaya yakın bir işaret elde edileceğini ve bunu sonraki hafta MATLAB'de çizdireceğini söyledi.

**Faz:** $\theta_k=\angle c_k$ ya da $\tan^{-1}(-b_k/a_k)$ ile, tek ve pozitif bütün $k$'lar için faz $-\pi/2$'dir. Bu da $\cos(\omega t-\pi/2)=\sin\omega t$ ilişkisiyle tutarlıdır: genlik-faz formundaki kosinüsler $90^\circ$ kaydırılınca sinüs olur.

> **Hocanın vurgusu:** Sınavda bu formül üzerinden $c_k$'ları, sonra $a_k$'ları bulmanız ya da tersini yapmanız istenebilir.

## 11. Simetri Kısayolları

- **Çift işaret** (düşey eksene göre simetrik): Sinüs çift olmadığı için işaretin içinde sinüs bileşeni bulunmaz, $b_k=0$ olur. $c_k=\frac{1}{2}(a_k-jb_k)=\frac{a_k}{2}$ gerçel çıkar; $c_{-k}$ de $\frac{a_k}{2}$'dir. Faz 0 ya da $\pm\pi$ olur. İntegral almak kolaylaşır.
- **Tek işaret:** Kosinüs bileşeni yoktur, $a_k=0$ olur. $c_k$ saf sanaldır, yani işaret sinüs bileşenlerinden oluşur ve faz $\pm\pi/2$ olur.

Dikdörtgen darbe örneğinde $a_k$'lar ($k\neq0$) sıfır, $c_k$'lar sanal ve faz $-\pi/2$ çıkmıştı; bu kurallar o sonuçla tutarlıdır. Hoca bu örneği tekrar etmenin konuyu çok rahat anlamayı sağlayacağını söyledi.

## 12. Fourier Serisi Spektrumu ve Parseval Teoremi

### 12.1 Spektrum

Fourier serisi açılınca dersin başındaki sentezi yapabilecek duruma gelinir: Elde frekansa bağlı genlik ve frekansa bağlı faz grafikleri olur. Genlik-faz formundaki $\omega$'lar bulunur, önlerine $A_k$'lar, fazlara $\theta_k$'lar yazılır ve spektrum çizilmiş olur. Bu tek taraflı spektrumdur.

Slayttaki üstel form spektrumu (ekrandan, 01:50:00): Üstel formla bir işareti tanımlamak, her frekanstaki büyüklüğü ve fazı belirtmek demektir. $c_k$ karmaşıktır ve $k=\dots,-2,-1,0,1,2,\dots$ için gerekir:

$$c_ke^{jk\omega_0t}=\left[|c_k|e^{j\angle c_k}\right]e^{jk\omega_0t}=|c_k|e^{j(k\omega_0t+\angle c_k)}$$

$|c_k|$ büyüklük (genlik spektrumu), $\angle c_k$ faz (faz spektrumu) olarak $-5\omega_0$'dan $5\omega_0$'a kadar çizilir. Bu form negatif frekansları gerektirdiği için spektrum **çift taraflıdır**. Tek taraflı spektrum, mutlak değerin iki katı alınarak elde edilir.

Hoca ilerideki derslerde MATLAB'deki FFT (hızlı Fourier dönüşümü) fonksiyonunun konuşulacağını söyledi. FFT karmaşık bir sonuç verir; mutlak değeri alınıp 2 ile çarpılarak ya da doğrudan güç büyüklüğü alınarak bu tür spektrumlar çizilir.

Katsayısı sıfır olan frekanslarda tepe görülmez. Hoca bir bilgi daha verdi: Bir işaretin Fourier serisi açıldığında frekans arttıkça genlik genellikle azalır. İşaretin en önemli bilgileri belli bir frekans aralığında, **zarfta** (envelope) toplanır; işaretin yüzde 90-95'i belli bir aralıkta saklanabilir, geri kalanı pek fark edilmez. Bu, frekans ile genlik için söylenebilir; faz için doğrudan söylenemez.

### 12.2 Parseval teoremi

Bir işaretin gücü, karesi alınıp bir periyot boyunca integre edilerek bulunuyordu (güç hesabı ilk haftalarda konuşulmuştu). Parseval teoremi bunun frekans düzleminde de yapılabileceğini söyler:

$$\frac{1}{T}\int_{T}|x(t)|^2dt=\sum_{k=-\infty}^{\infty}|c_k|^2$$

Hoca, gerçek işaretlerin gücünün bu yüzden sonlu olduğunu da belirtti, ama güçle çok fazla ilgilenmeyeceklerini söyledi.

> **Ders sonrası not:** Hoca "$c_k$ katsayılarının karelerini alın, sanaldan kurtarıp gerçel kısımlarını alın, toplayın" dedi. Teoremde toplanan, katsayıların mutlak değerlerinin karesi $|c_k|^2=c_kc_k^*$'dir. Dikdörtgen darbe örneğinde $\sum|c_k|^2=\frac{1}{4}+\sum_{k\text{ tek}}\frac{1}{k^2\pi^2}=\frac{1}{2}$ çıkar; bu, $\frac{1}{2}\int_0^1 1\,dt=\frac{1}{2}$ gücüne eşittir (python ile doğrulandı).

## 13. Örnek: Parçalı Üstel İşaret

Hoca son örnek olarak periyodik bir işaret ele aldı: $x(t)=e^{-t}$ ($0\le t<1$), $x(t)=0$ ($1\le t<2$), periyot 2 saniye. İstenen, katsayıları önce karmaşık formda bulmaktı.

- $T=2$, $\omega_0=\pi$ rad/s.
- $c_k=\frac{1}{2}\int_0^1 e^{-t}e^{-jk\pi t}dt$. Üslü sayıların özelliğinden üsler toplanır: $e^{-(1+jk\pi)t}$.
- İntegral: $\left[\dfrac{e^{-(1+jk\pi)t}}{-(1+jk\pi)}\right]_0^1$. $t=1$ verilince $\dfrac{-e^{-(1+jk\pi)}}{1+jk\pi}$, $t=0$ verilince $\dfrac{-1}{1+jk\pi}$ gelir. Farkı alınıp dağıtılınca:

$$c_k=\frac{1-e^{-1}e^{-jk\pi}}{2(1+jk\pi)}$$

- $e^{-jk\pi}$ çift $k$ için 1 (kosinüs 1, sinüs 0), tek $k$ için $-1$'dir; yani $(-1)^k$:

$$c_k=\frac{1-e^{-1}(-1)^k}{2(1+jk\pi)}$$

Bu ifade $k=0$ için de geçerlidir ve $c_0=\frac{1-e^{-1}}{2}\approx0.316$ verir; bu da bir periyottaki alanın yarısıdır. Hoca $c_0$'ın integralin alanı olarak ayrıca bulunabileceğini söyledi. Python ile hesaplanan değerler:

| $k$ | $c_k$ | $\lvert c_k\rvert$ | $\angle c_k$ (rad) |
|---|---|---|---|
| 0 | 0.316 | 0.316 | 0 |
| $\pm1$ | $0.063\mp j0.198$ | 0.207 | $\mp1.263$ |
| $\pm2$ | $0.008\mp j0.049$ | 0.050 | $\mp1.413$ |
| $\pm3$ | $0.008\mp j0.072$ | 0.072 | $\mp1.465$ |

Ekrandaki MATLAB çizimi (ekrandan, 01:55:00) bu değerlerle uyumludur: genlik spektrumunda merkezde yaklaşık 0.32, yanında yaklaşık 0.21 olan tepeler var; tek $k$'lardaki değerler komşu çift $k$'lardakinden büyük ve frekans arttıkça azalıyor. Faz spektrumu negatif frekanslarda yaklaşık $+1.5$ rad, pozitif frekanslarda yaklaşık $-1.5$ rad değerine yaklaşıyor.

Sinüs ve kosinüs bileşenleri de $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$ ile bulunabilir.

> **Hocanın vurgusu:** Bu tür bir soru sınavlarda karşınıza çıkabilir.

## 14. Vize Sorularının Çözümü

Dersin son bölümünde vize sınavının soruları ve cevap anahtarı ekranda gösterilerek çözüldü (ekrandan, 02:10:00-02:30:00). Puan ve değerlendirme ayrıntıları nota alınmadı. Soruların metni ve çözümleri "Örnek Sorular" bölümündedir. Hocanın vurguladığı genel hatalar:

- Bileşik zaman dönüşümünde her işlem, bir önceki adımın sonucundaki $t$ üzerine uygulanmalıdır.
- Doğrusal olmayan bir sistemde konvolüsyon kullanılamaz.
- Örnekleme sorusunda istenen en yüksek frekanstır; örnekleme frekansının iki katını yazmak yanlıştır.
- Konvolüsyonda değişken dönüşümünden sonra integrand içinde $t$ kullanılmamalı, integral sınırları örtüşme durumlarına göre doğru kurulmalıdır.
- İşaretin bağıntısı yazılırken bağımsız değişken eksendeki değişken olmalıdır: $x(t)=t/3$ yazılmalı, $x(t)=x/3$ değil.

**Soru:** Nedensellik ne demektir? **Cevap (hoca):** Sistemin çıkışının gelecekteki girişlere değil, şimdiki ya da geçmişteki girişlere bağlı olmasıdır.

**Soru:** $x[n/3]$ dönüşümünde "çöp değerler" oluşmaz mı? **Cevap:** $n/3$ dönüşümü işareti gerer ve örnek sayısını artırır; soruda istenen de buydu. Soruda işaretin bozulup bozulmayacağı sorulmuyor. "Çöp değer" programlama dillerine ait bir kavramdır; işarette çöp değer olmaz, yalnız ara değer üretiminden (interpolasyon) kaynaklanan bozulmalar olabilir.

## Örnek Sorular

### Soru 1 (ekrandan, 02:10:00)

Sağda bir sürekli zaman $x(t)$ veriliyor. Buna göre $f(t)=x(2t-1)$ ve $g(t)=5x(-t+1)$ işaretlerini çiziniz.

Karedeki $x(t)$ grafiği:

| Aralık | $x(t)$ |
|---|---|
| $t<-2$ | 0 |
| $-2\le t<-1$ | $-1$'den $0$'a doğrusal artış ($t=-2$'de $-1$'e düşer) |
| $-1\le t<0$ | 1 |
| $0\le t<1$ | 2 |
| $1\le t<2$ | $2$'den $0$'a doğrusal azalış |
| $t\ge2$ | 0 |

> **Çözüm (cevap anahtarı ve derste anlatım):** a) Sağa 1 ötele, sonra 2 ile ölçekle (sıkıştır). $u=2t-1$ ise $t=(u+1)/2$; kritik noktalar $u=-2,-1,0,1,2$ sırasıyla $t=-0.5,\ 0,\ 0.5,\ 1,\ 1.5$'e gider. Buna göre $f(t)$: $t=-0.5$'te $-1$'e düşer, $t=0$'a kadar $0$'a doğrusal artar, $0\le t<0.5$'te 1, $0.5\le t<1$'de 2, $1$'den $1.5$'e $2$'den $0$'a doğrusal iner (ekrandan, 02:15:00). Önce 2 ile ölçeklenip $x(2t)$ bulunduysa, ötelemede $t$ yerine $t-1$ değil $t-0.5$ konmalıdır; $t-1$ konursa $x(2t-2)$ bulunur.
>
> b) 1 ötele, zamanda tersle, genliği 5 ile çarp. $u=1-t$ ise $t=1-u$; $u=-2,-1,0,1,2$ noktaları $t=3,\ 2,\ 1,\ 0,\ -1$'e gider. $g(t)$: $-1$'den $0$'a $0$'dan $10$'a doğrusal artar, $0\le t<1$'de 10, $1\le t<2$'de 5, $t=2$'de 0'a düşüp $t=3$'e kadar $-5$'e doğrusal iner, $t=3$'te 0'a döner (ekrandan, 02:15:00). Önce terslenip $x(-t)$ bulunursa, sonra $t$ yerine $t-1$ konarak $x(-(t-1))=x(-t+1)$ elde edilir.

<!-- BELİRSİZ: Hoca sözlü anlatımda bir yerde "-3 ile +3 arasında" gibi sınırlar söyledi; bunlar karedeki grafikle uyuşmuyor. Yukarıdaki çözüm karedeki x(t) grafiğine ve cevap anahtarındaki çizimlere göre yazıldı. -->

### Soru 2 (ekrandan, 02:15:00)

Giriş işareti $x(t)$ ve çıkış işareti $y(t)$ olan bir sistemde giriş-çıkış ilişkisi $y(t)=3x(t)^2+5t\,x(t)$ olarak veriliyor. a) Bu sistemi doğrusallık, zamanla değişmezlik, kararlılık, nedensellik ve hafızalı olup olmama açısından inceleyiniz. b) Bu sistemde dürtü yanıtı $h(t)$ bilindiğinde çıkış işareti $y(t)$ konvolüsyon yoluyla hesaplanabilir mi?

> **Çözüm (cevap anahtarı ve derste anlatım):**
>
> - Doğrusallık: $y_1(t)=3x_1(t)^2+5t\,x_1(t)$ ve $y_2(t)=3x_2(t)^2+5t\,x_2(t)$ iken $x_3=ax_1+bx_2$ için $y_3(t)=3(ax_1+bx_2)^2+5t(ax_1+bx_2)\neq ay_1+by_2$; doğrusal değildir. Toplamsallık ya da çarpımsallıktan birinin sağlanmadığını göstermek yeterlidir.
> - Zamanla değişmezlik: $x_2(t)=x_1(t-T)$ için $y_2(t)=3x_1(t-T)^2+5t\,x_1(t-T)$; oysa $y_1(t-T)=3x_1(t-T)^2+5(t-T)x_1(t-T)$. Eşit olmadığından zamanla değişen bir sistemdir.
> - Hafıza: Çıkış yalnız o anki girişe bağlıdır; hafızasızdır.
> - Nedensellik: Gelecekteki girişe bağlı değildir; nedenseldir.
> - Kararlılık: Cevap anahtarında ve derste "sınırlı giriş sınırlı çıkış anlamında kararlıdır" denildi.
> - b) Konvolüsyon yalnız DZD sistemlerde tanımlıdır. Sistem doğrusal olmadığı için konvolüsyon hesabı kullanılamaz.

> **Ders sonrası not:** Hoca, sınırlı bir girişin karesinin ve bir sayıyla çarpımının da sınırlı kalacağını söyleyerek sistemi kararlı saydı. Ancak $5t\,x(t)$ terimindeki çarpan sabit değil, zamanla büyüyen $t$'dir. Örneğin sınırlı giriş $x(t)=1$ için $y(t)=3+5t$ olur ve $t\to\infty$ iken sınırsız büyür. Bu yüzden sistem sınırlı giriş sınırlı çıkış (BIBO) anlamında kararlı değildir.

### Soru 3 (ekrandan, 02:20:00)

Aşağıdaki sorularda boş bırakılan yerleri uygun cevaplarla, doğru/yanlış ya da seçenek sorularını olması gereken cevabı yuvarlak içine alarak yanıtlayınız.

a. 5 dakikalık bir müzik Hi-Res Audio kalitesinde (96 kHz) kaydedilecektir. Bu işlemin kayıpsız olması için müzik içerisindeki enstrümanların en fazla ____ frekansa sahip olması lazımdır. (Miktar ve birim yazılmalıdır.)

> **Çözüm:** 48 kHz. Örnekleme frekansı en yüksek frekansın iki katı olmalıdır; $96/2=48$ kHz. Soru bilerek tersten soruldu; iki katını (192 kHz) yazmak yanlıştır.

> **Ders sonrası not:** Hoca çözümü okurken bir yerde "48 Hz" dedi; ekrandaki cevap anahtarında doğru birim olan 48 kHz yazıyor.

b. Analog işaretlerin sayısal işarete dönüştürülmesinde meydana gelecek kayıp miktarı örnekleme frekansı (sampling frequency) veya nicemleme seviyesi (quantization level) ile doğru orantılıdır. Doğru / Yanlış

> **Çözüm:** Yanlış. Kaybı azaltmak için örnekleme frekansı ve nicemleme seviyesi yüksek olmalıdır; kayıp bunlarla ters orantılıdır.

c. $64\times64$ boyutlu bir ikon dosyası (resim) 256 farklı renk içermektedir. Bu dosya bellekte ____ yer kaplar.

> **Çözüm:** 256 renk için $\log_2256=8$ bit = 1 bayt gerekir. $64\times64=2^6\cdot2^6=2^{12}$ piksel, yani $2^{12}$ bayt $=2^2\cdot2^{10}$ bayt $=4$ KB (python ile doğrulandı: 4096 bayt).

d. Sayısal bir işaretin ($x[n]$) örnek sayısını üç katına çıkarmak için $x[n/3]$ dönüşümü yapılabilir. Doğru / Yanlış

> **Çözüm:** Doğru. $n/3$ dönüşümü işareti gerer ve örnek sayısını artırır.

e. $y[n]=y[n-1]+x[n]+x[n-1]$ sistemi bellekli / belleksiz ve nedensel / nedensel olmayan bir sistemdir.

> **Çözüm:** Bellekli (geçmiş değerler $y[n-1]$ ve $x[n-1]$ kullanılıyor) ve nedensel (gelecek değer yok). Hoca, sınavda sorulan ifadenin $x[n+1]$ değil bu ifade olduğunu belirtti.

f. $y(t)=\sin(500\pi t)$ analog işareti $f_s=500$ Hz ile örneklendiğinde ____ sayısal işareti elde edilir. Bu işlem sonunda (örtüşme) aliasing oluşur / oluşmaz.

> **Çözüm (cevap anahtarı):** $t$ yerine $n/f_s$ konur: $\sin(500\pi n/500)=\sin(\pi n)$. İşaretin frekansı $500\pi=2\pi\cdot250$'den 250 Hz'dir; örnekleme frekansı bunun iki katı olduğu için anahtarda "aliasing oluşmaz" işaretli.

> **Ders sonrası not:** $\sin(\pi n)$ bütün tam sayı $n$ değerleri için sıfırdır (python ile doğrulandı); yani bu örnekleme sonucunda örneklerin hepsi sıfır olur ve işaret kurtarılamaz. Örnekleme teoremi kesin olarak $f_s>2f_{maks}$ ister; $f_s=2f$ sınır durumunda sinüs işareti için bilgi kaybolur. Derste bir öğrencinin cevabı olarak anılan $(-1)^n$ ifadesi ise $\cos(\pi n)$'nin karşılığıdır, $\sin(\pi n)$'nin değil.

### Soru 4 (ekrandan, 02:20:00)

Aşağıda verilen $x(t)$ ve $v(t)$ işaretlerinin bağıntısını yazınız. $y(t)=x(t)*v(t)$ sonucunu adım adım hesaplayınız. İşlem sonucu oluşan $y(t)$ işaretini yaklaşık olarak çiziniz.

Derste anlatılan işaretler: $x(t)=t/3$ ($0\le t\le3$, dışında 0); $v(t)=1$ ($-1\le t\le1$, dışında 0), yani $v(t)=u(t+1)-u(t-1)$.

<!-- BELİRSİZ: Soru 4'ün grafiklerinin yalnız üst kısmı karede görünüyor; işaretlerin aralıkları ve değerleri hocanın sözlü anlatımından alındı. -->

> **Çözüm (derste anlatım, ara adımlar python ile kontrol edildi):** Değişken $\lambda$ alınır; kısa olan $v$ ters çevrilip kaydırılır: $y(t)=\int x(\lambda)\,v(t-\lambda)\,d\lambda$. $v(t-\lambda)$, $\lambda\in[t-1,\ t+1]$ aralığında 1'dir.
>
> - Durum 1, $t<-1$: Örtüşme yok, $y(t)=0$.
> - Durum 2, $-1\le t<1$: Örtüşme $[0,\ t+1]$: $y(t)=\int_0^{t+1}\frac{\lambda}{3}d\lambda=\frac{(t+1)^2}{6}$. İkinci dereceden bir artış.
> - Durum 3, $1\le t<2$: Tam örtüşme $[t-1,\ t+1]$: $y(t)=\int_{t-1}^{t+1}\frac{\lambda}{3}d\lambda=\frac{(t+1)^2-(t-1)^2}{6}=\frac{2t}{3}$. Doğrusal artış.
> - Durum 4, $2\le t<4$: Ayrılma, örtüşme $[t-1,\ 3]$: $y(t)=\int_{t-1}^{3}\frac{\lambda}{3}d\lambda=\frac{9-(t-1)^2}{6}$. Azalan bir parabol.
> - Durum 5, $t\ge4$: Örtüşme yok, $y(t)=0$.
>
> Kontrol değerleri: $y(0)=1/6$, $y(1)=2/3$, $y(2)=4/3$ (tepe), $y(3)=5/6$, $y(4)=0$; parçalar sınırlarda sürekli birleşir.
>
> Hocanın belirttiği sık hatalar: değişken dönüşümünden sonra integrand içinde hâlâ $t$ kullanmak, integral sınırlarını yanlış yazmak ve hareketli örtüşme alanını integral almadan sabit bir üçgen alanıyla hesaplamaya çalışmak.

### Soru 5 (derste sözlü, 00:53:56)

Frekansları 200, 400, 500, 1600 ve 1700 Hz olan bileşenlerden oluşan sentetik sesli harf işaretinin temel frekansı kaçtır?

> **Çözüm (derste verildi):** OBEB alınır: $\gcd(200,400,500,1600,1700)=100$ Hz. Periyot $1/100$ s $=10$ ms.

### Soru 6 (derste sözlü, 00:47:05)

Spektruma 250 Hz'lik yeni bir bileşen eklenince (genliği 4, fazı $\pm\pi/2$) işaretin formülü ne olur?

> **Çözüm (derste verildi):** Eşlenik çift $4e^{j\pi/2}e^{j2\pi(250)t}+4e^{-j\pi/2}e^{-j2\pi(250)t}=8\cos(2\pi\cdot250t+\pi/2)$ olur ve önceki bileşenlerle birlikte $x(t)=10+14\cos(2\pi\cdot100t-\pi/3)+8\cos(2\pi\cdot250t+\pi/2)$ bulunur.

## Dersin Toparlaması

Bu derste işaretleri sinüzoidlerin toplamı olarak yazma fikriyle Fourier serilerine girildi. Periyodik bir işaret, temel frekansın tam katlarındaki sinüzoidlerden ve bir DC bileşenden oluşur. Temel frekans bileşen frekanslarının OBEB'idir. Katsayılar, işaretin bir periyot boyunca $e^{-jk\omega_0t}$ ile çarpılıp integre edilmesiyle bulunur. Euler formülü sayesinde her kosinüs, pozitif ve negatif frekansta birbirinin eşleniği olan iki karmaşık üstele ayrılır. Bu da çift taraflı spektrumu ve negatif frekans kavramını getirir. Fourier serisinin genlik-faz, karmaşık üstel ve sinüs-kosinüs olmak üzere üç eşdeğer formu vardır ve aralarında basit dönüşüm eşitlikleri bulunur. Pratikte önce $c_k$ bulunup diğer formlara geçilir. Dikdörtgen darbe dizisi ve parçalı üstel işaret örneklerinde $c_k$'lar hesaplandı, simetri kısayolları ve Parseval teoremi tanıtıldı.

Dersin sonunda vize soruları çözüldü: zaman dönüşümleri, sistem özellikleri, örnekleme ve bellek hesabı ile sürekli zaman konvolüsyonu. Hoca, bir sonraki derste Fourier serilerini yazarak tekrar anlatacağını, kare dalganın katsayılarla yeniden kurulmasını MATLAB'de göstereceğini ve ardından Fourier dönüşümüne geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
