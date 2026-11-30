# Ders 16 Çalışma Özeti

## Genel Konular

- Özyinelemeli (recursive) fonksiyon kavramı
  - Kendini çağıran fonksiyonlara özyinelemeli, öz yinelenen ya da kendini çağıran fonksiyon denir; İngilizcesi "recursive fonksiyon"dur (ekrandan, 00:30:00).
  - Doğrudan (direkt) özyineleme: `f` fonksiyonu doğrudan `f`'yi çağırır. Dolaylı (indirekt) özyineleme: `f`, `g`'yi; `g` de `f`'yi çağırır. Zincir ikiden uzun da olabilir. Derste doğrudan olanlar ele alınır; dolaylı yapılar daha karmaşık olabilir.
- Fonksiyon çağrısı bellekte nasıl işler
  - Program RAM'de satır satır işletilir. Bir fonksiyon çağrısına gelince bellekteki başka bir bloğa dallanılır (1: çağrıya kadar çalış, 2: çağrılan fonksiyonu çalıştır, 3: geri dönüp kalan kısımla devam et) (ekrandan, 00:30:00).
  - Dallanmadan önce programın o anki durumu (değişkenlerin değerleri, kalınan satır) program yığınına (stack) basılır. Dönüşte bu bilgiler yığından çekilir ve program kaldığı yerden devam eder.
- Faktöriyel örneği
  - $5! = 5 \cdot 4 \cdot 3 \cdot 2 \cdot 1 = 5 \cdot 4!$, genel olarak $n! = n \cdot (n-1)!$ (ekrandan, 00:35:00).
  - İlk akış diyagramı: `f(N)` → `T`; `T = N * f(N-1)`; `return`. Bu sürüm `f(5) → 5·f(4) → … → 1·f(0) → 0·f(-1) → …` biçiminde sonsuza kadar kendini çağırır (ekrandan, 00:35:00).
  - Her çağrı yığına bir eleman ekler; hiç geri dönülmediği için yığın dolar ve **stack overflow** (yığın taşması) hatası oluşur. Yığının işletim sisteminin ayırdığı sınırlı bir alanı vardır.
  - Düzeltilmiş sürüm: `N == 1` ise `T = 1` (özyinelemesiz dal), değilse `T = N * f(N-1)` (ekrandan, 00:40:00). `f(5)` çağrısında `f(1)` 1 döndürür, değerler geri dönerken çarpılır: 2, 6, 24, 120.
  - `f(-3)` çağrılırsa `N == 1` koşuluna hiç ulaşılmaz (`-4`, `-5`, … çağrılır), yine sonsuza gidilir. Ya negatif değerler kontrol edilmeli ya da fonksiyonun yalnız pozitif değerler için çalıştığı belirtilmelidir.
- Üs alma
  - $x^n = x \cdot x^{n-1}$; `us(n, x) = x · us(n-1, x)` (ekrandan, 00:50:00).
  - Doğru sürüm: `n == 1` ise `T = x` ($x^1 = x$), değilse `T = x * us(n-1, x)` (ekrandan, 00:55:00).
  - `us(2, -4)` = $(-4)^2$ ve `us(4, -2)` = $(-2)^4$ doğru hesaplanır (taban negatif olabilir). `us(-2, 4)` = $4^{-2}$ ise hesaplanamaz; kontrol n'ye bağlı olduğu için n hep azalır ve sonsuza gidilir (ekrandan, 00:55:00).
- Ne yaptığını bulma soruları (akış diyagramından)
  - `f(a, b)`: `b == 0` ise `T = a`, değilse `T = f(a+1, b-1)`. `f(5, 4)` = 9; fonksiyon a ile b'yi birer birer toplar, b kez özyinelemeli çağrı yapar; b negatifse çalışmaz (ekrandan, 01:05:00).
  - `f(dizi, b)`: `b == 1` ise `T = dizi(b)`, değilse `T = dizi(b) + f(dizi, b-1)`. Dizinin ilk b elemanını toplar; b dizi boyundan büyükse olmayan elemana erişilir (ekrandan, 01:10:00).
  - `f(dizi, b, x)`: `b < 1` ise `T = -1`; `dizi(b) == x` ise `T = b`; değilse `T = f(dizi, b-1, x)`. x'i dizinin ilk b elemanında sondan başa doğru arar; bulursa yerini, bulamazsa -1 döndürür (ekrandan, 01:15:00).
