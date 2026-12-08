# Ders 4 Genişletilmiş Notu: Kök Bulma: İkiye Bölme, Regula Falsi, Newton-Raphson ve Secant Yöntemleri

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Quiz sorularının çözümü
- 2. Grafik yönteminin tekrarı ve kapalı/açık yöntem ayrımı
- 3. İkiye bölme (bisection) yöntemi
- 4. Regula falsi (yanlış nokta, doğrusal interpolasyon) yöntemi
- 5. Hangi yöntem ne zaman?
- 6. Kök bulmadan arama algoritmalarına
- 7. Açık yöntemler ve Newton-Raphson
- 8. Secant (kiriş) yöntemi
- 9. Tekrarlama (sabit nokta) yöntemine giriş ve kodlama üzerine
- Örnek Sorular
- Dersin Toparlaması

## 1. Quiz sorularının çözümü

Ders, önceki haftanın quiz sorularının ekranda gösterilen çözümleriyle başladı (ekrandan, 00:05:00 ve 00:10:00). Hoca quizlerin amacını, derste görülen konuların pratiğini yapmak ve derse ilgiyi canlı tutmak olarak açıkladı; çok zor sorular olmadığını söyledi.

### 1.1 Kesme hatası

İlk soru $\sin x$ serisinin ilk beş terimiyle $\sin(0{,}5)$ hesaplandığında mutlak ve bağıl hatayı soruyordu. Seri:

$$\sin x = x - \frac{x^3}{3!} + \frac{x^5}{5!} - \frac{x^7}{7!} + \frac{x^9}{9!}$$

$x = 0{,}5$ için (6 ondalık): $0{,}5 - 0{,}020833 + 0{,}000260 - 0{,}000002 + 0 = 0{,}479425$. Mutlak hata gerçek değer ile bulunan değerin farkının mutlak değeri, bağıl hata ise bunun gerçek değere bölümüdür. Ekrandaki cevap: mutlak hata $0{,}000001$, bağıl hata $0{,}000002$.

Hoca, hatanın "gerçek eksi bulunan" ya da "bulunan eksi gerçek" diye iki biçimde yazılabildiğini, kitaplarda ikisinin de geçtiğini, mutlak değer alındığında farkın önemli olmadığını belirtti.

> **Ders sonrası not:** Ekrandaki soruda gerçek değer $0{,}47926$ yazılmış. Bu değerle mutlak hata $|0{,}47926 - 0{,}479425| = 0{,}000165$ olur. Cevaptaki $0{,}000001$ için gerçek değer büyük olasılıkla $0{,}479426$ olarak verilmek istenmiştir ($\sin 0{,}5 = 0{,}4794255$).

### 1.2 Normalize kayan nokta gösterimi

$0{,}001625$ ve $333{,}045$ sayılarının normalize gösterimi soruldu. Normalize etmek, virgülden hemen sonraki basamağın anlamlı (sıfırdan farklı) olmasını sağlamaktır. $0{,}001625$ sayısında virgül iki basamak sağa kaydırılır (sayı 100 kat büyür), bu yüzden üs $10^{-2}$ olur: $0{,}1625 \times 10^{-2}$. $333{,}045$ sayısında virgül üç basamak sola kaydırılır (sayı 1000 kat küçülür), üs $10^{3}$ olur: $0{,}333045 \times 10^{3}$ (ekrandan, 00:05:00).

### 1.3 Hassasiyet karşılaştırması

Bir kantarla 50 ton (50000 kg) tartılan bir yükte 100 kg hata, bir terazide 5 g tartılan bir cisimde 0,01 g hata vardır. Bağıl hatalar:

- Kantar: $100 / 50000 = 0{,}002 = \%0{,}2$
- Terazi: $0{,}01 / 5 = 0{,}002 = \%0{,}2$

İki ölçümün bağıl hatası aynı olduğundan hassasiyetleri de aynıdır.

### 1.4 Taylor serisi sorusu

Soru, $f(x)=\ln(x+1)$ fonksiyonunun $x=1$ noktasındaki Taylor serisi $\sum_{n=0}^{\infty} \frac{f^{(n)}(x)(x-1)^n}{n!}$ bulunurken elde edilen sonuçlardan hangisinin yanlış olduğunu soruyordu (ekrandan, 00:10:00). Çözümde türevler sırayla alınır:

- $f'(x) = (x+1)^{-1}$
- $f''(x) = -(x+1)^{-2}$
- $f'''(x) = 2(x+1)^{-3}$
- $f^{(4)}(x) = -6(x+1)^{-4}$
- $f^{(5)}(x) = 24(x+1)^{-5}$

Katsayılar $0!, 1!, 2!, 3!, 4!$ diye büyür, işaret her adımda değişir. Buradan genel terim $f^{(n)}(x) = (x+1)^{-n}(-1)^{n+1}(n-1)!$, $x=1$ için $f^{(n)}(1) = 2^{-n}(-1)^{n+1}(n-1)!$ olur. Bu değer seriye konup $(n-1)!/n! = 1/n$ sadeleştirilince seri $\sum_{n=1}^{\infty} \frac{(-1)^{n+1}(x-1)^n}{2^n\, n}$ olur.

Şıklarda (a) $f^{(n)}(x) = (x+1)^{-n}(-1)^{n}(n-1)!$ yazıyordu. İşaret çarpanı $(-1)^n$ olduğu için bu yanlıştır, cevap (a)'dır. Diğer şıklar çözüm sırasında bulunan doğru ara sonuçlardır; "hepsi doğrudur" şıkkı ancak (a) da doğru olsaydı geçerli olurdu.

**Soru:** Seri ifadesine ulaşmak için önce türevin genel biçimini bulmak gerekmez mi? **Cevap:** Evet; genel türev bulunmadan serinin kapalı biçimi yazılamaz. Bu yüzden genel türev ifadesi de, seri ifadesi de doğru sonuçlardır ve soru yalnız yanlış olanı soruyordu.

**Soru:** Bir hesap aracında bu serinin $n=1$'den başladığı ve başında $\ln 2$ diye bir terim olduğu görüldü; seri $\ln 2$'yi tam karşılamıyor gibi. **Cevap:** Hoca bunun belki bir sabit olabileceğini, serinin bir noktada kesilmesi gerektiğini söyledi ve çözümü ayrıca incelemeyi önerdi.

> **Ders sonrası not:** Öğrencinin gözlemi doğrudur. Taylor serisinin $n=0$ terimi $f(1) = \ln 2$'dir. Tam açılım $\ln(x+1) = \ln 2 + \sum_{n=1}^{\infty} \frac{(-1)^{n+1}(x-1)^n}{2^n\, n}$ biçimindedir. Ekrandaki genel terim ifadesi $n \ge 1$ için geçerlidir.
## 2. Grafik yönteminin tekrarı ve kapalı/açık yöntem ayrımı

### 2.1 Grafik yöntemi

Önceki derste görülen grafik yönteminde arama uzayında bir $x_0$ noktasından başlanır ve $\Delta x$ adımlarla ilerlenir. Her adımda o anki nokta $x_1$ ile $\Delta x$ ilerideki $x_2$ arasında işaret değişimi (sıfır geçişi, zero crossing) olup olmadığına bakılır. $f(x_1)\cdot f(x_2) < 0$ ise bu aralıkta en az bir kök vardır. Sonra bir önceki noktaya dönülür, $\Delta x$ küçültülür (bu yöntemde yarıya indirilir) ve arama sürdürülür. Belirli bir $\varepsilon$ değerine ya da iterasyon sayısına ulaşınca durulur.

Örnek: $f(x)=x^2-6x+5$, $x_0=1{,}5$, $\Delta x=0{,}75$, $\varepsilon = 0{,}0235$ (ekrandan, 00:20:00).

- 1. iterasyon ($\Delta x=0{,}75$): $f(1{,}5)=-1{,}75$, $f(2{,}25)=-3{,}43$, $f(3)=-4$, $f(3{,}75)=-3{,}43$, $f(4{,}5)=-1{,}75$, $f(5{,}25)=+1{,}0625$. İşaret $4{,}5$ ile $5{,}25$ arasında değişiyor.
- 2. iterasyon ($\Delta x=0{,}375$): $f(4{,}5)=-1{,}75$, $f(4{,}875)=-0{,}4844$, $f(5{,}25)=+1{,}0625$.
- 3. iterasyon ($\Delta x=0{,}1875$): $f(4{,}875)=-0{,}4844$, $f(5{,}0625)=0{,}2539$.
- 4. iterasyon ($\Delta x=0{,}094$): $f(4{,}969)=-0{,}1230$, $f(5{,}063)=0{,}2559$.
- 5. iterasyon ($\Delta x=0{,}047$): $f(4{,}969)=-0{,}1230$, $f(5{,}016)=0{,}064$.
- 6. iterasyon ($\Delta x=0{,}0235$): $f(4{,}969)=-0{,}1230$, $f(4{,}9925)=-0{,}0299$, $f(5{,}016)=0{,}0640$.

Adım farkı $\varepsilon$'un altına inince durulur; $f(x) \approx 0$ ve kök $\approx 5$ alınır. Ondalık basamak sayısı (2 ya da 3) seçimine göre sonuç biraz değişir. Hoca, bu ölçütü yaklaşık %98 başarıyla köke yaklaşmak diye yorumladı.

Bu fonksiyonun iki kökü vardır; bir arama tek bir kökü bulur, diğer kök için başka bir aralık seçilir. $\sin x$ gibi fonksiyonların ise sonsuz kökü olabilir: $\sin 0 = 0$, $\sin(0 + 2\pi k) = 0$ ($k$ tam sayı). Sinüsün içi bir denklem olduğunda onu bu değerlere götüren her $x$ bir köktür.

### 2.2 Kapalı ve açık yöntem

Kapalı yöntemde bir $[a,b]$ aralığı verilir ve arama bu aralığa sıkıştırılır; hiçbir adımda aralığın dışına çıkılmaz. Açık yöntemde de iki değer verilebilir, ama işlem sonucu bulunan nokta $[a,b]$'nin dışına düşebilir.

Bu derste görülen yöntemlerin hepsi bir öncekinin bir zorluğunu aşmak için geliştirilmiştir; amaç hedefe daha hızlı ulaşmaktır.

## 3. İkiye bölme (bisection) yöntemi

### 3.1 Fikir

İkiye bölme (aralık yarılama), kapalı yöntemlerin ikincisidir ve ikili arama (binary search) algoritmasının sürekli fonksiyonlar için genelleştirilmiş hâlidir. Burada fonksiyonlar süreklidir: $x^2$, $x^3$, $\sin^2 x \cdot e^x$, $\log x$ gibi. Grafik yöntemi gibi küçük adımlarla ilerlemek, iki nokta arasında sonsuz değer olduğundan bir yerden sonra yavaşlar; ikiye bölme bundan hızlıdır, regula falsi ise ikiye bölmeden de hızlıdır.

Kullanım koşulları:

- Denklem doğrusal olmayan, tek bilinmeyenli ve analitik çözümü zor olmalıdır.
- Aranan kök verilen kapalı aralık içinde olmalıdır ve bu gösterilmelidir.

### 3.2 Algoritma

İlk adım kök varlığının ispatıdır: $f(a)$ ve $f(b)$ hesaplanır, $f(a)\cdot f(b) < 0$ ise sıfır geçişi vardır, aralıkta en az bir kök vardır. Sonra (ekrandan, 00:25:00):

- $b_2 = (a_1+b_1)/2$; $f(a_1)\cdot f(b_2) < 0$ ise kök $[a_1, b_2]$ aralığındadır.
- $a_2 = (a_1 + b_2)/2$; $f(a_2)\cdot f(b_2) < 0$ ise kök $[a_2, b_2]$ aralığındadır.
- $a_3 = (a_2 + b_2)/2$; aynı test yapılır.
- Orta nokta $c$ için $f(c)=0$ ya da $f(c)\approx 0$ olunca durulur.

Yani her adımda orta nokta $c = (a+b)/2$ hesaplanır, işaret değişiminin olduğu yarı tutulur, öteki yarı atılır. Hoca $c = (a+b)\cdot \frac{1}{2}$ yazımına dikkat çekti; ileride bu $1/2$ çarpanı değiştirilecektir.

**Soru:** Fonksiyon bir parabol olsaydı ve ilk testte $f(a_1)\cdot f(b_1) > 0$ çıksaydı ne yapılırdı? **Cevap:** O aralıkta kök olduğu gösterilemez; başka bir aralık seçilir.

**Soru:** Birden fazla kök bulunacak mı? **Cevap:** Hayır, yöntem tek bir kök bulur. Sonsuz kökü olabilen karmaşık fonksiyonlarda yalnız verilen aralıkta kök olup olmadığına bakılır.

### 3.3 Durma koşulları

- $\dfrac{b-a}{2^n} < \varepsilon$: her iterasyonda aralık yarılandığı için bu ifade, aralığın ne kadar daraldığını gösterir.
- $|x_{n+1} - x_n| < \varepsilon$: ardışık iki tahmin arasındaki değişim yeterince küçülünce durulur.
- $|f(c)| < \varepsilon$: fonksiyon değeri sıfıra yeterince yaklaşınca durulur (örneğin $0{,}000001$).
- Gerçek kök biliniyorsa mutlak ya da bağıl hata kullanılabilir. Hoca bunun pek gerçekçi olmadığını söyledi: kök zaten bilinseydi aranmazdı.

İlk ölçütün iki yanının logaritması alınarak, algoritma hiç çalıştırılmadan gereken iterasyon sayısı hesaplanabilir (ekrandan, 00:35:00). Hoca $[0,1]$ ve $\varepsilon = 0{,}01$ için $\log 1 = 0$ ve $\log 0{,}01 = -2$ değerlerini kullandı.

> **Ders sonrası not:** Derste dönüşüm $\frac{\log(b-a)}{\log \varepsilon} < n$ diye yazıldı (hoca "işlemi yanlış yapmadıysam" dedi). Doğrusu: $\log(b-a) - n\log 2 < \log \varepsilon$, yani $n > \dfrac{\log(b-a) - \log\varepsilon}{\log 2} = \log_2 \dfrac{b-a}{\varepsilon}$. $[0,1]$ ve $\varepsilon=0{,}01$ için $n > \log_2 100 \approx 6{,}64$, yani 7 iterasyon gerekir.

### 3.4 Örnek: $f(x)=x^3-7x^2+14x-6$, $[0,1]$, $\varepsilon=0{,}01$

Çözüm ekrandaki el yazısı çözümden alındı (ekrandan, 00:30:00):

- 1. iterasyon, $[0,1]$: $f(0)=-6$, $f(1)=2$, $f(0)\cdot f(1) < 0$. Hata $\frac{1-0}{2^1} = 0{,}5 \not< 0{,}01$. $c = \frac{0+1}{2} = 0{,}5$, $f(0{,}5) = -0{,}625$; $f(0{,}5)\cdot f(1) < 0$.
- 2. iterasyon, $[0{,}5;\,1]$: hata $\frac{1-0{,}5}{2^2} = 0{,}125 \not< 0{,}01$. $c = 0{,}75$, $f(0{,}75)=0{,}9844$; $f(0{,}5)\cdot f(0{,}75) < 0$.
- 3. iterasyon, $[0{,}5;\,0{,}75]$: hata $\frac{0{,}75-0{,}5}{2^3} \approx 0{,}031 \not< 0{,}01$. $c = 0{,}625$, $f(0{,}625)=0{,}2598$; $f(0{,}5)\cdot f(0{,}625) < 0$.
- 4. iterasyon, $[0{,}5;\,0{,}625]$: $c = 0{,}5625$, $f(0{,}5625)=-0{,}1618$; hata $\frac{0{,}625-0{,}5}{2^4} \approx 0{,}0078 < 0{,}01$ (sağlandı).

Sonuç: $x_{\text{kök}} \approx 0{,}5625$. Aralık genişliği $1 \to 0{,}5 \to 0{,}25 \to 0{,}125$ diye daralır; kök hiçbir zaman $[0,1]$ dışına çıkmaz. Hoca bunu 100 birimlik bir aralığın önce 50, sonra 25 birimlik parçaya inmesine benzetti.

> **Ders sonrası not:** Ekrandaki hata ifadesinde o anki (zaten daralmış) aralık bir de $2^n$'e bölünüyor; bu daralmayı iki kez saymaktır. Ölçüt büyük olasılıkla ilk aralıkla kurulmalıdır: $\frac{b_0 - a_0}{2^n}$. Gerçek kök $2-\sqrt{2} \approx 0{,}5858$ olduğundan (python ile doğrulandı) $0{,}5625$'in hatası yaklaşık $0{,}023$'tür ve $0{,}01$'den büyüktür; 7 iterasyon gerekir.

## 4. Regula falsi (yanlış nokta, doğrusal interpolasyon) yöntemi

### 4.1 Motivasyon: $1/2$ yerine değişken bir oran

İkiye bölmede her adımda $c = (a+b)\cdot\frac{1}{2}$ alınır. Hoca, $1/2$ yerine örneğin $3/4$ alınırsa ne olacağını sordu. Kök o tarafa yakınsa şanslı oluruz ve hızlı ilerleriz; değilse şanssız oluruz. Sabit bir oran bazen iyi bazen kötü çalışır.

Çözüm, oranı her iterasyonda fonksiyonun değerlerine göre belirlemektir: $(a, f(a))$ ve $(b, f(b))$ noktalarından bir doğru geçirilir ve bu doğrunun $x$ eksenini kestiği nokta yeni $c$ olur. İki noktadan bir doğru üretmek bir interpolasyondur (ilk derste kısaca geçmişti). Yönteme regula falsi, false position, yanlış nokta ya da doğrusal (lineer) interpolasyon yöntemi denir (ekrandan, 00:45:00). Adı, kökün konumunun doğruyla "yanlış" (yaklaşık) belirlenmesinden gelir. İkiye bölmeden daha hızlı yakınsar, ama yine de belli bir noktadan sonra yavaştır.

Koşullar ikiye bölmeyle aynıdır: doğrusal olmayan, analitik çözümü olmayan tek bilinmeyenli denklem; kapalı aralık; kökün aralıkta olduğunun ispatı.

### 4.2 Formülün çıkarılması

Doğru denklemiyle (ekrandan, 00:50:00): eğim $m = \dfrac{f(b) - f(a)}{b-a}$, doğru $y - f(b) = m(x - b)$. Kesişim noktasında $y = 0$ ve $x = c$ konur: $-f(b) = m(c-b)$, buradan $c = b - \frac{f(b)}{m}$. $m$ yerine yazılıp düzenlenince:

$$c = \frac{b\,f(a) - a\,f(b)}{f(a) - f(b)}$$

Üçgen benzerliğiyle (ekrandan, 01:05:00): $a f(a) c_1$ ve $b f(b) c_1$ üçgenleri benzerdir ("kelebek" biçimi):

$$\frac{-f(a)}{c_1 - a} = \frac{f(b)}{b - c_1}$$

İçler dışlar çarpımı: $-f(a)(b-c_1) = f(b)(c_1 - a)$, yani $-f(a)b + f(a)c_1 = f(b)c_1 - f(b)a$. $c_1$'li terimler bir yana toplanır: $c_1(f(a)-f(b)) = f(a)b - f(b)a$. Sonuç aynı formüldür.

**Soru:** Bu formül iki üçgenin benzerliğinden de çıkar mı? **Cevap:** Evet; doğru denklemine girmeden, geometrik olarak benzer üçgenlerden aynı $c_1$ bulunur.

Güncelleme kuralları (ekrandan, 00:50:00):

- $f(a)\cdot f(c) < 0$ ise $b = c$.
- $f(a)\cdot f(c) > 0$ ise $a = c$.
- $f(a)\cdot f(b) = 0$ ise $a$ ya da $b$'den biri ya da ikisi de köktür.

> **Hocanın vurgusu:** Formülü ezberlemenin bir anlamı yok; önemli olan yeni $c$ noktasının $1/2$ yerine fonksiyon değerlerine bağlı olarak güncellendiğini bilmek.

### 4.3 Örnek: $f(x)=x^3-2x^2-5$, $[2,3]$, hata $0{,}01$

Ekrandaki soruda fonksiyonun ilk terimi yanlış yazılmıştı; hoca bunun $x^3$ olacağını belirterek düzeltti (ekrandan, 00:55:00).

- 1. adım: $f$ sürekli. $f(2) = 8 - 8 - 5 = -5$, $f(3) = 27 - 18 - 5 = 4$. $f(2)\cdot f(3) < 0$, aralıkta kesinlikle kök var.
- 2. adım: $a=2\ (-)$, $b=3\ (+)$. $x_1 = \dfrac{a f(b) - b f(a)}{f(b) - f(a)} = \dfrac{2\cdot 4 - 3\cdot(-5)}{4 + 5} = \dfrac{23}{9} = 2{,}556$.

İkiye bölme burada $2{,}5$ verirdi; regula falsi biraz farklı bir nokta verdi. Hoca, oranın her adımda değiştiğini, sonraki adımlarda farkın daha belirgin olacağını söyledi.

- $f(2{,}556) = -1{,}36757638$, kök $[2{,}556;\, 3]$ aralığındadır; $a = 2{,}556$ (ekrandan, 01:00:00).
- 3. adım: $x_2 = \dfrac{2{,}556\cdot f(3) - 3\cdot f(2{,}556)}{f(3) - f(2{,}556)} = 2{,}669124411$, $f(2{,}669) = -0{,}23413769$. Hata $\dfrac{3-2{,}669124411}{2^3} = 0{,}041359 \not< 0{,}01$; $a = 2{,}669$.
- 4. adım: $x_3 = \dfrac{2{,}669\cdot f(3) - 3\cdot f(2{,}669)}{f(3) - f(2{,}669)} = 2{,}687318278$. Hata $\dfrac{3 - 2{,}687318278}{2^4} = 0{,}019542$; ekranda bu "$< 0{,}01$" kabul edilip kök $x_{\text{kök}} \approx 2{,}69$ yazıldı.

Hoca, ekrandaki ölçütün sağlandığının söylendiğini, ama yuvarlayınca $0{,}02$ olduğu için bir iterasyon daha gitmenin daha mantıklı olacağını belirtti. Ayrıca durma koşulu olarak $|x_{n+1} - x_n| < \varepsilon$ de kullanılabileceğini söyledi: tahminler bir yerden sonra köke "oturur" ve ardışık değerler arasındaki değişim çok küçülür.

> **Ders sonrası not:** $0{,}019542$ değeri $0{,}01$'den küçük değildir. Bir adım daha (python ile) $x_4 \approx 2{,}6901$ verir ve $\frac{3-2{,}6901}{2^5} \approx 0{,}0097 < 0{,}01$ olur. Kök yaklaşık $2{,}6906$'dır. Ayrıca regula falsi'de aralık her adımda yarılanmadığı için $(b-a)/2^n$ ifadesi büyük olasılıkla gerçek bir hata sınırı değildir; $|x_{n+1}-x_n|$ ölçütü bu yöntem için daha uygundur.

## 5. Hangi yöntem ne zaman?

**Soru:** Üç yöntem görüldü; hangisinin kullanılacağına nasıl karar verilir? En son yöntem en iyisi mi? **Cevap:** Regula falsi ikiye bölmeden, ikiye bölme grafik yönteminden daha hızlıdır. Bu yöntemler ve sonrakiler birbirinin açığını kapatmak için tasarlanmıştır; anlatılmayan onlarca türev yöntem de vardır. Grafik yöntemi sıralı bir dizide tek tek arama yapmaya (doğrusal arama) benzer. Değerler sıralı olduğundan ikili aramaya karşılık gelen ikiye bölme daha hızlıdır; daha da hızlandırmak için interpolasyon yöntemi kullanılır. Formül unutulduğunda bile ikiye bölme kolayca kodlanabilir.

**Soru:** Neden yalnız en iyi yöntem değil de üçü birden görülüyor? **Cevap:** Bir yöntemin neden daha iyi olduğunu anlamak için daha kötüsünü görmek gerekir. Ayrıca algoritmik olarak her biri farklı bir fikir taşır: örneğin $1/2$ yerine daha hassas, değişken bir katsayı bulmak.

## 6. Kök bulmadan arama algoritmalarına

Aradan sonra hoca kök bulma yöntemlerini dizide arama algoritmalarına bağladı (ekrandan, 01:20:00 ve 01:30:00).

### 6.1 Aralıktan diziye

$[a,b]$ aralığındaki sayılar sıralıdır. Kök aramak bir arama işlemi olduğundan bu, sıralı bir dizide eleman aramaya çevrilebilir. C'de diziler $0$'dan $n-1$'e indekslenir; $a$'ya karşılık left ($l = 0$), $b$'ye karşılık right ($r = n-1$) alınır. Aranan değer `key` kullanıcıdan alınır.

### 6.2 Doğrusal (sıralı) arama

Bir öğrencinin tarifiyle: sıfırdan başlanır, aranan değere eşit eleman bulunana kadar indeks artırılır. Koşulda iki şart vardır ve sıra önemlidir:

```c
l = 0;
r = n - 1;
while (l <= r && A[l] != key)
    l++;
if (l < n)
    found;
else
    not found;
```

Şartlar ters yazılırsa, örneğin 10 elemanlı dizide $l=10$ olduğunda önce `A[10]`'a bakılır, yani dizinin dışına erişilir. Önce `l <= r` yazılırsa, bu şart yanlış olduğunda `&&` operatörü ikinci şarta hiç bakmaz. Ekrandaki kod parça koddur (yalancı kod), derlenmedi.

### 6.3 İkili arama (binary search)

Dizi zaten sıralıysa tek tek bakmak gereksizdir. İkili arama önce ortadaki elemana bakar: aranan oysa bulunmuştur; aranan ortadakinden büyükse yalnız üst yarıya, küçükse yalnız alt yarıya bakılır. Böylece her adımda dizinin yarısı elenir. Tahtadaki kod (ekrandan, 01:30:00):

```c
l = 0;
r = n - 1;
m = (l + r) / 2;        /* (l + r) * (1/2) */
while (l < r) {
    if (A[m] > key)
        r = m - 1;
    else if (A[m] < key)
        l = m + 1;
    m = (l + r) / 2;
}
```

Orta indis tam sayıya yuvarlanır; C'de tam sayı bölmesi bunu kendiliğinden yapar. `A[m] > key` ise aranan sol taraftadır ve right `m-1`'e çekilir; `A[m] < key` ise left `m+1` yapılır. Eşitlik durumunda eleman bulunmuştur. $l$ ve $r$ birbirine yaklaşır ve birbirini geçmemelidir; bu yüzden döngü koşulu $l$ ile $r$'yi karşılaştırır. Bu, ikiye bölmede $a$ ile $b$'nin birbirine yaklaşmasıyla aynıdır. Hoca ayrıca döngü koşuluna `A[m] != key` şartının da eklenebileceğini konuştu.

**Soru:** Neden $m+1$ ya da $m-1$ veriliyor? **Cevap:** $A[m]$'nin aranan değerden büyük ya da küçük olduğu zaten biliniyor; $m$'nin kendisi aday değildir, bu yüzden bir sonraki/önceki indeksten devam edilir.

**Soru:** Döngü, eleman bulunduğu anda bitiyor mu? **Cevap:** Burada yalnız indislerin değişimi yazıldı; bulunduğunda çıkmak için ek bir koşul ya da değişken gerekir. Tam kod ayrıca yazılacaktır.

### 6.4 İnterpolasyon araması

İkili aramada orta indis $(l+r)\cdot\frac{1}{2}$ ile bulunur. Regula falsi formülünde $a \to l$, $b \to r$, $f(a) \to A[l]$, $f(b) \to A[r]$ konursa:

$$m_2 = \frac{r\cdot A[l] - l\cdot A[r]}{A[l] - A[r]}$$

Bu, orta noktayı daha hassas güncelleyen interpolasyon aramasıdır (ekrandan, 01:30:00).

> **Ders sonrası not:** Bu ifade, regula falsi'deki "değerin sıfır olduğu yer" mantığını taşır; dizide belirli bir `key` aranırken büyük olasılıkla $A[l]$ ve $A[r]$ yerine $A[l]-key$ ve $A[r]-key$ kullanılmalıdır. Bilinen biçimi $m = l + \frac{(key - A[l])(r-l)}{A[r]-A[l]}$'dir.

Hoca bunu bir kitap benzetmesiyle anlattı: 1000 sayfalık bir kitapta 300. sayfayı arıyorsunuz. Sayfaları tek tek çevirmek doğrusal (sıralı) aramadır. 500. sayfayı açıp "300 daha küçük, 0 ile 500 arasına bakayım", sonra 250 ile 500 arasına bakmak ikili aramadır. Kitabı elinizle yaklaşık doğru yerden açmak, sonra biraz ileri ya da geri gitmek interpolasyon aramasıdır.

## 7. Açık yöntemler ve Newton-Raphson

### 7.1 Açık yöntemler

Açık yöntemler kapalı yöntemlere göre görece hızlıdır, ama arkalarında daha ciddi bir matematik vardır ve sonuca yaklaşmak yerine sonuçtan uzaklaşabilirler (ıraksama). Bu derste Newton-Raphson ve secant (kiriş) yöntemleri işlendi; tekrarlama (sabit nokta) yöntemi sonraya kaldı (ekrandan, 02:10:00). Secant, Newton-Raphson'un bir eksiğini kapatan, onu iyileştiren bir yöntemdir.

### 7.2 Newton-Raphson'un fikri

Yöntem doğrusal olmayan, analitik çözümü olmayan tek bilinmeyenli denklemlerde kullanılır ve açık aralıklı bir yöntemdir: $[a,b]$ verilse de bulunan değerler aralığın dışına çıkabilir. Yakınsadığında çok hızlı yakınsar. Fonksiyonun türevini kullanarak köke yaklaşır. Bir başlangıç değeri verilir; verilmezse aralığın alt sınırından ($a$) başlamak önerilir.

Regula falsi'de iki nokta arasına doğru çizilmişti. Newton-Raphson'da bunun yerine $x_0$ noktasındaki türev, yani teğetin eğimi hesaplanır. Teğet bir doğrudur; bu doğrunun $x$ eksenini kestiği nokta ($y = 0$) bir sonraki tahmin $x_1$ olur. $x_1$'de yeniden teğet çizilir ve $x_2$ bulunur; köke çok hızlı ulaşılır (ekrandan, 01:35:00).

### 7.3 Formülün çıkarılması

$x_0$ ve $f(x_0)$ bilinir, eğim $m = f'(x_0)$'dır. Eğimi ve bir noktası bilinen doğru (ekrandan, 01:40:00):

$$y - f(x_0) = f'(x_0)(x - x_0)$$

$x_1$ noktasında doğru $x$ eksenini keser, yani $y=0$, $x = x_1$:

$$-\frac{f(x_0)}{f'(x_0)} = x_1 - x_0 \quad\Rightarrow\quad x_1 = x_0 - \frac{f(x_0)}{f'(x_0)}$$

Genel biçim:

$$x_{n+1} = x_n - \frac{f(x_n)}{f'(x_n)}$$

$x_n$, $f(x_n)$ ve $f'(x_n)$ bilindiği için $x_{n+1}$ hesaplanır, ardından $x_{n+2}$, ... diye sürer.

**Soru:** $n+1$ rastgele bir değer mi? **Cevap:** Hayır; $x_n$ o anki nokta, $x_{n+1}$ bir sonraki iterasyonda bulunacak noktadır. Rastgele olan yalnızca başlangıçta verilen $x_0$'dır.

**Soru:** O noktada çizilen teğetin eğimi $m$ mi oluyor? **Cevap:** Evet, eğim (slope) teğetin eğimidir ve türevle bulunur.

### 7.4 Iraksama ve türev sorunu

$f(x_n)/f'(x_n)$ oranının işareti yüzünden $x_n$'e köke doğru değil ters yönde bir şey eklenebilir; o zaman kökten uzaklaşılır. Bu yüzden ekranda, son sınırdan başlandığında yöntemin ıraksayabileceği, alt sınırdan başlanmasının önerildiği yazıyordu (bazen tersi de olabilir) (ekrandan, 01:45:00). Diğer güçlük türev almaktır: türevi zor bir fonksiyonda yöntem zorlaşır.

### 7.5 Durma koşulu

**Soru:** $x_{n+1} = x_n$ olduğunda mı durulur? **Cevap:** Eşitliğe bakılmaz; $|x_{n+1} - x_n|$ belli bir $\varepsilon$'dan küçük olunca durulur. Bir yerden sonra işlem sabitleşir ve değerler "oturur". Gerçek kök $p$ biliniyorsa $|p - x_n|$ de kullanılabilir, ama gerçek kök genelde verilmez; en makul ölçüt ardışık farktır.

Hoca, mantığın lise matematiği düzeyinde basit olduğunu söyledi.

### 7.6 Örnek: $x^3 - 7x^2 + 14x - 6 = 0$, $[0,1]$, hata $10^{-6}$

(ekrandan, 01:45:00) $f(x) = x^3 - 7x^2 + 14x - 6$, $f'(x) = 3x^2 - 14x + 14$, $x_0 = 0$ (alt sınır).

- $x_1 = 0 - \dfrac{f(0)}{f'(0)} = 0 - \dfrac{-6}{14} = 0{,}4286$. $|x_1 - x_0| \not< 10^{-6}$, devam.
- $x_2 = 0{,}4286 - \dfrac{f(0{,}4286)}{f'(0{,}4286)} \approx 0{,}5697$. Fark hâlâ büyük, devam.
- $x_3$ aynı biçimde bulunur; mutlak fark $\varepsilon$'dan küçük olana kadar (belki 5, belki 500 iterasyon) sürer.

Derste ilk iki adım yapıldı; sonuç için "Örnek Sorular" bölümüne bakın.

### 7.7 Örnek: kutu (konteyner) problemi

Soru (ekrandan, 01:50:00): Kenar uzunluğu $a=6$ olan kare bir levhanın dört köşesinden $x$ uzunluğunda kareler kesilerek üstü açık bir kutu yapılıyor. Hacmi en büyük yapan $x$ değerini Newton-Raphson ile bulunuz. Başlangıç değeri 0, kabul edilebilir hata 0,001.

Kesilen kenarlar katlanınca taban $(6-2x)\times(6-2x)$, yükseklik $x$ olur:

$$V = (6-2x)^2 x = (36 - 24x + 4x^2)x = 4x^3 - 24x^2 + 36x$$

Ekranda bu ifade 4'e bölünerek $V = x^3 - 6x^2 + 9x$ diye sadeleştirilmiş. Bir fonksiyonun en büyük/en küçük noktası için türev alınıp sıfıra eşitlenir: $V' = 3x^2 - 12x + 9 = 0$, 3'e bölünce $x^2 - 4x + 3 = 0$, yani $(x-3)(x-1) = 0$, $x = 3$ ya da $x = 1$ (analitik çözüm). $x=3$'te taban kenarı $6 - 6 = 0$ olur, kutu oluşmaz; bu yüzden $x=1$ alınır. Taban $4\times 4$, yükseklik 1, hacim $(6-2\cdot 1)^2\cdot 1 = 16$.

Sayısal çözümde Newton-Raphson $f(x) = x^2 - 4x + 3$ fonksiyonuna uygulanır, $f'(x) = 2x - 4$. Yani hacim fonksiyonunun türevinin kökü aranır; algoritma içinde de bir türev gerektiği için fiilen ikinci türevle çalışılır.

- $x_0 = 0$: $x_1 = 0 - \dfrac{3}{-4} = 0{,}75$
- $x_2 = 0{,}975$
- $x_3 = 0{,}9997$ (ekranda/altyazıda "9.996" diye okunan değer; python ile $0{,}99970$)
- Sonraki adım $\approx 1$; ardışık fark $0{,}001$'in altına inince durulur ve $x \approx 1$ bulunur.

Hoca önce analitik ve sayısal çözümü karıştırdığını, analitik çözümün türevi sıfıra eşitlemek, sayısal çözümün ise o türevin kökünü Newton-Raphson ile aramak olduğunu belirtti.

**Soru:** Bulunan değerin en büyük mü en küçük mü olduğu nasıl anlaşılır? **Cevap:** $x$ yerine başka bir değer konarak karşılaştırılır: örneğin $x = 0{,}5$ için $V = 5\cdot 5\cdot 0{,}5 = 12{,}5 < 16$. Bu tür problemler lisede en büyük/en küçük problemleri olarak görülür; gerçek dünyada konteyner problemi diye bilinir.

**Soru:** Hacim ifadesinde neden $x$ ile çarpılıyor? **Cevap:** Kesilen kenarlar katlanıp yükseklik olur; kalan karenin alanı $(6-2x)^2$, yüksekliği $x$'tir.

> **Ders sonrası not:** Altyazıda hacim fonksiyonu "$x^3 - 6x^2 - 9x$" diye geçiyor; ekrandaki doğru ifade $x^3 - 6x^2 + 9x$'tir.

### 7.8 Newton-Raphson'un Taylor serisinden çıkarılması

Soru (ekrandan, 01:55:00): Newton-Raphson formülü Taylor serisinden çıkarılabilir mi? $f(x)=0$ aranıyor ve $h = x_1 - x_0$:

$$f(x_0 + h) = f(x_0) + f'(x_0)\frac{h}{1!} + f''(x_0)\frac{h^2}{2!} + f'''(x_0)\frac{h^3}{3!} + \dots$$

