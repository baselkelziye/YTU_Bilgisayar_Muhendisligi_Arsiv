# Ders 3 Genişletilmiş Notu: Mikro Mimari ve Tek Çevrimli RISC-V İşlemci

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Giriş: komut formatlarından donanıma
- 2. Mikro mimari, veri yolu ve kontrol birimi
- 3. Tek çevrimli, çok çevrimli ve boru hattı mimarileri
- 4. İşlemci performansı
- 5. Mimari durum elemanları
- 6. Örnek program ve makine kodları
- 7. lw komutu için veri yolu
- 8. sw komutu için genişletme
- 9. R-tipi komutlar için genişletme
- 10. beq komutu için genişletme
- 11. Tek çevrimli kontrol birimi
- 12. Genişletme: I-tipi ALU komutları
- 13. Genişletme: jal komutu
- 14. Kritik yol ve tek çevrimli işlemcinin performansı
- Örnek Sorular

Ders çevrim içi yapılmıştır; hoca PowerPoint slaytlarını paylaşıp üzerlerine kalemle yazarak anlatır, gerektiğinde kitabın PDF'indeki komut tablosunu açar. Slaytlar Harris ve Harris'in "Digital Design and Computer Architecture" (RISC-V sürümü) kitabının 7. bölümünden (Microarchitecture) alınmıştır (ekrandan, 00:05:00). Dersin ilk yarısında örnek bir program üzerinden tek çevrimli veri yolu adım adım kurulur, aradan sonra kontrol birimi, iki genişletme (I-tipi ALU komutları ve jal) ve tek çevrimli işlemcinin performansı işlenir.

## 1. Giriş: komut formatlarından donanıma

Önceki derste RISC-V komut kümesi ve assembly komutları görülmüştü. Bu derste bu komutları çalıştıran bir donanım, yani tek çevrimli bir bilgisayar birlikte tasarlanır. Tasarımda öğrencilerin ödevde kullandığı ALU ile birebir aynı işlevlere sahip bir ALU kullanılır. Gelen her komut 32 bittir; donanım bu komutu alanlarına ayırır (parse eder) ve şimdiye kadar geliştirilen dijital blokların girişlerine verir. Bazı bloklar (örneğin bellekler) hazır kabul edilir.

Hoca önce komut tiplerini hatırlatır (ekrandan, 00:10:00). Bütün komutlar 32 bittir ama tipe göre alanları farklıdır: R-tipi (yazmaç), I-tipi (sabitli, örneğin addi ve lw), S-tipi (store), B-tipi (branch), U-tipi ve J-tipi. Ortak noktalar vardır: en düşük 7 bit her tipte op koddur; çoğu tipte sonraki 5 bit hedef yazmaç (rd), onu izleyen 3 bit funct3'tür. Sabitlerin (immediate) yeri ise tipten tipe değişir; örneğin U-tipinde sabit bit 31 ile 12 arasındadır. B-tipinin alanları slaytta şöyledir:

| Bitler | 31:25 | 24:20 | 19:15 | 14:12 | 11:7 | 6:0 |
|---|---|---|---|---|---|---|
| Alan | imm[12,10:5] | rs2 | rs1 | funct3 | imm[4:1,11] | op |
| Genişlik | 7 bit | 5 bit | 5 bit | 3 bit | 5 bit | 7 bit |

Hoca bu dağınıklığın şimdilik kafa karıştırmaması gerektiğini, tasarımın adım adım yapılacağını söyler.

## 2. Mikro mimari, veri yolu ve kontrol birimi

Soyutlama katmanlarında fizik, cihazlar ve analog devreler bu dersin konusu değildir. Dijital devreler ve ALU gibi mantık tasarımları yapılmıştır; şimdi bunların üstündeki mikro mimari katmanına gelinir (ekrandan, 00:15:00). Mikro mimari, bir mimarinin donanımda nasıl gerçekleneceğidir. ALU ve bellek gibi farklı dijital bloklar bir inşaat yapar gibi birleştirildiği için "architecture" kavramı kullanılır; ölçek çok küçük olduğu için de "mikro" mimari denir.

Amaç şudur: işlemciye bir kod verilir, işlemci bu kodu çözüp çalıştırır. Böyle bir işlem biriminin iki bileşeni olmalıdır:

- **Kontrol birimi (control unit):** Yazılan ve makine koduna dönüştürülen 32 bitlik komutu alıp ALU'nun ve bellek birimlerinin gereken işi yapmasını sağlayan birimdir. Gerekli kontrol işaretlerini üretir: mux seçimleri, yazmaçların etkinleştirilmesi, belleğe yazma izni gibi.
- **Veri yolu (datapath):** Bütün dijital bloklar ve aralarındaki bağlantıların tamamıdır. ALU'ya bağlı bir bellek birimi de veri yolunun parçasıdır.

Hoca kontrol biriminin işini bir örnekle anlatır. `add r1, r2, r3` komutu r2 ile r3'ü toplayıp r1'e yazar. Bunun için ALU'nun bir girişine r2, diğerine r3 gelmeli, ALU'ya toplama yapacağı söylenmeli ve çıkış r1'e yazılmalıdır. ALU'nun pek çok yeteneği vardır; yazılan kodu çözüp bütün bileşenleri buna göre ayarlayan kısım kontrol birimidir. Kısacası toplama kararını veren ya da bu işaretleri üreten şey kontrol biriminin içindedir.

## 3. Tek çevrimli, çok çevrimli ve boru hattı mimarileri

Tek bir mimarinin birden çok gerçeklemesi olabilir (ekrandan, 00:20:00):

- **Tek çevrimli (single-cycle):** Her komut tek bir saat çevriminde yürütülür.
- **Çok çevrimli (multicycle):** Her komut daha kısa adımlardan oluşan bir diziye bölünür.
- **Boru hattı (pipelined):** Her komut adımlara bölünür ve birden çok komut aynı anda yürütülür.

Bu derste tek çevrimli bilgisayar kurulur; çok çevrimli ve boru hattı mimarileri sonraki derslere kalır.

### 3.1 Saat frekansı ve periyodu

Bilgisayarın özelliklerinde işlemcinin çalışma frekansı yazar, örneğin 2,2 GHz. $T = 1/f$ ile tek bir saat çevriminin kaç nanosaniye sürdüğü bulunur; bu süreye $T_c$ denir. Bir saat darbesinin yükselmesi, düşmesi ve sonraki darbenin başlaması arasında geçen süredir.

> **Ders sonrası not:** Hoca örnekte periyodu yuvarlak bir değerle "2 ns gibi" söyledi; $1/2{,}2\ \text{GHz} \approx 0{,}45$ ns'dir.

**Soru:** Bilgisayar seçerken frekansın yüksek olması mı düşük olması mı iyidir? **Cevap:** Öğrenciler yüksek olmasının iyi olduğunu söyler, hoca onaylar. Tek çevrimli bir mimaride komut, bir yükselen kenardan sonrakine kadar bitirilir ve sonucu hedef yazmaca yazılır. Bunun için komutların görece basit olması gerekir.

### 3.2 Saat periyodu en yavaş komuta göre seçilir

