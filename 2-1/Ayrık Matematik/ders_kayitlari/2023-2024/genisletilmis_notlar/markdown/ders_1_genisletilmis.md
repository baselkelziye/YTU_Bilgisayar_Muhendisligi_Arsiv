# Ders 1 Genişletilmiş Notu: Önermeler Mantığı: Temel Bağlaçlar, Doğruluk Tablosu ve Bulanık Mantığa Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Mantık Nedir, Neden Gerekli?
- 2. Önerme Kavramı
- 3. Gösterimler ve Bağlaçlar
- 4. Doğruluk Tablosu
- 5. AND (Ve)
- 6. OR (Veya)
- 7. XOR (Ya Da)
- 8. Mantıksal Denklik
- 9. Değil (Negation)
- 10. Birden Fazla Önermenin Birleştirilmesi
- 11. Havuz Örneği: Senaryodan Doğruluk Tablosuna
- 12. Klasik Mantık ve Bulanık Mantık
- 13. Koşullu Bağlaçlara Giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. Mantık Nedir, Neden Gerekli?

Ders uzaktan (Zoom üzerinden) yapıldı. Hoca slaytları gösterdi, işlemli kısımları ise grafik tablet ile PowerPoint'te siyah zeminli boş slaytlara ve slaytların üzerine yazarak anlattı. Konu "mantık ve ispatlar" bölümünün başlangıcıdır.

Slayttaki tanıma göre mantık (logic), doğru çıkarımı (inference) elde etme çalışmasıdır (ekrandan, 00:10:00). Mantığın iki ana kullanım alanı vardır:

- Matematikte: teoremleri ispatlamak.
- Bilgisayar bilimlerinde: programların kendilerinden beklenen sonucu üretip üretmediğini kontrol etmek.

### 1.1 Bir ispat örneği

Hoca $1 + 2 + 3 + \dots + n = \frac{n(n+1)}{2}$ formülünü hatırlattı ve "Bunu nereden biliyoruz, nasıl ispat ederiz?" diye sordu.

**Soru:** Bu formül nasıl ispat edilir? **Cevap (bir öğrenci):** Toplam bir kez baştan, bir kez sondan yazılıp alt alta toplanır ve 2'ye bölünür.

$$
\begin{aligned}
S &= 1 + 2 + \dots + n\\
S &= n + (n-1) + \dots + 1\\
2S &= \underbrace{(n+1) + (n+1) + \dots + (n+1)}_{n \text{ tane}} = n(n+1)\\
S &= \frac{n(n+1)}{2}
\end{aligned}
$$

Hoca bu yöntemin "matematikten ayrılmadan" yapılan bir ispat olduğunu belirtti.

### 1.2 Deneme yanılma: doğruluk ve yanlışlık

Bir öğrenci deneme yanılmayı önerdi. Hoca, deneme yanılmanın özellikle **yanlışlığı** göstermekte çok etkili olduğunu anlattı. Formül yanlışlıkla $\frac{n(n+2)}{2}$ diye verilseydi, $n = 3$ için:

- Sol taraf: $1 + 2 + 3 = 6$
- Sağ taraf: $\frac{3 \cdot 5}{2} = 7{,}5$

İki taraf tutmadığı için formül yanlıştır. Tek bir karşı örnek yanlışlığı ispatlamaya yeter. Buna karşılık doğruluğu deneme yanılmayla göstermek çok zordur: kümedeki bütün elemanlar için ayrı ayrı sağlatmak gerekir, yani "bunun için doğru **ve** bunun için doğru **ve** ..." diye sonsuz bir AND zinciri gerekir.

### 1.3 Mantık ve programlama

Bir program algoritmik bir yapıya sahiptir; algoritma mantıksal ve matematiksel işlemlerden oluşur. `if`, `while`, `for` gibi yapılara yazılan şart ifadeleri (conditional statements) birer mantık ürünüdür. Hoca, dersin hedefinin bu şart ifadelerini mantıklı yazabilmek olduğunu söyledi. Örneğin bir şart çok uzunsa ama değili çok kısaysa, uzun şartı tek tek kontrol etmek yerine değilini kontrol etmek daha mantıklıdır. Bilgisayarda bir işi daha hızlı ya da daha az bellekle yapmak daha iyi bir algoritma demektir.

## 2. Önerme Kavramı

Slayttaki tanım: sonucu doğru (true) veya yanlış (false) olan ifadelere önerme (proposition) denir (ekrandan, 00:15:00). Hoca tanımı iki noktada sıkılaştırdı:

- Sonuç **kesinlikle** doğru ya da yanlış olmalıdır. Kesinlik ifade etmeyen bir şeye önerme denmez.
- Tanımdaki "veya" yerine "ya da" demek daha doğrudur, çünkü mantıkta bir şey aynı anda hem doğru hem yanlış olamaz.

Önermeler sözel olarak ifade edilebildiği gibi değişkenler ve denklemlerle matematiksel dilde de yazılabilir.

### 2.1 Örnekler

Slayttaki örnekler (ekrandan, 00:20:00):

- "Cüneyt programcıdır" bir önermedir. Cüneyt gerçekten programcıysa doğru, değilse yanlış bir önermedir.
- "Keşke bilge kişi olsaydım" bir önerme değildir (dilek cümlesi).

Hoca derste şu örnekleri tartıştı:

- "Dikdörtgenin kenar uzunlukları eşittir": dikdörtgenin tanımı gereği her zaman doğru değildir; yanlış bir önermedir.
- "Dikdörtgenin köşegen uzunlukları eşittir": doğruluğuna dair bir belirsizlik yoktur, kesin doğrudur.
- "Antalya güzel bir şehirdir": özneldir ("sana göre güzel, bana göre kötü"), önerme değildir. Önce bir ifadenin önerme olup olmadığına, önermeyse doğruluğuna bakılır.
- "$x < 5$": tek başına önerme değildir. $x$ 5'ten küçük, büyük ya da eşit olabilir; kesin bir yargı yoktur. Ama önceden "$x = 10$" bilgisi verilmişse ikisi birlikte bir önerme olur ve bu önerme yanlıştır.
- "Şu sayı asal sayıdır" ($p$: uzun bir sayı): önermedir. Doğruluğunu bir bakışta bulmak zordur, ama bir öğrenci sayının 3'e bölündüğünü (rakamları toplamından) fark etti; demek ki yanlış bir önermedir. <!-- BELİRSİZ: sayının rakamları karede ve altyazıda net okunmuyor; karede okunan rakamlarla toplam 3'e bölünmüyor -->
- "Pencereyi aç", "kapıyı kapat": emir cümlesidir, doğruluk ya da yanlışlık içeren bir yargı yoktur; önerme değildir.

### 2.2 Gerçek hayatta önermeler

Gerçek hayatta tek bir önermeye bağlı ifadeler nadirdir; ifadeler kompleksleştikçe anlaşılırlığı zorlaşır. Hoca bunu bir uçuş anonsu ile gösterdi (kaptanın uçuşa hoş geldiniz demesi, yoğunluk sebebiyle 45 dakika gecikme, 10.000 metrede seyir gibi cümleler). Bu tür metinlerdeki her cümlenin önerme olup olmadığına tek tek bakılır. Bilimsel çalışmalarda ve algoritma geliştirmede bunları matematiğe uygun hale getirmek için önermeler değişkenlerle ifade edilir.

## 3. Gösterimler ve Bağlaçlar

Önermeleri göstermek için $p, q, r, s, t, \dots$ gibi değişkenler kullanılır (ekrandan, 00:25:00). Yazımda kullanılan bazı işaretler:

- $p :$ — iki nokta "öyle ki" (such that) anlamındadır.
- $\therefore$ — "sonuç olarak" (therefore).
- $\because$ — "çünkü", "olduğundan" (since, because).

Birden fazla önerme gelişigüzel bir araya gelmez; aralarındaki ilişkiyi bağlaçlar (connectives) kurar. En çok kullanılan bağlaçlar (ekrandan, 00:25:00):

| Bağlaç | Türkçe | Sembol | Lojik devrelerde |
|---|---|---|---|
| Conjunction (AND) | ve | $\land$ | $\cdot$ |
| Inclusive disjunction (OR) | veya | $\lor$ | $+$ |
| Exclusive disjunction (XOR) | ya da | $\veebar$ | $\oplus$ |
| Negation | değil | $\sim p$ | $\bar p$, $p'$ |
| Implication | ise | $\rightarrow$ | doğrudan karşılığı yok |
| Double implication | ancak ve ancak | $\leftrightarrow$ | doğrudan karşılığı yok |

Hoca lojik devrelerde çarpı ve artı işaretlerinin matematikteki çarpma ve toplama olmadığını, yalnızca gösterim olduğunu vurguladı. İma (implication) bağlacının lojik devrelerde doğrudan bir karşılığı yoktur, diğer bağlaçlar cinsinden oluşturulur. Bu bağlaçlar işlemcinin komut setini ve bellek elemanlarını oluşturan mantıksal devrelerin temelidir.

Birleşik önerme kurmak için en az iki önerme gerekir.

## 4. Doğruluk Tablosu

Birleşik önermenin sonucunu bulmak için olası bütün durumlar değerlendirilir. Bunun aracı doğruluk tablosudur (truth table). Hoca genel bir işlem için $p \circledcirc q$ gibi uydurma bir gösterim kullandı; işlemin yerine AND, OR, XOR vb. konabilir (ekrandan, 00:35:00).

Doğru için D/T, yanlış için Y/F yazılabilir; bilgisayar bilimlerinde ise doğru için 1, yanlış için 0 yazılır. Bu 1 ve 0 matematikteki sayılar değil, doğruluk göstergeleridir.

Bir önermenin iki durumu varsa iki önermenin 4, üç önermenin $2^3 = 8$, dört önermenin 16 durumu vardır.

### 4.1 Tabloyu sistematik doldurmak

Kitapların bir kısmı tabloyu "hepsi doğru" satırından başlatır; hoca 0'dan başlatmayı önerdi. Mantık sayı sisteminden gelir: onluk sistemde birler, onlar, yüzler basamağı varsa ikili sistemde 1'ler, 2'ler, 4'ler basamağı vardır.

- En sağdaki sütun ($2^0$): birer birer değişir: $0,1,0,1,\dots$
- Bir soldaki ($2^1$): ikişer ikişer: $0,0,1,1,\dots$
- Sonraki ($2^2$): dörder dörder: $0,0,0,0,1,1,1,1$

Üç değişkenli tablo (ekrandan, 00:35:00):

| $s$ | $p$ | $q$ | onluk karşılığı |
|---|---|---|---|
| 0 | 0 | 0 | 0 |
| 0 | 0 | 1 | 1 |
| 0 | 1 | 0 | 2 |
| 0 | 1 | 1 | 3 |
| 1 | 0 | 0 | 4 |
| 1 | 0 | 1 | 5 |
| 1 | 1 | 0 | 6 |
| 1 | 1 | 1 | 7 |

