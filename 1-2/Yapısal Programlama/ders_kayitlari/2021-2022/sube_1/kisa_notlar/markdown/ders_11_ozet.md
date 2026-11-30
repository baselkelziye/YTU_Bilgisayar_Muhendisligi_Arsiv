# Ders 11 Çalışma Özeti

## Genel Konular

- Dinamik bellek yönetimine neden ihtiyaç duyulur?
  - Sabit boyutlu dizide kullanıcı daha az eleman girerse ayrılan yerin bir kısmı boşa gider; daha fazla eleman gerekirse kaynak koddaki sabiti değiştirip programı yeniden derlemek gerekir.
  - Dinamik bellek ayırmayla dizi ve matrisler çalışma anında, kullanıcının istediği boyutta oluşturulur.
- Bellek ayırma fonksiyonları (ekrandan, 00:10:00)
  - `void* malloc(total_size_in_bytes)`: istenen bayt kadar yer ayırır, bloğun başlangıcını `void*` olarak döndürür. Dönen işaretçi kullanılacak türe dönüştürülür (cast), ör. `(int*)`.
    - Boyut `100 * sizeof(int)` biçiminde verilir; `int` için kafadan 4 yazmak doğru değildir, çünkü başka platformda `int` farklı büyüklükte olabilir.
    - Ayrılan bölgede önceki programlardan kalan rastgele veriler bulunabilir.
  - `void* calloc(number_of_elements, element_size)`: malloc gibidir ama iki parametre alır ve ayrılan baytları sıfırlar. Toplam boyut yine `n * element_size` olur. Sıfırlamanın küçük bir ek maliyeti vardır.
  - `void* realloc(void *prev_ptr, total_size_in_bytes)`: daha önce ayrılmış bloğun boyutunu değiştirir.
    - İkinci parametre eklenecek miktar değil, bloğun yeni toplam boyutudur.
    - Bloğun hemen arkası başka amaçla kullanılıyorsa blok veri kaybı olmadan başka bir yere taşınır ve yeni başlangıç adresi döndürülür.
    - Genişletilen kısım sıfırlanmış kabul edilmemelidir; önceki içerik korunur.
  - `void free(void *ptr)`: malloc, calloc ya da realloc ile ayrılmış bloğu serbest bırakır.
- Bir boyutlu dinamik dizi
  - `int *list; list = (int*) malloc(n * sizeof(int));` ya da `list = (int*) calloc(n, sizeof(int));`
  - Dönen işaretçi `NULL` ise bellek ayrılamamıştır; durum bildirilir ve fonksiyondan `return` ile ya da `exit(1)` ile çıkılır.
- İki boyutlu dinamik matris (ekrandan, 00:20:00)
  - `int **mat;` kullanılır. n satır, m sütunluk matris bellekte n tane m elemanlı satır dizisi, yani bir "işaretçi dizisi" (array of pointers) olarak düşünülür.
  - Önce `mat = (int**) malloc(n * sizeof(int*));` ile n tane satır işaretçisi için yer ayrılır ve NULL kontrolü yapılır.
  - Sonra her satır için `mat[i] = (int*) malloc(m * sizeof(int));` ile m elemanlık yer ayrılır.
  - Serbest bırakma ters sırada yapılır: önce her `mat[i]`, en son `mat`.
- Örnek 1: Dinamik dizi üzerinde bubble sort ve selection sort
  - Eleman sayısı kullanıcıdan alınır, malloc ile yer ayrılır, elemanlar `scanf("%d", p+i)` ile okunur.
  - `printList(int *list, int n)`, `bubbleSort(int *list, int n)`, `getPosOfMin(int *list, int n, int pos)`, `selectionSort(int *list, int n)` ve `swap(int *a, int *b)` fonksiyonları yazıldı.
  - Diziyle yapılan önceki sürüme göre iki kazanç: global dizi yerine veri fonksiyon parametresiyle aktarılır; sabit kapasite yerine istenen kadar eleman kullanılır.
