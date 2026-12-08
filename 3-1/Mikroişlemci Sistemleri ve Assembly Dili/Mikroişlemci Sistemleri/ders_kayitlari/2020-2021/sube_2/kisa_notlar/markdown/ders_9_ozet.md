# Ders 9 Çalışma Özeti: 8254 Programlanabilir Zamanlayıcı, Kontrol Kelimesi ve Mod 0-2

## Genel Konular

- 8254 Programlanabilir Aralık Zamanlayıcısı (PIT) ve kullanım amacı
  - 8254, yazılım kontrollü, kesin ve doğru zaman gecikmeleri oluşturmak için kullanılır (ekrandan, 00:20:00). İçine bir sayı yüklenir, sayıcı bu sayıyı her saat darbesinde bir azaltır ve sıfıra inince çıkış (OUT) değişir. Bu çıkış bir kesme gibi kullanılabilir.
  - Kesme dışında olay sayıcı, gerçek zamanlı saat, kare dalga üreteci, karmaşık dalga üreteci ve "digital one shot" işlemleri için de kullanılır.
  - Kesmenin ne zaman oluşacağı yazılımla, yüklenen sayı ile belirlendiği için "yazılım kontrollü kesme" denir. Dersin bu bölümü kesmelere geçişin başlangıcıdır.
- Temel özellikler (ekrandan, 00:25:00)
  - İçinde 3 bağımsız, 16 bitlik programlanabilir sayıcı (counter) vardır. Sayıcılar yukarı değil, yüklenen değerden sıfıra doğru aşağı sayar (decrement).
  - 16 bitlik bir sayıcıya yazılabilecek en büyük değer $2^{16}-1 = 65535$'tir.
  - Her sayıcı 6 farklı moddan (Mod 0-5) birinde programlanabilir.
  - Saat girişi en çok 8 MHz olabilir.
- Saat frekansı ile sayma süresi arasındaki ilişki
  - Her saat darbesinde sayıcı değeri 1 azalır. Sayıcının sıfıra inme süresi = yüklenen sayı × saat periyodu.
  - Örnek: sayıcı 1 Hz'lik saatle beslenir ve 65535 yüklenirse kesmenin oluşması 65535 saniye sürer. 300 yüklenip 1 Hz ile beslenirse 300 saniye sürer.
  - Çıkış frekansı = saat frekansı / yüklenen sayı.
- 8254'ün PC'de kullanımı (ekrandan, 00:30:00)
  - Sistem saati (time of day) için saniyede 18.2 frekanslı işaret üretmek.
  - 15 µs'de bir dinamik RAM yenileme işareti üretmek.
  - Farklı frekanslarda PC hoparlörü ile uyarı sesleri üretmek.
- Uçlar ve adresleme
  - Her sayıcının kendi CLK (saat girişi), OUT (çıkış) ve GATE (kontrol) ucu vardır. GATE'in görevi moda göre değişir: sayımı duraklatmak, sayımı başlatmak ya da yeniden başlatmak.
  - Veri yolu 8 bittir. 16 bitlik sayı iki adımda (önce düşük, sonra yüksek bayt) yazılır.
  - A1 A0 uçları: 00 = Counter 0, 01 = Counter 1, 10 = Counter 2, 11 = kontrol kaydı (control word).
- Kontrol kelimesi biçimi (ekrandan, 00:35:00)
  - D7-D6 (SC1 SC0): sayıcı seçimi. 00 = Counter 0, 01 = Counter 1, 10 = Counter 2, 11 = Read-Back komutu.
  - D5-D4 (RW1 RW0): 00 = Counter Latch komutu, 01 = yalnız düşük anlamlı bayt, 10 = yalnız yüksek anlamlı bayt, 11 = önce düşük sonra yüksek anlamlı bayt.
  - D3-D1 (M2 M1 M0): mod. 000 = Mod 0, 001 = Mod 1, X10 = Mod 2, X11 = Mod 3, 100 = Mod 4, 101 = Mod 5. X "önemsiz" demektir; 110 ve 111 de Mod 2 ve Mod 3 olarak alınır.
  - D0 (BCD): 0 = 16 bitlik ikilik sayıcı, 1 = BCD sayıcı (4 onluk basamak).
