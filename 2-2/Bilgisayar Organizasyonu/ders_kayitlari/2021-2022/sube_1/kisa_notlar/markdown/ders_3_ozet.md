# Ders 3 Çalışma Özeti

## Genel Konular

- Veri yolunun (datapath) tekrarı
  - Yazmaç dosyası (register file) sistemin senkron ardışıl kısmıdır; $2^m$ yazmaç varsa A ve B çıkış kanalları için $m$ bitlik A adresi (AA) ve B adresi (BA), sonucun yazılacağı yazmaç için $m$ bitlik hedef adresi (DA) gerekir. Her yazmaç $n$ bittir (ekrandan, 00:30:00).
  - Fonksiyon birimi (function unit) içinde aritmetik-lojik birim (ALU) ve öteleyici (shifter) ayrı bloklardır; çıkışlarından biri iç çoklayıcıyla (MUX F) seçilir (ekrandan, 00:15:00).
  - Öteleyici kombinasyonel bir devredir: bellek elemanları zaten yazmaç dosyasındadır, öteleyici yalnız ödevdeki ötelemeli yazmacın MUX katına karşılık gelir.
  - Öteleme (shift) ile döndürme (rotation) farkı: ötelemede dışarı çıkan bit kaybolur ve boşalan yer 0 ile dolar (ikiyle çarpma/bölme etkisi); döndürmede çıkan bit diğer uçtan geri girer, bit kaybı olmaz.
  - Aritmetik birimin genel yapısı: $n$ bitlik paralel toplayıcının X girişine A giriş lojiği, Y girişine B giriş lojiği, $C_{in}$ girişine elde girişi lojiği bağlanır; $G = X + Y + C_{in}$ (ekrandan, 00:20:00).
  - MUX B, fonksiyon biriminin B girişine yazmaç dosyasının B çıkışını (MB = 0) ya da komuttan gelen sabiti (constant in, MB = 1) seçer. MUX D, yazmaç dosyasına geri yazılacak veriyi fonksiyon biriminden (MD = 0) ya da veri belleğinden (MD = 1) seçer.
  - Veri belleğinde adres yalnız A kanalından, yazılacak veri yalnız B kanalından gelir; yazma MW (memory write) ile yapılır.
- Veri yolu kontrol işaretleri ve kontrol kelimesi (control word)
  - RW (yazmaç dosyasına yaz), DA, AA, BA (her biri 8 yazmaç için 3 bit), MB (1 bit), FS (function select, 4 bit), MD (1 bit), MW (1 bit) (ekrandan, 00:30:00).
  - Fonksiyon birimi 15 işlem yapar, bu yüzden FS 4 bittir; 1111 kodu kullanılmaz (ekrandan, 00:25:00).
  - Veri yolunun 16 bitlik kontrol kelimesi: DA (15-13), AA (12-10), BA (9-7), MB (6), FS (5-2), MD (1), RW (0) (ekrandan, 00:45:00).
- RTL ile verilen mikroişlemlerin kontrol kelimesine çevrilmesi (ekrandan, 01:00:00)
  - Önce işlemin fonksiyon tablosunda hangi kanalla yapılabildiğine bakılır, sonra yazmaçlar A ya da B kanalına yerleştirilir.
  - Kullanılmayan alanlar "don't care" (X) olur.
- Tek çevrimli bilgisayarın bellek birimleri
  - Komut belleği $2^{15} \times 16$, veri belleği $2^{15} \times 16$, yazmaç dosyası $8 \times 16$, program sayacı (PC) (ekrandan, 01:35:00).
  - PC komut belleğinin adresini tutar; sıralı akışta komut boyu kadar artar, dallanmada başka bir değer alır.
- Komut formatları (ekrandan, 01:40:00)
  - Yazmaç (register): opcode (15-9), DR (8-6), SA (5-3), SB (2-0).
  - Anlık (immediate): opcode, DR, SA, OP (2-0); 3 bitlik sabit 0-7 aralığındadır.
  - Atlama ve dallanma (jump and branch): opcode, AD sol (8-6), SA (5-3), AD sağ (2-0); 6 bitlik işaretli göreli adres.
