# Ders 14 Genişletilmiş Notu: Edit Distance (Levenshtein), En Uzun Ortak Altdizi (LCS) ve Vize Sorularının Çözümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Edit Distance: Tanım ve Kullanım Alanları
- 2. Neden Dinamik Programlama?
- 3. Edit Distance'ın Durumları ve Yineleme Bağıntısı
- 4. Örnek: MATHS ve ARTS
- 5. Örnek: HONDA ve HYUNDAI
- 6. Uzun Diziler İçin Bant (Eşik) Yöntemi
- 7. En Uzun Ortak Altdizi (LCS)
- 8. LCS Yineleme Bağıntısı ve Tablo Doldurma
- 9. LCS'yi Geri İzleme
- 10. Ders Sonu Soruları
- 11. Vize Sorularının Çözümü
- Örnek Sorular
- Dersin Toparlaması

## 1. Edit Distance: Tanım ve Kullanım Alanları

Bu derste dinamik programlamanın iki önemli konusu ele alındı: Levenshtein algoritmasıyla çözülen edit distance problemi ve en uzun ortak altdizi (longest common subsequence, LCS) problemi.

Edit distance aslında bir metriktir ve probleme adını veren de bu metriktir. İki dizi (string) arasındaki farkı ölçmek için kullanılan bir uzaklıktır; Levenshtein uzaklığı (Levenshtein distance) olarak da geçer. Ekrandaki tanım şöyledir: "The Levenshtein distance is a string metric for measuring difference between two sequences" (ekrandan, 00:10:00). Hoca bu uzaklığın 1950'li yıllarda Levenshtein tarafından ortaya konduğunu söyledi.

> **Ders sonrası not:** Hoca 1950'li yılları söyledi; Levenshtein uzaklığı büyük olasılıkla 1965-1966 yıllarında yayımlanmıştır.

İki dizi arasındaki uzaklık birçok problemde kullanılır:

- Yazım denetleyici (spell checker): yanlış yazılan bir kelimenin doğru alternatiflerini bulmak.
- İki belgenin birbirinden alıntı yapıp yapmadığını anlamak.
- Optik karakter tanıma (OCR) sistemlerinde, tanımadan sonra hata olup olmadığını tespit etmek ve hata varsa doğrusunun ne olması gerektiğini ortaya koymak.
- Kopya (duplicate) tespiti.

Bu bir optimizasyon problemidir: iki dizi arasındaki en küçük uzaklık aranır, yani uzaklık minimize edilir.

### 1.1 Uzaklığı etkileyen değişiklikler

Ekranda "sunny" kelimesi üzerinden üç durum gösterildi (ekrandan, 00:10:00). Hoca bunları birinci diziye göre anlattı:

- (1) "sunny" ve "sumny": bir harf yanlış yazılmış. Bu değişikliğe substitution ya da replacement denir.
- (2) "sunny" ve "suny": bir harf unutulmuş (deletion).
- (3) "sunny" ve "sunnyy": fazladan bir harf eklenmiş (insertion).

Bunların yanında bir de harfin iki dizide de birebir aynı olduğu durum vardır (s'ler, u'lar gibi). Bunlar iki dizinin uzaklığını etkileyen temel durumlardır. Ekranda ayrıca yazım denetleyicinin bir sözlük (dictionary) üzerinden "suny" gibi yanlış yazılmış bir kelimeyi "sunny" ile eşleştirdiği bir çizim de vardı (ekrandan, 00:10:00).

## 2. Neden Dinamik Programlama?

Edit distance özyinelemeli (recursive) olarak çözülebilir. Ama özyinelemeli çözüm ucuz değildir: hem fonksiyon çağrısı yükü (function call overhead) vardır hem de bazı işlemler tekrar tekrar yapılır. Bu yüzden, özyinelemeli çözülen birçok problemde olduğu gibi burada da dinamik programlama kullanılır.

Hoca şu genellemeyi yaptı: dinamik programlama büyük ölçüde özyinelemeli çözülebilen problemleri çözmek için kullanılır, ama her özyinelemeli problemin dinamik programlamayla çözülebileceği söylenemez. Alt problemlerin optimum çözümleri üst problemin optimum çözümünü bulmak için kullanılabiliyorsa, ek bellek (space complexity) harcamayı göze alarak dinamik programlama yaklaşımı kullanılabilir.

## 3. Edit Distance'ın Durumları ve Yineleme Bağıntısı

### 3.1 Aynı uzaklık, farklı hizalamalar

Ekranda dist(MATHS, ARTS) = 3 örneği iki farklı hizalamayla gösterildi (ekrandan, 00:10:00):

```text
Hizalama 1:            Hizalama 2:
  M A T H S              M A T H S
  _ A R T S              A R T _ S
  insert, kopya,         change, change, kopya,
  change, change,        insert, kopya
  kopya
```

- Hizalama 1: ARTS'in başına boşluk bırakılır. M harfi ARTS'e göre eklenmiştir (insert). A'lar aynıdır (copy). T/R değişmiştir (change). H/T değişmiştir (change). S'ler aynıdır. Toplam 3 değişiklik.
- Hizalama 2: ARTS'in T ile S arasına boşluk konur ve H'nin eklendiği varsayılır. M/A ve A/R değişmiştir, T'ler aynıdır, H eklenmiştir, S'ler aynıdır. Yine toplam 3.

Demek ki iki kelimenin uzaklığı farklı hizalamalarla aynı çıkabilir. Bizim için en küçük uzaklık önemli olduğu için ikisi de 3 verdiğinden cevap 3'tür.

### 3.2 Dört durum

İki dizi $X[1..m]$ (String1) ve $Y[1..n]$ (String2) olsun (ekrandan, 00:15:00). İki dizinin aynı boyda olması gerekmez.

