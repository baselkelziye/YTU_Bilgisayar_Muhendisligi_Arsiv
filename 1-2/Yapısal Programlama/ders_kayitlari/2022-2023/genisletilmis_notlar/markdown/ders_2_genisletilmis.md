# Ders 2 Genişletilmiş Notu: Çok Boyutlu Dizilerde İşaretçi Aritmetiği, Dinamik Matris Yönetimi ve Komut Satırı Argümanları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tek ve Çok Boyutlu Dizilerde İşaretçi Aritmetiği
- 2. İşaretçi Döndüren Fonksiyonlar ve Değişken Ömrü
- 3. İki Boyutlu Dinamik Dizi Oluşturma
- 4. Bellek Düzeni ve Serbest Bırakma
- 5. Dinamik Bellek Nerede Kullanılır?
- 6. Dinamik Diziyle Sıralama Örneği
- 7. Modüler Matris Çarpımı Tasarımı
- 8. Karakter Matrisi ve Dizgi İşlemleri
- 9. En Büyük Elemanın Adresini Döndüren Fonksiyon
- 10. Matris Erişim Biçimlerinin Denkliği
- 11. realloc ile Matrisi Büyütme
- 12. Fonksiyonlar: Argüman Aktarımı, Bildirim ve Tanım
- 13. Komut Satırı Argümanları ve Girdi/Çıktı Yönlendirme
- Örnek Sorular

## 1. Tek ve Çok Boyutlu Dizilerde İşaretçi Aritmetiği

Önceki derste işaretçiler, işaretçilerin fonksiyonlarla kullanımı, dinamik bellek yönetimi ve tek boyutlu dizilerde işaretçi aritmetiği konuşulmuştu. Bu ders aynı mantığı çok boyutlu dizilere taşıyarak başladı.

### 1.1 Tek boyutlu dizide hatırlatma

`char c[10];` gibi bir dizide dizinin adı zaten bir adrestir, ilk elemanın adresidir. Ayrı bir işaretçi istenirse `char *pc;` tanımlanır ve iki yoldan biriyle dizinin başı atanır (ekrandan, 00:30:00):

```c
pc = &c[0];
pc = c;
```

Bir döngüde `c[i]` ile `*(c+i)` aynı değeri verir: "c'nin i kadar uzağındaki adrese git, oradaki değeri al". Klavyeden değer okurken adres gerekir; o zaman `&c[i]` ile `(c+i)` denktir. Değer gerekiyorsa (`printf`) başta `*` vardır, adres gerekiyorsa (`scanf`) `*` kaldırılır.

### 1.2 İki boyutlu dizi bellekte nasıl durur?

Dizi ister sabit uzunluklu olsun ister `malloc` ile açılmış olsun, adres hesabı aynıdır. Hoca kara tahtaya bir matris çizdi: satırlar 0, 1, 2, ..., m; sütunlar 0, 1, 2, ..., N (ekrandan, 00:25:00). Her satır aslında N elemanlı bir dizidir. Bir dizinin ilk elemanının adresi bilinirse diğer elemanlarına ulaşılabilir. O halde her satırın ilk elemanının adresi bilinirse bütün matrise ulaşılır.

Tahtadaki örnek `int M[5][8]` içindi. Satır başlarının adresleri A, B, C, D, E diye adlandırıldı ve bunlar 5 elemanlı bir işaretçi dizisinde tutuldu:

```c
int M[5][8];
int *pM[5];   /* pM[0]=A, pM[1]=B, pM[2]=C, pM[3]=D, pM[4]=E */
int **pMM;    /* pM dizisinin başlangıç adresi */
```

A'ya 3 eklenirse ilk satırın 3 indisli elemanına, B'ye 5 eklenirse ikinci satırın 5 indisli elemanına gidilir. `pM` dizisinin elemanları işaretçi olduğundan bu dizinin başlangıç adresini tutmak için çift işaretçi (`int **`) gerekir. `pMM+2` işaretçi dizisinde 2 indisli hücreyi gösterir; `*(pMM+2)` bu hücredeki değeri, yani C adresini verir. `*(pMM+2)+3` o satırda 3 indisli elemanın adresidir; başına bir `*` daha konunca bu elemanın değeri elde edilir.

### 1.3 Slayttaki gösterim

Slaytta `int ar[5][3];` için şu dönüşüm verildi (ekrandan, 00:30:00):

| Gösterim | Anlamı |
|---|---|
| `ar[1][2]` | dizi referansı |
| `*(ar[1]+2)` | böyle yorumlanır |
| `*(*(ar+1)+2)` | sonra böyle açılır |

Önce satır numarası kadar ilerlenir, oradaki adres alınır, sonra sütun numarası kadar ilerlenir. Dıştaki `*` değerdir; kaldırılırsa adres elde edilir. Hoca bir `int array[5][8]` için `array+8` gibi bir örnekle de "taban adrese 8 eleman eklemek bir sonraki satırın başına götürür" sezgisini verdi.

`char x[3][4][5];` üç elemanlı, her elemanı 4 elemanlı, her elemanı 5 elemanlı dizilerden oluşan bir dizidir. Burada `x` üçüncü dereceden bir işaretçi gibi davranır: önce satır, sonra sütun, sonra üçüncü boyuttaki numaraya ulaşılıp değere erişilir.

## 2. İşaretçi Döndüren Fonksiyonlar ve Değişken Ömrü

Hoca hem fonksiyonları hem `malloc`'u pekiştirmek için Dev-C++'ta küçük bir örnek yazdı.

### 2.1 Değer döndüren fonksiyon

```c
int f(){
    int x=6;
    return x; //deep copy
}
```

(ekrandan, 00:40:00)

Burada `x`'in değeri birebir kopyalanır (derinlemesine kopyalama). Fonksiyon kapanıp `x` yok olsa da kopyası çağıran tarafta durduğu için kayıp olmaz. Hoca derslerde değer kopyalamayı az yapın dediklerini, ama burada başka çare olmadığını söyledi: `x`'in adresi gönderilseydi fonksiyon bitince bu değişken yaşamayacağı için adres güvenilir olmazdı.

### 2.2 Yerel değişkenin adresini döndüren fonksiyon

```c
int* g(){
    int *p;
    int x=7;
    int dizi[5];
    return &dizi[4];
}
```

(ekrandan, 00:35:00)

`int*` döndüren bir fonksiyonda `return p;`, `return &x;`, `return dizi;` ya da `return &dizi[4];` yazmak gramer olarak doğrudur, çünkü hepsi `int*` türündedir. `return *p;` ise uygun değildir: `int` değer döndürülmüş olur, derleyici cast olmadan dönüşüm yapıldığını söyleyerek uyarır.

