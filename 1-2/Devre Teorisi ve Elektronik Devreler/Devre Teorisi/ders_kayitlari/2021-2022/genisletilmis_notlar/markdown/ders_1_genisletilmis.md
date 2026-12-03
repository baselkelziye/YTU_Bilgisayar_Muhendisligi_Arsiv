# Ders 1 Genişletilmiş Notu: Ohm Yasası, Kirchhoff Yasaları, Tek Gözlü ve Tek Düğümlü Devreler, Seri-Paralel Bağlantı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Öz Direnç, Direnç ve Ohm Yasası
- 2. Kısa Devre ve Açık Devre
- 3. Ampermetre ve Voltmetrenin Devreye Bağlanması
- 4. İletkenlik ve Güç
- 5. Devre Terimleri: Düğüm, Yol, Döngü, Dal
- 6. Kirchhoff Akım Yasası
- 7. Kirchhoff Gerilim Yasası
- 8. KAY ve KGY Örnekleri
- 9. Tek Gözlü ve Tek Düğümlü Devreler
- 10. Enerji Korunumu ve Güç Dengesi
- 11. Tek Gözlü Devre Örnekleri (Bağımlı Kaynaklı)
- 12. Tek Düğüm Çiftli Devre Örnekleri
- 13. Seri ve Paralel Elemanlar
- 14. Kaynakların Birleştirilmesi
- 15. Seri ve Paralel Dirençlerin Eşdeğeri
- 16. Kaynak ve Direnç Birleştirmeli Örnekler
- Örnek Sorular
- Dersin Toparlaması

## 1. Öz Direnç, Direnç ve Ohm Yasası

Ders, bir önceki hafta başlanan Ohm yasasının üzerinden geçerek açıldı. Bu haftanın planı, Kirchhoff akım ve gerilim yasalarını görmek, ardından seri ve paralel bağlı elemanları incelemek ve gelecek haftaya gerilim bölücü ile akım bölücüyü bırakmaktı.

### 1.1 Öz direnç (resistivity)

Bir direnç elemanının direncini tanımlamak için önce **öz direnç** kavramı gerekir. Öz direnç $\rho$ (küçük rho) ile gösterilir ve iki şeye bağlıdır:

- **Malzeme:** Her malzemenin öz direnci farklıdır. Bakır, alüminyum ya da başka bir malzeme farklı öz direnç değerleri verir. Derste çeşitli malzemelerin öz direnç tablosu gösterildi; bu tablolarda öz direncin sıcaklıkla değişimini veren bir katsayı da yer alır.
- **Ortam sıcaklığı:** Hoca, sıcaklık arttıkça malzemedeki serbest elektron miktarının değiştiğini ve bunun öz direnci etkilediğini anlattı.

> **Ders sonrası not:** Hoca sıcaklık arttıkça serbest elektron miktarının arttığını ve öz direncin bu yolla etkilendiğini söyledi. Bu açıklama yarı iletkenler için geçerlidir; orada taşıyıcı sayısı artar ve öz direnç düşer. Metallerde ise serbest elektron sayısı hemen hemen sabittir; sıcaklıkla artan kafes titreşimleri elektronların hareketini zorlaştırır ve öz direnç artar.

### 1.2 Direncin geometriye bağlılığı

Öz direnç malzemeye özgü bir birim özelliktir. Aynı malzeme daha uzun ya da daha ince kullanılırsa direnci değişir (ekrandan, 00:15:00):

$$R = \rho \frac{L}{A}$$

Burada $L$ taşıyıcıların hareket ettiği uzunluk, $A$ serbest yüklerin geçtiği kesit alanıdır. Direnç öz dirençle ve uzunlukla doğru orantılı, kesit alanıyla ters orantılıdır. Kesit alanı küçük bir iletken daha büyük direnç gösterir.

> **Ders sonrası not:** Hoca öz direnci "santimetre başına direnç" diye tarif etti. Öz direncin birimi $\Omega\cdot\text{m}$'dir (bazı tablolarda $\Omega\cdot\text{cm}$). Yani öz direnç, birim uzunluk ve birim kesit alanlı bir parçanın direncidir; yalnız uzunluğa bölünmüş bir büyüklük değildir.

### 1.3 Ohm yasası ve birimler

Ohm yasasına göre bir elemanın uçları arasındaki gerilim düşümü, elemandan geçen akımla doğru orantılıdır ve doğrusal olarak değişir: $v = iR$. Direnç, belirli bir potansiyel farkında akıma gösterilen karşı koymadır.

Akım birim zamandaki net yük değişimidir. Yük coulomb, zaman saniye ile ölçülürse amper = coulomb/saniye olur. Volt da amper $\times$ ohm olarak elde edilir. Direncin birimi ohm'dur ve büyük omega ($\Omega$) ile gösterilir.

## 2. Kısa Devre ve Açık Devre

Direncin iki uç durumu vardır:

- **Kısa devre (short circuit):** Direnç sıfırdır. Ohm yasasından $v = i \cdot 0 = 0$; akım ne kadar büyük olursa olsun uçlar arasında gerilim oluşmaz. Bu, ideal telin tanımıdır. Tel, düğümler arasında bağlantı sağlayan ve üzerinde gerilim düşümü olmayan bir eleman gibi düşünülür.
- **Açık devre (open circuit):** Direnç sonsuzdur. Uçlar arasında bir $v$ gerilimi olsa bile $i = \lim_{R\to\infty} v/R = 0$ olur. Bu durum telin koptuğu duruma karşılık gelir.

## 3. Ampermetre ve Voltmetrenin Devreye Bağlanması

Ampermetre içinde A, voltmetre içinde V yazan bir daireyle gösterilir ve artı ucu işaretlenir (işaretlenmeyen uç eksidir). Hoca bunların bağlanışını tahtada bir devre üzerinde anlattı (tahtadan, 00:25:00).

### 3.1 Ampermetre

Ampermetre bir koldan geçen akımı ölçer. Akımın tamamının ampermetreden geçmesi için ampermetre ölçülen elemana **seri** bağlanır ve artı ucu akımın girdiği tarafa gelir. Ampermetre devrenin topolojisini değiştirmemeli, yani hiçbir teli koparmamalıdır. Bu yüzden ideal ampermetre **kısa devreye** eşdeğerdir.

### 3.2 Voltmetre

Voltmetre iki düğüm arasındaki gerilim farkını ölçer. Paralel elemanların gerilimleri eşit olduğu için voltmetre ölçülen elemana **paralel** bağlanır ve artı-eksi uçları elemanın gerilim tanımıyla uyumlu olur. Voltmetre de topolojiyi bozmamalı, yani elemanı bypass eden bir yol oluşturmamalıdır. Bu yüzden ideal voltmetre **açık devreye** eşdeğerdir.

### 3.3 Yanlış bağlantılar

**Ampermetre paralel bağlanırsa:** Ampermetre tel gibi davrandığı için direnci bypass eder. Akım en düşük dirençli yolu, yani ampermetreyi seçer ve direnç üzerinden akım geçmez. Devrede yalnız kaynağın ve tellerin çok küçük iç dirençleri kalır. Bu yüzden çok yüksek bir akım geçer; ideal durumda bu akım sonsuzdur. Ampermetrenin içindeki koruyucu sigorta atar. Aynı zamanda kaynak da kısa devre edilmiş olur; ideal olmayan bir kaynak bu durumda bozulabilir.

**Voltmetre seri bağlanırsa:** Voltmetre açık devre gibi davrandığı için devre kopar, akım akmaz ve voltmetre sıfır okur. Devreye zarar vermez ama ölçüm yapılamaz.

**Soru:** Ampermetre paralel bağlanınca bir şey ölçer mi? **Cevap:** Direncin üzerinden akım gitmez; bütün akım ampermetreden geçer ve yalnız kaynağın iç direnciyle sınırlı, çok yüksek bir değer olur. Sigorta atar.

## 4. İletkenlik ve Güç

