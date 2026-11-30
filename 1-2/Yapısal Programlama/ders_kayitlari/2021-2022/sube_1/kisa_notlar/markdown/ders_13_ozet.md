# Ders 13 Çalışma Özeti

## Genel Konular

- Fonksiyonlara parametre aktarımı: değerle (call by value) ve referansla (call by reference)
  - Değerle aktarımda çağrılan fonksiyonun parametresi bellekte ayrı bir yerde tutulan bir kopyadır. Fonksiyon içinde yapılan değişiklik çağıran fonksiyona yansımaz; fonksiyon bitince bu alan boşaltılır.
  - Değişikliğin kalıcı olması isteniyorsa değişkenin adresi verilir, fonksiyon imzasında parametre işaretçi (`int *a`) olarak tanımlanır ve işlem `*a` üzerinden yapılır.
  - `scanf` bu yüzden değişkenin adresini ister: okuduğu değeri o adrese yazar.
  - İşaretçi parametrede `*` unutulursa (`a += b`) değer değil adres değişir; işaretçi `b * sizeof(int)` bayt ileri kayar.
  - Derste anlatılan örnek: `increaseRegular` ve `increasePointer` fonksiyonları `a = 3`, `b = 5` ile çağrıldı. İki fonksiyonun içinde de değer 8 oldu; `main`'e dönünce değerle aktarılan sürümde değer 3 kaldı, işaretçili sürümde 8 oldu. <!-- BELİRSİZ: bu örneğin kodu ekranda görülmedi; değişken adları altyazıdan alındı. -->
- Fonksiyon bildirimi (prototip / allusion), tanımı ve çağrısı
  - Bir fonksiyon, çağrıldığı yerden önce tanımlanmalı ya da imzası (prototipi) daha yukarıda verilmelidir.
  - Prototipte parametre adları yazılmayabilir, türleri yeterlidir. Slayttaki örnekler (ekrandan, 00:15:00): `void simpleFunction1( void );`, `extern float simpleFunction2();`, `int factorial( int );`, `void sortArray(int *, int);`, `float *mergeSort(float *, int, float *, int, int *);`
  - `mergeSort` örneğinde son parametre `int *`'dır: birleşen dizinin eleman sayısı (ör. tekrarlı elemanlar atılırsa) ancak fonksiyon içinde bilinir ve çağırana bu işaretçi üzerinden kalıcı olarak bildirilir.
  - Fonksiyon çağrısı sözdizimi (ekrandan, 00:20:00): fonksiyon adı, `(`, virgülle ayrılmış sıfır ya da daha çok argüman, `)`.
- Faktöriyel ve `int` taşması
  - 4 baytlık `int` en çok yaklaşık 2,1 milyar tutabilir; faktöriyel çok hızlı büyür.
  - Derste 0'dan 29'a kadar faktöriyeller yazdırıldı (ekrandan, 00:25:00). 12! = 479001600 doğrudur, 13! taşar (doğrusu 6227020800). Bu yüzden fonksiyona `if(n>12) return -1;` sınırı kondu.
- `swap` örneği ile değer/referans aktarımı
  - `swapV1(int a, int b)`: Before 5 7, During 7 5, After 5 7. Değişiklik kalıcı olmadı.
  - `swapV2(int *a, int *b)` ve çağrı `swapV2(&x,&y)`: After 7 5. Değişiklik kalıcı oldu (ekrandan, 00:35:00).
  - Dizi aktarıldığında (`swapV3(int b[MAX])`, `swapV4(int *b)`, `swapV5` işaretçi aritmetiği ile) değer kopyalanmaz, adres aktarılır; dizide yapılan değişiklik `main`'e yansır (Before 1 3, After 3 1).
