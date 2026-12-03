# Ders 3 Çalışma Özeti

## Genel Konular

- Karmaşıklık fikri: Gauss toplam formülü ve Stirling yaklaşımı
  - $\sum_{i=1}^{n} i = 1+2+\dots+n = \frac{n(n+1)}{2}$ formülü, $n$ adımlık toplama işini $n$'den bağımsız, sabit sayıda işleme indirir: $O(n) \rightarrow O(1)$ (ekrandan, 00:20:00).
  - Çarpım için benzer soru soruldu: $\prod_{i=1}^{n} i = n!$. Stirling yaklaşımı $n! \approx \sqrt{2\pi n}\left(\frac{n}{e}\right)^n$ şeklindedir (ekrandan, 00:20:00).
  - Stirling formülü işlem sayısını azaltmaz, çünkü $\left(\frac{n}{e}\right)^n$ kuvveti doğrudan hesaplanırsa yine $n$ çarpma gerekir: $O(n) \rightarrow O(n)$. Ayrıca formül eşitlik değil, yaklaşıklıktır; hatayı azaltmak için ek terimler eklenebilir.
  - İleride $x^n$'in $O(\log_2 n)$ işlemle hesaplanacağı belirtildi. O zaman Stirling ile $n!$ de yaklaşık olarak $O(\log_2 n)$'de bulunabilir.
  - $n = 1024$ için $O(n)$ 1024 işlem, $O(\log_2 n)$ 10 işlem demektir; yaklaşık 100 kat iyileşme. $O(n^2)$'den $O(n\log_2 n)$'e geçiş de (bubble sort'tan quicksort/merge sort'a geçiş gibi) büyük kazançtır.
- Problem 1: $x^n$'i döngüyle bulma (akış diyagramı)
  - İlk deneme: `i ← 1..n` döngüsünde `x = x * x`. $x=2$, $n=4$ için izleme tablosu: $i=1 \to 4$, $i=2 \to 16$, $i=3 \to 256$, $i=4 \to 2^{16}$ (ekrandan, 00:35:00). Beklenen $2^4 = 16$ idi.
  - Bu algoritma $x^n$, $x^2$ ya da $x^{n+1}$ değil, $x^{2^n}$ bulur; her adımda önceki değerin karesi alınır.
  - Doğru çözüm $x^n = x \cdot x^{n-1}$ bağıntısına dayanır: ayrı bir değişken `T = 1` ile başlar ve döngüde `T = T * x` yapılır, sonunda `T` yazdırılır (ekrandan, 00:35:00).
  - Bir öğrencinin uyarısıyla: `T` başlangıçta `x` alınırsa döngü $n-1$ kez dönmelidir; `T = 1` ile $n$ kez döner.
- Problem 2: $\pi$'yi seri açılımıyla yaklaşık hesaplama
  - Seri: $\pi = 4 - \frac{4}{3} + \frac{4}{5} - \frac{4}{7} + \frac{4}{9} - \frac{4}{11} + \frac{4}{13} - \dots$ (ekrandan, 00:45:00). Terim sayısı arttıkça değer $\pi$'ye yaklaşır.
  - Sadeleştirme: ortak çarpan 4 dışarı alınır, $\pi = 4\left(1 - \frac{1}{3} + \frac{1}{5} - \dots\right)$; toplam en sonda 4 ile çarpılır.
  - $i$. terimin paydası $2i-1$'dir. İşaret $i$ tekse $+$, çiftse $-$.
  - Birinci çözüm: `i mod 2 == 1` koşulu doğruysa `M = 1`, yanlışsa `M = -1`; sonra `P = P + M * 1/(2*i-1)` (ekrandan, 00:45:00).
  - `M = (-1)^(i+1)` ile `if` kaldırılabilir ama kuvvet hesabı $i$ kez çarpma demek olduğundan algoritma çok yavaşlar.
  - En iyi çözüm: işaret her adımda değiştiği için `M = M * -1` yapılır; tek bir çarpma `if`'in yerini alır (ekrandan, 00:50:00). Çarpma toplamadan önce yapıldığı için `M` başlangıçta $-1$ olmalıdır.
