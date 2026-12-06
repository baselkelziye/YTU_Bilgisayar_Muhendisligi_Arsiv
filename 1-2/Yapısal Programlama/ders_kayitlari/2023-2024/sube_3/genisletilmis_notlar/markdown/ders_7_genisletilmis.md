# Ders 7 Genişletilmiş Notu: Dinamik Bellek Yönetimi (malloc, calloc, realloc, free), İki Boyutlu Dinamik Alanlar ve Dinamik Sıralama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bellek Ayırma Fonksiyonları
- 2. malloc, calloc ve realloc Davranışını Deneme
- 3. Tek Boyutlu Dinamik Dizi ve NULL Kontrolü
- 4. İki Boyutlu Dinamik Alan (Matris)
- 5. Dinamik Sıralama: Selection Sort'un Yeniden Yazılması
- 6. İki Boyutlu Karakter Alanı ve İşaretçi İfadeleri (StringMatrixOps)
- 7. Örnek Sorular

Ders Zoom üzerinden çevrim içi yapıldı. Hoca slaytları PowerPoint'te gösterdi, kodları Dev-C++ ortamında yazıp çalıştırdı, bellek şemalarını da bir Excel sayfasında çizdi. Konu, önceki haftalarda temeli görülen dinamik bellek yönetiminin ayrıntılarıdır (sunumda yaklaşık 141-150. slaytlar).

## 1. Bellek Ayırma Fonksiyonları

### 1.1 Slayttaki dört fonksiyon

Slaytta "Memory Allocation Functions (in stdlib.h)" başlığı altında şu fonksiyonlar yer alıyor (ekrandan, 00:15:00):

- `void* malloc( total_size_in_bytes )`: Bellekte belirtilen sayıda bayt ayırır ve ayrılan bloğun başına bir işaretçi döndürür.
- `void* calloc( number_of_elements, element_size )`: `malloc` gibidir, ama ayrılan baytları sıfırlar. `calloc` iki parametre alır, `malloc` bir parametre alır; ayrılan toplam alan aynıdır (toplam boyut = n × eleman boyutu).
- `void* realloc( void *prev_ptr, total_size_in_bytes )`: Daha önce ayrılmış `prev_ptr` bloğunun boyunu değiştirir. Fonksiyon bloğu yeni bir yere taşıyabilir; yeni adresi döndürür. Dinamik bir bloğu büyütürken eklenen alanın temizleneceği asla varsayılmamalıdır. Önceden ayrılmış belleğin içeriği ise olduğu gibi korunur.
- Bu fonksiyonların dönüş türü `void*`'dır; böylece dönen bellek her tür veriyi saklamak için kullanılabilir. Bu yüzden dönen referans istenen veri türüne dönüştürülmelidir (cast).

Bu fonksiyonların hepsi `stdlib.h` başlık dosyasındadır; kodun başına `#include <stdlib.h>` eklenmesi unutulmamalıdır.

### 1.2 malloc ve bayt hesabı

`malloc` parametre olarak ne kadar alana ihtiyaç olduğunu bayt cinsinden alır ve birbirini izleyen o kadar baytlık bir alanın başlangıç noktasına işaretçi döndürür. Örneğin 100 tamsayılık bir alan gerekiyorsa, bir tamsayının 4 bayt olduğu unutulmadan 100 × 4 = 400 bayt istenmelidir. Ancak farklı veri türleri farklı platformlarda farklı bayt boyutlarıyla temsil edilebilir. Bu yüzden işi en sağlam almak için `sizeof` kullanılır:

```c
ptr = (int*) malloc(100 * sizeof(int));
```

### 1.3 calloc'un iki farkı

`calloc` de aynı işi yapar, ama iki farkı vardır:

- **Parametreler:** İki parametre alır. Birincisi kaç eleman için yer ayrılacağı, ikincisi bir elemanın bayt cinsinden boyutudur. 100 tamsayılık alan `calloc(100, sizeof(int))` ile istenir. Kısacası `malloc`'taki çarpı işaretinin yerine virgül gelir.
- **Sıfırlama:** `calloc` döndürdüğü alandaki bütün baytları sıfırlar. `malloc`'ta böyle bir şey yoktur; o anda bellekte ne artık veri varsa onlarla dolu gelir.

### 1.4 realloc'un arka planda yaptığı

`realloc` daha önce ayrılmış bir alanın boyunu genişletmeye yarar. İlk parametre genişletilmek istenen alanın başlangıç işaretçisi, ikinci parametre ise `malloc`'ta olduğu gibi bayt cinsinden toplam yeni kapasitedir.

Pratikte "daha önce ayrılan alanın kapasitesi genişliyor" gibi görünür, ama bellek yönetimi öyle çalışmaz. Bellekte ilk boş bulunan yerden alan verilir. Bu yüzden arka planda, yeni ebadı kesintisiz verebilecek bir başlangıç adresiyle yeni bir alan verilir. `realloc`'un döndürdüğü işaretçi yine eski işaretçi değişkenine atanırsa, eski değişken artık bellekteki yeni alanı göstermiş olur. Eğer mevcut bloğun arkasında yeterince yer varsa blok taşınmaz ve başlangıç adresi değişmez; yer yoksa mecburen değişir.

### 1.5 free ve eşlenik serbest bırakma

Alınan alan kullanıldıktan sonra `free` ile serbest bırakılmalıdır; parametre olarak ilgili alanın başlangıç işaretçisi verilir. Hoca bunu parantezlere benzetti: kod yazarken açılan her parantezin bir kapanışı olması gerektiği gibi, nasıl ve ne şekilde ayırma (allocation) yapıldıysa eşleniği biçimde `free` yapılmalıdır. İç içe parantezlerde en son açılan ilk kapandığı gibi, ayırmalar da simetrik biçimde serbest bırakılır.

> **Hocanın vurgusu:** Her `malloc`/`calloc`/`realloc`'un eşlenik bir `free`'si olmalıdır; bu konu bütün örneklerde izlenecek.

## 2. malloc, calloc ve realloc Davranışını Deneme

### 2.1 malloc ile calloc karşılaştırması

