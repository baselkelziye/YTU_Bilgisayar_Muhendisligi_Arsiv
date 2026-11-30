# Ders 25 Genişletilmiş Notu: FET Kutuplama Soru Çözümü: JFET, D-tipi ve E-tipi MOSFET

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. FET ile BJT Farkı (Tekrar)
- 2. Üç FET Türünün Transfer Eğrileri
- 3. Transfer Eğrisi Çizim Örnekleri
- 4. Q Noktası ve Kutuplama Devresi Örnekleri
- 5. Kutuplama Devrelerinin Toplu Özeti
- 6. BJT ve FET Birlikte: Hibrit Devre
- 7. Tasarım Tipi Sorular ve P Kanallı JFET
- Örnek Sorular
- Dersin Toparlaması

## 1. FET ile BJT Farkı (Tekrar)

Dönemin son dersi tamamen örnek çözümüne ayrıldı. Çözülen sorular vizeden sonraki konulara, yani JFET, D-tipi (depletion, azaltmalı) MOSFET ve E-tipi (enhancement, çoğaltmalı) MOSFET devrelerine, ayrıca BJT ile FET'in birlikte kullanıldığı devrelere aittir. Ders, soru çözümüne geçmeden önce kısa bir tekrarla başladı.

BJT transistörler **akım kontrollüdür**. Kontrol eden akım taban akımı $I_B$'dir. $I_B$ mikroamper düzeyinde çok küçük olmasına rağmen, transistörün karakteristik parametresi $\beta$ ile çarpılarak kolektör akımını belirler: $I_C = \beta I_B$. Hesaplarda $I_C \approx I_E$ kabul edilir; silisyum transistörde baz-emiter arası gerilim $V_{BE} \approx 0{,}7$ V alınır.

FET'ler ise (JFET, D-tipi MOSFET, E-tipi MOSFET) **gerilim kontrollüdür**. Drain'den gelen akım $I_D$, gate ile source arasındaki gerilim farkı $V_{GS}$ ile kontrol edilir. Gate akımı yoktur ($I_G = 0$ A); düğüm analizinde giren akım çıkana eşit olacağından $I_D = I_S$ olur.

> **Hocanın vurgusu:** FET ile BJT arasındaki bu fark (BJT'de akımın akımı, FET'te gerilimin akımı kontrol etmesi) gözü kapalı bilinmesi gereken farktır.

## 2. Üç FET Türünün Transfer Eğrileri

Ekrandaki özet slaytta üç FET türü, sembolleri ve transfer eğrileriyle yan yana gösterildi (ekrandan, 00:15:00). Üçünde de $I_G = 0$ A, $I_D = I_S$ yazılıdır.

| Tür | Katalog parametreleri | Denklem | Eğrinin biçimi |
|---|---|---|---|
| JFET (n kanal) | $I_{DSS}$, $V_P$ | $I_D = I_{DSS}\left(1 - \frac{V_{GS}}{V_P}\right)^2$ | $V_P$'den başlar, $V_{GS}=0$'da $I_{DSS}$'ye ulaşır |
| D-tipi MOSFET (n kanal) | $I_{DSS}$, $V_P$ | aynı Shockley denklemi | $V_{GS}>0$ bölgesine de uzanır, $I_{DSS}$'yi aşar |
| E-tipi MOSFET (n kanal) | $V_T$ ($V_{GS(Th)}$), $I_{D(on)}$, $V_{GS(on)}$ | $I_D = k(V_{GS} - V_{GS(Th)})^2$, $k = \frac{I_{D(on)}}{(V_{GS(on)} - V_{GS(Th)})^2}$ | $V_{GS(Th)}$'ye kadar sıfır, sonra hızla artar |

### 2.1 JFET ve D-tipi MOSFET

JFET ve D-tipi MOSFET aynı denklemi kullanır. Hoca sembollerin önemine dikkat çekti: soruda FET'in türü her zaman açıkça yazılmaz, sembolden anlaşılmalıdır. E-tipi MOSFET sembolünde kanal kesik çizgiyle gösterilir; D-tipi sembolde kanal süreklidir.

Slayttaki yapıların hepsi n kanallıdır; hocaya göre endüstride de genelde n kanallı yapılar kullanılır. n kanallı JFET'te gate-source arasına negatif gerilim uygulanır. $V_{GS}$ negatif yönde büyüdükçe azalma (depletion) bölgesi genişler ve $I_D$ azalır. $V_{GS}$ en sonunda $V_P$ (pinch-off, kısılma gerilimi) değerine ulaştığında kanal kapanır ve $I_D = 0$ olur. Diğer uçta $V_{GS} = 0$ iken akım en büyük değerini, yani doyma akımı $I_{DSS}$'yi alır.

$I_{DSS}$ ve $V_P$, FET'in içindeki malzemeden gelen ve veri katalogunda verilen parametrelerdir. Bu formül FET'e hiçbir direnç ya da kaynak bağlanmamışken, yani "saf" haldeki karakteristik eğriyi verir.

Eğriyi çizmek için iki uç noktaya ek olarak iki kestirme nokta kullanılır:

- $V_{GS} = V_P/2$ iken $I_D = I_{DSS}\,(1/2)^2 = I_{DSS}/4$.
- $I_D = I_{DSS}/2$ iken $V_{GS} \approx 0{,}3V_P$ (çünkü $(1 - 0{,}3)^2 = 0{,}49 \approx 0{,}5$).

