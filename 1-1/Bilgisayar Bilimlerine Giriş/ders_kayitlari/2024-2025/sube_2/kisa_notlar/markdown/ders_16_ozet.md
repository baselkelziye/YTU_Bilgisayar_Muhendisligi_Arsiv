# Ders 16 Çalışma Özeti

## Genel Konular

- Önceki konudan bağlantı: sıralı dizide arama
  - Sıralı olma özelliği kullanılarak ikili arama (binary search) ile arama $\log_2 n$ mertebesine iner. Hoca, algoritma analizi derslerinde sıralı dizide aramanın bu mertebeden daha aşağı inemeyeceğinin gösterileceğini belirtti.
- Sıralama probleminin tanımı
  - Sıralama: aynı türden nesnelerden oluşan bir koleksiyonu büyüklük-küçüklük açısından mantıksal bir düzene sokmaktır (ekrandan, 00:10:00).
  - Girdi: $\{a_1, a_2, \dots, a_n\}$. Çıktı: girdinin öyle bir $\{a_1', a_2', \dots, a_n'\}$ permütasyonu ki $a_1' \le a_2' \le \dots \le a_n'$ (ekrandan, 00:10:00).
  - Permütasyon olması: çıktıdaki bütün elemanlar girdiden gelir, her eleman aynı sayıda tekrar eder, dışarıdan değer eklenmez.
  - Örnek (ekrandan, 00:10:00): girdi `8 2 4 4 4 9 3 6` (üç 4 farklı renkte: siyah, kırmızı, gri). Çıktı `2 3 4 4 4 6 8 9` her üç renk dizilimiyle de doğrudur; değişen yalnız eşit elemanların sırasıdır.
  - Kullanım alanları: transaction processing, kombinatoryal optimizasyon, astrofizik, moleküler dinamik, dilbilim, genbilim, hava tahmini. Slaytta QuickSort'un 20. yüzyılın en iyi 10 algoritmasından biri seçildiği yazıyor (ekrandan, 00:10:00).
- Sıralama algoritmalarının değerlendirilmesi (ekrandan, 00:15:00)
  - Performans: çalışma zamanı; karşılaştırma ve yer değiştirme sayısıyla ölçülür. Algoritma yer değiştirme ya da karşılaştırma yapmıyorsa dizi erişim sayısına bakılır.
  - Ekstra bellek:
    - Yerinde sıralama (in-place): sabit sayıda geçici değişken ya da küçük bir fonksiyon çağrı yığıtı dışında ek alan kullanmaz. Benzetme: raftaki kitapları rafın üzerinde, tek elde bir kitap tutarak sıralamak.
    - Harici bellekte sıralama (out-of-place): girdi boyutunda ek alan gerekir. Benzetme: kitapları yere döküp oradan sırayla rafa dizmek.
  - Tekrar eden değerler:
    - İstikrarlı (stable): girdide tekrar eden değerler çıktıda aynı sırayla yer alır.
    - İstikrarsız (unstable): tekrarların yeri garanti edilmez.
    - Gerçek hayat örneği: yaşa göre sıraya giren bir kuyrukta aynı yaştakilerin geliş sırasını korumak gerekiyorsa stable sıralama kullanılır. Böyle bir gereksinim yoksa genelde daha hızlı olan unstable yöntemler seçilebilir.
- Bubble Sort (kabarcık sıralama)
  - Dizi elemanları baştan sona ikişer ikişer karşılaştırılır, büyük olan sona taşınır. Her turda kalan elemanların en büyüğü kabarcık gibi sona çıkar (ekrandan, 00:25:00).
  - Sözde kod (ekrandan, 00:25:00):

    ```text
    input: n, A[n]
    for i <- 1 to n-1 do
      for j <- 1 to n-i do
        if A[j+1] < A[j]
          tmp    <- A[j]
          A[j]   <- A[j+1]
          A[j+1] <- tmp
    ```

  - İç döngü $n-i$'ye kadar gider; çünkü her turda sondaki bir eleman daha yerini bulmuştur.
  - Karşılaştırma sayısı $(n-1) + (n-2) + \dots + 1 = \frac{n(n-1)}{2}$, yani $n^2$ mertebesindedir.
  - En kötü durum ters sıralı dizidir: her karşılaştırmada yer değiştirme yapılır. `6 4 2 1` için 6 karşılaştırma, 6 yer değiştirme (ekrandan, 00:45:00).
  - En iyi durum sıralı dizidir: `1 2 4 6` için yine 6 karşılaştırma, 0 yer değiştirme.
  - İyileştirme: bir turda hiç yer değiştirme olmazsa kalan kısım sıralıdır; bayrak (flag) değişkeniyle erken durulur. Bunun için `for` yerine `while` döngüsü kullanılır. En kötü durum yine $n^2$ mertebesindedir.
- Selection Sort (seçmeli sıralama)
  - Her turda kalan elemanların en küçüğü (ya da en büyüğü) seçilir ve sıradaki yere yerleştirilir (ekrandan, 00:55:00).
  - Sözde kod (ekrandan, 00:55:00):

    ```text
    Input: n, A[n]
    for i <- 1 to n-1 do
      min <- i
      for j <- (i+1) to n do
        if A[j] < A[min]
          min <- j
      tmp    <- A[i]
      A[i]   <- A[min]
      A[min] <- tmp
    ```

  - Karşılaştırma sayısı yine yaklaşık $n^2/2$; ama her dış turda tek yer değiştirme yapıldığı için toplam yer değiştirme $n-1$, yani $n$ mertebesindedir.
  - Erken durma stratejisi uygulanamaz: kalanların en küçüğünü bulmak için kalan kısmın tamamına bakmak gerekir.
  - Yerinde çalışır; yalnız bir `tmp` gözü kullanır.
- Insertion Sort (eklemeli sıralama)
  - İskambil kağıtlarını elde sıralamaya benzer: sıradaki yeni eleman alınır, önceki sıralı kısımla karşılaştırılarak olması gereken yere taşınır (ekrandan, 01:15:00).
  - Slayttaki sayılar: karşılaştırma $\sim N^2/2$, yer değiştirme $\sim N^2/2$ (ekrandan, 01:15:00).
  - Sözde kod (ekrandan, 01:20:00):

    ```text
    INSERTION_SORT(A, n)
    1. for i <- 2 to n
    2.   key <- A[i]
    3.   // A[i]'yi sıralı A[1..i-1] dizisine ekle
    4.   j <- i
    5.   while j > 1 and A[j-1] > key
    6.     A[j] <- A[j-1]
    7.     j <- j - 1
    8.   A[j] <- key
    ```

  - En kötü durum ters sıralı dizi (`6 4 2 1`: 6 karşılaştırma, 6 kaydırma); en iyi durum sıralı dizi (`1 2 4 6`: 3 karşılaştırma, 0 kaydırma).
  - Kısmen sıralı girdilerde (blok blok sıralı parçalar) doğrusal zamana yakın çalışır.
- Kararlılık (stability) karşılaştırması
  - `4 2 2' 6` girdisiyle (ikinci 2 noktalı) üç algoritma da çıktıda `2 2' 4 6` sırasını korudu (ekrandan, 01:40:00).
  - Sonucu belirleyen, yer değiştirme koşulunun kesin (`<` ya da `>`) yazılmasıdır. Koşul `<=` yazılırsa eşit elemanlar yer değiştirir ve kararlılık bozulur.
- Daha hızlı yöntemlere kısa bakış
  - QuickSort ortalamada $n \log n$ mertebesindedir, yerinde çalışır ama kararlı değildir ve en kötü durumda $n^2$'ye çıkabilir.
  - MergeSort $n \log n$'i garanti eder ama harici bellek (out-of-place) ister.
  - En iyi algoritma, duruma göre kısıtları (hız, bellek, kararlılık) karşılayan algoritmadır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Akış diyagramında okunmayan değer kullanılamaz
  - Girdi kutusunda yalnız `A[n]` okuyup `n`'i okumamak hatadır. Önce `n`, sonra `A[n]` okunur.
- Akış diyagramında dile özgü gösterim kullanılmaz
  - Bir işlem kutusuna `i, tmp, A` gibi değişken tanımları yazmak bir şey ifade etmez; atama yoksa böyle kutu çizilmez.
  - For döngüsü kutusunda üç alan vardır: ilk değer ataması (`i = 1`), artım (`1` ya da `-1`) ve son değer (`n`, `n-k`). `i++`, `i < n`, `==` gibi C gösterimleri kullanılmaz.
- Anlamlı değişken adları
  - `a, b, c, d` yerine `maxIndis`, `minIndis` gibi adlar kullanılması okunurluğu artırır.
- Karşılaştırma ve yer değiştirme sayısı birlikte değerlendirilmeli
  - Selection Sort'un Bubble Sort'a tek üstünlüğü, toplam yer değiştirme sayısını $n$ mertebesine indirmesidir.
  - Insertion Sort en kötü durumda $n^2$ yer değiştirme yapsa da kısmen sıralı girdide çok hızlıdır.
- Kararlılık uygulamaya bağlıdır
  - Koşulun `<` mı `<=` mi yazıldığı, algoritmanın kararlı olup olmadığını değiştirebilir.

## Kısa Tekrar Notları

- Sıralama: girdinin $a_1' \le a_2' \le \dots \le a_n'$ koşulunu sağlayan bir permütasyonunu üretmek.
- Değerlendirme ölçütleri: performans (karşılaştırma + yer değiştirme), ekstra bellek (in-place / out-of-place), kararlılık (stable / unstable).
- Bubble Sort: komşuları karşılaştır, büyüğü sona taşı; $\frac{n(n-1)}{2}$ karşılaştırma; en kötü durumda aynı sayıda yer değiştirme; bayrakla erken durdurulabilir.
- Selection Sort: kalanların en küçüğünü seç ve öne koy; $\sim n^2/2$ karşılaştırma, $n-1$ yer değiştirme; erken durma yok.
- Insertion Sort: yeni elemanı sıralı kısma ekle; en kötü $\sim n^2/2$ karşılaştırma ve kaydırma, en iyi $n-1$ karşılaştırma; kısmen sıralı girdide çok iyi.
- Üçü de yerinde çalışır.
- `8 5 2 6 9 3 1 4 0 7` dizisi üç algoritmayla da `0 1 2 ... 9` sonucunu verir.
- QuickSort: ortalama $n \log n$, yerinde, kararlı değil. MergeSort: $n \log n$ garantili, ek bellek ister.

## Detaylı Açıklamalar

- **Bubble Sort örneği.** Derste `8 5 2 6 9 3 1 4 0 7` dizisi (0-9 rakamları birer kez) tablo üzerinde adım adım izlendi (ekrandan, 00:35:00 ve 00:40:00). İlk turda (i = 0) 8 sağa doğru 9'u görene kadar taşınır; sonra 9 sona kadar gider ve tur sonunda dizi `5 2 6 8 3 1 4 0 7 9` olur. İkinci turdan sonra `2 5 6 3 1 4 0 7 8 9` olur. i = 3 turunun başında dizi `2 5 3 1 4 0 6 | 7 8 9` durumundadır (gri kısım yerini bulmuş elemanlar). Turlar böyle sürer ve son turda (i = 8) yalnız `0` ile `1` karşılaştırılır (ekrandan, 00:45:00). Toplam 45 karşılaştırma yapılır; bu, $\frac{10 \cdot 9}{2} = 45$ formülüyle uyumludur (python ile doğrulandı). Hoca, karşılaştırmaların her turda bir azalarak "üçgen" biçiminde gittiğini vurguladı.
- **Bubble Sort en kötü ve en iyi durum.** `6 4 2 1` dizisinde ilk turda 6 sona taşınır (`4 2 1 | 6`), ikinci turda 4 (`2 1 | 4 6`), üçüncü turda 2 ile 1 yer değiştirir: 3 + 2 + 1 = 6 karşılaştırma ve 6 yer değiştirme (ekrandan, 00:45:00). Sıralı `1 2 4 6` dizisinde de 6 karşılaştırma yapılır ama hiç yer değiştirme olmaz. Yani bayraksız Bubble Sort her durumda $n^2$ mertebesinde karşılaştırma yapar.
- **Bubble Sort C kodu.** Hoca slaytta `#define n 5` ve `{62, 25, 8, 23, 17}` dizisiyle Bubble Sort'un C kodunu gösterdi: dış döngü `0`'dan `n-1`'e, iç döngü `0`'dan `n-i-1`'e gider, komşular karşılaştırılıp gerekirse `tmp` ile yer değiştirilir, sonunda dizi yazdırılır. <!-- BELİRSİZ: Bubble Sort C kodunun slaytı karelerde yok (00:33:03 civarı); kodun tam metni altyazıdan kurulamadı. -->
- **Selection Sort C kodu.** Slayttaki kod (ekrandan, 01:00:00) aynı diziyi kullanır; `mi` en küçük elemanın indisidir:

  ```c
  #include <stdio.h>
  #define n 5
  int main(){
      int arr[n] = {62, 25, 8, 23, 17};
      int i,j,mi,tmp;
      for (i = 0; i < n-1; i++){
          mi = i;
          for (j = i+1; j < n; j++)
              if (arr[j] < arr[mi])
                  mi = j;
          tmp = arr[mi];
          arr[mi] = arr[i];
          arr[i] = tmp;
      }
      for (i=0; i < n; i++)
          printf("%d ", arr[i]);
      printf("\n");
      return 0;
  }
  ```

  Bu kod `gcc -Wall` ile derlendi ve çalıştırıldı; çıktı `8 17 23 25 62` oldu.
- **Selection Sort örneği.** Aynı `8 5 2 6 9 3 1 4 0 7` dizisinde her satırda `i` ve en küçüğün indisi (`min`) yazıldı (ekrandan, 01:05:00 ve 01:10:00). Bulunan (i, min) çiftleri sırasıyla (0, 8), (1, 6), (2, 2), (3, 5), (4, 7), (5, 6), (6, 6), (7, 9), (8, 8) oldu. Örneğin ilk turda en küçük değer 0, 8. gözdedir; 0. gözdeki 8 ile yer değiştirir ve dizi `0 5 2 6 9 3 1 4 8 7` olur. `min = i` olan turlarda eleman kendi kendisiyle yer değiştirir. Toplam 45 karşılaştırma, 9 yer değiştirme (python ile doğrulandı). Ters sıralı `6 4 2 1` dizisinde 6 karşılaştırma ama yalnız 3 yer değiştirme yapılır (`1 4 2 6` → `1 2 4 6` → 4 kendisiyle); Bubble Sort'ta bu sayı 6'ydı.
- **Insertion Sort örneği.** Kart benzetmesinde destede sırayla 4, 5, 2, 10, 7 çekilir: 5 için yer değiştirme gerekmez; 2 önce 5'in, sonra 4'ün soluna geçer (`2 4 5`); 10 olduğu yerde kalır; 7, 10'un soluna geçer ve 5'te durur (`2 4 5 7 10`). Tabloyla izlenen `8 5 2 6 9 3 1 4 0 7` dizisinde (ekrandan, 01:25:00 ve 01:30:00) key = 9 için tek karşılaştırma yeterli olur; key = 1 ve key = 0 ise sıralı kısmın en başına kadar kaydırılır. Ara durumlar: key 3 sonrası `2 3 5 6 8 9`, key 1 sonrası `1 2 3 5 6 8 9`, key 4 sonrası `1 2 3 4 5 6 8 9`, key 0 sonrası `0 1 2 3 4 5 6 8 9`, key 7 sonrası `0 1 ... 9`. Bu dizide toplam 33 karşılaştırma ve 28 kaydırma yapılır (python ile sayıldı; derste sayı verilmedi).
- **Kararlılık örneği.** `4 2 2' 6` girdisinde (ekrandan, 01:40:00): Bubble Sort'ta `2 < 2'` yanlış olduğu için iki 2 yer değiştirmez; Selection Sort'ta `2' < 2` yanlış olduğu için en küçük olarak ilk 2 seçilir; Insertion Sort'ta `2 > 2'` yanlış olduğu için kaydırma durur. Üçünde de çıktı `2 2' 4 6` olur.
- **Ders sonrası not (karşılaştırma sayısı):** Hoca 4 elemanlı örnekte karşılaştırma sayısını bir an "$(n-1)^2 = 9$'a yakın" diye yorumladı. Doğrusu: bayraksız Bubble Sort'ta karşılaştırma sayısı $\frac{n(n-1)}{2} = 6$'dır; bu da $n^2$ mertebesindedir.
- **Ders sonrası not (Bubble Sort özetinde yer değiştirme):** Hoca özet kısmında Bubble Sort'un hem en iyi hem en kötü durumda $n^2$ yer değiştirmeye ihtiyaç duyduğunu söyledi. Kendi örneğinde gösterdiği gibi en iyi durumda (sıralı dizi) yer değiştirme sayısı 0'dır; en iyi ve en kötü durumda $n^2$ olan karşılaştırma sayısıdır.
- **Ders sonrası not (Selection Sort ve kararlılık):** Derste `4 2 2' 6` örneğinde Selection Sort kararlı çıktı verdi. Ancak uzak elemanları yer değiştirdiği için Selection Sort genel olarak kararlı değildir: örneğin `4 4' 2` girdisinde ilk turda 4 ile 2 yer değiştirir ve sonuç `2 4' 4` olur (python ile denendi). Hoca da sonucun başka girdilerle denenmesini önerdi.
- **Ders sonrası not (MergeSort):** Hoca MergeSort'ta kararlılık sorunu olduğunu söyledi. Standart MergeSort, birleştirmede eşitlik durumunda soldaki eleman önce alınırsa kararlıdır (hoca büyük olasılıkla belirli bir uygulamayı kastetti); asıl dezavantajı ek bellek (out-of-place) gerektirmesidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
