# Ders 2 Genişletilmiş Notu: Konvolüsyon: LTI Sistem Cevabı, Özellikleri ve Pratikte Hesaplanması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. LTI Sistem Tanımının Tekrarı
- 3. Birim İmpuls Cevabı
- 4. Delta Fonksiyonunun Özellikleri
- 5. Konvolüsyon İntegralinin Türetilmesi
- 6. Frekans Uzayı ve Laplace Uzayı ile Bağlantı
- 7. Nedensellik ve Konvolüsyon Sınırları
- 8. Konvolüsyonun Özellikleri
- 9. Birim Basamak Cevabı
- 10. Pratikte Konvolüsyon: Aynala ve Ötele
- 11. Sürekli Zamanlı Örnek: İki Dikdörtgen Sinyal
- 12. Ayrık Konvolüsyon ve Ayrık Örnek
- 13. İki Boyutlu Konvolüsyon ve Derin Öğrenme
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Planı

Ders çevrim içi yapıldı ve hoca notlarını bir el yazısı not uygulamasına yazdı; slaytlar da zaman zaman açıldı. Dersin amacı şu soruya cevap vermektir: Bir sistemin birim impulsa verdiği cevabı biliyorsak, herhangi bir keyfi sinyale vereceği cevabı hesaplayabilir miyiz? Bunun için sisteme ilişkin bazı varsayımlar (doğrusallık ve zamanla değişmezlik) yapılacak, bu özellikler kullanılarak konvolüsyon işlemi matematiksel olarak elde edilecek. Ardından konvolüsyonun matematiksel özellikleri tanımlanıp ispatlanacak, en sonda da konvolüsyonun pratikte nasıl hesaplandığı sürekli ve ayrık örneklerle gösterilecek.

## 2. LTI Sistem Tanımının Tekrarı

Hoca önce elimizdeki sistemin bir LTI (Linear Time Invariant, doğrusal ve zamanla değişmez) sistem olduğunu varsaydı (ekrandan, 00:20:00). Bir sistem, keyfi bir $x(t)$ girişini bir $y(t)$ çıkışına dönüştüren bir davranıştır:

$$y(t)=S\{x(t)\}$$

Blok diyagramda $x(t)$ bir $S$ kutusuna girer ve kutudan $y(t)$ çıkar.

### 2.1 Doğrusallık

Sisteme $x_1(t)$ uygulanınca $y_1(t)$, $x_2(t)$ uygulanınca $y_2(t)$ çıkıyor olsun. Sisteme bu iki sinyalin doğrusal bir birleşimi verildiğinde

$$S\{a\,x_1(t)+b\,x_2(t)\}=a\,y_1(t)+b\,y_2(t)$$

oluyorsa ($a$ ve $b$ sabit) sistem doğrusaldır. Hoca doğrusallığın iki parçası olduğunu hatırlattı:

- **Homojenlik:** Giriş bir $a$ katsayısıyla ölçeklenirse çıkış da aynı katsayıyla ölçeklenir.
- **Süperpozisyon:** Girişlerin toplamına karşılık çıkışların toplamı elde edilir.

Doğrusallık = homojenlik + süperpozisyon; ikisinin birden sağlanması gerekir.

### 2.2 Zamanla Değişmezlik

$x(t)$ girişi $y(t)$ çıkışını veriyorsa ve giriş $T$ kadar ötelendiğinde ($x(t-T)$) çıkış da aynı miktarda ötelenmiş olarak ($y(t-T)$) geliyorsa sistem zamanla değişmezdir. Yani sinyalin hangi anda uygulandığının bir önemi yoktur; sistemin davranışı aynıdır.

Hoca slayttaki bir şekil üzerinden zamanla değişmeyen bir sistemi gösterdi: Girişi ötelediğinde çıkış aynı miktarda ötelenmediği ve biçimi de değiştiği (bir şekilde çıkış negatife inip çıkarken diğerinde inmediği) için o sistem zamanla değişmez değildir. Zamanla değişmez bir sistemde impuls girişi ötelendiğinde çıkış da biçimini koruyarak aynı miktarda ötelenmelidir.

## 3. Birim İmpuls Cevabı

Hoca burada bir tanım yaptı (ekrandan, 00:25:00): Bir sisteme birim impuls sinyali $\delta(t)$ girdi olarak verildiğinde sistemin cevabı $h(t)$ olarak adlandırılır. $h(t)$'nin adı **birim impuls cevabıdır**.

Bu tanım herhangi bir sistem için yapılır; sistemin LTI olması gerekmez. Bundan sonra $h(t)$ gördüğümüzde sistemin birim impuls cevabının kastedildiğini anlamalıyız.

Şimdi sistem LTI ise ne olur? Zamanla değişmezlikten, sisteme ötelenmiş bir impuls verildiğinde ötelenmiş cevap çıkar:

$$\delta(t-T)\ \longrightarrow\ h(t-T)$$

Doğrusallıktan da ölçeklenmiş ve ötelenmiş bir impuls verildiğinde çıkış da aynı biçimde ölçeklenmiş ve ötelenmiş olur:

$$a\,\delta(t-T)\ \longrightarrow\ a\,h(t-T)$$

## 4. Delta Fonksiyonunun Özellikleri

Hoca delta fonksiyonunu hatırlattı: $\delta(t)$, $t=0$ anında sonsuz genliğe sahiptir ama çok dar bir alan kapladığı için tam çizilemez; altında kalan alan 1'dir. Bu fonksiyon yalnız sıfırda tanımlı değildir; bütün $t$'lerde tanımlıdır, yalnız $t\neq0$ için değeri sıfırdır.

