# Ders 7 Çalışma Özeti

## Genel Konular

- Seri ve paralel veri iletişimi
  - Seri iletişimde veri tek bir hat üzerinden bit bit (stream) gönderilir. Daha az kablo ve donanım gerektirdiği için ucuzdur, ama daha yavaştır.
  - Paralel iletişimde bir paketin bütün bitleri (örneğin 8 bit) aynı anda ayrı hatlardan gönderilir. Daha hızlıdır, ama pahalıdır, hatlar arası elektriksel etkileşim ve gürültü sorunu vardır; genelde kısa mesafeler için kullanılır (ekrandan, 00:15:00).
  - Güncel örnek: sabit diskler eskiden paralel IDE kablolarıyla bağlanırdı, bugün seri SATA kullanılır.
- Senkron ve asenkron seri iletişim
  - Senkron iletişimde alıcı ve verici ortak bir saat (clock) hattıyla tetiklenir. Veri bloklar halinde gönderilebilir, ek yük azdır, daha verimlidir, ama ek saat hattı gerektirdiği için pahalıdır (ekrandan, 00:20:00). Senkron çerçeve örnekleri olarak BISYNC ve SDLC çerçeveleri slaytta gösterildi (ekrandan, 00:25:00).
  - Asenkron iletişimde ortak saat yoktur. Her bayt start ve stop bitleriyle çerçevelenir. Hat boştayken lojik 1'dir; 0'a düşen ilk bit start bitidir (ekrandan, 00:30:00).
  - Veri LSB'den başlayarak gönderilir. Stop biti 1, 1,5 ya da 2 bit uzunluğunda olabilir.
- Baud rate ve veri hızı
  - Baud rate, saniyede gönderilen bit sayısıdır; start, stop ve parity bitleri de bu sayıya dahildir.
  - Bir bitin süresi $1/\text{baud}$'dur. 9600 baud için bit süresi yaklaşık $104\ \mu s$'dir.
  - Veri iletim hızı (data transmission rate) yalnız veri bitlerini sayar; denetim bitleri çıkarılınca kalan hızdır.
- Simplex, half duplex ve full duplex (ekrandan, 00:35:00)
  - Simplex: tek yönlü iletim (karasal TV ve radyo yayını).
  - Half duplex: iki yönlü, ama bir anda yalnız bir yön (telsiz).
  - Full duplex: aynı anda iki yönlü (cep telefonu).
- Hata denetimi (ekrandan, 00:50:00)
  - Parity: çift (even) ya da tek (odd) parity ile veri içindeki 1'lerin sayısı denetlenir. Yalnız hatanın varlığını tespit eder; yerini bulmaz, düzeltmez.
  - Checksum: bayt toplamı ve ikiye tümleme ile toplam sıfır olmalıdır.
  - CRC: veri bir polinomla bölünür, kalan denetim bitleri olarak gönderilir.
- Yazılımsal seri iletişim (ekrandan, 00:55:00)
  - Tek bir port bitinden (bit 0) start, 8 veri ve stop biti `RCL`, `RCR`, `CLC`, `STC` ve `LOOP` ile sırayla gönderilir; her bitten sonra baud hızına uygun bir `DELAY` çağrılır.
- 8251 USART
  - Evrensel senkron/asenkron alıcı-verici entegresidir; 8255 gibi 8086'nın adres uzayına yerleştirilir. Derste yalnız asenkron kullanım işlendi.
  - Tek adres ucu C/D̅ olduğu için 2 baytlık adres alanı kaplar: C/D̅ = 1 kontrol/durum, C/D̅ = 0 veri.
  - Önemli bacaklar: CS̅, RD̅, WR̅, C/D̅, D7-D0, TxD, RxD, TxRDY, RxRDY, RESET, CLK, RxC̅, TxC̅ (ekrandan, 01:15:00).
  - İç yazmaçlar: mod yazmacı, senkron karakter 1 ve 2, kontrol yazmacı, durum yazmacı, veri giriş/çıkış tamponları.
