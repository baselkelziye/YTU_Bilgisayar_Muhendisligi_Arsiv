# Ders 6 Çalışma Özeti: 8255 Mod 1 Proteus Örneği, Seri İletişim Temelleri ve 8251 USART'a Giriş

## Genel Konular

- 8255 Mod 1 tekrarı: kontrol sözcüğü ve Port C pinleri
  - Mod seçme (mode selection) sözcüğünde D7 = 1 olur. D6-D5 Port A'nın modunu, D4 Port A'nın yönünü (1 = giriş, 0 = çıkış), D2 Port B'nin modunu, D1 Port B'nin yönünü belirler. D3 Port C'nin üst yarısını, D0 alt yarısını yönlendirir.
  - Mod 1'de handshake sinyalleri Port C pinlerini kullanır. Port A giriş olduğunda serbest kalan pinler PC6 ve PC7'dir, Port A çıkış olduğunda PC4 ve PC5'tir. Port B'nin handshake sinyalleri PC0, PC1 ve PC2'yi kullanır (ekrandan, 00:10:00).
  - Port A girişte STB̅A (PC4), IBFA (PC5), INTRA (PC3) kullanılır. Port A çıkışta ACK̅A (PC6), OBF̅A (PC7), INTRA (PC3) kullanılır. Port B girişte STB̅B (PC2), IBFB (PC1), çıkışta ACK̅B (PC2), OBF̅B (PC1) ve iki durumda da INTRB (PC0) kullanılır.
- INTE A ve INTE B: kesme izin bayrakları
  - Mod 1'de kesme isteği (INTR) oluşması için iki koşul gerekir: ilgili portun kesme izni (INTE) açılmış olmalı ve STB/IBF ya da OBF/ACK arasındaki handshake doğru tamamlanmış olmalıdır.
  - INTE bayrakları Port C'nin bir pinine BSR (bit set/reset) komutu gönderilerek kurulur: Port A giriş için PC4, Port A çıkış için PC6, Port B için (giriş ya da çıkış) PC2 (ekrandan, 00:15:00).
  - BSR sözcüğünde D7 = 0, D6-D4 önemsiz, D3-D1 pin numarası, D0 = 1 ise set, 0 ise reset (ekrandan, 00:05:00).
- Proteus Mod 1 örneği: tuş takımından okunan veriyi 7 parçalı göstergeye yazmak
  - Port A'ya bir tuş takımı kodlayıcısı (MM74C922), Port B'ye 7 parçalı gösterge bağlı. Port A Mod 1 giriş, Port B Mod 1 çıkış.
  - Adres çözme: 74154 kod çözücüsünün A-D girişlerine A9-A12 bağlı, etkinleştirme girişleri A13-A15'in NOR'u ve M/IO̅ sinyaliyle sürülüyor; 8255'in CS̅ ucu IO1 çıkışına bağlı. 8255'in A0/A1 uçlarına adres yolunun A1/A2 hatları bağlı. Böylece Port A = 200h, Port B = 202h, Port C = 204h, kontrol = 206h olur (ekrandan, 00:20:00).
  - Kod: 09h (PC4 set, INTE A), 05h (PC2 set, INTE B), 0BCh (mod sözcüğü) 206h'ye yazılır. Sonra Port C'den durum sözcüğü okunup 08h ile INTRA, 01h ile INTRB beklenir (ekrandan, 00:40:00).
- Seri ve paralel veri iletişimi
  - Paralel: n bitlik veri n hat üzerinden aynı anda gider; hızlıdır, kısa mesafe içindir, maliyetlidir. Seri: veri bit bit gider; ucuzdur, yavaştır, uzun mesafeye uygundur (ekrandan, 00:45:00).
  - Seri iletişim senkron ve asenkron olarak ikiye ayrılır.
- Asenkron iletişim
  - Veri bitler hâlinde gönderilir. Alıcı, verinin başını ve sonunu START ve STOP bitlerinden anlar. Hat boştayken lojik 1'dedir (ekrandan, 00:50:00).
