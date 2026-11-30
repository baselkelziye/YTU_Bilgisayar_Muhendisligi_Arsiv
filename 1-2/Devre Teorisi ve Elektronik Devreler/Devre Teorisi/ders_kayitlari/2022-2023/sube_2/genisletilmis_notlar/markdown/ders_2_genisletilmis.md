# Ders 2 Genişletilmiş Notu: Ohm Yasası, Devre Terminolojisi, Kirchhoff'un Akım ve Gerilim Yasaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersin Tekrarı
- 2. Özdirenç ve Malzemeler
- 3. Direnç ve Fiziksel Boyutlar
- 4. Birimler
- 5. Kısa Devre ve Açık Devre
- 6. İletkenlik
- 7. Dirençte Güç, Üreten ve Tüketen Elemanlar
- 8. Devre Terminolojisi: Düğüm, Yol, Döngü, Dal
- 9. Kirchhoff'un Akım Yasası (KCL)
- 10. Kirchhoff'un Gerilim Yasası (KVL)
- 11. KCL Örnekleri
- 12. KVL Örnekleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Önceki Dersin Tekrarı

Ders, bir önceki haftanın kısa bir tekrarıyla başladı. İlk derste elektrik devrelerindeki akım ve gerilim bir su benzetmesi üzerinden somutlaştırılmıştı: suyun akması için iki nokta arasında seviye farkı gerektiği gibi, akımın oluşması için de iki nokta arasında **potansiyel farkı** gerekir. Potansiyel farkı olmayan iki nokta arasında akım akmaz.

Ohm yasası $V = I \cdot R$ biçiminde yazılmıştı. Burada $I$ akımdır ve akımın kendi tanımı

$$i = \frac{dq}{dt}$$

biçimindedir. Yani akım, iki nokta arasındaki yük değişiminin zamana göre hızı, bir anlamda yükün "debisi"dir. Güç de $P = V \cdot I$ olarak tanımlanmıştı.

Bu derste Ohm yasasına biraz daha ayrıntılı bakılacak, ardından ileride düğüm gerilimleri ve çevre akımları yöntemlerinin temeli olacak Kirchhoff yasaları (KCL ve KVL) anlatılacak ve örnekler çözülecektir. Hoca, bu yasaların temel oluşturduğu için çok iyi anlaşılması gerektiğini vurguladı.

## 2. Özdirenç ve Malzemeler

Ohm yasasındaki en önemli parametrelerden biri dirençtir ($R$). Direnç, akımı sönümleyen, ona karşı koyan (rezistif) etkidir. Gerçek hayatta akım sürtünmesiz, hiç sönümlenmeden ilerleyemez; elektronların hareketini zorlaştıran malzemeler vardır ve bunlara direnç denir.

Bu etki, malzemeye bağlı bir katsayıdan gelir: **özdirenç** (resistivity), sembolü $\rho$. Özdirenç, malzemenin cinsine göre değişen karakteristik bir parametredir. Oda sıcaklığındaki (300 K) bazı malzemelerin özdirençleri slaytta şöyle verildi (ekrandan, 00:10:00):

| Malzeme | Özdirenç ($\Omega\cdot$cm) | Kullanım |
|---|---|---|
| Gümüş (silver) | $1.64\times10^{-8}$ | İletken |
| Bakır (copper) | $1.72\times10^{-8}$ | İletken |
| Alüminyum | $2.8\times10^{-8}$ | İletken |
| Altın | $2.45\times10^{-8}$ | İletken |
| Karbon (grafit) | $4\times10^{-5}$ | İletken |
| Germanyum | $0.47$ | Yarı iletken |
| Silisyum | $640$ | Yarı iletken |
| Kağıt | $10^{10}$ | Yalıtkan |
| Mika | $5\times10^{11}$ | Yalıtkan |
| Cam | $10^{12}$ | Yalıtkan |
| Teflon | $3\times10^{12}$ | Yalıtkan |

Hoca tablodaki bazı satırları yorumladı:

- **Gümüş** en düşük özdirence sahiptir ama pahalıdır; bu yüzden iletim hatlarında kullanılmaz.
- **Bakır**, hem maliyeti düşük hem özdirenci düşük (iletkenliği yüksek) olduğu için zil telinden şebeke kablolarına kadar her yerde iletken olarak kullanılır. Alüminyum da benzer biçimde iletken olarak kullanılır.
- **Altın**ın özdirenci bakırdan biraz yüksektir; avantajı çok ince işlenebilmesidir.
- **Germanyum ve silisyum** yarı iletkendir. Yarı iletken, normalde (bir tetikleme yokken) yalıtkan gibi davranan, uygun bir koşul (örneğin uygun gerilim) sağlandığında iletime geçen malzemedir. Diyot ve transistör bu malzemelerden yapılan en bilinen devre elemanlarıdır. Bu ders birinci sınıfın Devre Teorisi dersidir; yarı iletken elemanlar ikinci sınıftaki Elektronik Devreler dersinde ayrıntılı işlenir.
- **Kağıt, mika, cam, teflon** gibi yalıtkanların özdirenci çok yüksektir.

## 3. Direnç ve Fiziksel Boyutlar

Bir cismin direnci yalnız malzemesine değil, fiziksel boyutlarına da bağlıdır (ekrandan, 00:15:00):

$$R = \rho \frac{L}{A}$$

Burada $L$ taşıyıcıların hareket ettiği uzunluk, $A$ serbest yüklerin içinden geçtiği kesit alanıdır.

- $\rho$ sabit tutulup **uzunluk** artırılırsa direnç doğru orantılı olarak artar. Hoca şebekeden uzak bir yere doğru akım taşınmasını örnek verdi: hat uzadıkça direnç artar ve aynı gücü aynı oranda taşımak zorlaşır.
- $L$ sabit tutulup **kesit alanı** artırılırsa direnç azalır. Bir metrelik ince bir telefon kablosu ile kesiti daha büyük normal bir elektrik kablosu karşılaştırılırsa, kalın kablonun direnci daha düşüktür.

