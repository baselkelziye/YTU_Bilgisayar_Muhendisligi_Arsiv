# Ders 2 Genişletilmiş Notu: RISC-V Makine Dili Kodlaması ve Tek Çevrimli İşlemci Veri Yolu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Makine dili ve komut formatları
- 2. İşaretsiz komut çeşitleri
- 3. C kodunun RISC-V karşılığını görmek
- 4. Mikro mimari: veri yolu ve kontrol birimi
- 5. Tek çevrimli, çok çevrimli ve boru hattı mimarileri
- 6. Performans ölçüleri
- 7. Durum elemanları ve örnek program
- 8. lw komutu için veri yolu
- 9. sw komutu için genişletme
- 10. R-tipi komutlar için genişletme
- 11. beq komutu için genişletme
- 12. Tek çevrimli kontrol birimi
- 13. Bir R-tipi komutun baştan sona akışı
- 14. Genişletme: I-tipi ALU komutları
- 15. Genişletme: jal komutu
- 16. Kontrol bloğunun gerçeklenmesi ve sentez
- Örnek Sorular

Ders Zoom üzerinden yapılmıştır; hoca slaytları paylaşıp üzerlerine el yazısıyla not alarak anlatır. Slaytlar Harris ve Harris'in "Digital Design and Computer Architecture" (RISC-V sürümü) kitabının "Architecture" ve "Microarchitecture" bölümlerinden alınmıştır. Dersin ilk saatinde önceki haftadan kalan makine dili kodlaması ve işaretsiz komutlar tamamlanır. Aradan sonra tek çevrimli (single-cycle) RISC-V işlemcinin veri yolu ve kontrol birimi adım adım kurulur.

## 1. Makine dili ve komut formatları

### 1.1 Neden tek bir kodlama yok?

Derste görülen komutlar (add, addi, lw, beq vb.) insanın okuyabileceği assembly komutlarıdır. Bilgisayar ise yalnız 1 ve 0'ı anlar; bu yüzden her komutun 32 bitlik ikili bir karşılığı, yani makine kodu vardır (ekrandan, 00:30:00). Slaytta bunun gerekçesi "basitlik düzenliliği sever" ilkesiyle verilir: veri de komut da 32 bittir.

Fakat bütün komutlar için ortak bir kodlama yoktur, çünkü komutların işlenenleri farklıdır. Bazı komutlar iki kaynak yazmaç ve bir hedef yazmaç kullanır (toplama, çıkarma). Bazıları bir kaynak yazmaç, bir sabit (immediate) ve bir hedef yazmaç kullanır. Store ve branch komutları kendine özgü bir yapıya sahiptir; koşulsuz atlama (jump) komutları ayrı bir gruptur. İşlenenler farklı olunca kodlamalar da farklılaşır. Bu nedenle dört komut formatı vardır: R-tipi, I-tipi, S/B-tipi ve U/J-tipi.

### 1.2 R-tipi (register-type) format

`add s0, s1, s2` gibi bütün işlenenleri yazmaç olan komutlar R-tipidir. Genel olarak bir komutun bir işlem kodu (opcode) ve hangi işlemin yapılacağını ayrıntılandıran bir fonksiyon alanı vardır. R-tipinde opcode 7 bit, fonksiyon alanı ise funct7 (7 bit) ve funct3 (3 bit) olmak üzere toplam 10 bittir. Yani işlemin kendisi 17 bitle tanımlanır. Kalan alanlar iki kaynak yazmaç (rs1, rs2) ve bir hedef yazmaçtır (rd) (ekrandan, 00:35:00):

| Bitler | 31:25 | 24:20 | 19:15 | 14:12 | 11:7 | 6:0 |
|---|---|---|---|---|---|---|
| Alan | funct7 | rs2 | rs1 | funct3 | rd | op |
| Genişlik | 7 | 5 | 5 | 3 | 5 | 7 |

Yazmaç alanlarının 5 bit olmasının nedeni yazmaç dosyasında 32 yazmaç bulunmasıdır: $2^5 = 32$. Yazmaç dosyasının A kanalı, B kanalı ve hedef (destination) kanalı için ayrı ayrı 5 bit gerekir. Hoca slayta yazmaç dosyasını üç adres girişli bir kutu olarak çizerek bunu gösterir.

Örnekler ekrandaki tablodan alınmıştır (ekrandan, 00:40:00):

| Assembly | funct7 | rs2 | rs1 | funct3 | rd | op | Makine kodu |
|---|---|---|---|---|---|---|---|
| `add s2, s3, s4` (`add x18, x19, x20`) | 0 | 20 | 19 | 0 | 18 | 51 | `0x01498933` |
| `sub t0, t1, t2` (`sub x5, x6, x7`) | 32 | 7 | 6 | 0 | 5 | 51 | `0x407302B3` |

`add s2, s3, s4` komutunda hedef s2, yazmaç dosyasında 18 numaralı yazmaçtır; s3 19, s4 20 numaradadır. İkilik karşılıklar: 18 = `10010`, 19 = `10011`, 20 = `10100`. Toplama ve çıkarma aynı aritmetik işlem grubunda olduğundan op (51) ve funct3 (0) aynıdır. Çıkarmayı ayıran, funct7 alanındaki 32 değeridir. `sub t0, t1, t2` için t0 5, t1 6, t2 7 numaralı yazmaçtır ve komut onaltılık olarak `0x407302B3` biçiminde saklanır. Makine kodları python ile alanlar birleştirilerek kontrol edilmiştir.

> **Ders sonrası not:** Hoca tablodaki alan değerlerini bir an onaltılık sandı ("1.8H"), sonra 20'nin onaltılık olsaydı 5 bite sığmayacağını görerek değerlerin ondalık olduğunu düzeltti. Tablodaki bütün alan değerleri ondalıktır.

### 1.3 Makine kodundan kontrol işaretlerine

Bu komutlar şöyle oluşur: yüksek seviyeli dilde kod yazılır ve derlenir; derleyici assembly kodu üretir; assembler bundan nesne (object) dosyası üretir; başka nesne dosyaları da kullanılacaksa bağlayıcı (linker) bunları birleştirip makine kodunu oluşturur. Çalıştırılabilir dosya işletim sisteminin yükleyicisi (loader) tarafından belleğe alınır. Böylece elde edilen 32 bitlik komutlar program belleğine (instruction memory) yerleşir.

Program belleğinde sıradaki komutu program sayacı (program counter, PC) adlı bir yazmaç gösterir. Her komut 4 bayt olduğu için, koşullu/koşulsuz dallanma veya fonksiyon çağrısı yoksa PC her komuttan sonra 4 artar. PC'nin gösterdiği makine kodu kontrol birimine gider. Kontrol birimi opcode ve function alanlarına bakarak ne tür bir işlem yapılacağına karar verir ve buna uygun kontrol işaretlerini üretir. Opcode ve function dışındaki alanlar (rs1, rs2, rd) yazmaç dosyasının A, B ve D adres uçlarına bağlanır. Örneğin `sub t0, t1, t2` okunduğunda kontrol birimi işlemin çıkarma olduğunu ve işlenenlerin t0, t1, t2 olduğunu anlar: t1 ve t2'yi okutur, ALU'yu çıkarma yapacak şekilde ayarlar ve sonucu yazmak için hedef adres girişine 5 değerini verir. Birinci ödevde öğrenciler yazmaç dosyası ve ALU için bu kontrol işaretlerini dışarıdan elle vermişti.

Makine kodu ile kontrol işaretleri neden aynı şey değil? Hocanın verdiği iki neden vardır:

- Makine kodu paketlenmiş, sıkıştırılmış bir gösterimdir. 17 bitlik opcode ve function ikilisinden, ihtiyaca göre 20-25 kontrol işareti çıkarılabilir.
- Geriye uyumluluk: işlemcinin mikro mimarisi geliştirilip değişse bile aynı kodu çalıştırması gerekir. Makine kodunu kontrol işaretlerinden ayırmak bunu mümkün kılar.

### 1.4 I-tipi (immediate) format

