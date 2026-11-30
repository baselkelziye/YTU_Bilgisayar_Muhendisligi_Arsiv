# Ders 13 Genişletilmiş Notu: Problem Çözümü: Diyot, Zener ve BJT DC Kutuplama Devreleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Diyot modellerinin tekrarı
- 2. Diyot devrelerinde DC analiz
- 3. Doğrultucularda eşik geriliminin etkisi
- 4. Kutuplamalı kırpıcı
- 5. Zener diyot devreleri
- 6. BJT DC kutuplama örnekleri
- 7. Paralel ve seri kırpıcılar
- Örnek Sorular
- Dersin Toparlaması

## 1. Diyot modellerinin tekrarı

Bu ders bir problem çözümü dersidir: önce diyot, sonra zener ve en son transistör (BJT) soruları çözülür. Hoca başlamadan önce sorularda en kritik noktanın diyotun hangi modelle ele alındığı olduğunu hatırlatır, çünkü diyot üzerine düşen gerilimin hesaba katılıp katılmayacağı bütün sonucu değiştirir.

**İdeal diyot.** İdeal diyotta iç direnç ya da anot-katot arasında bir gerilim düşümü yoktur. Diyot doğru polarlandığında (anoda artı, katoda eksi) doğrudan iletime geçer ve kısa devre gibi davranır; üzerinde gerilim oluşmaz.

**İdeal olmayan diyot.** Burada iki model tanımlanabilir:

- Pratik model: diyotun bir eşik (bariyer) gerilimi vardır ve eşik aşıldıktan sonra da iç direnci yüzünden akımı kısa devre gibi değil, sınırlayarak iletir. Uygulamaya en yakın model budur.
- Basitleştirilmiş model (simplified model): iç direncin değerini hesaplamanın pek anlamı olmadığı için ihmal edilir. Diyot, eşik gerilimi değerinde, akıma karşı yönlü bir gerilim kaynağı gibi modellenir. Eşik değerleri silisyum için $0{,}7$ V, germanyum için $0{,}3$ V, galyum arsenit için $1{,}2$ V'tur. Eşik ($V_T$, threshold) aşıldığında diyot iletime geçer.

Sorularda ideal olmayan durum için genelde basitleştirilmiş model kullanılacaktır.

## 2. Diyot devrelerinde DC analiz

### 2.1 Karakteristik eğriden çalışma noktası

İlk soruda seri bir devre ve diyotun karakteristik eğrisi verilir (ekrandan, 00:05:00):

```text
 +E = 10 V --[ Si diyot, V_D ]-->-- R = 1 kΩ (V_R) --+
 |                                                  |
 +--------------------------------------------------+
 Grafik: I_D (mA) dikey eksende 0-10, V_D (V) yatay eksende 0,5 ve 0,8 işaretli
```

İstenenler: (a) $V_{DQ}$ ve $I_{DQ}$, (b) $V_R$. Eğrinin $0{,}7$ V civarında hızla yükselmesinden diyotun silisyum olduğu anlaşılır.

Çalışma noktası (Q noktası) için önce iki uç durum hesaplanır:

- Diyot kısa devre ($V_D = 0$): $I_D = E/R = 10\text{ V}/1\text{ k}\Omega = 10$ mA. Bu, grafiğin dikey eksenindeki noktadır.
- Diyot açık devre ($I_D = 0$, ters polarma durumu gibi): KVL'den diyot üzerindeki gerilim kaynağa eşittir, $V_D = 10$ V. Bu nokta grafikte çok sağda kalır.

Bu iki noktayı birleştiren doğru, diyotun karakteristik eğrisini yaklaşık $V_{DQ} = 0{,}78$ V, $I_{DQ} = 9{,}25$ mA noktasında keser. Hoca bu noktayı diyotun bu devre için "etkin çalışma noktası" diye adlandırır ve aynı kavramın transistörlerde de geçeceğini söyler.

Direnç gerilimi iki yoldan bulunabilir:

- Akımla: $V_R = I_{DQ} R = 9{,}25\text{ mA} \cdot 1\text{ k}\Omega = 9{,}25$ V.
- KVL ile: $V_R = E - V_{DQ} = 10 - 0{,}78 = 9{,}22$ V.

Aradaki küçük fark, değerlerin grafikten okunmasındaki yuvarlamadan gelir. Hoca, çözümdeki direnç değerinin bir yerde yanlışlıkla $2$ k$\Omega$ yazıldığını, devrede $1$ k$\Omega$ olduğunu da belirtir.

> **Ders sonrası not:** Hoca iki uç noktayı birleştiren doğruyu "ideal diyotun davranışı" ile ilişkilendirdi. Bu doğrunun adı büyük olasılıkla ders kitabında yük doğrusudur (load line); Q noktası, devrenin yük doğrusu ile diyot karakteristiğinin kesişimidir.

### 2.2 Seri Si diyot ve direnç

Örnek 2.6: $E = 8$ V, Si diyot ve $R = 2{,}2$ k$\Omega$ seri bağlıdır; $V_D$, $V_R$ ve $I_D$ istenir (ekrandan, 00:10:00).

Uygulanan gerilim diyot okunun yönünde akım kurar, yani diyot iletimdedir:

$$V_D = 0{,}7\text{ V}, \quad V_R = E - V_D = 8 - 0{,}7 = 7{,}3\text{ V}$$

$$I_D = I_R = \frac{V_R}{R} = \frac{7{,}3\text{ V}}{2{,}2\text{ k}\Omega} \approx 3{,}32\text{ mA}$$

Diyot kesimde olsaydı üzerindeki gerilim doğrudan $8$ V olurdu.

### 2.3 Seri bağlı Si ve Ge diyotlar

Bir sonraki soruda biri silisyum, biri germanyum iki diyot ardışık bağlıdır; $V_o$ ve $I_D$ istenir. Altyazıya göre kaynak $12$ V, direnç $5{,}6$ k$\Omega$'dur. <!-- BELİRSİZ: Bu örneğin karesi yok; değerler altyazıdan alındı. -->

Bu tür sorularda $V_o$ direnç üzerindeki gerilimdir; çıkış ucu açık devre olduğu için bütün akım dirençten geçer ve direnç akımı diyot akımına eşittir. İki diyotun eşik gerilimleri toplanır:

$$V_o = 12 - (0{,}7 + 0{,}3) = 11\text{ V}, \qquad I_D = I_R = \frac{11\text{ V}}{5{,}6\text{ k}\Omega} \approx 1{,}96\text{ mA}$$

### 2.4 İki kaynaklı seri devre ve KVL

Örnek 2.11: $I$, $V_1$, $V_2$ ve $V_o$ istenir (ekrandan, 00:15:00).

