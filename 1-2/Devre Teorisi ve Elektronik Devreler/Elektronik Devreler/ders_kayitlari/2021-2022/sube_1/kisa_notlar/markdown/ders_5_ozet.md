# Ders 5 Çalışma Özeti

## Genel Konular

- Birinci vize sorularının çözümü
  - Ders, birinci ara sınavın dört sorusunun ekranda, kalemle üzerine çizilerek çözülmesiyle geçer: diyot-transistör mantık devresi, diyot-direnç köprüsüyle doğrultucu, Zener diyotlu transistör devresi ve gerilim geri beslemeli BJT kutuplaması (ekrandan, 00:05:00).
- S1: Diyot-transistör mantık devresinde iletim/kesim tablosu
  - Devre: $V_{CC}$'den $R$ direnci $Y$ düğümüne iner; $Y$'den $D_1$ üzerinden $A$ girişine, $D_2$ üzerinden $B$ girişine diyotlar gider (diyotların anodu $Y$ tarafında); $Y$'den $D_3$ ileri yönde transistör $T$'nin bazına gider. $T$'nin kollektörü $R_C$ ile $V_{CC}$'ye bağlıdır ve çıkış $X$ kollektörden alınır; emetör $0$ V'a bağlıdır (ekrandan, 00:05:00).
  - Diyot ve transistörler ideal kabul edilir; tablo $A$, $B$ girişlerine göre $D_1$, $D_2$, $D_3$, $T$ için iletim (i) ya da kesim (k) ile doldurulur. $X$ sütunu soruda verilmiştir: ilk üç satırda $V_{CC}$, son satırda GND (ekrandan, 00:05:00).
  - Bir girişe GND bağlanınca $R$ üzerinden gelen akım o girişin diyotundan toprağa boşalır, $Y$ düğümü yaklaşık $0$ V'a çekilir; $D_3$ ve $T$ iletime geçemez, $X = V_{CC}$ olur.
  - İki girişe de $V_{CC}$ verilince $D_1$ ve $D_2$ kesimde kalır; $R$'den gelen akım $D_3$ üzerinden baza akar, $T$ iletime geçer ve $X$ GND olur.
- S2: Diyot-direnç köprüsüyle tam dalga doğrultma
  - Giriş tepe değeri $20$ V olan sinüs; köprünün iki kolunda diyot, iki kolunda $2{,}2\ \text{k}\Omega$ ($A$ ve $B$) direnç, ortada $2{,}2\ \text{k}\Omega$ yük vardır ve $V_o$ yük uçlarından alınır (ekrandan, 00:20:00).
  - Her yarı periyotta bir diyot iletir, öbürü açık devre olur. İleten diyot kısa devre kabul edilince yük bir $2{,}2\ \text{k}\Omega$ ile paralel ($1{,}1\ \text{k}\Omega$) olur ve bu paralel grup öbür $2{,}2\ \text{k}\Omega$ ile seridir.
  - Her iki yarıda da yük üzerindeki gerilimin yönü aynıdır; çıkış tepe değeri $20/3 \approx 6{,}67$ V olan tam dalga doğrultulmuş işarettir (ekrandan, 00:20:00).
  - DC değer (tam dalga): $V_{DC} = 0{,}636\,V_p \approx 6{,}67 \cdot 0{,}636 \approx 4{,}2$ V (ekrandan, 00:20:00). Yarım dalga için katsayı $0{,}318$'dir.
- S3: Zener diyot ve transistörle yük gerilimini sabitleme
  - $V_i = 22$ V, seri $120\ \Omega$; Zener ($8{,}2$ V) $A$ düğümünden silisyum transistörün bazına bağlıdır; transistörün kollektörü aynı düğümdedir, emetörü topraktadır; $R_L = 100\ \Omega$ aynı düğümden toprağa bağlıdır (ekrandan, 00:25:00).
  - $V_L = V_Z + V_{BE} = 8{,}2 + 0{,}7 = 8{,}9$ V; $I_L = 8{,}9/100 = 89$ mA; seri dirençten gelen akım $(22 - 8{,}9)/120 \approx 109$ mA (ekrandan, 00:25:00).
  - Zener ve baz akımı çok küçük olduğu için ihmal edilir: $I_C = I_{AB} - I_L \approx 109 - 89 = 20$ mA.
