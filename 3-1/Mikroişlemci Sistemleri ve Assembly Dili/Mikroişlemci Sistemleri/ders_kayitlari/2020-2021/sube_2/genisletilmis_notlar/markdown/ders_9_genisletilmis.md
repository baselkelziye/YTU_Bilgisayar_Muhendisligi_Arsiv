# Ders 9 Genişletilmiş Notu: 8254 Programlanabilir Zamanlayıcı, Kontrol Kelimesi ve Mod 0-2

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. 8254 Programlanabilir Aralık Zamanlayıcısına Giriş
- 2. Temel Özellikler: Üç Sayıcı, 16 Bit, Altı Mod, 8 MHz
- 3. Saat Frekansı ile Sayma Süresi Arasındaki İlişki
- 4. 8254'ün PC'de Kullanımı
- 5. Uçlar ve Adresleme
- 6. Kontrol Kelimesi (Control Word)
- 7. Programlama Örnekleri ve Çıkış Frekansı Hesabı
- 8. Modlara Genel Bakış
- 9. Mod 0: Sayma Sonunda Kesme
- 10. Mod 1: GATE ile Tetiklenen Sayma
- 11. Mod 2: Darbe Üreteci
- 12. Sayıcıları Ardışık Bağlama
- 13. Mod 1 Çıkışını GATE'e Bağlama Sorusu
- Örnek Sorular

## 1. 8254 Programlanabilir Aralık Zamanlayıcısına Giriş

Bu derste yeni bir entegre ele alındı: 8254 Programmable Interval Timer (PIT), yani programlanabilir aralık zamanlayıcısı. Önceki derslerde giriş/çıkış denetleyicisi ve USART gibi entegrelerin uç yapısı, iç yapısı, kontrol kelimesi ve modları incelenmişti. 8254 de aynı sırayla incelenir. Hoca bu konuyla kesmelere yavaş yavaş girildiğini, 8254'ün de aslında zamanlayıcı tabanlı bir kesme devresi olduğunu söyledi. Konu bu derste bitmez; Mod 3, 4, 5 ve bir örnek sonraki derse kalır.

Slayttaki tanıma göre 8254 temelde yazılım kontrollü, kesin ve doğru zaman gecikmeleri oluşturmak için kullanılır. Ayrıca olay sayıcı, gerçek zamanlı saat (Real Time Clock), kare dalga üreteci, karmaşık dalga üreteci ve "digital one shot" işlemleri için de kullanılır (ekrandan, 00:20:00).

"Yazılım kontrollü" ifadesinin anlamı şudur: Entegrenin içine bir sayı yazılır. Entegre bu sayıyı her adımda bir azaltarak sıfıra doğru iner ve sıfıra ulaşınca bir kesme oluşturur. Bu kesme, sistemin başka bir kesmesi gibi kullanılabilir. Kesmenin ne zaman oluşacağı, yazılımın yüklediği sayı ile belirlenir.

Kesme üretmek tek kullanım değildir. Bir olayı saymak için de kullanılabilir. Kare dalga üretmek için de kullanılabilir, çünkü kare dalga belli bir sayıdan sonra işaretin değişmesi demektir. Bilgisayarlardaki gerçek zamanlı saatlerde de bu tür bir sayıcı kullanılır.

## 2. Temel Özellikler: Üç Sayıcı, 16 Bit, Altı Mod, 8 MHz

Slayttaki özellikler şunlardır (ekrandan, 00:25:00):

- 3 bağımsız, 16 bitlik programlanabilir sayıcı vardır.
- Her sayıcı 6 farklı moddan birinde programlanabilir.
- 8 MHz frekansına kadar saat girişinde çalışabilir.

### 2.1 Aşağı sayan sayıcılar

Entegrenin içindeki üç sayıcı birbirinden bağımsızdır. Hoca bunlara C1, C2, C3 gibi adlar verdi. Bunlar sıfırdan N'e kadar sayan değil, N'den sıfıra inen, yani azaltma (decrement) yapan sayıcılardır.

### 2.2 16 bitlik sayıcıya yazılabilecek en büyük değer

Hoca burada sınıfa bir soru sordu: 16 bitlik bir sayı ondalık olarak en çok kaç olabilir? En düşük anlamlı bit (LSB) 0. bit, en yüksek anlamlı bit (MSB) 15. bittir. 0. bitin basamak değeri $2^0$, 15. bitin basamak değeri $2^{15}$'tir. Bütün bitler 1 olunca sayı $2^{16}-1$ olur:

$$2^{16} - 1 = 65536 - 1 = 65535$$

Dolayısıyla her sayıcıya en çok 65535 yüklenip "buradan geriye say" denebilir. "16 bitlik programlanabilir sayıcı" ifadesinin anlamı budur.

> **Ders sonrası not:** Hoca bir yerde üst sınırı "65.536" diye söyledi, hemen öncesinde ve sonrasında 65535 dedi. Yüklenebilecek en büyük değer 65535'tir.

### 2.3 Altı mod

Daha önce giriş/çıkış portlarında Mod 0, 1, 2 görülmüş, portlar başka moda sokularak handshaking gibi farklı işleyişler kazanmıştı. Burada da sayıcılar farklı modlara sokularak farklı amaçlar için kullanılır. Örneğin kare dalga üretmek için belirli bir moda, darbe (pulse) üretmek için başka bir moda, sayma bitince kesme üretmek için bir başka moda geçilir.

Hoca darbeyi şöyle tanımladı: uzun süre 0 olan bir işaretin yalnız bir saat darbesi kadar 1'e çıkıp geri inmesi ya da tersine, uzun süre 1 olan işaretin bir saat darbesi kadar 0'a inip geri çıkması. Yani anlık, ritmik bir işarettir.