Slayttaki her iddiayı denemek için Dev-C++'ta küçük bir program yazıldı (ekrandan, 00:25:00):

```c
#include <stdio.h>
#include <stdlib.h>
#define SIZE 100

int main(int argc, char *argv[])
{
    int i, *ptr1, *ptr2;
    ptr1 = (int*) malloc(SIZE*sizeof(int));
    printf("ptr1 begins at address %d\n", ptr1);
    printf("ptr1 contents: ");
    for( i=0; i<SIZE; i++ )
        printf("%d ",*(ptr1+i));

    ptr2 = (int*) calloc(SIZE,sizeof(int));
    printf("ptr2 begins at address %d\n", ptr2);
    printf("ptr2 contents: ");
    for( i=0; i<SIZE; i++ )
        printf("%d ",*(ptr2+i));
    free(ptr1);
    ...
```

Burada iki ayrıntıya dikkat çekildi:

- Elemanlara `*(ptr1+i)` biçiminde erişiliyor. `ptr1`'in kendi değeri (`ptr1++` gibi) değiştirilmiyor, çünkü `free` serbest bırakılacak alanın başlangıcını ister. Başlangıç işaretçisi kaydırılırsa `free` sorun çıkarır. Bu yüzden "başlangıçtan itibaren şu kadarıncı elemanı göster" biçiminde çalışılır.
- `i` değişkeni `malloc` ile alınmadığı için onun bir `free`'si yoktur; yalnız ayrılan alanlar serbest bırakılır.

Çalıştırınca `malloc` alanında rastgele değerler görüldü; bunlar o bellek alanında o anda ne varsa onlardı. `calloc` alanında ise bütün değerler 0 çıktı. Yani slayttaki anlatım doğrulandı.

Adresler yazdırıldığında hoca iki bloğun art arda gelip gelmediğini anlamak için adres farkını hesaplamaya çalıştı. Bunun için `SIZE` 16'ya indirildi (ekrandan, 00:30:00): 16 eleman × 4 bayt = 64 bayt. Excel'de bu hesap görülebiliyor (ekrandan, 00:50:00: 16, 4, 64). Hoca önce sayıların 16 tabanında olduğunu sandı, sonra `%d` ile yazdırıldıkları için 10 tabanında olduklarını fark etti. Aradaki farkın tam olarak 64 olmadığını görünce bunu daha fazla kovalamadı.

> **Ek bilgi (derste anlatılmadı):** Bellek yöneticisi her bloğun önüne kendi yönetim bilgisini koyar ve blokları belli sınırlara hizalar. Bu yüzden art arda istenen iki bloğun adresleri arasındaki fark çoğu zaman istenen bayt sayısından biraz büyüktür. Ayrıca adresleri yazdırmak için `%d` yerine `%p` kullanmak doğrudur; 64 bit sistemlerde `%d` adresin yalnız bir kısmını gösterebilir.

### 2.2 realloc denemesi

Sonra asıl merak edilen konuya geçildi: `realloc` yapınca ne olacak, yeni kısım sıfırlanacak mı? Program şöyle değiştirildi (ekrandan, 00:35:00):

```c
#define SIZE 16
...
    int i, *ptr1, *ptr2;
    ptr1 = (int*) malloc(SIZE*sizeof(int));
    printf("ptr1 begins at address %d\n", ptr1);
    for( i=0; i<SIZE; i++ )
        *(ptr1+i) = i*10;
    ptr2 = (int*) realloc(ptr1, SIZE*sizeof(int)*2);
    printf("ptr2 begins at address %d\n", ptr2);
    printf("ptr2 contents: ");
    for( i=0; i<SIZE*2; i++ )
        printf("%d ",*(ptr2+i));

    free(ptr1);
    free(ptr2);
```

Anlamlı sayılar görmek için alan 0, 10, 20, ..., 150 ile dolduruldu, sonra `realloc` ile iki katına çıkarıldı. Sonuç:

- Dönen adres eski adresle aynıydı. Yani yer varsa blok taşınmıyor.
- 0'dan 150'ye kadar olan ilk içerik korunmuştu.
- Yeni eklenen kısım rastgele içerikle geldi; sıfırlanmadı.

Bir denemede `ptr1` üzerinden `SIZE*2` elemana bakılmak istendi; bu sırada program takıldı ve bir sonraki çalıştırmada başlangıç adresi farklı çıktı. Hoca bunun nedenini tam bulamadı.

> **Ders sonrası not:** Ekrandaki kodda `realloc`'tan sonra hem `free(ptr1)` hem `free(ptr2)` var. `realloc` başarılı olduysa eski işaretçi (`ptr1`) artık geçersizdir. Adres aynı kaldıysa bu iki çağrı aynı bloğu iki kez serbest bırakır (double free); adres değiştiyse `ptr1` zaten serbest bırakılmış bir bloğu gösterir. İki durumda da tanımsız davranış oluşur. Doğrusu yalnız `free(ptr2);` yazmaktır. Derste görülen takılma büyük olasılıkla bundan kaynaklanıyordu. Ajan kodu `free(ptr2)` ile düzeltip gcc ile derleyip çalıştırdı: ilk 16 değer (0 ... 150) korundu; dönen adresin aynı kalıp kalmaması sisteme bağlıdır.

Hoca ardından derste kullanılan bir `int` değişkeni daha tanımlanırsa adresin değişip değişmeyeceğini de sordu ve bunun da bir şey değiştirmeyeceğini, `realloc`'un yapabiliyorsa bloğu taşımadığını söyledi.

### 2.3 realloc sonrası sıfırlama

Aradan sonra yapılan özette bu deneyin sonucu şöyle bağlandı: `realloc`, yeni bloktaki eklenen alanların sıfırlanması konusunda hiçbir garanti vermez ve sıfırlamadığı görüldü. Eğer `calloc` mantığıyla, henüz kullanılmayan alanların sıfır olmasına dayanan bir algoritma yazdıysanız, `realloc`'tan sonra yeni bölgeyi kendiniz bir `for` döngüsüyle sıfırlamalısınız.

> **Hocanın vurgusu:** `realloc` eski bilgiyi kaybetmez ama genişletilen yeni alanı sıfırlamaz.

