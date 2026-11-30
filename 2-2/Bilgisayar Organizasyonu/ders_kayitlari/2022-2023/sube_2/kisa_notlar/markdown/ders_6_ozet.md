# Ders 6 Çalışma Özeti

## Genel Konular

- Dersin kaynağı ve yeri
  - Ders Mano, Kime ve Martin'in "Logic and Computer Design Fundamentals" kitabını izler. Bu derste önce komut kümesi mimarisi (adresleme modları ve komut türleri) işlenir, ardından "Computer Design Basics" bölümüne geçilip tek çevrimli bilgisayarın veri yolu (datapath) ve aritmetik birim tasarımı başlatılır.
  - Amaç, assembly'de yazılan bir komutun (ADD R1, R2; LD; ST; JMP; AND gibi) arka planda hangi donanımla ve hangi kontrol sinyalleriyle gerçekleştiğini anlamaktır. Komut kümesi ile donanım birlikte tasarlanır (hardware/software co-design): kümeye MUL eklemek, arka tarafa bir çarpıcı koymak demektir.
- Komut biçimi (ekrandan, 00:15:00)
  - Bir komut üç alana bölünür: Opcode, Mode, Address or operand.
  - Opcode komutun kimliğidir. Opcode $k$ bit ise kümede en çok $2^k$ komut olabilir (4 bit için $2^4 = 16$; 8 komutluk bir küme için 3 bit yeter).
  - Mode alanı adresleme modunu seçer; son alan yazmaç, adres ya da sabit değeri taşır.
- Program sayacı (PC)
  - PC çözülecek komutun adresini tutar; kontrol birimi o adresteki komutu alır, çözer ve yürütür.
  - Örneklerdeki makinede opcode+mode bir word, adres alanı bir word kapladığı için PC her komutta 2 artar (300, 302, ...).
  - Dallanma komutları aslında PC'ye yeni bir değer yazar. x86'daki instruction pointer aynı kavramdır.
