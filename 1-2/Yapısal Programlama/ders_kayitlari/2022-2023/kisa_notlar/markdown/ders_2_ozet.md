# Ders 2 Çalışma Özeti

## Genel Konular

- Çok boyutlu dizilerde işaretçi aritmetiği
  - Tek boyutlu dizide dizinin adı ilk elemanın adresidir: `pc = &c[0];` ile `pc = c;` aynı işi yapar. `c[i]` ile `*(c+i)`, `&c[i]` ile `(c+i)` denktir (ekrandan, 00:30:00).
  - `int ar[5][3];` için `ar[1][2]`, `*(ar[1]+2)` olarak, o da `*(*(ar+1)+2)` olarak yorumlanır (ekrandan, 00:30:00). Önce satıra, sonra sütuna gidilir; dıştaki `*` değeri verir (printf), `*` kaldırılınca adres elde edilir (scanf).
  - `char x[3][4][5];` gibi üç boyutlu bir dizide aynı mantık bir kat daha uygulanır; dizi adı üçüncü dereceden bir işaretçi gibi davranır.
  - Matris mantığı: her satırın ilk elemanının adresi bilinirse o satırdaki bütün elemanlara ulaşılır. `int M[5][8]` için satır başlarını tutan `int *pM[5]` işaretçi dizisi ve bu dizinin başını tutan `int **pMM` çift işaretçisi çizildi (ekrandan, 00:25:00). `*(pMM+2)` ikinci satırın başlangıç adresini, `*(*(pMM+2)+3)` o satırın 3 indisli elemanını verir.
- İşaretçi döndüren fonksiyonlar ve değişken ömrü
  - `int f()` içindeki yerel `x` değeri döndürülünce değer kopyalanır (deep copy); fonksiyon bitse de kayıp olmaz.
  - `int* g()` içinde yerel `int dizi[5]` tanımlayıp `return &dizi[4];` yazmak gramer olarak doğrudur ama anlamsal olarak yanlıştır: yerel (auto) değişkenler fonksiyon bitince yok olur (ekrandan, 00:35:00). Derleyici `function returns address of local variable [-Wreturn-local-addr]` uyarısı verir (ekrandan, 00:45:00).
  - Dizi `malloc` ile açılırsa (`int* h()`) fonksiyon bitince de yaşar; dördüncü elemanın adresini döndürmek hem gramer hem anlam olarak doğrudur.
  - `f() = 5;` geçersizdir: `int` döndüren fonksiyon bir sayı verir, `3 = 5` gibi olur (ekrandan, 00:40:00). Ama `*h() = 5;` geçerlidir: dönen adresin gösterdiği yere 5 yazılır (ekrandan, 00:45:00).
- İki boyutlu dinamik dizi (matris) oluşturma
  - Satır ve sütun sayısı (M, N) program çalışırken kullanıcıdan alınır.
  - Önce satır başlangıç adreslerini tutacak `M` elemanlı işaretçi dizisi açılır: `matris = (int**) malloc(sizeof(int*)*M);`. Sonra her satır için `N` elemanlı `int` dizisi açılır: `matris[i] = (int*) malloc(sizeof(int)*N);` (ekrandan, 00:55:00).
  - Her `malloc` sonrası `NULL` kontrolü yapılır; yer ayrılamazsa hata yazılıp program kapatılır.
  - Erişim `matris[i][j]` ya da `*(*(matris+i)+j)` ile yapılır; parantez, `*` işlecinin `+` işlecinden önce çalışmasını engellemek için gereklidir.
- Bellek düzeni ve serbest bırakma
  - `malloc` ile açılan yer heap bölgesindedir, onu gösteren işaretçi değişkeni stack bölgesindedir (ekrandan, 01:15:00).
  - Kullanılmayan yer `free` ile sisteme iade edilmezse bellek sızıntısı (memory leak) oluşur.
  - İki boyutlu dizide serbest bırakma oluşturmanın tersidir: önce döngüyle `free(matris[i])`, en son `free(matris)`.
- Dinamik bellek kullanım örnekleri
  - Resim görüntüleyici, dosyanın içindeki çözünürlük bilgisini okuyup o kadar yer açar; müzik dosyası ya da Word belgesi için de boyut önceden bilinmez.
  - `DynamicSorting.c`: kullanıcının girdiği sayı kadar `malloc` ile yer açılır, `scanf("%d", p+i)` ile okunur, seçmeli sıralama (selection sort) ve kabarcık sıralama (bubble sort) uygulanıp `free(p)` ile iade edilir (ekrandan, 01:25:00 ve 01:30:00).
