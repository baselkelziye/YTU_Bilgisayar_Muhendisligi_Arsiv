# Ders 1 Çalışma Özeti

## Genel Konular

- Neden algoritma tasarlarız?
  - Örnek problem: her satırında 10 kelime olan 20 satırlık 3000 mektup vardır, yani toplam 600.000 kelime. Bu kelimeler arasında belirli bir adın geçtiği yerler aranır. Her karşılaştırma 1 saniye sürer ve kelimeler A'dan Z'ye sıralıdır (ekrandan, 00:10:00).
  - Sıralı (tek tek) karşılaştırma: $1 \times 600000$ saniye, yaklaşık 166 saat.
  - İkili arama: her adımda kalan kelimelerin ortasına bakılır, aranan kelimenin bulunamayacağı yarı atılır. Karşılaştırma sayısı $\log_2 600000 \approx 20$, yani yaklaşık 20 saniye.
  - Sonuç: algoritma tasarımı çalışma süresini kökten değiştirebilir.
- Algoritma tasarım teknikleri (yalnız adları ve ana fikirleri verildi)
  - Kaba kuvvet (brute force): hiçbir öngörü kullanmadan bütün olasılıkları tek tek denemek. Örnek: uzunluğu bilinen bir şifrenin bütün karakter kombinasyonlarını denemek. Bazen başka yol olmadığı için kullanılır.
  - Açgözlü (greedy): adım adım ilerlenir. Her adımda o an en çok fayda sağlayan seçim yapılır (iki yoldan kısa olanını seçmek gibi).
  - Böl ve yönet (divide and conquer): problem daha küçük alt problemlere bölünür, bunlar çözülür, sonra çözümler birleştirilir (merge). Bellek ya da işlemci gücü problemin tamamına yetmediğinde kullanışlıdır. Adım adım azaltarak ya da girdiyi başka bir veri yapısıyla ifade ederek de kurgulanabilir.
  - Dinamik programlama: böl ve yönetin çoğunlukla özyinelemeye dayanan yapısının sakıncalarını önlemek için uygun problemlerde yinelemeli (iteratif) çözüm geliştirir.
  - Daha ileri teknikler: yinelemeli iyileştirme (iterative improvement), geri izleme (backtracking).
  - Teknikler çoğu zaman birlikte ya da art arda kullanılır.
- Örnek 1: OBEB (en büyük ortak bölen, GCD)
  - Ortaokul yöntemi: $m$ ve $n$ asal çarpanlarına ayrılır, ortak asal çarpanlar çarpılır. Adımlar sıralı ve sonludur, ama "asal çarpanları bul" adımı tanımlı değildir. Bu yüzden tam bir algoritma sayılmaz.
  - Öklid algoritması: $\text{OBEB}(m, n) = \text{OBEB}(n, m \bmod n)$. İşlem $n = 0$ olana kadar sürer, kalan $m$ sonuçtur. Öklid bu yöntemi MÖ 300 dolaylarında Elemanlar (Elements) kitabında tanımlamıştır.
  - $\text{OBEB}(60, 24) = \text{OBEB}(24, 12) = \text{OBEB}(12, 0) = 12$.
  - $\text{OBEB}(1785, 546)$: kalanlar sırasıyla 147, 105, 42, 21, 0 olur, sonuç 21'dir.
  - Akış diyagramı: $m, n$ okunur; $n \ne 0$ olduğu sürece $r \leftarrow m \bmod n$, $m \leftarrow n$, $n \leftarrow r$ yapılır; sonunda $m$ yazdırılır (ekrandan, 00:25:00).
- Örnek 2: $n$'e kadar olan asal sayılar, Eratosthenes'in Eleği
  - 2'den $n$'e kadar bütün sayılar bir diziye yazılır. Silinmemiş her $p$ için $p \cdot p$'den başlayarak $p$'nin bütün katları silinir. Dış döngü $\lfloor\sqrt{n}\rfloor$'e kadar gider. Sonda silinmemiş kalanlar asaldır (ekrandan, 00:30:00).
  - Neden $\sqrt{n}$: $\sqrt{n}$'den büyük her bileşik sayının $\sqrt{n}$'den küçük bir çarpanı vardır, bu yüzden o çarpanın katları silinirken o sayı da çoktan silinmiştir.
  - İki akış diyagramı gösterildi: biri dizide sayıların kendisini tutar; diğeri yalnız 1/0 bayrakları tutar (ekrandan, 00:35:00). Karmaşıklıkları benzerdir. Bayraklar bit dizisiyle tutulursa bayt dizisine göre en az 8 kat daha az bellek kullanılır.
  - Dezavantajı: $n$ elemanlı bir diziye ihtiyaç duyar.
  - 30'a kadar uygulama: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29 kalır.
