# Ders 5 Genişletilmiş Notu: Kısa Sınav Çözümü, Yazmaç Tasarımı ve Yazmaç Transfer Mikro İşlemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kısa sınav sorularının çözümü
- 2. Paralel yüklemeli yazmaç
- 3. Enable (Load) girişli yazmaç tasarımı
- 4. Kontrol birimi ve datapath
- 5. Yazmaç transfer dili (RTL)
- 6. Aritmetik mikro işlemler ve toplayıcı-çıkarıcı
- 7. Durum bitleri: elde ve taşma
- 8. Lojik mikro işlemler
- 9. Öteleme mikro işlemleri ve MUX ile kaynak seçimi
- 10. Ötelemeli yazmaçlar
- 11. Yazmaçlar arası transfer yapıları: adanmış MUX, tek yol, üç durumlu yol
- Örnek Sorular

Dersin ilk yarısı bir önceki hafta yapılan kısa sınavın sorularının ekranda çözümüyle geçer. Sorular lojik devreler konularının tekrarıdır. Hoca kolay soruları hızlı geçip daha çok hata yapılan sorular üzerinde durur. Arandan önce ve sonra Mano ve Kime'nin "Logic and Computer Design Fundamentals" kitabının 7. bölümüne geçilir. Konu, tek çevrimli bir bilgisayarın (single cycle computer) yapı taşlarından biri olan yazmaçlar ve yazmaçlar arası işlemlerdir. Anlatım slaytlar ve dijital beyaz tahta üzerinde el çizimiyle yürür.

## 1. Kısa sınav sorularının çözümü

Sınav soruları birden çok versiyonla hazırlanmıştır. Hoca her sorunun bir versiyonunu çözer; diğer versiyonlar aynı mantıkla çözülür. Soruların metinleri ve şıkları "Örnek Sorular" bölümündedir. Burada her sorudan çıkan fikir anlatılır.

### 1.1 Farklı lojik fonksiyon sayısı

$y = f(a,b,c)$ biçiminde üç girişli bir fonksiyonun doğruluk tablosunda $2^3 = 8$ satır vardır. Her satırın çıkışı 0 ya da 1 olabilir, yani her satır için iki seçenek vardır. Sekiz satırın bütün kombinasyonları $2^8 = 2^{2^3}$ farklı fonksiyon verir (ekrandan, 00:10:00).

### 1.2 Tam küme (complete set)

Bir kapı kümesi AND, OR ve NOT'u gerçekleyebiliyorsa bütün lojik fonksiyonlar o kümeyle yazılabilir. AND, OR ve NOT birlikte zaten tam kümedir, çünkü her fonksiyon çarpımlar toplamı ya da toplamlar çarpımı biçiminde yazılabilir. Derste daha önce yalnız NAND ya da yalnız NOR ile AND, OR ve NOT'un kurulabildiği gösterilmişti.

OR ve NOT ile AND kurulabilir. De Morgan kuralına göre

$$A \cdot B = (A' + B')'$$

Önce A ve B'nin değilleri NOT ile alınır, sonra OR'lanır, en son yine NOT uygulanır. Bu yüzden $\{OR, NOT\}$ tam kümedir. AND ve OR ile ise NOT kapısı elde edilemez; $\{AND, OR\}$ tam küme değildir ve sorunun cevabı budur (ekrandan, 00:10:00 ve 00:15:00).

**Soru:** Yalnız XOR ile de olmuyor, değil mi? **Cevap:** Evet, yalnız XOR da tam küme değildir. XOR zaten bir girişin değiliyle diğerinin çarpımı artı ikincinin değiliyle birincinin çarpımı biçiminde yazılan bir işlemdir.

### 1.3 İşaretsiz ve ikiye tümleyenli karşılık

$(1000\,0000)_2$ sayısında yalnız 7. bit 1'dir. İşaretsiz olarak $2^7 = 128$'dir; bu yüzden şıkların bir kısmı hemen elenebilir. İkiye tümleyenli işaretli yorumda önce işaret bitine bakılır: 1 olduğu için sayı negatiftir. Genliği bulmak için bire tümleyeni alınır ($0111\,1111$) ve 1 eklenir. Elde bütün bitlerde ilerler ve yine $1000\,0000$ elde edilir. Bu 128'i temsil ettiği için sayı $-128$'dir (ekrandan, 00:15:00).

### 1.4 Karnaugh haritasıyla minimal çarpımlar toplamı

Soru $f(x,y,z,w) = \sum m(0,2,6,8) + d(1,3,4,10,15)$ fonksiyonunun minimal çarpımlar toplamını sorar. Harita satırlarda $xy$, sütunlarda $zw$ olacak biçimde Gray sırasıyla (00, 01, 11, 10) kurulur. 0, 2, 6 ve 8 numaralı hücrelere 1, 1, 3, 4, 10 ve 15'e don't care (X) yazılır; kalan hücreler 0'dır (ekrandan, 00:20:00).

```text
          zw=00  zw=01  zw=11  zw=10
xy=00      1(0)   X(1)   X(3)   1(2)
xy=01      X(4)   0(5)   0(7)   1(6)
xy=11      0(12)  0(13)  X(15)  0(14)
xy=10      1(8)   0(9)   0(11)  X(10)
```

Haritanın dört köşesi birbirine komşudur, çünkü köşeler arasında yalnız bir bit değişir. 0, 2, 8 ve 10 numaralı köşeler bir grup oluşturur. Bu grupta $y = 0$ ve $w = 0$ sabittir; terim $y'w'$ olur. İkinci grup 0, 2, 4 ve 6 numaralı hücrelerdir. Burada $x = 0$ ve $w = 0$ sabittir; terim $x'w'$ olur. Sonuç:

$$f = x'w' + y'w'$$

Hoca karmaşık hâli yazıp sadeleştirerek de aynı sonuca varılabileceğini, ama bunun daha zor olacağını söyler.

### 1.5 Karnaugh haritasıyla minimal toplamlar çarpımı

İkinci soru $f = \prod M(5,7,9,11,12,13,14) + d(1,3,4,10,15)$ fonksiyonunu sorar. Maksterm hücrelerine 0 yazılır, don't care'ler yerleştirilir, kalan hücreler 1 olur. Bu haritada 0'lar fazla olduğu için 0'lar gruplanır (ekrandan, 00:25:00).

Birinci büyük grup $w = 1$ olan iki sütunun tamamıdır (1, 3, 5, 7, 9, 11, 13, 15). Bu grubun değeri $x$ ve $y$'ye göre değişmez. 0'lar gruplandığında değişkenin sıfıra tamamlayanı yazılır, yani bu grup $w'$ toplam terimini verir. İkinci grup $xy = 11$ satırındaki 12, 13, 14 ve 15'tir. Bu grupta $z$ ve $w$ değişse de sonuç hep 0'dır; $x = 1$, $y = 1$ sabittir ve terim $(x' + y')$ olur. Sonuç:

$$f = (x' + y')\,w'$$

### 1.6 MUX ile gerçeklenen fonksiyon

4'e 1 MUX'un girişleri sırasıyla $a$, $c$, $a$, $b$'dir. Seçim uçlarında $S_1 = b$, $S_0 = c$ bağlıdır (ekrandan, 00:25:00). MUX tanımına göre çıkış mintermlerle yazılır:

$$f = b'c'\,a + b'c\,c + bc'\,a + bc\,b$$

$c \cdot c = c$ ve $b \cdot b = b$ olduğu için $f = b'c'a + b'c + bc'a + bc$ olur. İlk ve üçüncü terimlerden $c'a$ ortak paranteze alınınca $(b' + b) = 1$ kalır; ikinci ve dördüncüden $c$ ortak alınınca yine $(b' + b) = 1$ kalır. Böylece $f = c'a + c$ ve sadeleşmiş hâliyle

$$f = a + c$$

bulunur. Bunu doğrudan göremeyen değer vererek kontrol edebilir: $c = 0$ iken $f = a$, $c = 1$ iken $f = 1$ çıkar. Bu tam OR davranışıdır.

### 1.7 Dekoder ile gerçeklenen fonksiyon

2'ye 4 dekoderin A girişine $x$, B girişine $y$, aktif-sıfır E girişine $z$ bağlıdır. Çıkışlar aktif-sıfırdır (çıkıştaki yuvarlaklar bunu gösterir). $Y_0$ ve $Y_2$ bir NAND kapısına girer (ekrandan, 00:30:00). Tanım tablosuna göre $E = 1$ iken bütün çıkışlar 1'dir. $E = 0$ iken $BA$ girişinin ondalık karşılığı olan çıkış 0, diğerleri 1 olur.

NAND kapısının girişleri aslında $\overline{Y_0}$ ve $\overline{Y_2}$ gibi düşünülebilir. De Morgan'a göre NAND bunları OR'lar; yani $f$, seçilen çıkış $Y_0$ ya da $Y_2$ olduğunda 1 olur. $Y_0$ için $z = 0$, $y = 0$, $x = 0$; $Y_2$ için $z = 0$, $y = 1$, $x = 0$ gerekir. $f(z,y,x)$ sırasıyla bunlar 0 ve 2 numaralı mintermlerdir: $m(0,2)$.

### 1.8 Paralel yüklemeli sayıcı

Senkron sayıcının yükleme girişlerine $1001$ verilmiştir, yani yükleme değeri 9'dur. Load ucu $Q_2$ çıkışına bağlıdır (ekrandan, 00:30:00). Sayıcı 9'dan saymaya başlar: $1001 \to 1010 \to 1011 \to 1100$. $Q_2$ ilk kez 12'de ($1100$) 1 olur. Bu anda Load etkinleşir ve bir sonraki saatte tekrar 9 yüklenir. Sayıcı 9, 10, 11, 12 aralığında sürekli döner.

**Soru:** Bu sayıcı sürekli döner mi? **Cevap:** Evet, 9'dan 12'ye kadar sayıp tekrar 9'dan başlar. Yükleme girişlerine verilen değer başlangıcı, Load'a yapılan geri besleme bitişi belirler. 4 bitlik sayıcı en çok 0'dan 15'e kadar sayabilir; örneğin 30'dan 40'a saymak için bit sayısını artırmak gerekir.

### 1.9 Yazmacın bit kesiti

Soru, 4 bitlik paralel yüklemeli, sağa ve sola ötelemeli, resetli bir yazmacın 1. bit kesitindeki 4'e 1 MUX bağlantılarını sorar (ekrandan, 00:35:00). Fonksiyon tablosu şöyledir:

| C1 | C0 | Q3 | Q2 | Q1 | Q0 |
|---|---|---|---|---|---|
| 0 | 0 | P3 | P2 | P1 | P0 |
| 0 | 1 | q2 | q1 | q0 | Lin |
| 1 | 0 | Rin | q3 | q2 | q1 |
| 1 | 1 | 0 | 0 | 0 | 0 |

Yalnız $Q_1$ sütununa bakmak yeterlidir: MUX'un 0 numaralı girişi $P_1$, 1 numaralı girişi $q_0$, 2 numaralı girişi $q_2$, 3 numaralı girişi 0'dır. "2 numaralı girişe $q_3$ bağlıdır" şıkkı bu yüzden yanlıştır. Hoca bu sorunun yalnız dikkatli okumayla çözülebileceğini vurgular.

### 1.10 0-1 sayan asenkron sayıcı

D flip-flopla 0, 1, 0, 1 sayan bir yapı için $\overline{Q}$ çıkışı D girişine beslenir. Flip-flop 0'dayken girişinde 1 bekler, saatle 1'e geçer; sonra tersi olur. T flip-flopta toggle için $T = 1$ bağlanmalıdır. T'ye $\overline{Q}$ bağlayan şık yanlıştır; bu bağlantı D flip-flop mantığıyla düşünülmüştür. JK flip-flopta $J = K = 1$ verilirse çıkış $\overline{Q}$ olur, yani toggle eder.

### 1.11 Dekoder ve OR kapılarıyla toplayıcı: sigorta sayısı

İki bitlik iki sayı ($A = A_1A_0$, $B = B_1B_0$) toplanır ve sonuç üç bitle ($S_2S_1S_0$) gösterilir. 4 giriş olduğu için 4×16 dekoder kullanılır ve 16 minterm oluşur; her çıkış biti bir OR kapısıdır. Her minterm hattıyla her OR girişi arasında başlangıçta bir sigorta vardır. Çıkışın 1 olduğu yerlerde sigorta korunur, diğerleri yüksek akımla atılır (ekrandan, 00:40:00 ve 00:45:00).

| A | B | A+B | S2 | S1 | S0 |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 0 |
| 0 | 1 | 1 | 0 | 0 | 1 |
| 0 | 2 | 2 | 0 | 1 | 0 |
| 0 | 3 | 3 | 0 | 1 | 1 |
| 1 | 0 | 1 | 0 | 0 | 1 |
| 1 | 1 | 2 | 0 | 1 | 0 |
| 1 | 2 | 3 | 0 | 1 | 1 |
| 1 | 3 | 4 | 1 | 0 | 0 |
| 2 | 0 | 2 | 0 | 1 | 0 |
| 2 | 1 | 3 | 0 | 1 | 1 |
| 2 | 2 | 4 | 1 | 0 | 0 |
| 2 | 3 | 5 | 1 | 0 | 1 |
| 3 | 0 | 3 | 0 | 1 | 1 |
| 3 | 1 | 4 | 1 | 0 | 0 |
| 3 | 2 | 5 | 1 | 0 | 1 |
| 3 | 3 | 6 | 1 | 1 | 0 |
| Toplam 1 |  |  | 6 | 8 | 8 |

1'lerin toplamı $6 + 8 + 8 = 22$'dir; 22 sigorta korunur. Toplam sigorta sayısı $16 \times 3 = 48$ olduğundan $48 - 22 = 26$ sigorta atılır.

**Soru:** Bazı versiyonlarda toplama yerine çarpma vardı; o nasıl çözülür? **Cevap:** Aynı tablo bu kez çarpım için kurulur. Çarpımın ikilik karşılığına göre 1'ler sayılır ve sigorta sayısı bulunur.

## 2. Paralel yüklemeli yazmaç

Yazmaçlar alt seviye programlamada doğrudan kullanılan yapılardır. Bu bölümde amaç, bir işlemcinin sonuçları kaydedebileceği ve gerektiğinde kullanabileceği bir yazmaç yapısının nasıl tasarlandığını görmektir. Bundan sonraki derslerin hedefi tek çevrimli bilgisayarın tasarımıdır.

Yazmacın sembolünde bir saat girişi vardır (ekrandan, 00:50:00). Bir blokta saat girişi görmek, onun senkron bir bileşen olduğunu söyler: bileşen kendini saatin kenarıyla günceller.

**Soru:** Senkron dışında asenkron bir durum da olabilir mi? **Cevap:** Olabilir. AND ve OR kapılarından kurulan kombinasyonel bloklarda saat ucu yoktur. Giriş verildiğinde çıkış belirli bir kapı gecikmesinden sonra oluşur; buna asenkron çalışma denir.

Sembolde bir de Clear ucu vardır. Üstündeki çizgi ve yuvarlak, aktif-sıfır olduğunu gösterir: yazmacın içindeki değeri sıfırlamak için Clear'a 0 verilir. Bu yorumlar iç yapıya hiç bakmadan yalnız bloktan yapılabilir.

İç yapıda (lojik diyagram) her bit için bir D flip-flop vardır. 4 bitlik yazmaçta dört flip-flop bulunur; 32 bitlik bir yazmaçta 32 tane olurdu. Saat hepsine ortaktır, böylece saat geldiğinde bütün bitler aynı anda güncellenir. D girişlerine paralel veri (örneğin 0110) gelir ve yükselen kenarda kaydedilir. Clear hattı flip-flopların reset uçlarına bağlıdır; 0 verildiğinde bütün flip-floplar, dolayısıyla yazmacın değeri sıfırlanır. Reset ucu genellikle asenkrondur, yani saatten bağımsız olarak istenen anda sıfırlama yapılabilir. Bazı tasarımlarda senkron reset de istenebilir.

## 3. Enable (Load) girişli yazmaç tasarımı

### 3.1 Saati kapılamak: ilk ve hatalı yaklaşım

Önceki yazmaç her saat kenarında girişini yükler. Bir enable (Load) girişi eklemenin ilk aklagelen yolu, Load'un değilini saatle OR'layıp flip-flopların saat girişine vermektir (ekrandan, 00:55:00). Load = 0 iken değili 1 olur ve OR çıkışı sürekli 1 kalır; flip-floplar kenar görmez ve yükleme olmaz. Load = 1 iken değili 0 olur ve saat OR'dan geçer; yükleme yapılır.

Hoca bu tasarımın iki sakıncasını sorar ve cevaplar:

- Saate müdahale edilmiş olur. Senkron tasarımın bütün mantığı bozulur, asenkron bir yapıya girilir.
- Load bir kez 1'e çekildiğinde ne kadar tutulduğu çok önemlidir. Uzun tutulursa her yükselen kenarda yeniden yükleme yapılır ve bu sırada değişen girişler de kaydedilir.

### 3.2 Girişe kombinasyonel devre koymak

Doğru yol saati olduğu gibi bırakıp D girişinin önüne bir kombinasyonel devre koymaktır. Bu devrenin ne olması gerektiği, flip-flop uyarma tablosu kullanılarak bulunur (ekrandan, 01:05:00).

D flip-flopun tanım bağıntısı: $D = 0$ ise yükselen kenarda çıkış 0, $D = 1$ ise 1 olur. Ters tanım (uyarma) tablosunda önceki durum $q$ ve sonraki durum $Q$ verildiğinde D'ye ne bağlanması gerektiği yazılır. Burada önceki durum önemsizdir; D, sonraki durum $Q$'nun aynısıdır.

Enable'lı yapıda girişler EN, $D_i$ ve önceki durum $q_i$'dir; çıkış sonraki durum $Q_i$'dir:

| EN | $D_i$ | $q_i$ | $Q_i$ | $D_{FF}$ |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 |
| 0 | 0 | 1 | 1 | 1 |
| 0 | 1 | 0 | 0 | 0 |
| 0 | 1 | 1 | 1 | 1 |
| 1 | 0 | 0 | 0 | 0 |
| 1 | 0 | 1 | 0 | 0 |
| 1 | 1 | 0 | 1 | 1 |
| 1 | 1 | 1 | 1 | 1 |

EN = 0 iken flip-flop eski durumunu korumalıdır: $Q_i = q_i$. EN = 1 iken girişte ne varsa çıkışa yansır: $Q_i = D_i$. D flip-flopta $D_{FF} = Q_i$ olduğu için son sütun bir önceki sütunun aynısıdır. Karnaugh haritasında iki ikili grup çıkar:

$$D_{FF} = \overline{EN}\,q_i + EN\,D_i$$

Slayttaki "D flip-flop with enable" devresi bu ifadenin devre hâlidir: EN'in değili ile Q (geri besleme) bir AND'e, EN ile D diğer AND'e girer ve iki AND bir OR'da birleşip flip-flopun D girişine verilir.

> **Ders sonrası not:** Hoca tahtada ikinci terimi önce $\overline{EN}\cdot\overline{D_i}$ biçiminde yazdı; bir öğrencinin uyarısıyla derste $EN \cdot D_i$ olarak düzeltildi. Doğru ifade yukarıdaki gibidir.

Bu tasarımla hoca, devrenin kafadan uydurulmadığını, belirli bir yöntemle (uyarma tablosu ve Karnaugh haritası) elde edildiğini göstermek ister.

### 3.3 Soyutlama

Enable'lı flip-flop bir kutu içine alınır ve D, EN ve C girişli bir sembolle gösterilir. EN = 0 ise eski durum korunur, EN = 1 ise girişteki değer depolanır. Bu yapı her bit için çoğaltılıp yine bir kutu içine alınınca saat, Load, $D_0$–$D_3$ girişleri ve $Q_0$–$Q_3$ çıkışları olan paralel yüklemeli bir yazmaç elde edilir. Hem enable vardır hem de değer saatle değiştirilebilir.

## 4. Kontrol birimi ve datapath

Tasarlanacak tek çevrimli bilgisayarda CPU'nun bazı kontrol işaretleri üretmesi gerekir. Örneğin bir toplama komutu geldiğinde işlemci bunu algılamalı ve sonucun yazılacağı yazmaca bir yükleme sinyali üretmelidir. Load (enable), reset ya da clear uçları bu kontrol sinyallerine örnektir. Bunları üretecek ve yönlendirecek bir birime ihtiyaç vardır.

Her işlemcide bir kontrol birimi ve bir datapath bulunur (ekrandan, 01:25:00):

- **Kontrol birimi:** Dışarıdan yüksek seviyeli kontrol girişleri (örneğin bir assembly komutu) alır. En önemli görevi bunları bit seviyesindeki kontrol sinyallerine dönüştürmektir: hangi yazmaca yazılacağı, toplayıcıya hangi değerin gideceği gibi. Her farklı komut (toplama, saklama, yazmaçtan veri çekme) için ayrı kontrol sinyalleri üretilir. Dış dünyaya da bilgi verebilir (control outputs); örneğin bir pini çıkış yapıp bir LED yakabilir.
- **Datapath:** ALU, yazmaçlar, bellek elemanları ve bunların birbirine bağlandığı bütün yolları içerir. Dışarıdan veri girişi (sabit bir değer ya da RAM'den gelen veri) ve veri çıkışı datapath üzerinden olur.
- **Durum sinyalleri:** Taşma, elde gibi bayraklar datapath'ten kontrol birimine döner. Örneğin "R1 sıfırsa şuraya dallan" gibi bir komut için kontrol biriminin ALU çıkışlarından haberdar olması gerekir.

Gerçek bir işlemcinin çiziminde bu iki kısım ayrı bloklar olarak görülmez, iç içedir. İki kutu kavramsal bir ayrımdır.

Yazmaçlar genelde R1, R2 gibi gösterilir. Bazı mimariler yazmacın tek bir bitine erişime izin verir (R1'in 7. biti gibi). 16 bitlik bir yazmaç yüksek ve düşük anlamlı iki parçaya ayrılabilir; hoca 8086'da AX'in 16 bitin tamamı, AH'nin yüksek, AL'nin düşük anlamlı bayt olduğunu hatırlatır.

## 5. Yazmaç transfer dili (RTL)

### 5.1 Koşullu transfer

İki yazmaç düşünülsün: R1 ve R2 n bitlik (örneğin 4 bitlik) yazmaçlardır. R1'in çıkışları R2'nin D girişlerine bağlıdır; bağlantı bir yol (bus) olarak çizilip üzerine çapraz çizgiyle "n" yazılır (ekrandan, 01:30:00). R2'nin Load ucuna $K_1$ sinyali bağlıdır. $K_1 = 1$ iken saatin yükselen kenarında R1, R2'ye yüklenir. Zaman diyagramında $K_1$, $t$ anındaki kenardan sonra 1 olur ve transfer $t+1$ kenarında gerçekleşir.

**Soru:** Bu şekilde datapath hangi kısımdır? **Cevap:** Kalın çizilmiş, R1'den R2'ye giden yoldur.

Bu durumu "saat geldiğinde $K_1$ 1 ise R2'nin içinde R1 bulunacak" diye uzun uzun yazmak yerine yazmaç transfer diliyle (Register Transfer Language) kısaca yazılır:

$$K_1:\ R2 \leftarrow R1$$

Hoca bu gösterime alışmanın bundan sonraki konular için çok önemli olduğunu vurgular.

> **Hocanın vurgusu:** Bu gösterimlere alışmanız çok önemli; bundan sonra bu kısımda hep bu gösterimle devam edeceğiz.

### 5.2 Notasyon

- Yazmaçlar büyük harfle gösterilir; bazılarının özel adları vardır (akümülatör, komut yazmacı gibi).
- Parantez içindeki ifade yazmacın bir bitine ya da bit aralığına erişimdir (örneğin 16 bitlik yazmacın düşük anlamlı 8 biti).
- Ok, yazmaç transferini gösterir: $R1 \leftarrow R2$, R2'nin R1'e aktarılmasıdır.
- Virgülle ayrılan transferler eş zamanlıdır.
- Köşeli parantez bir adresi (bellek erişimini) gösterir.

Kitaptaki tablo RTL, VHDL ve Verilog sembollerini karşılaştırır (ekrandan, 01:35:00). Derste yalnız RTL kullanılır; VHDL ve Verilog daha ileri tasarımlarda kullanılan dillerdir.

| İşlem | RTL | VHDL | Verilog |
|---|---|---|---|
| Kombinasyonel atama | `=` | `<=` (concurrent) | `assign =` |
| Yazmaç transferi | `←` | `<=` (concurrent) | `<=` (nonblocking) |
| Toplama | `+` | `+` | `+` |
| Çıkarma | `−` | `−` | `−` |
| Bitsel AND | `^` | `and` | `&` |
| Bitsel OR | `v` | `or` | \| |
| Bitsel XOR | `⊕` | `xor` | `^` |
| Bitsel NOT | üst çizgi | `not` | `~` |
| Sola öteleme (lojik) | `sl` | `sll` | `<<` |
| Sağa öteleme (lojik) | `sr` | `srl` | `>>` |
| Vektör/yazmaç | `A(3:0)` | `A(3 down to 0)` | `A[3:0]` |
| Birleştirme | \|\| | `&` | `{ , }` |

Örnekler: $R3 \leftarrow R1 \wedge R2$ (R1 ile R2'nin bitsel AND'i R3'e), $R5 \leftarrow R1 + R2$ (aritmetik toplam R5'e).

### 5.3 Eş zamanlı transfer

$R1 \leftarrow R2,\ R2 \leftarrow R1$ ifadesinde iki transfer aynı anda olur ve içerikler takas edilir. Donanımda iki yazmacın saati ortaktır ve iki yazmacın Load ucu aynı L sinyaline bağlanır. R1'in çıkışı R2'nin girişine, R2'nin çıkışı R1'in girişine bağlanır. L belirli bir süre 1 verildiğinde tek bir saat kenarında takas gerçekleşir.

Aynı işlemler sırayla yapılsaydı sonuç farklı olurdu. Örneğin R1'de $00H$, R2'de $FFH$ olsun. Önce $R1 \leftarrow R2$ yapılırsa R1 de $FFH$ olur. Sonra $R2 \leftarrow R1$ yapılırsa R2'ye yine $FFH$ yazılır; ikisinde de $FFH$ kalır. Eş zamanlı transferde ise iki yazmacın bilgisi korunarak yer değiştirir.

## 6. Aritmetik mikro işlemler ve toplayıcı-çıkarıcı

### 6.1 Tümleyen ve fark

Kitaptaki aritmetik mikro işlemler tablosu (ekrandan, 01:55:00):

| Sembolik gösterim | Açıklama |
|---|---|
| $R0 \leftarrow R1 + R2$ | R1 ile R2'nin toplamı R0'a |
| $R2 \leftarrow \overline{R2}$ | R2'nin bire tümleyeni |
| $R2 \leftarrow \overline{R2} + 1$ | R2'nin ikiye tümleyeni |
| $R0 \leftarrow R1 + \overline{R2} + 1$ | R1 artı R2'nin ikiye tümleyeni, R0'a |
| $R1 \leftarrow R1 + 1$ | Artırma (yukarı sayma) |
| $R1 \leftarrow R1 - 1$ | Azaltma (aşağı sayma) |

$\overline{R2}$, R2'nin her bitini tersler (bire tümleyen). $\overline{R2} + 1$ ikiye tümleyendir ve R2'yi $-1$ ile çarpmaya denk gelir: R2'de 5 varsa sonuç $-5$ olur. Bu ikisi sık karıştırıldığı için hoca özellikle ayırır. $R1 + \overline{R2} + 1$ ise $R1 + (-R2)$, yani $R1 - R2$'dir.

### 6.2 Toplayıcı-çıkarıcı

Daha önce görülen yapıda n bitlik toplayıcının Y girişlerinin her biti bir XOR kapısından geçer. XOR'un diğer girişi toplama/çıkarma seçim sinyali $A/S$'dir ve bu sinyal aynı zamanda $C_{in}$'e girer. Çıkış $C_{out}$ ve Z'dir: $(C_{out}Z)_2 = X + Y + C_{in}$.

- $A/S = 0$: XOR, Y'yi değiştirmeden geçirir; $C_{in} = 0$. Sonuç $X + Y$, yani toplama.
- $A/S = 1$: XOR, Y'nin her bitini tersler (bire tümleyen); $C_{in} = 1$. Sonuç $X + \overline{Y} + 1 = X - Y$, yani çıkarma.

Bu yapı X, Y, $A/S$ girişleri ve Z, $C_{out}$ çıkışları olan "Adder-Subtractor" bloğu olarak soyutlanır.

### 6.3 Tek hedefli yapı

Kitaptaki yapıda (ekrandan, 01:45:00) R2 toplayıcı-çıkarıcının X girişine, R1 ise Y girişine bağlıdır. Çıkış Z yine R1'e yazılır; R1'in Load ucu $K_1$, R2'ninki $K_2$'dir. Seçim girişi X sinyalidir.

- $R1 \leftarrow R1 + R2$ yapılabilir: seçim 0 (toplama), $K_1 = 1$.
- $R2 \leftarrow R1 + R2$ yapılamaz, çünkü çıkış yalnız R1'e gider.
- $R1 \leftarrow R2 - R1$ yapılabilir: seçim 1 (çıkarma), $K_1 = 1$. Donanım hem toplamayı hem çıkarmayı desteklediği için fark yoktur.

Bu yapı çok esnek değildir: sonuç hep R1'e gider ve işlenenlerden biri hep R1'dir.

### 6.4 İki kaynaklı, ayrı hedefli yapı

Hoca daha esnek bir yapı çizer (ekrandan, 01:55:00): R1 X girişine, R2 Y girişine bağlı 4 bitlik bir toplayıcı-çıkarıcı, çıkışta R0. Yükleme uçları R1 için $L_1$, R2 için $L_2$, R0 için $L_3$'tür; $L_1$ ve $L_2$ dışarıdan n bitlik veri yüklemeye de izin verir. Toplayıcıdan C ve V bayrakları çıkar.

**Soru:** $R0 \leftarrow R1 + R2$ için kontrol sinyalleri ne olmalı? **Cevap:** Yalnız $L_3 = 1$ verilir, $A/S = 0$ olur. R1 ve R2'ye yükleme gerekmez; değerleri zaten girişlerde bekliyor. Toplama sonucu çıkışta bekler ve $L_3$ ile R0'a kaydedilir. Bu, $\overline{A/S}\,L_3: R0 \leftarrow R1 + R2$ biçiminde de gösterilebilir.

**Soru:** Bu mimariyle $R0 \leftarrow \overline{R2}$ (bire tümleyen) yapılabilir mi? **Cevap:** Evet. Bir öğrencinin önerdiği gibi önce $L_1$ ile R1'e tüm bitleri 1 olan değer yüklenir. Sonra $L_3 = 1$ ve $A/S = 1$ verilir. Çıkarma modunda hesaplanan $R1 + \overline{R2} + 1$'dir. R1'deki tüm bitleri 1 olan sayıya 1 eklenince taşma olur ve bütün bitler 0'a döner; taşan bit önemsizdir. Geriye yalnız $\overline{R2}$ kalır. Burada yalnız bu yapı kullanılmalıdır; ayrıca bir XOR kapısı eklenemez.

> **Ders sonrası not:** Derste bu değer $FFH$ olarak söylendi. Çizilen yapı 4 bitlik olduğu için tüm bitleri 1 olan değer $1111_2$ ($FH$) olur; n bitlik bir yapıda $2^n - 1$'dir. Mantık aynıdır.

**Soru:** $R0 \leftarrow \overline{R2} + 1$ (eksiyle çarpma) yapılabilir mi? **Cevap:** Evet. R1'e 0 yüklenir, sonra $L_3$ ve $A/S = 1$ verilir: $0 + \overline{R2} + 1$ R0'a aktarılır.

**Soru:** $R0 \leftarrow R1 - 1$ yapılabilir mi? **Cevap:** Evet. $L_2$ ile R2'ye 1 yüklenir, sonra çıkarma yaptırılır.

Mimari aynı kaldığı hâlde, uygun ön yüklemeler ve kontrol sinyalleriyle pek çok işlem desteklenir.

## 7. Durum bitleri: elde ve taşma

Toplayıcı-çıkarıcıdan iki bayrak çıkar: elde (carry, C) ve taşma (overflow, V). İşaretsiz sayılarla çalışırken C'ye, işaretli sayılarla çalışırken V'ye bakılır (ekrandan, 02:00:00).

- C, n bitlik toplamanın son eldesi $C_n$'dir.
- V, son elde ile ondan önceki eldenin XOR'udur: $V = C_n \oplus C_{n-1}$. Bu iki elde 0-1 ya da 1-0 olduğunda taşma vardır.

8 bitlik işaretli sayılar $-128 \ldots 127$, 4 bitlik işaretli sayılar $-8 \ldots 7$ aralığındadır.

**Örnek:** 4 bitte $7 + 6$.

```text
eldeler:  0 1 1 0
            0 1 1 1   (7)
          + 0 1 1 0   (6)
          ---------
            1 1 0 1
```

Sağdan: $1 + 0 = 1$, elde yok. $1 + 1 = 0$, elde 1. $1 + 1 + 1 = 1$, elde 1. $0 + 0 + 1 = 1$, elde 0. En anlamlı bite giren elde $C_3 = 1$, çıkan elde $C_4 = 0$'dır. $V = 0 \oplus 1 = 1$, yani taşma vardır. Gerçekten $13$, 4 bitlik işaretli aralığın dışındadır ve sonuç $1101$ işaretli olarak $-3$ okunur (ara adım eklendi). Negatif sayılarla da aynı yöntem çalışır. İşaretsiz sayılarda yalnız son eldeye bakmak yeterlidir.

> **Ek bilgi (derste anlatılmadı):** Taşma, aynı işaretli iki sayının toplamının farklı işaretli çıkması durumudur. $C_n \oplus C_{n-1}$ bunun donanımda en kolay sınanan biçimidir; ayrı bir karşılaştırıcı gerekmez.

## 8. Lojik mikro işlemler

Kitaptaki lojik mikro işlemler tablosu (ekrandan, 02:05:00):

| Sembolik gösterim | Açıklama |
|---|---|
| $R0 \leftarrow \overline{R1}$ | Bitsel NOT (bire tümleyen) |
| $R0 \leftarrow R1 \wedge R2$ | Bitsel AND (bitleri temizler) |
| $R0 \leftarrow R1 \vee R2$ | Bitsel OR (bitleri kurar) |
| $R0 \leftarrow R1 \oplus R2$ | Bitsel XOR (bitleri tümler) |

Toplayıcı-çıkarıcı ALU'nun aritmetik birimine, buradaki yapı ise lojik birimine temel olur. İki işlenenli yapı kurulur: R1 ($L_1$), R2 ($L_2$) ve hedef R0 ($L_0$); saat hepsine ortaktır. Ortada 4 bitlik bir 4'e 1 MUX vardır ve seçim uçlarına $S_1$, $S_0$ uygulanır. MUX'un girişlerine:

- 0: R1'in 4 bitlik NOT'u,
- 1: R1 ile R2'nin 4 bitlik AND'i,
- 2: R1 ile R2'nin 4 bitlik OR'u,
- 3: R1 ile R2'nin 4 bitlik XOR'u

bağlanır. Bütün sonuçlar MUX girişlerinde hazır bekler; seçim ucu hangisinin R0'a gideceğini belirler.

**Soru:** $R0 \leftarrow \overline{R1}$ için ne yapılmalı? **Cevap:** $L_0$ etkin yapılır ve MUX'a 00 verilir: $\overline{S_1}\,\overline{S_0}\,L_0: R0 \leftarrow \overline{R1}$.

**Soru:** $R0 \leftarrow R1 \wedge R2$ için hangi seçim? **Cevap:** $\overline{S_1}\,S_0$, yani 01; $L_0$ yine etkin. XOR için 11 seçilir.

> **Hocanın vurgusu:** MUX kullanmak çok büyük bir avantaj sağlıyor; istediğin kadar uzatıp işine yarayan fonksiyonu seçebiliyorsun.

## 9. Öteleme mikro işlemleri ve MUX ile kaynak seçimi

### 9.1 Öteleme

Öteleme mikro işlemleri sola ($R1 \leftarrow sl\ R2$) ve sağa ($R1 \leftarrow sr\ R2$) ötelemedir (ekrandan, 02:20:00). Hoca bunları paralel yüklemeli, sağa ve sola ötelemeli özel bir yazmaçla anlatır. Yazmacın $D_{in}$ veri girişi, $L$ yükleme ucu ve $S$ seçim ucu vardır. İstenen fonksiyon şöyle tanımlanır:

- $L = 1$: paralel yükleme,
- $L = 0$, $S = 0$: sağa öteleme,
- $L = 0$, $S = 1$: sola öteleme.

R2'nin çıkışı R1'in veri girişine bağlıdır; saat ortaktır. Öteleme sonucu R1'e yazılacağı için kaynak R2, hedef R1'dir. $R1 \leftarrow sl\ R2$ için R2 tarafında $\overline{L_2}$ ve $S_2$ verilir, R1'in yükleme ucu 1 yapılır. $R1 \leftarrow sr\ R2$ için $\overline{L_2}$ ve $\overline{S_2}$ verilir. Hoca bunun oldukça basit bir bağlantı olduğunu ve geliştirilebileceğini söyler.

### 9.2 MUX ile kaynak yazmaç seçimi

Önceki yapıda yalnız R2, R1'e aktarılabiliyordu. Kaynağı da seçebilmek için bir 2'ye 1 MUX eklenir (ekrandan, 02:25:00). R2 MUX'un A, R1 B girişlerine bağlıdır; MUX çıkışı R0'a gider. MUX'un seçim ucu $K_1$'dir; R0'ın Load ucu $K_1 + K_2$ ile sürülür.

- $K_1 = 0$: R2 seçilir. Yükleme için $K_2 = 1$ verilmelidir. $\overline{K_1}K_2: R0 \leftarrow R2$.
- $K_1 = 1$: R1 seçilir. Load zaten 1 olur, $K_2$ önemsizdir. $K_1: R0 \leftarrow R1$.

### 9.3 Genel MUX'lu yapı

Bu fikir genelleştirilirse büyük bir MUX'un çıkışı bir yazmaca (akümülatör gibi) bağlanır. MUX'un girişleri $0$'dan $2^n - 1$'e kadardır; örneğin 5 seçim bitiyle 32 fonksiyon seçilebilir. Girişlere R0–R7 yazmaçları, $R1 + R2$, $R1 + R3$, $R1 - R2$ gibi aritmetik sonuçlar ve XOR gibi bitsel sonuçlar bağlanabilir. Bunlar ayrı lojik devrelerle tasarlanabilir ya da daha önce yapılan toplayıcı-çıkarıcı bloğu doğrudan yerleştirilebilir. Her girişin önüne o girişe adanmış bir MUX da koyulabilir.

**Soru:** Bu şemadaki kodlayıcı (encoder) ne işe yarıyor? **Cevap:** Girişler çok olduğu için seçim ucu sayısı da artar. Elde bu kadar kontrol biti olmayabilir; az sayıda bitle seçimi kontrol etmek için seçim uçlarını üreten bir devre (kodlayıcı) koyulur.

## 10. Ötelemeli yazmaçlar

### 10.1 Seri giriş, seri çıkış

SISO (serial input, serial output) ötelemeli yazmaçta veri seri gelir. Her saatte her flip-flopun içeriği bir sonrakine kopyalanır; ilk flip-flopa seri girişteki değer yazılır. Örneğin içerik $Q_0, Q_1, Q_2, Q_3$ ise bir saat sonra her değer bir sonraki konuma geçer ve ilk konuma seri giriş S gelir. Sağa değil sola ötelemek için içerik tersten ($Q_3, Q_2, Q_1, Q_0$) tutulabilir.

### 10.2 Shift ve Load girişli ötelemeli yazmaç

Kitaptaki 4 bitlik yazmaçta (SHR 4) Shift, Load, seri giriş (SI) ve $D_0$–$D_3$ girişleri vardır (ekrandan, 02:35:00). Her bit diliminde üç AND kapısı, bir OR kapısı ve bir D flip-flop bulunur. Seri giriş ve D'ler kontrol ucu değil, dışarıdan gelen veridir; kontrol uçları yalnız Shift ve Load'dur.

- Shift = 0, Load = 0: Shift 0 olduğu için en üst AND'ler devre dışı kalır. Load 0 olduğu için ikinci AND'ler de devre dışıdır. Yalnız üçüncü AND çalışır ve flip-flopun kendi çıkışını tekrar girişine verir. Değer korunur (no operation).
- Shift = 0, Load = 1: İkinci AND etkindir; $D_i$ flip-flopa girer. Paralel yükleme yapılır.
- Shift = 1, Load = 0: İlk AND etkindir. İlk bit diliminin girişine seri giriş, sonraki dilimlerin girişine bir önceki flip-flopun çıkışı gelir. İçerik $Q_3Q_2Q_1Q_0$ iken $Q_2Q_1Q_0S$ olur; hoca bunu sola öteleme olarak yorumlar.

Hoca bu tasarımın elle (doğruluk tablosu kurup D girişine bağlanacak devreyi çıkararak) yapılmasının çok zor olduğunu söyler.

### 10.3 MUX'lu çift yönlü ötelemeli yazmaç

Aynı iş MUX'larla çok daha kolay yapılır. Her i. bit dilimi için bir 4'e 1 MUX kullanılır ve çıkışı D flip-flopa girer. Seçim uçlarına $S_1S_0$ verilir:

| $S_1$ | $S_0$ | İşlem |
|---|---|---|
| 0 | 0 | Durumu koru (MUX kendi çıkışını seçer) |
| 0 | 1 | Bir yönde öteleme (komşu bitin değeri gelir) |
| 1 | 0 | Diğer yönde öteleme (öbür komşunun değeri gelir) |
| 1 | 1 | Paralel yükleme ($D_i$ gelir) |

Hoca 01'i sola, 10'u sağa öteleme olarak adlandırır. Bu örnek de MUX'un karmaşık tasarımlardan kurtardığını ve esneklik kazandırdığını gösterir.

### 10.4 Sayıcı hatırlatması

Hoca asenkron sayıcıya kısaca döner. D flip-flopta $\overline{Q}$ girişe beslenince flip-flop sürekli toggle eder ve 0101 sayar; bu, saat frekansını yarıya indirir. Flip-floplar art arda bağlanınca frekans sırasıyla 1/4, 1/8, 1/16'ya düşer ve böylece asenkron sayma yapılır. Bu yapı sınavda da sorulmuştu (bkz. 1.10).

<!-- BELİRSİZ: Bu anlatım sırasında ekranda hangi slaytın açık olduğu karelerden kesin görülmüyor; kısa süre sonra senkron sayıcı slaytı (seri ve paralel kapılamalı) görünüyor ama ayrıca anlatılmıyor. -->

## 11. Yazmaçlar arası transfer yapıları: adanmış MUX, tek yol, üç durumlu yol

### 11.1 Adanmış MUX'lar (dedicated multiplexers)

Bu yapıda her yazmacın kendine ait bir 2'ye 1 MUX'u vardır (ekrandan, 02:45:00). Seçim uçları $S_0$, $S_1$, $S_2$; yükleme uçları $L_0$, $L_1$, $L_2$'dir. Hocanın tahtada işaretlediği bağlantılar:

| Hedef | MUX girişi 0 | MUX girişi 1 |
|---|---|---|
| R0 | R2 | R1 |
| R1 | R0 | R2 |
| R2 | R0 | R1 |

Her yazmaca kendisi dışındaki iki yazmaçtan biri atanabilir.

**Soru:** $R0 \leftarrow R1$ için hangi sinyaller verilmeli? **Cevap:** R0'a yükleneceği için $L_0$ etkin yapılır. R1'i seçmek için $S_0 = 1$ verilir.

**Soru:** $R0 \leftarrow R1,\ R2 \leftarrow R1$ eş zamanlı yapılabilir mi? **Cevap:** Evet. $L_0$ ve $L_2$ etkin yapılır; $S_0 = 1$ ile R0'ın MUX'u, $S_2 = 1$ ile R2'nin MUX'u R1'i seçer. Bu tasarım eş zamanlı transferi destekler.

**Soru:** $R0 \leftarrow R0$ yapılabilir mi? **Cevap:** Hayır. R0'ın MUX'unda yalnız diğer iki yazmaç vardır. Bu, adanmış MUX yapısının bir dezavantajı olarak görülebilir.

### 11.2 Tek yol (single bus)

Bu yapıda bütün yazmaçların çıkışları tek bir 3'e 1 MUX'a girer: 0 R0, 1 R1, 2 R2. MUX çıkışı ortak yoldur (bus) ve bütün yazmaçların girişlerine gider. Hangi yazmacın yükleneceğini $L_0$, $L_1$, $L_2$ belirler.

- $R0 \leftarrow R1$: MUX'a 01 verilir ($\overline{S_1}S_0$), R1 yola çıkar; $L_0$ etkin yapılır.
- Aynı değer birden çok yazmaca aynı anda yazılabilir: R1 yoldayken $L_2$ de etkin yapılırsa R2'ye de R1 yazılır.
- $R1 \leftarrow R2,\ R2 \leftarrow R1$ yapılamaz. Yola tek seferde yalnız bir değer çıkabilir; tek çevrimde iki farklı kaynak kullanılamaz.

> **Hocanın vurgusu:** Tek yolda eş zamanlı transferlerin sağ tarafı (kaynağı) aynıysa atama yapılabilir, farklıysa yapılamaz.

Kontrol sinyalleri şimdilik elle veriliyormuş gibi konuşulur; ileride bunları işlemcinin kontrol birimi üretecek ve kontrol biriminin tasarımı sonraki derslerde görülecektir.

### 11.3 Üç durumlu tamponlu yol

Önceki MUX'lu yapıda yazmacın girişi ve çıkışı farklı yerlerdeydi. Bugünkü işlemcilerin çoğunda giriş ve çıkış aynı yol üzerindedir; bu yol veri yoludur (data bus) ve çift yönlü kullanılır. Ancak bütün çıkışları doğrudan aynı hatta bağlamak sorun yaratır: bir yazmacın çıkışı 1 iken diğerininki 0 ise hat üzerinden akım akar ve değerler birbirini bozar. Bu sorun üç durumlu tamponla (three-state buffer) çözülür.

Her yazmacın çıkışı ile yol arasına bir üç durumlu tampon koyulur; yazmacın girişi de aynı yola bağlıdır. Yazmacın bir Load ucu, tamponun bir enable ucu vardır:

- Enable = 0, Load = 0: Tamponun çıkışı yüksek empedanstadır, yazmaç yolu etkilemez ve yüklenmez.
- Enable = 0, Load = 1: Yoldaki bilgi yazmaca yüklenir.
- Enable = 1: Yazmacın değeri yola çıkar ve başka yazmaçlar onu alabilir.

**Soru:** Load ve enable aynı anda 1 verilirse yazmaç kendini kendine yükler mi? **Cevap:** Evet, yükler ama bir şey değişmediği için anlamı yoktur.

Bu yapı pek çok sorunu çözer, ama daha önce üç kontrol bitiyle yönetilen sistemde artık enable'ları da yönetmek gerekir. Hoca bunu bir trade-off olarak tanımlar: bir yandan iyileştirirken bir yandan karmaşıklaştırırsınız.

**Soru:** Ortak yol kullanıldığı için mikroişlemcilerde aynı anda işlem yapılamıyor mu? **Cevap:** Yol kullanmanın pek çok getirisi vardır, çok olumsuz tarafı yoktur. Yalnız ortak yola tek seferde bir değer çıkabildiği için $R0 \leftarrow R1,\ R1 \leftarrow R0$ gibi eş zamanlı bir takas tek çevrimde yapılamaz. Bu büyük bir dezavantaj değildir.

**Soru:** C gibi yazılım dillerinde değişkenleri doğrudan takas edememenin sebebi bu olabilir mi? **Cevap:** Bu tamamen donanımla ilgilidir. Bir işlemci eş zamanlı transferi destekleyecek biçimde tasarlanır ve assembly'de buna karşılık bir komut sunarsa bu rahatlıkla kullanılabilir. Ayrıntı için kitabın ilgili bölümüne bakılabilir.

Kitaptaki seri toplayıcı konusu derste anlatılmamış, üzerinde düşünülmesi istenmiştir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:10:00): Değişkenler $a, b, c$ olmak üzere $y = f(a,b,c)$ şeklinde kaç farklı lojik fonksiyon yazılabilir? Şıklar arasında $2^{3^2}$, $2^{2^3}$, $3^{2^2}$, $3^{3^3}$ görülüyor.

> **Çözüm:** 8 satırın her biri 0 ya da 1 olabilir: $2^{2^3} = 2^8 = 256$ (c şıkkı).

**Soru 2** (ekrandan, 00:10:00): Aşağıdaki kümelerden hangisi ile tüm lojik fonksiyonlar gerçeklenemez? Görünen şıklar: $\{AND, OR, NOT\}$, $\{AND, OR\}$, $\{NAND, OR\}$, $\{OR, NOT\}$ ve bir şık daha.

<!-- BELİRSİZ: Bir şıkkın tamamı karede görünmüyor. -->

> **Çözüm:** $\{AND, OR\}$ (b şıkkı); bu kapılarla NOT elde edilemez. $\{OR, NOT\}$ ile $A \cdot B = (A' + B')'$ kurulabilir.

**Soru 3** (ekrandan, 00:15:00): $(1000\,0000)_2$ binary sayısının işaretsiz sayı ve 2'ye tümleyen işaretli sayı ondalık karşılıkları hangi şıkta doğru verilmiştir? a) 128, $-128$ b) 128, 128 c) 255, $-127$ d) 255, $-128$ e) 128, 127

> **Çözüm:** a) İşaretsiz $2^7 = 128$; işaretli: negatif, ikiye tümleyeni yine $1000\,0000$, yani $-128$.

**Soru 4** (ekrandan, 00:20:00): $f(x,y,z,w) = \sum m(0,2,6,8) + d(1,3,4,10,15)$ fonksiyonunun minimum çarpımlar toplamı hangisidir? a) $x'y'w' + x'zw' + y'z'w'$ b) $x'y' + z'w' + zw'$ c) $x' + y$ d) $x' + y'w'$ e) $x'w' + y'w'$

