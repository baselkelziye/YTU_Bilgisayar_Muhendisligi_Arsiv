# Ders 6 Genişletilmiş Notu: Kombinezonsal Devre Tasarımı, Toplayıcı ve Çıkarıcı Devreler, Seçiciler ve Dağıtıcılar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kombinezonsal ve Ardışıl Devreler
- 2. Kombinezonsal Devre Tasarımının Adımları
- 3. Örnek 1: İki Girişli Eşitlik Devresi
- 4. Örnek 2: İki Bitlik Genlik Karşılaştırıcı
- 5. Kombinezonsal Tümleşik Devreler
- 6. Yarı Toplayıcı ve Tam Toplayıcı
- 7. Dört Bitlik Paralel Toplayıcı
- 8. Yarı Çıkarıcı ve Tam Çıkarıcı
- 9. Dört Bitlik Toplama-Çıkarma Devresi
- 10. Seçiciler (Multiplexer)
- 11. Dağıtıcılar (Demultiplexer)
- Örnek Sorular

## 1. Kombinezonsal ve Ardışıl Devreler

Önceki derslerde kapılar, Boole cebri ve indirgeme yöntemleri öğrenildi. Bu dersten itibaren bu kapılarla belirli bir görevi yapan devreler tasarlanır. Devre, girişleri $x_1 \ldots x_n$ ve çıkışları $y_1 \ldots y_m$ olan bir kara kutu olarak düşünülür. Görev iki sayıyı karşılaştırmak, dört basamaklı sayıları toplamak gibi bir iş olabilir; amaç kutunun içini kapılarla doldurmaktır.

Sayısal devreler iki türe ayrılır:

- **Kombinezonsal devreler:** $t$ anındaki çıkış $y_i(t)$ yalnız $t$ anındaki girişlere $x_i(t)$ bağlıdır. Devrede hafıza yoktur; çıkış anında üretilir. Bu yüzden bunlara **statik** ya da **belleksiz** devre de denir.
- **Ardışıl (sequential) devreler:** Çıkış, girişlerle birlikte devrede saklanan durumlara (geçmiş değerlere) de bağlıdır. Devrede bir hafıza vardır.

Hoca tek bir kapıyı örnek verdi: iki girişli bir AND kapısında $z(t) = a(t)\cdot b(t)$'dir; çıkış yalnız o andaki iki girişin çarpımıdır, hiçbir hafıza yapısı yoktur (ekrandan, 00:15:00). Kombinezonsal devreler AND, OR, NAND, NOR, XOR, XNOR gibi standart kapılarla kurulur. Bu dersin tamamı kombinezonsal devreler üzerinedir.

## 2. Kombinezonsal Devre Tasarımının Adımları

Tasarım şu adımlarla yapılır (ekrandan, 00:15:00):

1. **Problem tanıtımı:** Girdiler ne, çıktılar ne, kutu ne yapacak? Örneğin "4 bitlik iki sayıyı karşılaştır".
2. **Giriş ve çıkış değişkenleri:** $x_i(t)$ ve $y_i(t)$ değişkenlerinin sayısı belirlenir ve adlandırılır.
3. **Doğruluk tablosu:** Girişlerin bütün kombinasyonları için çıkışlar yazılır.
4. **İndirgeme:** Her çıkışın lojik fonksiyonu bilinen yöntemlerden biriyle (görüşe dayalı Boole cebri, Karnaugh haritası, Quine-McCluskey) olabildiğince basitleştirilir; amaç maliyeti en düşük (cost-effective) çözümdür.
5. **Kapı seçimi ve düzenleme:** Kullanılacak devre elemanları belirlenir. Tek tip kapı kullanılacaksa indirgenmiş ifade yeniden düzenlenir. Önceki derste konuşulduğu gibi ne kadar tek tip kapıya inilirse bir çipin içindeki kapılardan o kadar çok yararlanılır.
6. **Lojik şema:** Devrenin lojik şeması çizilir.

## 3. Örnek 1: İki Girişli Eşitlik Devresi

**Problem:** İki girişli, bir çıkışlı bir devre tasarlanacak. Girişler birbirine eşitse çıkış lojik 1, farklıysa lojik 0 olacak.

Girişler $x_1$, $x_2$, çıkış $Z$'dir. Doğruluk tablosu:

| $x_1$ | $x_2$ | $Z$ |
|---|---|---|
| 0 | 0 | 1 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

Karnaugh haritasında iki 1 komşu değildir, her biri tek başına alınır:

$$Z = \bar{x}_1\bar{x}_2 + x_1x_2$$

Bu devre iki türlü kurulabilir:

- $x_1$ ve $x_2$ birer NOT kapısından geçirilip AND'lenir; $x_1$ ile $x_2$ de ayrıca AND'lenir; iki AND çıkışı bir OR kapısında birleşir.
- Elde XNOR elemanı varsa tek bir XNOR kapısı yeterlidir.

Hangisinin seçileceği maliyete bağlıdır: üç farklı tipte elemanın toplam maliyeti ile bir XNOR'un maliyeti karşılaştırılır, ucuz olan kullanılır.

## 4. Örnek 2: İki Bitlik Genlik Karşılaştırıcı

