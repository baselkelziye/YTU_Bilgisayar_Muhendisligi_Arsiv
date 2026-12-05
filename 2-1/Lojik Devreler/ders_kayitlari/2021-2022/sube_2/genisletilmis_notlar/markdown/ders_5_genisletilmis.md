# Ders 5 Genişletilmiş Notu: Enable Ucu, Kod Çözücüler, Kodlayıcılar ve Çoğullayıcılar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kombinasyonel devrelerin tekrarı
- 2. Toplayıcı ve çıkarıcı devrelerin kısa tekrarı
- 3. Enable (etkinleştirme) ucu
- 4. Kod çözücüler (decoder)
- 5. Enable uçlu kod çözücüler ve bubble gösterimi
- 6. Kodlayıcılar (encoder)
- 7. Çoğullayıcılar (multiplexer)
- 8. Kod çözücü ile çoğullayıcı farkı
- Örnek Sorular
- Dersin Toparlaması

## 1. Kombinasyonel devrelerin tekrarı

Ders, ara sınav haftasından önce işlenen kombinasyonel devrelerin hatırlatılmasıyla başlar. Slayttaki tanıma göre kombinasyonel devreler farklı türde lojik kapılardan oluşur; lojik kapı her elektronik devrenin temel yapı taşıdır. Kombinasyonel devrenin çıkışı, herhangi bir andaki giriş değerlerine bağlıdır ve devre hiçbir bellek ya da saklama elemanı kullanmaz (ekrandan, 00:05:00).

Slayttaki blok diyagramda birden fazla giriş ($A$, $B$, $C$) bir "Combinational Logic Circuit" kutusuna girer, bir ya da daha fazla çıkış ($X$, $Y$) üretilir ve çıkış $\text{Output} = f(\text{input})$ olarak yazılır. Hoca burada şunu vurgular: $t$ anındaki girişler neyse o anki çıkış onlardan belirlenir; önceki ya da sonraki bir durumdan söz edilmez. Çok çıkışlı (multi-output) sistemler de bu tanıma girer.

Bu hafta, veri iletimi ve aktarımında kullanılan özel kombinasyonel devrelere geçilir: çoğullayıcı (multiplexer), çoğullayıcının tersi (demultiplexer), kodlayıcı (encoder) ve kod çözücü (decoder). Bu devrelerin iç yapısı, doğruluk tabloları ve nerede kullanılacakları anlatılır.

## 2. Toplayıcı ve çıkarıcı devrelerin kısa tekrarı

### 2.1 Yarı toplayıcı ve tam toplayıcı

Yarı toplayıcı, birer bitlik iki sayıyı ($A$ ve $B$) toplayan devredir. İki çıkışı vardır: toplam $S$ ve elde (carry) $C$. Doğruluk tablosundan $S$ ve $C$ için devre kurulur; blok diyagramda ise devre tek bir kutu olarak gösterilir.

Tam toplayıcıda $A$ ve $B$'nin yanında bir de elde girişi $C_i$ vardır. Hoca bunu onluk sistemle açıklar: birler basamağı toplandıktan sonra elde onlar basamağına, oradan yüzler basamağına aktarılır. İkilik toplamada da $C_i$ önceki basamaktan gelen eldeyi, $C_{out}$ bir sonraki basamağa aktarılan eldeyi gösterir. Tam toplayıcının $S$ ve $C_{out}$ doğruluk tablosu ve lojik diyagramı ara sınavdan önceki derste tahtada çıkarılmıştı.

### 2.2 Yarı çıkarıcı, tam çıkarıcı ve paralel tam çıkarıcı

Yarı çıkarıcıda $x - y$ farkını veren $D$ çıkışı ve ödünç (borrow) bilgisini veren $B$ çıkışı vardır. Tam çıkarıcı da aynı mantıkla, önceki basamaktan gelen ödünç girişiyle birlikte kurulur.

Devre çözümlerinde tam çıkarıcılar iç yapılarıyla değil, kutu olarak kullanılır. Slayttaki "Paralel Full Subtractor" şemasında dört "Tam Çıkarıcı" kutusu yan yana dizilir (ekrandan, 00:10:00):

