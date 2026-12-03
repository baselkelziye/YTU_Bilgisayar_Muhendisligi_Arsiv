# Ders 4 Genişletilmiş Notu: Algoritma İyileştirme Problemleri: Swap, Pisagor Üçlüsü, Sayı Üçgeni ve Palindromlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yaklaşımı
- 2. İki değişkenin yer değiştirmesi (swap)
- 3. Toplamı 1000 olan Pisagor üçlüsü
- 4. Sayı üçgeninde n'inci satırın son elemanı
- 5. Diziyi ters çevirme
- 6. Palindrom diziler
- 7. 6 basamaklı palindrom sayılar
- 8. n basamaklı palindrom sayıların adedi
- 9. İyi algoritmanın önemi
- 10. Kendi başına çalışılacak iki problem
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yaklaşımı

Bu ders çevrim içi yapıldı ve bütün çözümler beyaz tahtada akış diyagramı olarak çizildi; C kodu yazılmadı. Her problemde aynı yol izlendi: önce akla gelen ilk ve en doğrudan çözüm kuruldu, sonra bu çözümün kritik noktasından (en içteki sorgu ya da işlem) kaç kez geçildiği sayıldı, en sonda problemin yapısı incelenerek daha az işlem yapan bir çözüm arandı. Öğrencilere her problemde birkaç dakika düşünme süresi verildi ve sohbete yazılan öneriler tartışıldı.

Akış diyagramlarında döngü kutusu `i ← 1 || 1` üst satırı ve alt satırında bitiş değeri (`1000`, `N` gibi) olacak biçimde çizildi: değişken 1'den başlar, birer artar, alt satırdaki değere kadar gider (ekrandan, 00:30:00).

## 2. İki değişkenin yer değiştirmesi (swap)

### 2.1 Problem ve standart çözüm

İlk problem iki değişkenin içindeki değerlerin yer değiştirmesidir. Başlangıçta `a = 4`, `b = 8` ise işlemden sonra `a = 8`, `b = 4` olmalıdır (ekrandan, 00:15:00).

Hoca önce şunu sordu: işe `a = b` ile başlarsak ne olur? Bu durumda 8 değeri `a`'ya atanır, ama `a`'nın eski değeri olan 4'e bir daha erişilemez. Demek ki `a`'nın üzerine yazmadan önce değerini bir yerde saklamak gerekir. Standart çözüm geçici bir değişken kullanır (ekrandan, 00:15:00):

```text
temp = a
a = b
b = temp
```

İlk iki satırdan sonra `temp` içinde `a`'nın eski değeri, `a` içinde `b`'nin değeri vardır; üçüncü satır `temp`'deki değeri `b`'ye yazar.

### 2.2 Ek değişken kullanmadan swap

Ardından şu soru soruldu: `temp` gibi yeni bir değişken tanımlamadan `a` ile `b`'nin değerleri yer değiştirilebilir mi? Öğrencilerden gelen öneriler (sohbete yazılan ve sözlü olanlar) toplama ve çıkarmaya dayanıyordu. Bir öğrencinin önerisinde `b` doğru çıkıyordu ama `a` hâlâ `a + b` olarak kalıyordu; hoca sonuna bir `a = a - b` adımı daha eklenmesi gerektiğini belirtti.

Fikir şudur: `a = b` yapınca `a` kaybolur, ama `a = a + b` yapınca `a` yalnızca `b` kadar artar ve `b` hâlâ elimizde olduğu için `a`'nın eski değerine geri dönülebilir. Hoca bunu çubuklarla gösterdi; çizimde `a` 2 birimlik, `b` 4 birimlik bir çubuktu (ekrandan, 00:20:00):

| Adım | İşlem | `a` | `b` |
|---|---|---|---|
| Başlangıç | | 2 | 4 |
| 1 | `a = a + b` | 6 | 4 |
| 2 | `b = a - b` | 6 | 2 |
| 3 | `a = a - b` | 4 | 2 |

İkinci adımda `a` içinde $a + b$ vardır; bundan `b` çıkarılınca geriye `a`'nın ilk değeri kalır ve bu `b`'ye yazılır (tahtadaki not: $b = a - b = (a+b) - b$). Üçüncü adımda `a` hâlâ $a + b$'dir, `b` ise artık `a`'nın ilk değeridir; çıkarma sonucunda `a`'ya `b`'nin ilk değeri yazılır.

### 2.3 Yöntemin sınırları ve zaman-bellek ödünleşimi

