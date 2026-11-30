# Ders 17 Çalışma Özeti

## Genel Konular

- İşlemsel kuvvetlendirici (op-amp) tanımı
  - Op-amp, girişteki gerilimi çıkışta yüksek kazançla veren bir devre elemanıdır. Teoride sonsuz kazanç sunabilir, pratikte kazanç belli kriterlere (özellikle besleme gerilimlerine) bağlıdır.
  - İç yapısında transistörler (ileri yapılarda FET/MOSFET) ve dirençler bulunur; derste kılıf düzeyinde ele alınır.
  - Kullanım alanları (ekrandan, 00:10:00): ses yükselteçleri (amfi; telefon, bilgisayar, müzik çalar hoparlör ve mikrofon devreleri), enstrümantasyon yükselteçleri (EKG, EEG gibi biyomedikal sinyaller, kalp monitörü, oksijen sensörü), güç yükselteçleri, analog bilgisayarlar (integral alıcı, türev alıcı, toplayıcı ve çarpıcıların birleşimi).
  - Op-amp girişteki gürültüyü de yükseltir; filtre devresi iyi değilse dikkatli kullanılmalıdır.
- Kazanç kavramı
  - Kazanç $A = V_o / V_{in}$ olarak tanımlanır. 2 V'u $-5$ V yapan devre de yükselteçtir: eksi işaret sinyalin küçüldüğünü değil, yönünün (fazının) değiştiğini gösterir.
  - Birden küçük katsayılar (ör. 1 V girişten 0,3 V çıkış) da kazanç olarak adlandırılır.
- Op-amp uçları (ekrandan, 00:15:00)
  - Evirmeyen giriş (non-inverting, $+$, pin 3), eviren giriş (inverting, $-$, pin 2), pozitif besleme ($V+$, pin 4), negatif besleme ($V-$, pin 11), çıkış (pin 1).
  - Negatif beslemeye illa negatif gerilim verilmez; örneğin 0 V verilebilir. Besleme uçları çıkışın alabileceği en düşük ve en yüksek değeri, yani referans aralığını belirler.
- Op-amp eşdeğer devresi (ekrandan, 00:20:00)
  - Girişler arasında $R_i$ giriş direnci, çıkışta $R_o$ çıkış direnci ve gerilim kontrollü gerilim kaynağı $A v_d$ vardır; $v_d = v_2 - v_1$, $A$ açık çevrim gerilim kazancıdır.
  - Çıkış tarafında KVL: $A v_d - R_o i = v_o$ (eğer $i$ çıkıştan dışarı akıyorsa).
  - Kazancı büyütmek için $R_i$ çok büyük (ideal: sonsuz, açık devre), $R_o$ çok küçük (ideal: sıfır, kısa devre) olmalıdır.
  - Pratikte $R_i$ megaohm, hatta gigaohm mertebesinde; $R_o$ çok küçüktür. <!-- BELİRSİZ: altyazıda R_o için "birkaç mil ohmluk" geçiyor; birim (ohm/miliohm) net değil. -->
  - Pratikte kazanç $10^5$'ten (bazılarında $10^3$'ten) çok daha büyük değerlere kadar çıkabilir; besleme genelde en çok $\pm 30$ V'tur.
- İdeal op-amp kuralları
  - Kural 1: Op-amp girişlerine akım girmez: $i_1 = i_2 = 0$.
  - Kural 2: Giriş uçları arasında gerilim farkı yoktur: $v_1 = v_2$ ($V_N = V_P$).
  - Aksi belirtilmedikçe sorular ideal op-amp ile çözülür.
- Besleme sınırı ve doyum (gerilim transfer karakteristiği, ekrandan, 00:30:00)
  - Op-amp yoktan var etmez: çıkış $-V_{CC}$ ile $+V_{CC}$ arasında kalır. $A v_d$ beslemeyi aşarsa çıkış besleme değerine sabitlenir (pozitif/negatif doyum). Doğrusal bölgenin eğimi kazançtır.
- Açık çevrim kullanım: gerilim karşılaştırıcı (comparator)
  - Geri besleme yoktur. Eviren girişteki gerilim büyükse çıkış negatif beslemeye, evirmeyen girişteki büyükse pozitif beslemeye gider; eşitse (ideal) çıkış 0'dır.
- Kapalı çevrim (geri beslemeli) kullanım
  - Çıkış girişe geri beslenir; dirençlerin oranlarıyla ayarlanabilir kazanç elde edilir.
  - Eviren yükselteç: $A = -R_f/R_1$.
  - Evirmeyen yükselteç: $A = 1 + R_f/R_1$.
  - Gerilim izleyici: direnç yok, $v_o = v_s$, kazanç 1.
  - Toplayıcı (eviren): $-v_o/R_f = \sum v_k/R_k$.
  - Fark alıcı (çıkarıcı): bir giriş eviren, bir giriş evirmeyen uçta.
  - Kaskad bağlantı: toplam kazanç, kat kazançlarının çarpımı.
