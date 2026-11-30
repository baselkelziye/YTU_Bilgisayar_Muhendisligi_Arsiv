# Ders 11 Genişletilmiş Notu: Dinamik Bellek Yönetimi, Dinamik Diziyle Sıralama ve İki Boyutlu Karakter Dizilerine İşaretçi Erişimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dinamik Bellek Yönetimine Neden İhtiyaç Var?
- 2. Bellek Ayırma Fonksiyonları
- 3. Bir Boyutlu Dinamik Dizi
- 4. İki Boyutlu Dinamik Matris
- 5. Örnek 1: Dinamik Liste Üzerinde Sıralama
- 6. Örnek 2: Matris Çarpımı (Alıştırma)
- 7. Örnek 3: İki Boyutlu Karakter Dizilerine Erişim
- Örnek Sorular

## 1. Dinamik Bellek Yönetimine Neden İhtiyaç Var?

Bu derste dinamik bellek yönetiminin ayrıntılarına girildi: bellek ayırma fonksiyonları, bunlarla elde edilen bir ve iki boyutlu yapılara nasıl erişileceği ve nasıl değiştirileceği.

Önceki dizi örneklerinde her dizi için en fazla belli sayıda eleman ayrılıyordu. Kullanıcı daha az eleman girerse ayrılan yerin bir kısmı boş kalıyordu. Daha fazla eleman gerekirse en başta tanımlanan sabiti kaynak kodda değiştirmek ve programı yeniden derleyip çalıştırmak gerekiyordu. Dinamik bellek yönetimi bu sorunu çözer: bellek çalışma anında, gerektiği kadar istenir.

## 2. Bellek Ayırma Fonksiyonları

Slayttaki özet (ekrandan, 00:10:00):

- `void* malloc( total_size_in_bytes )`: Bellekte istenen sayıda bayt ayırır ve ayrılan bloğun başlangıcını gösteren işaretçiyi döndürür.
- `void* calloc( number_of_elements, element_size )`: malloc'a benzer ama ayrılan baytları sıfırlar. calloc iki, malloc bir parametre alır; ayrılan toplam alan aynıdır (toplam boyut = n * eleman boyutu).
- `void* realloc( void *prev_ptr, total_size_in_bytes )`: Daha önce ayrılmış `prev_ptr` bloğunun boyutunu değiştirir. Bloğu yeni bir yere taşıyabilir; yeni adres fonksiyonun dönüş değeridir. Genişletilen kısmın sıfırlandığı varsayılmamalıdır. Önceki içerik ise korunur.
- `void free( void *ptr )`: malloc, calloc ya da realloc ile ayrılmış belleği serbest bırakır.

### 2.1 malloc

Adı "memory allocation" sözcüklerinden gelir. Ayrılan alanı `void*` olarak döndürür. Bu işaretçi, saklanacak veri türüne uygun işaretçiye dönüştürülür (cast). Alan tam sayılar için kullanılacaksa `int*` gerekir ve dönen `void*` `int*`'a cast edilir.

Tek parametre alır: toplam kaç bayt gerekiyorsa o. Örneğin 100 tam sayılık alan için `100 * sizeof(int)` yazılır. Kafadan 4 yazmak doğru değildir, çünkü başka platformlarda `int` farklı büyüklükte olabilir.

Ayrılan bellekte daha önceki programlardan kalan artık veriler bulunabilir.

### 2.2 calloc

Hoca adındaki "c"nin büyük olasılıkla "count"tan geldiğini tahmin ettiğini söyledi. calloc da `void*` döndürür ve aynı şekilde cast edilir. İki parametresi vardır: kaç elemanlık alan istendiği ve her elemanın boyutu. 100 tam sayılık alan için `number_of_elements = 100`, `element_size = sizeof(int)` verilir.

Ek avantajı, belleği vermeden önce içindeki bütün bitleri sıfırlamasıdır. Sıfırlama küçük bir ek yük getirir.

### 2.3 realloc

Belli kapasitede alan ayrıldıktan sonra daha fazla alan gerekebilir. Elimizdeki bloğun hemen arkasındaki bölge başka bir amaçla ayrılmış olabileceği için blok yerinde genişletilemeyebilir. Bu durumda realloc bloğu genişlemeye uygun başka bir yere taşır, veri kaybı olmadan eklemeyi yapar ve yeni başlangıç adresini döndürür.

Parametre olarak genişletilecek alanın başlangıcını gösteren işaretçi ve yeni kapasite verilir. İkinci parametre eklenecek miktar değil, eklenmiş hâliyle yeni toplam kapasitedir. Uzatılan kısım malloc'taki gibi önceki çalışmalardan kalmış veriler içerebilir.

### 2.4 free

