# Ders 10 Çalışma Özeti

## Genel Konular

- Özyineleme ağacı (recursion tree) ile yineleme bağıntısı çözümü
  - Özyinelemeli bir algoritmanın çalışma süresi $T(n)$, kendisini içeren bir bağıntı olarak yazılır; amaç $T$'yi içermeyen kapalı bir ifadeye ulaşmaktır.
  - Bağıntı adım adım açılarak bir ağaç çizilir. Her düğüm o çağrıda yapılan işi, her seviyenin toplamı o seviyedeki işlem sayısını verir.
  - Yapraklar 1'e inene kadar ağaç büyür. Ağacın yüksekliği $h$, problemin her adımda kaça bölündüğüne (ya da kaç azaldığına) bağlıdır: $n/b$ için $h = \log_b n$, $n-1$ için $h = n$.
  - Seviye toplamları bir geometrik seri oluşturur. Seri $\sum_{i=0}^{h} r^i = \dfrac{r^{h+1}-1}{r-1}$ formülüyle kapatılır ve en yüksek mertebeli terim Büyük O karmaşıklığını verir.
- Derste çözülen bağıntılar (tahtadan)
  - $T(n)=2T(n/4)+n$: seviyeler $n, n/2, n/4, \dots$; $h=\log_4 n$; $T(n)=2n-\sqrt{n}$, yani $O(n)$.
  - $T(n)=8T(n/2)+n$: seviyeler $n, 4n, 16n, \dots$; $h=\log_2 n$; $T(n)=\frac{4n^3-n}{3}$, yani $O(n^3)$.
  - $T(n)=8T(n/2)+n^2$: seviyeler $n^2, 2n^2, 4n^2, \dots$; $T(n)=n^2(2n-1)$, yani $O(n^3)$.
  - $T(n)=8T(n/2)+1$: seviyeler $1, 8, 64, \dots$; $T(n)=\frac{8n^3-1}{7}$, yani $O(n^3)$.
  - $T(n)=4T(n/3)+1$: seviyeler $1, 4, 16, \dots$; $h=\log_3 n$; $T(n)=\frac{4n^{\log_3 4}-1}{3}$, yani $O(n^{\log_3 4})$.
  - $T(n)=9T(n/3)+1$: seviyeler $1, 9, 81, \dots$; $T(n)=\frac{9n^2-1}{8}$, yani $O(n^2)$.
  - $T(n)=4T(n/3)+n$: seviyeler $n, \frac{4}{3}n, \frac{16}{9}n, \dots$; $T(n)=4n^{\log_3 4}-3n$, yani $O(n^{\log_3 4})$.
  - $T(n)=2T(n-1)+1$: seviyeler $1, 2, 4, \dots$; $h=n$; $T(n)=2^{n+1}-1$, yani $O(2^n)$.
- Fibonacci'nin karmaşıklığı
  - Özyinelemeli Fibonacci $T(n)=T(n-1)+T(n-2)+1$ bağıntısını verir. Ağacın dalları farklı derinliklerde 1'e ulaşır; bu ağaç $2T(n-1)+1$ ağacının budanmış hâlidir.
  - Sonuç (analizi yapılmadan verildi): $O\left(\left(\frac{1+\sqrt5}{2}\right)^n\right) \approx O(1.618^n)$; taban altın orandır.
  - Dizi ile ya da diziyle olmadan döngülü hesap $O(n)$'dir; özyinelemeli sürüm çok daha kötüdür.
- Fibonacci'yi $O(\log n)$'de bulmak: matris üssü
  - $F=\begin{pmatrix}1&1\\1&0\end{pmatrix}$ matrisinin kuvvetleri Fibonacci sayılarını içerir: $F^n=\begin{pmatrix}fib(n+1)&fib(n)\\fib(n)&fib(n-1)\end{pmatrix}$ (ekrandan, 01:45:00).
  - Bir sayının $n$. kuvveti $O(\log_2 n)$ çarpımla bulunabiliyordu. 2×2 matris çarpımı sabit sayıda işlem gerektirdiği için aynı yöntem $F^n$'e uygulanır ve $n$. Fibonacci sayısı $O(\log_2 n)$'de bulunur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Formül ezberlemek yerine ağacı adım adım açmak
  - Bir öğrenci geometrik seri formülünü doğrudan önerdiğinde hoca, ezberin zor olabileceğini, önceki haftadaki gibi adım adım çözmeyi istedi.
- Seviye toplamını doğru hesaplamak
  - $8T(n/2)+n$ örneğinde ikinci seviye önce yanlış ($n/4$) yazıldı, sonra düzeltildi: 8 tane $n/2$ toplamı $4n$'dir. Düğüm değeri ile seviye toplamı karıştırılmamalı.
  - $8T(n/2)+n^2$'de $O(n^6)$ bulanların hatası serinin üst sınırını yanlış almaktı. Yükseklik $n$'nin kaça bölündüğüne göre belirlenir: $\log_2 n$.
- Yükseklik bölme oranına bağlıdır
  - $2T(n/4)+n$'de seviye toplamları yarıya inse de düğüm değeri her adımda dörde bölünür; bu yüzden $h=\log_4 n$'dir.
  - Bölme yerine 1 azaltma ($n-1$) varsa yükseklik $n$ olur ve karmaşıklık üstel çıkar.
