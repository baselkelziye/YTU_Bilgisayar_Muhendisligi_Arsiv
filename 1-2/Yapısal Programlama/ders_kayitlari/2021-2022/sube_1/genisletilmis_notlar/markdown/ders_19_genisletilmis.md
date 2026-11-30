# Ders 19 Genişletilmiş Notu: Rastgele Dosya Erişimi, İndeksle Sıralama ve Dosya Yönetim Fonksiyonları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sıralı erişimden rastgele erişime
- 2. fseek ve ftell
- 3. İndeksle sıralama fikri
- 4. Örnek program: kayıt yapısı ve veri dosyası
- 5. Örnek program: indeks oluşturma, sıralama ve sıralı yazdırma
- 6. Programı derleme ve çalıştırma
- 7. İndeksi dosyada saklamak
- 8. Dosya yönetim fonksiyonları
- 9. Tarihe göre sıralama denemesi
- Örnek Sorular
- Dersin Toparlaması

## 1. Sıralı erişimden rastgele erişime

Önceki derste fonksiyon işaretçileri ve dosyalara sıralı erişim işlenmişti. Dosyalar binary ve text modlarında açılmış, bayt bayt ya da blok blok okunup yazılmış, blok boyutuyla ilgili denemeler hem binary hem text dosyalarda yapılmıştı. Bu derste rastgele dosya erişimi (random access) ele alındı: önce teorik temeller, sonra örnek program.

Slayttaki çerçeve şöyleydi (ekrandan, 00:10:00): şimdiye kadar dosyalara sıralı erişildi, yani ilk bayttan başlanıp her bayta sırayla ulaşıldı. Bazı uygulamalar için bu yeterlidir. Ancak bazı uygulamalarda dosyanın ortasındaki belirli baytlara erişmek gerekir. Bu durumda iki rastgele erişim fonksiyonu kullanılır: `fseek()` ve `ftell()`.

Hoca sıralı yaklaşımın ne zaman yeterli olduğunu da açıkladı. Milyarlarca değil de on binlerce, yüz binlerce kayıt varsa ve donanım bu kayıtları bir seferde okuyup bellekte tutmaya yetiyorsa, her kayda dosyadan tek tek erişmek yerine kayıtları belleğe almak, işlemi bellekte yapmak ve değişiklik olduğunda diske arka planda aktarmak mantıklıdır; bellekteki işlemler diskteki işlemlerden kat kat hızlıdır. Bu her zaman mümkün olmayabilir. Dosyanın ortasından ya da sonundan belirli bir kayda erişmek istendiğinde rastgele erişim gerekir.

### 1.1 Dosya işaretçisi ve dosya konum göstergesi

Hoca bu iki kavramın farklı olduğunu yeniden hatırlattı:

- **Dosya işaretçisi** (`FILE *`): diskteki ilgili dosyaya erişimi sağlayan, önceki haftalarda görülen işaretçi mantığıyla çalışan bir pointer'dır.
- **Dosya konum göstergesi** (file position indicator): dosyada okuma/yazma yaptıkça nerede kalındığını gösteren bir sayaçtır.

`fseek` ve `ftell` dosya konum göstergesiyle ilgili fonksiyonlardır: `fseek` göstergeyi belli bir konuma yerleştirir, `ftell` göstergenin şu an hangi baytta olduğunu söyler.

## 2. fseek ve ftell

### 2.1 fseek'in imzası ve parametreleri

Slayttaki tanım (ekrandan, 00:15:00): `fseek()`, bir akıştaki dosya konum göstergesini belirtilen bir karaktere taşır.

```c
int fseek(FILE *stream, long int offset, int whence);
```

- `stream`: dosya işaretçisi. Fonksiyon elbette bir `FILE *` ile çalışmak zorundadır.
- `offset`: karakter (bayt) cinsinden ölçülen uzaklık; negatif olabilir. Binary modda bayt sayısıdır. Text modda ya 0 ya da `ftell()`'in döndürdüğü bir değerdir.
- `whence`: uzaklığın sayılmaya başlanacağı konum. `stdio.h`'ta tanımlı üç seçenek vardır:
  - `SEEK_SET`: dosyanın başı.
  - `SEEK_CUR`: dosya konum göstergesinin şu anki konumu (örneğin bir miktar okuma yapıldıktan sonra göstergenin bulunduğu yer).
  - `SEEK_END`: dosya sonu (end-of-file) konumu.

Hoca bunu slaytın üzerine bir çizgi çizerek gösterdi: dosya 0'ıncı bayttan n'inci bayta uzanan bir şerittir. `whence` bu şerit üzerinde bir nokta olarak seçilir. Hedef konum bu noktanın solundaysa offset negatif, sağındaysa pozitiftir. Uzaklık binary modda bayt, text modda karakter cinsinden ölçülür; birçok platformda bir karakter bir bayt ile temsil edildiği için ikisi aynı kapıya çıkar.

### 2.2 Dönüş değeri ve hata durumları

`fseek`'in döndürdüğü `int`, işlem başarılıysa 0, başarısızsa sıfırdan farklı bir değerdir. Hoca bunu `main`'in çıkış koduna benzetti: 0 her şeyin yolunda olduğunu, başka bir değer işlemin yapılamadığını gösterir.

Örneğin `fseek(fp, 10, SEEK_SET)` çağrısı, `fp`'nin gösterdiği dosyada göstergeyi dosyanın başından 10 bayt sonrasına taşır. Bundan sonra okunacak ya da yazılacak ilk karakter bu konumdaki karakter olur.

