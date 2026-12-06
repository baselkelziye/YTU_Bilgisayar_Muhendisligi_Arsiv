# Ders 12 Çalışma Özeti

## Genel Konular

- Özyinelemeli algoritmaların analizine giriş
  - İteratif bir algoritmanın çalışma zamanı $T(n)$, temel operasyonun kaç kez tekrarlandığına göre doğrudan yazılır (örneğin $n^3 + 4n^2 - 5n + 8$ gibi bir ifade).
  - Özyinelemeli algoritmada $T(n)$ kendisinin daha küçük bir girdideki değerine bağlıdır. Örneğin faktöriyel için $T(n) = T(n-1) + 1$. Bu ifadeye **rekürans bağıntısı** (recurrence relation) denir.
  - Her özyinelemeli algoritmanın bir **temel durumu** (base case) olmalıdır; yoksa algoritma sonsuza kadar kendini çağırır. Analizde de $T(0)$ ya da $T(1)$ sabit (1 birim) kabul edilir.
  - İki çözüm yöntemi kullanılır: **geriye doğru yerine koyma** (backward substitution) ve **özyineleme ağacı** (recursion tree).
  - Analiz iki biçimde istenebilir: rekürans bağıntısı doğrudan verilir ve çözülür, ya da kod veya sözde kod verilir; önce bağıntı çıkarılır, sonra çözülür.
- $T(n) = T(n-1) + 1$ çözümü
  - Yerine koyma: $T(n) = T(n-2) + 2 = T(n-3) + 3 = \dots = T(n-k) + k$.
  - $k = n$ seçilince $T(n) = T(0) + n = n + 1$, yani yaklaşık $n$ işlem.
- $x^n$ hesabının beş farklı yazımı (Dev-C++ ile yazıldı ve $2^{10} = 1024$ ile çalıştırıldı; ekrandan, 00:15:00-00:45:00)
  - `kuvvet1` (iteratif, for döngüsü): $n$ çarpma, $T(n) = n$.
  - `kuvvet2` (iteratif, yarılayarak): `while (n > 0)` içinde $n$ çiftse `x = x * x; n = n / 2;`, tekse `r = r * x; n = n - 1;`. $n$ sürekli yarılandığı için $T(n) = \log n$.
  - `kuvvet3` (özyinelemeli, doğrusal): `if (x!=0 && n==0) return 1; return x*kuvvet3(x,n-1);`. $T(n) = T(n-1) + 1 = n$. Zaman kazancı yok; üstelik her çağrı yığın (stack) belleği kullanır.
  - `kuvvet4` (özyinelemeli, aynı çağrıyı iki kez yapan): çiftse `return kuvvet4(x,n/2)*kuvvet4(x,n/2);`, tekse başına `x*` eklenir. $T(n) = 2T(n/2) + 1 \approx 2n$, yani $n$. Aynı hesap tekrar tekrar yapıldığı için kazanç yok.
  - `kuvvet5` (özyinelemeli, sonucu saklayan): `r = kuvvet5(x,n/2);` bir kez hesaplanır; çiftse `r*r`, tekse `x*r*r` döner. $T(n) = T(n/2) + 1 = \log n$.
- Toplamsal terim sabit olmak zorunda değil
  - Özyinelemeli fonksiyonun içinde $n$'e bağlı bir döngü varsa bağıntıdaki $+1$ yerine $+n$ gelir. İç içe iki döngü varsa $+n^2$ gelir.
  - $T(n) = n + T(n-1)$: $n + (n-1) + \dots + 1 + T(0) = \frac{n(n+1)}{2} + 1$, yani $n^2$.
- Özyineleme ağacıyla bölmeli bağıntılar (ders notu slaytlarından, ekrandan, 01:00:00-01:10:00)
  - $T(n) = 2T(n/4) + n$: seviyeler $n, n/2, n/4, \dots$; $h = \log_4 n$; toplam $2n - \sqrt{n}$, yani $O(n)$.
  - $T(n) = 8T(n/2) + n$: seviyeler $n, 4n, 16n, \dots$; $h = \log_2 n$; $T(n) = \frac{n}{3}(4n^2 - 1) = O(n^3)$.
  - $T(n) = 8T(n/2) + n^2$: seviyeler $n^2, 2n^2, 4n^2, \dots$; $T(n) = n^2(2n - 1) = O(n^3)$.
  - $T(n) = 4T(n/3) + n$: seviye çarpanı $4/3$, $h = \log_3 n$; $T(n) = 4n^{\log_3 4} - 3n = O(n^{\log_3 4})$.
  - Genel yöntem: ağaç yüksekliği (yarılanarak, dörde ya da üçe bölünerek veya birer ikişer azalarak) bulunur, her seviyenin toplam maliyeti yazılır ve seviyeler sonlu geometrik seri formülüyle toplanır.