Bu yöntem toplamanın özelliğini kullandığı için yalnız üzerinde toplama yapılabilen türlerde çalışır. Örneğin `a` içinde "Ali", `b` içinde "Veli" gibi metinler olsaydı bu yöntem doğrudan uygulanamazdı.

Yöntemin bir maliyeti de vardır. Standart çözüm üç atama işlemidir. Toplama yöntemi ise bir toplama, iki çıkarma ve üç atama yapar. Yani zaman açısından biraz kaybedilir, bellek açısından (ek değişken olmadığı için) kazanılır.

> **Hocanın vurgusu:** Zaman ve bellek genellikle birbirine karşıdır: birinden kazanırken diğerinden kaybedersiniz. İkisini birden iyileştiren bir çözüm bulursanız çok iyi, ama böyle çözümler bulmak genelde zordur.

> **Ek bilgi (derste anlatılmadı):** C'de `int` gibi sınırlı aralıklı türlerde `a + b` toplamı türün sınırını aşarsa taşma olur; işaretli tamsayıda taşma tanımsız davranıştır. Bu yüzden toplama yöntemi çok büyük değerlerde güvenli değildir. Aynı fikir bit düzeyinde XOR işlemiyle de (`a ^= b; b ^= a; a ^= b;`) uygulanabilir.

## 3. Toplamı 1000 olan Pisagor üçlüsü

### 3.1 Problem

Aşağıdaki koşulları sağlayan $a, b, c$ üçlüleri bulunacak (ekrandan, 00:25:00):

$$a + b + c = 1000, \qquad a^2 + b^2 = c^2, \qquad a, b, c > 0 \text{ tam sayı}$$

Öğrencilerden sayıların kendisini değil, bulmak için kullanılacak algoritmayı çizmeleri istendi.

### 3.2 İlk çözüm: üç iç içe döngü

Kullanıcıdan bir şey okumaya gerek yoktur, problem sabittir. Her değişken 1 ile 1000 arasında olabileceği için üç iç içe döngü kurulur (ekrandan, 00:30:00):

```text
START
i ← 1 .. 1000 (birer artarak)
  j ← 1 .. 1000
    k ← 1 .. 1000
      eğer (i + j + k == 1000 && i*i + j*j == k*k) ise
        i, j, k yazdır
STOP
```

Hoca karşılaştırmada `==` yazdığını, atamayla karışmaması için bunu bilerek yaptığını belirtti. En içteki noktada `i`, `j`, `k`'nın 1-1000 arasındaki bütün birleşimlerine erişilir.

**Soru:** Bu `if` kaç kez sorgulanır? **Cevap:** Öğrencilerin sohbete yazdığı gibi $1000^3 = 10^9$ kez. Bu çok fazladır.

### 3.3 İlk iyileştirme önerisi

**Soru:** Çözüm, örneğin yarıya indirilebilir mi? **Cevap:** Bir öğrenci $c$'nin hem $a$'dan hem $b$'den büyük olacağını hatırlattı ve ikinci döngünün `i`'den, üçüncü döngünün `j`'den başlatılabileceğini önerdi. Hoca bunun, küpün tamamında arama yapmak yerine köşegenin bir tarafında arama yapmaya karşılık geldiğini ve aramayı kabaca yarı yarıya azalttığını söyledi.

### 3.4 İyileştirilmiş çözüm: iki döngü

Daha güçlü iyileştirme toplam koşulunu doğrudan kullanmaktır. `k` 1'den 1000'e taranmaz; `i` ve `j` belli olduğunda `k` hesaplanır (ekrandan, 00:35:00):

```text
START
i ← 1 .. 1000
  j ← 1 .. 1000
    k = 1000 - i - j
    eğer (i*i + j*j == k*k) ise
      i, j, k yazdır
STOP
```

Böylece üçünün toplamının 1000 olduğu zaten garanti edilmiş olur ve bunu ayrıca kontrol etmeye gerek kalmaz. Sorguda yalnız Pisagor koşulu kalır. Kritik noktadan $1000^2$ kez geçilir; önceki çözüm $1000^3$ olduğundan çözüm 1000 kat hızlanmıştır. Problem 1'den 1000'e değil de 1'den n'e kadar olsaydı, karmaşıklık $n^3$'ten $n^2$'ye inmiş olurdu.