### 2.4 En çok 8 MHz saat

Üç sayıcının her biri en çok 8 MHz'lik saatle çalışabilir. 8 MHz'in periyodu $1/(8 \cdot 10^6)\,\text{s} = 125\,\text{ns}$'dir (ara adım eklendi); yani sayıcı mikrosaniyenin altında bir sürede bir adım azalabilir.

## 3. Saat Frekansı ile Sayma Süresi Arasındaki İlişki

Hoca bu ilişkiyi dersin birkaç yerinde, "en çok karıştırılan nokta" diyerek yeniden anlattı.

Sayıcıya bir değer yüklenir. Değerin kendisi de bir saat darbesiyle yüklenir. Sonra her saat darbesinde sayıcıdan 1 düşülür. Sıfıra gelindiğinde OUT ucunda bir değişim olur; bu değişim moda göre 0'dan 1'e ya da 1'den 0'a olabilir.

Bir adımın ne kadar sürdüğü, sayıcıyı besleyen saat frekansına bağlıdır. Örneğin sayıcı 1 Hz'lik saatle beslenirse saniyede bir saat darbesi gelir ve sayıcı saniyede 1 azalır. Bu durumda 65535 yüklenmiş bir sayıcının kesme üretmesi için 65535 saniye geçmesi gerekir. Frekans yükseldikçe bu süre kısalır. Genel olarak:

$$t_{\text{sıfıra inme}} = \frac{N}{f_{CLK}}, \qquad f_{OUT} = \frac{f_{CLK}}{N}$$

Burada $N$ sayıcıya yüklenen değerdir (formül derste sözlü anlatılan ilişkinin yazılmış hâlidir).

> **Hocanın vurgusu:** Frekans büyüdükçe saat darbeleri daha sık gelir. MHz, kHz'den büyük bir frekanstır ama periyodu daha kısadır. Frekansı zaman gibi düşünmek bu konudaki en yaygın hatadır.

Hoca bunu bir çizimle de gösterdi: çok sık gelen bir saat işaretinin her düşen kenarında sayıcı 4282, 4281, 4280... diye azalır ve belli bir süre sonra 0'a iner. Bu sık darbelerin hepsi bir araya gelip çıkıştaki tek bir, çok daha yavaş periyodu oluşturur (ekrandan, 00:50:00).

## 4. 8254'ün PC'de Kullanımı

Slaytta 8254'ün PC'deki üç kullanımı yazar (ekrandan, 00:30:00):

- Sistem saati (time of day) için saniyede 18.2 frekanslı işaret üretmek.
- 15 µs'de bir dinamik RAM yenileme işareti üretmek.
- Farklı frekanslarda PC hoparlörü ile uyarı sesleri üretmek.

Hoca RAM yenileme örneğinde şunu vurguladı: Dinamik RAM'lerin belirli aralıklarla yenilenmesi gerekir ve bu yenileme işaretini bir sayıcı üretir. Verilen süre aslında sayıcıya yazılmış sayının sıfıra inme süresidir. Bu süreyi yazılan sayı ve sayıcının dışarıdan beslendiği saat frekansı birlikte belirler. Örneğin içine 300 yazılmış bir sayıcı 1 Hz ile beslenirse sıfıra inmesi 300 saniye sürer. PC'deki devrede değer ve besleme frekansı, yenileme işareti istenen sürede çıkacak şekilde ayarlanmıştır.

> **Ders sonrası not:** Hoca anlatırken RAM yenileme süresini "15 ms", sistem saati frekansını "17.2" diye söyledi (altyazıda böyle geçiyor). Slaytta 15 µs ve 18.2 yazar; doğrusu slayttakidir.

> **Ek bilgi (derste anlatılmadı):** PC'de 8254 büyük olasılıkla 1.193182 MHz'lik saatle beslenir. Sayıcıya en büyük değer (65536 için 0) yüklendiğinde çıkış yaklaşık 18.2 Hz olur; sistem saatinin "saniyede 18.2 kesme" değeri buradan gelir.

## 5. Uçlar ve Adresleme

### 5.1 CLK, OUT ve GATE

Her sayıcının kendine ait üç ucu vardır:

- **CLK:** Saat darbelerinin geldiği giriş. En çok 8 MHz olabilir.
- **OUT:** Sayıcının içeriği sıfıra ulaşınca yapacağı işlemi gösteren çıkış. 0'dan 1'e ya da 1'den 0'a geçer. Bazı sistemlerde kesme işareti olarak kullanılır.
- **GATE:** Kontrol ucu. Görevi moda göre değişir. Bazı modlarda sayımı durdurmak değil duraklatmak, yani sonra kaldığı yerden devam ettirmek için kullanılır. Bazı modlarda sayımı sıfırlamak, bazılarında da 0'dan 1'e geçişte işlemi başlatmak için kullanılır.

### 5.2 8 bitlik veri yolu ile 16 bitlik sayı yazmak

Sayıcıya 16 bitlik sayı yazılabilir ama 8254'ün veri yolu 8 bittir. Bu yüzden 16 bitlik bir değer iki adımda yazılır: önce düşük anlamlı bayt, sonra yüksek anlamlı bayt. Hoca bunu önceki entegrelerde (USART gibi) görülen ikili yazma işlemine benzetti. Hangi baytın yazılacağı kontrol kelimesiyle seçilir.

### 5.3 A1 ve A0

