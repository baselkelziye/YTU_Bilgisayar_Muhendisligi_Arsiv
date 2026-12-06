# Ders 4 Genişletilmiş Notu: Diyot, Zener ve BJT DC Analizi Soru Çözümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin kapsamı
- 2. Diyot modellerinin tekrarı
- 3. Karakteristik eğri, yük hattı ve Q-noktası
- 4. Seri ve seri-paralel diyot devreleri
- 5. Doğrultucular ve DC seviye
- 6. Zener diyot örnekleri
- 7. BJT DC analizi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin kapsamı

Bu ders, iki şubenin birlikte katıldığı bir soru çözümü oturumudur. Slayt kapağında "Electronic Circuits / Elektronik Devreler – Examples" yazar (ekrandan, 00:05:00). Hoca o güne kadar işlenen iki büyük konudan, diyotlardan ve transistörlerden sorular çözeceğini söyler. Ağırlık diyottadır. Transistör tarafında ise yalnız temel kullanım, yani denklemlerin nasıl kurulduğu gösterilir. Çalışma noktasıyla (Q-noktası) ilgili daha ayrıntılı transistör sorularının ileride ayrıca çözüleceği belirtilir. Slaytlardaki sorular İngilizce bir ders kitabının örneklerinden alınmıştır; şekil numaraları slaytta görünür.

## 2. Diyot modellerinin tekrarı

Hoca derse diyot konusunun özetiyle başlar. Derste iki tür diyottan söz edilmişti: ideal diyot ve ideal olmayan diyot.

### 2.1 "Si" ya da "Ge" ibaresi

Soru metninde "ideal olmayan diyot" diye açıkça yazmasa bile, şemada diyotun yanında "Si" ya da "Ge" gibi bir malzeme ibaresi varsa diyot ideal olmayan diyot olarak değerlendirilir. Bu ibare diyotun yapımında kullanılan katkılanmış yarı iletken malzemenin türünü gösterir ve dolayısıyla eşik (bariyer) geriliminin ne olacağını belirtir.

### 2.2 Model tablosu

Slaytta "TABLE 1.3 Diode Equivalent Circuits (Models)" tablosu gösterilir (ekrandan, 00:15:00). Tablo üç satırdan oluşur:

| Tür | Koşul | Model | Karakteristik |
|---|---|---|---|
| Parçalı doğrusal model (piecewise-linear) | – | $V_T$ kaynağı + $r_{av}$ direnci + ideal diyot (seri) | $V_T$'den sonra $r_{av}$ eğimiyle yükselen akım |
| Basitleştirilmiş model (simplified) | $R_{network} \gg r_{av}$ | $V_T$ kaynağı + ideal diyot | $V_T$'de dikey yükselen akım |
| İdeal diyot (ideal device) | $R_{network} \gg r_{av}$, $E_{network} \gg V_T$ | yalnız ideal diyot | $0$ V'ta dikey yükselen akım |

Hoca ideal olmayan diyotu, ters yönlü bir gerilim kaynağı ile iç direncin seri bağlantısı olarak modellediklerini hatırlatır. İç direnç, karakteristik eğride eşikten sonraki eğimi oluşturur. Akım bir anda sonsuza çıkmaz; direnç üzerinde bir gerilim düşümü ve dolayısıyla bir kayıp vardır. Her malzemenin üretiminde bir iç direnç oluştuğu için bu model, pratikte kullanılan diyotlara en yakın olanıdır.

İç direnç atılırsa basitleştirilmiş model kalır: yalnız bir ön bariyer gerilimi vardır. Bu gerilim diyotun iç yapısındaki silisyum, germanyum ya da galyum arsenit gibi malzemeden doğar ve bir gerilim kaynağı varmış gibi modellenir. İdeal diyotta ne gerilim kaynağı ne iç direnç vardır; anottan katoda doğru sıfır voltun üstünde bir gerilim uygulandığında diyot kısa devre gibi davranır.

> **Hocanın vurgusu:** Sorularda çoğunlukla basitleştirilmiş model kullanılacaktır. Karakteristik eğri verilmemişse eğim önemli değildir; ideal olmayan diyot denince malzemeden gelen bir iç gerilim (Si için 0,7 V, Ge için 0,3 V) kastedilir. Karakteristik eğri verilirse onunla ilgili soru ayrıca çözülür.

## 3. Karakteristik eğri, yük hattı ve Q-noktası

### 3.1 Soru ve devre

Slayttaki soru (ekrandan, 00:20:00): "Şekil 2.3a'daki seri diyot devresi için, Şekil 2.3b'deki diyot karakteristiğini kullanarak (a) $V_{D_Q}$ ve $I_{D_Q}$, (b) $V_R$ değerlerini bulun."

Devre şöyledir:

- $E = 10$ V'luk DC kaynak,
- kaynağın artı ucundan sonra seri bağlı bir Si diyot (anot kaynak tarafında, akım $I_D$ soldan sağa),
- diyottan sonra $R = 1$ kΩ direnç, direncin üzerindeki gerilim $V_R$,
- direncin alt ucu kaynağın eksi ucuna döner.

Yanındaki grafikte yatay eksen $V_D$ (V), dikey eksen $I_D$ (mA) olup eğri yaklaşık 0,5 V civarında yükselmeye başlar, 0,8 V civarında 10 mA'e ulaşır.

Diyotun yanında "Si" yazdığı için diyot ideal değildir. Karakteristik eğrideki eğim, diyotun iç direncinden gelir; bu eğim hesapla bulunmaz, üreticinin verdiği karakteristik eğriden (veri sayfası) okunur. Q harfi çalışma noktasını gösterir: diyotun bu devrede gerçekte çalıştığı gerilim ve akım çifti.

> **Ders sonrası not:** Hoca Q-noktasını "diyotun en efektif çalıştığı nokta" diye anlattı. Q-noktası (quiescent point, sükûnet ya da çalışma noktası) devrenin DC koşullarında elemanın üzerinde oluşan gerilim ve akım çiftidir; bir "verimlilik" ölçüsü değildir, devre değerleri değişince kayar.

