# Ders 7 Genişletilmiş Notu: İşaretçiler ve Diziler, Sıralama Algoritmaları ve Karakter Katarları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölümün Planı
- 2. İşaretçi Temelleri
- 3. Dizileri Hatırlama: Tanım ve Bellekte Saklanma
- 4. Dizilere İlk Değer Verme
- 5. Dizi Elemanlarına İşaretçiyle Erişim
- 6. Adresleri Program Çıktısında Görmek
- 7. Diziyi Yalnız İşaretçiyle Dolaşmak
- 8. Kabarcık Sıralaması: Her Şey main İçinde
- 9. Kodu Fonksiyonlara Bölmek
- 10. Seçmeli Sıralama ve Karşılaştırma Sayısı
- 11. Karmaşıklığa İlk Bakış
- 12. Yerel Değişkenleri Global Yapmanın Sonucu
- 13. C'de Karakter Katarları (String)
- 14. String Atamaları: Neler Yapılır, Neler Yapılamaz
- 15. Değiştirilebilir String: malloc ve strcpy
- Örnek Sorular

## 1. Bölümün Planı

Ders, işaretçiler (pointer) ve diziler konusundan devam etti. Hoca bu bölümün dersin "ciddi ve çetrefil" kısmı olduğunu söyledi. Plan şöyleydi: önce diziler ve elemanlarına erişim hatırlanacak, sonra elemanların bellekte nasıl yerleştiği görülecek, ardından dizilere işaretçi üzerinden erişilecek. Bunun için işaretçiye kısa bir giriş yapılacak. C'de string ayrı bir tür olmadığı ve karakter dizisi olarak ele alındığı için diziler ve işaretçiler en çok string işlemlerinde kullanılır. String'lerin uzunluğu baştan bilinmediğinde dinamik bellek yönetimine de girilir. Daha sonraki konular çok boyutlu diziler, bunlarda işaretçiyle dolaşma ve işaretçinin işaretçisidir.

## 2. İşaretçi Temelleri

### 2.1 Örnek kod

Hoca işaretçinin nasıl tanımlandığını ve kullanıldığını şu slayt üzerinden anlattı (ekrandan, 00:05:00):

```c
#include <stdio.h>
int main(int argc, char *argv[]) {
    short i,j; //short integers
    short *p;  //pointer to short
    i = 123;   //statement #1
    j = 321;   //statement #2
    p = &i;    //statement #3: p now shows the memory address of i
    j = *p;    //statement #4: * means: use the indirect (pointer) value of p
    printf("i:%d j:%d\n", i, j);
    i += 2; j += 3; printf("i:%d j:%d\n", i, j); //statement #5
    return 0;
}
```

Slaytın altında "What will happen?" sorusu vardı.

`i` ve `j` iki `short` değişkendir; tanımlanır tanımlanmaz bellekte her birine 2 baytlık yer ayrılır. `p` ise bu değişkenlerden herhangi birini gösterebilecek bir işaretçidir. İşaretçi tanımlanırken adının başına `*` konur. Hoca bu operatörün dereferans operatörü diye de anıldığını, "referans"ın bir bellek alanını göstermek anlamına geldiğini söyledi.

> **Hocanın vurgusu:** İşaretçinin türü, göstereceği verinin türüyle aynı olmalıdır. Burada gösterilecek değişkenler `short` olduğu için işaretçi de `short *` tanımlanır.

### 2.2 Adım adım ne olur

- Statement 1 ve 2: `i`'nin simgelediği bellek alanına 123, `j`'ninkine 321 yazılır.
- Statement 3: `p = &i;` ile `p`'nin `i`'yi göstermesi sağlanır. İşaretçinin amacı veri saklamak değil, veriye işaret etmektir; içeriği bir bellek adresidir. Bu yüzden `p = i;` yazılamaz: `p` işaretçi, `i` ise `short` değerdir, türler uyumsuzdur. Türlerin uyması için `i`'nin adresi `&` (ampersand) ile alınır.
- Statement 4: `j = *p;` ile `j`'ye `p`'nin gösterdiği yerdeki değer yazılır. `j = p;` yazmak işe yaramaz, çünkü `p`'nin kendi değeri bir adrestir. `j = &p;` de yanlıştır; işaretçinin bellekte hangi adreste tutulduğu burada önemsizdir. `*p` ise `short` türündedir, `j` de `short` olduğu için tür eşitliği sağlanır.
- İlk `printf` iki değişken için de 123 yazar. Ama `i` ve `j` hâlâ ayrı değişkenlerdir.
- Statement 5: `i` 2 artar ve 125 olur; `j` `i`'den bağımsız olarak 3 artar ve 126 olur. İkinci `printf` `i:125 j:126` yazar.

### 2.3 Bellek tablosu

Hoca kodu Dev-C++'ta çalıştırdı ve yanında şu tabloları gösterdi. Adresler tamamen varsayımdır (ekrandan, 00:15:00):

| Değişken | Adres | Statement 4'ten sonra | Statement 5'ten sonra |
|---|---|---|---|
| `i` | 1200 | 123 | 125 |
| `j` | 1202 | 123 | 126 |
| `p` | 1204 | 1200 | 1200 |

Tanım anında derleyici 1200 adresinden başlayarak `i` için 2 bayt, ardından `j` için 2 bayt, ardından `p` için yer ayırır. Bu gözler "boş" değildir; önceki çalışmalardan kalan anlamsız bitler vardır, ama mantıksal olarak bir anlam taşımazlar. `p = &i;` sonrasında `p`'nin içeriği 1200 olur ve bu bir adres değeridir. `j = *p;` "1200 adresine git, orada ne yazıyorsa ifadenin değeri odur" diye değerlendirilir.

Program çalıştırılınca önce `i:123 j:123`, sonra `i:125 j:126` çıktısı alındı. Kod gcc ile derlenip çalıştırıldı, aynı çıktı elde edildi.

> **Ders sonrası not:** Tabloda `p` için 2 baytlık yer (1204) varsayılmıştır. Gerçek sistemlerde işaretçinin boyu gösterdiği türe değil sisteme bağlıdır; büyük olasılıkla 4 ya da 8 bayttır. Tablodaki adresler yalnız anlatım içindir.

## 3. Dizileri Hatırlama: Tanım ve Bellekte Saklanma

Bir dizi şöyle tanımlanır: önce dizide saklanacak elemanların türü (dizinin türü), sonra dizinin adı, sonra köşeli parantez içinde dizinin kapasitesi (alabileceği eleman sayısı), en sonda noktalı virgül. Bir elemana erişmek için dizinin adından sonra köşeli parantez içinde indis yazılır. İndisler sıfırdan başlar: ilk eleman 0 indisli, ikinci eleman 1 indisli elemandır.

Bellekte saklanma için hoca `int` türünden 5 elemanlı bir dizi örneği verdi ve dizinin onaltılık 1000 adresinden başladığını varsaydı. `int` 4 bayt olduğu için 0 indisli eleman 1000–1003 baytlarını, 1 indisli eleman 1004–1007 baytlarını kaplar ve böyle 5 göz ayrılır. Tanımdan hemen sonra gözlerdeki değerler anlamsızdır. Örnekte 0 indisli elemana 15, 1 indisli elemana 17 atanmış, 2 indisli eleman atlanmış, 3 indisli elemana da ilk iki elemanın toplamı yazılmıştır. Son durum: 0. gözde 15, 1. gözde 17, 2. gözde rastgele bir değer, 3. gözde 32, 4. gözde yine anlamsız bir değer.