> **Çözüm:** e) Köşe grubu (0, 2, 8, 10) $y'w'$; 0, 2, 4, 6 grubu $x'w'$. Python ile don't care dışındaki bütün hücrelerde doğrulandı.

**Soru 5** (ekrandan, 00:25:00): $f(x,y,z,w) = \prod M(5,7,9,11,12,13,14) + d(1,3,4,10,15)$ fonksiyonunun minimum toplamlar çarpımı hangisidir? a) $(x'+y'+w')(x'+z+w')(y'+z'+w')$ b) $(x'+y'+z')\,w'\,(z+w')$ c) $x' + y$ d) $(x'+y')\,w'$ e) $x'w'(y'+w')$

> **Çözüm:** d) $w = 1$ sütunları $w'$, 12–15 satırı $(x' + y')$ verir. Python ile doğrulandı.

**Soru 6** (ekrandan, 00:25:00): 4'e 1 MUX'un 0, 1, 2, 3 girişlerine sırasıyla $a$, $c$, $a$, $b$; $S_1$ ucuna $b$, $S_0$ ucuna $c$ bağlıdır. Çıkış $f$ nedir?

<!-- BELİRSİZ: Şıklar karede görünmüyor. -->

> **Çözüm:** $f = b'c'a + b'c + bc'a + bc = a + c$. Python ile 8 kombinasyonda doğrulandı.

