# Ders 4 Çalışma Özeti

## Genel Konular

- Öz yinelemeli (recursive) algoritmaların analizi (ekrandan, 00:10:00)
  - Önce girdi boyutu $n$ belirlenir, sonra algoritmanın temel operasyonu saptanır.
  - Temel işlemin sayısı aynı boyuttaki farklı girdilerde değişiyorsa en kötü, ortalama ve en iyi durum ayrı ayrı incelenir.
  - Temel işlemin kaç kez yürütüldüğünü veren bir başlangıç koşulu ve bir öz yineleme bağıntısı (recurrence relation) kurulur.
  - Bağıntı uygun bir yöntemle çözülür; elde edilen $T(n)$ asimptotik notasyonla ifade edilir.
- Koddan bağıntı çıkarma (ekrandan, 00:25:00)
  - Döngüsüz gövde ve bir çağrı $f(n-a)$: $T_1(n) = 1 + T_1(n-a)$, $T_1(c) = l$.
  - Tek döngülü gövde ve bir çağrı $f(n-a)$: $T_2(n) = n + T_2(n-a)$; iç içe iki döngü olsaydı ilk terim $n^2$ olurdu.
  - Tek döngü ve bir çağrı $f(n/a)$: $T_3(n) = n + T_3(n/a)$.
  - $n^2$ maliyetli gövde ve iki çağrı $f(n-a)$: $T_4(n) = n^2 + 2\,T_4(n-a)$.
  - Bir birimlik gövde ve üç çağrı $f(n/a)$: $T_5(n) = 1 + 3\,T_5(n/a)$.
  - $n^3$ maliyetli gövde ve $T(n-a)$, $T(n-b)$, $T(n-c)$ çağrıları: en zor tür. $a=1$, $b=2$ seçilirse Fibonacci'ye benzer.
  - Genel kural: tekrar eden kısma kadar olan temel kısmın maliyeti artı öz yinelemeli çağrıların maliyeti.
- Çözüm yöntemleri
  - İleriye doğru yerine koyma (forward substitution), geriye doğru yerine koyma (backward substitution), öz yineleme ağacı (recursion tree), Master teoremi, karakteristik denklem yöntemi.
  - İleri ve geri yerine koyma örüntü görmeye dayanır. Ağaç ve Master teoremi çoğunlukla bölmeli ($n/b$) bağıntılarda kullanılır. Karakteristik denklem en genel yöntemdir.
- İleriye doğru yerine koyma (ekrandan, 00:30:00)
  - $T(n) = T(n-1) + 1$, $T(1) = 2$: $T(2)=3$, $T(3)=4$, ... buradan $T(n) = n+1$ tahmin edilir ve bağıntıda yerine konarak doğrulanır.
  - 1'den $n$'e kadar toplamı hesaplayan öz yinelemeli fonksiyon `return n + f(n-1)` için temel kısım sabittir, karmaşıklık bağıntısı $T(n) = 1 + T(n-1)$ olur ve sonuç $\Theta(n)$'dir.
  - Amaç dizinin değerini (örneğin $n$. Fibonacci sayısını) bulmak değil, algoritmanın karmaşıklığını $n$'e bağlı bir fonksiyon olarak bulmaktır.
- Öz yineleme ve yığın (stack) belleği
  - Her fonksiyon çağrısı yığın belleğine üst üste eklenir; $f(n) \to f(n-2) \to f(n-4) \to \dots \to f(0)$.
  - İlk hesaplanan en alttaki çağrıdır ($f(0)$); sonuçlar geriye doğru toplanır. Diziyi tersten yazdırma bu mantıkla yapılır.
  - Temel duruma ulaşılmazsa ya da çağrı sayısı çok büyükse stack overflow hatası oluşur.
- Geriye doğru yerine koyma
  - $T(n) = T(n-1) + 1$, $T(0)=1$: $T(n) = T(n-k) + k$; $k=n$ alınca $T(n) = n+1 \in \Theta(n)$.
  - $T(n) = T(n/2) + 1$, $T(1)=1$: $T(n) = T(n/2^k) + k$; $n = 2^k$, $k = \log_2 n$ alınca $T(n) = 1 + \log_2 n \in \Theta(\log n)$. Bu, öz yinelemeli ikili aramanın analizidir.
