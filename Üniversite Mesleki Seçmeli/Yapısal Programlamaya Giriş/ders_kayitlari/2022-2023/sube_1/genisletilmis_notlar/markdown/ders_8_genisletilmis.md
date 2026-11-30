# Ders 8 Genişletilmiş Notu: Sıralı Dizileri Birleştirme, Frekans Dizisi ve Saymaya Dayalı Sıralama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İki sıralı diziyi birleştirme
- 2. Arama ve sıralılık kontrolünün karmaşıklığı
- 3. Dizideki değerleri sayma ve frekans dizisi
- 4. Frekans dizisiyle seçim problemleri
- 5. Saymaya dayalı doğrusal sıralama (Linear sort with counting)
- 6. Ne yaptığı bulunacak algoritma: değer aralığına dayalı sıralama
- Örnek Sorular
- Dersin Toparlaması

Ders Zoom üzerinden, beyaz tahta paylaşılarak yürütüldü. Önceki derslerde olduğu gibi bütün algoritmalar akış diyagramı olarak çizildi. `for` döngüsü, üst satırında "değişken ← başlangıç | adım", alt satırında bitiş değeri yazan bir kutuyla gösterildi (örneğin "k ← 1 | 1 | m+n"). Karar kutuları T (true) ve F (false) dallarına ayrıldı, bağlantılar numaralı dairelerle gösterildi. Aşağıda akış diyagramları sırayla, metin olarak verilmiştir. Diziler 1'den başlayarak indislenir.

## 1. İki sıralı diziyi birleştirme

### 1.1 Problem

Elimizde iki dizi vardır. Uzunlukları farklı olabilir: A dizisi m, B dizisi n elemanlıdır. İkisi de küçükten büyüğe sıralıdır. Tahtadaki örnek (ekrandan, 00:35:00):

```text
A = [2, 6, 9, 10, 13, 15]     (m = 6)
B = [1, 3, 5, 7]              (n = 4)
```

İstenen, m + n uzunlukta yeni bir C dizisi oluşturmak ve bu dizinin de sıralı olmasını sağlamaktır.

### 1.2 Basit çözüm ve maliyeti

En basit çözüm, A ve B'yi oldukları gibi tek bir diziye kopyalamak (2, 6, 9, 10, 13, 15, 1, 3, 5, 7) ve sonra bu diziyi sıralamaktır. Kopyalama m + n işlem tutar. İyi bir sıralama algoritması kullanılırsa sıralama $(m+n)\log_2(m+n)$ tutar. Toplam maliyet (ekrandan, 00:35:00):

$$(m+n) + (m+n)\log_2(m+n)$$

Bu çözüm dizilerin zaten sıralı olduğu bilgisini hiç kullanmaz: diziler sırasız olsaydı da aynı sonucu aynı maliyetle verirdi. Hocanın sorusu, sıralılık bilgisiyle ikinci terimden kurtulmanın, yani her iki dizinin üstünden yalnız birer kez geçerek $m + n$ karmaşıklıkta birleştirmenin mümkün olup olmadığıdır.

> **Hocanın vurgusu:** Bu sorunun çözümü birçok yerde vardır. Çözüme bakıp anlamak da faydalıdır, ama hiçbir yere bakmadan önce kendi başınıza çözmeye çalışmaktan daha faydalı bir şey yoktur; daha kötü bir çözüm bulsanız bile. İleride size çözümü bilinen problemler sorulmayacak, çözümü olmayan şeyleri çözmeniz gerekecek.

### 1.3 Elle çözüm

Hoca, problemi bilgisayar olmadan elle nasıl çözeceğimizi düşünmeyi önerdi. Boş bir C dizisi açılır ve iki dizinin o anki ilk elemanları karşılaştırılır:

- 2 ile 1: 1 daha küçük, C'ye 1 yazılır. B'nin ilk elemanıyla iş bitti (tahtada üstü çizildi).
- 2 ile 3: 2 yazılır, A'nın ilk elemanıyla iş bitti.
- 6 ile 3: 3 yazılır.
- 6 ile 5: 5 yazılır.
- 6 ile 7: 6 yazılır; 9 ile 7: 7 yazılır. B dizisi bitti.
- B bittiği için A'nın kalan elemanları (9, 10, 13, 15) blok olarak kopyalanır; bunlardan küçük bir eleman artık gelemez.

Sonuç: C = [1, 2, 3, 5, 6, 7, 9, 10, 13, 15] (ekrandan, 00:35:00). Her adımda yalnız iki elemana bakıldı ve her eleman C'ye bir kez yerleştirildi. Bir eleman için diğer diziyi baştan taramak gibi ek bir iş yapılmadığı için karmaşıklık $m + n$'dir.

### 1.4 Algoritma