Entegrenin içinde üç sayıcı ve bir kontrol kaydı vardır. Bunları 8086'nın adres uzayında seçmek için A1, A0 uçları kullanılır. Giriş/çıkış denetleyicisinde port A, port B, port C ve kontrol kaydı nasıl seçiliyorsa burada da aynı mantık vardır:

| A1 A0 | Seçilen |
|---|---|
| 00 | Counter 0 |
| 01 | Counter 1 |
| 10 | Counter 2 |
| 11 | Kontrol kaydı |

## 6. Kontrol Kelimesi (Control Word)

Kontrol kelimesi 8 bittir ve A1 A0 = 11, $\overline{CS} = 0$, $\overline{RD} = 1$, $\overline{WR} = 0$ iken yazılır. Bitlerin anlamı slayttaki tablodadır (ekrandan, 00:35:00):

| D7 | D6 | D5 | D4 | D3 | D2 | D1 | D0 |
|---|---|---|---|---|---|---|---|
| SC1 | SC0 | RW1 | RW0 | M2 | M1 | M0 | BCD |

### 6.1 SC: sayıcı seçimi

| SC1 SC0 | Anlamı |
|---|---|
| 00 | Counter 0 seç |
| 01 | Counter 1 seç |
| 10 | Counter 2 seç |
| 11 | Read-Back komutu |

Hoca burada bir ayrım yaptı: A1 A0 uçları, değerin hangi sayıcıya yükleneceğini seçer. Kontrol kelimesindeki SC bitleri ise hangi sayıcının ayarının (kontrol kaydının) programlandığını gösterir. Her sayıcı ayrı ayrı programlanabilir. SC = 11 durumu (Read-Back) ve RW = 00 durumu (Counter Latch) okuma işlemleriyle ilgilidir ve sonraki derse bırakıldı.

### 6.2 RW: okuma/yazma biçimi

| RW1 RW0 | Anlamı |
|---|---|
| 00 | Counter Latch komutu |
| 01 | Yalnız düşük anlamlı bayt okunur/yazılır |
| 10 | Yalnız yüksek anlamlı bayt okunur/yazılır |
| 11 | Önce düşük, sonra yüksek anlamlı bayt |

RW = 01 seçilirse veri yolundaki 8 bit sayıcının düşük anlamlı baytına yazılır. RW = 10 seçilirse yüksek anlamlı bayta yazılır. RW = 11 seçilirse iki çevrimde önce düşük, sonra yüksek bayt alınır; 16 bitlik değer böyle yüklenir. Hoca 00 durumunun sayımın o anki değerini "dondurmak" (latch) için olduğunu söyledi, ayrıntısını sonraya bıraktı.

### 6.3 M: mod seçimi

| M2 M1 M0 | Mod |
|---|---|
| 0 0 0 | Mod 0 |
| 0 0 1 | Mod 1 |
| X 1 0 | Mod 2 |
| X 1 1 | Mod 3 |
| 1 0 0 | Mod 4 |
| 1 0 1 | Mod 5 |

Mod 0'dan Mod 5'e toplam 6 mod vardır. X "önemsiz" demektir. Örneğin 110 yazılırsa ikilik olarak 6 eder, ama 6. mod (sıfırdan sayınca yedinci) olmadığı için bu Mod 2 olarak alınır. Aynı şekilde 111 de Mod 3 olarak alınır.

### 6.4 BCD: ikilik mi onluk mu

| BCD | Anlamı |
|---|---|
| 0 | 16 bitlik ikilik sayıcı |
| 1 | BCD sayıcı (4 onluk basamak) |

Hoca farkı bir örnekle anlattı. Counter 0 seçilsin ve RW = 01 ile yalnız düşük bayt yazılsın. Veri yolunda C2A8 gibi 16 bitlik bir değer olsun; RW = 01 olduğu için yalnız A8 alınır. A8 BCD'de geçerli değildir, çünkü BCD'de her basamak en çok 9 olabilir. İkilik sayılırsa A8 $= 10 \cdot 16 + 8 = 168$ olur ve sayıcı 168'den geriye sayar.

Hoca bu örneğin uygun olmadığını söyleyip daha anlamlı bir değer seçti: C292. Düşük bayt 92'dir.

- BCD = 0 ise 92 onaltılık bir sayı gibi alınır: $9 \cdot 16 + 2 = 146$. Sayıcı 146'dan geriye sayar.
- BCD = 1 ise 9 ve 2 ayrı onluk basamaklar sayılır ve sayıcı doğrudan 92'den geriye sayar.

BCD modu pratiklik sağlar: İstenen frekans için hesaplanan değer ondalık çıktığında onu onaltılığa çevirmeden doğrudan yazmak mümkündür.

## 7. Programlama Örnekleri ve Çıkış Frekansı Hesabı

### 7.1 Kontrol kelimesini çözümleme

Soru (ekrandan, 00:40:00): 98H adresinden itibaren ardışık çift adreslere yerleştirilmiş 8254 için aşağıdaki komutlar çalıştırılırsa ne olur?

```text
MOV AL, 00110110B
OUT 9EH, AL
```

Önce adresler bulunur. Hoca slaytın üstüne şunu yazdı: 98H = Counter 0, 9AH = Counter 1, 9CH = Counter 2, 9EH = kontrol kaydı. Yani 9EH'ye yazılan bayt bir kontrol kelimesidir.

00110110B çözümlenirse:

- SC = 00: Counter 0 seçildi.
- RW = 11: önce LSB, sonra MSB yazılacak. Veri yolundan önce düşük 8 bit gelir ve sayıcının düşük anlamlı kısmına yerleşir, sonra yüksek 8 bit gelir ve yüksek anlamlı kısma yerleşir. Böylece 16 bitlik sayma yapılabilir.
- M = 011: Mod 3.
- BCD = 0: ikilik sayma.