- Her kutunun üstte üç girişi vardır: $a_i$, $b_i$ ve ödünç girişi $B_{gi}$.
- Her kutunun altta iki çıkışı vardır: ödünç çıkışı $B_i$ ve fark çıkışı $F_i$.
- En sağdaki (en düşük anlamlı) kutuda $B_{g0} = 0$'dır.
- $B_0$ çıkışı bir soldaki kutunun $B_{g1}$ girişine, $B_1$ çıkışı $B_{g2}$'ye, $B_2$ çıkışı $B_{g3}$'e bağlanır; en soldaki kutunun $B_3$ çıkışı dışarı verilir.

Hoca bu zincirin, bir basamaktan ödünç alındığında komşu basamağa iki tabanında bir değer geçmesini ifade ettiğini söyler.

### 2.3 Tam toplayıcılarla toplayıcı-çıkarıcı

Derste daha önce, yalnız tam toplayıcılar kullanarak hem toplama hem çıkarma yapan bir devre de kurulmuştu. İkinci sayının her biti ($B_0$, ...) bir XOR kapısından geçer ve XOR'un diğer girişine $M$ biti bağlanır. Toplama işleminde sayılar doğrudan tam toplayıcılarda toplanır. Çıkarma işleminde ikinci sayının tümleyeni alınır, ilk sayıyla toplanır ve elde girişinden $+1$ verilir; böylece $A + \bar B + 1$ hesaplanır, bu da $A - B$'dir.

> **Ek bilgi (derste anlatılmadı):** XOR kapısında $B \oplus 0 = B$ ve $B \oplus 1 = \bar B$ olduğu için $M = 0$ toplama, $M = 1$ çıkarma işlemini seçer. Aynı $M$ biti ilk tam toplayıcının elde girişine de bağlanırsa çıkarmadaki $+1$ kendiliğinden eklenir ve $\bar B + 1$, $B$'nin ikiye tümleyeni olur.

## 3. Enable (etkinleştirme) ucu

### 3.1 Enable ve disable

Kod çözücü, kodlayıcı ve çoğullayıcı gibi kombinasyonel entegrelerin çoğunda bir enable ucu bulunur. Bu uca verilen değer, entegrenin çalışıp çalışmayacağını belirler. Hoca bu uçla çok iş yapılacağını söyleyerek üzerinde ayrıca durur.

Slayttaki tanımlar şöyledir (ekrandan, 00:15:00):

- Enabling, bir giriş sinyalinin çıkışa geçmesine izin verir.
- Disabling, giriş sinyalinin çıkışa geçmesini engeller ve çıkışa sabit bir değer koyar.
- Disable durumundaki çıkış değeri Hi-Z (üç durumlu tamponlar ve iletim kapılarında olduğu gibi), 0 ya da 1 olabilir.

### 3.2 VE kapısıyla enable: disable iken çıkış 0

Slaytın (a) devresinde bir VE kapısının girişlerinden birine $X$, diğerine $EN$ bağlıdır; çıkış $F = X \cdot EN$'dir. $EN = 0$ verilirse $X$ ne olursa olsun $F = 0$ olur; $X$ dışarıya hiç aktarılmaz, yani entegre çalıştırılmaz. $EN = 1$ verilirse $X = 0$ iken $1 \cdot 0 = 0$, $X = 1$ iken $1 \cdot 1 = 1$ olur; yani $F = X$. Hoca bunu "enable sıfırsa maskeleme yapılır" diye özetler.

| $EN$ | $X$ | $F$ (VE, a) |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

### 3.3 VEYA kapısıyla enable: disable iken çıkış 1

Slaytın (b) devresinde $EN$ önce bir değil kapısından geçer, sonra $X$ ile birlikte bir VEYA kapısına girer: $F = X + \overline{EN}$ (ekrandan, 00:15:00). Hoca burada durumu "tam ters düşünmek" gerektiğini söyler: VEYA kapısında $F$'nin $X$'e eşit olabilmesi için diğer girişin 0 olması gerekir, çünkü diğer giriş 1 olduğu anda $F$ doğrudan 1 olur.