### 3.2 Yük hattının iki ucu

Hoca iki uç durumu öğrencilere sorarak kurar.

**Diyottan akım geçmiyorsa ($I_D = 0$):** Diyot iletimde değildir, açık devre gibidir. Hoca bunu bir benzetmeyle açıklar: 10 V'luk kaynağa iletimde olmayan bir diyot bağlanıp diyotun iki ucuna voltmetre konursa voltmetre 10 V ölçer, çünkü direnç üzerinden akım geçmediği için onun üzerinde gerilim düşmez ve kaynağın bütün gerilimi diyotun uçlarında görünür. Bu yüzden $I_D = 0$ iken $V_D = E = 10$ V'tur.

**Diyotun üzerinde gerilim yoksa ($V_D = 0$):** Bir öğrencinin cevabıyla birlikte hoca bunun kısa devre durumu olduğunu söyler; diyot iletimdedir ve uçları birbirine bağlı bir tel gibidir. Bu durumda akımı yalnız direnç sınırlar:

$$I_D\big|_{V_D = 0} = \frac{E}{R} = \frac{10\text{ V}}{1\text{ k}\Omega} = 10\text{ mA}$$

Bu iki nokta (dikey eksende 10 mA, yatay eksende 10 V) birleştirilince devrenin yük hattı elde edilir. Yük hattı ile diyot karakteristiğinin kesiştiği nokta Q-noktasıdır (ekrandan, 00:25:00):

$$V_{D_Q} \cong 0{,}78\text{ V}, \qquad I_{D_Q} \cong 9{,}25\text{ mA}$$

Hoca tahtadaki çizimin ölçeksiz olduğunu belirtir: grafikte 1 V'a kadar olan aralık gösterildiği için 10 V noktası çok uzaktadır ve yük hattının eğimi çizilenden çok daha azdır. Bir öğrenci 10 mA ile 10 V arasındaki çizginin neden eğri çizildiğini sorar; hoca bunun doğru (doğrusal) olması gerektiğini, eğri görünmesinin çizim hatası olduğunu söyler.

> **Ek bilgi (derste anlatılmadı):** Yük hattı, seri devrenin KVL denklemi $E = V_D + I_D R$'nin $I_D$–$V_D$ düzlemindeki grafiğidir. Bu yüzden doğrudur ve eğimi $-1/R$'dir. Diyot hem bu denklemi hem kendi karakteristiğini aynı anda sağlamak zorunda olduğundan çalışma noktası iki eğrinin kesişimidir.

### 3.3 Direnç gerilimi

(b) şıkkında direnç üzerindeki gerilim iki yoldan bulunabilir (ekrandan, 00:25:00):

$$V_R = I_{D_Q} R = (9{,}25\text{ mA})(1\text{ k}\Omega) = 9{,}25\text{ V}$$

$$V_R = E - V_{D_Q} = 10\text{ V} - 0{,}78\text{ V} = 9{,}22\text{ V}$$

İki sonuç arasındaki küçük fark grafiğin okunma hassasiyetinden kaynaklanır; ideal olarak aynı olmalıdır. Slaytta paydada "2 kΩ" görünmesi bir baskı hatasıdır; hoca devrede direncin 1 kΩ olduğunu ayrıca belirtir.

### 3.4 Karakteristik ile 0,7 V kabulünün karşılaştırılması

Hoca bu sorunun asıl mesajını şöyle verir: "Silisyum 0,7 V'tur" demek bir yaklaşıklıktır. Basitleştirilmiş modelle çözülseydi $10 - 0{,}7 = 9{,}3$ V direnç gerilimi ve $9{,}3$ mA akım bulunurdu. Karakteristik eğri verildiğinde ise diyotun gerçek iletim gerilimi bu devre için $0{,}78$ V, akım $9{,}25$ mA çıkar. Ders kitabının çözümü de ölçeğin seçimiyle sınırlı bir tahmin olduğunu not eder.

> **Ders sonrası not:** Hoca bir öğrencinin sorusu üzerine karakteristik eğri sorularının "ideal diyotmuş gibi" çözüldüğünü söyledi. Doğrusu: yük hattının uçları ($V_D = 0$ ve $I_D = 0$) diyot modelinden bağımsız olarak devre denkleminden bulunur; ideal diyot varsayımı yapılmaz. Diyotun ideal olmamasının etkisi doğrudan karakteristik eğride yer alır ve Q-noktası bu gerçek eğri üzerinden okunur.

Hoca yöntemi pekiştirmek için tahtada uydurma bir örnek çizer (ekrandan, 00:35:00): malzemesi bilinmeyen bir "X" diyotunun karakteristiği yaklaşık 4,7–5 V civarında iletime geçiyor olsun. Aynı 10 V ve 1 kΩ'luk yük hattı bu eğriyi yaklaşık $V_D = 4{,}7$ V, $I_D = 5$ mA noktasında keser. Bu durumda diyot için "0,7 V" denemez; eşik ve çalışma noktası karakteristikten okunur.

**Soru:** Giriş 10 V yerine 7 V olsaydı yük hattı eğriyi daha aşağıda keserdi; o zaman eşik değeri de değişmez mi, yani eşik sabit değil mi? **Cevap:** Giriş gerilimi değişince yük hattının akım ekseni ucu da değişir ($7/1\text{k} = 7$ mA olur) ve diyottan geçen akım azalır. Kesişim noktasındaki gerilim de değişir ama bu değişim çok küçüktür. Q-noktası devre koşullarına bağlıdır, sabit bir değer değildir.

## 4. Seri ve seri-paralel diyot devreleri

### 4.1 Tek Si diyotlu seri devre

<!-- BELİRSİZ: Bu sorunun karesi yoktur; devre değerleri altyazıdan alındı. -->

Seri bir devrede bir Si diyot ve 2,2 kΩ'luk direnç, 8 V'luk kaynağa bağlıdır; $V_D$, $V_R$ ve $I_D$ istenir. Karakteristik verilmediği için diyot iletimdeyken üzerinde 0,7 V vardır:

$$V_R = 8 - 0{,}7 = 7{,}3\text{ V}, \qquad I_D = I_R = \frac{7{,}3\text{ V}}{2{,}2\text{ k}\Omega} = 3{,}32\text{ mA}$$

Seri hatta akım her yerde aynı olduğu için direnç akımı diyot akımına eşittir.

### 4.2 Ardışık Ge ve Si diyot

<!-- BELİRSİZ: Bu sorunun karesi yoktur; devre değerleri altyazıdan alındı. -->

12 V'luk kaynağa ardışık bir Ge (0,3 V) ve bir Si (0,7 V) diyot ile 5,6 kΩ'luk direnç bağlıdır; çıkış gerilimi $V_o$ (5,6 kΩ üzerindeki gerilim) ve akım istenir. Başka kaynak olmadığı için

$$V_o = 12 - 0{,}7 - 0{,}3 = 11\text{ V}, \qquad I_D = I_R = \frac{11\text{ V}}{5{,}6\text{ k}\Omega} = 1{,}96\text{ mA}$$

### 4.3 İki kaynaklı seri devre

Slayttaki soru (ekrandan, 00:40:00): "Şekil 2.27'deki seri DC devresi için $I$, $V_1$, $V_2$ ve $V_o$'yu bulun."

Devre:

- $E_1 = +10$ V kaynağından sonra $R_1 = 4{,}7$ kΩ (üzerindeki gerilim $V_1$),
- ardından iletim yönünde bir Si diyot,
- diyottan sonraki düğüm $V_o$ çıkış ucudur (açık uç),
- bu düğümden aşağı $R_2 = 2{,}2$ kΩ (üzerindeki gerilim $V_2$),
- $R_2$'nin alt ucu $E_2 = -5$ V kaynağına bağlıdır.

Hoca önceki sorudan farkı vurgular: orada $R_2$'nin alt ucu topraktaydı, burada $-5$ V'a bağlıdır. Bu yüzden $V_o$, $V_2$'ye eşit değildir; $V_o = V_2 - 5$ V olur. Devreyi daha düzgün görmek için kaynakları toprağa göre yeniden çizer: 10 V kaynak, 4,7 kΩ, 0,7 V, 2,2 kΩ ve ters yönlü 5 V kaynak tek bir çevrede.

KVL'yi (Kirchhoff'un gerilimler yasası: bir çevredeki elemanların gerilimlerinin toplamı sıfırdır) uygular. Çıkış ucu açık olduğundan $V_o$ ucundan akım çıkmaz, bütün çevrede aynı $I$ akımı dolaşır:

$$10 - 4{,}7\text{k}\cdot I - 0{,}7 - 2{,}2\text{k}\cdot I + 5 = 0$$

Hoca önce toplamı yanlış yazar ($14{,}3/2{,}5$k); bir öğrencinin uyarısıyla dirençlerin toplamının $6{,}9$ kΩ olduğunu düzeltir:

$$I = \frac{14{,}3\text{ V}}{6{,}9\text{ k}\Omega} \approx 2{,}07\text{ mA}$$

Sonrasını hoca yöntem olarak bırakır: $V_1 = 4{,}7\text{k}\cdot I$, $V_2 = 2{,}2\text{k}\cdot I$, $V_o = V_2 - 5$ V. Sayısal değerler (derste hesaplanmadı, python ile hesaplandı):

$$V_1 \approx 9{,}74\text{ V}, \qquad V_2 \approx 4{,}56\text{ V}, \qquad V_o \approx -0{,}44\text{ V}$$

### 4.4 Seri-paralel devre: iki Si diyot

Slayttaki soru (ekrandan, 00:45:00): "Şekil 2.36'daki devre için $I_1$, $I_2$ ve $I_{D_2}$ akımlarını bulun."

Devre:

- $E = 20$ V kaynağının artı ucundan sonra seri Si diyot $D_1$,
- $D_1$'den sonraki düğümden iki paralel kol: aşağı doğru Si diyot $D_2$ ve sağda $R_1 = 3{,}3$ kΩ,
- iki kolun alt uçları birleşir (düğüm a) ve $R_2 = 5{,}6$ kΩ üzerinden kaynağın eksi ucuna döner.

Uygulanan gerilim iki diyotu da iletime sokar. $D_2$ ile $R_1$ paralel olduğu için $R_1$ üzerinde de $D_2$'nin 0,7 V'u vardır:

$$I_1 = \frac{V_{T_2}}{R_1} = \frac{0{,}7\text{ V}}{3{,}3\text{ k}\Omega} = 0{,}212\text{ mA}$$

Dış çevrede KVL:

$$-V_2 + E - V_{T_1} - V_{T_2} = 0 \;\Rightarrow\; V_2 = 20 - 0{,}7 - 0{,}7 = 18{,}6\text{ V}$$

$$I_2 = \frac{V_2}{R_2} = \frac{18{,}6\text{ V}}{5{,}6\text{ k}\Omega} = 3{,}32\text{ mA}$$

Alt düğümde (a) KCL: düğüme girenler çıkanlara eşittir, $I_{D_2} + I_1 = I_2$:

$$I_{D_2} = 3{,}32 - 0{,}212 = 3{,}108\text{ mA}$$

## 5. Doğrultucular ve DC seviye

### 5.1 Yarım dalga doğrultucu

Slayttaki soru (ekrandan, 00:50:00):

- (a) Şekil 2.48'deki devrenin çıkışı $v_o$'yu çizin ve çıkışın DC seviyesini bulun.
- (b) İdeal diyot yerine silisyum diyot kullanılırsa (a)'yı tekrarlayın.
- (c) $V_m$ 200 V'a çıkarılırsa (a) ve (b)'yi tekrarlayıp karşılaştırın.

Devrede giriş $v_i$, tepe değeri 20 V olan bir sinüstür. Diyot, giriş ile çıkış arasında ters yönde (katodu giriş tarafında) seri bağlıdır; çıkış $v_o$, 2 kΩ'luk $R$ direncinin üzerindeki gerilimdir.

