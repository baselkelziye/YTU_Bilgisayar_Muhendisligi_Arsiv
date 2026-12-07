# Ders 2 Çalışma Özeti

## Genel Konular

- Asıl ders yaklaşık 00:14'te başlar. Kaydın başı bekleme kısmıdır. Ders iki arayla üç bölümdür: konvolüsyonun türetilmesi, konvolüsyonun özellikleri ve sürekli örnek, ayrık örnek ve uygulamalar.
- LTI sistem tanımının tekrarı
  - Sistem gösterimi: $y(t)=S\{x(t)\}$; blok diyagramda $x(t)$ girer, $S$ bloğundan $y(t)$ çıkar (ekrandan, 00:20:00).
  - Doğrusallık = homojenlik + süperpozisyon: $S\{a x_1(t)+b x_2(t)\}=a\,y_1(t)+b\,y_2(t)$.
  - Zamanla değişmezlik: giriş $T$ kadar ötelenirse çıkış da aynı miktarda ötelenir, biçimi değişmez.
- Birim impuls cevabı
  - Tanım: herhangi bir sisteme $\delta(t)$ girildiğinde çıkan cevaba birim impuls cevabı denir ve $h(t)$ ile gösterilir (ekrandan, 00:25:00).
  - LTI sistemde $\delta(t-T)\to h(t-T)$ ve $a\,\delta(t-T)\to a\,h(t-T)$ olur.
- Delta fonksiyonunun özellikleri (ekrandan, 00:35:00)
  - $\int_{-\infty}^{\infty}\delta(t)\,dt=1$, $\int_{-\infty}^{\infty}\delta(t-T)\,dt=1$.
  - $x(t)\,\delta(t)=x(0)\,\delta(t)$, $x(t)\,\delta(t-T)=x(T)\,\delta(t-T)$.
  - Eleme (kaydırma) özelliği: $\int_{-\infty}^{\infty}x(t)\,\delta(t-T)\,dt=x(T)$.
- Konvolüsyon integralinin türetilmesi
  - Keyfi bir sinyal ötelenmiş impulsların ağırlıklı toplamıdır: $x(t)=\int_{-\infty}^{\infty}x(\tau)\,\delta(t-\tau)\,d\tau$.
  - Bu girişi LTI sisteme verince her impulsun yerine ötelenmiş ve ölçeklenmiş $h$ gelir: $y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau=x(t)*h(t)$ (ekrandan, 00:45:00).
  - Sonuç: bir LTI sistemin birim impuls cevabı biliniyorsa, keyfi bir $x(t)$ girişine cevabı hesaplanabilir; bu cevap $x$ ile $h$'nin konvolüsyonudur (ekrandan, 00:50:00).
- Frekans ve Laplace uzayıyla bağlantı (slayt, ekrandan, 01:00:00)
  - $h(t)\leftrightarrow H(\omega)$ (frekans cevabı), $h(t)\leftrightarrow H(s)$ (transfer fonksiyonu).
  - Zamandaki konvolüsyon bu uzaylarda çarpmaya dönüşür: $Y(\omega)=H(\omega)X(\omega)$, $Y(s)=H(s)X(s)$.
- Nedensellik ve integral sınırları
  - Nedensel sistem: üst sınır $t$ olur. Nedensel giriş: alt sınır $0$ olur. İkisi birden: $y(t)=\int_{0}^{t}x(\tau)h(t-\tau)\,d\tau$.
- Konvolüsyonun özellikleri (ispatlarıyla)
  - Ayrık tanım: $x[n]*y[n]=\sum_{k=-\infty}^{\infty}x[k]\,y[n-k]$ (ekrandan, 01:20:00).
  - Değişme, birleşme, dağılma ve türev özellikleri.
- Birim basamak cevabı
  - Sisteme $u(t)$ girince çıkan cevap $s(t)$ ile gösterilir (ekrandan, 01:45:00).
  - Ayrık durumda $h[n]=s[n]-s[n-1]$; sürekli durumda $\frac{du(t)}{dt}=\delta(t)$ olduğundan $h(t)=\frac{ds(t)}{dt}$.
- Pratikte konvolüsyon: aynala ve ötele
  - Sürekli örnek: iki dikdörtgen sinyalin konvolüsyonu, beş aralıkta hesap, yamuk biçimli sonuç.
  - Ayrık örnek: $x[n]=[2,2,1]$ ile beş örnekli $h[n]=3$ dikdörtgeninin konvolüsyonu.
- Ayrık işaretlerin gösterimi
  - $x[n]=[2,2,1]$ yazımında $n=0$ elemanı üstüne ok konularak ya da kalın yazılarak işaretlenir (ekrandan, 02:40:00).
- İki boyutlu konvolüsyon ve derin öğrenme
  - Görüntü konvolüsyonu, konvolüsyon çekirdeği, evrişimli sinir ağı katmanları (konvolüsyon, max pooling, flatten, tam bağlantılı katman).

## Hocanın Özellikle Vurguladığı Kısımlar

