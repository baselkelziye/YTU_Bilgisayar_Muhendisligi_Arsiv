# Ders 2 Genişletilmiş Notu: Kombinasyonel İnşa Blokları: Dekoder, DEMUX, Enkoder, Toplayıcılar ve Flip-Floplara Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri ve Hiyerarşik Tasarım
- 2. Dekoderler
- 3. Dekoder ile Fonksiyon Gerçekleme ve Dekoder Ağacı
- 4. Demultiplexer (DEMUX)
- 5. Enkoder ve Öncelikli Enkoder
- 6. Yarım ve Tam Toplayıcılar
- 7. Çok Bitli Bloklar ve Ripple Carry Toplayıcı
- 8. Toplayıcı/Çıkarıcı
- 9. Eşitlik Karşılaştırıcısı ve Üç Durumlu Tampon
- 10. Ardışıl Devrelere Giriş: Latch ve Flip-Floplar
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Yeri ve Hiyerarşik Tasarım

Ders, sayısal lojik tekrarının devamıdır. Önceki derste sayı sistemleri işlenmiş, kombinasyonel lojik inşa bloklarına geçilmiş ve ilk olarak çoklayıcılar (multiplexer, MUX) görülmüştü. Hoca, bu dersin Mano ve Kime kitabının 3. bölümüne karşılık geldiğini, 2. bölümün önceki hafta özetle geçildiğini söyler. Anlatım tablet üzerinde, "01 Digital Logic Review" slaytlarına ve boş sayfalara elle yazılarak yapılır; slaytlardaki bazı şekillerin kaynağı Brown ve Vranesic olarak verilmiştir (ekrandan, 00:15:00).

Tekrar için 2x1 MUX ele alınır: $s = 0$ iken $f = w_0$, $s = 1$ iken $f = w_1$. Slaytta bu blok hem çarpımların toplamı (iki AND ve bir OR) hem de iletim kapılarıyla (transmission gate) gösterilir (ekrandan, 00:15:00). Ardından MUX $n \times 1$ olarak genelleştirilir: $n$ veri girişi, $\log_2 n$ seçim ucu ve tek çıkış.

### 1.1 Hiyerarşik devre tasarımı

Ders boyunca izlenecek yol şudur: önce en basit yapı lojik kapılarla kurulur, sonra bu yapı kullanılarak daha karmaşık bir yapı kurulur. Örneğin 2x1 MUX'lardan 4x1 MUX, 4x1 MUX'lardan 16x1 MUX elde edilir. Bu tür tasarıma **hiyerarşik devre tasarımı** denir. Bir kez tasarlanan blok kapalı bir kutu içine alınır; artık içindeki kapılarla, transistörlerle ya da akan akımla ilgilenilmez. Kutunun nasıl çalıştığı yalnız doğruluk tablosuyla bilinir ve blok istenildiği kadar çoğaltılarak yeni kombinasyonel inşa blokları kurulur.

## 2. Dekoderler

### 2.1 Tanım ve enable girişi

Dekoder (kod çözücü) $n$ girişli ve $2^n$ çıkışlı bir bloktur; bu yüzden $n \times 2^n$ dekoder diye anılır. Hoca, yalnız dekoderde değil bütün inşa bloklarında bir **enable** (yetkilendirme) girişi bulunduğunu söyler: enable verilmezse blok çıkış üretmemelidir. Enable 0 iken girişler ne olursa olsun bütün çıkışlar 0'dır. Enable, çıkışları aktif eden, başka bir deyişle tasarlanan bloğun çalışmasını sağlayan uçtur.

Dekoderler ileride sıkça kullanılacaktır. Örneğin RAM ya da ROM'un adresleme kısmında, verilen adrese ulaşmak için adres çözme amacıyla kullanılırlar.

### 2.2 2x4 dekoder

2x4 dekoderin doğruluk tablosu (ekrandan, 00:25:00):

| En | $w_1$ | $w_0$ | $y_3$ | $y_2$ | $y_1$ | $y_0$ |
|---|---|---|---|---|---|---|
| 1 | 0 | 0 | 0 | 0 | 0 | 1 |
| 1 | 0 | 1 | 0 | 0 | 1 | 0 |
| 1 | 1 | 0 | 0 | 1 | 0 | 0 |
| 1 | 1 | 1 | 1 | 0 | 0 | 0 |
| 0 | - | - | 0 | 0 | 0 | 0 |

Enable 0 iken girişler "-" ile gösterilir, yani önemsizdir; çıkış her durumda 0000'dır. Enable 1 iken girişin her kombinasyonunda çıkışlardan **yalnız biri** 1 olur. Hoca bunu dekoderin çalışma stratejisinin en basit anlatımı ve çok kritik bir nokta olarak vurgular. Çıkışların sırası tersten de ($y_0, y_1, \ldots$) yazılabilir; önemli olan hangi girişin hangi çıkışa karşılık geldiğidir.

Doğruluk tablosundan devreye geçmek için öğrenciler sohbetten minterm ya da Karnaugh haritası önerdi. Hoca ikisinin de olabileceğini, ama burada mintermle yazmanın çok uygun olduğunu söyler. Enable $E$ diye kısaltılarak mintermler yazılır (ekrandan, 00:25:00):

- 0. minterm ($m_0$): $E\,w_1'w_0'$
- 1. minterm ($m_1$): $E\,w_1'w_0$
- 2. minterm ($m_2$): $E\,w_1w_0'$
- 3. minterm ($m_3$): $E\,w_1w_0$

Bir çıkış mintermler cinsinden $y = m_0 M_0 + m_1 M_1 + m_2 M_2 + m_3 M_3$ biçiminde yazılır; burada $M_i$ o satırdaki çıkış değeridir. $y_0$ sütununda yalnız ilk satır 1 olduğu için diğer terimler düşer ve $y_0 = E\,w_1'w_0'$ kalır. Derste hoca ilk olarak $w_0$'ı tümleyensiz yazdı; bir öğrenci $w_0$'ın değili olması gerektiğini söyledi ve hoca düzeltti. Aynı şekilde $y_1 = E\,w_1'w_0$, $y_2 = E\,w_1w_0'$, $y_3 = E\,w_1w_0$. Sonuç olarak dekoderde **her çıkış doğrudan ilgili minterme eşittir**; bu yüzden dekoder tasarlamak zor değildir.

Devrede $w_0$ ve $w_1$ birer NOT kapısından geçirilerek tersleri de hazır tutulur. Dört AND kapısının her birine iki seçim sinyali (ya da tersleri) ve enable girer; enable bütün kapılara tersiz olarak verilir (ekrandan, 00:25:00).

### 2.3 3x8 dekoder: aktif 1 ve aktif 0 çıkış