İlk iki terim alınırsa $f(x_1) = f(x_0) + f'(x_0)(x_1 - x_0)$. $f(x_1) = 0$ istendiği için:

- $f(x_0) + f'(x_0)(x_1 - x_0) = 0$
- $f'(x_0)(x_1 - x_0) = -f(x_0)$
- $x_1 - x_0 = -f(x_0)/f'(x_0)$
- $x_1 = x_0 - f(x_0)/f'(x_0)$

Aynı formül çıkar; $0$ ve $1$ yerine $n$ ve $n+1$ yazılınca genel biçim elde edilir. Hoca bunu bir tür ispat olarak sundu.

## 8. Secant (kiriş) yöntemi

### 8.1 Fikir

Newton-Raphson'da $x_n$ ve $f(x_n)$ kolayca bulunur, ama $f'(x_n)$'i bulmak her zaman kolay, hatta mümkün değildir. Örneğin $\sin^2 x\cdot e^x\cdot \log x \cdot x^n$ ya da $x^x$ gibi fonksiyonların türevini almak zordur. Secant yönteminde türev, $x_k$ noktasına çok yakın bir $x_{k-1}$ noktası alınıp bu iki noktanın fonksiyon değerleri bir doğruyla (kiriş, secant) birleştirilerek yaklaşık bulunur; bu dolaylı yoldan türev almaktır (ekrandan, 02:00:00).

