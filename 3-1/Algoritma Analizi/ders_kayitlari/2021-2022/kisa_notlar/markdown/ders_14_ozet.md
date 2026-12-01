# Ders 14 Çalışma Özeti

## Genel Konular

- Edit distance (Levenshtein uzaklığı)
  - İki dizi (string) arasındaki farkı ölçen bir metriktir: bir diziyi diğerine çevirmek için gereken en az harf işlemi sayısı (ekrandan, 00:10:00).
  - Kullanım alanları: yazım denetleyici (spell checker) ile yanlış yazılan kelimeye en yakın doğru kelimeleri bulmak, iki belgenin birbirinden alıntı yapıp yapmadığını anlamak, OCR (optik karakter tanıma) sonrası hataları tespit edip düzeltmek, kopya (duplicate) tespiti.
  - Uzaklığı etkileyen üç temel değişiklik ekranda "sunny" örnekleriyle gösterildi: "sumny" (bir harf değişmiş: substitution/replacement), "suny" (bir harf silinmiş: deletion), "sunnyy" (bir harf eklenmiş: insertion) (ekrandan, 00:10:00).
  - Özyinelemeli çözüm mümkündür ama fonksiyon çağrısı yükü ve aynı alt problemlerin tekrar hesaplanması yüzünden pahalıdır; dinamik programlama bu yüzden kullanılır.
  - İki dizinin boyu aynı olmak zorunda değildir. Uzaklık en fazla uzun dizinin boyu kadar olabilir; boylar farklıysa uzaklık en az boy farkı kadardır.
- Edit distance'ın dört durumu ve maliyetleri (ekrandan, 00:15:00 ve 00:20:00)
  - Dizi 1: $X[1..m]$, dizi 2: $Y[1..n]$.
  - (1) copy: $X[i] = Y[j]$, maliyet yok.
  - (2) change: $X[i] \neq Y[j]$, maliyet 1.
  - (3) insert ve (4) delete: hizalama (alignment) sırasında araya fazladan harf girmesi ya da bir harfin çıkması, her biri maliyet 1.
  - Başlangıç: $ED[i,0] = i$ (insert), $ED[0,j] = j$ (delete), sol üst köşe 0.
- Edit distance yineleme bağıntısı (ekrandan, 00:20:00)
  - Case 1 (copy): $ED[i,j] = ED[i-1,j-1]$.
  - Case 2 (change): $ED[i,j] = ED[i-1,j-1] + cost$.
  - Case 3 (insert): $ED[i,j] = ED[i-1,j] + cost$.
  - Case 4 (delete): $ED[i,j] = ED[i,j-1] + cost$.
  - Harfler eşitse köşegen değeri aynen alınır; değilse üç komşunun en küçüğüne 1 eklenir:

    $$ED[i,j] = \begin{cases} ED[i-1,j-1] & X[i] = Y[j] \\ 1 + \min\{ED[i-1,j-1],\ ED[i-1,j],\ ED[i,j-1]\} & X[i] \neq Y[j] \end{cases}$$

  - Tabloda köşegenden inmek değişiklik, yukarıdan aşağı inmek insert, soldan sağa ilerlemek delete anlamına gelir.
- Örnek: dist(MATHS, ARTS) = 3 (ekrandan, 00:15:00)
  - İki farklı hizalamayla da sonuç 3 çıkar: M eklenmiş, A kopya, R/T ve T/H değişmiş, S kopya; ya da M/A ve A/R değişmiş, H eklenmiş. En küçük uzaklık alındığı için cevap 3'tür.
- Örnek: dist(HONDA, HYUNDAI) = 3 (ekrandan, 00:25:00)
  - Kelimeler çok farklı görünse de uzaklık yalnız 3'tür: O/Y değişimi, U'nun çıkması, I'nın eklenmesi (bakılan yöne göre insert ya da delete).
- Bant (threshold) ile hızlandırma (ekrandan, 00:30:00)
  - Uzun dizilerde köşegenden uzaklaştıkça değerler büyür. Yazım denetimi gibi uygulamalarda belli bir uzaklığın ötesindeki kelimelerle ilgilenilmez.
  - Bir eşik (ör. 2) seçilip yalnız köşegen çevresindeki bant hesaplanırsa zaman karmaşıklığında önemli kazanç olur; tablo boyutu (space) azalmaz.