- Azaltmalı ve çok kollu bağıntılar: üstel karmaşıklık
  - $T(n) = 2T(n-1) + 1$: ağaçta seviyeler $1, 2, 4, 8, \dots$ tane 1; $h = n$; $\sum_{i=0}^{n} 2^i = 2^{n+1} - 1 = O(2^n)$.
  - Örnek kod: `int f(int n){ if(n==0) return 1; return f(n-1)+f(n-1); }`. `f(10)` çıktısı 1024'tür, çünkü toplama ile $2^{10}$ hesaplanır. Toplama yerine çarpma yazılınca sonuç hep 1 olur. Üç çağrı yapılırsa karmaşıklık $3^n$ olur.
  - Örnek uygulama: $n$ bitlik 0-1 şifresini deneme yoluyla bulmak en kötü durumda $2^n$ deneme ister.
- Fibonacci sayıları
  - Özyinelemeli tanım: `fib(0)=0`, `fib(1)=1`, `fib(n)=fib(n-1)+fib(n-2)`. `fib(3)=2`, `fib(5)=5` (ekrandan, 01:35:00).
  - $T(n) = T(n-1) + T(n-2) + 1$: kollar özdeş olmadığı için ağaç ya da yerine koyma ile doğrudan çözülmez. Karakteristik denklem yöntemi gerekir.
  - Üst sınır: iki kolu da $n-1$ kabul edersek $O(2^n)$. Gerçek değer $\left(\frac{1+\sqrt{5}}{2}\right)^n$; taban altın oran $\approx 1.618$'dir.
  - İteratif çözüm ($t = x + y$; $x = y$; $y = t$ döngüsü): $O(n)$.
  - Matris kuvveti ile çözüm: $F = \begin{bmatrix}1 & 1\\ 1 & 0\end{bmatrix}$ ve $F^n$'nin elemanları ardışık Fibonacci sayılarıdır. $F^n$, `kuvvet5` mantığıyla $\log n$ adımda hesaplanır; her $2 \times 2$ matris çarpımı sabit (8 çarpma, 4 toplama) işlemdir. Sonuç: $O(\log n)$.
- Bağlantılı bileşen etiketleme (connected component labeling)
  - 0 (siyah, arka plan) ve 1 (beyaz, nesne) değerli bir görüntü matrisinde birbirine bağlı 1 bölgelerini bulup her birine ayrı etiket verir. Röntgen ya da tomografide kitle bulma gibi görüntü işleme problemlerinde kullanılır.
  - Bağlılık 4 komşuluk (alt, sağ, üst, sol) ya da 8 komşuluk (çaprazlar dahil) ile tanımlanır.
  - Derinlemesine arama (DFS) ile özyinelemeli çözülür: sınır dışındaysa, zaten etiketliyse ya da 0 ise dön; değilse etiketle ve komşular için kendini çağır.
  - Yön vektörleri `dx[] = {+1, 0, -1, 0}`, `dy[] = {0, +1, 0, -1}` (aşağı, sağ, yukarı, sol) ile döngüde ya da dört ayrı satırda çağrı yapılır (ekrandan, 01:55:00).
  - Etiket matrisi fonksiyondan `return` ile dönmez; diziler adresle iletildiği için fonksiyon içindeki değişiklik çağırana yansır.
  - Hocanın kaba analizi: 4 komşuluk için $T(n) = 4T(n-1) + 1 \Rightarrow 4^n$, 8 komşuluk için $8^n$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Temel durum zorunludur
  - Temel durum olmadan özyinelemeli algoritma sonlanmaz; analizde de yerine koyma $T(0)$ ya da $T(1)$'e ulaşınca durur.