Parametre olarak bir bellek alanının başlangıcını gösteren işaretçi alır ve o alanı serbest bırakır.

> **Hocanın vurgusu:** Verilen her malloc ya da calloc komutu için simetrik olarak bir free komutu verilmek zorundadır. Bellek yönetimi tamamen programcının elindedir. Aksi takdirde "resource leak" ya da "memory leak" denen gereksiz kaynak tüketimi oluşur.

## 3. Bir Boyutlu Dinamik Dizi

Kaç eleman geleceğini tutan `n` ve bellek alanının başlangıcını gösterip orada dolaşmayı sağlayacak `list` işaretçisi tanımlanır. `list`'in türü `int*` olduğuna göre alanda `int` saklanacaktır. Kullanıcıdan sayı alındıktan sonra yer ayrılır:

```c
list = (int*) malloc( n * sizeof(int) );
/* ya da */
list = (int*) calloc( n, sizeof(int) );
```

İstenen kadar bellek verilemeyebilir. Bu yüzden dönen işaretçinin `NULL` olup olmadığı mutlaka kontrol edilmelidir. NULL ise bellek ayrılamamıştır. Durum bildirilir ve uygun bir `return` (void fonksiyonda doğrudan `return`) ya da `exit` ile çıkılır, çünkü gereken bellek ayrılamadan program ilerleyemez. Dosya adı ve satır numarası gibi ek bilgiler yararlıdır ama zorunlu değildir; en azından "bellek ayrılamadı" denmelidir.

## 4. İki Boyutlu Dinamik Matris

### 4.1 Neden iki yıldızlı işaretçi?

Hoca bir hesap tablosunda `int ar[5][3];` için satır ve sütunları çizerek anlattı (ekrandan, 00:15:00). Tabloda aynı elemana erişen gösterimler yan yana yazılmıştı: `ar[1][2]`, `*(ar[1]+2)`, `*(*(ar+5))`, `*(*(ar+1)+2)`.

> **Ders sonrası not:** Tablodaki `*(*(ar+5))` gösterimi `ar[1][2]`'ye eşit değildir: `ar+5` dizinin sonunun ötesini gösterir. Büyük olasılıkla kastedilen, matrisi düz bir dizi gibi okuyan `*(*ar+5)` gösterimidir; burada 1*3+2 = 5 olur. <!-- BELİRSİZ: Bu satır altyazıda net anlatılmıyor. -->

5 satır, 3 sütunluk bir matrisi biz tablo olarak algılarız. Bellek yönetimi açısından ise bu, 3 elemanlı 5 satır dizisi demektir. İlk satır `*mat[0]` gibi düşünülür, onun 0., 1. ve 2. elemanları vardır; sonra `mat[1]` satırı ve onun elemanları gelir. Erişim için `mat[1][2]` ya da işaretçi gösterimleri kullanılabilir. Kısacası `int **mat`, n satır ve m sütun için "n adet m elemanlı satırı gösteren bir boyutlu işaretçi dizisi" (array of pointers) mantığıyla çalışır.

### 4.2 Ayırma ve serbest bırakma

Slayttaki kod (ekrandan, 00:20:00):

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

Önce n adet satır işaretçisi için yer ayrılır. Bu yüzden malloc'a `n * sizeof(int*)` verilir; burada `sizeof(int)` değil, sistemin bir `int` işaretçisi için ayırdığı boyut gerekir. Dönen değer iki boyutlu işaretçi olacağı için `(int**)` ile cast edilir; `mat`'ın türü de zaten budur. Bu ayırmada NULL kontrolü zorunludur.

Ardından her satır için m eleman içerebilecek alan ayrıca ayrılır: `(int*)` cast ile `m * sizeof(int)`. Hoca, ilk ayırmayı başaran sistemin büyük olasılıkla bunları da ayıracağını, bu yüzden burada NULL kontrolünün çok gerekli olmadığını söyledi. Sütun sayısı çok büyükse `mat[i]`'nin de NULL olup olmadığını kontrol etmek yararlı olabilir.

İş bitince önce satırlar için ayrılan yerler, sonra satır işaretçi dizisi serbest bırakılır:

```c
for(i = 0; i < n; i++)
    free(mat[i]);
free(mat);
```

<!-- BELİRSİZ: Slaytın devamındaki free kodu karede görünmüyor; yukarıdaki kod altyazıdaki anlatımdan kuruldu. -->

> **Hocanın vurgusu:** Her malloc'a simetrik olarak karşılık gelen bir free olur. Önce matris, sonra satırlar serbest bırakılmaz; önce satırlar, sonra matris serbest bırakılır. İç içe bloklarda ilk açılan süslü parantezin kapanışı en sondaki parantez olduğu gibi, free işlemleri de simetrik sırada yürütülür.