- Algoritma analizinin temelleri
  - Algoritma analizi, algoritmaların performansını (başarımını) analiz etmek için araçlar sunan çalışma alanıdır.
  - Neden analiz yaparız: performansı ölçmek, aynı problemi çözen farklı algoritmaları karşılaştırmak, bir çözümün daha da iyileştirilip iyileştirilemeyeceğini görmek.
  - Deneysel (empirik) analiz: algoritmalar kodlanıp çalıştırılır ve süreleri ölçülür. Sonuç kodlama kalitesine, veri gösterimine, programlama diline ve bilgisayarın o anki yüküne bağlıdır. Kesin karşılaştırma için uygun değildir.
  - Teorik analiz: maliyet yaratan bütün noktalar belirlenir ve büyüme fonksiyonları cinsinden ifade edilir. Ortamdan, veriden ve kodlamadan bağımsız, adil bir karşılaştırma sağlar.
- Algoritmaların işletim süresi (maliyet hesabı)
  - Her işlemin sabit bir maliyeti vardır: `count = count + 1;` → $c_1$. Art arda işlemlerin maliyetleri toplanır: $c_1 + c_2$ (ekrandan, 01:05:00).
  - Karar yapısı: karşılaştırma maliyeti + then ve else bloklarından pahalı olanın maliyeti, yani $c_1 + \max(c_2, c_3)$.
  - Basit döngü: toplam maliyet $c_1 + c_2 + (n+1)c_3 + n c_4 + n c_5$. Döngü koşulu $n+1$ kez sınanır (bir fazlası çıkış için). Süre $n$ ile doğru orantılıdır (ekrandan, 01:10:00).
  - İç içe döngü: toplam maliyet $c_1 + c_2 + (n+1)c_3 + n c_4 + n(n+1)c_5 + n^2 c_6 + n^2 c_7 + n c_8 = An^2 + Bn + C$. Süre $n^2$ ile doğru orantılıdır (ekrandan, 01:15:00).
  - Genel kurallar: döngü = yineleme sayısı × döngü gövdesinin süresi; iç içe döngüde en içteki gövdenin süresi bütün döngülerin yineleme sayılarıyla çarpılır; art arda komutların süreleri toplanır; if/else'te karşılaştırma ile pahalı dalın süresi toplanır.
- Büyüme oranı
  - A algoritması $n^2/5$, B algoritması $5n$ birim zamanda çalışsın. Küçük $n$ için A daha iyidir, büyük $n$ için B çok daha iyidir.
  - Bir algoritmanın zaman gereksiniminin girdi boyutuyla orantısına büyüme oranı denir. Asıl önemli olan, $n$ büyürken sürenin ne hızla arttığıdır. Grafiğin sol tarafı (küçük $n$) ihmal edilir (ekrandan, 01:25:00).
  - Yaygın büyüme oranları: $C$ sabit, $\log N$ logaritmik, $\log^2 N$ logaritmik kare, $N$ doğrusal, $N\log N$ doğrusal logaritmik, $N^2$ ikinci derece (kare), $N^3$ kübik, $2^N$ üstel, $N!$ faktöriyel (ekrandan, 01:30:00).
  - $n \log n$'e kadar olan oranlar kabul edilebilir, $n^2$ sınırdır, ötesi alarm bölgesidir.
- Döngülerin büyüme oranları (ekrandan, 01:40:00)
  - `for(i=0; i<1000; i++)` → $f(n)=n$ (doğrusal).
  - `for(i=0; i<1000; i+=2)` → $f(n)=n/2$ (yine doğrusal).
  - `for(i=1; i<=1000; i*=2)` → $f(n)=\log n$ (logaritmik); $i$ = 1, 2, 4, …, 512 değerlerini alır, 10 yineleme yapılır.
  - İç içe iki tam döngü → $f(n)=n^2$.
  - İçteki döngü $i$'ye kadar giderse → $n(n+1)/2$ işlem; buna "bağımlı karesel" denir.
  - Dış döngü doğrusal, iç döngü çarparak ilerlerse → $f(n)=n\log n$ (doğrusal logaritmik, linearitmik).
  - Algoritma analizinde aksi belirtilmedikçe $\log$, 2 tabanındadır.
