# Ders 11 Genişletilmiş Notu: Hashing: Hash Fonksiyonları, Çakışma Çözümü, Doğrusal Yoklama, Çift Hashing ve Ayrı Zincirleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Arama Algoritmalarının Karmaşıklığı
- 2. Ekleme ve Silme Maliyetleri
- 3. Hashing'in Temel Fikri
- 4. Hash Fonksiyonu Yaklaşımları
- 5. Sayı Olmayan Anahtarlar ve Horner Yöntemi
- 6. Çakışma Problemi ve Açık Adresleme
- 7. Ekleme, Arama ve Silme
- 8. Kümelenme Problemi ve Çift Hashing
- 9. Tablo Uzunluğu ve Doluluk Oranı
- 10. Ekleme Algoritması: Eleman Varsa Uyar, Yoksa Ekle
- 11. Ayrı Zincirleme
- Örnek Sorular
- Dersin Toparlaması

## 1. Arama Algoritmalarının Karmaşıklığı

Böl ve yönet konusu (master teoremi, merge sort, quicksort) önceki derste bitirilmişti. Bu derste algoritma tasarımında en sık karşılaşılan iki işten biri olan arama ele alındı. Hoca önce öğrencilere daha önce gördükleri arama yöntemlerinin en kötü durum karmaşıklıklarını sordu ve cevapları ekrandaki "SEARCHING" sayfasına yazdı (ekrandan, 00:10:00).

- **Sırasız dizide sıralı arama (sequential search):** Aranan eleman herhangi bir yerde olabileceği için en kötü durumda bütün elemanlara bakılır: $N$.
- **Sıralı dizide ikili arama (binary search):** Her adımda bakılan eleman sayısı yarıya iner. 8 elemanlı dizide 8, 4, 2, 1 diye üç adımda sonuca varılır. Karmaşıklık $\lg_2 N$'dir.
- **İkili arama ağacı (BST):** Ağaç dengeliyse her adımda bakılacak eleman sayısı yarıya indiği için arama $\log N$'dir. Ancak ağacın dengesi bozulmuşsa, ör. elemanlar hep tek tarafa eklenip ağaç bir zincire dönmüşse, ikiye bölme imkânı kalmaz ve en kötü durum $N$ olur.
- **Hashing:** Karmaşıklık $N$'den bağımsızdır, $O(1)$. Hoca bu verimlilik yüzünden hashing'in gerçek dünyada en çok kullanılan arama yöntemi olduğunu söyledi.

## 2. Ekleme ve Silme Maliyetleri

Hoca yalnız aramanın değil, aynı veri yapısına eleman ekleme (insert) ve silme (delete) işlemlerinin de değerlendirilmesi gerektiğini gösterdi. Ekranda tablo şu hâle geldi (ekrandan, 00:15:00):

| Yöntem | Arama (en kötü) | Ekleme (en kötü) | Silme (en kötü) |
|---|---|---|---|
| Sıralı arama | $N$ | $1$ | $N$ |
| İkili arama | $\lg_2 N$ | $N$ | $N$ |
| BST | $N$ | $N$ | $N$ |
| Hashing | $O(1)$ | $O(1)$ | $O(1)$ |

### 2.1 Sırasız dizi

Dizi zaten sırasız olduğu için yeni eleman son boş göze yazılır; ekleme sabit zamanlıdır. Silmede ise silinen elemandan sonrakilerin hepsi bir öne kaydırılır. Ekrandaki örnekte `3 5 1 2 4` dizisinden 5 silinince 1, 2 ve 4 birer öne kayar ve dizi `3 1 2 4` olur (ekrandan, 00:15:00). En kötü durumda $N$ kaydırma gerekir.

### 2.2 Sıralı dizi

Sıralı dizide yeni elemanın gideceği yer ikili aramayla $\log N$ adımda bulunabilir. Ancak elemanı yerleştirmek için ondan büyük olanların hepsini bir ileri kaydırmak gerekir. Ekrandaki örnekte `3 5 7 9 10 12 19` gibi bir diziye 8 eklenecekti: 8'in yeri 7'nin arkası olarak bulunur, sonra 19, 12, 10 ve 9 sırayla birer ileri kaydırılır ve boşalan yere 8 yazılır (ekrandan, 00:15:00). Bu yüzden ekleme de silme de $N$'dir.

Ortalama durumda ikili aramada eleman bulmak logaritmiktir, ekleme ve silme ise ortalama $N/2$ kaydırma gerektirir. <!-- BELİRSİZ: Ekrandaki "Average" sütunu kısmen görünüyor; sıralı arama satırının ortalama ekleme değeri için hoca "n" ile "1" arasında düzeltme yaptı. Ortalama durumun tamamı karelerden okunamadı. -->