```text
 E1 = +10 V o--[R1 = 4,7 kΩ]--[Si diyot >]--+--o Vo
                                            |
                                     [R2 = 2,2 kΩ] (V2)
                                            |
                                        E2 = -5 V
```

Hoca önce KVL'yi hatırlatır: kapalı bir halkada, akım yönüne göre işaretlenmiş gerilimlerin toplamı sıfırdır. Başka bir deyişle kaynağın gerilimi halkadaki gerilim düşümlerinin toplamına eşittir.

Çıkışı yazmak için $R_2$ ve $E_2$'den geçen halka kullanılır. Tahtaya yazılan denklem $5 - V_2 + V_o = 0$, yani

$$V_o = V_2 - 5\text{ V}$$

olur (ekrandan, 00:15:00). Demek ki $V_2$ bulunursa $V_o$ da bulunur. $V_2$ için önce halka akımı gerekir. Bütün halkada KVL:

$$10 - I(4{,}7\text{ k}\Omega) - 0{,}7 - I(2{,}2\text{ k}\Omega) + 5 = 0$$

$$I = \frac{14{,}3\text{ V}}{6{,}9\text{ k}\Omega} \approx 2{,}07\text{ mA}$$

Buradan (ara adım eklendi) $V_1 = 4{,}7\text{ k}\Omega \cdot 2{,}07\text{ mA} \approx 9{,}74$ V, $V_2 = 2{,}2\text{ k}\Omega \cdot 2{,}07\text{ mA} \approx 4{,}56$ V ve $V_o = 4{,}56 - 5 \approx -0{,}44$ V bulunur. Negatif işaret, çıkış ucunun toprağa göre eksi olduğunu gösterir.

> **Ders sonrası not:** Hoca çarpımı yaklaşık yaparak $V_2 \approx 4{,}4$ V, $V_o \approx -0{,}6$ V dedi. Python ile hesap $V_2 \approx 4{,}56$ V ve $V_o \approx -0{,}44$ V verir.

### 2.5 Seri-paralel diyot devresi

Önce hoca bir uyarı yapar: iki diyot farklı malzemeden olabilir, ama ancak birbirine paralel değillerse. Bir silisyum ve bir germanyum diyot paralel bağlanırsa ikisi de doğru polarmada iletime geçmek ister; paralel kolların gerilimi eşit olmak zorunda olduğu halde biri $0{,}7$ V, diğeri $0{,}3$ V bırakmak ister. Bu düzgün bir kullanım değildir: germanyum diyot yüksek akım çeker ve yanar.

Örnek 2.15: $I_1$, $I_2$ ve $I_{D_2}$ istenir (ekrandan, 00:20:00).

```text
 +E = 20 V --[D1 Si >]--+--------------+
 |                      |              |
 |                  [D2 Si v]    [R1 = 3,3 kΩ]  (I1)
 |                      |              |
 +--[R2 = 5,6 kΩ]-------+--------------+   (alt düğüm a)
        (I2, V2)
```

Hoca KCL'yi hatırlatır: bir düğüme giren akımların toplamı çıkan akımların toplamına eşittir (düğüm analizi). Alt düğümde $I_2 = I_1 + I_{D_2}$ yazılır.

- $D_2$ iletimdeyken üzerinde $0{,}7$ V vardır; $R_1$ ona paralel olduğundan o da $0{,}7$ V görür:

$$I_1 = \frac{0{,}7\text{ V}}{3{,}3\text{ k}\Omega} = 0{,}212\text{ mA}$$

- Ana halkada KVL: $-V_2 + E - V_{T_1} - V_{T_2} = 0$, yani

$$V_2 = 20 - 0{,}7 - 0{,}7 = 18{,}6\text{ V}, \qquad I_2 = \frac{18{,}6\text{ V}}{5{,}6\text{ k}\Omega} = 3{,}32\text{ mA}$$

- KCL'den: $I_{D_2} = I_2 - I_1 = 3{,}32 - 0{,}212 = 3{,}108$ mA.

Hoca KCL ve KVL'nin devre teorisinden bilindiğini, sınavda da kullanılacağını, eksik olanların tekrar etmesi gerektiğini söyler.

## 3. Doğrultucularda eşik geriliminin etkisi

### 3.1 Yarım dalga doğrultucu

Sinyal çizdirme sorularında derste ideal diyotlar kullanılmıştı; burada silisyum diyotun etkisi görülür. Tepe değeri $20$ V olan sinüs girişine ters yönde (katodu girişe bakacak şekilde) bir diyot ve $R$ direnci bağlıdır. $V_o$ direnç üzerindeki gerilimdir. Direnç üzerinde ancak akım geçtiğinde gerilim oluşur; akım da yalnız negatif yarım periyotta geçer. Bu yüzden devre negatif çıkışlı bir yarım dalga doğrultucudur (half-wave rectifier).

<!-- BELİRSİZ: Hoca girişi "20 volt tepeden tepeye" dedi; ekrandaki çözümde 20 V tepe değer (V_m) olarak kullanılıyor. -->

- İdeal diyotla: $V_{dc} = -0{,}318\,V_m = -0{,}318 \cdot 20 = -6{,}36$ V. Multimetre bu ortalama değeri gösterir.
- Si diyotla tepe değer $20 - 0{,}7 = 19{,}3$ V'a iner (ekrandan, 00:25:00):

$$V_{dc} \cong -0{,}318\,(V_m - 0{,}7) = -0{,}318 \cdot 19{,}3 \cong -6{,}14\text{ V}$$

DC seviyedeki düşüş $0{,}22$ V, yani yaklaşık %3,5'tir. Tepe değer $200$ V olsaydı ideal diyotla $-63{,}6$ V, Si diyotla $-0{,}318 \cdot 199{,}3 = -63{,}38$ V bulunurdu; bu fark çoğu uygulamada ihmal edilebilir. Giriş gerilimi büyüdükçe eşik geriliminin oransal etkisi azalır.

> **Ders sonrası not:** Hoca Si diyotlu sonucu sözlü olarak $6{,}17$ V dedi; ekrandaki çözümde ve python hesabında $0{,}318 \cdot 19{,}3 \approx 6{,}14$ V'tur.

**Soru:** Bu sonuçta tepe değerden $0{,}7$ mi çıkarıldı? **Cevap:** Evet, $V_m$'den $0{,}7$ V çıkarılıp hesap yapıldı; ideal durumda çıkarılmaz.

### 3.2 Köprü doğrultucu ve iki diyotu dirençle değiştirilmiş köprü

