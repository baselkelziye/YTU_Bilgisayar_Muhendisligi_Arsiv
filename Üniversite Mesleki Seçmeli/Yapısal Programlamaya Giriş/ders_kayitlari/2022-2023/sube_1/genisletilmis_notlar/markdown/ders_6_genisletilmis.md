# Ders 6 Genişletilmiş Notu: Yer Değiştirme, Algoritma İyileştirme ve Palindrom Problemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Yer değiştirme (swap)
- 2. Algoritma iyileştirmede yer-zaman dengesi
- 3. Toplamı 1000 olan Pisagor üçlüsü
- 4. Sayı üçgeninde N. satırın son elemanı
- 5. Dizi ters çevirme
- 6. Palindrom kavramı ve dizinin palindrom kontrolü
- 7. 6 basamaklı palindrom sayılar
- 8. N basamaklı palindrom sayıların sayısı
- Örnek Sorular
- Dersin Toparlaması

Ders Zoom üzerinden, beyaz tahta paylaşılarak yürütüldü. Bütün algoritmalar akış diyagramı olarak çizildi. Akış diyagramlarında `for` döngüsü, üst satırında "değişken ← başlangıç" ve adım, alt satırında bitiş değeri yazan bir kutuyla gösterildi (örneğin "a ← 1 | 1 | 1000": a 1'den başlar, birer artar, 1000'e kadar gider). Karar kutuları T (true) ve F (false) dallarına ayrıldı, bağlantılar numaralı dairelerle (1, 2, 3) gösterildi.

## 1. Yer değiştirme (swap)

### 1.1 Problem

Swap, Türkçesiyle yer değiştirme, iki değişkenin içeriklerini birbirine aktarmaktır. İki değişkenimiz olsun: a ve b. Başlangıçta a = 3, b = 5 ise işlemden sonra a = 5, b = 3 olmasını isteriz (ekrandan, 00:15:00). Değişkenlerin kendisi değil, değerleri yer değiştirir.

### 1.2 Geçici değişkenle çözüm

En basit yol üçüncü bir geçici değişken (T, "temp") kullanmaktır (ekrandan, 00:25:00):

```text
T = a
a = b
b = T
```

Önce a'nın değeri T'ye yedeklenir. Artık a'nın değeri T'de güvende olduğu için a'nın yeri "kullanılabilir boş bir alan" hâline gelir ve oraya b yazılabilir. Bu noktada istenenin yarısı yapılmıştır: b'nin değeri a'ya geçmiştir. Geriye b'yi düzeltmek kalır; b'ye T'deki eski a değeri yazılır. Bu yöntem üç atama ve bir ek değişken kullanır.

### 1.3 Ek değişken kullanmadan swap

Hoca, aynı işin yalnızca a ve b kullanılarak, başka hiçbir değişken olmadan yapılıp yapılamayacağını sordu ve öğrencilere dört dakika düşünme süresi verdi. Amaç fazladan bellek kullanmamaktır. Hoca bu sorunun iş görüşmelerinde sorulan sorulardan biri olduğunu da belirtti.

Tahtadaki çözüm a = 2, b = 4 başlangıç değerleriyle kutular üzerinde gösterildi (ekrandan, 00:25:00):

| Adım | İşlem | a | b |
|---|---|---|---|
| Başlangıç | | 2 | 4 |
| 1 | `a = a + b` | 6 | 4 |
| 2 | `b = a - b` | 6 | 2 |
| 3 | `a = a - b` | 4 | 2 |

Mantığı şöyledir. İlk adımda a ile b toplanır ve a'nın üzerine yazılır. a'nın eski değeri kaybolmuş gibi görünür, ama aslında hâlâ bulunabilir: yeni a'dan b çıkarılırsa ($6 - 4 = 2$) a'nın eski değeri elde edilir. Bu eski değer zaten b'ye yazılmak istenen değerdir; bu yüzden ikinci adımda `b = a - b` yapılır ve b = 2 olur. Artık b istenen değere ulaşmıştır. a'nın olması gereken değer b'nin eski değeri olan 4'tür; elimizdeki 6 ve 2'den bu değer $6 - 2 = 4$ ile elde edilir. Üçüncü adımda `a = a - b` yapılır ve a = 4 olur. b'de bir değişiklik olmaz.

<!-- BELİRSİZ: tahtadaki ikinci adım satırında değerler "2 6" sırasıyla yazılmış görünüyor; anlatıma göre bu adımda a = 6, b = 2'dir, tabloya anlatımdaki değerler yazıldı. -->

### 1.4 Öğrencilerden gelen diğer çözümler