Önceki hafta iki tür sabitli komut görülmüştü: komut içinde 12 bitlik sabit taşıyan komutlar ve 20 bitlik değer oluşturan bir komut. İkisi art arda kullanılarak bir yazmaçta 32 bitlik bir sabit oluşturulabiliyordu. I-tipi format 12 bitlik sabit içindir. addi gibi sabitli aritmetik komutlar ve lw, lh, lb gibi yükleme komutları bu formattadır; çünkü hepsinde sabit 12 bitlik işaretli bir sayıdır.

| Bitler | 31:20 | 19:15 | 14:12 | 11:7 | 6:0 |
|---|---|---|---|---|---|
| Alan | imm[11:0] | rs1 | funct3 | rd | op |
| Genişlik | 12 | 5 | 3 | 5 | 7 |

Örnekler (ekrandan, 00:45:00):

| Assembly | imm | rs1 | funct3 | rd | op | Makine kodu |
|---|---|---|---|---|---|---|
| `addi s0, s1, 12` | 12 | 9 | 0 | 8 | 19 | `0x00C48413` |
| `addi s2, t1, -14` | -14 | 6 | 0 | 18 | 19 | `0xFF230913` |
| `lw t2, -6(s3)` | -6 | 19 | 2 | 7 | 3 | `0xFFA9A383` |
| `lh s1, 27(zero)` | 27 | 0 | 1 | 9 | 3 | `0x01B01483` |
| `lb s4, 0x1F(s4)` | 0x1F | 20 | 0 | 20 | 3 | `0x01FA0A03` |

`addi s0, s1, 12` komutu s1 ile 12'yi toplayıp s0'a yazar. Sabit 12, en yüksek anlamlı 12 bite yazılır; hedef s0 8 numaralı, kaynak s1 9 numaralı yazmaçtır; addi'nin op değeri 19, funct3 değeri 0'dır. `lw t2, -6(s3)` komutu s3'ün gösterdiği adresten 6 birim geriye gider, bellekteki o sözcüğü okuyup t2'ye yazar. Burada hedef t2 (7), taban (base) s3 (19), sabit −6'dır; lw için op 3, funct3 2'dir. Bu kodların nereden geldiği, tek çevrimli mimarinin kontrol birimi görülünce netleşecektir.

### 1.5 S-tipi (store) format

Store komutunda da 12 bitlik sabit vardır, ama sabit iki parçaya bölünür: imm[11:5] bit 31:25'te, imm[4:0] bit 11:7'de durur. Store'da hedef yazmaç olmadığından rd alanının yeri sabitin düşük 5 bitine verilmiştir.

| Bitler | 31:25 | 24:20 | 19:15 | 14:12 | 11:7 | 6:0 |
|---|---|---|---|---|---|---|
| Alan | imm[11:5] | rs2 | rs1 | funct3 | imm[4:0] | op |

Örnekler (ekrandan, 00:50:00):

| Assembly | imm[11:5] | rs2 | rs1 | funct3 | imm[4:0] | op | Makine kodu |
|---|---|---|---|---|---|---|---|
| `sw t2, -6(s3)` | 1111111 | 7 | 19 | 2 | 11010 | 35 | `0xFE79AD23` |
| `sh s4, 23(t0)` | 0000000 | 20 | 5 | 1 | 10111 | 35 | `0x01429BA3` |
| `sb t5, 0x2D(zero)` | 0000001 | 30 | 0 | 0 | 01101 | 35 | `0x03E006A3` |

`sw t2, -6(s3)` komutu t2'deki değeri, s3'ün gösterdiği adresin 6 adres gerisindeki bellek gözüne yazar. op 35, funct3 2'dir; kaynaklar 7 (t2) ve 19 (s3) numaralı yazmaçlardır. Sabit −6 şöyle kodlanır (ara adımlar hocanın tahtadaki çiziminden):

- 6 ikilikte `0110` yazılır.
- İkiye tümleyeni alınır: `1010`.
- 12 bite işaret genişletilir: `1111 1111 1010`.
- Düşük 5 bit `11010` bit 11:7'ye, kalan üst 7 bit `1111111` bit 31:25'e konur.

`sb t5, 0x2D(zero)` komutunda taban sıfır yazmacı olduğu için bellek uzayının 0 adresinden 0x2D uzaklıktaki bayta t5'in değeri yazılır.

Sabit neden parçalandı? Hocanın yorumu: function3 ve opcode alanlarının her formatta aynı yerde kalması, okunmalarının standart olması isteniyor.

### 1.6 B-tipi (branch) format

`beq s0, s1, etiket` gibi bir komutta etiket aslında bir adrestir. Dallanma yapılırken etikete doğrudan gidilmez; PC, komutun bulunduğu adresten etiketin adresine kadar olan fark kadar artırılır (ya da azaltılır). Makine kodunda bu fark kodlanır, yani dallanma göreli (relative) adreslemedir.

B-tipinde sabit 13 bittir; en düşük biti her zaman 0 olduğu için yazılmaz ve 12 bit komuta sığar (ekrandan, 00:55:00):

| Bitler | 31 | 30:25 | 24:20 | 19:15 | 14:12 | 11:8 | 7 | 6:0 |
|---|---|---|---|---|---|---|---|---|
| Alan | imm[12] | imm[10:5] | rs2 | rs1 | funct3 | imm[4:1] | imm[11] | op |

Örnek program (ekrandan, 00:55:00):

```text
0x70      beq  s0, t5, L1
0x74      add  s1, s2, s3
0x78      sub  s5, s6, s7
0x7C      lw   t0, 0(s1)
0x80  L1: addi s1, s1, -15
```

L1 0x80'dedir. Uzaklık $0x80 - 0x70 = 0x10 = 16$'dır; makine koduna 0x80 değil, 16 yazılır. 16'nın 13 bitlik karşılığı bit 12'den 0'a doğru `0 0 000000 1000 0`'dır:

- imm[4:1] = `1000` ve imm[11] = `0` düşük alana gider: `1000 0`.
- imm[12] = `0` ve imm[10:5] = `000000` üst alana gider: `0000000`.
- rs1 = s0 = 8, rs2 = t5 = 30, funct3 = 0, op = 99.
- Makine kodu: `0x01E40863` (python ile kontrol edildi).

### 1.7 U-tipi ve J-tipi formatlar

Upper immediate komutları (lui) 32 bitlik sabitin yüksek anlamlı 20 bitini oluşturur; düşük 12 bit ayrıca bir addi ile eklenir. U-tipinde bit 31:12 arasındaki 20 bit sabittir, ardından 5 bitlik rd ve 7 bitlik opcode gelir. `lui s5, 0x8CDEF` komutu s5'in yüksek 20 bitini 0x8CDEF yapar. lui'nin op değeri 55, s5 21 numaralı yazmaçtır; 0x8CDEF'nin her onaltılık hanesi ikilik olarak doğrudan sırayla yerleştirilir. 20 bitten uzun bir değer verilse de yalnız 20 biti dikkate alınır. Bu örneğin makine kodu python ile `0x8CDEFAB7` olarak bulunmuştur.

J-tipi, fonksiyon çağrısına karşılık gelen jal (jump and link) için kullanılır (ekrandan, 01:00:00):

| Bitler | 31:12 | 11:7 | 6:0 |
|---|---|---|---|
| Alan | imm[20,10:1,11,19:12] | rd | op |

Sabit 21 bittir; en düşük biti hep 0 olduğundan 20 biti kodlanır. `jal ra, func1` komutu dönüş adresini ra'ya yazarak fonksiyona dallanır. Kodlamada önce sabitin en yüksek biti, ardından imm[10:1], sonra imm[11], sonra imm[19:12] gelir; rd = ra = 1'dir. Slaytta ayrıca jalr'ın rs1 belirtmesi gerektiği için J-tipi değil I-tipi olduğu notu vardır.

> **Ders sonrası not:** Hoca jal örneğinde önce sabitin mutlak (absolute) adres olduğunu söyledi, sonra özür dileyerek düzeltti: jal'da da koşullu dallanmadaki gibi PC'nin ne kadar artacağı, yani göreli uzaklık kodlanır.

