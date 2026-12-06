# Ders 1 Genişletilmiş Notu: Karnaugh Haritasıyla SOP/POS ve NAND/NOR Gerçekleme, Kümeler, Diziler, Sayı Sistemleri, Bağıntılar ve Fonksiyonlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Lojik Devre Analizinin Adımları
- 2. SOP ve POS Gösterimleri
- 3. Yalnız NAND ya da Yalnız NOR ile Gerçekleme
- 4. Gray Kod
- 5. Karnaugh Haritası Örnekleri
- 6. Sınav Senaryosu: Dört Jüri Üyesi
- 7. Mintermlerle Verilen Fonksiyon
- 8. Beş Değişkenli Karnaugh Haritası
- 9. NAND ve NOR ile Devre Çizimi
- 10. Kümeler
- 11. Diziler, Toplam ve Çarpım Sembolleri
- 12. Karakter Katarları
- 13. Sayı Sistemleri
- 14. Bağıntılar
- 15. Bağıntı Özellikleri
- 16. Denklik ve Sıralama Bağıntıları, Hasse Diyagramı
- 17. Kapanış ve Warshall Algoritması
- 18. Bağıntı Matrisleri
- 19. Fonksiyonlar
- Örnek Sorular
- Dersin Toparlaması

## 1. Lojik Devre Analizinin Adımları

Ders, önceki haftada işlenen lojik devreler konusunun kalan kısımlarıyla başladı. Hoca bir lojik devrenin analizini beş adımda özetledi (ekrandan, 00:05:00):

- 1) Giriş sayısı $n$ ve çıkış sayısı $m$ bulunur; devre bir kutu olarak, $n$ girişli ve $m$ çıkışlı çizilir.
- 2) $2^n$ satırlık doğruluk tablosu kurulur.
- 3) Tablodan $f(x_1, x_2, \dots, x_n)$ fonksiyonu yazılır.
- 4) Fonksiyon sadeleştirilir.
- 5) Lojik devre gerçeklenir.

Sadeleştirme temelde iki yolla yapılır: Boole cebri kurallarıyla ya da Karnaugh haritası gibi yöntemlerle. Üçüncü bir yol algoritmik yaklaşımdır. Hoca bunun bu dersin kapsamında olmadığını, lojik devreler dersinde anlatılacağını söyledi. Adı Quine-McCluskey yöntemi ya da tablo (tabular) yöntemidir. Algoritmanın karmaşıklığı yüksektir, ama Karnaugh haritasının zorlaştığı 5, 6, 7 değişkenli durumlarda analizi hızlandırır.

> **Ek bilgi (derste anlatılmadı):** Quine-McCluskey yönteminde mintermler içerdikleri 1 sayısına göre gruplanır ve yalnız bir bitte farklı olan terimler adım adım birleştirilerek asal çarpanlar (prime implicants) bulunur. Yöntem bilgisayarda uygulanabilir, ama değişken sayısı arttıkça işlem sayısı üstel olarak büyür.

## 2. SOP ve POS Gösterimleri

Doğruluk tablosundan fonksiyon yazarken genelde iki gösterim kullanılır.

**SOP (sum of products, çarpımların toplamı):** Parantez içinde çarpımlar, parantezler arasında toplama bulunur, örneğin $(A\overline{B}C) + (\overline{A}B\overline{C}) + \dots$. Bu terimlere minterm denir ve gösterim $\Sigma$ ile kısaltılır. Örneğin $\Sigma(1,3,4,8,14)$ yazıldığında $m_1 + m_3 + m_4 + m_8 + m_{14}$ kastedilir: doğruluk tablosunda 1., 3., 4., 8. ve 14. mintermlerin satırları 1, diğerleri 0'dır.

**POS (product of sums, toplamların çarpımı):** Bu kez parantez içinde toplamlar, parantezler arasında çarpma bulunur, örneğin $(A + \overline{B} + \overline{C} + D)\cdot(\overline{A} + \overline{B} + \overline{C})$. Bu terimlere maxterm denir ve gösterim $\Pi$ ile yapılır: $\Pi(1,3,7) = M_1 \cdot M_3 \cdot M_7$.

Bu gösterimler, fonksiyonların ve devrelerin evrensel kapılar cinsinden (yalnız NAND ya da yalnız NOR) tasarlanmasını mümkün kılar. Bu da devrenin fiziksel boyutunu küçültmeye yarar.

## 3. Yalnız NAND ya da Yalnız NOR ile Gerçekleme

### 3.1 NAND

Devreyi yalnız NAND kapılarıyla kurmak için fonksiyon önce SOP biçiminde elde edilir, örneğin $f = x_1\overline{x_2}x_3 + \dots$. Sonra fonksiyonun iki kez tümleyeni alınır; bu fonksiyonu değiştirmez. İçteki tümleyen De Morgan kuralıyla açılır: aradaki artılar çarpıya döner, çarpım terimleri tümlenmiş hale gelir. Dıştaki tümleyen ise olduğu gibi kalır:

$$f = P_1 + P_2 + \dots = \overline{\overline{P_1 + P_2 + \dots}} = \overline{\overline{P_1}\cdot\overline{P_2}\cdots}$$

Her $\overline{P_i}$ bir NAND kapısıdır (AND ve ardından NOT). En dıştaki çarpım ve tümleyen de bir NAND kapısıdır. Böylece devre tamamen NAND kapılarına getirilmiş olur.

### 3.2 NOR

NOR için fonksiyon POS biçiminde olmalıdır, örneğin $f = (x_1 + x_2 + x_3)\cdot(\overline{x_1} + \overline{x_2})$. Yine iki kez tümleyen alınır. İçteki tümleyen bu kez aradaki çarpıları artıya çevirir:

$$f = S_1 \cdot S_2 = \overline{\overline{S_1 \cdot S_2}} = \overline{\overline{S_1} + \overline{S_2}}$$

$\overline{S_1}$ ve $\overline{S_2}$ birer NOR kapısıdır; dıştaki OR ve tümleyen de son NOR kapısını verir. Her toplam terimi ayrıca kendi içinde tasarlanır.

### 3.3 Karnaugh haritasından iki biçim

SOP biçimi Karnaugh haritasında 1'ler gruplanarak yazılır. POS biçimini yazmak için ise 0'lar gruplanır.

## 4. Gray Kod

Hoca, Karnaugh haritasının satır ve sütunlarının hangi koda göre yazıldığını sordu. Öğrenciler Gray kod cevabını verdi. Gray kodun özelliği ardışık iki kod arasında yalnız bir bitin değişmesidir.

Normal doğruluk tablosu ikili sayma düzeniyle (derste BCD kod diye anıldı) yazılır: en sağdaki sütun birer birer, ortadaki ikişer ikişer, soldaki dörder dörder değişir; satırlar sırayla $0, 1, 2, \dots, 7$ olur ve minterm numarası satırın ondalık karşılığıdır. Bu düzende bazı ardışık satırlar arasında iki bit değişir (örneğin $001 \to 010$).

Gray kod aynalama yöntemiyle üretilir:

- $0$ ve $1$ yazılır.
- İkinin bir kuvvetine gelindiğinde bir çizgi çekilir ve liste aynalanır ($1, 0$). Üst yarının başına 0, alt yarının başına 1 eklenir: $00, 01, 11, 10$.
- Dört terime gelince yine aynalanır ve aynı işlem yapılır: $000, 001, 011, 010, 110, 111, 101, 100$.

Bu dizinin ondalık karşılıkları $0, 1, 3, 2, 6, 7, 5, 4$ olur. Dört bit için aynı işlem bir kez daha uygulanır. İki değişkenli haritada sıra $00, 01, 11, 10$'dur. Komşu hücrelerin tek bitte farklı olması sadeleştirmeyi kolaylaştırır.

## 5. Karnaugh Haritası Örnekleri

### 5.1 Üç değişkenli örnek

Senaryo verilmeden bir harita doldurulmuş olsun (ekrandan, 00:20:00):

| $A \backslash BC$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 0 | 0 | 1 | 1 | 0 |
| 1 | 0 | 1 | 1 | 0 |

Sekizli grup yapılamaz ama ortadaki iki sütun dörtlü bir grup oluşturur. Bu grupta $A$ $0$'dan $1$'e değiştiği için alınmaz, $B$ de değiştiği için alınmaz. $C$ grubun tamamında 1'dir; bu yüzden terim $C$ olur ($C$ 0'da sabit kalsaydı $\overline{C}$ yazılırdı). SOP: $f(A,B,C) = C$.

POS için 0'lar gruplanır: kenardaki iki sütun (haritanın sağ ve sol kenarı komşudur) dörtlü bir grup oluşturur. POS'ta sıfır olan yer tersinden ifade edilir: 0'lar 1 gibi, 1'ler 0 gibi düşünülür. $A$ ve $B$ değişir, alınmaz. $C$ bu grupta 0'da sabittir; POS'ta bu, $C$'nin kendisinin yazılması demektir. POS: $f(A,B,C) = C$. Tek terim olduğu için iki sonucun aynı çıkması şaşırtıcı görünmez.

### 5.2 Dört değişkenli örnek

Hoca öğrencilere lojik devreler dersinde hangi konuda olduklarını sordu; bu derste konunun biraz önden gidildiğini, bunun o derse de faydası olacağını söyledi.

Haritada $AB \in \{01, 11\}$ ve $CD \in \{01, 11\}$ olan dört hücre 1, diğerleri 0 olsun (ekrandan, 00:25:00).

SOP: Ortadaki dörtlü grupta $A$ değişir, alınmaz. $B$ 1'de sabittir, alınır. $C$ değişir, alınmaz. $D$ 1'de sabittir, alınır. $f(A,B,C,D) = BD$.

POS: 0'lar gruplanır. Hoca önce üst satırı ($AB = 00$) dörtlü, alt satırı ($AB = 10$) dörtlü ve kenar sütunları ($CD = 00$ ve $10$) sekizli grup olarak aldı. Kalan 0'lar kendi içinde bir grup oluşturuyorsa onları başka gruplara da sokmaya gerek yoktur; gereksiz örtüşme fazladan sadeleştirme gerektirir.

- Üst satır: $A$ ve $B$ 0'da sabittir. POS'ta tersinden düşünülür: $(A + B)$.
- Alt satır: $A$ 1'de, $B$ 0'da sabittir: $(\overline{A} + B)$.
- Kenar sütunlar: $A$, $B$ ve $C$ değişir, $D$ 0'da sabittir: $(D)$.

$$f(A,B,C,D) = (A+B)(\overline{A}+B)D$$

**Soru:** Üst ve alt satırlar birlikte sekizli bir grup olarak alınamaz mı? **Cevap:** Alınabilir. O zaman bu sekizli grupta $A$ değişir, $B$ 0'da sabittir, $C$ ve $D$ değişir; terim $(B)$ olur. Kenar sütunlar $(D)$ verdiği için doğrudan $f = B \cdot D$ bulunur.

Uzun yoldan bulunan ifadenin de $BD$'ye eşit olduğu cebirle gösterildi (ekrandan, 00:25:00):

$$(A+B)(\overline{A}+B)D = (A\overline{A} + AB + \overline{A}B + BB)D$$

$A\overline{A} = 0$ ve $BB = B$ olduğundan $B$ parantezine alınınca

