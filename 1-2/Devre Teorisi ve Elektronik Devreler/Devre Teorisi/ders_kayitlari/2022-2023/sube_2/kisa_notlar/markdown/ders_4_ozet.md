# Ders 4 Çalışma Özeti

## Genel Konular

- Köprü (bridge) devreleri
  - Dört dirençten ($R_A, R_B, R_C, R_D$) oluşan bir denge devresidir. Orta uçlar C ve D arasındaki $V_{CD}$ gerilimi ölçülür (ekrandan, 00:10:00).
  - Slayttaki durum: $R_A = R_B = R_C = R_D$ ise $V_{CD} = 0$ V olur.
  - Algılayıcı (sensör) devrelerinde dirençlerden biri (genelde $R_D$) sıcaklık, basınç, ışık gibi bir büyüklükle değişir. Denge bozulunca $V_{CD}$ sıfırdan farklı olur ve bu gerilim o büyüklüğün fonksiyonu olur.
  - Örnek kullanım: bir klimanın belirli bir sıcaklıkta çalışmaması için köprünün o sıcaklıkta dengede kalacak şekilde ayarlanması.
  - Y ve Δ yapıları da köprü düzeninde kullanılabilir; amaç yine iki taraftaki eşdeğer direncin eşit olup $V_{CD}$'nin sıfır olmasıdır.
- Matematiksel ön bilgi: doğrusal denklem sistemleri
  - Yerine koyma (substitution): bir denklemde bir bilinmeyen yalnız bırakılır, öbür denklemde yerine konur.
  - Determinant (Cramer) yöntemi (ekrandan, 00:20:00): $D = a_1b_2 - a_2b_1$, $D_x = c_1b_2 - c_2b_1$, $D_y = a_1c_2 - a_2c_1$, $x = D_x/D$, $y = D_y/D$.
  - Üç bilinmeyende ilk iki sütun sağa tekrar yazılır, köşegen çarpımları artı ve eksi işaretle toplanır (Sarrus kuralı).
  - Devre simülasyon yazılımları da çözümü bu tür matris yöntemleriyle yapar.
- Düğüm (nodal) analizi
  - KCL'ye dayanır. İlk sonuç düğüm gerilimleridir (referansa göre), ikinci sonuç akımlardır (ekrandan, 00:25:00).
  - Düğüm gerilimleri, dirençlerin üzerine düşen gerilimlerle aynı şey değildir.
  - Bir direnç akımı iki uç düğüm gerilimiyle yazılır: $I = \dfrac{V_A - V_B}{R}$ (akım A'dan B'ye kabul edilirse).
  - Yedi adım: referans seç, düğümleri etiketle, akımları etiketle, KCL yaz, Ohm yasasıyla akımları düğüm gerilimleriyle yaz, düğüm gerilimlerini çöz, akımları hesapla (ekrandan, 00:45:00).
- Süper düğüm (supernode)
  - İki ucu da referansa bağlı olmayan "yüzen" gerilim kaynağının akımı Ohm yasasıyla yazılamaz (ekrandan, 01:05:00).
  - Çözüm: kaynağın iki ucundaki düğüm tek düğüm gibi ele alınır, kaynak bağıntısı ($v_c = v_b + V_2$) ek denklem olarak kullanılır.
- Çevre (mesh) analizi
  - KVL'ye dayanır: bir çevredeki gerilimlerin cebirsel toplamı sıfırdır.
  - Her çevreye bir çevre akımı tanımlanır; bütün çevre akımları aynı yönde (örneğin saat yönünde) alınır.
  - Ortak koldaki direncin gerilimi iki çevre akımının farkıyla yazılır: $(i_1 - i_2)R$ (ekrandan, 01:40:00).
- Süper çevre (supermesh)
  - Bir akım kaynağının gerilimi KVL'de yazılamaz. Akım kaynağı ortak koldaysa iki çevre birleştirilip tek KVL yazılır; kaynak bağıntısı ($i_1 - i_3 = 7$ A) ek denklem olur (ekrandan, 02:05:00).
  - Akım kaynağı yalnız bir çevrenin dış kolundaysa o çevrenin akımı doğrudan bilinir ($i_4 = -8$ A gibi) (ekrandan, 02:15:00).