### 4.1 İletkenlik

İletkenlik direncin tersidir: $G = 1/R$. Birimi siemens'tir; eski gösterimde ters çevrilmiş omega (mho) ile de yazılır. Öz direnç gibi bir de **öz iletkenlik** vardır: $\sigma = 1/\rho$. Buna göre

$$G = \frac{1}{\rho}\cdot\frac{A}{L} = \frac{\sigma A}{L}$$

İki ayrı tanımın sebebi ileride görülecek iki temel devre çözüm yöntemidir. Düğüm analizinde denklemler iletkenlik cinsinden, çevre analizinde direnç cinsinden yazıldığında daha pratik olur.

### 4.2 Güç

Güç, birim zamanda harcanan enerjidir. Bir önceki derste bu tanımdan $p = vi$ çıkarılmıştı: güç, elemandan geçen akım ile elemanın gerilim düşümünün çarpımıdır. Ohm yasası yerine konunca

$$p = vi = i^2 R = \frac{v^2}{R} = v^2 G = \frac{i^2}{G}$$

elde edilir. $\rho$, $\sigma$, $L$ ve $A$ pozitif olduğundan $R$ ve $G$ pozitiftir. Akım ya da gerilim negatif olabilir ama formülde kareleriyle yer aldıkları için **direncin gücü her zaman pozitiftir**. Pozitif güç, elemanın devreden enerji çektiği anlamına gelir. Direnç bu enerjiyi ısı olarak çevreye yayar. Hoca, çok düşük bir dirençten görece büyük akım geçirilirse direncin elle tutulamayacak kadar ısındığını hatırlattı.

Kısa devrede $v = 0$ olduğundan $p = v^2/R = 0$; açık devrede $i = 0$ olduğundan $p = i^2R = 0$. İdeal durumda bu iki eleman güç harcamaz.

## 5. Devre Terimleri: Düğüm, Yol, Döngü, Dal

Kirchhoff yasalarından önce birkaç tanım yapıldı (ekrandan, 00:35:00).

### 5.1 Düğüm (node)

Düğüm, iki ya da daha fazla elemanın ortak bağlantı noktasıdır. Burada fiziksel değil **topolojik** birleşme kastedilir. Bir telin üzerinde gerilim düşümü olmadığı için, bir telin başka bir elemanın sınırına kadar uzanan bütün noktaları tek düğümdür. Şekilde iki ayrı nokta gibi çizilmiş yerler aynı tel ile birleşiyorsa tek düğüm sayılır.

Slayttaki devrede (bir akım kaynağı, ortada iki direnç ve sağda seri iki direnç) üç düğüm vardır. Düğümlerden biri referans seçilir ve gerilimi sıfır kabul edilir. Örneğin 2 numaralı düğüm referans seçilirse yalnız 1 ve 3 numaralı düğümlerin gerilimleri bulunmalıdır. Düğüm 3 ile referans arasındaki fark bir elemanın gerilimini, düğüm 3 ile düğüm 1 arasındaki fark başka bir elemanın gerilimini, düğüm 1 ile referans arasındaki fark da kalan üç elemanın gerilimini verir. Böylece $n$ düğümlü bir devrede $n-1$ düğüm için denklem yazmak yeterli olur.

### 5.2 Yol, döngü ve dal

- **Yol (path):** Düğümler üzerinden, hiçbir düğüm tekrar edilmeden izlenen güzergâhtır (ör. $1\to3\to2$). Kapalı olmak zorunda değildir.
- **Döngü (loop):** Başladığı düğümde biten özel bir yoldur (ör. $3\to1\to2\to3$).
- **Dal (branch):** Tek bir eleman ve onun iki uç düğümünden oluşan yoldur (ör. $1\to2$).

Örnek devrede 1 numaralı düğümden başlayıp geri dönen farklı döngüler çizilebilir: ortadaki iki direnç arasındaki göz, kaynakla ilk direnç arasındaki göz, sağdaki göz ve bütün dış elemanları dolaşan büyük döngü. Ancak birbirinden bağımsız üç göz olduğu için yalnız üç döngü denklemi bağımsızdır; dördüncü döngü diğerlerinin doğrusal birleşimi olarak yazılabilir. Hoca bunun ayrıntısının gelecek haftalarda çevre ve düğüm analizinde görüleceğini söyledi.

Bu tanımlardan Kirchhoff yasaları için önemli olanlar düğüm ve döngüdür: akım yasası bir düğüme, gerilim yasası bir döngüye uygulanır.

## 6. Kirchhoff Akım Yasası

Kirchhoff akım yasası (KAY, KCL) yük korunumuna dayanır. Devreye yeni yük eklenemez, yük kaybolamaz. Bu yüzden bir düğüme giren net yük sıfırdır; bunu akım cinsinden yazınca bir düğüme giren ve çıkan akımların **cebirsel** toplamı sıfır olur. Giren akımlar artı, çıkanlar eksi işaretlenebilir. Eşdeğer ifade:

$$\sum i_{\text{giren}} = \sum i_{\text{çıkan}}$$

## 7. Kirchhoff Gerilim Yasası

Kirchhoff gerilim yasası (KGY, KVL) enerji korunumuna dayanır: bir döngü boyunca elemanlardaki gerilim düşümlerinin cebirsel toplamı sıfırdır (ekrandan, 00:45:00). Bir yükü A noktasından B noktasına taşımak için gereken enerji seçilen yoldan bağımsızdır.

Hoca bunu şöyle açıkladı: döngüde bir noktadan başlanıp elemanlar dolaşılır ve başlangıç telinin hemen gerisindeki noktada durulur. Bu iki nokta aynı tel üzerinde olduğu için aralarındaki gerilim farkı sıfırdır. Dolayısıyla aradaki elemanların yönlü gerilim toplamı da sıfır olmalıdır.

Döngü için bir yön seçilmelidir. Döngü yönü elemanın referans artı ucundan giriyorsa gerilim artı, eksi ucundan giriyorsa eksi yazılır. Slayttaki üç elemanlı döngüde saat yönünde dönülünce

$$-v_1 + v_2 - v_3 = 0$$

saat yönünün tersine dönülünce

$$v_1 - v_2 + v_3 = 0$$

elde edilir. İkinci denklem birincinin $-1$ ile çarpılmışıdır; döngü yönü sonucu değiştirmez, yalnız bütün terimleri karşı tarafa atar.

## 8. KAY ve KGY Örnekleri

### 8.1 Düğüm, yol ve döngü alıştırması

Slaytta A, B, C, D, E, F, G etiketli bir devre verildi (ekrandan, 00:40:00): A-B arasında bir direnç, B-C arasında bir direnç, A ile alt hat arasında bir gerilim kaynağı, B-E arasında, C-D arasında ve F ile alt hat arasında birer direnç. Sorular:

- a. Devre elemanı sayısı: bir gerilim kaynağı ve beş direnç, toplam altı eleman.
- b. B'den C'ye, C'den D'ye gidilince bir döngü oluşmaz; bu bir yoldur. Döngü olması için D'nin B'ye eleman üzerinden geçmeden bağlı olması gerekirdi.
- c. E'den D'ye, D'den C'ye, C'den B'ye ve tekrar E'ye gidilince başlangıç noktasına dönüldüğü için bu bir döngüdür.

### 8.2 Tek düğüme dönüşen iki nokta

Kaynağın devreye 3 A verdiği bir devrede $R_3$ akımı istendi. Şekilde iki ayrı nokta işaretliydi ama topolojik olarak bunlar tek düğümdür. Hoca iki yolu da gösterdi:

- Birinci nokta: giren 3 A, çıkan 2 A ve $I$. $3 = 2 + I$, $I = 1$ A.
- İkinci nokta: giren $I = 1$ A ve 5 A, çıkan $I_3$. $I_3 = 6$ A.
- Tek düğüm olarak: giren 3 A ve 5 A, çıkan 2 A ve $I_3$. $3 + 5 = 2 + I_3$, $I_3 = 6$ A.