Tahtaya yazılan özellikler (ekrandan, 00:35:00):

$$\int_{-\infty}^{\infty}\delta(t)\,dt=1,\qquad \int_{-\infty}^{\infty}\delta(t-T)\,dt=1$$

İkinci integralin 1 olmasının nedeni, $\delta(t-T)$'nin içini sıfır yapan değerin ($t=T$) integral aralığının içinde olmasıdır.

Bir fonksiyonun deltayla çarpımı:

$$x(t)\,\delta(t)=x(0)\,\delta(t),\qquad x(t)\,\delta(t-T)=x(T)\,\delta(t-T)$$

Mantık şudur: $\delta(t)$ yalnız $t=0$'da sıfırdan farklıdır; $x(t)$ ile çarpıldığında $x$'in diğer bütün noktalardaki değerleri sıfırla çarpılır ve katkı yapmaz. Geriye $x$'in sıfırdaki değeri, yani bir sabit kalır.

Buradan eleme (kaydırma) özelliği gelir:

$$\int_{-\infty}^{\infty}x(t)\,\delta(t)\,dt=x(0),\qquad \int_{-\infty}^{\infty}x(t)\,\delta(t-T)\,dt=x(T)$$

İntegralin içindeki çarpım yerine $x(T)\delta(t-T)$ yazılır, $x(T)$ sabit olduğu için dışarı alınır, geriye $\int\delta(t-T)dt=1$ kalır. Tahtada $x(0)$ için "$x$'in $t=0$'daki değeri" notu düşüldü.

## 5. Konvolüsyon İntegralinin Türetilmesi

### 5.1 Ara adım: iki impuls

Şimdi LTI özellikleriyle delta özellikleri birleştirilir. Önceki ölçekleme ifadesinde sabit $a$ yerine keyfi bir $x$ fonksiyonunun belli bir andaki değeri konur (ekrandan, 00:45:00):

$$x(T_1)\,\delta(t-T_1)\ \longrightarrow\ x(T_1)\,h(t-T_1)$$
$$x(T_2)\,\delta(t-T_2)\ \longrightarrow\ x(T_2)\,h(t-T_2)$$

Sistem doğrusal olduğu için bu iki girişin toplamı verilirse çıkış da toplam olur:

$$x(T_1)\delta(t-T_1)+x(T_2)\delta(t-T_2)\ \longrightarrow\ x(T_1)h(t-T_1)+x(T_2)h(t-T_2)$$

Hoca bu ara adımı derste sonradan ekleyerek açıkladı; bir $T_1$, bir $T_2$ için yapılan işlem, bütün $T_i$'ler için yapılınca toplam integrale dönüşür.

### 5.2 Bütün ötelemeler için

Bu işlem $-\infty$ ile $\infty$ arasındaki bütün $T_i$'ler için yapılınca giriş ve çıkış şöyle olur:

$$\int_{-\infty}^{\infty}x(T_i)\,\delta(t-T_i)\,dT_i\ \longrightarrow\ \boxed{\text{LTI}}\ \longrightarrow\ \int_{-\infty}^{\infty}x(T_i)\,h(t-T_i)\,dT_i$$

Girişteki integral ne anlama gelir? Eleme özelliğine göre her $T_i$ için $x$'in $T_i$'deki değeri alınır; bütün $T_i$'ler için bu değerler biriktirilince $x(t)$'nin kendisi elde edilir:

$$x(t)=\int_{-\infty}^{\infty}x(\tau)\,\delta(t-\tau)\,d\tau$$

> **Hocanın vurgusu:** Herhangi bir keyfi sinyal, ötelenmiş impulsların ağırlıklı toplamı olarak yazılabilir. Ağırlıklar, $x$'in o öteleme anındaki değerleri $x(\tau)$'dur.

### 5.3 Sonuç ve tanım

Tahtadaki sonuç (ekrandan, 00:50:00): Bir LTI sistemin birim impuls cevabı ($h$) biliniyorsa keyfi bir $x(t)$ sinyaline karşılık cevabı hesaplanabilir. Bu cevap $x$ ile $h$'nin konvolüsyonu olarak tanımlanır:

$$y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau=x(t)*h(t)$$

İntegral $\tau$ üzerinden alındığı için sonuçta $\tau$ kaybolur ve geriye $t$'ye bağlı bir fonksiyon kalır; bu yüzden sonuca $y(t)$ demek doğaldır. Konvolüsyon operatörü yıldız ($*$) ile gösterilir. Bu genel tanımda iki sinyal keyfidir; şimdilik "birinci terim" ve "ikinci terim" denir, çünkü $\tau$ değişkeninin hangisinde aynalandığı değişir. Değişme özelliği görülünce bu ayrımın anlamı kalmayacaktır.

Türetmede kullanılan iki şey:

- Delta fonksiyonunun öteleme (eleme) özelliği: $x(t)$'nin ötelenmiş deltalarla yazılabilmesi.
- LTI sistemin doğrusallık ve zamanla değişmezlik özellikleri: her ötelenmiş impulsun cevabının ötelenmiş $h$ olması ve sabit katsayıların dışarı alınabilmesi. İntegral toplama üzerine dağıldığı için her impuls için cevap ayrı yazılıp toplanabilir.

### 5.4 Slayttaki grafik yorum

Slaytta aynı düşünce grafikle gösterildi (ekrandan, 00:55:00). Satır satır:

