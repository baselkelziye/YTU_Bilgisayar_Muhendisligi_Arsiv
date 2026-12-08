# Ders 5 Genişletilmiş Notu: İndirgenmiş İfadelerin Aynı Tür Kapılarla (NAND/NOR) Gerçeklenmesi ve Quine-McCluskey Yöntemi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tekrar: Türetilmiş Kapılarla Temel Kapılar
- 2. İndirgeme ve Aynı Tür Kapı Kullanmanın Önemi
- 3. Çarpımlar Toplamı: NAND Tasarımı
- 4. Çarpımlar Toplamı: NOR Tasarımı
- 5. Toplamlar Çarpımı: NOR Tasarımı
- 6. Toplamlar Çarpımı: NAND Tasarımı
- 7. Quine-McCluskey Tablo Yöntemi
- 8. Simülasyon Araçları
- Örnek Sorular
- Dersin Toparlaması

## 1. Tekrar: Türetilmiş Kapılarla Temel Kapılar

Ders, bir önceki derste başlanan konunun kısa bir tekrarıyla açıldı. Tahtadaki başlık "Türetilmiş Kapılarla Temel Lojik Kapıların Gerçekleştirilmesi" idi; altında tümleyen (NOT), ve (AND), veya (OR) sütunları vardı (ekrandan, 00:10:00). Konu: türetilmiş kapılar (NAND ve NOR) kullanılarak temel lojik kapıların, yani tümleyen (NOT), VE (AND) ve VEYA (OR) kapılarının nasıl elde edildiği.

### 1.1 Tümleyen (NOT)

NAND kapısının iki girişi birleştirilip tek bir $A$ girişi verilirse çıkış

$$Z = (A \cdot A)' = A'$$

olur. Aynı şekilde NOR kapısının uçları birleştirildiğinde

$$Z = (A + A)' = A'$$

elde edilir. Yani her iki kapı da girişleri kısa devre edilerek tümleyen kapısı gibi kullanılabilir. Bu, dersin geri kalanında sürekli kullanılan bir yapı taşıdır: bir değişkenin tümleyeni gerektiğinde ayrı bir NOT kapısına ihtiyaç yoktur.

### 1.2 VE (AND) kapısı

Hedef $F = AB$'dir. İki yaklaşım vardır.