- Tek çevrimli donanımlı (hardwired) bilgisayarın kontrol kısmı (ekrandan, 00:05:00)
  - Komut çözücü (instruction decoder) 16 bitlik komuttan 20 bitlik kontrol kelimesi üretir: DA, AA, BA, MB, FS, MD, RW, MW, PL, JB, BC.
  - PL (program counter load), JB (jump/branch), BC (branch control) dallanma kontrolleridir; dallanma kontrolü V, C, N, Z bayraklarını kullanır.
  - Dallanmada IR(8:6) ve IR(2:0) birleştirilip işaret genişletilerek (sign extend) PC'ye eklenir; anlık işlemlerde IR(2:0) sıfırla doldurulup (zero fill) sabit girişine verilir.
- Dalsız programlama (branchless programming): koşullu dallanma yerine karşılaştırma sonucunun (1 ya da 0) aritmetik işlemde çarpan olarak kullanılması.
- Boru hattına (pipeline) giriş
  - Tek çevrimde blok gecikmeleri toplamı 9,8 ns'dir; 1000 komut 9800 ns sürer (ekrandan, 01:55:00).
  - Bloklar arasına yazmaç konup her blok en yavaş blok süresiyle (4 ns) senkron çalıştırılırsa 1000 komut $1000 + 7 - 1 = 1006$ çevrimde, $1006 \times 4 = 4024$ ns'de biter (ekrandan, 02:00:00).
  - Dallanmalar ve veri bağımlılıkları (data hazard) boru hattını bekletir (stall).
- Komut kümesi ve kodlama (ekrandan, 02:15:00)
  - MOVA, INC, ADD, SUB, DEC, AND, OR, XOR, NOT, MOVB, SHR, SHL, LDI, ADI, LD, ST, BRZ, BRN, JMP.
  - Komutların bellekteki ikili gösterimi ve göreli adresin ikiye tümleyenle yazılması (ekrandan, 02:25:00).
- Komut çözücünün doğruluk tablosu (ekrandan, 02:30:00)
  - Opcode'un 15, 14, 13 ve 9 numaralı bitlerine göre MB, MD, RW, MW, PL, JB, BC belirlenir.

## Hocanın Özellikle Vurguladığı Kısımlar

- MB ile MD aynı işi yapmaz
  - MB fonksiyon biriminin B girişine yazmaç mı sabit mi gideceğini, MD yazmaç dosyasına fonksiyon birimi çıkışı mı bellek verisi mi gideceğini seçer. D verisine sabit, bellek verisi ya da R1 getirme örnekleriyle gösterildi.
- Sabit yalnız B kanalından gelebilir; öteleme (sl, sr) yalnız B kanalında, artırma (A+1) ve NOT yalnız A kanalında vardır. Yazmacın hangi kanala konacağına önce fonksiyon tablosuna bakarak karar verilir.
- Tek çevrimde biten çözüm tercih edilir
  - R7 ← R7 + 1 işlemi B'ye önce 0 atanarak da yapılabilir ama bu iki çevrim sürer; A+1 ile bir çevrimde biter.
  - R1 ← R0 + 2 için iki kez artırma ya da B'ye sabit yükleme iki çevrimdir; sabit doğrudan komutun içinden (immediate) gelirse tek çevrim yeter.
- Yazmacı sıfırlamak için fonksiyon tablosunda ayrı bir işlem yoktur; yazmaç kendisiyle XOR'lanır ($0 \oplus 0 = 0$, $1 \oplus 1 = 0$).
- Belleğe yazmayan işlemlerde MW = 0, yazmaca yazmayan işlemlerde RW = 0 verilmelidir; kombinasyonel devre her durumda bir çıkış üretir, istenmeyen sonucun yazılmasını bu bitler engeller.
- Fonksiyon tablosu, kontrol kelimesi ve komut (instruction) farklı soyutlama seviyeleridir. Komut kümesi fonksiyon tablosundan geniştir; örneğin yazmaç sıfırlama ve XOR komutları aynı FS kodunu kullanabilir.
- Paralel toplayıcıda dışarıdan verilen elde yalnız en düşük anlamlı tam toplayıcıya bağlanır; diğerlerinin elde girişi bir önceki katın elde çıkışıdır.
- Çok çevrimli (multi-cycle) mimari ders kapsamında değildir; derste anlatılan boru hattı mantığı kapsamdadır.

