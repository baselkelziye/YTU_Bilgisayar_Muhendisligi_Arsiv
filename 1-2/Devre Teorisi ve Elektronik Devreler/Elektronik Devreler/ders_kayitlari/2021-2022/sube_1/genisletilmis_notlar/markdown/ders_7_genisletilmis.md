# Ders 7 Genişletilmiş Notu: FET Problem Çözümü: Transfer Eğrileri ve DC Kutuplama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. FET Türlerinin Hatırlatılması
- 2. BJT ile FET Arasındaki Benzerlik ve Farklar
- 3. Transfer Eğrisini Elle Çizme
- 4. Sabit Kutuplamalı JFET
- 5. Gerilim Bölücülü JFET ve Grafiksel Çözüm
- 6. Kanal Ayarlamalı (D-type) MOSFET Devreleri
- 7. Kanal Oluşturmalı (E-type) MOSFET Devreleri
- 8. BJT ve JFET'in Birlikte Kullanıldığı Devre
- 9. Ters Tasarım Soruları
- 10. p Kanal JFET
- Örnek Sorular
- Dersin Toparlaması

## 1. FET Türlerinin Hatırlatılması

Bu ders, alan etkili transistörler (FET) üzerine hazırlanmış bir soru setinin çözümüne ayrıldı. Hoca önce, soru setinin başındaki özet sayfasını açarak üç n kanal yapıyı hatırlattı (ekrandan, 00:10:00):

| Yapı | Ortak eşitlikler | Akım denklemi | Verilen parametreler |
|---|---|---|---|
| n kanal JFET | $I_G = 0$ A, $I_D = I_S$ | $I_D = I_{DSS}\left(1 - \dfrac{V_{GS}}{V_P}\right)^2$ | $I_{DSS}$, $V_P$ |
| n kanal kanal ayarlamalı MOSFET (D-type, depletion) | $I_G = 0$ A, $I_D = I_S$ | $I_D = I_{DSS}\left(1 - \dfrac{V_{GS}}{V_P}\right)^2$ | $I_{DSS}$, $V_P$ |
| n kanal kanal oluşturmalı MOSFET (E-type, enhancement) | $I_G = 0$ A, $I_D = I_S$ | $I_D = k\,(V_{GS} - V_{GS(Th)})^2$ | $V_T$, $I_{D(on)}$, $V_{GS(on)}$ |

E-type MOSFET için $k$ verilmediğinde şu bağıntıyla bulunur:

$$k = \frac{I_{D(on)}}{(V_{GS(on)} - V_{GS(Th)})^2}$$

Hoca bu yapıların ortak noktasını şöyle anlattı: gate ucundan hiç akım akmıyor gibi düşünülür ($I_G = 0$); bu yüzden drain akımı source akımına eşittir. FET'lerde transistörün açılıp kapanmasını ayarlayan ana parametre $V_{GS}$'dir.

Transfer eğrilerinin biçimi de yapıya göre değişir:

- **JFET:** Eğri negatif bir gerilimde, $V_P$ (pinch-off) noktasında başlar ve $V_{GS} = 0$'da $I_{DSS}$'ye ulaşır.
- **D-MOSFET:** Formülü JFET ile aynıdır, eğri yine negatif $V_P$'de başlar; farkı, $I_{DSS}$'yi aşıp pozitif $V_{GS}$ bölgesine de geçebilmesidir.
- **E-MOSFET:** Sembolünde kanal çizgisi kesiklidir (kanal başlangıçta yoktur). Eğri pozitif bir eşik geriliminde ($V_{GS(Th)}$) başlar ve oradan sonra hızla artar.

> **Ders sonrası not:** Hoca bu eğrileri "eksponansiyel" diye niteledi; denklemler $V_{GS}$'nin karesine bağlıdır, yani eğriler parabolik (kare yasası) biçimdedir, üstel değildir.

## 2. BJT ile FET Arasındaki Benzerlik ve Farklar

Hoca FET'leri önceki konulardaki BJT'lerle karşılaştırdı:

| BJT | FET |
|---|---|
| Kollektör | Drain |
| Emetör | Source |
| Baz | Gate |
| Akım kontrollüdür: ayar $I_B$ ile yapılır | Gerilim kontrollüdür: ayar $V_{GS}$ ile yapılır |
| $I_C = \beta I_B$ | $I_D$, $V_{GS}$'nin karesel bir fonksiyonudur |
| $I_C \approx I_E$ (yaklaşık) | $I_D = I_S$ (tam eşitlik) |
| Silisyumda $V_{BE} \approx 0{,}7$ V | $I_G = 0$ |

BJT'de ana akım (kollektör akımı) baz akımına bağlıyken, FET'te drain akımı $V_{GS}$'ye bağlıdır.

## 3. Transfer Eğrisini Elle Çizme

### 3.1 Dört nokta kuralı

Hoca, sınavlarda transfer eğrisini elle çizmenin gerekeceğini belirterek kolay bir yol gösterdi. $I_{DSS}$ ve $V_P$ verildiğinde iki uç nokta zaten bellidir. Aradaki eğimi oturtmak için iki ara nokta yeterlidir:

- **A noktası:** $I_D = I_{DSS}/2$ değeri, yaklaşık $V_{GS} = 0{,}3\,V_P$'ye denk gelir.
- **B noktası:** $V_{GS} = V_P/2$ değeri, $I_D = I_{DSS}/4$'e denk gelir.