**Soru:** Toplama-çıkarma yerine çarpma ve bölmeyle yapılabilir mi? **Cevap:** Evet, mantık olarak aynı şekilde çalışır (`a = a * b; b = a / b; a = a / b;`). Ancak sıkıntıları vardır: değerlerden biri sıfırsa bölme yapılamaz; tam sayı ve ondalıklı sayılarda sonuç yanlış çıkabilir; veri türüne bağlı olarak işler daha da karmaşıklaşır.

**Soru:** Çarpma ve bölme daha çok hız kaybettirir mi? **Cevap:** Evet. Çarpma toplamadan uzun, bölme ise çarpmadan da uzun bir işlemdir. Toplama ve çıkarma çok daha hızlı yapılır.

Bir öğrenci de aynı üç adımlı çözümü toplama ve çıkarma işlemlerinin sırası farklı olacak biçimde kurduğunu söyledi; hoca bunun da geçerli olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Toplama-çıkarmalı swap, tam sayılarda a + b toplamı türün sınırını aşarsa taşmaya (overflow) açıktır. C'de işaretli tam sayı taşması tanımsız davranıştır. Aynı fikir bit düzeyinde XOR ile de uygulanabilir (`a ^= b; b ^= a; a ^= b;`), ancak a ve b aynı bellek konumunu gösteriyorsa sonuç sıfır olur.

## 2. Algoritma iyileştirmede yer-zaman dengesi

Ek değişkensiz çözümle ne kazanıldığı ve ne kaybedildiği tartışıldı. Kazanç açıktır: ekstra bir değişken gerekmez, yani bellekten kazanılır. Kayıp ise zamandır: geçici değişkenli çözümde yalnızca üç atama vardır; ek değişkensiz çözümde üç atamanın yanında üç aritmetik işlem de yapılır. Yani hızdan kaybedilir, yerden kazanılır.

Hoca buradan genel bir ilkeye geçti: "daha iyi algoritma" derken iyiliğin farklı ölçütleri vardır. Hangi yöne iyileştirme yapılacağı ihtiyaca bağlıdır. Bellek açısından iyileşme isteniyorsa biraz hızdan vazgeçmeyi göze almak gerekir; bellek yeterliyse daha fazla alan kullanıp daha hızlı çözümler seçilebilir. Bir algoritmayı iyileştirmenin tek bir yolu yoktur.

Seçimi etkileyen bir başka etken, algoritmanın birlikte çalışacağı diğer algoritmalardır. Bilgisayar sistemlerinde ve sunucularda bir algoritma genelde tek başına koşmaz; ona ayrılmış bir alan vardır. Birlikte çalışan süreçlerin hangi kaynakta zorlandığı biliniyorsa, kendi çözümünüz onları zora sokmayacak şekilde ayarlanabilir.

## 3. Toplamı 1000 olan Pisagor üçlüsü

### 3.1 Problem

Şu üç şartı birden sağlayan (a, b, c) üçlüleri aranır (ekrandan, 00:35:00):

- $a + b + c = 1000$
- $a^2 + b^2 = c^2$
- $a, b, c > 0$

Kullanıcıdan bir girdi alınmaz; hoca toplamın (1000) kullanıcıdan alınarak çözümün daha parametrik hâle getirilebileceğini ama şimdilik sabit tutulduğunu belirtti.

### 3.2 Kaba kuvvet çözümü: üç iç içe döngü

Her değişkenin alabileceği en küçük değer 1'dir. En büyük değer aslında 998 olabilir (diğer ikisi en az 1 olduğu için), ama sadelik için 1000 alındı. Olası bütün üçlüleri üretmek gerekir: a = 1, b = 1 için c'nin 1'den 1000'e bütün değerleri, a = 1, b = 2 için yine c'nin bütün değerleri ve böyle devam eder. Bu da iç içe üç `for` döngüsü demektir.

Akış diyagramı (ekrandan, 00:40:00):

```text
START
for a <- 1 | 1 | 1000                       (bitince -> STOP)
  for b <- 1 | 1 | 1000                     (bitince -> a döngüsüne dön)
    for c <- 1 | 1 | 1000                   (bitince -> b döngüsüne dön)
      if (a*a + b*b == c*c) && (a + b + c == 1000)
        T: yazdır a, b, c
      -> c döngüsüne dön
```

Pozitiflik şartı döngülerin 1'den başlamasıyla zaten sağlanır; bu yüzden karar kutusunda yalnızca diğer iki şart kontrol edilir. En içteki noktada bütün üçlü kombinasyonlara erişilir.

**Soru:** Algoritma en içteki noktadan kaç kez geçer? **Cevap:** $1000^3 = 10^9$, yani bir milyar kez. Her geçişte bir koşul sınanır.

Bu çözüm doğru çalışır. Hoca algoritma geliştirmenin sırasını hatırlattı: önce iyi kötü çalışan bir prototip kurulur, sonra bunun nasıl hızlandırılacağı veya bellek açısından nasıl verimli hâle getirileceği düşünülür.

