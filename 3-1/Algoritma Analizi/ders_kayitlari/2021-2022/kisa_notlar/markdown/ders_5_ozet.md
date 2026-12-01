# Ders 5 Çalışma Özeti

## Genel Konular

- Algoritma analizi dersinin amacı
  - Veri yapıları ve algoritmalar dersinde görülen yığın, kuyruk, ağaç, graf gibi yapılar ve bunlarla çözülen problemler bir üst seviyeye taşınır.
  - Hem geliştirilen algoritmaların matematiksel analizi (zamanı ve yeri ne kadar iyi kullandıkları) hem de hashing, dinamik programlama, backtracking, branch and bound gibi ileri algoritma türleri işlenir.
  - Ana kitap Levitin, "Introduction to the Design & Analysis of Algorithms"; yardımcı kitaplar Skiena, "The Algorithm Design Manual" ve Sedgewick'in "Algorithms" (4. baskı) kitabıdır (ekrandan, 00:05:00). Princeton'ın algoritma dersinin slaytları ve soruları da kaynak olarak önerildi.
- İyi bir algoritmanın özellikleri (ekrandan, 00:20:00)
  - Doğru (correct), verimli (efficient: zaman ve yer bakımından), kolay geliştirilebilir (easy to implement), basit (simple) ve genel amaçlı (general) olmalıdır.
  - Derste en çok üzerinde durulan özellik zaman ve yer verimliliğidir.
