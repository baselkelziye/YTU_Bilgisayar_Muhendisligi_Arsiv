# Ders 9 Genişletilmiş Notu: Ara Sınav Çözümü, Tek Çevrimli Bilgisayarın Komut Kümesi ve Kontrolü, Boru Hattına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ara sınav sorularının çözümü
- 2. Tek çevrimli bilgisayar ve kontrol sözcüğünün tekrarı
- 3. Komut biçimleri
- 4. Basit bilgisayarın komut kümesi
- 5. Bellekteki ikili komutları çözme
- 6. Tam tek çevrimli bilgisayar ve komut çözücü
- 7. Kritik yol ve saat periyodu
- 8. Boru hattına (pipeline) giriş
- Örnek Sorular

Dersin ilk saati ara sınav sorularının ekranda çözümüyle geçer. Sorular, sınav kâğıdının PDF'i üzerinde kalemle işaretlenerek çözülür. Aradan sonra Mano ve Kime'nin "Logic and Computer Design Fundamentals" kitabının 9. bölümüne (Computer Design Basics) dönülür. Önceki haftalarda kurulan tek çevrimli bilgisayarın (single cycle computer) kontrol sözcüğü, komut biçimleri, komut kümesi ve komut çözücüsü tamamlanır. Son bölümde kritik yol hesabı yapılır. Ardından dijital beyaz tahtada boru hattı (pipeline) fikrine giriş yapılır.

## 1. Ara sınav sorularının çözümü

Sınavdaki her sorunun iki versiyonu vardır ve öğrenciye bunlardan biri rastgele gelmiştir. Hoca her sorudan bir versiyonu çözer. Soru metinleri ve şıklar "Örnek Sorular" bölümündedir; burada her sorunun arkasındaki fikir anlatılır.

### 1.1 İkiye tümleyen çıkarma ve bayraklar

$A - B$ işlemi, $A$ ile $B$'nin ikiye tümleyeninin toplamı olarak yapılır. Hoca önce sınıfa ikiye tümleyenin nasıl alındığını sorar. Bir öğrenci önce bire tümleyen alınıp 1 eklendiğini söyler; hoca bunu onaylar. $B = 0111\,1111_2$ için bire tümleyen $1000\,0000_2$, 1 eklenince $-B = 1000\,0001_2$ olur.

Toplama yapılırken hem sonuç hem elde (C) yazılmalıdır, çünkü soru bayrakları sorar ve taşma bayrağı eldelerden okunur. $1111\,1111_2 + 1000\,0001_2$ toplamında en düşük bitte $1 + 1 = 0$ elde 1 olur. Sonraki bitlerde $1 + 0 + 1 = 0$ elde 1 sürer. En üst bitte $1 + 1 + 1 = 1$ elde 1 çıkar. Sonuç $1000\,0000_2$ olur (ekrandan, 00:20:00).

- Z (zero): Sonucun bütün bitleri 0 olmadığı için Z = 0. Z = 1 olan şıklar hemen elenir.
- N (negative): Sonucun en anlamlı biti 1 olduğu için N = 1.
- V (overflow): Son iki eldenin XOR'udur. İkisi de 1 olduğundan $1 \oplus 1 = 0$, yani V = 0.

Cevap N=1, V=0, Z=0'dır. Sağlama yapılırsa $A = -1$, $B = 127$ olur ve $A - B = -128$ bulunur; bu değer 8 bitte tam sığar.

### 1.2 8 bitte en küçük sayı

İkiye tümleyende negatif sayıların işaret biti 1'dir. Bu yüzden $0000\,0000_2$ ve $0111\,1111_2$ hemen elenir. $1000\,0000_2$ için bire tümleyen $0111\,1111_2$, 1 eklenince $1000\,0000_2 = 128$ olur. Yani sayı $-128$'dir. $1111\,0000_2$'nin bire tümleyeni $0000\,1111_2$, 1 eklenince $0001\,0000_2 = 16$ olur, yani $-16$. $1111\,1111_2$ de $-1$'dir. En küçük sayı $1000\,0000_2 = -128$'dir (ekrandan, 00:20:00). Hoca bu iki soruyu zor bulmadığını söyler.

### 1.3 Sabit değerle ilklendirme

Bir yazmaca dışarıdan sabit bir değer atamak anlık adresleme (immediate addressing) demektir. Derste bu `#` işaretiyle gösterilmişti. Opcode'un yanına küçük bir sabit alanı (örneğin 3 bit) koyulan biçim bu moda karşılık gelir.

### 1.4 Bellek kapasitesi

12 bitlik adres yolu $2^{12}$ ayrı gözü adresler. 64 bitlik veri yolu, her gözün 64 bit tuttuğunu gösterir. Kapasite:

$$2^{12} \times 64 \text{ bit} = 2^{12} \times 8 \text{ bayt} = 32 \text{ KB}$$

### 1.5 Aritmetik öteleme ve taşma

$A = 1011\,0100_2$ sayısı aritmetik sağa (ASR) ötelenir. Aritmetik öteleme işaret bitini korur. Bu yüzden sonuç $1101\,1010_2$ olur (ekrandan, 00:25:00).

**Soru:** Sağa ötelenince boşalan hücre 1 ile mi doldurulur? **Cevap:** Evet, bu örnekte öyle. Sebep, aritmetik olarak sayının işaretinin değişmemesidir. Mantıksal sağa öteleme (logic shift right) ise sayı ne olursa olsun soldan 0 doldurur.

Sonuç negatif olduğundan değeri ikiye tümleyenle bulunur. $1101\,1010_2$'nin bire tümleyeni $0010\,0101_2$, 1 eklenince $0010\,0110_2 = 32 + 4 + 2 = 38$ olur. ASR sonucu $-38$'dir (ara adım düzeltildi; altyazıdaki bit dizisi bozuk).

ASR'de taşma yoktur, çünkü sayı önce de negatifti, sonra da negatif kalır. Aritmetik sola öteleme (ASL) yapıldığında ise sağdan 0 girer ve en anlamlı bit elde bitine taşar. Sonuç $0110\,1000_2$ olur ve işaret değişir; bu yüzden ASL'de V = 1'dir. Doğru şık $-38$, 0, 1'dir.

### 1.6 Program sayacı

Hangi komut yürütülürse yürütülsün sonunda bir sonraki komuta geçmek için PC değişir. Kimi komut PC'yi 1, kimi daha fazla artırır; ama hepsinde değişir.

### 1.7 Komut uzunluğu ve opcode

Komut 20 bit uzunluğundadır ve üç yazmaç alanı vardır: hedef, kaynak 1 ve kaynak 2. Örneğin kaynak 2 ile kaynak 3 toplanıp sonuç hedefe yazılır. 32 yazmaç (0–31) 5 bitle seçilir. Üç alan $3 \times 5 = 15$ bit kaplar ve opcode'a $20 - 15 = 5$ bit kalır. Böylece $2^5 = 32$ farklı işlem tanımlanabilir.

### 1.8 Bellek modülü genişletme

128K×16'lık SRAM modülüyle 128K×64'lük bir blok kurulacaktır. Toplam kapasite oranı $\frac{128K \times 64}{128K \times 16} = 4$ olduğundan 4 modül gerekir. Adres sayısı (128K) aynı kalır, değişen hücre genişliğidir (16 → 64). 16 sayısı bir gözdeki bit sayısını, yani veri yolunu gösterir. Bu yüzden yapılan şey veri yolu genişletmedir (ekrandan, 00:30:00).

### 1.9 Hafıza birimleri

Statik RAM tutucularda (latch) saklanır ve tazeleme gerektirmez. Dinamik RAM'deki kapasitör sürekli tazelenmelidir. Aynı kapasitede statik RAM daha pahalıdır; piyasada yaygın olan DDR RAM'ler dinamiktir. ROM kalıcıdır. Derste güç tüketimi hakkında hiçbir şey söylenmediği için "dinamik RAM'ler statik RAM'lerden daha fazla güç tüketir" şıkkı yanlış kabul edilmiştir (ekrandan, 00:30:00).

### 1.10 PLA

