# Ders 1 Genişletilmiş Notu: Dijital Lojik Tekrarı: Dekoder, Enkoder, Toplayıcılar, Karşılaştırıcı, Tri-State Buffer ve Ardışıl Devreler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki dersin hatırlatması: MUX ile fonksiyon gerçekleme
- 2. Dekoder
- 3. Dekoderin iç yapısı ve enable ucu
- 4. Dekoderle lojik fonksiyon gerçekleme
- 5. Küçük dekoderlerden büyük dekoder
- 6. DEMUX
- 7. Enkoder ve öncelik enkoderi
- 8. Yarım ve tam toplayıcı
- 9. Çok bitli bloklar: n bitlik MUX ve n bitlik toplayıcı
- 10. Toplayıcı-çıkarıcı devresi
- 11. Karşılaştırıcı
- 12. Buffer ve tri-state buffer
- 13. Ardışıl devreler: latch ve flip-flop
- 14. Asenkron ve senkron preset/clear
- 15. Ardışıl devre analizi ve tasarımı
- Örnek Sorular

Bu ders, bilgisayar organizasyonu konularına geçmeden önce lojik devreler dersinden gereken yapı taşlarının tekrarıdır. Anlatım İngilizce "Digital Logic Review" slaytları ve dijital beyaz tahta üzerinde el çizimiyle yürür. Önceki derste genel lojik kavramlarına ve kombinasyonel blokların ilki olan multiplexer'a (MUX) bakılmıştı. Bu derste dekoder, DEMUX, enkoder, toplayıcılar, karşılaştırıcı ve tri-state buffer gibi kombinasyonel bloklar, ardından ardışıl devrelerin hafıza elemanları ve basit analiz/tasarım örnekleri ele alınır.

## 1. Önceki dersin hatırlatması: MUX ile fonksiyon gerçekleme

Önceki derste MUX'un tanım bağıntısı verilmiş, küçük MUX'lardan büyük MUX kurulmuş ve MUX ile keyfi bir lojik fonksiyonun nasıl gerçekleneceği gösterilmişti. 3 girişli bir fonksiyonun doğruluk tablosu $A, B, C$ değişkenlerine bağlı 8 satırdan oluşur. Bu fonksiyon 8'e 1 MUX ile gerçeklenirken seçim uçlarına değişkenler anlam sırasıyla bağlanır ve MUX'un her girişine tablonun çıkış sütunundaki değer sırayla yazılır.

Aynı fonksiyon 4'e 1 MUX ile de gerçeklenebilir. Bu durumda iki seçim ucuna $A$ ve $B$ bağlanır. Tablonun iki satırı artık MUX'un tek bir girişine karşılık gelir. O iki satırda çıkış $C$'ye bağlı bir fonksiyondur ve dört seçenekten biridir: $0$, $1$, $C$ ya da $\bar C$. Her girişe tablodaki ilgili satır çiftine bakılarak bu dört değerden biri bağlanır.

> **Hocanın vurgusu:** MUX ile lojik fonksiyon gerçekleme bu ders kapsamında önemli bir konudur. ALU tasarımında ya da register seviyesinde veri aktarımında, örneğin bir register'a başka bir register'ın değilini, üçüncü bir register'a da kendisinin bire tümleyenini aktarmak istediğimizde, bu seçimleri MUX ile yaparız.

## 2. Dekoder

MUX, çok sayıdaki girişten birini yapılan seçime göre tek bir çıkışa yönlendirir. Dekoder ise farklı çalışır. Genel olarak bir dekoder entegresinde bir (ya da birden fazla) enable ucu, girişler ve çıkışlar bulunur. Enable ucu ve çıkışlar, tanıma göre aktif 0 ya da aktif 1 olabilir.

Örneğin 3x8 dekoderin 0'dan 7'ye 8 çıkışı vardır. Girişler en anlamlıdan başlayarak $C$, $B$, $A$ diye adlandırılır.

### 2.1 Aktif 0 çıkışlı, aktif 0 enable'lı dekoderin tablosu

Aktif 0 enable ucuna 1 vermek entegreyi seçmemek demektir. Bu durumda girişler ne olursa olsun bütün çıkışlar 1'dir, çünkü herhangi bir seçim yapılabilseydi çıkışlardan birinde 0 görülecekti. Entegre seçildiğinde ($E=0$) $CBA$ girişindeki sayı hangi çıkışı gösteriyorsa o çıkış 0, diğerleri 1 olur (ekrandan, 00:15:00):

| $E$ | $C\,B\,A$ | $0$ | $1$ | $2$ | ... | $6$ | $7$ |
|---|---|---|---|---|---|---|---|
| 1 | X X X | 1 | 1 | 1 | ... | 1 | 1 |
| 0 | 0 0 0 | 0 | 1 | 1 | ... | 1 | 1 |
| 0 | 0 0 1 | 1 | 0 | 1 | ... | 1 | 1 |
| 0 | 0 1 0 | 1 | 1 | 0 | ... | 1 | 1 |
| ... | ... | | | | | | |
| 0 | 1 1 0 | 1 | 1 | 1 | ... | 0 | 1 |
| 0 | 1 1 1 | 1 | 1 | 1 | ... | 1 | 0 |

### 2.2 Aktif 1 çıkışlı dekoder

Çıkışlar aktif 1 olursa tablodaki çıkış değerleri tersine döner. Entegre seçilmemişse bütün çıkışlar 0'dır. Seçilmişse yalnız girişteki sayıya karşılık gelen çıkış 1, diğerleri 0 olur; örneğin $CBA = 111$ için çıkışlar $0, 0, \ldots, 0, 1$'dir (ekrandan, 00:15:00).

Genel olarak $n$ giriş ve $2^n$ çıkış vardır. Girişte verilen ikili değer neyse o numaralı çıkış aktif olur; yani dekoder girişteki ikili sayıyı çözümler.

Dekoderin kullanım alanları:

- RAM ve ROM kapasite genişletme ve RAM/ROM bloklarının iç yapısı.
- Fonksiyon gerçekleme.
- Adres seçimi ve entegre seçimi (chip select).

### 2.3 MUX ile dekoderin farkı

**Soru:** MUX'ta da dekoderde de bir çıkış seçme işlemi var. İkisinin farkı ne, nerede farklı kullanılırlar?

**Cevap:** MUX ile dekoder birbirinin duali değildir. MUX çok sayıda girişten yalnız birini çıkışa yönlendirir; onun tersi yönde çalışan eşdeğeri DEMUX'tur, yani tek bir girişi çok sayıdaki çıkıştan birine yönlendiren yapıdır. Dekoderin tersi ise enkoderdir: enkoderde $2^n$ giriş vardır, bunlardan yalnız biri aktif olabilir ve çıkışta aktif girişin ikili karşılığı üretilir. Bu yüzden MUX dekoderin tersi değildir; DEMUX ve enkoder slaytların ilerleyen kısımlarında ayrıca ele alınır.

## 3. Dekoderin iç yapısı ve enable ucu

### 3.1 Kaç fonksiyon yazılır?

Dekoderin iç yapısını kurarken her çıkış ayrı bir fonksiyondur. 3x8 dekoder için 8 fonksiyon yazılır: $F_0(C, B, A, E)$, $F_1(C, B, A, E)$, ..., $F_7(C, B, A, E)$. Önce enable bir kenara bırakılır, fonksiyonlar yalnız girişler cinsinden yazılır; enable sonradan eklenir.