- Düğüm ve çevre analizinin karşılaştırılması
  - Aynı devre iki yöntemle çözüldü; iki yöntem de aynı akımı ($i_x = 2{,}79$ A) verdi (ekrandan, 02:15:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Akım yönü baştan keyfi seçilir
  - Sonuç negatif çıkarsa çözüm yanlış değildir; akımın gerçek yönü kabul edilenin tersidir. Önemli olan denklemlerin seçilen yöne uygun yazılmasıdır.
- Düğüm analizi KCL, çevre analizi KVL kullanır
  - Düğüm analizinde bilinmeyenler düğüm gerilimleri, çevre analizinde çevre akımlarıdır.
- Referans noktası seçimi
  - Referansı gerilim kaynağının bir ucuna almak bir düğüm gerilimini doğrudan verir ($V_1 = V_{in}$). Ortadaki ortak düğümü referans almak birçok terimi sadeleştirir.
- Süper düğüm ve süper çevre önemli konulardır
  - Gerilim kaynağı iki düğüm arasında kalınca akımı, akım kaynağı bir kolda kalınca gerilimi yazılamaz. Bu yüzden ek kısıt denklemi kullanılır.
- Çevre analizinde işaret tutarlılığı
  - Ortak koldaki terim $-3(i_1 - i_2)$ ya da $3(i_2 - i_1)$ yazılabilir; ikisi aynıdır. Ama parantezin içi değiştirilirse önündeki işaret de değiştirilmelidir.
- Örnekleri evde sonuca bakmadan yeniden çözmek
  - Özellikle bağımlı kaynaklı süper düğüm örneği.

## Kısa Tekrar Notları

- Dengedeki köprüde $V_{CD} = 0$; sensörlü köprüde $V_{CD}$ ölçülen büyüklüğe bağlıdır.
- Cramer: $x = D_x / D$, $y = D_y / D$.
- Düğüm analizi: referans, etiket, KCL, $I = (V_A - V_B)/R$, çöz, akımları bul.
- Akım kaynaklı iki düğümlü örnek: $v_1 = v_2 = 20$ V, 15 Ω'dan akım geçmez.
- Bağımlı kaynaklı süper düğüm örneği: $v_1 = -12$, $v_2 = -4$, $v_3 = 0$, $v_4 = -2$ V.
- Çevre analizi: aynı yönde çevre akımları, her çevreye KVL, ortak kolda akım farkı.
- 42 V / 10 V örneği: $i_1 = 6$ A, $i_2 = 4$ A, 3 Ω'dan 2 A.
- 2 V kaynak örneği: $i_1 = 43/38 \approx 1{,}132$ A, $i_2 = -2/19 \approx -0{,}105$ A.
- Süper çevre örneği: $i_1 = 9$ A, $i_2 = 2{,}5$ A, $i_3 = 2$ A.
- Negatif sonuç = ters yön.

## Detaylı Açıklamalar

- **Köprü devresi.** Dört direnç elmas biçiminde bağlanır; üst ve alt uçlara besleme, orta uçlar C ve D arasına ölçüm konur. Slayttaki koşulda dört direnç eşitse C ve D aynı potansiyelde olur ve $V_{CD} = 0$ V çıkar. Sensörlü uygulamada bir direnç (genelde $R_D$) sıcaklık, basınç ya da ışıkla değişir; denge bozulunca $V_{CD}$ oluşur ve bu gerilim bir kontrol devresini (örneğin klimayı) çalıştırabilir. Slaytta bu ölçümün tam dalga doğrultucu devrelerinde de kullanıldığı yazıyor (ekrandan, 00:10:00).
  - Ders sonrası not: Dengenin genel koşulu dört direncin eşit olması değil, oranların eşit olmasıdır ($R_A/R_C = R_B/R_D$, büyük olasılıkla slayttaki etiketlemeye göre). Eşit dirençler bu koşulun özel bir durumudur.
- **Determinant yöntemi.** İki denklem $a_1x + b_1y = c_1$, $a_2x + b_2y = c_2$ matris biçiminde yazılır. Ana determinant $D$ yalnız katsayılardan oluşur. $D_x$ için $x$'in katsayı sütunu sağ taraf ($c$) sütunuyla, $D_y$ için $y$'nin sütunu $c$ sütunuyla değiştirilir (ekrandan, 00:20:00). Üç bilinmeyende ilk iki sütun sağa tekrar yazılır, sol üstten sağ alta giden üç köşegen artı, sağ üstten sol alta giden üç köşegen eksi işaretle toplanır.
  <!-- BELİRSİZ: Hoca 3x3 determinant terimlerini sözlü sayarken bazı terimler altyazıda bozuk; o anın karesi yok. Yukarıdaki genel Sarrus kuralı yazıldı. -->
- **Düğüm analizi örneği (Örnek 01).** 10 V kaynak, $R_1 = 9$ kΩ, $R_2 = 2$ kΩ, $R_6 = 7$ kΩ; $R_3$, $R_4 + R_5$ koluna paraleldir (ekrandan, 00:30:00 ve 00:35:00). KCL denklemleri $I_1 = I_2$, $I_2 = I_3 + I_4$, $I_4 = I_5$, $I_6 = I_3 + I_5$ olarak yazıldı. Akımlar düğüm gerilimleriyle $I_1 = (10 - V_2)/9\text{k}$, $I_2 = (V_2 - V_3)/2\text{k}$, $I_6 = V_5/7\text{k}$ gibi ifade edilir. Sonuçlar: $V_2 = 5{,}55$ V, $V_3 = 4{,}56$ V, $V_4 = 3{,}74$ V, $V_5 = 3{,}46$ V, ana kol akımı yaklaşık 495 µA.
  <!-- BELİRSİZ: R3, R4, R5 değerleri karelerde okunmadı. Sonuçlarla tutarlı değerler büyük olasılıkla R3 = 5 kΩ, R4 = 3 kΩ, R5 = 1 kΩ (python ile geri hesaplandı). -->
- **Akım kaynaklı örnek (Örnek 02).** 2 A ve 4 A kaynaklar, 7 Ω ve 3 Ω seri (10 Ω), 5 Ω ve aradaki 15 Ω (ekrandan, 00:55:00). Denklemler $2 = v_1/10 + (v_1 - v_2)/15$ ve $4 = v_2/5 + (v_2 - v_1)/15$; düzenlenince $5v_1 - 2v_2 = 60$, $-v_1 + 4v_2 = 60$. Cramer ile $D = 18$, $D_{v_1} = D_{v_2} = 360$, $v_1 = v_2 = 20$ V. Potansiyel fark olmadığı için 15 Ω'dan akım geçmez.
- **Süper düğüm.** Slayttaki devrede $V_2$ bataryasının iki ucu da referansa bağlı değildir. b düğümünde KCL yazılırken $i_{V_2}$ bilinmez (ekrandan, 01:05:00). $v_c = v_b + V_2$ kullanılarak $R_1$ akımı $\dfrac{V_1 - (v_b + V_2)}{R_1}$ olur ve denklem $\dfrac{V_1 - v_b}{R_2} - \dfrac{v_b}{R_3} + \dfrac{V_1 - (v_b + V_2)}{R_1} = 0$ biçimini alır.
  - Ders sonrası not: Hoca bu işlemi zaman zaman "süperpozisyon" diye andı; doğru terim süper düğümdür. Süperpozisyon ayrı bir yöntemdir.
- **Bağımlı kaynaklı süper düğüm (Örnek 03).** 12 V kaynak $v_1$ ile referans arasında ters bağlıdır, $v_1 = -12$ V. $v_3$ ile $v_4$ arasında $0{,}2v_y$ bağımlı gerilim kaynağı vardır, $v_3 - v_4 = 0{,}2v_y = 0{,}2(v_4 - v_1)$. $0{,}5v_x$ bağımlı akım kaynağı referanstan $v_3$'e akım verir, $v_x = v_2 - v_1$ (ekrandan, 01:10:00 ve 01:35:00). $v_2$ için $14 = \dfrac{v_2 - v_1}{0{,}5} + \dfrac{v_2 - v_3}{2}$; süper düğüm için $0{,}5v_x = \dfrac{v_3 - v_2}{2} + \dfrac{v_4}{1} + \dfrac{v_4 - v_1}{2{,}5}$. Sonuç: $v_1 = -12$, $v_2 = -4$, $v_3 = 0$, $v_4 = -2$ V (python ile doğrulandı).
- **Çevre analizi örneği (Örnek 04).** 12 V; 4 kΩ, 8 kΩ, 1 kΩ dış kolda, 5 kΩ ortak kolda, 6 kΩ ve 3 kΩ ikinci çevrede (ekrandan, 01:45:00). Denklemler (mA, kΩ): $18i_1 - 5i_2 = 12$, $5(i_1 - i_2) = 9i_2$. Sonuç $i_1 \approx 0{,}740$ mA, $i_2 \approx 0{,}264$ mA. Gerilimler 2,96; 5,92; 2,39; 1,59; 0,804; 0,740 V (slayt tablosu) ve $12 = 2{,}96 + 5{,}92 + 2{,}39 + 0{,}74$.
  - Ders sonrası not: Python ile 5 kΩ gerilimi 2,38 V, 3 kΩ gerilimi 0,793 V çıkıyor; slayttaki 2,39 ve 0,804 değerleri büyük olasılıkla yuvarlama farkıdır. Slayt tablosunda ilk satır $V_{R1} = i_1R_2$ yazılmış; doğrusu $i_1R_1$ (4 kΩ) olmalı.
- **Örnek 05.** $-42 + 6i_1 + 3(i_1 - i_2) = 0$ ve $-3(i_1 - i_2) + 4i_2 - 10 = 0$; yani $9i_1 - 3i_2 = 42$, $-3i_1 + 7i_2 = 10$ (ekrandan, 01:55:00). $D = 54$, $D_{i_1} = 294 + 30 = 324$, $i_1 = 6$ A, $i_2 = 4$ A. 3 Ω'dan yukarıdan aşağı 2 A geçer.
  - Ders sonrası not: Hoca $D_{i_1}$'i önce $294 - 30 = 264$ hesapladı, bir öğrencinin uyarısıyla $+30$ olarak düzeltti.
- **Örnek 06.** 5 V, 4 Ω, 2 Ω + 2 V (ortak kol), 5 Ω, 1 V. $6i_1 - 2i_2 = 7$, $-2i_1 + 7i_2 = -3$; $i_1 = 43/38 \approx 1{,}132$ A, $i_2 = -2/19 \approx -0{,}105$ A (ekrandan, 02:00:00). 2 V kaynaktan geçen akım $1{,}132 + 0{,}105 \approx 1{,}237$ A'dir; akım kaynağın + ucundan çıktığı için kaynak güç verir.
  - Ders sonrası not: Hoca gücü yaklaşık 2,4 W dedi; $2 \times 1{,}237 \approx 2{,}47$ W'tır.
- **Süper çevre (Örnek 07).** 7 V, 7 A akım kaynağı 1. ve 3. çevrenin ortak kolunda (ekrandan, 02:05:00). Süper çevre: $-7 + 1(i_1 - i_2) + 3(i_3 - i_2) + 1i_3 = 0$; çevre 2: $-i_1 + 6i_2 - 3i_3 = 0$; kısıt: $i_1 - i_3 = 7$. Sonuç $i_1 = 9$ A, $i_2 = 2{,}5$ A, $i_3 = 2$ A.
- **Karşılaştırma örneği.** 100 V, 8 Ω, 4 Ω, 2 Ω ($i_x$), 3 Ω, 10 Ω, 5 Ω ve $v_3$'ten $v_2$'ye 8 A kaynak (ekrandan, 02:10:00). Düğüm analiziyle $v_1 \approx 25{,}89$ V, $v_2 \approx 20{,}31$ V, $i_x = (v_1 - v_2)/2 \approx 2{,}79$ A. Çevre analiziyle $i_4 = -8$ A ve $12i_1 - 4i_2 = 100$, $-4i_1 + 9i_2 - 3i_3 = 0$, $-3i_2 + 18i_3 = -80$; $i_2 = i_x \approx 2{,}79$ A (ekrandan, 02:15:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
