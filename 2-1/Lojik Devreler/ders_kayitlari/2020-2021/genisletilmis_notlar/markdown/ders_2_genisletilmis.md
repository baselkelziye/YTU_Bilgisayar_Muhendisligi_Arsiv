# Ders 2 Genişletilmiş Notu: Lojik Kapılar, Boole Cebri ve Kanonik Biçimler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Lojik Devreler ve Boole Cebri
- 2. Temel İşlemler: VE, VEYA, DEĞİL
- 3. Türetilmiş İşlemler: NAND, NOR, XOR, XNOR
- 4. Temel Lojik İşlemlerin Kümeler Cebriyle Gösterilişi
- 5. Boole Cebri Aksiyomları
- 6. Boole Cebri Teoremleri
- 7. Shannon Teoremi ve Bir Sadeleştirme Örneği
- 8. Boole Fonksiyonu, Minterm ve Maxterm
- 9. Minimum Terimler Kanonik Biçimi
- 10. Maksimum Terimler Kanonik Biçimi
- 11. Kanonik Biçimler Arasında Dönüşüm
- 12. Doğruluk Tablosundan Fonksiyon Yazma ve Kapılarla Gerçekleme
- Örnek Sorular

## 1. Lojik Devreler ve Boole Cebri

Önceki derste ikili (binary) sayılara giriş yapılmıştı. Bu derste bu sayılar üzerinde işlem yapan devre elemanlarının temeline geçiliyor. Lojik devreler, ikili işaretler ve ikili kodlanmış veriler üzerinde çalışır. Bu devrelerin matematiksel temeli Boole cebridir.

Boole cebri, kurallarının çoğu bildiğimiz cebirsel işlemlere benzeyen, fakat yalnız `0` ve `1` değerlerini kullanan, kendine özgü aksiyom ve teoremleri olan bir cebirdir. Hoca tarihçesini kısaca şöyle anlattı: George Boole 19. yüzyılda ikili sistemlerdeki kuralları matematiksel olarak ifade etti. Daha sonra De Morgan ve Huntington yeni kurallar ekledi. Shannon'ın Boole cebrini kontaklı (anahtarlı) devrelere uyarlamasıyla cebir bugünkü hâlini aldı (ekrandan, 00:20:00).

Boole cebrinde üç temel işlem vardır: VE, VEYA ve tümleme (DEĞİL). Bu işlemleri yapan devre elemanlarına **kapı** denir. Diğer bütün kapılar bu üç temel işlemden türetilir.

## 2. Temel İşlemler: VE, VEYA, DEĞİL

### 2.1 VE işlemi (AND)

AND kapısının iki girişi ($a$, $b$) ve bir çıkışı ($z$) vardır. Çıkış $z = a \cdot b$ olarak yazılır; nokta çarpma gibi gösterilir. İşlemin mantığı "ikisinin de bir arada olması"dır. İki giriş iki biti temsil eder; her bit `0` ya da `1` olabildiği için dört durum vardır (ekrandan, 00:20:00):

| $a$ | $b$ | $z = a \cdot b$ |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

AND yalnız iki giriş de `1` olduğunda `1` üretir.

**Anahtarlı devre karşılığı.** Bir gerilim kaynağı ($V$), seri bağlı iki anahtar ($a$ ve $b$) ve bir lamba ya da LED düşünülür. Lambanın yanması `1`, yanmaması `0`; anahtarın kapalı olması `1`, açık olması `0` kabul edilir. Lamba yalnız iki anahtar birlikte kapandığında yanar, yani $z = ab$ (ekrandan, 00:15:00).

**Zaman diyagramı.** Elektriksel olarak var olma durumu `1`, yok olma durumu `0`'dır. Bunlar belli gerilim seviyeleriyle, örneğin 5 V ve 0 V ile uygulanır ve kare dalga benzeri işaretler oluşur. Hoca $a$, $b$ ve $z$ eksenlerini alt alta çizdi ve iki girişin değiştiği her noktayı kesikli çizgiyle işaretledi. Her aralıkta girişlerin değerine bakılarak çıkış belirlenir: `00`, `01` ve `10` aralıklarında çıkış `0` kalır, yalnız ikisinin aynı anda `1` olduğu aralıklarda çıkış `1` olur.

> **Hocanın vurgusu:** Zaman diyagramında değişim noktalarını iyi belirlemek gerekir; çıkış, girişlerin her değişiminde yeniden hesaplanır.

### 2.2 VEYA işlemi (OR)

OR kapısı daha kavisli girişleri olan bir sembolle çizilir. İki girişi vardır, çıkış $z = a + b$ olarak artı işaretiyle gösterilir. Adından anlaşılacağı gibi girişlerden biri `1` olduğunda `1` üretir; yalnız ikisi de `0` iken `0` üretir (ekrandan, 00:25:00):

| $a$ | $b$ | $z = a + b$ |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 1 |

Anahtarlı devre karşılığında bu sefer $a$ ve $b$ anahtarları paralel bağlanır. Lamba, anahtarlardan biri ya da ikisi birden kapalıyken yanar.

Zaman diyagramında yine her değişim noktasında çıkış hesaplanır. İki giriş de `0` olduğunda çıkış `0`'a iner; diğer bütün aralıklarda `1` kalır. Hoca, aynı giriş işaretleri için OR çıkışının `1` olarak kaldığı sürenin AND'e göre çok daha uzun olduğuna dikkat çekti; çünkü `01` ve `10` aralıkları da `1` üretir.

### 2.3 Tümleme işlemi (NOT)

NOT kapısının tek girişi vardır. Giriş $a$ ise çıkış $\overline{a}$ ya da $a'$ olarak yazılır; iki gösterim aynı anlama gelir. `0` giriyorsa `1`, `1` giriyorsa `0` çıkar (ekrandan, 00:25:00):

| $a$ | $z = \overline{a}$ |
|---|---|
| 0 | 1 |
| 1 | 0 |