- Örnek 2 (alıştırma olarak bırakıldı): dinamik matrislerle matris çarpımı.
- Örnek 3: İki boyutlu karakter dizilerine erişim (string matris işlemleri)
  - `char **text` (calloc ile ayrılan dinamik satırlar) ile `char *mat[ROWS]` (sabit işaretçi dizisi) üzerinde aynı içerik ("012345", "6789AB", "CDEFGH") kullanıldı.
  - 16 farklı `printf` ifadesinin çıktısı önce tahmin edilip sonra çalıştırılarak denetlendi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Her malloc/calloc için simetrik bir free
  - Bellek yönetimi tamamen programcının elindedir; serbest bırakılmayan bellek "memory leak" (kaynak sızıntısı) oluşturur.
  - malloc yazılır yazılmaz free de yazılmalıdır. Matriste free sırası iç içe süslü parantezler gibi ters sıradadır: önce satırlar, sonra satır işaretçi dizisi.
- NULL kontrolü atlanmamalı
  - Ayırma işleminden dönen işaretçi mutlaka NULL ile karşılaştırılmalıdır; en azından "bellek ayrılamadı" mesajı verilip çıkılmalıdır.
- `sizeof` kullanımı
  - `sizeof(int)` yerine 4 yazılmamalı; satır işaretçileri için `sizeof(int*)`, satır elemanları için `sizeof(int)` kullanılır.
- İşaretçi ile eleman sayısı ayrı aktarılır
  - İşaretçi yalnız başlangıç adresini tutar, kaç eleman olduğunu saklamaz. Bu yüzden fonksiyonlara eleman sayısı ayrıca verilir.
- Adım adım geliştirme
  - Önce eleman girişi, sonra listeleme, sonra basit algoritma (bubble sort), en son selection sort yazılıp her adımda çalıştırılır. Hata ayıklarken de böyle ilerlenir.
- Tekrarlanan işi fonksiyona ayırma
  - Kodda birden fazla geçen iş (listeleme, swap) ayrı fonksiyon yapılmalıdır.
- Bildirimdeki yıldızın yeri
  - `char *bp, *mp;` ile `char *bp; char *mp;` aynıdır. `char* bp, mp;` yazılırsa `mp` işaretçi olmaz; her değişkenin önüne ayrı `*` gerekir.
- Format belirteci ile ifade türü uyumlu olmalı
  - `%s` için `char*`, `%c` için `char` değeri verilmelidir. Adres `%c` ile yazdırılırsa anlamsız karakter, `%s` ile yazdırılırsa çöp çıktı alınır; `**text` gibi bir karakter değerini `%s` ile vermek programı çökertir.

## Kısa Tekrar Notları

- `malloc(n*sizeof(T))` tek parametre, içerik rastgele; `calloc(n, sizeof(T))` iki parametre, içerik sıfır.
- `realloc(ptr, yeni_toplam_boyut)` bloğu taşıyabilir; dönen adres kullanılmalıdır.
- Dönüş türü `void*`; kullanılacak türe cast edilir.
- Her ayırmadan sonra NULL kontrolü, her ayırma için bir free.
- 2B matris: `int **mat` → `malloc(n*sizeof(int*))` → her satıra `malloc(m*sizeof(int))` → önce satırları, sonra `mat`'ı free et.
- `p+i` i'inci elemanın adresi, `*(p+i)` değeridir; `&p[i]` ile `p+i`, `p[i]` ile `*(p+i)` aynıdır.
- Swap kalıcı olsun diye fonksiyona adresler (`list+i`, `list+minPos`) verilir.
- `char **text` için: `text[1]` ikinci satırın başı, `*(*(text+1)+2)` = `text[1][2]`.
- `*text` = `text[0]` (string olarak `%s` ile yazılabilir), `**text` = `text[0][0]` (karakter, `%c`).
- `'G' - 'A'` = 6 (ASCII farkı, `%d` ile yazdırılır).
- calloc, sıfırla başlaması gereken yapılarda (ör. birim matris) işe yarar; tüm elemanlar zaten girilecekse gerekmez.

## Detaylı Açıklamalar

Dinamik bellek yönetimi, dizi boyutunun derleme anında sabitlenmesi sorununu çözer. Dört temel fonksiyon vardır: `malloc`, `calloc`, `realloc` ve `free`. İlk üçü `void*` döndürür ve bu işaretçi saklanacak verinin türüne dönüştürülür. `malloc` toplam bayt sayısını, `calloc` eleman sayısı ile eleman boyutunu alır; `calloc` ayrıca belleği sıfırlar. `realloc` bir bloğu genişletirken gerekirse başka bir yere taşır ve eski verileri korur, ama yeni eklenen kısım sıfırlanmaz. Ayrılan her blok iş bitince `free` ile geri verilmelidir.

