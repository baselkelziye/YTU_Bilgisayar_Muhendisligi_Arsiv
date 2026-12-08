# Ders 10 Genişletilmiş Notu: Flip-Floplar, Uyarma Tabloları ve Ardışıl Devre Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ardışıl devrelerde hafıza birimleri
- 2. D flip-flop
- 3. SR flip-flop
- 4. JK flip-flop
- 5. T flip-flop
- 6. Zaman diyagramı örnekleri
- 7. JK flip-floptan D ve T flip-flop elde etme
- 8. Ana-uydu flip-flop
- 9. Tutucular (latch)
- 10. Ardışıl devre analizi
- 11. Örnek 1: D flip-floplu devrenin analizi
- 12. Örnek 2: JK flip-floplu devrenin analizi
- Örnek Sorular

## 1. Ardışıl devrelerde hafıza birimleri

Bir önceki derste ardışıl devrelere giriş yapılmıştı. Ardışıl devre kurabilmek için bir hafıza birimine ihtiyaç vardır ve bu birim, devrenin saklaması gereken durum sayısına göre seçilir. Durum sayısı azsa flip-floplar, saklayıcılar (register) ve tutucular (latch) kullanılır. Durum sayısı arttıkça sayıcılar, RAM, ROM ve programlanabilir ardışıl diziler devreye girer. Hafıza birimlerinin temel mantığını kurmak için en temel yapı birimi olan flip-floplarla başlanır.

Bir flip-flop bir bit saklar. Örneğin üç bit saklamak gerekiyorsa üç flip-flop yan yana kullanılır. Böylece üç bitlik bir saklama kapasitesi elde edilir ve bu üç bitle $2^3 = 8$ farklı durum kodlanabilir (ekrandan, 00:20:00). Saklayıcı, sayıcı, bellek ve özel amaçlı birimler flip-floplarla oluşturulur. Mikroişlemcilerde ve mikrodenetleyicilerde "bayrak" (flag) olarak adlandırılan değişkenler de flip-floplarda tutulur; hoca bunun ilerideki donanım derslerinde görüleceğini söyledi.

### 1.1 Flip-flopun genel yapısı

Bir flip-flopun iki çıkışı vardır: $Q$ ve $\overline{Q}$. Bu iki çıkış birbirinin tümleyenidir. Flip-floplar senkron elemanlardır, yani bir saat işareti uygulanır. Tetikleme birkaç biçimde olabilir: yükselen kenarda, düşen kenarda ya da seviyede (yüksek seviye ya da alçak seviye). Sembolde saat girişi küçük bir üçgenle gösterilir. Bu üçgenin önünde değil işareti (küçük daire) yoksa flip-flop yükselen kenarda tetiklenir.

Flip-floplar bir ya da iki girişli olabilir. Derste dört temel flip-flop işlendi: D, JK, SR ve T. Hangisinin kullanılacağı devrenin kullanım mantığına göre seçilir.

Girişteki değerlerin çıkışa yansıması için saat işareti kullanılır. Senkronlama anında (yükselen kenar, düşen kenar ya da seviyenin kabul edildiği an) girişteki değerler, flip-flopun geçiş fonksiyonundan geçirilerek çıkış üretilir.

Flip-flopların standart olarak "1 ile" (set) ve "0 ile" (reset) uçları da vardır. Bu iki uç, devrenin başlangıç koşullarını belirlemek için kullanılır (ekrandan, 00:20:00).

### 1.2 Zaman gösterimi

Saat işareti ilerlerken şu anki tetikleme anı $t$, bir sonraki tetikleme anı $t+1$ olarak adlandırılır. Bunu bir sonraki ayrık adım gibi düşünmek gerekir. Derste şu yazım kullanıldı:

- Şu anki çıkış: $y = Q(t)$.
- Bir sonraki çıkış: $Y = Q(t+1)$.

## 2. D flip-flop

D flip-flopun tek bir veri girişi ($D$), bir saat girişi ve $Q$, $\overline{Q}$ çıkışları vardır. Karakteristik denklemi şudur (ekrandan, 00:20:00):

$$Q(t+1) = D(t)$$

Yani şu anda girişte ne varsa bir sonraki tetiklemede çıkış o olur. Doğruluk tablosu:

| Giriş $D$ | Saat | $Q$ | $\overline{Q}$ |
|---|---|---|---|
| 0 | darbe | 0 | 1 |
| 1 | darbe | 1 | 0 |

Aynı davranış Karnaugh haritasıyla da gösterildi. Satırlar şu anki çıkış $y = Q(t)$, sütunlar $D(t)$, hücreler bir sonraki çıkış $Y$'dir. $D=0$ sütunu tamamen 0, $D=1$ sütunu tamamen 1 olduğu için $D=1$ sütunu tek grup olarak alınır ve

$$Y = D$$

bulunur. Bir sonraki çıkış, şu anki girişe eşittir.

### 2.1 D flip-flopun uyarma tablosu

Uyarma tablosu, şu anki çıkış $y$ ile bir sonraki çıkış $Y$ bilindiğinde girişe ne uygulandığını verir. Hoca bu tablonun özellikle analiz ve tasarımda kullanılacağını söyledi.

