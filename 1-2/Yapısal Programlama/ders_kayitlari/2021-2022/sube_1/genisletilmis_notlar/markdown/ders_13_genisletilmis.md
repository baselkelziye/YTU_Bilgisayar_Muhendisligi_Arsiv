# Ders 13 Genişletilmiş Notu: Parametre Aktarımı, Fonksiyonlara Dizi Aktarma ve Döndürme, main Fonksiyonunun Argümanları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölümün Planı
- 2. Değerle ve Referansla Parametre Aktarımı
- 3. Fonksiyon Bildirimi, Tanımı ve Çağrısı
- 4. Faktöriyel ve Tamsayı Taşması
- 5. swap Örneği: Değer, Adres ve Dizi
- 6. Fonksiyona Dizi Aktarmanın Yolları
- 7. Dizi Boyutunu Bulan Makro ve Sınırı
- 8. Fonksiyondan Dizi Döndürmek
- 9. İki Diziyi Birleştirme: concatArraysV1
- 10. Alanı Çağıranın Ayırdığı Sürüm: concatArraysV2
- 11. main Fonksiyonunun Argümanları
- 12. getopt ile Sistematik Argüman İşleme
- 13. Sıralı İki Diziyi Sıralı Birleştirme
- Örnek Sorular

## 1. Bölümün Planı

Ders, önceki derste bitirilen dinamik bellek (`malloc`) konusundan sonra fonksiyonlar bölümünün kalan kısımlarıyla devam etti. Slayttaki bölüm planı şöyleydi (ekrandan, 00:05:00):

- Passing arguments: pass by reference, pass by value
- Declarations and calls: definition, allusion, function call
- The main function

Derste kodlar Dev-C++ ortamında yeni bir konsol projesinde yazılıp çalıştırıldı.

## 2. Değerle ve Referansla Parametre Aktarımı

### 2.1 Temel fark

Bir fonksiyona parametre aktarmanın iki temel biçimi vardır: değerle aktarım (call by value) ve referansla aktarım (call by reference). Aradaki fark şudur: çağrılan fonksiyonda parametrenin değeri değişebilir; bu değişikliğin çağıran fonksiyona yansıması istenebilir ya da yalnız çağrılan fonksiyonla sınırlı kalması istenebilir. Hangi etki isteniyorsa ona göre aktarım yapılır.

- Fonksiyonun, parametre olarak aktarılan bir nesnenin değerini kalıcı olarak değiştirmesi isteniyorsa parametre işaretçi üzerinden aktarılır.
- İstenmiyorsa normal değer olarak aktarılır.

Hoca bunu `scanf` ile hatırlattı. `scanf` değişkenin değerini değil adresini ister, çünkü kendi içinde bir değer okuyup onu verilen adrese yazacaktır. `scanf` karşı tarafta bu parametreyi işaretçi olarak kabul eder; o işaretçi üzerinden yapılan işlemler adresteki değere yapılan kalıcı işlemler olur.

### 2.2 increaseRegular ve increasePointer örneği

Hoca iki fonksiyonu karşılaştırdı. `main` içinde iki tamsayı tanımlandı: birinin değeri 3, diğerinin 5. Amaç birinci değişkeni ikincisi kadar artırmaktı.

- `increaseRegular` normal (değer) parametreler alır: birinci parametreyi ikincisi kadar artırır ve fonksiyon içindeki son değeri yazar.
- `increasePointer` aynı işi yapar ama birinci parametreyi işaretçi olarak alır. Artırma sırasında mutlaka `*` konmalıdır.

<!-- BELİRSİZ: bu örneğin kodu karelerde görünmedi (ilgili an iki kare arasında kaldı); fonksiyon adları ve değerler altyazıdan alındı. -->

Hoca `*` unutulursa ne olacağını da anlattı: `int` 4 bayt olduğu için işaretçi, gösterdiği yerden `4 × b` bayt ileri kaydırılmış olur; değer değil adres değişir. Burada istenen değeri artırmak olduğundan dereferans operatörü şarttır.

Program çalıştırıldığında:

- `increaseRegular` 8 değeriyle bitti, ama `main` değerin hâlâ 3 olduğunu yazdı.
- `increasePointer` yine 8 ile bitti ve bu kez `main`'de de değer 8 oldu.

### 2.3 Bellekte ne oluyor

Değerle aktarımda `increaseRegular` içindeki parametreler (`aa`, `bb`) bellekte `main`'deki değişkenlerden tamamen farklı adreslerde yer alır. Başlangıçta değerleri aynıdır, sonra fonksiyon içinde değişebilirler, ama bu değişiklik yalnız fonksiyonda tanımlı kopya üzerinde kalır. Fonksiyon bitince bu kopyalar için ayrılan alan boş olarak işaretlenir. Hoca her fonksiyon çağrısında çağıran fonksiyonun durum bilgisinin bir yığın içine konduğunu ve çağrılan fonksiyon için yeni bir alan açıldığını hatırlattı.

> **Ek bilgi (derste anlatılmadı):** Yerel değişkenlerin ve parametrelerin saklandığı bu bölge "yığın" (stack) diye adlandırılır. `malloc` ile ayrılan alanlar ise ayrı bir bölgeden, "heap"ten gelir. Altyazıda bu iki terim karışık geçtiği için burada ayrımı belirtmek yararlı olur.

Referansla aktarımda ise işaretçi parametre, çağıran fonksiyondaki değişkenin adresini gösterir; `*` ile yapılan değişiklikler doğrudan o değişkene yapılır ve fonksiyon bittikten sonra da kalıcıdır. Değişkenin adresi verilerek ona "referans" edildiği için buna call by reference denir.

> **Hocanın vurgusu:** Parametrenin değerinin değişmesi isteniyorsa adresi verilir, fonksiyon imzasında parametre işaretçi olarak tanımlanır ve işlem `*` üzerinden yapılır. Hoca bunun önemli olduğunu söyleyip birkaç kez tekrarladı.

