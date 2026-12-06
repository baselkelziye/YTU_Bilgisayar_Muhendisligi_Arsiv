# Ders 6 Genişletilmiş Notu: Kontrol Kelimesinden Komut Kümesine: Tek Çevrimli Bilgisayar ve Boru Hattına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kontrol kelimesinin alanları (tekrar)
- 2. Mikro işlemler için kontrol kelimesi oluşturma
- 3. Kontrol kelimesi ile komut arasındaki fark
- 4. Basit bilgisayarın bellek yapısı
- 5. Komut biçimleri
- 6. Basit bilgisayarın komut kümesi
- 7. Bellekteki komutları çözme
- 8. Bellek ve dallanma eklenmiş tek çevrimli bilgisayar
- 9. Komut çözücü
- 10. Kritik yol ve saat frekansı
- 11. Boru hattına giriş
- Örnek Sorular

Ders çevrim içi (Zoom) yapılır. Anlatım, Mano ve Kime'nin "Logic and Computer Design Fundamentals" (4. baskı) kitabının 9. bölüm slaytları üzerinde el çizimiyle, son bölümde ise bir beyaz tahta uygulamasında yürür. Dersin ilk yarısı önceki haftanın kontrol kelimesi konusunu örneklerle bitirir, ikinci yarısı komut kümesine, tek çevrimli bilgisayara ve boru hattına geçer.

## 1. Kontrol kelimesinin alanları (tekrar)

Önceki derste kurulan veri yolu, $8 \times n$ boyutlu bir yazmaç dosyası, B girişinin önünde bir çoklayıcı (MUX B), bir fonksiyon birimi ve çıkıştaki ikinci bir çoklayıcıdan (MUX D) oluşur (ekrandan, 00:10:00). Bu veri yolunu yöneten 16 bitlik kontrol kelimesinin alanları şöyledir:

| Bitler | Alan | Görevi |
|---|---|---|
| 15-13 | DA | Sonucun yazılacağı hedef yazmacın adresi (D address) |
| 12-10 | AA | A veri yoluna çıkacak yazmacın adresi |
| 9-7 | BA | B veri yoluna çıkacak yazmacın adresi |
| 6 | MB | MUX B: 0 ise yazmaç (B data), 1 ise sabit (Constant in) |
| 5-2 | FS | Fonksiyon biriminin yapacağı işlem |
| 1 | MD | MUX D: 0 ise fonksiyon sonucu, 1 ise dışarıdan gelen veri (Data in) |
| 0 | RW | 1 ise sonuç yazmaca yazılır, 0 ise yazılmaz |

Adres alanları 3 bit olduğu için $2^3 = 8$ yazmaç seçilebilir: R0'dan R7'ye. R1'in adresi `001`, R4'ün adresi `100`'dür. Hoca MB için "0 yazmaç modu, 1 sabit modu", MD için "1 data in modu" kısaltmalarını kullanır. B veri yolu aynı zamanda "Data out" ucuna, A veri yolu da "Address out" ucuna bağlıdır; böylece bellek gibi dış bir birime adres ve veri gönderilebilir.

Fonksiyon birimi üç alt birimden oluşur: aritmetik birim, lojik birim ve kaydırıcı (shifter). Derste kullanılan FS kodları ekrandaki tablolardan şunlardır: `0001` A + 1, `0010` A + B, `0101` $A + \overline{B} + 1$ (yani A − B), `1000` A ∧ B, `1010` A ⊕ B, `1100` F = B, `1101` sağa kaydırma (sr B), `1110` sola kaydırma (sl B).

> **Ek bilgi (derste anlatılmadı):** Kitaptaki tam fonksiyon tablosunda kalan kodlar `0000` F = A, `0011` A + B + 1, `0100` $A + \overline{B}$, `0110` A − 1, `0111` F = A, `1001` A ∨ B ve `1011` $\overline{A}$'dır. Kaydırma ve B'yi aktarma işlemlerinin hepsi B girişini kullanır.

## 2. Mikro işlemler için kontrol kelimesi oluşturma

Bu bölümdeki örnekler kitabın Tablo 9-6'sından (sembolik gösterim) alınır, sonuçlar Tablo 9-7 (ikili gösterim) ile karşılaştırılır (ekrandan, 00:45:00 ve 00:50:00). Hoca her örnekte aynı sırayı izler: önce sonuç nereye yazılacak (DA, RW), sonra işlenenler hangi yoldan gelecek (AA, BA, MB), sonra hangi fonksiyon (FS), en son sonuç nereden alınacak (MD).

### 2.1 R1 ← R2 − R3

Sonuç R1'e yazılacağı için DA = `001` ve RW = 1 olur. Hoca bunun aritmetik işleme hiç bakmadan doğrudan belirlenebileceğini vurgular. Fonksiyon biriminde "B − A" diye bir işlem yoktur, yalnız A − B vardır ($A + \overline{B} + 1$, FS = `0101`). Bu yüzden eksilen R2 A yoluna (AA = `010`), çıkan R3 B yoluna (BA = `011`) konur. MB = 0'dır, çünkü B'ye sabit değil R3 gelmelidir. MD = 0'dır, çünkü yazmaca fonksiyonun sonucu dönmelidir.

```text
DA  AA  BA  MB FS   MD RW
001 010 011 0  0101 0  1
```

### 2.2 R4 ← sl R6

R6 sola kaydırılıp R4'e yazılacak. DA = `100`, RW = 1. Sola kaydırma B yolu üzerinden yapılır, A yolu kullanılmaz; bu yüzden AA önemsizdir (XXX, "don't care"). B yoluna R6 çıkmalıdır: BA = `110`. Sabit olmadığı için MB = 0, sonuç fonksiyondan geldiği için MD = 0.

Hoca FS'ye önce `1101` yazar. Bir öğrenci bunun sağa kaydırma olduğunu fark eder; doğrusu sola kaydırma için `1110`'dur (ekrandan, 00:30:00).

```text
DA  AA  BA  MB FS   MD RW
100 XXX 110 0  1110 0  1
```

### 2.3 R7 ← R7 + 1

Fonksiyon biriminde A'yı bir arttıran bir işlem vardır: FS = `0001`. A yoluna R7 çıkar (AA = `111`), sonuç yine R7'ye yazılır (DA = `111`, RW = 1). B yolu kullanılmaz, BA önemsizdir. MD = 0'dır.

Hoca MB'ye önce 0 yazar. Bir öğrenci sorar:

**Soru:** Burada MB'yi don't care alsak, mesela 1 versek de çalışır mıydı? B'yi kullanmıyoruz.

**Cevap:** Evet. Arttırma yalnız A'yı kullandığı için B yolundan ne geldiğinin, dolayısıyla B'nin önündeki çoklayıcının da önemi yoktur. Doğru gösterim MB = X'tir; Tablo 9-7'de de öyle yazılıdır.

```text
DA  AA  BA  MB FS   MD RW
111 111 XXX X  0001 0  1
```

### 2.4 R1 ← R0 + 2