- Özyinelemeli fonksiyonların karmaşıklığı ve recursion tree
  - Özyinelemeli faktöriyel: $T(n) = 1 + T(n-1)$. Ağaç tek yöne büyür, yüksekliği n'dir, her seviyede 1 işlem vardır: $T(n) = n$. Döngülü faktöriyel de O(n)'dir; özyineleme karmaşıklıkta kazanç sağlamaz, çağrı ve yığın işlemleri yüzünden zaman bile kaybettirir (ekrandan, 01:20:00).
  - Dizi toplama, dizide arama ve birinci üs alma sürümü için de durum aynıdır.
- Hızlı üs alma (`us2`)
  - `us2(x, n)`: `n == 0` ise `T = 1`; `n mod 2 == 1` ise `T = x · us2(x, ⌊n/2⌋)²`, değilse `T = us2(x, ⌊n/2⌋)²` (ekrandan, 01:30:00).
  - $x^9 = x \cdot (x^4)^2$, $x^4 = (x^2)^2$, $x^{13} = x \cdot (x^6)^2$, $x^6 = (x^3)^2$; çağrı zinciri $x^9 \to x^4 \to x^2 \to x^1 \to x^0$ (ekrandan, 01:35:00).
  - $T(n) = 1 + T(n/2)$; ağacın yüksekliği $\log_2 n$, karmaşıklık $O(\log_2 n)$. $x^{64}$ için doğrusal sürümde derinlik 64, bu sürümde 6 olur.
  - Aynı sonucu veren `T = x · us2(x, ⌊n/2⌋) · us2(x, ⌊n/2⌋)` yazımı her seviyede iki çağrı yapar: $T(n) = 1 + 2T(n/2)$, seviyelerde 1, 2, 4, 8, … işlem; toplam $\sum_{i=0}^{\log_2 n} 2^i = 2n-1$, yani O(n) (ekrandan, 01:45:00).