- Modüler matris çarpımı tasarımı
  - `allocateMatrix`, `fillMatrix`, `multiplyMatrices`, `printMatrix`, `freeMatrix` fonksiyonlarının prototipleri yazıldı (ekrandan, 01:40:00 ve 01:45:00).
  - İki tasarım karşılaştırıldı: sonuç matrisi dışarıda açılıp parametre olarak verilir (`multiplyMatrices_v1(m1,m2,m3,m,n,k,l)`) ya da fonksiyon içinde açılıp döndürülür (`int** multiplyMatrices_v2(int** m1,int** m2,int m,int n,int k,int l)`).
- Karakter matrisi ve dizgi (string) işlemleri
  - `char **text` için `calloc` ile satır işaretçileri ve her satır için yer açılır, `strcpy` ile satırlara dizgi kopyalanır (ekrandan, 01:50:00).
  - `mp = text[1]` ise `printf("%s", mp)` ikinci satırı, `mp+1` bir karakter sonrasından başlayan kısmı verir.
  - `printf("%s", *text)` ilk satırı yazar; `**text` bir karakterdir, `%s` ile verilince program çöker.
- İşaretçiyle en büyük elemanın adresini bulma
  - `double* maxAdr(double a[], int boyut)` en büyük elemanın adresini döndürür; konum `p - &x[0]` ile bulunur (ekrandan, 02:15:00).
  - Dizi `main`'de tanımlıysa sorun yoktur; fonksiyonun içinde yerel tanımlanırsa dönen adres geçersiz olur.
- Matris erişim biçimlerinin denkliği
  - `matrix[i][j] = *(*(matrix + i) + j) = *(matrix[i] + j) = (*(matrix + i))[j]` (ekrandan, 02:20:00).
  - `*((*(matrix)) + (i * COLS + j))` biçimi de ekranda gösterildi.
- realloc ile matrisi büyütme
  - Önce satır işaretçi dizisi `realloc` ile büyütülür, sonuç geçici `tmp`'ye alınır, `NULL` değilse `matrix = tmp` yapılır (ekrandan, 02:30:00). Sonra her satır için ayrı bir geçici işaretçiyle (`tmp2`) `realloc` yapılır.
- Fonksiyonlar: argüman aktarımı, bildirim ve tanım
  - Çağrıda gönderilenler argüman, tanımdaki alıcılar parametredir. Değerle aktarımda orijinal değişmez, adresle aktarımda değişir.
  - Bildirim (declaration/prototip) ile tanım (definition) ayrıdır; çağrı tanıma uygun yapılmak zorundadır (ekrandan, 02:35:00).
  - İki diziyi birleştiren örnekte sonuç dizisi `malloc` ile açılıp döndürülür, `main` sonunda `free` edilir (ekrandan, 02:40:00).
- Komut satırı argümanları
  - `int main(int argc, char *argv[])`: `argc` argüman sayısıdır, `argv[0]` programın adıdır, diğerleri boşlukla ayrılmış dizgilerdir (ekrandan, 02:50:00).
  - Sayıya çevirmek için `atoi` ve `atof` kullanılır; çevrilemeyen dizgi için 0 döner.
  - `>` ile program çıktısı dosyaya, `<` ile dosya program girdisine yönlendirilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çift işaretçi için yer açarken `sizeof(int*)`, satırlar için `sizeof(int)` kullanılır
  - Her ikisine de `int*` yazmak derleyicide hata vermez ama fazladan yer ayırır; mantık hatasıdır.
- `malloc` ile açılan her yer `free` edilmelidir
  - Aksi halde bellek sızıntısı olur. İki boyutlu dizide önce satırlar, sonra işaretçi dizisi serbest bırakılır.
- Yerel değişkenin adresi döndürülmez
  - Fonksiyondan adres döndürülecekse işaret edilen yer `main`'de tanımlı olmalı ya da heap'te (`malloc`) açılmalıdır.
- Fonksiyonlar tek iş yapmalıdır
  - `allocateMatrix` yalnız yer açar, `fillMatrix` yalnız veri okur, `printMatrix` yalnız yazar.
- Kodu ezberlemek yerine mantığını öğrenmek
  - Mantık oturunca farklı varyasyonlar kolayca yazılır.

## Kısa Tekrar Notları

- `a[i][j] == *(*(a+i)+j) == *(a[i]+j) == (*(a+i))[j]`.
- `&a[i][j] == *(a+i)+j`.
- Dinamik matris: `int **m = malloc(M*sizeof(int*))`, sonra her satıra `malloc(N*sizeof(int))`.
- Serbest bırakma: önce `free(m[i])` döngüsü, sonra `free(m)`.
- `malloc` `void*` döndürür; istenen türe cast edilir. Her çağrıdan sonra `NULL` kontrolü yapılır.
- Heap: dinamik açılan yerler; stack: yerel değişkenler ve işaretçinin kendisi.
- `f() = 5` geçersiz, `*h() = 5` (h adres döndürüyorsa) geçerli.
- `realloc` sonucu önce geçici işaretçiye alınır, `NULL` değilse asıl işaretçiye atanır.
- `argc` en az 1'dir; `argv[0]` program adıdır.
- `atoi("123")+3 = 126`; `atoi("abc")` 0 döndürür.