- İdeal olmayan op-amp ile kapalı çevrim kazancı (ekrandan, 00:40:00)
  - $R_i$ ve $R_o$ hesaba katılarak altı denklem yazılır ve $V_o/V_s$ çözülür; slayttaki sonuç $V_o/V_s = (-R_f/R_1)\{Ab/[1+Ab]\}$, $b = R_1/(R_1+R_f)$.
- Diğer kazanç türleri
  - Gerilim kazancı (çıkış gerilimi/giriş gerilimi), akım kazancı (çıkış akımı/giriş akımı), geçiş direnci kazancı (çıkış gerilimi/giriş akımı), geçiş iletkenliği kazancı (çıkış akımı/giriş gerilimi). Op-amp'ta genelde gerilim kazancına bakılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Formüller ezberlenmemeli, çıkarılışı anlaşılmalı
  - Op-amp'ın iki girişine de geri besleme yapılabilir; farklı yapılarda aynı iki kuralla (akım girmez, uç gerilimleri eşit) KCL yazılarak kazanç bulunur. Diyotta olduğu gibi mantık önemlidir.
- İdeal op-amp'ın iki kuralı
  - Sorular bu iki kuralla çözülür: $i_1 = i_2 = 0$ ve $v_1 = v_2$.
- İdeal ile ideal olmayanın farkı küçüktür ama hassas sistemlerde önemlidir
  - Örneğin kazanç birinde 4, ötekinde 3,95 çıkabilir; 100 V girişte 400 V ile 395 V arasındaki 5 V'luk fark hassas sistemlerde önemli olabilir. İdeal olmayan durumdaki altı denklemin nereden geldiği bilinmelidir.
- Besleme sınırı
  - Kazanç ne olursa olsun çıkış besleme gerilimlerini aşamaz (ör. 5 mV girişten 500 V elde edilemez).
- Eksi işaret faz/yön değişimini gösterir, küçüklüğü değil.

## Kısa Tekrar Notları

- İdeal op-amp: $R_i = \infty$, $R_o = 0$, $A \to \infty$; $i_1 = i_2 = 0$, $v_1 = v_2$.
- Gerçek op-amp eşdeğeri: $v_d = v_2 - v_1$, $v_o = A v_d - R_o i$.
- Çıkış $[V-, V+]$ aralığında doyar.
- Karşılaştırıcı: açık çevrim; büyük olan girişin tarafındaki besleme çıkışa gelir.
- Eviren: $A = -R_f/R_1$ (1 kΩ, 10 kΩ ile $-10$).
- Evirmeyen: $A = 1 + R_f/R_1$ (1 kΩ, 10 kΩ ile $+11$).
- Gerilim izleyici: $A = 1$.
- Toplayıcı: akımlar toplanır, gerilimler doğrudan toplanmaz.
- Fark alıcıda evirmeyen uç gerilimi önce gerilim bölücüyle bulunur.
- Kaskad: $A_{genel} = A_1 A_2$.
- Gerçek op-amp: $V_o/V_s = (-R_f/R_1)\,Ab/(1+Ab)$, $b = R_1/(R_1+R_f)$.
- dB: $10\log(P/P_{ref})$ ya da $20\log(V/V_{ref})$; $20\log A = 100$ ise $A = 10^5$ (ekrandan, 00:25:00).

## Detaylı Açıklamalar