### 3.3 Grup çalışması: çözümü hızlandırmak

Öğrenciler Zoom'un breakout room özelliğiyle 4-5 kişilik gruplara ayrıldı ve 8 dakika boyunca bir milyar kez dönen döngünün nasıl azaltılabileceğini tartıştı. Gruplardan geçiş sayısını kaça indirdiklerini yazmaları istendi.

**c'yi hesaplamak (iki döngü):** İki grup bir milyona indirdiklerini söyledi. Fikir şudur: birinci şarta göre c'nin değeri zaten belirlidir,

$$c = 1000 - a - b.$$

Dolayısıyla c'nin bütün olası değerlerini denemeye gerek yoktur. Üçüncü `for` kaldırılır, yerine `c = 1000 - a - b` ataması konur; c bu şekilde hesaplandığı için $a + b + c = 1000$ kontrolü de karar kutusundan çıkarılır (ekrandan, 00:55:00). En içteki noktadan $1000^2 = 10^6$ kez geçilir.

> **Ders sonrası not:** Hoca kazancı söylerken "10 üzeri 3 eksi 1 milyon" ifadesini kullandı; kastedilen büyük olasılıkla $10^9$'dur. Geçiş sayısı bir milyardan bir milyona, yani 999 milyon azalmıştır.

**Döngü sınırlarıyla oynamak:** Diğer öneriler şunlardı:

- a ile b'nin sırası önemli olmadığından ikinci döngüyü a + 1'den başlatmak ve bulunan çözüm sayısını ikiyle çarpmak.
- a ve b'yi 500'e kadar götürmek, c'yi 333'ten başlatmak.
- b'nin son değerini 1000 yerine 1000 − a yapmak.

Bir grup geçiş sayısını yaklaşık 327 bin olarak ölçtüğünü söyledi; akış diyagramını koda dökmüş ve her geçişte bir sayacı artırmıştı. Hoca bunun doğru olup olmadığının ayrıca bakılması gerektiğini, kabaca bir milyonun üçte biri olduğunu belirtti.

Hoca bu önerilerin bir döngüden kurtulmak kadar büyük bir iyileşme olmadığını vurguladı. Başlangıç ve bitiş değerleriyle oynamak, çarpımsal olarak düşünülürse yarıya, dörtte bire, üçte bire indirir; yani sabit bir çarpan kadar kazanç verir.

> **Hocanın vurgusu:** Bir döngüden tamamen kurtulmak mertebeyi değiştirir ($10^9 \to 10^6$); döngü sınırlarıyla oynamak ise yalnızca sabit bir oranda iyileşme sağlar.

**Sonuç:** Çözümü çalıştıran bir öğrenci şu çıktıyı okudu: 200, 375, 425 ve 375, 200, 425. Hoca bunun a ve b'nin ikisinin de 1'den başlatılmasından kaynaklandığını, aynı üçlünün sırası değişmiş hâlinin de bulunduğunu açıkladı. Gerçekten $200 + 375 + 425 = 1000$ ve $200^2 + 375^2 = 40000 + 140625 = 180625 = 425^2$'dir.

> **Ek bilgi (derste anlatılmadı):** İki döngülü çözümün C karşılığı aşağıdadır; derste kod yazılmadı, bu kod ajan tarafından `gcc -Wall` ile derlenip çalıştırıldı ve "200 375 425" ile "375 200 425" satırlarını yazdı. `c > 0` kontrolü, a + b ≥ 1000 olduğunda c'nin sıfır veya negatif çıkmasını engeller.

```c
#include <stdio.h>

int main(void) {
    int a, b, c;
    for (a = 1; a <= 1000; a++)
        for (b = 1; b <= 1000; b++) {
            c = 1000 - a - b;
            if (c > 0 && a * a + b * b == c * c)
                printf("%d %d %d\n", a, b, c);
        }
    return 0;
}
```

Hoca tek başına soru çözmenin de birlikte çözmenin de iyi tarafları olduğunu söyleyerek bu bölümü kapattı.

## 4. Sayı üçgeninde N. satırın son elemanı

### 4.1 Problem

1'den başlayarak sayılar bir üçgene yazılır; her satıra bir öncekinden bir fazla sayı konur (ekrandan, 01:15:00):

```text
1. satır:  1
2. satır:  2  3
3. satır:  4  5  6
4. satır:  7  8  9  10
5. satır:  11 12 13 14 15
...
1000. satır: (1000 eleman)
```

Soru: 1000. satırın en son elemanı nedir? Genel olarak: N. satırın son elemanı nedir (ekrandan, 01:20:00)?

