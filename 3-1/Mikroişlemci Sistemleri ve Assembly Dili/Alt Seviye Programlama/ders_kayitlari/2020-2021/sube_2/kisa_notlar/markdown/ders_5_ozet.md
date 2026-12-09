# Ders 5 Çalışma Özeti: Öteleme ve Döndürme, Katar Komutları, Yığın ve Bayrak Komutları

## Genel Konular

- Bölmede DX'in korunması
  - Bölen word ise bölünen her zaman DX:AX'tir. Yalnız AX bölünmek isteniyorsa DX sıfırlanır (`XOR DX,DX`). DX'teki eski değer kaybolmasın diye bölmeden önce `PUSH DX`, sonra `POP DX` yapılır.
- Öteleme komutları: SHL, SAL, SHR, SAR
  - SHL ve SAL aynı işi yapar: bitler sola kayar, en anlamlı bit CF'ye düşer, en az anlamlı bite 0 girer. Bir kez sola ötelemek 2 ile çarpmaktır.
  - SHR mantıksal sağa ötelemedir: en anlamlı bite 0 girer, en az anlamlı bit CF'ye düşer. Bir kez sağa ötelemek 2'ye bölmektir, kalan atılır.
  - SAR aritmetik sağa ötelemedir: en anlamlı bit (işaret biti) korunur ve tekrarlanır. İşaretli sayıyı 2'ye bölerken kullanılır.
  - Öteleme sayısı ya 1'dir ya da CL yazmacından verilir. `SHL AH,2` yazılamaz; `MOV CL,2` ve `SHL AH,CL` yazılır.
- Döndürme komutları: RCL, RCR, ROL, ROR
  - RCL/RCR döndürmeyi CF üzerinden yapar: dışarı çıkan bit CF'ye gider, CF'nin eski değeri öbür uçtan girer.
  - ROL/ROR çıkan biti doğrudan öbür uca taşır; çıkan bit CF'ye de kopyalanır.
  - Bitlerle ilgilenip sayıyı sonunda bozmadan bırakmak istendiğinde döndürme komutları tercih edilir.
  - CF, STC ile 1, CLC ile 0 yapılabilir. Bu komutlar operant almaz.
- Katar (string) komutları
  - MOVSB/MOVSW: DS:SI'nın gösterdiği byte/word'ü ES:DI'ya kopyalar.
  - CMPSB/CMPSW: [DS:SI] − [ES:DI] işlemini yapar, sonuç yalnız bayraklara yansır.
  - SCASB/SCASW: AL (ya da AX) ile [ES:DI]'yı karşılaştırır.
  - LODSB: AL ← [DS:SI]. STOSB: [ES:DI] ← AL.
  - Ayrı bir extra segment tanımlanmadıysa ES ile DS aynı yeri gösterir.
  - Yönü DF belirler: DF = 0 (CLD) adres artar, DF = 1 (STD) adres azalır.
- Tekrar önekleri: REP, REPE, REPNE
  - REP komutu CX kez tekrarlar. REPE "eşit olduğu sürece", REPNE "eşit olmadığı sürece" tekrarlar.
- Tip dönüştürme: CBW ve CWD
  - CBW, AL'yi işaret bitini tekrarlayarak AX'e genişletir. CWD, AX'i DX:AX'e genişletir. İkisi de operant almaz.
- Yığın komutları: PUSH, POP, PUSHF, POPF, LAHF, SAHF
  - Yığın word organizasyonludur, adres azalarak büyür. PUSH/POP bellek, word yazmaç ya da segment yazmacı alır; byte yazmaç alamaz.
  - PUSHF/POPF bayrak yazmacını (PSW) yığına atar ve geri alır.
  - LAHF; SF, ZF, AF, PF ve CF'yi AH'ye yükler. SAHF AH'yi bu bayraklara geri yazar.
- Örnekler
  - Sayının tek ya da çift olduğunu SHR ile bulma.
  - Bir byte'ın bitlerini ters çevirme (SHR + RCL).
  - Bir byte'taki 1 bitlerini sayma (üç farklı çözüm).
  - Yığınla dizi ters çevirme.
  - Diğer bayraklara dokunmadan ZF'nin tümleyenini alma.
  - Word ve işaretli bir dizi için selection sort'un akış diyagramı ve Assembly kodu.