| $yY$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| $D$ | 0 | 1 | 1 | 0 |

Şu anki çıkış 0 ve bir sonraki çıkış da 0 ise $D$'ye 0 gelmiştir. 0'dan 1'e geçildiyse $D$'ye 1 gelmiştir. 1'de kalındıysa yine 1 gelmiştir. 1'den 0'a geçildiyse 0 gelmiştir.

> **Hocanın vurgusu:** Her flip-flop için iki şeyin bilinmesi gerekir: uyarma tablosu ve karakteristik denklem (burada $Y = D$). Diğer tablolar bunlardan türetilebilir.

## 3. SR flip-flop

SR flip-flopun adı Set ve Reset'ten gelir. İki girişli bir elemandır: $S$ ve $R$. Ayrıca saat girişi ve $Q$, $\overline{Q}$ çıkışları vardır. Tahtadaki denklemler (ekrandan, 00:30:00):

$$Y = yR' + S$$

$$R(t)\cdot S(t) = 0 \text{ için tanımlı}, \qquad R(t)\cdot S(t) = 1 \text{ için tanımsız}$$

Yani $S$ ve $R$ uçlarının ikisi birden 1 olursa durum tanımsızdır.

> **Ders sonrası not:** Tahtadaki satırda $Q(t+1) = Q(t)R(t) + S(t)$ yazılmış görünüyor; $R$'nin üzerindeki tümleme işareti eksik. Doğrusu, hemen üstündeki ve Karnaugh haritasından çıkan $Q(t+1) = Q(t)\overline{R(t)} + S(t)$ ifadesidir.

### 3.1 Doğruluk tablosu

| $S$ | $R$ | Saat | $Q$ | $\overline{Q}$ |
|---|---|---|---|---|
| 0 | 0 | darbe | $Q$ | $\overline{Q}$ |
| 0 | 1 | darbe | 0 | 1 |
| 1 | 0 | darbe | 1 | 0 |
| 1 | 1 | darbe | tanımsız | tanımsız |

$SR = 00$ iken $R\cdot S = 0$ olduğundan tanımlı bölgededir ve saat geldiğinde durum korunur: o anki çıkış 1 ise 1, 0 ise 0 kalır. $SR = 01$ iken reset ucu 1 olmuştur; saat geldiğinde çıkış sıfırlanır ve $\overline{Q}$ 1 olur. $SR = 10$ iken set ucu 1'dir; çıkış 1 olur. Kısaca reset birlenirse çıkış 0, set birlenirse çıkış 1 olur. $SR = 11$ tanımsızdır. Bu yüzden tasarımda $S$ ve $R$ uçlarına aynı anda 1 uygulanmamalıdır.

### 3.2 Karnaugh haritası

Satırlar $y$, sütunlar $SR$ ($00, 01, 11, 10$ sırasıyla), hücreler $Y$:

| $y \backslash SR$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 0 | 0 | 0 | $\phi$ | 1 |
| 1 | 1 | 0 | $\phi$ | 1 |

$SR=00$ sütununda $Y = y$ (durum korunuyor). $SR=01$ sütununda $y$ ne olursa olsun $Y=0$. $SR=10$ sütununda $y$ ne olursa olsun $Y=1$. $SR=11$ tanımsız olduğu için önemsiz ($\phi$) kabul edilir. Önce $11$ ve $10$ sütunlarından dört hücrelik komşuluk alınır: $S$. Sonra alt satırdaki $00$ ve $11$ hücrelerinden ikili komşuluk alınır: $R'y$. Sonuç (ekrandan, 00:30:00):

$$Y = S + R'y$$

Bu, baştaki tanımla aynıdır.

### 3.3 SR uyarma tablosu

Hoca bu tabloyu adım adım kurdu:

- $y=0$, $Y=0$: Durumun 0 kalması için ya $SR=00$ uygulanmıştır (durum korunur) ya da $SR=01$ uygulanmıştır (reset). İki durumda da $S=0$ kesindir, $R$ ise 0 ya da 1 olabilir. Sonuç: $0\phi$.
- $y=0$, $Y=1$: 0'dan 1'e geçişi yalnızca set sağlar. $SR=00$ durumu korurdu, $SR=01$ sıfırlardı. Sonuç: $10$.
- $y=1$, $Y=1$: Durumun korunması için $SR=00$, çıkışın set edilmesi için $SR=10$ uygulanmış olabilir. $R=0$ kesin, $S$ önemsiz. Sonuç: $\phi 0$.
- $y=1$, $Y=0$: 1'den 0'a geçişi yalnızca reset sağlar. Sonuç: $01$.

| $yY$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| $SR$ | $0\phi$ | $10$ | $\phi 0$ | $01$ |

(ekrandan, 00:40:00). Hoca tabloyu kurarken bir sütunu önce yanlış yazdı ve düzeltti; tahtadaki son hâli yukarıdakidir.

> **Hocanın vurgusu:** Bilinmesi gereken bu uyarma tablosu ve temel doğruluk tablosudur. Hepsi birbirinden üretilir.

## 4. JK flip-flop