Ama bunların hepsi otomatik (auto) değişkenlerdir, sabit ömürlü değildir. Fonksiyon bitince yok olurlar; "bunlardan hayır beklemeyeceksiniz". Örneğin fonksiyon içinde tanımlanan bir dizinin en büyük elemanının adresini döndürmek gramer olarak doğru, anlam olarak yanlıştır; çağıran tarafa dönüldüğünde dizi büyük ihtimalle yaşamıyor olur. Derleyici bunu `[Warning] function returns address of local variable [-Wreturn-local-addr]` ile bildirir (ekrandan, 00:45:00).

### 2.3 malloc ile açılan diziyi döndüren fonksiyon

Değişkenin geçici olmaması için dizi `malloc` ile açılır. `malloc` varsayılan olarak `void*` döndürdüğünden `int*`'a cast edilir. Hoca fonksiyonu `h` diye adlandırdı; dizinin dördüncü elemanının adresini döndürüyordu. Altyazıdan kurulan biçimi şöyledir (fonksiyonun gövdesi karede görünmedi; gcc ile derlendi):

```c
int* h(){
    int *dizi = (int*) malloc(5*sizeof(int));
    return &dizi[4];
}
```

Bu yazımda dizi fonksiyon bitince de yaşar; hem gramer hem anlam olarak doğrudur. Amaca uygun bir kullanım, dizinin en büyük elemanını bulup onun adresini döndürmektir. Çağrı `p = h();` biçimindedir; `int` alan bir değişkene (`a = f()` gibi) atanamaz.

### 2.4 Fonksiyon çağrısına atama yapmak

Hoca şunu sordu: `f() = 5;` gibi bir şey olur mu? Bir öğrenci olmaması gerektiğini söyledi. `f` bir `int` döndürür; çağrı 6 gibi bir sayıya dönüşür ve ifade `3 = 5` gibi bir anlama gelir. Bir sayıya değer atanamaz, bu yüzden geçersizdir (ekrandan, 00:40:00):

```c
//    f() = 5;  // 3 = 5 ,illegal
```

C öğretilirken "fonksiyon çağrısının soluna atama yapılmaz" denir, ama bu her zaman doğru değildir. `h` bir adres döndürdüğü için şu geçerlidir (ekrandan, 00:45:00):

```c
*h() = 5;
p = h();
printf("%d ",*p);
```

Önce fonksiyon çağrılır, bir adres döner, o adresteki değere 5 yazılır. Ancak derste ekranda 5 görülmedi, büyük bir sayı görüldü. Hoca nedenini buldu: `h` ikinci kez çağrılınca yeniden `malloc` yapılır, yeni bir bellek bölgesi oluşur; `p` artık 5 yazılmayan yeni dizinin dördüncü elemanını gösterir. Önce `p = h();` deyip sonra `*p = 5;` yazınca 5 görüldü. `*h() = 5;` bu iki satırın tek satırlık hâlidir. Altyazıdan kurulan tam program gcc ile derlenip çalıştırıldı ve `5` yazdı:

```c
#include <stdio.h>
#include <stdlib.h>
int* h(){
    int *dizi = (int*) malloc(5*sizeof(int));
    return &dizi[4];
}
int main(){
    int *p;
    *h() = 5;      /* ilk dizinin 4. elemanına 5 yazılır */
    p = h();       /* yeni bir dizi açılır */
    *p = 5;
    printf("%d ", *p);
    return 0;
}
```

> **Ek bilgi (derste anlatılmadı):** Bu örnekte `h` her çağrıldığında açılan dizi hiç `free` edilmez; gerçek bir programda bu bellek sızıntısıdır. Ayrıca `malloc` ile açılan yerin içeriği başlangıçta belirsizdir; hocanın gördüğü "büyük değer" bundan kaynaklanır.

## 3. İki Boyutlu Dinamik Dizi Oluşturma

### 3.1 Mantık

Satır sayısı M, sütun sayısı N artık program çalışırken kullanıcıdan alınabilir. Arka planda yapılan şey N elemanlı M tane dizi oluşturmaktır. Bu dizilerin başlangıç adreslerini tutmak için ayrı bir işaretçi dizisi gerekir; bu dizinin başlangıç adresi de çift işaretçide tutulur (ekrandan, 00:50:00). Hoca tahtada M satırın başında birer `*` (birinci dereceden işaretçi), bunları tutan diziyi de `**` ile `Matris` olarak çizdi.

### 3.2 Kod

Ekrandaki ilk kısım (ekrandan, 00:55:00):

```c
int M, N;
int **matris;
int i;

printf("Satir ve sutun sayisi gir");
scanf("%d %d",&M, &N);

matris = (int**) malloc(sizeof(int*)*M);
for(i=0;i<M;i++){
    matris[i] = (int*) malloc(sizeof(int)*N);
    if(matris[i] == NULL ) {
        printf ...
```

`sizeof(int*)` kullanılır, çünkü bu dizi değer değil adres tutar. Hoca önceki dersi hatırlattı: işaretçinin boyutu ile `int`'in boyutu farklı olabilir ve makineye göre değişir; karakter işaretçisi de olsa, tamsayı işaretçisi de olsa aynıdır. `malloc` `void*` döndürür; adreslerin adresini tutacağı için sonuç `int**`'a cast edilir.

Bu satırda işleçlerin çalışma sırası:

1. `malloc`'un çalışması için parantez içi hesaplanır; önce `sizeof(int*)` değerlendirilir.
2. Bu değer çarpma işleciyle M ile çarpılır.
3. `malloc` bellekten o kadar yer getirir (`void*`).
4. Sonuç `(int**)` ile dönüştürülür.
5. Atama işleciyle `matris` değişkeninde saklanır.

İlk `malloc` yalnız işaretçi dizisini oluşturur; değerleri tutacak asıl yerler henüz yoktur. Bunlar döngüyle her satır için `sizeof(int)*N` kadar açılır ve `int*`'a cast edilir. `matris[0]` aynı zamanda matrisin `[0][0]` elemanının adresidir.

Her `malloc`'tan sonra `NULL` kontrolü yapılabilir: `matris == NULL` ya da `matris[i] == NULL` ise "Hata" yazılıp program `return 1;` ile kapatılır. Hoca bunları güvenli oluşturma için önerdi.

### 3.3 Kullanım

Oluşturulan matris normal matristen farksız kullanılır: `matris[i][j] = 5;`. Aynı şey işaretçi aritmetiğiyle `*(*(matris+i)+j) = 5;` diye yazılır. Parantez işleç önceliği için şarttır: parantezsiz `*matris+i` yazılırsa `*` toplamadan önce çalışır; i'inci satıra gidilmez, ilk satırın adresine i eklenir.

`*(matris+i)` i'inci satırın adres değeridir; ikinci dereceden işaretçiden birinci dereceden işaretçiye düşülmüş olur. Buna `j` eklenir, i'inci satırdaki j'inci elemana gidilir; değere erişmek için başına `*` konur. Hoca yazdırmayı da işaretçiyle yaptı, her satırdan sonra `\n` koydu. `stdlib.h` eklenmediğinde `malloc` bulunamayabileceğini ve `j` tanımlanmadığı için hata alındığını gördü; düzeltilince 3x7'lik bir matris sorunsuz oluşturuldu (ekrandan, 01:00:00).

