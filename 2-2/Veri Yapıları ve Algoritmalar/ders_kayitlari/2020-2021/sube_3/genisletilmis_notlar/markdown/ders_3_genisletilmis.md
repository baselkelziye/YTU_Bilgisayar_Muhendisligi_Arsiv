# Ders 3 Genişletilmiş Notu: Insertion Sort, Asal Sayı Bulma, Eratosthenes'in Eleği, Binary Search ve Algoritma Analizine Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Derslerin Kısa Tekrarı
- 2. Insertion Sort (Eklemeli Sıralama)
- 3. Insertion Sort'un Diğer Basit Sıralamalarla Karşılaştırılması
- 4. Bir Sayının Asal Olup Olmadığını Bulma
- 5. 1'den N'e Kadar Asal Sayılar: Eratosthenes'in Eleği
- 6. Asal Sayıların Kullanım Alanları
- 7. Arama Algoritmaları ve Binary Search
- 8. Bu Haftaların Amacı ve Veri Yapısı Kavramı
- 9. Algoritma Analizine Giriş
- 10. Bağlı Listeye Kısa Bir Bakış
- Örnek Sorular

## 1. Önceki Derslerin Kısa Tekrarı

Önceki derslerde dersin kapsamı tanıtılmış, ardından sıralama algoritmalarına başlanmıştı. Selection sort ve bubble sort görülmüş, bubble sort'un iyileştirilmiş sürümü birlikte kurulmuştu. Uygulama saatinde bir arama algoritması (linear search) ele alınmış, dizinin sıralı olup olmamasının algoritmanın davranışını belirlediği söylenmişti. Worst case, best case ve average case kavramlarından, ayrıca algoritma analizinde zaman karmaşıklığı (time complexity) ve bellek karmaşıklığı (space complexity) kavramlarından bahsedilmişti. Bu derste insertion sort ile devam edildi.

## 2. Insertion Sort (Eklemeli Sıralama)

### 2.1 Kart dizme benzetmesi

Hoca insertion sort'u kart oyunuyla anlattı. Kart oynayan biri elindeki kartları dizerken her kartı olması gereken yere yerleştirir. Elde 3, 2, 1, 4, 5, 8, 6 kartları varsa önce 1 alınıp başa konur, sonra 2 alınıp yerine konur ve böyle devam edilir (ekrandan, 00:15:00). Insertion sort'un mantığı da budur: her turda bir eleman ele alınır ve solundaki sıralı kısımda olması gereken yere yerleştirilir. Hoca bunu okey tahtasında taş dizmeye de benzetti.

Bir öğrenci önce "her seferinde minimumu bulup yerine koymak" diye cevap verdi. Hoca bunun selection sort olduğunu belirtti. Başka bir öğrenci doğru mantığı anlattı: dizinin ikinci elemanından başlanır, geriye doğru bakılır ve bir önceki eleman büyükse kaydırılır.

### 2.2 Adım adım örnek

Dizi (indisler 0-6) (ekrandan, 00:15:00):

```text
Başlangıç : 5 1 4 3 2 7 6
1. tur    : 1 5 4 3 2 7 6
2. tur    : 1 4 5 3 2 7 6
3. tur    : 1 4 3 5 2 7 6
            1 3 4 5 2 7 6
4. tur    : 1 3 4 2 5 7 6
            1 3 2 4 5 7 6
            1 2 3 4 5 7 6
   ...
Son       : 1 2 3 4 5 6 7
```

- 1. tur: 1 ele alınır. 5 birden büyük olduğu için sağa kayar, 1 başa yerleşir.
- 2. tur: 4 ele alınır. 5 dörtten büyük olduğu için kayar. 1 dörtten küçük olduğu için durulur.
- 3. tur: 3 ele alınır. Önce 5, sonra 4 kayar.
- 4. tur: 2 ele alınır. Aynı tur içinde 5, 4 ve 3 sırayla sağa kayar.
- 5. turda 7'nin solundaki her eleman küçük olduğu için değişiklik olmaz. 6. turda 6, 7'nin soluna geçer.

Bu turlar Python ile izlendi ve ekrandaki ara durumlarla aynı çıktı (ara adım olarak gösterilen dizilerde kaydırma sırasında eleman henüz yerleşmemiş gibi yazılmıştır).

### 2.3 Akış diyagramının kurulması

Akış diyagramı öğrencilerle birlikte kuruldu. İlk soru kaç döngü gerektiğiydi. Bir öğrenci tek döngünün yeteceğini düşündü. Hoca, karşılaştırmaya dayalı sıralama algoritmalarında tek döngüyle çözüm üretme şansı olmadığını, iç içe döngü gerektiğini hatırlattı. Dış döngü bütün diziyi gezeceği için `for`, iç döngü ise yerini bulunca duracağı için `while` olur.

- Dış döngünün başlangıcı: 0 değil 1'dir, çünkü ilk eleman tek başına sıralıdır ve karşılaştırma bir sağdaki elemandan başlar.
- Dış döngünün sonu: $N-1$. Yedi elemanlı örnekte son karşılaştırılacak indis 6'dır.
- Ele alınan sayı geçici bir değişkende tutulur: `tmp = A[I]`.
- İlk karşılaştırma bir önceki elemanla yapılır: `J = I-1`.
- `while` koşulu iki parçalıdır: `A[J] > tmp` ve dizinin dışına çıkmamak için `J >= 0`.
- Döngü içinde soldaki eleman sağa kaydırılır: `A[J+1] = A[J]`, ardından `J = J-1`.
- Döngüden çıkınca: `A[J+1] = tmp`.

Akış diyagramının son hali (ekrandan, 00:25:00):

```text
START
  -> oku: N, A[N]
  -> FOR I <- 1 ; adım 1 ; N-1'e kadar       (bağlantı noktası 1)
       tmp = A[I]
       J = I - 1
       WHILE (J >= 0 AND A[J] > tmp)
           A[J+1] = A[J]
           J = J - 1
       A[J+1] = tmp
       -> 1'e dön
  -> (döngü bitince) STOP
```

Hoca sıralı diziyi ekrana yazdırma adımını eklemeden diyagramı sonlandırdı.

### 2.4 Neden `A[J+1] = tmp`?

Bir öğrenci neden soldakinin sağa kaydırıldığını sordu. Hoca bunu şöyle açıkladı: her turda ele alınan eleman bir kez geçici değişkene alınır, soldaki büyük elemanlar onun üzerine doğru kaydırılır ve en son açılan boşluğa ele alınan eleman konur. Tersi yönde atama yapılmaz. Bazı öğrenciler problemi farklı yollarla çözmeye çalıştığı için hoca bunu özellikle vurguladı.

`1 5 4 3 2 7 6` durumunda `I = 2`, `tmp = 4`, `J = 1` olsun. `A[1] = 5 > 4` olduğu için 5, `A[2]`'ye yazılır ve `J = 0` olur. `A[0] = 1 > 4` sağlanmadığı için döngü biter. `J` bir azaltılmış olduğu için 4'ün konacağı yer `J+1 = 1` indisidir. Sonuç: `1 4 5 3 2 7 6`.