- Büyük O gösterimi
  - Bir algoritma $g(n)$ ile orantılı zaman gerektiriyorsa $O(g(n))$ seviyesindedir.
  - $O(1)$ sabit, $O(\log_2 n)$ logaritmik, $O(n)$ doğrusal, $O(n\log_2 n)$, $O(n^2)$, $O(n^3)$, $O(2^n)$ (ekrandan, 02:05:00).
  - Karşılaştırma tablosu: $\log_2 n$ değeri $n=10$ için 3, $n=10^6$ için 19'dur; aynı aralıkta $2^n$, $10^3$'ten $10^{301030}$'a çıkar (ekrandan, 02:10:00).
- Algoritma seviyesi (biçimsel tanım)
  - $f(n) = n^2 - 3n + 10$ için $k = 3$, $n_0 = 2$ alınırsa her $n \ge 2$ için $3n^2 > n^2 - 3n + 10$ olur. Bu yüzden algoritma $O(n^2)$ seviyesindedir (ekrandan, 02:15:00).
  - $\Omega(g(n))$: her $n \ge n_0$ için $f(n) \ge k\,g(n)$; alttan sınır (ekrandan, 02:25:00).
  - $\Theta(g(n))$: her $n \ge n_0$ için $k_1 g(n) \le f(n) \le k_2 g(n)$; hem alttan hem üstten sınır.
  - $\ge$ yerine $>$ kullanılırsa küçük $o$ ve küçük $\omega$ gösterimleri elde edilir (ekrandan, 02:30:00).
- Büyük O özellikleri (ekrandan, 02:35:00)
  - Düşük seviyeli terimler atılır: $O(n^3 + 4n^2 + 3n) = O(n^3)$.
  - Sabit çarpan atılır: $O(5n^3) = O(n^3)$.
  - Birleştirme: $O(f(n)) + O(g(n)) = O(f(n) + g(n))$; örneğin $O(n^3) + O(4n^2) = O(n^3)$. Çarpma için de aynı kural geçerlidir.
- Örnekler
  - Basit döngü $T(n) = an + b$ → $O(n)$.
  - İç içe döngü → $O(n^2)$.
  - Üç iç içe döngü (`i` 1..n, `j` 1..i, `k` 1..j) → $T(n) = \sum_{i=1}^{n}\sum_{j=1}^{i}\sum_{k=1}^{j} c_1$ → $O(n^3)$ (ekrandan, 02:40:00).
- En kötü, en iyi ve ortalama durum (ekrandan, 02:45:00)
  - Sıralı arama: en kötü durum $O(n)$ (eleman sonda ya da yok), en iyi durum $O(1)$ (ilk eleman), ortalama yaklaşık $n/2$ karşılaştırma, yani $O(n)$.
  - İkili arama (dizi sıralı olmalı): eleman yoksa $\lfloor\log_2 n\rfloor + 1$ yineleme → $O(\log_2 n)$; en iyi durum $O(1)$; ortalama $< \log_2 n$ → $O(\log_2 n)$ (ekrandan, 02:50:00).
  - 7 elemanlı dizide konumlara göre yineleme sayıları 3, 2, 3, 1, 3, 2, 3; ortalama $17/7 \approx 2{,}43 < \log_2 7$.
  - $n = 2^{30}$ (yaklaşık 1 milyar) eleman için ikili arama yaklaşık 30 karşılaştırma yapar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Algoritma tasarımı çalışma süresini kökten değiştirir
  - 600.000 kelimede arama: 166 saat yerine 20 saniye. Verimlilik, tasarım tercihinden gelir.
- Bir yöntemin algoritma sayılması için her adımı tanımlı olmalıdır
  - Ortaokul OBEB yöntemi "asal çarpanları bul" dediği için tam bir algoritma değildir.
- Empirik ölçüm algoritmayı değil, gerçekleştirmeyi ve ortamı ölçer
  - Kodlama kalitesi, veri gösterimi, dil ve işletim sisteminin o anki yükü sonucu değiştirir. Adil karşılaştırma teorik analizle yapılır.
