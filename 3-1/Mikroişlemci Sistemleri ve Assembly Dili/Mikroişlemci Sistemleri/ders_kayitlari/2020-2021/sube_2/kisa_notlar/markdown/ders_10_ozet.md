# Ders 10 Çalışma Özeti: 8254 Sayıcı Modları, Counter Latch ve Read-Back Komutu

## Genel Konular

- 8254 programlanabilir sayıcı/zamanlayıcı entegresinin tekrarı
  - 8254, içinde üç bağımsız 16 bitlik sayıcı bulunan, geriye doğru sayan ve sayım bitince seçilen moda göre OUT ucunda farklı davranış gösteren bir entegredir.
  - Her sayıcının CLK (saat), GATE (kontrol) ve OUT (çıkış) ucu vardır. Sayıcılar saatin düşen kenarında işlem yapar.
  - A1 A0 = 00, 01, 10 sırasıyla sayıcı 0, 1, 2'yi; 11 kontrol kelimesi (control word) yazmacını seçer.
  - Veri yolu 8 bittir. 16 bitlik sayım değeri LSB ve MSB olarak iki parçada yazılır.
- Kontrol kelimesi biçimi (ekrandan, 00:10:00)
  - D7 D6 (SC1 SC0): 00 sayıcı 0, 01 sayıcı 1, 10 sayıcı 2, 11 Read-Back komutu.
  - D5 D4 (RW1 RW0): 00 Counter Latch komutu, 01 yalnız LSB, 10 yalnız MSB, 11 önce LSB sonra MSB.
  - D3 D2 D1 (M2 M1 M0): 000 Mod 0, 001 Mod 1, X10 Mod 2, X11 Mod 3, 100 Mod 4, 101 Mod 5.
  - D0 (BCD): 0 ikili (binary) 16 bit sayıcı, 1 BCD sayıcı (4 onluk basamak).
- Mod 0 ve Mod 1 tekrarı (zaman diyagramları üzerinden)
  - Mod 0: Kontrol kelimesi yazılınca OUT 0 olur. Sayım değeri ilk düşen kenarda yüklenir, sonra her düşen kenarda bir azalır. Sayım 0 olunca OUT 1 olur. GATE = 0 sayımı duraklatır. Kendini tekrar etmez. Sayım sürerken yeni değer yazılırsa sonraki düşen kenarda yeni değer yüklenir.
  - Mod 1: Kontrol kelimesi yazılınca OUT 1 olur. Sayım ancak GATE ucunda 0'dan 1'e geçiş olunca yüklenir ve başlar; OUT 0'a düşer, sayım bitince 1 olur. Değer hafızada kalır; yeni bir GATE geçişi sayımı baştan başlatır. Sayım bitmeden yeni değer yazılırsa eski sayım bitirilir, yeni değer ancak sonraki GATE geçişinde yüklenir.
- Mod 2: Darbe (pulse / rate) üreteci
  - OUT başta 1'dir. Sayım değeri 1 olduğunda OUT bir saat süresince 0'a düşer, sonra kendiliğinden 1'e döner. Sayım otomatik yeniden yüklenir ve periyodik olarak tekrar eder.
  - GATE = 0 sayımı duraklatır; GATE tekrar 1 olunca sayım başlangıç değerinden yeniden başlar.
- Mod 3: Kare dalga üreteci (square wave generator)
  - OUT sayım değerinin yarısında 1, diğer yarısında 0'dır; yani doluluk oranı (duty) yaklaşık %50 olan periyodik bir kare dalga üretilir.
  - Çift sayımda iki yarı eşittir. Tek sayımda (örneğin 5) OUT'un 1 kaldığı kısım bir saat daha uzundur (3 saat 1, 2 saat 0).
  - GATE = 0 sayımı durdurur ve OUT'u 1'e çeker; GATE tekrar 1 olunca sayım baştan başlar.
- Mod 4: Yazılımla tetiklenen tek darbe (strobe)
  - OUT başta 1'dir. Değer yazıldıktan sonra sayım biterken OUT bir saat süresince 0'a düşer, sonra 1 olur ve öyle kalır. Yeni değer yazılmadıkça tekrar etmez. GATE = 0 sayımı duraklatır.
- Mod 5: Donanımla (GATE ile) tetiklenen tek darbe
  - Mod 4 gibi bir saatlik negatif darbe üretir, ama sayım GATE ucundaki 0'dan 1'e geçişle başlar. Yeni bir GATE geçişi gelmedikçe tekrar etmez.
- Counter Latch komutu
  - Sayıcının o anki değerini sayımı durdurmadan okumak için önce değer bir tutucuya (latch) kilitlenir. Kontrol kelimesinde D5 D4 = 00 yapılır, D7 D6 ile kilitlenecek sayıcı seçilir (ekrandan, 00:45:00).
  - Kilitlenmeden sayıcı içeriği okunamaz.
