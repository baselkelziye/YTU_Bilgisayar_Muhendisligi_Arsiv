# Ders 20 Çalışma Özeti

## Genel Konular

- Özyinelemeli (recursive) fonksiyonların iki temel parçası
  - Fonksiyon kendini doğrudan ya da dolaylı olarak çağırır; bu çağrı parametre değiştirilerek yapılmalıdır. `f(5)` yine `f(5)`'i çağırırsa fonksiyon hiçbir zaman bir alt satıra inemez, çağrılar birikir ve yığın taşar (stack overflow). Çağrı `f(x)`, $x \neq 5$ biçiminde olmalıdır (ekrandan, 00:25:00).
  - Fonksiyonun kendini çağırmadığı bir çıkış kısmı (temel durum) bulunmalıdır. Faktöriyelde "n sıfırsa 1 döndür", $x^n$ örneğinde "n 1'e eşitse kendini çağırma" bu kısımdır.
- Özyineleme bağıntısı $T(n)$ ve parçaları
  - $T(n) = 1 + T(n-1)$ gibi bir yazımda ilk terim fonksiyonun kendini çağırmayan kısmındaki işi, ikinci terim özyinelemeli çağrının maliyetini gösterir (ekrandan, 00:30:00).
  - İlk terim sabit olmak zorunda değildir ($n$, $n^2$ olabilir). Özyinelemeli kısım da farklı olabilir: $2T(n-1)$, $T(n/2)$, $2T(n/4)$ gibi.
- Özyineleme ağacı (recursion tree) yöntemi
  - Özyinelemesiz algoritmalarda en içteki döngüden kaç kez geçildiği sayılarak karmaşıklık bulunur. Özyinelemeli yapılarda bu yapılamaz; bunun yerine özyineleme ağacı çıkarılır.
  - Ağaç, içinde hiç $T$ kalmayana kadar açılır. Sonra üç şey bulunur: ağacın yüksekliği $h$, her seviyedeki işlerin toplamı ve bu toplamların oluşturduğu seri.
  - $n$ her adımda 1 azalıyorsa $h = n$; her adımda $k$'ya bölünüyorsa $h = \log_k n$.
- Derste çözülen bağıntılar (ekrandan)
  - $T(n) = 1 + T(n-1)$ (faktöriyel): her seviyede 1, $h = n$, sonuç $O(n)$.
  - $T(n) = n + 2T(n/4)$: seviye toplamları $n, n/2, n/4, \dots$; $h = \log_4 n$; sonuç $2n - \sqrt{n} = O(n)$.
  - $T(n) = 8T(n/2) + n$: seviye toplamları $n, 4n, 16n, 64n, \dots$; $h = \log_2 n$; sonuç $\frac{4n^3 - n}{3} = O(n^3)$.
  - $T(n) = n^2 + 8T(n/2)$: seviye toplamları $n^2, 2n^2, 4n^2, \dots$; sonuç $2n^3 - n^2 = O(n^3)$.
  - $T(n) = 4T(n/3) + 1$: seviye toplamları $1, 4, 16, 64, \dots$; $h = \log_3 n$; sonuç $\frac{4n^{\log_3 4} - 1}{3} = O(n^{\log_3 4})$.
  - $T(n) = 9T(n/3) + 1$: sonuç $\frac{9n^2 - 1}{8} = O(n^2)$.
  - $T(n) = 4T(n/3) + n$: seviye toplamları $n, \frac{4n}{3}, \frac{16n}{9}, \dots$; sonuç kabaca $O(n^{\log_3 4})$.
  - $T(n) = 2T(n-1) + 1$: seviye toplamları $1, 2, 4, 8, \dots$; $h = n$; sonuç $2^{n+1} - 1 = O(2^n)$.
  - $T(n) = T(n-1) + T(n-2) + 1$: dengesiz ağaç; sonuç $O\left(\left(\frac{1+\sqrt{5}}{2}\right)^n\right) \approx O(1.618^n)$.
- Big O gösterimine kısa giriş
  - Bir ifadenin karmaşıklığı, $n$'in en yüksek dereceli terimiyle yazılır, sabit katsayılar atılır: $7n^2 - 3n$ için $O(n^2)$, $2n - \sqrt{n}$ için $O(n)$ (ekrandan, 01:00:00).
- Fibonacci sayılarının karmaşıklığı
  - Özyinelemeli tanım $f(n) = f(n-1) + f(n-2)$ ile hesap yaklaşık $1.618^n$ adım sürer; altın oran $\frac{1+\sqrt{5}}{2} \approx 1.618$ buradan gelir.
  - Özyinelemesiz yöntem (önceki iki sayıyı toplayarak ilerlemek) $O(n)$'dir. Özyinelemeli çözüm bundan çok daha kötüdür.