AND kapılarına giren sinyallerden çarpım terimleri, OR kapılarına bağlı terimlerden fonksiyonlar okunur. Derste çıkan ifadeler şunlardır: $F_1 = AB + AC + BC$ ve $F_2 = AB + AC + \overline{A}\,\overline{B}\,\overline{C}$. Doğru şık $F_2$ ifadesidir. <!-- BELİRSİZ: PLA şekli ve şıklar karelerde görülmedi; ifadeler altyazıdan alındı. -->

### 1.11 Programlanabilir ROM

3 girişli bir kod çözücünün her çıkışı bir mintermdir. OR kapısına bağlanan (X işaretli) çıkışlar fonksiyonun mintermlerini verir. Hoca şıkları tek tek dener: A şıkkında 2, 5 ve 7 vardır ama 1 de bağlıdır, bu yüzden şık yanlıştır. Aynı yolla B ve C de elenir (ekrandan, 00:35:00).

Cevap anahtarında D işaretlidir. Öğrenciler kendilerinde aynı şeklin göründüğünü ve E'yi işaretlediklerini söyler. Hoca, soru kopyalanırken fazladan bir X eklendiğini fark eder. Aradan sonra doğru cevabın D değil E ("diğer şıkların tamamı yanlıştır") olduğunu açıklar. <!-- BELİRSİZ: X işaretlerinin tam yerleri karede kesin okunamadı. -->

### 1.12 Sıfır algılama devresi

N bitin hepsi bir NOR kapısına girer. OR olsaydı herhangi bir giriş 1 olunca çıkış 1, hepsi 0 olunca çıkış 0 olurdu. NOR bunun tersidir: yalnız bütün bitler 0 iken 1 üretir. Bu devre Z (zero) bitini üretir. Hoca, NOR'u bir OR kapısının çıkışına NOT eklenmiş gibi düşünmeyi önerir.

### 1.13 PAL

PAL'de yalnız AND düzlemi programlanabilir, OR düzlemi sabittir. Bu yüzden "PAL cihazlarında hem AND hem OR kapıları programlanabilir" ifadesi yanlıştır.

### 1.14 Asenkron sayıcı

Hoca önce devrenin ne olduğunu sorar. Bir öğrenci asenkron sayıcı olduğunu, çünkü flip-flopların aynı saati kullanmadığını söyler. Her flip-flop bir öncekinin çıkış kenarında değişir. İlk flip-flop en sık değişir, sonraki onun yarı frekansında değişir.

Bazı öğrenciler sayma yönünü yanlış yorumlamıştır. Derste çizilen sayıcı aşağı sayıyordu ve bu devre aynı mantıkla çalışır. Derste yukarı saydırmak için Q yerine $\overline{Q}$ çıkışlarından almak önerilmişti. Bir başka yol, flip-flopların düşen kenar yerine yükselen kenarda değişmesidir.

En anlamlı bit en sağdaki $Q_3$'tür. $(Q_0,Q_1,Q_2,Q_3) = (1,0,0,1)$, yani $Q_3Q_2Q_1Q_0 = 1001_2 = 9$. Aşağı sayan devre iki saat sonra 7'ye iner: $Q_3Q_2Q_1Q_0 = 0111$, yani $(Q_0,Q_1,Q_2,Q_3) = (1,1,1,0)$. Kilit noktalar en anlamlı bitin $Q_3$ olduğunu ve sayıcının aşağı saydığını görmektir (ekrandan, 00:40:00).

### 1.15 İki bitlik karşılaştırıcı

Bir öğrenci soruyla uzun süre uğraşıp sonuca ulaşamadığını söyler. Hoca sorunun işlem yükü yüksek, uğraştırıcı bir soru olduğunu kabul eder. İki yol vardır:

- $A_1A_0$ ve $B_1B_0$ için tüm girişlerin doğruluk tablosunu çıkarıp X, Y, Z'yi bulmak.
- Şıklar üzerinden gitmek. Örneğin eşitlik için önce 0000, sonra 1111 verilir; X her ikisinde de 1 oluyorsa X eşitliği gösteriyor demektir.

Hoca şıklar yolunu daha kolay bulur ve bir deneme yapar: $B = 10_2$ (büyük), $A = 01_2$ (küçük). Farklı bitler XNOR'dan 0 çıkarır. Sinyaller NOR ve NAND kapılarından geçirilir ve X = 1 çıkar. Bu durum A < B'dir ve doğru şık budur (ekrandan, 00:45:00).

### 1.16 Durum sayısı ve flip-flop sayısı

8, 9, 10, 11, 12 değerlerinden geçen bir sayıcıda 5 durum vardır. 4 durum olsaydı 2 flip-flop yeterdi. 5 durum için $\lceil \log_2 5 \rceil = 3$ flip-flop gerekir. Hoca bu tür sayıcıların Mealy değil Moore makinesiyle tasarlandığını hatırlatır. <!-- BELİRSİZ: Bu sorunun metni ve şıkları karelerde görülmedi. -->

### 1.17 Doğrusal geri beslemeli ötelemeli yazmaç (LFSR)

Altta sağa öteleyen bir yazmaç, üstte bir XOR kapısı vardır. Normalde dışarıdan beslenen ilk hücre (A) XOR çıkışından beslenir. Hepsi 0 iken XOR çıkışı 0 olur ve durum 0000'da kalır. B şıkkında 0101 verilir. XOR'a giren iki bit 1 ve 1 olduğundan çıkış 0 olur. Yazmaç sağa kayar ve A'ya 0 girer. Sonraki durum 0010 olur. Doğru şık (0,1,0,1)/(0,0,1,0)'dır (ekrandan, 00:50:00). <!-- BELİRSİZ: LFSR şeklinde XOR'a hangi hücrelerin bağlı olduğu karede görülmedi. -->

### 1.18 Çarpım için bit sayısı

**Soru:** 5 bitlik iki sayının çarpımı en az kaç bit ister? **Cevap (bir öğrenci):** En büyük sayı $2^5 - 1$; ikisinin çarpımı $2^{10}$'dan biraz küçüktür, yani 10 bit. Hoca bunu onaylar ve daha basit bir kontrol önerir. 4 bitte en büyük sayı 15'tir ve $15 \times 15 = 225$ 8 bite sığar. Yani $n$ bit × $n$ bit için $2n$ bit gerekir. Burada $31 \times 31 = 961 < 1024$ olduğundan 10 bit yeterlidir.

### 1.19 TEST ve CMP

TEST işlenenleri AND'ler, CMP çıkarır. İkisinde de sonuç saklanmaz, yalnız bayraklar etkilenir. Mimaride bu, yazma bitinin 0 yapılmasıyla sağlanır. Bir yazmacın 100'den büyük olup olmadığı CMP ile test edilir. Cevap anahtarında yanlış ifade olarak "bir yazmacın 0'a eşit olup olmadığını test etmek için TEST kullanılamaz" işaretlidir (ekrandan, 00:50:00).

> **Ders sonrası not:** Hoca açıklamada sıfır testi için çıkarma (CMP) kullanmanın uygun olduğunu söyledi. Bu, TEST'in kullanılamayacağı anlamına gelmez. TEST R1, R1 yazmacı kendisiyle AND'ler ve sonuç 0 ise Z bayrağı 1 olur. Bu yüzden sıfır testi TEST ile de yapılabilir ve anahtardaki ifade bu nedenle yanlıştır.

### 1.20 Bit manipülasyonu

XOR R1, R1 bütün bitleri sıfırlar; derste $R5 \leftarrow 0$ böyle yapılmıştı. Tüm bitleri tersine çevirmek için NEG R1 kullanılması ise yanlıştır. NOT bit bit değil alır. NEG ise ikiye tümleyen alır, yani bire tümleyene 1 ekler. Bu yüzden ikisi farklıdır.

### 1.21 Kaydır-topla çarpıcı veri yolu

Son beş soru 4 bitlik iki işaretsiz sayının çarpımını yapan bir veri yolu üzerinedir (shift and add multiplier). Bütün yazmaçlar ortak saatle tetiklenir, yani devre senkrondur. Kalın çizgiler çok bitlik yolu, ince çizgiler tek biti gösterir. "<<1" etiketli kombinasyonel devre A'yı bir sola öteler. ">>1" etiketli devre B'yi bir sağa öteler. Kilit cümle şudur: AND kapısıyla A yazmacının her biti, B yazmacının en düşük anlamlı bitiyle işleme girer. Toplayıcının çıkışı P'ye yazılır ve P toplayıcının ikinci girişine geri beslenir ($P \leftarrow P + X$). Ayrıca bir de $C_{out}$ vardır (ekrandan, 00:55:00).