Altyazıdan tamamlanan tam program gcc ile derlendi ve `3 7` girdisiyle her satırda yedi tane 5 yazdı:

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

> **Hocanın vurgusu:** Çok yapılan bir hata, hem işaretçi dizisi hem satırlar için `sizeof(int*)` yazmaktır. Derleyici hata vermez, çünkü ikisi de yalnız bir sayıdır; fazladan yer ayrılmış olur. Bu mantık hatasıdır ve kâğıt üzerinde de bilgisayarda da kabul edilmez.

## 4. Bellek Düzeni ve Serbest Bırakma

### 4.1 Bellek sızıntısı

Bütün işlemler bittikten sonra, `return 0;`'dan önce, artık kullanılmayacak yer `free` ile sisteme iade edilmelidir. İade edilmezse bellek sızıntısı (memory leak) oluşur; bunun için tespit araçları vardır. Bellek verimsiz kullanılır, çöp oluşur. Hoca, bilgisayarda hiçbir şey yapılmazken bile belleğin zamanla dolmasını; tarayıcılar ve dikkatsiz yazılmış kodlar yüzünden oluşan sızıntılarla açıkladı. `malloc` ya da `calloc` ile alınan yer mutlaka iade edilmelidir.

Tek boyutlu dizide `int *dizi = (int*) malloc(sizeof(int)*n);` için iade `free(dizi);` ile yapılır.

### 4.2 Heap ve stack

`int *dizi = malloc(5*sizeof(int));` satırı için hoca bir bellek çizimi yaptı (ekrandan, 01:15:00). Programa ayrılan bellekte heap ve stack bölgeleri vardır. Heap 0'ıncı adresten yukarı doğru, stack en üst adresten aşağı doğru dolar. `malloc` heap'te 5 elemanlık bir yer verir; bu yerin başlangıç adresi (örneğin 100) stack'teki `dizi` değişkeninde tutulur. Yani dinamik açılan bir dizi stack'te bir hücre, heap'te istenen eleman sayısı kadar yer kaplar.

Matriste de durum aynıdır. `matris` stack'te tek bir hücredir. İlk `malloc` heap'te M elemanlık bir işaretçi dizisi açar. Döngüde i=0 iken N elemanlık bir yer açılır ve adresi (A) işaretçi dizisinin ilk hücresine yazılır; i=1 iken başka bir N elemanlık yer açılır (B), böyle devam eder.

### 4.3 İki boyutlu dizinin iadesi

Serbest bırakma oluşturmanın simetriğidir. Önce gerçekten değer tutan satırlar, sonra işaretçi dizisi bırakılır:

```c
for(i=0;i<M;i++)
    free(matris[i]);
free(matris);
```

`free(matris[i])` yeri boşaltmaz; orayı başkasının kullanabileceği hâle getirir. Satırlar bırakılırken işaretçi dizisindeki A, B gibi adresler yerinde durur. Son olarak `free(matris)` işaretçi dizisinin yerini bırakır. Bu işleme deallocation denir.

Hoca üç boyutlu dizi için aynı mantığı kurmayı çalışma ödevi olarak bıraktı.

## 5. Dinamik Bellek Nerede Kullanılır?

Dinamik bellek yalnız satır ve sütun sayısını kullanıcıdan almak için kullanılmaz. Hoca masaüstüne bir ekran görüntüsü kaydedip çift tıkladı. Önce resmi açacak program açılır, o program dosyayı açar. Program resmin kaç piksel olduğunu önceden bilmez; bu bilgi dosyanın öz niteliklerinden (çözünürlük, bit sayısı) okunur. Sonra bellekte, örneğin 800 çarpı 400 küsur çarpı 32 bitlik yer açılır. "İşte o malloc."

Müzik dosyasının uzunluğu da önceden bilinemez. Word belgesindeki karakter sayısı da sayılamaz; arkadaki motor karakter sayısına ve başka niteliklere göre sürekli yer ayırır. Yani M ve N her zaman `scanf` ile alınmaz; dosyanın içinden gelir, sonra yer açılır, sonra ekrana gösterilir.

## 6. Dinamik Diziyle Sıralama Örneği

Hoca paylaştığı örnek kodlardan `DynamicSorting.c` dosyasını açtı (ekrandan, 01:25:00):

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
    printf("\nSirali dizi ");
    printList(p,n);
    ...
    free(p);
```

`printList` diziyi `printf("%5d ",*(list+i));` ile, yani işaretçi aritmetiğiyle yazar (ekrandan, 01:25:00).

**Soru:** `scanf("%d", p+i);` satırında neden `&` yok? **Cevap:** `p+i` zaten bir adrestir. `&p` yazılırsa adresin adresine gidilir; ayrılan yere değil başka bir bellek bölgesine yazılmaya çalışılır ve hata çıkabilir. Hoca bunu denedi: 3 sayı girildi ama "Girilen dizi" doğru yazılmadı, çünkü okunan değerler başka bir yere yazılmıştı. Az veriyle program çökmedi, ama çok veriyle çökebilirdi.

Seçmeli sıralama (selection sort) her adımda dizinin kalan kısmındaki en küçük elemanı bulup başa yazar. Bunun için yardımcı bir fonksiyon (`getPositionOfMin` gibi) dizi, eleman sayısı ve aramaya başlanacak konumu alır. İlk turda n elemana, sonra n-1, sonra n-2 elemana bakılır. En küçük elemanın indisi bulunur ve `i`'inci eleman ile takas edilir. Takasta değerler birebir kopyalanır; burada değer kopyalamak zorunludur. Bu fonksiyonlarda ölen bir değişken yoktur; dizi `main`'de `malloc` ile açılmıştır.

Hoca sıralama fonksiyonunun içinde diziyi yazdırmayı tercih etmediklerini, bağımlılığı (coupling) artırdığını söyledi; yazdırmak gerekiyorsa yazdırma fonksiyonu sonra ayrıca çağrılır.

Ardından kabarcık sıralama (bubble sort) eklendi (ekrandan, 01:30:00):

```c
printf("\nGirilen dizi ");
printList(p,n);
selectionSort(p,n);
printf("\nSirali dizi v1 ");
printList(p,n);
bubbleSort(p,n);
printf("\nSirali dizi v2 ");
printList(p,n);

