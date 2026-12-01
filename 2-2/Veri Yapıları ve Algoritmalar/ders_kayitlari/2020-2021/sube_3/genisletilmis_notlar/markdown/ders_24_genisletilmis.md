# Ders 24 Genişletilmiş Notu: Metin Arama (String Matching): Kaba Kuvvet, Boyer-Moore, Horspool ve Rabin-Karp

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Metin Arama Problemi
- 2. Kaba Kuvvet (Brute-Force) Arama
- 3. Daha Verimli Algoritmalara Genel Bakış
- 4. Boyer-Moore: Uyuşmayan Karakter Sezgisi
- 5. Kötü Sembol Kaydırması (Bad-Symbol Shift)
- 6. İyi Sonek Kaydırması (Good-Suffix Shift)
- 7. Boyer-Moore'un Birleşik Kararı
- 8. Tahtada Örnek: BAOBAB Kalıbını Aramak
- 9. Horspool Algoritması
- 10. Rabin-Karp Algoritması
- 11. Algoritmaların Karşılaştırılması
- Örnek Sorular
- Dersin Toparlaması

## 1. Metin Arama Problemi

Dönemin son dersinde metin arama (string matching ya da pattern matching) konusu işlendi. Hoca bu konunun bilgisayar bilimlerinde çok sık karşımıza çıktığını vurguladı. Bir dokümanda ya da internette arama çubuğuna bir kelime yazıp onun nerelerde geçtiğini bulmak, "bul-değiştir" yapmak bu problemin günlük örnekleridir. Büyük metinlerde aranan kelime ne kadar hızlı bulunursa kullanıcı memnuniyeti o kadar yüksek olur.

Aranan şey yalnız harf değildir. Karakterler rakamları ve başka sembolleri de kapsar, yani sayısal arama da yapılabilir. Biyoinformatikte DNA dizilimleri çok uzundur; belli bir kalıbın dizilimde bulunup bulunmadığına bakılarak bazı hastalıklar tespit edilebilir. Hoca, çok basitleştirerek, alınan örneklerde aranan bir dizinin bulunup bulunmadığının kontrolünü de kabaca bir kalıp arama olarak düşünebileceğimizi söyledi.

### 1.1 Problemin tanımı

Slayttaki tanım şudur: uzunluğu $N$ olan bir metin akışında (text) uzunluğu $M$ olan bir kalıbın (pattern) ilk eşleşmesini bul. Genelde $N \gg M$'dir, yani arama yapılan metin aranan kelimeden çok daha büyüktür (ekrandan, 00:15:00).

- Kalıp: `needle`, $M = 6$
- Metin: `inahaystackaneedleina`, $N = 21$

Kitaplarda metin $T$, kalıp $P$ ile gösterilir; uzunluklar için $n$ ve $m$ (ya da $N$ ve $M$) kullanılır. Hangi harfin hangi uzunluğu gösterdiği kaynağa göre değişebilir, bu önemli değildir. Kullanılan alfabenin büyüklüğü (A'dan Z'ye harfler mi, 0'dan 9'a rakamlar mı) bazı algoritmalarda önemli olacaktır. Amaç bazen ilk geçtiği yeri, bazen de bütün geçtiği yerleri bulmaktır. İlk geçtiği yer aranıyorsa ilk eşleşmede çıkılır; hepsi aranıyorsa bütün metin dolaşılır.

Slayttaki uygulama alanları: ayrıştırıcılar (parsers), spam filtreleri, dijital kütüphaneler, ekran kazıyıcılar (screen scrapers), kelime işlemciler, web arama motorları, doğal dil işleme, hesaplamalı moleküler biyoloji ve sayısallaştırılmış görüntülerde öznitelik bulma (ekrandan, 00:15:00). Bir önceki slaytta konuşma tanıma (speech recognition) da tabloda yer alıyordu.

## 2. Kaba Kuvvet (Brute-Force) Arama

Hoca önce öğrencilere ilk akla gelen çözümü sordu. Bir öğrencinin cevabı şuydu: metinde sıralama gibi bir yapı olmadığı için baştan sona gidip kontrol etmek gerekir. Bu kaba kuvvet (brute-force) çözümüdür. Hoca, kaba kuvvetin genelde iyi bir zaman karmaşıklığı vermediğini, ama uygulamasının çok kolay olduğunu ve bazen dezavantajlı da olmadığını söyledi. Bu yüzden önce denenir, sonra daha iyisi olup olmadığına bakılır.

> **Hocanın vurgusu:** Bir problemde önce kaba kuvvet çözümünü düşünün; ne yaptığını, dezavantajını ve daha iyisinin olup olmadığını değerlendirin.

### 2.1 Çalışma şekli

Kalıp metnin başına konur ve soldan sağa karakter karakter karşılaştırılır. `needle` örneğinde ilk karakter `i` ile `n` karşılaştırılır; eşit değildir. O zaman kalıbın geri kalanına bakmaya gerek yoktur ve kalıp bir sağa kaydırılır. Bu kez `n`'ler eşleşir, ikinci karakterde `e` ile `a` uyuşmaz ve durulur. Kalıp bir bir kaydırılarak sağa ilerlenir.

