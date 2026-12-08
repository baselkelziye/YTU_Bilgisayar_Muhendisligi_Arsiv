# Ders 7 Çalışma Özeti: Yazılımsal Seri İletişim ve 8251 USART

## Genel Konular

- Seri haberleşmenin temel kavramlarının tekrarı
  - Seri haberleşme, bitlerin tek hat üzerinden peş peşe (sequential) gönderilip alınmasıdır. Mikroişlemci ise `IN`/`OUT` komutlarıyla aynı anda 8 bit aktarır; bu yüzden paralel veriyi seriye, seri veriyi paralele çeviren bir yapı gerekir.
  - Senkron haberleşmede iki cihaz ortak bir senkronizasyonla sürekli iletim yapar. Asenkron haberleşmede veri istenen anda, aralarda boşluklarla gönderilir; verinin başı ve sonu start ve stop bitleriyle belirlenir.
  - Her bit gönderildikten sonra bir "bit zamanı" kadar beklenir. Bu bekleme süresi baud rate'i (bit hızını) belirler.
- Yazılımsal seri iletişim: transmit algoritması (ekrandan, 00:20:00)
  - Akış: karakter bit sayacını kur ve start bitini gönder, bit zamanı bekle, karakteri akümülatöre al; sonra döngüde bit'i D0 üzerinden çıkar, bit zamanı bekle, sıradaki biti D0'a döndür ve sayacı azalt, son bit değilse başa dön; sonda gerekirse parity ekle ve stop bitini gönder.
  - Donanım tarafında D0 hattı bir tampon (aktif düşük `IN0`) üzerinden seri girişe, bir D flip-flop (aktif düşük `OUT0` ile tetiklenen) üzerinden seri çıkışa bağlıdır (ekrandan, 00:25:00).
- Yazılımsal transmit kodu (ekrandan, 00:25:00)
  - Karakter `AL` içinde gelir, seri veri `DPORT`'un 0. bitinden çıkar. `CX = 10` (1 start + 8 veri + 1 stop).
  - `CLC` ile carry 0 yapılır, `RCL AL,1` ile 0 (start biti) `AL`'nin 0. bitine taşınır. Döngüde `OUT` ile bit gönderilir, `DELAY` ile beklenir, `RCR AL,1` ile sıradaki bit 0. konuma gelir, `STC` ile carry 1 yapılır, `LOOP` 10 kez döner.
  - Her `RCR`'de soldan carry'deki 1 girdiği için veri bitleri bitince `AL`'nin 0. bitinde 1 kalır; 10. adımda bu 1 stop biti olarak gönderilir. Veri en düşük bitten başlayarak gider.
- 8251 USART (Universal Synchronous/Asynchronous Receiver/Transmitter)
  - Hem senkron hem asenkron çalışır, hem veri alır hem gönderir. 28 bacaklıdır. 8255 gibi mikroişlemciye adres çözümleme devresi ve `RD`/`WR` kontrol sinyalleriyle bağlanır.
  - Parity hatası, çerçeve (framing) hatası ve overrun hatası gibi hataları donanımda denetler. Bu işler yazılımda yapılmak yerine donanıma bırakılmış olur.
  - İçinde transmit ve receive tamponları vardır; bir yanı paralel, öbür yanı seri dünyadır.
- 8251 pinleri (ekrandan, 00:35:00)
  - `D0-D7`: 8 bitlik veri yolu. `RESET`: sıfırlama. `CLK`: saat girişi.
  - `C/D'`: kontrol/veri seçimi; mikroişlemcinin bir adres hattına bağlanır. `RD'`, `WR'`: aktif düşük okuma/yazma. `CS'`: aktif düşük çip seçme (adres çözümleme devresinden).
  - `TxD`: seri veri çıkışı, `RxD`: seri veri girişi. Her biri tek bitlik hattır.
  - `TxRDY`, `RxRDY`: gönderme/alma hazır. `TxEMPTY`: gönderim tamponu boşaldı mı. `TxC'`, `RxC'`: gönderme/alma saatleri; baud rate bunlarla belirlenir.
  - `SYNDET`: senkron modda senkronizasyon algılama; derste kullanılmayacak. Modem pinleri (`DTR'`, `DSR'`, `RTS'`) kullanılmaz; `CTS'` aktif düşük olduğu için gönderme devresini açmak üzere toprağa bağlanır.