| Giriş | Çıkış |
|---|---|
| $\delta(t)$ | $h(t)$ |
| $\delta(t-\tau)$ | $h(t-\tau)$ |
| $(x(\tau)d\tau)\,\delta(t-\tau)$ (sinyalden dar bir şerit) | $(x(\tau)d\tau)\,h(t-\tau)$ |
| $x(t)$ dar şeritlere bölünmüş | ölçeklenmiş ve ötelenmiş $h$'lerin toplamı $y(t)$ |
| $x(t)=\int_{-\infty}^{\infty}x(\tau)\delta(t-\tau)d\tau$ | $y(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)d\tau$ |

Sinyal sonsuz küçük aralıklara bölündüğünde her aralık, $x(\tau)$ ile ölçeklenmiş bir impulstur. Her impulsa karşılık sistem $x(\tau)$ ile ölçeklenmiş ve $\tau$ kadar ötelenmiş bir $h$ üretir. Bu cevapların süperpozisyonu (toplamı) $y(t)$'yi verir.

## 6. Frekans Uzayı ve Laplace Uzayı ile Bağlantı

Hoca slayttaki "Convolution Property and System Output" başlıklı şekil üzerinden ileride görülecek uzaylara değindi (ekrandan, 01:00:00). Sistem davranışı önce zaman uzayında incelenir, ama farklı uzaylarda da incelenebilir.

- **Fazör (frekans, $\omega$) uzayı:** Devre teorisinden hatırlanacağı gibi, sistemdeki tüm kaynaklar aynı açısal frekansta sinüzoidal ise (genlik ve faz farklı olabilir), geçici haller bittikten ve sistem kararlı hale geldikten sonraki davranış ortak frekansla değişir. Bu sürekli hal analizidir.
- **Laplace ($s$) uzayı:** $s$ genel bir karmaşık sayıdır (gerçel ve sanal kısmı vardır), $\omega$ ise saf sanal bir sayıya karşılık gelir. Laplace uzayı geçici ve sürekli hali birlikte inceler.

Slayttaki gösterimler:

$$x(t)\leftrightarrow X(\omega),\quad x(t)\leftrightarrow X(s),\quad h(t)\leftrightarrow H(\omega),\quad h(t)\leftrightarrow H(s)$$

$H(\omega)$ frekans cevabı, $H(s)$ transfer fonksiyonudur. $H(\omega)$'ya bakarak örneğin "sistem düşük frekansları koruyor, yüksek frekansları engelliyor" ya da "düşük frekansları az, yüksek frekansları çok geciktiriyor" gibi yorumlar yapılabilir.

En önemli özellik şudur: zaman uzayındaki konvolüsyon, frekans ve Laplace uzayında çarpmaya karşılık gelir:

$$Y(\omega)=H(\omega)X(\omega),\qquad Y(s)=H(s)X(s)$$
$$\mathcal{F}^{-1}\{X(\omega)H(\omega)\}=x(t)*h(t),\qquad \mathcal{L}^{-1}\{X(s)H(s)\}=x(t)*h(t)$$

Bunun bir sonucu, zaman uzayındaki diferansiyel denklemlerin bu uzaylarda sabit katsayılı doğrusal denklemlere dönüşmesidir.

> **Ders sonrası not:** Slaytta ikinci satır $y[n]=\mathcal{L}^{-1}\{H(s)X(s)\}$ diye yazılmış; Laplace dönüşümü sürekli zamanlı sinyaller içindir, doğrusu büyük olasılıkla $y(t)=\mathcal{L}^{-1}\{H(s)X(s)\}$ olmalıdır.

## 7. Nedensellik ve Konvolüsyon Sınırları

Genel LTI sistem için konvolüsyon sınırları $-\infty$ ile $\infty$'dur. Özel durumlarda sınırlar daralır:

- **Nedensel sistem:** Nedensel sistemin çıkışı yalnız geçmiş ve şimdiki değerlere bağlıdır, gelecek değerlere bağlı değildir. Bu durumda $\tau>t$ değerleri katkı yapmaz ve üst sınır $t$ olur:
  $$y(t)=\int_{-\infty}^{t}x(\tau)\,h(t-\tau)\,d\tau$$
- **Nedensel giriş:** Giriş $t<0$ için sıfırsa alt sınır sıfırdan başlar:
  $$y(t)=\int_{0}^{\infty}x(\tau)\,h(t-\tau)\,d\tau$$
- **Nedensel sistem ve nedensel giriş:** İki sınır birden daralır:
  $$y(t)=\int_{0}^{t}x(\tau)\,h(t-\tau)\,d\tau$$

Ayrık durumda da aynısı geçerlidir: nedensel sistemde toplamın üst sınırı $n$, nedensel girişte alt sınır $0$, ikisi birden olunca toplam $0$'dan $n$'e kadar alınır.

## 8. Konvolüsyonun Özellikleri

Aradan sonra hoca konvolüsyonun özelliklerini tanımlayıp ispatladı (ekrandan, 01:20:00). Önce tanımlar yeniden yazıldı:

$$x(t)*y(t)=\int_{-\infty}^{\infty}x(\tau)\,y(t-\tau)\,d\tau$$
$$x[n]*y[n]=\sum_{k=-\infty}^{\infty}x[k]\,y[n-k]$$

Ayrık tanım için ayrıca bir türetme yapılmadı; mantık birebir aynıdır. Bağımsız değişken $t$ yerine $n$, integral değişkeni $\tau$ yerine toplam indisi $k$ gelir.

### 8.1 Değişme özelliği

$$x(t)*y(t)=y(t)*x(t)$$

