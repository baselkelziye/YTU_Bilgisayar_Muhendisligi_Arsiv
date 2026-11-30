# Ders 10 Çalışma Özeti

## Genel Konular

- Algoritma analizine giriş: döngü sayısını toplam notasyonuyla bulmak
  - Derste her algoritma akış diyagramı olarak çizildi; amaç, programı çalıştırmadan, sonunda yazdırılan T değişkeninin değerini (yani en içteki işlemden kaç kez geçildiğini) N'e bağlı olarak bulmaktı.
  - Her `for` döngüsü bir toplam ($\sum$) sembolüne, en içteki `T = T + ...` satırının sağındaki ifade de toplamın içine yazılır.
- Tek döngüde temel toplamlar
  - `T = 0`, i = 1..N, `T = T + 1` için $T = \sum_{i=1}^{N} 1 = 1 \cdot N = N$ (ekrandan, 00:15:00).
  - `T = T + i` için $T = \sum_{i=1}^{N} i = 1 + 2 + \dots + N = \frac{N(N+1)}{2}$ (ekrandan, 00:20:00).
  - `T = T + 2` için $T = \sum_{i=1}^{N} 2 = 2N$ (ekrandan, 00:20:00).
  - `T = T + T`: T sıfırdan başlarsa sonuç hep 0'dır; T = 1'den başlarsa her adımda T iki katına çıkar ve $T = \prod_{i=1}^{N} 2 = 2^N$ olur (ekrandan, 00:25:00). Çarpım için $\prod$ (pi) sembolü kullanılır.
- İç içe iki döngü
  - i = 1..N, j = 1..N·N, `T = T + 1`: $T = \sum_{i=1}^{N}\sum_{j=1}^{N^2} 1 = \sum_{i=1}^{N} N^2 = N^3$ (ekrandan, 00:35:00).
  - `T = T + i`: i iç toplamın değişkeni olmadığı için dışarı çekilir: $T = \sum_{i=1}^{N} i \cdot N^2 = N^2 \cdot \frac{N(N+1)}{2}$; sonuç 4. derecedendir (ekrandan, 00:35:00).
  - `T = T + j`: j iç toplamın değişkeni olduğu için dışarı çekilemez; $\sum_{j=1}^{N^2} j = \frac{N^2(N^2+1)}{2}$ ve $T = N \cdot \frac{N^2(N^2+1)}{2}$, yani 5. derecedendir.
- İç döngü sınırı dış değişkene bağlı olduğunda (j = 1..i·i)
  - `T = T + 1`: $T = \sum_{i=1}^{N} i^2 = \frac{N(N+1)(2N+1)}{6}$ (ekrandan, 01:05:00).
  - `T = T + i`: $T = \sum_{i=1}^{N} i \cdot i^2 = \sum_{i=1}^{N} i^3 = \left(\frac{N(N+1)}{2}\right)^2$ (ekrandan, 01:05:00).
  - `T = T + j`: $T = \sum_{i=1}^{N} \frac{i^2(i^2+1)}{2} = \frac{1}{2}\left(\sum i^4 + \sum i^2\right)$ (ekrandan, 01:10:00). $\sum_{i=1}^{N} i^4 = \frac{N^5}{5} + \frac{N^4}{2} + \frac{N^3}{3} - \frac{N}{30}$.
- `while` döngüsünde katlanarak artan sayaç
  - `T = 0, i = 1`; i ≤ N olduğu sürece `T = T + 1`, `i = i * 2` (ekrandan, 01:15:00). i her adımda iki katına çıktığı için döngü $\log_2 N$ ile ilgilidir: $T = \sum_{i=0}^{\log_2 N} 1 = \log_2 N + 1$ (ekrandan, 01:25:00).
  - N ikinin kuvveti değilse logaritma aşağı yuvarlanır: $\lfloor \log_2 48 \rfloor = 5$, $\lfloor \log_2 63 \rfloor = 5$, $\log_2 64 = 6$ (ekrandan, 01:25:00).
  - `T = T + i` yapılırsa toplanan değerler 1, 2, 4, 8, ... olur: $T = \sum_{i=0}^{\log_2 N} 2^i$ (ekrandan, 01:35:00). Bu $\sum i$ değildir, çünkü i birer birer artmaz.
- Geometrik seri formülünün çıkarılması
  - $T = \sum_{i=0}^{N} A^i = A^0 + A^1 + \dots + A^N$ yazılır, 1 sola atılır, sağ taraf A parantezine alınır; parantez içi $T - A^N$'e eşittir. Buradan $T - 1 = A(T - A^N)$ ve $T = \frac{A^{N+1} - 1}{A - 1}$ çıkar (ekrandan, 01:40:00).
  - A = 2 ve üst sınır $\log_2 N$ konunca $T = 2^{\log_2 N + 1} - 1 = 2N - 1$ bulunur.