- 8251 yazmaç erişim tablosu (ekrandan, 00:45:00)
  - `CS'=1`: veri yolu üç durumlu (tristate).
  - `CS'=0`, `RD'=1`, `WR'=1`: veri yolu tristate.
  - `CS'=0`, `C/D'=1`, `RD'=0`: Status → CPU (durum okunur, `IN`).
  - `CS'=0`, `C/D'=1`, `WR'=0`: Mode, Control, Sync ← CPU (`OUT`).
  - `CS'=0`, `C/D'=0`, `RD'=0`: Data → CPU (veri okunur).
  - `CS'=0`, `C/D'=0`, `WR'=0`: Data ← CPU (veri gönderilir).
- Adresleme
  - 8255'te iki adres hattıyla dört yere (Port A, B, C, kontrol) erişilir; 8251'de tek seçici hat (`C/D'`) olduğu için iki adres yeterlidir.
  - Verilen başlangıç adresi ve "ardışık çift" adres alt alta ikilik yazılır; değişen tek bit `C/D'` pinine bağlanır.
- 8251 ilk ayarlama akışı (ekrandan, 00:55:00)
  - Harici ya da dahili resetten sonra yazılan ilk komut mod komutu (Mode Instruction) olarak algılanır.
  - Asenkron modda doğrudan mod ayarı biter. Senkron modda birinci senkronizasyon karakteri yazılır; tek senkron karakter modu değilse ikinci karakter de yazılır.
  - Mod ayarından sonra aynı adrese yazılan veri artık komut (Command Instruction) olarak alınır. Akış: reset, mod, komut.
- Mod yazmacı (ekrandan, 01:00:00)
  - Asenkron: `S2 S1 EP PEN L2 L1 B2 B1`.
    - `B2B1`: 00 senkron mod, 01 faktör 1, 10 faktör 16, 11 faktör 64.
    - `L2L1`: veri biti sayısı 00→5, 01→6, 10→7, 11→8.
    - `PEN`: parity var/yok. `EP`: 0 tek (odd), 1 çift (even).
    - `S2S1`: stop biti 00 geçersiz, 01→1, 10→1,5, 11→2.
  - Senkron: `SCS ESD EP PEN L2 L1 0 0`. `ESD`: SYNDET çıkış (0) ya da giriş (1). `SCS`: 0 iki, 1 tek senkron karakter.
- Komut (kontrol) yazmacı (ekrandan, 01:25:00)
  - `D0 TXEN`: gönderme izni. `D1 DTR`. `D2 RXE`: alma izni. `D3 SBRK`: boşluk (break) karakteri gönder. `D4 ER`: hata bayraklarını sıfırla. `D5 RTS`. `D6 IR`: dahili reset (mod komutu yeniden yüklenecekse 8251 resetlenmelidir). `D7 EH`: hunt modu (senkron modda senkron karakter arama).
- Durum yazmacı (ekrandan, 01:10:00)
  - `D0 TxRDY`, `D1 RxRDY`, `D2 TxEMPTY`, `D3 PE` (parity hatası), `D4 OE` (overrun hatası), `D5 FE` (çerçeve hatası, yalnız asenkron), `D6 SYNDET/BD`, `D7 DSR`.
  - Durum yazmacındaki `TxRDY` biti yazılımla yoklanır; pin olan `TxRDY` ise donanımsal (fiziksel) kontrol içindir.