Fonksiyon biriminde "2 ekle" diye bir işlem yoktur. Çözüm, şimdiye kadar kullanılmayan sabit girişidir: MUX B'den 2 sabiti, A yolundan R0 gelir ve fonksiyon birimi toplama yapar. DA = `001`, AA = `000`, BA önemsizdir (B'ye yazmaç değil sabit gelecek), MB = 1, FS = `0010` (A + B), MD = 0, RW = 1. Hoca, sabitin dışarıdan verilen bir değer olduğunu, kontrol kelimesinin bir alanı olmadığını özellikle belirtir.

```text
DA  AA  BA  MB FS   MD RW
001 000 XXX 1  0010 0  1
```

### 2.5 Data out ← R3

R3'ün değeri belleğe yazılmak üzere dışarı çıkarılacak. Bellek, veri yolunun dışında hayali bir birim olarak çizilir: adresi "Address out" ucundan, yazılacak veriyi "Data out" ucundan alır, okuduğu veriyi "Data in" ucundan geri verir; yazma için ayrıca bir etkinleştirme sinyali gerekir (ekrandan, 00:35:00).

Sonuç bir yazmaca yazılmadığı için DA önemsizdir ve RW kesinlikle 0 olmalıdır. Yazılacak veri B yolundan çıkar: BA = `011`, MB = 0. Fonksiyon birimi ve MUX D kullanılmaz, çünkü veri fonksiyon birimine girmeden "Data out" ucuna gider; FS ve MD önemsizdir. Kitap bu örnekte adresi belirtmez, AA'yı da XXX bırakır.

Hoca önce A yoluna adres çıkması gerektiğini düşünür. Öğrencilerin sohbetten yazdıklarıyla netleşir: kitap burada yalnız verinin nereye çıktığını gösterir, adresin nereye yazıldığı bu örnek için önemli değildir.

**Soru:** İstediğimiz adrese yazmak için iki çevrim gerekmez mi? Önce bir yazmaca adres atamamız gerekir.

**Cevap:** İstenen bir bellek gözünü belirtmek için önce bir yazmaca o adresin atanması gerekebilir. Bu örnekte adres belirtilmediği için AA önemsiz bırakılmıştır.

```text
DA  AA  BA  MB FS   MD RW
XXX XXX 011 0  XXXX X  0
```

### 2.6 R4 ← Data in

Bellekten okunan bir değer R4'e yazılacak. DA = `100`, RW = 1. Değer dışarıdan geldiği için MD = 1 seçilir. Fonksiyon kullanılmadığı için FS önemsizdir. Okunacak bellek adresi bu örnekte belirtilmediğinden kitap A ve B yollarını da (AA, BA, MB) önemsiz bırakır.

```text
DA  AA  BA  MB FS   MD RW
100 XXX XXX X  XXXX 1  1
```

### 2.7 R5 ← 0

Fonksiyon tablosunda bir yazmacı sıfırlayan bir işlem yoktur.

> **Hocanın vurgusu:** Burası çok kilit bir nokta. R5'e 0 atamak için doğrudan kullanabileceğiniz bir yapı yok ama bu iş yapılabiliyor. Komut kümenizde böyle komutlar olabilir; fonksiyon biriminde karşılıkları olmayabilir. Her durumda bu işi nasıl yapacağınızı düşünmeniz gerekir.

Kitabın yolu XOR'dur: $1 \oplus 1 = 0$ ve $0 \oplus 0 = 0$ olduğu için bir yazmaç kendisiyle bit bit XOR'lanırsa sonuç 0 olur. A ve B yollarına aynı yazmaç (R0) çıkar, FS = `1010`. R0 yerine herhangi bir yazmaç kullanılabilir.

```text
DA  AA  BA  MB FS   MD RW
101 000 000 0  1010 0  1
```

Bir öğrenci sıfırla AND'lemenin daha kolay olacağını önerir; hoca bunu ikinci çözüm olarak yazar (ekrandan, 00:50:00). B'ye MB = 1 ile sabit 0 verilir, FS = `1000` (A ∧ B) seçilir. A yolunda ne olursa olsun 0 ile AND'lenince sonuç 0 olur, bu yüzden AA da önemsizdir.

```text
DA  AA  BA  MB FS   MD RW
101 XXX XXX 1  1000 0  1
```

**Soru:** Son çözümde AND yapmadan doğrudan sabit girişinden 0 veremez miydik?

**Cevap:** Sabit girişi fonksiyon biriminden önce girer. Fonksiyonun önünden girdiği için yazmaca doğrudan yüklenemez; bir işlemden geçmesi gerekir.

Bu örneklerle bir aritmetik işlemin, kaydırmanın, bir ve sabit eklemenin, belleğe yazmanın, bellekten okumanın ve komut kümesinde doğrudan bulunmayan sıfırlamanın kontrol kelimesiyle nasıl yapıldığı görülmüş olur.

## 3. Kontrol kelimesi ile komut arasındaki fark

Kontrol kelimesi 16 bitlik, geniş bir yapıdır ve içine yazılan değerlere göre işlemciye yetenek kazandırır. Ama bazı işler kontrol kelimesiyle yapılamaz. Örneğin bir etikete sıçramak için o etiketin program sayacı (PC) karşılığı alınıp PC'ye yüklenmelidir; kontrol kelimesinin PC'ye erişimi yoktur.

Bu yüzden daha yoğun bir gösterim olan komuta (instruction) geçilir. Veri yolunun önüne bir çözücü (decoder) devre konur. Bu devre komutu alır, çözer ve gerekli kontrol kelimesine dönüştürür. Yazılan bir program önce assembly diline çevrilir; assembly'deki her sözcüğün opcode karşılığı bellidir. Çözücü bu opcode'u ve diğer alanları kullanarak PC'yi ve kontrol bitlerini belirler.

> **Hocanın vurgusu:** Kontrol kelimesi ile komut aynı şeyler değildir. Bunu mutlaka bilmeniz gerekiyor.

## 4. Basit bilgisayarın bellek yapısı

Kitabın basit bilgisayarında dört blok vardır: komut belleği ($2^{15} \times 16$), veri belleği ($2^{15} \times 16$), program sayacı ve yazmaç dosyası ($8 \times 16$) (ekrandan, 00:55:00). Hoca önceki dersleri özetleyen sorular sorar:

- Kaç yazmaç vardır? 8 (R0-R7).
- Yazmaçların veri genişliği nedir? 16 bit; veri belleğindeki sözcükler de 16 bittir.
- Adres kaç bittir? $n$ adres biti $2^n$ gözü adresler. $2^{15}$ göz için $\log_2 2^{15} = 15$ adres biti gerekir.
- Komut belleği ile veri belleği aynı mı? Hayır, bu yapıda iki ayrı bellektir.
- PC kaç bit olmalıdır? Komut belleğinde $2^{15}$ satır vardır ve son satırın adresi $2^{15} - 1$'dir. Buna ulaşmak için PC 15 bit olmalıdır.

## 5. Komut biçimleri

Her bellek satırında 16 bitlik bir komut vardır. Bu 16 bit bölümlere ayrılır. Hoca burada kontrol kelimesini bir kenara bırakıp doğrudan komutla ilgilenilmesini ister. Üç temel biçim vardır ve hepsinde opcode bit 15'ten 9'a kadardır (ekrandan, 01:00:00).

