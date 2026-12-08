# Ders 7 Genişletilmiş Notu: Yazılımsal Seri İletişim ve 8251 USART

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Seri haberleşmenin temel kavramları
- 2. Yazılımsal seri iletişim: transmit
- 3. 8251 USART'a giriş
- 4. 8251 pinleri ve iç yapısı
- 5. Mikroişlemciye bağlantı ve adres çözümleme
- 6. 8251 yazmaçlarına erişim tablosu
- 7. Örnek bağlantı devresi
- 8. İlk ayarlama akışı
- 9. Mod, komut ve durum yazmaçları
- 10. Proteus örneği: receive
- 11. Proteus örneği: transmit
- Örnek Sorular

## 1. Seri haberleşmenin temel kavramları

Ders, önceki haftada başlanan 8251 konusunun tekrarıyla açıldı. Önce bu konunun neden gerektiği hatırlatıldı. Mikroişlemci tarafında `IN` ya da `OUT` dendiğinde, örneğin `AL`'nin içeriği bir porta gönderildiğinde, 8255'te olduğu gibi 8 bit aynı anda aktarılır. Seri haberleşen cihazlar ise bitleri peş peşe (sequential) gönderir ve alır. Mikroişlemcinin paralel verisini bu sıralı iletime uydurmak gerekir. Yazılımsal çözümde bu, tek bir port bitinden bitleri bir sayaca göre tek tek okumak ya da yazmak demektir; donanımsal çözümde ise 8251 USART devreye girer.

Senkron haberleşmede iki cihaz birbirine senkronize olur ve iletim sürekli sürer. Asenkron haberleşmede cihaz senkronizasyon kurmadan, istediği anda ve aralarda boşluklarla veri gönderebilir. Hoca asenkronun biraz daha zor olduğunu ve dersin sonuna kadarki örneklerin çoğunun asenkron üzerine kurulacağını söyledi.

Asenkron iletimde gönderilecek verinin önüne bir başlangıç (start) biti, arkasına bir bitiş (stop) biti konur. Karşı taraf bu bitlerden verinin nerede başlayıp bittiğini anlar. Her bit gönderildikten sonra bir "bit zamanı" kadar beklenir; bu bekleme baud rate'i ya da bit rate'i belirler. Alıcı da bitleri seri olarak aldığı için bunları bir yerde biriktirmeli, yani bir tamponda tutmalıdır. Gerekirse sona bir parity biti eklenir.

> **Hocanın vurgusu:** Senkron/asenkron, seri/paralel haberleşme, işin yazılımsal ya da donanımsal yapılması, baud rate, bit rate, hata, parity, parity check, even parity ve odd parity temel kavramlardır; sınavlarda, özellikle test sorularında sorulabilir.

## 2. Yazılımsal seri iletişim: transmit

### 2.1 Akış diyagramı

Slayttaki akış (ekrandan, 00:20:00) şöyledir:

```text
Start
  -> Karakter bit sayacını kur, start bitini gönder
  -> Bit zamanı bekle
  -> Karakteri akümülatöre al
  -> [döngü] Biti D0 ile çıkar
       -> Bit zamanı bekle
       -> Sıradaki biti D0'a döndür, bit sayacını azalt
       -> Son bit mi? Hayır: döngü başına; Evet: devam
  -> Gerekirse parity ekle, iki stop biti gönder
  -> Return
```

Yazılımsal çözümde akışı tamamen programcı belirler: sayaç, toplam paket uzunluğu (start + veri + stop) kadar kurulur ve her bitte azaltılarak stop bitine kadar gidilir.

### 2.2 Donanım tarafı

Slayttaki küçük devrede (ekrandan, 00:25:00) D0 veri hattı iki yere bağlıdır. Seri giriş, aktif düşük `IN0` sinyaliyle açılan bir üç durumlu tampondan D0'a gelir; `IN` komutu yapıldığında seri gelen bit D0'a aktarılır. Seri çıkış tarafında D0 bir D flip-flop'un girişine bağlıdır; `OUT` yapıldığında aktif düşük `OUT0` sinyali flip-flop'u tetikler ve D0'daki bit seri çıkışta tutulur. Örnek gönderme (transmit) olduğu için burada önemli olan `OUT` komutudur.

### 2.3 Kod ve adım adım çalışması

Slayttaki kod (ekrandan, 00:25:00):

```asm
;Function: Serial data transmitter. DELAY
;          procedure determines data rate.
;Inputs:   Character to be transmitted assumed
;          passed in AL.
;Ouputs:   Serial data on bit 0 of DPORT.
;Destroys: AL,CX,flags.

        EXTRN   DELAY:NEAR
DPORT   EQU     00H

CODE    SEGMENT
        ASSUME  CS:CODE

FIG10_3 PROC    NEAR
        MOV     CX,10        ;10 bits/char
        CLC                  ;Start bit
        RCL     AL,1         ;Move to position 0
TRANS:  OUT     DPORT,AL     ;Transmit bit
        CALL    DELAY        ;Wait
        RCR     AL,1         ;Next bit
        STC                  ;Stop bit
        LOOP    TRANS        ;Do 10 times
        RET
FIG10_3 ENDP
CODE    ENDS
        END
```

Veri `AL`'dedir ve gönderim için D0 (portun 0. biti) kullanılır. Veri 8 bittir; başına start biti olarak 0, sonuna stop biti olarak 1 eklenince 10 bitlik bir paket oluşur. Bu yüzden sayaç `CX = 10` yapılır.

Hoca adımları ekranda `AL`'yi ve carry bayrağını çizerek anlattı (ekrandan, 00:30:00):

