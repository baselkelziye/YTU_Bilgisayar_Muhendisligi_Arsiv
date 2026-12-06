# Ders 1 Genişletilmiş Notu: Algoritma Tasarımı Örnekleri ve Algoritma Analizinin Temelleri (Büyüme Oranları ve Büyük O Gösterimi)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Neden Algoritma Tasarlarız?
- 2. Algoritma Tasarım Teknikleri
- 3. Örnek: OBEB Bulma ve Öklid Algoritması
- 4. Örnek: Eratosthenes'in Eleği ile Asal Sayılar
- 5. Algoritma Analizi Nedir, Neden Yapılır?
- 6. Empirik ve Teorik Analiz
- 7. Algoritmaların İşletim Süresi: Maliyet Hesabı
- 8. Büyüme Oranı Kavramı
- 9. Yaygın Büyüme Oranları
- 10. Döngülerin Büyüme Oranları
- 11. Büyük O Gösterimi
- 12. Algoritma Seviyesi: Biçimsel Tanım, Omega ve Theta
- 13. Büyük O'nun Özellikleri ve Örnekler
- 14. En Kötü, En İyi ve Ortalama Durum: Sıralı ve İkili Arama
- Örnek Sorular

## 1. Neden Algoritma Tasarlarız?

Önceki derste algoritma tasarımı, akış diyagramları ve sözde kodla algoritmaları ifade etme konuşulmuştu. Algoritma tasarımının bir "zihin jimnastiği" olduğu, amacın problemi verimli biçimde çözmek olduğu da söylenmişti. Bu ders, tasarımın neden bu kadar önemli olduğunu gösteren gündelik bir örnekle başladı.

Elimizde bir mektup veritabanı olsun. Problem basitleştirilmiştir: her satırda 10 kelime, her mektupta 20 satır vardır. Yani her mektupta 200 kelime bulunur ve toplam 3000 mektup vardır. Toplam kelime sayısı $3000 \times 200 = 600000$'dir. Bu kelimeler içinde belirli bir adın (örneğin bir kişi adının) geçtiği yerleri bulmak istiyoruz. Her kelime karşılaştırmasının 1 saniye sürdüğünü varsayalım. İşi kolaylaştırmak için de bütün kelimelerin, sözlük gibi bir veri yapısında A'dan Z'ye sıralı olduğunu kabul edelim (ekrandan, 00:10:00).

İlk akla gelen yöntem baştan başlayıp kelimeleri tek tek karşılaştırmaktır. Aranan ad G harfiyle başlasa bile A, B, C, ... harfleriyle başlayan bütün kelimeler geçilmeli, G'den sonra da bakmaya devam edilmelidir. 600.000 kelimenin her birine bir kez bakıldığı için süre $1 \times 600000$ saniye, yani yaklaşık 166 saattir.

Kelimelerin sıralı olduğunu biliyorsak daha akıllı bir yol vardır. Önce ortadaki kelimeye bakılır. Ortadaki kelime diyelim K harfiyle başlıyor ve aranan ad G ile başlıyor. O zaman sağ tarafa hiç bakmaya gerek kalmaz ve tek karşılaştırmayla 300.000 kelime elenir. Sonra kalanların ortasına bakılır, yine yarısı elenir. Her adımda kalanın yarısını devre dışı bırakmak aslında 2 tabanında logaritma almaktır. Toplam karşılaştırma sayısı $\log_2 600000 \approx 20$, süre de yaklaşık 20 saniyedir.

166 saat ile 20 saniye arasındaki fark, bir çözüm yaklaşımının çalışma süresini ne kadar değiştirebildiğini gösteren çarpıcı bir örnektir.

## 2. Algoritma Tasarım Teknikleri

Hoca, bu tekniklere ayrıntılı girmeyeceğini, yalnız "kulak aşinalığı" olsun diye en yaygın olanları tanıtacağını söyledi. Bunlardan başka teknikler de vardır.

### 2.1 Kaba kuvvet (brute force)

Burada hiçbir şey düşünülmez. Hoca bunu denizcilikteki "bodoslama" deyimine benzetti: hiçbir öngörü kullanmadan dümdüz gitmek. Olabilecek bütün adımlar ya da bütün olasılıklar tek tek denenir. Şifre kırmada hâlâ kullanılır, çünkü şifrenin bir sistematiği yoktur. Uzunluk biliniyorsa büyük harf, küçük harf, rakam ve özel karakterlerin bütün kombinasyonları tek tek denenir. Başka çare olmadığında bu teknik kullanılmak zorunda kalınır.

### 2.2 Açgözlü (greedy) algoritmalar

Açgözlü algoritmalar sonuca yinelemeli olarak, adım adım ilerler. Açgözlü strateji her adımda fırsatçı ya da pragmatist davranmayı söyler: o adımda en çok faydayı, en çok kazancı sağlayan seçim yapılır. Örneğin önünüze biri 3 km, biri 8 km iki yol çıkarsa o adımda 3 km'lik yol seçilir. Bu, toplam maliyeti azaltmaya katkı sağlayabilir.

### 2.3 Böl ve yönet (divide and conquer)

Problemin uzayı, girdi boyutu ya da çalışma alanı çeşitli stratejilerle bölünerek daha küçük problemler elde edilir. Bu küçük problemler çözülür ve çözümler birleştirilir. Yani teknik üç adımdan oluşur: bölme, çözme ve birleştirme (merge). Bellek, fiziksel alan ya da işlemci gücü problemin tamamını bir kerede çözmeye yetmeyebilir. Problem parçalanabilir bir yapıdaysa parçalanır, imkânlara sığan küçük problemler çözülür ve birleştirilerek sonuca ulaşılır.

Böl ve yönetin farklı türleri vardır. Belli stratejilerle bölmek yerine arama ya da çalışma uzayı adım adım azaltılabilir. Girdi başka bir veri yapısıyla ya da başka bir ortamda ifade edilerek de böl ve yönet kurgulanabilir.

### 2.4 Dinamik programlama ve ileri teknikler

Böl ve yönet yöntemleri genellikle özyineleme (recursion) üzerine kurulur. Hoca özyinelemenin "ayrı bir laneti" olduğunu, bunu ileride göreceklerini söyledi. Bunu önlemek ya da uygun problemlerde yinelemeli çözüm geliştirmek için dinamik programlama kullanılır. Hoca bunu böl ve yönetin "aksi istikametinde" çalışan bir teknik olarak tanıttı.

Daha ileri teknikler olarak yinelemeli iyileştirme (iterative improvement) ve geri izleme (backtracking) de vardır. Bu derste hepsi işlenmeyecektir. Bu yöntemler çoğu zaman birlikte ya da art arda kullanılarak algoritmalar tasarlanır.

> **Ek bilgi (derste anlatılmadı):** Hocanın "özyinelemenin laneti" dediği şey büyük olasılıkla aynı alt problemlerin tekrar tekrar çözülmesidir. Örneğin özyinelemeli Fibonacci aynı değerleri defalarca hesaplar. Dinamik programlama alt problem sonuçlarını saklayıp yeniden kullanarak bu tekrarı önler.

## 3. Örnek: OBEB Bulma ve Öklid Algoritması

### 3.1 Ortaokul yöntemi bir algoritma mıdır?

OBEB, ortak bölenlerin en büyüğüdür (İngilizcede greatest common divisor, GCD). İki doğal sayı $m$ ve $n$ verilir, bunların OBEB'i bulunmak istenir. Ortaokulda şöyle yapılırdı:

- $m$ asal çarpanlarına ayrılır.
- $n$ asal çarpanlarına ayrılır.
- $m$ ve $n$'nin bütün ortak asal çarpanları bulunur.
- Ortak asal çarpanların hepsi çarpılır; çarpım OBEB'dir.

Hoca bunun bir algoritma olup olmadığını sordu.

**Soru:** Bu yöntem bir algoritma mıdır? **Cevap (bir öğrenci):** Adımlar sıralı ve sonlu, ama açıklık konusunda sorun var; asal çarpanın nasıl bulunacağı tanımlanmamış. Hoca bu cevabı doğruladı: "asal çarpanları bul" adımı tanımlı değildir. Asal çarpanları bulabilseydik problemi zaten çözmüş olurduk. Bu yüzden ortaokul yöntemine tam bir algoritma denemez. Ortaokulda asal çarpanlara ayırmayı da öğretmek istedikleri için yöntem bu şekilde tasarlanmıştır.

### 3.2 Öklid algoritması

Öklid, bu algoritmayı MÖ 300 dolaylarında Elemanlar (Elements) adlı kitabında tanımlamıştır. Hoca bunu yaklaşık 2500 yıllık bir algoritma olarak andı. Matematik fonksiyonu olarak şöyle yazılır:

$$\text{OBEB}(m, n) = \text{OBEB}(n, m \bmod n)$$

$m \bmod n$, $m$'nin $n$'ye bölümünden kalandır. Bu işlem $n = 0$ olana kadar sürdürülür. $n = 0$ olduğunda kalan $m$, başlangıçtaki iki sayının OBEB'idir.