Öyleyse kabloları sınırsız kalınlaştırmak mantıklı olur mu? Hoca bunun bir yere kadar işlediğini anlattı. Binalarda kablolar belirli boyuttaki borular içinden geçer; kabloyu çok büyütmek yer sorunu, manyetik alan etkileri, gürültüden etkilenme gibi sorunlar doğurur. Bu yüzden şebekeler standartlaştırılmış optimum kalınlıklarla kurulur.

Sonuç olarak bir malzemenin $\rho$ değeri, hattın uzunluğu ve kablonun kesit alanı verilirse $R$ hesaplanabilir; bu direnç, içinden geçen akımla çarpılınca Ohm yasasıyla gerilim bulunur.

## 4. Birimler

Hoca birimlerin çok önemli olduğunu vurguladı:

- Amper ile ohm çarpılırsa volt elde edilir.
- Miliamper ile kiloohm çarpılırsa yine volt elde edilir, çünkü $10^{-3}\cdot10^{3} = 1$'dir.
- Akımın birimi amperdir; $i = dq/dt$ olduğundan amper, coulomb bölü saniyedir.

> **Hocanın vurgusu:** Sınavlarda birim hataları çok yapılıyor ve puan kırılıyor. Volt, milivolt, miliamper, kiloohm gibi öneklerin neye karşılık geldiği bilinmeli ve hesaplar buna göre yapılmalıdır.

Bir öğrencinin sorusu üzerine hoca, soruda kiloohm verilirse $10^3$ ile çarpılarak, yalnızca ohm verilirse doğrudan ohm olarak kullanılacağını hatırlattı.

## 5. Kısa Devre ve Açık Devre

### 5.1 Kısa devre

**Kısa devre**, direncin sıfır olduğu durumdur: $R = 0\ \Omega$. Bu durumda Ohm yasasına göre

$$v = iR = 0\ \text{V}$$

olur; dirençten ne kadar akım geçerse geçsin (100 A da olsa 1000 A da olsa) üzerinde gerilim oluşmaz (ekrandan, 00:20:00). Gerçekte her kablonun $R = \rho L/A$ kadar küçük de olsa bir direnci vardır; kısa devre teorik bir modeldir.

<!-- BELİRSİZ: Hoca bu kısımda (00:21:21 civarı) toprağı "özdirenci sıfır" ve "çok yalıtkan" diye aynı cümlede andı; ifade çelişkili olduğu için nota alınmadı. -->

### 5.2 Açık devre

**Açık devre** bunun tersidir: direnç sonsuzdur. Sonsuz direnç pratikte devrenin bağlı olmadığı, örneğin bir anahtarın açık olduğu durumda ortaya çıkar. Anahtar kapanırsa o kısım kısa devre olur; anahtar açıksa devre kesiktir ve akım oluşmaz. $V = IR$ bağıntısında $R \to \infty$ iken gerilim ne olursa olsun akım sıfıra gider.

Özetle:

- Kısa devrede akım olabilir ama gerilim oluşmaz.
- Açık devrede gerilim olabilir ama akım oluşmaz.

### 5.3 Bir öğrenci sorusu: kısa devrede akım var mı?

**Soru:** Kısa devrede neden akım oluşmuyor?

**Cevap:** Kısa devrede akım oluşur; oluşmayan gerilimdir. Akımın bir gerilim oluşturabilmesi için rezistif etkisi olan bir elemandan geçmesi gerekir. Kısa devrede direnç sıfır olduğu için akım ne kadar büyük olursa olsun gerilim sıfırdır. Direncin sıfır olduğu bir devreye gerilim uygulanırsa teoride akım sonsuza gider; bu istenmeyen bir durumdur.

Hoca bunu bir tost makinesiyle anlattı. Tost makinesi yüksek güçle (yaklaşık 2000 W mertebesinde) çalışır; içindeki direnç, üzerinden geçen akımla ısınarak makineyi ısıtır. "Tost makinesi kısa devre yaptı, sigorta attı" denmesinin anlamı, makinenin içindeki direncin bozulup devrenin dirençsiz kalmasıdır. Direnç ortadan kalkınca akım birden çok büyür. Evdeki sigorta, içinde ince bir tel bulunan bir tüp gibidir; çok yüksek akım geçince bu tel kopar ve evi besleyen hat kesilir. Böylece sistem yüksek akımdan korunur.

### 5.4 Paralel kolu devre dışı bırakan kısa devre

Bir gerilim kaynağı ve bir $R$ direnci içeren bir devrede, dirence paralel bir kısa devre kolu eklendiğini düşünelim. Akım, direnç olmayan kolu seçer. Hoca bunu bir dikenli yol ile bir asfalt yol arasında seçim yapmaya benzetti: asfalttan çok daha kolay geçilir.

Bunun matematiksel nedeni şudur: paralel kolların gerilimi eşit olmak zorundadır. Kısa devre kolunda gerilim sıfır olduğu için direnç üzerinde de gerilim sıfır olmalıdır; bu da direnç üzerinden akım geçmemesi demektir. Yani kısa devre, kendisine paralel bağlı kolu devre dışı bırakır. Hoca paralel bağlı iki özdeş lambanın eşit parlaklıkta yanması örneğini de, paralel kollarda gerilimin eşit olmasıyla açıkladı.

## 6. İletkenlik

Direncin tersi **iletkenlik**tir (conductance), sembolü $G$ (ekrandan, 00:25:00):

$$G = R^{-1} = \frac{1}{R} = \frac{i}{v}$$

Bu bağıntı Ohm yasasından gelir: $v = iR \Rightarrow R = v/i \Rightarrow G = i/v$. İletkenliğin birimi siemens (S) ya da mho'dur; mho sembolü ohm sembolünün ters çevrilmiş hâlidir ($\mho$).

$R = \rho L/A$ bağıntısının tersi alınırsa

$$G = \frac{A\sigma}{L}$$

elde edilir. Burada $\sigma$ **iletkenlik katsayısı** (conductivity) olup özdirencin tersidir: $\sigma = 1/\rho$. Özdirenç ve iletkenlik katsayısı, direnç ve iletkenliğin hesabında kullanılan, malzemenin cinsine bağlı karakteristik parametrelerdir.