- Koşullu sayma: `j mod i == 0`
  - i = 1..N, j = 1..i·i, `j mod i == 0` ise `T = T + 1` (ekrandan, 01:45:00). 1..i² arasında i'ye tam bölünen i tane sayı vardır; $T = \sum_{i=1}^{N} i = \frac{N(N+1)}{2}$ (ekrandan, 01:55:00).
  - Koşul `!= 0` olursa T artar: $T = \sum_{i=1}^{N} (i^2 - i)$ (ekrandan, 01:55:00).
- Sınırı önceden hesaplanan döngüler
  - Önce i = 1..N için `K = K * 2` (K = 1'den) çalışır, dolayısıyla $K = 2^N$ (ekrandan, 02:10:00). Sonra i = 1..N, j = 1..K, `T = T + 1`: $T = N \cdot 2^N$; `T = T + i` ile $T = 2^N \cdot \frac{N(N+1)}{2}$ (ekrandan, 02:15:00).
  - İç döngü `while (J < K) { T = T + 1; J = J * 2; }` olursa iç döngü $\log_2 K = \log_2 2^N = N$ kez döner ve $T = N \cdot N = N^2$ olur (ekrandan, 02:20:00).
- Üç iç içe döngü
  - Sınırları N, M ve P olan üç iç içe döngüde `T = T + 1` için $T = \sum_{i=1}^{N}\sum_{j=1}^{M}\sum_{k=1}^{P} 1 = N \cdot M \cdot P$; aynı notasyon kaç döngü olursa olsun uygulanır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Toplamın içinden dışarı çekme kuralı
  - Toplamın içindeki ifade o toplamın değişkenine bağlı değilse (örneğin iç toplamda i), sabit gibi dışarı çekilebilir. İfade o toplamın kendi değişkeniyse (iç toplamda j) dışarı çekilemez; o zaman bilinen toplam formülü (örneğin $\frac{n(n+1)}{2}$) kullanılır.
- "Birlerin toplamı" ile "sayıların toplamı" farkı
  - $\sum_{j=1}^{N^2} 1 = N^2$ ama $\sum_{j=1}^{N^2} j = \frac{N^2(N^2+1)}{2}$. Derste bu iki ifadenin karıştırılmaması ayrıca soruldu.
- Sonucun derecesiyle kontrol
  - `T = T + i` örneğinde sonuç 4. dereceden olmalıdır; 5. dereceden sonuç bulan biri bir yerde hata yapmıştır. Derece, sonucun doğruluğu için hızlı bir sağlamadır.
- Formülün nereden geldiğini bilmek
  - Geometrik seri çıkarımında asıl püf nokta, T'nin kendisini başka bir biçimde yazıp yeniden kendi içinde kullanmaktır. Formülleri ezberlemek yerine çıkarımını bilmek analiz yapmayı kolaylaştırır.
  - Matematiksel analiz ile bilgisayarın birlikte kullanılması çok güçlü bir ikilidir.
- Katlanarak artan sayaçta logaritma
  - Sayaç her adımda ikiyle çarpılıyorsa döngü sayısı $\log_2 N$ mertebesindedir; tam değer için başlangıç değerine bakılıp ±1 farkı kontrol edilmelidir.

## Kısa Tekrar Notları

- Her döngü bir $\sum$, döngü içi işlem toplamın içine yazılır.
- $\sum_{i=1}^{N} 1 = N$, $\sum_{i=1}^{N} i = \frac{N(N+1)}{2}$, $\sum i^2 = \frac{N(N+1)(2N+1)}{6}$, $\sum i^3 = \left(\frac{N(N+1)}{2}\right)^2$.
- Toplamın değişkenine bağlı olmayan çarpan dışarı çekilir.
- `T = T + T` (T = 1'den) → $2^N$; çarpım $\prod$ ile gösterilir.
- `i = i * 2` ile i ≤ N döngüsü $\lfloor \log_2 N \rfloor + 1$ kez döner.
- $\sum_{i=0}^{N} A^i = \frac{A^{N+1} - 1}{A - 1}$; $\sum_{i=0}^{\log_2 N} 2^i = 2N - 1$.
- j = 1..i² aralığında i'nin katı i tanedir → `j mod i == 0` sayımı $\frac{N(N+1)}{2}$.
- K = 2^N iken J'yi ikiyle çarpan döngü N kez döner → $N^2$.
- Üç iç içe döngü: $N \cdot M \cdot P$.

## Detaylı Açıklamalar

- Derste kullanılan yöntem
  - Ders Zoom üzerinden beyaz tahta paylaşılarak işlendi. Her örnekte önce N kullanıcıdan okunur, T sıfırlanır, döngüler kurulur ve sonunda T yazdırılır. T'nin son değeri, en içteki noktadan kaç kez geçildiğini (ya da ne kadar toplandığını) gösterdiği için algoritmanın karmaşıklığı hakkında doğrudan bilgi verir.
  - `for` döngüsü bir toplam sembolü gibi okunur: başlangıç değeri alt sınır, bitiş değeri üst sınırdır. İç içe döngüler iç içe toplamlara dönüşür. Sonra iç toplamdan başlanarak sadeleştirme yapılır.
- İç içe toplamlarda sadeleştirme
  - i = 1..N, j = 1..N² ve `T = T + i` örneğinde iç toplam $\sum_{j=1}^{N^2} i$'dir. i, j'ye bağlı olmadığı için $i \cdot \sum_{j=1}^{N^2} 1 = i \cdot N^2$ yazılır. Ardından $N^2$ de dış toplamın değişkeni olmadığından dışarı çıkar ve $N^2 \sum_{i=1}^{N} i = N^2 \cdot \frac{N(N+1)}{2}$ elde edilir.
  - Aynı döngüde `T = T + j` olursa iç toplam 1'den N²'ye kadar sayıların toplamıdır: $\frac{N^2(N^2+1)}{2}$. Bu ifade i içermediği için dış toplamdan çıkar; dış toplam $\sum_{i=1}^{N} 1 = N$ kalır ve sonuç $N \cdot \frac{N^2(N^2+1)}{2}$ olur.
- Logaritmik döngü
  - i = 1, 2, 4, 8, ... değerlerini alır ve N'i geçince döngü biter. N = 32 için i = 1, 2, 4, 8, 16, 32 değerlerinde içeri girilir; 6 kez, yani $\log_2 32 + 1$. Bir öğrencinin "+2 olmaz mı?" sorusu bu sayma ile +1 olarak netleştirildi.
  - Toplamı i = 0'dan $\log_2 N$'e ya da i = 1'den $\log_2 N + 1$'e kadar yazmak aynı sonucu verir.
- `T = T + i` ile logaritmik döngü
  - Bir öğrenci sonucu $\sum i$ diye yazmayı önerdi; ancak i birer birer artmadığından bu yanlıştır. Toplanan değerler $2^0, 2^1, \dots, 2^{\log_2 N}$'dir. Genel geometrik seri formülü A = 2 ve üst sınır $\log_2 N$ ile uygulanır: $\frac{2^{\log_2 N + 1} - 1}{2 - 1} = 2 \cdot 2^{\log_2 N} - 1 = 2N - 1$. Burada $2^{\log_2 N} = N^{\log_2 2} = N$ özdeşliği kullanıldı.
  - $\sum i \cdot A^i$ gibi bir toplamın nasıl bulunacağı derste öğrencilere bırakıldı.
- Koşullu sayımda tablo yöntemi
  - `j mod i == 0` örneği tabloyla incelendi: N = 1'de i = 1 için j = 1 → T = 1; N = 2'de i = 2 için j = 1..4 arasında 2 ve 4 sayılır → T = 1 + 2 = 3; N = 3'te i = 3 için j = 1..9 arasında 3, 6, 9 sayılır → T = 1 + 2 + 3 = 6 (ekrandan, 01:55:00). Genelleme $\frac{N(N+1)}{2}$'dir.
  - Koşul tersine çevrilirse her i için i² değerden i'ye tam bölünmeyen $i^2 - i$ tanesi sayılır.
- Sınırı önceden hesaplanan döngü
  - K = 1'den başlayıp N kez ikiyle çarpılınca $K = 2^N$ olur (N = 1 → 2, N = 3 → 8; ekrandan, 02:10:00). İç döngü 1'den K'ya giderse sonuç $N \cdot 2^N$'dir. İç döngü J'yi ikiyle çarparak K'ya kadar giderse iç döngü sayısı $\log_2 2^N = N$'e iner ve toplam $N^2$ olur. Derste öğrenci cevaplarında $N^2 + N$ gibi sonuçlar da yazıldı; J = 1 ile başlayıp J < K koşuluyla J = 1, 2, ..., $2^{N-1}$ değerleri sayıldığından doğru sonuç $N^2$'dir.
  - Bu dönüşümün `T = T + j` hâli derste öğrencilere bırakıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