Hoca önce $V_o$'nun direnç üzerindeki gerilim olduğunun akılda tutulması gerektiğini söyler. Pozitif yarım periyotta diyot akım geçirmez, çıkış sıfırdır. Negatif yarım periyotta diyot iletime geçer ve çıkışta negatif yarım dalgalar görülür; tepe değeri $-20$ V'tur.

DC seviyesi için hoca AC sinyalleri hatırlatır: periyodik sinyaller belirli bir periyotta kendini tekrar eder ve durağan biçimde incelenebilmesi için ortalaması alınır. Tam sinüsün ortalaması sıfırdır, çünkü pozitif ve negatif yarılar birbirini götürür. Bir yarı silinirse ortalama sıfırdan farklı olur. Bu, yarım dalga için tepe değerin 0,318 katıdır; frekans ne olursa olsun oran değişmez. Hoca bunu bir kare dalga benzetmesiyle de anlatır: 0 ile 10 V arasında gidip gelen bir kare dalganın DC bileşeni 5 V'tur.

$$V_{dc} = -0{,}318\,V_m = -0{,}318(20\text{ V}) = -6{,}36\text{ V}$$

Eksi işaret, çıkışın şekilde tanımlanan yönün tersine olduğunu gösterir.

> **Ek bilgi (derste anlatılmadı):** 0,318 sayısı $1/\pi$'dir. Yarım dalga doğrultulmuş sinüsün bir periyottaki ortalaması $\frac{1}{T}\int_0^{T/2} V_m \sin(\omega t)\,dt = V_m/\pi$ olarak bulunur. Tam dalga doğrultmada iki yarım dalga olduğundan ortalama $2V_m/\pi \approx 0{,}636\,V_m$'dir.

(b) şıkkında diyot silisyum olursa çıkışın tepe değeri $20 - 0{,}7 = 19{,}3$ V olur:

$$V_{dc} = -0{,}318(19{,}3\text{ V}) \approx -6{,}14\text{ V}$$

(c) şıkkında giriş 200 V'a çıkarılırsa iki durum arasındaki fark yine yaklaşık $0{,}318 \cdot 0{,}7 \approx 0{,}22$ V kalır ($-63{,}6$ V ve yaklaşık $-63{,}38$ V). Hoca bunu, 0,7 V'luk eşik geriliminin yüksek gerilimlerde ihmal edilebilir bir "kayıp payı" olmasıyla açıklar. Si diyotla çıkışın tepe noktası $20 - 0{,}7$ V olur.

### 5.2 Köprü devresi (iki diyot, üç direnç)

Slayttaki soru (ekrandan, 00:55:00): "Şekil 2.63'teki devre için çıkış dalga biçimini belirleyin, çıkışın DC seviyesini ve her diyotun gereken PIV değerini hesaplayın."

Giriş, tepe değeri 10 V olan bir sinüstür. Köprünün üst iki kolunda birer diyot, alt iki kolunda birer 2 kΩ direnç, köprünün ortasında (çıkış $v_o$) bir 2 kΩ direnç vardır. Tam dalga köprüden farkı, iki kolda diyot yerine direnç bulunmasıdır.

Pozitif yarım periyotta akım iletimdeki diyottan geçer, ortadaki 2 kΩ'dan geçerek karşı alt koldaki dirençle girişin diğer ucuna döner. Aynı anda akımın bir kısmı da doğrudan alt koldaki dirençten geçer. Yeniden çizildiğinde devre şöyledir (ekrandan, 00:55:00): giriş uçları arasında iki paralel kol vardır; birinde iki 2 kΩ direnç seridir (biri çıkış direnci), diğerinde tek 2 kΩ direnç vardır. Çıkış gerilimi seri koldaki gerilim bölücüden bulunur:

$$v_o = \tfrac{1}{2} v_i, \qquad V_{o,max} = \tfrac{1}{2}(10\text{ V}) = 5\text{ V}$$

Negatif yarım periyotta diyotların rolü değişir. Akım ortadaki dirençten yine aynı yönde geçer, bu yüzden çıkışta yine pozitif bir yarım dalga görülür. Sonuç, tepe değeri 5 V olan tam dalga doğrultulmuş bir işarettir. Arada boşluk olmadığından DC seviye yarım dalganın iki katıdır:

$$V_{dc} = 0{,}636 \cdot 5\text{ V} = 3{,}18\text{ V}$$

<!-- BELİRSİZ: Sorunun PIV kısmı derste ele alınmadı. -->

### 5.3 DC ofsetli sinüs

<!-- BELİRSİZ: Bu sorunun karesi yoktur ve altyazıdaki değerler kendi içinde tutarsızdır. Hoca girişi "20 V tepeden tepeye sinüs ve 5 V DC ofset" diye tanımlar, sonra çıkışın 25 V'a kadar çıktığını ve yaklaşık −5 V'un altında kesime girdiğini söyler. Devre şeması ve tam değerler karelerden doğrulanamadı. -->

Bir sonraki soruda girişe, sinüse eklenmiş bir DC bileşen (ofset) içeren bir işaret uygulanır ve $R$ direnci üzerindeki çıkışın çizilmesi istenir. Hoca yorumunu şöyle yapar: ofset gerilimi diyotu iletime sokar, bu yüzden başlangıçta çıkışta bu DC değer okunur. Pozitif yönde giriş arttıkça çıkış da artar. Negatif yarım periyotta giriş belli bir değerin altına inince diyot kesime geçer ve çıkışta bir şey görülmez; giriş tekrar bu değerin üstüne çıkınca çıkış yeniden girişi izler.

## 6. Zener diyot örnekleri

### 6.1 Zener'in çalışması

Hoca zener diyotu kısaca tekrarlar. Zener diyotun üzerinde yazan zener gerilimi, ters yönde diyotun üzerine düşen gerilim bu değerin üstüne çıkarsa diyotun iletime geçeceğini söyler. Gerilim zener geriliminin altındaysa diyot iletime geçmez ve zener akımı sıfırdır. Diyot üzerinde verilen güç değeri ($P_{ZM}$) diyotun dayanabileceği en büyük güçtür; $P = IV$ olduğu ve gerilim bilindiği için bu değer aslında üzerinden geçebilecek en büyük akımı belirler.