- `CLC` carry'yi 0 yapar.
- `RCL AL,1` `AL`'yi carry üzerinden bir bit sola döndürür. En yüksek bit (A7) carry'ye geçer, carry'deki 0 ise `AL`'nin 0. bitine girer.
- `TRANS` etiketindeki ilk `OUT DPORT,AL` 0. biti, yani 0'ı gönderir. Bu start bitidir.
- `CALL DELAY` bir bit zamanı bekletir. Hoca, aynı hafta labda örneği verilen delay prosedürünün de böyle çalıştığını, prosedüre kurulan sayaç süresi kadar beklendiğini söyledi. Bütün beklemelerin toplamı bir karakterin gönderilme süresidir ve baud rate'le ilgilidir.
- `RCR AL,1` döndürmeyi geri alır: carry'deki A7 yerine döner, `AL` eski hâline gelir.
- `STC` carry'yi 1 yapar.
- `LOOP TRANS` başa döner. Bu kez 0. bitteki A0 gönderilir, beklenir, `RCR` ile A1 0. konuma iner ve soldan carry'deki 1 girer, `STC` carry'yi yine 1 yapar.

Döngü her turda bir veri bitini gönderir; carry hep 1 ile beslendiği için `AL`'nin sol tarafı 1'lerle dolar. A7 gönderildikten sonra 0. bitte 1 kalır ve onuncu `OUT` bunu stop biti olarak gönderir. Böylece 10 bitlik paket tamamlanır. Veri en düşük bitten (A0) başlayarak gider.

Bu adımlar python ile bir örnek bayt (`10110010B`) üzerinde denendi (ara adım eklendi): gönderilen dizi `0` (start), `0 1 0 0 1 1 0 1` (en düşük bitten başlayarak veri) ve `1` (stop) oldu.

Hoca, 8251 ile donanımsal çalışırken de veriyi seri okuyup gönderirken buna yakın bir yapının görüleceğini söyledi.

> **Ders sonrası not:** Akış diyagramının son kutusunda "Send two stop bit" yazar; koddaki sayaç 10 olduğu için kod büyük olasılıkla tek stop biti gönderir (1 start + 8 veri + 1 stop).

## 3. 8251 USART'a giriş

USART, Universal Synchronous/Asynchronous Receiver/Transmitter'ın kısaltmasıdır. Adından da anlaşılacağı gibi hem senkron hem asenkron çalışabilir: iki cihaz birbiriyle senkron haberleşebilir ya da istedikleri anda veri gönderecek biçimde asenkron haberleşebilir. Hem veri alır hem gönderir.

28 bacaklıdır. Hoca bunu lojik devre derslerinde kullanılan siyah entegrelere benzetti; 8255 de böyledir. Bu yüzden 8255'te olduğu gibi mikroişlemciyle kullanırken adres çözümleme devresi kurulacak ve entegre `RD`, `WR` gibi kontrol sinyalleriyle beslenecektir. 28 pinin hepsini olmasa da bir kısmını iyi bilmek gerekir.

Alma ve göndermenin yanında haberleşme sırasında hata denetimini de üstlenir: parity denetimi, yanlış çerçeve (byte) okuma ve bir sonraki biti okuyup atlama gibi overrun hatalarına karşı sağlam bir yapı sunar. Böylece bütün çözümü assembly tarafında yazılımla yapmak yerine hataları, parity'yi, alma-göndermeyi ve senkron-asenkron çalışmayı bir donanım üzerinden sağlamak mümkün olur.

## 4. 8251 pinleri ve iç yapısı

### 4.1 Pinler

Proteus'taki 8251A sembolü (ekrandan, 00:35:00) üzerinden pinler anlatıldı:

- `D[0..7]`: 8 bitlik veri yolu, 8255'teki gibi.
- `RESET`: entegreyi sıfırlar.
- `CLK`: saat girişi.
- `C/D'`: kontrol/veri seçimi; aşağıda ayrıntılı anlatılıyor.
- `WR'`, `RD'`: mikroişlemcinin yazma/okuma sinyalleriyle beslenir, aktif düşüktür.
- `CS'`: aktif düşük çip seçme.
- `DTR'`, `DSR'`, `RTS'`, `CTS'`: modem uçları. Derste kullanılmayacak; yalnız `CTS'` beslenecek, çünkü içerideki gönderme (transmit) devresini tetikler. Aktif düşük olduğu için toprağa bağlanır.
- `TxD`: gönderilen (transmit) veri çıkışı. `RxD`: alınan (receive) veri girişi.
- `TxRDY`, `RxRDY`: gönderme ve almanın yapılabilir olup olmadığını, yani gönderilecek ya da gelen verinin hazır olup olmadığını bildirir.
- `TxEMPTY`: gönderme işleminin tamamlanıp tamponun boşalıp boşalmadığını bildirir.
- `TxC'`, `RxC'`: gönderme ve alma saatleri.
- `SYNDET`: senkron modda senkronizasyonu denetleyen pin; örnekler asenkron olduğu için kullanılmayacak.

Hoca sağ taraftaki en önemli dört pinin `TxD`, `RxD` ile `TxC'`, `RxC'` olduğunu söyledi. Saat pinlerine hangi frekansın verildiği çok önemlidir: bağlı cihazın üreticisi veri sayfasında hangi hızla haberleşilmesi gerektiğini söylüyorsa 8251 de o hıza göre beslenmelidir.

**Soru:** `TxD` ve `RxD` kaç bitliktir? **Cevap:** Birer bitliktir. Hoca bunu, arada seri haberleşmeyi sağlayan bir blok, bir yanda mikroişlemci, öbür yanda bir "X cihazı" çizerek açıkladı: mikroişlemci `OUT` ile 8 bit gönderir, ama X cihazı yalnız seri haberleşir. 8 biti birden gönderemeyeceği için 8251 veriyi seri hâle getirir; gelen veride de tamponlar aracılığıyla seri dünyayı paralel dünyaya uydurur.

### 4.2 İç yapı

İç yapıda (ekrandan, 00:35:00 civarı anlatım) veri yolu tamponu, okuma/yazma kontrol mantığı, gönderme ve alma tamponları ile denetim blokları bulunur. Mikroişlemciden 8 bit paralel gelen verinin seri hâle getirilmesi, seri gelen verinin de mikroişlemcinin 8 bit olarak okuyabileceği biçimde biriktirilmesi gerektiği için tamponlama şarttır; bunlar receive ve transmit tamponu olarak düşünülebilir.

