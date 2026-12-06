# Ders 3 Çalışma Özeti

## Genel Konular

- Reel kökün varlığı ve ara değer teoremi
  - $[a,b]$ aralığında sürekli bir $f$ için $f(a)\cdot f(b) < 0$ ise (işaret değişimi, "zero crossing") aralıkta en az bir reel kök vardır.
  - Grafik $x$ eksenini hiç kesmiyorsa reel kök yoktur. Örnek: $f(x) = x^2 + 5$ için $x^2 = -5$ olur; bir sayının karesi negatif olamayacağı için çözüm sanaldır. Bu derste görülen yöntemler (ikiye bölme, regula falsi vb.) yalnız reel kökleri bulur.
  - Sanal sayı, $\sqrt{-1}$ reel sayılarda tanımlı olmadığı için yapılan bir soyutlamadır; $a + bi$ biçiminde iki boyutlu bir gösterimdir.
- Kök bulma probleminin tanımı
  - Sürekli bir $f(x)$ verildiğinde $f(r) = 0$ yapan $r$ değerini bulmaya kök bulma problemi denir (ekrandan, 00:15:00).
  - Çarpanlarına ayrılamayan denklemlerde sayısal yöntem gerekir. Örnek: $e^{-x} - x = 0$ denkleminin analitik çözümü yoktur; kök, $y = x$ doğrusu ile $y = e^{-x}$ eğrisinin kesişim noktasıdır.
  - Yöntemler kapalı (aralıklı) ve açık yöntemler olarak ikiye ayrılır.
- İkiye bölme (bisection) yönteminin tekrarı
  - Her adımda orta nokta bulunur, işaret değişimine göre $a$ ya da $b$ güncellenir; aralık her adımda yarıya iner (ekrandan, 00:20:00).
  - Uygulaması kolaydır ama yakınsaması yavaştır.
- Regula falsi (yer değiştirme) yöntemi
  - Yeni nokta orta nokta değil, $(a, f(a))$ ile $(b, f(b))$ noktalarından geçen doğrunun $x$ eksenini kestiği noktadır. Kaynak, iki noktası bilinen doğru denklemidir: $\dfrac{y - y_2}{x - x_2} = \dfrac{y_2 - y_1}{x_2 - x_1}$.
  - Slayttaki kurallar (ekrandan, 00:25:00):
    - $f(a)f(b) < 0$ ise $c = \dfrac{b\,f(a) - a\,f(b)}{f(a) - f(b)}$
    - $f(a)f(c) < 0$ ise $b = c$; $f(a)f(c) > 0$ ise $a = c$
    - $f(a)f(b) = 0$ ise $a$ ya da $b$'den biri (ya da ikisi) köktür.
  - Örnek: $f(x) = x^3 - 2x^2 - 5$, $[2,3]$, hata $0{,}01$. $f(2) = -5$, $f(3) = 4$; $x_1 = 23/9 \approx 2{,}556$, $f(2{,}556) \approx -1{,}3676$; kök $[2{,}556,\ 3]$ aralığındadır (ekrandan, 00:35:00).