**Örnek ($60$ ve $24$):** Bu küçük örnek kafadan da çözülebilir: $60 = 6 \cdot 10$, $24 = 6 \cdot 4$; 10 ile 4'ün ortak böleni 2'dir; $6 \cdot 2 = 12$. Öklid ile:

- $\text{OBEB}(60, 24)$: $60 \bmod 24 = 12$ → $\text{OBEB}(24, 12)$
- $24 \bmod 12 = 0$ → $\text{OBEB}(12, 0)$
- $n = 0$ olduğu için sonuç $m = 12$.

Yani 60 ile 24'ün, 24 ile 12'nin ve 12 ile 0'ın OBEB'leri birbirine eşittir ve 12'dir.

**Örnek ($1785$ ve $546$):** Bu sayıları asal çarpanlarına ayırmak zordur. Mod işlemi ise işlemci için birkaç saat çevrimlik bir iştir.

| Adım | $m$ | $n$ | $m \bmod n$ |
|---|---|---|---|
| 1 | 1785 | 546 | 147 |
| 2 | 546 | 147 | 105 |
| 3 | 147 | 105 | 42 |
| 4 | 105 | 42 | 21 |
| 5 | 42 | 21 | 0 |
| son | 21 | 0 | — |

Sonuç: $\text{OBEB}(1785, 546) = 21$ (python ile doğrulandı). Algoritmada tek bir döngü vardır. Döngünün içinde yalnız bir mod işlemi ve atamalar yapılır.

### 3.3 Sözde kod ve akış diyagramı

Slaytta sol tarafta sözde kod, sağ tarafta akış diyagramı vardı (ekrandan, 00:25:00):

```text
Step 1  If n = 0, return m and stop
Step 2  Divide m by n and assign the value of the remainder to r
Step 3  Assign the value of n to m.
        Assign the value of r to n.
        Go to Step 1.
```

Akış diyagramı şöyledir:

- Başla.
- $m, n$ okunur.
- Döngü koşulu: $n \ne 0$.
  - Doğruysa: $r \leftarrow m \bmod n$; $m \leftarrow n$; $n \leftarrow r$; koşula geri dönülür.
  - Yanlışsa: $m$ yazdırılır.
- Bitir.

Hoca geçici $r$ değişkeninin neden gerektiğini açıkladı. $m \leftarrow n$ ataması yapılınca eski $m$ değeri kaybolur. Bu yüzden $m \bmod n$ önce $r$'ye yazılır, sonra $n$'ye aktarılır. 1785 ve 546 örneğinde döngü adım adım ilerler ve beşinci adımda çıkılıp $m$ yazdırılır.

## 4. Örnek: Eratosthenes'in Eleği ile Asal Sayılar

### 4.1 Problem

Bir $n$ sayısı verilir (örneğin 100). 2'den $n$'e kadar bütün asal sayılar nasıl bulunur? Hoca sınıfa fikir sordu. Bir öğrenci, daha önce araştırdığı bir yöntemi hatırladı: 1'den $n$'e kadar bir dizi açılıyor ve bazı sayılar diziden çıkarılıyordu. Hoca bunun meşhur Eratosthenes'in Eleği (Sieve of Eratosthenes) olduğunu söyledi. Slaytta 2'den 100'e kadar sayıların tablosu ve Eratosthenes'in bir portresi vardı (ekrandan, 00:40:00).

### 4.2 Sözde kod

Slayttaki sözde kod şöyledir (ekrandan, 00:30:00):

```text
Input:  Integer n >= 2
Output: n'den küçük eşit asal sayılar

for p <- 2 to n do  A[p] <- p

for p <- 2 to floor(sqrt(n)) do
    if A[p] != 0              // p önceden listeden silinmediyse
        j <- p * p
        while j <= n do
            A[j] <- 0         // asal değil olarak işaretle
            j <- j + p
```

İlk döngü ilklendirmedir: dizinin 2'den $n$'e kadar her gözüne o gözün indisi yazılır. İkinci döngüde, $A[p]$ sıfır değilse $p$ daha önce bir asalın katı olarak silinmemiştir, yani asaldır. Bu durumda $j = p \cdot p$'den başlanır ve $p$'nin bütün katları sıfırlanır.

Hoca çalışmayı adım adım anlattı:

- $p = 2$: 2 silinmemiş. 4, 6, 8, 10, 12, ... sıfırlanır. 100'e kadar 2'nin 49 katı ilk turda silinir.
- $p = 3$: 3 silinmemiş. 3'ün katları (9, 12, 15, ...) silinir.
- $p = 4$: 4 zaten sıfırlanmış, bir şey yapılmaz.
- $p = 5$: 5 silinmemiş. 5'in katları silinir.
- Böyle devam edilir: 6 silinmiş, 7 asal, 8, 9, 10 silinmiş...

### 4.3 Neden $\sqrt{n}$'e kadar?

**Soru (hocanın sorusu):** Dış döngü neden $\sqrt{n}$'e kadar gider? Bir öğrenci asal sayılarla kök arasında bir ilişki olduğunu hatırladı ama nedenini bilmiyordu. Hocanın açıklaması şöyledir: $n = 100$ ise 100, $10 \times 10$ ile oluşturulabilir. $\sqrt{n}$'den küçük bütün asalların katları temizlendiği için $\sqrt{n}$'den sonra asal olmayan bir sayı kalamaz. $\sqrt{n}$'den büyük her bileşik sayının $\sqrt{n}$'den küçük bir çarpanı vardır ve o çarpanın katları silinirken o sayı da silinmiştir. Bu yüzden sonda sıfır olmayan her şey asaldır.

> **Ek bilgi (derste anlatılmadı):** Bir $m = a \cdot b$ bileşik sayısında $a \le b$ ise $a^2 \le m$, yani $a \le \sqrt{m}$ olur. Bu yüzden $m \le n$ olan her bileşik sayının $\sqrt{n}$'den büyük olmayan bir asal çarpanı vardır. Silmenin $p^2$'den başlaması da aynı nedene dayanır: $p^2$'den küçük katlar daha küçük bir asalın katı olarak zaten silinmiştir.

### 4.4 İki farklı akış diyagramı

Slaytta elle çizilmiş iki akış diyagramı vardı (ekrandan, 00:35:00).

- Soldaki akış sözde kodun birebir uygulamasıdır. $N$ okunur; $P$ 2'den $N$'e kadar giderken $A(P) \leftarrow P$ yapılır. Sonra $P$ 2'den $\sqrt{N}$'e kadar giderken $A(P) \ne 0$ ise $J \leftarrow P \cdot P$ yapılır ve iç döngüde $A(J) \leftarrow 0$, $J \leftarrow J + P$ işlemleri yürür. Sonda $A$ yazdırılır.
- Sağdaki akışta sayıların kendisi yerine 0/1 dizisi tutulur. Önce $i$ 2'den $N$'e kadar $A(i) \leftarrow 1$ yapılır. Sonra $A(i) = 1$ ise (yani $i$ "canlı" ise) $J$, $i$'den başlayıp $i \cdot J < N$ olduğu sürece $A(i \cdot J) \leftarrow 0$ yapılır. While yerine yalnız for döngüleri kullanılmıştır.

İki akışın zaman karmaşıklığı benzerdir. Fark bellek tarafındadır: 1 ve 0'lar bit dizisi olarak tutulabilirse sağdaki akış bellek bakımından daha çok optimize edilebilir. Hoca bunun normal bir bayta göre en az 8 kat kazanç sağlayacağını söyledi. Doğrudan bayt ya da integer kullanılırsa bir kazanç yoktur.

Hoca ayrıca iki akış diyagramında da sondaki $A$ yazdırma adımının kabaca gösterildiğini söyledi. Doğrusu, kalan elemanları bir döngü içinde kontrol ederek yazdırmaktır.

> **Ders sonrası not:** Elle çizilmiş akış diyagramlarında iç döngü koşulu `J < N` (solda) ve `i*J < N` (sağda) olarak yazılmıştır. Sözde koddaki `j <= n` koşulu doğrudur. `<` ile $n$'in kendisi bileşik olduğunda silinmez; örneğin $N = 4$ için $p = 2$, $J = 4$ olur, $4 < 4$ yanlış olduğundan 4 asal kalır.

### 4.5 Öğrenci soruları

**Soru:** Bu yöntemin bellek karmaşıklığı çok kötü değil mi? $n$'lik bir alana ihtiyaç var. **Cevap:** Evet, algoritma bir dizi üzerinde çalıştığı için $n$ boyutunda bir alana ihtiyaç duyar. Çok büyük $n$ için (hocanın örneğiyle 10 trilyonluk) bir dizi açmak gerekir. Sağdaki akış bit dizisi kullanarak bunu 8 kat azaltabilir. Daha iyi çözümler de vardır, ama bu yöntem çok basit ve etkilidir. Tek dezavantajı eleman sayısı kadar bellek gerektirmesidir.

