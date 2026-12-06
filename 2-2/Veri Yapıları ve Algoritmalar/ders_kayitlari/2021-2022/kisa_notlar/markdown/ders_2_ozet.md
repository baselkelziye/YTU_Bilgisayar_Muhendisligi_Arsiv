# Ders 2 Çalışma Özeti

## Genel Konular

- Özyineleme (recursion) nedir?
  - Bir problemi, türünü değiştirmeden daha küçük alt problemlere indirgeyip aynı algoritmayı küçülen problem üzerinde tekrar tekrar işletme esasına dayanan bir algoritmik çözüm yaklaşımıdır.
  - Böl ve yönet algoritmalarının büyük çoğunluğu özyineleme kullanır, çünkü problemi parçalara böler ve sonra parçaların sonuçlarını birleştirir.
  - Kısa ve zarif (elegant) kod yazmayı sağlar; ancak her zaman en iyi çözüm değildir. Karmaşıklığı çok artabilir; bu durumda dinamik programlama gibi alternatif tasarım teknikleri gerekebilir.
  - Bazı önemli problemlerin (örneğin Hanoi kuleleri) bilinen doğal çözümü özyinelemelidir.
- Özyinelemenin üç şartı (ekrandan, 00:10:00)
  - 1. Tüm geçerli girdileri karşılayacak bir durum mutlaka olmalıdır.
  - 2. Hiç özyineleme olmayan temel bir durum (base case) mutlaka olmalıdır.
  - 3. Yapılan özyineleme çağrısı daha basit bir örneğe olmalı ve temel duruma doğru ilerleme göstermelidir.
  - Bu şartlardan biri bile yoksa ortada doğru bir özyinelemeli algoritma yoktur.
- Hatalı örnek: `main` içinde `main` çağırmak
  - Temel durum yoktur ve her çağrı aynı probleme yapılır; temel duruma doğru ilerleme olmaz.
  - Fonksiyon çağrı yığıtı (call stack) dolar; program segmentation fault (yığıt taşması) ile sonlanır. <!-- BELİRSİZ: üç satırlık kodun slaytı karede yok; içerik altyazıdan -->
- Üs alma örneği: `power(x, exp)` (ekrandan, 00:15:00 ve 00:20:00)
  - Tanım: $x^0 = 1$ (temel durum), $x^n = x \cdot x^{n-1}$.
  - `power(5,3)` çağrısı `power(5,2)`, `power(5,1)`, `power(5,0)` çağrılarını üretir; toplam 4 çağrı yapılır.
  - Dönüşte değerler sırayla 1, 5, 25 ve $5 \cdot 25 = 125$ olur; ekrana 125 yazılır.
- `mystery` fonksiyonu örneği
  - Temel durum: $n < 10$ ise $n$ döndürülür. Değilse $a = n / 10$ (tamsayı bölme), $b = n \bmod 10$ alınıp fonksiyon $a + b$ ile çağrılır.
  - `mystery(648)`: $64 + 8 = 72$, sonra $7 + 2 = 9$; sonuç 9'dur.
  - Sayı 10'a bölünüp en fazla 9 eklendiği için her adımda küçülme garanti edilir. <!-- BELİRSİZ: fonksiyonun slaytı karede yok; kod yapısı altyazıdan -->
- Hanoi kuleleri (ekrandan, 00:25:00 ve 00:30:00)
  - Kurallar: her adımda yalnız tek disk taşınır; büyük disk küçük diskin üstüne konamaz. Amaç A çubuğundaki diskleri C çubuğuna taşımaktır; B yardımcı (geçici) çubuktur.
  - Temel durum: tek disk varsa doğrudan hedefe taşınır.
  - Özyinelemeli fikir: (1) üstteki $n-1$ diski A'dan B'ye taşı, (2) en büyük diski A'dan C'ye taşı, (3) $n-1$ diski B'den C'ye taşı. Üçüncü adım, ilk iki adımın bir eksik diskle tekrarıdır.
  - Algoritmanın kodlanması öğrencilere bırakıldı.
