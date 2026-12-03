# Ders 2 Genişletilmiş Notu: Ardışıl Devre Tasarımı Örnekleri, Yazmaçlar ve Sayıcılar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Geçen dersten hatırlatma: latch ve flip-flop
- 2. JK flip-flop ile T flip-flop gerçekleme
- 3. Seri toplayıcı tasarımı
- 4. Yazmaçlar
- 5. Paralel yüklemeli kaydırmalı yazmaç
- 6. Senkron sayıcılar ve keyfi sayıcılar
- 7. Hazır sayıcıyla belirli aralıkta sayma
- 8. Asenkron (ripple) sayıcı
- Örnek Sorular
- Dersin Toparlaması

## 1. Geçen dersten hatırlatma: latch ve flip-flop

Ders, bilgisayar organizasyonu için gereken lojik devre bilgisinin tekrarının devamıdır; ekrandaki slaytlar bir dijital lojik tekrar sunumundandır. Geçen hafta ardışıl devrelerin tasarım ve analiz kalıbı anlatılmış, flip-flop dönüşümleri üzerinden bir örnek yapılmıştı. Bu derste aynı tasarım kalıbı birkaç örnekle sürdürülür, ardından yazmaçlara ve sayıcılara geçilir.

İki temel bellek elemanı arasındaki fark yeniden hatırlatılır. Latch'lerde enable ucu **seviye tetiklemelidir**: enable aktifken girişteki her değişim doğrudan çıkışa aktarılır. Flip-flop'larda enable (saat) ucu **kenar tetiklemelidir**: yükselen kenar anında girişte hangi değer varsa çıkış ona göre üretilir ve bir sonraki yükselen kenara kadar korunur.

## 2. JK flip-flop ile T flip-flop gerçekleme

Soru, ekrandaki kâğıtta "T flip-flop yapısını JK FF kullanarak gerçeklemeye çalışalım" diye yazılıdır (ekrandan, 00:20:00). Hoca önce cevabı mantık yürüterek bulur, sonra aynı sonucu tasarım adımlarıyla elde edip ilk cevabı doğrulamak için kullanır.

### 2.1 Mantık yürüterek çözüm

JK flip-flop'un tanım bağıntısı:

| $J$ | $K$ | $Q$ |
|---|---|---|
| 0 | 0 | $q$ (durumu korur) |
| 0 | 1 | 0 (sıfırlar) |
| 1 | 0 | 1 (kurar) |
| 1 | 1 | $\bar q$ (tersine çevirir) |

T flip-flop'tan beklenen ise $T=0$ iken durumu korumak, $T=1$ iken durumun değilini almaktır. JK tablosunda bu iki davranış $00$ ve $11$ satırlarındadır, yani J ve K'nın her zaman aynı değeri alması T davranışını verir. Dışarıdan gelen T girişi hem J'ye hem K'ya bağlanırsa $T=0$'da JK'ya $00$ gelir ve durum korunur, $T=1$'de $11$ gelir ve durum tersine döner.

### 2.2 Tasarım adımlarıyla çözüm

Tek bir flip-flop olduğu için bir durum değişkeni ($q$) ve bir giriş ($T$) vardır. T'nin çalışma mantığından sonraki durum yazılır: $q=0, T=0 \Rightarrow Q=0$; $q=0, T=1 \Rightarrow Q=1$; $q=1, T=0 \Rightarrow Q=1$; $q=1, T=1 \Rightarrow Q=0$.

Bu geçişleri sağlayan J ve K değerlerini bulmak için JK'nın **ters tanım bağıntısı** kurulur: $q$'dan $Q$'ya geçiş hangi JK değerlerinde olur?

| $q \to Q$ | $J$ | $K$ |
|---|---|---|
| $0 \to 0$ | 0 | X |
| $0 \to 1$ | 1 | X |
| $1 \to 0$ | X | 1 |
| $1 \to 1$ | X | 0 |

Örneğin $0 \to 0$ geçişi JK tablosunda hem $00$ (koruma) hem $01$ (sıfırlama) satırında olur; J kesin 0, K önemsiz (X) çıkar. Diğer satırlar da aynı biçimde okunur.

Tasarım tablosu (ekrandan, 00:20:00):

| $q$ | $T$ | $Q$ | $J$ | $K$ |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | X |
| 0 | 1 | 1 | 1 | X |
| 1 | 0 | 1 | X | 0 |
| 1 | 1 | 0 | X | 1 |

J'yi ve K'yı ayrı ayrı $T$ ve $q$'nun fonksiyonu olarak yazmak için Karnaugh haritası çizilir. J haritasında tek 1 ($q=0, T=1$) kesinlikle alınmalıdır; daha indirgenmiş bir ifade için yanındaki X de gruba katılır ve $q$ düşer: $J = T$. K haritasında da benzer biçimde $K = T$ çıkar. Hoca K tablosunu yazarken bir 0'ı atlayıp düzeltmiştir; düzeltilmiş tabloyla sonuç değişmez.

Devre bir "kara kutu" gibi düşünülür: içinde yalnız bir JK flip-flop vardır, dışarıdan bir T girişi ve bir Q çıkışı görünür. İçerideki bağlantı, T'nin hem J'ye hem K'ya bağlanmasıdır; bu, mantık yürüterek bulunan cevabın aynısıdır.

> **Hocanın vurgusu:** Bu örnekte not edilmesi gerekenler JK'nın tanım bağıntısı, T'nin tanım bağıntısı, JK'nın ters tanım bağıntısı, tasarım tablosu ve elde edilen fonksiyonlardır.

## 3. Seri toplayıcı tasarımı

### 3.1 Problemin tanımı