## 7. Dirençte Güç, Üreten ve Tüketen Elemanlar

### 7.1 Güç bağıntıları

Güç $P = V \cdot I$ idi. $V$ yerine $IR$ yazılırsa $P = I^2R$, $I$ yerine $V/R$ yazılırsa $P = V^2/R$ elde edilir. İletkenlik cinsinden ($R = 1/G$) aynı bağıntılar

$$P = V^2 G = \frac{I^2}{G}$$

biçimini alır. Böylece bir direncin üzerindeki güç, eldeki bilgiye göre bu formüllerden biriyle hesaplanabilir.

### 7.2 İşaret kuralı

Önceki derste söylendiği gibi, devrede üreteç olan kaynakların gücü negatif işaretlenir. Dirençler gibi tüketen elemanların gücü pozitif çıkar; pozitif güç, gücün harcandığı (dissipated) ya da soğurulduğu (absorbed) anlamına gelir.

Teoride aynı akımda direnç iki katına çıkarsa $P = I^2R$ gereği güç de iki katına çıkar. Pratikte direnç üzerine düşen güç ısıya dönüşür (ampulde ayrıca ışığa); güç harcanırken dışarıya ısı ve ışık gibi farklı biçimlerde yansır.

### 7.3 Kısa ve açık devrede güç

Kısa devrede gerilim, açık devrede akım sıfır olduğu için ikisinde de güç harcanmaz. Slayttaki ifadeler şöyledir (ekrandan, 00:30:00):

$$p_{sc} = v^2R = (0\,\text{V})^2(0\,\Omega) = 0\,\text{W}, \qquad p_{oc} = i^2/R = (0\,\text{A})^2/(\infty\,\Omega) = 0\,\text{W}$$

> **Ders sonrası not:** Slayttaki iki ifade boyutça hatalıdır; doğru biçimler $p_{sc} = i^2R = i^2 \cdot 0 = 0$ W ve $p_{oc} = v^2/R = v^2/\infty = 0$ W'tır. Sonuç (sıfır güç) değişmez.

## 8. Devre Terminolojisi: Düğüm, Yol, Döngü, Dal

Aradan sonra hoca devrelerde sıkça kullanılacak terimleri tanıttı. Slayttaki iki örnek devre (a) ve (b) aynı devrenin iki çizimidir (ekrandan, 00:50:00):

```text
(a)  Düğüm 1 (üst) ile düğüm 2 (alt) arasında:
       - yukarı yönlü bir akım kaynağı,
       - iki direnç (birbirine paralel),
       - seri iki direnç; aralarındaki nokta düğüm 3.
(b)  Aynı devre; düğüm 1 üstte uzun bir iletken çizgi olarak çizilmiş.
     Bu çizginin üzerindeki bütün noktalar yine düğüm 1'dir.
```

- **Düğüm (node):** İki ya da daha fazla elemanın ortak bağlantı noktası; örneğin düğüm 1, 2, 3. İki nokta arasında hiçbir devre elemanı yoksa bu noktalar aynı düğümdür, çünkü aralarında akımı ya da gerilimi değiştirecek bir eleman yoktur. Bu yüzden (b)'de üstteki iletkenin her noktası "1", alttaki her noktası "2" diye adlandırılabilir.
- **Yol (path):** Düğümlerin tekrar etmediği bir güzergah; örneğin $1\to3\to2$ ya da $1\to2\to3$. Yol hiçbir zaman başladığı düğüme geri dönmez.
- **Döngü / çevre (loop, mesh):** Başladığı düğümde biten yol; örneğin $3\to1\to2\to3$. $3\to2$ ve $3\to2\to1$ birer yoldur, ama $3\to2\to1\to3$ bir döngüdür. Döngüler $L_1, L_2, L_3$ diye adlandırılabilir; slaytta $1\to2\to1$ biçiminde, iki paralel direnç üzerinden kapanan döngüler de gösterildi.
- **Dal (branch):** Tek bir eleman ve iki ucundaki düğümlerden oluşan kısım; örneğin $1\to2$, $1\to3$, $3\to2$. Arada eleman olmayan bir iletken parçası dal değildir.

Devre elemanı denince düğümleri birbirinden ayıran her şey kastedilir: dirençler, akım ve gerilim kaynakları, ileride görülecek kondansatör ve bobin (diyot ve transistör de devre elemanıdır ama bu derste görülmez).

### 8.1 Soru-cevaplar

**Soru:** Döngüyü tekrar anlatabilir misiniz?

**Cevap:** Döngü, bitiş noktasının başlangıç noktasıyla aynı olduğu yoldur. Örneğin 3'ten başlanırsa $3\to2$ ve $3\to2\to1$ birer yoldur; $3\to2\to1\to3$ ise bir döngüdür. Benzer şekilde 1'den başlayıp 2'ye gidip tekrar 1'e dönülürse ($1\to2\to1$) bu da bir döngüdür.

**Soru:** Bir dalda birden fazla direnç olabilir mi?

**Cevap:** Hayır. İki direnç seri bağlanırsa aralarında yeni bir düğüm oluşur (örneğin Q). O zaman $B\to Q\to E$ bir yoldur; $BQ$ bir dal, $QE$ başka bir daldır. Buna karşılık bir düğüme birden fazla dal bağlanabilir; örneğin B düğümüne $BA$, $BE$, $BC$ dalları bağlıdır. İki düğüm arasına paralel ikinci bir direnç eklenirse o iki düğüm arasında iki ayrı dal olur.

**Soru:** İki nokta arası olduğu zaman dal mı oluyor?

**Cevap:** Evet, dal bir devre elemanının iki düğümü arasıdır. $B\to C$ bir daldır; $B\to C\to D$ ise bir yoldur.

## 9. Kirchhoff'un Akım Yasası (KCL)

KCL'deki C, "current" yani akım kelimesinden gelir. Hoca, KCL ile KVL'yi karıştırmamak için bu harfin akımı gösterdiğini akılda tutmayı önerdi.

