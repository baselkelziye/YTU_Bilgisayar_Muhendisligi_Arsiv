# Ders 4 Genişletilmiş Notu: Sayısal Yöntem Programlarının Test Örnekleriyle Denenmesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Biçimi
- 2. Matris Tersi (Gauss-Jordan)
- 3. Newton-Raphson Yöntemi
- 4. Sayısal Türev
- 5. İkiye Bölme (Bisection) Yöntemi
- 6. Regula Falsi Yöntemi
- 7. Gregory-Newton Enterpolasyonu
- 8. Sayısal İntegral: Trapez ve Simpson
- 9. Gauss Eliminasyonu
- 10. Gauss-Seidel Yöntemi
- 11. Program Yazarken Dikkat Edilecekler
- Örnek Sorular

## 1. Oturumun Biçimi

Bu derste yeni bir konu anlatılmadı. Dönem boyunca işlenen on sayısal yöntemin C programları tek tek çalıştırıldı. Hoca her programda önce kodun ana kısmını inceledi, sonra kendi test girdilerini verdi ve sonucu elindeki doğru değerlerle karşılaştırdı. Denenen yöntemler şunlardır (ekrandan, 00:05:00 ve 00:20:00):

- Kök bulma: ikiye bölme (bisection), regula falsi, Newton-Raphson.
- Doğrusal denklem sistemleri: matris tersi, Gauss eliminasyonu, Gauss-Seidel.
- Sayısal türev: ileri, geri ve merkezi fark.
- Sayısal integral: trapez ve Simpson yöntemleri.
- Enterpolasyon: değişken dönüşümsüz Gregory-Newton enterpolasyonu.

Programların çoğu polinomu "en büyük derece" ve her derecenin katsayısı olarak alıyor, polinomun bir noktadaki değerini ayrı bir fonksiyonla hesaplıyordu. Bu notta denemeler, oturumda ilk göründükleri sıraya göre yöntem yöntem toplanmıştır. Her yöntemde hocanın verdiği test girdisi, beklenen sonuç ve programlarda ortaya çıkan sorunlar yer alır. Bütün sayısal sonuçlar python ile yeniden hesaplanmıştır.

## 2. Matris Tersi (Gauss-Jordan)

### 2.1 Yöntem

Programların çoğu şu yolu izledi: $n\times n$ matrisin yanına aynı boyutta bir birim matris konur. Elementer satır işlemleriyle (bir satırı bir sayıyla çarpma, bir satırın katını başka bir satıra ekleme, satır değiştirme) sol taraf birim matrise çevrilir. Aynı işlemler sağdaki birim matrise de uygulandığından sonunda sağ tarafta ters matris kalır. Bir program bu işlemleri ayrı fonksiyonlar olarak tanımlamış, ters alma fonksiyonunda bunları çağırmıştı.

Başka bir program farklı bir yol izledi: önce determinantı hesapladı, sonra her elemanın kofaktörünü bulup transpozunu alarak ek matrisi (adjoint) oluşturdu ve ek matrisi determinanta böldü:

$$A^{-1}=\frac{1}{\det A}\,\operatorname{adj}(A)$$

### 2.2 $3\times3$ test matrisi

Hocanın ilk test matrisi (00:03:58):

$$A=\begin{bmatrix}1&2&3\\4&5&6\\7&2&9\end{bmatrix},\qquad \det A=-36$$

Tersi:

$$A^{-1}=\begin{bmatrix}-11/12&1/3&1/12\\-1/6&1/3&-1/6\\3/4&-1/3&1/12\end{bmatrix}\approx\begin{bmatrix}-0.92&0.33&0.08\\-0.17&0.33&-0.17\\0.75&-0.33&0.08\end{bmatrix}$$

Hoca elindeki çözümdeki kesirleri o an hesap makinesiyle ondalığa çevirerek kontrol etti ($11/12\approx0.92$, $1/3\approx0.33$, $1/6\approx0.17$, $3/4=0.75$). Bu matris bütün programlarda doğru sonuç verdi.

### 2.3 $4\times4$ test matrisi ve sıfır pivot

İkinci test matrisi (01:41:05):

$$B=\begin{bmatrix}1&3&5&9\\1&3&1&7\\4&3&9&7\\5&2&0&9\end{bmatrix},\qquad \det B=-376$$

Tersinin ilk satırı paydası $47$ olan kesirlerdir:

$$\left(-\tfrac{13}{47},\ \tfrac{2}{47},\ \tfrac{7}{47},\ \tfrac{6}{47}\right)\approx(-0.277,\ 0.043,\ 0.149,\ 0.128)$$

Son satırın son elemanı $9/94\approx0.096$'dır. Hoca $2/47\approx0.042$, $7/47\approx0.148$, $6/47\approx0.128$ değerleriyle kontrol etti. Birinci programda (en çok zorlanılan yöntem olarak seçilmişti) sonuç doğru çıktı.

Birkaç programda ise bu matris için bütün elemanlar `-1.#IND00` (tanımsız sayı) çıktı (ekrandan, 02:25:00). Bir program "determinant sıfır" diye bildirdi, bir başkası bazı elemanları doğru, bazılarını yanlış verdi. Öğrencilerin tartışmasından nedeni ortaya çıktı: ilk sütun yok edildikten sonra matris şu hale gelir (ara adım eklendi):