### 7.2 İki sayıcıyı programlama

Sonraki slayttaki soruda (aynı 98H yerleşimi) Counter 0'ın Mod 3'te BCD sayma ile 4282'ye, Counter 2'nin Mod 3'te ikilik sayma ile C26AH'ye ayarlanması isteniyor. Çözüm (ekrandan, 00:45:00):

```text
a) MOV AL, 37H          b) MOV AL, 0B6H
   OUT 9EH, AL             OUT 9EH, AL
   MOV AX, 4282H           MOV AX, 0C26AH
   OUT 98H, AL             OUT 9CH, AL
   MOV AL, AH              MOV AL, AH
   OUT 98H, AL             OUT 9CH, AL
```

Kontrol kelimeleri şöyle kurulur:

- a) Counter 0 (00), 16 bitin tamamını yazmanın tek yolu olan RW = 11, Mod 3 (011), BCD (1): $00\,11\,011\,1_2 = 37H$.
- b) Counter 2 (10), RW = 11, Mod 3 (011), ikilik (0): $10\,11\,011\,0_2 = B6H$. Counter 2 seçildiği için en üst iki bit 10 olur ve sonuç B6H çıkar. Sayı harfle başladığı için 0B6H yazılır.

İki kontrol kelimesi de kontrol kaydının adresine (9EH) gönderilir. Böylece Counter 0 ve Counter 2 programlanmış olur. Sonra değerler gönderilir:

- a) Sayıcı BCD sayacağı için 4282 doğrudan BCD kodu olarak, yani 4282H biçiminde yazılır. Değer 16 bit olduğu için AX'e alınır. Önce AL (82H) Counter 0'ın adresi 98H'ye gönderilir, sonra AH (42H) AL'ye taşınıp yine 98H'ye gönderilir. RW = 11 düzenine göre önce LSB, sonra MSB yerleşir.
- b) Counter 2 ikilik sayacağı için onaltılık C26AH doğrudan yazılır. Yine önce AL (6AH), sonra AH (C2H) Counter 2'nin adresi 9CH'ye gönderilir.

**Soru:** Kontrol kelimesinde önce yalnız düşük baytı yazacağımızı söyleyip düşük baytı göndersek, sonra kontrol kelimesini değiştirip yalnız yüksek baytı yazacağımızı söyleyip yüksek baytı göndersek, önceki yazdığımız silinir mi? **Cevap:** Hoca soruyu, her iki yazmanın da sayıcının aynı düşük anlamlı kısmına gideceği şeklinde yanıtladı: RW = 01 ile programlanınca sayıcı 8 bitlik hesaplanır ve gönderilen bayt düşük anlamlı 8 bite yazılır; yeniden programlanıp AH, AL'ye alınarak gönderilirse yine düşük anlamlı kısma yazılır, önceki değer kaybolur. Bu biçim 8 bitlik işlemler içindir; 16 bitlik bir değer yazılacaksa RW = 11 kullanılmalıdır.

<!-- BELİRSİZ: Hocanın cevabı altyazıda karışık; "bir sıfırla programladığında" (RW = 10) ifadesine rağmen yine düşük 8 bite yazdığını söylemesi altyazıdan tam anlaşılmıyor. -->

> **Ek bilgi (derste anlatılmadı):** 8254 veri sayfasına göre büyük olasılıkla her kontrol kelimesi yazımı o sayıcının ayarını ve sayımını yeniden başlatır; RW = 10 ile yazılan bayt sayıcının yüksek baytına gider ve düşük bayt sıfır kabul edilir. Bu yüzden 16 bitlik değeri iki ayrı kontrol kelimesiyle parça parça yüklemek doğru sonuç vermez; RW = 11 kullanılır.

### 7.3 Çıkış frekanslarının hesabı

Soru (ekrandan, 00:50:00): CLK0 = 1.2 MHz, CLK2 = 1.8 MHz ise OUT0 ve OUT2 çıkışlarının frekansı nedir?

Her sayıcının ayrı saat girişi vardır. Counter 0 saniyede 1.2 milyon saat darbesi alır. 4282'den 0'a inmesi 4282 darbe sürer. Bir tam çevrim saniyede kaç kez tamamlanır sorusunun cevabı çıkış frekansıdır:

$$f_{OUT0} = \frac{1.2\,\text{MHz}}{4282} \approx 280\,\text{Hz}$$

Yani saniyede yaklaşık 280 kez sayıcı sıfırlanır ve çıkış bir periyodu tamamlar.

Counter 2'de değer onaltılık girildiği ve sayıcı ikilik saydığı için önce adım sayısı bulunur. Sayıcı onaltılık düşer: C'den sonra B'ye iner, 000B'den sonra 000A, ..., 0000'dan sonra FFFF gibi. Adım sayısı C26AH'nin ondalık değeridir:

$$C26AH = 12 \cdot 16^3 + 2 \cdot 16^2 + 6 \cdot 16 + 10 = 49152 + 512 + 96 + 10 = 49770$$

$$f_{OUT2} = \frac{1.8\,\text{MHz}}{49770} \approx 36\,\text{Hz}$$

Hoca sorunun frekans yerine süre olarak da sorulabileceğini söyledi.

> **Ders sonrası not:** Hoca 36 Hz'lik çıkışın periyodunu yaklaşık "0.003 saniye, 3 ms" olarak söyledi. Doğru hesap $1/36.17\,\text{Hz} \approx 0.0276\,\text{s} \approx 27.6\,\text{ms}$'dir.