$$f'(x_k) \approx m = \frac{f(x_{k-1}) - f(x_k)}{x_{k-1} - x_k}$$

Doğru $y - f(x_k) = m(x - x_k)$ yazılıp $y=0$ konarak, ya da doğrudan Newton-Raphson formülündeki türev yerine bu eğim yazılarak:

$$x_{k+1} = x_k - \frac{f(x_k)}{\dfrac{f(x_{k-1}) - f(x_k)}{x_{k-1} - x_k}} = x_k - \frac{(x_{k-1} - x_k)\, f(x_k)}{f(x_{k-1}) - f(x_k)}$$

Değişen tek şey türev yerine bu eğimin yazılmasıdır; geri kalan her şey Newton-Raphson ile aynıdır. Hoca slayttaki indis yazım hatalarını derste düzeltti. Yöntem iki başlangıç değeri ister; ikinci değer kolayca seçilebilir (örneğin $x_{-1}$'den $x_0$'a geçildiği varsayılır). Başlangıç değerleri farklı seçilirse köke daha erken ya da geç ulaşılır, ama yine aynı köke ulaşılır.

### 8.2 Örnek: $f(x) = \dfrac{e^x}{x} - \dfrac{\sin x}{x^2} + 2x - 10$

Soru (ekrandan, 02:05:00): Kiriş metodunu kullanarak fonksiyonun kökünü hesaplayınız; başlangıç değerleri $x_{-1} = 10$ ve $x_0 = 5$.