$$\begin{bmatrix}1&3&5&9\\0&0&-4&-2\\0&-9&-11&-29\\0&-13&-25&-36\end{bmatrix}$$

İkinci satırın köşegen elemanı $a_{22}=0$ olur. Satır değiştirmeyen bir program bu elemana bölmeye çalışınca sıfıra bölme olur ve bütün sonuç bozulur. Bir öğrenci bunu, matrisin üç satırında da ikinci sütunun $3$ olmasına bağladı: birinci satırın katı çıkarılınca ikinci satırın ikinci elemanı sıfırlanıyor.

Hoca, işlem sırasının (önce bölme, sonra çıkarma ya da tersi) değiştirilmesini önerdi ve kodun bu açıdan incelenmesini istedi. Aynı programlar $3\times3$ matrislerde doğru çalıştı. Hoca ayrıca $\begin{bmatrix}1&2&3\\4&5&6\\7&2&6\end{bmatrix}$ matrisini denetti; programların sonuçları birbirini tuttu.

> **Ders sonrası not:** Derste bir öğrenci bu $4\times4$ matrisin tersinin elementer satır işlemleriyle bulunamadığını, ancak ek matris yöntemiyle bulunabildiğini söyledi. Doğrusu: matris terslenebilir ($\det B=-376\neq0$). Köşegene sıfır geldiğinde altındaki sıfır olmayan bir satırla yer değiştirilirse (pivotlama) Gauss-Jordan da doğru sonucu verir. Sorun yöntemin kendisinde değil, sıfır pivotun kontrol edilmemesindedir. Bir başka programın "determinant sıfır" demesi de yanlıştır.

> **Ek bilgi (derste anlatılmadı):** Kısmi pivotlamada her adımda, o sütunun köşegen ve altındaki elemanları arasında mutlak değerce en büyüğü bulunur ve o satır köşegen satırıyla yer değiştirilir. Bu hem sıfıra bölmeyi önler hem de yuvarlama hatasını azaltır.

## 3. Newton-Raphson Yöntemi

### 3.1 Test

Hocanın test fonksiyonu (00:07:25):

$$f(x)=x^2-4x-5=(x-5)(x+1),\qquad f'(x)=2x-4$$

Başlangıç değeri $x_0=-3$, hata sınırı $\varepsilon=0.001$. İterasyon formülü:

$$x_{k+1}=x_k-\frac{f(x_k)}{f'(x_k)}$$

İterasyonlar (ara adım eklendi):

| $k$ | $x_k$ | $\lvert x_k-x_{k-1}\rvert$ |
| :---: | :---: | :---: |
| 1 | $-1.4$ | $1.6$ |
| 2 | $-1.023529$ | $0.376$ |
| 3 | $-1.000092$ | $0.0234$ |
| 4 | $-1.000000$ | $0.0000916$ |

Dördüncü iterasyonda fark $\varepsilon$'un altına iner ve kök $-1$ bulunur. Programlar bu sonucu "dördüncü iterasyonda kök $-1$" diye verdi.

### 3.2 Soru-cevaplar

Bir program Newton-Raphson için de alt ve üst değer istedi. Hoca, Newton-Raphson'da aralığa gerek olmadığını, tek bir başlangıç değerinin yettiğini söyledi. Öğrenci bunu ikiye bölme yöntemindeki girdilerden aldığını belirtti.

Bir program türevi kullanıcıdan almak yerine sayısal türevle hesaplıyordu. Hoca bunu kabul etti; türev ister dışarıdan ($2x-4$ gibi) girilsin ister sayısal olarak hesaplansın, yöntem aynı sonucu verir. Bir başka programda fonksiyon ve türevi kodun içine yazılmıştı; hoca türevin dışarıdan da girilebilir olmasını tercih etti.

## 4. Sayısal Türev

### 4.1 Formüller

Programlar üç fark formülünü kullandı:

$$\text{İleri fark: } f'(x)\approx\frac{f(x+h)-f(x)}{h}$$

$$\text{Geri fark: } f'(x)\approx\frac{f(x)-f(x-h)}{h}$$

$$\text{Merkezi fark: } f'(x)\approx\frac{f(x+h)-f(x-h)}{2h}$$

### 4.2 Hocanın test fonksiyonu

Test fonksiyonu (ekrandan, 00:15:00):

$$f(x)=-0.1x^4-0.15x^3-0.5x^2-0.25x+1.2$$

$x=1$ ve $h=0.25$ için (ara adım eklendi):

- $f(1.25)=-0.4309$, $f(1)=0.2$, $f(0.75)=0.6363$ (yaklaşık).
- İleri fark: $-2.5234$
- Geri fark: $-1.7453$
- Merkezi fark: $-2.1344$
- Gerçek türev: $f'(x)=-0.4x^3-0.45x^2-x-0.25$, $f'(1)=-2.1$

Hocanın elindeki değerler ileri fark $-2.52$, merkezi fark $-2.13$ idi. Bir öğrenci elle gerçek türevi $-2.1$ bulduğunu, merkezi farkın buna en yakın olduğunu söyledi. Merkezi fark, ileri ve geri farktan daha doğrudur.

### 4.3 Türev polinomunun girilmesi

Hoca bir programa test fonksiyonunu dikte ederken katsayıları $-0.4,\ -0.45,\ -1,\ -0.25$ olarak verdi. Bu polinom $g(x)=-0.4x^3-0.45x^2-x-0.25$'tir, yani $f$'nin türevidir. $x=1$, $h=0.25$ için program şunları verdi (ekrandan, 00:20:00):

- Geri fark: $-2.712500$
- Merkezi fark: $-3.125000$
- İleri fark: $-3.537500$

Hoca bunu elindeki $-2.13$ ile karşılaştırınca sonucun yanlış olduğunu düşündü. Programın ekrana yazdırdığı polinomda $-0.45$ katsayısı $-0.4$ diye görünüyordu; öğrenci bunun yalnız yazdırma biçiminden (tek ondalık basamak) kaynaklandığını, hesapta tam değerin kullanıldığını açıkladı. Programı basit bir fonksiyonla denemek için hoca $f(x)=x^3+2x^2+3$, $x=1$, $h=0.001$ verdi; gerçek türev $7$ iken program $7$'ye çok yakın bir değer verdi.

Aynı $g$ polinomu daha sonra başka bir programda $h=0.1$ ile denendi: ileri fark $-3.269$, geri fark $-2.939$, merkezi fark $-3.104$ (01:57:19). Hoca yine kendi değeriyle uyuşmadığını, ikisinden birinin hatalı olduğunu söyledi.

> **Ders sonrası not:** Hocanın elindeki $-2.52$ / $-2.13$ değerleri 4. dereceden $f$ polinomu içindir. Programlara girilen ise $g=f'$ polinomuydu. $g$ için doğru değer $g'(1)=-1.2-0.9-1=-3.1$'dir. Programların verdiği $-3.125$ ($h=0.25$) ve $-3.104$ ($h=0.1$) bu değere yakındır, yani programlar doğru çalışmıştır. Bütün değerler python ile doğrulandı.

### 4.4 Türevi sıfır olan nokta

Bir başka denemede hoca bütün katsayıları $1$ ve $-1$ olan bir polinom verdi (00:27:54):

$$f(x)=x^3-x^2-x-1,\qquad f'(x)=3x^2-2x-1,\qquad f'(1)=3-2-1=0$$

$h=0.25$ ile merkezi fark $0.0625$ çıktı. Hoca, merkezi farkın sıfıra yakın çıkması gerektiğini söyledi. Bir öğrenci farkın $h$'nin büyük olmasından kaynaklanabileceğini söyledi. $h$ çok küçük verilince merkezi fark sıfıra çok yaklaştı.

> **Ek bilgi (derste anlatılmadı):** Kübik bir polinomda merkezi farkın hatası tam olarak $\frac{h^2}{6}f'''(x)$'tir. Burada $f'''=6$ olduğundan hata $h^2=0.0625$ olur; derste görülen değer budur. Hata $h^2$ ile orantılı olduğundan $h$ küçüldükçe hızla azalır.

## 5. İkiye Bölme (Bisection) Yöntemi

### 5.1 Yöntem ve test

İkiye bölme yönteminde $f(a)$ ile $f(b)$ zıt işaretli bir aralık alınır. Orta nokta $m=(a+b)/2$ bulunur, $f(a)f(m)$ işaretine göre kökün bulunduğu yarı seçilir ve aralık küçülerek devam edilir. Hoca bunun basit bir yöntem olduğunu söyledi.

Test polinomu, oturum boyunca kök bulma yöntemlerinde kullanılan polinomdur:

$$f(x)=x^3+x^2-9x-9=(x+1)(x-3)(x+3),\qquad \text{kökler: } -3,\ -1,\ 3$$

- $[-5,-2]$ aralığı, $\varepsilon=0.001$: $f(-5)=-64$, $f(-2)=5$, işaret değişiyor. Program $-3$ buldu (00:25:28).
- $[-2,0]$ aralığı: $f(-2)=5$, $f(0)=-9$. İlk orta nokta $-1$ doğrudan köktür. Program $-1$ buldu (03:14:17).

### 5.2 Programlarda görülen sorunlar

- Bir program aralığın küçük ucunun önce girilmesini şart koşuyordu; ters girilince çalışmıyordu. Hoca, program içinde hangisinin küçük olduğunun kontrol edilip $a$ ve $b$'nin buna göre atanabileceğini söyledi (03:13:46).
- Bir program "gerçek kök" istiyordu; öğrenci bunu mutlak hatayı hesaplamak için koyduğunu söyledi. Hoca, gerçek kök bilinseydi kökü bulmaya gerek kalmayacağını söyledi.
- Aynı programda aralık $[-3,0]$ verilince döngü uç noktayı kök olarak tanımadı. Hoca, kontrolün $f(a)f(b)<0$ yerine $f(a)f(b)\le0$ ile yapılmasını istedi: çarpım sıfırsa verilen uçlardan biri köktür ve bu bildirilmelidir (02:42:51).

## 6. Regula Falsi Yöntemi

### 6.1 Yöntem

Regula falsi'de $(a,f(a))$ ile $(b,f(b))$ noktalarını birleştiren doğrunun $x$ eksenini kestiği nokta yeni tahmin olarak alınır:

$$c=b-f(b)\,\frac{b-a}{f(b)-f(a)}$$

Bir öğrencinin programı polinomu, sol ve sağ uçları ve $\varepsilon$'u aldı. Önce uçlardaki işaretleri kontrol etti, sonra yaklaşmanın sürüp sürmediğini izledi: başlangıçtaki farkın mutlak değerini sakladı ve iterasyonlarda fark büyürse (kökten uzaklaşılırsa) erken çıktı.

### 6.2 Hocanın aralık denemeleri

Hoca aynı polinomla ($x^3+x^2-9x-9$) aralıkları bilerek zorlayıcı seçti:

- $[8,11]$: $f(8)=495$, $f(11)=1344$, ikisi de pozitif. Program "f(r) ve f(l) aynı işaretli" hatasını verdi (ekrandan, 01:10:00). Bu doğru bir davranıştır; aralıkta kök yoktur.
- $[-3,3]$: iki uç da köktür, $f(-3)=f(3)=0$. Program işaretleri "aynı" sayıp aramadı. Öğrenci, uçlarda sıfır çıktığı için arada kök yok sanıldığını açıkladı. Hoca, kullanıcının bu değerlerin kök olduğunu bilmeden tesadüfen verebileceğini söyledi.
- $[-5,0]$: $f(-5)=-64$, $f(0)=-9$, ikisi de negatif. Aralıkta iki kök vardır ($-3$ ve $-1$).

Bir öğrenci üçüncü durumu şöyle açıkladı: regula falsi iki uç noktayı birleştiren doğrunun $x$ eksenini kestiği yerden oran alır. İki uç aynı taraftaysa doğru iki nokta arasında $x$ eksenini kesmez, oran kurulamaz. Hoca tahtaya iki kökün aynı aralıkta kaldığı bir eğri çizdi ve şunu söyledi: algoritma zaten aynı anda iki kökü bulamaz, kendine bir kök seçer. Bu durumda program yalnız "hata" vermemelidir. "Verdiğiniz aralıkta birden fazla kök bulunmaktadır, aralığınızı değiştirin" gibi bir uyarı vermelidir; kullanıcı neden çalışmadığını bilirse aralığı değiştirip tekrar dener.

Öğrenci, kökten uzaklaşmayı kontrol etmezse sonsuz döngü ihtimali doğduğunu, kontrol ederse arada birden fazla kök olunca sorun çıktığını, yani bunun mükemmel çözümü olmayan bir durum olduğunu söyledi. Hoca bu kontrolün yapılmasını ve programın düzgün çalışır hale getirilmesini istedi. Aynı uzaklaşma kontrolü ikiye bölme programında da olduğundan sorun orada da vardı. Öğrenci oturumun sonunda bütün bu durumları düzelttiğini bildirdi.

> **Ek bilgi (derste anlatılmadı):** Sürekli bir fonksiyonda aralıkta çift sayıda kök varsa (çift katlı kök dahil) uçlardaki işaretler aynı çıkar. Bu yüzden "işaret aynı" sonucu "kök yok" anlamına gelmez; yalnız "bu aralıkla kapalı yöntem başlatılamaz" anlamına gelir.

## 7. Gregory-Newton Enterpolasyonu

### 7.1 Yöntem

Programlar eşit aralıklı $x$ değerleri için ileri fark tablosu kurdu ve değişken dönüşümü yapmadan şu formülü kullandı:

$$f(x)\approx y_0+\frac{\Delta y_0}{1!\,h}(x-x_0)+\frac{\Delta^2y_0}{2!\,h^2}(x-x_0)(x-x_1)+\frac{\Delta^3y_0}{3!\,h^3}(x-x_0)(x-x_1)(x-x_2)+\cdots$$

Bir öğrenci kodunu şöyle anlattı: önce verilen $y$ değerlerinden birinci farklar, sonra kalan farklar (tablonun üçgen kısmı) hesaplanıyor. Ardından formüldeki $(x-x_0)(x-x_1)\cdots$ çarpımı ve faktöriyele bölme bir döngüyle yapılıyor. Bir başka program fark tablosunu kurarken bir fark sütununun tamamı sıfır olunca tabloyu bitiriyordu.

### 7.2 Birinci test tablosu

Hocanın tablosu (00:34:08):

| $x$ | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| $y$ | $-4$ | $-2$ | $14$ | $62$ | $160$ | $326$ | $578$ |

Programın ekrana yazdırdığı fark tablosu (ekrandan, 00:35:00):

| $x$ | $y$ | $\Delta$ | $\Delta^2$ | $\Delta^3$ | $\Delta^4$ |
| :---: | :---: | :---: | :---: | :---: | :---: |
| 0 | $-4$ | $2$ | $14$ | $18$ | $0$ |
| 1 | $-2$ | $16$ | $32$ | $18$ | $0$ |
| 2 | $14$ | $48$ | $50$ | $18$ | $0$ |
| 3 | $62$ | $98$ | $68$ | $18$ | |
| 4 | $160$ | $166$ | $86$ | | |
| 5 | $326$ | $252$ | | | |
| 6 | $578$ | | | | |

$\Delta^3$ sütunu sabit ($18$), $\Delta^4$ sıfırdır; veri 3. dereceden bir polinomdan gelir. $h=1$, $x_0=0$ için (ara adım eklendi):

$$f(x)=-4+2x+\frac{14}{2}x(x-1)+\frac{18}{6}x(x-1)(x-2)=3x^3-2x^2+x-4$$

$f(4)=192-32+4-4=160$. Tabloda zaten olan $x=4$ değerinin sorulmasının amacı, programın bilinen bir sonucu verip vermediğini görmekti. Bir program fark tablosunu doğru kurduğu halde $f(4)=448$ verdi (ekrandan, 00:35:00); demek ki hata tabloda değil, polinomun hesaplandığı kısımdaydı. Diğer programlar $160$ buldu (ekrandan, 03:00:00).

### 7.3 İkinci test tablosu

İkinci tablo, $x$ değerleri sıfırdan başlamayan ve büyük olan bir örnektir (00:40:33):

| $x$ | 1891 | 1901 | 1911 | 1921 | 1931 |
| :---: | :---: | :---: | :---: | :---: | :---: |
| $y$ | 46 | 66 | 81 | 93 | 101 |

Farklar (ara adım eklendi): $\Delta y_0=20$, $\Delta^2y_0=-5$, $\Delta^3y_0=2$, $\Delta^4y_0=-3$; $h=10$. İstenen değer $f(1895)\approx54.85$'tir (54.8528). Programların çoğu bu değeri buldu.

Bazı programlar birinci tabloda doğru çalışıp burada yanlış sonuç verdi ya da tersi oldu. Hoca, üç değer için çalışıp beş değer için çalışmamanın kabul edilemeyeceğini söyledi. Olası nedenlerden biri olarak sayılar çok büyüdüğü için tam sayı (int) bir değişkene sığmamasını gösterdi ve kodun adım adım izlenmesini (trace) önerdi. Bir öğrenci sonradan kodunda bir yazım hatası bulduğunu söyledi.

Bir denemede $1895$ yerine yanlışlıkla $1995$ girildi ve sonuç negatif çıktı. Hoca sonucun neden eksi çıktığını sordu ve öğrenciden bunun analizini istedi.

> **Ders sonrası not:** $1995$ tablonun dışındadır, yani bu bir ekstrapolasyondur. Beş noktadan geçen 4. dereceden polinomun baş katsayısı $\Delta^4y_0/(4!\,h^4)<0$ olduğundan tablodan uzaklaştıkça değer negatife düşer; python ile $f(1995)\approx-476.27$ bulunur. Negatif sonuç programın hatası değildir, büyük olasılıkla doğru hesaplanmıştır.

### 7.4 Programın esnekliği

Hoca bir programda aynı $x$, $y$ tablosu için başka bir noktanın değerini sormak istedi; program her seferinde bütün tablonun yeniden girilmesini istiyordu. Hoca, programın böyle esnek olması gerektiğini, aynı veriyle başka noktaların da sorulabilmesi gerektiğini söyledi. Bir programın bulduğu polinomu yazdırıp istenen noktadaki değeri yazdırmadığı görülünce hoca bu değerin de ekrana yazdırılmasını istedi.

İnternette çok kısa bir Gregory-Newton kodu gördüğünü ve nasıl çalıştığını anlamadığını söyleyen bir öğrenciye hoca, bazı kodların dinamik programlama kullandığını, böyle yazılmış kodların farklı bir stili olduğu için anlaşılmasının zor olabileceğini söyledi.

## 8. Sayısal İntegral: Trapez ve Simpson

### 8.1 Formüller

Aralık $[a,b]$, aralık sayısı $n$, $h=(b-a)/n$, $f_i=f(a+ih)$ olmak üzere:

$$\text{Trapez: } I\approx h\left[\frac{f_0+f_n}{2}+\sum_{i=1}^{n-1}f_i\right]$$

$$\text{Simpson 1/3: } I\approx\frac{h}{3}\left[f_0+4(f_1+f_3+\cdots)+2(f_2+f_4+\cdots)+f_n\right]$$

$$\text{Simpson 3/8: } I\approx\frac{3h}{8}\left[f_0+3f_1+3f_2+2f_3+3f_4+3f_5+2f_6+\cdots+f_n\right]$$

Bir trapez programında formüldeki iki terim ayrı ayrı hesaplanıp toplandıktan sonra $h$ ile çarpılıyordu; hoca bunun da doğru bir yol olduğunu kabul etti. Bir Simpson programı uç noktalar için katsayıyı $1$, iç noktalarda sayaç çiftse $2$, tekse $4$ alıp sonunda $h/3$ ile çarpıyordu (ekrandan, 02:50:00).

### 8.2 Birinci test fonksiyonu

Test fonksiyonu (ekrandan, 00:50:00):

$$f(x)=2x^5-3x^2+3,\qquad [1,4]$$

Gerçek değer (ara adım eklendi):

$$\int_1^4(2x^5-3x^2+3)\,dx=\left[\frac{x^6}{3}-x^3+3x\right]_1^4=1365-63+9=1311$$

| Yöntem | $n$ | Sonuç |
| :--- | :---: | :---: |
| Trapez | 3 | $1519.5$ |
| Trapez | 6 | $1363.59$ |
| Simpson 1/3 | 6 | $1311.625$ |
| Simpson 3/8 | 6 | $1312.41$ |

Hoca Simpson için önce $n=3$ verdi. Program "Bu yöntemde aralık sayısı çift girilmelidir" uyarısıyla yeniden sordu (ekrandan, 00:50:00). Hoca bu kontrolü unuttuğunu söyleyip öğrenciyi takdir etti ve $n=6$ verdi. Hoca Simpson için 1/3 ya da 3/8 kuralının fark etmeyeceğini, ikisinin de yakın sonuç vereceğini söyledi. Simpson sonuçları gerçek değere çok yakın, trapez sonuçları ise uzaktır; $n$ arttıkça trapez de gerçek değere yaklaşır.

### 8.3 İkinci test fonksiyonu

$$f(x)=x^2+2x,\qquad [1,3],\qquad n=6$$

- Simpson 1/3: $16.6667$
- Trapez: $16.7037$
- Gerçek değer: $\frac{27-1}{3}+(9-1)=16.6667$

Simpson kuralı ikinci dereceden bir polinomu tam integre ettiği için sonuç gerçek değerle aynıdır.

## 9. Gauss Eliminasyonu

Gauss eliminasyonunda sistem önce üst üçgen matrise çevrilir, sonra son bilinmeyenden başlanarak geri yerine koyma ile çözülür. Hoca bir programda üst üçgen hale gelmiş matrisin ara adımlarda yazdırılıp yazdırılmadığını ve köklerin sondan başa doğru bulunup bulunmadığını sordu.

Test sistemi (02:13:26):

$$\begin{aligned}x+y+z&=25\\5x+3y+2z&=0\\y-z&=6\end{aligned}$$

Çözüm (python ile): $x=-26.2$, $y=28.6$, $z=22.6$. Hoca elindeki çözümde sonuç yazmadığını söyleyip programın sonucunu kontrol etti: üçüncü denklemden $y-z=28.6-22.6=6$ tuttuğunu gördü.

## 10. Gauss-Seidel Yöntemi

### 10.1 Yöntem

Gauss-Seidel'de her denklem köşegendeki bilinmeyen için çözülür ve iterasyonda bulunan en yeni değerler hemen kullanılır:

$$x_i^{(k+1)}=\frac{1}{a_{ii}}\left(b_i-\sum_{j<i}a_{ij}x_j^{(k+1)}-\sum_{j>i}a_{ij}x_j^{(k)}\right)$$

Yakınsama için köşegende mutlak değerce en büyük katsayıların bulunması istenir. Programlar bu yüzden önce satırların yerini değiştirdi. Bir program her sütunda en büyük elemanı bulup onu köşegene getiriyor, sonra yerini sabitliyordu. Bir başkası köşegen elemanının mutlak değerini altındaki elemanlarla karşılaştırıp küçükse satırları değiştiriyordu.

### 10.2 Eşit büyüklükte katsayılar sorunu

Hoca önce Gauss eliminasyonundaki sistemi Gauss-Seidel programına verdi ($x+y+z=25$, $5x+3y+2z=0$, $y-z=6$; ekrandan, 01:00:00). Programlar burada sorun çıkardı. Öğrenciler nedeni şöyle açıkladı: iki farklı denklemde en büyük katsayı aynı sütuna denk geliyor (birinci ve üçüncü denklemde ikinci sütundaki katsayılar eşit), satırları sıralama algoritması bu durumda doğru bir düzen kuramıyor. Hoca bu sistemin "gıcık" bir sistem olduğunu kabul etti, başka bir sisteme geçti ve bu durumun kodda ayrıca kontrol edilmesini istedi.

> **Ek bilgi (derste anlatılmadı):** Bu sistemde hiçbir satır sıralamasında bütün satırlar köşegen baskın olmaz; örneğin $5x+3y+2z=0$ satırı birinci sıraya alınsa bile $x+y+z=25$ satırında köşegendeki $1$, diğer katsayıların toplamı olan $2$'den küçük kalır. Köşegen baskın olmayan sistemlerde Gauss-Seidel yakınsamayabilir.

### 10.3 Üç bilinmeyenli test

Test sistemi (01:30:10, ekrandan 01:30:00):

$$\begin{aligned}5x-2y+3z&=-1\\-3x+9y+z&=2\\2x-y-7z&=3\end{aligned}$$

Başlangıç değerleri $(0,0,0)$. İterasyonlar (ara adım eklendi):

| $k$ | $x$ | $y$ | $z$ | en büyük fark |
| :---: | :---: | :---: | :---: | :---: |
| 1 | $-0.200000$ | $0.155556$ | $-0.507937$ | $0.5079$ |
| 2 | $0.166984$ | $0.334321$ | $-0.428622$ | $0.3670$ |
| 3 | $0.190901$ | $0.333481$ | $-0.421668$ | $0.0239$ |
| 4 | $0.186393$ | $0.331205$ | $-0.422631$ | $0.0045$ |
| 5 | $0.186061$ | $0.331202$ | $-0.422726$ | $0.00033$ |
| 6 | $0.186116$ | $0.331230$ | $-0.422714$ | $0.000055$ |
| 7 | $0.186121$ | $0.331231$ | $-0.422713$ | $0.000005$ |

Sonuç: $x=0.186120$, $y=0.331230$, $z=-0.422713$. Programlar bu değerleri buldu.

### 10.4 Durma koşulu

Bir program iterasyon sayısını kullanıcıdan istiyordu; hoca $30$ verdi. Çıktıda belli bir adımdan sonra bütün değerlerin aynı tekrar ettiği görüldü. Hoca, iterasyon sayısının sorulmaması gerektiğini, art arda bulunan kökler arasındaki fark $\varepsilon$'dan küçük ya da eşit olunca durulması gerektiğini söyledi: "Bu adımdan sonrası gereksiz yapılmış; o yüzden her adımda bu farkı hesap etmemiz lazım." Öğrenci diğer yöntemlerde böyle yaptığını, burada iterasyon sayısı sorduğunu söyledi ve kodu değiştireceğini belirtti.

Doğru durma koşulu kullanan bir programda bir değişken "devam" bayrağı olarak tutuluyordu: farklardan biri hata sınırından büyükse bayrak $1$ yapılıyor ve `while` döngüsü sürüyordu.

### 10.5 İki bilinmeyenli test

$$2x+5y=16,\qquad 3x+y=11$$

Başlangıç $(1,1)$. Program satırları köşegen baskın olacak şekilde ($3x+y=11$ önce) sıraladı ve sonucu $x=3$, $y=2$ buldu. Hoca, fark kontrolü yapıldığı için programın $60$ iterasyon dolmadan durduğunu gösterdi. Satırlar sıralanınca iterasyon ilk adımda $(3.333,\ 1.867)$, üçüncü adımda $(3.006,\ 1.998)$ olur (ara adım eklendi).

## 11. Program Yazarken Dikkat Edilecekler

Oturum boyunca hocanın programlar üzerine yaptığı genel yorumlar şunlardır:

- **Bilinen sonuçla test:** Program önce sonucu bilinen bir girdiyle denenmeli. Tabloda olan bir $x$ değeri, kökü bilinen bir polinom ya da türevi elle kolayca alınan bir fonksiyon iyi testlerdir.
- **Uç durumlar:** Uç noktaların kök olması, aralıkta hiç kök olmaması ya da birden fazla kök olması, köşegene sıfır gelmesi, eşit büyüklükte katsayılar gibi durumlar ayrıca düşünülmeli. Bir öğrenci birim testleri yazmasına rağmen bu durumların aklına gelmediğini söyledi; hoca, insanın genelde sonuca odaklı yazdığını, böyle bir hatayı bir kez görünce unutmayacağını söyledi.
- **Açıklayıcı mesajlar:** Program yalnız "hata" dememeli, nedeni ve kullanıcının ne yapması gerektiğini söylemeli.
- **Esneklik:** Aynı veri için farklı sorgular yapılabilmeli; girilen aralığın sırası program içinde düzeltilebilmeli.
- **İterasyon sonu:** Sabit iterasyon sayısı yerine $\varepsilon$ ile fark kontrolü kullanılmalı.
- **Adım adım izleme:** Bir girdide çalışıp diğerinde çalışmayan bir program için kod adım adım izlenmeli; değişken türleri (int taşması gibi) kontrol edilmeli.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:03:58): $\begin{bmatrix}1&2&3\\4&5&6\\7&2&9\end{bmatrix}$ matrisinin tersini bulunuz.