KCL şunu söyler: **bir düğüme giren akımların toplamı, o düğümden çıkan akımların toplamına eşittir.** Hoca bunu terminoloji örneğindeki devrenin B düğümü üzerinde gösterdi (ekrandan, 01:05:00): düğüme bağlı üç kola $I_1$, $I_2$, $I_3$ akımları atandı; $I_1$ ve $I_3$ giren, $I_2$ çıkan kabul edildi ve

$$I_1 + I_3 = I_2$$

yazıldı. Akımların yönü başlangıçta keyfî seçilebilir. Örneğin hepsi çıkıyor kabul edilirse "çıkanların toplamı = girenlerin toplamı" kuralından çıkanların toplamı sıfıra eşit olur; aynı bilgi farklı biçimde yazılmış olur. Kısacası:

- Girenlerin toplamı = çıkanların toplamı,
- ya da düğümdeki akımların cebirsel toplamı sıfırdır.

Dört kollu bir düğümde $i_A$, $i_B$ giriyor, $i_C$, $i_D$ çıkıyorsa

$$i_A + i_B = i_C + i_D \quad\Longleftrightarrow\quad i_A + i_B - i_C - i_D = 0$$

olur ve bu denklem bilinmeyen akımı bulmak için kullanılır.

### 9.1 Negatif çıkan akımın anlamı

Denklem çözüldüğünde örneğin $i_D = -2$ A çıktıysa bu, $i_D$'nin gerçekte düğümden çıkan değil, düğüme giren bir akım olduğunu söyler. Akım yönü ters çizilip işaret değiştirilirse ($+2$ A, giren) denklem değişmez, çünkü eksi işareti yalnızca yönü belirtir.

## 10. Kirchhoff'un Gerilim Yasası (KVL)

KVL'deki V, "voltage" yani gerilim kelimesinden gelir. KVL enerjinin korunumuna dayanır (ekrandan, 01:10:00):

- Bir döngüdeki elemanlar üzerinde düşen gerilimlerin cebirsel toplamı sıfırdır.
- Bir yükü A noktasından B noktasına taşımak için gereken enerji, seçilen yoldan bağımsızdır.

$$\sum_{m=1}^{M} v_m = 0 \qquad (M:\ \text{döngüdeki dal sayısı}), \qquad \sum v_{\text{düşüm}} = \sum v_{\text{yükselme}}$$

Slayttaki örnekte üç eleman (1, 2, 3) bir döngü oluşturur: eleman 1 üzerinde $v_1$ (üst $+$), eleman 2 üzerinde $v_2$ (sol $+$, sağ $-$), eleman 3 üzerinde $v_3$ (alt $+$, üst $-$). Elemanların ne olduğunun (direnç, kondansatör vb.) önemi yoktur. Hoca önce $+$/$-$ işaretlerine bakarak $v_2 = v_3 + v_1$ yazdı, sonra bunu $v_1 + v_3 - v_2 = 0$ biçimine getirdi. Slaytta iki dolaşma yönü için

$$-v_1 + v_2 - v_3 = 0, \qquad v_1 - v_2 + v_3 = 0$$

yazılıdır. İkisi aynı denklemdir: döngüyü hangi yönde dolaştığınızın önemi yoktur.

### 10.1 Soru-cevap: negatif çıkan gerilim

**Soru:** $v_1 - v_2 + v_3 = 0$ denkleminde $v_2$ negatif çıkarsa ne olur?

**Cevap:** Örneğin $v_1 = 5$ V ve $v_3 = 2$ V ise $v_2 = 7$ V çıkar. Denklem başka biçimde düzenlenip $v_2 = -7$ V bulunursa bu, kutupların yanlış kabul edildiği anlamına gelir: o eleman (örneğin bir batarya) aslında $+/-$ değil $-/+$ yönünde bağlıdır. Değeri ters işaretle yazıldığında toplam yine sıfır olur.

**Soru:** Bu durumda kısa devre olmuş olabilir mi?

**Cevap:** Kısa devrede herhangi bir gerilim okunamaz; akım bir direnç üzerinde gerilim bırakmaz. Ayrıca kısa devre olan iki nokta zaten aynı düğüm olur.

## 11. KCL Örnekleri

### 11.1 Example-01: $R_3$ akımı

Devre (ekrandan, 01:15:00): Solda 10 V gerilim kaynağı (üst $+$), üst kolda $R_1$, ardından aşağı inen $R_2$ ve $R_3$ kolları, en sağda yukarı yönlü 5 A akım kaynağı. Gerilim kaynağının 3 A verdiği ve $R_2$'den aşağı 2 A geçtiği biliniyor; $R_3$'ten aşağı geçen $i$ akımı soruluyor.

Çözüm KCL ile adım adım:

- $R_1$'in sağındaki düğüm: giren 3 A, $R_2$'ye çıkan 2 A. Girenler = çıkanlar olduğundan sağa doğru $3 - 2 = 1$ A devam eder.
- $R_3$'ün üst düğümü: soldan 1 A, akım kaynağından 5 A giriyor; çıkan $i$. Bu yüzden $i = 1 + 5 = 6$ A.

Sınıfta da 6 A cevabı verildi.

**Soru:** Akım kaynağının 5 A'i gerilim kaynağı üzerinden hiç geçmiyor mu? Oraya ampermetre bağlasak 8 A mi görürüz?

**Cevap:** Hoca bu akımın alt tarafa (toprağa) gittiğini, gerilim kaynağı üzerinde bir etkisi olmadığını söyledi.

> **Ders sonrası not:** Alt düğümde KCL yazılırsa açıklama netleşir: alt düğüme $R_2$'den 2 A ve $R_3$'ten 6 A gelir, akım kaynağı bu düğümden 5 A çeker; kalan $2 + 6 - 5 = 3$ A gerilim kaynağına döner. Yani gerilim kaynağından soruda verildiği gibi 3 A geçer, 8 A geçmez.

### 11.2 Example-02: Tek düğüm

Düğüme $i_A$ ve $i_B$ giriyor; $i_C$, $i_D$, $i_E$ çıkıyor (ekrandan, 01:20:00). KCL:

$$i_A + i_B = i_C + i_D + i_E$$