### 3.2 Aktif 0 çıkışlı dekoder: maxtermler

Aktif 0 çıkışlı dekoderde $F_0$ sütununa bakıldığında $CBA$'nın alabileceği 8 değerden yalnız $000$ satırında 0, diğer bütün satırlarda 1 vardır. Sütunda tek bir 0 olduğu için fonksiyonu maxterm cinsinden yazmak en kolayıdır: $F_0$ tek bir yanlış maxtermden oluşur.

$$F_0 = C + B + A, \quad F_1 = C + B + \bar A, \quad \ldots, \quad F_7 = \bar C + \bar B + \bar A$$

Enable'ı eklemek için şu düşünülür: aktif 0 enable 1 iken girişlerden bağımsız olarak bütün çıkışlar 1 olmalıdır, 0 iken enable etkisiz kalmalıdır. OR işleminde 0 etkisiz eleman olduğu için her terime $+E$ eklenir (ekrandan, 00:20:00):

$$F_0 = C + B + A + E, \quad F_1 = C + B + \bar A + E, \quad \ldots, \quad F_7 = \bar C + \bar B + \bar A + E$$

### 3.3 Aktif 1 çıkışlı dekoder: mintermler

Aktif 1 çıkışlı dekoderde $F_0$ sütununda yalnız $000$ satırında 1 vardır. Bu kez fonksiyonu minterm cinsinden yazmak kolaydır ve her çıkış tek bir doğru mintermdir:

$$F_0 = \bar C \bar B \bar A, \quad F_1 = \bar C \bar B A, \quad \ldots, \quad F_7 = CBA$$

Aktif 0 enable 1 iken bütün çıkışlar 0 olmalıdır. Bunun için terimler $\bar E$ ile çarpılır (derste öğrenciler de sohbetten bu cevabı verdi). Aktif 1 enable kullanılan sürümde ise enable 0 iken bütün çıkışlar 0 olmalıdır ve terimler $E$ ile çarpılır: $F_0 = \bar C \bar B \bar A\, E$.

### 3.4 Dördüncü birleşim: aktif 1 enable, aktif 0 çıkış

Enable aktif 1, çıkışlar aktif 0 ise $E = 0$ iken girişlerden bağımsız olarak bütün çıkışlar 1'dir. $E = 1$ olduktan sonra seçim yapılabilir: $CBA = 000$ ise 0 numaralı çıkış 0, diğerleri 1'dir. Bu durumda maxterme $+\bar E$ eklenir (ekrandan, 00:30:00):

$$F_0(C, B, A, E) = C + B + A + \bar E$$

Böylece dört birleşimin hepsi görülmüş olur.

### 3.5 Dekoder çıkışlarının anlamı

Enable dikkate alınmazsa:

- Aktif 1 çıkışlı dekoderin her çıkışı, doğruluk tablosunun ilgili satırının mintermidir: 0 numaralı çıkış 0 numaralı minterm, 7 numaralı çıkış 7 numaralı mintermdir.
- Aktif 0 çıkışlı dekoderin her çıkışı ilgili satırın maxtermidir.

Bundan şu sonuç çıkar: aktif 1 çıkışlı dekoderde bir fonksiyonun doğru mintermlerine karşılık gelen çıkışlar OR ile birleştirilerek, aktif 0 çıkışlı dekoderde ise yanlış maxtermlerine karşılık gelen çıkışlar AND ile birleştirilerek her lojik fonksiyon gerçeklenebilir.

## 4. Dekoderle lojik fonksiyon gerçekleme

### 4.1 Problem

Doğruluk tablosu aşağıda verilen lojik fonksiyonu 3x8 dekoder kullanarak gerçekleyiniz (ekrandan, 00:30:00).

| $x$ | $y$ | $z$ | $F$ |
|---|---|---|---|
| 0 | 0 | 0 | 1 |
| 0 | 0 | 1 | 0 |
| 0 | 1 | 0 | 1 |
| 0 | 1 | 1 | 1 |
| 1 | 0 | 0 | 1 |
| 1 | 0 | 1 | 0 |
| 1 | 1 | 0 | 0 |
| 1 | 1 | 1 | 1 |

### 4.2 Aktif 1 çıkışlı dekoderle çözüm

Dekoderin çıkışları aktif 1, enable'ı da aktif 1 olsun. Enable ucuna lojik 1 bağlanır. Seçim uçlarına $x, y, z$ bağlanır.

**Soru (hocadan):** $x$'i $A$'ya mı, $C$'ye mi bağlayalım; ne fark eder?

**Cevap:** $x$'i $C$'ye bağlamak anlamlıdır. Bağlama sırası değişirse $000$ satırı değişmez ama örneğin $001$ satırı dekoderin başka bir çıkışına denk gelir; satırların sırası karışır. Tabloyu olduğu sırayla okumak için seçim uçları tablonun anlam sırasıyla bağlanır: $x \to C$, $y \to B$, $z \to A$.

Bu bağlantıyla çıkışlar sırasıyla $\bar x \bar y \bar z$, $\bar x \bar y z$, $\bar x y \bar z$, ..., $xyz$ mintermleridir. Aranan fonksiyon doğru mintermlerin toplamıdır:

$$F = \bar x \bar y \bar z + \bar x y \bar z + \bar x y z + x \bar y \bar z + xyz$$

Bu terimler dekoderin 0, 2, 3, 4 ve 7 numaralı çıkışlarıdır. Bu beş çıkış bir OR kapısında birleştirilerek $F$ elde edilir (ekrandan, 00:35:00).

### 4.3 Aktif 0 çıkışlı dekoderle çözüm

Aktif 0 çıkışlı dekoderde çıkışlar maxtermdir. Fonksiyon yanlış maxtermlerin çarpımı olarak yazılır:

$$F = (x + y + \bar z)\,(\bar x + y + \bar z)\,(\bar x + \bar y + z)$$

Enable aktif 0 olduğu için enable ucuna 0 bağlanır, seçim uçları yine tablonun anlam sırasıyla bağlanır ve yanlış maxtermlere karşılık gelen çıkışlar AND kapısında birleştirilir (ekrandan, 00:35:00).

> **Ders sonrası not:** Hoca bu üç maxtermi "birinci, beşinci ve yedinci" diye adlandırdı, bağlantıyı anlatırken de bir ara "0, 5 ve 7" dedi; tahtada da terimlerin altına 1, 5, 7 yazıldı. Tabloda $F = 0$ olan satırlar 1 ($001$), 5 ($101$) ve 6 ($110$) numaralı satırlardır. $\bar x + \bar y + z$ terimi 6 numaralı maxtermdir. Doğrusu dekoderin 1, 5 ve 6 numaralı çıkışlarının AND'lenmesidir. Yazılan çarpım ifadesinin kendisi doğrudur (python ile kontrol edildi).

## 5. Küçük dekoderlerden büyük dekoder

Slaytta 2x4 dekoderlerle 4x16 dekoder kurulur. 4x16 dekoderin $D, C, B, A$ girişleri, aktif 1 enable'ı ve 0'dan 15'e çıkışları vardır. Yapı iki katlı (kaskat) bağlıdır; birinci kattaki dekoderin çıkışları ikinci kattaki dört dekoderin enable uçlarını sürer. Her ikisi de aktif 1 çıkışlı ve aktif 1 enable'lıdır.

Hangi girişin hangi anlamda olduğu şöyle bulunur:

- Birinci kattaki girişler değişince bir numaralı dekoder yerine iki, üç ya da dört numaralı dekoder seçilir; örneğin çıkış $Y_0$'dan $Y_4$'e atlar. Bu dört basamaklık kayma, bu uçların en anlamlı uçlar ($D$ ve $C$) olduğunu gösterir. İçlerinde $w_1$ daha anlamlı olduğu için $w_1 = D$, $w_0 = C$'dir.
- İkinci kattaki dekoderlerin girişleri ortaktır. Bu girişlerdeki bir birimlik artış çıkışı yalnız bir kaydırır: $0 \to 1$, $4 \to 5$, $8 \to 9$, $12 \to 13$. Bu uçlar düşük anlamlı $B$ ve $A$'dır; yine $w_1 = B$, $w_0 = A$'dır.

Böylece $Y_0$'dan $Y_{15}$'e sıralanan çıkışlar 4x16 dekoderin 0'dan 15'e çıkışlarına birebir karşılık gelir.

## 6. DEMUX

MUX çok sayıda girişten birini seçip çıkışa aktarır; DEMUX bunun tam tersini yapar. Tek bir kaynaktan gelen değeri $n$ çıkıştan birine aktarır. $n$ çıkış için $\log_2 n$ seçim ucu gerekir; başka bir deyişle $n$ seçim ucu $2^n$ çıkışı seçebilir.

1x4 DEMUX'un bir girişi ($G$), 0'dan 3'e dört çıkışı ve $B$, $A$ adlı iki seçim ucu vardır (ekrandan, 00:40:00). $BA = 00$ iken $G$ 0 numaralı çıkışta, $01$ iken 1 numaralı çıkışta, $10$ iken 2 numaralı, $11$ iken 3 numaralı çıkışta görülür. Seçilmeyen çıkışlar 0'dır.

$F_0$ sütununda 0'dan farklı olabilecek tek değer 0 numaralı satırdadır; diğerleri her zaman 0 olduğu için fonksiyon tek bir terimdir:

$$F_0 = \bar B \bar A G, \quad F_1 = \bar B A G, \quad F_2 = B \bar A G, \quad F_3 = B A G$$

Bu ifadeler DEMUX'un iç yapısını doğrudan verir.

## 7. Enkoder ve öncelik enkoderi

### 7.1 Enkoder

Dekoderde girişe ikili bir sayı verilir, o sayıya karşılık gelen çıkış aktif olur. Enkoder bunun tersini yapar: $n$ çıkışı ve $2^n$ girişi vardır. Girişlerden yalnız birine 1 verilebilir; bu bir kısıttır. Hangi girişe 1 verildiyse o girişin numarasının ikili karşılığı çıkışta üretilir. Hiçbir girişte 1 yoksa bu özel bir durumdur ve ayrıca ele alınmalıdır.

### 7.2 4'e 2 enkoderin iç yapısı

4 girişli ($g_0, g_1, g_2, g_3$), 2 çıkışlı ($B, A$) enkoderin tanımlı satırları şunlardır (ekrandan, 00:45:00):

| $g_0$ | $g_1$ | $g_2$ | $g_3$ | $B$ | $A$ |
|---|---|---|---|---|---|
| 1 | 0 | 0 | 0 | 0 | 0 |
| 0 | 1 | 0 | 0 | 0 | 1 |
| 0 | 0 | 1 | 0 | 1 | 0 |
| 0 | 0 | 0 | 1 | 1 | 1 |

4 giriş olduğu için normalde 16 satır olmalıdır, ama yalnız 4'ü biliniyor. Kalan 12 satır don't care'dir. $B$ için 4 değişkenli Karnaugh haritası ($g_0 g_1$ sütunlarda, $g_2 g_3$ satırlarda) kurulur: $1000$ ve $0100$ hücreleri 0, $0010$ ve $0001$ hücreleri 1'dir. Don't care'ler 1 kabul edilerek iki tane 8'li grup alınır ve $B = g_3 + g_2$ bulunur. Aynı yolla $A$ için $A = g_3 + g_1$ bulunur (ekrandan, 00:50:00). Sohbetten gelen cevap da bu sonuçla aynıdır.

Sonuç anlamlıdır: daha anlamlı çıkış $B$'de 2 ve 3 numaralı girişlerin toplamı, düşük anlamlı çıkış $A$'da 1 ve 3 numaralı girişlerin toplamı vardır. $g_0$ çıkışlarda hiçbir şeyi değiştirmez, bu yüzden devrede yer almaz. Don't care'lerden işaretlenenler 1 kabul edilmiştir; diğer girişlerin gelmeyeceği varsayıldığı için indirgenmiş bir fonksiyon elde edilir.

### 7.3 Öncelik enkoderi

Öncelik enkoderi (priority encoder) de bir enkoderdir: $2^n$ girişi, $n$ çıkışı ve ek olarak bir valid çıkışı vardır. Sıradan enkoderde birden fazla girişin 1 olmasına izin verilmez; bu kabul edilen çalışma uzayının dışındadır. Öncelik enkoderinde ise birden fazla giriş 1 olabilir ve en anlamlı 1'in numarası ikili olarak kodlanır. 4 girişli örnekte:

- $w_3 = 1$ ise diğer girişlere bakılmadan çıkış $11$ (yani 3), valid = 1.
- $w_3 = 0$, $w_2 = 1$ ise çıkış $10$, valid = 1.
- $w_3 = w_2 = 0$, $w_1 = 1$ ise çıkış $01$, valid = 1.
- Yalnız $w_0 = 1$ ise çıkış $00$, valid = 1.
- Hiçbir girişte 1 yoksa valid = 0 olur ve çıkışların değeri önemsizdir.

Öncelik enkoderi daha çok kesme önceliklendirmede kullanılır: kesme kaynakları baştan belirlenen önceliğe göre girişlere anlam sırasıyla bağlanır ve hangi kesmenin yürütüleceği bu şekilde belirlenir.

## 8. Yarım ve tam toplayıcı

### 8.1 Sezgi

Ondalık iki çok basamaklı sayıyı topladığımızı düşünelim, örneğin $1297 + 3563$ (ekrandan, 01:05:00). En düşük basamakta yalnız iki girdi vardır; bir toplam ve bir elde oluşur. Elde bir sonraki basamağa taşınır. Sonraki basamaklarda üç girdi vardır: iki toplanan ve önceki basamaktan gelen elde. Birinci duruma yarım toplayıcı, ikinci duruma tam toplayıcı karşılık gelir.

- Yarım toplayıcının (half adder) $A$ ve $B$ girişleri, sum ($S$) ve carry ($C$) çıkışları vardır. Fonksiyonel blok olarak $(C S)_2 = A + B$'dir.
- Tam toplayıcının (full adder) $A$, $B$ ve $C_{in}$ girişleri, $S$ ve $C_{out}$ çıkışları vardır. $(C_{out} S)_2 = A + B + C_{in}$'dir.

### 8.2 Yarım toplayıcı

| $A$ | $B$ | $C$ | $S$ |
|---|---|---|---|
| 0 | 0 | 0 | 0 |
| 0 | 1 | 0 | 1 |
| 1 | 0 | 0 | 1 |
| 1 | 1 | 1 | 0 |

Tablodan $C = AB$ çıkar. $S$ girişler farklıyken 1, aynıyken 0'dır; bu XOR kapısıdır: $S = A \oplus B$. Devrede bir AND ve bir XOR kapısı vardır (ekrandan, 01:15:00).