free(p);
printf("\n");
system("PAUSE");
return 0;
```

`malloc` ile açılmış dizi normal diziden farklı kullanılmaz. Kabarcık sıralama ikili karşılaştırma yapar; dizi zaten sıralıysa yalnız bir kontrolden geçer. Burada zaten sıralanmış dizi tekrar sıralandığı için anlamı az, ama işleyiş görülmüş olur.

`system("PAUSE")` bir sistem çağrısıdır; program akışını durdurur ve "devam etmek için bir tuşa basın" mesajını gösterir. Linux'ta çalışmayabilir; yerine `getchar()` gibi bir fonksiyon kullanılabilir.

## 7. Modüler Matris Çarpımı Tasarımı

### 7.1 Problem

Hoca bunu öğrencilere ödev olarak bıraktı ve yalnız prototiplerini yazdı. Kullanıcıdan m x n'lik ve k x l'lik iki matrisin boyutları alınır. Çarpılabilmeleri için n ile k eşit olmalıdır. Üç matris için yer açılır, ilk iki matrise değer girilir, çarpım hesaplanır ve sonuç yazdırılır.

Boyutlar `main`'de tanımlanır, çünkü diğer fonksiyonlara oradan parametre gönderilir. Yanlış boyut girilirse işlem tekrarlanır; en az bir kez yapılması gerektiği için `do-while` kullanılır ve `n != k` olduğu sürece döner. İstenirse ekran `system("cls")` ile temizlenir.

### 7.2 Prototipler

Matrisleri oluşturma kodu üç kez kopyalanmaz; `allocateMatrix` diye bir fonksiyon yazılır. Ekrandaki çağrılar (ekrandan, 01:40:00):

```c
m2 = allocateMatrix(k,l);
m3 = allocateMatrix(m,l);
fillMatrix(m1,m,n);
fillMatrix(m2,k,l);
multiplyMatrices_v1(m1,m2,m3,m,n,k,l);
```

**Soru:** `allocateMatrix` fonksiyonunun prototipi nasıl yazılır? Bir öğrenci `void` olacağını söyledi. **Cevap:** `void` olmaz; fonksiyon bir değer döndürüyor, `void` olursa `return` ile değer döndüremez. `m1` `int**` türünde olduğundan fonksiyon da `int**` döndürmelidir. Parametreler işaretçi değil, düz tamsayı değerlerdir:

```c
int** allocateMatrix(int m, int n){

    return NULL;
}
```

(ekrandan, 01:40:00)

**Soru:** `fillMatrix` fonksiyonunun parametreleri hepsi `int` olur mu? **Cevap:** `m1` bir tamsayı değil, `int**`'dır. Fonksiyon değer döndürmediği için `void`'dir: `void fillMatrix(int **m1, int m, int n)`. Fonksiyonun içinde kullanıcıdan `scanf` ile değer okunur; ekrandaki yorum "read data from user by scanf() or by getting from other sources" idi (ekrandan, 01:45:00).

### 7.3 Çarpma fonksiyonunun iki sürümü

Birinci sürümde sonuç matrisi `main`'de `allocateMatrix(m,l)` ile açılır ve parametre olarak verilir: `int**` m1, m2, m3 ile m, n, k, l tamsayıları. İkinci sürümde m3 `main`'de açılmaz, yalnız bir işaretçi olarak durur; fonksiyon içeride yer açıp doldurur ve adresi döndürür (ekrandan, 01:45:00):

```c
int** multiplyMatrices_v2(int** m1,int** m2,int m,int n,int k,int l){
    int **matrix = allocateMatrix(m,l);
    /* matrix mulpt */
    return matrix;
}
```

Çağrısı `m3 = multiplyMatrices_v2(m1,m2,m,n,k,l);` olur. Biri daha az parametre gönderir, öteki fonksiyon çağrısı sayısını azaltır; ikisi tam bir ödünleşimdir (trade-off). Sınavda verilen çağrı biçimine uygun gerçekleme yazılmalıdır.

### 7.4 Diğer fonksiyonlar

`printMatrix(m1,m,n)`, `printMatrix(m2,k,l)` ve çarpımdan sonra `printMatrix(m3,m,l)` çağrılır. En son her matris `freeMatrix` ile bırakılır, sonra `return 0;`.

Her fonksiyon tek iş yapar: `allocateMatrix` yalnız yer açar ("hazır açmışken veri de alalım" denmez), `fillMatrix` (ya da `getMatrixValues`) yalnız veri okur, `printMatrix` yalnız yazar. Hoca yazdırmanın illa `printf` demek olmadığını, kullanıcı arayüzüne veri vermek olduğunu, bir dosyaya yazmanın da bir "print" sayıldığını söyledi.

**Soru:** `allocateMatrix` içinde oluşturulan matrise `printMatrix` sorunsuz erişebilir mi? **Cevap:** Erişir. Matrisler dinamik bellekle oluşturuldu; program kapanana ya da `free` edilene kadar yaşarlar. Normal (yerel) dizi kullanılsaydı alt program kapanınca dizi geçersiz olurdu; ikinci matris açılırken birincinin üzerine yazılabilirdi. Hem modüler hem verimli bir kod için burada dinamik bellek kullanmak zorunludur.

> **Ders sonrası not:** Hoca `malloc` ile açılan değişkenlere "fixed duration" dedi. C standardında bunların ömrü büyük olasılıkla "allocated storage duration" diye adlandırılır; anlamı hocanın söylediğiyle aynıdır: `free` edilene ya da program bitene kadar yaşarlar.

> **Hocanın vurgusu:** Bu kodları ezberlemeye çalışmayın. Mantığını oturtursanız, "şuna çevirin" denen bir varyasyonu gözünüz kapalı yazarsınız; ezber burada yetmez.

## 8. Karakter Matrisi ve Dizgi İşlemleri

Hoca `StringMatrixOps.c` örneğini açtı ve bunun benzerinin geçmiş bir sınav sorusu olduğunu söyledi (ekrandan, 01:50:00):

```c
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
```

`ROWS` tanımı karede görünen kısmın üstündeydi; altyazıya göre 3'tür. Dizgilerde atama işleci kullanılamaz; satırlara `strcpy` ile kopyalanır.

Hoca satırların bellekte heap'te ardışık durduğunu çizdi ve `\n`'nin 6 karakterin ardından nereye yazıldığını anlattı (ekrandan, 01:55:00). <!-- BELİRSİZ: Hoca altıncı karakterden sonraki \n'nin bir sonraki satırın başına taşıp üzerine yazıldığını anlattı; ancak karede COLS 64 tanımlı ve her satır ayrı calloc ile açılıyor, bu durumda taşma olmaz. Anlatım büyük olasılıkla dizinin tek parça ve satır başına 6 sütunlu olduğu bir varyasyona aitti. -->

> **Ders sonrası not:** Hoca `\n` karakterinin sayısal değeri için "37 miydi?" diye sordu. `\n` (satır sonu) ASCII'de 10'dur.

Sonra `bp = text[0]; mp = text[1];` atandı. `text[0]` bir dizinin elemanı gibi değil bir adres gibi düşünülmelidir: ilk satırın ilk elemanının adresi. `mp` ise ikinci satırın başını gösterir.

- `printf("%s", mp);` ikinci satırın tamamını, `6789AB` yazar.
- `printf("%s", mp+1);` `mp` ikinci satırın başıdır; buna 1 eklemek bir sonraki satıra değil, bir sonraki karaktere (7'nin adresine) götürür. Çıktı `789AB` olur.
- `printf("%s", mp+2);` `89AB` yazar.

> **Hocanın vurgusu:** Sık yapılan hata, `mp+1`'in bir sonraki satırı (`CDEFGH`) vereceğini sanmaktır. `mp` birinci dereceden işaretçidir, ona eklenen sayı karakter karakter ilerler.

`printf("%s", text)` hatalıdır: `text` çift işaretçidir, doğrudan değer tutmaz; içindeki adresi dizgiye çevirmeye çalışır. `printf("%s", *text)` ise sorunsuzdur: `*text` ilk satırın adresidir, ilk satır yazılır. `printf("%s", **text)` yazılırsa `**text` bir karakterdir ('0'); program bu değeri adres sanıp oraya erişmeye çalışır ve çöker. Hoca bunu denedi, program çöktü.

`%c` ile tek karakter, `%s` ile verilen adresten `\0`'a kadar bütün karakterler yazılır. Örneğin `bp+2` adresindeki karakter `%c` ile yazılınca `2` görülür (gcc ile denendi).

Bu kısmın küçük bir sürümü gcc ile derlenip çalıştırıldı; `mp`, `mp+1`, `mp+2` sırasıyla `6789AB`, `789AB`, `89AB`, `*text` ise `012345` yazdı.

## 9. En Büyük Elemanın Adresini Döndüren Fonksiyon

Arada hoca öğrencilerin dikkatini iki kodda bir hata olup olmadığına çekti. İlk kod (ekrandan, 02:15:00):

```c
/* 10prg07.c:  geri donus degeri gosterici olan fonksiyon */