- Proteus örneği 1: Receive (ekrandan, 01:20:00 ve 01:30:00)
  - Veri adresi `0208H`, kontrol/durum adresi `020AH`; değişen bit A1 olduğu için `C/D'` pinine A1 bağlanır.
  - Mod `01001101B` (faktör 1, 8 veri biti, parity yok, 1 stop biti), sonra `40H` ile dahili reset, sonra mod yeniden ve komut yazılır.
  - Durum yazmacı `RxRDY` gelene kadar yoklanır, `0208H`'den karakter okunur, `SHR AL,1` ve `INC AL` yapılır, `TxRDY` beklenip bir sonraki karakter terminale yazılır.
- Proteus örneği 2: Transmit
  - Aynı ilk ayarlamadan sonra `TxRDY` (durumun 0. biti) beklenir ve `AL`'deki `41H` ('A') sürekli terminale gönderilir. Logic analyzer ile `TxRDY` pini ve veri hattı izlenir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Temel kavramlar
  - Senkron/asenkron, seri/paralel haberleşme, yazılımsal ve donanımsal çözüm, baud rate, bit rate, parity, even/odd parity kavramları bilinmelidir; test sorularında sorulabilir.
- Reset sonrası sıra zorunludur
  - Resetten sonra ilk yazılan komut mod olarak alınır. Mod yazılmış olsa bile dahili reset yapıldıysa mod yeniden yazılmalıdır; ardından komut yazılır ve durum okunabilir. Dahili reset yapılmadan devam edilirse durum okumada sorun yaşanır.
- `C/D'` pinine hangi adres bitinin bağlanacağı
  - İki ardışık adres ikilik yazılır, değişen bit seçilir. Örnekte `208H` ile `20AH` arasında değişen bit A1'dir.
- `CTS'` toprağa bağlanır
  - Aktif düşük olduğu için bağlanmazsa gönderme devresi çalışmaz.
- Baud rate eşleşmesi
  - 8251'in saat frekansı × faktör, karşıdaki cihazın (sanal terminal) baud rate'iyle aynı olmalıdır. Örnekte saat 9,6 kHz, faktör 1, terminal 9600 baud, 8 veri biti, parity yok, 1 stop biti.
- Proteus'ta sanal terminal
  - Simülasyonda sanal terminal penceresi kapatılırsa yeniden çalıştırınca gelmez; Debug menüsünden yeniden açılır.
- Receive örneğinde `SHR AL,1`
  - Hoca, bu kaydırma yapılmazsa Proteus'ta alınan karakterin bir bit kaymış geldiğini söyledi.

## Kısa Tekrar Notları

- Seri haberleşme: bitler tek hattan peş peşe; mikroişlemci 8 biti paralel aktarır.
- Asenkron çerçeve: start biti 0, veri bitleri (en düşük bit önce), isteğe bağlı parity, stop biti 1.
- Yazılımsal transmit: `CX=10`, `CLC`, `RCL AL,1`, döngüde `OUT`, `CALL DELAY`, `RCR AL,1`, `STC`, `LOOP`.
- 8251: 28 pin, senkron/asenkron, alma/gönderme, donanımsal hata denetimi.
- `C/D'=1`: mod/komut yazma ve durum okuma; `C/D'=0`: veri okuma/yazma.
- İlk ayarlama: reset → mod → (senkronsa senkron karakterleri) → komut.
- Mod `01001101B`: 1 stop, parity yok, 8 bit, faktör 1.
- Komut `40H`: dahili reset (D6).
- Durum: D0 `TxRDY`, D1 `RxRDY`, D2 `TxEMPTY`, D3 PE, D4 OE, D5 FE.
- Receive: `RxRDY` için durumu `AND AL,02H` ile yokla; transmit: `TxRDY` için `AND AL,01H` ile yokla.
- Stop biti 1,5 seçeneği, stop bitini veri içindeki 1'lerden ayırt etmeyi kolaylaştırır.

## Detaylı Açıklamalar

### Yazılımsal seri gönderim