## Kısa Tekrar Notları

- Kontrol kelimesi (veri yolu, 16 bit): DA(3) AA(3) BA(3) MB(1) FS(4) MD(1) RW(1).
- Tam kontrol kelimesi (20 bit): bunlara MW, PL, JB, BC eklenir.
- MB: 0 yazmaç, 1 sabit. MD: 0 fonksiyon birimi, 1 bellek verisi. RW ve MW: 1 yaz.
- FS kodları: 0000 A, 0001 A+1, 0010 A+B, 0011 A+B+1, 0100 A+B̄, 0101 A+B̄+1 (A−B), 0110 A−1, 0111 A, 1000 AND, 1001 OR, 1010 XOR, 1011 NOT A, 1100 B, 1101 sr B, 1110 sl B.
- Bellek adresi A kanalından, yazılacak veri B kanalından gelir.
- Komut 16 bit: opcode 7 bit + üç adet 3 bitlik alan. Anlık sabit 0-7, dallanma adresi 6 bit işaretli.
- Opcode üst bitleri: 000 yazmaç işlemleri, 001 bellek okuma, 010 bellek yazma, 100 anlık işlemler, 110 koşullu dallanma (9. bit 0 ise Z, 1 ise N), 111 koşulsuz atlama.
- JMP: PC ← R[SA]. BRZ/BRN: koşul sağlanırsa PC ← PC + se AD, sağlanmazsa PC ← PC + 1.
- Boru hattında $k$ aşama ve $n$ komut için çevrim sayısı $n + k - 1$; saat periyodu en yavaş aşamaya göre seçilir.

## Detaylı Açıklamalar

- Kontrol kelimesi örnekleri (Mano-Kime Tablo 9-7 ve derste genişletilen hâlleri, ekrandan, 01:00:00):

| Mikroişlem | DA | AA | BA | MB | FS | MD | RW | MW |
|---|---|---|---|---|---|---|---|---|
| R1 ← R2 − R3 | 001 | 010 | 011 | 0 | 0101 | 0 | 1 | 0 |
| R4 ← sl R6 | 100 | XXX | 110 | 0 | 1110 | 0 | 1 | 0 |
| R7 ← R7 + 1 | 111 | 111 | XXX | X | 0001 | 0 | 1 | 0 |
| R1 ← R0 + 2 | 001 | 000 | XXX | 1 | 0010 | 0 | 1 | 0 |
| M[R1] ← R3 | XXX | 001 | 011 | 0 | XXXX | X | 0 | 1 |
| R4 ← M[R7] | 100 | 111 | XXX | X | XXXX | 1 | 1 | 0 |
| R5 ← 0 (R5 ⊕ R5) | 101 | 101 | 101 | 0 | 1010 | 0 | 1 | 0 |