- Simplex, half duplex, full duplex
  - Simplex tek yönlüdür (bilgisayardan yazıcıya). Duplex iki yönlüdür: aynı anda iki yöne gidebiliyorsa full duplex, önce bir yöne sonra öteki yöne gidiyorsa half duplex.
- Baud rate ve iletim süresi hesapları
  - Bit süresi 3.33 ms ise bit hızı 300 bit/s, 11 bitlik karakter (1 start, 8 veri, 2 stop) 36.63 ms sürer, karakter hızı 27.3 karakter/s'dir (ekrandan, 00:55:00).
- Hata denetimi: parity, checksum, CRC
  - Parity tek bitlik hataları yakalar, çift sayıda bit hatasını yakalayamaz. Checksum bir veri bloğundaki baytların toplamına dayanır. CRC polinom bölmesine dayanır (ekrandan, 01:00:00).
- Yazılımsal seri iletişim
  - Gönderme: start biti, veri bitlerinin döndürme (rotate) ve sayaçla tek tek gönderilmesi, gerekirse parity, sonra stop bitleri.
  - Alma: hattı okuyup start bitini bekleme, yarım bit süresi bekleyip bitin hâlâ düşük olup olmadığını denetleme, sonra her bit süresinde bir bit okuma (ekrandan, 01:05:00).
