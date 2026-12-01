# Ders 9 Çalışma Özeti

## Genel Konular

- Önemli toplam (summation) formülleri (ekrandan, 00:15:00 ve 00:20:00)
  - $\sum_{i=l}^{u} 1 = u - l + 1$ ($l \le u$); özel olarak $\sum_{i=1}^{n} 1 = n$.
  - $\sum_{i=1}^{n} i = 1 + 2 + \dots + n = \frac{n(n+1)}{2} \approx \frac{1}{2}n^2$.
  - $\sum_{i=1}^{n} i^2 = \frac{n(n+1)(2n+1)}{6} \approx \frac{1}{3}n^3$.
  - $\sum_{i=1}^{n} i^k \approx \frac{1}{k+1} n^{k+1}$.
  - $\sum_{i=0}^{n} a^i = \frac{a^{n+1} - 1}{a - 1}$ ($a \ne 1$); özel olarak $\sum_{i=0}^{n} 2^i = 2^{n+1} - 1$.
  - $\sum_{i=1}^{n} i\,2^i = (n-1)2^{n+1} + 2$.
  - $\sum_{i=1}^{n} \frac{1}{i} \approx \ln n + \gamma$, $\gamma \approx 0{,}5772$.
  - $\sum_{i=1}^{n} \lg i \approx n \lg n$.
  - Bu formüllerden 1-4 numaralılar derste en sık kullanılacak olanlardır; 5-8 daha seyrek kullanılır.
- Toplam işleme kuralları (sum manipulation rules) (ekrandan, 00:20:00)
  - Sabit çarpan dışarı alınır: $\sum_{i=l}^{u} c\,a_i = c \sum_{i=l}^{u} a_i$.
  - Toplama ve çıkarma ayrılır: $\sum_{i=l}^{u} (a_i \pm b_i) = \sum_{i=l}^{u} a_i \pm \sum_{i=l}^{u} b_i$.
  - Sınır ikiye bölünebilir: $\sum_{i=l}^{u} a_i = \sum_{i=l}^{m} a_i + \sum_{i=m+1}^{u} a_i$, $l \le m < u$.
- Taban ve tavan (floor ve ceiling) formülleri
  <!-- BELİRSİZ: Bu sayfanın içeriği karelerde görünmüyor; formüller anlatımdan kuruldu. -->
  - $\lfloor 3{,}8 \rfloor = 3$, $\lfloor -3{,}8 \rfloor = -4$, $\lceil 2{,}7 \rceil = 3$, $\lceil -2{,}7 \rceil = -2$.
  - $x - 1 < \lfloor x \rfloor \le x \le \lceil x \rceil < x + 1$.
  - $n$ tam sayı ise $\lfloor x + n \rfloor = \lfloor x \rfloor + n$ ve $\lceil x + n \rceil = \lceil x \rceil + n$.
  - $\lfloor n/2 \rfloor + \lceil n/2 \rceil = n$; özyinelemeli fonksiyonların çözümünde sık kullanılır.
  - $\lceil \lg(n+1) \rceil = \lfloor \lg n \rfloor + 1$.
- Algoritma verimliliğini incelemenin üç yolu
  - Matematiksel (teorik) analiz, deneysel (empirical) analiz ve algoritma görselleştirme (algorithm visualization).
  - Algoritmalar temelde iki yaklaşımla tasarlanır: yinelemeli (iterative, non-recursive) ve özyinelemeli (recursive). Böl ve yönet, dinamik programlama, dal ve sınır (branch and bound) gibi teknikler bunların üzerine kurulur.
- Özyinelemesiz algoritmaların matematiksel analizi: en büyük eleman bulma (ekrandan, 00:25:00 ve 00:30:00)
  - Sözde kod: `max <- A[0]`; `for i <- 1 to n-1 do if A[i] > max then max <- A[i]`; `return max`. Aynı algoritmanın akış şeması da gösterildi.
  - Girdi boyutu $n$: eleman sayısı. Temel işlem (basic operation) aday türleri atama, aritmetik işlem ve karşılaştırmadır; temel işlem en içteki döngüde aranır.
  - Temel işlem karşılaştırma `A[i] > max` olarak seçilir (atama ikinci adaydır).
  - $C(n) = \sum_{i=1}^{n-1} 1 = n - 1 \in \Theta(n)$.
  - Döngü her durumda sonuna kadar döndüğü için $C_{worst}$, $C_{average}$, $C_{best}$ ayrımı gerekmez; alt indis yazılmaz.
