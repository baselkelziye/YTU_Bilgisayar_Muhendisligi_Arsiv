# Ders 14 Genişletilmiş Notu: Hafıza Birimleri (ROM, SRAM, DRAM) ve 8086'ya Hafıza Bağlama: Tek/Çift Bank ve Adres Çözümleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. ROM: Tanım ve Çeşitleri
- 2. ROM'un İç Yapısı ve Programlanması
- 3. RAM ve SRAM
- 4. DRAM
- 5. 8086 Adres Uzayı: Tek ve Çift Bank
- 6. Hafıza Birimleri İçin Adres Çözümleme
- 7. Örnek 1: FF800H-FFFFFH Arasına 2 Adet ROM
- 8. Örnek 2: 00000H'ten 128 KB'a 4 Adet 32K x 8 RAM
- 9. Örnek 3: F0000H'ten 64 KB'a 4 Adet 16K x 8 ROM
- 10. Örnek Sorular

## 1. ROM: Tanım ve Çeşitleri

Dersin konusu hafıza birimleri ve bunların 8086'nın adres uzayına yerleştirilmesidir. Hoca, adres çözümlemenin önceki derslerde çevre birimleri, kesme ve sayıcı entegreleri için zaten oturtulduğunu, ama hafıza modüllerinde adres çözümlemenin biraz daha karışık olduğunu söyler. Önce hafıza birimlerinin temel yapısı lojik kapı düzeyinde anlatılır, ardından 8086'ya bağlama örneklerine geçilir. ROM, RAM ve Flash ROM yapılarının bilgisayar donanımı dersinde daha ayrıntılı görüleceği de belirtilir.

ROM (Read Only Memory), yalnızca okunabilen bir hafıza birimidir. En önemli özelliği non-volatile olmasıdır: enerji kesildiğinde içeriği kaybolmaz. Hocanın ifadesiyle, ROM kullanan bir bilgisayar ya da dijital tasarım "kendi benliğini unutmamalıdır". Bilgisayardaki BIOS bunun tipik örneğidir, çünkü bilgisayarın nasıl açılacağını tanımlar. Benzer şekilde 8086 tabanlı bir sistemde reset sonrası çalışacak ön programlama da ROM'da tutulur.

ROM çeşitleri, tarihsel sırayla şöyledir:

- **Masked ROM:** Slayta göre üretim aşamasında programlanır, kullanıcı tarafından yeniden programlanamaz ve yüksek miktarda üretim için uygun maliyetlidir (ekrandan, 00:30:00). Programlama tamamen donanımsaldır: bağlantı bir kez yapıldıktan sonra değiştirilemez.
- **PROM (OTP, one-time programmable):** Programlanabilir, ama yalnızca bir kez.
- **EPROM:** Silinip yeniden programlanabilir. Silme için ultraviyole ışık yaklaşık 15-20 dakika tutulur.
- **EEPROM (E²PROM, "E-kare-PROM"):** Elektriksel olarak silinip programlanabilir.
- **Flash ROM:** Daha yeni ve kullanılabilirliği yüksek türdür. USB flash bellekler, güncellenebilen anakart BIOS'ları ve Raspberry Pi gibi gelişmiş gömülü sistemler bu türü kullanır.

Hoca sınavla ilgili olarak bu çeşitlerin tanımlarının sorulabileceğini, ama soruların slayttaki cümlenin aynısı değil derste yapılan açıklamadan geleceğini söyler.

## 2. ROM'un İç Yapısı ve Programlanması

### 2.1 Dekoder ve satır seçimi

ROM'un genel yapısında bir adres girişi ve bir dekoder vardır. Dekoder, adres uçlarındaki değere göre bir satırı (hattı) etkinleştirir. ROM'da yazma yoktur; yalnızca okuma yapılır. A1 ve A0 adres uçları değiştirilerek istenen satırdaki veri okunur.

### 2.2 Kablo bağlantısıyla programlama: 4x4 ROM örneği

Slayttaki 4x4 ROM'da (ekrandan, 00:35:00) her satır (A1A0 = 00, 01, 10, 11) dört sütunu (D3, D2, D1, D0) keser. Her kesişimde bir transistör vardır; sütunlar üstte bir direnç (R) üzerinden VCC'ye bağlıdır. Bir satır seçildiğinde o satırdaki transistörlerin kapısına sinyal gelir. Hücrede kablo bağlantısı yapılmışsa transistör iletime geçer, sütundaki akım toprağa iner ve o bit 0 okunur. Bağlantı yoksa sütun direnç üzerinden 1'de kalır. Yani "programlama" tamamen hangi hücrelere kablo bağlandığına göre yapılır.

Slayttaki programın Adres/Veri tablosu şöyledir (ekrandan, 00:35:00):

| Adres (A1A0) | D3 D2 D1 D0 | Onaltılık |
|---|---|---|
| 00 | 1 0 1 0 | A |
| 01 | 0 0 1 1 | 3 |
| 10 | 0 1 0 1 | 5 |
| 11 | 0 1 1 1 | 7 |

Hoca 00 adresi seçildiğinde 1010 (A) okunduğunu, 11 seçildiğinde 0111 (7) okunduğunu gösterir. Slaytta 10 satırı seçili olarak çizilmiştir ve çıkışta D3..D0 = 0101 görülür. Her hücre bir bitlik veri tutar; hoca bunlara "cell" der.

> **Ders sonrası not:** Hoca Masked ROM'u anlatırken önce "kablo bağlandıysa 1, bağlanmadıysa 0" der, ama hemen ardından slayttaki yapıda kablo bağlanan hücrenin 0 okunduğunu gösterir. Slayttaki devrede bağlantı yapılan hücre 0, bağlantı yapılmayan hücre 1 verir.

### 2.3 $n \times m$ gösterimi

