# Ders 5 Genişletilmiş Notu: Öteleme ve Döndürme, Katar Komutları, Yığın ve Bayrak Komutları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölme işleminde DX'in korunması
- 2. Öteleme komutları: SHL, SAL ve SHR
- 3. Örnek: sayının tek mi çift mi olduğunu bulma
- 4. Aritmetik sağa öteleme: SAR
- 5. Döndürme komutları: RCL, RCR, ROL, ROR
- 6. Örnek: bir byte'ın bitlerini ters çevirme
- 7. Katar komutları: MOVSB ve REP öneki
- 8. CMPSB ve REPE öneki
- 9. SCASB ve REPNE öneki
- 10. LODSB ve STOSB
- 11. Tip dönüştürme: CBW ve CWD
- 12. Yığın komutları: PUSH ve POP
- 13. Bayrakları yığına ve AH'ye alma: PUSHF, POPF, LAHF, SAHF
- 14. Örnek: bir byte'taki 1 bitlerini sayma
- 15. Örnek: selection sort
- 16. Kodu Visual Studio'da deneme
- Örnek Sorular

## 1. Bölme işleminde DX'in korunması

Ders, öteleme komutlarına geçmeden önce bir öğrencinin sorusuyla başladı.

**Soru:** Bölme işlemi yaparken AX'i (aslında DX'i) neden yığına atıyorduk? **Cevap:** Hoca durumu bir örnekle açıkladı. AX = 10, DX = 15, SI = 2 olsun. Amaç 10'u SI'ya bölüp 5 bulmak olsun. Bölen word tipindeyse (`DIV SI`), bölünen her zaman DX:AX ikilisidir. SI küçük bir değer, AX de küçük bir değer olsa bile işlemci DX'i işin dışında bırakmaz. DX sıfırlanmazsa yüksek kısmı 15, düşük kısmı 10 olan 32 bitlik bir sayı 2'ye bölünür ve beklenmeyen bir sonuç çıkar.

Doğru yol DX'i önce sıfırlamaktır. Bunun için önceki derste görülen `XOR DX,DX` kullanılır. Ardından `DIV SI` yapılınca DX:AX SI'ya bölünür, bölüm AX'e, kalan DX'e yazılır. Ama bu kez DX'in eski değeri olan 15 kaybolmuştur. Bu değer gerekliyse bölmeden önce `PUSH DX` ile yığına atılır, bölme bittikten sonra `POP DX` ile geri alınır. Bu durumda da kalan kaybolur.

```asm
        PUSH DX          ; DX'in eski değerini (15) sakla
        XOR  DX,DX       ; bölünen yalnız AX olsun
        DIV  SI          ; AX <- DX:AX / SI, DX <- kalan
        POP  DX          ; eski DX geri gelir, kalan kaybolur
```

## 2. Öteleme komutları: SHL, SAL ve SHR

Öteleme ve döndürme komutları, sayıların bitlerini sağa ya da sola kaydırır. Öğrenciler kaydırma (shift) işlemini daha önceki programlama derslerinden biliyordu. Bu derste bunlara ek olarak döndürme (rotate) komutları da görüldü.

### 2.1 SHL ve SAL

SHL (Shift Logical Left) ile SAL (Shift Arithmetic Left) birebir aynı işi yapar. İşlenen sola doğru kayar, en anlamlı bit CF'nin içine düşer, en az anlamlı bitin yerine dışarıdan 0 girer.

```text
CF <- [ işlenen ] <- 0
```

Örnek: `MOV AH,4` ve `SHL AH,1`.

- 4 = 0000 0100b.
- Her bit bir sola kayar, en soldaki 0 CF'ye düşer, en sağa 0 girer.
- Sonuç 0000 1000b = 8, CF = 0.

Derste soruyu yanıtlayan öğrenciler de 8 dedi. Sola bir kez ötelemek sayıyı 2 ile çarpmak demektir. Sağa bir kez ötelemek ise 2'ye bölmek demektir.

> **Hocanın vurgusu:** Sola doğru ötelediğimizde her zaman 2 ile çarpıyoruz, sağa doğru ötelediğimizde 2'ye bölüyoruz. Bunu hiçbir zaman unutmayın.

### 2.2 Öteleme sayısı: 1 ya da CL

Shift ve rotate komutlarının hepsinde ikinci operant ya 1'dir ya da CL yazmacıdır. AH'yi iki kez ötelemek için `SHL AH,2` yazılamaz. Instruction set'e bakıldığında oraya 1'den başka bir sabit yazılamadığı görülür. Bunun yerine:

```asm
        MOV  CL,2
        SHL  AH,CL
```

**Soru (hocanın sorusu):** İşlenen AH gibi 8 bitlik bir yazmaçsa CL'nin anlamlı en büyük değeri kaçtır? **Cevap:** 8. Sekiz kez ötelendiğinde bütün anlamlı bitler CF'den geçip kaybolmuştur. Bundan sonra yalnız 0 eklenmeye devam edilir. 200 kez ötelemenin bir anlamı yoktur.

### 2.3 SHR

SHR (Shift Logical Right) diğer yönde çalışır. Soldan 0 girer, en az anlamlı bit CF'ye düşer. İşlenen byte ya da word olabilir.

```text
0 -> [ işlenen ] -> CF
```

Örnek (ekrandan, 00:15:00): `MOV AX,15` ve `SHR AX,1`.

- 15 = 0000 1111b.
- En sağdaki 1 CF'ye gider, CF = 1.
- Diğer bitler bir sağa kayar, en sola 0 girer: 0000 0111b.
- 4 + 2 + 1 = 7.

15'in 2'ye bölümü 7'dir. Bu aşamada kesirli bölme yoktur ve kalan önemsenmez. DIV'de olduğu gibi burada da bölüm elde edilir.

### 2.4 Öteleme komutları neden kullanılır?

**Soru:** Bu komutları neden kullanıyoruz, bir sayıyı neden kaydırmak isteyelim? **Cevap:** Birinci neden çarpma ve bölmedir. İkinci önemli neden, kaydırılan her bitin CF'nin içine düşmesidir. Örneğin "AX'e 62347 değeri geliyor; bunun ikilik gösteriminde kaç tane 1 vardır?" diye sorulabilir. Bunun için bitleri tek tek CF'ye düşürüp saymak gerekir. Bu iş shift ya da rotate komutlarıyla yapılır.