JK flip-flop, SR flip-flopun tanımsız olan $11$ durumunu ortadan kaldırır. O da iki girişlidir: $J$ ve $K$. Saat girişi ve $Q$, $\overline{Q}$ çıkışları vardır. Karakteristik denklemi (ekrandan, 00:40:00):

$$Q(t+1) = Q(t)\,\overline{K(t)} + \overline{Q(t)}\,J(t)$$

### 4.1 Doğruluk tablosu

| $J$ | $K$ | Saat | $Q$ | $\overline{Q}$ |
|---|---|---|---|---|
| 0 | 0 | darbe | $Q$ | $\overline{Q}$ |
| 0 | 1 | darbe | 0 | 1 |
| 1 | 0 | darbe | 1 | 0 |
| 1 | 1 | darbe | $\overline{Q}$ | $Q$ |

$J$'yi set, $K$'yı reset gibi düşünmek yeterlidir. $00$ durumu korur, $01$ çıkışı sıfırlar, $10$ çıkışı birler. $11$ durumunda ise çıkış tersine çevrilir: o anda çıkış 1 ise saat darbesiyle 0 olur, 0 ise 1 olur.

**Soru:** Bir öğrenci doğruluk tablosunun çıkış sütununa neden $Q$ ve $\overline{Q}$ yazıldığını sordu. **Cevap:** Asıl çıkış $Q$'dur, $\overline{Q}$ onun tersidir. Tabloda yalnız $Q$'ya bakmak yeterlidir. $JK=00$ satırındaki "$Q$", şu anki çıkış (0 ya da 1) neyse $t+1$ anında da onun devam ettiği anlamına gelir. $JK=11$ satırındaki "$\overline{Q}$" ise çıkışın tersine döndüğünü gösterir: örneğin çıkış 1 iken $J$ ve $K$ 1'deyken saat darbesi gelirse $Q$ 0'a döner.

### 4.2 Karnaugh haritası

| $y \backslash JK$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 0 | 0 | 0 | 1 | 1 |
| 1 | 1 | 0 | 0 | 1 |

$JK=00$ sütununda $y$ korunur, $01$'de sıfırlanır, $10$'da birlenir, $11$'de tersine döner. Üst satırdaki $11$ ve $10$ hücrelerinden $Jy'$, alt satırdaki $00$ ve $10$ hücrelerinden $K'y$ çıkar:

$$Y = Jy' + K'y$$

Bu da karakteristik denklemin aynısıdır.

> **Hocanın vurgusu:** Önemli olan her flip-flopun davranış biçimini bilmektir; D'de, SR'de ve JK'da bu böyledir.

### 4.3 JK uyarma tablosu

- $y=0$, $Y=0$: Ya $JK=00$ (koru) ya da $JK=01$ (reset) uygulanmıştır. $J=0$ kesin, $K$ önemsiz: $0\phi$.
- $y=0$, $Y=1$: Ya $JK=10$ (set) ya da $JK=11$ (tersine çevir) uygulanmıştır. $J=1$ kesin, $K$ önemsiz: $1\phi$.
- $y=1$, $Y=1$: Ya $JK=00$ (koru) ya da $JK=10$ (set) uygulanmıştır. $K=0$ kesin: $\phi 0$.
- $y=1$, $Y=0$: Ya $JK=01$ (reset) ya da $JK=11$ (tersine çevir) uygulanmıştır. $K=1$ kesin: $\phi 1$.

| $yY$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| $JK$ | $0\phi$ | $1\phi$ | $\phi 0$ | $\phi 1$ |

(ekrandan, 00:50:00)

Hoca JK'yı şöyle özetledi: JK, SR'nin $11$ durumunu kullanılabilir hâle getirir; bu durumda şu anki çıkışın tersi alınır.

## 5. T flip-flop

T, "toggle" yani tersine çevirme anlamındadır: biti 1'den 0'a ya da 0'dan 1'e çevirir. $T$ 0 kaldığı sürece durum değişmez. $T$ 1 olunca durum değişmeye başlar. Tek girişli bir flip-floptur. Karakteristik denklemi (ekrandan, 00:50:00):

$$Q(t+1) = Q(t) \oplus T(t)$$

| $T$ | Saat | $Q$ | $\overline{Q}$ |
|---|---|---|---|
| 0 | darbe | $Q$ | $\overline{Q}$ |
| 1 | darbe | $\overline{Q}$ | $Q$ |

Karnaugh haritasında ($y$ satırlar, $T$ sütunlar) $T=0$ sütunu $y$'nin aynısı ($0, 1$), $T=1$ sütunu tersidir ($1, 0$). Buradan

$$Y = Ty' + T'y = T \oplus y$$

bulunur. Yani $T$ ile $y$ birbirinden farklıysa çıkış 1, aynıysa 0 olur. Bu, baştaki tanımın aynısıdır (ekrandan, 00:55:00).

## 6. Zaman diyagramı örnekleri

Aradan sonra hoca D ve JK flip-flopların zaman içinde nasıl çalıştığını gösteren iki örnek çizdi. İki örnekte de altı saat darbesi vardır, flip-floplar yükselen kenarda tetiklenir ve tetikleme anları $t, t+1, \dots, t+5$ olarak adlandırılır.