## 3. Tek Boyutlu Dinamik Dizi ve NULL Kontrolü

Ders notundaki "Array Allocation" örneği n elemanlı bir dizi için yer ayırıp sonra boşaltmayı gösteriyor. Bu daha önceki haftalarda çok yapıldığı için kısaca geçildi. Buradaki ana fikir şudur: Bir diziyi sabit kapasiteyle tanımlarsak boyutu koda gömmek (hard-coded) zorunda kalırız. İhtiyaç çalışma anında kullanıcı tarafından belirleniyorsa bellek dinamik olarak ayrılır. Dönen işaretçinin cast edilmesi unutulmamalı; `malloc`'ta n × eleman boyutu, `calloc`'ta n virgül eleman boyutu yazılır.

İyi bir uygulama (good practice) olarak şu da söylendi: İstenen kapasitede yer ayrılamazsa işaretçinin değeri `NULL` olur. Bu durumda bunu kullanıcıya bildirip `return -1;` gibi sıfır olmayan bir çıkış koduyla programdan çıkmak en doğru uygulamadır. Önceki örneklerde "zaten o kadar yer vardır" diye bu kontrol atlanmıştı.

> **Hocanın vurgusu:** Bundan sonra yer ayırma sonucunu mutlaka kontrol edin; sınavlarda da bu şekilde yazın.

## 4. İki Boyutlu Dinamik Alan (Matris)

### 4.1 Yapının şeması

Bu sefer bir matris için, yani belli sayıda satırı ve sütunu olan iki boyutlu bir alan için yer ayrılıyor. Hoca yapıyı Excel'de renkli hücrelerle çizdi (ekrandan, 00:50:00). Şema metin olarak şöyledir:

```text
int **mat     [0]      [1]        [2]   ...  [cols-1]
*mat[0]  ->   [0]      mat[0][1]  ...             (0. satır)
*mat[1]  ->   [1]      ...                         (1. satır)
*mat[2]  ->   [2]      ...                         (2. satır)
 ...
[rows-1]
```

`int **mat` için her satır aslında bir `int*` işaretçisidir. `mat[0]` ilk satırın (0 indisli satır) başlangıcını, `mat[1]` ikinci satırın başlangıcını gösterir, bu böyle devam eder. Hoca şemada `*mat[0]` yazdı. Bir eleman ise `mat[0][1]` biçiminde, başına yıldız konmadan dizi operatörüyle gösterilir. Hoca iki boyutlu işaretçiyi "satır sayısı kadar, sütun sayısı kapasiteli işaretçi" diye tanımladı. Benzetmeyle söylenirse bu, "satır sayısı kadar, sütun sayısı elemanlı dizi"dir. Gerçekte dizi değil işaretçidir, ama zihinde böyle canlandırmak kolaylık sağlar.

Aynı eleman, önceki haftalarda görülen işaretçi aritmetiğiyle de yazılabilir. Örneğin 1. satır 2. sütundaki eleman için önce `mat + 1` ile satıra gidilir, yıldızla o satırın başlangıç işaretçisi alınır, sonra sütun için `+ 2` eklenip tekrar yıldız konur: `*(*(mat+1)+2)`. Bu ifade `mat[1][2]` ile aynıdır.

### 4.2 Kod

Ekrandaki kod (ekrandan, 00:40:00, 00:45:00):

```c
int main(int argc, char *argv[])
{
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
    //use the memory and then
    for(i = 0; i < n; i++) {
       free(mat[i]);
    }
    free(mat);
    ...
```

Kodu okurken şu noktalar vurgulandı:

- Önce iki boyutlu alan için yer istenir: satır sayısı kadar eleman, ama elemanlar `int*` olduğu için `sizeof(int *)`. Hoca ilk saatte bunu yeterince vurgulamadığını söyleyerek ikinci saatte tekrar etti: buradaki yıldız unutulmamalıdır.
- Yer elde edilemezse "problem var" deyip çıkılır.
- Yalnız bu yetmez: her satır için ayrıca sütun sayısı kadar `int` içerecek yer açılır. Burada elemanlar artık veri olduğu için `sizeof(int)` yazılır.
- Matris kullanıldıktan sonra serbest bırakma şekline dikkat edilmelidir. Satırlar bir `for` döngüsüyle `malloc` edildiği için eşdeğer bir `for` döngüsüyle `free` edilir. Matrisin kendisi tek bir `malloc` ile alındığı için tek bir `free` ile bırakılır.
- Değişken adları anlamı kolaylaştırmalıdır; bu yüzden hoca `n`, `m` yerine `rows`, `cols` adlarına geçti (ekrandan, 00:45:00). Kod derlenirken `i`'nin tanımlanmadığı fark edilip eklendi.

Program 100 satır × 50 sütun ve sonra 100 satır × 200 sütun için sorunsuz çalıştı. Ajan kodu (`i` tanımlı, `rows`/`cols` ile) gcc ile derleyip 100 × 200 için çalıştırdı; uyarı ya da hata olmadı.

> **Ek bilgi (derste anlatılmadı):** Ekrandaki kodda satırlar için yapılan `malloc` çağrılarının sonucu `NULL` için kontrol edilmiyor. Tam bir çözümde her `mat[i]` için de kontrol yapılır; bir satır ayrılamazsa önceki satırlar ve `mat` serbest bırakılıp öyle çıkılır.

### 4.3 Satırların farklı uzunlukta olabilmesi

Bu yapıda her satıra sütun sayısı kadar eleman ayrıldı, ama böyle yapmak zorunlu değildir: bellek alanında her satırın aynı uzunlukta olmasına gerek yoktur. Hoca bunu Excel şemasında gösterdi (ekrandan, 00:50:00). Bir matrisin ana köşegeni (sol üstten sağ alta inen köşegen) düşünülsün. Yalnız köşegenin üst kısmıyla (köşegen dahil) işlem yapılacaksa, alt kısım için yer ayırmaya gerek yoktur. İlk satırda tam sütun sayısı kadar, ikinci satırda bir eksik, üçüncü satırda iki eksik eleman ayrılabilir; şemada son sütunlar `[cols-1]`, `[cols-2]`, `[cols-3]` diye azalıyor. Diğer köşegene göre çalışılacaksa da en alttaki satıra tek eleman, bir üstüne iki eleman, onun üstüne üç eleman ayrılabilir.