İki yol da aynı sonucu verir. <!-- BELİRSİZ: bu örneğin şekli karelerde yok; değerler altyazıdan alındı. -->

### 8.3 Akım referans yönleri

Bir sonraki örnekte bir düğüme bağlı $i_A$, $i_B$, $i_C$, $i_D$, $i_E$ akımlarından dördü verilip beşincisi soruldu. Yöntem, yönlere dikkat ederek giren akımları çıkan akımlara eşitlemektir. Bir şıkta giren akımların toplamı çıkan akımların toplamına zaten eşit çıktığı için $i_E = 0$ bulundu; o kolda akım yoktur. <!-- BELİRSİZ: bu örneğin akım değerleri altyazıda bozuk ve karelerde yok. -->

### 8.4 Gerilim kaynağının akımı ve gücü

Bir düğüme dört kol bağlı (ekrandan, 00:50:00): soldan $R_3$ üzerinden 1.9 mA giriyor, sağdan $R_1$ üzerinden 0.5 mA giriyor, yukarıda $R_2$ üzerinden 3 mA çıkıyor, aşağıdan 3 V'luk $V_1$ kaynağından $I$ giriyor.

$$1.9 + 0.5 + I = 3 \quad\Rightarrow\quad I = 3 - (1.9 + 0.5) = 0.6\ \text{mA}$$

Akım kaynağın artı ucundan çıkıyor. Kaynağın soğurduğu güç $-3 \times 0.6 = -1.8$ mW'tır; kaynak devreye 1.8 mW güç verir.

Hoca ardından bir akımın yönü değiştirilmiş hâlini çözdü: giren 3 mA, 0.5 mA ve $I$, çıkan 1.9 mA. $I = 1.9 - 3.5 = -1.6$ mA. Akım negatif çıktığı için gerçekte kaynağın artı ucuna doğru akar. Gerilim 3 V ve akım bu yönde 1.6 mA olduğundan kaynak $3 \times 1.6 = 4.8$ mW **soğurur**. Hoca bunu, devrenin geri kalanının kaynağı şarj ediyor gibi düşünülebileceği diye yorumladı. <!-- BELİRSİZ: değiştirilmiş şekil karelerde yok; hangi akımların yön değiştirdiği altyazıdan tam çıkmıyor. -->

### 8.5 Ohm yasası ile KAY birlikte

Bu örnekte akımlar değil, dirençlerin gerilimleri verilmişti. Ohm yasası her koldaki akımı, KAY ise kaynağın akımını verir:

- $7\,\text{k}\Omega$ üzerinde 2 V: $I_1 = 2/7 = 0.286$ mA.
- $2\,\text{k}\Omega$ üzerinde 4 V (artı ucu üstte): $I_2 = 4/2 = 2$ mA, aşağı yönlü.
- $5\,\text{k}\Omega$ üzerinde 1.75 V: $I_3 = 1.75/5 = 0.35$ mA.

KAY: $I + I_3 + I_2 = I_1$, buradan $I = 0.286 - 0.35 - 2 \approx -2.06$ mA. Akım negatif çıktığı için kaynak bu örnekte de devreden güç çeker. <!-- BELİRSİZ: şekil karelerde yok. -->

### 8.6 Tek gözlü iki devre

İki tek gözlü devrede $v_x$ ve $i_x$ istendi (ekrandan, 00:55:00). Tek gözlü devrede başka göz olmadığı için her düğüme yalnız bir giriş ve bir çıkış bağlıdır; bütün elemanlardan aynı akım geçer.

**Sol devre:** 5 V kaynak (artı ucu üstte), üstte 7 V kaynak (soldan sağa $-$, $+$), sağda $100\,\Omega$ direnç (artı ucu üstte, $v_x$). Saat yönündeki döngü 5 V'un ve 7 V'un eksi ucundan, direncin artı ucundan girer:

$$-5 - 7 + v_x = 0 \;\Rightarrow\; v_x = 12\ \text{V}, \qquad i_x = \frac{12}{100} = 120\ \text{mA}$$

$v_x$, iki kaynağın seri toplamına paralel olduğu için doğrudan 12 V olarak da görülebilir.

> **Ders sonrası not:** Hoca hesap sırasında direnci 110 diye okudu; slaytta direnç $100\,\Omega$'dur ve sonuç $120$ mA'dir.

**Sağ devre:** 3 V kaynak (eksi ucu üstte), üstte 1 V kaynak (soldan sağa $+$, $-$), sağda $10\,\Omega$ direnç. Saat yönündeki döngü iki kaynağın da artı ucundan girer:

$$3 + 1 + v_x = 0 \;\Rightarrow\; v_x = -4\ \text{V}, \qquad i_x = \frac{-4}{10} = -400\ \text{mA}$$

### 8.7 İki gözlü devre

Devre (ekrandan, 01:00:00): solda 4 V'luk bir direnç (artı ucu altta), üstte 36 V kaynak (soldan sağa $-$, $+$), ortada $R_2$ ($v_{R2}$, artı ucu üstte). Sağ kolda üstte $+12\,\text{V}-$ gerilimli bir direnç, $+14\,\text{V}-$ gerilimli bir eleman, $a$ düğümü, $-v_2+$ gerilimli bir eleman, $v_{s1}$ kaynağı ve $R_1$. $v_x$, $a$ ile alt hattaki $b$ düğümü arasındaki gerilimdir.

a. Sol göz: direncin artı ucundan girilir ($+4$), kaynağın eksi ucundan girilir ($-36$), $R_2$'nin artı ucundan girilir:

$$4 - 36 + v_{R2} = 0 \;\Rightarrow\; v_{R2} = 32\ \text{V}$$

b. $R_2$'den başlayıp 12 V'luk direnç ve 14 V'luk elemandan geçen, sonra $a$'dan $b$'ye inen döngü:

$$-32 + 12 + 14 + v_x = 0 \;\Rightarrow\; v_x = 6\ \text{V}$$

> **Hocanın vurgusu:** Döngüyü kapatmak için devrenin geri kalan elemanlarından geçmek gerekmez. $a$ ile $b$ arasındaki gerilim farkı zaten $v_x$ olduğu için döngü $v_x$ üzerinden kapatılabilir.

**Soru:** $v_x$ nerenin gerilimi? **Cevap:** $a$ düğümü ile $b$ düğümü arasındaki gerilim farkıdır; $a$'dan $b$'ye inen bir yol çizilirse $v_x$ bu yolda kullanılır.

Aynı topolojide değerleri farklı ikinci bir soru da çözüldü. Önce $R_2$'nin gerilimi bulundu: 8 V'luk elemanın katkısı $-8$, kaynağın eksi ucundan girildiği için $-12$; $-8 - 12 + v_{R2} = 0$, $v_{R2} = 20$ V. Ardından $v_{R1} = 1$ V verilip $v_2$ istendi. Sağdaki döngüde $-20 + 7 - 9 - v_2 - 3 + 1 = 0$, buradan $v_2 = -24$ V. Hoca bir gerilimin işaretini iki eşdeğer biçimde yazabileceğimizi hatırlattı: bir elemanda "artıdan eksiye $-8$ V" demek ile "ters yönde $+8$ V" demek aynıdır. <!-- BELİRSİZ: ikinci sorunun şekli karelerde yok; terimler altyazıdan alındı. -->

### 8.8 KAY ve KGY birlikte

Devre (ekrandan, 01:05:00): solda 60 V kaynak, üstte 5 A akan $8\,\Omega$ ($v_8$), ortada $10\,\Omega$ ($v_{10}$, $i_{10}$ aşağı), üstte $i_4$ akan $4\,\Omega$ ($v_4$), sağda $2\,\Omega$ ($i_2$ aşağı) ve en sağda $i_x$ akım kaynağı ($v_x$, artı ucu üstte). $v_x$ isteniyor.