## Hocanın Özellikle Vurguladığı Kısımlar

- Birden fazla öteleme ya da döndürme CL üzerinden yapılır
  - Hoca bunu defalarca söylediğini ve buna rağmen sınavda hep yanlış yapıldığını belirtti.
- SHR ile SAR arasındaki fark
  - İşaretli bir sayı SHR ile sağa kaydırılırsa negatif sayı pozitife döner. İşaretli sayıyı bölmek için SAR gerekir.
- Öteleme sayının değerini bozar
  - Tek sayı önce sağa sonra sola ötelenirse aynı sayı geri gelmez (17 → 8 → 16). Sayının değeri gerekiyorsa korunmalı ya da döndürme komutları kullanılmalıdır.
- CBW işaret bitini tekrarlar
  - AL'yi AX'e taşırken AH'yi sıfırlamak negatif sayıyı pozitife çevirir. Hoca bu sorunun her yıl sınavda sorulduğunu ve az kişinin doğru yaptığını söyledi.
- Adreslerin yönüne dikkat
  - Derste adresler yukarı doğru artarak çiziliyor, sınavda ise azalan biçimde de verilebiliyor. DF buna göre CLD ya da STD ile ayarlanmalıdır.
- LOOP'tan sonra CX yeniden kurulmalı
  - LOOP CX'i 0'a indirir. İkinci bir döngüye girmeden ya da iç içe döngüde dış döngüye dönmeden önce CX yeniden ayarlanmalı (PUSH CX/POP CX).
- Word dizide indis 2'şer artar
  - Assembly'de derleyici indis ölçeklemesini yapmaz. Byte dizide 1, word dizide 2, double word dizide 4 eklenir.
- Bellek-bellek komutu yoktur
  - CMP ve XCHG'nin iki operantı da bellek olamaz; biri önce yazmaca alınır.
- Bit işlemleri için mantıksal komutlar
  - Belirli bir biti değiştirmek için en etkili yol AND, OR, XOR gibi mantıksal komutlardır.
- Önce akış diyagramı, sonra kod
  - Karmaşık bir problemde önce akış diyagramı çizilir, her değişken için hangi yazmacın kullanılacağı diyagramın üzerine yazılır.

## Kısa Tekrar Notları

- SHL = SAL: sola öteleme, 2 ile çarpma, MSB → CF, LSB'ye 0.
- SHR: sağa öteleme, 2'ye bölme (kalan atılır), LSB → CF, MSB'ye 0.
- SAR: sağa öteleme, MSB korunur. İşaretli bölme için kullanılır.
- RCL/RCR: CF üzerinden döndürme (9 bitlik halka). ROL/ROR: CF'siz döndürme.
- Sayı 1 değilse sayaç CL'de olmalıdır.
- STC: CF = 1, CLC: CF = 0, CLD: DF = 0 (adres artar), STD: DF = 1 (adres azalır).
- MOVSB: [ES:DI] ← [DS:SI]. CMPSB: [DS:SI] − [ES:DI]. SCASB: AL − [ES:DI].
- LODSB: AL ← [DS:SI]. STOSB: [ES:DI] ← AL. Her birinin word (…W) biçimi vardır.
- REP: CX kez. REPE: eşitken devam. REPNE: eşit değilken devam.
- CBW: AL → AX, CWD: AX → DX:AX, ikisi de işaret genişletir.
- PUSH/POP word çalışır. PUSHF/POPF bayrakların tamamı. LAHF/SAHF yalnız SF, ZF, AF, PF, CF.
- Bir biti tersine çevirmek için o bit 1 olan maskeyle XOR yapılır (ZF için `XOR AH,40h`).

## Detaylı Açıklamalar

### Bölmede DX'in korunması