> **Hocanın vurgusu:** Satırları ezberlemeye çalışmayın; 4 değişkende 16 satırı ezberlemek mümkün değildir. Mantığını öğrenin. Hem lojik dersindeki hem bu dersin sınavlarında bu tabloyu hızlıca doldurmak gerekir.

Satırların sırası sonucu değiştirmez (anlam aynıdır), ama artan sırada yazmak hatayı önler. Hoca bu kodlamaya BCD kod dediğini, ileride başka bir kodlama tekniği de göstereceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Tablodaki satırlar aslında 0'dan $2^n-1$'e kadar olan sayıların düz ikili (binary) gösterimidir. BCD (Binary Coded Decimal) ise genellikle her onluk rakamın ayrı ayrı 4 bitle kodlanması için kullanılan bir terimdir.

Bir operatörün solundaki önermeye sol operand, sağındakine sağ operand denir. Operandların doğruluk değerleri 0 ya da 1'dir ve aralarındaki anlam ilişkisine göre tek bir sonuç çıkar.

## 5. AND (Ve)

AND, $p \land q$ (ya da "$p$ and $q$") olarak gösterilir. Sol ve sağ operandın **ikisi de** doğruysa sonuç doğrudur; en az biri yanlışsa sonuç yanlıştır.

### 5.1 Örnek: dersten geçme kuralı

"Bu dersten geçmek için not ortalaması 60 ve üzeri olmalı **ve** devamsızlık 10 saatin altında olmalı." Bu cümle parçalanır (ekrandan, 00:40:00):

- $p$: Devamsızlık $< 10$
- $q$: Not ortalaması $> 60$
- $p \cdot q \equiv 1$ ise başarılı, $0$ ise başarısız.

Devamsızlık bilgisi önceden (örneğin kullanıcıdan) alındığı için $p$ burada bir önermedir; $x<5$'ten farkı budur.

| $p$ | $q$ | $p \cdot q$ |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

Bu kural kodda `if (d < 10 && N > 60)` biçiminde yazılır (ekrandan, 00:40:00). Program önce soldaki şarta bakar; o yanlışsa sağdakine bakmadan sonucu yanlış kabul eder. Buna kısa devre (short-circuit) değerlendirme denir.

### 5.2 Üç operandlı AND

$p \cdot q \cdot r$ yalnız üçü de 1 iken 1'dir. Toplam $2^3 = 8$ durumdan yalnız 1'i doğrudur, yani doğru olma oranı $\frac{1}{2^3}$; 7 durum yanlıştır (ekrandan, 00:45:00). Hoca AND'i "en sıkı, en katı" bağlaç olarak niteledi: kendinden önceki ve sonraki önermenin doğruluğunu gerektirir.

> **Hocanın vurgusu:** Literatürde tablolar T/F ile verilir, ama hoca 0/1 kullanılmasını istedi; kendi sınavlarında da bunu bekleyeceğini söyledi. Lojik devreler dersiyle uyum için 0 ve 1'li tabloyu pratik şekilde kurmaya alışmak gerekir.

### 5.3 Devre karşılığı

Bir lamba ve onu kontrol eden iki anahtar ($p$ ve $q$) düşünülür. İki anahtar birlikte kapalıyken (1 konumu) lambanın yanması isteniyorsa anahtarlar **seri** bağlanır (ekrandan, 00:45:00). Akım kaynaktan çıkıp aynı noktaya dönmelidir; anahtarlardan biri açıksa (0) devre tamamlanmaz, lamba yanmaz.

AND, OR ve NOT temel bağlaçlardır (basic connectives): diğerleri bunlardan türetilir, ama bu üçünün alternatifi yoktur (ekrandan, 00:45:00). Gerçek devrelerde AND, iki yarı iletken elemanın ikisi de iletimdeyken çıkış veren bir yapıyla kurulur; ayrıntısı elektronik ve devre teorisi derslerinin konusudur.

### 5.4 Sözel örnek

$p$: "Kaplan vahşi bir hayvandır" (1), $q$: "Balina bir sürüngendir" (0). İkisi bağımsızken biri doğru biri yanlıştır; $p \land q$ ise yanlıştır.

Bir birleşik önermenin değeri yalnızca operatörün bağladığı operandlara bağlıdır. Tabloda başka değişkenler (örneğin $s$) olsa da $p \land q$ sütunu doldurulurken onlara bakılmaz.

### 5.5 AND özellikleri

Hoca şu özellikleri tahtada çıkardı (ekrandan, 00:55:00):

- $p \cdot 1 \equiv p$: $p$ 0 ise sonuç 0, 1 ise 1 olur; sonuç $p$'ye göre değişir.
- $p' \cdot 1 \equiv p'$
- $p \cdot 0 \equiv 0$: bir operand 0 ise AND'in sonucu 0'dır.
- $p' \cdot 0 \equiv 0$
- $p \cdot p' \equiv 0$: biri 0 ise diğeri 1'dir, sonuç her zaman 0'dır.

İşlemin değişme özelliği vardır: $1 \cdot p$ ile $p \cdot 1$ aynıdır.