### 6.2 Zener regülatör: zener kesimde mi, iletimde mi?

Slayttaki soru (ekrandan, 01:00:00):

- (a) Şekil 2.109'daki zener diyot devresi için $V_L$, $V_R$, $I_Z$ ve $P_Z$'yi bulun.
- (b) $R_L = 3$ kΩ için (a)'yı tekrarlayın.

Devre:

- $V_i = 16$ V'luk kaynak,
- seri $R = 1$ kΩ (üzerindeki gerilim $V_R$),
- sonraki düğümden toprağa ters yönde bağlı zener ($V_Z = 10$ V, $P_{ZM} = 30$ mW),
- zenere paralel yük $R_L = 1{,}2$ kΩ (üzerindeki gerilim $V_L$).

**(a)** İlk adım zeneri devreden çıkarıp kalan gerilim bölücüyle yük gerilimini bulmaktır. Zener yüke paralel olduğu için zener üzerindeki gerilim de bu değere eşittir; yük gerilimini bulmak zenerin iletimde mi kesimde mi olduğunu anlamaya yeter:

$$V = \frac{R_L V_i}{R + R_L} = \frac{1{,}2\text{ k}\Omega \cdot 16\text{ V}}{1\text{ k}\Omega + 1{,}2\text{ k}\Omega} = 8{,}73\text{ V}$$

$8{,}73$ V, $V_Z = 10$ V'un altında olduğundan zener kesimdedir, açık devre gibidir (ekrandan, 01:05:00):

$$V_L = 8{,}73\text{ V}, \quad V_R = 16 - 8{,}73 = 7{,}27\text{ V}, \quad I_Z = 0, \quad P_Z = V_Z I_Z = 0\text{ W}$$

Hoca kesim durumundaki analizin, normal diyotun kesimdeki analiziyle aynı olduğunu belirtir.

**(b)** $R_L = 3$ kΩ olursa açık devre yük gerilimi

$$V = \frac{3 \cdot 16}{1 + 3} = 12\text{ V}$$

olur. Bu değer 10 V'tan büyük olduğu için zener iletime geçer. İletimdeki zener, tıpkı normal diyotta 0,7 V okunması gibi, üzerinde yazan değeri gösterir; yük gerilimi 10 V'a sabitlenir:

$$V_L = V_Z = 10\text{ V}, \qquad V_R = 16 - 10 = 6\text{ V}$$

> **Ders sonrası not:** Hoca 6 V'u bir yerde "yük direnci üzerindeki gerilim" diye söyledi. 6 V seri $R = 1$ kΩ direncinin gerilimidir; yük üzerindeki gerilim 10 V'tur.

Akımlar:

$$I_L = \frac{10\text{ V}}{3\text{ k}\Omega} = 3{,}33\text{ mA}, \qquad I_R = \frac{6\text{ V}}{1\text{ k}\Omega} = 6\text{ mA}$$

Düğümde seri dirençten gelen akım zener ile yük arasında paylaşılır:

$$I_Z = I_R - I_L = 6 - 3{,}33 = 2{,}67\text{ mA}$$

$$P_Z = V_Z I_Z = 10\text{ V} \cdot 2{,}67\text{ mA} \approx 26{,}7\text{ mW}$$

> **Ders sonrası not:** Hoca güç değerini "26 watt" diye söyledi; birim miliwatt'tır, değer yaklaşık 26,7 mW'tır.

Bu değer $P_{ZM} = 30$ mW sınırının altında kaldığı için diyot çalışabilir; sınır aşılsaydı diyot bozulabilirdi.

### 6.3 Zener'i iletimde tutan yük aralığı

Slayttaki soru (ekrandan, 01:10:00):

- (a) Şekil 2.113'teki devre için $V_{R_L}$'nin 10 V'ta tutulmasını sağlayacak $R_L$ ve $I_L$ aralığını bulun.
- (b) Diyotun en büyük güç değerini bulun.

Devre: $V_i = 50$ V, seri $R = 1$ kΩ, zener $V_Z = 10$ V, $I_{ZM} = 32$ mA, zenere paralel değişken yük $R_L$.

Hoca zenerin iletimde kalması için iki koşul olduğunu söyler: zener gerilimi aşılmalı (yük üzerinde en az 10 V olmalı) ve zenerden geçen akım üst sınır olan $I_{ZM}$'yi aşmamalıdır.

**En küçük yük direnci.** Yük üzerinde tam 10 V oluşması için gerilim bölücü yazılır:

$$\frac{50 \cdot R_L}{R_L + 1\text{ k}} = 10\text{ V} \;\Rightarrow\; R_{L,min} = \frac{R V_Z}{V_i - V_Z} = \frac{(1\text{ k}\Omega)(10\text{ V})}{50 - 10} = 250\,\Omega$$

**Seri direnç akımı.** Zener iletimdeyken seri direnç üzerinde $V_R = 50 - 10 = 40$ V vardır:

$$I_R = \frac{40\text{ V}}{1\text{ k}\Omega} = 40\text{ mA}$$

**En küçük yük akımı.** Zener en fazla 32 mA çekebildiğine göre geri kalan akım yüke gitmelidir:

$$I_{L,min} = I_R - I_{ZM} = 40 - 32 = 8\text{ mA}$$

**En büyük yük direnci.** Yükte 10 V ve 8 mA olduğunda:

$$R_{L,max} = \frac{V_Z}{I_{L,min}} = \frac{10\text{ V}}{8\text{ mA}} = 1{,}25\text{ k}\Omega$$

Yük akımının en büyük değeri ise zener akımı sıfıra yaklaştığında, yani bütün 40 mA yüke gittiğinde oluşur ($R_L = 250\,\Omega$ durumu). Slayttaki grafikler $V_L$'nin $R_L = 250\,\Omega$ ile $1{,}25$ kΩ arasında, $I_L$'nin 8 mA ile 40 mA arasında 10 V'ta sabit kaldığını gösterir.