ROM'lar $n \times m$ diye adlandırılır. Burada ilk kısım adreslenebilen satır sayısıdır ($n$ adres ucu ile $2^n$ satır), ikinci kısım veri yolunun bit sayısıdır. 4x4 ROM'da 2 adres ucu ($2^2 = 4$ satır) ve 4 veri ucu vardır.

Hoca bir örnek olarak "12 x 16'lık ROM" der, sonra 12'nin $2^n$ biçiminde olmadığı için bunun çalışmayacağını belirtip örneği 16 x 16'ya çevirir: 16 veri ucu (D0-D15) ve $2^4 = 16$ satır, yani 4 adres yolu ile bir dekoderden satır seçilir.

### 2.4 ROM blok diyagramı

ROM blok diyagramında iki kontrol ucu vardır:

- $\overline{CS}$ (chip select): Çevre birimlerinde, kesme ve sayıcı entegrelerinde olduğu gibi, entegreyi bir adres uzayına yerleştirmek için adres çözümleme devresi tarafından tetiklenir.
- $\overline{OE}$ (output enable): Okuma ucudur; içerideki veri okunur. Veri oku tek yönlüdür.

> **Hocanın vurgusu:** Soruda ROM varsa yalnız okuma ucu tetiklenir. Soruda RAM varsa okuma ve yazma için ayrı ayrı devre tasarlanır.

## 3. RAM ve SRAM

### 3.1 RAM'in türleri

RAM, enerji kesildiğinde içeriği silinen (volatile) bir hafıza birimidir ve bilgisayarlarda ana bellek olarak kullanılır. Rastgele (random) ya da sıralı (sequential) erişim sağlayan çeşitleri vardır.

Hoca en çok karıştırılan noktaya dikkat çeker: SDRAM ile SRAM sık karıştırılır. Bu dersin kapsamında RAM'in iki türü vardır: SRAM (Static RAM) ve DRAM (Dynamic RAM). SDRAM, DRAM'in altındaki bir başlıktır.

### 3.2 SRAM hücresi

SRAM kapı seviyesinde transistörlerle gerçekleştirildiği için çok hızlıdır. Bu yüzden CPU'nun doğrudan işine yarayan birimlerde kullanılır: ön bellek (cache), yığın (stack) gibi. Besleme verildiği sürece (örneğin +5 V) içindeki veriyi tutar.

Slayttaki SRAM hücresi (ekrandan, 00:40:00) iki biçimde çizilmiştir:

- Soldaki gösterim: birbirine geri beslemeli iki evirici (Q ve $\overline{Q}$ düğümleri) ve bunları bit hatlarına bağlayan iki erişim transistörü (M5, M6).
- Sağdaki gösterim: aynı yapının transistör düzeyi; eviriciler M1-M4 transistörlerinden kurulmuştur, VDD ve toprak arasında durur. Toplam 6 transistör vardır.
- WL: word line (adres), BL ve $\overline{BL}$: bit line (veri).

Hoca eviricilerin içindeki transistör mimarisinin lojik devreler ve elektronik derslerinde görüleceğini, burada ayrıntıya girmeyeceğini söyler.

**Yazma:** Alttaki adres yolu, yani word line, hücreyi etkinleştiren hattır. Erişim transistörünün kapısına sinyal verilince transistör iletime geçer. BL'ye 1, $\overline{BL}$'ye 0 verilirse eviricilerin arasındaki değer bu yönde döner ve orada "kilitlenir"; hücreye 1 yazılmış olur. 0 yazmada da karşı taraftan 1 geleceği için yine bir kilitlenme olur. Hoca bunu, kapılardaki gecikmelerden yararlanarak verinin saklanması diye özetler: hücreyi bir kez beslemek, değerin hep orada tutulmasını sağlar.

**Okuma:** Word line etkinleştirildiğinde hücrenin içindeki değer BL ve $\overline{BL}$ hatlarından okunur.

### 3.3 SRAM blok diyagramı

Slayttaki blok diyagramda (ekrandan, 00:45:00) $n$ bitlik adres girişi, $m$ bitlik çift yönlü veri yolu ve üç aktif düşük kontrol ucu vardır. Kapasite $2^n \times m$'dir ve uçların işlemci tarafındaki karşılıkları şöyledir:

- $\overline{RE} \leftrightarrow \overline{RD}$
- $\overline{WE} \leftrightarrow \overline{WR}$
- $\overline{CS} \leftrightarrow$ adres çözümleme

ROM'dan farkı, ayrı bir write enable ve read enable ucunun olmasıdır. Veri oku çift yönlüdür, çünkü RAM'de hem okuma hem yazma yapılır.

> **Hocanın vurgusu:** Soruda RAM deniyorsa okuma ve yazma için mutlaka ayrı ayrı çözümleme yapılır. ROM'da yalnız read enable (output enable) ucu kullanılarak adres çözümleme devresi kurulur.

### 3.4 Dekoder mantığı

Hoca dekoderi hatırlatır: 2'ye 4 dekoderde iki adres ucu ile 00 verildiğinde bir çıkıştan, 01 verildiğinde başka bir çıkıştan değer alınır. Bir hafıza modülü hücrelerden oluşur ve her hücreyi seçmek için bir adres gerekir; adres yolu kaç bit ise o kadar hücre satırı adreslenebilir. 2 bitlik adresle 4 satır seçilir.

8086'nın 20 adres ucunun bir dekodere girdiğini düşünürsek $2^{20}$, yani yaklaşık 1 milyon çıkış ve 1 milyon adreslenebilir hücre satırı elde edilir. Pratikte doğrudan böyle kullanılmaz, ama mantık buradan gelir.

### 3.5 SRAM iç yapısı

Slayttaki iç yapıda (ekrandan, 00:50:00) A2, A1, A0 bir 3'e 8 dekodere girer ve 0-7 numaralı 8 satırdan biri seçilir. Her satırda 4 hücre bloğu vardır, her hücre 1 bit tutar. Bu yapı 8 x 4'lük bir hafızadır.