### 6.1 D flip-flop örneği

$D$ girişinin tetikleme anlarındaki değerleri sırasıyla $0, 0, 1, 1, 0, 0$'dır ($D$, $t+2$'den hemen önce 1'e çıkıp iki saat darbesi boyunca 1 kalır, sonra 0'a düşer). Başlangıçta $Q = 0$ kabul edilir. Her tetiklemede $Q$, o anki $D$ değerini alır (ekrandan, 01:10:00):

| An | $t$ | $t+1$ | $t+2$ | $t+3$ | $t+4$ | $t+5$ |
|---|---|---|---|---|---|---|
| $D$ | 0 | 0 | 1 | 1 | 0 | 0 |
| Tetiklemeden sonra $Q$ | 0 | 0 | 1 | 1 | 0 | 0 |
| $\overline{Q}$ | 1 | 1 | 0 | 0 | 1 | 1 |

$t$ ve $t+1$ anlarında $D=0$ olduğu için $Q$ 0'da kalır. $t+2$'de $D=1$ olduğu için $Q$ 1'e çıkar ve $t+3$'te de 1 kalır. $t+4$'te $D$ 0'a düştüğü için $Q$ da 0'a iner ve $t+5$'te 0 kalır. $\overline{Q}$ her zaman $Q$'nun tersi olarak çizilir.

### 6.2 JK flip-flop örneği

$J$ ve $K$ girişlerinin tetikleme anlarındaki değerleri aşağıdaki gibidir. $K$ girişi iki tetikleme arasında birkaç kez değişmiştir, ama yalnız tetikleme anındaki değer önemlidir (ekrandan, 01:15:00). Başlangıçtaki $Q$ değeri 0 ya da 1 olabilir; ilk tetiklemede $JK=01$ olduğu için önemi yoktur.

| An | $t$ | $t+1$ | $t+2$ | $t+3$ | $t+4$ | $t+5$ |
|---|---|---|---|---|---|---|
| $JK$ | 01 | 10 | 11 | 11 | 10 | 01 |
| İşlem | reset | set | tersine | tersine | set | reset |
| Tetiklemeden sonra $Q$ | 0 | 1 | 0 | 1 | 1 | 0 |

Adım adım: $t$'de $JK=01$ çıkışı sıfırlar. $t+1$'de $JK=10$ çıkışı 1 yapar. $t+2$'de $JK=11$, o anda çıkış 1 olduğu için onu 0'a çevirir. $t+3$'te yine $JK=11$, bu kez 0 olan çıkışı 1'e çevirir. $t+4$'te $JK=10$, geçmiş değere bakmadan çıkışı 1 yapar. $t+5$'te $JK=01$, çıkışı 0'a çeker. $\overline{Q}$ bunun tersidir. Sonuçlar python ile doğrulandı.

> **Hocanın vurgusu:** Çıkıştaki değişimler yalnızca saat darbesinin tetikleme anlarında olur. JK girişlerinde arada olan değişimlerin hiçbir önemi yoktur; önemli olan senkron andaki değerlerdir.

## 7. JK flip-floptan D ve T flip-flop elde etme

Tahtaya yazılan soru: "JK FF ile T ve D tipi FF yapmak mümkün müdür?" (ekrandan, 01:20:00). Hoca cevabı JK doğruluk tablosuna bakarak kurdu.

**D flip-flop:** D tipinde bir sonraki çıkış, o anki girişe eşittir. JK tablosunda $J$ ile $K$'nın birbirinin tersi olduğu satırlara ($01$ ve $10$) bakılınca bir sonraki çıkışın $J$'deki değerin aynısı olduğu görülür. O hâlde $J$ girişine $D$ verilir, $K$ girişine de $D$'nin tersi bir değil kapısı üzerinden verilir. $D=0$ ise $K=1$ olur ve çıkış 0 olur; $D=1$ ise $K=0$ olur ve çıkış 1 olur. Tek şart $K$'nın $J$'nin tersi olmasıdır.

**T flip-flop:** JK tablosunda $J$ ile $K$'nın aynı değeri aldığı satırlara ($00$ ve $11$) bakılır. $00$'da çıkış korunur, $11$'de tersine çevrilir. Bu tam olarak T flip-flopun davranışıdır. O hâlde $J$ ve $K$ uçları birleştirilir (kısa devre edilir) ve bu ortak uç $T$ olarak kullanılır. $T=0$ iken $JK=00$ olur ve $Q$ korunur; $T=1$ iken $JK=11$ olur ve durum tersine döner.

Böylece elimizdeki JK flip-floplarla hem D hem T flip-flop elde etmek mümkündür.

## 8. Ana-uydu flip-flop

Hoca, flip-flopların yalnız saatin yükselen kenarlarında çalıştığını düşünerek ana-uydu (master-slave) yapısını anlattı. İki flip-flop vardır. Saat işareti $A$, birinci flip-flopa doğrudan, ikinci flip-flopa bir değil kapısı üzerinden verilir. Birincisine ana (master) flip-flop, ikincisine uydu (slave) flip-flop denir (ekrandan, 01:25:00).