- Fibonacci'yi $O(\log n)$ ile hesaplama
  - $F = \begin{bmatrix} 1 & 1 \\ 1 & 0 \end{bmatrix}$ matrisinin kuvvetleri Fibonacci sayılarını içerir: $F^n = \begin{bmatrix} fib(n+1) & fib(n) \\ fib(n) & fib(n-1) \end{bmatrix}$ (ekrandan, 02:20:00).
  - $2 \times 2$ matris çarpımının işlem sayısı $n$'e bağlı değildir, sabittir. Bu yüzden daha önce sayılar için yazılan $x^n$'i $\log_2 n$ adımda hesaplayan üs alma fonksiyonu matrise uyarlanırsa $n$. Fibonacci sayısı $O(\log_2 n)$ ile bulunur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kritik adım ağacı kurup seriyi yakalamaktır
  - Ağacı adım adım açıp her seviyedeki toplamı ve yüksekliği görmek asıl iştir. Bundan sonrası (seri toplamı, logaritma dönüşümleri) "tamamen matematik"tir.
- Alt düğümün parametresi doğru hesaplanmalı
  - $T(n/4)$ açılırken yeni "n" artık $n/4$'tür; bu yüzden ondan $n/4$ iş ve iki tane $T(n/16)$ çıkar. $n^2$ içeren bağıntıda $T(n/2)$ açılırken iş $(n/2)^2$ olur. Hoca bunu "en tricky kısım" olarak gösterdi.
- Özyineleme ağacı her yapıya uygulanır
  - Bazı yapılar için ağacı kurmadan sonucu veren kısa yol (hocanın deyişiyle "master kuralı") vardır ve ileride algoritma analizi dersinde görülecektir. Ancak o kural her yapıya uygulanamaz; özyineleme ağacıyla çözüm her yapıda çalışır.
- $n-1$ ile küçülme karmaşıklığı çok artırır
  - $n/k$ ile küçülen yapılarda yükseklik $\log_k n$ iken $n-1$ ile küçülende yükseklik $n$'dir; $2T(n-1)+1$ bu yüzden $O(2^n)$ olur.
- Algoritmalar koda dökülerek denenmeli
  - Derste geliştirilen algoritmaların kodlanıp gerçekten çalıştığının ve iddia edildiği kadar hızlı olduğunun bizzat gözlenmesi gerektiği vurgulandı. Matrisle Fibonacci hesabının kodlanıp 1 milyonuncu Fibonacci sayısında standart yöntemle karşılaştırılması önerildi.
- Bağlantılı bileşen etiketleme kodu
  - Dersin kod örnekleri arasındaki Connected Component Labeling kodunun (bir matristeki birbirine bağlı bileşenleri ve sayılarını bulan özyinelemeli kod) incelenmesi önerildi.

## Kısa Tekrar Notları

- Özyinelemeli fonksiyon: kendini değişen parametreyle çağırır ve kendini çağırmayan bir çıkışı vardır. Aynı parametreyle kendini çağıran ya da çıkışı olmayan fonksiyon yığını taşırır.
- $T(n) = (\text{çağırmayan kısmın işi}) + (\text{özyinelemeli çağrıların maliyeti})$.
- Özyineleme ağacı: $T$ kalmayana kadar aç, $h$'yi bul, seviye toplamlarını bul, seriyi topla.
- $n \to n-1$: $h = n$. $n \to n/k$: $h = \log_k n$.
- Geometrik seri: $\sum_{i=0}^{h} a^i = \frac{a^{h+1} - 1}{a - 1}$.
- Logaritma dönüşümü: $a^{\log_b n} = n^{\log_b a}$ (örneğin $4^{\log_2 n} = n^2$, $2^{-\log_4 n} = n^{-1/2}$).
- Sonuçlar: $n + 2T(n/4) \to O(n)$; $8T(n/2)+n \to O(n^3)$; $n^2 + 8T(n/2) \to O(n^3)$; $4T(n/3)+1 \to O(n^{\log_3 4})$; $9T(n/3)+1 \to O(n^2)$; $2T(n-1)+1 \to O(2^n)$; $T(n-1)+T(n-2)+1 \to O(1.618^n)$.
- Big O: en yüksek dereceli terim kalır, sabitler atılır.
- Fibonacci: özyinelemeli $O(1.618^n)$, döngüyle $O(n)$, matris kuvveti ve hızlı üs almayla $O(\log n)$.

## Detaylı Açıklamalar