## Detaylı Açıklamalar

- İki boyutlu bir dizi bellekte satır satır yerleşir. Satırların ilk elemanlarının adresleri bir işaretçi dizisinde tutulursa her eleman satır adresi ve sütun uzaklığıyla bulunur. Bu işaretçi dizisinin kendisi de bir dizi olduğundan başlangıç adresi ancak çift işaretçide (`int **`) tutulabilir. `matris + i`, işaretçi dizisinde i'inci hücrenin adresidir; `*(matris+i)` o hücredeki değerdir, yani i'inci satırın başlangıç adresi. Buna `j` eklenip başına `*` konunca eleman değeri elde edilir.
- Dinamik matris kodu (ekrandan, 00:55:00; kontroller ve yazdırma kısmı altyazıdan tamamlandı, kod gcc ile derlenip `3 7` girdisiyle çalıştırıldı):

```c
#include <stdio.h>
#include <stdlib.h>
int main(){
    int M, N;
    int **matris;
    int i, j;
    printf("Satir ve sutun sayisi gir");
    scanf("%d %d",&M, &N);
    matris = (int**) malloc(sizeof(int*)*M);
    if(matris == NULL){ printf("Hata"); return 1; }
    for(i=0;i<M;i++){
        matris[i] = (int*) malloc(sizeof(int)*N);
        if(matris[i] == NULL ) { printf("Hata"); return 1; }
    }
    for(i=0;i<M;i++)
        for(j=0;j<N;j++)
            *(*(matris+i)+j) = 5;
    for(i=0;i<M;i++){
        for(j=0;j<N;j++)
            printf("%d ", *(*(matris+i)+j));
        printf("\n");
    }
    for(i=0;i<M;i++) free(matris[i]);
    free(matris);
    return 0;
}
```

- `malloc(sizeof(int*)*M)` satırında işleçler şu sırayla çalışır: önce `sizeof`, sonra çarpma, sonra `malloc` çağrısı, sonra `(int**)` dönüşümü, en son atama.
- Bellek çiziminde heap alttan yukarı, stack üstten aşağı doğru dolar. `int *dizi = malloc(5*sizeof(int));` satırı heap'te 5 elemanlık yer, stack'te de bu yerin başlangıç adresini tutan tek bir hücre oluşturur (ekrandan, 01:15:00).
- Fonksiyonun döndürdüğü adresin geçerliliği değişkenin ömrüne bağlıdır. Yerel dizi stack'te durur, fonksiyon bitince geçersizdir. `malloc` ile açılan dizi `free` edilene ya da program bitene kadar yaşar. Bu yüzden `allocateMatrix` gibi bir fonksiyonun döndürdüğü matrise `printMatrix` sorunsuz erişebilir.
- `maxAdr` örneğinde `p - &x[0]` işaretçi farkıdır; bayt farkı değil, aradaki eleman sayısıdır. `{1.1, 3.3, 7.1, 5.4, 0.2, -1.5}` dizisi için en büyük değer 7.1, konumu 2'dir (gcc ile derlenip çalıştırıldı).
- Ders sonrası not: Ekrandaki `*((*(matrix)) + (i * COLS + j))` formülü yalnız bütün elemanlar bellekte tek parça ve ardışık duruyorsa (örneğin `int a[R][COLS]` gibi sabit diziler) doğrudur. Her satırı ayrı `malloc` ile açılan matriste satırlar ardışık olmayabilir; orada `*(*(matrix+i)+j)` kullanılmalıdır.
- Ders sonrası not: Hoca `&` ile yazılan `&(*(matrix+i))[j]` biçiminden emin olmadığını söyledi. Bu ifade geçerlidir ve `*(matrix+i)+j` ile aynı adresi verir.
- Komut satırında `s3 123 abc` çalıştırılınca `argc` 3 olur; `atoi(argv[1])+3` 126, `atoi(argv[2])+3` 3 verir, çünkü `"abc"` sayıya çevrilemez ve 0 kabul edilir (gcc ile denendi).
- Ders sonrası not: Hoca derste çıktıyı dosyanın sonuna ekleme (append) yolunu bilmediğini, olmayabileceğini söyledi. Windows komut isteminde de Linux kabuğunda da `>>` işleci çıktıyı dosyanın sonuna ekler: `s3 123 >> a.txt`.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