Elle çözümde "işim bitti" diye üstü çizilen elemanları takip etmek için iki indis gerekir: i, A'da sıradaki elemanı; j, B'de sıradaki elemanı gösterir. İkisi de 1'den başlar. Döngünün kaç kez döneceği bellidir (m + n), bu yüzden `for` kullanılır; indisi k, C'nin kaçıncı elemanının doldurulacağını gösterir. Tahtadaki akış diyagramı (ekrandan, 00:35:00):

```text
START
oku m, n
i ← 1 | 1 | n  : oku B[i]
j ← 1 | 1 | m  : oku A[j]
i = 1, j = 1
k ← 1 | 1 | m+n:
    A[i] > B[j] ?
        T: C[k] = B[j];  j = j + 1
        F: C[k] = A[i];  i = i + 1
STOP (ya da C yazdırılır)
```

A[i] > B[j] ise küçük olan B[j]'dir ve C'ye o yazılır; ardından B[j] ile işin bittiğini göstermek için j bir artırılır. Aksi durumda A[i] yazılır ve i artırılır. k döngüyle zaten arttığı için ayrıca artırılmaz.

**Soru:** A[i] ile B[j] eşit olursa ne olur? **Cevap:** Koşul yanlış olur ve önce A'daki eleman yazılır. Bir sonraki adımda A'nın indisi ilerlemiştir; B'deki eşit eleman o zaman yazılır. İki eleman da C'ye girer, sorun yoktur.

### 1.5 Dizinin sonuna gelinmesi ve gözcü değer

**Soru:** Örneğin B'nin son elemanı 7 alındıktan sonra j artırılınca ne olur? **Cevap:** j artık n + 1'i gösterir; B'nin n + 1. elemanı yoktur. Bir sonraki adımda A[i] ile B[n+1] karşılaştırılır ve bellekte o adreste ne varsa onunla karşılaşılır. Bu sonucu bozar; yani ilk sürüm henüz doğru değildir. Bir dizinin kalanını kopyalama adımı da bu sürümde yoktu.

Hocanın çözümü, B'nin n + 1. gözünün her zaman daha büyük çıkmasını sağlamaktır. Oraya çok büyük bir sayı (örneğin bir milyon) konursa, B bittikten sonra her karşılaştırmada A'nın elemanı küçük çıkar ve A'nın kalanı sırayla C'ye aktarılır. A da önce bitebilir; bu yüzden A'nın m + 1. gözüne de aynı değer konur (ekrandan, 00:35:00):

```text
A[m+1] = ∞
B[n+1] = ∞
```

Algoritmada "sonsuz" yazıldı, ama programda sonsuz diye bir değer yoktur; dizinin eleman tipi neyse, o tipin alabileceği en büyük değer yazılır. Bu ek, döngünün geri kalanını değiştirmeden iki sorunu da (dizi dışına çıkma ve kalanı kopyalama) çözer. Algoritma bu hâliyle $m + n$ karmaşıklıktadır.

> **Ek bilgi (derste anlatılmadı):** Dizinin sonuna konan bu tür değerlere "gözcü" (sentinel) denir. C'de `int` için en büyük değer `<limits.h>` içindeki `INT_MAX` sabitidir. Gözcünün yazılabilmesi için A ve B dizilerinin bir göz fazla yerle tanımlanması gerekir.

### 1.6 Bir öğrencinin önerisi: kalanı doğrudan kopyalamak

Bir öğrenci, küçük dizi bittikten sonra algoritmanın diğer dizinin sıralı elemanlarını hâlâ boşuna karşılaştırdığını söyledi; `while` ile dizi bitene kadar dönüp, biter bitmez kalan elemanları karşılaştırmadan aktarmayı önerdi.

Hoca bunun `if`'e girme sayısını azaltacağını, ama karmaşıklığı değiştirmeyeceğini söyledi: kalan elemanlar yine tek tek aktarılmak zorundadır. Ayrıca hangi dizinin önce biteceği uzunluklardan (m ile n'den hangisinin küçük olduğundan) anlaşılmaz; A'nın m. elemanı ile B'nin n. elemanı, yani en büyük elemanlar karşılaştırılmalıdır. Bu ek kontroller kodu daha zor okunur hâle getirir ve karmaşıklık açısından fazla fayda sağlamaz.

## 2. Arama ve sıralılık kontrolünün karmaşıklığı

Hoca yeni bir tahta açıp birkaç hızlı soru sordu.

**Soru:** Bir dizide bir elemanı aramanın karmaşıklığı nedir? **Cevap:** Dizi sırasızsa elemanın bütün elemanlarla karşılaştırılması gerekebilir; karmaşıklık eleman sayısıyla (N) ilişkilidir. Dizi sıralıysa ikili arama (binary search) kullanılabilir ve karmaşıklık $\log_2 N$ olur. Bu çok daha iyidir, ama dizinin sıralı olmasını gerektirir.

