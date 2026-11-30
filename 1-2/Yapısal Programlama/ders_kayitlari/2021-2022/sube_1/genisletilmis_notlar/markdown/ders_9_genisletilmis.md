# Ders 9 Genişletilmiş Notu: Katarlar ve Karakterler, string.h Fonksiyonları, Örüntü Arama ve Çok Boyutlu Diziler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki dersten hatırlatma
- 2. Karakter ile katar arasındaki fark
- 3. Katarı klavyeden okumak ve sabit dizi boyutu sorunu
- 4. Katar uzunluğu: strLen ve strlen
- 5. string.h fonksiyonları
- 6. strcmp ve strncmp denemeleri
- 7. Büyük/küçük harf çevirme
- 8. Örüntü arama (pattern matching)
- 9. Büyük/küçük harfe duyarsız karşılaştırma: strcmpic
- 10. Çok boyutlu diziler
- 11. İşaretçi dizileri
- Örnek Sorular
- Dersin Toparlaması

## 1. Önceki dersten hatırlatma

Bir önceki derste katarlara (string) giriş yapılmıştı. C dilinde katar ayrı bir veri türü değildir; sonu null karakteriyle (`'\0'`) biten bir karakter dizisi olarak ele alınır. Çift tırnak içinde yazılıp bir işaretçiye atanan katarın sabit bir katar (constant string) olduğu, işaretçi üzerinden bu katarın içeriğinin değiştirilemeyeceği görülmüştü. Ardından dinamik bellek yönetimine giriş yapılmış, belli boyutta bir alan alınıp bu alana doğrudan işaretçi üzerinden erişilebileceği gösterilmişti. Böyle bir alana işaretçi aritmetiğiyle (`*(p+3)`) de köşeli parantezle (`p[3]`) de erişilebilir; ikisi aynı yere çıkar.

## 2. Karakter ile katar arasındaki fark

### 2.1 Slayttaki kurallar

Temel fark yazımdadır: tek karakter tek tırnakla, birden fazla karakterden oluşan katar çift tırnakla gösterilir. Hoca slayttaki satırların bir program akışı değil, ayrı ayrı komutlar olarak okunması gerektiğini belirtti (ekrandan, 00:10:00):

```text
Chars
char ch = 'a';      // one byte is allocated for 'a'
*p = 'a';           // OK
p = 'a';            // Illegal
Strings
char *p = "a";      // two bytes allocated for "a"
*p = "a";           // INCORRECT
p = "a";            // OK
```

- `char ch = 'a';` için bellekte bir bayt ayrılır. Bu gözün içinde küçük `a` harfinin ASCII kodu olan 97 durur. Büyük `A` 65'tir, küçük harf büyükten 32 fazladır.
- Bir `char *p` tanımlıysa `*p = 'a';` yazılabilir: işaretçinin gösterdiği adresteki göze `'a'` yazılır.
- `p = 'a';` yazılamaz, çünkü `p` işaretçinin kendisidir, yani bir adrestir; bir adres alanına karakter değeri atanmak istenmektedir.
- `"a"` ise iki bayt kaplar: biri `'a'` için, ikincisi katarın sonunu gösteren `'\0'` için.
- Katarda durum tersine döner: `p = "a";` doğru, `*p = "a";` yanlıştır.

### 2.2 Programda deneme

Hoca bu kuralları Dev-C++'ta bir projede denedi. `char ch = 'a';` tanımı ve bir `printf` sorunsuz çalıştı (ekrandan, 00:15:00). Ardından `char *p;` tanımlayıp `*p = 'a';` yazdığında program çalışma anında takıldı; hoca bir süre nedenini aradı. `p = &ch;` ile işaretçiyi `ch`'yi gösterecek hale getirince sorun kalmadı. Önce `printf`'e `*p` yerine `p` verdiği için ekrana adresin bayt değerine denk gelen anlamsız bir karakter bastı; `*p` yazınca doğru karakter göründü.

> **Ders sonrası not:** Hoca çökmenin nedenini derste bulamadı ve dersin sonunda (02:24–02:26 arası) aynı denemeye dönüp yine takıldı. Büyük olasılıkla neden, `char *p;` ile tanımlanan işaretçinin hiçbir geçerli yeri göstermeden (başlatılmadan) kullanılmasıdır. Başlatılmamış bir işaretçinin gösterdiği yere yazmak tanımsız davranıştır ve çoğu zaman programı çökertir. Slayttaki `*p = 'a'; // OK` satırı, `p`'nin daha önce geçerli bir göze (ör. `p = &ch;`) işaret ettiği varsayımıyla doğrudur.

`p = 'a';` satırı derlendiğinde derleyici "integer'dan pointer'a dönüşüm olmadan atama" uyarısı verdi. Hoca "integer" denmesinin sebebinin karakterin arka planda bir baytlık bir sayı olması olduğunu açıkladı.

### 2.3 Sembolik isim, adres ve değer tablosu

Hoca durumu bir tabloyla açıkladı (ekrandan, 00:20:00):

| Sembolik isim | Adres | Değer |
|---|---|---|
| `char *p;` | 1000 | 1002 |
| `'a'` | 1002 | `'a'` |

`p` işaretçisi 1000 adresindeki gözdür. Sabit karakter `'a'` bellekte 1002 adresine yerleştirildiyse ve `p` onu gösteriyorsa, `p`'nin içindeki değer 1002'dir. Bu durumda yalnız `p` demek 1000 numaralı gözü (yani içindeki 1002 adresini) ifade eder; `*p` ise "1002 adresine git ve oradaki değere bak" demektir. Bir gözün adresi fiziksel olarak bellekte belirlenmiştir ve değiştirilemez; bu yüzden karakter atamasında `*p` kullanılmalıdır.