Bu dört nokta birleştirilerek eğri çizilir.

> **Ek bilgi (derste anlatılmadı):** Bu kurallar Shockley denkleminden gelir. $V_{GS} = V_P/2$ konursa $I_D = I_{DSS}(1/2)^2 = I_{DSS}/4$ olur. $I_D = I_{DSS}/2$ için $V_{GS} = V_P(1 - 1/\sqrt{2}) \approx 0{,}293\,V_P$ bulunur; $0{,}3$ bunun yuvarlanmış hâlidir.

### 3.2 Örnek: n kanal JFET eğrisi

Hoca önce bir öğrenciye ekrandaki $I_D$–$V_{GS}$ eğrisinin hangi elemana ait olduğunu sordu; cevap "n kanal JFET" idi. Ardından şu değerlerle çizim yapıldı: $I_{DSS} = 12$ mA, $V_P = -6$ V (ekrandan, 00:15:00).

- Uç noktalar: $(V_{GS} = 0;\ I_D = 12\text{ mA})$ ve $(V_{GS} = -6\text{ V};\ I_D = 0)$.
- $V_{GS} = V_P/2 = -3$ V için $I_D = 12/4 = 3$ mA.
- $I_D = I_{DSS}/2 = 6$ mA için $V_{GS} \approx 0{,}3 \cdot (-6) = -1{,}8$ V.

> **Hocanın vurgusu:** Sınavda bu eğrileri çizmeniz istenebilir. Yanınızda küçük bir cetvel ya da düz kenarlı bir kart bulundurun.

### 3.3 Örnek: n kanal D-MOSFET eğrisi

$I_{DSS} = 10$ mA, $V_P = -4$ V verilmiş:

- $I_D = 5$ mA noktası: $V_{GS} \approx 0{,}3 \cdot (-4) = -1{,}2$ V (A noktası).
- $V_{GS} = -2$ V noktası: $I_D = 10/4 = 2{,}5$ mA (B noktası).
- D-MOSFET pozitif bölgeye de geçtiği için eğriyi düzgün çekmek üzere dışarıda bir nokta daha seçilir. $V_{GS} = +1$ V için:

$$I_D = 10\text{ mA}\left(1 - \frac{1}{-4}\right)^2 = 10 \cdot 1{,}25^2 = 15{,}625 \text{ mA}$$

Böylece toplam beş nokta (iki uç, iki ara, bir dış nokta) ile eğri çizilir. Python ile kontrol edildi.

### 3.4 Örnek: n kanal E-MOSFET eğrisi

E-MOSFET'te eğri $V_{GS(Th)}$'den başladığı için önce $k$ bulunmalıdır. Ekrandaki çözümde değerler $V_{GS(Th)} = 3$ V, $I_{D(on)} = 3$ mA, $V_{GS(on)} = 10$ V'tur (ekrandan, 00:20:00):

$$k = \frac{3\text{ mA}}{(10\text{ V} - 3\text{ V})^2} = \frac{3 \times 10^{-3}}{49}\ \text{A/V}^2 = 0{,}061 \times 10^{-3}\ \text{A/V}^2$$

Ardından $I_D = 0{,}061 \times 10^{-3}(V_{GS} - 3)^2$ ile ara noktalar hesaplanır:

| $V_{GS}$ (V) | $I_D$ (mA) |
|---|---|
| 5 | 0,244 |
| 8 | 1,525 |
| 10 | 3 (verilen) |
| 12 | 4,94 |
| 14 | 7,38 |

**Soru:** $V_{GS}$'ye verilen 10 V'u kendimiz mi seçtik? **Cevap:** Hayır; soru metninde bu değerler eksik kalmış. $I_{D(on)}$ ve $V_{GS(on)}$ değerlerinin verilmiş olması gerekir; onlar var kabul edilerek $k$ bulundu. Bu değerler olmadan $k$ bulunamaz.

> **Ders sonrası not:** Hoca cevap verirken bir an "$I_{D(on)} = 10$ mA, $V_{GS(on)} = 3$ V" dedi; ekrandaki çözüme göre doğrusu $I_{D(on)} = 3$ mA, $V_{GS(on)} = 10$ V'tur.

Hoca ara değer vermenin amacını şöyle özetledi: eğri karesel biçimdedir; verilen değerlerin arasına değer koyarak eğri düzgün çizilir, bu da soruların çoğunun çözümünde gerekir.

## 4. Sabit Kutuplamalı JFET

İlk devre sorusu (ekrandan, 00:25:00):

```text
Devre (sabit kutuplama, n kanal JFET):
  +16 V ── R_D = 2 kΩ ── Drain
  Source ── toprak
  Gate ── 1 MΩ ── 2 V kaynağının (−) ucu ; kaynağın (+) ucu toprakta
  I_DSS = 10 mA, V_P = −8 V
İstenen: V_GSQ, I_DQ, V_DS, V_D, V_G, V_S
```

**Çözüm:**