> **Hocanın vurgusu:** Döngüden sonra `A[J] = tmp` yazılırsa bütün algoritma yanlış çalışır. Sınavda bu, önemli derecede puan kırılmasına yol açar. "Doğru yaptığımı hatırlıyordum, niye düşük aldım?" sorusunun önemli cevaplarından biri bu tür sınır değerleridir. Özellikle kolaya yakın sorularda sınır değerlerine çok dikkat edilmelidir; zor sorularda dikkatsizlik hatalarına biraz daha müsamaha gösterilebilir.

### 2.5 Karmaşıklık

Öğrencilerin cevaplarıyla karmaşıklık belirlendi (ekrandan, 00:30:00):

- En kötü durum (worst case): $O(n^2)$.
- En iyi durum (best case): dizi zaten sıralıysa her eleman tek karşılaştırmayla yerinde kalır, $O(n)$.

## 3. Insertion Sort'un Diğer Basit Sıralamalarla Karşılaştırılması

Hoca insertion sort'un selection sort ve bubble sort'tan farkını ve hangisinin tercih edilmesi gerektiğini tartışmaya açtı.

- Worst case'ler eşit olduğunda best case'e ya da average case'e bakılır. Selection sort'un best case'i de $O(n^2)$ olduğu için hem bubble sort'a hem insertion sort'a kaybeder.
- İyileştirilmiş bubble sort, hiçbir yer değişikliği olmayan turda durduğu için sıralı dizide birinci turda $O(n)$ karşılaştırmayla sonlanır. Yani iyileştirilmiş bubble sort ile insertion sort aynı karmaşıklıklara sahiptir.
- Fark atama sayısındadır: bubble sort'ta swap yapılır, insertion sort'ta yalnız kaydırma yapılır. Bu yüzden insertion sort'ta atama sayısı daha azdır.
- Sonuç olarak çok büyük olmayan veri setlerinde insertion sort tercih edilir. Büyük veri setlerinde quicksort, merge sort ve heap sort gibi algoritmalar kullanılır.

**Soru:** Çoğunlukla sıralı bir liste varsa insertion sort, rastgele bir listede iyileştirilmiş bubble sort daha iyi olmaz mı? **Cevap:** Kısmen doğru. Insertion sort özellikle veri sayısının az olduğu durumlarda daha iyi sonuç verir; karşılaştırmadan sonraki yer değiştirme işi insertion sort'ta daha azdır.

Hoca bir avantaj daha ekledi: diziye dışarıdan yeni bir eleman geldiğinde sıralamayı korumak insertion sort'ta daha kolaydır. Sıralı dizinin sonuna örneğin 0 eklenirse insertion sort onu tek turda olması gereken yere yerleştirir. Bubble sort ikili karşılaştırma yaptığı için yeni elemanı tek turda yerine koyamaz.

## 4. Bir Sayının Asal Olup Olmadığını Bulma

### 4.1 Naif çözüm (brute force)

Hoca, programlamaya giriş düzeyinde de gösterilen bir örneğe geçti: verilen bir sayının asal olup olmadığını bulmak. İlk akla gelen, verimlilik düşünülmeden kurulan çözüme naif çözüm (naive solution) ya da kaba kuvvet yaklaşımı (brute force approach) denir. Bu çözümde $X$'in 1 ve kendisi dışında bir sayıya bölünüp bölünmediğine bakılır: 2, 3, 4 diye $X-1$'e kadar denenir; birine bölünüyorsa asal değildir.

Bir öğrencinin önerisiyle akış diyagramı kuruldu (ekrandan, 00:45:00):

```text
START
  -> oku: X
  -> I = 2
  -> WHILE (X mod I != 0)
         I = I + 1
  -> IF (I = X)
         T: "Prime Number"
         F: "Not a prime number"
  -> STOP
```

> **Hocanın vurgusu:** Yapılmaması gereken ilk şey `while` yerine `for` kullanıp bütün bölenleri tek tek saymak ve en sonda sonucu kontrol etmektir. `for` ilk bölündüğü yerde çıkmayacağı için bu en kötü hatadır. Burada mutlaka `while` kullanılmalıdır.

### 4.2 Sınır kontrolü ve `I = X` mi `I = X-1` mi?

Hoca, döngüde sınır kontrolü olmadığına dikkat çekti ve döngünün hiç bitmeyebileceğini sordu. Döngü, `I` sayının kendisine ulaştığında `X mod X = 0` olduğu için mutlaka biter. Ardından sondaki kontrolün `I = X-1` mi `I = X` mi olması gerektiği uzun süre tartışıldı. Öğrenciler "x daha doğru olur" gibi cevaplar verince hoca şu uyarıyı yaptı: bir çözümün "daha verimli" olması tartışılabilir, ama burada sorulan şey hangisinin doğru, hangisinin yanlış olduğudur.

Tartışma bir izleme tablosuyla (analiz) çözüldü (ekrandan, 00:45:00):

- $X = 37$, $I = 2$: `37 mod 2 ≠ 0`, `I` 3, 4, 5, ... diye artar. `37 mod 36 ≠ 0` olduğu için `I = 37` olur. `37 mod 37 = 0` olduğu için döngüden çıkılır. Bu anda $I = 37$ ve $X = 37$'dir. Asal bir sayının doğru sonuç vermesi için kontrol `I = X` olmalıdır.
- $X = 36$: `36 mod 2 = 0` olduğu için döngü hemen biter. $I = 2 \ne 36$, asal değil.
- $X = 2$: `2 mod 2 = 0`, döngü hemen biter. $I = 2 = X$, asal.

Python ile 2-39 arası denendiğinde bu akış 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37 sayılarını asal buldu.

> **Ders sonrası not:** Tahtadaki izleme tablosunda bu adım "37 mod 37 ≠ 0" olarak yazılmış. Doğrusu $37 \bmod 37 = 0$'dır ve döngü bu yüzden biter; hoca da sözlü olarak bunu söyledi.

### 4.3 Doğruluk için hangi durumlar analiz edilmeli?

Aradan sonra hoca, algoritmanın doğru çalıştığını söyleyebilmek için hangi durumların denenmesi gerektiğini sordu. Cevap: en küçük durum olan 2, asal bir sayı ve asal olmayan bir sayı. Üçünde de çalışıyorsa büyük olasılıkla sorun yoktur.

**Soru:** Algoritma 1 için çalışır mı? **Cevap:** Çalışmaz. `1 mod 2`, `1 mod 3`, `1 mod 4` ... hiçbir zaman 0 olmaz, `I` sürekli artar ve döngü sonsuza gider. Bu çözümde 1'in girdi olarak verilmediği kabul edildi; gerekirse ayrı bir kontrol eklenebilir.

> **Hocanın vurgusu:** `X` mi `X-1` mi tartışmasının tek çözümü analiz yapmaktır. Analiz yapıldığında hangisinin doğru olduğu görülür.

