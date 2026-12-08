# Ders 5 Çalışma Özeti: 8255 Mod 1 ve Mod 2, BSR Örneği ve Handshake Uygulaması

## Genel Konular

- 8255'in üç çalışma modu (ekrandan, 00:15:00)
  - Mod 0: A, B ve C portlarının üçü de basit giriş/çıkış (simple I/O) olarak kullanılır. Bekleme ya da tetikleme yoktur; `IN` ile anında okunur, `OUT` ile anında yazılır.
  - Mod 1: A ve B portları için el sıkışmalı (handshake) giriş/çıkış. C portunun bitleri handshake işaretleri için kullanılır. İletişim tek yönlüdür: bir port mod 1'de ya giriş ya çıkıştır.
  - Mod 2: yalnız A portu için çift yönlü (bidirectional) veri yolu. B portu bu sırada mod 0 ya da mod 1'de kullanılabilir. Handshake işaretleri yine C portundan gelir.
- Kontrol kelimesinde mod seçimi (ekrandan, 00:25:00)
  - D7 = 1 mod seçme (mode set) kelimesi demektir; D7 = 0 ise kelime BSR (bit set/reset) kelimesidir.
  - Grup A: D6 D5 = 00 mod 0, 01 mod 1, 1X mod 2; D4 A portu (1 giriş, 0 çıkış); D3 C üst yarısı.
  - Grup B: D2 = 0 mod 0, 1 mod 1 (B portunun mod 2'si olmadığı için tek bit yeter); D1 B portu; D0 C alt yarısı.
  - Port seçimi A1 A0 ile yapılır: 00 A, 01 B, 10 C, 11 kontrol yazmacı.
- BSR modu ve örneği (ekrandan, 00:30:00)
  - Yalnız C portu için tanımlıdır. D7 = 0, D3 D2 D1 seçilen C bitinin numarası (ikilik), D0 = 1 bit set, 0 bit reset.
  - Handshake mekanizmalarında C portundaki bazı işaretleri (örneğin kesme izin bitlerini) elle 1/0 yapmak için kullanılır.
  - Örnekte 8255 80H'den başlayan çift adreslerde: A = 80H, B = 82H, C = 84H, kontrol = 86H. Kodlar ayrıntılı açıklamada.
- Mod 1 giriş/çıkış yapısı ve C portu uçları (ekrandan, 00:35:00)
  - A giriş: $\overline{STB_A}$ = PC4, $IBF_A$ = PC5, $INTR_A$ = PC3; PC6 ve PC7 serbest I/O (D3 ile yönü seçilir).
  - A çıkış: $\overline{ACK_A}$ = PC6, $\overline{OBF_A}$ = PC7, $INTR_A$ = PC3; PC4 ve PC5 serbest I/O.
  - B giriş: $\overline{STB_B}$ = PC2, $IBF_B$ = PC1, $INTR_B$ = PC0. B çıkış: $\overline{ACK_B}$ = PC2, $\overline{OBF_B}$ = PC1, $INTR_B$ = PC0. B tarafında serbest C biti kalmaz.
  - Kontrol kelimesi: A giriş mod 1 = `1 0 1 1 (1/0) x x x`, A çıkış mod 1 = `1 0 1 0 (1/0) x x x`, B giriş mod 1 = `1 x x x x 1 1 x`, B çıkış mod 1 = `1 x x x x 1 0 x`.
- Mod 1 zamanlama diyagramları (ekrandan, 00:50:00 ve 00:55:00)
  - Giriş: çevre birimi veriyi koyar, $\overline{STB}$'yi düşürür; 8255 veriyi tutar ve IBF'yi 1 yapar. $\overline{STB}$ yükselince, INTE = 1 ise INTR = 1 olur. İşlemci $\overline{RD}$ ile okur; okuma başlayınca INTR düşer, okuma bitince IBF sıfırlanır.
  - Çıkış: işlemci $\overline{WR}$ ile yazar, INTR düşer, $\overline{OBF}$ 0 olur ("veri var"). Karşı taraf $\overline{ACK}$ ile veriyi aldığını bildirince $\overline{OBF}$ 1'e döner; $\overline{ACK}$ yükselince INTR = 1 olur ve işlemci yeni veri yazabilir.
- Mod 1 durum kelimesi (status word) (ekrandan, 01:00:00)
  - C portu okunduğunda handshake işaretlerinin durumu öğrenilir. Giriş ve çıkış için bit anlamları farklıdır (tablo ayrıntılı açıklamada).
- A ve B portları arasında mod 1 handshake bağlantısı
  - A giriş, B çıkış ise $\overline{OBF_B}$ (PC1) → $\overline{STB_A}$ (PC4) ve $IBF_A$ (PC5) → $\overline{ACK_B}$ (PC2) bağlanır.
  - Yazılımda yeni veri göndermeden önce durum kelimesinden $IBF_A$ ve $\overline{OBF_B}$ bitleri kontrol edilir.
  - Benzer günlük örnek: bilgisayar ile yazıcı arasındaki strobe/acknowledge/busy iletişimi.
- Mod 2 (ekrandan, 01:05:00 ve 01:10:00)
  - Strobed bidirectional bus I/O; yalnız Grup A destekler; 1 adet 8 bit çift yönlü port (A) ve 5 handshake kontrol işareti vardır.
  - Kontrol kelimesinde D6 D5 = 1X; D4 ve D3 anlamsızdır, çünkü A hem giriş hem çıkıştır ve PC3–PC7 handshake için kullanılır. B portu D2, D1 ile mod 0 ya da mod 1 olarak ayarlanır.
  - INTE 1 PC6'nın, INTE 2 PC4'ün bit set/reset işlemiyle denetlenir.
- Proteus örneği: tuş takımı ve yedi parçalı gösterge (ekrandan, 01:15:00 ve 01:20:00)
  - Tuş takımı kodlayıcısının (MM74C922) çıkışı A portundan okunur, basılan tuşun indisi B portundan yedi parçalı göstergeye yazılır; ikisi mod 1 handshake ile çalışır.
  - Adres çözümü: 8255'in seçimi 74154 kod çözücünün IO1 çıkışından gelir (A9 = 1, A10–A15 = 0), A1 ve A2 8255'in A0 ve A1 uçlarına bağlıdır. Port adresleri: A = 200H, B = 202H, C = 204H, kontrol = 206H.

## Hocanın Özellikle Vurguladığı Kısımlar

- Mod 1'de C portunun hangi bitlerinin serbest kaldığı A portunun yönüne bağlıdır
  - A giriş ise yalnız PC6 ve PC7, A çıkış ise yalnız PC4 ve PC5 genel amaçlı kullanılabilir.
  - Örneğin A giriş iken PC4'e buton bağlanırsa butona basmak sahte bir $\overline{STB_A}$ üretir ve handshake bozulur. Hoca bunun sık yapılan bir hata olduğunu söyledi.
- Mod 1 ile mod 2 arasındaki fark teoride bilinmeli
  - Mod 1'de bir port tek yönlüdür; aynı port önce okuyup sonra yazmak için yön değiştiremez. Bunu yalnız mod 2 sağlar ve yalnız A portu için.
- Kontrol kelimesi mantığı bütün dersin temelidir
  - İleride işlenecek kesme, ADC ve DAC entegrelerinin hepsi de bir kontrol kelimesiyle programlanır.
- Kesme oluşması için üç koşul birlikte sağlanmalı
  - Giriş tarafında $\overline{STB}$ yükselmiş, IBF = 1 ve INTE = 1 olmalıdır; INTE bitleri BSR ile set edilir.
- Diyagramlar ezberlenmez, yorumlanır
  - Bloklar ve zamanlama diyagramları ders sunumunda vardır; amaç bunlara bakıp doğru tasarım yapabilmektir.
- Adres çözümlemesi dikkat ister
  - Hoca örnekte kod çözücünün çıkışını bir an IO0 sanıp yanlış okudu, sonra düzeltti ve öğrencilerin bu konuda dikkatli olmasını istedi.

## Kısa Tekrar Notları

- Mod 0: bekleme yok. Mod 1: tek yönlü handshake, A ve B için. Mod 2: çift yönlü, yalnız A.
- D7 = 1 mod seçimi, D7 = 0 BSR. BSR yalnız C portu içindir.
- Mod seçimi: Grup A için D6 D5 (00, 01, 1X), Grup B için D2 (0, 1).
- BSR kelimesi: `0 x x x b2 b1 b0 S/R`. 00000101B → PC2 = 1; 0xxx1101 → PC6 = 1; 0xxx1100 → PC6 = 0.
- PC6'yı 2 gecikme 1, 1 gecikme 0 tutan döngü %66 (2/3) görev oranlı kare dalga üretir.
- Mod 1 A giriş: STB = PC4, IBF = PC5, INTR = PC3, serbest PC6, PC7.
- Mod 1 A çıkış: ACK = PC6, OBF = PC7, INTR = PC3, serbest PC4, PC5.
- Mod 1 B: STB/ACK = PC2, IBF/OBF = PC1, INTR = PC0.
- STB: "veri gönderdim"; IBF: "aldım, tampon dolu"; OBF: "veri yola kondu"; ACK: "aldım".
- Mod 2: D6 D5 = 1X, PC3–PC7 handshake, INTE 1 = PC6, INTE 2 = PC4.
- Proteus örneğinde 8255 adresleri 200H, 202H, 204H, 206H.

## Detaylı Açıklamalar

- **Mod 0'dan mod 1'e geçiş fikri.** Mod 0'da kod "oku" dediği anda port okunur, "yaz" dediği anda yazılır; işlemci karşı tarafın hazır olup olmadığını bilmez. Sürekli okumak için döngüde port yoklanır. Mod 1'de 8255, veri geldiğinde ya da yazılan veri alındığında bir kesme (INTR) üretir; işlemci yalnız gerektiğinde okur ya da yazar. İki 8255 ya da 8255 ile başka bir entegre arasında eşzamanlı (senkron) çalışma isteniyorsa handshake gerekir. Bu sırada C portu genel bir I/O portu gibi değil, iletişim işaretlerinin portu olarak kullanılır.

- **BSR örneği (ekrandan, 00:30:00).** 8255 80H'den başlayan çift adreslerdedir, kontrol yazmacı 86H'dir.

  ```asm
  MOV AL, 00000101B   ; BSR: PC2 = 1
  OUT 86H, AL

  AGAIN: MOV AL, 0xxx1101   ; PC6 = 1
         OUT 86H, AL
         CALL Delay
         CALL Delay
         MOV AL, 0xxx1100   ; PC6 = 0
         OUT 86H, AL
         CALL Delay
         JMP AGAIN
  ```

  İlk kelimede D7 = 0 (BSR), D3 D2 D1 = 010 (PC2), D0 = 1 (set); değer 05H'dir. Döngüde D3 D2 D1 = 110 (PC6) seçilir. PC6 iki gecikme boyunca 1, bir gecikme boyunca 0 kalır; böylece periyodun 2/3'ü yüksek olan, yani yaklaşık %66 görev oranlı bir kare dalga oluşur. Slayttaki `x` bitleri önemsizdir.

- **Mod 1 blok diyagramı (ekrandan, 00:35:00).** Her port için INTE (kesme izni) adlı bir iç bayrak, handshake ucunun durumu ile VE kapısına girer ve çıkış INTR ucuna gider. Giriş tarafında VE kapısının girişleri INTE ve IBF'dir; çıkış tarafında INTE ve OBF'dir. Slaytta B girişi için yazılan $\overline{STB_A}$ etiketi hatalıdır, hoca bunu $\overline{STB_B}$ olarak düzeltti.

- **Giriş zamanlaması (ekrandan, 00:50:00).** Çevre birimi veriyi giriş hattına koyar ve $\overline{STB}$'yi kısa bir süre 0'a çeker. $t_{SIB}$ gecikmesiyle IBF 1 olur; bu "veri tamponda, alındı" demektir. $\overline{STB}$ yeniden 1'e çıktıktan $t_{SIT}$ sonra, IBF = 1 ve INTE = 1 ise INTR = 1 olur. İşlemci kesmeyle $\overline{RD}$'yi düşürür; $t_{RIT}$ sonra INTR 0'a iner. $\overline{RD}$ yükseldikten $t_{RIB}$ sonra IBF 0 olur ve yeni bir strobe için hazır olunur.

- **Çıkış zamanlaması (ekrandan, 00:55:00).** İşlemci $\overline{WR}$ ile veriyi yazar; INTR düşer ve $\overline{WR}$'nin yükselişinden $t_{WOB}$ sonra $\overline{OBF}$ 0 olur. Karşı taraf veriyi alınca $\overline{ACK}$'yı düşürür; $\overline{OBF}$ $t_{AOB}$ sonra 1'e döner. $\overline{ACK}$ yükseldikten $t_{AIT}$ sonra INTR 1 olur ve işlemci yeni veriyi yazabilir. Böylece karşı taraf yavaşsa veri kaybolmaz: ACK gecikirse yeni yazma da gecikir.

- **Durum kelimesi (ekrandan, 01:00:00).**

  | Bit | D7 | D6 | D5 | D4 | D3 | D2 | D1 | D0 |
  |---|---|---|---|---|---|---|---|---|
  | Giriş | I/O | I/O | $IBF_A$ | $INTE_A$ | $INTR_A$ | $INTE_B$ | $IBF_B$ | $INTR_B$ |
  | Çıkış | $OBF_A$ | $INTE_A$ | I/O | I/O | $INTR_A$ | $INTE_B$ | $OBF_B$ | $INTR_B$ |

  D7–D3 Grup A'ya, D2–D0 Grup B'ye aittir. I/O yazan bitler serbest C bitleridir.

- **Proteus örneğinde kontrol kelimesi.** A portu mod 1 giriş, B portu mod 1 çıkış olacağı için kelime `1 01 1 x 1 0 x` olur; x bitleri 0 alınırsa 10110100B = B4H'dir. <!-- BELİRSİZ: Altyazıda sonuç "11 oldu" diye geçiyor; hocanın söylediği değer kareden okunamadı. --> Programın sonraki adımları ve neden 09H, 05H gibi kelimeler gönderildiği sonraki derse bırakıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