Mikroişlemci bir porta `OUT` yaptığında 8 bit aynı anda çıkar. Seri bir cihaza veri göndermek için ise bitlerin tek bir hattan sırayla, her biri bir bit zamanı kadar tutularak çıkması gerekir. Yazılımsal çözümde bu işi bir sayaç ve bekleme prosedürü yapar. Slayttaki devrede D0 hattı, aktif düşük `IN0` ile açılan bir tampon üzerinden seri girişi okur; aktif düşük `OUT0` ile tetiklenen bir D flip-flop da D0'daki biti seri çıkışa tutar (ekrandan, 00:25:00).

Slayttaki kod (ekrandan, 00:25:00):

```asm
        EXTRN   DELAY:NEAR
DPORT   EQU     00H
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
```

Çalışma şöyledir: `CLC` carry'yi 0 yapar. `RCL AL,1` ile `AL` bir sola döner; en yüksek bit carry'ye çıkar, carry'deki 0 da 0. bite girer. İlk `OUT` bu 0'ı, yani start bitini gönderir. `RCR AL,1` `AL`'yi eski hâline getirir; `STC` carry'yi 1 yapar. Sonraki her turda önce 0. bit gönderilir, sonra `RCR` ile sıradaki bit 0. konuma iner ve soldan carry'deki 1 girer. Sekiz veri biti bittiğinde `AL` 1'lerle dolmuştur, onuncu `OUT` 1 göndererek stop bitini oluşturur. Toplam bekleme süreleri bir karakterin gönderilme süresini, dolayısıyla baud rate'i belirler. Kodun adımları python ile örnek bir bayt üzerinde denendi: çıkış dizisi 0 (start), en düşük bitten başlayarak 8 veri biti ve 1 (stop) oldu.

Slayttaki akış diyagramının son kutusunda "Send two stop bit" yazar; koddaki sayaç ise 10 olduğu için kod tek stop biti gönderir.

### 8251'in mikroişlemciye bağlanması

8251 tıpkı 8255 gibi bir adres çözümleme devresinin çıkışıyla (`CS'`) seçilir, `RD'` ve `WR'` doğrudan mikroişlemciden gelir. 8255'te A1-A0 ile dört yere erişilirken 8251'de yalnız `C/D'` vardır, yani iki adres yeterlidir. Seçici hattın hangi adres bitine bağlanacağı, verilen iki ardışık adresin ikilik yazımında değişen bite bakılarak bulunur. Proteus örneğinde adresler `0208H` (`0010 0000 1000`) ve `020AH` (`0010 0000 1010`) olduğundan yalnız A1 değişir; `C/D'` pinine A1 bağlanmıştır. Adres 8 bitten uzun olduğu için çözümleme 8 bitlik bir dekoderle yapılamaz.

Örnek devrede (ekrandan, 00:50:00) `AD[0..7]` veri yoluna, A1 `C/D'`'ye, `WR'`/`RD'` mikroişlemcinin aynı adlı sinyallerine, `CS8251` sinyali `CS'`'ye bağlıdır. `RESET` ve `CTS'` toprağa çekilmiştir. Aynı saat kaynağı hem `TxC'` hem `RxC'`'ye bağlıdır. `TxD` sanal terminalin `RXD` girişine, terminalin `TXD` çıkışı 8251'in `RxD` girişine gider. `TxRDY`, `RxRDY` pinleri boştur, çünkü hazır olma kontrolü yazılımla yapılacaktır.

### Mod ve baud rate faktörü

Mod yazmacının en sağdaki iki biti 00 ise 8251 senkron çalışır; değilse asenkrondur ve bu iki bit baud rate faktörünü verir (1, 16, 64). Faktör, saat pinine verilen frekansın 8251 içinde hangi oranla kullanılacağını belirler; hoca bunu karşıdaki cihaz yüksek hızda çalışıyorsa saat değerini 16 ya da 64 katına çıkarma olanağı diye anlattı. <!-- BELİRSİZ: Hoca faktörü "saat değerini 16 ya da 64 katına almak" diye anlattı; 8251'de faktör baud rate = saat / faktör ilişkisini verir (aşağıdaki ders sonrası not). -->