1. Sol döngü: $-60 + v_8 + v_{10} = 0$. Akım ve gerilim yönleri uyumlu olduğu için $v_8 = 5 \times 8 = 40$ V. Buradan $v_{10} = 20$ V.
2. Ohm yasası: $i_{10} = 20/10 = 2$ A.
3. Üst orta düğümde KAY: 5 A girer, 2 A aşağı ve $i_4$ sağa çıkar. $i_4 = 5 - 2 = 3$ A.
4. $v_4 = 4 \times 3 = 12$ V.
5. Ortadaki döngü $10\,\Omega$'un eksi ucundan girer, $4\,\Omega$'un ve $v_x$'in artı ucundan girer: $-v_{10} + v_4 + v_x = 0$, $v_x = 20 - 12 = 8$ V.

Hoca döngü yönünün isteğe bağlı olduğunu tekrarladı. Döngü tek bir gözü kapsayabileceği gibi birden fazla gözü de kapsayabilir. Akım kaynağı içeren bir yolun döngüye alınmamasına dikkat edilir; bunun ayrıntısı düğüm ve çevre analizinde görülecek.

**Soru:** Bu devreyi çözmek için kaç düğüm denklemi gerekir? **Cevap:** Çevre analizi açısından üç bağımsız göz vardır, üç denklem gerekir. Düğüm açısından da dört düğüm vardır (alttaki iki nokta tek düğümdür); biri referans seçilince üç düğüm kalır ve yine üç bağımsız denklem yazılır.

Bu bölümün geri kalan örnekleri çözülen örneklerin benzeri olduğu için derste çözülmedi.

## 9. Tek Gözlü ve Tek Düğümlü Devreler

Aradan sonra ikinci grubun öğrencileri de derse katıldığı için hoca ilk bölümü kısaca özetledi. Ardından yeni sunuma geçildi.

### 9.1 Tanımlar

- **Tek gözlü devre (single loop circuit):** Kaynaklar ve dirençlerin tek bir göz oluşturduğu devre.
- **Tek düğüm çiftli devre (single node pair circuit):** Bütün elemanların aynı iki düğüm arasına bağlandığı devre. Üstteki bütün köşeler tek düğüm, alttaki bütün köşeler tek düğümdür. Alt düğüm referans seçilince bilinmeyen gerilimi olan tek bir düğüm kalır.

Her iki yapıda da doğrusal bağımsız tek bir denklem yazılabilir ve devre o denklemle çözülür. Çözümü kolaylaştıran kısıtlar şunlardır:

- Tek gözlü devrede **bütün elemanlardan aynı akım** geçer.
- Tek düğüm çiftli devrede bütün elemanlar paralel olduğu için **bütün elemanların gerilimi aynıdır**.

### 9.2 Tek gözlü devrenin analizi

İki kaynaklı ($v_{s1}$, $v_{s2}$) ve iki dirençli ($R_1$, $R_2$) bir tek gözlü devrede seçilen döngü yönü için

$$-v_{s1} + v_{R1} + v_{s2} + v_{R2} = 0$$

yazılır. Bağımsız gerilim kaynaklarının gerilimleri kendilerinden bellidir. Bütün elemanlardan aynı $i$ akımı geçtiği için, akım her direncin artı ucundan girecek biçimde tanımlanırsa $v_{R1} = iR_1$ ve $v_{R2} = iR_2$ olur. Tek bilinmeyen $i$'dir:

$$i = \frac{v_{s1} - v_{s2}}{R_1 + R_2}$$

Akım bulunduktan sonra direnç gerilimleri ve bütün güçler hesaplanır. Bu sonuç ileride seri dirençlerin eşdeğerinin toplamları olduğu biçiminde genelleştirilir.

> **Ders sonrası not:** Hoca burada kaynaklar için "bağımlı gerilim kaynakları" dedi; bağlamdan kastın bağımsız gerilim kaynakları olduğu anlaşılıyor.

Hoca akımın işaretine göre yorumu da ekledi: akım pozitif çıkarsa $v_{s2}$ şarj ediliyor gibi, negatif çıkarsa $v_{s1}$ şarj ediliyor gibi düşünülür.

## 10. Enerji Korunumu ve Güç Dengesi

Bir devrede enerji veren ve enerji harcayan elemanlar bir aradadır. Bu yüzden bütün elemanların soğurduğu güçlerin toplamı sıfırdır; eşdeğer olarak soğurulan güç toplamı, sağlanan güç toplamına eşittir (ekrandan, 01:45:00):

$$\sum_{\text{tüm elemanlar}} p_{\text{soğurulan}} = 0, \qquad \sum p_{\text{soğurulan}} = \sum p_{\text{sağlanan}}$$

Bu ilke iki tür soruda kullanılır. Ya akım ve gerilim değerlerinden güçler hesaplanır ve toplamın sıfır olduğu doğrulanır, ya da güçleri verilen elemanlardan değeri bilinmeyen tek elemanın gücü bulunur. Güç $p = vi$ olduğu için oradan elemanın akımına ya da gerilimine de geçilebilir.

### 10.1 Üç gözlü devrede güç dengesi

Slayttaki devrede (ekrandan, 01:45:00) beş elemanın akım ve gerilimleri verilmişti:

| Eleman | Akım | Gerilim | Soğurulan güç |
|---|---|---|---|
| Sol eleman | 7 A, eksi ucundan girer | 8 V | $-56$ W |
| İkinci eleman | 2 A, artı ucundan girer | 8 V | $16$ W |
| Üst eleman | 5 A | $-12$ V | $-60$ W |
| Dördüncü eleman | 8 A, artı ucundan girer | 20 V | $160$ W |
| Bağımlı kaynak ($0.25v_x$) | 3 A, eksi ucundan girer | 20 V | $-60$ W |

$$\sum p = -56 + 16 - 60 + 160 - 60 = -176 + 176 = 0$$

> **Hocanın vurgusu:** Bu değerler rastgele değildir; devre çözülüp bulunmuş akım ve gerilimlerdir. Örneğin sol üst düğüme 7 A girer, 2 A aşağı ve 5 A sağa çıkar. Rastgele değerler verilseydi güç toplamı sıfır çıkmazdı.

## 11. Tek Gözlü Devre Örnekleri (Bağımlı Kaynaklı)

### 11.1 Gerilim kontrollü gerilim kaynaklı devre

Devre (ekrandan, 01:50:00): solda 120 V kaynak (artı ucu üstte), üstte $30\,\Omega$ ($v_{30}$, artı ucu solda), üstte $2v_A$ değerli bağımlı gerilim kaynağı (artı ucu solda), sağda $15\,\Omega$ ($v_A$, artı ucu **altta**). Akım $i$ saat yönündedir. Her elemanın soğurduğu güç isteniyor.

Saat yönündeki KGY: kaynağın eksi ucundan girilir, $30\,\Omega$'un ve bağımlı kaynağın artı ucundan girilir, $15\,\Omega$'un eksi ucundan girilir:

$$-120 + v_{30} + 2v_A - v_A = 0$$

Ohm yasası: $v_{30} = 30i$. $15\,\Omega$'da akım gerilimin eksi ucundan girdiği için $v_A = -15i$. Yerine konunca

$$-120 + 30i - 30i + 15i = 0 \;\Rightarrow\; 15i = 120 \;\Rightarrow\; i = 8\ \text{A}$$

> **Hocanın vurgusu:** $v_A$ yazılırken akım yönü gerilim referans yönüyle uyumlu olmadığı için eksi işareti konmalıdır. Bağımlı kaynak da olsa döngü artı ucundan girdiği için $+2v_A$ yazılır. Bu iki noktaya dikkat edilmelidir.

Güçler (ekrandan, 01:50:00):

- 120 V kaynak: akım eksi ucundan girer, $p = (120)(-8) = -960$ W. Kaynak güç verir.
- $30\,\Omega$: $p = 8^2 \times 30 = 1920$ W. ($v_{30} = 240$ V.)
- Bağımlı kaynak: $v_A = -15 \times 8 = -120$ V, kaynak gerilimi $2v_A = -240$ V. $p = (2v_A)(8) = 2(-15 \cdot 8)(8) = -1920$ W.
- $15\,\Omega$: $p = 8^2 \times 15 = 960$ W.