> **Hocanın vurgusu:** $p \cdot 0 \equiv 0$ ve $p' \cdot 0 \equiv 0$ olduğu için "sıfırlar birbirini götürür, demek ki $p \equiv p'$" denemez. Bu tür cebirsel işlemler burada tanımlı değildir, çünkü ikili sistemde çalışılır.

## 6. OR (Veya)

OR, $p \lor q$ (ya da "$p$ or $q$") olarak gösterilir (ekrandan, 00:50:00). AND'in sıkı şartı gevşetilir: operandlardan **en az biri** doğruysa sonuç doğrudur.

| $p$ | $q$ | $p \lor q$ |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 1 |

### 6.1 Örnek: dersten kalma kuralı

"Devamsızlığı 10 saatten büyükse **veya** ortalaması 60'tan küçükse öğrenci kalır." Hoca önceki kuraldaki şartları tersinden yazdı. İki durumdan biri bile gerçekleşirse öğrenci kalır.

Bir kanun ya da yönetmelikte maddeler "ve" ile bağlıysa şart sıkıdır; "veya" ile bağlıysa daha gevşektir.

Slayttaki örnek: "Cüneyt programcıdır veya Zeynep avukattır" önermesi, bileşenlerden en az biri doğruysa doğrudur.

### 6.2 Devre karşılığı

İki anahtardan herhangi biri kapalıyken lambanın yanması için anahtarlar **paralel** bağlanır: akım ya bir koldan ya diğer koldan geçer. Hoca bir anahtarın yanlış yere çizilmesinin kısa devreye yol açtığını, bu durumda lambanın yalnız tek anahtara bağlı kalacağını ve anlam ilişkisinin bozulacağını gösterdi.

### 6.3 OR özellikleri

- $p + 0 \equiv p$: 0'ın sonuca etkisi yoktur; 0 **etkisiz eleman**dır (ekrandan, 00:55:00).
- $p + 1 \equiv 1$: $p$ ne olursa olsun sonuç 1'dir; 1 **yutan eleman**dır.
- $p + p' \equiv 1$: biri 0 ise diğeri 1'dir, sonuç her zaman 1'dir.
- $p' + 0 \equiv p'$

### 6.4 Küme karşılığı

$p$ ve $q$ birer küme gibi düşünülürse $p \lor q$ birleşime ($p \cup q$), $p \land q$ kesişime karşılık gelir. Birleşim; yalnız $p$'nin, yalnız $q$'nun ve ikisinin birlikte doğru olduğu durumları kapsar. Hoca "A veya B ofisime gelsin" örneğini verdi: biri, diğeri ya da ikisi birlikte gelebilir. AND çok sıkı, OR bazen fazla gevşektir.

## 7. XOR (Ya Da)

İki seçenekten **yalnızca birinin** olduğu, ikisinin birlikte olmadığı durum exclusive or (XOR, özel veya) ile ifade edilir. Türkçedeki karşılığı "ya da"dır (ekrandan, 01:00:00). Gösterimi $p \veebar q$; lojik devrelerde $p \oplus q$.

| $p$ | $q$ | $p \oplus q$ |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Kural: girişler aynıysa sonuç 0, farklıysa sonuç 1. Slayttaki ifadeyle: sadece $p$ doğru ve $q$ yanlış ise veya $p$ yanlış ve $q$ doğru ise $p \veebar q$ doğrudur. Slayt örneği: $p$ = "Cüneyt programcıdır", $q$ = "Zeynep avukattır".

XOR, çok gevşek OR ile çok sıkı AND arasında bir yerdedir. "A veya B gelsin" denince ikisinin de gelme olasılığı vardır; "A ya da B gelsin" denince ikisinden biri gelir, ikisi aynı anda gelmez. Kriptolojide (şifrelemede) çok kullanılır.

### 7.1 Küme karşılığı

Bir öğrencinin cevabıyla: XOR, iki kümenin kesişimi dışında kalan kısmıdır, yani **simetrik fark**tır (ekrandan, 01:05:00). Evrensel küme içinde yalnız $p$'ye ve yalnız $q$'ya ait bölgeler taranır, kesişim taranmaz.

### 7.2 Devre karşılığı

Hoca XOR'u iki konumlu (0 ve 1 konumu olan) iki anahtarla tasarladı (ekrandan, 01:05:00). Anahtarların karşılıklı uçları çapraz bağlanır:

- $p = 0$, $q = 1$: akım $p$'nin 0 ucundan $q$'nun 1 ucuna gider, devre tamamlanır, lamba yanar.
- $p = 1$, $q = 0$: akım diğer kablodan gider, lamba yanar.
- $p = 0$, $q = 0$ ya da $p = 1$, $q = 1$: uçlar birbirine temas etmez, devre tamamlanmaz, lamba yanmaz.

### 7.3 XOR'u temel işlemlerle yazmak

Tablodaki 1 olan satırlar dikkate alınır (ekrandan, 01:15:00):

- $p = 0$ **ve** $q = 1$ iken sonuç 1: $\bar p \cdot q$
- **veya** $p = 1$ **ve** $q = 0$ iken sonuç 1: $p \cdot \bar q$

$$p \oplus q \equiv (\bar p \cdot q) + (p \cdot \bar q)$$

Doğrulama (hocanın yaptığı gibi bütün durumlar yerine konur):

- $p=0, q=0$: $\bar p q = 0$, $p \bar q = 0$, sonuç $0$.
- $p=0, q=1$: $\bar p q = 1$, sonuç $1$ (diğer terime bakmaya gerek yok).
- $p=1, q=0$: $p \bar q = 1$, sonuç $1$.
- $p=1, q=1$: iki terim de $0$, sonuç $0$.