<!-- BELİRSİZ: jal ve lui örneklerinin ekrandaki tabloları (adresler, ikilik alanlar) kareye denk gelmedi; jal örneğinin sayısal değerleri nota alınmadı. -->

> **Ek bilgi (derste anlatılmadı):** Slayttaki alan adına göre J-tipinde instr[31] = imm[20], instr[30:21] = imm[10:1], instr[20] = imm[11], instr[19:12] = imm[19:12]'dir. 21 bitlik işaretli sabit, büyük olasılıkla PC'den yaklaşık ±1 MB uzaklığa atlamayı sağlar; B-tipindeki 13 bitlik sabit ise yaklaşık ±4 KB'lik bir dallanma aralığı verir.

**Soru:** Sabitlerde bitlerin farklı dizilimlerle yazılmasının bir sebebi var mı?
**Cevap:** Temel sebep, opcode ve function alanlarının hep aynı bölgede kalmasıdır; bu kontrolcü tasarımını kolaylaştırır. En çok kullanılan komutların yazmaç komutları olduğu varsayılarak onların formatı en kolay şekilde sabitlenmiş, diğer komutlar 32 bite sığacak şekilde buna uydurulmuştur. Örneğin lui'de boşta 20 bit kalır, B ve J'de en düşük bit yazılmadan ancak sığılır. Bu bir tasarım kararıdır; RISC-V bir noktadan sonra geriye uyumluluğu koruduğu için format devam etmiştir. RISC-V için geliştirme yapılacaksa buna uymak gerekir. Kendi komut kümemizi tasarlarsak başka bir format tanımlayabiliriz, ama er geç benzer kısıtlarla ve benzer "garip" kodlamalarla karşılaşmamız olasıdır.

## 2. İşaretsiz komut çeşitleri

Önceki hafta komutların işaretli sürümleri görülmüştü; bunların işaretsiz sürümleri de vardır.

**Çarpma.** İki 32 bitlik sayının çarpımı 64 bittir. `mul` çarpımın düşük 32 bitini, `mulh` yüksek 32 bitini üretir. `mulh` işlenenleri işaretli kabul eder; yüksek kısım işareti taşıdığı için işaretsiz sürümler ayrıca vardır (ekrandan, 01:05:00):

- `mulhu`: iki işlenen de işaretsiz.
- `mulhsu`: birinci işlenen işaretli, ikinci işaretsiz.
- Düşük 32 bit işaretli/işaretsiz durumda aynıdır; bunun için hep `mul` kullanılır.

Slayttaki örnek: s1 = 0x80000000, s2 = 0xC0000000.

| Komut | s1 | s2 | s1 × s2 | s4 (yüksek 32 bit) | s3 (mul) |
|---|---|---|---|---|---|
| `mulh` | $-2^{31}$ | $-2^{30}$ | $2^{61}$ | 0x20000000 | 0x00000000 |
| `mulhu` | $2^{31}$ | $3 \cdot 2^{30}$ | $3 \cdot 2^{61}$ | 0x60000000 | 0x00000000 |
| `mulhsu` | $-2^{31}$ | $3 \cdot 2^{30}$ | $-3 \cdot 2^{61}$ | 0xA0000000 | 0x00000000 |

Değerler python ile kontrol edilmiştir.

**Bölme.** Tamsayı bölmesinde `div` bölümü, `rem` (remainder) kalanı üretir. İşlenenler işaretsiz ele alınacaksa `divu` ve `remu` kullanılır.

**Dallanma.** `blt` (branch if less than) ve `bge` (branch if greater or equal) iki işlenenin farkına bakar ve işlenenleri işaretli kabul eder. İşaretsiz karşılaştırma için `u` eki eklenir: `bltu`, `bgeu`. Derste verilen örnekte s1'in en yüksek biti 1, s2'nin en yüksek biti 0'dır. İşaretsiz bakılırsa açıkça s1 > s2'dir; işaretli bakılırsa s1 negatif, s2 pozitiftir, yani s1 < s2'dir. Bu yüzden `blt s1, s2, etiket` dallanmayı gerçekleştirir, `bltu s1, s2, etiket` gerçekleştirmez. <!-- BELİRSİZ: Örnekteki onaltılık değerler altyazıda "8 0 H" ve "4 0 H" diye geçiyor; tam değerler kareye denk gelmedi. --> Hoca ayrıca slayttaki komutta etiketin yazılmamış olduğunu not eder.

**Karşılaştırıp atama.** `slt` (set less than) iki yazmacı, `slti` bir yazmaç ile sabiti karşılaştırır. ALU karşılığı iki hafta önce görülmüştü ve ödevde de vardı. Bu karşılaştırmaların işaretsiz sürümleri de vardır (`sltu`, `sltiu`).

**Yükleme.** `lh` (load half word) ve `lb` (load byte) bellekten bir sözcükten dar (16 ve 8 bit) veri okur. Yazmaçlar 32 bit olduğu için veri genişletilmelidir. İşaretli sürümler okunan verinin en yüksek bitine bakarak işaret genişletmesi (sign extend) yapar. `lhu` ve `lbu` ise veriyi pozitif sayı gibi kabul edip sıfır genişletmesi (zero extend) yapar.

Sıkıştırılmış komutlar (compressed instructions) ayrı bir uzantıdır; derste işlenmeyeceği daha önce söylenmişti.

## 3. C kodunun RISC-V karşılığını görmek

**Soru:** Kendi başımıza RISC-V assembly yazıp bu dönüşümleri görebileceğimiz bir sanal ortam var mı?
**Cevap:** Linux'ta GCC'nin RISC-V için çapraz derleme (cross compile) sürümü kurulup kullanılabilir. Aradan sonra hoca, bu işi çevrim içi yapan Godbolt adlı bir siteyi gösterdi.

Godbolt'ta pek çok dil ve derleyici vardır; aynı C kodu ARM, 64 bit ARM, x86-64, 32 bit x86, MIPS, Power ve RISC-V için derlenebilir. Hoca 32 bitlik RISC-V GCC'yi seçti. Örnekte C tarafında `square` adlı bir fonksiyon vardır; bir parametre alır ve değerin karesini döndürür. Assembly çıktısında görülenler:

- `mv` bir sözde komuttur (pseudo instruction); yazım kolaylığı içindir ve gerçek komutlardan birine karşılık gelir.
- Fonksiyon önce yığında (stack) kendine yer ayırır ve s0 yazmacını oraya kaydeder.
- Parametre a0 ile gelir; fonksiyon argümanları a0-a7 yazmaçlarıyla aktarılır.
- Çarpma işlemi `mul` ile a5 kendisiyle çarpılarak yapılır ve sonuç yine a5'e yazılır.
- Dönüş değeri a0'a aktarılır, yığın temizlenir ve fonksiyondan dönülür.

<!-- BELİRSİZ: Godbolt ekranındaki C ve assembly kodu kareye denk gelmedi; kod nota alınmadı. Hocanın "giren değer 8 bit, 16 bite sığacak şekilde" yorumunun neye dayandığı altyazıdan anlaşılmıyor. -->

> **Ders sonrası not:** Hoca önce geri dönüş değerinin ra'da tutulduğunu söyledi, sonra düzeltti: ra dönüş adresidir, dönüş değeri a0'dadır (ekrandaki yazmaç tablosunda a0-a1 "function arguments / return values" olarak görünür, ekrandan, 01:35:00).

> **Ek bilgi (derste anlatılmadı):** Godbolt'un resmi adı büyük olasılıkla "Compiler Explorer"dır. `mv rd, rs` sözde komutu RISC-V'de `addi rd, rs, 0` olarak kodlanır.

## 4. Mikro mimari: veri yolu ve kontrol birimi