- Özyinelemesiz analiz: elemanların tekliği (UniqueElements) (ekrandan, 00:35:00 ve 00:40:00)
  - Sözde kod: `for i <- 0 to n-2 do`, `for j <- i+1 to n-1 do`, `if A[i] = A[j] return false`; döngü sonunda `return true`.
  - Temel işlem `A[i] = A[j]` karşılaştırmasıdır. En iyi durumda ilk iki eleman eşitse algoritma hemen biter; bu yüzden en kötü durum ayrıca incelenir.
  - $C_{worst}(n) = \sum_{i=0}^{n-2} \sum_{j=i+1}^{n-1} 1 = \sum_{i=0}^{n-2} (n-1-i) = (n-1)^2 - \frac{(n-2)(n-1)}{2} = \frac{(n-1)n}{2} \approx \frac{1}{2}n^2 \in \Theta(n^2)$.
  - Çalışma süresi tahmini: $T(n) \approx c_{op}\, C(n)$; $c_{op}$ temel işlemin o makinedeki maliyetidir (bir karşılaştırmanın süresi) (ekrandan, 00:45:00).
- Özyinelemeli algoritmaların matematiksel analizi: faktöriyel (ekrandan, 00:45:00 ve 00:50:00)
  - $n! = (n-1)! \cdot n$ ($n \ge 1$), $0! = 1$. Sözde kod: `if n = 0 return 1 else return Factorial(n-1) * n`.
  - Temel işlem çarpmadır. Yineleme bağıntısı (recurrence relation): $M(n) = M(n-1) + 1$ ($n > 0$); $M(n-1)$, $F(n-1)$'i hesaplamak için, $+1$ ise $F(n-1)$'i $n$ ile çarpmak içindir.
  - Başlangıç koşulu (initial condition): $n = 0$ iken çağrılar durur ve çarpma yapılmaz, $M(0) = 0$.
  - Geriye doğru yerine koyma (backward substitution): $M(n) = M(n-2) + 2 = M(n-3) + 3 = \dots = M(n-i) + i$; $i = n$ alınınca $M(n) = M(0) + n = n \in \Theta(n)$ (ekrandan, 00:55:00).
- Özyinelemeli analiz: ikilik gösterimdeki basamak sayısı (BinaryDigit) (ekrandan, 00:55:00 ve 01:00:00)
  - Sözde kod: `if n = 1 return 1 else return BinaryDigit(floor(n/2)) + 1`.
  - Temel işlem toplamadır: $A(n) = A(\lfloor n/2 \rfloor) + 1$ ($n > 1$), başlangıç koşulu $A(1) = 0$.
  - Düzgünlük kuralı (smoothness rule) ile $n = 2^k$ alınır: $A(2^k) = A(2^{k-1}) + 1$ ($k > 0$), $A(2^0) = 0$.
  - Yerine koyma: $A(2^k) = A(2^{k-2}) + 2 = A(2^{k-3}) + 3 = \dots = A(2^{k-i}) + i$; $i = k$ için $A(2^k) = A(1) + k = k = \log_2 n \in \Theta(\log n)$.
- Örnek yineleme: $x(n) = x(n-1) + n$, $x(0) = 0$ (ekrandan, 01:25:00)
  - $x(n) = x(n-i) + (n-i+1) + (n-i+2) + \dots + n$; $i = n$ için $x(n) = 0 + 1 + 2 + \dots + n = \frac{n(n+1)}{2} \in \Theta(n^2)$.
- Deneysel (empirical) analiz ve algoritma görselleştirme
  - Teorik analiz donanım ve yazılımdan bağımsız genel bir fikir verir, ama özellikle ortalama durum karmaşıklığını matematiksel olarak bulmak her zaman kolay değildir.
  - Deneysel analizde algoritma gerçeklenir, farklı girdi boyutları için süre ya da temel işlem sayısı ölçülür. Çok kısa süren işler aynı girdiyle binlerce kez çalıştırılır; ayrıca en az 5-10 farklı rastgele girdi denenir.
  - Deneysel analiz bellek erişimi, önbellek (cache) ve donanım kaynaklı darboğazları (bottleneck) görmeyi sağlar.
  - Görselleştirme statik (pasta/çubuk grafik gibi raporlar) ya da dinamik (animasyon, örneğin sıralamanın adım adım gösterimi) olabilir.
- Kaba kuvvet (brute force) ve kapsamlı arama (exhaustive search) (ekrandan, 01:30:00)
  - Kaba kuvvet, problemi doğrudan problem tanımına ve kavramların tanımına dayanarak çözen en dolaysız yaklaşımdır.
  - Ekrandaki örnekler: $a^n$'i $n$ kez çarparak hesaplama, $\gcd(m,n)$, seçmeli sıralama (selection sort) ve kabarcık sıralama (bubble sort), doğrusal (sıralı) arama, kaba kuvvetle dizgi eşleme, en yakın çift (closest-pair), dışbükey örtü (convex hull).
  - Kapsamlı arama, kombinatorik problemlerde (permütasyon, kombinasyon, alt küme) bütün olasılıkları deneyen kaba kuvvet yöntemidir. Örnekler: n vezir, sırt çantası (knapsack), gezgin satıcı (traveling salesman) problemleri.