Ders, sınavdan önce başlanan özyinelemeli fonksiyonların analizine devam etti. Hoca önce özyinelemeli fonksiyonun iki parçasını hatırlattı. Birinci parça fonksiyonun kendini çağırmasıdır. Bu çağrı aynı parametreyle yapılırsa, örneğin `f(5)` içinden yine `f(5)` çağrılırsa, her çağrı fonksiyonun başına döner, hiçbir zaman bir sonraki satıra inilemez ve sonsuz sayıda çağrı yığında birikerek stack overflow hatasına yol açar. Bu yüzden çağrı farklı bir parametreyle, büyüyen ya da küçülen bir değerle yapılmalıdır. İkinci parça fonksiyonun kendini çağırmadığı çıkıştır. Koşulsuz olarak sürekli kendini çağıran bir fonksiyon da yığını taşırır. Faktöriyelde "sıfırdan farklıysa kendini çağır", $x^n$ örneğinde "n 1 ise kendini çağırma" koşulu bu çıkışı sağlıyordu.

Bu iki parça $T(n)$ bağıntısında ayrı ayrı görülür. $T(n) = 1 + T(n-1)$ yazımında 1, kendini çağırmayan kısımda yapılan işi; $T(n-1)$, kendini çağıran kısmın maliyetini gösterir. Aynı bağıntı ağaç biçiminde kökte 1, altında $T(n-1)$ olarak çizilir. İlk terim $n$ ya da $n^2$ olabilir; özyinelemeli kısım $2T(n-1)$ (iki dal), $T(n/2)$ gibi farklı biçimler alabilir (ekrandan, 00:30:00).

Faktöriyel için bağıntı $T(n) = 1 + T(n-1)$'dir: fonksiyon ya sabit bir değer döndürür ya da bir kez $n-1$ ile kendini çağırır. Ağaç açıldıkça $1, 1, 1, \dots$ diye giden ve tek dal hâlinde inen bir zincir oluşur. Her adımda $n$ bir azaldığı için yükseklik $h = n$'dir, her seviyede bir tane 1 vardır; toplam $n$, yani $O(n)$ olur (ekrandan, 00:40:00).

$T(n) = n + 2T(n/4)$ örneğinde kökte $n$ iş vardır ve fonksiyon kendini iki kez $n/4$ ile çağırır. Burada kritik nokta şudur: $T(n/4)$ açılırken yeni parametre $n/4$ olduğu için düğümde $n/4$ iş yapılır ve iki tane $T(n/16)$ çıkar; $T(n/16)$ da $n/16 + 2T(n/64)$ olur (ekrandan, 00:40:00). Seviye toplamları $n$, $n/4 + n/4 = n/2$, $4 \cdot n/16 = n/4$, $n/8, \dots$ olur. Her adımda $n$ dörde bölündüğü için yükseklik $\log_4 n$'dir. Hesap şöyle ilerler (ekrandan, 01:00:00):

$$T(n) = n\sum_{i=0}^{\log_4 n}\left(\frac{1}{2}\right)^i = n\cdot\frac{1-\left(\frac{1}{2}\right)^{\log_4 n+1}}{1-\frac{1}{2}} = 2n\left(1-\frac{2^{-\log_4 n}}{2}\right) = 2n\left(1-\frac{n^{-1/2}}{2}\right) = 2n - \sqrt{n} = O(n)$$

Burada $2^{-\log_4 n} = n^{-\log_4 2} = n^{-1/2}$ dönüşümü kullanıldı. Hoca ara adımlardan birinde üssü yanlış yazdı; bir öğrencinin uyarısıyla düzeltildi ve sonuç $2n - \sqrt{n}$ olarak kaldı.

$T(n) = 8T(n/2) + n$ örneğinde her düğüm sekiz çocuğa ayrılır. Seviye toplamları $n$, $8\cdot\frac{n}{2} = 4n$, $64\cdot\frac{n}{4} = 16n$, $512\cdot\frac{n}{8} = 64n$ olur; yükseklik $\log_2 n$'dir (ekrandan, 01:25:00):

$$T(n) = n\sum_{i=0}^{\log_2 n}4^i = n\cdot\frac{4^{\log_2 n+1}-1}{4-1} = \frac{n}{3}\left(4\cdot n^2 - 1\right) = \frac{4n^3 - n}{3} = O(n^3)$$

