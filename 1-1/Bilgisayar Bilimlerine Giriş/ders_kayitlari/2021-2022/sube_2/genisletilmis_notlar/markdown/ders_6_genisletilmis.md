# Ders 6 Genişletilmiş Notu: Uygulama 1: Sayı Sistemleri, Tümleyen Gösterimleri, Kayan Nokta ve İkilik Aritmetik

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı
- 2. Veri birimleri: bit, nibble, byte, word, double word
- 3. Onluk tabandan başka tabanlara dönüşüm
- 4. Başka tabanlardan onluk tabana dönüşüm
- 5. İkinin kuvveti olan tabanlar arasında dönüşüm
- 6. Bire ve ikiye tümleyen
- 7. İkiye tümleyen örnek tablosu
- 8. Excess gösterimi ve 8 bitlik kayan nokta
- 9. Kesme hatası (truncation error)
- 10. Mantık kapıları ve bit bazında işlemler
- 11. İkilik toplama ve çıkarma
- 12. Taşma (overflow)
- Örnek Sorular

## 1. Oturumun yapısı

Bu kayıt, teorik derste görülen sayı sistemleri, tümleyen gösterimleri ve bunlarla yapılan toplama-çıkarma işlemlerinin bir uygulama oturumudur. Slaytların başlığı "BBG Uygulama-1"dir (ekrandan, 00:30:00). Oturumun yöntemi her konuda aynıdır: önce soru slaytı gösterilir, katılımcılara birkaç dakika süre verilir ve cevaplar sohbete yazılır; ardından çözüm slaytı açılır ve ekran üzerine elle çizilerek çözüm anlatılır. Uygulamayı yürüten kişi, doğrudan cevap vermenin, kendi hatasını görmeden pek anlamı olmadığını, bu yüzden önce herkesin kendisinin denemesini istediğini söyledi.

## 2. Veri birimleri: bit, nibble, byte, word, double word

Bit ve byte bilinen kavramlardır; uygulamada bunlara nibble, word ve double word eklendi (ekrandan, 00:35:00):

- 1 bit: tek bir ikilik basamak, örneğin `1`.
- 4 bit = 1 nibble, örneğin `0111`. Bir nibble tek bir onaltılık karakterle gösterilebilir.
- 8 bit = 1 byte, örneğin `0001 0111`.
- 16 bit = 2 byte = 1 word, örneğin `0001 0111 0001 0111`.
- 32 bit = 4 byte = 2 word = 1 double word, örneğin `0001 0111 0001 0111 0001 0111 0001 0111`.

Slayttaki şemada bir double word üzerinde "High Bit" en soldaki bit, "Low Bit" en sağdaki bit olarak işaretlenmiş; nibble, byte ve word parçaları da altlarından çizilen köşeli çizgilerle gösterilmiştir. Katılımcılardan bir double word üzerinde en yüksek byte'ı, en yüksek nibble'ı, high word'ü ve low word'ü işaretlemeleri istendi. Kural basittir: "high" en soldaki, en anlamlı (most significant) kısım; "low" en sağdaki, en anlamsız (least significant) kısımdır. High taraf soldan, low taraf sağdan sayılarak bulunur.

En soldaki bite en anlamlı bit (MSB) denir. İşaretli sayılarda bu bit işaret biti (sign bit) olarak kullanılır.

## 3. Onluk tabandan başka tabanlara dönüşüm

Bilgisayar biliminde en sık kullanılan tabanlar ikilik (binary) ve onaltılıktır (hexadecimal); sekizlik (octal) de kullanılır. İkilik taban bilgisayar mimarisine en uygun tabandır. Onaltılık taban ise günümüz mimarilerinde çok bitli sayıları daha kısa ve okunur göstermek için kullanılır. Günlük hayatta verdiğimiz sayıların bilgisayarda nasıl temsil edildiğini bilmek için taban dönüşümleri önemlidir.

Onluk bir sayıyı $b$ tabanına çevirmek için sayı sürekli $b$'ye bölünür ve her adımdaki kalan yazılır. Bölüm sıfıra inince kalanlar alttan yukarı okunur. Uygulamada bu işlem uzun bölme yerine iki sütunlu bir tabloyla gösterildi (ekrandan, 00:40:00):

```text
2 | 157 | 1        8 | 842 | 2       16 | 1600 | 0
2 |  78 | 0        8 | 105 | 1       16 |  100 | 4
2 |  39 | 1        8 |  13 | 5       16 |    6 | 6
2 |  19 | 1        8 |   1 | 1
2 |   9 | 1
2 |   4 | 0
2 |   2 | 0
2 |   1 | 1
```

Kalanlar alttan yukarı okununca:

$$(157)_{10} = (10011101)_2, \quad (842)_{10} = (1512)_8, \quad (1600)_{10} = (640)_{16}$$

Sekizlik dönüşümde mantık aynıdır; bu kez her adımda 8'e bölünür ve kalanlara bakılır.

## 4. Başka tabanlardan onluk tabana dönüşüm