Bu, iki `for` döngüsüyle yapılabilir. Ancak bu alana erişen kod da yine aynı şekilde, satır uzunluklarını izleyen iki `for` ile yazılmalıdır. Hoca bunun her zaman gerekmeyen bir esneklik olduğunu, ama iki boyutlu bir alanda her satırda farklı sayıda eleman olabileceğinin bilinmesini istediğini söyledi.

### 4.4 Matris çarpımı alıştırması

Ders notundaki "Matrix Allocation" örneği daha da esnekleştirilebilir. Matris çarpımı örneği derste yapılmadı, öğrencilere alıştırma olarak bırakıldı (bkz. Örnek Sorular).

## 5. Dinamik Sıralama: Selection Sort'un Yeniden Yazılması

### 5.1 Eski çözümün dezavantajları

Önceki derslerde sıralama örnekleri iki ölçüte göre tartışılmıştı: birincisi işin fonksiyonlara ne kadar iyi ayrıldığı, ikincisi bu fonksiyonlar arasında verinin nasıl aktarıldığı. Gelinen noktada, dinamik bellek kullanmadan ve global değişkenlerle bir selection sort yazılmıştı: dizinin girilmesi, yazdırılması, i'inci en küçük elemanın bulunması ve onun i'inci gözdeki elemanla yer değiştirmesi. Yer değiştirme (swap) de `main` içinde yapılıyordu, ayrı bir fonksiyona taşınamamıştı. O kod hem dinamik bellek kullanmadığı hem de global değişkenlere dayandığı için dezavantajlıydı.

Artık dinamik bellek yönetimi öğrenildiği için global değişkenlere ihtiyaç kalmıyor: işaretçi gönderildi mi her şey olur. Ders notundaki "Dynamic Sorting" kodu bu açıdan incelendi.

### 5.2 main fonksiyonu

Ekrandaki kod (ekrandan, 01:20:00, 01:40:00):

```c
int main(int argc, char *argv[]){
    int i, n;
    int *p;
    printf("Kac tamsayi girmek istiyorsunuz? ");
    scanf("%d",&n);
    p = (int*) malloc( n * sizeof(int) );
    if( p == NULL ) {
        printf("Bellek ayrilamadi"); return -1;
    }
    for( i=0; i<n; i++ ) {
        printf("%d. tamsayi? ",(i+1));
        scanf("%d", p+i);
    }
    printf("\nGirilen dizi ");
    printList(p,n);
    selectionSort(p,n);
    ...
```

`main` içinde döngü değişkeni, eleman sayısı ve kullanılacak belleğin başlangıç işaretçisi tanımlanır. Kullanıcıya kaç tamsayı girmek istediği sorulur ve tam o kadar elemanlık yer ayrılır (`calloc` ile de olur, fark etmez). Yer ayrılamazsa `p` `NULL` olur, mesaj yazılıp çıkılır. Sonra sayılar tek tek istenip ilgili yerlere yazılır: `scanf`'e `p+i` adresi verilir. `p`'nin başlangıç adresi hiç kaybedilmez; `p++` gibi bir şey yapılmaz, hep "başlangıçtan şu kadar ileri" biçiminde çalışılır. Global değişken yoktur. Kodun başında `printList` için yalnız bir fonksiyon bildirimi (prototip) vardı; hoca, fonksiyonun tanımı en yukarı yazılırsa bu bildirime gerek kalmayacağını hatırlattı.

### 5.3 Fonksiyonlara işaretçi ve eleman sayısı aktarmak

`printList` fonksiyonunda parametre `int *list` diye işaretçi olarak bildirilir; öyle olmalıdır. Ama çağırırken işaretçinin kendisi gönderilir: `printList(p, n)`. Yıldızlı `*p` gönderilmez, çünkü fonksiyon bir başlangıç işaretçisi bekler ve içeride işaretçi aritmetiğiyle (`*(list+i)`) çalışır. Aynı şey `selectionSort(p, n)` için de geçerlidir. İşaretçi gönderildiği için bütün sıralama işi o fonksiyonda yapılabilir; global bir dizi ya da değişken tanımlamaya gerek kalmaz.

Artık dizilerle değil dinamik bellekle çalışıldığı için kullanıcının kaç veri girdiği önceden bilinmez; on, yüz ya da bin olabilir. Eskiden boyut `#define` ile sabit tanımlanır ya da global değişkenden alınırdı. Şimdi başlangıç işaretçisiyle birlikte eleman sayısı da her fonksiyona parametre olarak verilmelidir: "başlangıç noktası burası, ama kaç elemanlık bir alan bu?" bilgisi mutlaka aktarılır.

### 5.4 selectionSort ve getPosOfMin

Ekrandaki kod (ekrandan, 01:45:00):

```c
int getPosOfMin( int *list, int n, int fromPos ) {
    int i, minIndex;
    minIndex = fromPos;
    for( i=fromPos+1; i<n; i++ )
        if( *(list+i) < *(list+minIndex) )
            minIndex = i;
    return minIndex;
}

void selectionSort( int *b, int n ) {
    int i, minPos, tmp;
    for( i=0; i<n-1; i++ ) {
        minPos = getPosOfMin( b, n, i );
        if( *(b+i) > *(b+minPos) ) {
            tmp = *(b+i); *(b+i) = *(b+minPos); *(b+minPos) = tmp;
        }
        printList( b, n );
    }
}
```

Selection sort fonksiyonun içinden başka bir fonksiyon çağırdığı için ilginç bir örnektir. Parametre adının `b` olması da kasıtlıdır: çağıran yerdeki adla (`p`) aynı olması gerekmez. Algoritma şöyle ilerler: birinci minimumu bul, birinci konuma koy; ikinci minimumu bul, ikinci konuma koy. `getPosOfMin`, `n` elemanlı listede `fromPos` konumundan itibaren en küçük elemanın yerini bulur ve döndürür. Dönen değer `minPos`'a aktarılır. Gerçekten bir yer değiştirme gerekiyorsa yer değiştirilir; eşitlik durumunda boşuna yer değiştirmemek için `if` kontrolü konmuştur. Döngü içindeki `printList` çağrısı yalnız her yer değiştirmeden sonra dizinin yeni halini göstermek içindir.

