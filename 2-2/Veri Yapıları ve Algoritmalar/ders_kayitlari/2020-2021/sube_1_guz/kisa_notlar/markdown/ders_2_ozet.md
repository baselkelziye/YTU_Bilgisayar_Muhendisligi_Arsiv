# Ders 2 Çalışma Özeti: Kabarcık ve Eklemeli Sıralama, Algoritma Analizi, Büyüme Oranları, Büyük-O Gösterimi, Özyinelemeli Algoritmalar ve Arama

## Genel Konular

- Kabarcık sıralama (Bubble Sort)
  - Dizi elemanları baştan sona ikişer ikişer karşılaştırılır; büyük olan sona taşınır. En büyük eleman bir kabarcık gibi dizinin sonuna doğru yükselir (ekrandan, 00:10:00).
  - Dış döngü $i = 0 \ldots n-2$, iç döngü $j = 0 \ldots n-2-i$ arasında döner. `if A[j+1] < A[j]` ise iki eleman yer değiştirir (swap).
  - İç döngünün üst sınırındaki $-i$, her turda sona yerleşmiş elemanlara yeniden bakılmasını engeller ve $j+1$ indisinin dizinin dışına taşmasını önler.
  - Örnek dizi: `8 5 2 6 9 3 1 4 0 7`. İlk turun sonunda `5 2 6 8 3 1 4 0 7 9` elde edilir; 9 kesin yerine oturur (ekrandan, 00:15:00).
  - Karmaşıklık: $O(n^2)$.
- Eklemeli sıralama (Insertion Sort)
  - İskambil kâğıtlarını elde sıralamaya benzer: her yeni eleman (anahtar, key) solundaki sıralı alt diziye, ait olduğu yere kadar kaydırılarak yerleştirilir (ekrandan, 00:20:00).
  - Sıralı kısmın anahtardan küçük elemanlarına hiç bakılmaz; kazanç buradan gelir.
  - En kötü durum ters sıralı dizidir; bu durumda karşılaştırma sayısı seçmeli sıralamayla aynıdır.
  - İçinde küçük sıralı parçalar bulunan verilerde çok iyi çalışır.
- Algoritma analizi ve amacı
  - Farklı algoritmaların başarımını (performansını) analiz etmeyi sağlayan araçları sunan çalışma alanıdır.
  - Amaç: başarımı ölçmek (zaman ve bellek), algoritmaları karşılaştırmak, verilen kısıtlar altında daha iyisinin olup olmadığını görmek.
- Empirik ve teorik analiz
  - Empirik analizde algoritma bir dilde kodlanır, çalıştırılır ve süreler karşılaştırılır. Sonuç kodlama biçimine, programlama diline, bilgisayara ve o anki işlemci yüküne bağlıdır; aslında algoritma değil program karşılaştırılır.
  - Teorik analizde önemli işlemler sayılır ve algoritmanın verimliliği bir büyüme fonksiyonu ile ifade edilir.
- İşletim süresi ve maliyet hesabı
  - Her işlemin (atama, aritmetik işlem, karşılaştırma, fonksiyon çağrısı) sabit bir maliyeti vardır: $c_1, c_2, \ldots$ Bu maliyet belirli bir mimaride sabit sayıda saat çevriminde (clock cycle) tamamlanır.
  - Basit döngüde toplam maliyet $c_1 + c_2 + (n+1)c_3 + n c_4 + n c_5$ olur; süre $n$ ile doğru orantılıdır (ekrandan, 00:45:00).
  - İç içe iki döngüde $n^2$ ile çarpılan terimler ortaya çıkar; süre $n^2$ ile orantılıdır.
- Genel öngörü kuralları (ekrandan, 00:50:00)
  - Döngü: iterasyon sayısı çarpı döngü içindeki komutların toplam süresi.
  - İç içe döngü: en içteki bloğun süresi çarpı bütün döngülerin iterasyon sayılarının çarpımı.
  - Art arda komutlar: sürelerin toplamı.
  - If/else: karşılaştırma süresi ile iki koldan daha uzun sürenin toplamını geçmez.
- Büyüme oranları
  - Zaman gereksinimi problem boyutunun ($n$) fonksiyonu olarak ölçülür. Örnek: A algoritması $n^2/5$, B algoritması $5n$ birim zaman ister; A, $n^2$ ile, B ise $n$ ile orantılıdır (ekrandan, 01:05:00).
  - Küçük $n$ değerlerindeki farklar ihmal edilir; karşılaştırma büyük $n$ için yapılır.
  - Yaygın büyüme oranları (ekrandan, 01:10:00): sabit $C$, logaritmik $\log N$, logaritmik kare $\log^2 N$, doğrusal $N$, doğrusal logaritmik $N \log N$, ikinci derece $N^2$, kübik $N^3$, üstel $2^N$, faktöriyel $N!$.
