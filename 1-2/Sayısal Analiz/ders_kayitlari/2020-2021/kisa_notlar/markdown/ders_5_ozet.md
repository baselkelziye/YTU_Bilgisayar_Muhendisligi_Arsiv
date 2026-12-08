# Ders 5 Çalışma Özeti: Fonksiyonların Veri Yapısıyla Modellenmesi, Tekrarlama (Sabit Nokta) Yöntemi ve Matrislere Giriş

## Genel Konular

- Matematiksel fonksiyonların programda veri yapısıyla modellenmesi
  - Kök bulma algoritmalarını kullanıcının girdiği bir fonksiyon üzerinde çalıştırmak için fonksiyonun bilgisayarda bir veri yapısında tutulması gerekir (veri soyutlama, data abstraction).
  - Polinom $a_n x^n + a_{n-1}x^{n-1} + \dots + a_1 x + a_0$ tek bir katsayı dizisiyle tutulur: dizinin indisi terimin derecesi, hücredeki değer katsayıdır. Dizi $n+1$ elemanlıdır; olmayan terimin katsayısı $0$ yazılır.
  - Örnek (ekrandan, 00:15:00): $x^3 + 2x + 5$ → indis 0, 1, 2, 3 için `[5, 2, 0, 1]`.
  - Logaritmik terim $\frac{x}{y}\log_{a^n} b^m$ için altı alan ($x, y, a, b, m, n$); sinüs terimi $A\sin(x)$ için katsayı ve iç değer; $K\arcsin(x)$; üstel terim $A\cdot 2^{x^y}$ için katsayı, taban ve üssün iki parçası tutulur (ekrandan, 00:20:00). Birden çok terim varsa her terim bir matris satırında tutulur.
  - Program, kullanıcıya fonksiyon türünü (polinom, sinüs, üstel, logaritma, arc) bir menüden sordurur; polinomda önce derece, sonra her derecenin katsayısı alınır. Terim ekleme menüsü $-1$ girilene kadar tekrar edebilir.
  - Diziler sabit bir üst boyutla (`#define MAX 50`) ayrılır, kullanılan kısım dereceye/terim sayısına göre belirlenir (ekrandan, 00:25:00).
- Önceki yöntemlerin özeti (Bölüm 2: doğrusal olmayan denklemler)
  - Kapalı yöntemler $[a,b]$ aralığında kökü sıkıştırır; açık yöntemler tek bir başlangıç noktasından başlar, çözüme yaklaşabilir ya da uzaklaşabilir.
  - Ortalama değer teoremi, ara değer teoremi ve $f(a)\cdot f(b) < 0$ ile sıfır geçişi kontrolü; süreksiz fonksiyonlarda bu yöntemler kullanılamaz.
  - Durma koşulları: iterasyon sayısı, hata, ardışık kökler arasındaki değişim.
  - İkiye bölme, Regula Falsi (doğrusal interpolasyon), Newton-Raphson (teğet) ve kiriş (secant) yöntemleri kısaca tekrarlandı.
- Tekrarlama metodu (Fixed Point Iteration)
  - $f(x)=0$ denklemi $x = g(x)$ biçimine getirilir; kök, $y=x$ doğrusu ile $y=g(x)$ eğrisinin kesişimidir.
  - İterasyon: $x_{i+1} = g(x_i)$.
  - Bir $f$ için birden çok $g$ yazılabilir; seçim yakınsama şartına göre yapılır: $|g'(x)| < 1$.
- Doğrusal denklem takımlarına giriş (Bölüm 3) ve matris kavramları
  - Alt/üst üçgen, birim, köşegen, band, transpoz, simetrik, kofaktör, adjoint, ters ve ortogonal matris.
  - Matris toplama, çıkarma, çarpma; elementer satır işlemleri; elementer işlemlerle ters matris bulma; kare olmayan matrisler için yaklaşık ters (pseudo inverse).