8251 kontrol edilirken iki tür iş yapılabilir: 8255'teki mod 0, mod 1, mod 2 ayarına benzer biçimde direktif (mod ya da komut) göndermek ve mevcut durumu durum (status) yazmacıyla okumak. Bunların belirli bir sıraya uyması gerekir. Hiçbir şey yapmadan doğrudan mod kurulabilir; ama komutla ilgili bir şey yapmak ya da durumu okumak isteniyorsa ek bir işlem (reset) gerekir. Bu sıra 8. bölümde anlatılıyor.

Hoca ayrıca kontrol sinyallerinin (`RESET`, `CLK`, `C/D'`, `RD'`, `WR'`, `CS'`) bazı kaynaklarda "kontrol mantığı" diye gruplandığını, modem sinyallerinin ayrı tutulduğunu ve gönderme tarafında üç, alma tarafında iki kontrol sinyali olduğunu belirtti. `TxRDY` ve `RxRDY` pinleri donanımsal hazır olma denetimi içindir; aynı bilgi yazılımla, durum yazmacından da okunabilir.

## 5. Mikroişlemciye bağlantı ve adres çözümleme

### 5.1 RS-232 örneği

Bir kaynaktaki çizimde (ekrandan, 00:40:00) 8251'in `TxD` ve `RxD` uçları bir RS-232 sürücüsüne bağlıdır; RS-232 en çok bilinen seri haberleşme protokollerinden biridir. Yalnız göndermek ya da yalnız almak isteniyorsa bu uçlardan biri bağlanmayabilir. `TxC'` ve `RxC'` istenen baud rate'e uygun bir saatle beslenir. `D[7:0]` mikroişlemcinin veri yoluna, `RD'` ve `WR'` mikroişlemcinin okuma/yazma pinlerine, `C/D'` A0'a bağlıdır; gerekirse harici bir saat de `CLK`'ye bağlanabilir. `CS'` ise A7-A1 ve IO/M' hatlarını işleyen bir NAND kapısının çıkışından gelir.

**Soru:** Bu kapı yapısı neyi hatırlatıyor? **Cevap:** Adres çözümlemeyi. Labda olduğu gibi işlemci, adresi süzen latch'ler, adres çözümleme devresi ve IO cihazı sırasıyla konur. IO cihazı artık 8255 değil 8251'dir, ama adres çözümleme aynı kurallara uyar: dekoderin bir çıkışı çip seçme olur ve aktif olduğunda 8251'i seçer. Adres 8 bitten uzunsa 8 bitlik dekoder yetmez; ardışık tek/çift adres meselesi burada da geçerlidir.

### 5.2 C/D' pini ve iki adres

**Soru:** 8255'te kaç tane "A" pini vardı? **Cevap:** İki tane: A1 ve A0. Hoca bunların adres hattıyla karışabileceğini, aslında bir seçici giriş olduğunu belirtti. İki pin olduğu için dört yere erişilir: Port A, Port B, Port C ve kontrol. 8251'de ise tek bir seçici pin (`C/D'`) vardır; 0 ya da 1 alabildiği için iki adres yeterlidir. Bu yüzden soruda bir başlangıç adresi ve "ardışık çift" dendiğinde bir tane ardışık çift adres yazılır ve adresleme biter.

Hangi adres bitinin `C/D'`'ye bağlanacağı şöyle bulunur: iki ardışık adres alt alta ikilik yazılır, 0'dan 1'e değişen tek bit (örneğin A1 ya da A2) seçici olarak kullanılır.

**Soru:** C/D'nin açılımı nedir? **Cevap:** Control/Data. `D` üzerindeki çizgi aktif düşük olduğunu gösterir. Pin 1 iken kontrolle ilgili bir işlem (mod, komut yazma ya da durum okuma), 0 iken veriyle ilgili bir işlem yapılır.

### 5.3 Yazılımsal hazır olma denetimi

Hoca hazır olma denetimini, sonsuz bir döngüde bir butona basılıp basılmadığının yoklanmasına benzetti. Butona basmak bir insan arayüzü durumudur; burada ise karşıda bir X cihazı vardır. `RxRDY` ya da `TxRDY` yoklanır: alma için hazır mıyım, gönderme için tamponlar doldu mu, karşıdan veri hazır geliyor mu? Bu küçük bir el sıkışmaya (handshake) benzer ama tam olarak öyle değildir. Hazırsa mikroişlemci `IN` ile okur ya da `OUT` ile yazar; hazır değilse döngüde bekler.

## 6. 8251 yazmaçlarına erişim tablosu

Hocanın derste sürekli geri döndüğü tablo (ekrandan, 00:45:00):

| `CS'` | `C/D'` | `RD'` | `WR'` | Anlam |
|---|---|---|---|---|
| 1 | X | X | X | Veri yolu tristate |
| 0 | X | 1 | 1 | Veri yolu tristate |
| 0 | 1 | 0 | 1 | Status → CPU |
| 0 | 1 | 1 | 0 | Mode, Control, Sync ← CPU |
| 0 | 0 | 0 | 1 | Data → CPU |
| 0 | 0 | 1 | 0 | Data ← CPU |

Okuma sırası şöyledir: önce `CS'`'ye bakılır. Aktif düşük olduğu için 1 olduğu satır geçerli değildir; çalışmak için 0 olmalıdır. Sonra `C/D'`'ye bakılır. 1 ise kontrol tarafındayızdır ve iki olasılık vardır: `IN` yapılırsa (`RD'=0`) durum CPU'ya okunur, `OUT` yapılırsa (`WR'=0`) mod, komut ya da senkron karakteri yazılır. 0 ise veri tarafındayızdır: `IN` ile veri CPU'ya okunur, `OUT` ile CPU'dan 8251'e veri yazılır. Hoca, Proteus'ta `RD'` ve `WR'` girişlerinin doğrudan mikroişlemcinin sinyallerine (kablo çekmeden etiketle) bağlandığını hatırlattı.