Hoca yapıyı anlamak için bir örnek çalıştırır: $14 \times 10 = 140$, $14 = 1110_2$, $10 = 1010_2$ (ekrandan, 01:00:00).

| Adım | A (ötelenmiş) | B'nin en düşük biti | AND sonucu |
|---|---|---|---|
| 1 | 1110 | 0 | 0000 |
| 2 | 11100 | 1 | 11100 |
| 3 | 111000 | 0 | 000000 |
| 4 | 1110000 | 1 | 1110000 |

Sıfır çıkan adımlar toplama bir şey katmaz. Toplam $1110000_2 + 0011100_2 = 1\,0001100_2$'dir; 7 bitlik sonuç $0001100$ ve elde 1 birlikte $1000\,1100_2 = 140$ eder.

- A yazmacı: A üç kez ötelenip $1110000$ olur, bu da 7 bittir. Daha kısa olursa ötelenen bitler kaybolur. En az 7 bit.
- B yazmacı: Sağa ötelenirken dışarı çıkan bit kullanılmaz; yalnız en düşük bit okunur. 4 bit yeterlidir.
- Toplayıcı: 7 bitlik sayılar toplanır, 7 bit.
- P yazmacı: 7 bit. Elde $C_{out}$ ayrıca tutulduğu için toplam 8 bitlik sonuç saklanır.
- Saat sayısı: B'nin 4 bitinin her biri bir turda işlenir, 4 saat darbesi.

**Soru:** P 7 mi 8 mi? **Cevap:** Soruda $C_{out}$ özellikle verilmiştir. Elde orada tutulduğu için P 7 bittir; elde ile birlikte 8 bitlik sonuç elde edilir.

## 2. Tek çevrimli bilgisayar ve kontrol sözcüğünün tekrarı

Tek çevrimli bilgisayarın iki tür bileşeni vardır. Senkron bileşenler, örneğin yazmaçlar, yalnız yükleme (load enable) sinyali geldiğinde ve saatin yükselen ya da düşen kenarında değişir. Senkron olmayan bileşenler, örneğin MUX'lar, girişe veri gelir gelmez çıkış üretir ve saate ihtiyaç duymaz. Önceki haftalarda yazmaç dosyası (register file), MUX B, fonksiyon birimi (G seçimiyle toplama-çıkarma), MUX F ve bellekten gelen veri için MUX D kurulmuştu.

### 2.1 Kontrol sözcüğü ve mikro işlemler

Çoğu işlem şu kalıptadır: A kanalından bir kaynak yazmaç, B kanalından bir kaynak yazmaç, bir işlem (toplama, çıkarma, AND...) ve bir hedef yazmaç. Bazı işlemler bu kalıba uymaz. Kitaptaki mikro işlem tablosu (ekrandan, 01:20:00, Table 9-6):

| Mikro işlem | DA | AA | BA | MB | FS | MD | RW |
|---|---|---|---|---|---|---|---|
| $R1 \leftarrow R2 - R3$ | R1 | R2 | R3 | Register | $F = A + \overline{B} + 1$ | Function | Write |
| $R4 \leftarrow sl\ R6$ | R4 | — | R6 | Register | $F = sl\ B$ | Function | Write |
| $R7 \leftarrow R7 + 1$ | R7 | R7 | — | — | $F = A + 1$ | Function | Write |
| $R1 \leftarrow R0 + 2$ | R1 | R0 | — | Constant | $F = A + B$ | Function | Write |
| Data out $\leftarrow R3$ | — | — | R3 | Register | — | — | No Write |
| $R4 \leftarrow$ Data in | R4 | — | — | — | — | Data in | Write |
| $R5 \leftarrow 0$ | R5 | R0 | R0 | Register | $F = A \oplus B$ | Function | Write |

Sola öteleme ($R4 \leftarrow sl\ R6$) tek işlenenlidir. Öteleme B kanalı üzerinden yapılır ve A kanalına ne verildiği önemsizdir. Fonksiyon biriminin çıkışında MF Select ile öteleyicinin (H) sonucu seçilir.

$R7 \leftarrow R7 + 1$ için önce fonksiyon listesinde "A'ya bir ekle" olup olmadığına bakılır. $F = A + 1$ vardır ve kodu 0001'dir. A kanalına R7 verilir. Sonuç yine R7'ye yazılacağı için RW = 1 (Write) olur.

> **Hocanın vurgusu:** Fonksiyon listesinde sıfır atama ($F = 0$) yoktur. Ama aynı yazmaç kendisiyle XOR'lanırsa ($R2 \oplus R2$, ya da tablodaki gibi $R0 \oplus R0$) sonuç 0 olur ve hedefe yazılır. Yani assembly'deki "sıfırla" komutu bu donanımla gerçekleştirilebilir. Function select tablosu, yapılabileceklerin sınırı değildir.

Kontrol sözcüğünün kodlaması (ekrandan, 01:25:00, Table 9-5):

| Alan | Kodlama |
|---|---|
| DA, AA, BA | R0 = 000, R1 = 001, …, R7 = 111 |
| MB | Register = 0, Constant = 1 |
| FS | $F=A$: 0000, $F=A+1$: 0001, $F=A+B$: 0010, $F=A+B+1$: 0011, $F=A+\overline{B}$: 0100, $F=A+\overline{B}+1$: 0101, $F=A-1$: 0110, $F=A$: 0111, $F=A \wedge B$: 1000, $F=A \vee B$: 1001, $F=A \oplus B$: 1010, $F=\overline{A}$: 1011, $F=B$: 1100, $F=sr\ B$: 1101, $F=sl\ B$: 1110 |
| MD | Function = 0, Data in = 1 |
| RW | No Write = 0, Write = 1 |

Hoca bu tablonun final için çok iyi bir örnek olduğunu, benzerlerinin kendiniz için kurulabileceğini söyler. Sınavda bu tür tabloların verileceğini, ezber beklenmediğini ve tablolar yorumlanarak soruların çözüleceğini belirtir.

## 3. Komut biçimleri

Assembly'de yazılan bir komut assembler tarafından 16 bitlik bir ikili sayıya çevrilir. Bu sayı üç biçimden birindedir (ekrandan, 01:30:00):

| Biçim | 15–9 | 8–6 | 5–3 | 2–0 |
|---|---|---|---|---|
| (a) Register | Opcode | Destination register (DR) | Source register A (SA) | Source register B (SB) |
| (b) Immediate | Opcode | DR | SA | Operand (OP) |
| (c) Jump and Branch | Opcode | Address (AD) Left | SA | Address (AD) Right |

### 3.1 Register biçimi

SA ve SB kanallarındaki yazmaçlar bir işleme sokulur ve sonuç DR'ye yazılır: $R[DR] \leftarrow R[SA] + R[SB]$. Örnek: `ADD R1, R2, R3` için DR = 001, SA = 010, SB = 011 olur. Yazmaç alanları 3 bit olduğu için bu makinede 8 yazmaç vardır.

> **Ders sonrası not:** Hoca opcode'un "en yüksek anlamlı 6 bit" olduğunu söyledi. Slayttaki biçimde opcode 15–9 arasındaki 7 bittir; ADD'in opcode'u 0000010'dur.

### 3.2 Immediate biçimi

Opcode, DR ve SA aynıdır; SB yerine 3 bitlik bir sabit (OP) gelir. Bu yüzden eklenebilecek sabit 0 ile 7 arasındadır.

> **Hocanın vurgusu:** `ADD R1, R2, #3` yazılır, `ADD R1, #3, R2` yazılmaz. Sebep tamamen donanımdır. Sabit değer yalnız MUX B 1 seçilerek B kanalından aktarılabilir. A kanalından sabit girilemez, bu yüzden sabit her zaman kaynak B konumunda yazılır.

Sabit değerin kendisi program belleğindeki komutun içindedir. İşlemci komutun en düşük anlamlı 3 bitini alır ve sabit girişine (Constant in) verir.

### 3.3 Jump ve branch biçimi