### 2.3 Hashing

Hashing'de ekleme, silme ve arama üçü de sabit zamanlıdır. Hoca, bu verimlilik nedeniyle hashing'in günlük hayatta pek çok yerde kullanıldığını vurguladı.

## 3. Hashing'in Temel Fikri

Bir anahtar (key), ör. bir öğrenci numarası, bir hash fonksiyonundan geçirilir ve bir sayı (indis) elde edilir. Elimizde $0$'dan $m-1$'e kadar gözleri olan, $m$ uzunluklu bir hash tablosu vardır. Fonksiyon ör. 5 ürettiyse eleman tablonun 5. gözüne yazılır. Daha sonra aynı anahtarın bilgileri istendiğinde anahtar yine fonksiyondan geçirilir, yine 5 elde edilir ve hiçbir arama yapmadan doğrudan 5. göze gidilir (ekrandan, 00:20:00).

Ekranda bu yapı için iki gereklilik yazıldı:

- **Tutarlı (consistent) olmak:** Aynı anahtar için fonksiyon her zaman aynı sayıyı üretmelidir. Bir kez 5, bir kez 95 üreten fonksiyon işe yaramaz.
- **Hesaplaması kolay (easy to compute) olmak:** Hoca, sanılanın aksine hash fonksiyonlarının çok karmaşık olması gerekmediğini, basit ve hızlı hesaplanan bir fonksiyon olması gerektiğini söyledi.

Asıl sorun şudur: tamamen ilgisiz başka bir anahtar da aynı indisi (ör. yine 5) üretebilir. Bu durumda ikinci eleman 5. göze gittiğinde orayı dolu bulur ve başka bir yere yerleştirilmesi gerekir. Başka bir yere yerleşmek, aramanın artık ilk bakılan gözde bitmeyeceği anlamına gelir. Bu çakışma (collision) problemi verimli çözülmezse algoritmanın karmaşıklığı artar.

Böylece üç soru ortaya çıkar. $N$ dizideki eleman sayısı, $m$ tablo uzunluğu (table size) olmak üzere:

- Tablo uzunluğu $m$ nasıl belirlenmelidir?
- Çakışma nasıl ele alınmalıdır?
- Hash fonksiyonu nasıl seçilmelidir?

Hoca, çok karmaşık bir fonksiyonla olabildiğince tekil sayılar üretmeye çalışmanın doğru yaklaşım olmadığını, bunun yerine istatistiksel olarak farklı anahtarların aynı yere düşmesini nasıl azaltabileceğimize odaklanmak gerektiğini söyledi. Bu da daha çok tablo uzunluğuna bağlıdır.

## 4. Hash Fonksiyonu Yaklaşımları

### 4.1 Bölme (division) yöntemi

En basit yaklaşım, anahtarın tablo uzunluğuna göre modunu almaktır:

$$h(key) = key \bmod m$$

Derste $m = 11$ alındı; tablonun gözleri 0'dan 10'a kadardır:

- $17 \bmod 11 = 6$: 17, 6. göze yazılır.
- $11 \bmod 11 = 0$: 11, 0. göze yazılır.
- $15 \bmod 11 = 4$: 15, 4. göze yazılır.
- Ardından 4 gelir: $4 \bmod 11 = 4$. 4. gözde zaten 15 vardır; bu bir çakışmadır.

> **Ders sonrası not:** Hoca 4 için önce "11 mod 4" dedi; doğrusu $4 \bmod 11 = 4$'tür. Sonuç (4. göz) değişmez.

Çakışmanın nasıl çözüleceği, önce fonksiyonlar tamamlandıktan sonra ele alındı.

### 4.2 Çarpma (multiplication) yöntemi

İkinci yaklaşım ekranda şöyle yazıldı (ekrandan, 00:25:00):

$$hf(key) = \lfloor m \cdot ((key \cdot A) \bmod 1) \rfloor, \qquad A = \frac{\sqrt{5}-1}{2}$$

$A$ sabiti Knuth'un önerdiği değerdir; başka sabitler de kullanılabilir. ("hf" adı hocanın kısaltmasıdır.) Bir sayının $1$'e göre modu, o sayının kesir kısmını verir.

Örnek: $m = 10000$, $key = 123456$.