Hoca önce köprü tipi tam dalga doğrultucuyu hatırlatır. Pozitif yarım periyotta akım iki diyot üzerinden yük direncine bir yönde gelir; negatif yarım periyotta öbür iki diyot iletir ve akım dirençten yine aynı yönde geçer. Böylece iki yarım periyot da yükte aynı polaritede görülür (full-wave rectifier). Dezavantajı, akımın her yarım periyotta iki diyottan geçmesidir. Si diyotlarla girişte $10$ V tepe varsa çıkış tepesi $10 - 1{,}4 = 8{,}6$ V olur ve DC değer $0{,}636 \cdot 8{,}6$ ile bulunur.

Örnekte köprünün iki diyotu yerine dirençler konmuştur ve bütün dirençler $2$ k$\Omega$'dur. <!-- BELİRSİZ: Devrenin şema karesi yok; yapı altyazıdan ve sonuç karesinden kuruldu. --> Pozitif yarım periyotta akım iletimdeki diyottan geçip iki kola ayrılır. Hoca akım dağılımını şöyle kurar: ana akım $3x$ ise, $4$ k$\Omega$'luk seri kol ile $2$ k$\Omega$'luk kol paralel olduğundan ($4\text{k}\cdot x = 2\text{k}\cdot 2x$) kollara $x$ ve $2x$ düşer. Sonuçta paralel yapı gerilimi yarı yarıya böler: $10$ V tepe, yük direncinde $5$ V olarak görülür. Negatif yarım periyotta da simetrik biçimde yine $5$ V görülür. Devre hâlâ tam dalga doğrultur ama tepe değer yarıya iner (ekrandan, 00:30:00):

$$V_{dc} = 0{,}636 \cdot 5\text{ V} = 3{,}18\text{ V}$$

Ekrandaki açıklamaya göre bu, aynı girişle bir yarım dalga doğrultucunun vereceği DC seviyedir; buna karşın diyotun ters tepe gerilimi (PIV) $R$ üzerindeki en büyük gerilime, yani $5$ V'a eşittir ve aynı girişli yarım dalga doğrultucuda gerekenin yarısıdır.

Hocanın vurguladığı avantaj, akımın her yarım periyotta tek diyottan geçmesidir: Si diyotlarla tepe $5 - 0{,}7 = 4{,}3$ V olur, klasik köprüde ise $1{,}4$ V düşülürdü. Tam dalga olduğu için çarpan $0{,}636$'dır; yarım dalga olsaydı $0{,}318$ kullanılırdı.

## 4. Kutuplamalı kırpıcı

Sonraki soru, seri bir kutup (bias) kaynağı olan bir kırpıcı (clipper) devresidir. Giriş tepe değeri $20$ V, kutup kaynağı $5$ V'tur ve kaynak diyotu doğru polarlayacak yöndedir. <!-- BELİRSİZ: Devrenin şema karesi yok; yapı ve değerler altyazıdan alındı. -->

Analiz her zamanki gibi yapılır: $V_o$ direnç üzerindeki gerilimdir ve yalnız diyot iletimdeyken oluşur, kesimde $V_o = 0$'dır.

- $t = 0$'da giriş sıfırken kutup kaynağı diyotu zaten iletime sokar; çıkış $5$ V'tan başlar.
- Giriş arttıkça çıkış da artar ve tepede $20 + 5 = 25$ V'a ulaşır.
- Negatif yarım periyotta giriş $-5$ V'a inene kadar kaynak diyotu iletimde tutar; bu noktadan sonra diyot kesime gider ve çıkış sıfır olur.

İdeal olmayan (Si) diyotta tepe değer $20 + 5 - 0{,}7$ olur.

## 5. Zener diyot devreleri

### 5.1 Zener diyotun tekrarı

Zener diyot, üzerine ters yönde zener geriliminden ($V_Z$) büyük bir gerilim geldiğinde iletime geçer ve $I_Z$ akımı oluşur. $V_Z$'nin altında $I_Z = 0$'dır. Önemli olan girişteki gerilim değil, zenerin uçlarına düşen gerilimdir.

### 5.2 Yük direncinin etkisi (Örnek 2.26)

Devre (ekrandan, 00:35:00):

```text
 Vi = 16 V (+) --[R = 1 kΩ, V_R]--+------------------+
                                  |                  |
                       zener (katot yukarıda)    R_L = 1,2 kΩ (V_L)
                       V_Z = 10 V, P_ZM = 30 mW      |
                                  |                  |
 Vi (-) ---------------------------+------------------+
```

İstenen: (a) $V_L$, $V_R$, $I_Z$, $P_Z$; (b) aynısını $R_L = 3$ k$\Omega$ için tekrarlayın.

Hoca öğrencilere yük direncinin buradaki önemini sorar. Cevap: yük direnci zenerin üzerine düşecek gerilimi belirler. Zener ve yük paralel iki koldur ve paralel kollarda gerilim eşittir; yükün gerilimi zenerin gerilimidir. Bu gerilim $V_Z$'yi aşıyorsa $I_Z$ oluşur ve KCL ile hesaplanır.

Hoca bir de karşılaştırma yapar: diyot doğru yönde bağlı olsaydı normal diyot gibi $0{,}7$ V düşerdi ve dirence büyük bir gerilim kalırdı. Ama zener ters bağlanmıştır; bu yüzden "üzerine $0{,}7$ düşer" denemez, gerilimi yük koluna eşittir.

**(a) $R_L = 1{,}2$ k$\Omega$.** Zener sökülür ve devre bir gerilim bölücü olarak çözülür:

$$V = \frac{R_L V_i}{R + R_L} = \frac{1{,}2\text{ k}\Omega \cdot 16\text{ V}}{1\text{ k}\Omega + 1{,}2\text{ k}\Omega} = 8{,}73\text{ V}$$

$8{,}73$ V < $10$ V olduğundan zener kesimdedir (açık devre). Ekrandaki karakteristikte çalışma noktası ters bölgede $8{,}73$ V'ta, $V_Z$'ye ulaşmadan kalır. Sonuçlar:

$$V_L = 8{,}73\text{ V}, \quad V_R = 16 - 8{,}73 = 7{,}27\text{ V}, \quad I_Z = 0, \quad P_Z = 0$$

**(b) $R_L = 3$ k$\Omega$.** Aynı bölücü:

$$V = \frac{3\text{ k}\Omega \cdot 16\text{ V}}{4\text{ k}\Omega} = 12\text{ V}$$

$12$ V, $10$ V'u aştığı için zener iletime (kırılmaya, breakdown) girer ve yük gerilimini $10$ V'a sabitler. Zener artık $10$ V'luk ters bağlı bir kaynak gibi düşünülür; normal Si diyotta $0{,}7$ V'luk bariyer neyse burada $10$ V odur. Yükteki akım $12/3 = 4$ mA değildir, çünkü yük gerilimi $10$ V'a sabitlenmiştir (ekrandan, 00:40:00):