### 4.2 Standart çözüm: iki iç içe döngü

Kaçıncı sayıda olduğumuzu tutan bir t değişkeni 0'dan başlatılır. Dış döngü satırları (i = 1'den 1000'e), iç döngü o satırdaki elemanları gezer. k. satırda k eleman olduğu için iç döngü j = 1'den i'ye kadar döner ve her adımda t bir artırılır. Sonunda t yazdırılır (ekrandan, 01:15:00):

```text
START
t = 0
for i <- 1 | 1 | 1000          (bitince -> yazdır t -> STOP)
  for j <- 1 | 1 | i
    t = t + 1
```

**Soru:** Burada t, 1000. satırın sonundaki eleman mı oluyor? **Cevap:** Evet. Kontrol için problem küçültüldü: üst sınır 1000 yerine 3 yapıldı; 3. satırın sonu 6 olmalıdır. Elle izleme (ekrandan, 01:20:00):

| i | iç döngü tekrar sayısı | t |
|---|---|---|
| 1 | 1 | 1 |
| 2 | 2 | 3 |
| 3 | 3 | 6 |

Sonuç beklenen 6'dır.

**Karmaşıklık:** Karmaşıklık için her zaman en içteki yapıya odaklanılır. İç döngü N'e kadar değil i'ye kadar gittiği için N × N'lik kare alanın tamamını değil, yalnızca bir üçgeni tarar. Geçiş sayısı yaklaşık $N^2/2$'dir (ekrandan, 01:20:00).

### 4.3 İlk iyileştirme: iç döngüyü kaldırmak

Hoca öğrencilere beş dakika boyunca, herkesin ayrı ayrı ve kimseye cevap yazmadan düşünmesini istedi. Sonra gelen çözümlerden ilki şuydu: iç döngü t'yi her adımda 1 artırıp bunu i kez yapıyorsa, aslında t'yi toplam i kadar artırıyordur. O hâlde iç döngünün yerine tek bir işlem yazılabilir:

```text
for i <- 1 | 1 | N
  t = t + i
```

Bu, karmaşıklığı $N^2$ mertebesinden N'e indirir; N büyüdükçe çok büyük bir hızlanmadır.

### 4.4 İkinci iyileştirme: formül

Bazı öğrenciler satır sonlarındaki değerlere dikkat çekti: 1 için 1, 2 için 3, 3 için 6, 4 için 10, 5 için 15, 6 için 21, 7 için 28 (ekrandan, 01:30:00). Ardışık farklar 2, 3, 4, 5, ... diye artar. N'den son elemana giden bir f fonksiyonu aranırsa ($f(3) = 6$, $f(5) = 15$), bunun 1'den N'e kadar sayıların toplamı olduğu görülür: ilk 4 satırda 4, 3, 2, 1 eleman vardır, yani 4. satırın sonu $1 + 2 + 3 + 4$'tür. Hoca bunun bir anda akla gelmesinin şart olmadığını, sayıları inceledikçe ortaya çıkabileceğini belirtti.

Algoritma tek satıra iner (N kullanıcıdan alınır):

$$t = \frac{N(N+1)}{2}$$

N = 1000 için $t = 1000 \cdot 1001 / 2 = 500500$ olur.

**Soru:** Bu durumda karmaşıklık kaça indi? **Cevap:** Birkaç işlem (3, 5 gibi) yapılır; buradaki önemli nokta sayının kendisi değil, işlem sayısının N'e bağlı olmamasıdır. Farklı N değerleri için aynı sayıda işlem yapılıyorsa bu sabit sayıda işlemdir; N'e bağlı olarak işlem sayısı ve çalışma süresi değişiyorsa N'e bağlı bir karmaşıklık vardır.

Karmaşıklık zinciri tahtada şöyle özetlendi (ekrandan, 01:30:00): $N^2/2 \to N \to$ sabit (3).

Hoca bu indirgemenin daha önce görülen bir örneğe benzediğini sordu; öğrenciler Gauss'u hatırlattı. Gauss da 1'den n'e kadar toplamı n işlem yapmak yerine sabit sayıda işlemle hesaplamıştı.

> **Hocanın vurgusu:** Döngüden kurtulmak gibi algoritmik hızlandırmalar önemlidir ($N^2 \to N$ çok büyük bir iyileşmedir), ama kâğıt kalemle problemin gerçekte ne sorduğunu analiz edip doğrudan bir ilişki bulmak çok daha büyük kazanç sağlayabilir. Her problemde böyle bir ilişki çıkmaz, ama çıktığında süreç inanılmaz hızlanır.

## 5. Dizi ters çevirme

### 5.1 Problem ve genel kural

Bir diziyi ters çevirmek, son elemanı başa, baştakini sona taşıyacak şekilde sırayı tersine çevirmektir. Örnek (ekrandan, 01:35:00):