$$B(1 + A + \overline{A})D = BD$$

çıkar; $1$ ile herhangi bir şeyin toplamı (OR) 1'dir.

> **Hocanın vurgusu:** İster SOP ister POS ile çalışın, sonucun aynı olması gerekir. POS'a aktarırken 0'lar 1 gibi, 1'ler 0 gibi düşünülür, yani tersten yazılır; parantez içinde toplama, parantezler arasında çarpma kullanılır.

## 6. Sınav Senaryosu: Dört Jüri Üyesi

Hoca daha önce derste yazdırdığı bir sınav sorusunu öğrencilerle birlikte hatırladı. Bir sınavda dört jüri üyesi ($A$, $B$, $C$, $D$) vardır. Her biri ya kendi puanını verir ya da vermez; ağırlıklar $A = 20$, $B = 25$, $C = 15$, $D = 40$'tır (ekrandan, 00:30:00). Toplam 65 ve üzeri olursa kişi başarılı sayılır; çıkış $Z$ ile gösterilir.

<!-- BELİRSİZ: Karede B'nin ağırlığı el yazısında "23" gibi görünüyor; altyazıda 25 deniyor. Not 25 ile yazıldı. -->

Dört giriş ve bir çıkış olduğu için 4×1'lik bir devre ve $2^4 = 16$ satırlık bir doğruluk tablosu gerekir. Tablo doldurulurken her satırda 1 olan jürilerin ağırlıkları toplanır. Örneğin $0101$ satırında $25 + 40 = 65$ olduğu için çıkış 1'dir. Tablo kurulurken $1110$ satırı önce 1 yazıldı; bir öğrenci $20 + 25 + 15 = 60$ olduğunu, 65'e ulaşmadığını söyledi ve satır 0'a düzeltildi.

Hocanın haritasında 1'ler $0101$, $1101$, $1111$ ve $1011$ hücrelerindeydi (ekrandan, 00:35:00):

| $AB \backslash CD$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 00 | 0 | 0 | 0 | 0 |
| 01 | 0 | 1 | 0 | 0 |
| 11 | 0 | 1 | 1 | 0 |
| 10 | 0 | 0 | 1 | 0 |

> **Ders sonrası not:** $0111$ satırında $B + C + D = 25 + 15 + 40 = 80 \ge 65$ olduğu için çıkış 1 olmalıdır; hocanın haritasında bu hücre 0 kalmıştır. Doğru fonksiyon $\Sigma(5,7,11,13,15)$'tir ve sadeleştirilmiş hali $f = BD + ACD = D(A+B)(B+C)$ olur (python ile doğrulandı). Aşağıdaki adımlar hocanın haritası üzerinden anlatılmıştır; yöntem aynıdır.

### 6.1 SOP ve NAND

Çapraz komşuluk olmadığı için iki ikili grup alınır:

- $0101$ ve $1101$: $A$ değişir; $B$ 1'de, $C$ 0'da, $D$ 1'de sabittir: $B\overline{C}D$.
- $1111$ ve $1011$: $A$ 1'de sabittir, $B$ değişir; $C$ ve $D$ 1'de sabittir: $ACD$.

$$f(A,B,C,D) = B\overline{C}D + ACD$$

Yalnız NAND ile yapmak için iki kez tümleyen alınır (ekrandan, 00:35:00):

$$f = \overline{\overline{B\overline{C}D}\cdot\overline{ACD}}$$

Her parantez bir NAND kapısı, en dıştaki de son NAND kapısıdır. Hoca çizimi göstermedi; girişler çekilip kapılar bu ifadeye göre bağlanır.

### 6.2 POS ve NOR

NOR için 0'lar gruplanır (ekrandan, 00:35:00, 01:05:00):

- Kenar sütunlar ($CD = 00$ ve $10$) sekizli grup oluşturur: $A$, $B$, $C$ değişir; $D$ 0'da sabittir, POS'ta $(D)$ yazılır.
- Üst satır ($AB = 00$): $A$ ve $B$ 0'da sabittir: $(A + B)$.
- $AB \in \{00, 01\}$, $CD \in \{11, 10\}$ dörtlüsü: $A$ 0'da, $C$ 1'de sabittir: $(A + \overline{C})$.
- $B = 0$, $C = 0$ olan dörtlü ($AB \in \{00, 10\}$, $CD \in \{00, 01\}$): $(B + C)$.

$$f(A,B,C,D) = D\,(A+B)\,(A+\overline{C})\,(B+C)$$

Arada çarpma olduğu, öğrencilere de hatırlatıldı. Ders arasından sonra hoca bu grupları yeniden kontrol etti; son grubun $(B + C + D)$ olup olmadığını tartıştı, $D$'nin o grupta değiştiğini görüp $(B+C)$'de karar kıldı. NOR biçimi:

$$f = \overline{\overline{D} + \overline{A+B} + \overline{A+\overline{C}} + \overline{B+C}}$$

### 6.3 İki biçimin cebirle karşılaştırılması

Hoca POS ifadesini açarak SOP sonucuna ulaşmaya çalıştı (ekrandan, 00:40:00, 01:05:00). $(A+B)(A+\overline{C}) = A + A\overline{C} + AB + B\overline{C}$ ($AA = A$) ve $(B+C)D = BD + CD$ çarpılıp terimler sadeleştirildi; $C\overline{C} = 0$ olan terimler düştü, $ABD$ parantezinde $1 + C + \overline{C} + \dots = 1$ bulundu. Sonuç:

$$ABD + ACD + B\overline{C}D$$

$B\overline{C}D + ACD$'ye göre fazladan bir $ABD$ terimi kaldı. Hoca bunun konsensüs kuralıyla gideceğini, ama kuralı o an hatırlayamadığını, çözümü ayrıca paylaşacağını söyledi.

> **Ders sonrası not:** Konsensüs teoremi $XY + \overline{X}Z + YZ = XY + \overline{X}Z$'dir. $X = C$, $Y = AD$, $Z = BD$ alınırsa $ACD + B\overline{C}D + ABD = ACD + B\overline{C}D$ olur; yani $ABD$ gerçekten fazladır ve iki biçim aynı fonksiyonu verir (python ile doğrulandı).

## 7. Mintermlerle Verilen Fonksiyon

Hoca, sınavda senaryo yerine doğrudan mintermlerin verilebileceğini söyledi: bir lojik devre $\Sigma(1,3,4,6)$ ile tanımlanmış olsun (ekrandan, 00:45:00).

En büyük minterm 6'dır. 6'yı gösterebilmek için en az 3 bit gerekir ($2^3 = 8$ durum, en çok 7 gösterilebilir). Değişkenler $A, B, C$ olur. Doğruluk tablosunda 1, 3, 4 ve 6. satırlar 1'dir:

| satır | $A$ | $B$ | $C$ | $f$ |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 |
| 1 | 0 | 0 | 1 | 1 |
| 2 | 0 | 1 | 0 | 0 |
| 3 | 0 | 1 | 1 | 1 |
| 4 | 1 | 0 | 0 | 1 |
| 5 | 1 | 0 | 1 | 0 |
| 6 | 1 | 1 | 0 | 1 |
| 7 | 1 | 1 | 1 | 0 |

**Boole cebriyle:** Mintermler tek tek yazılır:

$$f = \overline{A}\,\overline{B}C + \overline{A}BC + A\overline{B}\,\overline{C} + AB\overline{C}$$

İlk iki terimde $\overline{A}C$ parantezine alınınca $(\overline{B} + B) = 1$ olur ve $B$ gider: $\overline{A}C$. Son iki terimde $A\overline{C}$ parantezine alınınca yine $B$ gider: $A\overline{C}$.

$$f = \overline{A}C + A\overline{C} = A \oplus C$$

Hoca bunun bir XOR olduğunu belirtti.

> **Ders sonrası not:** Hoca bu adıma konsensüs dedi; burada kullanılan kural aslında birleştirme kuralıdır ($XY + X\overline{Y} = X$). Konsensüs kuralı yukarıdaki 6.3'teki gibi üç terimli bir yapıya uygulanır.

**Karnaugh haritasıyla:** $001$ ve $011$ hücreleri ($A = 0$ satırında komşu) bir grup: $A$ 0'da sabit, $B$ değişir, $C$ 1'de sabit: $\overline{A}C$. $100$ ve $110$ hücreleri (kenar komşuluğu) bir grup: $A$ 1'de sabit, $C$ 0'da sabit: $A\overline{C}$. Sonuç aynıdır.

**POS ile:** 0'lar gruplanır. $A = 1$ satırındaki $101$, $111$ hücreleri: $A$ 1'de sabit ($\overline{A}$), $C$ 1'de sabit ($\overline{C}$): $(\overline{A} + \overline{C})$. $A = 0$ satırındaki $000$, $010$ hücreleri: $(A + C)$.

$$f = (\overline{A} + \overline{C})(A + C) = A\overline{A} + \overline{A}C + A\overline{C} + C\overline{C} = \overline{A}C + A\overline{C}$$

Bundan sonrası devrenin çizimidir; soru SOP ya da POS olarak nasıl sorulursa ona göre düzenleme yapılır.

## 8. Beş Değişkenli Karnaugh Haritası

Beş değişkenli harita için bir yöntem şudur: $A, B, C, D$ için iki ayrı dört değişkenli harita çizilir, biri $E = 0$, diğeri $E = 1$ için. Gruplama artık üç boyutlu düşünülür. Örneğin iki haritada da aynı konumda bir dörtlü grup varsa, bu iki dörtlü birlikte gruplanır. Bu grupta $A$ değişir, $B$ sabittir, $C$ değişir, $D$ sabittir ve $E$ de değiştiği için alınmaz: terim $BD$ olur. Grup yalnız $E = 0$ haritasında olsaydı terime $\overline{E}$ eklenirdi.

Bu yöntemde üç boyutlu düşünmek zor olduğu için tablo yöntemi daha kolay gelir. Hoca önceki hafta bunun için başka bir yöntem (boyut indirgeme) gösterdiğini hatırlattı.

## 9. NAND ve NOR ile Devre Çizimi

Hoca, NAND ve NOR ile devrenin nasıl çizileceğini bir örnekle gösterdi (ekrandan, 00:50:00).

**NAND:** Fonksiyon SOP biçiminde olmalıdır: $f = xy + yz$. İki kez tümleyen alınınca

$$f = \overline{\overline{xy}\cdot\overline{yz}}$$

olur. Çizim: $x$ ve $y$ girişleri bir AND'e girer ve tümleyeni alınır (NAND); $y$ ve $z$ girişleri de bir NAND'e girer. Bu iki çıkış üçüncü bir NAND kapısına verilir. Devrenin tamamı NAND kapılarıyla çizilmiş olur.

**NOR:** Bu kez POS biçiminde bir ifade gerekir: $f = (x+y)(y+z)$. İki kez tümleyen alınınca

$$f = \overline{\overline{x+y} + \overline{y+z}}$$

olur. $x$ ve $y$ bir OR'a girip tümlenir (NOR), $y$ ve $z$ de bir NOR'a girer; iki çıkış son NOR kapısına verilir.

Önemli olan, ifadeyi bulup bu biçime çevirmektir; ondan sonra kapıların çizimi bellidir: AND'in sonuna bir NOT eklenirse NAND, OR'un sonuna bir NOT eklenirse NOR olur.

