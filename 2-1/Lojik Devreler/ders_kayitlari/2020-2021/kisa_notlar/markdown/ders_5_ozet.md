# Ders 5 Çalışma Özeti: İndirgenmiş İfadelerin Aynı Tür Kapılarla (NAND/NOR) Gerçeklenmesi ve Quine-McCluskey Yöntemi

## Genel Konular

- Türetilmiş kapılarla temel kapıların elde edilmesi (önceki dersin tekrarı)
  - NOT: NAND ya da NOR kapısının iki girişi birleştirilir. $(A \cdot A)' = A'$ ve $(A + A)' = A'$.
  - AND: NAND ile $F = ((AB)')'$, yani bir NAND ve arkasından NAND ile yapılmış bir tümleyen. NOR ile De Morgan kullanılır: $F = (A' + B')'$; $A'$ ve $B'$ NOR tümleyenlerle üretilip bir NOR'a verilir.
  - OR: NOR ile $F = ((A+B)')'$, yani bir NOR ve arkasından NOR tümleyen. NAND ile De Morgan kullanılır: $F = (A' B')'$; $A'$ ve $B'$ NAND tümleyenlerle üretilip bir NAND'a verilir.
- İndirgemenin ve aynı tür kapı kullanmanın önemi
  - İndirgenmiş ifade daha az kapı demektir; daha az kapı maliyeti düşürür.
  - Kapılar çipler (entegreler) hâlinde gelir. Bir çipte aynı türden birkaç kapı (ör. dört NAND) bulunur ve çip bir besleme (VCC) ve bir toprak (GND) ile beslenir. Devre aynı tür kapılarla kurulursa tek çip yetebilir, bağlantı karmaşıklığı ve çip sayısı azalır.
  - NAND ve NOR kapılarının fiziksel üretimi kolaydır; bu yüzden standart kapılar yerine sık kullanılırlar (NAND bellekler bu yüzden yaygındır).
- Çarpımlar toplamı (SOP) ifadesinin NAND ile gerçeklenmesi
  - Genel biçim: $F = \sum \prod x_i$ (çarpım terimlerinin toplamı).
  - Yöntem: Fonksiyon önce indirgenir. $F$'nin çift tümleyeni alınır ve iç tümleyen De Morgan ile dağıtılır: $F = \left(\prod (\prod x_i)'\right)'$. Her çarpım terimi bir NAND, terimleri birleştiren kısım da bir NAND olur. Bu "$x \cdot y$'nin değili" biçimidir.
- Çarpımlar toplamı ifadesinin NOR ile gerçeklenmesi
  - Her çarpım terimi De Morgan ile toplamın tümleyenine çevrilir: $\prod x_i = \left(\sum x_i'\right)'$.
  - $F = \sum \left(\sum x_i'\right)'$ olur. İç terimler NOR'dur. Dıştaki toplamı NOR yapmak için bir tümleyen daha eklenir ($F'$ elde edilir), sonra NOR tümleyen ile $F$'ye dönülür.
- Toplamlar çarpımı (POS) ifadesinin NOR ile gerçeklenmesi
  - Genel biçim: $F = \prod \sum x_i$ (toplam terimlerinin çarpımı).
  - $F' = \sum \left(\sum x_i\right)'$; dolayısıyla $F = \left(\sum (\sum x_i)'\right)'$. Her toplam terimi bir NOR, birleştirme de bir NOR olur.
- Toplamlar çarpımı ifadesinin NAND ile gerçeklenmesi
  - Her toplam terimi çift tümleyen ve De Morgan ile çarpımın tümleyenine çevrilir: $\sum x_i = \left(\prod x_i'\right)'$.
  - $F = \prod \left(\prod x_i'\right)'$. İç terimler NAND'dır; dıştaki çarpımı NAND yapınca $F'$ çıkar, sonra NAND tümleyen ile $F$ elde edilir.
- Quine-McCluskey tablo yöntemi
  - Mintermler ikili yazılır ve içerdikleri 1 sayısına göre gruplanır.
  - Komşu gruplardaki terimler karşılaştırılır; yalnız bir bitte farklı olanlar birleştirilir ve değişen bit "-" (alt çizgi) ile gösterilir.
  - Aynı işlem çiftlerden dörtlüler elde edilene kadar tekrarlanır; sonuçta kalan terimlerden indirgenmiş ifade okunur.
  - Çok değişkenli ve programla (yinelemeli) çözülecek problemlerde Karnaugh haritasına göre daha uygundur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Önce indirge, sonra gerçekle
  - Örnek sorularda ilk adım Karnaugh haritasıyla indirgemedir; ikinci adım istenen tek tür kapıyla gerçeklemedir.
- Bütün dönüşümler De Morgan kuralına dayanır
  - Çift tümleyen almak ifadeyi değiştirmez; iç tümleyeni De Morgan ile dağıtmak ifadeyi istenen kapı biçimine getirir.
  - NAND için hedef biçim "$x \cdot y$'nin değili", NOR için hedef biçim "$x + y$'nin değili"dir. Bu kalıp akılda tutularak dönüşüm yapılır.
- Tümleyenler sorun değildir
  - Bir değişkenin tümleyeni ($A'$ gibi) gerekiyorsa girişleri birleştirilmiş bir NAND ya da NOR ile kolayca üretilir.
- Aynı tür kapı kullanmak maliyeti düşürür
  - SOP örneğinde dört NAND tek bir 74LS00 çipiyle gerçeklenir; ayrı NOT, AND ve OR kullanılsaydı üç ayrı çip gerekecekti.
- Çıkıştaki son tümleyen unutulmamalı
  - SOP-NOR ve POS-NAND tasarımlarında dıştaki kapı $F'$ verir; $F$ için bir tümleyen kapı daha eklenir. Bu nokta derste bir öğrencinin sorusuyla da netleşti.

## Kısa Tekrar Notları

- NAND ile NOT: $(AA)' = A'$. NOR ile NOT: $(A+A)' = A'$.
- SOP + NAND: $F = \left(\prod (\prod x_i)'\right)'$, iki katlı NAND-NAND yapısı.
- SOP + NOR: $\prod x_i = (\sum x_i')'$; NOR-NOR yapısı ve çıkışta NOR tümleyen.
- POS + NOR: $F = \left(\sum (\sum x_i)'\right)'$, iki katlı NOR-NOR yapısı.
- POS + NAND: $\sum x_i = (\prod x_i')'$; NAND-NAND yapısı ve çıkışta NAND tümleyen.
- Örnek: $F = A'B'C + A'BC + ABC' + ABC = A'C + AB$; NAND ile $F = ((A'C)'(AB)')'$, dört NAND, bir 74LS00.
- Örnek: $F = (A+B)(A'+C)$; NOR ile $F = \left((A+B)' + (A'+C)'\right)'$.
- Quine-McCluskey: $F(A,B,C,D) = \sum m(3,7,11,12,13,14,15) = CD + AB$.
- Quine-McCluskey'de bir sayının yalnız bir bitte farklı olduğu komşular birleşir; değişen bit "-" olur.
- Hiçbir terimle birleşemeyen terim indirgenemez; ifadeye olduğu gibi eklenir. Aynı dörtlü farklı sırayla iki kez çıkarsa yalnız biri alınır.

## Detaylı Açıklamalar

### Türetilmiş kapılarla temel kapılar

Ders, önceki derste görülen konunun tekrarıyla başladı. NAND kapısının iki girişi birleştirilip $A$ verilirse çıkış $(A \cdot A)' = A'$ olur; NOR için de $(A + A)' = A'$. Böylece her iki kapı da tümleyen (NOT) olarak kullanılabilir.

AND kapısı iki yaklaşımla elde edilir. Birincide $F = AB = ((AB)')'$ yazılır; içteki ifade bir NAND, dıştaki tümleyen girişleri birleştirilmiş ikinci bir NAND'dır. İkincide De Morgan ile $(AB)' = A' + B'$ olduğundan $F = (A' + B')'$ yazılır; $A'$ ve $B'$ NOR tümleyenlerle üretilip bir NOR kapısına verilir.

OR kapısı için de aynı mantık geçerlidir. NOR ile $F = A + B = ((A+B)')'$: bir NOR ve arkasından NOR tümleyen. NAND ile $(A+B)' = A'B'$ olduğundan $F = (A'B')'$: $A'$ ve $B'$ NAND tümleyenlerle üretilir, sonra bir NAND'a verilir.

### Neden indirgeme ve neden aynı tür kapı?

Bir ifadeyi indirgemek kapı sayısını azaltır, bu da maliyeti düşürür. Ayrıca kapılar entegre çipler hâlinde satılır; bir çipin içinde aynı türden iki, dört ya da sekiz kapı olabilir ve her çip için bir besleme ve bir toprak bağlantısı gerekir. Hoca bunu çip başına örnek maliyetlerle (ör. 0,15 ve 0,20 sent) anlattı: devre ne kadar çok aynı tür kapıyla kurulursa o kadar az çip ve daha az bağlantı gerekir.

### Çarpımlar toplamı - NAND tasarımı

SOP biçimindeki bir fonksiyon $F = \sum \prod x_i$ olarak gösterilir; tahtadaki örnek $F(x,y,z) = xyz + xy' + xz$ idi (ekrandan, 00:20:00). NAND ile gerçekleme için $F$'nin çift tümleyeni alınır ve iç tümleyen De Morgan ile dağıtılır. Örneğin $(AB + CD)' = (AB)'(CD)'$ olduğu gibi, toplam ifadesi çarpıma, her çarpım terimi kendi tümleyenine dönüşür:

$$F' = \prod \left(\prod x_i\right)' \quad\Rightarrow\quad F = \left(\prod (\prod x_i)'\right)'$$

**Örnek** (ekrandan, 00:25:00 ve 00:30:00): $F(A,B,C) = A'B'C + A'BC + ABC' + ABC$ fonksiyonu 74LS00 (NAND) ile gerçeklensin.

- Karnaugh haritasında 1'ler $001, 011, 110, 111$ hücrelerindedir. İki ikili grup seçilir: $A'C$ ($A=0, C=1$) ve $AB$ ($A=1, B=1$). Sonuç: $F = A'C + AB$.
- $F' = (A'C + AB)' = (A'C)'(AB)'$; buradan $F = \left((A'C)'(AB)'\right)'$.
- Gerçekleme: girişleri birleştirilmiş bir NAND ile $A'$; ikinci NAND ile $(A'C)'$; üçüncü NAND ile $(AB)'$; dördüncü NAND bu iki çıkışı alıp $F$'yi verir.
- Toplam dört NAND: tek bir 74LS00 çipi yeter. Ayrı NOT, AND ve OR kapılarıyla kurulsaydı üç çip gerekecekti.

### Çarpımlar toplamı - NOR tasarımı

Bu kez her çarpım terimi NOR biçimine çevrilir. Bir çarpım terimine çift tümleyen uygulanıp iç tümleyen De Morgan ile dağıtılırsa, örneğin $ABC = (A' + B' + C')'$ olur. Genel olarak:

$$\prod x_i = \left(\sum x_i'\right)' \quad\Rightarrow\quad F = \sum \left(\sum x_i'\right)'$$

İç terimler artık NOR biçimindedir, ama dıştaki işlem yalnız bir toplamdır. Bunu NOR yapmak için bir tümleyen daha eklenir; bu NOR'un çıkışı $F'$ olur ve $F$ bir NOR tümleyen ile elde edilir.

**Örnek** (ekrandan, 00:45:00): Aynı fonksiyon, $F = AB + A'C$.

- $AB = (A' + B')'$ ve $A'C = (A + C')'$; böylece $F = (A'+B')' + (A+C')'$.
- $A'$, $B'$ ve $C'$ NOR tümleyenlerle üretilir. Bir NOR $(A'+B')'$'yi, diğer NOR $(A + C')'$'yi verir.
- Bu iki çıkışı alan NOR $F'$'yi verir; son bir NOR tümleyen $F$'yi üretir.

### Toplamlar çarpımı - NOR tasarımı

POS biçimi $F = \prod \sum x_i$ şeklindedir, örneğin $F = (x + y + z)(x' + y')(z' + y)$ (ekrandan, 01:00:00). NOR ile gerçeklemede amaç ifadeyi "toplamın değili" biçimine getirmektir. $F$'nin tümleyeni alınırsa De Morgan ile çarpım toplama, her toplam terimi kendi tümleyenine dönüşür. Örneğin $\left((A+B)(C+D)\right)' = (A+B)' + (C+D)'$. Genel olarak:

$$F' = \sum \left(\sum x_i\right)' \quad\Rightarrow\quad F = \left(\sum (\sum x_i)'\right)'$$

**Örnek** (ekrandan, 01:05:00): $F(A,B,C) = (A+B)(A'+C)$.

- $F = \left((A+B)' + (A'+C)'\right)'$.
- Bir NOR $(A+B)'$'yi verir. $A'$ bir NOR tümleyenle üretilir ve $C$ ile ikinci NOR'a girer: $(A'+C)'$.
- Bu iki çıkışı alan son NOR doğrudan $F$'yi verir.

### Toplamlar çarpımı - NAND tasarımı

Bu kez her toplam terimi "çarpımın değili" biçimine çevrilir: $A + B = (A'B')'$. Genel olarak:

$$\sum x_i = \left(\prod x_i'\right)' \quad\Rightarrow\quad F = \prod \left(\prod x_i'\right)'$$

İç terimler NAND'dır; dıştaki çarpımı NAND yapmak için bir tümleyen eklenir. Bu NAND'ın çıkışı $F'$ olur, bir NAND tümleyen ile $F$ elde edilir.

**Örnek** (ekrandan, 01:15:00): $F = (A+B)(A'+C) = (A'B')'(AC')'$.

- NAND tümleyenlerle $A'$, $B'$ ve $C'$ üretilir.
- Bir NAND $(A'B')'$'yi, diğer NAND $(AC')'$'yi verir.
- Bu iki çıkışı alan NAND $F'$'yi verir; son NAND tümleyen $F$'yi üretir. Hoca önce bu son kapıyı "dönüşüm kolay" diye çizmemişti; bir öğrencinin sorusu üzerine eklendi.

### Quine-McCluskey tablo yöntemi

Hoca, Karnaugh haritasına alternatif olarak kitaptaki örnek üzerinden tablo yöntemini özetledi: $F(A,B,C,D) = \sum m(3, 7, 11, 12, 13, 14, 15)$. Tablo tahtada "1. Adım", "2. Adım", "3. Adım" sütunlarıyla kuruldu (ekrandan, 01:35:00 ve 01:40:00).

1. **Birinci adım:** Mintermler ikili yazılır ve içerdikleri 1 sayısına göre gruplanır.
   - İki 1'li: $3 = 0011$, $12 = 1100$.
   - Üç 1'li: $7 = 0111$, $11 = 1011$, $13 = 1101$, $14 = 1110$.
   - Dört 1'li: $15 = 1111$.
2. **İkinci adım:** Komşu gruplar karşılaştırılır; yalnız bir bitte farklı olan çiftler birleştirilir, değişen bit "-" yazılır.
   - $3,7 = 0\text{-}11$; $3,11 = \text{-}011$; $12,13 = 110\text{-}$; $12,14 = 11\text{-}0$.
   - $7,15 = \text{-}111$; $11,15 = 1\text{-}11$; $13,15 = 11\text{-}1$; $14,15 = 111\text{-}$.
   - $3$ ile $13$, $3$ ile $14$, $12$ ile $7$, $12$ ile $11$ birden fazla bitte farklı olduğu için birleşmez.
3. **Üçüncü adım:** Çiftler aynı kuralla (aynı "-" konumu, bir bit farkı) karşılaştırılır.
   - $3,7$ ile $11,15$ ve $3,11$ ile $7,15$ aynı dörtlüyü verir: $\text{--}11$ yani $CD$.
   - $12,13$ ile $14,15$ ve $12,14$ ile $13,15$ aynı dörtlüyü verir: $11\text{--}$ yani $AB$.
4. **Sonuç:** Sabit kalan bitler terimi verir: $F = CD + AB$. Tahtada okuma kuralı da gösterildi: $1\text{-}1\text{-}$ satırı $AC$, bütün bitleri "-" olan satır 1 verir (ekrandan, 01:40:00).

Derste bir öğrenci, hiçbir terimle birleşemeyen bir terim olursa ne olacağını sordu. Varılan sonuç şudur: Böyle bir terim indirgenemez ve ifadeye olduğu gibi eklenir (kitapta da ilişkiye sokulamayan terim çiftleri ve dörtlülerinin indirgenmiş ifadeye alındığı yazılıdır). Ayrıca aynı dörtlü farklı sırada iki kez çıkarsa (ör. $0,1,2,3$ ile $0,2,1,3$, ikisi de $0\text{--}$) yalnız biri alınır.

Yöntemin üstünlüğü, değişken sayısı arttığında ve çözüm bir programla yinelemeli yapılmak istendiğinde ortaya çıkar. Karnaugh haritasında dört-beş değişkenden sonra komşulukları bulmak zorlaşır; Quine-McCluskey ise koda dökülmeye daha uygundur.

### Simülasyon araçları

Dersin sonunda lojik devre simülasyonu için kullanılan araçlar konuşuldu: Logisim (indirilerek kullanılır, kurulum gerektirmez), Java ile yazılmış ve arayüzü basit olan Digital, LogicWorks ve elektronik devreler için Multisim.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