- $EN = 0$ ise değil kapısının çıkışı 1 olur, VEYA'nın çıkışı $X$'ten bağımsız olarak 1 olur; entegre çalışmaz.
- $EN = 1$ ise VEYA'ya 0 gelir ve $F = X$ olur.

| $EN$ | $X$ | $F$ (VEYA, b) |
|---|---|---|
| 0 | 0 | 1 |
| 0 | 1 | 1 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

İki devrede de entegreyi etkinleştirmek için $EN = 1$ verilir. Fark, disable durumundaki çıkıştadır: VE kapısında 0, VEYA kapısında 1 görülür. Yani VE kapısı için maskeleme değeri 0, VEYA kapısı için 1'dir. (Tablolar python ile kontrol edildi.)

> **Hocanın vurgusu:** Enable kafada "1 verince kesinlikle etkinleşir" diye kalmamalı. Bazı entegreler enable 0 iken çalışır, bazıları 1 iken. Amaç her zaman aynıdır: enable, entegrenin çalışıp çalışmadığını gösteren uçtur.

Slayttaki son madde "Enabling applications?" sorusudur; hoca enable'ın ileride farklı uygulamalarda kullanılacağını söyler.

## 4. Kod çözücüler (decoder)

### 4.1 Tanım ve adlandırma

Decoder "kod çözücü" demektir. Çözülen kod şudur: girişlere verilen ikilik bir sayının onluk karşılığı olan çıkış ucundan 1 bilgisi (ters çalışan türde 0 bilgisi) alınır, diğer uçlardan 0 (ters türde 1) alınır.

Örneğin üç girişli bir kod çözücüde çıkış sayısı $2^3 = 8$'dir. Girişe $111$ verilirse, sıfırdan sayıldığında yedinci uç, yani $D_7$ 1 olur.

> **Ders sonrası not:** Hoca önce "minimum" deyip sonra düzeltti, bir an da "3 üzeri 3" dedi; doğrusu $n$ girişli bir kod çözücünün $2^n$ çıkışı olduğudur ($3$ giriş için $2^3 = 8$).

Kod çözücüler "girişten çıkışa" adlandırılır: üç giriş ve sekiz çıkışlı bir kod çözücü "3'e 8" ya da "3 çarpı 8" kod çözücü, bir giriş ve iki çıkışlı olan "1'e 2" ya da "1 çarpı 2" kod çözücü diye anılır. Önce iç yapı gösterilir; ama sonunda, tam toplayıcı ve yarı toplayıcıda olduğu gibi, kod çözücü blok diyagramda bir kutu olarak kullanılacaktır.

### 4.2 1'e 2 kod çözücü

Hoca slayt üzerine bir giriş ve iki çıkışlı, içinde "1x2" yazan bir kutu çizer (ekrandan, 00:20:00). Giriş $A$ (altyazıda $I_0$), çıkışlar $D_0$ ve $D_1$'dir. Slayttaki doğruluk tablosu ve devre şöyledir:

| $A$ | $D_0$ | $D_1$ |
|---|---|---|
| 0 | 1 | 0 |
| 1 | 0 | 1 |

İç yapıda yalnız bir değil kapısı vardır: $D_0 = \bar A$, $D_1 = A$. $A = 0$ iken $D_1 = 0$, değil kapısının çıkışı $D_0 = 1$ olur; çünkü 0'ın onluk indisi olan uçtan 1 alınmalıdır. $A = 1$ iken $D_1$'den 1, $D_0$'dan 0 alınır.

### 4.3 2'ye 4 kod çözücü

İki girişli bir sistemde $2^2 = 4$ çıkış olmak zorundadır. Slayttaki doğruluk tablosu ve çıkış denklemleri (ekrandan, 00:25:00):

| $A_1$ | $A_0$ | $D_0$ | $D_1$ | $D_2$ | $D_3$ |
|---|---|---|---|---|---|
| 0 | 0 | 1 | 0 | 0 | 0 |
| 0 | 1 | 0 | 1 | 0 | 0 |
| 1 | 0 | 0 | 0 | 1 | 0 |
| 1 | 1 | 0 | 0 | 0 | 1 |