Slayttaki ikinci örnekte metin `hayneedsanneedlex` gibidir (ekrandan, 00:20:00). `n` ile `h`, `a`, `y` eşleşmez, her seferinde bir sağa kaydırılır. Sonra `n` ile `n` eşleşir; ikinci, üçüncü, dördüncü karakterler de eşleşir ama beşinci karakter eşleşmez. Eşleşme sayacı kalıbın boyuna ulaşmadığı için kalıp henüz bulunmamıştır. Arama, metnin boyundan kalıbın boyunu çıkardığımız konuma kadar sürer. Sonunda `needle` bulunur.

Slayttaki kod (ekrandan, 00:20:00):

```java
public static int search(String pattern, String text)
{
   int M = pattern.length();
   int N = text.length();

   for (int i = 0; i < N - M; i++)
   {
      int j;
      for (j = 0; j < M; j++)
         if (text.charAt(i+j) != pattern.charAt(j))
            break;
      if (j == M) return i;   // pattern start index in text
   }
   return -1;                 // not found
}
```

`j == M` olursa kalıbın metindeki başlangıç indisi `i` döndürülür; hiç bulunmazsa `-1` döner.

> **Ders sonrası not:** Slayttaki dış döngü koşulu `i < N - M`'dir. Hocanın sözlü anlatımı (metnin boyundan kalıbın boyunu çıkardığımız konuma kadar gitmek) doğrudur; bunun için koşul `i <= N - M` olmalıdır. Python ile denendi: `<` koşuluyla kalıp metnin tam sonundaysa bulunamıyor.

Hoca, metin kısa olduğu için fark edilmese de metin uzadıkça her seferinde yalnız bir kaydırmanın ne kadar maliyetli olduğunu söyledi. Biyoinformatik örneğinde bir DNA diziliminde `GCT` kalıbı aranıyordu ve kalıp dizilimde üç kez geçiyordu; bütün geçişleri bulmak için bütün metin taranır.

### 2.2 Karmaşıklık ve en kötü durum

Kaba kuvvetin en kötü durum karmaşıklığı yaklaşık $M \cdot N$'dir. Bir sağa kaydırıp karşılaştırmayı baştan başlatmak, daha önce karşılaştırılmış karakterlerin bilgisini çöpe atar. Daha akıllı bir algoritma kalıbı daha ileri atabilirdi.

Bir başka slaytta `ABRA` kalıbı `ABACADABRAC...` gibi başlayan bir metinde aranıyordu ve 6. adımda eşleşme bulundu. Hoca bu örnekte ne metinde ne kalıpta tekrar eden bir yapı olmadığını, bu yüzden aramanın görece hızlı ilerlediğini söyledi.

Asıl sorun tekrar eden yapılardır. Slayttaki en kötü durum örneği (ekrandan, 00:25:00):

| $i$ | $j$ | $i+j$ | açıklama |
|---|---|---|---|
| 0 | 4 | 4 | `AAAA` eşleşir, `B` uyuşmaz |
| 1 | 4 | 5 | `AAAA` eşleşir, `B` uyuşmaz |
| 2 | 4 | 6 | `AAAA` eşleşir, `B` uyuşmaz |
| 3 | 4 | 7 | `AAAA` eşleşir, `B` uyuşmaz |
| 4 | 4 | 8 | `AAAA` eşleşir, `B` uyuşmaz |
| 5 | 5 | 10 | eşleşme |

Metin `AAAAAAAAAB` (indis 0-9), kalıp `AAAAB`'dir. Her konumda kalıbın sonuna kadar gidilip son karakterde başarısız olunur, sonra bir kaydırılıp yine sona kadar gidilir. Slaytın alt satırı: "Worst case. $\sim MN$ char compares."

> **Hocanın vurgusu:** Kendi içinde tekrar eden, birbirine çok benzeyen kalıplar ve metinler en kötü durumdur. Birazdan görülecek daha akıllı yaklaşımlarda da bunlar sorun çıkarır ve işi yavaşlatır.

## 3. Daha Verimli Algoritmalara Genel Bakış

Literatürde bu işi daha verimli çözen üç-dört algoritma vardır: Knuth-Morris-Pratt, Rabin-Karp, Boyer-Moore ve Boyer-Moore'un bir başka versiyonu olan Boyer-Moore-Horspool (kısaca Horspool). Bunlar literatürde kabul görmüş ve karmaşıklığı epey azaltan yaklaşımlardır. Hoca, Boyer-Moore'un bunların içinde bir adım öne çıktığını, bu yüzden derste daha ayrıntılı inceleneceğini söyledi. Önce slaytlar üzerinden anlatıp sonra tahtada (tablette) bir örnek çözdü.

## 4. Boyer-Moore: Uyuşmayan Karakter Sezgisi

Boyer-Moore, kaba kuvvette bir sağa kaydırırken zaten eşleşme olasılığı olmayan konumların yeniden kontrol edilmesini ortadan kaldırmak için tasarlanmıştır. Çoğu zaman bir kaydırmaya gerek yoktur; kalıbı daha fazla kaydırıp eşleşme ihtimali olmayan bir bölümü elemek mümkündür. Kalıp uzadıkça algoritmanın sonuca gitme hızı da artar.