- $I_G = 0$ olduğundan 1 MΩ direncin üzerinde gerilim düşmez; gate gerilimi doğrudan kaynağın gerilimidir: $V_G = -2$ V.
- Source toprağa bağlı: $V_S = 0$. Dolayısıyla $V_{GS_Q} = V_G - V_S = -2$ V.
- $V_{GS}$ bilindiği için akım doğrudan Shockley denkleminden bulunur:

$$I_{D_Q} = 10\text{ mA}\left(1 - \frac{-2}{-8}\right)^2 = 10\text{ mA}(0{,}75)^2 = 5{,}625\text{ mA}$$

- $V_{DS} = V_{DD} - I_D R_D = 16 - (5{,}625\text{ mA})(2\text{ kΩ}) = 16 - 11{,}25 = 4{,}75$ V.
- $V_S = 0$ olduğu için $V_D = V_{DS} = 4{,}75$ V; $V_G = V_{GS} = -2$ V; $V_S = 0$ V.

Hoca, drain ile toprak arasında başka bir direnç olsaydı onun üzerindeki gerilimin de hesaba katılması gerektiğini belirtti. Sonuçlar python ile kontrol edildi.

> **Hocanın vurgusu:** mA ile kΩ çarpıldığında birimlerin nasıl sadeleştiğine, mili ve mikro arasındaki ilişkilere dikkat edin. Birim karışıklığı yüzünden mantıksız sonuçlar bulunup soru kaybedilebiliyor.

## 5. Gerilim Bölücülü JFET ve Grafiksel Çözüm

### 5.1 Kutuplama doğrusunun kurulması

İkinci soruda n kanal JFET gerilim bölücüyle beslenir. Değerler: $V_{DD} = 16$ V, $R_D = 2{,}4$ kΩ, $R_S = 1{,}5$ kΩ, $I_{DSS} = 8$ mA, $V_P = -4$ V (ekrandan, 00:30:00). <!-- BELİRSİZ: Bölücü dirençlerinin değerleri karelerde görünmedi; ekrandaki çözümde sonuç V_G = 1,82 V olarak kullanıldı. -->

Hoca adımları şöyle sıraladı:

- Gate'teki gerilim bölücüden: $V_G = \dfrac{R_2}{R_1 + R_2}V_{DD} \approx 1{,}82$ V. Bu, gate noktasının toprağa göre gerilimidir.
- Source direncinden $I_S = I_D$ akar, bu yüzden $V_S = I_D R_S = 1{,}5\,I_D$ (kΩ, mA).
- $V_{GS} = V_G - V_S = 1{,}82 - 1{,}5\,I_D$.

Hoca bu ifadenin bir doğru denklemi olduğunu $y = b - a\,x$ benzetmesiyle gösterdi: $V_{GS}$ eksende $y$, $I_D$ ise $x$ gibidir.

İki nokta:

- $I_D = 0$ iken $V_{GS} = +1{,}82$ V.
- $V_{GS} = 0$ iken $I_D = 1{,}82\text{ V} / 1{,}5\text{ kΩ} = 1{,}21$ mA.

### 5.2 Kesişim ve sonuçlar

Önce transfer eğrisi çizilir (uçlar $8$ mA ve $-4$ V; ara noktalar $(-1{,}2\text{ V};\ 4\text{ mA})$ ve $(-2\text{ V};\ 2\text{ mA})$), sonra doğru çizilir. Kesişim (ekrandan, 00:30:00):

$$I_{D_Q} \approx 2{,}4\text{ mA}, \qquad V_{GS_Q} \approx -1{,}8\text{ V}$$

> **Ders sonrası not:** Hoca B noktasını anlatırken "IDSS'nin dörtte biri, yani 2 volt" dedi; doğrusu $8/4 = 2$ **mA**'dir.

Hoca grafiksel çözümün yaklaşık olduğunu, $2{,}4$ yerine $2{,}5$ mA ya da $-1{,}8$ yerine $-1{,}9$ V bulunmasının önemli olmadığını söyledi. Analitik çözüm (python) $I_{D_Q} \approx 2{,}41$ mA, $V_{GS_Q} \approx -1{,}80$ V verir.

Sonra diğer gerilimler bulunur (ekrandan, 00:35:00):

- $V_D = V_{DD} - I_D R_D = 16 - (2{,}4)(2{,}4) = 10{,}24$ V.
- $V_S = I_D R_S = (2{,}4)(1{,}5) = 3{,}6$ V.
- $V_{DS} = V_{DD} - I_D(R_D + R_S) = 16 - (2{,}4)(3{,}9) = 6{,}64$ V; ya da $V_{DS} = V_D - V_S = 10{,}24 - 3{,}6 = 6{,}64$ V.
- $V_{DG} = V_D - V_G = 10{,}24 - 1{,}82 = 8{,}42$ V.

Hoca $V_{DS}$ için Kirchhoff mantığını vurguladı: 16 V, $R_D$ üzerindeki düşüm, $R_S$ üzerindeki düşüm ve drain-source arasındaki gerilimin toplamına eşittir.

> **Hocanın vurgusu:** Eşitlikleri düzgün yazın; $V_{GS} = V_G - V_S$ ve $V_S = I_D R_S$ ilişkilerini her adımda açıkça belirtin.

## 6. Kanal Ayarlamalı (D-type) MOSFET Devreleri

### 6.1 Gerilim bölücülü D-MOSFET

Devre (ekrandan, 00:40:00):

