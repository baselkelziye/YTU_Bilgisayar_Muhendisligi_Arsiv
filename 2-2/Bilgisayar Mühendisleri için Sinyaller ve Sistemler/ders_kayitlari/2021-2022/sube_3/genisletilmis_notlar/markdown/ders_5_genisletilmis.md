# Ders 5 Genişletilmiş Notu: Dürtü Yanıtı, LTI Sistemler ve Konvolüsyon İntegrali

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Giriş: Konvolüsyon neden önemli?
- 2. Dürtü yanıtının tekrarı
- 3. Zamanla değişmezlik ve doğrusallık
- 4. Sinyalin dürtülerin ağırlıklı toplamı olarak yazılması
- 5. Konvolüsyon integralinin türetilmesi
- 6. Çıkışı bulmanın üç yolu
- 7. Nedensellik ve integral sınırları
- 8. Konvolüsyonun özellikleri
- 9. Birim basamak yanıtı
- 10. Grafiksel konvolüsyon: simülasyon ve adımlar
- 11. Çözümlü örnek: iki dikdörtgen darbenin konvolüsyonu
- 12. Ayrık zamanlı konvolüsyon
- 13. Konvolüsyon ve CNN
- Örnek Sorular
- Dersin Toparlaması

## 1. Giriş: Konvolüsyon neden önemli?

Ders, sinyal işlemenin pek çok alanın temeli olduğunu vurgulayan bir motivasyon konuşmasıyla açıldı: lisansta önemi tam anlaşılmayan sinyal işleme, ilerleyen çalışmalarda hemen her işin temelinde yer alır. Hoca bu dersin konusunun derin öğrenmede kullanılan konvolüsyonel sinir ağlarının (CNN, *Convolutional Neural Networks*) "konvolüsyon" kısmı olduğunu söyledi. Konvolüsyon Türkçede "evrişim" olarak da geçer. Ders boyunca konu hem simülasyonla hem soru çözerek ele alındı.

Büyük resim şudur: bir LTI sistemin çıkışı $y(t)$, giriş $x(t)$ ile sistemin dürtü yanıtı $h(t)$'nin konvolüsyonuna eşittir. Bu yüzden önce dürtü yanıtının iyi anlaşılması gerekir.

## 2. Dürtü yanıtının tekrarı

### 2.1 Dürtü yanıtını bulmak

Slaytta dürtü yanıtı şöyle tanımlanır: doğrusal bir sistemin dürtü yanıtı $h_\tau(t)$, sistemin $\tau$ anındaki bir dürtüye $t$ anında verdiği çıkıştır; $h_\tau=H(\delta_\tau)$ (ekrandan, 00:10:00). Bir sistemin girişine dürtü uygulanınca çıkışta oluşan fonksiyon dürtü yanıtıdır. Pratikte sistem denkleminde $x$ gördüğümüz yere $\delta$, $y$ gördüğümüz yere $h$ yazarız.

Örnek (ekrandan, 00:15:00): $y[n]=4x[n]+6x[n-2]$ ayrık zamanlı sistemi için

$$h[n]=4\,\delta[n]+6\,\delta[n-2].$$

Bunu çizdiğimizde yatay eksen $n$, dikey eksen $h[n]$ olur: $n=0$'da 4 genlikli, $n=2$'de 6 genlikli birer dürtü vardır.

### 2.2 Dürtü yanıtından nedensellik

**Soru:** Bu sistem nedensel midir? **Cevap:** Evet. Çıkış, girişin yalnız o anki ve önceki değerlerine bağlıdır.

Aynı sonuca dürtü yanıtından da varılabilir. Sinyallerde nedensellik sağ yanlı olmakla tanımlanmıştı. Burada da $h[n]$ yalnız $n\ge0$ için değer alır, öncesinde sıfırdır; yani sağ yanlıdır. **Dürtü yanıtı sağ yanlıysa sistem nedenseldir.** İki yorum da doğrudur.

### 2.3 Dürtü yanıtı sisteme özgüdür

Dürtü yanıtı her sistem için farklıdır. Örneğin sese yankı ekleyen bir sistem dürtüye bir biçimde tepki verirken içinde kondansatör bulunan bir devre başka bir biçimde tepki verir. Bu yüzden dürtü yanıtı sistemi karakterize eder: bir sistemin dürtü yanıtını bilen, o sistemin davranışını bilir.

## 3. Zamanla değişmezlik ve doğrusallık

Konvolüsyon tanımı yalnız doğrusal ve zamanla değişmez (LTI, *Linear Time-Invariant*) sistemler için yapılır; türetme bu iki özelliği kullanır.

### 3.1 Zamanla değişen ve değişmeyen sistem

Slayttaki ilk şekilde $t=0$'da verilen dürtüye bir yanıt alınmış, aynı dürtü $\tau$ saniye sonra verildiğinde ise ilk yanıtın kaydırılmış hali değil, farklı biçimde bir yanıt gelmiştir. **Soru:** Bu sistem zamanla değişen mi, değişmeyen mi? Bir öğrenci "değişmeyen" dedi; hoca sistemin zamanla değiştiğini açıkladı: dürtüyü daha sonra vermek çıkışın biçimini değiştirmiştir.