## 7. Örnek bağlantı devresi

Proteus örneğinin bağlantı şeması (ekrandan, 00:50:00):

- `AD[0..7]` mikroişlemci yolu 8251'in `D[0..7]` pinlerine bağlıdır.
- `RESET` resetlenmeyeceği için 0'a (toprağa) bağlıdır.
- `CTS'` gönderme devresi çalışsın diye toprağa bağlıdır. `DTR'`, `DSR'`, `RTS'` boştur.
- `C/D'` A1'e, `WR'` ve `RD'` mikroişlemcinin aynı sinyallerine, `CS'` adres çözümleme devresinden gelen `CS8251` sinyaline bağlıdır.
- `CLK` için harici bir saate gerek yoktur.
- `TxC'` ve `RxC'` aynı CLOCK kaynağına bağlıdır. Bu saat Proteus'un listesinden bulunur; içine girilerek frekansı ayarlanır.
- `TxD`, sanal terminalin `RXD` girişine; terminalin `TXD` çıkışı 8251'in `RxD` girişine bağlıdır. 8251'in gönderdiği, terminalin aldığıdır; terminalin gönderdiği de 8251'in aldığıdır.
- `TxRDY`, `RxRDY`, `TxEMPTY`, `SYNDET` boştur, çünkü bu soruda donanımsal (fiziksel) hazır olma denetimi yoktur.

Hoca fiziksel hazır olma denetiminin ne demek olduğunu şöyle açıkladı: bir soru, bir cihazın çalışması bittikten ya da bir butona basıldıktan sonra verinin gönderilmesini isteyebilir. O zaman bu koşul ile 8251'in hazır olma pini bir donanımla tek bir pine indirgenip sıralı işlemler yaptırılabilir. Ya da bağlı cihaz hazır olduğunda bir bitlik onay döndürür ve bu pinin donanımsal olarak okunması gerekir.

Sanal terminal (Virtual Terminal) hem veri alıp gönderebilen hem karakterleri ekrana basabilen bir cihazdır; ekrandan girilen karakteri işlemciye de gönderir. Hoca bunu, Arduino'yu USB'den bilgisayara bağlayınca seri arayüz ekranında akan veriye benzetti.

## 8. İlk ayarlama akışı

8251'e kontrol tarafında (`C/D'=1`) `OUT` ile erişilerek alma/gönderme, kaç veri biti, stop biti olup olmadığı, hata denetimi gibi ayarlar yapılır. Bu, 8255'te kontrol yazmacına komut göndermeye benzer. Mod ve komut gibi direktifler `OUT` ile yazılır; durum ise `IN` ile okunur.

8251 bir kez (dışarıdan ya da içeriden) resetlendikten sonraki akış tanımlıdır (ekrandan, 00:55:00):

```text
External Reset / Internal Reset
  -> Write Mode Instruction
  -> Asynchronous?
       evet -> End of Mode Setting
       hayır -> Write First Sync Character
                -> Single Sync Mode?
                     evet -> End of Mode Setting
                     hayır -> Write Second Sync Character -> End of Mode Setting
```

Resetten hemen sonra yazılan değer mod komutu olarak alınır. Hoca, resetlenmeden de modun yazılabildiğini, ama o zaman kontrol adresine yazılan değerin moddan başka bir şey yapmadığını vurguladı. Komut ve durumla ilgili sonraki erişimlere ancak reset varsa izin verilir. Bu yüzden mod daha önce kurulmuş olsa bile resetten sonra yeniden kurulmalıdır.

Senkron modda senkronizasyon karakterleri yazılır: tek senkron karakter modu değilse ikinci karakter de yazılır. Asenkron modda ek senkronizasyon denetimine gerek yoktur. Mod ayarı bitince kontrol adresine yazılan sonraki değer komut (command instruction) olarak alınır. Böylece ilk ayarlama üç adımdır: reset, mod, komut.

> **Hocanın vurgusu:** Resetten sonra mod yeniden yazılmazsa ve dahili reset yapılmadan devam edilirse durum okumada sorun yaşanır. Akış sırası (reset, mod, komut) karıştırılmamalıdır.

## 9. Mod, komut ve durum yazmaçları

### 9.1 Mod yazmacı

Mod baytının yapısı (ekrandan, 01:00:00):

Asenkron mod: `S2 S1 EP PEN L2 L1 B2 B1`

| Alan | Değerler |
|---|---|
| `B2 B1` (baud rate faktörü) | 00 senkron mod, 01 faktör 1, 10 faktör 16, 11 faktör 64 |
| `L2 L1` (veri biti sayısı) | 00→5, 01→6, 10→7, 11→8 |
| `PEN` (parity izni) | 0 parity yok, 1 parity var |
| `EP` (parity türü) | 0 tek (odd), 1 çift (even) |
| `S2 S1` (stop biti sayısı) | 00 geçersiz, 01→1, 10→1,5, 11→2 |

Senkron mod: `SCS ESD EP PEN L2 L1 0 0`. En sağdaki iki bit 00 olunca senkron moddur. `L2L1`, `PEN`, `EP` aynıdır. `ESD` (harici senkron algılama) 0 ise `SYNDET` çıkış, 1 ise giriştir. `SCS` senkron karakter sayısıdır: 0 iki karakter, 1 tek karakter.

En sağdaki iki bit 00 ise senkron çalışılır; senkron modda senkronizasyon elle ya da dışarıdan (`SYNDET`) sağlanır. Başka bir değer asenkron demektir ve asenkronda haberleşme hızı (baud rate) önemlidir. 01, 10, 11 değerleri 1, 16, 64 faktörlerini seçer.