Toplam: $-960 + 1920 - 1920 + 960 = 0$.

Derste hoca bağımlı kaynağın gücünü önce işaretsiz $+1920$ W, $15\,\Omega$'un gücünü de $v \cdot i$'den $-960$ W bulunca güç toplamı tutmadı. Bir öğrencinin uyarısıyla hesaba geri dönüldü. Çözüm, $15\,\Omega$ için $i^2R$ kullanmaktır: dirençte güç her zaman pozitiftir, $960$ W. Bağımlı kaynakta da $v_A$'nın tanımlı yöndeki değeri $-120$ V olduğundan kaynak gerilimi $-240$ V, gücü $-1920$ W olur.

> **Hocanın vurgusu:** Bir direnç için $i^2R$ ile ve $v \cdot i$ ile bulunan güçler aynı çıkmalıdır. İşaret bu yolla doğrulanmalıdır; pasif bir elemanın gücü negatif çıkıyorsa yönlerde hata vardır.

### 11.2 Gerilim kontrollü ikinci devre

Devre (ekrandan, 02:00:00): solda $30\,\Omega$ ($v_x$, artı ucu üstte), üstte 12 V kaynak (soldan sağa $-$, $+$), sağda $8\,\Omega$ ve $7\,\Omega$ seri, ardından $4v_x$ değerli bağımlı gerilim kaynağı (artı ucu üstte). Akım $i$, $30\,\Omega$'da yukarı yönlüdür. Beş elemanın soğurduğu güç isteniyor.

Döngü $v_x$'in eksi ucundan, 12 V'un eksi ucundan girer, iki direnç akım yönüyle uyumludur, bağımlı kaynağın artı ucundan girilir:

$$-v_x - 12 + (8 + 7)i + 4v_x = 0$$

$30\,\Omega$'da akım gerilimin eksi ucundan girer: $v_x/30 = -i$, yani $i = -v_x/30$. Yerine konunca

$$-v_x - 12 - \frac{15}{30}v_x + 4v_x = 0 \;\Rightarrow\; \left(3 - \tfrac{1}{2}\right)v_x = 12 \;\Rightarrow\; v_x = \frac{24}{5}\ \text{V}$$

$$i = -\frac{24/5}{30} = -\frac{4}{25}\ \text{A}$$

Akım negatif çıktığı için gerçek yönü tanımlananın tersidir. Güçler (ekrandan, 02:00:00):

- $30\,\Omega$: $p = \left(\tfrac{24}{5}\right)^2 \cdot \tfrac{1}{30} = 768$ mW. Slaytta $v^2/R$ kullanılmıştır; $i^2R = \left(\tfrac{4}{25}\right)^2 \cdot 30$ aynı sonucu verir.
- 12 V kaynak: akım tanımlı yönde eksi ucundan girer ama akım negatiftir; gerçekte artı ucundan girer. $p = +\tfrac{4}{25} \times 12 = 1.92$ W. Kaynak güç soğurur.
- $8\,\Omega$: $p = \left(\tfrac{4}{25}\right)^2 \times 8 = 204.8$ mW.
- $7\,\Omega$: $p = \left(\tfrac{4}{25}\right)^2 \times 7 = 179.2$ mW.
- Bağımlı kaynak: akım artı ucundan girer, $p = i \cdot 4v_x = -\tfrac{4}{25} \times 4 \times \tfrac{24}{5} = -3.072$ W.

Kontrol: $768 + 1920 + 204.8 + 179.2 - 3072 = 0$ mW. Devreye güç veren tek eleman bağımlı kaynaktır; diğer hepsi güç harcar.

> **Hocanın vurgusu:** Kafa karıştıran nokta, referans akım yönü seçildikten sonra akımın negatif çıkmasıdır. Her elemanda akım yönü ile gerilim referans yönü karşılaştırılarak gücün işareti belirlenmelidir.

**Soru:** Slayttaki $30\,\Omega$ gücü neden $1/30$ ile çarpılmış? **Cevap:** Slaytta $v^2/R$ kullanılmıştır. $i^2R$ ile de hesaplanabilir; ikisi birbirine dönüşür.

## 12. Tek Düğüm Çiftli Devre Örnekleri

Tek düğüm çiftli bir devrede her göz için KGY yazılırsa her seferinde iki komşu elemanın geriliminin eşit olduğu bulunur. Sonuçta paralel bağlı bütün elemanların gerilimi aynıdır. Hesap şöyle yapılır: her koldaki akım Ohm yasasıyla ortak $v$ cinsinden yazılır, düğüme giren ve çıkan akımlar eşitlenir.

### 12.1 İki bağımsız akım kaynaklı devre

Devre (ekrandan, 02:10:00): 120 A kaynak (yukarı), $R_1 = 1/30\,\Omega$ ($i_1$ aşağı), 30 A kaynak (aşağı), $R_2 = 1/15\,\Omega$ ($i_2$ aşağı). Ortak gerilim $v$, artı ucu üstte.

Üst düğümde KAY:

$$-120 + i_1 + 30 + i_2 = 0, \qquad i_1 = \frac{v}{1/30} = 30v, \quad i_2 = \frac{v}{1/15} = 15v$$

$$-120 + 30v + 30 + 15v = 0 \;\Rightarrow\; v = 2\ \text{V}$$

$i_1 = 60$ A, $i_2 = 30$ A. Güçler:

- $R_1$: $p = v^2/R = 4 \times 30 = 120$ W.
- $R_2$: $p = 4 \times 15 = 60$ W.
- 120 A kaynak: akım gerilimin eksi ucundan girer, $p = 120 \times (-2) = -240$ W. Güç verir.
- 30 A kaynak: akım gerilimin artı ucundan girer, $p = 30 \times 2 = 60$ W. Güç soğurur.

Toplam $120 + 60 - 240 + 60 = 0$. Hoca 30 A kaynağın işaretini önce yanlış söyleyip düzeltti: bütün gerilim referansları üstte artı olduğundan ve bu kaynağın akımı aşağı, yani artı uçtan eksi uca aktığından gücü pozitiftir.

### 12.2 Akım kontrollü akım kaynaklı devre

Devre (ekrandan, 02:15:00): $6\,\text{k}\Omega$ ($i_6$ aşağı), $2i_x$ değerli bağımlı akım kaynağı (yukarı), 24 mA kaynak (yukarı), $2\,\text{k}\Omega$. $i_x$, $2\,\text{k}\Omega$ kolundan üst düğüme doğru (sağdan sola) akar. Ortak gerilim $v$, artı ucu üstte. $v$ ve bağımsız akım kaynağının soğurduğu güç isteniyor.

Düğümden yalnız $i_6$ çıkar; $2i_x$, 24 mA ve $i_x$ girer:

$$i_6 - 2i_x - 0.024 - i_x = 0$$

$i_6 = v/6000$. $i_x$ ise $2\,\text{k}\Omega$'a gerilimin eksi ucundan girdiği için $i_x = -v/2000$. Yerine konunca

$$\frac{v}{6000} - 2\left(\frac{-v}{2000}\right) - 0.024 - \left(\frac{-v}{2000}\right) = 0 \;\Rightarrow\; v = (600)(0.024) = 14.4\ \text{V}$$

24 mA'lik kaynakta akım gerilimin eksi ucundan girer:

$$p_{24} = -14.4 \times 0.024 = -0.3456\ \text{W} = -345.6\ \text{mW}$$

Yani kaynak devreye 345.6 mW verir.

> **Hocanın vurgusu:** Gerilim yukarıdan aşağıya artı-eksi tanımlanınca $2\,\text{k}\Omega$'daki $i_x$ negatif yönlü çıkar. Bağımlı kaynağın akımı da buna göre hesaplanmalıdır.