**Problem:** İki bitlik iki sayı $A = a_1a_0$ ve $B = b_1b_0$ veriliyor. Sayıların eşit, büyük ya da küçük olmasına göre çıkış veren iki bitlik genlik karşılaştırıcıyı tasarlayınız (ekrandan, 00:30:00).

Kara kutunun dört girişi ($a_1, a_0, b_1, b_0$) ve üç çıkışı vardır:

- $A = B \Rightarrow Z_2 = 1$; $Z_1, Z_3 = 0$
- $A > B \Rightarrow Z_1 = 1$; $Z_2, Z_3 = 0$
- $A < B \Rightarrow Z_3 = 1$; $Z_1, Z_2 = 0$

$a_1$ ve $b_1$ en anlamlı bit (MSB), $a_0$ ve $b_0$ en az anlamlı bittir (LSB). "Genlik" ile kastedilen, sayının sayısal değeridir: 00→0, 01→1, 10→2, 11→3. Örneğin 3, 0'dan, 1'den ve 2'den büyüktür.

> **Ders sonrası not:** Hoca anlatırken bir yerde "01'in sayı değeri 2" dedi (00:26:11); doğrusu 10'un değeri 2'dir. Ekrandaki listede de 10→2 yazılıdır.

### 4.1 Doğruluk tablosu

Hoca tabloyu yazarken $a_1a_0$ sabitken $b_1b_0$'ın 00'dan 11'e değiştiğine dikkat çekti; bu yüzden tablo dört satırlık dört bloğa ayrılır ve sayılar zaten sıralı gider. Tablo (python ile kontrol edildi):

| $a_1a_0$ | $b_1b_0$ | $Z_1$ ($A>B$) | $Z_2$ ($A=B$) | $Z_3$ ($A<B$) |
|---|---|---|---|---|
| 00 | 00 | 0 | 1 | 0 |
| 00 | 01 | 0 | 0 | 1 |
| 00 | 10 | 0 | 0 | 1 |
| 00 | 11 | 0 | 0 | 1 |
| 01 | 00 | 1 | 0 | 0 |
| 01 | 01 | 0 | 1 | 0 |
| 01 | 10 | 0 | 0 | 1 |
| 01 | 11 | 0 | 0 | 1 |
| 10 | 00 | 1 | 0 | 0 |
| 10 | 01 | 1 | 0 | 0 |
| 10 | 10 | 0 | 1 | 0 |
| 10 | 11 | 0 | 0 | 1 |
| 11 | 00 | 1 | 0 | 0 |
| 11 | 01 | 1 | 0 | 0 |
| 11 | 10 | 1 | 0 | 0 |
| 11 | 11 | 0 | 1 | 0 |

Eşitlik satırları 0000, 0101, 1010 ve 1111'dir. Her bloğun ilk satırlarında $A$ küçük kaldığı sürece $Z_3$, $A$ büyük olduğunda $Z_1$ 1 olur.

### 4.2 Karnaugh haritaları ve ifadeler

Üç çıkış için üç ayrı Karnaugh haritası gerekir. $Z_1$ haritasında sütunlar $a_1a_0$, satırlar $b_1b_0$'dır. Hoca $Z_1$ sütununu tablodan haritaya tek tek taşıdı. En büyük komşuluk, $a_1=1$ ve $b_1=0$ olan dörtlüdür; kalan 1'ler iki ikiliyle kapatılır (ekrandan, 00:35:00):

$$Z_1 = a_1\bar{b}_1 + a_0\bar{b}_1\bar{b}_0 + a_1a_0\bar{b}_0$$

$Z_2$ haritasında 1'ler birbirine komşu olmayan dört hücrededir, ifade dört mintermin toplamı olarak kalır:

$$Z_2 = \bar{a}_1\bar{a}_0\bar{b}_1\bar{b}_0 + \bar{a}_1a_0\bar{b}_1b_0 + a_1a_0b_1b_0 + a_1\bar{a}_0b_1\bar{b}_0$$

$Z_3$, $Z_1$'in $A$ ile $B$ yer değiştirmiş hâlidir:

$$Z_3 = \bar{a}_1b_1 + \bar{a}_1\bar{a}_0b_0 + \bar{a}_0b_1b_0$$

Üç ifade de bütün 16 giriş için python ile doğrulandı.

<!-- BELİRSİZ: Z2 ve Z3 haritalarının anlatıldığı 00:32-00:35 arası altyazıda Whisper tekrarıyla kayboldu; Z2 ve Z3 ifadeleri yalnız ekrandan (00:35:00) alındı. -->

### 4.3 Devre

Kutunun içine $Z_1$ için üç AND ve bir OR çizildi: $a_1$ ile $\bar{b}_1$, $a_0$ ile $\bar{b}_1\bar{b}_0$, $a_1a_0$ ile $\bar{b}_0$ AND'lenip OR'lanır (ekrandan, 00:35:00). $Z_2$ ve $Z_3$ aynı mantıkla kurulur; hoca bunları çizmedi.

## 5. Kombinezonsal Tümleşik Devreler

Önceki örneklerde problem tanımına göre kutunun içi baştan tasarlandı. Sık karşılaşılan problemler için önceden tasarlanmış devreler hazır çip olarak satılır. Hoca bunu bir programlama dilindeki kütüphaneye benzetti: kütüphanede "topla" gibi bir fonksiyon vardır, içinde integer, double, float gibi türlere göre ayrı işlemler tanımlıdır; kullanıcı içini yazmadan çağırır. Hazır çipler de bu tür hazır fonksiyonlardır.