Zamanla değişmez sistemde ise girdi ve çıktı aynı $\tau$ kadar gecikir (ekrandan, 00:20:00):

$$h_\tau(t)=h(t-\tau).$$

Bu durumda $h_\tau$ için ayrıca uğraşmaya gerek yoktur; o yalnızca zamanda kaydırılmış $h$'dir. Hoca bunu zamanla değişmezliğin tanımı gibi düşünmemizi istedi.

Hocanın benzetmesi: bir butona bastığınızda sistem bir saniye boyunca bir ses çalıyor olsun. Aynı butona on saniye sonra basarsanız yine on saniye sonra başlayan aynı bir saniyelik sesi duyarsınız.

> **Hocanın vurgusu:** Zamanla değişmezliği mutlaka aklınızda tutun; bundan sonraki her yerde kullanılacak.

### 3.2 Anlık ve belleği olan sistemler

$y(t)=4x(t)$ gibi basit bir sistemde $\delta(t)$ girişine çıkış anında $4\delta(t)$ olur. Ama her sistem bu kadar basit değildir; diferansiyel denklemlerle tanımlanan sistemlerde bir dürtü verildiğinde yanıt belli bir süre devam eder. Sisteme bir an "dokunursunuz", sistem size bir süre boyunca yanıt verir.

### 3.3 Doğrusallık ve genişletilmiş doğrusallık

Doğrusallık: girişlerden biri $a$, diğeri $b$ sabitiyle çarpılıp toplanarak sisteme verildiğinde çıkış, ayrı ayrı çıkışların aynı katsayılarla toplamına eşittir. Bu iki girişten fazlasına genişletilebilir (*extended linearity*). Ayrık zamanda:

$$a_1x_1[n]+a_2x_2[n]+a_3x_3[n]+\dots \;\longrightarrow\; a_1y_1[n]+a_2y_2[n]+a_3y_3[n]+\dots$$

Aynı mantık sürekli zamanda da geçerlidir. Bu özellik konvolüsyon hesabını kurmayı sağlayacak.

## 4. Sinyalin dürtülerin ağırlıklı toplamı olarak yazılması

Beyaz tahtada ayrık bir sinyal çizildi: $x[1]=2$, $x[2]=1$, $x[3]=2$ (ekrandan, 00:30:00).

**Soru:** Bu sinyal bilinen fonksiyonlarla nasıl yazılır? **Cevap (öğrenci):** $2\delta[n-1]$ ile başlar.

İlk bileşen 2 genlikli ama merkezi $n=1$'de olan bir dürtüdür: $2\delta[n-1]$. İkinci bileşen $1\cdot\delta[n-2]$, üçüncüsü $2\delta[n-3]$'tür:

$$x[n]=2\,\delta[n-1]+1\cdot\delta[n-2]+2\,\delta[n-3]+\dots$$

Katsayılar aslında sinyalin o noktalardaki değerleridir (bir diziye erişir gibi):

$$x[n]=x[1]\,\delta[n-1]+x[2]\,\delta[n-2]+x[3]\,\delta[n-3]+\dots$$

Sinyal iki yana sonsuza uzanabileceğinden genel hal

$$x[n]=\sum_{k=-\infty}^{\infty}x[k]\,\delta[n-k]$$

olur. Yani her sinyal dürtülerin ağırlıklı toplamıdır. Sürekli zamanda toplam integrale dönüşür:

$$x(t)=\int_{-\infty}^{\infty}x(\tau)\,\delta(t-\tau)\,d\tau.$$

İki ifade değişken adları dışında aynı şeyi anlatır. Slayttaki $\delta_\tau$ gösterimi de $\delta(t-\tau)$'ya karşılık gelir. Bu ifadede $x(\tau)$, $t$'ye göre değişmeyen sabit bir katsayıdır; $t$'ye göre değişen kısım dürtüdür.

## 5. Konvolüsyon integralinin türetilmesi

Hoca formülü öğrencilerle birlikte beyaz tahtada adım adım çıkardı (ekrandan, 00:35:00 ve 00:40:00). Sistem LTI kabul edilir ve $x(t)\to y(t)$ olsun.

- $\delta(t)\to h(t)$: girişe dürtü verilirse çıkış dürtü yanıtıdır.
- $3\,\delta(t)\to 3\,h(t)$: doğrusallık; giriş ne kadar ölçeklenirse çıkış da o kadar ölçeklenir.
- $a_0\,\delta(t)\to a_0\,h(t)$: 3 yerine herhangi bir katsayı.
- $\delta(t-\tau)\to h(t-\tau)$: zamanla değişmezlik; giriş ne kadar gecikirse çıkış da o kadar gecikir.
- $x(\tau)\,\delta(t-\tau)\to x(\tau)\,h(t-\tau)$.

**Soru:** Son adımda girişe $x(\tau)\delta(t-\tau)$ verilirse çıkış nedir? Bir öğrencinin cevabı hatalıydı; hoca bu adımın $a_0\delta(t)$ adımından farksız olduğunu açıkladı. $x(\tau)$, sinyalin $t=\tau$ noktasındaki değeridir ve $t$'ye bağlı değildir, yani sabit bir katsayıdır. Bu ifade $t=\tau$ anındaki tek bir dürtüyü tanımlar.