Bu dört nokta yetmezse formülden başka noktalar da hesaplanır. Hoca bunu sinyal işlemedeki örneklemeye benzetti: ne kadar sık örneklenirse çizilen eğri gerçek eğriye o kadar yaklaşır.

D-tipi MOSFET'in farkı, gate-source arasına **pozitif** gerilim verildiğinde de çalışabilmesidir. Hoca bunu sayılarla gösterdi: $V_P = -4$ V iken $V_{GS} = -1$ V için parantez $1 - (-1)/(-4) = 3/4$, $V_{GS} = +1$ V için $1 - (+1)/(-4) = 5/4$ olur. Kareleri $9/16$ ile $25/16$'dır; artık 1'e ekleme yapıldığı için akım hızla büyür.

### 2.2 E-tipi MOSFET

E-tipi MOSFET'te azalma bölgesi yoktur; n kanallıda pozitif $V_{GS}$ ile çalışır. Bir eşik gerilimi vardır: $V_{GS}$ bu eşiği ($V_T$ ya da $V_{GS(Th)}$) geçmeden FET iletime geçmez. Eşik aşıldıktan sonra $I_D$ hızla artar.

Bu eğri için veri katalogundan üç parametre okunur: eşik gerilimi $V_{GS(Th)}$ ile bir $(V_{GS(on)}, I_{D(on)})$ çifti. Bu değerlerle $k$ bulunur. Hoca $k$'yı, BJT'deki $\beta$ gibi transistörün karakteristik parametresi olarak tanıttı. $k$ bulunduktan sonra farklı $V_{GS}$ değerleri için $I_D$ hesaplanarak eğri çizilir.

### 2.3 Transfer eğrisi devreye değil FET'e aittir

FET'e bir devre (örneğin drain'e direnç ve $+V_{DD}$, source'a direnç ve gate'e ters bir kaynak) bağlandığında, devredeki $I_D$ artık transfer eğrisinden doğrudan okunmaz. Devrenin kendi denklemi bir doğru verir ve önemli olan, bu doğrunun transfer eğrisini kestiği noktadır. $V_D$ ya da $V_S$ hesaplanırken bu kesişim noktası kullanılır.

> **Hocanın vurgusu:** Eğri tam çizilmezse kesim noktası kayar. Birebir aynı değer beklenmiyor, ama örneğin 2,4 çıkması gereken bir değerin 1,7 bulunması kabul edilemeyecek kadar büyük bir farktır. Eğrinin özenle çizilmesi bekleniyor.

## 3. Transfer Eğrisi Çizim Örnekleri

### 3.1 JFET: $I_{DSS} = 12$ mA, $V_P = -6$ V

Soru (ekrandan, 00:30:00): $I_{DSS} = 12$ mA ve $V_P = -6$ V ile tanımlanan transfer eğrisini çiziniz.

- Uç noktalar: $V_{GS} = 0$ V'ta $I_D = 12$ mA; $V_{GS} = V_P = -6$ V'ta $I_D = 0$.
- $V_{GS} = V_P/2 = -3$ V'ta $I_D = 12/4 = 3$ mA.
- $I_D = I_{DSS}/2 = 6$ mA için $V_{GS} \approx 0{,}3 \cdot (-6) = -1{,}8$ V.

Hoca eğriyi daha iyi çizmek için iki nokta daha hesapladı:

- $V_{GS} = -1$ V: $I_D = 12\left(1 - \frac{-1}{-6}\right)^2 = 12 \cdot \frac{25}{36} \approx 8{,}33$ mA.
- $V_{GS} = -4$ V: $I_D = 12\left(1 - \frac{-4}{-6}\right)^2 = 12 \cdot \frac{4}{36} \approx 1{,}33$ mA.

Noktalar birleştirildiğinde bu JFET'in karakteristik eğrisi elde edilir. (Değerler python ile kontrol edildi.)

### 3.2 D-tipi MOSFET: $I_{DSS} = 10$ mA, $V_P = -4$ V

n kanallı D-tipi MOSFET için negatif bölge JFET'teki gibi çizilir: $V_{GS} = -2$ V'ta $I_D = 2{,}5$ mA, $V_{GS} = -1{,}2$ V'ta yaklaşık 5 mA. Pozitif bölgede ise $V_{GS} = +1$ V için

$$I_D = 10\left(1 - \frac{+1}{-4}\right)^2 = 10 \cdot (1{,}25)^2 = 15{,}625 \text{ mA}$$

bulunur. Pozitif tarafta eğrinin yükselişi daha diktir.

### 3.3 E-tipi MOSFET ve veri katalogu okuma

Soru: $V_{GS(Th)} = 3$ V olan bir E-tipi MOSFET'in transfer eğrisi, kitaptaki Şekil 5.39'da verilen katalog bilgisiyle çizilecek. Hoca bu sırada ders kitabının PDF'ini (Boylestad, *Electronic Devices and Circuit Theory*) açtı ve 2N4351 n kanallı E-tipi MOSFET'in veri sayfasını gösterdi (ekrandan, 00:35:00). Katalogda "On Characteristics" bölümündeki "On-State Drain Current" satırı, $V_{GS} = 10$ V ve $V_{DS} = 10$ V koşulunda en az $I_{D(on)} = 3{,}0$ mA verir.

Buradan:

$$k = \frac{I_{D(on)}}{(V_{GS(on)} - V_{GS(Th)})^2} = \frac{3 \text{ mA}}{(10 - 3)^2} = \frac{3}{49} \approx 0{,}061 \text{ mA/V}^2 = 0{,}061 \times 10^{-3} \text{ A/V}^2$$