> **Çözüm:** $\det=-36$. $A^{-1}=\begin{bmatrix}-11/12&1/3&1/12\\-1/6&1/3&-1/6\\3/4&-1/3&1/12\end{bmatrix}$. Programlar $-0.92,\ 0.33,\ 0.08,\ \dots$ değerlerini verdi.

**Soru 2** (derste sözlü, 01:41:05): $\begin{bmatrix}1&3&5&9\\1&3&1&7\\4&3&9&7\\5&2&0&9\end{bmatrix}$ matrisinin tersini bulunuz.

> **Çözüm:** $\det=-376$. İlk satır $(-13/47,\ 2/47,\ 7/47,\ 6/47)\approx(-0.277,\ 0.043,\ 0.149,\ 0.128)$; son eleman $9/94\approx0.096$. Gauss-Jordan ile çözülürken ilk adımdan sonra $a_{22}=0$ olur, satır değiştirme gerekir.

**Soru 3** (derste sözlü, 00:07:25): $f(x)=x^2-4x-5$ fonksiyonunun bir kökünü Newton-Raphson yöntemiyle $x_0=-3$, $\varepsilon=0.001$ alarak bulunuz.

> **Çözüm:** $x_1=-1.4$, $x_2=-1.0235$, $x_3=-1.00009$, $x_4=-1.0000000$. Kök $-1$, dördüncü iterasyonda bulunur.