> **Hocanın vurgusu:** Biri adres, biri değer. Adrese değer atayamazsınız; değere değer atayabilirsiniz.

Katar durumunda ise `char *p = "a";` yazıldığında `"a"` sabit katarının başlangıç adresi `p`'ye atanır. Ekrana basarken `%s` kullanılmalı ve `printf`'e `p` (adres) verilmelidir.

## 3. Katarı klavyeden okumak ve sabit dizi boyutu sorunu

### 3.1 Dizi kapasitesi neden sorun?

Katarlarla önce karakter dizisi üzerinden, sonra işaretçi üzerinden çalışılacaktır. Dizide kapasite en başta sabit bir değer olarak verilir ve sonradan değiştirilemez. Hoca bunu insan adları örneğiyle anlattı: iki adı ve iki soyadı olan birinin tam adı için ad başına 8, soyad başına 12 karakter düşünülse 16 + 24 = 40 karakter eder; aradaki boşluklar ve daha uzun adlar düşünülünce 64 karakter ayırmak gerekebilir. Ama adı ve soyadı toplam 6 harf olan bir kullanıcı için 64 karakterin 58'i boşa gider. Dizilerle çalışırken ortalama değil, olabilecek en uzun değer için yer ayırmak zorunluluğu bu yüzden dinamik bellek yönetimine ihtiyaç doğurur.

### 3.2 scanf ile katar okuma

Katar okumak için `scanf` `%s` ile kullanılır. Tek bir karakter ya da sayı okurken değişkenin başına `&` konur, çünkü `scanf` ikinci parametre olarak adres bekler. Dizi adı ise tek başına dizinin ilk elemanının adresi gibi davrandığı için başına `&` konmaz: `scanf("%s", str);`.

`scanf`'in bir "huyu" vardır: girişte boşluk varsa boşluğu katarın sonu kabul eder. Hoca iki kelimelik bir ad girdiğinde ekrana yalnız ilk kelimenin basıldığını gösterdi (ekrandan, 00:30:00). Giriş yine Enter'a basılarak bitirilir, ama boşluktan sonrası alınmaz. Hoca diğer katar fonksiyonlarında böyle bir "boşluk alerjisi" olmadığını, boşluklu katarlarla çalışmak gerekirse birleştirme (`strcat`) gibi yollar kullanılabileceğini söyledi.

## 4. Katar uzunluğu: strLen ve strlen

### 4.1 Kendi fonksiyonumuz

`string.h` kütüphanesinde katar işlemleri için hazır fonksiyonlar vardır; ama işaretçi ve dizi üzerinden karakter işlemeyi öğrenmek için önce katar uzunluğunu bulan fonksiyon elle yazıldı. Burada aranan dizinin kapasitesi değil, içine yazılmış katarın uzunluğudur. Algoritma: ilk gözden başla, `'\0'` görene kadar bir sonraki göze geç; null karakterin bulunduğu indis katarın uzunluğudur.

Kod (ekrandan, 00:35:00):

```c
int strLen( char *str ) {
    int i=0;
    while( str[i] != '\0' ) {
        i++;
    }
    return i;
}
int main(int argc, char *argv[])
{
    char str[MAX_CHAR];
    printf("Enter a string: ");
    scanf("%s",str);
    printf("You wrote:");
    printf("%s\n",str);
    printf("Length: %d", strLen(str));

    system("pause"); return 0;
}
```

Hoca parametreyi bilerek `char *` olarak seçti: böylece fonksiyona hem bir dizi hem de `malloc` ile yer ayrılmış bir işaretçi verilebilir. Parametre dizi olarak tanımlansaydı o dizinin kapasitesine bağlı kalınabilirdi. Parametre işaretçi olsa da fonksiyon içinde `str[i]` gösterimi kullanılabilir. Çağırırken dizinin adı doğrudan yazılır: `strLen(str)`.

### 4.2 Deneme ve strlen ile karşılaştırma

9 karakterlik bir girişte fonksiyon 9 verdi. Araya boşluk konunca ilk kelimenin uzunluğu olan 5 çıktı. "Belki sizin yazdığınız fonksiyonda bir terslik vardır" itirazına karşı hoca `string.h`'yı ekleyip hazır `strlen` fonksiyonunu da çağırdı (kendi fonksiyonunu büyük L ile `strLen` diye adlandırmıştı). İkisi de 9, boşluklu girişte ikisi de 5 verdi; yani sorun `scanf`'tedir. Son olarak katar kullanıcıdan alınmak yerine koda `char *p = "..."` ile boşluklu bir sabit katar olarak yazıldı; iki fonksiyon da 10 karakterlik bu katarın uzunluğunu doğru hesapladı.

## 5. string.h fonksiyonları

Slayttaki fonksiyonlar (ekrandan, 00:40:00):

```c
char* strcpy(char* szCopyTo, const char* szSource)
char* strncpy(char* szCopyTo, const char* szSource, size_t sizeMaxCopy)
char* strcat(char* szAddTo, const char* szAdd)
char* strncat(char* szAddTo, const char* szAdd, size_t sizeMaxAdd)
int strcmp(const char* sz1, const char* sz2)
int strncmp(const char* sz1, const char* sz2, size_t sizeMaxCompare)
```

Fonksiyon adları kısaltmadır: `cpy` copy, `cat` concatenate (birleştirme), `cmp` compare, parametrelerdeki `sz` katar (sıfırla biten), `size_t`'deki `t` ise type anlamına gelir.