Algoritmanın iki temel özelliği vardır:

- Bir ön işleme (preprocessing) adımı vardır. Yalnız kalıp ön işlenir. Uzun metni analiz etmek verimli olmayacağı için metne dokunulmaz.
- Karşılaştırma kalıbın sonundan başlar ve sağdan sola ilerler.

Karşılaştırmanın kendisinde değişen bir şey yoktur; yine harf harf karşılaştırılır. Değişen, uyuşmazlıkta kalıbın ne kadar kaydırılacağıdır.

### 4.1 Durum 1: Uyuşmayan karakter kalıpta yok

Slaytta metnin `... T L E ...` kısmının altında `NEEDLE` vardır (ekrandan, 00:30:00). Sağdan karşılaştırılınca `E` ile `E`, `L` ile `L` eşleşir; `T` ile `D` uyuşmaz. Hoca öğrencilere `NEEDLE`'ın kaç sağa kaydırılması gerektiğini sordu (bkz. Örnek Sorular). Bir öğrenci, uyuşmazlığa kadar değil, daha ileri kaydırılabileceğini söyledi; sohbetten de kalıbın `E`'den sonrasına konması önerildi. Slayttaki doğru cevap: uyuşmayan karakter `T` kalıpta hiç yoktur. Bu yüzden `T`'nin altına kalıbın hiçbir karakteri gelemez ve kalıp tümüyle `T`'nin bir sağına kaydırılır.

### 4.2 Durum 2a: Uyuşmayan karakter kalıpta var

Uyuşmayan metin karakteri örneğin `N` olsaydı, kalıptaki `N` metindeki `N`'nin altına gelecek şekilde kaydırılırdı. Çünkü o hizalamada hâlâ eşleşme olasılığı vardır.

### 4.3 Durum 2b: Sezgi işe yaramıyor

Slaytta metin `... E L E ...`, kalıp yine `NEEDLE`'dır (ekrandan, 00:35:00). `E` ile `D` uyuşmaz ama `E` kalıpta vardır. Metindeki `E`'yi kalıptaki en sağdaki `E` ile hizalamak kalıbı geri, yani sola götürür ("aligned with rightmost E?"). İleri gitmek isterken geri gitmek doğru değildir. Bu durumda kalıp yalnız bir sağa kaydırılır; slaytın notu "mismatch character 'E' in pattern: increment i by 1" şeklindedir (ekrandan, 00:40:00).

Sonuç: karşılaştırılan metin karakterinin kalıpta olup olmaması belirleyicidir. Yoksa bütün kalıp kaydırılır. Varsa kalıp, o karakterle hizalanacak şekilde kaydırılır (ama hiçbir zaman geri değil).

## 5. Kötü Sembol Kaydırması (Bad-Symbol Shift)

Boyer-Moore iki kaydırma stratejisi kullanır: kötü sembol kaydırması (bad-symbol shift) ve iyi sonek kaydırması (good-suffix shift). Sonunda ikisini birleştirerek karar verir. Yalnız birini kullanan varyantlar da vardır; tek kural kullanan varyantlar genelde kötü sembolü seçer, çünkü iyi sonek daha karmaşıktır.

### 5.1 Ön işleme tablosu $t_1$

Kalıp `BARBER` ($m = 6$) için tablo şöyle oluşturulur. Son karakterden değil, sondan bir önceki karakterden başlanır; her karakter için kalıbın son karakterine olan uzaklık yazılır. Bir karakter birden fazla geçiyorsa sona en yakın olanı alınır.

| karakter | A | B | E | R | diğerleri (S, X, K, boşluk, ...) |
|---|---|---|---|---|---|
| $t_1$ | 4 | 2 | 1 | 3 | 6 |

`E` sona 1 uzaklıktadır. `B` iki kez geçer; sona en yakın olanı 2 uzaklıktadır. `R` (sondaki hariç) 3, `A` 4 uzaklıktadır. Kalıpta olmayan her karakter için uzaklık kalıbın boyu, yani 6'dır. Bütün alfabedeki karakterler uyuşmazlığa yol açabileceği için tablo bütün alfabe için önceden hazırlanır.

### 5.2 Formül ve slayt örnekleri

Slayttaki formül (ekrandan, 00:40:00):

$$d_1 = \max\{t_1(c) - k,\ 1\}$$

Burada $c$ uyuşmayan metin karakteri, $k$ o ana kadar sağdan eşleşen karakter sayısıdır.

- Metin `... S E R ...`, kalıp `BARBER`: `R`-`R` eşleşir ($k=1$), `E`-`E` eşleşir ($k=2$), `S`-`B` uyuşmaz. `S` kalıpta yoktur: $t_1(S) - 2 = 6 - 2 = 4$. Kalıp 4 sağa kaydırılır.
- Metin `... A E R ...`, kalıp `BARBER`: yine $k = 2$, uyuşmayan karakter `A` kalıpta vardır: $t_1(A) - 2 = 4 - 2 = 2$. Kalıp 2 sağa kaydırılır.