**Soru:** Akış diyagramında $A$ dizisi girdi olarak alınmamış; unutulmuş mu? **Cevap:** Hayır. Dizi ilk for döngüsüyle oluşturulur, değişken orada tanımlanır. Dışarıdan bir dizi okumanın anlamı yoktur, çünkü okunacak bir şey yoktur.

### 4.6 Tahtada uygulama: 20'ye ve 30'a kadar

Hoca slayttaki tabloyu kalemle işaretleyerek eleği gösterdi (ekrandan, 00:40:00).

- 20'ye kadar: 2'nin katları (4, 6, 8, 10, 12, 14, 16, 18, 20) silinir. 3'ün katlarından 9 ve 15 silinir (6, 12, 18 zaten silinmiştir). $\sqrt{20} < 5$ olduğu için burada durmak yeterlidir. Kalanlar: 2, 3, 5, 7, 11, 13, 17, 19.
- 30'a kadar: 2'nin katları silinir. 3'ün katlarından ayrıca 21 ve 27 silinir. 5'in katlarına geçilir: 10, 15, 20 zaten silinmiştir, 25 silinir. Kalanlar: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29 (python ile doğrulandı).

Hoca internetteki animasyonlara da bakmayı önerdi.

## 5. Algoritma Analizi Nedir, Neden Yapılır?

Hoca, algoritma analizinin başlı başına bir disiplin olduğunu ve önümüzdeki yıl bu serinin üçüncü dersi olarak ayrıca alınacağını söyledi. Bu derste yalnız algoritmaları değerlendirmeye yetecek kadar temel performans incelemesi yapılacaktır.

Algoritma analizi, algoritmaların başarımlarını (performanslarını) analiz etmeyi sağlayan araçlar sunan bir çalışma alanıdır. Farklı algoritmaların performansları nasıl karşılaştırılır, nasıl analiz edilir sorularına araç üretir. Algoritmalar önce tasarlanır, sonra gerçeklenir ve analiz edilir. Analizin nedenleri şunlardır:

- Algoritmanın performansını ölçmek: ne kadar hızlı ya da ne kadar az yer kaplayarak çalıştığını ölçen bir metrik sistemine ihtiyaç vardır.
- Farklı çözüm yöntemlerini aynı şartlar altında karşılaştırmak.
- Verilen iyi bir çözümün daha iyileştirilip iyileştirilemeyeceğini, yani bugünkü teknoloji ve şartlarda olabileceklerin en iyisi olup olmadığını teorik olarak ortaya koymak.

## 6. Empirik ve Teorik Analiz

Karşılaştırma için iki temel yöntem vardır: gözleme dayalı empirik analiz ve teorik analiz.

### 6.1 Empirik analiz

Elimizde A, B ve C adlı üç sıralama algoritması olsun. Bunlar bir programlama diliyle gerçeklenir ve bilgisayarda çalıştırılır. Başlangıç ve bitiş zamanları arasındaki fark işletim süresidir. Örneğin en hızlısının 10 saniyeyle C olduğu görülür. Ama bu yöntem her zaman doğru sonuç vermez, çünkü aslında algoritma değil, algoritmanın gerçeklemesi ve çalışma ortamının o anki durumu ölçülmüştür. Başarımı etkileyen etkenler şunlardır:

- **Kodlama kalitesi:** Asal sayı örneğinde biri 4 baytlık integer kullanır, diğeri bit dizileriyle kodlar. Bit işlemleriyle çalışan daha hızlı olur. Daha kötü bir algoritma, kodlama kalitesi yüzünden daha iyi sonuç verebilir.
- **Bilgisayarın o anki durumu:** Aslında çok verimli çalışan bir algoritma ölçülürken işletim sistemi arka planda dosyaları indeksliyor olabilir. İşlemcinin tamamı algoritmaya verilmez, disk erişiminin bir kısmı başka işlere gider ve süre uzun çıkar. Daha kötü bir algoritma ise sistem boşken ölçülüp daha hızlı görünebilir.
- **Veri özellikleri:** integer ya da bit gibi veri gösterimine dayanan iyileştirmeler.
- **Programlama dili:** C'de matris devriği iç içe iki döngüyle alınırken MATLAB'de tek bir operatörle, neredeyse sabit sürede alınabilir. Bu, dilin avantajıdır ve algoritmayla ilgisi yoktur.

Empirik yöntem bir fikir verebilir ama kesin karşılaştırma için doğru yöntem değildir. Karşılaştırma bilgisayarın, verinin ve programlama dilinin özelliklerinden soyutlanmalıdır.

### 6.2 Teorik analiz

Teorik algoritma analizi yöntemleri, bir algoritmanın başarımını gerçekleme, kodlama, çalışma ortamı ve veriden bağımsız olarak değerlendirmeyi sağlayan matematiksel yöntemlerdir. Akışta maliyet yaratan bütün noktalar belirlenir. Bu maliyet kalemleri büyüme fonksiyonları (growth function) ve onların mertebesi cinsinden ifade edilir. Karşılaştırma yalnız matematiksel fonksiyonlara ve katsayılarına dayandığı için kimseye "iltimas geçmeyen" adil bir karşılaştırmadır. A, B ve C algoritmalarının büyüme fonksiyonları çıkarıldıktan sonra grafikleri çizilir ve girdi 1, 5 ya da 5 milyar olduğunda nasıl davrandıkları somut olarak karşılaştırılır.

## 7. Algoritmaların İşletim Süresi: Maliyet Hesabı

### 7.1 Tek işlem ve art arda işlemler

Bir algoritmadaki her işlemin bir maliyeti vardır ve her işlem belirli, sabit bir sürede tamamlanır (ekrandan, 01:05:00). `count = count + 1;` satırında bir toplama ve bir atama vardır. Değer bir yazmaçta (register) tutulur, bir makine komutuyla sabit bir değer eklenir ve sonuç bellekte `count`'un adresine yazılır. Bu birkaç adımlı bir iştir ama sabit süre gerektirir.

```c
count = count + 1;   // Maliyet: c1
sum = sum + count;   // Maliyet: c2
```

İkinci satırda da bir toplama ve bir atama vardır, ama bu kez sabit değer değil, bir değişkenin değeri eklenir. Bu değerin de okunup yazmaca alınması gerekir. Bu yüzden iki satırın maliyeti birebir aynı değildir ve ikincisine $c_2$ denir. Toplam maliyet $c_1 + c_2$'dir. Hoca, yapılan bütün işin özünde maliyet kalemlerini bu düzeye kadar indirgemek olduğunu söyledi.

### 7.2 Karar yapısı (if/else)

Bir if komutunda karşılaştırma her durumda bir kez çalışır: maliyet $c_1$. Şart doğruysa then bloğu çalışır (maliyet $c_2$). Şart yanlışsa else bloğu çalışır (maliyet $c_3$). Örnekte bir dal değişkene $-n$, diğer dal $n$ atıyordu. <!-- BELİRSİZ: if örneğinin tam kodu karede görülmedi. --> Toplam maliyet olabilecek en uzun çalışmaya göre hesaplanır:

$$T = c_1 + \max(c_2, c_3)$$

### 7.3 Basit döngü

Slayttaki örnek şöyledir (ekrandan, 01:10:00):

| Satır | Maliyet | Tekrar |
|---|---|---|
| `i = 1;` | $c_1$ | 1 |
| `sum = 0;` | $c_2$ | 1 |
| `while (i <= n) {` | $c_3$ | $n+1$ |
| `i = i + 1;` | $c_4$ | $n$ |
| `sum = sum + i;` | $c_5$ | $n$ |

İlk değer atamaları birer kez yapılır. `i <= n` karşılaştırması 1'den $n$'e kadar, $n$ dahil, $n$ kez döngüye girmek için yapılır. Bir kez daha da koşulun bozulduğunu tespit edip çıkmak için yapılır. Bu yüzden $n+1$ kezdir. Döngünün içi $n$ kez çalışır.

$$T(n) = c_1 + c_2 + (n+1)c_3 + n c_4 + n c_5$$

Burada sabitler ve $n$'e bağlı terimler vardır. $c_3 + c_4 + c_5$ toplamı da başka bir sabittir. Sonuç: bu algoritmanın süresi $n$ ile doğru orantılıdır (doğrusal). Girdi 100 ise 100 mertebesinde, 10.000 ise 10.000'in katı kadar maliyet ödenir.

### 7.4 İç içe döngü

Slayttaki örnek şöyledir (ekrandan, 01:15:00):

| Satır | Maliyet | Tekrar |
|---|---|---|
| `i=1;` | $c_1$ | 1 |
| `sum = 0;` | $c_2$ | 1 |
| `while (i <= n) {` | $c_3$ | $n+1$ |
| `j=1;` | $c_4$ | $n$ |
| `while (j <= n) {` | $c_5$ | $n(n+1)$ |
| `sum = sum + i;` | $c_6$ | $n \cdot n$ |
| `j = j + 1;` | $c_7$ | $n \cdot n$ |
| `}` | | |
| `i = i + 1;` | $c_8$ | $n$ |
| `}` | | |

