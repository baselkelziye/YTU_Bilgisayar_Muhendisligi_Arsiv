# Ders 4 Genişletilmiş Notu: Köprü Devreleri, Düğüm ve Çevre Analizi, Süper Düğüm ve Süper Çevre

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Köprü (Bridge) Devreleri
- 2. Matematiksel Ön Bilgiler: Denklem Sistemlerinin Çözümü
- 3. Düğüm (Nodal) Analizi
- 4. Düğüm Analizi Örneği: Akım Kaynaklı Devre
- 5. Süper Düğüm (Supernode)
- 6. Bağımlı Kaynaklı Süper Düğüm Örneği
- 7. Çevre (Mesh) Analizi
- 8. Çevre Analizi Örnekleri
- 9. Süper Çevre (Supermesh)
- 10. Düğüm ve Çevre Analizinin Karşılaştırılması
- Örnek Sorular

## 1. Köprü (Bridge) Devreleri

Önceki hafta seri ve paralel direnç yapıları ile Y (yıldız) ve Δ (üçgen) dönüşümleri işlenmişti. Bu ders, kalan konu olan köprü tipi devrelerle başladı.

Köprü devresi aslında bir **denge devresidir**. Dört direnç ($R_A$, $R_B$, $R_C$, $R_D$) elmas biçiminde bağlanır: besleme üst ve alt uçlara verilir, ölçüm ise sol orta uç C ile sağ orta uç D arasında yapılır (ekrandan, 00:10:00). Slayttaki ifade şöyledir:

- $V_{CD}$ geriminin ölçülmesi algılama (sensing) ve tam dalga doğrultucu devrelerinde kullanılır.
- $R_A = R_B = R_C = R_D$ ise $V_{CD} = 0$ V olur.
- Algılama devrelerinde dirençlerden birinin (genelde $R_D$) değeri sıcaklık, basınç, ışık gibi bir parametreyle orantılıdır; bu durumda $V_{CD}$ o parametrenin fonksiyonu olur.

Hoca bunu bir klima örneğiyle açıkladı. $R_D$ yerine bir sıcaklık sensörü konur. Sensörün direnci sıcaklıkla değişir. Dirençler öyle ayarlanır ki örneğin 25 derecede köprü dengede kalır, $V_{CD}$ sıfır olur ve devre klimayı çalıştırmaz. Sıcaklık değişince sensör direnci değişir, denge bozulur, C ve D arasında bir gerilim oluşur ve bu gerilim bir kontrol devresini tetikler. Yani köprü devrelerinde genelde aranan şey $V_{CD}$'yi sıfır yapan direnç değerleridir.

> **Ek bilgi (derste anlatılmadı):** Köprünün dengede olması için dört direncin eşit olması gerekmez. Slayttaki yerleşime göre $V_C = V\,\dfrac{R_C}{R_A + R_C}$ ve $V_D = V\,\dfrac{R_D}{R_B + R_D}$ olduğundan denge koşulu $R_A/R_C = R_B/R_D$'dir. Dört direncin eşit olması bu koşulun özel bir durumudur. Wheatstone köprüsüyle bilinmeyen direnç ölçümü bu orana dayanır.

Hoca aynı fikrin Y ve Δ yapılarında da kurulabileceğini söyledi: iki Y (ya da iki Δ) yapının oklarla gösterilen iki tarafındaki eşdeğer dirençler eşit olduğunda ortadaki C-D geriliminin oluşmadığını anlattı. Δ düzeninde ortak direncin "maksimum", yani sonsuz (açık devre) gibi davranması gerektiğini, sıfır direncin ise kısa devre anlamına geldiğini hatırlattı.

<!-- BELİRSİZ: Y ve Δ köprü düzenlerinin anlatıldığı slaytın (00:11:46 - 00:14:36) karesi yok; anlatım altyazıdan genel olarak aktarıldı. -->

Gerçek hayatta dengeyi sağlayan dördüncü direnç değeri sensörden gelir; laboratuvar hesaplarında oraya ayarlı bir direnç (reosta) da konabilir.

## 2. Matematiksel Ön Bilgiler: Denklem Sistemlerinin Çözümü

Düğüm ve çevre analizinde birden fazla bilinmeyen ve birden fazla denklem ortaya çıkar. Bu yüzden önce doğrusal denklem sistemlerinin iki çözüm yolu hatırlatıldı.

### 2.1 Yerine koyma (substitution)

Birinci denklemde bir bilinmeyen (örneğin $x$) yalnız bırakılır. Bu ifade ikinci denklemde $x$'in yerine konur. Geriye yalnız $y$'li bir denklem kalır; $y$ bulunur, sonra $x$ birinci denklemden hesaplanır.

### 2.2 Determinant (Cramer) yöntemi

Hoca, devre simülasyon yazılımlarının ve MATLAB gibi araçların çözümü aslında bu tür matris/determinant yöntemleriyle yaptığını söyledi. İki denklem

$$a_1x + b_1y = c_1, \qquad a_2x + b_2y = c_2$$

matris biçiminde yazılır (ekrandan, 00:20:00):

$$\begin{bmatrix} a_1 & b_1 \\ a_2 & b_2 \end{bmatrix} \begin{bmatrix} x \\ y \end{bmatrix} = \begin{bmatrix} c_1 \\ c_2 \end{bmatrix}$$

Matris çarpımı için ilk matrisin sütun sayısı (2) ile ikinci matrisin satır sayısı (2) eşit olmalıdır. Determinantlar:

$$D = \begin{vmatrix} a_1 & b_1 \\ a_2 & b_2 \end{vmatrix} = a_1b_2 - a_2b_1$$

$$D_x = \begin{vmatrix} c_1 & b_1 \\ c_2 & b_2 \end{vmatrix} = c_1b_2 - c_2b_1, \qquad D_y = \begin{vmatrix} a_1 & c_1 \\ a_2 & c_2 \end{vmatrix} = a_1c_2 - a_2c_1$$