```text
n kanal D-MOSFET, gerilim bölücülü kutuplama:
  +18 V ── R1 = 110 MΩ ── Gate ── R2 = 10 MΩ ── toprak
  +18 V ── R_D = 1,8 kΩ ── Drain (çıkış kondansatörle alınır)
  Source ── R_S = 750 Ω ── toprak
  Giriş gate'e kondansatörle bağlı
  I_DSS = 6 mA, V_P = −3 V
İstenen: (a) I_DQ ve V_GSQ, (b) V_DS
```

**Eğri:** Uçlar $6$ mA ve $-3$ V. Ara noktalar: $0{,}3 \cdot (-3) = -0{,}9$ V'ta $3$ mA; $-1{,}5$ V'ta $1{,}5$ mA. Dış nokta: $V_{GS} = +1$ V için $I_D = 6(1 + 1/3)^2 = 10{,}67$ mA.

**Doğru:**

$$V_G = \frac{10}{110 + 10} \cdot 18 = 1{,}5\text{ V}, \qquad V_{GS} = 1{,}5 - 0{,}75\,I_D$$

- $I_D = 0 \Rightarrow V_{GS} = 1{,}5$ V.
- $V_{GS} = 0 \Rightarrow I_D = 1{,}5 / 0{,}75 = 2$ mA.

**Kesişim:** Çözümde $I_{D_Q} \approx 3{,}1$ mA, $V_{GS_Q} \approx -0{,}8$ V okunmuş; hoca kendisinin $3$ mA diyeceğini söyledi. Analitik çözüm (python) $I_{D_Q} \approx 3{,}12$ mA, $V_{GS_Q} \approx -0{,}84$ V verir.

**$V_{DS}$:** Kirchhoff'tan $18 = I_D R_D + V_{DS} + I_D R_S$, yani $V_{DS} = V_{DD} - I_D(R_D + R_S)$.

> **Çözüm (derste sayısal sonuç söylenmedi):** $V_{DS} = 18 - 3{,}1 \cdot (1{,}8 + 0{,}75) \approx 10{,}1$ V (python ile kontrol edildi).

> **Hocanın vurgusu:** Grafikle çözülecek sorularda eksen aralıkları eşit çizilmelidir; bir yeri dar bir yeri geniş çizerseniz kesişimi yanlış okursunuz. Orantılı çizilmiş grafikte $-2$ yerine $-2{,}1$ ya da $-2{,}2$ bulmak sorun değildir.

### 6.2 Kendinden kutuplamalı D-MOSFET

İkinci D-MOSFET sorusunda gerilim bölücü yoktur (ekrandan, 00:45:00):

```text
n kanal D-MOSFET, kendinden (self) kutuplama:
  +20 V ── R_D = 6,2 kΩ ── Drain
  Gate ── 1 MΩ ── toprak
  Source ── R_S = 2,4 kΩ ── toprak
  I_DSS = 8 mA, V_P = −8 V
```

- $I_G = 0$ olduğundan 1 MΩ üzerinde gerilim düşmez, $V_G = 0$.
- $V_{GS} = V_G - V_S = -I_D R_S = -2{,}4\,I_D$. Bu doğru $y = -a\,x$ biçimindedir, yani orijinden geçer.
- Doğruyu oturtmak için bir dış nokta gerekir: $V_{GS} = -6$ V seçilirse $I_D = 6/2{,}4 = 2{,}5$ mA. Hoca $-2$ V seçilmesinin de olacağını, ancak eğrinin dışında bir nokta seçmenin daha sağlıklı çizim verdiğini söyledi.

**Eğri:** Uçlar $8$ mA ve $-8$ V; ara noktalar $(-2{,}4\text{ V};\ 4\text{ mA})$ ve $(-4\text{ V};\ 2\text{ mA})$; pozitif bölgede dış nokta $V_{GS} = +2$ V için $I_D = 8(1 + 2/8)^2 = 12{,}5$ mA.

**Kesişim (ekrandan, 00:45:00):** $I_{D_Q} = 1{,}7$ mA, $V_{GS_Q} = -4{,}3$ V.

$$V_D = V_{DD} - I_D R_D = 20 - (1{,}7)(6{,}2) = 9{,}46\text{ V}$$

<!-- BELİRSİZ: Gate direncinin değeri karelerde görünmedi; altyazıda "1 M" geçiyor. -->

> **Ders sonrası not:** Analitik çözüm (python) $I_{D_Q} \approx 1{,}77$ mA, $V_{GS_Q} \approx -4{,}24$ V verir; grafikten okunan $1{,}7$ mA ve $-4{,}3$ V bu değerlere yakındır.

### 6.3 Gate-source kısa devre D-MOSFET

Bu devrede gate doğrudan source'a bağlanmıştır, yani $V_{GS} = 0$. Transfer eğrisinde $V_{GS} = 0$ noktası $I_{DSS}$ olduğundan:

$$I_{D_Q} = I_{DSS} = 10\text{ mA}, \qquad V_D = 20 - (10\text{ mA})(1{,}5\text{ kΩ}) = 5\text{ V}$$

> **Hocanın vurgusu:** Bu soruda grafik çizmeye gerek yoktur, ama $V_{GS} = 0$ olduğunda $I_D = I_{DSS}$ olduğunu bilmek gerekir.