## 3. Fonksiyon Bildirimi, Tanımı ve Çağrısı

### 3.1 Prototip (allusion)

Bir fonksiyonu çağıran fonksiyon, çağrılan fonksiyondan daha aşağıda tanımlanmalıdır. Aksi halde çağrılan fonksiyonun imzası (prototipi) daha yukarıda bir yerde verilmelidir. Slayttaki örnekler (ekrandan, 00:15:00):

```c
void simpleFunction1( void );     // prototype of last example
simpleFunction1();

extern float simpleFunction2();
int factorial( int );
void sortArray(int *, int);
float *mergeSort(float *, int, float *, int, int *);
```

Slayta göre "function allusion" başka bir yerde tanımlanmış bir fonksiyonu bildirir; birden çok kaynak dosyası olan projeler daha sonra işlenecektir.

- `simpleFunction1` parametre almaz, bir şey döndürmez. Prototipi verildikten sonra aşağıda herhangi bir fonksiyon onu çağırabilir; gövdesi istenen başka bir yerde yazılabilir.
- Prototipte parametre adlarını yazmak gerekmez, türü yazmak yeterlidir. `factorial` bir `int` alır ve `int` döndürür; gövde yazılırken parametreye bir ad verilir.
- `sortArray`'in ilk parametresi işaretçi (referansla aktarım), ikincisi normal tamsayıdır (değerle aktarım). Fonksiyon işaretçi beklediği için çağıran ister bir işaretçi, ister bir değişkenin adresini verebilir.
- `mergeSort` bir `float *` döndürür, yani birleştirilmiş dizinin adresini. Beş parametresi vardır: birinci dizinin başlangıç işaretçisi, eleman sayısı, ikinci dizinin başlangıç işaretçisi, eleman sayısı ve bir `int *`.

Son parametrenin neden işaretçi olduğunu hoca şöyle açıkladı: birleştirme sırasında tekrarlı elemanlar teke indirilecekse yeni dizinin eleman sayısı ancak fonksiyon içinde belli olur. Fonksiyon bu sayıyı çağırana kalıcı olarak bildirmek zorundadır, bu yüzden işaretçi kullanılır. Alternatif olarak bu sayı döndürülebilirdi, ama o zaman birleşmiş dizi için ayrı bir altıncı parametre gerekirdi. Bu da sorunludur: çağıran, tekrarları kendisi denetlemeden yeni dizinin boyutunu bilemez, dolayısıyla ona bellek ayırması mantıklı değildir. Bu işlerin birleştirme fonksiyonunun içinde yapılması ve sayının işaretçiyle döndürülmesi en doğru imzayı verir.

### 3.2 Fonksiyon tanımı

Hoca slaytlardaki iki örneğe kısaca değindi: parametre almayan ve bir şey döndürmeyen, yalnız ekrana yazı yazan basit bir fonksiyon ile kümülatif çarpımla faktöriyel hesaplayan (özyinelemeli olmayan) bir fonksiyon. Faktöriyel çok hızlı büyüdüğü için `n` belli bir sınırın üstündeyse hesaplamamak isteneceğini hatırlattı. Fonksiyon adından sonra, parametre alsın almasın, parantezler gerekir; birden çok argüman varsa virgülle ayrılır.

### 3.3 Fonksiyon çağrısı

Slayttaki sözdizimi diyagramı (ekrandan, 00:20:00) metin olarak şöyledir:

```text
function name -> ( -> [ argument { , argument } ] -> )
```

Yani fonksiyon adından sonra açılan parantez gelir; sıfır ya da daha çok argüman virgülle ayrılarak yazılır; parantez kapanır. Slayttaki örnekler:

```c
printf("%d : %d  : %s : %d\n", i, j, line, rc);
matT = transpose(mat, rows, cols);

printf("Hello World\n");
printf("Result is %d\n", factorial(10));
scanf("%s", str);
x = factorial(n) / factorial(m);
```

Çağrılan fonksiyon ya çağrıdan önce tanımlanır ya da yukarıda prototipi verilip aşağıda tanımlanır.

## 4. Faktöriyel ve Tamsayı Taşması

Hoca, faktöriyelin hangi değerden sonra `int`'e sığmadığını görmek için kısa bir program yazdı. Önce prototip yalnız `int` alacak biçimde düzeltildi, bir `MAX` sabiti tanımlandı ve 0'dan `MAX`'a kadar faktöriyeller yazdırıldı. Ekrandaki kod (ekrandan, 00:25:00):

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

`main` içindeki `if` o anda yazılmaktaydı. Çıktıda değerler bir noktadan sonra negatife düştü. Hoca önce 13!'e kadar sonuçların doğru, 14!'in ise kesinlikle yanlış olduğunu düşündü ve sınırı 13 koydu; fonksiyon sınırın üstünde -1 döndürür, `main` de yalnız -1 olmayan sonuçları yazar. <!-- BELİRSİZ: if satırının son hali karede görülmedi; altyazıya göre sonuç bir result değişkenine alınıp -1 değilse yazdırıldı. -->

**Soru:** (sohbetten) 13! doğru sonucu vermiyor, çünkü sonucun sonu sıfırla bitmeli. **Cevap:** Hoca öğrencinin haklı olduğunu söyledi ve sınırı 12 yaptı.

> **Ders sonrası not:** 4 baytlık işaretli `int` en çok $2^{31}-1 = 2147483647$ tutar. $12! = 479001600$ sığar; $13! = 6227020800$ sığmaz. Ajanın gcc ile yaptığı denemede taşan 13! değeri 1932053504, 14! ise 1278945280 çıktı. 13!'in gerçek değeri 0 ile bittiği için ekrandaki 1932053504'ün yanlış olduğu bu yolla anlaşılır.

Aşağıdaki son hal ajan tarafından altyazıya göre kuruldu, `gcc -Wall` ile derlenip çalıştırıldı (çıktının son satırı `12!=479001600`). `system("pause")` Windows'a özgü olduğu için denemede çıkarıldı:

```c
#include <stdio.h>
#define MAX 30
int factorial( int );
int main() {
    int i, result;
    for(i=0; i<MAX; i++) {
        result = factorial(i);
        if( result != -1 )
            printf("%d!=%d\n", i, result);
    }
    return(0);
}
int factorial( int n ) {
    int i, f=1;
    if(n>12) return -1;
    for(i=2;i<=n;i++)
        f = f * i;
    return f;
}
```

Hoca ardından slayttaki "bir karakter alfabetik mi" alıştırmasına değindi: karakter `'a'`–`'z'` ya da `'A'`–`'Z'` aralığındaysa 1, değilse 0 döndüren çok basit bir fonksiyon. Bunu kodlamaya değer bulmadı ve geçti.

## 5. swap Örneği: Değer, Adres ve Dizi

### 5.1 Değerle swap

`swap`, değer ve referans aktarımını göstermek için klasik bir örnektir: iki tamsayı parametrenin değerleri yer değiştirir. Bunun için geçici bir değişken gerekir. Ekrandaki ilk hal (ekrandan, 00:30:00):

```c
#include <stdio.h>
#define MAX 30
void swapV1( int a, int b ) {
    int tmp = a; a = b; b = tmp;
}
int main() {
    int x=5, int y=7;
    printf("Before: %d %d\n", x, y );
    swap
    system("pause"); return(0);
}
```

Kodda `int x=5, int y=7;` yazılmıştı; derleyici kabul etmeyince hoca bunu iki ayrı bildirime (`int x=5; int y=7;`) çevirdi. Fonksiyonun içine bir de "During" satırı eklendi. Çıktı: Before 5 7, During 7 5, After 5 7. Fonksiyon içinde değerler yer değiştirdi ama `main`'e dönünce hiçbir değişiklik kalmadı, çünkü yalnız değer aktarıldı.

### 5.2 İşaretçiyle swap

Değişikliğin kalıcı olması için parametreler işaretçi yapılır, işlemler `*a` ve `*b` üzerinden yapılır ve çağrıda adresler gönderilir. Hoca ilk denemede çağrıda `V2` yazmayı unuttu, derleyici uyarınca düzeltti. Ekrandaki kod (ekrandan, 00:35:00):

```c
void swapV2( int *a, int *b ) {
    int tmp = *a; *a = *b; *b = tmp;
    printf("During: %d %d\n", *a, *b );
}
void swapV3( int b[MAX] ) {
    int tmp = b[0]; b[0] = b[1]; b[1] = tmp;
    printf("During: %d %d\n", b[0], b[1] );
}
int main() {
    int x=5; int y=7;
    int arr[] = { 1,3,5,7,9 };
    printf("Before: %d %d\n", x, y );
    //swapV1(x,y);
    swapV2(&x,&y);
    printf("After : %d %d\n", x, y );
    printf("Before: %d %d\n", arr[0], arr[1] );
    swapV3(arr);
    printf("After : %d %d\n", arr[0], arr[1] );
```

`swapV2` için çıktı: Before 5 7, During 7 5, After 7 5.

### 5.3 Dizi elemanlarıyla swap

Hoca, dizi parametre olarak aktarıldığında bunun değerle mi referansla mı yapıldığını görmek istedi. `swapV3` 30 elemanlık bir dizi parametresi alır ve 0. ile 1. elemanın yerini değiştirir. `main`'de `{1,3,5,7,9}` dizisi verildi. Çıktı: Before 1 3, During 3 1, After 3 1.

> **Hocanın vurgusu:** Dizi aktarıldığında değer kopyalaması yapılmaz, aslında referans (adres) aktarılır; davranış call by reference gibidir. Bu önemli bir ayrıntıdır, hatırlanmalıdır.

Ardından aynı iş işaretçi parametreyle yapıldı. Ekrandaki hal (ekrandan, 01:05:00):

```c
void swapV4( int *b ) {
    int tmp = b[0]; b[0] = b[1]; b[1] = tmp;
    printf("During: %d %d\n", b[0], b[1] );
}
```

Parametre `int *b` olmasına rağmen köşeli parantezle erişim kullanılabilir. `swapV5` ise aynı işi işaretçi aritmetiğiyle yapar: `int tmp = *b; *b = *(b+1); *(b+1) = tmp;` <!-- BELİRSİZ: swapV5'in gövdesi karelerde görünmedi, altyazıdan kuruldu. --> Her iki sürümde de çıktı yine Before 1 3, During 3 1, After 3 1 oldu; değişiklik kalıcıydı.

## 6. Fonksiyona Dizi Aktarmanın Yolları

Aradan sonra hoca, dizileri parametre olarak aktarmanın püf noktalarına geçti. Önceki derslerdeki sıralama fonksiyonlarını da hatırlattı. Slayt (ekrandan, 00:55:00):

- Several ways to do it...
- Do NOT forget: No boundary checking! / remember your motivation to create a function
- Using actual array size: `void printArray( int ar[5] )`. Not very convenient, what if you need to print arrays of multiple sizes?
- Using array and a size parameter: `void printArray( int ar[], int size )`. This is more convenient than the previous method.
- Using a pointer and an integer: `void myFunction( int *ar, int size )`. This is also convenient.

C sınır denetimi yapmaz. Hoca örnek olarak `swapV3`'te parametreyi 30 elemanlık tanımladığı halde 51. elemana erişen bir satırın derleme hatası vermeden derlendiğini söyledi; derleyici "bu dizinin 30 elemanı var, 51. elemana erişemezsin" demez. Bu denetimleri programcının yapması gerekir. Bunun için dizinin kaç eleman içerdiği ikinci bir parametre olarak verilmelidir.

Sabit boyutlu parametre kullanmanın sakıncası şudur: 50 elemanlık bir diziyle çalışmak gerektiğinde hem `#define` ile tanımlanan sabit hem parametre kaynak kodda değiştirilmelidir. Hoca bunu müşteriye verilen bir yazılım üzerinden açıkladı: mümkün olduğunca kaynak kod değişikliği gerektirmeyen esneklik sağlanmalıdır. Farklı boyutlar için `printArrayV1`, `printArrayV2` gibi ayrı sürümler yazmak da kullanışlı değildir.