### 5.5 Çalıştırma örneği

Programa 8 sayı girildi: 57, 96, 15, 45, 33, 48, 76, 23. Hoca her adımda i'inci en küçük elemanın kendi konumuna gelip gelmediğini ekranda işaretleyerek izledi: birinci en küçük 15, ikinci 23, üçüncü 33, dördüncü 45, beşinci 48, altıncı 57, yedinci 76. Son adımda 96 zaten en sona oturur. Ajan kodu gcc ile derleyip aynı girdiyle çalıştırdı; adım adım dizi şöyledir:

```text
Girilen:  57  96  15  45  33  48  76  23
i=0:      15  96  57  45  33  48  76  23
i=1:      15  23  57  45  33  48  76  96
i=2:      15  23  33  45  57  48  76  96
i=3:      15  23  33  45  57  48  76  96
i=4:      15  23  33  45  48  57  76  96
i=5:      15  23  33  45  48  57  76  96
i=6:      15  23  33  45  48  57  76  96
Sirali:   15  23  33  45  48  57  76  96
```

### 5.6 Kodu daha da fonksiyonlara ayırmak

Hoca ders notundaki kodu bir adım öteye götürüp alt işleri de fonksiyonlara ayırdı.

**Eleman okuma fonksiyonu.** `main`'deki okuma döngüsü kesilip yeni bir fonksiyona taşındı. Fonksiyon bir şey döndürmek zorunda değildir, çünkü işaretçi parametresi sayesinde yazılan değerler kalıcıdır:

```c
void enterList( int *p, int n ) {
    int i;
    for( i=0; i<n; i++ ) {
        printf("%d. tamsayi? ",(i+1));
        scanf("%d", p+i);
    }
}
```

`n` fonksiyona parametre olarak geldiği için yeniden tanımlanmaz, ama `i` tanımlanmalıdır. `main`'de çağrı `enterList(p, n);` olur (ekrandan, 02:00:00). İlk denemede `n` parametresinin verilmesi unutuldu, düzeltilince program doğru çalıştı.

**swap fonksiyonu.** Yer değiştirme de ayrı bir fonksiyona alındı (ekrandan, 01:55:00):

```c
void swap( int *a, int *b ) {
    int tmp;
    tmp = *a; *a = *b; *b = tmp;
}
```

İki elemanın yeri değişecekse, fonksiyona o elemanları gösteren adresler gönderilmelidir; aksi halde swap işlemi kalıcı olmaz. Hoca ilk denemede çağrıyı `swap( *(b+i), *(b+minPos) );` diye yazdı. Derleyici her iki argüman için "passing arg 1 of `swap` makes pointer from integer without a cast" uyarısı verdi (ekrandan, 01:55:00). Yıldız konduğu için adres değil değer gönderilmişti. Yıldızlar silinerek çağrı `swap( b+i, b+minPos );` biçimine getirildi. Bu, `enterList`'e `*p` değil `p` gönderilmesiyle aynı mantıktır. Düzeltilmiş program 8 sayıyla doğru sıraladı.

**Bellek ayırma fonksiyonu.** Son olarak bellek ayırma da bir fonksiyona taşındı. Bu sefer `void` değil, ayrılan alanı döndüren bir fonksiyon yazıldı (ekrandan, 02:00:00):

```c
int* allocateMemoryForInt( int n ) {
    int *p;
    p = (int*) malloc( n * sizeof(int) );
    if( p == NULL ) {
        printf("Bellek ayrilamadi"); exit(-1);
    }
    return p;
}
```

Fonksiyon eleman türüne bağımlıdır: `float` ile çalışılmak istenirse bütün `int*`'ları `float*`'a çevirmek gerekir. Hoca `void*` döndürmeyi de düşündü, ama `main`'de tekrar cast etmemek için doğrudan `int*` döndürmeyi tercih etti. Önce doğrudan `return (int*) malloc(...)` yazmayı düşündü. Ancak yer ayrılamadığını bildirebilmek için yerel bir `p` tanımlayıp kontrolü fonksiyonun içine aldı. Burada `return -1;` değil `exit(-1);` kullanılmalıdır: fonksiyondaki `return` yalnız fonksiyondan döner, oysa amaç programdan doğrudan çıkmaktır. `main`'de çağrı `p = allocateMemoryForInt(n);` olur.

### 5.7 Kazanımlar

Son halinde program:

- dinamik bellek alanıyla çalışır; sabit bir dizi ayırıp kullanılmayacak bir bellek alanını boşa harcamaz,
- daha modülerdir; her alt iş kalemi, hatta alt işlerin alt işleri kendi fonksiyonuna ayrılmıştır,
- global değişken kullanmaz; bütün aktarımlar işaretçilerin gücüyle ya fonksiyon parametresi ya da dönüş değeri olarak yapılır.

Bu yönleriyle önceki çözüme göre her açıdan üstündür. Ajan, son hali (`printList`, `getPosOfMin`, `swap`, `selectionSort`, `enterList`, `allocateMemoryForInt` ve `main`) gcc `-Wall` ile uyarısız derleyip yukarıdaki 8 sayıyla çalıştırdı.

Kod dosyasındaki `bubbleSort` fonksiyonu da kullanılabilir. Hoca, orada yer değiştirme için `swap` çağrılırsa argümanların yine yıldızsız `b+i, b+j` biçiminde gönderilmesi gerektiğini hatırlattı.

## 6. İki Boyutlu Karakter Alanı ve İşaretçi İfadeleri (StringMatrixOps)

### 6.1 Kod

Ders notundaki son örnek "String Matrix Operations" idi. Anlatım kolaylığı için satır ve sütun sayıları sabit tanımlanmış: 3 satır, 64 sütun. Böylece üç tane uzunca olabilecek string saklanabilir. Ekrandaki kod (ekrandan, 02:10:00, 02:20:00):

