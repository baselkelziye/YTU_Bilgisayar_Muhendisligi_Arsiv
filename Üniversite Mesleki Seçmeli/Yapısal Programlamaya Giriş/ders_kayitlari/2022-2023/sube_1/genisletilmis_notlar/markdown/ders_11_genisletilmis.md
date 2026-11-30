# Ders 11 Genişletilmiş Notu: Uygulama: Kayan Yazı, Simetrik Matris ve Dizide Tekrar Sayma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı
- 2. Laboratuvar sorusu: kayan yazı (reklam tabelası)
- 3. Kare ikili matrisin simetrik olması için en az değişiklik
- 4. Diziyi sıralama ve her elemanın tekrar sayısı
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun yapısı

Bu kayıt bir uygulama (problem çözümü) oturumudur ve dersin asistanı tarafından yürütüldü. Oturum Zoom üzerinden yapıldı; asistan ekranını paylaşarak kodları Dev-C++ 5.11 (TDM-GCC 4.9.2) ortamında canlı yazdı, derledi ve çalıştırdı. Öğrencilerin araya girip soru sormaları ve hata görürlerse uyarmaları istendi; oturum boyunca birkaç öğrenci kodlardaki hataları yakalayıp düzeltme önerdi.

Üç problem çözüldü:

- Bir önceki laboratuvarın sorusu: kullanıcının girdiği kelimeyi reklam tabelası gibi döndüren program.
- $n \times n$ ikili (binary) bir matrisin simetrik olması için değiştirilmesi gereken en az eleman sayısı.
- Bir diziyi sıralayıp her elemanın dizide kaç kez geçtiğini yazdıran program.

Asistan, uygulama ve laboratuvar sorularının derste görülen konuların dışına çıkmadığını, ama öğrencinin düşünmesini gerektiren küçük püf noktaları içerdiğini söyledi.

## 2. Laboratuvar sorusu: kayan yazı (reklam tabelası)

### 2.1 Problem

Bir reklam tabelasında kullanıcının girdiği kelime sürekli döner. Programda her adımda kelimenin ilk harfi sona gider, diğer harfler bir indis sola kayar. Kelimenin uzunluğu kadar adım sonra kelime ilk haline döner. Her adımdan sonra kelimenin o anki hali yazdırılır. Bütün adımlar bitince kullanıcıya devam edip etmeyeceği sorulur; cevap `E` ya da `e` ise yeni bir kelime istenir. Laboratuvarda döngülerin `do-while` ile yazılması istenmişti.

### 2.2 Değişkenler ve dış döngü

Kelime bir karakter dizisinde tutulur. Dizinin boyutu `#define MAX_SIZE 100` ile tanımlanır. `i`, `j` döngü sayaçları, `n` kelimenin uzunluğu, `temp` taşınan harf, `devam` kullanıcının cevabıdır (ekrandan, 00:20:00).

En dıştaki `do-while` önce kelimeyi ister, sonra devam edilip edilmeyeceğini sorar. Koşul `devam=='E' || devam=='e'` olduğu sürece döngü yinelenir. Karakter okunurken biçim dizesinin başına bir boşluk konur: `scanf(" %c", &devam);`. Bu boşluk, önceki `scanf`'ten tamponda kalan satır sonu karakterinin cevap olarak okunmasını engeller.

### 2.3 Kelimenin uzunluğunu bulmak

`MAX_SIZE` dizinin kapasitesidir; kullanıcının girdiği kelimenin uzunluğu bilinmez. `strlen` kullanılmadan, dizinin sonundaki `'\0'` karakterine kadar sayılır (ekrandan, 00:25:00):

```c
n=0;
do{
    n++;
}while(arr[n]!='\0');
```

Döngü bittiğinde `n`, kelimedeki harf sayısıdır.

> **Ek bilgi (derste anlatılmadı):** Bu `do-while` önce `n`'i artırıp sonra kontrol ettiği için boş bir dizgede `n = 1` verir. `scanf("%s", ...)` boş kelime okumadığı için bu programda sorun çıkmaz. Aynı iş `while(arr[n] != '\0') n++;` ile de yapılabilir.

### 2.4 Döndürme ve yazdırma

Döndürme için ikinci bir `do-while` (`i = 0`'dan `n`'e kadar) açılır. Her adımda:

1. "Adim %d : " yazdırılır.
2. Dizinin ilk harfi `temp`'e alınır: `temp = arr[0];`.
3. İç `do-while` ile harfler bir sola kaydırılır: `arr[j]=arr[j+1];`, koşul `j<n-1` (ekrandan, 00:25:00).
4. Döngüden çıkınca `temp` dizinin son hücresine yazılır: `arr[n-1]=temp;`.
5. Ayrı bir `do-while` ile o anki dizi harf harf, aralarına boşluk konarak yazdırılır.

Asistan ilk iki adımı tekrar özetledi: kelime alındı, uzunluğu bulundu, ilk harf `temp`'e atıldı ve indislerin değerleri kaydırıldı; örneğin sıfırıncı indise artık birinci indisteki harf gelir. Döngüden çıktıktan sonra dizinin sonuna `temp` yazılır.

Derste ilk derlemede `i` artırılırken noktalı virgül unutulduğu için derleyici hata verdi; düzeltilince program çalıştı. Aşağıdaki kod, ekrandaki kısımlarla altyazıda anlatılan son kısmın (son harfi yerleştirme, yazdırma, `i++`) birleştirilmiş halidir. Scratchpad'de `gcc -Wall` ile derlenip "muhendislik" girdisiyle çalıştırıldı ve ekrandaki çıktı aynen elde edildi.

```c
#include <stdio.h>
#define MAX_SIZE 100

int main(){

    char arr[MAX_SIZE];
    int i, j, n;
    char temp, devam;

    do{
        printf("Lutfen bir kelime giriniz :");
        scanf("%s",arr);

        n=0;
        do{
            n++;
        }while(arr[n]!='\0');

        i=0;
        do{
            printf("Adim %d : ", i+1);
            temp = arr[0];
            j=0;
            do{
                arr[j]=arr[j+1];
                j++;
            }while(j<n-1);
            arr[n-1]=temp;

            j=0;
            do{
                printf("%c ", arr[j]);
                j++;
            }while(j<n);
            printf("\n");
            i++;
        }while(i<n);

        printf("Devam etmek icin E veya e : ");
        scanf(" %c", &devam);
    }while(devam=='E' || devam=='e');
    return 0;
}
```

<!-- BELİRSİZ: arr[n-1]=temp satırından sonraki yazdırma döngüsü ve i++ karede görünmedi; altyazıdaki anlatıma ve ekrandaki çıktıya göre kuruldu. -->

"muhendislik" girildiğinde çıktı şöyledir (ekrandan, 00:30:00):

```text
Lutfen bir kelime giriniz :muhendislik
Adim 1 : u h e n d i s l i k m
Adim 2 : h e n d i s l i k m u
Adim 3 : e n d i s l i k m u h
Adim 4 : n d i s l i k m u h e
Adim 5 : d i s l i k m u h e n
Adim 6 : i s l i k m u h e n d
Adim 7 : s l i k m u h e n d i
Adim 8 : l i k m u h e n d i s
Adim 9 : i k m u h e n d i s l
Adim 10 : k m u h e n d i s l i
Adim 11 : m u h e n d i s l i k
Devam etmek icin E veya e : e
```

Ardından ikinci bir kelime girildi ve harfleri aynı şekilde döndü. Kelime 11 harfli olduğu için 11 adımda ilk haline döndü.

Asistan, laboratuvarda `do-while` kullanılmasının istendiğini, ama aynı programın `while` döngüleriyle de yazılabileceğini belirtti.

## 3. Kare ikili matrisin simetrik olması için en az değişiklik

### 3.1 Problem ve simetri tanımı

Bu örnekte $n \times n$ boyutlu ikili (yalnız 0 ve 1 içeren) bir kare matrisin simetrik olup olmadığına bakılır. Hazır çözüm dosyasındaki açıklama şöyledir: "NXN boyutlu binary matrisin ilk köşegenine göre simetrik olması için gereken minimum değişiklik sayısı" (ekrandan, 00:35:00).

Bir matrisin transpozu kendisine eşitse matris simetriktir; eşit değilse simetrik değildir:

$$A = A^T \iff A_{ij} = A_{ji} \quad \text{her } i, j \text{ için.}$$

Asistan, simetrik bir matrisin transpozunun neden kendisine eşit olduğunu görmek için kağıda küçük bir simetrik matris yazıp transpozunu almayı önerdi.

### 3.2 Girdi alma ve yazdırma

Matrisler `#define N 10` sınırıyla tanımlanır: `int A[N][N], T[N][N];`. `T`, `A`'nın transpozunu tutacaktır. `flip`, simetri için kaç elemanın değiştirilmesi gerektiğini sayar (ekrandan, 00:40:00).