- Özyineleme her zaman kazanç değildir
  - `kuvvet3` iteratif `kuvvet1` ile aynı zaman karmaşıklığına sahiptir ama her fonksiyon çağrısı yığın belleği kullandığı için bellek açısından daha kötüdür.
- Aynı alt problemi iki kez çağırmak kazancı yok eder
  - `kuvvet4`'te $x^{n/2}$ iki kez hesaplanır ve $\log n$ yerine $n$ elde edilir. Sonucu bir değişkende saklamak (`kuvvet5`) $\log n$ verir.
- Sabit terimin 1 yazılması
  - Temel operasyon sayısı 5 ya da 10 olsa da $n$'e bağlı olmadığı için 1 yazılabilir; $\log n$ ya da $n$ karşısında önemsizdir.
- Stack çizerek iz sürme
  - Özyinelemeli kodun nasıl çalıştığını takip etmekte zorlanılırsa her çağrının yığın çerçevesi çizilerek adım adım izlenmelidir.
- Bu örneklerin tekrar edilmesi
  - Hoca, slaytlardaki çözümlü örneklerin tekrar edilmesini, özellikle ağaç derinliğinin ve seviye maliyetlerinin bulunmasını önemli buldu; bu konudan mutlaka soru geleceğini söyledi.

## Kısa Tekrar Notları

- $T(n) = T(n-1) + 1 \Rightarrow n$.
- $T(n) = T(n/2) + 1 \Rightarrow \log n$.
- $T(n) = 2T(n/2) + 1 \Rightarrow 2n - 1$, yani $n$.
- $T(n) = n + T(n-1) \Rightarrow n^2$.
- $T(n) = 2T(n/4) + n \Rightarrow 2n - \sqrt{n}$, yani $n$.
- $T(n) = 8T(n/2) + n \Rightarrow n^3$; $T(n) = 8T(n/2) + n^2 \Rightarrow n^3$.
- $T(n) = 4T(n/3) + n \Rightarrow n^{\log_3 4}$.
- $T(n) = 2T(n-1) + 1 \Rightarrow 2^n$; $3T(n-1)+1 \Rightarrow 3^n$.
- Özyinelemeli Fibonacci üstel ($\approx 1.618^n$), iteratif $n$, matris kuvveti $\log n$.
- Kuvvet hesabında yarılayarak ve ara sonucu saklayarak $\log n$ elde edilir.
- DFS ile bağlantılı bileşen etiketleme: 4 ya da 8 komşuluk, özyinelemeli çağrı, etiket matrisi adresle güncellenir.

## Detaylı Açıklamalar