- **`strcpy`:** İkinci parametredeki katarı birinci parametredeki adrese kopyalar. Sıralama atama gibidir: atanacak yer solda (önce), atanacak değer sağda (sonra). Hoca slayttaki `szCopyTo` adındaki `sz`'nin "size" gibi okunabileceğini, ama aslında yalnız bir işaretçi olduğunu belirtti.
- **`strncpy`:** Katarın tamamı değil, en fazla n karakteri kopyalanacaksa kullanılır. Üçüncü parametre bayt cinsindendir, ama her karakter bir bayt olduğu için kopyalanacak karakter sayısı yazılır.
- **`strcat`:** İkinci katarı birincinin sonuna ekler. Kopyalama eski içeriği silip yenisini yazar; birleştirme eski içeriği korur ve yenisini sonuna ekler. `strncat` bunu belli sayıda karakter için yapar.
- **`strcmp`:** İki katarı sözlük sırasına göre karşılaştırır. Karşılaştırma ASCII koduna göre yapılır ve büyük/küçük harf duyarlıdır. ASCII tablosunda önce büyük harfler, sonra küçük harfler geldiği için tek karakterlik `"A"` katarı `"a"`'dan küçüktür; en sondaki büyük harf `Z` bile en baştaki küçük harf `a`'dan önce gelir. Harfler aynı türdense, A ile başlayan bir ad Y ile başlayan bir addan önce (küçük) gelir. Fonksiyon `int` döndürür: hocanın anlatımıyla birinci küçükse -1, büyükse +1, eşitse 0. `strncmp` karşılaştırmayı en fazla n karaktere kadar yapar.

> **Ek bilgi (derste anlatılmadı):** Hoca, Unicode destekleyen bir C ortamında karakterin bir bayttan büyük olabileceğinden söz etti. C standardında geniş karakterler için `wchar_t` türü ve `wcslen`, `wcscpy` gibi ayrı fonksiyonlar vardır; `wchar_t`'nin boyutu derleyiciye göre (ör. 2 ya da 4 bayt) değişir.

## 6. strcmp ve strncmp denemeleri

### 6.1 Temel karşılaştırmalar

Hoca iki sabit katar tanımlayıp `strcmp` sonucunu yazdırdı (ekrandan, 00:50:00):

```c
int main(int argc, char *argv[])
{
    char *p1="ankara";
    char *p2="Istanbul";
    printf("p1:%s\n",p1);
    printf("p2:%s\n",p2);
    printf("p1:%d\n",&p1);
    printf("p2:%d\n",&p2);
    printf("Sonuc: %d\n", strcmp(p1,p2));

    system("pause"); return 0;
}
```

Karede görülen hal, hocanın deneme sırasında katarları birkaç kez değiştirdiği anlardan biridir. Denemeler ve sonuçları:

- `p1 = "Ankara"`, `p2 = "Istanbul"`: büyük `A` sözlükte önce geldiği için birinci küçük, sonuç -1.
- Parametreler ters verilince ("Istanbul", "Ankara"): `I` harfi `A`'dan sonra geldiği için sonuç +1. Eşitlik hangi harfte bozulursa karar orada verilir.
- `strcmp(p1, p1)`: aynı katar, sonuç 0.
- İki ayrı işaretçiye ayrı ayrı "Ankara" yazıldı. Bunlar bellekte farklı yerlerde duran iki ayrı sabit katardır; hoca bunu göstermek için adreslerini de yazdırdı (iki adres birbirinden birkaç bayt farklı çıktı). İçerikler aynı olduğu için sonuç yine 0 oldu. `strcmp` adresleri değil içerikleri karşılaştırır.
- İlk harfleri aynı, ikinci harfleri farklı iki katar ("Ankara" ve ikinci harfi `d` olan bir katar): `n` harfi `d`'den sonra geldiği için birinci büyük, sonuç +1.
- "Ankara"nın baş harfi küçük yazılınca ("ankara" ile "Istanbul"): küçük harfler ASCII'de büyüklerden sonra geldiği için birinci büyük, sonuç +1.

> **Ders sonrası not:** Hoca `strcmp`'nin -1, 0 ya da +1 döndürdüğünü söyledi. C standardı yalnız sonucun işaretini garanti eder (negatif, sıfır, pozitif). Bazı derleyici ve kütüphanelerde dönen değer ilk farklı karakterlerin kod farkı olabilir. Bu yüzden karşılaştırmada `== -1` yerine `< 0` yazmak büyük olasılıkla daha güvenlidir.

`printf("p1:%d\n", &p1);` satırı işaretçi değişkenin kendi adresini yazdırır, katarın adresini değil. Katarın bulunduğu adres için `p1` yazdırılmalıdır.

### 6.2 strncmp

"Ankara" ile ikinci harften itibaren büyük harfle yazılmış "ANKARA" karşılaştırıldı. Farklılık ikinci harfte başlar; büyük harfler önce geldiği için `strcmp` "Ankara"yı büyük bulur ve +1 döndürür. `strncmp(p1, p2, 1)` ise yalnız ilk karaktere bakar; ikisinde de ilk harf `A` olduğu için 0 döndürür.

Bu noktada hoca, büyük/küçük harf ayrımı yapmadan karşılaştırma yapan bir fonksiyon yazılıp yazılamayacağını sordu ve bunu aradan sonraya bıraktı.

## 7. Büyük/küçük harf çevirme

### 7.1 Fikir