Atlanacak miktar 6 bitlik bir adrestir. Bu adresin üç biti sol tarafa (8–6), üç biti sağ tarafa (2–0) koyulur; ortada SA kalır. Örneğin "R1 sıfır değilse PC'yi 4 artır" gibi bir komutta SA alanına R1 (001) yazılır. 4 değeri de iki parçaya bölünerek AD alanlarına yerleştirilir.

> **Ders sonrası not:** Hoca 4'ün karşılığını "0,0,1,0,0,0,0" diye yazdı, sonra bit sayısında takıldı. 6 bitlik AD alanında 4, $000100_2$'dir: AD Left = 000, AD Right = 100. Ayrıca derste örnek olarak geçen "jump not zero" komutu bu makinenin komut kümesinde yoktur; kümedeki koşullu dallanmalar BRZ ve BRN'dir.

20 satırlık bir assembly kodu, assembler'dan geçince program belleğine 16 bitlik 20 sözcük olarak yerleşir. PC başta belki sıfırı gösterir ve her komutta çoğunlukla 1 artar. Dallanma komutunda ise PC'nin ne kadar değişeceğini komuttaki adres alanı belirler.

## 4. Basit bilgisayarın komut kümesi

### 4.1 Opcode ve function select farkı

> **Hocanın vurgusu:** Operation code ile function select aynı şey değildir; bu çok sık karıştırılır. Opcode bir işlemin (assembly komutunun) kodudur, örneğin MOVA. Function select, ALU'nun içinde ne yapılacağını söyler. Assembly'de sıfır atama diye bir komut olabilir ama function select'te karşılığı olmayabilir. ST (store) gibi komutların ALU ile hiç ilgisi yoktur.

### 4.2 Komut tablosu

Kitaptaki komut tablosu (ekrandan, 01:40:00 ve 01:50:00, Table 9-8). Yıldızlı komutların hepsinde ayrıca $PC \leftarrow PC + 1$ yürütülür.

| Komut | Opcode | Anımsatıcı | Biçim | Açıklama | Bayrak |
|---|---|---|---|---|---|
| Move A | 0000000 | MOVA | RD, RA | $R[DR] \leftarrow R[SA]$ | N, Z |
| Increment | 0000001 | INC | RD, RA | $R[DR] \leftarrow R[SA] + 1$ | N, Z |
| Add | 0000010 | ADD | RD, RA, RB | $R[DR] \leftarrow R[SA] + R[SB]$ | N, Z |
| Subtract | 0000101 | SUB | RD, RA, RB | $R[DR] \leftarrow R[SA] - R[SB]$ | N, Z |
| Decrement | 0000110 | DEC | RD, RA | $R[DR] \leftarrow R[SA] - 1$ | N, Z |
| AND | 0001000 | AND | RD, RA, RB | $R[DR] \leftarrow R[SA] \wedge R[SB]$ | N, Z |
| OR | 0001001 | OR | RD, RA, RB | $R[DR] \leftarrow R[SA] \vee R[SB]$ | N, Z |
| Exclusive OR | 0001010 | XOR | RD, RA, RB | $R[DR] \leftarrow R[SA] \oplus R[SB]$ | N, Z |
| NOT | 0001011 | NOT | RD, RA | $R[DR] \leftarrow \overline{R[SA]}$ | N, Z |
| Move B | 0001100 | MOVB | RD, RB | $R[DR] \leftarrow R[SB]$ | |
| Shift Right | 0001101 | SHR | RD, RB | $R[DR] \leftarrow sr\ R[SB]$ | |
| Shift Left | 0001110 | SHL | RD, RB | $R[DR] \leftarrow sl\ R[SB]$ | |
| Load Immediate | 1001100 | LDI | RD, OP | $R[DR] \leftarrow zf\ OP$ | |
| Add Immediate | 1000010 | ADI | RD, RA, OP | $R[DR] \leftarrow R[SA] + zf\ OP$ | N, Z |
| Load | 0010000 | LD | RD, RA | $R[DR] \leftarrow M[SA]$ | |
| Store | 0100000 | ST | RA, RB | $M[SA] \leftarrow R[SB]$ | |
| Branch on Zero | 1100000 | BRZ | RA, AD | $R[SA] = 0$ ise $PC \leftarrow PC + se\ AD$, değilse $PC \leftarrow PC + 1$ | N, Z |
| Branch on Negative | 1100001 | BRN | RA, AD | $R[SA] < 0$ ise $PC \leftarrow PC + se\ AD$, değilse $PC \leftarrow PC + 1$ | N, Z |
| Jump | 1110000 | JMP | RA | $PC \leftarrow R[SA]$ | |

### 4.3 Taşıma ve aritmetik komutlar

`MOVA R2, R1`, R1'i R2'ye aktarır ($R2 \leftarrow R1$). Tablodaki biçim (Format) ve açıklama (Description) sütunları çok önemlidir, çünkü hangi kanalın kullanıldığını söyler. MOVA'da B kanalı kullanılamaz; MOVB'de kaynak B kanalından gelir.

Function select tablosunda çıkışa A'yı yansıtan iki kod vardır: 0000 ve 0111. MOVA bunlardan birini kullanabilir, hangisi olduğu fark etmez. MOVB'nin çıkışa B'yi yansıtması gerekir; bunun için tek seçenek $F = B$ (1100) kodudur. Hoca burada üst seviyedeki bir komuttan arka planda hangi fonksiyonun çağrılacağını yorumlamayı gösterir.

INC için tabloda B'yi artıran bir fonksiyon yoktur, yalnız $F = A + 1$ vardır. Bu yüzden INC'nin kaynağı A kanalıdır. Aynı şekilde DEC için yalnız $F = A - 1$ (0110) vardır. Azaltma yapılacaksa kaynak A kanalına verilmeli ve FS = 0110 seçilmelidir. ADD ve SUB'da iki kanal da kullanılır.

### 4.4 LDI, ADI ve sıfırla genişletme

`LDI R3, 3` bir yazmaca sabit 3 değerini yükler. Üç biçimden immediate biçimine karşılık gelir. OP alanı 3 bittir ve 3 değeri $011$ olarak yazılır. Yazmaç ise belki 8 bittir. 3 bitlik bir sayı 8 bitlik yola doğrudan atanamaz ya da toplanamaz. Bu yüzden sayının önü sıfırla doldurulur (zero fill, zf):

$$011 \xrightarrow{zf} 0000\,0011$$

Değer yine 3'tür; yapılan şey yalnız bit uzunluğunu uyumlu hale getirmektir. `ADI R7, R2, 5` de aynı ön işlemi yapar: $R7 \leftarrow R2 + zf\ 5$.

### 4.5 LD ve ST

Hoca belleği beyaz tahtaya çizerek anlatır: belleğin bir adres girişi, bir veri girişi ve bir veri çıkışı vardır.

LD (load) okumadır. Bellekten okumak için belleğe adres söylenmelidir. Adres A kanalından çıkar (Address out); B kanalı veri çıkışı (Data out) olarak yazma için kullanılır. Örneğin A kanalına 120 çıkarsa belleğin 120. gözündeki değer veri hattına konur ve hedef yazmaca yüklenir.

ST (store) yazmadır. Okuma/yazma ayrı bir kontrol ucuyla seçilir. Yazılacak veri B kanalından çıkar; örneğin R5'in içeriği. Adres A kanalından gelir; örneğin R1'de 120 varsa R5'in içeriği belleğin 120. gözüne yazılır. ST'de hedef yazmaç yoktur.

### 4.6 BRZ, BRN ve işaretle genişletme

> **Hocanın vurgusu:** Dallanma komutları kilit ve önemli bir kısımdır.

BRZ'den önce çoğunlukla bayrakları etkileyen bir işlem bulunur. Örneğin bir SUB yapılır ve ALU çıkışındaki bayraklar değişir. Sıfır bayrağı set olduysa programın etiketli satıra dallanması istenir. Assembler her satırın PC değerini bildiği için etiketle dallanma satırı arasındaki farkı bir offset olarak hesaplar ve AD alanına koyar.

Bu offset pozitif ya da negatif olabilir, çünkü dallanılan yer önceki ya da sonraki bir satır olabilir. AD 6 bittir ama PC belki 15 bittir. Toplama yapılabilmesi için AD 15 bite tamamlanmalıdır. Offset işaretli olduğundan sıfırla değil işaretle genişletilir (sign extend, se). En üst bit 1 ise kalan bütün yeni bitler 1, 0 ise 0 ile doldurulur. Böylece sayının değeri değişmez.