## 5. Örnek 1: Dinamik Liste Üzerinde Sıralama

Eleman sayısını kullanıcının seçtiği dinamik bir liste oluşturuldu ve üzerinde iki sıralama algoritması, bubble sort ve selection sort kodlandı. Diziyle yapılan önceki sürüme göre iki avantaj vardır:

- Önceki örnekte sabit bir alan vardı; şimdi kullanıcı ne kadar isterse o kadar alan ayrılır.
- Önceki örnekte sıralanacak veriler global bir dizideydi; şimdi veriler fonksiyonlara parametre olarak aktarılır. Bunun için ayrılan alanın başlangıcını gösteren işaretçiyi geçirmek yeterlidir.

Hoca birden fazla yerde kullanılacak her işi ayrı fonksiyon yapmak istediğini söyledi. Eleman girişi bir kez yapılacağı için `main` içine, listeyi yazdırma işi ise birçok yerde kullanılacağı için ayrı bir fonksiyona yazıldı.

### 5.1 Eleman girişi

Kod (ekrandan, 00:40:00 ve 01:30:00):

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

Kullanıcıya mesaj verirken "1. eleman, 2. eleman" demek için `i+1` yazılır; program içinde ise sayma sıfırdan başlar. `scanf` ikinci parametre olarak adres ister. `p` zaten adrestir, `p+i` de i'inci elemanın adresidir. Bu yüzden `p+i` doğrudur.

NULL kontrolü ilk yazımda unutulmuştu; bir öğrencinin hatırlatmasıyla eklendi. `exit(1)` programı hata koduyla sonlandırır (0 hatasız sonlanma demektir).

**Soru:** malloc'tan sonra NULL kontrolünü bilerek mi yapmadık? **Cevap:** Hayır, unutuldu. Az eleman girileceği için sorun çıkmayabilir ama kontrol mutlaka yapılmalıdır.

### 5.2 Listeyi yazdırma

```c
void printList( int *list, int n ) {
    int i;
    printf("\n");
    for( i=0; i<n; i++ )
        printf("%5d", *(list+i));
}
```

(ekrandan, 01:10:00)

Tek parametre olarak işaretçi yetmez. İşaretçi yalnız başlangıç adresini tutar, orada kaç eleman bulunduğunu saklamaz. malloc ile yer ayrılırken n kullanılmış olsa da bu bilgi `p`'de tutulmaz. Bu yüzden eleman sayısı da aktarılır. Hoca bunun bir sakıncası olmadığını, hatta listenin bir kısmını yazdırmak için başlangıç ve bitiş konumu alan sürümlerin de yazılabileceğini söyledi.

`main`'den çağırırken `printList(p, n)` yazılır: `*p` ya da `&p` vermek yanlıştır. `%5d` ile her sayı 5 karakterlik alana hizalanarak yazılır. Her çağrıda yeni satırdan başlanır, çünkü sıralama sırasında liste birçok kez bastırılabilir.

İlk denemede elemanlar doğru yazdırıldı. Hoca, programın çökmemesini ve eksik ya da fazla eleman göstermemesini alanlara doğru erişildiğinin işareti olarak yorumladı. malloc yazılır yazılmaz free'nin de yazılması gerektiği hatırlatıldı ve `main` sonuna `free(p);` eklendi.

### 5.3 Bubble sort

```c
void bubbleSort( int *list, int n ) {
    int i, j, tmp;
    for( i=0; i<n-1; i++ ) {
        for( j=i+1; j<n; j++ ) {
            if( *(list+i) > *(list+j) ) {
                tmp = *(list+i);
                *(list+i) = *(list+j);
                *(list+j) = tmp;
            }
        }
    }
}
```

(ekrandan, 01:10:00)

Küçükten büyüğe sıralanır: i'inci eleman j'inci elemandan büyükse yer değiştirilir. Geçici değişken `tmp` yalnız değer saklayacağı için normal `int`'tir. Hoca, işaretçi referanslarının değil işaretçilerin gösterdiği adreslerdeki değerlerin değiştirildiğini vurguladı.

Değişkenleri döngü içinde tanımlamak bu derleyicide hata verdi. Hoca bunun Java alışkanlığı olduğunu, bu derleyicinin değişken tanımlarını blok başında istediğini söyledi.

Liste işaretçi olarak verildiği için fonksiyonda yapılan değişiklikler kalıcı olur ve `main`'e yansır. Hoca, `bubbleSort`'un sıralanmış listeyi `int*` olarak döndürmesinin de düşünülebileceğini, ama liste zaten işaretçiyle (referans gibi) geldiği için `void` dönüşün yettiğini ekledi.

### 5.4 Dizi gösterimi ile işaretçi gösterimi

Hoca aynı kodu dizi gösterimiyle de denedi:

- `scanf("%d", p+i)` yerine yalnız `p[i]` yazmak yanlıştır. `scanf` adres beklediği için `&p[i]` yazılmalıdır.
- `*(list+i)` yerine `list[i]` yazılabilir; değer erişimi için başına `*` konmaz.
- Swap da `tmp = list[i]; list[i] = list[j]; list[j] = tmp;` biçiminde yazılabilir ve doğru çalışır.

Hoca bu konuda işaretçilerle çalışıldığı için işaretçi aritmetiğiyle yazmayı tercih ettiğini söyledi ve kodu `p+i` / `*(list+i)` gösterimine geri çevirdi. Ayrıca `printList`'in malloc ile ayrılmış alanlar dışında normal dizilerle de kullanılabileceğini, bunu alıştırma olarak deneyebileceğimizi ekledi.

### 5.5 Derleyiciye bağlı uyarı: stdlib.h

Bir öğrenci malloc satırında "incompatible implicit declaration of built-in function 'malloc'" uyarısı aldığını sordu. Başka bir öğrenci ise aynı kodun hata vermeden hiç çıktı da üretmediğini söyledi. Hoca `#include <stdlib.h>` eklenmesini önerdi; bu, bazı sistemlerde sorunu çözdü. Ayrıca işaretçinin ve `n`'nin doğru türde tanımlandığına, malloc'a tek parametre (`n * sizeof(int)`) verildiğine dikkat edilmesini söyledi. Aynı kodun farklı ortamlarda farklı davranabileceğini, üzerinde çalışılan derleyicinin huyunu öğrenmek gerektiğini ekledi.

> **Ders sonrası not:** Hoca ilk anda `stdio.h`'den söz etti. `malloc`, `calloc`, `realloc`, `free` ve `exit` fonksiyonlarının bildirimleri `<stdlib.h>` içindedir. Bu başlık eklenmezse derleyici fonksiyonu örtük (implicit) bildirir ve uyarıdaki durum oluşur.

> **Hocanın vurgusu:** Her şeyi bir seferde yazıp çalıştırmak yerine adım adım ilerleyin: önce eleman girişi, sonra listeleme, sonra basit algoritma (bubble sort), sonra selection sort. Kod yazarken de hata ayıklarken de adım adım gitmek her zaman yararlıdır.

### 5.6 Selection sort ve getPosOfMin

Selection sort'ta i'inci en küçük eleman bulunup i'inci konumdaki elemanla yer değiştirilir. Swap için konum bilgisi gerektiğinden fonksiyon en küçük elemanın konumunu (offset) döndürür. Hoca o elemanı gösteren bir işaretçinin de döndürülebileceğini söyledi.

```c
int getPosOfMin( int *list, int n, int pos ) {
    int i, minIndex;
    minIndex = pos;
    for( i=pos+1; i<n; i++ )
        if( *(list+i) < *(list+minIndex) )
            minIndex = i;
    return minIndex;
}
```

(ekrandan, 01:15:00)

Parametre sırası bilerek seçildi: şimdiye kadarki bütün fonksiyonlar önce liste işaretçisini, sonra eleman sayısını alıyor. Ek parametre olan başlangıç konumu sona eklendi. Hoca, kod yazarken aynı biçimde (eş biçimli) kullanımın hata yapmayı azalttığını söyledi. Ayrıca `pos` yerine `fromIndex` ya da `fromPos` gibi bir adın daha açıklayıcı olacağını belirtti.

Aranmaya başlanan konumdaki eleman ilk başta en küçük kabul edilir. Döngü bir sonraki elemandan başlar, çünkü elemanı kendisiyle karşılaştırmanın anlamı yoktur.

Hoca kendi ders notundaki sürümde en küçük değerin ayrıca `minVal` değişkeninde tutulduğunu gösterdi (ekrandan, 01:25:00) ve bunun gereksiz olduğunu söyledi: karşılaştırma için `i` ve `minIndex` yeterlidir.

Selection sort (ekrandan, 01:20:00):

```c
void selectionSort( int *list, int n ) {
    int i, minPos, tmp;
    for( i=0; i<n-1; i++ ) {
        minPos = getPosOfMin( list, n, i );
        swap( list+i, list+minPos );
        /*
        tmp = *(list+i);
        *(list+i) = *(list+minPos);
        *(list+minPos) = tmp;
        */
    }
}
```

Dış döngü `n-1`'e kadar gider. Son iki eleman kaldığında yapılan karşılaştırma yeterlidir, son elemanın ayrıca incelenmesi gerekmez. Hocanın ders notundaki sürümde swap'tan önce `if( *(b+i) > *(b+minPos) )` kontrolü vardı (ekrandan, 01:25:00). Bir öğrenci, en küçük eleman zaten yerindeyse swap'a gerek olmadığını söyledi; hoca bu ek kontrolün mantıklı olduğunu kabul etti.