Java'daki `compareToIgnoreCase` gibi bir karşılaştırma için akla gelen yol, iki katarı da karşılaştırmadan önce büyük (ya da küçük) harfe çevirmektir. Ama hoca asıl katarların değişmesini istemedi: "Ankara" ilk harfi büyük, diğerleri küçük olarak yazıldıysa öyle kalmalıdır. Bu kısıt aklımızda tutularak önce harf çevirme fonksiyonlarına geçildi.

### 7.2 ASCII kodları

Hoca harflerin kodlarını görmek için kısa bir program yazdı: `char a='a', z='z', A='A', Z='Z';` ve `%d` ile yazdırma. Değişken adları büyük/küçük harf duyarlı olduğu için `a` ile `A` ayrı değişkenlerdir. Çıktı: `a` = 97, `z` = 122, `A` = 65, `Z` = 90.

Çevirme yalnız harflere uygulanmalıdır. Boşluğun büyüğü küçüğü yoktur; tire, artı gibi karakterler de değiştirilirse yanlış sonuç elde edilir. Küçük harfe çevirmek için yalnız 65–90 aralığındaki karakterlere 32 eklenir; büyük harfe çevirmek için yalnız 97–122 aralığındaki karakterlerden 32 çıkarılır.

### 7.3 Hazır koddaki hata ve düzeltme

Hocanın önceden hazırladığı kodda (başka bir örnekten, matris üzerinde çalışan sürümden alınmıştı) sınırlar şöyleydi (ekrandan, 01:05:00):

```c
void toUpperCase( char *p ) {
    int j;
    for( j=0; j<SIZE; j++ ) {
        if( *p >= 97 && *p <= 123 )
            *p -= 32;
        p++;
    }
}
void toLowerCase( char *p ) {
    int j;
    for( j=0; j<SIZE; j++ ) {
        if( *p >= 65 && *p <= 91 )
            *p += 32;
        p++;
    }
}
```

Hoca 123 ve 91 sınırlarının bir fazla olduğunu ("off by one" hatası) belirtip 122 ve 90 yaptı. Ayrıca bu kod sabit `SIZE` uzunluğu için yazılmıştı; her uzunlukta katarla çalışması için null sonlandırmaya göre yazılması daha doğrudur. Önce `while( p[i] != '\0' )` gibi bir dizi gösterimi denendi, sonra indis değişkenine gerek olmadığı görülüp tamamen işaretçi gösterimine geçildi (ekrandan, 01:15:00):

```c
void toUpperCase( char *p ) {
    while( *p != '\0' ) {
        if( *p >= 97 && *p <= 122 )
            *p -= 32;
        p++;
    }
}
void toLowerCase( char *p ) {
    while( *p != '\0' ) {
        if( *p >= 65 && *p <= 90 )
            *p += 32;
        p++;
    }
}
```

Mantık: `*p` null olmadığı sürece, karakter uygun aralıktaysa değerini değiştir, sonra `p++` ile bir sonraki karaktere geç.

### 7.4 Derste takılan çağrı

Hoca `toUpperCase(p1)` çağrısını denediğinde program çalışma anında takıldı. Parametreye `*p1`, `&p1` gibi farklı biçimler denendi; sorun çözülemeyince örnek bırakıldı ve hoca nedenini sonraki derste göstereceğini söyledi.

> **Ders sonrası not:** O anda `p1`, `char *p1 = "...";` biçiminde tanımlanmış bir sabit katarı gösteriyordu. Büyük olasılıkla takılmanın nedeni sabit katarın (string literal) içeriğinin değiştirilmeye çalışılmasıdır; bu tanımsız davranıştır ve çoğu sistemde salt okunur bellek nedeniyle program çöker. Değiştirilecek katar `char s[] = "Ankara";` gibi bir dizide ya da `malloc` ile açılmış bir alanda tutulmalıdır. Aynı derste `strcmpic` fonksiyonunun `malloc` ile açılmış kopyalar üzerinde sorunsuz çalışması (Bölüm 9) bu açıklamayı destekler.

## 8. Örüntü arama (pattern matching)

### 8.1 Problem

Kullanıcıdan iki katar alınır. İkinci katar birincinin içinde geçiyorsa hangi indisten itibaren geçtiği döndürülür; geçmiyorsa -1 döndürülür. Hoca, kodlamadan önce algoritmayı bir tablo üzerinde konuşmanın önemini vurguladı.

### 8.2 Algoritmanın tabloda işlenmesi

Örnek veri (ekrandan, 01:20:00 ve 01:25:00):

| İndis | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 |
|---|---|---|---|---|---|---|---|---|---|---|
| `*ptr1` | a | b | c | d | e | f | b | c | e | t |
| `*ptr2` | b | c | e | | | | | | | |

- `ptr1`'in uzunluğu 10, `ptr2`'nin uzunluğu 3'tür. Aramaya 0 indisinden başlanır ve 10 − 3 = 7 indisine kadar (dahil, `<=`) bakmak yeter; 8. indisten sonra kalan iki karaktere `ptr2` sığmaz.
- İndis 0: `a` ile `b` aynı değil. `ptr1` bir ilerler, `ptr2` başta kalır.
- İndis 1: `b` = `b`, eşleşme. İki işaretçi de ilerler: `c` = `c`, eşleşme. Bir daha ilerlenir: `d` ≠ `e`, uyuşmazlık.
- Uyuşmazlıkta `ptr2` başına dönmelidir; yani eşleşme sayısı (2) kadar geri çekilir. `ptr1` ise aramaya bir sonraki indisten (2) devam etmelidir; yani eşleşme sayısının bir eksiği kadar geri çekilir. Hoca bunu "ikisini aynı sayı kadar geri al, sonra ana katarı bir ilerlet" diye de ifade etti.
- İndis 2, 3, 4, 5: `c`, `d`, `e`, `f` harflerinin hiçbiri `b` değil.
- İndis 6: `b` = `b`, `c` = `c`, `e` = `e`. Eşleşme sayısı `ptr2`'nin uzunluğuna (3) ulaştı; fonksiyon 6 döndürür.

