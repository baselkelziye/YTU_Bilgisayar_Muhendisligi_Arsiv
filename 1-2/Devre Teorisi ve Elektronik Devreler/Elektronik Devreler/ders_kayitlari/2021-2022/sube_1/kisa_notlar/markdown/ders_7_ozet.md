# Ders 7 Çalışma Özeti

## Genel Konular

- FET türlerinin hatırlatılması
  - n kanal JFET, n kanal kanal ayarlamalı (D-type, depletion) MOSFET ve n kanal kanal oluşturmalı (E-type, enhancement) MOSFET karşılaştırıldı (ekrandan, 00:10:00).
  - Üçünde de $I_G = 0$ ve $I_D = I_S$ kabul edilir; gate ucundan akım akmaz.
  - JFET ve D-MOSFET için Shockley denklemi: $I_D = I_{DSS}\left(1 - \dfrac{V_{GS}}{V_P}\right)^2$.
  - E-MOSFET için: $I_D = k\,(V_{GS} - V_{GS(Th)})^2$, $k = \dfrac{I_{D(on)}}{(V_{GS(on)} - V_{GS(Th)})^2}$.
  - D-MOSFET eğrisi JFET eğrisiyle aynı denklemle çizilir, ancak $V_{GS} > 0$ bölgesine de devam eder ve $I_{DSS}$'yi aşar. E-MOSFET eğrisi pozitif bir eşik geriliminden ($V_{GS(Th)}$) başlar.
- BJT ile FET karşılaştırması
  - Uç eşleşmesi: kollektör ↔ drain, emetör ↔ source, baz ↔ gate.
  - BJT akım kontrollü bir elemandır: $I_C = \beta I_B$, $I_C \approx I_E$, silisyumda $V_{BE} \approx 0{,}7$ V.
  - FET gerilim kontrollüdür: $I_G = 0$, $I_D = I_S$; açılıp kapanma $V_{GS}$ ile ayarlanır.
- Transfer eğrisini elle çizme yöntemi (JFET ve D-MOSFET)
  - Uç noktalar: $(V_{GS}=0,\ I_D=I_{DSS})$ ve $(V_{GS}=V_P,\ I_D=0)$.
  - Ara nokta A: $I_D = I_{DSS}/2$ iken $V_{GS} \approx 0{,}3\,V_P$.
  - Ara nokta B: $V_{GS} = V_P/2$ iken $I_D = I_{DSS}/4$.
  - D-MOSFET için ek olarak $V_{GS}>0$ bölgesinde bir dış nokta (örneğin $V_{GS}=+1$ V) hesaplanır.
- E-MOSFET transfer eğrisini çizme
  - Önce verilen $I_{D(on)}$, $V_{GS(on)}$ ve $V_{GS(Th)}$'den $k$ bulunur, sonra birkaç $V_{GS}$ değeri için $I_D$ hesaplanıp noktalar birleştirilir.
- DC kutuplama türleri ve grafiksel çözüm
  - Sabit kutuplama: $V_{GS}$ doğrudan bir kaynağa bağlıdır, $I_D$ denklemden bulunur.
  - Gerilim bölücülü kutuplama: $V_G = \dfrac{R_2}{R_1+R_2}V_{DD}$, $V_{GS} = V_G - I_D R_S$ doğrusu çizilir.
  - Kendinden (self) kutuplama: $V_{GS} = -I_D R_S$ doğrusu orijinden geçer.
  - Geri beslemeli E-MOSFET: $V_G = V_D$, $V_{GS} = V_{DD} - I_D R_D$.
  - Çalışma noktası (Q noktası), kutuplama doğrusu ile transfer eğrisinin kesişimidir.
- Çözülen soru tipleri
  - JFET, D-MOSFET ve E-MOSFET için Q noktası ve $V_D$, $V_S$, $V_{DS}$ bulma.
  - Ters soru: verilen çalışma koşulundan $R_S$, $V_{DD}$ ya da $R_D$ bulma.
  - BJT ile JFET'in birlikte kullanıldığı karma devre.
  - p kanal JFET'te akım yönlerinin ve işaretlerin tersine dönmesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Birimlere dikkat
  - mA ile kΩ çarpıldığında V elde edilir; mili, mikro, kilo ilişkileri karıştırıldığında sonuçlar anlamsızlaşır. Hoca bu tür hataların çok sayıda puan kaybettirdiğini vurguladı.
- Grafiği ölçekli çizmek
  - Eksenlerdeki aralıklar eşit tutulmalıdır; aksi halde kesişim noktası yanlış okunur. Küçük bir cetvel ya da düz kenarlı bir kart kullanılması önerildi.
  - Grafiksel çözümde küçük farklar ($2{,}4$ yerine $2{,}5$ mA, $-1{,}8$ yerine $-1{,}9$ V gibi) önemli değildir.
- $V_{GS} = 0$ ise $I_D = I_{DSS}$
  - Gate ile source kısa devre edilmiş D-MOSFET devresinde grafik çizmeye gerek kalmaz; bu bilginin bilinmesi gerekir.