Tersi yönde her basamak, tabanın o basamağın konumuna karşılık gelen kuvvetiyle çarpılır ve sonuçlar toplanır. Onaltılık tabanda 9'dan sonraki altı basamak için harfler kullanılır: A = 10, B = 11, C = 12, D = 13, E = 14, F = 15. Slayttaki üç örnek (ekrandan, 00:45:00):

$$(110010)_2 = 2^5\cdot1 + 2^4\cdot1 + 2^3\cdot0 + 2^2\cdot0 + 2^1\cdot1 + 2^0\cdot0 = (50)_{10}$$

$$(3220)_8 = 8^3\cdot3 + 8^2\cdot2 + 8^1\cdot2 + 8^0\cdot0 = 1536 + 128 + 16 = (1680)_{10}$$

$$(2F0C)_{16} = 16^3\cdot2 + 16^2\cdot F + 16^1\cdot0 + 16^0\cdot C = 8192 + 3840 + 0 + 12 = (12044)_{10}$$

(Ara toplamlar eklendi; sonuçlar python ile kontrol edildi.)

## 5. İkinin kuvveti olan tabanlar arasında dönüşüm

### 5.1 İkilikten sekizliğe ve onaltılığa

$8 = 2^3$ olduğu için üç ikilik basamak tam olarak bir sekizlik basamağa karşılık gelir. Bu nedenle ikilik sayı sağdan başlayarak üçerli gruplara ayrılır ve her grubun değeri yazılır. Bir grup içinde en sağdaki bit $2^0$, ortadaki $2^1$, soldaki $2^2$ değerindedir. Onaltılıkta da $16 = 2^4$ olduğu için dörderli gruplanır. Sol uçta eksik kalan grup başına sıfır eklenerek tamamlanır (ekrandan, 00:50:00):

```text
(111110001)_2  ->  111 | 110 | 001          ->  7 6 1    ->  (761)_8
(1101110010)_2 ->  0011 | 0111 | 0010       ->  3 7 2    ->  (372)_16
```

İkinci örnekte en soldaki grup yalnız `11`'dir; başına iki sıfır eklenerek `0011` yapılır.

### 5.2 Sekizlikten ikiliğe

Ters yönde her sekizlik basamak üç bitle yazılır:

```text
(465)_8  ->  4 = 100,  6 = 110,  5 = 101  ->  (100110101)_2
```

4 zaten $2^2$'dir, bu yüzden `100` yazılır ve diğer bitlere sıfır konur. 6, 4'ten 2 fazladır ($2^2 + 2^1$), bu yüzden `110` olur. 5 de `101`'dir.

> **Hocanın vurgusu:** İkilik tabandan ikinin kuvveti olan tabanlara dönüşüm yaparken bölme yerine gruplama kullanmak çok daha hızlıdır ve vakit kazandırır.

### 5.3 `0x` öneki üzerine bir soru

Bir katılımcının sorusu üzerine `0x` önekinden söz edildi. Uygulamayı yürüten, onaltılık sayı sisteminde yalnız 0-9 rakamları ile A-F harflerinin bulunduğunu, sayının başına `0x` yazmanın sayı sistemi açısından bir anlam taşımadığını vurguladı. Kavramların karıştırılmaması gerektiğini söyledi.

> **Ders sonrası not:** Uygulamayı yürüten, `0x` önekinin bellek segmentini gösterdiğini söyledi. Büyük olasılıkla doğrusu şudur: `0x`, C gibi programlama dillerinde ve adres yazımında bir sayının onaltılık olduğunu belirten bir yazım önekidir, bellek segmentiyle doğrudan ilgisi yoktur. Önekin sayının değerini değiştirmediği ise doğrudur.

### 5.4 Ortak taban üzerinden dönüşüm

Sonraki slaytta üç soru vardı (ekrandan, 00:55:00): $(A1DB)_{16} = (?)_2$, $(443)_8 = (?)_{16}$, $(BCD)_{16} = (?)_8$.

Onaltılıktan ikiliğe geçiş doğrudandır: her karakterin dört bitlik karşılığı yazılır. A = `1010`, 1 = `0001`, D = `1101`, B = `1011`. Harflerin sırası kullanılarak da bulunabilir: A'dan sonra B, sonra C gelir; D, C'den bir fazladır.

$$(A1DB)_{16} = (1010\;0001\;1101\;1011)_2$$

Sekizlikten onaltılığa ise doğrudan geçilemez, çünkü 8 ile 16 arasında bu tür bir birebir gruplama yoktur. Bir katılımcı çözümü önerdi: önce ikiliğe, sonra onaltılığa çevirmek. Ortak taban ikiliktir. 443'ün her basamağı üç bitle yazılır, elde edilen ikilik sayı sağdan dörderli gruplanır ve en soldaki eksik grup sıfırla tamamlanır:

```text
(443)_8 -> 100 100 011 -> 1 0010 0011 -> 0001 0010 0011 -> (123)_16
```