$$D_0 = \bar A_1 \bar A_0,\quad D_1 = \bar A_1 A_0,\quad D_2 = A_1 \bar A_0,\quad D_3 = A_1 A_0$$

İç yapıda $A_1$ ve $A_0$ ile değil kapılarından çıkan tümleyenleri dört VE kapısına dağıtılır. Hoca devreyi şöyle okur: $D_0$'ın 1 olması için iki girişin de 0 olması gerekir; ikisi de tümlenirse VE kapısına $1, 1$ gelir ve $D_0 = 1$ olur, diğer çıkışların hepsi 0 kalır. $01$ girişinde $A_1$'in tümleyeni ve $A_0$'ın kendisi alınır; yalnız bu durumda $D_1$'den 1 alınır, diğerlerinden 0. Slayttaki notta 2'ye 4 kod çözücünün iki tane 1'e 2 kod çözücü ve dört VE kapısından oluştuğu belirtilir. Hoca değil kapılarının burada, bir önceki örnekteki gibi, VE kapılarını bir bakıma "enable ettiğini" söyler.

Hoca bir kez daha hatırlatır: burada seçilen çıkış 1, diğerleri 0'dır; ama tersi çalışan, yani seçilen çıkıştan 0, diğerlerinden 1 veren kod çözücüler de vardır. Bu ayrım bölüm 5'te blok diyagram üzerinde anlatılır.

### 4.4 Kod çözücüyü genişletme: 3'e 8 kod çözücü

Kod çözücüler genişletilebilir (expansion). Hoca "1'e 2 kod çözücüler kullanarak 3'e 8 kod çözücü üretilebilir mi?" diye sorar ve cevabı evettir: 2'ye 4 kod çözücünün zaten 1'e 2 kod çözücülerden ve VE kapılarından kurulduğu görülmüştü. Aynı yöntem bir katman daha uygulanır.

Örnek olarak bir 2'ye 4 kod çözücü ile bir 1'e 2 kod çözücüden 3'e 8 kod çözücü kurulur. 3'e 8 kod çözücüde üç giriş ($A_2A_1A_0$) ve $2^3 = 8$ çıkış vardır. Yapı şöyledir:

- $A_1$ ve $A_0$, dört VE kapısı ve değil kapılarıyla bir 2'ye 4 kod çözücü oluşturur.
- Bu dört çıkış, sekiz VE kapısına gider. Üstteki dört VE kapısı $\bar A_2$ ile, alttaki dört VE kapısı $A_2$ ile sürülür (en anlamlı bit bir değil kapısıyla ikinci katmanı enable etmek için kullanılır).
- $A_2 = 0$ olduğu sürece 2'ye 4 kod çözücünün çıkışları üstteki dörtlüye ($D_0$-$D_3$) yansır; $A_2 = 1$ olunca üst dörtlü çalışmaz, aynı örüntü alttaki dörtlüye ($D_4$-$D_7$) kayar.

$$D_i = \bar A_2 \cdot d_i,\qquad D_{i+4} = A_2 \cdot d_i \qquad (i = 0,1,2,3)$$

Burada $d_i$, 2'ye 4 kod çözücünün $i$. çıkışıdır. (Gösterim notu yazan tarafından eklendi; yapı derste sözlü anlatıldı ve sekiz giriş için python ile doğrulandı.)

<!-- BELİRSİZ: 3'e 8 genişletme slaytı karelerde yok; yukarıdaki yapı altyazıdaki anlatımdan kuruldu -->

Hoca iki giriş örneği verir; çözümleri Örnek Sorular bölümündedir: $011$ girişinde yalnız $D_3$, $100$ girişinde yalnız $D_4$ 1 olur. $100$ örneğinde, enable katmanı kaldırılsaydı 2'ye 4 kod çözücünün "$00$" çıkışı yüzünden hem $D_0$ hem $D_4$ 1 olurdu; $A_2$ ve tümleyeniyle yapılan enable bunu engeller.