**Soru:** Bir dizinin sıralı olup olmadığı nasıl bulunur? **Cevap:** Örneğin küçükten büyüğe sıralılık için `A[i] < A[i+1]` koşulu sağlandığı sürece bir `while` döngüsüyle ilerlenir. Döngüden çıkıldığında nereden çıkıldığına bakılır: döngü dizinin sonuna gelmeden bittiyse, yani çıkıştaki indis eleman sayısından küçükse dizi sıralı değildir; sona kadar geldiyse sıralıdır.

**Soru:** Bunun karmaşıklığı nedir? **Cevap:** N. Döngüden erken de çıkılabilir, ama en kötü durumda bütün elemanlara bakılır; karmaşıklık sabit değil, N ile ilişkilidir.

## 3. Dizideki değerleri sayma ve frekans dizisi

### 3.1 Yalnız 1 ve 2 içeren dizi

N elemanlı bir dizide yalnız 1'ler ve 2'ler vardır. Soru: dizide kaç tane 1, kaç tane 2 vardır? Tahtadaki akış diyagramı (ekrandan, 00:45:00):

```text
START
oku N
i ← 1 | 1 | N : oku A[i]
bir = 0, iki = 0
i ← 1 | 1 | N :
    A[i] == 1 ?
        T: bir = bir + 1
        F: iki = iki + 1
yaz bir, iki
STOP
```

İçeride yalnız 1 ve 2 olduğu bilindiği için 1 olmayan eleman zaten 2'dir; tek bir soru yeterlidir.

### 3.2 1, 2 ve 3 içeren dizi

Dizide 3'ler de olursa yanlış dalına ikinci bir soru eklenir: `A[i] == 2` ise `iki = iki + 1`, değilse `uc = uc + 1` (ekrandan, 00:45:00). Hoca burada aslında üç sayaç tutmaya gerek olmadığını, aynı şekilde önceki örnekte de iki sayaca gerek olmadığını belirtti: dizide yalnız 1, 2 ve 3 olduğu kesin bilindiğine göre

$$\text{üçlerin sayısı} = N - \text{bir} - \text{iki}$$

olur.

### 3.3 1'den 9'a kadar değerler: if zincirinin sorunu

Dizide 1'den 9'a kadar değerler olursa her değer için bir soru sorulup ilgili sayaç artırılabilir: 3 mü, 4 mü, 5 mi, ..., 9 mu? Bu çalışır ve her eleman için ortalama değer sayısının yarısı kadar `if`'ten geçilir. Ancak algoritma çirkinleşir: değerler 1'den 100'e kadar olsaydı 100 tane `if` yazmak gerekirdi. Çözüm verir, ama ölçeklenebilir değildir.

Hoca şunu sordu: bu `if`'lerden tamamen kurtulmak mümkün mü? Değişken sayısında tasarruf yapılamaz: değerlerin sayıları arasında bilinen bir ilişki yoktur (örneğin ikilerin sayısı her zaman üçlerinkinden fazla değildir), birbirinden bağımsızdırlar ve her biri için bir yer tutmak gerekir. Dokuz sayaç dokuz ayrı değişken yerine bir B dizisinde tutulabilir: B'nin 1. elemanı birlerin, 2. elemanı ikilerin, k. elemanı k'lerin sayısını gösterir. Bu bellekten kazandırmaz, ama sayaçları derli toplu hâle getirir.

### 3.4 Frekans dizisi: if yerine tek satır

Ara sonrasında öğrencilerin çözümleri tartışıldı. Fikir şudur: A[i] 9 ise B'nin 9. elemanı, A[i] 3 ise B'nin 3. elemanı bir artırılmak istenir. Yani `if` zincirinde sayaca yazılan sabitin yerine doğrudan A[i] yazılabilir (ekrandan, 01:10:00):

```text
A[i] = 3  ⇒  B[3] artırılır
A[i] = 5  ⇒  B[5] artırılır
genel:      B[A[i]] = B[A[i]] + 1
```

Tahtadaki örnek: A = [3, 4, 2, 2] (ekrandan, 01:10:00).

- i = 1: A[1] = 3, B[A[1]] = B[3] artırılır.
- i = 2: A[2] = 4, B[A[2]] = B[4] artırılır.
- i = 3: A[3] = 2, B[2] artırılır.
- i = 4: A[4] = 2, B[2] yeniden artırılır.

Sonuçta B[2] = 2, B[3] = 1, B[4] = 1, diğer gözler 0'dır. Döngünün içinde artık hiçbir `if` yoktur.