**Soru 4** (derste sözlü, 00:14:07): $f(x)=-0.1x^4-0.15x^3-0.5x^2-0.25x+1.2$ fonksiyonunun $x=1$ noktasındaki türevini $h=0.25$ ile ileri, geri ve merkezi farkla bulunuz.

> **Çözüm:** İleri fark $-2.5234$, geri fark $-1.7453$, merkezi fark $-2.1344$. Gerçek değer $f'(1)=-2.1$; merkezi fark en yakın sonuçtur.

**Soru 5** (derste sözlü, 00:27:54): $f(x)=x^3-x^2-x-1$ fonksiyonunun $x=1$ noktasındaki türevini merkezi farkla $h=0.25$ alarak bulunuz.

> **Çözüm:** $\frac{f(1.25)-f(0.75)}{0.5}=0.0625$. Gerçek değer $f'(1)=0$; $h$ küçüldükçe merkezi fark sıfıra yaklaşır.

**Soru 6** (derste sözlü, 00:24:48 ve 01:08:54): $x^3+x^2-9x-9$ polinomunun kökünü ikiye bölme ve regula falsi ile şu aralıklarda arayınız: $[-5,-2]$, $[8,11]$, $[-3,3]$, $[-5,0]$.

> **Çözüm:** $[-5,-2]$: kök $-3$. $[8,11]$: $f(8)=495$, $f(11)=1344$, işaret değişmez, kök yoktur. $[-3,3]$: iki uç da köktür ($f=0$); kontrol $f(a)f(b)\le0$ ile yapılırsa bu yakalanır. $[-5,0]$: $f(-5)=-64$, $f(0)=-9$; aralıkta iki kök ($-3$ ve $-1$) olduğu için işaret aynıdır, aralığın daraltılması gerekir.