- Konvolüsyon, delta fonksiyonunun eleme özelliği ile LTI sistemin doğrusallık ve zamanla değişmezlik özelliklerinin birleşmesinden doğar.
  - Keyfi sinyal ötelenmiş impulsların $x(\tau)$ ile ağırlıklandırılmış toplamıdır; her impulsun cevabı ötelenmiş $h$ olur, bunlar toplanınca (integral) çıkış elde edilir.
- $h(t)$ gördüğünüzde bunun sistemin birim impuls cevabı olduğunu anlamalısınız.
- Konvolüsyonda bir sinyal aynalanır ($\tau\to-\tau$), sonra $t$ kadar ötelenir ve eksi sonsuzdan artı sonsuza bütün ötelemeler için diğer sinyalle çarpılıp integrali (toplamı) alınır.
  - Filtrelemede (görüntü ya da sinyal filtreleme) aynalama yoktur; fark budur.
  - Çift (simetrik) bir çekirdekte konvolüsyon ve filtreleme aynı sonucu verir.
- Hangi sinyal daha kısa aralıkta tanımlıysa onu aynalamak ve ötelemek daha pratiktir.
- Sürekli örnekte aralık sınırlarındaki süreklilik bir kontrol noktasıdır (ör. $t=2$'de iki parçanın da 6 vermesi).
- Ayrık konvolüsyonda aynalanmış hal, ötelemenin sıfır olduğu ana ($n=0$) karşılık gelir.
- Konvolüsyon, türev ve integral gibi temel bir araçtır; ilerideki dönüşümlerle birlikte sıkça kullanılacaktır.

## Kısa Tekrar Notları

- LTI: doğrusal (homojenlik + süperpozisyon) ve zamanla değişmez.
- $\delta(t)\to h(t)$: birim impuls cevabı. $u(t)\to s(t)$: birim basamak cevabı.
- $x(t)=\int x(\tau)\delta(t-\tau)d\tau$ ve $y(t)=\int x(\tau)h(t-\tau)d\tau=x(t)*h(t)$.
- Ayrık: $y[n]=\sum_k x[k]h[n-k]$.
- Nedensel sistem: $\int_{-\infty}^{t}$; nedensel giriş: $\int_{0}^{\infty}$; ikisi birden: $\int_0^t$.
- Değişme: $x*y=y*x$. Birleşme: $(x*y)*z=x*(y*z)$. Dağılma: $x*(y+z)=x*y+x*z$. Türev: $\frac{d}{dt}(x*y)=x'*y=x*y'$.
- Seri (kaskat) iki sistem: toplam impuls cevabı $h_1*h_2$, sıra değiştirilebilir. Paralel iki sistem: $h_1+h_2$.
- $h[n]=s[n]-s[n-1]$.
- Zamandaki konvolüsyon frekans ve Laplace uzayında çarpımdır.
- Sürekli örnek sonucu: $0,\ 6t,\ 6,\ 18-6t,\ 0$ (aralıklar $t<0$, $0<t<1$, $1<t<2$, $2<t<3$, $t>3$).
- Ayrık örnek sonucu: $y[n]=[6,12,15,15,15,9,3]$, $n=0$'dan başlar.
- Sonlu iki sinyalin konvolüsyonu genelde rampa, plato, rampa biçimindedir.

## Detaylı Açıklamalar

- **Konvolüsyonun türetilmesi.** Önce $\delta(t)$ girişine çıkan cevaba $h(t)$ adı verilir. Sistem LTI ise $x(T_1)\delta(t-T_1)$ girişine $x(T_1)h(t-T_1)$, $x(T_2)\delta(t-T_2)$ girişine $x(T_2)h(t-T_2)$ çıkar; doğrusallıktan dolayı bu iki girişin toplamına da çıkışların toplamı karşılık gelir (ekrandan, 00:45:00). Bu toplama bütün $\tau$ değerleri için yapılınca toplam integrale dönüşür. Girişte eleme özelliğinden $\int x(\tau)\delta(t-\tau)d\tau=x(t)$ elde edilir, çıkışta ise $\int x(\tau)h(t-\tau)d\tau$ oluşur. Bu integral konvolüsyondur ve $*$ ile gösterilir. Slayttaki grafik aynı düşünceyi gösterir: $x(t)$ dar şeritlere bölünür, her şerit $x(\tau)d\tau$ ağırlıklı bir impulstur, her birinin cevabı $x(\tau)d\tau\,h(t-\tau)$'dur ve bu cevapların süperpozisyonu $y(t)$'yi verir (slayt, ekrandan, 00:55:00).
- **Frekans uzayı ve Laplace uzayı.** Tüm kaynaklar aynı frekansta sinüzoidal ise sürekli hal (geçici haller bittikten sonraki davranış) fazör ($\omega$) uzayında incelenir. Laplace uzayında $s$ genel bir karmaşık sayıdır; $\omega$ ise saf sanal sayıya karşılık gelir; Laplace hem geçici hem sürekli hali birlikte inceler. $H(\omega)$'ya bakarak sistemin düşük frekansları geçirip yüksekleri engellediği ya da frekansa göre farklı gecikme verdiği yorumlanabilir. Konvolüsyon bu uzaylarda çarpmaya dönüştüğü için zaman uzayındaki diferansiyel denklemler sabit katsayılı doğrusal denklemlere dönüşür.
- **Değişme özelliği.** $s=t-\tau$ dönüşümüyle $d\tau=-ds$, $\tau\to\infty$ iken $s\to-\infty$ ve $\tau\to-\infty$ iken $s\to\infty$ olur. Eksi işaret sınırları ters çevirir ve $x*y=\int y(s)x(t-s)ds=y*x$ bulunur (ekrandan, 01:20:00). Böylece "birinci terim" ve "ikinci terim" ayrımının bir anlamı kalmaz.
- **Birleşme özelliği.** $(x*y)*z$ yazılır, iç konvolüsyon $u(t)$ diye adlandırılır, değişme özelliğiyle $\int z(\lambda)u(t-\lambda)d\lambda$ biçimine getirilir ve $s=\lambda+\tau$ dönüşümü yapılır (ekrandan, 01:30:00 ve 01:35:00). Tahtada sonuç, değişme özelliğiyle birlikte üç sinyalin hangi sırayla konvolüsyona girdiğinin önemli olmadığı biçiminde bağlandı.
  - <!-- BELİRSİZ: Tahtadaki birleşme ispatı derste karışık ilerledi; son satır tamamlanmadan yorumla bağlandı. Genişletilmiş notta temiz bir ispat ek bilgi olarak verildi. -->
- **Dağılma özelliği.** Değişme özelliği kullanılarak $x*(y+z)=\int (y(\tau)+z(\tau))x(t-\tau)d\tau$ yazılır, integral ikiye ayrılır ve $x*y+x*z$ elde edilir. Sistem yorumu: paralel iki sistemin çıkışlarını toplamak yerine impuls cevaplarını toplayıp tek sistem kullanılabilir.
- **Türev özelliği.** Fonksiyonlar uygun (analitik) varsayılınca türev integralin içine girer; $t$'ye bağlı tek terim $y(t-\tau)$ olduğundan $\frac{d}{dt}(x*y)=x*y'$ bulunur. Değişme özelliğiyle aynı yol $x'*y$'yi de verir. İntegral için de benzer bir özellik vardır; derste ayrıca yapılmadı.
- **Sürekli örnek.** $x(t)=2$ ($0\le t\le 2$), $h(t)=3$ ($0\le t\le 1$). Daha kısa olan $h$ aynalanır: $h(-\tau)$, $[-1,0]$ aralığında 3'tür; $h(t-\tau)$ ise $[t-1,t]$ aralığındadır (ekrandan, 01:55:00).
  - $t<0$: örtüşme yok, $y=0$.
  - $0<t<1$: soldan kısmi örtüşme, örtüşme $[0,t]$, $y=\int_0^t 6\,d\tau=6t$ (ekrandan, 02:05:00).
  - $1<t<2$: $h$ tamamen $x$'in içinde, $y=\int_{t-1}^{t}6\,d\tau=6$.
  - $2<t<3$: sağdan kısmi örtüşme, örtüşme $[t-1,2]$, $y=6\tau\big|_{t-1}^{2}=12-(6t-6)=18-6t$ (ekrandan, 02:10:00).
  - $t>3$: örtüşme yok, $y=0$. Grafik: 0'dan 1'e 6'ya çıkan rampa, 1 ile 2 arasında 6'da plato, 2'den 3'e sıfıra inen rampa (ekrandan, 02:15:00). Sonuçlar python ile sayısal olarak doğrulandı.
- **Ayrık örnek.** $x[n]=[2,2,1]$ ($n=0,1,2$), $h[n]=3$ ($n=0,\dots,4$). Daha az elemanlı olan $x$ aynalanır ve ötelenir (slayt, ekrandan, 02:45:00).
  - $n<0$: örtüşme yok, $y[n]=0$.
  - $y[0]=2\cdot3=6$, $y[1]=6+6=12$, $y[2]=y[3]=y[4]=3+6+6=15$, $y[5]=2\cdot3+1\cdot3=9$, $y[6]=1\cdot3=3$, $n\ge7$ için 0. Sonuç numpy ile doğrulandı.
  - Sonuç başta ve sonda rampa, ortada plato biçimindedir. Rampalar geçici hal, plato sürekli hal gibi yorumlanabilir.
- **İki boyutlu konvolüsyon.** Görüntü konvolüsyonu slaytında $3\times3$ çekirdek ortada pozitif büyük bir değer, sağ, sol, üst ve altta negatif değerler içerir; bu tür çekirdekler girişteki ani geçişleri (kenarları) vurgular (ekrandan, 02:50:00). Çekirdek simetrik olduğundan konvolüsyon ve filtreleme aynı sonucu verir. Evrişimli sinir ağlarında ilk katmanda $5\times5$ çekirdekler uygulanır, max pooling $2\times2$ pencerede en büyük değeri alarak görüntüyü dörtte birine indirir, flatten bütün ara görüntüleri tek boyutlu diziye çevirir, ardından tam bağlantılı sınıflama katmanı gelir. Konvolüsyon, tam bağlantılı yapılara göre çok daha az katsayıyla özellik çıkarmayı sağlar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