**Soru:** Faktör 1, 16, 64 nedir? **Cevap:** Öğrenciler cevap vermeyince hoca açıkladı: saat pinlerine (`TxC'`, `RxC'`) bir frekans değeri veriliyor; faktör bu değerle ilişkili olarak hızı belirler. Hoca bunu, verilen değerin bazen yetmeyebileceği, karşıdaki cihaz yüksek frekansta haberleşiyorsa 16 ya da 64 katına çıkarılabileceği biçiminde anlattı. Faktör 1'de saat değeri aynen kullanılır.

> **Ders sonrası not:** Hoca faktörü saat değerini 16 ya da 64 ile çarpmak diye anlattı. 8251'de büyük olasılıkla tersidir: asenkron modda baud rate, saat frekansının faktöre bölünmesiyle bulunur; yani faktör 16 iken saat, baud rate'in 16 katı olmalıdır (9600 baud için 153,6 kHz). Faktör 1'de saat frekansı doğrudan baud rate'tir; derste kullanılan 9,6 kHz saat ile 9600 baud eşleşmesi bununla tutarlıdır.

Veri biti sayısı 5, 6, 7 ya da 8 olabilir; derste örnek 8 bit olduğu için 11 seçilecek. Parity kullanılıp kullanılmayacağı `PEN` ile, türü `EP` ile seçilir.

**Soru:** 1,5 stop biti ne işe yarar? **Cevap:** Hoca ekranda bir kare dalga çizerek (ekrandan, 01:05:00) bir bit süresi ve ek yarım bit süresi gösterdi. Stop biti bekleyen bir alıcı yalnız 1 ya da 0'a bakıyorsa, uzun bir verinin içinde de 1'ler, hatta üst üste iki 1 bulunabilir; bu durumda stop biti veriden ayırt edilemeyebilir. Bir buçuk bitlik stop, diğerlerinden farklı uzunlukta bir işaret olduğu için karşı tarafın veriyi ayrıştırırken stop bitini ayırt etmesine yardım eder.

### 9.2 Komut (kontrol) yazmacı

Komut baytının bitleri (ekrandan, 01:25:00):

| Bit | Ad | Anlam |
|---|---|---|
| D0 | `TXEN` | 1 gönderme izni (8251 gönderici olacak mı) |
| D1 | `DTR` | 1 ise `DTR'` = 0 (gönderim için veri hazır) |
| D2 | `RXE` | 1 alma izni (8251 alıcı olacak mı) |
| D3 | `SBRK` | 1 break karakteri gönder, 0 normal |
| D4 | `ER` | 1 hata bayraklarını sıfırla |
| D5 | `RTS` | 1 ise `RTS'` = 0 (alım için veri hazır) |
| D6 | `IR` | 1 dahili reset; mod komutu yeniden yüklenecekse 8251 resetlenmelidir |
| D7 | `EH` | 1 hunt modu; senkron modda senkron karakter aramak için |

Hoca şunları vurguladı: gönderme mi alma mı yapılacağına D0 ve D2 ile karar verilir. Donanım yerine yazılımla hazır olma denetimi yapılıyorsa, gönderen taraf gönderimin hazır olduğunu yazılımla kesin denetleyebilmelidir. Break biti, bir cümle gönderilirken boşluğun ASCII değerini göndermek yerine yalnız kontrol yazmacıyla bir boşluk karakteri göndermeye yarar diye anlatıldı. <!-- BELİRSİZ: Hoca SBRK'yi "boşluk karakteri gönderme" diye anlattı; SBRK, TxD hattını sürekli boşluk (0) seviyesinde tutarak break durumu oluşturur, bir ASCII boşluk karakteri göndermez. --> Alma tarafında ise karşı cihazın hazır olma pini donanımla denetlenebileceği gibi, `RTS` ile yazılımda da ek bir denetim yapılabilir.

**Soru:** Dahili reset neden önemlidir? **Cevap:** Harici ve dahili olmak üzere iki reset vardır. Harici reset `RESET` pinine bir şey bağlanarak yapılır; örneğin labda kullanıcı bir butona bastığında ilk ayarın yapılması istenebilir. Dahili reset ise yazılımla, kontrol yazmacının D6 biti 1 yapılarak yapılır; bu, ilk ayarlama akışını başlatır.

### 9.3 Durum yazmacı

Durum yazmacı (ekrandan, 01:10:00) `C/D'=1` iken `IN` ile okunur; veri değil 8251'in durumu okunur.

| Bit | Ad | Anlam |
|---|---|---|
| D0 | `TxRDY` | İşlemci gönderilecek yeni karakteri yazabilir mi |
| D1 | `RxRDY` | İşlemcinin okuyacağı veri hazır mı |
| D2 | `TxEMPTY` | Gönderme tamponu boşaldı mı |
| D3 | `PE` | 1: parity hatası |
| D4 | `OE` | 1: overrun hatası (önceki bayt okunmadan sonraki alındı) |
| D5 | `FE` | 1: çerçeve hatası (yalnız asenkron; stop biti algılanamadı) |
| D6 | `SYNDET/BD` | Senkron algılama / break algılama |
| D7 | `DSR` | 1 ise `DSR'` = 0; cihaz veri almaya hazır |

**Soru:** Durum yazmacındaki `TxRDY` ne işe yarar? **Cevap:** Bir öğrenci D0'daki biti gösterdi; hoca açıkladı: 8251'in `TxRDY` pini fiziksel bir sinyaldir ve dışarıdan, başka bir cihazdan, kullanıcıdan ya da butondan gelen bir koşulla birlikte donanımsal olarak denetlenir. Durum yazmacındaki `TxRDY` biti ise yazılımla okunur. Hoca pinleri bir onay (acknowledge) sinyaline benzetti; aynısı `RxRDY` için de geçerlidir.

`TxEMPTY`, gönderilen verinin tampondan tamamen boşaltılıp boşaltılmadığını söyler. Hata bitleri okuma ya da gönderme sırasında bir sorun çıktığını bildirir. Parity hatası bir bitlik hatayı, yani toplam 1 sayısıyla ilgili bir tutarsızlığı gösterir. Overrun hatası, okunan bitlerden sonrakinin yanlışlıkla okunduğunu, yani çok hızlı okunduğunu bildirir; özellikle X cihazıyla 8251'in baud rate'leri arasında uyumsuzluk varsa ortaya çıkar. Hatanın tam yerini söylemez ama hata yapıldığını bildirir. Hata bayt düzeyindeyse, yani yanlış çerçeve okunuyorsa çerçeve hatası oluşur.