**Soru 7** (derste sözlü, 00:34:08): $x=0,1,\dots,6$ için $y=-4,-2,14,62,160,326,578$ verilmiştir. Gregory-Newton enterpolasyonuyla $f(4)$'ü bulunuz.

> **Çözüm:** $\Delta y_0=2$, $\Delta^2y_0=14$, $\Delta^3y_0=18$, $\Delta^4y_0=0$. $f(x)=3x^3-2x^2+x-4$, $f(4)=160$.

**Soru 8** (derste sözlü, 00:40:33): $x=1891,1901,1911,1921,1931$ için $y=46,66,81,93,101$ verilmiştir. $f(1895)$'i Gregory-Newton enterpolasyonuyla bulunuz.

> **Çözüm:** $h=10$, $\Delta y_0=20$, $\Delta^2y_0=-5$, $\Delta^3y_0=2$, $\Delta^4y_0=-3$. $s=(1895-1891)/10=0.4$ ile $f(1895)\approx54.85$.

**Soru 9** (derste sözlü, 00:48:40): $\int_1^4(2x^5-3x^2+3)\,dx$ integralini $n=6$ ile Simpson ve trapez yöntemleriyle hesaplayınız.

> **Çözüm:** Simpson 1/3: $1311.625$; Simpson 3/8: $1312.41$; trapez: $1363.59$. Gerçek değer $1311$.