Ara noktalar:

- $V_{GS} = 5$ V: $I_D = 0{,}061 \cdot (5-3)^2 \approx 0{,}245$ mA (slaytta 0,244 mA).
- $V_{GS} = 8$ V: $I_D = 0{,}061 \cdot 25 \approx 1{,}53$ mA (ara adım eklendi).
- $V_{GS} = 10$ V: $I_D = 3$ mA.

E-tipi MOSFET'te eğri çizme süreci D-tipindeki gibidir; tek fark, $k$'yı belirlemek için veri katalogunun okunması gerekmesidir.

> **Ek bilgi (derste anlatılmadı):** Katalogda eşik gerilimi tek bir değer olarak değil 1–5 V gibi bir aralık olarak verilir. Bu yüzden soruda kullanılacak eşik değeri ayrıca verilmiştir.

## 4. Q Noktası ve Kutuplama Devresi Örnekleri

Q noktası (çalışma noktası), devre denkleminin transfer eğrisini kestiği noktadır. Bulunan $I_{DQ}$ ve $V_{GSQ}$ ile devredeki diğer bütün gerilimler hesaplanır.

### 4.1 Sabit kutuplamalı JFET

Devre (ekrandan, 00:40:00):

```text
+16 V ── R_D = 2 kΩ ── D
                       JFET (n kanal), I_DSS = 10 mA, V_P = -8 V
                       S ── toprak
G ── R_G = 1 MΩ ── V_GG = 2 V kaynağı (+ ucu toprakta, - ucu R_G tarafında) ── toprak
İstenen: V_GSQ, I_DQ, V_DS, V_D, V_G, V_S
```

Gate-source çevresinde KVL yazılır. $I_G = 0$ olduğundan $R_G$ üzerinde gerilim düşümü yoktur, bu yüzden $V_{GS} = -V_{GG} = -2$ V. Source direnci olmadığı için $V_{GS}$ doğrudan bilinir ve Q noktası için kesişim aramaya gerek kalmaz. Hoca, source'ta direnç olsaydı $I_D R_S$ yüzünden bu eşitliğin bozulacağını ve o zaman kesişim aramak gerektiğini belirtti.

- $V_{GSQ} = -2$ V.
- $I_{DQ} = 10\left(1 - \frac{-2}{-8}\right)^2 = 10 \cdot (0{,}75)^2 = 5{,}625$ mA.
- $V_{DS} = V_{DD} - I_D R_D = 16 - 5{,}625 \cdot 2 = 16 - 11{,}25 = 4{,}75$ V.
- Source toprakta olduğundan $V_D = V_{DS} = 4{,}75$ V, $V_G = V_{GS} = -2$ V, $V_S = 0$ V.

Grafik olarak da çözülebilir: eğri $-8$ V ile 10 mA arasında çizilir, $V_{GS} = -2$ V'tan çıkılan dikey doğru eğriyi 5,625 mA'de keser.

### 4.2 Gerilim bölücülü JFET

Devre (ekrandan, 00:45:00):

```text
+16 V ── R_1 = 2,1 MΩ ── G ── R_2 = 270 kΩ ── toprak
+16 V ── R_D = 2,4 kΩ ── D ── (10 µF) ── V_o
G ← (5 µF) ── V_i
JFET (n kanal): I_DSS = 8 mA, V_P = -4 V
S ── R_S = 1,5 kΩ ── toprak (R_S'ye paralel 20 µF)
İstenen: (a) I_DQ ve V_GSQ, (b) V_D, (c) V_S, (d) V_DS, (e) V_DG
```

**Gate gerilimi.** Gerilim bölücüden:

$$V_G = \frac{R_2 V_{DD}}{R_1 + R_2} = \frac{270\text{ k}\Omega \cdot 16\text{ V}}{2{,}1\text{ M}\Omega + 0{,}27\text{ M}\Omega} = 1{,}82 \text{ V}$$

Hoca $V_G$ ile $V_{GS}$'nin karıştırılmaması gerektiğini söyledi: $V_G$ gate'in toprağa göre gerilimi, $V_{GS}$ gate ile source arasındaki farktır.

**Devre denklemi.** Gate-source-$R_S$ çevresinde KVL: $V_{GS} = V_G - I_D R_S = 1{,}82 - 1{,}5I_D$ ($I_D$ mA, $R_S$ kΩ). Burada $I_D$ henüz bilinmiyor; $I_D$ aslında $I_{DQ}$ olmak zorunda.

**Transfer eğrisi.** $I_{DSS} = 8$ mA, $V_P = -4$ V; $V_{GS} = -2$ V'ta $I_D = 2$ mA, $V_{GS} = -1{,}2$ V'ta $I_D = 4$ mA.

**Kutuplama doğrusu.** İki uç nokta bulunur:

- $I_D = 0$ konursa $V_{GS} = V_G = 1{,}82$ V (yatay eksende).
- $V_{GS} = 0$ konursa $I_D = V_G/R_S = 1{,}82/1{,}5 \approx 1{,}21$ mA (düşey eksende).

Bu iki noktadan geçen doğrunun eğriyi kestiği yer Q noktasıdır (ekrandan, 00:50:00): $I_{DQ} \approx 2{,}4$ mA, $V_{GSQ} \approx -1{,}8$ V.

> **Hocanın vurgusu:** Eğriyi en doğruya yakın çizmek için 4 değil 7-9 nokta formülden örneklenmeli; az nokta alınınca kesişim kayar.

