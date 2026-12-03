# Ders 3 Çalışma Özeti

## Genel Konular

- Değer ile ve adres ile parametre aktarımı (tekrar)
  - `void f1(int a){ a++; }` fonksiyonuna `f1(a);` ile değişkenin kendisi değil değeri (örnekte 3) gider; fonksiyonun içinde yeni bir yerel `a` oluşur, fonksiyon bitince `main` içindeki `a` yine 3'tür. Buna değer ile aktarım (pass by value) denir (ekrandan, 00:10:00).
  - `void f2(int *p){ *p = *p + 5; }` fonksiyonuna `f2(&a);` ile adres gönderilir. `p` içinde `a`'nın adresi durur; `*p` üzerinden yapılan değişiklik `main` içindeki `a`'yı 3'ten 8'e çıkarır (ekrandan, 00:10:00).
  - Hoca stack bölgesini kutularla çizdi: önce `main` çerçevesi (`a = 3`) açılır, fonksiyon çağrılınca üstüne fonksiyonun çerçevesi eklenir, fonksiyon bitince bu çerçeve geçerliliğini yitirir (içindeki değerler çöp olarak kalır).
  - Fonksiyon içinde `p = p + 1;` gibi bir işlem yalnız yerel işaretçiyi değiştirir, `a`'yı etkilemez.
  - Swap örneği: `void swap(int *x, int *y){ int t=0; t=*x; *x=*y; *y=t; }`; `main` içinde `x=4, y=8` için `swap(&x,&y);` çağrısından sonra `x=8, y=4` olur (ekrandan, 00:25:00).
- Dizilerin fonksiyonlara aktarılması
  - `int dizi[15];` ya da `float fdizi[10];` tanımında dizinin adı kendiliğinden bir işaretçi gibi davranır ve ilk elemanın (sıfırıncı elemanın) adresini tutar (ekrandan, 00:25:00).
  - `int dizi[15] = {0};` yazımı bütün elemanları sıfırlar; yazılmazsa çöp değerler kalır (ekrandan, 00:30:00).
  - `void f3(int dizi[15])` içinde `for(i=0;i<15;i++) dizi[i]=i;` çalıştırılınca orijinal dizi `0 1 2 ... 14` olur; dizi fonksiyonda kopyalanmadan doğrudan değiştirilir.
  - `void f4(int *d, int n)` ile `f4(dizi, 15);` çağrısında aynı iş yapılır; dizi adresi işaretçi parametreye gelir, `15` değeri ise `n`'ye kopyalanır. Döngüde `i+1` yazılınca dizi `1 2 ... 15` olur (ekrandan, 00:30:00).
  - Fonksiyon içinde elemana erişimin üç eşdeğer yazımı: `*d = i; d++;` ya da `*(d+i) = i;` ya da `d[i] = i;`.
  - `f4(dizi,15)`, `f4(&dizi[0],15)` ve `f4(&dizi,15)` çağrılarının üçü de aynı adresi gönderir; dizilerde `&dizi` işaretçinin işaretçisi anlamına gelmez (ekrandan, 00:30:00).
- Derin ve sığ kopyalama (deep / shallow copy)
  - Değer aktarımında değer ikinci kez bellekte tutulur: derin kopyalama (deep copy).
  - Adres aktarımında yalnız adres kopyalanır, veriye adres üzerinden erişilir: sığ (shallow) ya da gölge (shadow) kopyalama.
  - Bir milyon elemanlı diziyi fonksiyona değer olarak kopyalamak hem bellek israfı hem zaman maliyeti olurdu; bu yüzden C dizileri otomatik olarak adres ile aktarır.
- `&` ve `*` operatörlerinin iki anlamı
  - `&x` tekli (unary) adres operatörüdür; `3 & 8` ise ikili (binary) bit düzeyinde VE (bitwise AND) işlemidir (ekrandan, 00:30:00).
  - `*p` tekli içerik (dereference) operatörüdür; `3 * 8` ikili çarpma işlemidir.
  - `*&x` ifadesinde iki operatör birbirini götürür, sonuç `x`'tir.