Bir öğrenci dış döngünün içine 1'den 9'a kadar dönen bir döngü daha koyup her değer için diziyi taramayı önerdi; hoca bunun da aynı işi yapacağını, ama daha hızlı mı yavaş mı olduğunun düşünülmesi gerektiğini söyledi. Başka bir öğrenci, en büyük değerin bir fazlasıyla (örnekte 10) mod almayı önerdi; 1–9 arasındaki bir sayının 10'a göre modu kendisi olduğu için bu işlemin bir şey değiştirmediği ve gereksiz olduğu görüldü.

**Soru:** B dizisini başta sıfırlamak gerekir mi? **Cevap:** Evet; bu pratikte çok önemli bir sorudur. Sayaçlar sıfırdan artırılarak doldurulduğu için B'nin bütün elemanları başta sıfırlanmalıdır. Aksi hâlde bellekte o gözlerde ne varsa onun üzerine eklenir.

## 4. Frekans dizisiyle seçim problemleri

### 4.1 Tek oylu seçim

N parti (örnekte 10) ve V seçmen olsun; herkes bir partiye oy verir. Oylar V elemanlı bir A dizisinde tutulur: A[i], i. seçmenin oy verdiği partinin numarasıdır. Örneğin A[i] = 8 ise i. seçmen 8 numaralı partiye oy vermiştir (ekrandan, 01:35:00). Soru: seçimi hangi parti kazandı, yani en çok oyu hangi parti aldı?

Bir önceki frekans dizisi algoritması hiç değiştirilmeden kullanılır. A'dan B üretilir; B'nin her gözü bir partinin aldığı oy sayısıdır (örneğin 342, 23, 665 oy). Ardından B'nin en büyük elemanı bulunur; en büyük elemanın indisi kazanan partidir.

### 4.2 Üç oylu seçim

Seçim sistemi değişir: her seçmen en sevdiği üç partiye oy verir. Oylar artık iki boyutlu bir dizide, "nam-ı değer" bir matriste tutulur: 3 satır ve V sütun; j. sütun j. seçmenin verdiği üç oyu tutar (ekrandan, 01:35:00). Matrisin bir gözüne $A[i][j]$ ile erişilir: i. satırın j. gözü; birinci indis satır, ikinci indis sütundur.

Tahtadaki akış diyagramı (ekrandan, 01:35:00):

```text
START
oku V, N
i ← 1 | 1 | V :
    j ← 1 | 1 | 3 : oku A[j][i]
i ← 1 | 1 | N : B[i] = 0
i ← 1 | 1 | 3 :
    j ← 1 | 1 | V :
        B[A[i][j]] = B[A[i][j]] + 1
max = B[1];  maxi = 1
i ← 2 | 1 | N :
    max < B[i] ?
        T: max = B[i];  maxi = i
yaz maxi
STOP
```

Burada iki döngü gerekir: biri 3'e (her kişinin oy verdiği parti sayısı), diğeri seçmen sayısına kadar. Bir öğrencinin belirttiği gibi tek döngüyle de yapılabilir, ama ölçeklenebilir olmaz. $A[i][j]$ bir parti numarasıdır; bu yüzden B'nin $A[i][j]$. gözü artırılır. En büyük bulma, ilk elemanı başta en büyük kabul edip 2'den N'e kadar karşılaştırarak yapılır.

**Soru:** Sonunda ne yazdırılmalı? **Cevap:** `max` değil. `max` en çok oy alan partinin aldığı oy sayısıdır. Kazanan partiyi en büyük elemanın kaçıncı eleman olduğu, yani `maxi` gösterir. Döngü indisi i'yi yazdırmak da doğru olmaz, döngü bittiğinde i yalnız son değerini taşır.

> **Hocanın vurgusu:** Bir dizinin maksimum elemanı ile o maksimum elemanın dizinin kaçıncı elemanı olduğu iki ayrı şeydir; bunları karıştırmayın.

### 4.3 Puanlı seçim

Yeni sistemde her seçmen her partiye 1 ile 10 arasında bir puan verir; en fazla puanı alan parti kazanır.

Bir öğrencinin çözümünde $A[i][j]$ parti numarası gibi kullanılmıştı; hoca bunun olmayacağını, çünkü artık $A[i][j]$'nin bir parti numarası değil, bir puan olduğunu söyledi. $A[i][j]$'nin anlamı matrisin nasıl tutulduğuna bağlıdır: satırlarda seçmenler varsa i. kişinin j. partiye verdiği puandır; satırlarda partiler varsa i. partiye j. kişinin verdiği puandır.

