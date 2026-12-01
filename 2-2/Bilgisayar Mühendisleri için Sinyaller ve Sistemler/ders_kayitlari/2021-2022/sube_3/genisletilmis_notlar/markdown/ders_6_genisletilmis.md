# Ders 6 Genişletilmiş Notu: Konvolüsyon Örnekleri ve Diferansiyel Denklemlerle Sistem Modelleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sürekli Zamanlı Konvolüsyonun Tekrarı
- 2. Kaydırılmış Sinyalin Kenarlarını Belirleme
- 3. Örnek: İki Dikdörtgenin Konvolüsyonu ve Bölge Analizi
- 4. Ayrık Zamanlı Konvolüsyon: Konvolüsyon Toplamı
- 5. Dürtülerle Konvolüsyon ve Özellikleri
- 6. İki Boyutlu Konvolüsyon ve CNN
- 7. Örnek: Dikdörtgen ile Üçgenin Konvolüsyonu
- 8. Örnek: Ayrık Zamanda Analitik ve Grafiksel Yöntem
- 9. Fiziksel Sistemler ve Diferansiyel Denklemler
- 10. Doğrusal Diferansiyel Denklemler ve Sıfır Giriş Yanıtı
- 11. Kararlılık, Salınım ve Tacoma Köprüsü
- Örnek Sorular

## 1. Sürekli Zamanlı Konvolüsyonun Tekrarı

Ders, önceki haftanın konusu olan konvolüsyonun tekrarıyla başladı. Sistemler her zaman bir $x(t)$ girişi ve bir $y(t)$ çıkışı olan bir kutu olarak modelleniyordu; kutunun içinde sistemin dürtü yanıtı $h(t)$ vardır (ekrandan, 00:10:00). $x(t)$ ve $h(t)$ verildiğinde çıkış konvolüsyonla bulunur:

$$
y(t)=x(t)*h(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau .
$$

Konvolüsyonun değişme özelliği nedeniyle $x*h=h*x$'tir. Bu yüzden aynı çıkış

$$
y(t)=h(t)*x(t)=\int_{-\infty}^{\infty}h(\tau)\,x(t-\tau)\,d\tau
$$

ile de hesaplanabilir; iki yol da aynı sonucu verir (ekrandan, 00:15:00).

Hoca formülü yorumlarken integral içindeki ilk terimin ($x(\tau)$) $t$'ye bağlı olmadığını, bu yüzden **sabit** kaldığını; ikinci terimin ($h(t-\tau)$) ise $t$ değiştikçe eksen üzerinde dolaşan **gezici** sinyal olduğunu vurguladı. İkinci formda roller değişir: $h(\tau)$ sabit kalır, $x(t-\tau)$ gezer.

Grafiksel çözümün adımları şöyle özetlendi:

- Adım 1: $x(\tau)$ ve $h(\tau)$'yu çiz. Bunun için fonksiyonlarda $t$ yerine $\tau$ yazmak yeterlidir; şekil değişmez, yalnız eksenin adı değişir.
- Adım 2: $h(-\tau)$'yu bul, yani $h$'yi $\tau=0$ eksenine göre aynala.
- Adım 3: $h(t-\tau)$'yu bul, yani aynalanmış sinyali $t$ kadar kaydır.
- Adım 4: Örtüşme bölgelerini belirle.
- Adım 5: Her bölgede $x(\tau)h(t-\tau)$ çarpımını oluştur ve integralini al; çarpımın altında kalan alan $y(t)$'nin o bölgedeki değeridir.

Slaytta bölgelerle ilgili şu ipuçları da vardı (ekrandan, 00:20:00): bölgeler arasında boşluk kalmamalı; $<$ ile $\le$ ayrımına takılmaya gerek yok. Her bölgede integral sınırları $x(\tau)$ ve $h(t-\tau)$'nun kenarlarının yerine göre bulunur ve genelde $t$'ye bağlıdır; bulunan sonuç yalnız o bölgenin $t$ aralığında geçerlidir, çıkışın bir "zaman kesiti" gibi düşünülür.

## 2. Kaydırılmış Sinyalin Kenarlarını Belirleme

Hoca önce çok basit bir $h(t)$ ile $h(t)$'den $h(t-\tau)$'ya geçişi gösterdi: $h(t)$, $0\le t\le1$ aralığında sabit bir darbe (ekrandan, 00:15:00).

- $h(\tau)$: $t$ yerine $\tau$ yazılır, fonksiyon hiç değişmez.
- $h(-\tau)$: $\tau$ eksenine göre aynalanır; darbe $[-1,0]$ aralığına düşer.
- $h(t-\tau)$: $h(-\tau)$ aslında $h(0-\tau)$'dur, yani $t=0$ için çizilmiş hâlidir. Sağ kenar $t=0$ noktasında olduğu için genel durumda sağ kenara $t$, sol kenara $t-1$ denir. $t$ negatifse sinyal sola, pozitifse sağa kayar.

> **Hocanın vurgusu:** Kaydırılmış sinyalin kenarlarını doğru adlandırmak bu soruları çözerken en önemli adımdır. Bu yapı oturursa sonrası çok kolaylaşır: birinci sinyal hep sabit kalır, ikincisi soldan sağa kayarak karşılıklı çarpımlara bakılır.

Hangi sinyalin aynalanacağı da seçilebilir: değişme özelliği sayesinde $x$ de aynalanabilir. Hoca, **kısa olan** sinyali gezici sinyal olarak kullanmanın daha mantıklı olduğunu söyledi.

**Soru:** Aynalanmış sinyalin sağ kenarına hep $t$ mi denir, yoksa sinyalin genişliğine ya da konumuna göre değişir mi?

**Cevap:** Sinyalin nereden başladığına bağlıdır. $h(t)$ tam sıfırdan başladığı için aynalansa bile sıfır noktasında değer taşır; bu yüzden o kenara $t$ denir. Örneğin $h(t)$ $1\le t\le2$ aralığında 1 değerindeyse $h(\tau)$ aynı aralıktadır, $h(-\tau)$ ise $-2\le\tau\le-1$ aralığına düşer ve genliği yine 1'dir. Bu durumda $h(t-\tau)$'nun kenarları $t-2$ (sol) ve $t-1$ (sağ) olur. Ancak bu şekilde sinyaldeki gecikme doğru gösterilebilir.

## 3. Örnek: İki Dikdörtgenin Konvolüsyonu ve Bölge Analizi

Önceki haftanın örneğine dönüldü (ekrandan, 00:30:00):

$$
x(t)=\begin{cases}2, & 0\le t\le 2\\ 0, & \text{diğer}\end{cases}
\qquad
h(t)=\begin{cases}3, & 0\le t\le 1\\ 0, & \text{diğer}\end{cases}
$$

Kısa olan sinyal $h$ olduğu için (süresi 1 saniye) $h$ aynalandı; yani $y(t)=\int x(\tau)h(t-\tau)\,d\tau$ formu kullanıldı. $h(t-\tau)$, $[t-1,\,t]$ aralığında genliği 3 olan bir darbedir.

### 3.1 Bölge I: $t<0$

$h(t-\tau)$'nun sağ kenarı $t$ henüz sıfıra gelmemiştir. $x(\tau)$ bu aralıkta sıfır olduğundan çarpım her yerde sıfırdır; buna **örtüşme yok** (no overlap) denir:

$$
y(t)=\int_{-\infty}^{\infty}0\,d\tau=0,\qquad t<0 .
$$

Slaytta belirtildiği gibi integrand sıfırken sınırların bir önemi yoktur.

### 3.2 Bölge II: $0\le t\le1$

Sağ kenar $t$ sıfırı geçmiş, sol kenar $t-1$ henüz sıfırın solundadır: **kısmi örtüşme**. İki sinyalin aynı anda sıfırdan farklı olduğu aralık $[0,t]$'dir; burada çarpım $2\cdot3=6$'dır:

$$
y(t)=\int_{0}^{t}6\,d\tau=6t,\qquad 0\le t\le1 .
$$

Bu, genliği 6 ve genişliği $t$ olan bir dikdörtgenin alanıdır; basit fonksiyonlarda alan doğrudan geometriyle de hesaplanabilir.

### 3.3 Bölge III: $1\le t\le2$

Sol kenar $t-1$ sıfıra ulaştığında ($t=1$) **tam örtüşme** başlar ve sağ kenar $t$, $x$'in bitiş noktası 2'ye gelene kadar sürer. Çarpım, genişliği 1 olan ve yüksekliği 6 olan bir dikdörtgendir:

$$
y(t)=6,\qquad 1\le t\le2 .
$$

### 3.4 Bölge IV: $2\le t\le3$

Gezici sinyal $x$'in dışına çıkmaya başlar; "yarısı içeride, yarısı dışarıda" durumu. Örtüşme aralığı $[t-1,\,2]$'dir:

$$
y(t)=\int_{t-1}^{2}6\,d\tau=6\big(2-(t-1)\big)=6(3-t)=-6t+18,\qquad 2\le t\le3 .
$$

Aynı sonuç dikdörtgen alanından da bulunur: yükseklik $6$ × genişlik $2-(t-1)$.

### 3.5 Bölge V: $t>3$

Sol kenar $t-1$ de 2'yi geçtiği için örtüşme kalmaz, $y(t)=0$.

Sonuç olarak:

$$
y(t)=\begin{cases}0, & t<0\\ 6t, & 0\le t\le1\\ 6, & 1\le t\le2\\ -6t+18, & 2\le t\le3\\ 0, & t>3\end{cases}
$$

Çıkış grafiği bir yamuktur: 0'dan 1'e doğrusal yükselir, 1 ile 2 arasında 6'da sabit kalır, 2'den 3'e doğrusal iner.

> **Hocanın vurgusu:** Verilen giriş ve dürtü yanıtı belirli bir anda başlayıp belirli bir anda bitiyorsa büyük olasılıkla toplam beş bölge vardır: iki örtüşmeyen, iki kısmi örtüşen ve bir tam örtüşen bölge. Bunu akılda tutmak, her soruda bölgeleri baştan yorumlama zahmetini ortadan kaldırır.

Bölge sınırları her zaman sinyallerin kenarlarından seçilir: ilk çakışma $t=0$'da başlar; $t-1=0$, yani $t=1$ olduğunda tam çakışma başlar; $t=2$'de tam çakışma biter.

## 4. Ayrık Zamanlı Konvolüsyon: Konvolüsyon Toplamı

Sürekli zamanda çıkış bir alan (integral) olarak bulunuyordu. Ayrık zamanda değerler birbirinden ayrık olduğu için integralin yerini toplam alır ve çıkış köşeli parantezle $y[n]$ diye yazılır:

$$
y[n]=\sum_{i=-\infty}^{\infty}x[i]\,h[n-i]=\sum_{i=-\infty}^{\infty}h[i]\,x[n-i].
$$

Sürekli zamandaki ifadeye **konvolüsyon integrali** (convolution integral), ayrık zamandakine **konvolüsyon toplamı** (convolution sum) denir. İzlenecek yol aynıdır (ekrandan, 00:40:00):

- Adım 1: İki sinyali $i$'nin fonksiyonu olarak yaz: $x[i]$ ve $h[i]$.
- Adım 2: Birini aynala; örneğin $h[-i]$ (kitap buna "fold" diyor). Değişme özelliği sayesinde $x[i]$ ya da $h[i]$'den biri aynalanabilir, sonuç aynıdır.
- Adım 3: İlgilenilen her $n$ için $n$ kadar kaydır ($n$ pozitifse sağa kayma).
- Adım 4: Karşılıklı elemanları çarp ve topla; bu sayı $y[n]$'dir.

Sürekli zamandaki alan hesabının yerini burada daha az yorucu bir toplama alır.

### 4.1 Slayt örneği

Slayttaki örnekte (ekrandan, 00:45:00) $h[i]=3$, $i=0,1,2,3,4$ (beş örnek) ve $x[0]=2$, $x[1]=2$, $x[2]=1$ verilmişti. Hangisinin kaydırılacağı sorulduğunda bir öğrenci $x$'i önerdi; $x$ üç değer taşıdığı için daha kısadır. Bu yüzden ikinci form kullanıldı:

$$
y[n]=\sum_{i=-\infty}^{\infty}h[i]\,x[n-i],
$$

$h$ sabit tutuldu, $x$ aynalanarak gezdirildi. $x[-i]$ çiziminde $i=0$'da 2, $i=-1$'de 2, $i=-2$'de 1 vardır.

**Analitik bakış ($n=0$).** $n=0$ kaymanın olmadığı durumdur ve toplam açılırsa

$$
y[0]=\dots+h[-3]x[3]+h[-2]x[2]+h[-1]x[1]+h[0]x[0]+h[1]x[-1]+\dots
$$

elde edilir. $h[-3]$, $h[-2]$, $h[-1]$ sıfırdır; $x[-1]$ de sıfırdır ($h[1]=3$ olsa bile). Geriye yalnız $h[0]x[0]=3\cdot2=6$ kalır: $y[0]=6$. Hoca, burada $x[-1]$'in "$-i$" ile karıştırılmaması gerektiğini, sorulanın doğrudan $x$ dizisinin $-1$ indisindeki değer olduğunu belirtti.

**Grafiksel çözüm.** Aynı sonuç kaydırarak da bulunur:

- $n<0$: $x[n-i]$ sola kaymıştır, hiçbir eleman çakışmaz, $y[n]=0$.
- $n=0$: yalnız $i=0$ çakışır, $y[0]=2\cdot3=6$.
- $n=1$: iki eleman çakışır, $y[1]=2\cdot3+2\cdot3=12$.
- $n=2$: üç eleman çakışır, $y[2]=2\cdot3+2\cdot3+1\cdot3=15$.
- $n=3,4$: tam çakışma sürer, $y[3]=y[4]=15$.
- $n=5$: iki eleman çakışır, $y[5]=9$; $n=6$: bir eleman, $y[6]=3$; $n\ge7$ için sıfır.

$$
y[n]=\{\underline{6},\,12,\,15,\,15,\,15,\,9,\,3\}\quad(n=0,\dots,6).
$$

(Altı çizili değer $n=0$'dır.) Sonuç `numpy.convolve` ile doğrulandı.

## 5. Dürtülerle Konvolüsyon ve Özellikleri

### 5.1 İki dürtünün konvolüsyonu

Daha basit bir yapı soruldu (ekrandan, 01:00:00): $h[n]=\delta[n]$, $x[n]=\delta[n-4]$ ise $x[n]*h[n]$ nedir? Dürtülerin özellikleri hiç bilinmiyormuş gibi adımlar izlendi:

- $x[i]$: $i=4$'te genliği 1 olan tek bir dürtü.
- $h[i]$: $i=0$'da genliği 1 olan dürtü; aynalanmış hâli $h[-i]=h[0-i]$ yine $i=0$'dadır ($n=0$ durumu).
- $y[n]=\sum_i x[i]\,h[n-i]$.
- $y[0]=\sum_i x[i]h[-i]=0$: dürtüler farklı noktalarda olduğu için çarpım sıfırdır.
- $y[1]=\sum_i x[i]h[1-i]=0$: $h$ bir sağa kaydı, yine çakışma yok.
- $y[4]=\sum_i x[i]h[4-i]=1$: $h$ dört sağa kayınca iki dürtü üst üste gelir.

Sonuç $y[n]=\delta[n-4]$'tür. İki dürtü kaydırılıp çarpıldığında yalnız tek bir noktada kesişebilir; bu yüzden **iki dürtünün konvolüsyonu yine tek bir dürtüdür**.

### 5.2 Özdeşlik ve kaydırma özellikleri

Değişme özelliğinden $\delta[n-4]*\delta[n]=\delta[n]*\delta[n-4]$'tür (ekrandan, 01:05:00). Bunu sistem açısından anlamak için $y[n]=x[n]$ sistemi ele alındı: girişi neyse çıkışı odur. Dürtü yanıtını bulmak için $x[n]$ yerine $\delta[n]$ yazılır, $h[n]=\delta[n]$ bulunur. Buradan şu kurallar çıkarıldı:

- **Birinci özellik:** $x[n]*\delta[n]=x[n]$. Dürtü yanıtı $\delta[n]$ olan sistem hiçbir şey yapmadan girişi çıkışa verir.
- **İkinci özellik:** kaydırılmış dürtüyle konvolüsyon, diğer sinyalde $n$ yerine $n-n_0$ yazmak gibidir. Örneğin $\delta[n]*\delta[n-2]=\delta[n-2]$ ve $\delta[n-2]*\delta[n-4]=\delta[n-6]$; kaymalar toplanır.
- **Üçüncü özellik:** $x[n]*\delta[n-5]=x[n-5]$. Bir öğrenci de bunu doğru söyledi.

Üçüncü özelliğin sezgisi şudur: her $x[n]$ sinyali dürtülerden oluşur. Her dürtünün 5 birim kayması, $x$'in bütün olarak 5 birim kayması demektir.

> **Hocanın vurgusu:** Bu özellikler "çok çok hayati". Aynala, kaydır, çarp işlemleriyle uğraşmak yerine artık bu sonuçları otomatik olarak kullanmak gerekiyor.

## 6. İki Boyutlu Konvolüsyon ve CNN

Ses ya da oda sıcaklığının zamana göre değişimi tek boyutlu sinyallerdir. Görüntü gibi iki eksene göre değişen sinyallerde de konvolüsyon benzer şekilde yapılır (ekrandan, 01:20:00). Slaytta $3\times3$ bir çekirdek

$$
\begin{bmatrix}0&-1&0\\-1&5&-1\\0&-1&0\end{bmatrix}
$$

bir giriş görüntüsü üzerinde gösterildi. Çekirdek görüntü üzerinde soldan sağa kaydırılır, satır bitince bir aşağı inip yeniden soldan sağa kayar; her konumda karşılıklı değerler çarpılıp toplanarak çıkış görüntüsünün bir pikseli bulunur.

Hoca, derin öğrenmede kullanılan **konvolüsyonel sinir ağlarının** (CNN) içinde art arda konvolüsyon ve başka işlemler bulunduğunu, "derin" adının bu çoklu konvolüsyon yapısından geldiğini anlattı. El ile yazılmış bir "2" rakamının bu yapıyla "2" sınıfına atanması örnek verildi. Ayrıntılar yapay zekâ derslerinin konusudur; bu kısım konvolüsyonun gerçek hayattaki önemini göstermek için anlatıldı.

## 7. Örnek: Dikdörtgen ile Üçgenin Konvolüsyonu

Aradan sonra iki örnek daha çözüldü. İlki bir sürekli zaman sorusuydu (ekrandan, 01:30:00): giriş $x(t)$ ve sistemin dürtü yanıtı $h(t)$ verildiğine göre çıkışı hesaplayın.

$$
x(t)=\begin{cases}2, & -1\le t\le 1\\ 0, & \text{diğer}\end{cases}
\qquad
h(t)=\begin{cases}-2t+2, & 0\le t\le 1\\ 0, & \text{diğer}\end{cases}
$$

$h(t)$, $t=0$'da 2 değerinden başlayıp $t=1$'de sıfıra inen bir üçgendir. Doğru denklemi, iki noktası bilinen doğrunun denkleminden kurulabilir; $t=0$ koyunca $h(0)=2$ elde edilir.

> **Ders sonrası not:** Ekrandaki çözüm metninde $h(t)=-2t+2$ için aralık "$0<t<2$" diye yazılmış. Şekilde ve tahtada üçgen $t=1$'de bitiyor; doğru aralık $0\le t\le1$'dir (ekrandan, 01:35:00).

### 7.1 Bölgeleri belirleme

Önce hoca "kaç bölge olur?" diye sordu; bir öğrenci 5 dedi. İki sinyal de belirli bir anda başlayıp bittiği için ($x$: $-1$ ile $1$; $h$: $0$ ile $1$) yine beş bölge vardır.

$x(\tau)$, $[-1,1]$'de 2 değerindedir. $h(-\tau)$ aynalanmış üçgendir: $\tau=0$'da 2, $\tau=-1$'de 0. Kaydırılmış $h(t-\tau)$, $[t-1,\,t]$ aralığında, tepesi sağ kenarda ($\tau=t$) olan yükselen bir üçgendir (ekrandan, 01:40:00):

$$
h(t-\tau)=-2(t-\tau)+2=2(1-t+\tau),\qquad t-1\le\tau\le t .
$$

- $t<-1$: sağ kenar $t$, $-1$'in solundadır; örtüşme yok, $y=0$.
- $-1\le t\le0$: kısmi örtüşme. Bir öğrenci üst sınır için 0 dedi; bunu doğrulamak için $h(0-\tau)$ çizildi: $t=0$'da üçgenin tamamı $x$'in içine girer, yani tam örtüşme tam $t=0$'da başlar.
- $0\le t\le1$: tam örtüşme. $h(1-\tau)$ çizilince ($t=1$'de sol kenar 0'a, sağ kenar 1'e gelir) üçgenin $t=1$'e kadar tamamen içeride kaldığı görüldü.
- $1\le t\le2$: kısmi örtüşme.
- $t>2$: örtüşme yok, $y=0$.

### 7.2 Bölge $-1\le t\le0$

Örtüşme aralığı $[-1,\,t]$'dir. $x(\tau)=2$ olduğu için:

$$
y(t)=\int_{-1}^{t}2\cdot2(1-t+\tau)\,d\tau=4\int_{-1}^{t}(1-t+\tau)\,d\tau=2(1-t^2),\qquad -1\le t\le0 .
$$

Ara adım (ara adım eklendi): $u=t-\tau$ değişkeniyle $4\int_{0}^{t+1}(1-u)\,du=4\big[(t+1)-\tfrac{(t+1)^2}{2}\big]=2(t+1)(1-t)=2(1-t^2)$.

Hoca, "şimdiye kadar alanları geometriden buluyorduk, integral nereden çıktı?" sorusunu da yanıtladı: bu alan da geometriden bulunabilir. Çarpımın tepe değeri $2\cdot2=4$'tür ve oluşan şekil bir yamuktur; yamuk alanı (taban toplamı çarpı yükseklik bölü 2) aynı sonucu verir. Ama integralle çözmeyi öğrenmek, fonksiyon ne olursa olsun sonuca gitmeyi sağlar.

### 7.3 Bölge $0\le t\le1$

Üçgen tamamen $x(\tau)$'nun içindedir (ekrandan, 01:45:00). Çarpım $x(\tau)h(t-\tau)$, tabanı $[t-1,t]$ (genişlik 1) ve tepe değeri $2\cdot2=4$ olan bir üçgendir:

$$
y(t)=\frac{1\cdot4}{2}=2,\qquad 0\le t\le1 .
$$

**Soru:** $0$–$1$ aralığında üçgenin alanı $1\cdot2/2=1$ değil mi?

**Cevap:** O değer $\int_{-\infty}^{\infty}h(t-\tau)\,d\tau$ sorulsaydı doğru olurdu; o zaman yalnız $h$ üçgeninin alanı hesaplanırdı (ekrandan, 01:50:00). Konvolüsyon ise $\int x(\tau)h(t-\tau)\,d\tau$'dur: iki fonksiyon eleman eleman çarpılır ve **çarpımın** alanı alınır. $x(\tau)=2$ ile çarpılınca üçgenin tepesi 4 olur ve alan 2 çıkar.

### 7.4 Kalan bölge

Hoca zaman darlığı nedeniyle $1\le t\le2$ bölgesini ayrıntılı çözmeden geçti ve hazır çözümdeki son sonucu gösterdi: $t<-1$ için 0, $-1\le t\le0$ için $2(1-t^2)$, $0\le t\le1$ için 2 ve devamı.

> **Ek bilgi (derste anlatılmadı):** Aynı yöntemle $1\le t\le2$ için örtüşme $[t-1,\,1]$ olur ve $y(t)=4\int_{t-1}^{1}(1-t+\tau)\,d\tau=2(2-t)^2$ bulunur; $t>2$ için $y=0$'dır. Bu sonuç ajan tarafından hesaplanıp sayısal konvolüsyonla kontrol edildi.

## 8. Örnek: Ayrık Zamanda Analitik ve Grafiksel Yöntem

Son konvolüsyon sorusu bir kitap sorusuydu (ekrandan, 01:55:00): "$y[n]=x[n]*h[n]$'yi (a) analitik teknikle, (b) grafiksel yöntemle hesaplayın." Şekilde $x[n]$, $n=0,1,2,3$'te 1; $h[n]$, $n=0,1,2$'de 1 değerindedir. Hoca soruyu birlikte çözmek için cevapları göstermeden ilerledi.

### 8.1 Dürtülerin toplamı olarak yazma

Her dürtü için kaydırma miktarıyla birlikte bir terim yazılır:

$$
x[n]=\delta[n]+\delta[n-1]+\delta[n-2]+\delta[n-3],\qquad h[n]=\delta[n]+\delta[n-1]+\delta[n-2].
$$

### 8.2 Analitik yöntem

$h[n]$ yerine kendi ifadesi yazılır ve konvolüsyonun toplama üzerine dağılması kullanılır:

$$
y[n]=x[n]*\big(\delta[n]+\delta[n-1]+\delta[n-2]\big)=x[n]*\delta[n]+x[n]*\delta[n-1]+x[n]*\delta[n-2].
$$

Önceki kurallarla (dürtüyle konvolüsyon sinyalin aynısını, kaydırılmış dürtüyle konvolüsyon kaydırılmış hâlini verir):

$$
y[n]=x[n]+x[n-1]+x[n-2].
$$

> **Ders sonrası not:** Tahtada bu satır "$x[n]+x[n-2]+x[n-2]$" diye yazılmış (ekrandan, 01:55:00); anlatımda ve doğrusunda ikinci terim $x[n-1]$'dir.

Her terim açılırsa:

- $x[n]=\delta[n]+\delta[n-1]+\delta[n-2]+\delta[n-3]$
- $x[n-1]=\delta[n-1]+\delta[n-2]+\delta[n-3]+\delta[n-4]$
- $x[n-2]=\delta[n-2]+\delta[n-3]+\delta[n-4]+\delta[n-5]$

Aynı dürtüler gruplanıp sayılır: $\delta[n]$'den 1, $\delta[n-1]$'den 2, $\delta[n-2]$ ve $\delta[n-3]$'ten 3'er, $\delta[n-4]$'ten 2, $\delta[n-5]$'ten 1 tane vardır:

$$
y[n]=\delta[n]+2\delta[n-1]+3\delta[n-2]+3\delta[n-3]+2\delta[n-4]+\delta[n-5].
$$

Hoca bunu "konvolüsyonu konvolüsyon yapmadan hesaplamak" diye niteledi: hiç grafik çizilmedi, dürtülerle çalışmak bu kurallar bilindiğinde çok hızlıdır.

### 8.3 Grafiksel yöntem

Aynı soru kaydırıp çarparak da çözüldü (ekrandan, 02:00:00). $x[i]$: $i=0,1,2,3$'te 1. $h[-i]$: $i=-2,-1,0$'da 1; bu $h[0-i]$, yani $n=0$ durumudur.

- $n=0$: yalnız $i=0$ çakışır, $y[0]=1\cdot1=1$.
- $n=1$: $h[1-i]$ ($i=-1,0,1$) ile iki eleman çakışır, $y[1]=1+1=2$.
- $n=2$: tam çakışma, $y[2]=3$.

Devam edilirse analitik yöntemle aynı sonuç elde edilir (ekrandan, 02:25:00). Sonuç `numpy.convolve` ile doğrulandı: $[1,2,3,3,2,1]$.

## 9. Fiziksel Sistemler ve Diferansiyel Denklemler

Konvolüsyondan sonra 6. haftanın slaytlarına geçildi. Hoca şimdiye kadar sistem modelleme, DZD ve nedensel sistemler, sürekli ve ayrık sinyaller ile iki zaman alanında konvolüsyonun görüldüğünü özetledi. Konvolüsyon yapmak uğraştırıcı olduğu için ileride Fourier, Laplace ve Z dönüşümleriyle daha kolay hesap yollarına geçilecek. Bu bölümde diferansiyel denklemlerin genel anlamı ele alındı; hoca bu kısmı sınav sorusu açısından değil, arka planı anlamak için dinlemeyi önerdi.

### 9.1 Basit devre örneği: iki bilgisayar arası kablo

İki bilgisayar arasında birkaç kilometrelik bir kabloyla haberleşme yapıldığını düşünelim (ekrandan, 02:05:00). Kablo bir direnç oluşturur; ayrıca yalıtkanla ayrılmış iki iletken olduğu için bir kapasite etkisi de yaratır. Slayttaki iki pratik örnek bükümlü çift (twisted pair) ve eş eksenli (koaksiyel) kablodur; bükümlü çift için tipik değerler $100\ \Omega/\text{km}$ ve $50\ \text{nF/km}$'dir. Direnç kablo uzunluğuyla artar.

Kablo böylece bir direnç ve bir kondansatörün birleşimiyle, giriş bilgisayarı ise bir sinyal kaynağıyla modellenir. Kaynağın gerilimi direnç ile kondansatör gerilimlerinin toplamına eşittir; bu bağıntı denkleme dökülünce sistem bir **diferansiyel denklemle** modellenmiş olur. Böylece herhangi bir $x(t)$ girişi için $y(t)$ çıkışı diferansiyel denklem çözüm yöntemleriyle hesaplanabilir.

### 9.2 Süperpozisyon ile çıkışı bulma

Bilgisayar 1–0 dizisi gönderir; giriş bir kare dalgadır. Bu kare dalga $+5$ V ve $-5$ V'luk kaydırılmış basamakların toplamı olarak yazılabilir (ekrandan, 02:10:00). Devre derslerinde görülen süperpozisyon, aslında doğrusallığın karşılığıdır: girişi bir kerede vermekle bileşenlerini ayrı ayrı verip çıkışları toplamak aynı sonucu verir. Her basamağa sistem, devre derslerinden bilinen standart üstel yanıtla (kondansatörün dolma eğrisi) karşılık verir.

Sonuçta "0011", "00101" gibi gönderilen bitler karşı tarafta keskin kenarlı değil, yumuşamış olarak görülür; bunun nedeni kablonun direnç ve kapasite etkisidir. Bu istenmiyorsa ya daha kaliteli bir kablo alınır ya da sistem parametreleri değiştirilir. RC çarpımıyla ilişkili zaman sabiti kondansatörün dolma süresini belirler; direnç ve kapasite düşürülebilirse çıkış kare dalgaya daha çok benzer.

Mühendisin yaptığı iş özetle şudur: önce fiziksel sistemi düşünüp bileşenlerini modeller (burada bir devre), sonra bu modelin matematiksel denklemini kurar, en sonunda denklemi çözerek çıkışı teorik olarak tahmin eder. Sonuç beklendiği gibi değilse geri dönüp parametreleri (burada kablonun R ve C değerlerini) değiştirir.

Otomobil süspansiyon sistemi de benzer şekilde modellenir; slayttaki modelleme sonucunda dördüncü dereceden bir diferansiyel denklem elde edilmişti. Diferansiyel denklemler yalnız bilgisayar ve elektrik mühendisleri için değil, sistem kuran herkes için temel modelleme aracıdır.

## 10. Doğrusal Diferansiyel Denklemler ve Sıfır Giriş Yanıtı

### 10.1 Temel kavramlar

- **Derece:** Diferansiyel denklemin derecesi en yüksek türevin derecesidir (polinom derecesi gibi). Slayttaki genel örnek üçüncü dereceden bir denklemdi.
- **Doğrusallık:** Terimlerin sabit katsayılarla çarpılıp toplanmış olması.
- **Homojenlik:** Sağ tarafın sıfır olması; lineer cebirdeki homojen denklem sistemlerine benzer.
- **Gösterim:** $y(t)$'nin $k$. türevi $\frac{d^k y}{dt^k}$ ya da $D^k y$ ile gösterilir.

Diferansiyel denklemler doğrusal ya da doğrusal olmayan, homojen ya da homojen olmayan olabilir; bu derste ele alınacak yapılar doğrusal sabit katsayılı denklemlerdir.

### 10.2 Sıfır giriş çözümü

Sistemin yanıtını bulmanın bir parçası **sıfır giriş yanıtıdır** (zero-input response). Ayrıntılı hesap yöntemine girilmedi, yalnız ana fikir anlatıldı (ekrandan, 02:15:00). Homojen denkleme $y_0(t)=ce^{\lambda t}$ konup $\frac{d^n e^{\lambda t}}{dt^n}=\lambda^n e^{\lambda t}$ kullanılırsa

$$
c\left(\lambda^n+a_{n-1}\lambda^{n-1}+\dots+a_1\lambda+a_0\right)e^{\lambda t}=0
$$

elde edilir. Parantez içi sıfır olmalıdır; bu **karakteristik polinomdur**, $Q(\lambda)$. $Q(\lambda)$ en çok $n$ farklı köke sahiptir (kökler karmaşık olabilir): $Q(\lambda)=(\lambda-\lambda_1)(\lambda-\lambda_2)\cdots(\lambda-\lambda_n)$. Her $c_ie^{\lambda_i t}$ bir çözümdür ve bunların doğrusal birleşimi de çözümdür:

$$
y_{zi}(t)=c_1e^{\lambda_1 t}+c_2e^{\lambda_2 t}+\dots+c_ne^{\lambda_n t}.
$$

Sonra $c_1,\dots,c_n$ verilen başlangıç koşullarını sağlayacak şekilde seçilir. Denklem ikinci dereceden ise yalnız ilk iki terim vardır. Kökler tekrarlıysa (katlı kök) terimler $c_1e^{\lambda t}+c_2te^{\lambda t}+c_3t^2e^{\lambda t}+\dots$ biçiminde $t$'nin kuvvetleriyle tekrar eder.

### 10.3 Örnek

Slayttaki örnek denklem:

$$
\frac{d^2y}{dt^2}+3\frac{dy}{dt}+2y(t)=\frac{dx(t)}{dt}.
$$

Homojen çözüm için sağ taraf sıfır alınır ve $\frac{d^k y}{dt^k}\to\lambda^k$ dönüşümüyle karakteristik denklem yazılır:

$$
\lambda^2+3\lambda+2=0\ \Rightarrow\ (\lambda+1)(\lambda+2)=0,\qquad \lambda_1=-1,\ \lambda_2=-2 .
$$

Çözüm $y_{zi}(t)=c_1e^{-t}+c_2e^{-2t}$ biçimindedir. Başlangıç koşulları $c$'leri bulmak için verilmiştir: $y(0)=0$ koşulu $c_1+c_2=0$ denklemini, $y'(0)=-5$ koşulu ikinci bir denklemi verir; iki bilinmeyen iki denklemle çözülür. <!-- BELİRSİZ: Başlangıç koşullarının değerleri yalnız altyazıdan alındı; o anın karesi yok. -->

Ara adım (ara adım eklendi): $y'(0)=-c_1-2c_2=-5$; $c_1=-c_2$ ile $c_2=5$, $c_1=-5$, yani $y_{zi}(t)=-5e^{-t}+5e^{-2t}$.

İki mod ayrı ayrı çizilip toplanınca sıfır giriş yanıtı elde edilir. Hocanın anlatımına göre çıkış sıfırdan başlayıp negatif bir tepeye iner, birkaç saniye içinde sıfıra oturur; yani sistem kararlıdır.

> **Ders sonrası not:** Hoca tepe değerini "eksi bir buçuğa doğru" diye tarif etti. Yukarıdaki çözümde minimum $t=\ln2\approx0{,}69$ s'de $y=-1{,}25$'tir; anlatımdaki değer büyük olasılıkla grafikten yaklaşık okunmuştur.

### 10.4 Modlar ve salınım

İkinci bir örnekte de (Example b) iki mod vardı (ekrandan, 02:20:00). Birinci mod 3'ten başlayıp sönen bir üstel; ikinci mod $t$ çarpanı nedeniyle ("t out in front" etkisi) önce yükselip sonra sönen bir eğridir. Bu, katlı kök durumunu gösterir: iki modun sönüm hızı aynıdır. Toplam sıfır giriş yanıtı 3'ten 0'a salınımsız azalır. Slayttaki sonuç: karakteristik kökler gerçel ve negatif olduğu için modlar ve sıfır giriş yanıtı salınım olmadan sıfıra söner.

Üçüncü bir sistem önce salınım yapıp, salınımın genliği azalarak birkaç saniye sonra neredeyse sıfıra iniyordu. Bunlar sistemin kararlılığıyla ilgili davranışlardır: kararlı bir sistemde salınım sonsuza kadar sürmez.

## 11. Kararlılık, Salınım ve Tacoma Köprüsü

Salınımın gerçek hayattaki karşılığını göstermek için hoca 1940'taki Tacoma Köprüsü çöküşünün videosunu gösterdi. Köprü giderek büyüyen salınımlar yaparak sonunda yıkıldı.

**Soru:** Bu olay sinyaller ve sistemler açısından nasıl yorumlanır?

**Cevap:** Bir öğrenci olayın rezonansla ilgili olduğunu söyledi; hoca da bunu doğruladı ve sistem açısından yorumladı (ekrandan, 02:25:00). Köprü bir sistemdir; girişi rüzgârdır. Rüzgâr belirli bir süre, sonlu bir hızla eser; çok kuvvetli olması da gerekmez. Buna karşılık çıkış, yani köprünün salınımı $y(t)$ giderek büyür. Her salınımda köprü daha çok şekil değiştirir ve sonunda yıkılır. Rezonans köprünün kendi iç parametresiyle ilgilidir.

Sinyaller ve sistemler gözüyle bu durum **sınırlı giriş–sınırlı çıkış (BIBO) kararlılığı** ile ilişkilidir. Sınırlı bir giriş verildiğinde (ör. sıfırdan başlayıp 5 saniye esen, sonlu şiddetli bir rüzgâr) kararlı bir sistemin çıkışının bir süre sonra yerine oturması, köprünün sallanmayı bırakması beklenir. Salınımın sonsuza kadar sürmesi ya da giderek güçlenmesi sistemin kararlı olmadığını gösterir. Bu yüzden kararlılık mühendislik sistemlerinin en önemli özelliklerinden biridir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): $x(t)=2$ ($0\le t\le2$, diğer yerlerde 0) ve $h(t)=3$ ($0\le t\le1$, diğer yerlerde 0) için $y(t)=x(t)*h(t)$'yi bölge bölge bulun.

> **Çözüm:** $h$ kısa olduğu için aynalanır; $h(t-\tau)$ $[t-1,t]$'de 3'tür. $t<0$: $0$. $0\le t\le1$: $\int_0^t 6\,d\tau=6t$. $1\le t\le2$: $6$. $2\le t\le3$: $\int_{t-1}^{2}6\,d\tau=-6t+18$. $t>3$: $0$.

**Soru 2** (derste sözlü, 00:31:09): $h(t)$, $1\le t\le2$ aralığında 1 değerinde bir darbe ise $h(-\tau)$ ve $h(t-\tau)$'nun kenarları nerededir?

> **Çözüm:** $h(-\tau)$ $-2\le\tau\le-1$ aralığındadır (genlik 1). $h(t-\tau)$'nun sol kenarı $t-2$, sağ kenarı $t-1$'dir.

**Soru 3** (ekrandan, 00:45:00): $h[i]=3$ ($i=0,\dots,4$), $x[0]=2$, $x[1]=2$, $x[2]=1$ (diğer yerlerde 0) için $y[n]=x[n]*h[n]$'yi bulun. $y[1]$ ve $y[2]$ kaçtır?

> **Çözüm:** $x$ aynalanıp kaydırılır: $y[0]=6$, $y[1]=12$, $y[2]=15$, $y[3]=15$, $y[4]=15$, $y[5]=9$, $y[6]=3$; diğer $n$ için 0.

**Soru 4** (ekrandan, 01:00:00): $h[n]=\delta[n]$ ve $x[n]=\delta[n-4]$ ise $x[n]*h[n]$ nedir?

> **Çözüm:** Dürtüler yalnız $n=4$'te üst üste gelir: $y[0]=y[1]=0$, $y[4]=1$; $y[n]=\delta[n-4]$.

**Soru 5** (derste sözlü, 01:07:25): $x[n]*\delta[n-5]$ nedir?

> **Çözüm:** $x[n-5]$; kaydırılmış dürtüyle konvolüsyon sinyali 5 birim öteler.

**Soru 6** (ekrandan, 01:10:00): Ödevde, hazır konvolüsyon fonksiyonu kullanmadan iki ayrık zamanlı işaretin konvolüsyon toplamını hesaplayan parametrik bir fonksiyon (ör. `myconv(x, n, y, m)`) yazılması isteniyor. Verilen örnek: $x[n]=[1\ \underline{2}\ 3]$, $y[n]=[\underline{1}\ 2\ 3]$ (altı çizili değerler $n=0$), sonuç $x*y=[1\ 4\ 10\ 12\ 9]$. Sonucun $n=0$ noktası nerededir?

> **Çözüm (derste verilmedi):** Değerler `numpy.convolve` ile doğrulandı: $[1,4,10,12,9]$. $x$ $n=-1$'de, $y$ $n=0$'da başladığından sonuç $n=-1$'de başlar; $n=0$ değeri 4'tür. Hoca derste kalın/altı çizili değerin $n=0$ noktasını gösterdiğini, belirtilmemişse ilk elemanın $n=0$ sayıldığını açıkladı.

**Soru 7** (ekrandan, 01:15:00): Ödevde kaydedilen ses sinyali $y[n]=x[n]+0.4x[n-400]+0.4x[n-800]$ bağıntısıyla verilen sisteme giriş olarak uygulanıyor; önce kendi yazılan, sonra hazır konvolüsyon fonksiyonuyla. Bu sistemin dürtü yanıtı nedir ve sese ne yapar?

> **Çözüm (derste verilmedi):** $x[n]=\delta[n]$ konursa $h[n]=\delta[n]+0.4\,\delta[n-400]+0.4\,\delta[n-800]$. Dürtülerle konvolüsyon özelliğine göre çıkış, sesin kendisi ile 400 ve 800 örnek gecikmeli, 0,4 ile zayıflatılmış iki kopyasının toplamıdır; yani sese yankı eklenir.

**Soru 8** (ekrandan, 01:30:00): $x(t)=2$ ($-1\le t\le1$) ve $h(t)=-2t+2$ ($0\le t\le1$) için sistem çıkışını hesaplayın. Kaç bölge vardır?

> **Çözüm:** Beş bölge vardır. $t<-1$: $0$. $-1\le t\le0$: $4\int_{-1}^{t}(1-t+\tau)\,d\tau=2(1-t^2)$. $0\le t\le1$: tam örtüşme, çarpım üçgeninin alanı $1\cdot4/2=2$.

> **Çözüm (derste verilmedi):** $1\le t\le2$: $2(2-t)^2$; $t>2$: $0$. Sayısal konvolüsyonla kontrol edildi.

**Soru 9** (ekrandan, 01:55:00): $x[n]$ $n=0,1,2,3$'te 1, $h[n]$ $n=0,1,2$'de 1 ise $y[n]=x[n]*h[n]$'yi (a) analitik teknikle, (b) grafiksel yöntemle hesaplayın.

> **Çözüm:** (a) $y[n]=x[n]+x[n-1]+x[n-2]=\delta[n]+2\delta[n-1]+3\delta[n-2]+3\delta[n-3]+2\delta[n-4]+\delta[n-5]$. (b) $h[-i]$ kaydırılarak $y[0]=1$, $y[1]=2$, $y[2]=3$, …; sonuç $[1,2,3,3,2,1]$.

**Soru 10** (derste sözlü, 02:15:44): $\frac{d^2y}{dt^2}+3\frac{dy}{dt}+2y=\frac{dx}{dt}$, $y(0)=0$, $y'(0)=-5$ için sıfır giriş yanıtını bulun. <!-- BELİRSİZ: Başlangıç koşulları altyazıdan alındı. -->

> **Çözüm:** $\lambda^2+3\lambda+2=0\Rightarrow\lambda=-1,-2$; $y_{zi}=c_1e^{-t}+c_2e^{-2t}$; $c_1+c_2=0$ ve $-c_1-2c_2=-5$ ile $c_1=-5$, $c_2=5$: $y_{zi}(t)=-5e^{-t}+5e^{-2t}$. Katsayıların sayısal çözümü ajan tarafından kontrol edildi (derste son değerler söylenmedi).

**Soru 11** (derste sözlü, 02:23:11): Tacoma Köprüsü'nün çöküşü sinyaller ve sistemler açısından nasıl yorumlanır?

> **Çözüm:** Sınırlı bir rüzgâr girişine karşı köprünün salınımı (çıkış) giderek büyümüştür; bu rezonansla ilgilidir ve sistemin sınırlı giriş–sınırlı çıkış anlamında kararlı olmadığını gösterir.

## Dersin Toparlaması

Bu derste konvolüsyon, çok sayıda örnek üzerinden pekiştirildi. Sürekli zamanda adımlar sabit sinyal ile gezici sinyalin ayrımına, kaydırılmış sinyalin kenarlarını doğru adlandırmaya ve sonlu süreli sinyallerde beş bölge kuralına dayanıyor. Her bölgede çarpımın altında kalan alan ya geometriyle ya da integralle bulunuyor. Ayrık zamanda aynı adımlar konvolüsyon toplamıyla uygulanıyor. Dürtüyle konvolüsyonun özdeşlik ve kaydırma özellikleri ise sinyaller dürtülerin toplamı olarak yazıldığında grafiksel işleme gerek bırakmıyor.

Dersin son bölümünde fiziksel sistemlerin (uzun bir kablonun RC modeli, süspansiyon sistemi) diferansiyel denklemlerle modellendiği, doğrusallık sayesinde karmaşık girişlerin basit bileşenlere ayrılabildiği ve sıfır giriş yanıtının karakteristik polinomun kökleriyle bulunduğu gösterildi. Köklerin yapısı yanıtın sönüp sönmediğini ve salınım yapıp yapmadığını belirliyor; Tacoma Köprüsü örneği kararlılığın mühendislikteki önemini gösterdi. Konvolüsyonu daha kolay hesaplamak için ileride Fourier, Laplace ve Z dönüşümlerine geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
