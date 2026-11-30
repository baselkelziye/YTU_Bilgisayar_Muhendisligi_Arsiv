# Ders 25 Çalışma Özeti

## Genel Konular

- FET ile BJT arasındaki temel fark (tekrar)
  - BJT akım kontrollüdür: küçük taban akımı $I_B$, $I_C = \beta I_B$ ilişkisiyle kolektör akımını belirler; $I_C \approx I_E$ ve silisyum transistörde $V_{BE} \approx 0{,}7$ V kabul edilir.
  - FET (JFET, D-tipi MOSFET, E-tipi MOSFET) gerilim kontrollüdür: drain akımı $I_D$, gate-source gerilimi $V_{GS}$ ile kontrol edilir. Gate akımı $I_G = 0$ kabul edildiğinden $I_D = I_S$ olur.
- JFET ve D-tipi MOSFET transfer eğrisi (Shockley denklemi)
  - $I_D = I_{DSS}\left(1 - \dfrac{V_{GS}}{V_P}\right)^2$ (ekrandan, 00:15:00).
  - $V_{GS} = 0$ iken $I_D = I_{DSS}$ (doyma akımı); $V_{GS} = V_P$ iken $I_D = 0$ (kanal kapanır).
  - Kestirme noktalar: $V_{GS} = V_P/2 \Rightarrow I_D = I_{DSS}/4$; $I_D = I_{DSS}/2 \Rightarrow V_{GS} \approx 0{,}3V_P$.
  - D-tipi MOSFET pozitif $V_{GS}$ ile de çalışır; bu bölgede parantez içi 1'den büyük olduğu için akım karesel olarak hızla artar.
- E-tipi MOSFET transfer eğrisi
  - $V_{GS}$ eşik gerilimi $V_{GS(Th)}$'yi geçmeden akım akmaz.
  - $I_D = k\,(V_{GS} - V_{GS(Th)})^2$, $k = \dfrac{I_{D(on)}}{(V_{GS(on)} - V_{GS(Th)})^2}$ (ekrandan, 00:15:00).
  - $k$ için veri katalogundan (datasheet) $I_{D(on)}$ ve $V_{GS(on)}$ okunur.
- Q noktasının grafik yöntemle bulunması
  - Önce FET'in transfer eğrisi çizilir, sonra devre denkleminden elde edilen kutuplama doğrusu çizilir; ikisinin kesişimi $(V_{GSQ}, I_{DQ})$ noktasıdır.
  - Q noktası bulunduktan sonra $V_D$, $V_S$, $V_{DS}$, $V_{DG}$ gibi büyüklükler KVL ile hesaplanır.
- Kutuplama devreleri (FET Bias Configurations tablosu, ekrandan, 01:10:00)
  - Sabit kutuplama: $V_{GSQ} = -V_{GG}$, $V_{DS} = V_{DD} - I_D R_D$.
  - Kendinden kutuplama: $V_{GS} = -I_D R_S$ (doğru orijinden geçer), $V_{DS} = V_{DD} - I_D(R_D + R_S)$.
  - Gerilim bölücü: $V_G = \dfrac{R_2 V_{DD}}{R_1 + R_2}$, $V_{GS} = V_G - I_D R_S$.
  - Ortak gate: $V_{GS} = V_{SS} - I_D R_S$, $V_{DS} = V_{DD} + V_{SS} - I_D(R_D + R_S)$.
  - $V_{GSQ} = 0$ devresi: $I_{DQ} = I_{DSS}$.
  - E-tipi MOSFET geri beslemeli devre: $R_G$ üzerinden akım akmadığı için $V_{GS} = V_{DS} = V_{DD} - I_D R_D$.
- BJT ve FET'in birlikte kullanıldığı (hibrit) devre
  - FET'in Q noktasından $I_D$ bulunur; seri bağlı olduğu için $I_D = I_C \approx I_E$ alınır, $I_B = I_C/\beta$ ile taban tarafı çözülür.

## Hocanın Özellikle Vurguladığı Kısımlar