### 12.3 Gerilim kontrollü akım kaynaklı devre

Devre (ekrandan, 02:20:00): 5.6 A kaynak (yukarı), $18\,\Omega$ ($i_A$ aşağı), $0.1v_x$ değerli bağımlı akım kaynağı (yukarı; $i_B$ aşağı tanımlı), $9\,\Omega$ ($i_C$ aşağı), 2 A kaynak (aşağı). Ortak gerilim $v_x$, artı ucu üstte. $i_A$, $i_B$, $i_C$ isteniyor.

KAY: $5.6 - i_A - i_B - i_C - 2 = 0$. Kollar:

- $i_A = v_x/18$.
- $i_B$'nin referans yönü bağımlı kaynağın yönüne zıttır: $i_B = -0.1v_x$.
- $i_C = v_x/9$.

$$5.6 - \frac{v_x}{18} + 0.1v_x - \frac{v_x}{9} - 2 = 0 \;\Rightarrow\; v_x = 54\ \text{V}$$

$i_A = 54/18 = 3$ A, $i_B = -0.1 \times 54 = -5.4$ A, $i_C = 54/9 = 6$ A. Kontrol: $i_A + i_B + i_C + 2 = 3 - 5.4 + 6 + 2 = 5.6$.

**Soru:** Paralel kollarda gerilim eşitse bağımlı kaynağın değeri neden $v_x$ değil de $0.1v_x$? **Cevap:** $0.1v_x$ kaynağın verdiği **akımdır**; kaynak bir akım kaynağıdır. Gerilim kaynağı olsaydı böyle bir tanım yapılamazdı, ama akım kaynağının akımı kolun geriliminden farklı bir büyüklüktür.

**Soru:** Bu devrede kaç düğüm vardır? **Cevap:** Üstteki ve alttaki olmak üzere iki düğüm vardır. Biri referans seçildiği için alt düğümün gerilimi sıfırdır ve devreyi çözmek için tek bir denklem yeterlidir.

Arada bir öğrenci laboratuvar için alınacak dirençlerin güç değerini sordu. Hoca, direncin watt değeri ne kadar yüksekse o kadar yüksek akıma dayanabileceğini, yüksek watt değerli olanın alınabileceğini söyledi.

## 13. Seri ve Paralel Elemanlar

### 13.1 Seri bağlantı

İki eleman, **tek bir ortak düğüm paylaşıyor ve bu düğümü başka hiçbir eleman paylaşmıyorsa** seridir. Bu düğüme giren akım çıkan akıma eşit olacağı için seri elemanlardan aynı akım geçer.

Örneğin 60 V kaynak ile $8\,\Omega$ arasındaki düğümü yalnız bu ikisi paylaşıyorsa ikisi seridir. $8\,\Omega$ ile $4\,\Omega$'un ortak düğümüne üçüncü bir eleman da bağlıysa bunlar seri değildir.

Serilik bir eleman grubu için de tanımlanabilir. Bir $2\,\Omega$ direnç ile bir $i_x$ akım kaynağı bir şekilde birleştirilip tek bir "kara kutu" gibi düşünülürse, $4\,\Omega$ direnç bu gruba seridir. Bu birleştirmenin nasıl yapılacağı ileride kaynak dönüşümlerinde görülecek.

Slayttaki devrede (ekrandan, 02:35:00):

- $R_3$, 36 V kaynağa seridir.
- $R_4$, 14 V'luk eleman, $v_2$ elemanı, $v_{s1}$ kaynağı ve $R_1$ seridir. Her biri bir sonrakiyle yalnız ikisinin paylaştığı bir düğüme sahiptir ve serilik **geçişkendir**: $R_4$, $v_2$ elemanına da seridir.
- $R_2$ hiçbir elemana seri değildir. $R_2$'nin üst düğümünü kaynak ve $R_4$ de, alt düğümünü $R_3$ ve $R_1$ de paylaşır.

### 13.2 Paralel bağlantı

İki eleman **iki ortak düğümü** paylaşıyorsa paraleldir. Paralel elemanların uçları arasındaki gerilim aynıdır. Paralellik de geçişkendir: A elemanı B'ye, B elemanı C'ye paralelse A da C'ye paraleldir.

Örneğin bir $2\,\Omega$ direncin A ve B uçlarını $i_x$ akım kaynağı da paylaşıyorsa ikisi paraleldir. Bir $10\,\Omega$ direncin iki ucunu, $8\,\Omega$ ile 60 V kaynaktan oluşan seri grup da paylaşıyorsa bu grup $10\,\Omega$'a paraleldir. Bir $4\,\Omega$ direncin iki ucunu birlikte paylaşan başka bir eleman yoksa ona paralel eleman yoktur.

Gösterimde paralellik iki dikey çizgiyle ($\parallel$), serilik yatay çizgiyle ($-$) yazılır.

### 13.3 Örnek: eleman ve grup tanıma

Devre (ekrandan, 02:40:00): solda 120 mA kaynak, ardından $125\,\Omega$ ve $50\,\Omega$ (hepsi A ve B düğümleri arasında), üstte $2\,\Omega$, sonra D düğümünden E'ye $240\,\Omega$, üstte $40\,\Omega$ ve C düğümünden alta $20\,\Omega$.

- 120 mA kaynak, $125\,\Omega$ ve $50\,\Omega$ aynı A ve B düğümlerine bağlıdır; üçü paraleldir.
- $40\,\Omega$ ve $20\,\Omega$ yalnız ikisinin paylaştığı C düğümüne sahiptir; seridir.
- $(40\,\Omega - 20\,\Omega)$ grubu ile $240\,\Omega$ aynı D ve E düğümlerini paylaşır: $240\,\Omega \parallel (40\,\Omega - 20\,\Omega)$.
- Bu grup $2\,\Omega$'a seridir.
- Bütün bu grup yine A ve B'ye bağlı olduğundan $50\,\Omega$'a, $125\,\Omega$'a ve 120 mA kaynağa paraleldir.

Hoca bu tanımlardan devre şemasının da yeniden çizilebileceğini ekledi.

### 13.4 Örnek: akım taşımayan direnç

Bir sonraki örnekte düğümler A, B, C, D diye adlandırıldı. Bir kısa devre elemanı iki noktayı aynı düğüm (B) yaptığı için bir $2\,\Omega$ direncin iki ucu aynı düğüme bağlı kaldı. Uçları arasında gerilim farkı olmadığından bu dirençten akım akmaz; devreden çıkarılmış gibi düşünülebilir. Kalan elemanlar için: $5\,\Omega$ direnç 5 A kaynağa seridir; bu grup B-C düğümlerini paylaşan bir $4\,\Omega$'a ve başka bir $4\,\Omega$'a paraleldir; $1.5\,\Omega$ ile 2 A kaynak yalnız bir düğümü paylaştığı için seridir ve bu seri grup devrenin geri kalanına paraleldir. <!-- BELİRSİZ: bu örneğin şekli karelerde yok; bağlantılar altyazıdan alındı. -->

### 13.5 Örnek: düğüm adlandırarak tanıma

Devre (ekrandan, 02:45:00): 1 A kaynak, $3\,\Omega$ ve $5\,\Omega$ üst A ile alt B arasında. Sağ kolda üstte paralel $3\,\Omega$ ve $9\,\Omega$, E düğümü, $3\,\Omega$, D düğümü, $5\,\Omega$, C düğümü, altta paralel $3\,\Omega$ ve $6\,\Omega$.

Aynı tel üzerindeki bütün noktalar aynı harfle adlandırılınca seri-paralel ilişkisi doğrudan görülür:

$$1\,\text{A} \parallel 3\,\Omega \parallel 5\,\Omega \parallel \big[(3\,\Omega \parallel 9\,\Omega) - 3\,\Omega - 5\,\Omega - (3\,\Omega \parallel 6\,\Omega)\big]$$

## 14. Kaynakların Birleştirilmesi