- BCD ve ikilik sayma farkı
  - Yüklenen 92 değeri ikilik modda $9 \cdot 16 + 2 = 146$ olarak, BCD modda doğrudan 92 olarak sayılır.
  - BCD modda yazılabilecek en büyük değer 9999, ikilik modda FFFFH (65535) olur.
- Modlara genel bakış
  - Mod 0: sayma bitince kesme oluşturma. Mod 1: GATE ile tetiklenen sayma. Mod 2: darbe (pulse) üreteci. Mod 3: kare dalga üreteci. Mod 4 ve 5: yazılım ve donanım tetikli darbe.
  - Bu derste Mod 0, 1 ve 2 işlendi. Mod 3, 4, 5 sonraki derse kaldı.
- Mod 0
  - Kontrol kelimesi yazılınca OUT 1'den 0'a düşer. Değer yazıldıktan sonraki ilk düşen kenarda yüklenir, sonra her düşen kenarda azalır.
  - GATE = 1 ise sayar, GATE = 0 ise sayım duraklar.
  - Sayma değeri 0 olunca OUT 0'dan 1'e çıkar ve yeni kontrol kelimesi ya da yeni sayma değeri yazılana kadar 1'de kalır.
- Mod 1
  - OUT başta 1'dir. GATE'in 0'dan 1'e geçişi sayımı başlatır ve OUT'u 0'a düşürür. Sayma bitince OUT 1 olur.
  - Sayma bittikten sonra GATE yine 0'dan 1'e geçerse işlem tekrarlanır. Sayma bitmeden GATE tetiklenirse sayım baştan başlar, sayma uzar.
- Mod 2
  - OUT başta 1'dir. Sayma değeri 1 olunca OUT bir saat periyodu boyunca 0'a düşer, sonra yeniden 1 olur. Sayıcı ilk değerle yeniden yüklenir ve bu periyodik olarak sürer.
  - GATE değişimi sayımı yeniden başlatır. Yeni yazılan sayma değeri, devam eden çevrim bitince etki eder.

## Hocanın Özellikle Vurguladığı Kısımlar

- Frekans ile süre karıştırılmamalı
  - Saat frekansı ne kadar yüksekse saat darbeleri o kadar sık gelir ve sayıcı o kadar çabuk sıfırlanır. MHz büyük bir frekanstır ama küçük bir periyot demektir.
  - Hoca öğrencilerin en çok burada karıştırdığını söyledi ve örneği bu yüzden çizerek yeniden anlattı.
- Modlar ezberlenmez, zaman diyagramından okunur
  - Soru "Mod 3 kullanın" diye değil "kare dalga üretin" diye gelir. Doğru modu seçmek için modların mantığı bilinmelidir.
  - Zaman diyagramlarını yorumlayabilmek modları anlamak demektir.
- İşlemler saatin düşen kenarında olur
  - Değerin yüklenmesi ve her azaltma düşen kenarda yapılır.
- Mod 0 ve Mod 1'de GATE'in görevi farklıdır
  - Mod 0'da GATE = 0 sayımı duraklatır. Mod 1'de GATE'in seviyesi değil, 0'dan 1'e değişimi önemlidir; bu değişim sayımı başlatır ya da yeniden başlatır.
- Mod 2'de darbe sayma değeri 1 iken üretilir
  - Mod 0'da OUT sıfırda değişirken Mod 2'de OUT sayma değeri 1 olduğunda düşer.
- 16 bitlik sayının tek sayıcıyla sınırı
  - Bir sayıcı en çok 65535'e kadar sayabilir. Daha düşük çıkış frekansları için sayıcılar arka arkaya (kaskat) bağlanır.

## Kısa Tekrar Notları

- 8254: 3 bağımsız, 16 bitlik, aşağı sayan sayıcı; 6 mod; en çok 8 MHz saat.
- Her sayıcının CLK, OUT, GATE ucu vardır. A1 A0 = 11 kontrol kaydını seçer.
- Kontrol kelimesi: SC1 SC0 | RW1 RW0 | M2 M1 M0 | BCD.
- RW = 11: önce LSB, sonra MSB yazılır; 16 bitlik değer bu yolla yüklenir.
- $f_{OUT} = f_{CLK} / N$; sıfıra inme süresi $= N / f_{CLK}$.
- İkilik modda en büyük değer FFFFH = 65535, BCD modda 9999.
- Mod 0: CW yazılınca OUT = 0, sayma bitince OUT = 1; GATE = 0 duraklatır.
- Mod 1: GATE 0→1 tetikler, OUT = 0; sayma bitince OUT = 1; erken tetik sayımı yeniden başlatır.
- Mod 2: sayma değeri 1 iken bir saat periyodu süren negatif darbe; periyodik tekrar.
- Tek sayıcının yetmediği düşük frekanslar için iki sayıcı ardışık bağlanır (2 MHz → 1 Hz için 1000 ve 2000).