### 8.3 Kod: birinci sürüm

<!-- BELİRSİZ: indexOfV1 fonksiyonunun gövdesi incelenen karelerde tam görünmüyor; aşağıdaki kod hocanın 01:25–01:28 arasındaki anlatımına göre kuruldu. Ekrandaki kodla satır satır aynı olmayabilir. -->

Hocanın anlattığı yapı: dış döngü `i` ile 0'dan uzunluk farkına kadar gider; içteki `while`, karakterler eşit olduğu ve eşleşme sayısı ikinci katarın uzunluğuna ulaşmadığı sürece eşleşme sayısını artırır ve iki işaretçiyi de ilerletir. `while`'dan iki sebeple çıkılır: harfler uyuşmadığında ya da eşleşme sayısı ikinci katarın uzunluğuna eşit olduğunda. İkinci durumda katar bulunmuştur ve `i` döndürülür. Birinci durumda `ptr1` eşleşme sayısının bir eksiği kadar, `ptr2` eşleşme sayısı kadar geri çekilir ve eşleşme sayısı sıfırlanır. Döngü biterse -1 döndürülür.

Anlatıma göre kurulan ve ajan tarafından `gcc -Wall` ile derlenip test edilen sürüm (derste yazılan kodun birebir kopyası değildir):

```c
int indexOfV1( char *ptr1, char *ptr2 ) {
    int i, match = 0;
    int len1 = strlen(ptr1), len2 = strlen(ptr2);
    for( i=0; i<=len1-len2; i++ ) {
        while( *ptr1 == *ptr2 && match < len2 ) {
            match++;
            ptr1++;
            ptr2++;
        }
        if( match == len2 )
            return i;
        ptr1 -= match-1;
        ptr2 -= match;
        match = 0;
    }
    return -1;
}
```

`match` 0 iken `ptr1 -= match-1` ifadesi `ptr1`'i bir ilerletir; böylece eşleşme yokken de ana katarda bir sonraki karaktere geçilir.

Ana program (ekrandan, 01:45:00; dizi boyutu için `#define MAX_CHAR 12` kullanıldı, çünkü 10 karakterlik örnek katar ve `'\0'` sığmalıdır):

```c
int main(int argc, char *argv[])
{
    char str1[MAX_CHAR], str2[MAX_CHAR];
    printf("Enter the 1st string (Max. %d characters): ", MAX_CHAR);
    scanf("%s",str1);
    printf("Enter the 2nd string (Max. %d characters): ", MAX_CHAR);
    scanf("%s",str2);
    printf("Found at: %d\n", indexOfV1(str1,str2));
    printf("Found at: %d\n", indexOfV2(str1,str2));
    printf("Compared: %d\n", strcmpic(str1,str2));
    printf("str1: %s\n", str1);
    printf("str2: %s\n", str2);

    system("pause"); return 0;
}
```

Bu kare, dersin sonraki aşamasındaki tam halidir; ilk denemede yalnız `indexOfV1` satırı vardı.

### 8.4 Sınamalar

Hoca fonksiyonu farklı durumlarla sınadı:

- "abcdefbcet" içinde "bce": 6 (ekrandan, 01:30:00).
- Aranan katar ana katarın en başında geçerken ("abc"): 0.
- Ana katarın sonlarına doğru geçen bir katar: doğru indis bulundu. <!-- BELİRSİZ: bu denemede kullanılan katarlar altyazıda bozuk; hoca bir yerde 6, ikinci sürümle denerken 4 indisini okudu. -->
- Ana katarda olmayan bir katar: -1.

Hoca, test ederken yalnız ortadaki bir eşleşmeyi değil, baştaki ve sondaki eşleşmeyi ve hiç eşleşme olmayan durumu da denemenin gerektiğini gösterdi.

### 8.5 Kod: strstr ile ikinci sürüm

`string.h`'daki `strstr` fonksiyonu, ikinci katarın birincinin içinde başladığı yeri gösteren bir `char *` döndürür; bulamazsa null işaretçi döndürür. Ancak problem indis istemektedir. Hoca bunu adreslerle açıkladı: `ptr1` 1000 adresinden başlıyorsa ve `strstr` 1006 adresini döndürüyorsa, iki adresin farkı olan 6 aranan indistir (ekrandan, 01:35:00 ve 01:40:00):

```c
int indexOfV2( char *ptr1, char *ptr2) {
    char *ptr;
    ptr = strstr(ptr1, ptr2);
    if( ptr != NULL )   return ptr-ptr1;
    else                return -1;
}
```

İki sürüm aynı girişlerde aynı sonuçları verdi: baştaki eşleşmede 0, olmayan katarda -1. Hoca, fonksiyonu doğru yazmanın yanında doğru çağırmanın da bir sorun olabildiğini, derste daha önce karşılaşılan güçlüklerin bunu gösterdiğini söyledi.

## 9. Büyük/küçük harfe duyarsız karşılaştırma: strcmpic

Aradan önce bırakılan soruya dönüldü: `strcmp`'nin büyük/küçük harf ayrımı yapmayan bir sürümü. Fonksiyonun adı "ignore case" kısaltmasıyla `strcmpic` konuldu. Asıl katarlar değişmemelidir; bu yüzden fonksiyon önce `malloc` ile iki yeni alan açar, `strcpy` ile katarları bu alanlara kopyalar, kopyaları büyük harfe çevirir ve `strcmp` ile karşılaştırır.