Hoca iki sınırdan da söz etti. İki dizi arasındaki uzaklık en fazla uzun dizinin boyu kadar olabilir. Boylar farklıysa, bir kelime diğerinin içinde yer alabileceği için, uzun dizinin boyundan kısanın boyu çıkarılarak oluşabilecek en küçük uzaklık da hesaplanmış olur.

Ekrandaki dört durum şunlardır (ekrandan, 00:15:00 ve 00:20:00):

- (1) copy: $X[i] = Y[j]$. Harfler aynıdır, maliyet (cost) yoktur.
- (2) change: $X[i] \neq Y[j]$. Bir harf değişmiştir, maliyet 1'dir.
- (3) insert: $X[i]$ karşısında boşluk vardır (MATHS'in H'si ARTS'te karşılıksızdır).
- (4) delete: $Y[j]$ karşısında boşluk vardır (MA_S ile ARTS hizalamasındaki T).

Insert ve delete, hizalama yapılırken harfleri bir sağa bir sola kaydırarak, araya fazladan bir harf girmesinden doğan maliyeti hesaplamak için kullanılır. Change, insert ve delete'in üçü de uzaklığa 1 katkı yapar.

### 3.3 Başlangıç değerleri

Ekranda "Initialize" başlığıyla şu değerler yazıldı (ekrandan, 00:15:00):

$$ED[i,0] = i \ \text{(insert)}, \qquad ED[0,j] = j \ \text{(delete)}$$

Hiç harf yokken uzaklık 0'dır; bir başlangıç noktası gerektiği için matrisin sol üst köşesine 0 yazılır. Bir dizide hiç harf yokken diğer dizinin ilk $k$ harfiyle uzaklık $k$'dır: A gelince 1, R gelince 2, T gelince 3, S gelince 4. Aynı şey öbür dizi için aşağı doğru yapılır.

### 3.4 Yineleme bağıntısı

Ekrandaki dört case şöyledir (ekrandan, 00:20:00):

- Case 1 (copy): $ED[i,j] = ED[i-1,j-1]$
- Case 2 (change): $ED[i,j] = ED[i-1,j-1] + cost$
- Case 3 (insert): $ED[i,j] = ED[i-1,j] + cost$
- Case 4 (delete): $ED[i,j] = ED[i,j-1] + cost$

Copy durumunda önemli olan, bu harf katılmadan önceki durumun ne olduğudur. O durum bulunulan gözün bir önceki köşegeninde tutulur ve değer doğrudan aktarılır. Diğer üç durumun maliyeti aynıdır (1) ama temsil ettikleri hareket farklıdır:

- Köşegenden aşağı iniliyorsa bir değişiklik (change) olmuştur.
- Yukarıdan aşağı iniliyorsa bir insert olmuştur.
- Satırda soldan sağa ilerleniyorsa bir delete olmuştur.

Harfler farklıysa bu üç durum değerlendirilip en küçüğü alınır: değişiklik doğrudan bir harf değişikliği, bir harfin eklenmesi ya da bir harfin çıkarılması olabilir; hangisi en küçükse yola onunla devam edilir. Böylece bağıntı şu hale gelir (ara adım eklendi):

$$ED[i,j] = \begin{cases} ED[i-1,j-1] & X[i] = Y[j] \\ 1 + \min\{ED[i-1,j-1],\ ED[i-1,j],\ ED[i,j-1]\} & X[i] \neq Y[j] \end{cases}$$

## 4. Örnek: MATHS ve ARTS

Satırlara MATHS, sütunlara ARTS yazılır. Ekrandaki tablo şöyledir (ekrandan, 00:15:00 ve 00:20:00; python ile doğrulandı):

```text
      -  A  R  T  S
  -   0  1  2  3  4
  M   1  1  2  3  4
  A   2  1  2  3  4
  T   3  2  2  2  3
  H   4  3  3  3  3
  S   5  4  4  4  3
```

Hocanın adım adım doldurması:

- İlk satır ve ilk sütun başlangıç değerleridir (0, 1, 2, 3, 4 ve 0, 1, 2, 3, 4, 5).
- M satırı: elimizde yalnız M ve A olsaydı, harfler farklı olduğu için uzaklık 1 olurdu. Sonra A'nın yanına R gelir; R de M ile aynı değildir, uzaklık 2 olur. Bir tarafta M, öbür tarafta AR vardır; hiç eşleşme olmadığı için uzun dizinin boyu kadar uzaklık oluşur. Sonra T ve S gelir; M ile ARTS arasındaki uzaklık 4 olur.
- A satırı: MA ile A karşılaştırılır. A, A ile eşleşir; eşleşme varsa köşegendeki değer alınıp aşağı taşınır. Köşegende 1 vardı, 1 taşınır. MA'nın AR'ye uzaklığı 2, ART'ye 3, ARTS'e 4 olur.
- T satırı: T ile A eşleşmediği için üç komşunun en küçüğüne 1 eklenir; en küçük değer 1'dir, sonuç 2. MAT ile A arasındaki uzaklık 2'dir: A'lar eşleşir, M ve T fazladır. T ile R eşleşmez, en küçüğe 1 eklenir: 2. T ile T eşleşir; köşegendeki 2 doğrudan aşağı taşınır.
- Son göz S-S'dir. Eşleşme olduğu için köşegendeki 3 taşınır. Sonuç: dist(MATHS, ARTS) = 3.

## 5. Örnek: HONDA ve HYUNDAI

Hoca ilk bakışta bu iki kelimenin uzaklığının küçük olacağının düşünülmeyeceğini, kelimelerin birbirinden çok farklı görüneceğini söyledi. Oysa sonuç yalnız 3'tür. Satırlara HONDA, sütunlara HYUNDAI yazılır (ekrandan, 00:25:00; python ile doğrulandı):

```text
      -  H  Y  U  N  D  A  I
  -   0  1  2  3  4  5  6  7
  H   1  0  1  2  3  4  5  6
  O   2  1  1  2  3  4  5  6
  N   3  2  2  2  2  3  4  5
  D   4  3  3  3  3  2  3  4
  A   5  4  4  4  4  3  2  3
```

Adımlar:

- Hiç harf yokken uzaklık 0'dır. İlk satır 0'dan 7'ye, ilk sütun 0'dan 5'e artarak yazılır; bu, her durumda ilk adımda yapılan iştir.
- H satırı: H ile H eşleştiği için köşegendeki 0 aşağı taşınır. Sonra H ile Y karşılaştırılır, eşleşmez; komşular 2, 1, 0'dır, en küçüğü 0, üzerine 1: sonuç 1. Yani H ile HY arasındaki uzaklık 1'dir: Y eklenmiş ya da öbür taraftan bakılırsa bir harf silinmiş gibi durur. H ile U, N, D, A, I için de en küçüğe 1 eklenerek 2, 3, 4, 5, 6 elde edilir.
- O satırı: O, H ile eşit değildir; komşular 0, 1, 2'dir, en küçüğüne 1 eklenir: 1. O ile Y eşit değildir; köşegendeki 0'a 1 eklenince 1, diğerleri 2 olur; 1 alınır. Sonra O ile U, N, ... karşılaştırılır ve satır 6'ya kadar gider. Hoca minimumun hangi komşudan geldiğini tabloda ok ile işaretledi.
- N satırı: N, H ile eşit değildir; 1 + 1 = 2. Sonraki gözler de 2 olur. N ile N eşleştiği yerde, yukarı soldaki 2 aşağı taşınır. Sonra 3, 4, 5 diye devam eder.
- D satırı: D eşleşmediği yerlerde üç değerin en küçüğü alınır. D ile D eşleştiğinde köşegendeki 2 aşağı taşınır.
- A satırı: A ile A eşleştiğinde köşegendeki 2 taşınır (eşleşme olduğu için maliyet 0). Son göz A-I'dır; komşular 2, 3, 4'tür, en küçüğüne 1 eklenir: 3.

Sonuç: dist(HONDA, HYUNDAI) = 3. Ekrandaki hizalamaya göre (ekrandan, 00:25:00):

```text
H O _ N D A _
H Y U N D A I
```

O ile Y'nin yeri değişmiştir (change); U, HONDA'da yoktur; I da HONDA'ya göre fazladır. Hangi taraftan bakıldığına göre bunlar insert ya da delete olarak adlandırılır. Hoca ekranda bir yöne "delete", ötekine "insert" yazdıktan sonra, iki taraftan da bakınca aslında delete olması gerektiğini, HYUNDAI'den bakınca da durumun tersine döndüğünü söyledi.

Bu örnekte kelimeler parça parça, ilk harften itibaren karşılaştırıldı ve eşitlik olup olmamasına göre uzaklık hesaplandı. Kelimeler büyüdükçe hesap daha karmaşık hale gelir ve kullanılan bellek de artar.

## 6. Uzun Diziler İçin Bant (Eşik) Yöntemi

Hoca derste şu soruyu sordu: 20, 30, 40 harfli kelimeler ya da diziler karşılaştırılacaksa işi basitleştirmek ve karmaşıklığı azaltmak için ne yapılabilir?

Bir öğrenci, birinci dizinin ilk harfinin öbür dizide eşleştiği yeri bulup sonra ikinci harfle devam etmeyi önerdi. Hoca bunun da bir yaklaşım olduğunu söyledi, ama vurgulamak istediği nokta başkaydı.

Kelimeler büyüdükçe tablonun köşegeninin üst ve alt kısımlarında değerler köşegenden uzaklaştıkça artar (HONDA-HYUNDAI tablosunda 4, 5, 6 değerleri gibi) ve bu yapı kelimenin sonuna doğru büyür. Asıl ilgilenilmesi gereken bölge köşegenin çevresindeki banttır. Hoca ekranda köşegenin iki yanına iki çizgi çekerek bu bandı gösterdi (ekrandan, 00:30:00).

Bunun nedeni uygulamadır: yazım denetleyicide yanlış yazılmış bir kelimeye en yakın kelimeler aranır ve belli bir uzaklığın ötesindeki kelimelerle ilgilenilmez. 4, 5, 6 uzaklıktaki kelimeler zaten hedef değildir. Bu yüzden bir eşik (threshold) belirlenir. Örneğin eşik 2 ise, 2'den büyük değerlerin (3, 4, 5, 6, 7) olduğu kısımla artık ilgilenilmez. Böylece yalnız banttaki gözler hesaplanır ve karşılaştırma sayısı ciddi biçimde azalır.

> **Hocanın vurgusu:** Eşik uygulamak bellek (space) karmaşıklığını azaltmaz, ama zaman karmaşıklığında önemli bir kazanç sağlama potansiyeli vardır.

## 7. En Uzun Ortak Altdizi (LCS)

Edit distance minimizasyon problemiydi. LCS'de ise tersi bir amaç vardır: verilen iki dizide tekrar eden, birbiriyle örtüşen örüntüleri (pattern) bulmak. Bu bir maksimizasyon problemidir. Daha çok biyoenformatikte gen dizilimlerinde kullanılır; yazılım mühendisliğinde de yazılımların birbiriyle ne kadar örtüştüğünü anlamakta kullanılır.

### 7.1 Altdizi ve altdizgi farkı

Ekrandaki örnekte $X$ = ATCTGAT dizisi ve ikinci bir $Y$ dizisi verildi. <!-- BELİRSİZ: Y dizisi altyazıda okunmuyor, karelerde de görünmüyor --> Bu problemde, önceki problemden farklı olarak, araya giren başka harfler örüntüyü bozmaz. Örneğin $X$ ile $Y$ arasında TCTA uyumu vardır: $X$'te önce T, sonra C, sonra T gelir, G atlanır, sonra A gelir. $Y$'de de T gelir, G atlanır, C gelir, araya bir A girer, yine T ve yine A gelir.

Yani örüntünün kesintisiz olması gerekmez. Problem en uzun ortak altdizgi (longest common substring) olsaydı, araya giren harfler işi bozardı ve bunlar ortak örüntü sayılmazdı. Burada önemli olan, araya bir şey girse de aynı sırayla devam eden örüntüleri bulmaktır.

İki dizi arasında en uzun ortak altdizi tek olmak zorunda değildir; aynı boyda birden fazla altdizi olabilir. Aynı örnekte TGAT da bir alternatiftir. LCS'nin boyu 4'tür ama iki LCS vardır: TCTA ve TGAT.

### 7.2 KOZALAK örneği

Ekranda KOZALAK kelimesinin farklı altdizileri gösterildi (ekrandan, 00:35:00): KAL, KOL, KOLA ve KALK altdizidir. "AZ" ise altdizi değildir, çünkü kelimede Z, A'dan önce gelir. Altdizi, dizinin içinden bazı harfler çıkarılarak (atlanarak) elde edilebilecek bütün dizilere verilen addır.

### 7.3 Formül gösterimi

Ekranda tanım şöyle yazıldı (ekrandan, 00:35:00):

$$X = \langle x_1, x_2, \dots, x_m \rangle, \qquad Y = \langle y_1, y_2, \dots, y_n \rangle$$

Ortak altdizi $S = \langle s_1, s_2, \dots, s_k \rangle$ biçimindedir ve elemanları $s_{i_1}, s_{i_2}, \dots, s_{i_k}$ indisleri $i_1 < i_2 < \dots < i_k$ olacak şekilde seçilir; yani sıra korunur.

## 8. LCS Yineleme Bağıntısı ve Tablo Doldurma

### 8.1 Örnek tablo

Örnek diziler $X = \langle B,A,C,D,B \rangle$ ve $Y = \langle B,D,C,B \rangle$'dir (ekrandan, 00:35:00). Hoca önce tablonun nasıl doldurulmuş olabileceğini sordu. B harfi BDCB'nin ilk B'siyle eşleşir; eşleştiği için 1 yazılır. B, D ile ve C ile eşleşmez. B bir kez daha son B ile eşleşir; peki neden 2 değil de 1 yazılır?

**Soru:** B harfi son B ile de eşleştiği halde neden 2 değil 1 yazılıyor? **Cevap (bir öğrenci):** B zaten önceden alınmıştır; tek B yalnız bir kez eşleşebilir. Hoca bunu doğruladı: B harfi tek harf olduğu için öbür dizide 5 tane B olsa da yalnız 1 örtüşme olasılığı vardır, bu yüzden değer 1'dir.

Tablo şöyledir (python ile doğrulandı):

```text
      -  B  D  C  B
  -   0  0  0  0  0
  B   0  1  1  1  1
  A   0  1  1  1  1
  C   0  1  1  2  2
  D   0  1  2  2  2
  B   0  1  2  2  3
```

Edit distance'ta köşe 0 ile başlatılmış, diğer değerler 1'er artırılmıştı. Burada hem ilk satır hem ilk sütun 0'larla doldurulur: başlangıçta harf yoksa örtüşme olasılığı da yoktur ve değeri 0'dır. Örtüşme varsa mutlaka katkısı olacağı için 1 eklenir.

- BA satırında A'ya bakılır: A, B ile ve D ile eşleşmez; değer 1 kalır.
- BAC satırında C, C ile eşleştiği noktada önceden 1 olan değerin üzerine 1 eklenir: 2.
- Son gözde 3 elde edilir. Ekranda bu iki farklı yoldan gösterildi: BAC(D) ile BD(C) kısmından gelen 2 ve son B'lerin eşleşmesiyle +1 (ekrandan, 00:35:00). Bu değeri veren iki altdizi vardır: BCB ve BDB (hoca BDB'yi "Bursa, Diyarbakır, Bursa" diye okudu).