Hocanın verdiği başarısızlık örnekleri:

- Dosya yalnız okuma moduyla açılmışken dosya sonunun ötesine taşınmak istemek (örneğin `SEEK_END`'den sonra pozitif offset vermek).
- `SEEK_END` ile dosya boyutundan büyük bir negatif değer vermek; bu, dosyanın başından da gerisi anlamına gelir.

> **Ders sonrası not:** Hoca yalnız okuma modunda dosya sonunun ötesine konumlanmanın mümkün olmadığını söyledi. C standardı ve POSIX'te `fseek` ile dosya sonunun ötesine konumlanmak büyük olasılıkla başarılı döner; o konumdan okuma veri döndürmez (0 öğe okunur), yazma modunda ise oraya yazınca aradaki boşluk sıfırla dolar. Dosyanın başından gerisine gitmek ise gerçekten hata verir.

> **Hocanın vurgusu:** Dizilerde indisi tanımlı aralığın dışına taşımamaya çalıştığımız gibi, rastgele erişimli dosyalarda da konumu dosya boyutunun dışına taşımamak gerekir.

### 2.3 ftell

`ftell` tek parametre alır: dosya işaretçisi. Dosya konum göstergesinin o an hangi bayt konumunda olduğunu söyler. Bu konum her zaman dosyanın başından ölçülür; `fseek`'teki gibi farklı başlangıç noktaları yoktur.

> **Ek bilgi (derste anlatılmadı):** `ftell` sonucu `long` türünde döndürür ve hata durumunda `-1L` verir. Text modda döndürdüğü değer bazı platformlarda gerçek bayt sayısı olmayabilir; bu yüzden text modda `fseek`'e yalnız 0 ya da daha önce `ftell`'den alınmış bir değer verilmesi önerilir.

## 3. İndeksle sıralama fikri

### 3.1 Problem

Rastgele erişim en çok, belirli bir kayıt yapısına sahip dosyada n'inci kayda ulaşmak için kullanılır. Örnek, önceki haftalarda tanımlanan çalışan bilgileri yapısı (`PERSONALSTAT`) üzerinden kuruldu. Slayttaki problem (ekrandan, 00:20:00):

- Her kaydı bir `PERSONALSTAT` yapısı olan büyük bir veri dosyası var.
- Kayıtlar rastgele sırayla girilmiş, ama ada göre alfabetik sırayla yazdırılmak isteniyor. Bunun için önce kayıtları sıralamak gerekir.
- Sıralama çok zaman ve G/Ç işlemi gerektireceği için bundan kaçınmak istiyoruz.
- Sıralamak yerine bir indeks oluşturup yalnız indeksi sıralayalım.

Hoca sıralamanın iki alternatifini karşılaştırdı. Birincisi bütün kayıtları okuyup bellekte sıralamak ve sıralı hâli geri yazmaktır. İkincisi, bellek yetmiyorsa (otuz kırk yıl önce sık karşılaşılan bir durum) kabarcık sıralamasında olduğu gibi kayıtların yerlerini doğrudan dosya üzerinde değiştirmektir; bu çok daha uzun sürer. Her iki durumda da dosyayı fiziksel olarak sıralamak yerine indeks oluşturmak daha iyidir.

### 3.2 Slayttaki örnek

Slaytta ilk beş kayıt şöyle verildi (ekrandan, 00:25:00):

```text
Jordan, Larry      043-12-7895      5-11-1954
Bird, Michael      012-45-4721      3-24-1952
Erving, Isiah      065-23-5553      11-01-1960
Thomas, Earvin     041-92-1298      1-21-1949
Johnson, Julius    012-22-3365      7-15-1957
```

Anahtar/indeks çiftleri kayıtların dosyadaki sırasına göre şöyledir:

```text
index   key
0       Jordan, Larry
1       Bird, Michael
2       Erving, Isiah
3       Thomas, Earvin
4       Johnson, Julius
```

Kayıtların tamamını fiziksel olarak sıralamak yerine bu çiftler anahtara göre sıralanır:

```text
1       Bird, Michael
2       Erving, Isiah
4       Johnson, Julius
0       Jordan, Larry
3       Thomas, Earvin
```

Hoca indeksleri sıfırdan saydığını hatırlattı: ilk kayıt 0, ikinci kayıt 1 numaralı konumdadır; kayıtlar bir dizide olsaydı dizi indisleri de böyle olurdu. En küçük soyad B ile başladığı için 1 numaralı kayıt indeksin başına gelir; sonra E ile başlayan 2, ardından 4, 0 ve 3 gelir.

> **Ders sonrası not:** Slayt metni "sort the key/index pairs by index value" diyor; aslında sıralama anahtar (key) değerine göre yapılır, sonuçta indekslerin sırası 1, 2, 4, 0, 3 olur.

### 3.3 İndeksin kullanımı ve avantajları

Okuma yapılacağı zaman önce indeks dosyası sıralı okunur. Okunan her sayı, ana dosyada okunacak sonraki kaydın kaçıncı kayıt olduğunu söyler. Ana dosyadan kayıt okunurken rastgele erişimle her seferinde indeksin söylediği konumdaki kayda gidilir.

Bu yöntemin iki avantajı vardır:

- Dosyayı fiziksel olarak sıralamak gerekmez.
- Aynı dosya birden çok ölçüte göre "sıralanabilir": soyad indeksinin yanında ad, doğum tarihi ya da sicil numarası indeksi de oluşturulabilir. Kullanıcı önce ada, sonra sicil numarasına göre sıralama isterse dosya her seferinde yeniden sıralanmaz; her istek için ayrı indeks dosyaları hazırlanırsa kayıtlara istenen sırada hızlıca erişilir.

Hoca bu iki avantaj nedeniyle yöntemin yalnız dosyalarda değil veri tabanlarında da arka planda çok kullanıldığını, bu konuların ileride veri tabanı dersinde ayrıca görüleceğini söyledi.

## 4. Örnek program: kayıt yapısı ve veri dosyası

### 4.1 Kayıt yapısı

Bu yapıda bağlı liste kullanılmadı; gerek de yoktu. Önce bir tarih yapısı, sonra kayıt yapısı tanımlandı (ekrandan, 01:00:00):

```c
#include <stdio.h>
typedef struct {
        unsigned int day : 5;
        unsigned int month : 4;
        unsigned int year : 11;
} DATE;
typedef struct {
   char ps_name[19], ps_tcno[11];
   DATE ps_birth_date;
} PERSONALSTAT;
```

Gün, ay ve yıl için sırasıyla 5, 4 ve 11 bitlik bit alanları yeterlidir. Ad için 19 karakter, kimlik numarası için 11 karakter ayrıldı; örnekteki kitap verileri yabancı olsa da Türkiye'de kullanılan T.C. kimlik numarası alanı tercih edildi.

> **Ek bilgi (derste anlatılmadı):** 5 bitlik alan 0-31, 4 bitlik alan 0-15, 11 bitlik alan 0-2047 aralığındaki değerleri tutar; gün, ay ve yıl için yeterlidir. Bu üç alan toplam 20 bit eder ve tek bir `unsigned int` (4 bayt) içine yerleşir. gcc'de `sizeof(PERSONALSTAT)` 30 bayt karakter alanı, 2 bayt hizalama dolgusu ve 4 bayt tarih ile 36 bayttır; dört kayıtlık dosya 144 bayt olur (ajan tarafından gcc ile denendi).

### 4.2 Veri dosyasını oluşturan program

Örnekte dört çalışan girildi (dinamik bellek yönetimiyle ya da `define` ile daha büyük bir eleman sayısı tanımlanarak n kişi de istenebilirdi). Program her çalışanın adını, kimlik numarasını ve doğum tarihini alır.

Hoca burada önemli bir ayrıntıyı hatırlattı: tarih yapısı bit alanlarıyla tanımlandığı için gün, ay ve yılı doğrudan `scanf` ile alamıyorduk. Bu yüzden `val` adlı geçici bir değişken tanımlanır, değer önce ona okunur, sonra ilgili yapı alanına atanır ("play it safe", yani tedbirli davranmak).

> **Ders sonrası not:** Hoca bunun "bazı platformlarda sorun çıkardığını" söyledi. C'de bit alanının adresi hiçbir platformda alınamaz (`&ps.ps_birth_date.day` derleme hatasıdır); bu yüzden geçici değişken her durumda gereklidir.

Kayıtlar yazma amacıyla ve binary modda açılan dosyaya (text modda açmak doğru olmaz) `fwrite` ile tek tek yazılır, sonunda dosya kapatılır. Bu programın tam metni karelerde görünmüyor.

<!-- BELİRSİZ: Veri dosyasını oluşturan main'in tam kodu (dosya adı, prompt metinleri) karelerde okunamadı; yalnız altyazıdan özetlendi. -->

Aşağıdaki program, altyazıda anlatılan adımlara göre ajan tarafından yazılmıştır, derste gösterilen kodun birebir kopyası değildir; gcc ile derlenip dört kayıtla denendi:

```c
#include <stdio.h>
#include <stdlib.h>
typedef struct {
    unsigned int day : 5;
    unsigned int month : 4;
    unsigned int year : 11;
} DATE;
typedef struct {
    char ps_name[19], ps_tcno[11];
    DATE ps_birth_date;
} PERSONALSTAT;
int main(void) {
    FILE *fp; PERSONALSTAT ps; unsigned int val; int i;
    if ((fp = fopen("records.dat", "wb")) == NULL) { printf("Dosya acilamadi\n"); exit(1); }
    for (i = 0; i < 4; i++) {
        printf("Isim: "); scanf("%18s", ps.ps_name);
        printf("Kimlik no: "); scanf("%10s", ps.ps_tcno);
        printf("Gun ay yil: ");
        scanf("%u", &val); ps.ps_birth_date.day = val;   /* bit alanına doğrudan okunamaz */
        scanf("%u", &val); ps.ps_birth_date.month = val;
        scanf("%u", &val); ps.ps_birth_date.year = val;
        fwrite(&ps, sizeof(PERSONALSTAT), 1, fp);
    }
    fclose(fp);
    return 0;
}
```

## 5. Örnek program: indeks oluşturma, sıralama ve sıralı yazdırma

### 5.1 Başlık dosyaları, sabitler ve indeks yapısı

Sıralama fonksiyonunu kendimiz yazmak yerine C'nin hazır `qsort` fonksiyonu kullanıldı; bu, örneğin rastgele erişime odaklanmasını sağlar. Bunun için `stdlib.h` eklendi. Ada göre karşılaştırma için de, string işlemlerinde kendi karşılaştırma fonksiyonumuzu yazmış olsak bile, aynı nedenle hazır `strcmp` kullanıldı. En çok kayıt sayısı 1000 olarak tanımlandı (hoca "biraz abartmışız" dedi) ve ad uzunluğu da bir sabitle (`NAME_LEN`) verildi. Kayıt yapısı bu dosyada da aynen tanımlandı; istenirse ayrı bir başlık dosyasına konup `include` edilebilirdi.

İndeks yapısı, kaydın dosyadaki sırasını ve anahtar alanın değerini tutan iki alanlı bir yapıdır (ekrandan, 01:35:00):

```c
// structure definition for the index files for our records:
typedef struct {
   int index;
   char key[NAME_LEN];
} INDEX;
```

### 5.2 get_records: anahtarları indeks dizisine okumak

Slayttaki kod (ekrandan, 00:30:00):

```c
/* Reads up to max_rec_num records from a file and stores the key field of each record in an index
array. Returns the number of key fields stored. */
int get_records(FILE* data_file, INDEX names_index[], int max_rec_num){
   int offset = 0, counter = 0, k, nm = NAME_LEN;
   char namei[NAME_LEN];

   // get only the name of the 1st PERSON: (the first 19 chars is for name field)
   nm=fread(namei, 1, NAME_LEN, data_file);
   for (k = 0; counter < max_rec_num && nm== NAME_LEN; k++){
      strcpy(names_index[k].key, namei);
      // jump into the beginning of the next person's (next record's) starting point:
      offset += sizeof(PERSONALSTAT);
      fseek(data_file, offset, SEEK_SET);
      counter++;
      // get only the name of the i-th PERSON: (the first 19 chars for each person/record)
      nm=fread(namei, 1, NAME_LEN, data_file);
   }
   return counter;
}
```

Fonksiyonun mantığı adım adım şöyledir:

- İndeks yapısı türünden bir dizi alınır, çünkü sıralanacak olan bu dizidir. En çok kayıt sayısı da parametre olarak gelir; hoca bu tür bilgileri global değişkenle aktarmanın doğru olmadığını, fonksiyon parametresiyle göndermek gerektiğini hatırlattı.
- Önce ilk kaydın adı okunur. Döngüde okunan ad indeks dizisinin `key` alanına `strcpy` ile kopyalanır. Hoca ilk derslerden hatırlattı: katarları doğrudan atamak ya da karşılaştırmak yanlış sonuç verebilir; okunan değer (sabit, kullanıcıdan ya da dosyadan gelmesi fark etmez) ilgili yere `strcpy` ile aktarılmalıdır.
- Sonra konum bir kayıt boyutu kadar ilerletilir ve `fseek` ile dosya göstergesi aynı yere taşınır. Kayıt boyutunu elle hesaplamak mümkündü, ama `sizeof` kullanmak her zaman tercih edilir.
- Sayaç artırılır ve sonraki kaydın adı okunur.

> **Hocanın vurgusu:** Elle yazılmış bir bayt sayısı yerine her zaman `sizeof` kullanın. Yapıda bir değişiklik olup bayt sayısı artar ya da azalırsa kodun içindeki ilgili yerleri düzeltmeyi unutmak işten bile değildir.

Hoca indeksi oluştururken bütün kayıtları sıralı okumanın da mümkün olduğunu söyledi. Yalnız ad alanlarını okuyup diğer alanları `fseek` ile atlamak hem rastgele erişime örnek olsun hem de daha az okuma yapılsın diye seçildi. Ancak dosya okuma işlemleri arka planda tamponlu (buffered input) çalıştığı ve belirli bir bayt kapasitesinde okunduğu için bu yaklaşım modern sistemlerde çok bir şey kazandırmayabilir. Eski teyp (tape) sistemlerinde ise sıralı okumak yerine belli bir konuma atlamak işi çok hızlandırırdı.

#### Döngü koşulu neden iki parçalı?

Altyazıdaki açıklamaya göre (01:08:13) `fread` okuduğu öğe sayısını döndürür; dosya sonuna gelinmişse okuma yapamaz ve 0 döndürür. Döngü, hem en çok kayıt sayısına ulaşılmamışsa hem de tam ad uzunluğu kadar okunabilmişse sürer:

- En çok kayıt sayısı dosyadaki kayıtlardan büyük verilmişse (dosyada daha az kayıt varsa) `nm == NAME_LEN` koşulu dosya sonunda döngüyü durdurur.
- Dosyada en çok kayıt sayısından fazla kayıt varsa `counter < max_rec_num` koşulu dizinin dışına yazmayı engeller.

Hoca, iki koşulu birlikte denetlemenin daha az hata yapmayı sağladığını vurguladı.

### 5.3 compare_func ve sort_index

Slayttaki kod (ekrandan, 00:35:00):

```c
/* Sort an array of NAMES_INDEX structures by the name field. There are index count elements to be
sorted. Returns a pointer to the sorted array. This function will be required for the qsort function
to provide a means of comparison. */
int compare_func(INDEX *p, INDEX *q ){
   return strcmp( p->key, q->key);
        /* <0: the first character that does not match has a lower value in ptr1 than in ptr2
            0:  the contents of both strings are equal
           >0: the first character that does not match has a greater value in ptr1 than in ptr2 */
}

void sort_index(INDEX names_index[], int index_count) {
   int j;
   int (*pf) (); pf = compare_func;
   // Assign values to the index field of each structure:
   for (j = 0; j < index_count; j++)
      names_index[j].index = j;
   qsort(names_index, index_count, sizeof(INDEX), pf);
}
```

Sıralama için önce iki elemanı karşılaştırabilmek gerekir. Karşılaştırma, kayıtların `key` (ad) alanına göre `strcmp` ile yapılır: ilk farklı karakter birinci katarda küçükse negatif, katarlar eşitse 0, büyükse pozitif değer döner.

**Soru (hocanın kendine sorduğu):** Tek satırlık bir `strcmp` çağrısı için koca bir karşılaştırma fonksiyonu yazmaya gerek var mı? **Cevap:** Burada `strcmp` yeterli olsa da başka bir karşılaştırma gerekebilirdi; örneğin Türkçe karakterler söz konusu olsaydı çok daha karmaşık bir karşılaştırma fonksiyonu yazmak gerekirdi. Ayrı bir fonksiyon, karşılaştırmayı ileride geliştirmeyi kolaylaştırır; açıklama (comment) yazmak için de iyi bir yer oluşturur.

`sort_index` önce her elemanın `index` alanına sırasını (0, 1, 2, ...) yazar, sonra `qsort`'u çağırır. `qsort`'un parametreleri:

- Sıralanacak dizi.
- Bu diziden kaç eleman sıralanacağı. `qsort` yalnız dizileri değil dinamik bellekle ayrılmış alanları da sıralayabildiği için bu sayıyı ayrıca ister.
- Her elemanın kaç bayt olduğu.
- Karşılaştırma fonksiyonunu gösteren bir fonksiyon işaretçisi.

> **Hocanın vurgusu:** Önceki derste öğrenilen fonksiyon işaretçisinin "neden gerekli?" sorusunun en güzel yanıtı budur. C'nin içinde gelen, $O(n \log n)$ karmaşıklıkta verimli sıralama fonksiyonunu kullanmak istiyorsak ona iki elemanı neye göre karşılaştıracağını anlatan bir fonksiyon yazmak ve bu fonksiyonu fonksiyon işaretçisiyle göstermek zorundayız.

İkinci derste (01:10:19) hoca bunu genişletti: `qsort` sabit adlı tek bir karşılaştırma fonksiyonu bekleseydi, farklı ölçütlerle sıralamak için o fonksiyonun içini her seferinde değiştirmek gerekirdi. Bunun yerine her ölçüt için ayrı karşılaştırma fonksiyonları hazırlanır; isme göre sıralanacaksa isme göre karşılaştıran fonksiyon, doğum tarihine göre sıralanacaksa tarihe göre karşılaştıran fonksiyon `qsort`'a verilir.

> **Ders sonrası not:** `int (*pf)();` ve `compare_func(INDEX *p, INDEX *q)` yazımı eski C kurallarına dayanır. gcc 15 varsayılan olarak C23 standardını kullandığından bu kod "incompatible pointer type" hatasıyla derlenmez; `-std=c99` ile derlenir ve doğru çalışır (ajan tarafından denendi). Taşınabilir yazım, fonksiyonu `int compare_func(const void *a, const void *b)` biçiminde tanımlayıp içinde parametreleri `const INDEX *` türüne çevirmektir.

### 5.4 print_indexed_records: rastgele erişimin kalbi

Slayttaki kod (ekrandan, 00:40:00):

```c
/* Print the records in a file in the order * indicated by the index array. */
void print_indexed_records(FILE * data_file, INDEX index[], int index_count ){
  PERSONALSTAT ps;
  int j;
  for (j = 0; j < index_count; j++){
    if (fseek( data_file, sizeof(PERSONALSTAT) * index[j].index, SEEK_SET))
      exit( 1 );
    fread(&ps, 1, sizeof(PERSONALSTAT), data_file);
    printf( "%20s, %u, %u, %u, %12s\n", ps.ps_name, ps.ps_birth_date.day,
            ps.ps_birth_date.month, ps.ps_birth_date.year, ps. ps_tcno);
  }
}
```

Hoca bu fonksiyonu örneğin en önemli noktası olarak tanıttı. Fonksiyon dosya işaretçisini, indeks dizisini ve kayıt sayısını alır. Okunacak kayıt türünden bir değişken ve döngü sayacı tanımlanır. Her kayıt için:

- `index[j].index`, okunacak kaydın dosyada kaçıncı kayıt olduğunu söyler. Bu sayı bir kaydın boyutuyla çarpılır ve dosyanın başından (`SEEK_SET`) o kadar bayt ileri gidilir. Böylece herhangi bir sıradaki kayda doğrudan erişilir.
- `fseek` sıfırdan farklı değer döndürürse bu C'de doğru (true) sayılır, `if`'e girilir ve `exit(1)` ile programdan çıkılır. Konumlanma başarılıysa okuma yapılır.
- `fread`, `scanf` gibi adres istediği için `&ps` verilir; bir kayıt boyutunda tek parça okunur.
- Okunan alanlar `printf` ile biçimli yazdırılır.

İki satırla n'inci kayda gidilip okunmuş olur. Hoca burada `sizeof` hesabının iki ayrı yerde geçtiğine dikkat çekti: elle yazılsaydı düzeltilecek iki yer daha olacaktı. Konum negatif ya da çok ileri olabileceği için `fseek`'in dönüş değerini denetlemekte yarar vardır.

### 5.5 main

IDE'de görünen `main` (ekrandan, 01:15:00 ve 01:20:00):

```c
int main(int argc, char *argv[])
{
    FILE *data_file, *index_file; static INDEX index[MAX_REC_NUM]; int num_recs_read; char *filename;
    if (argc < 2) {
        printf( "Error: must enter index filename\n" );
        printf( "Filename: " );   filename=malloc(60);   scanf( "%s", filename );
    }
    else filename = argv[1];

    if ((data_file = fopen( filename, "rb" )) == NULL){
        printf( "Error opening file %s.\n", filename); exit(1);
    }
    num_recs_read = get_records(data_file, index, MAX_REC_NUM ) ;
    printf("num_recs_read: %d\n", num_recs_read);
    sort_index(index, num_recs_read);
    printf("After the sorting\n");
    print_indexed_records (data_file, index, num_recs_read);
    fclose(data_file);
    return(0);
}
```

<!-- BELİRSİZ: İlk satırın sonu ekranda kesik ("char *filenar..."); filename değişkeninin tanımı olarak tamamlandı. -->

Program komut satırından çalıştırılır ve tek parametre olarak veri dosyasının adını alır. Hoca parametre sayısının neden 2 olduğunu hatırlattı: çağrılan çalıştırılabilir dosyanın adı ilk argüman (`argv[0]`) sayılır, programa verilen ilk parametre `argv[1]`'dedir. Dosya açılamazsa hata mesajı verilip çıkılır. Açılırsa kayıtların anahtarları okunur, kaç kayıt okunduğu yazdırılır, indeks sıralanır ve kayıtlar sıralı biçimde gösterilir. Açılan veri dosyası en sonda kapatılır.

> **Hocanın vurgusu:** Hangi dosyayı açtıysak onu kapatmalıyız.

> **Ek bilgi (derste anlatılmadı):** `main`'deki `index_file` değişkeni bu sürümde kullanılmıyor (gcc `-Wall` "unused variable" uyarısı verir). Ayrıca dosya adı kullanıcıdan alındığında `malloc` ile ayrılan 60 baytlık alan `free` edilmiyor ve `scanf("%s", ...)` genişlik sınırı olmadığından 59 karakterden uzun girişte taşma riski taşıyor; `"%59s"` yazmak daha güvenlidir.

Ders sonrası denetim: bu bölümdeki fonksiyonlar `#include <stdlib.h>`, `#include <string.h>`, `#define MAX_REC_NUM 1000` ve `#define NAME_LEN 19` ile tek dosyada birleştirilip ajanın yazdığı veri dosyası programıyla oluşturulan dört kayıtlık dosya üzerinde denendi (`gcc -Wall -std=c99`). Program `num_recs_read: 4` yazdı ve kayıtları ada göre alfabetik sırada listeledi.

## 6. Programı derleme ve çalıştırma

Aradan sonra kod Dev-C++'a aktarılıp çalıştırıldı. Önce veri dosyasını oluşturan program çalıştırıldı ve dört kayıt girildi: kimlik numaraları kısa tutuldu (1111, 2222 gibi), doğum tarihleri 1 Ocak 2001, 2 Şubat 2002, 3 Mart 2003 ve 4 Nisan 2004 seçildi.

Dosya beklenen klasörde görünmedi. Nedeni şuydu: program komut satırından değil IDE'den çalıştırıldığı ve dosya adı göreli yol (relative path) olarak verildiği için dosya, çalıştırılabilir dosyanın bulunduğu klasöre değil IDE'nin çalışma klasörüne oluşturulmuştu. Bu yüzden ikinci program komut satırından çalıştırıldı.

İkinci programın denemeleri:

- Parametresiz çalıştırınca program "Error: must enter index filename" deyip dosya adı istedi. Hoca Ctrl-C'ye basınca program dosyayı açamadığını söyleyip çökmeden sonlandı.
- Var olmayan bir dosya adı (`yok.txt`) verilince "Error opening file" hatası verildi; bu kez parametre eksik denmedi, parametre alındı ama öyle bir dosya olmadığı bildirildi.
- Doğru veri dosyası verilince kayıtlar ada göre doğru sıralandı; örnek adların ilk iki harfi aynı olduğu için sıralama üçüncü harfe göre belirlendi. Kimlik numaraları 11 karakterlik alana göre kısa girildiği için `%12s` biçimi önlerine fazladan boşluk koydu.

## 7. İndeksi dosyada saklamak

Bu örnekte indeks bellekte oluşturuldu ve program çalıştığı sürece kullanıldı. Hoca bir pratik alıştırma olarak şu varyasyonu önerdi:

- İndeksi oluşturmak zaman alıyorsa indeksi de dosyaya yazmak yararlı olur.
- Program açıldığında önce indeks dosyasının var olup olmadığına bakar. Varsa indeksi oradan okur ve devam eder; yoksa indeksi oluşturup diske yazar.
- Çalışan kayıtlarında en ufak bir değişiklik (ekleme vb.) yapılırsa indeksin hem bellekte hem dosyada yeniden oluşturulması gerekir; bunun için indeks oluşturma fonksiyonu yeniden çağrılır.
- Bir dosya yazma amacıyla açıldığında içindeki eski kayıtlar zaten sıfırlandığından indeks dosyasını yeniden yazmak sorun çıkarmaz.

## 8. Dosya yönetim fonksiyonları

Şimdiye kadar dosyalarla yapılan her şey dosyaya bir şeyler yazmak ya da dosyadan okumaktı; bunlar giriş/çıkış işlemleridir. Dosyaları yönetmek için de (yeniden adlandırma, silme vb.) fonksiyonlar gerekir; bunlara dosya yönetim fonksiyonları (file management functions) denir. Modern bilgisayarlarda bu işler grafik arayüzle (kes, kopyala, yapıştır, sağ tıklayıp yeniden adlandır) yapılır; arayüz olmayan durumlarda DOS ya da Linux komutlarıyla yapılırdı. Bunları platformdan bağımsız olarak programın içinden yapmak da gerekebilir; C dahil birçok dil bu fonksiyonları sağlar. Slayttaki en temel dört fonksiyon (ekrandan, 01:25:00):

- `int remove(const char* szFileName);` dosyayı siler. Göreli ya da tam yol verilebilir. Silebilmişse 0, silememişse sıfırdan farklı değer döndürür. Silememe nedenleri: programı çalıştıran kullanıcının dosya erişim yetkisi yoktur ya da silinecek dosya yoktur.
- `int rename(const char* szOldFileName, const char* szNewFileName);` dosyanın adını değiştirir. İlk parametre mevcut ad, ikincisi yeni addır; göreli ya da tam yol kullanılabilir. Kullanıcının yetkisi varsa değişikliği yapıp 0, yoksa sıfırdan farklı değer döndürür.
- `FILE* tmpfile();` geçici bir binary dosya oluşturur. Parametre almaz, çünkü dosya adını rastgele üretir; bu dosyayı gösteren dosya işaretçisini döndürür.
- `char* tmpnam(char caName[]);` geçici dosya adı olarak kullanılabilecek bir katar üretir. Slayta göre `\s` gibi güvensiz karakterler döndürebileceği için temizlenmesi (sanitize) gerekir.

Geçici dosya neden benzersiz adla açılmalı? Her uygulamamız geçici dosya olarak örneğin `tmp.dat` adını kullansaydı, aynı kullanıcının birden çok uygulaması aynı anda çalıştığında ad benzerliği yüzünden yanlış dosyalara erişilebilirdi. O dosyada beklenenden tamamen farklı bir kayıt yapısı, eksik ya da fazla kayıt bulunabilir; karakter beklenirken sayı gelebilir. `tmpfile` her çalıştırmada farklı bir ad üretir; bu yüzden yalnız bir oturum süresince gereken geçici dosyalar içindir. `tmpfile` arka planda bu adı üretirken kullanılan fonksiyon `tmpnam` olarak bağımsız da çağrılabilir.

Hoca güvensiz karakterlerin tam olarak neler olduğunu ve bunları temizleyen hazır bir fonksiyon olup olmadığını araştırmak üzere not aldı; bu konu derste netleşmedi.

> **Ek bilgi (derste anlatılmadı):** `tmpnam` ile ad üretip sonra o adla dosya açmak arasında başka bir programın aynı adı alabileceği bir zaman aralığı vardır; bu yüzden `tmpnam` güvensiz sayılır ve birçok derleyici kullanımında uyarı verir. Geçici dosya gerektiğinde `tmpfile` tercih edilir; `tmpfile` ile açılan dosya kapatıldığında ya da program normal sonlandığında otomatik silinir.

## 9. Tarihe göre sıralama denemesi

Kalan sürede çalışanları doğum tarihine göre sıralamak denendi. Bunun için yalnız yeni bir karşılaştırma fonksiyonu yazıp `sort_index` içinde `qsort`'a onu vermek yeterli olacaktı. IDE'de yazılmaya başlanan fonksiyonun başı (ekrandan, 01:30:00):

```c
int compare_by_date(INDEX *p, INDEX *q ){
    if( p->
}
```

Hoca karşılaştırmanın mantığını `strcmp`'nin dönüş kuralına göre kurdu: birinci eleman küçükse negatif, eşitse 0, büyükse pozitif. Tarih karşılaştırırken önce yıllar karşılaştırılır; yıllar eşitse aylar, aylar da eşitse günler karşılaştırılır; hepsi eşitse 0 döner. Parametreler işaretçi olduğu için alanlara `->` ile erişilir. Kayıtlar zaten artan tarih sırasıyla girildiği için sonucu görmek amacıyla azalan sıralama seçildi: bunun için $-1$ ve $+1$ dönüşlerinin yerleri değiştirildi.

Derlenince "structure has no member named 'ps_birth_date'" hatası alındı (ekrandan, 01:35:00). Nedeni, karşılaştırma fonksiyonunun aldığı `INDEX` yapısında yalnız `index` ve ad (`key`) alanının bulunmasıydı; doğum tarihi indeks yapısında yoktu. Hoca anahtar alanı `DATE` türüne çevirmeyi, `get_records`'ta ilk 19 karakter yerine ad alanını atlayıp tarih alanını okumayı (okunacak uzunluğu `sizeof(DATE)` yapmayı) ve `strcpy` yerine doğrudan atama yapmayı denedi; ancak değişiklik beklenenden çok yere dokunduğu için deneme derste tamamlanmadı.

Aşağıdaki program derste yazılmadı; altyazıda anlatılan mantığa göre ajan tarafından yazıldı ve gcc ile dört kayıtlık dosyada denendi. İndeks yapısının anahtarı `DATE` türündedir, karşılaştırma azalan sıradadır ve kayıtlar tam olarak okunur:

```c
#include <stdio.h>
#include <stdlib.h>
typedef struct {
    unsigned int day : 5;
    unsigned int month : 4;
    unsigned int year : 11;
} DATE;
typedef struct {
    char ps_name[19], ps_tcno[11];
    DATE ps_birth_date;
} PERSONALSTAT;
typedef struct {
    int index;
    DATE key;
} DATE_INDEX;
/* Azalan sıra: daha sonraki tarih önce gelir */
int compare_by_date(const void *a, const void *b) {
    const DATE *p = &((const DATE_INDEX *)a)->key;
    const DATE *q = &((const DATE_INDEX *)b)->key;
    if (p->year != q->year)   return p->year > q->year ? -1 : 1;
    if (p->month != q->month) return p->month > q->month ? -1 : 1;
    if (p->day != q->day)     return p->day > q->day ? -1 : 1;
    return 0;
}
int main(int argc, char *argv[]) {
    FILE *fp; PERSONALSTAT ps; DATE_INDEX idx[1000]; int n = 0, j;
    if (argc < 2 || (fp = fopen(argv[1], "rb")) == NULL) { printf("Dosya acilamadi\n"); return 1; }
    while (n < 1000 && fread(&ps, sizeof(PERSONALSTAT), 1, fp) == 1) {
        idx[n].index = n; idx[n].key = ps.ps_birth_date; n++;
    }
    qsort(idx, n, sizeof(DATE_INDEX), compare_by_date);
    for (j = 0; j < n; j++) {
        if (fseek(fp, sizeof(PERSONALSTAT) * idx[j].index, SEEK_SET)) exit(1);
        fread(&ps, sizeof(PERSONALSTAT), 1, fp);
        printf("%20s, %u, %u, %u\n", ps.ps_name, ps.ps_birth_date.day,
               ps.ps_birth_date.month, ps.ps_birth_date.year);
    }
    fclose(fp);
    return 0;
}
```

Dört kayıtla (doğum tarihleri 2001, 2002, 2003, 2004 sırasıyla girilmiş) çalıştırıldığında kayıtlar 2004, 2003, 2002, 2001 sırasıyla, yani girilişin tersine listelendi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:10:24): Dosyanın herhangi bir yerinden (ortasından ya da sonundan) belirli bir kayda erişmek istiyorsak hangi erişim türünü ve hangi fonksiyonları kullanmalıyız?