Anahtar karşılığı için hoca, basıldığında bir lambayı, bırakıldığında ötekini yakan (yukarı-aşağı hareket eden) bir anahtar çizdi: anahtar bastırıldığında devre bir tarafa, serbest bırakıldığında diğer tarafa geçer; böylece `0`'lar `1`'e, `1`'ler `0`'a dönüyormuş gibi bir tümleme elde edilir. Zaman diyagramında çıkış, girişin tam tersidir: girişin `0` olduğu yerde `1`, `1` olduğu yerde `0`.

## 3. Türetilmiş İşlemler: NAND, NOR, XOR, XNOR

### 3.1 Tümleyen VE (TVE, NAND)

Kitaplarda TVE olarak geçer; İngilizcesi NOT AND'den gelen NAND'dir. Önce AND işlemi yapılır, sonra çıkışın tersi alınır: $z = \overline{a \cdot b} = (a \cdot b)'$. Sembolü, AND sembolünün çıkışına küçük bir daire eklenmiş hâlidir. Doğruluk tablosu AND'in tam tersidir; AND'de yalnız `11` satırı `1` iken NAND'de yalnız o satır `0` olur (ekrandan, 00:30:00):

| $a$ | $b$ | $z = \overline{ab}$ |
|---|---|---|
| 0 | 0 | 1 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Hoca elektriksel karşılığını çizmedi; doğruluk tablosundan kolayca çıkarılabileceğini söyledi.

### 3.2 Tümleyen VEYA (TVEYA, NOR)

OR kapısının çıkışı tümlenir: $z = \overline{a + b} = (a + b)'$. OR'da `1` olan bütün satırlar `0`, `0` olan tek satır (`00`) `1` olur (ekrandan, 00:35:00):

| $a$ | $b$ | $z = \overline{a+b}$ |
|---|---|---|
| 0 | 0 | 1 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 0 |

### 3.3 YA DA işlemi (XOR, Exclusive OR)

Exclusive OR, OR'un özel bir çeşidi anlamına gelir. Sembolü OR'a benzer ama girişinde çift kavis vardır. Gösterimde artı işareti bir daire içine alınır:

$$z = a \oplus b = \overline{a}b + a\overline{b}$$

Hoca özelliği sınıfa ifadeden çıkarttırdı. Girişler aynıysa ($00$ ya da $11$), $\overline{a}b$ ve $a\overline{b}$ terimlerinin her birinde mutlaka bir çarpan `0` olur ve çıkış `0`'dır. Girişler farklıysa terimlerden biri `1` olur (ekrandan, 00:35:00):

| $a$ | $b$ | $z = a \oplus b$ |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

### 3.4 Eşdeğerlik (TYA DA, XNOR)

XOR'un çıkışı tümlenince XNOR elde edilir; Türkçede tümleyen YA DA (TYA DA) ya da eşdeğerlik diye geçer:

$$z = \overline{a \oplus b} = \overline{a}\,\overline{b} + ab$$

Doğruluk tablosu XOR'un tam tersidir. Eşdeğer girişlerde (`00` ve `11`) `1`, farklı girişlerde `0` üretir. Adı da buradan gelir: XNOR eşdeğerliği, XOR farklılığı denetler (ekrandan, 00:35:00).

| $a$ | $b$ | $z = \overline{a \oplus b}$ |
|---|---|---|
| 0 | 0 | 1 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

## 4. Temel Lojik İşlemlerin Kümeler Cebriyle Gösterilişi

Değişkenler `0` ve `1`, yani "yok" ve "var" değerlerini alır. Küme, en az bir ortak özelliği bulunan elemanlar topluluğudur; bir elemanın bir kümeye ait olması $x \in A$ diye yazılır. Boole cebrindeki VE, VEYA ve tümleme işlemleri, kümeler cebrindeki kesişim, birleşim ve tümleme işlemlerine karşılık gelir (ekrandan, 00:40:00):

- **Kesişim:** Ortak bir evrende çizilen $A$ ve $B$ kümelerinin ortak bölgesi $A \cap B$'dir. İki kümenin birlikte var olduğu bölge olduğu için VE işlemine ($A \cdot B$) karşılık gelir.
- **Birleşim:** İki kümenin tamamı $A \cup B$'dir ve VEYA işlemine ($A + B$) karşılık gelir.
- **Tümleme (complement):** Bir kümenin dışında kalan bölge, o kümenin tümleyenidir ($\overline{A}$).

Diğer kavramlar:

- **Evrensel küme `1` ile gösterilir.** Bir küme ile tümleyeninin birlikte kapladığı yer evrensel kümedir: $A + \overline{A} = 1$.
- **Boş küme `0` ile gösterilir.** $A$ ile $\overline{A}$'nın kesişimi yoktur: $A \cdot \overline{A} = 0$.
- Evrensel küme ile $A$'nın birleşimi yine evrensel kümedir: $1 + A = 1$. Kesişimi $A$'nın kendisidir: $1 \cdot A = A$; yani $A$ `1` ise `1`, `0` ise `0` olur.
- Boş küme ile $A$'nın birleşimi $A$'dır: $0 + A = A$. Kesişimi boş kümedir: $0 \cdot A = 0$.

## 5. Boole Cebri Aksiyomları

Her disiplinde olduğu gibi lojik devre tasarımı da belli kurallar çerçevesinde yapılır ve bu kurallar Boole cebrine dayanır. Boole cebrinde iki tür kural dizisi vardır:

- **Aksiyom:** Doğru olarak kabul edilen önermeler.
- **Teorem:** Doğruluğu aksiyomlar yardımıyla ispat edilebilen önermeler. Bir teorem aksiyomlarla ispatlanabiliyorsa doğru kabul edilir.

Aksiyomlar şunlardır (ekrandan, 00:45:00):