- **a)** $i_A = 1$ A, $i_D = -2$ A, $i_C = 3$ A, $i_E = 4$ A verilmiş, $i_B$ soruluyor. $1 + i_B = 3 + (-2) + 4 = 5 \Rightarrow i_B = 4$ A. Sonuç pozitif olduğundan $i_B$'nin yönü kabul edildiği gibi (giren) kalır.
- **b)** $i_A = i_B = i_C = i_D = -1$ A, $i_E$ soruluyor. $-1 - 1 = -1 - 1 + i_E \Rightarrow i_E = 0$. Bütün negatif akımların yönü ters çevrilip $1$ A yazılsa da ($i_A$, $i_B$ çıkan; $i_C$, $i_D$ giren) sonuç değişmez.

**Soru:** $i_E$'nin sıfır çıkması ne demek?

**Cevap:** O koldan hiç akım geçmediği anlamına gelir.

### 11.3 Example-03: Gerilim kaynağından çıkan akım

Devre (ekrandan, 01:25:00): Ortadaki bir düğüme dört kol bağlı. Soldan $R_3$ üzerinden 1.9 mA, sağdan $R_1$ üzerinden 0.5 mA, alttan 3 V'luk $V_1$ kaynağından (üst ucu $+$) yukarı doğru $I$ giriyor; yukarıdaki $R_2$'den 3 mA çıkıyor. KCL:

$$1.9\,\text{mA} + 0.5\,\text{mA} + I = 3\,\text{mA} \Rightarrow I = 3 - 2.4 = 0.6\,\text{mA}$$

Akım kaynağın $+$ ucundan çıktığı için $V_1$ güç üretir (slaytta "V1 is generating power").

Hoca dirençlerin, akım her zaman $+$ uçlarından girdiği için asla üreteç olamayacağını, her zaman pozitif işaretli tüketici olacağını hatırlattı. Ardından $R_2$'nin akımı 3 mA yerine 2 mA olsaydı ne olacağını gösterdi:

$$2.4 + I = 2 \Rightarrow I = -0.4\,\text{mA}$$

Eksi işaret, akımın gerçekte aşağı doğru, yani kaynağa $+$ ucundan girerek aktığını söyler. Bu durumda gerilim kaynağı da bir direnç gibi güç tüketir (absorb eder).

**Soru:** Bir gerilim kaynağı güç tüketebilir mi?

**Cevap:** Evet. Devredeki diğer kaynaklar daha baskınsa kaynak tüketici konumuna geçer. En bilinen örnek telefonun şarj edilmesidir: şarj sırasında adaptör üreteçtir, telefonun bataryası ise tüketici durumuna geçip enerjiyi soğurur. Kaynağın üretici mi tüketici mi olduğunu akımın yönü belirler: akım $+$ uçtan giriyorsa tüketir.

**Soru:** Akımın büyüklüğünün bunda etkisi var mı?

**Cevap:** Gücün büyüklüğünde etkisi vardır ($P = VI$). Ama üretici/tüketici ayrımı yalnız yöne bağlıdır: akım $+$ uçtan giriyorsa, değeri ne kadar küçük olursa olsun kaynak tüketicidir. Örneğin $R_3$ akımı 1.9 mA'den 1.4 mA'e düşerse $1.4 + 0.5 + I = 2 \Rightarrow I = 0.1$ mA çıkar; akım yeniden $+$ uçtan çıktığı için kaynak tekrar üretici olur.

**Soru:** Tüketici durumundaki bir kaynak akım üretir mi?

**Cevap:** Üretir, ama diğer kaynaklar daha baskın olduğu için onun akımı bastırılmış olur. Bir kaynağın ne kadar akım üreteceği bağlı olduğu dirençlere (devrenin eşdeğer direncine) bağlıdır; bu soruda verilen bilgilerle bu hesaplanamaz. Tüketici durumundaki kaynak, direnç gibi enerji harcar.

### 11.4 Example-04: Yönler değişince

Aynı devrede $R_2$'nin akımı (3 mA) düğüme giriyor, $R_3$'ün akımı (1.9 mA) düğümden çıkıyor (ekrandan, 01:30:00):

$$3\,\text{mA} + 0.5\,\text{mA} + I = 1.9\,\text{mA} \Rightarrow I = -1.6\,\text{mA}$$

Eksi işaret, akımın gerçekte aşağı doğru 1.6 mA aktığını gösterir. Kontrol: girenler $3 + 0.5 = 3.5$ mA, çıkanlar $1.9 + 1.6 = 3.5$ mA. Akım $V_1$'e $+$ ucundan girdiği için kaynak güç soğurur (slaytta "absorb"). Diğer kaynaklar daha az akım verirse ve akımın yönü değişirse $V_1$ yeniden üretici olabilir.

### 11.5 Example-05: Dirençlerin gerilimi verilmişse

Bu örnekte akımlar yerine dirençlerin üzerindeki gerilimler ve kutupları verilmişti. Her direncin akımı Ohm yasasıyla bulunur (örneğin $4\,\text{V}/2\,\text{k}\Omega$). Kutuplar akımın yönünü de belirler: direnç tüketici olduğu için akım direncin $+$ ucundan girip $-$ ucundan çıkar. Hoca önce yanlışlıkla akımın direncin $+$ ucundan çıktığını söyledi, sonra bunu düzeltti: kaynaklarda akım $+$ uçtan çıkar, dirençlerde $-$ uçtan çıkar. Hesap sonunda bir akım negatif çıkarsa, o direncin üzerindeki gerilimin kutbunun ters verildiği sonucuna varılır.

<!-- BELİRSİZ: Example-05'in devre şeması karelerde yok; altyazıda "4 bölü 2K", "2 bölü 7K", "1.75 bölü 5" geçiyor, değerler ve kutuplar doğrulanamadı. -->

## 12. KVL Örnekleri

### 12.1 Example-06: İki tek döngülü devre

Her iki devrede $v_x$ ve $i_x$ isteniyor; $i_x$ saat yönünde tanımlı (ekrandan, 01:35:00).