### 8.3 Tam toplayıcı

| $A$ | $B$ | $C_{in}$ | $C_{out}$ | $S$ |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 |
| 0 | 0 | 1 | 0 | 1 |
| 0 | 1 | 0 | 0 | 1 |
| 0 | 1 | 1 | 1 | 0 |
| 1 | 0 | 0 | 0 | 1 |
| 1 | 0 | 1 | 1 | 0 |
| 1 | 1 | 0 | 1 | 0 |
| 1 | 1 | 1 | 1 | 1 |

$S$ için Karnaugh haritası kurulduğunda 1'ler dama tahtası gibi dağılır: $0, 1, 1, 0$ ve $1, 0, 0, 1$. Bu desen, değişkenlerin XOR ile bağlı olduğunu gösterir: $S = A \oplus B \oplus C_{in}$. Bu durumda Karnaugh haritası sadeleştirmede pek işe yaramaz; aynı sonuca terimler tek tek yazılıp ortak paranteze alınarak da ulaşılır. Bunun için $A \oplus B = \bar A B + A \bar B$, XNOR için $\bar A \bar B + AB$ ve XOR'un değilinin XNOR olduğu bilgisi kullanılır.

$C_{out}$ için mintermler üç tane ikili grupla alınabilir. Ancak ortak kapı kullanımı aranır. Örneğin $C_{in} = 1$ satırındaki iki 1 ayrı bırakılıp $B$ parantezine alınırsa:

$$C_{out} = A\,C_{in} + \bar A B C_{in} + A B \bar C_{in} = A\,C_{in} + B(\bar A C_{in} + A \bar C_{in}) = A\,C_{in} + B(A \oplus C_{in})$$

Gruplar farklı seçilirse aynı yolla şu da bulunur (ekrandan, 01:15:00):

$$C_{out} = AB + \bar A B C_{in} + A \bar B C_{in} = AB + C_{in}(A \oplus B)$$

Bu ikinci biçimde $A \oplus B$ hem $S = (A \oplus B) \oplus C_{in}$ hem de $C_{out}$ için ortak kapıdır. Devre şöyle kurulur: $A$ ve $B$ XOR'a girer; bu çıkış bir kez daha $C_{in}$ ile XOR'lanarak $S$ olur, bir kez de $C_{in}$ ile AND'lenir. $A$ ile $B$'nin AND'i de alınır ve iki AND çıkışı OR'lanarak $C_{out}$ elde edilir.

### 8.4 İki yarım toplayıcıyla tam toplayıcı

Bu devrede bir XOR-AND çifti iki kez tekrarlanır; her biri bir yarım toplayıcıdır. Birinci yarım toplayıcının girişlerine $A$ ve $B$ bağlanır. Onun sum çıkışı ikinci yarım toplayıcının bir girişine, $C_{in}$ diğer girişine bağlanır. İkinci yarım toplayıcının sum çıkışı tam toplayıcının $S$ çıkışıdır. İki yarım toplayıcının carry çıkışları bir OR kapısına bağlanır ve OR çıkışı $C_{out}$ olur. Böylece tam toplayıcı iki yarım toplayıcı ve bir OR kapısıyla gerçeklenir.

Bu bölümde izlenen yol şudur: yarım toplayıcıyı lojik kapılarla tanımlamak, tam toplayıcıyı ortak kapı kullanımını gözeterek lojik kapılarla tanımlamak ve sonra küçük yarım toplayıcı bloklarından bir tam toplayıcı kurmak.

## 9. Çok bitli bloklar: n bitlik MUX ve n bitlik toplayıcı

Lojik devreler dersinden farklı olarak bu derste tekil değişkenler yerine bus yapıları kullanılacak: 8 ya da 16 bitlik, birlikte anlam taşıyan değerler uygun lojik bloklara sokulup uygun çıktılar elde edilecek. Bu yüzden tek bitlik kombinasyonel blokların $n$ bitlik genel sürümleri tanımlanır.

### 9.1 Bus gösterimi ve n bitlik MUX

Bir hattın üzerinde eğik bir çizgi ve yanında bir sayı varsa, bu hat o sayı kadar telden oluşan bir bustır; genellikle kalın çizgiyle çizilir. Örneğin $W_0, W_1, W_2, W_3$ girişlerinin her biri 8 bitlik bir bus ise MUX'un çıkışı da 8 bitliktir, çünkü girişlerden biri seçilip çıkışa aktarılır. Seçim uçları ise yine birer bitliktir, çünkü dört değerden biri seçilmektedir.

Bu yapı sekiz tane 1 bitlik 4'e 1 MUX ile kurulur. Seçim uçları ortaktır. Her girişin en düşük anlamlı bitleri birinci MUX'a, 1 numaralı bitleri ikinci MUX'a, ..., 7 numaralı bitleri sekizinci MUX'a bağlanır. Seçim uçları ortak olduğu için bütün MUX'lar aynı girişten (ya $W_0$, ya $W_1$, ya $W_2$, ya $W_3$) seçer ve çıkışın ilgili biti elde edilir.

### 9.2 n bitlik işaretsiz toplayıcı

$n$ bitlik toplayıcının $n$ bitlik $X$ ve $Y$ girişleri, 1 bitlik $C_{in}$ girişi, $n$ bitlik $S$ çıkışı ve 1 bitlik $C_{out}$ çıkışı vardır. Fonksiyonu tam toplayıcıdakine benzer:

$$(C_{out}\,S)_2 = X + Y + C_{in}$$

Burada sol taraf $n+1$ bitlik bir ikili sayıdır.

İç yapısı $n$ tane tam toplayıcıdan oluşur (ekrandan, 01:30:00). $FA_0$'ın $C_{in}$'ine bloğun dışarıdan gelen $C_{in}$'i, $A$ ve $B$ girişlerine $X_0$ ve $Y_0$ bağlanır; çıktısı $S_0$'dır. Bu basamakta oluşan elde bir sonraki tam toplayıcıya aktarılır; yani her tam toplayıcının $C_{out}$'u bir sonrakinin $C_{in}$'ine bağlanır. Yalnız $FA_0$'a dışarıdan elde girer, diğerlerinin eldesi içeride üretilir. Sondaki $FA_{n-1}$'in eldesi bloğun $C_{out}$'udur.

### 9.3 n bitlik toplayıcılardan 2n bitlik toplayıcı

**Örnek:** $n$ bitlik toplayıcılar kullanarak $2n$ bitlik toplayıcı oluşturun (ekrandan, 01:30:00).

İki tane $n$ bitlik blok kullanılır. Düşük anlamlı bloğun $X$ girişine $X_0 \ldots X_{n-1}$, $Y$ girişine $Y_0 \ldots Y_{n-1}$ bağlanır; $C_{in}$'i $2n$ bitlik toplayıcının $C_{in}$'idir ve toplam çıkışı $S_0 \ldots S_{n-1}$'dir. Bu bloğun $C_{out}$'u yüksek anlamlı bloğun $C_{in}$'ine bağlanır. Yüksek anlamlı bloğun girişlerine $X_n \ldots X_{2n-1}$ ve $Y_n \ldots Y_{2n-1}$ bağlanır; toplam çıkışı $S_n \ldots S_{2n-1}$, $C_{out}$'u da $2n$ bitlik toplayıcının $C_{out}$'udur. $3n$ bit için bir blok daha aynı şekilde zincire eklenir.

### 9.4 Ripple carry toplayıcının sorunu