```c
#define ROWS 3
#define COLS 64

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
    for (i = 0; i < ROWS; i++)
        printf("%s",text[i]);
    ...
```

Burada iki ayrı alan var:

- `text`: matris biçiminde dinamik bir alan. Bu sefer `calloc` ile, satır sayısı kadar `char*` için yer istenir; ayrılamazsa `main`'den çıkılır. Sonra her satıra sütun sayısı kadar `char` için yer ayrılır. Programın sonunda önce döngüyle her `text[i]`, en sonda `text` serbest bırakılır (ekrandan, 02:55:00).
- `mat`: `char*` elemanlı sabit boyutlu bir işaretçi dizisi. Elemanları string sabitleriyle ilk değer almıştır; bunun için hiç `malloc` yapılmamıştır. Koddaki `free(mat[i])` ve `free(mat)` satırları bu yüzden yorum içindedir.

`char *bp, *mp;` satırındaki açıklama şunu anlatıyor: ilk yıldız yalnız sağındaki ada (`bp`) aittir. Bu satır `char *bp; char *mp;` ile aynıdır. `mp`'nin önüne yıldız yazıldığı için ona ikinci bir yıldız eklenip `**mp` olmaz. Yıldızın türe mi ada mı yapışık yazıldığının önemi yoktur; derleyici boşluklara bakmaz, boşluk yalnız beyaz alan karakteridir.

Her satırın sonundaki `\n` karakterleri, `printf` yapıldıkça her çıktı yeni satırda görünsün diye konmuştur; bunlar null karakteri değildir. Stringlerin sonunun `'\0'` ile işaretlendiği hatırlatıldı; `strcpy` bunu otomatik ekler.

Önceki haftalardaki string konusundan hatırlanacağı gibi, `char *` değişkene `=` ile verilen string sabitleri değiştirilemez (immutable). Hoca bu yüzden `mat` içindeki içeriği (örneğin ilk karakteri) değiştiremeyeceğini tahmin etti ve dersin sonunda bunu denedi (bkz. 6.4).

### 6.2 Bellek şeması

Hoca içerikleri Excel'de bir tablo olarak çizdi ve `bp`, `mp` işaretçilerinin gösterdiği satırları okla işaretledi (ekrandan, 02:20:00, 02:35:00):

| | [0] | [1] | [2] | [3] | [4] | [5] | [6] | [7] |
|---|---|---|---|---|---|---|---|---|
| satır 0 (bp →) | 0 | 1 | 2 | 3 | 4 | 5 | `\n` | `\0` |
| satır 1 (mp →) | 6 | 7 | 8 | 9 | A | B | `\n` | `\0` |
| satır 2 | C | D | E | F | G | H | `\n` | `\0` |

`text` ve `mat` aynı içeriğe sahiptir. `bp = text[0]` ilk satırın, `mp = text[1]` ikinci satırın başlangıcını gösterir.

### 6.3 Çıktı tahminleri

Ardından 16 `printf` ifadesinin çıktısı önce tahmin edildi, sonra çalıştırılarak kontrol edildi. Çıktı numarası `j` değişkeniyle yazdırılır, her satırdan sonra `j++` yapılır. Ekrandaki ifadeler (ekrandan, 02:40:00):

```c
bp = text[0]; mp = text[1];  j = 1;
printf("Output %d:%s", j, mp); j++; //(#1)
printf("Output %d:%s", j, mp+1); j++; //(#2)
printf("Output %d:%s", j, mp+2); j++; //(#3)
printf("Output %d:%s\n", j, text ); j++; //(#4) buggy
printf("Output %d:%s", j, *text ); j++; //(#5) **text:crash
printf("Output %d:%c\n", j, text ); j++; //(#6) buggy
printf("Output %d:%c\n", j, *bp); j++; //(#7) %c & *bp: OK
printf("Output %d:%c\n", j, bp); j++; //(#8)%c & bp: buggy
printf("Output %d:%c\n", j, *(bp+2) ); j++; //(#9)
printf("Output%d:%c\n", j, *text ); j++; //(#10)buggy
printf("Output%d:%c\n", j, **text ); j++; //(#11)
printf("Output%d:%c\n", j, *(*(text+1)+2) ); j++; //(#12)
printf("Output%d:%c\n", j, *((text[1])+3) ); j++; //(#13) +3:OK [3]:error
printf("Output%d:%c\n", j, *(*(mat+1))+3 ); j++; //(#14) +3:OK [3]:error
printf("Output%d:%c\n", j, *(*(mat+1)+2) ); j++; //(#15)
printf("Output%d:%d\n", j, mat[2][4]-mat[1][4] ); j++;//(#16)
```

Her ifadenin açıklaması:

- **#1** `%s` ile `mp`: `mp` ikinci satırın başını gösterir, çıktı `6789AB`.
- **#2** `mp+1`: bir sonraki karakterden başlar, çıktı `789AB`.
- **#3** `mp+2`: aynı mantıkla `89AB`.
- **#4** `%s` ile `text`: `text` iki boyutlu bir işaretçidir (`char**`), `%s` ile yazdırmak hatalıdır (buggy); ne çıkacağı belirsizdir. Hoca tahminleri kontrol edebilmek için önce bu satırın `printf` kısmını yoruma aldı, `j++`'yı bıraktı. Sonradan açıp çalıştırınca "Output" yazısının harfleri bile bozuldu. Hoca adres baytlarının konsolda "satır başına git" gibi kontrol karakterlerine denk gelmiş olabileceğini tahmin etti, ama emin olmadığını söyledi.
- **#5** `%s` ile `*text`: `*text` = `text[0]`. Hoca `**text` yazınca programın çöktüğünü gördü, `*text` ile çalıştı. Hoca bütün matrisin yazılabileceğini düşünmüştü ("Tüm matris?"). Ama yalnız ilk satır (`012345`) çıktı, çünkü satırın sonundaki `'\0'` karakterini görünce string bitmiş sayılır.
- **#6** `%c` ile `text`: bir adresi tek karakter olarak yazdırmaya çalışır. Adres büyük bir sayıdır, ASCII kodu o kadar geniş değildir; en düşük anlamlı baytlarına ne denk gelirse o çıkar. Buggy.
- **#7** `%c` ile `*bp`: `0`.
- **#8** `%c` ile `bp`: #6 ile aynı mantık, buggy.
- **#9** `*(bp+2)`: `bp` ilk satırın başı, `+2` ile üçüncü karakter: `2`.
- **#10** `%c` ile `*text`: `*text` bir işaretçidir (`char*`), tek karakter olarak yazdırmak anlamsızdır, buggy. Çalıştırınca #8 ve #10 aynı karakteri verdi; hoca ASCII tablosuna bakıp bunun 96 kodlu karaktere benzediğini gördü, ama nedenini kesinleştiremedi.
- **#11** `**text`: iki düzey dolaylı erişim, `text[0][0]` = `0`.
- **#12** `*(*(text+1)+2)`: 1. satırın 2. elemanı, `8`.
- **#13** `*((text[1])+3)`: 1. satırın 3. elemanı, `9`. Yorumdaki not: `+3` doğrudur. Yıldızlı ifadede `[3]` yazılırsa derleme hatası olur. Ayrıca `text`'in 3 indisli bir satırı yoktur (yalnız 0, 1, 2), satır indisine 3 yazmak da hatadır.
- **#14** `*(*(mat+1))+3`: hoca bunun işaretçi aritmetiği açısından #13 ile aynı yere denk geldiğini söyledi; çıktı `9`.
- **#15** `*(*(mat+1)+2)`: `mat[1][2]` = `8`.
- **#16** `%d` ile `mat[2][4]-mat[1][4]`: `mat[2][4]` = `G`, `mat[1][4]` = `A`. `G`'nin ASCII kodu 71, `A`'nınki 65'tir; fark `6`. Bu tamamen aritmetik olarak hesaplanan bir 6'dır, tablodaki '6' karakteriyle bir ilgisi yoktur. Hoca A'nın 65 olduğunu ezberinden söyledi, ama bunun önemli olmadığını ekledi: önemli olan G'nin A'dan 6 harf sonra gelmesidir. Küçük harflerde de aynı mantık geçerlidir.

> **Ders sonrası not:** #14'teki ifadede `+3` en dıştaki yıldızın dışındadır. Bu yüzden önce `*(*(mat+1))` ile `mat[1][0]` karakteri ('6') alınır, sonra karakter koduna 3 eklenir: '6' + 3 = '9'. Çıktı #13 ile aynı olsa da bu adres aritmetiği değil karakter aritmetiğidir. `*(*(mat+1)+3)` yazılsaydı adres aritmetiğiyle `mat[1][3]` = '9' elde edilirdi. Ajan iki biçimi de gcc ile çalıştırarak doğruladı.