> **Çözüm:** Rastgele erişim (random access). Göstergeyi istenen konuma taşımak için `fseek`, göstergenin şu anki konumunu öğrenmek için `ftell` kullanılır.

**Soru 2** (ekrandan, 00:25:00): Dosyadaki ilk beş kayıt sırasıyla Jordan, Bird, Erving, Thomas ve Johnson soyadlı çalışanlara aittir (indeksler 0-4). Kayıtları fiziksel olarak sıralamadan soyada göre sıralı yazdırmak için anahtar/indeks çiftleri sıralandığında indeks sırası ne olur?

> **Çözüm:** Soyadlar alfabetik sırayla Bird (1), Erving (2), Johnson (4), Jordan (0), Thomas (3) olur. İndeks sırası 1, 2, 4, 0, 3'tür. Yazdırırken her indeks için `fseek(fp, indeks * sizeof(KAYIT), SEEK_SET)` ile ilgili kayda gidilir.

**Soru 3** (derste sözlü, 01:09:12): `get_records` döngüsünde `counter < max_rec_num && nm == NAME_LEN` koşulunun iki parçası neden birlikte denetlenir?

> **Çözüm:** `fread` dosya sonunda tam ad uzunluğu kadar okuyamaz (0 döner), bu durumda `nm == NAME_LEN` yanlış olur ve döngü durur; bu, dosyada beklenenden az kayıt olduğu durumu korur. Dosyada en çok kayıt sayısından fazla kayıt varsa `counter < max_rec_num` koşulu indeks dizisinin dışına yazmayı engeller. İki koşul birlikte hem dosya sonu hem dizi sınırı hatalarını önler.