**Diğer büyüklükler** ($I_{DQ} = 2{,}4$ mA ile):

- $V_D = V_{DD} - I_D R_D = 16 - 2{,}4 \cdot 2{,}4 = 10{,}24$ V.
- $V_S = I_D R_S = 2{,}4 \cdot 1{,}5 = 3{,}6$ V.
- $V_{DS} = V_D - V_S = 10{,}24 - 3{,}6 = 6{,}64$ V.
- $V_{DG} = V_D - V_G = 10{,}24 - 1{,}82 = 8{,}42$ V.

> **Ders sonrası not:** Hoca $V_{DS}$ için 7,64 V dedi; $10{,}24 - 3{,}6 = 6{,}64$ V'tur. Denklemin python ile tam çözümü $I_{DQ} \approx 2{,}42$ mA, $V_{GSQ} \approx -1{,}80$ V verir, yani grafik okuma doğrudur.

### 4.3 Gerilim bölücülü D-tipi MOSFET

Devre (ekrandan, 00:55:00):

```text
+18 V ── R_1 = 110 MΩ ── G ── R_2 = 10 MΩ ── toprak
+18 V ── R_D = 1,8 kΩ ── D ── (kondansatör) ── V_o
n kanal D-tipi MOSFET: I_DSS = 6 mA, V_P = -3 V
S ── R_S = 750 Ω ── toprak
İstenen: (a) I_DQ ve V_GSQ, (b) V_DS
```

Çözüm adımları JFET ile aynıdır:

- $V_G = 18 \cdot \frac{10}{110 + 10} = 1{,}5$ V.
- Devre denklemi: $V_{GS} = 1{,}5 - 0{,}75I_D$ ($I_D$ mA).
- Transfer eğrisi: $V_P = -3$ V, $V_{GS} = -1{,}5$ V'ta $I_D = 1{,}5$ mA, $V_{GS} = 0{,}3V_P = -0{,}9$ V'ta $I_D = 3$ mA, $V_{GS} = 0$'da 6 mA. Pozitif tarafta $V_{GS} = +1$ V için $I_D = 6(1 + 1/3)^2 \approx 10{,}67$ mA.
- Doğrunun uçları: $I_D = 0$ için $V_{GS} = 1{,}5$ V; $V_{GS} = 0$ için $I_D = 1{,}5/0{,}75 = 2$ mA.
- Grafikten $I_{DQ} \approx 3{,}1$ mA, $V_{GSQ} \approx -0{,}8$ V.

Hoca çizim sırasında $0{,}3V_P$ noktasını önce yanlış yazdı, sonra düzeltti: $I_{DSS}/2 = 3$ mA'e karşılık gelen gerilim $0{,}3 \cdot (-3) = -0{,}9$ V'tur; $V_P/2 = -1{,}5$ V ise $I_{DSS}/4 = 1{,}5$ mA'e karşılık gelir.

$V_{DS}$ için drain-source çevresinde KVL yazılır. $I_G = 0$ olduğundan $I_D = I_S$'dir:

$$V_{DS} = V_{DD} - I_D(R_D + R_S) \approx 18 - 3{,}1 \cdot (1{,}8 + 0{,}75) \approx 10{,}1 \text{ V (ara adım eklendi)}$$

> **Ek bilgi (derste anlatılmadı):** Python ile tam çözüm $I_{DQ} \approx 3{,}12$ mA, $V_{GSQ} \approx -0{,}84$ V ve $V_{DS} \approx 10{,}05$ V verir. Q noktası $V_{GS}$'nin negatif olduğu bölgede kaldığı için bu D-tipi MOSFET azaltma modunda çalışmaktadır.

### 4.4 Kendinden kutuplamalı D-tipi MOSFET

Bu devrede gate ile source arasında ayrı bir kaynak yoktur. Gate $R_G$ ile toprağa bağlıdır ve $R_G$ üzerinden akım akmadığından $V_G = 0$'dır. Bu yüzden

$$V_{GS} = -I_D R_S$$

olur. Bu doğru her zaman **orijinden** başlar: $I_D = 0$ için $V_{GS} = 0$. Hoca, şekilde açıkça yazılmasa da sembolden bu FET'in D-tipi MOSFET olduğunun anlaşılabileceğini belirtti.

Değerler (ekrandan, 01:00:00): $I_{DSS} = 8$ mA, $V_P = -8$ V, $R_S = 2{,}4$ kΩ, $R_D = 6{,}2$ kΩ, $V_{DD} = 20$ V.

- Pozitif bölgeden bir nokta: $V_{GS} = +2$ V için $I_D = 8\left(1 - \frac{+2}{-8}\right)^2 = 12{,}5$ mA.
- Doğrunun ikinci noktası: $V_{GS} = -6$ V seçilirse $I_D = -\frac{V_{GS}}{R_S} = \frac{6}{2{,}4} = 2{,}5$ mA.
- Q noktası (grafikten): $I_{DQ} = 1{,}7$ mA, $V_{GSQ} = -4{,}3$ V.
- $V_D = V_{DD} - I_D R_D = 20 - 1{,}7 \cdot 6{,}2 = 9{,}46$ V.

> **Ders sonrası not:** Denklemin python ile tam çözümü $I_{DQ} \approx 1{,}77$ mA, $V_{GSQ} \approx -4{,}24$ V verir; bununla $V_D \approx 9{,}05$ V çıkar. Slayttaki 1,7 mA ve 9,46 V grafik okumasına dayanır.

### 4.5 $V_{GS} = 0$ olan devre