- En uzun ortak altdizi (Longest Common Subsequence, LCS)
  - Edit distance bir minimizasyon, LCS bir maksimizasyon problemidir: iki dizide ortak olan en uzun örüntü aranır.
  - Biyoenformatikte gen dizilimlerinin karşılaştırılmasında, yazılım mühendisliğinde kodların ne kadar örtüştüğünü anlamakta kullanılır.
  - Altdizide (subsequence) harfler sırayı korur ama ardışık olmak zorunda değildir; araya giren harfler örüntüyü bozmaz. Ardışıklık şartı olsaydı problem en uzun ortak altdizgi (longest common substring) olurdu.
  - Aynı uzunlukta birden fazla LCS olabilir: ATCTGAT ve ikinci dizi için LCS uzunluğu 4, iki farklı LCS var: TCTA ve TGAT. <!-- BELİRSİZ: ikinci dizi altyazıda okunmuyor ve karelerde görünmüyor -->
  - KOZALAK kelimesinin altdizileri: KAL, KOL, KOLA, KALK; "AZ" altdizi değildir (sıra bozulur) (ekrandan, 00:35:00).
  - Tanım: $X = \langle x_1, \dots, x_m \rangle$, $Y = \langle y_1, \dots, y_n \rangle$; ortak altdizi $S = \langle s_1, \dots, s_k \rangle$ indisleri $i_1 < i_2 < \dots < i_k$ olacak biçimde seçilir (ekrandan, 00:35:00).
- LCS yineleme bağıntısı (ekrandan, 00:40:00)

  $$C[i,j] = \begin{cases} 0 & i = 0 \text{ ya da } j = 0 \\ C[i-1,j-1] + 1 & i,j > 0,\ x_i = y_j \\ \max\{C[i-1,j],\ C[i,j-1]\} & i,j > 0,\ x_i \neq y_j \end{cases}$$

  - Üç işlem: ADD (eşleşen harfi LCS'ye ekle, köşegen + 1), SKIP X (yukarıdan gel), SKIP Y (soldan gel).
- Örnek: $X = \langle B,A,C,D,B \rangle$, $Y = \langle B,D,C,B \rangle$ (ekrandan, 00:35:00)
  - İlk satır ve sütun 0. Tablonun son gözü 3; LCS uzunluğu 3 ve iki çözüm var: BCB ve BDB.
- LCS'yi geri izleme (ekrandan, 00:45:00)
  - Hangi gözden gelindiği ikinci bir $B$ matrisinde tutulur (ADD, SKIPX = 1, SKIPY = 2).
  - Sağ alt gözden başlanır; ADD ise $x_i$ LCS'nin önüne eklenir ve $i$, $j$ birer azaltılır; SKIPX ise $i$ azaltılır (yukarı), SKIPY ise $j$ azaltılır (sola). Döngü $i \neq 0$ ve $j \neq 0$ olduğu sürece sürer.
- Vize sorularının çözümü
  - Asimptotik gösterimler, arama karmaşıklıkları, linear probing'de silme, $f(n)$-$g(n)$ karşılaştırma tablosu, median-of-three Quicksort, büyüme hızından girdi boyu hesabı, benzersizlik kontrolü, exhaustive search, linear probing ile stok tablosu ve Quickselect ile medyan bulma soruları çözüldü (ekrandan, 01:00:00 - 01:15:00). Ayrıntı genişletilmiş nottadır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dinamik programlama çoğunlukla özyinelemeli çözülebilen problemlere uygulanır ama her özyinelemeli problem DP ile çözülemez.
  - Şart: alt problemlerin optimum çözümleri üst problemin optimum çözümünü bulmakta kullanılabilmeli. Karşılığında tablo için ek bellek (space) harcanır.
- Edit distance'ta eşik ile bant hesabı yapmak zamanı ciddi azaltır.
  - Yazım denetleyicide 6-7 uzaklıktaki kelimeler zaten aday değildir.
- LCS'de eşleşme yoksa yukarıdan ya da soldan gelen değerlerden büyük olan alınır; başka bir karşılaştırma yoktur.
  - Amaç maksimizasyondur; alt problemin maksimumu üst problemin maksimumunu verir.
- Edit distance'ta yolu bulmak için ikinci matris şart değildir.
  - Harfler eşitse köşegenden gelinmiştir; değilse üç komşudan, değeri bir eksik olan (en küçük) komşudan gelinmiştir.
- Quickselect ile medyan sorusunda asıl önemli olan, yalnız tek tarafa inen azalt ve yönet (decrease and conquer) tasarımıdır; her iki tarafa inmek böl ve yönettir.

## Kısa Tekrar Notları

- Edit distance: copy (0), change (1), insert (1), delete (1); eşitse köşegen, değilse $1 + \min$(köşegen, üst, sol).
- İlk satır $0..n$, ilk sütun $0..m$ diye doldurulur.
- dist(MATHS, ARTS) = 3, dist(HONDA, HYUNDAI) = 3.
- Eşik ile yalnız köşegen bandı hesaplanır: zaman azalır, bellek azalmaz.
- LCS: ilk satır ve sütun 0; eşitse köşegen + 1, değilse $\max$(üst, sol).
- LCS(BACDB, BDCB) = 3: BCB ya da BDB.
- Altdizide sıra korunur ama ardışıklık gerekmez; substring'de ardışıklık gerekir.
- LCS'yi geri izlemek için yön matrisi tutulur ve sağ alttan geriye gidilir (knapsack'teki seçilen nesneleri bulmaya benzer).
- Edit distance'ta geri izleme yön matrisi olmadan da yapılabilir.
- Median-of-three: ilk, orta ve son elemanın medyanı pivot olur.
- Quickselect: bölmeden sonra pivot konumu $n/2$ ise medyan bulunmuştur; değilse yalnız medyanın bulunduğu taraf işlenir.