Tanımda sanki bir sıra varmış gibi görünür; değişme özelliği konvolüsyona hangi sırayla girildiğinin önemli olmadığını söyler. İspat için değişken dönüşümü yapılır:

$$s=t-\tau\ \Rightarrow\ \tau=t-s,\qquad -ds=d\tau$$

Sınırlar: $\tau\to\infty$ iken $s\to-\infty$; $\tau\to-\infty$ iken $s\to\infty$. Yerine koyunca:

$$x*y=\int_{\infty}^{-\infty}x(t-s)\,y(s)\,(-ds)=\int_{-\infty}^{\infty}y(s)\,x(t-s)\,ds$$

İntegralin başındaki eksi işareti sınırları ters çevirmek için kullanıldı. Son ifadede $s$ yerine $\tau$ yazılırsa, birinci terim $y$'nin kendisi, ikinci terim $x$'in aynalanmış ve ötelenmiş hali olur; bu da tanım gereği $y(t)*x(t)$'dir.

Ayrık durumda da $n-m=s$ dönüşümüyle aynı sonuç elde edilir.

### 8.2 Birleşme özelliği

$$\big(x(t)*y(t)\big)*z(t)=x(t)*\big(y(t)*z(t)\big)$$

Üç sinyal konvolüsyona girecekse önce hangi ikisinin işleme alındığının önemi yoktur. Tahtadaki işlem şöyle ilerledi (ekrandan, 01:30:00 ve 01:35:00): İç konvolüsyona $u(t)=\int x(\tau)y(t-\tau)d\tau$ denir. Değişme özelliğiyle

$$u*z=\int_{-\infty}^{\infty}z(\lambda)\,u(t-\lambda)\,d\lambda=\iint z(\lambda)\,x(\tau)\,y(t-\lambda-\tau)\,d\tau\,d\lambda$$

yazılır ($u$ içinde $t$ yerine $t-\lambda$ konur). Sonra $s=\lambda+\tau$ dönüşümü yapılır ($\lambda=s-\tau$, $d\lambda=ds$):

$$=\iint z(s-\tau)\,x(\tau)\,y(t-s)\,d\tau\,ds$$

İç integral $\int x(\tau)z(s-\tau)d\tau=(x*z)(s)$'dir; dış integral bunun $y$ ile konvolüsyonudur. Böylece $(x*y)*z=(x*z)*y$ bulundu. Hoca, değişme ve birleşme özellikleri birlikte kullanıldığında ilk sırada hangi sinyalin işleme girdiğinin önemi olmadığının gösterildiğini söyledi ve ispatın "biraz dolambaçlı" olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** İstenen biçim doğrudan da elde edilebilir. $(x*y)*z=\iint x(\tau)\,y(\lambda-\tau)\,z(t-\lambda)\,d\tau\,d\lambda$ ifadesinde $\mu=\lambda-\tau$ dönüşümü yapılırsa $\int x(\tau)\Big[\int y(\mu)\,z(t-\tau-\mu)\,d\mu\Big]d\tau$ olur. Köşeli parantez $(y*z)(t-\tau)$'dur, dolayısıyla sonuç $x*(y*z)$'dir.

Slayttaki sistem yorumu (ekrandan, 02:35:00): Birleşme ve değişme özellikleri birlikte, seri (kaskat) bağlı iki sistemin sırasının değiştirilebileceğini söyler. Ayrıca seri iki sistem, impuls cevabı $h_1*h_2$ olan tek bir sistem gibi düşünülebilir. Slaytta bunun teoride geçerli olduğu, pratikte fiziksel sorunların buna engel olabileceği uyarısı da vardı.

### 8.3 Dağılma özelliği

$$x(t)*\big(y(t)+z(t)\big)=x(t)*y(t)+x(t)*z(t)$$

Değişme özelliği kullanılarak toplam ilk terim yapılır:

$$x*(y+z)=\int_{-\infty}^{\infty}\big(y(\tau)+z(\tau)\big)\,x(t-\tau)\,d\tau=\int y(\tau)x(t-\tau)d\tau+\int z(\tau)x(t-\tau)d\tau$$

Birinci integral $y*x$, ikincisi $z*x$'tir; değişme özelliğiyle bunlar $x*y+x*z$ olur.

Sistem yorumu (slayt, ekrandan, 02:35:00): Paralel bağlı iki sistemin ($h_1[n]$ ve $h_2[n]$) çıkışlarını toplamak yerine impuls cevapları toplanıp tek bir $h_1[n]+h_2[n]$ sistemi kullanılabilir. Değişme özelliğiyle birlikte bu, karmaşık bir girişin basit girişlerin toplamına ayrılabileceğini söyler; slayttaki ifadeyle bu da "doğrusallıktan" başka bir şey değildir.

### 8.4 Türev özelliği

$$\frac{d}{dt}\big(x(t)*y(t)\big)=x'(t)*y(t)=x(t)*y'(t)$$

İspat: Fonksiyonların analitik olduğu varsayılırsa türev ve integral yer değiştirebilir.

$$\frac{d}{dt}\int_{-\infty}^{\infty}x(\tau)\,y(t-\tau)\,d\tau=\int_{-\infty}^{\infty}x(\tau)\,\frac{d}{dt}y(t-\tau)\,d\tau=\int_{-\infty}^{\infty}x(\tau)\,y'(t-\tau)\,d\tau$$