### 8.2 Üç işlem

Teknik olarak üç işlem vardır: ADD, SKIP X ve SKIP Y (ekrandan, 00:40:00).

- ADD: eşleşme varsa o harf ortak altdiziye eklenir.
- SKIP X ve SKIP Y: eşleşme yoksa harf $X$'te ya da $Y$'de atlanır.

Akılda yaparken de böyle ilerlenir: önce B'ler eşleşir. Sonra A alınır, öbür dizideki D, C, B gezilir, hepsi atlanır, eşleşme yoktur. Sonra BACDB'den C alınır; B'den sonra D atlanır ve C eşleşir, değer 1 artar. Eşleşme olmadığında atlayarak gidilecek iki olasılık vardır: $X$ dizisinde ya da $Y$ dizisinde bir harf atlamak.

### 8.3 Bağıntı

Önce sınırlar sıfırlanır (ekrandan, 00:40:00):

$$i = 0 \Rightarrow C[0,j] = 0, \qquad j = 0 \Rightarrow C[i,0] = 0$$

Bağıntı:

$$C[i,j] = \begin{cases} 0 & i = 0 \text{ ya da } j = 0 \\ C[i-1,j-1] + 1 & i,j > 0 \text{ ve } x_i = y_j \\ \max\{C[i-1,j],\ C[i,j-1]\} & i,j > 0 \text{ ve } x_i \neq y_j \end{cases}$$