- Döngülerin büyüme oranları (ekrandan, 01:15:00 ve 01:20:00)
  - `i++` ile 1000'e kadar: $f(n) = n$, doğrusal. `i += 2`: $f(n) = n/2$, yine doğrusal. `i *= 2`: $f(n) = \log n$, logaritmik.
  - İç içe iki tam döngü: $n^2$ (kuadratik). İç döngü `j < i` ise $n(n+1)/2$ (bağımlı kuadratik). İç döngü `j *= 2` ise $n \log n$ (doğrusal logaritmik).
- Büyük-O, Büyük-Omega, Büyük-Teta
  - $k \cdot g(n) \ge f(n)$ koşulu her $n \ge n_0$ için sağlanacak biçimde $k$ ve $n_0$ bulunabiliyorsa algoritma $O(g(n))$ seviyesindedir; bu bir üst sınırdır.
  - Alt sınır için $\Omega(g(n))$, iki taraftan sınır ($k_2 g(n) \ge f(n) \ge k_1 g(n)$) için $\Theta(g(n))$ kullanılır (ekrandan, 01:35:00).
  - Eşitsizlikte $\ge$ yerine $>$ konursa küçük $o$ ve küçük $\omega$ gösterimleri elde edilir (ekrandan, 01:40:00).
- Büyük-O özellikleri (ekrandan, 01:45:00)
  - Düşük seviyeli terimler atılır: $O(n^3 + 4n^2 + 3n) = O(n^3)$.
  - Sabit çarpan atılır: $O(5n^3) = O(n^3)$.
  - Büyüme fonksiyonları birleştirilebilir: $O(f(n)) + O(g(n)) = O(f(n) + g(n))$; çarpma için de aynı kural geçerlidir.
  - İki farklı boyuta bağlı iç içe döngüler $O(nk)$, ayrı döngüler $O(n+k)$ olarak yazılır.
- Özyinelemeli algoritmalarda Büyük-O
  - $T(n)$ kendi cinsinden yazılır; buna yineleme denklemi (recurrence equation) denir ve büyüme oranı için bu denklem çözülür (ekrandan, 02:10:00).
  - Fibonacci örneğinde $T(n) = T(n-1) + T(n-2) + c$ bulunur ve $T(n) = O(2^n)$ sonucuna varılır (ekrandan, 02:20:00).