- $123456 \cdot A \approx 76300.0041151$
- $(123456 \cdot A) \bmod 1 = 0.0041151$
- $10000 \cdot 0.0041151 = 41.151$
- Aşağı yuvarlanınca (tam kısım) 41: anahtar 10000 uzunluklu tablonun 41. gözüne yazılır.

> **Ders sonrası not:** Ekranda $A$'nın ondalık değeri el yazısıyla "0.61..." biçiminde yazıldı ve tam okunmuyor; $(\sqrt{5}-1)/2 = 0.6180339887\ldots$'dır. Hocanın verdiği $76300.0041151$ ara sonucu bu doğru değerle elde edilir (python ile kontrol edildi).

## 5. Sayı Olmayan Anahtarlar ve Horner Yöntemi

### 5.1 Adres olarak ne kullanılır?

Hoca, tabloda adres üretmek için neyin kullanılabileceğini sordu: öğrenci numarası, kimlik numarası, pasaport numarası, ya da ad-soyad. Adres olarak kullanılan bilginin olabildiğince tekil (unique) olması gerekir. Öğrenci numarası yerine ad-soyad kullanılırsa aynı adda birden fazla kişi olduğunda karışıklık çıkar; bu yüzden genelde kişiye özel kimlik bilgileri kullanılır (ekrandan, 00:30:00).

Bu bilgilerin sayı olması şart değildir. Bazı öğrenci numaraları harf de içerebilir (ör. `"12AB345"` biçiminde bir değer); bu durumda anahtar bir string'dir. İşlem iki aşamalıdır: string önce sayıya çevrilir (convert to number), sonra hash fonksiyonundan geçirilerek adres elde edilir.

### 5.2 Harf kodlarını toplamak neden yetmez?

Bir kelimenin harflerinin kodlarını düz toplamak akla gelen ilk yoldur. Ama aynı harflerden oluşan iki farklı kelime (ör. "Ekim" ve "Kime") bu yolla aynı sayıyı verir. Ekranda hoca da aynı harflerden oluşan iki kelimeyle bu toplamların eşit çıktığını gösterdi (ekrandan, 00:30:00). Amaç çakışmayı azaltmak olduğuna göre, bu sorunun sayıya çevirme aşamasında çözülmesi gerekir.

### 5.3 Horner yöntemi

$L$ uzunluklu bir `str` string'i için Horner yaklaşımı şöyledir (altyazıdan):

$$R^{L-1}\cdot str[0] + R^{L-2}\cdot str[1] + \dots + R^{0}\cdot str[L-1]$$

<!-- BELİRSİZ: Formülün yazıldığı an (yaklaşık 00:30:30-00:31:20) karelerde yok; formül altyazıdaki anlatımdan kuruldu. -->

Horner yönteminde $R$ genelde 31 alınır. Her harf için ASCII kodu doğrudan kullanılabilir, ama hocaya göre harfin alfabedeki sırasını kullanmak daha doğru olabilir. Ör. yalnız büyük harf olduğu biliniyorsa `str[0] - 'A' + 1` gibi bir değer kullanılır. Önemli olan, aynı harfin farklı basamaklarda farklı katkı yapmasıdır. Dört harfli bir kelime için değer $31^3\cdot c_0 + 31^2\cdot c_1 + 31\cdot c_2 + c_3$ olur; harflerin yeri değişince sonuç da değişir.

## 6. Çakışma Problemi ve Açık Adresleme

### 6.1 Problem

Ekrandaki örnekte $m = 7$ uzunluklu tabloya sırayla 3, 10, 17 ve 24 eklendi (ekrandan, 00:35:00):

```text
3  % 7 = 3
10 % 7 = 3
17 % 7 = 3
24 % 7 = 3
```

Hepsi 3. göze düşer. 3 oraya yerleşir; 10 bir aşağıya, 17 bir aşağıya, 24 de dolu gözleri geçip 6. göze yerleşir. Böyle art arda dizilen elemanlarda 24'ü aramak için 3, 4, 5 ve 6. gözlere tek tek bakmak gerekir. Çakışma çok olursa $N$ eleman için $N$ karşılaştırma yapmaya kadar gidilebilir. Hoca, hashing'in güzelliğinin bu problemi çözebilmesinde olduğunu söyledi: çakışma tamamen önlenemese de olabildiğince azaltılırsa arama süresi yine $O(1)$'de tutulabilir.

> **Ders sonrası not:** Ekranda başlık "COLLUSION PROBLEM" diye yazıldı; doğru terim "collision" (çakışma) olmalıdır.

### 6.2 Doğrusal yoklama (linear probing)

