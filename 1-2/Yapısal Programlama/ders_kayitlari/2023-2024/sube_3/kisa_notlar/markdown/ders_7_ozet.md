# Ders 7 Çalışma Özeti

## Genel Konular

- `<stdlib.h>` içindeki bellek ayırma fonksiyonları (ekrandan, 00:15:00)
  - `void* malloc(total_size_in_bytes)`: istenen bayt kadar ardışık yer ayırır, bloğun başlangıç adresini döndürür. İçerik sıfırlanmaz; o anda bellekte ne varsa o gelir.
  - `void* calloc(number_of_elements, element_size)`: iki parametre alır; toplam alan yine $n \times$ eleman boyutudur. Ayrılan bütün baytları sıfırlayarak döndürür.
  - `void* realloc(void *prev_ptr, total_size_in_bytes)`: daha önce ayrılmış bloğun boyunu değiştirir. Gerekirse bloğu yeni bir yere taşır ve yeni adresi döndürür. Eski içerik korunur, eklenen kısım sıfırlanmaz.
  - Hepsi `void*` döndürür; dönen işaretçi, saklanacak veri türünün işaretçisine dönüştürülür (cast).
  - `free(ptr)`: ayrılan alanı serbest bırakır; parametre olarak alanın başlangıç işaretçisi verilir.
- Bayt hesabı ve `sizeof`
  - 100 tamsayı için 400 bayt istenir, ama tür boyutu platforma göre değişebileceği için `100 * sizeof(int)` yazmak en sağlam yoldur.
  - `calloc` için aynı alan `calloc(100, sizeof(int))` ile istenir.
- `malloc`, `calloc` ve `realloc` davranışının denenmesi (ekrandan, 00:25:00, 00:35:00)
  - `malloc` ile alınan 100 tamsayılık alan yazdırıldığında rastgele (çöp) değerler görüldü; `calloc` ile alınan alanın hepsi 0 çıktı.
  - Alana `*(ptr1+i) = i*10` ile 0, 10, ..., 150 yazıldı, sonra `realloc` ile alan iki katına çıkarıldı. Derste dönen adres eski adresle aynı çıktı (yer varsa blok taşınmaz); ilk 16 eleman korundu, yeni eklenen kısım rastgele değerlerle geldi.
- Tek boyutlu dinamik dizi
  - Sabit boyutlu dizide kapasite koda gömülür (hard-coded); boyut çalışma anında kullanıcıdan geliyorsa `malloc`/`calloc` kullanılır.
  - Yer ayrılamazsa işaretçi `NULL` olur; bunu kontrol edip sıfır olmayan bir çıkış koduyla (`return -1;`) çıkmak doğru uygulamadır.
- İki boyutlu dinamik alan (matris) (ekrandan, 00:40:00, 00:45:00)
  - `int **mat;` önce satır sayısı kadar `int*` için yer: `mat = (int **) malloc(rows * sizeof(int *));`
  - Sonra her satır için sütun sayısı kadar `int`: `mat[i] = (int *) malloc(cols * sizeof(int));`
  - Serbest bırakma ters sırada ve eşlenik biçimde: önce döngüyle her `mat[i]`, en sonda tek `free(mat)`.
  - `*mat[0]` değil `mat[0]` ilk satırın başlangıcını gösterir; `mat[0][1]` elemanı işaretçi aritmetiğiyle `*(*(mat+0)+1)` diye de yazılabilir.
- Satırları farklı uzunlukta (düzensiz) iki boyutlu alan (ekrandan, 00:50:00)
  - Her satırın aynı uzunlukta olması gerekmez. Örneğin yalnız bir köşegenin bir tarafıyla çalışılacaksa her satıra bir eksik eleman ayrılabilir; bu alanı işleyen kod da aynı satır uzunluklarını izlemelidir.
- Dinamik sıralama: selection sort'un dinamik bellek ve fonksiyonlarla yeniden yazılması (ekrandan, 01:20:00 - 02:00:00)
  - Eski çözüm sabit dizi ve global değişken kullanıyordu. Yeni çözümde dizi `malloc` ile kullanıcının istediği kadar açılır, işaretçi ve eleman sayısı fonksiyonlara parametre olarak verilir; global değişkene gerek kalmaz.
  - Fonksiyonlar: `printList(int *list, int n)`, `getPosOfMin(int *list, int n, int fromPos)`, `selectionSort(int *b, int n)`, ders içinde eklenen `enterList(int *p, int n)`, `swap(int *a, int *b)` ve `int* allocateMemoryForInt(int n)`.
  - Örnek girdi: 57 96 15 45 33 48 76 23; sıralı çıktı: 15 23 33 45 48 57 76 96.