BRN ile BRZ arasındaki tek fark kontrol edilen koşuldur: biri sıfıra eşitliğe, diğeri sıfırdan küçüklüğe bakar.

### 4.7 Jump

Branch PC'yi göreli bir değerle artırır ya da azaltır. Jump ise PC'yi doğrudan R[SA]'daki değere ayarlar.

## 5. Bellekteki ikili komutları çözme

Program belleği (ya da program ve veriyi birlikte tutan genel bellek) assembler'ın ürettiği 16 bitlik sözcükleri içerir. Bir sözcüğün ne yaptığını anlamak için önce ilk bitleri opcode tablosuyla karşılaştırılır, sonra o komutun biçimine göre alanlar ayrılır (ekrandan, 01:55:00, Table 9-9):

| Bellek içeriği | Opcode | Diğer alanlar | İşlem |
|---|---|---|---|
| 0000101 001 010 011 | 5 (Subtract) | DR:1, SA:2, SB:3 | $R1 \leftarrow R2 - R3$ |
| 0100000 000 100 101 | 32 (Store) | SA:4, SB:5 | $M[R4] \leftarrow R5$ |
| 1000010 010 111 011 | 66 (Add Immediate) | DR:2, SA:7, OP:3 | $R2 \leftarrow R7 + 3$ |
| 1100000 101 110 100 | 96 (Branch on Zero) | AD: 44, SA:6 | $R6 = 0$ ise $PC \leftarrow PC - 20$ |
| 0000000011000000 | — | Data = 192 | — |

Hoca SUB komutunu tablonun 25. satırında, veri sözcüğünü 70. satırında gösterir.