Sisteme $x(t)$'yi vermek, sinyalin bir parçasını değil tamamını vermek demektir. Bölüm 4'e göre $x(t)=\int_{-\infty}^{\infty}x(\tau)\delta(t-\tau)\,d\tau$ uygulanır. Doğrusallık, böyle bir sürü girişin çıkışının da aynı biçimde toplanacağını söyler; dolayısıyla integral aynen çıkışa taşınır:

$$y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau.$$

Bu, **konvolüsyon integrali**dir ve kısaca

$$y(t)=x(t)*h(t)$$

olarak gösterilir; buradaki $*$ çarpma değil konvolüsyon demektir. Bu kısaltmayı görünce integral, integrali görünce konvolüsyon akla gelmelidir.

> **Hocanın vurgusu:** Türetmede hep doğrusal ve zamanla değişmez sistemlerin özellikleri kullanıldı. Bu yüzden bu tanım ancak ve ancak sistem LTI ise geçerlidir; değilse konvolüsyon kullanılamaz.

### 5.1 Ayrık zaman karşılığı

**Soru:** Sürekli zamanda integral varken ayrık zamanda ne olmalı? **Cevap (öğrenci):** Toplam (sigma).

$$y[n]=\sum_{k=-\infty}^{\infty}x[k]\,h[n-k]$$

Buna **konvolüsyon toplamı** denir.

### 5.2 Grafiksel yorum

Slayttaki şekil (ekrandan, 00:45:00) aynı fikri gösterir: $\delta(t)\to h(t)$; $\delta(t-\tau)\to h(t-\tau)$; sinyalin $\tau$ noktasındaki ince bir dilimi, genliği $x(\tau)$ olan bir dürtü gibidir ve çıkışta $(x(\tau)d\tau)\,h(t-\tau)$ üretir. Büyük sinyal bu dilimlerin toplamıdır; her dilimin yanıtı üst üste toplanınca (integral alınınca) $y(t)$ elde edilir.

## 6. Çıkışı bulmanın üç yolu

Beyaz tahtada çıkışı bulmanın yolları numaralandırıldı (ekrandan, 00:50:00).

- **Yol 1, konvolüsyon:** $y(t)=x(t)*h(t)$; $h(t)$ dürtü yanıtıdır.
- **Yol 2, Laplace dönüşümü:** Girişin Laplace dönüşümü $X(s)$, dürtü yanıtının Laplace dönüşümü $H(s)$'dir; $H(s)$'ye **transfer fonksiyonu** denir. Bu domende konvolüsyon sıradan çarpıma dönüşür: $Y(s)=X(s)\,H(s)$. Ters Laplace dönüşümüyle $y(t)$'ye dönülür.
- **Yol 3, Fourier dönüşümü:** $X(\omega)$ ve $H(\omega)$ alınır; $H(\omega)$'ya **frekans yanıtı** denir. $Y(\omega)=X(\omega)\,H(\omega)$, ters Fourier dönüşümüyle $y(t)$ bulunur. $\omega$ frekansa bağlı olduğundan Fourier dönüşümü frekansla ilişkilidir.

Dönüşümler büyük harfle, sinyaller küçük harfle gösterilir. $H(s)$'nin ters Laplace dönüşümü ve $H(\omega)$'nın ters Fourier dönüşümü $h(t)$'yi verir.

> **Hocanın vurgusu:** Dürtü yanıtı, transfer fonksiyonu ve frekans yanıtı sistemi karakterize eden ve çıkışı bulmayı sağlayan kavramlardır; çok önemlidir. Çözüme giden tek yol yoktur; konvolüsyon zor gelirse dönüşüm yolları kullanılabilir. Dönüşümlerin nasıl yapılacağı ileride gösterilecek.

**Soru:** Slaytta çıkış $y[n]$ gibi köşeli parantezle yazılmış; Laplace ile sürekli zamanda da sonuç bulabiliyor muyuz, yoksa yalnız ayrık zamanda mı? **Cevap:** Burada hâlâ sürekli zamandan söz ediliyor; slayttaki gösterim hatalıdır, $y(t)$ olmalıdır.

## 7. Nedensellik ve integral sınırları

Genel LTI sistem için integral $-\infty$'dan $+\infty$'a alınır, ama özel durumlarda sınırlar değişir (ekrandan, 00:55:00).

- **Nedensel sistem:** $t<0$ için $h(t)=0$'dır. Dolayısıyla $h(t-\tau)$, $t-\tau<0$ yani $\tau>t$ olduğunda sıfırdır. Yalnız $\tau\le t$ katkı verdiğinden üst sınır $t$ olur:
  $$y(t)=\int_{-\infty}^{t}x(\tau)\,h(t-\tau)\,d\tau.$$
- **Nedensel giriş:** $t<0$ için $x(t)=0$'dır; $\tau<0$ için $x(\tau)=0$ olduğundan alt sınır $0$ olur:
  $$y(t)=\int_{0}^{\infty}x(\tau)\,h(t-\tau)\,d\tau.$$