Ana determinant $D$ yalnız katsayılardan oluşur. $D_x$ için $x$'in katsayı sütunu ($a_1, a_2$), $D_y$ için $y$'nin katsayı sütunu ($b_1, b_2$) sağ taraftaki $c$ sütunuyla değiştirilir. Sonra $x = D_x/D$ ve $y = D_y/D$ bulunur. Sonuç yerine koyma yöntemiyle aynıdır.

### 2.3 Üç bilinmeyenli sistem

Üç denklemde katsayı matrisi $3 \times 3$ olur. Determinantı hesaplamak için ilk iki sütun matrisin sağına bir kez daha yazılır. Sol üstten sağ alta inen üç köşegenin çarpımları artı, sağ üstten sol alta inen üç köşegenin çarpımları eksi işaretle toplanır. $D_x$, $D_y$, $D_z$ için yine ilgili sütun sağ taraf sütunuyla değiştirilir.

<!-- BELİRSİZ: Hoca 3x3 determinantın terimlerini sözlü sayarken bazı terimler altyazıda bozuk geçiyor; o anın karesi yok. Burada genel kural yazıldı. -->

Hoca iki yöntemin de kullanılabileceğini, ama çok bilinmeyenli düğüm/çevre denklemlerinde determinantın daha pratik olduğunu söyledi. Katsayısı olmayan bir terim determinantta sıfır olarak yazılır.

## 3. Düğüm (Nodal) Analizi

### 3.1 Temel fikir

Slayttaki tanım: düğüm analizi, Ohm yasası ve düğümler arasındaki potansiyel farkları kullanarak bir düğümdeki akımları bulma tekniğidir (ekrandan, 00:25:00).

- İlk sonuç düğüm gerilimleridir, yani her düğümün referansa (toprağa) göre gerilimi.
- Bu gerilimler dirençlerin üzerine düşen gerilimlere eşit değildir.
- İkinci sonuç akımların hesaplanmasıdır.

Düğüm, iki devre elemanının (direnç, kaynak, kondansatör vb.) uçlarının birleştiği noktadır. Düğüm analizi KCL'ye, çevre analizi KVL'ye dayanır. Düğüm analizinde düğüm gerilimleri, çevre analizinde çevre akımları üzerinden gidilir; hoca aradaki farkın bu olduğunu vurguladı.

### 3.2 Referans noktası

İlk adım bir referans düğümü (GND) seçmektir. İşlem kolaylığı için genelde gerilim kaynağının bir ucu seçilir. Bu durumda kaynağın öbür ucundaki düğüm gerilimi doğrudan kaynak gerilimi olur. Hoca bunu multimetre benzetmesiyle anlattı: bir prob GND'de, öbür prob kaynağın öbür ucundaysa ölçülen değer $V_{in}$'dir. Böylece bir bilinmeyen baştan ortadan kalkar: $V_1 = V_{in}$ (ekrandan, 00:30:00).

### 3.3 Örnek 01: Adım adım düğüm analizi

Slayttaki devre (ekrandan, 00:30:00 ve 00:35:00):

```text
Vin (+ ucu V1'de, - ucu toprakta)
V1 --R1-- V2 --R2-- V3 --R4-- V4
                    |          |
                    R3         R5
                    |          |
                    +--- V5 ---+
                          |
                          R6
                          |
                        toprak (Vin'in - ucu)
```

Akımlar şöyle etiketlendi: $I_1$ kaynaktan $R_1$ üzerinden yukarı, $I_2$ $R_2$ üzerinden sağa, $I_3$ $R_3$ üzerinden aşağı, $I_4$ $R_4$ üzerinden sağa, $I_5$ $R_5$ üzerinden aşağı, $I_6$ $R_6$ üzerinden aşağı, $I_7$ kaynağa geri dönen akım. KCL denklemleri (ekrandan, 00:35:00):

$$I_1 = I_2, \quad I_2 = I_3 + I_4, \quad I_2 = I_3 + I_5, \quad I_4 = I_5, \quad I_6 = I_3 + I_5, \quad I_6 = I_3 + I_4$$

### 3.4 Akımı düğüm gerilimleriyle yazmak

$R_1$ direncinde akım $V_1$'den $V_2$'ye doğru kabul edilirse, akım yüksek potansiyelden düşük potansiyele aktığı için $V_1 > V_2$ kabul edilmiş olur. Direncin üzerindeki gerilim Ohm yasasına göre $V_R = I_1R_1$'dir ve bu gerilim iki düğüm geriliminin farkıdır (ekrandan, 00:35:00):

$$V_1 - V_2 = I_1R_1 \quad\Rightarrow\quad I_1 = \frac{V_1 - V_2}{R_1}$$

Fark $V_2 - V_1$ değil $V_1 - V_2$ alınır, çünkü akım yönü öyle kabul edildi. Aynı ifade $V_2 = V_1 - I_1R_1$ olarak da okunabilir. Genel kural: akım A düğümünden B düğümüne kabul edilirse

$$I = \frac{V_A - V_B}{R}$$

Kabul edilen yön yanlışsa sonuç negatif çıkar. Hoca, negatif sonucun çözümün yanlış olduğu anlamına gelmediğini, yalnız akımın gerçek yönünün ters olduğunu gösterdiğini tekrar vurguladı.

> **Hocanın vurgusu:** Akımın yönü başta keyfi seçilir. Sonuç negatif çıkarsa akım ters yöndedir; çözüm yanlış değildir.

Örnekte bütün akımlar böyle yazılır: $I_1 = \dfrac{V_1 - V_2}{R_1}$, $I_2 = \dfrac{V_2 - V_3}{R_2}$, $I_3 = \dfrac{V_3 - V_5}{R_3}$, $I_4 = \dfrac{V_3 - V_4}{R_4}$ vb. Sonra KCL eşitliklerinde akımların yerine bu ifadeler konur. Örneğin $I_1 = I_2$ eşitliği