**(b)** Zenerin en büyük gücü:

$$P_{max} = V_Z I_{ZM} = (10\text{ V})(32\text{ mA}) = 320\text{ mW}$$

Hoca soruyu özünde bir gerilim ve akım bölücü sorusu olarak özetler: zener akımı en büyükken ve zener gerilimi 10 V iken yüke ne kaldığı aranır.

## 7. BJT DC analizi

### 7.1 Transistör tekrarı

Hoca transistör sorularında ayrıntıya girmeyeceğini, ama denklemlerin kurulmasıyla ilgili soruların sorulabileceğini söyler. Transistörün doğru çalışması için baz-emetör arası doğru kutuplanmalı, baz-kolektör arası ters kutuplanmalıdır. Tipi belirlemek için okun yönüne bakılır; okun bulunduğu bacak emetördür. Slayttaki transistörde ok dışarı doğrudur, yani transistör npn'dir.

Transistör tahtada ilk anlatıldığında birbirine ters bağlı iki diyot gibi çizilmişti. Baz-emetör arasındaki diyot anodu bazda, katodu emetörde olan bir diyottur; silisyum ise üzerinde 0,7 V düşer.

**Soru:** Baz-emetör gerilimi her zaman bir diyot gibi mi düşünülecek? **Cevap:** Evet. Baz-emetör arasındaki gerilim düşümü her zaman bir diyottaki gibidir; malzemeye göre 0,7 V ya da 0,3 V alınır. Malzeme belirtilmemişse silisyum kabul edilir.

### 7.2 Sabit kutuplama

Slayttaki soru (ekrandan, 01:15:00): "Şekil 4.7'deki sabit kutuplamalı devre için (a) $I_{B_Q}$ ve $I_{C_Q}$, (b) $V_{CE_Q}$, (c) $V_B$ ve $V_C$, (d) $V_{BC}$ değerlerini bulun."

Devre:

- $V_{CC} = +12$ V,
- $V_{CC}$'den baza $R_B = 240$ kΩ,
- $V_{CC}$'den kolektöre $R_C = 2{,}2$ kΩ,
- emetör doğrudan toprakta,
- $\beta = 50$,
- girişte ve çıkışta 10 µF'lık kuplaj kondansatörleri (ac input, ac output).

Akım $V_{CC}$'den gelir ve ikiye ayrılır: sol kolda baz akımı $I_B$, sağ kolda kolektör akımı $I_C$. Baz çevresi için KVL (ekrandan, 01:15:00):

$$12 - I_B \cdot 240\text{ k}\Omega - 0{,}7 = 0 \;\Rightarrow\; I_{B_Q} = \frac{12 - 0{,}7}{240\text{ k}\Omega} = 47{,}08\,\mu\text{A}$$

> **Hocanın vurgusu:** Bu tür sorularda baz akımı çok küçük, mikroamper mertebesinde çıkar. Kolektör ve emetör akımları ise miliamper mertebesindedir; aradaki fark büyük olmalıdır.

Kolektör akımı $\beta$ bağıntısından bulunur (ekrandan, 01:20:00):

$$I_{C_Q} = \beta I_{B_Q} = 50 \cdot 47{,}08 \times 10^{-6} = 2{,}35\text{ mA}$$

Kolektör çevresi:

$$12 - I_C R_C - V_{CE} = 0 \;\Rightarrow\; V_{CE_Q} = 12 - (2{,}35\text{ mA})(2{,}2\text{ k}\Omega) = 6{,}83\text{ V}$$

(Yuvarlanmamış $I_C$ ile değer yaklaşık 6,82 V çıkar.)

**Soru:** $I_C$'li terimi neden eksi aldık? **Cevap:** Kaynaktan gelen akım $R_C$ üzerinde bir gerilim düşümü oluşturur; kaynak gerilimi çevre boyunca bu düşümler kadar azalır. $V_{CE}$'nin de çıkarılmasının nedeni, kolektör-emetör geriliminin işaret yönünün çevrenin dolaşma yönüne göre ters olmasıdır.

Emetör doğrudan toprakta olduğu için toprağa göre gerilimler doğrudan çift indisli gerilimlere eşittir:

$$V_B = V_{BE} = 0{,}7\text{ V}, \qquad V_C = V_{CE} = 6{,}83\text{ V}$$

Hoca bunun nedenini açıklar: emetör ile toprak arasında gerilim oluşturabilecek bir eleman yoktur, yani emetör 0 V'tadır. Emetörde bir direnç olsaydı $I_E$ bulunup bu dirençle çarpılır ve $V_{BE}$ ile $V_{CE}$'ye eklenirdi.

Baz-kolektör gerilimi:

$$V_{BC} = V_B - V_C = 0{,}7 - 6{,}83 = -6{,}13\text{ V}$$

Eksi işaret baz-kolektör ekleminin ters kutuplandığını gösterir; doğrusal yükseltme için olması gereken budur.

### 7.3 Emetör kararlı kutuplama

Hoca devam etmeden önce, emetöre bir direnç bağlanırsa baz çevresi denkleminin değişeceğini söyler: denkleme $- I_E R_E$ terimi eklenir ve $V_B = V_{BE} + I_E R_E$ olur.

Slayttaki soru (ekrandan, 01:25:00): "Şekil 4.22'deki emetör kutuplamalı devre için (a) $I_B$, (b) $I_C$, (c) $V_{CE}$, (d) $V_C$, (e) $V_E$, (f) $V_B$, (g) $V_{BC}$ değerlerini bulun."

Devre:

- $V_{CC} = +20$ V,
- $V_{CC}$'den baza $R_B = 430$ kΩ,
- $V_{CC}$'den kolektöre $R_C = 2$ kΩ,
- emetörden toprağa $R_E = 1$ kΩ ve buna paralel 40 µF'lık kondansatör,
- $\beta = 50$,
- girişte ve çıkışta 10 µF'lık kuplaj kondansatörleri.

DC analiz yapıldığı için kondansatörler devreden atılır (açık devre).