Eşleşme varsa ($x_i = y_j$) köşegendeki değer en iyi değer olduğu için üzerine 1 eklenir. Eşleşme yoksa iki seçenek kalır: $X$'te bir harf atlanmışsa yukarıdan gelinir ($C[i-1,j]$, SKIP X), $Y$'de bir harf atlanmışsa soldan gelinir ($C[i,j-1]$, SKIP Y).

Hoca matris üzerinde tekrar ilerledi: B, B ile eşleştiği için köşegendeki değere 1 eklenip yazılır (ok köşegenden gelir). B, D ile eşleşmez; elde 0 ve 1 vardır, 1 büyük olduğu için soldaki 1 taşınır, yani D atlanır. C'de de eşleşme yoktur; yukarıdan 0, soldan 1 gelir, 1 taşınır. B ile B eşleşir, köşegene 1 eklenir. BAC satırında C, B ile eşleşmez, sol ve üstten büyük olan alınır; C, D ile eşleşmez, ikisi de 1 olduğu için 1 taşınır; C'ler eşleşince köşegene 1 eklenir.

## 9. LCS'yi Geri İzleme

LCS'nin kendisini bulmak için tabloda hangi taraftan gelindiği ok ile işaretlenir. Kağıt üzerinde bu kolaydır. Bilgisayarda ise ikinci bir matris ($B$) tanımlanır ve her gözün hangi gözden geldiği işaretlenir; sona ulaşıldığında bu işaretler takip edilerek birden fazla çözüm de bulunabilir.