$$\frac{V_1 - V_2}{R_1} = \frac{V_2 - V_3}{R_2}$$

denklemine dönüşür. $V_1$ bilindiği için bilinmeyen sayısı azalır.

### 3.5 Sayısal sonuç

Hoca sayısal değerleri $V_{in} = 10$ V, $R_1 = 9$ kΩ, $R_2 = 2$ kΩ, $R_6 = 7$ kΩ olarak okudu; ilgili ifadeler $I_1 = \dfrac{10 - V_2}{9\text{k}}$, $I_2 = \dfrac{V_2 - V_3}{2\text{k}}$, $I_6 = \dfrac{V_5 - 0}{7\text{k}}$ biçimindedir. Çözüm sonuçları:

| Düğüm | Gerilim |
|---|---|
| $V_1$ | 10 V |
| $V_2$ | 5,55 V |
| $V_3$ | 4,56 V |
| $V_4$ | 3,74 V |
| $V_5$ | 3,46 V |

<!-- BELİRSİZ: R3, R4, R5 değerleri karelerde okunmadı. Python ile geri hesapta bu sonuçları büyük olasılıkla R3 = 5 kΩ, R4 = 3 kΩ, R5 = 1 kΩ veriyor. -->

Gerilimler kaynaktan uzaklaştıkça azalır. Düğüm gerilimleri bulununca direnç gerilimleri farklarla bulunur: $R_1$ üzerinde $V_1 - V_2$, $R_2$ üzerinde $V_2 - V_3$, $R_4$ üzerinde $V_3 - V_4$ vb. Ana yol boyunca düşen gerilimlerin toplamı 10 V'u vermelidir. Akımlar da gerilim farkı dirence bölünerek bulunur. Ana kol akımı yaklaşık 495 µA çıkar: $I_1 = I_2 = I_6 = I_7$ (ana kol), $I_4 = I_5$ (seri alt kol); $I_3$ bunlara paralel koldadır. Aynı ana kol akımı eşdeğer direnç bulunup 10 V'a bölünerek de elde edilir (python ile doğrulandı: $I \approx 494{,}5$ µA).

### 3.6 Düğüm analizinin adımları

Slayttaki özet (ekrandan, 00:45:00):

1. Bir düğümü referans düğümü seç.
2. Diğer düğümlerin gerilimlerini etiketle.
3. Her elemandan geçen akımı etiketle.
4. Kirchhoff'un akım yasasını (KCL) uygula.
5. Ohm yasasıyla düğüm gerilimlerini düğüme giren ve çıkan akımlara bağla.
6. Düğüm gerilimlerini çöz.
7. Düğüm gerilimleri bilinince akımları hesapla.

Hoca, iki gerilim kaynaklı durumlarda referans seçiminin ek bir işlem gerektireceğini (süper düğüm, Bölüm 5) belirtti.

## 4. Düğüm Analizi Örneği: Akım Kaynaklı Devre

Örnek 02 öğrencilere birkaç dakika çözmeleri için verildi (ekrandan, 00:50:00).

```text
        v1 ----15 Ω---- v2
        |               |
2 A ↑   7 Ω             5 Ω   ↑ 4 A
        |               |
        3 Ω             |
        |               |
       Ref ----------- Ref
```

Soru: 15 Ω direncinden soldan sağa akan akımı bulun. 7 Ω ve 3 Ω seri olduğundan 10 Ω gibi davranır.

$v_1$ düğümünde 2 A giren, çıkanlar 10 Ω'dan aşağı ve 15 Ω'dan sağa:

$$2 = \frac{v_1}{10} + \frac{v_1 - v_2}{15}$$

$v_2$ düğümünde 4 A giren, çıkanlar 5 Ω'dan aşağı ve 15 Ω'dan sola:

$$4 = \frac{v_2}{5} + \frac{v_2 - v_1}{15}$$

Paydalar temizlenince (ekrandan, 00:55:00): $5v_1 - 2v_2 = 60$ ve $-v_1 + 4v_2 = 60$.

Determinantla:

$$D = \begin{vmatrix} 5 & -2 \\ -1 & 4 \end{vmatrix} = 20 - 2 = 18$$

$$D_{v_1} = \begin{vmatrix} 60 & -2 \\ 60 & 4 \end{vmatrix} = 240 + 120 = 360, \qquad D_{v_2} = \begin{vmatrix} 5 & 60 \\ -1 & 60 \end{vmatrix} = 300 + 60 = 360$$

$v_1 = 360/18 = 20$ V, $v_2 = 360/18 = 20$ V. İki düğüm arasında potansiyel farkı yoktur, bu yüzden 15 Ω'dan **akım geçmez** (slayt: "zero current"). Hoca, örneğin $v_1$ 30 V olsaydı akımın $(30 - 20)/15$ olacağını ekledi.

**Soru:** 4 A kaynakla 5 Ω direnç arasında KCL uygulanabilir mi? **Cevap:** Zaten uygulandı: 4 A $v_2$ düğümüne giriyor, 5 Ω ve 15 Ω üzerinden çıkıyor kabul edilerek $4 = \dfrac{v_2 - 0}{5} + \dfrac{v_2 - v_1}{15}$ yazıldı.

## 5. Süper Düğüm (Supernode)

### 5.1 Yüzen gerilim kaynağı sorunu

Slayttaki tanım (ekrandan, 01:05:00): **yüzen gerilim kaynağı**, iki ucundan hiçbiri referans düğümüne bağlı olmayan gerilim kaynağıdır ve düğüm analizi için bir sorundur.

Slayttaki devre:

```text
      c ---------+
      |          |
  V2 (batarya)   R1
      |          |
      b --R2---- a
      |          |
      R3     V1 (batarya, a = V1)
      |          |
     toprak ---- toprak
```