Hoca bu devreyi "fixed" (sabit) bir yapı olarak tanıttı: gate doğrudan source'a bağlı olduğu için $V_{GS} = 0$'dır. O zaman $V_{GSQ} = 0$ ve Shockley denkleminde parantez $1^2 = 1$ olduğundan $I_{DQ} = I_{DSS}$ çıkar. FET doyma düzeyinde çalışır.

Örnekte $I_{DSS} = 10$ mA, $V_{DD} = 20$ V ve drain direnci 1,5 kΩ ile $V_D = 20 - 10 \cdot 1{,}5 = 5$ V bulundu. <!-- BELİRSİZ: bu devrenin karesi yok; değerler yalnız altyazıdan alındı. -->

### 4.6 Geri beslemeli E-tipi MOSFET

Soru (ekrandan, 01:05:00): Şekildeki E-tipi MOSFET için $I_{DQ}$ ve $V_{DSQ}$'yu bulunuz.

```text
+12 V ── R_D = 2 kΩ ── D ── (1 µF) ── V_o
D ── R_G = 10 MΩ ── G ← (1 µF) ── V_i
E-tipi MOSFET: I_D(on) = 6 mA, V_GS(on) = 8 V, V_GS(Th) = 3 V
S ── toprak
```

**Transfer eğrisi.** Eşik 3 V olduğu için 3 V'a kadar akım yoktur. Bilinen ikinci nokta $(8\text{ V}, 6\text{ mA})$'dir. Ara noktalar için önce $k$ bulunur:

$$k = \frac{I_{D(on)}}{(V_{GS(on)} - V_{GS(Th)})^2} = \frac{6 \text{ mA}}{(8 - 3)^2} = \frac{6}{25} = 0{,}24 \text{ mA/V}^2$$

Hoca formülde işaretin önemini vurguladı: parantez içi $V_{GS} - V_{GS(Th)}$'dir, artı değil. Ara noktalar:

- $V_{GS} = 6$ V: $I_D = 0{,}24 \cdot (6-3)^2 = 2{,}16$ mA.
- $V_{GS} = 10$ V: $I_D = 0{,}24 \cdot 49 = 11{,}76$ mA.

> **Ders sonrası not:** Hoca $V_{GS} = 6$ V için yaklaşık 1,8 mA, $V_{GS} = 10$ V için "8'li bir değer" dedi ve kendisi de yanlış hesaplamış olabileceğini belirtti; doğru değerler 2,16 mA ve 11,76 mA'dir.

**Devre denklemi.** $R_G$ üzerinden akım akmadığı için onun üzerinde gerilim düşümü yoktur, gate ile drain aynı gerilimdedir. Source toprakta olduğundan

$$V_{GS} = V_{DS} = V_{DD} - I_D R_D = 12 - 2I_D$$

Doğrunun uçları: $I_D = 0$ için $V_{GS} = 12$ V; $V_{GS} = 0$ için $I_D = 12/2 = 6$ mA. Kesişim, eğrinin 6 mA düzeyinin yarısının biraz üstünde bir akım verir. Bulunan $I_{DQ}$ ile $V_D = 12 - I_{DQ} R_D$ hesaplanır; $V_{DS}$ de $V_{GS}$'ye eşittir.

> **Ek bilgi (derste anlatılmadı):** Python ile tam çözüm $I_{DQ} \approx 2{,}79$ mA ve $V_{GSQ} = V_{DSQ} \approx 6{,}41$ V verir.

### 4.7 Gerilim bölücülü E-tipi MOSFET

Sembolden E-tipi olduğu anlaşılan bu devrede eşik $V_{GS(Th)} = 5$ V'tur ve katalog noktası $V_{GS} = 10$ V'ta 3 mA'dir. Buradan $k = 3/(10-5)^2 = 0{,}12$ mA/V$^2$. Eğri 5 V'a kadar sıfırdır, sonra yükselir.

Gate gerilimi 40 V'luk kaynak ve 22 MΩ / 18 MΩ'luk bölücüden gelir:

$$V_G = \frac{18 \cdot 40}{22 + 18} = 18 \text{ V}$$

Devre denklemi $V_{GS} = V_G - I_D R_S = 18 - 0{,}82I_D$ ($R_S = 0{,}82$ kΩ). Uçlar: $I_D = 0$ için 18 V; $V_{GS} = 0$ için $18/0{,}82 \approx 21{,}95$ mA. Doğru çizilince kesişim noktası Q noktasını verir. <!-- BELİRSİZ: bu devrenin karesi yok; direnç değerlerinin birimleri ve R_D değeri altyazıdan net değil. -->

> **Ek bilgi (derste anlatılmadı):** Python ile kesişim $I_{DQ} \approx 6{,}72$ mA, $V_{GSQ} \approx 12{,}5$ V çıkar.

## 5. Kutuplama Devrelerinin Toplu Özeti

Hoca, ekrandaki "FET Bias Configurations" tablosu üzerinden bütün devreleri özetledi (ekrandan, 01:10:00). Hepsinde amaç aynıdır: devre denkleminin, FET'in karakteristik eğrisini nerede kestiğini bulmak.