## Detaylı Açıklamalar

- **8254'ün çalışma mantığı:** 8254'ün her sayıcısına 16 bitlik bir başlangıç değeri yüklenir. Sayıcının CLK ucuna dışarıdan bir saat işareti verilir ve her saat darbesinde değer 1 azalır. Değer sıfıra (Mod 2'de 1'e) geldiğinde OUT ucunda bir değişim olur ve bu değişim işlemciye kesme olarak bağlanabilir. Böylece kesmenin ne zaman oluşacağı, yazılımın yüklediği sayı ve saat frekansıyla belirlenir. Örneğin 1 Hz'lik saatle beslenen bir sayıcıya 65535 yüklenirse sıfıra inmesi 65535 saniye sürer. Saat frekansı arttıkça bu süre kısalır.

- **PC'deki kullanım:** Slaytta 8254'ün PC'de sistem saati için saniyede 18.2 frekanslı işaret ürettiği, 15 µs'de bir dinamik RAM yenileme işareti ürettiği ve hoparlörden uyarı sesleri ürettiği yazar (ekrandan, 00:30:00). Hoca RAM yenileme örneğinde, sayıcıya yazılan değer ile besleme frekansının birlikte bu süreyi belirlediğini vurguladı: aynı 300 değeri 1 Hz ile beslenirse sıfıra inmesi 300 saniye sürer.
  - **Ders sonrası not:** Hoca anlatırken RAM yenileme süresini "15 ms" ve sistem saati frekansını "17.2" diye söyledi (altyazıda böyle geçiyor). Slaytta 15 µs ve 18.2 yazar; doğrusu slayttakidir.

- **Kontrol kelimesi örneği 1 (ekrandan, 00:40:00):** 98H adresinden başlayarak ardışık çift adreslere yerleştirilmiş 8254 için adresler şöyledir: 98H = Counter 0, 9AH = Counter 1, 9CH = Counter 2, 9EH = kontrol kaydı. Şu komutlar çalıştırılıyor:

  ```text
  MOV AL, 00110110B
  OUT 9EH, AL
  ```

  00110110B çözümlenirse SC = 00 (Counter 0), RW = 11 (önce LSB, sonra MSB), M = 011 (Mod 3), BCD = 0 (ikilik sayma) olur.

- **Kontrol kelimesi örneği 2 (ekrandan, 00:45:00):** Counter 0, Mod 3 ve BCD sayma ile 4282 değerine; Counter 2, Mod 3 ve ikilik sayma ile C26AH değerine ayarlanıyor.

  ```text
  a) MOV AL, 37H          b) MOV AL, 0B6H
     OUT 9EH, AL             OUT 9EH, AL
     MOV AX, 4282H           MOV AX, 0C26AH
     OUT 98H, AL             OUT 9CH, AL
     MOV AL, AH              MOV AL, AH
     OUT 98H, AL             OUT 9CH, AL
  ```

  - 37H = 00 11 011 1: Counter 0, LSB sonra MSB, Mod 3, BCD. BCD sayıldığı için 4282 değeri onaltılık 4282H olarak yazılır ve sayıcı onu ondalık 4282 gibi sayar.
  - 0B6H = 10 11 011 0: Counter 2, LSB sonra MSB, Mod 3, ikilik.
  - 16 bitlik değer AX'e alınır, önce AL (düşük bayt) sayıcı adresine gönderilir, sonra AH, AL'ye taşınıp yeniden gönderilir.