Çarpma ve bölmede hangi komutun seçileceğine instruction set'e bakılarak karar verilir: 2'ye (ya da 4, 8 gibi 2'nin kuvvetlerine) bölmek için DIV kullanıldığında kaç clock cycle sürdüğü ve ne kadar yer kapladığı, aynı işin SHR ile ne kadar sürdüğüyle karşılaştırılır. Çarpma için de MUL ile SHL karşılaştırılır.

## 3. Örnek: sayının tek mi çift mi olduğunu bulma

Soru şudur: `sayi` değişkenindeki değer çift ise AX'e 1, tek ise 0 yazan Assembly kodunu yazınız. (Değişken tanımlama henüz görülmediği için `sayi` adlı bir değişkenin var olduğu kabul edildi.)

### 3.1 Fikir

Bir sayının bitlerinden en sonuncusu 1 ise o sayı kesin olarak tektir. Diğer bütün bitler 2'nin pozitif bir kuvvetiyle çarpılır, bu yüzden onlardan gelen toplam her zaman çifttir. Yalnız en sağdaki bit $2^0 = 1$ ile çarpılır. Son bit 1 ise $1 \times 1$ tek bir katkı verir, 0 ise $0 \times 1 = 0$ olur ve sayı çifttir.

Bir öğrenci çözümü önerdi: sayıyı SHR ile bir kez sağa kaydırmak; CF = 1 olursa sayı tektir.

### 3.2 Kod

Ekranda yazılan çözüm (ekrandan, 00:25:00):

```asm
        SHR  sayi,1      ; en düşük bit CF'ye düşer
        JC   tek         ; ekranda "JCF tek" yazıyor
        MOV  AX,1        ; çift
        JMP  sonuc
tek:    MOV  AX,0        ; tek
sonuc:
```

CF = 1 ise sayı tektir ve `tek` etiketine zıplanır. Zıplanmazsa sayı çifttir, AX'e 1 yazılır ve `JMP sonuc` ile tek kolunun üzerinden atlanır.

Hoca bir uyarı ekledi: SHR'nin bellek operantı alıp almadığı instruction set'te kontrol edilmelidir (`SHR DADDR,1` gibi bir satır olmalıdır). Böyle bir biçim yoksa önce `MOV AX,sayi`, sonra `SHR AX,1` yazılır. 8086'da bu biçim vardır, uyarı yalnız alışkanlık kazanmak içindir.

> **Ders sonrası not:** Ekranda CF'ye göre dallanan komut "JCF" diye yazıldı, hoca da "jump carry flag" diye okudu. 8086'daki komutun adı `JC`'dir (JB ve JNAE ile aynı komuttur).

**Soru:** AX'e atanan 1 ve 0 ters olmadı mı? **Cevap:** Hoca soruyu kendi notuna bakarak yazdığını, 1 ile 0'ın yerinin değişmesinin çözümün mantığını değiştirmediğini söyledi. Soru metnine göre çift ise AX = 1, tek ise AX = 0'dır ve yukarıdaki kod buna uyar.

### 3.3 Yöntemin yan etkisi

Bu yöntemde sayının değeri bozulur. `sayi` 17 olsun. Kod 17'nin tek olduğunu bulur, ama `sayi` artık 17 değil 8'dir. Tek bir sayı önce sağa, sonra sola ötelenirse (önce 2'ye bölüp sonra 2 ile çarpılırsa) aynı sayı geri gelmez: 17 → 8 → 16. Sayının değeri ileride gerekiyorsa bu durum göz önüne alınmalıdır.

## 4. Aritmetik sağa öteleme: SAR

SHL ile SAL aynıdır, ama SHR ile SAR aynı değildir. SAR'da en anlamlı bit sağa kayarken yerinde de kalır. Yani soldan 0 girmez, en anlamlı bitin kendisi tekrarlanır. En az anlamlı bit yine CF'ye düşer.

```text
[MSB tekrarlanır] -> [ işlenen ] -> CF
```

Derste `MOV AH,10101100b` ve `SAR AH,1` örneği yapıldı.

- 1010 1100b.
- En soldaki 1 yerinde kalır ve bir sağa da kopyalanır.
- Sonuç 1101 0110b, CF = 0 (en sağdaki 0 düştü).

<!-- BELİRSİZ: SAR örneğinin değerleri altyazıdan alındı; o anın karesi yok. Sonuç Python ile tutarlı. -->

Bu işlem SHR ile yapılsaydı en başa 0 gelirdi ve sonuç 0101 0110b olurdu. Fark işaretli sayılarda önemlidir: işaretli bir sayıyı 2'ye bölmek için SHR ile sağa kaydırırsak negatif bir sayıyı bölüp pozitif bir sayı elde ederiz. Sayının işaretli olma ihtimali varsa ve sağa kaydırma yapılıyorsa SAR kullanılmalıdır. Beş kez kaydırılsa en anlamlı bit beş kez tekrarlanır. En anlamlı bit 0 ise 0 tekrarlanır, yani pozitif işaret korunur.

## 5. Döndürme komutları: RCL, RCR, ROL, ROR

Öteleme komutlarının sorunu sayının değerinin kaybolmasıdır. Sayıyı bölmek, bitlerini saymak ya da tek mi çift mi olduğuna bakmak istediğimizde değer kaybolur. Bunu telafi etmek mümkündür: tek-çift örneğinde çift sayı geri sola ötelenebilir, tek sayı sola ötelenip bir artırılabilir. Ama bunun yerine döndürme komutları kullanılabilir.

Slayttaki dört komut (ekrandan, 00:30:00):

- RCL: Rotate through Carry Left.
- RCR: Rotate Right through Carry.
- ROL: Rotate Left.
- ROR: Rotate Right.

### 5.1 RCL

RCL'de en anlamlı bit CF'nin içine düşer, CF'nin değeri en az anlamlı bitten işlenenin içine girer. Yani döndürme CF üzerinden gerçekleşir.

```text
CF <- [ işlenen ] <- CF (eski değer)
```

Örnek (ekrandan, 00:35:00): AH = 1011 0101b, CF = 0 iken `RCL AH,1`.

- Birinci adım: en soldaki 1 CF'ye gider. Diğer bitler bir sola kayar. CF'nin eski değeri 0 sağdan girer. Sonuç AH = 0110 1010b, CF = 1.
- Bir kez daha döndürülürse: en soldaki 0 CF'ye gider, CF'deki 1 sağdan girer. Sonuç AH = 1101 0101b, CF = 0.

Birden fazla döndürme yine CL üzerinden yapılır; `RCL AH,2` yazılamaz.

Yeterli sayıda döndürüldüğünde başlangıçtaki sayı geri gelir. Hoca bu sayının kaç olduğunu öğrencilerin bulmasını istedi. Bu komutla bütün bitler tek tek CF'ye gelir. Sayıyı bölmek değil de bitleriyle ilgilenmek ve iş bitince sayıyı bulduğu gibi bırakmak isteniyorsa döndürme komutları daha uygundur.

> **Ek bilgi (derste anlatılmadı):** RCL ve RCR'de CF de halkaya katıldığı için 8 bitlik bir işlenende halka 9 bittir. Bu yüzden başlangıçtaki değer 9 döndürmeden sonra geri gelir. ROL ve ROR'da halka 8 bittir.

**Soru:** İlk başta CF'nin 0 olması başlangıç değeri mi? **Cevap:** Hayır. CF'nin değeri, komut çalışmadan hemen önce CF'de ne varsa odur. Örnekte 0 kabul edildi ama 1 de olabilirdi. Bazı işlerde, örneğin bir sayının 5. bitini 1 yapmak gibi işlerde, başlangıçta CF'ye bilerek 1 koymak gerekir. CF başlangıçta mutlaka 0 olmak zorunda değildir.

**Soru:** Instruction set'te STC diye bir komut gördüm, kullanabilir miyiz? **Cevap:** Instruction set'teki bütün komutlar kullanılabilir. STC (Set Carry Flag) CF'yi 1, CLC (Clear Carry Flag) CF'yi 0 yapar. CF'nin değeri bu şekilde elle belirlenebilir.

### 5.2 RCR ve STC örneği

RCR aynı işi sağa doğru yapar: en az anlamlı bit CF'ye düşer, CF'nin eski değeri en anlamlı bitten girer.

STC'nin kullanımında sık yapılan bir hata vardır. `STC CF,1` gibi bir komut yoktur. STC operant almaz, tek başına yazılır. Açıklama noktalı virgülden sonra yazılabilir.

Örnek (ekrandan, 00:40:00):

```asm
        STC              ; CF = 1
        MOV  BL,11100111b
        MOV  CL,3
        RCR  BL,CL
```

> **Hocanın vurgusu:** Birden fazla rotate yapacaksanız mutlaka CL yazmacı üzerinden yapmanız lazım. Bunu defalarca söylüyorum ama yine de sınavda bunu yapamıyorsunuz.

Adım adım çözüm:

- Başlangıç: BL = 1110 0111b, CF = 1.
- 1. adım: CF'deki 1 en sola girer, en sağdaki 1 CF'ye düşer. BL = 1111 0011b = F3h, CF = 1.
- 2. adım: BL = 1111 1001b = F9h, CF = 1.
- 3. adım: BL = 1111 1100b = FCh, CF = 1.

Sonuç BL = FCh'dir. Hoca sayıları dörtlü gruplar halinde yazmayı alışkanlık edindiğini söyledi: dörtlü bölünce sayı doğrudan onaltılık okunabilir (1111 0011 = F3 gibi).

**Soru:** Başta CF'nin değerine göre sonuç değişir, değil mi? Bu yüzden CF'yi ya 1 yapmamız ya da temizlememiz gerekir. **Cevap:** Evet. CLC ile temizlenseydi soldan 1'ler yerine 0'lar gelirdi.

**Soru:** CF'nin 1 olması bir önceki işlemden kaldığı için mi? **Cevap:** Hayır, STC komutu kullanıldığı için. Bayrakları değiştiren komutlar önceki derste anlatılmıştı; her bayrak olmasa da bazı bayraklar elle 0 ya da 1 yapılabilir. STC, CF'yi 1 yapan komuttur.

### 5.3 ROL ve ROR

ROL ve ROR'da CF üzerinden en az anlamlı bite bir geçiş olmaz. En anlamlı bit doğrudan en az anlamlı bite döner (ROL), ya da tersi (ROR). Çizimde CF yine kutunun yanında yer alır, çıkan bit CF'ye de yazılır (ekrandan, 00:45:00).

```text
RCL:  CF <- [ işlenen ] <- CF      (CF halkanın parçası)
ROL:  CF <- [ işlenen ] <- MSB     (MSB doğrudan LSB'ye döner)
```

İkisi arasındaki temel fark budur. Sağa doğru olan RCR ile ROR arasında da aynı fark vardır.

## 6. Örnek: bir byte'ın bitlerini ters çevirme

### 6.1 Soru

a = 1110 0000b değişkeni verilsin. Değeri 128 + 64 + 32 = 224'tür. Bunun tam tersi 0000 0111b'dir, değeri 4 + 2 + 1 = 7'dir. 224'ten 7'yi elde etmek isteniyor (ekrandan, 00:45:00). Bu işlem bir sayının ikilik gösteriminin tersini (reverse) almaktır: sayı tam ortadan aynalanır.

### 6.2 Kod

Değişkeni işlemek için önce bir yazmaca almak her zaman iyidir. İşlem 8 kez tekrarlanacağı için LOOP ile yapılır ve CX = 8 olur.

```asm
        MOV  AL,a
        MOV  CX,8
L1:     SHR  AL,1        ; AL'nin en sağdaki biti CF'ye düşer
        RCL  AH,1        ; CF'deki bit AH'ye sağdan girer
        LOOP L1
        MOV  a,AH
```

(ekrandan, 00:45:00 ve 00:55:00)

Her turda AL'nin en sağdaki biti SHR ile CF'ye atılır, sonra RCL ile CF'deki değer AH'nin en sağına konur. AH sola doğru dolarken AL'nin bitleri ters sırada AH'ye yerleşir. AH'nin başlangıçta hangi bitleri içerdiği önemli değildir; 8 turun sonunda hepsi CF'ye düşüp kaybolmuştur.

### 6.3 Dört bitle adım adım

Bir öğrenci "rotate left yaptık ama sanki sağa doğru çevirdik" diye sordu. Hoca bunu dört bitlik bir nibble üzerinden yeniden gösterdi (ekrandan, 00:55:00). AL = 1110, AH = ????:

| Tur | SHR sonrası AL | CF | RCL sonrası AH |
|---|---|---|---|
| 1 | 0111 | 0 | ???0 |
| 2 | 0011 | 1 | ??01 |
| 3 | 0001 | 1 | ?011 |
| 4 | 0000 | 1 | 0111 |

Bitler her seferinde sağdan girip sola doğru kayar. 1110'un tersi 0111 olur.

### 6.4 Soru-cevaplar

**Soru:** Kodda CX'e 8 dedik ama sonra CX'i kullanmadık. L1 satırında CX'i mi kullanacaktık? **Cevap:** LOOP komutu kullanılıyorsa CX mutlaka gereklidir. Döngünün kaç kez döneceğini CX söyler. LOOP her çalıştığında önce CX'i bir azaltır, CX sıfır değilse etikete zıplar. CX 8, 7, 6, ..., 1 olur; 0 olunca zıplamaz ve alttan devam eder. Hoca bu sorunun LOOP'un iyi anlaşılmadığını gösterdiğini söyledi.

**Soru:** SHR'yi 5 kez kullansaydık sıfırlar yine başa geleceği için aynı sayıyı elde etmez miydik? **Cevap:** Bu yalnız bu sayı için doğrudur. Sayının sağında bir 1 olsaydı sürekli 0 eklenirken o 1 kaybolurdu. Değişkenin değeri kullanıcıdan ya da programın akışından gelir, önceden bilinmez. Kod her girdi için çalışmalıdır; "kullanıcı 17 girerse çalışır, girmezse çalışmaz" denemez.

**Soru:** LOOP'un başlangıcını SHR'nin olduğu satıra koymuştuk; her seferinde bir kez öteleyip CF'dekini mi kullanıyor? **Cevap:** Evet, bu komut CF üzerinden çalışır. Burada ROL kullanılamazdı, çünkü CF'nin içindeki değer içeri alınmak isteniyor. Kullanılacak döndürme komutunun hangisi olduğu doğru seçilmelidir.

**Soru:** Bu işlemden önce AH'yi sıfırlamak gerekir mi? **Cevap:** Gerekmez. AH'ye her seferinde CF'den bir bit konur, başlangıç değeri önemli değildir. AH'nin eski değeri kaybedilmek istenmiyorsa yığına atılmalıdır. Hoca bir karışıklığa da dikkat çekti: `MOV CL,8` ve `RCL AH,CL` yazılırsa AH kendi üzerinden döndürülür. Buradaki kodda ise CF'yi her turda SHR ayarlar, RCL o biti içeri alır.

## 7. Katar komutları: MOVSB ve REP öneki

Molanın ardından üçüncü haftanın konuları bitirildi ve dördüncü haftanın konularına geçildi. Bu kısımda katar (string) komutları, farklı boyutlarda tip dönüştürme yapan komutlar ve yığınla ilgili komutlar ele alındı. Katar, string'in Türkçesidir. S ile biten komutların (MOVS, CMPS, SCAS, LODS, STOS) her birinin byte (…B) ve word (…W) biçimi vardır.

### 7.1 MOVSB'nin çalışması

Bellek byte organizasyonunda çizildi; her kutu bir byte'tır ve adresler birer birer artar. Ekrandaki bellekte (ekrandan, 01:20:00):

| Adres | Değer | Etiket |
|---|---|---|
| 0203h | 05h | |
| 0202h | 27h | |
| 0201h | 21h | |
| 0200h | 14h | yeniyer |
| ... | ... | |
| 0003h | 45h | |
| 0002h | 53h | |
| 0001h | 51h | |
| 0000h | 41h | eskiyer |

Amaç `eskiyer`in gösterdiği yerden 4 byte alıp `yeniyer`in gösterdiği yere yazmaktır. Bu, bir katarı (ör. bir kelimeyi) bir yerden başka bir yere kopyalamak gibidir.

MOVSB'nin yaptığı işlem:

$$[ES:DI] \leftarrow [DS:SI]$$

Data segment içinde SI'nın gösterdiği yerdeki bir byte alınır, extra segment içinde DI'nın gösterdiği yere kopyalanır. Extra segment ayrıca ayarlanmadıysa, ES ile DS aynı yeri gösterir, yani ikisi de data segmenttir. MOVSW aynı işi bir kerede bir word kopyalayarak yapar.

### 7.2 Yön bayrağı (DF)

Kopyalama birden fazla byte için yapılacağına göre adreslerin hangi yönde ilerleyeceği belirlenmelidir. Bunu yön bayrağı (Direction Flag) belirler:

- DF = 0 (CLD, Clear Direction Flag): adres artar.
- DF = 1 (STD, Set Direction Flag): adres azalır.

Kaynak ve hedefte aynı yön kullanılır: birinde artan, öbüründe azalan adres olamaz.

### 7.3 Kod

```asm
        LEA  SI,eskiyer  ; eskiyer'in etkin adresi SI'ya
        LEA  DI,yeniyer  ; yeniyer'in etkin adresi DI'ya
        MOV  CX,4        ; 4 byte kopyalanacak
        CLD              ; DF = 0, adresler artar
        REP  MOVSB
```

(ekrandan, 01:20:00)

İşlem sonunda 0200h–0203h adreslerine sırasıyla 41h, 51h, 53h, 45h yazılır.

MOVSB tek seferde bir byte taşır. CX'i 4 yapmak, komutun 4 kez çalışacağı anlamına gelmez. Komutun önüne REP (repeat) öneki konmalıdır. REP, LOOP'un özel bir hali gibidir: önüne konduğu komutu CX'in değeri kadar tekrarlar. CX 8 olsaydı işlem 8 kez yapılırdı.

**Soru:** REP'i yalnız MOVSB için mi kullanıyoruz? **Cevap:** Hayır, başka komutlarla da kullanılabilir; farklı biçimleri de vardır. Ama her komutla kullanılamaz. Bu derste kullanılabildiği birkaç komut daha görüldü.

**Soru:** Bu kodda adresi her seferinde 1 artıran kısım nerede, MOVSB'nin içinde mi? **Cevap:** Evet. MOVSB DF'ye bakar: DF = 0 ise adresi artırarak, DF = 1 ise azaltarak ilerler.

Hoca bu soruya bağlı olarak "can alıcı" bir soru sordu: yeni yer çizimde işaret ettiği başka bir yerde olsaydı, yani kopyalanan bölge kendi üzerine yazacak şekilde olsaydı ne yapmak gerekirdi? Cevabı öğrencilere bıraktı (Örnek Sorular, Soru 7).

## 8. CMPSB ve REPE öneki

CMPSB (Compare String Byte) ve CMPSW, CMP komutunun katar biçimidir:

$$[DS:SI] - [ES:DI]$$

Çıkarma yapılır ama sonuç hiçbir yere yazılmaz, yalnız bayraklara yansır. Extra segment yoksa DS ve ES yine aynı yeri gösterir. DF = 0 ise adresler artar, DF = 1 ise azalır.

Kullanım alanı iki diziyi ya da iki katarı karşılaştırmaktır. Örneğin kullanıcının girdiği e-posta adresinin sistemde kayıtlı adresle aynı olup olmadığı bu şekilde kontrol edilebilir.

```asm
        LEA  SI,dizi1
        LEA  DI,dizi2
        MOV  CX,10       ; 10 karakter karşılaştırılacaksa
        CLD              ; ya da STD, işaretçilerin yönüne göre
        REPE CMPSB
```

REPE (repeat while equal) "eşit olduğu sürece devam et" demektir. Derste 12 karakterlik iki katar örneği verildi; katarlardan birinin dördüncü karakteri E, diğerininki A idi. İlk üç karakter eşit olduğu için tekrar sürer, adres her turda bir artar. Dördüncü karakterde eşitlik bozulunca tekrar biter ve program bir sonraki satırdan devam eder. Eşitlik olup olmadığı, CX'in sıfıra inip inmediğine bakılarak anlaşılabilir: CX sıfır değilse katarlar arasında fark bulunmuştur.

REP, REPE ve REPNE gibi eklere önek denir. CMPSB gibi komutlarla çok sık kullanılırlar.

## 9. SCASB ve REPNE öneki

SCASB (Scan String Byte) ve SCASW, AL (ya da AX) ile ES:DI'nın gösterdiği yerdeki byte'ı karşılaştırır:

$$AL - [ES:DI]$$

CMPSB'de bellekteki iki yer karşılaştırılıyordu; SCASB'de AL ile bellekteki bir yer karşılaştırılır. Sonuç yine bayraklara yansır.

**Soru:** SI ve DI word tipinde, AL'den nasıl çıkarılıyor? **Cevap:** Komut "scan string byte"tır. DI'nın kendisi değil, gösterdiği adresteki bir byte AL'den çıkarılır.

Ekrandaki bellek (ekrandan, 01:30:00), `email` işaretçisi 0201h'yi gösteriyor:

| Adres | Değer |
|---|---|
| 020Ch | 6Dh |
| 020Bh | 6Fh |
| 020Ah | 63h |
| 0209h | 2Eh |
| 0208h | 43h |
| 0207h | 46h |
| 0206h | 40h |
| 0205h | 61h |
| 0204h | 6Dh |
| 0203h | 75h |
| 0202h | 79h |
| 0201h | 55h |

Bir girdinin e-posta adresi olup olmadığına bakmak için içinde `@` karakteri geçip geçmediği aranır. `@`'nin ASCII karşılığı 40h'dir.

```asm
        LEA  DI,email
        MOV  CX,12
        CLD              ; adresler yukarı doğru artıyor
        MOV  AL,'@'      ; ya da MOV AL,40h
        REPNE SCASB
```

AL'ye karakter tırnak içinde de verilebilir. Burada REPE kullanmanın anlamı yoktur; REPNE (repeat while not equal) "eşit olmadığı sürece karşılaştır" demektir. 55h, 79h, 75h, 6Dh, 61h sırayla 40h ile karşılaştırılır, hiçbiri eşit değildir. 0206h'deki 40h eşit olunca tekrar biter.

> **Hocanın vurgusu:** Derste bütün örneklerde adresler yukarı doğru artarak çiziliyor. Sınavda ise adresler azalan biçimde de veriliyor (201h, 200h, 1FFh gibi) ve herkes burada yanılıyor. Adresin hangi yönde değiştiğine dikkat edin; adres artıyorsa CLD, azalıyorsa STD gerekir.

## 10. LODSB ve STOSB

Bu iki komut ayrıntılı anlatılmadı, çünkü önceki üç komutla çalışma mantığı aynıdır. İkisinin de word biçimi (LODSW, STOSW) vardır (ekrandan, 01:35:00):

- LODSB (Load String Byte): $AL \leftarrow [DS:SI]$. DS:SI'nın gösterdiği byte AL'ye alınır. MOV gibi bir atamadır.
- STOSB (Store String Byte): $[ES:DI] \leftarrow AL$. AL'nin içeriği ES:DI'nın gösterdiği yere yazılır.

LODSB bellekten AL'ye bir değer alıp sonra AL'yi kontrol etmek için, STOSB ise üretilen bir sonucu belleğe sürekli yazmak için kullanılır. İkisi de REP önekleriyle birlikte kullanılabilir.

## 11. Tip dönüştürme: CBW ve CWD

### 11.1 CBW

CBW (Convert Byte to Word), AL'yi AX'e genişletir (ekrandan, 01:40:00). Operant almaz. `CBW BL` yazıp BL'yi BX'e genişletmek gibi bir kullanım yoktur; komut yalnız AL üzerinde çalışır.

AL'yi AX'e genişletmek için AH'yi sıfırlamak yetmez. AL = 1000 1111b olsun. En anlamlı biti 1 olduğu için bu işaretli, yani negatif bir sayıdır. AH sıfırlanırsa negatif sayı AX'e pozitif olarak taşınmış olur. CBW ise işaret bitini tekrarlayarak genişletir:

```text
AL = 1000 1111b
AX = 1111 1111 1000 1111b   (AH = FFh)
```

> **Hocanın vurgusu:** Bu soruyu her yıl sınavda soruyoruz ve her yıl yaklaşık yüzde 20 civarında öğrenci doğru yapıyor. Lütfen dikkatli olun.

> **Ders sonrası not:** Ekranda bu sayının karşılığı "−17" diye yazıldı. Hoca da değeri yalnız negatif bir sayı göstermek için seçtiğini söyledi. İkiye tümleyen gösteriminde 1000 1111b = 8Fh = −113'tür; genişletilmiş FF8Fh de −113'tür (Python ile doğrulandı). Değer korunur.

CBW kullanmadan aynı iş elle de yapılabilir. Önce en anlamlı bite bakılır: bir kez döndürülüp CF'ye atılabilir ya da bit düzeyinde test yapan TEST komutu kullanılabilir. Bit 0 ise AH = 00h, 1 ise AH = FFh yapılır (bütün bitler 1). Yani CBW komutu kendi kodumuzla da gerçeklenebilir.

### 11.2 CWD

CWD (Convert Word to Double word) da operant almaz. AX'i DX:AX ikilisine genişletir: $DX:AX \leftarrow AX$.

**Soru:** CBW'de AL'deki sayının değeri değişiyor mu, çünkü başa sıfır gelmiyor? **Cevap:** Değişmez. Sayı yalnız daha büyük bir yazmaca alınır; −17 ise yine −17'dir. Örneğin bir sıcaklık değeri AL'ye alınmış olsun. Değerin −128 ile +127 arasında olduğu bilinir, ama 5 ile çarpılması gerekir. Sonuç bir byte'a sığmayabileceği için önce AX'e genişletilir, sonra çarpma yapılır. Bu genişletmede sayının değeri değişmez.

## 12. Yığın komutları: PUSH ve POP

### 12.1 Temel çalışma

PUSH ve POP daha önce görülmüştü ama bir kez daha anlatıldı (ekrandan, 01:45:00). Yığın word organizasyonunda çalışır: bitler 0'dan 15'e kadar numaralanır ve yığına atılan her şeyin boyutu bir word'dür.

PUSH ve POP'un alabileceği operantlar:

- Bellek adresi (DADDR),
- Word yazmaç (instruction set'teki gösterimle "reg W" / "RW"),
- Segment yazmacı (SR).

Byte yazmaç (ör. AL) PUSH/POP ile kullanılamaz.

Ekrandaki örnek:

```asm
        MOV  AX,2
        PUSH AX          ; yığın: 2
        SHR  AX,1        ; AX = 1
        PUSH AX          ; yığın: 2, 1
        POP  BX          ; BX = 1, yığın: 2
        ADD  BX,7        ; BX = 8
        PUSH BX          ; yığın: 2, 8
        POP  sayi        ; sayi = 8
```

PUSH ile atılan her yeni değer bir öncekinin üstüne gelir; yığın adresi azalarak büyür. PUSH AX ile atılan bir değerin mutlaka POP AX ile alınması gerekmez; POP BX ile başka bir yazmaca, POP sayi ile bir değişkene alınabilir.

### 12.2 Yığınla dizi ters çevirme

Dört elemanlı bir dizi 1, 2, 3, 4 olsun. Elemanlar sırayla yığına atılıp sonra geri çekilirse dizi ters çevrilmiş olur. Köşeli parantez içinde indis yazılarak bellek operantı kullanılabilir.

```asm
        XOR  SI,SI
        MOV  CX,4
L1:     PUSH dizi[SI]
        INC  SI
        LOOP L1

        XOR  SI,SI       ; SI yeniden 0
        ; (burada hata var, aşağıya bakın)
L2:     POP  dizi[SI]
        INC  SI
        LOOP L2
```

İlk blokta dizinin 0., 1., 2. ve 3. elemanları yığına atılır. İkinci blokta POP ile dizinin 0. elemanına en son atılan 4 alınır, sonra 1. elemanına 3 alınır. Böylece dizi 4, 3, 2, 1 olur. İkinci blok ayrı bir kod parçası olduğu için etiketi L2'dir; aynı kodda iki kez L1 kullanılamaz.

Hoca koddaki hatayı sordu. **Soru (öğrenci önerisi):** SI'yı artırmak yerine azaltmamız gerekmez mi? **Cevap:** Hayır. Değerler bu sırayla konduğu için SI artırılarak alınırsa dizinin 0. elemanı 4 olur, istenen de budur. Azaltılırsa hepsi aynı yerine döner. Doğru cevap bir başka öğrenciden geldi: ikinci döngüye girmeden önce CX yeniden 4 yapılmalıdır. LOOP, CX'i azaltarak 0'a indirmiştir. Bu yüzden ikinci döngüden önce uygun bir yerde `MOV CX,4` yazılmalıdır.

> **Ders sonrası not:** Hoca bu örnekte indisi `INC SI` ile artırdı. PUSH ve POP yalnız word ile çalıştığı için dizi büyük olasılıkla word tanımlı olmalıdır. O durumda, bu dersin sonundaki selection sort örneğinde anlatıldığı gibi SI 2'şer artırılmalıdır (`ADD SI,2`). Dizinin tipi bu örnekte konuşulmadı.

<!-- BELİRSİZ: Dizi ters çevirme kodu altyazıdan kuruldu; o anın tam karesi yok (01:45:00 karesinde yalnız başlangıcı görünüyor). -->

## 13. Bayrakları yığına ve AH'ye alma: PUSHF, POPF, LAHF, SAHF

### 13.1 PUSHF ve POPF

PUSHF'deki F, flags'tan gelir (ekrandan, 01:50:00). Bu komut bayrakların değerlerini, yani program durum sözcüğünü (PSW) yığına koyar. PSW zaten bir word olduğu için yığına sığar. POPF bu değeri yığından alıp bayraklara geri yazar. Bir işlem yapılacak ama bayrakların etkilenmesi istenmiyorsa önce PUSHF ile bayraklar saklanır, işlem yapılır, sonra POPF ile geri alınır.

### 13.2 LAHF ve SAHF

Bayrakların değerleri üzerinde işlem yapmak için onları bir yazmaca almak gerekir. LAHF (Load AH with Flags) bayrakları AH'ye alır.

Akla şu soru gelmelidir: 9 bayrak var, AH ise 8 bitlik bir yazmaç; 9 bayrak 8 bite nasıl sığar? Cevap: LAHF bayrakların hepsini almaz. Yalnız beş bayrak AH'ye girer (ekrandan, 01:55:00):

| Bit | 7 | 6 | 5 | 4 | 3 | 2 | 1 | 0 |
|---|---|---|---|---|---|---|---|---|
| Bayrak | SF | ZF | - | AF | - | PF | - | CF |

DF, IF gibi bayraklar AH'ye girmez. Bayraklar üzerinde istenen işlem yapıldıktan sonra SAHF (Store AH into Flags) ile AH'deki değerler bayraklara, yani PSW'ye geri yazılır. Bunun için AH, SF en başta ve PF kendi yerinde olacak şekilde oluşturulmalıdır.

### 13.3 Örnek: diğer bayraklara dokunmadan ZF'nin tümleyeni

Soru (ekrandan, 01:55:00): Diğer bayraklara dokunmadan ZF değerinin tümleyenini (complement) alalım. Tümleyen, 0 ise 1, 1 ise 0 yapmaktır.

Bir öğrenci bayrakları yığına atıp ZF'ye ulaşana kadar çekmeyi, tümleyenini alıp geri koymayı önerdi. Hoca bayrakların yığına atılması fikrini doğru buldu: ilk adım `PUSHF`'tir. Ardından bayraklar `LAHF` ile AH'ye alınır.

AH = 1001 1010b olsun: SF = 1, ZF = 0, AF = 1, PF = 0, CF = 0. Yalnız bit 6 (ZF) değiştirilmek isteniyor.

Bunun yolu XOR'dur. Bir biti 0 ile XOR'lamak o biti korur (1 XOR 0 = 1, 0 XOR 0 = 0). 1 ile XOR'lamak ise biti tersine çevirir (0 XOR 1 = 1, 1 XOR 1 = 0). Yalnız bit 6'sı 1 olan maske 0100 0000b = 40h'dir.

```text
  1001 1010   (AH)
⊕ 0100 0000   (40h)
  1101 1010   (yalnız ZF değişti)
```

Tam kod:

```asm
        PUSHF            ; bütün bayrakları sakla
        LAHF             ; SF, ZF, AF, PF, CF -> AH
        XOR  AH,40h      ; ZF'nin tümleyeni
        POPF             ; AH'ye girmeyen bayrakları geri yükle
        SAHF             ; AH'yi bayraklara yaz
```

<!-- BELİRSİZ: Kodun son iki satırı (POPF, SAHF) altyazıdaki anlatımdan kuruldu; bu satırların karesi yok. -->

Hoca önemli bir noktaya dikkat çekti: 9 bayrak saklanıyor; AH ile yapılan işlemde 4 bayrağa hiç dokunulmuyor, yalnız biri değiştiriliyor. AH'ye girmeyen diğer bayraklar önce yığından POPF ile çekilir, sonra AH'nin değeri SAHF ile bayraklara yazılır.

Öğrencinin önerdiği gibi beş kez yığına atıp üç kez çekmek, tümleyen almak, bölmek ya da artırmak gibi farklı yollar da düşünülebilir. Ama iş etkili yapılmak isteniyorsa doğru komut bilinmelidir.

> **Hocanın vurgusu:** Bitlerin bir şeyini değiştirecekseniz ya da işlemi bitler üzerinden yürütecekseniz genelde AND, OR, XOR gibi mantıksal komutları kullanmayı tercih etmeniz lazım.

**Soru:** 9 bayrağı yığına attık ama dördünü kullanmadık; içeri alıp tekrar çıkarmaya gerek var mıydı? **Cevap:** Vardı. AH'de bulunmayan bir bayrak düşünülsün (hoca örnek olarak DF'yi verdi). XOR komutu, instruction set'te görüleceği gibi bayrakları etkileyen bir komuttur. XOR'dan sonra AH'de saklanmayan bir bayrak değişebilir. Kullanılan komut bayrakları değiştirmeseydi buna gerek olmazdı. Ama kullanılacak komutların neredeyse hepsi bayrakları değiştirdiği için AH'de saklanamayan bayraklar da mutlaka yığında saklanmalıdır.

> **Ek bilgi (derste anlatılmadı):** 8086'da XOR; CF ve OF'yi sıfırlar, SF, ZF ve PF'yi sonuca göre ayarlar. DF, IF ve TF'yi değiştirmez. Bu örnekte POPF'nin asıl koruduğu bayrak AH'ye girmeyen ve XOR'un değiştirdiği OF'dir.

## 14. Örnek: bir byte'taki 1 bitlerini sayma

İkinci moladan sonra yönlendirme komutlarıyla ilgili sorular soruldu ve örneklere geçildi. Soru: Verilen 1 byte'taki bitleri sayan ASM kodunu yazalım (ekrandan, 02:15:00). Byte'ta beş tane 1 varsa sonuç 5, üç tane varsa 3 olmalıdır.

### 14.1 Hazırlık

Bir şey sayılacaksa önce sayaç sıfırlanır. Sayaç olarak BL seçildi ve `XOR BL,BL` ile sıfırlandı. Alternatifleri `MOV BL,0` ya da `SUB BL,BL`'dir. Performans açısından XOR sıfırlamada bir tık daha iyidir.

Byte AH'de tutulur: `MOV AH,55h`. 55h = 0101 0101b'dir (her dörtlü 5'tir). İçinde dört tane 1 vardır, yani sonuç 4 olmalıdır.

### 14.2 Sürüm 1: JNC ile

İşlem bütün byte için, yani 8 kez yapılacağı için LOOP kullanılır ve CX = 8 olur. SHL ile en soldaki bit CF'ye düşürülür. CF 0 ise sayaç artırılmaz, 1 ise artırılır.

```asm
        XOR  BL,BL
        MOV  CX,8
        MOV  AH,55h
L1:     SHL  AH,1
        JNC  devam       ; CF = 0 ise artırma
        INC  BL          ; CF = 1 ise say
devam:  LOOP L1
```

(ekrandan, 02:15:00)

Sağa ya da sola öteleyerek saymak fark etmez, ama bazı yollar diğerlerinden daha etkili olabilir.

### 14.3 Sürüm 2: ADC ile, dallanmasız

CF ile birlikte toplama yapan ADC komutu kullanılabilir.

```asm
        XOR  BL,BL
        MOV  CX,8
        MOV  AH,55h
L1:     SHL  AH,1
        ADC  BL,0        ; BL <- BL + 0 + CF
        LOOP L1
```

(ekrandan, 02:20:00)

0 toplamada etkisiz eleman olduğu için `ADC BL,0` yalnız CF'yi BL'ye ekler. Hiç dallanma olmadan problem çözülmüş olur.

### 14.4 Sürüm 3: while ile erken çıkış

Sayı 1000 0000b ya da 0000 0001b gibi olsun. Ötelendikçe sayı 0 olur ve 0 olduktan sonra saymaya devam etmenin anlamı yoktur. Bu yüzden her turda önce AH'nin 0 olup olmadığı kontrol edilir. Bu artık bir for değil while yapısıdır.

```asm
        XOR  BL,BL
        MOV  AH,55h
L1:     CMP  AH,0
        JE   cikis       ; AH = 0 ise iş bitti
        SHL  AH,1
        ADC  BL,0
        JMP  L1
cikis:
```

(ekrandan, 02:20:00)

Hoca bu sürümün bellekte daha az yer kapladığını ve daha az komutu olduğunu söyledi.

**Soru:** Son örneği bir daha açıklayabilir misiniz? **Cevap:** AH = 1000 0000b olsun. İlk turda `CMP AH,0` eşit değildir. SHL ile en soldaki 1 CF'ye düşer, AH = 0000 0000b olur. `ADC BL,0` ile BL = 1 olur. `JMP L1` ile başa dönülür. `CMP AH,0` artık eşittir, `JE cikis` ile çıkılır. Sonuç BL = 1'dir. AH başta 0 ise doğrudan çıkılır ve BL = 0 kalır.

### 14.5 Hangi çözüm daha iyi?

Bir problemin birden fazla çözümü olabilir. Hangisinin seçileceği beklentiye bağlıdır:

- Bellek çok kısıtlıysa, biraz uzun sürse de daha az yer kaplayan komutlar seçilir.
- Seyrek (sparse) veride, yani 0'ların çok, 1'lerin az olduğu bir word'de, sayı 0 olunca saymayı bırakan çözüm daha etkilidir.
- Sayının küçük olduğu, 1'lerin düşük anlamlı nibble'da olduğu biliniyorsa sağa, yüksek anlamlı tarafta olduğu biliniyorsa sola ötelemek daha etkilidir.

**Soru:** Son örnekte yanlış tarafa doğru ötelersek sürekli kontrol yapacağı için etkinlik bozulmaz mı? **Cevap:** Sayıdaki 1'in nerede olduğu önceden bilinmez, bu yüzden "yanlış taraf" diye bir şey yoktur. En kötü durumda (bütün bitler 1) 8 kez ötelenir; diğer iki çözüm de zaten 8 kez öteler. Ek olarak CMP'nin kaç clock cycle sürdüğü de hesaba katılmalıdır. En kötü durumda döngü içinde bu çözümde 5, ikinci çözümde 3, birinci çözümde 4 satır vardır. Hoca bunun en iyi çözüm olduğunu söylemediğini, elinizdeki veriye göre karar vermek gerektiğini ve bu yüzden üç çözümü birden gösterdiğini belirtti. Üçü de doğru çözümdür.

**Soru:** Son çözümde ötelemeden sonra CF'nin değeri değişmeyecek mi? **Cevap:** SHL'de en anlamlı bit her seferinde CF'ye gider ve sağdan 0 girer. Bir döndürme yoktur; CF her ötelemede yeni çıkan bitle ezilir.

**Soru:** AH yerine farklı bir yazmaç tercih edilemez miydi? **Cevap:** Edilebilir; örneğin AL kullanılabilir. Sayaç BL olduğu için yalnız BL tercih edilemez. AH ve AL ayrı yazmaçlardır ve ikisi bir araya gelerek AX'i oluşturur. Örneğin `MOV AH,12h` ve `MOV AL,17h`'den sonra AX = 1217h olur.

## 15. Örnek: selection sort

### 15.1 Akış diyagramı

Selection sort (seçmeli sıralama) yazıldı. Karmaşık bir iş yapılıyorsa önce akış diyagramı çizilir, sonra kod onun üzerinden yazılır. Akış diyagramının nasıl daha iyi çizileceği başka bir dersin konusudur; bu derste diyagram üzerinden Assembly kodu yazılır. Hoca akış diyagramlarının düzgün çizilmesini, hangi kolun nereye bağlandığının görülmesini istedi.

Ekrandaki diyagram (ekrandan, 02:30:00) metin olarak:

```text
START
  |
n, dizi[n]
  |
for i <- 0 .. n-2 (adım 1)  ----(bitti)----> STOP
  |
min <- i
  |
for j <- i+1 .. n-1 (adım 1)  ----(bitti)----> swap ---> dış döngüye
  |
dizi[j] < dizi[min] ?
  |-- T --> min <- j --> iç döngüye
  |-- F -----------------> iç döngüye

swap: tmp <- dizi[i]
      dizi[i] <- dizi[min]
      dizi[min] <- tmp
```

### 15.2 Yazmaç seçimi

Hangi değişken için hangi yazmacın kullanılacağı akış diyagramının üzerine yazılır:

- i bir indis olduğu için SI.
- Dış döngü sayısı için CX.
- j de bir indis olduğu için DI.
- min için BX.
- Aradaki işler için AX.

tmp için ayrı bir değişkene gerek yoktur, çünkü swap işleminin Assembly'de doğrudan bir karşılığı vardır: XCHG (exchange). Dizi word ve işaretli kabul edildi (ekrandan, 02:45:00). Kullanıcıdan okuma ve program iskeleti henüz görülmediği için yalnız döngülerin bulunduğu kısım yazıldı. İç içe iki for döngüsü olduğu için ikisi de CX kullanacaktır; bunun nasıl çözüleceği aşağıda görülür.

### 15.3 Kodun kurulması

Dış döngü:

- SI = 0 yapılır: `XOR SI,SI`.
- i, 0'dan n−2'ye kadar sayar; bu n−1 kezdir. Bu yüzden `MOV CX,n` ve ardından `DEC CX` yazılır. **Soru:** Diyagramda n−2 yazıyor, siz biraz azalttınız? **Cevap:** CX'te değerin kendisi değil döngünün kaç kez döneceği tutulur. 0'dan n−2'ye kadar sayan döngü n−1 kez döner.
- min ← i: `MOV BX,SI`.
- İç döngü kendi CX değerini kullanacağı için dış döngünün CX'i saklanır: `PUSH CX`.

İç döngünün hazırlığı:

- j ← i+1: `MOV DI,SI` ve `ADD DI,2`. Burada 1 değil 2 eklenir. Dizi word tanımlı olduğu için her eleman 2 byte'tır; bir sonraki eleman 2 byte sonra, ondan sonraki 4 byte sonra başlar. Diyagramdaki +1 "bir sonraki eleman" anlamındadır.
- İç döngünün sayısı i'ye bağlıdır. SI byte uzaklığı tuttuğu için önce 2'ye bölünüp eleman indisine çevrilir: `MOV DX,SI`, `SHR DX,1`. Örneğin SI = 16 ise 16 / 2 = 8, yani 8. eleman işleniyordur.
- Sonra `MOV CX,n` ve `SUB CX,DX` ile CX hesaplanır.

İç döngünün gövdesi:

- `CMP dizi[DI],dizi[BX]` yazılamaz. CMP'nin iki tarafı da bellek (DADDR) olamaz. Biri önce bir yazmaca alınır: `MOV AX,dizi[DI]`, `CMP AX,dizi[BX]`.
- Dizi işaretli olduğu için işaretli dallanma kullanılır. Koşul "küçükse"dir; tersi "büyük eşitse"dir. Büyük eşitse yanlış koluna zıplanır: `JGE falsekol`.
- Küçükse min ← j: `MOV BX,DI`. Hoca önce burada yanlışlıkla i yazdı, bir öğrencinin uyarısıyla j (DI) olarak düzeltti.
- j'yi bir sonraki elemana geçirmek için DI'ya 2 eklenir: `ADD DI,2`.
- `LOOP ic_don`.

Dış döngüye dönüş ve swap:

- İç döngüden çıkınca dış döngünün CX'i hemen geri alınır: `POP CX`.
- XCHG'nin de iki tarafı bellek olamaz. Bu yüzden swap üç satırda yapılır: `MOV AX,dizi[SI]`, `XCHG AX,dizi[BX]`, `MOV dizi[SI],AX`. XCHG'den sonra AX'te dizi[min] vardır, dizi[min]'de ise eski dizi[i] vardır. AX'teki değer dizi[i]'ye yazılır.
- i'yi bir artırmak için SI'ya 2 eklenir: `ADD SI,2`.
- `LOOP dis_don`.

> **Hocanın vurgusu:** Bir döngüden çıkıp diğer döngüye düştüğünüzde hemen onun CX'ini geri kurun. Bunu hiçbir zaman unutmayın.

### 15.4 Tam kod

Ekrandaki son hal (ekrandan, 02:45:00):

```asm
        XOR  SI,SI
        MOV  CX,n
        DEC  CX              ; dış döngü n-1 kez
dis_don:
        MOV  BX,SI           ; min <- i
        PUSH CX
        MOV  DI,SI
        ADD  DI,2            ; j <- i+1
        MOV  DX,SI
        SHR  DX,1            ; DX = i (eleman indisi)
        MOV  CX,n
        SUB  CX,DX           ; iç döngü sayısı
ic_don: MOV  AX,dizi[DI]
        CMP  AX,dizi[BX]
        JGE  falsekol
        MOV  BX,DI           ; min <- j
falsekol:
        ADD  DI,2
        LOOP ic_don
        POP  CX
        MOV  AX,dizi[SI]
        XCHG AX,dizi[BX]
        MOV  dizi[SI],AX
        ADD  SI,2
        LOOP dis_don
```

<!-- BELİRSİZ: "falsekol" etiketinin yeri karede görünmüyor; akış diyagramındaki yanlış kolunun bağlandığı yere göre ADD DI,2 satırına konuldu. -->

> **Ders sonrası not:** İç döngü j = i+1'den n−1'e kadar, yani n−1−i kez dönmelidir. Koddaki `MOV CX,n` ve `SUB CX,DX` ise CX = n−i verir (hoca bunu "artı birler birbirini götürüyor" diye açıkladı ve sözlü örneğinde de bir fazla saydı). Bu durumda iç döngü her turda dizinin bir eleman ötesini de karşılaştırır ve oradaki değer küçükse diziye taşınır. `SUB CX,DX`'ten sonra `DEC CX` eklenmelidir. Python ile yapılan benzetimde, dizinin hemen ardındaki bellekte küçük bir değer varken ekrandaki sürüm o değeri dizinin içine aldı; `DEC CX` eklenmiş sürüm diziyi doğru sıraladı.

Bu örnekte öğrenilen komutlar bir arada kullanıldı: karşılaştırma, iç içe for döngüleri ve yığından değer alıp verme. Hoca, selection sort anlaşıldıysa bubble sort'un da yazılabileceğini söyledi.

### 15.5 İndisin 2'şer artması üzerine soru

**Soru:** `ADD DI,2` dedik; bu DI'nın adresini değil değerini 2 artırmaz mı? **Cevap:** Evet, DI'nın değerini 2 artırır. DI bir yazmaçtır ve bir adresi yoktur; bir şeyin adresi olabilmesi için değişken olması gerekir. DI'nın değeri zaten bir adres gösterir, bu yüzden değeri 2 artırılır.

Hoca bunu word tanımlı bir diziyle gösterdi (ekrandan, 02:50:00). Dizi ABCDh, DEFAh, 1234h, FFFFh olsun. Her eleman 2 byte olduğu için elemanların başlangıç uzaklıkları 0, 2, 4, 6'dır (dizinin sonu 8). SI = 0 iken birinci eleman, SI = 2 iken ikinci eleman gösterilir.

Yüksek seviyeli dillerde dizi short (2 byte) tanımlıysa i bir artırıldığında arka planda gösterilen adres 2 artar; int (4 byte) tanımlıysa 4 artar. Bu ayrıntı derleyici tarafından gizlenir. Assembly'de ise dizi byte tanımlıysa indis birer birer, word tanımlıysa ikişer ikişer, double word tanımlıysa dörder dörder artırılmalıdır, çünkü bir sonraki eleman o kadar byte sonraki adrestedir.

**Soru:** Dizinin word olduğunu burada tanımladık mı, yoksa kabul mü ettik? **Cevap:** Kabul ettik. Değişken tanımlama kısmı ilerleyen haftalarda görülecek; burada dizinin yukarıda tanımlandığı varsayıldı ve yalnız ilgili kesit yazıldı.

## 16. Kodu Visual Studio'da deneme

Hoca isteğe bağlı bir alıştırma önerdi: önceki derste Visual Studio'da satır içi Assembly (inline asm) ile kod yazıp çalıştırılmıştı. Bu selection sort kodu da aynı şekilde çalıştırılabilir. Yukarıda short tanımlı bir dizi tanımlanır ve kod yazılıp çalıştırılır. Hocanın tavsiyesi, videoyu akış diyagramının çizildiği yerde durdurup kodu önce kendi başına yazmaktır.

Dikkat edilmesi gereken nokta şudur: word tipinde yazmaçlar kullanılsa da Visual Studio'da yazılan kod 16 bitlik değil 32 bitlik (x86) bir ortamda çalışır. Adresler 4 byte'tır, yani double word'dür. Bu yüzden köşeli parantez içinde adres olarak kullanılan yazmaçların başına E eklenir: DI yerine EDI, SI yerine ESI, BX yerine EBX. Geri kalan yazmaçlar aynı kalabilir.

**Soru:** Önceki dersten sonra Visual Studio'da yazmayı denedim ama çalıştıramadım; bir ayar gerekiyor mu? **Cevap:** Hiçbir ayar gerekmiyor. Köşeli parantez içinde adres kullanılmayan örneklerde sorun çıkmaz. Köşeli parantez içinde adrese erişiliyorsa program 32 bit ile adreslendiği için o yazmaçların 32 bitlik biçimi (başına E gelerek) kullanılmalıdır; aksi halde hata alınır.

> **Hocanın vurgusu:** Pratik yapın. Pratik kazanmadığınızda karşınıza aniden çıkan bir soruda instruction set elinizde olsa bile nereye bakacağınızı, hangi komutu kullanacağınızı bilemeyip donup kalırsınız. Önceki programlama derslerinde gördüğünüz akış diyagramlarının kodlarını Assembly ile yazmayı deneyin.

## Örnek Sorular

### Soru 1

(derste sözlü, 00:11:10) `MOV AH,4` ve `SHL AH,1` çalıştırıldıktan sonra AH kaç olur?

> **Çözüm:** 4 = 0000 0100b. Sola bir öteleme: 0000 1000b = 8. En soldaki 0 CF'ye düştüğü için CF = 0. Sola bir kez ötelemek 2 ile çarpmaktır.

### Soru 2

(derste sözlü, 00:13:21) İşlenen AH ise öteleme sayısını tutan CL'nin anlamlı en büyük değeri kaçtır?

> **Çözüm:** 8. AH 8 bitliktir; 8 ötelemeden sonra bütün bitler çıkmış olur, daha fazla ötelemek yalnız 0 eklemeye devam eder.

### Soru 3

(derste sözlü, 00:17:09) AX'e 62347 değeri geliyor. Bunun ikilik gösteriminde kaç tane 1 vardır?

> **Çözüm (derste verilmedi):** 62347 = F38Bh = 1111 0011 1000 1011b. 1'lerin sayısı 4 + 2 + 1 + 3 = 10'dur (Python ile doğrulandı). Kodla bulmak için Bölüm 14'teki bit sayma kodu 8 yerine 16 tur dönecek şekilde AX üzerinde çalıştırılabilir.

### Soru 4

(ekrandan, 00:25:00) `sayi` değişkenindeki değer çift ise AX'e 1, tek ise 0 yazan Assembly kodunu yazınız.

> **Çözüm:** `SHR sayi,1` ile en düşük bit CF'ye düşürülür. `JC tek` ile tek kola zıplanır. Çiftse `MOV AX,1` ve `JMP sonuc`; `tek: MOV AX,0`; `sonuc:`. Kodun tamamı Bölüm 3.2'dedir. Yöntem sayının değerini bozar (17 → 8).

### Soru 5

(ekrandan, 00:35:00) AH = 1011 0101b ve CF = 0 iken `RCL AH,1` sonucu nedir? Bir kez daha döndürülürse ne olur?

> **Çözüm:** İlk döndürmede AH = 0110 1010b, CF = 1. İkincide AH = 1101 0101b, CF = 0 (Python ile doğrulandı).

### Soru 6

(ekrandan, 00:40:00) `STC`, `MOV BL,11100111b`, `MOV CL,3`, `RCR BL,CL` çalıştırıldığında BL ne olur?

> **Çözüm:** F3h (CF = 1), F9h (CF = 1), FCh (CF = 1). Sonuç BL = FCh = 1111 1100b (Python ile doğrulandı).

### Soru 7

(derste sözlü, 01:23:35) MOVSB örneğinde yeni yer, kopyalanan bölgenin üzerine binen bir yerde olsaydı nasıl yapmak gerekirdi? (Kopyalama sırasında baytlar birbirinin üzerine yazacaktır.)

<!-- BELİRSİZ: Hocanın çizimde gösterdiği yeni yerin tam konumu altyazıdan anlaşılmıyor ve o anın karesi yok. -->

> **Çözüm (derste verilmedi):** Hedef, kaynağın üstünde (daha yüksek adreste) ve onunla çakışıyorsa artan adresle kopyalamak, henüz kopyalanmamış kaynak baytlarının üzerine yazar. Bu durumda kopyalama sondan başa yapılır: SI ve DI kaynağın ve hedefin son baytını gösterecek şekilde ayarlanır (`LEA SI,eskiyer+3`, `LEA DI,yeniyer+3`), `STD` ile DF = 1 yapılır ve `REP MOVSB` çalıştırılır. Hedef kaynağın altındaysa (daha düşük adreste) CLD ile artan yönde kopyalamak doğrudur.

### Soru 8

(ekrandan, 01:30:00) 0201h'den başlayan 12 byte'lık `email` katarında `@` karakteri var mı? REPNE SCASB ile arayınız.

> **Çözüm:** `LEA DI,email`, `MOV CX,12`, `CLD`, `MOV AL,'@'`, `REPNE SCASB`. 55h, 79h, 75h, 6Dh, 61h eşit değildir; 0206h'deki 40h eşittir ve tekrar durur. Tekrar bittiğinde CX = 6 ve DI = 0207h olur (ara adım eklendi, Python ile doğrulandı). ZF = 1 olması aranan karakterin bulunduğunu gösterir.

### Soru 9

(derste sözlü, 01:47:24) Yığın kullanarak 1, 2, 3, 4 dizisini 4, 3, 2, 1 yapan koddaki hata nedir?

> **Çözüm:** İlk LOOP CX'i 0'a indirir. İkinci (POP) döngüsüne girmeden önce CX yeniden 4 yapılmalıdır. SI'yı azaltmaya gerek yoktur; SI yeniden 0 yapılıp artırılarak POP edildiğinde dizi ters çevrilmiş olur.

### Soru 10

(ekrandan, 01:55:00) Diğer bayraklara dokunmadan ZF değerinin tümleyenini alınız.

> **Çözüm:** `PUSHF`, `LAHF`, `XOR AH,40h`, `POPF`, `SAHF`. ZF, AH'nin 6. bitindedir; 40h maskesiyle XOR yalnız bu biti tersine çevirir. AH = 1001 1010b ise sonuç 1101 1010b = DAh olur (Python ile doğrulandı).

### Soru 11

(ekrandan, 02:15:00) Verilen 1 byte'taki bitleri (1'leri) sayan ASM kodunu yazınız.

> **Çözüm:** Bölüm 14'teki üç sürümden herhangi biri. AH = 55h = 0101 0101b için sonuç BL = 4'tür (Python ile doğrulandı).

### Soru 12

(ekrandan, 02:30:00) Word ve işaretli bir dizi için selection sort'un akış diyagramını çizip Assembly kodunu yazınız.

> **Çözüm:** Bölüm 15.4'teki kod; iç döngü sayısı için `SUB CX,DX`'ten sonra `DEC CX` eklenmelidir (ders sonrası nota bakınız).

## Dersin Toparlaması

Bu derste önce bölmede DX'in neden sıfırlanıp korunması gerektiği açıklandı. Ardından öteleme komutları işlendi: SHL ve SAL aynıdır ve 2 ile çarpar; SHR mantıksal olarak sağa kaydırıp 2'ye böler; SAR işaret bitini koruyarak işaretli sayıları böler. Öteleme sayısının 1 değilse CL'den verilmesi gerektiği tekrar tekrar vurgulandı. Döndürme komutlarında RCL ve RCR'nin CF üzerinden, ROL ve ROR'un CF'siz döndürdüğü görüldü; STC ve CLC ile CF'nin elle ayarlanması gösterildi. Tek-çift bulma ve bir byte'ın bitlerini ters çevirme örnekleriyle bu komutların kullanımı pekiştirildi.

Dördüncü haftanın konularına geçilerek katar komutları (MOVSB, CMPSB, SCASB, LODSB, STOSB ve word biçimleri), DF ile yön belirleme ve REP, REPE, REPNE önekleri anlatıldı. CBW ve CWD'nin işaret bitini tekrarlayarak genişlettiği vurgulandı. Yığın komutları, PUSHF/POPF ve LAHF/SAHF ile bayraklar üzerinde çalışma, ZF'nin XOR ile tümleyeninin alınmasıyla gösterildi. Son olarak bir byte'taki 1'leri sayan üç farklı çözüm karşılaştırıldı ve iç içe döngülü selection sort, akış diyagramından başlanarak yazıldı. Değişken tanımlama ve program iskeleti ilerleyen haftalarda görülecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