| Biçim | 15-9 | 8-6 | 5-3 | 2-0 |
|---|---|---|---|---|
| Yazmaç (register) | Opcode | DR (hedef) | SA (kaynak A) | SB (kaynak B) |
| Anlık (immediate) | Opcode | DR (hedef) | SA (kaynak A) | OP (işlenen) |
| Sıçrama ve dallanma | Opcode | AD (sol) | SA (kaynak A) | AD (sağ) |

<!-- BELİRSİZ: Hoca opcode için "6 bit" der ve tahtaya da "6 bit" yazar; slayttaki biçimde opcode bit 15-9 arasıdır, yani 7 bittir (ekrandan, 01:00:00). Bu notta slayttaki 7 bit esas alınmıştır. -->

### 5.1 Yazmaç biçimi

Hedef ← kaynak 1 işlem kaynak 2 şeklindeki işler için kullanılır. Örnek: `ADD R1, R2, R3`, yani R1 ← R2 + R3. Hoca, daha önceki bir derste görülen iki işlenenli yapıdan farklı olarak burada üç işlenen olduğunu hatırlatır. ADD bir opcode'a çevrilir, R1 DR alanına, R2 SA alanına, R3 SB alanına yazılır.

### 5.2 Anlık biçim

Örnek: `ADD R1, R2, #3`, yani R1 ← R2 + 3. Bu kez SB yerine sabit bir işlenen (OP) gelir. Sabit komutun içinden, yani program belleğinden gelir ve uzunluğu 3 bittir.

**Soru:** Burada 3 bit olduğu için sayı olarak 8 ya da 9 ekleyemiyor muyuz?

**Cevap:** Evet. Buraya adres değil bir sabit verilir. 3 eklenebilir, 7 eklenebilir, ama 8 eklenemez; 3 bitle o sayı yazılamaz. Bu sınırlama bu mimarideki komut biçiminden gelir.

### 5.3 Sıçrama ve dallanma biçimi

Hoca örnek olarak varsayımsal bir komut düşünür: `JNZ R1, 16` (jump not zero). R1'deki değer 0 değilse PC'ye 16 eklenir. Opcode'un bir karşılığı vardır, R1 SA alanına `001` olarak yazılır. Asıl sorun 16'nın nasıl yazılacağıdır: sol tarafta 3 bit, sağ tarafta 3 bit vardır, yani adres toplam 6 bittir. $16 = (010000)_2$'dir; yüksek değerli 3 bit (`010`) sol alana, düşük değerli 3 bit (`000`) sağ alana yazılır. Yani adres ikiye bölünüp SA alanının iki yanına konmuştur.

<!-- BELİRSİZ: Hoca 01:03:30 civarında 16'yı "0,0,0,0,1,0" diye okur; bu ters sırayla okunmuş olabilir. Daha sonra (01:36:00 civarı) 16'yı açıkça 0,1,0,0,0,0 olarak söyler. -->

**Soru:** Komutları yazmaç, anlık ve sıçrama/dallanma diye üçe ayırdık. Bu tür bilgisini opcode'un içine mi sıkıştıracağız, yoksa ayrı bitlerle mi göstereceğiz?

**Cevap:** Opcode'lar kendi içinde mantıklı bir düzende dizilmiştir. Örneğin dallanma komutlarının opcode'u hep `11` ile başlar, `000` ile başlayanlar aritmetik birimi kullanan komutlardır. Tür, opcode'dan ayırt edilir.

Hoca ayrıca adres alanının negatif de olabileceğini söyler: −16 yazılırsa (ikiye tümleyen gösterimiyle) PC 16 satır geriye gider. Program çalışırken hem yukarıdaki hem aşağıdaki bir satıra dallanmak gerekebilir.

## 6. Basit bilgisayarın komut kümesi

Aradan sonra hoca önce bu konuların sınavda nasıl sorulabileceğini gösterir: bir mimari, farklı adresleme modlarını kullanan komutlar, sol alt köşede bir komutu kontrol kelimesine çeviren lojik devre ve üstte komut tablosu verilir; bir komut verildiğinde onun hangi kontrol kelimesini oluşturduğu ve ne iş yaptığı sorulur. O örnekte kontrol kelimesi 20 bittir (bit 19-0), komut ise 16 bittir; aradaki dönüşümü bir çözücü yapar.

Kitabın Tablo 9-8'i basit bilgisayarın komutlarını verir (ekrandan, 01:25:00 ve 01:40:00). Her komut için adı, opcode'u, kısaltması (mnemonic), biçimi, anlamı ve etkilediği durum bitleri yazılıdır. `R[...]` yazmaç üzerinden, `M[...]` bellek üzerinden işlem demektir. Yıldızlı komutlarda ayrıca PC ← PC + 1 yapılır.

| Komut | Opcode | Kısaltma | Biçim | Anlamı | Durum bitleri |
|---|---|---|---|---|---|
| Move A | 0000000 | MOVA | RD, RA | R[DR] ← R[SA]* | N, Z |
| Increment | 0000001 | INC | RD, RA | R[DR] ← R[SA] + 1* | N, Z |
| Add | 0000010 | ADD | RD, RA, RB | R[DR] ← R[SA] + R[SB]* | N, Z |
| Subtract | 0000101 | SUB | RD, RA, RB | R[DR] ← R[SA] − R[SB]* | N, Z |
| Decrement | 0000110 | DEC | RD, RA | R[DR] ← R[SA] − 1* | N, Z |
| AND | 0001000 | AND | RD, RA, RB | R[DR] ← R[SA] ∧ R[SB]* | N, Z |
| OR | 0001001 | OR | RD, RA, RB | R[DR] ← R[SA] ∨ R[SB]* | N, Z |
| Exclusive OR | 0001010 | XOR | RD, RA, RB | R[DR] ← R[SA] ⊕ R[SB]* | N, Z |
| NOT | 0001011 | NOT | RD, RA | R[DR] ← $\overline{R[SA]}$* | N, Z |
| Move B | 0001100 | MOVB | RD, RB | R[DR] ← R[SB]* | |
| Shift Right | 0001101 | SHR | RD, RB | R[DR] ← sr R[SB]* | |
| Shift Left | 0001110 | SHL | RD, RB | R[DR] ← sl R[SB]* | |
| Load Immediate | 1001100 | LDI | RD, OP | R[DR] ← zf OP* | |
| Add Immediate | 1000010 | ADI | RD, RA, OP | R[DR] ← R[SA] + zf OP* | N, Z |
| Load | 0010000 | LD | RD, RA | R[DR] ← M[SA]* | |
| Store | 0100000 | ST | RA, RB | M[SA] ← R[SB]* | |
| Branch on Zero | 1100000 | BRZ | RA, AD | R[SA] = 0 ise PC ← PC + se AD; değilse PC ← PC + 1 | N, Z |
| Branch on Negative | 1100001 | BRN | RA, AD | R[SA] < 0 ise PC ← PC + se AD; değilse PC ← PC + 1 | N, Z |
| Jump | 1110000 | JMP | RA | PC ← R[SA] | |

### 6.1 Opcode grupları