- 8251'in ilk ayarlanması ve Proteus örneği
  - Sıra: mod yazmacı (asenkron), kontrol yazmacı ile iç reset (IR), mod yazmacı yeniden, kontrol yazmacı ile Tx/Rx etkinleştirme ve hata bitlerini silme (ekrandan, 01:30:00 ve 01:50:00).
  - Proteus örneğinde 8251 20AH (kontrol/durum) ve 208H (veri) adreslerindedir. Program durum yazmacının TxRDY bitini yoklar, hazırsa 41H ('A') karakterini gönderir ve sanal terminalde sürekli "A" yazılır (ekrandan, 01:55:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Asenkron iletişimde start bitinin yakalanması
  - Start biti bir bit süresi boyunca 0'da tutulmazsa alıcı paketin başladığını anlayamaz. Bu yüzden yazılımsal gönderimde her bitten sonra `DELAY` gerekir. Aksi halde paketler birbirine karışır (framing error).
- Baud rate bütün paketi sayar
  - 9600 baud dendiğinde yalnız 8 veri biti değil, start, stop ve parity bitleri de sayılır.
- Parity yalnız tespit içindir
  - Parity biti hatanın var olup olmadığını söyler, hatanın yerini bulmaz ve düzeltmez.
- 8251'de yazılımsal reset zorunludur
  - Önceki durumdan kalan hata bitlerinin temizlenmesi için önce asenkron mod seçilir, sonra kontrol yazmacına IR biti 1 yazılır, sonra mod yeniden seçilir. Bu akış atlanamaz; doğrudan kontrol yazmacına gidilemez.
- TxRDY ve RxRDY bacakları/bitleri
  - Yeni veri gönderilebilir ya da yeni veri okunabilir bilgisini verir. Durum yazmacından sık sık yoklanır.
- Alıcı ve verici aynı baud hızında olmalı
  - Proteus örneğinde saat 9600 Hz ve baud faktörü 1 seçildi, terminal de 9600 baud'a ayarlandı. Faktör uyuşmazsa veri bozuk gider.
- Bit anlamlarını ezberlemeye gerek yok
  - Mod ve kontrol yazmacı bitleri "arayüzler" PDF'inde vardır.

## Kısa Tekrar Notları

- Seri: ucuz, yavaş, uzun mesafe. Paralel: hızlı, pahalı, kısa mesafe.
- Senkron: ortak saat, verimli, pahalı. Asenkron: start/stop bitleri, saat yok, ucuz.
- Hat boşta 1; start biti 0; stop biti 1 (1, 1,5 ya da 2 bit).
- Bit süresi $= 1/\text{baud}$; 9600 baud → yaklaşık $104\ \mu s$; 1,5 stop biti yaklaşık $156\ \mu s$, 2 stop biti yaklaşık $208\ \mu s$.
- 1 start + 8 veri + 2 stop = 11 bit; parity eklenirse 12 bit.
- Bit süresi 3,33 ms → 300 bit/s; bir karakter $11 \times 3{,}33 = 36{,}63$ ms → 27,3 karakter/s.
- 1 MB dosya (1 start, 7 veri, 1 parity, 1 stop = 10 bit): 9600 bps'te 1092 s (18 dk 12 s), 28800 bps'te 364 s (6 dk 4 s).
- Çift parity: toplam 1 sayısını çift yapar; tek parity: tek yapar.
- Yazılımsal gönderim: `MOV CX,10`, `CLC`, `RCL AL,1`, döngüde `OUT`, `CALL DELAY`, `RCR AL,1`, `STC`, `LOOP`.
- 8251: C/D̅ = 1 ve WR̅ → mod/kontrol yazmacı; C/D̅ = 1 ve RD̅ → durum yazmacı; C/D̅ = 0 ve WR̅ → veri gönder; C/D̅ = 0 ve RD̅ → veri oku.
- Mod yazmacı `01001101B`: 1 stop, parity yok, 8 bit, asenkron faktör 1.
- Kontrol yazmacı `40H`: IR (iç reset). `00010001B`: ER (hata bitlerini sil) + TxEN.
- Durum yazmacı bit 0 = TxRDY: `IN AL,DX`, `AND AL,01H`, `JZ TEKRAR`.

## Detaylı Açıklamalar

- **Seri ve paralel iletişim.** Seri iletişimde 8 bitlik bir veri en az 8 saat çevriminde, bit bit gönderilir. Paralel iletişimde aynı 8 bit tek çevrimde gider, ama 8 ayrı veri hattı tasarlamak, hatlar arası etkileşimi ve gürültüyü yönetmek gerekir. Uzun mesafede 8 hattı aynı anda doğru sürmek zorlaştığı ve kablo maliyeti arttığı için seri iletişim yaygınlaşmıştır. Eski IDE (paralel) disk kablolarının yerini SATA'nın (seri) alması buna örnektir.

- **Senkron iletişim.** Alıcı ve verici aynı saat darbesiyle tetiklenir. Slayttaki şemada iki sistem arasında veri gönderme, veri alma, saat (clk) ve ortak toprak (signal common) hatları vardır (ekrandan, 00:25:00). Ortak saat sayesinde her baytın başına ve sonuna ayrıca bit koymak gerekmez; blok halinde veri gönderilebilir. Dezavantajı fazladan saat hattının maliyetidir. Slaytta senkron çerçevelere örnek olarak BISYNC (SYN, SYN, STX, veri alanı, ETX, BCC, PAD) ve SDLC (01111110 başlangıç bayrağı, 8 bit adres, 8 bit kontrol, bilgi alanı, 16 bit çerçeve denetimi, 01111110 bitiş bayrağı) gösterildi; hoca bunlara ayrıntılı girmedi.

- **Asenkron iletişim.** Ortak saat olmadığından her paketin başı ve sonu veri akışının içine gömülür. Hat boştayken (idle) lojik 1'dir. Verici hattı 0'a çekerek start bitini gönderir; alıcı bunu görünce paketin geldiğini anlar. Ardından veri bitleri LSB'den başlayarak gelir; slayttaki örnekte veri bitleri sırasıyla 1, 1, 0, 1, 1, 1, 1, 0'dır. Paket iki stop bitiyle (lojik 1) biter (ekrandan, 00:30:00). Stop biti 1, 1,5 ya da 2 bit olarak tanımlanabilir. Asenkron iletimin dezavantajı, 8 bitlik veri için hattın 10, 11 ya da 12 bit boyunca meşgul edilmesidir.

- **Baud rate.** Saniyede gönderilen bit sayısıdır ve start, stop, parity dahil bütün paket bitlerini kapsar. Bir bitin süresi $1/9600 \approx 104\ \mu s$'dir. Start biti en az bu süre boyunca 0'da kalmalıdır; alıcı bunu yakalayamazsa paketlerin sınırı kayar ve framing (çerçeve) hatası oluşur. Veri iletim hızı ise yalnız veri bitlerinin taşınma hızıdır.

> **Ders sonrası not:** Hoca ve slayttaki el yazısı bit süresini "104 milisaniye" olarak verdi; doğrusu $1/9600\ \text{s} \approx 104{,}2\ \mu s$ (mikrosaniye). Aynı şekilde 1,5 ve 2 stop biti için söylenen 156 ve 208 değerleri de milisaniye değil mikrosaniyedir.

- **Örnek hesaplar** (ekrandan, 00:40:00). Bit süresi 3,33 ms ise bit hızı $1/3{,}33\ \text{ms} \approx 300$ bit/s'dir. 1 start, 8 veri, 2 stop bitiyle bir karakter 11 bittir ve $11 \times 3{,}33 = 36{,}63$ ms sürer; karakter hızı $1/36{,}63\ \text{ms} \approx 27{,}3$ karakter/s'dir. Modemler 9600, 14400, 28800 ya da 56K bps hızında çalışır. 1 MB'lık (1048576 bayt) dosya 1 start, 7 veri, 1 parity, 1 stop bitiyle (10 bit/karakter) gönderilirse 9600 bps'te $1048576 \times 10 / 9600 \approx 1092$ s (18 dk 12 s), 28800 bps'te yaklaşık 364 s (6 dk 4 s) sürer. 10 ile çarpılmasının nedeni her 7 bitlik verinin yanına 3 denetim bitinin eklenmesidir.

- **Simplex/duplex.** Simplex'te verici hiçbir zaman alıcı olmaz (karasal TV/radyo yayını). Half duplex'te iki yönlü iletim vardır ama aynı anda tek yön çalışır (telsiz: düğmeye basınca konuşulur, bırakınca dinlenir). Full duplex'te aynı anda gönderim ve alım yapılır (cep telefonu).

- **Parity.** Çift parity anlaşmasında verici, veri içindeki 1'lerin sayısını parity biti ile çift yapar. Örnekteki veride 6 tane 1 olduğu için çift parity biti 0, tek parity biti 1 olur. Alıcı, parity bitine göre beklenen 1 sayısını veriyle karşılaştırır; uyuşmazsa veriyi hatalı kabul eder. Slayta göre checksum blok veri için kullanılır (baytların eldesiz toplamı ve ikiye tümleyeni; toplam sıfır olmalı), CRC ise veri akışını sabit bir polinoma bölüp kalanı denetim bitleri olarak gönderir (ekrandan, 00:50:00).

- **Yazılımsal seri gönderim** (ekrandan, 00:55:00 ve 01:00:00). Gönderilecek karakter AL'dedir; seri veri `DPORT` (00H) portunun bit 0'ından çıkar:

```asm
        EXTRN   DELAY:NEAR
DPORT   EQU     00H
CODE    SEGMENT
        ASSUME  CS:CODE
FIG10_3 PROC    NEAR
        MOV     CX,10       ;10 bits/char
        CLC                 ;Start bit
        RCL     AL,1        ;Move to position 0
TRANS:  OUT     DPORT,AL    ;Transmit bit
        CALL    DELAY       ;Wait
        RCR     AL,1        ;Next bit
        STC                 ;Stop bit
        LOOP    TRANS       ;Do 10 times
        RET
FIG10_3 ENDP
CODE    ENDS
        END
```

  - `CLC` ile elde (CF) 0 yapılır; `RCL AL,1` bu 0'ı AL'nin bit 0'ına, AL'nin bit 7'sini de CF'ye taşır. İlk `OUT` start bitini (0) gönderir.
  - `RCR AL,1` AL'yi eski haline getirir; `STC` ile CF = 1 yapılır. Sonraki her `RCR` sağdan bir veri bitini bit 0'a getirir, soldan da CF'deki 1'i içeri alır.
  - 10 tekrarda start biti, 8 veri biti ve 1 stop biti (1) gönderilmiş olur.
  - Alma tarafında port okunur, 0 (start) görülünce bir süre beklenir, hâlâ 0 ise bitler sayaçla tek tek okunur ve stop bitiyle bitirilir.

- **8251'in bacakları ve yazmaçlara erişim** (ekrandan, 01:15:00 ve 01:25:00). CS̅ = 1 iken entegre çalışmaz; CS̅ = 0 iken RD̅ ve WR̅ ikisi de 1 ise de işlem yapılmaz. C/D̅ ucu genelde bir adres bitine bağlanır. RxC̅ ve TxC̅ alma ve gönderme saatleridir; baud hızı bunlardan ve mod yazmacındaki faktörden belirlenir. CLK entegrenin iç zamanlaması içindir; slayta göre bu frekans veri bit hızının en az 30 katı olmalıdır. TxRDY ve RxRDY hem fiziksel bacak (kesme isteği olarak kullanılabilir) hem de durum yazmacı bitidir. Modem kontrol bacakları (DSR̅, DTR̅, CTS̅, RTS̅) derste işlenmedi.

- **İlk ayarlama akışı** (ekrandan, 01:30:00). Reset sonrası ilk yazılan bayt mod yazmacına gider. Asenkron seçildiyse senkron karakter yazmaçları atlanır. Sonra C/D̅ hâlâ 1 ise yazılan bayt kontrol yazmacına gider; içinde reset biti varsa akış başa döner ve mod yazmacı yeniden yazılır. C/D̅ = 0 olduğunda yazılan bayt veri çıkış tamponuna gider.

- **Mod yazmacı (asenkron).** En düşük iki bit baud faktörüdür: 00 senkron, 01 asenkron ×1, 10 asenkron ×16, 11 asenkron ×64. Sonraki iki bit karakter uzunluğudur: 00 → 5, 01 → 6, 10 → 7, 11 → 8 bit. Sonraki iki bit parity etkinleştirme ve parity türüdür. En üstteki iki bit stop bit sayısıdır: 01 → 1, 10 → 1,5, 11 → 2 stop biti. <!-- BELİRSİZ: Mod yazmacı bit düzeni slaytının karesi yok; bit anlamları altyazıdan ve koddaki açıklamalardan alındı. -->

> **Ders sonrası not:** Hoca stop bit alanında 00 için "hiç stop biti yok" dedi; 8251 veri sayfasında bu değer büyük olasılıkla geçersiz (tanımsız) olarak verilir.

- **Kontrol yazmacı** (ekrandan, 01:35:00). Bitler soldan sağa: EH (hunt modu), IR (iç reset), RTS, ER (durumdaki üç hata bitini sil), SBRK (break gönder), RxE (alıcı etkin), DTR, TxEN (verici etkin). Bütün işlemler bit 1 yapılınca gerçekleşir. Derste önemli olanlar IR, ER, RxE ve TxEN'dir.

- **Durum yazmacı.** Bit 0 TxRDY'dir. Parity error, overrun error ve framing error bitleri de buradadır; bu hata bitleri kontrol yazmacıyla silinmezse kalır.

- **Proteus örneği** (ekrandan, 01:40:00 - 01:55:00). Adres çözümlemede 4'e 16 kod çözücü (74HC154) kullanılır; 8251'in C/D̅ ucu A1'e bağlıdır. Bu yüzden 20AH (A1 = 1) kontrol/durum, 208H (A1 = 0) veri adresidir. RxC̅ ve TxC̅ 9600 Hz saate bağlıdır; TxD ve RxD sanal terminale gider. Program:

```asm
        MOV DX, 020Ah
        MOV AL, 01001101B   ; mod yazmacı: 1 stop, parity yok, 8 bit, faktör 1
        OUT DX, AL
        MOV AL, 40H         ; kontrol yazmacı: IR (iç reset)
        OUT DX, AL
        MOV AL, 01001101B   ; mod yazmacı yeniden
        OUT DX, AL
        MOV AL, 00010001B   ; kontrol yazmacı: ER + TxEN
        OUT DX, AL
        ...
        MOV DX, 020AH
TEKRAR:
        IN  AL, DX          ; durum yazmacı
        AND AL, 01H         ; TxRDY?
        JZ  TEKRAR
        MOV DX, 0208H
        MOV AL, 41H         ; 'A'
        OUT DX, AL
        JMP ENDLESS
```

  <!-- BELİRSİZ: 38-41. satırlar karelerde görünmüyor; ENDLESS etiketinin yeri büyük olasılıkla MOV DX, 020AH satırının hemen üstündedir. -->

  Sonuçta terminale sürekli "A" yazılır; her yeni karakter ancak TxRDY 1 olduğunda gönderildiği için veriler çakışmaz.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