Derse, önceki derste kalan bir soruyla başlandı: bölme öncesinde neden DX yığına atılıyor? Bölen word tipindeyse (ör. `DIV SI`), işlemci bölüneni her zaman DX:AX ikilisi olarak alır. AX = 10, DX = 15, SI = 2 iken amaç 10'u 2'ye bölmekse, DX sıfırlanmazsa yüksek kısmı 15, düşük kısmı 10 olan 32 bitlik sayı bölünür ve yanlış sonuç çıkar. Bu yüzden `XOR DX,DX` ile DX sıfırlanır. Bölümden sonra bölüm AX'e, kalan DX'e yazılır. DX'teki eski değer (15) gerekliyse bölmeden önce `PUSH DX`, sonra `POP DX` yapılır. Bu durumda kalan kaybolur.

### Öteleme komutları

SHL'de en anlamlı bit CF'ye düşer, en az anlamlı bite 0 girer. `MOV AH,4` ve `SHL AH,1` sonucunda 0000 0100b, 0000 1000b = 8 olur ve CF = 0'dır. SHR'de 0 soldan girer, en az anlamlı bit CF'ye düşer. `MOV AX,15` ve `SHR AX,1` sonucunda AX = 7, CF = 1 olur (ekrandan, 00:15:00). Kesirli bölme yoktur, kalan atılır.

Öteleme ve döndürme komutlarında sayaç ya 1'dir ya da CL'dedir. 8 bitlik bir yazmaç 8'den fazla ötelenirse bütün anlamlı bitler çıkmış olur. Bu yüzden 8'den büyük bir sayacın anlamı yoktur.

SAR'da en anlamlı bit hem yerinde kalır hem de sağa kayar. Derste 1010 1100b değeri SAR ile bir kez ötelenip 1101 0110b, CF = 0 bulundu. SHR kullanılsaydı en başa 0 gelirdi. <!-- BELİRSİZ: SAR örneğinin değerleri altyazıdan alındı; o anın karesi yok. Python ile tutarlı. -->

Ötelemeler 2'nin kuvvetleriyle hızlı çarpma ve bölme için kullanılır. Hangisinin seçileceğine instruction set'te DIV/MUL ile SHR/SHL'nin clock cycle ve boyutları karşılaştırılarak karar verilir. Ayrıca bitler tek tek CF'ye düştüğü için bir sayıdaki 1 bitlerini saymak gibi işlerde de kullanılır.

### Tek-çift örneği

Bir sayı en düşük biti 1 ise tektir, çünkü diğer bütün bitler 2'nin pozitif kuvvetleriyle çarpılır. Çözüm (ekrandan, 00:25:00):

```asm
        SHR  sayi,1      ; en düşük bit CF'ye düşer
        JC   tek         ; ekranda "JCF" yazıyor
        MOV  AX,1        ; çift
        JMP  sonuc
tek:    MOV  AX,0
sonuc:
```

Komutun bellek operantını kabul etmediği bir durumda önce `MOV AX,sayi`, sonra `SHR AX,1` yazılır. Bu yöntemin yan etkisi sayının bozulmasıdır: 17 sağa ötelenince 8 olur, geri sola ötelenince 16 olur.

- Ders sonrası not: Ekranda CF'ye göre dallanan komut "JCF" diye yazıldı. 8086'da bu komutun adı `JC`'dir (JB ve JNAE ile aynıdır).

### Döndürme komutları

RCL'de en anlamlı bit CF'ye gider, CF'nin eski değeri en az anlamlı bite girer. AH = 1011 0101b, CF = 0 iken `RCL AH,1` sonucunda AH = 0110 1010b, CF = 1 olur. Bir kez daha döndürülünce AH = 1101 0101b, CF = 0 olur (ekrandan, 00:35:00). CF'nin başlangıç değeri, komuttan hemen önce CF'de ne varsa odur.

RCR örneğinde (ekrandan, 00:40:00) `STC`, `MOV BL,11100111b`, `MOV CL,3`, `RCR BL,CL` çalıştırılır. Adımlar F3h (CF = 1), F9h (CF = 1) ve FCh (CF = 1) olur. Sonuç BL = FCh'dir. STC yerine CLC yapılsaydı soldan 0 girerdi.

ROL ve ROR'da çıkan bit doğrudan öbür uca girer. Fark şudur: RCL/RCR'de CF halkanın bir parçasıdır, ROL/ROR'da değildir.

### Bitleri ters çevirme örneği

a = 1110 0000b (224) değişkeninden 0000 0111b (7) elde edilmek istenir. Çözüm (ekrandan, 00:45:00 ve 00:55:00):