> **Hocanın vurgusu:** Ayrık matematik dersinde bu konudan soru genelde bir senaryo metniyle gelir. Metin anlaşılır; adım adım devrenin lojik şeması, doğruluk tablosu ve fonksiyon bulunur. Soruda Boole kurallarıyla indirgeme istenirse o kurallarla, Karnaugh haritası istenirse haritayla SOP ya da POS cinsinden yazılır.

## 10. Kümeler

Aradan sonra yeni bir konuya geçildi: ayrık matematikteki kavramlar ile algoritmalar ve bilgisayar bilimleri arasında bağlantı kurulacak. Hoca, bir kısmı bilinen konular olduğu için hızlı geçeceğini, yeni olan kısımlarda ayrıntıya gireceğini söyledi.

### 10.1 Temel kavramlar

Matematiğin çoğu konusunun temeli kümelerdir; sayı kümeleri üzerinde fonksiyonlar ve diğer konular kurulur. Küme, birbirinden ayrı nesnelerden oluşan topluluktur. Elemanlar liste halinde ya da tanımla ("$x$ öyle ki ...") gösterilir; örneğin tek sayılardan oluşan bir küme $\{x \mid x = 2k + 1\}$ biçiminde tanımlanabilir.

- **Sonlu ve sonsuz küme:** Eleman sayısı belli bir sayıda kalıyorsa sonlu, sonsuzsa sonsuz kümedir (infinite set). Açık ve kapalı aralıklar bilinen kavramlardır.
- **Boş küme:** Null set ya da void set; $\emptyset$ ya da $\{\}$ ile gösterilir.
- **Evrensel küme:** Söz konusu elemanların bütün alanını (domain) kapsayan kümedir. Görelidir: alan doğal sayılarsa bir evrensel küme, gerçel sayılarsa başka bir evrensel küme olur. Örneğin "1 ile 10 arasındaki doğal sayılar" deniyorsa evrensel küme $\{1, 2, \dots, 10\}$'dur.
- $\emptyset$ boş kümedir; $\{\emptyset\}$ ise elemanı $\emptyset$ olan bir kümedir. İkisi aynı değildir.

### 10.2 Kardinalite

Kardinalite, kümenin eleman sayısıdır ve $|S|$ ile gösterilir; sonsuz kümelerde kardinalite sonsuzdur. Slayttaki örnekler (ekrandan, 01:15:00):

- $S = \{1,2,3\}$ için $|S| = 3$.
- $S = \{3,3,3,3,3\}$ için $|S| = 1$; kümede elemanlar tekildir, tekrarlar bir kez sayılır.
- $S = \emptyset$ için $|S| = 0$.
- $S = \{\emptyset, \{\emptyset\}, \{\emptyset, \{\emptyset\}\}\}$ için $|S| = 3$; virgüllerle ayrılan üç eleman vardır.
- $S = \{0,1,2,3,\dots\}$ için $|S|$ sonsuzdur.

### 10.3 Alt küme ve seçme

Bir kümeden alt küme oluşturmak seçme işlemlerinde gerekir: kombinasyon, sıralama (faktöriyel) ya da hem seçip hem sıralama. $n$ elemanlı bir kümeden $r$ eleman seçilecekse $n \ge r$ olmalıdır ve sayı $C(n, r) = \binom{n}{r}$ ile verilir. Kombinatoryal problemlerde karmaşıklık genelde üstel ya da faktöriyel ifadelerle verilir. Örnek (ekrandan, 01:15:00):

$$\binom{9}{2} = \frac{9 \cdot 8}{2 \cdot 1} = 36$$

$r > n$ ise seçilen şey elemanlar değil yerler olur. Örnek soru: 4 mektup 6 kutuya kaç farklı şekilde atılır? Aynı kutuya birden çok mektup atılabiliyorsa her mektup 6 farklı kutuya gidebilir: $6^4 = 1296$. Her mektup farklı kutuya atılacaksa $6 \cdot 5 \cdot 4 \cdot 3 = 360$ olur. Bu durumda "$n$'nin $r$'lisi" yerine "$r$'nin $n$'lisi" gibi düşünülür.

### 10.4 Alt küme, öz alt küme, eleman

$X$'in bütün elemanları $Y$'de de varsa $X$, $Y$'nin alt kümesidir: $X \subseteq Y$. $X = Y$ ise ikisi birbirinin alt kümesidir. $X \subseteq Y$ olup $Y \not\subseteq X$ ise $X$, $Y$'nin öz alt kümesidir (proper subset): $X \subset Y$. $x \in S$, "$x$, $S$'nin elemanıdır" demektir.

Hoca üniversite sınavında görülen "$\{a\}$, $A$'nın elemanı mı, alt kümesi mi?" türü soruları hatırlattı: eleman ilişkisi ve alt küme ilişkisi gösterimde dikkatle ayrılmalıdır.

<!-- BELİRSİZ: Hocanın eleman/alt küme örneğindeki kümeler altyazıdan ve karelerden çıkarılamadı. -->

Alt küme tanımı mantık diliyle şöyle yazılır:

$$A \subseteq B \iff \forall x\,(x \in A \rightarrow x \in B)$$

$B$'de olup $A$'da olmayan elemanlar bulunabilir, ama $A$'daki elemanların hepsi $B$'de olmalıdır.

### 10.5 Kuvvet kümesi

Kuvvet kümesi, bir kümenin bütün alt kümelerinin kümesidir: boş küme, bir elemanlılar, iki elemanlılar, ..., $n$ elemanlıya kadar. $n$ elemanlı bir kümenin $2^n$ alt kümesi vardır. Bu, $n$ bitlik doğruluk tablosunda $2^n$ durum olmasıyla aynı mantıktır; örneğin 3 bitin $2^3$ durumu. İki elemanlı bir kümenin alt kümeleri boş küme, iki tek elemanlı küme ve kümenin kendisidir; 4 alt küme. Hoca dörtlü bir sistemde çalışılsaydı $4^n$ deneceğini ekledi.

### 10.6 Venn diyagramı ve küme işlemleri

Venn diyagramı küme işlemlerinin görsel gösterimidir. Mantıkta görülen bağlaçların hepsi kümelerde de vardır:

- **Birleşim** ($A \cup B$): OR bağlacına, Türkçede "veya"ya karşılık gelir.
- **Kesişim** ($A \cap B$): AND bağlacına ("ve") karşılık gelir; iki kümede ortak olanları verir.
- **"Ya da":** Hoca bunun hangi bağlaca karşılık geldiğini sordu. Cevap XOR'dur: $X \oplus Y$ yalnız girişler farklıyken 1'dir ($00 \to 0$, $01 \to 1$, $10 \to 1$, $11 \to 0$). Kümelerde buna simetrik fark denir: birinde olup diğerinde olmayanlar. $X \oplus Y = \overline{X}Y + X\overline{Y}$.
- **Ayrık kümeler:** Kesişimi boş olan kümelerdir. Örnek: "X rektördür" ve "Y bu sınıfta oturuyor" kümeleri ayrıktır, çünkü rektörün sınıfta öğrenci olarak oturma olasılığı yoktur.
- **Tümleyen:** Mantıktaki NOT'tur; evrensel kümeden kümenin elemanları çıkarılır. Boş kümenin tümleyeni evrensel küme, evrensel kümenin tümleyeni boş kümedir.
- **Fark:** $X - Y$, $X$'te olup $Y$'de olmayan elemanlardır; kesişim ve dışarıdaki kısım boyanmaz.

Ayrık kümeler permütasyon ve kombinasyonda toplama ve çarpma kurallarına götürür. Hoca lokanta örneğini verdi: menüde çorba, yemek ve tatlı var. "Çorba veya yemek veya tatlı" seçilecekse sayılar toplanır, çünkü bunlar ayrık kümeler gibidir. "Çorba ve yemek ve tatlı" seçilecekse sayılar çarpılır.

### 10.7 Küme işlemlerinin özellikleri

Özellikler mantıktaki kavramların aynısıdır; birleşim OR, kesişim AND, evrensel küme 1, boş küme 0 gibi düşünülür (ekrandan, 01:25:00):

- **Birleşme:** Sıra fark etmez; önce hangisinin yapıldığı önemli değildir.
- **Değişme:** Operandlar yer değiştirebilir.
- **Dağılma:** İfadeler açılabilir ya da ortak paranteze alınabilir.
- **Özdeşlik:** $A \cap U = A$ (AND 1), $A \cup \emptyset = A$ (OR 0).
- **Tümleyen:** $A \cup \overline{A} = U$, $A \cap \overline{A} = \emptyset$.
- **Sabit kuvvetlilik (idempotent):** $A \cup A = A$, $A \cap A = A$.
- **Sınır (bound):** $A \cup U = U$, $A \cap \emptyset = \emptyset$ (OR 1 = 1, AND 0 = 0).
- **Yutma (absorption):** $A \cup (A \cap B) = A$, $A \cap (A \cup B) = A$; ortak parantez alınınca doğrudan $A$ bulunur.
- **Çift tümleyen:** Tümleyenin tümleyeni kümenin kendisidir.
- **0-1 kuralı:** $\overline{\emptyset} = U$, $\overline{U} = \emptyset$.
- **De Morgan kuralları.**

### 10.8 Kartezyen çarpım

Kartezyen çarpım yeni bir işlem tanımıdır ve hoca bunun veritabanları ve nesneye yönelik programlama gibi alanların karşılığını oluşturduğunu, çok önemli olduğunu söyledi. $A \times B$, ilk elemanı $A$'dan, ikinci elemanı $B$'den gelen sıralı ikililerden oluşur:

$$A \times B = \{(a, b) \mid a \in A,\ b \in B\}, \qquad |A \times B| = |A| \cdot |B|$$

Slayttaki örnekte $A$ bir kişi kümesi, $B$ başka bir kişi kümesidir ve $A \times B$ kişi çiftlerini sıralı ikililer olarak verir.

Veritabanında eleman yerine bir yapı (structure) ya da vektör düşünülür: her kişinin adı, soyadı, doğum tarihi gibi alanları vardır. İlişkisel veritabanları Kartezyen çarpım üzerine kuruludur. Kişiler kümesi ile dersler kümesi (her dersin bir kimliği vardır) Kartezyen çarpılır; "bu kişi hangi dersleri almış?" sorusu Kartezyen çarpımdan çıkan bir ilişkilendirmedir.

Birden çok kümenin birleşimi ve kesişimi, toplam ve çarpım sembollerine benzer genelleştirilmiş sembollerle yazılabilir.

### 10.9 İçerme-dışlama

İki dersin alınma durumuyla ilgili bir problemde Venn diyagramı çizilir ya da formül kullanılır. İki ders kümesi düşünülür: yalnız birinci dersi alanlar $x$, ikisini birden alanlar $y$, yalnız ikinci dersi alanlar $z$ olsun. Birinci dersin mevcudu $x + y$, ikinci dersin mevcudu $y + z$'dir. İkisini birden alanların sayısı verilince $x$ ve $z$ bulunur; sınıf mevcudundan bu derslerden en az birini alanlar çıkarılarak hiçbirini almayanlar bulunur.