### 5.3 Neden en az 1?

$t_1(c) - k$ farkı 0 ya da negatif çıkabilir. Örneğin $4 - 4 = 0$ ya da bir karakter daha eşleşseydi negatif bir değer. Kalıbı yerinde bırakmak ya da geri kaydırmak anlamsızdır. En kötü durumda, kaba kuvvette olduğu gibi, kalıp bir sağa kaydırılır. Formüldeki $\max\{\cdot, 1\}$ bu yüzden vardır: 0 ve negatif değerlerde 1, 1 ve üstü değerlerde o değer alınır.

## 6. İyi Sonek Kaydırması (Good-Suffix Shift)

İyi sonek kuralı, kalıbın sonunda eşleşmiş olan $k$ karakterlik sonekin kalıbın içinde başka bir yerde tekrar edip etmediğine bakar.

### 6.1 `ABCBAB` örneği

Slayttaki tablo (ekrandan, 01:00:00):

| $k$ | eşleşen sonek | $d_2$ |
|---|---|---|
| 1 | `B` | 2 |
| 2 | `AB` | 4 |
| 3 | `BAB` | 4 |
| 4 | `CBAB` | 4 |
| 5 | `BCBAB` | 4 |

- $k = 1$: sonek `B`. `B` kendinden önce en yakın 2 karakter geride tekrar eder, $d_2 = 2$. Daha geride kalan `B` önemli değildir; en küçük uzaklık alınır.
- $k = 2$: sonek `AB`. Geriye doğru gidince kalıbın başında `AB` görülür. Aradaki uzaklık 4'tür ($A$ ile $A$ ya da $B$ ile $B$ arası). Yani `AB` eşleşmişken kalıp 4 kaydırılırsa `AB` uyumu sağlanabilir.
- $k \ge 3$: `BAB` kalıpta başka yerde tam olarak geçmez. Bu durumda en uzak uzaklık olan 4 atanır.

### 6.2 Slayttaki iki karşılaştırma

Slayttaki örneklerde metinde `c B A B` vardır; burada küçük `c` büyük `C`'den farklıdır, karşılaştırma büyük-küçük harfe duyarlı kabul edilir (ekrandan, 01:00:00).

- Kalıp `DBCBAB`: `B`, `A`, `B` eşleşir, küçük `c` ile `C` uyuşmaz. Küçük `c` kalıpta yoktur ve `BAB` kalıpta başka yerde yoktur; kalıp tümüyle metindeki son karşılaştırılan karakterin sağına kaydırılır.
- Kalıp `ABCBAB`: yine `BAB` eşleşir, `c` uyuşmaz. Hoca bu durumda da `c` kalıpta olmadığı için kalıbın tümüyle sağa kaydırıldığını söyledi.

> **Ders sonrası not:** Birleşik kurala göre bu durumda $k = 3$, $d_1 = \max\{t_1(c) - 3, 1\} = \max\{6 - 3, 1\} = 3$ ve tablodan $d_2 = 4$'tür; kaydırma büyük olasılıkla $\max\{3, 4\} = 4$ olmalıdır. 4 kaydırınca kalıp, metindeki `ABCBAB` ile hizalanır.

## 7. Boyer-Moore'un Birleşik Kararı

Algoritma şu adımlarla çalışır (altyazıdan):

1. Kalıp için kötü sembol tablosu $t_1$ oluşturulur (A'dan Z'ye bütün alfabe için).
2. Kalıp için iyi sonek tablosu $d_2$ oluşturulur.
3. Kalıp metnin başına konur ve sağdan sola karşılaştırılır.
4. Uyuşmazlıkta $d_1 = \max\{t_1(c) - k, 1\}$ hesaplanır.
5. $k = 0$ ise $d = d_1$; $k > 0$ ise $d = \max\{d_1, d_2\}$ kadar kaydırılır.

İkisinden büyüğünün seçilmesinin nedeni şudur: iki değer de kaydırma sonrasına kadar eşleşme olamayacağını garanti eder. O halde daha az kaydırmak yerine daha çok kaydırmak doğal olarak tercih edilir ve gereksiz karşılaştırmalar önlenir.

> **Hocanın vurgusu:** Hiç eşleşme yoksa ($k = 0$) iyi sonek tablosuna hiç bakılmaz, yalnız $d_1$ kullanılır. Bu ayrıntı gözden kaçmamalı.

## 8. Tahtada Örnek: BAOBAB Kalıbını Aramak

Hoca bir öğrencinin isteğiyle tablette bir örnek çözdü. Metin `BESS_KNEW_ABOUT_BAOBABS`, kalıp `BAOBAB`'dir (ekrandan, 01:15:00). Alt çizgiler boşluğu gösterir.

### 8.1 Kötü sembol tablosu

Öğrencilerle birlikte dolduruldu (ekrandan, 01:15:00):

| $c$ | A | B | C | D | ... | O | ... (boşluk dahil diğerleri) |
|---|---|---|---|---|---|---|---|
| $t_1(c)$ | 1 | 2 | 6 | 6 | ... | 3 | 6 |