- SUB satırında opcode tabloyla eşleşir. Biçim DR, SA, SB'dir, yani R2'den R3 çıkarılıp R1'e yazılır.
- ST satırında hedef yazmaç yoktur; DR alanı önemsizdir (don't care). SA = R4, SB = R5. Açıklama $M[SA] \leftarrow R[SB]$ olduğundan R5'in değeri R4'ün gösterdiği bellek gözüne yazılır.
- ADI satırında en yüksek 7 bit ADI ile eşleşir. DR = R2, SA = R7, OP = 3, yani $R2 \leftarrow R7 + 3$.
- BRZ satırında sol ve sağ AD parçaları yan yana getirilir: $101$ ve $100$ → $101100_2$. En üst bit 1 olduğu için sayı negatiftir. Bire tümleyeni $010011_2$, 1 eklenince $010100_2 = 16 + 4 = 20$ olur. Offset $-20$'dir, yani R6 sıfırsa PC 20 azalır.

> **Ders sonrası not:** Kitaptaki tabloda bu alan "AD: 44" diye yazılır; bu, $101100_2$'nin işaretsiz okunuşudur. Komut tanımında AD işaretle genişletildiği için PC'ye eklenen değer $-20$'dir. Hocanın sonucu doğrudur.

Son satırda $0000000\ldots$ ile başlayan bir sözcük vardır. İlk bakışta MOVA'ya benzer. Ancak bu adres program belleğinin bittiği, bellek haritasında program olarak tanımlı olmayan bir bölgededir. İşlemci burayı komut değil veri olarak görür ve değeri ikiye tümleyenle 192 olarak okur (kitapta komutun yürütülmesinden sonra 80 olduğu belirtilir). Hoca sınavda böyle bir satır koyulmayacağını, yalnız program belleğinin verileceğini söyler.

Komutların başındaki yıldız ve tablonun altındaki not, normal komutlarda PC'nin 1 arttığını söyler. Dallanmada PC'ye offset eklenir, jump'ta PC'ye doğrudan değer atanır.

## 6. Tam tek çevrimli bilgisayar ve komut çözücü

### 6.1 Eklenen bileşenler

Bu yeni parçalar eklenmeden önce kontrol sözcüğü 16 bitti. Şimdi şu eklemeler yapılır:

- Veri belleği: artık bellekten değer okunabilir ve belleğe yazılabilir.
- MW (memory write): belleğe yazma izni.
- PL (program load): PC'nin normal artışı dışında değişmesi gerektiğinde 1 olur.
- JB (jump/branch): koşulsuz dallanmada (jump) 1 olur.
- BC (branch condition): koşullu dallanmada hangi koşula bakılacağını seçer.

Komut belleği (instruction memory) ayrı bir kutudur. Örneğin `ADI R3, R2, 3` komutundaki 3 bu bellekteki komutun içindedir. Komutun en düşük 3 biti alınıp sıfırla genişletilir ve sabit girişine verilir. Önceki çizimde bu bağlantı açıkta kalmıştı; şimdi kapatılır.

Jump yapılacaksa JB = 1 verilir ve A kanalındaki değer PC'ye yüklenir. Branch yapılacaksa komuttaki iki 3 bitlik AD parçası birleştirilip PC'ye eklenir. PC bloğunun içinde bir toplayıcı olduğu düşünülebilir. Dallanma kontrol birimi (branch control) bir lojik birimdir: BRZ, BRN gibi koşulları kontrol eder ve koşul sağlanırsa PC'yi değiştirir.

### 6.2 20 bitlik kontrol sözcüğü ve komut çözücü

Kontrol sözcüğünün alanları (ekrandan, 02:10:00):

| Bitler | 19–17 | 16–14 | 13–11 | 10 | 9–6 | 5 | 4 | 3 | 2 | 1 | 0 |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Alan | DA | AA | BA | MB | FS | MD | RW | MW | PL | JB | BC |

> **Hocanın vurgusu:** Komut 16 bit, kontrol sözcüğü ise 20 bittir. Komut daha sıkışık bir bilgidir. İşlemci program belleğinden okuduğu komuttan kontrol sinyallerini kendisi üretmelidir.

Bu işi komut çözücü (instruction decoder) yapar. DR, SA ve SB alanları olduğu gibi DA, AA ve BA'ya geçer. Geri kalan bütün kontrol sinyalleri opcode'dan türetilir. Gerçek tasarımda bunun için Karnaugh haritaları gibi yöntemlerle en uygun devre bulunur. Örneğin opcode'un en yüksek biti (15) doğrudan MB'yi sürer: 1 ise sabit (immediate) kullanılır. BC ise 9. biti olduğu gibi kullanır. Sonuçta birkaç kapıdan oluşan basit bir devre kontrol sözcüğünü otomatik üretir.

Bir komut bitince PC kendi içindeki sayaçla bir artar. Yeni adres komut belleğine gider ve sonraki komut çözücüye girer. Çözücü gereken bütün kontrol sözcüğü değerlerini çıkarır.

### 6.3 Opcode düzeni ve çözücü doğruluk tablosu

Opcode'lar rastgele verilmemiştir. 000 ile başlayanlar fonksiyon birimini kullanan yazmaç işlemleridir. 001 okuma, 010 yazma, 1100 koşullu dallanma, 111 koşulsuz atlamadır. Bu düzen çözücünün çok basit olmasını sağlar. Doğruluk tablosu (ekrandan, 02:15:00, Table 9-10):

| Komut türü | 15 | 14 | 13 | 9 | MB | MD | RW | MW | PL | JB | BC |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Fonksiyon birimi, yazmaçlarla | 0 | 0 | 0 | X | 0 | 0 | 1 | 0 | 0 | X | X |
| Bellek okuma | 0 | 0 | 1 | X | 0 | 1 | 1 | 0 | 0 | X | X |
| Bellek yazma | 0 | 1 | 0 | X | 0 | X | 0 | 1 | 0 | X | X |
| Fonksiyon birimi, yazmaç ve sabitle | 1 | 0 | 0 | X | 1 | 0 | 1 | 0 | 0 | X | X |
| Sıfırda koşullu dallanma (Z) | 1 | 1 | 0 | 0 | X | X | 0 | 0 | 1 | 0 | 0 |
| Negatifte koşullu dallanma (N) | 1 | 1 | 0 | 1 | X | X | 0 | 0 | 1 | 0 | 1 |
| Koşulsuz atlama | 1 | 1 | 1 | X | X | X | 0 | 0 | 1 | 1 | X |

Hoca satırları örnekle yorumlar:

- `R7 ← R2 + R5` gibi bir fonksiyon işleminde MB = 0'dır, çünkü sabit eklenmez. Sonuç fonksiyon biriminden gelir (MD = 0) ve bir yazmaca yazılır (RW = 1).
- `R2 + 5` gibi sabitli işlemde MB = 1 olur.
- MD, yazmaca yazılacak verinin bellekten mi fonksiyon biriminden mi geleceğini seçer. Bellek okumada MD = 1, RW = 1 olur.
- MW yalnız bellek yazma satırında 1'dir.
- PL, PC'nin 1 yerine verilen değer kadar değişmesi gereken dallanma ve atlama satırlarında 1'dir. Atlamada JB = 1, negatif dallanmada BC = 1 olur.

Tablonun altındaki örnekleri incelemeyi hoca öğrencilere alıştırma olarak bırakır.

## 7. Kritik yol ve saat periyodu

Tek çevrimli bilgisayarda bir komutun en uzun süren yolu düşünülür. PC güncellenir, komut belleğine erişilir, yazmaçlar okunur ve MUX B'den geçilir. Fonksiyon biriminde işlem yapılır, MUX D'den geçilir ve sonuç yazmaca yazılır. MUX'lar da anında çıkış vermez, bir kapı gecikmesi vardır. Gecikmeler (ekrandan, 02:30:00):

| Bileşen | Gecikme |
|---|---|
| PC | 0,2 ns |
| Instruction memory | 4 ns |
| Register file (Read) | 0,6 ns |
| MUX B | 0,2 ns |
| Function unit or Data memory | 4 ns |
| MUX D | 0,2 ns |
| Register file (Write) | 0,6 ns |
| Toplam (kritik yol) | 9,8 ns |

Saat periyodu en az 9,8 ns olmalıdır. Örneğin 10 ns'lik bir saatle komut tamamlanır. Saat 5 ns verilirse bir komut daha bitmeden sistem yeni komutu başlatır ve sonuçlar oluşmadan program ilerler. Saat frekansı bu hesaptan belirlenir.

Komut belleği ve fonksiyon birimi 4'er ns'nin altına inmiyorsa işlemciyi hızlandırmak için başka mimariler gerekir. Biri çok çevrimli (multi-cycle) bilgisayardır; ders bu mimariye girmez, yalnız varlığını söyler. Diğeri boru hattıdır.

**Soru:** Çok çevrimli mimaride bu işlemler ayrı iş parçacıkları gibi mi çalışır, mantığı nasıldır? **Cevap:** Tek çevrimde iş bir saat periyodunda bitiyordu. Çok çevrimlide iş birden çok saatte yapılır. Tek çevrimli makinede komut belleği 4 ns sonra işini bitirir ama diğer birimler bitene kadar boş bekler. Bunun yerine bir komut çözülüp işlenirken sonraki komut komut belleğinden okunmaya başlanabilir. Tek çevrimli bilgisayar bunu yapamaz, mecburen bekler.

## 8. Boru hattına (pipeline) giriş

### 8.1 Fikir ve benzetme

Bir saat çevrimindeki iş uzunsa, iş parçalara bölünür. Hoca bunu çamaşırhaneyle anlatır. Yıkama, kurutma ve ütüleme işlerini tek kişi yaparsa her çamaşır bir işi bitirmeden diğerine geçemez ve iş çok uzun sürer. Yanınıza iki kişi alıp her birini bir makinenin başına koyarsanız, her biri işini bitirdikçe çamaşırı sonrakine verir. Büyük bir iş paketlere bölünüp her paket ayrı birime verilince çok daha verimli olur. "Boru hattı" adı da girişe verilen bir şeyin aşamalardan geçerek ürüne dönüştüğü fabrika modelinden gelir.

### 8.2 Aşamalar

Tek saatteki iş şu aşamalara bölünür (ekrandan, 02:40:00):

1. Instruction Fetch (komutu getir): PC'nin gösterdiği komutu program belleğinden getirmek. Komut belleği 4 ns sürdüğü için bu ayrı bir iştir.
2. Instruction Decode (komutu çöz): 16 bitlik ikili komutu çözücüye verip kontrol sinyallerini üretmek.
3. Operand Fetch (işlenenleri al): Örneğin `ADD R1, R2, R3` için R2 ve R3'ü yazmaç dosyasından A ve B kanallarına çıkarmak.
4. Execute (işle): Function select'e göre toplama, çıkarma gibi işlemi yapmak.
5. Write Back (geri yaz): Sonucu hedef yazmaca yazmak.

### 8.3 Dört aşamalı örnek ve çevrim sayısı

Aşama sayısı 5 olmak zorunda değildir; 4 ya da 11 olabilir. ARM işlemcilerde aşama sayısı çok daha yüksektir. Hoca anlaşılır olsun diye 4 aşamalı bir örnek alır. Komut getirme ve çözme kısa sürdüğü için birleştirilir; aşamalar IF (2 ns), OF (3 ns), EX (5 ns), WB (2 ns) olur. Örnek komut dizisi `ADD R1, R2, R5`, `SUB R1, R5, 3`, `OR R1, R2, R2` biçimindedir (ekrandan, 02:50:00).

Hoca sınıfa güç verildiğinde ilk ne olacağını sorar. Bir öğrenci ilk komutun bellekten alınacağını söyler. PC başta 0'dır (ya da 1). İlk çevrimin sonunda birinci komutun IF'i yapılmıştır. İkinci çevrimde birinci komut OF'a geçer.

**Soru:** İkinci çevrimde ilk komut çözülürken sonraki komut da getirilecek mi? **Cevap:** Evet, işin güzelliği buradadır. IF birimi boş kalmasın diye ikinci komutu getirir. Üçüncü çevrimde birinci komut EX'te, ikinci komut OF'ta, üçüncü komut IF'te olur ve hiçbir birim boş kalmaz.

| Komut | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|---|---|---|---|---|---|---|---|
| 1. komut | IF | OF | EX | WB | | | |
| 2. komut | | IF | OF | EX | WB | | |
| 3. komut | | | IF | OF | EX | WB | |
| 4. komut | | | | IF | OF | EX | WB |

İlk sonuç ancak 4. çevrimin sonunda çıkar; bu gecikmeye latency denir. Sonrasında her çevrimde bir komut tamamlanır. 4 komut için toplam 7 çevrim gerekir:

$$\text{çevrim sayısı} = \text{komut sayısı} + \text{aşama sayısı} - 1 = 4 + 4 - 1 = 7$$

**Soru:** Bir komut çalışıyorken neden tek çevrim yerine 5 çevrime geçtik? **Cevap (bir öğrencinin yorumuyla):** Kazanç aşamaların bağımsız çalışmasından gelir. Tek ya da az sayıda komut için anlamı yoktur. Çok sayıda komutta ise saniyede işlenen komut sayısı ciddi artar. Bu ölçüye MIPS (Mega Instructions Per Second) denir; bir işlemcinin saniyede kaç milyon komut işlediğini gösterir.

### 8.4 Süre hesabı ve karşılaştırma

Saat periyodu en yavaş aşamaya göre seçilir. EX 5 ns sürdüğü için saat 5 ns olur (bir öğrenci de bunu söyler). Hesaplar (ekrandan, 02:55:00):

- 4 komut: $7 \times 5\ \text{ns} = 35\ \text{ns}$.
- 20 komut: $20 + 4 - 1 = 23$ çevrim; $23 \times 5\ \text{ns} = 115\ \text{ns}$.
- Aynı işler tek çevrimli makinede: kritik yol $2 + 3 + 5 + 2 = 12$ ns. 20 komut için $20 \times 12\ \text{ns} = 240\ \text{ns}$.

Boru hattı burada yaklaşık $240 / 115 \approx 2{,}09$ kat hızlanma sağlar (ara adım eklendi). Hoca komut sayısı arttıkça 3–4 katlık bir iyileşme görüleceğini söyler.

> **Ders sonrası not:** Hoca bu hesabı "multi-cycle computer" mimarisi diye adlandırdı. Kitapta çok çevrimli (multiple-cycle) bilgisayar ile boru hatlı (pipelined) bilgisayar ayrı tasarımlardır. Burada yapılan $n + k - 1$ hesabı boru hattına aittir. Ayrıca $n$ büyüdükçe hızlanma $12/5 = 2{,}4$'e yaklaşır. Hocanın söylediği 3–4 kat, aşama sayısı daha fazla olan boru hatları için büyük olasılıkla geçerlidir.

> **Ek bilgi (derste anlatılmadı):** $k$ aşamalı ve saat periyodu $t$ olan bir boru hattında $n$ komutun süresi $(n + k - 1)\,t$'dir. Tek çevrimli makinede süre $n \cdot T_{tek}$'tir. $n \to \infty$ için hızlanma $T_{tek}/t$ oranına yaklaşır. Aşamalar ne kadar dengeli bölünürse bu oran aşama sayısına o kadar yaklaşır.

### 8.5 Tehlikeler (hazard)

Bazı komut dizileri boru hattına bu kadar düzgün uymaz. Örnek (ekrandan, 02:55:00):

```text
R3 <- R1 + R2
R4 <- R3 x 5
```

Birinci komut EX aşamasındayken R3'ün yeni değeri henüz yazılmamıştır. Aynı anda ikinci komut OF aşamasında R3'ü okur ve eski değeri kullanır. İkinci komut R3 yerine bağımsız bir yazmaç (örneğin R9) kullansaydı sorun olmazdı. Bunu önlemek için böyle durumları önceden sezen devreler koyulur ve ikinci komut bir çevrim bekletilir. Bu boşa geçen bir çevrimdir ama mecburidir.

Dallanmalar da gecikme yaratır. Dallanılan yerin PC değeri belli olana kadar boru hattına yanlış komutlar girebilir. ARM'da bunu azaltmak için dallanma tahmini (branch prediction) kullanılır. Hoca bunları kabaca anlattığını, bu konuların günümüzde hâlâ iyileştirilmeye çalışıldığını söyler.

### 8.6 Daha fazla aşama

Hoca ARM boru hattını internette gösterir. ARM10 6 aşamalı bir boru hattı kullanır: fetch, issue, decode, execute, memory, write. İş ne kadar küçük parçalara bölünürse saat periyodu o kadar düşer. Örneğin en uzun aşama EX (5 ns) 2 ns ve 3 ns'lik iki parçaya bölünürse saat periyodu 3 ns'ye iner. Sonra en uzun aşama yine bölünebilir. Hoca ARM'ın yeni sürümlerinin çok daha fazla aşamalı boru hatlarına çıktığını söyler. <!-- BELİRSİZ: Hoca bir yerde "14 ve üzeri", bir yerde "on stage'li" diyor; aşama sayısı kesin değil. -->

## Örnek Sorular

Aşağıdaki sorular ara sınavda sorulmuş ve derste ekranda çözülmüştür. Şıklardan cevap anahtarında işaretli olanlar belirtilmiştir.

**Soru 1** (ekrandan, 00:15:00): 8-bit 2'ye tümleyen gösterime sahip işaretli $A$ ve $B$ sayıları için $A - B$ aritmetik işlem sonucuna göre N (negative), V (overflow) ve Z (zero) bayrak durumları ne olur? $A = (1111\,1111)_2$ ve $B = (0111\,1111)_2$.

a) N=0, V=0, Z=0  b) N=0, V=0, Z=1  c) N=1, V=1, Z=0  d) N=0, V=1, Z=0  e) N=1, V=0, Z=0

