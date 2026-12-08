# Ders 6 Genişletilmiş Notu: 8255 Mod 1 Proteus Örneği, Seri İletişim Temelleri ve 8251 USART'a Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. 8255 Mod 1 tekrarı
- 2. INTE bayrakları ve Bit Set/Reset modu
- 3. Proteus örneği: tuş takımından göstergeye handshake ile veri aktarımı
- 4. Seri ve paralel veri iletişimi
- 5. Senkron ve asenkron seri iletişim
- 6. Simplex ve duplex iletişim
- 7. Baud rate ve iletim süresi hesapları
- 8. Hata denetimi: parity, checksum, CRC
- 9. Yazılımsal seri iletişim
- 10. 8251 USART'a giriş

## 1. 8255 Mod 1 tekrarı

Ders, bir önceki hafta işlenen 8255 giriş-çıkış entegresinin Mod 1'inin kısa bir tekrarıyla başladı. Hoca, örneğe geçmeden önce konuyu kavramak için en önemli noktaları bir kez daha vurgulamak istedi.

Her entegrenin bir kontrol sözcüğü (control word) vardır. Kontrol sözcüğü, entegrenin nasıl davranacağını belirleyen bit dizisidir. 8255'in en önemli kontrol sözcüğü mod seçme (mode selection) sözcüğüdür; entegrenin Mod 0, Mod 1 ya da Mod 2'de çalışacağını belirler. Bunların yanında bir de bit set/reset (BSR) modu vardır.

Mod 1'in özü, Port A ve Port B üzerinden handshake (el sıkışma) ile, yani karşılıklı haberleşerek veri alıp vermektir. Veriyi okuyan taraf "aldım, yenisini gönder", veriyi gönderen taraf "hazır mısın, göndereyim mi" bilgisini karşı tarafla paylaşır.

### 1.1 Mod 1 için kontrol sözcüğü

Slayttaki Mod 1 şemasında dört durum gösterildi (ekrandan, 00:10:00):