Bu haftanın asıl konusu veri yolunu (datapath) kurmaktır. Daha önce add, subtract, and, or ve set less than işlemlerini yapan bir ALU ve A, B ve hedef kanalları olan bir yazmaç dosyası görülmüştü; ödevde de kullanılmıştı. Şimdi bunlar bir kontrol birimiyle birleştirilecek ve dallanma, sabitli işlemler gibi komutlar için donanım parça parça eklenecektir.

Veri yolu, kendi içinde yazmaçlar (ardışıl devre) ve kombinasyonel fonksiyon blokları (ALU, mux'lar) bulunduran, kontrol uçları dışarıda açık duran yapıdır. Hocanın ifadesiyle: ödevde aslında bir veri yolu oluşturulmuştu, yalnız adı şimdi konuyor. Kontrol işaretleri açıkta olan bir yazmaç ve bir fonksiyon bloğundan oluşan her yapı, tek başına bir toplama devresi bile olsa, veri yolu sayılabilir.

Bu yapının kendi kendine çalışabilmesi için kontrol işaretlerinin dışarıdan elle değil, verilen komutun makine koduna göre bir kontrol birimi tarafından üretilmesi gerekir. Dolayısıyla mikro mimari temelde bir veri yolu ve bir kontrol bloğundan oluşur.

İşleyiş şöyledir: kontrol işaretleri üretildiğinde yazmaç dosyasının A ve B kanallarından değerler çıkar, kontrol biriminden uygun ALU kontrolleri gelir, ALU işlemi yapar. Yazmaca geri yazılacak değer hedef verisinde (destination data) hazır bekler ve bir sonraki yükselen saat kenarında yazılır. Böylece bir komutun yürütülmesi bir çevrimde biter.

## 5. Tek çevrimli, çok çevrimli ve boru hattı mimarileri

**Tek çevrimli (single-cycle) mimari.** Her komut bir çevrimde, yani iki saat kenarı arasındaki sürede yürütülür. Bu süre içinde:

- Sıradaki komut getirilir (fetch) ve kontrol birimine gelir.
- Kontrol birimi (kombinasyonel blok) komutu çözer ve kontrol işaretlerini yazmaç dosyasına ve fonksiyon bloğuna uygular.
- Yazmaç dosyasının A ve B kanallarından değerler çıkar.
- ALU işlemi yapar ve sonucu hedef veri girişinde hazırlar.
- Bir sonraki yükselen saat kenarında sonuç hedef yazmaca yazılır; PC de bir sonraki değerine hazırlanmış olur.

Bu adımların hepsi birbirini bekler. Komutu getirmekten çözmeye, yazmaç dosyasından veri çıkmasından ALU'nun sonucu üretmesine kadar geçen en uzun yol, tek çevrimli mimaride çıkılabilecek en yüksek frekansı belirler. Bu süreden kısa bir periyotla çalışılırsa veri hazır olmadan sonraki işleme geçilir ve hatalı sonuç elde edilir. Bu yüzden periyot bu en uzun yolu karşılayacak kadar uzun tutulur.

**Çok çevrimli (multicycle) mimari.** Aynı bloklar alt saat darbeleriyle kendi içlerinde senkron olarak, ama yine sırayla çalışır. Tek bir komut farklı saat darbeleriyle yürütülüyorsa çok çevrimli, tek bir saat darbesiyle yürütülüyorsa tek çevrimlidir.

**Boru hattı (pipeline).** Bunun en ileri sürümüdür. Çok çevrimli mimaride oluşturulan fonksiyonel blokların her biri, sıradaki bir komutun ilgili aşamasıyla meşgul olur. Örneğin beş aşama tanımlanabilir: komut getirme, komut çözme, işlenen getirme, işlemi yürütme, sonucu geri yazma. 5 numaralı komutun sonucu yazılırken 4 numaralı komut için işlem yürütülüyor, 3 numaralı komut için işlenenler getiriliyor, 2 numaralı komut çözülüyor, 1 numaralı komut bellekten getiriliyor olabilir. Böylece en fazla alt blok sayısı kadar komut aynı anda işlenir.

Aynı slaytlarda çok çevrimli ve boru hattı mimarileri de vardır; bu derste tek çevrimli işlemciye kadar olan kısım işlenmiştir.

## 6. Performans ölçüleri

C ile yazılmış bir programın yürütme süresini hesaplamak isteyelim. Program derlenip assembly karşılığı elde edildiğinde her satır bir komuttur. Döngüler ve sıralı komutlar üzerinden kaç kez geçildiği sayılırsa komut sayısı bulunur. Bu sayı her komutun kaç çevrim sürdüğüyle, o da bir çevrimin kaç saniye sürdüğüyle çarpılır:

$$\text{Yürütme süresi} = \text{komut sayısı} \times \frac{\text{çevrim}}{\text{komut}} \times \frac{\text{saniye}}{\text{çevrim}}$$

Birimler sadeleşir ve sonuç saniye cinsinden çıkar. Diğer ölçüler:

- Komut başına çevrim (CPI): özellikle çok çevrimli mimaride anlamlıdır. Toplama bir çevrimde yapılırken çarpma birçok çevrim sürebilir, bu yüzden ortalama bir değer söz konusudur.
- Saat periyodu: bir çevrimin süresi.
- Çevrim başına komut (IPC): bir çevrimde ortalama kaç komut yürütülebildiği.

Bu ölçüler maliyet, güç ve performans gereksinimlerinin karşılanıp karşılanmadığını değerlendirmek için kullanılır.

## 7. Durum elemanları ve örnek program

Mevcut ALU add, subtract, and, or ve slt'yi destekler. Buna bellek işlemleri (lw, sw) ve dallanma (beq) eklenecektir. Bunun için gereken durum elemanları:

- **32 yazmaçlı yazmaç dosyası:** 3 adres girişi (A1, A2, A3) ve bir yazma izni (write enable, WE3) vardır. A1'deki adres hangi yazmacın RD1'e, A2'deki adres hangi yazmacın RD2'ye çıkacağını belirler. A3, dışarıdan gelen 32 bitlik yazma verisinin (WD3) hangi yazmaca yazılacağını belirler.
- **Komut belleği (instruction memory):** derlenen programın makine kodu dizisini tutar.
- **Veri belleği (data memory):** değişkenler, diziler gibi verilerin geçici olarak saklandığı yerdir.
- **Program sayacı (PC):** komut belleğinin adres girişine bağlıdır ve sıradaki komutun adresini tutar. Dallanma yoksa her komuttan sonra 4 artar; koşullu dallanmada mevcut PC'ye göre göreli uzaklık kadar artar ya da azalır.

Yazma izninin neden önemli olduğunu hoca şöyle açıklar: ALU kombinasyonel bir devre olduğu için her zaman bir değer üretir ve çıktısı yazma verisine kadar bağlıdır. Örneğin belleğe yazma yapan bir komut çalışırken bu girişe rastgele bir değer gelir. Yazma izni 0 yapılarak bu hatalı değerin yazmaca aktarılması engellenir.

Örnek program (ekrandan, 01:55:00):

| Adres | Komut | Tip | Makine kodu |
|---|---|---|---|
| 0x1000 | `L7: lw x6, -4(x9)` | I | `FFC4A303` |
| 0x1004 | `sw x6, 8(x9)` | S | `0064A423` |
| 0x1008 | `or x4, x5, x6` | R | `0062E233` |
| 0x100C | `beq x4, x4, L7` | B | `FE420AE3` |

Program x9'un 4 gerisindeki bellek içeriğini x6'ya okur, x6'yı x9'un 8 ilerisine yazar, x5 ile x6'yı bit düzeyinde OR'layıp x4'e yazar, x4'ü kendisiyle karşılaştırır ve eşit olduğu için yeniden 0x1000'e döner; yani bir tür sonsuz döngüdür. Dört komut dört farklı tiptedir. Makine kodları python ile kontrol edilmiştir.

## 8. lw komutu için veri yolu

`lw x6, -4(x9)` komutu x6'ya bellekteki $x9 - 4$ adresinin içeriğini yükler. PC 0x1000 ile başlamış olsun; komut belleğinden `0xFFC4A303` okunur. Adımlar (ekrandan, 02:00:00):

1. **Taban yazmacı oku:** komutun 19:15 bitleri (rs1 = 9) doğrudan yazmaç dosyasının A1 girişine bağlanır; RD1'den x9'un içeriği (0x2004) çıkar.
2. **Sabiti genişlet:** komutun 31:20 bitlerindeki 12 bitlik sabit `0xFFC` (−4), 32 bitle toplanabilmesi için işaretini koruyarak genişletilir. En yüksek biti 1 olduğu için üst 20 bit 1 ile dolar: `0xFFFFFFFC`. Extend bloğu en yüksek anlamlı bite bakar; 1 ise kalan bitleri 1, 0 ise 0 ile doldurur.
3. **Adresi hesapla:** ALU toplama yapar (ALUControl = 000): $0x2004 + (-4) = 0x2000$. Bu değer veri belleğinin adres girişine bağlanır.
4. **Belleği oku ve yazmaca geri yaz:** veri belleğinin 0x2000 adresindeki 32 bitlik içerik (slaytta 10) ReadData'dan çıkar ve yazmaç dosyasının yazma verisi girişine gelir. Yazılacak adres komutun 11:7 bitlerindeki rd'dir (6); bu bitler A3'e bağlanır. Saatin bir sonraki yükselen kenarında veri yazılır. Bunun için RegWrite'ın 1 olması gerekir; bu da opcode'dan çözülecektir.
5. **Sonraki komutun adresini hazırla:** sıralı bir komut olduğu için ayrı bir 32 bitlik toplayıcının bir girişine sabit 4, diğerine mevcut PC verilir. 0x1004 değeri PC yazmacının girişinde hazır bekler ve saat kenarında içeri yüklenir. Bütün saat girişleri ortak olabilir.

Saat geldiğinde hem bellekten okunan değer yazmaca yazılır hem de PC 0x1004 olur; bir sonraki çevrimde sw komutu yürütülür. Böylece ALU, yazmaç dosyası, veri belleği, komut belleği, PC ve PC'yi güncelleyen toplayıcı ile lw yürütülebilir hâle gelir.

## 9. sw komutu için genişletme

`sw x6, 8(x9)` komutu x6'daki değeri x9'un 8 ilerisindeki adrese yazar. S-tipinde sabit iki parçadadır: {instr[31:25], instr[11:7]}. Bu yüzden iki yeni kontrol işareti eklenir: ImmSrc ve MemWrite (ekrandan, 02:10:00).

PC'de 0x1004 vardır; diğer işlemler yürütülürken 0x1004 + 4 = 0x1008 hazırlanır ve saat kenarını bekler. Komut belleğinden `0x0064A423` okunur. Adımlar:

- **Adres:** lw'de olduğu gibi taban x9, komutun 19:15 bitleriyle A1'e verilir; RD1 = 0x2004 ALU'nun A girişine gelir.
- **Sabit:** iki parçası birleştirilince 8 eder (`0x008`); 32 bite genişletilir (`0x00000008`) ve ALU'nun B girişine gelir. ALU toplar: $0x2004 + 8 = 0x200C$. Bu, veri belleğinin adresidir.
- **Veri:** yazılacak veri x6'dır. Komutun 24:20 bitleri (rs2 = 6) A2'ye bağlanır; RD2'den x6'nın içeriği (10) çıkar ve veri belleğinin yazma verisi (WriteData, WD) girişine gider.
- **Kontrol:** opcode çözülerek MemWrite = 1 verilir; yazmaca yazma olmadığı için RegWrite = 0'dır.

Böylece lw'de A1 kanalı, sw'de ek olarak A2 kanalı kullanılır; adres hep A1 üzerinden gelir.

> **Ders sonrası not:** Hoca sw'yi anlatırken önce taban adresin A2 kanalından geldiğini söyledi; bir öğrencinin "A1'den çıkmıyor mu?" sorusu üzerine düzeltti: taban (x9) yine A1'den gelir, yazılacak veri (x6) A2 ve RD2 üzerinden belleğin WD girişine gider.

**ImmSrc'nin görevi.** Extend bloğuna komutun 31:7 bitleri gelir. ImmSrc, bu bitlerin hangi kısmının 12 bitlik sabit olarak alınacağını seçer:

- ImmSrc = 0 (I-tipi, örneğin lw): en yüksek 12 bit (instr[31:20]).
- ImmSrc = 1 (S-tipi): üst 7 bit (instr[31:25]) ile ortadaki 5 bit (instr[11:7]).

Bu seçim, Extend bloğunun içinde tanımlı kombinasyonel bir alt modüldür. sw örneğindeki sabitin en yüksek biti 0'dır, sayı pozitiftir, bu yüzden 0 ile doldurulur. Şimdilik ImmSrc ve MemWrite elle verilmiş gibi görünür; kontrol bloğu eklenince opcode ve function'a bakarak bunları üreten kombinasyonel devre gelecektir. Bu genişletmeyle sistem add, sub, and, or, slt'nin yanında load ve store'u da destekler.

## 10. R-tipi komutlar için genişletme

Daha önce OR, ALU kontrol girişine 011 verildiğinde yapılan bir ALU fonksiyonuydu. Şimdi komut seviyesindeki or ele alınır: komut belleğinden okunan makine kodunun or olduğu anlaşılır ve işlem yapılır. `or x4, x5, x6` komutu x5 ile x6'yı OR'layıp x4'e yazar (ekrandan, 02:20:00).

- **Hedef:** x4, komutun 11:7 bitlerindeki rd alanındadır ve bu bitler zaten A3'e bağlıdır. Hedef alanı bütün formatlarda aynı yerde olduğu için değişiklik gerekmez.
- **Kaynaklar:** rs1 (bit 19:15 = 5) A1'e, rs2 (bit 24:20 = 6) A2'ye gider. RD1'den x5 (6), RD2'den x6 (10) çıkar.
- **Yeni mux, ALUSrc:** önceden Extend çıkışı doğrudan ALU'nun B girişine, RD2 ise doğrudan WriteData'ya bağlıydı. Şimdi B girişine RD2'nin de gelebilmesi için bir mux eklenir. ALUSrc = 0 ise yazmaç dosyasından gelen değer, 1 ise genişletilmiş sabit B girişine aktarılır.
- **ALU:** opcode ve function'dan çözülen ALUControl = 011 (OR). Sonuç $6 \lor 10 = 14$.
- **Yeni mux, ResultSrc:** önceden ALU çıktısı yalnız veri belleği için adres üretiyordu ve yazmaca bellekten okunan veri yazılıyordu. Şimdi ALU çıktısı işlemin sonucudur ve belleği atlayarak (bypass) yazmaca gitmelidir. Bu sırada veri belleği ALU çıktısını adres sanıp rastgele bir değer üretir; bunun yazmaca gitmemesi için ikinci bir mux eklenir. ResultSrc = 0 ise ALU sonucu, 1 ise bellekten okunan değer yazmaç dosyasının yazma verisine gider.
- RegWrite = 1, MemWrite = 0.

İki mux ve iki kontrol işaretiyle sistem and, or, add, sub gibi ALU'da doğrudan sonuç üreten yazmaç tipi işlemleri de destekler.

**Soru:** or'dan hemen sonra bu sonucu belleğe yazan bir komut gelirse, sonucu tekrar yazmaca aktarıp sonra yazmakla uğraşmamak için bir iyileştirme yapılabilir mi?
**Cevap:** Olabilir, ama bunun için büyük olasılıkla boru hattı yapısı gerekir; tek çevrimli yapıda diğer kısımları da etkileyen kontroller vardır ve kontrol çok karmaşıklaşabilir. Boru hattı mimarisinde böyle bir iyileştirme dikkate alınabilir: ALU sonucu ile ardından gelen yazma işlemi yakalanıp sonuç yazmaç dosyasına dönmeden doğrudan kullanılabilir. Hoca, boru hattını dokuz aşamaya bölüp bu iyileştirmeyi yapan bir tasarım gördüğünü hatırladığını söyler.

> **Ek bilgi (derste anlatılmadı):** Boru hattında bir komutun sonucunu yazmaç dosyasına yazılmasını beklemeden sonraki komuta doğrudan aktarmaya yönlendirme (forwarding ya da bypassing) denir. Bu teknik, veri tehlikelerinden (data hazard) kaynaklanan beklemeyi azaltır.

## 11. beq komutu için genişletme

beq sırayla bir sonraki komuta geçme akışını bozar: koşul sağlanıyorsa uzaktaki bir komuta gidilmelidir. Ne kadar uzağa gidileceğini, etiket ile mevcut PC arasındaki farkı kodlayan sabit belirler. Bu yüzden şunlar eklenir (ekrandan, 02:30:00):

**Üçüncü sabit kaynağı.** Sabit artık üç yerden gelebilir: I-tipinde en yüksek 12 bit, S-tipinde 7 + 5 bitlik iki parça, B-tipinde dört parçaya bölünmüş 13 bitlik göreli adres (en düşük bit 0 eklenir). Bu yüzden ImmSrc iki bite çıkar ve B-tipi için 10 değeri kullanılır.

`beq x4, x4, L7` örneğinde L7 0x1000'de, beq 0x100C'dedir; 12 birim geri gidilecektir. Sabit hesabı (ara adımlar hocanın çiziminden):

- 12 = `1100` yazılır, 12 bite tamamlanır: `0000 0000 1100`.
- İkiye tümleyeni alınır: `1111 1111 0100` = `0xFF4`.
- 32 bite işaret genişletilir: `0xFFFFFFF4` (−12).

**Hedef adres toplayıcısı.** Göreli değer mevcut PC ile toplanır: $\text{PCTarget} = \text{PC} + \text{ImmExt} = 0x100C - 12 = 0x1000$. Bunun için PC+4 toplayıcısından ayrı, ikinci bir toplayıcı eklenir. PC+4 yolu ise $0x100C + 4 = 0x1010$'u hazırlar. İki aday adres de hazırdır: dallanma olmazsa 0x1010, olursa 0x1000.

**PCSrc mux'u ve Zero bayrağı.** İki aday arasından seçimi PC'nin girişindeki mux yapar; kontrol ucu PCSrc'dir. Seçim için koşulun sağlanıp sağlanmadığı bilinmelidir. ALU iki yazmacı çıkarır (ALUControl = 001, ALUSrc = 0) ve 1 bitlik Zero bayrağını üretir. Örnekte x4 ile x4 eşit olduğundan fark 0, Zero = 1'dir; PCSrc = 1 olur ve 0x1000 yüklenir.

Böylece load, store, or ve branch işlemlerini destekleyen bir genişlemeye ulaşılır. ImmSrc'nin değerleri:

| ImmSrc | Tip | Sabitin alındığı bitler |
|---|---|---|
| 00 | I | instr[31:20] |
| 01 | S | instr[31:25], instr[11:7] |
| 10 | B | instr[31], instr[7], instr[30:25], instr[11:8], sonuna 0 |

## 12. Tek çevrimli kontrol birimi

### 12.1 Girdiler ve çıktılar

Kontrol birimi, önceki bölümlerde "elle verilmiş" gibi gösterilen bütün işaretleri üretir (ekrandan, 02:35:00):

- **PCSrc:** PC'ye dallanma adresi mi, PC+4 mü yükleneceği.
- **ResultSrc:** yazmaca ALU sonucu mu, bellekten okunan değer mi yazılacağı.
- **MemWrite:** komutun yazmaçtan belleğe aktarma olup olmadığı; veri belleğinin yazma iznini sürer.
- **ALUControl:** ALU'nun beş işleminden (add, sub, and, or, slt) hangisinin yapılacağı.
- **ALUSrc:** ALU'nun B girişine RD2 mi, genişletilmiş sabit mi geleceği.
- **ImmSrc:** sabitin I, S ya da B formatından alınacağı. Hoca burada formatların neden karmaşık olduğunu yeniden hatırlatır: komutlar aynı boyda olmalıdır; en çok kullanılan format sabitlenip diğerleri ona uydurulmuştur.
- **RegWrite:** sonucun yazmaç dosyasına yazılıp yazılmayacağı.

Girdiler: her komutta bulunan 7 bitlik opcode, çoğu komutta bulunan funct3, bazı komutlarda bulunan funct7'nin 5. biti ve beq için ALU'nun Zero bayrağı.

### 12.2 Ana çözücü (main decoder)

Kontrol birimi iki parçaya ayrılır. Ana çözücü yalnız opcode'a bakarak ResultSrc, MemWrite, ALUSrc, ImmSrc, RegWrite, Branch ve 2 bitlik ALUOp'u üretir. PCSrc, Branch ile Zero'nun VE'sidir: komut branch ise ve Zero = 1 ise PCSrc = 1 olur ve kaynak dallanma için hesaplanan uzak adres olur. Hoca tabloyu satır satır doldurur (ekrandan, 02:40:00 ve 02:50:00):

- **lw:** bellekten okunan değer yazmaca yazılır, RegWrite = 1. Sabit I-tipi, ImmSrc = 00. Sabit ALU'ya girer, ALUSrc = 1. Belleğe yazma yok, MemWrite = 0. Yazmaca bellekten gelen değer gider, ResultSrc = 1. Dallanma yok, Branch = 0. ALU toplama yapar, ALUOp = 00.
- **sw:** yazmaca yazma yok, RegWrite = 0. ImmSrc = 01. ALUSrc = 1. MemWrite = 1. Yazmaca bir şey dönmediği için ResultSrc önemsiz (x). Branch = 0. ALUOp = 00.
- **R-tipi:** sonuç yazmaca yazılır, RegWrite = 1. ImmSrc önemsizdir (xx), çünkü mux zaten 0 girişini seçer; Extend'in nasıl genişlettiğinin hiçbir önemi yoktur. ALUSrc = 0 (RD2 kullanılır). MemWrite = 0. ResultSrc = 0 (ALU sonucu). Branch = 0. ALUOp = 10: işlem funct alanlarından belirlenecektir.
- **beq:** veri işlemi yoktur, asıl iş PC'ye yeni değer yüklemektir; RegWrite = 0. ImmSrc = 10. Hedef adres ayrı toplayıcıyla hesaplandığı için ALU iki yazmacı karşılaştırır, ALUSrc = 0. MemWrite = 0. ResultSrc önemsiz. Branch = 1. ALUOp = 01.

| op | Komut | RegWrite | ImmSrc | ALUSrc | MemWrite | ResultSrc | Branch | ALUOp |
|---|---|---|---|---|---|---|---|---|
| 3 | lw | 1 | 00 | 1 | 0 | 1 | 0 | 00 |
| 35 | sw | 0 | 01 | 1 | 1 | x | 0 | 00 |
| 51 | R-tipi | 1 | xx | 0 | 0 | 0 | 0 | 10 |
| 99 | beq | 0 | 10 | 0 | 0 | x | 1 | 01 |

### 12.3 ALU'nun iç yapısı (hatırlatma)

ALU'nun 3 bitlik kontrol girişi (ALUControl[2:0]) vardır. Çıkarma için B girişinin değili alınır ve ALUControl[0] = 1 eldesi olarak eklenir; böylece $A + \overline{B} + 1 = A - B$ elde edilir. ALUControl[0] = 0 iken A ile B toplanır. AND ve OR ayrı kollardadır. slt kolunda iki değer karşılaştırılır: A < B ise sonuç 1 (yani 0...01), aksi hâlde 0 yazılır; ALUControl = 101 iken bu çıktı ALU çıkışına aktarılır.

### 12.4 ALU çözücüsü

ALU çözücüsü ALUOp, funct3, op'un 5. biti ve funct7'nin 5. bitinden toplam 6 bitlik girişle 3 bitlik ALUControl üretir (ekrandan, 02:45:00):

| ALUOp | funct3 | {op5, funct7₅} | Komut | ALUControl |
|---|---|---|---|---|
| 00 | x | x | lw, sw | 000 (add) |
| 01 | x | x | beq | 001 (subtract) |
| 10 | 000 | 00, 01, 10 | add | 000 (add) |
| 10 | 000 | 11 | sub | 001 (subtract) |
| 10 | 010 | x | slt | 101 (set less than) |
| 10 | 110 | x | or | 011 (or) |
| 10 | 111 | x | and | 010 (and) |

lw, sw ve beq'te ALU işlemi funct alanlarından belirlenmez; funct7, funct3 ve op5 bu komutlar için anlam taşımaz. ALUOp = 10 olduğunda ise funct3 ve {op5, funct7₅} bitlerine göre add, sub, slt, or ve and ayrılır. Bu tabloyu gerçekleştiren kombinasyonel bir devre kontrol biriminin içinde yer alır.

> **Ek bilgi (derste anlatılmadı):** ALU çözücüsünün op5 bitine de bakmasının nedeni addi ile add/sub'ı ayırmaktır. addi'de (op = 19, op5 = 0) funct7 alanı sabitin parçasıdır, bu yüzden funct7₅ rastgele 1 olabilir; {op5, funct7₅} = 01 durumunun da add sayılması, negatif sabitli addi'nin yanlışlıkla çıkarma yapmasını engeller. Yalnız R-tipinde (op5 = 1) funct7₅ = 1 çıkarma anlamına gelir.

## 13. Bir R-tipi komutun baştan sona akışı

Hoca, `and x5, x6, x7` gibi bir R-tipi komut için tek çevrimli işlemcideki akışı özetler:

- PC'nin gösterdiği komut komut belleğinden çekilir; komut bitleri kontrol birimine de gider.
- Dallanma olmadığı için kontrol birimi PCSrc = 0 üretir; PC+4 değeri PC girişinde hazır bekler.
- rs1 ve rs2 alanları A1 ve A2'ye, rd alanı A3'e uygulanır.
- ALUSrc = 0 ile B girişine yazmaç dosyasından gelen değer seçilir; Extend çıkışı seçilmediği için önemsizdir.
- ALU işlemi yapar; koşullu dallanma olmadığı için Zero'ya bakılmaz.
- MemWrite = 0, ResultSrc = 0 (ALU sonucu), RegWrite = 1: sonuç rd'ye yazılır.

Bu komutu yürütürken aktif olan bloklar, yollar ve seçilen mux girişleri kabaca bunlardır.

## 14. Genişletme: I-tipi ALU komutları

addi gibi sabitli ALU komutlarını desteklemek için ikinci kaynak yazmaç yerine sabit kullanılmalı ve ALU'nun B girişi Extend bloğundan beslenmelidir. Değişen tek şey kontrol değerleridir (ekrandan, 02:50:00):

- R-tipinde ImmSrc önemsizdi; şimdi sabit, lw'deki gibi en yüksek 12 bitte olduğu için ImmSrc = 00.
- R-tipinde ALUSrc = 0'dı; şimdi ALUSrc = 1 ile sabit B girişine gelir.
- RegWrite = 1, MemWrite = 0, ResultSrc = 0, Branch = 0.
- İşlem funct3'ten belirleneceği için ALUOp = 10.

| op | Komut | RegWrite | ImmSrc | ALUSrc | MemWrite | ResultSrc | Branch | ALUOp |
|---|---|---|---|---|---|---|---|---|
| 19 | I-tipi ALU | 1 | 00 | 1 | 0 | 0 | 0 | 10 |

Veri yolunda yeni donanım gerekmez; kontrol bloğu ImmSrc ve ALUSrc'ye uygun değerleri verdiğinde işlem gerçekleşir.

> **Ders sonrası not:** Hoca bu genişletmeyi anlatırken komutları "R-tipinde immediate destekleyen işlemler" diye adlandırdı; dersin sonunda bir öğrencinin sorusu üzerine bunun kafa karıştırmış olabileceğini söyleyip düzeltti: addi, andi gibi komutlar R-tipi değil, I-tipidir ve lw gibi çalışır.

## 15. Genişletme: jal komutu

Fonksiyon çağrısı olan jal, beq'e benzer ama farkları vardır (ekrandan, 02:55:00 ve 03:00:00):

- **Her zaman dallanır:** koşullu dallanmadaki koşul jal'da hep sağlanmış sayılır ("jump is always taken"). Bu yüzden PC kaynağı mutlaka eklenen hedef adres toplayıcısından (PC + sabit) gelir, PC+4'ten değil.
- **Dördüncü sabit formatı:** J-tipinin sabiti 21 bitlik göreli uzaklıktır ve kendine özgü bir parçalanması vardır. ImmSrc = 11 dördüncü seçimdir; hangi bitlerin alınacağı Extend bloğunun içinde tanımlıdır. Komutun 31:12 bitleri yeniden düzenlenip sonuna 0 eklenerek 21 bitlik değer oluşturulur, genişletilir ve PC ile toplanır.
- **Dönüş adresini saklar:** jal, mevcut PC + 4'ü, yani çağrıdan sonraki komutun adresini rd yazmacına (ra) yazar. Bu yüzden RegWrite = 1'dir.
- **ResultSrc iki bite çıkar:** yazmaca yazılacak değer için üçüncü bir kaynak gerekir: PC+4. Sonuç mux'u üç girişli olur: 00 ALU sonucu, 01 bellekten okunan değer, 10 PC+4.
- **Jump işareti:** ana çözücüde Jump adlı yeni bir çıkış oluşur. PCSrc artık (Branch AND Zero) OR Jump ile üretilir. Hoca bunu kontrol biriminin içindeki ek bir değişken gibi düşünmeyi önerir.
- ALU kullanılmaz; ALUSrc ve ALUOp önemsizdir. MemWrite = 0, Branch = 0.

| op | Komut | RegWrite | ImmSrc | ALUSrc | MemWrite | ResultSrc | Branch | ALUOp | Jump |
|---|---|---|---|---|---|---|---|---|---|
| 111 | jal | 1 | 11 | x | 0 | 10 | 0 | xx | 1 |

Özetle jal üç şey getirir: kendi sabit formatı, PC'nin göreli uzaklıkla toplanarak uzaktaki fonksiyona gidilmesi ve dönüş adresinin (jal'dan 4 adres sonraki komut) yazmaç dosyasına yazılması. Bu genişletmeyle komut kümesi add, sub, and, or, slt, lw, sw, beq, I-tipi ALU komutları ve jal'ı destekler hâle gelir.