- Newton-Raphson yöntemi
  - $x_0$'daki teğetin $x$ eksenini kestiği nokta bir sonraki kök tahminidir. Teğet, eğimi bilinen doğru denklemiyle yazılır: $y - f(x_0) = f'(x_0)(x - x_0)$ (ekrandan, 00:45:00).
  - Yineleme: $x_{i+1} = x_i - \dfrac{f(x_i)}{f'(x_i)}$.
  - Durma koşulu: ardışık iki kökün farkı $|x_{i+1} - x_i| < \varepsilon$ (ekrandan, 00:50:00).
  - Sakıncaları: analitik türevi almak zor olabilir; yanlış başlangıç noktasında ıraksayabilir.
  - Taylor serisinden türetilebilir: $f(x_0 + h)$ açılımının ilk iki terimi alınıp sıfıra eşitlenir (ekrandan, 01:10:00).
- Kutu (container) problemi
  - Kenarı 6 olan karenin köşelerinden $x$ kesilip üstü açık kutu yapılır; hacim $V = (6 - 2x)^2 x$. Maksimum için $V'(x) = 0$ çözülür; bu türevin kökü Newton-Raphson ile bulunur (ekrandan, 00:55:00).
- Kiriş (sekant) yöntemi
  - Newton-Raphson'daki türev yerine, $x_k$'ya yakın ikinci bir nokta $x_{k-1}$ ile kirişin eğimi kullanılır (ekrandan, 01:15:00):
    - $f'(x_k) \approx \dfrac{f(x_{k-1}) - f(x_k)}{x_{k-1} - x_k}$
    - $x_{k+1} = x_k - \dfrac{(x_{k-1} - x_k)\,f(x_k)}{f(x_{k-1}) - f(x_k)}$
  - İki başlangıç değeri gerekir, türev gerekmez.
- Tekrarlama (sabit nokta iterasyonu) yöntemi
  - $f(x) = 0$ denklemi $x = g(x)$ biçimine getirilir; kök, $y = x$ ile $y = g(x)$'in kesiştiği noktadır. Yineleme: $x_{i+1} = g(x_i)$ (ekrandan, 01:25:00).
  - Aynı denklemden birden fazla $g(x)$ çıkabilir. Örnek: $x^2 - 9x - 10 = 0$ için $g(x) = \sqrt{9x + 10}$ ya da $g(x) = (x^2 - 10)/9$ (ekrandan, 01:35:00).
  - Yakınsama koşulu: $f(a)f(b) < 0$, $f$ ve $g$ türevlenebilir, $|g'(a)| < 1$ ve $|g'(b)| < 1$.
- Matrislere giriş
  - Doğrusal denklem: değişkenler arasında çarpım ve kuvvet yoktur (örneğin $x + y = 5$, $y - 3x = 8$). $x^2 + y = 8$ gibi denklemler doğrusal değildir.
  - Matris türleri: alt/üst üçgen, birim, köşegen, bant, transpoze, simetrik, kofaktör, adjoint, ters ve ortogonal matris.
  - Ters matris: $A^{-1} = \dfrac{\mathrm{Adj}(A)}{|A|}$ (ekrandan, 02:15:00). Kare olmayan matris için $A^T A$ ($n \times n$) üzerinden yaklaşık ters (pseudo-inverse) alınır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bütün yöntemlerde ilk adım işaret kontrolüdür
  - $f(a)f(b) < 0$ değilse "gömleğin ilk düğmesi yanlış iliklenmiş" olur; sonra yöntemin kendi şartlarına (örneğin sabit noktada türev şartı) bakılır.
- İki noktası bilinen doğru denklemi mantığı
  - Regula falsi, Newton-Raphson ve kiriş yöntemlerinin hepsi bir doğru çizip doğrunun $x$ eksenini kestiği noktayı bulmaya dayanır. Bu mantığın iyi anlaşılması gerektiğini birkaç kez söyledi.
- Yöntemler birbirinin açığını kapatır
  - İkiye bölme yavaştır, regula falsi hızlandırır; Newton-Raphson türev ister, kiriş yöntemi türevi kaldırır; sabit nokta iterasyonu ne türev ne başka parametre ister ama $g(x)$ ve başlangıç değeri doğru seçilmelidir.
- Iraksama kontrolü
  - Ardışık farklar bir dizide tutulur; farklar artıyorsa yöntem ıraksıyordur, azalıyorsa köke yaklaşılıyordur.
- Kodlarken türev
  - Kullanıcıdan alınan bir fonksiyonun analitik türevini C'de üretmek zordur. Polinomda türev kolaydır (üs bir azaltılır); başka fonksiyonlarda Newton-Raphson için türev de kullanıcıdan alınır. Kiriş yönteminde buna gerek yoktur.
- Kare olmayan matrisin tersi
  - Ters alma için iki şart vardır: matris kare olmalı ve determinantı sıfır olmamalıdır. İkinci şartın genelde unutulduğunu söyledi.

## Kısa Tekrar Notları

- $f(a)f(b) < 0$ ise $[a,b]$'de reel kök vardır; eksen kesilmiyorsa reel kök yoktur.
- Regula falsi: $c = \dfrac{b\,f(a) - a\,f(b)}{f(a) - f(b)}$; işarete göre $a$ ya da $b$ yerine $c$ konur.
- Newton-Raphson: $x_{i+1} = x_i - f(x_i)/f'(x_i)$; bir başlangıç değeri, fonksiyon, türev ve $\varepsilon$ gerekir.
- Kiriş: $x_{k+1} = x_k - \dfrac{(x_{k-1} - x_k) f(x_k)}{f(x_{k-1}) - f(x_k)}$; iki başlangıç değeri, fonksiyon ve $\varepsilon$ gerekir.
- Sabit nokta: $x = g(x)$, $x_{i+1} = g(x_i)$; $|g'(a)| < 1$ ve $|g'(b)| < 1$ olmalıdır.
- Durma koşulları: sabit iterasyon sayısı, $|x_{i+1} - x_i| < \varepsilon$, gerçek kök biliniyorsa (yalnız test için) gerçek köke uzaklık, ikiye bölmede $\dfrac{b - a}{2^n}$.
- Ekstremum problemi: fonksiyonun değil türevinin kökü aranır.
- Matris çarpımı: $A_{i \times j} B_{m \times n}$ için $j = m$ olmalı, sonuç $i \times n$ olur. Matrisin matrise bölümü tanımsızdır.
- Yerinde (ek bellek olmadan) transpoze yalnız kare matriste yapılabilir.

## Detaylı Açıklamalar

- **Neden reel kök?** Ders, önceki derste sorulan bir soruyla açıldı: $f(a)f(b) < 0$ şartı sağlanmazsa yöntemler işe yarar mı? $x^2 + 5$ parabolü $x$ eksenini hiç kesmez; sıfıra eşitlenince $x^2 = -5$ çıkar. Reel sayılarda karesi negatif olan sayı yoktur, dolayısıyla çözüm sanaldır ($a + bi$ biçiminde). Bu dersteki yöntemler yalnız reel çözümü arar; bu yüzden fonksiyon ekseni kesmiyorsa (hangi dereceden olursa olsun) reel çözüm yoktur.
- **Regula falsi'de $c$ nasıl bulunur?** $(a, f(a))$ ve $(b, f(b))$ noktalarından geçen doğru $y = mx + n$ biçimindedir. $c$ noktası bu doğrunun $y = 0$ olduğu noktadır, yani doğru denkleminde $y$ yerine $0$ konup $x$ çekilir. Her seferinde doğru denklemini baştan yazmaya gerek yoktur; kodda yalnız $c$ formülü hesaplanır. $f(c)$, $f(a)$ ile aynı işaretliyse iki negatif değer arasında kök olamayacağı için $a$, $c$'ye kaydırılır; kök $[c, b]$ aralığındadır.
- **Regula falsi örneği** (ekrandan, 00:35:00): $f(x) = x^3 - 2x^2 - 5$, $[2,3]$, hata $0{,}01$. $f(2) = 8 - 8 - 5 = -5$, $f(3) = 27 - 18 - 5 = 4$, çarpım negatif. $x_1 = \dfrac{2 f(3) - 3 f(2)}{f(3) - f(2)} = \dfrac{8 + 15}{4 + 5} = \dfrac{23}{9} \approx 2{,}556$. $f(2{,}556) \approx -1{,}3676$ negatif olduğu için kök $[2{,}556,\ 3]$ aralığındadır. İkiye bölme yapılsaydı ilk adımda $2{,}5$'e gelinirdi; regula falsi biraz daha ileri gitmiştir. Python ile devam ettirildiğinde kök $\approx 2{,}6906$ çıkar.
- **Fonksiyonu kodda değerlendirme:** Bir polinom katsayıları dizide tutularak saklanırsa, verilen $x$ için değeri hesaplayan ayrı bir "fonksiyon değerlendirme" (polinom değerlendirme) fonksiyonu yazılır. Fonksiyonu metin olarak almak (örneğin `x^3 - 2x^2`) ayrıştırma (tokenization) gerektirir; karakter karakter okuyup `^` görünce üs mü, polinom mu diye karar vermek birçok `if`/`case` ister. Küçük ölçekte (basit üsler) düşünüldüğünde bu yapılabilir.
- **Newton-Raphson'un geometrisi:** Elimizde tek nokta $(x_0, f(x_0))$ olduğu için iki noktası bilinen doğru denklemi yazılamaz. Analitik türev teğetin eğimini verir; eğimi bilinen doğru $y - f(x_0) = f'(x_0)(x - x_0)$ yazılır ve $y = 0$ konunca $x_1 = x_0 - f(x_0)/f'(x_0)$ bulunur. Yanlış bir başlangıç noktasında ardışık farklar azalmak yerine artar (ıraksama). Ekrandaki örnekte $x_1 = 0{,}42857\ldots$ iken $x_2 = 0{,}56972383\ldots$ bulunmuş, fark $10^{-6}$'dan büyük olduğu için devam edilmiştir (ekrandan, 00:50:00). <!-- BELİRSİZ: Bu örneğin fonksiyonu karelerde görünmüyor; ekranda yalnız f(x1) = -1,20699 ve f'(x1) = 8,55402 değerleri okunuyor. -->
- **Kutu problemi** (ekrandan, 00:55:00): $a = 6$, başlangıç $0$, hata $0{,}001$. $V = (6 - 2x)^2 x = 4x^3 - 24x^2 + 36x$; slaytta 4'e bölünerek $x^3 - 6x^2 + 9x$ alınmıştır (maksimumun yeri değişmez). $V' = 3x^2 - 12x + 9$, 3'e bölünce $x^2 - 4x + 3$; bunun türevi $2x - 4$. Newton-Raphson: $x_1 = 0 - 3/(-4) = 0{,}75$; $x_2 = 0{,}75 - 0{,}5625/(-2{,}5) = 0{,}975$; $x_3 \approx 0{,}9997$; $x_4 \approx 1{,}0000$. Kök $x = 1$, maksimum hacim $V(1) = 4^2 \cdot 1 = 16$ birim küp. Diğer kök $x = 3$ fiziksel olarak anlamsızdır: $6 - 2\cdot 3 = 0$, taban kalmaz.
- **Kiriş yöntemi:** Türev alınamıyorsa $x_k$'ya yakın ikinci bir nokta seçilir; iki noktanın görüntülerinden geçen doğrunun (kiriş) eğimi türevin yaklaşık değeridir. Kiriş uzatılıp $x$ eksenini kestiği nokta $x_{k+1}$ olur; sonra en eski nokta bırakılıp $x_k$ ile $x_{k+1}$ arasında yeni kiriş çizilir. Kodda kullanıcıdan fonksiyon, iki başlangıç değeri ve $\varepsilon$ alınır; Newton-Raphson'da ise fonksiyon, türevi, bir başlangıç değeri ve $\varepsilon$.
- **Sabit nokta iterasyonu:** $f(x) = 0$ içinden bir $x$ ayrılır, gerisi karşıya atılarak $x = g(x)$ elde edilir. $\sin x + x + 1 = 0$ için $g(x) = -\sin x - 1$ (ekrandan, 01:30:00); $\sin x = -x - 1$ yazılıp arksinüs alınarak başka bir $g(x)$ da çıkarılabilir. $x^2 - 9x - 10 = 0$ için $\sqrt{9x + 10}$ ve $(x^2 - 10)/9$ iki farklı $g$'dir; biri köke yaklaştırırken öteki uzaklaştırabilir. Grafikte $x_0$'dan $g$'ye dikey, oradan $y = x$'e yatay çizgiler çizilir; merdiven ya da örümcek ağı biçiminde içe dönüyorsa yakınsama, dışa açılıyorsa ıraksama vardır (ekrandan, 01:35:00).
- **Sabit nokta örneği** (ekrandan, 01:40:00): $\sin x + x - 1 = 0$, $[0,1]$. $f(0) = -1$, $f(1) \approx 0{,}84$, çarpım negatif. $g(x) = -\sin x + 1$, $g'(x) = -\cos x$. $|g'(0)| = 1$ şartı sağlamaz, bu yüzden $0$ başlangıç olarak seçilmez; $x_0 = 1$ alınır. Yinelemeler (radyan): $0{,}1585$, $0{,}8421$, $0{,}2539$, ... salınarak $\approx 0{,}511$ köküne yaklaşır.
- **$x^2 - 2x - 3 = 0$ örneği** (ekrandan, 01:45:00): $x_0 = 4$, hata $0{,}005$. Üç $g$ denendi:
  - $g(x) = \sqrt{2x + 3}$: $3{,}3166$, $3{,}1037$, $3{,}0344$, $3{,}0114$, $3{,}0038$, $3{,}0013$ ile $3$ köküne yakınsar.
  - $g(x) = 3/(x - 2)$: $1{,}5$, $-6$, $-0{,}375$, ... farklar önce artar sonra azalır ve $-1$ köküne yakınsar; $x = 2$'de tanımsızdır.
  - $g(x) = (x^2 - 3)/2$: $6{,}5$, $19{,}625$, $191{,}07$, ... ıraksar.
- **Matrisler:** Doğrusal denklem sistemlerinde kaç değişken olacağı önceden bilinmediği için veri yapısı olarak matris kullanılır. Transpozeyi yerinde almak ($a_{ij} \leftrightarrow a_{ji}$) yalnız kare matriste mümkündür; $5 \times 3$ bir matrisin transpozu $3 \times 5$ olduğu için yeni bellek gerekir. Kofaktör, elemanın satırı ve sütunu silinince kalan matrisin determinantının $(-1)^{i+j}$ ile çarpımıdır; adjoint kofaktör matrisinin transpozudur; ters matris adjointin determinanta bölümüdür. Ters matris robotikte (ters kinematik) ve bilgisayar grafiğinde (döndürme, taşıma) çok kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
