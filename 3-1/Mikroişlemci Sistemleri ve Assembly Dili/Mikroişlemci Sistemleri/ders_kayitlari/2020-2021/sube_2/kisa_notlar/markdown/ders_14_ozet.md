# Ders 14 Çalışma Özeti: Hafıza Birimleri (ROM, SRAM, DRAM) ve 8086'ya Hafıza Bağlama: Tek/Çift Bank ve Adres Çözümleme

## Genel Konular

- ROM (Read Only Memory) ve çeşitleri
  - ROM yalnızca okunabilen, enerji kesildiğinde içeriğini kaybetmeyen (non-volatile) hafıza birimidir. Sistemin "kendi benliğini unutmaması" için gereken bilgiyi tutar; bilgisayardaki BIOS bunun tipik örneğidir.
  - Masked ROM: üretim aşamasında programlanır, kullanıcı tarafından yeniden programlanamaz, yüksek miktarda üretim için uygun maliyetlidir (ekrandan, 00:30:00). Programlama tamamen donanımsaldır.
  - PROM (OTP, one-time programmable): kullanıcı tarafından yalnız bir kez programlanabilir.
  - EPROM: ultraviyole ışıkla (yaklaşık 15-20 dakika) silinip yeniden programlanabilir.
  - EEPROM (E²PROM): elektriksel olarak silinip yeniden programlanabilir.
  - Flash ROM: güncel sistemlerde (anakart BIOS'u, USB bellek, gelişmiş gömülü sistemler) kullanılan, kolay güncellenebilen türdür.
- ROM'un iç yapısı ve programlanması (4x4 ROM örneği)
  - Adres uçları bir dekodere girer, dekoder bir satırı (word) etkinleştirir; o satırdaki hücrelerin değeri veri çıkışlarından okunur.
  - Programlama kablo bağlantısıyla yapılır: slayttaki örnekte hücrede bağlantı varsa seçilen satırda o bit 0'a çekilir, bağlantı yoksa direnç üzerinden 1 okunur (ekrandan, 00:35:00).
  - Slayttaki program (Adres/Veri): 0 → A, 1 → 3, 2 → 5, 3 → 7 (ekrandan, 00:35:00). Örneğin 00 adresinde D3..D0 = 1010 = A, 11 adresinde 0111 = 7 okunur.
  - Adlandırma $2^n \times m$ biçimindedir: $n$ adres ucu ile $2^n$ satır seçilir, $m$ veri yolu genişliğidir. 2 adres, 4 veri ucu olan yapı 4x4 ROM'dur; 4 adres ve 16 veri ucu olan bir ROM $16 \times 16$ olur.
  - ROM blok diyagramında $\overline{CS}$ (adres çözümlemeyle bir adres uzayına yerleştirmek için) ve $\overline{OE}$ (okuma ucu) vardır; yazma ucu yoktur.
- RAM ve türleri
  - RAM hem okunup hem yazılabilen, enerji kesilince içeriğini kaybeden (volatile) hafızadır; bilgisayarda ana bellek olarak kullanılır.
  - Bu dersin kapsamında RAM'in iki türü vardır: SRAM (statik) ve DRAM (dinamik). SDRAM, SRAM ile karıştırılır ama DRAM'in alt türüdür.
- SRAM
  - Hücre, transistörlerle kurulmuş, birbirine geri beslemeli iki evirici (6 transistör, M1-M6) yapısıdır; WL (word line) adres, BL ve $\overline{BL}$ (bit line) veri hatlarıdır (ekrandan, 00:40:00).
  - Yazma: WL etkinleştirilir, BL ve $\overline{BL}$ hatlarına zıt değerler verilir, değer eviriciler arasında "kilitlenir". Okuma: WL etkinleştirilir, değer bit hatlarından okunur.
  - Çok hızlıdır; ön bellek (cache), yığın (stack) gibi CPU'ya yakın birimlerde kullanılır. Besleme olduğu sürece veriyi tutar.
  - Blok diyagram: $2^n \times m$ kapasite; $\overline{RE} \leftrightarrow \overline{RD}$, $\overline{WE} \leftrightarrow \overline{WR}$, $\overline{CS} \leftrightarrow$ adres çözümleme; veri yolu çift yönlüdür (ekrandan, 00:45:00).
  - İç yapı: A2-A0 bir 3'e 8 dekodere girer, 8 satırdan biri (aktif düşük çıkış) seçilir; her satırda 4 bitlik hücre vardır. $\overline{WE}$ ve $\overline{CS}$ birleşimi yazmayı, $\overline{OE}$ ve $\overline{CS}$ birleşimi çıkış tamponlarını etkinleştirir (ekrandan, 00:50:00).
- DRAM
  - Hücre bir transistör ve bir kapasitörden oluşur. Kapasitör zamanla deşarj olduğu için düzenli tazeleme (refresh) gerekir.
  - Dezavantajları: yavaş olması ve tazeleme gerekmesi. Avantajı: ucuz olması ve küçük alanda çok yüksek kapasite sağlaması (GB seviyesinde modüller).
  - Adres satır ve sütun için paylaşılır: slayttaki yapıda 12 bitlik RADR[11:0], $\overline{RAS}$ ile satır adres tutucuya, $\overline{CAS}$ ile sütun adres tutucuya alınır; DIN, DOUT, sense amplifier ve veri tamponları vardır (ekrandan, 00:55:00).
- 8086 adres uzayı ve tek/çift bank
  - 8086'nın 20 adres, 16 veri ucu vardır; hafıza birimleri genelde 8 veri uçludur. $2^{10}=1K$, $2^{20}=1M$, $2^{30}=1G$ (ekrandan, 01:00:00).
  - 1M x 8'lik düz bir hafıza, 16 bit veri yolunu verimli kullanmak için iki banka ayrılmış gibi gösterilir: çift adresler (even bank, A0 = 0, D0-D7) ve tek adresler (odd bank, D8-D15, $\overline{BHE}$ ile seçilir). Sonuç 512K x 16'dır; kapasite yine 1 MB'tır.
  - $A0=0$, $\overline{BHE}=1$: çift adresten 8 bit (D0-D7). $A0=1$, $\overline{BHE}=0$: tek adresten 8 bit (D8-D15). $A0=0$, $\overline{BHE}=0$: çift adres ve sonraki tek adresten tek çevrimde 16 bit (AL ve AH aynı anda, AX'e).
  - Tek adresten 16 bit işlem tek çevrimde yapılamaz; iki çevrim gerekir (önce tek adres D8-D15'ten, sonra sonraki çift adres D0-D7'den).
- Hafıza için adres çözümleme
  - AÇ lojiği hafıza birimi için $\overline{CS}$ üretir. A1-Ai hafıza biriminin adres uçlarına bağlanır, A(i+1)-A19 AÇ lojiğine girer (ekrandan, 01:10:00).
  - $M/\overline{IO}$ AÇ'de kullanılırsa isolated I/O, kullanılmazsa memory mapped I/O (ekrandan, 01:10:00).
  - Separate bank decoder: A0 ve $\overline{BHE}$ AÇ lojiğine girer, ayrı $\overline{CS}_{\text{tek}}$ ve $\overline{CS}_{\text{çift}}$ üretilir; $\overline{RD}$ ve $\overline{WR}$ iki banka ortak gider.
  - Separate bank strobe: AÇ lojiği tek bir $\overline{CS}$ üretir; $\overline{BHE}$ ve A0, $\overline{RD}$/$\overline{WR}$ ile VEYA kapılarında birleştirilerek $\overline{RD}_{\text{tek}}$, $\overline{RD}_{\text{çift}}$, $\overline{WR}_{\text{tek}}$, $\overline{WR}_{\text{çift}}$ üretilir (ekrandan, 01:15:00).
- Çözülen üç örnek: FF800H-FFFFFH'e 2 adet 8 bitlik ROM; 00000H'ten 128 KB'a 4 adet 32K x 8 RAM; F0000H'ten 64 KB'a 4 adet 16K x 8 ROM (Detaylı Açıklamalar'da).

## Hocanın Özellikle Vurguladığı Kısımlar

- Bu konu (hafıza birimi yerleştirme, adres genişletme, veri yolu genişletme) mutlaka sorulacak, önemli bir konudur.
  - Soru metni dikkatle analiz edilmeli: adres aralığı ikiliye açılır, değişen bitler sayılır, hafıza biriminin kaç satırlı olduğu ve kaç adet kullanılacağı çıkarılır.
- Soru ROM diyorsa yalnız okuma ($\overline{OE}$/$\overline{RD}$) tetiklenir; RAM diyorsa hem okuma hem yazma için ayrı devre kurulur.
- Dekoderde girişteki "bubble" aktif düşük etkinleştirme, çıkıştaki bubble seçilen çıkışın 0 verdiği anlamına gelir.
- Çift adresten 16 bit "çift adres + sonraki tek adres", tek adresten 16 bit "tek adres + sonraki çift adres" demektir; ikincisi 8086'da tek çevrimde yapılamaz.
- Tek/çift bank ayrımı fiziksel değil, 16 bitlik veri yolunu kullanabilmek için yapılan bir gösterimdir.
- 16 bitlik veri yoluna yerleştirince satır sayısı yarıya iner (örneğin 128K x 8 → 64K x 16).

## Kısa Tekrar Notları

- ROM: non-volatile, salt okunur; Masked ROM → PROM (OTP) → EPROM (UV) → EEPROM (elektriksel) → Flash.
- $2^n \times m$: $n$ adres ucu, $m$ veri ucu.
- RAM: volatile; SRAM (6 transistör, hızlı, cache) ve DRAM (1 transistör + kapasitör, yavaş, refresh, ucuz ve yüksek kapasiteli). SDRAM, DRAM türüdür.
- SRAM uçları: Adres, Veri (çift yönlü), $\overline{WE}$, $\overline{RE}$, $\overline{CS}$. ROM: Adres, Veri (tek yönlü), $\overline{OE}$, $\overline{CS}$.
- DRAM: satır/sütun adresi aynı uçlardan, $\overline{RAS}$ ve $\overline{CAS}$ ile.
- 8086: çift bank D0-D7 (A0 = 0), tek bank D8-D15 ($\overline{BHE}=0$). 1M x 8 = 512K x 16.
- A0/$\overline{BHE}$: 0/1 çift 8 bit; 1/0 tek 8 bit; 0/0 16 bit; tek adresten 16 bit iki çevrim.
- Hafızanın adres uçları işlemcinin A1'den başlayan uçlarına bağlanır; A0 bank seçimi içindir.
- Decoder yöntemi: A0 ve $\overline{BHE}$ $\overline{CS}$'ye girer. Strobe yöntemi: A0 ve $\overline{BHE}$, $\overline{RD}$/$\overline{WR}$ ile birleşir.

## Detaylı Açıklamalar

- ROM programlama mantığı
  - 4x4 ROM'da A1A0 2'ye 4 dekodere girer. Bir satır seçildiğinde o satırdaki her hücrenin transistörü iletime geçebilir; hücrede bağlantı varsa veri hattı toprağa çekilir ve 0 okunur, yoksa hat direnç üzerinden 1'de kalır. Böylece her satır sabit bir 4 bitlik sözcük tutar. Slayttaki örnekte 10 adresi seçildiğinde D3..D0 = 0101 = 5 okunur (ekrandan, 00:35:00).
  - Hoca $12 \times 16$ diye bir ROM'dan söz edip bunun $2^n$ biçimine uymadığını belirtti ve örneği $16 \times 16$'ya çevirdi: 4 adres ucu, 16 satır, D0-D15 veri uçları.
- SRAM iç yapısı
  - 3'e 8 dekoderde A2A1A0 = 001 verildiğinde 1 numaralı çıkış 0 olur, diğerleri 1 kalır; bu satırdaki 4 hücre etkinleşir. $\overline{CS}$ ve $\overline{OE}$ 0 olunca çıkış tamponları açılır ve yalnız seçili satırın verisi D3-D0'dan okunur. Yazmada $\overline{CS}$ ve $\overline{WE}$ birleşimi yalnız seçili satıra yazdırır.
  - Hafıza blokları genelde 8 bitliktir (1 bayt). 8086'nın 16 veri ucu vardır, bu yüzden bank ayrımı gerekir.
- DRAM
  - Kapasitör "kova" benzetmesiyle anlatıldı: doldurulduktan sonra zamanla boşalır, ara ara tazelenmezse veri kaybolur.
  - Hoca DRAM'de 3 adres ucu varsa satır ve sütun için ayrı ayrı 8 seçenek olduğundan $2^6 = 64$ hücre (64 x 4) elde edildiğini söyledi; slayttaki 12 uçlu yapıda satır ve sütun için 12'şer bit tutulur.
- 8086 adres uzayında bank yapısı
  - 20 adres ucuyla 00000H-FFFFFH arası $2^{20}$ = 1M adres vardır. Hafıza birimleri 8 bit olduğundan yalnız 8 veri ucunu kullanmak 16 bitlik yolun yarısını boşa harcar. Çift adresler bir tarafa, tek adresler öbür tarafa yazılarak 512K satır x 16 bit gösterimi elde edilir (ekrandan, 01:00:00).
  - Slayttaki çizimde çift bank x, x+2 adreslerini (A0 = 0, D0-D7, AL), tek bank x+1, x+3 adreslerini ($\overline{BHE}=0$, D8-D15, AH) tutar; A1-A19 iki banka ortak gider (ekrandan, 01:05:00).
- Örnek 1: FF800H-FFFFFH arasına 2 adet 8 bitlik ROM (ekrandan, 01:25:00 ve 01:30:00)
  - FFFFF = 1111 1111 1111 1111 1111, FF800 = 1111 1111 1000 0000 0000. Değişen 11 bit: $2^{11}$ = 2 KB. İki ROM, birer 1 KB (tek ve çift bank).
  - Her ROM'un 10 adres ucu (A0-A9) işlemcinin A1-A10 uçlarına bağlanır. A11-A19 sabit 1'dir ve AÇ'de kullanılır. Çift bank FF800-FFFFE, tek bank FF801-FFFFF.
  - Decoder çözümü: A11-A19, $M/\overline{IO}$ ve $\overline{BHE}$'nin tersi bir NAND kapısına girer → tek bankın $\overline{CS}$'si; A11-A19, $M/\overline{IO}$ ve A0'ın tersi başka bir NAND kapısına → çift bankın $\overline{CS}$'si. $\overline{RD}$ iki ROM'un $\overline{OE}$ ucuna gider. Tek ROM'un çıkışı D8-D15'e, çift ROM'unki D0-D7'ye bağlanır (ekrandan, 01:40:00).
  - Strobe çözümü: A11-A19 ve $M/\overline{IO}$ tek bir NAND kapısına girer, çıkış iki ROM'un $\overline{CS}$'sine gider. $\overline{RD}$ ile $\overline{BHE}$ VEYA'lanır → tek ROM'un $\overline{OE}$'si (D8-D15); $\overline{RD}$ ile A0 VEYA'lanır → çift ROM'un $\overline{OE}$'si (D0-D7) (ekrandan, 01:45:00).
- Örnek 2: 00000H'ten başlayan 128 KB'a 4 adet 32K x 8 RAM (ekrandan, 01:55:00 ve 02:00:00)
  - $4 \times (32K \times 8) = 128 KB = 128K \times 8$, 16 bit yolda $64K \times 16$. Aralık 00000H-1FFFFH ($2^7 \cdot 2^{10}$, A0-A16).
  - Her RAM 32K = $2^{15}$ satırdır: iç uçlar A0-A14, işlemcinin A1-A15 uçlarına bağlanır. A0 bank seçimi için, A16 ise iki RAM çiftinden hangisinin seçileceği içindir (00000-0FFFF ve 10000-1FFFF). Bu örnekte hem adres (kapasite) hem veri yolu genişletmesi vardır.
  - 3'e 8 dekoder: girişler A16, A17, A18; Y0 (A16 = 0) ilk çiftin, Y1 (A16 = 1) ikinci çiftin $\overline{CS}$'sine gider. Etkinleştirme uçlarından aktif yüksek olana $M/\overline{IO}$, aktif düşük olanlardan birine A19, diğerine toprak bağlanır.
  - Tek/çift seçimi strobe mantığıyla yapılır: $\overline{RD}$ ve $\overline{WR}$, $\overline{BHE}$ ve A0 ile VEYA'lanarak tek ve çift bankların okuma/yazma uçları ayrı ayrı sürülür.
- Örnek 3: F0000H'ten 64 KB'a 4 adet 16K x 8 ROM (ekrandan, 02:10:00)
  - $4 \times (16K \times 8) = 64 KB = 32K \times 16$. Aralık F0000H-FFFFFH. Her ROM 14 adres ucu (A0-A13), işlemcinin A1-A14 uçlarına bağlanır.
  - A15 iki ROM çiftini ayırır (F0000-F7FFF ve F8000-FFFFF), A16-A19 sabit 1'dir. Hoca dekodere A15, A16, A17'yi verdi. Yalnız okuma vardır; $\overline{RD}$ $\overline{BHE}$ ve A0 ile birleştirilerek tek bank D8-D15, çift bank D0-D7 sürülür.
  - <!-- BELİRSİZ: Bu örnekte dekoderin hangi çıkışlarının kullanıldığı ve A18, A19, M/IO'nun dekodere nasıl bağlandığı derste söylenmedi. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