Hoca varsayımsal bir örnek verir: add komutu bütün birimlerden geçtikten sonra 5 ns, beq 2 ns, çarpma (mul) ise 10 ns sürüyor olsun.

**Soru:** Tek çevrimli bir bilgisayarda saat frekansı hangi komuta göre seçilmelidir? **Cevap:** En uzun süren komuta göre. Kısa komutlar o sürede zaten işini bitirir; kritik olan en büyük işi tek çevrimde bitirebilmektir. Bu yüzden tek çevrimli işlemcinin frekansı çok yüksek olamaz.

Çok çevrimli mantıkta her komut küçük parçalara bölünür. Örneğin çarpma işlemi 2,5 ns'lik dört alt iş paketine bölünebiliyorsa birinci saat kenarında birinci aşama, ikincisinde ikinci aşama, dördüncüsünde son aşama yürütülür. İşi paketlere bölmek süreyi daha iyi yönetmeyi sağlar; boru hattı yapısı ise çok büyük avantaj sağlar. Ancak önce tek çevrimli mantığın iyi oturması gerekir.

## 4. İşlemci performansı

Programın yürütme süresi slaytta şöyle verilir (ekrandan, 00:25:00):

$$\text{Yürütme süresi} = (\#\text{komut}) \times \frac{\text{çevrim}}{\text{komut}} \times \frac{\text{saniye}}{\text{çevrim}}$$

Tanımlar: CPI (cycles per instruction) komut başına çevrim sayısı, saat periyodu çevrim başına saniye, IPC (instructions per cycle) çevrim başına komut sayısıdır.

Tahtadaki örnekte programda alt alta dizilmiş 100 komut vardır, yani komut sayısı 100'dür. Tek çevrimli bir bilgisayarda her komut bir çevrimde biter, CPI = 1'dir. Çevrim süresi seçilen saat periyoduna, $T_c$'ye bağlıdır. $T_c$ = 5 ns ise:

$$100 \times 1 \times 5\ \text{ns} = 500\ \text{ns}$$

Çok çevrimli bir bilgisayarda bir komut dört çevrim bitmeden tamamlanmıyorsa CPI yerine 4 yazılır ve aynı periyot için sonuç dört katına çıkar.

Hoca çevrimi şöyle tarif eder: çevrim, sürekli gelen mükemmel bir kare dalgadır; bütün periyotlar eşittir, yükselen ve düşen kenarlar çok nettir. Böylece her yükselen kenarda flip-floplara yazılacak değer yazılabilir.

Bir mimari tasarlandıktan sonra performans dışındaki ölçütler de önemlidir: maliyet, güç tüketimi ve performans kısıtlarını birlikte sağlamak gerekir. İşlemci seçerken bakılan ölçütlerden biri de saniyede kaç milyon komut işlenebildiğidir (MIPS, Mega Instructions Per Second).

> **Ders sonrası not:** Hoca 10 MIPS'i "saniyede $10^6$ komut" diye açıkladı; doğrusu saniyede $10 \times 10^6 = 10^7$ komuttur.

## 5. Mimari durum elemanları

RISC-V komutları arasında en çok kullanılanlar ALU komutlarıdır (yazmaç tipi), bunun yanında bellek komutları ve dallanma komutları vardır. Derste üç dört komut alınıp önce ne yaptıkları anlaşılır, sonra bu anlaşılanın bir donanıma yaptırılması denenir.

Bir işlemcide olmazsa olmaz elemanlar şunlardır (ekrandan, 00:35:00):

- **Yazmaçlar:** ALU yazmaç işlemleriyle döner; ALU'nun girişine istenen değerler getirilebilmeli ve çıkışı istenen yere yazılabilmelidir.
- **Program (komut) belleği:** 32 bitlik komutlar bellekte belirli bir alanda bekler; işlemci oradan okuyup çözer.
- **Program sayacı (PC):** Komut işlendikten sonra programın bir sonraki satıra geçmesi gerekir; programın nerede olduğunu tutan bu değişkendir.
- **Veri belleği:** Store word gibi komutlarla bir değerin belleğe yazılması, load word ile bellekten okunması gerekir.

Bu sırada bir öğrenci işlemcinin yerel saati bir bellekte tutabileceğini önerir (CMOS saatini kastederek); hoca programın konumunu tutan bir şeye ihtiyaç olduğunu, bunun da program sayacı olduğunu söyler.

### 5.1 Program sayacı

PC 32 bitlik bir yazmaçtır ve programın hangi satırda olduğunu tutar. Saat kenarı geldiğinde girişindeki PCNext değeri çıkışa (PC) aktarılır. Tek çevrimli bilgisayarda her çevrimde bütün işin bittiği varsayılır; saat gelince sonraki PC değeri yüklenir ve işlemler onun üzerinden yürür. Bir flip-flop gibi düşünülebilir.

### 5.2 Komut belleği

Komut belleği salt okunurdur: program çalışırken içeriği değiştirilmez, yalnız okunur. Bu yüzden yalnız okunacak adres verilir; adres verilince bellek o adresteki 32 bitlik değeri hemen çıkışa (RD) koyar. Slaytta komut belleğinin saat girişi yoktur.

**Soru:** Saat vermeden girişi doğrudan çıkışa yansıtan bir bellek tipi görülmüş müydü? **Cevap:** Bir öğrenci latch'leri söyler; hoca onaylar ve komut belleğinin latch'lerle sağlanabileceğini belirtir.

**Soru:** 32 bitlik bir adresle kaç bellek gözü adreslenebilir? **Cevap:** Hoca 2 bitlik bir bellekle başlar: 00, 01, 10, 11 olmak üzere $2^2$ göz adreslenir, 00 yazılınca o gözdeki bilgi çıkışa gelir. Aynı mantıkla 32 bitlik adres $2^{32}$ gözü adresler.

**Soru:** 32 bitlik bilgisayarlara en fazla ne kadar RAM takılabiliyordu? **Cevap:** Bir öğrenci 4 GB der, hoca onaylar. Daha fazla bellek takılsa da adres yolu yalnız bu kadarını adresleyebildiği için kullanılamıyordu. 64 bitlik adres yoluyla $2^{64}$ göz adreslenebilir.

### 5.3 Yazmaç dosyası

`add x1, x2, x3` gibi bir komutta iki yazmaç toplanıp bir yazmaca yazılır. R-tipi komutun içinde hedef yazmaç ve iki kaynak yazmaç alanları bulunur. RISC-V'de 32 yazmaç vardır (x0–x31); her birini adresleyebilmek için 5 bit gerekir.

Yazmaç dosyasının iki okuma kapısı ve bir yazma kapısı vardır: A1 adresindeki yazmaç RD1'e, A2 adresindeki RD2'ye çıkar; A3 yazılacak yazmacın adresi, WD3 yazılacak veri, WE3 yazma iznidir. Örnekte RD1'e x2'nin gelmesi için A1'e 00010, RD2'ye x3'ün gelmesi için A2'ye 00011 verilir. WE3 = 1 ve A3 = 00001 verilirse sonuç x1'e yazılır.

Yazmaç dosyası eşzamanlı bir devredir; yazma işlemi saat kenarıyla ve bir yayılma gecikmesi (propagation delay) sonrasında gerçekleşir.

### 5.4 Veri belleği

Veri belleğinde hem okuma hem yazma yapılabilir, çünkü load word ve store word komutları vardır. Okunacak ya da yazılacak bellek konumu adres girişine (A) verilir. Okuma için WE = 0, yazma için WE = 1 olmalıdır; bu işareti kontrol birimi sağlar. Okumada veri RD çıkışına gelir; yazmada WD girişindeki veri ilgili adrese yazılır. Örneğin adres 0x200, veri 5 ve WE = 1 ise 0x200 adresinde önce ne olduğunun önemi kalmaz, üzerine 5 yazılır.

**Soru:** Yazmaç dosyasından okuma yapılıp ALU'ya gidilirken bir gecikme oluyor; yazma işlemi tek bir saat çevriminde mi oluyor, yoksa bir sonraki adımda mı? **Cevap:** Hoca bir sonraki adımda gerçekleşebileceğini söyler ve konu ilerledikçe bunun görüleceğini belirtir.

## 6. Örnek program ve makine kodları

Veri yolu, aşağıdaki dört komutluk program üzerinden tasarlanır (ekrandan, 00:45:00):

| Adres | Komut | Tip | Alanlar | Makine dili |
|---|---|---|---|---|
| 0x1000 | `L7: lw x6, -4(x9)` | I | imm=111111111100, rs1=01001, f3=010, rd=00110, op=0000011 | FFC4A303 |
| 0x1004 | `sw x6, 8(x9)` | S | imm[11:5]=0000000, rs2=00110, rs1=01001, f3=010, imm[4:0]=01000, op=0100011 | 0064A423 |
| 0x1008 | `or x4, x5, x6` | R | funct7=0000000, rs2=00110, rs1=00101, f3=110, rd=00100, op=0110011 | 0062E233 |
| 0x100C | `beq x4, x4, L7` | B | imm[12,10:5]=1111111, rs2=00100, rs1=00100, f3=000, imm[4:1,11]=10101, op=1100011 | FE420AE3 |

### 6.1 Adresler neden 4'er artıyor?

Adresler 4'er artar; program başladığında PC ilk adresle başlar, her komuttan sonra PC ← PC + 4 yapılır. **Soru:** Neden 4 eklenir? **Cevap:** Bir öğrenci komutların 32 bit olduğunu söyler. Hoca bayt adreslenebilirliği hatırlatır: her adres bir baytı gösterdiğinden 32 bitlik (4 baytlık) komutlar arasında 4 fark olur.

### 6.2 Komutlar ne yapıyor?

Hoca öğrencilere tek tek sorar, tahtaya şu özetleri yazar (ekrandan, 00:50:00):

1. `lw x6, -4(x9)`: x6 ← M[x9 − 4]. Bir öğrenci ilk başta x9'dan 4 çıkarılan değerin x6'ya yazıldığını söyler; hoca "bu değeri mi yazacak?" diye sorar, öğrenci düzeltir: bu değerin gösterdiği adresteki veri x6'ya yazılır. Load word ve store word her zaman veri belleğiyle ilişkilidir.
2. `sw x6, 8(x9)`: M[x9 + 8] ← x6. Bu kez x6'daki değer, x9'a 8 eklenerek bulunan adrese yazılır. lw'de bellekten okunup yazmaca çekilir; sw'de yazmaçtaki bilgi belleğe yazılır.
3. `or x4, x5, x6`: x4 ← x5 OR x6.
4. `beq x4, x4, L7`: Branch if equal; x4 ile x4 eşitse L7 etiketine atlanır. Koşul her zaman sağlandığı için program sonsuz döngüye girer. Bunun için PC'ye ilgili değerin atanması gerekir.

### 6.3 Örnek değerlerle çalıştırma

Hoca şu başlangıç değerlerini verir: bellekte 0x2000 adresinde 10, x5 = 6, x9 = 0x2004.

- `lw x6, -4(x9)`: 0x2004 − 4 = 0x2000; bu adresteki 10 değeri x6'ya yüklenir.
- `sw x6, 8(x9)`: 0x2004 + 8 = 0x200C (bir öğrenci doğru cevabı verir); x6'daki 10 bu adrese yazılır.
- `or x4, x5, x6`: x5 ve x6'nın ikili halleri bit bit OR'lanıp x4'e yazılır (hoca bu hesabı yapmaz).

### 6.4 Makine kodunun alanları

I-tipinde en düşük 7 bit op, sonraki 5 bit rd, sonraki 3 bit funct3, sonraki 5 bit rs1, en üstteki 12 bit sabittir (ekrandan, 00:55:00).

- lw'nin op kodu 0000011'dir (7 bit). Hedef yazmaç assembly'de her zaman soldadır: rd = 6 → 5 bitte 00110.
- funct3 = 010'dur; komut tablosunda lw için op ve funct3 birlikte verilir.
- rs1 = 9 → 01001.
- Sabit 111111111100'dır. Negatif olduğu (en üst bit 1) görülür; bire tümleyeni alınır (000000000011), 1 eklenir (000000000100) ve 4 bulunur. İşaret eksi olduğu için değer −4'tür.
- Bütün bitler 4'erli gruplanıp onaltılığa çevrilince `FFC4A303` elde edilir. Program belleğine gömülen sayılar bunlardır; işlemci bunları anlayıp alanlarına ayırarak işlemleri gerçekleştirir.

sw S-tipidir; sabit iki parçaya bölünmüştür: imm[11:5] bit 31:25'te, imm[4:0] bit 11:7'dedir. Hoca bunun kafa karıştırmak için değil, tasarım sırasında yapılan optimizasyon sonucu böyle olduğunu söyler. 0000000 ile 01000 birleştirilince değer 8 olur. Kaynak yazmaç alanlarında 9 ve 6 vardır.

R-tipinde x5 ve x6'nın yazmaç numaraları, hedef yazmacın numarası ve işlemin OR olduğunu belirten funct3, funct7 ve op alanları bulunur.

Bir öğrenci sohbete funct3 3 bit olduğu için 8 farklı fonksiyon olabileceğini yazar; hoca kendisinin de öyle hatırladığını, donanım yapılırken bunun netleşeceğini söyler.

## 7. lw komutu için veri yolu

İlk hedef yalnız lw'yi çalıştırabilen bir donanımdır (ekrandan, 01:05:00). Genel biçim `lw rd, imm(rs1)`'dir.

**Soru:** Bu komut için ALU gerekir mi? **Cevap:** Bir öğrenci yüklenecek adresi bulmak için x9'dan 4 çıkarılması gerektiğini söyler. Hoca onaylar; bunu −4 eklemek olarak da düşünebiliriz, sonuçta bir aritmetik işlem vardır.

Hoca önce tahtaya kaba bir çizim yapar, sonra kitabın düzgün çizimine geçer. Adımlar:

1. **Komutu getir:** Program 0x1000'den başladığı için PC bu değeri tutar. PC komut belleğine verilince komut (Instr = 0xFFC4A303) çıkışa gelir.
2. **Kaynak yazmacı oku:** Yazmaç dosyasına beslenmesi gereken alanlar rs1 ve rd'dir; A2'ye bir şey bağlanmaz, çünkü ALU'nun ikinci girişi sabit bir sayıdır ve ikinci okuma çıkışı önemsizdir. Komutun bit 19:15'i (9) A1'e verilir; RD1'de x9'un içeriği, yani 0x2004 çıkar. **Soru:** Yazmaç dosyasından çıkan bilgi tam olarak nedir? **Cevap:** x9'un 32 bitlik içeriğidir.
3. **Sabiti genişlet:** Sabit komutun bit 31:20'sindedir ama 12 bittir, ALU'ya 32 bit gerekir. **Soru:** Boş bitler nasıl doldurulur? **Cevap:** Bir öğrenci sıfırla doldurmayı önerir. Hoca işaret genişletmesini (sign extension) anlatır: en anlamlı bit 1 ise (negatif sayı) sol taraf 1'lerle, 0 ise 0'larla doldurulur. Böylece 0xFFC, 0xFFFFFFFC olur.
4. **Adresi hesapla:** ALU, SrcA = 0x2004 ile SrcB = 0xFFFFFFFC'yi toplar; ALUResult = 0x00002000. ALU'ya toplama kodu olan ALUControl = 000 verilmelidir. Bu kod komutun içinde doğrudan yoktur; kontrol biriminin nasıl ürettiği sonra tasarlanır.
5. **Belleği oku ve yaz:** ALUResult veri belleğinin adres girişine verilir; 0x2000 adresindeki 10 değeri ReadData'ya gelir. Bu değer yazmaç dosyasının WD3 girişine geri beslenir, hedef adres A3'e bit 11:7'den (6) verilir. Yazmanın gerçekleşmesi için kontrol birimi RegWrite = 1 üretmelidir (ekrandan, 01:10:00).

Kontrol biriminin mantığı şöyledir: lw geldiyse toplama yapılacaktır, ALU'ya 000 verilir; bellekten çekilen değer yazmaca yazılacaktır, RegWrite = 1 olur.

> **Hocanın vurgusu:** Bütün olası senaryolarda seçimleri kontrol birimi belirler; her adımda kontrol biriminin ne kadar önemli kararlar verdiği görülür.

### 7.1 PC'nin ilerletilmesi

İş bitince PC 4 artırılmalıdır. Bunun için PC çıkışı basit bir toplayıcıya (4'er sayan bir devre de olabilir) bağlanır; PCPlus4 = PC + 4, PCNext olarak geri beslenir. Bir saat kenarı daha gelince PC 0x1004 olur, toplayıcının çıkışında 0x1008 hazır bekler. Toplama hızlı bir işlem olduğu için bu tarafta bir sorun yoktur.

## 8. sw komutu için genişletme

sw, x6'yı alıp x9'un 8 fazlası olan adrese yazar (ekrandan, 01:15:00).

- **Yazılacak veri:** x6, komutun rs2 alanındadır (bit 24:20). Bu alan daha önce boş bırakılan A2'ye bağlanır; RD2'de x6'nın içeriği (10) çıkar ve doğrudan veri belleğinin WD girişine (WriteData) gider.
- **Taban adres:** x9 yine rs1 alanında, bit 19:15'tedir; eski bağlantı sayesinde SrcA'ya zaten gelir (0x2004).
- **Sabit:** imm[11:5] bit 31:25'te, kalan 5 bit bit 11:7'dedir. Parçaları ayrı ayrı göndermemek için komutun bit 31:7'si toplu olarak Extend bloğuna verilir. Extend bloğu ImmSrc = 0 ise bit 31:20'den I-tipi sabiti, ImmSrc = 1 ise {instr[31:25], instr[11:7]}'den S-tipi sabiti oluşturur. Sonuç ImmExt = 0x00000008'dir.
- ALU toplama yapar (ALUControl = 000), ALUResult = 0x0000200C.

**Soru:** Bu komutta yazmaca bir şey yazılır mı? **Cevap:** Hayır; yazma veri belleğine yapılır. Bu yüzden RegWrite = 0, MemWrite = 1'dir.

Böylece kurulan mikro mimari lw ve sw'yi yapabilir; bu komutlardan istenildiği kadar alt alta olabilir.

## 9. R-tipi komutlar için genişletme

`or x4, x5, x6` yazmaç-aktarım dilinde x4 ← x5 OR x6 diye gösterilir (ekrandan, 01:20:00). ALU'nun birinci girişine x5, ikincisine x6 gelmeli, çıkış x4'e yazılmalıdır.

- rs1 (x5) bit 19:15'te, rs2 (x6) bit 24:20'dedir. Hoca bunun şans eseri değil, iyi tasarlanmış olmanın sonucu olduğunu söyler: alanlar bağlanınca RD1'e x5 (6), RD2'ye x6 (10) gelir.
- Önceki iki komutta ALU'nun ikinci girişi hep sabitti (x9 − 4, x9 + 8). Yazmaç tipinde ise ikinci girişin yazmaç olması gerekir. Bu yüzden ALU'nun ikinci girişine bir mux konur: **ALUSrc** = 0 ise RD2, 1 ise ImmExt seçilir. R-tipinde ALUSrc = 0'dır.
- Hedef x4 bit 11:7'dedir; komuttan çözülüp A3'e verilir.
- Yazılacak değer daha önce doğrudan veri belleğinden geliyordu. Artık veri belleğinin çıkışı ile ALU çıkışı arasında seçim yapan ikinci bir mux eklenir: **ResultSrc** = 0 ise ALUResult, 1 ise ReadData yazmaca yazılır. R-tipinde ResultSrc = 0, RegWrite = 1'dir.
- OR işleminin ALU kodu ALUControl = 011'dir.

> **Ders sonrası not:** Hoca OR'un ALU karşılığını "0111" diye söyledi; slayttaki 3 bitlik değer 011'dir (ekrandan, 01:20:00).

Hoca öğrencilere konunun zor olup olmadığını sorar. Öğrenciler çok zor olmadığını ama tekrar dinleyip kendilerinin çözmesi gerektiğini söyler. Hoca konunun bir bulmaca çözer gibi ilerlediğini, üzerinde vakit geçirildikçe zevkli hale geldiğini belirtir.

> **Hocanın vurgusu:** Her yeni komutu desteklemek için bir şey eklenir ve eklenen her şey yeni bir kontrol işareti gerektirir. Bunların hepsini kontrol birimi sağlamalıdır.

## 10. beq komutu için genişletme

Son komut `beq x4, x4, L7`'dir (ekrandan, 01:30:00). Önce rs1 ve rs2'deki değerlerin eşit olup olmadığı karşılaştırılmalıdır.

**Soru:** Karşılaştırma nasıl yapılır? **Cevap:** Bir öğrenci ALU'da yapılabileceğini söyler. İki değer ALU'ya verilip çıkarılır; Zero bayrağı 1 ise değerler eşittir ve dallanılır.

- rs1 ve rs2 alanlarının ikisinde de 4 vardır; yazmaç dosyası iki çıkışta da x4'ün içeriğini (14) verir.
- Sabit kullanılmadığı için ALUSrc = 0'dır. ALU çıkarma yapar: ALUControl = 001. Sonuç 0 olduğundan Zero = 1'dir.
- Dallanmak için PC'nin mevcut değerine bir öteleme (offset) eklenmelidir. Bu öteleme komutun sabit alanındadır ama bitleri karışık sıralanmıştır: imm[12], imm[10:5], imm[4:1], imm[11]. ImmSrc = 10 verilince Extend bloğu B-tipi bitleri sırasıyla dizerek sabiti oluşturur: ImmExt = 0xFFFFFFF4.
- PCTarget = PC + ImmExt ayrı bir toplayıcıyla hesaplanır.

Hoca sabiti tahtada çözerken önce yanlış bir değer bulur, sonra düzeltir: sabit −12'dir. PC 0x100C'dir; 12 çıkarılınca 0x1000'e, yani programın başına dönülür.

Sabitin çözümü (ara adım eklendi): beq'in makine kodu `FE420AE3`'tür. imm[12] = 1, imm[11] = 1, imm[10:5] = 111111, imm[4:1] = 1010, imm[0] = 0 olduğundan 13 bitlik sabit 1111111110100'dır; ikiye tümleyenle değeri −12'dir. $0x100C - 12 = 0x1000$.

Normalde PC kendi kendine 4'er artıyordu; dallanma programın akışını bozar. Bu yüzden PC'nin girişine bir mux daha bağlanır ve **PCSrc** adlı yeni bir kontrol işareti tanımlanır: PCSrc = 0 ise PCPlus4, 1 ise PCTarget seçilir. Örnekte PCSrc = 1, PCNext = 0x1000'dir.

Extend bloğu hakkında hoca şunu tekrarlar: girişine ImmSrc ile hangi ikili verilirse komutun ilgili bitlerini dizerek sabiti oluşturur; modülün bu şekilde çalıştığı kabul edilir.

**Soru:** Veri belleği tarafında ALUResult neden üstten dolanıyor? **Cevap:** OR komutunda sonuç belleğe değil yazmaca yazılır. İlk iki komut (lw, sw) bellek elemanını kullanıyordu; ALU işlemi gelince bir seçim yapmak zorunlu hale geldi. Mux'ın görevi, yazmaca yazılacak sonucun bellekten mi (lw gibi) yoksa ALU'dan mı geleceğini seçmektir.

## 11. Tek çevrimli kontrol birimi

Kurulan tek çevrimli işlemci R-tipi komutları, lw ve sw'yi ve beq'i çalıştırabilir (ekrandan, 01:35:00). Kontrol birimi komutu alıp çözer ve kontrol işaretlerini üretir. Girişleri op (bit 6:0), funct3 (bit 14:12), funct7'nin 5. biti (komutun bit 30'u) ve ALU'dan gelen Zero bayrağıdır. Büyüktür ve küçüktür karşılaştırmaları gerekseydi Negative, Carry, Overflow gibi bayraklar da alınırdı; şimdilik yalnız Zero olduğu için beq ve bne gibi komutlar yapılabilir.

Eşzamanlı (saatle çalışan) elemanlar PC, yazmaç dosyası ve veri belleğidir; saatin yükselen kenarından sonra bir gecikmeyle girişlerini çıkışa yansıtırlar.

### 11.1 lw için kontrol işaretleri

Hoca aradan önce lw için işaretleri tek tek kurar:

- ALUSrc = 1: ALU'nun ikinci girişine sabit gelmelidir.
- RegWrite = 1: bellekten okunan veri yazmaca yazılır.
- ALUControl = 000: toplama.
- ImmSrc = 00: I-tipi sabit.
- MemWrite = 0: belleğe yazılmaz, yalnız okunur.
- ResultSrc = 1: bellekten okunan değer yazmaca gitmelidir.
- PCSrc = 0: dallanma yoktur, PC rutin olarak 4 artar.

Aradan sonra hoca soyutlamanın yararını vurgular: bellek kutu olarak konur, içiyle hiç uğraşılmaz. Bu soyutlama sayesinde böyle bir işlemci kutusu kopyalanarak çok çekirdekli bir versiyon da yapılabilir; tabii kontrol işaretlerinin iyi yönetilmesi gerekir.

### 11.2 Ana çözücü ve ALU çözücü

Kontrol biriminin içi iki temel bileşenden oluşur (ekrandan, 02:00:00):

- **Ana çözücü (main decoder):** op'un 7 bitini alır. Komutun ne yapacağı op'tan bilinir; örneğin beq'in op kodu gelince dallanma yapılacağı, yazmaca ya da belleğe yazılıp yazılmayacağı bilinir. RegWrite, ImmSrc, ALUSrc, MemWrite, ResultSrc, Branch ve ALUOp'u üretir.
- **ALU çözücü (ALU decoder):** ALUOp, funct3 ve funct7'nin 5. bitini alıp ALUControl'ü üretir.
- PCSrc, Branch ile Zero'nun AND'idir.

Hoca kitabın son sayfasındaki RISC-V komut özeti tablosunu açar (ekrandan, 01:55:00). Tablonun bir kısmı komutların nasıl alanlara ayrılacağını, bir kısmı ne işlem yaptıklarını, tiplerini, op, funct3 ve funct7 değerlerini verir. Gruplandığında:

- add, sub, sll, slt, xor gibi bütün R-tipi ALU komutlarının op kodu aynıdır: 51 (0110011). Op'ta 51 görülünce komutun yazmaçlardan okuyacağı, ALU'yu kullanacağı, sonucu yazmaca yazacağı, PC'yi değiştirmeyeceği ve veri belleğiyle işi olmadığı bilinir.
- lw'nin op kodu 3, sw'ninki 35'tir; ikisi farklıdır.
- beq, bne, blt gibi bütün dallanma komutlarının op kodu aynıdır: 99.

Yani yapılacak işin genel karakteri op kodunda saklıdır; PCSrc ve ResultSrc gibi bitler op'tan çıkarılabilir. Hoca çözücüyü şifre çözme işine benzetir: op'taki bitleri çözüp ilgili işaretleri üretir.

funct3'e bakıldığında toplama ile çıkarmanın ikisinde de 000 olduğu görülür; farkı funct7 belirler. Hoca bunun nedenini büyük olasılıkla toplayıcı ve çıkarıcının aynı donanımda gerçeklenmesine bağlar. Diğer işlemlerde funct3 farklılaşır: and 111, or 110; srl ve sra'nın ikisinde 101. Birbirine benzeyen komutların funct3 kodları da benzerdir.

### 11.3 Ana çözücü tablosu

Hoca tabloyu öğrencilere sorarak doldurur (ekrandan, 02:05:00; tamamlanmış hali ekrandan, 02:15:00):

| op | Komut | RegWrite | ImmSrc | ALUSrc | MemWrite | ResultSrc | Branch | ALUOp |
|---|---|---|---|---|---|---|---|---|
| 3 | lw | 1 | 00 | 1 | 0 | 1 | 0 | 00 |
| 35 | sw | 0 | 01 | 1 | 1 | X | 0 | 00 |
| 51 | R-tipi | 1 | XX | 0 | 0 | 0 | 0 | 10 |
| 99 | beq | 0 | 10 | 0 | 0 | X | 1 | 01 |

Satırların gerekçeleri:

- **lw:** **Soru:** lw gelince RegWrite 1 mi olur, 0 mı? **Cevap:** Bir öğrenci x6'ya yazıldığı için 1 olacağını söyler. lw bellekten okuyup yazmaca yazar; ImmSrc = 00, ALUSrc = 1, toplama yapılır.
- **sw:** Alınan bir yazmaç değeri veri belleğine yazılır, yani MemWrite = 1. **Soru:** ResultSrc ne olmalı? **Cevap:** Bir öğrenci fark etmeyeceğini söyler. RegWrite = 0 olduğu sürece yazmaca yazılmayacağı için mux'ın çıkışı önemsizdir; bu yüzden "don't care" (X) yazılır. ALU yine toplama yapar.
- **R-tipi:** Yazmaca yazılır (RegWrite = 1). Sabit kullanılmadığı için ImmSrc önemsizdir (XX), ALUSrc = 0'dır. Belleğe yazılmaz; sonuç ALU'dan gelir (ResultSrc = 0); PC değişmez (Branch = 0); ALUOp = 10.
- **beq:** Yazmaca yazılmaz. Sabit çekilir, çünkü PC'ye eklenecek öteleme sabittir (ImmSrc = 10). İki yazmacın farkı alınacağı için ALUSrc = 0'dır. Belleğe yazılmaz. **Soru:** Sonucun yazmaçtan mı veriden mi geleceği neden önemsiz? **Cevap:** İki değer çıkarılıp yalnız Zero bayrağına bakılır, sonucun kendisiyle iş yoktur ve yazma da yapılmaz. Branch = 1, ALUOp = 01'dir.

> **Hocanın vurgusu:** "Hiç anlamadım" demek de bir seçenektir; anlaşılmayan bir yer varsa sorulmalıdır.

### 11.4 ALU çözücü

ALU'nun kontrol kodları öğrencilerin ödevde tasarladığı ALU ile aynıdır: 000 toplama, 001 çıkarma, 010 AND, 011 OR, 101 set less than (ekrandan, 02:10:00). ALUControl'ün komutlara karşılığı:

| Komut | ALUControl |
|---|---|
| lw, sw | 000 (add) |
| beq | 001 (subtract) |
| add | 000 (add) |
| sub | 001 (subtract) |
| slt | 101 (set less than) |
| or | 011 (or) |
| and | 010 (and) |

- ALUOp = 00 lw ve sw'de verilir; ikisinde de bir yazmacın belirli bir ötelemesine gidildiği için toplama yapılır, funct alanları ne olursa olsun.
- ALUOp = 01 beq'te verilir; iki yazmacın farkı alınıp eşitliğe bakıldığı için çıkarma yapılır.
- ALUOp = 10 ise bir yazmaç işlemi yapılacağı kesindir; hangi işlem olduğunu funct3 kabaca belirler, add ile sub'ı ayırmak için op'un 5. biti ile funct7'nin 5. biti birlikte kullanılır. Hoca tabloda add için üç çift, sub için bir çift verildiğini gösterir; diğer işlemlerde bu bitler önemsizdir.

<!-- BELİRSİZ: ALU çözücü tablosunun ALUOp/funct3/{op5, funct7_5} sütunları karelerde görünmüyor; hoca bu çiftlerin anlamını derste kesinleştirmeden geçti. -->

> **Ek bilgi (derste anlatılmadı):** Harris ve Harris'in tablosunda ALUOp = 10 ve funct3 = 000 iken {op5, funct7₅} = 00, 01 ya da 10 ise toplama, 11 ise çıkarma seçilir. op5, R-tipi (op = 0110011) ile I-tipi ALU komutlarını (op = 0010011) ayırır; addi'de funct7 alanı sabitin parçası olduğundan, bit 30'u 1 olan bir sabit yanlışlıkla çıkarma seçtirmesin diye büyük olasılıkla bu birleşim kullanılır.

Kitabın örneğinde bir and komutunun akışı izlenir: komut getirilir, alanları yazmaç dosyasına ve kontrol birimine dağıtılır. Kontrol birimi R-tipi olduğu için RegWrite = 1, ALUSrc = 0, MemWrite = 0, ResultSrc = 0, Branch = 0 ve ALUOp = 10 üretir; ALU çözücü funct3'ten AND'e karşılık gelen ALUControl = 010'u üretir. PC'nin değeri değişmez, PC + 4 kullanılır.

## 12. Genişletme: I-tipi ALU komutları

Mevcut işlemci R-tipi işlemleri, lw, sw ve bir dallanmayı yapabilir. Toplama gibi işlemlerin bir de sabitli sürümü vardır: add iki yazmacı toplayıp hedef yazmaca yazarken addi birinci yazmacın üzerine bir sabit ekler. İşlemci bunları da destekleyecek şekilde genişletilir.

Tek fark, ALU'nun ikinci girişine yazmaç yerine sabitin gelmesidir; bunun için ALUSrc = 1 olmalıdır. Kural: sabitli bir aritmetik işlem varsa ALUSrc her durumda 1'dir.

Örnek olarak x5'in üzerine 5 ekleyip x9'a yazan bir komut düşünülür:

- Yazma yazmaca yapılacağı için RegWrite = 1.
- ALU'nun ikinci girişine sabit gelmesi gerektiği için ALUSrc = 1.
- Belleğe yazılmaz: MemWrite = 0.
- Sonuç ALU'dan gelir: ResultSrc = 0.
- Dallanma yoktur: Branch = 0.
- ALUOp = 10.
- ImmSrc = 00, çünkü bu da I-tipi bir komuttur.

Ana çözücü tablosuna eklenen satır (ekrandan, 02:15:00):

| op | Komut | RegWrite | ImmSrc | ALUSrc | MemWrite | ResultSrc | Branch | ALUOp |
|---|---|---|---|---|---|---|---|---|
| 19 | I-tipi | 1 | 00 | 1 | 0 | 0 | 0 | 10 |

Böylece sabitli fonksiyonlar kolayca gerçeklenmiş olur; tek değişiklik ALU'nun seçim bacağının sabitten getirilmesidir.

## 13. Genişletme: jal komutu

jal (jump and link), beq'e benzer ama bir fonksiyona dallanırken PC'nin değerini bir yazmaca kaydeder (ekrandan, 02:20:00). Kitaptaki tabloya göre `jal rd, label` iki iş yapar: rd ← PC + 4 ve PC ← JTA (atlama hedef adresi) (ekrandan, 02:40:00). Bu yüzden branch komutlarıyla karıştırılmamalıdır.

**Soru:** Fonksiyona dallanmak gibi mi oluyor? **Cevap:** Evet. Örneğin bir yerde `jal ra, Label` çağrılır, Label başka bir adrestedir. Fonksiyon bitip geri dönüldüğünde jal'ın altındaki komuttan devam edilmelidir; bu yüzden PC'nin 4 fazlası ra'ya (genel olarak rd'ye) yedeklenir.