Referans alt düğümdür, bu yüzden $v_a = V_1$. b düğümünde KCL yazılmak istenir: $i_{R2} + i_{R3} + i_{V_2} = 0$, yani

$$\frac{v_a - v_b}{R_2} - \frac{v_b}{R_3} + i_{V_2} = 0$$

Burada $i_{V_2}$ bilinmez. Dirençli kollarda akım Ohm yasasıyla gerilim farkı/direnç olarak yazılabilir, ama gerilim kaynağı kolunda direnç olmadığı için $\dfrac{v_c - v_b}{\text{direnç}}$ gibi bir ifade yoktur.

### 5.2 Süper düğümle çözüm

Kaynağın iki ucu tek bir düğüm gibi düşünülür. c düğümünün gerilimi b'ninkinden kaynak gerilimi kadar fazladır (ekrandan, 01:05:00):

$$v_c = v_b + V_2$$

Hoca bunu sayıyla açıkladı: $v_b = 10$ V, $V_2 = 5$ V ise c noktasında prob tutulunca 15 V ölçülür. Kaynak akımı, $R_1$ üzerinden gelen akıma eşittir:

$$i = \frac{V_1 - v_c}{R_1} = \frac{V_1 - (v_b + V_2)}{R_1}$$

Böylece b düğümündeki KCL yalnız $v_b$ bilinmeyeniyle yazılır:

$$\frac{V_1 - v_b}{R_2} - \frac{v_b}{R_3} + \frac{V_1 - (v_b + V_2)}{R_1} = 0$$

Hoca bunu "kaynağın gerilimini düğüm gerilimine yedirmek" ya da "düğümü aşağı kaydırmak" diye anlattı.

> **Hocanın vurgusu:** Süper düğüm önemli bir konudur. İki düğüm arasında yalnız gerilim kaynağı varsa o koldaki akım Ohm yasasıyla yazılamaz; kaynağın gerilimi düğüm gerilimi bağıntısına taşınır.

> **Ders sonrası not:** Hoca bu işlemi birkaç kez "süperpozisyon" diye andı; doğru terim süper düğümdür (supernode). Süperpozisyon, birden fazla kaynağın etkilerini ayrı ayrı bulup toplayan farklı bir yöntemdir.

### 5.3 İkinci süper düğüm örneği

Ardından bir referansa bağlı 4 V kaynak ve iki düğüm arasında 8 V kaynak içeren bir örnek anlatıldı. 4 V kaynağın üst düğümü doğrudan 4 V'tur. $V_1$ düğümünde KCL yazılırken 6 Ω üzerinden $\dfrac{V_1 - 4}{6}$ ve 12 Ω üzerinden bir akım yazılır, ama 8 V kaynaktan geçen akım yazılamaz. Kaynak bağıntısından $V_1 - V_2 = 8$ V, yani $V_2 = V_1 - 8$ yazılır ve $V_2$'ye bağlı bütün akımlar (12 Ω akımı, 2 A kaynak) $V_1 - 8$ cinsinden ifade edilir.

<!-- BELİRSİZ: Bu örneğin (01:06:09 - 01:09:13) karesi yok; devrenin tam bağlantısı ve hangi dirençlerin hangi düğümlere bağlı olduğu altyazıdan çıkarılamıyor. -->

## 6. Bağımlı Kaynaklı Süper Düğüm Örneği

Örnek 03 öğrencilere yaklaşık on beş dakika çözmeleri için verildi. Soru: devredeki düğüm-referans gerilimlerini bulun; düğümleri ve süper düğümleri belirleyin, referans dışındaki her düğüme KCL yazın (ekrandan, 01:10:00).

Devre (elmas biçiminde; Ref ortada):

| Eleman | Bağlı olduğu düğümler | Not |
|---|---|---|
| 0,5 Ω | $v_1$ – $v_2$ | $v_x$: + ucu $v_2$ tarafında |
| 14 A bağımsız akım kaynağı | Ref → $v_2$ | yukarı, $v_2$'ye akım verir |
| 2 Ω | $v_2$ – $v_3$ | |
| 12 V gerilim kaynağı | $v_1$ – Ref | − ucu $v_1$'de, + ucu Ref'te |
| $0{,}5v_x$ bağımlı akım kaynağı | Ref → $v_3$ | sağa, $v_3$'e akım verir |
| 2,5 Ω | $v_1$ – $v_4$ | $v_y$: + ucu $v_4$ tarafında |
| 1 Ω | Ref – $v_4$ | |
| $0{,}2v_y$ bağımlı gerilim kaynağı | $v_3$ – $v_4$ | $v_3$ ile $v_4$ süper düğüm |

Slaytta $v_1$-Ref ve $v_3$-$v_4$ çiftleri kesik çizgiyle süper düğüm olarak işaretlidir.

### 6.1 Referans seçimi

Referans ortadaki düğümdür. Hoca bunun iki nedenini söyledi: 12 V kaynağın bir ucu referansta olduğu için bir düğüm gerilimi doğrudan bulunur; ayrıca orta düğüm referans olunca birçok akım ifadesinde $-0$ terimi çıkar ve denklemler sadeleşir.

### 6.2 Denklemler

