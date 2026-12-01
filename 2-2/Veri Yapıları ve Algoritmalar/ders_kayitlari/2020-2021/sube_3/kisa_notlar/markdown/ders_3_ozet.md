# Ders 3 Çalışma Özeti

## Genel Konular

- Insertion sort (eklemeli sıralama)
  - Mantığı kart oyununda elindeki kartları dizmeye benzer: her turda bir eleman "ele alınır" ve solundaki sıralı kısımda olması gereken yere yerleştirilir.
  - Örnek dizi (ekrandan, 00:15:00): `5 1 4 3 2 7 6`. Turlar: `1 5 4 3 2 7 6` (1. tur), `1 4 5 3 2 7 6` (2. tur), `1 3 4 5 2 7 6` (3. tur), `1 2 3 4 5 7 6` (4. tur), sonunda `1 2 3 4 5 6 7`.
  - Akış diyagramı (ekrandan, 00:25:00): dış döngü `I ← 1`'den `N-1`'e kadar birer artar; `tmp = A[I]`, `J = I-1`; `J >= 0 AND A[J] > tmp` olduğu sürece `A[J+1] = A[J]`, `J = J-1`; döngüden çıkınca `A[J+1] = tmp`.
  - Karmaşıklık (ekrandan, 00:30:00): en kötü durum $O(n^2)$, en iyi durum (sıralı dizi) $O(n)$.
- Insertion sort'un selection sort ve bubble sort ile karşılaştırılması
  - Selection sort'un en iyi durumu da $O(n^2)$ olduğu için en iyi durumda geride kalır.
  - İyileştirilmiş bubble sort ile insertion sort aynı karmaşıklığa sahiptir; ancak insertion sort swap yapmaz, yalnız kaydırma yapar, bu yüzden atama sayısı daha azdır.
  - Küçük veri setlerinde insertion sort tercih edilir; büyük veri setlerinde quicksort, merge sort, heap sort gibi algoritmalar kullanılır.
  - Diziye dışarıdan yeni gelen bir eleman insertion sort'ta tek turda yerine yerleştirilebilir; bubble sort'ta ikili karşılaştırma yüzünden bu tek turda yapılamaz.
- Verilen bir sayının asal olup olmadığını bulma
  - Naif çözüm (brute force) (ekrandan, 00:45:00): `I = 2`; `X mod I ≠ 0` olduğu sürece `I = I + 1`; çıkışta `I = X` ise asal, değilse asal değil.
  - Döngü için `for` değil `while` kullanılmalıdır; ilk bölen bulunduğunda döngü bitmelidir.
  - Sondaki kontrol `I = X` olmalıdır, `I = X-1` değil: asal bir sayıda döngü ancak `X mod X = 0` olduğunda, yani `I = X` iken biter.
  - Doğruluk analizi en az üç durumla yapılır: 2, asal bir sayı ve asal olmayan bir sayı. `X = 1` için algoritma sonsuz döngüye girer; 1 girdisi ayrıca ele alınmalıdır.
  - İyileştirmeler (ekrandan, 01:05:00 ve 01:15:00): sınırı önce `X div 2`, sonra `SQRT(X)` yapmak; 2'yi ayrıca kontrol edip çift sayıları baştan elemek; `I = 3`'ten başlayıp `I = I + 2` ile yalnız tek bölenleri denemek.
  - Kontrol sayısı yaklaşık $n-2$, $n/2$ ve $\sqrt{n}$ olarak azalır; hepsi yine $n$ cinsinden ifade edilir.
- 1'den N'e kadar asal sayılar: Eratosthenes'in eleği (Sieve of Eratosthenes)
  - Bir dizide 0 "asal olabilir", 1 "asal değil" anlamına gelir (ekrandan, 01:25:00).
  - Akış diyagramı (ekrandan, 01:45:00): tek indislere 0 atanır (`I ← 1`, adım 2); 4'ten başlayıp çift indislere 1 atanır (`I ← 4`, adım 2); `NN = SQRT(N)`; `I ← 3`'ten `NN`'e adım 2 ile, `A[I] == 0` ise `J ← I*I`'dan `N`'e adım `2I` ile `A[J] = 1`.
  - Mod işlemi yapılmaz; sıfır kalan her eleman asaldır. Yazdırma döngüsü 3'ten başlar ve ikişer artar; 2 ayrıca yazdırılır.
  - Zaman açısından verimlidir ama bellek karmaşıklığı yüksektir: $n$ elemanlı bir dizi gerekir.
- Asal sayıların kullanım alanları
  - Kriptografi (özellikle açık anahtarlı şifreleme), hash algoritmaları ve rastgele sayı üreteçleri.