- Kullanıcıdan dizi okuma, yazdırma ve sabit boyut sorunu
  - C'de değişkenler blok başında tanımlandığı için `int dizi[N];` yazılırsa `N` henüz okunmamış (çöp) olur. Çözüm olarak `#define MAX 100` ile en fazla 100 elemanlık yer ayrılıp `N` kadarı kullanılır (ekrandan, 00:45:00).
  - `void diziyeElemanOku(int *p, int N)` içinde okuma için üç doğru yazım: `scanf("%d",p); p++;`, `scanf("%d",&p[i]);` ve `scanf("%d",p+i);` (ekrandan, 02:35:00). `p+i` zaten adres olduğu için önüne `&` konmaz.
  - `void diziyiYazdir(char *mesaj, int d[], int N)` içinde `printf("%3d ", d[i]);` ya da `printf("%3d ", *(d+i));` kullanılır. Hoca `d` dizi olarak (`int d[]`) alınınca `*d` yazıp `d++` ile ilerlemeyi hata olarak işaretledi (ekrandan, 00:45:00).
  - Fonksiyon prototiplerinde parametre adları yazılmayabilir: `void diziyiYazdir(char *, int [], int);`
- Sıralama algoritmaları
  - Seçmeli sıralama (selection sort): kalan kısmın en küçüğü bulunup baştaki elemanla yer değiştirilir. `4 8 3 7 6 5` → `3 8 4 7 6 5` → `3 4 8 7 6 5` ... İç içe iki tam `for` döngüsüyle yaklaşık $n^2$ karşılaştırma yapar (ekrandan, 00:50:00).
  - Kabarcık sıralama (bubble sort): komşu elemanlar ikişer ikişer karşılaştırılır, sıra bozuksa yer değiştirilir. Her turun sonunda en büyük eleman en sona gider.
  - `4 8 3 7 6 5` için birinci tur: `4 3 8 7 6 5`, `4 3 7 8 6 5`, `4 3 7 6 8 5`, `4 3 7 6 5 8`. İkinci tur sonunda `3 4 6 5 7 8` olur (ekrandan, 00:50:00).
  - Bir turda hiç yer değiştirme yapılmazsa dizi sıralıdır ve algoritma durdurulur. Bunun için dışta `do-while`, içte `for` kullanıldı.
- Kabarcık sıralama kodu (ekrandan, 01:05:00)
  - `swap` bayrağı her tur başında 0 yapılır, yer değiştirme olursa 1 yapılır; `while(swap==1)` ile tur tekrarlanır.
  - İç döngü sınırı `i<N-1-j`'dir; her turdan sonra `j++` ile son eleman (yerine oturmuş olan) karşılaştırmadan çıkar. `j++` iç döngünün içine değil, tur bittikten sonra yazılmalıdır.
  - Adım sayacı `c` ile ölçüm: `5 4 3 2 1` dizisi ve `4 3 5 1 6` dizisi 11 adımda sıralandı; `j` sınırı kaldırılınca `4 3 5 1 6` için 17 adım gerekti.
  - Karşılaştırma işaretçi gösterimiyle de yazılabilir: `if(*(p+i) > *(p+i+1))` (ekrandan, 01:30:00).
  - Animasyon sitesinde insertion sort, bubble sort ve selection sort karşılaştırıldı: en hızlı insertion, sonra bubble, en yavaş selection sort bitti. Üçü de $n^2$ karmaşıklıktadır; $n \log n$ algoritmalar daha az işlem yapar.
- Karakter dizileri (string)
  - String, karakterlerden oluşan bir dizidir ve sonu `'\0'` (string sonu, null karakter) ile işaretlenir. Bellekte karakter sayısı + 1 yer kaplar. Her karakter 1 bayttır.
  - `char str[MAX];` en fazla `MAX-1` karakterlik bir string tutar. `char str1[] = "10 spaces";` ile boyut otomatik belirlenir (9 karakter + `'\0'` = 10) (ekrandan, 01:35:00).
  - `N = sizeof(str1)/sizeof(str1[0]);` dizinin eleman sayısını verir. Döngüde `printf("%p %c %d\n", &str1[i], str1[i], str1[i]);` ile her karakterin adresi, kendisi ve ASCII kodu yazdırıldı: `'1'` = 49, `'0'` = 48, boşluk = 32, son eleman 0 (`'\0'`). Adresler birer birer ilerler.
  - Küçük harf, büyük harften 32 fazladır (`'A'` = 65, `'a'` = 97).
  - `printf("%s", str1)` verilen adresten başlayıp `'\0'` görene kadar bütün karakterleri yazar. Stringin ortasına `\0` konursa `%s` orada durur, ama `sizeof` ile hesaplanan dizi boyutu bir artar. <!-- BELİRSİZ: \0'ın stringde tam olarak hangi konuma yazıldığı altyazıdan net değil; anlatıma göre "10 sp" kısmından sonra. -->
  - Uzunluk fonksiyonu: `int uzunluk(char *p){ int i=0; while(*(p+i)!='\0') i++; return i; }` (ekrandan, 01:40:00). `"Deneme-1"` için 8, `"10 spaces"` için 9 verdi; `string.h` içindeki `strlen` aynı sonucu verir. `'\0'` uzunluğa sayılmaz, ama yer kaplar.