## 10. Proteus örneği: receive

### 10.1 Sorunun kurulması

Hoca soruyu baştan söylemedi; kod adım adım çözüldükçe sorunun ortaya çıkmasını istedi, çünkü soruyu önce söylemenin ezbere yol açtığını düşünüyordu. Örneğin başlığı "Örnek – Receive (Proteus Örnekleri #8 → _8__8251)" idi (ekrandan, 01:20:00).

Devrede adres çözümleme bir dekoderle yapılmış ve çıkışı `CS8251` sinyalini vermektedir. <!-- BELİRSİZ: Hoca dekoder girişlerini "A9, A3, A2, A0" ve çıkışı "12" diye okudu; kare bu ayrıntıyı göstermiyor. --> Soru, `208H` adresinden başlayan ardışık çift adresleri kullanmayı istemektedir.

**Soru:** `208H`'in ardışık çifti nedir? **Cevap:** Hoca "`210H` değil mi?" diye sordu; bir öğrenci doğrusunun `20AH` olduğunu söyledi, çünkü onaltılık sistemde 9'dan sonra A gelir (`208H`, `209H`, `20AH`). İki adres ikilik yazıldığında:

```text
208H = 0010 0000 1000
20AH = 0010 0000 1010
                   ^ A1
```

Yalnız A1 değişir; bu yüzden `C/D'` pinine A1 bağlanmıştır. `208H` veri adresi (`C/D'=0`), `20AH` kontrol/durum adresidir (`C/D'=1`). Adres 16 bitlik bir dekoder gerektirdiği için `DX` ile kullanılır.

### 10.2 Mod ve dahili reset

İlk satırlar (ekrandan, 01:20:00 ve 01:25:00):

```asm
STAK    SEGMENT PARA STACK 'STACK'
        DW 20 DUP(?)
STAK    ENDS

DATA    SEGMENT PARA 'DATA'
DIGITS  DB 00H
DATA    ENDS

CODE    SEGMENT PARA 'CODE'
        ASSUME CS:CODE, DS:DATA, SS:STAK
START:
        MOV AX, DATA
        MOV DS, AX

        MOV DX, 020Ah
        MOV AL, 01001101B
        OUT DX, AL

        MOV AL, 40H
        OUT DX. AL
```

Kodun başındaki açıklamada simülasyondan önce 8086 modelinin iç bellek boyutunun `0x10000` yapılması gerektiği yazar. Son satır slaytta `OUT DX. AL` diye noktayla yazılmıştır; doğrusu `OUT DX, AL`'dir.

**Soru:** 25-27. satırlar ne yapıyor? **Cevap:** `DX`'te `20AH` var, yani A1 = 1 ve `C/D'=1`; kontrol tarafındayız. `OUT` yapıldığı için `WR'=0`, yani mod, kontrol ya da senkron yazılıyor. Senkron olamaz, mod ya da komuttur; hiçbir şey yapmadan yazılabilen ilk değer mod olduğu için bu bir mod baytıdır.

Mod baytı `01001101B`'nin çözümü (sağdan sola):

- `B2B1 = 01`: faktör 1. Saat ne verildiyse aynen kullanılır; karşıdaki cihaz (sanal terminal) da aynı hızda çalışmalıdır.
- `L2L1 = 11`: 8 veri biti.
- `PEN = 0`: parity yok; `EP` bu durumda önemsizdir (0 yazılmış).
- `S2S1 = 01`: 1 stop biti.

Hoca, kendi kodunuzda bu tür paket açıklamalarını küçük yorum satırlarıyla yazmanın işi kolaylaştıracağını önerdi.

**Soru:** 29-30. satırlarda gönderilen `40H` nedir? **Cevap:** Bir öğrenci "dahili reset yapıyoruz" dedi. `40H = 01000000B`; yalnız D6 (`IR`) 1'dir (ekrandan, 01:25:00). `DX`'te hâlâ `20AH` vardır, yani hâlâ `C/D'=1` ve yazma; bu değer mod yazıldıktan sonra geldiği için komut olarak alınır ve dahili reseti etkinleştirir.

> **Hocanın vurgusu:** Moddan hemen sonra dahili reset yapılmazsa durum yazmacı kullanılırken sorun yaşanır. Bu adım bu yüzden zorunludur.

### 10.3 Mod yeniden ve komut

Dahili resetten sonra 32-33. satırlarda 26-27. satırlardaki mod aynen yeniden yazılır, çünkü reset sonrası ilk değer yine mod olarak alınır. Ardından 35-36. satırlarda komut yazılır. Hocanın anlatımına göre komutta:

- D0 (`TXEN`) ve D2 (`RXE`) 1'dir, çünkü hem alma hem gönderme yapılacaktır.
- D4 (`ER`) 1'dir: daha önce bir hata bayrağı oluşmuşsa silinir ki program boşuna yanlış döngüye girmesin. Kodun öncesinde hata oluşturacak bir şey olmadığı için bu ek bir güvencedir.
- Hunt modu senkron haberleşme için olduğundan kullanılmaz; dahili reset zaten yapıldığı için `IR` 0'dır. Diğer bitler bu soruda önemsizdir.

<!-- BELİRSİZ: 31-46. satırların (mod yeniden, komut baytı, durum yoklama döngüsü) tam metni karelerde görünmüyor. Anlatıma göre komut büyük olasılıkla 00010101B (15H), receive yoklaması AND AL,02H olabilir. -->

Kod sonra `DX`'e yine `20AH`'i yazar. Hoca bunun gerekli olmadığını, `C/D'`'nin hâlâ 1 olduğunu vurgulamak için yazıldığını söyledi.