Matris boyutu `do { ... } while(n>N);` ile alınır: kullanıcı `N`'den büyük bir boyut girdiği sürece boyut tekrar sorulur. Sonra iç içe iki `for` ile elemanlar `A[i][j]` olarak okunur. Matrisi yazdırmak için de iki `for` gerekir; her eleman `%3d` ile yazılır, her satırdan sonra `printf("\n")` konur (ekrandan, 01:00:00).

İlk denemede 3×3'lük ikili matris girildi (ekrandan, 00:45:00; son satırlar altyazıdan):

```text
  1   1   0
  1   0   0
  1   1   1
```

### 3.3 Birinci çözüm: transpozu ayrı matrise almak

Transpoz için iç içe iki `for` açılır. Asistan derste `T[i][j]`'ye `A`'nın hangi elemanının atanacağını sordu; cevap `A[j][i]`'dir (ekrandan, 00:50:00):

```c
for(i=0; i<n; i++){
    for(j=0; j<n; j++){
        T[i][j]=A[j][i];
    }
}
```

Sonra `A` ile `T` hücre hücre karşılaştırılır. Matris simetrikse her hücrede aynı değer olur. Farklı her hücre `flip`'i bir artırır. `flip` döngüden önce sıfırlanmalıdır; derste bu atama sonradan eklendi.

```c
flip = 0;
for(i=0; i<n; i++){
    for(j=0; j<n; j++){
        if(T[i][j] != A[i][j]){
            flip ++;
        }
    }
}
printf("Degisiklik yapmam gereken minimum eleman sayisi %d :" , flip/2);
```

(ekrandan, 00:55:00)

### 3.4 Neden `flip/2`

Asistan sonucun neden ikiye bölündüğünü sordu. Bir öğrencinin cevabı doğruydu: farklı olan iki elemandan yalnız birini değiştirmek yeter. $A_{ij} \neq A_{ji}$ ise karşılaştırma döngüsü bu çifti hem $(i,j)$ hücresinde hem $(j,i)$ hücresinde sayar. Simetri için ikisinden birini değiştirmek yeterli olduğundan en az değişiklik sayısı toplamın yarısıdır. Köşegendeki elemanlar ($i = j$) her zaman kendileriyle eşleştiği için hiç sayılmaz.

Program bir başka matrisle çalıştırıldı. Asistan çıktıda $(0,1)$ ile $(1,0)$ hücrelerinin farklı olduğunu, köşegendeki elemanların aynı kaldığını ve bir çiftin daha farklı olduğunu gösterdi; sonuç 2 değişiklikti.

<!-- BELİRSİZ: İkinci çalıştırmada girilen matrisin değerleri karede görünmedi. -->

### 3.5 İkinci çözüm: transpoz olmadan

Asistan, burada aslında gereksiz bir işlem yapıldığını sordu (yazdırmadan söz etmediğini de belirtti). Bir öğrenci transpozu almak yerine `A[i][j]` ile `A[j][i]`'nin doğrudan karşılaştırılabileceğini söyledi. Asistan bunu onayladı: transpoz için yeniden iç içe bir `for` yapmak hem fazladan işlem gücü harcar hem de ikinci bir matris için bellek kaplar.

Transpoz döngüsü yorum satırına alındı (ekrandan, 00:55:00) ve karşılaştırma şöyle değiştirildi:

```c
flip = 0;
for(i=0; i<n; i++){
    for(j=0; j<n; j++){
        if(A[i][j] != A[j][i]){
            flip ++;
        }
    }
}
```

Program aynı matrisle tekrar çalıştırıldı ve aynı iki hücrenin değiştirilmesi gerektiği görüldü.

Her iki sürüm scratchpad'de `gcc -Wall` ile derlendi (ikinci sürüm yalnız kullanılmayan `T` için uyarı verdi). Yukarıdaki 1 1 0 / 1 0 0 / 1 1 1 matrisiyle ikisi de 2 sonucunu verdi: $(0,2)$–$(2,0)$ çifti (0 ve 1) ile $(1,2)$–$(2,1)$ çifti (0 ve 1) farklıdır, $(0,1)$–$(1,0)$ çifti ise eşittir.