## 7. Kanal Oluşturmalı (E-type) MOSFET Devreleri

### 7.1 Geri beslemeli E-MOSFET

Devre değerleri: $V_{DD} = 12$ V, $R_D = 2$ kΩ, gate ile drain arasında $R_G = 10$ MΩ, source toprakta; $I_{D(on)} = 6$ mA, $V_{GS(on)} = 8$ V, $V_{GS(Th)} = 3$ V (ekrandan, 00:50:00).

**$k$ hesabı:**

$$k = \frac{6\text{ mA}}{(8\text{ V} - 3\text{ V})^2} = \frac{6 \times 10^{-3}}{25} = 0{,}24 \times 10^{-3}\ \text{A/V}^2$$

Hoca birimin A/V² olduğuna dikkat çekti. Eğri için ara değerler $V_{GS} = 6, 8, 10$ V'ta hesaplanır ($I_D \approx 2{,}16;\ 6;\ 11{,}76$ mA, python ile kontrol edildi).

**Doğru:**

- $V_S = 0$ (source toprakta), yani $V_{GS} = V_G$.
- $I_G = 0$ olduğundan 10 MΩ üzerinde gerilim düşmez; uçlarındaki gerilimler eşittir: $V_G = V_D$.
- $V_D = V_{DD} - I_D R_D = 12 - 2\,I_D$, dolayısıyla $V_{GS} = 12 - 2\,I_D$.
- $I_D = 0 \Rightarrow V_{GS} = 12$ V; $V_{GS} = 0 \Rightarrow I_D = 12/2 = 6$ mA.

**Kesişim:** $V_{GS_Q} \approx 6{,}4$ V, $I_{D_Q} \approx 2{,}75$ mA (hoca $2{,}8$ ya da $2{,}9$ da denebileceğini söyledi). $V_S = 0$ olduğundan $V_{DS} = V_D = V_{GS} \approx 6{,}4$ V. Analitik çözüm (python): $V_{GS_Q} \approx 6{,}41$ V, $I_{D_Q} \approx 2{,}79$ mA.

> **Hocanın vurgusu:** Bir direncin üzerinden akım akmıyorsa iki ucundaki gerilim birbirine eşittir. Bu yapıda $V_G = V_D$ olmasının nedeni budur.

### 7.2 Gerilim bölücülü E-MOSFET

Devre (ekrandan, 00:55:00):

```text
n kanal E-MOSFET (2N4351), gerilim bölücülü kutuplama:
  +40 V ── R1 = 22 MΩ ── Gate ── R2 = 18 MΩ ── toprak
  +40 V ── R_D = 3 kΩ ── Drain
  Source ── R_S = 0,82 kΩ ── toprak
  V_GS(Th) = 5 V, I_D(on) = 3 mA, V_GS(on) = 10 V
```

- $k = 3\text{ mA}/(10 - 5)^2 = 0{,}12 \times 10^{-3}$ A/V².
- $V_G = \dfrac{18}{22 + 18} \cdot 40 = 18$ V.
- $V_{GS} = V_G - I_D R_S = 18 - 0{,}82\,I_D$.
- $I_D = 0 \Rightarrow V_{GS} = 18$ V; $V_{GS} = 0 \Rightarrow I_D = 18/0{,}82 = 21{,}95$ mA.
- Eğri için ara değerler: hoca $V_{GS} = 10, 15, 20$ V gibi değerlerin seçilmesini önerdi ($I_D = 3;\ 12;\ 27$ mA, python ile hesaplandı).

**Kesişim:** $V_{GS_Q} \approx 12{,}5$ V, $I_{D_Q} \approx 6{,}7$ mA.

**$V_{DS}$:** $V_{DS} = V_{DD} - I_D(R_D + R_S) = 40 - 6{,}7 \cdot 3{,}82 \approx 14{,}4$ V. Analitik çözüm (python) $I_{D_Q} \approx 6{,}72$ mA, $V_{DS} \approx 14{,}3$ V verir.

## 8. BJT ve JFET'in Birlikte Kullanıldığı Devre

Hoca, soru setinin sonundaki farklı FET yapılarının çözüm özetini gösteren tabloya kısaca değindikten sonra bir karma devreye geçti (ekrandan, 01:00:00):

```text
Karma devre:
  +16 V ── R_B = 470 kΩ ── BJT bazı (β = 80)
  BJT kollektörü: bağlantısı karelerde görülmedi
  BJT emetörü = JFET drain'i (V_D noktası)
  JFET gate'i toprakta, source ── R_S = 2,4 kΩ ── toprak
  JFET: I_DSS = 8 mA, V_P = −4 V
İstenen: V_D
```

<!-- BELİRSİZ: Devre şemasının tamamı karelerde görünmedi; bağlantılar altyazıdaki anlatım ve ekrandaki çözüm adımlarından kuruldu. -->

**Çözüm:**