1. Her değişken yalnız `0` ya da `1` değerini alabilir: $a \neq 0 \Rightarrow a = 1$, $a \neq 1 \Rightarrow a = 0$.
2. (a) $1 + 1 = 1$: Normal cebirde $1+1=2$ olurdu, ama burada `0`-`1` aralığının dışına çıkılmaz. Birbirine VEYA ile bağlı iki önermenin her biri doğruysa birleşik önerme de doğrudur. (b) $0 \cdot 0 = 0$: Birbirine VE ile bağlı iki önermenin ikisi de yanlışsa birleşik önerme de yanlıştır.
3. (a) $0 + 0 = 0$: VEYA ile bağlı iki önermenin ikisi de yanlışsa birleşik önerme yanlıştır. (b) $1 \cdot 1 = 1$: VE ile bağlı iki önermenin her biri doğruysa birleşik önerme doğrudur.
4. Önermelerden biri doğru, diğeri yanlışsa: VEYA ile bağlıysa birleşik önerme doğrudur ($1 + 0 = 1$); VE ile bağlıysa birleşik önerme yanlıştır ($1 \cdot 0 = 0$).

**Soru:** 2(b)'de aradaki işlem artı olmayacak mıydı? **Cevap:** Hayır; 2(b) VE ile bağlı önermeler içindir ($0 \cdot 0 = 0$). VEYA ile bağlı iki yanlış önerme bir sonraki aksiyomda ($0 + 0 = 0$) ele alınır.

## 6. Boole Cebri Teoremleri

Aksiyomlara dayanarak aşağıdaki teoremler elde edilir (ekrandan, 00:50:00, 00:55:00, 01:15:00).

### 6.1 Değişme özelliği

$$a + b = b + a, \qquad a \cdot b = b \cdot a$$

AND ve OR işlemlerinde değişkenlerin yerinin değiştirilmesinin hiçbir etkisi yoktur.

### 6.2 Birleşme özelliği

$$a + b + c = (a + b) + c = a + (b + c)$$
$$a \cdot b \cdot c = (a \cdot b) \cdot c = a \cdot (b \cdot c)$$

Üç değişkenli bir VEYA ya da VE işleminde önce hangi ikili seçilirse seçilsin sonuç değişmez.

### 6.3 Dağılma özelliği

$$\text{(i)}\quad a + b \cdot c = (a + b) \cdot (a + c)$$
$$\text{(ii)}\quad a \cdot (b + c) = a \cdot b + a \cdot c$$

İkinci biçim bilinen cebirden tanıdıktır: çarpmanın toplama üzerine dağılması. Boole cebrinde bunun yanında toplamanın çarpma üzerine dağılması da geçerlidir.

> **Hocanın vurgusu:** $a + bc = (a+b)(a+c)$ eşitliği normal cebirde yoktur ama Boole cebrinde vardır; bu aklınızda olsun, buna dikkat. (Tahtada yıldızla işaretlendi.)

### 6.4 Değişkende fazlalık özelliği

$$a + a = a, \qquad a \cdot a = a$$

$a$ `0` ise $0 + 0 = 0$ ve $0 \cdot 0 = 0$; $a$ `1` ise $1 + 1 = 1$ ve $1 \cdot 1 = 1$. Değişkenin kendisiyle VEYA'lanması ya da VE'lenmesi değeri değiştirmez.

### 6.5 Yutma özelliği

$$\text{(i)}\quad a + ab = a, \qquad \text{(ii)}\quad a(a + b) = a$$

İspat (ekrandan, 00:55:00):

- (i) $a$ ortak paranteze alınır: $a + ab = a(1 + b)$. $1$ ile herhangi bir şeyin VEYA'sı (evrensel küme ile birleşim) $1$ olduğu için $a \cdot 1 = a$.
- (ii) $a$ dağıtılır: $a(a + b) = a \cdot a + a \cdot b = a + ab$. Bu da (i)'den dolayı $a$'dır.

### 6.6 İşlemde fazlalık özelliği

$$\overline{\overline{a}} = a$$

Bir değişkenin tümleyeninin tümleyeni kendisidir. (Tahtada ilk satırda $\overline{a}$'nın $\overline{a}$'ya eşit olduğu da yazılmıştır.)

### 6.7 De Morgan kuralı

$$\text{(i)}\quad \overline{a + b + c + \dots} = \overline{a} \cdot \overline{b} \cdot \overline{c} \cdots$$
$$\text{(ii)}\quad \overline{a \cdot b \cdot c \cdots} = \overline{a} + \overline{b} + \overline{c} + \dots$$

Birbiriyle VEYA'lanmış $n$ değişkenin tümleyeni açılırken içerideki her değişkenin tümleyeni alınır ve işlem değişir: VEYA, VE'ye döner. Birbiriyle VE'lenmiş değişkenlerin tümleyeni açılırken de her değişken tümlenir ve VE, VEYA'ya döner (ekrandan, 00:55:00).

> **Hocanın vurgusu:** En önemli kurallardan biri De Morgan kuralıdır. Örneğin $\overline{a + b} = \overline{a} \cdot \overline{b}$'dir; $\overline{a + b}$, $\overline{a} + \overline{b}$'ye eşit değildir.

### 6.8 Sabit özelliği

$$a + \overline{a} = 1, \qquad a \cdot \overline{a} = 0$$

### 6.9 Etkisizlik özelliği

$$0 + a = a, \qquad 1 \cdot a = a$$

`0` ile VEYA'lanan ya da `1` ile VE'lenen değişken kendisini verir.

### 6.10 Yutan sabit özelliği

$$1 + a = 1, \qquad 0 \cdot a = 0$$

Evrensel küme ile birleşim her şeyi kapsar; boş küme ile kesişim boştur.

### 6.11 Türetilebilen diğer özellikler

Kitapta bunlara benzer, şimdiye kadarki teoremlerden ispat edilebilen başka eşitlikler de vardır. Hoca iki tanesini gösterdi (ekrandan, 01:15:00):

$$(a + \overline{b}) \cdot b = a \cdot b$$
$$a \cdot \overline{b} + b = a + b$$