Dış döngünün gövdesindeki her şey tekrar sayısı olarak başına $n$ çarpanını alır. İç döngünün koşulu her dış turda $n+1$ kez sınanır; bu yüzden $1 \cdot (n+1)$ değil, $n(n+1)$ olur. İç gövde de $n \cdot n$ kez çalışır.

$$T(n) = c_1 + c_2 + (n+1)c_3 + n c_4 + n(n+1)c_5 + n^2 c_6 + n^2 c_7 + n c_8 = An^2 + Bn + C$$

Hoca bunu tahtada $An^2 + Bn + C$ diye topladı. Burada artık $n^2$ mertebesinde bir bileşen vardır: 10 girdi için 100, 1000 girdi için 1 milyon, 1 milyon girdi için $10^{12}$ işlem. Sayısal karşılaştırmada katsayılar 1 alınırsa $n = 10$ için $100 + 10 = 110$, $n = 1000$ için $1.000.000 + 1000$ olur. Karesel bileşen varken doğrusal bileşenin "esamesi okunmaz". Bu yüzden süre doğrudan $n^2$ ile orantılı kabul edilir.

> **Ders sonrası not:** Hoca burada $n^2$ büyümesini "üstel mertebede büyüyen, yani kvadratik" diye niteledi; aynı ifadeyi büyüme oranı karşılaştırmasında da kullandı. Doğrusu: $n^2$ polinom (karesel) büyümedir. Üstel büyüme $2^n$ gibi, değişkenin üste çıktığı fonksiyonlardır.

### 7.5 Genel kurallar

Seçim, döngü ve karar yapılarının maliyet kuralları şöyle özetlendi:

- **Döngüler:** Bir döngünün işletim süresi en fazla, yineleme sayısı çarpı döngü içindeki komutların toplam işletim süresidir.
- **İç içe döngüler:** En içteki bloktaki komutların toplam süresi, bütün döngülerin yineleme sayılarının çarpımıyla çarpılır.
- **Art arda komutlar:** Her komutun süresi toplanır. En maliyetli işlem algoritmanın en büyük dert noktasıdır.
- **If/else:** Then ve else bloklarından hangisi daha çok zaman gerektiriyorsa onun süresine karşılaştırma maliyeti eklenir. Teorik olarak bundan fazla süreye ihtiyaç duyulmaz.

## 8. Büyüme Oranı Kavramı

Her algoritmayı satır satır maliyet yazarak tam polinom halinde ifade etmek her zaman tercih edilmez. Ayrıca $n^2$ varken $n$ bileşeni sonucu pek etkilemez. Bu yüzden algoritmalar büyüme oranlarıyla ifade edilir.

Bir algoritmanın zaman gereksinimi problem boyutunun fonksiyonu olarak ölçülür. Problem boyutu uygulamaya bağlıdır: eleman sayısı, aranacak listedeki eleman sayısı gibi. Problem boyutu $n$ olsun:

- A algoritması $n^2/5$ birim zamanda çalışsın.
- B algoritması $5n$ birim zamanda çalışsın.

$n$'in küçük değerleri için A daha başarılıdır. Ama $n = 10^6$ olduğunda A $10^{12}/5 = 2 \times 10^{11}$ (200 milyar) işlem yaparken B yalnız $5 \times 10^6$ işlem yapar. Belli bir değerden sonra ne yapılırsa yapılsın A başarısız olur. Asıl önemli olan, problem boyutu arttıkça zaman gereksiniminin ne kadar hızlı arttığıdır. A $n^2$ ile, B $n$ ile orantılıdır. Bir algoritmanın bu oransal zaman gereksinimine **büyüme oranı** denir. Algoritmalar büyüme oranları cinsinden ifade edilip karşılaştırılır.

### 8.1 Grafik üzerinde

Slayttaki grafikte yatay eksen giriş verisi $N$, dikey eksen çalışma zamanı $T(N)$'dir (ekrandan, 01:25:00). Algoritma 1 doğrusal ($n$), Algoritma 2 karesel ($n^2$) büyür. İki eğri $N = 1000$'de kesişir (başa baş noktası). Bu noktanın solunda Algoritma 2 daha aşağıdadır, yani daha iyi görünür. Ama grafiğin sol tarafıyla pek ilgilenilmez. Önemli olan ucu açık sağ taraftır: girdi 5 milyon olduğunda doğrusal algoritma kabul edilebilir kalırken karesel olan çok yükseklere çıkar. Algoritma 2 sağ tarafta her zaman daha kötü kalacağı için Algoritma 1 tercih edilir.

### 8.2 Sayısal karşılaştırma

Hoca aynı iki algoritma için sayısal bir tablo da gösterdi. <!-- BELİRSİZ: bu tablo karede görülmedi; değerler altyazıdan alındı ve birbiriyle tutarlı ($T_1 = n/1000$, $T_2 = n^2/10^6$ saniye). -->

| $n$ | $T_1$ (doğrusal) | $T_2$ (karesel) |
|---|---|---|
| 10 | $10^{-2}$ s | $10^{-4}$ s |
| 100 | $10^{-1}$ s | $10^{-2}$ s |
| 1000 | 1 s | 1 s |
| 10.000 | 10 s | 100 s |
| 100.000 | 100 s | 10.000 s (≈ 2,8 saat) |
| 1.000.000 | 1000 s | $10^6$ s |

$T_1$ her adımda bir sıfır, $T_2$ iki sıfır ekleyerek artar. 100.000 girdide biri 2 dakikanın altında, diğeri yaklaşık 2,8 saatte biter. 1 milyonda fark bin kattır. Saniyenin altındaki küçük $n$ değerlerinde aradaki fark ihmal edilebilir; tablonun o kısmı önemli değildir.

## 9. Yaygın Büyüme Oranları

Slayttaki tablo şöyledir (ekrandan, 01:30:00):

| Fonksiyon | Büyüme oranı ismi |
|---|---|
| $C$ | Sabit |
| $\log N$ | Logaritmik |
| $\log^2 N$ | Logaritmik kare |
| $N$ | Doğrusal |
| $N \log N$ | Doğrusal logaritmik |
| $N^2$ | İkinci derece (kare) |
| $N^3$ | Kübik |
| $2^N$ | Üstel |
| $N!$ | Faktöriyel |

- **Sabit ($C$):** Girdi ne kadar büyük olursa olsun algoritma sabit sürede sonuç üretir. Böyle bir algoritma yazılabiliyorsa çok iyidir.
- **Logaritmik ($\log n$):** Sabitten sonra olabilecek en iyi, en yavaş büyümedir. $\log^2 n$, logaritmanın karesi oranında artıştır. Bunun üstünde $\sqrt{n}$ da görülebilir.
- **Doğrusal ($n$):** 45 derecelik bir doğru gibidir. $n$ ne kadar büyürse çalışma zamanı da o kadar büyür.
- **Doğrusal logaritmik ($n \log n$, linearitmik):** Doğrusaldan hızlı, ama karesel ve kübikten çok daha makul bir büyümedir.
- **Karesel ($n^2$):** Bazı problemlerde mecburen katlanılan bir orandır.
- **Kübik ($n^3$):** 1000 girdi için 1 milyar, 10.000 girdi için trilyonlarca işlem gerekir. Tehlikelidir.
- **Üstel ($2^n$):** Özyinelemeli Fibonacci hesabında görülecektir. Hoca satranç tahtasının her karesine bir öncekinin iki katı pirinç koyma hikâyesini hatırlattı: 64. karede $2^{64}$'e ulaşılır. Bunlar beklenebilir süreler değildir.
- **Faktöriyel ($n!$):** Daha da kötüdür. 10.000 girdi için 10.000! işlem gerekir.

### 9.1 Grafik

Slayttaki grafikte $n$ ve $N$ eksenleri 0-100 aralığındadır (ekrandan, 01:35:00). Sabit (1) yatay bir çizgidir; büyümediği için en güzelidir. $\log_2 n$ çok yavaş büyür. İkili arama gibi yöntemlerin tercih edilme nedeni budur. $\sqrt{n}$ biraz üstündedir. $n$ (yeşil) 45 derecelik bir doğrudur. $n \log_2 n$ daha hızlı artar ama $n^2$'den çok yavaştır. $n^2$, $n = 10$'da 100'e ulaşır. $2^n$ "uzaya roket yollar gibi" neredeyse eksene paralel çıkar. $n!$ en hızlı büyüyen, en tehlikeli orandır.

Hoca çizdiği renklerle şunu özetledi: $1$, $\log n$, $n$ rahatça kabul edilebilir. $n \log n$ kabul sınırları içindedir. $n^2$ "kırmızı çizgi"dir. Ötesi alarm noktalarıdır ve polinom zamanında çözülemeyen problemler olarak karşımıza çıkar.

## 10. Döngülerin Büyüme Oranları