Çalıştırınca bütün tahminlerin (#5 dışında) doğru olduğu görüldü: 1-3 için `6789AB`, `789AB`, `89AB`; 7 için `0`, 9 için `2`; 11-16 için `0`, `8`, `9`, `9`, `8`, `6`. Ajan hatalı satırlar çıkarılmış kodu gcc ile derleyip çalıştırdı; çıktılar aynıdır.

> **Ek bilgi (derste anlatılmadı):** `printf`'te biçim belirleyicisiyle argüman türü uyuşmazsa (`%s`'e `char**`, `%c`'ye işaretçi vermek gibi) davranış tanımsızdır. Bu yüzden #4, #6, #8, #10'un çıktısı derleyiciye, sisteme ve o anki belleğe göre değişebilir; gcc `-Wall` bu satırlar için uyarı verir.

### 6.4 Değiştirilebilir ve değiştirilemez stringler

Dersin sonunda bir karakter değiştirme denendi (ekrandan, 02:55:00):

```c
text[0][0] = 'X'; mat[0][0] = 'X';
//printf("Output%d:%c\n", j, mat[0][0] ); j++;//(#17) crash: immutable
//printf("Output%d:%c\n", j, text[0][0] ); j++;//(#18)
printf("Output %d:%s", j, *text ); j++; // (#5) **text:crash
```

`mat[0][0] = 'X'` ataması yapıldığı anda program çöktü ve takılı kaldı. Hoca bunun nedeninin `mat` içindeki stringlerin değiştirilemez (immutable) olması olduğunu söyledi. `text` ise `calloc` ile alınmış ve `strcpy` ile doldurulmuş, değiştirilebilir (mutable) bir alandır. `text[0][0] = 'X'` sorunsuz çalıştı ve `*text` yazdırıldığında ilk harfin X olduğu görüldü. Tek karakter için `%c` ile `**text` ya da `text[0][0]` kullanılabilir. Sonuç olarak string sabitlerini okumakta sorun yoktur, ama yazma (değiştirme) işlemi her türlü sorunu çıkarır.

> **Ek bilgi (derste anlatılmadı):** String sabitleri genellikle belleğin salt okunur bölümünde tutulur. Bu yüzden onları değiştirmeye çalışmak çoğu sistemde programın çökmesine yol açar. Değiştirilebilir bir kopya için `char s[] = "...";` biçimi ya da dinamik alana `strcpy` kullanılır.

## 7. Örnek Sorular

**Soru 1** (ekrandan, 02:20:00 - 02:40:00): `text` ve `mat` yukarıdaki gibi tanımlanmış ve doldurulmuşken, `bp = text[0]; mp = text[1];` olsun. Aşağıdaki ifadelerin çıktısı nedir?
`mp`, `mp+1`, `mp+2` (`%s` ile); `*bp`, `*(bp+2)`, `**text`, `*(*(text+1)+2)`, `*((text[1])+3)`, `*(*(mat+1))+3`, `*(*(mat+1)+2)` (`%c` ile); `mat[2][4]-mat[1][4]` (`%d` ile).

> **Çözüm (derste verildi):** `6789AB`, `789AB`, `89AB`; `0`, `2`, `0`, `8`, `9`, `9`, `8`; `6` ('G' − 'A' = 71 − 65). `*text` `%s` ile yalnız ilk satırı (`012345`) yazar, çünkü satır sonunda `'\0'` vardır.

**Soru 2** (ekrandan, 02:50:00): Aşağıdaki boşluklu kod, kullanıcının girdiği `n` tamsayıyı selection sort ile sıralayan programın iskeletidir. Boşlukları doldurunuz; bellek ayırma fonksiyonu yer ayrılamazsa programı sonlandırmalı, ayrılan bellek sonunda serbest bırakılmalıdır.

```c
void selectionSort( int *b, ________ ) {

}

void printList( int *list, int n ) {
    int i;
    printf("\n");
    for( i=0; i<n; i++ )
        printf("%5d ",*(list+i));
}

int* allocateMemory( __________, __________ ) {

}

int main(int argc, char *argv[]){
    int i, n;
    int *p;
    printf("Kac tamsayi girmek istiyorsunuz? ");
    scanf("%d",&n);
    p = allocateMemory( __________, __________ )

    __________ (p);
    return 0;
}
```

> **Çözüm (derste verilmedi; derste yazılan koddan kurulmuştur):** `selectionSort`'un ikinci parametresi `int n` olur, gövdesi 5.4'teki gibidir (`getPosOfMin` ve `swap(b+i, b+minPos)` ile). İskelette `allocateMemory` iki parametreli bırakılmıştır. Derste yazılan tek parametreli `allocateMemoryForInt(int n)` için ikinci boşluk olarak örneğin eleman boyutu (`int size`) düşünülebilir:
>
> ```c
> int* allocateMemory( int n, int size ) {
>     int *p = (int*) malloc( n * size );
>     if( p == NULL ) { printf("Bellek ayrilamadi"); exit(-1); }
>     return p;
> }
> ```
>
> `main`'de `p = allocateMemory( n, sizeof(int) );`, ardından `enterList(p, n); printList(p, n); selectionSort(p, n); printList(p, n);` ve en sonda `free (p);` yazılır. <!-- BELİRSİZ: İskeletteki ikinci parametrenin tam olarak ne olması istendiği derste söylenmedi. -->

**Soru 3** (derste sözlü, 01:14:35): İki boyutlu dinamik alan örneğini genişleterek iki matrisin çarpımını yapan programı yazınız (alıştırma olarak bırakıldı).

> **Çözüm (derste verilmedi):** $A$ matrisi $n \times m$, $B$ matrisi $m \times k$ ise $C = AB$ matrisi $n \times k$ boyutludur ve $C_{ij} = \sum_{t=0}^{m-1} A_{it} B_{tj}$ olur. Ajanın yazıp gcc ile test ettiği çözüm:
>
> ```c
> #include <stdio.h>
> #include <stdlib.h>
> int **allocMat(int rows, int cols) {
>     int i, **m = (int **) malloc(rows * sizeof(int *));
>     if (m == NULL) { printf("Bellek ayrilamadi"); exit(-1); }
>     for (i = 0; i < rows; i++) {
>         m[i] = (int *) calloc(cols, sizeof(int));
>         if (m[i] == NULL) { printf("Bellek ayrilamadi"); exit(-1); }
>     }
>     return m;
> }
> void freeMat(int **m, int rows) {
>     int i;
>     for (i = 0; i < rows; i++) free(m[i]);
>     free(m);
> }
> int main(void) {
>     int n, m, k, i, j, t, **A, **B, **C;
>     scanf("%d %d %d", &n, &m, &k);
>     A = allocMat(n, m); B = allocMat(m, k); C = allocMat(n, k);
>     for (i = 0; i < n; i++) for (j = 0; j < m; j++) scanf("%d", &A[i][j]);
>     for (i = 0; i < m; i++) for (j = 0; j < k; j++) scanf("%d", &B[i][j]);
>     for (i = 0; i < n; i++)
>         for (j = 0; j < k; j++)
>             for (t = 0; t < m; t++)
>                 C[i][j] += A[i][t] * B[t][j];
>     for (i = 0; i < n; i++) {
>         for (j = 0; j < k; j++) printf("%5d", C[i][j]);
>         printf("\n");
>     }
>     freeMat(A, n); freeMat(B, m); freeMat(C, n);
>     return 0;
> }
> ```
>
> Test: $A = \begin{pmatrix}1&2&3\\4&5&6\end{pmatrix}$, $B = \begin{pmatrix}7&8\\9&10\\11&12\end{pmatrix}$ için çıktı $\begin{pmatrix}58&64\\139&154\end{pmatrix}$. `C` `calloc` ile açıldığı için toplama sıfırdan başlar.

## Dersin Toparlaması

Bu derste dinamik bellek yönetiminin ayrıntıları hem slaytlardan hem de çalıştırılan kodlardan izlendi. `malloc` yalnız yer ayırır, `calloc` ayırıp sıfırlar, `realloc` bloğu büyütür (yer varsa aynı adreste kalır, yoksa taşır), eski içeriği korur ama yeni kısmı sıfırlamaz. Her ayırmanın eşlenik bir `free`'si olmalıdır; `free` başlangıç adresini istediği için başlangıç işaretçisi kaydırılmaz. Yer ayrılamadığında `NULL` kontrolü yapılıp sıfır olmayan bir kodla çıkılır. İki boyutlu alan, satır işaretçilerinden oluşan bir `int*` dizisi ile her satırın kendi `int` dizisinden kurulur. Satırlar farklı uzunlukta olabilir ve serbest bırakma ters sırada yapılır.

Bu araçlarla selection sort, global değişken kullanmadan, işaretçi ve eleman sayısını parametre olarak aktaran modüler fonksiyonlarla yeniden yazıldı. Bu sırada fonksiyona değer değil adres göndermenin önemi `swap` örneğinde görüldü. Son olarak iki boyutlu karakter alanında işaretçi ifadelerinin hangi karakteri ya da alt stringi gösterdiği adım adım çözüldü. String sabitlerinin değiştirilemez, dinamik alana kopyalanan stringlerin ise değiştirilebilir olduğu gösterildi. Bir sonraki konu fonksiyonlara parametre aktarmanın incelikleridir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