- Arama algoritmaları ve binary search
  - Arama algoritmaları (ekrandan, 02:05:00): linear search, interval search (en bilineni binary search); hashing ayrı tutulur.
  - Binary search, böl ve yönet (divide and conquer) yaklaşımının özel hali olan azalt ve yönet (decrease and conquer) yaklaşımına örnektir: ikiye bölünen alanın yalnız bir yarısıyla ilgilenilir.
  - Sıralı dizide ortadaki elemana bakılır, aranan değerden büyük ya da küçük olmasına göre arama sol ya da sağ yarıda sürer. Karmaşıklık $O(\log n)$; 1000 elemanda yaklaşık 10 kontrol yeter.
  - Akış diyagramı (ekrandan, 02:25:00): `first = 0`, `last = N-1`, `mid = (first+last)/2`, `found = 0`; `first <= last AND found = 0` olduğu sürece: `A[mid] = X` ise `found = 1`, `place = mid`; `A[mid] > X` ise `last = mid-1`, değilse `first = mid+1`; sonra `mid` yeniden hesaplanır.
  - Döngü koşulu `first < last` değil `first <= last` olmalıdır; aksi halde tek elemanlı kalan aralık kontrol edilmez.
- Algoritma analizine giriş
  - Zaman karmaşıklığı (time complexity) ve bellek karmaşıklığı (space complexity); derste zaman karmaşıklığına odaklanılır.
  - Temel işlemler (ekrandan, 02:35:00): atama, aritmetik işlem, karşılaştırma, değişken tanımlama.
  - Örnek kod için işlem sayısı $4n + 5$, karmaşıklık $O(n)$.
  - İç içe iki döngü genelde $O(n^2)$, iç içe üç döngü $O(n^3)$ (örneğin matris çarpımı), arka arkaya döngüler $O(n)$ verir.
- Bağlı listeye kısa giriş
  - Dizi bellekte ardışık alan ister; bağlı liste elemanları dağınık saklayabilir.
  - Ekleme ve silme adres değişikliğiyle yapılır, kaydırma gerekmez; karşılığında her düğümde sonraki (çift bağlıda önceki de) elemanın adresi saklanır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Insertion sort'ta döngüden sonra `A[J+1] = tmp` yazılmalıdır
  - `A[J] = tmp` yazılırsa bütün algoritma yanlış çalışır. Kolay sorulardaki bu tür sınır hataları ciddi puan kaybına yol açar.
  - Her turda ele alınan eleman geçici değişkende tutulur, soldaki büyük elemanlar sağa kaydırılır ve açılan yere yerleştirilir; ters yönde atama yapılmaz.
- Karşılaştırmaya dayalı sıralama algoritmaları tek döngüyle çözülemez
  - İç içe döngü gerekir.
- Algoritmanın doğruluğunu analizle (izleme tablosuyla) gösterin
  - "Daha doğru" gibi belirsiz ifadeler yerine, değişkenlerin değerlerini adım adım izleyerek hangi koşulun doğru olduğu gösterilmelidir.
  - Sınır değerleri (`<` mü `<=` mı, `X` mi `X-1` mi) yanlış seçilirse kod tamamen yanlış çalışabilir.
- Asal sayı testinde `for` ile bütün bölenleri saymak en kötü hatadır
  - İlk bölende çıkılmadığı için gereksiz işlem yapılır; `while` kullanılmalıdır.
- Eratosthenes'in eleği önemli bir algoritmadır
  - İç döngünün `I*I`'dan başlaması ve `2I` artması gereksiz işaretlemeleri önler.
- Akış diyagramında T ve F kolları önce birleştirilir, STOP birleşme noktasına konur.
- Karmaşıklıkta sabitler atılır
  - $n$ yeterince büyüdüğünde $4n+5$ içindeki sabitlerin önemi kalmaz; $O(5n)$ ile $O(n)$ aynı büyüme derecesindedir.

## Kısa Tekrar Notları

- Insertion sort: en kötü $O(n^2)$, en iyi $O(n)$; küçük veri setlerinde ve diziye yeni eleman eklenirken avantajlı.
- Insertion sort döngüsü: `while (J >= 0 && A[J] > tmp)`; çıkışta `A[J+1] = tmp`.
- Naif asal testinde son kontrol `I = X`; `X = 1` sonsuz döngüye girer.
- Asal testinde sınır $\sqrt{X}$'e kadar yeterlidir; 2 ayrıca kontrol edilip yalnız tek sayılar denenir.
- Eratosthenes'in eleği: 0 = asal olabilir, 1 = asal değil; iç döngü `J = I*I`'dan başlar, `2I` artar; mod yok; bellek maliyeti $O(n)$.
- Asal sayılar: kriptografi, hashing, rastgele sayı üretimi.
- Binary search: sıralı dizi, decrease and conquer, $O(\log n)$; koşul `first <= last`.
- Temel işlemler: atama, aritmetik, karşılaştırma, değişken tanımlama.
- Arka arkaya döngüler $O(n)$, iç içe iki döngü genelde $O(n^2)$, matris çarpımı $O(n^3)$.
- Bağlı liste: dağınık bellek, kolay ekleme/silme, fazladan adres alanı.