Bir boyutlu dinamik dizi şöyle oluşturulur (ekrandan, 00:40:00 ve 01:30:00):

```c
int *p;
int n, i;
printf("Kac eleman gireceksiniz? "); scanf("%d",&n);
p = (int*) malloc( n * sizeof(int) );
if( p == NULL ) {
    printf("Bellek ayrilamadi. Program sonlanacak"); exit(1);
}
for( i=0; i<n; i++ ) {
    printf("%d. elemani girin: ", (i+1));
    scanf("%d", p+i);
}
```

`scanf` ikinci parametre olarak adres beklediği için `p+i` yazılır. Dizi gösterimiyle yazılacaksa `&p[i]` gerekir; yalnız `p[i]` yazmak hatalıdır.

İki boyutlu matris için slayttaki kod (ekrandan, 00:20:00):

```c
int **mat;
int n,m;
printf("Please enter number of rows");scanf("%d", &n);
printf("Please enter number of columns");scanf("%d", &m);
mat = (int **) malloc( n * sizeof(int *) );
if(mat == NULL) {
    printf("%s:%d>Can not allocate memory for the array...\n",__FILE__, __LINE__);
    return -1;
}
for(i = 0; i < n; i++) {
    mat[i] = (int *)malloc(m * sizeof(int) );
}
//will be continued in the next slide
```

Serbest bırakma, anlatıma göre `for(i=0;i<n;i++) free(mat[i]);` ve ardından `free(mat);` sırasıyla yapılır. <!-- BELİRSİZ: Slaytın devamındaki free kodu karede görünmüyor; sıra altyazıdan alındı. -->

Sıralama örneğinde `getPosOfMin`, `pos` konumundan başlayarak en küçük elemanın konumunu döndürür; `selectionSort` her `i` için bu konumu bulup `swap(list+i, list+minPos)` çağırır (ekrandan, 01:15:00 ve 01:20:00). `bubbleSort` iç içe iki döngüyle `*(list+i) > *(list+j)` olduğunda yer değiştirir (ekrandan, 01:10:00). Tam program ajan tarafından `gcc -Wall` ile derlendi; 44 33 66 11 55 88 22 77 girdisi için hem selection sort hem bubble sort `11 22 33 44 55 66 77 88` verdi. Derste aynı girdiyle aynı sonuç görüldü (ekrandan, 00:50:00).

Karakter matrisi örneğinde `text` calloc ile ayrılan 3 satırlık dinamik dizidir; satırlara `strcpy(text[0], "012345\n")` gibi tek yıldızlı işaretçiyle kopyalanır (`strcpy` `char*` beklediği için `text` doğrudan verilemez). `bp = text[0]`, `mp = text[1]` yapılır. Çıktılar (ekrandan, 02:05:00 ve 02:35:00): `mp` → `6789AB`, `mp+1` → `789AB`, `mp+2` → `89AB`, `*text` → `012345`, `*bp` → `0`, `*(bp+2)` → `2`, `**text` → `0`, `*(*(text+1)+2)` → `8`, `*((text[1])+3)` → `9`, `*(*(mat+1))+3` → `9`, `*(*(mat+1)+2)` → `8`, `mat[2][4]-mat[1][4]` → `6`. `text`'i `%s` ya da `%c` ile, `bp`'yi ya da `*text`'i `%c` ile yazdırmak adresin baytlarını karakter gibi bastığı için anlamsız çıktı verir.

> **Ders sonrası not:** Derste `*(*(mat+1))+3` ifadesinin de doğru sonucu (9) verdiği görüldü. Bu ifade büyük olasılıkla tesadüfen doğrudur: `*(*(mat+1))` = `mat[1][0]` = `'6'` karakteridir ve `+3` karakter koduna eklenir, `'6'+3 = '9'` olur. Yani burada sütun indisine değil karakter değerine 3 eklenmektedir; `*(*(mat+1)+3)` ise gerçekten `mat[1][3]` elemanını verir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