İkinci flip-flopun saati $B = \overline{A}$ olduğu için onun yükselen kenarları, $A$'nın düşen kenarlarına denk gelir. Saat periyodu $T$ ve darbe genişliği $T/2$ alınırsa üstteki flip-flop $A$'nın yükselen kenarında, alttaki ise $T/2$ zaman sonra tetiklenir. Hoca bu yapının özellikle hız uygulamalarında kullanıldığını söyledi: iki flip-floptan $Q_1$ ve $Q_2$ çıkışları alınır, değişimler bir sonraki $T$'yi beklemez, $T/2$ sonra da değişim olur. $T = 1/F$ ise

$$\frac{1}{T/2} = 2F$$

olur ve hocaya göre çalışma frekansı iki katına çıkar, bir saat çevriminde iki iş yapılabilir. Hoca bu yapıyı bir kavram olarak bilinmesi için anlattığını belirtti.

> **Ders sonrası not:** Ders kitaplarında ana-uydu yapının asıl amacı büyük olasılıkla şöyle anlatılır: ana flip-flop saatin bir yarısında girişi alır, uydu flip-flop diğer yarısında bunu çıkışa aktarır. Böylece çıkış bir saat çevriminde yalnız bir kez değişir ve çıkışın girişe geri beslendiği devrelerde yarış (race) sorunu önlenir. "Çalışma frekansını iki katına çıkarma" yorumu hocanın kendi açıklamasıdır.

## 9. Tutucular (latch)

Flip-flopların yanında tutucular da kullanılır. En bilinen tutucu SR tutucudur ve SR flip-flopun çalışma mantığıyla çalışır. Bu yapılar daha ucuza mal edilir. Hoca tutucunun NOR kapılarıyla yapılabildiğini söyledi, ancak tahtada çıkışı değil işaretli VE kapılarıyla (NAND) çizdi: üst kapının girişleri $S$ ve $\overline{Q}$, alt kapının girişleri $R$ ve $Q$'dur. Çıkışlar birbirinin tersidir (ekrandan, 01:30:00):

$$Q = \overline{S\,\overline{Q}}, \qquad \overline{Q} = \overline{R\,Q}$$

İkisi birleştirilince:

$$Q = \overline{S \cdot \overline{R\,Q}}$$

Hoca sonra $Q(t)=1$ ve $Q(t)=0$ durumlarını ayrı ayrı inceledi ve tahtaya şu tabloyu yazdı:

| $SR$ | Tahtadaki $Q(t+1)$ |
|---|---|
| 00 | tanımsız (iki çıkış birbiriyle uyumsuz olur) |
| 01 | 0 |
| 10 | 1 |
| 11 | $Q(t)$ (durum korunur) |

$Q(t)=0$ için de aynı sonuçlar söylendi: $SR=00$ yine tanımsızdır ve bu durumun oluşmasına izin verilmemelidir.

> **Ders sonrası not:** Tahtadaki denklemlerle $SR=01$ ($S=0$, $R=1$) iken $Q = \overline{0 \cdot \overline{Q}} = 1$ olur; $SR=10$ ($S=1$, $R=0$) iken $\overline{Q} = \overline{0\cdot Q} = 1$, dolayısıyla $Q=0$ olur. Yani bu NAND tutucuda $01$ satırı 1, $10$ satırı 0 vermelidir; girişler aktif-düşüktür ($S=0$ birler, $R=0$ sıfırlar). Python ile bütün giriş ve başlangıç durumları denenerek kontrol edildi. Tanımsız $00$ (iki çıkış da 1) ve koruyan $11$ satırları doğrudur.

> **Ek bilgi (derste anlatılmadı):** NOR kapılarıyla kurulan SR tutucuda girişler aktif-yüksektir: $SR=10$ birler, $SR=01$ sıfırlar, $SR=00$ korur, $SR=11$ yasaktır. NAND ile kurulan tutucu bunun aktif-düşük karşılığıdır. Bu yüzden NAND tutucu çoğu kaynakta $\overline{S}\,\overline{R}$ tutucu diye adlandırılır.

## 10. Ardışıl devre analizi

Ardışıl devrelerin kombinezonsal kısımlardan ve hafıza birimlerinden oluştuğu, Mealy ve Moore makinelerinin olduğu ve hafıza birimlerinin nasıl kullanıldığı artık bilinmektedir. Bundan sonraki iki iş şudur:

- **Analiz:** Çizilmiş bir ardışıl devre verilir. Devrenin nasıl çalıştığı, hangi durumları sakladığı ve ne iş yaptığı (fonksiyonu) bulunur. Bu derste analiz işlendi.
- **Sentez:** Bir problem verilir. Durumlar bizim tarafımızdan oluşturulur ve bu durumlardan problemi çözen flip-floplu devre kurulur. Hoca sentezin iki hafta sonra işleneceğini söyledi.

Analiz adımları:

1. Flip-flop (ya da durum saklama birimi) girişlerine ve devre çıkışlarına ait Boole fonksiyonları devreye bakılarak yazılır.
2. Flip-flopların geçiş fonksiyonları kullanılarak bir sonraki durum fonksiyonları elde edilir.
3. Durum tablosu oluşturulur.
4. Durum diyagramı çizilir.