- FET ile BJT farkı
  - BJT'de akım akımı, FET'te gerilim ($V_{GS}$) akımı kontrol eder; hoca bu farkın "gözü kapalı" bilinmesi gerektiğini söyledi.
- Sembolleri tanımak
  - Soruda FET'in türü (JFET, D-tipi, E-tipi) her zaman yazılmayabilir; türü devre sembolünden anlamak gerekir. E-tipi MOSFET sembolünde kanal kesik çizilir.
- Transfer eğrisini özenle çizmek
  - Q noktası grafikten okunduğu için eğri kötü çizilirse sonuç çok farklı çıkar (örneğin 2,4 yerine 1,7). Yalnız 4 nokta değil, formülden 7-9 nokta örneklemek önerildi.
- Transfer eğrisi devreye değil FET'e aittir
  - Eğri FET'in saf karakteristiğidir; devre dirençleri ve kaynaklar yalnız kutuplama doğrusunu belirler.
- Q noktası doğrudan atanabilen durumlar
  - Kaynak (source) direnci yoksa (sabit kutuplama) $V_{GS}$ doğrudan bilinir, kesişim aramaya gerek kalmaz.

## Kısa Tekrar Notları

- $I_G = 0 \Rightarrow I_D = I_S$.
- Shockley: $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$; JFET ve D-tipi MOSFET için aynı.
- $V_P/2 \to I_{DSS}/4$, $0{,}3V_P \to I_{DSS}/2$.
- E-tipi: $I_D = k(V_{GS} - V_{GS(Th)})^2$; $k$ datasheet'teki $(V_{GS(on)}, I_{D(on)})$ çiftinden bulunur.
- Kutuplama doğrusu için iki uç: $I_D = 0$ ve $V_{GS} = 0$ koy.
- Kendinden kutuplamada doğru orijinden başlar; gerilim bölücüde $V_{GS}$ ekseninde $V_G$'den, $I_D$ ekseninde $V_G/R_S$'den geçer.
- Q noktasından sonra: $V_D = V_{DD} - I_D R_D$, $V_S = I_D R_S$, $V_{DS} = V_D - V_S$, $V_{DG} = V_D - V_G$.
- P kanallı FET'te gerilim yönleri ve işaretler ters döner; transfer eğrisi sağ tarafa çizilir.

## Detaylı Açıklamalar

- **JFET transfer eğrisi örneği** (ekrandan, 00:30:00): $I_{DSS} = 12$ mA, $V_P = -6$ V. Uç noktalar $(0\text{ V}, 12\text{ mA})$ ve $(-6\text{ V}, 0)$. $V_{GS} = -3$ V'ta $I_D = 3$ mA, $I_D = 6$ mA için $V_{GS} \approx -1{,}8$ V. Hoca ek noktalar da hesapladı: $V_{GS} = -1$ V için $I_D = 12 \cdot 25/36 \approx 8{,}33$ mA, $V_{GS} = -4$ V için $I_D = 12 \cdot 4/36 \approx 1{,}33$ mA.
- **D-tipi MOSFET örneği** (00:32:47): $I_{DSS} = 10$ mA, $V_P = -4$ V. Negatif bölge JFET gibi çizilir. $V_{GS} = +1$ V için $I_D = 10(1 + 1/4)^2 = 15{,}625$ mA; pozitif bölgede eğri hızla yükselir.
- **E-tipi MOSFET ve datasheet** (ekrandan, 00:35:00): 2N4351 n kanallı E-tipi MOSFET'in katalogunda "On-State Drain Current" satırından $V_{GS} = 10$ V'ta $I_{D(on)} = 3$ mA okunur. Soruda $V_{GS(Th)} = 3$ V verildiğinden $k = 3/(10-3)^2 \approx 0{,}061$ mA/V$^2$. $V_{GS} = 5$ V için $I_D \approx 0{,}061 \cdot 4 \approx 0{,}245$ mA; $V_{GS} = 8$ V için $\approx 1{,}53$ mA (python ile kontrol edildi).
- **Sabit kutuplamalı JFET** (ekrandan, 00:40:00): $V_{DD} = 16$ V, $R_D = 2$ k$\Omega$, $R_G = 1$ M$\Omega$, $V_{GG} = 2$ V, $I_{DSS} = 10$ mA, $V_P = -8$ V. $V_{GSQ} = -2$ V, $I_{DQ} = 10(1 - 0{,}25)^2 = 5{,}625$ mA, $V_{DS} = 16 - 5{,}625 \cdot 2 = 4{,}75$ V, $V_D = V_{DS} = 4{,}75$ V, $V_G = -2$ V, $V_S = 0$.
- **Gerilim bölücülü JFET** (ekrandan, 00:45:00 ve 00:50:00): $V_{DD} = 16$ V, $R_1 = 2{,}1$ M$\Omega$, $R_2 = 270$ k$\Omega$, $R_D = 2{,}4$ k$\Omega$, $R_S = 1{,}5$ k$\Omega$, $I_{DSS} = 8$ mA, $V_P = -4$ V. $V_G = 1{,}82$ V; kutuplama doğrusu $V_{GS} = 1{,}82 - 1{,}5I_D$ ($I_D$ mA). Uçlar: $(1{,}82\text{ V}, 0)$ ve $(0, 1{,}21\text{ mA})$. Grafikten $I_{DQ} \approx 2{,}4$ mA, $V_{GSQ} \approx -1{,}8$ V. $V_D = 16 - 2{,}4 \cdot 2{,}4 = 10{,}24$ V, $V_S = 3{,}6$ V, $V_{DS} = 6{,}64$ V, $V_{DG} = 10{,}24 - 1{,}82 = 8{,}42$ V.
  - Ders sonrası not: Hoca $V_{DS}$'yi 7,64 V söyledi; $10{,}24 - 3{,}6 = 6{,}64$ V'tur.