- Fonksiyona dizi aktarmanın yolları (ekrandan, 00:55:00)
  - C dizilerde sınır denetimi yapmaz; 30 elemanlı tanımlanmış bir parametrenin 51. elemanına erişmek derleme hatası vermez.
  - Gerçek boyutla (`void printArray(int ar[5])`): kullanışsız; farklı boyutlar için kaynak kodu değiştirmek gerekir.
  - Dizi ve boyut parametresiyle (`void printArray(int ar[], int size)`): daha kullanışlı.
  - İşaretçi ve boyutla (`void myFunction(int *ar, int size)`): en esnek yol; dizi, işaretçi ya da `malloc` ile ayrılmış alan verilebilir. Hocanın önerisi budur.
- Dizi boyutunu bulan makro ve sınırı (ekrandan, 01:00:00)
  - `#define SIZE_OF_ARRAY(x) (sizeof(x) / sizeof((x)[0]))`: dizinin toplam bayt sayısı bir elemanın bayt sayısına bölünür.
  - `main` içinde doğru çalışır (5 elemanlı dizi için 5). Fonksiyona aktarılan dizi işaretçi gibi ele alındığı için fonksiyon içinde işaretçinin boyutunu ölçer; derste `swapV3` içinde sonuç 1 çıktı.
  - Boyut her zaman çağıran fonksiyonda hesaplanıp ayrı parametre olarak verilmelidir; çoğu zaman eleman sayısı zaten kullanıcıdan alınmıştır.
- Fonksiyondan dizi döndürmek
  - Dizi döndürülmez, işaretçi döndürülür. Fonksiyon içindeki yerel dizinin ömrü fonksiyonla biter, bu yüzden adresi döndürülemez.
  - Alan fonksiyon içinde `malloc`/`calloc`/`realloc` ile ayrılır ve başlangıç adresi döndürülür; `free` çağıran fonksiyonda yapılabilir.
- `concatArraysV1`: iki diziyi birleştirip yeni alan döndürme (ekrandan, 01:10:00)
  - `(size1+size2)*sizeof(int)` kadar yer ayrılır; ilk döngü birinci diziyi, başlangıç kısmı boş bırakılan ikinci döngü ikinci diziyi `merged[i] = arr2[i-size1]` ile kopyalar.
  - `{1,5,7,19}` ve `{2,6,8,11,28}` için sonuç `1 5 7 19 2 6 8 11 28`; ters sırada çağrılınca `2 6 8 11 28 1 5 7 19`.
  - Aynı işaretçiye ikinci kez `concatArraysV1` sonucu atanmadan önce ilk alan `free` edilmezse sahipsiz (öksüz) bellek kalır.
- `concatArraysV2`: alanı çağıran fonksiyon ayırır (ekrandan, 01:30:00)
  - Birleşim son parametre olarak verilen `arr3[]` dizisine yazılır, fonksiyon bir şey döndürmez.
  - Karşılaştırma: birleştirme sık ve farklı kombinasyonlarda yapılıyorsa fonksiyonu hafif (V2) tutmak, seyrekse bütün sorumluluğu fonksiyona vermek (V1) daha uygundur.
- `main` fonksiyonunun argümanları: `argc` ve `argv`
  - `argc` argüman sayısını, `argv` her biri bir katar olan argümanları tutar; `argv[0]` çalıştırılabilir dosyanın adıdır.
  - Örnek (ekrandan, 01:40:00): `while(--argc > 0) printf("%s\n", *++argv);` komut satırından verilen parametreleri sırayla yazar.
  - `strcmp(*argv,"verbose") == 0` ile "verbose" parametresi tanındı (ekrandan, 01:45:00). `strcmp` büyük/küçük harfe duyarlıdır; "Verbose" tanınmadı.
  - GNU C'deki `getopt(int argc, char *const argv[], const char *optstring)` argümanları daha sistematik işler (ekrandan, 01:50:00). Hoca bunu yalnız bilgi olarak verdi.