$x(\tau)$ $t$'ye bağlı değildir; $t$'ye bağlı tek terim $y(t-\tau)$'dur ve iç türevi 1'dir. Sonuç, $x$ ile $y'$'nün konvolüsyonudur. Değişme özelliğiyle başlangıç $\int y(\tau)x(t-\tau)d\tau$ alınırsa aynı yol $y*x'=x'*y$'yi verir. Hoca integral için de benzer bir özelliğin geçerli olduğunu, integral içeri dağıtılabildiği için aynı mantıkla yazılabileceğini söyledi ve ayrıca göstermedi.

## 9. Birim Basamak Cevabı

Birim impuls cevabına benzer bir tanım daha vardır (ekrandan, 01:45:00): Sisteme birim basamak fonksiyonu $u(t)$ girildiğinde çıkan cevaba **birim basamak cevabı** denir ve $s(t)$ ile gösterilir.

$$\delta(t)\to h(t),\qquad u(t)\to s(t)$$

Tahtada $\frac{du(t)}{dt}=\delta(t)$ ilişkisi yazıldı (ekrandan, 01:50:00). Türev özelliğinden hareketle basamak cevabından impuls cevabı bulunabilir. Ayrık sistemlerde $\delta[n]\to h[n]$ ve $u[n]\to s[n]$ olmak üzere

$$h[n]=s[n]-s[n-1]$$

yazılır; çünkü ayrık durumda türevin karşılığı fark denklemidir. Yani bir sistemin birim basamak cevabı biliniyorsa, birim impuls cevabı basamak cevabından ötelenmiş basamak cevabı çıkarılarak bulunur. Slaytta kaskat bağlı sistemlerde türev alma ile impuls cevabının yer değiştirmesinin de aynı sonucu verdiği, bunun değişme ve dağılma özelliklerinden geldiği gösterildi.

> **Ek bilgi (derste anlatılmadı):** Sürekli zamanda aynı ilişki $h(t)=\dfrac{ds(t)}{dt}$ biçimindedir. Çünkü $s=u*h$ ve türev özelliğinden $s'=u'*h=\delta*h=h$ olur.

## 10. Pratikte Konvolüsyon: Aynala ve Ötele

Hoca konvolüsyon formülünün pratikte ne anlama geldiğini adım adım açıkladı (ekrandan, 01:50:00):

$$x(t)*y(t)=\int_{-\infty}^{\infty}x(\tau)\,y(t-\tau)\,d\tau$$

Elimizde $x(t)$ ve $y(t)$ vardır; ama integral $\tau$ üzerinden alındığı için ana değişken $\tau$'dur ve bize $x(\tau)$ ile $y(t-\tau)$ lazımdır.

```text
x(t) --(t yerine tau)--> x(tau)

y(t) --(t yerine tau)--> y(tau) --(tau yerine -tau)--> y(-tau)   : y'yi aynala
     --(t kadar ötele)--> y(-tau + t) = y(t - tau)
```

- $x(\tau)$ için $t$ yerine $\tau$ yazmak yeterlidir.
- $y(t-\tau)$ için önce $t$ yerine $\tau$ yazılır ($y(\tau)$), sonra $\tau$ yerine $-\tau$ yazılarak sinyal dikey eksene göre aynalanır ($y(-\tau)$), en son pozitif bir $t$ miktarınca ötelenir ($y(-\tau+t)$).

Buradaki öteleme miktarı $t$, çıkışın bağımsız değişkenidir; hoca buna $s$ da diyebileceğimizi, o zaman çıkışın $s$'ye bağlı olacağını söyledi. Yani her farklı $t$ ötelemesi için bu çarpımın integrali çıkışın o andaki değerini verir.

> **Hocanın vurgusu:** Konvolüsyonda sinyallerden biri aynalanır, sonra eksi sonsuzdan artı sonsuza kadar bütün değerler için ötelenip diğer sinyalle tek tek işleme sokulur. Görüntü ya da sinyal filtrelemede ise aynalama yoktur; sinyal doğrudan ötelenerek gezdirilir. Konvolüsyonla filtreleme arasındaki temel fark budur.

Değişme özelliği sayesinde iki sinyalden hangisinin aynalanacağı seçilebilir. Pratik kural: hangisi daha kısa bir aralıkta tanımlıysa onu aynalamak ve ötelemek daha kolaydır; uzun aralıkta tanımlı bir fonksiyonu aynalayıp ötelemek pratik değildir.

## 11. Sürekli Zamanlı Örnek: İki Dikdörtgen Sinyal

Tahtadaki örnek (ekrandan, 01:55:00):

- $x(t)=2$, $0\le t\le 2$; diğer yerlerde 0.
- $h(t)=3$, $0\le t\le 1$; diğer yerlerde 0.
- İstenen: $y(t)=x(t)*h(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau$.

$h$ daha kısa aralıkta tanımlı olduğu için aynalanacak olan $h$'dir.

### 11.1 Aynalama ve öteleme

- $h(\tau)$: $h(t)$ ile aynı şekil, eksen $\tau$.
- $h(-\tau)$: $\tau=0$'a göre aynalanır; 3 genlikli dikdörtgen artık $[-1,0]$ aralığındadır.
- Örnek ötelemeler: $h(-10-\tau)$, 10 birim sola gider ve $[-11,-10]$ aralığında olur; $h(10-\tau)$, 10 birim sağa gider ve $[9,10]$ aralığında olur.
- Genel hal: $h(t-\tau)$, $\tau$ ekseninde $[t-1,\,t]$ aralığında 3 değerini alır.

$x(\tau)$ ise $x(t)$ ile aynıdır: $[0,2]$ aralığında 2.

### 11.2 Beş aralık

**1) $t<0$: örtüşme yok.** $h(t-\tau)$'nun sağ ucu $t$ sıfırdan küçük olduğu için $x(\tau)$ ile çakışan bir bölge yoktur (ekrandan, 02:05:00):