## Hocanın Özellikle Vurguladığı Kısımlar

- Toplam formüllerinden ilk dördü ve toplam işleme kuralları sürekli kullanılacak.
  - Özellikle toplamı ayırma ve sabiti dışarı alma kuralları iç içe toplamların çözümünü kolaylaştırır.
- Adım sayısı belli olmayan işler için `for` kullanılmamalı, `while` kullanılmalı.
  - UniqueElements gibi erken çıkabilen bir algoritmayı `for` ve `return` ile yazmak çalışsa da bu ders kapsamında uygun kabul edilmiyor.
  - `while` yazarken sınır dahil edilmeli (`i < n` yerine `i <= n-1`); böylece döngü toplam formülüne doğrudan dönüştürülür.
- Temel işlem en içteki döngüde aranır ve analize onunla başlanır.
- Big Theta kullanmak en iyi, ortalama ve en kötü durumların eşit olmasıyla ilgili değildir.
  - Bulunan fonksiyon $c_1 g(n) \le t(n) \le c_2 g(n)$ eşitsizliğini yeterince büyük $n$ için iki taraftan da sağlıyorsa Big Theta yazılır; yalnız bir taraf sağlanıyorsa Big O ya da Big Omega kullanılır.
- Yineleme bağıntısındaki $+1$ çarpmanın toplamaya dönüştüğü anlamına gelmez.
  - $+1$, o çağrıda yapılan temel işlem sayısıdır; temel işlem karşılaştırma ya da toplama da olabilir ve sayısı birden fazla olabilir.
- Özyinelemeli fonksiyonda kendini çağırma ve durma koşulu (başlangıç koşulu) mutlaka bulunmalı.
  - Durma koşulu olmazsa yığıt (stack) taşar ve program hata verir.
- Backward substitution ile yineleme çözme sorusu sınavda benzer biçimde gelebilir.
- Kaba kuvvet ilk akla gelen çözümdür; uygulanmalı ama daha iyisi var mı diye bakılmalı.
  - En büyük eleman bulmada kaba kuvvet zaten en iyi çözümdür; sırasız dizide arama için de doğrusal aramadan iyisi yoktur. Sıralı dizide ikili arama daha iyidir.

## Kısa Tekrar Notları

- $\sum_{i=l}^{u} 1 = u-l+1$; $\sum i = n(n+1)/2$; $\sum i^2 = n(n+1)(2n+1)/6$; $\sum_{i=0}^{n} 2^i = 2^{n+1}-1$.
- Özyinelemesiz analiz adımları: girdi boyutu, temel işlem, durumlar (en kötü/ortalama/en iyi) farklı mı, toplam ifadesi, toplamın çözümü, büyüme derecesi.
- MaxElement: $C(n) = n-1 \in \Theta(n)$, durum ayrımı yok.
- UniqueElements: $C_{worst}(n) = n(n-1)/2 \in \Theta(n^2)$.
- $T(n) \approx c_{op} C(n)$.
- Özyinelemeli analiz adımları: temel işlem, yineleme bağıntısı, başlangıç koşulu, geriye doğru yerine koyma, genelleme ($i$), başlangıç koşuluna bağlama.
- Faktöriyel: $M(n) = M(n-1)+1$, $M(0)=0$, $M(n)=n$.
- BinaryDigit: $A(n) = A(\lfloor n/2 \rfloor)+1$, $A(1)=0$, $n=2^k$ ile $A(n)=\log_2 n$.
- $x(n) = x(n-1)+n$, $x(0)=0$ ise $x(n)=n(n+1)/2 \in \Theta(n^2)$.
- Kaba kuvvet: doğrudan tanıma dayalı çözüm. Kapsamlı arama: bütün kombinasyonları deneme.

## Detaylı Açıklamalar