### 7.4 BCD ve ikilik modda en büyük değer

Aynı slayttaki iki soru (ekrandan, 00:50:00):

- BCD modda yazılabilecek en büyük değer: 9999.
- Binary modda yazılabilecek en büyük değer: FFFFH, yani 65535.

## 8. Modlara Genel Bakış

Altı modun her birinin bir adı vardır ama hoca bunların ezberlenmesine gerek olmadığını söyledi.

> **Hocanın vurgusu:** Soru "Mod 2'de yapın" ya da "Mod 3'te yapın" diye gelmez; "kare dalga üretin" diye gelir. Modun mantığını bilen doğru modu seçer. Arayüzler PDF'indeki zaman diyagramlarını yorumlayabilmek modları anlamak demektir.

- **Mod 0:** Sayıcıya bir sayı yazılır ve sayma bitince kesme oluşması istenir. Ayrı bir işaretleşme yoktur.
- **Mod 1:** Değer verilir ama sayım GATE ile kontrol edilir.
- **Mod 2:** Darbe üreteci. Belli aralıklarla çıkışta kısa bir tepe ya da çukur üretir.
- **Mod 3:** Kare dalga üreteci.
- **Mod 4 ve Mod 5:** Yazılım ve donanım tabanlı tetiklenen işaret.

Bu derste Mod 0, 1 ve 2 işlendi.

Modlarda dikkat edilecek genel kural: işlemler saatin **düşen kenarında** yapılır. Değerin yüklenmesi de her azaltma da düşen kenardadır. Hoca zaman diyagramlarında örneklerin 8 bitlik (yalnız LSB) yükleme ile gösterildiğini, yükleme biçiminin modun davranışını değiştirmediğini söyledi.

## 9. Mod 0: Sayma Sonunda Kesme

### 9.1 Kurallar

- Kontrol kelimesi yazıldıktan sonra OUT 1'den 0'a düşer.
- Her saat düşen kenarında sayma değeri azalır.
- GATE = 1 ise sayıcı geriye sayar. GATE = 0 ise sayma duraklar, düşen kenarlarda azaltma yapılmaz.
- Sayma değeri 0 olunca OUT 0'dan 1'e yükselir ve öyle kalır. Yeni bir kontrol kelimesi yazılırsa OUT yine 1'den 0'a düşer. Yeni bir sayma değeri yazılırsa OUT 0'a düşer ve bu değer bitince yine 1'e çıkar.

### 9.2 Temel zaman diyagramı

Slayttaki diyagramda (ekrandan, 01:10:00) CW = 10 ve LSB = 4 yazılıyor. 10H $= 00\,01\,000\,0_2$'dir: Counter 0, yalnız LSB, Mod 0, ikilik.

Diyagramın altındaki sayıcı değerleri sırayla N, N, N, N, 04, 03, 02, 01, 00, FFFF, FFFE'dir. Akış şöyledir:

- Kontrol kelimesi yazılır ($\overline{WR}$ darbesi) ve OUT 0'a düşer.
- LSB = 4 yazılır. Yazmadan sonraki ilk düşen kenarda sayıcıya 4 yüklenir.
- Sonraki düşen kenarlarda 3, 2, 1 ve 0 olur.
- Sayıcı 0 olunca OUT yükselen kenarla 1'e çıkar. Bu yükselen kenar kesme ya da başka bir şeyi tetiklemek için kullanılabilir.
- Diyagramda sayıcı sonra FFFF, FFFE diye saymaya devam eder ama OUT 1'de kalır.

Yani 4 yüklendiğinde 4 adımda 0'a inilip OUT aktif olur.

### 9.3 GATE ile duraklatma

İkinci senaryoda Mod 0 yine seçilir, LSB yüklenir. İlk düşen kenarda değer 3 olarak yüklenir, sonraki düşen kenarda 2 olur. Sonra GATE 0'a iner. GATE 0 iken gelen düşen kenarda sayıcı azalmaz. GATE yeniden 1 olduğunda da hemen saymaz; GATE'in 1 olduğu ilk düşen kenarı bekler. O düşen kenarda bir azalır ve sonunda 0'a inince OUT 1 olur. Mod 0'da GATE, sayımı kaldığı yerden devam ettirmek üzere duraklatır.

### 9.4 Sayma sürerken yeni değer yazmak

Üçüncü senaryoda değer 3 olarak yüklenir, 2'ye iner. Bu sırada yeni bir değer (2) yazılır. Hoca önce sayıcının eski sayımı bitireceğini söyledi, sonra diyagrama bakarak bunu düzeltti: Yeni değer yazıldıktan sonraki ilk düşen kenarda sayıcı yeni değere geçer. Diyagramda sayıcı 1'e inmişken, 0'a inip OUT'u yükseltmek yerine yeni değer olan 2'ye yüklenir. Sonra 1 ve 0 olur ve OUT ancak o zaman yükselir. Yani Mod 0'da yeni değer tamponda bekletilmez.

## 10. Mod 1: GATE ile Tetiklenen Sayma

### 10.1 Kurallar

Slayttaki kurallar (ekrandan, 01:15:00):

- Ayar ve sayma değeri yazılır.
- OUT başta 1'dir.
- GATE 0 → 1 geçişinde OUT 1 → 0 olur.
- Sayma bittiğinde OUT 0 → 1 olur.
- Sayma bittikten sonra GATE 0 → 1 işlemi tekrarlar.
- Sayma bitmeden GATE 0 → 1 olursa OUT 0 → 1 olmadan sayma uzar.