#include <stdio.h>

double* maxAdr(double a[], int boyut){
  double  ebd =  a[0];
  double *eba = &a[0];
  int i;
  for(i=1; i<boyut; i++){
    if(a[i]>ebd){
      ebd =  a[i]; // en büyük deger
      eba = &a[i]; // en büyük adres
    }
  }
  return eba;
}

int main()
{
  double x[6] = {1.1, 3.3, 7.1, 5.4, 0.2, -1.5};
  double *p;
  int k;
  // indis, dizi ve adresini ekrana bas
  for(k=0; k<6; k++){
    printf("%d %lf %p\n", k, x[k], &x[k]);
  }

  p = maxAdr(x,6);

  printf("En büyük deger: %lf\n", *p);
  printf("En büyük adres: %p \n",  p);
  printf("En büyük konum: %d \n",  int(p-&x[0]));

  return 0;
}
```

En büyük eleman ya değer üzerinden ya adresi üzerinden bulunur. Adres bilinirse değer de bilinir. Dizi `double` olduğu için fonksiyon `double*` döndürür. Program çalıştırıldı; en büyük değer 7.1 çıktı. Bu hâliyle kodda sorun yoktur.

`p - &x[0]` işaretçi farkıdır: en büyük elemanın adresinden ilk elemanın adresi çıkarılınca bayt farkı değil, aradaki eleman sayısı, yani indis kalır. Buradaki sonuç 2'dir (gcc ile doğrulandı).

> **Ders sonrası not:** Hoca, `int` dizide adreslerin 4'er 4'er, "float" dizide 8'er 8'er artacağını söyledi. `float` genelde 4, `double` 8 bayttır; buradaki dizi `double` olduğu için adresler büyük olasılıkla 8'er bayt artar (gcc çıktısında da öyle). Ayrıca dosya `main.cpp` olarak açılmıştı; `int(p-&x[0])` C++ biçimli bir dönüşümdür, C'de `(int)(p-&x[0])` yazılmalıdır.

**Soru:** Dizi `main`'de değil de `maxAdr` fonksiyonunun içinde tanımlansaydı ne olurdu? **Cevap:** Fonksiyon yine en büyük elemanı bulur; ama dönen adresin yaşama garantisi yoktur. Sabit dizi stack'te saklanır; fonksiyon bitince ölü kabul edilir. Değeri (`double`) döndürmek sorun olmazdı, ama adres döndürülüyorsa o adrese sonra erişebilmek için yer stack'te değil heap'te olmalıdır. İlk hâlinde sorun yok, ikinci hâlinde sorun vardır.

## 10. Matris Erişim Biçimlerinin Denkliği

Hoca bir metin dosyasında matris erişiminin farklı yazımlarını gösterdi (ekrandan, 02:20:00):

```text
matrix[0][0] = *(*(matrix))
matrix[i][j] = *((*(matrix)) + (i * COLS + j))
matrix[i][j] = *(*(matrix + i) + j)
matrix[i][j] = *(matrix[i] + j)
matrix[i][j] = (*(matrix + i))[j]
&matrix[i][j] = ((*(matrix)) + (i * COLS + j)) =(*(matrix + i) + j)
```

Operatör önceliği bilinirse bunların hepsi rahatça çözülür. `[0][0]` elemanına erişmek bir değer erişimidir. `scanf` için adres gerekiyorsa dıştaki `*` kaldırılır.

İkinci satırda `*(matrix)` sıfırıncı satırın adresidir. `COLS` büyük harfle yazıldığı için makro gibi düşünülür; bir satırdaki eleman sayısıdır (N). Bu adrese `i * COLS + j` eklenir. i=0 için yalnız j kadar ilerlenir. i=3 için önce 3N eleman ilerlenir (N tanesi ilk satır, N tanesi ikinci, N tanesi üçüncü), yani üçüncü satıra gelinir; sonra j kadar daha ilerlenir.

`matrix[i]` bir adrestir; ona j eklenir, başına `*` konunca değere ulaşılır. `matrix + i` işaretçi dizisinde i'inci hücreyi gösterir; onun değeri (`*(matrix+i)`) i'inci satırın başlangıç adresidir; `[j]` ile o satırdaki j'inci elemanın değeri alınır (ekrandan, 02:25:00).

> **Ders sonrası not:** `*((*(matrix)) + (i * COLS + j))` formülü yalnız bütün elemanlar bellekte tek parça ve ardışık duruyorsa doğrudur (örneğin `int a[R][COLS]` gibi sabit bir dizide ya da tek bir `malloc` ile açılmış blokta). Her satırı ayrı `malloc` ile açılan bir matriste satırlar ardışık olmayabilir; orada `*(*(matrix+i)+j)` kullanılmalıdır.

> **Ders sonrası not:** Hoca `(*(matrix + i))[j]` biçiminin başına `&` koymanın tanımsız olabileceğini, emin olmadığını söyledi. `&(*(matrix + i))[j]` geçerli bir ifadedir ve `*(matrix + i) + j` ile aynı adresi verir.

## 11. realloc ile Matrisi Büyütme

Hoca bir örnek kurdu: matrisin boyutları iki katına çıkacak; örneğin bir fotoğrafın boyutu ikiye katlanacak. Eski değerler korunup yeni yere taşınmalıdır. Bunun için `realloc` kullanılır (ekrandan, 02:30:00):

```c
#include <stdio.h>
#include <stdlib.h>