Örnekte adres uçlarına 001 verildiğinde 1 numaralı çıkış seçilir. Dekoder çıkışlarındaki "bubble"lar, seçilen çıkışın 0 verdiği, diğerlerinin 1 kaldığı anlamına gelir. Hoca çizim üzerinde seçili satıra 0, diğerlerine 1 yazarak gösterir. SRAM hücreleri 0 ile etkinleştiği için bu satırdaki dört hücre etkinleşir.

Bir satırda kaç bit olduğu işlemcinin veri yoluna bağlıdır. Bu örnekte 4 bit vardır. 8086'nın 16 veri ucu olduğu için aynı anda 16 bit okunabilir, ama hafıza blokları genelde 8 bitliktir, çünkü 8 bit 1 bayta karşılık gelir.

Okuma: $\overline{CS}$ adres çözümlemeden gelir; $\overline{OE}$ (read) de verilir. İkisi 0-0 olduğunda VEYA kapısının çıkışı alttaki çıkış tamponlarını etkinleştirir ve veri D3-D0'dan okunur. Tamponlar bütün sütunlara bağlıdır, ama yalnızca seçili satırdaki hücreler etkin olduğu için sadece o satırın verisi okunur. Yazma: $\overline{WE}$ ve $\overline{CS}$ birleşimi hücrelerin yazma girişini etkinleştirir; veriler yalnızca seçili satırdaki hücrelere yazılır.

Hocanın bu bölümde altını çizdiği iki nokta:

- 3 bit adres ile 8 hafıza bloğu (satırı) adreslenebilir.
- Veri yolu kaç bitse, bir satırda paralel olarak o kadar bit aynı anda okunup yazılabilir.

## 4. DRAM

### 4.1 Kapasitör ve tazeleme

DRAM'in SRAM'den farkı, hücrede transistörün yanında bir kapasitör kullanılmasıdır. Bu, iki dezavantaj getirir:

- **Yavaştır.**
- **Tazeleme (refresh) gerektirir:** Kapasitör yüklendikten bir süre sonra kendi üzerinden deşarj olur. Ara ara yeniden yüklenmezse veri kaybolur. Lojik 1, örneğin 5 V demektir; bunu saklamak için kapasitöre düzenli refresh sinyali gönderilmelidir.

Hoca bunu bir kova benzetmesiyle anlatır: kova dolar, sonra yavaş yavaş boşalır; tekrar doldurulmazsa içindeki kaybolur.

> **Ders sonrası not:** Hoca DDR modüllerinin üzerinde yazan "5-5-16" gibi sayıların tazeleme sıklığını gösterdiğini söyledi. Bu sayılar büyük olasılıkla CAS gecikmesi gibi bellek zamanlama (timing) değerleridir, tazeleme sıklığı değildir.

DRAM'in avantajı ucuz olması ve küçük alanda çok daha yüksek kapasite sağlamasıdır. Hoca örnek verir: gigabayt düzeyinde bir cache yoktur, çünkü SRAM tabanlı cache'te gigabayt düzeyindeki bir tasarımı CPU'nun içine sığdırmak mümkün değildir. Cache'ler 32 MB, 64 MB düzeyindedir, ama DRAM modülleri 32 GB, 64 GB'a kadar çıkabilir.

### 4.2 DRAM hücresi ve blok yapısı

DRAM hücresinde yine word line ile etkinleştirilen bir transistör vardır; veri bit line üzerinden kapasitöre depolanır. Depolanan veri sürekli tazelenmezse sönümlenerek kaybolur. DRAM blok diyagramında da write enable ve read enable uçları vardır.

DRAM'in SRAM'den bir farkı da satır (row) ve sütun (column) taraması için ayrı uçlar bulunmasıdır. Hoca, SRAM'deki 3 adres uçlu örneğin 8 x 4 olduğunu hatırlatır, DRAM'de ise aynı 3 adres ucunun satır için 8, sütun için 8 seçenek verdiğini ve böylece $2^6 = 64$ x 4'lük kapasiteye ulaşıldığını söyler.

Slayttaki DRAM iç yapısında (ekrandan, 00:55:00) şu bloklar vardır:

- 12 bitlik adres girişi RADR[11:0].
- $\overline{RAS}$ ile tetiklenen Row Address Latch ve row drivers.
- $\overline{CAS}$ ile tetiklenen Column Address Latch; adres girişi buraya da 12 bit olarak gider.
- DRAM storage cell matrix (hücre matrisi), Sense Amplifiers.
- DIN için data buffer, DOUT için data-out buffer.

Aynı 12 adres ucu bir kez satır, bir kez sütun tutucusuna alınır; bu ikisinin birleşimiyle belirli bir hücre seçilir ve onun verisi veri yolundan okunur. Bu yüzden DRAM, SRAM'e göre çok daha geniş bir alanı adresleyebilir.

> **Ek bilgi (derste anlatılmadı):** Satır ve sütun adresinin aynı uçlardan sırayla verilmesine adres çoklama (address multiplexing) denir. $k$ adres ucu olan bir DRAM'de bu sayede $2^{2k}$ adres elde edilir; 12 uç için $2^{24}$ adres olur.

## 5. 8086 Adres Uzayı: Tek ve Çift Bank

### 5.1 Adres ve veri uçları

Slayttaki temel bilgiler (ekrandan, 01:00:00):

- 8086'nın 20 adres ucu ve 16 veri ucu vardır.
- Hafıza birimleri 8 veri ucuna sahiptir.
- 8086 çift adresten 16 bitlik, tek adresten 8 bitlik, çift adresten 8 bitlik işlemleri bir okuma/yazma çevriminde yapabilmelidir.

Hoca ezberlenmesi gereken temel değerleri tahtaya yazar: $2^{10} = 1K$, $2^{20} = 1M$, $2^{30} = 1G$, $2^{40}$ = tera.