- `A`: bir öğrenci önce 4 dedi. Hoca bir ayrıntının kaçırıldığını hatırlattı: sondan bakılınca ilk `A` sona 1 uzaklıktadır, değer 1'dir.
- `B`: son karakter de `B`'dir ama son karakter hesaba katılmaz (0 denmez). Son karakterden sonra sona en yakın `B` alınır, değer 2'dir.
- `C` ve `D` kalıpta yoktur, değerleri kalıbın boyu kadardır: 6.
- `O`: 3.

### 8.2 İyi sonek tablosu

Ekrandaki tablo (ekrandan, 01:25:00):

| $k$ | eşleşen sonek | $d_2$ |
|---|---|---|
| 1 | `B` | 2 |
| 2 | `AB` | 5 |
| 3 | `BAB` | 5 |
| 4 | `OBAB` | 5 |
| 5 | `AOBAB` | 5 |

- $k = 1$: `B` iki karakter önce tekrar eder, $d_2 = 2$.
- $k = 2$: `AB` kalıpta başka yerde tam olarak geçmez. Bir öğrenci 6 dedi. Hoca küçük bir fark olduğunu gösterdi: `AB` bir bir sola kaydırılırsa, 5 kayınca `A` kalıbın dışına taşar ve `B` kalıbın baştaki `B`'sinin üstüne biner. Bu kısmi örtüşme olduğu için uzaklık 6 değil 5'tir. Orada `B` olmasaydı 6 olurdu.
- $k = 3, 4, 5$: aynı mantıkla sondaki `B`'nin baştaki `B` ile hizalanması için 5 adım gerekir, $d_2 = 5$.

Hoca, kalıplar gözle görülse bile hepsinin tek tek kontrol edilmesi gerektiğini söyledi.

### 8.3 Arama adımları

Hesaplar python ile doğrulandı.

**Adım 1.** Kalıp metnin başına konur. Hoca ilk hangi karakterlerin karşılaştırılacağını sordu; cevap: Boyer-Moore sondan başladığı için kalıbın son karakteri `B` ile metinde onun hizasındaki `K`. `K` ile `B` eşit değildir, başka karşılaştırmaya gerek yoktur. Eşleşen karakter yoktur, $k = 0$. $t_1(K) = 6$, $d_1 = 6 - 0 = 6$. $k = 0$ olduğu için iyi sonek tablosuna bakılmaz; kalıp 6 kaydırılır.

**Adım 2.** Kalıp `NEW_AB` kısmının altına gelir. Sağdan `B`-`B` ve `A`-`A` eşleşir, `_` (boşluk) ile kalıptaki `B` uyuşmaz. $k = 2$. $d_1 = t_1(\text{boşluk}) - 2 = 6 - 2 = 4$. $d_2 = 5$. $\max\{4, 5\} = 5$; kalıp 5 kaydırılır. Böylece kalıbın baştaki `B`'si metindeki son karşılaştırılan `B`'nin hizasına gelir, çünkü orada bir eşleşme olasılığı vardır.

**Adım 3.** Kalıp `BOUT_B` kısmının altına gelir. Yalnız son `B` eşleşir, `_` ile `A` uyuşmaz. $k = 1$. $d_1 = 6 - 1 = 5$. $d_2 = 2$ ($k = 1$ satırı). $\max\{5, 2\} = 5$; kalıp 5 kaydırılır.

**Adım 4.** Kalıp `BAOBAB` kısmının altına gelir ve bütün karakterler eşleşir. Yalnız ilk geçiş aranıyorsa algoritma burada biter; hepsi aranıyorsa karşılaştırmaya devam edilir.

Hoca, Boyer-Moore'un karakterleri tek tek karşılaştırmak yerine büyük mesafeler atlayarak ilerlediğini bu örnekte gösterdi.

## 9. Horspool Algoritması

Horspool (Boyer-Moore-Horspool), Boyer-Moore'un daha basit uygulanabilen bir versiyonudur. Kötü sembol ve iyi sonek kurallarının birleşimini kullanmaz; yalnız tek bir kaydırma tablosu kullanır. Hoca, özellikle küçük alfabelerde basit bir şekilde kullanılabildiğini söyledi.

### 9.1 Durumlar

Slayttaki durumlar (ekrandan, 01:30:00 ve 01:35:00):

- Durum 1: Metinde kalıbın son karakterinin hizasındaki karakter $c$ kalıpta hiç yoksa (örnekte `S`), kalıp boyu kadar kaydırılır. Daha az kaydırılırsa kalıbın bir karakteri kalıpta olmadığı bilinen $c$'nin altına gelirdi.
- Durum 2: $c$ kalıpta var ama kalıbın son karakteri değilse (örnekte `B`), kalıptaki en sağdaki $c$ metindeki $c$ ile hizalanır. Sohbetten bir öğrencinin cevabıyla: ilk eşleşene kadar kaydırılır.
- Durum 3: Son karakter eşleşir, birkaç karakter daha eşleşir, sonra uyuşmazlık olur. Altyazıdaki örnekte uyuşmazlığı bozan karakter `M`'dir ve kalıp `LEADER` kalıp boyu kadar kaydırılmıştır. Hoca ilk karakterde ya da sonraki bir karakterde uyuşmazlık olmasının bir fark yaratmadığını söyledi.
- Durum 4: $c$ kalıbın son karakteri ve kalıbın ilk $m-1$ karakteri arasında da geçiyorsa (örnekte `R`, kalıp `REORDER`), Durum 2'ye benzer şekilde ilk $m-1$ karakterdeki en sağdaki $c$ metindeki $c$ ile hizalanır. Metin `... A R ...`: `R` eşleşir, `A` ile `E` uyuşmaz, kalıp kendi içindeki bir önceki `R`'ye göre kaydırılır.