- Kirchhoff eşitliklerini düzgün yazmak
  - $V_{GS} = V_G - V_S$ ilişkisi her zaman geçerlidir; $V_S$ kaynak direnci üzerindeki düşümdür.
- BJT ile FET yapıları aynı mantıkla çözülür
  - Temel mantık anlaşılırsa farklı FET yapılarının hepsi benzer şekilde çözülür.

## Kısa Tekrar Notları

- FET'te $I_G = 0$, $I_D = I_S$; gate direncinin üzerinde gerilim düşmez.
- JFET/D-MOSFET: $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$.
- E-MOSFET: $I_D = k(V_{GS} - V_T)^2$; $k$ yoksa $I_{D(on)}$ ve $V_{GS(on)}$'dan bulunur.
- Çizim kuralı: $I_{DSS}/2 \leftrightarrow 0{,}3V_P$, $V_P/2 \leftrightarrow I_{DSS}/4$.
- Kutuplama doğrusu için iki nokta: $I_D = 0$ ve $V_{GS} = 0$ (self bias'ta orijin + bir dış nokta).
- $V_D = V_{DD} - I_D R_D$, $V_S = I_D R_S$, $V_{DS} = V_{DD} - I_D(R_D + R_S) = V_D - V_S$.
- p kanal JFET'te $V_P > 0$, besleme negatif olabilir; akım yönleri ters olduğundan denklemlerde işaretler değişir ($V_{GS} = V_G + I_D R_S$).
- BJT+JFET devresinde $I_E \approx I_C = I_D$, $I_B = I_C/\beta$, $V_E = V_B - 0{,}7$ V.

## Detaylı Açıklamalar

- **Transfer eğrisinin elle çizimi.** n kanal JFET için $I_{DSS} = 12$ mA, $V_P = -6$ V verildiğinde uç noktalar $(0;\ 12\text{ mA})$ ve $(-6\text{ V};\ 0)$ olur. $I_D = 6$ mA noktası $V_{GS} \approx 0{,}3 \cdot (-6) = -1{,}8$ V'ta, $V_{GS} = -3$ V noktası $I_D = 12/4 = 3$ mA'da bulunur (ekrandan, 00:15:00). D-MOSFET örneğinde ($I_{DSS} = 10$ mA, $V_P = -4$ V) aynı yöntemle $(-1{,}2\text{ V};\ 5\text{ mA})$ ve $(-2\text{ V};\ 2{,}5\text{ mA})$ bulunur; ayrıca $V_{GS} = +1$ V için $I_D = 10(1 + 1/4)^2 = 15{,}625$ mA dış noktası hesaplanır.
- **E-MOSFET eğrisi.** $V_{GS(Th)} = 3$ V, $I_{D(on)} = 3$ mA, $V_{GS(on)} = 10$ V için $k = 3\text{ mA}/(7\text{ V})^2 \approx 0{,}061 \times 10^{-3}$ A/V². $V_{GS} = 5, 8, 10, 12, 14$ V için $I_D \approx 0{,}244;\ 1{,}525;\ 3;\ 4{,}94;\ 7{,}38$ mA bulunur (ekrandan, 00:20:00). <!-- BELİRSİZ: Hoca bu soruda değerlerin soruda eksik kaldığını söyledi; değerler ekrandaki çözümden alındı. -->
- **Sabit kutuplamalı JFET.** $I_{DSS} = 10$ mA, $V_P = -8$ V, $V_{GG} = 2$ V (gate'e 1 MΩ üzerinden ters yönde), $R_D = 2$ kΩ, $V_{DD} = 16$ V. $V_{GS_Q} = -2$ V, $I_{D_Q} = 10(1 - 0{,}25)^2 = 5{,}625$ mA, $V_{DS} = 16 - 5{,}625 \cdot 2 = 4{,}75$ V $= V_D$, $V_G = -2$ V, $V_S = 0$ (ekrandan, 00:25:00).
- **Gerilim bölücülü JFET.** $V_{DD} = 16$ V, $R_D = 2{,}4$ kΩ, $R_S = 1{,}5$ kΩ, $V_G = 1{,}82$ V, $I_{DSS} = 8$ mA, $V_P = -4$ V. Doğru: $V_{GS} = 1{,}82 - 1{,}5\,I_D$ (kΩ, mA). $I_D = 0 \Rightarrow V_{GS} = 1{,}82$ V; $V_{GS} = 0 \Rightarrow I_D = 1{,}21$ mA. Kesişim $I_{D_Q} \approx 2{,}4$ mA, $V_{GS_Q} \approx -1{,}8$ V. $V_D = 10{,}24$ V, $V_S = 3{,}6$ V, $V_{DS} = 6{,}64$ V, $V_{DG} = 8{,}42$ V (ekrandan, 00:30:00 ve 00:35:00).
- **Gerilim bölücülü D-MOSFET.** $V_{DD} = 18$ V, $R_1 = 110$ MΩ, $R_2 = 10$ MΩ, $R_D = 1{,}8$ kΩ, $R_S = 750\ \Omega$, $I_{DSS} = 6$ mA, $V_P = -3$ V (ekrandan, 00:40:00). $V_G = 1{,}5$ V; doğru $(1{,}5\text{ V};\ 0)$ ve $(0;\ 2\text{ mA})$ noktalarından geçer. Kesişim yaklaşık $I_{D_Q} \approx 3{,}1$ mA, $V_{GS_Q} \approx -0{,}8$ V. $V_{DS} = V_{DD} - I_D(R_D + R_S)$.
- **Kendinden kutuplamalı D-MOSFET.** $I_{DSS} = 8$ mA, $V_P = -8$ V, $R_S = 2{,}4$ kΩ, $R_D = 6{,}2$ kΩ, $V_{DD} = 20$ V. $V_{GS} = -2{,}4\,I_D$ doğrusu orijinden ve $(-6\text{ V};\ 2{,}5\text{ mA})$ noktasından geçer. Q: $I_{D_Q} = 1{,}7$ mA, $V_{GS_Q} = -4{,}3$ V, $V_D = 20 - 1{,}7 \cdot 6{,}2 = 9{,}46$ V (ekrandan, 00:45:00).
- **Gate-source kısa devre D-MOSFET.** $V_{GS} = 0$ olduğundan $I_{D_Q} = I_{DSS} = 10$ mA; $V_D = 20 - 10 \cdot 1{,}5 = 5$ V.
- **Geri beslemeli E-MOSFET.** $V_{DD} = 12$ V, $R_D = 2$ kΩ, $R_G = 10$ MΩ, $I_{D(on)} = 6$ mA, $V_{GS(on)} = 8$ V, $V_{GS(Th)} = 3$ V. $k = 6/25 = 0{,}24$ mA/V². $V_G = V_D$ olduğundan $V_{GS} = 12 - 2 I_D$; doğru $(12\text{ V};\ 0)$ ve $(0;\ 6\text{ mA})$'dan geçer. Q: $V_{GS_Q} \approx 6{,}4$ V, $I_{D_Q} \approx 2{,}75$ mA, $V_{DS} = V_{GS} \approx 6{,}4$ V (ekrandan, 00:50:00).
- **Gerilim bölücülü E-MOSFET.** $V_{DD} = 40$ V, $R_1 = 22$ MΩ, $R_2 = 18$ MΩ, $R_D = 3$ kΩ, $R_S = 0{,}82$ kΩ, $V_{GS(Th)} = 5$ V, $I_{D(on)} = 3$ mA, $V_{GS(on)} = 10$ V. $V_G = 18$ V, $V_{GS} = 18 - 0{,}82\,I_D$; doğru $(18\text{ V};\ 0)$ ve $(0;\ 21{,}95\text{ mA})$'dan geçer. Q: $V_{GS_Q} \approx 12{,}5$ V, $I_{D_Q} \approx 6{,}7$ mA, $V_{DS} \approx 14{,}4$ V (ekrandan, 00:55:00).
- **BJT ve JFET karma devre.** JFET ($I_{DSS} = 8$ mA, $V_P = -4$ V, $R_S = 2{,}4$ kΩ) self-bias doğrusu $V_{GS} = -2{,}4\,I_D$ ile $I_{D_Q} = 1$ mA, $V_{GS_Q} = -2{,}6$ V bulunur. BJT ($\beta = 80$, $R_B = 470$ kΩ, $V_{CC} = 16$ V) için $I_C \approx I_E = I_D = 1$ mA, $I_B = 12{,}5\ \mu$A, $V_B = 16 - 5{,}875 = 10{,}125$ V, $V_D = V_E = V_B - 0{,}7 = 9{,}425$ V (ekrandan, 01:00:00).
- **Ters soru: $R_S$ bulma.** $V_{DD} = 16$ V, $R_D = 1{,}8$ kΩ, $V_D = 12$ V, $V_{GS_Q} = -2$ V, $V_G = 5{,}44$ V: $I_D = 4/1{,}8 \approx 2{,}2$ mA, $R_S = (V_G - V_{GS_Q})/I_D \approx 3{,}35$ kΩ.
- **Ters soru: $V_{DD}$ ve $R_D$ bulma.** Geri beslemeli E-MOSFET'te $V_{DS} = V_{GS} = \tfrac{1}{2}V_{DD}$ ve $I_D = I_{D(on)} = 4$ mA, $V_{GS(on)} = 6$ V verildiğinde $V_{DD} = 12$ V, $R_D = 6/4 = 1{,}5$ kΩ (ekrandan, 01:05:00).
- **p kanal JFET.** $V_{SS} = -20$ V, bölücü $20$ kΩ ve $68$ kΩ, $R_S = 1{,}8$ kΩ, $R_D = 2{,}7$ kΩ, $I_{DSS} = 8$ mA, $V_P = +4$ V. $V_G = -4{,}55$ V, $V_{GS} = V_G + I_D R_S$; $I_D = 0 \Rightarrow V_{GS} = -4{,}55$ V, $V_{GS} = 0 \Rightarrow I_D = 2{,}53$ mA. Q: $I_{D_Q} = 3{,}4$ mA, $V_{GS_Q} = 1{,}4$ V; $V_{DS} = -20 + I_D(R_D + R_S) \approx -4{,}7$ V (ekrandan, 01:10:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