Çakışma olduğunda yeni elemanın nereye yerleşeceğine dair ilk yaklaşım açık adreslemedir (open addressing); en çok kullanılan biçimi doğrusal yoklamadır (ekrandan, 00:40:00). Elemanı yerleştirmek için yapılan her kontrol bir **probe** (yoklama) sayılır.

$$hash(key, i) = ((key \bmod m) + i) \bmod m$$

Burada $i$ kaçıncı deneme olduğunu gösterir. $m = 7$ iken önce 3 gelir, $3 \bmod 7 = 3$ ile 3. göze yerleşir. Sonra 10 gelir:

- $i = 0$: $(10 \bmod 7 + 0) \bmod 7 = 3$; 3. göz dolu.
- $i = 1$: $(10 \bmod 7 + 1) \bmod 7 = 4$; eleman 4. göze yerleşir.

$key \bmod m$ bir kez hesaplanır; sonra yalnız $i$ artırılarak boş göz bulunana kadar ilerlenir.

### 6.3 Dış mod neden şart?

Hoca bu noktaya özellikle dikkat çekti. Ekrandaki tabloda $m = 7$ ve 3, 4, 5, 6. gözler dolu (3, 7, 5, 6) iken $key = 17$ eklenir (ekrandan, 00:40:00):

- $i = 0$: $(17 \bmod 7 + 0) \bmod 7 = 3 \bmod 7 = 3$; dolu.
- $i = 1$: $(3+1) \bmod 7 = 4$; dolu.
- $i = 2$: $5$; dolu.
- $i = 3$: $6$; dolu.
- $i = 4$: $(3+4) \bmod 7 = 7 \bmod 7 = 0$; 0. göz boş, 17 başa yerleşir.

Son $\bmod m$ alınmasaydı $i = 4$ için $3 + 4 = 7$ bulunurdu; 7. göz yoktur. Dış mod, tablonun sonuna gelindiğinde başa dönmeyi sağlar.

> **Hocanın vurgusu:** Sınavlarda en son mod işleminin alınmadığı sık görülüyor; mod alınmazsa başa dönülemez.

Doğrusal yoklamada yapılan şey özetle şudur: elemanın bulunması gereken adresten itibaren gözlere teker teker bakılır ve ilk boş göze yerleştirilir; alt taraf dolarsa başa dönülür. Ör. aynı tabloda 4 gelseydi, 4, 5, 6 ve 0, 1 doluysa 2. göze yerleşmesi gerekirdi.

## 7. Ekleme, Arama ve Silme

Açık adreslemede üç işlem vardır: ekleme (insert), arama (search) ve silme (delete). Başlangıçta tablonun bütün gözleri NULL'dur. Ekrandaki örnekte $m = 7$ ve zamanla 3. göze 3, 4. göze 4, 5. göze 5, 6. göze 10 yerleşmiştir (ekrandan, 00:45:00).

### 7.1 Ekleme

$key = 12$ gelir; $12 \bmod 7 = 5$:

- $i = 0 \to 5$: dolu.
- $i = 1 \to 6$: dolu.
- $i = 2 \to 0$: boş; 12, 0. göze yazılır.

Eklemede dikkat edilecek nokta, alt taraf dolduğunda başa dönüp aramaya devam etmektir.

### 7.2 Arama

12 aranırken de aynı yol izlenir: önce 5. göze, sonra 6. göze bakılır, başa dönülür ve 0. gözde bulunur.

Peki aranan eleman tabloda yoksa arama ne zaman durur? Bir öğrenci başlangıç gözüne geri dönülünce durulacağını önerdi. Hoca buna gerek olmadığını bir örnekle gösterdi: $key = 13$, $13 \bmod 7 = 6$ (ekrandan, 00:50:00). 6. göz dolu ve 13 değil (10); başa dönülür, 0. göz dolu ve 13 değil (12); 1. göz NULL. 13 tabloda olsaydı 6. gözde ya da oradan sonraki ilk gözlerden birinde olmalıydı; arada boş bir göz varsa 13 hiç buraya yerleşmemiş demektir. Ekrandaki kural:

> **SEARCH:** Bulana kadar veya NULL görene kadar ara!

### 7.3 Silme

Şimdi 5 silinmek istensin (delete(5)). 12 aslında 5. göze ait olduğu hâlde 5 dolu olduğu için 0. göze kadar taşınmıştı. Bir öğrenci sonraki elemanların kaydırılması gerektiğini önerdi. Hoca kaydırmanın yepyeni ve pahalı bir işlem olduğunu açıkladı: arkadaki her elemanın gerçek adresinin kontrol edilmesi gerekir. Ör. 6. gözde 6 olsaydı onun yeri orasıdır, kaydırılmamalıdır; ama 10 olsaydı ($10 \bmod 7 = 3$) yukarı kaydırılması gerekirdi. Binlerce elemanda kimin kaydırılıp kimin kaydırılmayacağını tek tek bulmak ciddi bir yüktür.