- Akümülatörlü örnek makine (ekrandan, 00:20:00 – 00:25:00)
  - Load ACC, direct address, ADRS = 500: bellekte 500. gözdeki 800 akümülatöre yüklenir ($ACC \leftarrow 800$).
  - Branch if ACC = 0, direct, ADRS = 500 (komut 300'de): $ACC = 0$ ise $PC \leftarrow 500$, değilse $PC \leftarrow 302$.
- Adresleme modları (ekrandan, 00:30:00 – 00:35:00; bellek: 250'de komut, 251'de ADRS = 500, PC = 250, R1 = 400, M[400] = 700, M[500] = 800, M[752] = 600, M[800] = 300)
  - Doğrudan (direct): $ACC \leftarrow M[500] = 800$.
  - Anlık (immediate, `#` ile yazılır): $ACC \leftarrow 500$; bellek erişimi yoktur. Değer komutun 251. gözünde durur.
  - Dolaylı (indirect, köşeli parantezle yazılır): $ACC \leftarrow M[M[500]] = M[800] = 300$; iki kez bellek erişimi.
  - Bağıl (relative): etkin adres $= ADRS + PC = 500 + 252 = 752$, $ACC \leftarrow 600$. Buradaki PC, komut okunduktan sonraki değerdir (252).
  - İndisli (index): etkin adres $= ADRS + R1 = 500 + 400 = 900$, $ACC \leftarrow M[900] = 200$.
  - Yazmaç (register): $ACC \leftarrow R1 = 400$.
  - Yazmaç dolaylı (register indirect): $ACC \leftarrow M[R1] = M[400] = 700$.
  - Her işlemci bütün modları desteklemek zorunda değildir; ama destekledikçe programcının işi kolaylaşır (immediate mod yoksa sabit önce bir yazmaca yüklenmek zorundadır).
- CISC ve RISC
  - CISC (x86 gibi): çok sayıda komut, komut uzunlukları ve yürütme süreleri farklı (çarpma birkaç çevrim, toplama bir çevrim).
  - RISC: az sayıda komut, sabit komut uzunluğu, komutlar aynı sürede çalışır; programcının işi biraz zorlaşır. Ders RISC yaklaşımıyla ilerler.
  - RISC'e load/store mimarisi de denir: veriler önce yazmaçlara yüklenir, işlem yazmaçlarda yapılır, sonuç belleğe yazılır.
- Veri transfer komutları (ekrandan, 00:40:00): LD, ST, MOVE, XCH, PUSH, POP, IN, OUT.
  - XCH üçüncü yazmaç kullanmadan iki yazmacın içeriğini takas eder. PUSH/POP yığın işlemleridir; yığın göstericisi (SP) her işlemde otomatik güncellenir ve hep yığının tepesini gösterir. IN/OUT dış dünyayla (LED, motor) haberleşir.
- Aritmetik komutlar (ekrandan, 00:50:00): INC, DEC, ADD, SUB, MUL, DIV, ADDC, SUBB, SUBR, NEG.
  - Kitaptaki üç operandlı yazım: `ADD R1, R2, R3` → $R1 \leftarrow R2 + R3$.
  - Çıkarma ikiye tümleyenle yapılır: $A - B = A + \overline{B} + 1$.
  - ADDC eldeyle toplama, SUBB ödünçle çıkarma, SUBR ters çıkarma ($B - A$), NEG toplamaya göre ters alma (−1 ile çarpma, ikiye tümleyen).
- Mantık ve bit işleme komutları (ekrandan, 00:55:00): CLR, SET, NOT, AND, OR, XOR, CLRC, SETC, COMC.
  - NOT bire tümleyendir; aritmetikteki NEG'den farklıdır.
- Kaydırma komutları (ekrandan, 01:20:00): SHR, SHL, SHRA, SHLA, ROR, ROL, RORC, ROLC.
  - Mantıksal sağa kaydırmada soldan 0 girer, en düşük bit C'ye düşer. Sağa bir kaydırma 2'ye bölme, sola bir kaydırma 2 ile çarpmadır.
  - Aritmetik sağa kaydırma (SHRA) işaret bitini korur. Sola kaydırmada aritmetik ile mantıksal arasında fark yoktur.
  - Döndürmede dışarı çıkan bit öbür uçtan geri girer; eldeli döndürmede C de halkaya katılır (8 bit için 9 bitlik döndürme gibi).
- Program kontrol komutları (ekrandan, 01:30:00): BR, JMP, CALL, RET, CMP, TEST.
  - JMP koşulsuz dallanmadır; geri dönmek için yine JMP ile hedef verilmelidir.
  - CALL dönüş adresini yığına atar, RET bu adresi yığından alıp PC'ye yükler.
  - CMP çıkarma, TEST AND yapar; ikisi de sonucu yazmaca yazmaz, yalnız durum bayraklarını günceller. Koşullu dallanmadan önce bayrakları etkileyen bir komut gelmelidir.
- Durum bayrakları (ekrandan, 01:35:00)
  - N: sonucun en yüksek biti. Z: sonuç sıfır. C: işaretsiz sayılarda taşma (en uçtaki elde). V: işaretli sayılarda taşma, en yüksek iki eldenin XOR'u.
- Koşullu dallanmalar
  - İşaretsiz (ekrandan, 01:40:00): BA $C + Z = 0$, BAE $C = 0$, BB $C = 1$, BBE $C + Z = 1$, BE $Z = 1$, BNE $Z = 0$. Buradaki C bir ödünç bitidir.
  - İşaretli (ekrandan, 01:50:00): BG $(N \oplus V) + Z = 0$, BGE $N \oplus V = 0$, BL $N \oplus V = 1$, BLE $(N \oplus V) + Z = 1$, BE $Z = 1$, BNE $Z = 0$.
- Kesme (interrupt)
  - Dış bir olay (ör. bir düğme) program akışını durdurur. Kaynaklar OR'lanır; kesmeler etkinse o anki komut bitince kontrol birimi kesmeyi kabul eder (interrupt acknowledge) ve kaynağın kesme adresini PC'ye yükler. İş bitince program kaldığı yerden sürer.
- Tek çevrimli bilgisayarın veri yolu (ekrandan, 02:20:00 – 02:30:00)
  - Dört yazmaç (R0–R3), A select ve B select ile sürülen iki 4'e 1 MUX (A data, B data), sabit için MUX B (MB select = 1 ise Constant in), ALU (4 bitlik G select) ve kaydırıcı (2 bitlik H select), ALU/kaydırıcı seçimi için MUX F (MF select), bellek verisi için MUX D (MD select), hedef yazmacı seçen dekoder (Destination select, 2 bit) ve Load enable.
  - Bus A bellek adresine (Address out), Bus B bellek verisine (Data out) gider; bellekten gelen veri Data in ile MUX D'ye girer.
  - Mavi alanlar saatin yükselen kenarında değer alan senkron bölgelerdir. Yazmaç bloğu ve bağlantılarına register file / datapath denir.
- Aritmetik birim (ekrandan, 02:35:00 – 02:55:00)
  - Aritmetik birim bir n bitlik paralel toplayıcı ve önündeki "B input logic" bloğundan oluşur: $G = X + Y + C_{in}$, $X_i = A_i$.
  - $C_{in}$ ve $S_1 S_0$ ile 8 işlem: $A$, $A+B$, $A+\overline{B}$, $A-1$, $A+1$, $A+B+1$, $A+\overline{B}+1$ ($= A - B$), $A$. Bunlar ADD, SUB, INC, DEC komutlarını destekler.
  - Sonuç: $C_i = C_{in}$ ve $Y_i = S_1\overline{B_i} + S_0 B_i$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Tek çevrimli bilgisayarın veri yolu dersin en önemli kısımlarından biridir.
  - Hoca bu bölüme bilerek uzun zaman ayırdı ve anlaşılmayan yerin sorulmasını istedi. Final sınavındaki soruların bu şema üzerinden sorulacağını, şemanın genellikle verileceğini ama yorumlanabilmesi gerektiğini söyledi; ezber gerekmez.
- Koşullu dallanmadan önce mutlaka CMP ya da TEST gelmelidir.
  - Dallanma komutu yalnız bayraklara bakar; bayrakları güncelleyen bir komut olmadan dallanma doğru çalışmaz.
- Sabit (immediate) operand B kanalından girer.
  - Sabit yalnız MUX B üzerinden verilebildiği için komutta `#` ile yazılan sabit son operanddır (`ADD R0, R3, #50`). Kontrol birimi `#` gördüğünde MB select'i 1 yapar.
- Kaydırma işleminde kaynak yazmaç B kanalına çıkarılmalıdır.
  - Kaydırıcı B'den beslenir; A select o durumda önemsizdir.
- Carry ile overflow farkı
  - C işaretsiz, V işaretli sayılar için anlamlıdır. V, en yüksek iki eldenin XOR'udur.
- NEG ile NOT farkı
  - Bu derste NEG −1 ile çarpma (ikiye tümleyen), NOT ise bire tümleyendir.

## Kısa Tekrar Notları

- Komut = Opcode + Mode + Address/operand. $k$ bitlik opcode en çok $2^k$ komut.
- PC sıradaki komutun adresidir; dallanma PC'yi değiştirir. Örnek makinede PC 2'şer artar.
- Örnek bellek için: direct 800, immediate 500, indirect 300, relative (752) 600, index (900) 200, register 400, register indirect 700.
- CISC: çok ve değişken uzunlukta komut. RISC: az, sabit uzunlukta, tek çevrimli komut; load/store mimarisi.
- $A - B = A + \overline{B} + 1$.
- SHR 2'ye böler, SHL 2 ile çarpar; SHRA işaret bitini korur: $11000000_2 = -64$, SHRA sonrası $11100000_2 = -32$.
- Bir bitin 1 olup olmadığını sınamak için maske ile AND: 3. bit için $0000\,1000_2 = 08H$.
- CALL/RET dönüş adresini yığında tutar; JMP tutmaz.
- CMP = sonucu yazılmayan SUB, TEST = sonucu yazılmayan AND.
- İşaretsiz: BA $C+Z=0$, BB $C=1$. İşaretli: BG $(N\oplus V)+Z=0$, BL $N\oplus V=1$.
- Datapath'te seçim uçları: A select, B select, MB, G select (4 bit), H select (2 bit), MF, MD, Destination select, Load enable.
- CMP gibi sonucu saklanmayan komutlarda Load enable = 0.
- Aritmetik birim: $Y_i = S_1\overline{B_i} + S_0 B_i$, $C_i = C_{in}$.

## Detaylı Açıklamalar

- **Adresleme modlarının bir bellek görüntüsü üzerinde izlenmesi.** Hoca kitabın şekliyle çalıştı (ekrandan, 00:30:00): PC = 250, R1 = 400; 250. gözde Opcode+Mode, 251. gözde ADRS ya da sayı (NBR) = 500, 252. gözde sonraki komut; ayrıca M[400] = 700, M[500] = 800, M[752] = 600, M[800] = 300. Komut "Load to ACC"tir. Doğrudan modda 500 bir adres sayılır ve M[500] = 800 yüklenir. Anlık modda 500'ün kendisi yüklenir; sorulan bir soru üzerine hoca, anlık değerin etkin adresinin 251 olduğunu, çünkü sabitin komutun 251. gözünde durduğunu açıkladı. Dolaylı modda 500. gözdeki 800 bir adres olarak kullanılır ve M[800] = 300 yüklenir. Bağıl modda adres alanına PC'nin komut okunduktan sonraki değeri (252) eklenir: 752, yüklenen değer 600'dür (ekrandan, 00:35:00). İndisli modda PC yerine R1 eklenir: 500 + 400 = 900 ve M[900] = 200 yüklenir. <!-- BELİRSİZ: 900. göz ve 200 değeri karelerde görünmüyor; altyazıdan ve kitap tablosundan alındı. --> Yazmaç modunda R1'in içeriği (400), yazmaç dolaylı modda R1'in gösterdiği bellek gözü (M[400] = 700) yüklenir.
- **Koşullu dallanma örneği.** 300. adresteki "Branch if ACC = 0, direct, 500" komutunda ACC = 5 ise karşılaştırma tutmaz ve program 302'den sürer; ACC = 0 ise PC'ye 500 yazılır ve program 500'den devam eder (ekrandan, 00:25:00).
- **Bir bitin sınanması.** Hocanın sorusu: 8 bitlik R1'in 3. biti (LSB 0. bit olmak üzere) 1 mi? Cevap: R1, $0000\,1000_2 = 08H$ ile AND'lenir; sonuç sıfır değilse bit 1'dir. Hoca önce bitleri ters sırayla yazdı, sonra MSB solda olacak şekilde düzeltti.
- **Birlerin sayılması.** 8 bitlik bir yazmaçtaki 1'leri saymak için yazmaç 8 kez kaydırılır; her kaydırmada en düşük bit C'ye düşer ve ADDC ile bir sayaca eklenir. Mantık ve aritmetik komutlar birlikte kullanılabilir.
- **Load/store örnek programı** (ekrandan, 01:10:00):

  ```text
  LD   R1, A        R1 <- M[A]
  LD   R2, B        R2 <- M[B]
  ADD  R3, R1, R2   R3 <- R1 + R2
  LD   R1, C        R1 <- M[C]
  LD   R2, D        R2 <- M[D]
  ADD  R1, R1, R2   R1 <- R1 + R2
  MUL  R1, R1, R3   R1 <- R1 x R3
  ST   X, R1        M[X] <- R1
  ```

  Program $X = (A+B)(C+D)$ hesaplar. Sekiz komut vardır; PC 0'dan başlarsa her komutta 2 artar.
- **Aritmetik sağa kaydırma ve değerler.** $11000000_2$ işaretli olarak $-64$'tür (öğrencinin pratik yolu: işaret biti eksi, kalan 1 biti $2^6 = 64$; hocanın yolu: tümleyip 1 ekleme, $00111111 + 1 = 01000000 = 64$). SHRA sonrası $11100000_2$ olur; tümleyip 1 eklenince $00100000 = 32$, yani $-32$. Değer işareti korunarak yarıya iner (ekrandan, 01:20:00).
- **Elde ve taşma örnekleri.** İşaretsiz 4 bitlik $0111 + 1100$ (7 + 12) toplamında en uç elde 1 çıkar: 19 sonucu 15'i aşar, C = 1. İşaretli 8 bitlik $11000010 + 11000101$ ($-62 + -59$) toplamı $1000\,0111$ ($-121$) verir; en yüksek iki elde 1 ve 1, $V = 1 \oplus 1 = 0$. $-121$ aralık $[-128, 127]$ içinde kaldığı için taşma yoktur (ekrandan, 01:55:00).
- **İşaretsiz karşılaştırmanın mantığı.** $A > B$ iken $A - B$ sıfır olamaz (Z = 0) ve ödünç oluşmaz (C = 0); bu yüzden BA $C + Z = 0$'ı denetler. Eşitlik de kabul edilince Z serbest kalır ve yalnız $C = 0$ yeter. $A < B$ iken (ör. 80 − 100) işaretsiz sonuç yazılamaz, ödünç oluşur ve $C = 1$ olur.
- **İşaretli karşılaştırmanın mantığı** (ekrandan, 01:50:00). `CMP R1, R2` ardından BG için $R1 > R2$ üç durumda olur: pozitif − negatif (ör. 50 ve −2), büyük pozitif − küçük pozitif (50 ve 25), büyük negatif − küçük negatif (ör. $-3 - (-30)$). Son iki durumda taşma olmaz ve sonuç pozitiftir: $V = 0$, $N = 0$. Pozitif − negatif durumunda taşma olabilir; taşma varsa $N = 1$, $V = 1$, yoksa ikisi de 0'dır. Her durumda $N \oplus V = 0$ olur; eşitliği dışlamak için Z de eklenir: $(N \oplus V) + Z = 0$.
- **4 bitlik bir CMP örneği** (ekrandan, 02:00:00). $R1 = 0111 = +7$, $R2 = 1110 = -2$. `CMP R1, R2` $7 - (-2) = 9$ hesaplar; 4 bitte işaretli aralık $[-8, 7]$ olduğundan taşma beklenir. Toplam $0111 + 0010 = 1001$, eldeler $0110$; en yüksek iki elde 0 ve 1, $V = 0 \oplus 1 = 1$. Sonuç sıfır olmadığı için $Z = 0$; sonucun en yüksek biti 1 olduğu için $N = 1$ (sonuç gerçekte negatif değil, taşma yüzünden öyle görünür). BG: $(1 \oplus 1) + 0 = 0$, yani dallanır; gerçekten $7 > -2$'dir.
- **Veri yolunda bir komutun izlenmesi** (ekrandan, 02:20:00). `ADD R0, R1, R2` için A select = 01 (R1), B select = 10 (R2), MB select = 0, G select toplama, MF select = 0 (ALU), MD select = 0, Destination select = 00 (R0), Load enable = 1. `ADD R0, R3, #50` için A select = 11 (R3), MB select = 1 ve Constant in = 50. `SHR R2, R1` için B select = 01 (R1), A select önemsiz, MB select = 0, H select sağa kaydırma, MF select = 1 (kaydırıcı), MD select = 0, Destination select = 10 (R2), Load enable = 1. Belleğe yazmada adres Bus A'dan, veri Bus B'den çıkar; bellekten okumada MD select = 1 yapılır ve Data in seçilen yazmaca yüklenir.
- **Aritmetik birimin B input logic tasarımı** (ekrandan, 02:50:00 – 02:55:00). Tahtadaki tablo:

  | $C_{in}$ (K) | $S_1$ | $S_0$ | $G$ | $X_i$ | $Y_i$ | $C_i$ |
  |---|---|---|---|---|---|---|
  | 0 | 0 | 0 | $A$ | $A_i$ | 0 | 0 |
  | 0 | 0 | 1 | $A + B$ | $A_i$ | $B_i$ | 0 |
  | 0 | 1 | 0 | $A + \overline{B}$ | $A_i$ | $\overline{B_i}$ | 0 |
  | 0 | 1 | 1 | $A - 1$ | $A_i$ | 1 | 0 |
  | 1 | 0 | 0 | $A + 1$ | $A_i$ | 0 | 1 |
  | 1 | 0 | 1 | $A + B + 1$ | $A_i$ | $B_i$ | 1 |
  | 1 | 1 | 0 | $A + \overline{B} + 1$ | $A_i$ | $\overline{B_i}$ | 1 |
  | 1 | 1 | 1 | $A$ | $A_i$ | 1 | 1 |

  Bütün bitleri 1 olan sayı ikiye tümleyende −1'dir; bu yüzden $Y_i = 1$ ve $C_{in} = 0$ iken $G = A - 1$, $C_{in} = 1$ iken $-1 + 1$ birbirini götürür ve $G = A$ olur. $C_i$ her satırda $C_{in}$'e eşittir, ayrı mantık gerekmez. $Y_i$ için satırlar $S_1S_0$, sütunlar $B_i C_{in}$ olan Karnaugh haritasında 1'ler: $S_1S_0 = 01$ satırında $B_i = 1$ olan iki göz, $11$ satırının tamamı, $10$ satırında $B_i = 0$ olan iki göz. Gruplama sonucu $Y_i = S_1\overline{B_i} + S_0 B_i$ olur (sonuç tabloyla python'da karşılaştırılarak doğrulandı). Bir öğrenci $\overline{B} + 1$'in B input logic'te üretilip üretilemeyeceğini sordu; hoca bunun da mümkün olduğunu, ama toplayıcının $C_{in}$ girişini kullanmanın B input logic ifadesini çok sadeleştirdiğini söyledi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