Ekrandaki kod (ekrandan, 00:45:00 ve 00:50:00):

```text
while ((i != 0) && (j != 0)) {
    switch (B[i][j]) {
        case ADD:
            add x[i] to front of LCS;
            i--; j--;
            break;
        case SKIPX:
            i--;
            break;
        case SKIPY:
            j--;
            break;
    }
}
```

Tablo doldurulurken $x_i \neq y_j$ durumunda yön şöyle seçilir (ekrandan, 00:45:00):

```text
if C[i-1, j] >= C[i, j-1]
then  X[i] not in LCS,  B[i,j] = SKIPX  -> 1
else  B[i,j] = SKIPY  -> 2,  Y[j] not in LCS
```

Başlangıç noktası matrisin en alt sağ gözüdür, çünkü sonuca orada ulaşılmıştır. Hoca bunun önceki haftadaki knapsack problemine benzediğini hatırlattı: orada da hangi ürünlerin alındığını bulmak için köşeden başlanıyordu. ADD ise ilgili harf yeni LCS dizisinin önüne eklenir ve iki indis de birer azaltılır. SKIP X ise yukarı çıkılır ($i$ azaltılır, $j$'ye dokunulmaz). SKIP Y ise sola gidilir ($j$ bir azaltılır). SKIPX ve SKIPY için 1, 2 gibi sayısal değerler vermek kodlamayı kolaylaştırır.

Hoca bir uygulama örneği verdi: biyoenformatikte bir virüs varyantının tespitinde, kişiden elde edilen dizilimin bilinen varyantın dizilimiyle uyuşup uyuşmadığına bu tür bir kontrolle bakılır; eşleşme belli bir eşiğin üzerindeyse bulaşan virüsün hangi varyant olduğu böyle belirlenir. Hoca biyolojik ayrıntıların daha fazla olduğunu ama yaklaşımın bu olduğunu söyledi.

## 10. Ders Sonu Soruları

**Soru:** LCS'de iki dizide atlama yöntemi maksimum üzerinden ilerliyor. Bunun dışında başka bir ilerleme yöntemi var mı? **Cevap:** Yoktur. Eşleşme varsa zaten istenen durumdur. Eşleşme yoksa ya birinci dizide atlanarak (yukarıdan, $X$ atlanır) ya da ikinci dizide atlanarak (soldan, $Y$ atlanır) gelinmiştir. Örneğin B'ler eşleştikten sonra A gelir, üzerinde atlayarak gidildiğinde eşleşme yoktur; A ve D atlanınca C'ler eşleşir. Hangi yön daha yüksek değer taşıyorsa o alınır; yüksek değer dışında başka bir karşılaştırma yoktur. Amaç maksimize etmektir; alt problemin maksimumu üst problemin maksimumunu elde etmeyi sağlar.

**Soru:** Edit distance örneğinde de yolu bulmak için buradaki gibi ikinci bir matris tutuluyor mu? **Cevap:** Gerekmez. Matris tutmadan, oluşan değerler üzerinden hesap yaparak geriye gidilebilir. Bir gözdeki değerin hangi komşudan geldiği toplama-çıkarma ile bulunur: önce köşegen kontrol edilir (harfler eşitse köşegenden gelinmiştir). Köşegenden gelinmediyse üç komşu kontrol edilir. Örneğin HONDA-HYUNDAI tablosunun son gözünde 3 vardır; A ile I eşit olmadığı için köşegenden gelme ihtimali ortadan kalkar ve üç komşunun minimumu hangisiyse oradan gelinmiştir. Bu yüzden ikinci matris tutmak zorunlu değildir.

## 11. Vize Sorularının Çözümü

Aradan sonra iki hafta önce yapılan sınavın soruları ekranda çözüldü. Soruların metni ve çözümleri aşağıdaki "Örnek Sorular" bölümündedir. Hoca soruları sırayla şu konularda ele aldı: asimptotik gösterimler, aramanın en kötü durum karmaşıklıkları, linear probing'de silinen gözlerin işaretlenmesi, fonksiyonların büyüme derecelerinin karşılaştırılması, median-of-three ile Quicksort'un ilk turu, büyüme hızından girdi boyu hesabı, benzersizlik kontrolü, exhaustive search, linear probing ile stok tablosu ve Quickselect ile medyan bulma.

> **Hocanın vurgusu:** Quickselect ile medyan sorusunda asıl önemli olan kısım bölme (partition) fonksiyonu değil, kendini çağıran ama her iki tarafa birden inmeyen, yani böl ve yönet (divide and conquer) değil azalt ve yönet (decrease and conquer) biçiminde ilerleyen tasarımdır.

## Örnek Sorular

### Soru 1 (derste sözlü, 00:26:15)

Edit distance'ta kelimeler çok uzadığında (20, 30, 40 harf) işi basitleştirmek ve karmaşıklığı azaltmak için ne yapılabilir?

> **Cevap (derste verildi):** Bir eşik belirlenir ve yalnız köşegen çevresindeki bant hesaplanır; eşiğin üzerine çıkan gözlerle ilgilenilmez. Yazım denetimi gibi uygulamalarda uzak kelimeler zaten aday değildir. Zaman kazanılır, bellek azalmaz.

### Soru 2 (derste sözlü, 00:35:42)

$X$ = BACDB, $Y$ = BDCB için LCS tablosunda B satırında son B ile de eşleşme olduğu halde neden 2 değil 1 yazılır?

> **Cevap (derste verildi):** Tek bir B harfi yalnız bir kez eşleşebilir; öbür dizide kaç B olursa olsun örtüşme en fazla 1'dir.

### Soru 3 (ekrandan, 01:00:00)

İşlem karmaşıklığı $4n^2 - 7n + 1$ olarak hesaplanan bir algoritma için aşağıdakilerden hangi gösterim kullanılamaz?

a) Big-O($n^3$) b) Big-Theta($n^2$) c) Big-O($n^2$) d) Big-Omega($n$) e) Hepsi kullanılabilir