<!-- BELİRSİZ: Bu örneğin slayttaki tam kodu karelerde görülmedi; değerler altyazıdan alındı. -->

## 4. Dizilere İlk Değer Verme

Dizi tanımlanırken elemanlara değer de verilebilir. Hoca şu slaytı kullandı (ekrandan, 00:20:00):

```c
int a_ar[5];
int b_ar[5] = {1, 2, 3.5, 4, 5};
int c_ar[5] = {1, 2, 3};

char d_ar[] = {'a', 'b', 'c', 'd'};
```

Slayttaki maddeler şunlardır:

- Dizinin eleman sayısından fazla ilk değer girmek yanlıştır.
- Eleman sayısından az ilk değer girilirse kalan elemanlar sıfırla başlatılır.
- 3.5 tam sayı değeri 3'e çevrilir.
- İlk değer verilirken dizi boyutu yazılmayabilir; derleyici eleman sayısını kendisi bulur.

`b_ar` tam sayı dizisidir, ama üçüncü elemana 3.5 yazılmıştır. Otomatik dönüşüm yapılır, küsurat atılır ve 2 indisli elemana 3 yazılır. `c_ar`'ın 5 elemanından yalnız ilk üçüne değer verilmiştir.

> **Ders sonrası not:** Hoca `c_ar`'ın kalan elemanlarının "tanımsız, rastgele" olacağını söyledi. Doğrusu slayttaki gibidir: ilk değer listesi verilen dizide listede olmayan elemanlar sıfır olur. gcc ile denendi, `c_ar[3]` ve `c_ar[4]` 0 çıktı.

İlk değer vermek küçük diziler için mantıklıdır; 50 elemanlık bir dizinin bütün değerlerini böyle yazmak angarya bir iştir. İlk değer listesi verildiğinde köşeli parantez içine boyut yazmak gerekmez: `d_ar` için küme parantezinde 4 eleman yazıldığından dizi 4 elemanlı olur.

> **Hocanın vurgusu:** Dizi bir kez belli bir kapasiteyle tanımlandıktan sonra C'de bu kapasite değiştirilemez. Değişken boyutlu verilerle çalışmak için dinamik bellek yönetimini ve işaretçi kullanımını bilmek gerekir.

## 5. Dizi Elemanlarına İşaretçiyle Erişim

### 5.1 Slayt

Hoca şu slaytı anlattı (ekrandan, 00:25:00):

```c
short ar[4];
short *p;

p = & ar[0]; // assigns the address of array element 0 to p.
```

- `p = ar;` yukarıdaki atamayla aynıdır.
- `*(p+3)`, `ar[3]` ile aynı bellek içeriğini gösterir.

```c
int ai[4];
scanf("%d",&ai[0]);
```

Sağ sütun:

```c
float ar[5], *p;
...
p = ar ;      // legal
ar = p;       // illegal
&p = ar;      // illegal
ar++;         // illegal
ar[1] = *(p+3); // legal
p++;          // legal
```

### 5.2 Açıklama

`short` bir dizinin elemanları `short` olduğundan onları dolaşacak işaretçi de `short *` olmalıdır. İşaretçinin diziyi göstermesi için `p = &ar[0];` yazılır: işaretçi dizinin ilk elemanını göstersin. Kısa yazımı `p = ar;`'dir. Hoca kod yazarken kısa yazımı tercih ettiğini söyledi; iki komut aynı işi yapar, çünkü dizinin adı otomatik olarak dizinin ilk elemanını gösteren bir referans gibi yorumlanır. `&ar[0]`, 0 indisli elemanın bellekteki adresidir ve bu adres `p`'ye atanır.

`scanf` her zaman bellek adresi ister. Normal bir değişkeni okurken başına `&` konduğu gibi, bir dizi elemanını okurken de `&` konmalıdır. `&` konmazsa `ai[0]` elemanın değeri olur, oysa `scanf` ikinci parametre olarak değer değil adres bekler.

Sağdaki örnekte `float ar[5], *p;` aynı satırda tanımlanınca `p` de otomatik olarak `float *` olur.

- `p = ar;` geçerlidir. Ama eşitliği ters çevirmek (`ar = p;`) geçersizdir: dizi aslında n elemanlık bir alandır; ona bir işaretçi atamanın anlamı yoktur, atama türleri uyumsuzdur.
- `&p = ar;` geçersizdir: `&p`, `p` işaretçisi için bellekte ayrılmış adresi simgeler. Bu tek elemanlık göze n elemanlık bir dizi atanamaz.
- `ar++;` geçersizdir: bunun ne demek olduğu belli değildir. Her elemanı mı artırmak, dizinin bir sonraki gözden mi başlamasını istemek? Anlamsızdır.
- `ar[1] = *(p+3);` geçerlidir. `p` `float *` olduğu için `p+3` "3 tane `float` sonrasındaki adres" demektir. `p` dizinin 0. elemanını gösterdiğinden `p+0` ilk elemanı, `p+1` birinci, `p+2` ikinci, `p+3` üçüncü indisli elemanı gösterir. Yani `*(p+3)` tamamen `ar[3]` demektir ve komut "dizinin 1 indisli gözüne 3 indisli gözdeki değeri ata" anlamına gelir. Buradaki `*` önemlidir; silinirse yine yanlış bir şey yapılmış olur.
- `p++;` geçerlidir: işaretçi artık bir sonraki elemanı gösterir.

> **Hocanın vurgusu:** `p++` ya da `p+3` yazarken bayt hesabı yapmak gerekmez. `p += 8` ya da `sizeof`'lu ifadeler yazma derdinden kurtarır, daha kavramsal düşünmeyi sağlar. İşaretçinin türü neyse, artırmak o türden bir sonraki elemanı göstermek demektir.

Hoca anlatırken önce `float`'ı 8 bayt varsaydı. Sonra Dev-C++'ta `printf("%d", sizeof(float));` ile denedi ve sonucun 4 olduğunu gösterdi (ekrandan, 00:30:00). Bu yüzden tabloyu 4 baytlık adımlarla kurdu.

### 5.3 Tablo üzerinde izleme

Hoca bir Excel tablosunda "Sembolik İsim, Adres, Değer" sütunlarını kurdu (ekrandan, 00:35:00). Dizinin 1000 adresinden başladığı, `p`'ye de 1020 adresinin ayrıldığı varsayıldı. Yerin nereye ayrılacağını derleyici belirler, önceden bilinemez.

| Sembolik isim | Adres | Değer |
|---|---|---|
| `float ar[5]`, `ar[0]` | 1000 | 1,00 |
| `ar[1]` | 1004 | 2,00 |
| `ar[2]` | 1008 | 3,00 |
| `ar[3]` | 1012 | 4,00 |
| `ar[4]` | 1016 | 5,00 |
| `float *p` | 1020 | 1000 |

İşaretçinin değeri tam sayı olarak yazılır, çünkü bellek adresi küsuratlı olamaz.