- $V_L = V_Z = 10$ V
- $V_R = 16 - 10 = 6$ V, $I_R = 6\text{ V}/1\text{ k}\Omega = 6$ mA
- $I_L = 10\text{ V}/3\text{ k}\Omega = 3{,}33$ mA
- KCL: $I_Z = I_R - I_L = 6 - 3{,}33 = 2{,}67$ mA
- $P_Z = V_Z I_Z = 10 \cdot 2{,}67\text{ mA} = 26{,}7$ mW

Zenerin bir parametresi de en büyük gücüdür ($P_{ZM} = 30$ mW). Üzerinde $30$ mW'tan fazla güç harcanırsa zener bozulur. $26{,}7$ mW bu sınırın altında olduğu için zener iletimde çalışmaya devam eder; örneğin $35$ mW çıksaydı zener bozulurdu.

### 5.3 Yük direnci aralığı (Örnek 2.27)

Bu soru tersten sorulmuştur: $V_{R_L}$'yi $10$ V'ta tutan $R_L$ ve $I_L$ aralığı ile diyotun en büyük güç değeri istenir (ekrandan, 00:45:00).

```text
 Vi = 50 V (+) --[R1 = 1 kΩ, I_R]--+-------------+
                                   |             |
                        zener V_Z = 10 V     R_L (ayarlı)
                        I_ZM = 32 mA             |
                                   |             |
 Vi (-) ----------------------------+-------------+
```

**$R_L$'nin alt sınırı.** Zenerin iletimde olması için bölücünün yükte en az $10$ V vermesi gerekir: $\dfrac{50\,R_L}{R_L + R_1} = 10$ V. Hoca aynı şeyi sezgiyle de gösterir: $50$ V'un $40$ V'u $R_1$'e, $10$ V'u yüke düşmeli, yani $R_L$, $R_1$'in dörtte biri olmalıdır:

$$R_{L,min} = \frac{R V_Z}{V_i - V_Z} = \frac{1\text{ k}\Omega \cdot 10\text{ V}}{50 - 10} = 250\ \Omega$$

**Akımlar.** $V_R = 50 - 10 = 40$ V, $I_R = 40\text{ V}/1\text{ k}\Omega = 40$ mA. Bu akım, zener ve yük arasında paylaşılan sabit toplam akımdır.

**$R_L$'nin üst sınırı.** Yük akımı azaldıkça zener akımı artar. Zener akımı $I_{ZM} = 32$ mA'i geçmemelidir, bu yüzden yük akımı en az

$$I_{L,min} = I_R - I_{ZM} = 40 - 32 = 8\text{ mA}$$

olmalıdır ve buna karşılık gelen en büyük yük direnci

$$R_{L,max} = \frac{V_Z}{I_{L,min}} = \frac{10\text{ V}}{8\text{ mA}} = 1{,}25\text{ k}\Omega$$

olur. $R_L$, $1{,}25$ k$\Omega$'dan büyük seçilirse zenere $32$ mA'den fazla akım kalır ve zener bozulur.

**Güç.** $P_{max} = V_Z I_{ZM} = 10\text{ V} \cdot 32\text{ mA} = 320$ mW.

Sonuç olarak $R_L$ aralığı $250\ \Omega$–$1{,}25$ k$\Omega$, $I_L$ aralığı $8$–$40$ mA'dir. Alt sınır $V_Z$'den (zenerin iletime girmesi), üst sınır $I_{ZM}$'den (zener akımının sınırı aşmaması) bulunur.

> **Ders sonrası not:** Hoca $10\text{ V}/8\text{ mA} = 1{,}25$ k$\Omega$ değerine bir yerde "zenerin iç direnci" dedi ve $I_L$ için "$10/250$'den $8$ mA" ifadesini kullandı. Ekrandaki çözüme göre $1{,}25$ k$\Omega$, $R_{L,max}$'tır; $10\text{ V}/250\ \Omega = 40$ mA, $I_{L,max}$'tır ve $8$ mA, $I_{L,min}$'dir.

## 6. BJT DC kutuplama örnekleri

Hoca transistörlerin farklı kutuplama yapılandırmalarını (sabit kutuplama, emiter kutuplama, gerilim bölücü, geri beslemeli yapılar) hatırlatır. Çalışma noktasının grafik üzerinden bulunduğu sorulara sonra değinileceğini söyler; buradaki sorular grafiksizdir.

### 6.1 Sabit kutuplama (fixed bias)

Devre (ekrandan, 00:50:00):

```text
 VCC = +12 V
   |-- RB = 240 kΩ -- baz (ac giriş C1 = 10 µF üzerinden)
   |-- RC = 2,2 kΩ -- kolektör (ac çıkış C2 = 10 µF üzerinden)
 npn, β = 50, emiter doğrudan toprakta
```

İstenen: (a) $I_{B_Q}$ ve $I_{C_Q}$, (b) $V_{CE_Q}$, (c) $V_B$ ve $V_C$, (d) $V_{BC}$.

İşaret beklentisi: npn transistörde base-emitter eklemi doğru, base-collector eklemi ters polarmalı olmalıdır. Bu yüzden $V_{BC}$'nin negatif çıkması beklenir.

**Baz akımı.** $V_{CC}$'den baza giden yolda gerilim düşürebilecek tek eleman $R_B$'dir:

$$I_{B_Q} = \frac{V_{CC} - V_{BE}}{R_B} = \frac{12 - 0{,}7}{240\text{ k}\Omega} = 47{,}08\ \mu\text{A}$$

$V_{BE} = 0{,}7$ V, transistörün iç yapısındaki silisyum eklemden gelir.

> **Hocanın vurgusu:** Baz akımları çok küçüktür, neredeyse sızıntı akımı seviyesindedir (mikroamper). $I_B$'yi bulup $I_C$ ve $I_E$ ile karşılaştırdığınızda çok küçük değilse bir yanlış yapıyorsunuz demektir.

**Kolektör akımı.** Temel bağıntılar: $I_E = I_C + I_B$, $I_C = \beta I_B$.

$$I_{C_Q} = \beta I_{B_Q} = 50 \cdot 47{,}08\ \mu\text{A} = 2{,}35\text{ mA}$$

> **Ders sonrası not:** Hoca tahtaya ve sözlü olarak "$I_E = \alpha I_B$" yazdı. Doğru bağıntı $I_C = \alpha I_E$'dir ($\alpha = \beta/(\beta+1)$).

**Kolektör-emiter gerilimi.** $V_{CC} - V_{CE}$, $R_C$ üzerindeki gerilime eşittir:

$$V_{CE_Q} = V_{CC} - I_C R_C = 12 - 2{,}35\text{ mA} \cdot 2{,}2\text{ k}\Omega = 6{,}83\text{ V}$$