<!-- BELİRSİZ: Hoca jal sabitinin bit sırasını sözlü olarak anlatırken altyazı bozuk ("19-12 arasında 20. bit 30 ila 21. bit"); bit yerleşimi slayttaki alan adından (imm[20,10:1,11,19:12]) alınmıştır. -->

## 16. Kontrol bloğunun gerçeklenmesi ve sentez

Kontrol bloğu yüksek seviyeli Verilog koduyla, if/else ifadeleriyle yazılabilir. Bu ifadeler sentezleme aşamasında düşük seviyede kapılara dönüştürülür; aynı işlem şemadaki her blok için yapılabilir. Dolayısıyla tek çevrimli mimarinin transistör seviyesindeki karşılığı üretilebilir ve serim (layout) üzerinden entegre devre imalatıyla bu işlemci donanım olarak elde edilebilir. Dört basit komuttan başlayan modül böylece oldukça geniş bir yeteneğe ulaşır; takip edilen kitapta bu eklemeler ayrıntılı biçimde vardır.

Sentezin hedefi FPGA da olabilir, ASIC de:

- **FPGA:** transistör seviyesinde serime gerek yoktur. Sentez, FPGA içindeki lojik elemanların en iyi şekilde kullanılacağı bir karşılık üretir: lookup table (LUT), mux, basit yazmaç ve flip-flop kullanımı. Daha üst seviyede kalır.
- **ASIC:** her blok kapı seviyesine indirgenir, her kapı transistör karşılığıyla sentezlenir; böylece sistemin transistör seviyesindeki karşılığı bulunur.