Tek bitlik tam toplayıcılar zincirlenerek kurulan bu $n$ bitlik toplayıcıya ripple carry adder denir. Bütün girişler aynı anda uygulansa bile en düşük anlamlı basamak çıkışını hızlı üretir, en yüksek anlamlı bitin doğru değeri ise gecikir, çünkü elde basamaktan basamağa taşınarak gelir. Doğru çıkış alınana kadar arada bazı hatalı çıkışlar görülebilir. Bu yüzden ripple carry yerine look-ahead toplayıcılar kullanılır; bunlarda durum doğruluk tablosu üzerinden doğrudan bir lojik fonksiyon olarak yazılır.

## 10. Toplayıcı-çıkarıcı devresi

**Örnek:** $n$ bitlik bir toplayıcı kullanarak toplama-çıkarma devresi yapın. Toplama işaretsiz sayılarla, çıkarma ikiye tümleyen aritmetiğiyle yapılsın.

Yapılacak işlemler $n$ bitlik $A$ ve $B$ sayıları için $A + B$ ve $A - B$'dir. İkiye tümleyen aritmetiğinde $A - B = A + (-B)$'dir.

**Soru (hocadan):** Bir sayının eksisi, yani ikiye tümleyeni neye eşittir?

**Cevap:** Bire tümleyeni artı bir: $-B = \bar B + 1$.

Toplayıcının fonksiyonu $(C_{out} S)_2 = X + Y + C_{in}$ olduğundan çıkarmada üç terim vardır: $A$ $X$'e, $\bar B$ $Y$'ye bağlanır ve $C_{in}$'e 1 verilir. Toplamada $A$ $X$'e, $B$ $Y$'ye bağlanır ve $C_{in}$'e 0 verilir. Demek ki $C_{in}$ 0 iken $B$'yi olduğu gibi, 1 iken $\bar B$ olarak geçiren bir fonksiyon gerekir.

Bu XOR fonksiyonudur. XOR'un doğruluk tablosunda girişlerden biri kontrol olarak düşünülürse: $A \oplus 0 = A$ (çıkış diğer girişin aynısı), $A \oplus 1 = \bar A$ (çıkış diğer girişin değili).

Bu yüzden yapılacak işlemi belirleyen bir kontrol işareti $S$ tanımlanır (ekrandan, 01:40:00):

- $S = 0$: toplama, $S = 1$: çıkarma.
- $C_{in} = S$.
- $X = A$.
- $Y_i = B_i \oplus S$ (her bit için bir XOR kapısı).

$S = 0$ seçildiğinde $C_{in} = 0$ olur ve XOR'ların çıkışında $B_0 \ldots B_{n-1}$ görülür; yapılan işlem $A + B + 0$'dır. $S = 1$ seçildiğinde $C_{in} = 1$ olur ve XOR'ların çıkışında $\bar B_0 \ldots \bar B_{n-1}$ görülür; yapılan işlem $A + \bar B + 1 = A - B$'dir. Böylece bir $n$ bitlik toplayıcı, XOR kapıları ve tek bir kontrol işaretiyle hem toplama hem çıkarma yapılır.

## 11. Karşılaştırıcı

Karşılaştırıcı (comparator) entegresinin iki tane $n$ bitlik girişi vardır. Büyüklük, büyük-eşit, küçük, küçük-eşit ve eşitlik karşılaştırmalarından birini yapar; koşul sağlanıyorsa 1, sağlanmıyorsa 0 üretir.

### 11.1 4 bitlik eşitlik karşılaştırıcısı

4 bitlik $A$ ve $B$ sayıları için $A = B$ ise $F = 1$, değilse $F = 0$ olsun. Doğrudan doğruluk tablosu kurulsaydı $A_3 A_2 A_1 A_0$ ve $B_3 B_2 B_1 B_0$ için $2^8$ satır incelemek gerekirdi. Bunun yerine lojik bir mantık yürütülür: en yüksek anlamlı bitler karşılaştırılır ve eşit değillerse çıkış hemen 0 olur. Yani asıl problem 1 bitlik bir eşitlik karşılaştırıcısı yapmaktır.

1 bitlik karşılaştırıcının tablosunda $A = B$ olan satırlarda çıkış 1, farklı olanlarda 0'dır; bu XNOR'dur. Farklılığı ise XOR belirler. 4 bitlik devrede her bit çifti bir XOR kapısına girer ve dört XOR çıkışı bir NOR kapısına verilir (ekrandan, 01:45:00). Örneğin $B_3 \neq A_3$ ise o XOR'un çıkışı 1 olur, NOR'un girişine 1 gelir ve diğerlerine bakılmadan çıkış 0 olur. Bütün basamaklar eşitse bütün XOR çıkışları 0'dır, OR sonucu 0 ve NOR sonucu 1'dir. Yani çıkışta 1 görmek için bütün basamakların eşit olması gerekir.

> **Hocanın vurgusu:** Zorunlu olmayan bir alıştırma olarak $A > B$ işlemini öncelik enkoderleri ve lojik kapılar kullanarak gerçeklemeye çalışın.

## 12. Buffer ve tri-state buffer

Bir tasarımda çok uzun yollar olabilir. Tel boyu uzadıkça direnci artar ve sağlanan gerilim tel boyunca giderek düşer. Belirli bir mesafeden sonra lojik 0 ve lojik 1 olarak algılanan seviyeler belirsizlik bölgesine düşebilir. Bunu önlemek için buffer (tampon) kullanılır. Şematik gösterimi tek bir üçgendir; bir girişi ve bir çıkışı vardır ve lojik seviyeyi tekrarlar. Hoca bunu, bir ADSL hattında santralden eve kadar sinyalin aradaki dağıtım kutularında tekrarlanmasına benzetir.

Tri-state buffer ise giriş ile çıkışı arasındaki bağlantıyı bir kontrol ucuyla açıp kapatabildiğimiz yapıdır. Enable ucu aktif 1 olarak bağlıysa $e = 0$ iken $x$ ile $f$ arasındaki bağlantı kesilir, $e = 1$ iken $x$ $f$'ye aktarılır; bir anahtar gibi düşünülebilir (ekrandan, 01:50:00):

| $e$ | $x$ | $f$ |
|---|---|---|
| 0 | 0 | $Z$ |
| 0 | 1 | $Z$ |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

Buradaki $Z$ yüksek empedans demektir. Fiziksel bir anahtar açılıp kapanmaz; olay elektronik seviyededir. DC analizde direnç neyse, AC analizde empedans odur, yani akıma karşı gösterilen dirençtir. Yüksek empedans, direncin pratikte sonsuz olması ve iki yol arasında akım akmamasıdır; devre açılmış gibi etki yapar. $n$ adet tri-state buffer ile $n$ bitlik sürümü yapılabilir.

Tri-state buffer'ın enable ve çıkış uçlarının aktif 1 ya da aktif 0 olduğu farklı sürümleri vardır. Örneğin aktif 0 enable'lı sürümde $e = 1$ iken çıkış yüksek empedans, $e = 0$ iken $x$ çıkışa geçer.

## 13. Ardışıl devreler: latch ve flip-flop

### 13.1 Ardışıl devrenin yapısı

Buraya kadar temel lojik kavramlar, kombinasyonel devreler, bunların $n$ bitlik genel halleri ve aritmetik bloklar görüldü. Bundan sonra hafızalı devreler, yani ardışıl (sequential) devreler incelenir. Ardışıl devrenin en temel yapısı, kombinasyonel lojik devreye bir geri besleme (feedback) eklenmesidir: bir çıktı aynı kattaki kapıların bir girdisi olur.