İki sayı vardır: $(x_n \dots x_1 x_0)_2$ ve $(y_n \dots y_1 y_0)_2$ (ekrandan, 00:30:00). Kaç bitlik oldukları bilinmez. Bitler en düşük anlamlı bitten başlayarak sırayla gelir: önce $x_0$ ve $y_0$, sonra $x_1$ ve $y_1$, ve böyle devam eder. Bitlerin gelişi bir saatle senkronizedir ve gelen bitlerin aynı anda işlenebildiği varsayılır (aradaki küçük gecikme yok sayılır). İstenen, bu bitleri seri olarak toplayan senkron ardışıl devredir. Soru iki şıklıdır: (a) JK flip-flop ile, (b) T flip-flop ile gerçekleyin.

Tasarımın asıl zor kısmı şu sorulara cevap vermektir:

- Kaç giriş var?
- Kaç farklı durum var?
- Durum diyagramı nasıl?
- Makine Mealy mi, Moore mu?

### 3.2 Girişler, durumlar ve makine türü

**Soru:** Bu seri toplama kutusuna dışarıdan kaç giriş gelir? Derste "üç" cevabı verildi.
**Cevap:** İki. $x_i$ ve $y_i$ doğru, ama elde (carry in) dışarıdan verilen bir bilgi değildir. Problemde yalnız sayıların bitlerinin geldiği söylenmiştir. Elde, bir sonraki sorunun, yani durumun konusudur.

Durum olarak tek bir bilgi gerekir: önceki işlemden elde oluştu mu, oluşmadı mı? Bu bir durum değişkenidir ve iki değer alır, dolayısıyla **bir flip-flop yeterlidir**. Durumlar:

- A: önceki işlemden elde yok (kod 0)
- B: önceki işlemden elde var (kod 1)

Makine türü için Mealy ile Moore'un farkı hatırlatılır: Moore'da çıkışlar yalnız duruma, Mealy'de hem duruma hem girişlere bağlıdır. Burada aynı durumdayken (örneğin elde yokken) farklı girişler gelince farklı toplam üretmek gerekir, bu yüzden makine **Mealy** olmalıdır. Oklar üzerine "girişler/çıkış" yazılır: durum kodu 1 bit, girişler 2 bit, çıkış (toplam biti, sum) 1 bit.

### 3.3 Durum diyagramı

Geçişler sırayla düşünülerek kurulur (ekrandan, 00:30:00 ve 00:35:00):

- A'da $00$ gelirse $0+0+0 = 0$: toplam 0, elde yok, A'da kalınır ($00/0$).
- A'da $01$ ya da $10$ gelirse toplam 1, elde yok, A'da kalınır ($01/1$, $10/1$).
- A'da $11$ gelirse $1+1+0$: toplam 0, elde 1, B'ye gidilir ($11/0$).
- B'de $00$ gelirse $1+0+0$: toplam 1, elde yok, A'ya dönülür ($00/1$).
- B'de $01$ ya da $10$ gelirse $1+1$: toplam 0, elde var, B'de kalınır ($01/0$, $10/0$).
- B'de $11$ gelirse $1+1+1 = 3$: hem toplam hem elde 1, B'de kalınır ($11/1$).

### 3.4 Durum tablosu ve ters tanım bağıntıları

Tablonun girişleri $x_i$, $y_i$ ve şimdiki durum $q$'dur. Önce sonraki durum $Q$ ve çıkış $Z$ yazılır, sonra $q \to Q$ geçişini sağlayan flip-flop girişleri doldurulur. JK'nın ters tanımı bölüm 2'deki tablodur. T'nin ters tanımı: $0\to0$: 0, $0\to1$: 1, $1\to0$: 1, $1\to1$: 0 (durum değişiyorsa 1).

Tam tablo (ekrandan, 00:40:00):

| $x_i$ | $y_i$ | $q$ | $Q$ | $Z$ | $J$ | $K$ | $T$ |
|---|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 0 | X | 0 |
| 0 | 0 | 1 | 0 | 1 | X | 1 | 1 |
| 0 | 1 | 0 | 0 | 1 | 0 | X | 0 |
| 0 | 1 | 1 | 1 | 0 | X | 0 | 0 |
| 1 | 0 | 0 | 0 | 1 | 0 | X | 0 |
| 1 | 0 | 1 | 1 | 0 | X | 0 | 0 |
| 1 | 1 | 0 | 1 | 0 | 1 | X | 1 |
| 1 | 1 | 1 | 1 | 1 | X | 0 | 0 |

Hoca JK ve T sütunlarını aynı tabloya birlikte yazmıştır, ama JK sütunları (a) şıkkına, T sütunu (b) şıkkına aittir; ikisi birbirini gerektirmez.

> **Hocanın vurgusu:** Tablonun girişleri $x_i$, $y_i$, $q$'dur; $Z$, $J$, $K$ ve $T$ sütunlarının her biri ayrı bir çıkış gibi değerlendirilip ayrı ayrı Karnaugh haritasına konur. En çok karışan şey neyin girdi, neyin çıktı olduğudur.

### 3.5 Fonksiyonların bulunması

- **Çıkış:** $Z$ haritasındaki desen XOR desenidir: $Z = x_i \oplus y_i \oplus q$. Bu beklenen sonuçtur: önceki adımdan gelen elde ile iki bit toplanıyor, yani paralel toplayıcıdaki toplam bitinin aynısı çıkıyor.
- **(a) JK:** J sütunu $0X, 0X, 0X, 1X$ şeklindedir; tek 1 kesin alınır, $q$ düşer: $J = x_i y_i$. K sütunu $X1, X0, X0, X0$; 1, haritanın $x_i y_i = 00$ satırındadır: $K = \bar x_i \bar y_i$.
- **(b) T:** Durum değişimi yalnız iki satırda vardır ($001$ ve $110$). İki terim alınır: $T = \bar x_i \bar y_i q + x_i y_i \bar q$.

Fonksiyonlar python ile tüm satırlar için doğrulandı: JK ve T flip-flop'larının bu girişlerle verdiği sonraki durum, $x_i + y_i + q$ toplamının eldesine eşittir.

### 3.6 Devre şemaları