- Birincisinde dağıtma yapılır: $ab + b\overline{b}$. $b\overline{b}$ teriminde çarpanlardan biri mutlaka `0` olduğu için geriye $ab$ kalır.
- İkincisinde dağılma özelliğinin (i) biçimi kullanılır: $a\overline{b} + b = (a + b)(\overline{b} + b)$. $\overline{b} + b = 1$ olduğu için geriye $a + b$ kalır.

Diğerleri de benzer biçimde türetilebildiği için hoca bunları geçti.

## 7. Shannon Teoremi ve Bir Sadeleştirme Örneği

### 7.1 Shannon teoremi

Shannon teoremi, bir Boole fonksiyonunun (bir devrenin) içindeki bir değişken dışarı çıkarılarak iki parçaya ayrılabileceğini söyler:

$$f(a, b, c, d, \dots) = \overline{a} \cdot f(0, b, c, d, \dots) + a \cdot f(1, b, c, d, \dots)$$

İkinci biçimde parçalar VE ile değil VEYA ile bağlanır ve parçalar çarpılır:

$$f(a, b, c, d, \dots) = [a + f(0, b, c, d, \dots)] \cdot [\overline{a} + f(1, b, c, d, \dots)]$$

Hoca bu açılımın kanonik terimlerde kullanılacağını söyledi.

> **Ders sonrası not:** Bu kısmın altyazısı bozuk; hoca ilk yazışta $0$ ve $1$ değerlerini değişkenle büyük olasılıkla ters eşleştirmiş (örneğin $a$'yı $f(0,\dots)$ ile) olabilir. Doğrusu yukarıdaki gibidir: toplam biçiminde $\overline{a}$ ile $f(0,\dots)$, $a$ ile $f(1,\dots)$; çarpım biçiminde $a$ ile $f(0,\dots)$, $\overline{a}$ ile $f(1,\dots)$ eşleşir. Hoca dersin devamında (01:34:00 ve 01:50:00 civarı) açılımı bu doğru eşleşmeyle kullandı. Her iki biçim $f = ab + \overline{a}c$ üzerinde python ile doğrulandı.

### 7.2 Sadeleştirme örneği

Hoca, öğrenilen teoremlerle çözülmek üzere sınıfa bir alıştırma verdi:

$$ab + \overline{a}c + bc = ab + \overline{a}c$$

İfade üç değişkenlidir ($a$, $b$, $c$). Hoca herkesin denemesini istedi ve ipucu olarak $bc$ terimini $(a + \overline{a})$ ile çarpmayı önerdi. Çözüm adımları:

1. $a + \overline{a} = 1$ olduğu için $bc = bc(a + \overline{a}) = abc + \overline{a}bc$.
2. İfade $ab + \overline{a}c + abc + \overline{a}bc$ olur.
3. Terimler gruplanır: $ab + abc = ab(1 + c)$ ve $\overline{a}c + \overline{a}bc = \overline{a}c(1 + b)$.
4. $1 + c = 1$ ve $1 + b = 1$ olduğu için sonuç $ab + \overline{a}c$'dir.

<!-- BELİRSİZ: Bu anın karesi boş görünüyor ve altyazı bozuk; ara adımlar altyazıdaki "A artı A üstü", "parantezine", "bir artı" ifadelerinden kuruldu. -->

> **Ek bilgi (derste anlatılmadı):** Bu eşitlik literatürde "uzlaşma (consensus) teoremi" olarak bilinir; $bc$ terimi $ab$ ile $\overline{a}c$'nin uzlaşma terimidir ve ifadeden atılabilir. Eşitlik python ile sekiz giriş kombinasyonunun hepsinde doğrulandı.

## 8. Boole Fonksiyonu, Minterm ve Maxterm

### 8.1 Boole fonksiyonu

Boole fonksiyonu, $x_1, x_2, \dots, x_n$ değişkenlerine ve sabitlere Boole cebrinin VE, VEYA ve tümleme işlemleri uygulanarak elde edilen $n$ değişkenli fonksiyondur. Örneğin $f(a,b,c) = \overline{a}c + abc + \overline{c}ab$ gibi bir ifadede terimlerin içinde VE (örneğin üç girişli bir VE), terimler arasında VEYA, bazı değişkenlerde de tümleme kullanılmıştır.

Boole cebrinde iki temel (kanonik) biçim vardır:

- Minimum terimler kanonik biçimi
- Maksimum terimler kanonik biçimi

### 8.2 Terim sayısı

İki değişken ($x$, $y$) VE ile bağlanarak dört farklı terim oluşturulabilir: $\overline{x}\,\overline{y}$, $\overline{x}y$, $x\overline{y}$, $xy$. Aynı şekilde VEYA ile dört terim oluşturulabilir: $x + y$, $x + \overline{y}$, $\overline{x} + y$, $\overline{x} + \overline{y}$. $n$ değişken için $2^n$ terim vardır: iki değişkende $2^2 = 4$, üç değişkende ($x$, $y$, $z$) $2^3 = 8$ terim (ekrandan, 01:25:00).

### 8.3 Minterm ve maxterm tablosu

İki değişkenin alabileceği dört durum için:

| $x$ | $y$ | Minterm | Gösterim | Maxterm | Gösterim |
|---|---|---|---|---|---|
| 0 | 0 | $\overline{x}\,\overline{y}$ | $m_0$ | $x + y$ | $M_0$ |
| 0 | 1 | $\overline{x}y$ | $m_1$ | $x + \overline{y}$ | $M_1$ |
| 1 | 0 | $x\overline{y}$ | $m_2$ | $\overline{x} + y$ | $M_2$ |
| 1 | 1 | $xy$ | $m_3$ | $\overline{x} + \overline{y}$ | $M_3$ |

- **Minterm (minimum terim):** Satırda `0` görülen değişkenin tümleyeni, `1` görülen değişkenin kendisi yazılır ve VE ile bağlanır. Küçük $m$ ile gösterilir; indis satırın sayı karşılığıdır (`00`→0, `01`→1, `10`→2, `11`→3).
- **Maxterm (maksimum terim):** Mantık tersidir. `0` görülen değişkenin kendisi, `1` görülen değişkenin tümleyeni yazılır ve VEYA ile bağlanır. Büyük $M$ ile gösterilir.

Üç değişkende de mantık aynıdır ve sekiz minterm vardır. Örneğin `010` satırı (sayı karşılığı 2) için minterm $m_2 = \overline{x}y\overline{z}$, maxterm $M_2 = x + \overline{y} + z$'dir. (Hoca önce maxtermde $z$'yi tümlü yazdı, sonra "pardon, üstü yok" diyerek $z$ olarak düzeltti.)