Üç boyutlu dizi önerisine hoca gerek olmadığını söyledi: herkes her partiye puan verdiği için hangi partiye puan verildiğini ayrıca tutmaya gerek yoktur; puanın matristeki yeri bunu zaten gösterir. Bir seçmenin verdiği yalnız en yüksek puanı kaydetmek de doğru olmaz, çünkü bu, bütün puanları kullanan çözümle aynı sonucu vermeyebilir. Sütun toplamlarını bir diziye koyup en büyüğünü bulmak doğru bir fikirdir; bu toplam dizisi zaten B dizisidir.

Mevcut algoritmada yapılan değişiklikler (tahtada yeşille gösterildi):

- Okuma döngüsündeki 3 yerine parti sayısı N gelir. Matriste satırlar partiler, sütunlar seçmenlerdir. Hoca önce 10 yazdı; bir öğrencinin uyarısıyla genel çözüm için N bırakıldı.
- B'nin sıfırlanması aynen kalır.
- Sayma döngüsünde 3 yerine N gelir: i = 1..N (partiler), j = 1..V (seçmenler).
- Artırma satırı değişir. Satır indisi i partiyi gösterdiği için artırılacak göz B[i]'dir; artış miktarı ise verilen puan, $A[i][j]$'dir:

```text
B[i] = B[i] + A[i][j]
```

- En büyük elemanın indisini bulma kısmı hiç değişmez.

<!-- BELİRSİZ: Puanlı seçimin son hâlini gösteren bir kare yok; değişiklikler altyazıdaki anlatımdan aktarıldı. -->

Bu döngü matrisi satır satır tarar: i = 1 iken birinci satırın bütün gözleri, sonra ikinci satır vb. Hoca, döngülerin yerleri değiştirilerek taramanın sütun sütun da yapılabileceğini söyledi.

> **Hocanın vurgusu:** Derslerde hep algoritma üzerinden gidiyoruz. Ama bu algoritmaların C kodunu da mutlaka yazıp çalıştırın; tasarladığınız şeyin umduğunuz gibi çalışıp çalışmadığını, nerede hata yapmış olabileceğimizi görmeniz çok fayda sağlar.

## 5. Saymaya dayalı doğrusal sıralama (Linear sort with counting)

### 5.1 Temel fikir

Saymaya dayalı basit bir sıralama algoritmasıdır. Küçükten büyüğe sıraladığımız varsayılır. Temel fikir (ekrandan, 01:50:00):

> Benden küçük k eleman varsa, benim yerim k + 1'dir.

Hoca önce "benden büyük" dedi, sonra "benden küçük" diye düzeltti.

### 5.2 Örnek

A = [3, 2, 4, 5, 1] (ekrandan, 02:00:00). Her elemandan küçük kaç eleman olduğu sayılır ve C dizisine yazılır ("küçük sayısı"):

| i | A[i] | Küçük elemanlar | C[i] | Yer = C[i] + 1 |
|---|------|-----------------|------|----------------|
| 1 | 3 | 2, 1 | 2 | 3 |
| 2 | 2 | 1 | 1 | 2 |
| 3 | 4 | 3, 2, 1 | 3 | 4 |
| 4 | 5 | 3, 2, 4, 1 | 4 | 5 |
| 5 | 1 | yok | 0 | 1 |

Önce A'dan C elde edilir, sonra C kullanılarak sıralı B dizisi oluşturulur. Bir öğrencinin bulduğu yerleştirme kuralı (ekrandan, 02:00:00):

$$B[C[i]+1] = A[i]$$

i = 1 için A[1] = 3, C[1] = 2, yani B[3] = 3. i = 2 için A[2] = 2, C[2] = 1, yani B[2] = 2. Sonuç B = [1, 2, 3, 4, 5]. Bubble sort ya da insertion sort gibi algoritmalardaki tekrar tekrar yer değiştirme burada yoktur; yalnız sayarak her elemanın yeri bulunur.

### 5.3 Algoritma

Tahtadaki akış diyagramı (ekrandan, 02:00:00):

```text
START
oku N
i ← 1 | 1 | N : oku A[i]
i ← 1 | 1 | N : C[i] = 0
i ← 1 | 1 | N :
    j ← 1 | 1 | N :
        A[i] > A[j] ?
            T: C[i] = C[i] + 1
i ← 1 | 1 | N :
    B[C[i]+1] = A[i]
STOP
```

C artırılarak oluşturulduğu için önce sıfırlanır. Her A[i] için dizinin bütün elemanları taranır: 3 önce 3 ile, sonra 2, 4, 5 ve 1 ile karşılaştırılır; A[j] daha küçükse C[i] bir artırılır. Bu iş bitince C[i], A dizisinde A[i]'den küçük kaç eleman olduğunu söyler. Örneğin C[1] = 2, A'da 3'ten küçük iki değer olduğunu; C[3] = 3, 4'ten küçük üç değer olduğunu gösterir.