- Kitap tablosunda "Data out ← R3" ve "R4 ← Data in" satırlarında AA "XXX" verilir; hoca bunları adresli hâle getirdi (M[R1] ← R3 ve R4 ← M[R7]). Kitapta R5 ← 0 için AA ve BA 000 (R0 ⊕ R0) seçilmiştir; hoca R5 ⊕ R5 kullandı. Bir yazmacın kendisiyle XOR'u her zaman 0 verdiği için iki seçim de doğrudur. MW sütunu kitap tablosunda yoktur; hoca bellek yazma işaretini ayrıca hatırlattı.
- R1 ← R0 + 2'de 2 sabiti komutun içine gömülü gelir. 8086'daki `ADD AL, 2` komutunda olduğu gibi opcode'dan sonra sabit için bir alan ayrılır; komut çözülürken bu bitler sabit girişine bağlanır. Bu yüzden MB = 1 olur ve BA "don't care"dir.
- Komut kümesi (Tablo 9-8, ekrandan, 02:15:00): MOVA 0000000 (R[DR] ← R[SA]), INC 0000001, ADD 0000010, SUB 0000101, DEC 0000110, AND 0001000, OR 0001001, XOR 0001010, NOT 0001011, MOVB 0001100, SHR 0001101, SHL 0001110, LDI 1001100 (R[DR] ← zf OP), ADI 1000010 (R[DR] ← R[SA] + zf OP), LD 0010000 (R[DR] ← M[R[SA]]), ST 0100000 (M[R[SA]] ← R[SB]), BRZ 1100000, BRN 1100001, JMP 1110000 (PC ← R[SA]). Dallanma dışındaki bütün komutlarda PC ← PC + 1 de yürütülür.
- Bellekte komut gösterimi (Tablo 9-9, ekrandan, 02:25:00, python ile doğrulandı):
  - SUB R1, R2, R3: `0000101 001 010 011`.
  - ST (M[R4] ← R5): `0100000 000 100 101`; DR kullanılmaz, sıfırla dolar.
  - ADI (R2 ← R7 + 3): `1000010 010 111 011`; opcode ondalık 66.
  - BRZ (R6 = 0 ise PC ← PC − 20): $20 = (010100)_2$, $-20 = (101100)_2$; komut `1100000 101 110 100`, opcode ondalık 96. Göreli adresin üst üç biti (101) DR yerine, alt üç biti (100) SB yerine yazılır.
- Komut çözücü doğruluk tablosu (Tablo 9-10, ekrandan, 02:30:00):

| Komut türü | 15 14 13 9 | MB | MD | RW | MW | PL | JB | BC |
|---|---|---|---|---|---|---|---|---|
| Yazmaçlarla fonksiyon birimi işlemi | 0 0 0 X | 0 | 0 | 1 | 0 | 0 | X | X |
| Bellek okuma | 0 0 1 X | 0 | 1 | 1 | 0 | 0 | X | X |
| Bellek yazma | 0 1 0 X | 0 | X | 0 | 1 | 0 | X | X |
| Yazmaç ve sabitle fonksiyon birimi işlemi | 1 0 0 X | 1 | 0 | 1 | 0 | 0 | X | X |
| Sıfırsa koşullu dallanma (Z) | 1 1 0 0 | X | X | 0 | 0 | 1 | 0 | 0 |
| Negatifse koşullu dallanma (N) | 1 1 0 1 | X | X | 0 | 0 | 1 | 0 | 1 |
| Koşulsuz atlama | 1 1 1 X | X | X | 0 | 0 | 1 | 1 | X |

- Tablo 9-11'deki altı komutun (ADI, LD, ST, SL, NOT, BRZ) kontrol bitlerinde, tablodaki "don't care" yerler devrenin indirgenmesi sonucunda 0 ya da 1 değer almıştır; hoca bunların anlamca yine "don't care" olduğunu vurguladı (ekrandan, 02:45:00).
- Boru hattı hesabı (ekrandan, 01:55:00 ve 02:00:00): blok gecikmeleri PC 0,2 ns, komut belleği 4 ns, yazmaç okuma 0,6 ns, MUX B 0,2 ns, fonksiyon birimi ya da veri belleği 4 ns, MUX D 0,2 ns, yazmaç yazma 0,6 ns; toplam 9,8 ns. Seri akışta 1000 komut 9800 ns; boru hattında 1006 çevrim × 4 ns = 4024 ns. Python ile hızlanma yaklaşık 2,44 kat çıkar.
- Dalsız programlama örneğinde iki sayıdan büyüğünü döndüren fonksiyon `if` yerine `return (a > b) * a + (a <= b) * b;` biçiminde yazılır; karşılaştırma 1 ya da 0 döndürdüğü için dallanma oluşmaz. <!-- BELİRSİZ: Kodun ekrandaki tam biçimi karelerde görülmedi; altyazıdan kuruldu. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