$(BCD)_{16}$ için aynı yol ters yönde izlenir: önce ikiliğe, sonra üçerli gruplamayla sekizliğe geçilir. Bu iki sonucun ayrıntısı derste sözlü özetlendi; değerler Örnek Sorular bölümünde python ile kontrol edilerek verildi.

## 6. Bire ve ikiye tümleyen

### 6.1 Bire tümleyen

Bire tümleyen (1's complement), ikilik bir sayının her bitinin tersinin alınmasıdır: 1 yerine 0, 0 yerine 1 yazılır. Yani bit bazında (bitwise) bir değilleme (negation) işlemidir. Bire ve ikiye tümleyen, işaretli sayıları göstermek için kullanılır.

Bire tümleyende bir sorun vardır: iki ayrı sıfır oluşur ($+0$ ve $-0$). Bu durum ne günlük hayatta kullandığımız sayı sistemiyle ne de bilgisayar modeliyle iyi uyuşur. 8 bitlik bire tümleyende değer aralığı $-127$ ile $+127$ arasıdır.

### 6.2 İkiye tümleyen

İkiye tümleyen (2's complement) iki adımda bulunur: önce bire tümleyen alınır, sonra en sağdaki bite 1 eklenir. 8 bitte değer aralığı $-128$ ile $+127$ arasıdır; pozitif tarafta 0 da yer aldığı için üst sınır 127'dir. İşaretli sayılar bilgisayarda genellikle ikiye tümleyenle gösterilir.

> **Ders sonrası not:** Uygulamayı yürüten, 1'in "en sağdaki, en anlamsız byte'a" eklendiğini söyledi; doğrusu en anlamsız bite (LSB) eklenmesidir.

Bilgisayar ikiye tümleyeni bildiğimiz mantık ve aritmetik işlemlerle bulur: önce bit bazında tersini alır (mantık işlemi), sonra 1 ekler (aritmetik işlem). Yani iki işlem arka arkaya yapılarak bir sayının tümleyeni bilgisayara hesaplatılabilir.

## 7. İkiye tümleyen örnek tablosu

Slaytta iki tablo vardı. Soldakinde ikilik gösterim ve ikiye tümleyen verilmiş, onluk karşılık soruluyordu. Sağdakinde onluk sayı verilmiş, ikilik gösterim ve ikiye tümleyen soruluyordu (ekrandan, 01:00:00).

> **Hocanın vurgusu:** Bu dönüşümler çok sık kullanılacak dönüşümlerdir. Bilinmesi gereken, çok önemli bir konudur; tablonun tamamı çözülmeli.

### 7.1 İkilikten onluğa: $1000\,0100$

Bir katılımcı sonucu $-124$ buldu. Çözüm şöyle anlatıldı (ekrandan, 01:10:00): en soldaki bit 1 olduğu için sayı negatiftir. Mutlak değeri bulmak için ikiye tümleyen alınır: `1000 0100` → bire tümleyen `0111 1011` → +1 → `0111 1100` (ara adım eklendi). `0111 1100` onluk tabanda 124'tür. İşaret biti 1 olduğu için sonuç $-124$'tür.

### 7.2 Onluktan ikiliğe ve ikiye tümleyene: 48

Bir katılımcı adımları söyledi, uygulamayı yürüten tahtaya yazdı. 48 sürekli 2'ye bölünür: $48 \to 24 \to 12 \to 6 \to 3 \to 1$; kalanlar sırasıyla 0, 0, 0, 0, 1, 1'dir. Alttan yukarı okununca `110000` çıkar; 8 bite tamamlamak için başına iki sıfır eklenir: `0011 0000`. Bire tümleyen `1100 1111`, buna 1 eklenince `1101 0000` elde edilir. Bu, $-48$'in gösterimidir (ekrandan, 01:15:00).

### 7.3 Soru-cevap: iki tablo nasıl ilişkili?

**Soru:** Soldaki tabloda sayıyı ikiye tümleyen hali veriyor gibi; sağdakinde ise ikiye tümleyen sayıyı vermiyor. Bu ikisi nasıl bağdaşıyor?

**Cevap:** Sayının karşılığını veren, ikilik gösterimin kendisidir; ikiye tümleyen ise o sayının negatifini verir. Örneğin `1000 0100` ikilik gösterimi $-124$'tür; en soldaki bit 1 olduğu için negatiftir. Bunun ikiye tümleyeni `0111 1100` ise 124'tür. Negatif bir sayının ikilik gösterimini doğrudan yazmak zor olabilir. Bu yüzden önce işareti yok sayılıp mutlak değerin ikiliği yazılır (124 → `0111 1100`), sonra ikiye tümleyeni alınarak negatif gösterime geçilir. İki sütunun yan yana verilmesinin nedeni budur. Aynı şekilde $-32$ için önce 32'nin gösterimi `0010 0000` bulunur, ikiye tümleyeni alınınca `1110 0000` elde edilir.

### 7.4 Pratik yol ile genel kural: 13

**Soru:** İkiye tümleyen alınırken sağdan ilk 1'e kadar olan bitler aynen yazılıp sonraki bitler ters çevrilen bir yöntem vardı. Bu doğrudan ikiye tümleyeni mi veriyor?

**Cevap:** Önce genel kural 13 üzerinde gösterildi (ekrandan, 01:20:00). 13 pozitif olduğu için ikiliği doğrudan yazılır: `0000 1101`. Bire tümleyen bit bit ters çevrilerek bulunur: `1111 0010`. Buna 1 eklenince `1111 0011` olur; bu $-13$'ün gösterimidir. Başka bir katılımcı soruyu açıkladı: sağdan başlayarak ilk 1 görülene kadar bitler aynen yazılır, sonrası ters çevrilir. Uygulamayı yürüten bunun ikili sistemde kullanılabilecek pratik bir yol olduğunu, genel kuralın ise (bire tümleyen + 1) her zaman çalıştığını söyledi. Sonuçlar aynı olduğu sürece hangisinin kullanıldığının önemi yoktur.

### 7.5 Tablonun tamamı

Çözülmüş tablo (ekrandan, 01:15:00 ve 01:20:00):

| Onluk | İkilik | İkiye tümleyen |
|---|---|---|
| $-124$ | 1000 0100 | 0111 1100 |
| $-10$ | 1111 0110 | 0000 1010 |
| 19 | 0001 0011 | 1110 1101 |
| 98 | 0110 0010 | 1001 1110 |
| $-1$ | 1111 1111 | 0000 0001 |
| 1 | 0000 0001 | 1111 1111 |

| Onluk | İkilik | İkiye tümleyen |
|---|---|---|
| 13 | 0000 1101 | 1111 0011 |
| 48 | 0011 0000 | 1101 0000 |
| 32 | 0010 0000 | 1110 0000 |
| $-32$ | 1110 0000 | 0010 0000 |
| 63 | 0011 1111 | 1100 0001 (slaytta 0011 1111) |
| 60 | 0011 1100 | 1100 0100 |

> **Ders sonrası not:** Slaytta 63'ün ikiye tümleyeni `0011 1111` yazıyordu ve derste düzeltilmedi. Doğrusu `1100 0001`'dir; tablodaki diğer değerler python ile kontrol edildi ve doğrudur.

## 8. Excess gösterimi ve 8 bitlik kayan nokta

### 8.1 Excess-16 için kaç bit gerekir?

Soru (ekrandan, 01:25:00): "Bir sayıyı Excess-16 formatında ifade edebilmek için kaç bit gereklidir?" Çözüm (ekrandan, 01:30:00):

$$16 = 2^4 = 2^{N-1} \Rightarrow N = 5 \text{ bit}$$

Uygulamayı yürüten, 16 sayısının 4 bitle ifade edildiğini, bir bit daha eklenince 5 bit gerektiğini, sonucun $2^{N-1} = 16$ formülünden de bulunabileceğini söyledi.

### 8.2 $29/8$ sayısını 8 bitlik kayan nokta olarak yazma

Kullanılan 8 bitlik biçim: 1 bit işaret, 3 bit üs (Excess-4), 4 bit mantis (ekrandan, 01:45:00). Slayttaki adımlar (ekrandan, 01:35:00):

- a) Sayı pozitif olduğu için işaret biti 0'dır.
- b) $29/8 = 3 + 5/8 = 011.101_2$.
- c) $0.11101 \times 2^2$.
- d) $2 = 110$ (Excess-4).
- e) `0 110 1110` $\overset{?}{=} 3 + 5/8$.