20 adres ucuyla 00000H'ten FFFFFH'e kadar $2^{20}$ = yaklaşık 1 milyon satır adreslenir. Hafıza birimleri 8 bit olduğundan böyle düz bir blok 1M x 8 olur, yani 1 MB. 8086'nın 16 veri ucunun yalnızca 8'ini kullanmak etkili bir çözüm değildir, çünkü 8 veri ucu sürekli boşta kalır.

### 5.2 Çift ve tek bank gösterimi

Bunun yerine şu gösterime gidilir: fiziksel olarak hafıza aynı düz bloktur, ama çift adresler bir sütuna, tek adresler yanındaki sütuna yazılır. 00000 bir tarafa, 00001 yanına, 00010 bir alt satırın çift tarafına, 00011 tek tarafına yazılır. Böylece her satırda 8 + 8 = 16 bit olur ve tek seferde 16 bit çekilebilir. Bu yapıda satır sayısı 1M değil 512K olur: 512K x 16. Kapasite değişmez, yine 1 MB'tır (slayttaki çizimde "512K x 16 = 1 MB", ekrandan, 01:00:00). Hoca bu ayrımın fiziksel olmadığını, 16 veri ucunu efektif kullanmak için yapılan bir gösterim olduğunu birkaç kez vurgular.

Bu gösterimde çift banktaki bütün adreslerde A0 = 0, tek banktakilerde A0 = 1'dir. Bu yüzden A0 ve $\overline{BHE}$ (bus high enable) uçları bank seçimi için kullanılır.

### 5.3 A0 ve $\overline{BHE}$ kombinasyonları

$\overline{BHE}$ 0 olduğunda verinin D8-D15 aralığına yükleneceğini gösterir.

- **Çift adresten 8 bit:** A0 = 0 verilerek çift bank seçilir, $\overline{BHE}$ = 1 verilerek tek bank seçilmez. Çift adresteki 8 bit tek çevrimde veri yolunun düşük anlamlı 8 bitine (D0-D7) okunur ya da yazılır.
- **Tek adresten 8 bit:** A0 = 1 verilerek çift bank seçilmez, $\overline{BHE}$ = 0 verilerek tek adresteki 8 bit yüksek anlamlı D8-D15'e yüklenir. Okuma ya da yazma fark etmez.
- **Çift adresten 16 bit:** A0 = 0 ve $\overline{BHE}$ = 0 verilir. Tek adresteki 8 bit D8-D15'e, çift adresteki 8 bit D0-D7'ye gider; tek çevrimde 16 bit okunur. Bölmenin asıl gücü buradan gelir.

Slayttaki "çift adresten 16 bit işlem" çiziminde (ekrandan, 01:05:00) Odd Bank x+1, x+3 adreslerini, Even Bank x, x+2 adreslerini tutar. A1-A19 iki banka ortak gider; Odd Bank $\overline{BHE}$ = 0 ile seçilir ve D8-D15'e bağlıdır, Even Bank A0 = 0 ile seçilir ve D0-D7'ye bağlıdır. Hoca yanına AL'nin D0-D7'den, AH'nin D8-D15'ten aynı anda geldiğini ve böylece iki baytın tek çevrimde AX'e alındığını not eder.

### 5.4 Tek adresten 16 bit işlem

Hoca burada sınıfa bir soru yöneltir: çift adresten 16 bit, tek adresten 8 bit ve çift adresten 8 bit işlem tek çevrimde yapılabiliyor; tek adresten 16 bitlik işlem de tek çevrimde yapılamaz mı?

Cevap hayırdır. Tek adresten başlayan 16 bitlik okumada sonraki bayt bir sonraki çift adrestedir, yani bir alt satırdadır. Tek adresi seçmek için A0 = 1 verilmelidir, ama bu çift bankı tamamen kapatır. A0 = 0 verilirse adres yeniden çift adrese döner. Bu yüzden:

> **Hocanın vurgusu:** 8086 adres uzayında tek adresten 16 bitlik işlem hiçbir zaman tek çevrimde yapılamaz.

Bu işlem iki çevrimde yapılır:

- 1. çevrim: A0 = 1, $\overline{BHE}$ = 0. Tek adresteki bayt D8-D15'ten alınır.
- 2. çevrim: A0 = 0, $\overline{BHE}$ = 1. Sonraki çift adresteki bayt D0-D7'den alınır.

Hoca olası bir karışıklığı da önceden giderir: "çift adresten 16 bit" demek çift adres ve ondan sonraki tek adres demektir. "Tek adresten 16 bit" ise tek adres ve ondan sonraki çift adres demektir. İkisinin adresleri farklıdır, bu yüzden biri tek çevrimde yapılabilirken diğeri yapılamaz.

## 6. Hafıza Birimleri İçin Adres Çözümleme

### 6.1 Genel kurallar

Hafıza ve giriş-çıkış birimleri aynı adres ve veri yollarını kullandığı için adres çözümleme devresi gerekir. Mantık önceki konulardakiyle aynıdır: hafıza bloklarının $\overline{CS}$ uçları etkinleştirilip devre dışı bırakılarak çözümleme yapılır. Slayttaki kurallar (ekrandan, 01:10:00):

- AÇ (adres çözümleme) lojiği ile hafıza birimi için $\overline{CS}$ işareti üretilir.
- A1-Ai, hafıza biriminin adres uçlarına bağlanır.
- A(i+1)-A19 uçları AÇ lojiğine girdi olur.
- $M/\overline{IO}$ ucu AÇ'de kullanılırsa isolated I/O, kullanılmazsa memory mapped I/O.
- A0 ve $\overline{BHE}$ AÇ'de kullanılırsa separate bank decoder yöntemi.
- A0 ve $\overline{BHE}$, $\overline{RD}$ ve $\overline{WR}$ işaretleriyle birleştirilerek kullanılıyorsa separate bank strobe yöntemi.