- **İkisi birden:** **Soru:** Hem sistem hem giriş nedenselse sınırlar ne olur? **Cevap:** $0$'dan $t$'ye; iki aralığın kesişimi gibi düşünülebilir:
  $$y(t)=\int_{0}^{t}x(\tau)\,h(t-\tau)\,d\tau.$$

## 8. Konvolüsyonun özellikleri

Aradan sonra konvolüsyon integrali $y(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$ tekrar yazıldı ve özellikler slayttan incelendi (ekrandan, 01:05:00 ve 01:10:00).

### 8.1 Değişme

$$x(t)*h(t)=h(t)*x(t),\qquad y(t)=\int_{-\infty}^{\infty}h(\tau)\,x(t-\tau)\,d\tau.$$

Dürtü yanıtı $h(t)$ olan sisteme $x(t)$ vermekle, dürtü yanıtı $x(t)$ olan sisteme $h(t)$ vermek aynı çıkışı verir.

### 8.2 Birleşme

$$[x(t)*h_1(t)]*h_2(t)=x(t)*[h_1(t)*h_2(t)].$$

Seri (kaskat) bağlı iki sistem düşünelim: $x(t)$ önce $h_1$'e girer, ara çıkış $w(t)=x(t)*h_1(t)$ olur; bu da $h_2$'ye girer ve $y(t)=w(t)*h_2(t)$ olur. Yerine yazınca $y(t)=x(t)*h_1(t)*h_2(t)$. İsterseniz girişi önce birinci sonra ikinci sisteme uygularsınız, isterseniz önce iki sistemi kendi aralarında konvolüsyona sokup genel dürtü yanıtını bulur, girişi buna uygularsınız. Slayttaki ifadeyle, birleşme ve değişme birlikte iki kaskat sistemin sırasının değiştirilebileceğini söyler.

### 8.3 Dağılma

$$x(t)*[h_1(t)+h_2(t)]=x(t)*h_1(t)+x(t)*h_2(t).$$

Sistem açısından: $x(t)$ paralel bağlı $h_1$ ve $h_2$ sistemlerine girer, çıkışlar toplanır. Üst koldaki çıkış $x*h_1$, alt koldaki $x*h_2$'dir ve toplayıcı ikisini toplar. Bunun yerine $h_1+h_2$ toplam dürtü yanıtlı tek bir sistem düşünülüp giriş ona uygulanabilir.

### 8.4 Türev ve integral özellikleri

$$\frac{d}{dt}[x(t)*v(t)]=\dot x(t)*v(t)=x(t)*\dot v(t)$$

$$y(t)=x(t)*h(t)\;\Rightarrow\;\int_{-\infty}^{t}y(\lambda)\,d\lambda=\left[\int_{-\infty}^{t}x(\lambda)\,d\lambda\right]*h(t)=x(t)*\left[\int_{-\infty}^{t}h(\lambda)\,d\lambda\right]$$

> **Hocanın vurgusu:** İlk üç özellik çok önemlidir ve sorularda kullanılır; dördüncü ve beşinci özellik çok sık kullanılmaz.

## 9. Birim basamak yanıtı

Bir LTI sistemin dürtü yanıtını ölçmek için girişe dürtü vermek pratikte zor olabilir: giriş genliği çoğunlukla sınırlıdır ve çok kısa bir darbe çok az enerji taşır (ekrandan, 01:15:00). Yaygın alternatif, birim basamak girişine verilen yanıtı, yani **birim basamak yanıtı** $s(t)$'yi ölçmektir.

Birim basamak $u(t)$, $t\ge0$ için 1, diğer durumlarda 0'dır. **Soru:** $u(t)$ ile $\delta(t)$ arasındaki ilişki nedir? **Cevap:** Türev. $u(t)$ sıfıra kadar sabit 0, sonra sabit 1'dir; sabitin türevi sıfırdır. Yalnız sıfırın hemen öncesinden hemen sonrasına kadar ani bir değişim vardır ve bu değişim $\delta(t)$ ile gösterilir:

$$\delta(t)=\frac{du(t)}{dt}.$$

Girişi önce türevleyip sisteme vermek dürtü vermek demektir ve dürtü yanıtını verir. Türev alma ile sistem LTI olduğundan yer değiştirebilir: önce $u(t)$ sisteme verilip $s(t)$ elde edilir, sonra türevi alınır:

$$h(t)=\frac{ds(t)}{dt}.$$

## 10. Grafiksel konvolüsyon: simülasyon ve adımlar

### 10.1 Neden zor?

Konvolüsyonda $x(t)$ ve $h(t)$ verilir ve bunları integral formuna sokmak gerekir. $x(\tau)$'yu elde etmek kolaydır: $t$ yerine $\tau$ yazılır, şekil değişmez. $h(t-\tau)$ için ise $h(\tau)$ terslenip ($h(-\tau)$) $t$ kadar kaydırılmalıdır. Çıkışın belirli bir $t_0$ değerini bulmak için integralde $t=t_0$ konur; ama $y(t)$'nin bütün değerleri için bunun tekrar tekrar yapılması gerekir. Öğrencilerin zorlandığı kısım budur.

### 10.2 Sürekli konvolüsyon simülasyonu

Hoca MATLAB'da hazır bir sürekli konvolüsyon demo programı açtı (ekrandan, 01:20:00 ve 01:25:00). Programda giriş ve dürtü yanıtı seçilebiliyor; ekranda üstte $x(\tau)$ (mavi) ve $h(t-\tau)$ (kırmızı), ortada çarpım $x(\tau)h(t-\tau)$, altta konvolüsyon $y(t)=\int x(\tau)h(t-\tau)\,d\tau$ görünüyor.

- Giriş: 2 genlikli, $0$'dan $4$'e kadar süren bir darbe. Dürtü yanıtı: üstel olarak azalan bir sinyal.
- $x(\tau)$ sabit kalır, $h$ terslenip $-\infty$'a götürülür ve sağa kaydırılır.
- İki sinyalin kesişen bölgesi yokken çarpım sıfırdır (sıfır yutan elemandır), çıkış sıfırdır. Kesişme $t=0$'dan sonra başlar.
- Kesişen bölge büyüdükçe çarpımın altındaki alan, yani çıkış artar; terslenen sinyal girişin dışına çıkmaya başlayınca kesişme azalır ve çıkış düşer.
- Dürtü yanıtı yerine geniş bir darbe seçildiğinde: önce kısmi kesişme (çıkış artar), sonra tam kesişme (alan sabit, çıkış sabit), sonra yine kısmi kesişme (çıkış azalır) ve en sonunda sıfır.

Mantık hep aynıdır: bir sinyal sabit durur, diğeri terslenip $-\infty$'dan $+\infty$'a kaydırılır, her konumda karşılıklı çarpılıp altındaki alan hesaplanır.

> **Hocanın vurgusu:** Konvolüsyon, hayatınız boyunca karşınıza çıkacak işlemlerden biridir; bu kısım önemlidir.

### 10.3 Grafiksel konvolüsyon adımları

Slayttaki adımlar (ekrandan, 01:30:00):

1. Sinyalleri $\tau$'nun fonksiyonu olarak yeniden yaz: $x(\tau)$ ve $h(\tau)$.
2. Sinyallerden yalnız birini $t=0$ etrafında tersle: $x(-\tau)$ ya da $h(-\tau)$.
   - Genelde kısa süreli sinyali terslemek en iyisidir.
   - Burada gösterim için $h(\tau)$ terslenip $h(-\tau)$ elde edilir.
3. Terslenen sinyalin kenarlarını bul: sol kenar $\tau_{L,0}$, sağ kenar $\tau_{R,0}$.
4. $h(-\tau)$'yu keyfi bir $t$ kadar kaydırıp $h(t-\tau)$'yu elde et ve kenarlarını $t$ cinsinden bul:
   - $\tau_{L,t}=t+\tau_{L,0}$, $\tau_{R,t}=t+\tau_{R,0}$ (her zaman).
   - Terslenen sinyal sonlu süreli değilse kenarlardan biri ya da ikisi sonsuz olur.
5. $\tau$ ekseninde örtüşme bölgelerini bul.
6. Her bölge için çarpımı kur ve integral al.
7. Sonuçları birleştirerek çıkış sinyalini oluştur.

**Soru:** Neden $x$'i de $h$'ı da terslemek serbest? **Cevap:** Değişme özelliği: $x*h=h*x$, yani integral $\int h(\tau)x(t-\tau)\,d\tau$ olarak da yazılabilir. Hangisini terslediğiniz sonucu değiştirmez; kısa olanı terslemek işlemi kolaylaştırır.

## 11. Çözümlü örnek: iki dikdörtgen darbenin konvolüsyonu

**Verilen** (ekrandan, 01:35:00): $x(t)=2$ ($0\le t\le2$, diğer yerlerde 0), $h(t)=3$ ($0\le t\le1$, diğer yerlerde 0). İstenen: $y(t)=x(t)*h(t)$.

### 11.1 Adım 1 ve 2: $\tau$ cinsinden yazma ve tersleme

**Soru:** Hangisini terslemek daha mantıklı? **Cevap:** Daha kısa olan $h(t)$. Bu yüzden $y(t)=\int x(\tau)h(t-\tau)\,d\tau$ formu kullanılır.

$t$ yerine $\tau$ yazınca şekiller değişmez: $x(\tau)$, $[0,2]$'de 2; $h(\tau)$, $[0,1]$'de 3. $h(\tau)$ terslenince $h(-\tau)$, $[-1,0]$ aralığında 3 genlikli olur.

### 11.2 Adım 3 ve 4: kenarlar ve kaydırma

$h(-\tau)$'nun kenarları $\tau_{L,0}=-1$, $\tau_{R,0}=0$'dır. Kaydırınca $h(t-\tau)$'nun kenarları $t-1$ ve $t$ olur. Örneğin $t=-2$ için $h(-2-\tau)$ iki birim sola kayar; $t=2$ için iki birim sağa kayar.

**Soru (bir öğrenci):** Normalde sinyale pozitif bir değer eklenince sinyal sola kaymaz mıydı? Burada neden sağa kayıyor? **Cevap:** Burada $h(\tau)$ değil $h(-\tau)$ vardır; eksi işareti $\tau$ ile ters bir ilişki kurar. Bu yüzden $t$ pozitif olunca terslenmiş sinyal sağa kayar. Kendiniz çizerek denemeniz önerilir.

### 11.3 Adım 5: örtüşme bölgeleri

Slayttaki bölge ayrımı (ekrandan, 01:40:00):

- **Bölge I, $t<0$:** Sağ kenar $\tau_{R,t}=t<0$; örtüşme yok.
- **Bölge II, $0\le t\le1$:** Kısmi örtüşme. Koşullar: $\tau_{R,t}=t\ge0$ ve $\tau_{L,t}=t-1\le0$.
- **Bölge III, $1<t\le2$:** Tam örtüşme; $h(t-\tau)$ tamamen $x(\tau)$'nun altındadır.
- **Bölge IV, $2<t\le3$:** Kısmi örtüşme; terslenen sinyal girişin sağ kenarından çıkmaya başlar. $t=3$'te sol kenar $t-1=2$ olur ve örtüşme biter.
- **Bölge V, $t>3$:** Örtüşme yok.

İki sinyal de sınırlı süreliyse genelde beş bölge oluşur: iki örtüşmeme, iki kısmi örtüşme ve ortada bir tam örtüşme bölgesi. **Soru:** Daha az bölgenin olduğu bir örnek? **Cevap (hoca):** $h(t)=u(t)$ olsaydı sonsuza uzandığı için sağdaki örtüşmeme bölgesi hiç oluşmazdı.

### 11.4 Adım 6: her bölgede integral

Çarpımın genliği örtüşen yerde $2\times3=6$'dır (ekrandan, 01:45:00 ve 01:50:00).

- Bölge I ($t<0$): çarpım her yerde sıfırdır; $y(t)=\int 0\,d\tau=0$. İntegrand sıfır olunca sınırların önemi yoktur.
- Bölge II ($0\le t\le1$): örtüşme $0$ ile $t$ arasındadır.
  $$y(t)=\int_0^t 6\,d\tau=[6\tau]_0^t=6t.$$
  İntegrale gerek kalmadan dikdörtgen alanı olarak da bulunabilir: genişlik $t$, yükseklik 6.
- Bölge III ($1<t\le2$): örtüşme $t-1$ ile $t$ arasındadır.
  $$y(t)=\int_{t-1}^{t}6\,d\tau=6t-6(t-1)=6.$$
- Bölge IV ($2<t\le3$): örtüşme $t-1$ ile $2$ arasındadır.
  $$y(t)=\int_{t-1}^{2}6\,d\tau=6\cdot2-6(t-1)=-6t+18.$$
- Bölge V ($t>3$): $y(t)=0$.

> **Ders sonrası not:** Altyazıda Bölge IV sonucu "16-6T" diye geçiyor; bu büyük olasılıkla bir yazıya dökme hatasıdır. Slaytta ve hesapta doğru sonuç $6(3-t)=-6t+18$'dir.

### 11.5 Adım 7: birleştirme

$$y(t)=\begin{cases}0, & t<0\\ 6t, & 0\le t\le1\\ 6, & 1<t\le2\\ -6t+18, & 2<t\le3\\ 0, & t>3\end{cases}$$

Grafik (ekrandan, 01:55:00): çıkış $t=0$'dan $t=1$'e rampayla 6'ya çıkar, $1$ ile $2$ arasında 6'da sabit kalır, $2$ ile $3$ arasında rampayla 0'a iner. Yani yamuk biçimlidir.

| $t$ | $-0{,}5$ | $0{,}5$ | $1$ | $1{,}5$ | $2{,}5$ | $3{,}5$ |
|---|---|---|---|---|---|---|
| $y(t)$ | 0 | 3 | 6 | 6 | 3 | 0 |

Bu değerler ajan tarafından python ile sayısal konvolüsyon yapılarak doğrulandı.

Hoca aynı örneği MATLAB demosunda da gösterdi: terslenen darbe $t=0{,}5$ konumuna getirildiğinde yarısı örtüşür; genlik çarpımı $2\times3=6$, örtüşme süresi $0{,}5$ olduğundan çıkış $0{,}5\times6=3$ olur.

### 11.6 Neden bölgelere ayırıyoruz?

Çıkışın her noktası için integrali ayrı ayrı çözmek gerekirdi, bu da sonsuz sayıda integral demektir. Bölgeleri belirleyip her bölgede sınırları grafikten okuyarak tek bir integral almak işi çok kısaltır. Beş bölgenin ikisinde hesap gerekmez; yalnız üç bölgede integral alınır.

**Soru (bir öğrenci):** Sınavda bölgeleri böyle göstereceğiz mi? **Cevap:** Evet. Ama birkaç örnek çözdükten sonra bu kadar ayrıntıya gerek kalmayabilir; aklınızda canlandırabiliyorsanız özet biçimde gösterebilirsiniz.

İlk kez öğrenirken notasyon zorlayıcı gelebilir. Soru çözdükçe $\tau$'ya dönüştürme ve tersleme kendiliğinden yapılır hale gelir; asıl uğraştıran kısım örtüşme bölgelerinin bulunması ve integral hesaplarıdır.

## 12. Ayrık zamanlı konvolüsyon

### 12.1 Formül

Türetme sürekli zamandakiyle aynıdır (ekrandan, 02:00:00): $\delta[n]\to h[n]$; $k$ örnek gecikmiş dürtü $\delta[n-k]\to h[n-k]$; başına katsayı gelirse $x[k]\delta[n-k]\to x[k]h[n-k]$; hepsi toplanınca

$$x[n]=\sum_{k=-\infty}^{\infty}x[k]\,\delta[n-k]\;\longrightarrow\;y[n]=\sum_{k=-\infty}^{\infty}x[k]\,h[n-k].$$

Slaytın ifadesiyle LTI bir sistemin çıkışı, ağırlıklandırılmış ve kaydırılmış birim örnek yanıtlarının toplamıdır. Sürekli zamandaki $x(\tau)$ yerine $x[k]$, $h(t-\tau)$ yerine $h[n-k]$ gelir. En rahatlatıcı tarafı integral gerekmemesidir: karşılıklı elemanların çarpımları toplanır. Bazı kaynaklarda toplama değişkeni $k$ yerine $m$ ile yazılır; ikisi de doğrudur.

Sürekli zamandaki gibi $n<0$ için $h[n]=0$ ise (dürtü yanıtı sağ yanlıysa) sistem nedenseldir. Nedensel sistemde üst sınır, nedensel girişte alt sınır değişir; ikisi birden geçerliyse iki sınır da değişir. Konvolüsyonun bütün özellikleri ayrık zamanda da geçerlidir.

### 12.2 Ayrık zamanda çıkışı bulmanın yolları

Beyaz tahtada (ekrandan, 02:05:00):

- **Yol 1:** $y[n]=x[n]*h[n]=\sum_{k=-\infty}^{\infty}x[k]\,h[n-k]$.
- **Yol 2, Z dönüşümü:** Z dönüşümü Laplace dönüşümünün ayrık zamandaki karşılığı gibidir. $X(z)\,H(z)=Y(z)$; ters Z dönüşümüyle $y[n]$ bulunur.
- **Yol 3, Fourier dönüşümü:** Girişin ve dürtü yanıtının Fourier dönüşümleri çarpılır, çıkışın Fourier dönüşümü elde edilir; ters Fourier dönüşümüyle $y[n]$ bulunur.

Hoca tahtada frekans değişkenini yazarken bir önceki (sürekli zaman) gösterime kaydığını ve gösterimin yanlış olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Ayrık zamanlı Fourier dönüşümü (DTFT) çoğu kaynakta $X(e^{j\Omega})$ ya da $X(e^{j\omega})$ biçiminde yazılır ve frekans değişkenine göre $2\pi$ periyotludur. Konvolüsyon özelliği burada da $Y(e^{j\Omega})=X(e^{j\Omega})H(e^{j\Omega})$ biçimindedir.

Dönüşümler ileride görülecek; şimdilik altyapı kuruluyor. Dönüşümler öğrenilince konvolüsyonu elle çözme işi de kolaylaşacak, ama konvolüsyonu öğrenmek de önemlidir.

### 12.3 Ayrık konvolüsyon simülasyonu

MATLAB'daki ayrık konvolüsyon demosunda (ekrandan, 02:10:00) giriş 2 genlikli, $n=0$'dan $9$'a kadar süren bir darbe; dürtü yanıtı her adımda yarıya inen üstel bir dizidir: $h[0]=1$, $h[1]=0{,}5$, $h[2]=0{,}25$, ...

- $h[-k]$ terslenip sola götürülür; $n=-1$'e kadar hiç kesişme yoktur, çıkış sıfırdır.
- $n=0$: yalnız bir nokta kesişir. Ayrık zamanda bu bir alan oluşturmaz; doğrudan çarpılır: $y[0]=2\cdot1=2$.
- $n=1$: iki nokta kesişir: $y[1]=2\cdot1+2\cdot0{,}5=3$.
- $n=2$: üç nokta kesişir: $y[2]=2(1+0{,}5+0{,}25)=3{,}5$.

> **Ders sonrası not:** Hoca $n=2$ değeri için önce "3,25 gibi" deyip sonra 3,5'e yöneldi; doğru değer $2(1+0{,}5+0{,}25)=3{,}5$'tir.

Üstel dizinin terimleri giderek küçüldüğü için çıkıştaki artış da giderek azalır. Tam örtüşme bittikten sonra ($n=9$'dan sonra) kesişen çarpımların toplamı küçülür ve çıkış azalarak sıfıra yaklaşır. Python ile hesaplanan değerler: $y[0..9]=2;\,3;\,3{,}5;\,3{,}75;\,3{,}875;\,\dots;\,\approx3{,}996$, ardından $y[10]\approx1{,}998$, $y[11]\approx0{,}999$, ... (ajan tarafından doğrulandı).

## 13. Konvolüsyon ve CNN

Hoca dersin sonunda bir CNN mimarisi şemasını gösterdi: bir giriş görüntüsü art arda konvolüsyon katmanlarından geçiriliyor. Görüntü iki boyutlu bir sinyaldir; bu ağlara konvolüsyon katmanlarından oluştukları için konvolüsyonel sinir ağı (CNN, ConvNet) denir.

**Soru:** Yapay zekada kullanılan konvolüsyon sürekli zaman mı, ayrık zaman mı? **Cevap (bir öğrenci):** Ayrık zaman. Veriler sayısal, yani ayrık olarak tutulduğu için integral değil toplam kullanılır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): $y[n]=4x[n]+6x[n-2]$ sisteminin dürtü yanıtını bulun ve çizin. Sistem nedensel midir?

> **Çözüm (derste verildi):** $x$ yerine $\delta$, $y$ yerine $h$ yazılır: $h[n]=4\delta[n]+6\delta[n-2]$. Grafikte $n=0$'da 4, $n=2$'de 6 genlikli iki dürtü vardır. $h[n]$ sağ yanlıdır ($n<0$ için sıfır), dolayısıyla sistem nedenseldir.

**Soru 2** (ekrandan, 00:30:00): $x[1]=2$, $x[2]=1$, $x[3]=2$ olan (diğer yerlerde sıfır) ayrık sinyali dürtüler cinsinden yazın.

> **Çözüm (derste verildi):** $x[n]=2\delta[n-1]+\delta[n-2]+2\delta[n-3]=\sum_k x[k]\delta[n-k]$.

**Soru 3** (derste sözlü, 00:34:00): LTI bir sistemde $\delta(t)\to h(t)$ ise $3\delta(t)$, $\delta(t-\tau)$ ve $x(\tau)\delta(t-\tau)$ girişlerinin çıkışları nedir?

> **Çözüm (derste verildi):** Doğrusallıktan $3h(t)$; zamanla değişmezlikten $h(t-\tau)$; $x(\tau)$ sabit bir katsayı olduğu için $x(\tau)h(t-\tau)$.

**Soru 4** (derste sözlü, 00:57:13): Hem sistem hem giriş nedenselse konvolüsyon integralinin sınırları ne olur?

> **Çözüm (derste verildi):** $y(t)=\int_0^t x(\tau)h(t-\tau)\,d\tau$.

**Soru 5** (ekrandan, 01:35:00–01:55:00): $x(t)=2$ ($0\le t\le2$) ve $h(t)=3$ ($0\le t\le1$) için $y(t)=x(t)*h(t)$'yi grafiksel konvolüsyon adımlarıyla bulun.

> **Çözüm (derste verildi):** $h$ terslenir; $h(t-\tau)$'nun kenarları $t-1$ ve $t$. $y(t)=0$ ($t<0$); $6t$ ($0\le t\le1$); $6$ ($1<t\le2$); $-6t+18$ ($2<t\le3$); $0$ ($t>3$). Ayrıntılar Bölüm 11'de.

**Soru 6** (derste sözlü, 01:42:32): Beşten az örtüşme bölgesinin oluştuğu bir durum örneği verin.

> **Çözüm (derste verildi):** $h(t)=u(t)$ gibi sonsuza uzanan bir sinyal terslenirse sağdaki örtüşmeme bölgesi oluşmaz.

**Soru 7** (ekrandan, 02:10:00): $x[n]=2$ ($0\le n\le9$) ve $h[n]=(0{,}5)^n u[n]$ için $y[0]$, $y[1]$, $y[2]$ değerlerini bulun.

> **Çözüm (derste verildi):** $y[0]=2$, $y[1]=3$, $y[2]=3{,}5$. Dürtü yanıtının kapalı biçimi derste yazılmadı; değerler demo ekranındaki $1, 0{,}5, 0{,}25,\dots$ dizisinden alındı.

## Dersin Toparlaması

Bu derste dürtü yanıtından yola çıkarak LTI sistemlerin çıkışını veren konvolüsyon integrali türetildi. Her sinyalin dürtülerin ağırlıklı toplamı olarak yazılabilmesi, doğrusallık ve zamanla değişmezlikle birleşince $y(t)=\int x(\tau)h(t-\tau)\,d\tau$ ve ayrık karşılığı $y[n]=\sum x[k]h[n-k]$ elde edildi. Çıkışın Laplace (transfer fonksiyonu), Fourier (frekans yanıtı) ve ayrık zamanda Z dönüşümüyle çarpım yoluyla da bulunabileceği büyük resim olarak gösterildi. Nedensellikle değişen integral sınırları, konvolüsyonun değişme, birleşme, dağılma, türev ve integral özellikleri ve dürtü yanıtının birim basamak yanıtının türevi olduğu işlendi.

Ardından grafiksel konvolüsyonun yedi adımı simülasyonlarla ve iki dikdörtgen darbenin konvolüsyonuyla ayrıntılı olarak çalışıldı; sonuç yamuk biçimli bir çıkış oldu. Ayrık zamanlı konvolüsyon da bir demo ile gösterildi. Bir sonraki derste sürekli ve ayrık zamanda daha fazla örnek çözülerek konvolüsyonun pekiştirilmesi planlandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