## 9. Minimum Terimler Kanonik Biçimi

**Tanım:** Minimum terimlerin toplamından oluşan ifadeye minimum terimler kanonik biçimi denir (ekrandan, 01:30:00). Örneğin iki değişkenli $f(a,b) = \overline{a}b + a\overline{b}$ ifadesindeki iki terim de mintermdir ve bunlar VEYA ile bağlanmıştır.

### 9.1 Örnek: $f = a + b$

$f(a,b) = a + b$ fonksiyonunu minterm cinsinden yazalım. İki değişkenin `00`, `01`, `10`, `11` durumlarının mintermleri $\overline{a}\,\overline{b}$, $\overline{a}b$, $a\overline{b}$, $ab$'dir. $a + b$ yalnız `00`'da `0`, diğerlerinde `1`'dir. Minimum terimler kanonik biçiminde yalnız fonksiyonu `1` yapan mintermler alınır: $m_1$, $m_2$, $m_3$.

$$f(a,b) = a + b = m_1 + m_2 + m_3 = \overline{a}b + a\overline{b} + ab$$

Yani basit bir OR fonksiyonu, kendini oluşturan mintermlerin toplamı olarak uzunca yazılabilir.

### 9.2 Shannon teoremiyle minterm açılımı

Shannon teoremi $n$ değişkenli bir fonksiyona önce $x_1$ için uygulanır:

$$f(x_1, \dots, x_n) = \overline{x_1} \cdot f(0, x_2, \dots, x_n) + x_1 \cdot f(1, x_2, \dots, x_n)$$

Sonra iç fonksiyonlara $x_2$ için uygulanır (ekrandan, 01:45:00):

$$f = \overline{x_1}\,[\overline{x_2} \cdot f(0,0,x_3,\dots,x_n) + x_2 \cdot f(0,1,x_3,\dots,x_n)] + x_1\,[\overline{x_2} \cdot f(1,0,x_3,\dots,x_n) + x_2 \cdot f(1,1,x_3,\dots,x_n)]$$

Bu, bir derece açılmış hâlidir. Bütün değişkenler sırasıyla dışarı çıkarılırsa (ekrandan, 01:40:00):

$$f(x_1, \dots, x_n) = \overline{x_1}\,\overline{x_2}\cdots\overline{x_n} \cdot f(0,0,\dots,0) + \overline{x_1}\,\overline{x_2}\cdots x_n \cdot f(0,0,\dots,1) + \dots + x_1 x_2 \cdots x_n \cdot f(1,1,\dots,1)$$

Bu ifadede her minterm, fonksiyonun o satırdaki değeriyle çarpılır. Mintermde tümlenmiş değişkenin yerine `0`, tümlenmemiş değişkenin yerine `1` konarak fonksiyonun değeri bulunur. Değer `1` ise o minterm fonksiyonu ifade etmekte kullanılır; `0` ise çarpım `0` olur ve minterm ifadeden çıkar. Yani yaptığımız iş, fonksiyonun yerine o satırdaki sayı değerini koyarak ilgili mintermin ifadeye katılıp katılmayacağını bulmaktır.

### 9.3 Örnek: $f(a,b,c) = ab + \overline{a}c$

Üç değişken olduğu için minterm ifadesi en fazla $2^3 = 8$ minterm içerir. Önce doğruluk tablosu çıkarılır (ekrandan, 01:45:00):

| $a$ | $b$ | $c$ | $f$ | Minterm |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | $m_0$ |
| 0 | 0 | 1 | 1 | $m_1 = \overline{a}\,\overline{b}c$ |
| 0 | 1 | 0 | 0 | $m_2$ |
| 0 | 1 | 1 | 1 | $m_3 = \overline{a}bc$ |
| 1 | 0 | 0 | 0 | $m_4$ |
| 1 | 0 | 1 | 0 | $m_5$ |
| 1 | 1 | 0 | 1 | $m_6 = ab\overline{c}$ |
| 1 | 1 | 1 | 1 | $m_7 = abc$ |

Örneğin `000`'da iki terim de `0`'dır, $f = 0$. `001`'de $\overline{a}c = 1$ olduğu için $f = 1$. Hepsi `1` olduğunda $ab = 1$ olduğu için $f = 1$.

Shannon açılımı yazılır (ekrandan, 01:45:00):

$$f = \overline{a}\,\overline{b}\,\overline{c} \cdot f(0,0,0) + \overline{a}\,\overline{b}c \cdot f(0,0,1) + \overline{a}b\overline{c} \cdot f(0,1,0) + \overline{a}bc \cdot f(0,1,1)$$
$$+\ a\overline{b}\,\overline{c} \cdot f(1,0,0) + a\overline{b}c \cdot f(1,0,1) + ab\overline{c} \cdot f(1,1,0) + abc \cdot f(1,1,1)$$

Değeri `0` olan $f(0,0,0)$, $f(0,1,0)$, $f(1,0,0)$, $f(1,0,1)$ terimleri düşer. Geriye kalan:

$$ab + \overline{a}c = \overline{a}\,\overline{b}c + \overline{a}bc + ab\overline{c} + abc$$

Böylece Shannon teoremiyle bu eşitliğin ispatı da yapılmış olur. Kısacası bir fonksiyonu minterm cinsinden yazmak için yalnız fonksiyonun `1` olduğu satırların mintermlerini yazmak yeterlidir.

Kısaltılmış yazımda alınan mintermlerin numaraları verilir. 0'dan 7'ye kadar olan mintermlerden 1, 3, 6 ve 7 alındığı için:

$$f(a,b,c) = \Sigma(1,3,6,7) = m_1 + m_3 + m_6 + m_7$$

Toplam sembolü $\Sigma$ kullanılır, çünkü mintermler toplanmaktadır. <!-- BELİRSİZ: 01:45:50–01:47:00 arasının altyazısı bir sayı dizisi halüsinasyonuna dönüşmüş; bu aralıktaki anlatım alınamadı. -->

## 10. Maksimum Terimler Kanonik Biçimi

**Tanım:** Maksimum terimlerin çarpımından oluşmuş ifadedir (ekrandan, 01:50:00). Minterm biçimi toplam olduğu için $\Sigma$ ile, maxterm biçimi çarpım olduğu için $\Pi$ ile gösterilir.

### 10.1 Örnek: $f = a \cdot b$

İki değişkenli $F(a,b) = a \cdot b$ fonksiyonunu maxterm cinsinden yazalım. Fonksiyon `00`, `01`, `10`'da `0`, `11`'de `1` değerini alır. Mintermde fonksiyonun `1` olduğu yerler alınıyordu; bu sefer `0` olduğu yerler alınır (ekrandan, 01:50:00):

| $F$ | $a$ | $b$ | Maxterm | Gösterim |
|---|---|---|---|---|
| 0 | 0 | 0 | $a + b$ | $M_0$ |
| 0 | 0 | 1 | $a + \overline{b}$ | $M_1$ |
| 0 | 1 | 0 | $\overline{a} + b$ | $M_2$ |
| 1 | 1 | 1 | $\overline{a} + \overline{b}$ | $M_3$ |

Maxtermde `0` olan yerde değişkenin normal hâli, `1` olan yerde tümleyeni yazılır. Yalnız `0` satırları alınır ve toplamların çarpımı oluşturulur:

$$F(a,b) = a \cdot b = (a + b)(a + \overline{b})(\overline{a} + b) = \Pi(0,1,2)$$

### 10.2 Shannon teoremiyle maxterm açılımı

Shannon'ın çarpım biçimi üç değişkenli bir fonksiyonda bütün değişkenlere uygulanınca şu elde edilir (ekrandan, 01:55:00):

$$f(a,b,c) = [a+b+c+f(0,0,0)] \cdot [a+b+\overline{c}+f(0,0,1)] \cdot [a+\overline{b}+c+f(0,1,0)] \cdot [a+\overline{b}+\overline{c}+f(0,1,1)]$$
$$\cdot\ [\overline{a}+b+c+f(1,0,0)] \cdot [\overline{a}+b+\overline{c}+f(1,0,1)] \cdot [\overline{a}+\overline{b}+c+f(1,1,0)] \cdot [\overline{a}+\overline{b}+\overline{c}+f(1,1,1)]$$

Minterm açılımında fonksiyon değeri çarpım olarak giriyordu; burada toplam olarak girer.

**Soru (hocanın sınıfa sorusu):** Bir fonksiyonu maxterm ile yazarken neden fonksiyonun `1` olduğu satırları almıyoruz? **Cevap (bir öğrenci):** Fonksiyon değeri `1` gelince o parantez doğrudan `1` olur, çarpımda etkisi kalmaz. Hoca cevabı doğruladı: büyük parantezin içinde fonksiyon değeri `1` ise diğer değişkenlerin ne olduğunun önemi kalmaz, parantez `1` olur; `1` ile çarpmak çarpımı değiştirmez. Fonksiyon değeri `0` ise parantezdeki maxterm çarpıma doğrudan katılır.

### 10.3 Örnek: $f(a,b,c) = ab + \overline{a}c$ maxterm biçiminde

Aynı fonksiyonun doğruluk tablosundan (bkz. 9.3) `0` satırları alınır: `000`, `010`, `100`, `101`, yani 0, 2, 4, 5.

- `000` → $a + b + c$
- `010` → $a + \overline{b} + c$
- `100` → $\overline{a} + b + c$
- `101` → $\overline{a} + b + \overline{c}$

$$ab + \overline{a}c = (a+b+c)(a+\overline{b}+c)(\overline{a}+b+c)(\overline{a}+b+\overline{c}) = \Pi(0,2,4,5) = M_0 \cdot M_2 \cdot M_4 \cdot M_5$$

Kanonik biçimin farkı, her terimde bütün değişkenlerin bir arada kullanılmasıdır.

## 11. Kanonik Biçimler Arasında Dönüşüm

Bu konu bir örnek üzerinden anlatıldı (ekrandan, 02:00:00, 02:05:00). Üç değişkenli bir fonksiyon mintermlerle verilmiş olsun:

$$f(a,b,c) = \Sigma(1,3,5,7) = m_1 + m_3 + m_5 + m_7$$

Bu, fonksiyonun 1, 3, 5 ve 7 numaralı satırlarda `1` olduğunu söyler. Maxterm biçimine adım adım geçilir:

1. **Tümleyen fonksiyon:** $\overline{f}$, $f$'nin `0` olduğu yerlerde `1`, `1` olduğu yerlerde `0`'dır. Bu yüzden $\overline{f}$ yalnız 0, 2, 4, 6 numaralı satırlarda `1` üretir: $\overline{f}(a,b,c) = \Sigma(0,2,4,6) = m_0 + m_2 + m_4 + m_6$.
2. **İki tarafın tümleyeni:** $\overline{\overline{f}} = f$ olduğu için $f = \overline{m_0 + m_2 + m_4 + m_6}$.
3. **De Morgan:** VEYA'lı ifadenin tümleyeni, terimlerin tümleyenlerinin VE'sidir: $f = \overline{m_0} \cdot \overline{m_2} \cdot \overline{m_4} \cdot \overline{m_6}$.
4. **$\overline{m_i} = M_i$:** Üç değişkende $m_0 = \overline{a}\,\overline{b}\,\overline{c}$'dir. De Morgan ile $\overline{m_0} = a + b + c$ olur. Maxterm tablosunda `000` satırının maxtermi de $a + b + c = M_0$'dır. Yani mintermin tümleyeni aynı indisli maxtermdir ve bu bütün indisler için geçerlidir.
5. **Sonuç:** $f = M_0 \cdot M_2 \cdot M_4 \cdot M_6 = \Pi(0,2,4,6)$.