> **Ders sonrası not:** Hoca karar kutusunu bir an `A[i] < A[j]` biçimine çevirdi; bir öğrenci bunun büyükleri saydığını fark etti. Kendisinden küçükleri saymak için koşul `A[i] > A[j]` olmalıdır, hoca da bunu doğruladı.

### 5.4 Yerleştirmeyi iç döngünün sonuna taşımak

**Soru:** Yerleştirme ikinci bir dış döngü kullanmadan, iç döngü bittiği noktada yapılabilir mi? **Cevap:** Evet. İç döngü bittiğinde A[i] dizinin bütün elemanlarıyla karşılaştırılmıştır; ondan küçük kaç eleman olduğu artık bilinir. O noktada `B[C[i]+1] = A[i]` yazılabilir.

Bu durumda C'nin dizi olması da şart değildir: tek bir c değişkeni her dış adımın başında sıfırlanır, iç döngüde `c = c + 1` yapılır ve yerleştirmede `B[c+1] = A[i]` kullanılır. Böylece bir diziden kurtulunur.

### 5.5 Tekrarlayan elemanlar

**Soru (bir öğrenci):** Dizide tekrarlayan sayı olursa sorun olur mu? **Cevap:** Olur. İki eşit elemanın küçük sayısı aynıdır, bu yüzden ikisi de B'nin aynı gözüne yazılır. B'de bir eleman eksik kalır, dizi yalnız farklı (unique) elemanları içerir; A ile B'nin eleman sayıları eşit olmayabilir. Bunun sorun olup olmaması uygulamaya bağlıdır: tekrar olabiliyorsa bu yöntemi bu hâliyle kullanmak makul değildir. Nasıl düzeltileceği derste çözülmedi, ders sonrasına düşünme sorusu olarak bırakıldı.

### 5.6 Karşılaştırma sayısını yarıya indirmek

Her eleman bütün diğer elemanlarla karşılaştırıldığı için karşılaştırma sayısı $N^2$'dir. Hoca iç döngüyü 1'den değil i'den başlatmayı önerdi.

**Soru:** Bu durumda önceki elemanlar görülmez mi? **Cevap (bir öğrenci):** Görülmez; örneğin 2, kendisinden önceki elemanlarla karşılaştırılmaz. Bunu düzeltmek için karşılaştırmanın iki tarafı da güncellenir (ekrandan, 02:05:00):

```text
i ← 1 | 1 | N :
    j ← i | 1 | N :
        A[i] > A[j] ?
            T: C[i] = C[i] + 1
            F: C[j] = C[j] + 1
```

Böylece her çift bir kez karşılaştırılır ve sonuca göre ya C[i] ya C[j] artırılır; her eleman bir şekilde diğerleriyle "etkileşime girer".

> **Ders sonrası not:** Tahtada iç döngü `j ← i` ile başlıyor ve yanlış dalı doğrudan `C[j] = C[j] + 1` yapıyor. j = i adımında `A[i] > A[i]` yanlış olduğu için C[i] bir fazla sayılır. Hocanın sözlü anlatımındaki gibi ("bulunduğu yerden bir sonrakine gitsin") iç döngü `j ← i + 1` ile başlamalıdır. Elemanlar farklıysa bu hâliyle A = [3, 2, 4, 5, 1] için yine C = [2, 1, 3, 4, 0] ve B = [1, 2, 3, 4, 5] elde edilir (C ile denendi).

**Soru:** Bu ne kadar hızlandırdı? **Cevap:** $N^2$'den yaklaşık $N^2/2$'ye indi; yani iki kat. İki katlık hızlanma N'e bağlı değildir, yalnız sabit bir çarpandır.

> **Hocanın vurgusu:** N'den $\log_2 N$'e düşmek oldukça iyi bir hızlandırmadır, ama N'den N/2'ye düşmek o kadar iyi değildir.

## 6. Ne yaptığı bulunacak algoritma: değer aralığına dayalı sıralama

### 6.1 Algoritma

Dersin son konusunda hoca, ne yaptığını söylemeden bir akış diyagramı çizdi ve öğrencilerden algoritmanın ne yaptığını bulmalarını istedi (ekrandan, 02:15:00):

```text
START
T = 10
oku N
i ← 1 | 1 | N : oku A[i]
i ← 1 | 1 | T : K[i] = 0
i ← 1 | 1 | N : K[A[i]] = 1
j = 1
i ← 1 | 1 | T :
    K[i] ≠ 0 ?
        T: B[j] = i;  j = j + 1
STOP
```

Verilen örnek: A = [3, 9, 2, 6, 5], T = 10 (ekrandan, 02:15:00). Hoca önce T = 100 dedi, sonra bu dizi için 10'un yeterli olduğunu söyledi. Bir öğrencinin sorusu üzerine son kutudaki değişkenin T değil j olduğu düzeltildi.