- **Çıkış frekansları (ekrandan, 00:50:00):** CLK0 = 1.2 MHz, CLK2 = 1.8 MHz için:
  - $f_{OUT0} = 1.2\,\text{MHz} / 4282 \approx 280\,\text{Hz}$
  - C26AH $= 12 \cdot 16^3 + 2 \cdot 16^2 + 6 \cdot 16 + 10 = 49770$
  - $f_{OUT2} = 1.8\,\text{MHz} / 49770 \approx 36\,\text{Hz}$
  - **Ders sonrası not:** Hoca 36 Hz'lik çıkışın periyodunu yaklaşık "3 ms" olarak söyledi. $1/36.17\,\text{Hz} \approx 27.6\,\text{ms}$'dir.

- **Mod 0 zaman diyagramı (ekrandan, 01:10:00):** CW = 10H (Counter 0, yalnız LSB, Mod 0, ikilik) ve LSB = 4 yazılıyor. Kontrol kelimesi yazılınca OUT 0'a düşer. Değer yazıldıktan sonraki ilk düşen kenarda 4 yüklenir, sonra 3, 2, 1, 0 diye azalır ve 0'da OUT 1'e çıkar. Diyagramda sayıcı sıfırdan sonra FFFF, FFFE diye saymaya devam eder ama OUT 1'de kalır. GATE = 0 iken düşen kenarlarda sayım yapılmaz. Sayma sürerken yeni değer yazılırsa, yazmadan sonraki ilk düşen kenarda yeni değere geçilir.

- **Mod 1 zaman diyagramı (ekrandan, 01:15:00 ve 01:20:00):** Slayttaki kurallar: ayar ve sayma değeri yazılır; OUT başta 1; GATE 0→1 geçişinde OUT 1→0; sayma bitince OUT 0→1; sayma bittikten sonra GATE 0→1 işlemi tekrarlar; sayma bitmeden GATE 0→1 olursa OUT 0→1 olmadan sayma uzar. Diyagramda CW = 12H (Counter 0, yalnız LSB, Mod 1) ve LSB = 2 yazılınca GATE tetiklenene kadar sayım başlamaz; tetikten sonraki düşen kenarda 2 yüklenir, 1, 0 diye sayılır ve OUT 1'e çıkar. Sonra LSB = 4 yazılsa bile sayım ancak yeni bir GATE tetiğiyle 4'ten başlar.

- **Mod 2 zaman diyagramı (ekrandan, 01:25:00):** CW = 14H (Counter 0, yalnız LSB, Mod 2) ve LSB = 4 yazılır. Sayıcı 4, 3, 2, 1 diye sayar; değer 1 olduğunda OUT bir saat periyodu boyunca 0'a düşer, sonra 1'e çıkar ve sayıcı yeniden yüklenir. Sayma sürerken LSB = 5 yazılırsa çevrim bitene kadar etkisi olmaz; sonraki çevrim 5, 4, 3 diye devam eder.

- **Mod 2 örneği (ekrandan, 01:30:00 ve 01:35:00):** CLK0 = 2 MHz iken Counter 0'ı 50 µs'de bir darbe üretecek şekilde ayarlayın.
  - Darbe istendiği için Mod 2 seçilir. Kontrol kelimesi: 00 01 010 0 B = 14H (Counter 0, yalnız LSB, ikilik sayma).
  - 50 µs'lik periyot $1/(50 \cdot 10^{-6}) = 20\,\text{kHz}$ demektir. Sayma değeri $= 2 \cdot 10^6 / 20 \cdot 10^3 = 100 = 64H$.

  ```text
  MOV AL, 14H
  OUT CONTROL_ADDRESS, AL
  MOV AL, 64H
  OUT CNTR0_ADDRESS, AL
  ```

- **Sayıcıları ardışık bağlama:** Aynı 2 MHz'lik saatle 1 saniyede bir darbe istenirse sayma değeri $2 \cdot 10^6$ olmalıdır; bu 65535'i aştığı için tek sayıcı yetmez. Tek sayıcıyla elde edilebilecek en düşük frekans yaklaşık $2 \cdot 10^6 / 65535 \approx 30\,\text{Hz}$'dir. Çözüm, birinci sayıcının OUT ucunu ikinci sayıcının CLK ucuna bağlamaktır. Birinci sayıcıya 1000 yüklenirse çıkışı 2 kHz olur; ikinci sayıcıya 2000 yüklenirse çıkışı $2000/2000 = 1\,\text{Hz}$, yani saniyede bir darbe olur. Toplam bölme oranı $1000 \cdot 2000 = 2 \cdot 10^6$'dır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