### 14.1 Seri gerilim kaynakları

Topolojik olarak seri bağlı gerilim kaynakları tek bir kaynakla değiştirilebilir. Birleştirme, seçilen döngü yönüne göre **cebirsel** toplamdır: döngü yönü artı ucundan giren kaynaklar bir işaretle, eksi ucundan girenler ters işaretle toplanır. Toplam gerilim değişmemelidir.

Hoca günlük hayattan bir örnek verdi: kumandalarda piller bir yukarı bir aşağı bakacak biçimde yerleştirilir. Bu aslında pillerin seri bağlanmasıdır. Her biri 1.5 V'luk dört AA pil toplam 6 V'luk bir seri kaynak oluşturur.

Dört kaynaklı bir seri devrede birleştirme şartı, devredeki akımın yönünün ve büyüklüğünün değişmemesidir. Saat yönündeki döngüye göre kaynakların katkıları toplanınca toplam $-16$ V çıktı. Birleşik kaynak, döngü yönü eksi ucundan girecek biçimde yerleştirilir. Birleşik kaynak sol kolda kalırsa artı ucu yukarıda, sağ kola taşınırsa artı ucu aşağıda olur; iki durumda da döngü yönü kaynağın eksi ucundan girer. Bu şartla birleşik kaynak seri kol üzerinde istenen yere taşınabilir. <!-- BELİRSİZ: dört kaynağın değerleri altyazıda bozuk; toplam $-16$ V olarak anlatıldı, şekil karelerde yok. -->

### 14.2 Paralel gerilim kaynakları

İdeal durumda yalnız gerilimleri **eşit** kaynaklar paralel bağlanabilir. Gerçek kaynaklar arasında küçük iç gerilim farkları vardır; paralel bağlanınca biri diğerini gerilimler eşitlenene kadar şarj eder, sonra paralel kaynak gibi çalışırlar.

### 14.3 Paralel akım kaynakları

Paralel akım kaynakları tek bir eşdeğer akım kaynağıyla değiştirilebilir (ekrandan, 02:50:00):

$$i_{\text{eşdeğer}}^{\text{paralel}} = \sum_{n=1}^{N} i_n$$

Toplam yine cebirseldir. Birleşik kaynağın yönü yukarı seçilirse yukarı bakan kaynaklar artı, aşağı bakanlar eksi katkı yapar: slayttaki örnekte $i_1$ ve $i_3$ yukarı, $i_2$ aşağı olduğundan eşdeğer kaynak $i_1 - i_2 + i_3$'tür. Birleşik yön aşağı seçilirse eşdeğer kaynak $-i_1 + i_2 - i_3$ olur. Devredeki diğer bütün gerilim, akım ve güç ilişkileri değişmez.

Üç kaynaklı tek düğüm çiftli bir örnekte birleşik yön yukarı alınınca katkılar $+2.5 - 2.5 - 3 = -3$ A, yani yukarı yönlü $-3$ A çıktı. Birleşik yön aşağı alınınca $+3 - 2.5 + 2.5 = 3$ A, yani aşağı yönlü 3 A elde edildi; ikisi aynı kaynaktır. Birleşik akım kaynağı paralel kollarda istenen yere taşınabilir; seri devrede birleşik gerilim kaynağının taşınması gibi bu da topolojiyi değiştirmez. Doğrulama, hiçbir elemanın geriliminin değişmediğini kontrol etmektir. <!-- BELİRSİZ: bu üç kaynaklı örneğin şekli karelerde yok. -->

Özetle akım kaynakları paralelken, gerilim kaynakları seriyken birleştirilebilir.

## 15. Seri ve Paralel Dirençlerin Eşdeğeri

### 15.1 Seri dirençler

Sonuç: seri bağlı dirençlerin yerine tek bir eşdeğer direnç konabilir ve

$$R_{\text{eş}} = R_1 + R_2 + \dots + R_N$$

İspat: $v_s$ kaynağı ve $N$ seri dirençli devrede KGY yazılır: $-v_s + v_1 + v_2 + \dots + v_N = 0$. Tek gözlü devre olduğu için hepsinden aynı $i$ geçer, $v_k = iR_k$:

$$i = \frac{v_s}{R_1 + R_2 + \dots + R_N}$$

Eşdeğer devrede $i = v_s / R_{\text{eş}}$'tir. Aynı $v_s$ için aynı $i$ isteniyorsa $R_{\text{eş}} = R_1 + \dots + R_N$ olmalıdır.

> **Hocanın vurgusu:** Serilik ve paralellik nereden bakıldığına göre tanımlanır. Devrenin tamamını çözmek gerekmez; iki düğümden (bir terminalden) bakıldığında görülen serilik ya da paralellik için o terminale göre eşdeğer hesaplanabilir.

### 15.2 Pratikte eşdeğer direnç ölçümü

Multimetre ampermetre, voltmetre ve direnç ölçeri bir arada barındıran bir ölçüm aletidir. Dirençler tek tek ölçüldüğünde $R_1 = 10\,\Omega$, $R_2 = 30\,\Omega$, $R_3 = 100\,\Omega$ okunuyorsa, seri bağlanınca uçlar arasında $140\,\Omega$ okunması beklenir. Kırmızı ve siyah probların yeri değiştirilirse yine $140\,\Omega$ okunur; direncin polaritesi yoktur.

> **Hocanın vurgusu:** Devreye bağlı bir eleman grubunun eşdeğer direnci ölçülecekse grubun bir ucu devreden ayrılmalıdır. Aksi halde o terminalden bakıldığında görülen diğer elemanların seri ve paralel katkısı da ölçülür.

### 15.3 Seri devrede güç ve gerilim paylaşımı

Seri elemanlardan aynı akım geçtiği için $p = i^2R$'den güçler dirençlerle doğru orantılıdır. Aynı nedenle her direncin gerilimi de direnciyle orantılıdır: $E$ kaynaklı üç seri dirençte

$$V_k = \frac{E}{R_1 + R_2 + R_3}\, R_k$$

Seri bağlı elemanlar bu yüzden **gerilim bölücü** olarak çalışır.

### 15.4 Paralel dirençler

$i_s$ akım kaynağı ve $N$ paralel dirençli devrede KAY: $i_s = i_1 + i_2 + \dots + i_N$. Her kolun gerilimi $v$ olduğu için $i_k = v/R_k$:

$$v = \frac{i_s}{\dfrac{1}{R_1} + \dfrac{1}{R_2} + \dots + \dfrac{1}{R_N}}$$

Eşdeğer devrede $v = i_s R_{\text{eş}}$'tir. Aynı $i_s$ için aynı $v$ isteniyorsa

$$\frac{1}{R_{\text{eş}}} = \frac{1}{R_1} + \frac{1}{R_2} + \dots + \frac{1}{R_N}$$

Pratikte tek tek ölçülen $1\,\text{k}\Omega$, $2.2\,\text{k}\Omega$ ve $1.2\,\text{k}\Omega$ dirençler paralel bağlanınca bu formülün verdiği değer ölçülür. Burada da ölçülecek grubun bir ucu devreden ayrılmalıdır; probları ters çevirmek sonucu değiştirmez.

> **Ders sonrası not:** Derste bu üç direncin eşdeğer değeri söylenmedi. Formülden $R_{\text{eş}} = 1/(1/1000 + 1/2200 + 1/1200) \approx 437\,\Omega$ çıkar (python ile hesaplandı).

### 15.5 Paralel devrede güç paylaşımı

Paralel elemanların gerilimi aynı olduğu için $p = v^2/R$'den güç dirençle ters orantılıdır (ekrandan, 03:05:00). Büyük dirençte daha az, küçük dirençte daha çok güç harcanır. Kaynağın verdiği güç dirençlerin harcadığı güçlerin toplamına eşittir: $P_E = P_{R_1} + P_{R_2} + P_{R_3}$, ve $R_1$ için $P_1 = V_1 I_1 = I_1^2 R_1 = V_1^2/R_1$.