- JFET ile BJT seri olduğundan $I_D = I_E$.
- JFET'in gate'i toprakta: $V_{GS} = 0 - I_D R_S = -2{,}4\,I_D$ (self-bias doğrusu, orijinden geçer).
- Dış nokta: $V_{GS} = -4$ V için $I_D = 4/2{,}4 = 1{,}67$ mA.
- Kesişim: $I_{D_Q} = 1$ mA, $V_{GS_Q} = -2{,}6$ V (ekrandan, 01:00:00).
- $I_E \approx I_C = I_D = 1$ mA, $I_B = I_C/\beta = 1\text{ mA}/80 = 12{,}5\ \mu$A.
- $V_B = 16 - I_B R_B = 16 - (12{,}5\ \mu\text{A})(470\text{ kΩ}) = 16 - 5{,}875 = 10{,}125$ V.
- $V_D = V_E = V_B - V_{BE} = 10{,}125 - 0{,}7 = 9{,}425$ V.

> **Ders sonrası not:** Hoca $I_B$'yi söylerken "12,5 mA" dedi; doğrusu $12{,}5\ \mu$A'dir (ekrandaki çözümde de böyledir).

Bir öğrenci $0{,}7$ V'un da çıkarılması gerektiğini hatırlattı; hoca bunu doğruladı: $V_D$, $V_B$'den $V_{BE}$ çıkarılarak bulunur, çünkü $V_D$ aynı zamanda emetör gerilimi $V_E$'dir.

> **Ek bilgi (derste anlatılmadı):** Analitik çözüm (python) $I_{D_Q} \approx 1{,}06$ mA, $V_{GS_Q} \approx -2{,}54$ V verir; grafikten okunan $1$ mA ve $-2{,}6$ V bu değerlere yakındır.

## 9. Ters Tasarım Soruları

### 9.1 $R_S$ değerini bulma

Bu soruda n kanal JFET gerilim bölücüyle beslenir; $V_{DD} = 16$ V, $R_D = 1{,}8$ kΩ. Çalışma anında $V_D = 12$ V ve $V_{GS_Q} = -2$ V verilmiş, $R_S$ istenmiş. Bölücüden $V_G = 5{,}44$ V bulunmuştur.

- $R_D$ üzerindeki düşümden akım: $16 - 12 = (1{,}8\text{ kΩ})\,I_D \Rightarrow I_D = 4/1{,}8 \approx 2{,}2$ mA.
- $V_{GS} = V_G - I_D R_S \Rightarrow R_S = \dfrac{V_G - V_{GS_Q}}{I_D} = \dfrac{5{,}44 + 2}{2{,}2} \approx 3{,}35$ kΩ.

Hoca, $R_S$ bilinmeden $V_{GS}$ doğrusundan sonuca gidilemeyeceğini; bu yüzden önce verilen $V_D$'den $I_D$'nin bulunması gerektiğini anlattı. Python ile kontrol edildi ($3{,}348$ kΩ).

<!-- BELİRSİZ: Bu sorunun karesi okunmadı; bölücü direnç değerleri bilinmiyor, değerler altyazıdan alındı. -->

### 9.2 $V_{DD}$ ve $R_D$ değerlerini bulma

Soru (ekrandan, 01:05:00): Şekildeki devre için $V_{DS} = \tfrac{1}{2}V_{DD}$ ve $I_D = I_{D(on)}$ olarak belirtilmiştir. $V_{DD}$ ve $R_D$'yi bulunuz.

```text
n kanal E-MOSFET, geri beslemeli:
  V_DD ── R_D ── Drain
  Gate ── 10 MΩ ── Drain
  Source ── toprak
  V_GS(on) = 6 V, I_D(on) = 4 mA, V_GS(Th) = 3 V
```

**Çözüm:**

- Source toprakta ve gate direncinden akım akmadığı için $V_{DS} = V_{GS}$.
- Çalışma noktası $I_D = I_{D(on)} = 4$ mA, $V_{GS} = V_{GS(on)} = 6$ V.
- $V_{DS} = V_{GS} = 6\text{ V} = \tfrac{1}{2}V_{DD} \Rightarrow V_{DD} = 12$ V.
- $R_D = \dfrac{V_{DD} - V_{DS}}{I_D} = \dfrac{6\text{ V}}{4\text{ mA}} = 1{,}5$ kΩ.

## 10. p Kanal JFET

Son soruda bir p kanal JFET verilmiştir (ekrandan, 01:10:00). Hoca p kanalda akımların ters yönde aktığını, bu yüzden hesapların ve işaretlerin buna göre ayarlanması gerektiğini vurguladı. p kanal JFET'in transfer eğrisi n kanalın ayna görüntüsüdür: $I_{DSS} = 8$ mA, pinch-off $V_P = +4$ V'tadır.

```text
p kanal JFET, gerilim bölücülü kutuplama (besleme negatif):
  −20 V ── R1 = 68 kΩ ── Gate ── R2 = 20 kΩ ── toprak
  −20 V ── R_D = 2,7 kΩ ── Drain
  Source ── R_S = 1,8 kΩ ── toprak
  I_DSS = 8 mA, V_P = +4 V
```

<!-- BELİRSİZ: R_D ve R_S değerleri ile bölücünün hangi direncin üstte olduğu altyazıdan ve çözüm adımlarından alındı; devre şeması karelerde görünmedi. -->

**Çözüm (ekrandan, 01:10:00):**

$$V_G = \frac{20\text{ kΩ}(-20\text{ V})}{20\text{ kΩ} + 68\text{ kΩ}} = -4{,}55\text{ V}$$

Kirchhoff gerilim yasası: $V_G - V_{GS} + I_D R_S = 0$, yani