> **Ders sonrası not:** İyileştirilmiş çözümü C'ye aktarıp derleyerek çalıştırdık (derste kod yazılmadı). Çıkan üçlü $200, 375, 425$'tir (ve `i`, `j` yer değiştirmiş hali $375, 200, 425$). `k = 1000 - i - j` negatif çıkabildiği için koşula `k > 0` eklemek daha güvenlidir; bu aralıkta negatif `k` ile ek bir sonuç çıkmadığını python ile doğruladık.

## 4. Sayı üçgeninde n'inci satırın son elemanı

### 4.1 Problem

Tahtaya şu üçgen çizildi (ekrandan, 00:40:00):

```text
        1
       2 3
      4 5 6
     7 8 9 10
   11 12 13 14 15
        ...
```

Her satırda eleman sayısı bir artar ve sayılar ardışık devam eder. Soru: 1000'inci (genel olarak n'inci) satırın son elemanı nedir?

### 4.2 Doğrudan çözüm: iç içe döngü

Satır sayısı kullanıcıdan `N` olarak okunur. Dış döngü satırları dolaşır (`i = 1..N`); iç döngü her satırda satır numarası kadar işlem yapar (`j = 1..i`). İşlem, bir sayacı birer birer artırmaktır (ekrandan, 00:45:00):

```text
START
N oku
t = 0
i ← 1 .. N
  j ← 1 .. i
    t = t + 1
t yazdır
STOP
```

Birinci satırda 1, ikincide 2, üçüncüde 3 işlem yapılır. Tahtada bu işlemler $N \times N$'lik bir karenin köşegen altındaki merdiven biçimli bölgesi olarak gösterildi; kritik noktadan kabaca $N^2/2$ kez geçilir.

### 4.3 Daha iyi çözümler

Sohbette bir öğrenci, sayıyı her satırda `i` kadar artıran (iç döngüsüz) bir çözüm önerdi; hoca bunun $n$'lik bir çözüm olduğunu ve öncekinden daha iyi olduğunu belirtti.

Sonra satır sonlarına bakıldı: $n = 1$ için 1, $n = 2$ için 3, $n = 3$ için 6, $n = 4$ için 10, $n = 5$ için 15. Bu sayı, o satıra kadar üçgende bulunan toplam sayı adedidir; 4. satırın sonu $1 + 2 + 3 + 4 = 10$'dur. Yani aranan değer 1'den n'e kadar sayıların toplamıdır. Öğrencilerin sohbete yazdığı gibi:

$$\text{son eleman}(n) = \frac{n(n+1)}{2}$$

$n = 1000$ için sonuç $1000 \cdot 1001 / 2 = 500500$'dür (ara adım eklendi).

**Soru:** Bu çözümün karmaşıklığı nedir? **Cevap:** $O(1)$; işlem sayısı n'e bağlı değildir. Hoca bunu, n'e bağlı bir toplamı sabit sayıda işleme indirgeyen ve daha önce anlatılan toplama hikâyesine benzetti <!-- BELİRSİZ: altyazıda "Galsuk" geçiyor; büyük olasılıkla Gauss kastediliyor -->.

> **Hocanın vurgusu:** Sabit sayının 3 ya da 5 olmasının bir anlamı yoktur. n değiştikçe yapacağınız işlem sayısı değişmiyorsa işlem sayınız n'den bağımsızdır; bu mükemmel bir şeydir.

Böylece aynı problem için $n^2/2$, $n$ ve $1$ işlemli üç çözüm görülmüş oldu.

## 5. Diziyi ters çevirme

### 5.1 Problem ve swap çiftleri

n elemanlı bir dizi ters çevrilecek. Örneğin `7 3 5 6 2` dizisi `2 6 5 3 7` olmalıdır (ekrandan, 01:05:00). Bunun için 1. eleman ile n'inci, 2. ile (n-1)'inci, 3. ile (n-2)'inci eleman swap edilir; genel olarak `i` ile `n - i + 1` yer değiştirir (ekrandan, 01:05:00).

### 5.2 İlk akış diyagramı ve hatası

```text
START
N oku
i ← 1 .. N
  A[i] oku
i ← 1 .. N
  t = A[i]
  A[i] = A[N-i+1]
  A[N-i+1] = t
STOP
```

**Soru:** `i` 1'den N'e kadar gidip bu swap'ı yaparsa çözüm olur mu? **Cevap:** Olmaz. Bir öğrencinin cevabıyla: N/2'den sonra elemanlar eski yerlerine geri yazılmaya başlar. Dizinin ikinci yarısında aynı çiftler bir kez daha swap edilir ve ilk yarıda yapılan işlemler geri alınır; sonunda dizi başlangıçtaki haline döner.