Kullanıcı açısından bu ayrım soyuttur: sentez kütüphanesi olarak FPGA lojik elemanları verilirse o seviyede sentezlenir. Açık kaynak araçlara örnek olarak Yosys anılır. Yosys ve Icarus Verilog açık kaynaklı bir donanım geliştirme paketinin içindedir. Modüller Icarus ile tanımlanıp test edilir, Yosys ve ilgili kütüphanelerle kapı ya da lojik eleman seviyesine sentezlenir; ASIC serimi için ayrı fonksiyonlar vardır. Arada iyileştirmeler tekrar tekrar çalıştırılır ve sonunda üretilebilecek ya da FPGA'ya programlanabilecek sentez elde edilir.

Dersin sonunda hoca Verilog'da tasarım düzeyiyle ilgili şunu söyler: 32 bitlik bir ALU, if ya da case ile birkaç satırda yazılabilir. İşi zorlaştıran, ALU'nun 1 bit, 4 bit, 32 bit diye hiyerarşik (yapısal) olarak kurulmasıdır. Bundan sonraki bloklar (veri belleği ve ALU için switch-case, kontrol bloğu için if-else) davranışsal (behavioral) Verilog ile çok daha basit yazılabilir.

**Soru:** add immediate'ta sabit bir değer eklediğimizde bu değer yazmaçtan nasıl elde edilip işleme sokuluyor?
**Cevap:** addi yazmaçtan ikinci bir değer okumaz. Sabit, tıpkı lw'deki gibi komutun en yüksek 12 bitinden alınır ve Extend bloğunda genişletilir. ALUSrc = 1 verildiğinde ALU'nun B girişine yazmaç dosyasının ikinci kanalı yerine bu genişletilmiş sabit gelir; A girişine ise RD1'den tek kaynak yazmaç gelir ve ikisi ALU'da işleme girer. Tabloda R-tipinde ImmSrc önemsizken I-tipinde 00 olması, en yüksek 12 bitte anlamlı bir sabit bulunduğunu gösterir. Hoca, anlatırken "R tipine benzer" dediği için kafa karışmış olabileceğini, komutun temelde I-tipi olduğunu belirtir. <!-- BELİRSİZ: Sorudaki sabit değer altyazıda "x33" diye geçiyor; tam değer anlaşılmıyor. -->

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): `add s2, s3, s4` ve `sub t0, t1, t2` komutlarının alan değerlerini ve makine kodlarını bulun.