- Bir algoritmanın zaman karmaşıklığını matematiksel olarak incelemek için önce girdi boyutunu gösteren parametre belirlenir; çoğu zaman bu, algoritmaya verilen eleman sayısı $n$'dir. Sonra algoritmanın en çok tekrar eden işlemi, yani temel işlem bulunur. Bu işlem genellikle en içteki döngüdedir. MaxElement algoritmasında tek bir döngü vardır ve içindeki `A[i] > max` karşılaştırması temel işlemdir. Döngü $i = 1$'den $n-1$'e kadar döndüğü için karşılaştırma $n-1$ kez yapılır: $C(n) = \sum_{i=1}^{n-1} 1 = (n-1) - 1 + 1 = n-1$. Bu doğrusal bir fonksiyondur, $\Theta(n)$ ile gösterilir. En büyük elemanı bulmak için her durumda bütün elemanlara bakmak gerektiğinden en kötü, ortalama ve en iyi durum aynıdır; $C$'ye alt indis yazılmaması bunu anlatır.
- UniqueElements algoritmasında her eleman kendinden sonraki elemanlarla karşılaştırılır; bu iç içe iki döngü demektir. Dış döngü $0$'dan $n-2$'ye, iç döngü $i+1$'den $n-1$'e döner. Eşit iki eleman bulunduğu anda algoritma `false` döndürdüğü için en iyi durum (ilk iki eleman eşit) tek karşılaştırmadır; durumlar farklıdır ve en kötü durum incelenir. İç toplam $\sum_{j=i+1}^{n-1} 1 = (n-1) - (i+1) + 1 = n-1-i$ olur. Dış toplam ayrılır: $\sum_{i=0}^{n-2} (n-1) - \sum_{i=0}^{n-2} i = (n-1)(n-1) - \frac{(n-2)(n-1)}{2} = \frac{(n-1)n}{2}$. Sonuç yaklaşık $\frac{1}{2}n^2$'dir, yani $\Theta(n^2)$.
- Karşılaştırma sayısı $C(n)$ teorik analizde kullanılır. Gerçek çalışma süresine yaklaşmak için temel işlemin o makinedeki maliyeti $c_{op}$ ile çarpılır: $T(n) \approx c_{op} C(n)$. Bu biçim daha çok deneysel analizle ilişkilidir.
- Özyinelemeli algoritmalarda analiz, sözde koddan yineleme bağıntısını yazarak başlar. Faktöriyelde her çağrıda bir çarpma yapılır, bu yüzden $M(n) = M(n-1) + 1$ yazılır. $n = 0$ olduğunda çağrı durur ve çarpma yapılmaz; başlangıç koşulu $M(0) = 0$'dır. Geriye doğru yerine koyma ile $M(n-1) = M(n-2) + 1$, $M(n-2) = M(n-3) + 1$ yazılarak $M(n) = M(n-i) + i$ genellemesine varılır. Başlangıç koşuluna ulaşmak için $i = n$ konur: $M(n) = M(0) + n = n$.
- Bir sayının ikilik gösteriminin basamak sayısını bulan özyinelemeli algoritmada sayı her çağrıda ikiye bölünür ve sonuca 1 eklenir; temel işlem toplamadır. $A(n) = A(\lfloor n/2 \rfloor) + 1$, $A(1) = 0$ (n = 1 iken toplama yapılmaz). $n/2$, $n/4$, ... ile ilerlemek de doğrudur, ama düzgünlük kuralıyla $n = 2^k$ alındığında bölme ve taban işlemlerinden kurtulunur: $A(2^k) = A(2^{k-1}) + 1$. Yerine koyma ile $A(2^k) = A(2^{k-i}) + i$ bulunur, $i = k$ için $A(2^k) = k$ olur. $n = 2^k$ olduğundan $k = \log_2 n$ ve karmaşıklık $\Theta(\log n)$'dir.
- $x(n) = x(n-1) + n$ örneğinde her yerine koymada eklenen terim de bir azalır: $x(n-1)$ yerine $x(n-2) + (n-1)$ konur; dıştaki $+n$ olduğu gibi kalır. Genel biçim $x(n-i) + (n-i+1) + \dots + n$'dir; $i = n$ için $1 + 2 + \dots + n = \frac{n(n+1)}{2}$, yani $\Theta(n^2)$ bulunur.
- Kaba kuvvet yaklaşımı, problem tanımından doğrudan çıkan ilk çözümdür. Seçmeli sıralama her adımda sıradaki en büyük/küçük elemanı seçer; kabarcık sıralama yan yana iki elemanı karşılaştırıp gerekirse yer değiştirir. Birleştirmeli, hızlı ve yığın sıralama gibi algoritmalar daha gelişmiştir. Kaba kuvvetle dizgi eşlemede kısa dizgi uzun dizgi üzerinde karakter karakter karşılaştırılır, eşleşme yoksa bir kaydırılır; bundan daha verimli yöntemler vardır. Kapsamlı arama, sırt çantası probleminde olduğu gibi bütün alt kümeleri deneyip kapasiteyi aşmayan ve değeri en yüksek olanı seçer. Bu yaklaşım $n$ büyüdükçe polinom zamanda çalışmaz; daha büyük girdiler için dinamik programlama ve dal ve sınır gibi yöntemler kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