### 5.7 swap fonksiyonunu ayırma

Selection sort'ta swap kodu bubble sort'tan kopyalanınca bunun ayrı bir fonksiyon olması gerektiği ortaya çıktı. Yer değiştirmenin kalıcı olması için fonksiyona işaretçi (adres) aktarılmalıdır. Aksi durumun neden kalıcı olmadığı, ileride fonksiyon parametre aktarımı (call by value / call by reference) konusunda görülecektir.

```c
void swap( int *a, int *b ) {
    int tmp;
    tmp = *a;
    *a = *b;
    *b = tmp;
}
```

<!-- BELİRSİZ: swap fonksiyonunun tanımı karelerde görünmüyor; altyazıdaki anlatımdan (int *a, int *b, int tmp, önce tmp = *a) kuruldu. -->

Çağrıda `list+i` ve `list+minPos` adresleri doğrudan verilir, başlarına `*` konmaz. Aynı fonksiyon bubble sort'ta da `swap(list+i, list+j)` biçiminde kullanıldı.

### 5.8 Çalıştırma ve calloc ile deneme

Ekrandaki çalıştırma (ekrandan, 00:50:00): 8 eleman için 44 33 66 11 55 88 22 77 girildi. Program "Sirasiz hali" satırında aynı sırayı, "Sirali hali" satırında `11 22 33 44 55 66 77 88` yazdı.

Program ajan tarafından swap'lı sürümüyle `gcc -Wall` ile derlendi ve aynı girdiyle çalıştırıldı; selection sort ve bubble sort aynı sıralı çıktıyı verdi.

Ardından malloc yerine `p = (int*) calloc(n, sizeof(int));` ile denendi; bir fark görülmedi. calloc'un tek farkı belleği sıfırlayarak vermesidir. Bu örnekte bütün elemanlar zaten girileceği için gerekmez. calloc'un mantıklı olduğu bir örnek: birim matris oluşturmak. Birim matriste yalnız ana köşegendeki elemanlar sıfırdan farklı olduğundan, sıfırlanmış alanla başlamak işi kolaylaştırır.

## 6. Örnek 2: Matris Çarpımı (Alıştırma)

Bu örnek alıştırma olarak bırakıldı. Adımlar şöyle özetlendi:

- Boyut uygunluğu kontrol edilir: a×b boyutlu bir matris ancak b×n boyutlu bir matrisle çarpılabilir.
- Matrisler için dinamik bellek ayrılır.
- Elemanlar girilir.
- Çarpım hesaplanır.
- Sonuç kullanıcıya bildirilir.

## 7. Örnek 3: İki Boyutlu Karakter Dizilerine Erişim

### 7.1 Tanımlar

Kodun başı (ekrandan, 01:35:00 ve 01:40:00):

```c
#include <stdio.h>
#include <stdlib.h>
#define ROWS 3
#define COLS 64
#define USED_ROWS 3
#define USED_COLS 6

int main(int argc, char *argv[])
{
    int i, j;
    char **text = (char**) calloc( ROWS, sizeof(char*) );
    char *mat[ROWS] = {"012345\n","6789AB\n","CDEFGH\n"};
    char *bp, *mp; /* same as char *bp; char *mp;
     Notice where * is aligned, *mp does not become **mp. */
    if( text == NULL ) {
        printf("Can not allocate memory for the text"); return -1;
    }
    for( i=0; i < ROWS; i++ )
        text[i] = (char*) calloc( COLS, sizeof(char) );

    strcpy(text[0], "012345\n");
    strcpy(text[1], "6789AB\n");
    strcpy(text[2], "CDEFGH\n");
    for(i = 0; i < ROWS; i++)
        printf("%s",text[i]);
    //system("pause");

    bp = text[0]; mp = text[1];  j = 1;
```

İki yapı karşılaştırılıyor: `text` iki yıldızlı işaretçi üzerinden oluşturulan dinamik bir metindir; `mat` ise karakter işaretçilerinden oluşan bir dizidir ve içeriği ilk değer listesiyle elle yazılır. İçerik, hangi satır ve sütundaki elemana erişildiği kolayca anlaşılsın diye birbirini tekrar etmeyen karakterlerden seçildi: `012345`, `6789AB`, `CDEFGH`.

Sabitlere de dikkat çekildi. Daha uzun metinlerle de çalışılabilsin diye 3 satır, 64 sütunluk alan ayrıldı; örnekte 3 satır ve 6 sütun kullanılıyor. Önceki liste örneğinde eleman sayısı nasıl gerekiyorsa, burada da hem satır hem sütun sayısı gereklidir.