### 10.4 RxRDY yoklama ve veri okuma

**Soru:** Tekrar etiketindeki döngü ne yapıyor? **Cevap:** `20AH`'de `C/D'=1` ve `IN` yapıldığı için `RD'=0`; durum okunuyor. Reset yapıldığı için durum okunabilir. Bir öğrenci cevap verdi: döngü `RxRDY`'nin aktif olup olmadığını denetliyor. Durum okunur, ilgili bit dışındaki değerler maskelenir; alma hazır olana kadar döngüde kalınır, hazır olunca çıkılır.

Ardından veri okunur (ekrandan, 01:30:00):

```asm
        MOV DX, 0208H
        IN  AL, DX
        SHR AL, 1
        INC AL

        MOV BL, AL

        MOV DX, 020AH
```

`DX` `208H`'e çekilir; `C/D'=0` ve `IN` yapıldığı için `RD'=0`, yani Data → CPU. `AL`'ye terminalden gelen karakter gelir.

`INC AL` sorunun içeriğiyle ilgilidir: terminalden gelen karakterin alfabede bir sonrakini ekrana basmak. Büyük A gelirse büyük B, küçük k gelirse küçük l yazılacaktır; ikilik olarak 1 eklemek sıradaki karakteri verir.

`SHR AL,1` için hoca şunu anlattı: bu kaydırma yapılmazsa Proteus'ta sorun çıkıyor. Hocanın gözlemine göre 1 bitlik stop seçildiğinde 8 bitlik veriye bir bit daha eklenip 9 bitlik bir veri gelmiş gibi oluyor ve veri bir bit kaymış oluyor; bu yüzden sağa kaydırmak gerekiyor. Hoca bunun Proteus'taki bir hata olabileceğini de söyledi ve 8251 ile alma yaparken bir kez kaydırmanın gerektiğini akılda tutmayı önerdi.

> **Ders sonrası not:** 8251'in veri yazmacına stop biti yazılmaz; alınan 8 bit doğrudan okunur. Buradaki kaydırma gereği büyük olasılıkla Proteus modelinin ya da terminal ayarlarının bir özelliğidir, 8251'in genel bir davranışı değildir.

Böylece sorunun tamamı ortaya çıkar: 16 bitlik dekoder gerektiren bir adres verilmiş; sanal terminalden girilen karakter alınacak ve bir sonraki karakter terminale basılacaktır; parity kullanılmayacak, baud rate terminaldekiyle uyumlu olacaktır.

### 10.5 TxRDY yoklama ve yazma

`AL` `BL`'ye yedeklenir, çünkü sonraki durum işlemleri `AL`'yi bozacaktır. `DX`'e yine `20AH` yazılır; `C/D'=1` ve `IN` ile durum okunur. Bu kez denetlenen bit D0, yani `TxRDY`'dir: önceki döngüde `02H` ile `RxRDY`, şimdi `01H` ile `TxRDY` maskelenir. Hem karşı cihazla hem 8251'in kendi içinde gönderme ve almaya hazır olunduğunun denetlenmesi gerekir.

Hazır olunca `C/D'` yeniden 0'a çekilir (`DX = 208H`), `BL` `AL`'ye geri alınır ve `OUT` ile `WR'=0`, yani Data ← CPU yapılır; karakter terminale basılır.

### 10.6 Baud rate ayarı ve çalıştırma

Sorunun en önemli teknik isteği haberleşme ayarlarıdır. Sanal terminalin özelliklerinde (ekrandan, 01:35:00) baud rate 9600, veri biti 8, parity NONE, stop biti 1 seçilidir. Soru 9600 derse 8251'e bağlanan saat de buna göre kurulmalıdır: saat 9,6 kHz yapılmış, faktör 1 seçildiği için 8251 de 9600 baud ile haberleşir. İki tarafın değerleri birbiriyle eşleşmelidir ve bunlar elle girilir. Veri 8 bit ve stop biti 1 olduğu için mod baytında da bu değerler kurulmuştur.

Simülasyon çalıştırıldığında terminalden büyük A girilince B, U girilince V, büyük B girilince büyük C geldi.

## 11. Proteus örneği: transmit

İkinci örnek yalnız gönderme yapar. Akış aynıdır: 21. satırdan başlayarak `20AH` adresine mod yazılır, dahili reset (`40H`) gönderilir, mod ve komut yeniden yazılır. Sonra `C/D'=1` iken durum okunur ve `AL` `01H` ile maskelenerek en sağdaki bitin 1 olması, yani `TxRDY` beklenir. Hazır olunca veri adresine `AL`'nin içeriği yazılır.

**Soru:** `AL`'de `41H` varken ekrana ne basılır? **Cevap:** `41H`, büyük A'nın ASCII kodudur. Kod döngüde olduğu için terminale sürekli A basılır (ekrandan, 01:40:00). Ardından değer `4BH` yapılınca terminale K basıldı.

Hoca Proteus kullanımıyla ilgili bir uyarı yaptı: simülasyon sırasında sanal terminal penceresi kapatılırsa, yeniden çalıştırıldığında pencere gelmez. Bu durumda Debug menüsünden sanal terminal yeniden açılır. Bu soru her yıl soruluyormuş.

Devreye bir logic analyzer da eklenmiştir: A ve B kanallarına istenen pinler ya da yollar bağlanarak lojik sinyallerin değişimi izlenebilir. Örnekte bir kanala veri hattı, diğerine `TxRDY` pini bağlanmıştır. Kod yazılımla `TxRDY`'yi denetlese de pinin davranışını göstermek için bağlanmıştır; soru donanımsal denetim isteseydi bu pin kullanılırdı. Logic analyzer'da (osiloskopta olduğu gibi) bir kez "Capture"a basmak gerekir. Görüntüde verinin ancak `TxRDY` aktif olduktan, yani gönderime izin verildikten sonra gönderildiği görülür. En baştaki farklı sinyalin dikkate alınmaması gerektiği söylendi.