## 5. Enable uçlu kod çözücüler ve bubble gösterimi

### 5.1 Enable uçlu 2'ye 4 kod çözücü

Kod çözücü entegrelerinde de kod çözme kısmının dışında bir enable ucu bulunur. Slayttaki genel ifade şudur: çıkışlara $m$ tane enable devresi eklenir (ekrandan, 00:30:00). Hoca slayt üzerine iki giriş ($A_0$, $A_1$), dört çıkış ve altta bir "En" ucu olan bir kutu çizer. Bubble'sız bu kod çözücünün doğruluk tablosu:

| $EN$ | $A_1$ | $A_0$ | $D_0$ | $D_1$ | $D_2$ | $D_3$ |
|---|---|---|---|---|---|---|
| 0 | X | X | 0 | 0 | 0 | 0 |
| 1 | 0 | 0 | 1 | 0 | 0 | 0 |
| 1 | 0 | 1 | 0 | 1 | 0 | 0 |
| 1 | 1 | 0 | 0 | 0 | 1 | 0 |
| 1 | 1 | 1 | 0 | 0 | 0 | 1 |

$EN = 0$ iken girişlerde ne olursa olsun ($X$, önemsiz) bütün çıkışlar 0'dır; entegre çalışmaz. $EN = 1$ iken bölüm 4.3'teki tablo geçerlidir. Hoca iç yapıda enable'ın 1'de aktif olduğunun zaten belli olduğunu söyler, çünkü VE kapıları ancak bir girişleri 1 iken diğer girişlerindeki değeri çıkışa yansıtır.

### 5.2 Enable ucunda bubble: sıfırda aktif

Hoca en çok karıştırılan noktalardan birinin bu olduğunu söyler. Aynı kutu çizilir ama "En" ucuna küçük bir yuvarlak (bubble) konur (ekrandan, 00:30:00). Bubble'sız enable 1'de aktif, bubble'lı enable 0'da aktif demektir. Doğruluk tablosu buna göre tamamen değişir: bubble'lı kod çözücü $EN = 1$ iken çalışmaz, $EN = 0$ iken çalışır.

### 5.3 Çıkışlarda bubble: seçilen çıkış 0

Üçüncü bir gösterimde hem enable ucunda bubble vardır (sıfırda aktif) hem de çıkışlarda bubble vardır. Bu kod çözücü $EN = 0$ verildiğinde çalışır, ama çalışma prensibi tam terstir: seçilen çıkıştan 0, diğer çıkışlardan 1 alınır. Hoca örnek olarak girişe $A_1A_0 = 10$ verir (önce giriş sırasını karıştırıp düzeltir). Normalde $D_2$'den 1, diğerlerinden 0 alınması gerekirdi; çıkışlarda bubble olduğu için $D_2$'den 0, $D_0$, $D_1$, $D_3$'ten 1 alınır. Bu kod çözücünün doğruluk tablosunda, normal tablodaki 1'lerin yerine 0, diğer her yerde 1 bulunur ve enable bubble'lı olduğu için tablo $EN = 0$ satırlarında yazılır.

| $\overline{EN}$ | $A_1$ | $A_0$ | $\overline{D_0}$ | $\overline{D_1}$ | $\overline{D_2}$ | $\overline{D_3}$ |
|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 1 | 1 | 1 |
| 0 | 0 | 1 | 1 | 0 | 1 | 1 |
| 0 | 1 | 0 | 1 | 1 | 0 | 1 |
| 0 | 1 | 1 | 1 | 1 | 1 | 0 |

<!-- BELİRSİZ: bu tablo tahtada çizildi ama karelerde görünmüyor; satırlar altyazıdaki "buralar sıfır, diğer her taraf bir" anlatımından kuruldu, disable satırı derste açıkça söylenmedi -->

> **Ek bilgi (derste anlatılmadı):** Çıkışları sıfırda aktif bir kod çözücü disable edildiğinde genellikle bütün çıkışlar 1 olur, çünkü bu türde "hiçbir çıkış seçilmemiş" durumu 1'lerle gösterilir. 74x139 gibi yaygın 2'ye 4 kod çözücü entegreleri büyük olasılıkla bu biçimdedir.