- Büyük harfe çeviren fonksiyon
  - `void mutation(char *p)` her karakteri dolaşır, küçük harf aralığındaysa (`p[i]>=97` ve `p[i]<97+26`) `p[i] = p[i]-32;` ile büyük harfe çevirir (ekrandan, 01:55:00).
  - Fonksiyon string'in adresini aldığı için orijinal dizi değişir: `"10 spaces"` → `"10 SPACES"`. `97` yerine `'a'` yazılabilir (örtük tür dönüşümü).
- String sabitleri ve değiştirilemez bellek
  - `diziSirala("Deneme-1", ...)` ile bir string sabiti (literal) sıralanmaya çalışılınca hata alındı; `str1` gibi bir dizi verilince çalıştı.
  - `char *p = "deneme";` sabit string değiştirilemez (immutable) veri bölgesinde tutulur; `p[0]='D';` çalışma zamanında hata verir. `char a[] = "deneme";` ise stack'e kopyalanır ve `a[0]='D';` geçerlidir (ekrandan, 02:25:00).
  - `str1 = "20 spaces";` gibi bir diziye `=` ile string atamak C'de geçersizdir.
  - Adres çıktısında `i`, `p` ve `a`'nın adresleri stack'te birbirine yakın çıktı (`p` işaretçisi 8 bayt), `p`'nin gösterdiği string ise bambaşka bir adres aralığında çıktı.
  - Süreç bellek düzeni (process memory layout) görselinde stack, memory mapping, heap, BSS, data ve text bölgeleri gösterildi (ekrandan, 02:30:00).
- İki işaretçinin aynı yeri göstermesi (ekrandan, 02:00:00)
  - `char metin[10]="deneme"; char *pchar = metin;` sonrası `metin[0]='D';` ve `*pchar='Y';` değişiklikleri iki ifadeye de yansır: `Deneme Deneme`, sonra `Yeneme Yeneme`. Bu bir sığ kopyalamadır; `=` operatörü stringin kopyasını oluşturmaz.
  - `pchar` hiçbir yere atanmadan `%s` ile yazdırılırsa içindeki çöp adrese gidilir; program çökebilir (çalışma zamanı hatası), derleme zamanında hata yoktur.
  - Uzunluk hesaplarken hem `i` hem ayrı bir `u` sayacını artırmak gereksizdir; `i` zaten uzunluğu verir. İşaretçiyle: `while(*pchar!='\0'){ pchar++; u++; }` (ekrandan, 02:05:00).
  - Noktadan sonraki karakteri büyütme: `if(*pchar=='.'){ pchar+=2; *pchar-=32; }` (ekrandan, 02:10:00).
  - `for(i=0;i<strlen(str);i++)` yazımında `strlen` her kontrolde yeniden çağrılır; uzunluğu bir kez değişkene almak daha hızlıdır (derleyici optimizasyonu yoksa).
- Dinamik bellek ayırmaya giriş
  - `MAX` boyutlu sabit dizide `N < MAX` girilirse yer israf edilir, `N > MAX` girilirse dizinin dışına taşılır: çöp değerler görülür, sıralama bozulur, `N=1000` için işletim sistemi programı durdurdu. Bu yöntem yalnız `N <= MAX` için geçerlidir.
  - Çözüm, belleğin heap bölgesinden çalışma anında yer istemektir. Program işletim sistemine istekte (request) bulunur, yanıt (response) uygunsa (OK) yer verilir, değilse (not available) verilmez (ekrandan, 02:45:00).
  - `malloc(N byte)`: istenen bayt kadar yer ayırır, içinde çöp değerler olur. Bayt sayısı `N*sizeof(int)`, `N*sizeof(double)` ya da `N*sizeof(my_data)` diye hesaplanır.
  - `calloc(N, sizeof(int))`: iki parametre alır, ayırdığı yeri sıfırlar. `realloc(ptr, yeni_boyut)`: önceden ayrılmış yerin boyutunu değiştirir. `free(ptr)`: yeri işletim sistemine geri verir.
  - Bu fonksiyonlar için `#include <stdlib.h>` gerekir. `malloc` `void *` döndürür; hoca sonucun `(int*)` ile açıkça dönüştürülmesini istedi. Başarısız olursa `NULL` döner, bu kontrol edilmelidir (ekrandan, 02:55:00).
  - Stack'teki `int a[5]` ile heap'ten alınan dizinin adresleri bambaşka aralıklarda çıktı; ikisinde de `int` elemanlar 4'er bayt arayla dizildi.