Opcode'lar ilk bitlerine göre gruplanmıştır. Move A'dan Shift Left'e kadar olan, fonksiyon birimini yazmaçlarla kullanan komutların hepsi `000` ile başlar. `100` ile başlayanlar anlık komutlardır. Load `001`, Store `010` ile başlar. Dallanmada yalnız iki komut vardır (sıfırsa ve negatifse dallan) ve `110` ile başlar; Jump `111` ile başlar. Çözücü devre bu ilk bitlere bakarak komutun türünü ve nasıl bölüneceğini anlayabilir.

### 6.2 Yazmaç komutları

MOVA, RA'yı RD'ye kopyalar. INC bir yazmacı bir arttırıp başka bir yazmaca yazabilir (örneğin R1 + 1 → R2). ADD ve SUB iki yazmaçla işlem yapıp sonucu hedefe yazar; DEC bir azaltır. NOT her biti tersine çevirir.

MOVB için hoca fonksiyon tablosunda B'yi doğrudan sonuca aktaran bir işlem olup olmadığına bakar: vardır ve kaydırıcı biriminin içindedir (F = B). Bu yüzden MOVB, SHR ve SHL hep B yolu üzerinden yapılır.

> **Hocanın vurgusu:** Hangi işlemin hangi veri yolu üzerinden yapıldığını takip etmeniz gerekiyor. Bunu fonksiyon tablosuna ve fonksiyon biriminin içindeki bloklara bakarak anlarsınız.

### 6.3 Anlık komutlar ve sıfırla doldurma

`LDI R1, 3`, 3 sabitini R1'e yazar; yazmaç aktarım dilinde R1 ← 3'tür. Kritik nokta şudur: OP alanı 3 bittir (3 = `011`), yazmaç ise daha geniştir. Farklı genişlikteki değerler doğrudan birleştirilemez. Bu yüzden OP'nin önü sıfırlarla doldurularak yazmaç genişliğine çıkarılır; buna sıfırla doldurma (zero fill, zf) denir. ADI'de de (R[DR] ← R[SA] + zf OP) aynı işlem yapılır: 3 bitlik sabit, toplanmadan önce sıfırla doldurulur. Hoca bunun çok basit ama konuşurken atlanmaması gereken bir işlem olduğunu söyler.

> **Ders sonrası not:** Hoca açıklarken "8 bitlik bir yazmaç diyelim" der. Bu bilgisayarda yazmaçlar 16 bittir; 3 bitlik OP sıfırla doldurularak 16 bite çıkarılır.

### 6.4 Load ve Store

LD'de RA'nın içindeki değer bir bellek adresidir; o adresteki değer RD'ye yüklenir. ST'de RA yazılacak adresi, RB yazılacak veriyi tutar. Hoca biçimin neden böyle olduğunu veri yolu çiziminden açıklar: bellek adresi A yolundan ("Address out") çıkar, bu yüzden yükleme yapılacaksa adres A yolunda olmalıdır. Saklamada ayrıca "Data out" ucuna veri çıkmalıdır, bu da B yoludur; yani iki yola da değer çıkar. Biçimi donanım mimarisi belirler.

### 6.5 Jump

Jump en kolay komuttur: opcode'un en yüksek 3 biti `111` ise RA'daki değer doğrudan PC'ye yüklenir. Hoca bir örnek yazar (ekrandan, 01:35:00): 20. satırda `SUB R2, R0, R1`, 22. satırda `JMP R5` olsun ve R5'te 10 bulunsun. Jump çalışınca PC'ye 10 yüklenir ve program 10. satırdan devam eder; böylece bir döngü kurulmuş olur.

### 6.6 Dallanma ve işaret genişletme

BRZ ile BRN'nin opcode'larında yalnız en düşük bit farklıdır. BRZ'de R[SA] = 0 ise PC'ye se AD eklenir, değilse PC bir artar. Burada se, işaretli genişletmedir (sign extend).

PC 15 bittir, AD ise komutta 3 + 3 = 6 bittir. 6 bitlik bir değer 15 bitlik PC'ye eklenecektir. Sıfırla doldurmaya benzer bir genişletme gerekir, ama PC hem ileri hem geri gidebileceği için işaret korunmalıdır. `010000` (16) için önüne 0 eklemek yeterlidir; bu durumda işaretli genişletme sıfırla doldurmayla aynı sonucu verir. `11000` gibi bir değerde ise en baştaki bit sola doğru doldurulur. Bunu sohbetten bir öğrenci söyler; ikiye tümleyen mantığında işaretli bir sayı bu şekilde genişletilir. Bu işleme işaretli genişletme (SE) denir.

> **Ders sonrası not:** Hoca bir yerde "2 üzeri 15 bitlik bir program sayacı" der. Doğrusu 15 bitlik PC'dir; PC $2^{15}$ adresi gösterebilir.

## 7. Bellekteki komutları çözme

Kitabın Tablo 9-9'u bellekte duran komutları ve veriyi gösterir (ekrandan, 01:45:00). Hoca her satırı opcode'a bakıp çözer.

| Ondalık adres | Bellek içeriği | Ondalık opcode | Diğer alanlar | İşlem |
|---|---|---|---|---|
| 25 | 0000101 001 010 011 | 5 (Subtract) | DR:1, SA:2, SB:3 | R1 ← R2 − R3 |
| 35 | 0100000 000 100 101 | 32 (Store) | SA:4, SB:5 | M[R4] ← R5 |
| 45 | 1000010 010 111 011 | 66 (Add Immediate) | DR:2, SA:7, OP:3 | R2 ← R7 + 3 |
| 55 | 1100000 101 110 100 | 96 (Branch on Zero) | AD:44, SA:6 | R6 = 0 ise PC ← PC − 20 |
| 70 | 00000000011000000 | | | Data = 192; 35'teki komut çalıştıktan sonra Data = 80 |

<!-- BELİRSİZ: 25. satır kare görüntüsünde görülmedi; altyazıdaki çözümden (SUB, R1, R2, R3) ve opcode tablosundan kurulmuştur. -->

**25. adres.** Opcode `0000101`, tablodaki SUB'dur. `000` ile başladığı için yazmaç biçimindedir ve üç işlenen alır: `001` = R1, `010` = R2, `011` = R3. Komut `SUB R1, R2, R3`, yani R1 ← R2 − R3.

**35. adres.** Opcode `0100000`; `01` ile başlayan tek komut Store'dur. Store RA ve RB alır, RD almaz; bu yüzden ilk 3 bitlik alan önemsizdir. SA = `100` = R4, SB = `101` = R5. Tanıma göre B yolundaki R5'in değeri, belleğin R4 adresindeki göze yazılır: M[R4] ← R5. Hoca karışıklık olmasın diye RA, RB yerine yazmaçların adlarını kullanmayı önerir.

**45. adres.** Opcode `1000010`, ADI'dir. DR = `010` = R2, SA = `111` = R7, OP = `011` = 3. Sonuç R2 ← R7 + 3'tür (OP sıfırla doldurulur).

**55. adres.** Opcode `1100000`; `11` ile başlayıp geri kalanı 0 olan komut BRZ'dir. Dallanma biçiminde AD, bit 8-6 ile bit 2-0'ın birleştirilmesiyle (concatenate) bulunur: `101` ve `100` → `101100`. İşaretsiz okunursa 44'tür, ama AD işaretlidir. İkiye tümleyeni alınır:

$$\overline{101100} = 010011, \qquad 010011 + 1 = 010100 = 20$$

Demek ki AD = −20'dir (python ile kontrol edildi). SA = `110` = R6. Komutun anlamı: R6 = 0 ise PC ← PC − 20.

**70. adres.** Bu satır veridir. Hoca içeriği 3'e bölmeye çalışır ve bir bitin fazla olduğunu görür: bellek sözcüğü 16 bit olmalıdır, ama tabloda 17 bit vardır. Fazladan bir bit eklenmiş ya da tabloda bir hata olabilir; hoca bu kısmı önemli olmadığı için geçer.

> **Ek bilgi (derste anlatılmadı):** 16 bitlik `0000000011000000` değeri 192'ye eşittir (python ile kontrol edildi); tablodaki satır büyük olasılıkla bu değerin başına fazladan bir 0 yazılmış hâlidir.

## 8. Bellek ve dallanma eklenmiş tek çevrimli bilgisayar

Kitabın Şekil 9-15'i tek çevrimli bilgisayarın bellek eklenmiş hâlidir (ekrandan, 01:50:00 ve 01:55:00). Veri yolu blokları küçültülmüştür; DA, AA, BA, MB, MD ve FS önceki gibidir. Yeni gelenler şunlardır:

- **Veri belleği ve MW:** Belleğe yazabilmek için kontrol kelimesine MW (memory write) biti eklenir. Belleğin adresi "Address out" ucundan (A yolu), yazılacak verisi "Data out" ucundan (B yolu) gelir; okunan veri MUX D'nin 1 girişine gider.
- **Dallanma kontrol birimi (Branch Control):** Fonksiyon biriminin ürettiği durum bayraklarını (V, C, N, Z) alır. Bayrakların değerine göre PC'ye değer ekleyip çıkarır. Örneğin 55. adresteki komutta R6 = 0 olduğunda sıfır bayrağı 1 olur ve PC'den 20 çıkarılır.
- **PL, JB, BC bitleri:** PL program yükleme (program load), JB sıçrama ya da dallanma ayrımı (jump/branch), BC dallanma koşulu (branch condition) bitidir. Bu bitler de kontrol kelimesine girer.

16 bit + MW + 3 bit ile kontrol kelimesi 20 bite çıkar. Komutlar ise 16 bittir. Komut belleğinden gelen 16 bitlik komutu, komut çözücü 20 bitlik kontrol kelimesine çevirir.

### 8.1 PC'nin değiştiği durumlar

PC üç şekilde değişir:

1. Her komuttan sonra PC bir artar.
2. Dallanma komutunda PC'ye işaretli genişletilmiş bir değer eklenir ya da çıkarılır. Şekilde bu, komutun `IR(8:6) || IR(2:0)` bitlerinin "Extend" bloğundan geçip PC'ye eklenmesiyle gösterilir.
3. Sıçrama komutunda PC'ye doğrudan bir değer atanır. Bu değer RA'dan gelir: A yolundan çıkan değer "Jump Address" hattıyla PC'ye yüklenir.

> **Hocanın vurgusu:** Dallanma ile sıçrama arasındaki fark şudur: dallanmada PC'nin üstüne bir değer eklenir ya da çıkarılır, sıçramada PC'ye doğrudan bir değer atanır.

### 8.2 Sabitin geldiği yer

Anlık komutlardaki sabit, kontrol kelimesindeki "Constant in" girişine nereden gelir? Hoca bunu sorar ve cevabı verir: komutun kendi içinden. `LDI R2, 3` gibi bir komut çözüldüğünde, komutun 2-0 bitleri (`IR(2:0)`) alınır, "Zero fill" bloğunda sıfırla doldurulur ve MUX B'nin sabit girişine verilir. PC'ye eklenen dallanma değeri de aynı şekilde komutun içinden gelir.

## 9. Komut çözücü

Kitabın Şekil 9-16'sı komut çözücüyü gösterir (ekrandan, 02:00:00 ve 02:05:00). Üstte opcode (15-9), DR (8-6), SA (5-3), SB (2-0) alanlarına bölünmüş 16 bitlik komut, altta 20 bitlik kontrol kelimesi vardır:

| Bitler | 19-17 | 16-14 | 13-11 | 10 | 9-6 | 5 | 4 | 3 | 2 | 1 | 0 |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Alan | DA | AA | BA | MB | FS | MD | RW | MW | PL | JB | BC |

İlk 16 bit önceden bilinen alanlardır; MW, PL, JB ve BC yenidir. DR, SA ve SB 3'er bit olarak doğrudan DA, AA ve BA'ya taşınır; burada bir dönüşüm yoktur. Geri kalan bitler opcode'dan birkaç tersleyici ve VE kapısıyla üretilir.

Bu kadar basit bir devrenin yeterli olmasının nedeni, önceki örneklerdeki don't care durumlarıdır. Örneğin R4 ← sl R6'da AA önemsizdi, R4 ← Data in'de AA ve BA önemsizdi. Tüm bunlar hesaba katılıp Karnaugh haritasıyla sadeleştirilince çözücü küçük bir devreye iner. 16 bitlik yoğun gösterim de bu sayede mümkün olur.

Hoca, devreyi doğrudan yorumlamak yerine kitabın doğruluk tablosu (Tablo 9-10) üzerinden genelleme yapmayı önerir:

- Fonksiyon birimini yazmaçlarla kullanan komutlar `000` ile başlar. Bunlarda MB = 0, MD = 0, RW = 1 olmalıdır; PL = 0'dır, çünkü PC'yi değiştiren bir durum yoktur.
- Bellek okuma `001`, bellek yazma `010` ile başlar. Bunlarda da PC değişmez.
- Anlık komutlar (hem yazmaç hem sabit kullananlar) `100` ile başlar.
- PC yalnız sıçrama ya da dallanmada değişir (burada bir bir artış değil, çoklu değişim kastedilir). JB = 1 iken koşulsuz sıçrama olur ve RA'daki değer PC'ye yüklenir.

Çözücüde MB doğrudan opcode'un 15. bitine bağlıdır: anlık komutlar `1` ile başladığı için sabit seçilir. RW 14. bitin tersidir. MD doğrudan 13. bittir.

**Örnek (ekrandan, 02:05:00).** Opcode `1000010` (ADI) verilsin. 15. bit 1 olduğu için MB = 1. 14. bit 0 olduğu için tersi alınır, RW = 1. 13. bit 0 olduğu için MD = 0. FS'nin ilk 3 biti doğrudan opcode'dan gelir, en düşük biti bir kapıdan geçer. Sonuçta FS = `0010` (toplama), MW = 0, PL = 0 olur; hoca bunun ADI'den beklenen kontrol kelimesiyle uyuştuğunu gösterir. <!-- BELİRSİZ: Hoca FS ve son bitleri tek tek okumaz; FS = 0010, MW = 0, PL = 0 değerleri opcode ve komut tanımından çıkarılmıştır. -->