(ekrandan, 01:35:00). Hoca, durum saklama biriminin flip-flop dışında tutucu, RAM ya da ROM da olabileceğini, bunun problemin yapısına bağlı olduğunu belirtti. Bu adımları öğrenmenin en iyi yolu örnekler üzerinden gitmektir.

## 11. Örnek 1: D flip-floplu devrenin analizi

### 11.1 Devre

Devrede iki D flip-flop vardır: D-FF$_0$ düşük anlamlı biti (LSB, $Q_0$), D-FF$_1$ yüksek anlamlı biti (MSB, $Q_1$) tutar. İki flip-flop olduğu için 2 bit ve toplam 4 durum vardır. Saatler ortaktır. $Q_0$ ve $Q_1$ çıkışları bir NAND kapısına girer ve bu kapının çıkışı devrenin çıkışı $Z$'dir. Dışarıdan bir $X$ girişi vardır. $X$ ile $Z$ bir VE kapısına girer, çıkışı $D_0$'a gider. $X$ ile $Z$ ayrıca bir VEYA kapısına girer, çıkışı $D_1$'e gider (ekrandan, 01:45:00).

### 11.2 Adım 1: Boole fonksiyonları

$$D_0 = X\cdot Z = X\cdot\overline{Q_1Q_0}$$

$$D_1 = X + Z = X + \overline{Q_1Q_0}$$

$$Z = \overline{Q_1Q_0}$$

### 11.3 Adım 2: Flip-flop girişleri ve bir sonraki durumlar

Simgesel durumlar $d_0, d_1, d_2, d_3$; kodları $Q_1Q_0$ olarak $00, 01, 10, 11$'dir. Her satır için $X=0$ ve $X=1$ ayrı ayrı hesaplanır.

İlk satırın hesabı hocanın anlatımıyla: $Q_1Q_0 = 00$ iken $\overline{Q_1Q_0} = 1$'dir. $X=0$ için $D_0 = 0\cdot 1 = 0$, $D_1 = 0 + 1 = 1$. $X=1$ için $D_0 = 1\cdot 1 = 1$, $D_1 = 1 + 1 = 1$. $D_1$'de $Z=1$ olduğu sürece $X$'in hiçbir önemi yoktur; $D_0$ ise $X$'e eşittir. $Q_1Q_0 = 11$ olduğunda $Z = 0$ olur; bu durumda $D_0 = 0$ ve $D_1 = X$ olur.

D flip-flopta $Y = D$ olduğu için bir sonraki durum ($Q_1^+Q_0^+$) doğrudan flip-flop girişlerinin aynısıdır; tablo olduğu gibi taşınır (ekrandan, 01:50:00 ve 02:00:00):

| Durum | $Q_1Q_0$ | $D_1D_0$ ($X=0$) | $D_1D_0$ ($X=1$) | $Q_1^+Q_0^+$ ($X=0$) | $Q_1^+Q_0^+$ ($X=1$) | $Z$ |
|---|---|---|---|---|---|---|
| $d_0$ | 00 | 10 | 11 | 10 | 11 | 1 |
| $d_1$ | 01 | 10 | 11 | 10 | 11 | 1 |
| $d_2$ | 10 | 10 | 11 | 10 | 11 | 1 |
| $d_3$ | 11 | 00 | 10 | 00 | 10 | 0 |

Çıkış sütunu $Z = \overline{Q_1Q_0}$'dan doğrudan yazılır: yalnız $11$ satırında 0, diğerlerinde 1.

### 11.4 Adım 3: Durum tablosu

| Şimdiki durum $y$ | Sonraki durum $Y$ ($X=0$) | Sonraki durum $Y$ ($X=1$) | Çıkış $Z$ |
|---|---|---|---|
| $d_0$ | $d_2$ | $d_3$ | 1 |
| $d_1$ | $d_2$ | $d_3$ | 1 |
| $d_2$ | $d_2$ | $d_3$ | 1 |
| $d_3$ | $d_0$ | $d_2$ | 0 |

### 11.5 Adım 4: Durum diyagramı

Oklar "giriş/çıkış" yani $X/Z$ biçiminde etiketlenir (ekrandan, 02:00:00):

- $d_0$: $X=0$ ile $d_2$'ye ($0/1$), $X=1$ ile $d_3$'e ($1/1$).
- $d_1$: $X=0$ ile $d_2$'ye ($0/1$), $X=1$ ile $d_3$'e ($1/1$).
- $d_2$: $X=0$ ile kendi üzerine kapanır ($0/1$), $X=1$ ile $d_3$'e ($1/1$).
- $d_3$: $X=0$ ile $d_0$'a ($0/0$), $X=1$ ile $d_2$'ye ($1/0$).

Bütün tablo python ile doğrulandı. Hoca, sentezde bu sıranın tersine gidileceğini anlattı: önce problemden durum diyagramı tasarlanacak, sonra yavaş yavaş devre kurulacaktır. Analizde ise devreden durum diyagramına gidilmiştir.

## 12. Örnek 2: JK flip-floplu devrenin analizi