- İki boyutlu karakter alanı ve işaretçi ifadeleri (StringMatrixOps) (ekrandan, 02:10:00 - 02:40:00)
  - `char **text` `calloc` ile 3 satır × 64 sütun açıldı ve `strcpy` ile doldurdu; `char *mat[ROWS]` ise string sabitleriyle ilk değer verilmiş bir işaretçi dizisidir.
  - `bp = text[0]`, `mp = text[1]` iken 16 `printf` ifadesinin çıktısı önce tahmin edildi, sonra çalıştırılarak doğrulandı.
  - `text[0][0] = 'X'` çalışır; `mat[0][0] = 'X'` programı çökertir, çünkü string sabitleri değiştirilemez (immutable).

## Hocanın Özellikle Vurguladığı Kısımlar

- Her ayırmanın eşlenik bir `free`'si olmalı
  - Parantez açıp kapatmak gibi: tek `malloc` ile alınan alan tek `free` ile, döngüyle alınan satırlar döngüyle bırakılır; en son açılan ilk kapanır.
  - `free` alanın başlangıç adresini ister. Bu yüzden başlangıç işaretçisi (`ptr1++`, `p++` gibi) değiştirilmez; elemanlara `*(ptr1+i)` biçiminde erişilir.
- Yer ayrılamadıysa kontrol et
  - `NULL` kontrolü yapılmalı ve sıfır olmayan kodla çıkılmalı; bundan sonraki örneklerde ve sınavlarda bu kontrol beklenir.
- `realloc` eklenen alanı sıfırlamaz
  - `calloc`'un sıfırladığı alana dayanan bir algoritmada `realloc` sonrası yeni kısım elle (döngüyle) sıfırlanmalıdır.
- Matris için ilk ayırmada `sizeof(int *)`, satırlar için `sizeof(int)`
  - Satır işaretçilerinin dizisi `int*` elemanlardan, her satır `int` elemanlardan oluşur; `sizeof(int *)` içindeki yıldız unutulmamalıdır.
- Fonksiyona işaretçinin kendisi gönderilir
  - `printList(p, n)`, `swap(b+i, b+minPos)` gibi; `*p` ya da `*(b+i)` gönderilirse değer gider ve derleyici "makes pointer from integer without a cast" uyarısı verir (ekrandan, 01:55:00).
  - Dinamik alanla çalışan fonksiyonlara başlangıç işaretçisiyle birlikte eleman sayısı da mutlaka verilmelidir.
- `char *bp, *mp;` bildiriminde yıldız değişkene aittir
  - Bu satır `char *bp; char *mp;` ile aynıdır; `*mp` otomatik olarak `**mp` olmaz, boşlukların yeri önemsizdir.

## Kısa Tekrar Notları

- `malloc(n * sizeof(T))`: sıfırlamaz. `calloc(n, sizeof(T))`: sıfırlar. Toplam alan aynı.
- `realloc(eski, yeniToplamBayt)`: yer varsa aynı adres, yoksa taşır; eski içerik korunur, yeni kısım sıfırlanmaz.
- Dönen `void*` her zaman uygun türe cast edilir.
- `NULL` kontrolü + `return -1;` (fonksiyon içinde `exit(-1);`).
- Matris: `int **mat` → `malloc(rows * sizeof(int*))` → her satıra `malloc(cols * sizeof(int))` → döngüyle `free(mat[i])` → `free(mat)`.
- Satır uzunlukları farklı olabilir (düzensiz dizi).
- Dinamik dizi + fonksiyonlar = global değişken gerekmez; işaretçi ve `n` parametre olarak gider.
- `swap` gibi kalıcı değişiklik yapan fonksiyona adres gönderilir.
- `mp` bir satırın başını gösteriyorsa `mp+1` bir sonraki karakterden başlayan alt stringdir.
- `*(*(text+1)+2)` = `text[1][2]`; `**text` = `text[0][0]`.
- Karakterler sayıdır: `'G' - 'A'` = 71 − 65 = 6.
- String sabitleri (`char *mat[] = {"..."}`) okunabilir ama değiştirilemez.

## Detaylı Açıklamalar

- **Bellek fonksiyonları.** Ders, slayttaki dört fonksiyonla başladı (ekrandan, 00:15:00). `malloc` tek parametre (toplam bayt) alır; `calloc` eleman sayısı ve eleman boyutu olmak üzere iki parametre alır ve alanı sıfırlar. `realloc`'a önceki bloğun işaretçisi ve yeni toplam boyut verilir. Pratikte "alanı genişletiyor" gibi görünse de arka planda bellek yöneticisi yeni boyutu kesintisiz verebilecek bir yer arar; mevcut bloğun arkasında yer varsa adres değişmez, yoksa blok taşınır ve yeni adres döner. Dönen işaretçi yine eski işaretçi değişkenine atanabilir.