Formül: $x_{n+1} = x_n - \dfrac{f(x_n)\,[x_{n-1} - x_n]}{f(x_{n-1}) - f(x_n)}$.

1. iterasyon ($n=0$):

$$x_1 = x_0 - \frac{f(x_0)[x_{-1} - x_0]}{f(x_{-1}) - f(x_0)} = 5 - \frac{f(5)\,[10 - 5]}{f(10) - f(5)} = 4{,}931924$$

Python ile $f(5) \approx 29{,}72$, $f(10) \approx 2212{,}65$ (ara adım eklendi). Altyazıda bu değerler "10" ve "5" diye geçiyor; bunlar fonksiyon değeri değil, $x_{-1}$ ve $x_0$ başlangıç değerleridir.

2. iterasyonda $x_1$ ve $x_0$ kullanılarak $x_2 \approx 3{,}81$ bulunur; 3. iterasyonda $x_2$ ve $x_1$, ... diye $x_9$'a kadar gidilir. İlerledikçe kökte değişim olmadığı görülür; $x_9 - x_8$ neredeyse sıfırdır ve algoritma durdurulur.

<!-- BELİRSİZ: 2. iterasyondan sonraki değerler ekranda okunamadı; aşağıdaki "Örnek Sorular" bölümünde python ile hesaplanan değerler verildi. -->