Bunun yerine genellikle ek bir bayrak (flag) kullanılır: silinen göze "silindi" (deleted) işareti konur (ekrandan, 00:50:00). Bunun iki faydası vardır:

- Arama sırasında bu göze gelindiğinde durulmaz; "burada silinmiş bir eleman var, aradığım daha aşağıda olabilir" denilerek devam edilir. 12 aranırken 5. gözde durulmaz.
- Ekleme sırasında silinen gözün yerine yeni bir eleman yazılabilir.

> **Ek bilgi (derste anlatılmadı):** Silindi bayrağı taşıyan gözler zamanla çoğalırsa aramalar yine uzayabilir. Bu tür durumlarda tablonun bütün geçerli elemanları yeni bir tabloya yeniden yerleştirilir (rehashing).

## 8. Kümelenme Problemi ve Çift Hashing

### 8.1 Kümelenme (clustering)

Doğrusal yoklamada dolu göz görülünce hep bir alta inildiği için art arda dolu bölgeler (öbekler) oluşur. Ekrandaki örnekte $m = 7$ iken 3 kendi gözüne, 10 bir alta, 4 kendi gözü dolu olduğu için 5. göze, 5 de kendi gözü dolu olduğu için 6. göze yerleşir (ekrandan, 01:15:00). Böylece kendi yerine yerleşmek isteyen elemanlar da başka gözden taşmış elemanlar yüzünden yerini dolu bulur ve öbek büyür. Buna kümelenme problemi (clustering problem) denir.

### 8.2 Çift hashing (double hashing)

Öbeklenmeyi önlemek için bir sonraki göze değil, $k$ adım sonraki göze bakılır. Adım büyüklüğünü (step size) ikinci bir hash fonksiyonu belirler (ekrandan, 01:15:00):

$$hash(key, i) = [hash_1(key) + i \cdot hash_2(key)] \bmod m$$

Derste $m = 13$ ve

$$hash(key, i) = [key \bmod 13 + i \cdot (key \bmod 11)] \bmod 13$$

alındı. Hocaya göre 11, 13'ten küçük, rastgele seçilmiş bir asal sayıdır ve adım büyüklüğünü belirler.

Tabloda 1., 4. ve 7. gözler doludur; $key = 14$ eklenir:

- $hash_1 = 14 \bmod 13 = 1$ (başlangıç gözü), $hash_2 = 14 \bmod 11 = 3$ (adım).
- $i = 0$: $1$; dolu.
- $i = 1$: $1 + 3\cdot 1 = 4$; dolu.
- $i = 2$: $1 + 3\cdot 2 = 7$; dolu.
- $i = 3$: $1 + 3\cdot 3 = 10$; boş, 14 buraya yerleşir.

Eleman 1'den 4'e, 4'ten 7'ye, 7'den 10'a "zıplayarak" ilerledi. Bu durumda sonradan 5 gelirse doğrudan 5. göze yerleşebilir, çünkü 4. göze sığmayan eleman 5. gözü işgal etmemiştir. Çift hashing'in avantajı art arda öbekleşmeyi önlemesidir.

**Soru:** 10. göz de dolu olsaydı ne olurdu?
**Cevap:** Hoca dış $\bmod m$'yi ara satırlarda yazmayı unuttuğunu kabul etti. $i = 4$ için $(1 + 3\cdot 4) \bmod 13 = 13 \bmod 13 = 0$ olur ve eleman 0. göze yerleşirdi.

> **Ek bilgi (derste anlatılmadı):** $hash_2(key) = key \bmod 11$ bazı anahtarlar için 0 verir (ör. 22); adım 0 olunca hep aynı göze bakılır. Bu yüzden ikinci fonksiyon çoğu kaynakta sıfırdan farklı değer üretecek biçimde seçilir, ör. $1 + (key \bmod 11)$; ayrıca adımın $m$ ile aralarında asal olması bütün gözlerin denenmesini sağlar ($m$ asal seçilirse bu kendiliğinden sağlanır).

## 9. Tablo Uzunluğu ve Doluluk Oranı

$N$ eleman sayısı iken açık adreslemede tablo uzunluğu yaklaşık iki katı alınır (ekrandan, 01:20:00):