### 4.4 Birinci iyileştirme: sayının yarısına kadar

36'nın bölenleri 2, 3, 4, 6, 9, 12 ve 18'dir. Sayının yarısından büyük bölen olmadığı için ilk etapta yarısına kadar kontrol etmek yeterlidir. Akış diyagramı şöyle değiştirildi (ekrandan, 01:05:00):

- `I = 2`, `SINIR = X div 2`.
- Döngü koşulu: `I <= SINIR AND X mod I ≠ 0`.

**Soru:** Sınır değeri `<=` ile dahil edilmeli mi? **Cevap:** Bir öğrenci, sayı zaten ikiye bölündüğü için yarısını ayrıca kontrol etmeye gerek olmadığını söyledi. Hoca, bu tasarımda sınırın kontrol edilmesine gerek olmadığını onayladı.

### 4.5 İkinci iyileştirme: kareköke kadar

Bir öğrenci, bir sayının karekökünden küçük asal sayılara bölünmüyorsa asal olduğunu hatırlattı. Hoca 36'nın bölenlerini karekökün iki yanında eşleştirdi: 2-18, 3-12, 4-9 ve ortada 6 (ekrandan, 01:05:00). $\sqrt{36} = 6$'dan sonraki bölenlerin karşılıkları zaten kontrol edilmiş olduğu için o sınırın ötesine geçmeye gerek yoktur. Böylece `SINIR = SQRT(X)` yazıldı.

**Soru:** Bu sefer sınır dahil edilmeli mi? **Cevap:** Bir öğrenci dahil edilmesi gerektiğini söyledi, çünkü örneğin 6 kontrol edilmezse 6'nın kendisine bölünme durumu kaçabilir. Hoca `I <= SINIR` yazdı ve `SINIR + 1`'e gerek olmadığını belirtti.

Hoca bunu 41 ile sınadı. $\sqrt{41} \approx 6.40$'tır (Python ile doğrulandı); aşağı yuvarlanınca 6 elde edilir ve 41 için yeterlidir. Karekökün bir sonraki tam değere geçtiği nokta $49 = 7^2$'dir. 49'dan önce 7'ye bölünen 42'nin karşılığı 6 olduğu için o da zaten yakalanır.

Kontrol sayısı şöyle azaldı:

- Naif çözüm: 2'den $n-1$'e kadar, yaklaşık $n-2$ kontrol.
- Yarısına kadar: yaklaşık $n/2$ kontrol.
- Kareköke kadar: yaklaşık $\sqrt{n}$ kontrol.

Hoca, bunların hepsinin yine $n$ cinsinden ifade edildiğini ekledi.

### 4.6 Üçüncü iyileştirme: yalnız tek sayılar

Bir öğrenci $X = 3$ için sınırın 1 çıkacağını ve algoritmanın hata vereceğini söyledi (ekrandan, 01:10:00, tablo: $X = 3$, $I = 2$, $SINIR = 1$). Başka bir öğrenci ek bir öneri getirdi: 2 dışında hiçbir asal sayı çift olmadığı için 2 ayrıca kontrol edilebilir; `I` 3'ten başlatılıp ikişer artırılırsa işlem sayısı azalır. Hoca bunu onayladı: 2'nin asal olduğu zaten bilinir; daha büyük asal sayılar için `I = 3`'ten başlayıp `I = I + 2` ile 3, 5, 7 diye ilerlenir.

Algoritma değiştiği için sınırın da değişmesi gerektiği konuşuldu ve döngü koşulu `I <= SINIR + 1 AND X mod I ≠ 0` yapıldı (ekrandan, 01:15:00). İki izleme yapıldı:

- $X = 5$: $I = 3$, $SINIR = 2$. $3 \le 3$ ve `5 mod 3 ≠ 0` olduğu için `I = 5` olur. $5 \le 3$ sağlanmadığı için çıkılır. $I = 5 = X$, asal.
- $X = 6$: $SINIR = 2$. $3 \le 3$, `6 mod 3 = 0` olduğu için çıkılır. $I = 3 \ne 6$, asal değil.

Ardından bir öğrenci 8, 16, 64 gibi ikinin katlarının hiç 2'ye bölünmeyeceğini, asal gibi çıkacağını fark etti. Çözüm: döngüye girmeden önce çift sayılar ayrıca elenir. Son düzenlemede akış şöyle oldu: `X` okunur; `X mod 2 ≠ 0` ise (true kolu) `I = 3`, `SINIR = SQRT(X)` ile devam edilir; `X mod 2 = 0` ise (false kolu) "Not a prime number" yazılır.

> **Hocanın vurgusu:** Akış diyagramında true ve false kollarını ayrı ayrı STOP'a bağlayamazsınız. Doğrusu, iki kolun birleştiği noktayı oluşturmak ve STOP'u oraya koymaktır.

Hoca, en az 5-6 adımlık değişiklikle naif çözümün işlem sayısının epey azaltıldığını söyledi.