**Soru:** Secant'ta da türev alınmıyor mu? **Cevap:** Hayır; formülde türevli bir terim yoktur. İki başlangıç noktası formüle konur; türevin yerini iki nokta arasındaki doğrunun eğimi alır.

**Soru:** Secant'ta $x_k$ noktasının değil de iki nokta arasındaki bir yerin türevi bulunmuş olmuyor mu? **Cevap:** Evet, bu yaklaşık bir türevdir. $x_{k-1}$ ile $x_k$ ne kadar yakınsa gerçek türeve o kadar yaklaşılır. Bu yüzden Newton-Raphson ile secant aynı köke ulaşır, ama iterasyon sayıları farklı olabilir (örneğin Newton-Raphson $x=1$'den, secant $x=1$ ve $x=0$'dan başlatıldığında).

## 9. Tekrarlama (sabit nokta) yöntemine giriş ve kodlama üzerine

Zaman kalmadığı için tekrarlama metodu (fixed point iteration) yalnız kısaca tanıtıldı. Verilen fonksiyonda bir terim (örneğin $x$'li terim ya da $x^2$ terimi) yalnız bırakılarak bir yardımcı doğru ya da eğri elde edilir ve arama bu yardımcı fonksiyon üzerinden yapılır. Yardımcı fonksiyon birçok biçimde seçilebilir; uygun seçim hedefe aralıklarla ya da daha hızlı yaklaşmayı sağlar.

**Soru:** Bu algoritmalar kodlanmak istense türev nasıl alınacak? **Cevap:** Bir fonksiyonun türevini sembolik olarak almak algoritmik olarak zordur; örneğin $x^2 \cdot \log x \cdot \sin x$ için çarpımın türevi kuralını uygulayan bir algoritma gerekir. MATLAB gibi araçlar bunu sembolik olarak yapar. İleride sayısal türev konusu görülünce türev yaklaşık hesaplanabilecek ve Newton-Raphson kodlanabilecektir. O zamana kadar Newton-Raphson yerine secant kodlanabilir; ikiye bölme ve interpolasyon (regula falsi) doğrudan kodlanabilir.

> **Ek bilgi (derste anlatılmadı):** Sabit nokta yönteminde $f(x)=0$ denklemi $x = g(x)$ biçimine getirilir ve $x_{n+1} = g(x_n)$ iterasyonu uygulanır. Kökün çevresinde $|g'(x)| < 1$ ise iterasyon yakınsar.

## Örnek Sorular

### Soru 1 (ekrandan, 00:05:00)

$\sin x = x - \frac{x^3}{3!} + \frac{x^5}{5!} - \frac{x^7}{7!} + \frac{x^9}{9!}$ serisinin ilk beş terimini kullanarak $\sin(0{,}5)$ hesaplanırken mutlak ve bağıl hata ne olur? $\sin(0{,}5)$'in gerçek değeri $0{,}47926$ olarak verilmiştir (işlemleri 6D alınız). Şıklar: a) $(0{,}000001$ ve $0{,}000002)$, b) $(0{,}00001$ ve $0{,}00002)$, c) $(0{,}000091$ ve $0{,}000002)$, d) $(0{,}000001$ ve $0{,}000012)$, e) $(0{,}0000001$ ve $0{,}000002)$.

> **Çözüm (derste verilen):** $\sin(0{,}5) \approx 0{,}5 - 0{,}020833 + 0{,}000260 - 0{,}000002 + 0 = 0{,}479425$. Mutlak hata $0{,}000001$, bağıl hata $0{,}000002$; cevap (a). Gerçek değerin büyük olasılıkla $0{,}479426$ olması gerektiği için 1.1'deki ders sonrası nota bakın.

### Soru 2 (ekrandan, 00:05:00)

$0{,}001625$ ve $333{,}045$ sayılarının normalize edilmiş kayan nokta gösterimi aşağıdakilerden hangisidir? a) $0{,}1625\times10^{-2}$ ve $0{,}333045\times10^{3}$, b) $0{,}1625\times10^{-3}$ ve $0{,}333045\times10^{3}$, c) $0{,}1625\times10^{-2}$ ve $0{,}333045\times10^{4}$, d) $0{,}1625\times10^{-3}$ ve $3{,}33045\times10^{3}$, e) $0{,}1625\times10^{6}$ ve $0{,}333045\times10^{3}$.