- **Gerilim bölücülü D-tipi MOSFET** (ekrandan, 00:55:00): $V_{DD} = 18$ V, $R_1 = 110$ M$\Omega$, $R_2 = 10$ M$\Omega$, $R_D = 1{,}8$ k$\Omega$, $R_S = 750$ $\Omega$, $I_{DSS} = 6$ mA, $V_P = -3$ V. $V_G = 18 \cdot 10/120 = 1{,}5$ V, doğru $V_{GS} = 1{,}5 - 0{,}75I_D$, uçlar $(1{,}5\text{ V}, 0)$ ve $(0, 2\text{ mA})$. Grafikten $I_{DQ} \approx 3{,}1$ mA, $V_{GSQ} \approx -0{,}8$ V. $V_{DS} = V_{DD} - I_D(R_D + R_S) \approx 18 - 3{,}1 \cdot 2{,}55 \approx 10{,}1$ V.
- **Kendinden kutuplamalı D-tipi MOSFET** (ekrandan, 01:00:00): $I_{DSS} = 8$ mA, $V_P = -8$ V, $R_S = 2{,}4$ k$\Omega$, $R_D = 6{,}2$ k$\Omega$, $V_{DD} = 20$ V. $V_{GS} = +2$ V'ta $I_D = 12{,}5$ mA. Doğru orijinden ve $(-6\text{ V}, 2{,}5\text{ mA})$'den geçer. $I_{DQ} = 1{,}7$ mA, $V_{GSQ} = -4{,}3$ V, $V_D = 20 - 1{,}7 \cdot 6{,}2 = 9{,}46$ V.
- **$V_{GS} = 0$ olan D-tipi devre** (01:00:25): $V_{GSQ} = 0$ olduğundan $I_{DQ} = I_{DSS} = 10$ mA; $V_D = 20 - 10 \cdot 1{,}5 = 5$ V. <!-- BELİRSİZ: devre değerleri yalnız altyazıdan alındı, karesi yok. -->
- **Geri beslemeli E-tipi MOSFET** (ekrandan, 01:05:00): $V_{DD} = 12$ V, $R_D = 2$ k$\Omega$, $R_G = 10$ M$\Omega$, $I_{D(on)} = 6$ mA, $V_{GS(on)} = 8$ V, $V_{GS(Th)} = 3$ V. $k = 6/25 = 0{,}24$ mA/V$^2$. Doğru $V_{GS} = 12 - 2I_D$, uçlar $(12\text{ V}, 0)$ ve $(0, 6\text{ mA})$. Python ile kesişim $I_{DQ} \approx 2{,}79$ mA, $V_{GSQ} = V_{DSQ} \approx 6{,}41$ V.
  - Ders sonrası not: Hoca $V_{GS} = 6$ V için yaklaşık 1,8 mA dedi; $0{,}24 \cdot 9 = 2{,}16$ mA'dir. $V_{GS} = 10$ V için $0{,}24 \cdot 49 = 11{,}76$ mA'dir.