Sonra $n \times 2^n$ dekoderin $n = 3$ hali, yani 3x8 dekoder tasarlanır. Tasarıma başlamadan önce iki şeyin bilinmesi gerekir: enable aktif 1 mi aktif 0 mı, çıkışlar aktif 1 mi aktif 0 mı. Hoca bunun genelde soruda verileceğini söyler. Girişler $C, B, A$ (C en anlamlı), bir enable ve $Y_0\ldots Y_7$ çıkışları vardır.

**Aktif 1 çıkış.** Seçilen çıkış 1, diğerleri 0'dır. Doğruluk tablosunda (E = 1 iken) köşegen üzerindeki değerler 1, geri kalan her yer 0'dır; hoca bunu birim matrise benzetir. Enable 0 iken bütün çıkışlar 0'dır. Enable bir kenara bırakılırsa:

- $Y_0 = C'B'A'$
- $Y_1 = C'B'A$
- $Y_2 = C'BA'$
- ... ve genel olarak $Y_i$ = $i$. minterm.

Buradan önemli bir sonuç çıkar: bir fonksiyonun mintermleri gerekiyorsa doğrudan bir dekoder bloğu konup onun üzerine inşa edilebilir (bkz. Bölüm 3).

**Aktif 0 çıkış.** Aynı blok bu kez $\overline{Y_0}, \overline{Y_1}, \ldots, \overline{Y_7}$ çıkışlarıyla çizilir. Tümleme şemada iki biçimde gösterilir: çıkış ucuna yuvarlak konur ve sembolün üstüne çizgi çekilir. Aktif çıkış 0 olur, diğerleri 1. Örneğin 001 girişinde aktif 1 çıkışlı dekoderin çıkışı tek bir 1 içerirken, aktif 0 çıkışlıda o konumda tek bir 0 bulunur. Doğruluk tablosunda köşegen 0, geri kalan her yer 1'dir (ekrandan, 00:40:00).

Derste bir öğrenci hocanın gösterdiği bir örnekte 000 girişinde ilk çıkışın seçilmesi gerektiğini fark etti; hoca hatayı kabul etti ve doğruluk tablosunun bunu netleştireceğini söyledi.

Aktif 0 durumda $\overline{Y_0}$'ı mintermlerle yazmak istersek 1 olan yedi satırın hepsini toplamak gerekir; hoca bunun mümkün ama mantıksız olduğunu söyler. Bir öğrencinin önerdiği gibi **maxterm** (toplamların çarpımı) kullanılır: yalnız 0 olan satıra bakılır ve o satırı 0 yapan toplam terimi yazılır (ekrandan, 00:45:00):