**Soru 7** (ekrandan, 00:30:00): Girişleri $x \to A$, $y \to B$, $z \to \overline{E}$ olan ve aktif-sıfır çıkışlı 2×4 dekoderin $Y_0$ ve $Y_2$ çıkışları bir NAND kapısına giriyor. $f(z,y,x)$ fonksiyonunun doğru (çıkışı 1 olan) mintermleri hangisidir? a) $m(0,2)$ b) $m(1,2)$ c) $m(4,6)$ d) $m(1,3)$ e) $m(5,7)$

> **Çözüm:** a) $f = Y_0 + Y_2$ (etkin hâlleriyle); $zyx = 000$ ve $010$.

**Soru 8** (ekrandan, 00:30:00; derste sözlü, 00:32:48): Yükleme girişlerine $1001$ verilmiş, Load ucu $Q_2$'ye bağlı 4 bitlik senkron sayıcı hangi aralıkta sayar?

<!-- BELİRSİZ: Şıklar ve devrenin tamamı karede görünmüyor; bağlantılar altyazıdaki anlatımdan alındı. -->

> **Çözüm:** 9, 10, 11, 12 ve tekrar 9. Python ile doğrulandı.

**Soru 9** (ekrandan, 00:35:00): 4 bitlik paralel yüklemeli, sağa ötelemeli, sola ötelemeli ve resetli yazmaç D flip-floplarla tasarlanacaktır. Fonksiyon tablosu verilen bu yazmacın 1. bit kesitinde 4×1 MUX'a yapılan bağlantılardan hangisi yanlıştır? a) MUX'un 0 numaralı girişine $P_1$ ucu bağlıdır b) 1 numaralı girişine $q_0$ bağlıdır c) 2 numaralı girişine $q_3$ bağlıdır d) 3 numaralı girişine 0 bağlıdır e) MUX'un çıkışı D-FF D ucuna bağlıdır (tablo için bkz. 1.9)