Ardışıl devrede bir kombinasyonel lojik blok ve hafıza elemanları vardır. Devrenin kodlaması gereken durum sayısını ikili sistemde kodlayabilecek bit sayısı, hafıza elemanı sayısını belirler. Kullanılan hafıza elemanlarıyla kodlanabilen durumlardan daha azı kullanılıyorsa boşta kalan durumlar don't care olarak ele alınabilir.

### 13.2 Latch ile flip-flop farkı

İki tip hafıza elemanı vardır: latch ve flip-flop.

- Latch'te bir enable ucu vardır. Enable aktif olduğu sürece giriş değiştiği anda çıkış da değişir. Enable pasif olunca girişteki son değer saklanır; giriş ne kadar değişirse değişsin çıkış değişmez.
- Flip-flop kenar tetiklemelidir: yükselen ya da düşen kenarda tetiklenir. İki kenar arasında giriş ne kadar değişirse değişsin çıkış değişmez; yükselen kenarlı bir flip-flop tam o kenardaki giriş değerini hafızasına alır.

Latch'e kenar tetikleme katı eklendiğinde flip-flop elde edilir.

### 13.3 SR latch ve D latch

Slayttaki SR latch'te çapraz bağlı kapılarda bir kapının girişi diğerinin eşanlı çıkışıdır; hafıza bu geri beslemeyle oluşur. Bir yasaklı durum vardır ve yarış durumuna (race condition) yol açar: girişlere bu değerler verildiğinde çıkış sürekli değişir, kararlı değildir. Diğer üç durum kararlıdır: durumu koruma, saklanan değeri 0'a resetleme ve 1'e setleme. Clock ile işaretlenen uç burada seviye ile çalışan bir enable gibidir: entegre seçiliyken $00$ durumu değiştirmez, $01$ sıfırlar, $10$ birler.

Kontrol uçları ortaklanıp birine kontrol değerinin kendisi, diğerine değili verilirse D latch elde edilir. Entegre seçiliyse girişteki değer neyse çıkışta aynı değer üretilir.

### 13.4 D latch ile D flip-flop zamanlama farkı

Slaytta D latch ve yükselen kenarlı D flip-flop için aynı $D$ ve $CLK$ dalga biçimleri karşılaştırılır (ekrandan, 02:10:00). Yükselen kenarlı flip-flopun gösteriminde clock girişinin önünde bir üçgen vardır; düşen kenarlı olsaydı üçgenin önünde ayrıca küçük bir halka olurdu.

- Latch: clock 1'e çıktığı andan 0'a düştüğü ana kadar $D$'deki değer aynen çıkışa aktarılır ("clock yüksekken latch saydamdır"). Bu aralıkta çıkış $D$ ile clock'un AND'i gibi davranır.
- Flip-flop: clock'un yükselen kenarında $D$'deki değer (lojik 1), iç kapıların gecikmesi kadar sonra çıkışa aktarılır. Bir sonraki yükselen kenara kadar çıkış değişmez ("D'yi yükselen kenarda örnekler").

## 14. Asenkron ve senkron preset/clear

Asenkron, clock işaretini beklemeden değer değişir değişmez sonuç üretmek demektir. D flip-flop entegrelerinde asenkron preset (set) ve clear uçları vardır: preset çıkışı 1 yapar, clear 0 yapar ve ikisi de clock'un yükselen kenarını beklemeden etki eder. Bu uçlar aktif 0'dır; entegrenin normal çalışması için ikisinin de 1'de olması gerekir. Preset ve clear 1 iken flip-flop yükselen kenarda $D$'yi çıkışa aktarır. Herhangi biri 0'a çekilirse onun işlevi devreye girer.

**Soru (hocadan):** Lojik devreler dersinde deney olarak ardışıl devre, örneğin sayıcı tasarımı yaptınız mı?

**Cevap (bir öğrenci):** JK flip-floplarla yapıldı.

Hoca bu örnek üzerinden kullanımı hatırlatır: sayıcının belirli bir değerden saymaya başlaması için bütün flip-flopların preset uçları birleştirilir, clear uçları da birleştirilir. İkisi başta 0'a alınır, sonra istenen işlev (örneğin sıfırlama) 0'da bırakılıp diğeri 1'e çekilir. Böylece içerideki değer sıfırlanır ya da birlenir. Ardından 0'da kalan uç da 1'e çekilir ve devre bu başlangıç değerinden çalışmaya başlar.

Clear ucu senkron da çalışabilir; bunun için clear girişle birleştirilir. Senkron clear yalnız clock'un yükselen kenarında etki eder. Asenkron clear ise 0'a düşürüldüğü anda $Q$'yu 0'a çeker, yükselen kenarı beklemez.

## 15. Ardışıl devre analizi ve tasarımı

### 15.1 Analiz ve tasarımın akışı

- Ardışıl devre analizi: elimizde bir devre vardır, bu devrenin durum geçiş diyagramı elde edilmeye çalışılır. Nihai hedef devrenin ne iş yaptığını sözel olarak söylemektir, ama bu her zaman mümkün olmayabilir; durum geçiş diyagramı kabaca yeterli olabilir.
- Ardışıl devre tasarımı: sözel bir problem tanımı vardır. Önce bir durum diyagramı oluşturulur, sonra bu diyagramı gerçekleyen ardışıl devre tasarlanır.

Bu süreçte flip-floplarla ilgili iki tablo gerekir:

- Tanım bağıntısı: girişlere verilen değerlere karşılık çıkışın nasıl değiştiği. Daha çok analizde kullanılır.
- Ters tanım bağıntısı: önceki durumdan ($q$) şimdiki duruma ($Q$) geçmek için girişlere ne verilmesi gerektiği. Tasarımda kullanılır, çünkü durum diyagramından durum geçişleri bellidir. Toplam $n$ durum varsa $\log_2 n$ flip-flop gerekir ve her flip-flop için istenen geçişi sağlayan giriş değerleri bulunur.

### 15.2 D, T ve JK flip-flopların tanım bağıntıları

Burada $Q$ şimdiki (sonraki) durum, küçük $q$ önceki durumdur (ekrandan, 02:25:00).

| $CLK$ | $D$ | $Q$ |
|---|---|---|
| yükselen kenar | 0 | 0 |
| yükselen kenar | 1 | 1 |
| diğer | X | $q$ |

| $CLK$ | $T$ | $Q$ |
|---|---|---|
| yükselen kenar | 0 | $q$ |
| yükselen kenar | 1 | $\bar q$ |
| diğer | X | $q$ |

| $CLK$ | $J\,K$ | $Q$ |
|---|---|---|
| yükselen kenar | 0 0 | $q$ |
| yükselen kenar | 0 1 | 0 |
| yükselen kenar | 1 0 | 1 |
| yükselen kenar | 1 1 | $\bar q$ |
| diğer | X X | $q$ |

> **Ders sonrası not:** Hoca JK'nın clock ile birleşik tablosunu sözlü anlatırken bir yerde "yükselen kenarda 1, 1 varsa durumunu koruyor" dedi; tahtadaki tabloya ve hemen önceki anlatıma göre durumu koruyan giriş $00$'dır, $11$ ise $\bar q$ üretir.

### 15.3 Ters tanım bağıntıları