12 V kaynak ters bağlıdır (− ucu $v_1$'de): $v_1 = -12$ V.

$v_2$ düğümü: 14 A girer, 0,5 Ω ve 2 Ω üzerinden çıkar (ekrandan, 01:30:00):

$$14 = \frac{v_2 - v_1}{0{,}5} + \frac{v_2 - v_3}{2}$$

$v_3$ düğümünde $0{,}5v_x$ girer, 2 Ω üzerinden $\dfrac{v_3 - v_2}{2}$ çıkar. Ama $v_3$ ile $v_4$ arasındaki bağımlı gerilim kaynağının akımı yazılamaz. Bu yüzden o kaynaktan geçen akım yerine, $v_4$ düğümünden 1 Ω ve 2,5 Ω üzerinden çıkan akımların toplamı yazılır; çünkü kaynaktan gelen akım bu iki akımın toplamına eşittir:

$$0{,}5v_x = \frac{v_3 - v_2}{2} + \frac{v_4}{1} + \frac{v_4 - v_1}{2{,}5}$$

Bağımlı kaynak bağıntıları (ekrandan, 01:30:00 ve 01:35:00):

$$v_3 - v_4 = 0{,}2v_y = 0{,}2(v_4 - v_1), \qquad 0{,}5v_x = 0{,}5(v_2 - v_1)$$

Düzenlenmiş dört denklem (ekrandan, 01:35:00):

$$\begin{aligned} -2v_1 + 2{,}5v_2 - 0{,}5v_3 &= 14 \\ 0{,}1v_1 - v_2 + 0{,}5v_3 + 1{,}4v_4 &= 0 \\ v_1 &= -12 \\ 0{,}2v_1 + v_3 - 1{,}2v_4 &= 0 \end{aligned}$$

$v_1$ bilindiği için kalan üç bilinmeyen üçlü determinantla ya da yerine koymayla çözülür. Sonuç (python ile doğrulandı):

$$v_1 = -12 \text{ V}, \quad v_2 = -4 \text{ V}, \quad v_3 = 0 \text{ V}, \quad v_4 = -2 \text{ V}$$

### 6.3 Negatif gerilim ve akım yönü

Hoca negatif sonuçların anlamını bu örnekte gösterdi (ekrandan, 01:35:00). 0,5 Ω'dan $v_2$'ye doğru (yukarı) kabul edilen akım:

$$\frac{v_2 - v_1}{0{,}5} = \frac{-4 - (-12)}{0{,}5} = \frac{8}{0{,}5} = 16 \text{ A}$$

Pozitif çıktığı için kabul edilen yön doğrudur. Hoca karşılaştırma için $v_1$ $+12$ olsaydı sonucun $\dfrac{-4 - 12}{0{,}5} = -32$ A çıkacağını, bunun da akımın ters yönde aktığını göstereceğini söyledi. 2 Ω'da ise $v_3 = 0$, $v_2 = -4$ olduğundan akım $v_3$'ten $v_2$'ye doğru $\dfrac{0 - (-4)}{2} = 2$ A'dir.

**Soru:** 14 A kaynağın akımı yukarı, $0{,}5v_x$ kaynağının akımı da yukarı gösterilse sorun olur mu? **Cevap:** Akım yönleri önemli değildir; önemli olan yazılan denklemin seçilen yönlerle tutarlı olmasıdır. Akımlar bir yönde gösterilip denklem başka yönde yazılırsa hata olur. Denklemler doğru yazılınca işaretler gerçek yönü kendiliğinden verir.

> **Hocanın vurgusu:** Bu örnek güzel bir örnektir; sonuca bakmadan evde yeniden çözün.

## 7. Çevre (Mesh) Analizi

### 7.1 Temel fikir

Çevre analizi KVL'ye dayanır. KVL'ye göre bir kapalı çevrede (loop) devre elemanlarının üzerindeki gerilimlerin cebirsel toplamı sıfırdır; üreteçlerin verdiği enerji tüketiciler tarafından harcanır. Düğüm analizinde akım denklemleri gerilim cinsinden yazılıyordu; burada gerilim denklemleri akım cinsinden yazılır.

### 7.2 Slayttaki devre

Slayttaki devrede $V_{in}$, $R_1$, $R_2$, $R_3$, $R_6$ birinci çevreyi; $R_3$, $R_4$, $R_5$ ikinci çevreyi oluşturur (ekrandan, 01:40:00). Birinci çevrede $i_1$, ikincide $i_2$ dolaşır, ikisi de saat yönündedir.

Hoca, bunun düğüm analizi olmadığını, $i_1$ ile $i_2$ arasında bir KCL eşitliği aranmadığını vurguladı; her çevre akımı kendi çevresinde dolaşır.

$i_1$ çevresinde KVL:

$$V_{in} = V_1 + V_2 + V_3 + V_6$$

$i_2$ çevresinde $R_3$ bu kez üreteç gibi davranır (polarite $i_1$'e göre belirlendiği için):

$$V_3 = V_4 + V_5$$

### 7.3 Gerilimleri çevre akımlarıyla yazmak

Slayttaki işaret kuralı (ekrandan, 01:40:00): bir dirençte soldan $I_a$, sağdan $I_b$ geliyorsa ve + ucu soldaysa

$$V_R = (I_a - I_b)R$$

Buna göre $V_1 = i_1R_1$, $V_2 = i_1R_2$, $V_3 = (i_1 - i_2)R_3$, $V_4 = i_2R_4$, $V_5 = i_2R_5$, $V_6 = i_1R_6$.

> **Hocanın vurgusu:** $i_1$ referans alınıp polarite ona göre yazıldıysa ortak dirençte $(i_1 - i_2)R_3$ yazılır. Bunu $(i_2 - i_1)$ olarak yazıp işareti düzeltmezseniz soru başka yere gider.

## 8. Çevre Analizi Örnekleri

### 8.1 Örnek 04: Sayısal devre

Değerler (ekrandan, 01:45:00): $V_{in} = 12$ V; birinci çevrede 4 kΩ, 8 kΩ, 1 kΩ ve ortak 5 kΩ; ikinci çevrede ortak 5 kΩ, 6 kΩ ve 3 kΩ.

Birinci çevre (mA ve kΩ birimleriyle):

$$12 = 4i_1 + 8i_1 + 5(i_1 - i_2) + 1i_1 \quad\Rightarrow\quad 18i_1 - 5i_2 = 12$$

İkinci çevrede 5 kΩ üreteç gibidir:

$$5(i_1 - i_2) = 6i_2 + 3i_2 = 9i_2$$

Çözüm: $i_1 \approx 0{,}740$ mA, $i_2 \approx 0{,}264$ mA (python ile doğrulandı). Direnç gerilimleri (slayt tablosu):

| Direnç | Gerilim (V) |
|---|---|
| 4 kΩ ($i_1$) | 2,96 |
| 8 kΩ ($i_1$) | 5,92 |
| 5 kΩ ($i_1 - i_2$) | 2,39 |
| 6 kΩ ($i_2$) | 1,59 |
| 3 kΩ ($i_2$) | 0,804 |
| 1 kΩ ($i_1$) | 0,740 |

Seri ana yol boyunca $12 = 2{,}96 + 5{,}92 + 2{,}39 + 0{,}74$. Paralel kollar toplanmaz: 6 kΩ ve 3 kΩ gerilimlerinin toplamı 5 kΩ gerilimine eşit olmalıdır. Slayttaki kural: hiçbir direnç gerilimi devredeki kaynakların toplamından (burada 12 V) büyük olamaz.

> **Ders sonrası not:** Python ile 5 kΩ gerilimi $\approx 2{,}38$ V, 3 kΩ gerilimi $\approx 0{,}793$ V çıkıyor; slayttaki 2,39 ve 0,804 büyük olasılıkla yuvarlama farkıdır. Slayt tablosunun ilk satırında $V_{R1} = i_1R_2$ yazıyor; doğrusu $i_1R_1$'dir.

### 8.2 Çevre analizinin adımları

1. Çevreleri belirle.
2. Her çevreye bir akım tanımla; bütün çevre akımları aynı yönde (hepsi saat yönünde ya da hepsi tersi) olmalı. Hoca bunun kritik olduğunu, çünkü ortak dirençlerin ikinci çevrede üreteç gibi davranacağını söyledi.
3. KVL denklemlerini yaz.
4. Ohm yasasıyla gerilimleri çevre akımları cinsinden yaz.
5. Çevre akımlarını çöz.
6. Her elemandaki akımı ilgili dirençle çarparak gerilimi bul.

Hoca, çevre analizinin öğrencilere düğüm analizinden daha kolay geldiğini ve daha çok kullanıldığını söyledi.

### 8.3 Örnek 05: İki kaynaklı devre

Devre (ekrandan, 01:50:00): sol kolda 42 V (+ üstte), üstte 6 Ω, ortak kolda 3 Ω, üstte 4 Ω, sağ kolda 10 V (− üstte, + altta). İki çevre akımı da saat yönünde. Soru: $i_1$ ve $i_2$'yi bulun.

Birinci çevre (ekrandan, 01:55:00):

$$-42 + 6i_1 + 3(i_1 - i_2) = 0 \quad\Rightarrow\quad 9i_1 - 3i_2 = 42$$

İkinci çevrede 3 Ω üreteç konumundadır, başına eksi konur; 10 V kaynakta akım + uçtan çıktığı için o da üreteçtir:

$$-3(i_1 - i_2) + 4i_2 - 10 = 0 \quad\Rightarrow\quad -3i_1 + 7i_2 = 10$$

Hoca ortak terimin $3(i_2 - i_1)$ olarak da yazılabileceğini söyledi; dışarıdaki eksi içeri alınınca aynı ifade çıkar.

**Soru:** İkinci çevrede $i_2$, 3 Ω direncine − ucundan giriyor; terim eksi olmamalı mı? Açınca $+3i_2$ oluyor. **Cevap:** Terimin başına eksi konduğu için bu doğrudur. Parantezin içi birinci çevredeki gibi $(i_1 - i_2)$ tanımlandı ve değiştirilemez; içerisi değiştirilecekse başındaki işaret de değiştirilmelidir, yani $3(i_2 - i_1)$ yazılır.

Determinant:

$$D = \begin{vmatrix} 9 & -3 \\ -3 & 7 \end{vmatrix} = 63 - 9 = 54$$

$$D_{i_1} = \begin{vmatrix} 42 & -3 \\ 10 & 7 \end{vmatrix} = 42 \cdot 7 - (10)(-3) = 294 + 30 = 324$$

$i_1 = 324/54 = 6$ A; yerine koyunca $i_2 = (10 + 18)/7 = 4$ A. İkisi de pozitif olduğundan kabul edilen yönler doğrudur. Ortak 3 Ω'dan yukarıdan aşağı $6 - 4 = 2$ A geçer.

> **Ders sonrası not:** Hoca $D_{i_1}$'i önce $294 - 30 = 264$ olarak hesapladı (kare 01:55:00'te de 264 yazılı); bir öğrencinin uyarısıyla $+30$ olması gerektiğini kabul edip 324'e düzeltti. Doğru değer 324'tür.

### 8.4 Örnek 06: Kaynağın gücü

Soru: 2 V kaynağın verdiği gücü bulun (ekrandan, 02:00:00).

Devre: sol kolda 5 V (+ üstte), üstte 4 Ω ve 5 Ω, ortak kolda 2 Ω ile seri 2 V kaynak (− üstte, + altta), sağ kolda 1 V (+ üstte). Çevre akımları saat yönünde.

Çevre 1: $-5 + 4i_1 + 2(i_1 - i_2) - 2 = 0$, yani $6i_1 - 2i_2 = 7$.

Çevre 2: $+2 + 2(i_2 - i_1) + 5i_2 + 1 = 0$, yani $-2i_1 + 7i_2 = -3$.

Determinant: $D = 6 \cdot 7 - (-2)(-2) = 42 - 4 = 38$; $D_{i_1} = 7 \cdot 7 - (-3)(-2) = 49 - 6 = 43$.

$$i_1 = \frac{43}{38} \approx 1{,}132 \text{ A}, \qquad i_2 = -\frac{2}{19} \approx -0{,}1053 \text{ A}$$

$i_2$ negatif çıktı: gerçek yönü kabul edilenin tersidir. Bu durumda 2 V kaynaktan geçen akım iki çevre akımının farkıdır, $i_1 - i_2 \approx 1{,}132 + 0{,}105 = 1{,}237$ A. Akım kaynağın + ucundan çıktığı için kaynak güç verir (üreteçtir).

> **Ders sonrası not:** Hoca gücü yaklaşık "2,4 W" diye söyledi. $P = 2 \times 1{,}237 \approx 2{,}47$ W'tır (python ile doğrulandı). İşaret kuralına göre kaynak bu gücü verir (soğurulan güç olarak yazılırsa $-2{,}47$ W).

## 9. Süper Çevre (Supermesh)

### 9.1 Sorun

Çevre analizinde her elemanın gerilimi KVL'de yazılabilmelidir: dirençler için akım çarpı direnç, gerilim kaynakları için doğrudan değer. Akım kaynağının uçlarındaki gerilim bilinmez, bu yüzden akım kaynağı içeren bir çevrenin KVL'si yazılamaz.

### 9.2 Örnek 07

Soru: devrede gösterilen $i$ akımını bulun (ekrandan, 02:05:00).

Devre:

```text
 +---------+---------+
 |         |         |
 |        1 Ω       2 Ω        (üst çevre: i2)
 |         |         |
7 V        +--3 Ω----+   (i: 3 Ω'dan soldan sağa)
 |         |         |
 |      7 A ↓       1 Ω        (sağ alt çevre: i3)
 |         |         |
 |        2 Ω        |
 |         |         |
 +---------+---------+
 (sol çevre: i1)
```

Üç çevre akımı da saat yönündedir. 7 A akım kaynağı $i_1$ ve $i_3$ çevrelerinin ortak kolundadır. Bu iki çevre birleştirilip tek bir süper çevre olarak dolaşılır; akım kaynağının bulunduğu kol devre dışı bırakılır (ekrandan, 02:05:00):

$$\text{Süper çevre: } -7 + 1(i_1 - i_2) + 3(i_3 - i_2) + 1i_3 = 0$$

$$\text{Çevre 2: } 1(i_2 - i_1) + 2i_2 + 3(i_2 - i_3) = 0 \quad\Rightarrow\quad -i_1 + 6i_2 - 3i_3 = 0$$

Hoca çevre 2'yi kendi alışkanlığıyla $-1(i_1 - i_2) + 2i_2 - 3(i_3 - i_2)$ biçiminde de yazdı; ikisi aynıdır.

Akım kaynağı çevre akımlarına bağlanır:

$$i_1 - i_3 = 7 \text{ A}$$

Üç denklem, üç bilinmeyen. Sonuç: $i_1 = 9$ A, $i_2 = 2{,}5$ A, $i_3 = 2$ A (python ile doğrulandı).

> **Hocanın vurgusu:** Akım kaynağı KVL'de bir gerilim değeri vermediği için o kolun KVL'si yazılamaz. Süper çevrede kaynağın kolu atlanır, kaynağın bilgisi ise $i_1 - i_3 = 7$ eşitliğiyle kullanılır.

İstenen $i$ akımının çözümü için Örnek Sorular bölümüne bakın.

## 10. Düğüm ve Çevre Analizinin Karşılaştırılması

Son örnek önce öğrencilere verildi, sonra aynı devre iki yöntemle de çözüldü (ekrandan, 02:10:00).

```text
        8 Ω     v1    2 Ω (ix →)   v2     10 Ω     v3
 +----/\/\/----+----/\/\/---------+-----/\/\/-----+
 |             |                  |  <--- 8 A --- |   (8 A kaynak v3'ten v2'ye)
100 V         4 Ω                3 Ω             5 Ω
 |             |                  |               |
 +-------------+------ toprak ----+---------------+
```

### 10.1 Düğüm analiziyle

$v_1$ düğümü: $\dfrac{100 - v_1}{8} = \dfrac{v_1}{4} + \dfrac{v_1 - v_2}{2}$

$v_2$ düğümü (8 A girer): $\dfrac{v_1 - v_2}{2} + 8 = \dfrac{v_2 - v_3}{10} + \dfrac{v_2}{3}$

$v_3$ düğümü (8 A çıkar): $\dfrac{v_2 - v_3}{10} = 8 + \dfrac{v_3}{5}$

Sonuç: $v_1 \approx 25{,}89$ V, $v_2 \approx 20{,}31$ V ve

$$i_x = \frac{v_1 - v_2}{2} \approx \frac{5{,}58}{2} \approx 2{,}79 \text{ A}$$

(python ile doğrulandı; $v_3 \approx -19{,}90$ V).

### 10.2 Çevre analiziyle

Dört çevre vardır (ekrandan, 02:15:00). Ama 8 A kaynak yalnız dördüncü çevrenin dış kolundadır ve yönü çevre akımına terstir, bu yüzden $i_4 = -8$ A doğrudan bilinir. Üç denklem yeter:

$$\begin{aligned} -100 + 8i_1 + 4(i_1 - i_2) &= 0 &\Rightarrow\quad 12i_1 - 4i_2 &= 100 \\ 4(i_2 - i_1) + 2i_2 + 3(i_2 - i_3) &= 0 &\Rightarrow\quad -4i_1 + 9i_2 - 3i_3 &= 0 \\ 3(i_3 - i_2) + 10(i_3 + 8) + 5i_3 &= 0 &\Rightarrow\quad -3i_2 + 18i_3 &= -80 \end{aligned}$$

Çözüm: $i_2 = i_x \approx 2{,}79$ A. İki yöntem aynı sonucu verir.

**Soru:** Buradaki "süper" yaklaşım bize ne sağladı? **Cevap:** Bu tam bir süper çevre değildir. Akım kaynağı ortak kolda olsaydı o kol atlanıp iki çevre birleştirilecekti. Burada kaynak yalnız bir çevrenin kolunda olduğu için o çevrenin KVL'si yazılmaz, onun yerine $i_4 = -8$ A bilgisi kullanılır. Süper çevredeki zorluk (akım kaynağının gerilimi bilinmez) burada da vardır.

> **Ders sonrası not:** Hoca bu cevapta da zaman zaman "süperpozisyon" kelimesini kullandı; kastedilen süper çevredir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:50:00): Şekildeki devrede (2 A ve 4 A akım kaynakları, 7 Ω + 3 Ω, 5 Ω, ara 15 Ω) 15 Ω direncinden soldan sağa akan akımı düğüm analiziyle bulun.