> **Hocanın vurgusu:** Kod çözücü çizimlerindeki bubble'lar çok önemlidir. Çıkışlardaki bubble doğruluk tablosunda 0 mı 1 mi üretileceğini, enable'daki bubble entegrenin 0'da mı 1'de mi etkinleşeceğini gösterir. Bir kod çözücüden söz ederken blok diyagramdaki bubble'lara bakmak gerekir.

## 6. Kodlayıcılar (encoder)

### 6.1 Tanım

Kodlayıcı devresi kod çözücünün tersidir ve girişteki bilgiyi kodlamak için kullanılır. Hoca bu devrelerin üzerinden yüz yüze derste ayrıca geçileceğini söyleyip kısaca anlatır. En çok kullanılan örneklerden biri onluktan BCD'ye kodlayıcıdır: 0'dan 9'a kadar olan onluk girişler çıkışta dört bitlik BCD kodu olarak yazılır.

Kodlayıcılarda, kod çözücülerdeki gibi hazır bir "2'ye 4" ya da "3'e 8" entegre mantığı yoktur. Kodlayıcı genellikle probleme özgü olarak tasarlanır: adım adım doğruluk tablosu çıkarılır ve her çıkış biti için ayrı bir kapı devresi kurulur.

### 6.2 Onluktan BCD'ye kodlayıcı

Girişler $D_0$-$D_9$, çıkışlar $A_3A_2A_1A_0$'dır. Örneğin onluk 1'in BCD karşılığı $0001$'dir, yani $D_1$ yalnız $A_0$'da kullanılır; 2, $0010$ olduğu için yalnız $A_1$'de; 3, $0011$ olduğu için hem $A_1$ hem $A_0$'da kullanılır. Slayttaki kural: $D_i$ girişi, $i$'nin ikilik değerinde $A_j$ biti 1 ise $A_j$ denkleminde bir terimdir (ekrandan, 00:35:00). Denklemler:

$$A_3 = D_8 + D_9$$
$$A_2 = D_4 + D_5 + D_6 + D_7$$
$$A_1 = D_2 + D_3 + D_6 + D_7$$
$$A_0 = D_1 + D_3 + D_5 + D_7 + D_9$$

Her çıkış biti bu denkleme göre bir VEYA kapısıyla gerçeklenir. Denklemler 0-9 girişlerinin her biri için python ile kontrol edildi; her $D_i$ tam olarak $i$'nin BCD kodunu üretir.

Hoca başka bir kodlayıcı türü olarak öncelikli kodlayıcıyı (priority encoder) anar ve buna derste yeniden değinileceğini söyler.

## 7. Çoğullayıcılar (multiplexer)

### 7.1 Tanım

Çoğullayıcılar seçici entegrelerdir. Girişte birden fazla (2, 4, 8, 16) veri girişi, çıkışta ise yalnız bir çıkış vardır. "2'ye 1", "4'e 1", "8'e 1", "16'ya 1" çoğullayıcı diye adlandırılır. Amaç, girişlerden yalnız birini çıkışa aktarmaktır.

Veri girişlerinin yanında bir de seçme girişi ($S$) vardır; girişlerden hangisinin dışarı çıkacağını bu uç seçer. Hoca çoğullayıcının içinde bir bakıma kod çözücü yapısı bulunduğunu söyler.

### 7.2 2'ye 1 çoğullayıcı

İki veri girişi $I_0$ ve $I_1$, bir seçme girişi $S$ ve bir çıkış $Y$ vardır. $I_0$ ve $I_1$'de ne olduğu bilinmez; her biri 0 da olabilir 1 de, bu çoğullayıcıyı ilgilendirmez. $S = 0$ ise $I_0$'daki veri, $S = 1$ ise $I_1$'deki veri neyse o $Y$'ye çıkar. Denklemi:

$$Y = \bar S\, I_0 + S\, I_1$$