| Tür | Denklemler | Grafik çözüm |
|---|---|---|
| JFET sabit kutuplama | $V_{GSQ} = -V_{GG}$, $V_{DS} = V_{DD} - I_D R_S$ (slayttaki yazım) | $V_{GG}$'den çıkan dikey doğru |
| JFET kendinden kutuplama | $V_{GS} = -I_D R_S$, $V_{DS} = V_{DD} - I_D(R_D + R_S)$ | Orijinden geçen doğru |
| JFET gerilim bölücü | $V_G = \frac{R_2 V_{DD}}{R_1 + R_2}$, $V_{GS} = V_G - I_D R_S$, $V_{DS} = V_{DD} - I_D(R_D + R_S)$ | $V_G$ ve $V_G/R_S$ noktalarından geçen doğru |
| JFET ortak gate | $V_{GS} = V_{SS} - I_D R_S$, $V_{DS} = V_{DD} + V_{SS} - I_D(R_D + R_S)$ | $V_{SS}$ ve $V_{SS}/R_S$ noktalarından geçen doğru |
| JFET ($V_{GSQ} = 0$) | $V_{GSQ} = 0$, $I_{DQ} = I_{DSS}$ | $V_{GS} = 0$ ekseni |

> **Ders sonrası not:** Slayttaki sabit kutuplama satırında $V_{DS} = V_{DD} - I_D R_S$ yazıyor; bu devrede source direnci yoktur ve doğru ifade $V_{DS} = V_{DD} - I_D R_D$'dir (4.1'deki örnekte de böyle kullanıldı).

Hocanın sözlü özetine göre:

- Sabit kutuplamada $V_{GS} = -V_{GG}$ olduğu için Q noktası doğrudan $V_{GG}$'nin karşılığıdır, kesişim aranmaz.
- Kendinden kutuplamada orijinden çekilen doğru kullanılır.
- Gerilim bölücüde $V_G - I_D R_S$ ile biraz ötelenmiş bir noktadan doğru çekilir.
- Ortak gate'te $V_{GS} = V_{SS}$ denemez, $V_{GS} = V_{SS} - I_D R_S$ yazılmalıdır; doğru $V_{SS}$ kadar ötelenir.
- Gate-source kısa devre ise $V_{GS} = 0$ ve $I_D = I_{DSS}$ olur.

Tablonun devamında aynı yapılar D-tipi ve P tipi FET'ler için de gösterildi; denklemler aynıdır, yalnız kaynak polariteleri değişir.

## 6. BJT ve FET Birlikte: Hibrit Devre

Soru (ekrandan, 01:15:00): Şekildeki devrede $V_D$'yi bulunuz.

```text
+16 V ── R_B = 470 kΩ ── B (BJT, β = 80)
+16 V ── R_C = 3,6 kΩ ── C (BJT)
BJT E ── V_D düğümü ── JFET D
JFET (n kanal): I_DSS = 8 mA, V_P = -4 V; G ── toprak
JFET S ── R_S = 2,4 kΩ ── toprak
```

**Akımların eşitliği.** BJT ile JFET seri bağlı olduğundan $I_S = I_D = I_C \approx I_E$ olur. Bu akım JFET'in Q noktasından bulunur, yani önce JFET'in transfer eğrisi çizilir.

**JFET'in Q noktası.** Gate toprakta olduğundan $V_{GS} = -I_D R_S = -2{,}4I_D$; doğru orijinden geçer. Hoca bu doğru üzerinde $I_D = 1$ mA için $V_{GS} = -2{,}4$ V olduğunu gösterdi ve slayttaki çizimde bir yanlışlık olduğunu, 1 mA'e karşılık gelen noktanın $-2{,}4$ V'ta okunması gerektiğini söyledi. Q noktası olarak $I_D \approx 1$ mA, $V_{GS} \approx -2{,}4$ V alındı.

**BJT tarafı.**

- $I_C = \beta I_B \Rightarrow I_B = \frac{1 \text{ mA}}{80} = 12{,}5$ µA.
- $V_B = 16 - I_B \cdot 470 \text{ k}\Omega = 16 - 5{,}875 = 10{,}125$ V.
- $V_D = V_E = V_B - V_{BE} = 10{,}125 - 0{,}7 = 9{,}425$ V.

Hoca $V_E$'ye kolektör tarafından da ($16 - I_C \cdot 3{,}6$ kΩ ile önce $V_C$ bulunarak) ulaşılabileceğini söyledi.

> **Ders sonrası not:** Hoca $I_B$'yi bir yerde "12,5 mA" dedi; ekrandaki değer ve doğrusu 12,5 µA'dir. Ayrıca $V_{GS} = -2{,}4I_D$ ile Shockley denkleminin tam çözümü $I_{DQ} \approx 1{,}06$ mA, $V_{GSQ} \approx -2{,}54$ V verir ($V_{GS} = -2{,}4$ V'ta eğri 1,28 mA'dir, yani 1 mA tam kesişim değildir). Tam değerle $I_B \approx 13{,}2$ µA, $V_B \approx 9{,}77$ V, $V_D \approx 9{,}07$ V çıkar.

## 7. Tasarım Tipi Sorular ve P Kanallı JFET

### 7.1 Gerilim bölücülü JFET'te $R_S$'nin bulunması

Bu soruda istenen bir direnç değeridir. Verilenler: $V_{DD} = 16$ V, drain'de ölçülen $V_D = 12$ V, $R_D = 1{,}8$ kΩ, $V_{GSQ} = -2$ V; gerilim bölücüden $V_G = 5{,}44$ V bulunur.

Burada transfer eğrisine bakmaya gerek yoktur, çünkü $V_D$ verildiği için $I_{DQ}$ doğrudan $R_D$ üzerinden bulunur:

$$I_{DQ} = \frac{V_{DD} - V_D}{R_D} = \frac{16 - 12}{1{,}8} \approx 2{,}22 \text{ mA}$$