$$\Sigma(1,3,5,7) = \Pi(0,2,4,6), \qquad m_1 + m_3 + m_5 + m_7 = M_0 \cdot M_2 \cdot M_4 \cdot M_6$$

Buradan çıkan kural: minterm biçiminde kullanılmayan sayılar, maxterm biçiminde çarpım olarak kullanılır.

**Soru (hocanın sınıfa sorusu):** Üç değişkenli bir fonksiyonda $\overline{m_0}$ maxterm olarak nedir? **Cevap:** Sınıftan $M_7$ diyen oldu; hoca bunun yanlış olduğunu, doğrusunun $M_0$ olduğunu gösterdi: $\overline{\overline{a}\,\overline{b}\,\overline{c}} = a + b + c = M_0$.

> **Ek bilgi (derste anlatılmadı):** $\Sigma(1,3,5,7)$ fonksiyonu, yalnız $c = 1$ olan satırlarda `1` olduğu için sadeleştirilince doğrudan $f = c$'ye eşittir (python ile doğrulandı). İndirgeme konusu sonraki derste ele alınacaktır.

## 12. Doğruluk Tablosundan Fonksiyon Yazma ve Kapılarla Gerçekleme

### 12.1 Yalnız doğruluk tablosu verilmiş bir fonksiyon

Fonksiyonun ifadesi verilmeden yalnız doğruluk tablosu verilmiş olsun. Altyazıya göre tablo şöyledir:

| Satır | $a$ | $b$ | $c$ | $f$ |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 1 |
| 1 | 0 | 0 | 1 | 1 |
| 2 | 0 | 1 | 0 | 0 |
| 3 | 0 | 1 | 1 | 0 |
| 4 | 1 | 0 | 0 | 1 |
| 5 | 1 | 0 | 1 | 1 |
| 6 | 1 | 1 | 0 | 0 |
| 7 | 1 | 1 | 1 | 0 |

Bu fonksiyon iki türlü yazılabilir (ekrandan, 02:10:00):

**Minterm cinsinden (çarpımlar toplamı):** `1` satırları alınır: 0, 1, 4, 5.

$$f = \Sigma(0,1,4,5) = \overline{a}\,\overline{b}\,\overline{c} + \overline{a}\,\overline{b}c + a\overline{b}\,\overline{c} + a\overline{b}c$$

**Maxterm cinsinden (toplamlar çarpımı):** `0` satırları alınır: 2, 3, 6, 7.

$$f = \Pi(2,3,6,7) = (a+\overline{b}+c)(a+\overline{b}+\overline{c})(\overline{a}+\overline{b}+c)(\overline{a}+\overline{b}+\overline{c})$$

İki ifade birbirine eşittir. Fark şudur: birincisi **çarpımlar toplamı** (VE'lenmiş terimlerin VEYA'sı), ikincisi **toplamlar çarpımı**dır (VEYA'lanmış terimlerin VE'si). Artık yalnız doğruluk tablosu verilse bile fonksiyon bu şekilde uzun uzun yazılabilir; gerekirse daha sonra teoremlerden yararlanılarak indirgenebilir.

> **Ek bilgi (derste anlatılmadı):** Bu tablodaki fonksiyon yalnız $b = 0$ olan satırlarda `1` olduğu için indirgendiğinde $f = \overline{b}$ olur (python ile doğrulandı).

### 12.2 Çarpımlar toplamının kapılarla gerçeklenmesi

Hoca, çarpımlar toplamı ifadesini lojik kapılarla çizdi (ekrandan, 02:10:00, 02:15:00):

1. $a$, $b$, $c$ girişlerinin her birinin altına bir NOT kapısı konur; böylece hem $a$, $b$, $c$ hem de $\overline{a}$, $\overline{b}$, $\overline{c}$ hatları elde edilir.
2. Her minterm üç girişli bir AND kapısıyla üretilir:
   - 1. kapı: $\overline{a}$, $\overline{b}$, $\overline{c}$ → $\overline{a}\,\overline{b}\,\overline{c}$
   - 2. kapı: $\overline{a}$, $\overline{b}$, $c$ → $\overline{a}\,\overline{b}c$
   - 3. kapı: $a$, $\overline{b}$, $\overline{c}$ → $a\overline{b}\,\overline{c}$
   - 4. kapı: $a$, $\overline{b}$, $c$ → $a\overline{b}c$
3. Dört AND kapısının çıkışları dört girişli bir OR kapısında toplanır ve $f$ çıkışı elde edilir.

Hoca daha önce kapıları hep iki girişli örneklemişti; burada üç ve dört girişli kapılar kullanıldı.

### 12.3 Toplamlar çarpımının kapılarla gerçeklenmesi

Aynı fonksiyon diğer yönden de gerçeklenebilir. Bu kez her maxterm üç girişli bir OR kapısıyla üretilir (örneğin bir kapının girişleri $\overline{a}$, $\overline{b}$, $\overline{c}$ olur). Dört OR kapısının çıkışları dört girişli bir AND kapısında çarpılır ve $f$ elde edilir. İki devrenin çıkışı birbirine eşittir; çünkü aynı fonksiyon bir kez çarpımlar toplamı, bir kez toplamlar çarpımı biçiminde farklı kapılarla gerçeklenmiştir.

**Soru:** Toplamlar çarpımında çarpma işlemi olması için kapıların seri mi bağlanması gerekiyor? **Cevap:** Hayır. Her maxterm kendi üç girişli kapısında oluşur; sonra bu terimlerin çıkışları bir kapıda tek tek çarpılır. Kapı devrelerinde seri-paralellik diye bir kavram yoktur. Kapıları sayfada alt alta ya da yan yana çizmenin bir önemi yoktur; önemli olan çıkışları alıp bir yerde birleştirip çarpmaktır.