- Sayıyı ikili düzende yazdırma (`printInBinary`)
  - $n / 2$ sayının son biti dışındaki kısmını, $n \bmod 2$ ise son biti verir.
  - Temel durum: $n < 2$ ise sayı (0 ya da 1) doğrudan yazdırılır.
  - Diğer durumda önce $n / 2$ ile, sonra $n \bmod 2$ ile kendini çağırır; böylece bitler baştan sona doğru yazdırılır. <!-- BELİRSİZ: slayttaki örnek sayı ve kod karede yok -->
- Özyinelemeli algoritmaların analizi (ekrandan, 00:40:00)
  - Özyinelemeli fonksiyonların zaman karmaşıklığı $T(n)$ kendi cinsinden ifade edilir; buna yineleme denklemi (recurrence equation) denir.
  - Büyüme oranını bulmak için yineleme bağıntısı çözülmelidir.
  - Örnek `f(n)`: $n > 0$ ise $n$'i yazdırıp `f(n-1)` çağırır. $T(0) = a$, $T(n) = b + T(n-1)$.
  - Örnek `g(n)`: `if (n == 1) return 2; else return 3 * g(n/2) + g(n/2) + 5;` → $T(1) = c$, $T(n) = b + 2T(n/2)$ (ekrandan, 00:40:00).
- Örnek yinelemeler ve karmaşıklıkları (ekrandan, 00:45:00)
  - $T(n) = T(n-1) + n$ → $\Theta(n^2)$: girdide döngü ile her adımda bir elemanı işleyen algoritma.
  - $T(n) = T(n/2) + c$ → $\Theta(\lg n)$: her adımda girdiyi yarıya indiren algoritma (ikili arama).
  - $T(n) = T(n/2) + n$ → $\Theta(n)$: girdiyi yarıya indiren ama her adımda tüm elemanları kontrol eden algoritma.
  - $T(n) = 2T(n/2) + 1$ → $\Theta(n)$: girdiyi iki yarıya bölüp sabit miktarda ilave iş yapan algoritma.
- Özyinelemeli ikili arama
  - Temel durum `low > high` ise `false` döner (sabit maliyet).
  - Orta indis $\lfloor (low + high)/2 \rfloor$ bulunur, aranan değerle karşılaştırılır (sabit maliyet).
  - Aranan değer ortadakinden küçükse sol yarıda, büyükse sağ yarıda arama sürer; iki çağrıdan yalnız biri çalışır.
  - Sonuç: $T(n) = c + T(n/2)$. <!-- BELİRSİZ: sözde kod slaytı karede yok -->
- Yineleme bağıntısını çözme yöntemleri (ekrandan, 00:50:00)
  - Iteration method (yerine koyarak açma): özyinelemeyi toplama dönüştürüp bilinen serilerle sınırları belirlemek; temel duruma kadar açmak; sadeleştirip $n$ cinsinden yazmak. Genel bir yöntemdir ama uzun sürebilir.
  - Substitution method: bir karmaşıklık tahmin edilir ve ispatlanır; ispat olmazsa başka tahmin denenir.
  - Recursion tree method: çağrılar ağaç olarak çizilir, ağacın özelliklerinden toplam maliyet hesaplanır.
  - Master method: en yaygın yöntemdir; katsayılara göre üç durumu olan hazır sonuçlar verir. Bu derste ayrıntısına girilmedi.
- İterasyon yöntemiyle ikili arama (ekrandan, 00:55:00)
  - $T(n) = c + T(n/2) = c + c + T(n/4) = c + c + c + T(n/8)$.
  - $n = 2^k$ alınırsa $T(n) = c + c + \dots + c + T(1) = ck + T(1)$, $k = \lg n$.
  - $T(n) = c\lg n + T(1) = \Theta(\lg n)$.