```text
A      = [3, 5, 9, 6, 7]
ters A = [7, 6, 9, 5, 3]
```

Ortadaki 9 olduğu yerde kalır. Genel hâle getirmek için önce sayısal eşleşmeler yazıldı: 1. eleman N. elemanla, 2. eleman (N − 1). elemanla, 3. eleman (N − 2). elemanla yer değiştirir. Buradan genel kural çıkar: i. eleman $(N - i + 1)$. elemanla yer değiştirir. Hoca bu yaklaşımı vurguladı: önce sayısal örneklere bakılır, aralarındaki ilişki fark edilir, sonra genel hâl yazılır.

### 5.2 Akış diyagramı

Önce dizinin eleman sayısı N, sonra döngüyle elemanlar `A[i]` okunur. Ardından ikinci döngüde yer değiştirme yapılır; burada ek değişkensiz yöntem de kullanılabilirdi ama sadelik için T kullanıldı. Son olarak dizi yazdırılır (ekrandan, 01:35:00):

```text
START
oku N
for i <- 1 | 1 | N
  oku A[i]
for i <- 1 | 1 | N          (hatalı üst sınır, aşağıda düzeltildi)
  T = A[i]
  A[i] = A[N-i+1]
  A[N-i+1] = T
for i <- 1 | 1 | N
  yazdır A[i]
STOP
```

### 5.3 Hata: döngünün üst sınırı

N = 5 için ikinci döngünün yaptığı değişimler izlendi:

| i | değişen eleman çifti |
|---|---|
| 1 | 1 ↔ 5 |
| 2 | 2 ↔ 4 |
| 3 | 3 ↔ 3 (yerinde kalır) |
| 4 | 4 ↔ 2 |
| 5 | 5 ↔ 1 |

1 ile 5 bir kez değiştirilip sonra tekrar geri değiştirilirse herkes olduğu yerde kalır; dizi hiç değişmemiş olur. Bir öğrencinin dediği gibi döngü yarıya kadar gitmelidir. Doğru üst sınır $\lfloor N/2 \rfloor$'dir; N = 5 için $\lfloor 2.5 \rfloor = 2$, yani yalnızca 1↔5 ve 2↔4 değişimleri yeterlidir.

> **Hocanın vurgusu:** $\lfloor x \rfloor$ aşağı yuvarlama, $\lceil x \rceil$ yukarı yuvarlama gösterimidir; bu gösterimler karşınıza çıkabilir.

Üst sınır $\lfloor N/2 \rfloor$ yapılınca algoritma doğru çalışır.

## 6. Palindrom kavramı ve dizinin palindrom kontrolü

### 6.1 Tanım

Bir dizi tersine eşitse o dizi palindromdur. Kavram genelde harf dizilerine (kelimelere) uygulanır (ekrandan, 01:40:00):

- "ala" kelimesinin tersi yine "ala"dır; palindromdur.
- "kalas" kelimesinin tersi "salak"tır; kendisine eşit olmadığı için palindrom değildir.

Sayı dizileri için de aynı tanım geçerlidir: 1, 2, 4, 6, 4, 2, 1 dizisi tersine çevrildiğinde aynı kalır, palindromdur (ekrandan, 01:45:00).

### 6.2 Algoritma

**Soru:** Verilen bir dizinin palindrom olup olmadığını bir algoritmaya nasıl kontrol ettirirsiniz? **Cevap:** Ters çevirme algoritmasındaki yer değiştirme bloğu kaldırılır, yerine bir karşılaştırma konur: `A[i] == A[N-i+1]`. Bütün çiftler eşitse dizi palindromdur.

**Soru:** Bu kontrol `for` ile mi yapılmalı? **Cevap:** `while` ile yapmak daha mantıklıdır: herhangi bir yerde eşitsizlik bulunduğu anda dizi palindrom değildir ve döngüden hemen çıkılabilir. `for` ile her zaman N/2 karşılaştırma yapılır; `while` ile daha erken çıkılabilir. En kötü durumda karmaşıklık yine N/2 mertebesindedir.

<!-- BELİRSİZ: altyazıda üst sınır "n-2'nin altına kadar" diye geçiyor; bağlama göre kastedilen N/2'dir. -->

## 7. 6 basamaklı palindrom sayılar

### 7.1 Problem ve ilk çözüm

Soru: 6 basamaklı palindrom sayıları ekrana yazdırın (ekrandan, 01:45:00). En küçüğü 100001, en büyüğü 999999'dur; aranacak aralık 100000–999999'dur.