Boyutun ayrı parametre olması bir esneklik de sağlar: 50 elemanlı bir dizinin yalnız ilk 25 elemanı üzerinde işlem yapmak için boyut olarak 25 verilebilir. Ama asıl önemli olan dizinin eleman sayısını (kapasitesini) ikinci parametre olarak vermektir.

> **Hocanın vurgusu:** En kullanışlı ve genelde tercih edilen yol işaretçi parametresidir. İşaretçi parametresine bir dizi, bir işaretçi ya da `malloc` ile ayrılmış bir bellek alanının başlangıcı aktarılabilir.

## 7. Dizi Boyutunu Bulan Makro ve Sınırı

### 7.1 Makro

Herhangi türden bir dizinin eleman sayısını bulmak için bir makro yazılabilir. Slayt (ekrandan, 01:00:00):

```c
#define SIZE_OF_ARRAY(x) (sizeof(x) / sizeof((x)[0]))
```

Mantığı şudur: dizinin bellekte kapladığı toplam alan, tek bir elemanının kapladığı alana bölünür. Örneğin 50 elemanlı bir `int` dizisi, `int` 4 bayt olduğu için 200 bayt kaplar; 200/4 = 50.

Slayttaki uyarılar:

- Bu makro, dizi boyutunu fonksiyona ayrı bir parametre olarak verme gereğini ortadan kaldırmaz.
- Fonksiyona parametre olarak gönderilen dizi işaretçi gibi ele alınır; `sizeof` dizinin değil işaretçinin boyutunu döndürür.
- Bu yüzden makro fonksiyonların içinde çalışmaz.
- Çoğu zaman kullanıcıya kaç eleman gireceği zaten sorulur ya da elemanlar bir `while` döngüsüyle alınıyorsa bir sayaç tutulur.

Hoca en basit yolun bu üçüncü madde olduğunu söyledi: kullanıcıdan alınan eleman sayısını tutan değişken kaybedilmemeli ve fonksiyon çağrılarına parametre olarak verilmelidir.

### 7.2 Deneme

`main` içinde `printf("Size of array is %d\n", SIZE_OF_ARRAY(arr));` yazdırıldı (ekrandan, 01:15:00); 5 elemanlı dizi için sonuç 5 oldu. Hoca makroya dizi yerine sıradan bir değişken vermeyi de denedi: derleyici `x[0]` için işaretçi ya da dizi olmadığını söyleyerek itiraz etti. Makrolarda tip denetimi olmadığını, bunun duruma göre avantaj ya da dezavantaj olabileceğini hatırlattı.

Sonra makro `swapV3` içine kondu: `printf("Size of array is %d\n", SIZE_OF_ARRAY(b));` (ekrandan, 01:05:00). `main`'deki dizi 5 elemanlı, parametre ise `b[MAX]` (30) idi. Hoca sonucu önceden tahmin etti: parametre `int *` gibi ele alınacak, işaretçinin boyutu 4, ilk elemanın boyutu da 4 olduğu için sonuç 1 çıkacak. Çıktı gerçekten 1 oldu; `main`'de ise 5.

> **Ders sonrası not:** Sonucun 1 çıkması, derste kullanılan derleyicide işaretçinin 4 bayt olmasındandır. 64 bitlik bir sistemde işaretçi 8 bayt olduğu için aynı kod büyük olasılıkla 2 yazar; ajanın gcc denemesinde 2 çıktı ve gcc bu kullanım için `-Wsizeof-array-argument` uyarısı verdi. Her iki durumda da sonuç dizinin eleman sayısı değildir.

