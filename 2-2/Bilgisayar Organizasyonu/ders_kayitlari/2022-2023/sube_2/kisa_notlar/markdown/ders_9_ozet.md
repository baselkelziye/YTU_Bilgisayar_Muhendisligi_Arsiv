# Ders 9 Çalışma Özeti

## Genel Konular

- Ara sınav sorularının çözümü (ekrandan, 00:15:00 – 01:00:00)
  - Dersin ilk saati ara sınav sorularının ekranda çözümüyle geçer. Her sorunun iki versiyonu vardır; birer versiyon çözülür.
  - Konular: ikiye tümleyen aritmetik ve bayraklar (N, V, Z), aritmetik öteleme, adresleme modları, bellek kapasitesi ve modül genişletme, SRAM/DRAM/ROM, PLA ve PROM, sıfır algılama devresi, PAL, asenkron sayıcı, karşılaştırıcı devre, LFSR, çarpım bit sayısı, TEST/CMP, bit manipülasyonu ve kaydır-topla çarpıcı veri yolu.
- Tek çevrimli bilgisayarda kontrol sözcüğü (ekrandan, 01:20:00 – 01:25:00)
  - Kaynak: Mano ve Kime, "Logic and Computer Design Fundamentals", 9. bölüm (Computer Design Basics).
  - Veri yolu kontrol sözcüğü alanları: DA, AA, BA (yazmaç adresleri, 3'er bit), MB (yazmaç/sabit), FS (fonksiyon seçimi, 4 bit), MD (fonksiyon/veri girişi), RW (yazma).
  - Mikro işlem örnekleri (Table 9-6): $R1 \leftarrow R2 - R3$ için FS: $F = A + \overline{B} + 1$; $R4 \leftarrow sl\ R6$ için yalnız B kanalı kullanılır; $R7 \leftarrow R7 + 1$ için $F = A + 1$ (0001); $R5 \leftarrow 0$ için $F = A \oplus B$ ve AA = BA = R0.
- Komut biçimleri (ekrandan, 01:30:00)
  - 16 bitlik komut: opcode (15–9), sonra üç adet 3 bitlik alan.
  - Register: DR (8–6), SA (5–3), SB (2–0). Immediate: DR, SA, OP (2–0, 3 bitlik sabit). Jump/Branch: AD (Left, 8–6), SA (5–3), AD (Right, 2–0).
- Basit bilgisayarın komut kümesi (ekrandan, 01:40:00 – 01:50:00; Table 9-8)
  - MOVA, INC, ADD, SUB, DEC, AND, OR, XOR, NOT, MOVB, SHR, SHL, LDI, ADI, LD, ST, BRZ, BRN, JMP.
  - LDI ve ADI'de 3 bitlik OP sıfırla genişletilir (zero fill, zf). BRZ ve BRN'de 6 bitlik AD işaretle genişletilir (sign extend, se) ve PC'ye eklenir. JMP'de $PC \leftarrow R[SA]$.
  - Opcode ile function select aynı şey değildir.
- Bellekteki komutları çözme (ekrandan, 01:55:00; Table 9-9)
  - Bir ikili sözcüğün opcode'u tablodan bulunur, sonra formatına göre alanlar ayrılır.
- Tam tek çevrimli bilgisayar ve komut çözücü (ekrandan, 02:10:00 – 02:15:00)
  - Yeni eklenenler: veri belleği, MW (memory write), PL (program load), JB (jump/branch), BC (branch condition). Kontrol sözcüğü 20 bit olur.
  - Komut çözücü 16 bitlik komuttan 20 bitlik kontrol sözcüğünü üretir. DR, SA, SB doğrudan DA, AA, BA'ya geçer; kalan sinyaller opcode'dan türetilir.
- Kritik yol (ekrandan, 02:30:00)
  - $0{,}2 + 4 + 0{,}6 + 0{,}2 + 4 + 0{,}2 + 0{,}6 = 9{,}8$ ns. Saat periyodu en az bu kadar olmalıdır.
- Boru hattına (pipeline) giriş (ekrandan, 02:40:00 – 02:55:00)
  - Aşamalar: Instruction Fetch, Instruction Decode, Operand Fetch, Execute, Write Back.
  - 4 aşamalı örnekte toplam çevrim sayısı: komut sayısı + aşama sayısı − 1.
  - Veri bağımlılığı ve dallanma boru hattını yavaşlatır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Opcode ve function select farklı şeylerdir
  - Opcode assembly komutunun kodudur. Function select ALU'nun içinde hangi işlemin yapılacağını söyler. Bir opcode'un (ör. sıfır atama) function select tablosunda doğrudan karşılığı olmayabilir; ST gibi komutların ALU ile ilgisi yoktur.
- Fonksiyon tablosunda olmayan işlemler de yapılabilir
  - Tabloda $F = 0$ yoktur; ama aynı yazmaç XOR'lanıp ($R2 \oplus R2$) sonuç hedefe yazılırsa yazmaç sıfırlanır.
- Sabit değer yalnız B kanalından girer
  - Bu yüzden `ADD R1, R2, #3` yazılır, `ADD R1, #3, R2` yazılmaz. Sabit, MUX B 1 seçilerek aktarılır.
- Formattaki "Description" sütunu önemlidir
  - Hangi kanalın kullanıldığını o sütun söyler: MOVA, INC, DEC A kanalını; MOVB, SHR, SHL B kanalını kullanır. Tabloda B'yi artıran ya da azaltan bir fonksiyon yoktur.
- Branch ile jump arasındaki fark
  - Branch PC'yi göreli bir değerle (işaretli offset) değiştirir. Jump PC'ye R[SA] değerini doğrudan yazar.
- Opcode'lar rastgele değildir
  - 000 ile başlayanlar fonksiyon birimi işlemleri, 001 okuma, 010 yazma, 1100 koşullu dallanma, 111 atlama. Bu düzen komut çözücüyü basitleştirir.
- Sınavda tablolar verilir, ezber gerekmez
  - Komut ve kontrol tabloları verildiğinde ikili komut çözülebilmelidir.

## Kısa Tekrar Notları

- $A - B = A + (\text{B'nin ikiye tümleyeni})$. N bayrağı sonucun en anlamlı bitidir. V bayrağı son iki eldenin XOR'udur. Z bayrağı için bütün bitler 0 olmalıdır.
- 8 bit ikiye tümleyende en küçük sayı $1000\,0000_2 = -128$.
- Aritmetik sağa öteleme işaret bitini korur (negatifte soldan 1 girer). Mantıksal sağa öteleme soldan 0 doldurur.
- 12 bit adres ve 64 bit veri: $2^{12} \times 64$ bit $= 32$ KB.
- 128K×16 modüllerle 128K×64: 4 adet, veri yolu genişletme.
- $n$ bitlik iki sayının çarpımı $2n$ bit ister (5 bit için 10 bit).
- XOR R1, R1 yazmacı sıfırlar. NOT bitleri tersler; NEG ikiye tümleyen alır.
- Kontrol sözcüğü (20 bit): DA(19–17), AA(16–14), BA(13–11), MB(10), FS(9–6), MD(5), RW(4), MW(3), PL(2), JB(1), BC(0).
- LDI ve ADI'de zf, BRZ ve BRN'de se kullanılır.
- Kritik yol 9,8 ns: bir komut tek çevrimde bitmeli, saat bu süreden kısa olamaz.
- Boru hattında $n$ komut, $k$ aşama için $n + k - 1$ çevrim gerekir.
- 4 aşama (IF 2 ns, OF 3 ns, EX 5 ns, WB 2 ns): saat 5 ns; 20 komut $23 \times 5 = 115$ ns. Tek çevrimde $20 \times 12 = 240$ ns.

## Detaylı Açıklamalar

- Ara sınav çözümü
  - İlk soruda $A = 1111\,1111_2$, $B = 0111\,1111_2$ verilir. B'nin ikiye tümleyeni $1000\,0001_2$ olur ve A ile toplanır. Sonuç $1000\,0000_2$ çıkar. Sonuç sıfır olmadığı için Z = 0, en anlamlı bit 1 olduğu için N = 1'dir. Son iki elde ikisi de 1 olduğundan XOR'ları 0'dır, yani V = 0. Cevap N=1, V=0, Z=0 olur (ekrandan, 00:15:00).
  - $A = 1011\,0100_2$ sayısının aritmetik sağa ötelenmiş hali $1101\,1010_2$'dir. Bunun ikiye tümleyeni $0010\,0110_2 = 38$ olduğundan sonuç $-38$ olur. İşaret değişmediği için ASR'de taşma yoktur. Aritmetik sola ötelemede en anlamlı bit dışarı taşar ve işaret değişir ($0110\,1000_2$), yani V = 1 olur. Cevap: −38, 0, 1 (ekrandan, 00:25:00).
  - 20 bitlik komutta 32 yazmaç varsa her yazmaç alanı 5 bit tutar. Üç yazmaç 15 bit eder, opcode'a 5 bit kalır. Böylece $2^5 = 32$ işlem tanımlanabilir.
  - Asenkron sayıcıda flip-floplar aynı saati kullanmaz. Başlangıç değeri $(Q_0,Q_1,Q_2,Q_3) = (1,0,0,1)$ ve en anlamlı bit $Q_3$ olduğundan değer 9'dur. Sayıcı aşağı sayar. İki saat sonra değer 7 olur, yani $(1,1,1,0)$ (ekrandan, 00:40:00).
  - Kaydır-topla çarpıcı: A her adımda sola, B sağa ötelenir. A, B'nin en düşük anlamlı bitiyle AND'lenip P'ye eklenir. $14 \times 10$ örneğinde ara toplamlar $0000000$, $0011100$, $0000000$, $1110000$'dır. Bunların toplamı 7 bit artı elde verir: $1000\,1100_2 = 140$. Buna göre A en az 7 bit, B 4 bit, toplayıcı 7 bit, P 7 bit olmalıdır (eldeyle birlikte 8 bit tutulur). Sonuç 4 saat darbesinde elde edilir (ekrandan, 01:00:00).
- Kontrol sözcüğü ve mikro işlemler
  - Çoğu işlem "kaynak A, kaynak B, işlem, hedef" kalıbındadır. Tek işlenenli işlemler de vardır. Örneğin sola öteleme B kanalından yapılır; A kanalına ne verildiği önemsizdir ve MUX F'te H (shifter) çıkışı seçilir.
  - $R7 \leftarrow R7 + 1$ için FS = 0001 ($F = A + 1$) seçilir, A kanalına R7 verilir ve RW = 1 olur.
- Komut kümesi ve çözme
  - MOVA için function select'te $F = A$ veren iki kod vardır (0000 ve 0111); ikisinden biri kullanılabilir. MOVB için $F = B$ (1100), DEC için $F = A - 1$ (0110) gerekir.
  - LDI R3, 3: OP alanındaki $011$ sıfırla 8 bite genişletilir ($0000\,0011$) ve yazmaca yüklenir. ADI R7, R2, 5: $R7 \leftarrow R2 + zf\ 5$.
  - LD: A kanalı adres olarak belleğe gider, okunan veri yazmaca yazılır. ST: A kanalı adresi, B kanalı yazılacak veriyi verir ($M[R[SA]] \leftarrow R[SB]$).
  - Table 9-9 örnekleri (ekrandan, 01:55:00):
    - `0000101 001 010 011` → SUB, $R1 \leftarrow R2 - R3$.
    - `0100000 000 100 101` → ST, $M[R4] \leftarrow R5$; DR alanı önemsizdir.
    - `1000010 010 111 011` → ADI, $R2 \leftarrow R7 + 3$.
    - `1100000 101 110 100` → BRZ, SA = R6. AD = $101100_2$ işaretli olarak $-20$'dir. R6 = 0 ise PC 20 azalır.
  - Komut olmayan bir bölgedeki sözcük işlemci tarafından veri olarak yorumlanır. Örneğin `0000000011000000` = 192'dir.
  - Normal komutlarda $PC \leftarrow PC + 1$ olur. Branch'te PC'ye offset eklenir, jump'ta PC'ye doğrudan değer yazılır.
- Komut çözücü (ekrandan, 02:15:00; Table 9-10)
  - Fonksiyon birimi işlemleri (yazmaçla): 15–13 = 000; MB=0, MD=0, RW=1, MW=0, PL=0.
  - Bellek okuma: 001; MB=0, MD=1, RW=1, MW=0, PL=0.
  - Bellek yazma: 010; MB=0, RW=0, MW=1, PL=0.
  - Fonksiyon birimi işlemleri (yazmaç ve sabitle): 100; MB=1, MD=0, RW=1, MW=0, PL=0.
  - Branch on zero: 1100, bit 9 = 0; RW=0, MW=0, PL=1, JB=0, BC=0. Branch on negative: bit 9 = 1, BC=1. Koşulsuz atlama: 111; PL=1, JB=1.
  - MB doğrudan opcode'un 15. bitinden, BC 9. bitten alınır.
- Kritik yol ve boru hattı
  - PC (0,2 ns), komut belleği (4 ns), yazmaç okuma (0,6 ns), MUX B (0,2 ns), fonksiyon birimi ya da veri belleği (4 ns), MUX D (0,2 ns), yazmaç yazma (0,6 ns) toplamı 9,8 ns'dir. 10 ns'lik saat yeter. 5 ns'lik saatte ise sonuç oluşmadan yeni komut başlar.
  - Hoca bunu çamaşırhaneyle anlatır: yıkama, kurutma ve ütü üç ayrı kişiye verilirse hiçbir makine boş beklemez.
  - Boru hattı tek bir komutu hızlandırmaz, çünkü ilk sonuç ancak $k$ çevrim sonra çıkar (latency). Ama sonra her çevrimde bir komut biter ve saniyedeki komut sayısı (MIPS) artar.
  - $R3 \leftarrow R1 + R2$ ve ardından $R4 \leftarrow R3 \times 5$ gelirse ikinci komut R3'ün eski değerini okuyabilir. Bu durumda bir çevrim bekletmek gerekir. Dallanmalar da gecikme yaratır; bunu azaltmak için dallanma tahmini (branch prediction) kullanılır.
  - ARM10 6 aşamalı boru hattı kullanır: fetch, issue, decode, execute, memory, write. En uzun aşama bölündükçe saat periyodu kısalır.
  - Ders sonrası not: Hoca 01:27:39'da opcode'un 6 bit olduğunu söyledi. Slayttaki formata göre opcode 7 bittir (15–9).
  - Ders sonrası not: Hoca boru hattı hesabını "multi-cycle computer" diye adlandırdı. Kitapta çok çevrimli (multiple-cycle) bilgisayar ile boru hatlı (pipelined) bilgisayar ayrı tasarımlardır. Buradaki $n + k - 1$ hesabı boru hattına aittir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