**Soru 10** (derste sözlü, 02:50:44): $\int_1^3(x^2+2x)\,dx$ integralini $n=6$ ile Simpson ve trapez yöntemleriyle hesaplayınız.

> **Çözüm:** Simpson: $16.6667$ (tam değer); trapez: $16.7037$.

**Soru 11** (derste sözlü, 02:13:26): $x+y+z=25$, $5x+3y+2z=0$, $y-z=6$ sistemini Gauss eliminasyonuyla çözünüz.

> **Çözüm (derste verilmedi):** $x=-26.2$, $y=28.6$, $z=22.6$ (python ile doğrulandı). Derste yalnız $y-z=6$ kontrol edildi.

**Soru 12** (derste sözlü, 01:30:10): $5x-2y+3z=-1$, $-3x+9y+z=2$, $2x-y-7z=3$ sistemini Gauss-Seidel yöntemiyle $(0,0,0)$'dan başlayarak çözünüz.

> **Çözüm:** $x=0.186120$, $y=0.331230$, $z=-0.422713$ (yedinci iterasyonda 6 basamak doğruluk).

**Soru 13** (derste sözlü, 02:10:21): $2x+5y=16$, $3x+y=11$ sistemini Gauss-Seidel yöntemiyle çözünüz.

> **Çözüm:** Satırlar köşegen baskın olacak şekilde sıralanır ($3x+y=11$ önce). Çözüm $x=3$, $y=2$.

## Dersin Toparlaması

Bu oturumda dönem boyunca görülen kök bulma, doğrusal sistem çözme, sayısal türev, sayısal integral ve enterpolasyon yöntemlerinin programları, sonucu bilinen test girdileriyle sınandı. Denemeler, yöntemlerin kâğıt üzerindeki halinin programa dökülürken ortaya çıkan zayıf noktalarını gösterdi: kapalı yöntemlerde uç noktaların kök olması ve aralıkta birden fazla kök bulunması, Gauss-Jordan'da köşegene sıfır gelmesi, Gauss-Seidel'de köşegen baskın sıralamanın kurulamaması ve iterasyonun nasıl durdurulacağı. Sayısal türevde merkezi farkın daha doğru olduğu, Simpson kuralının trapezden çok daha iyi sonuç verdiği ve $n$'nin çift olması gerektiği örneklerle görüldü.

Hocanın genel mesajı, bir programın yalnız tek bir örnekte doğru sonuç vermesinin yetmediği, uç durumların kontrol edilmesi, hata mesajlarının açıklayıcı olması ve iterasyonlu yöntemlerde $\varepsilon$ tabanlı durma koşulu kullanılması gerektiğiydi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