- Önemli olan büyük $n$ için davranıştır
  - Grafiğin sol tarafı (küçük $n$) ihmal edilir. Büyük $n$'de doğrusal algoritma, karesel olanı her zaman geçer.
- Büyük O bir üst sınırdır ve mümkün olduğunca sıkı seçilmelidir
  - $n^2 - 3n + 10$ aynı zamanda $O(n^3)$ ve $O(2^n)$'dir. Ama bu sınırlar gevşektir ve bilgi vermez. Bütün algoritmalar $O(n!)$ sayılabilir, ama bunun bir anlamı yoktur.
  - $O$ içine katsayı yazılmaz: $O(3n^2)$ değil, $O(n^2)$ yazılır.
- Bu derste ağırlık Büyük O (en kötü durum) üzerindedir
  - Daha ileri algoritma analizinde $\Theta$ ve $\Omega$ daha sık kullanılır.
- Logaritmik karmaşıklık çok değerlidir
  - 1 milyar elemanda yaklaşık 30 karşılaştırma yeter. İkili arama gibi yöntemlerin tercih edilme nedeni budur.

## Kısa Tekrar Notları

- Tasarım teknikleri: kaba kuvvet, açgözlü, böl ve yönet, dinamik programlama, yinelemeli iyileştirme, geri izleme.
- Öklid: $\text{OBEB}(m,n) = \text{OBEB}(n, m \bmod n)$, $n=0$ olunca sonuç $m$; $\text{OBEB}(1785, 546) = 21$.
- Eratosthenes: $p$ = 2'den $\lfloor\sqrt n\rfloor$'e kadar, silinmemiş $p$'nin katlarını $p^2$'den başlayarak sil.
- Empirik analiz ortama bağlıdır; teorik analiz bağımsızdır.
- Döngü maliyeti: koşul $n+1$ kez, gövde $n$ kez çalışır.
- if/else maliyeti: $c_{\text{koşul}} + \max(c_{\text{then}}, c_{\text{else}})$.
- `i++` → $n$; `i+=2` → $n/2$; `i*=2` → $\log n$; iç içe → $n^2$; iç döngü $i$'ye kadar → $n(n+1)/2$; doğrusal × logaritmik → $n\log n$.
- Sıralama: $1 < \log n < \log^2 n < n < n\log n < n^2 < n^3 < 2^n < n!$.
- $O$: üst sınır; $\Omega$: alt sınır; $\Theta$: iki taraftan sınır.
- $f(n) = O(g(n))$ ⇔ $k$ ve $n_0$ vardır, her $n \ge n_0$ için $f(n) \le k\,g(n)$.
- Düşük dereceli terimler ve sabit çarpanlar atılır.
- Sıralı arama: en kötü $O(n)$, en iyi $O(1)$, ortalama $O(n)$.
- İkili arama: sıralı dizi gerekir; en kötü ve ortalama $O(\log_2 n)$, en iyi $O(1)$.

## Detaylı Açıklamalar

- **Arama örneği.** 3000 mektupta $3000 \times 200 = 600000$ kelime vardır. Sıralı aramada her kelimeye bir kez bakılır: 600.000 saniye ≈ 166,7 saat. Kelimeler sıralı olduğu için ortadaki kelimeye bakılır. Aranan kelime ondan küçükse sağ yarı tamamen elenir (tek karşılaştırmada 300.000 kelime). Her adımda kalanın yarısı atıldığından karşılaştırma sayısı $\log_2 600000 \approx 19{,}2$, yani yaklaşık 20'dir.
- **Öklid algoritmasının akışı.** Döngü $n \ne 0$ olduğu sürece döner. Döngüde $m \bmod n$ geçici bir $r$ değişkenine yazılır, çünkü $m$'nin üzerine $n$ yazılınca eski $m$ kaybolur. Sonra $n \leftarrow r$ yapılır. $1785, 546$ için ara çiftler $(546, 147)$, $(147, 105)$, $(105, 42)$, $(42, 21)$, $(21, 0)$ olur ve 21 yazdırılır. Döngüde yalnız bir mod işlemi ve iki atama vardır.
- **Eratosthenes'in Eleği sözde kodu** (ekrandan, 00:30:00):