```asm
        MOV  AL,a
        MOV  CX,8
L1:     SHR  AL,1        ; en düşük bit CF'ye
        RCL  AH,1        ; CF, AH'ye sağdan girer
        LOOP L1
        MOV  a,AH
```

Burada RCL gerekir, çünkü CF'deki bit içeri alınmak istenir. ROL kullanılamaz. AH'nin başlangıç değeri önemli değildir, 8 adım sonunda bütün bitleri CF'den gelir. SHR'yi 5 kez yapmak bu iş için yeterli değildir, çünkü kod her girdi için çalışmalıdır.

### Katar komutları

MOVSB örneğinde (ekrandan, 01:20:00) 0000h–0003h adreslerinde 41h, 51h, 53h, 45h bulunan `eskiyer`, 0200h'deki `yeniyer`e kopyalanır:

```asm
        LEA  SI,eskiyer
        LEA  DI,yeniyer
        MOV  CX,4
        CLD              ; DF = 0, adresler artar
        REP  MOVSB
```

CX = 4 yazmak tek başına yetmez. REP öneki eklenmelidir. Adresin artması ya da azalması MOVSB'nin içinde, DF'ye bakılarak yapılır.

CMPSB iki diziyi ya da iki katarı karşılaştırmak için kullanılır. `REPE CMPSB` eşitlik sürdükçe ilerler. İlk farklı karakterde durur. Döngü bittiğinde CX sıfır değilse katarlar eşit değildir.

SCASB örneğinde (ekrandan, 01:30:00) 0201h'den başlayan 12 byte'lık katarda `@` (40h) aranır:

```asm
        LEA  DI,email
        MOV  CX,12
        CLD
        MOV  AL,'@'
        REPNE SCASB
```

55h, 79h, 75h, 6Dh, 61h eşit değildir. 0206h'deki 40h eşit olunca tekrar durur.

### CBW ve CWD

AL = 1000 1111b işaretli bir sayıdır. AH'yi sıfırlamak sayıyı pozitife çevirir. CBW ise AX = 1111 1111 1000 1111b (FF8Fh) üretir (ekrandan, 01:40:00). Sayının değeri değişmez, yalnız daha geniş yazmaca alınır. Bu, ör. AL'deki bir sıcaklık değerinin 5 ile çarpılmadan önce gerekir. CBW elle de yapılabilir: en anlamlı bit TEST ya da döndürmeyle bulunur, 0 ise AH = 00h, 1 ise AH = FFh yapılır.

- Ders sonrası not: Ekranda bu değerin karşılığı "−17" diye yazıldı. Hoca bunu yalnız negatif bir sayı göstermek için verdiğini söyledi. İkiye tümleyen gösteriminde 8Fh = FF8Fh = −113'tür (Python ile doğrulandı).

### Yığın komutları ve dizi ters çevirme

Ekrandaki örnekte (ekrandan, 01:45:00) `MOV AX,2`, `PUSH AX`, `SHR AX,1`, `PUSH AX`, `POP BX` (BX = 1), `ADD BX,7`, `PUSH BX`, `POP sayi` (sayi = 8) çalıştırılır. PUSH ile atılan değer başka bir operanta POP edilebilir.

Dizi ters çevirmede elemanlar `PUSH dizi[SI]` ile sırayla yığına atılır (SI her adımda artırılır), sonra `POP dizi[SI]` ile baştan itibaren geri alınır. 1, 2, 3, 4 böylece 4, 3, 2, 1 olur. Hocanın sorduğu hata şudur: ikinci döngüden önce CX yeniden 4 yapılmalıdır.

- Ders sonrası not: Hoca bu örnekte indisi `INC SI` ile artırdı. PUSH ve POP yalnız word ile çalıştığı için dizi büyük olasılıkla word olmalıdır. O durumda SI 2'şer artırılmalıdır (`ADD SI,2`). Dizinin tipi bu örnekte konuşulmadı. <!-- BELİRSİZ: Bu örneğin karesi yok; kod altyazıdan kuruldu. -->

### Bayraklar: PUSHF, LAHF, SAHF