- **Eşdeğer devre ve ideallik.** Op-amp'ın içinde, girişler arasındaki $v_d$ farkını $A$ katı kadar çıkışa yansıtan bir gerilim kontrollü gerilim kaynağı modellenir. $A$ elemanın üretim spesifikasyonuyla gelir, değiştirilemez; kazancı etkileyen asıl büyüklük $v_d$'dir. $v_d$'nin oluşması $R_i$ üzerindedir; $R_i$ büyüdükçe girişe sızan akım azalır. Çıkışta ise $R_o$ üzerinde düşen $R_o i$ gerilimi $A v_d$'den eksilir, bu yüzden $R_o$ küçük olmalıdır. İdeal kabulde $R_i$ açık devre, $R_o$ kısa devre alınır; bu, diyotta 0,7 V eşiğini yok saymaya benzer bir kabuldür.
- **Karşılaştırıcı örnekleri.** Evirmeyen uç topraklı, eviren uçta $V_s$, besleme $\pm 18$ V: $V_s > 0$ ise $v_o = -18$ V; $V_s < 0$ (ör. $-2$ V) ise $v_o = +18$ V; $V_s = 0$ ise $v_o = 0$. İkinci örnekte evirmeyen uçta $V_2 = 5$ V, eviren uçta $V_s$, besleme (hocanın seçtiği) $\pm 30$ V: $V_s = 0$ için $+30$ V, $V_s = 5$ V için 0 V, $V_s = 6$ V için $-30$ V.
- **Eviren yükseltecin çıkarılışı (ekrandan, 00:35:00).** $v_2 = 0$ olduğundan $v_1 = 0$. $i_s = (V_s - 0)/R_1$, $i_f = (0 - V_o)/R_f$; $i_s = i_f$ ile $V_s/R_1 = -V_o/R_f$, buradan $A = V_o/V_s = -R_f/R_1$. Eksi işaret girişin eviren uca bağlı olmasından gelir.
- **Eviren yükselteç sayısal (ekrandan, 01:05:00).** $R_1 = 1$ kΩ, $R_f = 10$ kΩ, $V+ = 15$ V, $V- = -10$ V; $A = -10$. 1 V girişte $-10$ V; 1,1 V girişte $-11$ V olamaz, çıkış $-10$ V'ta kalır. Negatif girişte ör. $-1,2$ V için $+12$ V; çıkış $+15$ V'u geçemez.
- **Evirmeyen yükselteç (ekrandan, 01:10:00).** $v_1 = v_2 = V_s$. $i_s = (0 - V_s)/R_1$, $i_f = (V_s - V_o)/R_f$; eşitlikten $V_o/V_s = 1 + R_f/R_1 = 11$. Aynı beslemelerle: 0 V → 0 V; 0,5 V → 5,5 V; 1,6 V → 17,6 V olamaz, $+15$ V; $-0,9$ V → $-9,9$ V; $-1,01$ V → $-11,11$ V olamaz, $-10$ V.
- **Gerilim izleyici.** Çıkış doğrudan eviren uca bağlıdır; KVL ile $V_s = V_o$. Hocaya göre filtre devrelerinde, gürültüden arındırma amacıyla kullanılır.
- **Toplayıcı.** Eviren uç sanal 0 V'tadır, girişe akım girmez; $i_A + i_B + i_C = i_f$. Hocanın örneğinde $R_f = 10$ kΩ ve $1/5$, $3/2$, $-2/4$ terimleriyle $-V_o/10\text{k} = 1/5\text{k} + 3/2\text{k} - 2/4\text{k}$, $V_o = -12$ V. <!-- BELİRSİZ: toplayıcı devresinin karesi yok; giriş gerilimleri ve dirençleri altyazıdaki oranlardan (1 V/5 kΩ, 3 V/2 kΩ, -2 V/4 kΩ) çıkarıldı. -->
- **Fark alıcı (ekrandan, 01:15:00).** $V_A = 2$ V, $R_A = 6$ kΩ, $V_B = 3$ V, $R_B = 8$ kΩ, $R_C = 4$ kΩ, $R_f = 30$ kΩ. Evirmeyen uç: 3 V, 8 kΩ ve 4 kΩ'a bölünür; 4 kΩ'da 1 V. $v_1 = 1$ V; $(2-1)/6\text{k} = (1 - V_o)/30\text{k}$, $V_o = -4$ V. Slayttaki genel formül: $V_o = \frac{R_f}{R_A}\frac{1+R_A/R_f}{1+R_B/R_C}V_B - \frac{R_f}{R_A}V_A$.
- **Kaskad örnek.** Birinci kat evirmeyen ($R_1 = 5$, $R_{f1} = 15$; $A_1 = 1 + 15/5 = 4$), ikinci kat eviren ($R_2 = 2$ kΩ, $R_{f2} = 8$ kΩ; $A_2 = -4$). 2 V giriş → 8 V → $-32$ V; $A_{genel} = -16$. <!-- BELİRSİZ: kaskad devresinin karesi yok; değerler altyazıdan. -->
- **İdeal olmayan op-amp (ekrandan, 00:40:00).** Denklemler: (1) $i_s = i_1 + i_f$; (2) $i = i_f$; (3) $-i_1 = i_2$; (4) $v_d = v_2 - v_1 = R_i(-i_1) = R_i i_2$; (5) $V_o = A v_d - R_o(-i)$; (6) $V_s = R_1 i_s - v_d$; ayrıca $V_s = R_1 i_s + R_f i_f + V_o$. Bunlar $V_o/V_s$ biçiminde düzenlenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