- Kodu yazıp kendin deneyimlemek
  - Özyinelemeli, döngülü ve matris üssü ile Fibonacci yazılmalı ve büyük $n$ için (100., 1000. sayı) çalıştırılıp karşılaştırılmalı. Özyinelemeli sürüm büyük $n$'de yığını taşırabilir; program derlenir ama çalışırken çöker.
  - Çok hızlı algoritmaları karşılaştırmak için işlem bin ya da on bin kez tekrarlatılarak ölçülebilir süre farkı elde edilir.

## Kısa Tekrar Notları

- Özyineleme ağacı: kök = o çağrıdaki iş, çocuklar = alt çağrılar; seviye toplamlarını topla.
- $T(n)=aT(n/b)+f(n)$: $i$. seviyede $a^i$ düğüm, her biri $f(n/b^i)$; $h=\log_b n$.
- Geometrik seri: $\sum_{i=0}^{h} r^i=\frac{r^{h+1}-1}{r-1}$.
- Yararlı eşitlik: $a^{\log_b n}=n^{\log_b a}$ (örn. $8^{\log_2 n}=n^3$, $4^{\log_3 n}=n^{\log_3 4}$).
- Seviye toplamları azalıyorsa kök baskındır ($2T(n/4)+n \to O(n)$); artıyorsa yapraklar baskındır ($8T(n/2)+n \to O(n^3)$).
- $2T(n-1)+1 \to O(2^n)$; özyinelemeli Fibonacci $\to O(1.618^n)$; döngülü Fibonacci $\to O(n)$; matris üssü $\to O(\log n)$.

## Detaylı Açıklamalar

- **Ağacı kurma.** $T(n)=2T(n/4)+n$ için kökte $n$ yazılır, altına iki tane $T(n/4)$ gelir (ekrandan, 00:05:00). İkinci adımda her $T(n/4)$ açılır: düğüm değeri $n/4$, altında iki tane $T(n/16)$. Seviye toplamları $1\cdot n$, $2\cdot\frac{n}{4}=\frac{n}{2}$, $4\cdot\frac{n}{16}=\frac{n}{4}$, $8\cdot\frac{n}{64}=\frac{n}{8}$ olur (ekrandan, 00:10:00). Düğüm değeri her adımda dörde bölündüğü için yükseklik $\log_4 n$'dir. Toplam $n\sum_{i=0}^{\log_4 n}(1/2)^i = 2n\left(1-(1/2)^{\log_4 n+1}\right)=2n-\sqrt{n}$. En yüksek mertebeli terim $n$ olduğundan $O(n)$.
- **Kök mü yaprak mı baskın?** $8T(n/2)+n$'de $i$. seviyede $8^i$ düğüm, her biri $n/2^i$; seviye toplamı $4^i n$. Toplam $n\cdot\frac{4^{\log_2 n+1}-1}{3}=\frac{n}{3}(4n^2-1)=\frac{4n^3}{3}-\frac{n}{3}$ (ekrandan, 00:25:00), yani $O(n^3)$. $f(n)$'yi $n^2$ yapmak sonucu değiştirmez: seviye toplamı $2^i n^2$, toplam $n^2(2n-1)$. $f(n)=1$ olduğunda da toplam $\frac{8\cdot 8^{\log_2 n}-1}{7}=\frac{8n^3-1}{7}$ çıkar (ekrandan, 00:45:00). Üç durumda da yaprak sayısı $8^{\log_2 n}=n^3$ baskındır.
- **Üç tabanlı bölme.** $4T(n/3)+1$'de toplam $\frac{4\cdot n^{\log_3 4}-1}{3}$ ve karmaşıklık $O(n^{\log_3 4})\approx O(n^{1.26})$ (ekrandan, 01:10:00). Çocuk sayısı 9 olunca $9^{\log_3 n}=n^2$ olur ve $O(n^2)$ bulunur. $4T(n/3)+n$'de seri oranı $4/3$'tür; $3n\left(\frac43\cdot\left(\frac43\right)^{\log_3 n}-1\right)=4n\left(\frac43\right)^{\log_3 n}-3n$ ve $\left(\frac43\right)^{\log_3 n}=n^{\log_3 4-1}$ olduğundan sonuç $4n^{\log_3 4}-3n$, yani $O(n^{\log_3 4})$ (ekrandan, 01:25:00).
- **Azaltarak özyineleme.** $2T(n-1)+1$'de seviye toplamları $1,2,4,8,\dots$ ve yükseklik $n$'dir; toplam $2^{n+1}-1$, yani $O(2^n)$ (ekrandan, 01:35:00).
- **Fibonacci matrisi.** $F^2=\begin{pmatrix}2&1\\1&1\end{pmatrix}$, $F^3=\begin{pmatrix}3&2\\2&1\end{pmatrix}$, $F^4=\begin{pmatrix}5&3\\3&2\end{pmatrix}$, $F^5=\begin{pmatrix}8&5\\5&3\end{pmatrix}$, $F^6=\begin{pmatrix}13&8\\8&5\end{pmatrix}$ (ekrandan, 01:45:00). Elemanlar 1, 1, 2, 3, 5, 8, 13 dizisinin ardışık terimleridir. Hızlı üs alma ile $F^n$, $O(\log n)$ matris çarpımıyla hesaplanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