**Soru 4** (derste sözlü, 00:16:31): `fseek` hangi durumlarda başarısız olabilir ve bu nasıl anlaşılır?

> **Çözüm:** Dönüş değeri sıfırdan farklıysa işlem başarısızdır. Derste verilen örnekler: `SEEK_END`'den dosya boyutundan büyük negatif offset vermek (dosya başının gerisi) ve yalnız okuma modundaki dosyada dosya sonunun ötesine gitmek istemek. İkinci örnek için 2.2'deki ders sonrası nota bakın: dosya sonunun ötesine konumlanma büyük olasılıkla başarılı döner, yalnız okuma veri vermez.

## Dersin Toparlaması

Bu derste dosyalara sıralı erişimden rastgele erişime geçildi. `fseek`'in üç parametresi (dosya işaretçisi, offset ve `SEEK_SET`/`SEEK_CUR`/`SEEK_END` başlangıç noktaları) ve dönüş değeri, `ftell`'in konumu dosya başından ölçtüğü görüldü. Rastgele erişimin en anlamlı kullanımı olan "n'inci kayda doğrudan gitmek", çalışan kayıtları üzerinde bir indeks örneğiyle uygulandı: kayıtların yalnız ad alanları bir indeks dizisine okundu, bu dizi `qsort` ve fonksiyon işaretçisiyle verilen karşılaştırma fonksiyonuyla sıralandı ve kayıtlar `fseek` ile indeks sırasında okunup yazdırıldı. Böylece dosya fiziksel olarak sıralanmadan ve aynı dosya için birden çok ölçüte göre sıralı erişim sağlanabildi; `sizeof` kullanımı, dönüş değerlerinin denetimi ve dosya sınırlarının dışına çıkmamak boyunca vurgulandı.

Son bölümde dosyaları yönetmek için `remove`, `rename`, `tmpfile` ve `tmpnam` fonksiyonları tanıtıldı; tarihe göre sıralama için ikinci bir karşılaştırma fonksiyonu yazma denemesi, indeks yapısının da değişmesi gerektiği için derste tamamlanmadı. Hoca bu dersle dönemin konularının tamamlandığını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