> **Çözüm:** $-B = 1000\,0001_2$. $A + (-B) = 1000\,0000_2$, son iki elde 1 ve 1. Z = 0, N = 1, $V = 1 \oplus 1 = 0$. Cevap (e).

**Soru 2** (ekrandan, 00:20:00): 2'ye tümleyen 8 bitlik yazılabilecek en küçük binary sayı aşağıdakilerden hangisidir?

a) $(1111\,1111)_2$  b) $(0000\,0000)_2$  c) $(1000\,0000)_2$  d) $(0111\,1111)_2$  e) $(1111\,0000)_2$

> **Çözüm:** Negatif olanlar a ($-1$), c ($-128$), e ($-16$). En küçüğü $-128$. Cevap (c).

**Soru 3** (ekrandan, 00:20:00): Bir yazmaç için belirli bir değer ile ilklendirme yapılmak isteniyorsa kullanılması gereken adresleme modu aşağıdakilerden hangisidir?

a) Doğrudan adresleme (direct addressing)  b) Yazmaç dolaylı adresleme (register indirect addressing)  c) Baz dolaylı adresleme (base relative addressing)  d) Anlık adresleme (immediate addressing)  e) Yazmaç adresleme (register addressing)

> **Çözüm:** Sabit değer komutun içinde verilir. Cevap (d).

**Soru 4** (ekrandan, 00:20:00): 12-bit adres ve 64-bit veri yolu genişliği olan bir bellek modülünün kapasitesi aşağıdakilerden hangisidir?

a) 16 Kbyte  b) 32 Kbyte  c) 64 Kbyte  d) 128 Mbyte  e) 256 Kbyte

> **Çözüm:** $2^{12} \times 64$ bit $= 2^{12} \times 8$ bayt $= 32$ KB. Cevap (b). <!-- BELİRSİZ: d ve e şıklarının birimleri karenin altında kısmen kesik; "128 Mbyte" ve "256 Kbyte" okundu. -->

**Soru 5** (ekrandan, 00:25:00): 8 bit 2'ye tümleyen gösterime sahip $A = (1011\,0100)_2$ sayısı için "Aritmetik Shift Right" işlemi sonucunun onluk taban karşılığı (ASR), "Aritmetik Shift Right" işlemi sonucu taşma bitinin değeri (ASR-V) ve "Aritmetik Shift Left" işlemi sonucu taşma bitinin değeri (ASL-V) aşağıdakilerden hangisinde doğru olarak verilmiştir?

| Şık | ASR | ASR-V | ASL-V |
|---|---|---|---|
| a | −38 | 1 | 0 |
| b | 90 | 0 | 0 |
| c | 104 | 1 | 1 |
| d | −38 | 0 | 1 |
| e | 104 | 0 | 1 |

> **Çözüm:** ASR: $1101\,1010_2 = -38$, işaret değişmez, V = 0. ASL: $0110\,1000_2$, işaret değişir, V = 1. Cevap (d).

**Soru 6** (ekrandan, 00:25:00): Aşağıdaki komutlardan kaç tanesinin yürütülmesinden sonra PC (program counter) değeri değişir? i. Koşullu Dallanma (BR), ii. Arttırma (INC), … <!-- BELİRSİZ: Komut listesinin geri kalanı ve şıklar karede görülmedi. -->

> **Çözüm (derste sözlü):** Her komuttan sonra bir sonraki komuta geçmek için PC değişir; dolayısıyla listedeki bütün komutlarda PC değişir.

**Soru 7** (derste sözlü, 00:27:19): Komut uzunluğu 20 bit olan ve 32 yazmacı bulunan bir işlemcide, üç yazmaç adresi içeren komut biçiminde en çok kaç farklı işlem tanımlanabilir? <!-- BELİRSİZ: Soru metni ekranda görülmedi; altyazıdan kuruldu. -->

> **Çözüm:** Yazmaç alanı $\log_2 32 = 5$ bit; üç alan 15 bit; opcode $20 - 15 = 5$ bit; $2^5 = 32$ işlem.

**Soru 8** (ekrandan, 00:30:00): $128K \times 16$'lık SRAM modülü kullanılarak $128K \times 64$ kapasitesinde RAM bloğu tasarlanmak isteniyor. Buna göre kaç adet SRAM modülü hangi amaçla kullanılmalıdır?

a) 4 adet – Veriyolu Genişletme  b) 4 adet – Kapasite Genişletme  c) 2 adet – Veriyolu Genişletme  d) 2 adet – Veriyolu Genişletme  e) 2 adet – Kapasite Genişletme

> **Çözüm:** $\frac{128K \times 64}{128K \times 16} = 4$; adres sayısı aynı, kelime genişliği 16 → 64. Cevap (a).

**Soru 9** (ekrandan, 00:30:00): Hafıza birimleri ile ilgili aşağıdaki yazılanlardan hangisi yanlıştır?