### 6.2 Çalıştırma

- K[1..10] sıfırlanır.
- A'nın elemanları işaretlenir: K[3] = K[9] = K[2] = K[6] = K[5] = 1.
- K baştan sona taranır; değeri 0 olmayan gözlerin indisleri sırayla B'ye yazılır: B = [2, 3, 5, 6, 9].

Öğrencilerin cevabı doğruydu: algoritma A'nın sıralı hâlini üretir, yani bir sıralama algoritmasıdır. Sonuç C ile de doğrulandı.

### 6.3 T ne olmalı ve karmaşıklık

**Soru:** Algoritmanın doğru çalışması için T ne olmalı? **Cevap:** N değil; dizideki en büyük sayının değeri. Bu örnekte en büyük değer 9 olduğu için T = 9 yeterlidir.

**Soru:** Karmaşıklık nedir? **Cevap:** İç içe döngü yoktur. Döngüler N ve T kez döner, karmaşıklık $N \cdot \max(A)$ değil, $N + \max(A)$ mertebesindedir.

**Soru:** İç içe olmayan döngülerde diziyi üç dört kez dolaşırsak karmaşıklık ne olur? **Cevap:** 2N, 3N, 5N gibi, kaç kez dolaşıldıysa; çarpım ortaya çıkmaz.

### 6.4 T ≈ N ise: doğrusal zamanda sıralama

A = [5, 3, 4, 2, 1] olursa T = N = 5'tir ve karmaşıklık $O(N)$ olur (ekrandan, 02:20:00). Tahtada karşılaştırma için yazılanlar:

| Algoritma | Karmaşıklık |
|-----------|-------------|
| Bubble sort | $N^2$ |
| Quicksort | $N\log_2 N$ |
| Bu algoritma (T = N) | $N$ |