Aynı yapıda kök işi $n^2$ olursa ($T(n) = n^2 + 8T(n/2)$) yükseklik değişmez, ama seviye toplamları $n^2$, $8\left(\frac{n}{2}\right)^2 = 2n^2$, $64\left(\frac{n}{4}\right)^2 = 4n^2$, $512\left(\frac{n}{8}\right)^2 = 8n^2$ olur. Toplam $n^2\sum_{i=0}^{\log_2 n}2^i = n^2(2n-1) = 2n^3 - n^2 = O(n^3)$ çıkar (ekrandan, 01:35:00).

- **Ders sonrası not:** Hoca bu örnekte seviye toplamlarını sözlü ve tahtada $n^2 + 2n^2 + 8n^2 + 16n^2 + \dots$ diye yazdı (ekrandan, 01:35:00); doğrusu $n^2 + 2n^2 + 4n^2 + 8n^2 + \dots$'dir. Seri toplamı $\sum 2^i$ ile doğru kurulduğu için sonuç değişmez.

$T(n) = 4T(n/3) + 1$'de her seviyedeki düğümlerde 1 iş vardır; düğüm sayıları $1, 4, 16, 64, \dots$ olur ve $h = \log_3 n$'dir. Sonuç $\frac{4^{\log_3 n+1}-1}{3} = \frac{4n^{\log_3 4}-1}{3} = O(n^{\log_3 4})$ olur; daha fazla sadeleşmez (ekrandan, 01:40:00). Aynı yapı $9T(n/3)+1$ olursa $\sum_{i=0}^{\log_3 n}9^i = \frac{9n^2-1}{8} = O(n^2)$ bulunur. $T(n) = 4T(n/3) + n$'de seviye toplamları $n, \frac{4n}{3}, \frac{16n}{9}, \frac{64n}{27}, \dots$ yani $n\sum_{i=0}^{\log_3 n}\left(\frac{4}{3}\right)^i$ olur ve sonuç kabaca $n^{\log_3 4}$ mertebesindedir (ekrandan, 01:50:00).

$T(n) = 2T(n-1) + 1$'de iki dal da yalnız 1 azaldığı için ağaç yüksekliği $n$'dir; seviye toplamları $1, 2, 4, 8, \dots$ olur ve $\sum_{i=0}^{n}2^i = 2^{n+1}-1 = O(2^n)$ bulunur. Hoca, $n^2$ ya da $n^4$ gibi polinomlarla karşılaştırıldığında $2^n$'in çok büyük bir karmaşıklık olduğunu vurguladı. $T(n) = T(n-1) + T(n-2) + 1$'de ise bir dal hızlı ($n-2$), bir dal yavaş ($n-1$) küçülür; bazı dallar yaklaşık $n/2$ derinlikte, bazıları $n$ derinlikte biter, ağaç dengesizdir. Bu yüzden karmaşıklık $2^n$'den küçüktür ve $\left(\frac{1+\sqrt{5}}{2}\right)^n \approx 1.618^n$ olur (ekrandan, 01:55:00).

Bu son bağıntı, $f(n) = f(n-1) + f(n-2)$ ile tanımlanan Fibonacci sayısını özyinelemeli hesaplamanın karmaşıklığıdır. Oysa sayıları $1, 1, 2, 3, 5, 8, 13, \dots$ diye önceki ikisini toplayarak hesaplamak $O(n)$ sürer (ekrandan, 02:00:00). Hoca sonra şu soruyu sordu: $n$. Fibonacci sayısı $O(n)$'den düşük karmaşıklıkla hesaplanabilir mi? Her sayı önceki ikisine bağlı olduğundan bu ilk bakışta mümkün görünmez, ama cevap evettir. $F = \begin{bmatrix}1&1\\1&0\end{bmatrix}$ matrisinin kuvvetleri $F^2 = \begin{bmatrix}2&1\\1&1\end{bmatrix}$, $F^3 = \begin{bmatrix}3&2\\2&1\end{bmatrix}$, $F^4 = \begin{bmatrix}5&3\\3&2\end{bmatrix}$, $F^5 = \begin{bmatrix}8&5\\5&3\end{bmatrix}$ olur ve $F^n$'in köşegen dışı elemanı $n$. Fibonacci sayısıdır (ekrandan, 02:20:00). Matris hep $2\times2$ olduğundan bir çarpımın işlem sayısı sabittir. Daha önce yazılan, $x^n$'i $\log_2 n$ adımda hesaplayan üs alma fonksiyonu matrise uyarlanırsa $F^n$ ve dolayısıyla $n$. Fibonacci sayısı $O(\log_2 n)$ ile bulunur. Hocanın örneğiyle 1000. sayı yaklaşık 10, 4000. sayı yaklaşık 12, 1 milyonuncu sayı yaklaşık 20 adımda (artı çarpmalardan gelen sabit iş) elde edilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