$$m \approx 2 \cdot N$$

Tablo uzunluğu teoride istenildiği kadar büyük, $N$'nin on, yüz, bin katı alınabilir. Ama hem zamanı hem yeri iyi kullanmak gerekir. $m$ olabildiğince $N$'den büyük alınmalıdır ki az çakışma olsun; ama çok büyük alınırsa gereksiz yere boş yer kalır. Makul büyüklük yaklaşık $2N$'dir.

Tablonun ne kadar dolu olduğu doluluk oranı (load factor) ile ölçülür:

$$\alpha = \frac{N}{m}$$

$m = 2N$ alınırsa $\alpha = 1/2$ olur, yani tablonun yarısı doludur. Hoca, tablo uzunluğunun analizinin nasıl yapıldığını sonraki derste anlatacağını söyledi.

## 10. Ekleme Algoritması: Eleman Varsa Uyar, Yoksa Ekle

Hoca derste birlikte bir algoritma tasarladı: hash tablosuna yeni bir eleman eklenmek isteniyor; eleman tabloda daha önce varsa kullanıcıya "mevcut" uyarısı verilecek, yoksa tabloya eklenecek. Kolaylık için doğrusal yoklama kullanıldı.

Girdi: önceden belli ölçüde doldurulmuş $m$ uzunluklu `HTable[m]` ve eklenecek `key`. Ekrandaki örnek tabloda $m = 7$ ve 1. gözde 1, 2. gözde 2, 6. gözde 6 vardır; ör. 8 gelirse $8 \bmod 7 = 1$, 1. göz dolu olduğu için 2. göze, o da doluysa 3. göze bakılır.

Ekrandaki akış şeması metne dökülünce (ekrandan, 01:30:00):

```text
Girdi: m, HTable[m], key
adr = key % m
i = 0
while (i < m) && (hash[adr] != NULL) && (hash[adr] != key):
    i++
    adr = (adr + 1) % m
if i == m:
    "tablo dolu"
else if hash[adr] == NULL:
    hash[adr] = key
else:
    "daha önce eklenmiş"
```

Döngü koşulunun parçaları:

- `i < m`: tablo dolu mu? Bütün gözlere bakıldıysa durulur.
- `hash[adr] != NULL`: `adr` indisinde bir eleman var.
- `hash[adr] != key`: o gözdeki eleman yerleştirmek istediğimiz elemandan farklı.

İkisi birden sağlanıyorsa ne boş yer bulunmuştur ne de aranan eleman; aramaya devam edilir. Adres bir kez hesaplandığı için sonraki göze `adr = (adr + 1) % m` ile geçilir.

Döngüden çıkış nedenleri:

- `i == m`: tablo doludur. Bu istenen bir durum değildir.
- `hash[adr] == NULL`: eleman tabloda yoktur ve boş yer bulunmuştur; anahtar oraya yazılır.
- Aksi hâlde gözde aynı anahtar vardır; "daha önce eklenmiş" uyarısı verilir.

Hoca bunu bir e-posta servisinde kullanıcı adı alma örneğine benzetti: seçilen ad zaten varsa sistem "bu ad mevcut" uyarısı verir, yoksa kullanıcıyı o adla kaydeder.

`i < m` kontrolü üzerine hoca şunu ekledi: $m \approx 2N$ seçildiği için tabloda her zaman boş yer olmalıdır, bu yüzden bazı kaynaklarda bu kontrol yapılmaz. Ama kontrol dışında biri tabloyu sürekli doldurmuş olabilir; ciddi sistemlerde (hocanın deyişiyle "uzaya füze atılan" türden tasarımlarda) bu kontrol mutlaka konmalı ve hata mesajı verilmelidir.

**Soru:** Döngüden sonra neden çıktığımızı kontrol etmek yerine içeride `break` ile çıkamaz mıyız?
**Cevap:** Hoca `break`'e karşı çıkılmasının yalnız bir okulun değil, genel olarak algoritma dünyasının tutumu olduğunu söyledi. Ne zaman çıkılacağı biliniyorsa bu, döngü koşuluna yazılmalıdır. Amaç anlaşılır tasarım ve kod yazmaktır: koşula bakan kişi döngünün ne zaman biteceğini hemen görür, oysa ortalarda `break` varsa onları bulması gerekir. İkinci neden, `break`'in alt seviye koda dönüşümü zorlaştırmasıdır. Eskiden `goto`'ya da aynı nedenle karşı çıkılırdı: beklenmedik bir durum yoktur, çıkış şartı bilindiği için koşula yazılmalıdır.