- Sıralı iki diziyi sıralı biçimde birleştirme (`mergeSortedArrays`)
  - Üç indis kullanılır: `i1` birinci diziyi, `i2` ikinci diziyi, `i3` sonuç dizisini ilerletir; her adımda küçük olan eleman alınır ve onun indisi artırılır.
  - Kod derste bitirilemedi; çıktı hatalı kaldı (ayrıntı Detaylı Açıklamalar'da).

## Hocanın Özellikle Vurguladığı Kısımlar

- Kalıcı değişiklik için adres ve işaretçi
  - Parametrenin değeri çağıran fonksiyonda da değişsin isteniyorsa adresi verilir ve fonksiyon içinde `*` ile işlem yapılır. Hoca bunun önemli olduğunu söyleyip birkaç kez tekrarladı.
- Dizi aktarımı aslında adres aktarımıdır
  - Dizi parametresi olan fonksiyonda yapılan değişiklik çağırana yansır. Bunun unutulmaması gerektiğini vurguladı.
- Dizinin eleman sayısını ayrı parametre olarak verin
  - `sizeof` hilesi fonksiyon içinde işe yaramaz; boyut `main`'de hesaplanıp aktarılmalıdır.
- Fonksiyondan yerel dizi döndürmeyin
  - Döndürülecek alan dinamik olarak ayrılmalı, işi biten alan `free` edilmelidir.
- İkinci `for`'un başlangıç kısmının boş bırakılması
  - `i` sıfırlanmadan kaldığı yerden devam eder; böylece ikinci dizinin elemanları hiçbir eleman atlanmadan yerleşir.

## Kısa Tekrar Notları

- Değerle aktarım: kopya, değişiklik kalıcı değil. Referansla aktarım: adres + `*`, değişiklik kalıcı.
- `scanf("%d", &x)`: adres verilir, çünkü fonksiyon değeri o adrese yazar.
- Prototipte parametre adları yazılmayabilir: `int factorial( int );`
- 32 bitlik `int` ile doğru hesaplanan en büyük faktöriyel 12!'dir.
- Dizi parametresi işaretçi gibi davranır: `int b[MAX]`, `int b[]` ve `int *b` aynı sonucu verir.
- `SIZE_OF_ARRAY(x)` yalnız dizinin tanımlandığı yerde doğru sonuç verir.
- En esnek dizi parametresi: `int *ar, int size`.
- Fonksiyondan dizi değil, `malloc` ile ayrılmış alanın adresi döndürülür.
- `argv[0]` programın adıdır; `argc` program adını da sayar.
- `strcmp` eşitlikte 0 döndürür ve büyük/küçük harfe duyarlıdır.

## Detaylı Açıklamalar

- Değerle ve referansla aktarımın bellekteki karşılığı
  - Değerle aktarımda `main`'deki `a` ile çağrılan fonksiyondaki `aa` bellekte farklı adreslerdedir. Başlangıçta değerleri aynıdır, sonra yalnız fonksiyondaki kopya değişir. Fonksiyon bitince onun için ayrılan alan boş olarak işaretlenir. Referansla aktarımda ise fonksiyonun işaretçi parametresi çağıran fonksiyondaki değişkenin adresini tutar; `*a` üzerinden yapılan her değişiklik doğrudan o değişkene yapılır.
  - Hoca fonksiyon çağrılarında çağıranın durum bilgisinin bir yığın içinde saklandığını, çağrılan fonksiyon için yeni alan açıldığını hatırlattı.
- Faktöriyel denemesi
  - Ekrandaki ilk kod (ekrandan, 00:25:00):

    ```c
    #include <stdio.h>
    #define MAX 30
    int factorial( int );
    int main() {
        int i;
        for(i=0; i<MAX; i++)
            if(
            printf("%d!=%d\n", i,factorial(i) );
        system("pause"); return(0);
    }
    int factorial( int n)  {
        int i,f=1;
        if(n>13) return -1;
        for(i=2;i<=n;i++)
            f = f * i;
        return f;
    }
    ```

  - `main` içindeki `if` o anda yazılmaktaydı. Hoca önce sınırı 13 koydu; bir öğrenci 13!'in yanlış olduğunu (sonu sıfırla bitmesi gerekirken bitmediğini) söyleyince sınır 12 yapıldı ve yalnız `-1` olmayan sonuçlar yazdırıldı. <!-- BELİRSİZ: if satırının son hali ekranda görülmedi; altyazıya göre sonuç bir değişkene alınıp -1 değilse yazdırıldı. -->
  - Kontrol (gcc, 32 bit `int`): 12! = 479001600, taşan 13! = 1932053504, 14! = 1278945280.
- `swap` sürümleri (ekrandan, 00:35:00 ve 01:05:00)

  ```c
  void swapV1( int a, int b ) {
      int tmp = a; a = b; b = tmp;
      printf("During: %d %d\n", a, b );
  }
  void swapV2( int *a, int *b ) {
      int tmp = *a; *a = *b; *b = tmp;
      printf("During: %d %d\n", *a, *b );
  }
  void swapV3( int b[MAX] ) {
      int tmp = b[0]; b[0] = b[1]; b[1] = tmp;
      printf("During: %d %d\n", b[0], b[1] );
      printf("Size of array is %d\n", SIZE_OF_ARRAY(b) );
  }
  void swapV4( int *b ) {
      int tmp = b[0]; b[0] = b[1]; b[1] = tmp;
      printf("During: %d %d\n", b[0], b[1] );
  }
  ```

  - `swapV5` aynı işi `*b` ve `*(b+1)` ile yapar: `int tmp = *b; *b = *(b+1); *(b+1) = tmp;` <!-- BELİRSİZ: swapV5'in gövdesi karede görünmedi, altyazıdan kuruldu. -->
  - `main`'de `int x=5; int y=7;` ve `int arr[] = { 1,3,5,7,9 };` kullanıldı. İlk denemede `int x=5, int y=7;` yazılmıştı; C bu yazımı kabul etmez, iki ayrı bildirim ya da `int x=5, y=7;` yazılmalıdır.
  - Ders sonrası not: `swapV3` içindeki `SIZE_OF_ARRAY(b)` derste 1 verdi, çünkü kullanılan derleyicide işaretçi 4 bayttı (4/4). 64 bit gcc'de işaretçi 8 bayt olduğundan sonuç büyük olasılıkla 2 çıkar (ajan denemesinde 2 çıktı); gcc bu kullanım için `-Wsizeof-array-argument` uyarısı verir.
- `concatArraysV1` (ekrandan, 01:10:00 ve 01:20:00)

  ```c
  int* concatArraysV1( int arr1[], int size1, int arr2[], int size2 ) {
      int *merged = (int*) malloc( (size1+size2)*sizeof(int) );
      int i;
      for( i=0; i<size1; i++ )
          merged[i] = arr1[i];
      for( ; i<size1+size2; i++ )
          merged[i] = arr2[i-size1];
      return merged;
  }
  ```

  - `malloc`'un döndürdüğü `void *`, `int *`'a dönüştürülür. `malloc` için `stdlib.h` eklenmelidir.
  - Fonksiyon içinde `merged` işaretçisi ilerletilirse ya sonunda başa geri çekilmeli ya da başta `int *begin = merged;` ile başlangıç saklanıp o döndürülmelidir.
  - `main`'de `int *ptrM = concatArraysV1(arr1, SIZE_OF_ARRAY(arr1), arr2, SIZE_OF_ARRAY(arr2));` ile çağrıldı; `printArray` elemanları `%5d` ile yazdı. Birleşimin boyutu `SIZE_OF_ARRAY(arr1)+SIZE_OF_ARRAY(arr2)` olarak verildi. İki sonuç ayrı işaretçilerde tutulunca ikisi de `free` edildi; aynı işaretçi yeniden kullanılınca araya bir `free(ptrM)` eklendi.
- `concatArraysV2` (ekrandan, 01:30:00)

  ```c
  void concatArraysV2( int arr1[], int size1, int arr2[],
      int size2, int arr3[] ) {
      int size3 = size1+size2;
      int i;
      for( i=0; i<size1; i++ )
          arr3[i] = arr1[i];
      for( ; i<size1+size2; i++ )
          arr3[i] = arr2[i-size1];
  }
  ```

  - `main` önce `(SIZE_OF_ARRAY(arr1)+SIZE_OF_ARRAY(arr2))*sizeof(int)` kadar alanı `malloc` ile ayırıp `ptrM`'ye atar, sonra bu alanı üçüncü argüman olarak verir. Çıktı yine `1 5 7 19 2 6 8 11 28` oldu.
- Komut satırı argümanları (ekrandan, 01:40:00 ve 01:45:00)

  ```c
  #include <stdio.h>
  #include <string.h>
  int main(int argc, char *argv[])  {
      while(argc > 0 ) {
          if( strcmp(*argv,"verbose") == 0 )
              printf("Verbose mode ON\n");
          else
              printf("%s\n",  *argv);
          argc--; argv++;
      }
      exit(0);
  }
  ```

  - İlk sürüm `while(--argc > 0) printf("%s\n", *++argv);` idi; önce artırıldığı için `argv[0]` (program adı) atlanıyordu. İkinci sürümde artırma döngü sonunda yapıldığı için program adı da yazıldı.
  - Program komut isteminden `parametre1 parametre2 parametre3` gibi argümanlarla çalıştırıldı ve her biri ayrı satıra yazıldı.
  - Ders sonrası not: `exit` için `stdlib.h` eklenmelidir; ekrandaki kodda bu satır yoktu.
  - Bir öğrencinin sorusu üzerine hoca farkı şöyle açıkladı: `scanf` ile veri program akışı içinde alınır; komut satırı argümanlarıyla ise program başlarken alınır. Grafik arayüzlerden önce, örneğin delikli kart döneminde, programa veri vermenin yolu buydu. Günümüzden örnek olarak bir tarayıcının eklentisiz "güvenli kip"te açılması için kısayola parametre eklenmesini verdi.
- `getopt` (ekrandan, 01:50:00)
  - `optstring` her biri tek karakterlik seçenekleri listeler. `:` seçeneğin zorunlu bir ek argüman aldığını gösterir: `"abc:d"` a, b, c, d seçeneklerini kabul eder, c zorunlu bir argüman ister. GNU C'de `::` isteğe bağlı argüman demektir.
  - `optind`, `argv`'de işlenecek sıradaki elemanın indisidir; sistem 1 ile başlatır. Seçenek kalmayınca `getopt()` -1 döndürür.
- `mergeSortedArrays` (ekrandan, 02:20:00 ve 02:25:00)
  - Ekrandaki son durum:

    ```c
    int* mergeSortedArrays( int a1[], int s1, int a2[], int s2 ) {
        int* a3 = (int*) malloc( (s1+s2) * sizeof(int) );
        int i1, i2, i3;
        i1=0; i2=0; i3=0;
        for( ; i3<i1+i2 ; i3++ ) {
            if( a1[i1] < a2[i2] ) {
                ...
    ```

  - Diziler `{ 1, 5, 9, 13, 27 }` ve `{ 6, 10, 12, 28 }` seçildi. Ders sonunda çıktı yanlıştı ve hoca hatayı sonra inceleyeceğini söyledi.
  - Ders sonrası not: büyük olasılıkla döngü koşulu `i3 < s1+s2` olmalıydı; `i1` ve `i2` sıfırla başladığı için `i3 < i1+i2` hiç doğru olmaz ve döngü çalışmaz. Ayrıca dizilerden biri bitince yalnız diğerinden eleman alınması gerekir ve `printList`'e eleman sayısı da verilmelidir. Doğru birleşim `1 5 6 9 10 12 13 27 28` olur (düzeltilmiş kod genişletilmiş notta, ajan tarafından derlenip denendi; derste yazılmadı).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