> **Ders sonrası not:** Hoca faktörü saat frekansını 16 ya da 64 ile çarpmak diye anlattı. 8251 veri sayfasına göre büyük olasılıkla tersidir: asenkron modda baud rate, `TxC'`/`RxC'` saat frekansının faktöre bölünmesiyle elde edilir (örneğin faktör 16'da 9600 baud için 153,6 kHz saat gerekir). Faktör 1 seçildiğinde saat frekansı doğrudan baud rate olur; derste kullanılan 9,6 kHz saat ve 9600 baud eşleşmesi bununla tutarlıdır.

Stop biti sayısı için 1, 1,5 ve 2 seçenekleri vardır. Hoca 1,5 stop bitini, alıcının stop bitini verinin içindeki ardışık 1'lerden ayırt edebilmesi için farklı uzunlukta bir işaret olarak açıkladı.

### Proteus örneği: alınan karakterin bir sonrakini yazma

Soru, örnek kodun adım adım çözümünden çıkarıldı: sanal terminalden girilen karakteri al, alfabede bir sonrakini terminale yaz; adres `0208H` ile ardışık çifti, 9600 baud, 8 veri biti, 1 stop biti, parity yok. İlk ayarlama (ekrandan, 01:20:00 ve 01:25:00):

```asm
        MOV DX, 020Ah
        MOV AL, 01001101B   ; mod: 1 stop, parity yok, 8 bit, faktör 1
        OUT DX, AL
        MOV AL, 40H         ; komut: dahili reset (D6=1)
        OUT DX. AL          ; slaytta nokta ile yazılmış
```

Ardından mod aynı değerle yeniden yazılır ve komut yazılır. Hocanın anlatımına göre komutta gönderme (D0) ve alma (D2) izinleri açılmış, hata bayrağı sıfırlama biti (D4) de 1 yapılmıştır. <!-- BELİRSİZ: Komut baytının ve durum yoklama satırlarının (yaklaşık 31-46. satırlar) tam metni karelerde görünmüyor; anlatıma göre komut büyük olasılıkla 00010101B (15H) olabilir. --> Sonra `020AH`'den durum okunur ve `RxRDY` (D1) 1 olana kadar döngüde kalınır. Karakter gelince veri okunur (ekrandan, 01:30:00):

```asm
        MOV DX, 0208H
        IN  AL, DX
        SHR AL, 1
        INC AL
        MOV BL, AL
        MOV DX, 020AH
```

`INC AL` sorunun istediği "bir sonraki karakter" işlemidir. `AL` `BL`'ye saklanır, durum bu kez `TxRDY` (D0) için yoklanır, sonra `BL` `AL`'ye geri alınıp `0208H`'e `OUT` ile terminale yazılır. Derste 'A' girilince 'B', 'U' girilince 'V', 'B' girilince 'C' geldi.

> **Ders sonrası not:** Hoca `SHR AL,1` gereğini stop bitinin veriye eklenip veriyi 9 bite çıkarmasıyla açıkladı. 8251 stop bitini veri yazmacına koymaz; bu kaydırma büyük olasılıkla Proteus modelinin ya da ayarlarının bir özelliğidir. Hoca da bunun Proteus'a özgü bir hata olabileceğini söyledi.

### Proteus örneği: sürekli gönderme

İkinci örnekte aynı ilk ayarlama yapılır, durum `AND AL,01H` ile `TxRDY` için yoklanır ve `AL`'deki `41H` veri adresine yazılır. Kod döngüde olduğu için terminale sürekli 'A' basılır (ekrandan, 01:40:00). Değer `4BH` yapılınca 'K' basılır. Logic analyzer ile `TxRDY` pini ve veri hattı izlendiğinde verinin ancak `TxRDY` aktif olduktan sonra gönderildiği görülür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