Tek bir flip-flop için önceki ve sonraki durumun dört birleşimi vardır: $0 \to 0$, $0 \to 1$, $1 \to 0$, $1 \to 1$.

- **D flip-flop:** sonraki durum doğrudan $D$ ile belirlenir; önceki durumun hiçbir katkısı yoktur. Bu yüzden $D = Q$: $0 \to 0$ ve $1 \to 0$ için $D = 0$, $0 \to 1$ ve $1 \to 1$ için $D = 1$.
- **T flip-flop:** durumu korumak için $T = 0$, değiştirmek için $T = 1$ verilir. $0 \to 0$: 0, $0 \to 1$: 1, $1 \to 0$: 1, $1 \to 1$: 0.

**Soru (hocadan):** Önceki durum 0, sonraki durum da 0 olsun, yani durum korunmak istensin. T ucuna ne verilmelidir?

**Cevap:** 0. T'ye 0 verilince clock'un yükselen kenarında durum korunur.

- **JK flip-flop:** en karmaşık ters tablo budur, çünkü her geçiş iki farklı giriş birleşimiyle sağlanabilir (ekrandan, 02:30:00).
  - $0 \to 0$: durumu korumak ($JK = 00$) ya da sıfırlamak ($JK = 01$) ile olur. Ortak ifade: $J = 0$, $K = X$.
  - $0 \to 1$: değil almak ($11$) ya da birlemek ($10$) ile olur. Ortak ifade: $J = 1$, $K = X$.
  - $1 \to 0$: değil almak ($11$) ya da sıfırlamak ($01$) ile olur. Ortak ifade: $J = X$, $K = 1$.
  - $1 \to 1$: durumu korumak ($00$) ya da birlemek ($10$) ile olur. Ortak ifade: $J = X$, $K = 0$.

| $q$ | $Q$ | $D$ | $T$ | $J$ | $K$ |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | X |
| 0 | 1 | 1 | 1 | 1 | X |
| 1 | 0 | 0 | 1 | X | 1 |
| 1 | 1 | 1 | 0 | X | 0 |

### 15.4 Senkron ve asenkron ardışıl devre

- Senkron ardışıl devrede kullanılan bütün hafıza elemanları ortak bir clock işaretine sahiptir; hepsi aynı anda (örneğin hepsi yükselen kenarda) durum değiştirir (ekrandan, 02:30:00).
- Asenkron ardışıl devrede hafıza elemanlarının clock işaretleri farklı kaynaklardan gelebilir. En bilinen örneği ripple counter'dır.

### 15.5 Moore ve Mealy makineleri

- Çıkış yalnız durumlara bağlı yazılabiliyorsa Moore makinesidir. Senkron bir devrede çıkış ancak durum değişiminde, yani clock'un yükselen kenarlarında değişebilir. Durum diyagramında daire içine durum kodu ve o durumun çıkışı yazılır.
- Çıkış hem girişlere hem durumlara bağlıysa Mealy makinesidir. Çıkış durum değişiminde değişebildiği gibi, yükselen kenar dışında giriş değiştiğinde de değişebilir. Diyagramda çıkış, geçiş okunun üzerinde girişle birlikte yazılır.

### 15.6 Analiz örneği

Hoca rastgele bir devre çizer; devrenin anlamlı bir iş yapması gerekmez (ekrandan, 02:35:00). Bir giriş ($x$), bir çıkış ($y$) ve iki D flip-flop vardır, clock'lar ortaktır:

- Birinci flip-flop: $D_1 = x$.
- İkinci flip-flop: $D_2 = q_1$ (birinci flip-flobun çıkışı).
- Çıkış: $y = q_1 + \bar q_2$ (OR kapısı).

Devrede hafıza elemanları ve kombinasyonel lojik vardır ve clock işaretleri ortaktır; bu yüzden bu bir senkron ardışıl devre analizidir. Sistemin girişleri, dışarıdan gelen $x$ ve flip-flopların önceki durumları $q_1, q_2$'dir. Olası bütün girişler için sonraki durumlar $Q_1, Q_2$ ve çıkış $y$ yazılırsa durum diyagramı elde edilir. D flip-flopta sonraki durum doğrudan girişe eşit olduğu için $Q_1 = x$ ve $Q_2 = q_1$'dir. $y$ yalnız durumlara bağlı olduğundan devre bir Moore makinesidir.

| $x$ | $q_1$ | $q_2$ | $Q_1$ | $Q_2$ | $y$ |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 1 |
| 0 | 0 | 1 | 0 | 0 | 0 |
| 0 | 1 | 0 | 0 | 1 | 1 |
| 0 | 1 | 1 | 0 | 1 | 1 |
| 1 | 0 | 0 | 1 | 0 | 1 |
| 1 | 0 | 1 | 1 | 0 | 0 |
| 1 | 1 | 0 | 1 | 1 | 1 |
| 1 | 1 | 1 | 1 | 1 | 1 |

Durum diyagramında dört durum vardır; her dairede durum kodu ve çıkış yazılır: $00/1$, $01/0$, $10/1$, $11/1$ (ekrandan, 02:40:00). Çıkış, sonraki durum sütunlarından değil, şimdiki durumdan okunur. Geçişler:

```text
x = 0:  00 -> 00   01 -> 00   10 -> 01   11 -> 01
x = 1:  00 -> 10   01 -> 10   10 -> 11   11 -> 11
```

Derste $11$ durumundan $x = 0$ ile gidilen yer önce yanlış çizildi; bir öğrencinin uyarısıyla $01$ olarak düzeltildi. Bu devrenin sözel bir karşılığı olmayabilir, ama analiz bu şekilde yapılır.

### 15.7 Tasarım örneği: T flip-flop ile D flip-flop

**Soru:** T flip-flop kullanarak D flip-flop gerçekleyin (ekrandan, 02:45:00).

D flip-flop $D = 0$ için $Q = 0$, $D = 1$ için $Q = 1$ üretir. T flip-flop $T = 0$ için durumunu korur, $T = 1$ için değilini alır. İçeride tek bir T flip-flop olacak; dışarıdan bir $D$ girişi gelecek ve T ucuna bağlanacak fonksiyon, $D$ ile hafıza elemanının o anki durumu $q$ cinsinden bulunacak: $T = f(D, q)$.

Önce D flip-flobun davranışına göre her $(q, D)$ için sonraki durum $Q$ yazılır ($Q = D$). Sonra T'nin ters tanım tablosundan bu $q \to Q$ geçişini sağlayan $T$ değeri okunur:

| $q$ | $D$ | $Q$ | $T$ |
|---|---|---|---|
| 0 | 0 | 0 | 0 |
| 0 | 1 | 1 | 1 |
| 1 | 0 | 0 | 1 |
| 1 | 1 | 1 | 0 |

$q$ ile $D$ farklıyken $T = 1$, aynıyken $T = 0$'dır; yani $T = q \oplus D$. Devrede dışarıdan gelen $D$ ile T flip-flobun $Q$ çıkışı bir XOR kapısına girer, XOR çıkışı $T$ ucuna bağlanır; clock dışarıdaki clock işaretine bağlıdır ve devrenin çıkışı T flip-flobun $Q$ çıkışıdır.

Hoca dört durumu tek tek dener:

- $q = 0$, $D = 0$: XOR çıkışı 0, durum korunur, $Q = 0 = D$.
- $q = 0$, $D = 1$: XOR çıkışı 1, durum değişir, $Q = 1 = D$.
- $q = 1$, $D = 0$: XOR çıkışı 1, durum değişir, $Q = 0 = D$.
- $q = 1$, $D = 1$: XOR çıkışı 0, durum korunur, $Q = 1 = D$.