- Öz yineleme ağacı (ekrandan, 00:45:00)
  - Her düzeyin maliyeti hesaplanıp düzeyler toplanır.
  - $T(n) = 4T(n/2) + n$: düzey maliyetleri $n, 2n, 4n, \dots$; toplam $n(2^{\log_2 n} - 1) = n^2 - n \in \Theta(n^2)$.
- Master teoremi (ekrandan, 00:50:00)
  - $T(n) = aT(n/b) + \Theta(n^d)$ biçimindeki bağıntılarda $a$ ile $b^d$ karşılaştırılır.
  - $a < b^d \Rightarrow \Theta(n^d)$; $a = b^d \Rightarrow \Theta(n^d \log n)$; $a > b^d \Rightarrow \Theta(n^{\log_b a})$.
  - Kısıtlar: çağrıların hepsi aynı $n/b$ ile yapılmalı (çıkarmalı bağıntı olmamalı) ve ek terim polinom olmalı ($2^n$ olamaz).
- Rekürans bağıntılarının sınıflandırılması
  - Derece: en uzaktaki terim ($a_{n-k}$'deki $k$). Homojenlik: yalnız $a$'lı terimler varsa homojen.
  - Doğrusallık: $a$'lı terimlerin kuvveti ya da birbiriyle çarpımı varsa doğrusal değil. Katsayı: sabit ya da $n$'e bağlı (değişken).
  - Derste ağırlıkla sabit katsayılı, doğrusal, homojen bağıntılar çözüldü.
- Karakteristik kök tekniği (ekrandan, 01:20:00)
  - $a_n = 3a_{n-1} + 4a_{n-2}$: $r^2 - 3r - 4 = 0$, $r = 4, -1$; $a_n = c_1 4^n + c_2 (-1)^n$; karmaşıklık olarak $\Theta(4^n)$.
  - Kökler farklıysa $c_1 r_1^n + c_2 r_2^n$; katlı kökte $c_1 r^n + c_2 n r^n$; üç katlı kökte $n^2 r^n$ terimi de eklenir.
  - Katsayılar başlangıç koşullarından bulunur.
- Homojen olmayan bağıntılar (ekrandan, 01:25:00)
  - Genel çözüm = homojen çözüm + özel çözüm: $a_n^{(g)} = a_n^{(h)} + a_n^{(\text{ö})}$.
  - Ek terim polinomsa aynı dereceden bir polinom, üstel fonksiyonsa üstel bir ifade tahmin edilir.
  - Fibonacci'nin karmaşıklık bağıntısı $T(n) = T(n-1) + T(n-2) + 1$ homojen değildir.
- Sayı dizisini ve sözel problemi rekürans bağıntısına çevirme
  - $1, 3, 7, 17, 41, 99, 239$: $a_n = 2a_{n-1} + a_{n-2}$.
  - $1, 3, 6, 13, 27, 56, 115$: $a_n = a_{n-1} + a_{n-2} + 2^{n-1}$ (ekrandan, 01:35:00).
  - $n$ bitlik dizilerden "00" içerenlerin sayısı: $T(n) = T(n-1) + T(n-2) + 2^{n-2}$, $T(0) = T(1) = 0$.
  - Aynı problem tüm durumlardan "00" içermeyenleri çıkararak kombinasyonla da çözüldü.
- Problemlerin karmaşıklık sınıfları
  - Çözülebilir (tractable): polinom zamanlı bir algoritması olan problem. Bulunamamışsa şimdilik çözülemez (intractable) sayılır.
  - Çözümü bulunmayan (unsolvable) problemler: Alan Turing'in sonlanma (halting) problemi (ekrandan, 02:20:00).
  - P, NP, NP-complete, NP-hard sınıfları.
- Graflara giriş
  - $G = (V, E)$: boş olmayan düğüm kümesi ve kenar kümesi; graf, bağıntının görsel hali (ekrandan, 02:25:00).
  - Yönlü/yönsüz, ağırlıklı/ağırlıksız graf; paralel kenar, döngü (loop), yalıtılmış düğüm.
  - Basit graf, çoklu graf, sözde graf (pseudograph), ağırlıklı graf, yönlü graf.
  - Programların benzerliğini Manhattan uzaklığıyla ağırlıklı bir grafla gösterme (ekrandan, 02:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Öz yinelemeli algoritmada temel operasyon analizi
  - Detaylı analiz yerine temel operasyona odaklanmak analizi kolaylaştırır.
  - Önce temel durumun (base case) karmaşıklığı, sonra öz yinelemeli kısmın bağıntısı yazılır.
- Asimptotik sonucun yazımı
  - Sonuç $T(n) \in \Theta(\dots)$ biçiminde yazılır; "$T(n) = O(\dots)$" biçiminde eşittir kullanılmaz.
  - Kesin sonuç vermesi için çoğunlukla Big Theta tercih edilir.
- Bilgisayar mühendisinin işi
  - Verilen bir kodun bağıntısını derste gösterilen kalıplara bakarak çıkarabilmek.
  - Bu dersin konusu basit algoritmaların bağıntısını kurmak ve verilen bağıntıyı çözmektir; daha karmaşığı ileriki algoritma derslerinde gelir.
- Yığın belleği yaklaşımı
  - Öz yinelemenin bellek kullanımı çok önemlidir; işletim sistemleri gibi derslerde yine karşılaşılacaktır.
- Master teoremi kullanımı
  - Soruda yöntem belirtilmişse (geriye doğru yerine koyma ya da ağaç) o yöntem uygulanmalıdır; Master teoremi yalnız izin verilirse kullanılır.
- Ders notundaki "00" bağıntısı
  - Hoca slayttaki $a_n = 2a_{n-1} + a_{n-2} + 1$ bağıntısından şüphelendi: $n$ büyüdükçe eklenmesi gereken terim $2^{n-2}$ kadar büyür, sabit 1 yetmez.
- Prefix ifadenin değerlendirilmesi
  - Prefix ifade sağdan sola doğru değerlendirilir; soldan başlayan yaklaşım bir noktada kendi kuralıyla çelişir.

## Kısa Tekrar Notları

- Öz yinelemeli analiz: temel kısım maliyeti + çağrıların maliyeti; mutlaka temel durum (base case) verilir.
- $f(n-a)$ biçimli çağrılar sıfıra doğru, $f(n/a)$ biçimli çağrılar 1'e doğru küçülür.
- $T(n) = T(n-1) + 1 \Rightarrow \Theta(n)$; $T(n) = T(n/2) + 1 \Rightarrow \Theta(\log n)$.
- $T(n) = 4T(n/2) + n \Rightarrow \Theta(n^2)$ (ağaç ya da Master teoremi).
- Master teoremi: $a$ ile $b^d$ karşılaştır; küçükse $n^d$, eşitse $n^d \log n$, büyükse $n^{\log_b a}$.
- $16T(n/4) + n^3 \Rightarrow \Theta(n^3)$; $2T(n/2) + n \Rightarrow \Theta(n \log n)$; $8T(n/2) + n \Rightarrow \Theta(n^3)$.
- Karakteristik denklem: $a_n$'i $r^2$, $a_{n-1}$'i $r$, $a_{n-2}$'yi 1 ile değiştir; kökleri bul; katsayıları başlangıç koşullarından çöz.
- Katlı kökte ikinci terim $n$ ile çarpılır.
- Homojen olmayan bağıntı: homojen çözüm + tahmin edilen özel çözüm; katsayılar en son başlangıç koşullarıyla bulunur.
- "00" içeren $n$ bitlik diziler: $0, 0, 1, 3, 8, 19, 43, \dots$
- Tractable: polinom zamanlı algoritması olan problem. NP: önerilen bir çözümün doğruluğu polinom zamanda kontrol edilebilen problem.
- Graf: $G=(V,E)$; basit graf yönsüz, paralel kenarsız ve döngüsüzdür.
- Manhattan (L1) uzaklığı: koordinat farklarının mutlak değerlerinin toplamı.

## Detaylı Açıklamalar

- Koddan bağıntı kurma
  - Bir öz yinelemeli fonksiyonda çağrıya kadar döngü içermeyen işlemler (karşılaştırma, atama, giriş-çıkış) sabit, yani $O(1)$ maliyetlidir. Gövdede 1'den $n$'e kadar bir döngü varsa bu kısım $n$, iç içe iki döngü varsa $n^2$ maliyet getirir.
  - Fonksiyon kendini $n-a$ ile çağırıyorsa bağıntıya $T(n-a)$, $n/a$ ile çağırıyorsa $T(n/a)$ eklenir. Aynı çağrı $k$ kez yapılıyorsa terim $k$ ile çarpılır; örneğin iki kez $f(n-a)$ çağıran ve gövdesi $n^2$ maliyetli bir fonksiyon için $T(n) = n^2 + 2T(n-a)$ yazılır.
  - Farklı argümanlı çağrılar ($T(n-a) + T(n-b) + T(n-c)$) bilinmeyen sayısını artırır; bu tür bağıntılar karakteristik denklem yöntemiyle çözülür. Fibonacci bu ailenin bilinen örneğidir.
- İleri ve geri yerine koyma
  - İleri yerine koymada başlangıç değerinden başlanıp $T(1), T(2), T(3), \dots$ hesaplanır, örüntü tahmin edilir, sonra tahmin bağıntıda ve başlangıç koşulunda denenerek doğrulanır. Hoca bunun tümevarıma benzediğini, örüntüyü görmenin zaman zaman zor olduğunu söyledi.
  - Geri yerine koymada $T(n)$ içindeki $T(n-1)$ açılır, sonra $T(n-2)$ açılır; $k$ adım sonra genel ifade yazılır ($T(n-k) + k$ gibi). Sonra $k$, temel duruma ulaşacak biçimde seçilir. Bölmeli bağıntıda $n/2^k = 1$ koşulundan $k = \log_2 n$ bulunur.
  - Binary search için $T(n) = T(n/2) + 1$, $T(1) = 1$ ise $T(n) = T(1) + \log_2 n = 1 + \log_2 n$ olur. Temel durumun değeri ($1$, $5$ ya da $1000$) asimptotik sonucu değiştirmez.
- Öz yineleme ağacı
  - Kök, temel kısmın maliyetini taşır. Her düğüm, çağrı sayısı kadar çocuğa ayrılır. Her düzeyin toplam maliyeti yazılır ve ağacın derinliği kadar düzey toplanır.
  - Slayttaki $T(n) = 4T(n/2) + n$ örneğinde 4 çocuk çizim kolaylığı için iki dal halinde gösterilmiştir. Düzey maliyetleri $n$, $4 \cdot (n/2) = 2n$, $16 \cdot (n/4) = 4n$ olur, yani $n \cdot 2^k$. Geometrik seri toplamı $n(n-1) = n^2 - n$ verir; sonuç $\Theta(n^2)$.
  - Dal sayısı 3, 4, 5 olduğunda çizim ve takip zorlaştığı için Master teoremi geliştirilmiştir.
- Master teoremi örnekleri (ekrandan, 00:50:00)
  - $T(n) = 16T(n/4) + 5n^3$: $a=16$, $b=4$, $d=3$; $16 < 4^3 = 64$, sonuç $\Theta(n^3)$. Sabit katsayı (5) önemsizdir, yalnız $n$'in kuvveti alınır; ek terim yalnız 5 olsaydı $d = 0$ olurdu.
  - $T(n) = 2T(n/2) + n$: $a=2$, $b=2$, $d=1$; $2 = 2^1$, sonuç $\Theta(n \log n)$.
  - $T(n) = 8T(n/2) + n$: $a=8$, $b=2$, $d=1$; $8 > 2^1$, sonuç $\Theta(n^{\log_2 8}) = \Theta(n^3)$.
- Rekürans bağıntılarının türleri
  - Derece, homojenlik, doğrusallık ve katsayı türü olmak üzere dört ölçüt vardır; dereceden sonraki üç ölçütün her biri iki seçenekli olduğu için sekiz farklı bağıntı ailesi oluşur.
  - $a_n$'li bir terimin $n$ ile çarpılması doğrusallığı bozmaz ama katsayıyı değişken yapar. $a$'lı terimlerin birbiriyle çarpılması ya da kuvvetinin alınması doğrusallığı bozar.
  - Homojen olmayan bağıntılarda $3^n$, $n^5$ gibi $a$'sız terimler bulunur ve bunlar için ayrı bir özel çözüm gerekir.
- Karakteristik kök tekniği
  - İkinci ve daha yüksek dereceli, sabit katsayılı homojen bağıntılarda kullanılır. Birinci dereceli bağıntılar geri yerine koymayla kolayca çözüldüğü için bu yönteme gerek yoktur.
  - $a_n = 3a_{n-1} + 10a_{n-2}$, $a_0 = 5$, $a_1 = 8$: $r^2 - 3r - 10 = (r-5)(r+2) = 0$, $a_n = c_1 5^n + c_2(-2)^n$. Başlangıç koşullarından $c_1 + c_2 = 5$, $5c_1 - 2c_2 = 8$; buradan $c_1 = 18/7$, $c_2 = 17/7$. Karmaşıklık olarak en büyük terim alınır: $\Theta(5^n)$.
  - Negatif kökler gerçek bir algoritmanın karmaşıklığında anlamlı olmaz; bunlar matematiksel karakteristik denklemlerdir.
- Homojen olmayan bağıntı örneği (ekrandan, 01:30:00)
  - $a_n = a_{n-1} + 2a_{n-2} + 3n + 4$, $a_0 = 5$, $a_1 = 7$.
  - Homojen kısım: $r^2 = r + 2$, $(r-2)(r+1) = 0$, $a_n^{(h)} = c_1 2^n + c_2 (-1)^n$.
  - Ek terim birinci dereceden polinom olduğu için $a_n^{(\text{ö})} = An + B$ tahmin edilir; bağıntıya konunca $A = -3/2$, $B = -23/4$ bulunur.
  - Genel çözüm $a_n = c_1 2^n + c_2(-1)^n - \tfrac{3}{2}n - \tfrac{23}{4}$; katsayılar en son başlangıç koşullarından bulunur.
- "00" içeren bit dizileri
  - Slayttaki çözüm: $a_0 = a_1 = 0$, $a_2 = 1$, $a_3 = 3$, $a_4 = 8$ sayılarından $a_n = 2a_{n-1} + a_{n-2} + 1$ tahmin edilmiştir. Bu bağıntı $a_5 = 20$ verir.
  - Hocanın çözümü son bitlere bakar: son bit 1 ise kalan $n-1$ bit için $T(n-1)$; son iki bit "10" ise $T(n-2)$; son iki bit "00" ise kalan $n-2$ bit ne olursa olsun koşul sağlanır, $2^{n-2}$ durum. Toplam $T(n) = T(n-1) + T(n-2) + 2^{n-2}$. Bu bağıntı $T(5) = 19$, $T(6) = 43$ verir.
  - Kombinasyonla çözüm: "00" içermeyen diziler, birlerin arasındaki boşluklara en çok birer sıfır yerleştirilerek sayılır. $n = 6$ için $1 + 6 + 10 + 4 = 21$ dizide "00" yoktur, $64 - 21 = 43$. Bu, bağıntının sonucuyla aynıdır.
- Problem sınıfları
  - Problem karmaşıklığı ile algoritma karmaşıklığı karıştırılmamalıdır; P, NP gibi sınıflar problem sınıflarıdır.
  - Sıralama polinom zamanda çözülür; ayrıca bir dizinin sıralı olup olmadığı tek döngüyle kontrol edilebilir. NP sınıfının ölçütü budur: önerilen çözümün polinom zamanda doğrulanabilmesi.
  - NP-complete problemlerden biri polinom zamanda çözülürse hepsi çözülür.
- Graflar
  - Graf, kartezyen çarpımın alt kümesi olan bağıntının görselleştirilmiş halidir. En kısa yol, protein etkileşimleri gibi pek çok problem grafa dönüştürülerek çözülür.
  - Paralel kenar örneği: iki şehir arasında hem ücretli otoyol hem de normal yol bulunması.
  - Graf bilgisayarda matrisle (komşuluk matrisi) ya da bağlı listelerle tutulabilir; matriste iki düğüm arasında doğrudan bağlantı olup olmadığı sabit zamanda okunur.
  - Benzerlik grafı: 5 programın satır, `return` ve fonksiyon çağrısı sayıları üç boyutlu noktalar olarak alınır, her çift arasında Manhattan uzaklığı hesaplanır ve yönsüz ağırlıklı bir graf kurulur. Eşik 25 seçilince 1–3 (24) ve 3–5 (20) çiftleri olağandışı benzer çıkar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