- Diziyi fonksiyonda oluşturup döndürmek (ekrandan, 03:05:00)
  - `int* createArray(int N)` içinde `malloc` ile yer ayrılır, başarılıysa adres `return dizi;` ile döndürülür, `main` içinde `dizi = createArray(N);` ile alınır, iş bitince `free(dizi);` yapılır.
  - Fonksiyondaki yerel `dizi` işaretçisi stack'tedir ve fonksiyon bitince yok olur; heap'teki blok ise `free` edilene kadar yaşar. Stack'te yerel bir dizi oluşturup adresini döndürmek ise yanlıştır.
  - İşaretçi döndüren fonksiyonun prototipi yazılmalıdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Diziler fonksiyonlara otomatik olarak adres ile (sığ kopyalama) aktarılır; fonksiyonda yapılan değişiklik orijinal diziye yansır.
  - Tek bir değer kopyalanabilir, ama büyük bir diziyi kopyalamak bellek ve zaman israfıdır.
- İşaretçi gösterimi (`*(p+i)`, `p+i`) ile dizi gösterimi (`p[i]`, `&p[i]`) arasındaki eşdeğerlik.
  - Hoca bu yazımlara alışılması gerektiğini, sınavlarda bunlardan soru geleceğini söyledi.
- Sınavda "ekran çıktısı ne olur?" sorusunun tipik cevabı: atanmamış bir işaretçi yazdırılıyorsa sonuç belirsizdir, program çalışma zamanında çökebilir.
- `'\0'` karakteri stringin sonunu gösterir; o olmadan `%s` doğru çalışmaz.
- String sabitleri değiştirilemez; değiştirilecek string `char a[]` biçiminde tanımlanmalıdır.
- `malloc` dönüşü kullanılacak işaretçi türüne açıkça dönüştürülmeli ve `NULL` kontrolü yapılmalıdır; alınan yer `free` ile geri verilmelidir.
  - Sınavda sık sorulan kalıp: N elemanlı `int` (ya da `float`) dizi için yer açan ve adresini döndüren fonksiyon yazınız.

## Kısa Tekrar Notları

- Değer aktarımı orijinali değiştirmez, adres aktarımı (`f2(&a)`, `*p = ...`) değiştirir.
- Dizi adı = ilk elemanın adresi; `dizi`, `&dizi[0]` ve `&dizi` aynı adresi verir.
- `*d = i; d++;` ≡ `*(d+i) = i;` ≡ `d[i] = i;`
- `&x` adres, `a & b` bit VE; `*p` içerik, `a * b` çarpma; `*&x == x`.
- Selection sort körü körüne $n^2$ karşılaştırma yapar; bubble sort yer değiştirme olmayan turda durur.
- Bubble sort: dışta `do-while(swap==1)`, içte `for(i=0;i<N-1-j;i++)`, tur sonunda `j++`.
- String = `char` dizisi + `'\0'`; uzunluk `strlen` ile, `'\0'` sayılmaz.
- Küçük → büyük harf: `-32`.
- `char *p = "sabit";` değiştirilemez, `char a[] = "sabit";` değiştirilebilir.
- `pchar = metin;` kopya oluşturmaz, iki ad aynı yeri gösterir.
- Sabit diziyle `N > MAX` taşma ve çökme demektir; çözüm heap ve `malloc`.
- `malloc` (çöp değerli), `calloc` (sıfırlı, iki parametre), `realloc` (yeniden boyut), `free` (geri ver); `stdlib.h`.
- Heap'te ayrılan blok fonksiyon bitse de `free` edilene kadar yaşar.

## Detaylı Açıklamalar

- **Neden diziler adres ile aktarılır?** Tek bir `int` değişkeni fonksiyona kopyalamak ucuzdur, ama binlerce elemanlı bir diziyi her çağrıda kopyalamak ek bellek ve zaman ister. C bu yüzden dizinin adını ilk elemanın adresi olarak kullanır ve fonksiyona yalnız bu adresi gönderir. `void f3(int dizi[15])`, `void f3(int dizi[])` ve `void f3(int *dizi)` parametreleri aslında aynıdır. Derste `f4(int *d, int n)` örneği iki aktarım türünü birlikte gösterdi: dizi adres ile (sığ), `n` değer ile (derin) geldi. Dizinin boyutu fonksiyona ayrıca gönderilmelidir, çünkü işaretçi kaç elemanlık alan gösterdiğini bilmez.