Mod 0 ile farkı şudur: Mod 0'da OUT'u kontrol kelimesi düşürür. Mod 1'de kontrol kelimesi OUT'u 1 yapar; OUT'u 0'a düşüren ve sayımı başlatan, GATE ucundaki 0'dan 1'e geçiştir.

### 10.2 Zaman diyagramları

İlk diyagramda Mod 1 seçilir ve 3 yazılır. Kontrol kelimesi yazılınca OUT 1 olur. Değer yazıldıktan sonraki düşen kenarda hiçbir şey olmaz, çünkü GATE henüz tetiklenmemiştir. GATE 0'dan 1'e geçtikten sonraki ilk düşen kenarda OUT 0'a düşer ve değer yüklenir. Sonra 2, 1, 0 diye sayılır ve 0'da OUT 1'e çıkar. Değeri bir kez yüklemek yeterlidir; GATE tetiklendikçe sayıcı aynı değerden yeniden sayar ve sayma bitince OUT'u yükseltir. Sayma bitmeden GATE yeniden tetiklenirse sayım baştan başlar ve OUT'un yükselmesi gecikir.

Sonraki diyagramda (ekrandan, 01:20:00) CW = 12 yazılır. 12H $= 00\,01\,001\,0_2$'dir: Counter 0, yalnız LSB, Mod 1, ikilik. Sonra LSB = 2 yazılır. Sayıcı değerleri N, N, N, N, N, 02, 01, 00, ..., 04, 03 diye gider:

- GATE tetiklenene kadar sayıcı yüklenmez.
- GATE'in 0'dan 1'e geçişinden sonraki düşen kenarda 2 yüklenir ve OUT 0'a iner. Sonra 1 ve 0 olur, OUT 1'e çıkar.
- Bu sırada LSB = 4 yazılır ama sayım başlamaz, çünkü GATE'te yeni bir değişim olmamıştır.
- GATE yeniden 0'dan 1'e geçince sonraki düşen kenarda 4 yüklenir ve oradan sayılır.

**Soru:** Mod 0'da GATE'i sayımı durdurmak için kullanıyorduk; burada sayımı sıfırlamak için kullandık, doğru mu? **Cevap:** Evet. Mod 0'da GATE duraklatmak içindir ve önemli olan seviyesidir (1'den 0'a alınınca durur). Mod 1'de önemli olan GATE'teki değişimdir; 0'dan 1'e geçiş sayımı başlatır ya da yeniden başlatır.

## 11. Mod 2: Darbe Üreteci

### 11.1 Kurallar

- Mod 2 darbe üretmek için kullanılır.
- OUT başta 1'dir.
- Sayma değeri **1** olduğunda (0 değil) OUT 1'den 0'a düşer.
- Bir saat periyodu sonra OUT kendiliğinden 0'dan 1'e çıkar; darbe buradan oluşur.
- Bu işlem periyodik olarak tekrarlanır: sayıcı ilk değerle yeniden yüklenir, yeniden sayılır, 1'de OUT düşüp kalkar.
- GATE değişimi sayımı etkiler (aşağıya bakın).
- Yeni yazılan sayma değeri, devam eden çevrim bitince etki eder.

### 11.2 Temel zaman diyagramı

Diyagramda CW = 14 yazılır. 14H $= 00\,01\,010\,0_2$'dir: Counter 0, yalnız LSB, Mod 2, ikilik. Kontrol kelimesi yazılınca OUT 1 olur. LSB yazıldıktan sonraki ilk düşen kenarda 3 yüklenir, sonra 2 ve 1 olur. Değer 1 iken OUT bir saat periyodu boyunca 0'a düşer, sonra 1'e çıkar ve sayıcı yeniden 3'ten başlar: 3, 2, 1'de yine darbe. Mod 2 böylece negatif (0'a inen) bir darbe dizisi üretir.

### 11.3 GATE ile sayımı etkileme

GATE'li senaryoda değer yüklenir, bir düşen kenarda azalır. Sonra GATE 0'a iner ve bir sonraki düşen kenarda değer düşmez. GATE yeniden 1'e çıktıktan sonraki düşen kenarda sayıcı ilk değerden (3) yeniden başlar: 3, 2, 1 ve 1'de darbe. Hoca slayttaki "GATE 0 olursa sayma duraklar" ifadesinin yanlış olduğunu, bunun "resetler" olması gerektiğini söyledi; diyagramda sayıcı kaldığı yerden değil ilk değerden devam eder.

> **Ders sonrası not:** Veri sayfasına göre büyük olasılıkla Mod 2'de GATE = 0 sayımı durdurur (ve OUT'u hemen 1 yapar), GATE'in yeniden 1'e çıkışı ise sayıcıyı ilk değerle yeniden yükler. Yani iki ifade birlikte doğrudur: GATE 0 iken sayım durur, GATE 1'e dönünce sayım kaldığı yerden değil, baştan başlar.

**Soru:** Resetlendikten sonra OUT neden değer 2 iken düştü? **Cevap:** Değer 2'de değil 1'de düştü. Mod 2'de OUT, sayma değeri 1 olduğunda düşer; diyagramda 3, 2, 1 sırasının 1'inde darbe vardır.

### 11.4 Sayma sürerken yeni değer yazmak

Diyagramda (ekrandan, 01:25:00) CW = 14, LSB = 4 yazılır. Sayıcı değerleri N, N, N, N, 04, 03, 02, 01, 05, 04, 03 diye gider. Sayım sürerken LSB = 5 yazılır ama hiçbir şey değişmez; sayıcı önce devam eden çevrimi bitirir: 3, 2, 1 ve 1'de darbe. Ancak sonraki çevrimde yeni değer olan 5 yüklenir ve 5, 4, 3 diye devam edilir. Mod 0'dan farkı budur: Mod 0'da yeni değer hemen sonraki düşen kenarda geçerli olurken Mod 2'de çevrimin bitmesi beklenir.