**Sol devre:** Solda 5 V kaynak (üst $+$), üstte 7 V kaynak (sol $-$, sağ $+$), sağda 100 $\Omega$ direnç ($v_x$: üst $+$). Saat yönünde dolaşınca iki kaynakta da akım $-$ uçtan girip $+$ uçtan çıkar, yani ikisi de gerilim yükseltir; direnç ise gerilim düşürür:

$$-5 - 7 + v_x = 0 \Rightarrow v_x = 12\ \text{V}$$

Kaynakların ürettiği 12 V'un direnç üzerinde harcanması gerekir. Ohm yasasıyla

$$i_x = \frac{12}{100} = 0.12\ \text{A} = 120\ \text{mA}$$

(ekrandan, 01:40:00).

**Sağ devre:** Solda 3 V kaynak (üst $-$, alt $+$), üstte 1 V kaynak (sol $+$, sağ $-$), sağda 10 $\Omega$ direnç ($v_x$: üst $+$). Saat yönünde dolaşınca akım iki kaynağa da $+$ ucundan girer:

$$-3 - 1 - v_x = 0 \Rightarrow v_x = -4\ \text{V}$$

(ekrandan, 01:40:00). Eksi işaret, direncin gerçek kutbunun ters olduğunu (alt uç $+$) gösterir.

**Soru:** Az önce dirençlerin üretici olamayacağını söylediniz; burada kutup ters çıktı.

**Cevap:** Direnç üretici olamaz; değiştirilmesi gereken akımın yönüdür. Akım saat yönünün tersine akıyor kabul edilirse iki kaynak da üretici olur, toplam 4 V üretir ve bu 4 V direnç üzerinde tüketilir. Hesap olarak $i_x = v_x/10 = -4/10 = -0.4$ A $= -400$ mA bulunur; eksi işaret akımın kabul edilen yönün tersine aktığını söyler.

### 12.2 Example-07: Kara kutulu devre

Devre (ekrandan, 02:00:00):

```text
Üst kol (soldan sağa): 36 V kaynak (sol -, sağ +) | düğüm | 12 V direnç (+ -) |
                       14 V kara kutu (+ -) | a düğümü | v2 kara kutusu (- +) |
                       vs1 kaynağı (üst -, alt +) | R1 (vR1: üst +, alt -)
Dikey kollar: en solda 4 V direnç (üst -, alt +), 36 V kaynağın sağındaki
              düğümden aşağı R2 (vR2: üst +, alt -)
Alt kol: c ... b düğümleri; vx, a (+) ile b (-) arası gerilim.
```

**a) $v_{R2}$:** Sol döngüde saat yönünde bir akım tanımlanır. Akım 4 V'luk elemana $+$ ucundan girer ($+4$), 36 V kaynağa $-$ ucundan girer ($-36$), $R_2$'ye $+$ ucundan girer ($+v_{R2}$):

$$4 - 36 + v_{R2} = 0 \Rightarrow v_{R2} = 32\ \text{V}$$

Bu mantıklıdır: iki elemanın gerilimlerinin toplamı $R_2$'nin gerilimini vermelidir. Hoca KCL yerine KVL seçmesinin nedenini, soruda dirençlerin değerleri değil gerilimlerinin verilmiş olmasıyla açıkladı.

**b) $v_x$:** $v_x$ doğrudan a–b arasında sorulduğu için sağdaki elemanlar ($v_2$, $v_{s1}$, $v_{R1}$) hiç kullanılmaz. $R_2$, 12 V direnç, 14 V kara kutu ve $v_x$ üzerinden geçen döngüde aynı akım yönüyle akım $R_2$'ye $-$ ucundan girer:

$$-32 + 12 + 14 + v_x = 0 \Rightarrow v_x = 6\ \text{V}$$

Kara kutunun içinde ne olduğu önemli değildir; yalnızca kutbu ve gerilimi kullanılır.

### 12.3 Example-08: Benzer devre, farklı değerler

Devre (ekrandan, 02:05:00): En solda $-8$ V yazılı direnç (üst $-$, alt $+$), 12 V kaynak (sol $-$, sağ $+$), $R_2$ ($v_{R2}$), üst kolda $+7$ V$-$ direnç, $-9$ V$+$ kara kutu, a düğümü, $-v_2+$ kara kutu, 3 V kaynak (üst $-$, alt $+$), $R_1$ ($v_{R1}$: üst $+$). Sorular: a) $v_{R2}$, b) $v_{R1} = 1$ V iken $v_2$ (slayttaki $v_x$ elle $v_2$ yapılmış).

**a)** Sol döngüde akım en soldaki elemana $+$ ucundan girer; değeri zaten $-8$ V olarak verildiği için doğrudan $-8$ yazılır. 12 V kaynağa $-$ ucundan girer ($-12$), $R_2$'ye $+$ ucundan girer:

$$-8 - 12 + v_{R2} = 0 \Rightarrow v_{R2} = 20\ \text{V}$$

Hoca, işaretin iki yolla ele alınabileceğini de belirtti: kutbu tersine çizip değeri $+8$ almak ya da kutbu olduğu gibi bırakıp değeri $-8$ yazmak aynı sonucu verir.

**b)** Büyük döngüde $R_2$'ye bu kez $-$ ucundan girilir ($-20$), 7 V direnç $+7$, 9 V kara kutu ters ($-9$), $v_2$ ters ($-v_2$), 3 V kaynak ters ($-3$), $R_1$ doğru yönde ($+v_{R1}$):

$$-20 + 7 - 9 - v_2 - 3 + v_{R1} = 0, \quad v_{R1} = 1\ \text{V} \Rightarrow v_2 = -24\ \text{V}$$

Bu, $v_2$'nin gerçek kutbunun ters olduğunu ya da kutup aynı kalırsa değerinin $-24$ V olduğunu söyler.

Hoca, soru $v_x$'i (a–b arası) sorsaydı sağ taraftaki $v_2$, 3 V ve $v_{R1}$ terimlerinin hiç gerekmeyeceğini, yalnızca $-20 + 7 - 9 + v_x = 0$ döngüsünün kullanılacağını belirtti.

> **Ders sonrası not:** Hoca bu durumda sonucun 21 V olacağını söyledi; $-20 + 7 - 9 + v_x = 0$ denkleminden doğrusu $v_x = 22$ V'tur.