$$|A \cup B| = |A| + |B| - |A \cap B|$$

<!-- BELİRSİZ: Örnekteki sayılar altyazıda karışık geçiyor (157, 145, 98, 210 ve sonuç olarak "13" duyuluyor); slayt karesi yok. Sayılar 157, 145, 98 ve 210 ise en az bir dersi alan 204, hiçbirini almayan 6 kişi olur. -->

Üç küme için $A$, $B$ ve $C$ toplanır, ikili kesişimler çıkarılır; üçlü kesişim fazla çıkarıldığı için geri eklenir:

$$|A \cup B \cup C| = |A| + |B| + |C| - |A \cap B| - |A \cap C| - |B \cap C| + |A \cap B \cap C|$$

Dört ya da beş küme olunca işler karışır.

### 10.10 Bit dizileriyle küme işlemleri

Katarlar üzerinde de küme işlemleri yapılabilir. Altı kelimelik bir sözlük olsun; $A$ cümlesi 1., 3., 5. ve 6. kelimeleri, $B$ cümlesi başka kelimeleri içersin. Her cümle, sözlükteki her kelime için 1 ya da 0 içeren bir bit vektörüyle gösterilir. $A \cup B$ bit düzeyinde OR (bitwise OR), $A \cap B$ bit düzeyinde AND ile bulunur. Böylece cümlelerin benzerlikleri ve farklılıkları hesaplanabilir.

## 11. Diziler, Toplam ve Çarpım Sembolleri

### 11.1 Diziler

Kartezyen çarpımdan türeyen kavramlardan biri de dizilerdir. Fonksiyonlar sürekli uzaydaki kavramlarken dizi ayrık bir kavramdır; C'deki dizilerden farkı yoktur. Slayttaki tanım (ekrandan, 01:30:00): düzenli dizi (sequence), sıralı bir listeyi göstermek için kullanılan ayrık yapıdır; $s_n$, $n$'nin bir fonksiyonudur, $n = 1, 2, 3, \dots$. $s_1$ birinci elemanı, $s_2$ ikinci elemanı, $s_n$ $n$. elemanı gösterir. $\{n\}$ indekstir; doğal sayılardan ya da onların sonlu bir alt kümesinden oluşur.

Örnekler:

- $s_n = \frac{1}{n}$: $1, \frac12, \frac13, \dots$
- $s_n = n^2 + 1$: $2, 5, 10, \dots$

Her $n$ için $s_n \ge s_{n-1}$ ise dizi artan, $s_n \le s_{n-1}$ ise azalandır. Koşul bütün elemanlar için sağlanmalıdır; bunu bozan tek bir aksine örnek (counter example) bulunursa dizi artan ya da azalan değildir.

Bir dizinin alt dizisi, elemanlarından bir kısmının sıra korunarak alınmasıyla oluşur. Örneğin sayma sayıları dizisinden çift sayılar dizisi böyle bir düzenli alt dizidir.

### 11.2 Toplam sembolü

Toplam sembolü uzun yazılacak toplamları kısa yazmak için bir gösterimdir. Toplamın içindeki ifade indeksle ilgili değilse dışarı çıkarılabilir. Sabit bir $c$ için:

$$\sum_{k=1}^{n} c = c \sum_{k=1}^{n} 1 = c \cdot n$$

İçerideki ifade $k$'ya bağlıysa (örneğin bir dizi), $k$ ile değiştiği unutulmamalıdır.

### 11.3 Çarpım sembolü

Toplamın bir de çarpım sembolü ($\prod$) karşılığı vardır. Hoca bu sembolün eskiden lisede görüldüğünü, şimdi müfredatta olup olmadığını sordu; öğrencilerden tepki gelmediği için etkileşimli dersin karşılıklı olduğunu hatırlattı.

### 11.4 Örnekler

Bu tür ifadelerde terimler açılıp yazılır, bir süre sonra örüntü görülür (ekrandan, 01:35:00).

**Örnek 1:**

$$\sum_{k=4}^{8} (-1)^k = 1 - 1 + 1 - 1 + 1 = 1$$

Ardışık terimler birbirini götürür, dışarıda $+1$ kalır.

**Örnek 2:** Önce içteki toplam açılır, $j$ yerine $1, 2, 3$ konur:

$$\sum_{i=1}^{4}\sum_{j=1}^{3} ij = \sum_{i=1}^{4} (i + 2i + 3i) = \sum_{i=1}^{4} 6i = 6\sum_{i=1}^{4} i = 6 \cdot \frac{4 \cdot 5}{2} = 60$$

Slaytta da $6 + 12 + 18 + 24 = 60$ olarak gösterildi.

**Örnek 3:** Aynı ifade çarpımla yazılırsa:

$$\prod_{i=1}^{4}\prod_{j=1}^{3} ij = \prod_{i=1}^{4} (i \cdot 2i \cdot 3i) = \prod_{i=1}^{4} 6i^3$$

Hoca önce $i^2$ dedi, bir öğrencinin uyarısıyla $i^3$ (küp) olarak düzeltti.

> **Ders sonrası not:** Hoca 6'yı çarpımın dışına tek bir 6 olarak çıkardı. Çarpımda sabit her terimde çarpan olduğu için dışarıya $6^4$ çıkar: $\prod_{i=1}^{4} 6i^3 = 6^4 \cdot (4!)^3 = 1296 \cdot 13824 = 17\,915\,904$ (python ile doğrulandı).

## 12. Karakter Katarları

Dizinin elemanları karakterlerse bu diziye karakter katarı (string, dizgi) denir.

- **Run-length gösterimi:** Ardışık tekrarlar sayıyla yazılır; örneğin $bb$ yerine $b^2$, tek $a$ yerine $a$. Bu, run-length encoding algoritmasının temelidir.
- **Uzunluk:** Katarın uzunluğu eleman sayısıdır.
- **Boş katar:** $\lambda$ ile gösterilir (null string). Boşluk (space) karakteri değildir; hiçbir şey yok demektir ve kendi anlamı vardır.
- **Kleene yıldızı ($X^*$):** $X$ alfabesinden üretilebilecek, boş katar dahil bütün katarların kümesidir. Alfabe $\{A, B, C\}$ ise: $\lambda$; tek harfliler $A, B, C$; iki harfliler $AB, AC, BC, BA, CA, CB, \dots$; sonra üç harfliler, dört harfliler, ... sonsuza kadar.
- **$X^+$:** Boş katar hariç aynı küme.
- **Birleştirme (concatenation):** Bir katarın sonuna diğeri eklenir; uzunluk iki uzunluğun toplamıdır.

> **Ders sonrası not:** Hoca iki harfli katarları sayarken "başka oluyor mu? herhalde olmuyordur" dedi. $X^*$ tekrarlı katarları da içerdiği için $AA$, $BB$, $CC$ de iki harfli katarlardır; toplam $3^2 = 9$ iki harfli katar vardır.

Alfabedeki sembollerden kelimeler, kelimeler arasındaki ilişkilerden gramer, gramerlerden cümleler üretilir. Bu yapı programlama dillerinin temelini, yani biçimsel dilleri oluşturur; doğal dillerle de ilgisi vardır.

## 13. Sayı Sistemleri

Hoca ikilik, sekizlik ve onaltılık sistemlerin önceki derslerde görüldüğünü, aralarındaki dönüşümlerin bilinmesi gerektiğini ve bunların sorulabileceğini söyledi.

### 13.1 İkili toplama

İkili toplama tablosu (ekrandan, 01:40:00):

| $\oplus$ | 0 | 1 |
|---|---|---|
| 0 | 0 | 1 |
| 1 | 1 | 10 |

$01 + 01$: sağda $1 + 1 = 2$, yani 0 yazılır, elde 1; solda $0 + 0 + 1 = 1$. Sonuç $10$'dur; 2 bitlik saklamada $10$ görülür.

2 bit en çok 3'ü gösterebilir. $11 + 11$: sağda $1 + 1 = 2$, 0 yazılır, elde 1; solda $1 + 1 + 1 = 3$, 1 yazılır, elde 1. Sonuç $110$'dur; 2 bitlik saklamada en soldaki 1 sığmaz. Buna taşma (overflow) denir; işlemcilerde bunun için ayrı bayraklar (flag) vardır.

### 13.2 İkiliden onaltılığa ve onaltılıktan onluğa

Uzun bir 0-1 dizisini anlamlandırmak zordur; onaltılık sistem daha kısa gösterim sağlar. İkiliden onluğa doğrudan geçmek de zor olduğu için önce onaltılığa, oradan onluğa geçilebilir. Onaltılık sistem $2^4$ ile kodlandığı için bitler sağdan dörder dörder gruplanır; en soldaki eksik bitler 0 ile tamamlanır. Her dörtlü grup $1, 2, 4, 8$ basamak değerleriyle okunur: örneğin $1001 = 9$, $1011 = 11 = B$. Hocanın örneğinde sonuç $1B99_{16}$ çıktı.

<!-- BELİRSİZ: 1B99 örneğindeki ikili sayı karelerde görünmüyor; yalnız sonuç altyazıdan alındı. -->

Onaltılıktan onluğa geçerken basamaklar sağdan $16^0 = 1$, $16^1 = 16$, $16^2 = 256$, $16^3$ değerleriyle çarpılıp toplanır. Slayttaki örnek $3A0B_{16}$:

$$3 \cdot 4096 + 10 \cdot 256 + 0 \cdot 16 + 11 \cdot 1 = 14859$$

(ara adım eklendi; hoca yöntemi anlattı, sonucu hesaplamadı.)

Onluktan onaltılığa geçerken basamak değerlerine bölünür. $2345$ için $256$'ya bölünür: $2345 = 9 \cdot 256 + 41$; $41 = 2 \cdot 16 + 9$. Sonuç $929_{16}$'dır.

<!-- BELİRSİZ: Hocanın 2345 örneğindeki ara sonuçları altyazıda net değil ("9 tane varmış, 9 mu kalıyormuş"); yukarıdaki adımlar python ile doğrulandı. -->

İkilik sistemde de aynı yol izlenir: $123$ için basamak değerleri $1, 2, 4, 8, 16, 32, 64$'tür. $128$, $123$'ten büyük olduğu için en yüksek basamak $64$'tür ve oraya 1 konur; işlem kalanla sürer. Sonuç $123 = 1111011_2$'dir.

### 13.3 Onaltılık toplama ve çıkarma

Önce harflerin karşılıkları bilinmelidir: $A = 10$, $B = 11$, $C = 12$, $D = 13$, $E = 14$, $F = 15$.

**Toplama** (ekrandan, 01:45:00): $23A_{16} + 8F_{16}$.

- En sağ basamak: $A + F = 10 + 15 = 25$. Onluk sistemde $17 + 28$ toplanırken $7 + 8 = 15$ için 5 yazılıp 1 elde tutulur; burada da 25, 16'ya bölünür: $25 = 1 \cdot 16 + 9$. 9 yazılır, elde 1.
- Orta basamak: $3 + 8 + 1 = 12 = C$.
- Sol basamak: elde yok, $2$ aynen iner.
- Sonuç: $2C9_{16}$.

**Çıkarma:** $23A_{16} - 8F_{16}$.