- Problem 3: $e^x$'i seri açılımıyla hesaplama
  - $e^x = 1 + \frac{x}{1} + \frac{x^2}{2!} + \frac{x^3}{3!} + \dots$; genel terim $\frac{x^i}{i!}$, payı `K`, paydası `L` (ekrandan, 01:15:00).
  - Standart çözüm: dış döngü `i ← 1..N`; içinde `K = 1`'den başlayan `J ← 1..i` döngüsüyle `K = K * X`, `L = 1`'den başlayan ikinci `J ← 1..i` döngüsüyle `L = L * J`; sonra `T = T + K/L`. Baştaki 1 en sonda eklenir (ekrandan, 01:15:00).
  - İyileştirme: $x^n = x^{n-1}\cdot x$ ve $n! = (n-1)!\cdot n$ (ekrandan, 01:20:00). `K = 1`, `L = 1` döngü öncesine alınır, iç döngüler kaldırılır; her adımda `K = K * X` ve `L = L * i` yapılır. Karmaşıklık kabaca $O(n^2)$'den $O(n)$'e iner.
- Problem 4: $n$. Fibonacci sayısı ve bellek iyileştirmesi
  - Dizi: 1, 1, 2, 3, 5, 8, 13, ...; $F_i = F_{i-1} + F_{i-2}$ (ekrandan, 01:35:00).
  - Dizili çözüm: `F[1] = 1`, `F[2] = 1`, `i ← 3..N` için `F[i] = F[i-1] + F[i-2]`, çıktı `F[N]` (ekrandan, 01:30:00). Bellekte $n$ elemanlık yer gerekir.
  - Dizisiz çözüm: `F1 = 1`, `F2 = 1`; döngüde `Fn = F1 + F2`, `F1 = F2`, `F2 = Fn`; çıktı `Fn` (derste sözlü, 01:34:13 - 01:36:46). Bellek sabittir; iki çözümün de zamanı $O(n)$'dir.
  - $n$. Fibonacci sayısının ileride $O(\log_2 n)$ işlemle bulunacağı söylendi. İki değişkenle çözüm de düşünülmesi için bırakıldı.
- Problem 5: Basamaklarının küplerinin toplamı kendisine eşit sayılar (1-1000)
  - $abc$ sayısı için koşul: $100a + 10b + c = a^3 + b^3 + c^3$. Örnek: $153 = 1^3 + 5^3 + 3^3 = 1 + 125 + 27$; $1$ de koşulu sağlar (ekrandan, 01:45:00).
  - Basamak ayırma ($i = 467$): `c = i mod 10` = 7; sonra $(i-c)/10 = 46$ ve `46 mod 10` = 6 = b; a da benzer şekilde 4 bulunur.
  - Tam sayı bölmesi akış diyagramında $\lfloor i/10 \rfloor$ (aşağı yuvarlama) ile gösterilir; $\lceil \cdot \rceil$ yukarı yuvarlamadır. $467/10 = 46.7$, aşağı yuvarlanınca 46, yukarı yuvarlanınca 47.
- Döngü türü seçimi: dizide arama
  - İlk geçtiği yer, $k$. geçtiği yer ve (sondan başlayarak) son geçtiği yer `while` ile aranır, çünkü bulununca döngüden çıkılır.
  - Bütün geçtiği yerler ya da kaç kez geçtiği isteniyorsa dizinin tamamı taranmalıdır, bu yüzden `for` kullanılır.