- Port A Mod 1 giriş: D7 = 1, D6-D5 = 01, D4 = 1, D3 = 1/0 (PC6-PC7'nin yönü: 1 giriş, 0 çıkış).
- Port A Mod 1 çıkış: D7 = 1, D6-D5 = 01, D4 = 0, D3 = 1/0 (PC4-PC5'in yönü).
- Port B Mod 1 giriş: D7 = 1, D2 = 1, D1 = 1.
- Port B Mod 1 çıkış: D7 = 1, D2 = 1, D1 = 0.

Mod seçme sözcüğünde en anlamlı bit (D7) her zaman 1'dir; D7 = 0 olursa sözcük BSR sözcüğü olarak yorumlanır. D3 ve D0 normalde Port C'nin üst ve alt yarısının yönünü belirler. Ama Mod 1'de handshake sinyalleri Port C pinlerinden okunup yazıldığı için Port C'nin bütün pinleri serbest değildir.

Şemadaki pin atamaları şöyledir (ekrandan, 00:10:00):

| Durum | Handshake pinleri | Kesme çıkışı | Serbest kalan pinler |
| --- | --- | --- | --- |
| Port A giriş | PC4 = STB̅A, PC5 = IBFA | PC3 = INTRA | PC6, PC7 |
| Port A çıkış | PC6 = ACK̅A, PC7 = OBF̅A | PC3 = INTRA | PC4, PC5 |
| Port B giriş | PC2 = STB̅B, PC1 = IBFB | PC0 = INTRB | yok |
| Port B çıkış | PC2 = ACK̅B, PC1 = OBF̅B | PC0 = INTRB | yok |

Hoca, Port A giriş olduğunda kullanıcıya PC6 ve PC7'nin, çıkış olduğunda PC4 ve PC5'in bırakıldığını vurguladı. Port A çıkış yapıldığında PC6-PC7 artık iletişimde kullanılan pinlerdir. Port B tanımlanırken Port C'nin yönüyle ilgili bir seçim yapılmaz, çünkü PC0-PC2 Port B'nin handshake'ine, PC3 de Port A'nın kesme çıkışına ayrılmıştır.

> **Hocanın vurgusu:** Port A'nın yönüne göre hangi Port C pinlerinin serbest kaldığı detayı önemlidir.

## 2. INTE bayrakları ve Bit Set/Reset modu

Hoca bu tekrarı, şemadaki INTE A ve INTE B kutularını açıklamak için yaptığını söyledi. Bunlar kesme izin (interrupt enable) bayraklarıdır.

Port A'nın koşulları sağlandığında bir kesme (INTR) üretilecekse bu iki şeye bağlıdır:

- Entegrenin ilgili portunun kesmesi etkinleştirilmiş (INTE set edilmiş) olmalıdır.
- STB ile IBF (girişte) ya da OBF ile ACK (çıkışta) arasındaki iletişim doğru, senkron biçimde yapılmış, yani handshake tamamlanmış olmalıdır.

INTE set edilmezse handshake ne kadar düzgün olursa olsun kesme oluşmaz. Şemada INTE kutusu ile kesme koşulu bir AND kapısına girer; AND çıkışı INTR pinini sürer (ekrandan, 00:10:00).

### 2.1 INTE bayraklarının kurulması

INTE bayrakları, şemada yanlarındaki Port C pinine BSR komutu gönderilerek kurulur (ekrandan, 00:15:00):

- Port A giriş modunda INTE A: PC4.
- Port A çıkış modunda INTE A: PC6.
- Port B (giriş ya da çıkış) için INTE B: PC2.

Hoca, handshake yapılacaksa programın başında bu pinlerin set edilmesi gerektiğini söyledi. Mod 2'de de kesmeler PC6 ve PC4 için set edilir.

### 2.2 BSR sözcüğü

BSR sözcüğünün biçimi (ekrandan, 00:05:00):

- D7 = 0: BSR modu etkin.
- D6-D4: önemsiz (X).
- D3-D1: Port C pin numarası (ikilik; örneğin 010 = PC2, 100 = PC4).
- D0: 1 = set, 0 = reset.

Hoca ekrana PC2'yi set eden sözcüğü 0000 0101 biçiminde yazdı; D3-D1 = 010 (PC2), D0 = 1 (set). Bu 05h'dir (ekrandan, 00:15:00).

> **Ders sonrası not:** Hoca tahtaya BSR sözcüğünü "1 X X X 0 1 0 1" diye yazdı ve "1 ile başlayan" dedi. BSR sözcüğünde D7 = 0'dır (slayttaki "BIT SET/RESET FLAG 0 = ACTIVE"); doğrusu 0 X X X 0 1 0 1'dir. Örnek kodda da 05h kullanılmıştır.

BSR modunda yalnız Port C pinleri set ya da reset edilebilir. Hoca bunun nedenini, Mod 1'deki bütün denetimin Port C üzerinden yapılması olarak açıkladı.

## 3. Proteus örneği: tuş takımından göstergeye handshake ile veri aktarımı

Hoca, Mod 1 ile ilgili Proteus örneğini açtı. Devrede 8255'in Port A'sına bir tuş takımı kodlayıcısı (MM74C922) ve tuş takımı, Port B'sine bir 7 parçalı gösterge bağlıdır (ekrandan, 00:25:00).

### 3.1 Adresin bulunması

Bir devre verildiğinde kodlamaya geçmeden önce ilk iş, entegrenin hangi adrese yerleştirildiğini bulmaktır. Şablon verilmese bile kod verilmişse adres koddan da çıkarılabilir.

Devrede adres çözme şöyle yapılmıştır (ekrandan, 00:20:00):

- 74154 (4'ten 16'ya kod çözücü) A, B, C, D girişlerine adres hatlarından A9, A10, A11, A12 bağlıdır.
- A13, A14, A15 bir 7427 NOR kapısına girer. Hoca, bu üç hat 0 olunca NOR çıkışının 1 olduğunu ve bunun ters çevrilerek kod çözücünün sıfırda etkin etkinleştirme girişine 0 olarak düştüğünü söyledi.
- Diğer etkinleştirme girişi M/IO̅ sinyaline bir NOT kapısı üzerinden bağlıdır. Hoca bu girişin bellek değil giriş-çıkış erişiminde etkin olacak biçimde bağlandığını kontrol etti. <!-- BELİRSİZ: Karede E1/E2 bağlantılarının hangi kapıdan geldiği tam seçilemiyor. -->
- Kod çözücünün IO1 çıkışı 8255'in CS̅ ucuna bağlıdır. Bu çıkışın seçilmesi için A12 A11 A10 A9 = 0 0 0 1 olmalıdır.
- 8255'in A0 ve A1 uçlarına adres yolunun A1 ve A2 hatları bağlıdır.

Hoca üst baytı ekrana 0000 0010 diye yazdı (ekrandan, 00:20:00). Kontrol yazmacına yazmak için 8255'in A1-A0 uçları 11, yani adres yolunun A2-A1 hatları 11 olmalıdır. Bağlanmayan hatlar (soru işaretli yerler) sıfır alınınca adres şöyle bulunur:

```text
A15..A8 = 0000 0010   -> 02
A7..A0  = 0000 0110   -> 06
Kontrol yazmacı = 0206h
```

Böylece Port A = 200h, Port B = 202h, Port C = 204h, kontrol = 206h olur.

### 3.2 Adres çözmedeki eksiklik

Hoca bu soruyu incelerken bir eksiklik fark ettiğini söyledi: A8 ile A7-A3 ve A0 hiçbir yere bağlanmamıştır. Bu yüzden entegre yalnız 200h-206h'den değil, örneğin 216h gibi adreslerden de seçilebilir. Hatlardan birine 1 verilse bile CS̅'yi engelleyen bir şey yoktur.

> **Hocanın vurgusu:** Soruda "entegreyi 200h'den başlayan adrese yerleştirin" deniyorsa bu tasarım yanlış sayılır; entegre yalnız 200h, 202h, 204h, 206h ile seçilmelidir ve diğer hatlar boş bırakılmaz. Soruda "02XXh ile başlayan bir adres bloğu" deniyorsa serbest hatlar istenildiği gibi bırakılabilir. "02X0h" gibi bir blok veriliyorsa ilgili hatların 0 gelmesini sağlayan bir yapı kurulmalıdır.

**Soru:** Normalde soru tek bir adresin çalışmasını istiyor; bu soruda boş hatların hepsi X kabul edilmiş gibi mi? **Cevap:** Hoca, bu soruda 206h'nin çalıştığını ama soru belirli bir adres istiyorsa bu çözümün yanlış sayılacağını, belirli bir adres söylendiyse diğer pinlerin kesinlikle boş bırakılmaması gerektiğini söyledi.

### 3.3 Devrede handshake bağlantıları

Hoca devreye bakarak PC4-PC5 ve PC1-PC2 pinlerinin karşı taraftaki entegrelere bağlandığını gösterdi. Bu pinler handshake sinyallerinin senkronizasyonunun yapıldığı pinlerdir; bu bağlantı görülünce devrede handshake yapılacağı anlaşılır. Devrede PC4 ve PC5'e bağlı iki NOT kapısı (U13, U11) vardır (ekrandan, 00:25:00 ve 00:30:00).

### 3.4 Kodun incelenmesi

Ekrandaki kaynak kod şöyledir (ekrandan, 00:35:00 ve 00:40:00); açıklamalar (`;` ile başlayan) nota eklenmiştir:

```asm
START:
        mov dx, 206h     ; kontrol yazmaci
        mov al, 09h      ; BSR: 0000 1001 -> PC4 set (INTE A)
        out dx, al
        mov al, 05h      ; BSR: 0000 0101 -> PC2 set (INTE B)
        out dx, al
        mov al, 0BCh     ; mod sozcugu: 1011 1100
        out dx, al
        mov dx, 202h
ENDLESS:
tekrar1:mov dx, 204h     ; Port C (durum sozcugu)
        in  al, dx
        and al, 08h      ; INTRA (D3)
        cmp al, 00
        je  tekrar1
        mov dx, 200h     ; Port A
        in  al, dx
        mov bl, al       ; okunan veriyi sakla
tekrar: mov dx, 204h
        in  al, dx
        and al, 01h      ; INTRB (D0)
        cmp al, 00
        je  tekrar
        mov dx, 202h     ; Port B
        mov al, bl
        out dx, al
        JMP ENDLESS
```

Kod parça olduğu için derlenmedi; ekranda MASM çıktısında "Compiled successfully" görünüyordu (ekrandan, 00:40:00).

Kodun adımları:

- **BSR ile kesme izinleri.** İlk iş, A ve B portlarının kesmelerini etkinleştirmektir. Bunun için 8255 BSR moduna sokulur. 09h = 0000 1001: D3-D1 = 100, yani PC4 set edilir; Port A giriş olduğu için bu INTE A'yı açar. 05h = 0000 0101: D3-D1 = 010, PC2 set edilir; Port B çıkış olduğu için INTE B açılır. Hoca devre üzerine de 0000 1001 ve 0000 0101 yazdı (ekrandan, 00:30:00).

> **Ders sonrası not:** Hoca kod üzerinden geçerken 09h ile "C6'nın set edildiğini" söyledi. 09h'de D3-D1 = 100 olduğundan set edilen pin PC4'tür. Port A giriş modunda INTE A'nın PC4 ile kurulduğunu hoca tekrar kısmında doğru söylemişti (ekrandan, 00:15:00).

- **Mod seçme.** BSR işlemleri bitince mod seçme sözcüğü gönderilir. 0BCh = 1011 1100:
  - D7 = 1: mod seçme.
  - D6-D5 = 01: Port A Mod 1.
  - D4 = 1: Port A giriş.
  - D3 = 1: PC6-PC7 giriş. Hoca bunun kullanılmadığını, problemde böyle bir istek olmadığını söyledi.
  - D2 = 1: Port B Mod 1.
  - D1 = 0: Port B çıkış.
  - D0 = 0: Mod 1'de anlamı yok (X).
- **`mov dx, 202h`.** ENDLESS'tan önce Port B adresi DX'e yükleniyor ama bir şey yazılmıyor. Hoca, göstergeyi başta sıfırlamak için buraya 00 gönderilebileceğini, ama yazılmadığını söyledi.
- **Durum sözcüğünün okunması.** Mod 1'de Port C durum denetimi için kullanılır; handshake sinyalleri arasındaki denetimin sağlanıp sağlanmadığı durum sözcüğünden okunur. Port A'ya tuş takımından veri girdiğinde kesme oluşur ve bu kesme durum sözcüğü okunarak algılanır. 204h'den okunan değer AL'ye alınır ve 08h ile AND'lenir.
  - Kesme gelmişse INTRA biti 1'dir, AND sonucu 08h olur. 00 ile karşılaştırınca eşit olmadığı için `je tekrar1` dallanmaz, program devam eder.
  - Kesme gelmemişse AND sonucu 00 olur, karşılaştırma eşit çıkar ve `je` ile başa dönülür. Bu, Port A'dan veri girişi olana kadar sürer.
- **Port A'nın okunması.** Kesme geldiği için Port A (200h) okunur. Kesme gelmeseydi boş yere okunmayacaktı. Okunan değer geçici olarak BL'ye konur.

> **Hocanın vurgusu:** Mod 1'de port sürekli denetlenmez; kesme geldiğinde port okunur. Amaç budur.

- **Port B'nin beklenmesi.** Handshake mantığında Port A'dan veri hazır olsa da Port B'ye yazmak için Port B'nin de hazır olması gerekir. Durum sözcüğü yeniden okunur ve bu kez 01h ile AND'lenir. Bu, Port B'nin kesme bitidir (INTRB); Port B "tamam, gönderebilirsin" diyene kadar döngüde beklenir.
- **Port B'ye yazma.** Port B hazır olunca BL'deki değer AL'ye alınır ve 202h'ye gönderilir.

Durum sözcüğü slaytı (ekrandan, 00:35:00):

| Mod | D7 | D6 | D5 | D4 | D3 | D2 | D1 | D0 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Giriş | I/O | I/O | IBFA | INTEA | INTRA | INTEB | IBFB | INTRB |
| Çıkış | OBF̅A | INTEA | I/O | I/O | INTRA | INTEB | OBF̅B | INTRB |

**Soru:** Kodun 25. satırındaki `mov dx, 202h` fazladan gibi; ne işe yarıyor? **Cevap:** Hoca, daha önce yazılıp sonra silinmiş bir kısım olabileceğini, Port B'ye bir gösterge bağlı olduğu için önceki değeri silmek amacıyla 00 gönderilebileceğini, bunun etkili bir işlem olmadığını söyledi.

**Soru:** 40. satırda Port B için AND'lerken neden 41h değil de 01h kullanılıyor? **Cevap:** Hoca, kesme bitlerinin okuma ve yazma sinyalleriyle otomatik olarak sıfırlandığını söyledi ve önceki haftanın sunumundan zamanlama diyagramını açarak kesmenin okuma bittikten hemen sonra düştüğünü gösterdi. <!-- BELİRSİZ: Sorunun tam gerekçesi altyazıdan net çıkmıyor; 41h'deki D6 biti bu yapılandırmada I/O pinidir. -->

> **Ders sonrası not:** Hoca cevapta INTRA'nın "write sinyali geldiğinde" sıfırlandığını söyledi, sonra okuma ile sıfırlandığını da ekledi. 8255 Mod 1'de büyük olasılıkla giriş portunun INTR'ı RD̅ sinyaliyle, çıkış portunun INTR'ı WR̅ sinyaliyle sıfırlanır.

### 3.5 Simülasyon

Hoca simülasyonu çalıştırdı. Tuş takımında bir tuşa basınca göstergede tuşun indisi (sıra numarası) göründü. İndisi aslında devredeki kodlayıcı entegre üretir: bir entegre basılan tuşun koordinatını verir, diğeri bu değeri göstergede gösterilecek biçime çevirir. Hoca, bu örnekte indisin nasıl bulunduğunun düşünülmesine gerek olmadığını, amacın handshake mantığını göstermek olduğunu söyledi.

## 4. Seri ve paralel veri iletişimi

Dersin yeni konusu haberleşme entegresi 8251'dir. Hoca önce haberleşmenin temellerini anlattı.

İletişim, veri gönderme ve veri almadır. Bilgisayar ya da sayısal tasarım mimarilerinde bunun iki yolu vardır: paralel ve seri (ekrandan, 00:45:00).

- **Paralel:** n bitlik veri, n tane veri hattı varsa aynı T döngüsünde topluca gönderilir. Daha hızlıdır ve kısa mesafeler içindir, ama daha maliyetlidir. Eskiden yazıcı bağlantıları paraleldi.
- **Seri:** n bitlik veri bit bit (bit by bit) gönderilir. Daha az maliyetlidir ve uzun mesafeye veri taşıyabilir, ama daha yavaştır. Hatalı gidip gitmediğinin denetimi basittir; hoca bunu "yavaş ama emin adımlarla göndermek" diye özetledi. Bugün yazıcılar da çoğunlukla seri tasarlanır.

Seri iletimde bitler MSB önce LSB sonra ya da LSB önce MSB sonra sıralanabilir. Karşı taraftaki dönüştürme devresi de aynı sıraya göre ayarlanmalı, iki taraf aynı dili konuşmalıdır.

Seri iletişim kendi içinde senkron ve asenkron olarak ikiye ayrılır.

## 5. Senkron ve asenkron seri iletişim

### 5.1 Senkron iletişim

Senkron iletişimde bütün seri veri, karşı tarafla ortak bir saat darbesine göre gönderilir. Hoca bunu Lojik Devreler dersindeki flip-flop'lara benzetti: saat darbesi bütün flip-flop'ların aynı anda işlem yapmasını sağlıyordu, burada da aynı mantık vardır. Saat darbesi verildiği anda gönderen (sender) tamponladığı veriyi gönderir, alıcı da aynı boyuttaki veriyi tampondan işler.

- Daha pahalı bir çözümdür ve veri gerekenden yavaş gönderiliyor olabilir, ama veri kaybını önlemede daha başarılıdır.
- Veri blok blok gönderilebilir.
- Veri paketleri iki tarafta aynı boyutta olmalıdır. Gönderen 8 bit, alan 4 bit işlerse tamponda birikme olur; alan bir paketi iki saat darbesinde işlemek isterken gönderen bütün veriyi tek darbede yollar. Bu bir senkronizasyon hatasıdır ve senkron iletimde olmamalıdır.

Hoca, senkron iletimde IBM'in yayınladığı bir protokolden de söz etti; bu protokolde de bir başlangıç bayrağı verilir, ama bu bayrak saat darbesine bağlı üretilir. <!-- BELİRSİZ: Altyazıda protokolün adı geçmiyor; "flop falsi" ifadesi büyük olasılıkla "clock pulse"tur ve hoca bu kısımda "asenkron" derken senkronu kastediyor. -->

### 5.2 Asenkron iletişim

Asenkron iletişimde dışarıdan bir saat sinyali yoktur. Verinin başına start, sonuna stop bitleri eklenir ve karşı taraf veriyi bu bitlere göre ayırır (ekrandan, 00:50:00):

- Veri bitler hâlinde gönderilir.
- Alıcı taraf iletişimin başladığını ve bittiğini baştaki START ve sondaki STOP bitleriyle anlar.
- Hat boştayken lojik 1 değerindedir.

Avantajı, start ve stop bitleri olduğu sürece paketin belli bir bit sayısına bağlı olmamasıdır; alıcı başlangıç ve bitişi gördükten sonra aradaki her şeyi veri olarak alır. Dezavantajı, verinin başına ve sonuna bit eklendiği için paketin büyümesi, hata denetiminin zorlaşması ve hataya daha açık olmasıdır.

Slayttaki örnek çerçeve şöyledir (ekrandan, 00:50:00):

```text
hat boşta (1) | start (0) | 1 1 0 1 1 1 1 0 | iki stop biti | hat boşta (1)
```

Hoca slayttaki çizimde bir bitin eksik olduğunu söyleyip bitleri saydı. Alıcı start bitini gördükten sonra tanımlı paket boyu kadar biti veri olarak alır; paket 7 ya da 8 bitse bitiş noktasını buna göre bekler. 8251'de de böyle bir yapı kurulacaktır.

> **Ders sonrası not:** Hoca stop bitlerini sıfır olarak çizdi ve "iki sıfırı art arda görünce stop biti olarak algılar" dedi. Asenkron iletişimde start biti lojik 0, stop bitleri lojik 1'dir; slayttaki dalga şeklinde de stop bitleri yüksek seviyede çizilmiştir (ekrandan, 00:50:00).

## 6. Simplex ve duplex iletişim

- **Simplex:** tek yönlü iletişim hattıdır. Örneğin bilgisayardan yazıcıya yazı gönderilir, ama yazıcıdan okuma yapılmaz.
- **Duplex:** iki yönlüdür ve iki türü vardır.
  - **Full duplex:** iki yön aynı anda kullanılabilir.
  - **Half duplex:** önce bir yöne gönderilir, sonra aynı hattan öbür yönde alınır. Slayttaki şekilde verici ve alıcı yönü bir anahtarla değiştirilir.

## 7. Baud rate ve iletim süresi hesapları

Verinin bir noktadan ötekine aktarılma hızını gösteren ölçüt baud rate'tir. Hoca bunu saniyedeki bit sayısı (bps) olarak verdi ve "saniyedeki bit konumu değişimi" diye düşünmenin daha doğru olduğunu söyledi.

Örneğin 1200 bps'de saniyede 1200 bit değişir. Bir bitin süresi:

$$t_{bit} = \frac{1}{1200}\ \text{s} \approx 0.83\ \text{ms}$$

Eski modemler ve yazıcılar bu hızlarla anılırdı (56K modem gibi). İlk seri portlar 9600 bps'e ayarlanıyordu.

### 7.1 Örnek: bit hızı ve karakter hızı

Soru (ekrandan, 00:55:00): Bit süresi 3.33 ms ise (1 start, 8 veri, 2 stop) bit/s cinsinden veri hızı ve karakter hızı nedir?

- Bit hızı, bit süresinin tersidir: $\dfrac{1}{3.33\ \text{ms}} \approx 300$ bit/s.
- Bir karakter paketi $1 + 8 + 2 = 11$ bittir.
- Bir karakterin süresi: $11 \times 3.33\ \text{ms} = 36.63\ \text{ms}$.
- Karakter hızı bunun tersidir: $\dfrac{1}{36.63\ \text{ms}} \approx 27.3$ karakter/s.

Hoca, sorunun önemli kısmının karakter hızı olduğunu, paketin start ve stop bitleriyle birlikte sayılması gerektiğini söyledi.

### 7.2 Örnek: 1 MB dosyanın iletim süresi

Soru (ekrandan, 00:55:00): 1 MB'lık bir dosya modemle başka bir bilgisayara gönderilecektir (1 start, 7 veri, 1 parity, 1 stop). İletim süresi nedir?

- Bir karakter $1 + 7 + 1 + 1 = 10$ bittir.
- Toplam bit: $1048576 \times 10$ (hoca sözlü anlatımda 1 milyon diye yuvarladı).
- 9600 bps'de: $\dfrac{1048576 \times 10}{9600} \approx 1092$ s = 18 dakika 12 saniye.
- 28800 bps'de: $\dfrac{1048576 \times 10}{28800} \approx 364$ s = 6 dakika 4 saniye.

Slayta göre modemler telefon ağı üzerinden genelde 9600, 14400, 28800 ya da 56K bps ile veri gönderir. Hoca, bugünkü indirme hızı hesaplarının da aynı mantıkla yapıldığını söyledi.

## 8. Hata denetimi: parity, checksum, CRC

Seri iletişimde veri karşı tarafa gönderildiğinde alıcının verinin doğru gelip gelmediğini denetleyebilmesi gerekir. En basit yöntem parity bitidir; sonra checksum ve CRC gelir (ekrandan, 01:00:00).

### 8.1 Parity

Slayttaki tanım:

- **Even parity:** 1'lerin sayısı tek ise parity biti 1 yapılır; çift sayıda 1 gönderilir.
- **Odd parity:** 1'lerin sayısı çift ise parity biti 1 yapılır; tek sayıda 1 gönderilir.

Hocanın tahtadaki örneği (ekrandan, 01:00:00):

- Gönderilecek 4 bitlik veri 1110'dur; içinde 3 tane, yani tek sayıda 1 vardır.
- Even parity ile anlaşılmışsa parity biti 1 eklenir. Paket 1110 1 olur ve toplam 4 tane 1 içerir.
- Alıcı parity bitinin 1 olduğunu görür; çift parity ile anlaşıldığı için verinin içinde tek sayıda 1 olmalıdır. 1110'da 3 tane 1 vardır, veri kabul edilir.
- Veri 1010 1 olarak gelirse alıcı parity 1 iken içeride çift sayıda 1 görür; veri hatalıdır, yeniden gönderilmesi istenir.
- Veri 1000 1 olarak gelirse (iki bit değişmiş) içeride bir tane 1 vardır, yani tek; alıcı veriyi kabul eder. Hata yakalanamaz.

Yani parity tek bitlik değişimlerde hatayı bulur, çift bitlik değişimlerde bulamaz.

Odd parity aynı fikrin tersidir. Aynı veri (1110) odd parity ile gönderilseydi toplam 1 sayısının tek kalması için parity biti 0 olurdu: 1110 0. Alıcı parity bitini okur, ardından içeriği denetler.

### 8.2 Checksum

Slayttaki tanım: bir veri bloğu için kullanılır; bütün baytlar elde olmadan toplanır ve toplamın ikiye tümleyeni alınır; toplam sonuç sıfır olmalıdır (ekrandan, 01:00:00). Hoca bunu, verinin checksum'ın tümleyeniyle toplandığında sıfır vermesi diye anlattı. Sıfır çıkmazsa alıcı yanlış veri aldığını anlar ve yeniden gönderilmesini ister. Checksum aynı yerdeki bitleri değil, farklı noktadaki bit bozulmalarını yakalayabilir.

**Soru:** Tümleyen de bozulur ve sonuç yine sıfır çıkarsa ne olur? **Cevap:** Hoca böyle sorunların olduğunu, günümüzde bu yüzden CRC tekniklerinin kullanıldığını söyledi.

### 8.3 CRC

CRC (Cyclic Redundancy Code) senkron iletişimde kullanılır. Veri akışı bir polinom olarak gösterilir ve sabit bir polinoma bölünür; kalan, hata denetimi için bit olarak gönderilir (ekrandan, 01:00:00). Hoca checksum ve CRC'ye bu derste fazla girilmeyeceğini, ağ derslerinde görüleceğini söyledi.

> **Hocanın vurgusu:** Bu ders kapsamında parity check'in teorisi bilinmelidir.

## 9. Yazılımsal seri iletişim

### 9.1 Gönderme

Seri iletişim yazılımla yapılırsa karakterin bit sayısı kadar bir döngü kurulur, çünkü karakter bit bit gönderilir. Hocanın anlattığı adımlar:

- Start biti gönderilir ve bir süre (bit süresi) beklenir.
- Gönderilecek karakter akümülatöre alınır ve bir bit sayacı kurulur.
- Döngüde: bir bit süresi beklenir, karakter döndürülür (rotate), uca gelen bit (döndürme yönüne göre LSB ya da MSB) gönderilir, sayaç azaltılır. Son bit değilse döngü başa döner.
- Gerekiyorsa en son parity biti eklenir.
- Asenkron modda genelde iki stop biti eklenir ve paket tamamlanır.

<!-- BELİRSİZ: Gönderme akış diyagramı karelerde yok; adımlar altyazıdaki anlatımdan kuruldu. Hoca örnekte sayaç değerini 4 olarak andı. -->

### 9.2 Alma

Alma akış diyagramı şöyledir (ekrandan, 01:05:00):

```text
Start
  -> Port okunur
  -> Start biti mi?           Hayır: porta geri dön
  -> Yarım bit süresi bekle
  -> Bit hâlâ düşük mü?       Hayır: porta geri dön
  -> Bit sayacını kur, bitlerin saklanacağı yazmacı temizle
  -> Döngü:
       bit süresi bekle, giriş portunu oku, biti sakla
       sonraki bite hazırlan, bit sayacını azalt
       son bit mi?            Hayır: döngüye dön
  -> Gerekirse parity'yi denetle, iki stop bitini bekle
  -> Return
```

Hat normalde 1'dedir, start biti gelince 0'a düşer. Ama gürültü kısa düşüşlere yol açabilir. Bunları start biti sanmamak için start biti görüldükten sonra bir süre (yarım bit süresi) beklenir ve hattın hâlâ düşük olup olmadığına bakılır. Düşük kalmadıysa gürültü sayılır ve port okunmaya devam edilir.

## 10. 8251 USART'a giriş

Aradan sonra hoca seri iletişim için 8086 ile kullanılabilecek 8251 entegresine geçti. USART, Universal Synchronous/Asynchronous Receiver/Transmitter demektir (ekrandan, 01:10:00). Entegre hem senkron hem asenkron iletişimi seçme olanağı verir; veri göndermeyi ve almayı ayarlamayı sağlar.

### 10.1 İç yapı ve uçlar

Slayttaki blok şemada şunlar vardır (ekrandan, 01:20:00):

- **Adres yolu ve CS̅:** 8251 de 8255 ve ileride işlenecek 8254 gibi 8086'nın adres uzayına yerleşmelidir. CS̅, adres çözücüden gelir (çözücüye IO/M̅ de girer).
- **Veri yolu (D7-D0):** gönderilecek ya da alınacak verinin hattıdır. Şemada isteğe bağlı bir 8286 tampon da gösterilir.
- **Denetim yolu:** RESET, RD̅, WR̅ ile alma (RxRDY) ve gönderme (TxRDY) hazır sinyallerinin okunduğu hatlar.
- **CLK:** iç zamanlamayı sağlar. Slayta göre frekansı, alıcı ya da vericinin veri bit hızının en az 30 katı olmalıdır.
- **RxD:** seri giriş. **TxD:** seri çıkış. Seri olduğu için her biri tek pindir; veri tamponlanabilir ama bit bit gönderilir.
- **TxE:** verici boş göstergesi.
- **Modem denetimi:** DSR̅, DTR̅, CTS̅, RTS̅, SYNDET. Hoca CTS ve RTS'nin önemli olduğunu, 8255'te Port C'den durum okunmasına benzer denetim işi gördüklerini söyledi.
- **RxC̅, TxC̅:** alma ve gönderme saatleri.
- İç yazmaçlar: mod yazmacı, senkron karakteri 1 ve 2, kontrol yazmacı, durum yazmacı, veri giriş ve çıkış tamponları, alıcı ve verici kaydırma yazmaçları.

> **Ders sonrası not:** Hoca CLK için "veri hızından 30 kat daha yavaş, yani daha hızlı" dedi; slayta göre CLK frekansı veri bit hızının en az 30 katı olmalıdır (ekrandan, 01:20:00).

### 10.2 C/D̅, CS̅, RD̅ ve WR̅

C/D̅ ucu, adres yolunun A0 hattına bağlıdır ve veri mi kontrol mü gönderildiğini seçer:

- C/D̅ = 0: veri gönderilir ya da okunur.
- C/D̅ = 1: kontrol sözcüğü gönderilir.

CS̅ = 1 iken entegre yüksek empedanstadır. CS̅ = 0 iken RD̅ ve WR̅ ikisi de 1 ise yine işlem yoktur. CS̅ = 0 ve C/D̅ = 1 iken WR̅ seçilirse CPU'dan mod, kontrol ve senkronizasyon verisi gönderilir. Hoca bunu 8255'te kontrol yazmacının seçilmesine benzetti.

> **Ders sonrası not:** Hoca C/D̅ = 1 iken RD̅ ile "o anki kontrol sözcüğünün" okunduğunu söyledi. Bu durumda büyük olasılıkla durum (status) yazmacı okunur; kontrol (komut) yazmacı yalnız yazılır.

### 10.3 İlk ayarlama

8251 de 8255 gibi bir ilklendirme gerektirir. İlk tanımlanacak şey entegrenin senkron mu asenkron mu çalışacağıdır; bu, mod yazmacına bir komut gönderilerek yapılır. İlk ayarlama akışı şöyledir (ekrandan, 01:30:00):

```text
Reset
  -> Mod yazmacına yaz
  -> Asenkron mu?
       Hayır: senkron karakteri 1'i yaz
              iki senkron karakteri mi? Evet: senkron karakteri 2'yi yaz
  -> A0 = 1 mi?
       Evet: reset mi?  Evet: başa dön (Reset)
                        Hayır: kontrol yazmacına yaz
       Hayır: veri çıkış tamponuna yaz
  -> A0 denetimine geri dön
```

A0, C/D̅ ucudur. A0 = 1 ise entegre programlanabilir (kontrol) durumdadır: reset verildiyse başa dönülür, verilmediyse kontrol yazmacına yazılır. A0 = 0 ise veri tamponuna yazılır ve veri bit bit gönderilir. Senkron modda senkronizasyon bir ya da iki karakterle denetlenebilir; iki karakter kullanılıyorsa ikincisi de yazılır.

### 10.4 Mod yazmacı

Asenkron mod yazmacı (ekrandan, 01:25:00):

| Bitler | Alan | Değerler |
| --- | --- | --- |
| D1-D0 (B2 B1) | Baud çarpanı | 00 senkron mod, 01 ×1, 10 ×16, 11 ×64 |
| D3-D2 (L2 L1) | Veri bit sayısı | 00 = 5, 01 = 6, 10 = 7, 11 = 8 |
| D4 (PEN) | Parity izni | 0 parity yok, 1 parity var |
| D5 (EP) | Parity türü | 0 tek (odd), 1 çift (even) |
| D7-D6 (S2 S1) | Stop biti sayısı | 00 geçersiz, 01 = 1, 10 = 1.5, 11 = 2 |

Hocanın anlatımı:

- Son iki bit 00 ise entegre senkron moddadır. 01, 10, 11 asenkronun hız seçenekleridir.
- Sonraki iki bit, hem senkron hem asenkronda pakette kaç bit veri olacağını söyler; en çok 8 bit veri pakete sığar.
- PEN'e 0 yazılırsa parity'ye bakılmaz. 1 yazılırsa EP bitinin önemi olur: tek parity mi çift parity mi kullanılacağı yazılır.
- Asenkronda stop biti verilmesi gerektiği için stop biti sayısı da seçilir. 00 geçersizdir, böyle bir senaryo yoktur. 01 bir stop biti, 10 bir buçuk (bir tam ve bir yarım döngü), 11 iki stop bitidir.

Senkron modda son iki bit 00'dır, en üstteki iki bit farklı anlam taşır (ekrandan, 01:25:00):

- D7 (SCS): senkron karakteri sayısı; 0 = iki karakter, 1 = bir karakter.
- D6 (ESD): dış senkron algılama; 0 = SYNDET çıkış, 1 = SYNDET giriş.

Hoca senkronizasyon bitlerini sonraki derste ayrıntılı ele alacağını söyledi.

### 10.5 Komut ve durum yazmaçları

8255 Mod 1'de önce kontrol sözcüğü yazılıp sonra durum okunduğu gibi, 8251'de de veri gönderip alırken denetlenecek iki yazmaç vardır. Hoca komut yazmacında reset bitinin ve özellikle alıcıyı etkinleştiren (Receiver Enable, RxE) ve vericiyi etkinleştiren (Transmit Enable, TxEN) bitlerin önemli olduğunu, diğerlerinin şimdilik çok önemli olmadığını söyledi. En sonda durum yazmacı vardır; alıcı ve verici etkinleştirildikten sonra entegrenin veri almaya ya da göndermeye hazır (ready) olup olmadığı buradan denetlenir.

<!-- BELİRSİZ: Komut ve durum yazmacı slaytları karelerde yok; bitlerin konumları doğrulanamadı. -->

Hoca bu kısmı hızlı geçtiğini, sonraki derste örnekle birlikte yeniden ele alacağını söyledi.

## Örnek Sorular

### Soru 1 (ekrandan, 00:20:00)

Proteus devresinde 8255'in CS̅ ucu, A9-A12'nin bağlı olduğu 74154'ün IO1 çıkışına bağlıdır; A13-A15 bir NOR kapısıyla 74154'ün E2'sine girer; 8255'in A0/A1 uçları adres yolunun A1/A2 hatlarına bağlıdır. 8255'in port ve kontrol adresleri nedir?

> **Çözüm:** IO1'in seçilmesi için A12 A11 A10 A9 = 0001, A15-A13 = 000 olmalıdır. Bağlanmayan hatlar 0 alınırsa üst bayt 0000 0010 = 02h olur. Port seçimi A2 A1 ile yapılır: Port A = 200h, Port B = 202h, Port C = 204h, kontrol = 206h. A8, A7-A3 ve A0 bağlı olmadığı için entegreye başka adreslerden de ulaşılabilir; soru belirli bir adres istiyorsa bu hatlar da çözülmelidir.

### Soru 2 (ekrandan, 00:35:00)

Port A Mod 1 giriş, Port B Mod 1 çıkış olacak biçimde 8255'i ayarlayan ve Port A'dan okunan veriyi handshake ile Port B'ye yazan kodda 09h, 05h ve 0BCh değerleri ne anlama gelir? Durum sözcüğü neden 08h ve 01h ile AND'lenir?

> **Çözüm:** 09h = 0000 1001 BSR sözcüğüdür, PC4'ü set eder (INTE A, giriş). 05h = 0000 0101 PC2'yi set eder (INTE B). 0BCh = 1011 1100 mod sözcüğüdür: Port A Mod 1 giriş, PC6-PC7 giriş, Port B Mod 1 çıkış. Durum sözcüğünde D3 = INTRA, D0 = INTRB'dir; 08h maskesi Port A'ya veri geldiğini, 01h maskesi Port B'nin yeni veri almaya hazır olduğunu denetler.

### Soru 3 (ekrandan, 00:55:00)

Bit süresi 3.33 ms ise (1 start, 8 veri, 2 stop) bit/s cinsinden veri hızı ve karakter hızı nedir?

> **Çözüm:** Bit hızı $= 1/3.33\ \text{ms} \approx 300$ bit/s. Bir karakter 11 bittir: $11 \times 3.33 = 36.63$ ms. Karakter hızı $= 1/36.63\ \text{ms} \approx 27.3$ karakter/s.

### Soru 4 (ekrandan, 00:55:00)

1 MB'lık dosya modemle gönderilecektir (1 start, 7 veri, 1 parity, 1 stop). İletim süresi nedir?

> **Çözüm:** Karakter başına 10 bit. 9600 bps: $1048576 \times 10 / 9600 \approx 1092$ s = 18 dk 12 s. 28800 bps: $\approx 364$ s = 6 dk 4 s.

### Soru 5 (ekrandan, 01:00:00)

1110 verisi even parity ile gönderiliyor. Parity biti ne olur? Alıcı 1010 1 ve 1000 1 alırsa ne olur? Aynı veri odd parity ile gönderilseydi parity biti ne olurdu?

> **Çözüm:** 1110'da üç tane 1 var; even parity için parity biti 1 olur (1110 1). 1010 1'de veride iki tane 1 olduğu için toplam tek çıkar, hata yakalanır. 1000 1'de iki bit değişmiştir, toplam yine çifttir; hata yakalanamaz. Odd parity ile parity biti 0 olur (1110 0).

### Soru 6 (derste sözlü, 01:01:29)

Checksum'da tümleyen de bozulur ve toplam yine sıfır çıkarsa ne olur?

> **Çözüm:** Hoca böyle durumlarda checksum'ın hatayı kaçırabileceğini, bu yüzden günümüzde CRC tekniklerinin kullanıldığını söyledi.

## Dersin Toparlaması

Dersin ilk yarısında 8255'in Mod 1'i tekrar edildi ve Proteus örneği üzerinden uygulandı. Mod 1'de kesme oluşması için hem handshake'in tamamlanması hem de INTE bayraklarının BSR ile kurulması gerekir: Port A giriş için PC4, çıkış için PC6, Port B için PC2. Örnekte önce adres çözülerek kontrol yazmacının 206h olduğu bulundu, sonra kesme izinleri (09h, 05h) ve mod sözcüğü (0BCh) gönderildi; program durum sözcüğünü okuyarak Port A'ya veri gelmesini ve Port B'nin hazır olmasını bekledi. Hoca ayrıca adres çözmede boş bırakılan hatların aynı entegreyi birden çok adresten seçilebilir yaptığını vurguladı.

İkinci yarıda seri iletişime geçildi: seri ve paralel iletişimin karşılaştırılması, senkron ve asenkron iletim, start ve stop bitleri, simplex/duplex, baud rate hesapları ve parity, checksum, CRC ile hata denetimi işlendi. Ardından yazılımla seri gönderme ve alma akışları ile 8251 USART'ın iç yapısı, ilk ayarlama akışı ve mod yazmacı tanıtıldı. Hoca 8251'in komut ve durum yazmaçlarını ve senkron modun ayrıntılarını sonraki derste bir örnekle yeniden ele alacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