`bp` "begin pointer", `mp` "mid point" anlamında adlandırıldı: biri ilk satırın başını, diğeri ikinci satırın başını gösterir. `bp = text[0]` yazılır; yalnız `text` verilemez, çünkü `text` iki yıldızlı, `bp` tek yıldızlı işaretçidir.

`strcpy` tek yıldızlı işaretçi beklediği için `text`'e doğrudan kopyalama yapılamaz ("tip uymuyor"); her satıra ayrı ayrı `text[0]`, `text[1]`, ... ile kopyalanır. `strcpy`'de ve `printf("%s", text[i])`'de başa `*` ya da `&` konmaz.

Satırların sonunda `\n` vardır. `text` satırları için `strcpy` sonlandırıcı `\0`'ı kendisi koyar; ayrıca calloc alanı sıfırlayarak verdiği ve null karakterinin ASCII kodu 0 olduğu için sorun çıkmaz.

### 7.2 Bildirimde yıldızın yeri

`char *bp, *mp;` tanımı `char *bp; char *mp;` ile eş anlamlıdır. Boşluklar yalnız okuyan içindir; derleyici boşluk, sekme gibi beyaz karakterleri dikkate almaz. `char* bp, mp;` yazılırsa `bp` `char*` olur ama `mp` yalnız `char` olur: ilk yıldız ikinci değişkene otomatik geçmez. Her işaretçinin önüne ayrı yıldız konmalıdır.

### 7.3 Çıktıların incelenmesi

Her ifade için hem format belirteci (`%s`, `%c`, `%d`) hem de işaretçi aritmetiği incelenmeli. Son hâliyle ifadeler (ekrandan, 02:30:00 ve 02:35:00):

```c
printf("Output %d:%s", j, mp); j++;
printf("Output %d:%s", j, mp+1); j++;
printf("Output %d:%s", j, mp+2); j++;
printf("Output %d:%s\n", j, text ); j++; //(#4) buggy
printf("Output %d:%s", j, *text ); j++; //(#5) **text:crash
printf("Output %d:%c\n", j, text ); j++; //(#6)buggy
printf("Output %d:%c\n", j, *bp); j++; //(#7) %c & *bp: OK
printf("Output %d:%c\n", j, bp); j++; //(#8)%c & bp: buggy
printf("Output %d:%c\n", j, *(bp+2) ); j++; //(#9)
printf("Output%d:%c\n", j, *text ); j++; //(#10)buggy
printf("Output%d:%c\n", j, **text ); j++; //(#11)
printf("Output%d:%c\n", j, *(*(text+1)+2) ); j++; //(#12) text[1][2]
printf("Output%d:%c\n", j, *((text[1])+3) ); j++; //(#13) +3:OK [3]:error
printf("Output%d:%c\n", j, *(*(mat+1))+3 ); j++; //(#14) +3:OK [3]:error
printf("Output%d:%c\n", j, *(*(mat+1)+2) ); j++; //(#15)
printf("Output%d:%d\n", j, mat[2][4]-mat[1][4] ); j++;//(#16)
```

