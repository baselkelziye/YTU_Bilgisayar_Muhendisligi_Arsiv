# Ders 3 Genişletilmiş Notu: Kök Bulma Yöntemleri (Regula Falsi, Newton-Raphson, Kiriş, Sabit Nokta İterasyonu) ve Matrislere Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Reel Kökün Varlığı: Ekseni Kesmeyen Fonksiyonlar
- 2. Kök Bulma Probleminin Tekrarı
- 3. İkiye Bölme Yönteminin Tekrarı
- 4. Regula Falsi Yöntemi
- 5. Fonksiyonu Programda Saklamak ve Değerlendirmek
- 6. Newton-Raphson Yöntemi
- 7. Bir Uygulama: Kutu Problemi
- 8. Newton-Raphson'un Taylor Serisinden Türetilmesi
- 9. Kiriş (Sekant) Yöntemi
- 10. Tekrarlama (Sabit Nokta İterasyonu) Yöntemi
- 11. Yöntemlerin Karşılaştırılması ve Yardımcı Kaynaklar
- 12. Doğrusal Denklem Sistemlerine ve Matrislere Giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. Reel Kökün Varlığı: Ekseni Kesmeyen Fonksiyonlar

Hoca derse, bir önceki dersin sonunda sorulan bir soruyu cevaplayarak başladı. Ara değer teoremine göre $a$ ve $b$ noktalarındaki görüntülere bakılır; $f(a)\cdot f(b) < 0$ ise, yani fonksiyon iki nokta arasında işaret değiştiriyorsa ("zero crossing"), aralıkta bir kök vardır. Soru şuydu: Bu şart sağlanmazsa bu yöntemler işe yarar mı?

Hoca bunu bir parabolle açıkladı: $f(x) = x^2 + 5$. Bu parabolün tepe noktası $y = 5$'tedir ve $x$ eksenini hiç kesmez (ekrandan, 02:05:00). Sıfıra eşitlenince $x^2 = -5$ çıkar. Bir sayının karesi hiçbir zaman negatif olmadığı için reel sayılarda böyle bir çözüm yoktur; çözüm sanaldır. İkiye bölme, regula falsi ve diğer yöntemler reel sayılardaki çözümü bulan yöntemlerdir; bu yüzden fonksiyonun $x$ eksenini bir yerde kesmesi gerekir. Bu sonuç yalnız ikinci ya da üçüncü dereceden fonksiyonlar için değil, bütün fonksiyonlar için geçerlidir: Grafik $x$ eksenini kesmiyorsa reel çözüm yoktur.

Böyle bir denklemin çözümü $a + bi$ biçiminde, hem reel hem sanal kısmı olan bir sayıdır. Hoca sanal sayıyı bir benzetmeyle anlattı: Bir kareyi tek bir sayıyla (kenar uzunluğu) ifade edebilirsiniz, ama bir dikdörtgen için iki boyutlu bir bilgiye ihtiyaç vardır. Sayıları da bazen iki boyutlu ifade etmek gerekir. $\sqrt{-1}$ reel sayılarda tanımlı olmadığı için ona yeni bir tanım yüklenmiş ve $i$ denmiştir; bu aslında iki boyutlu bir sayı gösterimidir.

## 2. Kök Bulma Probleminin Tekrarı

Kök bulmada denklem $f(x) = 0$ biçiminde verilir. Slayttaki tanım şöyledir: Sürekli bir $f(x)$ fonksiyonu verildiğinde $f(r) = 0$ yapan $r$ değerini bulma problemine kök bulma problemi denir (ekrandan, 00:15:00). Genelde tek bilinmeyenli denklemlerle uğraşılır. Denklem çarpanlarına ayrılabiliyorsa kök bulmak kolaydır, ama ayrılamayan durumlar için sayısal yöntem gerekir.

Grafikte kökler fonksiyonun $x$ eksenini kestiği ya da ona değdiği noktalardır. Katlı köklerde fonksiyon eksene değip geri döner; her durumda ortak nokta fonksiyonun sıfıra değmesidir.

Hoca, analitik çözümü bulunamayan ama sayısal çözümü mümkün yaygın bir örnek gösterdi: $e^{-x} - x = 0$. Bu eşitlik $e^{-x} = x$ diye yazılınca kök, $y = x$ doğrusu ile $y = e^{-x}$ eğrisinin kesiştiği noktadır. Bu fikir, dersin sonundaki sabit nokta iterasyonunda yeniden karşımıza çıkar.

Yöntemler açık ve kapalı yöntemler olarak ayrılmıştı. Durma koşulu için farklı yakınsama ölçüleri vardır: bağıl hataya göre (doğrusal) ya da gerçek çözümle bulunan çözüm arasındaki farkın karesine göre (kuadratik) vb. Hoca derste anlatılan ölçülerin yeterli olduğunu söyledi.

## 3. İkiye Bölme Yönteminin Tekrarı

İkiye bölme (bisection) yönteminde $a$ ve $b$ arasında işaret değişimi varsa aralık yarılana yarılana küçültülür. Fonksiyonun aralıkta birden fazla kökü varsa (örneğin dört kök), yöntem bunlardan birini bulur.

Algoritmada bir döngü vardır. Döngü orta noktayı bulur; kök orta noktanın $a$ tarafındaysa $b$, $b$ tarafındaysa $a$ güncellenir (ekrandan, 00:20:00). Slayttaki şekilde her adımda işaretlere ($+$, $-$) bakılarak kökün bulunduğu yarı seçilir. Bir durma koşulu olarak $a$ ile $b$ sınırlarının birbirine eşit olması ya da birbirini geçmesi düşünülebilir; bu durumda köke yaklaşılmış demektir. Her adımda ayrıca belli bir $\varepsilon$ değerine ulaşılıp ulaşılmadığına bakılır.

İlk adımda aralığın yarısı elenir, sonra onun yarısı, sonra onun yarısı; bu iş hızlanmış gibi görünür. Yine de yöntemin dezavantajı yakınsamasının yavaş olmasıdır. Hoca bunu şöyle açıkladı: Reel sayılar sonlu bir küme değildir; $\log n$ karmaşıklıkla çalışsanız bile sonsuz bir küme üzerinde yapılan bu işlem yavaş kalır. Uygulaması ise kolaydır.

## 4. Regula Falsi Yöntemi

### 4.1 Fikir

Regula falsi'de de $a$ ve $b$ noktalarından başlanıp yeni bir $c$ noktası bulunur. İkiye bölmede $c$, $a$ ile $b$'nin tam ortasıydı. Burada buna gerek görülmez; daha hızlı ilerlemek için doğrusal enterpolasyon, yani iki noktası bilinen doğru denklemi kullanılır. $(a, f(a))$ ve $(b, f(b))$ noktalarından geçen doğrunun $x$ eksenini kestiği nokta yeni $c$ noktasıdır (ekrandan, 00:25:00).

### 4.2 $c$ noktasının çıkarılması

İki noktası bilinen doğru denklemi analitik geometriden bilinir:

$$\frac{y - y_2}{x - x_2} = \frac{y_2 - y_1}{x_2 - x_1}$$

Burada $x_1 = a$, $y_1 = f(a)$, $x_2 = b$, $y_2 = f(b)$ konur. Bunların hepsi bilinen değerlerdir.

**Soru:** Soldaki $x$, $x_1$ mi demek? **Cevap:** Hayır. Soldaki $x$ ve $y$ doğru denkleminin değişkenleridir. Sonuçta $y = 2x + 5$ gibi bir doğru denklemi bulunacağı için bir $y$ ve bir $x$ değişkeni olması gerekir.

Doğru birinci dereceden olduğu için $y = mx + n$ biçimindedir (tahtada $y = ax + b$ yazıldı) ve katsayılar bilinen noktalardan çıkar. $c$ noktası, doğrunun görüntüsünün sıfır olduğu noktadır. O hâlde denklemde $y$ yerine $0$, $x$ yerine $c$ konur ve $x = (y - n)/m$ ile $c$ bulunur (ekrandan, 00:30:00). Her seferinde bu türetmeyi yapmaya gerek yoktur; kodda doğrudan sonuç formülü kullanılır.