- **Deneme programı.** Dev-C++'ta yazılan programda (ekrandan, 00:25:00) `ptr1 = (int*) malloc(SIZE*sizeof(int));` ve `ptr2 = (int*) calloc(SIZE, sizeof(int));` ile iki alan alındı, adresleri ve içerikleri yazdırıldı. `malloc` alanında rastgele değerler, `calloc` alanında hep 0 görüldü. Sonra `SIZE` 16 yapıldı (ekrandan, 00:30:00), `ptr1` 0, 10, ..., 150 ile dolduruldu ve `ptr2 = (int*) realloc(ptr1, SIZE*sizeof(int)*2);` çağrıldı (ekrandan, 00:35:00). Derste dönen adres aynıydı; ilk 16 değer korunmuş, sonraki 16 eleman rastgele gelmişti.

  > Ders sonrası not: Ekrandaki kodda `realloc`'tan sonra hem `free(ptr1)` hem `free(ptr2)` çağrılıyor (ekrandan, 00:35:00). `realloc` başarılı olduysa eski işaretçi artık geçersizdir; adres aynı kaldıysa bu aynı bloğu iki kez serbest bırakmak (double free) olur. Yalnız `free(ptr2)` yazılmalıdır. Derste programın bir denemede takılması büyük olasılıkla bundan kaynaklanıyordu. Ajan bu kodu `free(ptr2)` ile düzeltip gcc ile derleyip çalıştırdı; ilk 16 değer korundu (adresin değişip değişmemesi sisteme bağlıdır).

- **İki boyutlu alan.** `int **mat` için ortaya çıkan yapı, satır sayısı kadar satır işaretçisi ve her birinin gösterdiği sütun sayısı uzunluğunda `int` dizileridir (ekrandan, 00:50:00, Excel şeması). `mat[0]`, `mat[1]`, `mat[2]` satırların başlangıçlarını gösteren işaretçiler; `mat[0][1]` ise bir elemandır. Kod (ekrandan, 00:45:00):

  ```c
  mat = (int **) malloc( n * sizeof(int *) );
  if(mat == NULL) {
     printf("%s:%d>Can not allocate memory for the array...\n",__FILE__, __LINE__);
     return -1;
  }
  for(i = 0; i < n; i++) {
     mat[i] = (int *)malloc(m * sizeof(int) );
  }
  //use the memory and then
  for(i = 0; i < n; i++) {
     free(mat[i]);
  }
  free(mat);
  ```

  Derste değişken adlarının anlamlı olması için `n`, `m` yerine `rows`, `cols` kullanılması önerildi. Program 100 × 50 ve 100 × 200 boyutlarıyla sorunsuz çalıştı.

- **Dinamik sıralama.** Kullanıcıdan eleman sayısı alınır, `p = (int*) malloc(n * sizeof(int));` ile yer açılır, `NULL` ise "Bellek ayrilamadi" yazılıp çıkılır, sayılar `scanf("%d", p+i)` ile okunur (ekrandan, 01:40:00). `selectionSort` her adımda `getPosOfMin(b, n, i)` ile `i`'den itibaren en küçük elemanın yerini bulur, gerekiyorsa yer değiştirir (ekrandan, 01:45:00). Ders boyunca kod adım adım modülerleştirildi: okuma `enterList`'e, yer değiştirme `swap`'a, bellek ayırma da `allocateMemoryForInt`'e taşındı. Son fonksiyon içinde `return -1` yerine `exit(-1)` kullanıldı, çünkü fonksiyondaki `return` yalnız fonksiyondan döner, programı bitirmez (ekrandan, 02:00:00). Ajan bu son hali gcc ile derleyip derste girilen 8 sayıyla çalıştırdı; çıktı derstekiyle aynıdır.

- **StringMatrixOps.** `text` dinamik, `mat` sabit string dizisidir; içerikleri `"012345\n"`, `"6789AB\n"`, `"CDEFGH\n"`. Tahmin edilen ve çalıştırılarak doğrulanan çıktılar: (#1) `mp` → 6789AB, (#2) `mp+1` → 789AB, (#3) `mp+2` → 89AB, (#5) `*text` → yalnız ilk satır 012345 (satır sonundaki `'\0'` yüzünden), (#7) `*bp` → 0, (#9) `*(bp+2)` → 2, (#11) `**text` → 0, (#12) `*(*(text+1)+2)` → 8, (#13) `*((text[1])+3)` → 9, (#14) `*(*(mat+1))+3` → 9, (#15) `*(*(mat+1)+2)` → 8, (#16) `mat[2][4]-mat[1][4]` → 'G' − 'A' = 6. #4, #6, #8, #10 hatalı (buggy) ifadelerdir: iki boyutlu işaretçiyi `%s` ile ya da bir adresi `%c` ile yazdırmaya çalışırlar; ekranda anlamsız karakterler çıktı (ekrandan, 02:30:00, 02:40:00).

  > Ders sonrası not: Hoca #14'ün #13 ile işaretçi aritmetiği açısından aynı yere denk geldiğini söyledi. Ekrandaki ifade `*(*(mat+1))+3` biçimindedir; burada `+3` yıldızın dışında olduğu için `mat[1][0]` karakterine ('6') 3 eklenir ve '9' elde edilir. Sonuç aynı çıksa da bu bir karakter aritmetiğidir, adres aritmetiği değildir. Ajan bunu gcc ile çalıştırarak doğruladı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