Sonra devre denklemi kullanılır:

$$V_{GS} = V_G - I_D R_S \Rightarrow -2 = 5{,}44 - 2{,}22 \cdot R_S \Rightarrow R_S \approx 3{,}35 \text{ k}\Omega$$

### 7.2 E-tipi MOSFET'te $V_{DD}$ ve $R_D$

Soru (ekrandan, 01:20:00): Şekil 6.53'teki devre için $V_{DS} = \tfrac12 V_{DD}$ ve $I_D = I_{D(on)}$ olarak belirtilmiştir. $V_{DD}$ ve $R_D$'yi bulunuz. FET değerleri: $V_{GS(on)} = 6$ V, $I_{D(on)} = 4$ mA, $V_{GS(Th)} = 3$ V; gate, 10 MΩ ile drain'e bağlı, source toprakta.

- $I_D = I_{D(on)} = 4$ mA olduğu söylendiğine göre $V_{GS} = V_{GS(on)} = 6$ V'tur.
- $R_G$ üzerinden akım akmadığı için $V_{DS} = V_{GS} = 6$ V.
- $V_{DS} = \tfrac12 V_{DD}$ olduğundan $V_{DD} = 12$ V.
- $R_D = \dfrac{V_{R_D}}{I_D} = \dfrac{V_{DD} - V_{DS}}{I_{D(on)}} = \dfrac{12 - 6}{4 \text{ mA}} = 1{,}5$ kΩ.

Hoca bu soruyu "bulmaca çözmek" gibi, verilen koşulları zincirleme kullanma örneği olarak anlattı.

### 7.3 P kanallı JFET

Son örnekte bir P kanallı JFET kullanıldı. P kanallı olduğu için kutuplama ve transfer eğrisi ters taraftadır: eğri sol tarafa değil sağ tarafa çizilir ve kısılma gerilimi pozitiftir ($V_P = 4$ V). Gate gerilimi bölücüden $V_G = -20 \cdot \frac{20}{88} \approx -4{,}55$ V bulunur (hoca önce $-4{,}75$ dedi, sonra 4,55 ile devam etti). Devre denklemi yine $V_{GS} = V_G - I_D R_S$ biçimindedir; $R_S = 1{,}8$ kΩ ile doğrunun akım ekseni ucu $4{,}55/1{,}8 \approx 2{,}53$ mA olur. Doğru ile eğrinin kesişimi Q noktasını verir; hoca bunu kabaca 3,4 ve 1,4 civarında okudu ve geri kalan hesapların değişmediğini söyledi. <!-- BELİRSİZ: devrenin karesi yok; I_DSS, kaynak polaritesi ve Q noktasındaki 3,4 ile 1,4 değerlerinin hangi büyüklüğe (mA ya da V) ait olduğu altyazıdan net değil. -->

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): $I_{DSS} = 12$ mA ve $V_P = -6$ V ile tanımlanan transfer eğrisini çiziniz.

> **Çözüm:** $(0\text{ V}, 12\text{ mA})$, $(-6\text{ V}, 0)$, $(-3\text{ V}, 3\text{ mA})$, $(-1{,}8\text{ V}, 6\text{ mA})$ noktaları; ek olarak $(-1\text{ V}, 8{,}33\text{ mA})$ ve $(-4\text{ V}, 1{,}33\text{ mA})$. Ayrıntı: Bölüm 3.1.

**Soru 2** (ekrandan, 00:35:00; derste sözlü): Eşik gerilimi 3 V olan 2N4351 E-tipi MOSFET'in transfer eğrisini veri katalogunu kullanarak çiziniz.

> **Çözüm:** Katalogdan $V_{GS} = 10$ V'ta $I_{D(on)} = 3$ mA; $k = 3/49 \approx 0{,}061$ mA/V$^2$. $V_{GS} = 5$ V'ta $\approx 0{,}245$ mA, 8 V'ta $\approx 1{,}53$ mA, 10 V'ta 3 mA. Ayrıntı: Bölüm 3.3.

**Soru 3** (ekrandan, 00:40:00): Şekil 6.6'daki sabit kutuplamalı JFET devresi için ($V_{DD} = 16$ V, $R_D = 2$ kΩ, $R_G = 1$ MΩ, $V_{GG} = 2$ V, $I_{DSS} = 10$ mA, $V_P = -8$ V) (a) $V_{GSQ}$, (b) $I_{DQ}$, (c) $V_{DS}$, (d) $V_D$, (e) $V_G$, (f) $V_S$ değerlerini bulunuz.

> **Çözüm:** (a) $-2$ V, (b) 5,625 mA, (c) 4,75 V, (d) 4,75 V, (e) $-2$ V, (f) 0 V. Ayrıntı: Bölüm 4.1.

**Soru 4** (ekrandan, 00:45:00): Şekil 6.24'teki gerilim bölücülü JFET devresi için ($V_{DD} = 16$ V, $R_1 = 2{,}1$ MΩ, $R_2 = 270$ kΩ, $R_D = 2{,}4$ kΩ, $R_S = 1{,}5$ kΩ, $I_{DSS} = 8$ mA, $V_P = -4$ V) (a) $I_{DQ}$ ve $V_{GSQ}$, (b) $V_D$, (c) $V_S$, (d) $V_{DS}$, (e) $V_{DG}$ değerlerini bulunuz.