Hoca bunu sayma kurallarına bağladı: "ve" ile iki koşulun birlikte istenmesi çarpma kuralına, "ya bu durum ya şu durum" ise toplama kuralına benzer. Bu ifade iki AND, iki NOT ve bir OR gerektirir. Bu yüzden elektronikte ve şifrelemede tek bir XOR kapısı kullanmak daha pratiktir; hoca XOR'un davranışı gereği şifrelemede güvenlik sağladığını da ekledi.

## 8. Mantıksal Denklik

İki önerme (basit ya da birleşik) düşünülsün; birinin sonucuna $A$, diğerininkine $B$ denilsin. Bütün durumlar incelendiğinde $A$ ve $B$ sütunlarının **bütün** değerleri birbirinin aynısıysa bu iki önerme mantıksal olarak denktir (logical equivalence) ve $A \equiv B$ yazılır. Burada "eşittir" denmez.

Örnek: $p \lor \sim p \equiv 1$.

| $p$ | $\sim p$ | $p \lor \sim p$ | $1$ |
|---|---|---|---|
| 0 | 1 | 1 | 1 |
| 1 | 0 | 1 | 1 |

İki sütun tamamen aynı olduğu için denktir. Sorularda bu tür denklikleri bir yönde açmak ya da diğer yönde kısaltmak (sadeleştirmek) gerekir.

Hoca XOR'un Türkçede "ya ... ya da ..." yapısına, tersinin ise "ne ... ne de ..." yapısına karşılık geldiğini belirtti ("Ya Cüneyt programcıdır ya da Zeynep avukattır" / "Ne Cüneyt programcıdır ne de Zeynep avukattır"). İngilizcedeki "either ... or" yapısı buna benzer.

## 9. Değil (Negation)

$p$'nin tersi $\sim p$ veya $p'$ ile gösterilir (ekrandan, 01:25:00). $p$ doğru iken $\sim p$ yanlış, $p$ yanlış iken $\sim p$ doğrudur. Bir önermenin değili alınırken incelenen bütün satırların değeri tersine çevrilir.

Örnek: $A = p \cdot q$ ise $A' = (p \cdot q)'$ (ekrandan, 01:25:00):

| $p$ | $q$ | $A = p \cdot q$ | $A'$ |
|---|---|---|---|
| 0 | 0 | 0 | 1 |
| 0 | 1 | 0 | 1 |
| 1 | 0 | 0 | 1 |
| 1 | 1 | 1 | 0 |

### 9.1 Küme ve devre karşılığı

Küme olarak değil, tümleyen işlemidir: evrensel kümeden $p$ çıkarılır. Evrensel kümenin tamamı taranır, $p$'nin içine giren kısım (kesişim dahil) taranmaz.

Devrede tek anahtar vardır. Normal $p$ anahtarı 1 konumundayken akım geçer; $p'$ anahtarında konumlar yer değiştirir, yani anahtar 0 konumundayken akım geçer ve lamba yanar (ekrandan, 01:30:00).

### 9.2 Sözel değil almak

Slayt örneği: $p$ = "Cüneyt programcıdır", $\sim p$ = "Cüneyt programcı değildir" (ekrandan, 01:30:00).

- $q$: "2 asal sayıdır" $\Rightarrow$ $q'$: "2 asal sayı değildir". Bir sayı ya asaldır ya değildir, sorun yoktur.
- $r$: "3 pozitif sayıdır" $\Rightarrow$ $r'$: "3 pozitif sayı değildir". "3 negatif sayıdır" **denmez**, çünkü pozitif olmayan bir sayı negatif **ya da sıfır** olabilir.

**Soru:** Bir sayı pozitif değilse ne olabilir? **Cevap:** Negatif ya da sıfır. (Hoca "negatif veya sıfır" yerine "negatif ya da sıfır" demenin daha doğru olduğunu belirtti, çünkü ikisi aynı anda olmaz.)

### 9.3 "Not all my friends speak Spanish"

Hoca "Not all my friends speak Spanish" cümlesinin Türkçe karşılığını sordu (ekrandan, 01:30:00). Buradaki "not", "speak" fiiline değil "all" sözcüğüne aittir. Cümle "Bütün arkadaşlarım İspanyolca konuşur" önermesinin değilidir. Doğru anlamı: arkadaşlarımın bir kısmı İspanyolca konuşabilir, bir kısmı konuşamaz. "Arkadaşlarımın hiçbiri İspanyolca konuşmaz" anlamına gelmez. Türkçe çeviride ifadenin anlamı kolayca kayabilir; İngilizce yapı ise doğrudan matematiğe uygundur.

> **Ek bilgi (derste anlatılmadı):** Bu örnek ilerideki niceleyiciler konusuyla ilgilidir: "her $x$ için $P(x)$" önermesinin değili "en az bir $x$ için $P(x)$ değil" önermesidir.

## 10. Birden Fazla Önermenin Birleştirilmesi

$p, q, r$ basit önermeler olsun; $(p \lor q) \land r$, $p \lor (q \land r)$, $(\sim p) \lor (\sim q)$, $(p \lor q) \land (\sim r)$ gibi birleşik ifadeler kurulabilir (ekrandan, 01:35:00). Gerçek hayattaki metinsel bir senaryodan $p$, $q$, $r$ ayrı ayrı bulunur, aralarındaki bağlaçlar belirlenir ve sonuç değerlendirilir.