- `p = ar;` sonrasında `p`'nin değeri 1000'dir.
- `ar = p;` için hoca şöyle dedi: `p` bir tam sayı adres, `ar` ise beş elemanlık bir dizi; tamamen farklı kavramlardır ve derleme hatası alınır.
- `&p = ar;` "1020 numaralı göze diziyi ata" demektir. Hoca bunu elma ile armuda benzetti: biri dizi, biri adres; birbirine atanamaz.
- `ar++;` için: `ar` aslında 1000 adresinin adıdır. Bellek adresinin kendisi değiştirilemez.
- `ar[1] = *(p+3);`: `p` 1000'i gösterir, `p+3` 3 göz ilerisi yani 1012'dir (`float` 4 bayt, 3 × 4 = 12 bayt). Hoca bu çarpımı dillendirmeyi sevmediğini, kafa karıştırmaması için arka planda otomatik yapıldığını düşünmenin daha iyi olduğunu söyledi. 1012 değeri değil, 1012 adresindeki 4,00 değeri kopyalanmak istenir; bu yüzden başa `*` konur. `ar[1]`'in değeri 2,00'den 4,00'e değişir.
- `p++;` sonrasında `p` bir sonraki elemanı, yani `ar[1]`'i gösterir ve değeri 1004 olur.

Hocanın tabloya düştüğü not: `ar[1]` için "4,00 #1 (2,00)", `p` için "1004 #2 (1000)" (ekrandan, 00:45:00). Parantez içindeki sayılar eski değerlerdir.

### 5.4 Öğrenci sorusu: dizi adı neden artırılamaz

**Soru:** `ar++` neden geçersiz? **Cevap:** Dizi bir kez tanımlanınca türü ve eleman sayısı sabittir, değiştirilemez. `ar++` ise `ar = ar + 1` gibi bir değişiklik dayatmaya çalışır. Tanımı esnetsek bile ne demek istediğimiz belli değildir.

Öğrenci bunun "ilk elemanı bir artırmak" anlamına gelebileceğini düşündüğünü söyledi. Hoca, öyle bir şey isteniyorsa doğru yazımın `ar[0]++` olduğunu söyledi. Sohbetten gelen "`*ar++` yazsak olur mu?" sorusuna da "yine olmaz" dedi. Bunlar diziye bir işaretçi atandıktan sonra o işaretçi üzerinden yapılabilecek işlemlerdir.

### 5.5 Kodda deneme

Hoca slayttaki komutları Dev-C++'ta yazdı (ekrandan, 00:45:00):

```c
int main(int argc, char *argv[])
{
    float ar[5] = {1.0,2.0,3.0,4.0,5.0} ;
    float *p;  //pointer to short
    int i;
    p = ar;

    ar[1] = *(p+3);
    for(i=0;i<5;i++)    printf("%f ", ar[i]);
    printf("\n");
    printf("p->%f\n",*p);
    p++;
    printf("p->%f\n",*p);

    system("pause");
    return 0;
}
```

Çıktıda dizi `1 4 3 4 5` olarak yazıldı. `p` önce 1'i gösteriyordu, `p++` sonrasında 4'ü gösterdi. Ama bu 4 `ar[1]` mi, `ar[3]` mü? Bunu ayırt etmek için hoca `p++` yerine `p += 2;` yazdı. Bu durumda `p` 3'ü gösterdi; demek ki işaretçi beklenen yeri gösteriyordu. Hoca açıklamadaki "pointer to short" yorumunun önceki örnekten kaldığını, ders sonunda fark edip düzelttiğini de söyledi.

Ardından geçersiz komutlar denendi. `ar++;` için derleyici "wrong type argument to increment" benzeri bir hata verdi. Parantezin yeri değiştirilerek yapılan denemeler, `ar = p;` ve `&p = ar;` da derleme hatası verdi.

## 6. Adresleri Program Çıktısında Görmek

Hoca Excel'de çizdiği tablonun gerçekte nasıl olduğunu görmek için dizinin elemanlarının ve işaretçinin adreslerini yazdırdı. Döngüde her eleman için önce parantez içinde adresi (`&ar[i]`, `%d` ile), sonra değeri (`%.2f` ile) yazdırdı. Döngüden sonra işaretçinin kendi saklandığı yeri (`&p`) ve değerini (`p`) yazdırdı. Sadece `p` yazılırsa işaretçinin gösterdiği yer, `&p` yazılırsa işaretçinin saklandığı yer çıkar.

İlk denemede işaretçinin değeri yanlış çıktı. Hoca hatasını buldu: işaretçinin içeriği tam sayı olduğu hâlde biçim olarak `%.2f` yazmaya devam etmişti; `%d` olması gerekiyordu. Düzeltilince çıktı şöyle oldu (ekrandan, 00:55:00):

```text
(37814000) 1.00
(37814004) 2.00
(37814008) 3.00
(37814012) 4.00
(37814016) 5.00
(37813996) 37814000
```

Ardışık elemanlar 4'er bayt arayla yerleşmiştir. `p`'nin değeri dizinin ilk elemanının adresidir. İşaretçinin kendisine ayrılan yer her çalıştırmada farklı olabilir; derleyici o anda ayrılan bellek alanını nasıl kullanmak istiyorsa öyle yerleştirir. Ardından `p++` yapılıp `*p` de yazdırıldı: işaretçinin kendi adresi değişmedi, içeriği 4 artarak ikinci elemanı gösterdi ve `*p` 2.0 oldu.

> **Ek bilgi (derste anlatılmadı):** Adresleri yazdırmanın taşınabilir yolu `%p` biçimi ve `(void *)` dönüşümüdür. 64 bitlik sistemlerde adres `int`'e sığmayabilir, bu yüzden `%d` yanlış sonuç verebilir.

**Soru:** `for` döngüsünün altındaki satır süslü parantez içinde olmadığı hâlde nasıl döngüye giriyor? **Cevap:** Döngüye yalnız hemen altındaki tek komut girer; o komut dizinin beş elemanını yazar. Altındaki işaretçiyi yazdıran satır döngünün dışındadır ve bir kez çalışır.

**Soru:** Adresler tam sayı olarak mı tutuluyor? **Cevap:** Evet. Bellek bayt bayt adreslenir: 0 numaralı bayt, 1 numaralı bayt, 2 numaralı bayt diye. Yarım baytlık (4 bitlik) adresleme yoktur. Bu yalnız C'de değil bütün bilgisayar sistemlerinde böyledir.

**Soru:** C'de diziler heap bellekte mi tutuluyor? **Cevap:** Hoca "heap'te tutuluyor diyebiliriz" dedi.

> **Ders sonrası not:** Hoca dizilerin heap'te tutulduğunu söyledi. Doğrusu: fonksiyon içinde tanımlanan yerel diziler (bu dersteki `float ar[5]` gibi) yığında (stack), global diziler statik veri alanında tutulur. Heap'te yalnız `malloc` gibi fonksiyonlarla dinamik olarak ayrılan alanlar bulunur.

## 7. Diziyi Yalnız İşaretçiyle Dolaşmak

Aradan sonra hoca diziyi indis yerine işaretçiyle dolaştı. Döngüde `p++` kullanılırsa işaretçinin dizinin ilk elemanını gösterdiği bilgisi kaybolur. Bunu kaybetmemek için `p+i` ve `*(p+i)` kullanıldı. Döngüden önce ve sonra işaretçinin saklandığı yer, içeriği ve gösterdiği değer yazdırıldı (ekrandan, 01:10:00):