> **Çözüm (derste verilen):** Cevap (a). Virgülden sonraki ilk basamak anlamlı olacak biçimde kaydırılır; sayı $10^k$ kat büyütülürse üs $10^{-k}$ olur.

### Soru 3 (ekrandan, 00:05:00)

50000 kg gerçek ağırlık kantarda 100 kg hatayla, 5 g gerçek ağırlık terazide 0,01 g hatayla ölçülmüştür. Hangisi daha hassastır? Görülen şıklar: b) Kantar daha hassas ölçmektedir, c) Terazi daha hassas ölçmektedir, d) Her ikisi de aynı hassaslıkta ölçmektedir ve %2 hata yapılmıştır, e) Kantarın yaptığı ölçüm hatası terazinin 2 katıdır.

<!-- BELİRSİZ: Soru metni ve (a) şıkkı ekranda görünmüyor; soru, ekrandaki cevap ve altyazıdan kuruldu. -->

> **Çözüm (derste verilen):** Kantar: $100/50000 = \%0{,}2$; terazi: $0{,}01/5 = \%0{,}2$. Bağıl hatalar eşit olduğundan iki ölçüm aynı hassasiyettedir. (d) şıkkındaki "%2" ifadesi hesapla uyuşmuyor; bağıl hata %0,2'dir.

### Soru 4 (ekrandan, 00:10:00)

$f(x) = \ln(x+1)$ fonksiyonunun $x = 1$ noktasında Taylor serisini ($\sum_{n=0}^{\infty} \frac{f^{(n)}(x)(x-1)^n}{n!}$) bulurken elde etmiş olduğunuz sonuçlardan hangisi yanlış olur? a) $f^{(n)}(x) = (x+1)^{-n}(-1)^{n}(n-1)!$, b) $f^{(n)}(x) = (x+1)^{-n}(-1)^{n+1}(n-1)!$, c) $f^{(n)}(1) = 2^{-n}(-1)^{n+1}(n-1)!$, d) $\sum_{n=0}^{\infty} \frac{(-1)^{n+1}(x-1)^n}{2^n\, n}$, e) Hepsi doğrudur.

> **Çözüm (derste verilen):** Türevlerden $f^{(n)}(x) = (x+1)^{-n}(-1)^{n+1}(n-1)!$ bulunur; (a)'daki $(-1)^n$ işareti yanlıştır. Cevap (a). Serinin $n=0$ terimi ($\ln 2$) için 1.4'teki ders sonrası nota bakın.