- **Output 1–3 (`mp`, `mp+1`, `mp+2` ile `%s`):** `mp` ikinci satırın başını gösterdiği için çıktı `6789AB` olur. `mp` bir `char*` olduğundan `mp+1` bir sonraki karakterden başlar: `789AB`. `mp+2` ise `89AB` verir. `mp`'nin kendisi değişmez, yalnız bir fazlasının konumu kullanılır. Bir tuzak: "`mp+1` bir sonraki satırı, `mp+2` olmayan bir satırı gösterir" diye düşünmek yanlıştır, çünkü `mp` tek boyutlu bir karakter işaretçisidir.
- **Output 4 (`text` ile `%s`, buggy):** `text` iki yıldızlı işaretçidir ve bir adrestir. Bunu `%s` ile string gibi yazdırmak program çökmeden garip karakterler basar. Derste 12 kadar anlamsız karakter görüldü. Hoca bu garipliğin kaynağını çözmeye uğraşmanın pek bir şey kazandırmayacağını söyledi.
- **Output 5 (`*text` ile `%s`):** `text` bir işaretçi dizisi gibi düşünülebilir. `*text` ilk satır, yani `text[0]` demektir; çıktı `012345` olur. `**text`'i `%s` ile vermek ise programın kapanmasına (crash) yol açtı.
- **Output 6 (`text` ile `%c`, buggy):** Adres değeri tek karakter olarak yazdırılmaya çalışılır. Adresin en düşük anlamlı baytı hangi ASCII koduna denk gelirse o karakter çıkar. Derste bir denemede `(`, başka bir denemede `)` görüldü. Hoca, `*text` ile `%c` kullanılırsa ilk karakterin (`0`) çıkacağını tahmin etti, ama deneme yine anlamsız bir karakter verdi. Aynı adres `%d` ile yazdırılınca milyonlar mertebesinde bir sayı çıktı; hoca bunun tipik bir bellek adresi olduğunu söyledi.
- **Output 7 (`*bp` ile `%c`):** `bp` ilk satırın başını gösterir; değeri `0` karakteridir. Çıktı `0` olur. Bu sıfır sayı değil, metindeki `0` karakteridir. Hoca bunu göstermek için ilk karakteri geçici olarak `M` yaptı; çıktı `M` oldu.
- **Output 8 (`bp` ile `%c`, buggy):** `bp` bir adrestir. `%c` ile yazdırılınca en sağdaki bayt karakter olarak basılır. Derste bu çıktının ilk karakteri Output 4'ün ilk karakteriyle aynı çıktı. Hoca bunun tesadüf olmadığını açıkladı: `bp` ile `text[0]` aynı yeri gösterir, Output 4 ise bu adres değerinin baytlarını karakter olarak basar.
- **Output 9 (`*(bp+2)` ile `%c`):** `bp` tek boyutlu olduğundan `bp+2` iki karakter sonrasıdır. Çıktı `2` karakteridir.
- **Output 10 (`*text` ile `%c`, buggy):** `*text`, `text[0]`'ın başlangıç adresini içerir. `%c` ile yazdırılınca yine Output 4 ve 8 ile ortak olan anlamsız karakter çıktı.
- **Output 11 (`**text` ile `%c`):** İki kez değer alınır; metnin ilk karakteri olan `0` yazılır. (Bu denemede geliştirme ortamı takıldı, proje yeniden açılınca beklenen çıktı alındı.)
- **Output 12 (`*(*(text+1)+2)`):** Önceki derslerden hatırlanacağı gibi ilk `+` satır, ikinci `+` sütun indisidir. `text+1` ikinci satır, `+2` üçüncü sütundur. Yani ifade `text[1][2]` ile aynıdır ve `8` verir.
- **Output 13 (`*((text[1])+3)`):** `*(text+1)` ile `text[1]` aynıdır. `+3` sütun anlamına gelir: `text[1][3]` = `9`. Burada `+3` yerine `[3]` yazılıp etrafı `*` ile sarılırsa derleme hatası alınır ("invalid type argument of unary"), çünkü `text[1][3]` zaten bir karakterdir ve onun değeri alınamaz. Bunun yerine doğrudan `text[1][3]` yazılabilir.
- **Output 14 (`*(*(mat+1))+3`):** Çıktı `9` oldu. Hoca, aynı mantığın `mat` için de geçerli olduğunu, `[1][3]` biçiminde yazmanın da çalıştığını söyledi.
- **Output 15 (`*(*(mat+1)+2)`):** Çıktı `8` oldu. Hoca, bir önceki satıra göre parantez çiftlerinin farklı yerleştiğini, ekstra parantez kullanmanın zararı olmadığını, iki parantezlemenin de doğru sonuç verdiğini belirtti. Ardından `text` ile `mat` yer değiştirilerek de denendi; Output 12 yine `8` verdi ve derleme hatası oluşmadı.
- **Output 16 (`mat[2][4]-mat[1][4]` ile `%d`):** `mat[2][4]` üçüncü satırın 4 numaralı (beşinci) karakteri `G`, `mat[1][4]` ikinci satırın 4 numaralı karakteri `A`'dır. Karakterler ASCII kodlarıyla tutulduğu için çıkarılabilir; `%d` ile tam sayı yazılır. Hoca önce 7 dedi, çalıştırınca 6 çıktı ve "off by one" hatası yaptığını söyledi: büyük A 65, G 71'dir; fark 6'dır.

> **Ders sonrası not:** Output 14'teki `*(*(mat+1))+3` ifadesinin `9` vermesi büyük olasılıkla tesadüftür. `*(*(mat+1))` = `mat[1][0]` = `'6'` karakteridir ve `+3` sütun indisine değil karakter koduna eklenir: `'6' + 3 = '9'`. Metindeki karakterler ardışık olduğu için sonuç doğru görünür. Gerçek `mat[1][3]` erişimi `*(*(mat+1)+3)` biçimindedir.

> **Ek bilgi (derste anlatılmadı):** Output 4, 8 ve 10'un ortak ilk karakteri şöyle açıklanabilir. `text` dizisinin ilk elemanı `text[0]` adresidir. Output 4 bu adresin baytlarını bellekteki sırayla karakter olarak basar. x86 gibi little-endian sistemlerde ilk bayt en düşük anlamlı bayttır. Output 8 (`bp`) ve Output 10 (`*text`) aynı adres değerinin en düşük baytını `%c` ile bastığı için aynı karakter çıkar.