**Düğüm gerilimleri.** Emiter toprakta olduğundan baz gerilimi $V_{BE}$'ye eşittir; emiterde bir direnç olsaydı $V_B = V_{BE} +$ direnç gerilimi olurdu. Kolektör gerilimi de $V_{CE}$'ye eşittir:

$$V_B = V_{BE} = 0{,}7\text{ V}, \qquad V_C = V_{CE} = 6{,}83\text{ V}$$

$$V_{BC} = V_B - V_C = 0{,}7 - 6{,}83 = -6{,}13\text{ V}$$

Negatif işaret base-collector ekleminin ters polarmalı olduğunu, yani transistörün doğrusal yükselteç olarak çalışabilmesi için gereken durumu gösterir.

### 6.2 Emiter kutuplama (emitter bias)

Devre (ekrandan, 01:05:00): $V_{CC} = 20$ V, $R_B = 430$ k$\Omega$, $R_C = 2$ k$\Omega$, $R_E = 1$ k$\Omega$ (paralelinde $40\ \mu$F), $\beta = 50$. İstenen: $I_B$, $I_C$, $V_{CE}$, $V_C$, $V_E$, $V_B$, $V_{BC}$.

Emiter ucunda bir direnç (ve gerilim düşümü) olduğu için emiter kutuplama denir. Baz-emiter halkasında:

$$20 - 0{,}7 = I_B \cdot 430\text{ k}\Omega + I_E \cdot 1\text{ k}\Omega$$

$I_E = I_C + I_B = \beta I_B + I_B = (\beta + 1) I_B$ yazılarak $I_B$ ortak parantezine alınır:

$$I_B = \frac{V_{CC} - V_{BE}}{R_B + (\beta+1) R_E} = \frac{19{,}3\text{ V}}{430\text{ k}\Omega + 51 \cdot 1\text{ k}\Omega} = \frac{19{,}3\text{ V}}{481\text{ k}\Omega} = 40{,}1\ \mu\text{A}$$

$$I_C = \beta I_B = 50 \cdot 40{,}1\ \mu\text{A} \cong 2{,}01\text{ mA}$$

**$V_{CE}$ ve $I_E \approx I_C$ yaklaşımı.** $R_E$'den geçen akım aslında $I_E = I_C + I_B$'dir. Ama $I_C$ miliamper, $I_B$ mikroamper mertebesinde olduğundan $I_B$'nin katkısı çok küçüktür; $I_E \approx I_C$ alınabilir.

> **Hocanın vurgusu:** Sınavda da, aksi belirtilmedikçe, emiter akımını $I_C$ olarak alabilirsiniz.

$$V_{CE} = V_{CC} - I_C (R_C + R_E) = 20 - 2{,}01\text{ mA} \cdot 3\text{ k}\Omega = 20 - 6{,}03 = 13{,}97\text{ V}$$

**Düğüm gerilimleri** (ara adımlar altyazıdan):

- $V_C = V_{CC} - I_C R_C = 20 - 2{,}01 \cdot 2 \approx 15{,}98$ V
- $V_E = I_E R_E \approx I_C R_E \approx 2{,}01$ V (alttan hesaplamak daha kolaydır)
- $V_B = V_{BE} + V_E = 0{,}7 + 2{,}01 = 2{,}71$ V
- $V_{BC} = V_B - V_C = 2{,}71 - 15{,}98 = -13{,}27$ V; yine beklendiği gibi negatiftir.

### 6.3 Gerilim bölücülü kutuplama

Devre (ekrandan, 01:10:00):

```text
 VCC = +22 V
   |-- R1 = 39 kΩ --+-- baz (ac giriş 10 µF üzerinden)
                    |-- R2 = 3,9 kΩ -- toprak
   |-- RC = 10 kΩ -- kolektör (ac çıkış 10 µF üzerinden)
 npn, β = 140, emiter: RE = 1,5 kΩ (paralel 50 µF) -- toprak
```

İstenen: DC $V_{CE}$ ve $I_C$.

Önceki çözümlerde baz akımı doğrudan beslemeden geliyordu. Burada bir gerilim bölücü vardır ve baza giren akım bölücüde paylaşılır. Önce girişteki bölücünün eşdeğeri bulunur:

$$R_{Th} = 39\text{ k}\Omega \parallel 3{,}9\text{ k}\Omega \approx 3{,}55\text{ k}\Omega$$

$$E_{Th} = \frac{22 \cdot 3{,}9}{39 + 3{,}9} = 2\text{ V}$$

Hoca $2$ V sonucunu sezgiyle de açıklar: $39$ k$\Omega$, $3{,}9$ k$\Omega$'un on katıdır; $3{,}9$ k$\Omega$'a $2$ V düşerse $39$ k$\Omega$'a $20$ V düşer, toplam $22$ V eder.

> **Hocanın vurgusu:** Baz akımını oluşturan gerilim $22$ V değil, bölücünün verdiği $2$ V'tur. Denklem $2 - 0{,}7$ ile yazılır. Ayrıca baz akımı bölücünün eşdeğer devresinden geldiği için $R_{Th}$ ile çarpılır.

Baz-emiter halkası:

$$E_{Th} - V_{BE} = I_B R_{Th} + I_E R_E = I_B \left[ R_{Th} + (\beta+1) R_E \right]$$

$$I_B = \frac{2 - 0{,}7}{3{,}55\text{ k}\Omega + 141 \cdot 1{,}5\text{ k}\Omega} \approx 6{,}05\ \mu\text{A}$$

$$I_C = \beta I_B = 140 \cdot 6{,}05\ \mu\text{A} \approx 0{,}85\text{ mA}$$

$$V_{CE} = V_{CC} - I_C (R_C + R_E) = 22 - 0{,}85\text{ mA} \cdot 11{,}5\text{ k}\Omega \approx 12{,}22\text{ V}$$

(Python ile $I_C = 0{,}846$ mA kullanılırsa $V_{CE} \approx 12{,}27$ V; fark yuvarlamadandır.) Hoca tahtaya ilk anda $2 - 0{,}7 = 1{,}5\text{k}\cdot I_E + I_B \cdot R_{Th}$ yazıp $I_E = (\beta+1) I_B$ dönüşümünü gösterir (ekrandan, 01:10:00).

### 6.4 Emiter dirençli geri beslemeli kutuplama

Bu soruda DC seviyeler ($I_B$, $V_C$) istenir. Baz direnci iki seri dirençten oluşur ($91$ k$\Omega$ ve $110$ k$\Omega$, toplam $R_B = 201$ k$\Omega$), $V_{CC} = 18$ V, $R_C = 3{,}3$ k$\Omega$, $R_E = 510\ \Omega$, $\beta = 75$. <!-- BELİRSİZ: Devrenin şema karesi yok; değerler altyazıdan alındı. -->