- En sağ basamak: $A$'dan $F$ çıkmaz ($10 < 15$). Onluk sistemde komşudan 10'luk alınır; burada 16'lık alınır: $10 + 16 = 26$, $26 - 15 = 11 = B$.
- Orta basamak: ödünç verdiği için $3$ yerine $2$ kaldı; $2$'den $8$ çıkmaz. Yine 16'lık alınır: $2 + 16 = 18$, $18 - 8 = 10 = A$.
- Sol basamak: ödünç verdiği için $2$ yerine $1$ kalır.
- Sonuç: $1AB_{16}$.

Kontrol: $23A_{16} = 570$, $8F_{16} = 143$; $570 + 143 = 713 = 2C9_{16}$, $570 - 143 = 427 = 1AB_{16}$ (python ile doğrulandı).

## 14. Bağıntılar

### 14.1 Tanım

Kartezyen çarpımın bir alt kümesine bağıntı denir. $X$ ve $Y$ kümeleri düşünülürse $X \times Y$'nin $|X| \cdot |Y|$ elemanı olur. Bu kümenin belli bir alt kümesi bağıntıdır; alt küme kümenin tamamı da olabilir.

Örnek: $\{1,2,3\} \times \{a,b\} = \{(1,a),(1,b),(2,a),(2,b),(3,a),(3,b)\}$. Bu çarpımdan bağıntı olarak yalnız $(1,a)$ ve $(3,a)$ alınabilir; hepsini almadan bir bağıntı oluşturulur.

Bağıntı aslında bir eşleştirmedir. Günlük hayatta öğrenciler ve dersler düşünülsün: öğrencilerin kimlik numaraları, dersin kimliği vardır. Bir üniversitede 3000 öğrenci ve 100 ders olsun. Her öğrenci bütün dersleri almadığı için $3000 \times 100$'lük Kartezyen çarpımın tamamı ilgi alanımıza girmez; bağıntı bu çarpımın "şu öğrenci şu dersi almış" diyen alt kümesiyle ilgilenir. Bu, ileride çizge teorisiyle ilişkilendirilecek. Her öğrenci en çok bir ders alabilseydi bu bir fonksiyon olurdu; fonksiyon, bağıntının kısıtlanmış halidir.

### 14.2 Tanım kümesi ve değer kümesi

$X$ ile $Y$ arasındaki bir bağıntı $xRy$ diye de yazılır. Tanım kümesi (domain), bağıntıdaki ikililerin birinci elemanlarından; değer kümesi (range), ikinci elemanlarından oluşur.

Örnek: $R = \{(1,a),(1,b),(2,b)\}$ olsun. Tanım kümesi $\{1, 2\}$, değer kümesi $\{a, b\}$'dir. Burada kümelerin kendisine değil, bağıntıdaki elemanlara bakılır. Bağıntı, $x$ ekseninde tanım kümesi, $y$ ekseninde değer kümesi olan iki boyutlu bir grafikle ya da bir çizge üzerinde gösterilebilir.

### 14.3 Bir kümenin kendisiyle Kartezyen çarpımı

$A \times A$ üzerinde tanımlı bir işlem düşünülsün, örneğin tam sayılar üzerinde toplama. **Soru:** $(a, b) \mapsto a + b$ bir fonksiyon olur mu? Hoca bunun kesinlikle bir bağıntı olduğunu, fonksiyon olması için $a + b$ sonucunun yine aynı kümede olması gerektiğini söyledi; bu tür özelliklere dikkat edilecek.

## 15. Bağıntı Özellikleri

Bağıntıların bazı özellikleri sınıflandırmada kullanılır ve genelden özele gitmeyi kolaylaştırır. Hoca bunu sinyaller ve sistemler dersindeki doğrusal ve zamanla değişmeyen sistem sınıflandırmasına benzetti.

### 15.1 Yansıma