- Read-Back komutu
  - D7 D6 = 11 ile verilir. D5 (COUNT) ve D4 (STATUS) aktif-düşüktür: 0 olan bilgi kilitlenir. D3, D2, D1 sırasıyla sayıcı 2, 1, 0'ı seçer; D0 ayrılmıştır ve 0 olmalıdır (ekrandan, 00:50:00).
  - Tek komutla birden çok sayıcının sayım değeri ve/veya durumu (status) kilitlenebilir. Daha önce kilitlenmiş ve henüz okunmamış bir bilgi tekrar kilitlenmez.
  - Durum baytı OUT ucunun o anki değerini, sayım değerinin okunabilir olup olmadığını (null count), RW, mod ve BCD bitlerini verir.
- Proteus üzerinde 8086 + 8253A uygulaması: 1 Hz elde etmek için iki sayıcıyı ardışık bağlama
  - Tek sayıcıyla 2 MHz'den en fazla 65536'ya bölünebilir; bu yaklaşık 30 Hz eder, 1 Hz'e inilemez.
  - Çözüm: sayıcı 0'ın OUT ucu sayıcı 1'in CLK ucuna bağlanır, iki bölme oranının çarpımı 2.000.000 yapılır (örneğin 2000 x 1000).

## Hocanın Özellikle Vurguladığı Kısımlar

- Mod isimlerini ezberlemeye gerek yok, zaman diyagramlarını okuyabilmek gerekir.
  - Yalnız iki mod bilinmeli: soru belli frekansta darbe (pulse) istiyorsa Mod 2, kare dalga istiyorsa Mod 3 kullanılır.
- Frekans ile periyot ters orantılıdır: $f = 1/T$.
  - Kilo ile mega birimleri sık karıştırılıyor; sayım değeri, giriş frekansının istenen çıkış frekansına oranıdır.
- BCD bitinin seçimi sayım değerini nasıl yazacağımızı belirler.
  - BCD = 1 iken 64H yazmak 64 sayımı demektir; ikili sayım istenirken bu bit yanlış seçilirse bambaşka bir değer elde edilir.
- Sayım değeri 8 bite sığmıyorsa RW = 11 seçilip önce LSB, sonra MSB yazılmalıdır.
- Sayıcı değeri okunmadan önce mutlaka kilitlenmelidir (latch); kilitlenmemiş değer okunamaz.
- Mod 0 kendini tekrar etmez; Mod 2 ve Mod 3 periyodiktir; Mod 1 ve Mod 5 GATE geçişine bağlıdır.

## Kısa Tekrar Notları

- Kontrol kelimesi: SC1 SC0 | RW1 RW0 | M2 M1 M0 | BCD.
- Kontrol kelimesi adresi A1 A0 = 11.
- Mod 0: sayım bitince OUT 0'dan 1'e, tek sefer.
- Mod 1: GATE yükselen kenarı ile tetiklenen tek atış; yeniden tetiklenebilir.
- Mod 2: sayım 1 iken bir saatlik negatif darbe, periyodik.
- Mod 3: %50 doluluklu kare dalga, periyodik.
- Mod 4: yazılımla tetiklenen tek negatif darbe.
- Mod 5: GATE ile tetiklenen tek negatif darbe.
- Sayım değeri $= f_{CLK} / f_{OUT} = f_{CLK} \cdot T_{OUT}$.
- 2 MHz ile 50 µs periyot: sayım 100 = 64H; kontrol kelimesi 14H (sayıcı 0, yalnız LSB, Mod 2, ikili).
- 2 MHz ile 1 kHz kare dalga: sayım 2000; kontrol kelimesi 77H (sayıcı 1, LSB+MSB, Mod 3, BCD).
- 16 bitlik tek sayıcıyla en düşük çıkış yaklaşık $2\,\text{MHz}/65536 \approx 30{,}5$ Hz.
- Counter Latch: D5 D4 = 00. Read-Back: D7 D6 = 11, COUNT ve STATUS bitleri aktif-düşük.

## Detaylı Açıklamalar

- **Mod 2 örneği (ekrandan, 00:30:00).** Soru: sayıcı 0'ı 50 µs'de bir darbe üretecek şekilde ayarlayın, CLK0 = 2 MHz.
  - Kontrol kelimesi: 00 (sayıcı 0) 01 (yalnız LSB) 010 (Mod 2) 0 (ikili) = 0001 0100B = 14H.
  - Sayım değeri: $\dfrac{2 \times 10^6}{1/(50 \times 10^{-6})} = 100 = 64\text{H}$.
  - 100 ikili olarak 8 bite sığdığı için yalnız LSB yazmak yeter. BCD seçilseydi 100 sayısı (0100) LSB'ye sığmaz, LSB ve MSB ayrı yazılmak zorunda kalırdı.
  - Programda 14H kontrol adresine, 64H sayıcı 0 adresine yazılır.