> **Çözüm:** s2 = 18, s3 = 19, s4 = 20; t0 = 5, t1 = 6, t2 = 7. R-tipinde op = 51, funct3 = 0. add için funct7 = 0, sub için funct7 = 32.
> `add`: `0000000 10100 10011 000 10010 0110011` = `0x01498933`.
> `sub`: `0100000 00111 00110 000 00101 0110011` = `0x407302B3`.

**Soru 2** (ekrandan, 00:50:00): `sw t2, -6(s3)` komutunu makine koduna çevirin.

> **Çözüm:** op = 35, funct3 = 2, rs2 = t2 = 7, rs1 = s3 = 19. −6'nın 12 bitlik ikiye tümleyeni `1111 1111 1010`. imm[11:5] = `1111111`, imm[4:0] = `11010`.
> `1111111 00111 10011 010 11010 0100011` = `0xFE79AD23`.

**Soru 3** (ekrandan, 00:55:00): 0x70 adresindeki `beq s0, t5, L1` komutunun makine kodunu bulun; L1 0x80 adresindedir.

> **Çözüm:** Göreli uzaklık $0x80 - 0x70 = 16$. 13 bitlik sabit: imm[12] = 0, imm[11] = 0, imm[10:5] = 000000, imm[4:1] = 1000, imm[0] = 0. rs1 = s0 = 8, rs2 = t5 = 30, funct3 = 0, op = 99.
> `0 000000 11110 01000 000 1000 0 1100011` = `0x01E40863`.