a) Statik RAM'lerde bilgi tutucular (latch) içerisinde depolanmaktadır.  b) Statik RAM'lerde bilginin tutulması için herhangi bir tazeleme (refresh) işlemine gerek yoktur.  c) Aynı kapasitedeki statik RAM'ler dinamik RAM'lerden daha pahalıdır.  d) ROM hafıza birimleri kalıcı hafızaya sahiptirler.  e) Dinamik RAM'ler statik RAM'lerden daha fazla güç tüketirler.

> **Çözüm:** Cevap (e).

**Soru 10** (ekrandan, 00:35:00): Şekilde 3 girişli (X, Y, Z) bir kod çözücünün $D_0$–$D_7$ çıkışları X ile işaretli bağlantılarla dört OR kapısına (A, B, C, D) bağlanmıştır. Aşağıdakilerden hangileri doğrudur?

a) $A = \Sigma m(1,2,5,7)$  b) $B = \Sigma m(0,2,4,7)$  c) $C = \Sigma m(0,1,4,6)$  d) $D = \Sigma m(1,3,5,7)$  e) Diğer şıkların tamamı yanlıştır.

> **Çözüm:** Anahtarda (d) işaretliydi. Derste soruya kopyalama sırasında fazladan bir X eklendiği anlaşıldı ve doğru cevabın (e) olduğu açıklandı.

**Soru 11** (ekrandan, 00:40:00): Şekilde verilen 4-FF'lu devrede (her flip-flop bir öncekinin çıkışıyla tetiklenir) başlangıç koşulu $(Q_0,Q_1,Q_2,Q_3) = (1,0,0,1)$ olarak veriliyor. Çıkışların 2 clock sonraki değerleri aşağıdakilerden hangisidir?

a) $(1,0,1,1)$  b) $(1,1,1,0)$  c) $(1,1,0,1)$  d) $(0,1,1,1)$  e) Diğer şıkların tamamı yanlıştır.

> **Çözüm:** $Q_3$ en anlamlı bit: başlangıç 9. Asenkron sayıcı aşağı sayar, 2 saat sonra 7 = $Q_3Q_2Q_1Q_0 = 0111$. Cevap (b).

**Soru 12** (ekrandan, 00:45:00): Şekilde verilen lojik devreye iki-bitlik A ve B sayıları uygulanmaktadır. Aşağıdaki hangi durumda devre çıkışlarından sadece X lojik 1 çıktısı üretmektedir?

a) $A \le B$  b) $A \ge B$  c) $A > B$  d) $A < B$  e) $A = B$

> **Çözüm:** $A = 01$, $B = 10$ denemesinde yalnız X = 1 çıkar. Cevap (d).

**Soru 13** (ekrandan, 00:50:00): Doğrusal geri beslemeli ötelemeli yazmaç (LFSR) devresinde önceki ve sonraki durumlardan hangisi doğru verilmiştir?

a) (0,0,0,0)/(1,0,0,0)  b) (0,1,0,1)/(0,0,1,0)  c) (1,0,0,1)/(0,1,0,0)  d) (0,0,1,1)/(0,0,0,1)  e) (0,1,0,0)/(0,0,1,0)

> **Çözüm:** 0000'dan yine 0000 çıkar, a yanlıştır. 0101'de XOR'a giren bitler 1 ve 1, çıkış 0; sağa kayınca 0010 olur. Cevap (b). <!-- BELİRSİZ: Devre şekli ve soru kökü karede görülmedi. -->

**Soru 14** (ekrandan, 00:50:00): 5-bitlik herhangi iki sayının çarpım sonucunu saklayabilmek için en az kaç bite ihtiyaç vardır?

a) 10  b) 9  c) 8  d) 7  e) 6

> **Çözüm:** $31 \times 31 = 961 < 2^{10}$. Cevap (a).

**Soru 15** (ekrandan, 00:50:00): TEST ve CMP komutlarıyla ilgili aşağıdakilerden hangisi yanlıştır?

a) TEST operandları arasında AND işlemi yapar  b) Her ikisinde de sonuç saklanmaz sadece bayraklar etkilenir  c) CMP operandları arasında çıkarma işlemi yapar  d) Bir yazmaç değerinin 0'a eşit olup olmadığını test etmek için TEST kullanılaMAZ  e) Bir yazmaç değerinin 100'den büyük olup olduğunu test etmek için CMP kullanılır

> **Çözüm:** Cevap (d). TEST R, R ile Z bayrağı okunarak sıfır testi yapılabilir.

**Soru 16** (ekrandan, 00:50:00): Bit manipülasyon işlemleri ile ilgili aşağıdakilerden hangisi yanlıştır? a) R1'in tüm bitlerini 0 olarak clear etmek için XOR R1, R1 komutu kullanılır … <!-- BELİRSİZ: Diğer şıklar karede görülmedi; altyazıya göre "tüm bitleri değiliyle değiştirmek için NEG R1 kullanılır" şıkkı yanlış olarak gösterildi. -->

> **Çözüm (derste sözlü):** NEG ikiye tümleyen alır; bitleri tersine çevirmek için NOT gerekir. Yanlış olan NEG şıkkıdır.

**Soru 17** (ekrandan, 00:55:00): 4-bitlik iki işaretsiz sayının çarpımına ilişkin bir datapath (shift and add multiplier) yapısı verilmiştir. Şekil üzerinde kontrol işaretleri gösterilmemiştir. Tüm yazmaçlar ortak saat sinyali ile tetiklenmektedir. Verilen datapath yapısında A, B ve P uygun boyutlu yazmaçları ifade eder. COUT ise toplama sonrası eldeyi ifade eder. A ve B yazmaçlarında çarpılacak değerlerin hazır olduğunu, P yazmacının ilk değerinin ise 0 olduğunu kabul edebilirsiniz. "<<1" etiketli kombinasyonel devre giriş değerini 1 birim sola öteleyerek çıkışına iletir, ">>1" etiketli kombinasyonel devre giriş değerini 1 birim sağa öteleyerek çıkışına iletir. AND kapısı ile A yazmacının her bir biti B yazmacının en düşük anlamlı biti ile işleme girmektedir. Datapath yapısında ayrıca uygun boyutlu bir de toplayıcı kullanılmıştır. Buna göre:

- (a) A yazmacı en az kaç bitlik olmalıdır? Şıklar: 4, 5, 6, 7, 8.
- (b) B yazmacı en az kaç bitlik olmalıdır?
- (c) Toplayıcı kaç bitlik olmalıdır?
- (d) P yazmacı kaç bitlik olmalıdır?
- (e) Kaç saat işareti sonrasında sonuç elde edilir?

> **Çözüm:** $14 \times 10$ örneğiyle: (a) 7 bit; (b) 4 bit; (c) 7 bit; (d) 7 bit ($C_{out}$ ile birlikte 8 bitlik sonuç); (e) 4 saat darbesi. Sonuç $1000\,1100_2 = 140$.

## Dersin Toparlaması

Dersin ilk yarısında ara sınavın konuları soru çözerek tekrar edildi. Bunlar ikiye tümleyen aritmetik ve bayraklar, aritmetik öteleme, bellek kapasitesi ve modül genişletme, programlanabilir lojik, sayıcılar, LFSR ve kaydır-topla çarpıcıdır. İkinci yarıda tek çevrimli bilgisayar tamamlandı. 16 bitlik komutun üç biçimi (register, immediate, jump/branch), komut kümesi ve opcode ile function select farkı görüldü. Sabitler için sıfırla genişletme, dallanma offset'i için işaretle genişletme kullanıldı ve bellekteki ikili sözcükler tablolar yardımıyla çözüldü. Veri belleği, MW, PL, JB ve BC eklenince kontrol sözcüğü 20 bite çıktı. Bu sözcüğün 16 bitlik komuttan basit bir komut çözücüyle üretildiği gösterildi.

Son bölümde tek çevrimli makinenin saat periyodunun kritik yolla (9,8 ns) sınırlandığı görüldü. Bunu aşmanın yolu olarak boru hattı tanıtıldı. Aşamalar IF, ID, OF, EX ve WB'dir; $n$ komut için $n + k - 1$ çevrim gerekir ve 20 komutluk örnekte 240 ns yerine 115 ns elde edildi. Veri bağımlılığı ve dallanmanın boru hattında yarattığı sorunlar ile dallanma tahmini kısaca söylendi. Dersin bundan sonraki kısmı bu yapı üzerine kurulacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