```text
Input: Integer n >= 2
Output: n'den küçük eşit asal sayılar

for p <- 2 to n do  A[p] <- p
for p <- 2 to floor(sqrt(n)) do
    if A[p] != 0          // p önceden listeden silinmediyse
        j <- p * p
        while j <= n do
            A[j] <- 0     // asal değil olarak işaretle
            j <- j + p
```

  - İkinci akış diyagramında dizi 1 ile doldurulur. `A(i) = 1` ise `j` = `i`'den başlayıp `i*j < N` olduğu sürece `A(i*j) <- 0` yapılır (ekrandan, 00:35:00).
  - Derste 20'ye kadar uygulamada 2'nin ve 3'ün katları silindi; kalanlar 2, 3, 5, 7, 11, 13, 17, 19 oldu. 30'a kadar uygulamada 25 de 5'in katı olarak silindi.
  - Ders sonrası not: slayttaki elle çizilmiş akış diyagramlarında iç döngü koşulu `J < N` ve `i*J < N` olarak yazılmıştır. Sözde koddaki `j <= n` koşulu doğrudur. `<` kullanılırsa $n$'in kendisi bileşik olduğunda silinmez; örneğin $N = 4$ için 4 asal kalır.
- **Empirik analizin zayıflıkları.** Aynı eleği biri 4 baytlık tamsayılarla, biri bit dizisiyle kodlarsa ikincisi daha hızlı çalışır. Daha iyi bir algoritma, ölçüm sırasında işletim sistemi arka planda dosya indekslediği için yavaş görünebilir. MATLAB'de matris devriği tek operatörle alınırken C'de iç içe iki döngü gerekir. Bu etkenlerin hepsi algoritmadan bağımsızdır.
- **Karar yapısının maliyeti.** Karşılaştırma her durumda bir kez çalışır ($c_1$). Koşul doğruysa then bloğu ($c_2$), yanlışsa else bloğu ($c_3$) çalışır. Toplam en büyük maliyet $c_1 + \max(c_2, c_3)$'tür. <!-- BELİRSİZ: if örneğinin tam kodu karede görülmedi; altyazıya göre bir dal değişkene -n, diğeri n atıyor. -->
- **Büyüme oranlarının sayısal karşılaştırması.** $T_1 \propto n$ ve $T_2 \propto n^2$ olan iki algoritma $n = 1000$'de eşit (1 saniye) çalışır. $n = 10^4$'te 10 s ve 100 s, $n = 10^5$'te 100 s ve 10.000 s (≈ 2,8 saat), $n = 10^6$'da 1000 s ve $10^6$ s sürerler. <!-- BELİRSİZ: bu tablo karede görülmedi, değerler altyazıdan alındı ve birbiriyle tutarlı. -->
- **$N = 10.000$ için büyüme oranları.** $\log n$ ≈ 13 yineleme (mikrosaniyeler), $n$ = 10.000 (saniyeler), $n\log n$ ≈ 140.000 (saniyeler), $n^2 = 10^8$ (dakikalar), $n^3 = 10^{12}$ (saatler), $2^n = 2^{10000}$ (ölçülemez), $n!$ (kabul edilemez). <!-- BELİRSİZ: bu slayt karede görülmedi; tahmini süreler altyazıdan alındı. -->
- **Seviye tanımının anlamı.** $k\,n^2$ eğrisi $n_0$'dan sonra $f(n)$'nin her zaman üstünde kalır. $n_0$'dan önceki "kararsız bölge" ihmal edilir. $k$ değeri 2, 3 ya da 1,5 olabilir, önemli olan böyle bir $k$'nin var olmasıdır. Daha gevşek üst sınırlar ($n^3$, $2^n$) da doğrudur, ama amaç $f(n)$'ye olabildiğince yaklaşan bir tavan bulmaktır.
- **Ders sonrası notlar.**
  - Hoca $n^2$ büyümesini birkaç yerde "üstel" ya da "üstsel" diye niteledi. Doğrusu: $n^2$ polinom (karesel) büyümedir; üstel büyüme $2^n$ gibi fonksiyonlardır.
  - Hoca $\Theta$'yı "ortalama çalışma zamanı", $\Omega$'yı "en iyi çalışma zamanı", $O$'yu "en kötü durum" olarak eşleştirdi. Doğrusu: $O$, $\Omega$ ve $\Theta$ bir fonksiyon için üst, alt ve sıkı asimptotik sınırlardır. En kötü, en iyi ve ortalama durumdan her biri bu gösterimlerin herhangi biriyle ifade edilebilir. Hocanın kendisi de sıralı aramanın en iyi durumunu $O(1)$ olarak gösterdi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