$S$'nin tümleyeni $I_0$ ile, $S$'nin kendisi $I_1$ ile birer VE kapısına girer ve iki VE kapısının çıkışı VEYA'lanır; böylece aynı anda yalnız $I_0$ ya da $I_1$ çıkar. İçinde bir 1'e 2 kod çözücü ve onu izleyen iki girişli VE-VEYA yapısı vardır. (Denklem python ile kontrol edildi.)

### 7.3 4'e 1 çoğullayıcı

4'e 1 çoğullayıcıda dört veri girişinden biri $S_1$ ve $S_0$ seçme uçlarıyla seçilir. Slayttaki devre iki bloktan oluşur (ekrandan, 00:40:00):

- "Decoder" bloğu: $S_1$ ve $S_0$ ile değil kapılarından çıkan tümleyenleri dört VE kapısına dağıtılır. Bu, bölüm 4.3'teki 2'ye 4 kod çözücünün aynısıdır.
- "4 x 2 AND-OR" bloğu: kod çözücünün her çıkışı bir veri girişiyle ($I_0$, $I_1$, $I_2$, $I_3$) iki girişli bir VE kapısında birleşir; dört VE kapısının çıkışı tek bir VEYA kapısına girer ve çıkış $Y$ olur.

$$Y = \bar S_1 \bar S_0 I_0 + \bar S_1 S_0 I_1 + S_1 \bar S_0 I_2 + S_1 S_0 I_3$$

(Denklem, slayttaki devreden okunarak yazıldı.)

$S_1S_0 = 00$ verildiğinde kod çözücünün yalnız ilk çıkışı 1 olur; bu, ilk VE kapısında yalnız $I_0$'ı aktif eder. Diğer VE kapıları 0 verdiği için maskelenir ve çıkışa geçemez. Sonuçta $I_0$'ın verisi neyse $Y$ odur. Sekiz girişli bir çoğullayıcıda sekiz girişten birini seçmek için üç seçme ucu gerekir; dolayısıyla içinde bir 3'e 8 kod çözücü bulunur.

### 7.4 Demultiplexer

Demultiplexer'ın çoğullayıcının tersi olduğu söylenir; ayrıntısına sonra değinileceği belirtilir.

## 8. Kod çözücü ile çoğullayıcı farkı

Hoca bu iki entegrenin en çok karıştırılan entegreler olduğunu söyler ve farkı birkaç kez tekrarlar:

- Kod çözücüde girişteki ikilik sayı "çözülür": sayının onluk karşılığı olan çıkış ucundan, kod çözücünün türüne göre 1 (bubble yoksa) ya da 0 (bubble varsa) alınır. Çıkışta sabit bir 0 ya da 1 görülür.
- Çoğullayıcıda ise girişteki birden çok veriden seçme uçlarıyla seçilen biri, değeri ne ise, doğrudan çıkışa aktarılır. Çoğullayıcı "0 ya da 1 almak" demek değildir.
- Çoğullayıcının içinde zaten bir kod çözücü vardır; çoğullayıcının kod çözücüden fazlası, seçilen girişin verisini çıkışa taşımasıdır.

Hoca dersin sonunda şöyle bir ayrım da yapar: kodlayıcı çözümleri, kombinasyonel devrelerde adım adım yapılan işlemlerle (değişkenleri belirleme, doğruluk tablosu, $F$ fonksiyonunu çıkarma, Karnaugh ile sadeleştirme, lojik devreye dökme) yapılır. Kod çözücü ve çoğullayıcı ise hazır entegrelerdir.

> **Hocanın vurgusu:** Çoğullayıcılar ve kod çözücüler kesinlikle öğrenilmeli. Bu iki yapı üzerinde ileride örneklerle durulacak.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:12:30; devre ekrandan, 00:15:00): Bir VE kapısının girişlerine $X$ ve $EN$, bir VEYA kapısının girişlerine $X$ ve $\overline{EN}$ bağlanmıştır. $EN = 0$ ve $EN = 1$ için iki devrenin çıkışı $F$ nedir?