İlk akış diyagramında t = 100000'den başlanır ve `t <= 999999` olduğu sürece dönen bir `while` kurulur. Başta, palindrom bulununca çıkmak için ikinci bir bayrak (p == 1) koşulu da eklendi. Hoca burada `p = 1` değil `p == 1` yazılması gerektiğini hatırlattı: tek eşittir atamadır, karşılaştırma iki eşittirle yazılır.

Bir sayı dizi değildir; bu yüzden basamaklarına doğrudan erişilemez. **Soru:** 323746 gibi bir sayının palindrom olup olmadığına nasıl bakılır? **Cevap:** Tam sayı bölme ve kalan işlemleriyle basamaklar tek tek elde edilir (ekrandan, 01:55:00). Her basamak için bir işlem gerekir; altı basamak için altı işlem yapılır ve daha azıyla bütün basamaklara erişilemez. Ardından üç eşitlik kontrol edilir:

```text
START
t = 100000
while t <= 999999                      (bitince -> STOP)
  1b, 2b, ..., 6b <- t'nin basamakları
  if (1b == 6b) && (2b == 5b) && (3b == 4b)
    T: yazdır t
  t = t + 1
```

Her iki dalda da t bir artırıldığı için T ve F dalları birleştirilip ortak bir `t = t + 1` kutusuna bağlandı (ekrandan, 01:55:00). Palindrom kontrolü artık karar kutusunda yapıldığından p bayrağına gerek kalmadı; hoca p'nin yalnızca aralıkta hiç palindrom olup olmadığını göstermek için tutulabileceğini söyledi.

### 7.2 while mı for mu?

**Soru:** Burada `while` ile kontrol edilecek bir şey kaldı mı? **Cevap:** Bütün 6 basamaklı palindromlar istendiği için bir palindrom bulununca dışarı çıkılmayacak, bütün sayılara bakılacaktır. Bu durumda `while` yerine "100000'den 999999'a kadar dön" diyen bir `for` yeterlidir. Dizinin palindrom kontrolünde nereden çıkılacağı belli olmadığı için `while` daha etkiliydi; burada öyle bir durum yoktur. Çizilen `while` çözümü yanlış değildir; her `while` döngüsü `for` ile de yazılabilir.

**Karmaşıklık:** `for` ya da `while` olması karmaşıklığı değiştirmez. En içteki noktaya 900.000 kez girilir; her birinde de basamakları ayırmak için 5-6 işlem yapılır. Yani karmaşıklık 900.000'in birkaç katı mertebesindedir.

### 7.3 Hızlı çözüm: ilk üç basamaktan üretmek

Hoca yine beş dakika düşünme süresi verdi. Gelen çözümler aynı fikre dayanıyordu: ilk basamağı 1–9, diğerleri 0–9 arasında dönen üç döngüyle (veya doğrudan 100–999 arasında dönen tek döngüyle) üç basamaklı sayılar üretilir; sonra bu sayının tersi uygun katsayılarla çarpılıp eklenerek palindrom elde edilir.

Palindrom sayının ilk üç basamağı ile son üç basamağı birbirinin tersidir. Her olası ilk üç basamak için tek bir uygun son üç basamak vardır; örneğin 768 için 867 eklenir ve 768867 elde edilir. 100'den 999'a kadar her sayı bir palindrom verir. Bu çözüm 900 tekrarlık bir karmaşıklığa sahiptir.

> **Ek bilgi (derste anlatılmadı):** Bu fikrin C karşılığı derste yazılmadı; ajan tarafından `gcc -Wall` ile derlenip çalıştırıldı ve 900 sayı üretti (ilki 100001, sonuncusu 999999).

```c
#include <stdio.h>

int main(void) {
    int k, ters;
    for (k = 100; k <= 999; k++) {
        ters = (k % 10) * 100 + (k / 10 % 10) * 10 + k / 100;
        printf("%d\n", k * 1000 + ters);
    }
    return 0;
}
```

### 7.4 Kaç tane 6 basamaklı palindrom var?

**Soru:** 100000–999999 aralığında kaç palindrom sayı vardır? **Cevap:** Öğrencilerden 999 ve 899 cevapları da geldi. 100'den palindrom üretilir, 101'den, 102'den ... 999'dan da üretilir; aralıktaki sayı adedi $999 - 100 + 1 = 900$'dür. Yani 900 tane 6 basamaklı palindrom vardır.

## 8. N basamaklı palindrom sayıların sayısı

### 8.1 7 basamaklı palindromlar

**Soru:** 7 basamaklı kaç palindrom sayı vardır? **Cevap:** Öğrencilerin çoğu hızla 9000 dedi. Gerekçe: 6 basamaklı her palindromun tam ortasına 0'dan 9'a kadar her rakam konabilir. Örneğin 321123'ten 3210123, 3211123, ..., 3219123 elde edilir (ekrandan, 02:15:00). Her 6 basamaklı palindrom için 10 tane 7 basamaklı palindrom üretilir: $900 \times 10 = 9000$.