> **Çözüm:** c) 2 numaralı girişe $q_2$ bağlı olmalıdır.

**Soru 10** (derste sözlü, 00:36:41): 0, 1, 0, 1 sayan asenkron sayıcı için hangi flip-flop bağlantısı yanlıştır?

<!-- BELİRSİZ: Şıkların tam metni karelerde görünmüyor. -->

> **Çözüm:** T flip-flopun T girişine $\overline{Q}$ bağlayan şık yanlıştır; T = 1 olmalıdır. D'ye $\overline{Q}$ ve JK'da $J = K = 1$ doğrudur.

**Soru 11** (ekrandan, 00:40:00): İki bitlik iki sayının toplamı 4×16 dekoder ve OR kapılarıyla gerçekleniyor. Korunması gereken sigorta sayısı kaçtır?

> **Çözüm:** Tablodaki 1'ler $6 + 8 + 8 = 22$; toplam $48$ sigortadan $26$'sı atılır. Python ile doğrulandı.

**Soru 12** (derste sözlü, 01:53:23): Şekildeki toplayıcı-çıkarıcılı yapıyla $R0 \leftarrow \overline{R2}$ yapılabilir mi?

> **Çözüm:** Evet; R1'e tüm bitleri 1 olan değer yüklenir, $A/S = 1$ ve $L_3 = 1$ verilir: $R1 + \overline{R2} + 1 \equiv \overline{R2}$. Python ile 4 bitte bütün R2 değerleri için doğrulandı.