- **Kuvvet alma örneklerinin analizi.** Dersin ilk yarısında aynı problem, $x^n$ hesabı, beş farklı biçimde yazıldı. İteratif `kuvvet1` $n$ çarpma yapar. `kuvvet2` üssü çiftse tabanın karesini alıp üssü yarılar, tekse sonucu tabanla çarpıp üssü bir azaltır; örneğin $2^{10}$ için önce taban 4 ve üs 5 olur, sonra sonuç 4 ve üs 4 olur. Üs her iki adımda en az yarılandığı için $n, n/2, n/4, \dots, 1$ dizisi $k$ adımda biter: $n/2^k = 1 \Rightarrow k = \log_2 n$. Özyinelemeli `kuvvet3` aynı doğrusal algoritmanın özyinelemeli yazımıdır: $T(n) = T(n-1) + 1 = n$. `kuvvet4` yarılama fikrini özyinelemeye taşır ama $x^{n/2}$'yi iki kez çağırır: $T(n) = 2T(n/2) + 1$. Yerine koyma ile $T(n) = 2^k T(n/2^k) + (2^k - 1)$, $k = \log_2 n$ için $n \cdot T(1) + n - 1 \approx 2n$ çıkar. `kuvvet5` alt sonucu `r` değişkeninde saklar ve tek çağrı yapar: $T(n) = T(n/2) + 1 = \log n$.
- **`kuvvet5` için iz sürme ($x^5$).** `f(x,5)` önce `r = f(x,2)` çağırır; `f(x,2)` de `r = f(x,1)`, o da `r = f(x,0)` çağırır. `f(x,0)` 1 döndürür. `n=1` tek olduğu için `x*1*1 = x` döner; `n=2` çift olduğu için `x*x` döner; `n=5` tek olduğu için `x * x^2 * x^2 = x^5` döner. `kuvvet4`'te aynı izde `f(x,2)` iki kez açılır, bu da ağacın dallanmasını gösterir (ekrandan, 00:35:00).
- **Özyineleme ağacı yöntemi.** $T(n) = aT(n/b) + f(n)$ biçimindeki bir bağıntıda kökte $f(n)$, birinci seviyede $a$ tane $f(n/b)$, ikinci seviyede $a^2$ tane $f(n/b^2)$ maliyet vardır. Ağaç $n/b^h = 1$ olana kadar, yani $h = \log_b n$ seviye derinleşir. Toplam maliyet seviye maliyetlerinin toplamıdır ve genelde bir geometrik seridir: $\sum_{i=0}^{h} r^i = \frac{r^{h+1} - 1}{r - 1}$. Örneğin $T(n) = 2T(n/4) + n$ için seviye toplamları $n, n/2, n/4, \dots$ olur. Hoca bunu pasta benzetmesiyle açıkladı: bir pastaya yarısı, sonra çeyreği, sonra onun yarısı eklenirse sonsuzda ikinci bir pasta elde edilir; toplam $2n$'e yaklaşır, sabit atılınca $O(n)$ olur.
- **Üstel bağıntılar.** Girdi bölünerek değil birer azalarak küçülüyor ve fonksiyon kendini birden çok kez çağırıyorsa üstel karmaşıklık çıkar. $T(n) = 2T(n-1) + 1$ ağacında $i$. seviyede $2^i$ tane 1 vardır ve ağaç $n$ seviye derinleşir, toplam $2^{n+1} - 1$ olur. Bu tür algoritmalar permütasyon, kombinasyon ve optimizasyon (kombinatoryal) problemlerinde görülür.
- **Fibonacci için üç yaklaşım.** Özyinelemeli tanım dengesiz bir ağaç üretir (bir kol $n-1$, diğer kol $n-2$ ile iner); bazı dallar daha erken bittiği için karmaşıklık $2^n$'den küçük, $\phi^n$ ($\phi \approx 1.618$) mertebesindedir. İteratif algoritma iki değişkeni kaydırarak $O(n)$'de çalışır. Matris yönteminde $F = \begin{bmatrix}1 & 1\\ 1 & 0\end{bmatrix}$ için $F^2 = \begin{bmatrix}2 & 1\\ 1 & 1\end{bmatrix}$, $F^3 = \begin{bmatrix}3 & 2\\ 2 & 1\end{bmatrix}$, $F^4 = \begin{bmatrix}5 & 3\\ 3 & 2\end{bmatrix}$, $F^5 = \begin{bmatrix}8 & 5\\ 5 & 3\end{bmatrix}$ olur (ekrandan, 01:40:00). Kuvvet, `kuvvet5` gibi yarılayarak alınınca $\log n$ matris çarpımı yeterlidir. Matrisler dört değişken ve dört yedek değişkenle de tutulabilir.
- **Bağlantılı bileşen etiketleme.** Ders notundaki örnekte $7 \times 7$'lik ikili matriste 4 komşuluğa göre 4 bileşen vardır (ekrandan, 01:45:00). Derste kullanılan hazır kodda `dfs(int x, int y, int current_label, int m[][10], int row_count, int col_count, int label[][10])` fonksiyonu sınır ve etiket denetiminden sonra hücreyi `label[x][y] = current_label;` ile etiketler ve dört yön için kendini çağırır (ekrandan, 01:55:00). Etiket matrisi `static` tanımlanarak başlangıçta sıfırlanır. 8 komşuluk için dört çapraz yön ($x \pm 1, y \pm 1$) eklenir; derste aynı matriste 8 komşulukla bileşen sayısı azaldı. Fonksiyonda `return` ile değer döndürülmemesinin nedeni, dizilerin fonksiyona adresle iletilmesidir.
  - Derste kodun çıktısı 4 komşulukta 6, 8 komşulukta 4 bileşen olarak söylendi. Bu sonuç koddaki $8 \times 10$'luk matrise aittir; matrisin değerleri karelerde görülmedi. <!-- BELİRSİZ: koddaki 8x10 matrisin değerleri ekranda okunmadı -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