> **Çözüm (derste verildi):** $2 = \dfrac{v_1}{10} + \dfrac{v_1 - v_2}{15}$, $4 = \dfrac{v_2}{5} + \dfrac{v_2 - v_1}{15}$; $5v_1 - 2v_2 = 60$, $-v_1 + 4v_2 = 60$; $v_1 = v_2 = 20$ V. 15 Ω'dan akım geçmez: $i = 0$.

**Soru 2** (ekrandan, 01:10:00): Bağımlı kaynaklı elmas devrede (Bölüm 6'daki tablo) düğüm-referans gerilimlerini bulun; düğümleri ve süper düğümleri belirleyin, referans dışındaki her düğüme KCL yazın.

> **Çözüm (derste verildi):** $v_1 = -12$ V; $14 = \dfrac{v_2 - v_1}{0{,}5} + \dfrac{v_2 - v_3}{2}$; $0{,}5(v_2 - v_1) = \dfrac{v_3 - v_2}{2} + v_4 + \dfrac{v_4 - v_1}{2{,}5}$; $v_3 - v_4 = 0{,}2(v_4 - v_1)$. Sonuç: $v_1 = -12$, $v_2 = -4$, $v_3 = 0$, $v_4 = -2$ V.

**Soru 3** (ekrandan, 01:50:00): 42 V ve 10 V kaynaklı, 6 Ω, 3 Ω, 4 Ω dirençli devrede çevre akımları $i_1$ ve $i_2$'yi bulun.

> **Çözüm (derste verildi):** $9i_1 - 3i_2 = 42$, $-3i_1 + 7i_2 = 10$; $D = 54$, $D_{i_1} = 324$; $i_1 = 6$ A, $i_2 = 4$ A. 3 Ω'dan aşağı doğru 2 A geçer.

**Soru 4** (ekrandan, 02:00:00): 5 V, 2 V ve 1 V kaynaklı, 4 Ω, 2 Ω, 5 Ω dirençli devrede 2 V kaynağın verdiği gücü bulun.

> **Çözüm (derste verildi):** $6i_1 - 2i_2 = 7$, $-2i_1 + 7i_2 = -3$; $i_1 = 43/38 \approx 1{,}132$ A, $i_2 = -2/19 \approx -0{,}105$ A. Kaynak akımı $\approx 1{,}237$ A, verilen güç $\approx 2{,}47$ W (hoca yaklaşık 2,4 W dedi).

**Soru 5** (ekrandan, 02:05:00): Örnek 07 devresinde (7 V, 7 A akım kaynağı, 1 Ω, 2 Ω, 3 Ω, 2 Ω, 1 Ω) şekilde gösterilen $i$ akımını (3 Ω'dan soldan sağa) bulun.

> **Çözüm (derste verilmedi):** Derste çevre akımları $i_1 = 9$ A, $i_2 = 2{,}5$ A, $i_3 = 2$ A bulundu ama $i$ söylenmedi. 3 Ω direnci üst çevre ($i_2$) ile sağ alt çevrenin ($i_3$) ortak koludur. Saat yönündeki $i_3$ bu dirençte soldan sağa, $i_2$ sağdan sola akar. Bu yüzden $i = i_3 - i_2 = 2 - 2{,}5 = -0{,}5$ A; yani 3 Ω'dan sağdan sola 0,5 A akar (python ile doğrulandı).

**Soru 6** (ekrandan, 02:10:00): 100 V kaynaklı, 8 Ω, 4 Ω, 2 Ω, 3 Ω, 10 Ω, 5 Ω dirençli ve 8 A akım kaynaklı devrede $i_x$ akımını önce düğüm, sonra çevre analiziyle bulun.

> **Çözüm (derste verildi):** Düğüm: $v_1 \approx 25{,}89$ V, $v_2 \approx 20{,}31$ V, $i_x = (v_1 - v_2)/2 \approx 2{,}79$ A. Çevre: $i_4 = -8$ A, $12i_1 - 4i_2 = 100$, $-4i_1 + 9i_2 - 3i_3 = 0$, $-3i_2 + 18i_3 = -80$; $i_2 = i_x \approx 2{,}79$ A.

## Dersin Toparlaması

Ders köprü devreleriyle başladı: dört dirençli bir köprüde orta uçlar arasındaki $V_{CD}$ gerilimi, denge sağlandığında sıfırdır; bir direnç sensörle değişince bu gerilim ölçülen büyüklüğün göstergesi olur. Ardından çok bilinmeyenli denklemleri çözmek için yerine koyma ve determinant (Cramer) yöntemleri hatırlatıldı.

Dersin ana konusu iki sistematik devre çözüm yöntemiydi. Düğüm analizi KCL'ye dayanır: referans seçilir, düğüm gerilimleri bilinmeyen alınır, her akım $(V_A - V_B)/R$ olarak yazılır. Çevre analizi KVL'ye dayanır: aynı yönde çevre akımları tanımlanır, ortak dirençlerde akım farkı kullanılır. İki yöntemde de kaynak türü sorun çıkarabilir: iki düğüm arasındaki gerilim kaynağı için süper düğüm, akım kaynağı içeren kol için süper çevre kullanılır; kaynak bağıntısı ek denklem olur. Son örnekte aynı devre iki yöntemle çözüldü ve aynı sonuç elde edildi. Hoca bir sonraki derste yeni konuya geçmeden süper düğüm ve süper çevre örnekleriyle bu konuların pekiştirileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