$$V_{GS} = V_G + I_D R_S$$

Hoca bu artı işaretinin nedenini, akımın ters yönde akması olarak açıkladı: $V_{GS} = V_G - V_S$ ifadesinde $V_S = -I_D R_S$ olur.

- $I_D = 0 \Rightarrow V_{GS} = V_G = -4{,}55$ V.
- $V_{GS} = 0 \Rightarrow I_D = -V_G/R_S = 4{,}55/1{,}8 = 2{,}53$ mA.
- Eğri için ara noktalar aynı mantıkla bulunur (bu kez pozitif tarafta): $0{,}3 \cdot 4 = 1{,}2$ V'ta $4$ mA; $2$ V'ta $2$ mA.
- Kesişim: $I_{D_Q} = 3{,}4$ mA, $V_{GS_Q} = 1{,}4$ V.

$V_{DS}$ için Kirchhoff, akım yönleri ters olduğu için tersten yazılır:

$$V_{DS} = -V_{DD} + I_D(R_D + R_S) = -20 + 3{,}4 \cdot (2{,}7 + 1{,}8) \approx -4{,}7\text{ V}$$

> **Ek bilgi (derste anlatılmadı):** Analitik çözüm (python) $I_{D_Q} \approx 3{,}32$ mA, $V_{GS_Q} \approx 1{,}42$ V ve $V_{DS} \approx -5{,}07$ V verir. Grafikle okunan değerlerdeki küçük fark, $V_{DS}$ hesabında birkaç onda bir voltluk farka yol açar.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:17): Ekrandaki $I_D$–$V_{GS}$ eğrisi hangi devre elemanına aittir?

> **Cevap (derste verildi):** n kanal JFET. Eğri negatif bir pinch-off geriliminde başlar ve $V_{GS} = 0$'da $I_{DSS}$'ye ulaşır.

**Soru 2** (ekrandan, 00:15:00): $I_{DSS} = 12$ mA ve $V_P = -6$ V olan n kanal JFET'in transfer eğrisini çiziniz.

> **Çözüm (derste verildi):** $(0;\ 12\text{ mA})$, $(-6\text{ V};\ 0)$, $(-3\text{ V};\ 3\text{ mA})$ ve $(-1{,}8\text{ V};\ 6\text{ mA})$ noktaları birleştirilir.

**Soru 3** (ekrandan, 00:20:00): $V_{GS(Th)} = 3$ V, $I_{D(on)} = 3$ mA, $V_{GS(on)} = 10$ V olan n kanal E-MOSFET için (a) $k$'yı bulunuz, (b) transfer karakteristiğini çiziniz.

> **Çözüm (derste verildi):** $k = 0{,}061 \times 10^{-3}$ A/V²; $V_{GS} = 5, 8, 10, 12, 14$ V için $I_D = 0{,}244;\ 1{,}525;\ 3;\ 4{,}94;\ 7{,}38$ mA.

**Soru 4** (ekrandan, 00:25:00): Sabit kutuplamalı n kanal JFET ($I_{DSS} = 10$ mA, $V_P = -8$ V, $V_{GG} = 2$ V, $R_D = 2$ kΩ, $V_{DD} = 16$ V) için $V_{GS_Q}$, $I_{D_Q}$, $V_{DS}$, $V_D$, $V_G$, $V_S$'yi bulunuz.

> **Çözüm (derste verildi):** $V_{GS_Q} = -2$ V, $I_{D_Q} = 5{,}625$ mA, $V_{DS} = V_D = 4{,}75$ V, $V_G = -2$ V, $V_S = 0$.

**Soru 5** (ekrandan, 00:30:00): Gerilim bölücülü n kanal JFET ($V_G = 1{,}82$ V, $R_D = 2{,}4$ kΩ, $R_S = 1{,}5$ kΩ, $V_{DD} = 16$ V, $I_{DSS} = 8$ mA, $V_P = -4$ V) için Q noktasını ve $V_D$, $V_S$, $V_{DS}$, $V_{DG}$'yi bulunuz.

> **Çözüm (derste verildi):** $I_{D_Q} = 2{,}4$ mA, $V_{GS_Q} = -1{,}8$ V, $V_D = 10{,}24$ V, $V_S = 3{,}6$ V, $V_{DS} = 6{,}64$ V, $V_{DG} = 8{,}42$ V.

**Soru 6** (ekrandan, 00:40:00): Şekil 6.29'daki n kanal D-MOSFET devresi için (a) $I_{D_Q}$ ve $V_{GS_Q}$, (b) $V_{DS}$ değerlerini bulunuz. ($V_{DD} = 18$ V, $R_1 = 110$ MΩ, $R_2 = 10$ MΩ, $R_D = 1{,}8$ kΩ, $R_S = 750\ \Omega$, $I_{DSS} = 6$ mA, $V_P = -3$ V)

> **Çözüm (derste kısmen verildi):** $I_{D_Q} \approx 3{,}1$ mA, $V_{GS_Q} \approx -0{,}8$ V. $V_{DS} = 18 - 3{,}1(2{,}55) \approx 10{,}1$ V (bu sayısal sonuç derste söylenmedi; python ile hesaplandı).