## Detaylı Açıklamalar

- **Edit distance tablosunun doldurulması.** İki dizi bir matrisin satır ve sütunlarına yerleştirilir. Hiç harf yokken uzaklık 0'dır; bu yüzden sol üst köşeye 0 yazılır. Bir dizide hiç harf yokken diğer dizinin ilk $k$ harfine uzaklık $k$'dır; ilk satır ve ilk sütun böyle 0, 1, 2, ... diye dolar. Sonra her göz için harfler karşılaştırılır. Eşitse maliyet yoktur ve köşegendeki değer aşağı taşınır. Eşit değilse sol, üst ve köşegendeki üç değerin en küçüğüne 1 eklenir. Sağ alt göz iki dizinin uzaklığıdır.
- **MATHS ve ARTS tablosu** (satırlar MATHS, sütunlar ARTS; ekrandan, 00:15:00, python ile doğrulandı):

  ```text
        -  A  R  T  S
    -   0  1  2  3  4
    M   1  1  2  3  4
    A   2  1  2  3  4
    T   3  2  2  2  3
    H   4  3  3  3  3
    S   5  4  4  4  3
  ```

  Örneğin M-A gözünde harfler farklıdır, komşular 0, 1, 1'dir; en küçüğü 0, üzerine 1 eklenir: 1. A-A gözünde harfler eşittir; köşegendeki 1 aşağı taşınır. T-T gözünde eşleşme olduğu için köşegendeki 2 taşınır. Sonuç 3'tür.
- **HONDA ve HYUNDAI tablosu** (satırlar HONDA, sütunlar HYUNDAI; ekrandan, 00:25:00, python ile doğrulandı):

  ```text
        -  H  Y  U  N  D  A  I
    -   0  1  2  3  4  5  6  7
    H   1  0  1  2  3  4  5  6
    O   2  1  1  2  3  4  5  6
    N   3  2  2  2  2  3  4  5
    D   4  3  3  3  3  2  3  4
    A   5  4  4  4  4  3  2  3
  ```

  H-H eşleşir, köşegendeki 0 taşınır. N-N gözünde yukarı-soldaki 2 taşınır; D-D ve A-A gözlerinde de köşegen değeri (2) taşınır. Son göz A-I farklıdır; komşular 2, 3, 4'tür, en küçüğüne 1 eklenir: 3.
- **Bant yöntemi.** Uzun dizilerde tablonun köşegenden uzak kısımları hızla büyür (4, 5, 6, ...). Bir eşik seçilip eşiğin üstüne çıkan gözlerle ilgilenilmezse yalnız köşegen çevresindeki bant hesaplanır. Bu, karşılaştırma sayısını ciddi azaltır.
- **LCS tablosu** ($X$ = BACDB satırlar, $Y$ = BDCB sütunlar; ekrandan, 00:35:00, python ile doğrulandı):

  ```text
        -  B  D  C  B
    -   0  0  0  0  0
    B   0  1  1  1  1
    A   0  1  1  1  1
    C   0  1  1  2  2
    D   0  1  2  2  2
    B   0  1  2  2  3
  ```

  Tek harfli B dizisi ile BDCB arasında, ikinci dizide kaç B olursa olsun, en fazla 1 eşleşme olabilir; bu yüzden B satırı 1 1 1 1'dir. Eşleşme varsa köşegen + 1, yoksa üst ve soldaki değerin büyüğü alınır. Son göz 3'tür.
- **LCS geri izleme kodu** (ekrandan, 00:45:00 ve 00:50:00; ekrandaki yarı kod):

  ```text
  while ((i != 0) && (j != 0)) {
      switch (B[i][j]) {
          case ADD:   add x[i] to front of LCS; i--; j--; break;
          case SKIPX: i--; break;
          case SKIPY: j--; break;
      }
  }
  ```

  Tablo doldurulurken $x_i \neq y_j$ ve $C[i-1,j] \geq C[i,j-1]$ ise $x_i$ LCS'de değildir, $B[i,j] = $ SKIPX (1); değilse $B[i,j] = $ SKIPY (2), $y_j$ LCS'de değildir.
- **Uygulama.** LCS, biyoenformatikte bir dizilimin bilinen bir varyantla eşleşip eşleşmediğini anlamakta kullanılır; eşleşme belli bir eşiğin üstündeyse dizilimin o varyanta ait olduğu söylenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