Fonksiyonun ilk satırı karede görünüyor (ekrandan, 01:40:00): `char *ptr1U = (char*)...`. Hocanın sözlü anlattığı tamamlanmış hali (anlatımdan kuruldu, ajan tarafından derlendi):

```c
int strcmpic( char *ptr1, char *ptr2 ) {
    char *ptr1U = (char*) malloc(MAX_CHAR);
    char *ptr2U = (char*) malloc(MAX_CHAR);
    strcpy(ptr1U, ptr1);
    strcpy(ptr2U, ptr2);
    toUpperCase(ptr1U);
    toUpperCase(ptr2U);
    return strcmp(ptr1U, ptr2U);
}
```

- `malloc` `void *` döndürdüğü için `(char*)` ile dönüştürülür.
- Ayrılan alan `MAX_CHAR` karakter kadardır; karakter bir bayt olduğu için `MAX_CHAR * 1` bayt yeterlidir.
- `toUpperCase` önceki projeden kopyalandı.

Deneme: birinci katar "Ankara", ikinci katar tamamı büyük "ANKARA". Sonuç 0 çıktı. Ardından iki katar yeniden yazdırıldı: "Ankara" ve "ANKARA" değişmeden kalmıştı. Yani hem harf ayrımı yapmadan karşılaştırma hem de asıl katarları koruma hedefi sağlandı.

> **Ek bilgi (derste anlatılmadı):** Bu fonksiyonda `malloc` ile açılan iki alan hiç `free` edilmiyor; fonksiyon her çağrıldığında bellek sızıntısı oluşur. `strcmp` sonucu bir değişkende tutulup iki alan `free` edildikten sonra döndürülmelidir. Ayrıca katar `MAX_CHAR`'dan uzunsa `strcpy` ayrılan alanın dışına yazar; uzunluk `strlen(ptr1) + 1` ile hesaplanabilir.

## 10. Çok boyutlu diziler

### 10.1 Kullanım alanları

Diziler bir, iki, üç ya da daha çok boyutlu olabilir. İki boyutlu diziler matris olarak kullanılır. Üç boyutlu diziler, örneğin bir küpün bir noktadan ısıtılıp ısının küp boyunca yayılmasının simülasyonu gibi x, y, z koordinatlı problemlerde gerekir. Dört ve daha yüksek boyutları zihinde canlandırmak zordur, ama bilgisayarda teorik olarak istenen sayıda boyut tanımlanabilir.

### 10.2 int ar[5][3]

Slayt (ekrandan, 02:05:00):

```text
In the following, ar is a 5-element array of 3-element arrays
    int ar[5][3];
  the array reference            ar[1][2]
  is interpreted as              *(ar[1]+2)
  which is further expanded to   *(*(ar+1)+2)
In the following, x is a 3-element array of 4-elemet arrays
of 5-element arrays
    char x[3][4][5];
```

İlk sayı satır, ikinci sayı sütun sayısıdır: 5 satır, 3 sütun. İndisler sıfırdan başladığı için `ar[1][2]` ikinci satırın üçüncü sütunudur. Hoca bunu bir tabloda çizdi ve `ar[5][3]`'ün 3 elemanlı 5 tane tek boyutlu dizi gibi düşünülebileceğini anlattı: `ar[0]` 3 elemanlı bir dizi, `ar[1]` 3 elemanlı bir dizi, ..., `ar[4]` 3 elemanlı bir dizi.

Dönüşüm adımları:

- `ar[1]` bir dizidir; onun 2 indisli elemanı `ar[1]`'in başlangıç adresinden iki göz ileridedir. Yalnız `ar[1] + 2` yazmak adres verir; içerik için başına `*` konur: `*(ar[1]+2)`.
- Aynı kural `ar[1]`'e de uygulanır: köşeli parantez kaldırılıp `+` yapılır, paranteze alınıp başına `*` eklenir: `*(*(ar+1)+2)`.
- Elemanlar bellekte satır satır art arda durur: her satırda 3 eleman olduğu için başlangıca 3 eklemek `ar[1][0]`'a, 5 eklemek `ar[1][2]`'ye götürür. Bu yüzden aynı göz `*(*ar + 5)` ile de gösterilebilir (1·3 + 2 = 5). <!-- BELİRSİZ: hocanın bu ifadeyi yazdığı an altyazıda bozuk ("Yıldız Ar-6-5"); ifade anlatılan 5 göz ilerleme mantığından kuruldu. -->

Genelde satır ve sütun indisinin göründüğü gösterimler daha kullanışlıdır. Ama örneğin matristeki bütün elemanların toplamını, en küçüğünü ya da en büyüğünü bulmak gerekiyorsa, iki iç içe döngü yerine 3 × 5 = 15 elemanlık tek bir döngü (0'dan 14'e) kurulup en yalın görünen tek indisli gösterim kullanılabilir.

> **Hocanın vurgusu:** Önce satır, sonra sütun. `ar + 1` 1 indisli satır, sonra `+ 2` 2 indisli sütun demektir. Parantezlerin yeri karıştırılmamalıdır.

Hoca parantezlerin yeri değiştirilince (örneğin `*(*(ar+1))+2` gibi bir dağılımla ya da değer üzerinden tekrar `*` alınınca) ifadenin "değerin değeri" anlamına gelebileceğini, yani bir gözdeki sayıyı adres sayıp o adrese gitmeye çalışacağını gösterdi. Bu durumda ya erişim hatası alınır ya da program bir yerde takılıp kalır ve hatanın nedeni anlaşılamaz.