Slayttaki gereksinimler:

- beq'e benzer, ama atlama her zaman yapılır: PCSrc = 1 olmalıdır.
- Sabit formatı farklıdır: yeni bir ImmSrc değeri, 11 gerekir.
- jal, PC + 4'ü hesaplayıp rd'ye yazmalıdır: PC + 4, toplayıcıdan ResultSrc mux'ı üzerinden alınır.

### 13.1 PCSrc'nin yeni mantığı

Önceden PCSrc yalnız dallanma komutu geldiğinde ve Zero = 1 olduğunda 1 oluyordu. Şimdi ana çözücünün ürettiği yeni bir Jump işareti de PC'nin kaynağını değiştirebilir:

$$\text{PCSrc} = (\text{Branch} \land \text{Zero}) \lor \text{Jump}$$

Branch ve Jump ayrı çıkışlardır, çünkü farklı işlevler sağlarlar; ama ikisi de PC kaynağını değiştirdiği için bir yerde birleşirler.

### 13.2 Sabitin oluşturulması

Komut tiplerinde sabitin bitleri farklı yerlerdedir. Extend bloğunun ImmSrc'ye göre oluşturduğu değerler (ekrandan, 02:25:00):

| ImmSrc | ImmExt | Komut tipi |
|---|---|---|
| 00 | {{20{instr[31]}}, instr[31:20]} | I-tipi |
| 01 | {{20{instr[31]}}, instr[31:25], instr[11:7]} | S-tipi |
| 10 | {{19{instr[31]}}, instr[31], instr[7], instr[30:25], instr[11:8], 1'b0} | B-tipi |
| 11 | {{12{instr[31]}}, instr[19:12], instr[20], instr[30:21], 1'b0} | J-tipi |

J-tipinde sabit en zor sıralanmış olandır (imm[20,10:1,11,19:12], 20 bit; ardından rd ve op). Hoca bu sıralamayı çözmenin tasarımcının işi olmadığını, işin buna ait donanımı tasarlamak olduğunu söyler: komut geldiğinde tipi bilinir (örneğin lw I-tipidir), bu bilgi ImmSrc ile Extend bloğuna verilir ve blok ilgili bitleri çekerek sabiti oluşturur.

### 13.3 jal için kontrol işaretleri

- RegWrite = 1: PC + 4 yazmaca yazılır.
- ImmSrc = 11: J-tipi sabit.
- ALUSrc: önemsiz, çünkü ALU ile bir işlem yapılmaz.
- MemWrite = 0.
- ResultSrc: Yazmaca yazılacak değer artık üç kaynaktan gelebilir: ALU, veri belleği ya da PC + 4. Bu yüzden ResultSrc mux'ına PC + 4 için üçüncü bir giriş eklenir ve ResultSrc 2 bitlik olur (slayttaki mux girişleri 00, 01, 10'dur, ekrandan 02:30:00). jal için PC + 4 girişi seçilir.
- Branch = 0: jump ile branch aynı değildir.
- Jump = 1.
- ALUOp: önemsiz.

<!-- BELİRSİZ: jal satırının tablo karesi yok; ResultSrc = 10 değeri mux girişlerinin sırasından (00 ALU, 01 bellek, 10 PC+4) ve altyazıdaki "1-0" ifadesinden çıkarıldı. -->

## 14. Kritik yol ve tek çevrimli işlemcinin performansı

Programın çalışma süresi yine komut sayısı × CPI × çevrim süresi ile hesaplanır. Burada önemli kavram **kritik yol**dur (critical path). Dersin başında farklı komutların aynı sürede tamamlanmayabileceği söylenmişti. Kritik yol, tasarlanan donanımda en çok bloktan geçildiğinde geçen süredir; $T_c$ bu yola göre belirlenir.

Tek çevrimli işlemcide kritik yolu lw belirler (ekrandan, 02:30:00). Yol şöyledir: saat kenarı gelir; PC'den komut belleğine erişilir; komut çıkar; kontrol birimi komutu çözer, yazmaç dosyası okunur; ALU işlem yapar; sonuç veri belleğine gider; okunan veri sonuç mux'ından geçip yazmaç dosyasına yazılır. Bütün bunların süreleri toplandığında en uzun yol kritik yolu verir.

$$T_{c\_single} = t_{pcq\_PC} + 2t_{mem} + t_{RFread} + t_{ALU} + t_{mux} + t_{RFsetup}$$

- $t_{pcq\_PC}$: PC yazmacının saat kenarından çıkışa gecikmesi.
- $2t_{mem}$: komut belleğinden okuma ve veri belleğine erişim; iki bellek farklıdır.
- $t_{RFread}$: aslında yazmaç dosyası okuması ile kontrol çözücü/Extend yolundan uzun olanı alınır.
- $t_{ALU}$, $t_{mux}$: ALU hesabı ve sonuç mux'ının gecikmesi.
- $t_{RFsetup}$: Bir öğrenci bunun yazma işlemi olabileceğini söyler; hoca yazmaç dosyasına yazma için gereken hazırlık süresi olduğunu onaylar.

Hoca bellekten okumanın zaman alıcı olduğunu, süreyi en çok bellek erişiminin kısıtladığını vurgular; yapılan işleme göre ALU da kısıtlayıcı olabilir. Yazmaç dosyasına erişim çoğunlukla daha hızlıdır.

### 14.1 Sayısal örnek

Gecikmeler slaytta pikosaniye cinsinden verilir (ekrandan, 02:35:00). **Soru:** Piko kaçtı? **Cevap:** Öğrenciler $10^{-12}$ der; 1 ps = $10^{-12}$ s.

| Eleman | Parametre | Gecikme (ps) |
|---|---|---|
| Yazmaç clock-to-Q | $t_{pcq\_PC}$ | 40 |
| Yazmaç setup | $t_{setup}$ | 50 |
| Çoklayıcı | $t_{mux}$ | 30 |
| AND-OR kapısı | $t_{AND-OR}$ | 20 |
| ALU | $t_{ALU}$ | 120 |
| Çözücü (kontrol birimi) | $t_{dec}$ | 25 |
| Extend birimi | $t_{ext}$ | 35 |
| Bellek okuma | $t_{mem}$ | 200 |
| Yazmaç dosyası okuma | $t_{RFread}$ | 100 |
| Yazmaç dosyası setup | $t_{RFsetup}$ | 60 |

En büyük gecikmeler ALU (120 ps), bellek okuma (200 ps) ve yazmaç dosyası okumadır (100 ps). Hesap (ara adım eklendi):

$$T_c = 40 + 2(200) + 100 + 120 + 30 + 60 = 750\ \text{ps}$$

$$f = \frac{1}{T_c} = \frac{10^{12}}{750}\ \text{Hz} \approx 1{,}33\ \text{GHz}$$

Tasarlanan işlemcinin frekansı 1,33 GHz'den yüksek olamaz. Daha yüksek olursa bir komut bitmeden sonraki komut alınır; bu yapılmaması gereken bir şeydir.

100 milyar komutluk bir program, her komut bir çevrimde işlendiğinde:

$$100 \times 10^{9} \times 750 \times 10^{-12}\ \text{s} = 75\ \text{s}$$

### 14.2 Bellek hiyerarşisine kısa bir bakış

Örnekte bellek erişiminin ne kadar belirleyici olduğu görülür; hoca konuyu bellek hiyerarşisine bağlar. İşlemcinin içinde yazmaç dosyası, işlemcinin bağlı olduğu bir ana bellek (RAM) ve bir disk (HDD ya da SSD) vardır. Yazmaç en hızlı erişilen bellektir; bu yüzden mümkünse işlemler yazmaçlar üzerinde yapılır. Yapılamıyorsa bilgi bellekten getirilir, bu daha uzun sürer. Bilgi RAM'de de yoksa önce diskten RAM'e, sonra RAM'den yazmaca taşınır. RAM çok küçükse sürekli diskten RAM'e ve RAM'den yazmaca taşıma yapılacağı için işler çok uzun sürer. Konu sonraki derslerde ayrıntılı işlenecektir.

### 14.3 Çok çevrimli mantığa giriş

750 ps'lik periyot işlemcinin frekansını kısıtlar. Hoca bunun nasıl kısaltılabileceğini gösterir: veri yolundaki iş, yaklaşık 250, 200 ve 160 ps'lik üç iş paketine bölünür. Her paket bir saat çevriminde çalıştırılabilirse periyot en uzun paket olan 250 ps seçilebilir; bu, 750 ps'nin üçte biridir ve frekans üç katına çıkar.

> **Ders sonrası not:** Hoca frekansı 1,2 GHz'e yuvarlayıp üç katını "3,6 GHz" diye söyledi; 250 ps'lik periyodun tam karşılığı $1/250\ \text{ps} = 4$ GHz'dir. Hoca bunun göründüğü kadar avantajlı olmadığını, ayrıntıya girince görüleceğini belirtir; bir komut artık birden çok çevrim sürdüğü için CPI 1'den büyük olur.

### 14.4 Kitap ve çalışma önerisi

Hoca kitabın bu bölümü çok iyi anlattığını, sunumlardaki bilgilerin kitapla birebir aynı olduğunu belirterek kitabı önerir. Önerdiği çalışma yöntemi şudur: kitabın son sayfasındaki tabloyu yanınıza alıp birkaç komutun makine kodunu elle oluşturun; bu kodu mikro mimarinin nasıl çözdüğünü ve kontrol işaretlerinin ne olması gerektiğini baştan sona izleyin. Bir iki satırlık bir kodun akışını da böyle görmek konuyu oturtur.

> **Hocanın vurgusu:** İşi en çok karıştıran sabitlerdir: S, B ve J tipindeki komutlarda sabitin bitleri dağınıktır ve bunları hizalamak kafa karıştırıcı olabilir. Komut verildiğinde bunu çözebilmek gerekir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:45:00; derste sözlü, 00:46:29–00:49:47): Aşağıdaki program için her komutun ne yaptığını yazmaç-aktarım diliyle ifade edin.