> **Ders sonrası not:** Horspool'da kaydırma her zaman metinde kalıbın son karakterinin hizasına gelen karakterin ($T[i]$) tablo değeriyle belirlenir; uyuşmazlığın hangi karakterde olduğu önemli değildir. Durum 3'te kalıbın boyu kadar kaydırılmasının nedeni, son karakter `R`'nin `LEADER`'ın ilk 5 karakteri arasında geçmemesidir ($t(R) = 6$). Uyuşmayan `M`'nin kalıpta olmaması sonucu değiştirmez; bu durum büyük olasılıkla ders kitabındaki (Levitin) Durum 3 ile aynıdır.

### 9.2 Kaydırma tablosu

Slayttaki tanım (ekrandan, 01:35:00):

$$t(c) = \begin{cases} m, & c \text{ kalıbın ilk } m-1 \text{ karakteri arasında yoksa} \\ \text{ilk } m-1 \text{ karakter içindeki en sağdaki } c\text{'nin son karaktere uzaklığı}, & \text{aksi halde} \end{cases}$$

`BARBER` için tablo: A=4, B=2, E=1, R=3, diğer harfler ve boşluk 6. Bu tablo kötü sembol tablosu $t_1$ ile aynıdır; fark karar mekanizmasındadır.

### 9.3 `BARBER` örneği

Slayttaki örnekte `BARBER` İngilizce harf ve boşluklardan oluşan bir metinde aranır. <!-- BELİRSİZ: Örnek metnin kendisi bakılan karelerde görünmüyor; adımlar altyazıdan kuruldu. --> Hocanın anlattığı adımlar:

1. Metinde son karakterin hizasında `A` vardır, `R` ile uyuşmaz. `A` kalıpta vardır, tablodaki değeri 4'tür; kalıp 4 kaydırılır.
2. Son karakterin hizasında `E` vardır, `R` ile uyuşmaz. $t(E) = 1$; kalıp 1 kaydırılır.
3. Son karakterin hizasında kalıpta olmayan bir karakter (boşluk) vardır; kalıp boyu kadar, 6 kaydırılır.
4. Son karakterin hizasında `B` vardır. $t(B) = 2$; kalıp 2 kaydırılır.
5. `R` eşleşir, bir sonraki karşılaştırmada `A` ile `E` uyuşmaz; kalıp tabloya göre kaydırılır.
6. `BARBER` bulunur.

> **Ders sonrası not:** Hoca 5. adımda kaydırmanın `A`'nın tablodaki yerine göre yapıldığını söyledi. Horspool kuralına göre kaydırma, son karakterin hizasındaki metin karakterine, yani `R`'ye göre yapılır: $t(R) = 3$. Ders kitabının örnek metniyle (büyük olasılıkla `JIM_SAW_ME_IN_A_BARBERSHOP`) python ile izlendiğinde kaydırmalar sırasıyla 4, 1, 6, 2, 3 çıkar ve kalıp sonraki konumda bulunur.

### 9.4 Sözde kod

Hoca ön işleme kısmında her karakter için tablo değerinin hesaplandığını, önce bütün değerlere kalıp boyunun yazıldığını, sonra kalıp üzerinden atamaların güncellendiğini anlattı. Ana algoritmanın sözde kodu (ekrandan, 02:00:00):

```text
ALGORITHM HorspoolMatching(P[0..m-1], T[0..n-1])
  // Girdi: kalıp P[0..m-1] ve metin T[0..n-1]
  // Çıktı: ilk eşleşen alt dizinin sol uç indisi, eşleşme yoksa -1
  ShiftTable(P[0..m-1])          // kaydırma tablosunu oluştur
  i <- m - 1                     // kalıbın sağ ucunun konumu
  while i <= n - 1 do
      k <- 0                     // eşleşen karakter sayısı
      while k <= m - 1 and P[m-1-k] = T[i-k] do
          k <- k + 1
      if k = m
          return i - m + 1
      else i <- i + Table[T[i]]
  return -1
```

İç `while` döngüsü sondan başa doğru eşleşen karakter var mı diye bakar ve her eşleşmede $k$'yı bir artırır. Döngüden çıkınca $k = m$ ise kalıp bulunmuştur ve $i - m + 1$ (kalıbın metindeki başlangıç indisi) döndürülür. Değilse tablodaki değer kadar $i$ artırılır. $i$ değeri bir sonraki turda kalıbın sağ ucunun metinde geleceği konumu gösterir. $i > n - 1$ olunca döngü biter ve $-1$ döner.

> **Ek bilgi (derste anlatılmadı):** Levitin'in kitabındaki `ShiftTable` önce tablonun bütün gözlerine $m$ yazar, sonra $j = 0, \dots, m-2$ için `Table[P[j]] <- m - 1 - j` atar. Böylece aynı karakter birden fazla geçiyorsa en sağdaki geçişin değeri kalır.

## 10. Rabin-Karp Algoritması

Hoca Rabin-Karp'tan kısaca bahsetti. Temel fikir karma (hash) yaklaşımıdır: bir değeri belli bir asal sayıya göre modunu alarak çıkan değerle temsil etmek. Hoca, hash yapısının sonraki yılki Algoritmalar dersinde daha yakından görüleceğini, hem şifrelemede hem de bilgiye erişimi hızlandırmada kullanıldığını söyledi.

Slayttaki fikir (ekrandan, 02:05:00):

- Kalıbın karma değeri hesaplanır: `pat[0..M-1]`.
- Her $i$ için metindeki `txt[i..M+i-1]` penceresinin karma değeri hesaplanır.
- Kalıbın karma değeri pencerenin karma değerine eşitse gerçek eşleşme olup olmadığı karakter karakter kontrol edilir.

### 10.1 Slayttaki sayısal örnek

Modüler karma $R = 10$ ve $\text{hash}(s) = s \bmod 997$ ile yapılır; yani rakamlar bir ondalık sayı olarak okunur (ekrandan, 02:05:00).

- Kalıp `26535`: $26535 \bmod 997 = 613$.
- Metin: `3141592653589793`

| $i$ | pencere | $\bmod 997$ |
|---|---|---|
| 0 | 31415 | 508 |
| 1 | 14159 | 201 |
| 2 | 41592 | 715 |
| 3 | 15926 | 971 |
| 4 | 59265 | 442 |
| 5 | 92653 | 929 |
| 6 | 26535 | 613 (eşleşme, return $i = 6$) |

Değerler python ile doğrulandı.

> **Ders sonrası not:** Hoca anlatımda harflerin değerlerinin toplanıp modunun alındığından söz etti. Slayttaki örnekte toplama yapılmaz; pencere bir ondalık sayı olarak ($R = 10$ tabanında) okunur ve o sayının modu alınır.

### 10.2 Avantajı

Uzun bir kalıpta kalıbın büyük bölümü eşleşiyorsa kaba kuvvette her turda sonuna kadar karakter karşılaştırmak gerekir. Rabin-Karp'ta bunun yerine tek bir sayı karşılaştırılır. Tek bir karakter bile farklıysa üretilen değer büyük olasılıkla farklı olur; böylece $m-1$, $m-2$ karakteri boşuna karşılaştırmak gerekmez. Kalıp büyüse de karşılaştırma oranı artmaz; gruplar toplu halde karşılaştırılır. Kaba kuvvet karşılaştırması yalnız karma değerleri eşitse yapılır; amaç, aynı değerin gerçekten aynı karakterlerden mi yoksa tesadüfen başka bir karakter grubundan mı geldiğini anlamaktır.

> **Ek bilgi (derste anlatılmadı):** Pencere bir sağa kayarken yeni karma değeri baştan hesaplanmaz. Soldan çıkan rakamın katkısı çıkarılır, kalan değer $R$ ile çarpılır ve sağdan giren rakam eklenir (hepsi mod 997 altında). Bu "kayan karma" (rolling hash) her pencerenin karmasını sabit zamanda verir.

## 11. Algoritmaların Karşılaştırılması

Hoca, karşılaştırma tablolarının ayrıntısına girmeden Boyer-Moore'un özel bir durum yoksa genel olarak $n/m$ mertebesinde bir kazanç sağladığını söyledi. Diğer algoritmalar yaklaşık $n$ mertebesinde çalışırken Boyer-Moore'da aranan kalıp uzadıkça avantaj artar. Sınırları zorlayan en kötü durumlarda Boyer-Moore da büyük avantaj sağlayamayabilir. Rabin-Karp ile karşılaştırıldığında genel metin aramada Boyer-Moore'un farkı daha belirgindir; bu yüzden literatürde çok sık tercih edilir.

Başarım grafiği (zaman, saniye – kalıp uzunluğu $m = 2..20$) (ekrandan, 02:10:00):

- Naive (kaba kuvvet): yaklaşık 85-87 sn; kalıp boyundan bağımsız olarak çok uzun sürer.
- Shift-Or ve Knuth-Morris-Pratt: yaklaşık 38-41 sn civarında, kalıp boyundan neredeyse bağımsız; orta düzey.
- Simplified-Boyer-Moore ve Boyer-Moore: kısa kalıpta yavaş başlar, kalıp uzadıkça hızla düşer; $m = 20$'de yaklaşık 20 sn.
- Boyer-Moore-Horspool: en düşük eğri; $m = 20$'de yaklaşık 10 sn.

Hoca, Horspool'un küçük alfabelerde biraz daha iyi sonuç verdiğini hatırlattı. Grafiğin bazı kaynaklarla ters düştüğü nokta, Boyer-Moore'un Horspool'dan biraz daha düşük başarım göstermesidir. Bazı kaynaklar kalıp büyüdükçe Boyer-Moore'un daha avantajlı olduğunu yazar. Hoca bunu şöyle yorumladı: $m = 20$ civarında Boyer-Moore eğrisinin düşüşü hâlâ sürüyor; kalıp biraz daha büyürse Horspool'un altına inebilir. Her durumda Boyer-Moore ve Horspool kalıp uzadıkça oldukça avantajlı algoritmalardır.

## Örnek Sorular

### Soru 1: NEEDLE ne kadar kaydırılmalı? (ekrandan, 00:30:00)

Metinde `... T L E ...` bölümünün altında `NEEDLE` kalıbı var. Sağdan karşılaştırınca `E` ve `L` eşleşiyor, `T` ile `D` uyuşmuyor. Kalıp kaç sağa kaydırılmalı?

> **Çözüm (derste verildi):** Uyuşmayan karakter `T` kalıpta yoktur. Kalıbın hiçbir karakteri `T`'nin altına gelemez; kalıp tümüyle `T`'nin bir sağından başlayacak şekilde kaydırılır. `N`, `T`'nin bulunduğu konumun bir sonrasına gelir. (Ara adım eklendi: uyuşmazlık kalıbın 4. karakterinde olduğu için bu 4 konumluk kaydırmadır, $t_1(T) - k = 6 - 2 = 4$.)

### Soru 2: Kötü sembol kaydırması (ekrandan, 00:40:00)

`BARBER` kalıbı için metinde `... S E R ...` ve `... A E R ...` durumlarında kötü sembol kaydırması ne kadardır?

> **Çözüm (derste verildi):** İki durumda da `R` ve `E` eşleşir, $k = 2$. `S` için $d_1 = t_1(S) - 2 = 6 - 2 = 4$. `A` için $d_1 = t_1(A) - 2 = 4 - 2 = 2$.

### Soru 3: BAOBAB'ı Boyer-Moore ile arayın (ekrandan, 01:15:00 ve 01:25:00)

Metin `BESS_KNEW_ABOUT_BAOBABS`, kalıp `BAOBAB`. Kötü sembol ve iyi sonek tablolarını oluşturup aramayı adım adım yapın. Derste öğrencilere sırayla şu alt sorular soruldu: $t_1(A)$, $t_1(B)$, $t_1(C)$, $t_1(D)$, $t_1(O)$ nedir; $k = 1$ ve $k = 2$ için $d_2$ nedir; ilk hangi karakterler karşılaştırılır; ilk adımda $k$ ve $d_1$ nedir; hangi kaydırma seçilir?

> **Çözüm (derste verildi):** $t_1$: A=1, B=2, O=3, diğerleri 6. $d_2$: $k=1 \to 2$, $k = 2..5 \to 5$. Adım 1: `K`-`B` uyuşmaz, $k = 0$, $d = d_1 = 6$. Adım 2: $k = 2$, $d_1 = 6 - 2 = 4$, $d_2 = 5$, $d = 5$. Adım 3: $k = 1$, $d_1 = 6 - 1 = 5$, $d_2 = 2$, $d = 5$. Adım 4: `BAOBAB` metnin 16. indisinden (0'dan sayarak) başlayan konumda bulunur. Python ile doğrulandı.

### Soru 4: Rabin-Karp örneği (ekrandan, 02:05:00)

$\text{hash}(s) = s \bmod 997$ ve $R = 10$ ile `26535` kalıbını `3141592653589793` metninde arayın.

> **Çözüm (derste verildi):** Kalıp karması 613'tür. Pencere karmaları 508, 201, 715, 971, 442, 929, 613'tür; $i = 6$'da karma eşitlenir, karakter kontrolü de tuttuğu için 6 döndürülür.

## Dersin Toparlaması

Bu derste metin arama probleminin dört çözümü konuşuldu. Kaba kuvvet arama, kalıbı her konuma yerleştirip soldan sağa karşılaştırır ve uyuşmazlıkta bir kaydırır; en kötü durumda, özellikle tekrar eden metin ve kalıplarda, yaklaşık $M \cdot N$ karşılaştırma yapar. Boyer-Moore yalnız kalıbı ön işler, sağdan sola karşılaştırır ve iki tablo kullanır: kötü sembol kaydırması $d_1 = \max\{t_1(c) - k, 1\}$ ve iyi sonek kaydırması $d_2$. Eşleşme yoksa $d_1$, varsa ikisinin büyüğü kadar kaydırır. Horspool aynı fikri tek bir tabloyla, kalıbın son karakterinin hizasındaki metin karakterine bakarak basitleştirir. Rabin-Karp ise pencereleri karma değerleriyle toplu halde karşılaştırır ve yalnız karma eşitliğinde karakter kontrolü yapar.

Başarım grafiğinde kaba kuvvet en yavaş, KMP ve Shift-Or kalıp boyundan bağımsız orta düzeyde kaldı; Boyer-Moore ailesi kalıp uzadıkça belirgin şekilde hızlandı. Bu ders dönemin son konusuydu ve metin arama ile kapandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