$$y(t)\Big|_{t<0}=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau=0$$

**2) $0<t<1$: soldan kısmi örtüşme.** Koşullar $t>0$ ve $t-1<0$'dır. Örtüşen bölge $[0,t]$ aralığıdır; $t$ 1'e yaklaştıkça örtüşme artar. Bu bölgede $x=2$, $h=3$:

$$y(t)\Big|_{0<t<1}=\int_{0}^{t}3\cdot2\,d\tau=6\tau\Big|_0^t=6t$$

**3) $1<t<2$: tam örtüşme.** Koşullar $t-1>0$ ve $t<2$; $h$ tamamen $x$'in içindedir (ekrandan, 02:10:00). Örtüşen bölge $[t-1,t]$'dir:

$$y(t)\Big|_{1<t<2}=\int_{t-1}^{t}2\cdot3\,d\tau=6t-6(t-1)=6$$

> **Ders sonrası not:** Tahtada bu aralığın integrali $6\tau\big|_1^2=12-6=6$ biçiminde, sınırlar 1 ve 2 alınarak yazıldı. Tam örtüşmede integral sınırları $h(t-\tau)$'nun tanım aralığı olan $t-1$ ve $t$'dir. Sonuç (6) aynı çıkar, çünkü örtüşme uzunluğu her zaman 1'dir; ama doğru yazım $6\tau\big|_{t-1}^{t}=6$'dır.

**4) $2<t<3$: sağdan kısmi örtüşme.** Koşullar $t>2$ ve $t-1<2$. Örtüşen bölge $[t-1,\,2]$'dir:

$$y(t)\Big|_{2<t<3}=\int_{t-1}^{2}2\cdot3\,d\tau=6\tau\Big|_{t-1}^{2}=12-(6t-6)=18-6t$$

Hoca önce işaret hatasıyla $6-6t$ yazdı, sonra "eksi eksi artı" diyerek $18-6t$ olarak düzeltti. Kontrol: $t=2$'de $18-12=6$ (önceki aralıkla süreklilik), $t=3$'te 0.

**5) $t>3$: örtüşme yok.** $t-1>2$ olduğu için $h$ sağdan $x$'in sınırını geçmiştir:

$$y(t)\Big|_{t>3}=0$$

### 11.3 Sonuç

Tahtadaki tablo (ekrandan, 02:15:00):

| $t$ aralığı | $t<0$ | $0<t<1$ | $1<t<2$ | $2<t<3$ | $t>3$ |
|---|---|---|---|---|---|
| $y(t)$ | $0$ | $6t$ | $6$ | $18-6t$ | $0$ |

Grafik: $t<0$ için sıfır; $t=0$'dan $t=1$'e kadar doğrusal olarak 0'dan 6'ya çıkar; 1 ile 2 arasında 6'da sabit kalır; 2'den 3'e doğrusal olarak 6'dan 0'a iner; sonra sıfır devam eder. Biçim bir yamuktur. Sonuç python ile sayısal integrasyonla birkaç $t$ değerinde doğrulandı.

> **Hocanın vurgusu:** Aralık sınırlarındaki süreklilik önemlidir; bunu kontrol ederek çıkış fonksiyonu çizilir. Örneğin $t=2$'de hem $6$ hem $18-6t$ ifadesi 6 vermelidir.

Hocanın adımları özetle: sinyallerden birinde yalnız değişken dönüşümü ($t\to\tau$), diğerinde aynalama yapılır; aynalanan sinyal bütün ötelemeler için gezdirilir; fonksiyonların tanım aralıklarına göre örtüşme yok, kısmi örtüşme ve tam örtüşme durumları için $t$ aralıkları belirlenir; her aralıkta integral hesaplanır.

## 12. Ayrık Konvolüsyon ve Ayrık Örnek

### 12.1 Ayrık konvolüsyonun mantığı

Son aradan sonra hoca slaytlar üzerinden ayrık durumu anlattı. Akış sürekli durumla aynıdır: LTI bir sisteme $\delta[n]$ girince $h[n]$ çıkıyorsa, ötelenmiş impulslara ötelenmiş cevaplar, sabitle çarpılmış girişe aynı sabitle çarpılmış çıkış karşılık gelir. Sabit yerine keyfi bir $x$'in $k$ indisindeki değeri konabilir ve bütün $k$'ler için toplanırsa, sol tarafta $x[n]$'in ötelenmiş impulsların $x[k]$ ile ağırlıklandırılmış toplamı olarak yazılışı, sağ tarafta da konvolüsyon toplamı çıkar:

$$x[n]=\sum_{k=-\infty}^{\infty}x[k]\,\delta[n-k],\qquad y[n]=\sum_{k=-\infty}^{\infty}x[k]\,h[n-k]$$

Değişme özelliğiyle

$$x[n]*y[n]=\sum_{m=-\infty}^{\infty}x[m]\,y[n-m]=\sum_{m=-\infty}^{\infty}y[m]\,x[n-m]$$

Pratikte yine bir sinyal $n=0$'a göre aynalanır (katlanır), sonra eksi sonsuzdan artı sonsuza kadar ötelenerek her öteleme adımında diğer sinyalle çarpılır ve çarpımlar toplanır.