### 12.4 Example-09: Akım kaynağının gerilimi

Devre (ekrandan, 02:10:00):

```text
60 V kaynak (üst +) -> 8 ohm (üzerinden sağa 5 A, v8: sol +) -> düğüm
  düğümden aşağı: 10 ohm (v10: üst +, i10 aşağı)
  düğümden sağa: 4 ohm (i4 sağa, v4: sol +) -> düğüm
     bu düğümden aşağı: 2 ohm (i2 aşağı)
     en sağda: ix akım kaynağı (yukarı yönlü), üzerinde vx (üst +)
Alt kol ortak.
```

Hoca önce kavramsal soruyu sordu: akım kaynağının üzerindeki gerilim nasıl bulunur? Bir öğrenci soldan başlayıp döngülerde gerilimlerin toplamının sıfır olmasını kullanmayı önerdi. Hoca asıl noktanın şu olduğunu söyledi: akım kaynağı 2 $\Omega$'luk dirence doğrudan paraleldir ve paralel kolların gerilimleri eşittir. Paralel kollarda gerilim aynı kalır, değişen akımdır (örneğin 5 $\Omega$ ve 10 $\Omega$'luk paralel kollarda 5 $\Omega$'luk koldan iki kat akım geçer). Bu yüzden $v_x$, 2 $\Omega$'un gerilimidir.

Çözüm (slayttaki adımlar):

- 1\. döngü: $-60 + v_8 + v_{10} = 0$. $v_8 = 5 \cdot 8 = 40$ V olduğundan $v_{10} = 60 - 40 = 20$ V.
- 2\. döngü: $-v_{10} + v_4 + v_x = 0 \Rightarrow v_x = 20 - v_4$.
- Ortadaki düğümde KCL: $i_4 = 5 - i_{10} = 5 - \dfrac{20}{10} = 3$ A.
- $v_4 = 4 \cdot 3 = 12$ V, dolayısıyla $v_x = 20 - 12 = 8$ V.

Hoca ayrıca $i_x$'i de buldu: $v_x = 8$ V ve üst uç $+$ olduğundan 2 $\Omega$'dan yukarıdan aşağı $8/2 = 4$ A geçer. Soldan gelen 3 A yetmediği için akım kaynağı $4 - 3 = 1$ A vermelidir; yani $i_x = 1$ A.

### 12.5 Example-10: Paralel kolun gerilimi

Bu örnekte 5 V'luk bir kaynak (şemada alternatif akım sembolüyle çizilmiş, ama hoca bunu 5 V'luk bir gerilim kaynağı olarak düşünmeyi söyledi), $R_1$ ve 3 V gerilimli bir paralel kol vardı. Akım yönü tayin edilip büyük (kırmızı) döngüde KVL yazılınca $v_{R1} = 2$ V bulundu. Aynı sonuç küçük (yeşil) döngüden de çıktı, çünkü 3 V'luk eleman ilgili kola doğrudan paraleldi ve paralel kolların gerilimi aynıdır.

> **Hocanın vurgusu:** Paralel koldaki gerilim ancak iki kol birebir paralelse doğrudan kullanılabilir. Arada bir $R_3$ direnci olsaydı 3 V doğrudan alınamazdı; $3\,\text{V} + v_{R3}$ toplamı kullanılmalıydı. Bu ince nokta kaçırılmamalıdır.

<!-- BELİRSİZ: Example-10'un devre şeması karelerde yok; döngü denklemlerindeki işaretler altyazıdan tam çıkmıyor, yalnız sonuç (2 V) net. -->

### 12.6 Example-11: Seri dirençli paralel kol

Devre (ekrandan, 02:15:00):

```text
V1 = 11.5 V (sol, üst +) -> R1 (üzerinde +2.4 V-) -> düğüm
  düğümden aşağı: R2 = 4.7 k (VR2: üst +)
  düğümden sağa: R3 = 1.1 k -> I1 = 1 mA akım kaynağı (aşağı yönlü),
                 akım kaynağının üzerinde 8 V (üst +)
Alt kol ortak.
```

Soru: $R_2$ üzerindeki gerilim ve $R_2$'den geçen akım. Hoca, 8 V'un doğrudan $R_2$'ye aktarılamayacağını, çünkü arada $R_3$ olduğunu vurguladı ve öğrencilere birkaç dakika uğraşmalarını istedi.

- Sol (yeşil) döngü: $-11.5 + 2.4 + v_{R2} = 0 \Rightarrow v_{R2} = 9.1$ V.
- $i_{R2} = \dfrac{9.1\ \text{V}}{4.7\ \text{k}\Omega} \approx 1.94$ mA.
- Sağ döngü: $-9.1 + v_{R3} + 8 = 0 \Rightarrow v_{R3} = 1.1$ V, yani $R_3$ üzerinde soldan sağa $+/-$.
- $i_{R3} = \dfrac{1.1\ \text{V}}{1.1\ \text{k}\Omega} = 1$ mA; bu, akım kaynağının 1 mA'i ile aynıdır.

> **Ders sonrası not:** Hoca $R_3$ akımı ile akım kaynağının akımını toplayıp 2 mA, ana kol akımını da $1.94 + 2 = 3.94$ mA buldu. $R_3$ ile akım kaynağı seri bağlıdır ve aynı 1 mA akımı taşır; bu yüzden $R_1$'den geçen ana kol akımı $1.94 + 1 \approx 2.94$ mA'dir. (Bu değerler python ile kontrol edildi.)

## Örnek Sorular

**1. Devre terminolojisi alıştırması** (ekrandan, 01:00:00)

Devre: A–B arasında direnç, B–C arasında direnç; B, C ve F düğümlerinden aşağı birer direnç; A'dan aşağı gerilim kaynağı (üst $+$); F'den sağa açık uç G; alt hat ortak (şemada alt düğümler E ve D diye ayrı harflenmiş).

- a) Devre elemanlarını sayın.
- b) B'den C'ye, oradan D'ye gidilirse bir yol mu, döngü mü oluşur?
- c) E'den D'ye, C'ye, B'ye ve E'ye gidilirse bir yol mu, döngü mü oluşur?