> **Çözüm (derste verildi):** $O(n^3)$ üst sınır olarak kullanılabilir, çünkü $n^3$, $n^2$'den büyüktür. $\Theta(n^2)$ kullanılabilir, çünkü aynı büyüme derecesindedir. $O(n^2)$ (küçük eşit anlamında) kullanılabilir. $\Omega(n)$ alt sınır olarak kullanılabilir, çünkü $n$, $n^2$'nin altındadır. Cevap: e) Hepsi kullanılabilir.

### Soru 4 (ekrandan, 01:00:00)

$N$ adet gerçel sayıdan oluşan bir dizide bir elemanın yerinin bulunması isteniyor. Bu işlemin aşağıdaki senaryolarda yapılması halinde en kötü durum karmaşıklıkları ne olur? <!-- BELİRSİZ: sorunun devamı ve senaryo listesi karede kesik; senaryolar altyazıdan alındı -->

> **Çözüm (derste verildi):** Sırasız dizi: $O(n)$. Sıralı dizi: ikili arama (binary search) ile $O(\log n)$. Sıralı bağlı liste: bütün liste tek tek gezilmek zorunda olduğu için $O(n)$. Hash tablosu: hoca $O(1)$ cevabını verdi.

> **Ders sonrası not:** Hoca hash tablosu için en kötü durumu $O(1)$ olarak verdi. Genel olarak çakışmalar yüzünden hash tablosunda aramanın en kötü durumu $O(n)$'dir; $O(1)$ ortalama ya da çakışmasız (ideal) durum içindir. Soru metni karede tam görünmediği için sorunun hangi varsayımı yaptığı belli değildir; beklenen cevap büyük olasılıkla ideal hash varsayımına dayanıyordu.

### Soru 5 (derste sözlü, 01:00:54)

Çakışma probleminin linear probing ile çözüldüğü bir hash tablosunda boş gözler, boş olma sebebine bağlı olarak EMPTY ya da DELETED olarak saklanıyor. Aşağıdaki ifadeler doğru mu? <!-- BELİRSİZ: ifadelerin tam metni karede görünmüyor; altyazıdan kuruldu --> I. $i$. adres DELETED ve $i+1$. adres EMPTY ise $i$. adres EMPTY olarak işaretlenebilir. II. $i$. adres DELETED ve $i+1$. adreste (probing ile) yerleşmiş bir eleman varsa $i$. adres EMPTY olarak işaretlenebilir. Seçenekler: a) I doğru, II yanlış; b) I yanlış, II doğru; c) Her ikisi de doğru; d) Her ikisi de yanlış.

> **Çözüm (derste verildi):** I doğrudur: kendisinden sonraki adres zaten EMPTY olduğu için arama orada duracaktır, bir sakınca yoktur. II yanlıştır: $i$. göz EMPTY yapılırsa arama orada durur ve $i+1$'e yerleşmiş elemana ulaşma şansı ortadan kalkar. Cevap: I doğru, II yanlış.

### Soru 6 (ekrandan, 01:05:00)

Aşağıda verilen $f(n)$ ve $g(n)$ fonksiyonları için 1. sütunu doldurunuz ($O$, $\Theta$ ya da $\Omega$). Eğer aynı anda iki şart sağlanıyorsa en uygun olanı yazınız. Örnek: $f(n) = \Omega(g(n))$ ise 1. sütuna $\Omega$ yazınız.

```text
 O/Θ/Ω |  f(n)    |  g(n)
-------+----------+-----------
   ?   |  n^3     |  n^2
   ?   |  2^(n+1) |  2^n
   ?   |  1       |  2 + sin n
   ?   |  log(n)  |  log(n^2)
   ?   |  n!      |  (n+1)!
```