Sırayla işlenecek bloklar (ekrandan, 00:40:00):

1. Aritmetik toplama ve çıkarma devreleri: yarı toplayıcı, tam toplayıcı, yarı çıkarıcı, tam çıkarıcı, toplama ve çıkarmayı birlikte yapan devre.
2. Seçiciler (multiplexer, MUX).
3. Dağıtıcılar (demultiplexer, DEMUX).
4. Kod çözücüler ve kodlayıcılar (decoder/encoder).
5. Aritmetik lojik birim (ALU).
6. Yedi parçalı gösterge (seven segment display): sayıların LED'lerle oluşturulduğu göstergelerdir; içindeki devre hangi LED'lerin yanacağını belirler.

## 6. Yarı Toplayıcı ve Tam Toplayıcı

### 6.1 Yarı toplayıcı (half adder)

Yarı toplayıcı iki tek bitlik sayıyı ($a$, $b$) toplar. İki girişi ve iki çıkışı vardır: toplam ($T$) ve elde ($E$). Elde yalnız çıkış olarak vardır; önceki basamaktan elde girişi almadığı için "yarı" toplayıcı denir.

| $a$ | $b$ | $T$ | $E$ |
|---|---|---|---|
| 0 | 0 | 0 | 0 |
| 0 | 1 | 1 | 0 |
| 1 | 0 | 1 | 0 |
| 1 | 1 | 0 | 1 |

$T$ için Karnaugh haritasından $T = a\bar{b} + \bar{a}b = a \oplus b$ bulunur. $E$ yalnız 11 satırında 1'dir; bu bir AND'dir: $E = ab$. Yarı toplayıcının içinde bir XOR ve bir AND vardır (ekrandan, 00:45:00).

### 6.2 Tam toplayıcı (full adder)

Sayılar toplanırken bir basamakta oluşan elde yan basamağa aktarılır ve oradaki toplama katılır. Bu yüzden gerçek bir basamakta üç bit toplanır: $a$, $b$ ve elde girişi $E_g$. Bunu tam toplayıcı yapar. Tablo $E_g=0$ ve $E_g=1$ diye iki bloğa ayrılır (ekrandan, 00:50:00):

| $E_g$ | $a$ | $b$ | $T$ | $E$ |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 |
| 0 | 0 | 1 | 1 | 0 |
| 0 | 1 | 0 | 1 | 0 |
| 0 | 1 | 1 | 0 | 1 |
| 1 | 0 | 0 | 1 | 0 |
| 1 | 0 | 1 | 0 | 1 |
| 1 | 1 | 0 | 0 | 1 |
| 1 | 1 | 1 | 1 | 1 |

Üç bitin toplamı 1 ya da 3 olduğunda $T=1$, en az iki bit 1 olduğunda $E=1$'dir.

**Soru:** Bir öğrenci $T$ haritasının üst satırında bir hata olduğunu söyledi. **Cevap:** Hoca kontrol etti, haritaya yanlış yerleştirilen hücreleri düzeltti. Doğru $T$ haritasında 1'ler dama tahtası gibi dağılır ve hiçbiri komşu değildir.

Sonuçlar (ekrandan, 00:55:00):

$$T = a \oplus b \oplus E_g$$

$$E = ab + E_g(a + b)$$

$E$ haritasında üç ikili komşuluk vardır; hoca bunları $ab$ ve $E_g(a+b)$ biçiminde topladı. Devrede $T$ üç girişli bir XOR'dan çıkar. $E$ için $a$ ile $b$ AND'lenir; ayrıca $a$ ile $b$ OR'lanıp $E_g$ ile AND'lenir; iki sonuç OR'lanır.

### 6.3 İki yarı toplayıcıyla tam toplayıcı

**Soru (derste soruldu):** İki yarı toplayıcı kullanarak bir tam toplayıcı oluşturulabilir mi?

Evet (ekrandan, 00:55:00):

- Birinci yarı toplayıcı (YT1) $a$ ile $b$'yi toplar; bir toplam ve bir elde verir.
- İkinci yarı toplayıcı (YT2), YT1'in toplamını $E_g$ ile toplar; çıkışı sistemin toplamı $T$'dir.
- İki yarı toplayıcının eldeleri bir OR kapısında birleşir ve sistemin eldesi $E$'yi verir.

Yarı toplayıcılar kutu olarak gösterilse de her birinin içinde bir XOR ve bir AND vardır. Hoca iki yapının (doğrudan tam toplayıcı ve iki yarı toplayıcılı tam toplayıcı) bir simülasyon programında kurulup aynı girişlere aynı çıkışları verdiğinin gösterilmesini istedi.

> **Ek bilgi (derste anlatılmadı):** İkinci yapıda $T = (a\oplus b)\oplus E_g$ ve $E = ab + E_g(a\oplus b)$ olur. $E_g(a\oplus b)$ ile $E_g(a+b)$ farklı ifadelerdir, ama $ab$ terimiyle OR'landıklarında aynı fonksiyonu verirler; çünkü $a+b$ ile $a\oplus b$ yalnız $a=b=1$'de ayrılır ve o durumda $ab=1$ zaten çıkışı 1 yapar.