- Önermeler, karşı örnek ve ispat
  - $\forall n \in \mathbb{N}^+$, $n^2 + n + 41$ asaldır önermesi: $n = 1, 2, 3$ için 43, 47, 53 asal çıkar. $n = 40$ için $40\cdot 40 + 40 + 41 = 40\cdot 41 + 41 = 41^2$ asal değildir; önerme yanlıştır (ekrandan, 02:05:00).
  - $\neg\exists\, a,b,c,d \in \mathbb{N}^+$, $a^4 + b^4 + c^4 = d^4$ önermesi 1988'de şu karşı örnekle yanlışlandı: $a = 95800$, $b = 217519$, $c = 414560$, $d = 422481$ (ekrandan, 02:05:00).
  - Bu karşı örneği aramak için dört iç içe döngü yazılır ($d$'yi $a$, $b$, $c$'den büyük tutmak gibi kısıtlar aramayı azaltır). Sayılar çok büyük olduğundan bilgisayarsız bulmak çok zordur.
  - "2 dışındaki her çift tam sayı iki asal sayının toplamıdır" önermesinin doğru mu yanlış mı olduğu bugün bilinmiyor: ispatı yok, karşı örneği de bulunamadı (ekrandan, 02:10:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Önce çöz, sonra iyileştir
  - İlk adım problemi standart biçimde çözmektir; çözüm olmadan iyileştirme olmaz. Çözüm bulunduktan sonra hız ya da bellek açısından nasıl iyileştirileceği düşünülür. Bu yinelemeli (iteratif) bir süreçtir.
  - $x^n = x^{n-1}\cdot x$ gibi yardımcı bağıntılar iyileştirmenin anahtarıdır. Problem çözdükçe bu teknikler bir "alet kutusu" gibi birikir ve başka algoritmalara da uygulanır.
- Hız iyileştirmesi ile bellek iyileştirmesi farklıdır
  - $\pi$ ve $e^x$ örnekleri hız (gereksiz `if`, iç içe döngü ya da kuvvet hesabını kaldırma), Fibonacci örneği bellek ($n$ elemanlı dizi yerine sabit sayıda değişken) iyileştirmesidir.
- Karmaşıklıktaki kazanç
  - $O(n) \rightarrow O(\log_2 n)$ ya da $O(n^2) \rightarrow O(n\log_2 n)$ dönüşümleri $n$ büyüdükçe çok büyük kazanç sağlar.
- Sonlu sayıda doğru örnek bir önermeyi ispatlamaz
  - Bilgisayarla bir önermenin doğruluğu sayısal denemelerle ispatlanamaz; ama tek bir karşı örnek önermenin yanlış olduğunu gösterir. İspatı olan bir önerme için deneme yapmaya gerek yoktur.
- Çözümü kâğıt kalemle yaz
  - Algoritma problemleri kafadan değil, kâğıda yazarak çözülmelidir.

## Kısa Tekrar Notları

- Gauss: $\sum i = n(n+1)/2$, $O(n) \rightarrow O(1)$. Stirling: $n! \approx \sqrt{2\pi n}(n/e)^n$, yaklaşıktır ve tek başına $O(n)$'i azaltmaz.
- `x = x * x` döngüsü $x^{2^n}$ verir; $x^n$ için `T = 1`, `T = T * x`.
- $\pi = 4\sum_{i=1}^{n} \frac{(-1)^{i+1}}{2i-1}$; işaret için `M = M * -1` (başlangıç $-1$), kuvvet hesabı yavaştır.
- $e^x$: `K = K * X`, `L = L * i`, `T = T + K/L`; iç döngüye gerek yok.
- Fibonacci dizisiz: `Fn = F1 + F2; F1 = F2; F2 = Fn`.
- Basamak ayırma: `mod 10` ve tam sayı bölmesi ($\lfloor i/10 \rfloor$).
- Bulunca çıkılan aramalarda `while`, dizinin tamamı taranacaksa `for`.
- Önermeyi yanlışlamak için bir karşı örnek yeter; doğrulamak için ispat gerekir.

## Detaylı Açıklamalar

- Bu ders online yapıldı ve çözümler tablet üzerinde akış diyagramlarıyla çizildi. Akış diyagramlarında döngü, `i ← 1 || 1 / N` biçiminde (başlangıç, artış, bitiş) çizilen bir kutuyla gösterildi.
- $x^n$ probleminde ilk algoritmanın hatası izleme tablosuyla bulundu. Döngünün her turundan sonra $x$'in değeri yazıldı: 4, 16, 256, 65536. İstenen 16 değeri daha ikinci turda aşıldı. Hata, sonucun tutulduğu değişkenle tabanın aynı değişken olmasından kaynaklanır: $x$ değiştikçe çarpan da değişir. Çözüm, tabanı sabit tutup sonucu ayrı bir değişkende biriktirmektir. Bir öğrenci döngü sınırını $\sqrt{n}$ yapmayı önerdi; hoca bunun da bir yol olabileceğini söyledi. `x = x * (x+1)` önerisi ise doğru değildir, çünkü yine önceki değerin karesinden büyük bir sayıya gider.
- $\pi$ probleminde işaret üç farklı yolla elde edildi ve hızları karşılaştırıldı. `if` ile çözüm her adımda bir karşılaştırma yapar. `(-1)^(i+1)` çözümü `if`'i kaldırır, fakat $-1$'i $i$ kez kendisiyle çarpmayı gerektirdiğinden $n$ büyüdükçe çok yavaşlar. `M = M * -1` ise her adımda tek bir çarpma yapar ve en hızlısıdır. Bir öğrencinin uyarısıyla `M`'nin başlangıç değeri düzeltildi: çarpma toplamadan önce yapıldığından `M` $-1$'den başlamalı ya da çarpma toplamadan sonraya alınmalıdır.
- $e^x$ probleminde standart çözümde her terim için $x^i$ ve $i!$ ayrı iç döngülerle sıfırdan hesaplanır. İyileştirmede bir önceki turun değeri saklanır: tur başında `K` içinde $x^{i-1}$, `L` içinde $(i-1)!$ vardır; `K = K * X` ve `L = L * i` ile tur içinde $x^i$ ve $i!$ elde edilir.
  - Ders sonrası not: Tahtadaki diyagramda `T = 1` başlangıcı ve çıktıda `T+1` birlikte görünüyor (ekrandan, 01:15:00). Böyle olursa serinin baştaki 1'i iki kez eklenir (sonuç tam 1 fazla çıkar). Ya `T = 0` ile başlanıp `T+1` yazdırılmalı ya da `T = 1` ile başlanıp `T` yazdırılmalıdır.
- Fibonacci probleminde dizi kullanmak, $n$ büyükken (ör. 100.000. sayı) $n$ elemanlık bellek ayırmayı gerektirir. Oysa her adımda yalnız son iki değere ihtiyaç vardır. `F1` ve `F2` değişkenleri bir önceki ve iki önceki değeri tutar; yeni değer hesaplandıktan sonra değerler bir adım kaydırılır. Kaydırma sırası önemlidir: önce `F1 = F2`, sonra `F2 = Fn`. Bu derste özyineleme kullanmaya gerek olmadığı belirtildi.
- Basamak problemi çok ayrıntılı çözülmedi, genel yol gösterildi: $i$ 1'den 1000'e kadar döner, basamaklar `mod 10` ve tam sayı bölmesiyle ayrılır, sonra $100a + 10b + c = a^3 + b^3 + c^3$ koşulu bir `if` ile sınanır.
  - <!-- BELİRSİZ: Yüzler basamağı (a) için tahtaya yazılan son ifade altyazıdan ve karelerden okunamadı; büyük olasılıkla a = ⌊i/100⌋ biçimindeydi. -->
  - Ders sonrası not: Hoca 153 dışında iki sayı daha olduğunu söyledi. 1 ile 999 arasında koşulu sağlayan sayılar 1, 153, 370, 371 ve 407'dir; yani 1 ve 153 dışında üç sayı daha vardır (python ile denetlendi).
- Önermeler bölümünde $n^2+n+41$ önermesinin yanlış olduğu $n = 40$ için gösterildi: $40\cdot 40 + 40 = 40\cdot 41$ olduğundan toplam $41\cdot 41 = 1681$ olur.
  - Ders sonrası not: Hoca önermenin 38'den küçük $n$ değerleri için doğru olduğunu söyledi. Python denetimine göre $n^2+n+41$, $n = 0, 1, \dots, 39$ için asaldır; ilk asal olmayan değer $n = 40$'ta çıkar.
  - Ders sonrası not: Hoca 1988'in yaklaşık 39 yıl önce olduğunu söyledi; ders 2022'de yapıldığına göre bu yaklaşık 34 yıldır.
- Aynı bölümde $a^4+b^4+c^4=d^4$ karşı örneğinin doğruluğu python ile denetlendi: $95800^4 + 217519^4 + 414560^4 = 422481^4$ eşitliği tam sayılarla sağlanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