> **Çözüm:** VE devresinde $F = X \cdot EN$: $EN = 0$ iken $F = 0$, $EN = 1$ iken $F = X$. VEYA devresinde $F = X + \overline{EN}$: $EN = 0$ iken $F = 1$, $EN = 1$ iken $F = X$. İkisi de $EN = 1$'de etkindir; disable iken VE çıkışı 0, VEYA çıkışı 1'dir.

**Soru 2** (derste sözlü, 00:24:25): 1'e 2 kod çözücüler kullanarak 3'e 8 kod çözücü üretilebilir mi?

> **Çözüm:** Evet. İki tane 1'e 2 kod çözücü ve dört VE kapısıyla 2'ye 4 kod çözücü kurulur; 2'ye 4 kod çözücünün dört çıkışı, bir 1'e 2 kod çözücü gibi davranan $A_2$ / $\bar A_2$ çiftiyle sürülen sekiz VE kapısına bağlanarak 3'e 8 kod çözücü elde edilir (bölüm 4.4).

**Soru 3** (derste sözlü, 00:25:30 ve 00:26:52): Bölüm 4.4'teki 3'e 8 kod çözücüye $A_2A_1A_0 = 011$ ve $100$ verildiğinde hangi çıkışlar 1 olur?

> **Çözüm:** $011 = 3$ olduğu için yalnız $D_3 = 1$, diğerleri 0'dır. $100$ girişinde 2'ye 4 kod çözücü "$00$" çıkışını seçer; $A_2 = 1$ olduğu için üst dörtlü disable, alt dörtlü enable olur ve yalnız $D_4 = 1$ olur. Enable katmanı olmasaydı $D_0$ ve $D_4$ birlikte 1 olurdu.

**Soru 4** (derste sözlü, 00:31:05): Enable ucu sıfırda aktif ve çıkışları bubble'lı bir 2'ye 4 kod çözücüye $EN = 0$, $A_1A_0 = 10$ verilirse çıkışlar ne olur?

> **Çözüm:** Entegre $EN = 0$'da etkindir. $10 = 2$ olduğu için normalde $D_2 = 1$ olurdu; çıkışlar bubble'lı olduğundan $D_2 = 0$, $D_0 = D_1 = D_3 = 1$ olur.

**Soru 5** (derste sözlü, 00:40:07): Sekiz girişli bir çoğullayıcıda kaç seçme ucu gerekir?

> **Çözüm:** $2^3 = 8$ olduğu için üç seçme ucu gerekir; çoğullayıcının içinde bir 3'e 8 kod çözücü bulunur.

## Dersin Toparlaması

Bu derste kombinasyonel devrelerin ve aritmetik devrelerin (yarı/tam toplayıcı, yarı/tam çıkarıcı, toplayıcı-çıkarıcı) kısa tekrarından sonra veri aktarımında kullanılan özel kombinasyonel devrelere geçildi. Önce enable ucunun mantığı VE ve VEYA kapılarıyla gösterildi: enable entegrenin çalışıp çalışmadığını belirler ve disable durumundaki çıkış devreye göre 0 ya da 1 olabilir. Ardından kod çözücülerin tanımı, 1'e 2 ve 2'ye 4 kod çözücülerin iç yapısı, 3'e 8 kod çözücüye genişletme, enable uçlu kod çözücü tablosu ve bubble gösterimlerinin anlamı işlendi. Onluktan BCD'ye kodlayıcının denklemleri verildi; çoğullayıcının seçici bir entegre olduğu, 2'ye 1 ve 4'e 1 çoğullayıcıların içinde bir kod çözücü ile bir VE-VEYA yapısı bulunduğu gösterildi.

Dersin temel mesajı kod çözücü ile çoğullayıcı arasındaki farktır: kod çözücü girişteki sayıyı çözüp seçilen çıkıştan sabit bir 0 ya da 1 verir, çoğullayıcı ise seçilen girişin verisini olduğu gibi çıkışa aktarır. Kod çözücü ve çoğullayıcı üzerinde sonraki derslerde örneklerle durulacağı; öncelikli kodlayıcı ve demultiplexer'a da yeniden değinileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
