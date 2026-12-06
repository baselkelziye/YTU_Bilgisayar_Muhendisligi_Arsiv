# Ders 2 Çalışma Özeti

## Genel Konular

- RISC-V makine dili (machine language)
  - Komutlar 32 bitlik ikili sözcüklerdir. Bilgisayar yalnız 1 ve 0 anlar; insanın okuduğu assembly komutu derleyici, assembler ve bağlayıcı (linker) zincirinden geçerek makine koduna dönüşür ve komut belleğine (instruction memory) yüklenir.
  - Her komut tipinin işlenenleri farklı olduğu için tek bir ortak kodlama yoktur. Dört format vardır: R-tipi, I-tipi, S/B-tipi, U/J-tipi (ekrandan, 00:30:00).
  - Program sayacı (PC) sıradaki komutun adresini tutar. Komutlar 4 bayt olduğundan dallanma yoksa PC her komutta 4 artar.
  - Kontrol birimi opcode ve function alanlarını çözer (decode) ve kontrol işaretlerini üretir. Makine kodu "sıkıştırılmış" bir gösterimdir; kontrol işaretleri sayıca daha fazla olabilir. Bu ayrım, mikro mimari değişse bile eski kodun çalışmasını (geriye uyumluluk) da kolaylaştırır.
- R-tipi (register-type) format
  - Alanlar (31'den 0'a): funct7 (7 bit), rs2 (5), rs1 (5), funct3 (3), rd (5), op (7) (ekrandan, 00:35:00).
  - 32 yazmaç olduğu için her yazmaç alanı 5 bittir. op ile funct7/funct3 birlikte yapılacak işlemi belirler (7 + 10 = 17 bit).
  - Örnekler (ekrandan, 00:40:00): `add s2, s3, s4` → funct7=0, rs2=20, rs1=19, funct3=0, rd=18, op=51 → `0x01498933`; `sub t0, t1, t2` → funct7=32, rs2=7, rs1=6, funct3=0, rd=5, op=51 → `0x407302B3`. Toplama ile çıkarmanın op ve funct3 alanları aynıdır; farkı funct7=32 belirler.
- I-tipi (immediate) format
  - Alanlar: imm[11:0] (12 bit), rs1, funct3, rd, op. addi, lw, lh, lb bu formattadır; sabit 12 bit işaretlidir.
  - Örnekler (ekrandan, 00:45:00): `addi s0, s1, 12` → `0x00C48413`; `addi s2, t1, -14` → `0xFF230913`; `lw t2, -6(s3)` → op=3, funct3=2 → `0xFFA9A383`; `lh s1, 27(zero)` → `0x01B01483`; `lb s4, 0x1F(s4)` → `0x01FA0A03`.