### 11.5 Mod 2 örneği: 50 µs'de bir darbe

Soru (ekrandan, 01:35:00): CNTR0'ı 50 µs'de bir darbe üretecek şekilde ayarlayın. CLK0 = 2 MHz.

Hoca soruyu bir çizimle açıkladı: Sayıcının bir saat girişi ve bir çıkışı vardır. Saat girişinden çok sık (2 MHz) darbeler gelir. Çıkışta ise 50 µs'de bir darbe istenir: OUT 1'de bekler, düşer, kalkar, yine bekler, düşer, kalkar. İki darbe arası 50 µs olmalıdır. Soru, girişteki 2 MHz'lik darbelerden kaç tanesinin sayılması gerektiğidir.

Çözüm adımları:

- Darbe istendiği için Mod 2 seçilir.
- Kontrol kelimesi: Counter 0 (00), yalnız LSB (01; bulunacak sayı 8 bite sığar), Mod 2 (010), ikilik (0): $00\,01\,010\,0\,B = 14H$. Slayttaki açıklama: "CNTR0 seç, sadece LSb, binary sayma".
- 50 µs bir süredir, frekans değildir. Frekansa çevirmek için tersi alınır: $1/(50 \cdot 10^{-6}) = 20\,\text{kHz}$.
- Giriş frekansı çıkış frekansına oranlanır:

$$\text{Sayma değeri} = \frac{2 \times 10^6}{\left(\frac{1}{50 \times 10^{-6}}\right)} = \frac{2 \times 10^6}{20 \times 10^3} = 100 = 64H$$

Yani girişte 100 darbe sayıldıktan sonra çıkışta bir darbe üretilir. 2 MHz, 20 kHz'in 100 katıdır.

Kod (ekrandan, 01:30:00):

```text
MOV AL, 14H
OUT CONTROL_ADDRESS, AL
MOV AL, 64H
OUT CNTR0_ADDRESS, AL
```

14H AL'ye alınıp kontrol kaydının adresine, 64H AL'ye alınıp Counter 0'ın adresine gönderilir. Değer 8 bit olduğu için tek yazma yeterlidir.

> **Hocanın vurgusu:** Mega ve kilo karıştırılmamalı. MHz daha büyük bir frekanstır ama bu, zamanın daha uzun olduğu anlamına gelmez; tersine, darbeler daha sık gelir. 2 MHz'lik giriş, 20 kHz'lik çıkıştan 100 kat daha sık darbe verir.

## 12. Sayıcıları Ardışık Bağlama

Hoca örneği değiştirerek sınıfa yeni bir soru sordu: Aynı 2 MHz'lik saatle Counter 0, 50 µs'de bir değil de **1 saniyede bir** darbe üretsin. Nasıl yapılır?

Bir öğrenci 1 saniyenin 1 Hz demek olduğunu, bu yüzden $2 \times 10^6$ darbe sayılması gerektiğini söyledi. Hoca bunu onayladı ve sordu: Sayıcı 2 milyonu sayabilir mi? Öğrencinin cevabı: En çok 65535 olabiliyor. Yani tek sayıcı yetmez.

Tek sayıcıyla ulaşılabilecek en düşük frekans, en büyük değer yüklendiğinde elde edilir. Hoca bunu slaytın kenarına yazdı (ekrandan, 01:35:00):

$$\frac{2 \times 10^6}{65536} \approx 30\,\text{Hz}$$

Daha düşük frekans için iki sayıcı ardışık (kaskat) bağlanır: Birinci sayıcının OUT ucu ikinci sayıcının CLK ucuna verilir. $2 \times 10^6$ bölme oranı iki çarpana ayrılır: $1000 \times 2000$.

- Birinci sayıcıya 1000 yüklenirse çıkışı $2 \times 10^6 / 1000 = 2\,\text{kHz}$ olur.
- Bu 2 kHz'lik işaret ikinci sayıcının saatidir. İkinci sayıcıya 2000 yüklenirse çıkışı $2000 / 2000 = 1\,\text{Hz}$, yani saniyede bir darbe olur.

Hoca mantığı şöyle anlattı: Birinci sayıcı her tam çevrimini bitirdiğinde ikincisine bir darbe gönderir. İkinci sayıcı da 2000 değerinden, birincinin her çevriminde bir azalır: 2000, 1999, 1998... Birinci sayıcının yeterince çevrimi tamamlanınca ikinci sayıcı sıfıra iner ve çıkışta darbe oluşur. Hoca önce değerleri 2000 ve 1000 sırasıyla söyledi, sonra 1000 ve 2000 sırasıyla hesapladı; çarpım aynı olduğu için iki sıra da 1 Hz verir.

> **Hocanın vurgusu:** Bu ardışık bağlama mantığı önemlidir; anlaşılmayan yer varsa sorulmalıdır.

> **Ders sonrası not:** Slaytın kenarındaki hesapta payda 65536 yazılmış görünüyor; tek sayıcıyla en düşük frekans $2 \times 10^6 / 65536 \approx 30.5\,\text{Hz}$'dir. Hoca da "yaklaşık 30 Hz" dedi.

## 13. Mod 1 Çıkışını GATE'e Bağlama Sorusu

Dersin sonunda bir öğrenci Mod 1 slaytına dönülmesini isteyip şunu sordu:

**Soru:** Mod 1'de OUT ucunu doğrudan GATE'e bağlasak, Mod 2'nin tersi bir darbe oluşturmaz mı? Her sayma bittiğinde OUT 1'e çıkıyor; bu GATE'i 0'dan 1'e geçirir ve sayıcı kendini yeniden başlatır. Mod 2'de darbe 0'a iniyordu, burada 1'e çıkan bir darbe olur. **Cevap:** Hoca doğru olduğunu söyledi. Diyagram üzerinde gösterdi: Değer, düşen kenar ve GATE değişiminden sonra yüklenir, sayıcı 0'a inince OUT yükselir. Bu yükselme GATE'e verilirse GATE değiştiği için bir sonraki düşen kenarda OUT yeniden düşer ve sayım baştan başlar. İşlem böyle tekrarlanır ve ters değil, düz (pozitif) darbe üretilebilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:22:26): 16 bitlik bir sayı ondalık olarak en çok kaçtır?

> **Çözüm:** $2^{16} - 1 = 65535$. Sayıcıya yüklenebilecek en büyük değer budur.

**Soru 2** (ekrandan, 00:40:00): 98H adresinden itibaren ardışık çift adreslere yerleştirilmiş 8254 için aşağıdaki komutlar çalıştırılırsa sayıcı nasıl ayarlanır?

```text
MOV AL, 00110110B
OUT 9EH, AL
```

> **Çözüm:** 9EH kontrol kaydıdır (98H Counter 0, 9AH Counter 1, 9CH Counter 2). 00 11 011 0: Counter 0, önce LSB sonra MSB, Mod 3, ikilik sayma.

**Soru 3** (ekrandan, 00:45:00): 98H'den başlayan çift adreslere yerleştirilmiş 8254'te Counter 0'ı Mod 3, BCD sayma ile 4282'ye; Counter 2'yi Mod 3, ikilik sayma ile C26AH'ye ayarlayan kodu yazın.

> **Çözüm:** a) `MOV AL, 37H` / `OUT 9EH, AL` / `MOV AX, 4282H` / `OUT 98H, AL` / `MOV AL, AH` / `OUT 98H, AL`. b) `MOV AL, 0B6H` / `OUT 9EH, AL` / `MOV AX, 0C26AH` / `OUT 9CH, AL` / `MOV AL, AH` / `OUT 9CH, AL`.

**Soru 4** (ekrandan, 00:50:00): Soru 3'teki ayarlarla CLK0 = 1.2 MHz, CLK2 = 1.8 MHz ise OUT0 ve OUT2 frekansları nedir?

> **Çözüm:** $f_{OUT0} = 1.2\,\text{MHz}/4282 \approx 280\,\text{Hz}$. $C26AH = 49770$; $f_{OUT2} = 1.8\,\text{MHz}/49770 \approx 36\,\text{Hz}$.

**Soru 5** (ekrandan, 00:50:00): BCD modda ve binary modda yazılabilecek en büyük değer nedir?

> **Çözüm:** BCD modda 9999, binary modda FFFFH (65535).

**Soru 6** (ekrandan, 01:35:00): CNTR0'ı 50 µs'de bir darbe üretecek şekilde ayarlayın. CLK0 = 2 MHz.

> **Çözüm:** Mod 2; kontrol kelimesi $00\,01\,010\,0\,B = 14H$. 50 µs → 20 kHz; sayma değeri $2 \times 10^6 / 20 \times 10^3 = 100 = 64H$. Kod: `MOV AL, 14H` / `OUT CONTROL_ADDRESS, AL` / `MOV AL, 64H` / `OUT CNTR0_ADDRESS, AL`.

**Soru 7** (derste sözlü, 01:30:45): Aynı 2 MHz'lik saatle Counter 0 1 saniyede bir darbe üretsin isteniyor. Nasıl yapılır?

> **Çözüm:** $2 \times 10^6$ sayılması gerekir; bu 65535'i aştığı için tek sayıcı yetmez. İki sayıcı ardışık bağlanır: birincisine 1000 yüklenir (çıkışı 2 kHz), bu çıkış ikincinin saati olur ve ikincisine 2000 yüklenir (çıkışı 1 Hz).

## Dersin Toparlaması

Bu derste 8254 programlanabilir aralık zamanlayıcısının temel yapısı öğrenildi: içinde 16 bitlik, aşağı sayan üç bağımsız sayıcı vardır; her birinin CLK, OUT ve GATE ucu bulunur ve her biri altı moddan birine programlanabilir. Sayıcının sıfıra inme süresi yüklenen değere ve saat frekansına bağlıdır; çıkış frekansı saat frekansının yüklenen değere bölümüdür. Kontrol kelimesinin SC, RW, M ve BCD alanları ile sayıcının seçilmesi, 16 bitlik değerin 8 bitlik veri yolundan iki adımda yazılması, modun seçilmesi ve ikilik ya da BCD sayma belirlenir. Örneklerde kontrol kelimelerinin kurulması, değerlerin AL/AH ile gönderilmesi ve çıkış frekansının hesabı adım adım yapıldı.

Modlardan Mod 0 (sayma sonunda OUT'un yükselmesi, GATE ile duraklatma), Mod 1 (GATE'in 0'dan 1'e geçişiyle tetiklenen sayma) ve Mod 2 (sayma değeri 1 iken bir periyotluk darbe, periyodik tekrar) zaman diyagramları üzerinden incelendi. Tek sayıcının sınırını aşan düşük frekanslar için sayıcıların ardışık bağlanması gösterildi. Mod 3 (kare dalga), Mod 4 ve Mod 5 ile Counter Latch ve Read-Back komutları sonraki derse bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