### 10.3 Üç boyutlu dizi

`char x[3][4][5];` tanımında yalnız `[4][5]` olsaydı 4 satır, 5 sütunluk bir matris olurdu. Üç boyutlu tanım, 4 × 5'lik matrislerden 3 tanesinin üst üste konması anlamına gelir. Aynı işaretçi aritmetiği burada da uygulanabilir.

### 10.4 Çok boyutlu dizilere ilk değer verme

Tek boyutlu dizilerdeki gibi süslü parantez kullanılır, ama değerlerin nasıl yerleştirildiği önemlidir. Hocanın elde etmek istediği 5 × 3 matrisin ilk üç satırı `1 2 3`, `4 0 0`, `5 6 7`, kalan iki satırı sıfırdır. Bunu açıkça yazmanın doğru yolu iç içe süslü parantezdir (hoca bunu not defterinde yazdı):

```c
int ar[5][3] = {
    { 1, 2, 3 },
    { 4, 0, 0 },
    { 5, 6, 7 },
    { 0, 0, 0 },
    { 0, 0, 0 }
};
```

Slayttaki örneklerin gösterdiği iki kural:

- İç içe süslü parantezde bir satır için eksik değer verilirse (ör. ikinci satır için yalnız `{4}`), o satırın kalan elemanları 0 olur. Hiç yazılmayan satırlar da sıfırla doldurulur.
- Tek süslü parantez kullanılırsa değerler sol üst köşeden (0. satır, 0. sütun) başlayarak soldan sağa, satır satır yerleştirilir. Kodu yazarken alt satıra geçmek derleyici için bir anlam taşımaz; boşluk ve satır sonu gibi beyaz alan (whitespace) karakterleri yalnız okuyan içindir. Kalan elemanlar 0 olur.

<!-- BELİRSİZ: slayttaki ilk değer örneklerinin tam metni incelenen karelerde görünmüyor; kurallar hocanın sözlü anlatımından alındı. -->

Ajanın `gcc` ile yaptığı kontrol: `int ar[5][3] = {{1,2,3},{4},{5,6,7}};` satırları `1 2 3 / 4 0 0 / 5 6 7 / 0 0 0 / 0 0 0` verir; `int br[5][3] = {1,2,3,4,5,6,7};` ise `1 2 3 / 4 5 6 / 7 0 0 / 0 0 0 / 0 0 0` verir.

## 11. İşaretçi dizileri

### 11.1 Tanım ve bellek görünümü

Normal diziler gibi işaretçi dizileri de tanımlanabilir. Slayt (ekrandan, 02:15:00):

```c
char *ar_of_p[5];
char c0 = 'a';
char c1 = 'b';

ar_of_p[0] = &c0;
ar_of_p[1] = &c1;
```

`char *ar_of_p[5];` tek bir işaretçi değil, `ar_of_p[0]`'dan `ar_of_p[4]`'e kadar 5 işaretçi tanımlar. Slayttaki bellek görünümü:

| Eleman | Adres | Bellek |
|---|---|---|
| `ar_of_p[0]` | 0x1000 | 2000 |
| `ar_of_p[1]` | 0x1004 | 2001 |
| `ar_of_p[2]` | 0x1008 | undefined |
| `ar_of_p[3]` | 0x100C | undefined |
| `ar_of_p[4]` | 0x1010 | undefined |
| `c0` | 0x2000 | `'a'` |
| `c1` | 0x2001 | `'b'` |

Dizi olduğu için işaretçiler art arda gözlere yerleşir; slaytta her biri 4 bayt yer kaplıyor. `c0` ve `c1` başka bir yerde, 2000 ve 2001 adreslerinde duruyor. `ar_of_p[0] = &c0;` yazılınca `ar_of_p[0]` işaretçisinin içinde `c0`'ın adresi (2000) bulunur; `ar_of_p[1] = &c1;` ile `ar_of_p[1]`'in içinde 2001 olur. Diğer üç işaretçi tanımsızdır. Hoca bir `char *` için neden 4 bayt ayrıldığını derste deneyerek görmek gerektiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** İşaretçinin boyutu karakter türüne değil adres genişliğine bağlıdır: 32 bit sistemlerde genelde 4 bayt, 64 bit sistemlerde 8 bayttır. Slayttaki 4 baytlık adımlar 32 bitlik bir derleme varsayar.

Hoca işaretçinin işaretçisi (pointer to pointer) konusuna, dinamik bellek yönetimi işlenmeden örneklerin pek anlamlı olmayacağını söyleyerek girmedi.

### 11.2 Dev-C++ denemesi

Hoca yeni bir proje açıp slayttaki tanımları yazdı (ekrandan, 02:20:00), sonra bir döngüyle işaretçileri ve gösterdikleri karakterleri yazdırdı (ekrandan, 02:25:00):

```c
#include <stdio.h>
#define SIZE 5

int main(int argc, char *argv[])
{
    int i;
    char *p;
    char *ar_of_p[SIZE];
    char c0 = 'a';
    char c1 = 'b';
    ar_of_p[0] = &c0;
    ar_of_p[1] = &c1;
    *p = 'a';

    for( i=0; i<SIZE; i++ )
        printf("%8d\t%c\n",ar_of_p[i],*ar_of_p[i]);
    ...
```