Sonraki algoritmalarda sık görülecek döngü tipleri incelendi (ekrandan, 01:40:00).

### 10.1 Tek döngüler

- `for(i=0; i<1000; i++)`: 1000 adım, $f(n) = n$ (doğrusal).
- `for(i=0; i<1000; i+=2)`: 500 adım, $f(n) = n/2$. Mertebe hâlâ $n$'dir (doğrusal). $1/2$ katsayısı sayesinde yarı yarıya daha az iş yapılır.
- `for(i=1; i<=1000; i*=2)`: Burada 0'dan başlanamaz, çünkü 0 hep 0 kalır ve sonsuz döngüye girilir. $i$ sırasıyla 1, 2, 4, 8, 16, 32, 64, 128, 256, 512 değerlerini alır. 1024 şartı bozar. Toplam 10 adım yapılır (python ile doğrulandı). $n = 1000$ iken yalnız 10 yineleme: $f(n) = \log n$ (logaritmik).

**Soru:** Algoritmalarda $\log n$ denince hep 2 tabanı mı düşünülmeli? **Cevap:** Evet. Bütün işlemler temelde ikilik tabanda yapıldığı için, aksi belirtilmedikçe karmaşıklıklardaki $\log n$ 2 tabanındadır ve taban yazılmaz. Özel durumlarda 3 tabanında logaritma görülebilir. Ortalama durum gibi ayrıntılı analizlerde $3/2$ gibi katsayılar da çıkabilir. Bu aşamada önemli olan doğrusal, karesel, kübik ya da logaritmik olmasıdır.

### 10.2 İç içe döngüler

- **İki tam döngü:** Dıştaki 0'dan 1000'e, içteki 0'dan 1000'e birer birer artar. $1000 \times 1000$, yani $f(n) = n^2$ (karesel).
- **İçteki döngü $i$'ye kadar:** Dış döngü 0'dan 1000'e, içteki 0'dan $i$'ye (`j < i`) gider. İç döngü önce 0'a, sonra 1'e, 2'ye, ... en son 1000'e kadar gider. Hoca bunu bir kare üzerinde çizdi: tam döngüde karenin tamamı taranırken burada yalnız üçgen yarısı taranır. İç döngü ortalama $(n+1)/2$ kez, dış döngü $n$ kez çalışır:

$$f(n) = \frac{n(n+1)}{2} = \frac{1}{2}n^2 + \frac{1}{2}n$$

Mertebe yine $n^2$'dir ama yarı hızla büyür. Buna **bağımlı karesel** (bağımlı kvadratik) denir: kare mertebesindedir ama katsayısı 1'den küçüktür.

> **Ek bilgi (derste anlatılmadı):** Tam olarak `for(i=0;i<1000;i++) for(j=0;j<i;j++)` için iç gövde $\sum_{i=0}^{999} i = 999 \cdot 1000/2 = 499500$ kez çalışır (python ile doğrulandı). Hocanın $n(n+1)/2$ ifadesi döngüler 1'den $n$'e, $j \le i$ olacak biçimde yazıldığında tam değerdir. İki durumda da mertebe $n^2$'dir.

- **Doğrusal dış döngü, çarpımsal iç döngü:** Dıştaki 0'dan 1000'e birer birer, içteki 1'den 1000'e ikiyle çarparak gider. Dıştan $n$, içten $\log n$ gelir: $f(n) = n \log n$. Buna doğrusal logaritmik ya da bazı kaynaklarda **linearitmik** denir.

## 11. Büyük O Gösterimi

Bir algoritma $g(n)$ büyüme oranı fonksiyonuyla doğru orantılı bir zaman gerektiriyorsa, algoritmanın $g(n)$ seviyesinde olduğu söylenir ve $O(g(n))$ diye gösterilir. Örneğin $f(n) = n^2$ ise $O(n^2)$, doğrusal logaritmik ise $O(n \log n)$ yazılır. Büyük harf O kullanıldığı için buna büyük O gösterimi (big O notation) denir. Kitaplarda farklı yazı tipleriyle (örneğin el yazısı biçiminde $\mathcal{O}$) de görülebilir; hepsi aynı şeydir. Bir algoritma $n^2$ ile orantılıysa $O(n^2)$ ("O $n$ kare"), $n$ ile orantılıysa $O(n)$ ("O $n$") yazılır.

**Soru:** Büyük O varsa küçüğü de var mı? **Cevap:** Evet, var. Hoca bunu biraz sonra, yalnız ne olduğunu bilsinler diye anlatacağını söyledi (bkz. 12.4).

Sabit büyüme büyük O gösteriminde $O(1)$ diye yazılır. Büyük O gösterimi katsayı içermediği için sabit $C$ yerine 1 kullanılır. Slayttaki açıklamalar şöyledir (ekrandan, 02:05:00):

- $O(1)$: Zaman gereksinimi sabittir ve problem boyutundan bağımsızdır.
- $O(\log_2 n)$: Logaritmik algoritmaların zaman gereksinimi boyut artışından daha yavaş artar. Örneğin 1000 adımlık bir döngü için yalnız 10 yineleme yapılır.
- $O(n)$: Doğrusal algoritmanın zaman gereksinimi boyut artışına paralel artar.
- $O(n \log_2 n)$: Zaman gereksinimi doğrusal algoritmadan çok daha hızlı artar.
- $O(n^2)$: İkinci dereceden bir algoritmanın zaman gereksinimi problem boyutuna göre süratle artar.
- $O(n^3)$: Üçüncü dereceden bir algoritmanın zaman gereksinimi, ikinci dereceden olandan çok daha yüksek süratle artar.
- $O(2^n)$: Üssel bir algoritmanın zaman gereksinimi, algoritmanın kullanışlı olmasının önüne geçecek şekilde aşırı yüksek süratle artar.

### 11.1 $N = 10.000$ için karşılaştırma

<!-- BELİRSİZ: bu slayt karede görülmedi; değerler ve tahmini süreler altyazıdan alındı. -->

| Gösterim | Yineleme sayısı | Tahmini süre |
|---|---|---|
| $O(\log n)$ | ≈ 13 | mikrosaniyeler |
| $O(n)$ | 10.000 | saniyeler |
| $O(n \log n)$ | ≈ $14 \times 10.000 = 140.000$ | saniyeler |
| $O(n^2)$ | $10^8$ | dakikalar |
| $O(n^3)$ | $10^{12}$ | saatler |
| $O(2^n)$ | $2^{10000}$ | ölçülemez ("felaket") |
| $O(n!)$ | $10000!$ | kabul edilemez ("ölümcül") |

$\log_2 10000 \approx 13{,}3$'tür. Hoca $n \log n$ satırında 14'e yukarı yuvarladığını söyledi. Faktöriyel karmaşıklık, bir çözüm uzayında bütün kombinasyonlar üzerinden kapsamlı (exhaustive) arama yapıldığında ortaya çıkabilir. Küçük $n$ için kabul edilebilirse kullanılabilir. Ama genellikle algoritmalar daha verimli tasarlanarak bu oranlar aşağı çekilmeye çalışılır.

### 11.2 Farklı $n$ değerleri için karşılaştırma

Slayttaki tablo şöyledir (ekrandan, 02:10:00):

| Fonksiyon | 10 | 100 | 1.000 | 10.000 | 100.000 | 1.000.000 |
|---|---|---|---|---|---|---|
| $1$ | 1 | 1 | 1 | 1 | 1 | 1 |
| $\log_2 n$ | 3 | 6 | 9 | 13 | 16 | 19 |
| $n$ | 10 | $10^2$ | $10^3$ | $10^4$ | $10^5$ | $10^6$ |
| $n \log_2 n$ | 30 | 664 | 9.965 | $10^5$ | $10^6$ | $10^7$ |
| $n^2$ | $10^2$ | $10^4$ | $10^6$ | $10^8$ | $10^{10}$ | $10^{12}$ |
| $n^3$ | $10^3$ | $10^6$ | $10^9$ | $10^{12}$ | $10^{15}$ | $10^{18}$ |
| $2^n$ | $10^3$ | $10^{30}$ | $10^{301}$ | $10^{3010}$ | $10^{30103}$ | $10^{301030}$ |

$n$ onlardan milyonlara çıkarken $\log_2 n$ hâlâ 20'nin altındadır. $n \log n$, $10^6$-$10^7$ mertebesine çıkar ama yine kabul edilebilir. $n^3$'te $10^{18}$'ler görülür. $2^n$'de 1 milyon girdi için $10^{301030}$'a çıkılır; böyle bir algoritma "dünyanın sonuna kadar" çalışır.

## 12. Algoritma Seviyesi: Biçimsel Tanım, Omega ve Theta

### 12.1 Büyük O'nun tanımı

Bir algoritmanın bütün maliyetleri hesaplanınca büyüme oranı fonksiyonu şöyle çıkmış olsun (ekrandan, 02:15:00):

$$f(n) = n^2 - 3n + 10$$

Her $n \ge n_0$ için

$$k \cdot n^2 > n^2 - 3n + 10$$