### 15.6 İletkenlik ile eşdeğer

Paralel dirençlerde $1/R$ yerine $G$ yazılırsa

$$G_{\text{eş}} = G_1 + G_2 + \dots + G_N$$

olur. Paralel bağlantıda iletkenlik, seri bağlantıda direnç kullanmak daha pratiktir. İletkenlik tanımının kolaylığı burada ortaya çıkar.

## 16. Kaynak ve Direnç Birleştirmeli Örnekler

### 16.1 Seri devre

Bir seri devrede $i$ akımı istendi. Seri bağlı kaynaklar akım yönündeki döngüye göre birleştirildi: $-80 - 30 + 20$, büyüklükçe 90 V'luk bir eşdeğer kaynak. Seri dirençler topoloji bozulmadan toplandı: $10 + 7 + 5 + 8 = 30\,\Omega$.

$$i = \frac{90}{30} = 3\ \text{A}$$

80 V'luk kaynakta akım eksi ucundan girdiği için soğurulan güç $-3 \times 80 = -240$ W'tır; kaynak devreye 240 W verir. <!-- BELİRSİZ: bu örneğin şekli karelerde yok; kaynak yönleri altyazıdan alındı. -->

### 16.2 Paralel devre

Devre (ekrandan, 03:10:00): 5 A (yukarı), $10\,\Omega$ ($v$, artı ucu üstte), 1 A (aşağı), $10\,\Omega$, 6 A (yukarı). Önce üç akım kaynağı, sonra iki $10\,\Omega$ birleştirilerek $v$ isteniyor.

- Birleşik akım kaynağı yukarı yönlü: $5 - 1 + 6 = 10$ A.
- İki eşit direnç paralelse eşdeğer, değerlerinin yarısıdır: $10\,\Omega \parallel 10\,\Omega = 5\,\Omega$.

$$v = (5 - 1 + 6)\,(10 \parallel 10) = 10 \times 5 = 50\ \text{V}$$

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): Bölüm 8.1'deki devre için a) devre elemanlarını sayın, b) B'den C'ye ve D'ye gidilirse bir yol mu, döngü mü oluşur, c) E'den D'ye, C'ye, B'ye ve E'ye gidilirse bir yol mu, döngü mü oluşur?

> **Çözüm:** a) Bir gerilim kaynağı ve beş direnç, altı eleman. b) Başlangıca dönülmediği için yalnız yoldur. c) Başlangıç düğümüne dönüldüğü için döngüdür (aynı zamanda bir yoldur).

**Soru 2** (ekrandan, 00:50:00): Düğüme 1.9 mA ve 0.5 mA giriyor, 3 mA çıkıyorsa 3 V'luk gerilim kaynağından çıkan $I$ akımı nedir?

> **Çözüm:** $1.9 + 0.5 + I = 3$, $I = 0.6$ mA. Kaynak 1.8 mW güç üretir.

**Soru 3** (ekrandan, 00:55:00): Bölüm 8.6'daki iki tek gözlü devre için $v_x$ ve $i_x$'i bulun.

> **Çözüm:** Sol devre $v_x = 12$ V, $i_x = 120$ mA. Sağ devre $v_x = -4$ V, $i_x = -400$ mA.

**Soru 4** (ekrandan, 01:00:00): Bölüm 8.7'deki devre için a) $v_{R2}$, b) $v_x$ nedir?

> **Çözüm:** a) $4 - 36 + v_{R2} = 0$, $v_{R2} = 32$ V. b) $-32 + 12 + 14 + v_x = 0$, $v_x = 6$ V.

**Soru 5** (ekrandan, 01:05:00): Bölüm 8.8'deki devre için $v_x$'i bulun.

> **Çözüm:** $v_{10} = 60 - 40 = 20$ V, $i_4 = 5 - 20/10 = 3$ A, $v_4 = 12$ V, $v_x = 20 - 12 = 8$ V.

**Soru 6** (ekrandan, 01:50:00): Bölüm 11.1'deki devrede her elemanın soğurduğu gücü hesaplayın.

> **Çözüm:** $i = 8$ A. $p_{120V} = -960$ W, $p_{30\Omega} = 1920$ W, $p_{\text{bağımlı}} = -1920$ W, $p_{15\Omega} = 960$ W.

**Soru 7** (ekrandan, 02:00:00): Bölüm 11.2'deki devrede beş elemanın soğurduğu gücü bulun.

> **Çözüm:** $v_x = 24/5$ V, $i = -4/25$ A. Güçler 768 mW, 1.92 W, 204.8 mW, 179.2 mW ve $-3.072$ W; toplam sıfır.

**Soru 8** (ekrandan, 02:10:00): Bölüm 12.1'deki devrede her elemanın gerilimini, akımını ve gücünü bulun.

> **Çözüm:** $v = 2$ V, $i_1 = 60$ A, $i_2 = 30$ A. $p_{R1} = 120$ W, $p_{R2} = 60$ W, $p_{120A} = -240$ W, $p_{30A} = 60$ W.

**Soru 9** (ekrandan, 02:15:00): Bölüm 12.2'deki devrede $v$'yi ve bağımsız akım kaynağının soğurduğu gücü bulun.

> **Çözüm:** $v = 14.4$ V, $p_{24} = -345.6$ mW; kaynak 345.6 mW verir.

**Soru 10** (ekrandan, 02:20:00): Bölüm 12.3'teki tek düğüm çiftli devrede $i_A$, $i_B$, $i_C$'yi bulun.

> **Çözüm:** $v_x = 54$ V, $i_A = 3$ A, $i_B = -5.4$ A, $i_C = 6$ A.

**Soru 11** (ekrandan, 02:40:00 ve 02:45:00): Bölüm 13.3 ve 13.5'teki devrelerde a) hangi tekil elemanlar seri/paraleldir, b) hangi eleman grupları seri/paraleldir?

> **Çözüm:** Bölüm 13.3 ve 13.5'teki çözümlemeler. İkinci devre için: $1\,\text{A} \parallel 3\,\Omega \parallel 5\,\Omega \parallel [(3 \parallel 9) - 3 - 5 - (3 \parallel 6)]$.

**Soru 12** (ekrandan, 03:10:00): Bölüm 16.2'deki devrede önce üç akım kaynağını, sonra iki $10\,\Omega$ direnci birleştirerek $v$'yi bulun.

> **Çözüm:** $v = (5 - 1 + 6)(10 \parallel 10) = 50$ V.

## Dersin Toparlaması

Bu derste devre analizinin iki temel yasası kuruldu. Ohm yasası ve öz direnç kavramından başlanarak direnç, iletkenlik, güç, kısa devre ve açık devre tanımlandı. İdeal ampermetrenin kısa devre, ideal voltmetrenin açık devre olduğu ve bu yüzden ampermetrenin seri, voltmetrenin paralel bağlanması gerektiği gösterildi. Düğüm ve döngü kavramları üzerine Kirchhoff akım yasası (yük korunumu) ile Kirchhoff gerilim yasası (enerji korunumu) yazıldı. Bunlar önce bağımsız kaynaklı, sonra bağımlı kaynaklı tek gözlü ve tek düğüm çiftli devrelere uygulandı. Her örnekte güç dengesinin sıfır çıkması bir sağlama olarak kullanıldı ve referans yönlerinin işaretlere etkisi üzerinde özellikle duruldu.

Dersin son bölümünde seri ve paralel bağlantı tanımlandı, seri gerilim kaynakları ile paralel akım kaynaklarının cebirsel toplamla birleştirilmesi ve seri/paralel dirençlerin eşdeğeri ispatlandı. Seri devrede gerilimin dirençlerle orantılı paylaşılması, gelecek derste işlenecek gerilim bölücü ve akım bölücü konularına geçiş noktasıdır. Düğüm ve döngü sayısıyla ilgili gözlemler de ileride görülecek düğüm ve çevre analizine hazırlık niteliğindedir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