Yöntem:

- Önce kaç değişken olduğu bulunur (3 değişken 8 satır, 4 değişken 16 satır; 5 değişkenli 32 satırlık tablolar genelde sorulmaz).
- Bütün satırları gösteren tablo kurulur.
- İç işlemden dış işleme doğru sütunlar doldurulur.

### 10.1 Örnek: $((p \lor q) \land r)'$

Hoca $R = (p \lor q) \land r$ dedi ve önce $R$'yi, sonra $R'$'yi buldu (ekrandan, 01:35:00). Kolaylık: AND'de $r = 0$ ise $p \lor q$'ya bakmaya gerek yoktur, sonuç doğrudan 0'dır; böylece 4 satır hemen doldurulur. $r = 1$ olan satırlarda $p \lor q$'ya bakılır.

| $p$ | $q$ | $r$ | $p \lor q$ | $R = (p \lor q) \land r$ | $R'$ |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 1 |
| 0 | 0 | 1 | 0 | 0 | 1 |
| 0 | 1 | 0 | 1 | 0 | 1 |
| 0 | 1 | 1 | 1 | 1 | 0 |
| 1 | 0 | 0 | 1 | 0 | 1 |
| 1 | 0 | 1 | 1 | 1 | 0 |
| 1 | 1 | 0 | 1 | 0 | 1 |
| 1 | 1 | 1 | 1 | 1 | 0 |

### 10.2 Örnek: $(\sim p) \lor (\sim q)$

$p$ ve $q$ giriş (input), $(\sim p) \lor (\sim q)$ çıkış (output) olarak düşünülür. $p = 0$ ise $\sim p = 1$ olur ve OR olduğu için sonuç doğrudan 1'dir. $p = 1$ olduğunda $\sim p = 0$ olur ve $\sim q$'ya bakılır.

| $p$ | $q$ | $\sim p$ | $\sim q$ | $(\sim p) \lor (\sim q)$ |
|---|---|---|---|---|
| 0 | 0 | 1 | 1 | 1 |
| 0 | 1 | 1 | 0 | 1 |
| 1 | 0 | 0 | 1 | 1 |
| 1 | 1 | 0 | 0 | 0 |

### 10.3 Değişken sırasını akıllıca seçmek

İfadeye bir de "$\lor\, s$" eklenirse 16 satırlık tablo gerekir. $s = 1$ olan bütün satırlarda sonuç 1'dir. Hoca $s$'yi tablonun en soluna yazmayı önerdi: böylece alt yarıdaki 8 satır doğrudan 1 olarak işaretlenir, yalnız üst yarıdaki 8 satır için iç ifadeye bakılır. Değişkenlerin sırası serbesttir, ama hesaplamayı kolaylaştıracak sıra seçilmelidir.

## 11. Havuz Örneği: Senaryodan Doğruluk Tablosuna

Hoca bir havuzun doluluk durumunu kontrol eden bir sistem örneği verdi (ekrandan, 01:40:00). Havuzun dibinde $S_1$, %33 seviyesinde $S_2$, %66 seviyesinde $S_3$, en üstte $S_4$ olmak üzere dört nem (ıslaklık) sensörü vardır. Kurallar:

- Havuz boşsa sinyal üret.
- Havuz doluysa sinyal üret.
- Havuz %50 ve altında boşsa sinyal üret. <!-- BELİRSİZ: üçüncü kuralın tam ifadesi karede kısmen okunuyor -->

Bütün sinyaller aynı sinyaldir (örneğin bir zil).

### 11.1 Adımlar

1. Blok şema: senaryodan giriş ve çıkış sayısı belirlenir. Burada 4 giriş ($S_1, S_2, S_3, S_4$) ve 1 çıkış vardır; sistem bir lojik devre (LC) kutusu olarak düşünülür (ekrandan, 01:45:00).
2. Bütün girişlere karşılık gelen bütün durumlar ($2^4 = 16$) tabloya yazılır. Hoca tabloyu iki parça halinde çizdi: $S_1 = 0$ olan 8 satır ve $S_1 = 1$ olan 8 satır. İkinci parçada yalnız $S_1$ sütunu 1 yapılır, diğer sütunlar aynen kopyalanır.

**Soru:** İkinci yarıda diğer sütunlar neden aynı kalıyor, bir hata var mı? **Cevap:** Hata yoktur. Her değişkenin iki durumu vardır ve 16 durumun hepsi tabloda bulunur; sütunlar birer, ikişer, dörder ve sekizer değişir. 4 değişkenle 8 satırlık tablo kurulamaz, 16 satır gerekir.

### 11.2 Durumların yorumu

- Sensör kuruyken 0, ıslakken 1 verir. Havuz boşsa dört sensör de 0'dır: $S_1 S_2 S_3 S_4 = 0000$ satırının çıkışı 1'dir (ekrandan, 01:45:00).
- Üstteki sensör ıslak ama alttakiler kuruysa (su yukarıda duruyor ama aşağı inmemiş) bu fiziksel olarak imkânsızdır. Böyle durumlara **don't care** denir ve çarpı ($\times$) ile işaretlenir. Yalnız ortadaki bir seviyede su olup altta ve üstte olmaması da imkânsızdır.
- Hoca şimdilik bu imkânsız durumları 0 kabul etmeyi önerdi.

### 11.3 İfadenin çıkarılması

Çıkışı 1 olan satırlar AND terimleri olarak yazılır ve OR ile birleştirilir. Örneğin hepsi kuru satırı:

$$S_1' \cdot S_2' \cdot S_3' \cdot S_4'$$

Diğer 1 olan satırların terimleri de buna "+" ile eklenir. Ortaya çıkan ifade, sinyali üreten lojik devreyi tanımlar; bu devreler lojik devreler dersinde fiziksel olarak kurulacaktır. <!-- BELİRSİZ: hocanın yazdığı ikinci terim altyazıda bozuk ve karede görünmüyor -->

## 12. Klasik Mantık ve Bulanık Mantık

Hoca önermenin tanımını yeniden yazdı: önerme, doğruluğu ya da yanlışlığı kesin olarak ifade edilen tanımlardır; değeri D ya da Y'dir (ekrandan, 01:50:00). Bu, Aristo'nun klasik mantığına oturur. Bir de fuzzy logic (bulanık mantık) vardır.

### 12.1 Kesin sınır varsa klasik mantık

"Bir kişinin boyu kısadır" ifadesi, bir otorite kurumunun "şu boyun altındaki yetişkin kısa boyludur" diye bir standart koyması halinde klasik mantığın konusu olur: ölçülür ve kısa ya da kısa değil denir. Bu, ikili (binary) bilgisayar sistemine tam uyar.

Ama kısalık, kiloluluk, güzellik ya da bir meyve suyundaki şeker miktarı gibi konularda genel bir kabul yoktur; ölçülebilir olsa bile yorum özneldir ("sana göre az şekerli, ona göre çok şekerli"). Bu durumda devreye bulanık mantık girer.

### 12.2 Üyelik kavramı

Klasik mantıkta üyelik vardır: bir veri ya 1 sınıfına ya 0 sınıfına aittir, üyelik %0 ya da %100'dür.

Şeker örneği (ekrandan, 01:55:00): bir kurum meyve suyunda 80 gramın üzerini "şekerli", altını "şekersiz" saymış olsun. Üyelik fonksiyonu 80'de keskin bir basamaktır:

- 79 gram $\rightarrow$ %100 şekersiz.
- 81 gram $\rightarrow$ şekersiz sınıfına üyelik %0.

Gerçek hayattaki pek çok probleme bu uymaz (suyun sıcaklığı gibi).

### 12.3 Bulanık üyelik

Bulanık mantıkta "az", "orta", "çok" şekerli gibi örtüşen sınıflar tanımlanır (ekrandan, 01:55:00). Hocanın uydurma değerleriyle: yaklaşık 0–30 aralığı az şekerli, 20–50 aralığı orta şekerli, 45–80 aralığı çok şekerli; 20–30 arası kararsız (örtüşen) bölgedir. Dikey eksen üyelik yüzdesidir (0–100).

- 35 gibi bir değer yalnız "orta" sınıfına düşer; üçgenin doğru denkleminden bir yüzde (%A) okunur.
- 25 gibi bir değerde dikey çizgi iki üçgeni keser: %C oranında "az", %D oranında "orta" sınıfına aittir. Bir değer iki sınıfa birden belli yüzdelerle ait olabilir.

Bulanık mantık kontrol mühendisliğinde (sıcaklık, basınç kontrolü), çamaşır ve bulaşık makinelerindeki bulanık kontrolörlerde kullanılır; "az, azın azı, çok, çokun çoku" gibi derecelerle gerçek hayata daha uygun kararlar verilir. Bulanık mantık klasik mantığı dışlamaz, onu kapsar. Bilgisayar sistemlerinde bulanık modeller de yine 0 ve 1'ler üzerinde gerçeklenir.

> **Ek bilgi (derste anlatılmadı):** Bulanık mantıkta üyelik fonksiyonu genellikle $\mu(x) \in [0, 1]$ ile gösterilir; klasik kümelerde ise $\mu(x)$ yalnız 0 ya da 1 değerini alır.

Bu derste klasik mantık kullanılacaktır: var ya da yok. Bilgisayar mühendisliğindeki pek çok problem 0 ve 1'lerle, yani üyelikleri %0 ya da %100 kabul ederek çözülebilir.

## 13. Koşullu Bağlaçlara Giriş

Şimdiye kadarki bağlaçlar (AND, OR, XOR) bir önermenin sonucunu hiçbir koşula gerek duymadan bulmaya yarıyordu. Gerçek hayatta bir şeyin gerçekleşmesi başka şeylere bağlı olabilir: "Bir şey olduysa şu da doğrudur" gibi. Bunlara koşullu (şartlı) bağlaçlar denir:

- Daha zayıf olanı "ise" (if, $\rightarrow$).
- Daha güçlü olanı iki taraflı "ancak ve ancak" (if and only if, $\leftrightarrow$); İngilizcede kısaltması "iff"tir.

Ayrıntıları bir sonraki derste işlenecektir.

## Örnek Sorular

1. (derste sözlü, 00:09:15) $1 + 2 + \dots + n = \frac{n(n+1)}{2}$ formülünü ispatlayınız.

   > **Çözüm (derste bir öğrenci önerdi):** Toplam bir kez $1$'den $n$'ye, bir kez $n$'den $1$'e yazılıp alt alta toplanır. Her sütun $n+1$ verir ve $n$ sütun vardır: $2S = n(n+1)$, $S = \frac{n(n+1)}{2}$.