- **Gerilim bölücülü E-tipi MOSFET** (01:07:04): $V_{GS(Th)} = 5$ V, $V_{GS} = 10$ V'ta 3 mA, $k = 0{,}12$ mA/V$^2$. $V_G = 40 \cdot 18/(22 + 18) = 18$ V, $R_S = 0{,}82$ k$\Omega$; doğru uçları $(18\text{ V}, 0)$ ve $(0, 21{,}95\text{ mA})$. Python ile kesişim $I_{DQ} \approx 6{,}72$ mA, $V_{GSQ} \approx 12{,}5$ V (ders sonrası hesap).
- **BJT + JFET hibrit devre** (ekrandan, 01:15:00): $V_{CC} = 16$ V, $R_B = 470$ k$\Omega$, $R_C = 3{,}6$ k$\Omega$, $\beta = 80$; JFET $I_{DSS} = 8$ mA, $V_P = -4$ V, $R_S = 2{,}4$ k$\Omega$, gate toprakta. Kendinden kutuplama doğrusu $V_{GS} = -2{,}4I_D$; hoca $I_D \approx 1$ mA, $V_{GS} \approx -2{,}4$ V aldı. $I_B = 1\text{ mA}/80 = 12{,}5$ $\mu$A, $V_B = 16 - 12{,}5\,\mu\text{A} \cdot 470\text{ k}\Omega = 10{,}125$ V, $V_D = V_E = V_B - 0{,}7 = 9{,}425$ V.
  - Ders sonrası not: Hoca $I_B$'yi bir yerde "12,5 mA" dedi; doğrusu 12,5 $\mu$A'dir. Denklemin tam çözümü $I_{DQ} \approx 1{,}06$ mA, $V_{GSQ} \approx -2{,}54$ V verir; bu değerle $V_D \approx 9{,}07$ V çıkar. Grafik okumadaki küçük farkın sonucu ne kadar etkilediğini gösterir.
- **$R_S$'nin bulunması** (01:16:33): Gerilim bölücülü JFET'te $V_{DD} = 16$ V, $V_D = 12$ V, $R_D = 1{,}8$ k$\Omega$, $V_G = 5{,}44$ V, $V_{GSQ} = -2$ V. $I_{DQ} = (16 - 12)/1{,}8 = 2{,}22$ mA; $-2 = 5{,}44 - 2{,}22R_S \Rightarrow R_S \approx 3{,}35$ k$\Omega$. Transfer eğrisine bakmaya gerek kalmaz.
- **E-tipi MOSFET'te $V_{DD}$ ve $R_D$** (ekrandan, 01:20:00): $V_{DS} = \tfrac12 V_{DD}$, $I_D = I_{D(on)} = 4$ mA, $V_{GS(on)} = 6$ V. $V_{GS} = V_{DS} = 6$ V $\Rightarrow V_{DD} = 12$ V; $R_D = (12 - 6)/4\text{ mA} = 1{,}5$ k$\Omega$.
- **P kanallı JFET** (01:20:42): $V_P = +4$ V; eğri sağ tarafa çizilir. $V_G = -20 \cdot 20/88 \approx -4{,}55$ V, $R_S = 1{,}8$ k$\Omega$, doğrunun akım ekseni ucu $4{,}55/1{,}8 \approx 2{,}53$ mA. Kesişim hoca tarafından kabaca 3,4 ve 1,4 civarında okundu. <!-- BELİRSİZ: devrenin karesi yok; I_DSS, kaynak polaritesi ve Q noktası değerlerinin hangi büyüklüğe ait olduğu altyazıdan net değil. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