## Detaylı Açıklamalar

- Insertion sort'un çalışması
  - `5 1 4 3 2 7 6` dizisinde (indisler 0-6) ilk turda 1 ele alınır; 5 ondan büyük olduğu için sağa kayar ve 1 başa yerleşir. İkinci turda 4 ele alınır; 5 sağa kayar, 1 dörtten küçük olduğu için durulur ve 4, 1'in sağına yerleşir: `1 4 5 3 2 7 6`. Üçüncü turda 3 için 5 ve 4 kayar: `1 3 4 5 2 7 6`. Dördüncü turda 2 için ara adımlar `1 3 4 2 5 7 6`, `1 3 2 4 5 7 6`, `1 2 3 4 5 7 6` biçiminde ekrana yazılmıştır (ekrandan, 00:15:00). Son turda 6, 7'nin soluna geçer.
  - Akış diyagramında `J`, ele alınan elemanın bir solundan başlar. Örneğin `1 5 4 ...` durumunda `tmp = 4`, `J = 1` iken `A[1] = 5 > 4` olduğu için 5, `A[2]`'ye yazılır ve `J = 0` olur. `A[0] = 1 > 4` sağlanmadığı için döngü biter. 4'ün konacağı yer artık `J+1 = 1` indisidir.
  - Hocanın vurgusu: döngüden sonra `A[J] = tmp` yazmak bütün algoritmayı bozar. Bu tür hatalar özellikle kolay sorularda puanın kırılma sebebidir.
- Insertion sort'un tercih sebebi
  - Worst case'ler eşit olduğunda best ve average case'e bakılır. Selection sort'un best case'i de $O(n^2)$ olduğu için geride kalır. Bubble sort'ta swap, insertion sort'ta yalnız kaydırma yapıldığı için insertion sort'un atama sayısı daha azdır.
  - Sıralı bir diziye en sona yeni bir eleman (örneğin 0) eklendiğinde insertion sort onu tek turda yerine koyar. Bubble sort'ta ikili karşılaştırma nedeniyle bu tek turda mümkün değildir.
- Asal sayı testinin adım adım iyileştirilmesi
  - Naif çözümde 2'den başlayarak bölen aranır. `X = 37` için `I` 2, 3, ..., 36 değerlerinden geçer; hiçbirinde kalan 0 değildir; `37 mod 37 = 0` olduğunda döngü biter ve `I = 37 = X` olduğu için asal denir (ekrandan, 00:45:00). `X = 36` için döngü `I = 2`'de biter, `2 ≠ 36` olduğu için asal değildir. `X = 2` için `2 mod 2 = 0`, `I = X` olduğu için asaldır.
  - `X = 1` için `1 mod I` hiçbir zaman 0 olmaz ve döngü sonsuza gider; bu çözümde 1 girilmediği varsayılır, gerekirse ayrı kontrol eklenir.
  - İlk iyileştirme: 36'nın bölenleri 2, 3, 4, 6, 9, 12, 18'dir; yarıdan büyük bir bölen yoktur. Bu yüzden `SINIR = X div 2` ile döngüye `I <= SINIR AND X mod I ≠ 0` koşulu yazılabilir.
  - İkinci iyileştirme (ekrandan, 01:05:00): bölenler $\sqrt{36} = 6$'nın iki yanında eşleşir (2-18, 3-12, 4-9). Bu yüzden `SINIR = SQRT(X)` yeterlidir ve sınır değeri dahil edilir (`<=`). 41 için $\sqrt{41} \approx 6.40$, aşağı yuvarlanınca 6 yeterlidir; bir sonraki değişim 49'da (7) olur.
  - Üçüncü iyileştirme (ekrandan, 01:15:00): 2 dışındaki asal sayılar tektir. Önce `X mod 2` kontrol edilir; çift ise asal değildir. Sonra `I = 3`'ten başlanır ve `I = I + 2` ile ilerlenir. Döngü koşulu `I <= SINIR + 1 AND X mod I ≠ 0` olarak yazılmıştır. Derste `X = 5` (asal) ve `X = 6` (asal değil) ile izlendi.
  - Ders sonrası not: tahtadaki son hali, sondaki `I = X` kontrolünü koruyor. Sınır $\sqrt{X}$ olunca `I`, büyük asal sayılarda `X`'e hiç ulaşmaz. Python ile denendiğinde bu akış yalnız 3 ve 5'i asal buluyor; 7, 11, 13 gibi sayıları "asal değil" diyor. Doğru bir son kontrol, döngünün bölen bulamadan sınırı aştığı için mi bittiğine bakmalıdır: `I > SINIR` ise asaldır.