## Hocanın Özellikle Vurguladığı Kısımlar

- Fonksiyonu modellemek için uygun veri yapısını tasarlamak
  - Polinomda yalnız katsayıları tutmak yeterlidir, çünkü indis zaten dereceyi verir. Önce bir katsayı dizisi ve bir üs dizisi düşünülebilir, ama üs dizisi gereksizdir.
  - Kullanıcının serbest metin olarak girdiği bir ifadeyi (ör. `x^2 + sin(x^2) + log10*x`) çözümlemek bir dize işleme (string processing) problemidir; durum sayısı çok fazladır. Daha sınırlı, menülü bir fonksiyon kütüphanesi kurmak daha uygundur.
  - Newton-Raphson için türev gerekir; polinomun türevi de ayrı bir katsayı dizisi olarak saklanabilir.
- Modüler program
  - Her iş ayrı bir fonksiyon olmalı (low coupling, high cohesion). Bir fonksiyonda yapılan değişiklik yalnız o fonksiyonu etkilemeli. Örneğin "diziyi sırala ve yazdır" tek fonksiyon değil, iki ayrı fonksiyon olmalıdır.
- Tekrarlama metodunda $g(x)$ seçimi
  - Programlaması kolaydır; asıl önemli olan doğru $g(x)$'i bulmaktır.
  - $|g'(x_0)| > 1$ ise ıraksama beklenir; boşuna iterasyon yapmamak için bu bir ön kontrol olarak yapılır.
- Ters matris için iki şart
  - Matris kare olmalı ve determinantı sıfırdan farklı olmalıdır. Hoca bunun "hep atlandığını" söyledi.

## Kısa Tekrar Notları