- S-tipi ve B-tipi format
  - S-tipinde 12 bitlik sabit ikiye bölünür: imm[11:5] bit 31:25'te, imm[4:0] bit 11:7'de.
  - Örnekler (ekrandan, 00:50:00): `sw t2, -6(s3)` → op=35, funct3=2, imm=-6=`1111 1111 1010` → `0xFE79AD23`; `sh s4, 23(t0)` → `0x01429BA3`; `sb t5, 0x2D(zero)` → `0x03E006A3`.
  - B-tipinde 13 bitlik göreli (PC'ye göre) sabit kodlanır; en düşük bit hep 0 olduğu için yazılmaz. Yerleşim: imm[12] bit 31'de, imm[10:5] bit 30:25'te, imm[4:1] bit 11:8'de, imm[11] bit 7'de.
  - Örnek (ekrandan, 00:55:00): 0x70 adresindeki `beq s0, t5, L1`, L1 ise 0x80'de. Uzaklık $0x80 - 0x70 = 0x10 = 16$. Makine kodu `0x01E40863` (op=99, funct3=0, rs1=8, rs2=30).
- U-tipi ve J-tipi format
  - U-tipi (lui): imm[31:12] (20 bit), rd, op. `lui s5, 0x8CDEF` için op=55, rd=21; 20 bitlik değer doğrudan yüksek anlamlı kısma yazılır.
  - J-tipi (jal): imm[20,10:1,11,19:12] (20 bit), rd, op; 21 bitlik sabitin en düşük biti 0 kabul edilir (ekrandan, 01:00:00). jal'ın op değeri 111'dir. Sabit, PC'ye göre göreli uzaklıktır.
  - jalr J-tipi değil I-tipidir (rs1 gerektiği için).
- İşaretsiz komut çeşitleri
  - `mulh` işaretli, `mulhu` iki işlenen işaretsiz, `mulhsu` birincisi işaretli ikincisi işaretsiz; çarpımın düşük 32 biti her durumda aynıdır, `mul` kullanılır (ekrandan, 01:05:00).
  - `div`/`rem` işaretli; `divu`/`remu` işaretsiz.
  - `blt`/`bge` işaretli; `bltu`/`bgeu` işaretsiz karşılaştırır. `slt`/`slti` için `sltu`/`sltiu` vardır.
  - `lh`/`lb` okunan değeri işaret genişletmesiyle (sign extend), `lhu`/`lbu` sıfır genişletmesiyle (zero extend) 32 bite tamamlar.
  - Sıkıştırılmış (compressed) komut uzantısı derste işlenmedi.
- Mikro mimari ve performans
  - Mikro mimari = veri yolu (datapath: yazmaç dosyası, ALU, mux'lar, bellekler) + kontrol birimi.
  - Tek çevrimli (single-cycle) mimaride her komut bir saat çevriminde biter. Komut getirme, çözme, yazmaç okuma ve ALU işlemi zinciri en uzun yolu (kritik yol) oluşturur; saat periyodu bundan kısa olamaz.
  - Çok çevrimli (multicycle) mimaride bir komut birkaç kısa çevrimde yürür. Boru hattında (pipeline) her aşama farklı bir komutla meşguldür; aşama sayısı kadar komut eş zamanlı işlenebilir.
  - Yürütme süresi = komut sayısı × komut başına çevrim (CPI) × çevrim süresi.
- Tek çevrimli RISC-V veri yolunun adım adım kurulması
  - Örnek program (ekrandan, 01:55:00): 0x1000 `L7: lw x6, -4(x9)` (`FFC4A303`), 0x1004 `sw x6, 8(x9)` (`0064A423`), 0x1008 `or x4, x5, x6` (`0062E233`), 0x100C `beq x4, x4, L7` (`FE420AE3`).
  - lw: rs1 (bit 19:15) A1'e gider, 12 bitlik sabit Extend bloğunda 32 bite işaret genişletilir, ALU toplar, sonuç veri belleği adresidir, okunan veri rd'ye (bit 11:7, A3) yazılır. PC+4 için ayrı bir toplayıcı vardır.
  - sw: sabit {instr[31:25], instr[11:7]}; yeni kontrol işaretleri ImmSrc ve MemWrite. Taban yazmaç A1'den, yazılacak veri rs2 (bit 24:20) ile A2'den (RD2 → WriteData) gelir.
  - R-tipi (or): ALU'nun B girişine RD2 ile ImmExt arasında seçim yapan mux (ALUSrc) ve sonucun ALU'dan mı bellekten mi geleceğini seçen mux (ResultSrc) eklenir.
  - beq: ALU çıkarma yapar ve Zero bayrağını üretir; PCTarget = PC + ImmExt için ikinci bir toplayıcı ve PC kaynağını seçen mux (PCSrc) eklenir; ImmSrc iki bite çıkar.
- Tek çevrimli kontrol birimi
  - Girdiler: op, funct3, funct7'nin 5. biti, Zero. Çıktılar: PCSrc, ResultSrc, MemWrite, ALUControl, ALUSrc, ImmSrc, RegWrite.
  - Ana çözücü (main decoder) yalnız op'a bakar; ALU çözücüsü ALUOp, funct3, op5 ve funct7₅'ten ALUControl üretir. PCSrc = Branch AND Zero.
- Genişletmeler: I-tipi ALU komutları (addi vb.) ve jal
  - I-tipi ALU: ImmSrc=00, ALUSrc=1, ALUOp=10; başka donanım gerekmez.
  - jal: ImmSrc=11, ResultSrc iki bite çıkar (10 = PC+4), içeride Jump işareti; PCSrc = (Branch AND Zero) OR Jump.
- Tasarımdan donanıma
  - Kontrol bloğu Verilog'da if/else ile davranışsal yazılabilir; sentezde kapılara (ASIC) ya da FPGA'nın lojik elemanlarına (LUT, flip-flop, mux) indirgenir. Yosys ve Icarus Verilog gibi açık kaynak araçlar anıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Opcode ve funct alanları her formatta aynı yerdedir
  - Bu sayede kontrolcü tasarımı kolaylaşır. En sık kullanılan yazmaç komutlarının formatı sabitlenmiş, diğerleri 32 bite sığacak şekilde buna uydurulmuştur. Bu yüzden S ve B tiplerinde sabit parçalı ve "garip" görünür. RISC-V uyumluluğu için bu formata uymak gerekir; kendi komut kümemizi tasarlarsak başka format seçebiliriz.
- Dallanma ve jal sabiti mutlak adres değil, göreli uzaklıktır
  - Etiket yerine "etiket adresi − komut adresi" kodlanır. Hoca jal için önce mutlak adres dedi, sonra düzeltti: jal da PC'ye göre göreli uzaklığı kodlar.
- Write enable işaretlerinin önemi
  - ALU kombinasyonel devre olduğu için her zaman bir çıktı üretir. Yazma yapılmayacak komutta RegWrite ya da MemWrite 0 olmazsa rastgele değer yazmaca/belleğe yazılır.
- Bir komutta kullanılmayan girişler "don't care"dir
  - R-tipinde ImmSrc, sw ve beq'te ResultSrc önemsizdir; çünkü ilgili mux o girişi seçmez.
- Kontrol işaretlerinin nereden geldiği
  - Derste önce "elle verilmiş" gibi gösterilen her kontrol işareti, sonunda op/funct alanlarından kontrol birimi tarafından üretilir.

## Kısa Tekrar Notları

- R: funct7 | rs2 | rs1 | funct3 | rd | op. I: imm[11:0] | rs1 | funct3 | rd | op.
- S: imm[11:5] | rs2 | rs1 | funct3 | imm[4:0] | op. B: imm[12,10:5] | rs2 | rs1 | funct3 | imm[4:1,11] | op.
- U: imm[31:12] | rd | op. J: imm[20,10:1,11,19:12] | rd | op.
- Opcode'lar: lw 3, I-tipi ALU 19, sw 35, R-tipi 51, lui 55, beq 99, jal 111.
- B ve J sabitlerinin en düşük biti her zaman 0'dır, kodlanmaz.
- `u` eki: işlenenler işaretsiz; lhu/lbu sıfır genişletir.
- ImmSrc: 00 I, 01 S, 10 B, 11 J.
- ALUOp: 00 → toplama (lw, sw), 01 → çıkarma (beq), 10 → funct alanlarına bak.
- ALUControl: 000 add, 001 sub, 010 and, 011 or, 101 slt.
- Ana çözücü tablosu (ekrandan, 02:50:00 ve 03:00:00):

| op | Komut | RegWrite | ImmSrc | ALUSrc | MemWrite | ResultSrc | Branch | ALUOp | Jump |
|---|---|---|---|---|---|---|---|---|---|
| 3 | lw | 1 | 00 | 1 | 0 | 01 | 0 | 00 | 0 |
| 35 | sw | 0 | 01 | 1 | 1 | xx | 0 | 00 | 0 |
| 51 | R-tipi | 1 | xx | 0 | 0 | 00 | 0 | 10 | 0 |
| 99 | beq | 0 | 10 | 0 | 0 | xx | 1 | 01 | 0 |
| 19 | I-tipi ALU | 1 | 00 | 1 | 0 | 00 | 0 | 10 | 0 |
| 111 | jal | 1 | 11 | x | 0 | 10 | 0 | xx | 1 |

- jal eklenmeden önce ResultSrc tek bittir (lw=1, R-tipi ve I-tipi=0); tabloda jal sonrası iki bitlik hâli yazıldı.

- Tek çevrimli işlemcide saat periyodu kritik yola göre seçilir.
- Yürütme süresi = komut sayısı × CPI × $T_c$.

## Detaylı Açıklamalar

- Makine kodu nasıl oluşur ve nasıl çalışır?
  - Yüksek seviyeli kod derlenir, assembly üretilir, assembler nesne dosyası üretir, bağlayıcı başka nesne dosyalarıyla birleştirip çalıştırılabilir makine kodunu oluşturur, işletim sisteminin yükleyicisi (loader) bunu belleğe yükler. PC'nin gösterdiği 32 bitlik sözcük kontrol birimine gider. Kontrol birimi op ve funct alanlarına bakarak işlemi anlar; yazmaç alanları doğrudan yazmaç dosyasının A1, A2, A3 adres girişlerine bağlanır. Örneğin `sub t0, t1, t2` (`0x407302B3`) okunduğunda kontrol birimi t1 ve t2'yi okutur, ALU'yu çıkarma yapacak şekilde ayarlar ve sonucu 5 numaralı yazmaca (t0) yazdırır.
- Alan değerleri ondalıktır
  - Tablolardaki yazmaç numaraları ondalıktır: s2=18, s3=19, s4=20, t0=5, t1=6, t2=7, s0=8, s1=9, t5=30, s5=21. Hoca derste bu sayıları bir an onaltılık sandı, sonra 5 bite sığmaları gerektiğini görerek ondalık olduğunu düzeltti (20 = 10100₂).
- Negatif sabitin kodlanması
  - `sw t2, -6(s3)` örneğinde önce 6 = 0110 yazılır, ikiye tümleyeni 1010 alınır, 12 bite işaret genişletilir: `1111 1111 1010`. Düşük 5 bit (`11010`) bit 11:7'ye, üst 7 bit (`1111111`) bit 31:25'e konur (ekrandan, 00:50:00).
- beq örneğinde bit yerleşimi
  - imm = 16 = `0 0 000000 1000 0` (bit 12, 11, 10:5, 4:1, 0). imm[4:1]=1000 ve imm[11]=0 düşük alana (`10000`), imm[12]=0 ve imm[10:5]=000000 üst alana (`0000000`) gider (ekrandan, 00:55:00).
- İşaretli ve işaretsiz karşılaştırma örneği
  - En yüksek biti 1 olan bir s1 ile en yüksek biti 0 olan bir s2 karşılaştırılır. İşaretsiz bakılırsa s1 > s2'dir; işaretli bakılırsa s1 negatiftir, s1 < s2'dir. Bu yüzden `blt s1, s2, L` dallanır, `bltu s1, s2, L` dallanmaz (python ile kontrol edildi). <!-- BELİRSİZ: Örnekteki tam onaltılık değerler altyazıda net değil ("8 0 H", "4 0 H"); kare yok. -->
- mulh örnekleri (ekrandan, 01:05:00)
  - s1 = 0x80000000, s2 = 0xC0000000. mulh: $(-2^{31})(-2^{30}) = 2^{61}$ → s4 = 0x20000000. mulhu: $2^{31}\cdot 3\cdot 2^{30} = 3\cdot 2^{61}$ → s4 = 0x60000000. mulhsu: $(-2^{31})\cdot 3\cdot 2^{30} = -3\cdot 2^{61}$ → s4 = 0xA0000000. Üç durumda da mul (düşük 32 bit) 0x00000000'dır (python ile kontrol edildi).
- Veri yolunda örnek programın yürütülmesi
  - lw x6, -4(x9): A1=9, RD1=x9=0x2004. Sabit 0xFFC, işaret genişletilince 0xFFFFFFFC (−4). ALU: 0x2004 + (−4) = 0x2000. Bellekten okunan değer (slaytta 10) A3=6 ile x6'ya, saatin yükselen kenarında yazılır. PC+4 = 0x1004 PC girişinde bekler (ekrandan, 02:00:00).
  - sw x6, 8(x9): ImmSrc=1 ile sabit {instr[31:25], instr[11:7]} = 0x008 seçilir. ALU 0x2004 + 8 = 0x200C adresini üretir, x6'nın değeri (10) RD2 üzerinden WriteData'ya gider, MemWrite=1, RegWrite=0 (ekrandan, 02:10:00).
  - or x4, x5, x6: RD1=x5=6, RD2=x6=10, ALUSrc=0, ALUControl=011, sonuç 6 OR 10 = 14, ResultSrc=0 ile x4'e yazılır (ekrandan, 02:20:00).
  - beq x4, x4, L7: imm = −12 (0xFFFFFFF4). ALU çıkarma yapar, iki değer eşit olduğu için Zero=1, PCSrc=1. PCTarget = 0x100C − 12 = 0x1000 seçilir; PC+4 = 0x1010 seçilmez (ekrandan, 02:30:00).
- ALU çözücüsü (ekrandan, 02:45:00)
  - ALUOp=10 iken funct3=000 ve {op5, funct7₅} = 00, 01, 10 ise add (000), 11 ise sub (001); funct3=010 slt (101), 110 or (011), 111 and (010). lw, sw ve beq'te funct alanları ALU işlemi için anlam taşımaz; ALUOp tek başına yeter.
- Kontrol bloğunun gerçeklenmesi
  - Ana çözücü ve ALU çözücüsü Verilog'da if/else veya case ile davranışsal yazılabilir. Sentezde ASIC hedefleniyorsa kapı ve transistör seviyesine, FPGA hedefleniyorsa LUT, flip-flop ve mux gibi lojik elemanlara indirgenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