> **Çözüm (derste verildi):** a) 5 direnç ve 1 kaynak, toplam 6 eleman. b) $B\to C\to D$ bir yoldur (başlangıca dönülmemiştir). c) Bu bir döngüdür. Hoca şemadaki iki hatayı da gösterdi: aralarında eleman olmadığı için alttaki E ve D aynı düğümdür (ikisi de D olmalıdır), üstteki C ve F de aynı düğümdür. Bu yüzden döngü aslında $D\to C\to B\to D$ döngüsüdür; $ED$ bir dal değildir.

**2. Example-01** (ekrandan, 01:15:00)

Devrede gerilim kaynağı 3 A veriyorsa $R_3$'ten geçen akımı bulun ($R_2$'den 2 A, sağdaki akım kaynağı 5 A).

> **Çözüm (derste verildi):** $R_1$ sonrası düğümde $3 - 2 = 1$ A sağa gider; $R_3$ düğümünde $i = 1 + 5 = 6$ A.

**3. Example-02** (ekrandan, 01:20:00)

Tek düğümde ($i_A$, $i_B$ giren; $i_C$, $i_D$, $i_E$ çıkan): a) $i_A = 1$ A, $i_D = -2$ A, $i_C = 3$ A, $i_E = 4$ A iken $i_B$; b) $i_A = i_B = i_C = i_D = -1$ A iken $i_E$.

> **Çözüm (derste verildi):** a) $1 + i_B = 3 - 2 + 4 \Rightarrow i_B = 4$ A. b) $-2 = -2 + i_E \Rightarrow i_E = 0$.

**4. Example-03 ve Example-04** (ekrandan, 01:25:00 ve 01:30:00)

Gerilim kaynağından çıkan $I$ akımını bulun: (03) düğüme 1.9 mA ve 0.5 mA giriyor, 3 mA çıkıyor; (04) 3 mA ve 0.5 mA giriyor, 1.9 mA çıkıyor. Kaynak güç üretiyor mu, tüketiyor mu?

> **Çözüm (derste verildi):** (03) $I = 3 - 2.4 = 0.6$ mA, kaynak üretir. (04) $3 + 0.5 + I = 1.9 \Rightarrow I = -1.6$ mA; akım kaynağa $+$ ucundan girer, kaynak güç soğurur.

**5. Example-06** (ekrandan, 01:35:00)

İki tek döngülü devrede $v_x$ ve $i_x$'i bulun: (sol) 5 V, 7 V, 100 $\Omega$; (sağ) 3 V, 1 V, 10 $\Omega$.

> **Çözüm (derste verildi):** Sol: $v_x = 12$ V, $i_x = 0.12$ A. Sağ: $-3 - 1 - v_x = 0 \Rightarrow v_x = -4$ V, $i_x = -0.4$ A.

**6. Example-07** (ekrandan, 02:00:00)

Kara kutulu devrede a) $v_{R2}$, b) $v_x$.

> **Çözüm (derste verildi):** a) $4 - 36 + v_{R2} = 0 \Rightarrow v_{R2} = 32$ V. b) $-32 + 12 + 14 + v_x = 0 \Rightarrow v_x = 6$ V.

**7. Example-08** (ekrandan, 02:05:00)

a) $v_{R2}$, b) $v_{R1} = 1$ V iken $v_2$.

> **Çözüm (derste verildi):** a) $-8 - 12 + v_{R2} = 0 \Rightarrow v_{R2} = 20$ V. b) $-20 + 7 - 9 - v_2 - 3 + 1 = 0 \Rightarrow v_2 = -24$ V. (Aynı devrede a–b gerilimi $v_x = 22$ V'tur; bkz. 12.3'teki ders sonrası not.)

**8. Example-09** (ekrandan, 02:10:00)

Akım kaynağının üzerindeki $v_x$ gerilimini bulun.

> **Çözüm (derste verildi):** $v_{10} = 20$ V, $i_4 = 3$ A, $v_4 = 12$ V, $v_x = 8$ V; ayrıca $i_x = 8/2 - 3 = 1$ A.

**9. Example-11** (ekrandan, 02:15:00)

$R_2$ üzerindeki gerilimi ve $R_2$'den geçen akımı bulun.

> **Çözüm (derste verildi):** $v_{R2} = 11.5 - 2.4 = 9.1$ V, $i_{R2} = 9.1/4.7\text{k} \approx 1.94$ mA. Ayrıca $v_{R3} = 1.1$ V ve $i_{R3} = 1$ mA; $R_1$ akımı $\approx 2.94$ mA (bkz. 12.6'daki ders sonrası not).

## Dersin Toparlaması

Bu derste Ohm yasası malzeme düzeyinde ele alındı: direncin malzemenin özdirencine, uzunluğuna ve kesit alanına bağlı olduğu ($R = \rho L/A$), iletkenliğin direncin tersi olduğu ($G = 1/R$) ve dirençteki gücün $I^2R$ ya da $V^2/R$ ile hesaplandığı görüldü. Kısa devrede gerilim, açık devrede akım sıfırdır ve ikisinde de güç harcanmaz. Akımın bir elemana $+$ ucundan girmesi elemanın güç tükettiğini, $+$ ucundan çıkması güç ürettiğini gösterir; bir gerilim kaynağı da diğer kaynaklar baskınsa tüketici olabilir.

Ardından düğüm, yol, döngü ve dal kavramları tanımlandı ve bu kavramlar üzerine Kirchhoff yasaları kuruldu: KCL bir düğüme giren ve çıkan akımların eşit olduğunu, KVL bir döngüdeki gerilimlerin cebirsel toplamının sıfır olduğunu söyler. Örneklerde akım yönlerinin ve kutupların keyfî kabul edilebileceği, sonucun negatif çıkmasının yalnızca gerçek yönün ters olduğunu gösterdiği vurgulandı. Hoca, bu iki yasanın ileride görülecek düğüm gerilimleri ve çevre akımları yöntemlerinin temeli olduğunu ve sonraki derste bu konulardan devam edileceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