Karede, hocanın dersin başındaki karakter denemesine dönmek için eklediği `char *p;` ve `*p = 'a';` satırları da görünüyor. Sayıların uzunlukları farklı olduğu için sekmeler hizalanmayınca hoca `%8d` ile 8 karakterlik alan kullandı. Çıktıda `ar_of_p[0]` `a`'yı, `ar_of_p[1]` `b`'yi gösterdi; tanımsız diğer işaretçilerin yanında, içlerindeki rastgele sayıların gösterdiği yerlerdeki anlamsız karakterler çıktı. Hoca "bellek adreslerinin peş peşe gitmediğini" fark etti.

> **Ders sonrası not:** Döngüde yazdırılan `ar_of_p[i]`, işaretçilerin kendi adresleri değil içlerindeki değerlerdir (gösterdikleri adresler). Bu değerlerin ardışık olması beklenmez; ilk ikisi `c0` ve `c1`'in adresleri, diğerleri tanımsız çöp değerlerdir. Dizi elemanlarının art arda durduğunu görmek için `&ar_of_p[i]` yazdırılmalıdır (adres için `%p` kullanmak da büyük olasılıkla daha doğrudur). Ayrıca tanımsız işaretçileri `*ar_of_p[i]` ile okumak tanımsız davranıştır; `*p = 'a';` satırı da Bölüm 2.2'deki aynı nedenle programı çökertebilir.

Hoca, dersin başında takıldığı karakter işaretçisi hatasına bu noktada bir kez daha döndü, ama çözümü bulamayınca konuyu sonraki derse bıraktı.

## Örnek Sorular

### Soru 1

(ekrandan, 00:10:00) Aşağıdaki satırların hangileri geçerlidir? Satırları ayrı ayrı komutlar olarak düşünün (`p` bir `char *`).

```c
char ch = 'a';
*p = 'a';
p = 'a';
char *p = "a";
*p = "a";
p = "a";
```

**Cevap (derste verildi):** `char ch = 'a';` geçerli (1 bayt). `*p = 'a';` geçerli (`p` geçerli bir yeri gösteriyorsa). `p = 'a';` geçersiz, çünkü adres alanına karakter atanır. `char *p = "a";` geçerli (2 bayt: `'a'` ve `'\0'`). `*p = "a";` yanlış, çünkü bir karakter gözüne adres atanır. `p = "a";` geçerli.

### Soru 2

(derste sözlü, 00:10:55) `char *p = "a";` için neden iki bayt ayrılır?

**Cevap (derste verildi):** Birinci bayt `'a'` karakteri, ikinci bayt katarın bittiğini gösteren null karakteri (`'\0'`) içindir.

### Soru 3

(ekrandan, 01:20:00) `ptr1 = "abcdefbcet"` içinde `ptr2 = "bce"` hangi indisten itibaren geçer? Arama en fazla hangi indise kadar sürmelidir?

**Cevap (derste verildi):** Arama 0'dan 10 − 3 = 7 indisine kadar (dahil) yapılır. İndis 1'de "bc" eşleşir ama üçüncü harfte uyuşmazlık olur; indis 6'da üç harf de eşleşir. Sonuç 6. Ajanın `gcc` ile yaptığı denemede `indexOfV1` ve `strstr` kullanan `indexOfV2` ikisi de 6 verdi.

### Soru 4

(derste sözlü, 00:51:00) Büyük/küçük harf ayrımı yapmadan iki katarı karşılaştıran bir fonksiyon yazılabilir mi? Asıl katarlar değişmemelidir.

**Cevap (derste verildi):** Evet. `malloc` ile iki kopya açılır, `strcpy` ile katarlar kopyalanır, kopyalar `toUpperCase` ile büyük harfe çevrilir ve `strcmp` ile karşılaştırılır (Bölüm 9). "Ankara" ile "ANKARA" için sonuç 0'dır, asıl katarlar değişmez.

### Soru 5

(ekrandan, 02:05:00) `int ar[5][3];` için `ar[1][2]` ifadesini işaretçi gösterimiyle yazınız.

**Cevap (derste verildi):** `*(ar[1]+2)` ve `*(*(ar+1)+2)`. Elemanlar satır satır saklandığı için tek boyutta başlangıçtan 1·3 + 2 = 5 eleman ileridedir. Ajanın `gcc` ile yaptığı kontrolde `ar[1][2]`, `*(ar[1]+2)`, `*(*(ar+1)+2)` ve `*(*ar+5)` aynı değeri verdi.

## Dersin Toparlaması

Bu derste karakter ile katar arasındaki fark, işaretçinin kendisi ile gösterdiği değer ayrımı üzerinden işlendi. `scanf` ile katar okumanın boşluk sorunu, sabit dizi boyutunun yol açtığı bellek israfı ve bu yüzden dinamik bellek yönetimine duyulan ihtiyaç anlatıldı. Katar uzunluğu, harf çevirme, örüntü arama ve büyük/küçük harfe duyarsız karşılaştırma fonksiyonları önce elle, sonra `string.h`'daki karşılıkları (`strlen`, `strstr`, `strcmp`) ile yazılıp sonuçları karşılaştırıldı. Hocanın derste takıldığı iki yer (başlatılmamış işaretçiye yazma ve sabit katarı değiştirmeye çalışma), C'de işaretçilerle çalışırken en sık yapılan hatalara örnektir.

Son bölümde çok boyutlu dizilerin bellekte satır satır saklandığı, `ar[i][j]`'nin `*(*(ar+i)+j)` biçimine dönüştürülebildiği, ilk değer verme kuralları ve işaretçi dizileri anlatıldı. İşaretçinin işaretçisi ve işaretçi dizilerinin daha anlamlı kullanımları, dinamik bellek yönetiminden sonra işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