DC analizde kondansatörler açık devredir. Bu yüzden iki baz direncinin ortasına bağlı kondansatörlü kol DC hesaba girmez.

Önceki devrelerden farkı: kolektör direncinden geçen akım burada yalnız $I_C$'yi değil, baz direncine giden $I_B$'yi de içerir. Hoca denklemi önce eksik yazar, sonra $R_C$ teriminin unutulduğunu fark edip "temizden" yeniden yazar. $R_C$ ve $R_E$'den geçen akım yaklaşık $(\beta+1) I_B \approx \beta I_B$ alınırsa:

$$18 - 0{,}7 = I_B (91\text{ k}\Omega + 110\text{ k}\Omega) + \beta I_B (3{,}3\text{ k}\Omega + 0{,}51\text{ k}\Omega)$$

$$I_B = \frac{17{,}3\text{ V}}{201\text{ k}\Omega + 75 \cdot 3{,}81\text{ k}\Omega} \approx 35{,}5\ \mu\text{A}$$

$I_C = \beta I_B \approx 2{,}66$ mA ve $V_C = V_{CC} - I_C R_C \approx 18 - 2{,}66 \cdot 3{,}3 \approx 9{,}22$ V. (Python ile yuvarlamasız hesap $9{,}20$ V verir.)

### 6.5 Emitersiz kolektör geri besleme

Devre (ekrandan, 01:15:00): $V_{CC} = 20$ V, $R_C = 4{,}7$ k$\Omega$, $R_B = 680$ k$\Omega$ (kolektörden baza), $\beta = 120$, $R_E = 0$. İstenen: (a) $I_{C_Q}$ ve $V_{CE_Q}$, (b) $V_B$, $V_C$, $V_E$, $V_{BC}$.

$R_C$ üzerindeki gerilim aslında $I_C R_C$'dir; $I_C \approx I_E$ ve $I_C = \beta I_B$ alınarak $\beta I_B R_C$ biçiminde yazılır. Hoca, $\alpha$ verilmiş olsaydı bunun da kullanılabileceğini ekler. Emiter direnci olmadığı için denklem şuna indirgenir:

$$I_B = \frac{V_{CC} - V_{BE}}{R_B + \beta R_C} = \frac{20 - 0{,}7}{680\text{ k}\Omega + 120 \cdot 4{,}7\text{ k}\Omega} = \frac{19{,}3\text{ V}}{1{,}244\text{ M}\Omega} = 15{,}51\ \mu\text{A}$$

$$I_{C_Q} = 120 \cdot 15{,}51\ \mu\text{A} = 1{,}86\text{ mA}$$

$$V_{CE_Q} = 20 - 1{,}86\text{ mA} \cdot 4{,}7\text{ k}\Omega = 11{,}26\text{ V}$$

$V_B = V_{BE} = 0{,}7$ V, $V_C = V_{CE} = 11{,}26$ V, $V_E = 0$ V ve $V_{BC} = 0{,}7 - 11{,}26 = -10{,}56$ V.

### 6.6 Ters soru: dirençlerin tasarımı

Son transistör sorusu tersten sorulmuştur: $I_C = 2$ mA ve $V_{CE} = 10$ V olması için $R_1$ ve $R_C$ ne olmalıdır? Altyazıya göre besleme $18$ V, alt bölücü direnci $18$ k$\Omega$'dur ve emiter direncine $2{,}4$ V düşer (bu, büyük olasılıkla $R_E = 1{,}2$ k$\Omega$ demektir). <!-- BELİRSİZ: Devrenin şema karesi yok; değerler altyazıdan alındı. -->

- Baz akımı çok küçük olduğundan $I_E \approx I_C = 2$ mA alınır; $V_E = 2{,}4$ V.
- Baz gerilimi: $V_B = V_E + V_{BE} = 2{,}4 + 0{,}7 = 3{,}1$ V.
- Bölücü (baz akımı ihmal edilerek): $\dfrac{18 \cdot 18\text{ k}\Omega}{18\text{ k}\Omega + R_1} = 3{,}1$ V, buradan $R_1 \approx 86{,}52$ k$\Omega$.
- Kolektör gerilimi: $V_C = V_{CE} + V_E = 10 + 2{,}4 = 12{,}4$ V.
- $R_C = \dfrac{18 - 12{,}4}{2\text{ mA}} = 2{,}8$ k$\Omega$.

Hoca son slayttaki işlemsel yükselteç sorusunu, konu henüz işlenmediği için atlar.

## 7. Paralel ve seri kırpıcılar

Bir öğrencinin isteği üzerine hoca, ders sunumundaki kırpıcı özet slaytını açar ve iki diyotlu paralel kırpıcıyı anlatır (ekrandan, 01:25:00 ve 01:30:00).

### 7.1 İki kutup kaynaklı paralel kırpıcı

```text
 vi (+) --[R]--+-----------+--o vo (+)
               |           |
           D1 (anot üstte)  D2 (katot üstte)
               |           |
              V1          V2
               |           |
 vi (-) -------+-----------+--o vo (-)
 Çıkış: üstte V1'de, altta -V2'de kırpılmış sinüs (|V1| > |V2|)
```

Çıkış $V_o$, diyot kollarının uçlarından ölçülür. İdeal diyotta, kutup kaynağı yoksa, diyot tam iletimdeyken çıkışta sıfır okunur. Kutup kaynağı varsa diyot iletimdeyken kol kısa devre gibidir ve çıkışta o koldaki kaynağın gerilimi okunur; hoca bunu bir gerilim kaynağının iki ucuna prob dokundurmaya benzetir.

- Pozitif yarım periyotta: giriş $V_1$'den küçükken $D_1$ iletime geçmez, diyotun uçlarında gerilim birikir ve çıkış girişi izler. Giriş $V_1$'i aşınca $D_1$ iletime geçer ve çıkış $V_1$'de sabit kalır. Bu sırada $D_2$ kesimdedir ve etkisi yoktur.
- Negatif yarım periyotta: $D_1$ kesimdedir. $D_2$, giriş $-V_2$'nin altına inene kadar kesimde kalır; o noktadan sonra iletime geçer ve çıkış $-V_2$'de sabitlenir.

### 7.2 Seri ile paralel kırpıcının farkı

**Soru:** Paralel ile seri kırpıcının farkı yalnızca $V_o$'nun nereden ölçüldüğü mü? Şekilleri çok benziyor. **Cevap:** Seri kırpıcıda diyot kaynakla seridir ve çıkış dirençten alınır; diyot iletimdeyken direnç üzerindeki gerilim çıkışa yansır, kesimdeyken direnç üzerinde gerilim oluşmaz. Paralel kırpıcıda çıkış diyot kolundan alınır; ideal diyot iletimdeyken (kutup kaynağı yoksa) üzerinde gerilim olmadığı için çıkış görülmez. Çıkış, diyot kesimdeyken okunur: kesimdeki diyot çok büyük bir direnç gibidir, yani aslında yine "direnç üzerindeki gerilim" ölçülüyordur.