Hoca öğrencilere $R_E$'nin neden $(\beta + 1)$ ile çarpıldığını sorar ve temel bağıntıları hatırlatır (ekrandan, 01:25:00):

$$I_B + I_C = I_E, \qquad I_C = \beta I_B \;\Rightarrow\; I_E = (1 + \beta) I_B$$

Baz çevresi:

$$20 - 430\text{k}\cdot I_B - 0{,}7 - 1\text{k}\cdot I_E = 0$$

$I_E$ yerine $(1 + \beta) I_B$ konunca:

$$19{,}3 - 430\text{k}\cdot I_B - (1 + \beta)\cdot 1\text{k}\cdot I_B = 0$$

$$I_B = \frac{V_{CC} - V_{BE}}{R_B + (\beta + 1) R_E} = \frac{19{,}3\text{ V}}{430\text{ k}\Omega + 51\text{ k}\Omega} = \frac{19{,}3\text{ V}}{481\text{ k}\Omega} = 40{,}1\,\mu\text{A}$$

> **Hocanın vurgusu:** Sınavlarda denklemleri adım adım, işaretleri karıştırmadan yazın; o zaman çözüm çok basit bir denkleme iner.

Kolektör akımı:

$$I_C = \beta I_B = 50 \cdot 40{,}1\,\mu\text{A} \approx 2{,}01\text{ mA}$$

Kolektör-emetör gerilimi (ekrandan, 01:25:00):

$$V_{CE} = V_{CC} - I_C (R_C + R_E) = 20 - (2{,}01\text{ mA})(2\text{ k}\Omega + 1\text{ k}\Omega) = 20 - 6{,}03 = 13{,}97\text{ V}$$

Hoca burada $I_E \approx I_C$ yaklaşımını hatırlatır: baz akımı çok küçük olduğu için emetör akımı kolektör akımına eşit alınabilir. Böylece $R_C$ üzerinde $2 \cdot 2{,}01 = 4{,}02$ V, $R_E$ üzerinde yaklaşık 2 V düşer ve $V_{CE} \approx 20 - 6 = 14$ V bulunur; bu ayrıntılı sonuçla (13,97 V) neredeyse aynıdır.

Diğer gerilimler:

$$V_C = V_{CC} - I_C R_C = 20 - 4{,}02 = 15{,}98\text{ V}$$

$$V_E = V_C - V_{CE} = 15{,}98 - 13{,}97 = 2{,}01\text{ V}$$

$$V_B = V_{BE} + V_E = 0{,}7 + 2{,}01 \approx 2{,}71\text{ V}$$

$$V_{BC} = V_B - V_C = 2{,}71 - 15{,}98 = -13{,}27\text{ V}$$

Hoca $V_B$'yi yaklaşık $0{,}7 + 2 = 2{,}7$ V diye hesaplar. $V_{BC}$'nin yine negatif çıkması, transistörün çalışma prensibi gereği baz-kolektör ekleminin ters kutuplandığını doğrular. $V_C$, $V_{CE}$'ye $V_E$ eklenerek ya da $V_{CC}$'den $R_C$ düşümü çıkarılarak, iki yoldan da bulunabilir.

> **Ek bilgi (derste anlatılmadı):** Baz çevresi denkleminde $R_E$'nin $(\beta+1)R_E$ olarak görünmesine "yansıyan direnç" denir: emetör direnci baz tarafından bakıldığında $(\beta+1)$ kat büyük görünür. Bu yüzden $R_E$, küçük değerli olsa bile baz akımını belirgin biçimde azaltır ve çalışma noktasını $\beta$ değişimlerine karşı daha kararlı yapar.

## Örnek Sorular

Aşağıdaki soruların hepsi derste ekranda gösterilmiş ve çözülmüştür; çözümler yukarıdaki bölümlerde adım adım verilmiştir.

**Soru 1** (ekrandan, 00:20:00): $E = 10$ V, seri Si diyot ve $R = 1$ kΩ'dan oluşan devrede, diyot karakteristiği grafikle verilmiştir (eğri yaklaşık 0,8 V'ta 10 mA'e ulaşır). (a) $V_{D_Q}$ ve $I_{D_Q}$, (b) $V_R$ değerlerini bulun.

> **Çözüm:** Yük hattı uçları $I_D = E/R = 10$ mA ve $V_D = E = 10$ V. Kesişim: $V_{D_Q} \cong 0{,}78$ V, $I_{D_Q} \cong 9{,}25$ mA. $V_R = I_{D_Q} R = 9{,}25$ V (ya da $E - V_{D_Q} = 9{,}22$ V).

**Soru 2** (ekrandan, 00:40:00): $E_1 = 10$ V, $R_1 = 4{,}7$ kΩ, Si diyot, $R_2 = 2{,}2$ kΩ ve $E_2 = -5$ V'tan oluşan seri devrede $I$, $V_1$, $V_2$ ve $V_o$'yu bulun.

> **Çözüm:** KVL: $10 + 5 - 0{,}7 = I(4{,}7\text{k} + 2{,}2\text{k})$, $I = 14{,}3/6{,}9\text{k} \approx 2{,}07$ mA. Derste yöntem olarak bırakılan değerler (python ile hesaplandı): $V_1 \approx 9{,}74$ V, $V_2 \approx 4{,}56$ V, $V_o = V_2 - 5 \approx -0{,}44$ V.

**Soru 3** (ekrandan, 00:45:00): $E = 20$ V, seri Si diyot $D_1$, ardından paralel Si diyot $D_2$ ve $R_1 = 3{,}3$ kΩ, dönüşte $R_2 = 5{,}6$ kΩ. $I_1$, $I_2$ ve $I_{D_2}$'yi bulun.

> **Çözüm:** $I_1 = 0{,}7/3{,}3\text{k} = 0{,}212$ mA; $V_2 = 20 - 1{,}4 = 18{,}6$ V, $I_2 = 18{,}6/5{,}6\text{k} = 3{,}32$ mA; $I_{D_2} = I_2 - I_1 = 3{,}108$ mA.