### 8.2 Genel formül

**Soru:** N basamaklı kaç palindrom sayı vardır? Formülünü oluşturun. Öğrencilere beş dakika verildi; tek ve çift basamak sayısı için ayrı ifadeler ya da bunları tam sayı bölmesiyle birleştiren çözümler geldi.

Basamak sayısına t, palindrom sayısına PS denirse tablo şöyledir (ekrandan, 02:15:00). Sıfır sayılmaz, sayma sayılarından başlanır:

| t | PS | açıklama |
|---|---|---|
| 1 | 9 | 1, 2, ..., 9 |
| 2 | 9 | 11, 22, ..., 99 |
| 3 | 90 | 2 basamaklıların arasına bir rakam |
| 4 | 90 | |
| 5 | 900 | |
| 6 | 900 | |
| 7 | 9000 | |
| 8 | 9000 | |

Her zaman bir 9 çarpanı vardır, ardından 10'un bir kuvveti gelir. Kuvvet, basamak sayısının yaklaşık yarısıdır: t = 6 için 2, t = 7 için 3, t = 4 için 1. Bu da $\lfloor (t-1)/2 \rfloor$'dir:

$$PS = 9 \cdot 10^{\lfloor (t-1)/2 \rfloor}$$

Kontrol: t = 6 için $\lfloor 5/2 \rfloor = 2$, $9 \cdot 100 = 900$; t = 7 için $\lfloor 6/2 \rfloor = 3$, $9 \cdot 1000 = 9000$. Formül, 1'den 7'ye kadar bütün t değerleri için ajan tarafından python'da sayarak doğrulandı.

> **Ek bilgi (derste anlatılmadı):** 9 çarpanı, ilk basamağın 0 olamamasından gelir. Palindromda yalnızca ilk $\lceil t/2 \rceil$ basamak serbestçe seçilir, geri kalanı ayna görüntüsüdür; ilk basamak için 9, diğer $\lceil t/2 \rceil - 1 = \lfloor (t-1)/2 \rfloor$ basamak için 10'ar seçenek vardır.

### 8.3 Bu formül sabit sayıda işlem mi?

**Soru:** Basamak sayısı ne olursa olsun bu formül sabit sayıda işlemle mi hesaplanır? Bazı öğrenciler "sabit" dedi. **Cevap:** Hayır. Bir öğrencinin fark ettiği gibi çarpma sayısı artar: 10'un kendisiyle kaç kez çarpılacağı t'ye bağlıdır. t = 2 için yapılan işlem sayısı ile t = 100 için yapılan aynı değildir.

Hoca sabit işlemin anlamını yeniden vurguladı: t bilindiğinde kaç işlem yapılacağının belli olması önemli değildir, bu her durumda bellidir. Önemli olan, t değiştiğinde işlem sayısının değişip değişmediğidir. Üs alma iyi bir yöntemle yapılırsa karmaşıklık $\log_2 t$ mertebesine iner (basamak sayısı N olarak düşünülürse $\log_2 N$); ama bu hâliyle bile işlem sabit sayıda değildir.

> **Hocanın vurgusu:** Sabit sayıda işlem, işlem sayısının girdiden (N veya t) bağımsız olması demektir. Girdiye bağlı sayıda çarpma gerektiren bir formül sabit karmaşıklıklı değildir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:19): İki değişkenin (a ve b) değerlerini, a ve b dışında başka hiçbir değişken kullanmadan nasıl yer değiştirirsiniz?

> **Çözüm:** a = 2, b = 4 için (ekrandan, 00:25:00): `a = a + b` (a = 6, b = 4), `b = a - b` (a = 6, b = 2), `a = a - b` (a = 4, b = 2). Çarpma-bölmeyle de yapılabilir, ancak sıfırda ve ondalıklı sayılarda sorun çıkar ve daha yavaştır.

**Soru 2** (ekrandan, 00:35:00): $a + b + c = 1000$, $a^2 + b^2 = c^2$ ve $a, b, c > 0$ şartlarını sağlayan üçlüleri bulan bir algoritma kurun. Üç iç içe döngüyle kurulan çözüm en içteki noktadan $10^9$ kez geçiyor; bunu nasıl hızlandırırsınız ve kaça indirirsiniz?