- Sıralı arama ve ikili arama
  - Sıralı arama: bulunamazsa $O(n)$; bulunursa en iyi durum $O(1)$, en kötü durum $O(n)$, ortalama $O(n)$ (ekrandan, 02:30:00).
  - İkili arama yalnız sıralı dizide kullanılır; her adımda arama alanı yarıya iner. Yineleme sayısı en çok $\lfloor \log_2 n \rfloor + 1$, karmaşıklık $O(\log_2 n)$ (ekrandan, 02:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Döngülerde uç nokta kontrolü
  - Kabarcık sıralamadaki `j+1` indisi gibi yerlerde sınır doğru kurulmazsa dizinin dışına erişilir. Algoritmanın uç noktalarda doğru yerde durduğu analiz edilerek test edilmelidir.
- Empirik ölçüm algoritmayı değil programı karşılaştırır
  - Bilgisayar, programlama dili, programcının stili ve o anki işlemci yükü sonucu etkiler. Bu yüzden ders teorik analiz üzerinden ilerler.
- Büyük $n$ değerleri önemlidir
  - Küçük girdilerde bir algoritma daha iyi görünebilir; ama belli bir $n$ değerinden sonra büyüme oranı küçük olan algoritma açık ara öne geçer.
- Ders kapsamında hep Büyük-O kullanılır
  - Büyük-O "bundan daha kötü olamaz" garantisi verir. Omega ve Teta'nın ayrıntısı ve ispatları Algoritma Analizi dersine bırakılır.
- Özyinelemeli yapılar üstel maliyete gidebilir
  - Fibonacci'nin doğrudan özyinelemeli kodu aynı alt problemleri tekrar tekrar hesaplar; büyük Fibonacci sayıları için döngülü (dinamik programlama yaklaşımı) çözüm gerekir.
- Logaritmik karmaşıklığa inmek büyük kazançtır
  - 1024 elemanlı dizide ikili arama en çok 10, bir milyon elemanda yaklaşık 20, bir milyar elemanda yaklaşık 30 karşılaştırma ile sonuç verir.

## Kısa Tekrar Notları

- Kabarcık sıralama: komşu elemanları karşılaştırıp takas eder; her turda en büyük eleman sona gider; $O(n^2)$.
- Eklemeli sıralama: anahtarı solundaki sıralı alt diziye kaydırarak yerleştirir; ters sıralı dizi en kötü durumdur; $O(n^2)$.
- Teorik analiz: işlemlerin maliyetleri ($c_i$) ile tekrar sayıları çarpılıp toplanır.
- Tek döngü $\to n$, iç içe iki döngü $\to n^2$, üç döngü $\to n^3$, katlanarak artan sayaç $\to \log n$.
- Büyüme sıralaması: $1 < \log n < n < n \log n < n^2 < n^3 < 2^n < n!$.
- $O$: üst sınır, $\Omega$: alt sınır, $\Theta$: iki taraftan sınır.
- Büyük-O'da düşük dereceli terimler ve sabit çarpanlar atılır.
- $f(n) = n^2 - 3n + 10$ için $k = 3$, $n_0 = 2$ ile $3n^2 > f(n)$ olur; $f(n) = O(n^2)$.
- Özyinelemeli Fibonacci: $T(n) = T(n-1) + T(n-2) + c \Rightarrow O(2^n)$.
- Sıralı arama $O(n)$; ikili arama (sıralı dizi şartıyla) $O(\log n)$.

## Detaylı Açıklamalar

Ders, önceki haftadan kalan iki temel sıralama algoritmasıyla başladı. Kabarcık sıralama, seçmeli sıralamanın bir iyileştirme denemesidir: her turda yalnız minimumu bulup sona bırakmak yerine, karşılaştırılan iki komşu eleman yanlış sıradaysa hemen yer değiştirilir. Böylece büyük eleman "pıt pıt" sağa doğru ilerler. `8 5 2 6 9 3 1 4 0 7` dizisinde ilk turda 8 önce sağa taşınır, 9'a gelince durur; bundan sonra 9 taşınmaya başlar ve dizinin sonuna yerleşir (ekrandan, 00:15:00). İkinci turda 8 sondan ikinci konuma gider; turlar böyle sürer. Dikkat edilirse küçük elemanlar (2, 3, 1, 4, 0) her turda bir adım sola kayar.

- Ders sonrası not: Hoca 10 elemanlı dizi için "8 ana iterasyon" dedi. Dış döngü $i = 0 \ldots n-2$ olduğundan 9 tur vardır; python ile yapılan izlemede dizi 8. turun sonunda sıralanır, 9. turda hiç takas olmaz.

Eklemeli sıralamada dizinin ilk elemanı tek başına sıralı kabul edilir. Sonra her eleman anahtar olarak alınır ve sıralı kısımda kendisinden büyük elemanlar bir sağa kaydırılarak anahtar uygun boşluğa konur. Örnek dizide 6 eklenirken yalnız 8 ile yer değiştirir; 2 ve 5'e hiç bakılmaz. 9 eklenirken yalnız 8 ile karşılaştırılır. Buna karşın 1 ve 0 gibi küçük elemanlar sonda olduğu için en başa kadar taşınmak zorundadır; bu durum pahalıdır. Hocaya göre seçmeli, kabarcık ve eklemeli sıralamanın üçü de $O(n^2)$ mertebesindedir, ama eklemeli sıralama ortalamada seçmeli sıralamanın yaklaşık yarısı kadar karşılaştırma yapar.

- Ders sonrası not: Hoca eklemeli sıralama için ortalamada "yaklaşık $n^2/2$ karşılaştırma ve $n^2/2$ yer değiştirme" dedi. Bu değer büyük olasılıkla en kötü durumu anlatır; ortalama durumda karşılaştırma ve kaydırma sayısı yaklaşık $n^2/4$'tür. Hocanın "ortalamada yarı yarıya daha iyi" sonucu bu değerle uyumludur.

Algoritma analizinde ölçüt girdi boyutudur. Empirik yöntemde süre ölçülür ama sonuç bilgisayara, dile, kodlama biçimine ve işlemci yüküne bağlı kalır. Teorik yöntemde her satıra bir maliyet ($c_i$) ve bir tekrar sayısı yazılır. Örneğin `i = 1; sum = 0; while (i <= n) { i = i + 1; sum = sum + i; }` kodunda döngü koşulu $n+1$ kez, gövde satırları $n$ kez çalışır; toplam maliyet $c_1 + c_2 + (n+1)c_3 + n c_4 + n c_5$ olur (ekrandan, 00:45:00). Bu ifade $an + b$ biçimindedir ve Büyük-O'da sabitler atılınca $O(n)$ kalır. İç içe iki döngüde benzer hesap $an^2 + bn + c$ verir ve $O(n^2)$ bulunur. Üç iç içe döngüde ($i \le n$, $j \le i$, $k \le j$) toplam iş $\sum_{i=1}^{n}\sum_{j=1}^{i}\sum_{k=1}^{j} 1$ olur ve büyüme oranı $O(n^3)$'tür (ekrandan, 02:05:00).

Büyüme oranlarını somutlaştırmak için $N = 10.000$ tablosu verildi (ekrandan, 01:25:00): logaritmik yaklaşık 13 iterasyon (mikrosaniyeler), doğrusal 10.000 (saniyeler), doğrusal logaritmik yaklaşık 140.000 (saniyeler), kuadratik $10.000^2$ (dakikalar), polinomiyal $10.000^k$ (saatler), üstel $2^{10.000}$ ("felaket"), faktöriyel $10.000!$ ("ölümcül").

- Ders sonrası not: Hoca $\log^2 N$ için "log log n" dedi. Doğrusu $\log^2 N = (\log N)^2$'dir; $\log \log N$ ayrı ve daha yavaş büyüyen bir fonksiyondur.

Büyük-O'nun tanımı bir eşitsizliktir: $f(n) = n^2 - 3n + 10$ için $k = 3$ ve $n_0 = 2$ seçilirse her $n \ge 2$ için $3n^2 > n^2 - 3n + 10$ sağlanır; bu yüzden algoritma $O(n^2)$ seviyesindedir (ekrandan, 01:30:00). Bu, $n \ge n_0$ için algoritmanın $k n^2$ birim zamandan fazlasına ihtiyaç duymayacağı anlamına gelir. Omega alttan, Teta iki taraftan sınırlar.

- Ders sonrası not: Hoca Büyük-O'yu "en kötü durum", Omega'yı "en iyi durum", Teta'yı "ortalama" ile eşleştirdi. Bu notasyonlar aslında bir fonksiyonun üst, alt ve sıkı sınırlarını anlatır; en kötü, en iyi ve ortalama durum ise ayrı kavramlardır ve her birinin $O$, $\Omega$ ya da $\Theta$ ile sınırı verilebilir. Ayrıca hoca "küçük teta" dedi; slaytta da görüldüğü gibi yalnız küçük $o$ ve küçük $\omega$ gösterimleri vardır.

Özyinelemeli Fibonacci kodunda (`if (n <= 1) return n; return fib(n-1) + fib(n-2);`) $T(0) = c_1$, $T(1) = c_2$ ve $n > 1$ için $T(n) = T(n-1) + T(n-2) + c$ yazılır. $T(n-1) \ge T(n-2)$ olduğundan $T(n-2)$ yerine $T(n-1)$ konarak üstten sınırlanır: $T(n) \le 2T(n-1) + c = 4T(n-2) + 3c = 8T(n-3) + 7c = 2^k T(n-k) + (2^k - 1)c$. $k = n$ alınınca $T(n) = 2^n T(0) + (2^n - 1)c = 2^n(1 + c) - c$ ve $T(n) = O(2^n)$ bulunur (ekrandan, 02:20:00). Çağrı ağacında aynı alt problemler defalarca hesaplanır; `fib(6)` hesaplanırken `fib(2)` beş kez çağrılır (ekrandan, 02:25:00).

Sıralı aramada `for (i = 0; i < size && a[i] != x; i++);` döngüsü eleman bulunana ya da dizi bitene kadar ilerler; `i == size` ise -1 döner (ekrandan, 02:30:00). Dizi sıralıysa ikili arama ortadaki elemana bakar ve aranan değer büyükse sol yarıyı, küçükse sağ yarıyı atar. Yedi elemanlı `0 1 2 3 4 5 6` dizisinde 3 ilk bakışta, 1 ve 5 ikinci, 0, 2, 4, 6 üçüncü bakışta bulunur; ortalama yineleme sayısı $17/7 \approx 2{,}43 < \log_2 7$ olur (ekrandan, 02:35:00). Kodda `low`, `high` ve `mid = (low + high) / 2` kullanılır; `a[mid] < x` ise `low = mid + 1`, `a[mid] > x` ise `high = mid - 1`, eşitse `mid` döner; döngü `low <= high` sürdükçe çalışır, bulunamazsa -1 döner (ekrandan, 02:40:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