**Tam ve kesirli kısım.** $3 = 11_2$. Kesirli kısım $5/8 = 4/8 + 1/8 = 1/2 + 1/8 = 2^{-1} + 2^{-3}$'tür. Noktadan sonraki basamaklar $2^{-1}$, $2^{-2}$, $2^{-3}$ değerindedir; $2^{-2}$ basamağı 0 kalır. Böylece $5/8 = 0.101_2$ ve $29/8 = 11.101_2$ olur.

**Normalleştirme.** Bilimsel gösterimde $10 \times 10^5$ yerine $1 \times 10^6$ yazmak tercih edilir; ikisi aynı sayıdır, ama standart bir biçim kullanılır. İkilik tabanda da benzer bir normalleştirme yapılır: nokta, ilk 1'in hemen soluna gelecek şekilde kaydırılır. Nokta iki basamak sola kaydırıldığı için sayı $2^2$ ile çarpılarak dengelenir: $11.101 = 0.11101 \times 2^2$.

**Üs.** Üs 2'dir. Excess-4'te saklanan değer $n$, $n - 4 = 2$ koşulundan bulunur: $n = 6 = 110_2$.

**Mantis.** Noktadan sonraki bitler `11101`'dir, ama mantis alanı yalnız 4 bittir. `1110` yazılır, son `1` sığmaz ve kaybolur.

**Sonuç.** `0 110 1110`.