```text
0x1000  L7: lw  x6, -4(x9)
0x1004      sw  x6, 8(x9)
0x1008      or  x4, x5, x6
0x100C      beq x4, x4, L7
```

> **Çözüm (derste verildi):** (1) x6 ← M[x9 − 4]; (2) M[x9 + 8] ← x6; (3) x4 ← x5 OR x6; (4) x4 = x4 ise L7'ye atla. Koşul hep doğru olduğu için program sonsuz döngüdedir.

**Soru 2** (derste sözlü, 00:50:20–00:52:11): Bellekte 0x2000 adresinde 10, x5 = 6, x9 = 0x2004 ise lw'den sonra x6 ne olur, sw hangi adrese yazar?

> **Çözüm (derste verildi):** lw adresi 0x2004 − 4 = 0x2000, x6 = 10. sw adresi 0x2004 + 8 = 0x200C; bu adrese 10 yazılır.

**Soru 3** (ekrandan, 00:55:00): `lw x6, -4(x9)` komutunun makine kodunu alanlarıyla oluşturun ve sabitin −4 olduğunu gösterin.

> **Çözüm (derste verildi):** imm = 111111111100, rs1 = 01001, funct3 = 010, rd = 00110, op = 0000011 → `FFC4A303`. Sabitin bire tümleyeni 000000000011, 1 eklenince 000000000100 = 4; işaret negatif olduğu için −4.