- Eratosthenes'in eleği
  - Başta bütün sayıların asal olabileceği kabul edilir (0). 2'nin katları, sonra 3'ün katları, sonra sıfır kalan her sayının katları 1 yapılır. Böyle yapılırsa 6, 12 gibi sayılar iki kez, 30 üç kez işaretlenir. Bunu önlemek için bir sayının katları karesinden başlatılır: 3 için 9'dan, 5 için 25'ten başlanır; daha küçük katlar zaten daha küçük asallar tarafından işaretlenmiştir.
  - Çift sayıların asal olmadığı bilindiği için ilk iki döngüde tek indisler 0, 4'ten başlayan çift indisler 1 yapılır. Böylece dizinin hepsini sıfırlayıp yarısını yeniden birlemek gerekmez. 2'nin indisi 0 olarak kalır.
  - Eleme döngüsü yalnız tek sayılarda gezer; `A[I]` hâlâ 0 ise iç döngü `I*I`'dan başlar ve `2I` artar. Böylece 3 için 9, 15, 21 işaretlenir; 12 ve 18 gibi çift katlar atlanır.
  - Bir öğrenci yazdırma döngüsünün 3'ten birer artarak gitmesini sorguladı. Hoca düzeltti: yazdırma döngüsü ikişer artmalı ve 2 ayrıca yazdırılmalıdır.
  - Akış diyagramı 1 tabanlı indisle düşünülmüştür; C'de 0 tabanlı dizide indisler ayarlanmalıdır. Dizi statik tanımlanır ya da `calloc` ile açılırsa başlangıç değerleri sıfır olur.
  - Bu yöntem $n = 1\,000\,000$ için bir milyonluk dizi ister. Bu yüzden küçük sayılar için uygundur. Çok büyük asal sayılar başka yöntemlerle bulunur.
- Asal sayıların uygulamaları
  - Kriptografide, özellikle açık anahtarlı şifrelemede kullanılırlar. Hash tablolarında $O(1)$ erişim sağlayan hashing'de ve rastgele sayı üreteçlerinde de kullanılırlar.
  - Hoca sezgisini şöyle anlattı: bileşik bir sayı ile mod alındığında (örneğin mod 2) birçok sayı aynı sonuca düşer. Asal sayılar ise kendisinden önceki bütün değerlere ulaşmak için bir yol sunar.
- Binary search
  - `1 3 5 6 8 12 22 35` dizisinde 3 aranırken (ekrandan, 02:20:00): `first = 0`, `last = 7`, `mid = 3`; `A[3] = 6 > 3` olduğu için `last = 2`, `mid = 1`; `A[1] = 3` bulunur, `found = 1`.
  - `found` yerine döngü koşulu `A[mid] ≠ X` yazılabilir; o zaman döngü sonrası kontrol `A[mid] = X` ya da `first > last` olur. Hoca bu seçeneklerin de uç durumlarda dikkatle analiz edilmesi gerektiğini söyledi.
  - Böl ve yönette (merge sort, quicksort) iki yarıyla da ilgilenilir; azalt ve yönette yalnız biriyle.
- Algoritma analizi
  - Örnek kod (ekrandan, 02:35:00):

    ```c
    int i, m=1, n;
    for (i=0; i<n; i++){
        m=i*m;
    }
    ```

  - İşlem sayıları: değişken tanımlama 3, atama $n+2$ (`m=1`, `i=0` ve $n$ kez `m=i*m`), küçüktür karşılaştırması $n$, artırma $n$, çarpma $n$; toplam $4n+5$, yani $O(n)$.
  - Ders sonrası not: `i<n` karşılaştırması döngü sona ererken bir kez daha yapıldığı için tam sayı $n+1$'dir. Bu fark $O(n)$ sonucunu değiştirmez.
  - Algoritmaları çalışma süresiyle karşılaştırmak için aynı donanım ve yazılım şartlarında gerçekleme gerekir. Döngülere bakarak yapılan teorik analiz bu bağımlılığı ortadan kaldırır ve karmaşıklığı girdi boyutuna göre ifade eder.
  - Minimum ve maksimumu iki ayrı döngüde bulmak $O(n + n) = O(2n) = O(n)$ eder (ekrandan, 02:40:00). Yine de tek döngüde çözmek daha iyidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