**Soru 13** (derste sözlü, 02:44:21): Adanmış MUX yapısında $R0 \leftarrow R1,\ R2 \leftarrow R1$ eş zamanlı yapılabilir mi?

> **Çözüm:** Evet: $L_0 = L_2 = 1$, $S_0 = S_2 = 1$.

## Dersin Toparlaması

Dersin ilk yarısında kısa sınav soruları üzerinden lojik devreler tekrar edildi: fonksiyon sayısı, tam kümeler, ikiye tümleyen, Karnaugh haritası, MUX ve dekoderle fonksiyon gerçekleme, yüklemeli sayıcı, yazmaç bit kesiti ve sigorta sayısı. İkinci yarıda yazmaç seviyesine çıkıldı. Paralel yüklemeli yazmaç, saati bozmadan enable eklemek için uyarma tablosuyla tasarlandı. İşlemcinin kontrol birimi ve datapath olarak iki kavramsal parçadan oluştuğu görüldü. Yazmaç transfer dili (RTL) tanıtıldı ve aritmetik, lojik ve öteleme mikro işlemlerinin toplayıcı-çıkarıcı, MUX'lar ve ötelemeli yazmaçlarla nasıl gerçeklendiği kontrol sinyalleri üzerinden çalışıldı. Son olarak yazmaçlar arası transferde adanmış MUX, tek yol ve üç durumlu tamponlu yol karşılaştırıldı.

Derste kontrol sinyalleri elle veriliyormuş gibi ele alındı. Sonraki derslerde bu sinyalleri üretecek kontrol biriminin tasarımına ve tek çevrimli bilgisayara geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