**Soru 4** (derste sözlü, 01:28:04–01:29:57): `beq x4, x4, L7` komutunun (`FE420AE3`) sabiti nedir, dallanma hangi adrese gider?

> **Çözüm (derste verildi):** Sabit −12'dir. 0x100C − 12 = 0x1000, yani L7.

**Soru 5** (ekrandan, 02:05:00): Ana çözücü tablosunda lw, sw, R-tipi ve beq için RegWrite, ImmSrc, ALUSrc, MemWrite, ResultSrc, Branch ve ALUOp değerleri nedir? Neden sw ve beq'te ResultSrc önemsizdir?

> **Çözüm (derste verildi):** Değerler 11.3'teki tablodadır. sw ve beq yazmaç dosyasına yazmaz (RegWrite = 0); mux'ın seçtiği değer hiçbir yere yazılmayacağı için ResultSrc "don't care"dir.

**Soru 6** (ekrandan, 02:35:00): Verilen gecikmelerle tek çevrimli işlemcinin saat periyodunu ve en yüksek frekansını bulun. 100 milyar komutluk bir program ne kadar sürer?

> **Çözüm (derste verildi):** $T_c = 40 + 2(200) + 100 + 120 + 30 + 60 = 750$ ps, $f \approx 1{,}33$ GHz, süre $10^{11} \times 750$ ps = 75 s.