olacak şekilde $k$ ve $n_0$ sabitleri bulunabiliyorsa algoritma $n^2$ seviyesindedir. $k = 3$ ve $n_0 = 2$ ile her $n \ge 2$ için $3n^2 > n^2 - 3n + 10$'dur. Dolayısıyla algoritma $n \ge n_0$ olduğunda $k n^2$ birim zamandan fazlasına gerek duymaz ve seviyesi $O(n^2)$ olur.

Kontrol (ara adım eklendi): $n = 2$ için $3 \cdot 4 = 12 > 4 - 6 + 10 = 8$. $n = 1$ için $3 > 8$ yanlıştır. Bu yüzden $n_0 = 1$ seçilemez, $n_0 = 2$ uygundur (python ile doğrulandı).

Hoca bunu bir grafikle anlattı. $n_0$'dan önceki bölge ihmal edilir. $n_0$'dan sonra $3n^2$ eğrisi her zaman $n^2 - 3n + 10$'un üstünde kalır. Fonksiyon bu tavana ne kadar yaklaşırsa yaklaşsın onu asla geçemez. Üst limit, yani gidilebilecek en kötü durum, $n^2$ mertebesindedir. Büyük O gösteriminin "kalbi ve özü" budur: kendi fonksiyonunuzu, $n_0$'dan sonraki bütün $n$ değerleri için sizi her zaman yukarıdan sınırlayan bir fonksiyonla sınırlamak.

$k$'nın değeri önemli değildir. 2, 3 ya da 1,5 olabilir. Böyle bir $k$ bulunabiliyorsa yeterlidir. Hoca, örneğin $n_0 = 3$ için $k = 2$'nin de sağlanabileceğini, farklı $k$ ve $n_0$ çiftleri bulunabileceğini söyledi. Bu yüzden büyük O'nun içine $3n^2$ ya da $kn^2$ yazılmaz, yalnız $O(n^2)$ yazılır.

### 12.2 Sıkı üst sınır

**Soru (hocanın kendi sorusu):** $n^2 - 3n + 10$, belli bir değerden sonra $0{,}5\,n^3$'ü de geçemez. O zaman bu algoritma $O(n^3)$ müdür? **Cevap:** Evet, aynı zamanda $O(n^3)$'tür. $O(2^n)$ olduğu da doğrudur. Ama aradaki "makası" çok açmak istenmez, yoksa her şeye $O(n!)$ deyip geçilebilirdi. Amaç, fonksiyona yaklaşabildiği kadar yaklaşan ama onu asla geçmeyen sıkı bir üst sınır bulmaktır. Hoca bunu bir "tavan fiyat" (price cap) benzetmesiyle anlattı: büyük O ile bulunan şey, yaklaşılabilecek ama asla aşılamayacak bir tavandır.

### 12.3 Omega ve Theta

Hoca, bu kısmın dersin kapsamında olmadığını, ama "başka sınırlar yok mu?" sorusu akla gelebileceği için anlattığını söyledi.

**Omega (alt sınır):** A algoritmasının $n \ge n_0$ boyutundaki bir problemi çözmek için asgari $k \cdot g(n)$ birim zamana ihtiyaç duyacağı şekilde $k$ ve $n_0$ sabitleri bulunabiliyorsa A'nın omega $g(n)$ seviyesinde olduğu söylenir ve $\Omega(g(n))$ diye gösterilir (ekrandan, 02:25:00):

$$f(n) \ge k \cdot g(n), \quad \text{her } n \ge n_0 \text{ için}$$

Büyük O'da $k\,g(n) \ge f(n)$ yazılmıştı; omegada eşitsizlik ters yöndedir. Omega alttan sınırlar: algoritma ne yaparsa yapsın bundan daha aşağıya düşemez. Örneğin $\Omega(n)$ ile sınırlanmış bir algoritma en az $n$ mertebesinde işlem yapmak zorundadır. Hoca bunu "ağzımla kuş tutsam bundan daha iyi olamam" diye anlattı.

**Theta (iki yönlü sınır):** Algoritmanın $n \ge n_0$ boyutundaki bir problemi çözmek için asgari $k_1 g(n)$, azami $k_2 g(n)$ birim zamana ihtiyaç duyacağı şekilde sabitler bulunabiliyorsa algoritma $\Theta(g(n))$ seviyesindedir:

$$k_1\, g(n) \le f(n) \le k_2\, g(n), \quad \text{her } n \ge n_0 \text{ için}$$

Hoca theta'nın küçüğünün olmadığını söyledi; theta yalnız thetadır.

Slayttaki üç grafik şöyledir (ekrandan, 02:30:00):

- (a) $f(n) = \Theta(g(n))$: $n_0$'dan sonra $f(n)$, $c_1 g(n)$ ile $c_2 g(n)$ arasında sıkışır.
- (b) $f(n) = O(g(n))$: $n_0$'dan sonra $f(n)$, $c\,g(n)$'nin altında kalır. $n_0$'dan önceki dalgalı bölge "kararsız bölge"dir ve ilgilenilmez.
- (c) $f(n) = \Omega(g(n))$: $n_0$'dan sonra $f(n)$, $c\,g(n)$'nin üstünde kalır.

Slayttaki özet: $O$ fonksiyonu üstten, $\Omega$ alttan bağlar; $\Theta$ hem alttan hem üstten bağlar. Başka açıdan: $\Theta(n)$ için $O(n) \ge f(n) \ge \Omega(n)$ olur.

> **Ders sonrası not:** Hoca $O$'yu "en kötü çalışma zamanı", $\Omega$'yı "en iyi çalışma zamanı", $\Theta$'yı "ortalama çalışma zamanı" olarak eşleştirdi. Doğrusu: bu üç gösterim bir fonksiyonun üst, alt ve sıkı asimptotik sınırlarıdır. En kötü, en iyi ve ortalama durum ise girdiye göre farklı süre fonksiyonlarıdır ve her biri $O$, $\Omega$ ya da $\Theta$ ile ifade edilebilir. Örneğin sıralı aramanın en kötü durumu $\Theta(n)$'dir. Hoca da dersin sonunda büyük O'nun en iyi ve en kötü durumları ifade etmek için kullanılabileceğini gösterdi.

### 12.4 Küçük o ve küçük omega

Tanımlardaki $\ge$ yerine $>$ konursa sırasıyla küçük $o$ ve küçük $\omega$ gösterimleri elde edilir (ekrandan, 02:30:00). Hoca bunların çok kullanılmadığını söyledi. Bu derste önemli olan büyük O'dur: tavandan sınırlayan, "bundan daha kötü olamam" çizgisi. Gerçek algoritma analizinde $\Omega$ ve özellikle $\Theta$ daha sık kullanılır.

### 12.5 $2^n$ ve $n!$ örnekleri

Bir soru üzerine hoca örnekler verdi:

- $2^n$'e örnek: özyinelemeli Fibonacci. Nasıl $2^n$'e çıktığı, özyinelemeli algoritmaların analizi konusunda gösterilecektir.
- $n!$'e örnek: olabilecek bütün permütasyonları ya da kombinasyonları oluşturup içlerinde bir değeri sırayla aramak. Hoca, bir sayıyı sürekli rastgele tahmin ederek bulmaya çalışmayı da benzer bir örnek olarak verdi.

## 13. Büyük O'nun Özellikleri ve Örnekler

### 13.1 Özellikler

Slayttaki kurallar şöyledir (ekrandan, 02:35:00):

1. **Düşük seviyeli terimler göz ardı edilebilir.** Bir algoritma $O(n^3 + 4n^2 + 3n)$ ise aynı zamanda $O(n^3)$'tür. Büyüme oranı fonksiyonu olarak yalnız en yüksek seviyeli terim kullanılır. Büyük O bir tavandır; $n^3$ varken $n^2$ ve $n$'e kimse bakmaz.
2. **Sabit bir çarpan göz ardı edilebilir.** Bir algoritma $O(5n^3)$ ise aynı zamanda $O(n^3)$'tür.
3. **Büyüme oranı fonksiyonları birleştirilebilir.** $O(f(n)) + O(g(n)) = O(f(n) + g(n))$. Örneğin önce sıralayıp sonra arayan iki adımlı bir algoritma tek bir O içinde yazılabilir. Bir algoritma $O(n^3) + O(4n^2)$ ise aynı zamanda $O(n^3 + 4n^2)$, dolayısıyla $O(n^3)$ olur. Çarpma için de aynı kural geçerlidir. Çarparken derecelere dikkat edilmelidir: örneğin $n^3$ ile $n^2$ çarpılınca $n^5$ elde edilir.

Hoca bu noktada tekrar vurguladı: $n^3$ olan bir algoritma aynı zamanda $O(2^n)$ ve $O(n!)$'dir, ama bu sınırlar gevşektir ve algoritmanın başarısı hakkında bilgi vermez. $O(n \log n)$ demek, algoritmanın $n \log n$'in üstüne çıkmadığını, yani hiçbir zaman $n^2$ kadar karmaşık olmadığını garanti etmek demektir.