```c
int main(int argc, char *argv[])
{
    float ar[5] = {1.0,2.0,3.0,4.0,5.0} ;
    float *p;  //pointer to short
    int i;
    p = ar;

    printf("(%d) %d\t%f\n", &p, p, *p);
    for(i=0;i<5;i++) {
        printf("(%d) %.2f\n", p+i, *(p+i));

    }
    printf("(%d) %d\t%f\n", &p, p, *p);

    system("pause");
    return 0;
}
```

Çıktıda işaretçinin kendisi bir adreste tutuluyor, gösterdiği yer dizinin ilk elemanının adresi, oradaki değer de 1.0'dı. Döngü bütün elemanları işaretçi üzerinden dolaştı. Döngüden sonra işaretçi hâlâ dizinin ilk elemanını gösteriyordu.

> **Hocanın vurgusu:** Notasyon önemlidir. Parantez nerede, `*` nerede, `+` nerede, `&` var mı yok mu; `&`'nin, `*`'ın ya da hiçbirinin olmaması farklı anlamlara gelir ve çok farklı sonuçlar verir.

## 8. Kabarcık Sıralaması: Her Şey main İçinde

Hoca diziler üzerinde bir sıralama örneğine geçti. Amaç, odaklı ayrı fonksiyonlar yazmanın avantajını ve değişken kapsamı (scope) kavramını yeniden vurgulamaktı. Örnek en kötü tasarımdan daha iyisine adım adım gidiyordu. İlk sürümde bütün kod `main` içindedir ve fonksiyon yoktur. Hoca kodları WordPad'den IDE'ye yapıştırdı, çünkü renklendirme anlamayı kolaylaştırıyordu (ekrandan, 01:15:00 ve 01:20:00):

```c
#include <stdio.h>
#define ARR_SIZE 8

//BUBBLE SORT WITHOUT FUNCTIONS AND DYNAMIC MEMORY
int main(int argc, char *argv[])
{
    int i, j, tmp;
    int arr[ARR_SIZE];
    for( i=0; i<ARR_SIZE; i++ ) {
        printf("Enter integer #%d: ", i+1);
        scanf("%d",&arr[i]);
    }
    printf("\nThe unsorted array is: ");
    for( i=0; i<ARR_SIZE; i++ )
        printf("%5d", arr[i]);
    for( i=0; i<ARR_SIZE-1; i++ ) {
        for( j=i+1; j<ARR_SIZE; j++ ) {
            if( arr[i] > arr[j] ) {
                tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
                //Verbose code to show the bubbling
                printf("\nThe array has become : ");
                for( tmp=0; tmp<ARR_SIZE; tmp++ )
                    printf("%5d", arr[tmp]);
            }
        }
    }
    printf("\nThe sorted array is  : ");
    for( i=0; i<ARR_SIZE; i++ )
        printf("%5d", arr[i]);
    /* ... */
}
```

<!-- BELİRSİZ: Kodun son satırları (büyük olasılıkla system("pause"); return 0;) karede görünmedi, /* ... */ ile gösterildi. -->

`/* ... */` ile gösterilen son satırlar karede görünmedi.

Kodun parçaları:

- Dizi boyutu `#define ARR_SIZE 8` ile bir sabit olarak verildi. Hoca nedenini şöyle anlattı: kodda 8 görüldüğünde bunun dizinin kapasitesi mi, bir göze yazılacak değer mi, bir artış miktarı mı olduğu karışabilir. Sabit bu karışıklığı önler. 10 elemanla çalışmak istenirse yalnız bu satır değiştirilir; geri kalan düzenlemeyi derleyici ve önişlemci yapar.
- Takas (swap) için `int` türünde `tmp` değişkeni kullanılır, çünkü dizi `int`'tir.
- Kullanıcıdan elemanlar alınırken `scanf("%d",&arr[i]);` içinde `&` vardır.
- Yazdırmada `%5d` ile her sayı 5 karakterlik alana hizalanır; tek basamaklı sayılar için yeterlidir, büyük sayılar için `%8d` ya da `%10d` kullanılabilir.
- Dış döngü 0'dan `ARR_SIZE-1`'e kadar, iç döngü dış döngünün indisinin bir fazlasından son elemana kadar döner. Baktığımız eleman sonraki bir elemandan büyükse takas edilir ve dizinin ara hali yazdırılır.