Hoca seri kutuplamalı bir kırpıcı üzerinden de anlatır: kaynak ve diyot, pil gibi ardışık bağlanmıştır. Pozitif yarım periyotta katoda artı geldiği için diyot kesimdedir ve çıkışta hiçbir şey okunmaz. Giriş, kaynağın gerilimini aşacak kadar negatife gittiğinde kaynak "ortadan kalkar", diyot iletime geçer ve dalganın tepe kısmı çıkışta görülür.

> **Hocanın vurgusu:** Bunları kural olarak ezberlemeyin; mantığını yorumlayın. Kendinize sorun: bu diyot ne zaman iletimde, $V_o$'yu ne zaman ölçerim?

**Soru:** Paralel kırpıcının çıkışını seri bağlı kırpıcıyla elde etmek istersek, aynı devrede yalnız ölçüm uçlarını mı değiştiririz? **Cevap:** Şema değişir: birinde diyot paralel, direnç seri; diğerinde diyot seri, direnç paralel olur.

**Soru:** Ölçüm noktasını doğrudan $R$'nin üstüne taşısam aynı sonucu elde etmez miyim? **Cevap:** Devre yalnız bu elemanlardan oluşuyorsa olur; ama devrenin sağında başka elemanlar varsa (örneğin bir direnç daha) olmaz, çünkü artık diyotun üzerindeki gerilim ölçülmemektedir. Paralel kırpıcıda diyotun uçları ölçülür; adı da buradan gelir.

Hoca son olarak bir çıkış şeklini elde etmenin birden çok yolu olduğunu söyler: uygun bir kutup kaynağı ayarıyla aynı şekil başka bir devreyle de elde edilebilir. Giriş ve çıkış verilip devre isteniyorsa bu analiz değil, devre sentezidir ve istenen çıkışı veren her tasarım kabul edilir.

> **Hocanın vurgusu:** Kırpıcı ve kenetleyici devrelerinde pratik yapmak gerekir. Devreyi önce kâğıt kalemle kendiniz çözün, sonra değerleri değiştirerek simülasyonda deneyin ve sonuçların tutup tutmadığına bakın. Yalnız örnek izlemek ezbere yol açar; örneğin kutup kaynağı ters çevrildiğinde ne olacağı gibi çok sayıda varyasyon üretilebilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): Şekildeki seri diyot devresinde ($E = 10$ V, Si diyot, $R = 1$ k$\Omega$) verilen diyot karakteristiğini kullanarak (a) $V_{DQ}$ ve $I_{DQ}$, (b) $V_R$ değerlerini bulun.

> **Çözüm:** Yük doğrusu uç noktaları $I_D = 10$ mA ($V_D = 0$) ve $V_D = 10$ V ($I_D = 0$). Kesişim $V_{DQ} \approx 0{,}78$ V, $I_{DQ} \approx 9{,}25$ mA. $V_R = I_{DQ} R \approx 9{,}25$ V ya da $E - V_{DQ} = 9{,}22$ V.

**Soru 2** (ekrandan, 00:10:00): $E = 8$ V, Si diyot ve $R = 2{,}2$ k$\Omega$ seri devresinde $V_D$, $V_R$ ve $I_D$'yi bulun.

> **Çözüm:** $V_D = 0{,}7$ V, $V_R = 7{,}3$ V, $I_D = 7{,}3/2{,}2\text{k} \approx 3{,}32$ mA.

**Soru 3** (derste sözlü, 00:10:22): Seri bağlı bir Si ve bir Ge diyot, $12$ V kaynak ve $5{,}6$ k$\Omega$ dirençle seridir. $V_o$ ve $I_D$'yi bulun. <!-- BELİRSİZ: Soru karesi yok; değerler altyazıdan. -->

> **Çözüm:** $V_o = 12 - 0{,}7 - 0{,}3 = 11$ V, $I_D = 11/5{,}6\text{k} \approx 1{,}96$ mA.

**Soru 4** (ekrandan, 00:15:00): Örnek 2.11'deki devrede ($E_1 = 10$ V, $R_1 = 4{,}7$ k$\Omega$, Si diyot, $R_2 = 2{,}2$ k$\Omega$, $E_2 = -5$ V) $I$, $V_1$, $V_2$ ve $V_o$'yu bulun.

> **Çözüm:** $I = 14{,}3/6{,}9\text{k} \approx 2{,}07$ mA, $V_1 \approx 9{,}74$ V, $V_2 \approx 4{,}56$ V, $V_o = V_2 - 5 \approx -0{,}44$ V ($V_1$ derste hesaplanmadı; python ile).

**Soru 5** (ekrandan, 00:20:00): Örnek 2.15'teki devrede ($E = 20$ V, iki Si diyot, $R_1 = 3{,}3$ k$\Omega$, $R_2 = 5{,}6$ k$\Omega$) $I_1$, $I_2$ ve $I_{D_2}$'yi bulun.

> **Çözüm:** $I_1 = 0{,}212$ mA, $I_2 = 3{,}32$ mA, $I_{D_2} = 3{,}108$ mA.

**Soru 6** (ekrandan, 00:25:00): Tepe değeri $20$ V olan girişe bağlı yarım dalga doğrultucunun DC çıkışını ideal diyot ve Si diyot için bulun; tepe $200$ V olursa ne olur?

> **Çözüm:** İdeal: $-6{,}36$ V; Si: $-0{,}318 \cdot 19{,}3 \approx -6{,}14$ V (fark $0{,}22$ V, yaklaşık %3,5). $200$ V'ta: $-63{,}6$ V ve $-63{,}38$ V.

**Soru 7** (ekrandan, 00:30:00): İki diyotu eşit ($2$ k$\Omega$) dirençlerle değiştirilmiş köprü doğrultucuda, $10$ V tepe girişle çıkışın DC seviyesi nedir?

> **Çözüm:** Çıkış tepesi $5$ V, $V_{dc} = 0{,}636 \cdot 5 = 3{,}18$ V.

**Soru 8** (ekrandan, 00:35:00): Zener devresinde ($V_i = 16$ V, $R = 1$ k$\Omega$, $V_Z = 10$ V, $P_{ZM} = 30$ mW) (a) $R_L = 1{,}2$ k$\Omega$ için $V_L$, $V_R$, $I_Z$, $P_Z$'yi bulun; (b) $R_L = 3$ k$\Omega$ için tekrarlayın.