$A$ üzerinde tanımlı bir bağıntıda (yani $A \times A$'nın alt kümesi) her $x \in A$ için $(x,x) \in R$ ise bağıntı **yansımalıdır (refleksif)**. Bazı $(x,x)$ ikilileri yoksa **non-refleksif**, hiçbir $(x,x)$ yoksa **irrefleksiftir**. Örneğin $A = \{1,2,3\}$ için $(1,1), (2,2), (3,3)$'ün hepsi varsa refleksiftir; biri yoksa non-refleksiftir. Non-refleksif olduğunu kanıtlamak için tek bir aksine örnek yeter.

**Soru:** Non-refleksif bir bağıntı refleksif olabilir mi? **Cevap:** Olamaz. Refleksiflik bütün elemanlar için sağlanmalıdır; bu şartı bozan tek bir eleman olursa bağıntı non-refleksiftir. İrrefleksiflik, hiçbir elemanın kendisiyle eşleşmediği özel bir haldir.

### 15.2 Simetri ve antisimetri

$x \ne y$ olan her $(x,y) \in R$ için $(y,x) \in R$ ise bağıntı **simetriktir**. $x = y$ durumları dışarıda tutulur; böylece tanım yansıma özelliğiyle karışmaz. Slayttaki tanım (ekrandan, 02:05:00): $(x,y) \in R$ iken $(y,x) \in R$, ya da $(x,y) \notin R$ iken $(y,x) \notin R$, ya da $x = y$.

Örnek: $A = \{1,2\}$ üzerinde $(1,1), (1,2), (2,2)$ varsa simetri için $(2,1)$'in de olması aranır; $(2,1)$ de varsa bağıntı simetriktir.

$(x,y)$ ve $(y,x)$ birlikte ancak $x = y$ iken bağıntıdaysa bağıntı **antisimetriktir**.

### 15.3 Geçişkenlik

$(x,y) \in R$ ve $(y,z) \in R$ iken $(x,z) \in R$ ise bağıntı **geçişkendir (transitif)** (ekrandan, 02:10:00). Refleksiflik, simetri ve geçişkenlik temel üç özelliktir.

### 15.4 Örnek: $a = b^2$ bağıntısı

$A = \{1,2,3,4\}$ üzerinde $R = \{(a,b) \mid a = b^2\}$ olsun. Bağıntı $A \times A$ üzerinde aranır: $1 = 1^2$ olduğu için $(1,1)$; $4 = 2^2$ olduğu için $(4,2)$. Başka ikili yoktur: $R = \{(1,1), (4,2)\}$. $A \times A$'nın 16 elemanı vardır; bağıntı bunun özelleştirilmiş bir halidir.

- **Refleksif mi?** $(1,1)$ var ama $(2,2), (3,3), (4,4)$ yok; refleksif değildir. Hoca bu soruda sınıfın çok sessiz kaldığını belirtti.
- **Non-refleksif mi, irrefleksif mi?** Eksik $(x,x)$ olduğu için non-refleksiftir; $(1,1)$ olduğu için irrefleksif değildir.
- **Simetrik mi?** $(4,2)$ varken $(2,4)$ yok; simetrik değildir.
- **Antisimetrik mi?** Evet.
- **Transitif mi?** $(1,1)$'den sonra 1 ile başlayan tek ikili $(1,1)$'dir. $(4,2)$'den sonra 2 ile başlayan ikili yoktur. Koşulu bozan durum olmadığı için transitiftir. Bağıntıda $(2,3)$ de olsaydı, $(4,2)$ ve $(2,3)$ varken $(4,3)$ aranırdı.

> **Hocanın vurgusu:** Transitiflikte sık yapılan hata "$(4,2)$ var ama 2 ile başlayan bir şey yok" diyerek bağıntıyı transitif saymamaktır. 2 ile başlayan ikili olmak zorunda değildir. Koşul yalnız $(x,y)$ ve $(y,z)$ birlikte varken $(x,z)$'nin varlığını ister.

Boş bağıntı da transitiftir: boş küme üzerinde kurulan bağıntı yine boştur ve koşulu bozan ikili yoktur.

### 15.5 Ters bağıntı ve bağıntının kuvvetleri

Bağıntının tersi $R^{-1}$, ikililerin yer değiştirmesiyle bulunur; matris transpozuna benzer. Sıralı ikililerde eşitlik ancak elemanlar sırasıyla eşitse olduğu için bağıntının tersi genelde kendisine eşit değildir.

Bağıntının kuvvetleri $R$'nin kendisiyle birleşkesidir: $R^2 = R \circ R$, $R^3 = R^2 \circ R$, ...

Örnek: $R = \{(1,1), (2,1), (3,2), (4,3)\}$.

$R^2$ için her ikilide ikinci elemanın $R$'deki karşılığına bakılır:

- $1 \to 1 \to 1$: $(1,1)$
- $2 \to 1 \to 1$: $(2,1)$
- $3 \to 2 \to 1$: $(3,1)$
- $4 \to 3 \to 2$: $(4,2)$

$$R^2 = \{(1,1), (2,1), (3,1), (4,2)\}$$

Hoca bunun bir geçişkenliğe benzediğine dikkat çekti. $R^3$ için $R^2$'nin her ikilisinde ikinci elemanın $R$'deki karşılığına bakılır: $1 \to 1$, $2 \to 1 \to 1$, $3 \to 1 \to 1$, $4 \to 2 \to 1$:

$$R^3 = \{(1,1), (2,1), (3,1), (4,1)\}$$

$R^4$'ü bulmak için $R^3$, $R^5$'i bulmak için $R^4$ kullanılır; bunlar öğrencilere alıştırma olarak bırakıldı.

### 15.6 Slayttaki bağıntıların incelenmesi

$A = \{1,2,3,4\}$ üzerinde tanımlı bağıntılar incelendi (ekrandan, 02:15:00).

**$R_1 = \{(2,2),(2,3),(2,4),(3,2),(3,3),(3,4)\}$:**

- $(1,1)$ olmadığı için refleksif değildir; $(2,2)$ olduğu için irrefleksif değil, non-refleksiftir.
- $(2,3)$ varken $(3,2)$ var, ama $(3,4)$ varken $(4,3)$ yok: simetrik değildir (non-simetrik).
- $(2,3)$ ve $(3,2)$ birlikte var ve $2 \ne 3$: antisimetrik değildir (non-antisimetrik).
- Transitiflik tek tek kontrol edilir: $(2,2),(2,3) \Rightarrow (2,3)$ var; $(2,3),(3,2) \Rightarrow (2,2)$ var; $(2,3),(3,4) \Rightarrow (2,4)$ var; $(2,4)$'ten sonra 4 ile başlayan yok; $(3,2),(2,3) \Rightarrow (3,3)$ var; $(3,2),(2,4) \Rightarrow (3,4)$ var; $(3,3),(3,4) \Rightarrow (3,4)$ var. Bağıntı transitiftir.
- Sonuç (slaytta "NR, NS, NAS, T"): non-refleksif, non-simetrik, non-antisimetrik, transitif.

**$R_2 = \{(1,1),(1,2),(2,1),(2,2),(3,3),(4,4)\}$:**

- $(1,1),(2,2),(3,3),(4,4)$ var: refleksiftir.
- $(1,2)$ varken $(2,1)$ var: simetriktir. Simetrik olduğu için antisimetrik değildir.
- $(1,1),(1,2) \Rightarrow (1,2)$; $(1,2),(2,1) \Rightarrow (1,1)$; $(2,1),(1,1) \Rightarrow (2,1)$; $(2,1),(1,2) \Rightarrow (2,2)$; 3 ve 4 yalnız kendileriyle eşleşir. Transitiftir.

Diğer bağıntılar öğrencilere bırakıldı (çözümleri Örnek Sorular bölümünde).

## 16. Denklik ve Sıralama Bağıntıları, Hasse Diyagramı

### 16.1 Denklik bağıntısı

Bir $R$ bağıntısı refleksif, simetrik **ve** transitif ise (üç özellik AND ile bağlı) **denklik bağıntısıdır** (equivalence relation).

Örnek: $\{1,2,3\}$ üzerinde $(1,1),(2,2),(3,3)$ ile $(1,2),(2,1),(1,3),(3,1),(2,3),(3,2)$ ikililerinden oluşan bağıntı.

- Refleksif: $(1,1),(2,2),(3,3)$ var.
- Simetrik: $(1,2)$–$(2,1)$, $(1,3)$–$(3,1)$, $(2,3)$–$(3,2)$ çiftleri var.
- Transitif: $(x,x)$ ikililerine bakmaya gerek yoktur. $(1,2),(2,1) \Rightarrow (1,1)$ var; $(2,1),(1,3) \Rightarrow (2,3)$ var; $(1,3),(3,1) \Rightarrow (1,1)$ var; $(2,3)$'ten sonra $(3,2)$ ve $(3,1)$ gelir, $(2,2)$ ve $(2,1)$ var. Bütün durumlar sağlanır.
- Simetri sağlandığı için antisimetri yoktur. Bağıntı bir denklik bağıntısıdır.

**Sınav sorusu örneği:** Tam sayılar üzerinde $x - y = 5$ bağıntısı. Hocanın örneğinde $X = \{1, 6\}$ alındı: $R = \{(6,1)\}$.

- $(1,1)$ ve $(6,6)$ yok: refleksif değildir; hiç $(x,x)$ olmadığı için doğrudan irrefleksiftir.
- $(1,6)$ yok: simetrik değildir; antisimetriktir.
- Transitiftir (koşulu bozan ikili çifti yoktur).
- Refleksif olmadığı için denklik bağıntısı değildir.

**Slayttaki örnek** (ekrandan, 02:20:00): $X = \{1,2,3,4,5,6\}$,

$$R = \{(1,1),(1,3),(1,5),(3,1),(3,3),(3,5),(5,1),(5,3),(5,5),(2,2),(2,6),(6,2),(6,6),(4,4)\}$$

- Refleksif: $(1,1)$'den $(6,6)$'ya kadar hepsi var.
- Simetrik: $(1,3)$–$(3,1)$, $(1,5)$–$(5,1)$, $(3,5)$–$(5,3)$, $(2,6)$–$(6,2)$.
- Transitif: $(1,3)$ varken 3 ile başlayanlar $(3,1),(3,3),(3,5)$; sırasıyla $(1,1),(1,3),(1,5)$ var. $(1,5)$ varken 5 ile başlayanlar $(5,1),(5,3),(5,5)$; $(1,1),(1,3),(1,5)$ var. Diğerleri de aynı şekilde tek tek kontrol edilince hepsinin sağlandığı görülür.
- Bağıntı bir denklik bağıntısıdır.

> **Ek bilgi (derste anlatılmadı):** Bir denklik bağıntısı kümeyi denklik sınıflarına ayırır. Bu örnekte sınıflar $\{1,3,5\}$, $\{2,6\}$ ve $\{4\}$'tür; her sınıfın içindeki bütün elemanlar birbiriyle ilişkilidir.

### 16.2 Kısmi sıralama bağıntısı

Bağıntı refleksif, **antisimetrik** ve transitif ise **kısmi sıralama bağıntısıdır** (partial order). Bu bağıntılar Hasse diyagramlarıyla görsel olarak gösterilir.

Örnek: $A = \{1,2,3,4\}$ üzerinde "$x$, $y$'yi böler" bağıntısı, yani $y \bmod x = 0$ olan ikililer:

$$R = \{(1,1),(1,2),(1,3),(1,4),(2,2),(2,4),(3,3),(4,4)\}$$

1 hepsini böler; 2, 2'yi ve 4'ü; 3 yalnız 3'ü; 4 yalnız 4'ü böler.

- Refleksif: $(1,1),(2,2),(3,3),(4,4)$ var.
- Antisimetrik: $(1,2)$ varken $(2,1)$ yok, $(1,3)$ varken $(3,1)$ yok; $(x,x)$ ikilileri antisimetriyi bozmaz.
- Transitif: $(1,1)$ ile 1 ile başlayanlar kendilerine gider; $(1,2),(2,4) \Rightarrow (1,4)$ var; $(2,2),(2,4) \Rightarrow (2,4)$; $(2,4),(4,4) \Rightarrow (2,4)$. Sağlanır.
- Simetri yoktur, denklik bağıntısı değildir; kısmi sıralama bağıntısıdır.

### 16.3 Hasse diyagramı

Slayttaki örnekte (ekrandan, 02:25:00) $X = \{1,2,3,4\}$ üzerinde $a \le b$ bağıntısı ele alındı:

$$R = \{(1,1),(2,2),(3,3),(4,4),(1,2),(1,3),(1,4),(2,3),(2,4),(3,4)\}$$

Elemanlar alt alta dizilir. Önce her elemana kendine dönen bir döngü (refleksif ikililer) çizilir, sonra $1 \to 2$, $1 \to 3$, $1 \to 4$, $2 \to 3$, $2 \to 4$, $3 \to 4$ okları çizilir. Diyagramda gidişler tek yönlüdür: 1'den 2'ye gidildikten sonra geri dönüş yoktur. Bu antisimetriyi gösterir; simetrik olsaydı gidilen yerden geri gelinebilirdi.

Bağıntı verilmeyip yalnız diyagram verilseydi özellikler diyagramdan okunurdu: her elemanda döngü varsa refleksif; hiçbir oktan geri dönüş yoksa antisimetrik; $1 \to 2$ ve $2 \to 3$ varken $1 \to 3$ da varsa (birer atlamalı, sonra ikişer atlamalı kontrol) transitif. Slaytta bu üç özellik "Reflexive, Antisymmetric, Transitive" olarak işaretlendi.

Soru iki şekilde gelebilir: ya kural verilir ve diyagramın çizilmesi istenir (önce ikililer bulunur, sonra şartlar kontrol edilir), ya da diyagram verilir ve bunun bir kısmi sıralama bağıntısı olup olmadığı sorulur. İkinci durumda tersten gidilir:

- Önce yansıma döngüleri koparılır.
- Sonra geçişkenlikten gelen atlamalı oklar (örneğin $1 \to 3$) çıkarılır.
- Kalan diyagramda ilk noktadan son noktaya kopmadan gidilebiliyorsa sıralama bağıntısı vardır.

### 16.4 Bağıntının matriste saklanması

Bu yapıyı kodla işlemek için bir veri yapısında saklamak gerekir. Dört elemanlı bir küme için $4 \times 4$'lük bir matris kullanılır: $i$'den $j$'ye ilişki varsa 1, yoksa 0. Sıralama bağıntısında köşegen ve üst üçgen 1, alt üçgen 0 olur ($1 \to 2$ var, $2 \to 1$ yok). Bu matris üzerinde yazılan kodla:

- Refleksiflik için köşegen kontrol edilir.
- Antisimetri için $M[i][j] = 1$ iken $M[j][i] = 0$ olduğu kontrol edilir ($i \ne j$).
- Geçişkenlik için $M[i][j] = 1$ ve $M[j][k] = 1$ iken $M[i][k] = 1$ olup olmadığı iç içe döngülerle bütün durumlar için kontrol edilir.

Üçü de sağlanıyorsa kısmi sıralama vardır.

## 17. Kapanış ve Warshall Algoritması

Bir bağıntıda refleksiflik, simetri ya da geçişkenlik yoksa bu özellikleri sağlatmak için yapılan işleme kapanış (closure) denir.

Örnek (ekrandan, 02:30:00): $\{a, b, c, d\}$ üzerinde

$$R = \{(b,a),(b,c),(c,a),(c,d),(d,c),(a,d)\}$$

bağıntısının geçişken olmadığı görülüyor. Hiçbir $(x,x)$ yoktur. Bağıntı matrisi (satır ve sütunlar $a, b, c, d$):

$$W_0 = \begin{pmatrix} 0 & 0 & 0 & 1 \\ 1 & 0 & 1 & 0 \\ 1 & 0 & 0 & 1 \\ 0 & 0 & 1 & 0 \end{pmatrix}$$

Warshall algoritması $n$ elemanlı küme için $k$, $i$, $j$ üzerinde birden $n$'e kadar üç iç içe döngüyle çalışır:

$$W[i][j] \leftarrow W[i][j] \lor \big(W[i][k] \land W[k][j]\big)$$

Döngü $n^3$ kez döner. Örnekte $n = 4$ olduğu için $4^3$ adım vardır. $k = 1$ için ($a$ üzerinden) her hücre $W[i][a] \land W[a][j]$ ile OR'lanır; $k = 2, 3, 4$ için aynı işlem tekrarlanır. Adım adım sonuçlar (python ile hesaplandı):

- $W_1$ ($a$ üzerinden): $b$ satırına $(b,d)$ eklenir.
- $W_2$ ($b$ üzerinden): değişiklik olmaz (hiçbir eleman $b$'ye gitmez).
- $W_3$ ($c$ üzerinden): $d$ satırına $(d,a)$ ve $(d,d)$ eklenir.
- $W_4$ ($d$ üzerinden): her satır $1\,0\,1\,1$ olur.

$$W_4 = \begin{pmatrix} 1 & 0 & 1 & 1 \\ 1 & 0 & 1 & 1 \\ 1 & 0 & 1 & 1 \\ 1 & 0 & 1 & 1 \end{pmatrix}$$

> **Ders sonrası not:** Hoca, algoritma bittiğinde bağıntının refleksif, simetrik ve transitif hale geldiğini söyledi. Doğrusu Warshall algoritmasının yalnız geçişken (transitif) kapanışı vermesidir. Örnekte $(a,a)$, $(c,c)$, $(d,d)$ kapanışta çıkar, ama $(b,b)$ 0 kalır ve sonuç simetrik değildir.

> **Ders sonrası not:** Karede hocanın elle yazdığı $W_0$ matrisinin $d$ satırı 0'larla görünüyor; $(d,c)$ ikilisi nedeniyle bu satır $0\,0\,1\,0$ olmalıdır.

## 18. Bağıntı Matrisleri

### 18.1 Kişiler ve diller örneği

Yansıma ve simetri özelliklerini taşıyan küme içi bağıntılara bir örnek verildi (ekrandan, 02:35:00). $A = \{a_1, \dots, a_6\}$ farklı ülkelerden kişiler, $B = \{b_1, \dots, b_5\}$ beş ayrı dildir. "Kim hangi dili konuşuyor?" bilgisi 6×5'lik bir matriste saklanır:

| | $b_1$ | $b_2$ | $b_3$ | $b_4$ | $b_5$ |
|---|---|---|---|---|---|
| $a_1$ | 1 | 1 | 0 | 0 | 0 |
| $a_2$ | 1 | 1 | 0 | 0 | 0 |
| $a_3$ | 0 | 0 | 1 | 0 | 1 |
| $a_4$ | 1 | 0 | 1 | 1 | 0 |
| $a_5$ | 0 | 0 | 0 | 1 | 0 |
| $a_6$ | 0 | 1 | 1 | 0 | 0 |

Örneğin $a_1$, $b_1$ ve $b_2$ dillerini konuşur.

**Soru:** "Hangi diller kimler tarafından konuşuluyor?" bilgisi için matris üzerinde hangi işlem yapılmalı? **Cevap:** Bir öğrenci transpoz alınmasını önerdi. $M^T$ alınınca satırlarda diller, sütunlarda kişiler olur. Slayttaki $-1$ üst simgesi matrisin tersi değil, transpoz anlamındadır.

**Soru:** Kim kiminle konuşabilir? İki kişi için cevap doğrudan verilebilir: $a_3$ $b_3$ ve $b_5$'i, $a_5$ yalnız $b_4$'ü konuşur; ortak dil olmadığı için konuşamazlar. Ama bütün çiftleri listelemek için bir matris işlemi gerekir. $M$ (6×5) ile $M^T$ (5×6) çarpılırsa (Boole çarpımı) 6×6'lık, satır ve sütunlarında kişiler olan bir matris elde edilir. $a_1$'in satırına bakılınca $a_1$'in kendisi dışında $a_2$, $a_4$ ve $a_6$ ile konuşabildiği görülür: $a_1$ $b_1$ ve $b_2$'yi konuşur; $b_1$'i $a_2$ ve $a_4$, $b_2$'yi $a_2$ ve $a_6$ konuşur.

$M \cdot M^T$ matrisi (python ile hesaplandı; derste tam matris karede görünmüyor):

| | $a_1$ | $a_2$ | $a_3$ | $a_4$ | $a_5$ | $a_6$ |
|---|---|---|---|---|---|---|
| $a_1$ | 1 | 1 | 0 | 1 | 0 | 1 |
| $a_2$ | 1 | 1 | 0 | 1 | 0 | 1 |
| $a_3$ | 0 | 0 | 1 | 1 | 0 | 1 |
| $a_4$ | 1 | 1 | 1 | 1 | 1 | 1 |
| $a_5$ | 0 | 0 | 0 | 1 | 1 | 0 |
| $a_6$ | 1 | 1 | 1 | 1 | 0 | 1 |

Bu bağıntı refleksif ve simetriktir; başlıktaki "yansıma ve simetri özelliklerini taşıyan" ifadesi buradan gelir.

### 18.2 Genel gösterim

Bağıntı matrisi, bağıntının bilgisayarda saklanmasıdır. Tanım kümesi ($X$) satırlarda, değer kümesi ($Y$) sütunlarda gösterilir. İlişki varsa 1, yoksa 0 yazılır. İlişkinin bir derecesi varsa 0-1 yerine 3, 5, 10 gibi sayılar konur; bu çizge teorisinde konuşulacak.

Örnek: $\{1,2,3\}$ ile $\{a,b,c,d\}$ arasında doğrudan verilmiş bir bağıntıda 1 ile $a$ arasında ilişki varsa o hücreye 1, yoksa 0 yazılır. İki küme aynı olsaydı (yani $X \times X$ üzerinde bir bağıntı), matristen yazılacak bir kodla refleksiflik, simetri ve geçişkenlik kontrol edilebilirdi; örneğin köşegene bakılarak yansıma özelliği görülür.

## 19. Fonksiyonlar

### 19.1 Tanım

Fonksiyon, bağıntının özel bir şeklidir (ekrandan, 02:40:00). Yine eşleşme, sıralı ikililer, tanım kümesi ve değer kümesi vardır, ama eşleşmeye bazı kısıtlar gelir. $f: X \to Y$, $X$'teki her elemanı $Y$'deki tam bir elemana götüren bağıntıdır. $X$ tanım kümesi (domain, $\mathrm{Dom}(f)$), $Y$ değer kümesidir (range, $\mathrm{Rng}(f)$); eşleşen değerler de görüntü kümesini oluşturur.

Slayttaki örnek: $\mathrm{Dom}(f) = \{a, b, c, d\}$, $f(a) = f(b) = 3$, $f(c) = 5$, $f(d) = 1$; görüntüler $\{1, 3, 5\}$'tir.

Fonksiyonlarla matematiksel işlemler yapılırken tanımlara dikkat etmek gerekir. Bir şey söylenmezse fonksiyonlar gerçel sayılar üzerinde tanımlı kabul edilir ve iki fonksiyonun toplamı da gerçel olmalıdır. Hoca örnek olarak $f(x) = x^2$ ve $g(x) = 5$ aldı: $f(x) + g(x) = x^2 + 5$'in gerçel kökü yoktur; bu tür durumlarda işlemin hangi sayı kümesinde (örneğin karmaşık sayılarda) tanımlı olduğu belirtilmelidir. Tam sayılar, doğal sayılar, sayma sayıları ve karmaşık sayılar ayrımına dikkat edilmelidir.

Temel şart: tanım kümesindeki bir eleman en fazla bir elemanla eşleşir, yani bir eleman iki yere gidemez. Ama değer kümesindeki bir elemana birden çok eleman gelebilir; örneğin $x^2$ gibi çift fonksiyonlarda.

Örnekler:

- $1 \to a$, $2 \to b$, $3 \to a$: Her elemanın bir görüntüsü var, hiçbiri birden çok yere gitmiyor; fonksiyondur.
- $1 \to a$ ve $1 \to b$: Bir eleman iki yere gidiyor; fonksiyon değil, bağıntıdır.

Yani Kartezyen çarpımın ya da bağıntının her alt kümesi fonksiyon olamaz.

### 19.2 Birebir, örten, birebir ve örten

**Birebir (one-to-one):** Her $y$ değerine en çok bir $x$ karşılık gelir. Matematiksel olarak $x_1 \ne x_2$ ise $f(x_1) \ne f(x_2)$'dir. Örneğin $2^x$ birebirdir: her $x$ farklı bir değere gider. $x^2$ ise birebir değildir: $4$ de $-4$ de $16$'ya gider. $x^2$ bir fonksiyondur, hatta çift fonksiyondur, ama birebir değildir.

**Örten (onto):** Her $y$ için en az bir $x$ vardır; değer kümesinde boşta eleman kalmaz.

**Soru:** Tanım kümesinde (öbür tarafta) boşta eleman kalırsa ne olur? **Cevap:** O zaman zaten fonksiyon olmaz. Tanım kümesinde boşta eleman kalmaz; örtenlikte değer kümesinde de boşta eleman kalmaması istenir.

**Birebir ve örten (bijection, one-to-one and onto):** Ters fonksiyonun var olma şartıdır.

### 19.3 Örnekler

Slayttaki diyagramlar (ekrandan, 02:45:00):

- **1)** $a \to 3$, $b \to 4$, $c \to 1$; değer kümesi $\{1,2,3,4\}$. Her görüntüye tek eleman gelir: birebirdir. $2$ boşta kaldığı için örten değildir. (Bir öğrenci örten olmadığını söyledi, birebirlikten emin değildi; hoca birebir olduğunu açıkladı.)
- **2)** $a \to 2$, $b \to 1$, $c \to 3$, $d \to 2$. $2$'ye iki eleman geldiği için birebir değildir; değer kümesinde boşta eleman kalmadığı için örtendir.
- **3)** $a \to 4$, $b \to 1$, $c \to 3$, $d \to 2$. Her görüntüye tek eleman gelir ve boşta eleman yoktur: birebir ve örtendir. Bu fonksiyonun tersi alınabilir; örneğin 3'ün tersi $c$'dir.