> **Hocanın vurgusu:** Aynalama yapıldıktan sonraki ilk durum, ötelemenin sıfır olduğu ana karşılık gelir. Buna dikkat etmek gerekir.

### 12.2 Ayrık işaretlerin gösterimi

Tahtada ayrık işaretlerin yazımı gösterildi (ekrandan, 02:40:00). $x[n]$ işareti $n=0$'da 2, $n=1$'de 2, $n=2$'de 1, diğer yerlerde 0 olsun. Bu işaret

$$x[n]=[\underset{\uparrow}{2},2,1]$$

biçiminde yazılır. Ok, $n=0$'daki elemanı gösterir; sağa doğru $n$ artar, sola doğru azalır. Ok yerine $n=0$ elemanı kalın da yazılabilir. Hoca sınav kağıtlarında bu yazımla karşılaşılacağını söyledi.

### 12.3 Örnek

Slayttaki örnek (ekrandan, 02:45:00):

- $x[n]=[\underset{\uparrow}{2},2,1]$, yani $n=0,1,2$ için $2,2,1$.
- $h[n]=3$, $n=0,1,2,3,4$ için; diğer yerlerde 0 (beş örnekli dikdörtgen).

$x[n]$ daha az elemana sahip olduğu için aynalanan sinyal $x$'tir. $x[-i]$: sıfırdaki değer korunur, 1'deki değer $-1$'e, 2'deki değer $-2$'ye geçer. Sonra $x[n-i]$, $n$ pozitifken sağa ötelenir.

- $n<0$: $x[n-i]$ tamamen solda kalır, $h$ ile örtüşme yoktur, $y[n]=0$.
- $n=0$: yalnız $i=0$ çakışır: $y[0]=2\cdot3=6$.
- $n=1$: $i=0,1$ çakışır: $y[1]=2\cdot3+2\cdot3=12$.
- $n=2$: $i=0,1,2$ çakışır: $y[2]=1\cdot3+2\cdot3+2\cdot3=15$.
- $n=3$ ve $n=4$: üç eleman da $h$'nin içindedir: $y[3]=y[4]=15$.
- $n=5$: bir eleman dışarı taşar: $y[5]=2\cdot3+1\cdot3=9$.
- $n=6$: tek eleman çakışır: $y[6]=1\cdot3=3$.
- $n\ge7$: örtüşme yok, $y[n]=0$.

Sonuç:

$$y[n]=[\underset{\uparrow}{6},12,15,15,15,9,3]$$

Sonuç numpy ile doğrulandı. Hoca slaytta bazı indislerin yanlış yazıldığını ($n=4$, $n=5$, $n=6$ adımlarında) söyleyip bunları düzelterek anlattı; örneğin $n=6$ slaytında aynalanmış sinyalin başlığı $x[3-i]$, çarpımın başlığı $x[1-i]h[i]$ diye kalmıştı, doğrusu $x[6-i]$ ve $x[6-i]h[i]$'dir.

### 12.4 Sonucun yorumu

Zamanda (indiste) sınırlı iki sinyalin konvolüsyonu genellikle başta yükselen bir rampa, ortada bir plato ve sonda inen bir rampa biçiminde çıkar. Baştaki ve sondaki rampalar kabaca geçici haller, ortadaki düz plato ise sürekli hal gibi yorumlanabilir. Sürekli örnekteki yamuk biçim de aynı yapıyı gösterir.

## 13. İki Boyutlu Konvolüsyon ve Derin Öğrenme

### 13.1 İki boyutlu konvolüsyon

Konvolüsyon yalnız bir boyutlu sinyaller için değil, iki boyutlu sinyaller (görüntüler) için de geçerlidir. "Image Convolutions" slaytında (ekrandan, 02:50:00) $3\times3$ bir çekirdek bir giriş görüntüsü üzerinde gezdirilir:

$$K=\begin{bmatrix}0&-1&0\\-1&5&-1\\0&-1&0\end{bmatrix}$$

Çekirdeğin ortasında büyük pozitif bir değer, sağında, solunda, üstünde ve altında negatif değerler vardır. Hoca bu tür bir çekirdeğin girişteki ani geçişleri (kenar geçişlerini) belirlemek için kullanıldığını, bunun düşük seviyeli bir özellik olduğunu söyledi. Çekirdek simetrik olduğu için konvolüsyon ve filtreleme aynı sonucu verir.

> **Hocanın vurgusu:** Bir sinyal çift (simetrik) ise konvolüsyon ve filtreleme sonuçları aynıdır, çünkü aynalama sinyali değiştirmez.

> **Ek bilgi (derste anlatılmadı):** Ortası 5 olan bu çekirdek, birim (özdeşlik) çekirdeğiyle ortası 4 olan Laplace (kenar) çekirdeğinin toplamıdır; bu yüzden görüntü işlemede genellikle "keskinleştirme" çekirdeği olarak bilinir. Kenarları vurgular ama görüntünün kendisini de korur.

### 13.2 Evrişimli sinir ağları

Konvolüsyon derin öğrenme ağlarında konvolüsyon katmanları olarak kullanılır. Bu ağlar farklı boyutlarda filtreleri aşama aşama uygulayarak önce düşük seviyeli özellikleri, ilerledikçe daha yüksek seviyeli özellikleri çıkarır ve bu özellikler üzerinden bir anlam (sınıf) üretir. Slayttaki ağ yapısında:

- **Konvolüsyon katmanı:** İlk aşamada $5\times5$ konvolüsyon çekirdekleri uygulanır. Girişe her çekirdek uygulandığında ayrı bir iki boyutlu görüntü elde edilir.
- **Max pooling:** $2\times2$ bir pencere alır ve oradaki en büyük değeri çıktı olarak verir. Görüntü yatayda ve dikeyde yarıya iner, yani ara çıktılar dörtte birine düşer.
- **Tekrar konvolüsyon ve max pooling:** Ara görüntülere yeniden konvolüsyon uygulanır ve tekrar küçültülür.
- **Flatten:** Elde edilen bütün iki boyutlu görüntülerin pikselleri uç uca eklenerek tek boyutlu bir dizi elde edilir.
- **Tam bağlantılı (fully connected) katman:** Tek boyutlu diziden çıkış katmanına, gizli katman üzerinden her birime bağlantı yapılır; sınıflama bu katmanda yapılır.

Konvolüsyon, tam bağlantılı yapılara göre çok daha az sayıda katsayı kullanarak özellik çıkarmayı mümkün kılar. Hoca konvolüsyonun sonraki derslerde sıkça karşılaşılacak bir işlem olduğunu söyledi.

## Örnek Sorular

### Soru 1: Sürekli zamanlı konvolüsyon

(ekrandan, 01:55:00)

$x(t)=2$ ($0\le t\le2$, diğer yerlerde 0) ve $h(t)=3$ ($0\le t\le1$, diğer yerlerde 0) veriliyor. $y(t)=x(t)*h(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)d\tau$ ifadesini hesaplayıp çiziniz.

> **Çözüm (derste verildi):** Kısa olan $h$ aynalanır; $h(t-\tau)$, $[t-1,t]$ aralığında 3'tür.
> - $t<0$: $y=0$.
> - $0<t<1$: $y=\int_0^t 6\,d\tau=6t$.
> - $1<t<2$: $y=\int_{t-1}^{t}6\,d\tau=6$.
> - $2<t<3$: $y=\int_{t-1}^{2}6\,d\tau=18-6t$.
> - $t>3$: $y=0$.
>
> Grafik: 0'dan 1'e 6'ya çıkan rampa, 1 ile 2 arasında 6'da plato, 2'den 3'e sıfıra inen rampa (yamuk).

### Soru 2: Ayrık zamanlı konvolüsyon

(ekrandan, 02:45:00)

$x[n]=[\underset{\uparrow}{2},2,1]$ ve $n=0,\dots,4$ için $h[n]=3$ (diğer yerlerde 0) veriliyor. $y[n]=x[n]*h[n]$'yi aynala-ötele yöntemiyle bulunuz.

> **Çözüm (derste verildi):** Daha az elemanlı $x$ aynalanır ve ötelenir. $y[n]=0$ ($n<0$), $y[0]=6$, $y[1]=12$, $y[2]=y[3]=y[4]=15$, $y[5]=9$, $y[6]=3$, $n\ge7$ için 0. Yani $y[n]=[\underset{\uparrow}{6},12,15,15,15,9,3]$.

### Soru 3: Görüntü konvolüsyonunda bir çıkış pikseli

(ekrandan, 02:50:00)

Slaytta $3\times3$ çekirdek $K=\begin{bmatrix}0&-1&0\\-1&5&-1\\0&-1&0\end{bmatrix}$ ile giriş görüntüsünün $\begin{bmatrix}7&6&5\\7&6&5\\6&4&3\end{bmatrix}$ penceresi eleman eleman çarpılıp toplanıyor. Çıkış pikseli kaçtır?

> **Çözüm (slaytta gösterildi, derste sözlü hesaplanmadı):** $0\cdot7-1\cdot6+0\cdot5-1\cdot7+5\cdot6-1\cdot5+0\cdot6-1\cdot4+0\cdot3=-6-7+30-5-4=8$. Python ile doğrulandı.

## Dersin Toparlaması

Bu derste konvolüsyonun matematiksel tanımı adım adım türetildi. Delta fonksiyonunun eleme özelliği sayesinde keyfi bir sinyal ötelenmiş impulsların ağırlıklı toplamı olarak yazılabildi; LTI sistemin doğrusallık ve zamanla değişmezlik özellikleri sayesinde de her impulsun cevabı ölçeklenmiş ve ötelenmiş birim impuls cevabı oldu. Bu iki fikir birleşince çıkış $y(t)=\int x(\tau)h(t-\tau)d\tau=x(t)*h(t)$ biçiminde elde edildi; ayrık karşılığı $y[n]=\sum_k x[k]h[n-k]$'dır. Nedensel sistem ve nedensel girişte integral sınırlarının nasıl daraldığı, konvolüsyonun değişme, birleşme, dağılma ve türev özellikleri ile bunların seri ve paralel bağlı sistemler için anlamı ispatlarıyla görüldü; birim basamak cevabı ile birim impuls cevabı arasındaki ilişki kuruldu.

Pratik tarafta konvolüsyonun "aynala ve ötele" işlemi olduğu, filtrelemeden farkının aynalama olduğu vurgulandı; sürekli iki dikdörtgen sinyalin konvolüsyonu beş aralıkta hesaplanıp yamuk biçimli sonuç bulundu, ayrık örnekte de rampa-plato-rampa yapısı görüldü. Son olarak iki boyutlu konvolüsyon ve evrişimli sinir ağlarındaki kullanımına değinildi. Hoca konvolüsyonu türev ve integral gibi temel bir araç olarak tanımladı ve ilerideki derslerde frekans ve Laplace uzayına geçişlerle birlikte konvolüsyonun zamanda konvolüsyon, dönüşüm uzayında çarpım özelliğinin genişletileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