## 11. Ayrı Zincirleme

Açık adreslemede yer yoksa boş yer aranıp eleman oraya yazılıyordu. İkinci yaklaşım ekranda "Closed Hashing (Separate Chaining)" başlığıyla verildi (ekrandan, 01:35:00): yeni adres aramak yerine, aynı adrese düşen elemanlar bağlı liste olarak saklanır.

> **Ders sonrası not:** Kaynakların çoğunda ayrı zincirleme "open hashing", açık adresleme ise "closed hashing" diye adlandırılır; derste ayrı zincirleme için "closed hashing" adı kullanıldı. Terim kaynaktan kaynağa değişebildiği için yöntemin adına değil işleyişine dikkat etmek daha güvenlidir.

Örnek, $M = 7$:

- $key = 8$: $8 \bmod 7 = 1$; 1. gözden başlayan listeye 8 eklenir.
- $key = 1$: $1 \bmod 7 = 1$; aynı göz.
- $key = 15$: $15 \bmod 7 = 1$; aynı göz.

Hoca önce elemanları listenin sonuna ekleyerek `8 → 1 → 15 → NULL` çizdi. Sonra doğrusunun yeni elemanı listenin **başına** eklemek olduğunu söyleyerek çizimi düzeltti: listenin sonunu bulmaya boşuna zaman harcamaya gerek yoktur. 8 geldiğinde liste `8 → NULL`; 1 gelince 1 başa geçer ve 8'i gösterir; 15 gelince 15 başa geçer ve 1'i gösterir (ekrandan, 01:40:00):

```text
göz 1 -> 15 -> 1 -> 8 -> NULL
```

Ekranda yazılan veri yapısı (ekrandan, 01:40:00):

```c
struct node {
    int key;
    struct node *next;
};

struct hash {
    struct node *head;
    int count;
};
```

Her düğümde anahtar ve listede bir sonraki elemanın adresi tutulur. Tablonun her gözü için listenin başını gösteren işaretçi, istenirse de o gözde kaç eleman olduğu (`count`) saklanabilir.

Ders sonunda hoca bu yapıyla, gelen eleman tabloda yoksa ekleyen basit bir algoritma tasarlamayı düşünme çalışması olarak bıraktı (bkz. Örnek Sorular).

## Örnek Sorular

**Soru 1** (derste sözlü, 00:09:15): Sırasız bir dizide bir eleman aramanın en kötü durum karmaşıklığı nedir? Dizi sıralı ve ikili arama kullanılıyorsa ne olur?

> **Çözüm:** Sırasız dizide $N$; sıralı dizide ikili aramayla $\log_2 N$ (8 eleman için üç adım: 8, 4, 2, 1).

**Soru 2** (derste sözlü, 00:10:41): Bir ikili arama ağacında aramanın en kötü durum karmaşıklığı nedir?

> **Çözüm:** Ağaç dengeliyse $\log N$; denge bozulmuşsa (zincir biçimindeyse) $N$. En kötü durum $N$'dir.

**Soru 3** (ekrandan, 00:15:00): Sıralı `3 5 7 9 10 12 19` dizisine 8 eklemenin karmaşıklığı nedir?

> **Çözüm:** Yeri ikili aramayla $\log N$'de bulunur, ama 9, 10, 12, 19 birer ileri kaydırılmalıdır. En kötü durumda kaydırma $N$ olduğundan ekleme $N$'dir.

**Soru 4** (derste sözlü, 00:21:34): $m = 11$ ve $h(key) = key \bmod 11$ ile 17, 11, 15, 4 sırayla yerleştirilirse ne olur?

> **Çözüm:** $17 \to 6$, $11 \to 0$, $15 \to 4$, $4 \to 4$. Son eleman 15 ile çakışır.

**Soru 5** (ekrandan, 00:25:00): Çarpma yöntemiyle $m = 10000$, $A = (\sqrt5 - 1)/2$ için $key = 123456$ hangi göze yerleşir?

> **Çözüm:** $123456 \cdot A \approx 76300.0041151$; kesir kısmı $0.0041151$; $10000 \cdot 0.0041151 = 41.151$; sonuç 41. göz.

**Soru 6** (ekrandan, 00:40:00): $m = 7$, doğrusal yoklama, 3, 4, 5, 6. gözler dolu. $key = 17$ nereye yerleşir?

> **Çözüm:** $17 \bmod 7 = 3$; $i = 0..3$ için 3, 4, 5, 6 dolu; $i = 4$ için $(3+4) \bmod 7 = 0$. 17, 0. göze yerleşir.