**Soru 7** (ekrandan, 00:45:00): Kendinden kutuplamalı n kanal D-MOSFET ($I_{DSS} = 8$ mA, $V_P = -8$ V, $R_S = 2{,}4$ kΩ, $R_D = 6{,}2$ kΩ, $V_{DD} = 20$ V) için Q noktasını ve $V_D$'yi bulunuz.

> **Çözüm (derste verildi):** $I_{D_Q} = 1{,}7$ mA, $V_{GS_Q} = -4{,}3$ V, $V_D = 9{,}46$ V.

**Soru 8** (ekrandan, 00:50:00): Geri beslemeli n kanal E-MOSFET ($V_{DD} = 12$ V, $R_D = 2$ kΩ, $R_G = 10$ MΩ, $I_{D(on)} = 6$ mA, $V_{GS(on)} = 8$ V, $V_{GS(Th)} = 3$ V) için Q noktasını ve $V_{DS}$'yi bulunuz.

> **Çözüm (derste verildi):** $k = 0{,}24 \times 10^{-3}$ A/V², $V_{GS_Q} \approx 6{,}4$ V, $I_{D_Q} \approx 2{,}75$ mA, $V_{DS} \approx 6{,}4$ V.

**Soru 9** (ekrandan, 00:55:00): Şekil 6.43'teki gerilim bölücülü E-MOSFET devresi ($V_{DD} = 40$ V, $R_1 = 22$ MΩ, $R_2 = 18$ MΩ, $R_D = 3$ kΩ, $R_S = 0{,}82$ kΩ, $V_{GS(Th)} = 5$ V, $I_{D(on)} = 3$ mA, $V_{GS(on)} = 10$ V) için Q noktasını ve $V_{DS}$'yi bulunuz.

> **Çözüm (derste verildi):** $V_G = 18$ V, $V_{GS_Q} \approx 12{,}5$ V, $I_{D_Q} \approx 6{,}7$ mA, $V_{DS} \approx 14{,}4$ V.

**Soru 10** (ekrandan, 01:00:00): BJT ($\beta = 80$, $R_B = 470$ kΩ) ile n kanal JFET'in ($I_{DSS} = 8$ mA, $V_P = -4$ V, $R_S = 2{,}4$ kΩ) seri bağlandığı devrede ($V_{CC} = 16$ V) $V_D$'yi bulunuz.

> **Çözüm (derste verildi):** $I_{D_Q} = 1$ mA, $V_{GS_Q} = -2{,}6$ V, $I_B = 12{,}5\ \mu$A, $V_B = 10{,}125$ V, $V_D = 9{,}425$ V.

**Soru 11** (ekrandan, 01:05:00): Örnek 6.17: Şekildeki devre için $V_{DS} = \tfrac{1}{2}V_{DD}$ ve $I_D = I_{D(on)}$ olarak belirtilmiştir ($V_{GS(on)} = 6$ V, $I_{D(on)} = 4$ mA, $V_{GS(Th)} = 3$ V, $R_G = 10$ MΩ). $V_{DD}$ ve $R_D$'yi bulunuz.

> **Çözüm (derste verildi):** $V_{DD} = 12$ V, $R_D = 1{,}5$ kΩ.

**Soru 12** (ekrandan, 01:10:00): p kanal JFET devresinde ($V_{SS} = -20$ V, bölücü $20$ kΩ ve $68$ kΩ, $R_S = 1{,}8$ kΩ, $R_D = 2{,}7$ kΩ, $I_{DSS} = 8$ mA, $V_P = +4$ V) Q noktasını ve $V_{DS}$'yi bulunuz.

> **Çözüm (derste verildi):** $V_G = -4{,}55$ V, $I_{D_Q} = 3{,}4$ mA, $V_{GS_Q} = 1{,}4$ V, $V_{DS} \approx -4{,}7$ V.

## Dersin Toparlaması

Bu derste FET'lerle ilgili soru tipleri baştan sona çözüldü. Bütün çözümler aynı iskelete dayanıyordu: önce elemanın transfer eğrisi ($I_D$–$V_{GS}$) çizilir; JFET ve D-MOSFET için $I_{DSS}$, $V_P$ ve iki ara nokta ($I_{DSS}/2 \leftrightarrow 0{,}3V_P$, $V_P/2 \leftrightarrow I_{DSS}/4$), E-MOSFET için önce $k$ bulunup birkaç $V_{GS}$ değeri kullanılır. Sonra devreden Kirchhoff ile $V_{GS}$–$I_D$ arasındaki doğrusal ilişki (kutuplama doğrusu) yazılır ve iki noktası bulunarak çizilir. Kesişim çalışma noktasını verir; geri kalan gerilimler ($V_D$, $V_S$, $V_{DS}$) bu akımla hesaplanır. Sabit kutuplamada ve $V_{GS} = 0$ olan devrede grafik gerekmez; ters tasarım sorularında ise verilen çalışma koşullarından direnç ya da besleme değeri geri hesaplanır.

Hoca, BJT ve FET yapılarının aynı temel mantıkla çözüldüğünü, formül ezberlemek yerine bu mantığın kavranması gerektiğini vurguladı. Çalışırken diyotlu dalga şekillendirme devrelerine, BJT'li kısımlara ve FET'lere birlikte dönülmesi; özellikle birim dönüşümlerine ve grafiklerin ölçekli çizilmesine dikkat edilmesi önerildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