2. (derste sözlü, 00:11:50) Formül $\frac{n(n+2)}{2}$ olarak verilseydi yanlış olduğunu nasıl gösterirdiniz?

   > **Çözüm:** $n = 3$ için sol taraf $6$, sağ taraf $\frac{15}{2} = 7{,}5$; tek karşı örnek formülün yanlış olduğunu gösterir.

3. (ekrandan, 00:20:00) Aşağıdakilerden hangileri önermedir? Önermeyse doğru mu yanlış mı?
   - "Dikdörtgenin kenar uzunlukları eşittir." — Önerme, yanlış.
   - "Dikdörtgenin köşegen uzunlukları eşittir." — Önerme, doğru.
   - "Antalya güzel bir şehirdir." — Öznel, önerme değil.
   - "$x < 5$" — Kesin yargı yok, önerme değil.
   - "Keşke bilge kişi olsaydım." — Önerme değil.
   - "Pencereyi aç." — Emir cümlesi, önerme değil.

4. (derste sözlü, 00:40:35) $p \land q \land r$ birleşik önermesinin doğruluk tablosunda kaç satırın sonucu 0'dır?

   > **Çözüm:** Toplam $2^3 = 8$ satır vardır; yalnız $p = q = r = 1$ satırı 1'dir. Dolayısıyla 7 satır 0'dır.

5. (derste sözlü, 00:47:04) $p \cdot 1$, $p' \cdot 1$, $p \cdot 0$, $p' \cdot 0$, $p \cdot p'$, $p + 0$, $p + 1$, $p + p'$, $p' + 0$ ifadelerinin sonuçları nedir?

   > **Çözüm (ekrandan, 00:55:00):** $p$, $p'$, $0$, $0$, $0$, $p$, $1$, $1$, $p'$.

6. (derste sözlü, 01:00:39) Bir lamba ve iki anahtarla XOR davranışı gösteren bir devre tasarlayınız.

   > **Çözüm (ekrandan, 01:05:00):** İki konumlu iki anahtar kullanılır; $p$'nin 0 ucu $q$'nun 1 ucuna, $p$'nin 1 ucu $q$'nun 0 ucuna bağlanır. Anahtarlar farklı konumdayken devre tamamlanır, aynı konumdayken açık kalır.

7. (derste sözlü, 01:05:20) $p \oplus q$ ifadesini yalnız AND, OR ve NOT ile yazınız.

   > **Çözüm:** $p \oplus q \equiv (\bar p \cdot q) + (p \cdot \bar q)$.

8. (ekrandan, 01:30:00) "3 pozitif sayıdır" önermesinin değili nedir?

   > **Çözüm:** "3 pozitif sayı değildir." "3 negatif sayıdır" yanlış bir değil almadır, çünkü sıfır durumu atlanır.

9. (ekrandan, 01:30:00) "Not all my friends speak Spanish" cümlesini Türkçeye çeviriniz.

   > **Çözüm (derste verildi):** "Arkadaşlarımın hepsi İspanyolca konuşmaz", yani bir kısmı konuşur, bir kısmı konuşmaz. "Hiçbiri konuşmaz" anlamına gelmez.

10. (ekrandan, 01:35:00) $((p \lor q) \land r)'$ ifadesinin doğruluk tablosunu kurunuz.

    > **Çözüm:** $p, q, r$ sırasıyla $000$'dan $111$'e: $1, 1, 1, 0, 1, 0, 1, 0$ (tablo 10.1 bölümünde).

11. (ekrandan, 01:35:00) $(\sim p) \lor (\sim q)$ ifadesinin doğruluk tablosunu kurunuz.

    > **Çözüm:** $1, 1, 1, 0$.

12. (ekrandan, 01:45:00) Dört sensörlü havuz örneğinde kaç giriş, kaç çıkış ve kaç satırlık doğruluk tablosu vardır? Havuz boşken hangi terim 1 üretir?

    > **Çözüm:** 4 giriş, 1 çıkış, $2^4 = 16$ satır. Boş havuz terimi $S_1' S_2' S_3' S_4'$'tür. Fiziksel olarak imkânsız durumlar don't care ($\times$) olarak işaretlenir.

## Dersin Toparlaması

Bu derste mantığın doğru çıkarım yapma çalışması olduğu, matematikte ispat ve bilgisayar bilimlerinde program doğrulama için kullanıldığı anlatıldı. Önerme, sonucu kesinlikle doğru ya da yanlış olan ifade olarak tanımlandı; öznel ifadelerin, emir ve dilek cümlelerinin ve bağlamı olmayan $x<5$ gibi ifadelerin önerme olmadığı örneklerle gösterildi. Doğruluk tablosunun ikili sayma mantığıyla 0'dan başlanarak sistematik kurulması vurgulandı. AND (seri devre, kesişim), OR (paralel devre, birleşim), XOR (iki konumlu anahtar devresi, simetrik fark) ve NOT (tümleyen) bağlaçları tablolarıyla, özellikleriyle ve devre karşılıklarıyla incelendi; XOR'un temel işlemler cinsinden $(\bar p q) + (p \bar q)$ olarak yazıldığı gösterildi. Mantıksal denklik, birleşik önermelerin tablolarla çözümlenmesi ve dört sensörlü havuz örneğiyle bir senaryodan lojik ifade çıkarma yöntemi anlatıldı. Son olarak klasik (iki değerli) mantık ile derecelendirilmiş üyelik kullanan bulanık mantık karşılaştırıldı.

Bir sonraki derste koşullu bağlaçlar ("ise" ve "ancak ve ancak") ile devam edilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