- $\overline{Y_0} = C + B + A$ (enable varsa $E' + C + B + A$)
- $\overline{Y_1} = C + B + A'$
- $\overline{Y_7} = C' + B' + A'$

Hoca $\overline{Y_1}$'i önce yanlış yazdı; bir öğrencinin uyarısıyla $A' + B + C$ olarak düzeltti. Özetle aktif 0 çıkışlı dekoderde çıkışları maxtermlerle ifade etmek daha kolaydır.

**Aktif 0 enable.** Enable de aktif 0 olabilirdi. O zaman şemada enable girişinin üstüne çizgi çekilir ve uca yuvarlak konur. Bu durumda $E = 0$ verildiğinde çıkışlar aktif olur.

**Soru:** Enable biti de terslenir mi, yoksa pinde bir değişiklik yok mu? **Cevap:** Şu ana kadar enable hakkında bir şey söylenmedi; iki şemada da enable 1 verilince devre çalışır. İstenseydi enable da aktif 0 yapılabilirdi.

## 3. Dekoder ile Fonksiyon Gerçekleme ve Dekoder Ağacı

### 3.1 3x8 dekoder ile tam toplayıcı

Ekrandaki soru: "3x8'lik dekoder ile full adder (tam toplayıcı) gerçekleyiniz." Tam toplayıcı yarım toplayıcıdan farklı olarak iki biti ($A$, $B$) ve bir de elde girişini ($C_{in}$) toplar; çıkışta toplam ($S$) ve çıkış eldesi ($C_{out}$) üretir. Yani 3 giriş, 2 çıkış vardır. Hoca, ilk yapılması gerekenin her zaman doğruluk tablosunu kurmak olduğunu söyler (ekrandan, 00:55:00):

| Satır | A | B | $C_{in}$ | $C_{out}$ | S |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 0 |
| 1 | 0 | 0 | 1 | 0 | 1 |
| 2 | 0 | 1 | 0 | 0 | 1 |
| 3 | 0 | 1 | 1 | 1 | 0 |
| 4 | 1 | 0 | 0 | 0 | 1 |
| 5 | 1 | 0 | 1 | 1 | 0 |
| 6 | 1 | 1 | 0 | 1 | 0 |
| 7 | 1 | 1 | 1 | 1 | 1 |

Lojik kapılarla zaten yapılabilir, ama soru dekoder kullanılmasını istiyor. $C_{out}$ mintermlerle yazılır:

$$C_{out} = A'BC_{in} + AB'C_{in} + ABC_{in}' + ABC_{in}$$

Bu terimlerin her biri dekoderin bir çıkışıdır. Dekoderin girişine en anlamlı bit en üstte olacak şekilde $A$, $B$, $C_{in}$ bağlanır (dekoderin $C$, $B$, $A$ uçlarına). Çıkışlardan 3, 5, 6 ve 7 numaralılar bir OR kapısına bağlanınca $C_{out}$ elde edilir; OR kullanılmasının nedeni mintermlerin toplanmasıdır. Benzer şekilde

$$S = A'B'C_{in} + A'BC_{in}' + AB'C_{in}' + ABC_{in}$$

olduğundan 1, 2, 4 ve 7 numaralı çıkışlar ikinci bir OR kapısına girer (ekrandan, 00:55:00). Hoca, artık mintermleri tek tek yazmaya bile gerek olmadığını, doğruluk tablosunda 1'lerin hangi satırlarda olduğuna bakmanın yeteceğini söyler.

**Soru:** Yukarıdaki $C_{out}$ ifadesinde terimlerin arasındakiler artı değil mi? **Cevap:** Evet, artıdır; terimleri vurgulamak için altlarını çizmek karışıklık yaratmış.

### 3.2 2x4 dekoderlerle 4x16 dekoder (dekoder ağacı)

Bu kez tasarım yapmak yerine hazır bir tasarım incelenir: slayttaki "A 4-to-16 decoder built using a decoder tree" (ekrandan, 01:00:00). Oluşturulacak 4x16 dekoderin dört girişi ($D, C, B, A$), bir enable'ı ve $y_0\ldots y_{15}$ olmak üzere 16 çıkışı olmalıdır.

Yapı şöyledir:

- Soldaki 2x4 dekoderin girişleri $w_2$, $w_3$ ve $En$'dir.
- Bu dekoderin $y_0, y_1, y_2, y_3$ çıkışları sağdaki dört 2x4 dekoderin $En$ uçlarına gider.
- $w_0$ ve $w_1$ sağdaki dört dekoderin hepsine paralel bağlıdır.
- Sağdaki dekoderler sırasıyla $y_0$–$y_3$, $y_4$–$y_7$, $y_8$–$y_{11}$, $y_{12}$–$y_{15}$ çıkışlarını üretir.

Çalışma, girişlere değer verilerek izlenir. Önce bütün girişler 0 olsun. Soldaki dekoder 00 aldığı için yalnız $y_0$ çıkışını 1 yapar; diğer çıkışları 0 olduğundan aşağıdaki üç blok pasif kalır. Yalnız en üstteki blok çalışır ve ona da 00 girdiği için $y_0 = 1$ olur.

Sonra $D = 1$, diğerleri 0 olsun. Hoca önce hangi girişin en yüksek anlamlı biti temsil ettiğini sorar; bir öğrenci $w_2$ ile $w_3$'ün en anlamlı bitler olduğunu söyler ve hoca katılır. Sıralama $w_3, w_2, w_1, w_0$'dır, yani $D \to w_3$. Bu durumda soldaki dekodere $w_3w_2 = 10$ gider; hoca önce 01 diye okuyup düzeltir. Seçici 2 numaralı çıkışı, yani üçüncü bloğu açar. O bloğa 00 girdiği için $y_8$ aktif olur.

> **Hocanın vurgusu:** En yüksek anlamlı bitteki tek bir değişiklik çıkışı 0'dan 8'e taşıdı. Bu yüzden dekoderlerin girişlerine bitlerin hangi sırayla bağlandığı çok önemlidir; ters bağlansaydı istenen işlev elde edilmezdi.

Bir öğrenci sohbetten bunun üç kez sola kaydırmaya benzediğini, $2^3 = 8$ olduğunu yazdı; hoca bunu doğruladı: bitler kaydırılmış gibi olur. Son olarak enable 0 verilirse girişler ne olursa olsun soldaki dekoderin bütün çıkışları 0 olur ve bu çıkışlar dört bloğun enable'larını beslediği için bütün çıkışlar 0 olur.

## 4. Demultiplexer (DEMUX)

DEMUX, MUX'un tersidir; şekil olarak da tersi gibi çizilir. MUX'ta $n$ giriş, $\log_2 n$ seçim ucu ve tek çıkış vardı; seçilen giriş çıkışa aktarılıyordu. DEMUX'ta ise tek veri girişi, seçim uçlarına göre çıkışlardan birine aktarılır. $1 \times N$ DEMUX diye adlandırılır ve $\log_2 N$ seçim (kontrol) ucu vardır.

1x4 DEMUX'ta bir veri girişi ($A$; slaytta $I$), iki seçim ucu ($S_1$, $S_0$) ve dört çıkış ($Q_0\ldots Q_3$; slaytta $O_0\ldots O_3$) bulunur. Doğruluk tablosu (ekrandan, 01:10:00):

| $S_1$ | $S_0$ | $Q_3$ | $Q_2$ | $Q_1$ | $Q_0$ |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | A |
| 0 | 1 | 0 | 0 | A | 0 |
| 1 | 0 | 0 | A | 0 | 0 |
| 1 | 1 | A | 0 | 0 | 0 |
| - | - | 0 | 0 | 0 | 0 |

Son satırda seçim uçları tanımlı değilken bütün çıkışlar 0'dır; hoca bunun bir ölçüde enable gibi düşünülebileceğini söyler. Örneğin $S_1S_0 = 00$ ise çıkış $(0, 0, 0, A)$, $01$ ise $(0, 0, A, 0)$ olur.

**Soru:** $A$ bir bit olmak zorunda mı, daha uzun bir şey olabilir mi? **Cevap:** Şu an tek bitlik konuşuluyor; ileride $n$ bitlik hallere genişletilecek.

**Soru:** $A$ sıfır olursa çıkış hep sıfır mı olur? **Cevap:** Olabilir; çıkış $A$'ya bağlıdır. Veri girişinde ne olduğu bilinmediği için genel bir sembol kullanılır. Örneğin bir çıkış sürekli seçili kalırken hattan 1010 gönderilirse, o çıkışta da 1010 dizisi görülür.

Bir öğrencinin önerdiği gibi seçim uçlarının mintermi veri girişiyle AND'lenerek çıkışlar bulunur. Bu kez mintermin karşısına 1 yerine $A$ yazılır:

- $Q_0 = S_1'S_0'A$
- $Q_1 = S_1'S_0A$
- $Q_2 = S_1S_0'A$
- $Q_3 = S_1S_0A$

Devrede $S_1$ ve $S_0$'ın tersleri NOT kapılarıyla hazırlanır; her çıkış üç girişli bir AND kapısıdır ve $A$ dört kapıya da girer (ekrandan, 01:10:00).

## 5. Enkoder ve Öncelikli Enkoder

### 5.1 Enkoder

Enkoder, dekoderin tersi olarak düşünülebilir. Dekoder $n \times 2^n$ iken enkoder $2^n \times n$'dir. Bir şart vardır: **girişlerden yalnız biri 1 olmalıdır**. Birden fazla giriş 1 olursa yapı enkodere uymaz. Bir dekoderin çıkışları enkodere bağlanırsa sorun olmaz, çünkü dekoderde zaten yalnız bir çıkış aktiftir; ama girişlere başka değerler bağlanacaksa bu şart mutlaka gözetilmelidir.

4x2 enkoder, dört girişten hangisi 1 ise onun sıra numarasını kodlar (ekrandan, 01:30:00):

| $w_3$ | $w_2$ | $w_1$ | $w_0$ | $y_1$ | $y_0$ |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 1 | 0 | 0 |
| 0 | 0 | 1 | 0 | 0 | 1 |
| 0 | 1 | 0 | 0 | 1 | 0 |
| 1 | 0 | 0 | 0 | 1 | 1 |

Bir öğrenci minterm ile yazmayı önerir; hoca bunun sonuç vereceğini ama çok devre elemanı gerektirebileceğini söyler. Başka bir öğrencinin önerdiği Karnaugh haritası daha uygundur. Dört girişle $2^4 = 16$ kombinasyon vardır, ama tabloda yalnız dördü tanımlanmıştır; örneğin 0000 için ne olacağı yazılmamıştır. Yazılmayan bütün kombinasyonlar **don't care** (X) olarak kabul edilir.

$y_0$ için harita, satırlar $w_3w_2$ ve sütunlar $w_1w_0$ (00, 01, 11, 10 sırasıyla) olacak şekilde kurulur (ekrandan, 01:30:00):

| $w_3w_2$ \ $w_1w_0$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 00 | X | 0 | X | 1 |
| 01 | 0 | X | X | X |
| 11 | X | X | X | X |
| 10 | 1 | X | X | X |

Gruplar olabildiğince büyük seçilir: $w_1 = 1$ olan iki sütun (11 ve 10) bir grup, $w_3 = 1$ olan iki satır (11 ve 10) ikinci bir grup olur. Birinci grupta $w_0$ 0 da olsa 1 de olsa değer değişmediği için $w_0$ yazılmaz, yalnız $w_1$ kalır; ikinci gruptan $w_3$ gelir:

$$y_0 = w_1 + w_3$$

Bir öğrenci yalnız köşeleri kullanarak tek grup yapılıp yapılamayacağını sordu; hoca hangisi en basit sonucu veriyorsa onun yeterli olduğunu söyledi. $y_1$ için de aynı işlem yapılır; 1'ler $0100$ ve $1000$ konumlarındadır, sekizli gruplar alınarak

$$y_1 = w_2 + w_3$$

bulunur. Dikkat çekici olan, ne $y_0$'da ne $y_1$'de $w_0$'ın kullanılmasıdır; devrede $w_0$ tek başına boşta kalır (ekrandan, 01:30:00). Mintermlerle yazılsaydı don't care'ler kullanılamayacağı için çok daha karmaşık ifadeler çıkardı.

### 5.2 Öncelikli enkoder

Düz enkoderde tek bir girişin 1 olması gerekiyordu; bu şartın sağlanmadığı durumlar için **öncelikli enkoder** (priority encoder) üretilmiştir. Bazı mikroişlemcilerde, özellikle kesme kısmında, kesme önceliklerinin belirlenmesinde kullanılır.

Yapı enkoderle aynıdır; tek fark girişleri anlam sırasına göre, en yüksek öncelikliden en düşüğe doğru taramasıdır. İlk gördüğü 1'e göre çıkışı üretir, ondan sonraki girişlere bakmaz. Slayttaki tanım (ekrandan, 01:35:00): $2^n$ ikili giriş, $n$ ikili çıkış ve bir "valid" (geçerli) çıkışı vardır; birden fazla giriş 1 olabilir ve en yüksek öncelikli giriş kodlanır (MSB en yüksek, LSB en düşük öncelik).

4 girişli öncelikli enkoderin davranışı:

- Bütün girişler 0 ise geçerli bir çıkış yoktur; $z = 0$ olur ve $y_1y_0$ önemsizdir.
- $0001$ ise çıkış $00$, $z = 1$.
- $001X$ ise (son bit ne olursa olsun) çıkış $01$, $z = 1$.
- $1XXX$ ise diğer bitler ne olursa olsun çıkış $11$, $z = 1$.

## 6. Yarım ve Tam Toplayıcılar

Bu bölümle birlikte temel kombinasyonel bloklardan aritmetik işlemlere yönelik inşa bloklarına geçilir; amaç ALU'nun temellerini oluşturmaktır. Önce tek bitlik toplama bloğu tasarlanacak, sonra bu bloklar arka arkaya konarak $n$ bitlik toplama yapılacaktır.

**Soru (hoca):** Yarım toplayıcı ile tam toplayıcı arasındaki fark nedir? **Cevap (öğrenci):** Yarım toplayıcıya elde gelmez ama ondan elde çıkar. Hoca tamamlar: yarım toplayıcı (HA) yalnız $A$ ve $B$'yi alır, toplam ve elde üretir; tam toplayıcı (FA) bunlara dışarıdan gelen eldeyi de katar.

### 6.1 Yarım toplayıcı

Doğruluk tablosu: $00 \to (C, S) = (0, 0)$, $01 \to (0, 1)$, $10 \to (0, 1)$, $11 \to (1, 0)$. $C_{out}$ sütununda yalnız bir 1 vardır, bu yüzden tek minterm yeterlidir: $C_{out} = AB$ (öğrenciler sohbetten "A çarpı B" ve "AND ile" diye cevap verdi). $S$ sütununda iki 1 vardır:

$$S = A'B + AB' = A \oplus B$$

Hoca bunun XOR kapısı olduğunun görülmesi gerektiğini söyler. Devrede bir XOR ve bir AND kapısı kullanılır.

Hoca burada bir soyutlama seviyesi tanımlar: HA artık girişi $A$, $B$ ve çıkışı $S$, $C_{out}$ olan bir kutudur. Bundan sonra "yarım toplayıcı" denince böyle bir bloğun elde olduğu varsayılır ve içiyle ilgilenilmez.

### 6.2 Tam toplayıcı

Tam toplayıcının doğruluk tablosu Bölüm 3.1'dekiyle aynıdır. $S$ için 3 değişkenli Karnaugh haritası kurulur (satırlar $AB$ = 00, 01, 11, 10; sütunlar $C_{in}$ = 0, 1) (ekrandan, 01:50:00):

| $AB$ \ $C_{in}$ | 0 | 1 |
|---|---|---|
| 00 |  | 1 |
| 01 | 1 |  |
| 11 |  | 1 |
| 10 | 1 |  |

1'ler çapraz dizildiği için gruplanamaz; bu desen XOR'u gösterir:

$$S = A \oplus B \oplus C_{in}$$

$C_{out}$ da harita ile bulunabilirdi; hoca yalnız slayttaki biçime uydurmak için onu tablodan mintermlerle yazar:

$$C_{out} = A'BC_{in} + AB'C_{in} + ABC_{in}' + ABC_{in}$$

İlk iki terimde $C_{in}$ ortak çarpan olarak alınır: $C_{in}(A'B + AB') = C_{in}(A \oplus B)$. Son iki terimde $AB$ ortak çarpandır: $AB(C_{in}' + C_{in}) = AB \cdot 1$. Sonuç:

$$C_{out} = C_{in}(A \oplus B) + AB$$

Devrede önce $A \oplus B$ alınır; bu çıkış hem $C_{in}$ ile AND'lenip $AB$ ile OR'lanarak $C_{out}$'u, hem de $C_{in}$ ile XOR'lanarak $S$'yi üretir. Hoca, $C_{out}$'un doğrudan tablodan yazılmasının amacının bu ortak $A \oplus B$ kapısıyla kapı sayısını azaltmak olduğunu, ama tasarım yaparken buna mecbur olunmadığını, bir kapı fazla kullanmanın yanlış olmayacağını söyler. Bundan sonra FA da girişleri $A$, $B$, $C_{in}$ ve çıkışları $S$, $C_{out}$ olan bir blok olarak soyutlanır.

### 6.3 Yarım toplayıcılarla tam toplayıcı

Ekrandaki soru: "HA'lar ve gerekli lojik kapılar kullanarak FA gerçekleyiniz." HA'yı FA'dan ayıran şey eldeyi hesaba katmamasıdır. Bu yüzden ilk HA'nın sonucu, eldeyle birlikte ikinci bir HA'ya sokulur. İkinci HA'nın toplamı $S$ olur; iki HA'nın elde çıkışları OR'lanınca çıkış eldesi bulunur (ekrandan, 01:55:00):

```text
x_i, y_i -> HA1 -> s1, c1
s1, c_i  -> HA2 -> s_i, c2
c1, c2   -> OR  -> c_(i+1)
```

Ekrandaki ikinci soru: "Sadece HA'lar kullanarak FA gerçekleyiniz." Bu kez OR kapısı da HA ile taklit edilmelidir. OR'un yerine üçüncü bir HA konur ve iki elde onun girişlerine bağlanır. Hangi çıkış kullanılacağı sorulunca bir öğrenci $S$'ye bağlanması gerektiğini söyler; hoca onaylar (ekrandan, 02:00:00):

```text
A, B     -> HA1 -> S1, C1
S1, Cin  -> HA2 -> S,  C2
C1, C2   -> HA3 -> S çıkışı = Cout (C çıkışı kullanılmaz)
```

> **Ek bilgi (derste anlatılmadı):** HA3'ün toplam çıkışı $C_1 \oplus C_2$'dir. $C_1 = 1$ için $A = B = 1$, bu durumda $S_1 = 0$ ve $C_2 = 0$ olur; yani iki elde aynı anda 1 olamaz. Bu yüzden $C_1 \oplus C_2 = C_1 + C_2$ olur ve XOR, OR'un yerini tutar.

## 7. Çok Bitli Bloklar ve Ripple Carry Toplayıcı

### 7.1 Neden çok bit?

Şimdiye kadar yapılanlar altyapıydı; gerçek dünyada hiçbir şey tek bitlik çalışmaz. Bilgisayarlar 32 ya da 64 bitliktir (hoca, yeni düzende hemen hepsinin 64 bite geçtiğini söyler), mikrodenetleyicilerin 8 ve 16 bitlik sürümleri vardır. Bu yüzden tek bitlik bloklar çoğaltılarak çok bitlik hale getirilmelidir.

Bilgisayar donanımı şemalarında, üzerine eğik bir çizgi ve yanına bir sayı konmuş hat tek bir teli değil bir **yol (bus)** yapısını gösterir. Örneğin yanında 8 yazan hat, içinde 8 bitin aktığı bir yol demektir.

### 7.2 Çok bitli 4x1 MUX

Slayttaki 8 bitlik 4x1 MUX'ta dört girişin her biri ($w_0\ldots w_3$) ve çıkış ($f$) 8 bitliktir; seçim uçları $s_1 s_0$'dır. MUX girişi seçim uçlarına göre çıkışa aktardığı için girişte kaç bit varsa çıkışta da o kadar bit vardır (ekrandan, 02:05:00).

Nasıl kurulacağı tek bitlik 4x1 MUX'tan düşünülür: her bit için bir MUX konur, 8 bitin her biri ayrı bir MUX'a girer. Bir öğrencinin dediği gibi bütün MUX'ların seçim uçları aynı sinyallere bağlanır. Böylece $s_1s_0 = 00$ iken bütün MUX'lar kendi $w_0$ girişini seçer; birinci MUX $w_0$'ın 0. bitini, ikincisi 1. bitini aktarır. 8 bitlik giriş yolu açılınca içinde 8 tel olduğu görülür; her tel ilgili bitin MUX'una gider, $w_1$ yolundaki teller de aynı şekilde dağıtılır. Bu yöntem MUX'a özgü değildir, diğer inşa bloklarına da uygulanır.

**Soru:** Bunun mantığı ne, sekiz kez beklesek aynı şey olmaz mıydı? **Cevap:** O seri işlemeye karşılık gelir. Burada bitleri tek tek bir MUX'tan geçirip beklemek yerine hepsi aynı anda işleme sokulur ve aynı anda çıkar; fark paralel ile seri işleme arasındaki farktır.

### 7.3 16 bitlik toplayıcı

Slayttaki blokta $X$ ve $Y$ girişleri ve $S$ çıkışı 16 bitlik, $C_{in}$ ve $C_{out}$ ise tek bitliktir (ekrandan, 02:10:00). $C_{in}$ ve $C_{out}$ bulunduğu için bunun bir tam toplayıcı olduğu anlaşılır. Blok 16 bitlik iki sayıyı toplayıp 16 bitlik bir sonuç üretir; örneğin bütün bitler 1 ise elde oluşur ve $C_{out}$ kurulur.

Hoca 4 bitlik küçük bir elle toplama örneğiyle anlatır: en düşük anlamlı bitten başlanır, her basamakta "elde var mı?" diye bakılır ve oluşan elde bir sonraki basamağa aktarılır; $1 + 1$ toplandığında basamak 0 olur ve elde soldaki basamağa geçer. Donanımda da aynısı yapılır: tek bitlik FA'lar yan yana konur ve her birinin $C_{out}$'u solundakinin $C_{in}$'ine bağlanır. En sağdaki FA'nın $C_{in}$'ine, önceden gelen bir elde olmadığı için 0 verilir.

### 7.4 Ripple carry

Hoca bu yapıda pratikte ne sorun olabileceğini sorar.

**Soru:** Bu bloklar birbirini sırayla nasıl takip ediyor, bilgi aynı anda gelmiyor mu? **Cevap:** Bütün $A$ ve $B$ bitleri aynı anda gelir. Ama çalışma sırası aslında belli değildir ve sorunlardan biri budur.

Başta eldelerin hepsi 0 kabul edilsin. Her FA'nın çalışması için bir kapı gecikmesi gerekir. Sağdaki bir FA'nın eldesi değiştikçe soldakinin çıkışı da değişir; çıkışlar bir süre oynar. Bu yüzden yapıya **ripple carry** denir: "ripple" dalgalanma, "carry" de sürekli değişen elde anlamındadır. Bir süre sonra çıkışlar kararlı hale gelir, ama anlık çıkışlar hemen doğru çıkmaz.
<!-- BELİRSİZ: Hoca gecikme için "70 mikrosaniye", "70 milisaniye" ve kararlı hale gelmek için "5 saniye" gibi değerler söylüyor; altyazıda karışık, yalnız örnek amaçlı. -->

> **Ders sonrası not:** Hocanın örnek olarak söylediği mikrosaniye, milisaniye ve saniye mertebesindeki gecikmeler yalnız fikri anlatmak içindir. Büyük olasılıkla gerçek tümleşik devrelerde kapı gecikmeleri nanosaniye ya da daha küçük mertebededir.

**Soru:** Bir süre sonra senkronize oluyor mu? **Cevap:** Kesinlikle; bir noktadan sonra çıkışlar değişmez ve kararlı hale gelir. Ne kadar süre sonra olacağı kapı gecikmelerine bağlıdır.

**Soru:** Sağdan sola sırayla mı kararlı oluyorlar? **Cevap:** Evet. En sağdaki FA $C_0$'ı ürettikten sonra bu değer değişmez, dolayısıyla ilk kararlı çıkış $R_0$ olur. İkinci FA'nın $A$ ve $B$'si zaten hazırdır; eldesi de son halini alınca $R_1$ kararlı olur. Üçüncü ve dördüncü katlar da aynı şekilde devam eder.

Hoca ripple carry sorununun başka yollarla çözülebildiğini söyler ve şimdilik bu kısmı geçer.

## 8. Toplayıcı/Çıkarıcı

$n$ bitlik toplayıcı, ALU sembolüne benzeyen bir blokla gösterilir: $X$ girişi $x_0\ldots x_{n-1}$, $Y$ girişi $y_0\ldots y_{n-1}$, çıkış $s_0\ldots s_{n-1}$, giriş eldesi $c_0$ ve çıkış eldesi $c_n$ (ekrandan, 02:20:00). Amaç aynı bloğun, seçime bağlı olarak hem toplama hem çıkarma yapabilmesidir.

Temel fikir:

$$A - B = A + (B\text{'nin ikiye tümleyeni})$$

Yani $B$ isteğe bağlı olarak ikiye tümleyen haline getirilebilirse toplayıcı çıkarıcı olarak da çalışır. İkiye tümleyen iki adımda bulunur: önce bire göre tümleyen (bütün bitleri tersleme), sonra 1 ekleme.

**Birinci adım: tersleme.** XOR'un doğruluk tablosu: $00 \to 0$, $01 \to 1$, $10 \to 1$, $11 \to 0$; girişler aynıysa 0, farklıysa 1 verir. Hoca, XOR'un bir girişine $X$ verildiğinde diğer girişe ne verilirse çıkışta $X'$ elde edileceğini sorar; bir öğrenci "1 veririz" der. Gerçekten de $Y = 1$ satırlarında $X = 0 \to 1$, $X = 1 \to 0$ olur; XOR bir NOT kapısı gibi davranır. Bu yüzden her $y_i$ bir XOR kapısından geçirilir ve XOR'ların diğer girişleri "Add/Sub control" hattına bağlanır. Kontrol 1 iken $y_0', y_1', \ldots, y_{n-1}'$ elde edilir.

**İkinci adım: 1 ekleme.** Aynı kontrol hattı toplayıcının $c_0$ (giriş eldesi) ucuna da bağlanır. Kontrol 1 iken eldeden gelen 1, terslenmiş sayıya otomatik olarak eklenir ve ikiye tümleme tamamlanır.

Bir öğrencinin isteği üzerine hoca örneği tekrarlar: $111$ sayısının önce bire göre tümleyeni $000$ alınır, sonra 1 eklenince ikiye tümleyeni $001$ bulunur. XOR katmanı birinci adımı, $c_0 = 1$ ikinci adımı yapar.

**Toplama bozulmuş mu?** Kontrole 0 verilirse $c_0 = 0$ olur. Bir şeyi 0 ile XOR'lamak onu değiştirmez, dolayısıyla $y_0, y_1, \ldots, y_{n-1}$ toplayıcıya olduğu gibi gider ve blok bilinen şekilde toplama yapar.

> **Hocanın vurgusu:** Bu, çok akılcı bir tasarımdır: aynı blok, tek bir kontrol bitine göre hem toplama hem çıkarma yapabilir.

## 9. Eşitlik Karşılaştırıcısı ve Üç Durumlu Tampon

### 9.1 Karşılaştırıcı

Bu kısımda mikroişlemcilerin çok bitlik işlemleri hangi lojik bloklarla yaptığına bakılmaya devam edilir; aritmetik işlemlerden sonra karşılaştırma ve lojik işlemlere geçilir. Bir karşılaştırıcı $n$ bitlik $A$ ve $B$ girişlerini alıp örneğin "A, B'den büyük mü?" sorusuna tek bir lojik değerle (1 ya da 0) cevap verebilir. İnsan bunu sayıları onluk tabana çevirerek ya da en anlamlı bitlere bakarak yapar; donanım ise bitleri en yüksek anlamlıdan en düşüğe doğru karşılaştırmalıdır.
<!-- BELİRSİZ: Hocanın büyüklük karşılaştırması için verdiği 5 bitlik sayılar altyazıda karışık okunuyor. -->

Slaytta 4 bitlik eşitlik karşılaştırıcısı gösterilir: çıkış $A = B$ ise 1, $A \neq B$ ise 0'dır (ekrandan, 02:40:00). Her bit kendi konumundaki bitle karşılaştırılmalıdır; bunun için XOR doğru kapıdır, çünkü farklı bitlerde 1, aynı bitlerde 0 üretir.

Örnek: $B = 0001$ ve $A = 1101$. En anlamlı bitlerde $B_3 = 0$, $A_3 = 1$ olduğu için $B_3 \oplus A_3 = 1$ olur; bu sayıların eşit olmadığını gösterir.

Bütün bitler aynıysa her XOR 0 üretir. O halde dört girişi de 0 iken 1 veren bir kapı aranır. Hepsi 1 iken 1 verseydi AND olurdu; burada gereken **NOR** kapısıdır, çünkü NOR (not-or) yalnız bütün girişleri 0 iken 1 verir:

$$(A = B) = \overline{(A_3 \oplus B_3) + (A_2 \oplus B_2) + (A_1 \oplus B_1) + (A_0 \oplus B_0)}$$

### 9.2 Üç durumlu tampon (tri-state buffer)

Hoca öğrencilere tri-state buffer'ı daha önce görüp görmediklerini sorar; sohbetten "aynı hatta birden fazla bağlantı vermek için" ve "Z yüksek empedans" cevapları gelir.

Normal durumda tampon, girişini çıkışa aktarır; $e$ girişi bir enable gibidir. $e = 0$ iken çıkış $Z$ olur: High-Z, yani yüksek empedans. Hoca bunu şöyle açıklar: devreye çok büyük değerli bir direnç bağlanırsa üzerinden neredeyse akım akmaz, dolayısıyla eşdeğeri açık devredir. Yüksek empedans durumunda devre fiziksel olarak hattan kopmaz, sadece hatla ilişkisi kesilir. Bu yüzden aynı hatta başka tri-state tamponlar da bağlanabilir: örneğin $e_1$ ile kontrol edilen $X$ kaynağı ve $e_2$ ile kontrol edilen $V$ kaynağı aynı $F$ hattına bağlanır. Normalde iki çıkışı aynı yere bağlamak devrelerin birbirine akım akıtıp birbirini bozmasına yol açar; ama birinin enable'ı 0, diğerininki 1 verilirse 0 olan açık devre gibi kalır ve hatta ikinci kaynak erişir.

"Tri-state" üç durum demektir: çıkışa 1 ya da 0 yansıtılabilir, ya da çıkış yüksek empedansa alınıp devrenin dışarıyla bağlantısı kesilebilir.

Slayttaki dört tür (ekrandan, 02:45:00):

| Tür | Enable | Çıkış | Etkin olunca |
|---|---|---|---|
| (a) | aktif 1 ($e = 1$) | terslemeyen | $f = x$ |
| (b) | aktif 1 ($e = 1$) | tersleyen (aktif 0 çıkış) | $f = x'$ |
| (c) | aktif 0 ($e = 0$) | terslemeyen | $f = x$ |
| (d) | aktif 0 ($e = 0$) | tersleyen | $f = x'$ |

Etkin olmadığında dört türün de çıkışı yüksek empedanstır. Hoca, terslemenin mantığı anlaşıldıktan sonra bunların karmaşık olmadığını ve ders içinde kullanıldıkça pekişeceğini söyler.

## 10. Ardışıl Devrelere Giriş: Latch ve Flip-Floplar

### 10.1 Kombinasyonel devreden ardışıl devreye

Şimdiye kadar hep kombinasyonel devre tasarlandı: bloklar hiyerarşik düzende birleştirildi ve $n$ bitlik sürümleri türetildi. Ardışıl devrelerde bunlara ek olarak **hafıza elemanları** gerekir; o an tutulamayan bilgi oraya kaydedilir ve oradan kullanılır. Çoğunlukla bir geri besleme (feedback) eklenerek devre ardışıl hale getirilir. Örneğin sürekli 0'dan 15'e sayan bir sayıcıda son sayılan değerin hafızada tutulup tekrar girişe verilmesi gerekir. Ardışıl devrelerde durum bir flip-flop ya da başka bir hafıza elemanında tutulur ve bir sonraki durumu hesaplamak için geri beslenir.

### 10.2 Latch ve flip-flop farkı

Hoca, lojik devreler dersinden hatırlanması gereken iki hafıza elemanını sorar: latch (Türkçede tutucu) ve flip-flop. Sohbetten cevap gelmeyince kendisi açıklar:

- **Latch** seviye tetiklemelidir: tetikleme ucundaki seviyenin değişmesi yeterlidir.
- **Flip-flop** kenar tetiklemelidir: çıkışın değişmesi için yükselen ya da düşen kenar gerekir.

Latch'ler flip-floplardan ucuzdur, ama kenar tetiklemeli çalışma çok daha mantıklı ve etkili olduğu için günümüz belleklerinin çoğunda flip-flop benzeri yapılar bulunur.

Slayttaki zamanlama diyagramlarında (ekrandan, 02:50:00) D flip-flop yalnız saatin yükselen kenarında o anki D seviyesini alır ve depolar; D daha önce değişmeye başlasa bile saat gelmeden çıkış değişmez. Flip-flop sembolünde saat ucundaki üçgen çentik, kenar tetiklemeyi gösterir. Latch'te bu çentik yoktur; saat aktif olduğu sürece girişteki bütün değişimler çıkışa yansır. Slayt, bu yansımanın anında değil, bir kapı gecikmesiyle olduğunu özellikle gösterir.

### 10.3 D, T ve JK flip-flopların tekrarı

Hoca flip-flopları kendisi çizerek tekrar eder (ekrandan, 02:55:00 ve 03:00:00).

**D flip-flop.** Girişi D, saat ucu CLK, çıkışları $Q$ ve $\overline{Q}$'dır; aslında tek çıkış $Q$'dur, $\overline{Q}$ içeride bir NOT kapısıyla üretilip dışarı verilebilir.

| CLK | Q |
|---|---|
| yükselen kenar | D |
| diğer | q (eski durum) |

**T flip-flop.** Çizimi D'ye benzer, D yerine T yazılır.

| CLK | T | Q |
|---|---|---|
| yükselen kenar | 0 | q |
| yükselen kenar | 1 | $\overline{q}$ |
| diğer | X | q |

**JK flip-flop.** J ve K girişleri ayrı ayrı, saat ortadan alınır; çıkışlar $Q$ ve $\overline{Q}$'dır.

| CLK | J | K | Q |
|---|---|---|---|
| yükselen kenar | 0 | 0 | q |
| yükselen kenar | 0 | 1 | 0 |
| yükselen kenar | 1 | 0 | 1 |
| yükselen kenar | 1 | 1 | $\overline{q}$ |
| diğer | X | X | q |

Hoca J'yi set, K'yı reset (clear) gibi düşünmeyi önerir. JK flip-flop bu yüzden çok kullanışlıdır: istenirse 0, istenirse 1 yapılabilir, terslenebilir ya da kendi halinde bırakılabilir.

### 10.4 Başlangıç durumunun verilmesi

Tablolarda sürekli "eski durum" geçer; peki devre çalışmaya başladığında eski durum nedir? Bunu belirlemek için flip-flopların çoğunda aktif 0 **set** ve **reset** girişleri ($\overline{S}$, $\overline{R}$) bulunur. Slaytta bunlar preset ve clear diye geçer; preset S'ye, clear R'ye karşılık gelir.

Hocanın anlattığı ve tahtaya yazdığı dizi (ekrandan, 03:00:00):

- $q = 0$ yapmak için ardışık saat çevrimlerinde $\overline{S}\overline{R} = 00$, sonra $10$, sonra $11$.
- $q = 1$ yapmak için $\overline{S}\overline{R} = 00$, sonra $01$, sonra $11$.

Hoca, bunun ayrıntı gibi görünse de ilk çalışma anında içerideki değeri belirlemek için önemli olduğunu, sonrasında devrenin sürekli halde istenildiği gibi çalışacağını söyler. Ayrıca şimdiye kadar gösterilen bağıntıların ileri yönlü olduğunu, ileride ters yönlü (uyarma) bağıntılarının da kurulacağını belirtir.

> **Ders sonrası not:** Hoca başlangıç durumunu üç adımlı bir diziyle anlattı. Büyük olasılıkla standart aktif 0 asenkron girişlerde tek başına $\overline{R} = 0$ ($\overline{S} = 1$) çıkışı hemen 0'a, $\overline{S} = 0$ ($\overline{R} = 1$) hemen 1'e çeker ve saat beklenmez; $\overline{S}\overline{R} = 00$ çoğu flip-flopta kullanılmaması gereken durumdur. İkisi de 1 iken flip-flop normal çalışır.

### 10.5 Senkron ve asenkron clear

Slaytta "D Flip-Flop with Synchronous Clear" devresi vardır: Clear ve D bir AND kapısından geçip flip-flop'un D girişine gider (ekrandan, 03:05:00). Clear 0 ise D ne olursa olsun flip-flop'un girişine 0 gider; saatin gelmesiyle bu 0 çıkışa yansır. Saatle birlikte çalışan bu yapı senkron devreyi gösterir.

Hoca senkron devrenin genel mantığını şöyle açıklar: devreye giren saat bütün devre bloklarına girer ve her çevrimde her blok kendi işini yapar. Başka yerlerden alınmış, geciktirilmiş ya da kendi üretilmiş saatlerle çalışan bir devre senkron olmaz. Tasarlanacak devrelerin çoğunun senkron, yani yükselen kenarda kontrollü çalışması istenir.

Zamanlama diyagramında D bir süre 1'de kalıp sonra 0'a düşer. Yükselen kenarda Clear 1 ve D 1 olduğu için çıkış 1 olur ve 1'de kalır. Sonra Clear 0'a düşer ve flip-flop'a giren değer 0 olur. Bu 0'ın çıkışa ne zaman yansıyacağı iki türü ayırır:

- **Asenkron clear:** Q küçük bir kapı gecikmesiyle hemen 0'a düşer.
- **Senkron clear:** Q, saatin bir sonraki yükselen kenarında 0'a düşer.

Slayttaki özet: "Asynchronous active-low clear: Q immediately clears to 0" ve "Synchronous active-low clear: Q clears to 0 on rising-edge of clock" (ekrandan, 03:05:00).

## Örnek Sorular

**Soru 1** (derste sözlü, 00:18:54): 2x4 dekoderin doğruluk tablosundan çıkışların lojik ifadeleri nasıl elde edilir?

> **Çözüm:** Her çıkışın tabloda yalnız bir satırı 1 olduğu için her çıkış tek bir mintermdir: $y_0 = E\,w_1'w_0'$, $y_1 = E\,w_1'w_0$, $y_2 = E\,w_1w_0'$, $y_3 = E\,w_1w_0$.

**Soru 2** (ekrandan, 00:40:00): 3x8 dekoderi aktif 1 çıkışlı ve aktif 0 çıkışlı olarak tasarlayınız.

> **Çözüm:** Aktif 1 çıkışta $Y_i$ = $i$. minterm, örneğin $Y_0 = C'B'A'$, $Y_1 = C'B'A$, $Y_2 = C'BA'$. Aktif 0 çıkışta $\overline{Y_i}$ = $i$. maxterm: $\overline{Y_0} = C + B + A$, $\overline{Y_1} = C + B + A'$, $\overline{Y_7} = C' + B' + A'$; enable varsa terime $E'$ eklenir.

**Soru 3** (ekrandan, 00:55:00): 3x8 dekoder ile tam toplayıcı gerçekleyiniz.

> **Çözüm:** Dekoderin girişlerine $A$ (MSB), $B$, $C_{in}$ (LSB) bağlanır. $S = y_1 + y_2 + y_4 + y_7$ ve $C_{out} = y_3 + y_5 + y_6 + y_7$; her biri bir OR kapısıyla gerçeklenir.

**Soru 4** (ekrandan, 01:00:00): 2x4 dekoderler kullanılarak kurulan 4x16 dekoder ağacında 0000 ve 1000 girişlerinde hangi çıkış aktif olur?

> **Çözüm:** $w_3w_2$ seçici dekodere gider. 0000'da seçici ilk bloğu açar ve $y_0$ aktif olur. 1000'de seçiciye 10 girer, üçüncü blok açılır ve ona 00 girdiği için $y_8$ aktif olur.

**Soru 5** (derste sözlü, 01:23:25): 4x2 enkoderin doğruluk tablosundan devresi nasıl çıkarılır?

> **Çözüm:** Tanımlı olmayan 12 kombinasyon don't care alınarak Karnaugh haritası kurulur: $y_0 = w_1 + w_3$, $y_1 = w_2 + w_3$. Devre iki adet iki girişli OR kapısıdır; $w_0$ kullanılmaz.

**Soru 6** (derste sözlü, 01:40:24): Yarım toplayıcının $C_{out}$ ve $S$ ifadeleri nedir?

> **Çözüm:** $C_{out} = AB$ (tek 1'li satırın mintermi), $S = A'B + AB' = A \oplus B$.

**Soru 7** (ekrandan, 01:55:00): HA'lar ve gerekli lojik kapılar kullanarak FA gerçekleyiniz.

> **Çözüm:** Birinci HA $x_i$ ile $y_i$'yi toplar; ikinci HA bu toplamı $c_i$ ile toplar ve $s_i$'yi verir; iki HA'nın elde çıkışları bir OR kapısında birleşip $c_{i+1}$'i verir.

**Soru 8** (ekrandan, 02:00:00): Sadece HA'lar kullanarak FA gerçekleyiniz.

> **Çözüm:** Soru 7'deki OR kapısının yerine üçüncü bir HA konur; iki elde onun girişlerine bağlanır ve toplam ($S$) çıkışı $C_{out}$ olarak alınır. İki elde aynı anda 1 olamadığı için bu çıkış OR ile aynı sonucu verir.

**Soru 9** (derste sözlü, 02:20:55): XOR kapısının bir girişine $X$ verildiğinde, çıkışta $X'$ elde etmek için diğer girişe ne verilmelidir?

> **Çözüm:** 1 verilmelidir; $X \oplus 1 = X'$. Toplayıcı/çıkarıcıda Add/Sub kontrolü 1 iken XOR'lar $B$'nin bitlerini bu yolla tersler.

**Soru 10** (derste sözlü, 02:40:02): 4 bitlik eşitlik karşılaştırıcısında bit bit XOR çıkışları hangi kapıya girmelidir ki yalnız hepsi 0 iken çıkış 1 olsun?

> **Çözüm:** NOR kapısına; NOR yalnız bütün girişleri 0 iken 1 verir.

**Soru 11** (derste sözlü, 02:48:28): Latch ile flip-flop arasındaki fark nedir?

> **Çözüm:** Latch seviye tetiklemelidir, saat aktif olduğu sürece girişi çıkışa aktarır. Flip-flop kenar tetiklemelidir, yalnız yükselen (ya da düşen) kenarda girişi alır.

## Dersin Toparlaması

Bu derste kombinasyonel inşa blokları hiyerarşik tasarım bakışıyla işlendi. Dekoderde her çıkışın tek bir mintermi (aktif 0'da tek bir maxtermi) temsil ettiği görüldü; bu özellik kullanılarak bir dekoder ve OR kapılarıyla tam toplayıcı kuruldu, 2x4 dekoderlerden 4x16 dekoder ağacı incelendi. Ardından DEMUX, enkoder (don't care'lerle Karnaugh sadeleştirmesi) ve öncelikli enkoder anlatıldı. Aritmetik bloklara geçilerek yarım ve tam toplayıcılar türetildi, tam toplayıcının yarım toplayıcılarla kurulması gösterildi, bloklar çok bitli hale getirilerek ripple carry toplayıcı ve tek bir kontrol bitiyle çalışan toplayıcı/çıkarıcı tasarlandı. XOR ve NOR ile eşitlik karşılaştırıcısı ve hattı paylaşmayı sağlayan üç durumlu tampon da bu bölümün parçasıydı.

Dersin sonunda ardışıl devrelere geçildi: hafıza elemanlarının gerekliliği, latch ile flip-flop farkı, D, T ve JK flip-flopların doğruluk tabloları, başlangıç durumunu belirleyen set/reset girişleri ve senkron/asenkron clear farkı tekrar edildi. Hoca, ders ardışıl lojik devreler kısmında bırakılırken flip-flopların ters yönlü (uyarma) bağıntılarının ileride ele alınacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