### 4.3 Güncelleme kuralları

Slayttaki kurallar şöyledir (ekrandan, 00:25:00):

- $f(a)\cdot f(b) < 0$ ise $c = \dfrac{b\,f(a) - a\,f(b)}{f(a) - f(b)}$
- $f(a)\cdot f(c) < 0$ ise $b = c$
- $f(a)\cdot f(c) > 0$ ise $a = c$
- $f(a)\cdot f(b) = 0$ ise $a$ ya da $b$'den biri ya da ikisi de kök olabilir.

Hoca şekil üzerinde şöyle anlattı: $f(c)$ negatif, $f(a)$ da negatif. İki negatif değer arasında kök olmayacağı için $a$ noktası $c$'ye kayar. $f(b)$ pozitif olduğu için kök $c$ ile $b$ arasındadır. Sonra yeni $a$ ile $b$ arasında yeniden bir $c$ bulunur ve algoritma böyle devam eder.

> **Hocanın vurgusu:** Bu doğru denklemi mantığı birazdan başka yöntemlerde de karşımıza çıkacak; bu yüzden iyi anlaşılması gerekiyor.

### 4.4 Örnek

$f(x) = x^3 - 2x^2 - 5$ fonksiyonunun en az bir kökünü $[2,3]$ aralığında $0{,}01$ hata ile bulunuz (ekrandan, 00:35:00).

- 1. adım: $f$ polinom olduğu için $[2,3]$'te süreklidir. $f(2) = 8 - 8 - 5 = -5$, $f(3) = 27 - 18 - 5 = 4$. $f(2)\cdot f(3) < 0$ olduğu için bu aralıkta kesinlikle kök vardır.
- 2. adım: $a = 2$ $(-)$, $b = 3$ $(+)$.
  - $x_1 = \dfrac{a\,f(b) - b\,f(a)}{f(b) - f(a)} = \dfrac{2\cdot 4 - 3\cdot(-5)}{4 - (-5)} = \dfrac{8 + 15}{4 + 5} = \dfrac{23}{9} \approx 2{,}556$
  - $f(2{,}556) \approx -1{,}3676$ (negatif).
  - $f(2)$ negatif, $f(2{,}556)$ negatif, $f(3)$ pozitif; kök $[2{,}556,\ 3]$ aralığındadır.

Hoca, ikiye bölme yapılsaydı ilk adımda $2{,}5$'e gelineceğini, regula falsi ile bunun biraz ilerisine geçildiğini belirtti. Bu formül, slayttaki $c$ formülünün pay ve paydası $-1$ ile çarpılmış hâlidir; ikisi aynıdır. Kök $x$ ile gösterilmiş, adımlar $x_1, x_2, x_3, \ldots$ diye ilerler.

> **Ders sonrası not:** Örnek derste ilk adımdan sonra bırakıldı. Python ile devam ettirildiğinde yinelemeler $2{,}6691$, $2{,}6873$, $2{,}6901$, $2{,}6906$ biçiminde ilerler ve kök $\approx 2{,}6906$ çıkar.

## 5. Fonksiyonu Programda Saklamak ve Değerlendirmek

Hoca, bu yöntemler kodlanırken çıkacak bir soruya değindi: Fonksiyon kullanıcıdan alınır; peki $f(2) = -5$ değeri programda nasıl hesaplanır?

Bir polinom katsayıları ve dereceleriyle bir dizide saklanırsa, verilen bir $x$ değeri için sonucu hesaplayan ayrı bir fonksiyon yazılır: fonksiyon değerlendirme (function evaluation) ya da polinom değerlendirme. Bu zor bir iş değildir. Hoca, polinomu saklamanın başka bir yolunu (yapı, `struct` değişkenleri) ileride anlatacağını söyledi.

Asıl zorluk, denklemi kullanıcıdan metin olarak almaktır (örneğin `x^3 - 2x^2`). C'de metin `scanf` gibi bir fonksiyonla alınır ve bir dizgide saklanır; ama program bunun polinom mu, sinüs mü, üstel mi olduğunu bilmez. Bunu ayrıştırmak için metin işleme gerekir; bu ayrıştırmaya tokenization denir. Karakter karakter okurken bir `x`, ardından `^` görülünce bunun üstel bir ifade mi, polinom mu olduğuna karar vermek gerekir; bu birçok `if` ve `case` ister. $x^{\sin x}$ gibi fonksiyonlar elbette vardır, ama küçük ölçekte üsse sabit sayı gibi basit ifadeler geleceği varsayılır. Hoca, bu basit hâliyle işin rahatça yapılabileceğini söyledi.

## 6. Newton-Raphson Yöntemi

### 6.1 Kapalı yöntemlerden açık yöntemlere

Kapalı yöntemlerde belirlenen $[a,b]$ aralığının dışına çıkılmaz. Bu güzel bir özelliktir: Aralıkta kök varsa kesinlikle bir şey bulunur. Ama bulmak zaman alabilir; durma koşulu çok uzayabilir. Bunun yerine Newton-Raphson, kiriş ve sabit nokta iterasyonu gibi açık yöntemlere bakılır.

### 6.2 Geometrik fikir

Newton-Raphson $x_0$ başlangıç değerinden başlar, $x_0$'dan $x_1$'i, $x_1$'den $x_2$'yi bulur. Regula falsi'deki doğrusal enterpolasyonun yerine burada türev kullanılır: Fonksiyonun $x_0$'daki türevi, o noktadan çizilen teğetin eğimidir. Teğet doğrusunun $x$ eksenini kestiği nokta bir sonraki kök değeridir (ekrandan, 00:45:00).

Hoca, burada da bir doğru çizildiğini ama iki noktası bilinen doğru denkleminin kullanılamadığını gösterdi (ekrandan, 00:40:00). Elimizde tek nokta vardır: $(x_0, f(x_0))$. Doğru denklemindeki $x_2$ ve $y_2$ belli değildir; bu yüzden o denklem yazılamaz. Bunun yerine fonksiyonun analitik türevi alınır (sayısal türev değil). Türev de bir fonksiyondur; $x_0$ yerine konunca teğetin eğimi (yani teğetin eksenle yaptığı açı) bulunur. Doğru denklemine konacak eksik bilgi böylece dolaylı yoldan elde edilir.

Eğimi bilinen doğru denklemi kullanılır (ekrandan, 00:45:00):

$$y - y_0 = m(x - x_0) \quad\Rightarrow\quad y - f(x_0) = f'(x_0)(x - x_0)$$

$x_0$ ve $f(x_0)$ bilinir, eğim $f'(x_0)$ türevden gelir. Teğetin $x$ eksenini kestiği yerde $y = 0$ konur ve düzenlenince yineleme formülü çıkar:

$$x_{i+1} = x_i - \frac{f(x_i)}{f'(x_i)}$$

$x_1$ bulunduktan sonra aynı işlem $x_1$'deki türevle tekrarlanıp $x_2$, $x_3$, ... bulunur.

### 6.3 Sakıncaları

**Soru:** Bu yöntemin sıkıntısı ne olabilir? **Cevap:** Bazı fonksiyonların analitik türevini almak zor olabilir; örneğin $x \sin^2 x$'in beşinci ya da $x$'inci kuvveti gibi. Bu durumda başka bir yöntem devreye girer. Hoca, yöntemlerin sanki birbirinin açıklarını kapatmak için geliştirildiğini, hem matematiksel hem algoritmik iyileştirmeler yapıldığını söyledi.

### 6.4 Durma koşulu ve ıraksama kontrolü

Köke yaklaşılıyorsa $x_0$ ile $x_1$ arasındaki fark, sonra $x_1$ ile $x_2$ arasındaki fark sürekli azalır. Bu fark $|x_{i+1} - x_i|$ yaklaşık sıfıra ya da belli bir $\varepsilon$'a ulaşınca durulur. Bir öğrenci gerçek köke olan uzaklığa bakılmasını önerdi; hoca bunun gerçek kök biliniyorsa doğru olduğunu, ama gerçek kök normalde bilinmediği için ardışık kökler arasındaki farka bakıldığını söyledi.

Yöntemin bir dezavantajı ıraksayabilmesidir (divergence). Iraksamada $|x_{i+1} - x_i|$ azalmak yerine artar. Bu genelde yanlış bir başlangıç noktasından kaynaklanır; bazı fonksiyonlarda teğet her çizildiğinde kökten daha uzağa gidilir.

Iraksama algoritmik olarak şöyle kontrol edilebilir: Her yinelemedeki fark ($e_1 = |x_{i+1} - x_i|$, $e_2 = |x_{i+2} - x_{i+1}|$, ...) bir dizide saklanır. Dizi artıyorsa (önce küçük hata, sonra giderek büyüyen hata) sonuçtan uzaklaşılıyordur. Azalıyorsa istenen sonuca gidiliyordur.

Hoca, ardışık fark koşulunun pek tavsiye edilen bir durma koşulu olmasa da hayatın birçok yerinde karşımıza çıkacağını ekledi.

### 6.5 Kodda türev

Polinomun türevini programda hesaplamak kolaydır: Üs bir azaltılır, katsayıyla çarpılır, yeni bir fonksiyon elde edilir. Polinom dışı bir fonksiyon için öğrenciler Taylor serisi gibi sayısal türev yollarını önerdi. Hoca bunların türevin sayısal değerini bulan yöntemler olduğunu, ileride konuşulacağını söyledi. Sembolik türev alan kütüphaneler (örneğin Python'da) vardır, ama C'de kullanılamaz. Bu yüzden küçük ölçekli bir programda Newton-Raphson kullanılacaksa kullanıcıdan fonksiyonun türevi de fonksiyon olarak alınır; örneğin $x^2 + 5$ verildiyse $2x$ de verilir. Hoca bunun gerçek hayatta anlamsız olacağını, burada ölçek küçük olduğu için yapıldığını belirtti.

### 6.6 Ekrandaki yineleme örneği

Slayttaki örnekte $x_0 = 0$'dan başlanmış ve $x_1 = 0{,}42857\ldots$ bulunmuştur. $0$ ile $0{,}4$ arasındaki fark durma eşiğinden büyük olduğu için devam edilir (ekrandan, 00:50:00):

$$x_2 = x_1 - \frac{f(x_1)}{f'(x_1)} = 0{,}42857\ldots - \frac{-1{,}20699\ldots}{8{,}55402\ldots} = 0{,}56972383\ldots$$

Hata $|0{,}56972383 - 0{,}42857142| \approx 0{,}141$, $10^{-6}$'dan küçük değildir; bu yüzden $x_3 = x_2 - f(x_2)/f'(x_2)$ ile devam edilir. Fark önce yaklaşık $0{,}4$, sonra $0{,}1$ civarındadır; azaldığı için doğru yolda olunduğu anlaşılır. Slayttaki kural: İterasyon, ardışık iki kök değerinin mutlak değerce farkı hata miktarından küçük oluncaya kadar sürdürülür.

<!-- BELİRSİZ: Bu örneğin fonksiyonu ve aralığı karelerde görünmüyor; altyazıda yalnız "aralık sıfır ile bir" geçiyor. -->

## 7. Bir Uygulama: Kutu Problemi

### 7.1 Problem

Hoca, makine ya da inşaat mühendisliğinde bu dersin fizik, statik gibi derslerle bağlantılı olacağını; bilgisayar mühendisliğinde ise sürekli sistemler yerine basit örneklerle çalışıldığını söyledi. Amaç algoritmik çözüm üretmektir. Örnek (ekrandan, 00:55:00):

Kenar uzunluğu $a = 6$ olan bir kare, dört köşesinden $x$ uzunluğunda kesilerek üstü açık bir kutu hâline getiriliyor. Kutunun hacmini maksimum yapan $x$ değerini Newton-Raphson yöntemiyle bulunuz. Başlangıç değeri $0$, kabul edilebilir hata $0{,}001$.

Köşelerden $x$ kesilince taban kenarı $6 - 2x$, yükseklik $x$ olur:

$$V = (6 - 2x)^2 x = (36 - 24x + 4x^2)x = 4x^3 - 24x^2 + 36x$$

Slaytta ifade 4'e bölünerek $V = x^3 - 6x^2 + 9x$ diye yazılmıştır; maksimumun yeri bundan etkilenmez.

### 7.2 Türevin kökü

**Soru:** Bu problem normal kalkülüste nasıl çözülür? **Cevap:** Türev alınıp sıfıra eşitlenir (ekstremum bulma). Türevin sıfır olduğu noktalar teğetin $x$ eksenine paralel olduğu noktalardır.

Hoca önce $x_1 = 0 - f(0)/f'(0)$ yazıp $V$'nin kendisine Newton-Raphson uyguladı, sonra bunun yanlış olduğunu düzeltti: Maksimum için fonksiyonun değil, türevinin kökü gerekir. Problem böylece daha da kolaylaşır:

$$V' = 3x^2 - 12x + 9 \;\xrightarrow{\;\div 3\;}\; g(x) = x^2 - 4x + 3, \qquad g'(x) = 2x - 4$$

### 7.3 Yinelemeler

- $x_0 = 0$: $g(0) = 3$, $g'(0) = -4$, $x_1 = 0 - \dfrac{3}{-4} = 0{,}75$. Değişim $0{,}75$, durma koşulu sağlanmaz.
- $x_1 = 0{,}75$: $g(0{,}75) = 0{,}5625$, $g'(0{,}75) = -2{,}5$, $x_2 = 0{,}75 + 0{,}225 = 0{,}975$. Değişim yaklaşık $0{,}2$.
- $x_2 = 0{,}975$: $x_3 \approx 0{,}9997$ (hoca "0,99" diye okudu). Değişim yaklaşık $0{,}02$.
- $x_3$: $x_4 \approx 1{,}0000$. Değişim $0{,}001$'in altına iner; durulur.

Kök $x = 1$'dir. $V(1) = (6 - 2)^2 \cdot 1 = 16$ birim küp maksimum hacimdir.

Türevin iki kökü vardır: $x = 1$ ve $x = 3$. Matematiksel olarak 3 birim de katlanabilir gibi görünür, ama bir öğrencinin de belirttiği gibi $6 - 2\cdot 3 = 0$ olur, taban kalmaz; kutu fiziksel olarak inşa edilemez. Bu yüzden çözüm $x = 1$'dir.

> **Ders sonrası not:** Hoca türevin köklerini "eksi üç ve eksi bir" diye söyledi; $x^2 - 4x + 3 = (x - 1)(x - 3)$ olduğu için doğrusu $1$ ve $3$'tür. Ayrıca slayttaki 4'e bölünmüş $x^3 - 6x^2 + 9x$ ifadesinde $x = 1$ konursa $4$ çıkar; $16$ birim küp, bölünmemiş $V = (6 - 2x)^2 x$ ifadesinin değeridir.

> **Hocanın vurgusu:** Sınav soruları ve dersin içeriği bu ayardadır; fizik ve makine mühendisliğini ilgilendiren karmaşık modellerle uğraşılmaz, amaç algoritmik çözümdür.

## 8. Newton-Raphson'un Taylor Serisinden Türetilmesi

Aradan sonra hoca, Newton-Raphson formülünün Taylor serisinden de çıkarılabileceğini gösterdi (ekrandan, 01:10:00). Önce türevin tanımını hatırlattı: $x$'e çok küçük bir $h$ artışı verilir ve $\dfrac{f(x + h) - f(x)}{(x + h) - x}$ oranına bakılır.

Türetme şöyledir: $f(x) = 0$ aranıyor ve $h = x_1 - x_0$ alınıyor.

$$f(x_0 + h) = f(x_0) + \frac{f'(x_0)\,h}{1!} + \frac{f''(x_0)\,h^2}{2!} + \frac{f'''(x_0)\,h^3}{3!} + \cdots$$

İlk iki terim alınıp gerisi atılırsa (kesme hatası):

$$f(x_1) = f(x_0) + f'(x_0)(x_1 - x_0)$$

$x_1$ kök olacağı için $f(x_1) = 0$ konur:

$$f(x_0) + f'(x_0)(x_1 - x_0) = 0 \;\Rightarrow\; x_1 - x_0 = -\frac{f(x_0)}{f'(x_0)} \;\Rightarrow\; x_1 = x_0 - \frac{f(x_0)}{f'(x_0)}$$

Böylece $h$ aralığının başlangıç ve bitiş noktası arasındaki ilişki Taylor açılımından da ortaya çıkar. Yöntemin sıkıntısı yine türev hesabıdır, çünkü analitik işlem gerektirir. Bunun üstesinden gelmek için kiriş yöntemi kullanılır.

## 9. Kiriş (Sekant) Yöntemi

### 9.1 Fikir

Kiriş yöntemi de doğrusal olmayan ve analitik çözümü olmayan denklemler için kullanılan açık bir yöntemdir; Newton-Raphson'daki türev sorununu gidermek için geliştirilmiştir.

Bir $x_k$ noktasında fonksiyonun görüntüsü bulunabilir. Türev alınabilseydi Newton-Raphson gibi teğet çizilirdi. Türev alınamıyorsa iki noktası bilinen doğru denklemine dönülür: Türevin $x_k$'daki değerine yakın bir şey bulmak için $x_k$'nın hemen yanında ikinci bir nokta ($x_{k-1}$) seçilir. İki noktanın görüntüleri bilindiği için bu iki noktadan geçen bir doğru (kiriş) çizilebilir. Kiriş uzatılınca $x$ eksenini kestiği nokta ($y = 0$ konarak bulunur) $x_{k+1}$ olur. Sonra en eski nokta devreden çıkarılır, $x_k$ ile $x_{k+1}$'den geçen yeni kiriş çizilir ve böyle köke yaklaşılır (ekrandan, 01:15:00). Slayttaki şekilde birinci kiriş "Secant 1", ikincisi "Secant 2" diye gösterilmiştir.

### 9.2 Formül

Slayttaki adımlar (ekrandan, 01:15:00 ve 01:20:00):

- $f'(x_k)$ türev ifadesi yerine fonksiyonun $x_k$ noktasındaki teğetinin eğim değeri konur.
- Bu eğimi bulmak için $x_k$'ya yakın bir değer ($x_{k-1}$) alınır ve iki noktanın fonksiyondaki değerleri bir doğruyla birleştirilir:

$$f'(x_k) \approx \frac{f(x_{k-1}) - f(x_k)}{x_{k-1} - x_k}$$

- Bulunan eğim Newton-Raphson formülündeki türevin yerine konur:

$$x_{k+1} = x_k - \frac{f(x_k)}{\dfrac{f(x_{k-1}) - f(x_k)}{x_{k-1} - x_k}} = x_k - \frac{(x_{k-1} - x_k)\,f(x_k)}{f(x_{k-1}) - f(x_k)}$$

Kod yazılırken kullanılacak denklem bu son hâldir. Başlangıçta $x_{k-1}$ ve $x_k$ gibi iki değer verilir; ikisi arasındaki farkın çok büyük olmaması istenir.

### 9.3 Durma koşulu

Hoca öğrencilere Newton-Raphson'daki durma koşulunu sordu. Cevap: kökler arasındaki fark. Burada da her yinelemede bulunan $x_{k+1}$ ile bir önceki $x_k$ arasındaki farka bakılır; fark belli bir hata değerine inince durulur.

**Soru:** $x_{k-1}$ neye göre alınıyor? **Cevap:** Kullanıcıdan alınır. Türevi alınamayan bir fonksiyonda bir noktadaki türevin sayısal değeri için o noktaya çok yakın ikinci bir değer seçilir; iki noktanın $y$ farkının $x$ farkına oranı türevin yaklaşık değerini verir, tam değerini vermez. Türevi alıp yerine koymak kesin (exact) değeri verir; burada yaklaşık değerle ilerlenir. Aradaki farkın küçük olması gerekir; genelde $0{,}1$, $0{,}2$ gibi değerler alınır, bazen daha büyükleri de kullanılır.

### 9.4 Slayttaki örnek

Slayttaki örnekte bir sinüs içeren, türevi bölmenin türevini gerektiren karmaşık bir fonksiyon vardı; başlangıç değerleri $10$ ve $5$ idi. Hoca birkaç noktayı vurguladı:

- İlk adımda iki başlangıç arasındaki fark $5$'tir; $0{,}01$ gibi bir $\varepsilon$ ile devam edilir.
- Birinci yinelemede $x \approx 4{,}93$, ikincisinde yaklaşık $3{,}8$ bulunur. İkinci yinelemede yeni kiriş, son iki nokta kullanılarak çizilir.
- $2{,}54$ civarından sonra değerler oturur: $2{,}5$, $2{,}54$, $2{,}543$; kaç basamak isteniyorsa sonuç o kadar yazılır.
- $\sin 5$ hesaplanırken $5$ radyan olarak alınmalıdır.

<!-- BELİRSİZ: Bu örneğin fonksiyonu karelerde görünmüyor; yalnız altyazıdaki ara değerler aktarıldı. -->

> **Ders sonrası not:** Hoca radyana çevirmeden sonra "derece şeklinde de yazılabilir, o önemli değil" dedi. Sonuç birime bağlıdır: Taylor serisi ve türev formülleri radyan için geçerlidir; derece kullanılırsa farklı bir fonksiyon çözülmüş olur.

### 9.5 Newton-Raphson ile kiriş yönteminin girdileri

Hoca kod açısından iki yöntemin girdilerini karşılaştırdı:

| Yöntem | Kullanıcıdan alınanlar |
|---|---|
| Newton-Raphson | fonksiyon, türevi, bir başlangıç değeri, $\varepsilon$ (dört girdi) |
| Kiriş | fonksiyon, iki başlangıç değeri ($x_{-1}$ ve $x_0$), $\varepsilon$ (dört girdi) |

Kiriş yönteminin kolaylığı türev gerektirmemesidir. Türevi kullanıcıdan almak zaten Newton-Raphson demektir. Slayttaki örnek fonksiyonun türevi, pay ve paydada bölmenin türevini ($\dfrac{u' v - u v'}{v^2}$) gerektirirdi; kiriş yönteminde böyle bir analitik türev hesaplanmaz.

## 10. Tekrarlama (Sabit Nokta İterasyonu) Yöntemi

### 10.1 Yöntemin adımları

Slayttaki maddeler (ekrandan, 01:25:00):

1. Lineer olmayan ve analitik çözümü olmayan bir bilinmeyenli denklemlerin köklerini bulmada kullanılır.
2. Kökü bulunacak $f(x)$ fonksiyonu, $x$ değişkeni sol tarafta tek kalacak şekilde $x = g(x)$ olacak biçimde parçalanır.
3. Bu şartı sağlayan birden fazla $x = g(x)$ çifti olabilir; hangisiyle çözüme gidileceğini bazı şartlar belirler.
4. Çözülecek denklem sayısı birden ikiye çıkar, ama denklemler daha basit olur.
5. Çözüme başlamadan önce $f(x) = 0$, $x = g(x)$ hâline getirilir.
6. $g(x)$'in $[a,b]$ aralığında bazı şartları sağlayıp sağlamadığı kontrol edilir.
7. Şartlar sağlanıyorsa başlangıç değeri $g(x)$'te yerine konarak yeni $x$ bulunur ve durma noktasına kadar devam edilir.

$f(x)$'in içinden bir $x$ ayrılır, geri kalanı $g(x)$ olur: $x - g(x) = 0$ ya da $x + g(x) = 0$; $g(x)$ karşıya atılınca $x = g(x)$ elde edilir. İşaret önemli değildir; önemli olan $f$ ile $g$ arasındaki ilişkidir.

### 10.2 Geometrik anlam

Sol tarafta kalan $x$, $y = x$ doğrusudur; $g(x)$ ise fonksiyondan geriye kalan kısımdır. $x - g(x) = 0$ olduğu için $x$ ile $g(x)$'in eşit olduğu nokta, yani $y = x$ ile $y = g(x)$'in kesişim noktası fonksiyonun köküdür. Slayttaki not: $f(x) = 0$ yapan nokta, $y = g(x)$ ile $y = x$ fonksiyonunun kesiştiği noktadır (ekrandan, 01:35:00).

Yineleme $x_{i+1} = g(x_i)$ ile yapılır: Şimdiki değer $g$'ye verilir, bir sonraki kök bulunur. Çözüme ya yaklaşılır ya da uzaklaşılır; uzaklaşılıyorsa $g(x)$ değiştirilmelidir.

Grafikte bu şöyle izlenir: $x_0$ noktasının $g$ üzerindeki (mavi eğri) görüntüsüne çıkılır, oradan yatay olarak $y = x$ doğrusuna (yeşil) gidilir; o noktanın apsisi $x_1$'dir. $x_1$ yeniden $g$'de yerine konur ve devam edilir. Slayttaki birinci şekilde çizgiler kesişim noktası etrafında içe doğru dönen bir örümcek ağı, ikincisinde merdiven biçiminde ilerler; ikisinde de yakınsama vardır (ekrandan, 01:35:00). Hoca ayrıca kesişimden uzaklaşan bir örnek gösterdi: $x_0$'dan $g$'ye, oradan $y = x$'e gidildikçe her adımda kesişimden daha uzağa düşülür. Hoca, $x - g(x) = 0$ üzerinden yapılan daha ispatlı yöntemlere girmediklerini söyledi.

### 10.3 Bir denklemden farklı $g(x)$'ler

**Örnek 1:** $\sin x + x + 1 = 0$ (ekrandan, 01:30:00). $x$ solda bırakılır, gerisi karşıya atılır: $x = -\sin x - 1$, yani $g(x) = -\sin x - 1$. Hoca bunu bir grafik çizim sayfasında $y = x$ ile birlikte çizdi: $-\sin x$, sinüsün tersidir; $-1$ eğriyi aşağı kaydırır. İki eğrinin kesiştiği nokta kök olarak görüldü.

**Soru:** Aynı denklemden başka bir $g(x)$ üretilebilir mi? **Cevap:** $\sin x = -x - 1$ yazılır. Bir öğrenci Taylor açılımını önerdi; hoca Taylor açılımının $\sin x$'in sayısal değerini verdiğini, burada ise $\sin x$'ten $x$'e geçmek gerektiğini söyledi. Bunun yolu arksinüstür: $x = \arcsin(-x - 1)$. Yani $x$'in illa tek başına ve yalın biçimde karşıda çıkması gerekmez.

> **Ders sonrası not:** Hoca kesişim noktası için "eksi 30 derece gibi bir değer" dedi. Python ile $\sin x + x + 1 = 0$ denkleminin kökü $x \approx -0{,}5110$ radyan, yani yaklaşık $-29{,}3°$ bulunur.

**Örnek 2:** $x^2 - 9x - 10 = 0$ (ekrandan, 01:35:00).

- $x^2 = 9x + 10 \Rightarrow x = (9x + 10)^{1/2}$
- $x^2 - 10 = 9x \Rightarrow x = (x^2 - 10)/9$

İkisi de kullanılabilir. İkisi de $y = x$ ile çizdirilirse (örneğin Desmos'ta) bir yerde kesiştikleri görülür; fakat biri köke yaklaştırırken öteki uzaklaştırabilir.

### 10.4 Yakınsama şartları

$g(x)$'in verilen kapalı $[a,b]$ aralığında belli şartları sağlaması gerekir. Bu, ıraksama kontrolü ve yakınsamayı garanti altına almak için önemlidir. Şartlar şunlardır:

- Aralıkta kök olmalıdır: $f(a)\cdot f(b) < 0$.
- $f(x)$ ve $g(x)$ türevlenebilir olmalıdır.
- $|g'(a)| < 1$ ve $|g'(b)| < 1$ olmalıdır; ikisi birden sağlanmalıdır.

Şart sağlanmazsa bu $g(x)$ kullanılamaz; başka bir $g(x)$ seçilir ya da $[a,b]$ aralığı güncellenir. Aralık güncellenirken aralıkta yeni bir nokta seçilir; hoca bu noktanın ıraksamadan kurtarıp yakınsamaya götürmesi gerektiğini anlattı.

**Soru:** Şart her yinelemede yeniden kontrol edilir mi? **Cevap:** Hayır. İkinci adımdaki şart bir kez sağlandıysa üçüncü adıma geçilir ve geri dönülmez; yineleme yeniden kontrol gerektirmeden sürer. Yön bir kez belirlenmiştir; yaklaşılıp yaklaşılmadığı izlenir.

### 10.5 Örnek: $\sin x + x - 1 = 0$

$\sin x + x - 1 = 0$ denkleminin $[0,1]$ aralığında yaklaşık kökünü bulunuz (ekrandan, 01:40:00).

- 1. adım: $x = g(x)$ elde edilir: $x = -\sin x + 1$, yani $g(x) = -\sin x + 1$.
- 2. adım: Bu $g$ tekrarlama metodu için uygun mu?
  - $f(0) = -1$, $f(1) = 0{,}84\ldots$, $f(0)\cdot f(1) < 0$; $f$ ve $g$, $[0,1]$'de türevlenebilir.
  - $g'(x) = -\cos x$: $|g'(0)| = 1$, $|g'(1)| = |-\cos 1| \approx 0{,}54$.
  - $|g'(0)| < 1$ şartı sağlanmadığı için $0$'dan başlanamaz; $1$'den başlanınca şart sağlanır. Bu yüzden başlangıç değeri $x_0 = 1$ seçilir.
- Yinelemeler: $x_1 = -\sin 1 + 1 \approx 0{,}1585$, $x_2 \approx 0{,}8421$, $x_3 \approx 0{,}2539$, ...

> **Ders sonrası not:** Hoca $g'(1)$ için "0,4" dedi; Python ile $|g'(1)| = \cos 1 \approx 0{,}54$ çıkar (büyük olasılıkla slaytta $0{,}54$ yazıyordu). Hoca ayrıca "1'i derece olarak yerine koymamız gerekiyor" dedi; söylediği değerler ($0{,}15$, $0{,}80$, $0{,}25$) radyanla hesaplanan $0{,}1585$, $0{,}8421$, $0{,}2539$'a karşılık gelir, doğrusu radyandır. Yinelemeler salınarak yavaş yavaş $x \approx 0{,}511$ köküne yaklaşır.

Hoca sabit nokta iterasyonunun $g(x)$ doğru belirlendikten sonra kolay olduğunu, ne türev ne de başka bir parametre gerektirdiğini vurguladı.

### 10.6 Durma koşulları

Hoca $x^5$ içeren bir örnek üzerinden ($[1,3]$ aralığında kök; $x^5$'i yalnız bırakıp beşinci dereceden kök almak gibi farklı $g$'ler) durma koşullarını sıraladı:

- Sabit sayıda yineleme (örneğin 10 ya da 20 kez `for` döngüsü). Bazen mantıklıdır, ama köke gerçekten ulaşılamamış olabilir.
- Gerçek kök biliniyorsa $|x_{i+1} - x_{\text{gerçek}}|$ farkına bakılır. Bu yalnız test için kullanılır; gerçek kök biliniyorsa kök aramaya gerek yoktur.
- Gerçek kök bilinmiyorsa $|x_{i+1} - x_i|$ belli bir toleransın altına düşünce durulur. Bu, kiriş yönteminde ve Newton-Raphson'da kullanılan koşulun aynısıdır.

### 10.7 Örnek: $x^2 - 2x - 3 = 0$

$f(x) = x^2 - 2x - 3$ fonksiyonunun köklerini $x_0 = 4$ başlangıç noktası ve $0{,}005$ hata ile bulunuz (ekrandan, 01:45:00). Burada aralık verilmemiş, doğrudan başlangıç değeri verilmiştir. Üç farklı $g(x)$ çıkarıldı:

- $x^2 = 2x + 3 \Rightarrow g(x) = (2x + 3)^{1/2}$
- $x(x - 2) = 3 \Rightarrow g(x) = 3/(x - 2)$. Bu rasyonel fonksiyon $x = 2$'de tanımsızdır; süreksizlik sorunu vardır.
- $2x = x^2 - 3 \Rightarrow g(x) = (x^2 - 3)/2$

$f(x) = (x - 3)(x + 1)$ olduğu için kökler $3$ ve $-1$'dir. Python ile doğrulanan yinelemeler:

| $i$ | $g = \sqrt{2x+3}$ | fark | $g = 3/(x-2)$ | fark | $g = (x^2-3)/2$ | fark |
|---|---|---|---|---|---|---|
| 1 | 3,3166 | 0,6834 | 1,5 | 2,5 | 6,5 | 2,5 |
| 2 | 3,1037 | 0,2129 | −6 | 7,5 | 19,625 | 13,125 |
| 3 | 3,0344 | 0,0694 | −0,375 | 5,625 | 191,07 | 171,45 |
| 4 | 3,0114 | 0,0229 | −1,2632 | 0,8882 | ıraksar | |
| 5 | 3,0038 | 0,0076 | −0,9194 | 0,3438 | | |
| 6 | 3,0013 | 0,0025 | −1,0276 | 0,1083 | | |
| 7 | | | −0,9909 | 0,0367 | | |

- Birinci $g$ ile farklar düzenli azalır; fark $0{,}005$'in altına düşünce kök yaklaşık $3$ bulunur.
- İkinci $g$ ile farklar önce artıyor gibi görünür ($2{,}5$, $7{,}5$, $5{,}625$) ama sonra azalır ve diğer kök $-1$ bulunur. Hoca bu yüzden başlangıç koşullarını türevle test etmenin önemli olduğunu söyledi.
- Üçüncü $g$ ile değerler sürekli büyür ($6{,}5$, $19{,}6$, ...); çözümden uzaklaşılır, köke hiç ulaşılmaz.

> **Hocanın vurgusu:** Ya $g(x)$'i düzgün seçeceksiniz ya da başlangıç noktasını düzgün seçeceksiniz. Aynı $g$ ile bir noktadan başlamak çözüme götürürken başka bir noktadan başlamak uzaklaştırabilir.

### 10.8 Aralığın ve başlangıç değerinin seçimi

$[a,b]$ aralığı ve başlangıç değerleri kullanıcıdan alınan keyfi değerlerdir. Doğru aralık, $f(a)\cdot f(b)$ çarpımının negatif olduğu (işaret değişimi olan) aralıktır. Sabit nokta yönteminde doğru aralığı seçmek her zaman yeterli değildir; türev şartlarına da bakılmalıdır. Yanlış seçildiyse güncellenir.

> **Hocanın vurgusu:** Aralıkta işaret değişimi yoksa "gömleğin ilk düğmesini yanlış iliklemiş" gibi ilk adımda yanlış başlanmış olur. Bu yüzden hemen her yöntemde önce $f(a)f(b)$ kontrolü yapılır, sonra yöntemin kendi gerektirdiği şartlara bakılır.

## 11. Yöntemlerin Karşılaştırılması ve Yardımcı Kaynaklar

### 11.1 Newton-Raphson ve kiriş için ek örnekler

Hoca İngilizce bir slayt setinden Newton-Raphson ve kiriş yöntemleriyle ilgili ek örneklerin üzerinden hızlıca geçti:

- Newton-Raphson, $x_i$'den $x_{i+1}$'e bir tür dış noktaya tahmin (ekstrapolasyon) yapar; hoca bu kavrama enterpolasyon konusunda yeniden değinileceğini söyledi. Slaytta Fortran ve MATLAB programları vardı. MATLAB örneğinde $f(x)$ ve $f'(x)$ ayrı fonksiyonlar olarak tanımlanır; döngü $x \leftarrow x - f(x)/f'(x)$ işlemini beş kez çalıştırır. Bunun yerine farklar eşiğin altına inene kadar dönen bir `while` döngüsü de yazılabilir. Sonuçlar tablo biçiminde (dizi ya da matrislerle) tutulur.
- Newton-Raphson'un sorunları: çok sayıda kök olabilmesi, türevin alınamaması ve belli bir noktadan sonra ıraksama (runaway).
- Hoca, birden fazla değişken içeren doğrusal olmayan denklem sistemlerinin (hem $x$ hem $y$ bilinmeyen) ayrı bir konu olduğunu, ileride anlatılacağını söyledi.
- Kiriş yönteminde $x_0$ ve $x_1$ verilir, ayrıca yineleme sayısı ya da bir $\varepsilon$ verilir. Slayttaki örnekte $x^5 + x^3 + 3$ fonksiyonunun kökü yaklaşık $-1{,}1$ bulunur. Python ile kök $\approx -1{,}1053$ çıkar.
- Bir karşılaştırma örneğinde aynı problem kiriş yöntemiyle altı, Newton-Raphson ile daha az yinelemede çözülmüştür. $x - \cos x$ fonksiyonu için slaytta Newton 4, ikiye bölme 43, kiriş 5 yinelemede sonuca ulaşmıştır. <!-- BELİRSİZ: Karşılaştırma tablosunun ayrıntıları karelerde görünmüyor; yineleme sayıları altyazıdan aktarıldı. --> Hoca, yöntemlerin kendi parametreleri olduğunu ve kaç yinelemede sonuca ulaşacaklarının buna göre incelenebileceğini söyledi.

### 11.2 Yardımcı kaynaklar

- **Python Numerical Methods:** Berkeley Üniversitesi'nin çevrim içi kitabıdır. İlk bölümleri Python dilini anlatır, sonra sayısal yöntem bölümleri başlar; kök bulma (Root Finding) bölümünde ikiye bölme ve Newton-Raphson Python'da kodlanmıştır. Fonksiyonlar genelde lambda fonksiyonlarıyla yazılır. Konuları tekrar etmek, Python pratiği yapmak ve kendi C sonuçlarınızı karşılaştırmak için kullanılabilir.
- **Number Empire:** Denklem çözücü; sonuçları karşılaştırmak için kullanılabilir.
- **Wolfram Alpha:** Örneğin "Interval Bisection Method" aracında denklem, alt ve üst sınır ile basamak hassasiyeti girilir; araç yinelemeleri ve grafiği verir (ekrandan, 02:00:00).

### 11.3 Durma koşulu seçenekleri

Bir öğrencinin sorusu üzerine hoca, kodlarda birden fazla durma koşulunun bulunabileceğini söyledi:

- Kullanıcıdan alınan yineleme sayısı.
- Köklerin değişimi: $|x_{n+1} - x_n| < \varepsilon$.
- İkiye bölmede alt ve üst sınır arasındaki farkın $2^n$'e bölümü, yani $\dfrac{b - a}{2^n}$ ($n$: yineleme sayısı).
- Kendi önerilen bir durma koşulu.

## 12. Doğrusal Denklem Sistemlerine ve Matrislere Giriş

### 12.1 Doğrusal ve doğrusal olmayan denklemler

Doğrusal denklem, değişkenler arasında çarpım ya da kuvvet içermeyen denklemdir. Örneğin $x + y = 5$ doğrusaldır. Buna $y - 3x = 8$ eklenirse doğrusal denklem takımı olur (ekrandan, 02:05:00). Değişken sayısı artırılarak üç bilinmeyenli sistem kurulabilir. $x^2 + y = 8$ ve $x - y^2 = -8$ gibi kuvvet içeren denklemler ise doğrusal değildir. Hoca, önce doğrusal sistemlerin görüleceğini, doğrusal olmayanlara sonra geçileceğini söyledi; çünkü doğrusal sistemleri bilmeden diğerlerine geçmek eksik olur.

Elektrik devrelerindeki çevre akımları (mesh current) ve düğüm gerilimleri (node voltage) analizleri tamamen doğrusal denklem sistemlerinin çözümüne dayanır.

### 12.2 Neden matris?

**Soru:** Doğrusal denklem sistemleri için hangi veri yapısı kullanılır? **Cevap:** Her denklem bir dizi olabilir, ama kaç dizi gerektiği değişken sayısına göre değişir. Bu yüzden, öğrencilerin de söylediği gibi, matris kullanılır. Matrisin hem matematiksel hem bilgisayar tarafında etkin kullanılması gerekir.

Matris, satır ve sütunlardan oluşan iki boyutlu bir dizidir; $n \times m$ boyutludur. Matematikte indisler 1'den, C'de 0'dan başlar. Matrisler genelde köşeli parantezle gösterilir.

### 12.3 Özel matrisler

- **Alt ve üst üçgen matris:** Köşegenin üstü sıfırsa alt üçgen, altı sıfırsa üst üçgen matristir. Denklem çözümünde önce bir bilinmeyen bulunup ondan geriye doğru diğerleri çözülür.
- **Birim ve köşegen matris:** Köşegen dışı elemanlar sıfırdır. Köşegendeki elemanların hepsi 1 ise birim, 1'den farklı değerler varsa köşegen matristir.
- **Bant matris:** Köşegen çevresinde belli bir genişlikte (örneğin köşegenin altında iki, üstünde iki) sıfırdan farklı eleman bulunur, gerisi simetrik biçimde sıfırdır.
- **Transpoze:** Satırlar sütun, sütunlar satır olur (ekrandan, 02:10:00):

$$A = \begin{bmatrix} 1 & 2 & 3 \\ 4 & 5 & 6 \\ 7 & 8 & 9 \end{bmatrix}, \qquad A^T = \begin{bmatrix} 1 & 4 & 7 \\ 2 & 5 & 8 \\ 3 & 6 & 9 \end{bmatrix}$$

**Soru:** Transpoze için her zaman yeni bellek gerekir mi, matrisin üzerine yazılabilir mi? **Cevap:** Yalnız kare matriste üzerine yazılabilir: $a_{ij}$ ile $a_{ji}$ bir geçici değişkenle yer değiştirir. $5 \times 3$ gibi bir matrisin transpozu $3 \times 5$ olacağı için yeni bir bellek alanı gerekir. Bu yüzden matrisin boyutları önemlidir. Hoca ayrıca o dönemki C bilgisiyle bir fonksiyondan matris döndürülemeyeceğini belirtti.

- **Simetrik matris:** Transpozu kendisine eşit olan matristir.

### 12.4 Determinant, kofaktör, adjoint ve ters matris

**Determinant**, matrise karşılık gelen bir reel sayıdır. Hesaplamak için birçok yöntem vardır; $3 \times 3$ için genelde Sarrus kuralı kullanılır: İlk iki satır matrisin altına eklenir, köşegen çarpımlarının bir kısmı toplanır, bir kısmı çıkarılır.

**Kofaktör (yardımcı çarpan):** Bir elemanın bulunduğu satır ve sütun silinir; kalan küçük matrisin determinantı $(-1)^{i+j}$ ile çarpılır. Örneğin $a_{11}$ için işaret $(-1)^{1+1} = (-1)^2$, $a_{12}$ için $(-1)^{3}$'tür. $a_{11}$'in satır ve sütunu silinince kalan $2 \times 2$ matrisin (elemanlar $a_{22}, a_{23}, a_{32}, a_{33}$) determinantı çapraz çarpımların farkıdır. Her eleman için kofaktör bulunarak kofaktör matrisi oluşturulur; bu matris ters alma gibi işlemlerde kullanılır.

**Adjoint (ek) matris:** Kofaktör matrisinin transpozudur (ekrandan, 02:15:00):

$$\mathrm{Adj}(A) = \mathrm{Kofaktör}(A)^T = \begin{bmatrix} \alpha_{1,1} & \alpha_{2,1} & \alpha_{3,1} \\ \alpha_{1,2} & \alpha_{2,2} & \alpha_{3,2} \\ \alpha_{1,3} & \alpha_{2,3} & \alpha_{3,3} \end{bmatrix}$$

**Ters matris:** Bir matrisin adjoint matrisinin o matrisin determinantına bölünmesiyle elde edilen matristir:

$$A^{-1} = \frac{\mathrm{Adj}(A)}{|A|}$$

Ters matris robotik, bilgisayar grafiği ve sanal gerçeklik gibi alanlarda çok kullanılır. Hoca kol örneğini verdi: Omuz, dirsek, bilek ve parmak eklemleri olan bir robot kolunda dirsek hareket ettirildiğinde parmak ucunun nereye gideceği matris çarpımıyla hesaplanır. Tersi, yani parmak ucunu belli bir yere götürmek için bileğin ne kadar hareket etmesi gerektiği (ters kinematik), matrisin tersiyle bulunur. Bilgisayar grafiğinde bir şekli döndürmek ya da taşımak da matris işlemleridir.

**Soru:** Her matrisin tersi alınır mı? **Cevap:** Hayır. Matris kare olmalı ve determinantı sıfır olmamalıdır. Hoca ikinci şartın genelde unutulduğunu söyledi. Tek tek elemanların sıfır olması sorun değildir, ama belli bir satır ya da sütunda sıfırlar artınca determinant sıfır olabilir ve ters alınamaz.

**Ortogonal matris:** Ortogonallik bir şeyin bir şeyle 90 derece açı yapmasıyla ilgilidir. Slaytta ortogonal matrisin tanımı ters matris üzerinden verilmiştir (ekrandan, 02:20:00).

> **Ders sonrası not:** Hoca ortogonal matrisi "tersi kendisine eşit olan matris" diye anlattı ve karede $[A] = [A]^{-1}$ görünüyor. Ortogonal matrisin doğru tanımı $A^T = A^{-1}$'dir (yani $A^T A = I$). Tersi kendisine eşit olan matrise ($A = A^{-1}$) involüt matris denir.

### 12.5 Kare olmayan matrisin yaklaşık tersi

**Soru:** Determinantı sıfırdan farklı ama kare olmayan bir matrisin tersi alınabilir mi? **Cevap:** Doğrudan alınamaz; önce kare bir matris elde edilir. $A$, $m \times n$ ($m \ne n$) ise $A^T$ $n \times m$ olur. Çarpım için iç boyutların eşit olması gerekir; $A^T_{n\times m} \cdot A_{m\times n}$ çarpımı $n \times n$ boyutlu kare bir matristir (ekrandan, 02:20:00). Bu matris üzerinden (adjoint ve determinantıyla) yaklaşık ters (pseudo-inverse) bulunur. Görüntü işleme ve yapay zekada fotoğraflar kare olmak zorunda olmadığı için bu yöntem kullanılır.

> **Ek bilgi (derste anlatılmadı):** Tam sütun ranklı bir $A$ için yaklaşık ters (Moore-Penrose tersi) $A^{+} = (A^T A)^{-1} A^T$ biçiminde yazılır. $A^{+} A = I_n$ sağlanır; bu ifade en küçük kareler çözümünde de kullanılır.

### 12.6 Matris işlemleri

- **Toplama ve çıkarma:** İki matrisin karşılıklı elemanları toplanır ya da çıkarılır.
- **Çarpma:** Skalerle çarpma ya da matrisle matris çarpımı. $A_{i \times j}$ ile $B_{m \times n}$ çarpılacaksa $j = m$ olmalıdır; sonuç $i \times n$ boyutludur.
- **Bölme:** Matrisin matrise bölümü tanımlı değildir, ama matrisin bütün elemanları sabit bir sayıya bölünebilir.

Hoca son olarak katsayılarla çarpılmış değişkenlerin yalnız toplandığı, kare ya da çarpım içermeyen doğrusal bir denklem sistemi gösterdi ve bir sonraki derste bu sistemleri çözen yöntemlerin üzerinde durulacağını söyledi.

## Örnek Sorular

### Soru 1

(ekrandan, 00:35:00) $f(x) = x^3 - 2x^2 - 5$ fonksiyonunun en az bir kökünü $[2,3]$ aralığında $0{,}01$ hata ile (regula falsi yöntemiyle) bulunuz.

**Çözüm (derste ilk adım verildi):** $f(2) = -5$, $f(3) = 4$, çarpım negatif. $x_1 = \dfrac{2 f(3) - 3 f(2)}{f(3) - f(2)} = \dfrac{23}{9} \approx 2{,}556$; $f(2{,}556) \approx -1{,}3676 < 0$, kök $[2{,}556,\ 3]$'tedir.

> **Çözüm (derste verilmedi):** Python ile devam: $x_2 \approx 2{,}6691$, $x_3 \approx 2{,}6873$, $x_4 \approx 2{,}6901$, $x_5 \approx 2{,}6906$. Ardışık fark $0{,}01$'in altına $x_4$'te iner; kök $\approx 2{,}690$ (gerçek kök $\approx 2{,}6906$).

### Soru 2

(ekrandan, 00:55:00) Kenar uzunluğu $a = 6$ olan bir kare dört köşesinden $x$ uzunluğunda kesilerek üstü açık bir kutu hâline getiriliyor. Kutunun hacmini maksimum yapan $x$ değerini Newton-Raphson yöntemiyle bulunuz. Başlangıç değeri $0$, kabul edilebilir hata $0{,}001$.

**Çözüm (derste verildi):** $V = (6 - 2x)^2 x$, $V' = 3x^2 - 12x + 9 \propto x^2 - 4x + 3$, türevi $2x - 4$. Yinelemeler: $0 \to 0{,}75 \to 0{,}975 \to 0{,}9997 \to 1{,}0000$. $x = 1$, $V_{\max} = 16$ birim küp. $x = 3$ kökü taban bırakmadığı için fiziksel olarak geçersizdir.

### Soru 3

(ekrandan, 01:10:00) Newton-Raphson yönteminin formülünü Taylor serisinden yararlanarak çıkarabilir miyiz?

**Çözüm (derste verildi):** $h = x_1 - x_0$; $f(x_0 + h) = f(x_0) + f'(x_0)h + \ldots$ açılımının ilk iki terimi alınıp $f(x_1) = 0$ konur: $f(x_0) + f'(x_0)(x_1 - x_0) = 0 \Rightarrow x_1 = x_0 - f(x_0)/f'(x_0)$.

### Soru 4

(ekrandan, 01:40:00) $\sin x + x - 1 = 0$ denkleminin $[0,1]$ aralığında yaklaşık kökünü (tekrarlama metoduyla) bulunuz.

**Çözüm (derste kısmen verildi):** $g(x) = 1 - \sin x$, $g'(x) = -\cos x$; $|g'(0)| = 1$ şartı sağlamaz, $x_0 = 1$ seçilir. $x_1 \approx 0{,}1585$, $x_2 \approx 0{,}8421$, $x_3 \approx 0{,}2539$, ...

> **Çözüm (derste verilmedi):** Python ile (radyan) yinelemeler salınarak yavaş yakınsar: $0{,}7488$, $0{,}3192$, $0{,}6861$, $0{,}3664$, ... Kök $x \approx 0{,}5110$'dur. Bu $g$ ile köke yakın bölgede $|g'(x)| = \cos(0{,}511) \approx 0{,}87$ olduğu için yakınsama yavaştır.

### Soru 5

(ekrandan, 01:45:00) $f(x) = x^2 - 2x - 3$ fonksiyonunun köklerini $x_0 = 4$ başlangıç noktası ve $0{,}005$ hata ile bulunuz.

**Çözüm (derste verildi):** $g(x) = \sqrt{2x + 3}$ ile $3{,}3166$, $3{,}1037$, ... ile $x \approx 3$; $g(x) = 3/(x - 2)$ ile $1{,}5$, $-6$, $-0{,}375$, ... ile $x \approx -1$; $g(x) = (x^2 - 3)/2$ ile $6{,}5$, $19{,}6$, ... ıraksar. Ayrıntılı tablo Bölüm 10.7'dedir.

### Soru 6

(ekrandan, 01:55:00) Newton yöntemiyle $f(x) = e^{-x} - x$ fonksiyonunun bir kökünü bulunuz. Başlangıç noktası $x_0 = 1$. Üç yinelemeden sonra ya da $|x_{k+1} - x_k| < 0{,}001$ ya da $|f(x_k)| < 0{,}0001$ olunca durunuz.

> **Çözüm (derste verilmedi):** $f'(x) = -e^{-x} - 1$. $x_1 = 1 - \dfrac{e^{-1} - 1}{-e^{-1} - 1} \approx 0{,}5379$; $x_2 \approx 0{,}5670$ ($|x_2 - x_1| \approx 0{,}029$); $x_3 \approx 0{,}56714$ ($|x_3 - x_2| \approx 0{,}00016 < 0{,}001$). Üçüncü yinelemede durulur; kök $\approx 0{,}5671$.

### Soru 7

(ekrandan, 02:00:00) Wolfram Alpha'daki ikiye bölme aracında gösterilen örnek: $x^3 + 5x = 9$ denkleminin kökünü $[1,2]$ aralığında 3 basamak hassasiyetle bulunuz.

> **Çözüm (derste verilmedi):** $f(x) = x^3 + 5x - 9$; $f(1) = -3$, $f(2) = 9$. İkiye bölme Python ile 10 adımda $[1{,}3291,\ 1{,}3301]$ aralığına iner; kök $\approx 1{,}330$.

### Soru 8

(derste sözlü, 00:12:38) $f(x) = x^2 + 5$ fonksiyonunun kökü bu derste görülen yöntemlerle bulunabilir mi?

**Cevap (derste verildi):** Hayır. $x^2 = -5$ reel sayılarda çözümsüzdür, grafik $x$ eksenini kesmez. Yöntemler yalnız reel kökleri bulur.

### Soru 9

(derste sözlü, 02:10:05) Bir matrisin transpozunu almak için her zaman yeni bellek gerekir mi?

**Cevap (derste verildi):** Kare matriste gerekmez, $a_{ij}$ ile $a_{ji}$ yer değiştirilerek yerinde yapılabilir. $m \ne n$ ise transpozun boyutu farklı olacağı için yeni bellek gerekir.

### Soru 10

(derste sözlü, 02:16:56 ve 02:18:01) Her matrisin tersi alınır mı? Determinantı sıfırdan farklı ama kare olmayan bir matrisin tersi alınabilir mi?

**Cevap (derste verildi):** Ters için matris kare ve determinantı sıfırdan farklı olmalıdır. Kare olmayan $A_{m \times n}$ için $A^T A$ ($n \times n$) kurulup yaklaşık ters (pseudo-inverse) alınır.

## Dersin Toparlaması

Bu derste tek değişkenli doğrusal olmayan denklemlerin kök bulma yöntemleri tamamlandı. Önce bir kökün reel olması için fonksiyonun $x$ eksenini kesmesi gerektiği gösterildi. Ardından ikiye bölme kısaca tekrar edildi; regula falsi'de iki noktadan geçen doğrunun ekseni kestiği nokta, Newton-Raphson'da teğetin ekseni kestiği nokta, kiriş yönteminde ise iki yakın noktadan geçen kirişin ekseni kestiği nokta yeni tahmin olarak kullanıldı. Sabit nokta iterasyonunda denklem $x = g(x)$ biçimine getirildi, kök $y = x$ ile $y = g(x)$'in kesişimi olarak arandı ve yakınsama için $|g'| < 1$ şartı ile $g$ ve başlangıç değeri seçiminin önemi örneklerle gösterildi. Bütün yöntemlerde ortak adım $f(a)f(b)$ işaret kontrolü, ortak durma koşulu ise ardışık kökler arasındaki farktır. Yöntemlerin her biri bir öncekinin zayıflığını (yavaşlık, türev gereksinimi) gidermeye yöneliktir.

Dersin son bölümünde doğrusal denklem sistemlerine geçiş için matrisler tanıtıldı: özel matris türleri, transpoze ve bellek kullanımı, determinant, kofaktör, adjoint, ters matris ve kare olmayan matrisin yaklaşık tersi. Bir sonraki derste doğrusal denklem sistemlerini çözen yöntemlere geçileceği, doğrusal olmayan denklem takımlarının ise daha sonra ele alınacağı söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