> **Hocanın vurgusu:** Boyut hesabı mutlaka çağıran fonksiyonda (`main`'de) yapılmalı ve parametre olarak verilmelidir. Hoca bunun makronun kabahati olmadığını, altyapının böyle olduğunu ve dikkat edilmesi gereken bir ayrıntı olduğunu söyledi.

Slayttaki bir alıştırma bir boyutlu diziler için bir sıralama fonksiyonu yazmayı ve sıralanmış diziyi ilk parametre olarak döndürmeyi öneriyordu. Hoca daha önce bu işin dinamik bellek yönetimi üzerinden yapıldığını, burada ise dizi aktarımının pratiği için örneğin kolayca dizi parametreli hale getirilebileceğini, ama kendi tavsiyesinin işaretçi kullanmak olduğunu söyledi.

## 8. Fonksiyondan Dizi Döndürmek

Fonksiyondan dizi döndürülmez; dizi yerine işaretçi döndürülür. Bu en esnek kodu yazmayı sağlar: dizinin ilk elemanının adresini göndermek yeterlidir.

Ancak döndürülen adres fonksiyon bittikten sonra da geçerli olmalıdır. Fonksiyon içinde yerel olarak oluşturulan bir dizi, referans gibi aktarılsa bile yerel bir dizidir; fonksiyon bitince ömrü sona erer. Bu yüzden döndürülemez.

> **Hocanın vurgusu:** Fonksiyon içinde dinamik bellek yönetimiyle (`malloc`, `calloc` ya da `realloc`) alan ayrılır, fonksiyon boyunca işler bu alanda yapılır ve sonunda alanın başlangıç adresi döndürülür. Döndürülecek işaretçi, fonksiyon içinde ayrılmış bu alanın başlangıç adresi olmalıdır.

## 9. İki Diziyi Birleştirme: concatArraysV1

### 9.1 Kod

Slayttaki alıştırma: "Write a function that takes two arrays and returns the concatenation of them." (ekrandan, 01:10:00). Bu ilk sürümde tekrarlı eleman ya da sıralama denetimi yoktur; diziler yalnızca art arda eklenir.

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

Fonksiyon `int *` döndürür ve dört parametre alır: birinci dizi, onun eleman sayısı, ikinci dizi, onun eleman sayısı. Birleşim için `size1 + size2` eleman kadar alan gerekir; `malloc`'a `(size1+size2)*sizeof(int)` verilir ve dönen `void *`, `int *`'a dönüştürülüp `merged`'e atanır. İlk döngü birinci diziyi birebir kopyalar. İkinci döngü ikinci diziyi ekler; ikinci dizi sıfırdan başladığı için indis `i - size1` olur.

`malloc` için `stdlib.h` eklenmelidir; hoca bunun eklenmeyince sorun çıktığını önceki derslerde gördüklerini hatırlattı.

### 9.2 İkinci for'un boş başlangıcı

Bir öğrencinin sorusu üzerine hoca bu ayrıntıyı tekrarladı. İlk döngüde `i` 0'dan başlar ve `size1`'e eşit olunca döngü biter. İkinci `for`'un başlangıç kısmı boştur; `i`'ye atama yapılmadığı için ikinci döngüye `i = size1` ile girilir. İlk adımda `i - size1 = 0` olur, yani `arr2`'nin en başından başlanır ve arada hiçbir eleman atlanmaz. İstenirse başlangıca `i = size1` yazılabilir ama gerek yoktur.

Hoca bir ayrıntı daha ekledi: fonksiyon içinde `merged++` gibi işlemlerle işaretçinin kendisi ilerletiliyorsa, sonunda ya başlangıç konumuna geri çekilmeli ya da en başta `int *begin = merged;` ile başlangıç saklanıp sonunda `begin` döndürülmelidir.

### 9.3 main ve çalıştırma

`printArray` basit bir fonksiyondur: dizi ve eleman sayısı alır, elemanları sırayla yazar. Önce aralarına sekme koyuyordu; hoca bunun yerine `%5d` kullanmayı tercih etti. Ekrandaki `main` (ekrandan, 01:20:00):

```c
int main() {
    int arr1[] = {1,5,7,19}, arr2[] = {2,6,8,11,28};
    int *ptrM = concatArraysV1(
        arr1, SIZE_OF_ARRAY(arr1), arr2, SIZE_OF_ARRAY(arr2));
    int *ptrN = concatArraysV1(
        arr2, SIZE_OF_ARRAY(arr2), arr1, SIZE_OF_ARRAY(arr1));
    printf("Array 1 is:\t");
    printArray(arr1, SIZE_OF_ARRAY(arr1));
    printf("Array 2 is:\t");
    printArray(arr2, SIZE_OF_ARRAY(arr2));
    printf("Array 3 is:\t");
    printArray(ptrM, SIZE_OF_ARRAY(arr1)+SIZE_OF_ARRAY(arr2));
    printf("Array 4 is:\t");
    printArray(ptrN, SIZE_OF_ARRAY(arr1)+SIZE_OF_ARRAY(arr2));
    free(ptrM);     free(ptrN);
    system("pause"); return(0);
}
```

Çıktı: birinci dizi `1 5 7 19`, ikinci dizi `2 6 8 11 28`, üçüncü dizi `1 5 7 19 2 6 8 11 28`, dördüncü dizi (`arr2`'nin sonuna `arr1`) `2 6 8 11 28 1 5 7 19`. Bellek `concatArraysV1` içinde ayrıldı ama `free` `main` içinde yapıldı; bunda hiçbir sorun yoktur. Boyutlar fonksiyon içinde değil `main`'de hesaplanıp verildi.

Ajan bu kodu (`system("pause")` olmadan, `stdlib.h` eklenerek ve slayttaki `printArray` mantığıyla) `gcc -Wall` ile derleyip çalıştırdı; çıktılar aynı çıktı.

### 9.4 Aynı işaretçiyi yeniden kullanmak

Hoca ikinci bir işaretçi tanımlamak yerine `ptrM`'ye ikinci kez `concatArraysV1(arr2, ..., arr1, ...)` sonucunu atamayı denedi. Program sorunsuz çalıştı, ama hoca bunun bir bellek israfı doğurduğunu açıkladı: ikinci çağrıda ikinci bir alan ayrılır ve işaretçi oraya gider; ilk alan hiçbir işaretçinin göstermediği "öksüz" bir alan olarak kalır. Bu yüzden ilk sonuç kullanılıp yazdırıldıktan sonra, yeniden atamadan önce `free(ptrM)` yapılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Erişilemez hale gelen ama serbest bırakılmamış bu tür alanlara "bellek sızıntısı" (memory leak) denir. Kısa programlarda belirti vermez, ama uzun süre çalışan programlarda kullanılabilir belleği giderek azaltır.

## 10. Alanı Çağıranın Ayırdığı Sürüm: concatArraysV2

Alternatif bir tasarımda yer ayırma işi, fonksiyonu çağıran fonksiyonda (burada `main`'de) yapılır. Birleştirme fonksiyonu kendisi yer ayırmaz; kendisine verilen adrese yazar. Bunun için birleşimin yazılacağı alan son parametre olarak eklenir. Ekrandaki kod (ekrandan, 01:30:00):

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

Üçüncü alanın boyutu bilgisine parametre olarak gerek yoktur, iki boyutun toplamıdır. Fonksiyon bir şey döndürmez: son parametre dizi olarak verildiği ve diziler adres mantığıyla aktarıldığı için yapılan değişiklikler kalıcıdır.

`main`'de önce `ptrM` için `(SIZE_OF_ARRAY(arr1)+SIZE_OF_ARRAY(arr2))*sizeof(int)` kadar alan `malloc` ile ayrıldı, sonra `concatArraysV2(arr1, ..., arr2, ..., ptrM)` çağrıldı, diziler yazdırıldı ve `free(ptrM)` yapıldı. V1 ile çağrılsaydı son parametre olmadığı için derleme hatası alınırdı. Çıktı yine `1 5 7 19 2 6 8 11 28` oldu.

İki tasarımın karşılaştırması:

- V2'de `main` daha kalabalıktır: hem yer ayırır hem çağrıyı yapar.
- Problemde birçok dizi değişik kombinasyonlarda birleşiyor, parçalanıyor, bölünüyorsa birleştirme fonksiyonunu hafif tutmak (V2) yararlıdır.
- Bu tür işler seyrekse birleştirme fonksiyonunu ağır tutmak (V1) yararlıdır; o işle ilgili bütün sorumluluğu üstlenir ve `main`'in yükünü azaltır.

Hoca, problemin gereğine göre farklı kararlar verilebileceğini söyledi. Makro yerine boyut elle de hesaplanabilir; bu bir varyasyondur, ama her durumda hesap `main` içinde yapılmalıdır.

Slayttaki bir sonraki alıştırma seyrek (sparse) matris sıkıştırmayla ilgiliydi; hoca argümanın tam ne istediğini hatırlamadığı için bunu atladı.

## 11. main Fonksiyonunun Argümanları

### 11.1 argc ve argv

`main` fonksiyonunun, program komut satırından çalıştırılırken ona parametre verilmesini sağlayan iki parametresi vardır: `argc` verilen argüman sayısı, `argv` ise argümanların kendisidir. Her argüman bir katar olarak ele alınır; `argv` bir katar dizisi, yani iki boyutlu bir karakter dizisi gibi düşünülebilir. Değerlerini derleyici ve sistem ayarlar.

Bu parametreler programın başta farklı çalışmasını sağlamak için kullanılır. Örneğin "verbose" diye bir parametre verilmişse program ilerleyişi hakkında ayrıntılı bilgi yazar, verilmemişse yazmaz.

### 11.2 İlk örnek

Ekrandaki kod (ekrandan, 01:40:00):

```c
#include <stdio.h>
int main(int argc, char *argv[])  {
    while(--argc > 0 )
        printf("%s\n",  *++argv);
    exit(0);
}
```

Döngü argüman sayısı sıfırdan büyük olduğu sürece sıradaki argümanı yazar ve sayıyı her adımda azaltır. Program Dev-C++ içinden çalıştırılınca bir şey görünmez: pencere hemen kapanır ve parametre verilmemiştir. Bu yüzden komut istemi açıldı, program `parametre1 parametre2 parametre3` gibi argümanlarla çalıştırıldı ve her biri ayrı satıra yazıldı. Aynı şekilde iki argüman verilince iki satır çıktı.

> **Ders sonrası not:** `exit` `stdlib.h`'de bildirilir; ekrandaki kodda bu başlık yoktu. Ajan kodu `stdlib.h` ekleyerek `gcc -Wall` ile derleyip `parametre1 parametre2 parametre3` ile çalıştırdı; üç satır çıktı.

### 11.3 verbose parametresini tanımak

Sonra hoca, birinci parametre "verbose" ise ekrana bir bildirim yazan bir sürüm yazdı. Parametre her sırada gelebileceği için her argüman tek tek denetlendi. Karşılaştırma için `string.h`'deki `strcmp` kullanıldı; iki katar eşitse 0 döndürür. Ekrandaki hal (ekrandan, 01:45:00), `else` tamamlanmış olarak:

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

Burada `argv` artık döngünün sonunda artırıldığı için ilk yazılan satır programın adı oldu.

> **Hocanın vurgusu:** `argv`'nin ilk elemanı her zaman çalıştırılabilir dosyanın adıdır. İlk sürümde `*++argv` önce artırdığı için bu satır atlanıyordu.

Parametrelerin sırası değiştirildiğinde de "verbose" doğru tanındı. Ama büyük harfle "Verbose" yazılınca tanınmadı. Büyük/küçük harf duyarsızlığı isteniyorsa önceki derslerde yapıldığı gibi `strcmp` yerine kendi karşılaştırma kodumuzu yazmak, yani önce bütün harfleri küçük (ya da büyük) harfe çevirip sonra karşılaştırmak gerekir.

Ajan bu kodu `stdlib.h` ekleyerek derleyip `5 verbose Verbose` argümanlarıyla çalıştırdı: çıktı program adı, `5`, `Verbose mode ON`, `Verbose` oldu.

### 11.4 Öğrenci sorusu: Bu argümanlar ne işe yarar?

**Soru:** `argc` ve `argv`'yi neden buradan yazdığımızı, neyi gösterdiklerini anlamadım.

**Cevap:** Şimdiye kadar kullanıcıdan veri gerekince `scanf` ile, program akışı içinde aldık. Örneğin ayrıntılı kipte çalışmak için `main`'in başında "verbose kipinde çalışmak istiyor musunuz?" diye sorup cevaba göre bir değişken atardık. Öbür yol, kullanıcının programı çalıştırırken nasıl çalışmasını istediğini bildirmesidir: program adının yanına "verbose" yazarsa ayrıntılı kip istiyor demektir; yalnız programı çalıştırırsa program yalnız gerekeni yapar. Bu bilgi program akışından önce, `main` çalışmaya başlarken verilmiş olur. Aradaki fark budur.

Hoca bunun tarihsel arka planını da anlattı: grafik kullanıcı arayüzlerinden önce, örneğin delikli kartlarla çalışılan dönemde, programdan kullanıcıya bir şey sorulamıyordu; bütün değerler programa baştan argüman olarak verilirdi. Etkileşim belki yalnız yazıcıdan çıktı almaktan ibaretti.

**Soru:** Bunu şu an kullanmayacağız, değil mi?

**Cevap:** Kullanmayacağız, bilgi olsun diye anlatıldı. Günümüzden bir örnek: bir tarayıcıya kurulan eklenti tarayıcının açılmasını engelliyorsa, eklentiyi kapatmak için tarayıcının açılması gerekir. Çözüm, tarayıcıyı hiçbir eklenti yüklemeden "güvenli kip"te açmaktır; bu da kısayolun özelliklerinden çalıştırma komutuna bir parametre eklenerek yapılır. Uygulama, parametre olarak güvenli kip ifadesini görürse eklentisiz açılacak şekilde yazılmıştır. Hoca parametrenin tam yazımını ezbere bilmediğini, yalnız örnek olarak verdiğini belirtti.

## 12. getopt ile Sistematik Argüman İşleme

Yukarıdaki yöntem kullanılabilir ama derli toplu değildir; her şey programcıya kalır. Derleyiciye bağlı olarak bu işi kolaylaştıran kütüphaneler vardır. Linux altında GNU C derleyicisi `getopt` fonksiyonunu sağlar. Slayt (ekrandan, 01:50:00):

- getopt: A better way to handle command line arguments
- `getopt(int argc, char *const argv[], const char *optstring)`
- `main`'in `argc` ve `argv` parametreleri olduğu gibi `getopt`'a verilir.
- `optstring`, her biri tek karakterlik bir seçeneği temsil eden karakterlerin listesidir.
- `:` (iki nokta) özel anlamlıdır: bu seçenek ek bir argüman gerektirir.
- `"abc:d"` a, b, c ve d seçeneklerini kabul eder; c ek ve zorunlu bir argüman ister.
- GNU C `::` yazımını da getirir: argüman isteğe bağlıdır, zorunlu değildir.
- `optind` değişkeni `argv`'de işlenecek sıradaki elemanın indisidir; sistem bunu 1 ile başlatır. Başka seçenek karakteri kalmayınca `getopt()` -1 döndürür.

Hoca bunu sözlü olarak şöyle örnekledi: yalnız "verbose" değil "verbose on" ya da "verbose off" gibi ek değer de vermek istenebilir; bu seçeneğin karakterinden sonra `:` konursa `getopt` o seçenek için mutlaka bir değer bekler. Ayrıntılı örnek için slayttaki GNU belgelerine yönlendirdi ve bu konunun ayrıntısının derse dahil olmadığını, yalnız varlığının bilinmesini istediğini söyledi.

## 13. Sıralı İki Diziyi Sıralı Birleştirme

### 13.1 Problem ve algoritma

Slayttaki son alıştırma (ekrandan, 01:35:00): "Write a function that takes two ordered array and returns the ordered union of them." Slaytta bunun evde kodlanacak bir alıştırma olarak bırakıldığı yazıyordu; hoca dersin sonunda birlikte yapmaya çalıştı.

Hazırlık olarak `stdlib.h` eklendi, önceki örneklerden `printList` fonksiyonu ve `SIZE_OF_ARRAY` makrosu alındı. Elemanlar kullanıcıdan istenmedi, elle yazıldı: birinci dizi tek sayılardan, ikinci dizi çift sayılardan oluşturuldu ve elemanlar iki diziden farklı düzenlerde (birinciden iki eleman, sonra ikinciden bir, sonra ikinciden art arda iki gibi) gelecek biçimde seçildi. Ekrandaki diziler (ekrandan, 02:20:00):

```c
int arr1[] = { 1, 5, 9, 13, 27 };
int arr2[] = { 6, 10, 12, 28 };
```

Fonksiyon sıralı birleşimi döndürdüğü için `int *` döndürür; dizilerin kendileri ve eleman sayıları parametredir. Soru bellek ayırmanın nerede yapılacağını belirtmediği için hoca daha kullanışlı bulduğu yolu seçti: yer ayırma fonksiyonun içinde yapılır. Alan iki boyutun toplamı kadar olmalıdır; boyutlar fonksiyon içinde `sizeof` ile değil parametrelerden (`s1 + s2`) hesaplanır. Soru tekrarlı elemanlarla ne yapılacağını da söylemiyordu; bu tür çeşitlemeler öğrencilere bırakıldı.

Algoritmayı hoca renkli işaretlerle (birinci dizinin indisi, ikinci dizinin indisi ve sonuç dizisinin indisi için ayrı renk) anlattı:

- Üç indis kullanılır: `i1` birinci diziyi, `i2` ikinci diziyi, `i3` birleşik diziyi ilerletir. Başta hepsi ilk elemanı gösterir.
- Her adımda `a1[i1]` ile `a2[i2]` karşılaştırılır, küçük olan `a3[i3]`'e yazılır ve yalnız onun geldiği dizinin indisi bir artırılır.
- `i3` her adımda bir artar, eleman hangi diziden alınırsa alınsın.
- Örnekte: 1 ile 6 karşılaştırılır, 1 alınır; 5 ile 6, 5 alınır; 9 ile 6, bu kez 6 alınır ve ikinci dizinin indisi ilerler; böyle devam eder.

### 13.2 Derste yazılan kod

Ekrandaki son hal (ekrandan, 02:20:00 ve 02:25:00):

```c
void printList( int *list, int n ) {
    int i;
    printf("\n");
    for( i=0; i<n; i++ )
        printf("%5d ",*(list+i));
}
int* mergeSortedArrays( int a1[], int s1, int a2[], int s2 ) {
    int* a3 = (int*) malloc( (s1+s2) * sizeof(int) );
    int i1, i2, i3;
    i1=0; i2=0; i3=0;
    for( ; i3<i1+i2 ; i3++ ) {
        if( a1[i1] < a2[i2] ) {

        }
    }
}
```

Altyazıya göre döngünün içi şöyle tamamlandı: `a1[i1] < a2[i2]` ise `a3[i3] = a1[i1]; i1++;`, değilse `a3[i3] = a2[i2]; i2++;`, sonda `return a3;`. `main`'de sonuç `int *merged`'e alındı ve `printList` ile yazdırıldı. Derleme sırasında `printList` çağrısındaki tür uyuşmazlığı ve kopyalanan kodlarla ilgili hatalarla uğraşıldı. Program sonunda çalıştı ama çıktı doğru değildi; hoca hatayı sonra inceleyeceğini söyleyerek dersi bitirdi.

> **Ders sonrası not:** Hatanın büyük olasılıkla ana nedeni döngü koşuludur. `i1` ve `i2` sıfırla başladığı için `i3 < i1+i2` koşulu ilk adımda `0 < 0` olur ve döngü hiç çalışmaz; `a3` hiç doldurulmaz. Koşul `i3 < s1+s2` olmalıdır. Ayrıca dizilerden biri tükendiğinde artık yalnız diğerinden eleman alınmalıdır; aksi halde dizi sınırının dışı okunur. Ekrandaki `printList(merged)` çağrısında eleman sayısı da eksikti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00 – 00:38:00): İki tamsayının değerlerini değiştiren `swap` fonksiyonunu önce değerle, sonra işaretçiyle, sonra dizi elemanları için yazın. Hangisinde değişiklik `main`'e yansır?

> **Çözüm (derste verildi):** `swapV1(int a, int b)` değerle çalışır; Before 5 7, During 7 5, After 5 7, yani değişiklik yansımaz. `swapV2(int *a, int *b)` ile `swapV2(&x,&y)` çağrısında After 7 5 olur. Dizi parametreli `swapV3(int b[MAX])`, `swapV4(int *b)` ve `swapV5` sürümlerinde `{1,3,5,...}` için After 3 1 olur, çünkü dizi adres olarak aktarılır. Kodlar 5. bölümdedir.

**Soru 2** (derste sözlü, 01:04:50): `main`'de 5 elemanlı `arr` dizisi `swapV3(int b[MAX])` fonksiyonuna verilir ve fonksiyon içinde `SIZE_OF_ARRAY(b)` yazdırılırsa ne çıkar?

> **Çözüm (derste verildi):** Parametre `int *` gibi ele alındığı için `sizeof(b)` işaretçinin boyutunu verir. Derste kullanılan derleyicide işaretçi 4, `int` 4 bayt olduğundan sonuç 1 çıktı. `main` içinde aynı makro 5 verir. 64 bit gcc'de sonuç 8/4 = 2 olur (ajan denemesi).

**Soru 3** (ekrandan, 01:10:00): İki dizi alıp bunların birleşimini döndüren bir fonksiyon yazın.

> **Çözüm (derste verildi):** `concatArraysV1` (9. bölüm). `{1,5,7,19}` ve `{2,6,8,11,28}` için sonuç `1 5 7 19 2 6 8 11 28`. Alanı çağıranın ayırdığı sürüm `concatArraysV2` (10. bölüm).

**Soru 4** (ekrandan, 01:35:00): Sıralı iki dizi alıp bunların sıralı birleşimini döndüren bir fonksiyon yazın.

> **Çözüm (derste verilmedi):** Derste kod bitirilemedi. Aşağıdaki sürüm ajan tarafından yazıldı, `gcc -Wall` ile derlenip çalıştırıldı. Biri tükendiğinde diğer diziden almaya devam etmek için koşula `i2>=s2` ve `i1<s1` denetimleri eklendi.
>
> ```c
> #include <stdio.h>
> #include <stdlib.h>
> #define SIZE_OF_ARRAY(x) (sizeof(x) / sizeof((x)[0]))
> void printList( int *list, int n ) {
>     int i;
>     printf("\n");
>     for( i=0; i<n; i++ )
>         printf("%5d ", *(list+i));
>     printf("\n");
> }
> int* mergeSortedArrays( int a1[], int s1, int a2[], int s2 ) {
>     int* a3 = (int*) malloc( (s1+s2) * sizeof(int) );
>     int i1=0, i2=0, i3;
>     for( i3=0; i3<s1+s2; i3++ ) {
>         if( i2>=s2 || (i1<s1 && a1[i1] < a2[i2]) ) {
>             a3[i3] = a1[i1]; i1++;
>         } else {
>             a3[i3] = a2[i2]; i2++;
>         }
>     }
>     return a3;
> }
> int main() {
>     int arr1[] = { 1, 5, 9, 13, 27 };
>     int arr2[] = { 6, 10, 12, 28 };
>     int *merged = mergeSortedArrays( arr1, SIZE_OF_ARRAY(arr1),
>                                      arr2, SIZE_OF_ARRAY(arr2) );
>     printf("Merged array is:");
>     printList(merged, SIZE_OF_ARRAY(arr1)+SIZE_OF_ARRAY(arr2));
>     free(merged);
>     return 0;
> }
> ```
>
> Çıktı: `1 5 6 9 10 12 13 27 28`.

**Soru 5** (ekrandan, 00:25:00): 0'dan 29'a kadar faktöriyelleri yazdıran programda 4 baytlık `int` ile hangi değere kadar doğru sonuç alınır?

> **Çözüm (derste verildi):** 12!'e kadar ($12! = 479001600$). $13! = 6227020800$, $2^{31}-1$'i aştığı için taşar; bu yüzden fonksiyona `if(n>12) return -1;` kondu.

## Dersin Toparlaması

Bu derste fonksiyonlara parametre aktarmanın iki biçimi karşılaştırıldı: değerle aktarımda fonksiyon bir kopya üzerinde çalışır ve değişiklik çağırana yansımaz; adres verilip işaretçi parametreyle `*` üzerinden çalışıldığında değişiklik kalıcı olur. Diziler parametre olarak verildiğinde her zaman adresleri aktarılır; bu yüzden fonksiyon içinde yapılan değişiklik çağırana yansır, ama aynı nedenle `sizeof` fonksiyon içinde dizinin değil işaretçinin boyutunu verir. Bu nedenle dizinin eleman sayısı çağıran fonksiyonda hesaplanıp ayrı bir parametre olarak verilmeli ve en esnek parametre biçimi olarak `int *ar, int size` tercih edilmelidir. Fonksiyondan dizi döndürmek için yerel dizi değil, fonksiyon içinde `malloc` ile ayrılmış alanın adresi döndürülür; alanın çağıranda ayrıldığı alternatif tasarım da `concatArraysV2` ile görüldü.

Son olarak `main`'in `argc`/`argv` parametreleriyle programa komut satırından bilgi verme ve GNU C'deki `getopt` kısaca tanıtıldı; sıralı iki diziyi sıralı birleştirme örneği ise derste tamamlanamadı. Hoca sonraki derste yapılar (struct) ve birliklere (union) geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