## Örnek Sorular

**1. Sadeleştirme (derste sözlü, 01:17:26)**

$ab + \overline{a}c + bc$ ifadesinin $ab + \overline{a}c$'ye eşit olduğunu Boole cebri teoremleriyle gösteriniz.

> **Çözüm (derste, ipucuyla):** $bc = bc(a + \overline{a}) = abc + \overline{a}bc$. İfade $ab(1 + c) + \overline{a}c(1 + b) = ab + \overline{a}c$ olur. <!-- BELİRSİZ: tahtadaki çözüm karede görünmüyor; adımlar altyazıdan kuruldu. -->

**2. Minterm biçimi (ekrandan, 01:45:00)**

$f(a,b,c) = ab + \overline{a}c$ fonksiyonunu Shannon teoremini kullanarak minterm cinsinden yazınız.

> **Çözüm (derste):** Doğruluk tablosunda $f$; 1, 3, 6, 7 numaralı satırlarda `1`'dir. $f = \overline{a}\,\overline{b}c + \overline{a}bc + ab\overline{c} + abc = \Sigma(1,3,6,7)$.

**3. Maxterm biçimi, iki değişken (ekrandan, 01:50:00)**

$F(a,b) = a \cdot b$ fonksiyonunu maksimum terimler cinsinden ifade ediniz.

> **Çözüm (derste):** `0` satırları `00`, `01`, `10`'dur. $F = (a+b)(a+\overline{b})(\overline{a}+b) = \Pi(0,1,2)$.

**4. Maxterm biçimi, üç değişken (derste sözlü, 01:54:19; ekrandan, 01:55:00)**

$f(a,b,c) = ab + \overline{a}c$ fonksiyonunu maksimum terimler cinsinden yazınız.

> **Çözüm (derste):** `0` satırları 0, 2, 4, 5'tir. $f = (a+b+c)(a+\overline{b}+c)(\overline{a}+b+c)(\overline{a}+b+\overline{c}) = \Pi(0,2,4,5)$.

**5. Neden `1` satırları alınmıyor? (derste sözlü, 01:53:25)**

Bir fonksiyonu maxtermlerle yazarken neden fonksiyonun `1` olduğu satırlar alınmaz?

> **Çözüm (derste):** Shannon'ın çarpım açılımında her parantez $M_i + f(\dots)$ biçimindedir. Fonksiyon değeri `1` ise parantez `1` olur ve çarpımı değiştirmez; yalnız değeri `0` olan satırların maxtermleri çarpımda kalır.

**6. Kanonik biçimler arasında dönüşüm (ekrandan, 02:00:00)**

$f(a,b,c) = \Sigma(1,3,5,7)$ fonksiyonunu maksimum terimler biçiminde ifade ediniz.

> **Çözüm (derste):** $\overline{f} = \Sigma(0,2,4,6)$; De Morgan ile $f = \overline{m_0}\,\overline{m_2}\,\overline{m_4}\,\overline{m_6} = M_0 M_2 M_4 M_6 = \Pi(0,2,4,6)$.

**7. Mintermin tümleyeni (derste sözlü, 02:01:47)**

Üç değişkenli bir fonksiyonda $m_0$ nedir, $\overline{m_0}$ maxterm olarak hangisidir?

> **Çözüm (derste):** $m_0 = \overline{a}\,\overline{b}\,\overline{c}$; $\overline{m_0} = a + b + c = M_0$ (sınıftan gelen $M_7$ cevabı yanlıştır).

**8. Doğruluk tablosundan iki kanonik biçim (derste sözlü, 02:05:23; ekrandan, 02:10:00)**

Doğruluk tablosu 0, 1, 4, 5 numaralı satırlarda `1`, 2, 3, 6, 7 numaralı satırlarda `0` olan $f(a,b,c)$ fonksiyonunu minterm ve maxterm cinsinden yazınız; çarpımlar toplamı biçimini lojik kapılarla gerçekleyiniz.

> **Çözüm (derste):** $f = \Sigma(0,1,4,5) = \overline{a}\,\overline{b}\,\overline{c} + \overline{a}\,\overline{b}c + a\overline{b}\,\overline{c} + a\overline{b}c$ ve $f = \Pi(2,3,6,7) = (a+\overline{b}+c)(a+\overline{b}+\overline{c})(\overline{a}+\overline{b}+c)(\overline{a}+\overline{b}+\overline{c})$. Devre: üç NOT kapısı, dört adet üç girişli AND kapısı ve bunların çıkışlarını toplayan dört girişli bir OR kapısı.

## Dersin Toparlaması

Bu derste lojik devrelerin matematiksel temeli olan Boole cebri kuruldu. Önce üç temel işlem (VE, VEYA, DEĞİL) doğruluk tabloları, anahtarlı devre karşılıkları ve zaman diyagramlarıyla; ardından bunlardan türetilen NAND, NOR, XOR ve XNOR kapıları anlatıldı. Bu işlemlerin kümeler cebrindeki kesişim, birleşim ve tümleme ile karşılığı gösterildi; Boole cebrinin aksiyomları ve değişme, birleşme, dağılma, fazlalık, yutma, De Morgan, sabit, etkisizlik ve yutan sabit teoremleri verildi.

Dersin ikinci yarısında Shannon teoremiyle bir fonksiyonun değişkenlerine göre açılabileceği gösterildi ve bu açılımdan iki kanonik biçime ulaşıldı: fonksiyonun `1` satırlarının mintermlerinin toplamı ($\Sigma$, çarpımlar toplamı) ve `0` satırlarının maxtermlerinin çarpımı ($\Pi$, toplamlar çarpımı). $\overline{m_i} = M_i$ ilişkisiyle iki biçim arasında dönüşüm yapıldı; yalnız doğruluk tablosu verilen bir fonksiyon her iki biçimde yazılıp kapılarla gerçeklendi. Bir sonraki derste lojik fonksiyonların indirgenmesi ele alınacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