Hoca konuyu daha iyi anlamak için, modüllerin nasıl çalıştığını, hangi pinin nereye bağlandığını ve paketlerin yapısını elle çizerek anlatan video derslerin yararlı olduğunu, paylaşılan kaynak kodlarını değiştire değiştire denemeyi önerdi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): Seri veri gönderen alt programda `CX = 10`, `CLC`, `RCL AL,1`, döngüde `OUT DPORT,AL`, `CALL DELAY`, `RCR AL,1`, `STC`, `LOOP TRANS` vardır. Bir karakter için kaç bit gönderilir ve hangi sırayla?

> **Çözüm:** 10 bit gönderilir. İlk `OUT` `CLC` + `RCL` ile 0. bite getirilen 0'ı (start biti) gönderir. Sonraki sekiz turda veri bitleri en düşük bitten başlayarak gider. Her `RCR`'de soldan carry'deki 1 girdiği için onuncu turda 0. bitte 1 vardır; bu stop bitidir. `10110010B` için dizi: `0`, `0 1 0 0 1 1 0 1`, `1` (python ile denendi).

**Soru 2** (derste sözlü, 00:32:56): 8251'in `TxD` ve `RxD` pinleri kaç bitliktir?

> **Çözüm:** Birer bitliktir. Mikroişlemci tarafı 8 bit paralel, cihaz tarafı tek hat üzerinden seridir; 8251 aradaki dönüşümü yapar.

**Soru 3** (derste sözlü, 00:40:48): `C/D'` pininin açılımı nedir, 1 ve 0 değerleri ne anlama gelir?

> **Çözüm:** Control/Data. 1: kontrol işlemi (mod/komut yazma, durum okuma); 0: veri işlemi (veri okuma/yazma).

**Soru 4** (derste sözlü, 01:00:39): Mod yazmacındaki baud rate faktörünün 1, 16, 64 değerleri ne işe yarar?

> **Çözüm:** Saat pinlerine verilen frekans ile haberleşme hızı arasındaki oranı seçer. Faktör 1'de saat frekansı doğrudan baud rate'tir. 8251 veri sayfasına göre faktör 16 ya da 64'te saat, baud rate'in 16 ya da 64 katı olmalıdır (derste hoca bunu "katına çıkarma" diye anlattı; bkz. 9.1'deki ders sonrası not).

**Soru 5** (derste sözlü, 01:03:36): 1,5 stop biti ne sağlar?

> **Çözüm:** Hocanın açıklamasına göre stop işaretini diğer bitlerden farklı uzunlukta yapar; alıcı, verinin içinde bulunabilecek ardışık 1'lerle stop bitini daha kolay ayırt eder.

**Soru 6** (derste sözlü, 01:18:49): `208H` adresinin ardışık çifti nedir ve `C/D'` hangi adres hattına bağlanmalıdır?

> **Çözüm:** `20AH`. `208H = 0010 0000 1000`, `20AH = 0010 0000 1010`; yalnız A1 değişir, bu yüzden `C/D'` A1'e bağlanır.

**Soru 7** (ekrandan, 01:20:00): `MOV DX,020Ah`, `MOV AL,01001101B`, `OUT DX,AL` satırları ne yapar? Mod baytını çözün.

> **Çözüm:** `C/D'=1` ve `WR'=0` olduğu için kontrol tarafına yazılır; resetten sonraki ilk değer olduğu için moddur. `01 00 11 01`: 1 stop biti, parity türü önemsiz (0), parity yok, 8 veri biti, faktör 1 (asenkron).

**Soru 8** (ekrandan, 01:25:00): Moddan sonra gönderilen `40H` ne yapar?

> **Çözüm:** `40H = 01000000B`; komut yazmacında yalnız D6 (`IR`, dahili reset) 1'dir. 8251 resetlenir; sonra mod yeniden yazılmalı ve ardından komut yazılmalıdır.

**Soru 9** (derste sözlü, 01:29:05): Durum yazmacını okuyan döngü neyi denetliyor?

> **Çözüm:** Receive örneğinde `RxRDY`'yi (D1): alınacak karakter hazır olana kadar döngüde kalınır. Gönderme öncesi ikinci döngüde ise `TxRDY` (D0) denetlenir.

**Soru 10** (ekrandan, 01:30:00): `IN AL,DX` (`DX = 0208H`), `SHR AL,1`, `INC AL` satırlarından sonra `AL`'de ne vardır?

> **Çözüm:** Terminalden gelen karakter okunur, Proteus'taki bir bitlik kayma `SHR` ile düzeltilir, `INC` ile alfabede bir sonraki karakter elde edilir. Derste A → B, U → V, B → C görüldü.

**Soru 11** (derste sözlü, 01:38:14): Transmit örneğinde `AL = 41H` iken terminale ne basılır?

> **Çözüm:** `41H` büyük A'nın ASCII kodudur; döngü sürekli çalıştığı için terminale sürekli A basılır. `4BH` verildiğinde K basılır.

## Dersin Toparlaması

Bu derste seri haberleşmenin yazılım ve donanımla nasıl yapıldığı görüldü. Yazılımsal çözümde tek bir port biti, bir bit sayacı, döndürme komutları ve bir gecikme prosedürüyle start, veri ve stop bitleri sırayla gönderildi. Donanımsal çözümde 8251 USART tanıtıldı: pinleri, `C/D'` ile seçilen iki adres, `CS'`/`C/D'`/`RD'`/`WR'` erişim tablosu, reset → mod → komut sırasıyla yapılan ilk ayarlama ve mod, komut ve durum yazmaçlarının bitleri incelendi.

Son bölümde iki Proteus örneği adım adım çözüldü. Receive örneğinde terminalden alınan karakterin bir sonrakini geri yazan program, transmit örneğinde ise terminale sürekli karakter gönderen program anlatıldı. Saat frekansı, faktör ve terminalin baud rate, veri biti, parity ve stop biti ayarlarının birbiriyle eşleşmesi gerektiği gösterildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