### 12.1 Devre ve Boole fonksiyonları

İki JK flip-flop vardır: JK$_0$ düşük anlamlı biti (LSB, $Q_0$), JK$_1$ yüksek anlamlı biti (MSB, $Q_1$) tutar. Devre tahtadan şöyle okunur (ekrandan, 02:15:00):

- $X$ bir değil kapısından geçer; $\overline{X}$ ile $\overline{Q_1}$ bir VEYA kapısına girer ve çıkışı $J_0$'dır.
- $K_0$ doğrudan $Q_1$'e bağlıdır.
- $J_1$ doğrudan $Q_0$'a bağlıdır.
- $\overline{X}$ ile $\overline{Q_0}$ bir VE kapısına girer ve çıkışı $K_1$'dir.
- $\overline{Q_1}$ ile $Q_0$ bir VE kapısına girer ve çıkışı $Z$'dir.

$$J_0 = \overline{X} + \overline{Q_1}, \qquad K_0 = Q_1$$

$$J_1 = Q_0, \qquad K_1 = \overline{X}\,\overline{Q_0}$$

$$Z = \overline{Q_1}\,Q_0$$

### 12.2 Flip-flop girişleri

İki flip-flop, dört durum vardır: $d_0=00$, $d_1=01$, $d_2=10$, $d_3=11$ ($Q_1Q_0$). Hoca girişleri sütun sütun doldurdu:

- $J_1 = Q_0$ olduğu için $X$'ten bağımsızdır: sırasıyla $0, 1, 0, 1$.
- $K_1 = \overline{X}\,\overline{Q_0}$: $X=0$ iken $\overline{X}=1$ olduğundan $K_1 = \overline{Q_0}$, yani $1, 0, 1, 0$. $X=1$ iken $\overline{X}=0$ olduğundan $K_1$ her satırda 0'dır.
- $K_0 = Q_1$: sırasıyla $0, 0, 1, 1$.
- $J_0 = \overline{X} + \overline{Q_1}$: $X=0$ iken $\overline{X}=1$ olduğundan her satırda 1'dir. $X=1$ iken $J_0 = \overline{Q_1}$, yani $1, 1, 0, 0$.

### 12.3 Bir sonraki durumlar

JK doğruluk tablosu hatırlanır: $00 \to Q$, $01 \to 0$, $10 \to 1$, $11 \to \overline{Q}$. Her flip-flop kendi şu anki değeri ve kendi $JK$ girişiyle ayrı ayrı değerlendirilir. Örneğin $d_0$ satırında $X=0$ iken $Q_1 = 0$ ve $J_1K_1 = 01$ olduğu için $Q_1^+ = 0$ olur; $Q_0 = 0$ ve $J_0K_0 = 10$ olduğu için $Q_0^+ = 1$ olur.

Tahtadaki tam tablo (ekrandan, 02:35:00):

| Durum | $Q_1Q_0$ | $J_1K_1$ / $J_0K_0$ ($X=0$) | $J_1K_1$ / $J_0K_0$ ($X=1$) | $Q_1^+Q_0^+$ ($X=0$) | $Q_1^+Q_0^+$ ($X=1$) | $Z$ |
|---|---|---|---|---|---|---|
| $d_0$ | 00 | 01 / 10 | 00 / 10 | 01 | 01 | 0 |
| $d_1$ | 01 | 10 / 10 | 10 / 10 | 11 | 11 | 1 |
| $d_2$ | 10 | 01 / 11 | 00 / 01 | 01 | 10 | 0 |
| $d_3$ | 11 | 10 / 11 | 10 / 01 | 10 | 10 | 0 |

Hoca tabloyu doldururken bir yerde yanlış satıra baktığını fark edip düzeltti. $Z = \overline{Q_1}Q_0$ yalnız $d_1$ satırında 1 verir.

**Soru:** Bir öğrenci, $d_2$ durumunda $X=1$ iken $Q_1^+$'nın neden 1 olduğunu sordu. **Cevap:** Hoca tabloyu birlikte kontrol etti. $d_2$'de $Q_1 = 1$'dir ve $X=1$ iken $J_1K_1 = 00$'dır; $00$ durumu koruduğu için $Q_1^+ = 1$ kalır. $Q_0 = 0$ ve $J_0K_0 = 01$ olduğu için $Q_0^+ = 0$ olur. Sonuç $10$, yani $d_2$ doğrudur. Öğrenci de karıştırdığını kabul etti.

### 12.4 Durum tablosu

| Şimdiki durum $y$ | Sonraki durum $Y$ ($X=0$) | Sonraki durum $Y$ ($X=1$) | Çıkış $Z$ |
|---|---|---|---|
| $d_0$ | $d_1$ | $d_1$ | 0 |
| $d_1$ | $d_3$ | $d_3$ | 1 |
| $d_2$ | $d_1$ | $d_2$ | 0 |
| $d_3$ | $d_2$ | $d_2$ | 0 |

(ekrandan, 02:40:00). Bütün tablo python ile doğrulandı.

### 12.5 Durum diyagramı