**Sağlama.** Bir katılımcı sağlamayı yaptı: Excess-4'te `110` 2'ye karşılık gelir, yani nokta iki basamak sağa kayar. `.1110` → `11.10` olur. `11` = 3 ve `.10` = 1/2 olduğundan saklanan değer $3\frac{1}{2}$'dir. Bu $3\frac{5}{8}$ değildir, çünkü $2^{-3} = 1/8$ değerindeki bit yazılamamıştır. Kayıp doğrudan da hesaplanabilir: $29/8 - 1/8 = 28/8 = 3\frac{1}{2}$.

Bilgisayarların belleği sınırlıdır ve kayan nokta sayılar için ayrılan alan da sınırlıdır. Bu yüzden her sayı her zaman tam sığdırılamaz ve bir kayıp göze alınır. Örneğin $\pi$'nin basamakları sonsuza kadar sürer ve hiçbir bellek hepsini tutamaz. Bu kayıplara kesme hatası (truncation error) denir.

### 8.3 Soru-cevaplar

**Soru:** C ve d adımlarını, yani normalleştirmeyi anlamadım.

**Cevap:** $10 \times 10^5$ ile $1 \times 10^6$ aynı sayıdır, ama bilimsel gösterimde ikincisi tercih edilir. Burada yapılan da sayıyı ikilik tabanda bu standart biçime getirmektir. Nokta iki bit kaydırıldığı için ikinin ikinci kuvveti kullanılır. Kullanılan kuvvet 2 olduğu için Excess-4'te $2 + 4 = 6$ yazılır ve 6 da `110`'dur.

**Soru:** Burada Excess-8 mi kullanıyoruz?

**Cevap:** Hayır, Excess-4 kullanılıyor. Biçim 8 bitlik kayan nokta olarak verildiğinde Excess-4 kullanıldığı anlaşılır.

> **Ders sonrası not:** Excess-4'ün nedeni derste "1 işaret biti ve 3 bit, toplam 4 bit, $2^4$" gibi karışık bir hesapla açıklandı. Doğru gerekçe: üs alanı 3 bittir ve Excess-$K$ formülü $K = 2^{N-1}$ ile $2^{3-1} = 4$ verir. İşaret bitinin bu hesapla ilgisi yoktur.

**Soru:** Excess-4 ile Excess-3 arasındaki fark nedir?

**Cevap:** Fark, üs için ayrılan bit sayısıdır. Hangi excess değerinin kullanılacağı, üs ve mantis alanlarına ne kadar yer ayrılacağını belirler. Bu da noktanın ne kadar kayabileceğini, yani duyarlığı (precision) etkiler.

**Soru:** 29/8 sayısı 8 bitlik bir bilgisayarda saklanamaz mı?

**Cevap:** Bu biçimde tam olarak saklanamaz. Üs alanı daha kısa seçilirse mantise daha çok bit kalır ve bu sayı sığabilir. Ama o zaman temsil edilebilen sayıların aralığı daralır; örneğin büyük tam kısımlı sayılardan feragat etmek gerekir. Daha fazla duyarlık gerektiğinde çift duyarlık (double precision) kullanılır; bu da ayrı bir bellek ihtiyacı doğurur.

## 9. Kesme hatası (truncation error)

Soru: $2\frac{7}{8}$ sayısını aynı 8 bitlik biçimde (1 bit işaret, 3 bit üs, 4 bit mantis) yazın (ekrandan, 01:45:00). Bir katılımcı adımları söyledi:

- $2\frac{7}{8} = 10.111_2$ ($7/8 = 1/2 + 1/4 + 1/8$).
- Nokta iki basamak sola kaydırılır: $0.10111 \times 2^2$.
- İşaret biti 0'dır (sayı pozitif).
- Üs 2 olduğu için Excess-4'te $2 + 4 = 6 = 110$ yazılır.
- Mantise ilk dört bit `1011` yerleşir; en sondaki `1` sığmaz.

Sonuç: `0 110 1011`. Yazılamayan bit $2^{-3}$ basamağındadır, bu yüzden kayıp $1/8$'dir.

Sağlama: üs `110` = 6 ve $6 - 4 = 2$ olduğundan nokta iki basamak sağa kayar: `10.11`. Tam kısım 2'dir, kesirli kısım $2^{-1} + 2^{-2} = 3/4$'tür. Saklanan değer $2\frac{3}{4} = 2\frac{6}{8}$'dir. $2\frac{7}{8}$ ile arasındaki $1/8$'lik fark kesme hatasıdır: mantise sığmayan bitlerden vazgeçildiği için oluşur. Bilgisayarda kaynaklar sınırsız olmadığından bu tür hatalar özellikle kayan nokta sayılarda kaçınılmazdır.

## 10. Mantık kapıları ve bit bazında işlemler

### 10.1 Mantık kapısı devresi

Slaytta verilen bir kapı devresi için $A = 0$, $B = 1$, $C = 0$ girişlerinde çıkışın ne olacağı soruldu. Anlatılan çözüm: $A$ ile $B$ bir AND kapısına girer; $A = 0$ olduğu için bu kapının çıkışı her zaman 0'dır. $A$ ile $C$ bir NAND kapısına girer ve çıkışı 1'dir. Son kapıda 0 ile 1 birleştirilince çıkış 1 olur.