int main(){
    int m=4, n = 6;
    int i;
    int **matrix = (int**) malloc(sizeof(int*)*m);
    int **tmp;
    for(i=0;i<m;i++){
        matrix[i] = (int*) malloc(sizeof(int)*n);
    }

    m = 2*m;
    n = 2*n;
    tmp = (int**) realloc(matrix,sizeof(int*)*m);
    if(tmp)
    return 0;
}
```

`realloc`'a önce mevcut yer, sonra yeni boyut verilir. Yer açabilirse yeni yeri döndürür; açamayabilir de. Bu yüzden önceki derste olduğu gibi sonuç geçici bir değişkene alınır: `tmp` `NULL` değilse `matrix = tmp;` yapılır. Satır sayısı arttığı için önce işaretçi dizisi büyütülür. Sonra döngüyle her satır `realloc(matrix[i], sizeof(int)*n)` ile büyütülür, sonuç ikinci bir geçici işaretçiye (`tmp2`, birinci dereceden işaretçi) alınır, `NULL` değilse `matrix[i] = tmp2;` yapılır. `realloc` gerekirse değerleri yeni yere kendisi taşır.

<!-- BELİRSİZ: Satırları büyüten döngünün sınırı ve kodun tamamı karede görünmedi. -->

> **Ders sonrası not:** İşaretçi dizisi büyütüldükten sonra eklenen yeni satır hücreleri (eski m'den yeni m'ye kadar) başlangıçta belirsiz değerler tutar. Bunlara doğrudan `realloc` uygulanamaz; ya `malloc` ile yer açılmalı ya da önce `NULL` yapılmalıdır (`realloc(NULL, boyut)` `malloc` gibi davranır). Aşağıdaki sürüm bu şekilde yazıldı, gcc ile derlenip çalıştırıldı ve eski değerlerin korunduğu görüldü (derste bu biçimde yazılmadı):

```c
#include <stdio.h>
#include <stdlib.h>
int main(){
    int m=4, n=6, eskiM, i, j;
    int **matrix = (int**) malloc(sizeof(int*)*m);
    int **tmp; int *tmp2;
    for(i=0;i<m;i++){
        matrix[i] = (int*) malloc(sizeof(int)*n);
        for(j=0;j<n;j++) matrix[i][j] = i*10+j;
    }
    eskiM = m;
    m = 2*m;
    n = 2*n;
    tmp = (int**) realloc(matrix, sizeof(int*)*m);
    if(tmp == NULL) return 1;
    matrix = tmp;
    for(i=eskiM;i<m;i++) matrix[i] = NULL;  /* yeni satirlar */
    for(i=0;i<m;i++){
        tmp2 = (int*) realloc(matrix[i], sizeof(int)*n);
        if(tmp2 == NULL) return 1;
        matrix[i] = tmp2;
    }
    printf("%d %d\n", matrix[3][5], matrix[0][1]);  /* 35 1 */
    for(i=0;i<m;i++) free(matrix[i]);
    free(matrix);
    return 0;
}
```

Hoca iki çalışma sorusu bıraktı: üç boyutlu dizi için `malloc` ve `realloc` yazmak; `realloc` kullanmadan, `malloc` ya da `calloc` ile 10 elemanlı bir diziyi 20 elemana genişletmek.

## 12. Fonksiyonlar: Argüman Aktarımı, Bildirim ve Tanım

### 12.1 Argüman ve parametre

Bu kısım çoğunlukla hatırlatmaydı. Fonksiyon çağrısında gönderilen `x`, `y`, `3` gibi şeyler argümandır; argümanlar aktarılır (pass). Fonksiyonun tanımında `void f(int x, int y, int z)` gibi yazılanlar parametredir; parametreler alınır.

Değerle aktarımda (call by value) orijinaller etkilenmez. Slayttaki örnekte 3 ve 5 gönderilir; fonksiyon içinde 3'e 5 eklenir ve 8 yazılır, ama `main`'e dönülünce değişken hâlâ 3'tür. İşaretçiyle aktarımda fonksiyon içinde 8 olur, dışarıdaki değişken de 8 olur.

### 12.2 Bildirim, tanım ve çağrı

Slaytta (ekrandan, 02:35:00):

- Definition: fonksiyonun ne yaptığını, argümanlarının sayısını ve türünü tanımlar.
- Function Call: fonksiyonu çağırır; program akışı çağrılan fonksiyona atlar, fonksiyon dönünce çağrının hemen sonrasından devam eder.

Fonksiyon içinden fonksiyon çağrılabilir. Çağrıya bakılarak tanım, tanıma bakılarak çağrı tahmin edilebilir; ikisi uyumlu olmak zorundadır. Hoca Python'la karşılaştırdı: Python'da argümanlar sırasız yazılacaksa `a=5, b=8` gibi adla verilebilir; C'de böyle bir şey yoktur, fonksiyon nasıl tanımlandıysa öyle çağrılır.

Prototiplerde parametre almadığını söylemek için `void` yazılabilir ya da parantez boş bırakılabilir. `extern` bildirimi fonksiyonun başka bir yerde tanımlandığını söyler. Tanım, fonksiyonun içeriğinin birebir algoritmik olarak yazılmasıdır.

Slayttaki faktöriyel örneği için hoca, faktöriyelin çok hızlı büyüdüğünü ve `int` sınırlarını aşarsa farklı sonuç görülebileceğini söyledi. `printf` de bir fonksiyondur; önce biçim dizgisi, gerekirse ek parametreler verilir. İlk çalışan fonksiyon `main`'dir.

### 12.3 Dizilerin aktarılması ve dizi döndürme

Dizi demek işaretçi demektir; fonksiyon içinde diziye yapılan değişiklik çağıran tarafa yansır. Dizinin tek bir elemanı gönderilirse bu işaretçi olmayabilir. C'de bir dizi doğrudan `return` edilemez; ancak dinamik bellekle açılan dizinin adresi döndürülebilir.

Slayttaki birleştirme örneğinde iki sabit dizinin boyutlarının toplamı kadar yer açılır. Yer varsa önce birinci dizi kopyalanır, sonra ikinci dizi kalan yere kopyalanır; ikinci döngüde `i` yeniden ilklendirilmez, kaldığı yerden `size1 + size2`'ye kadar devam eder. Birleştirilmiş dizinin işaretçisi döndürülür. `main` (ekrandan, 02:40:00):

```c
int main() {
    int arr1[] = {1,5,7,19}, arr2[] = {2,6,8,11,28};
    int *ptrM = concatArraysV1(
        arr1, SIZE_OF_ARRAY(arr1), arr2, SIZE_OF_ARRAY(arr2));
    printf("Array 1 is:\t");
    printArray(arr1, SIZE_OF_ARRAY(arr1));
    printf("Array 2 is:\t");
    printArray(arr2, SIZE_OF_ARRAY(arr2));
    printf("Array 3 is:\t");
    printArray(ptrM, SIZE_OF_ARRAY(arr1)+SIZE_OF_ARRAY(arr2));
    free(ptrM);
    return(0);
}
```

Dizi boyutları yukarıdaki `SIZE_OF_ARRAY` makrosuyla otomatik bulunur. Üçüncü dizi dinamik oluşturulduğu için sonunda `free` edilir.

Slayttaki ikinci sürümde (`concatArraysV2`) çağıran taraf birleştirilmiş diziyi boş bir dizi olarak parametre verir. Hoca bunun Java ve C# usulü olduğunu söyledi: o dillerde `new` ile bellek yönetimini dil kendisi yapar. C'de bu şekilde verilen dizi sabit uzunluklu olur (örneğin 4+5 için baştan sabit bir boyut), sonradan genişletilemez; tam bir dinamiklik örneği değildir. Bu yüzden birinci sürüm tercih edilir.

Hoca, bundan sonra örneklerin `int` yerine kişi, polinom gibi yapılar (structure) üzerinden düşünüleceğini söyledi.

## 13. Komut Satırı Argümanları ve Girdi/Çıktı Yönlendirme

### 13.1 argc ve argv

`main` fonksiyonu dışarıdan parametre alabilir. Bunun için iki parametre kullanılır: argüman sayısı (`int argc`, argument counter) ve karakter işaretçisi dizisi (`char *argv[]`, argument vector). Hoca programı derleyip komut isteminde `S3` diye çalıştırdı, sonra `S3 abc 123 xyz` gibi argümanlarla çağırdı. Argüman sayısı 4 çıktı: ilki programın kendi adı, diğer üçü verilen argümanlar. Argümanlar boşlukla ayrılır ve sırası önemlidir. Her biri ayrı bir dizgidir; ne girilirse girilsin varsayılan olarak dizgi gelir.

Ekrandaki kod (ekrandan, 02:50:00):

```c
#include <stdio.h>
#include <stdlib.h>