> **Çözüm (derste verildi, cevaplar ekrandan):** $n^3 = \Omega(n^2)$, çünkü $n^2$ daha küçüktür. $2^{n+1} = 2 \cdot 2^n$ olduğu için aynı büyüme derecesindedir: $\Theta$. $\sin n$ en fazla 1 olduğundan $2 + \sin n$ sabit bir değerdir, $n$'e bağlı değildir; 1 ile aynı derecededir: $\Theta$. $\log(n^2) = 2\log n$ olduğundan $\Theta$. $(n+1)! = (n+1) \cdot n!$ olduğu için $n! = O((n+1)!)$.

### Soru 7 (ekrandan, 01:05:00)

4, 8, 1, 2, 9, 5, 6, 3, 7 dizisini küçükten büyüğe sıralamak için Quicksort, pivot seçimi için Median-of-Three yaklaşımı kullanıldığı bilindiğine göre ilk adımda pivot ...... seçilir, ilk tur tamamlandığında dizi ...... şeklinde sıralanır.

> **Çözüm (derste verildi):** Median-of-Three, dizinin ilk, son ve ortadaki gözlerindeki elemanların medyanını alır: 4, 9, 7'nin medyanı 7'dir, pivot 7. Pivotun soluna küçükler, sağına büyükler gelecek şekilde ilk tur tamamlanınca dizi 4, 3, 1, 2, 6, 5, 7, 8, 9 olur. (İki uçtan ilerleyen Hoare tarzı bölmeyle python'da kontrol edildi: 8 ile 3, 9 ile 6 yer değiştirir, sonra pivot 7 yerine konur.)

### Soru 8 (ekrandan, 01:05:00)

$C(n) = \frac{1}{3}n^3 + 100n^2$ karmaşıklığa sahip bir algoritmanın çalışma süresi $n$ eleman için $t$ ise algoritmanın $t/512$ sürede tamamlanması için input sayısı yaklaşık ne olmalıdır?

> **Çözüm (derste verildi):** "Yaklaşık" dendiği için karmaşıklık baskın terim $n^3$ ile ifade edilir. Süre 512'de birine düştüyse $(n'/n)^3 = 1/512$, yani $n'/n = 1/8$. Cevap: $n/8$.

### Soru 9 (ekrandan, 01:05:00)

Sırasız bir dizide brute-force yaklaşımla elemanların benzersiz (unique) olup olmadığını bulmak ...... karmaşıklık ile hesaplanır. Öte yandan iyileştirilmiş bir çözümde karmaşıklık ...... düzeyine indirgenebilir.

> **Çözüm (derste verildi):** Brute-force'ta her eleman kendisinden sonraki elemanlarla karşılaştırılır: $O(n^2)$. İyileştirilmiş çözümde dizi önce sıralanır ($O(n \log n)$), sonra yan yana elemanlar kontrol edilir ($O(n)$); toplam $O(n \log n + n) = O(n \log n)$.

> Hoca özel bir durumu da anlattı: bir sayaç (counter) dizisiyle karmaşıklık $O(n)$'e indirilebilir. Başta bütün sayaç dizisi 0'dır. Gelen eleman 5 ise 5. göze gidilir; göz 0 ise 1 yapılır. Aynı değer yeniden gelirse göz artık 0 olmadığı için elemanın benzersiz olmadığı anlaşılır. Bu yaklaşım ek (yedek) bir dizi gerektirir.

### Soru 10 (ekrandan, 01:05:00)

Bir sınıflandırma problemi için tüm özniteliklerden en başarılı sonucu veren özniteliklerin belirlenmesi isteniyor. Öznitelik sayısının $d$ olduğu bilindiğine göre en iyi sonucu veren öznitelik grubunu bulmak için Exhaustive Search yaklaşımı kullanılırsa karmaşıklık ...... olur.

> **Çözüm (derste verildi):** Bütün olasılıklar değerlendirilir. $d$ öznitelik varsa $2^d$ alt küme vardır; boş küme çıkarılınca $2^d - 1$ kombinasyon kalır. Karmaşıklık $O(2^d)$'dir.

### Soru 11 (ekrandan, 01:10:00)

Bir mağazanın stoğunda bulunan malların kodları ve miktarları, malın kod bilgisine göre çakışma probleminin linear probing ile çözüldüğü $M$ uzunluklu bir hash tablosunda tutuluyor. Stoğa mal giriş ve çıkışı yapılmak istendiğinde giriş bilgisi olarak malın kodu ve işlem miktarı (mal geldi ise miktar pozitif, mal çıktı ise negatif sayı olarak) veriliyor. Örneğin kod: 12345 ve miktar: -9 girişleri 12345 adlı ürünün 9 adedinin stoktan çıktığını gösteriyor. Giriş bilgisi olarak bir ürünün kod ve işlem miktarı bilgilerini alıp hash tablosunu aşağıdaki durumlara göre güncelleyen algoritmanın akış diyagramını çiziniz:

- Kodu verilen mal hash tablosunda yoksa:
  - İşlem miktarı pozitif sayı ise bu kodlu ürünü hash tablosuna ekleyiniz.
  - İşlem miktarı negatif sayı ise uyarı veriniz.
- Kodu verilen mal hash tablosunda varsa:
  - İşlem miktarı pozitif sayı ise bu miktarı mevcuda ekleyiniz.
  - İşlem miktarı negatif sayı ise bu miktarı mevcuttan çıkarttığınızda eğer stoktaki miktar yeterli ise işlemi yapınız, eğer miktar negatif oluyorsa uyarı veriniz ve işlemi yapmayınız.

Not: Kod ve miktar bilgilerini hash tablosunda struct olarak saklayınız.

> **Çözüm (derste verildi, akış metin olarak):** Derste gösterilen linear probing algoritmasının aynısıdır. Hoca çözümün adımlarını şöyle anlattı:

```text
adr <- h(kod)
while (tablo[adr] boş değil ve tablo[adr].kod != kod)
    adr <- (adr + 1) mod M          // null görene kadar bir artırarak ara
if (tablo[adr] boş)                 // ürün tabloda yok
    if (miktar > 0) tablo[adr] <- {kod, miktar}   // ilk boş (empty) göze ekle
    else uyarı ver
else                                // ürün tabloda var
    if (miktar > 0) tablo[adr].miktar += miktar
    else if (tablo[adr].miktar + miktar >= 0)
        tablo[adr].miktar += miktar  // ör. stok 10, gelen -9 -> 1
    else uyarı ver, işlemi yapma
```

### Soru 12 (ekrandan, 01:10:00)

Elemanlarının sırada olmadığı bilinen $N$ elemanlı bir dizinin medyanını, diziyi tam sıralamadan Quicksort algoritmasına benzer bir yaklaşımla bulan algoritmaya ait ana programı ve bu işlem için kullanılan fonksiyonların kodunu yazınız. Örneğin 1, 5, 2, 3, 4 dizisinin medyanı 3'tür. Soru metnindeki kodun ana programı şöyledir (ekrandan, 01:10:00):

```c
int main()
{
    int arr[] = { 12, 3, 5, 7, 4, 19, 26 };
    int n = sizeof(arr) / sizeof(arr[0]);
    mid = N/2;
    Quickselect(arr, 1, n, mid);
    return 0;
}
```

<!-- BELİRSİZ: hoca ikinci örnekte medyanın 8 olduğunu söyledi; karedeki dizinin medyanı 7'dir, sorudaki ikinci örnek dizi karede görünmüyor -->

> **Çözüm (derste verildi, anlatım):** Bölme (partition) algoritması Quicksort'takiyle aynıdır; hangi bölme türünün kullanıldığı çok önemli değildir. Örneğin 1, 5, 2, 3, 4 dizisinde en sağdaki eleman 4 pivot seçilir. Bütün elemanlar 4'ten küçük mü büyük mü diye kontrol edilir; küçükler sola, büyükler sağa konur ve küçükler sayılır. Bölmeden dönen pivot konumu dizinin eleman sayısının yarısına eşitse medyan bulunmuştur. Değilse, medyanın kaldığı tarafta (kalan elemanların çok olduğu tarafta) işleme devam edilir: yeni bir pivot seçilir, aynı sayım yapılır. Quicksort'ta işlem iki tarafta da sürerken burada yalnız bir tarafta sürer.

> **Çözüm (kod derste yazılmadı; ajan tarafından yazıldı, `gcc -Wall` ile derlenip denendi):** Aşağıdaki kod 0 tabanlı indis kullanır ve Lomuto bölmesiyle çalışır. 1, 5, 2, 3, 4 için 3; 12, 3, 5, 7, 4, 19, 26 için 7 yazdırır.

```c
#include <stdio.h>

static void swap(int *a, int *b) { int t = *a; *a = *b; *b = t; }

/* Lomuto bölmesi: pivot en sağdaki eleman; pivotun son konumunu döndürür */
static int partition(int arr[], int lo, int hi) {
    int pivot = arr[hi], i = lo - 1;
    for (int j = lo; j < hi; j++)
        if (arr[j] < pivot) swap(&arr[++i], &arr[j]);
    swap(&arr[i + 1], &arr[hi]);
    return i + 1;
}

/* k. sıradaki (0 tabanlı) elemanı bulur; yalnız tek tarafa iner */
static int quickselect(int arr[], int lo, int hi, int k) {
    while (lo <= hi) {
        int p = partition(arr, lo, hi);
        if (p == k) return arr[p];
        if (k < p) hi = p - 1; else lo = p + 1;
    }
    return -1;
}

int main(void) {
    int a1[] = {1, 5, 2, 3, 4};
    int a2[] = {12, 3, 5, 7, 4, 19, 26};
    int n1 = sizeof(a1) / sizeof(a1[0]), n2 = sizeof(a2) / sizeof(a2[0]);
    printf("%d\n", quickselect(a1, 0, n1 - 1, n1 / 2));
    printf("%d\n", quickselect(a2, 0, n2 - 1, n2 / 2));
    return 0;
}
```

## Dersin Toparlaması

Bu derste dinamik programlamanın iki dizi problemi işlendi. Edit distance (Levenshtein uzaklığı), bir diziyi diğerine çevirmek için gereken en az copy dışı işlem (change, insert, delete) sayısını bulan bir minimizasyon problemidir. Tablo ilk satır ve sütunda 0, 1, 2, ... ile başlatılır; harfler eşitse köşegen değeri taşınır, değilse üç komşunun en küçüğüne 1 eklenir. MATHS-ARTS ve HONDA-HYUNDAI örneklerinde uzaklık 3 bulundu. Uzun dizilerde yalnız köşegen çevresindeki bandı bir eşikle hesaplamak zamanı azaltır. LCS ise sırayı koruyan ama ardışık olması gerekmeyen en uzun ortak örüntüyü arayan bir maksimizasyon problemidir: sınırlar 0'dır, eşleşmede köşegen + 1, eşleşmemede üst ve soldaki değerin büyüğü alınır. LCS'nin kendisi bir yön matrisiyle sağ alt gözden geriye gidilerek bulunur; edit distance'ta ise yön matrisi tutmadan da geri izleme yapılabilir.

Dersin ikinci bölümünde vize soruları çözüldü: asimptotik gösterimler, arama karmaşıklıkları, linear probing'de silme işaretleri, büyüme derecesi karşılaştırmaları, median-of-three Quicksort, girdi boyu hesabı, benzersizlik kontrolü, exhaustive search, linear probing ile stok tablosu ve Quickselect ile medyan bulma.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