- 8251 USART
  - USART: Universal Synchronous/Asynchronous Receiver/Transmitter (ekrandan, 01:10:00).
  - İç yapı: veri yolu (D7-D0), CS̅, C/D̅ (A0'a bağlı), RD̅, WR̅, RESET, CLK, RxD, TxD, RxRDY, TxRDY, TxE ve modem denetim uçları (DSR̅, DTR̅, CTS̅, RTS̅) (ekrandan, 01:20:00).
  - İlk ayarlama: önce mod yazmacına yazılır; senkronsa bir ya da iki senkron karakteri yazılır; sonra komut (control) yazmacına ya da veri tamponuna yazılır (ekrandan, 01:30:00).
  - Mod yazmacı: B2B1 baud çarpanı (00 = senkron mod), L2L1 veri bit sayısı (5-8), PEN parity izni, EP parity türü, S2S1 stop biti sayısı (ekrandan, 01:25:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- INTE bayrakları kurulmazsa handshake ne kadar doğru olursa olsun kesme oluşmaz
  - Programın başında BSR ile ilgili Port C pini set edilmelidir. Örnekte bu iş 09h ve 05h sözcükleriyle yapıldı.
- Port A'nın yönüne göre serbest kalan Port C pinleri değişir
  - Giriş modunda PC6-PC7, çıkış modunda PC4-PC5 kullanıcıya kalır. Hoca bu ayrıntının önemli olduğunu söyledi.
- Adres çözmede boş bırakılan hatlar
  - Örnek devrede A8, A7-A3 ve A0 hiçbir yere bağlı değil. Bu yüzden 8255'e 216h gibi başka adreslerden de ulaşılabilir. Soruda "200h adresine yerleştirin" deniyorsa bu tasarım yanlış sayılır; bütün hatlar çözülmelidir. "02XXh" gibi bir blok verildiyse serbest hatlar boş bırakılabilir.
- Kesme geldiğinde port okunur
  - Mod 1'in amacı portu sürekli okumak değil, kesme oluştuğunda okumaktır. Durum sözcüğü kesmenin geldiğini gösterir.
- Seri iletişimde hata denetimi
  - Bu ders kapsamında parity'nin teorisi bilinmelidir. Checksum ve CRC ayrıntısı ağ derslerinde görülür.

## Kısa Tekrar Notları

- 8255 mod sözcüğü D7 = 1, BSR sözcüğü D7 = 0.
- BSR: D3-D1 pin numarası, D0 set/reset. 09h = PC4 set, 05h = PC2 set.
- INTE A: giriş modunda PC4, çıkış modunda PC6. INTE B: PC2.
- Durum sözcüğünde INTRA = D3 (maske 08h), INTRB = D0 (maske 01h).
- 0BCh = 1011 1100: Port A Mod 1 giriş, PC6-PC7 giriş, Port B Mod 1 çıkış.
- Örnek devrede adresler: 200h A, 202h B, 204h C, 206h kontrol.
- Seri: ucuz, yavaş, uzun mesafe. Paralel: hızlı, pahalı, kısa mesafe.
- Asenkron: start biti (0), veri, isteğe bağlı parity, stop biti. Hat boştayken 1.
- Senkron: ortak saat darbesiyle blok blok gönderim; gönderen ve alanın paket boyu aynı olmalıdır.
- Bit hızı = 1 / bit süresi. Karakter süresi = bit sayısı × bit süresi.
- 1 MB dosya, 10 bitlik karakter, 9600 bps: yaklaşık 1092 s = 18 dk 12 s.
- Even parity: toplam 1 sayısı çift olacak şekilde parity biti eklenir; odd parity: tek.
- Parity çift bit hatasını yakalayamaz.
- 8251'de C/D̅ = 1 komut/durum, C/D̅ = 0 veri. CLK, veri bit hızının en az 30 katı olmalıdır.
- 8251 mod yazmacında B2B1 = 00 senkron mod demektir.

## Detaylı Açıklamalar

- 8255 Mod 1 tekrarı
  - Mod 1, Port A ve Port B üzerinden handshake ile veri alıp vermeyi sağlar. Veriyi okuyan taraf "aldım, yenisini gönder", gönderen taraf "hazır mısın, göndereyim mi" bilgisini Port C pinleri üzerinden alıp verir. Bu yüzden Port C'nin pinlerinin çoğu handshake sinyallerine ayrılır.
  - Port A Mod 1 giriş, Port B Mod 1 çıkış yapılırsa mod sözcüğünde D6-D5 = 01, D4 = 1, D2 = 1, D1 = 0 olur. D3 bu durumda yalnız PC6-PC7'nin yönünü belirler. Port A çıkış yapılırsa PC6-PC7 handshake'e gider, D3 PC4-PC5'i yönlendirir.
  - Mod 2'de Port A iki yönlü (bidirectional) çalışır. Kesme izinleri yine PC4 ve PC6 üzerinden kurulur.
- INTE bayraklarının BSR ile kurulması
  - Slayttaki Mod 1 şemasında INTE A ve INTE B kutuları ilgili Port C pinine bağlıdır. Port A girişte INTE A, PC4 ile; Port A çıkışta PC6 ile kurulur. INTE B her iki yönde PC2 ile kurulur (ekrandan, 00:15:00).
  - BSR sözcüğü: D7 = 0, D6-D4 önemsiz, D3-D1 pin numarası, D0 = 1 (set). PC2'yi set etmek için 0000 0101 = 05h, PC4'ü set etmek için 0000 1001 = 09h gönderilir.
  - BSR yalnız Port C pinleri için vardır, çünkü Mod 1'deki denetim Port C üzerinden yapılır.
- Proteus örneğinin adres çözümü
  - Devrede 74154 (4'ten 16'ya kod çözücü) var. A, B, C, D girişlerine A9, A10, A11, A12 bağlı. etkinleştirme girişleri A13-A15'in 7427 NOR kapısı çıkışı ve bir NOT kapısından geçen M/IO̅ sinyaliyle sürülüyor; hoca bunun giriş-çıkış erişiminde ve A15-A13 = 000 iken etkin olduğunu kontrol etti (ekrandan, 00:20:00). IO1 çıkışı 8255'in CS̅ ucuna bağlı. Bu çıkışın sıfır olması için A12-A9 = 0001 olmalıdır.
  - 8255'in A0 ve A1 uçlarına adres yolunun A1 ve A2 hatları bağlıdır. Kontrol yazmacı için ikisi 1 olur.
  - Bağlanmayan hatlar sıfır alınırsa adres 0000 0010 0000 0110 = 206h olur. Port adresleri 200h, 202h, 204h, 206h'dir.
- Örnek kod (ekrandan, 00:40:00)

```asm
START:
        mov dx, 206h
        mov al, 09h      ; BSR: PC4 set -> INTE A (Port A giris)
        out dx, al
        mov al, 05h      ; BSR: PC2 set -> INTE B
        out dx, al
        mov al, 0BCh     ; mod sozcugu: A Mod1 giris, B Mod1 cikis
        out dx, al
        mov dx, 202h
ENDLESS:
tekrar1:mov dx, 204h
        in  al, dx       ; durum sozcugu
        and al, 08h      ; INTRA
        cmp al, 00
        je  tekrar1
        mov dx, 200h
        in  al, dx       ; Port A'dan veri
        mov bl, al
tekrar: mov dx, 204h
        in  al, dx
        and al, 01h      ; INTRB
        cmp al, 00
        je  tekrar
        mov dx, 202h
        mov al, bl
        out dx, al       ; Port B'ye yaz
        JMP ENDLESS
```

  - Açıklamalar (`;` ile başlayanlar) ekranda yoktu, nota eklendi. Kod derlenmedi; parça olduğu için derleme kuralı dışındadır.
  - Durum sözcüğü 08h ile AND'lenir. INTRA = 1 ise sonuç 08h olur ve döngüden çıkılır; INTRA = 0 ise sonuç 00 olur ve `je tekrar1` ile beklenir. Ardından Port A okunur, değer BL'de saklanır. Port B'nin hazır olduğu 01h maskesiyle beklenir, sonra değer Port B'ye yazılır.
  - `mov dx, 202h` satırı (ENDLESS'tan önce) işlevsizdir. Hoca, göstergeyi başta sıfırlamak için Port B'ye 00 gönderme amacıyla yazılmış olabileceğini söyledi.
  - Simülasyonda bir tuşa basıldığında göstergede tuşun sıra numarası (indisi) görünür. Bu numarayı kodlayıcı entegre üretir; örneğin amacı handshake mantığını göstermektir.
- Seri iletişim
  - Seri iletişimde bitler MSB önce ya da LSB önce sıralanabilir. Gönderen ve alan aynı sırayı kullanmalıdır.
  - Senkron iletişim: gönderen ve alan ortak bir saat darbesiyle çalışır. Flip-flop'lardaki saat darbesine benzer. Blok blok veri gönderilebilir, veri kaybı az olur, ama pahalıdır. Paket boyları iki tarafta aynı olmalıdır; gönderen 8 bit, alan 4 bit işlerse tamponda birikme olur.
  - Asenkron iletişim: dışarıdan saat yoktur. Verinin başına start, sonuna stop biti eklenir. Paket boyu büyür ve hata denetimi zorlaşır, ama sabit paket boyu zorunluluğu yoktur.
  - Slayttaki örnek çerçeve: start biti, 1101 1110 veri bitleri, iki stop biti (ekrandan, 00:50:00). <!-- BELİRSİZ: Hoca slayttaki veri bitlerini sayarken bir bitin eksik çizildiğini söyledi; slaytta 8 veri biti görünüyor. -->
- Baud rate
  - Saniyede iletilen bit sayısıdır (bps). Hoca bunu bit konumunun saniyede kaç kez değiştiği diye de anlattı. 1200 bps'de bir bit 1/1200 s ≈ 0.83 ms sürer.
  - Bit süresi 3.33 ms: $1/3.33\,\text{ms} = 300$ bit/s. Karakter 1 + 8 + 2 = 11 bit: $11 \times 3.33 = 36.63$ ms; karakter hızı $1/36.63\,\text{ms} \approx 27.3$ karakter/s (ekrandan, 00:55:00).
  - 1 MB dosya, karakter başına 1 start + 7 veri + 1 parity + 1 stop = 10 bit: $1048576 \times 10 / 9600 \approx 1092$ s = 18 dk 12 s. 28800 bps'de $364$ s = 6 dk 4 s (ekrandan, 00:55:00).
- Parity
  - Even parity'de parity biti, paketteki toplam 1 sayısını çift yapar. 1110 verisinde üç tane 1 olduğu için parity biti 1 olur. Odd parity'de toplam tek olmalıdır, aynı veri için parity biti 0 olur (ekrandan, 01:00:00).
  - Alıcı 1010 1 alırsa (veri iki tane 1, parity 1) hatayı yakalar. 1000 1 alırsa (iki bit değişmiş) toplam yine çift olduğu için hatayı yakalayamaz.
- Checksum ve CRC
  - Checksum: veri bloğundaki baytlar eldesiz toplanır, toplamın ikiye tümleyeni gönderilir. Alıcı tümleyenle toplayınca sıfır bulmalıdır (ekrandan, 01:00:00).
  - CRC: veri bir polinom olarak sabit bir polinoma bölünür, kalan denetim bitleri olarak gönderilir.
- Yazılımsal alma akışı (ekrandan, 01:05:00)
  - Port okunur, start biti yoksa yeniden okunur. Start biti varsa yarım bit süresi beklenir. Bit hâlâ düşükse gürültü değildir; değilse başa dönülür.
  - Bit sayacı kurulur, saklama yazmacı temizlenir. Her bit süresinde port okunur, bit saklanır, sayaç azaltılır. Son bitte gerekirse parity denetlenir ve iki stop biti beklenir.
- 8251 USART
  - 8251 de 8255 gibi bir adres uzayına yerleşir; CS̅ adres çözücüden gelir. C/D̅ ucu A0'a bağlıdır: 1 ise komut/durum, 0 ise veri seçilir.
  - CS̅ = 1 iken entegre yüksek empedanstadır. RD̅ ve WR̅ ikisi de 1 ise işlem yoktur.
  - CLK, iç zamanlamayı sağlar ve veri bit hızının en az 30 katı olmalıdır (ekrandan, 01:20:00).
  - İlk ayarlama akışı: reset, mod yazmacına yazma; asenkron değilse senkron karakteri 1 (gerekirse 2) yazılır. Sonra A0 = 1 ise komut yazmacına (reset komutu verildiyse başa dönülür), A0 = 0 ise veri tamponuna yazılır (ekrandan, 01:30:00).
  - Asenkron mod yazmacı (ekrandan, 01:25:00):

| Bitler | Alan | Değerler |
| --- | --- | --- |
| D1-D0 (B2B1) | Baud çarpanı | 00 senkron, 01 ×1, 10 ×16, 11 ×64 |
| D3-D2 (L2L1) | Veri bit sayısı | 00 = 5, 01 = 6, 10 = 7, 11 = 8 |
| D4 (PEN) | Parity izni | 0 yok, 1 var |
| D5 (EP) | Parity türü | 0 tek, 1 çift |
| D7-D6 (S2S1) | Stop biti | 00 geçersiz, 01 = 1, 10 = 1.5, 11 = 2 |

  - Senkron modda D7 SCS (0 = iki, 1 = bir senkron karakteri) ve D6 ESD (SYNDET çıkış/giriş) olur; D1-D0 = 00'dır.
  - Komut yazmacında hoca yalnız alıcıyı (RxE) ve vericiyi (TxEN) etkinleştiren bitleri ve reset bitini önemli saydı. Durum yazmacında hazır (ready) bitleri denetlenir. <!-- BELİRSİZ: Komut ve durum yazmacı slaytları karelerde yok; bit konumları doğrulanamadı. -->
- Ders sonrası notlar
  - Hoca kod üzerinden geçerken 09h'nin PC6'yı set ettiğini söyledi; 09h = 0000 1001, D3-D1 = 100 olduğundan PC4'ü set eder. Port A giriş modunda INTE A zaten PC4 ile kurulur (hoca bunu tekrarda doğru söylemişti).
  - Hoca durum sorusunu cevaplarken INTRA'nın WR̅ ile sıfırlandığını söyledi. 8255 Mod 1'de büyük olasılıkla giriş portunun INTR'ı RD̅ ile, çıkış portunun INTR'ı WR̅ ile sıfırlanır.
  - Hoca asenkron çerçevede stop bitlerinin sıfır olduğunu söyledi; asenkron iletişimde stop bitleri lojik 1'dir, start biti lojik 0'dır; slayttaki dalga şeklinde de stop bitleri yüksek seviyede çizilmiştir (ekrandan, 00:50:00).
  - Hoca 8251'de C/D̅ = 1 iken okumada kontrol sözcüğünün okunduğunu söyledi; bu durumda büyük olasılıkla durum (status) yazmacı okunur, komut yazmacı yalnız yazılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