Her durumda $D$'ye ne verildiyse yükselen kenardan sonra $Q$'da o görülür. Bu, bir flip-flobun başka bir flip-flop ile nasıl gerçekleneceğine dair temel bir tasarım örneğidir (dört durum python ile kontrol edildi).

## Örnek Sorular

**1. (ekrandan, 00:30:00)** Doğruluk tablosu $xyz = 000, 001, \ldots, 111$ için $F = 1, 0, 1, 1, 1, 0, 0, 1$ olan lojik fonksiyonu 3x8 dekoder kullanarak gerçekleyiniz.

> **Çözüm (derste verildi):** Aktif 1 çıkışlı dekoderde enable 1'e, $x, y, z$ sırasıyla $C, B, A$'ya bağlanır ve 0, 2, 3, 4, 7 numaralı çıkışlar OR'lanır: $F = \bar x \bar y \bar z + \bar x y \bar z + \bar x y z + x \bar y \bar z + xyz$. Aktif 0 çıkışlı, aktif 0 enable'lı dekoderde enable 0'a bağlanır ve yanlış maxtermlere karşılık gelen çıkışlar AND'lenir: $F = (x+y+\bar z)(\bar x+y+\bar z)(\bar x+\bar y+z)$. Bu maxtermler 1, 5 ve 6 numaralı çıkışlardır (derste 1, 5, 7 diye etiketlendi; bkz. Bölüm 4.3'teki ders sonrası not).

**2. (derste sözlü, 00:15:41)** 3x8 dekoderin iç yapısını oluştururken kaç farklı fonksiyon tanımlanmalıdır?

> **Çözüm (derste verildi):** Çıkış sayısı kadar, yani 8 fonksiyon: $F_0, \ldots, F_7$, her biri $C, B, A, E$'ye bağlı.

**3. (derste sözlü, 00:17:31)** Aktif 0 çıkışlı dekoderde $F_0$ sütununda yalnız $000$ satırında 0 vardır. Bu fonksiyonu minterm mi, maxterm cinsinden mi yazmak anlamlıdır?

> **Çözüm (derste verildi):** Maxterm cinsinden; fonksiyon tek bir yanlış maxtermdir: $F_0 = C + B + A$. Aktif 0 enable eklenince $F_0 = C + B + A + E$ olur.

**4. (ekrandan, 00:45:00)** 4'e 2 enkoderin çıkışlarını $g_0, g_1, g_2, g_3$ cinsinden yazınız.

> **Çözüm (derste verildi):** Tanımsız 12 satır don't care alınarak Karnaugh haritasından $B = g_3 + g_2$, $A = g_3 + g_1$ (ekrandan, 00:50:00).

**5. (derste sözlü, 01:08:02)** Yarım toplayıcının carry ve sum çıkışları $A$ ve $B$ cinsinden neye eşittir?

> **Çözüm (derste verildi):** $C = AB$; $S$ girişler farklıyken 1 olduğundan XOR'dur: $S = A \oplus B$.

**6. (ekrandan, 01:30:00)** $n$ bitlik toplayıcılar kullanarak $2n$ bitlik toplayıcı oluşturunuz.

> **Çözüm (derste verildi):** İki $n$ bitlik toplayıcı kullanılır; düşük anlamlı blok $X_{0..n-1}$, $Y_{0..n-1}$ ve dış $C_{in}$'i alır, $S_{0..n-1}$ üretir; $C_{out}$'u yüksek anlamlı bloğun $C_{in}$'ine bağlanır. Yüksek anlamlı blok $X_{n..2n-1}$, $Y_{n..2n-1}$ alır, $S_{n..2n-1}$ ve dış $C_{out}$'u üretir.

**7. (derste sözlü, 01:33:10)** $n$ bitlik bir toplayıcı kullanarak toplamayı işaretsiz, çıkarmayı ikiye tümleyen aritmetiğinde yapan bir toplama-çıkarma devresi tasarlayınız.

> **Çözüm (derste verildi):** Kontrol işareti $S$ için $C_{in} = S$, $X = A$, $Y_i = B_i \oplus S$. $S = 0$ iken $A + B$, $S = 1$ iken $A + \bar B + 1 = A - B$ (ekrandan, 01:40:00).

**8. (derste sözlü, 01:45:38)** Zorunlu olmayan alıştırma: $A > B$ karşılaştırmasını öncelik enkoderleri ve lojik kapılar kullanarak gerçekleyiniz.

<!-- BELİRSİZ: Alıştırmanın bit genişliği ve kullanılacak öncelik enkoderi sayısı derste belirtilmedi; çözüm derste verilmedi. -->

**9. (derste sözlü, 02:24:45)** T flip-flopta önceki durum 0 iken sonraki durumun da 0 olması için T ucuna ne verilmelidir?

> **Çözüm (derste verildi):** $T = 0$; yükselen kenarda durum korunur.

**10. (ekrandan, 02:35:00)** $D_1 = x$, $D_2 = q_1$ ve $y = q_1 + \bar q_2$ olan, ortak clock'lu iki D flip-floplu devrenin analizini yapınız.

> **Çözüm (derste verildi):** $Q_1 = x$, $Q_2 = q_1$; Moore makinesi. Durumlar ve çıkışlar $00/1$, $01/0$, $10/1$, $11/1$. $x = 0$ ile $00, 01 \to 00$ ve $10, 11 \to 01$; $x = 1$ ile $00, 01 \to 10$ ve $10, 11 \to 11$.

**11. (ekrandan, 02:45:00)** T flip-flop kullanarak D flip-flop gerçekleyiniz.

> **Çözüm (derste verildi):** $T = q \oplus D$; dışarıdan gelen $D$ ile flip-flobun $Q$ çıkışı XOR'lanıp $T$'ye bağlanır.

## Dersin Toparlaması

Bu derste lojik devreler dersinden gelen kombinasyonel blokların tekrarı tamamlandı. Dekoderin aktif 0 ve aktif 1 çıkışlarının sırasıyla maxterm ve mintermlere karşılık geldiği, bu sayede dekoder ile AND ya da OR kapısından her lojik fonksiyonun gerçeklenebileceği gösterildi. DEMUX'un MUX'un, enkoderin dekoderin tersi olduğu; enkoderde don't care satırlarının devreyi nasıl basitleştirdiği; öncelik enkoderinin kesme önceliklendirmedeki rolü görüldü. Yarım ve tam toplayıcılardan ortak kapı kullanımıyla tam toplayıcıya, oradan ripple carry toplayıcıya, $2n$ bitlik toplayıcıya ve tek bir kontrol işaretiyle çalışan toplayıcı-çıkarıcıya geçildi. Eşitlik karşılaştırıcısı ve tri-state buffer da bus tabanlı tasarımların yapı taşları olarak tanıtıldı.

Dersin son bölümünde ardışıl devrelere geçildi: latch ile flip-flop farkı, asenkron ve senkron preset/clear, D, T ve JK flip-flopların tanım ve ters tanım bağıntıları, Moore ve Mealy makineleri, bir senkron ardışıl devre analizi ve T flip-flop ile D flip-flop gerçekleme tasarımı görüldü. Hoca bir sonraki derste daha karmaşık ardışıl devre problemlerine ve asenkron ardışıl devre tasarımı örneklerine devam edileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