**Soru 4** (ekrandan, 00:50:00): Tepe değeri 20 V olan sinüs, ters bağlı diyot ve 2 kΩ yükten oluşan yarım dalga doğrultucuda (a) $v_o$'yu çizin ve DC seviyesini bulun, (b) diyot silisyum olursa tekrarlayın, (c) $V_m = 200$ V için karşılaştırın.

> **Çözüm:** (a) Çıkış yalnız negatif yarım periyotlarda vardır, $V_{dc} = -0{,}318 \cdot 20 = -6{,}36$ V. (b) $V_{dc} = -0{,}318 \cdot 19{,}3 \approx -6{,}14$ V. (c) $-63{,}6$ V ve yaklaşık $-63{,}38$ V; fark yine yaklaşık 0,22 V, bağıl olarak önemsiz.

**Soru 5** (ekrandan, 00:55:00): Üst kollarında iki diyot, alt kollarında ve ortasında 2 kΩ dirençler bulunan köprüye tepe değeri 10 V olan sinüs uygulanıyor. Çıkış dalga biçimini ve DC seviyesini bulun.

> **Çözüm:** Her iki yarım periyotta $v_o = v_i/2$ ve aynı yönde; tepe değeri 5 V olan tam dalga işaret. $V_{dc} = 0{,}636 \cdot 5 = 3{,}18$ V. (PIV kısmı derste ele alınmadı.)

**Soru 6** (ekrandan, 01:00:00): $V_i = 16$ V, $R = 1$ kΩ, $V_Z = 10$ V, $P_{ZM} = 30$ mW'lık zener regülatörde $R_L = 1{,}2$ kΩ için $V_L$, $V_R$, $I_Z$, $P_Z$'yi bulun; $R_L = 3$ kΩ için tekrarlayın.

> **Çözüm:** $R_L = 1{,}2$ kΩ: $V = 8{,}73$ V < 10 V, zener kesimde; $V_L = 8{,}73$ V, $V_R = 7{,}27$ V, $I_Z = 0$, $P_Z = 0$. $R_L = 3$ kΩ: açık devre gerilimi 12 V, zener iletimde; $V_L = 10$ V, $V_R = 6$ V, $I_L = 3{,}33$ mA, $I_R = 6$ mA, $I_Z = 2{,}67$ mA, $P_Z \approx 26{,}7$ mW (< 30 mW).

**Soru 7** (ekrandan, 01:10:00): $V_i = 50$ V, $R = 1$ kΩ, $V_Z = 10$ V, $I_{ZM} = 32$ mA. $V_{R_L}$'yi 10 V'ta tutacak $R_L$ ve $I_L$ aralığını ve diyotun en büyük güç değerini bulun.

> **Çözüm:** $R_{L,min} = 250\,\Omega$; $I_R = 40$ mA; $I_{L,min} = 8$ mA, $R_{L,max} = 1{,}25$ kΩ; $I_L$ 8–40 mA arasında. $P_{max} = 10 \cdot 32 = 320$ mW.

**Soru 8** (ekrandan, 01:15:00): $V_{CC} = 12$ V, $R_B = 240$ kΩ, $R_C = 2{,}2$ kΩ, $\beta = 50$ olan sabit kutuplamalı npn devrede $I_{B_Q}$, $I_{C_Q}$, $V_{CE_Q}$, $V_B$, $V_C$, $V_{BC}$'yi bulun.

> **Çözüm:** $I_B = 11{,}3/240\text{k} = 47{,}08$ µA; $I_C = 2{,}35$ mA; $V_{CE} = 12 - 2{,}35 \cdot 2{,}2 = 6{,}83$ V; $V_B = 0{,}7$ V, $V_C = 6{,}83$ V; $V_{BC} = -6{,}13$ V.

**Soru 9** (ekrandan, 01:25:00): $V_{CC} = 20$ V, $R_B = 430$ kΩ, $R_C = 2$ kΩ, $R_E = 1$ kΩ, $\beta = 50$ olan emetör kutuplamalı devrede $I_B$, $I_C$, $V_{CE}$, $V_C$, $V_E$, $V_B$, $V_{BC}$'yi bulun.

> **Çözüm:** $I_B = 19{,}3/481\text{k} = 40{,}1$ µA; $I_C \approx 2{,}01$ mA; $V_{CE} = 20 - 2{,}01 \cdot 3 = 13{,}97$ V; $V_C = 15{,}98$ V; $V_E = 2{,}01$ V; $V_B \approx 2{,}71$ V; $V_{BC} \approx -13{,}27$ V.

## Dersin Toparlaması

Bu oturumda diyot ve transistör konularının temel soru tipleri bir arada çözüldü. Diyot tarafında önce model seçimi netleştirildi: şemada malzeme yazıyorsa eşik gerilimi hesaba katılır, karakteristik verilmişse çalışma noktası yük hattı ile karakteristiğin kesişiminden okunur ve "0,7 V" kabulünün bir yaklaşıklık olduğu görülür. Ardından seri, iki kaynaklı ve seri-paralel diyot devrelerinde KVL ve KCL'nin sistematik kullanımı, yarım ve tam dalga doğrultucularda DC seviyenin $0{,}318 V_m$ ve $0{,}636 V_m$ ile hesaplanması, zener diyotta ise önce zeneri çıkararak iletim durumunu kontrol etme ve akım ile güç sınırlarından yük aralığını bulma yöntemi işlendi.

Transistör tarafında npn transistörün kutuplama koşulları (baz-emetör doğru, baz-kolektör ters) hatırlatıldı. Sabit kutuplama ve emetör kararlı kutuplama devrelerinde baz ve kolektör çevreleri için KVL denklemleri adım adım kuruldu; $I_C = \beta I_B$ ve $I_E = (\beta+1) I_B$ bağıntılarıyla tüm akım ve gerilimler bulundu, $V_{BC}$'nin negatif çıkmasının ters kutuplamayı doğruladığı gösterildi. Çalışma noktasıyla ilgili daha ayrıntılı transistör sorularının ileride ayrıca ele alınacağı belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