> **Çözüm:** c döngüsü kaldırılır ve $c = 1000 - a - b$ hesaplanır; toplam şartı kontrolden çıkar ve geçiş sayısı $10^6$ olur (ekrandan, 00:55:00). Sonuç: 200, 375, 425 (a ve b'nin yer değiştirmiş hâli de çıkar).

**Soru 3** (ekrandan, 01:20:00): 1'den başlayarak sayılar, k. satırda k sayı olacak biçimde bir üçgene yazılıyor. N. satırın (örneğin 1000. satırın) son elemanı nedir? İki iç içe döngülü çözümün karmaşıklığını azaltın.

> **Çözüm:** İç döngü yerine `t = t + i` yazılırsa karmaşıklık $N^2/2$'den N'e iner. Satır sonları 1, 3, 6, 10, 15, 21, 28 olduğundan son eleman $N(N+1)/2$'dir (ekrandan, 01:30:00); bu sabit sayıda işlemdir. N = 1000 için 500500.

**Soru 4** (derste sözlü, 01:35:46): Dizi ters çevirme algoritmasında döngü 1'den N'e kadar giderse, N = 5 için 1. eleman kiminle, 2. eleman kiminle, 3. eleman kiminle ... yer değiştirir? Sorun nedir?

> **Çözüm:** 1↔5, 2↔4, 3↔3, 4↔2, 5↔1. Her çift iki kez değiştiği için dizi eski hâline döner. Döngü $\lfloor N/2 \rfloor$'ye kadar gitmelidir (N = 5 için 2).

**Soru 5** (derste sözlü, 01:40:12): Size verilen bir dizinin (örneğin 1, 2, 4, 6, 4, 2, 1) palindrom olup olmadığını bir algoritmaya nasıl kontrol ettirirsiniz?

> **Çözüm:** i = 1'den $\lfloor N/2 \rfloor$'ye kadar `A[i] == A[N-i+1]` karşılaştırılır; ilk eşitsizlikte dizinin palindrom olmadığı anlaşılıp çıkılır (bu yüzden `while` uygundur). Hepsi eşitse dizi palindromdur.

**Soru 6** (ekrandan, 01:45:00): 6 basamaklı palindrom sayıları ekrana yazdırın. 100000–999999 aralığını tek tek tarayan çözümü (yaklaşık 900.000 tekrar) nasıl hızlandırırsınız?

> **Çözüm:** 100'den 999'a kadar her sayının sonuna tersi eklenir (ör. 768 → 768867). 900 tekrar yeterlidir.

**Soru 7** (derste sözlü, 02:01:08): 6 basamaklı kaç palindrom sayı vardır?

> **Çözüm:** İlk üç basamak 100–999 arasında seçilir: $999 - 100 + 1 = 900$.

**Soru 8** (ekrandan, 02:05:00): 7 basamaklı kaç palindrom sayı vardır?

> **Çözüm:** 6 basamaklı her palindromun ortasına 0–9 rakamlarından biri konur: $900 \times 10 = 9000$.

**Soru 9** (ekrandan, 02:05:00): N (t) basamaklı kaç palindrom sayı vardır? Formülünü yazın. Bu formül sabit sayıda işlemle mi hesaplanır?

> **Çözüm:** $PS = 9 \cdot 10^{\lfloor (t-1)/2 \rfloor}$ (ekrandan, 02:15:00). Sabit sayıda işlem değildir; 10'un kuvvetini almak t'ye bağlı sayıda çarpma gerektirir (iyi bir üs alma yöntemiyle $\log_2 t$ mertebesi).

## Dersin Toparlaması

Ders, tek bir fikrin farklı problemlerde tekrar tekrar uygulanmasıyla ilerledi: önce doğru çalışan kaba bir çözüm kurmak, sonra "en içteki noktadan kaç kez geçiyoruz?" sorusuyla karmaşıklığı ölçüp azaltmak. Swap örneğinde yer ile zaman arasındaki dengeyi gördük; Pisagor üçlüsünde bir değişkeni hesaplayarak bir döngüden kurtulmanın mertebe değiştirdiğini ($10^9 \to 10^6$), döngü sınırlarıyla oynamanın ise yalnızca sabit çarpan kazandırdığını gördük. Sayı üçgeninde aynı problem $N^2/2$, N ve sabit işlemle üç farklı biçimde çözüldü; en büyük kazanç problemin matematiksel yapısını fark etmekten ($N(N+1)/2$) geldi.

Dizi ters çevirmede i ile N − i + 1 eşleşmesi ve döngünün $\lfloor N/2 \rfloor$'de durması gerektiği öğrenildi. Bu eşleşme palindrom kontrolüne, oradan da palindrom sayıları üretmeye ve saymaya taşındı. 6 basamaklı palindromlar ilk üç basamaktan üretilerek 900.000 yerine 900 tekrarla bulundu. t basamaklı palindrom sayısı için $9 \cdot 10^{\lfloor (t-1)/2 \rfloor}$ formülü kuruldu ve "sabit sayıda işlem"in, işlem sayısının girdiden bağımsız olması demek olduğu bu formül üzerinden bir kez daha vurgulandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