> **Ek bilgi (derste anlatılmadı):** Kitaptaki çözücü denklemleri büyük olasılıkla şöyledir: MB = I15, MD = I13, RW = $\overline{I14}$, MW = I14 · $\overline{I15}$, PL = I14 · I15, JB = I13, BC = I9; FS'nin üst üç biti I12-I10'dur, en düşük biti I9 · $\overline{PL}$'dir. Bu denklemler ekrandaki üç tersleyici ve VE kapılarıyla tutarlıdır.

Hoca sınav örneğine geri döner: sağdaki mimarinin bütün bileşenleri, komutların farklı adresleme modları, sol alttaki çözücü devresi ve sol üstteki komut kümesi artık anlatılmıştır. Örneğin bir ADD komutunun opcode'u tablodan bulunur, çözücüye verilir ve oluşan kontrol kelimesi yazılır. Bazı bitler düşünerek de bulunabilir. Hoca bu yapının yalnız bilgisayarlar için değil, mikroişlemci ve mikrodenetleyicilerin çoğu için geçerli olduğunu ekler.

## 10. Kritik yol ve saat frekansı

İşlemcilerin hızı MHz ya da GHz ile verilir. Bir öğrenci bunun saniyedeki saat darbesi sayısı olduğunu söyler. Doğrudur, ama tek çevrimli bilgisayarda bir komutun bir saat çevriminde bitmesi gerekir; bu da yolun ne kadar sürdüğüne bağlıdır.

Bir komutun izlediği yol düşünülür: PC'nin gösterdiği adresten komut belleğindeki komut çekilir; komut çözücüden geçer; kontrol bitleri ilgili yerlere uygulanır; yazmaç dosyası saat geldikten bir süre sonra A ve B yollarına değerleri çıkarır; MUX B'nin çalışması zaman alır; fonksiyon birimindeki toplayıcı çalışır; MUX D'den geçilir; sonuç yazmaca yazılır. Her bloktan geçerken bir miktar zaman kaybedilir. Kritik yol, bütün komutlar için mümkün olan yolların en yavaşıdır.

Kitaptaki gecikmeler (ekrandan, 02:25:00):

| Blok | Gecikme |
|---|---|
| PC | 0.2 ns |
| Komut belleği | 4 ns |
| Yazmaç dosyası (okuma) | 0.6 ns |
| MUX B | 0.2 ns |
| Fonksiyon birimi ya da veri belleği | 4 ns |
| MUX D | 0.2 ns |
| Yazmaç dosyası (yazma) | 0.6 ns |
| **Toplam** | **9.8 ns** |

Toplam 9.8 ns'dir (python ile kontrol edildi). Bu, saat periyodunun alt sınırıdır.

**Soru (hocanın sorusu):** Periyodu $T = 1/f = 5$ ns olacak bir frekans seçersek sistem çalışır mı?

**Cevap:** Çalışmaz. Bir saat darbesi gelir, 5 ns sonra yenisi gelir, ama iş henüz bitmemiştir. Bu yüzden önce kritik yol bulunur ve saat periyodu ondan büyük seçilir: $T_{saat} > 9.8$ ns. Biraz pay bırakılıp 10 ns seçilirse frekans $f = 1/(10 \times 10^{-9}) = 10^8$ Hz = 100 MHz olur.

**Soru (hocanın sorusu):** Daha hızlı, örneğin 1 GHz'lik bir işlemci tasarlamak için ne yapılabilir?

**Cevap:** Öğrenciler işlem süresini ya da işlem sayısını azaltmayı ve özelleştirilmiş bir yapı kullanmayı önerir; hoca hepsini doğru bulur. En çok zaman harcanan yerlere odaklanmak gerekir: PC 0.2 ns ile zaten hızlıdır, ama komut belleğinde 4 ns harcanır. Bu, komut uzunluğuyla ilgili olabilir; komutlar azaltılabilir, RISC mimarisinin daha da sadeleştirilmiş bir hâline gidilebilir. Ya da tek çevrimli bilgisayar yerine, işi parçalara bölüp her parçayı ayrı bir çevrimde yapan çok çevrimli bilgisayara geçilebilir. Buradan boru hattı (pipeline) kavramı çıkar.

Hoca kitapta çok çevrimli bilgisayarın 29. slayttan sonra anlatıldığını, orada kontrol kelimesinin 20 bitten 27 bite çıktığını söyler; derste bu ayrıntıya girilmez, yalnız çalışma mantığına bakılır.

## 11. Boru hattına giriş

### 11.1 Çamaşır örneği

Genel fikir, yapılacak işi parçalara bölüp bir fabrika gibi sıraya koymaktır. Hoca internette sık kullanılan çamaşır örneğini verir (ekrandan, 02:35:00). A, B ve C kişilerinden gelen çamaşırlar birer komut gibi düşünülür. Her yükün yıkanıp kurulanıp ütülenmesi 1 saat sürer. Bir yük bitmeden diğeri başlamazsa üç yük $3 \times 1 = 3$ saat sürer. Bu, boru hattı olmayan bir işlemciye benzer.

Bir saat üç aşamaya bölünür: yıkama 30 dakika, kurulama 20 dakika, ütü 10 dakika.

**Soru (hocanın sorusu):** İşi daha hızlı nasıl bitiririz?

**Cevap:** Bir öğrenci makine sayısını arttırmayı önerir; hoca bunun çok işlemcili sisteme geçmek olduğunu, burada tek makine bulunduğunu söyler. Diğer öneri doğrudur: yıkama bitince yıkama makinesi boşalır, sıradaki yük yıkamaya alınır. A kurulanırken B yıkanır; A ütülenirken B kurulanır, C yıkanır.

Toplam süre için hoca önce 1.5 saat der. Bir öğrenci itiraz eder: B'nin yıkamaya girmesi için 30, C'nin girmesi için 30 dakika daha geçer; C yıkamadan 1.5 saatte çıkar, kurulama ve ütüyle 30 dakika daha gerekir, toplam 2 saattir. Hoca bu düzeltmeyi kabul eder ve "tur" mantığıyla açıklar: her turun bitmesi için o turdaki en yavaş işin bitmesi gerekir.

```text
Tur 1: A yıkama                          -> 30 dk
Tur 2: B yıkama, A kurulama              -> 30 dk (en yavaşı yıkama)
Tur 3: C yıkama, B kurulama, A ütü       -> 30 dk
Tur 4: C kurulama, B ütü                 -> 20 dk
Tur 5: C ütü                             -> 10 dk
Toplam: 30 + 30 + 30 + 20 + 10 = 120 dk = 2 saat
```

Bu, 3 saatten daha kârlıdır. Genel mantık, işi küçük ve olabildiğince eşit parçalara bölmektir; çünkü her turda en uzun aşama kadar beklenir.

> **Ders sonrası not:** Hesap, her turun o turdaki en yavaş iş kadar sürdüğü varsayımıyla yapılmıştır. Gerçek bir işlemci boru hattında saat periyodu sabittir ve en yavaş aşamaya (burada 30 dakika) göre seçilir; bu durumda 3 yük $(3 + 3 - 1) \times 30 = 150$ dakika sürer. Hoca sonraki örneklerde bu sabit periyotlu hesabı kullanır.

**Soru (hocanın sorusu):** İşi çok daha fazla seviyeye, örneğin 8 parçaya bölersek daha mı iyi olur?