- İterasyon yöntemiyle özyinelemeli Fibonacci (ekrandan, 01:00:00 ve 01:05:00)
  - Kod: `if (n <= 1) return n; return fib(n - 1) + fib(n - 2);`
  - $T(0) = c_1$, $T(1) = c_2$, $n > 1$ için $T(n) = T(n-1) + T(n-2) + c$.
  - $T(n-1) \approx T(n-2)$ yaklaşımıyla (üst sınır için): $T(n) = 2T(n-1) + c = 4T(n-2) + 3c = 8T(n-3) + 7c = 2^k T(n-k) + (2^k - 1)c$.
  - $n - k = 0$, yani $k = n$: $T(n) = 2^n T(0) + (2^n - 1)c = 2^n(1 + c) - c$, dolayısıyla $T(n) \sim 2^n$ ve büyüme oranı $O(2^n)$.
- Fibonacci çağrı ağacı (ekrandan, 01:15:00)
  - `fib(6)` ağacında aynı alt problemler tekrar tekrar hesaplanır; sonuçlar hiçbir yerde saklanmaz.
  - Slayttaki ağaçta `fib(2)` 5 kez, `fib(1)` 3 kez, `fib(3)` 3 kez, `fib(4)` 2 kez, `fib(5)` 1 kez çağrılır; `fib(6)` ile birlikte 15 çağrı yapılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Özyinelemenin üç şartı "olmazsa olmaz"dır; biri eksikse kurgu yanlıştır ve düzeltilmelidir.
  - Özellikle temel durum tanımlanmazsa fonksiyon kendini sonsuza dek çağırır ve program çöker.
- Her özyinelemeli çağrıda girdi boyutu bir şekilde (eksilterek, bölerek ya da başka yolla) küçülmeli ve sonunda temel duruma ulaşmalıdır.
- Özyineleme masum görünür ama karmaşıklık açısından çok tehlikeli olabilir.
  - İki satırlık özyinelemeli Fibonacci kodu $O(2^n)$ karmaşıklığındadır; büyük $n$ için polinom zamanlı değildir, pratikte sonuç üretmez.
  - Sebep, aynı alt problemlerin defalarca yeniden hesaplanmasıdır.
- Özyinelemeli ikili arama yine $O(\lg n)$ karmaşıklığında kalır; özyineleme her zaman pahalı değildir.
- Büyük-O'da sabit katsayılar ve düşük mertebeli terimler atılır: $c\lg n + T(1)$ ifadesinden yalnız $\lg n$ kalır.
- Fibonacci analizindeki $T(n-1) \approx T(n-2)$ kabulü bir üst sınır kabulüdür; $T(n-2)$ hiçbir zaman $T(n-1)$'den uzun sürmez.

## Kısa Tekrar Notları

- Özyineleme: problemi aynı türden daha küçük alt problemlere indirip aynı algoritmayı tekrar uygulamak.
- Üç şart: tüm girdileri karşılayan durum, özyinelemesiz temel durum, temel duruma doğru küçülen çağrı.
- Temel durumu olmayan kendini çağırma (örneğin `main` içinde `main`) yığıt taşmasıyla çöker.
- `power(5,3)`: 4 çağrı; dönüş değerleri 1, 5, 25, 125.
- `mystery(648)` → 72 → 9.
- Hanoi: $n-1$ diski yardımcıya, en büyüğü hedefe, $n-1$ diski hedefe.
- İkili yazdırma: `n/2` ile özyineleme, `n%2` ile son bit; temel durum $n < 2$.
- $T(n)$ kendi cinsinden yazılır: yineleme denklemi.
- $T(n-1)+n \to \Theta(n^2)$; $T(n/2)+c \to \Theta(\lg n)$; $T(n/2)+n \to \Theta(n)$; $2T(n/2)+1 \to \Theta(n)$.
- Dört çözüm yöntemi: iteration, substitution, recursion tree, master.
- İkili arama: $T(n) = c + T(n/2) = c\lg n + T(1) = \Theta(\lg n)$.
- Fibonacci: $T(n) = T(n-1) + T(n-2) + c \approx 2^k T(n-k) + (2^k-1)c \Rightarrow O(2^n)$.

## Detaylı Açıklamalar