- **NAND ile:** Çift tümleyen ifadeyi değiştirmez: $F = ((AB)')'$. İçerideki $(AB)'$ zaten bir NAND'dır. Dıştaki tümleyen de girişleri birleştirilmiş ikinci bir NAND ile sağlanır. İki NAND ile AND elde edilmiş olur.
- **NOR ile:** Yine çift tümleyenden yola çıkılır, ama bu kez iç tümleyen De Morgan ile dağıtılır: $(AB)' = A' + B'$, dolayısıyla $F = (A' + B')'$ (ekrandan, 00:15:00). Bu ifade "$X + Y$'nin değili" biçimindedir; yani bir NOR. $A'$ ve $B'$ girişleri birleştirilmiş NOR'larla üretilir ve üçüncü NOR'a verilir.

### 1.3 VEYA (OR) kapısı

Hedef $F = A + B$'dir.

- **NOR ile:** $F = ((A+B)')'$. İçteki ifade bir NOR, dıştaki tümleyen ikinci (girişleri birleştirilmiş) bir NOR'dur (ekrandan, 00:15:00).
- **NAND ile:** De Morgan ile $(A + B)' = A'B'$, dolayısıyla $F = (A'B')'$. Bu "$X \cdot Y$'nin değili" biçimindedir, yani bir NAND. $A'$ ve $B'$ NAND tümleyenlerle üretilip üçüncü NAND'a verilir.

Hoca neden sürekli NAND ve NOR üzerinden gidildiğini şöyle açıkladı: Bu iki kapının fiziksel olarak üretilmesi kolaydır; bu yüzden standart kapılar yerine çok kullanılırlar. Bilgisayar donanımıyla ilgilenenlerin sıkça duyduğu NAND bellekler bunun bir örneğidir.

> **Ek bilgi (derste anlatılmadı):** NAND ve NOR "evrensel kapı" olarak adlandırılır: tek başlarına NOT, AND ve OR'u kurabildikleri için her lojik fonksiyon yalnız NAND ya da yalnız NOR ile gerçeklenebilir. CMOS teknolojisinde NAND ve NOR, AND ve OR'dan daha az transistörle yapılır; AND aslında bir NAND ve arkasına eklenmiş bir tümleyenle üretilir.

## 2. İndirgeme ve Aynı Tür Kapı Kullanmanın Önemi

Dersin asıl konusu, indirgenmiş ifadelerin aynı tür kapılarla gerçeklenmesidir. Hoca önce bunun neden önemli olduğunu anlattı.

Bir ifadeyi indirgemek, olabildiğince az kapı kullanmak demektir. Az kapı kullanmak maliyeti düşürür. Ama tek etken kapı sayısı değildir: lojik kapılar tek tek değil, çipler (entegre devreler) hâlinde gelir. Bir çipin içinde aynı türden iki, dört ya da sekiz kapı bulunabilir. Her çipi çalıştırmak için bir besleme (VCC) ve bir toprak (GND) bağlantısı gerekir.

Hoca bunu tahtada iki çip çizerek anlattı (ekrandan, 00:20:00): Az kapılı bir çipin maliyeti örneğin 0,15, dört kapı çizilmiş daha büyük bir çipin maliyeti 0,20 olsun (hoca "sent" dedi; her çipe VCC ve GND bağlantısı çizildi). Devre birbirine benzeyen kapılarla kurulursa bütün işlem ve bağlantı karmaşıklığı tek bir çip üzerinde halledilebilir. Farklı türden kapılar kullanılırsa her tür için ayrı bir çip, ayrı besleme ve ayrı bağlantı gerekir. Bu yüzden hem indirgeme hem de olabildiğince aynı tür kapı kullanımı önem kazanır.

Derste dört alt konu bu sırayla işlendi:

- Çarpımlar toplamı (SOP) ifadesinin NAND ile tasarımı,
- Çarpımlar toplamı ifadesinin NOR ile tasarımı,
- Toplamlar çarpımı (POS) ifadesinin NOR ile tasarımı,
- Toplamlar çarpımı ifadesinin NAND ile tasarımı.

## 3. Çarpımlar Toplamı: NAND Tasarımı

### 3.1 Çarpımlar toplamı nedir?

Bir fonksiyonun içinde çarpım (AND'lenmiş) terimler bulunur ve bu terimler toplanır (OR'lanır). Tahtadaki örnek $F(x,y,z) = xyz + xy' + xz$ idi; değişkenler $x_1, x_2, x_3$ diye de yazıldı (ekrandan, 00:20:00). Değişkenler $x, y, z$ ya da $x_1, x_2, x_3$ diye adlandırılabilir; her biri bir bitlik bir değişkendir. Bir çarpım terimi $\prod x_i$ ile, bu terimlerin toplanması da $\sum$ ile gösterilir:

$$F = \sum \prod x_i$$

Bu biçime "çarpımlar toplamı" denir.

### 3.2 Genel yöntem

Amaç, böyle bir ifadeyi yalnız NAND kapılarıyla gerçeklemektir. Yaklaşım De Morgan kuralına dayanır. Önce bir örnekle De Morgan hatırlatıldı: $AB + CD$ ifadesinin tümleyeni alınırsa

$$(AB + CD)' = (AB)' \cdot (CD)'$$

olur. Toplam işlemi kaybolur ve iki çarpım teriminin tümleyenleri AND'lenir. Aynı şey genel ifadeye uygulanırsa:

$$F' = \left(\sum \prod x_i\right)' = \prod \left(\prod x_i\right)'$$

Yani içerideki her çarpım teriminin tümleyeni alınır ve dıştaki toplam çarpıma döner. Bu ifadenin bir kez daha tümleyeni alınırsa orijinal fonksiyona geri dönülür:

$$F = \left(\prod \left(\prod x_i\right)'\right)'$$

Bu ifadenin hem içi hem dışı "$X \cdot Y$'nin değili" biçimindedir; yani tamamen NAND kapılarıyla kurulabilir.

### 3.3 Örnek: $F = A'B'C + A'BC + ABC' + ABC$ fonksiyonunun 74LS00 ile gerçeklenmesi

Tahtada "Örnek: $f(a,b,c) = a'b'c + a'bc + abc' + abc$", yanında "(1) önce indirge, (2) NAND 74LS00" yazılıydı (ekrandan, 00:25:00). Soruda fonksiyonun NAND kapılarıyla gerçeklenmesi isteniyor; kullanılacak devre elemanı 74LS00'dır. Çözüm iki adımdır: önce indirge, sonra NAND ile gerçekle.

**Adım 1: İndirgeme.** Üç değişkenli bir fonksiyon olduğu için Karnaugh haritası çizilir. Satırda $A$ ($0, 1$), sütunlarda $BC$ ($00, 01, 11, 10$) vardır. Fonksiyon şu hücrelerde 1 alır:

- $A'B'C$: $A=0, B=0, C=1$,
- $A'BC$: $A=0, B=1, C=1$,
- $ABC'$: $A=1, B=1, C=0$,
- $ABC$: $A=1, B=1, C=1$.

| $A \backslash BC$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 0 | 0 | 1 | 1 | 0 |
| 1 | 0 | 0 | 1 | 1 |

En büyük komşuluklar aranır. Üst satırdaki iki 1 bir grup oluşturur; değişmeyen kısım $A'C$'dir. Alt satırdaki iki 1 ($11$ ve $10$ sütunları) ikinci grubu oluşturur; değişmeyen kısım $AB$'dir. Bütün 1'ler kapsandığı için başka gruba gerek yoktur:

$$F = A'C + AB$$

**Adım 2: NAND'a dönüştürme.** Hedef biçim "$X \cdot Y$'nin değili"dir. Önce tümleyen alınır ve De Morgan uygulanır:

$$F' = (A'C + AB)' = (A'C)' \cdot (AB)'$$

İçteki terimlerin her biri artık bir NAND'dır. $A'$ gibi bir tümleyenin bulunması sorun değildir; o da NAND ile kolayca üretilir. Bir kez daha tümleyen alınırsa:

$$F = \left((A'C)' \cdot (AB)'\right)'$$

Burada $X = (A'C)'$ ve $Y = (AB)'$ alınırsa ifade tam olarak $(X \cdot Y)'$ biçimindedir. Tahtada bu iki terim daire içine alınıp $X$ ve $Y$ diye işaretlendi (ekrandan, 00:30:00).

**Adım 3: Gerçekleme.**

1. Girişleri birleştirilmiş bir NAND'a $A$ verilir, çıkışta $A'$ elde edilir.
2. İkinci NAND $A'$ ve $C$'yi alır: $(A'C)'$.
3. Üçüncü NAND $A$ ve $B$'yi alır: $(AB)'$.
4. Dördüncü NAND bu iki çıkışı alır ve $F$'yi verir.

Toplam dört NAND kullanılmıştır. Hoca'nın vurguladığı nokta: bir çipte dört NAND varsa, bu fonksiyon tek bir çip, tek bir besleme ve tek bir toprakla gerçeklenir; bağlantılar çipin dışarı çıkan bacaklarından yapılır. İndirgeme ve aynı tür kapı fikri bilinmeseydi $A'$ için bir tümleyen, çarpımlar için AND ve toplam için OR kullanılacak, yani üç ayrı çip gerekecekti. Tek çip, ciddi bir maliyet tasarrufudur.

> **Ek bilgi (derste anlatılmadı):** 74LS00, 74 serisi TTL ailesinden dört adet iki girişli NAND kapısı içeren 14 bacaklı bir entegredir (bacak 14 VCC, bacak 7 GND). Bu yüzden dört NAND'lık bir tasarım tek bir 74LS00'a sığar.

## 4. Çarpımlar Toplamı: NOR Tasarımı

### 4.1 Genel yöntem

Bu kez aynı SOP ifadesi yalnız NOR (tümleyen-VEYA) kapılarıyla gerçeklenecektir. Bunun için önce bir çarpım teriminin başka nasıl yazılabileceğine bakılır.

$ABC$ gibi bir çarpım teriminin çift tümleyeni alınırsa ifade değişmez. İç tümleyene De Morgan uygulanırsa:

$$ABC = \left((ABC)'\right)' = (A' + B' + C')'$$

Yani terimdeki değişkenlerin tümleyenleri alınmış, bunlar çarpım yerine toplam hâline gelmiş ve dışarıda bir tümleyen kalmıştır. Genel olarak:

$$\prod x_i = \left(\sum x_i'\right)'$$

Bu, $\prod x_i$ yerine konursa:

$$F = \sum \left(\sum x_i'\right)'$$

İçteki her terim artık "$X + Y$'nin değili", yani bir NOR'dur. Dıştaki işlem ise yalnız bir toplamdır. Bunu da NOR yapmak için toplamın tümleyeni alınır; bu kapının çıkışı $F'$ olur:

$$F' = \left(\sum \left(\sum x_i'\right)'\right)'$$

$F'$ bulunduktan sonra $F$'ye dönmek kolaydır: aynı tip bir kapıyla (girişleri birleştirilmiş bir NOR ile) tümleyeni alınır.

### 4.2 Örnek: $F = AB + A'C$

Önceki bölümdeki indirgenmiş fonksiyon kullanılır.

- İçteki çarpım terimleri toplam biçimine çevrilir: $AB = (A' + B')'$ ve $A'C = (A + C')'$.
- Böylece $F = (A' + B')' + (A + C')'$.
- İçteki ifadeler "$X + Y$'nin değili" biçimindedir. Dış ifade ise "$X + Y$" biçimindedir; bunun üstüne bir tümleyen eklenince NOR yapısına döner: $F' = \left((A' + B')' + (A + C')'\right)'$.

Tahtadaki devrede $A$ ve $B$ girişleri birleştirilmiş NOR'lardan geçip $A'$ ve $B'$ olur ve bir NOR'a girer; $C$ girişi birleştirilmiş bir NOR'dan geçip $C'$ olur ve $A$ ile birlikte ikinci NOR'a girer (ekrandan, 00:45:00).

Gerçekleme:

1. Girişleri birleştirilmiş NOR'larla $A'$ ve $B'$ üretilir.
2. Bir NOR $A'$ ve $B'$'yi alır: $(A' + B')' = AB$.
3. Girişleri birleştirilmiş bir NOR ile $C'$ üretilir.
4. Bir NOR $A$ ve $C'$'yi alır: $(A + C')' = A'C$.
5. Bir NOR bu iki çıkışı alır: $F'$.
6. Girişleri birleştirilmiş son bir NOR $F$'yi verir.

### 4.3 Bir öğrenci sorusu (konu dışı ama derse dair)

**Soru:** Bu konular laboratuvar çalışmasından önce işlenseydi daha iyi olmaz mıydı? **Cevap:** Hoca, ilk haftalardaki teorik konuların yoğun olduğunu ve bunları aceleye getirmeden, sindire sindire anlatmaya çalıştıklarını; bir yandan da deneylerin başlaması gerektiğini, bu yüzden teori ile laboratuvar arasında zaman zaman senkronizasyon kaymaları olduğunu söyledi. Konunun özünde yalnız De Morgan kuralı olduğu için önceden bakılarak rahatça anlaşılabileceğini belirtti.

## 5. Toplamlar Çarpımı: NOR Tasarımı

### 5.1 Toplamlar çarpımı nedir?

Bu kez içteki terimler toplam, dıştaki işlem çarpımdır. Tahtadaki örnek $F = (x + y + z)(x' + y')(z' + y)$ idi; her parantezin altı terim olarak çizildi (ekrandan, 01:00:00). İçteki terimlerin bazı değişkenlerinin tümleyenli olması önemli değildir; önemli olan her terimin bir toplam olması ve bu toplamların çarpılmasıdır. Genel gösterim:

$$F = \prod \sum x_i$$

### 5.2 Genel yöntem

İstenen kapı NOR, yani "$X + Y$'nin değili" biçimidir. Bunun için $F$'nin tümleyeni alınır. De Morgan ile bir toplamlar çarpımının tümleyeni, her toplam teriminin tümleyeninin toplamına dönüşür. Örnek:

$$\left((A + B)(C + D)\right)' = (A + B)' + (C + D)'$$

Genel olarak:

$$F' = \sum \left(\sum x_i\right)' \quad\Rightarrow\quad F = \left(\sum \left(\sum x_i\right)'\right)'$$

Hoca bütün bu dönüşümlerde hep De Morgan'dan yararlanıldığını tekrarladı.

### 5.3 Örnek: $F = (A + B)(A' + C)$

Tahtada "Örnek: $f(a,b,c) = [a+b][a'+c]$" yazılıydı (ekrandan, 01:05:00). İlk iş $F$'nin tümleyenini almaktır. Akılda tutulacak hedef: ifadeyi "toplamın değili" hâline getirmek.

$$F' = (A + B)' + (A' + C)'$$

İçteki iki terim "$X + Y$'nin değili" biçimindedir. Dış ifade ise "$X + Y$"dir; tahtada terimlerin altına "$\overline{x+y}$", dış toplamın altına "$x + y$" yazıldı (ekrandan, 01:05:00). Bir kez daha tümleyen alınırsa ifade tamamen NOR biçimine gelir:

$$F = \left((A + B)' + (A' + C)'\right)'$$

Gerçekleme:

1. Bir NOR $A$ ve $B$'yi alır: $(A + B)'$.
2. Girişleri birleştirilmiş bir NOR ile $A'$ üretilir ("NOR'larla çok kolay").
3. Bir NOR $A'$ ve $C$'yi alır: $(A' + C)'$.
4. Son NOR bu iki çıkışı alır ve doğrudan $F$'yi verir.

## 6. Toplamlar Çarpımı: NAND Tasarımı

### 6.1 Genel yöntem

Bu kez POS ifadesi NAND ile gerçeklenecektir. Her toplam terimi "çarpımın değili" biçimine getirilir. $A + B$ toplamının çift tümleyeni alınıp iç tümleyen De Morgan ile dağıtılırsa:

$$A + B = \left((A + B)'\right)' = (A' B')'$$

Yani terimdeki değişkenlerin tümleyenleri alınmış, bunlar çarpım hâline gelmiş ve üstte bir tümleyen kalmıştır. Genel olarak:

$$\sum x_i = \left(\prod x_i'\right)' \quad\Rightarrow\quad F = \prod \left(\prod x_i'\right)'$$

Tahtada bu adım $[a+b] = (a'b')'$ örneğiyle ve $F = \left(\prod (\prod x_i')'\right)''$ biçiminde yazıldı; çıkıştaki $F'$'nin girişleri birleştirilmiş bir NAND ile $F$'ye çevrildiği de çizildi (ekrandan, 01:10:00).

NAND tasarımında amaç "$X \cdot Y$'nin değili" biçimidir. İçteki işlemler bu biçimdedir, ama dışarıda yalnız bir çarpma vardır. Bunu NAND yapmak için bir tümleyen gerekir; bu kapının çıkışı $F'$ olur. $F'$'yi $F$'ye çevirmek için bir NAND tümleyen daha eklenir.

### 6.2 Örnek: $F = (A + B)(A' + C)$

- İçteki toplam terimlerinin çift tümleyeni alınır ve De Morgan ile dağıtılır: $A + B = (A'B')'$ ve $A' + C = (AC')'$.
- Böylece $F = (A'B')' \cdot (AC')'$. İçteki terimler "$X \cdot Y$'nin değili" biçimindedir.
- Dışarıda yalnız $X \cdot Y$ vardır; üstüne tümleyen eklenince $F' = \left((A'B')' (AC')'\right)'$ olur.
- $F$ için bir tümleyen daha: $F = \left(\left((A'B')' (AC')'\right)'\right)'$.

Tahtadaki son devre (ekrandan, 01:15:00): $A'$ ve $B'$ NAND tümleyenlerden bir NAND'a, $A$ ve $C'$ bir NAND'a girer; bu iki çıkış bir NAND'a girer ve çıkışı $f'$ diye işaretlenir; girişleri birleştirilmiş son NAND $f$'yi verir.

Gerçekleme:

1. Girişleri birleştirilmiş NAND'larla $A'$ ve $B'$ üretilir.
2. Bir NAND $A'$ ve $B'$'yi alır: $(A'B')' = A + B$.
3. Girişleri birleştirilmiş bir NAND ile $C'$ üretilir.
4. Bir NAND $A$ ve $C'$'yi alır: $(AC')' = A' + C$.
5. Bir NAND bu iki çıkışı alır: $F'$.
6. Girişleri birleştirilmiş son NAND $F$'yi verir.

**Soru:** Çıkışta bulunan ifade $F'$ değil mi, $F$'yi elde etmek için üstüne bir tümleyen daha konması gerekmez mi? **Cevap:** Evet, $F$'yi elde etmek için bir tümleyen kapısı daha eklenmelidir. Hoca dönüşüm kolay olduğu için çıkışta $F'$'de bıraktığını, ama son NAND tümleyenin çizimde gösterilmesinin daha doğru olacağını söyleyip ekledi.

> **Hocanın vurgusu:** Bütün bu tasarımlarda dönüşüm De Morgan kuralıyla yapılır. NAND tasarımında hedef "$X \cdot Y$'nin değili", NOR tasarımında hedef "$X + Y$'nin değili" biçimidir; dönüşüm boyunca bu kalıp akılda tutulmalıdır.

> **Ek bilgi (derste anlatılmadı):** Bu dört durum genel bir kurala bağlanabilir: SOP ifadesi doğal olarak iki katlı NAND-NAND, POS ifadesi doğal olarak iki katlı NOR-NOR yapısına dönüşür. "Ters" eşleşmelerde (SOP-NOR ve POS-NAND) çıkışta fazladan bir tümleyen kapısı ve girişlerde daha çok tümleyen gerekir.

## 7. Quine-McCluskey Tablo Yöntemi

Bu yöntem daha önce ödev olarak verilmişti. Ödev tablo şeklinde çözülecek olduğundan hoca yöntemi kitaptaki bir örnek üzerinden kısaca özetledi.

### 7.1 Örnek fonksiyon ve birinci adım

Dört değişkenli fonksiyon:

$$F(A, B, C, D) = \sum m(3, 7, 11, 12, 13, 14, 15)$$

İlk yapılacak iş, mintermleri ikili tabanda yazmak ve içerdikleri 1 sayısına göre sıralamaktır. Dört değişken olduğu için her sayı 4 bitle yazılır. Hoca 12, 13 ve 14'ü yazarken basamak ağırlıklarını kullandı: $12 = 8 + 4$, $13 = 8 + 4 + 1$, $14 = 8 + 4 + 2$.

Tahtadaki tablo (ekrandan, 01:35:00 ve 01:40:00):

| Minterm | İkili ($ABCD$) | 1 sayısı |
|---|---|---|
| 3 | 0011 | 2 |
| 7 | 0111 | 3 |
| 11 | 1011 | 3 |
| 12 | 1100 | 2 |
| 13 | 1101 | 3 |
| 14 | 1110 | 3 |
| 15 | 1111 | 4 |

Gruplar (birinci adım tablosu):

- İki 1 içerenler: 3 (0011), 12 (1100).
- Üç 1 içerenler: 7 (0111), 11 (1011), 13 (1101), 14 (1110).
- Dört 1 içeren: 15 (1111).

### 7.2 İkinci adım: komşu gruplar arası çiftler

Kural: Komşu iki gruptan alınan iki minterm arasında yalnız bir bitlik fark varsa aralarında ilişki vardır; bunlar birleştirilir ve değişen bitin yerine "-" (alt çizgi) yazılır. Hoca bu kuralı önce atladığını, bir öğrencinin uyarısıyla kitaptaki tanımı okuyarak düzelttiğini belirtti.

İki 1'li grup ile üç 1'li grup karşılaştırılır:

- 3 ile 7: yalnız $B$ değişiyor, birleşir: $0\text{-}11$.
- 3 ile 11: yalnız $A$ değişiyor, birleşir: $\text{-}011$.
- 3 ile 13 ve 3 ile 14: birden fazla bit değişiyor, birleşmez.
- 12 ile 7 ve 12 ile 11: birden fazla bit değişiyor, birleşmez.
- 12 ile 13: $A, B$ ikisinde de 1, $C$ ikisinde de 0, yalnız $D$ değişiyor: $110\text{-}$.
- 12 ile 14: $D$ ikisinde de 0, $A, B$ 1, yalnız $C$ değişiyor: $11\text{-}0$.

Üç 1'li grup ile 15 karşılaştırılır. 15'in bütün bitleri 1 olduğu için hepsiyle tek bit farkı vardır:

- 7 ile 15: $\text{-}111$.
- 11 ile 15: $1\text{-}11$.
- 13 ile 15: $11\text{-}1$.
- 14 ile 15: $111\text{-}$.

### 7.3 Üçüncü adım: çiftlerden dörtlüler

Artık iki blok vardır (birinci ve ikinci karşılaştırmadan gelen çiftler). Yine bir bit farkına bakılır; "-" işaretlerinin aynı yerde olması gerekir.

- 3,7 ($0\text{-}11$) ile 11,15 ($1\text{-}11$): "-" aynı yerde, yalnız $A$ değişiyor, birleşir: $\text{--}11$.
- 3,7 ile 13,15 ya da 14,15: uyumlu değil.
- 3,11 ($\text{-}011$) ile 7,15 ($\text{-}111$): yalnız $B$ değişiyor, birleşir: $\text{--}11$.
- 12,13 ($110\text{-}$) ile 14,15 ($111\text{-}$): yalnız $C$ değişiyor, birleşir: $11\text{--}$.
- 12,14 ($11\text{-}0$) ile 13,15 ($11\text{-}1$): yalnız $D$ değişiyor, birleşir: $11\text{--}$.

Sonuçta iki farklı dörtlü kalır:

- 3, 7, 11, 15 (ve aynısı olan 3, 11, 7, 15): $\text{--}11$.
- 12, 13, 14, 15 (ve aynısı olan 12, 14, 13, 15): $11\text{--}$.

### 7.4 Sonucun okunması

Aynı sonucu veren iki satırdan biri alınır. Sabit kalan bitler terimi verir: $\text{--}11$ satırında $C$ ve $D$ 1'dir, yani terim $CD$; $11\text{--}$ satırında $A$ ve $B$ 1'dir, yani terim $AB$:

$$F(A, B, C, D) = CD + AB$$

Hoca okumayı şöyle genelleştirdi ve tahtaya da yazdı (ekrandan, 01:40:00): Bir satır "$1\text{-}1\text{-}$" olsaydı terim $AC$ olacaktı. Bütün bitler "-" olsaydı ifade 1 olacaktı.

### 7.5 Kullanılmayan terimler üzerine soru-cevap

**Soru:** Bir minterm ikinci adımda hiçbir terimle birleşemezse (ör. sağ tarafa hiç geçmezse) ne yapılır? **Cevap:** Uzun bir tartışmanın sonunda varılan sonuç şudur: Birleşemeyen terim indirgenemez; ifadeye olduğu gibi (kendi çarpım terimiyle) eklenir. Öğrencilerin okuduğu kitap da dördüncü adımda, ilişkilendirme sürecinde ilişkiye sokulamayan terim çiftleri ve dörtlülerinin ele alınarak indirgenmiş lojik ifadenin bulunduğunu söyler. Hoca da bunu "indirgenemeyen bir eleman olarak o adımda ifadeye eklenir" diye özetledi.

**Soru:** İnternetteki çözümlerde sonda bir tablo daha kurulup son bir sadeleştirme yapılıyor; bu nedir? **Cevap:** Hoca bunun indirgeme adımlarının tekrarlanması gibi göründüğünü, tablonun daha çok adıma gidebildiğini söyledi; kitaptaki ikinci örnekte bütün bitlerin "-" hâline gelebildiğini gösterdi.

Kitaptaki ikinci örnek $F(A, B, C) = \sum m(0, 1, 2, 3, 4, 5, 6, 7)$ üzerinden bir ayrıntı daha konuşuldu: Üçüncü adımda $0,1,2,3$ dörtlüsü ile $0,2,1,3$ dörtlüsü aynı terimi ($0\text{--}$) verir. Bu durumda yalnız biri alınır; elemanların sırası farklı olsa da aynı dörtlü olduğu için ikincisini ayrıca eklemeye gerek yoktur.

> **Ek bilgi (derste anlatılmadı):** Quine-McCluskey'nin tam hâlinde, birleştirme bittikten sonra kalan terimlere "asal implikant" denir ve bir asal implikant tablosu kurulur. Bu tabloda her mintermi kapsayan asal implikantlar işaretlenir; bir mintermi tek başına kapsayan "temel asal implikantlar" önce seçilir, kalan mintermler en az sayıda ek terimle örtülür. Öğrencinin sözünü ettiği sondaki tablo büyük olasılıkla budur.

### 7.6 Yöntem nerede işe yarar?

Hoca'nın sorusu üzerine bir öğrencinin cevabı onaylandı: Quine-McCluskey, değişken sayısı fazla olduğunda ve çözüm bir program olarak yinelemeli (iteratif) yazılmak istendiğinde kolaylık sağlar. Karnaugh haritalarında dört, hadi beş değişkene kadar komşulukları bulmak mümkündür, ama sonrasında kolay değildir. Quine-McCluskey koda dökülmeye daha yakındır.

## 8. Simülasyon Araçları

Dersin sonunda, laboratuvarda yapılan simülasyonlar için kullanılan programlar konuşuldu:

- **Logisim:** Öğrencilerin çoğunun kullandığı araç; indirilerek kullanılır, kurulum gerektirmez.
- **Digital:** Java ile yazılmış, arayüzü basit ve yeni bir program; bir öğrenci kullanımının kolay olduğunu söyledi.
- **LogicWorks:** Hoca'nın sorduğu bir başka lojik devre aracı.
- **Multisim:** Elektronik devre simülasyonu için kullanılan bir uygulama.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): $F(A,B,C) = A'B'C + A'BC + ABC' + ABC$ fonksiyonunu indirgeyin ve 74LS00 (NAND) kapılarıyla gerçekleyin.

> **Çözüm (derste verildi):** Karnaugh haritasıyla $F = A'C + AB$. De Morgan ile $F = \left((A'C)'(AB)'\right)'$. Bir NAND ile $A'$, iki NAND ile $(A'C)'$ ve $(AB)'$, son NAND ile $F$: toplam dört NAND, tek bir 74LS00.

**Soru 2** (ekrandan, 00:45:00): Aynı fonksiyonu ($F = AB + A'C$) yalnız NOR kapılarıyla gerçekleyin.

> **Çözüm (derste verildi):** $AB = (A'+B')'$, $A'C = (A + C')'$. $F' = \left((A'+B')' + (A+C')'\right)'$ bir NOR ile elde edilir; $F$ için çıkışa girişleri birleştirilmiş bir NOR eklenir. $A'$, $B'$, $C'$ NOR tümleyenlerle üretilir.

**Soru 3** (ekrandan, 01:05:00 ve 01:15:00): $F(A,B,C) = (A+B)(A'+C)$ fonksiyonunu önce yalnız NOR, sonra yalnız NAND kapılarıyla gerçekleyin.

> **Çözüm (derste verildi):** NOR: $F = \left((A+B)' + (A'+C)'\right)'$; iki iç NOR ve bir çıkış NOR'u, $A'$ için bir NOR tümleyen. NAND: $F = (A'B')'(AC')'$; iki iç NAND'ın çıkışları bir NAND'a girer ve $F'$ verir, son NAND tümleyen $F$'yi üretir. $A'$, $B'$, $C'$ NAND tümleyenlerle elde edilir.

**Soru 4** (ekrandan, 01:35:00): $F(A,B,C,D) = \sum m(3, 7, 11, 12, 13, 14, 15)$ fonksiyonunu Quine-McCluskey tablo yöntemiyle indirgeyin.

> **Çözüm (derste verildi):** Gruplar: $\{3, 12\}$, $\{7, 11, 13, 14\}$, $\{15\}$. Çiftler: 3-7, 3-11, 12-13, 12-14, 7-15, 11-15, 13-15, 14-15. Dörtlüler: $3,7,11,15 = \text{--}11$ ve $12,13,14,15 = 11\text{--}$. Sonuç $F = CD + AB$.

**Soru 5** (derste sözlü, 01:44:24): Quine-McCluskey yöntemi nerede işe yarar?

> **Çözüm (derste verildi):** Değişken sayısının fazla olduğu ve indirgemenin bir programla yinelemeli olarak yapılacağı durumlarda. Karnaugh haritası dört-beş değişkenden sonra pratik değildir.

## Dersin Toparlaması

Bu derste, indirgenmiş lojik ifadelerin tek tür kapıyla (yalnız NAND ya da yalnız NOR) nasıl gerçekleneceği dört durum üzerinden işlendi: çarpımlar toplamı için NAND ve NOR, toplamlar çarpımı için NOR ve NAND. Hepsinin ortak aracı çift tümleyen ve De Morgan kuralıdır. SOP ifadesi doğal olarak NAND-NAND, POS ifadesi doğal olarak NOR-NOR yapısına oturur; ters eşleşmelerde çıkışta bir tümleyen kapısı daha gerekir. Değişken tümleyenleri ise girişleri birleştirilmiş NAND ya da NOR'larla kolayca elde edilir. Önce indirgemek ve tek tür kapı kullanmak, çip sayısını ve maliyeti azaltır.

Dersin ikinci kısmında Karnaugh haritasına alternatif olan Quine-McCluskey tablo yöntemi bir örnekle özetlendi: mintermlerin 1 sayısına göre gruplanması, bir bit farkı olan komşuların birleştirilmesi ve çiftlerden dörtlülere geçilmesi. Bir sonraki derste kombinezonsal (birleşik) devrelere geçilip bu konudaki sorular çözülecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