**Cevap:** Bir öğrenci çok sayıda işlem için iyi olacağını söyler. Hoca, telefonlardaki ARM tabanlı işlemcilerin 11-12 seviyeli boru hattı kullandığını, kritik yol 12 parçaya bölününce çok daha kısa sürelere inildiğini söyler.

### 11.2 Komut aşamaları

Bir saat çevrimindeki işler şunlardır:

1. Komutu getirme (instruction fetch): komut, komut belleğinden çekilir.
2. Çözme (decode).
3. İşlenenleri getirme (operand fetch): komutta belirtilen yazmaçlardaki değerler alınır.
4. Yürütme (execute): ALU ya da kaydırma gibi bir işlem.
5. Geri yazma (write back).

Tek çevrimli bilgisayar saati bunların toplamına göre seçer. Aşamalar yaklaşık eşit sürelerdeyse 10 ns'lik iş 2'şer ns'lik beş parçaya bölünür. A komutu getirilir; A çözülürken B getirilir; A'nın işlenenleri alınırken B çözülür ve C getirilir. Hoca, sonucun kaybolmaması için aşamalar arasında yazmaçlar kullanılabileceğini, ama bu ayrıntının şimdilik önemli olmadığını söyler.

Bunun sonucunda verim (throughput), yani bir saniyede yürütülen komut sayısı artar. Tek çevrimli bilgisayarda komut belleğinden komut çekildikten sonra o blok boş bekler; sonraki komut ancak mevcut iş bitince yüklenir. Boru hattında ise sürekli komut geldiğinde bütün bloklar aynı anda çalışır: A geri yazılırken B yürütülür, C'nin işlenenleri alınır, D çözülür, E getirilir. Buradaki her harf `ADD R1, R2, R3` gibi bir assembly komutudur.

### 11.3 Zaman tablosu ve süre hesabı

Hoca 4 seviyeli bir boru hattı ve 4 komutla bir zaman tablosu çizer (ekrandan, 02:50:00). Seviyeler: komut getirme (IF), işlenen getirme (OF), yürütme (EX), geri yazma (WB).

```text
Çevrim:   1    2    3    4    5    6    7
1. komut  IF   OF   EX   WB
2. komut       IF   OF   EX   WB
3. komut            IF   OF   EX   WB
4. komut                 IF   OF   EX   WB
```

Bir komut yine 4 çevrim sürer. İkinci komutun IF'si 2. çevrimdedir, çünkü IF birimi orada boşalmıştır. 4 komut $4 + 3 = 7$ çevrimde biter.

Aşama süreleri: IF 3 ns, OF 5 ns, EX 5 ns, WB 3 ns. Boru hattı olmasaydı kritik yol $3 + 5 + 5 + 3 = 16$ ns olurdu.

**Soru (hocanın sorusu):** Toplam 20 komut bu yapıyla kaç ns'de tamamlanır?

**Cevap:** Saat periyodu bütün aşamaları tamamlayabilmelidir; ortak periyot en uzun aşama olan 5 ns seçilir. 20 komut için 20 çevrim, son komutun kalan 3 aşaması için 3 çevrim daha gerekir. Buradaki 3, boru hattı seviyesinin bir eksiğidir.

$$t = (\text{komut sayısı} + \text{seviye} - 1) \times T = (20 + 4 - 1) \times 5 \text{ ns} = 115 \text{ ns}$$

Tek çevrimli bilgisayarda her komut 16 ns sürer: $20 \times 16 = 320$ ns. Fark ciddidir (iki sonuç da python ile kontrol edildi).

**Soru:** Boru hattı olunca işlemcinin hızı nasıl hesaplanıyor?

**Cevap:** Birim zamanda çalıştırılabilen komut sayısına bakılır; bu, saniyede milyon komut (MIPS, mega instructions per second) olarak geçer. Burada boru hattındaki her birimin süresine bakılmış, en büyüğü 5 ns bulunmuştur; işlemci bu periyoda uygun bir saat frekansında çalışır.

**Soru (hocanın sorusu):** Boru hattı 8 seviyeli olursa aynı 20 komut kaç ns sürer? (ekrandan, 02:55:00)

**Cevap:** Toplam süre 16 ns'dir. İşin 8 eşit parçaya bölündüğü varsayılırsa her seviye $16/8 = 2$ ns sürer.

$$t = (20 + 8 - 1) \times 2 \text{ ns} = 54 \text{ ns}$$

Seviye sayısı arttıkça saat frekansı yükseltilebilir ve bloklar beklemeden çalışır.

**Soru:** İşi en fazla kaça bölebiliriz? Böldükçe süre azalıyor.

**Cevap:** Bu yapıya bağlıdır; bugüne kadarki işlemciler çoğunlukla 12-14 seviyeye kadar çıkmıştır. Sınırı vardır: her seviye için ayrı bir blok ve bir bloğun sonucunu diğerine aktaran bir yapı tasarlamak gerekir.

### 11.4 Boru hattının bozulduğu durumlar

Hoca boru hattının her durumda işleyip işlemediğini sorar ve şu komut dizisini yazar:

```text
ADD  R1, R2, R3
JMP  etiket1
LD   R1, 3
```

Bir öğrenci, yazmaçların farklı işlemlerde farklı anlamlar kazandığını söyler. Hoca asıl sorunu şöyle açıklar: program bir yere dallandığında boru hattına önceden alınmış komutlar geçersiz kalır ve bütün yapı bozulur. Bu istisnai bir durumdur. Boru hattı kullanan işlemcilerde bunun için dallanma tahmini (branch prediction) vardır: sıçrama olmadan önce bunu tahmin edip düzenleme yapan birimler.

İkinci örnekte ilk komut R3 ← R1 + R2'dir ve hemen sonraki komut R3'ü kullanarak R4'ü hesaplar. <!-- BELİRSİZ: İkinci komutun tam biçimi altyazıda geçmiyor; yalnız R3'ü kullanıp R4'ü elde etmeye çalıştığı söyleniyor. --> İlk komutun bitmesi için dört seviyenin hepsinden geçmesi gerekir. R3 güncellenmeden ikinci komut onu kullanmaya çalışır; bu da istisnai bir durumdur.

Sonuç olarak boru hattı, komutların birbirinin sonucunu beklemediği, bir önceki komutun sonucunu kullanmayan dizilerde en verimli çalışır. Modern bilgisayarlarda bu durumları tahmin edip verimi koruyan donanımsal yapılar vardır.

> **Ek bilgi (derste anlatılmadı):** Bu iki duruma literatürde boru hattı tehlikeleri (pipeline hazards) denir. İlki kontrol tehlikesi (dallanmadan kaynaklanan), ikincisi veri tehlikesidir (bir komutun henüz yazılmamış bir sonucu okumaya çalışması). Bekletme (stall), ileri aktarma (forwarding) ve dallanma tahmini bunlara karşı kullanılan başlıca yöntemlerdir.

## Örnek Sorular

### Soru 1 (ekrandan, 00:45:00 ve 00:50:00)