> **Ders sonrası not:** Tahtadaki son halde sondaki `I = X` kontrolü korunmuş (ekrandan, 01:15:00). Sınır $\sqrt{X}$ olduğunda `I` büyük asal sayılarda `X`'e hiç ulaşmaz. Örneğin $X = 7$ için $SINIR = 2$, `I = 3`'te `7 mod 3 ≠ 0` olur, `I = 5` sınırı aşar ve $5 \ne 7$ olduğu için "asal değil" denir. Python ile 3-59 arası denendiğinde bu akış yalnız 3 ve 5'i asal buldu. Son kontrol döngünün neden bittiğine bakmalıdır: `I > SINIR` ise (yani döngü bölen bulamadan sınırı aştığı için bittiyse) sayı asaldır. Bu düzeltmeyle ve `I <= SINIR` koşuluyla Python 3-59 arasındaki bütün tek asalları doğru buldu. Ayrıca `X mod 2 = 0` dalı 2'yi de "asal değil" sayar; 2 ayrıca ele alınmalıdır (hoca da 2'nin ayrıca kontrol edildiğini söyledi).

## 5. 1'den N'e Kadar Asal Sayılar: Eratosthenes'in Eleği

### 5.1 Fikir

Sonraki problem 1'den N'e kadar bütün asal sayıları bulmaktı. Bir öğrenci yaklaşımı anlattı: 1'den N'e bir liste oluşturulur; 2'nin bütün katları silinir, sonra 3'ün katları silinir; 4 önceden silinmiş olduğu için 5'e geçilir ve böyle devam edilir.

**Soru:** Bu listede her elemanın başlangıç değeri ne olmalı? **Cevap:** Var/yok anlamında 0-1 yeterlidir. Derste 0 "asal", 1 "asal olmayan" anlamında kullanıldı; tersi de mümkündür (ekrandan, 01:25:00). Başta hepsinin 0 olduğu, yani hepsinin asal kabul edildiği varsayıldı.

Bir öğrenci asal olup olmadığını anlamak için mod almak gerekip gerekmediğini sordu. Hoca gerek olmadığını gösterdi: işlem ilk asaldan başladığı için iş bittiğinde sıfır kalan her sayı asal olacaktır. Bir sayının asal olup olmadığı yalnız 0 mı 1 mi olduğuna bakılarak anlaşılır.

### 5.2 Tekrarlı işaretleme sorunu

Hoca bu yolda dikkat çeken şeyi sordu. Bir öğrenci 6'nın iki kez işaretlendiğini söyledi. 12 de iki kez, 30 ise üç kez (2, 3 ve 5 tarafından) işaretlenir.

- Bir öğrenci "daha önce işaretlenmediyse işaretle" diye bir `if` önerdi. Hoca bunun da her elemanı kontrol etmek anlamına geldiğini, yani bir maliyet olduğunu söyledi ve daha sofistike bir yol istedi.
- Başka bir öğrenci işaretlemeye sayının karesinden başlamayı önerdi. Hoca bunu iyi bir fikir olarak kabul etti.

### 5.3 Akış diyagramı

Akış diyagramı (ekrandan, 01:45:00):

```text
START
  -> oku: N
  -> FOR I <- 1 ; adım 2 ; N'e kadar:  A[I] = 0     (might be a prime number)
  -> FOR I <- 4 ; adım 2 ; N'e kadar:  A[I] = 1     (not a prime number)
  -> NN = SQRT(N)
  -> FOR I <- 3 ; adım 2 ; NN'e kadar
         IF (A[I] == 0)
             T: FOR J <- I*I ; adım 2I ; N'e kadar:  A[J] = 1
             F: hiçbir şey yapma
  -> FOR I <- 3 ; adım 2 ; N'e kadar             (yazdırma)
         IF (A[I] == 0)  T: I'yı yazdır
  -> 2'yi ayrıca yazdır
  -> STOP
```

Diyagramın adımları şöyle açıklandı:

- İlk iki döngü: önce bütün diziyi sıfırlayıp sonra 2'nin katlarını birlemek yerine, tek indisler 0 ("asal olabilir"), 4'ten başlayan çift indisler 1 ("asal değil") yapılır. Böylece iki ayrı iş yapmaktan kurtulunur. 1'i ayrıca tutmak ya da 3'ten başlamak önemli değildir.
- Eleme döngüsü yalnız tek sayılarda gezer. `A[I]` 1 ise o sayının asal olma ihtimali kalmamıştır; false kolunda hiçbir şey yapılmaz.
- `A[I]` hâlâ 0 ise iç döngü `I`'dan değil `I*I`'dan başlar. 3 için 3'ün hemen bir sonraki katı olan 6 zaten 2'ye bölündüğü için işaretlidir; bu yüzden 9'dan başlanır.
- İç döngünün adımı `I` yerine `2I`'dır. Bir öğrenci önce `I` kadar artırmayı önerdi; hoca bunun doğru çalıştığını (9, 12, 15, 18), ama iyileştirilebileceğini söyledi. Başka bir öğrenci, yalnız tek sayılara bakmak gerektiği için `2I` önerdi. 3 için 9, 15, 21 işaretlenir; 12 ve 18 atlanır. 11'e gelindiğinde iç döngü 121'den başlar ve 22'şer artar.

> **Hocanın vurgusu:** Bu önemli bir algoritmadır. Burada hiçbir modüler aritmetik yapılmaz; yalnız bir sayının 0 olup olmadığı kontrol edilir ve 0 ise karesinden başlayıp kendisinin iki katı adımlarla katları 1 yapılır.

Bu yönteme Eratosthenes'in eleği (Sieve of Eratosthenes) denir (ekrandan, 01:45:00). Akış diyagramı Python ile N = 36 için çalıştırıldı ve 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31 sayılarını verdi.

### 5.4 Öğrenci soruları

**Soru:** 2 hiçbir yerde asal olarak hesaba katılmamış gibi görünüyor. **Cevap:** İkinci döngü 4'ten başlatıldığı için 2'ye dokunulmaz; 2 dizide 0 olarak kalır. Ancak yazdırma döngüsü 3'ten başladığı için 2 ekrana yazılmaz, bu yüzden 2 ayrıca yazdırılmalıdır. Aynı soruda hoca kendi hatasını da düzeltti: yazdırma döngüsü birer değil ikişer artmalıdır.

**Soru:** İlk döngüde 2'ye hiç değer atanmamış; C'de ilk değer verilmeyen dizi elemanı rastgele bir değer taşımaz mı? **Cevap:** Dizi C'de statik tanımlanırsa ya da `calloc` ile açılırsa bu sorun ortadan kalkar. 2 istisnai bir durum olduğu için böyle çözülebilir; hoca bunu belirtmesi gerektiğini kabul etti.

**Soru:** İlk döngüde 1, 3, 5, 7, 9 sıfırlanıyor ama `I` 1'den başlıyor; C'de 1. indis 2'yi gösterir. **Cevap:** Akış diyagramı C'den bağımsız, dizinin 1'den başladığı varsayımıyla kuruldu. Önceki sıralama örneklerinde dizi 0'dan başlatıldığı için kafa karışıklığı olabilir; C'de indisler ayarlanarak aynı şey yapılabilir.

**Soru:** Bellek karmaşıklığı yarıya indirilebilir mi, çünkü çift sayılarla hiç işlem yapılmıyor? **Cevap:** Hoca bunun iyi bir nokta olduğunu söyledi. Burada 1'den N'e bütün asallar istendiği için yarıya bölünmedi. Yalnız tek bir sayının asallığı bu yaklaşımla bulunmak istenseydi, kareköke kadar işaretleme yapılıp bellek de o oranda azaltılabilirdi.

### 5.5 Maliyet

Hoca bu yaklaşımın az değinilen bir maliyetine dikkat çekti: bellek karmaşıklığı (space complexity) çok yüksektir. $n = 1\,000\,000$ verildiğinde bir milyonluk yer ayırmak gerekir. Bu yüzden bu çözüm daha küçük sayılar için uygundur.

**Soru:** Bu algoritmalar 12 basamaklı gibi çok büyük asal sayıları bulmak için kullanılıyor mu? **Cevap:** Hayır. Çok büyük asal sayılar için farklı bir yaklaşım vardır; bu dersin konusu değildir. Hoca bu problemin, optimizasyonun adım adım ne kadar ileri götürülebileceğini gösteren güzel bir örnek olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** Çok büyük sayıların asallığı genellikle Miller-Rabin gibi olasılıksal asallık testleriyle sınanır. Bu testler sayıyı bölmeye çalışmak yerine modüler üs alma ile hızlı bir karar verir.

## 6. Asal Sayıların Kullanım Alanları

Hoca asal sayıların bilgisayar biliminde nerede kullanıldığını sordu:

- Kriptografi: özellikle açık anahtarlı (public key) şifreleme. Bir öğrenci, algoritmalar çok optimize edilirse şifrenin tersten çözülmesinin kolaylaşacağını yorumladı.
- Hash algoritmaları (hashing): bilgiyi aramak için sıklıkla kullanılan bir yaklaşımdır. Bilgiler hash tablosunda saklanarak $O(1)$ karmaşıklıkta erişilebilir. Bu, linear search'ün $O(n)$'inden ve binary search'ün $O(\log n)$'inden çok daha hızlıdır. Hash tabloları görece küçük olduğunda, belirli sayıların asal olup olmadığı eleme yöntemiyle hızlıca bulunabilir.
- Rastgele sayı üreteçleri: kullanıcı bilgi girmediğinde kütüphanenin sağladığı rastgele sayı üretimi. Hoca örnek olarak şarkı listesinin her seferinde farklı sırayla çalınmasını ve gerçek hayattaki kombinasyonların simülasyonunu verdi.

Hoca asal sayıların bu alanlardaki önemini sezgisel olarak şöyle anlattı: 30 gibi bir bileşik sayının hangi çarpanlardan oluştuğu bellidir, bu yüzden kırılması daha kolaydır. Bir sayının modu alındığında, örneğin mod 2'de, 6, 8, 10, 12 gibi birçok sayı aynı sonucu üretir; mod 6 ya da mod 10'da da sayılar benzer noktalara düşer. Asal sayılarda bu böyle değildir; asal sayı kendisinden önceki bütün değerlere ulaşmak için bir yol sunar. Bu yüzden asal sayıları, özellikle büyük asal sayıları bulmak çok önemlidir.

> **Ek bilgi (derste anlatılmadı):** Doğrusal eşlik (linear congruential) rastgele sayı üreteçlerinde ve hash tablolarında modül olarak asal sayı seçmek, değerlerin kalanlar arasında daha düzgün dağılmasına yardım eder; çünkü bileşik bir modülde ortak çarpanı olan değerler aynı kalan gruplarında toplanabilir.

## 7. Arama Algoritmaları ve Binary Search

### 7.1 Arama algoritmalarının sınıflandırılması

Arama algoritmaları iki gruba ayrılır (ekrandan, 02:05:00):

- Linear search.
- Interval search: en bilineni binary search'tür.
- Hashing ayrı tutulur: arama algoritmaları arasında doğrudan yer almaz ama arama için kullanılan yöntemlerden biridir.

### 7.2 Azalt ve yönet (decrease and conquer)

Binary search, bilgisayar biliminde problem çözmek için kullanılan temel bir yaklaşımın örneğidir: böl ve yönet (divide and conquer). Daha doğrusu onun özel hali olan azalt ve yönet (decrease and conquer) yaklaşımıdır. Bu yaklaşım dersin son haftalarında ayrıntılı anlatılacak.

Sayılar `1 3 5 6 8 12 22 35` olsun. Bir öğrenci binary search'ün mantığını şöyle anlattı: dizi sıralandıktan sonra yarıya kesilerek ilerlenir, bu yüzden karmaşıklık $\log n$'e düşer; aranan değerin bulunmadığı yarı diziden atılır. Örneğin aranan eleman 9 ise, 9'un sol kısımda olmadığı netleştiği anda dizinin o kısmıyla ilgilenilmez ve diğer kısma odaklanılır. Adı buradan gelir.

Fark şudur: decrease and conquer'da ikiye bölünen alanın yalnız bir bölümüyle ilgilenilir; diğer bölüm işlem yapılan bölüm olmaktan çıkar. Divide and conquer'da ise, örneğin merge sort ve quicksort'ta, iki bölümle de ilgilenilir ve ikisi kullanılarak sonuca gidilir.

### 7.3 Çalışma prensibi ve kazanç

Başlangıç (`first`) ve bitiş (`last`) noktalarının tam ortası (`mid`) bulunur. Ortadaki eleman aranan değere eşit mi diye bakılır. Eşit değilse aranan değerden büyük mü küçük mü olduğuna göre yeni `first` ya da yeni `last` belirlenir ve yeni orta noktaya bakılır.

Binary search arama işlemini yaklaşık $\log_2 n$ seviyesine indirir, yani $O(\log n)$. 1000 elemanda linear search 1000 kontrol yaparken binary search yaklaşık 10 kontrolle elemanın var olup olmadığını ve varsa yerini bulur ($\log_2 1000 \approx 9.97$, Python ile doğrulandı).

### 7.4 Akış diyagramı

Akış diyagramı öğrencilerle kuruldu. `first = 0`, `last = N-1` (indis 0'dan başladığı için) ve `mid = (first + last) / 2` ilk değerleri verildi. Nerede durulacağı bilinmediği için `while` döngüsü kullanıldı. Bir öğrenci aranan eleman bulununca döngüden çıkmak için bir `found` değişkeni önerdi.

Son hal (ekrandan, 02:25:00):

```text
START
  -> oku: N, A[N], X
  -> first = 0 ; last = N-1 ; mid = (first+last)/2 ; found = 0
  -> WHILE (first <= last AND found = 0)
         IF (A[mid] = X)
             T: found = 1 ; place = mid
             F: IF (A[mid] > X)
                    T: last = mid - 1
                    F: first = mid + 1
                mid = (first+last)/2
  -> IF (found = 1)
         T: place'i yazdır
         F: "not found"
  -> STOP
```

Bir öğrenci önce sol tarafta kalınca `first`'ün değişeceğini söyledi; hoca sorunca düzeltti: $X < A[mid]$ ise aranan sol taraftadır ve `last = mid - 1` olur. Tersi durumda `first = mid + 1` olur. Döngüde orta nokta her turda yeniden hesaplanmalıdır; bir öğrenci bu eksikliği fark etti.

İlk izleme: $N = 8$, $X = 3$ (ekrandan, 02:20:00).

```text
first last mid found
  0    7    3    0      A[3] = 6, 3 < 6  -> last = mid-1 = 2
  0    2    1    0      A[1] = 3 = X     -> found = 1
```

Eleman bulundu. Hoca, kaçıncı sırada olduğu bilgisinin saklanmadığını fark ettirdi ve `found = 1` noktasına `place = mid` eklenip sonunda `place` yazdırıldı.

### 7.5 `first < last` mi `first <= last` mi?

İlk çizimde döngü koşulu `first < last` idi. Bir öğrenci `first <= last` olması gerektiğini, çünkü iki sınır birbirine eşit olduğunda aranan eleman oradaysa döngünün ondan önce çıkacağını söyledi. Örnek olarak beş elemanlı `1 3 5 6 8` dizisi alındı (ekrandan, 02:20:00).

Derste önce $X = 3$ izlendi ve hoca bu durumda sorun çıkmadığı sonucuna vardı. Sonra $X = 1$ alındı: $first = 0$, $last = 4$, $mid = 2$; $1 < 5$ olduğu için `last` azaltıldı ve sonunda `first` ile `last` 0'da eşitlendi. Bu noktada `first < last` sağlanmadığı için döngüden çıkıldı ve 0. göze hiç bakılmadan "bulunamadı" sonucu verildi. Bu yüzden koşul `first <= last` olarak düzeltildi; dışarıda ayrı bir kontrol olmadığı için son kalan gözün de içeride kontrol edilmesi gerekir.

> **Ders sonrası not:** Sonuç (`first <= last` gerekli) doğrudur, ama derste yapılan izlemelerde `last` değeri bir yerde `mid - 1` yerine `last - 1` olarak azaltılmış (tabloda $last = 3$ yazılmış, ekrandan, 02:20:00). Kurala uygun izlemede $X = 3$ için: $first = 0$, $last = 4$, $mid = 2$; $A[2] = 5 > 3$ olduğu için $last = 1$, $mid = 0$; $A[0] = 1 < 3$ olduğu için $first = 1$, $mid = 1$; $1 < 1$ sağlanmadığı için döngü $A[1] = 3$'e bakmadan biter ve 3 bulunamaz. Yani öğrencinin önerdiği örnek gerçekten hatalıdır. $X = 1$ ise `first < last` ile de bulunur ($last = 1$, $mid = 0$, $A[0] = 1$). Python ile denendiğinde `first < last` koşulu `1 3 5 6 8` dizisinde 3 ve 8'i, `1 3 5 6 8 12 22 35` dizisinde 1, 5, 8 ve 35'i bulamadı; `first <= last` ile bütün elemanlar bulundu.

### 7.6 `found` değişkeni olmadan

**Soru:** `found` değişkeni kullanılmasaydı `while` nasıl düzenlenirdi? **Cevap:** Bir öğrenci döngü koşulunu `A[mid] ≠ X` olarak yazmayı önerdi. Böylece içerideki eşitlik kontrolünden kurtulunur. Döngü sonrasında `found = 1` yerine `A[mid] = X` mi diye bakılabilir; alternatif olarak `first > last` ise eleman yok demektir. Hoca iki seçeneğin de kullanılabileceğini, ama ikisinin de doğru sonuç verip vermediğinin iyi analiz edilmesi gerektiğini söyledi: `A[mid] = X` kontrolünde de bazı uç durumlar vardır ve bunlar ayrıca incelenmelidir.

> **Ek bilgi (derste anlatılmadı):** `found` olmadan yazılan sürümde döngü koşulunun da `first <= last` içermesi gerekir; yalnız `A[mid] ≠ X` yazılırsa aranan eleman dizide yoksa `mid` dizinin dışına taşabilir. Döngü bitince `first > last` ise eleman yoktur, aksi halde `mid` yerini gösterir.

## 8. Bu Haftaların Amacı ve Veri Yapısı Kavramı

Bir öğrenci dersin bundan sonra da algoritmaları optimize etmek üzerine mi gideceğini sordu. Hoca ilk iki haftanın amacını şöyle açıkladı: öğrencilerin bildiği ama çok iyi bilinmesi gereken algoritmalardaki püf noktalarını aktarmak, yapılmaması ve dikkat edilmesi gerekenleri vurgulamak, önceden tam oturmamış kısımları netleştirmek ve sonraki temel veri yapılarına geçişte algoritmik tabanın sağlam olmasını sağlamak. Küçük değişikliklerin neye mal olabileceği, sınır değeri yanlış verilirse kodun tamamen çalışmayabileceği ve neyin değişmesiyle daha iyi optimizasyon yapılabileceği de bu temel algoritmalar üzerinden konuşuldu. Hoca bunun "motoru yakmadan önce ısıtmak" olduğunu, ilerleyen haftalarda tempo artacağını söyledi.

> **Hocanın vurgusu:** Asal sayı örneğinde `I = X` mi `I = X-1` mi sorusunda yaklaşık beş dakika kaybedildi. Normalde bunun cevabı hemen verilebilmeliydi; bu, konuya hâlâ yeterince hâkim olunmadığını gösteriyor.

**Soru:** C'de tanımladığımız `struct` da bir veri yapısı (data structure) sayılır mı? **Cevap:** Hayır, tamamen farklı bir kavramdır. C'deki `struct` farklı tipleri bir arada saklamak için oluşturulmuş, programlama diline ait bir yapıdır. Veri yapısı ise verinin saklanma ve işlenme biçimidir. Örneğin graf bir soyut veri tipidir (abstract data type); altta bir dizi ya da bağlı liste kullanılabilir, ama önemli olan graf soyut veri tipiyle haritalama yapmak ya da bir sosyal ağ problemini çözmektir. Bu ders boyunca bu soyut veri tipleri öğrenilecek.

## 9. Algoritma Analizine Giriş

### 9.1 Zaman ve bellek karmaşıklığı

Algoritma analizinde iki temel karmaşıklık vardır: zaman karmaşıklığı (time complexity) ve bellek karmaşıklığı (space complexity) (ekrandan, 02:35:00). Derste ağırlıklı olarak zaman karmaşıklığına odaklanılacak.

### 9.2 Temel işlemler ve bir kod parçasının analizi

Hoca şu kod parçasını yazdı (ekrandan, 02:35:00):

```c
int i, m=1, n;
for (i=0; i<n; i++){
    m=i*m;
}
```

Bir öğrenci kodda yapılan işlemleri saydı: `m=1` ve `i=0` atama, `i++` artırma, `m=i*m` ise hem çarpma hem atama. Hoca bunları temel işlemler (basic operations) olarak genelleştirdi (ekrandan, 02:35:00):

- Atama (assignment).
- Aritmetik işlem (arithmetic operation): çarpma, bölme gibi.
- Karşılaştırma (comparison).
- Değişken tanımlama (variable declaration): diğerlerinden biraz farklıdır.

Ardından her işlemin kaç kez yapıldığı soruldu. Atama sayısı için öğrenciler önce 3, sonra sonsuz, sonra $n+1$ dedi; doğru cevap $n+2$ oldu: `i=0` bir kez, `m=1` bir kez ve $n$ kez `m=i*m`.

| İşlem | Sayı |
| --- | --- |
| Değişken tanımlama | 3 |
| Atama | $n+2$ |
| Küçüktür karşılaştırması | $n$ |
| Artırma | $n$ |
| Çarpma | $n$ |
| Toplam | $4n+5$ |

(ekrandan, 02:35:00)

> **Ders sonrası not:** `i<n` karşılaştırması döngü sona ererken bir kez daha yapılır ($i = n$ iken), bu yüzden tam sayı $n+1$'dir ve toplam $4n+6$ olur. Bu fark sonucu ($O(n)$) değiştirmez.

### 9.3 Sabitler neden atılır?

Karmaşıklık $O(4n+5)$ değil $O(n)$ olarak ifade edilir. Bir öğrencinin cevabı: milyonlar düzeyinde işlem yapılırken küçük sabitlerin önemi kalmaz. Hoca bunun kısa ve doğru cevap olduğunu söyledi: $n$ yeterince büyütüldüğünde 4 ve 5'in hiçbir önemi kalmaz. Bu yüzden karmaşıklık ifade edilirken hesaplanan sabitler devre dışı bırakılır ve geri kalan kısım girdi sayısı üzerinden yazılır. Zamanla $O(1)$, $O(\log n)$, $O(n)$, $O(n \log n)$, $O(n^2)$, $O(n^3)$, $O(n^4)$, $O(2^n)$ ve $O(n!)$ gibi karmaşıklıklar görülecek.

### 9.4 Döngüler ve karmaşıklık

Bu kodda $O(n)$ sonucunun işaretini `for` döngüsü verir. Bir algoritmanın karmaşıklığındaki en büyük işaret döngülerdir.

- İç içe iki döngü genelde $O(n^2)$ demektir, ama her zaman böyle değildir.
- İç içe üç döngü $O(n^3)$ demektir.
- Arka arkaya iki döngü (biri bittikten sonra diğeri başlar) $O(n + n) = O(2n) = O(n)$ eder (ekrandan, 02:40:00). Örneğin minimumu bir döngüde, maksimumu ayrı bir döngüde bulmak $O(n)$'dir; yine de doğru çözüm ikisini aynı döngüde bulmaktır. Bir çözümde iç içe olmayan 3, 4 ya da 5 döngü arka arkaya olsa da karmaşıklık $O(n)$'dir. $O(5n)$ ile $O(n)$ aynı büyüme derecesindedir, ama gerçek hayatta işi mümkün olduğunca az döngüyle çözmek idealdir.

**Soru:** $O(n^3)$ karmaşıklığında bir algoritma örneği? **Cevap:** Matris çarpımı. Birinci matrisin satırında ilerlenir, diğer matrisin sütunuyla çarpılıp ilk göze yazılır; sonra aynı satırda kalınıp diğer matrisin bir sonraki sütununa geçilir. Bu üç iç içe döngü $O(n^3)$ verir.

### 9.5 Neden teorik analiz?

İki algoritmayı karşılaştırmanın bir yolu çalışma sürelerini ölçmektir. Ama bunun için algoritmaların gerçeklenmesi ve aynı donanım ve yazılım şartlarında çalıştırılması gerekir. Bu şartlarda farklılıklar oluşabildiği ve ekstra emek gerektiği için ilk etapta kâğıt üzerinde, ağırlıklı olarak döngülere bakarak analiz yapılır. Bu analizle, örneğin merge sort'un neden insertion sort'tan daha hızlı olduğu ortaya konabilir. Karmaşıklık girdi üzerinden ifade edilir ve diğer bütün ayrıntılar ortadan kalkar.

## 10. Bağlı Listeye Kısa Bir Bakış

Hoca sonraki derslerde best, average ve worst case'in daha yakından konuşulacağını, ardından bağlı listelere (linked list) geçileceğini söyledi ve bir ön soru sordu: bağlı listenin diziden farkları nelerdir?

- Bir öğrenci listenin istenildiği kadar büyütülebildiğini söyledi. Hoca, dinamik bellek ayırmayla dizinin de büyütülebileceğini, bu yüzden bunun temel fark sayılamayacağını belirtti. Asıl fark bellekte: dizi ardışık bir alanı işgal etmek zorundadır (100 elemanlı dizi için bellekte arka arkaya 100 boş yer gerekir); bağlı listede elemanlar dağınık saklanabilir.
- Bir öğrenci, bağlı listede aradan bir elemanın daha az karmaşıklıkla ve daha hızlı çıkarılabileceğini söyledi. Hoca silme (delete) ve ekleme (insert) için bunun doğru olduğunu onayladı.
- Başka bir öğrenci, dizide bir eleman silindiğinde ya kaydırma yapmak ya da boşluk bırakmak gerektiğini, bağlı listede ise swap yapmadan yalnız adres değişikliğiyle çözülebildiğini ekledi.

Hoca son olarak şunu ekledi: bağlı listede her eleman için fazladan bir bilgi saklanır, bir sonraki elemanın adresi. Listenin tipine göre bir önceki elemanın adresi de saklanabilir; bunlara tek bağlı liste (single linked list) ve çift bağlı liste (double linked list) denir. Bu ek maliyete karşılık ekleme ve silme işlemleri diziye göre çok daha az maliyetlidir. Sonraki derste bağlı listede ekleme, silme, güncelleme ve aramanın nasıl yapıldığı, avantaj ve dezavantajları ve gerçek hayattaki kullanım alanları ele alınacak.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:05:48; ekrandan, 00:15:00): Insertion sort'un çalışma mantığı nedir? `5 1 4 3 2 7 6` dizisini adım adım sıralayın.

> **Çözüm:** Her turda bir eleman ele alınır, solundaki sıralı kısımda kendisinden büyük elemanlar sağa kaydırılır ve açılan yere yerleştirilir. Turlar: `1 5 4 3 2 7 6`, `1 4 5 3 2 7 6`, `1 3 4 5 2 7 6`, `1 2 3 4 5 7 6`, (5. turda değişiklik yok), `1 2 3 4 5 6 7`.

**Soru 2** (derste sözlü, 00:13:42; ekrandan, 00:25:00): Insertion sort'un akış diyagramını çizin. Dış döngü kaçtan başlar, nerede biter? İç döngünün koşulları nelerdir? Döngüden çıkınca ne yapılır?

> **Çözüm:** Dış `for` döngüsü `I = 1`'den `N-1`'e; `tmp = A[I]`, `J = I-1`; `while (J >= 0 && A[J] > tmp)` içinde `A[J+1] = A[J]`, `J--`; çıkışta `A[J+1] = tmp`. `J` bir azaltılmış olduğu için eleman `J+1`'e konur.

**Soru 3** (derste sözlü, 00:25:05): Insertion sort'un en kötü ve en iyi durum karmaşıklığı nedir? Selection sort ve bubble sort yerine neden tercih edilir?

> **Çözüm:** En kötü $O(n^2)$, en iyi $O(n)$. Selection sort'un en iyi durumu da $O(n^2)$'dir. İyileştirilmiş bubble sort ile karmaşıklıklar aynıdır, ama insertion sort swap yerine kaydırma yaptığı için daha az atama yapar; küçük veri setlerinde ve diziye yeni gelen bir elemanı tek turda yerleştirmede avantajlıdır.

**Soru 4** (derste sözlü, 00:32:59; ekrandan, 00:45:00): Verilen bir $X$ sayısının asal olup olmadığını bulan naif algoritmayı akış diyagramıyla yazın. Sondaki kontrol `I = X-1` mi, `I = X` mi olmalıdır?

> **Çözüm:** `I = 2`; `while (X mod I ≠ 0) I = I + 1`; `I = X` ise asal. $X = 37$ için döngü ancak `37 mod 37 = 0` olduğunda, $I = 37$ iken biter; bu yüzden kontrol `I = X` olmalıdır. $X = 36$ için $I = 2$'de çıkılır, $X = 2$ için $I = 2 = X$.

**Soru 5** (derste sözlü, 00:59:32): Asal sayı algoritmasının doğru çalıştığını göstermek için hangi durumlar analiz edilmelidir? Algoritma $X = 1$ için çalışır mı?

> **Çözüm:** 2, asal bir sayı ve asal olmayan bir sayı denenmelidir. $X = 1$ için `1 mod I` hiçbir zaman 0 olmadığı için döngü sonsuza gider; 1 ayrıca ele alınmalıdır.

**Soru 6** (derste sözlü, 01:04:36 ve 01:05:40): Sınır $\sqrt{X}$ alındığında döngü koşulu `I < SINIR` mı, `I <= SINIR` mı olmalıdır? 41 için ne olur?

> **Çözüm:** `I <= SINIR`. $\sqrt{41} \approx 6.40$, aşağı yuvarlanınca 6; 41'in 6'ya kadar böleni olmadığı için bu yeterlidir. Karekökün 7'ye geçtiği nokta 49'dur; 42 gibi 7'ye bölünen sayıların eşi (6) zaten denenir.

**Soru 7** (derste sözlü, 01:17:30): 1'den N'e kadar bütün asal sayıları bulmak için nasıl bir yaklaşım kullanılır? 6, 12, 30 gibi sayıların birden fazla kez işaretlenmesi nasıl önlenir?

> **Çözüm:** Eratosthenes'in eleği: 0/1 dizisi tutulur; tek indisler 0, 4'ten başlayan çift indisler 1 yapılır; $I = 3, 5, \ldots, \sqrt{N}$ için `A[I] == 0` ise $J = I^2$'den başlayıp $2I$ adımlarla `A[J] = 1` yapılır. Karesinden başlamak ve $2I$ adımla ilerlemek tekrarlı işaretlemeleri azaltır. N = 36 için sonuç: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31.

**Soru 8** (derste sözlü, 01:41:32): Eratosthenes'in eleğinin en büyük maliyeti nedir?

> **Çözüm:** Bellek karmaşıklığı: $n$ elemanlı bir dizi gerekir (örneğin $n = 1\,000\,000$ için bir milyonluk dizi). Bu yüzden küçük sayılar için uygundur.

**Soru 9** (derste sözlü, 02:04:02 ve 02:05:24): Binary search hangi problem çözme yaklaşımının örneğidir? Böl ve yönetten farkı nedir?

> **Çözüm:** Azalt ve yönet (decrease and conquer). Böl ve yönette iki yarıyla da ilgilenilir (merge sort, quicksort); azalt ve yönette yalnız bir yarıyla ilgilenilir, diğer yarı atılır.

**Soru 10** (ekrandan, 02:20:00 ve 02:25:00): Binary search akış diyagramında döngü koşulu `first < last` mi, `first <= last` mi olmalıdır? `1 3 5 6 8` dizisiyle gösterin.

> **Çözüm:** `first <= last`. `first < last` ile, aralık tek elemana indiğinde o eleman kontrol edilmeden çıkılır. Kurala uygun izlemede $X = 3$ için $last = 1$, $mid = 0$, ardından $first = 1$ olur ve $A[1] = 3$'e bakılmadan döngü biter. Python ile `first < last` koşulunun bu dizide 3 ve 8'i bulamadığı doğrulandı.

**Soru 11** (derste sözlü, 02:20:20): `found` değişkeni kullanılmasaydı binary search'teki `while` döngüsü nasıl düzenlenirdi? Döngüden sonra hangi kontrol yapılırdı?

> **Çözüm (derste kısmen verildi):** Döngü koşulu `A[mid] ≠ X` olarak yazılabilir; döngüden sonra `A[mid] = X` mi ya da `first > last` mi diye bakılır. Hoca uç durumların ayrıca analiz edilmesi gerektiğini söyledi. Ders sonrası eklenen not: eleman yoksa dizinin dışına taşmamak için koşulun `first <= last AND A[mid] ≠ X` olması gerekir.

**Soru 12** (ekrandan, 02:35:00): Aşağıdaki kod parçasında her temel işlem kaç kez yapılır? Karmaşıklık nedir?

```c
int i, m=1, n;
for (i=0; i<n; i++){
    m=i*m;
}
```

> **Çözüm:** Değişken tanımlama 3, atama $n+2$, karşılaştırma $n$ (tam olarak $n+1$), artırma $n$, çarpma $n$; derste toplam $4n+5$ olarak bulundu. Sabitler atılınca $O(n)$.

**Soru 13** (derste sözlü, 02:36:06): Arka arkaya iki `for` döngüsü olan bir algoritmanın (örneğin minimumu ve maksimumu ayrı döngülerde bulma) karmaşıklığı nedir?

> **Çözüm:** $O(n + n) = O(2n) = O(n)$. İç içe olmadıkları için $n \cdot n$ olmaz.

**Soru 14** (derste sözlü, 02:38:51): Karmaşıklığı $O(n^3)$ olan bir algoritma örneği verin.

> **Çözüm:** İki $n \times n$ matrisin çarpımı: üç iç içe döngü.

**Soru 15** (derste sözlü, 02:40:39): Bağlı listenin diziden farkları nelerdir?

> **Çözüm:** Dizi bellekte ardışık alan ister, bağlı liste elemanları dağınık saklayabilir. Bağlı listede ekleme ve silme kaydırma yapmadan adres değişikliğiyle yapılır. Karşılığında her düğümde sonraki (çift bağlı listede önceki de) elemanın adresi saklanır.

## Dersin Toparlaması

Bu derste önce insertion sort ele alındı: kart dizme mantığı, adım adım örnek, akış diyagramı ve döngüden sonra elemanın `A[J+1]`'e konmasının neden kritik olduğu. Insertion sort'un en kötü durumda $O(n^2)$, en iyi durumda $O(n)$ olduğu ve küçük veri setlerinde selection sort ile bubble sort'a göre neden tercih edildiği tartışıldı. Ardından asal sayı problemi üzerinden bir algoritmanın adım adım nasıl iyileştirildiği gösterildi: naif çözüm, sınırın yarıya ve kareköke indirilmesi, çift sayıların elenmesi. Bu sırada doğruluğun izleme tablosuyla analiz edilmesi ve sınır değerlerinin önemi vurgulandı. 1'den N'e kadar asal sayılar için Eratosthenes'in eleği kuruldu ve bellek maliyeti tartışıldı. Asal sayıların kriptografi, hashing ve rastgele sayı üretimindeki yeri konuşuldu.

Sonra binary search, böl ve yönetin özel hali olan azalt ve yönet yaklaşımının örneği olarak işlendi; `first <= last` koşulunun neden gerekli olduğu gösterildi. Son olarak algoritma analizine giriş yapıldı: temel işlemlerin sayılması, sabitlerin atılması ve döngü yapısından karmaşıklığın okunması. Sonraki derste best, average ve worst case daha yakından ele alınacak, ardından bağlı listelere geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