**Soru 7** (ekrandan, 00:45:00 ve 00:50:00): $m = 7$, doğrusal yoklama, 3. gözde 3, 4. gözde 4, 5. gözde 5, 6. gözde 10 var. (a) 12'yi ekleyin. (b) 13'ü arayın; arama ne zaman durur? (c) 5 silinirse 12'nin aranması nasıl bozulmadan sürer?

> **Çözüm:** (a) $12 \bmod 7 = 5$; 5 ve 6 dolu, $i = 2$ için 0. göz boş; 12 buraya yazılır. (b) $13 \bmod 7 = 6$; 6. göz 10, 0. göz 12, 1. göz NULL; arama NULL'da durur, 13 yoktur. (c) Eleman kaydırılmaz, 5. göze "silindi" bayrağı konur; 12 aranırken bayraklı gözde durulmaz, 6 ve 0. gözlere geçilir.

**Soru 8** (ekrandan, 01:15:00): $m = 13$, $hash(key, i) = [key \bmod 13 + i \cdot (key \bmod 11)] \bmod 13$; 1, 4, 7. gözler dolu. $key = 14$ nereye yerleşir? 10. göz de dolu olsaydı?

> **Çözüm:** Başlangıç 1, adım 3; 1, 4, 7 dolu; $i = 3$ için 10. göz. 10 da dolu olsaydı $i = 4$ için $(1 + 12) \bmod 13 = 0$.

**Soru 9** (ekrandan, 01:25:00 ve 01:30:00): Doğrusal yoklama kullanan bir hash tablosuna yeni eleman eklenmek isteniyor. Eleman tabloda daha önce varsa kullanıcıya "mevcut" uyarısı veren, yoksa tabloya ekleyen algoritmayı tasarlayın.

> **Çözüm:** Bölüm 10'daki akış şeması: `adr = key % m`, `i = 0`; `(i < m) && (hash[adr] != NULL) && (hash[adr] != key)` olduğu sürece `i++`, `adr = (adr+1) % m`. Çıkışta `i == m` ise "tablo dolu", `hash[adr] == NULL` ise `hash[adr] = key`, değilse "daha önce eklenmiş".

**Soru 10** (derste sözlü, 01:37:56): Yeni gelen bir elemanı, hash tablosunda yoksa ayrı zincirleme ile tabloya ekleyen basit bir algoritma tasarlayın.

> **Çözüm (derste verilmedi):** Derste tanımlanan `struct node` ve `struct hash` yapılarıyla bir taslak (parça kod, derlenmedi):
>
> ```c
> void ekle(struct hash table[], int m, int key) {
>     int adr = key % m;
>     struct node *p = table[adr].head;
>     while (p != NULL && p->key != key)
>         p = p->next;
>     if (p != NULL) {
>         printf("daha önce eklenmiş\n");
>     } else {
>         struct node *yeni = malloc(sizeof(struct node));
>         yeni->key = key;
>         yeni->next = table[adr].head;   /* başa ekle */
>         table[adr].head = yeni;
>         table[adr].count++;
>     }
> }
> ```
>
> Önce ilgili gözün listesi baştan sona taranır (elemanın varlığını anlamak için bu tarama gerekir); yoksa yeni düğüm derste söylendiği gibi listenin başına eklenir.

## Dersin Toparlaması

Bu derste aramanın, eklemenin ve silmenin sıralı arama, ikili arama ve ikili arama ağacında hangi maliyetlere sahip olduğu karşılaştırıldı ve hashing'in bu üç işlemi sabit zamanda yapabildiği için neden en çok kullanılan arama yöntemi olduğu gösterildi. Hash fonksiyonu için bölme ve çarpma yöntemleri, sayı olmayan anahtarlar için Horner yöntemi anlatıldı. Ardından çakışma problemine iki çözüm ailesi verildi. Açık adreslemede doğrusal yoklama ve onun kümelenme sorununu azaltan çift hashing işlendi; ekleme, arama (bulana ya da NULL görene kadar) ve bayrakla silme ayrıntılı örneklerle gösterildi. Ayrı zincirlemede ise aynı göze düşen elemanlar bağlı listenin başına eklenerek saklandı.

Tablo uzunluğu için $m \approx 2N$ kuralı ve doluluk oranı $\alpha = N/m$ tanıtıldı. Hoca, tablo uzunluğunun nasıl belirlendiğini ve analizin nasıl yapıldığını sonraki derste anlatacağını, ayrı zincirlemeyle ekleme algoritmasından devam edeceklerini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