Tablo 9-6'daki mikro işlemler için 16 bitlik kontrol kelimelerini (DA, AA, BA, MB, FS, MD, RW) yazınız: R1 ← R2 − R3; R4 ← sl R6; R7 ← R7 + 1; R1 ← R0 + 2; Data out ← R3; R4 ← Data in; R5 ← 0.

> **Çözüm (derste verildi, Tablo 9-7 ile karşılaştırıldı):**
>
> | Mikro işlem | DA | AA | BA | MB | FS | MD | RW |
> |---|---|---|---|---|---|---|---|
> | R1 ← R2 − R3 | 001 | 010 | 011 | 0 | 0101 | 0 | 1 |
> | R4 ← sl R6 | 100 | XXX | 110 | 0 | 1110 | 0 | 1 |
> | R7 ← R7 + 1 | 111 | 111 | XXX | X | 0001 | 0 | 1 |
> | R1 ← R0 + 2 | 001 | 000 | XXX | 1 | 0010 | 0 | 1 |
> | Data out ← R3 | XXX | XXX | 011 | 0 | XXXX | X | 0 |
> | R4 ← Data in | 100 | XXX | XXX | X | XXXX | 1 | 1 |
> | R5 ← 0 | 101 | 000 | 000 | 0 | 1010 | 0 | 1 |
>
> R5 ← 0 için alternatif: `101 XXX XXX 1 1000 0 1` (sabit 0 ile AND).

### Soru 2 (derste sözlü, 00:52:48)

$2^{15} \times 16$ komut ve veri belleği ile $8 \times 16$ yazmaç dosyası olan basit bilgisayarda kaç yazmaç vardır, veri genişliği nedir, adres kaç bittir, PC kaç bit olmalıdır?

> **Çözüm (derste verildi):** 8 yazmaç (R0-R7); 16 bit veri; $\log_2 2^{15} = 15$ adres biti; PC 15 bit.

### Soru 3 (derste sözlü, 01:00:05)

Anlık biçimde işlenen alanı 3 bit ise `ADD R1, R2, #k` komutunda $k$ en fazla kaç olabilir?

> **Çözüm (derste verildi):** 3 bitle 0-7 arası yazılabilir; 7 eklenebilir, 8 eklenemez.

### Soru 4 (ekrandan, 01:45:00)

Aşağıdaki bellek içeriklerini Tablo 9-8'e göre çözünüz: 25: `0000101 001 010 011`; 35: `0100000 000 100 101`; 45: `1000010 010 111 011`; 55: `1100000 101 110 100`.

> **Çözüm (derste verildi):** 25: SUB R1, R2, R3 (R1 ← R2 − R3). 35: ST R4, R5 (M[R4] ← R5). 45: ADI R2, R7, 3 (R2 ← R7 + 3). 55: BRZ R6, AD; AD = `101100` = −20, yani R6 = 0 ise PC ← PC − 20.

### Soru 5 (derste sözlü, 02:03:38)

Opcode `1000010` komut çözücüye verilirse MB, RW ve MD ne olur?

> **Çözüm (derste verildi):** MB = I15 = 1, RW = $\overline{I14}$ = 1, MD = I13 = 0. Komut ADI'dir ve sabit seçilip sonuç yazmaca yazılır.

### Soru 6 (ekrandan, 02:25:00)

Gecikmeleri PC 0.2 ns, komut belleği 4 ns, yazmaç okuma 0.6 ns, MUX B 0.2 ns, fonksiyon birimi/veri belleği 4 ns, MUX D 0.2 ns, yazmaç yazma 0.6 ns olan tek çevrimli bilgisayarın kritik yolu nedir? 5 ns periyotlu saatle çalışır mı?

> **Çözüm (derste verildi):** Kritik yol 9.8 ns'dir. 5 ns'lik periyotta iş bitmeden yeni saat darbesi gelir, sistem çalışmaz. Periyot 9.8 ns'den büyük olmalıdır; 10 ns ile 100 MHz elde edilir.

### Soru 7 (ekrandan, 02:35:00)

Yıkama 30, kurulama 20, ütü 10 dakika sürüyor. Tek makine ile üç yük (A, B, C) sıralı ve boru hattı mantığıyla kaç dakikada biter?

> **Çözüm (derste verildi):** Sıralı: $3 \times 60 = 180$ dakika. Boru hattı (her tur o turdaki en yavaş iş kadar): $30 + 30 + 30 + 20 + 10 = 120$ dakika. (Sabit 30 dakikalık periyotla $(3 + 2) \times 30 = 150$ dakika olurdu; bkz. 11.1'deki ders sonrası not.)

### Soru 8 (ekrandan, 02:50:00)

4 seviyeli boru hattında aşama süreleri IF 3 ns, OF 5 ns, EX 5 ns, WB 3 ns'dir. 20 komut kaç ns'de tamamlanır? Aynı iş tek çevrimli bilgisayarda kaç ns sürer?

> **Çözüm (derste verildi):** Periyot 5 ns; $(20 + 4 - 1) \times 5 = 115$ ns. Tek çevrimde $20 \times 16 = 320$ ns.

### Soru 9 (ekrandan, 02:55:00)

Toplam 16 ns'lik iş 8 eşit seviyeli bir boru hattına bölünürse 20 komut kaç ns sürer?

> **Çözüm (derste verildi):** Seviye başına 2 ns; $(20 + 8 - 1) \times 2 = 54$ ns.

### Soru 10 (derste sözlü, 02:57:01)

`ADD R1, R2, R3`, `JMP etiket1`, `LD R1, 3` dizisi boru hattında sorunsuz çalıştırılabilir mi?

> **Çözüm (derste verildi):** Hayır. Sıçrama, boru hattına alınmış sonraki komutları geçersiz kılar ve yapıyı bozar. Bunun için dallanma tahmini kullanılır.

## Dersin Toparlaması

Ders, önceki haftanın veri yolu ve kontrol kelimesi konusunu örneklerle tamamladı: her mikro işlem için hedef, kaynaklar, çoklayıcılar ve fonksiyon kodu sırayla seçildi; kullanılmayan alanların don't care olduğu ve komut kümesindeki bazı işlemlerin (sıfırlama gibi) fonksiyon tablosunda doğrudan karşılığı olmasa da başka işlemlerle yapılabildiği görüldü. Ardından kontrol kelimesinden 16 bitlik komutlara geçildi. Yazmaç, anlık ve sıçrama/dallanma biçimleri, sıfırla doldurma ve işaretli genişletme, basit bilgisayarın komut kümesi ve bellekteki komutların çözülmesi işlendi. Bellek ve dallanma kontrolü eklenen tek çevrimli bilgisayarda kontrol kelimesi 20 bite çıktı, 16 bitlik komutu bu kelimeye çeviren basit komut çözücü incelendi.

Son bölümde tek çevrimli tasarımın hız sınırı kritik yol ile hesaplandı (9.8 ns, yaklaşık 100 MHz). Daha hızlı bir tasarım için boru hattı fikri çamaşır örneği ve zaman tablosuyla tanıtıldı; $(k + \text{seviye} - 1) \times T$ formülüyle süre hesapları yapıldı ve dallanma ile veri bağımlılığının boru hattını bozduğu gösterildi. Hoca bundan sonraki derslerde donanım ayrıntısından bir adım uzaklaşılacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