- Polinom → katsayı dizisi, indis = derece; $x^3+2x+5$ → `[5, 2, 0, 1]`.
- Birden çok terimli fonksiyon → her terim bir matris satırı.
- Tekrarlama metodu: $f(x)=0 \Rightarrow x=g(x)$, $x_{i+1}=g(x_i)$.
- Yakınsama şartı: aralıkta $|g'(x)|<1$; değilse başka $g(x)$ seçilir ya da başka başlangıç noktası aranır.
- Durma: $|x_{i+1}-x_i| <$ tolerans (hocanın tercihi), iterasyon sayısı ya da gerçek köke uzaklık.
- $f(x)=x^2-2x-3$, $x_0=4$: $g(x)=\sqrt{2x+3}$ → $3$'e, $g(x)=3/(x-2)$ → $-1$'e yakınsar, $g(x)=(x^2-3)/2$ ıraksar ($|g'(4)|=8$).
- Simetrik matris: $A^T=A$, yani her $i,j$ için $a_{ij}=a_{ji}$.
- Kofaktör: $\alpha_{ij} = (-1)^{i+j}\cdot\det(M_{ij})$; adjoint = kofaktör matrisinin transpozu; $A^{-1} = \operatorname{adj}(A)/\det(A)$.
- Ortogonal matris: $A^T = A^{-1}$.
- Çarpım: $A_{m\times n}\cdot B_{n\times p} = C_{m\times p}$; $c_{ij}$, $A$'nın $i$. satırı ile $B$'nin $j$. sütununun nokta çarpımıdır.
- Elementer satır işlemleri: bir satırı sayıyla çarpmak, iki satırın yerini değiştirmek, bir satırın katını başka satıra eklemek. Çözüm değişmez.
- Ters matris: $[A \mid I] \rightarrow [I \mid A^{-1}]$.

## Detaylı Açıklamalar

### Fonksiyonların veri yapısıyla modellenmesi

Kök bulma yöntemleri (ikiye bölme, Regula Falsi, Newton-Raphson) bir fonksiyonu sürekli belirli noktalarda hesaplar. Bunun için program, kullanıcının girdiği fonksiyonu bir veri yapısında tutmalıdır. Hoca bunu yapısal programlamadaki "dizinin en küçük 20. elemanını bulma" örneğine bağladı: tek değişkenle çözülmeyen problemler dizi gibi bir veri yapısı ister.

Polinom için en sade model, `double` türünde bir katsayı dizisidir. $x^3+2x+5$ üçüncü dereceden olduğu için 4 elemanlı bir dizi gerekir: `[5, 2, 0, 1]` (indis 0 → sabit terim, indis 3 → $x^3$ katsayısı). Kök bulma algoritmasında örneğin $c$ noktasında değer hesaplamak $1\cdot c^3 + 0\cdot c^2 + 2\cdot c + 5$ demektir.

Diğer fonksiyon türleri için tahtada şu taslak gösterildi (ekrandan, 00:20:00):

| Terim türü | Yazılış | Tutulan alanlar |
|---|---|---|
| Polinom | $a_n x^n + \dots + a_0$ | katsayı dizisi (indis = derece) |
| Logaritma | $\frac{x}{y}\log_{a^n} b^m$ | $x, y, a, b, m, n$ |
| Sinüs | $A\sin(x) + B\sin(y)$ | her terim için $A$ ve iç değer (satır başına bir terim) |
| Arc | $K\arcsin(x)$ | katsayı ve iç değer |
| Üstel | $A\cdot 2^{x^y}$ | katsayı, taban, üssün tabanı, üssün üssü |

Hoca bunların kendi o an düşündüğü tasarımlar olduğunu, daha uygun veri yapılarının tasarlanabileceğini söyledi. Örnek bir birleşik fonksiyon: $f(x) = 2\log_3 x + x^3 + 2x^2 - 3$ (ekrandan, 00:25:00).

### Tekrarlama metodu

Slayttaki tanıma göre (ekrandan, 01:05:00) yöntem, doğrusal olmayan ve analitik çözümü olmayan tek bilinmeyenli denklemlerde kullanılır. $f(x)$, $x$ sol tarafta tek kalacak şekilde $x=g(x)$ olarak parçalanır. Çözülecek denklem sayısı birden ikiye çıkar ($y=x$ ve $y=g(x)$), ama denklemler basitleşir.

Grafik yorumu (ekrandan, 01:10:00): $x_0$'dan başlanır, $g(x_0)$ değeri $y=x$ doğrusu üzerinden $x_1$'e taşınır, sonra $x_2=g(x_1)$, ... Noktalar iki eğrinin kesişimine yaklaşır.

Yakınsama şartı: $g(x)$ aralıkta türevlenebilir olmalı ve $|g'(a)|<1$, $|g'(b)|<1$ olmalıdır. Sağlanmıyorsa başka bir $g(x)$ ya da başka bir başlangıç noktası seçilir.

Örnek 1 (ekrandan, 01:15:00): $\sin x + x - 1 = 0$, $[0,1]$. $f(0)=-1$, $f(1)\approx 0{,}84$, çarpım negatif olduğu için aralıkta kök vardır. Tek seçenek $g(x) = -\sin x + 1$'dir. $g'(x)=-\cos x$; $|g'(0)|=1$ şartı sağlamaz, $|g'(1)|\approx 0{,}54$ sağlar. Bu yüzden $x_0=1$ ile başlanır: $x_1 = -\sin 1 + 1 \approx 0{,}1585$.

Örnek 2 (derste sözlü, 01:15:20): $x^5 + x - 3 = 0$ için üç $g(x)$: $x = 3 - x^5$, $x=\sqrt[5]{3-x}$ ve $x = \dfrac{3}{x^4+1}$.

Örnek 3 (ekrandan, 01:20:00): $f(x)=x^2-2x-3$, $x_0=4$, hata $0{,}005$. Üç $g(x)$ denenir:

- $g(x)=\sqrt{2x+3}$: $4 \to 3{,}316 \to 3{,}104 \to 3{,}034 \to 3{,}011 \to 3{,}004 \to 3{,}001$; son fark $0{,}003$ hatanın altında, kök $\approx 3$.
- $g(x)=\dfrac{3}{x-2}$ ($x\neq 2$): önce uzaklaşır ($4\to 1{,}5\to -6$), sonra $-1$'e yakınsar.
- $g(x)=\dfrac{x^2-3}{2}$: $g'(x)=x$, $|g'(4)|=4>1$; $4\to 6{,}5\to 19{,}625\to 191{,}07\to\dots$ ıraksar.

> Ders sonrası not: Hoca üçüncü $g(x)$ için türevi $2x$, $g'(4)=8$ diye söyledi; $g(x)=(x^2-3)/2$'nin türevi $x$'tir, $|g'(4)|=4$. Sonuç aynıdır: $4>1$ olduğu için ıraksar. Ayrıca slayttaki ikinci tablonun dördüncü satırında $g(-0{,}375)$ değeri $-1{,}29032$ yazılmış; doğrusu $3/(-2{,}375)\approx-1{,}26316$'dır. Sonraki satırlar bu yanlış değerden devam etse de iterasyon yine $-1$'e yakınsar (python ile kontrol edildi).

### Matris kavramları

Matris, bilgisayarcı gözüyle iki boyutlu bir dizidir. Matematikte indisler 1'den, C'de 0'dan başlar.

- Alt üçgen: köşegenin üstü sıfır; üst üçgen: köşegenin altı sıfır (ekrandan, 01:30:00). Büyük denklem takımlarında bu yapı çözümü kolaylaştırır.
- Birim matris: köşegeni 1, gerisi 0. Köşegen matris: köşegende 1'den farklı değerler olabilir, gerisi 0. Band matris: köşegen çevresinde belli genişlikte sıfırdan farklı değerler; kısmi türevli denklemlerde karşımıza çıkar.
- Transpoz: satır ve sütunların yer değiştirmesi; kare olma şartı yoktur.
- Simetrik: $A^T=A$. Örnek (ekrandan, 01:35:00): $\begin{bmatrix}1&2&3\\2&5&6\\3&6&9\end{bmatrix}$. Kontrol algoritmasında $j$, $i$'den başlatılır; böylece her çift bir kez karşılaştırılır.
- Kofaktör (ekrandan, 01:40:00): $\alpha_{1,1} = (-1)^{1+1}\begin{vmatrix}a_{2,2}&a_{2,3}\\a_{3,2}&a_{3,3}\end{vmatrix}$, $\alpha_{2,1} = (-1)^{2+1}\begin{vmatrix}a_{1,2}&a_{1,3}\\a_{3,2}&a_{3,3}\end{vmatrix}$.
- Elementer satır işlemleri (ekrandan, 01:55:00): $S_1+S_2\to S_1$ ve $3S_1\to S_3$ işlemleriyle $\left[\begin{smallmatrix}1&3&-1&|&10\\3&-1&2&|&5\\1&5&2&|&-3\end{smallmatrix}\right] \to \left[\begin{smallmatrix}4&2&1&|&15\\3&-1&2&|&5\\12&6&3&|&45\end{smallmatrix}\right]$.
- Ters matris (ekrandan, 01:50:00): $A$ ve $I$ üzerinde aynı elementer işlemler yapılır; $A$ birim matrise dönüşünce $I$'nın yerinde $A^{-1}$ kalır. Bir satır tamamen sıfır olursa ters alınamaz.

> Ders sonrası not: Slayttaki $3S_1\to S_3$ işlemi satırın yerine kendi katını değil, başka bir satırın katını yazıyor; bu, denklem takımını değiştirir. Derste bir öğrencinin sorusu üzerine doğru işlemin $S_3 + 3S_1 \to S_3$ olacağı, sonucun da $[13\;\;11\;\;5 \mid 42]$ çıkacağı konuşuldu.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