## 7. Dört Bitlik Paralel Toplayıcı

**Örnek:** Dört bitlik iki sayının toplamını bulan paralel toplayıcı devresini tam toplayıcılar kullanarak tasarlayınız (ekrandan, 01:00:00).

Yarı ve tam toplayıcı bir bitliktir; dört bit için dört tam toplayıcı ($TT_0$–$TT_3$) kullanılır. Yapılan işlem kâğıt üzerindeki toplamanın aynısıdır:

```text
      b3 b2 b1 b0
  +   a3 a2 a1 a0
  ---------------
  E3  T3 T2 T1 T0
```

- $TT_0$ en düşük ağırlıklı bittir. Altında başka basamak olmadığı için elde girişi $E_{g0} = 0$'dır. $a_0$, $b_0$ ve $E_{g0}$ toplanır, $T_0$ ve $E_0$ çıkar.
- $E_0$, $TT_1$'in elde girişine gider; $a_1$, $b_1$ ile toplanır, $T_1$ ve $E_1$ çıkar.
- $E_1$, $TT_2$'nin elde girişine; $E_2$, $TT_3$'ün elde girişine gider.
- $TT_3$'ün eldesi $E_3$, iki sayının genel eldesidir.

Hoca ayrıca devrenin simülasyonda nasıl denenebileceğini anlattı: girişlere 0/1 anahtarları (switch), çıkışlara LED'ler takılır; anahtarlarla sayılar bit bit verilir, LED'lerin yanıp yanmamasından sonuç okunur.

## 8. Yarı Çıkarıcı ve Tam Çıkarıcı

### 8.1 Yarı çıkarıcı

Yarı çıkarıcı $a - b$ işlemini yapar; o basamaktan daha önce borç alınmamış gibi düşünülür. Çıkışlar fark ($F$) ve borçtur ($B$).

Hoca borcu ondalık bir örnekle hatırlattı: $25 - 17$ işleminde 5'ten 7 çıkmaz, yandan borç alınır; 15'ten 7 çıkar, 8 kalır (ekrandan, 01:25:00). İkilik tabanda alınan borcun değeri 2'dir.

| $a$ | $b$ | $F$ | $B$ |
|---|---|---|---|
| 0 | 0 | 0 | 0 |
| 0 | 1 | 1 | 1 |
| 1 | 0 | 1 | 0 |
| 1 | 1 | 0 | 0 |

- $0-0$: fark 0, borç yok.
- $0-1$: 0'dan 1 çıkmaz, borç alınır; $2-1=1$ kalır, borç 1.
- $1-0$: fark 1, borç yok.
- $1-1$: fark 0, borç yok.

Buradan $F = a \oplus b$ ve $B = \bar{a}b$ bulunur. $\bar{a}b$ gösterilirken $a$ girişine bir NOT kapısı bağlamak yerine AND'in o girişine küçük bir daire konur; bu, o girişin tümlendiğini (0'da aktif olduğunu) gösterir (ekrandan, 01:25:00).

### 8.2 Tam çıkarıcı

Tam çıkarıcıda önceki basamağa daha önce borç verilip verilmediği de hesaba katılır; bu bilgi borç girişi $B_g$'dir (ekrandan, 01:25:00 ve 01:30:00):

| $a$ | $b$ | $B_g$ | $F$ | $B$ |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 |
| 0 | 0 | 1 | 1 | 1 |
| 0 | 1 | 0 | 1 | 1 |
| 0 | 1 | 1 | 0 | 1 |
| 1 | 0 | 0 | 1 | 0 |
| 1 | 0 | 1 | 0 | 0 |
| 1 | 1 | 0 | 0 | 0 |
| 1 | 1 | 1 | 1 | 1 |

Hoca satırları şöyle yorumladı: $a=0$ iken çıkarılacak bir şey varsa ($b$ ya da $B_g$) yandan borç alınır, o basamak 2 değerini alır ve gereken miktar 2'den çıkarılır. Örneğin son satırda $1-1$ yapılırken önceki basamağa borç da verilmişse ($B_g=1$), basamak 0 gibi düşünülür, yandan yeniden borç alınır; 2'den 1 çıkar, 1 kalır. Bu satırda fark 1, borç 1'dir.

Karnaugh haritalarından (ekrandan, 01:30:00):

$$F = a \oplus b \oplus B_g$$

$$B = \bar{a}b + \bar{a}B_g + bB_g$$

Devrede fark üç girişli bir XOR'dan çıkar. Borç için $\bar{a}b$, $\bar{a}B_g$ ve $bB_g$ terimleri üç AND kapısında (tümlenmiş girişli gösterimle) üretilir ve bir OR'da birleşir. Tablo ve ifadeler python ile doğrulandı.

### 8.3 Dört bitlik çıkarıcı

$a_3a_2a_1a_0 - b_3b_2b_1b_0$ işlemi dört tam çıkarıcıyla (TÇ$_0$–TÇ$_3$) yapılır (ekrandan, 01:35:00):