İkinci örnekte "2'nin tersi nedir?" diye sorulursa $a$ mı $d$ mi olduğu belirsizdir. Hoca bunu karekökle karşılaştırdı: $\sqrt{16}$ alınırken $\pm 4$ yazılır, çünkü $+4$ de $-4$ de karesi 16 olan sayılardır; karede $\sqrt{x^2} = |x|$ yazıldı.

- **4)** Bir görüntüye iki farklı yerden gelinen ve değer kümesinde boşta eleman kalan bir diyagram: birebirliği ve örtenliği bozar, ikisi de değildir.
- **5)** Bir elemandan iki ok çıkan diyagram: fonksiyon değildir, ama bir bağıntıdır.

Kartezyen çarpım, örneğin $\{a,b,c\} \times \{1,2,3,4\}$, olası bütün eşleşmeleri yapan $3 \cdot 4 = 12$ ikililik bir ağdır (mesh). Bağıntı bunun bir alt kümesidir; fonksiyon ise ek şartları sağlayan bağıntıdır.

### 19.4 Ters fonksiyon

Ters fonksiyon için fonksiyonun birebir ve örten olması gerekir. Denklemle verilen bir fonksiyonun tersi şöyle bulunur: $x$ ile $y$ yer değiştirilir, sonra $y$ yalnız bırakılır.

- $y = ax + b$: $x = ay + b$ yazılır, $y = \dfrac{x - b}{a}$ bulunur.
- $y = x + 1$: $x = y + 1$, buradan $y = x - 1$.
- $y = \dfrac{ax + b}{cx + d}$: Yine $x$ ve $y$ yer değiştirilip $y$ yalnız bırakılır. Hoca kısa yolu hatırlattı: $a$ ile $d$ yer ve işaret değiştirir, $b$ ile $c$ aynen kalır: $f^{-1}(x) = \dfrac{-dx + b}{cx - a}$.
- $y = ax^2 + bx + c$ gibi ikinci dereceden bir ifadede $x = ay^2 + by + c$ yazılır ve $y$ yalnız bırakılır; bunun için ifade tam kareye (parabol biçimine) çevrilir.

Üstel bir fonksiyonun tersi için logaritma, kök gibi işlemler gerekir; her durumda birebir ve örtenlik şarttır.

> **Ek bilgi (derste anlatılmadı):** İkinci dereceden bir fonksiyon bütün gerçel sayılarda birebir olmadığı için tersi ancak tanım kümesi tepe noktasının bir yanıyla sınırlandırılınca alınabilir.

### 19.5 Bileşke

Fonksiyonların bileşkesi, bir fonksiyonun içinde başka bir fonksiyonun çağrılmasıdır. Yapısal programlamada da bir $f$ fonksiyonunun içinden $g$ fonksiyonu çağrılabilir. Önce içteki, sonra dıştaki işlem yapılır. Bileşkede değişme özelliği yoktur: $f \circ g$ ile $g \circ f$ genelde aynı değildir. Aynı olması için fonksiyonların birbirini tamamlaması, örneğin birbirinin tersi olması gerekir. $f(x) = 2^x$ ve $g(x) = \log_2 x$ birbirinin tersidir; $f \circ g$ de $g \circ f$ de $x$ verir.

### 19.6 Katarın tersi, taban ve tavan

Katarın tersi, katarı sondan başa yazmaktır: $x_1 x_2 \dots x_n$ katarının tersi $x_n \dots x_2 x_1$'dir.

> **Ders sonrası not:** Hoca bir katarın tersiyle "çarpılınca" boş katar elde edildiğini söyledi. Birleştirme işleminde uzunluklar toplandığı için bir katarın tersiyle birleştirilmesi boş katar vermez; büyük olasılıkla kastedilen başka bir işlemdi. Örneğin $ab$ ile tersi $ba$ birleştirilince $abba$ elde edilir.