> **Ek bilgi (derste anlatılmadı):** Karşılaştırma yalnız köşegenin üstündeki hücrelerde (`j = i+1`'den başlayarak) yapılırsa her çift bir kez sayılır ve ikiye bölmeye gerek kalmaz. Bu, karşılaştırma sayısını da yaklaşık yarıya indirir.

## 4. Diziyi sıralama ve her elemanın tekrar sayısı

### 4.1 Problem

Kullanıcıdan bir dizi boyutu alınır, sonra bu boyutta dizinin elemanları istenir. Dizi sıralanır ve dizideki her elemanın kaç kez geçtiği ekrana yazdırılır. Asistan bunu bir sınav sorusu değil, birlikte çözülen bir örnek olarak sundu.

### 4.2 Girdi ve yazdırma

Değişkenler: `int i, j, n; int dizi[MAX]; int temp; int count;`. `MAX` 100 olarak tanımlıdır. `temp` sıralamada yer değiştirme için, `count` tekrar sayısı için kullanılır (ekrandan, 01:10:00).

```c
printf("Dizi boyutunu giriniz : \n");
scanf("%d", &n);

for(i=0; i<n; i++){
    printf("Dizinin %d. elemanını giriniz : ", i+1 );
    scanf("%d", &dizi[i]);
}

for (i=0; i<n; i++){
    printf("%d ", dizi[i]);
}
```

İlk çalıştırmada program boyutu sormadan kapandı; asistan hatalı yazılan satırı düzeltti.

### 4.3 Sıralama

Asistan öğrencilere sıralama algoritmasının nasıl çalıştığını sordu, cevap gelmeyince yazarak anlattı. İç döngünün `0`'dan değil `i+1`'den başladığını belirtti (ekrandan, 01:20:00):

```c
//Bubble Sort
for(i=0; i<n; i++){
    for(j= i+1; j<n; j++){
        if(dizi[i]>dizi[j]){
            temp = dizi[i];
            dizi[i]= dizi[j];
            dizi[j] = temp;
        }
    }
}
```

Anlatıma göre iki eleman karşılaştırılır; ilki büyükse (örneğin 5 ile 3) yerleri değiştirilir, değilse (3 ile 5) bir şey yapılmaz. Yer değiştirme için üçüncü bir değişken (`temp`) gerekir.

5 3 7 8 10 14 1 9 6 20 dizisi girildi; sıralı hali 1 3 5 6 7 8 9 10 14 20 olarak yazdırıldı (ekrandan, 01:15:00).

> **Ders sonrası not:** Kodda "Bubble Sort" diye adlandırılan yöntem, `dizi[i]`'yi kendisinden sonraki bütün elemanlarla karşılaştırıp küçük olanı `i`. konuma getirir; bu yönteme genelde değiştirerek sıralama (exchange sort) denir. Asistanın sözlü anlatımı ise ("5 ile 3'ü karşılaştırdı, sonra 5 ile 7'yi...", her elemanın yanındakiyle karşılaştırılması) asıl kabarcık sıralamasını (bubble sort) tarif eder. Bu derste yazılan kodda ilk dış adımda `dizi[0]` sırayla 3, 7, 8, ... ile karşılaştırılır. İki yöntem de diziyi doğru sıralar; kod derlenip yukarıdaki girdiyle denendi ve aynı sıralı dizi elde edildi.

> **Ek bilgi (derste anlatılmadı):** Asıl kabarcık sıralamasında iç döngü komşu elemanları karşılaştırır: `for(i=0;i<n-1;i++) for(j=0;j<n-1-i;j++) if(dizi[j]>dizi[j+1])` ise `dizi[j]` ile `dizi[j+1]` yer değiştirir. Her dış adımda kalan en büyük eleman sona "kabarcık gibi" çıkar.

Asistan, sıralama algoritmalarının ilk görüşte anlaşılmayabileceğini, bunları kağıt üzerinde adım adım izleyerek ve kendi başına yeniden yazarak çalışmak gerektiğini söyledi.

### 4.4 İlk deneme: iç içe iki `for` ile saymak

Asistan, bir elemanın kaç kez geçtiğini bulmak için ilk akla gelenin iç içe iki `for` olduğunu söyledi ve bunu yazdı: her `dizi[i]` için bütün dizi (`j = 0..n-1`) taranır, eşit olanlar sayılır ve sonuç yazdırılır. Öğrencilere bunun doğru çalışıp çalışmayacağını sordu.

Bir öğrenci iki hata buldu: `printf` içinde `count` yerine başka bir değişken adı yazılmıştı ve sayaç her döngüden sonra sıfırlanmıyordu. Sıfırlama dış `for`'un içine taşındı. Program 2 2 2 3 3 4 4 6 6 7 dizisiyle çalıştırıldı ve şu çıktı alındı (ekrandan, 01:25:00):

```text
2 dizi icerisinde 4 kadar tekrar ediyor .
2 dizi icerisinde 4 kadar tekrar ediyor .
2 dizi icerisinde 4 kadar tekrar ediyor .
3 dizi icerisinde 3 kadar tekrar ediyor .
3 dizi icerisinde 3 kadar tekrar ediyor .
4 dizi icerisinde 3 kadar tekrar ediyor .
4 dizi icerisinde 3 kadar tekrar ediyor .
6 dizi icerisinde 3 kadar tekrar ediyor .
6 dizi icerisinde 3 kadar tekrar ediyor .
7 dizi icerisinde 2 kadar tekrar ediyor .
```

İki sorun görülür. Birincisi, aynı sayı her geçtiği yerde tekrar yazdırılır. İkincisi, değerler bir fazladır (7 için 2, 2 için 4). Asistan bunun büyük olasılıkla `count`'un yazdırılırken bir artırılmasından kaynaklandığını söyledi: `j = 0..n-1` taraması elemanın kendisini de saydığı için üstüne `+1` eklemek bir fazla verir.

### 4.5 Doğru çözüm: önce öncekilere bak

Asistan aynı sayının yeniden yazdırılmasını önlemek için şu fikri anlattı: bir sayıyı yazdırmadan önce o sayının daha önceki indislerde geçip geçmediğine bakılır. Örneğin sıralı dizide 3, 5, 6 değerleri arasında 3. indisteki 6'ya gelindiğinde, 0, 1, 2. indislerde 6 olup olmadığı kontrol edilir. Daha önce geçtiyse o sayı zaten sayılmış ve yazdırılmıştır. Geçmediyse kendisinden sonraki indislerde kaç kez geçtiği sayılır ve sonuç bir kez yazdırılır (ekrandan, 01:35:00):

```c
for( i= 0; i<n; i++){

    count = 0;

    for (j=0; j<i; j++){
        if(dizi[i] == dizi[j]){
            count ++;
        }
    }

    if(count == 0){
        for( j= i +1 ; j<n; j++){
            if(dizi[i]==dizi[j]){
                count++;
            }
        }
        printf(" %d sayisi dizi icerisinde %d  kadar tekrar etmektedir \n", dizi[i], count+1);
    }
}
```

`count+1` burada doğrudur, çünkü ikinci döngü yalnız sonraki elemanları sayar; `+1` elemanın kendisidir. Ekrandaki ilk yazımda `printf` içinde sayaç farklı bir adla yazılmıştı; asistan bunu fark edip `count` olarak düzeltti. Yazdırmanın `if(count == 0)` bloğunun içinde olması önemlidir: dışarıda olsaydı aynı sayı için birden çok satır yazılırdı.

12 12 12 6 6 6 7 7 8 8 dizisiyle çalıştırıldığında her sayı için bir satır yazıldı: 6 için 3, 7 için 2, 8 için 2, 12 için 3. Kodun tamamı scratchpad'de `gcc -Wall` ile derlenip bu girdiyle ve 2 2 2 3 3 4 4 6 6 7 dizisiyle denendi; sırasıyla 6:3, 7:2, 8:2, 12:3 ve 2:3, 3:2, 4:2, 6:2, 7:1 sonuçları alındı.

> **Ek bilgi (derste anlatılmadı):** "Önce öncekilere bak" yöntemi dizinin sıralı olmasına bağlı değildir; sırasız bir dizide de her sayıyı ilk geçtiği yerde bir kez yazdırır. Sıralama, çıktının küçükten büyüğe düzenli görünmesini sağlar.

### 4.6 Öğrencinin önerisi: aynı elemanları atlamak

**Soru:** Sıralı dizide `count` yazdırıldıktan sonra `i = i + count - 1` yapılırsa, aynı elemanlar atlanıp bir sonraki farklı elemana geçilemez mi? Örneğin ilk üç eleman aynıysa sayaç 3 olur, `i` iki artar, `for`'un artırmasıyla da dördüncü elemana geçilir.

**Cevap:** Asistan bunun bazı örneklerde çalışabileceğini ama her durumda doğru çalışmayabileceğini, çünkü elemanın hem öncesine hem sonrasına bakmak gerektiğini söyledi ve öğrenciye kendisinin denemesini önerdi.

> **Ders sonrası not:** Dizi sıralı olduğu için aynı değerler yan yana durur. Sayaç 1'den başlatılıp yalnız sonraki elemanlar sayılırsa bu atlama doğru çalışır: her değer grubunun ilk elemanında sayılır ve `i` grubun son elemanına taşınır. Bu yöntem 2 2 2 3 3 4 4 6 6 7 dizisiyle derlenip denendi ve her sayı için bir kez doğru tekrar sayısı yazıldı. Sırasız dizide ise doğru çalışmaz.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:16:16; kod ekrandan, 00:25:00): Kullanıcıdan bir kelime alan ve bu kelimeyi reklam tabelası gibi döndüren bir program yazın: her adımda ilk harf sona gelsin, diğer harfler bir indis kaysın ve her adım yazdırılsın. Kelime ilk haline dönünce kullanıcıya devam edip etmeyeceğini sorun; cevap `E` ya da `e` ise yeni kelime isteyin. Döngüler `do-while` ile yazılsın.

> **Çözüm:** Bölüm 2.4'teki kod. "muhendislik" için 11 adımda `u h e n d i s l i k m` ... `m u h e n d i s l i k` çıktısı oluşur.

**Soru 2** (ekrandan, 00:35:00): $N \times N$ boyutlu ikili bir matrisin ana köşegenine göre simetrik olması için gereken en az değişiklik sayısını bulan programı yazın.

> **Çözüm:** Bölüm 3.3 ve 3.5'teki kodlar. Farklı $(i,j)$ hücreleri sayılır, sonuç `flip/2` olarak yazdırılır.

**Soru 3** (derste sözlü, 00:46:58): Transpozu alırken `T[i][j]`'ye `A`'nın hangi elemanı atanmalıdır?

> **Çözüm:** `T[i][j] = A[j][i];` (satır ve sütun indisleri yer değiştirir).

**Soru 4** (derste sözlü, 00:50:21): Sonuç yazdırılırken neden `flip/2` kullanıldı?

> **Çözüm:** Farklı her çift $(i,j)$ ve $(j,i)$ olarak iki kez sayılır; simetri için ikisinden birini değiştirmek yeterlidir.

**Soru 5** (derste sözlü, 00:53:30): Bu çözümde yapılmasa da olacak işlem hangisidir?

> **Çözüm:** Transpozu ayrı bir matrise almak. Doğrudan `A[i][j] != A[j][i]` karşılaştırması yapılırsa fazladan iç içe döngüye ve ikinci matrise gerek kalmaz.

**Soru 6** (derste sözlü, 01:03:52): Kullanıcıdan dizi boyutunu ve elemanlarını alın, diziyi sıralayın ve dizideki her elemanın kaç kez geçtiğini yazdırın.

> **Çözüm:** Bölüm 4.3 ve 4.5'teki kodlar.

**Soru 7** (derste sözlü, 01:21:25): Her eleman için bütün diziyi tarayıp eşit olanları sayan ve sonucu yazdıran iç içe iki `for` istenen çıktıyı verir mi?

> **Çözüm:** Hayır. Aynı sayı her geçtiği yerde yeniden yazdırılır (Bölüm 4.4'teki çıktı). Çözüm, sayıyı yalnız ilk geçtiği yerde, daha önceki indislerde yoksa saymak ve yazdırmaktır (Bölüm 4.5).

## Dersin Toparlaması

Bu oturumda dizi ve matris işlemleri üç problem üzerinde canlı kodlama ile çalışıldı. Kayan yazı probleminde dizinin uzunluğu `'\0'` sonlandırıcısına kadar sayılarak bulundu, dizi geçici bir değişken yardımıyla bir sola döndürüldü ve bütün döngüler `do-while` ile kuruldu. Simetrik matris probleminde $A_{ij} = A_{ji}$ tanımından hareket edildi; önce transpoz ayrı bir matrise alındı, sonra bu adımın gereksiz olduğu görülüp karşılaştırma doğrudan yapıldı ve neden ikiye bölündüğü tartışıldı. Son örnekte dizi sıralandı. İlk akla gelen iç içe iki `for` ile saymanın aynı sayıyı tekrar tekrar yazdırdığı gösterildi; bunun yerine "önce öncekilere bak, yoksa sonrakileri say" yöntemiyle her sayı bir kez yazdırıldı.

Asistan, ilerideki uygulamalarda derste işlenen konulara paralel olarak, örneğin karakter dizileriyle ilgili örneklerin de çözüleceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