$x$ ve $y$ sayılarının, ortak saatli **sağa kaydırmalı** iki yazmaçta tutulduğu varsayılır. Her saat darbesinde bitler bir düşük anlamlı konuma kayar, böylece yazmacın en düşük bit çıkışında sırayla $x_0, x_1, \dots$ görülür. Ortak saat, devrenin senkron olmasını sağlar.

- **JK çözümü:** $x_i$ ve $y_i$ bir AND kapısıyla J'ye bağlanır. $x_i$ ve $y_i$ ayrı ayrı NOT'tan geçirilip AND'lenir ve K'ya bağlanır. $Z$ için $x_i$, $y_i$ ve $q$ üç girişli bir XOR kapısına girer (ekrandan, 00:45:00).
- **T çözümü:** T ucuna bir OR kapısı bağlanır; OR'un girişleri iki AND kapısıdır. Birinci AND'e $\bar x_i$, $\bar y_i$ ve $q$; ikinci AND'e $x_i$, $y_i$ ve $\bar q$ gelir ($\bar q$ zaten flip-flop'un çıkışında hazırdır). Çıkış devresi değişmez: yine $x_i \oplus y_i \oplus q$. Çünkü tabloda $Z$ sütunu flip-flop türüne bağlı değildir; yalnız flip-flop girişine bağlanan lojik daha karmaşık olmuştur.

Böylece sözel tanımdan durum diyagramına, durum tablosuna, Karnaugh haritalarından flip-flop giriş fonksiyonlarına ve devre şemasına geçilmiş olur. Aynı durum diyagramının D flip-flop ile gerçeklenmesi zorunlu olmayan bir alıştırma olarak bırakılmıştır (bkz. Örnek Sorular).

> **Hocanın vurgusu:** Bu konuda pratik yapmak önemlidir. Birkaç örnek çözülünce adımlar netleşir. Benzer kavramlar sayıcılar konusunda tekrar kullanılacaktır.

## 4. Yazmaçlar

### 4.1 Flip-flop'tan yazmaca