LAHF'den sonra AH'nin bitleri (ekrandan, 01:55:00): bit 7 SF, bit 6 ZF, bit 4 AF, bit 2 PF, bit 0 CF. Diğer bitler kullanılmaz. Diğer bayraklara dokunmadan ZF'yi tersine çevirmek için:

```asm
        PUSHF            ; 9 bayrağın hepsini sakla
        LAHF             ; SF ZF - AF - PF - CF -> AH
        XOR  AH,40h      ; yalnız bit 6 (ZF) değişir
        POPF             ; AH'ye girmeyen bayrakları geri yükle
        SAHF             ; AH'yi bayraklara yaz
```

XOR'da 0 ile yapılan bit değişmez, 1 ile yapılan bit tersine döner. AH = 1001 1010b ise sonuç 1101 1010b'dir. PUSHF/POPF gereklidir, çünkü XOR bayrakları değiştirir ve AH'de saklanmayan bayraklar (ör. OF) başka türlü korunamaz.

### Bir byte'taki 1 bitlerini sayma

AH = 55h = 0101 0101b için sonuç 4 olmalıdır (ekrandan, 02:15:00 ve 02:20:00). Sayaç BL'dir ve `XOR BL,BL` ile sıfırlanır (`MOV BL,0` ya da `SUB BL,BL` da olur).

- Sürüm 1: `SHL AH,1`, `JNC devam`, `INC BL`, `devam: LOOP L1` (CX = 8).
- Sürüm 2: `SHL AH,1`, `ADC BL,0`, `LOOP L1`. Dallanma yoktur.
- Sürüm 3 (while): `L1: CMP AH,0`, `JE cikis`, `SHL AH,1`, `ADC BL,0`, `JMP L1`. AH sıfırlanınca erken biter.

Hangisinin daha iyi olduğu veriye bağlıdır. Bellek kısıtlıysa daha az komut, seyrek veride (1'ler az ve bir tarafta) erken çıkan çözüm daha etkilidir. En kötü durumda üçü de 8 kez öteler.

### Selection sort

Dizi word ve işaretli kabul edildi. Yazmaç seçimi akış diyagramının üzerinde yapıldı: i → SI, n−1 sayacı → CX, j → DI, min → BX, ara işler → AX. tmp için ayrı değişkene gerek yoktur, XCHG kullanılır. Kod (ekrandan, 02:45:00):

```asm
        XOR  SI,SI
        MOV  CX,n
        DEC  CX              ; dış döngü n-1 kez
dis_don:
        MOV  BX,SI           ; min <- i
        PUSH CX              ; dış döngü sayacını sakla
        MOV  DI,SI
        ADD  DI,2            ; j <- i+1 (word: +2)
        MOV  DX,SI
        SHR  DX,1            ; byte uzaklığı -> eleman indisi
        MOV  CX,n
        SUB  CX,DX
ic_don: MOV  AX,dizi[DI]
        CMP  AX,dizi[BX]
        JGE  falsekol        ; işaretli: küçük değilse atla
        MOV  BX,DI           ; min <- j
falsekol:
        ADD  DI,2
        LOOP ic_don
        POP  CX
        MOV  AX,dizi[SI]     ; swap: bellek-bellek XCHG yok
        XCHG AX,dizi[BX]
        MOV  dizi[SI],AX
        ADD  SI,2
        LOOP dis_don
```

<!-- BELİRSİZ: "falsekol" etiketinin yeri karede görünmüyor; akış diyagramına göre ADD DI,2 satırına konuldu. -->

- Ders sonrası not: İç döngü j = i+1'den n−1'e kadar, yani n−1−i kez dönmelidir. Koddaki `MOV CX,n` / `SUB CX,DX` ise CX = n−i verir. Böylece her turda dizinin bir eleman ötesi de karşılaştırılır. `SUB CX,DX`'ten sonra bir `DEC CX` eklenmelidir. Python benzetiminde, dizinin hemen ardındaki bellekte küçük bir değer varken hocanın sürümü bu değeri diziye taşıdı; düzeltilmiş sürüm doğru sıraladı.

Kod Visual Studio'da satır içi Assembly ile denenecekse 32 bitlik ortam nedeniyle adres olarak kullanılan yazmaçlar ESI, EDI, EBX olarak yazılmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