int main(int argc, char *argv[]){
    printf("Deneme");
    printf("\nArguman Sayisi=%d",argc);
    int i=0;
    for(i=0;i<argc;i++){
        printf("%s\n",argv[i]);
    }

    printf("%d",atoi(argv[1])+3);
    printf("%d",atoi(argv[0])+3);
```

### 13.2 atoi ve atof

Gelen sayı matematiksel olarak kullanılacaksa dönüştürülmelidir. Burada cast işleci kullanılamaz; `atoi` (dizgiden tamsayıya) ve `atof` (dizgiden ondalıklıya) fonksiyonları kullanılır. `S3 123` ile çalıştırınca `atoi(argv[1])+3` 126 verdi. `argv[0]` program adıdır ve sayıya çevrilemez; hoca burada hata beklediğini söyledi, ama `atoi` çevrilemeyen dizgi için 0 döndürür ve sonuç 3 çıktı. Üçüncü argüman olarak `abc` verilince de sonuç yine 3 oldu: anlamsız ama hatasız. `atof(argv[0])+3` `%f` ile 3.000000 yazar.

Bu davranış gcc ile denendi: `./args 123 abc` için çıktılar sırasıyla `126`, `3.000000`, `3` oldu.

Dev-C++'ta argümanlar menüden de verilebilir; o zaman `argv[0]` programın tam (mutlak) yoludur. Windows'ta `S3.exe` diye uzantıyla da çağrılabilir. Komut satırı argümanları programı koşullara ya da bayraklara göre farklı çalıştırmak için kullanılır; örneğin `dir /w` dosyaları sütunlar hâlinde, `dir /p` sayfa sayfa listeler. En az üç argüman gerekiyorsa `if(argc < 3)` ile kontrol yapılır.

### 13.3 Girdi ve çıktı yönlendirme

Bu, derleme değil işletim sistemi özelliğidir. `S3 1 2 3 > a.txt` yazılınca `printf` çıktıları ekrana değil, programın çalıştırıldığı yerdeki `a.txt` dosyasına yazılır. `<` ile bir dosya programın girdisi yapılır: `S3 < input.txt > a.txt` ile `scanf` değerleri `input.txt`'den okunur, çıktı `a.txt`'ye gider (ekrandan, 02:55:00). Hoca ilk denemede `scanf` satırı eklenmiş kodu derlemeyi unuttuğu için farklı çıktı gördü; yeniden derleyince doğru sonuç geldi.

Bu yöntemle matris boyutları ve değerleri her seferinde elle girilmez; bir kez dosyaya yazılır, girdi oradan alınır, çıktı başka bir dosyaya yönlendirilir. Çıktı dosyası beklenen çıktı dosyasıyla bir karşılaştırma komutuyla karakter karakter karşılaştırılabilir.

**Soru:** Program her çalıştığında `a.txt` güncelleniyor; çıktıları farklı dosyalarda nasıl saklayabiliriz? **Cevap:** Komut satırında her seferinde farklı ad verilir (`b.txt`, `c.txt`); aynı ad verilirse üzerine yazılır.

**Soru:** Dosyanın sonuna eklemesi nasıl sağlanır? **Cevap:** Hoca bu dosyaya yazanın program değil işletim sistemi olduğunu, eklemek için bir bayrak olup olmadığını bilmediğini, olmayabileceğini ve araştıracağını söyledi.

> **Ders sonrası not:** Hoca append yolunu bilmediğini söyledi. Windows komut isteminde de Linux kabuğunda da `>>` işleci çıktıyı dosyanın sonuna ekler: `S3 1 2 3 >> a.txt`.

## Örnek Sorular

### Soru 1 (ekrandan, 00:40:00 ve 00:45:00)

`int f()` bir tamsayı, `int* h()` ise `malloc` ile açılmış bir dizinin dördüncü elemanının adresini döndürüyor. `f() = 5;` ve `*h() = 5;` satırları geçerli midir?

> **Çözüm:** `f() = 5;` geçersizdir; `f()` bir sayıya dönüşür ve `3 = 5` gibi bir sayıya atama olur. `*h() = 5;` geçerlidir; `h()` bir adres döndürür, `*` o adresteki değere 5 yazar.

### Soru 2 (derste sözlü, 01:35:07)

`m1 = allocateMatrix(m,n);` çağrısına uygun prototipi yazınız.

> **Çözüm:** `int** allocateMatrix(int m, int n);` Fonksiyon `int**` döndürür; `m` ve `n` düz tamsayıdır.

### Soru 3 (derste sözlü, 01:37:08)

`fillMatrix(m1,m,n);` çağrısına uygun prototipi yazınız.

> **Çözüm:** `void fillMatrix(int **m1, int m, int n);` Fonksiyon değer döndürmez; ilk parametre bir tamsayı değil `int**`'dır.

### Soru 4 (derste sözlü, 01:47:34)

`allocateMatrix` içinde `malloc` ile oluşturulan bir matrise `printMatrix` fonksiyonu sorunsuz erişebilir mi?

> **Çözüm:** Evet. `malloc` ile açılan yer `free` edilene ya da program bitene kadar yaşar.

### Soru 5 (ekrandan, 02:15:00)

Bölüm 9'daki `maxAdr` kodunda bir hata var mı? Dizi `main` yerine `maxAdr` fonksiyonunun içinde tanımlanıp yalnız adres döndürülseydi ne olurdu?

> **Çözüm:** İlk hâliyle mantıksal bir sorun yoktur; en büyük değer 7.1, konumu 2'dir. Dizi fonksiyonun içinde yerel tanımlanırsa fonksiyon bitince stack'teki dizi geçersiz olur; döndürülen adres artık güvenilir bir yeri göstermez.

### Soru 6 (derste sözlü, 01:24:29)

`p` `malloc` ile açılmış bir `int` dizisinin işaretçisiyken `scanf("%d", p+i);` satırında neden `&` kullanılmaz?

> **Çözüm:** `p+i` zaten i'inci elemanın adresidir. `&` eklemek adresin adresini verir ve okunan değer ayrılan yere değil başka bir bellek bölgesine yazılır.

### Soru 7 (derste sözlü, 01:30:31; ödev olarak verildi)

Kullanıcıdan m x n'lik ve k x l'lik iki matrisin boyutlarını alan, n ile k eşit olana kadar tekrar soran, `allocateMatrix`, `fillMatrix`, `multiplyMatrices_v2`, `printMatrix` ve `freeMatrix` fonksiyonlarıyla iki matrisi çarpan programı yazınız.

> **Çözüm (derste verilmedi):** Aşağıdaki program gcc ile derlendi. `2 3 3 2` boyutları ve `1 2 3 4 5 6`, `7 8 9 10 11 12` değerleriyle sonuç `58 64 / 139 154` çıktı; python (numpy) ile de doğrulandı.

```c
#include <stdio.h>
#include <stdlib.h>

int** allocateMatrix(int m, int n){
    int i;
    int **mat = (int**) malloc(sizeof(int*)*m);
    if(mat == NULL) return NULL;
    for(i=0;i<m;i++){
        mat[i] = (int*) malloc(sizeof(int)*n);
        if(mat[i] == NULL) return NULL;
    }
    return mat;
}
void fillMatrix(int **m1, int m, int n){
    int i, j;
    for(i=0;i<m;i++)
        for(j=0;j<n;j++)
            scanf("%d", &m1[i][j]);
}
void printMatrix(int **m1, int m, int n){
    int i, j;
    for(i=0;i<m;i++){
        for(j=0;j<n;j++) printf("%d ", m1[i][j]);
        printf("\n");
    }
}
int** multiplyMatrices_v2(int **m1, int **m2, int m, int n, int k, int l){
    int i, j, t;
    int **matrix = allocateMatrix(m, l);
    if(matrix == NULL) return NULL;
    for(i=0;i<m;i++)
        for(j=0;j<l;j++){
            matrix[i][j] = 0;
            for(t=0;t<n;t++) matrix[i][j] += m1[i][t]*m2[t][j];
        }
    return matrix;
}
void freeMatrix(int **m1, int m){
    int i;
    for(i=0;i<m;i++) free(m1[i]);
    free(m1);
}
int main(){
    int m, n, k, l;
    int **m1, **m2, **m3;
    do{
        printf("m n k l: ");
        scanf("%d %d %d %d", &m, &n, &k, &l);
    } while(n != k);
    m1 = allocateMatrix(m, n);
    m2 = allocateMatrix(k, l);
    fillMatrix(m1, m, n);
    fillMatrix(m2, k, l);
    m3 = multiplyMatrices_v2(m1, m2, m, n, k, l);
    printMatrix(m3, m, l);
    freeMatrix(m1, m); freeMatrix(m2, k); freeMatrix(m3, m);
    return 0;
}
```

### Soru 8 (derste sözlü, 02:31:59; çalışma sorusu)

10 elemanlı, değerleri girilmiş dinamik bir diziyi `realloc` kullanmadan, `malloc` ya da `calloc` ile 20 elemana genişletiniz.

> **Çözüm (derste verilmedi):** Yeni boyutta yer açılır, eski elemanlar kopyalanır, eski yer `free` edilir ve işaretçi yeni yere yönlendirilir. Program gcc ile derlendi; çıktı `1 2 ... 10` ve ardından 10 tane `0` oldu.

```c
#include <stdio.h>
#include <stdlib.h>
int main(){
    int i, n = 10;
    int *dizi = (int*) malloc(n*sizeof(int));
    int *yeni;
    if(dizi == NULL) return 1;
    for(i=0;i<n;i++) dizi[i] = i+1;
    yeni = (int*) calloc(2*n, sizeof(int));
    if(yeni == NULL) return 1;
    for(i=0;i<n;i++) yeni[i] = dizi[i];
    free(dizi);
    dizi = yeni;
    n = 2*n;
    for(i=0;i<n;i++) printf("%d ", dizi[i]);
    printf("\n");
    free(dizi);
    return 0;
}
```

### Soru 9 (ekrandan, 01:50:00)

Bölüm 8'deki karakter matrisinde `mp = text[1]` iken `printf("%s", mp+1)` ne yazar? `printf("%s", **text)` ne olur?

> **Çözüm:** `mp+1` ikinci satırın ikinci karakterinin adresidir; `789AB` yazar (bir sonraki satıra geçmez). `**text` bir karakterdir ('0'); `%s` bunu adres olarak kullanmaya çalışır ve program çöker.

## Dersin Toparlaması

Bu derste işaretçi aritmetiği çok boyutlu dizilere taşındı. Bir matris, satır başlarının adreslerini tutan bir işaretçi dizisi ile bu dizinin başını tutan bir çift işaretçi olarak düşünüldü. Bu modelden yola çıkarak iki boyutlu dinamik dizi `malloc` ile oluşturuldu, `matris[i][j]` ve `*(*(matris+i)+j)` gibi denk biçimlerle kullanıldı, oluşturmanın tersi sırayla `free` edildi ve `realloc` ile büyütüldü. İşaretçi döndüren fonksiyonlarda değişken ömrünün önemi görüldü: yerel değişkenin adresi döndürülmez, heap'te açılan yerin adresi güvenle döndürülür. Matris çarpımı için modüler bir program iskeleti kuruldu; karakter matrisi ve en büyük elemanın adresini bulan örneklerle işaretçi aritmetiği pekiştirildi.

Dersin sonunda komut satırı argümanları (`argc`, `argv`, `atoi`, `atof`) ve işletim sisteminin girdi/çıktı yönlendirmesi (`<`, `>`) gösterildi. Hoca, temel programlama konularının burada bittiğini, sonraki derslerden itibaren yapılar (structure) ve dosya işlemlerine geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