<!-- BELİRSİZ: Devre çizimi karelerde görünmüyor; son kapının türü (büyük olasılıkla OR) altyazıdan kesin çıkmıyor. -->

**Soru:** Alttaki kapının adı ne?

**Cevap:** NAND, yani NOT-AND. Kapının çıkışındaki küçük daire NOT işlemini gösterir; AND'in sonuna NOT gelince NAND olur. NOT için üçgen kullanılan gösterimler de vardır, ama daire daha sık kullanılır.

### 10.2 Bit bazında mantık işlemleri

Bit bazında (bitwise) işlemde iki sayının aynı basamaktaki bitleri birebir işleme girer:

- AND: yalnız iki bit de 1 ise sonuç 1'dir ($1 \wedge 1 = 1$, $0 \wedge 1 = 0$).
- OR: bitlerden en az biri 1 ise sonuç 1'dir.
- XOR (exclusive or, "ya da"): bitler farklıysa 1, aynıysa 0'dır. $1 \oplus 1 = 0$, $0 \oplus 0 = 0$, $1 \oplus 0 = 1$.
- NAND: AND'in tersidir.

<!-- BELİRSİZ: Bit bazında işlem slaytındaki operandlar ve sonuçlar karelerde görünmüyor. -->

NAND sorusunun son şıkkı üzerine kısa bir tartışma oldu. Uygulamayı yürüten önce $0$ AND $0$'ın 1 olduğunu söyledi, sonra bir katılımcının uyarısıyla düzeltti: $0 \wedge 0 = 0$, dolayısıyla $0$ NAND $0 = 1$'dir. Aynı satırdaki diğer bitler: $1 \wedge 0 = 0$ (NAND 1), $0 \wedge 1 = 0$ (NAND 1), $1 \wedge 1 = 1$ (NAND 0).

## 11. İkilik toplama ve çıkarma

Slayttaki sorular (ekrandan, 01:50:00): $9 + 12$, $9 - 12$, $26 - 12$; sonuçlar ikilik tabanda isteniyor. Çözümler (ekrandan, 02:00:00):

### 11.1 Toplama: $9 + 12$

```text
  00001001   (9)
+ 00001100   (12)
----------
  00010101   (21)
```

Toplama kuralları: $1 + 0 = 1$, $0 + 0 = 0$, $1 + 1 = 0$ ve bir üst basamağa elde 1.

### 11.2 Çıkarma, birinci yol: tümleyenle toplama ($9 - 12$)

$9 - 12 = 9 + (-12)$ şeklinde yazılır. Önce 12'nin ikiliği yazılır, sonra ikiye tümleyeni alınarak $-12$ bulunur:

```text
12             = 00001100
1's complement = 11110011
             +          1
-12            = 11110100
```

Sonra 9 ile $-12$ toplanır:

```text
  00001001   (9)
+ 11110100   (-12)
----------
  11111101   (-3)
```

En soldaki bit 1 olduğu için sonuç negatiftir ve $-3$'ü gösterir.

### 11.3 Çıkarma, ikinci yol: doğrudan çıkarma ($26 - 12$)

```text
  0011010   (26)
- 0001100   (12)
---------
  0001110   (14)
```

Onluk tabanda çıkarma nasıl yapılıyorsa öyle yapılır: $0 - 0 = 0$, $1 - 0 = 1$; $0 - 1$ yapılamadığında bir üst basamaktan borç alınır. Onluk tabanda borç 10 değerindeyken ikilik tabanda 2 değerindedir. $2 - 1 = 1$ olur, borç verilen basamak bir azalır ve işlem bu şekilde sürer.

**Soru:** Sonuç onluk tabanda 13 çıkmıyor mu?

**Cevap:** Hesaplanınca `0001110` = $2^1 + 2^2 + 2^3 = 2 + 4 + 8 = 14$ çıkar; sonuç 14'tür.

## 12. Taşma (overflow)

Bellek sınırlı olduğu için sınırsız büyüklükte sayıları toplayamayız. Sonuç ayrılan alana sığmadığında taşma (overflow) oluşur. 8 bitlik işaretli sayıların aralığı $+127$ ile $-128$ arasıdır. Bu aralığın dışına çıkılınca sonuç işaret değiştirmiş gibi görünür: iki pozitif sayının toplamı negatif ya da iki negatif sayının toplamı pozitif çıkar (ekrandan, 02:05:00).

$$01111111 + 01111110 = 11111101$$

$127 + 126 = 253$'tür, ama 8 bitlik işaretli sayıların üst sınırı 127'dir. Sonucun en soldaki biti 1 olduğu için sayı negatif görünür; bu bir taşmadır. Slayttaki ifade: "n-bitlik işaretli sayılarla toplama yapılırken sonuç n-bitten daha fazla çıkabilir. 8 bitlik (+127, -128 arasındaki sayılar) işaretli sayılardan 127 + 126 = 253 sayısı, 8 bitlik işaretli sayı olarak gösterilemez." Toplama sonucunda taşma olup olmadığı, toplanan sayıların ve sonucun işaret bitlerine bakılarak anlaşılır:

| 1. sayı | 2. sayı | Sonucun işaret biti | Durum |
|---|---|---|---|
| Pozitif (işaret biti 0) | Pozitif (işaret biti 0) | Negatif (1) | Taşma var |
| Negatif (işaret biti 1) | Negatif (işaret biti 1) | Pozitif (0) | Taşma var |

Slaytın sağındaki şemada $A_{n-1} \dots A_0$ ve $B_{n-1} \dots B_0$ bitleri toplanarak $S_{n-1} \dots S_0$ elde edilir. En anlamlı bit sütununa (MSB) giren elde C-in, çıkan elde C-out olarak gösterilmiştir. Bilgisayarda taşma bilgisi overflow flag (OF) adlı bir bayrak bitinde tutulur; bu bayrak elde bitlerine bakılarak bir doğruluk tablosuna göre 0 ya da 1 olur.

> **Ek bilgi (derste anlatılmadı):** İşaretli toplamada overflow bayrağı, en anlamlı bit sütununa giren elde (C-in) ile o sütundan çıkan elde (C-out) farklı olduğunda 1 olur; yani OF = C-in XOR C-out. 127 + 126 örneğinde MSB sütununa 1 elde girer, dışarı elde çıkmaz; bu yüzden taşma vardır.

### 12.1 Kesme hatası ile taşma farkı

**Soru:** Taşma ile kesme hatası aynı şey mi?

**Cevap:** Hayır. Kesme hatasında elimizdeki bir sayıyı sınırlı bir alana sığdırmaya çalışırız ve en az önemli kesirli kısmı atarız; bu göze alınan bir kayıptır. Taşmada ise iki sayıyı toplarız ve sonuç alana sığmaz; bu yüzden sonuç yanlış işaretli çıkar. İkisi birbirine karıştırılmamalıdır.

### 12.2 İşaretsiz sayılarda taşma

**Soru:** Taşma yalnız işaretli sayılarda mı olur?

**Cevap:** Hayır, işaretsiz sayılarda da olur. 8 bitlik işaretsiz sayılarda işaret biti yoktur ve bütün bitler değer taşır; aralık 0 ile 255 arasıdır. Bütün bitleri 1 olan iki sayı (255 + 255) toplanınca sonuç 8 bite sığmaz ve dokuzuncu bir bit oluşur. Bu durumu yakalamak için bir bayrak biti kullanılır. İşaretli sayılarda işaret bitinin değişmesine (yukarıdaki tabloya) bakılır. İşaretsiz sayılarda işaret biti olmadığı için tablo kullanılamaz, bayrağa bakılır.

> **Ders sonrası not:** Uygulamayı yürüten, işaretsiz taşmanın overflow flag ile yakalandığını söyledi. Büyük olasılıkla doğrusu şudur: işaretsiz taşmayı elde bayrağı (carry flag) gösterir, overflow flag işaretli taşma içindir. $255 + 255$ örneğinde dokuzuncu bit (`1 1111 1110`) elde bayrağına düşer.

### 12.3 İkilik sayı sistemi ile işaretli gösterim

**Soru:** İkilik sayı sistemi ile işaretli sayı sistemi aynı şey mi?

**Cevap:** Hayır. İkilik sayı sistemi, iki tabanlı sayı sistemidir. İşaretli gösterim ise ikilik sayının en soldaki bitini 0 ya da 1 yaparak işaretin belirlendiği bir yorumdur. Her ikilik sayı işaretli olmak zorunda değildir; bu, bitlerin nasıl kullanıldığıyla ilgilidir. Sayı sistemi bir şey, o sayıların bitlerle nasıl ifade edildiği başka bir şeydir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:35:51): Bir double word verildiğinde en yüksek byte'ı, en yüksek nibble'ı, high word'ü ve low word'ü işaretleyin.

> **Çözüm:** High kısımlar soldan, low kısımlar sağdan sayılır. 32 bitlik bir double word'de en yüksek byte en soldaki 8 bit, en yüksek nibble en soldaki 4 bit, high word soldaki 16 bit, low word sağdaki 16 bittir. En soldaki bit MSB'dir.

<!-- BELİRSİZ: Soru slaytındaki double word değeri karelerde görünmüyor. -->

**Soru 2** (ekrandan, 00:40:00): $(157)_{10} = (?)_2$, $(842)_{10} = (?)_8$, $(1600)_{10} = (?)_{16}$.

> **Çözüm:** Sürekli bölme ve kalanları alttan yukarı okuma: $(10011101)_2$, $(1512)_8$, $(640)_{16}$.

**Soru 3** (ekrandan, 00:45:00): $(110010)_2$, $(3220)_8$ ve $(2F0C)_{16}$ sayılarını onluk tabana çevirin.

> **Çözüm:** 50, 1680, 12044.