### 13.2 Örnek 1: Basit döngü

Önceki basit döngünün maliyeti $c_1 + c_2 + (n+1)c_3 + n c_4 + n c_5$ idi. $n$ katsayılı terimler bir araya, sabit terimler bir araya toplanırsa:

$$T(n) = (c_3 + c_4 + c_5)\,n + (c_1 + c_2 + c_3) = an + b$$

Çalışma zamanı fonksiyonları genelde $T$ (time) ile gösterilir. Büyük O'da küçük terim $b$ atılır, kalan $an$'deki $a$ katsayısı da atılır. Sonuç: $O(n)$.

### 13.3 Örnek 2: İç içe döngü

Önceki iç içe döngüde $n^2$'nin katsayısı $c_5 + c_6 + c_7$, $n$'nin katsayısı $c_3 + c_4 + c_5 + c_8$, sabit terim $c_1 + c_2 + c_3$ idi. Düşük dereceli terimler ve katsayı atılır. En kötü durum karmaşıklığı $O(n^2)$'dir.

### 13.4 Örnek 3: Üç iç içe döngü

Slayttaki örnek şöyledir (ekrandan, 02:40:00):

```c
for (i=1; i<=n; i++)
    for (j=1; j<=i; j++)
        for (k=1; k<=j; k++)
            x=x+1;
```

$$T(n) = \sum_{i=1}^{n}\sum_{j=1}^{i}\sum_{k=1}^{j} c_1$$

Dış döngü $n$ kez döner. İkinci döngü üçgen biçiminde ortalama $(n+1)/2$ kez, üçüncü döngü de yine yaklaşık $(n+1)/2$ kez döner. Sonuçta $n \cdot n \cdot n$ mertebesinde bir terim çıkar; başka bileşenler de çıkar ama en yüksek mertebeli terim alınır ve katsayısı atılır. Algoritmanın büyüme oranı fonksiyonu $O(n^3)$'tür. Döngüler aslında yarısı kadar gezse de üst sınır olarak biraz daha kötüsü tercih edilmiş olur.

> **Ek bilgi (derste anlatılmadı):** Toplam tam olarak hesaplanırsa $T(n) = c_1 \cdot \frac{n(n+1)(n+2)}{6}$ çıkar. Örneğin $n = 10$ için iç gövde 220 kez çalışır (python ile doğrulandı). Baş terim $n^3/6$ olduğu için sonuç $O(n^3)$ ile tutarlıdır.

## 14. En Kötü, En İyi ve Ortalama Durum: Sıralı ve İkili Arama

### 14.1 Değerlendirme

Bir algoritma aynı boyuttaki farklı sorunları çözmek için farklı sürelere ihtiyaç duyabilir. Örneğin $n$ elemanlı bir dizide sıradan arama yapmanın maliyeti 1, 2, ..., $n$ olabilir. Slayttaki tanımlar şöyledir (ekrandan, 02:45:00):

- **En kötü durum (worst-case) analizi:** Algoritmanın $n$ boyutundaki problemi çözmesi için gereken azami süre. Algoritma karmaşıklığı için üst sınır verir. Genel olarak algoritmaların en kötü durum davranışı incelenir. Sıralı aramada aranan eleman sonda ya da hiç yoksa $n$ elemanın hepsine bakılır: $O(n)$.
- **En iyi durum (best-case) analizi:** Algoritmanın $n$ boyutundaki problemi çözmesi için gereken asgari süre. Çok kullanışlı değildir. Sıralı aramada aranan eleman birinci elemansa tek hamlede bulunur: $O(1)$.
- **Ortalama durum (average-case) analizi:** Algoritmanın $n$ boyutundaki problemi çözmesi için gereken ortalama süre. Çoğunlukla belirlenmesi zordur; olası veri durumları değerlendirilip dağılımına bakılır. Sıralı aramada rastgele bir dizide ortalama yaklaşık $n/2$ karşılaştırma yapılır. Büyük O'da $1/2$ katsayısı atıldığı için bu da $O(n)$'dir.
- Slayttaki vurgu: en kötü durum analizi, ortalama durum analizinden daha çok kullanılır.

Hoca bu derste ortalama durum analizinin pek kullanılmayacağını, onun yerine en kötü durum analizinin yani büyük O'nun tercih edileceğini söyledi.

### 14.2 Sıralı arama kodu

Hoca sıralı arama için bir C fonksiyonu gösterdi (sequential search). <!-- BELİRSİZ: kodun tam metni karede görülmedi; aşağıdaki açıklama altyazıdan kurulmuştur. --> Fonksiyon bir dizi, dizinin boyutu ve aranacak $x$ elemanını alır. Döngü $i = 0$'dan başlar ve $i$ dizi boyutuna ulaşmadığı ve $a[i] \ne x$ olduğu sürece $i$'yi bir artırır. Döngünün gövdesinde başka bir iş yapılmaz. Döngüden iki nedenle çıkılır:

- $i$ dizi boyutuna ulaştıysa eleman bulunamamıştır ve "bulunamadı" değeri döndürülür. Bu durumda $n$ karşılaştırma yapılmıştır: $O(n)$.
- $a[i] = x$ olduğu için çıkıldıysa eleman bulunmuştur ve konumu döndürülür. Eleman sondaysa yine $n$ kontrol yapılır: $O(n)$.

En iyi durumda koşul hemen sağlanır. Yalnız for'daki ve if'teki karşılaştırma, yani sabit sayıda karşılaştırma yapılır: $O(1)$. Ortalama durum yaklaşık $n/2$, yani $O(n)$'dir.

### 14.3 İkili arama

Sıralı arama iyileştirilebilir: ikili arama (binary search). Özel bir ön koşulu vardır: dizi mutlaka sıralı olmalıdır.

**Tahtadaki örnek** (ekrandan, 02:50:00): Dizi $[1, 3, 4, 7, 8, 10, 15]$ (7 eleman), aranan $x = 20$.

- 1. karşılaştırma: Orta eleman (baş + son)/2 ile bulunur; 4. eleman olan 7'dir. $7 < 20$ olduğu için sol tarafa hiç bakılmaz.
- 2. karşılaştırma: Kalan $[8, 10, 15]$'in ortası 10'dur. $10 < 20$ olduğu için sağ tarafa gidilir.
- 3. karşılaştırma: Sağda tek eleman 15 kalır. $15 < 20$ ve daha sağda eleman yoktur.
- Sonuç: 20 dizide yoktur. 3 karşılaştırma yapılmıştır.

Slayttaki sonuçlar şöyledir:

- Aranan eleman dizide yoksa döngüdeki yineleme sayısı $\lfloor\log_2 n\rfloor + 1$'dir → $O(\log_2 n)$. Hoca, $+1$'in ihmal edildiğini söyledi. 7 eleman için $\lfloor\log_2 7\rfloor + 1 = 3$ (python ile doğrulandı).
- Başarılı aramada en iyi durum: aranan değer bakılan ilk elemandır → $O(1)$. Örnekte 7 aransaydı tek karşılaştırmada bulunurdu.
- Başarılı aramada en kötü durum: aranan değer son bakılacak konumdadır → $\lfloor\log_2 n\rfloor + 1$, yani $O(\log_2 n)$. Örneğin 15 aransaydı.
- Ortalama durum: karşılaştırma sayısı $< \log_2 n$ → $O(\log_2 n)$.

7 elemanlı dizide her konum için yineleme sayısı:

| İndis | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| Yineleme sayısı | 3 | 2 | 3 | 1 | 3 | 2 | 3 |

Orta eleman (indis 3) birinci karşılaştırmada, indis 1 ve 5 ikinci karşılaştırmada, indis 0, 2, 4, 6 üçüncü karşılaştırmada bulunur. Ortalama yineleme sayısı:

$$\frac{3+2+3+1+3+2+3}{7} = \frac{17}{7} \approx 2{,}4285 < \log_2 7 \approx 2{,}81$$

Bu değerler python ile doğrulandı. Ortalama durumda da karmaşıklık $O(\log_2 n)$'dir.

### 14.4 $\log n$'in değeri

Hoca $n$ değerlerini dörder kat (16, 64, 256, ...) artırıp 1 milyara kadar çıkardı ve logaritmalarını gösterdi: 16 için 4, 64 için 6, 256 için 8, ..., yaklaşık 1 milyar ($2^{30}$) için 30. <!-- BELİRSİZ: tablonun ara değerleri karede görülmedi; altyazıdaki sayı dizisi bozuk. --> Yani 1 milyar eleman içinde (dünya nüfusu ölçeğinde bir veri) aranan eleman yalnız yaklaşık 30 karşılaştırmayla bulunabilir. Sıralı aramada bu sayı 1 milyardır. Üst sınırı düşük olan $\log n$ karmaşıklıklı algoritmalar bu yüzden çok verimli ve hızlıdır.

### 14.5 İkili arama kodu