## Dersin Toparlaması

Bu derste RISC-V komutlarını çalıştıran tek çevrimli bir işlemci baştan kuruldu. Önce mikro mimarinin veri yolu ve kontrol biriminden oluştuğu, tek çevrimli işlemcide saat periyodunun en yavaş komuta göre seçildiği ve yürütme süresinin komut sayısı × CPI × $T_c$ olduğu görüldü. PC, komut belleği, yazmaç dosyası ve veri belleğinden oluşan durum elemanları üzerine, dört komutluk bir örnek program aracılığıyla veri yolu komut komut genişletildi: lw için Extend bloğu ve ALU ile adres hesabı, sw için A2–WriteData bağlantısı ve MemWrite, R-tipi için ALUSrc ve ResultSrc mux'ları, beq için Zero bayrağı, PCTarget toplayıcısı ve PCSrc mux'ı eklendi. Ardından kontrol biriminin ana çözücü ve ALU çözücüden oluştuğu, op kodunun komutun genel karakterini taşıdığı gösterildi ve kontrol tablosu dolduruldu. I-tipi ALU komutları ve jal ile işlemci genişletildi.

Son olarak lw'nin belirlediği kritik yol üzerinden tek çevrimli işlemcinin periyodu 750 ps (yaklaşık 1,33 GHz) olarak hesaplandı. İşi daha kısa paketlere bölerek periyodu kısaltma fikri, sonraki derste işlenecek çok çevrimli işlemciye geçişin başlangıcıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