Taban (floor, $\lfloor x \rfloor$) aşağı yuvarlar, tavan (ceiling, $\lceil x \rceil$) yukarı yuvarlar. Örneğin $\lfloor 8.3 \rfloor = 8$.

<!-- BELİRSİZ: Hocanın ikinci örneği altyazıda "1.2 sıfıra yuvarlayacak" diye geçiyor; ⌊1.2⌋ = 1 olduğu için örnek büyük olasılıkla 0.2 ya da farklı bir sayıydı. -->

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00; derste sözlü, 00:25:39). Bir sınavda dört jüri üyesi $A$, $B$, $C$, $D$ vardır; ağırlıkları $20$, $25$, $15$, $40$'tır. Her üye ya puanını verir ya vermez. Toplam 65 ve üzeri ise sonuç 1'dir. Doğruluk tablosunu kurun, Karnaugh haritasıyla SOP ve POS biçimlerini bulun, NAND ve NOR biçimlerini yazın.

> **Çözüm:** Toplamı 65 ve üzeri olan satırlar: $0101$ (65), $0111$ (80), $1011$ (75), $1101$ (85), $1111$ (100); yani $f = \Sigma(5,7,11,13,15)$. Haritada $B = 1, D = 1$ dörtlüsü $BD$, $1011$ ile $1111$ ikilisi $ACD$ verir: $f = BD + ACD$. NAND: $f = \overline{\overline{BD}\cdot\overline{ACD}}$. POS: $f = D(A+B)(B+C)$; NOR: $f = \overline{\overline{D} + \overline{A+B} + \overline{B+C}}$. Derste $0111$ satırı 0 alındığı için $f = B\overline{C}D + ACD = D(A+B)(A+\overline{C})(B+C)$ bulundu (bkz. Bölüm 6). Sonuçlar python ile doğrulandı.

**Soru 2** (ekrandan, 00:45:00). Bir lojik devre $\Sigma(1,3,4,6)$ ile veriliyor. Fonksiyonu Boole cebriyle ve Karnaugh haritasıyla sadeleştirin.

> **Çözüm:** 3 değişken yeterlidir. $f = \overline{A}\,\overline{B}C + \overline{A}BC + A\overline{B}\,\overline{C} + AB\overline{C} = \overline{A}C + A\overline{C} = A \oplus C$. POS: $(\overline{A} + \overline{C})(A + C)$; açılınca aynı sonuç çıkar.

**Soru 3** (derste sözlü, 01:15:14). 4 mektup 6 kutuya kaç farklı şekilde atılabilir?

> **Çözüm:** Aynı kutuya birden çok mektup atılabiliyorsa $6^4 = 1296$; her mektup farklı kutuya atılacaksa $6 \cdot 5 \cdot 4 \cdot 3 = 360$.

**Soru 4** (ekrandan, 01:35:00). $\sum_{k=4}^{8} (-1)^k$ ve $\sum_{i=1}^{4}\sum_{j=1}^{3} ij$ değerlerini bulun. Aynı ifadeyi çarpım sembolüyle hesaplayın.

> **Çözüm:** $\sum_{k=4}^{8} (-1)^k = 1$. $\sum_{i=1}^{4}\sum_{j=1}^{3} ij = \sum_{i=1}^{4} 6i = 60$. Çarpım: $\prod_{i=1}^{4}\prod_{j=1}^{3} ij = \prod_{i=1}^{4} 6i^3 = 6^4 (4!)^3 = 17\,915\,904$ (python ile doğrulandı).

**Soru 5** (ekrandan, 01:45:00). $23A_{16} + 8F_{16}$ toplamını ve $23A_{16} - 8F_{16}$ farkını bulun.

> **Çözüm:** $23A_{16} + 8F_{16} = 2C9_{16}$; $23A_{16} - 8F_{16} = 1AB_{16}$ (adımlar Bölüm 13.3'te).

**Soru 6** (derste sözlü, 02:06:38). $A = \{1,2,3,4\}$ üzerinde $R = \{(a,b) \mid a = b^2\}$ bağıntısını yazın ve özelliklerini belirleyin.

> **Çözüm:** $R = \{(1,1), (4,2)\}$. Non-refleksif (irrefleksif değil), simetrik değil, antisimetrik, transitif.

**Soru 7** (derste sözlü, 02:12:01). $R = \{(1,1),(2,1),(3,2),(4,3)\}$ için $R^2$, $R^3$, $R^4$ ve $R^5$'i bulun.

> **Çözüm:** Derste $R^2 = \{(1,1),(2,1),(3,1),(4,2)\}$ ve $R^3 = \{(1,1),(2,1),(3,1),(4,1)\}$ bulundu.

> **Çözüm (derste verilmedi):** $R^4 = R^3 \circ R$: her elemanın görüntüsü 1, 1'in görüntüsü de 1 olduğu için $R^4 = R^5 = \{(1,1),(2,1),(3,1),(4,1)\}$ (python ile doğrulandı).

**Soru 8** (ekrandan, 02:15:00). $A = \{1,2,3,4\}$ üzerinde aşağıdaki bağıntıların refleksif, simetrik, antisimetrik ve transitif olup olmadığını belirleyin: $R_1 = \{(2,2),(2,3),(2,4),(3,2),(3,3),(3,4)\}$, $R_2 = \{(1,1),(1,2),(2,1),(2,2),(3,3),(4,4)\}$, $R_3 = \{(2,4),(4,2)\}$, $R_4 = \{(1,2),(2,3),(3,4)\}$, $R_5 = \{(1,1),(2,2),(3,3),(4,4)\}$, $R_6 = \{(1,3),(1,4),(2,3),(2,4),(3,1),(3,4)\}$.

> **Çözüm:** Derste: $R_1$ non-refleksif, non-simetrik, non-antisimetrik, transitif; $R_2$ refleksif, simetrik, antisimetrik değil, transitif (denklik bağıntısı).

> **Çözüm (derste verilmedi):** $R_3$: irrefleksif, simetrik, antisimetrik değil, transitif değil ($(2,4),(4,2)$ varken $(2,2)$ yok). $R_4$: irrefleksif, simetrik değil, antisimetrik, transitif değil ($(1,2),(2,3)$ varken $(1,3)$ yok). $R_5$: refleksif, simetrik, antisimetrik, transitif (hem denklik hem kısmi sıralama). $R_6$: irrefleksif, simetrik değil, antisimetrik değil ($(1,3)$ ve $(3,1)$), transitif değil ($(1,3),(3,1)$ varken $(1,1)$ yok). Python ile doğrulandı.

**Soru 9** (derste sözlü, 02:17:42; önceki sınavlarda sorulmuş). Tam sayılar üzerinde $x - y = 5$ bağıntısı veriliyor. Hocanın örneğinde $X = \{1,6\}$ alındı. Bağıntıyı yazın; denklik bağıntısı mıdır?

> **Çözüm:** $R = \{(6,1)\}$. İrrefleksif, simetrik değil, antisimetrik, transitif. Refleksif olmadığı için denklik bağıntısı değildir.

**Soru 10** (ekrandan, 02:20:00). $X = \{1,2,3,4,5,6\}$ üzerinde $R = \{(1,1),(1,3),(1,5),(3,1),(3,3),(3,5),(5,1),(5,3),(5,5),(2,2),(2,6),(6,2),(6,6),(4,4)\}$ bir denklik bağıntısı mıdır?

> **Çözüm:** Refleksif, simetrik ve transitiftir (bkz. Bölüm 16.1); denklik bağıntısıdır.

**Soru 11** (derste sözlü, 02:20:47). $A = \{1,2,3,4\}$ üzerinde "$x$, $y$'yi böler" bağıntısı bir kısmi sıralama bağıntısı mıdır?

> **Çözüm:** $R = \{(1,1),(1,2),(1,3),(1,4),(2,2),(2,4),(3,3),(4,4)\}$; refleksif, antisimetrik ve transitif olduğu için kısmi sıralamadır.

**Soru 12** (ekrandan, 02:30:00). $R = \{(b,a),(b,c),(c,a),(c,d),(d,c),(a,d)\}$ bağıntısının geçişken olmadığı görülmektedir. Bu bağıntıya geçişkenlik özelliği eklemek için ne yapılabilir?

> **Çözüm:** Warshall algoritması uygulanır (Bölüm 17). Geçişken kapanış matrisinin her satırı $a, b, c, d$ sırasıyla $1\,0\,1\,1$'dir; yani kapanış $\{a,b,c,d\} \times \{a,c,d\}$'dir (python ile doğrulandı).

**Soru 13** (ekrandan, 02:35:00). Altı kişinin beş dilden hangilerini konuştuğu $M$ matrisiyle veriliyor. Hangi diller kimler tarafından konuşulur? Kim kiminle konuşabilir?

> **Çözüm:** Birinci soru için $M^T$, ikinci soru için Boole çarpımı $M \cdot M^T$ hesaplanır (Bölüm 18.1).

**Soru 14** (ekrandan, 02:45:00). Verilen eşleme diyagramlarının birebir, örten, birebir ve örten olup olmadığını; fonksiyon olup olmadığını belirleyin.

> **Çözüm:** Bölüm 19.3: birinci diyagram birebir ama örten değil; ikinci diyagram örten ama birebir değil; üçüncü diyagram birebir ve örten; dördüncü ikisi de değil; beşinci fonksiyon değil, bağıntı.

**Soru 15** (derste sözlü, 02:47:29). $y = x + 1$ fonksiyonunun tersini bulun.

> **Çözüm:** $x = y + 1 \Rightarrow y = x - 1$.

## Dersin Toparlaması

Dersin ilk bölümünde lojik devre analizi tamamlandı. SOP ve POS gösterimleri, Gray kodun Karnaugh haritasındaki rolü, 1'ler ve 0'lar gruplanarak iki biçimin bulunması ve bu biçimlerden iki kez tümleyen alarak yalnız NAND ya da yalnız NOR kapılı devreye geçiş örneklerle işlendi. Jüri senaryosu, sınavda bir metinden doğruluk tablosu, fonksiyon ve sadeleştirilmiş devreye nasıl gidileceğini gösterdi; iki biçimin cebirle aynı fonksiyona vardığı vurgulandı.

İkinci bölümde matematik ile algoritmalar arasında bağlantı kuran konulara geçildi: kümeler ve işlemleri (mantık bağlaçlarıyla eşleşmesi), Kartezyen çarpım ve veritabanları, diziler, toplam ve çarpım sembolleri, karakter katarları ve onaltılık aritmetik hızlıca tekrar edildi. Ardından bağıntılar, özellikleri (refleksif, simetrik, antisimetrik, transitif), denklik ve kısmi sıralama bağıntıları, Hasse diyagramı, bağıntı matrisleri ve Warshall algoritması anlatıldı. Ders, fonksiyonların türleri (birebir, örten, birebir ve örten), ters fonksiyon, bileşke ile taban ve tavan fonksiyonlarıyla bitti. Hoca bir sonraki derste algoritmik yapılara geçileceğini söyledi ve simetri, antisimetri, sıralama ve geçişkenlik örneklerinin kitaptaki çözümlü örneklerle çalışılmasını önerdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