- S4: Gerilim geri beslemeli (kollektör geri beslemeli) BJT kutuplaması
  - $V_{CC} = 10$ V, $R_C = 4{,}7\ \text{k}\Omega$, kollektörden baza $R_B = 250\ \text{k}\Omega$, $R_E = 1{,}2\ \text{k}\Omega$, $\beta = 90$; giriş ve çıkış $10\ \mu\text{F}$ kondansatörlerle bağlıdır (DC analizde açık devre) (ekrandan, 00:10:00).
  - Çevre denklemi: $10 = 4{,}7\text{k}\cdot I_C + 250\text{k}\cdot I_B + V_{BE} + 1{,}2\text{k}\cdot I_E$ (ekrandan, 00:30:00).
  - $I_B = \dfrac{V_{CC} - V_{BE}}{R_B + \beta(R_C + R_E)} = \dfrac{9{,}3}{781\ \text{k}\Omega} \approx 11{,}91\ \mu\text{A}$; $I_C = \beta I_B \approx 1{,}07$ mA (ekrandan, 00:30:00).
  - $V_{CE} = V_{CC} - I_C(R_C + R_E) = 10 - 1{,}07 \cdot 5{,}9 \approx 3{,}69$ V; $V_C = 10 - 4{,}7\text{k}\cdot I_C \approx 4{,}97$ V; $V_E = V_C - V_{CE} \approx 1{,}28$ V (ekrandan, 00:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- İletimdeki ideal diyot kısa devre gibi düşünülür
  - Devre çözülürken önce hangi diyotun iletimde olduğu bulunur; ileten diyot kısa devre, kesimdeki diyot açık devre olarak çizilip devre sadeleştirilir.
- İdeal diyot ile $0{,}7$ V'luk silisyum diyot farkı
  - S2'de soruda diyotun ideal kabul edilmeyeceği yazıyordu; iletimdeki diyot üzerine $0{,}7$ V düşmesi hesaba katılmalıdır.
- Baz akımının ihmal edilmesi
  - $I_C = \beta I_B$ olduğundan $\beta$ küçük olsa bile baz akımı kollektör akımı yanında çok küçük kalır; $I_E \approx I_C$ alınır.
- Bütün kısa devreyle bağlı uçlar aynı gerilimdedir
  - S3'te $A$, $B$ ve $V_L$ uçları arasında eleman olmadığı için hepsi aynı düğümdür ($8{,}9$ V).

## Kısa Tekrar Notları

- DTL tipi devrede herhangi bir giriş GND ise $Y \approx 0$, $D_3$ ve $T$ kesim, $X = V_{CC}$; bütün girişler $V_{CC}$ ise $D_3$ ve $T$ iletim, $X$ = GND.
- Köprü devresinde ileten diyot kısa devre alınınca yük paralel bir dirençle birleşir; gerilim bölücüyle $V_{o,\max} = 20/3 \approx 6{,}67$ V bulunur.
- Tam dalga doğrultucuda $V_{DC} = 0{,}636\,V_p$, yarım dalgada $V_{DC} = 0{,}318\,V_p$.
- Zener-transistör devresinde $V_L = V_Z + V_{BE}$; $I_C = I_R - I_L$ (Zener/baz akımı ihmal).
- Gerilim geri beslemeli kutuplama: $I_B = (V_{CC} - V_{BE}) / (R_B + \beta(R_C + R_E))$, $V_{CE} = V_{CC} - I_C(R_C + R_E)$.

## Detaylı Açıklamalar

- S1 tablosunun doğru hâli
  - Soruda verilen $X$ sütunu çözümün kontrolüdür: $X = V_{CC}$ ise $T$ kesimde, $X$ = GND ise $T$ iletimdedir.

    | $A$ | $B$ | $D_1$ | $D_2$ | $D_3$ | $T$ | $X$ |
    |---|---|---|---|---|---|---|
    | GND | GND | i | i | k | k | $V_{CC}$ |
    | GND | $V_{CC}$ | i | k | k | k | $V_{CC}$ |
    | $V_{CC}$ | GND | k | i | k | k | $V_{CC}$ |
    | $V_{CC}$ | $V_{CC}$ | k | k | i | i | GND |

  - Ders sonrası not: Hoca ilk üç satırda önce $D_3$ ve $T$'yi iletim olarak işaretledi; bir öğrencinin sorusu üzerine girişlerden birinin GND olmasının baz akımını engellediğini kabul edip $D_3$ ve $T$'nin bu satırlarda kesimde olduğunu söyledi. Tablo verilen $X$ sütunuyla bu düzeltilmiş hâliyle tutarlıdır. <!-- BELİRSİZ: son satırdaki D3 ve T işaretleri karede kesim gibi görünüyor, anlatımda iletime geçtikleri söyleniyor; verilen X = GND iletimi gerektirir -->
  - Bu yapı iki girişli bir NAND kapısı gibi davranır.
- S2'de diyot gerilimi
  - Hoca hem ideal çözümü ($6{,}67$ V) hem de $6{,}67$ V'tan $0{,}7$ V çıkarılarak bulunan $5{,}97$ V'u kabul edilebilir saydı.
  - Ders sonrası not: Diyot iletimde $0{,}7$ V'luk kaynak olarak alınıp düğüm denklemi kurulursa (köprünün yük ile $B$ direncinin birleştiği düğüm gerilimi $V_x$): $(20 - V_x)/2{,}2 = V_x/2{,}2 + (V_x - 0{,}7)/2{,}2$, buradan $V_x = 6{,}9$ V ve $V_o = 6{,}2$ V olur (python ile doğrulandı). Yani $0{,}7$ V doğrudan $6{,}67$'den çıkarılmaz, çünkü diyot yalnız yükün bulunduğu kolda seridir. Buna göre DC değer yaklaşık $0{,}636 \cdot 6{,}2 \approx 3{,}9$ V olur (iletim açısındaki küçük kayıp ihmal edilerek).
- S3'te $I_C$
  - Seri dirençten gelen akım $A$ düğümünde $R_L$, transistör kollektörü ve Zener-baz koluna ayrılır; Zener akımı baz akımına eşittir ve çok küçüktür. Bu yüzden $\beta$ verilmeden $I_C \approx 20$ mA bulunabilir.
- S4'te gerilimler
  - $R_C$'den geçen akım aslında $I_C + I_B$'dir; $I_B$ çok küçük olduğundan $I_C$'ye eşit alınır.
  - Sırasıyla $I_B$, $I_C$, $V_{CE}$, $V_C$ ve $V_E = V_C - V_{CE}$ bulunur. Python kontrolü: $I_B \approx 11{,}91\ \mu$A, $I_C \approx 1{,}07$ mA, $V_{CE} \approx 3{,}69$ V, $V_C \approx 4{,}97$ V, $V_E \approx 1{,}28$ V.
  - Bu soru derste anlatılan "DC Bias with Voltage Feedback" yapısının $R_E$'li hâlidir; soru setinde $R_E$'siz benzer bir örnek de vardır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