- **Mod 3 örneği (derste sözlü, 00:36:14).** Sayıcı 1'i 1 kHz kare dalga üretecek şekilde ayarlayın, ana saat 2 MHz.
  - Sayım değeri $2 \times 10^6 / 10^3 = 2000$'dir. Bu değer 8 bite sığmadığı için RW = 11 seçilir, önce LSB sonra MSB gönderilir.
  - Kontrol kelimesi: 01 11 011 1 = 0111 0111B = 77H (BCD sayım). <!-- BELİRSİZ: Bu örneğin slaytı karelerde yok; altyazıda sayım "20" diye geçiyor. BCD sayımda 2000 için büyük olasılıkla LSB = 00H, MSB = 20H gönderilmiştir. -->
- **Mod 0–5 zaman diyagramları.** Slaytlarda kontrol kelimesi değerleri şöyledir: Mod 0 için CW = 10, LSB = 4 (ekrandan, 00:15:00); Mod 1 için CW = 12, LSB = 3 (ekrandan, 00:20:00); Mod 2 için CW = 14, LSB = 3 (ekrandan, 00:25:00); Mod 3 için CW = 16, LSB = 5 (ekrandan, 00:35:00); Mod 5 için CW = 1A, LSB = 3 (ekrandan, 00:40:00). Hepsi sayıcı 0, yalnız LSB, ikili sayımdır; yalnız mod bitleri değişir.
  - Mod 0'da sayım 04, 03, 02, 01, 00 diye iner; 0'da OUT 1 olur ve sayıcı FFFF, FFFE diye saymayı sürdürür ama OUT değişmez.
  - Mod 3'te LSB = 5 için sayıcı ikişer azalır (04, 02, 00); OUT 3 saat 1, 2 saat 0 kalır ve bu döngü tekrar eder.
  - Mod 5'te GATE'in her yükselen kenarı sayımı 3'ten yeniden başlatır.
- **Read-Back komut sırası (derste sözlü, 00:47:24).** Hoca ardışık komutlarla şunu gösterdi: sayıcı 0 için hem sayım hem durum kilitlenir; sonra sayıcı 1'in yalnız durumu kilitlenir; ardından sayıcı 1 ve 2'nin durumu istenince yalnız sayıcı 2'ninki kilitlenir, çünkü sayıcı 1'in durumu zaten kilitlidir; sonra sayıcı 2'nin sayım değeri kilitlenir; son olarak sayıcı 1'in hem sayım hem durumu istenince yalnız sayım değeri kilitlenir.
- **Proteus devresi ve adres çözme (ekrandan, 00:55:00).** 8253A'nın A0 ve A1 uçlarına 8086'nın A1 ve A2 adres hatları bağlanmıştır. Decoder çıkışı için A7..A4 = 1010 ve A3 = 1, A0 = 1 olmalıdır. Buna göre sayıcı 0 = A9H, sayıcı 1 = ABH, sayıcı 2 = ADH, kontrol kelimesi = AFH olur. CLK0'a 2 MHz verilmiş, GATE0 ve GATE1 1'e bağlanmış, OUT0 hem osiloskoba hem CLK1'e bağlanmıştır.
- **Assembly kodu (ekrandan, 01:00:00).**

```text
MOV AL, 00110101B   ; sayıcı 0, LSB+MSB, Mod 2, BCD
OUT 0AFH, AL
MOV AL, 01110101B   ; sayıcı 1, LSB+MSB, Mod 2, BCD
OUT 0AFH, AL
XOR AL, AL
OUT 0A9H, AL        ; sayıcı 0 LSB = 00H
OUT 0ABH, AL        ; sayıcı 1 LSB = 00H
MOV AL, 20H
OUT 0A9H, AL        ; sayıcı 0 MSB = 20H
MOV AL, 10H
OUT 0ABH, AL        ; sayıcı 1 MSB = 10H
```

- **Ders sonrası not:** Hoca `XOR AL, AL` ile sayıcıların sıfırlandığını, sonra sayıcılara 20 ve 10 yazıldığını söyledi. RW = 11 seçildiği için aynı adrese yapılan iki yazma tek bir 16 bitlik sayım değeri oluşturur: önce LSB = 00H, sonra MSB yazılır. BCD seçili olduğundan sayıcı 0'a 2000, sayıcı 1'e 1000 yüklenir. Çıkış $2\,\text{MHz}/2000 = 1$ kHz ve $1\,\text{kHz}/1000 = 1$ Hz olur; bu da hocanın baştaki 2000 x 1000 hesabıyla uyuşur.
- **Ders sonrası not:** Mod 2 örneğinde hoca çıkış frekansı için "200 kHz gibi" dedi; doğrusu $1/(50\,\mu s) = 20$ kHz'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