$d_0$ ve $d_1$ ile $d_3$ durumlarında $X$ ne olursa olsun aynı yere gidildiği için bu oklar "$-$" (önemsiz giriş) ile tek okla gösterilir (ekrandan, 02:40:00):

- $d_0 \to d_1$, etiket $-/0$.
- $d_1 \to d_3$, etiket $-/1$.
- $d_2 \to d_1$, etiket $0/0$.
- $d_2 \to d_2$ (kendi üzerine), etiket $1/0$.
- $d_3 \to d_2$, etiket $-/0$.

Hoca, durum diyagramından devrenin ne yaptığının analizinin daha rahat oturtulabildiğini söyledi. Bu örnekte az sayıda durum vardı. Flip-flop sayısı arttıkça (örneğin 3 flip-flop için 8 durum) daha çok durumla uğraşmak gerekir. Hiçbir geçişin olmadığı durumlar diyagramdan silinir.

## Örnek Sorular

**Soru 1** (ekrandan, 01:10:00 ve derste sözlü, 01:03:39): Yükselen kenarda tetiklenen bir D flip-flopun $D$ girişi altı tetikleme anında sırasıyla $0, 0, 1, 1, 0, 0$ değerlerini alıyor. $Q$ başlangıçta 0 ise $Q$ ve $\overline{Q}$ çıkışlarını çiziniz.

> **Çözüm:** Her tetiklemede $Q = D$ olur: $Q = 0, 0, 1, 1, 0, 0$; $\overline{Q} = 1, 1, 0, 0, 1, 1$.

**Soru 2** (ekrandan, 01:15:00): Yükselen kenarda tetiklenen bir JK flip-flopun altı tetikleme anındaki girişleri $JK = 01, 10, 11, 11, 10, 01$'dir. $Q$ çıkışını çiziniz.

> **Çözüm:** reset, set, tersine, tersine, set, reset işlemleriyle $Q = 0, 1, 0, 1, 1, 0$ olur. İki tetikleme arasındaki giriş değişimleri çıkışı etkilemez.

**Soru 3** (ekrandan, 01:20:00): JK FF ile T ve D tipi FF yapmak mümkün müdür?

> **Çözüm:** Evet. $J = D$, $K = \overline{D}$ bağlanırsa D flip-flop elde edilir, çünkü $J$ ile $K$ birbirinin tersiyken çıkış $J$'ye eşittir. $J$ ve $K$ birleştirilip $T$ yapılırsa T flip-flop elde edilir, çünkü $00$ korur, $11$ tersine çevirir.

**Soru 4** (ekrandan, 01:45:00): Girişleri $D_0 = X\cdot Z$, $D_1 = X + Z$ ve çıkışı $Z = \overline{Q_1Q_0}$ olan iki D flip-floplu devrenin durum tablosunu ve durum diyagramını çıkarınız.

> **Çözüm:** Bölüm 11'deki tablo: $d_0 \to (d_2, d_3)$, $d_1 \to (d_2, d_3)$, $d_2 \to (d_2, d_3)$ ve bu üç durumda $Z=1$; $d_3 \to (d_0, d_2)$ ve $Z=0$ (parantez içinde sırasıyla $X=0$ ve $X=1$ için sonraki durum).

**Soru 5** (ekrandan, 02:15:00): $J_0 = \overline{X} + \overline{Q_1}$, $K_0 = Q_1$, $J_1 = Q_0$, $K_1 = \overline{X}\,\overline{Q_0}$, $Z = \overline{Q_1}Q_0$ olan iki JK flip-floplu devrenin durum tablosunu ve durum diyagramını çıkarınız.

> **Çözüm:** Bölüm 12'deki tablo: $d_0 \to d_1$ ($Z=0$), $d_1 \to d_3$ ($Z=1$), $d_2 \to d_1$ ($X=0$) ya da $d_2$ ($X=1$) ($Z=0$), $d_3 \to d_2$ ($Z=0$).

## Dersin Toparlaması

Bu derste ardışıl devrelerin temel hafıza birimi olan flip-floplar ayrıntılı olarak işlendi. D, SR, JK ve T flip-flopların her biri için sembol, doğruluk tablosu, Karnaugh haritasından çıkan karakteristik denklem ($Y = D$, $Y = S + R'y$, $Y = Jy' + K'y$, $Y = T \oplus y$) ve uyarma tablosu kuruldu. Zaman diyagramı örnekleriyle çıkışın yalnız tetikleme anlarında değiştiği gösterildi. JK flip-flopun uygun bağlantılarla D ve T flip-flopa dönüştürülebildiği, ana-uydu yapısı ve tutucular da kısaca anlatıldı.

Dersin ikinci yarısında ardışıl devre analizi başladı: devreden Boole fonksiyonları yazılır, flip-flop geçiş fonksiyonlarıyla bir sonraki durumlar bulunur, durum tablosu ve durum diyagramı çıkarılır. Biri D, biri JK flip-floplu iki devre bu adımlarla çözüldü. Hoca bir sonraki adımın sentez olacağını söyledi: problemden durum diyagramı tasarlanacak ve oradan devre kurulacaktır. Bunu yaparken bu derste kurulan uyarma tabloları kullanılacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