- Merge sort / quick sort tekrarlama bağıntısı
  - $T(n) = 2T(n/2) + n$: her seviyede toplam n işlem, $\log_2 n$ seviye; $T(n) = n \log_2 n$ (ekrandan, 01:55:00).
  - $T(n) = 3T(n/3) + n$: yükseklik $\log_3 n$, her seviyede n işlem; $T(n) = n \log_3 n$ (ekrandan, 01:55:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Özyinelemesiz dal zorunludur
  - Özyinelemeli bir fonksiyonda mutlaka özyinelemeli çağrının olmadığı bir dal bulunmalıdır; yoksa fonksiyon kendini sonsuza kadar çağırır ve stack overflow oluşur.
- Parametre değişmelidir
  - `f(n)` içinde yine `f(n)` çağrılırsa durma koşuluna hiç ulaşılmaz. Parametrelerden en az biri (örneğin `f(n, k)` → `f(n, k-1)`) her çağrıda değişmelidir (ekrandan, 00:40:00).
- Döngü kullanmadan tekrar
  - Özyinelemeli faktöriyelde n'den 1'e kadar bütün sayılar gezilir ama hiç `for` ya da başka döngü yoktur; tekrarı çağrı yapısı sağlar.
- Kodda küçük fark, karmaşıklıkta büyük fark
  - `us2` sonucunu bir kez hesaplayıp karesini almak $O(\log n)$, aynı çağrıyı iki kez yazmak O(n) verir. Kod yazarken fark küçük görünse de karmaşıklık açısından çok büyüktür.
- Recursion tree en sağlam araç
  - Recursion tree, özyinelemeli algoritmaların karmaşıklık analizinde kullanılan çok güçlü ve temel bir araçtır. Bütün iş, $T(n)$'nin hangi parçalara karşılık geldiğini kurup ağacı adım adım açmaktır.

## Kısa Tekrar Notları

- Özyinelemeli fonksiyon = kendini çağıran fonksiyon; doğrudan ($f \to f$) ya da dolaylı ($f \to g \to f$).
- Çağrıda program durumu yığına basılır, dönüşte yığından çekilir.
- Durma koşulu yoksa ya da parametre değişmiyorsa: stack overflow.
- Faktöriyel: `N == 1` ise 1, değilse `N * f(N-1)`; negatif girişte yine sonsuza gider.
- Üs: `n == 1` ise x, değilse `x * us(n-1, x)`; negatif üs için çalışmaz.
- `f(a, b)` toplama yapar; `f(dizi, b)` ilk b elemanı toplar; `f(dizi, b, x)` ilk b elemanda x'i arar, yoksa -1.
- $T(n) = 1 + T(n-1)$ → O(n); $T(n) = 1 + T(n/2)$ → $O(\log n)$; $T(n) = 1 + 2T(n/2)$ → O(n).
- $T(n) = 2T(n/2) + n$ → $n \log_2 n$ (merge sort, quick sort); $T(n) = 3T(n/3) + n$ → $n \log_3 n$.

## Detaylı Açıklamalar

- Bir fonksiyon başka bir fonksiyonu çağırdığında program akışı bellekteki başka bir bloğa geçer. Geri dönebilmek için o anki değişken değerleri ve kalınan satır program yığınına konur. Özyinelemede her çağrı yığına yeni bir kayıt ekler. Durma koşuluna ulaşıldığında kayıtlar ters sırayla yığından çekilir ve her çağrı kendi sonucunu çağıranına iletir; en sonunda yığın boşalır ve ana programa dönülür. Durma koşulu yoksa kayıtlar hiç çekilmez ve yığın taşar.
- Faktöriyelde `f(5)` çağrısı `5 · f(4)`, `f(4)` çağrısı `4 · f(3)` diye ilerler. `f(1)` özyinelemesiz dalda doğrudan 1 döndürür. Dönüşte $2 \cdot 1 = 2$, $3 \cdot 2 = 6$, $4 \cdot 6 = 24$, $5 \cdot 24 = 120$ hesaplanır. Fonksiyon yalnız pozitif n için tasarlanmıştır; `f(-3)` sonsuza gider.
- Ne yaptığını bulma sorularında yöntem, küçük bir örnek üzerinden fonksiyonu satır satır işletmektir. `f(5, 4)` → `f(6, 3)` → `f(7, 2)` → `f(8, 1)` → `f(9, 0)` = 9. Dizi toplamada b = 4 ile başlanır: dizinin 4. elemanı + ilk 3 elemanın toplamı, … , b = 1'de dizinin ilk elemanı döner; özyinelemesiz dalda `T = dizi(b)` yerine `T = dizi(1)` yazmak da aynıdır. Akış diyagramlarında dizi indisleri 1'den başlar.
- Karmaşıklık için $T(n)$, sabit sayıda işlem (1 ile gösterilir; tek ya da iki çarpma fark etmez, n'den bağımsızdır) ile özyinelemeli çağrıların toplamı olarak yazılır. Sonra ifade ağaç biçiminde adım adım açılır, ağacın yüksekliği ve her seviyedeki işlem sayısı bulunur, hepsi toplanır. Hızlı üs almada her adımda n yarıya indiği için yükseklik $\log_2 n$, her seviyede bir işlem vardır. İki çağrılı yazımda seviye sayısı aynıdır ama her seviyede işlem sayısı ikiye katlanır; toplam yaklaşık 2n olur.
- Merge sort ve quick sort için verilen $T(n) = 2T(n/2) + n$ bağıntısında kök n işlem, iki çocuk n/2 işlem, dört torun n/4 işlem içerir; her seviyenin toplamı n'dir. $\log_2 n$ seviye olduğundan $T(n) = n \log_2 n$ bulunur. Aynı yöntem üç parçaya bölünen $T(n) = 3T(n/3) + n$ için $n \log_3 n$ verir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