Slayttaki C fonksiyonu şöyledir (ekrandan, 02:55:00):

```c
int binarySearch(int a[], int size, int x) {
   int low =0;
   int high = size -1;
   int mid; // aranan değer bulunursa mid konumu tutar.

   while (low <= high) {
    mid = (low + high)/2;

    if (a[mid] < x)
       low = mid + 1;
    else if (a[mid] > x)
       high = mid - 1;
    else
        return mid;
   }
   return -1;
}
```

Dizi sıralıdır. `low` sol indis, `high` sağ indis, `mid` ikisinin ortasıdır. `low <= high` olduğu, yani arama aralığı boşalmadığı sürece orta bulunur ve $x$ ile karşılaştırılır. $x$ ortadakinden büyükse sol taraf atılır: `low = mid + 1`. Küçükse sağ taraf atılır: `high = mid - 1`. Eşitse konum döndürülür. Döngüden çıkıldıysa eleman yoktur ve $-1$ döndürülür.

Bu fonksiyon tahtadaki dizide $x = 20$ için 3 yinelemeden sonra $-1$ döndürür; her elemanın yineleme sayısı da yukarıdaki tabloyla aynıdır (python ile aynı mantık izlenerek doğrulandı).

## Örnek Sorular

**Soru 1** (ekrandan, 00:10:00): Her satırda 10 kelime olan 20 satırlık 3000 mektup vardır. Kelimeler A'dan Z'ye sıralıdır ve her karşılaştırma 1 saniye sürer. Belirli bir kelimeyi sıralı karşılaştırmayla ve ikili aramayla aramak ne kadar sürer?

> **Çözüm (derste verildi):** Toplam $3000 \times 10 \times 20 = 600000$ kelime vardır. Sıralı karşılaştırma: $1 \times 600000$ s ≈ 166 saat. İkili arama: $\log_2 600000 \approx 19{,}2$, yani yaklaşık 20 saniye.

**Soru 2** (derste sözlü, 00:19:26): $m$ ve $n$'yi asal çarpanlarına ayırıp ortak asal çarpanları çarpma yöntemi bir algoritma mıdır?

> **Çözüm (derste verildi):** Tam bir algoritma değildir. Adımlar sıralı ve sonludur, ama "asal çarpanları bul" adımı tanımlı değildir.

**Soru 3** (derste sözlü, 00:23:03; akış diyagramı ekrandan, 00:25:00): Öklid algoritmasıyla $\text{OBEB}(60, 24)$ ve $\text{OBEB}(1785, 546)$'yı bulun.

> **Çözüm (derste verildi):** $60 \bmod 24 = 12$, $24 \bmod 12 = 0$ → 12. $1785 \bmod 546 = 147$, $546 \bmod 147 = 105$, $147 \bmod 105 = 42$, $105 \bmod 42 = 21$, $42 \bmod 21 = 0$ → 21.

**Soru 4** (derste sözlü, 00:29:20): Eratosthenes'in Eleğinde dış döngü neden $\sqrt{n}$'e kadar gider?

> **Çözüm (derste verildi):** $\sqrt{n}$'den büyük her bileşik sayının $\sqrt{n}$'den küçük bir çarpanı vardır. O çarpanın katları silinirken bu sayı da silinmiştir. Bu yüzden $\sqrt{n}$'den sonra asal olmayan bir sayı kalmaz.

**Soru 5** (ekrandan, 00:40:00): Eratosthenes'in Eleğiyle 30'a kadar olan asal sayıları bulun.

> **Çözüm (derste verildi):** 2'nin katları, sonra 3'ün katları (9, 15, 21, 27), sonra 5'in katı 25 silinir. Kalanlar: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29.

**Soru 6** (derste sözlü, 00:36:11): Eratosthenes'in Eleğinin bellek gereksinimi nedir, nasıl azaltılabilir?

> **Çözüm (derste verildi):** $n$ elemanlı bir dizi gerekir. Sayıların kendisi yerine 0/1 bayrakları bit dizisi olarak tutulursa bellek bayt dizisine göre en az 8 kat azalır.

**Soru 7** (ekrandan, 01:15:00): Aşağıdaki iç içe döngünün toplam maliyetini ve büyüme mertebesini bulun.

```c
i=1;
sum = 0;
while (i <= n) {
    j=1;
    while (j <= n) {
        sum = sum + i;
        j = j + 1;
    }
    i = i + 1;
}
```

> **Çözüm (derste verildi):** $T(n) = c_1 + c_2 + (n+1)c_3 + n c_4 + n(n+1)c_5 + n^2 c_6 + n^2 c_7 + n c_8 = An^2 + Bn + C$. Süre $n^2$ ile doğru orantılıdır: $O(n^2)$.

**Soru 8** (ekrandan, 01:40:00): Aşağıdaki döngülerin büyüme oranları nedir? `for(i=0; i<1000; i++)`, `for(i=0; i<1000; i+=2)`, `for(i=1; i<=1000; i*=2)`.

> **Çözüm (derste verildi):** Sırasıyla $f(n) = n$ (doğrusal), $f(n) = n/2$ (doğrusal), $f(n) = \log n$ (logaritmik). Üçüncüde $i$ = 1, 2, 4, ..., 512 olur ve 10 yineleme yapılır.

**Soru 9** (derste sözlü, 01:41:27-01:45:30): Dış döngü $n$ kez dönerken iç döngü (a) $n$ kez, (b) $i$'ye kadar, (c) ikiyle çarparak $n$'e kadar dönerse büyüme oranı nedir?

> **Çözüm (derste verildi):** (a) $n^2$ (karesel); (b) $n(n+1)/2$, bağımlı karesel, mertebe $n^2$; (c) $n \log n$ (doğrusal logaritmik).

**Soru 10** (ekrandan, 02:15:00): $f(n) = n^2 - 3n + 10$ olan bir algoritmanın $O(n^2)$ olduğunu $k$ ve $n_0$ sabitleri bularak gösterin.

> **Çözüm (derste verildi):** $k = 3$, $n_0 = 2$ için her $n \ge 2$ için $3n^2 > n^2 - 3n + 10$'dur. Örneğin $n = 2$'de $12 > 8$. Dolayısıyla $f(n) = O(n^2)$.

**Soru 11** (ekrandan, 02:40:00): Aşağıdaki kodun büyüme oranı fonksiyonu nedir?

```c
for (i=1; i<=n; i++)
    for (j=1; j<=i; j++)
        for (k=1; k<=j; k++)
            x=x+1;
```

> **Çözüm (derste verildi):** $T(n) = \sum_{i=1}^{n}\sum_{j=1}^{i}\sum_{k=1}^{j} c_1$; en yüksek mertebeli terim $n^3$'tür → $O(n^3)$. Tam değer $c_1\,n(n+1)(n+2)/6$'dır (ders sonrası python ile doğrulandı).

**Soru 12** (ekrandan, 02:50:00): Sıralı $[1, 3, 4, 7, 8, 10, 15]$ dizisinde ikili aramayla $x = 20$ aranırsa kaç karşılaştırma yapılır? Her elemanın bulunması için gereken yineleme sayıları ve ortalaması nedir?

> **Çözüm (derste verildi):** 7, 10 ve 15 ile karşılaştırılır; 3 karşılaştırmadan sonra elemanın olmadığı anlaşılır ($\lfloor\log_2 7\rfloor + 1 = 3$). Konumlara göre yineleme sayıları 3, 2, 3, 1, 3, 2, 3'tür; ortalama $17/7 \approx 2{,}43 < \log_2 7$.

## Dersin Toparlaması

Ders iki örnekle algoritma tasarımının verimliliğe etkisini gösterdi. Sıralı veride ikili aramanın sıralı aramaya üstünlüğü, ortaokul OBEB yöntemi yerine Öklid algoritması ve Eratosthenes'in Eleği incelendi. Kaba kuvvet, açgözlü, böl ve yönet ve dinamik programlama gibi temel tasarım teknikleri tanıtıldı. Ardından algoritma analizine geçildi. Empirik ölçümün ortama, kodlamaya ve dile bağlı olduğu için yetersiz kaldığı gösterildi. Teorik analizde her işleme maliyet atanıp döngü ve karar yapıları için toplam maliyetin nasıl hesaplandığı görüldü. Bu hesap, büyüme oranı kavramına ve yaygın büyüme oranlarına bağlandı.

Dersin ikinci yarısında büyük O gösteriminin biçimsel tanımı ($k$ ve $n_0$ sabitleriyle üstten sınırlama), sıkı üst sınır seçme ilkesi, $\Omega$ ve $\Theta$ gösterimleri ve büyük O'nun özellikleri anlatıldı. Son olarak en kötü, en iyi ve ortalama durum kavramları sıralı arama ve ikili arama üzerinden incelendi. Hoca sonraki derste özyinelemeli algoritmalara geçileceğini söyledi. Özyinelemeli Fibonacci'nin neden $2^n$ mertebesinde olduğu, özyinelemeli algoritmaların analizi başlığı altında gösterilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