N karmaşıklıkta sıralama çok iyidir, ama T = N (ya da T, N'e yakın) şartına bağlıdır.

### 6.5 Algoritmanın sorunları

- **T, N'den çok büyükse:** Örneğin dizinin birinci elemanı 5 değil 5 milyon olsaydı karmaşıklık 5'ten 5 milyona çıkardı. Ayrıca K dizisi 5 milyon elemanlı olmak zorundadır. Quicksort N elemanlı diziyle işini görürken bu algoritma, büyüklüğü dizinin içeriğine bağlı fazladan bir yer ister.
- **Öngörülemezlik:** Dizinin içeriği hakkında bilgi yoksa (kullanıcıdan ne geleceği bilinmiyorsa) program küçük bir bellekte çalışırken bir kullanıcının verdiği dizi yüzünden belleğin bir anda patladığı görülebilir. İçeriğe dair varsayımların her zaman tuttuğu biliniyorsa kullanmak güvenlidir, aksi hâlde güvenli ve kararlı bir yol değildir.
- **Tekrarlayan elemanlar:** K[A[i]] yalnız 1 yapıldığı için aynı değer birden fazla geçse de B'ye bir kez yazılır.
- **Negatif sayılar:** Negatif değer indis olamaz. Hoca bunun algoritmayı çok değiştirmeden çözülebileceğini söyledi.
- **İçeriğe bağlı karmaşıklık:** Quicksort ya da bubble sort'un karmaşıklığı yalnız eleman sayısına bağlıdır, dizinin içeriğinden bağımsızdır. Bu algoritmanın karmaşıklığı ise dizideki değerlere bağlıdır.

> **Ek bilgi (derste anlatılmadı):** Bu algoritma literatürde "counting sort" (sayma sıralaması) adıyla bilinen yöntemin basit bir hâlidir. K[A[i]] = 1 yerine K[A[i]] = K[A[i]] + 1 yazılıp tarama sırasında her i değeri K[i] kez B'ye yazılırsa tekrarlayan elemanlar da korunur. Negatif sayılar için bütün değerlere en küçük değerin mutlak değeri eklenerek kaydırma yapılabilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:10:22; ekrandan, 00:35:00): m elemanlı sıralı A ve n elemanlı sıralı B dizilerini, yine sıralı ve m + n elemanlı bir C dizisinde $m + n$ karmaşıklıkta birleştiren algoritmayı tasarlayın. A = [2, 6, 9, 10, 13, 15], B = [1, 3, 5, 7].

> **Çözüm:** İki indis (i, j) 1'den başlar, k = 1..m+n döngüsünde `A[i] > B[j]` ise `C[k] = B[j], j = j + 1`, değilse `C[k] = A[i], i = i + 1`. Dizi dışına çıkmamak için $A[m+1]$ ve $B[n+1]$ tipin en büyük değerine eşitlenir. Sonuç: C = [1, 2, 3, 5, 6, 7, 9, 10, 13, 15].

**Soru 2** (derste sözlü, 00:39:33): Bir dizinin sıralı olup olmadığı nasıl bulunur, karmaşıklığı nedir?

> **Çözüm:** `A[i] < A[i+1]` sağlandıkça `while` ile ilerlenir; dizinin sonuna gelinmeden çıkıldıysa dizi sıralı değildir. Karmaşıklık N'dir.

**Soru 3** (derste sözlü, 00:46:16; ekrandan, 01:10:00): Elemanları 1 ile 9 arasında olan bir dizide her değerin kaç kez geçtiğini hiç `if` kullanmadan bulun.

> **Çözüm:** B[1..9] sıfırlanır; her i için `B[A[i]] = B[A[i]] + 1`. A = [3, 4, 2, 2] için B[2] = 2, B[3] = 1, B[4] = 1.

**Soru 4** (derste sözlü, 01:16:52; ekrandan, 01:35:00): N parti ve V seçmen var, her seçmen üç partiye oy veriyor ve oylar 3 × V'lik bir matriste tutuluyor. Seçimi kazanan partiyi bulun.

> **Çözüm:** B sıfırlanır; i = 1..3, j = 1..V için `B[A[i][j]] = B[A[i][j]] + 1`. Sonra `max = B[1], maxi = 1`; i = 2..N için `max < B[i]` ise `max = B[i], maxi = i`. Kazanan parti `maxi`'dir.

**Soru 5** (derste sözlü, 01:33:30): Her seçmen her partiye 1 ile 10 arasında puan veriyor. En çok puanı alan partiyi bulun.

> **Çözüm:** Satırlar partiler (N), sütunlar seçmenler (V) olacak şekilde matris okunur; i = 1..N, j = 1..V için `B[i] = B[i] + A[i][j]`. En büyük elemanın indisi bulunup yazdırılır.

**Soru 6** (derste sözlü, 01:53:24; ekrandan, 02:00:00): "Benden küçük k eleman varsa yerim k + 1'dir" fikriyle A = [3, 2, 4, 5, 1] dizisini sıralayan algoritmayı yazın. Tekrarlayan eleman olursa ne olur?

> **Çözüm:** C = [2, 1, 3, 4, 0], $B[C[i]+1] = A[i]$ ile B = [1, 2, 3, 4, 5]. Tekrarlayan elemanlar aynı göze yazılır, B'de eksik eleman kalır.

**Soru 7** (ekrandan, 02:15:00): Aşağıdaki algoritma ne yapar? A = [3, 9, 2, 6, 5] ve T = 10 için B ne olur? T ne olmalıdır, karmaşıklık nedir?

```text
T = 10; oku N ve A[1..N]
i = 1..T için K[i] = 0
i = 1..N için K[A[i]] = 1
j = 1
i = 1..T için: K[i] ≠ 0 ise B[j] = i, j = j + 1
```

> **Çözüm:** Algoritma diziyi küçükten büyüğe sıralar: B = [2, 3, 5, 6, 9]. T en az dizideki en büyük değer (burada 9) olmalıdır. Karmaşıklık $N + \max(A)$'dır; T ≈ N ise N karmaşıklıkta sıralar. Tekrarlayan elemanlar kaybolur.

## Dersin Toparlaması

Ders, sıralılık bilgisinin maliyeti nasıl düşürdüğünü gösteren birleştirme problemiyle başladı. İki sıralı dizi, her adımda iki baş elemandan küçüğünü alarak $m + n$ adımda birleştirilir; dizi sonlarına konan gözcü değerler hem dizi dışına çıkma sorununu hem de kalan elemanları kopyalama ihtiyacını ortadan kaldırır. Ardından arama ve sıralılık kontrolünün karmaşıklıkları hatırlatıldı.

Dersin ikinci yarısının ortak fikri "değeri indis olarak kullanmak"tı. Frekans dizisi, uzayan `if` zincirlerini `B[A[i]] = B[A[i]] + 1` satırına indirdi ve tek oylu, üç oylu ve puanlı seçim problemlerinin hepsi bu yapı ile en büyük elemanın indisini bulma adımına dayandı. Aynı sayma fikri iki sıralama algoritmasına götürdü: küçük eleman sayısına göre yer belirleyen $N^2$ karmaşıklıklı doğrusal sıralama ve değer aralığı kadar bir işaret dizisi kullanan, $N + \max(A)$ karmaşıklıklı sıralama. İkincisi değerler N'e yakınsa çok hızlıdır, ama karmaşıklığı ve bellek ihtiyacı dizinin içeriğine bağlı olduğu için yalnız içeriğe dair güvenilir varsayımlar varken kullanılmalıdır. Hoca, tahtada tasarlanan bütün algoritmaların C ile yazılıp çalıştırılarak denenmesini istedi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