> **Çözüm:** $V_G = 1{,}82$ V; grafikten $I_{DQ} \approx 2{,}4$ mA, $V_{GSQ} \approx -1{,}8$ V; $V_D = 10{,}24$ V, $V_S = 3{,}6$ V, $V_{DS} = 6{,}64$ V, $V_{DG} = 8{,}42$ V. Ayrıntı: Bölüm 4.2.

**Soru 5** (ekrandan, 00:55:00): Şekil 6.29'daki n kanallı D-tipi MOSFET için ($V_{DD} = 18$ V, $R_1 = 110$ MΩ, $R_2 = 10$ MΩ, $R_D = 1{,}8$ kΩ, $R_S = 750$ Ω, $I_{DSS} = 6$ mA, $V_P = -3$ V) (a) $I_{DQ}$ ve $V_{GSQ}$, (b) $V_{DS}$ değerlerini bulunuz.

> **Çözüm:** $V_G = 1{,}5$ V; grafikten $I_{DQ} \approx 3{,}1$ mA, $V_{GSQ} \approx -0{,}8$ V; $V_{DS} \approx 10{,}1$ V. Ayrıntı: Bölüm 4.3.

**Soru 6** (ekrandan, 01:00:00): Kendinden kutuplamalı D-tipi MOSFET ($I_{DSS} = 8$ mA, $V_P = -8$ V, $R_S = 2{,}4$ kΩ, $R_D = 6{,}2$ kΩ, $V_{DD} = 20$ V) için Q noktasını ve $V_D$'yi bulunuz.

> **Çözüm:** Grafikten $I_{DQ} = 1{,}7$ mA, $V_{GSQ} = -4{,}3$ V; $V_D = 9{,}46$ V. Ayrıntı: Bölüm 4.4.

**Soru 7** (ekrandan, 01:05:00): Şekil 6.39'daki E-tipi MOSFET için ($V_{DD} = 12$ V, $R_D = 2$ kΩ, $R_G = 10$ MΩ, $I_{D(on)} = 6$ mA, $V_{GS(on)} = 8$ V, $V_{GS(Th)} = 3$ V) $I_{DQ}$ ve $V_{DSQ}$'yu bulunuz.

> **Çözüm:** $k = 0{,}24$ mA/V$^2$, doğru $V_{GS} = 12 - 2I_D$. Derste sayısal kesişim söylenmedi ("6 mA'in yarısının biraz üstü"); python ile $I_{DQ} \approx 2{,}79$ mA, $V_{DSQ} = V_{GSQ} \approx 6{,}41$ V. Ayrıntı: Bölüm 4.6.

**Soru 8** (ekrandan, 01:15:00): Şekil 6.47'deki devrede $V_D$'yi bulunuz.

> **Çözüm:** Derste $I_D \approx 1$ mA, $I_B = 12{,}5$ µA, $V_B = 10{,}125$ V, $V_D = 9{,}425$ V bulundu. Tam çözümle $I_{DQ} \approx 1{,}06$ mA ve $V_D \approx 9{,}07$ V. Ayrıntı: Bölüm 6.

**Soru 9** (derste sözlü, 01:16:33): Gerilim bölücülü JFET devresinde $V_{DD} = 16$ V, $V_D = 12$ V, $R_D = 1{,}8$ kΩ, $V_G = 5{,}44$ V ve $V_{GSQ} = -2$ V ise $R_S$ nedir?

> **Çözüm:** $I_{DQ} = 4/1{,}8 \approx 2{,}22$ mA, $R_S = (5{,}44 + 2)/2{,}22 \approx 3{,}35$ kΩ. Ayrıntı: Bölüm 7.1.

**Soru 10** (ekrandan, 01:20:00): Şekil 6.53'teki devre için $V_{DS} = \tfrac12 V_{DD}$ ve $I_D = I_{D(on)}$ olarak verilmiştir ($V_{GS(on)} = 6$ V, $I_{D(on)} = 4$ mA, $V_{GS(Th)} = 3$ V). $V_{DD}$ ve $R_D$'yi bulunuz.

> **Çözüm:** $V_{DD} = 12$ V, $R_D = 1{,}5$ kΩ. Ayrıntı: Bölüm 7.2.

## Dersin Toparlaması

Bu son derste FET'lerin DC analizi soru çözümüyle tekrar edildi. Temel fikir şudur: FET'in transfer eğrisi yalnız FET'e aittir ve katalog parametrelerinden çizilir (JFET ve D-tipi MOSFET için $I_{DSS}$ ile $V_P$, E-tipi MOSFET için $V_{GS(Th)}$ ile $(V_{GS(on)}, I_{D(on)})$ çifti). Kutuplama devresi ise $V_{GS}$ ile $I_D$ arasında bir doğru denklemi verir. Bu doğrunun eğriyi kestiği nokta Q noktasıdır ve bulunan $I_{DQ}$ ile drain, source ve gate gerilimleri KVL ile hesaplanır. Sabit kutuplamada ve $V_{GS} = 0$ devresinde kesişim aramaya gerek kalmaz; kendinden kutuplamada doğru orijinden, gerilim bölücüde $V_G$'den başlar.

BJT ile FET'in birlikte kullanıldığı devrelerde önce FET'in Q noktasından ortak akım bulunur, sonra BJT tarafı $I_B = I_C/\beta$ ve $V_{BE} = 0{,}7$ V ile çözülür. Grafik yöntemde sonucun doğruluğu çizimin özenine bağlıdır; bu yüzden eğri için yeterince nokta hesaplanmalı ve daha fazla alıştırma için önerilen ders kitabından ek sorular çözülmelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