**Soru 4** (ekrandan, 00:50:00): $(111110001)_2 = (?)_8$, $(1101110010)_2 = (?)_{16}$, $(465)_8 = (?)_2$.

> **Çözüm:** Üçerli/dörderli gruplama: $(761)_8$, $(372)_{16}$, $(100110101)_2$.

**Soru 5** (ekrandan, 00:55:00): $(A1DB)_{16} = (?)_2$, $(443)_8 = (?)_{16}$, $(BCD)_{16} = (?)_8$.

> **Çözüm:** $(A1DB)_{16} = (1010\,0001\,1101\,1011)_2$ (derste gösterildi). $(443)_8 = 100\,100\,011_2 = (123)_{16}$. $(BCD)_{16} = 1011\,1100\,1101_2 = 101\,111\,001\,101_2 = (5715)_8$. Son iki sonucun sonuç slaytı karelerde görünmüyor; değerler python ile kontrol edildi.

**Soru 6** (ekrandan, 01:00:00): Soldaki tabloda verilen ikilik gösterimlerin onluk karşılığını bulun; sağdaki tabloda verilen onluk sayıların (13, 48, 32, $-32$, 63, 60) 8 bitlik ikilik gösterimini ve ikiye tümleyenini bulun. Soldaki ikilik değerler: `1000 0100`, `1111 0110`, `0001 0011`, `0110 0010`, `1111 1111`, `0000 0001`.

> **Çözüm:** Bölüm 7.5'teki tablolar. Soldakiler sırasıyla $-124$, $-10$, 19, 98, $-1$, 1'dir. 63'ün ikiye tümleyeni `1100 0001`'dir (slayttaki `0011 1111` hatalıdır).

**Soru 7** (ekrandan, 01:25:00): (1) Bir sayıyı Excess-16 formatında ifade edebilmek için kaç bit gereklidir? (2) $29/8$ sayısını binary 8-bit floating point olarak yazınız.

> **Çözüm:** (1) $2^{N-1} = 16 \Rightarrow N = 5$ bit. (2) `0 110 1110`; saklanan değer $3\frac{1}{2}$, kesme hatası $1/8$ (Bölüm 8.2).

**Soru 8** (ekrandan, 01:45:00): $2\frac{7}{8}$ sayısını 1 bit işaret, 3 bit üs, 4 bit mantis biçiminde yazın. Kesme hatası ne kadardır?

> **Çözüm:** $10.111_2 = 0.10111 \times 2^2$ → `0 110 1011`. Saklanan değer $2\frac{3}{4}$, kesme hatası $1/8$.

**Soru 9** (derste sözlü, 01:47:06): Verilen kapı devresinde $A = 0$, $B = 1$, $C = 0$ için çıkış nedir?

> **Çözüm:** AND($A$, $B$) = 0, NAND($A$, $C$) = 1; son kapının çıkışı 1'dir (Bölüm 10.1).

<!-- BELİRSİZ: Devre çizimi karelerde görünmüyor. -->

**Soru 10** (ekrandan, 01:50:00): $9 + 12 = (?)_2$, $9 - 12 = (?)_2$, $26 - 12 = (?)_2$.

> **Çözüm:** $(00010101)_2$, $(11111101)_2 = -3$, $(0001110)_2 = 14$.

**Soru 11** (ekrandan, 02:05:00): $01111111 + 01111110$ toplamını 8 bitlik işaretli sayılarla yapın. Sonuç doğru mudur?

> **Çözüm:** Sonuç `11111101` çıkar ve negatif görünür; oysa $127 + 126 = 253$'tür ve 8 bitlik işaretli aralığa ($-128 \dots 127$) sığmaz. İki pozitif sayının toplamı negatif çıktığı için taşma vardır.

## Dersin Toparlaması

Bu uygulama oturumunda sayı sistemlerinin temel işlemleri soru çözerek tekrar edildi. Önce veri birimleri (nibble, byte, word, double word) ve en anlamlı/en anlamsız kısım kavramı hatırlatıldı. Ardından onluk tabandan başka tabanlara bölme yöntemiyle, başka tabanlardan onluğa basamak ağırlıklarıyla dönüşüm yapıldı. İkinin kuvveti olan tabanlar arasında gruplama yöntemi gösterildi; ortak tabanı olmayan sekizlik ve onaltılık arasında ikilik üzerinden geçildi. Bire ve ikiye tümleyen gösterimleri, değer aralıkları ve negatif sayıların gösterimi geniş bir tablo üzerinde çalışıldı.

Oturumun ikinci yarısında 8 bitlik kayan nokta biçimi (1 işaret, 3 bit Excess-4 üs, 4 bit mantis), normalleştirme ve mantise sığmayan bitlerden doğan kesme hatası iki örnekle işlendi. Son olarak mantık kapıları, bit bazında işlemler, ikilik toplama ve iki yolla çıkarma, aynı işaretli sayıların toplamında oluşan taşma durumu ele alındı. Kesme hatası ile taşmanın farklı kavramlar olduğu özellikle vurgulandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