- Çalışma süresini ölçmek neden yeterli değil
  - Ölçülen süre algoritmadan başka birçok etkene bağlıdır: donanım (bellek, cache), yazılım (derleyici, garbage collector), sistem (işletim sistemi, ağ, çalışan diğer uygulamalar) (ekrandan, 00:25:00).
  - Ayrıca girdinin boyutu ($n$) ve durumu (ör. Quicksort'a tersten sıralı dizi verilmesi) süreyi değiştirir.
  - Sistemden bağımsız tek etken algoritmanın kendisidir. Bu yüzden karmaşıklık, girdi boyutu $n$'e bağlı adım sayısı olarak hesaplanır.
- Satır satır işlem sayma örneği (ekrandan, 00:35:00)
  - Kod: `int count=0, i, n; for(i=0; i<n; i++) if(a[i]==0) count++;`
  - Değişken tanımı 3, atama 2, küçüktür karşılaştırması $n+1$, eşitlik karşılaştırması $n$, dizi erişimi $n$, artırma $n$ ile $2n$ arası.
  - Toplam $4n+6$ (hiçbir eleman 0 değilse) ile $5n+6$ (hepsi 0 ise) arasıdır.
  - $4n+6$ ile $4n+8$ pratikte denktir; küçük sabit farkların önemi yoktur.
- Büyüme hızları tablosu (ekrandan, 00:40:00)
  - İşlem başına 1 ns varsayımıyla: $n=10$ için $\lg n$ 0.003 µs, $n$ 0.01 µs, $n\lg n$ 0.033 µs, $n^2$ 0.1 µs, $2^n$ 1 µs, $n!$ 3.66 ms.
  - $n=10^8$ için $\lg n$ 0.027 µs, $n$ 0.1 s, $n\lg n$ 2.66 s, $n^2$ 115.7 gün.
  - $n=100$ için $2^n$ yaklaşık $4\times10^{13}$ yıl sürer.
- Karmaşıklığı sadeleştirme (ekrandan, 00:45:00)
  - $4n^2+2n+9$: önce sabit terimler atılır ($4n^2+2n$), sonra katsayılar atılır ($n^2+n$), sonra en baskın terim alınır ($n^2$).
  - Bütün komutları saymak yerine en çok yapılan temel işlem (basic operation) bulunur ve onun kaç kez yapıldığı sayılır.
- Asimptotik notasyonlar
  - Big-O (asimptotik üst sınır): $0 \le f(n) \le c\,g(n)$, her $n \ge n_0 > 0$ ve $c>0$ için sağlanıyorsa $f(n) \in O(g(n))$ (ekrandan, 01:05:00).
  - Big-Omega (asimptotik alt sınır): $0 \le c\,g(n) \le f(n)$, her $n \ge n_0$ ve $c>0$ için sağlanıyorsa $f(n) \in \Omega(g(n))$ (ekrandan, 01:10:00).
  - Big-Theta (asimptotik sıkı sınır): $0 \le c_1 g(n) \le f(n) \le c_2 g(n)$, her $n \ge n_0$ için sağlanıyorsa $f(n) \in \Theta(g(n))$; yani $f$ hem $O(g)$ hem $\Omega(g)$ olmalıdır (ekrandan, 01:25:00).
- Notasyon örnekleri
  - $2n+10 \in O(n)$: $10 \le (c-2)n$; $n_0=1$, $c=12$ seçilir. Kontrol: $n=8$ için $96 \ge 26$, $n=2$ için $24 \ge 14$ (ekrandan, 01:05:00).
  - $2n+10 \in O(n^2)$ da doğrudur, ama gereğinden büyük bir üst sınır vermek anlamsızdır.
  - $5n^2 \in \Omega(n)$ doğrudur; $5n^2 \in \Omega(n^3)$ yanlıştır, çünkü $5 \ge c\,n$ büyüyen $n$ için sağlanamaz. $5n^2 \in \Omega(n^2)$ doğrudur ($c=4$).
  - $4n^2+2n \in \Theta(n^2)$: $c_1=4$, $c_2=6$, $n_0=1$ ile iki eşitsizlik de sağlanır. $\Theta(n^3)$ ve $\Theta(n)$ değildir.
- En iyi, en kötü ve ortalama durum
  - findMax: temel işlem `a[i] > max` karşılaştırmasıdır; $C(n)=\sum_{i=1}^{n-1}1=n-1$. En iyi, en kötü ve ortalama durum hepsi $n$ olduğu için $\Theta(n)$ denebilir (ekrandan, 01:40:00).
  - Sıralı arama (sequential search): en iyi durum 1, en kötü durum $n$.
  - Ortalama durum: başarılı arama olasılığı $p$, elemanın $i$. sırada olma olasılığı $p/n$. $C_{avg}=\frac{p}{n}(1+2+\dots+n)+n(1-p)$. $p=1$ için $\frac{n+1}{2}$, $p=0$ için $n$; her durumda $O(n)$ (ekrandan, 02:00:00).
  - Sıralı arama $O(n)$ ve $\Omega(1)$'dir, ama bütünü için $\Theta$ kullanılamaz; en kötü durumu $\Theta(n)$'dir.
- Sık kullanılan toplamlar
  - $\sum_{i=l}^{u}1 = u-l+1$; $\sum_{i=1}^{n} i = \frac{n(n+1)}{2} \approx \frac{n^2}{2}$; $\sum_{i=1}^{n} i^2 = \frac{n(n+1)(2n+1)}{6} \approx \frac{n^3}{3}$.
- Sık rastlanan büyüme dereceleri (ekrandan, 02:05:00)
  - Sabit $1$ ($a=b+c$), logaritmik $\log N$ (ikili arama), doğrusal $N$ (findMax), $N\log_2 N$ (merge sort, heap sort), karesel $N^2$ (selection sort, iç içe iki döngü), kübik $N^3$ (matris çarpımı, iç içe üç döngü), üstel $2^N$ (bütün olasılıkları deneyen aramalar, ör. sırt çantası probleminin kaba kuvvet çözümü).

## Hocanın Özellikle Vurguladığı Kısımlar

- Çalışma süresini ölçerek algoritmayı değerlendirmek doğru değildir
  - Süre makineye, dile, derleyiciye ve veriye bağlıdır; aynı ortamı başkasının birebir kurması zordur. Objektif değerlendirme algoritmanın kendisine bakarak yapılır.
- Önemli olan derecedir, sabitler değildir
  - $n$ büyüdüğünde $n$ ile $n^2$ arasındaki fark (0.1 saniye ile 115 gün) belirleyicidir; birkaç komut fazlalığı fark yaratmaz.
- Mümkün olan en sıkı sınırı söyleyin
  - $n$ karmaşıklıklı bir algoritmaya $O(n^2)$ demek doğru ama anlamsızdır. Alt sınırda da makul bir sınır verilmelidir; selection sort'a $\Omega(1)$ demek bilgi taşımaz.
- findMax için $\Theta(n)$ en bilgilendirici gösterimdir
  - $O(n)$, $\Omega(n)$ ve $\Theta(n)$ üçü de doğrudur, ama $\Theta(n)$ her durumda $n$ adım sürdüğünü bir bakışta gösterir.
- Ortalama durum "ortalamasını almak" değildir
  - Elemanın her konumda olma olasılığı hesaba katılarak istatistiksel olarak beklenen adım sayısıdır.
- Karmaşıklıkları ezberlemeye gerek yok
  - Algoritmanın çalışma şekli bilinirse karmaşıklık kolayca söylenir: ikiye bölünerek ilerleyen $\log n$, bunu $n$ kez yapan $n\log n$ (ör. heapify $\log n$, $n$ kez yapılınca heap sort $n\log n$), bütün olasılıkları deneyen $2^n$.

## Kısa Tekrar Notları

- Karmaşıklık = girdi boyutu $n$'e bağlı temel işlem sayısı; süre ölçümü değildir.
- Sadeleştirme: sabitleri at, katsayıları at, baskın terimi al.
- $O$: üst sınır ($\le$), $\Omega$: alt sınır ($\ge$), $\Theta$: ikisi birden (sıkı sınır).
- $2n+10 \in O(n)$ ($c=12$, $n_0=1$); $4n^2+2n \in \Theta(n^2)$ ($c_1=4$, $c_2=6$, $n_0=1$).
- findMax: $C(n)=n-1$, her durumda $\Theta(n)$.
- Sıralı arama: en iyi 1, en kötü $n$, ortalama $(n+1)/2$ (başarılı) ya da $n$ (başarısız); genel olarak $O(n)$.
- $\sum i = n(n+1)/2$, $\sum i^2 = n(n+1)(2n+1)/6$.
- Büyüme sırası: $1 < \log n < n < n\log n < n^2 < n^3 < 2^n < n!$.

## Detaylı Açıklamalar

- Algoritma tasarlanırken beş özellik gözetilir: doğruluk, zaman ve yer bakımından verimlilik, kolay geliştirilebilirlik, basitlik ve genel amaçlılık. Bu ders verimliliğin nasıl ölçüleceğine odaklanır. Bir algoritma "milisaniyede çalıştı" diye iyi sayılamaz, çünkü süre donanıma, belleğe ve cache'e, derleyiciye ve dile (aynı kod C'de Java'dakinden hızlı çalışabilir), işletim sistemine ve o anda çalışan diğer uygulamalara, işlenen eleman sayısına ve verinin durumuna bağlıdır. Bunlardan yalnızca algoritmanın kendisi sistemden bağımsızdır. Bu nedenle karmaşıklık, girdi boyutu $n$ cinsinden algoritmanın kaç adım sürdüğü hesaplanarak bulunur.
- Satır satır sayma örneğinde dizideki sıfırları sayan bir döngü incelendi. Döngü koşulu $i<n$, $i=0,1,\dots,n$ için toplam $n+1$ kez denetlenir; son denetimde $i=n$ olduğu için döngüden çıkılır. Döngü içindeki `a[i]==0` karşılaştırması ve `a[i]` erişimi $n$ kez yapılır. Artırma işlemi en az $n$ kez (yalnız `i++`), en fazla $2n$ kez (her elemanda `count++` da yapılırsa) olur. Toplam $4n+6$ ile $5n+6$ arasıdır. Hoca tahtada önce değişken tanımını 2 yazmış, bir öğrencinin uyarısıyla 3 olarak düzeltmiştir. Böyle bir hesap büyük programlarda hem çok zahmetlidir hem de bilgi değeri düşüktür: $4n+6$ ile $4n+8$, hatta $4n+6$ ile $8n+9$ aynı derecededir.
- Büyüme tablosu, sabitlerin neden önemsiz olduğunu gösterir. $n=10^8$ iken $n$ karmaşıklıklı algoritma 0.1 saniyede, $n^2$ karmaşıklıklı algoritma yaklaşık 115.7 günde biter. $4n^2+2n+9$'daki $2n$ teriminin katkısı 0.1 saniye düzeyindedir ve 115 günün yanında önemsizdir. Bu yüzden $4n^2+2n+9$ yerine $n^2$ yazılır. Pratikte bütün komutlar sayılmaz; en çok tekrarlanan işlem (örnekte `if(a[i]==0)`) seçilip onun kaç kez yapıldığına bakılır.
- Asimptotik notasyonlarda $n_0$ noktasından önce ne olduğunun önemi yoktur. Big-O'da $n_0$'dan sonra $c\,g(n)$ hiçbir zaman $f(n)$'in altına düşmez; Big-Omega'da $c\,g(n)$ hiçbir zaman $f(n)$'in üstüne çıkmaz; Big-Theta'da $f(n)$ aynı $g(n)$'in iki farklı katı arasında kalır. Bir fonksiyonun daha yüksek dereceli bir $O$ ile ya da daha düşük dereceli bir $\Omega$ ile gösterilmesi matematiksel olarak doğrudur, ama $\Theta$ yalnızca gerçek dereceyle sağlanır. $4n^2+2n \in \Theta(n^3)$ olamaz, çünkü $c_1 n^3 \le 4n^2+2n$ büyük $n$ için bozulur; $\Theta(n)$ olamaz, çünkü $4n^2+2n \le c_2 n$ büyük $n$ için bozulur.
- findMax'ta en büyük elemanı bulduğumuzdan ancak dizinin sonuna gelince emin olabiliriz; bu yüzden erken çıkış yoktur ve bütün durumlar $n-1$ karşılaştırma sürer. Sıralı aramada ise aranan eleman ilk sırada olabilir (1 karşılaştırma) ya da hiç olmayabilir ($n$ karşılaştırma). Ortalama durum, her konumun eşit olasılıkla seçildiği varsayımıyla hesaplanır: $C_{avg}(n)=\frac{p}{n}\cdot\frac{n(n+1)}{2}+n(1-p)$. Başarılı aramada ($p=1$) sonuç $\frac{n+1}{2}$, başarısız aramada ($p=0$) $n$'dir. Bu yüzden sıralı arama $O(n)$ ve $\Omega(1)$ ile gösterilebilir, ama tümü için tek bir $\Theta$ yoktur; yalnız en kötü durumu $\Theta(n)$'dir.
- Derste iki mülakat sorusu tartışıldı. Birincisinde büyükten küçüğe sıralı, negatif sayılar da içeren bir dizinin elemanlarının kareleri alınınca bozulan sıranın doğrusal zamanda düzeltilmesi istendi; çözüm, dizinin iki ucundan başlayan iki işaretçiyle merge işlemini yeni bir diziye yapmaktır. İkincisinde bir matematiksel ifade boyunca aynı anda açık olan en fazla parantez sayısının bulunması istendi; çözüm, yığın (stack) kullanıp bir yandan da en büyük derinliği tutmaktır. Yığın, parantezlerin sırasının ve sayısının doğruluğunu birlikte denetlemeyi sağlar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