**Soru 4** (ekrandan, 02:00:00 ve 02:10:00): x9 = 0x2004 iken `lw x6, -4(x9)` ve `sw x6, 8(x9)` komutlarının eriştiği bellek adreslerini bulun.

> **Çözüm:** lw: sabit 0xFFC, işaret genişletilince 0xFFFFFFFC = −4; adres $0x2004 - 4 = 0x2000$. sw: sabit {0000000, 01000} = 8; adres $0x2004 + 8 = 0x200C$.

**Soru 5** (ekrandan, 02:20:00): x5 = 6 ve x6 = 10 iken `or x4, x5, x6` yürütülünce kontrol işaretleri ve x4 ne olur?

> **Çözüm:** RegWrite = 1, ImmSrc = x, ALUSrc = 0, ALUControl = 011, MemWrite = 0, ResultSrc = 0. $6 = 0110_2$, $10 = 1010_2$, OR = $1110_2 = 14$; x4 = 14.

**Soru 6** (ekrandan, 02:30:00): 0x100C adresindeki `beq x4, x4, L7` komutunda (L7 = 0x1000) genişletilmiş sabit, PCTarget, PC+4 ve PCSrc ne olur?

> **Çözüm:** Uzaklık $0x1000 - 0x100C = -12$; genişletilmiş sabit `0xFFFFFFF4`. PCTarget = $0x100C - 12 = 0x1000$. PC+4 = 0x1010. x4 − x4 = 0 olduğundan Zero = 1, Branch = 1, PCSrc = 1; PC'ye 0x1000 yüklenir. ImmSrc = 10, ALUSrc = 0, ALUControl = 001.

**Soru 7** (derste sözlü, 01:01:37): Sabitlerde bitler neden farklı formatlarda farklı sırayla yerleştirilir?

> **Çözüm:** Opcode, funct3, rs1, rs2 ve rd alanlarının her formatta aynı yerde kalması kontrolcü tasarımını kolaylaştırır. Komut 32 bite sığmak zorunda olduğu için sabit kalan boşluklara bölünerek yerleştirilir; B ve J tiplerinde en düşük bit hep 0 olduğundan yazılmaz. RISC-V geriye uyumluluğu koruduğu için bu format sürdürülür.

**Soru 8** (derste sözlü, 03:07:35): addi'de sabit değer ALU'ya nasıl ulaşır?

> **Çözüm:** addi I-tipidir. Sabit komutun en yüksek 12 bitinden alınır (ImmSrc = 00), Extend bloğunda işaret genişletilir ve ALUSrc = 1 ile ALU'nun B girişine verilir. A girişine RD1'den rs1 gelir. Sonuç ResultSrc = 0 ile rd'ye yazılır (RegWrite = 1).

## Dersin Toparlaması

Dersin ilk bölümünde RISC-V'nin dört komut formatı ve bunların makine kodu ayrıntılı örneklerle görüldü. Formatlar, opcode, funct ve yazmaç alanlarını sabit yerlerde tutacak şekilde tasarlanmıştır; bu yüzden S, B ve J tiplerinde sabit parçalara bölünür, B ve J'de sabit PC'ye göre göreli uzaklıktır ve en düşük biti kodlanmaz. Ardından mulhu, divu, bltu, sltu ve lhu/lbu gibi işaretsiz komut çeşitleri ve C kodunun RISC-V karşılığını görmek için çevrim içi bir derleyici gösterildi.

İkinci bölümde tek çevrimli RISC-V işlemci adım adım kuruldu. lw için yazmaç dosyası, Extend bloğu, ALU, veri belleği ve PC+4 toplayıcısıyla temel yol oluşturuldu. sw için ImmSrc ve MemWrite, R-tipi için ALUSrc ve ResultSrc mux'ları, beq için hedef adres toplayıcısı, PCSrc mux'u ve Zero bayrağı eklendi. Kontrol birimi ana çözücü ve ALU çözücüsü olarak tasarlandı; son olarak I-tipi ALU komutları ve jal için genişletmeler yapıldı. Kontrol bloğunun Verilog ile davranışsal yazılıp FPGA ya da ASIC için sentezlenebileceği anlatıldı. Performans kısmı bir sonraki derse kaldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