> **Çözüm:** (a) $V = 8{,}73$ V < $10$ V, zener kesimde: $V_L = 8{,}73$ V, $V_R = 7{,}27$ V, $I_Z = 0$, $P_Z = 0$. (b) $V = 12$ V > $10$ V, zener iletimde: $V_L = 10$ V, $V_R = 6$ V, $I_L = 3{,}33$ mA, $I_Z = 2{,}67$ mA, $P_Z = 26{,}7$ mW < $30$ mW.

**Soru 9** (ekrandan, 00:45:00): $V_i = 50$ V, $R = 1$ k$\Omega$, $V_Z = 10$ V, $I_{ZM} = 32$ mA olan devrede (a) $V_{R_L}$'yi $10$ V'ta tutan $R_L$ ve $I_L$ aralığını, (b) diyotun en büyük güç değerini bulun.

> **Çözüm:** $R_{L,min} = 250\ \Omega$, $I_R = 40$ mA, $I_{L,min} = 8$ mA, $R_{L,max} = 1{,}25$ k$\Omega$; $I_L$: $8$–$40$ mA. $P_{max} = 10 \cdot 32\text{ mA} = 320$ mW.

**Soru 10** (ekrandan, 00:50:00): Sabit kutuplamalı devrede ($V_{CC} = 12$ V, $R_B = 240$ k$\Omega$, $R_C = 2{,}2$ k$\Omega$, $\beta = 50$) (a) $I_{B_Q}$ ve $I_{C_Q}$, (b) $V_{CE_Q}$, (c) $V_B$ ve $V_C$, (d) $V_{BC}$'yi bulun.

> **Çözüm:** $I_B = 47{,}08\ \mu$A, $I_C = 2{,}35$ mA, $V_{CE} = 6{,}83$ V, $V_B = 0{,}7$ V, $V_C = 6{,}83$ V, $V_{BC} = -6{,}13$ V.

**Soru 11** (ekrandan, 01:05:00): Emiter kutuplamalı devrede ($V_{CC} = 20$ V, $R_B = 430$ k$\Omega$, $R_C = 2$ k$\Omega$, $R_E = 1$ k$\Omega$, $\beta = 50$) $I_B$, $I_C$, $V_{CE}$, $V_C$, $V_E$, $V_B$, $V_{BC}$'yi bulun.

> **Çözüm:** $I_B = 40{,}1\ \mu$A, $I_C \approx 2{,}01$ mA, $V_{CE} = 13{,}97$ V, $V_C \approx 15{,}98$ V, $V_E \approx 2{,}01$ V, $V_B = 2{,}71$ V, $V_{BC} = -13{,}27$ V.

**Soru 12** (ekrandan, 01:10:00): Gerilim bölücülü devrede ($V_{CC} = 22$ V, $R_1 = 39$ k$\Omega$, $R_2 = 3{,}9$ k$\Omega$, $R_C = 10$ k$\Omega$, $R_E = 1{,}5$ k$\Omega$, $\beta = 140$) DC $V_{CE}$ ve $I_C$'yi bulun.

> **Çözüm:** $E_{Th} = 2$ V, $R_{Th} \approx 3{,}55$ k$\Omega$, $I_B \approx 6{,}05\ \mu$A, $I_C \approx 0{,}85$ mA, $V_{CE} \approx 12{,}22$ V.

**Soru 13** (derste sözlü, 01:10:21): Emiter dirençli geri beslemeli devrede ($V_{CC} = 18$ V, $R_B = 91 + 110$ k$\Omega$, $R_C = 3{,}3$ k$\Omega$, $R_E = 510\ \Omega$, $\beta = 75$) $I_B$ ve $V_C$'yi bulun. <!-- BELİRSİZ: Soru karesi yok; değerler altyazıdan. -->

> **Çözüm:** $I_B \approx 35{,}5\ \mu$A, $I_C \approx 2{,}66$ mA, $V_C \approx 9{,}22$ V.

**Soru 14** (ekrandan, 01:15:00): Emitersiz kolektör geri beslemeli devrede ($V_{CC} = 20$ V, $R_B = 680$ k$\Omega$, $R_C = 4{,}7$ k$\Omega$, $\beta = 120$) (a) $I_{C_Q}$ ve $V_{CE_Q}$, (b) $V_B$, $V_C$, $V_E$, $V_{BC}$'yi bulun.

> **Çözüm:** $I_B = 15{,}51\ \mu$A, $I_C = 1{,}86$ mA, $V_{CE} = 11{,}26$ V, $V_B = 0{,}7$ V, $V_C = 11{,}26$ V, $V_E = 0$, $V_{BC} = -10{,}56$ V.

**Soru 15** (derste sözlü, 01:16:45): Gerilim bölücülü devrede $I_C = 2$ mA ve $V_{CE} = 10$ V olması için $R_1$ ve $R_C$ ne olmalıdır? (Besleme $18$ V, alt bölücü direnci $18$ k$\Omega$, emiter direnci gerilimi $2{,}4$ V.) <!-- BELİRSİZ: Soru karesi yok; değerler altyazıdan. -->

> **Çözüm:** $V_B = 3{,}1$ V, $R_1 \approx 86{,}52$ k$\Omega$; $V_C = 12{,}4$ V, $R_C = 2{,}8$ k$\Omega$.

## Dersin Toparlaması

Bu problem çözümü dersinde önce diyot modelleri hatırlatıldı ve sorularda ideal ile basitleştirilmiş modelin ayrımının sonucu nasıl değiştirdiği gösterildi. Seri, seri-paralel ve iki kaynaklı diyot devreleri KVL ve KCL ile çözüldü; yarım dalga ve köprü doğrultucularda silisyum eşik geriliminin DC çıkışa etkisi hesaplandı; kutuplamalı bir kırpıcının çıkış dalgası kuruldu. Zener devrelerinde zeneri söküp yük gerilimini $V_Z$ ile karşılaştırma yöntemi ve yük direncinin izin verilen aralığının $V_Z$ ile $I_{ZM}$'den bulunması çalışıldı.

Transistör kısmında sabit, emiter, gerilim bölücülü ve geri beslemeli kutuplama devrelerinde $I_B$, $I_C$, $V_{CE}$ ve düğüm gerilimleri hesaplandı. Ortak araçlar $I_E = (\beta+1) I_B$, $I_C = \beta I_B$, $I_E \approx I_C$ yaklaşımı, DC'de kondansatörlerin açık devre sayılması ve gerilim bölücüde Thevenin eşdeğeridir. Son olarak paralel ve seri kırpıcıların farkı, çıkışın hangi elemandan ve diyotun hangi durumunda okunduğu üzerinden tartışıldı. Grafik üzerinden çalışma noktası bulunan transistör sorularına ve işlemsel yükseltece ileride geçileceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