Kombinasyonel devrelerde önce 1 bitlik bloklar (ör. her girişi 1 bit olan 4'e 1 MUX), sonra her girişi 8 bitlik bir veri yolu olan 4'e 1 MUX tanımlanmıştı. Burada da aynı mantık vardır: 1 bitlik saklayıcı flip-flop'tur; $n$ bitlik veriyi saklayan yapı ise flip-flop'ların genelleştirilmiş hali olan **yazmaç (register)**'tır. Slayttaki tanıma göre yazmaç, bir veri yolunu tutmak için kullanılan flip-flop topluluğudur (ekrandan, 01:05:00). Yazmaçların farklı işlevleri olabilir.

### 4.2 Paralel yüklemeli yazmaç

Slayttaki yapı, ortak saatli dört D flip-flop'tan oluşan 4 bitlik **paralel yüklemeli** yazmaçtır ($D(3) \dots D(0)$ girişleri, $Q(3) \dots Q(0)$ çıkışları). Kara kutu olarak dört girişi, dört çıkışı ve bir saat girişi vardır. Girişlerde değerler hazırken saatin yükselen kenarında bu değerler içeri kopyalanır; yükselen kenar dışında içerideki değer değişmez ve çıkışlarda kopyalanan değer görünür. "Paralel" denmesinin sebebi her flip-flop için ayrı bir yükleme ucu olmasıdır.

**Soru (hocanın sorusu):** JK flip-flop'larla paralel yüklemeli 4 bitlik yazmaç yapmak isteseydik ne yapardık?
**Cevap:** Çözülmesi gereken problem JK'yı D flip-flop gibi kullanmaktır. JK tanım tablosunda girişlerin farklı olduğu iki orta satıra bakılırsa, J'ye D değeri olduğu gibi, K'ya da D'nin değili bağlanır ($J = D$, $K = \bar D$). Böylece JK'larla 4 bitlik paralel yüklemeli yazmaç elde edilir.

**Soru:** JK'yı neden D gibi kullanıyoruz, doğrudan D kullanmak daha mantıklı olmaz mı?
**Cevap:** Tasarım ve gelişim açısından önce SR flip-flop gerçeklenmiş, önüne kısıtlayıcı kontroller konarak JK, JK'nın önüne "girişler birbirinin değili olsun" kısıtı konarak D elde edilmiştir; SR'den D'ye bir akış vardır. Pratikte D varken D kullanılabilir; burada amaç problemi çözümleme açısından ele almaktır.

**Soru (hocanın sorusu):** İki tane 4 bitlik paralel yüklemeli yazmaçtan 8 bitlik yazmaç nasıl yapılır? Derste "aralarına D flip-flop koyarak mı" önerisi geldi.
**Cevap:** Daha basit: yalnız saat işaretleri ortaklanır. Birincide 4, ikincide 4 giriş ve çıkış olur; toplam 8 giriş ve 8 çıkış, ortak saatle aynı anda paralel yükleme yapar.

### 4.3 Kaydırmalı (shift) yazmaç

Slayttaki kaydırmalı yazmaçta (ekrandan, 01:10:00) dört D flip-flop seri bağlıdır: $S_{in}$ ilk flip-flop'a girer, her çıkış bir sonrakinin girişine bağlıdır, saat ortaktır. Slayttaki örnek dizi:

| $t$ | $S_{in}$ | $Q_1$ | $Q_2$ | $Q_3$ | $Q_4 = Q$ |
|---|---|---|---|---|---|
| $t_0$ | 1 | 0 | 0 | 0 | 0 |
| $t_1$ | 0 | 1 | 0 | 0 | 0 |
| $t_2$ | 1 | 0 | 1 | 0 | 0 |
| $t_3$ | 1 | 1 | 0 | 1 | 0 |
| $t_4$ | 1 | 1 | 1 | 0 | 1 |
| $t_5$ | 0 | 1 | 1 | 1 | 0 |
| $t_6$ | 0 | 0 | 1 | 1 | 1 |
| $t_7$ | 0 | 0 | 0 | 1 | 1 |

Hoca, seri toplayıcıda $x$ ve $y$'yi tutan yazmacın bu tür olduğunu hatırlatır. Sağa kaydırma yapılıyorsa seri girişin girdiği flip-flop en yüksek anlamlı biti, son flip-flop en düşük anlamlı biti tutar.

**Soru (hocanın sorusu):** Flip-flop'larda rastgele değerler varken bu yazmaca $1111$ nasıl yüklenir? Paralel yüklemede D uçlarına $1111$ verip bir yükselen kenar vermek yeterliydi.
**Cevap:** Seri girişe 1 verilir ve dört saat darbesi uygulanır. Başlangıçta hepsinin 0 olduğu varsayılsın. Birinci darbede 1 ilk flip-flop'a yüklenir; çıkışı bir sonrakinin D ucuna gelir ama o, bir sonraki yükselen kenarı bekler. İkinci darbede 1 ikinci flip-flop'a geçer, ilk flip-flop'a yeniden 1 yüklenir. Üçüncü darbede üçüncüye, dördüncü darbede en düşük anlamlı flip-flop'a 1 ulaşır. Genel olarak yüklenecek bitler en düşük anlamlıdan başlayarak sırayla seri girişe verilir ve 4 darbe sonunda yazmaç dolar.

Sağa ve sola kaydırma, bitlerin hangi uçtan anlamlı sayıldığına bağlıdır. Sayının ikili yazılışında sağa kaydırmak bir düşük anlamlı bite, sola kaydırmak bir yüksek anlamlı bite geçmek demektir. Aynı devrede son flip-flop en yüksek anlamlı bit kabul edilirse ve seri giriş sola kaydırma girişi sayılırsa, her saatte bitler daha anlamlı konuma gider; sola kaydırmalı yazmaç elde edilir.

## 5. Paralel yüklemeli kaydırmalı yazmaç

### 5.1 Blok yapı ve fonksiyon tablosu

Paralel yükleme ile kaydırmayı birleştiren yazmaca (parallel access / parallel load shift register) gereken uçlar (ekrandan, 01:15:00):

- Ortak saat girişi (senkron devre)
- Kaydırma için seri giriş (serial in)
- Paralel yükleme için 4 bitlik paralel giriş
- İşlemin kaydırma mı yükleme mi olduğunu seçen kontrol ucu $\overline{\text{Shift}}/\text{Load}$

Etiketteki çizgi, shift işlevinin aktif 0 olduğunu gösterir: kontrol ucuna 0 verilince kaydırma, 1 verilince yükleme yapılır. Fonksiyon tablosu (ekrandan, 01:20:00), yükselen kenarda:

| CLK | $\overline{S}/L$ | $Q_3$ | $Q_2$ | $Q_1$ | $Q_0$ |
|---|---|---|---|---|---|
| yükselen kenar | 1 | $P_3$ | $P_2$ | $P_1$ | $P_0$ |
| yükselen kenar | 0 | $S_{in}$ | $q_3$ | $q_2$ | $q_1$ |

Kaydırmada seri giriş en yüksek anlamlı bite gelir, her bit bir düşük anlamlıya kayar, $q_0$ kaybolur (sağa öteleme).

Bunu gerçeklemenin iki yolu vardır: flip-flop'un giriş ucuna bağlanacak lojiği bir fonksiyon olarak bulup kapılarla kurmak ya da bu kapı yapısı yerine MUX kullanmak. MUX ile her lojik fonksiyon gerçeklenebildiği için ikinci yol da mümkündür.

### 5.2 Kapılarla tasarım

En yüksek anlamlı bit için girişler $\overline{S}/L$, $P_3$ ve $S_{in}$'dir. Diğer katlarda paralel giriş $P_k$ olur, seri girişin yerine bir yüksek anlamlı bitin çıkışı ($q_{k+1}$) gelir. Doğruluk tablosu: $\overline{S}/L = 0$ iken $D = S_{in}$, $\overline{S}/L = 1$ iken $D = P_3$.

Hoca tabloyu önce shift ve load satırlarını ters doldurup sonra fark etmiş ve düzeltmiştir. Düzeltilmiş $D$ sütunu ($\overline{S}/L$, $P_3$, $S_{in}$ sırasıyla $000$'dan $111$'e) $0, 1, 0, 1, 0, 0, 1, 1$ olur (ekrandan, 01:25:00). Karnaugh haritasından:

$$D_3 = \overline{SL}\cdot S_{in} + SL \cdot P_3$$

Bu, slayttaki devrede en üst katta görülen iki AND ve bir OR yapısıdır. Alt katlarda $S_{in}$ yerine bir üst bitin çıkışı gelir: $D_2$ için $q_3$, $D_1$ için $q_2$, $D_0$ için $q_1$.

> **Ders sonrası not:** Altyazıda $D_1$ için seri girişin yerine "Q1" geldiği söyleniyor; bu büyük olasılıkla Whisper ya da dil sürçmesidir. Kuralı uygulayınca $D_1$'e bir üst bitin çıkışı, yani $q_2$ bağlanır.

### 5.3 MUX ile tasarım

**Soru (hocanın sorusu):** Bir kat için kaçlık MUX gerekir?
**Cevap:** İki işlev vardır (kaydırma ya da paralel yükleme), bu yüzden 2'ye 1 MUX yeterlidir.

**Soru (hocanın sorusu):** MUX'un seçim ucuna ne bağlanır?
**Cevap:** $\overline{S}/L$ ucu. Bu uç 0 iken kaydırma yapıldığı için MUX'un 0 girişine seri giriş, 1 girişine $P_3$ bağlanır; MUX çıkışı D flip-flop'un D ucuna gider (ekrandan, 01:30:00). $Q_2$ katında 0 girişine $q_3$, 1 girişine $P_2$ bağlanır; $Q_1$ ve $Q_0$ için de aynı yapı tekrarlanır. Böylece MUX'lar ve D flip-flop'lardan oluşan 4 bitlik paralel yüklemeli, sağa kaydırmalı yazmaç elde edilir.

## 6. Senkron sayıcılar ve keyfi sayıcılar

Sayıcılar için farklı yaklaşımlar vardır: senkron ardışıl devre mantığıyla tasarlanan sayıcılar, asenkron sayıcılar ve keyfi (arbitrary) sayıcılar. Derste önce senkron ardışıl devre mantığıyla bir keyfi sayıcı tasarlanır, sonra asenkron sayıcının yukarı/aşağı sayma durumları incelenir.

### 6.1 Keyfi sayıcı: 3, 5, 1, 2

Soru: her saat darbesinde bir sonraki değere geçen, 3, 5, 1, 2 sırasıyla sayıp başa dönen bir sayıcı D flip-flop ile gerçeklensin (ekrandan, 01:35:00). Hoca değerleri rastgele seçtiğini söyler.

**Soru (hocanın sorusu):** Kaç bit çıkış, kaç durum değişkeni var? Derste "4 durum olduğu için 2 bit" cevabı geldi.
**Cevap:** Durum değişkeni sayısı ile çıkış bit sayısı karıştırılmamalıdır. 5 değeri 2 bite sığmaz, bu yüzden çıkış 3 bittir. Ama 4 durum vardır, bu yüzden 2 flip-flop yeterlidir; 3 çıkış bu iki flip-flop'un fonksiyonu olarak yazılır.

**Soru (hocanın sorusu):** Kaç giriş var? Sayıcıyı 3'ten 5'e, 5'ten 1'e geçiren nedir?
**Cevap:** Geçişi saat işareti sağlar, ama saat bir giriş sayılmaz. Bu devrenin dış girişi yoktur; durum geçişleri saat darbesiyle olur ve çıkışlar yalnız duruma bağlıdır. Bu yüzden makine **Moore** tipidir.

Durum kodları sırayla verilir ve her durumun çıkışı saydığı değerdir:

| Durum ($q_1 q_2$) | Sayma değeri | Çıkış | Sonraki durum ($D_1 D_2$) |
|---|---|---|---|
| 00 | 3 | 011 | 01 |
| 01 | 5 | 101 | 10 |
| 10 | 1 | 001 | 11 |
| 11 | 2 | 010 | 00 |

> **Hocanın vurgusu:** Lojik devreler dersinden hatırlanacağı gibi durum kodlaması keyfidir ama elde edilen devreyi değiştirir. Farklı kodlamaların etkisini incelemek gerekir; burada kodlama sabit kabul edilmiştir.

D flip-flop'un ters tanım bağıntısı basittir: sonraki durumda ne isteniyorsa D'ye o verilir ($D = Q$). Bu yüzden D sütunları doğrudan sonraki durum sütunlarıdır. Fonksiyonlar:

- $D_1 = q_1 \oplus q_2$
- $D_2 = \bar q_2$ (flip-flop'un kendi değil çıkışı geri beslenir)
- En anlamlı çıkış biti: $\bar q_1 q_2$ (tek 1, 01 durumunda)
- Orta bit: iki yerde 1 (00 ve 11), yani $q_1 \odot q_2$ (XNOR)
- En düşük bit: yalnız 11'de 0, yani $\overline{q_1 q_2} = \bar q_1 + \bar q_2$

Hoca en düşük bit için önce "NOR" ve $\bar q_1 \bar q_2$ önerilerini tabloyla dener ve tutmadığını gösterir; doğru ifade "herhangi biri 0 ise 1" olan $\bar q_1 + \bar q_2$'dir. Devrede iki D flip-flop ortak saate bağlıdır; $D_1$'e bir XOR, $D_2$'ye $\bar q_2$ geri beslemesi gider; çıkışlar bir AND, bir XNOR ve bir OR kapısıyla üretilir (ekrandan, 01:45:00 ve 01:50:00). Tabloda ve şemada en anlamlı bit $Z_1$, en düşük bit $Z_3$ diye adlandırılmıştır. Fonksiyonlar python ile doğrulandı.

Devrenin dış girişi yoktur; durum yalnız saatin yükselen kenarında değişir. Başlangıç değeri flip-flop'ların set/preset uçlarıyla ayarlanır. İki flip-flop ile 4 durumun hepsi kullanılmış olduğundan boşta kalan durum yoktur.

### 6.2 Boşta durum kalan sayıcı ve self-correcting

İkinci örnek dizisi 1, 3, 2, 7, 6, 4'tür (ekrandan, 01:50:00). Değerler 7'ye kadar çıktığı için 3 bit çıkış gerekir; 6 durum olduğu için $\lceil \log_2 6 \rceil = 3$ flip-flop gerekir. Bu kez 8 kodun ikisi (0 ve 5) kullanılmaz. Karnaugh haritasında don't care'ler uygun bir gruba yarıyorsa 1 alınır; bu yüzden kullanılmayan durumlardan nereye gidileceği seçilen minimum fonksiyonlara göre belirlenir. Sayıcı bir şekilde 0'dan ya da 5'ten başlarsa ne olacağına bakmak gerekir.

**Self-correcting (kendini düzelten) sayıcı:** Sayıcı tanımsız bir durumdan başladığında ya da oraya düştüğünde, birkaç saat sonra gerçek sayma değerlerinden birine dönebiliyorsa kendini düzeltir. Tanımsız durumlar kendi içinde bir döngü oluşturup asıl döngüye hiç dönmüyorsa self-correcting özelliği yoktur. Analiz şöyledir: önce sayma değerleri için minimum fonksiyonlar bulunur, sonra kullanılmayan durumlardaki davranışa bakılır. Kendini düzeltme yoksa ve isteniyorsa, 1 seçilmiş bazı don't care'ler 0'a çekilir (ya da tersi); fonksiyon minimum olmaktan biraz ödün verir ama devre kendini düzeltir hale gelir.

Bu fikir daha küçük bir örnekle gösterilir: 0 → 2 → 3 → 0 sayan sayıcı. 3 durum için 2 flip-flop gerekir. Kodlar değerin kendisidir: 0 = 00, 2 = 10, 3 = 11; 01 kullanılmaz. Çıkışlar durum kodlarına eşit olduğundan doğrudan $Z_1 = q_1$, $Z_2 = q_2$ yazılır. D flip-flop'larla:

| $q_1 q_2$ | $Q_1 Q_2$ ($D_1 D_2$) |
|---|---|
| 00 | 10 |
| 01 | XX |
| 10 | 11 |
| 11 | 00 |

- $D_1$ sütunu $1, X, 1, 0$: $D_1 = \bar q_2$. X gruba alınmadığı için 0 kabul edilmiştir.
- $D_2$ sütunu $0, X, 1, 0$: $D_2 = q_1 \bar q_2$. X yine 0 kabul edilmiştir.

Sonuç olarak 01 durumundan sonra gidilen durum 00'dır. Sayıcı herhangi bir sebeple 01'e düşerse bir saat sonra 00'a geçer ve geçerli değerler arasında saymaya devam eder; yani bu tasarım kendiliğinden self-correcting'dir. 01 kendi üzerine dönseydi kendini düzeltme olmazdı; o zaman don't care'lerden biri farklı seçilerek (fonksiyona katılarak) düzeltme sağlanabilirdi.

**Soru:** Son kısım tekrar anlatılabilir mi?
**Cevap:** Karnaugh haritasında $D_1$ için yalnız iki 1 gruplanınca $\bar q_2$ çıkar; gruba girmeyen X değer olarak 0 kabul edilmiş olur. $D_2$ için de yalnız tek 1 seçildiğinden X yine 0'dır. "01'den sonra nereye giderse gitsin" denen yer, seçilen minimum fonksiyonlar yüzünden 00 olmuştur. Sayıcı 01'e ya başlangıç değeri öyle verildiği için ya da sayma sırasında güçlü bir elektromanyetik dalga gibi bir etki flip-flop içeriğini değiştirdiği için düşebilir.

Özetle: $n$ flip-flop ile $2^n$ değere kadar sayılabilir. 3, 5, 1, 2 örneği tüm aralığı dolduruyordu; 0, 2, 3 örneğinde ise durumlar tam dolmadığı için self-correcting kontrolü gerekir. Bir dizinin seçilen fonksiyonlarla her zaman kendini düzelteceği garanti değildir; tanımsız bir durum kendi üzerine dönüp döngü oluşturabilir.

## 7. Hazır sayıcıyla belirli aralıkta sayma

Slayttaki 4 bitlik senkron yukarı sayıcının enable, load, $D_3 \dots D_0$ girişleri, $Q_3 \dots Q_0$ ve carry çıkışları vardır (ekrandan, 02:20:00). Slayttaki tanımlar:

- Enable (senkron): 1 iken sayıcı sayar, 0 iken değerini korur.
- Load (senkron): load = 1 iken istenen değer sayıcıya yüklenir.
- Carry çıkışı sayıcının başa dönüşünü (rollover) gösterir.
- $D_3 \dots D_0$ ve $Q_3 \dots Q_0$ en anlamlıdan en az anlamlıya okunur.

Sayıcı 0000'dan 1111'e kadar sayar, 15'ten sonra çıkışlar sıfıra düşer ve saymaya devam eder (rollover).

**Soru (hocanın sorusu):** Bu 4 bitlik sayıcıyla 6 ile 12 arasında sayan bir sayıcı yapılabilir mi?
**Cevap:** Evet. Yüklenecek değer 6'dır, bu yüzden girişlere $D_3 D_2 D_1 D_0 = 0110$ bağlanır. 12 yakalandığında load verilir. 12'yi yakalayan tam ifade $\bar Q_0 \bar Q_1 Q_2 Q_3$'tür; bu 1 olduğunda load işaretinin de 1 olması gerektiği için ifade doğrudan load ucuna bağlanabilir.

Ama bu en basit fonksiyon değildir. Saat darbelerini saymak mümkün değildir (saat kontrolü bizde değil); basitleştirme don't care'lerden gelir. 12'den sonraki değerlere hiç ulaşılmayacağı için onlar don't care'dir. 6'dan başlayan sayma düşünülünce $Q_2$ ile $Q_3$ ilk kez ve yalnız 12'de birlikte 1 olur. Bu yüzden

$$\text{load} = Q_2 Q_3$$

yeterlidir. Sayma dizisi python ile doğrulandı: 6, 7, 8, 9, 10, 11, 12, 6, 7, ...

## 8. Asenkron (ripple) sayıcı

### 8.1 Sayıcı dalga şekillerinin gözlemi

4 bitlik bir sayıcının çıkışları ($Q_3 Q_2 Q_1 Q_0$ ikili sayısı) kareli kâğıtta saatle birlikte çizilir; her karede bir saat darbesi gelir ve durum yükselen kenarda değişir. 0'dan başlayan saymada:

- $Q_0$ her yükselen kenarda durum değiştirir (0, 1, 0, 1, ...).
- $Q_1$ iki saat darbesinde bir değişir (00, 01, 10, 11 deseninde).
- $Q_2$ dört darbede bir, $Q_3$ sekiz darbede bir değişir.

Yani en düşük bit her saatte değişir, her üst bit bir öncekinin iki katı sürede değişir. Bu, her saat darbesinde durum değiştiren (toggle eden) flip-flop'ların, birinin çıkışı diğerinin saatine bağlanarak bir asenkron sayıcı oluşturabileceğini düşündürür.

### 8.2 Toggle eden flip-flop ve frekans bölme

Aranan şey saatin her etkin kenarında 0-1, 1-0 geçişi yapan bir lojiktir. JK'da $J = K = 1$ verilince çıkış her kenarda tersine döner; T flip-flop'ta $T = 1$ aynı işi görür. Böyle bir flip-flop'un çıkışı saatin yarı frekansında bir kare dalgadır, yani flip-flop frekansı ikiye böler. Bu çıkış toggle edecek şekilde ayarlanmış bir sonraki flip-flop'un saatine bağlanırsa ikinci çıkış $f/4$ olur. Böylece aranan iki özellik sağlanır: her kat toggle eder ve frekans her katta yarıya düşer.

### 8.3 Yükselen kenarlı devre geri sayar

Üç JK flip-flop'un J ve K uçlarına 1 verilir; ilkinin saatine CLK, diğerlerinin saatine bir öncekinin Q çıkışı bağlanır. Çıkışlar $Q_2$ (en anlamlı), $Q_1$, $Q_0$ olarak okunur. Dalga şekilleri çizildiğinde (ilk flip-flop her saat kenarında, diğerleri bir öncekinin yükselen kenarında toggle eder) okunan dizi 000, 111, 110, 101, ... olur: 0, 7, 6, 5, ... **Bu bir geri sayıcıdır.** (Altyazıda 5 değeri "1, 1, 0, 1" diye geçer; doğrusu 101'dir.)

**Soru (hocanın sorusu):** Bu devreyi ileri sayıcı yapmak için ne yapılabilir? Derste önce bitlerin sırasının değiştirilmesi önerildi.
**Cevap:** Bit sırasını ters çevirmek işe yaramaz: 000, 111, 011, 101 yani 0, 7, 3, 5 gibi bir dizi çıkar. Bunun yerine her bitin değili alınırsa 7, 0, 1, 2, 3, 4, ... diye ileri sayılır. Her bitin değili flip-flop'ların $\bar Q$ çıkışlarında zaten hazırdır; çıkışlar $\bar Q_2$, $\bar Q_1$, $\bar Q_0$'dan alınınca yukarı sayıcı elde edilir.

### 8.4 Düşen kenar tetiklemeyle yukarı sayma

İkinci yol: aynı üç flip-flop yine $J=K=1$ ile toggle edecek şekilde ayarlanır, ama hepsi **düşen kenar tetiklemeli** seçilir ve her Q çıkışı bir sonrakinin düşen kenar tetiklemeli saat girişine bağlanır (ekrandan, 02:40:00 ve 02:45:00). Dalga şekilleri çizilince: $Q_0$ saatin her düşen kenarında, $Q_1$ $Q_0$'ın düşen kenarlarında, $Q_2$ $Q_1$'in düşen kenarlarında değişir. Okunan dizi 000, 001, 010, 011, 100, ... yani 0, 1, 2, 3, 4, ...'tür: yukarı sayıcı.

Dizi python ile doğrulandı: yükselen kenar ve Q çıkışı 0, 7, 6, 5, 4, 3, 2, 1; $\bar Q$ çıkışı 7, 0, 1, ..., 6; düşen kenar ve Q çıkışı 0, 1, 2, ..., 7.

### 8.5 Özet: sayma yönünü belirleyen iki parametre

- Çıkışların Q'lardan mı $\bar Q$'lardan mı alındığı
- Flip-flop'ların yükselen kenar mı düşen kenar mı tetiklemeli olduğu

T flip-flop'larla da aynı yapı kurulur: T flip-flop $T=1$ iken toggle ettiği için T uçlarına 1 verilir. Yükselen kenarlı ve Q'dan okunan hali yine geri sayıcıdır; $\bar Q$'lardan okumak ya da düşen kenar tetiklemeye geçmek yukarı sayıcı yapar.

Bu sayıcıya **ripple counter** denir: sayma bitleri düşük anlamlıdan yüksek anlamlıya doğru dalga gibi birbirini tetikler. Her flip-flop'un saati farklı bir kaynaktan geldiği için devre asenkrondur.

## Örnek Sorular

**1. JK'dan T flip-flop** (ekrandan, 00:20:00)
T flip-flop yapısını JK flip-flop kullanarak gerçekleyin.

> **Çözüm (derste verildi):** JK ters tanım bağıntısıyla tasarım tablosu kurulur ($q T \to J K$: $00 \to 0X$, $01 \to 1X$, $10 \to X0$, $11 \to X1$). Karnaugh haritalarından $J = T$, $K = T$.

**2. Seri toplayıcı** (ekrandan, 00:30:00 ve 00:40:00)
$(x_n \dots x_1 x_0)_2$ ve $(y_n \dots y_1 y_0)_2$ sayılarının bitleri en düşük anlamlıdan başlayarak her saat darbesinde birer birer gelmektedir. Bu sayıları seri olarak toplayan senkron ardışıl devreyi (a) JK flip-flop ile, (b) T flip-flop ile gerçekleyin. Kaç giriş, kaç durum var; durum diyagramı nasıl; makine Mealy mi Moore mu?

> **Çözüm (derste verildi):** 2 giriş ($x_i$, $y_i$), 2 durum (elde yok/var), 1 flip-flop, Mealy. $Z = x_i \oplus y_i \oplus q$; (a) $J = x_i y_i$, $K = \bar x_i \bar y_i$; (b) $T = \bar x_i \bar y_i q + x_i y_i \bar q$.

**3. Seri toplayıcının D flip-flop ile gerçeklenmesi** (derste sözlü, 00:48:32)
Aynı durum diyagramını ve durum tablosunu D flip-flop kullanarak gerçekleyin.

> **Çözüm (derste verilmedi):** D flip-flop'ta $D = Q$ olduğundan D sütunu tablodaki $Q$ sütunudur: $Q = 1$ olan satırlar $011, 101, 110, 111$. Karnaugh haritasıyla $D = x_i y_i + x_i q + y_i q$ (tam toplayıcının elde çıkışı). Çıkış yine $Z = x_i \oplus y_i \oplus q$. Python ile tüm satırlar için doğrulandı.

**4. JK ile paralel yüklemeli yazmaç** (derste sözlü, 01:04:55)
JK flip-flop'larla 4 bitlik paralel yüklemeli yazmaç yapmak için hangi problem çözülmeli, çözüm nedir?

> **Çözüm (derste verildi):** JK'yı D gibi kullanmak gerekir: her katta $J = D_i$, $K = \bar D_i$.

**5. İki yazmaçtan 8 bitlik yazmaç** (derste sözlü, 01:07:40)
İki tane 4 bitlik paralel yüklemeli yazmaçtan 8 bitlik yazmaç nasıl yapılır?

> **Çözüm (derste verildi):** Saat uçları ortaklanır; 8 giriş ve 8 çıkış aynı kenarda birlikte yüklenir.

**6. Kaydırmalı yazmaca 1111 yükleme** (derste sözlü, 01:11:30)
Seri girişli 4 bitlik kaydırmalı yazmaca $1111$ nasıl yüklenir?

> **Çözüm (derste verildi):** Seri girişe 1 verilip 4 saat darbesi uygulanır; her darbede 1 bir sonraki flip-flop'a ilerler.

**7. Paralel yüklemeli kaydırmalı yazmacın MUX ile tasarımı** (derste sözlü, 01:27:03; ekrandan, 01:30:00)
Her kat için kaçlık MUX gerekir ve seçim ucuna ne bağlanır?

> **Çözüm (derste verildi):** 2'ye 1 MUX; seçim ucuna $\overline{S}/L$. En üst katta 0 girişine seri giriş, 1 girişine $P_3$; diğer katlarda 0 girişine bir üst bitin çıkışı, 1 girişine $P_k$.

**8. Keyfi sayıcı 3, 5, 1, 2** (ekrandan, 01:35:00)
3, 5, 1, 2 sırasıyla sayıp başa dönen sayıcıyı D flip-flop ile gerçekleyin. Kaç giriş, kaç bit çıkış, kaç durum değişkeni var?

> **Çözüm (derste verildi):** Giriş yok (Moore), 3 bit çıkış, 2 flip-flop. Kodlar 00, 01, 10, 11 ile: $D_1 = q_1 \oplus q_2$, $D_2 = \bar q_2$; çıkışlar (en anlamlıdan) $\bar q_1 q_2$, $q_1 \odot q_2$, $\bar q_1 + \bar q_2$.

**9. 1, 3, 2, 7, 6, 4 sayıcısı** (ekrandan, 01:50:00)
1, 3, 2, 7, 6, 4 sırasıyla sayan sayıcı için kaç bit çıkış ve kaç flip-flop gerekir? Kullanılmayan durumlar için neye bakılmalıdır?

> **Çözüm (derste verildi):** 3 bit çıkış; 6 durum için $\lceil \log_2 6 \rceil = 3$ flip-flop. Kullanılmayan 0 ve 5 durumlarından başlanınca sayıcının döngüye dönüp dönmediği (self-correcting) kontrol edilmelidir. Tam tasarım derste yapılmadı; yerine daha küçük 0, 2, 3 örneği çözüldü.

**10. 0, 2, 3 sayıcısı ve self-correcting** (derste sözlü, 01:50:38)
0 → 2 → 3 → 0 sayan sayıcıyı D flip-flop ile tasarlayın; sayıcı kendini düzeltir mi?

> **Çözüm (derste verildi):** 2 flip-flop, $Z_1 = q_1$, $Z_2 = q_2$, $D_1 = \bar q_2$, $D_2 = q_1 \bar q_2$. Don't care'ler 0 alındığından 01'den 00'a gidilir; sayıcı kendini düzeltir.

**11. 6–12 arası sayan sayıcı** (derste sözlü, 02:17:18; ekrandan, 02:20:00)
Enable ve load uçlu 4 bitlik senkron yukarı sayıcıyla 6 ile 12 arasında sayan sayıcı yapılabilir mi? 12'yi yakalamak için en basit fonksiyon nedir?

> **Çözüm (derste verildi):** Girişlere 0110 bağlanır, load'a 12'yi yakalayan fonksiyon bağlanır. 12'den büyük değerler don't care olduğundan $\bar Q_0 \bar Q_1 Q_2 Q_3$ yerine $Q_2 Q_3$ yeterlidir.

**12. Ripple sayıcıyı yukarı sayıcı yapmak** (derste sözlü, 02:37:04)
$J=K=1$ olan yükselen kenar tetiklemeli JK flip-flop'larla kurulan 3 bitlik ripple sayıcı hangi yönde sayar? Yukarı sayıcı yapmak için ne yapılabilir?

> **Çözüm (derste verildi):** Q'lardan okununca 0, 7, 6, 5, ... diye geri sayar. Çıkışlar $\bar Q$'lardan alınırsa ya da flip-flop'lar düşen kenar tetiklemeli yapılırsa yukarı sayar.

## Dersin Toparlaması

Bu derste ardışıl devre tasarım kalıbı iki örnekle pekiştirildi: JK flip-flop'tan T flip-flop elde etmek ve seri toplayıcı. İkincisinde girişlerin ve durum değişkenlerinin belirlenmesi, Mealy/Moore seçimi, durum diyagramından durum tablosuna, ters tanım bağıntılarıyla flip-flop girişlerine ve devre şemasına geçiş adım adım uygulandı. Ardından yazmaçlar flip-flop'ların $n$ bitlik genellemesi olarak tanımlandı. Paralel yüklemeli ve kaydırmalı yazmaçlar incelendi, ikisi tek bir $\overline{S}/L$ kontrolüyle birleştirildi ve bu yapı hem kapılarla hem 2'ye 1 MUX'larla tasarlandı.

Sayıcılar kısmında senkron tasarım mantığıyla keyfi sayıcılar kuruldu. Bütün durumları kullanan 3, 5, 1, 2 sayıcısı ile boşta durum bırakan 0, 2, 3 sayıcısı üzerinden self-correcting kavramı açıklandı. Hazır bir 4 bitlik sayıcıya load ve basit bir kapı eklenerek 6–12 aralığında sayma sağlandı. Son olarak asenkron ripple sayıcı kuruldu; sayma yönünün çıkışların Q ya da $\bar Q$'dan alınmasına ve tetikleme kenarına bağlı olduğu gösterildi. Hoca, ardışıl devre tasarım adımlarının sayıcı konusunda yeniden kullanılacağını ve pratik yapmanın önemini vurguladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