Kodun sonunda satırlar ve satır işaretçi dizisi serbest bırakılır: `for(i = 0; i < ROWS; i++) { free(text[i]); }` ve `free(text);` (ekrandan, 02:35:00). Karedeki `//free(mat[i]);` ve `//free(mat);` satırları yorumdur: `mat` dinamik ayrılmadığı için serbest bırakılmaz.

Anlamlı çıktı veren ifadeler ajan tarafından `gcc -Wall` ile derlenip çalıştırıldı. Sonuçlar dersteki çıktılarla aynı çıktı: `6789AB`, `789AB`, `89AB`, `012345`, `0`, `2`, `0`, `8`, `9`, `9`, `8`, `6`. Buggy satırlar adrese bağlı olduğu için denenmedi.

## Örnek Sorular

**Soru 1** (ekrandan, 02:00:00 ve 02:35:00): Aşağıdaki tanımlardan sonra her `printf` satırının çıktısı nedir? Hangileri anlamsız çıktı verir, hangileri çöker?

```c
char **text;   /* 3 satır, calloc ile; satırlar "012345\n", "6789AB\n", "CDEFGH\n" */
char *mat[3] = {"012345\n","6789AB\n","CDEFGH\n"};
char *bp = text[0], *mp = text[1];
```

> **Çözüm (derste verildi):** `mp` (`%s`) → `6789AB`; `mp+1` → `789AB`; `mp+2` → `89AB`; `text` (`%s`) → anlamsız karakterler; `*text` (`%s`) → `012345`; `**text` (`%s`) → çökme; `text` (`%c`) → anlamsız karakter; `*bp` (`%c`) → `0`; `bp` (`%c`) → anlamsız karakter; `*(bp+2)` → `2`; `*text` (`%c`) → anlamsız karakter; `**text` (`%c`) → `0`; `*(*(text+1)+2)` → `8`; `*((text[1])+3)` → `9`; `*(*(mat+1))+3` → `9`; `*(*(mat+1)+2)` → `8`; `mat[2][4]-mat[1][4]` (`%d`) → `6`.

**Soru 2** (ekrandan, 00:15:00): `int ar[5][3];` için `ar[1][2]` elemanına erişen işaretçi gösterimleri nelerdir?

> **Çözüm (derste verildi, düzeltmeyle):** `*(ar[1]+2)` ve `*(*(ar+1)+2)`. Tablodaki `*(*(ar+5))` yanlıştır; düz dizi gibi okuyan doğru gösterim büyük olasılıkla `*(*ar+5)`'tir (1*3+2 = 5).

**Soru 3** (derste sözlü, 00:23:06): Kullanıcının girdiği boyutlarda iki dinamik matris oluşturup çarpımını hesaplayan bir program yazın (alıştırma).

> **Çözüm (derste verilmedi):** Ajan tarafından yazıldı, derlenmedi; ana hatlar:
>
> ```c
> /* A: r1 x c1, B: r2 x c2; çarpım için c1 == r2 olmalı */
> if (c1 != r2) { printf("Boyutlar uyumsuz"); return 1; }
> C = (int**) malloc(r1 * sizeof(int*));
> for (i = 0; i < r1; i++) C[i] = (int*) calloc(c2, sizeof(int));
> for (i = 0; i < r1; i++)
>     for (j = 0; j < c2; j++)
>         for (k = 0; k < c1; k++)
>             C[i][j] += A[i][k] * B[k][j];
> /* yazdır, sonra her satırı ve her matrisi free et */
> ```
>
> `C` için calloc, toplamaya sıfırdan başlamak için uygundur.

## Dersin Toparlaması

Bu derste dinamik bellek yönetiminin dört fonksiyonu (`malloc`, `calloc`, `realloc`, `free`) ve her ayırmadan sonra yapılması gereken NULL kontrolü ile her ayırma için bir `free` kuralı görüldü. Bir boyutlu dinamik dizinin `int*` ile, iki boyutlu matrisin ise `int**` ile bir işaretçi dizisi olarak nasıl ayrıldığı ve ters sırada nasıl serbest bırakıldığı anlatıldı. Dinamik liste üzerinde bubble sort ve selection sort yazılırken işaretçi ile eleman sayısının fonksiyonlara birlikte aktarılması, swap'ın adreslerle yapılması ve adım adım geliştirme vurgulandı.

Son örnekte `char **text` ile `char *mat[]` üzerinde 16 farklı ifade denendi. Böylece format belirteci ile ifade türünün uyumunun, `*` ve `+` işlemlerinin satır ve sütun anlamının ve adresin karakter gibi yazdırılmasının sonuçlarının neden önemli olduğu görüldü. Hoca, fonksiyonlara parametre aktarımının (call by value ve call by reference) ilerideki bir derste ayrıntılı işleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