- **Kabarcık sıralama kodu.** Derste yazılıp çalıştırılan sıralama fonksiyonu (ekrandan, 01:05:00 ve 01:30:00; tam program `gcc -Wall` ile derlenip `4 3 5 1 6` ve `5 4 3 2 1` girdileriyle denendi, iki girdi de 11 adımda sıralandı):

  ```c
  void diziSirala(int *p, int N){
      int i, t, j = 0, c = 1;
      int swap;
      do{
          swap = 0;
          for(i = 0; i < N-1-j; i++){
              c++;
              if(*(p+i) > *(p+i+1)){
                  t = p[i];
                  p[i] = p[i+1];
                  p[i+1] = t;
                  swap = 1;
              }
          }
          j++;
      }while(swap == 1);
      printf("Siralama %d adimda bitti\n", c);
  }
  ```

  İç döngü `i < N-1-j` yerine `i < N-1` sınırında kalırsa (`j` kullanılmazsa) her turda yerine oturmuş son elemanlar da gereksiz yere karşılaştırılır; `4 3 5 1 6` için adım sayısı 11'den 17'ye çıktı. Hoca internetteki bir bubble sort kodunun `break` kullandığını, kendi kodunda `break` yerine `swap` bayrağı tercih ettiğini söyledi.

- **Stringin bellekteki görünümü.** `char str1[] = "10 spaces";` için döngü 10 kez döner, son elemanda karakter boş görünür ve ASCII değeri 0'dır. Bu `'\0'`'dır: yazılmasa da derleyici ekler. `%s` biçimi verilen adresten başlayıp `'\0'` görene kadar yazdığı için stringin ortasına bir `\0` konursa ekranda yalnız ondan önceki kısım görünür. Derste kendi uzunluk fonksiyonu ve hazır `strlen` aynı sonucu verdi (`"Deneme-1"` için 8).

- **Değiştirilemez string sabitleri.** Derste bir öğrencinin sorusu ekrana yazıldı: `char *p = "deneme";` ve `char a[] = "deneme";` tanımlarından sonra `p[0] = 'D';` neden hata verir de `a[0] = 'D';` vermez? Cevap: `"deneme"` gibi bir string sabiti programın sabit (salt okunur) veri bölgesinde tutulur. `p` yalnız bu bölgeyi gösteren bir işaretçidir; oraya yazmaya çalışmak çalışma zamanı hatasıdır. `a[]` ise sabitin stack'e kopyalanmış halidir ve değiştirilebilir. Aynı sebeple `diziSirala("Deneme-1", ...)` çağrısı segmentasyon hatası verdi.

- **Dinamik dizi.** Derste yazılan son kod (ekrandan, 03:05:00; `gcc -Wall` ile derlenip `N=3` ile çalıştırıldı):

  ```c
  #include <stdio.h>
  #include <stdlib.h> //for malloc, calloc.
  void printArray(char *str, int *p, int n);
  int* createArray(int N);
  int main(){
      int a[5]={1,2,3,4,5};
      int N;
      int* dizi;
      printArray("Stack segment",a,5);
      printf("Enter N"); scanf("%d",&N);
      dizi = createArray(N);
      if(dizi != NULL){
          printArray("Heap segment for malloc",dizi,N);
          free(dizi);
      }
      return 0;
  }
  int* createArray(int N){
      int* dizi;
      dizi = (int*) malloc(N*sizeof(int));
      if(dizi == NULL){
          printf("Allocation Error!"); return NULL;
      }
      else{
          printf("Allocation Successfull\n");
          return dizi;
      }
  }
  ```

  `printArray` her elemanı `p[i]`, `*(p+i)`, `p+i` ve `&p[i]` biçimleriyle yazdırır. Ders sonrası not: ekrandaki kodda `createArray` başarısızlıkta `return -1;` yapıyordu; işaretçi döndüren bir fonksiyonda doğrusu `return NULL;`'dır (hoca da `NULL` döndürülebileceğini söyledi). Yukarıdaki kodda bu düzeltildi ve `main` içine hocanın anlattığı `NULL` kontrolü eklendi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