Çevre birimi ve kesme entegrelerinden farkı, hafıza biriminin kendi adres uçlarının da olmasıdır. Hocanın örneği: hafıza birimi 12 adres uçlu olsun (A0-A11). Bu uçlar işlemcinin adres uçlarına doğrudan bağlanır, çünkü hafızanın içindeki hücreyi seçmek için kullanılır ve adres çözümlemede kullanılmaz. Adres çözümleme yalnızca kalan yüksek anlamlı uçlarla (bu örnekte A12-A19) yapılır.

Hoca isolated ve memory mapped I/O'yu hatırlatır: şimdiye kadar hep isolated I/O kullanıldı ve sorularda da genelde bu kullanılır. Memory mapped I/O'da hafızanın içinde I/O için adres ayrılır; bu konuya çok girilmeyecektir.

### 6.2 Separate bank decoder ve separate bank strobe

İki yöntemde de A0 ve $\overline{BHE}$ kullanılır; fark, nerede kullanıldıklarıdır. Slayttaki çizim (ekrandan, 01:15:00):

- **Separate bank decoder (soldaki çizim):** $\overline{BHE}$, A0 ve Ai+1-A19 AÇ lojiğine girer. AÇ lojiği iki ayrı çıkış üretir: $\overline{CS}_{\text{tek}}$ tek adresler bloğuna, $\overline{CS}_{\text{çift}}$ çift adresler bloğuna gider. A1-Ai iki bloğa ortak bağlanır. $\overline{RD}$ iki bloğun $\overline{RE}$ ucuna, $\overline{WR}$ iki bloğun $\overline{WE}$ ucuna ortak gider.
- **Separate bank strobe (sağdaki çizim):** AÇ lojiğine yalnız Ai+1-A19 girer ve tek bir $\overline{CS}$ iki bloğa birden gider. A1-Ai yine ortaktır. Okuma ve yazma işaretleri VEYA kapılarıyla bölünür:
  - $\overline{BHE}$ + $\overline{RD}$ → $\overline{RD}_{\text{tek}}$ (tek bloğun $\overline{RE}$'si)
  - A0 + $\overline{RD}$ → $\overline{RD}_{\text{çift}}$ (çift bloğun $\overline{RE}$'si)
  - $\overline{BHE}$ + $\overline{WR}$ → $\overline{WR}_{\text{tek}}$ (tek bloğun $\overline{WE}$'si)
  - A0 + $\overline{WR}$ → $\overline{WR}_{\text{çift}}$ (çift bloğun $\overline{WE}$'si)

Hoca strobe yönteminin işleyişini bir okuma örneğiyle anlatır: yalnız tek adresten okumak istenirse A0 = 1 verilir. VEYA kapısı nedeniyle $\overline{RD}_{\text{çift}}$ 1 olur, çift blok seçili olsa da okumaya etkinleşmez. $\overline{BHE}$ = 0 ve işlemciden gelen $\overline{RD}$ = 0 olduğu için $\overline{RD}_{\text{tek}}$ = 0 olur ve yalnız tek adreslerden okunur.

Hoca dekoder gösterimini de hatırlatır: 3'e 8 ve 2'ye 4 dekoderlerde etkinleştirme girişinde bubble varsa giriş 0'da, yoksa 1'de etkindir. Çıkışlarda bubble varsa seçilen çıkıştan 0, diğerlerinden 1 alınır.

## 7. Örnek 1: FF800H-FFFFFH Arasına 2 Adet ROM

### 7.1 Soru ve analiz

Bu sorunun dokümanı olmadığı için hoca soruyu ekrana yazar (ekrandan, 01:25:00): 8086 adres uzayında FF800H-FFFFFH aralığına 2 adet 8 bitlik ROM yerleştirilecektir. Gerekli adres çözümleme devresi gerçeklenecek ve bütün uç bağlantıları çizilecektir. ROM olduğu için yazma ucu yoktur, yalnız okuma ucu vardır.

> **Hocanın vurgusu:** Bu tür hafıza yerleştirme ve 8086'ya bağlama sorularında önce soru iyi analiz edilmelidir.

Önce aralığın uçları ikiliye açılır (ekrandan, 01:25:00):

```text
FFFFF -> 1111 1111 1111 1111 1111
FF800 -> 1111 1111 1000 0000 0000
```

Sağdaki 11 bit değişmektedir (A0-A10). 11 uç ile $2^{11}$ = 2K satır adreslenir; değişen kısım 000H'den 7FFH'e gider. ROM'lar 8 bitlik olduğundan bu 2 KB demektir. İki adet ROM istendiği için her biri 1 KB olacaktır (ekrandan, 01:30:00).

### 7.2 Tek ve çift bank

ROM'lar 8 bitlik, veri yolu ise 16 bitliktir. Bu yüzden 2 KB'lık alan iki banka ayrılır: 1 KB tek bank, 1 KB çift bank. Fiziksel olarak düşünülen yapı 2K satır ve 8 veri yoluna sahiptir; çiftler bir bloğa, tekler başka bir bloğa yerleştirilir. Çizimdeki adresler (ekrandan, 01:30:00):

- Çift bank: FF800 ... FFFFE
- Tek bank: FF801 ... FFFFF

Çift adreslerin ikili açılımı:

```text
FFFFE -> 1111 1111 1111 1111 1110
FF800 -> 1111 1111 1000 0000 0000
```

Çift adreslerde A0 = 0, tek adreslerde A0 = 1'dir. Çift adresten başlayan 16 bitlik okuma için $\overline{BHE}$ de 0 yapılabilir.

A1-A10 arasındaki 10 adres ucuna dokunulmaz; bunlar doğrudan entegrelere gider ve seçilen bankın içindeki satıra ulaşmayı sağlar. Doğrulama: $2^{10}$ = 1K; her ROM 1 KB, biri tek biri çift, toplam 2 KB.

Uçların görevleri (ekrandan, 01:35:00):

- A19-A11: AÇ, ortak değer (hepsi 1).
- $\overline{BHE}$, A0: tek/çift ayrımı.
- $M/\overline{IO}$: hafızayı seçmek için.

### 7.3 Birinci çözüm: separate bank decoder

Bu yöntemde A0 ve $\overline{BHE}$ adres çözümlemede kullanılır. Her ROM 1 KB'tır ve kendi içinde 10 adres ucu (A0-A9) vardır. Bu uçlara işlemcinin A1-A10 uçları bağlanır; işlemcinin A0'ı tek/çift ayrımı için kullanıldığından ROM'lara verilmez. $\overline{RD}$ ROM'ların $\overline{OE}$ ucuna gider.

Veri yolunda tek/çift ayrımı çok önemlidir. $\overline{BHE}$ = 0 iken etkinleşecek ROM (tek adresler), çıkışı D0-D7 olsa da işlemcinin D8-D15 uçlarına bağlanır. Diğer ROM (çift adresler) işlemcinin D0-D7 uçlarına bağlanır.

Çizime göre (ekrandan, 01:40:00):

```text
Tek ROM (1 KB):
  A0-A9  <- MP A1-A10
  OE#    <- RD#
  D0-D7  -> MP D8-D15
  CS#    <- NAND( A11 ... A19, M/IO#, not(BHE#) )

Çift ROM (1 KB):
  A0-A9  <- MP A1-A10
  OE#    <- RD#
  D0-D7  -> MP D0-D7
  CS#    <- NAND( A11 ... A19, M/IO#, not(A0) )
```

A11-A19'un hepsi 1 olduğunda NAND çıkışı 0 olur ve entegre seçilir. $\overline{BHE}$ 0 geldiğinde NAND'a 1 girmesi için tersi alınır; aynı şekilde A0'ın da tersi alınır. Hafıza seçildiğinde $M/\overline{IO}$ = 1 olduğundan o da doğrudan NAND'a girer. Böylece $\overline{BHE}$ tek ROM'u, A0 çift ROM'u etkinleştirir. Sonuçta FF800H-FFFFFH arasına 2 adet 1 KB'lık, toplam 2 KB'lık ROM yerleştirilmiştir.

### 7.4 İkinci çözüm: separate bank strobe

Bu yöntemde $\overline{CS}$ için $\overline{BHE}$ ve A0 kullanılmaz. Çizime göre (ekrandan, 01:45:00):

```text
CS# (iki ROM ortak) <- NAND( A11 ... A19, M/IO# )

Tek ROM:  OE# <- OR( RD#, BHE# ),  çıkış -> MP D8-D15
Çift ROM: OE# <- OR( RD#, A0 ),    çıkış -> MP D0-D7
```

$\overline{RD}$ ve $\overline{BHE}$ ikisi 0 geldiğinde VEYA kapısı 0 üretir ve tek ROM'un çıkışı D8-D15'e açılır. $\overline{RD}$ ve A0 ikisi 0 geldiğinde çift ROM etkinleşir ve veri düşük anlamlı D0-D7'ye konur.

## 8. Örnek 2: 00000H'ten 128 KB'a 4 Adet 32K x 8 RAM

### 8.1 Soru ve analiz

Soru (ekrandan, 01:55:00): 32K x 8 RAM modülleri kullanılacaktır. 4 adet RAM ile 00000H adresinden başlayan 128 KB'lık bir alana RAM'ler yerleştirilecektir. RAM olduğu için hem okuma hem yazma için devre kurulmalıdır.

Analiz (ekrandan, 01:55:00):

- $4 \times (32K \times 8)$ = 128 KB, yani normalde $128K \times 8$.
- 8086'nın veri yolu 16 bit olduğundan yan yana yerleştirilir ve $64K \times 16$ olur: satır sayısı yarıya iner, genişlik iki katına çıkar.
- Bu örnekte hem adres uzayında (kapasite) genişletme hem veri yolu genişletmesi vardır: 32K'dan 64K'ya, 8 bitten 16 bite. Önceki örnekte yalnız veri yolu genişletmesi vardı.

Bitiş adresi: 128 KB = $2^7 \cdot 2^{10} = 2^{17}$. 64K'nın son adresi 0FFFFH'tir; bunun iki katı 1FFFFH'e kadar gider. Aralık 00000H-1FFFFH'tir ve değişen bitler A0-A16'dır (17 bit).

Her RAM 32K satırdır: $2^{15} = 2^5 \cdot 2^{10}$, yani 15 iç adres ucu (A0-A14) (ekrandan, 02:00:00).

### 8.2 Yerleşim

Dört RAM iki satır ve iki sütun halinde düşünülür: sütunlar veri yolu genişliğini (tek ve çift), satırlar adres uzunluğunu gösterir. Sol taraf tek bank, sağ taraf çift banktır. Her modülün çıkışı D0-D7'dir; işlemci tarafında çift bankların çıkışı D0-D7'ye, tek bankların çıkışı D8-D15'e bağlanır (ekrandan, 02:00:00). Her RAM'in A0-A14 uçları işlemcinin A1-A15 uçlarına bağlanır.

Adres aralığını ikili yazınca A17, A18, A19 bütün aralıkta 0'dır. A16 ise iki RAM çiftini ayırır: ilk çift 00000H-0FFFFH (A16 = 0), ikinci çift 10000H-1FFFFH (A16 = 1). A16'daki bu "anahtarlama" ile satır anlamında hangi RAM çiftinin seçileceği belirlenir.

### 8.3 Dekoder ve strobe ile çözüm

Hoca bu örnekte dekoderi $\overline{CS}$ için, strobe mantığını tek/çift seçimi için kullanır (ekrandan, 02:00:00):

```text
3'e 8 dekoder:
  Girişler: A16, A17, A18
  Y0 (A18 A17 A16 = 000) -> ilk RAM çiftinin (tek + çift) CS#
  Y1 (A18 A17 A16 = 001) -> ikinci RAM çiftinin (tek + çift) CS#
  G1 (aktif yüksek)      <- M/IO#
  G2 (aktif düşük)       <- A19
  G3 (aktif düşük)       <- toprak
```

Hoca dekoderin bir etkinleştirme ucunun aktif yüksek, ikisinin aktif düşük olduğunu hatırlar; aktif yüksek olana $M/\overline{IO}$ (hafıza seçiminde 1), aktif düşüklerden birine henüz kullanılmayan A19 (bu aralıkta 0), diğerine toprak bağlanır.

Satır seçildikten sonra tek mi çift mi olduğu strobe yöntemindeki okuma/yazma sinyalleriyle belirlenir. Hoca sinyallere ad verir:

- $\overline{RD}$ ve $\overline{BHE}$ → $\overline{ZRD}_1$ (tek bank okuma)
- $\overline{RD}$ ve A0 → $\overline{ZRD}_2$ (çift bank okuma)
- $\overline{WR}$ ve $\overline{BHE}$ → $\overline{ZWR}_1$ (tek bank yazma)
- $\overline{WR}$ ve A0 → $\overline{ZWR}_2$ (çift bank yazma)

Böylece tekten okuma, çiftten okuma ve aynı şekilde yazma senaryoları gerçekleştirilmiş olur.

<!-- BELİRSİZ: Hoca okuma/yazma sinyallerini kapı türünü açıkça söylemeden çizdi ("Z read 1'e gitsin"); önceki örnek ve slayttaki strobe yapısına göre bunlar VEYA kapılarıdır. -->

**Soru:** Konu biraz ayrıntılı görünüyor, dönemin sonuna kalması kötü olmadı mı? **Cevap:** Mantığı anlaşılınca basit bir konudur. "Ayrıntı" denilen şey, veri yolu 16 olunca 32K'nın yarıya inmesi gibi noktalardır; biraz çalışmak gerekir. Kayıt yeniden izlenmeli ve internetteki örnek sorular çözülmelidir.

## 9. Örnek 3: F0000H'ten 64 KB'a 4 Adet 16K x 8 ROM

### 9.1 Soru ve analiz

Soru (ekrandan, 02:10:00): 16K x 8 ROM, 4 adet kullanılacak, F0000H adresinden başlayan 64 KB'lık alana yerleştirilecektir. ROM olduğu için yazma sinyaline bakılmaz.

- $4 \times (16K \times 8)$ = 64 KB doğrudur, ama 16 bitlik veri yoluna yerleştirmek için $32K \times 16$ yapılır (2 bayt bir 16 bitlik sözcük ettiği için 32K satır, 16 veri yolu).
- 64 KB, 16 adres ucuna karşılık gelir; 16 ucun hepsi dolarak F0000H'ten FFFFFH'e gidilir.
- Önceki soruya benzer biçimde iki ROM alt alta kullanılmalıdır: hem adres boyutunda hem veri yolunda genişleme vardır.

İkili açılım (ekrandan, 02:10:00):

```text
F0000 -> 1111 0000 0000 0000 0000
         1111 0111 1111 1111 1111   (ilk ROM çiftinin sonu, F7FFF)
         1111 1000 0000 0000 0000   (ikinci ROM çiftinin başı, F8000)
FFFFF -> 1111 1111 1111 1111 1111
```

A15 (çizimde yuvarlak içine alınan bit) iki ROM çiftini ayırır: 0 ile birini, 1 ile öteki satırı seçen bir hafıza havuzu oluşur.

### 9.2 Bağlantılar

- Her ROM 16 KB'tır, yani 14 adres ucu vardır (A0-A13). Bu uçlar işlemcinin A1-A14 uçlarına bağlanır; A0 tek/çift için ayrılmıştır. İki ROM çiftinin adres uçları birebir aynı bağlanır, hangisinin okunacağını $\overline{CS}$ belirler.
- Dekodere A15, A16, A17 verilir; çıkışları iki ROM çiftinin $\overline{CS}$ uçlarına gider (ekrandan, 02:10:00).
- Tek bank ROM'larının çıkışları D8-D15'e, çift bank ROM'larının çıkışları D0-D7'ye bağlanır.
- ROM olduğu için yalnız $\overline{RD}$ kullanılır: $\overline{RD}$, $\overline{BHE}$ ile birleştirilerek tek bankların, A0 ile birleştirilerek çift bankların okuma ucuna gider.

Hocanın özeti: işlemcinin A1-A15 uçlarından gelen adres ilgili hücreyi seçer; A0 ve $\overline{BHE}$ ile tek ve çift bank seçilir; A15 ile birinci ya da ikinci ROM bloğu seçilir.

> **Ders sonrası not:** Hoca kapanışta "$\overline{BHE}$ = 0, A0 = 0 iken çiftleri, $\overline{BHE}$ = 1 iken tekleri alacak şekilde" dedi. Bölüm 5.3'teki tabloya göre doğrusu şudur: $\overline{BHE}$ = 0 ve A0 = 0 iken iki bank birlikte (16 bit), $\overline{BHE}$ = 1 ve A0 = 0 iken yalnız çift bank, $\overline{BHE}$ = 0 ve A0 = 1 iken yalnız tek bank okunur.

<!-- BELİRSİZ: Bu örnekte dekoderin hangi çıkışlarının kullanıldığı ve A18, A19, M/IO uçlarının dekoderin etkinleştirme girişlerine nasıl bağlandığı derste söylenmedi; çizimde de okunmuyor. -->

> **Ek bilgi (derste anlatılmadı):** Bu aralıkta A16 ve A17 de 1 olduğu için, girişler A17 A16 A15 sırasıyla verilirse ilk ROM çifti Y6'ya (110), ikinci çift Y7'ye (111) düşer. A18, A19 ve $M/\overline{IO}$ üçü de 1 olmalıdır; 74LS138 türü bir dekoderde aktif yüksek etkinleştirme ucu tek olduğundan bunlar için ek bir VE kapısı ya da evirici gerekir.

> **Hocanın vurgusu:** Bu sorular bir bulmaca çözmeye benzer. İstenen değerler düzenli bir şekilde yazıldığında diyagram kendiliğinden ortaya çıkar; "x 16" meselesi ise satır sayısının yarıya inmesi gibi düşünülebilir.

## 10. Örnek Sorular

**Soru 1** (derste sözlü, 01:04:36): 8086'da çift adresten 16 bit, tek adresten 8 bit ve çift adresten 8 bit işlem tek çevrimde yapılabilir. Tek adresten 16 bitlik işlem tek çevrimde yapılabilir mi? Yapılamıyorsa nasıl yapılır?

> **Çözüm (derste verildi):** Yapılamaz. Tek adresi seçmek için A0 = 1 gerekir ve bu çift bankı kapatır; sonraki bayt ise bir sonraki çift adrestedir. A0 = 0 verilirse adres yeniden çift adrese döner. İşlem iki çevrimde yapılır: önce A0 = 1, $\overline{BHE}$ = 0 ile tek adresteki bayt D8-D15'ten, sonra A0 = 0, $\overline{BHE}$ = 1 ile sonraki çift adresteki bayt D0-D7'den alınır.

**Soru 2** (ekrandan, 01:25:00): 8086 mikroişlemcisinin adres uzayında FF800H-FFFFFH adres aralığına 2 adet 8 bitlik ROM yerleştirilecektir. Gerekli adres çözümleme devresini gerçekleyin ve ilgili bütün uç bağlantılarını çizerek gösterin.

> **Çözüm (derste verildi):** Değişen 11 bit → 2 KB, her ROM 1 KB (tek ve çift bank). ROM'ların A0-A9 uçları işlemcinin A1-A10 uçlarına, $\overline{OE}$ uçları $\overline{RD}$'ye bağlanır; tek ROM D8-D15'e, çift ROM D0-D7'ye çıkar. Decoder yöntemi: $\overline{CS}_{\text{tek}}$ = NAND(A11-A19, $M/\overline{IO}$, $\overline{BHE}$'nin tersi), $\overline{CS}_{\text{çift}}$ = NAND(A11-A19, $M/\overline{IO}$, A0'ın tersi). Strobe yöntemi: ortak $\overline{CS}$ = NAND(A11-A19, $M/\overline{IO}$); tek ROM $\overline{OE}$ = $\overline{RD}$ + $\overline{BHE}$, çift ROM $\overline{OE}$ = $\overline{RD}$ + A0. Ayrıntı Bölüm 7'dedir.

**Soru 3** (ekrandan, 01:55:00): 32K x 8 RAM modüllerinden 4 adet kullanılarak 00000H adresinden başlayan 128 KB'lık bir alana RAM'leri yerleştirin.

> **Çözüm (derste verildi):** 128K x 8 = 64K x 16; aralık 00000H-1FFFFH. Her RAM'in A0-A14 uçları işlemcinin A1-A15 uçlarına bağlanır. 3'e 8 dekoderin girişleri A16, A17, A18; Y0 ilk çifti (00000H-0FFFFH), Y1 ikinci çifti (10000H-1FFFFH) seçer; etkinleştirmeler $M/\overline{IO}$, A19 ve toprak. Tek/çift için $\overline{RD}$ ve $\overline{WR}$, $\overline{BHE}$ ve A0 ile birleştirilir. Ayrıntı Bölüm 8'dedir.

**Soru 4** (ekrandan, 02:10:00): 16K x 8 ROM'lardan 4 adet kullanarak F0000H adresinden başlayan 64 KB'lık alana yerleştirin.

> **Çözüm (derste kısmen verildi):** 4 x (16K x 8) = 32K x 16; aralık F0000H-FFFFFH. Her ROM'un A0-A13 uçları işlemcinin A1-A14 uçlarına bağlanır. A15 iki ROM çiftini ayırır (F0000H-F7FFFH ve F8000H-FFFFFH); dekodere A15, A16, A17 girer. $\overline{RD}$, $\overline{BHE}$ ile tek bankların (D8-D15), A0 ile çift bankların (D0-D7) okuma ucuna gider. Dekoder çıkışlarının ve A18, A19, $M/\overline{IO}$ bağlantısının ayrıntısı derste verilmedi (bkz. Bölüm 9.2'deki ek bilgi).

## Dersin Toparlaması

Ders, hafıza birimlerinin yapısıyla başlayıp 8086'ya bağlanmalarıyla biter. ROM non-volatile ve salt okunurdur; Masked ROM'dan Flash ROM'a kadar çeşitleri programlanabilme biçimiyle ayrılır ve iç yapıda programlama, dekoderin seçtiği satırdaki hücrelere kablo bağlanıp bağlanmamasıyla yapılır. RAM volatile'dır: SRAM 6 transistörlü kilitlenen bir hücreyle hızlı ama pahalı, DRAM ise transistör ve kapasitörle yavaş, tazeleme gerektiren ama ucuz ve yüksek kapasitelidir. ROM'da yalnız $\overline{OE}$, RAM'de ise $\overline{RE}$ ve $\overline{WE}$ ayrı ayrı sürülür.

8086 tarafında asıl fikir, 8 bitlik hafıza birimlerini 16 bitlik veri yoluna bağlamak için hafızanın tek ve çift bank olarak gösterilmesidir. A0 çift bankı, $\overline{BHE}$ tek bankı seçer; çift adresten 16 bit tek çevrimde yapılırken tek adresten 16 bit iki çevrim ister. Adres çözümlemede hafızanın adres uçları işlemcinin A1'den başlayan uçlarına, kalan yüksek anlamlı uçlar ise AÇ lojiğine bağlanır. A0 ve $\overline{BHE}$'nin $\overline{CS}$ üretiminde kullanılması separate bank decoder, okuma/yazma işaretleriyle birleştirilmesi separate bank strobe yöntemidir. Üç örnekte bu adımlar uygulanmıştır: aralığı ikiliye açmak, değişen bitleri saymak, satır sayısını 16 bit için yarıya indirmek, gerekiyorsa bir adres biti ile hafıza çiftleri arasında seçim yapmak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