### 5.3 Doğru sınır

Döngü n'e kadar değil, $\lfloor n/2 \rfloor$'ye (n/2'nin aşağı yuvarlanmışına) kadar gitmelidir. 8 elemanlı dizide 4'e, 9 elemanlı dizide yine 4'e kadar gidilir; 9 elemanlı dizide 5. eleman ortada kalır ve yeri değişmez. Bu sınırla çözüm doğrudur.

## 6. Palindrom diziler

### 6.1 Tanım

Ters çevrildiğinde aynı kalan dizilere palindrom denir (ekrandan, 01:10:00):

| Dizi | Tersi | Palindrom mu? |
|---|---|---|
| 1 2 3 | 3 2 1 | Hayır |
| 1 3 1 | 1 3 1 | Evet |
| a k a | a k a | Evet |
| a k k a | a k k a | Evet |

Soru: verilen bir sayı dizisinin palindrom olup olmadığı nasıl bulunur? (Karakterler düşünülmeden, içinde rakamlar olan bir dizi üzerinden.)

### 6.2 A yöntemi: kopya ve karşılaştırma

Önceki ters çevirme kodu doğrudan orijinal diziye uygulanırsa orijinal kaybolur ve karşılaştırma yapılamaz. Bu yüzden önce orijinal saklanır: `A = x1 x2 x3 x4` dizisinden ters çevrilmiş `B = x4 x3 x2 x1` dizisi üretilir ve iki dizi eleman eleman karşılaştırılır (ekrandan, 01:10:00).

Maliyet: ters çevirme $n/2$, karşılaştırma $n$; toplam $n/2 + n$ (ekrandan, 01:15:00).

> **Hocanın vurgusu:** Birden fazla terim toplanıyorsa karmaşıklıkta asıl kritik olan en büyüğüdür. $n/2 + n$ karmaşıklık açısından $n$ sayılır.

### 6.3 B yöntemi: uçlardan karşılaştırma

Sohbette bir öğrenci yeni dizi oluşturmadan n/2'ye kadar kontrol etmeyi önerdi. Ters çevirme diyagramındaki swap kutusu yerine bir soru konur: `A[i]` ile `A[n-i+1]` eşit mi? Eşit olduğu sürece `i` bir artırılır ve devam edilir; eşit olmadığı anda döngüden çıkılır. Kaç adım gidileceği önceden bilinmediği için burada `while` kullanılır. Döngü en fazla $\lfloor n/2 \rfloor$'ye kadar döner.

Döngüden çıkınca bir kez daha sorulur: eşitsizlik bulunduğu için mi çıkıldı, yoksa `i` sınırı aştığı için mi? Birinci durumda dizi palindrom değildir, ikinci durumda palindromdur.

B yönteminin maliyeti $n/2$'dir (ekrandan, 01:15:00). Hoca, kabaca düşünüldüğünde $n/2$'nin de yine n mertebesinde olduğunu ekledi.

## 7. 6 basamaklı palindrom sayılar

### 7.1 Arama yaklaşımı

Problem: 6 basamaklı palindrom sayıları ekrana yazdır (ekrandan, 01:15:00). 6 basamaklı sayılar 100.000 ile 999.999 arasındadır. İlk yaklaşım bu aralıktaki her sayıyı dolaşmak, basamaklarını ayırıp 6 elemanlı bir diziye koymak ve diziye A ya da B yöntemini uygulamaktır; palindromsa sayı yazdırılır.

Maliyet: yaklaşık $10^5$ sayı, her biri için B yöntemiyle $n/2 = 3$ işlem; yani $10^5 \times 3$ mertebesinde. Hoca 3 çarpanının çok önemli olmadığını, kritik olanın $10^5$ olduğunu belirtti; n basamak için bu $10^{n-1}$'dir (ekrandan, 01:20:00). <!-- BELİRSİZ: tahtada "10^5 x" yanındaki çarpan 6'ya benziyor; sözlü anlatımda 3 deniyor -->

### 7.2 Üretme yaklaşımı

6 basamaklı bir palindromun yapısına bakılır: `123321`, `405504`. Sağdaki üç basamak, soldaki üç basamağın tersidir (ekrandan, 01:20:00). O halde:

```text
i ← 100 .. 999
  i'yi basamaklarına ayır: a b c
  a b c c b a yazdır
```

İstenirse yazılan rakamlar bir sayıya da dönüştürülebilir. Burada palindrom sayılar aranmaz, kuralları bilindiği için doğrudan oluşturulur.

> **Hocanın vurgusu:** Palindrom sayıları aramak yerine palindrom sayıları oluşturun. Bütün sayıları kontrol etmek yerine, palindromların sahip olduğu kuralı kullanarak hepsini üretiyoruz.

Maliyet yaklaşık 900, yani $10^3$ mertebesindedir. n basamak için arama $10^{n-1}$ iken üretme $10^{\lfloor n/2 \rfloor}$'dir (ekrandan, 01:20:00).

### 7.3 Tek basamak sayısı

**Soru:** 7 basamaklı palindromlar istenirse işlem değişir mi? **Cevap:** Değişmez. Yine 100'den 999'a gidilir ve `a b c` ayrılır; yalnız `a b c` ile `c b a` arasına bir rakam konur. Bu rakam 0'dan 9'a kadar herhangi biri olabilir. Bu 10 katlık ek iş sabit sayıdadır, n'e bağlı değildir; bu yüzden karmaşıklık yine $10^{\lfloor n/2 \rfloor}$ kalır.

## 8. n basamaklı palindrom sayıların adedi

### 8.1 Sayarak bulma

Palindromları yazdırmak yerine kaç tane olduğu sorulursa, aynı üretme döngüsünde ekrana yazmak yerine bir sayaç artırılır. Maliyet üretmeyle aynıdır.

### 8.2 Tablo

Basamak sayısı n, palindrom adedi $P(n)$ olsun. Baştaki sıfırlar sayılmaz (örneğin 099 üç basamaklı kabul edilmez); sayılar pozitif olduğu için 0 da alınmaz.

- **1 basamak:** 1, 2, ..., 9; yani 9 tane.
- **2 basamak:** Bir öğrenci önce 10 dedi; hoca örnekleri sordu: 11, 22, 33, ..., 99. Yani yine 9 tane. Sohbette yazılan 90 cevabının iki basamak için doğru olmadığı belirtildi.
- **3 basamak:** 2 basamaklı her palindromun ortasına 0-9 arası 10 rakamdan biri yazılabilir. Örneğin 22'den 202, 212, 222, 232, 242, ..., 292 üretilir (ekrandan, 01:25:00). $9 \times 10 = 90$.
- **4 basamak:** 1001, 1111, 1221, ..., 9999; yani ilk iki basamak 10'dan 99'a kadar gider, 90 tane (ekrandan, 01:25:00).
- **5 ve 6 basamak:** Her birinde ortaya yine 10 farklı rakam gelebileceği için 900'er tane.

| n | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| $P(n)$ | 9 | 9 | 90 | 90 | 900 | 900 |

(ekrandan, 01:30:00)

### 8.3 Genel formül

Değerler $9 \times 10^0, 9 \times 10^0, 9 \times 10^1, 9 \times 10^1, 9 \times 10^2, 9 \times 10^2$ biçiminde yazılabilir. Buradan (ekrandan, 01:30:00):

$$P(k) = 9 \times 10^{\lfloor (k-1)/2 \rfloor}$$

Kontrol: $k = 5$ için $(5-1)/2 = 2$, $9 \times 10^2 = 900$. $k = 6$ için $(6-1)/2 = 2{,}5$, aşağı yuvarlanınca 2, yine 900. Tablonun bütün değerlerini kaba sayımla python'da doğruladık.

### 8.4 Formülün karmaşıklığı

**Soru:** Bu işlemin karmaşıklığı $O(1)$ mi? **Cevap:** Bir öğrenci tek bir işlem yapıldığını söyledi. Hoca, örneğin $k = 22$ için bu ifadenin nasıl hesaplanacağını sordu; $10$ üzeri bir şeyi bulmak için 10'u o kadar kez kendisiyle çarpmak, yani bir döngü gerekir. Bu yüzden maliyet yaklaşık $(k-1)/2$ çarpmadır; bu da kabaca n mertebesindedir. Hoca, bir sayının n'inci kuvvetinin ileride n işlem yerine $\log_2 n$ işlemle hesaplanabileceğini de hatırlattı.

Yine de iyileşme çok büyüktür: üretme yaklaşımı $10^{n/2}$ mertebesindeyken formül n mertebesindedir. n = 3 durumunu düşünmek yeterlidir: 1000'den 3'e iniş.

> **Ek bilgi (derste anlatılmadı):** $\log_2 n$ işlemle kuvvet alma "karesini alarak üs alma" (hızlı üs alma) yöntemidir: $x^{2m} = (x^m)^2$ ve $x^{2m+1} = x \cdot (x^m)^2$ bağıntıları kullanılarak üs her adımda yarıya indirilir.

## 9. İyi algoritmanın önemi

Hoca, bu derste çözülen problemlerin ortak yönünü şöyle özetledi: bilgisayarlar hızlıdır ve problemleri yalnız bu hıza güvenerek çözmek mümkündür; ama biraz analiz ve matematikle aynı problemler çok daha kısa sürede ya da daha az bellekle çözülebilir. Bilgisayar mühendisliğinin özü iyi algoritma geliştirmektir.

n küçükken bu hızlandırmaların etkisi görülmez. Örneğin bir diziyi sıralarken $n^2$ yerine $n \log_2 n$ işlem yapan bir yöntem 10 elemanlı dizide pratikte fark yaratmaz. Palindrom örneğinde n = 2 iken bir tarafta 100, diğer tarafta 2 işlem vardır; 50 kat hızlanma milisaniyeler düzeyinde kalır ve fark edilmez. Ancak işlenen veri miktarı sürekli artmaktadır: kayıt altına alınan davranış ve bilgi miktarı hızla büyümekte, telefonlardan ve sosyal medyadan çok büyük miktarda veri toplanmaktadır. Hocanın örneğiyle, bugün ortalama bir kişi için 10 megabayt veri varsa birkaç yıl sonra bu 10 gigabayt olabilir. Büyük veride iyi algoritmanın etkisi büyük olur.

> **Hocanın vurgusu:** "Bilgisayar zaten hızlı" diye düşünerek giderseniz çözümleriniz yetersiz kalabilir. Önce problemi çözün, sonra matematiği ve analizi kullanarak, problemdeki varsayımları görerek onu iyileştirin.

## 10. Kendi başına çalışılacak iki problem

Hoca, dersin sayfasında ders notlarının yanında bulunan sorulardan ikisini anlattı ve çözümlerini vermedi. Bu sorular üzerinde internetten çözüm aramadan önce kendi başına çalışılmasını istedi.

> **Hocanın vurgusu:** Bir problemle karşılaştığınızda önce mutlaka kendiniz çözmeye çalışın; çözemezseniz yardım alın. İş hayatında karşılaşacağınız problemlerin çözümü bir yerde hazır olmayacak; problem çözme yeteneğinizi şimdiden keskinleştirmezseniz ileride zorlanırsınız. Kendi çözümünüzü bulduktan sonra başka çözümlere bakıp karşılaştırabilirsiniz.

### 10.1 Toplamı çarpımına eşit n sayı

Kullanıcı n'i verecek; program toplamı çarpımına eşit olan n tane pozitif tam sayı bulacak (ekrandan, 01:40:00). Derste verilen örnekler:

- $n = 2$: $2 + 2 = 2 \times 2$
- $n = 3$: $1 + 2 + 3 = 1 \times 2 \times 3$
- $n = 7$: $4 + 3 + 1 + 1 + 1 + 1 + 1 = 4 \times 3 \times 1 \times 1 \times 1 \times 1 \times 1 = 12$

Hoca varsayım oluşturmamak için problemle ilgili daha fazla ipucu vermedi.

### 10.2 Kurala göre üretilen dizi

Dizi indisleri 0'dan başlar ve kural şudur (ekrandan, 01:45:00):

$$a(0) = 0, \qquad a(n) = \begin{cases} a(n-1) - n, & a(n-1) > n \text{ ve } a(n-1) - n \text{ dizide yoksa} \\ a(n-1) + n, & \text{aksi halde} \end{cases}$$

Hoca diziyi adım adım oluşturdu:

| n | Kontrol | Uygulanan kural | $a(n)$ |
|---|---|---|---|
| 0 | | başlangıç | 0 |
| 1 | $a(0) = 0 > 1$? Hayır | $0 + 1$ | 1 |
| 2 | $a(1) = 1 > 2$? Hayır | $1 + 2$ | 3 |
| 3 | $a(2) = 3 > 3$? Hayır | $3 + 3$ | 6 |
| 4 | $6 > 4$ evet; $6 - 4 = 2$ dizide (0, 1, 3, 6) yok | $6 - 4$ | 2 |
| 5 | $2 > 5$? Hayır | $2 + 5$ | 7 |
| 6 | | $7 + 6$ | 13 |
| 7 | | $13 + 7$ | 20 |

Görev, girilen n için dizinin n'inci elemanını bulan, yani diziyi üreten bir kod yazmaktır. Araştırılacak soru: n sonsuza giderken bu dizi bütün pozitif tam sayıları içerir mi? Şu ana kadar örneğin 4 ve 5 görünmemektedir; ileride ortaya çıkıp çıkmayacakları sorulmaktadır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): `a = 4`, `b = 8` değerlerini yer değiştiren işlemleri yazın; ardından aynı işi ek bir değişken kullanmadan yapın.

> **Çözüm (derste verildi):** `temp = a; a = b; b = temp;`. Ek değişkensiz: `a = a + b; b = a - b; a = a - b;`. Ara değerler (ara adım eklendi): ilk adımda $a = 4 + 8 = 12$; ikinci adımda $b = 12 - 8 = 4$; üçüncü adımda $a = 12 - 4 = 8$. Sonuç $a = 8$, $b = 4$.

**Soru 2** (ekrandan, 00:25:00): $a + b + c = 1000$, $a^2 + b^2 = c^2$ ve $a, b, c > 0$ tam sayı olan üçlüleri bulan algoritmayı çizin. Karmaşıklığını hesaplayın ve iyileştirin.

> **Çözüm (derste verildi):** Üç iç içe döngü $10^9$ sorgu yapar. `k = 1000 - i - j` ile iki döngüye inilir ve $10^6$ sorgu kalır. Aşağıdaki C kodu derste yazılmadı; tarafımızdan yazılıp `gcc -Wall` ile derlendi ve çalıştırıldı. Çıktı `200 375 425` ve `375 200 425`'tir.

```c
#include <stdio.h>

int main(void) {
    int i, j, k;
    for (i = 1; i <= 1000; i++) {
        for (j = 1; j <= 1000; j++) {
            k = 1000 - i - j;
            if (k > 0 && i * i + j * j == k * k)
                printf("%d %d %d\n", i, j, k);
        }
    }
    return 0;
}
```

**Soru 3** (ekrandan, 00:40:00): 1; 2 3; 4 5 6; ... biçimindeki üçgende 1000'inci satırın son elemanı nedir? Farklı karmaşıklıkta çözümler önerin.

> **Çözüm (derste verildi):** İç içe döngüyle sayaç artırma $n^2/2$, her satırda sayacı `i` kadar artırma $n$, formül $n(n+1)/2$ ise $O(1)$ işlemdir. $n = 1000$ için sonuç $500500$'dür (ara adım eklendi).

**Soru 4** (derste sözlü, 01:05:48): Diziyi ters çevirirken `i` 1'den n'e kadar gidip `A[i]` ile `A[n-i+1]` swap edilirse sonuç doğru olur mu?

> **Çözüm (derste verildi):** Hayır. İkinci yarıda aynı çiftler yeniden swap edilir ve dizi eski haline döner. Döngü $\lfloor n/2 \rfloor$'ye kadar gitmelidir.

**Soru 5** (ekrandan, 01:10:00): Bir sayı dizisinin palindrom olup olmadığını bulan iki yöntem önerin ve karmaşıklıklarını karşılaştırın.

> **Çözüm (derste verildi):** A yöntemi: ters çevrilmiş kopya üret ve karşılaştır, $n/2 + n$. B yöntemi: `while` ile `A[i]` ve `A[n-i+1]`'i $\lfloor n/2 \rfloor$'ye kadar karşılaştır, ilk eşitsizlikte çık, $n/2$.

**Soru 6** (ekrandan, 01:15:00): 6 basamaklı palindrom sayıları ekrana yazdırın.

> **Çözüm (derste verildi):** `i = 100..999` için `i`'yi `a b c` basamaklarına ayırıp `a b c c b a` yazdırın. Maliyet $10^3$; bütün 6 basamaklı sayıları taramak $10^5$ mertebesindedir.

**Soru 7** (ekrandan, 01:30:00): n basamaklı kaç palindrom sayı vardır? $n = k$ için formül bulun ve karmaşıklığını söyleyin.

> **Çözüm (derste verildi):** $P(k) = 9 \times 10^{\lfloor (k-1)/2 \rfloor}$; $P(1..6) = 9, 9, 90, 90, 900, 900$. Üs döngüyle hesaplanırsa yaklaşık $(k-1)/2$ çarpma gerekir, yani maliyet n mertebesindedir.

**Soru 8** (ekrandan, 01:40:00): Kullanıcının verdiği n için toplamı çarpımına eşit olan n tane pozitif tam sayı bulun.

> **Çözüm (derste verilmedi):** $n \ge 2$ için 2, n ve $(n-2)$ tane 1 seçilebilir. Toplam $2 + n + (n-2) = 2n$, çarpım $2 \cdot n = 2n$'dir. Örneğin $n = 7$ için `2 7 1 1 1 1 1` (toplam = çarpım = 14). Bu yalnız bir çözümdür; derste $n = 7$ için verilen `4 3 1 1 1 1 1` de geçerlidir. Aşağıdaki kod tarafımızdan yazıldı, `gcc -Wall` ile derlendi ve 3 ile 7 girdileriyle çalıştırıldı (`2 3 1` ve `2 7 1 1 1 1 1`).

```c
#include <stdio.h>

int main(void) {
    int n, i;
    scanf("%d", &n);
    if (n < 2) { printf("n en az 2 olmali\n"); return 0; }
    /* 2, n ve (n-2) tane 1: toplam = 2 + n + (n-2) = 2n, carpim = 2n */
    printf("2 %d", n);
    for (i = 0; i < n - 2; i++) printf(" 1");
    printf("\n");
    return 0;
}
```

**Soru 9** (ekrandan, 01:45:00): $a(0) = 0$; $a(n-1) > n$ ve $a(n-1) - n$ dizide yoksa $a(n) = a(n-1) - n$, değilse $a(n) = a(n-1) + n$. Girilen n için diziyi üreten kodu yazın. n sonsuza giderken dizi bütün pozitif tam sayıları içerir mi?

> **Çözüm (derste verilmedi):** Aşağıdaki kod tarafımızdan yazıldı, `gcc -Wall` ile derlendi ve $n = 10$ için `0 1 3 6 2 7 13 20 12 21 11` çıktısını verdi (derste hesaplanan ilk terimlerle uyumlu). Kod her adımda önceki terimleri tek tek tarar; bu yüzden maliyeti $n^2$ mertebesindedir. Bütün pozitif tam sayıları içerip içermediği sorusu araştırma sorusu olarak bırakıldı.

```c
#include <stdio.h>

int main(void) {
    int n, i, j, var, a[1000];
    scanf("%d", &n);          /* n < 1000 varsayildi */
    a[0] = 0;
    for (i = 1; i <= n; i++) {
        var = 0;
        for (j = 0; j < i; j++)
            if (a[j] == a[i - 1] - i) var = 1;
        if (a[i - 1] > i && !var)
            a[i] = a[i - 1] - i;
        else
            a[i] = a[i - 1] + i;
    }
    for (i = 0; i <= n; i++) printf("%d ", a[i]);
    printf("\n");
    return 0;
}
```

> **Ek bilgi (derste anlatılmadı):** Bu kural literatürde Recamán dizisi olarak bilinir. Bütün pozitif tam sayıları içerip içermediği büyük olasılıkla hâlâ açık bir problemdir; sayısal deneylerde bazı görece küçük sayıların çok uzun süre dizide görünmediği bildirilmiştir.

## Dersin Toparlaması

Bu derste beş farklı problem üzerinden aynı düşünme biçimi çalışıldı: önce doğrudan çözüm, sonra kritik noktadan kaç kez geçildiğini sayarak karmaşıklık, en sonda problemin yapısını kullanarak iyileştirme. Swap probleminde ek değişkenden kurtulmak zaman pahasına bellek kazandırdı. Pisagor üçlüsünde toplam koşulu bir döngüyü ortadan kaldırarak $n^3$'ü $n^2$'ye indirdi. Sayı üçgeninde satır sonlarının ardışık sayıların toplamı olduğunu görmek $n^2/2$'lik çözümü $O(1)$'e indirdi. Ters çevirme ve palindrom kontrolünde döngü sınırının $\lfloor n/2 \rfloor$ olması gerektiği görüldü. Palindrom sayılarda aramak yerine üretmek $10^{n-1}$'i $10^{\lfloor n/2 \rfloor}$'ye, adet formülü ise bunu n mertebesine indirdi.

Hoca bu iyileştirmelerin küçük verilerde fark edilmediğini, ama büyüyen veri miktarları karşısında iyi algoritma yazabilmenin bilgisayar mühendisliğinin temel becerisi olduğunu vurguladı. Bir sayının kuvvetinin $\log_2 n$ işlemle hesaplanması ileriki derslere bırakıldı; ders sonunda verilen iki problem ise öğrencilerin kendi başına çalışması içindir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