Hoca 5 3 7 8 1 2 9 4 girdisiyle çalıştırdı (6'yı bilerek atlamıştı). İlk çalıştırmada önce sırasız dizinin doğru okunduğunu kontrol etmek gerektiğini söyledi. Sıralı dizi 1 2 3 4 5 7 8 9 çıktı. Kod gcc ile derlenip aynı girdiyle çalıştırıldı, sonuç aynıdır.

> **Ek bilgi (derste anlatılmadı):** Bu kod `arr[i]` ile ondan sonraki bütün `arr[j]`'leri karşılaştırır. Ders kitaplarındaki klasik kabarcık sıralaması ise komşu elemanları (`arr[j]` ile `arr[j+1]`) karşılaştırır; bu sürüme çoğu zaman "değiş-tokuş sıralaması" (exchange sort) da denir. İkisi de $O(n^2)$'dir.

Hoca adın kaynağını şöyle açıkladı: büyük sayılar giderek aşağı çöker, küçük sayılar giderek yukarı çıkar. Bu, gazlı bir içecekteki kabarcıkların yukarı çıkmasına benzetilerek "bubble sort" adı verilmiştir.

## 9. Kodu Fonksiyonlara Bölmek

İkinci sürümde dizinin girilmesi (`enterArray`) ve yazdırılması (`printArray`) ayrı fonksiyonlara alındı (ekrandan, 01:30:00):

```c
int arr[ARR_SIZE];

void enterArray( ) {
    int i;
    for( i=0; i<ARR_SIZE; i++ ) {
        printf("Enter integer #%d: ", i+1);
        scanf("%d",&arr[i]);
    }
}
void printArray( ) {
    int i;
    for( i=0; i<ARR_SIZE; i++ )
        printf("%5d", arr[i]);
}
```

`main` şöyle oldu (ekrandan, 01:25:00):

```c
int main(int argc, char *argv[])
{
    int i, j, tmp;
    int count = 0;
    enterArray();
    printf("\nThe unsorted array is: ");
    printArray();
    for( i=0; i<ARR_SIZE-1; i++ ) {
        for( j=i+1; j<ARR_SIZE; j++ ) {
            count++;
            if( arr[i] > arr[j] ) {
                tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
                //Verbose code to show the bubbling
                printf("\nThe array has become : "); printArray();
            }
        }
    }
    printf("\nThe sorted array is  : "); printArray();
    printf("\n%d ops",count); system("pause"); return 0;
}
```

### 9.1 Neden global dizi

Dizi girme başlı başına odaklı bir alt iştir. Dizinin o anki halini göstermek için de ilk sürümde aynı kod defalarca kopyalanmıştı (duplicate kod); bunu ayrı fonksiyona çıkarmak yararlıdır. Kabarcık sıralaması da ayrı fonksiyon olabilirdi, ama bu sürümde `main` içinde bırakıldı.

Üç fonksiyon da aynı dizi üzerinde çalışır. Dizi `main` içinde tanımlanırsa `enterArray` ve `printArray` ona erişemez; `enterArray` içinde tanımlanırsa diğer ikisi erişemez. En doğrusu, diziyi `main` içinde tanımlayıp fonksiyonlara parametre olarak vermektir. Ama parametre aktarımı ve onun call by value ile call by reference çalışma biçimleri henüz görülmedi. Şimdilik yapılabilecek en iyi şey, ortak diziyi global değişken yapmaktır. Fonksiyonların kendi geçici değişkenleri (`i` gibi) kendi içlerinde, fonksiyon kapsamında tanımlıdır.

### 9.2 Fonksiyonlara bölmenin yararı

`main` artık büyük yazı tipli ekrana bile sığıyordu. Ek olarak bir `count` değişkeni tanımlandı ve en içteki döngüde artırıldı; böylece toplam karşılaştırma sayısı da tutuldu.

Hoca derli toplu kodun yararını şöyle anlattı: `main`'de artık temel işe, yani kabarcık sıralamasının diziyi nasıl değiştirdiğine odaklanılabilir. Bir hata varsa daha kısa bir kod incelenir. Sırasız dizi yanlış yazılıyorsa hatanın `enterArray`'de olduğu bilinir; örneğin `&` unutulmuş ya da biçim yanlış yazılmıştır. Doğru girilip yanlış yazdırılıyorsa hata daha da kısa olan `printArray`'dedir.

> **Hocanın vurgusu:** Problem çözmenin en önemli yollarından biri parçala ve yönet mantığıdır: problemi daha kolay anlaşılır alt parçalara ayırıp öyle incelemek ve çözmek. Kod yazarken de bu taktik kullanılmalıdır.

Hoca 5 3 4 6 8 1 7 2 girdisiyle çalıştırdı. Sıralı dizi 1 2 3 4 5 6 7 8 çıktı. 28 karşılaştırma yapıldı; "The array has become" satırları sayılınca 14 takas bulundu. Slayttaki 6 5 3 1 8 7 2 4 girdisiyle çalıştırınca da 28 karşılaştırma ve 16 takas çıktı. İki sonuç da gcc ile doğrulandı.

## 10. Seçmeli Sıralama ve Karşılaştırma Sayısı

### 10.1 Algoritma

Seçmeli sıralamada (selection sort) dizinin en küçük elemanı bulunur. Bunun için baştan başlayarak bütün elemanlar dolaşılır. Slayttaki örnekte en küçük eleman 1'dir ve 3 indisli gözdedir; ilk gözde 6 vardır. 1'in ilk göze gelmesi için en küçük elemanın bulunduğu göz ile ilk gözün değerleri takas edilir. Sonra ikinci en küçük eleman bulunup ikinci göze yerleştirilir. Bu kez aramaya ilk gözden başlanmaz, yoksa hep aynı en küçük eleman bulunur; arama ikinci gözden başlar. Böyle sürekli "sıradaki en küçük elemanı bul ve ilgili göze yerleştir" diye ilerlenir.

Hoca iki algoritmayı şöyle karşılaştırdı: kabarcık sıralamasında küçük sayılar adım adım yukarı çıkarak yerlerini bulur. Seçmeli sıralamada ise her adımda sıradaki eleman doğrudan kendi yerini bulur.

### 10.2 Kod

`enterArray` ve `printArray` aynı kaldı; dizi yine globaldi. Yeni fonksiyon (ekrandan, 01:30:00 ve 01:35:00):

```c
int findMinIndex( int from ) {
    int i, minIndex;
    minIndex = from;
    for( i=from+1; i<ARR_SIZE; i++ ) {
        if( arr[i] < arr[minIndex] )
            minIndex = i;
    }
    return minIndex;
}

int main(int argc, char *argv[])
{
    int i, j, tmp;
    enterArray();
    printf("\nThe unsorted array is: ");
    printArray();
    for( i=0; i<ARR_SIZE-1; i++ ) {
        j = findMinIndex(i);
        if( arr[i] > arr[j] ) {
            tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
            //Verbose code to show the bubbling
            printf("\nThe array has become : "); printArray();
        }
    }
    /* ... */
}
```

<!-- BELİRSİZ: main'in son satırları karede görünmedi; sıralı dizinin yazdırılması altyazıdan biliniyor. -->

`main`'in `/* ... */` ile gösterilen son kısmı karede görünmedi; altyazıya göre burada sıralı dizi yazdırılır.

Hoca 5 3 7 8 1 6 2 4 girdisiyle çalıştırdı; sıralı dizi 1 2 3 4 5 6 7 8 çıktı.

### 10.3 Karşılaştırmaları saymak

`main`'de tek döngü varmış gibi görünür. Ama döngü `findMinIndex`'i çağırır ve onun içinde de bir döngü vardır; yani yine iç içe iki döngü çalışır. Sayaç en içteki döngüde, yani `findMinIndex` içinde artırılmalıdır. Hoca önce statik yerel değişkeni düşündü, ama sayıyı yalnız sonda ve bir kez, `main` içinde yazdırmak istediği için global değişken kullanmak zorunda kaldı. `int count = 0;` global tanımlandı, `findMinIndex`'teki `for`'un hemen içinde `count++` yazıldı ve `main`'in sonunda `printf` ile yazdırıldı.

Slayttaki girdiyle (6 5 3 1 8 7 2 4) çalıştırınca 28 işlem çıktı. Slaytta bu girdi için şu iz verilmişti (ekrandan, 01:40:00):

```text
The unsorted array is:   6  5  3  1  8  7  2  4
The array has become :   1  5  3  6  8  7  2  4
The array has become :   1  2  3  6  8  7  5  4
The array has become :   1  2  3  4  8  7  5  6
The array has become :   1  2  3  4  5  7  8  6
The array has become :   1  2  3  4  5  6  8  7
The array has become :   1  2  3  4  5  6  7  8
The sorted array is  :   1  2  3  4  5  6  7  8
```

Kod gcc ile derlenip bu girdiyle çalıştırıldı; ara durumlar slayttakiyle aynı çıktı, 28 karşılaştırma ve 6 takas sayıldı.

Slayttaki karşılaştırma maddeleri: bu girdide 16 takasa karşı 6 takas, 28'e karşı 28 karşılaştırma, ikisi de $O(n^2)$.

## 11. Karmaşıklığa İlk Bakış

Hoca ayrıntısının veri yapıları ve algoritmalar dersinde görüleceğini söyleyerek kısa bir algoritma analizi yaptı.

Seçmeli sıralamanın daha az takas yapma avantajı vardır, ama bu çok büyük bir kazanç değildir. En önemli ölçüt kaç kez döngü adımı (iterasyon) yapıldığıdır ve iki algoritma da eşit sayıda iterasyon yapar. Farklı bir girdi sırası verilseydi de karşılaştırma sayısı yine 28 olurdu; yalnız takas sayısı değişirdi.

Neden böyle? İç içe iki döngü vardır. Dış döngü yaklaşık $n$ kez döner. İç döngü sonraki adımlarda biraz azalsa da her seferinde eleman sayısıyla orantılı döner. Toplam iterasyon $n^2$ ile orantılıdır: $a \cdot n^2$, burada $a$ birden küçük bir sayıdır. 8 elemanda $8 \times 8 = 64$ değil, 28 karşılaştırma yapılmıştır. Eleman sayısı arttıkça yapılan işlem karesiyle artar. Bu yüzden bu algoritmalar çok verimli değildir; karmaşıklıkları $O(n^2)$ diye ifade edilir. Daha akıllıca algoritmaların karmaşıklığı $O(n \log n)$'dir.

> **Ders sonrası not:** Hoca katsayının "2/3 gibi" olduğunu, 9 elemanda yaklaşık "81'in 2/3'ü" kadar işlem yapılacağını söyledi. Doğrusu: karşılaştırma sayısı $n(n-1)/2$'dir. 8 eleman için $8 \cdot 7 / 2 = 28$ (64'ün yaklaşık 0,44'ü), 9 eleman için $9 \cdot 8 / 2 = 36$'dır. Büyük $n$ için oran $1/2$'ye yaklaşır.

Slayttaki diğer iki soru da derste cevaplandı (ekrandan, 01:40:00): global değişkenlerden fonksiyon parametreleriyle kaçınılabilir; keyfi boyutlu bir dizi de dinamik bellek yönetimi ve işaretçilerle sıralanabilir. İkisi de ilerleyen derslerin konusudur.

## 12. Yerel Değişkenleri Global Yapmanın Sonucu

Hoca diziyi global yapmak zorunda kalmıştı. Peki fonksiyonların kendi yerel değişkenleri de global yapılsaydı ne olurdu?

`enterArray`, `printArray`, `findMinIndex` ve `main`'in her birinde bir `i` vardır. Normalde her fonksiyondaki `i` ayrı bir değişkendir, çünkü fonksiyon içinde tanımlı değişken ağır basar. Hepsi tek bir global değişken olursa her fonksiyon diğerinin son değerini unutturup üstüne yazar ve program doğru çalışmaz. Bunu göstermek için değişkenleri yalnız globale taşımak yetmez; geçen hafta görülen kapsam ve örtme (override) kuralları yüzünden fonksiyonların içindeki yerel tanımlar da yorum satırına alınmalıdır.

Hoca bunu seçmeli sıralamada yaptı ve 6 3 5 4 1 2 8 7 girdisiyle çalıştırdı: dizi sıralanmadı bile. Kabarcık sıralaması sürümünde `i` ve `j`'yi global yapıp 6 3 4 1 8 2 7 5 girdisiyle denedi; o da doğru sıralamadı.

> **Hocanın vurgusu:** Global değişken kullanımından mümkün olduğunca kaçınılmalıdır; fonksiyonlar birbirinin ayağına basar. Diziyi global tutmak bu örnekte sorun çıkarmadı, çünkü fonksiyonlar dizi üzerinde sırayla çalışıyordu (yine de yapmamak daha iyi olurdu). Ama diğer yerel değişkenleri global yapmak kodun yanlış çalışmasına yol açtı.

## 13. C'de Karakter Katarları (String)

### 13.1 Tanım

Hoca string işlemlerine geçti. Bunlar da aslında dizi işlemleridir, çünkü C'de ayrı bir string türü yoktur; string karakter dizisi olarak ele alınır. Slayt (ekrandan, 02:00:00):

- Bir string, null karakterle biten bir karakter dizisidir.
  - Null karakter, sayısal değeri 0 olan karakterdir.
  - C'de `'\0'` kaçış dizisiyle gösterilir.
- String sabiti, çift tırnak içine alınmış herhangi bir karakter dizisidir.
  - Türü `char` dizisidir ve string'deki her karakter bir bayt yer kaplar.

```c
char str[] = "some text";
char str[10] = "yes";
char str[3] = "four";   // kırmızı
char str[4] = "four";   // kırmızı
char *ptr = "more text" ;
```

String'in son karakteri null karakter olmak zorundadır. String null ile bitirilmezse string fonksiyonlarında sorun çıkar ve string'in nerede bittiği anlaşılamaz.

### 13.2 Sabit kapasite ve null karakter

Dizi kullanıldığı için genişlik sabittir. Bu sabit genişlik, çalışılacak string'lerin alabileceği en büyük kapasite olur. Hoca bir isim alanı örneği verdi: isimler ortalama 6 harf olsa da iki adlı, iki soyadlı uzun isimler olabilir. Hangi ülke için kod yazıldığına göre isimlerin en büyük uzunluğu belirlenir; örneğin 64 kapasiteli bir karakter dizisi kullanılır. 6 harflik bir isim girildiğinde dizinin geri kalanı rastgele baytlardır ve saçma karakterler olarak ortaya çıkabilir. Bunların işlenmemesi için ismin son karakterinden sonra null karakter konur: string null ile sonlandırılır (null terminated).

`char str[] = "some text";` için boşluk dahil 9 harf vardır. ANSI C tırnaklı yazıma izin verir ve sonuna null karakteri de koyar; bellekte 10 elemanlık bir karakter dizisi ayrılır. Aynı dizi küme parantezi içinde her harf tek tırnakla ve virgülle ayrılarak da yazılabilirdi; tırnaklı yazım bunun kısa yoludur. `char str[10] = "yes";` 10 karakterlik dizi ayırır ve ilk üç harfe `y`, `e`, `s` yazar.

`char str[3] = "four";` yapılamaz: tanımlanan yer metne yetmez. `char str[4] = "four";` de doğru değildir, çünkü null karakterine yer kalmaz. Hoca, tanımdan sonra bir string atanmak isteniyorsa elle `str[0] = ...; str[1] = ...;` diye harf harf atamak ya da `string.h` kitaplığındaki fonksiyonları kullanmak gerektiğini söyledi. Bu derste mümkün olduğunca `string.h` fonksiyonları kullanılmadan, dizilere işaretçi üzerinden erişilerek string işlemleri yapılacaktır.

> **Ek bilgi (derste anlatılmadı):** `char str[10] = "yes";` tanımında, ilk değer listesi kısa olan diğer dizilerde olduğu gibi kalan gözler sıfırla, yani `'\0'` ile doldurulur. Hocanın "kalan bitler neyse o" demesi tanımdan sonra ayrı ayrı atanan dizi için geçerlidir. `char str[4] = "four";` C'de derlenir ama null karakteri eklenmez; C++'ta ise hatadır.

### 13.3 String sabiti

Tırnak içinde yazılan metin bir string sabitidir. Bellekte bir `char` dizisi ayrılır, ama bu dizinin elemanları değişmez; geçen hafta görülen `const` sıfatı gibi. Bu yüzden `char *ptr = "more text";` yazılabilir: işaretçi bu dizinin ilk elemanını, yani `m` harfinin bulunduğu adresi gösterir. Ama `m` harfi değiştirilemez; "more text" "nore text" yapılamaz.

## 14. String Atamaları: Neler Yapılır, Neler Yapılamaz

### 14.1 Slayt

Hoca şu slaytı anlattı (ekrandan, 02:15:00):

```c
main () {
    char array[10];
    char *ptr1="10 spaces";   // not uniformly supported between different C standards
    char *ptr2;
    array = "not OK";         // can NOT assign to an address! Does not compile
    array[5] = 'A';           // Buggy(1) because: Array is not populated yet. So, ...
    array[0] = 'O';           // ... Always begin from 0 and
    array[1] = 'K';
    array[2] = '\0';          // use null-terminated strings where necessary
    ptr1[8] = 'r';            // creates a segment violation(1). Buggy. See next slide.
    *ptr2 = "not OK";         // Type mismatch warning. Does not compile
    ptr2="OK";                // not uniformly supported and would be buggy(1)
}
//see StrAsnP.prj & strAsgn.c
//for printouts.
```

Dipnot (1): DevCPP4'te bağlayıcı ilk denemede uyarı verir, ikinci denemede derler; ayrıntı sonraki slayttadır.

### 14.2 Açıklama

- `char *ptr1 = "10 spaces";`: işaretçi sabit bir string'in ilk elemanını gösterir. Hoca farklı C standartlarında bunun farklı ele alınabildiğini, kullandıkları IDE'nin derleyicisinin (büyük olasılıkla MinGW) bunu sabit olarak ele alıp izin verdiğini söyledi.
- `array = "not OK";`: dizi adına sonradan string atanamaz, derleme hatasıdır. Bu ancak tanım satırında yapılabilirdi.
- `array[5] = 'A';`: derleme hatası vermez ama mantıksal olarak hatalıdır (buggy). Dizinin baştaki elemanlarına hiç değer atanmadan 6. elemana (5 indisli) `A` yazılmıştır; öncesinde rastgele baytlar vardır ve ortaya anlamlı bir string çıkmaz.
- Doğrusu dizinin 0 indisinden başlayıp içeriği doldurmak ve sonuna null karakteri koymaktır: `array[0] = 'O'; array[1] = 'K'; array[2] = '\0';` ile string "OK" olur.

> **Hocanın vurgusu:** Null karakteri çoğu yerde gereklidir. Gerekli olmadığı birkaç durum vardır, ama fazladan null karakteri göz çıkarmaz. En sona null karakterini koyun; koymak bir şey kaybettirmez, koymamak birçok durumda kaybettirir.

- `ptr1[8] = 'r';`: `ptr1` sabit "10 spaces" string'ini gösterir. 8 indisli eleman son `s` harfidir; "spaces" "spacer" yapılamaz, çünkü sabit değiştirilemez. İşaretçiyle o harfe ulaşılabilir, okunabilir, yazdırılabilir ama değiştirilemez. Dev-C++ ilk anda derlemeyip uyarı verir; ısrar edilirse derler ve çalışma anında segment ihlali (segment violation) hatası çıkar.
- `*ptr2 = "not OK";`: `*ptr2` bir baytlık bir alanı gösterir; bir baytlık alana altı karakterlik bir şey sığmaz. Tür uyumsuzluğu hatası verir. Baştaki `*` kaldırılırsa sorun kalmaz.
- `ptr2 = "OK";`: işaretçi bir sabit string'i gösterir hâle gelir; `char *ptr1 = "10 spaces";` ile aynı kapıya çıkar.

### 14.3 İşaretçiyi dizi gibi indislemek

Hoca `ptr1[8]` yazımını görünce önceki derslerde söylemeyi unuttuğu bir noktayı gösterdi. Sıralama kodunda `int` türünden bir işaretçi tanımladı, `p = arr;` ile diziyi göstermesini sağladı ve elemanları "1. eleman ..., 2. eleman ..." diye yazdırdı. İndis 0'dan başladığı için ekrana `i+1` yazdırdı. Önce değer için `*(p+i)` kullandı, sonra bunu `p[i]` olarak değiştirdi; iki durumda da aynı doğru sonucu aldı.

<!-- BELİRSİZ: Bu denemenin tam kodu karelerde görülmedi; yazım altyazıdan anlatıldı. -->

İşaretçinin adından sonra köşeli parantez içinde bir indis verilirse bu `*(ptr + indis)` olarak yorumlanır ve normalde bunun ters bir yanı yoktur. Ama `ptr1[8] = 'r';` yine yazılamaz, çünkü `ptr1`'in gösterdiği yer sabittir; sorun yazım biçiminde değil, sabiti değiştirmeye çalışmaktadır.

### 14.4 Kodda deneme

Hoca string'leri IDE'de denedi:

- `char str[10] = "yes";` tanımlanıp `printf("%s\n", str);` ile yazdırıldı; sorun olmadı. Sona elle null karakter konmadığı hâlde 3 indisli eleman null karakterdir. `printf` null karakteri görünce durur, daha ileri gitmez.
- `str[6]` karakter olarak (`%c`) yazdırıldı. Derleme hatası olmadı; çalışınca gösterilemeyen rastgele bir değer çıktı, yalnız boş satır geçildi. Hoca dizinin dışına, örneğin 16. indise de izin verildiğini, orada bellekte ne varsa onun yazıldığını söyledi ve bunun güvensiz olduğunu belirtti. Denemede ekrana tesadüfen bir `P` harfi çıktı.
- Tanımdan sonra `str = "yes";` gibi bir atama derleme hatası verdi. Değişkeni yeniden tanımlamak da hata verdi.
- Bir `char *` işaretçiye sonradan string sabiti atanınca IDE "integer'dan pointer'a cast etmeden atama" benzeri bir uyarı verdi.

Ardından slayttaki kod denendi (ekrandan, 02:30:00):

```c
#include <stdio.h>

int main(int argc, char *argv[])
{
    char array[10];
    char *ptr1="10 spaces";
    char *ptr2;
    //array = "not OK";
    array[5] = 'A';
    array[0] = 'O';
    array[1] = 'K';
    array[2] = '\0';
    //ptr1[8] = 'r';
    //*ptr2 = "not OK";
    ptr2="OK";
    printf("%s\n",ptr1);
    printf("%s\n",ptr2);
    system("pause"); return 0;
}
```

Çıktı:

```text
10 spaces
OK
```

`ptr1[8] = 'r';` satırı açıkken program sonraki çıktıları da "yutuyordu" (string'ler ekrana yazılmadan kayboluyordu). Hoca önce `ptr2` satırından şüphelendi, sonra sorunun sabite yeni değer atamaya çalışan `ptr1[8]` satırından kaynaklandığını buldu. O satır yorum satırına alınınca iki string de düzgün yazıldı.

Son olarak null karakterin etkisi gösterildi: `array` `%s` ile yazdırıldığında yalnız `OK` çıktı; 5 indisli göze yazılan `A` bellekte vardır ama ekranda görünmez. `array[5]` `%c` ile ayrıca yazdırılınca `A` göründü. Kod gcc ile derlenip çalıştırıldı, sonuç aynıdır (gcc `system` için `stdlib.h` eklenmesini ister).

> **Hocanın vurgusu:** `printf` ile string yazdırırken işaretçinin kendisi verilir: `printf("%s", ptr)`. Başına `*` koymak (tek karakter olur) ya da `&` koymak (işaretçinin kendi adresi olur) doğru değildir.

Kısa bir örnek de bunu gösterdi (ekrandan, 02:25:00):

```c
#include <stdio.h>

int main(int argc, char *argv[])
{
    char *ptr = "more text";
    printf("%s\n",ptr);

    system("pause"); return 0;
}
```

## 15. Değiştirilebilir String: malloc ve strcpy

Hoca, C++'ta string sınıfı olduğunu ama nesneye yönelik programlamanın sonraki dönemde Java üzerinden görüleceğini, bu yüzden şimdilik kullanılmayacağını söyledi. C'de iki yol kalır: normal dizileri kısıtlamalarıyla kullanmak ya da biraz daha uğraşmak.

`strcpy` fonksiyonuyla bir string işaretçisinin gösterdiği yere istenen metin kopyalanabilir. Ama önce o işaretçiye bellekte yer ayırmak gerekir: yalnız işaretçiyi tutacak yer değil, string'in bütün harflerini alacak kadar bir alan. Bellek ayırma `malloc` fonksiyonuyla yapılır. Hoca dinamik bellek yönetimine yaklaşıldığını, bunun ilk adımının işaretçi işlemlerini bilmek, ikincisinin `malloc`, `calloc` gibi fonksiyonlar olduğunu söyledi.

Slayt (ekrandan, 02:35:00):

```c
#include <stdio.h>
int main(int argc, char *argv[]) {
    char *ptr1= (char*) malloc(10);
    strcpy(ptr1, "10 spaces");
    ptr1[8] = 'r';
    printf("ptr1 :%s\n",ptr1);
    system("pause"); return 0;
}
```

- Bellek doğru biçimde ayrılıp ilk değer `strcpy` ile verilince sabit olmayan bir string elde edilir.
- `strcpy` ve diğer bazı fonksiyonlar yakında tanıtılacaktır.

`main`'in ilk satırında `char *` türünden `ptr1` tanımlanır ve `malloc` ile 10 baytlık alan ayrılır. `malloc` her türden işaretçiye atanabilsin diye `void *` döndürür; bunu işaretçinin türü olan `char *`'a dönüştürmek (cast) gerekir. Sonra "10 spaces" metni bu alana kopyalanır. Metin bir sabit olsa da kopyalandığı alan `malloc` ile ayrıldığı için sabit değildir. Bu yüzden `ptr1[8] = 'r';` artık geçerlidir ve ekrana `10 spacer` yazılır. Hoca bunu çalıştırıp gösterdi.

Kod gcc ile derlenip çalıştırıldı; çıktı `ptr1 :10 spacer`'dır. "10 spaces" 9 karakter ve null karakter, toplam 10 bayttır; ayrılan alana tam sığar.

> **Ders sonrası not:** Hoca `strcpy`'nin `stdio.h` kütüphanesinde olduğunu söyledi. Doğrusu: `strcpy` `string.h`'te, `malloc` ve `system` `stdlib.h`'te bildirilir. Slayttaki kod yalnız `stdio.h` içerdiği için modern derleyiciler uyarı verir; gcc ile denerken `#include <stdlib.h>` ve `#include <string.h>` eklendi. Ayrılan bellek işi bitince `free(ptr1);` ile geri verilmelidir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): Aşağıdaki program çalışınca ne olur?

```c
short i,j;
short *p;
i = 123;
j = 321;
p = &i;
j = *p;
printf("i:%d j:%d\n", i, j);
i += 2; j += 3; printf("i:%d j:%d\n", i, j);
```

> **Çözüm (derste verildi):** `p = &i;` ile `p` `i`'nin adresini tutar, `j = *p;` ile `j` 123 olur. İlk satır `i:123 j:123`'tür. `i` ve `j` ayrı değişkenler olduğu için sonra `i` 125, `j` 126 olur: `i:125 j:126`. gcc ile doğrulandı.

**Soru 2** (ekrandan, 00:25:00): `float ar[5], *p;` tanımından sonra hangi komutlar geçerlidir? `p = ar;`, `ar = p;`, `&p = ar;`, `ar++;`, `ar[1] = *(p+3);`, `p++;`

> **Çözüm (derste verildi):** Geçerli: `p = ar;`, `ar[1] = *(p+3);`, `p++;`. Geçersiz: `ar = p;` (dizi adına atama yapılamaz), `&p = ar;` (işaretçinin kendi adresine dizi atanamaz), `ar++;` (dizinin başlangıç adresi değiştirilemez).

**Soru 3** (derste sözlü, 00:39:13): `ar++` neden geçersiz? İlk elemanı bir artırmak anlamına gelemez mi?

> **Çözüm (derste verildi):** Dizinin türü ve eleman sayısı tanımdan sonra sabittir; `ar++` dizi adını değiştirmeye çalışır ve anlamsızdır. İlk eleman artırılmak isteniyorsa `ar[0]++` yazılır.

**Soru 4** (ekrandan, 01:40:00): 8 elemanlı bir dizi için kabarcık ve seçmeli sıralamanın yaptığı karşılaştırma sayısı nasıl sayılır? (Slaytta "HW: How can you count?")

> **Çözüm (derste verildi):** En içteki döngünün içine bir sayaç (`count++`) konur. Kabarcık sıralamasında sayaç `main`'deki iç döngüdedir. Seçmeli sıralamada en içteki döngü `findMinIndex` içinde olduğu için sayaç global tanımlanıp orada artırılır ve `main`'in sonunda yazdırılır. İki algoritmada da sonuç 28'dir ($8 \cdot 7/2$).

**Soru 5** (ekrandan, 01:40:00): Global değişkenlerden kaçınabilir miyiz? Keyfi boyutlu bir diziyi sıralayabilir miyiz?

> **Çözüm (derste verildi):** Evet; global değişkenlerden fonksiyon parametreleriyle kaçınılır. Keyfi boyutlu dizi de dinamik bellek yönetimi ve işaretçilerle sıralanır. İkisi de sonraki derslerin konusudur.

**Soru 6** (ekrandan, 02:00:00): `char str[3] = "four";` ve `char str[4] = "four";` tanımları neden yanlıştır?

> **Çözüm (derste kısmen verildi):** "four" 4 karakterdir ve sonuna null karakter gerekir; toplam 5 bayt lazımdır. `str[3]` metne bile yetmez. `str[4]`'te null karakterine yer kalmaz, dizi null ile sonlanmaz.

**Soru 7** (ekrandan, 02:15:00): String atama slaytındaki komutlardan hangileri derlenmez, hangileri mantık ya da çalışma anı hatası verir?

> **Çözüm (derste verildi):** Derlenmez: `array = "not OK";` (dizi adına atama), `*ptr2 = "not OK";` (tür uyumsuzluğu). Mantık hatası: `array[5] = 'A';` (dizi baştan doldurulmadan ortaya eleman yazmak). Çalışma anı hatası: `ptr1[8] = 'r';` (string sabitini değiştirmek, segment ihlali). Çalışan: `array[0] = 'O'; array[1] = 'K'; array[2] = '\0';` ve `ptr2 = "OK";`.

## Dersin Toparlaması

Bu derste işaretçinin bir bellek adresi tuttuğu, `&` ile adres alındığı ve `*` ile o adresteki değere ulaşıldığı görüldü. Dizi adının ilk elemanın adresi gibi yorumlandığı, `*(p+k)`, `ar[k]` ve `p[k]` yazımlarının aynı elemanı gösterdiği, işaretçi aritmetiğinde bayt hesabını derleyicinin yaptığı öğrenildi. Dizi adına atama yapılamayacağı ve dizi adının artırılamayacağı hem slaytta hem derleyicide gösterildi. Sıralama örneklerinde kodu odaklı fonksiyonlara bölmenin hata ayıklamayı kolaylaştırdığı, global değişkenlerin ise fonksiyonların birbirini bozmasına yol açtığı görüldü. Kabarcık ve seçmeli sıralamanın ikisinin de $O(n^2)$ olduğu belirtildi.

Son bölümde C'de string'in null karakterle biten bir `char` dizisi olduğu, string sabitlerinin değiştirilemediği ve değiştirilebilir bir string için `malloc` ile yer ayırıp `strcpy` ile kopyalamak gerektiği anlatıldı. Hoca sonraki derste `malloc`, `calloc` gibi fonksiyonlarla dinamik bellek yönetimine ve diğer string fonksiyonlarına geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