### Soru 5 (ekrandan, 00:30:00)

$f(x) = x^3 - 7x^2 + 14x - 6$ fonksiyonunun $[0,1]$ aralığındaki kökünü ikiye bölme yöntemiyle $\varepsilon = 0{,}01$ hatayla bulunuz.

> **Çözüm (derste verilen):** 3.4'teki adımlar: $0{,}5 \to 0{,}75 \to 0{,}625 \to 0{,}5625$; $x_{\text{kök}} \approx 0{,}5625$. Doğru hata ölçütüyle 7 iterasyon gerektiği için 3.4'teki ders sonrası nota bakın.

### Soru 6 (ekrandan, 00:55:00)

$f(x) = x^3 - 2x^2 - 5$ fonksiyonunun en az bir kökünü $[2,3]$ aralığında 0,01 hata ile (regula falsi yöntemiyle) bulunuz.

> **Çözüm (derste verilen):** $x_1 = 23/9 \approx 2{,}556$, $x_2 \approx 2{,}669124$, $x_3 \approx 2{,}687318$; $x_{\text{kök}} \approx 2{,}69$. Gerçek kök yaklaşık $2{,}6906$ (python ile doğrulandı).

### Soru 7 (ekrandan, 01:45:00)

$x^3 - 7x^2 + 14x - 6 = 0$ denkleminin Newton-Raphson metodunu kullanarak $[0,1]$ aralığında $10^{-6}$'dan az hatayla bir kökünü bulunuz.

> **Çözüm (derste verilmedi):** Derste ilk iki adım yapıldı. $x_0 = 0$ ile python'da hesaplanan iterasyonlar: $x_1 = 0{,}428571$, $x_2 = 0{,}569724$, $x_3 = 0{,}585592$, $x_4 = 0{,}5857864086$, $x_5 = 0{,}5857864376$. $|x_5 - x_4| \approx 2{,}9\times10^{-8} < 10^{-6}$ olduğundan durulur: $x \approx 0{,}585786$ ($= 2 - \sqrt{2}$). İkiye bölmenin 4 adımda $0{,}5625$'te kaldığı aynı köke Newton-Raphson 5 adımda $10^{-6}$ duyarlıkla ulaşır.

### Soru 8 (ekrandan, 01:50:00)

Kenar uzunluğu $a$ olan ($a=6$) bir kare dört köşesinden $x$ uzunluğunda kesilerek üstü açık bir kutu hâline getirilmektedir. Bu kutunun hacmini maksimum yapan $x$ değerini Newton-Raphson yöntemi ile bulunuz. Başlangıç değerini 0, kabul edilebilir hatayı 0,001 alınız.

> **Çözüm (derste verilen):** $V = x^3 - 6x^2 + 9x$ (sadeleştirilmiş), $V' = 0 \Rightarrow f(x) = x^2 - 4x + 3$, $f'(x) = 2x - 4$. $x_1 = 0{,}75$, $x_2 = 0{,}975$, $x_3 \approx 0{,}99970$, $x_4 \approx 1{,}0000$; $|x_4 - x_3| < 0{,}001$, $x \approx 1$. En büyük hacim $(6-2)^2\cdot 1 = 16$.

### Soru 9 (ekrandan, 01:55:00)

Newton-Raphson yönteminin formülünü Taylor serisinden yararlanarak çıkarabilir miyiz?

> **Çözüm (derste verilen):** Evet; 7.8'deki gibi $f(x_0+h)$ açılımının ilk iki terimi sıfıra eşitlenir ve $x_1 = x_0 - f(x_0)/f'(x_0)$ elde edilir.

### Soru 10 (ekrandan, 02:05:00)

Kiriş metodunu kullanarak $f(x) = \dfrac{e^x}{x} - \dfrac{\sin x}{x^2} + 2x - 10$ fonksiyonunun kökünü hesaplayınız. Başlangıç değeri olarak $x_{-1} = 10$ ve $x_0 = 5$ kullanınız.

> **Çözüm (derste verilen kısım ve python ile tamamlanan kısım):** Derste $x_1 = 4{,}931924$ ve $x_2 \approx 3{,}81$ gösterildi. Python ile devamı: $x_2 = 3{,}813366$, $x_3 = 3{,}234929$, $x_4 = 2{,}754669$, $x_5 = 2{,}578048$, $x_6 = 2{,}544745$, $x_7 = 2{,}543023$, $x_8 = 2{,}5430087$, $x_9 = 2{,}5430087$. $|x_9 - x_8| \approx 6\times10^{-9}$; kök $\approx 2{,}543009$.

### Soru 11 (derste sözlü, 01:12:20)

$[a,b]$ aralığındaki sayılar sıralı mıdır? Bu aralıkta kök aramayı sıralı bir dizide arama olarak düşünürsek, tek tek arayan algoritma nasıl yazılır?

> **Çözüm (derste verilen):** Sayılar sıralıdır. Doğrusal arama: `l = 0; r = n-1; while (l <= r && A[l] != key) l++;` ardından `l < n` ise bulundu, değilse bulunamadı. Şartların sırası, dizinin dışına erişmemek için önemlidir (6.2).

### Soru 12 (derste sözlü, 01:21:15)

Sıralı dizide ikili arama yaparken nasıl bir döngü yazılmalı, orta eleman aranandan büyükse hangi sınır güncellenir?

> **Çözüm (derste verilen):** `while` döngüsü kullanılır; `A[m] > key` ise `r = m - 1`, `A[m] < key` ise `l = m + 1`, sonra `m = (l + r) / 2`. Döngü $l$ ile $r$ birbirini geçmeden sürer (6.3).

## Dersin Toparlaması

Bu derste doğrusal olmayan denklemlerin kökünü bulan yöntemler, her biri bir öncekinin zorluğunu aşan bir zincir olarak işlendi. Kapalı yöntemlerde kök verilen $[a,b]$ aralığında kalır: grafik yöntemi sabit adımlarla ilerleyip işaret değişiminde adımı küçültür, ikiye bölme aralığı her adımda yarıya indirir, regula falsi ise $1/2$ yerine iki uç noktadan geçen doğrunun $x$ eksenini kestiği noktayı kullanır. Bu üç yöntem sıralı dizide doğrusal arama, ikili arama ve interpolasyon aramasına karşılık gelir. Açık yöntemlerde arama aralığın dışına çıkabilir: Newton-Raphson teğetin eğimini (türevi) kullanarak çok hızlı yakınsar ama ıraksayabilir ve türev gerektirir; secant türevi iki noktadan geçen kirişin eğimiyle değiştirerek bu sorunu giderir.

Bir sonraki derste tekrarlama (sabit nokta) yöntemiyle bu konu tamamlanacak, ardından matrislerin kısa bir tekrarıyla birlikte birden fazla bilinmeyenli doğrusal denklem sistemlerinin sayısal çözüm yöntemlerine geçilecek. Newton-Raphson'u kodlamak için gereken sayısal türev konusu da ileride görülecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