- TÇ$_0$'ın borç girişi $B_{g0} = 0$'dır; en düşük bitte daha önce borç alınmamıştır. $a_0$, $b_0$ girer, $F_0$ çıkar.
- TÇ$_0$ borç alırsa ($a_0$ küçükse) borç çıkışı $B_0$, TÇ$_1$'in borç girişine bağlanır. Aynı zincir TÇ$_2$ ve TÇ$_3$'e devam eder.
- Fark bitleri $F_0$–$F_3$'tür; son borç çıkışı $B_3$, sonucun bir borç gerektirip gerektirmediğini gösterir.

## 9. Dört Bitlik Toplama-Çıkarma Devresi

Bu kez hem toplama hem çıkarma yapan tek bir dört bitlik devre tasarlanır. Girişler $A$ ($a_3$–$a_0$) ve $B$ ($b_3$–$b_0$), çıkışlar sonuç bitleridir ($T_0$–$T_3$) ve devrenin toplama mı çıkarma mı yapacağını belirleyen bir seçim ucu $M$ vardır (ekrandan, 01:50:00).

### 9.1 Çıkarmanın toplamaya dönüştürülmesi

Hoca önceki derslerden ikiye tümleyeni (two's complement) hatırlattı: $A - B$ işlemi, $B$'nin bütün bitlerinin tersi alınıp 1 eklenerek elde edilen sayının $A$ ile toplanmasıdır:

$$A - B = A + (\bar{b}_3\bar{b}_2\bar{b}_1\bar{b}_0 + 1)$$

Demek ki yalnız tam toplayıcılarla çıkarma da yapılabilir; yeter ki çıkarmada $B$'nin tümleyeni alınsın ve 1 eklensin.

### 9.2 XOR'un seçimli tersleyici olarak kullanılması

XOR doğruluk tablosu incelendi (ekrandan, 01:50:00):

| $a$ | $b$ | $z$ |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Girişlerden biri 0 iken XOR diğer girişi aynen çıkışa verir; 1 iken diğer girişin tersini verir. Bu özellik bir anahtar gibi kullanılır.

### 9.3 Devre

- Her $b_i$, tam toplayıcıya girmeden önce bir XOR kapısından geçirilir. Bütün XOR'ların diğer girişleri birleştirilip $M$ ucuna bağlanır.
- $M$ ucu aynı zamanda $TT_0$'ın elde girişi $E_{g0}$'a bağlanır.
- Eldeler önceki gibi zincirlenir: $E_0 \to E_{g1}$, $E_1 \to E_{g2}$, $E_2 \to E_{g3}$; son elde $E_3$'tür.

Çalışma:

- **$M = 0$ (toplama):** XOR'lar $b_3, b_2, b_1, b_0$'ı aynen geçirir; $E_{g0} = 0$'dır. Devre düz $A + B$ toplaması yapar.
- **$M = 1$ (çıkarma):** XOR'lar $\bar{b}_3, \bar{b}_2, \bar{b}_1, \bar{b}_0$ verir. Yalnız tersini almak yetmez, 1 de eklenmelidir; $E_{g0} = M = 1$ olduğu için bu 1 en düşük basamağın elde girişinden otomatik olarak girer. Sonuç $A + \bar{B} + 1 = A - B$'dir.

> **Hocanın vurgusu:** Bu devrenin güzelliği, $M$ ucunun "bir taşla iki kuş" vurmasıdır: hem XOR'lar üzerinden $B$'nin değilini alır hem de elde girişinden 1 ekleyerek ikiye tümleyeni tamamlar.

Devre bütün 4 bitlik $A$, $B$ ve iki $M$ değeri için python ile benzetildi; sonuç modülo 16 olarak $A+B$ ve $A-B$ ile aynı çıktı.

> **Ek bilgi (derste anlatılmadı):** Çıkarmada $E_3 = 1$ çıkması, işaretsiz sayılarda $A \ge B$ olduğunu, $E_3 = 0$ ise $A < B$ olduğunu ve sonucun negatif bir sayının ikiye tümleyeni olarak okunması gerektiğini büyük olasılıkla gösterir.

## 10. Seçiciler (Multiplexer)

### 10.1 Tanım

Seçici (multiplexer, MUX) sayısal veri iletiminde birçok olası giriş yolundan birini seçip çıkışa veren özel bir kombinezonsal devredir (ekrandan, 01:55:00).

- Veri girişleri: $I_0 \ldots I_{2^n-1}$, toplam $2^n$ tane.
- Seçme uçları: $S_{n-1} \ldots S_0$, toplam $n$ tane.
- Tek çıkış: $Z$.

$n$ seçme ucuyla $2^n$ farklı durum oluşur; her durum bir girişi seçer. Bu yüzden MUX'lar "$2^n \times 1$ MUX" diye adlandırılır. Örneğin $n=3$ ise 8 giriş vardır ($8\times1$ MUX, seçme uçları $S_2S_1S_0$); $4\times1$ MUX'ta seçme uçları $S_1S_0$'dır.

Çalışma örneği ($n=3$): seçme uçlarına 000 verilirse $I_0$'daki lojik değer (0 ya da 1) $Z$'ye aktarılır, diğerlerinin hiçbiri aktarılmaz. 011 verilirse $I_3$ aktarılır.

### 10.2 Örnek: doğruluk tablosu verilen devrenin $4\times1$ MUX ile gerçeklenmesi

**Problem:** Doğruluk tablosu verilen devreyi $x_3$ ve $x_4$ seçme girişleri olacak şekilde $4\times1$ MUX ile gerçekleyiniz (ekrandan, 02:00:00).

Fonksiyonun 1 olduğu satırlar: 0010, 0011, 0101, 0111, 1000, 1001, 1010, 1011. Yani

$$f(x_1,x_2,x_3,x_4) = \sum m(2,3,5,7,8,9,10,11)$$

$x_1x_2 = 10$ bloğunun tamamı 1, $x_1x_2 = 11$ bloğunun tamamı 0'dır.

**MUX kullanılmasaydı:** Karnaugh haritasıyla çözülürdü. Hoca en büyük komşulukları seçti ve küçük bir grubu gereksiz yere almamak gerektiğini, çünkü daha büyük bir komşuluğun içinde kaldığını belirtti:

$$f = x_1\bar{x}_2 + \bar{x}_2x_3 + \bar{x}_1x_2x_4$$

Bu iki tane iki girişli AND, bir üç girişli AND ve bir OR (ve gerekli NOT'lar) demektir.

**MUX ile çözüm:**

1. Fonksiyon minterm kanonik biçiminde yazılır (ekrandan, 02:05:00):
   $f = \bar{x}_1\bar{x}_2x_3\bar{x}_4 + \bar{x}_1\bar{x}_2x_3x_4 + \bar{x}_1x_2\bar{x}_3x_4 + \bar{x}_1x_2x_3x_4 + x_1\bar{x}_2\bar{x}_3\bar{x}_4 + x_1\bar{x}_2\bar{x}_3x_4 + x_1\bar{x}_2x_3\bar{x}_4 + x_1\bar{x}_2x_3x_4$
2. Terimler $x_3x_4$ çarpanlarına göre paranteze alınır; çünkü her parantez, $x_3x_4$'ün bir değerinde çalışacak mekanizmadır (ekrandan, 02:15:00):
   $f = \bar{x}_3\bar{x}_4(x_1\bar{x}_2) + \bar{x}_3x_4(\bar{x}_1x_2 + x_1\bar{x}_2) + x_3\bar{x}_4(\bar{x}_1\bar{x}_2 + x_1\bar{x}_2) + x_3x_4(\bar{x}_1\bar{x}_2 + \bar{x}_1x_2 + x_1\bar{x}_2)$
3. Parantez içleri sadeleştirilir:
   - $\bar{x}_1x_2 + x_1\bar{x}_2 = x_1 \oplus x_2$
   - $\bar{x}_1\bar{x}_2 + x_1\bar{x}_2 = \bar{x}_2(\bar{x}_1 + x_1) = \bar{x}_2$
   - $\bar{x}_1\bar{x}_2 + \bar{x}_1x_2 + x_1\bar{x}_2 = \bar{x}_1(\bar{x}_2 + x_2) + x_1\bar{x}_2 = \bar{x}_1 + x_1\bar{x}_2 = (\bar{x}_1 + x_1)(\bar{x}_1 + \bar{x}_2) = \bar{x}_1 + \bar{x}_2$

Hoca son sadeleştirmede önce $\bar{x}_2$'yi paranteze almayı denedi, sonra $\bar{x}_1$'i paranteze alarak ilerledi (ara adımlar ekrandan).

Sonuç tablosu (ekrandan, 02:15:00):

| $x_3$ | $x_4$ | Seçilen giriş | Bağlanan ifade |
|---|---|---|---|
| 0 | 0 | $I_0$ | $x_1\bar{x}_2$ |
| 0 | 1 | $I_1$ | $x_1 \oplus x_2$ |
| 1 | 0 | $I_2$ | $\bar{x}_2$ |
| 1 | 1 | $I_3$ | $\bar{x}_1 + \bar{x}_2$ |

Bağlantı: $S_1 = x_3$ (MSB), $S_0 = x_4$ (LSB). $I_0$'a $x_1$ ile $\bar{x}_2$'nin AND'i, $I_1$'e bir XOR, $I_2$'ye $\bar{x}_2$, $I_3$'e $x_1$ ile $x_2$'nin NAND'i ($\bar{x}_1 + \bar{x}_2$) bağlanır. Bütün 16 satır için MUX çıkışının $f$ ile aynı olduğu python ile doğrulandı.

> **Ders sonrası not:** Hoca bağlantıyı söylerken "$S_1$, $S_0$ uçlarına sırasıyla $x_4$ ve $x_3$" ve "$x_4$ en anlamlı bit" dedi (02:14:24); ekrandaki çizimde ve yukarıdaki tabloda doğrusu $S_1 = x_3$ (MSB), $S_0 = x_4$ (LSB)'dir. Ayrıca girişleri "$I_3$'e $\bar{x}_2$, $I_4$'e $\bar{x}_1+\bar{x}_2$" diye saydı (02:15:29); $4\times1$ MUX'ta girişler $I_0$–$I_3$'tür, doğrusu $I_2 = \bar{x}_2$, $I_3 = \bar{x}_1+\bar{x}_2$'dir. 01 ve 11 durumları için sözlü olarak "$x_1$ artı $x_2$" dedi; ekranda doğrusu sırasıyla $x_1 \oplus x_2$ ve $\bar{x}_1 + \bar{x}_2$'dir.

> **Hocanın vurgusu:** Bu MUX'lu devre, Karnaugh ile bulunan devreden kesinlikle daha pahalıdır. Ama soru MUX ile ve belirli seçme girişleriyle yapılmasını istiyorsa, pahalı da olsa böyle kurulur.

## 11. Dağıtıcılar (Demultiplexer)

### 11.1 Tanım

Dağıtıcı (demultiplexer, DEMUX) seçicinin tersi mantıkla çalışır. Tek bir giriş $I$ vardır; bu giriş $n$ seçme ucunun ($S_{n-1} \ldots S_0$) belirlediği çıkışa aktarılır. $n$ seçme ucu için $2^n$ çıkış vardır: $Z_0 \ldots Z_{2^n-1}$.

Örnek: üç seçme ucu ($S_2S_1S_0$) varsa seçme 000 iken $I$, $Z_0$'a; 101 iken $Z_5$'e aktarılır. Böylece giriş istenen çıkışta oluşturulur.

### 11.2 Sayısal haberleşmede MUX ve DEMUX

Hoca kullanım alanı olarak sayısal haberleşmeyi gösterdi. Bir tarafta $2^n\times1$ MUX, diğer tarafta $1\times2^n$ DEMUX vardır. MUX'un tek çıkışı ile DEMUX'un tek girişi bir iletim ortamıyla (medium) bağlanır. Bir "seçici denetim" birimi iki tarafın seçme uçlarını kontrol eder.

- Sol tarafta çoklu bilgi kaynağı, sağ tarafta çoklu alıcı vardır.
- Seçici denetim MUX'ta hangi girişin ortama verileceğini (örneğin $I_3$), DEMUX'ta hangi alıcının alacağını (örneğin $Z_5$) belirler.
- İki tarafa aynı sayı verilir ve her saat darbesinde hızla 000'dan 111'e taranırsa $I_0 \to Z_0$, $I_1 \to Z_1$, … aktarılır.

Normalde 8 kaynağı 8 alıcıya bağlamak için 8 ayrı hat gerekir. Bu yapıyla tek bir iletim ortamı üzerinden bütün kaynaklar sırayla kendi alıcılarıyla haberleşir; girişler ve çıkışlar çoklanmış olur.

### 11.3 Örnek: üç bitlik ifadenin dört kullanıcıya dağıtılması

**Problem:** Üç bitlik bir ifade dört kullanıcıya aktarılacaktır. Bu işlem her kullanıcının seçilmesi ve bilginin yalnız o kullanıcıya ulaştırılması şeklinde olacaktır (ekrandan, 02:30:00).

Çözüm:

- Üç bit $e_2e_1e_0$'dır ($e_2$ MSB, $e_0$ LSB). Her bit ayrı bir $1\times4$ DEMUX'un girişine verilir; üç DEMUX kullanılır.
- Üç DEMUX'un seçme uçları ortaktır ve tek yerden kontrol edilir: $S_1S_0$ ($S_0$ düşük anlamlı).
- Her DEMUX'un dört çıkışı ($Z_0$–$Z_3$) vardır. Her DEMUX'un aynı numaralı çıkışı aynı kullanıcının ilgili bit hücresine gider; böylece bir kullanıcı $e_2$, $e_1$, $e_0$'ı aynı anda alır.
- Çizimde $Z_3$ çıkışları 1. kullanıcıya, $Z_0$ çıkışları 4. kullanıcıya bağlandı.

Çalışma: $S_1S_0 = 00$ verilirse bütün DEMUX'ların $Z_0$ çıkışı aktif olur ve $e_2e_1e_0$ 4. kullanıcıda oluşur. 11 verilirse $Z_3$'ler çalışır, ifade 1. kullanıcıya gider. 01 verilirse ifade 3. kullanıcıda oluşur. Seçme uçları değiştirilerek tek bir mesaj sırayla ya da istenen düzende istenen kullanıcıya gönderilir.

<!-- BELİRSİZ: 10 seçimi için hangi kullanıcının seçildiği altyazıda net söylenmedi; bağlantı düzenine göre büyük olasılıkla 2. kullanıcıdır. -->

## Örnek Sorular

**Soru 1** (derste sözlü, 00:16:07): İki girişli, bir çıkışlı bir devre tasarlanacaktır. Girişler birbirine eşitse çıkış lojik 1, farklıysa lojik 0 olacaktır.

> **Çözüm (derste verildi):** Doğruluk tablosu 00→1, 01→0, 10→0, 11→1. $Z = \bar{x}_1\bar{x}_2 + x_1x_2$; tek XNOR kapısıyla ya da NOT-AND-OR yapısıyla kurulur.

**Soru 2** (ekrandan, 00:30:00): $A = a_1a_0$ ve $B = b_1b_0$ iki bitlik sayılardır. $A=B$ iken $Z_2=1$, $A>B$ iken $Z_1=1$, $A<B$ iken $Z_3=1$ olan iki bitlik genlik karşılaştırıcıyı tasarlayınız.

> **Çözüm (derste verildi):** $Z_1 = a_1\bar{b}_1 + a_0\bar{b}_1\bar{b}_0 + a_1a_0\bar{b}_0$; $Z_2 = \bar{a}_1\bar{a}_0\bar{b}_1\bar{b}_0 + \bar{a}_1a_0\bar{b}_1b_0 + a_1a_0b_1b_0 + a_1\bar{a}_0b_1\bar{b}_0$; $Z_3 = \bar{a}_1b_1 + \bar{a}_1\bar{a}_0b_0 + \bar{a}_0b_1b_0$ (ekrandan, 00:35:00).

**Soru 3** (ekrandan, 00:55:00): İki yarı toplayıcı kullanarak bir tam toplayıcı oluşturunuz.

> **Çözüm (derste verildi):** YT1'e $a$, $b$ girer. YT1'in toplamı ile $E_g$, YT2'ye girer; YT2'nin toplamı $T$'dir. İki yarı toplayıcının eldeleri OR'lanarak $E$ elde edilir.

**Soru 4** (ekrandan, 01:00:00): Dört bitlik iki sayının toplamını bulan paralel toplayıcı devresini tam toplayıcılar kullanarak tasarlayınız.

> **Çözüm (derste verildi):** Dört tam toplayıcı zincirlenir; $E_{g0} = 0$, her basamağın eldesi bir üst basamağın elde girişine gider; çıkışlar $T_0$–$T_3$ ve genel elde $E_3$.

**Soru 5** (ekrandan, 01:35:00): Tam çıkarıcıları kullanarak dört bitlik çıkarıcıyı tasarlayınız.

> **Çözüm (derste verildi):** Dört tam çıkarıcı zincirlenir; $B_{g0} = 0$, her basamağın borç çıkışı bir üst basamağın borç girişine gider; çıkışlar $F_0$–$F_3$ ve son borç $B_3$.

**Soru 6** (derste sözlü, 00:55:01–01:00:28 ve 01:31:42–01:37:50; ödev sorusu): Simülasyon programında (a) tam toplayıcıyı doğrudan ve iki yarı toplayıcıyla kurup aynı girişlere aynı çıkışları verdiklerini gösteriniz; (b) tam toplayıcılarla dört bitlik toplama devresini; (c) tam çıkarıcılarla dört bitlik çıkarma devresini kurup birkaç örnekle deneyiniz.

> **Çözüm (derste verilen tasarımlar):** (a) Bölüm 6.2 ve 6.3'teki iki devre. (b) Bölüm 7'deki zincir. (c) Bölüm 8.3'teki zincir. Girişler anahtarlarla, çıkışlar LED'lerle gözlenir.

**Soru 7** (ekrandan, 02:00:00): Doğruluk tablosu verilen $f(x_1,x_2,x_3,x_4) = \sum m(2,3,5,7,8,9,10,11)$ devresini $x_3$ ve $x_4$ seçme girişleri olacak şekilde $4\times1$ MUX ile gerçekleyiniz.

> **Çözüm (derste verildi):** $S_1 = x_3$, $S_0 = x_4$; $I_0 = x_1\bar{x}_2$, $I_1 = x_1\oplus x_2$, $I_2 = \bar{x}_2$, $I_3 = \bar{x}_1 + \bar{x}_2$ (ekrandan, 02:15:00). MUX'suz en sade çözüm: $f = x_1\bar{x}_2 + \bar{x}_2x_3 + \bar{x}_1x_2x_4$.

**Soru 8** (ekrandan, 02:30:00): Üç bitlik bir ifade dört kullanıcıya aktarılacaktır. Bu işlem her kullanıcının seçilmesi ve bilginin yalnız o kullanıcıya ulaştırılması şeklinde olacaktır.

> **Çözüm (derste verildi):** Her bit için bir $1\times4$ DEMUX (toplam üç), seçme uçları $S_1S_0$ ortak; her DEMUX'un $Z_k$ çıkışı aynı kullanıcıya bağlanır. Seçme değeri hangi kullanıcının üç biti birden alacağını belirler.

## Dersin Toparlaması

Bu derste kapı bilgisinden devre tasarımına geçildi. Kombinezonsal devrelerin belleksiz olduğu, ardışıl devrelerin ise hafıza içerdiği belirtildi; kombinezonsal tasarımın problem tanımı, giriş/çıkış belirleme, doğruluk tablosu, indirgeme, kapı seçimi ve şema çizimi adımları eşitlik devresi ve iki bitlik genlik karşılaştırıcı örnekleriyle uygulandı. Ardından hazır kombinezonsal bloklara geçildi: yarı ve tam toplayıcı, iki yarı toplayıcıdan tam toplayıcı, dört bitlik paralel toplayıcı, yarı ve tam çıkarıcı, dört bitlik çıkarıcı ve XOR ile $M$ ucunu kullanarak ikiye tümleyen üzerinden çıkarma yapan toplama-çıkarma devresi.

Son bölümde seçiciler (MUX) ve dağıtıcılar (DEMUX) tanıtıldı; bir fonksiyonun $4\times1$ MUX ile, minterm açılımı ve seçme değişkenlerine göre gruplama yoluyla nasıl gerçekleneceği gösterildi. MUX-DEMUX çiftiyle tek hat üzerinden çoklu haberleşme ve üç bitlik bir ifadeyi dört kullanıcıya dağıtma örneği işlendi. Kod çözücü/kodlayıcı ve ALU tasarımı sonraki derse bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