- Özyinelemeli bir fonksiyon yazarken önce temel durum düşünülür: problemin hiç özyineleme gerektirmeden doğrudan cevaplanabildiği en küçük hali nedir? Üs almada bu $x^0 = 1$, `mystery`'de $n < 10$, ikili yazdırmada $n < 2$, Hanoi'de tek disk, ikili aramada `low > high`, Fibonacci'de $n \le 1$ durumudur. Sonra genel durum, problemi bir küçüğü cinsinden ifade eder ve her çağrının temel duruma yaklaştığı kontrol edilir. `power(5,3)` izlendiğinde çağrılar yığıtta üst üste birikir: önce `power(5,0)` 1 döndürür, sonra `power(5,1)` $5 \cdot 1 = 5$, `power(5,2)` $5 \cdot 5 = 25$, `power(5,3)` $5 \cdot 25 = 125$ döndürür.
- Karmaşıklık analizinde döngüsüz bir algoritmanın her işlemine bir maliyet verilip toplandığı gibi, özyinelemeli bir algoritmada da temel durumun maliyeti ve genel durumun "sabit iş + özyinelemeli çağrıların maliyeti" toplamı yazılır. Örneğin `f(n)` fonksiyonunda temel durumda yalnız karşılaştırma yapıldığından $T(0) = a$; genel durumda karşılaştırma ve yazdırma maliyeti $b$ ile $n-1$ boyutlu çağrı birleşir: $T(n) = b + T(n-1)$. Bu açıldığında $b + b + \dots + b + T(0)$ elde edilir. `g(n)` fonksiyonu kendini $n/2$ ile iki kez çağırdığı için $T(n) = b + 2T(n/2)$ olur; ikili aramada ise iki koldan yalnız biri çalıştığı için katsayı 1'dir: $T(n) = c + T(n/2)$.
- İterasyon yönteminde denklem temel duruma ulaşana kadar açılır, kalıp $k$ cinsinden genelleştirilir, sonra $k$ temel durumu sağlayacak biçimde $n$ cinsinden seçilir. İkili aramada her açılım bir $c$ ekler ve boyutu yarıya indirir; $n = 2^k$ ise $k = \lg n$ adımda $T(1)$'e varılır ve sonuç $c\lg n + T(1) = \Theta(\lg n)$ olur. Fibonacci'de ise her açılım çağrı sayısını iki katına çıkarır: $2^k T(n-k) + (2^k - 1)c$; $k = n$ alınınca $T(n) = 2^n(1+c) - c \sim 2^n$ bulunur.
- Fibonacci'nin üstel olmasının sezgisi çağrı ağacında görülür. `fib(6)`, `fib(5)` ve `fib(4)`'ü çağırır; `fib(5)` de yeniden `fib(4)` ve `fib(3)`'ü çağırır. Hesaplanan değerler saklanmadığı için ağacın sol tarafındaki `fib(4)` alt ağacı sağ tarafta birebir yeniden hesaplanır. Slayttaki ağaçta `fib(3)` üç kez, `fib(2)` beş kez çalışır ve küçük bir girdi için bile 15 çağrı gerekir. Bu tekrar, ileride dinamik programlama gibi tekniklerle (değerleri saklayarak) giderilecek tür bir israftır.
- **Ders sonrası not:** Hoca Fibonacci sonucundaki gerçek tabanın altın oran olduğunu söyleyip bunu "1,65 civarı" diye andı; altın oran yaklaşık $1{,}618$'dir. Ayrıca çağrı ağacının yüksekliği için "logaritmik" dedi; özyinelemeli Fibonacci ağacının yüksekliği $n$ ile doğrusal artar, düğüm sayısının üstel olmasının sebebi budur.
- **Ders sonrası not:** Slayttaki çağrı ağacı `fib(2)` ve `fib(1)`'i yaprak kabul eder (`fib(1) = 0`, `fib(2) = 1`). Slayttaki `if (n <= 1) return n;` koduyla `fib(6)` 25 çağrı yapar (ajan tarafından Python ile sayıldı); 15 sayısı ağaçtaki gösterime aittir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
