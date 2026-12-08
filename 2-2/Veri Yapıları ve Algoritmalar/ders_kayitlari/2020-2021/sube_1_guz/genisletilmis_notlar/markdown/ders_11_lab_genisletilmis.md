# Ders 11 Lab Genişletilmiş Notu: En Uzun Tekrar Eden Alt Dizginin C ile Bulunması (Naif Arama, Rabin-Karp, Bağlı Liste)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Problem: Genomda En Uzun Tekrar Eden Alt Dizgi
- 2. Naif (Brute Force) Dizgi Arama
- 3. Tekil Sonuçlar İçin Bağlı Liste
- 4. Rabin-Karp ile Arama
- 5. Bütün Alt Dizgilerin Üretilmesi ve İşlenmesi
- 6. Ana Program, İndisler ve Çalıştırma Sonuçları
- 7. Optimizasyon Üzerine Tartışma
- Örnek Sorular
- Dersin Toparlaması

## 1. Problem: Genomda En Uzun Tekrar Eden Alt Dizgi

Bu uygulama saati, böl ve yönet haftasında verilen son ödevin hocanın kendi yazdığı C koduyla incelenmesine ayrıldı. Ödevde bir genom, yani bir gen dizisi verilmişti. Gen dizileri adenin, guanin, sitozin ve timin harflerinden (A, G, C, T) oluşan uzun karakter dizileridir. Ödevdeki veri bir virüsün genomuydu.

Problem şudur: bu uzun dizide birden fazla kez tekrar eden alt dizgiler içinde **en uzun** olanı bulmak, kaç kez tekrar ettiğini ve hangi indislerde geçtiğini yazdırmak. Bir kez geçen alt dizginin hiçbir önemi yoktur; aday olabilmesi için en az iki kez geçmesi gerekir. Tekrarlar örtüşebilir; örtüşmeyen tekrarları bulmak ödevde bonus olarak bırakılmıştı, bu derste örtüşen sürüm gösterildi.

Hoca veriyi koda kopyaladığında dizinin beklenenden kısa göründüğünü fark etti (beklenen yaklaşık 29 000 karakterdi). Kopyalama sırasında bir kayıp olmuş olabileceğini, ama bunun algoritmayı değiştirmeyeceğini söyledi: uzun girdide yalnızca daha uzun beklenir, çünkü bütün alt dizgiler yeniden aranmak zorundadır. Kodu önce 6 karakterlik, sonra 15-20 karakterlik ve yüz küsur karakterlik kısa dizilerle denedi, en son genomun tamamıyla çalıştırdı.

> **Ders sonrası not:** Hoca T yerine U bulunmasını "DNA'larda" diye andı. U (urasil) RNA'da bulunur; DNA'da T (timin) vardır. Büyük olasılıkla virüsün RNA genomunun T harfleriyle yazılmış hâli kastediliyordu.

### 1.1 Gelişmiş veri yapıları

Bu problemin "doğru ve en temel" çözümü ağaç tabanlı yapılarla yapılır. Bir önceki teori dersinde de konuşulduğu gibi **trie** ya da **suffix tree** (sonek ağacı) kullanılabilir. Özellikle girdi alfabesi kısaysa (burada yalnız 4 harf) suffix tree ile bütün alt dizgi kombinasyonları çok etkin biçimde oluşturulabilir. Ancak bu, derste anlatılan bir konu olmadığı için öğrencilerden böyle bir uygulama beklenmiyordu; hoca bunun büyük ölçüde internetten kod almak anlamına geleceğini söyledi.

Bunun yerine derste öğrenilen araçla, yani **bir metin içinde alt dizgi (substring) arama** ile çözüm kuruldu.

> **Ek bilgi (derste anlatılmadı):** Suffix tree, bir dizginin bütün soneklerini tek bir sıkıştırılmış ağaçta tutar. En uzun tekrar eden alt dizgi, bu ağaçta en az iki yaprağı olan en derin iç düğüme karşılık gelir ve doğrusal zamanda bulunabilir.

## 2. Naif (Brute Force) Dizgi Arama

Arama fonksiyonu bir örüntü (`pat`) ve bir metin (`txt`) alır; metnin içinde örüntüyü arar. Ödevde tekrar sayısı da istendiği için fonksiyona bir sayaç (`cnt`) eklenmiştir. Fonksiyonun ekrandaki hâli (ekrandan, 00:10:00):

```c
void naiveSearch(char pat[], char txt[])
{
    int i;
    int cnt = 0;
    int M = strlen(pat);
    int N = strlen(txt);
    /* A loop to slide pat[] one by one */
    for (i = 0; i <= N - M; i++) {
        int j;
        /* For current index i, check for pattern match */
        for (j = 0; j < M; j++)
            if (txt[i + j] != pat[j])
                break;
        if (j == M) // if pat[0...M-1] = txt[i, i+1, ...i+M-1]
        {   //printf("Pattern found at index %d \n", i);
            cnt++;
        }
    }
    // for each substring with freq>1
    if (cnt>1){
        // create unique node:
        if (findNode(pat, head)==NULL){
            //no such string in list, add it
            head = insert_top(pat, cnt, head);
            printf("%s: %d \n", pat, cnt);
        }
    }
}
```

Adım adım işleyiş:

- Fonksiyona girişte sayaç sıfırlanır.
- `M` örüntünün, `N` metnin uzunluğudur; algoritmaların sözde kodlarında da hep bu adlar kullanıldı. Hız için `string.h` içindeki `strlen` kullanıldı.
- Dış döngü $i = 0$'dan $N - M$'ye kadar gider; örüntü metin üzerinde birer birer kaydırılır.
- İç döngü $j = 0$'dan $M - 1$'e kadar metin ve örüntüyü karakter karakter karşılaştırır. İlk eşitsizlikte `break` ile çıkılır.
- İç döngüden çıkıldığında `break` ile mi çıkıldığı yoksa bütün karakterler mi eşleştiği bilinmez. Bunu `j == M` kontrolü söyler: $j$, $M$'ye ulaştıysa tam eşleşme vardır. Bu durumda indis yazdırılabilir ya da bir değişkende tutulabilir; burada sayaç artırılır, çünkü amaç o alt dizgiden kaç tane olduğunu saymaktır.
- Döngü bitince sayaç 1'den büyükse alt dizgi adaydır ve listeye eklenir (Bölüm 3).

**Örtüşen ve örtüşmeyen sayım.** Örüntü birer kaydırıldığı için örtüşen eşleşmeler kendiliğinden bulunur. Örtüşmeyenleri bulmak için tek bir küçük değişiklik yeter: eşleşme bulunduğunda $i$ bir artırılmak yerine $M$ kadar ilerletilir. Bunun için `for` yerine `while` döngüsü de kullanılabilir. Örtüşmeyen sayımda doğal olarak daha az tekrar bulunur.

**Uzunluk hesabı.** Hoca `strlen` istemeyenlerin dizinin uzunluğunu `sizeof(dizi) / sizeof(char)` ile tek satırda bulabileceğini söyledi.

> **Ders sonrası not:** `sizeof(dizi) / sizeof(char)` yalnız dizi olarak tanımlanmış değişkende çalışır (fonksiyona parametre olarak geçen dizi göstericiye dönüşür) ve sondaki `'\0'` karakterini de saydığı için `strlen` değerinden 1 fazla verir.

## 3. Tekil Sonuçlar İçin Bağlı Liste

İlk yazılan sürümde hiçbir veri yapısı yoktu: naif arama her alt dizgiyi sayısıyla birlikte doğrudan ekrana yazdırıyordu. Çıktı tekrarlı bir listeydi; örneğin uzun genomda `TTGTT` 13 kez, `GAAT` 13 kez, 5 uzunlukta 19 kez tekrar eden bir alt dizgi gibi satırlar defalarca görünüyordu. Listenin sonuna inildiğinde en uzun ve iki kez tekrar eden alt dizgi bulunuyordu; bu ödev için zaten yeterliydi.

Hoca sonradan çıktının tekil (unique) olmasını, her alt dizginin bir kez görünmesini istedi ve bir bağlı liste ekledi. Bu kısmın tamamen opsiyonel olduğunu, ekrana sayaçları yazdırıp en uzununu almanın yeterli olduğunu vurguladı.

> **Hocanın vurgusu:** Bağlı liste ödev için gerekli değildi. Bazen "ideal, optimum" kod yazmaya çalışırken gereksiz ayrıntılara takılıyoruz; takılmamak gerekir.

### 3.1 Düğüm yapısı

Her düğüm bir alt dizginin tekrar sayısını (`count`), uzunluğunu (`len`), bir sonraki düğümü gösteren `next` göstericisini (`struct node *`) ve alt dizginin kendisini tutar. Ekranda görünen kısım (ekrandan, 00:20:00):

```c
    struct node * next;
    char string[0]; //variable length array must be last.
}NODE;

NODE * head=NULL;
```

<!-- BELİRSİZ: struct'ın ilk satırları (count ve len alanlarının tanımı) karelerde görünmüyor; alan adları insert_top içindeki kullanımdan alındı. -->

C'de dizgi bir karakter dizisidir. Listede kaç uzunlukta alt dizgi olacağı bilinmediği için düğümlerin boyutu dinamiktir. Hocanın kuralı: dinamik uzunluklu bir düğüm oluşturmak istiyorsanız dinamik elemanı yapının **sonuna** koymak zorundasınız. `string[0]` sıfır uzunluklu bir dizi olarak başlar; asıl yer bellek ayrılırken eklenir. `typedef` ile tipe `NODE` adı verilmiş, `NODE *` tipinde global bir `head` tanımlanmıştır (`main` içinde de `head = NULL` yapıldığı için buradaki ilk değer fazladan kalmıştır).

**Soru:** Dinamik eleman sona konmazsa sorun çıkar mı? **Cevap:** Hoca denemek gerektiğini, kendisinin hiç öyle kullanmadığını ama büyük olasılıkla sıkıntı yaratacağını, dinamik olanı sona koymakta fayda olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** Standart C'de (C99 ve sonrası) bu yapıya "esnek dizi üyesi" (flexible array member) denir ve `char string[];` biçiminde yazılır; `string[0]` bir GCC uzantısıdır. Esnek dizi üyesi struct'ın son üyesi olmak zorundadır, aksi hâlde derleyici hata verir.

### 3.2 Başa ekleme: `insert_top`

Ekrandaki kod (ekrandan, 00:20:00):

```c
/* Add a new node to the top of a list */
NODE * insert_top(char pat[], int cnt, NODE *head) {
    NODE *new_node;
    new_node = (NODE*)malloc(sizeof(NODE*) + sizeof(char) * strlen(pat) );
    new_node->next = head;
    new_node->count = cnt;
    new_node->len = strlen(pat);
    strcpy(new_node->string, pat);
    head = new_node;
    return head;
}
```

- Yeni bir gösterici tanımlanır ve `malloc` ile yer ayrılır; dönüş değeri göstericiye dönüştürülür (casting).
- Ayrılan boyut, yapının kendisine ek olarak örüntünün uzunluğu kadar karakterdir: hocanın anlatımıyla yapının boyutuna $S$ dersek ilk düğüm $S + M$, sonraki $S + M_2$, sonraki $S + M_3$ bayt olur. Böylece bağlı listenin düğümleri de dinamik boyutlu olur. Bu bir sorun değildir, çünkü önemli olan göstericilerdir: `next`'in bellek adresi bilindiği sürece bir düğümden ötekine bazen 8, bazen 12 bayt ilerlemek fark etmez.
- Yeni düğümün `next`'i eski `head` yapılır, böylece önceki baş kaybolmaz. Sayı ve uzunluk atanır, dizgi `strcpy` ile kopyalanır (bir döngüyle teker teker de kopyalanabilir).
- `head` artık yeni düğümü gösterir.

Liste şöyle büyür: başta `head` NULL'dur. İlk düğüm oluşturulunca `head` onu gösterir; ikinci düğüm oluşturulunca onun `next`'i birinci düğümü gösterir ve `head` ikinci düğüme taşınır. Her eklemede listenin sonuna kadar gidip sona eklemek yerine başa eklenir. Amaç yalnız bir liste tutmak olduğu için sıranın önemi yoktur; böylece ekleme $O(1)$, arama $O(n)$ olan bir uygulama elde edilir.

> **Ders sonrası not:** Ekrandaki `malloc` satırında iki hata var: `sizeof(NODE*)` göstericinin boyutudur, yapının boyutu değildir; ayrıca `strlen(pat)` dizginin sonundaki `'\0'` için yer bırakmaz. Derste bir öğrenci de `malloc` satırında hata olduğunu söyledi; hoca örüntü uzunluğuyla ilgili kısmın sıkıntılı olduğunu kabul etti. Doğrusu: `malloc(sizeof(NODE) + sizeof(char) * (strlen(pat) + 1))`. Bu düzeltmeyle, ekranda görünmeyen parçaları ajan tarafından tamamlanmış bir sürüm `gcc -Wall` ile derlenip `ATATAT` girdisiyle çalıştırıldı ve Bölüm 6'daki çıktıyı verdi.

### 3.3 Listede arama: `findNode`

Bir alt dizgi uzun metinde, örneğin 8 kez geçiyorsa, alt dizgiler üretilirken o alt dizgiye 8 kez rastlanır ve her seferinde yeniden sayılıp 8 bulunur. Listeye aynı alt dizginin kopyaları girmesin diye eklemeden önce listede var olup olmadığına bakılır. Ekrandaki kod (ekrandan, 00:20:00):

```c
NODE * findNode(char pat[], NODE *head){
    NODE *curr = head;
    if (curr == NULL)
        return NULL;
    while(curr != NULL) { //assuming the last node's next pointer is NULL
        if(strcmp(curr->string, pat)==0){
            return curr;
        }
        curr = curr->next;
    }
    return curr;
}
```

- `curr` NULL ise liste boştur, NULL döner; düğüm sıfırdan oluşturulacaktır.
- Değilse, son göstericinin NULL olduğu varsayımıyla NULL görülene kadar listede ilerlenir ve her düğümdeki dizgi örüntüyle karşılaştırılır.
- Karşılaştırma için `strcmp` kullanıldı; isteyen $M$ karakteri teker teker karşılaştırıp bir bayrak kullanabilir. `strcmp(...) == 0` iki dizginin birebir aynı olduğu anlamına gelir.
- Bulunursa o düğüm döner. `naiveSearch` tarafında `findNode(...) == NULL` ise yeni düğüm eklenir; bulunduysa hiçbir şey yapılmaz, çünkü o alt dizgi zaten sayılmıştır. Hoca, bu durumda aramanın boşuna yapılmış olduğunu da belirtti.

Hoca `strcmp`'nin üç sonuç verdiğini anlattı: ilk dizgi ikinciden küçükse (örneğin biri A, öteki B ile başlıyorsa) $-1$, birebir aynıysa $0$, ilk dizgi büyükse $1$.

> **Ders sonrası not:** Hoca `strcmp`'nin $-1$, $0$, $1$ döndürdüğünü söyledi; C standardı yalnız işareti garanti eder: eşitse 0, ilk dizgi küçükse negatif, büyükse pozitif bir tamsayı. Bu yüzden sonuç `== -1` ya da `== 1` ile değil `< 0`, `> 0` ile denetlenmelidir.

## 4. Rabin-Karp ile Arama

Naif aramaya ek olarak Rabin-Karp ile arama yapan `RKsearch` fonksiyonu da vardı. Hoca bu kodu kendisi yazmadığını, hazır aldığını söyledi. Ekranda yalnız başı görünüyor (ekrandan, 00:15:00): fonksiyon `void RKsearch(char pat[], char txt[])` imzasıyla başlar, `int q=101; //prime number`, `int cnt=0;`, `int M = strlen(pat);`, `int N = strlen(txt);` tanımları vardır.

<!-- BELİRSİZ: RKsearch fonksiyonunun gövdesi karelerde görünmüyor; aşağıdaki akış altyazıdaki anlatımdan kuruldu. -->

Anlatılan akış:

- Teori dersinde slaytta asal sayı olarak 97 kullanılmıştı; burada $q = 101$ seçildi.
- $d$ alfabedeki karakter sayısıdır. Alfabe 4 harf olduğu için $d = 4$ alındı. Hash hesabı için alfabe boyunun bilinmesi gerekir.
- Mod $q$ ile $h$ değeri hesaplanır. Sonra örüntünün hash'i ($p$) ve metnin ilk $M$ karakterlik penceresinin hash'i ($t$) oluşturulur.
- $0$'dan $N - M$'ye dönen tek bir döngüyle (hocanın deyişiyle $n$'lik bir karmaşıklıkla) pencere birer kaydırılır. Hash'ler eşitse bir hash çakışması olup olmadığını anlamak için $M$ karakter, naif yöntemdeki gibi teker teker karşılaştırılır. Hepsi eşitse tam eşleşme (exact match) vardır ve sayaç artırılır.
- Pencere bir kaydırılırken metnin yeni hash değeri, slayttaki formülle hesaplanır. Sonuç sıfırdan küçük çıkarsa $q$ eklenerek değerin mod aritmetiğinde $[0, q-1]$ aralığında kalması garanti edilir.
- Sonrası naif aramayla aynıdır: sayaç 1'den büyükse listede var mı diye bakılır, yoksa yeni düğüm eklenir.

> **Ek bilgi (derste anlatılmadı):** Rabin-Karp'ın standart formülleri şöyledir: $h = d^{M-1} \bmod q$, $p = \left(\sum_{k=0}^{M-1} P[k]\, d^{M-1-k}\right) \bmod q$, ve kaydırmada $t_{i+1} = \big(d\,(t_i - T[i]\cdot h) + T[i+M]\big) \bmod q$. C'de `%` işleci negatif sonuç verebildiği için $t_{i+1} < 0$ ise $q$ eklenir. Derste tahtada aynı formül 97 ile çalışılmıştı.

## 5. Bütün Alt Dizgilerin Üretilmesi ve İşlenmesi

Arama algoritmalarından sonra asıl soru şudur: aranacak örüntüler nereden gelecek? Metnin olası bütün alt dizgileri üretilmelidir. Hoca, uzunluk olarak 1'den $n$'ye (ya da tersten $n-1$'den 1'e) gidilebileceğini söyledi. Örtüşmeyen tekrar için $n/2$ uzunluğa kadar gitmek bile yeterlidir; örtüşen tekrarda ise bir karakter kaymış hâli de tekrar edebileceği için $n-1$'e kadar gitmek gerekir. Bu kodda 1'den $n$'ye doğru gidildi.

Alt dizgileri üretmek için ayrı bir `substrings(str, n)` fonksiyonu yazıldı. $n$ boyutlu dizide her uzunluk (geçiş, `pass`) için dizi baştan sona gezilir ve `start`'tan `end = start + pass`'e kadar olan parça işlenir. Ekranda görünen iç kısım (ekrandan, 00:05:00):

```c
    {
        start = 0;
        end = start+pass;
        for(j=no_of_strings;j>=0;j--)
        {
            process(arr,start, end);
            start++;
            end = start+pass;
        }
        no_of_strings--;
    }
}
```

<!-- BELİRSİZ: substrings fonksiyonunun başı (dış döngü ve no_of_strings'in ilk değeri) ile process fonksiyonunun kodu karelerde görünmüyor. -->

Hoca alt dizgileri bir dizide saklamadı. $n$ karakterlik bir dizinin $\frac{n(n+1)}{2}$ alt dizgisi vardır; hepsini saklamak çok yer kaplar. Bunun yerine her alt dizgi bulunduğu anda **işlenir** (`process`). İşlemek, aramak ve saymak demektir: `process`, `start`'tan `end`'e kadar olan parçayı geçici bir dizgiye (`tmp`) alır ve arama fonksiyonunu çağırır.

Bu yaklaşımın bedeli tekrar eden aramadır. Kısa bir örnekte önce `A`, sonra `T`, sonra yeniden `A` için arama yapılır: aynı alt dizgi metinde kaç kez geçiyorsa o kadar kez yeniden aranır. Genomda bir alt dizgi 87 kez geçiyorsa 87 kez aranır. Hoca bunu bir filmdeki aynı altınları tekrar tekrar sayan karaktere benzetti: aynı şey tekrar sayılır, ama her seferinde aynı sonuç bulunur. Çok iyi bir çözüm değildir, optimize edilebilir, ama hızlı geliştirme için yeterlidir.

Daha iyi yol: alt dizgiler önce üretilip bir dizide ya da küme (set) mantığıyla tekil olacak şekilde tutulur, sonra yalnız bu tekil alt dizgiler aranır. Hatta yukarıdaki bağlı liste bu iş için kullanılabilir. Böylece her alt dizgi bir kez aranır ve ciddi hız kazanılır.

## 6. Ana Program, İndisler ve Çalıştırma Sonuçları

### 6.1 En uzunun bulunması

Alt dizgiler kısadan uzuna doğru üretilip başa eklendiği için birden fazla tekrar eden en uzun alt dizgi listeye en son eklenen, yani `head`'deki düğümdür. Bu yüzden `head->string` ve `head->count` yazdırılınca en uzun tekrar eden alt dizgi ve tekrar sayısı doğrudan elde edilir. Aynı uzunlukta (örneğin 19 tekrarlı) birden fazla aday olsa bile ayrıca bir işlem gerekmez; hoca ödevde istenen adayın da `head`'de olduğunu, listenin en sonuncusunu almanın yeterli olduğunu söyledi.

### 6.2 İndislerin yazdırılması: `indices`

Ödevde tekrarların indisleri de istenmişti. Bunun için `head`'deki dizginin metinde yeniden aranması gerekir. `indices` fonksiyonu naif aramanın kopyasıdır; sayaç ve liste ekleme yoktur, yorum satırındaki `printf` açılmıştır (ekrandan, 00:35:00):

```c
void indices(char pat[], char txt[])
{
    int i;
    int M = strlen(pat);
    int N = strlen(txt);
    /* A loop to slide pat[] one by one */
    for (i = 0; i <= N - M; i++) {
        int j;
        /* For current index i, check for pattern match */
        for (j = 0; j < M; j++)
            if (txt[i + j] != pat[j])
                break;
        if (j == M) // if pat[0...M-1] = txt[i, i+1, ...i+M-1]
            printf("Pattern %s found at index %d \n", pat, i);
    }
}
```

Hoca, bunun yerine naif aramaya "saymak mı, listelemek mi" diye bir bayrak parametresi eklenebileceğini söyledi; kendisi sonradan aklına geldiği için kopyala-yapıştır yaptı.

### 6.3 Ana program

Ekrandaki `main` (ekrandan, 00:25:00; uzun dizgiler kısaltıldı):

```c
int main()
{
    //char str[]="ATATAT";
    //char str[]="ATTAAAGGTTTATACCTTCCCAGGTAACAAACCAACCAACTTTCGATCTCTTGTAGATCTGTTCTC";
    //char str[]="ATTAAAGG...";   /* daha uzun deneme dizisi */
    char str[] = "ATTAAAGG...";   /* genomun tamamı */

    int n = strlen(str);

    head = NULL;

    substrings(str,n);

    printf("\nLongest repeating string:%s with %d repeats\n",head->string,head->count);
    indices(head->string,str);

    return 0;
}
```

### 6.4 Kısa örnek: `ATATAT`

Kısa dizgiyle çalıştırıldığında çıktıda `ATA` 2 kez, `TAT` 2 kez, `ATAT` 2 kez görünür. `head`'de `ATAT` vardır; program "Longest repeating string: ATAT with 2 repeats" yazar ve `indices` ile 0 ve 2 indislerini basar.

Adım adım (ara adım eklendi): `ATATAT` için birden fazla geçen bütün alt dizgiler (örtüşmeli sayımla) şunlardır:

| Alt dizgi | Tekrar | İndisler |
|---|---|---|
| A | 3 | 0, 2, 4 |
| T | 3 | 1, 3, 5 |
| AT | 3 | 0, 2, 4 |
| TA | 2 | 1, 3 |
| ATA | 2 | 0, 2 |
| TAT | 2 | 1, 3 |
| ATAT | 2 | 0, 2 |

5 ve 6 uzunluklu alt dizgiler (`ATATA`, `TATAT`, `ATATAT`) birer kez geçer, listeye girmez. En son eklenen `ATAT` olduğundan sonuç `ATAT`, 2 tekrar, 0 ve 2 indisleridir. `ATAT`'ın iki geçişi örtüşür (0-3 ve 2-5); örtüşmeyen sayımda `ATAT` bir kez sayılırdı. Tablo python ile doğrulandı.

### 6.5 Uzun genomla çalıştırma

Uzun dizgide tek fark çalışma süresidir. Çıktıda 15 ve 19 tekrarlı alt dizgiler görünür; örneğin 5 uzunlukta 19 kez tekrar eden alt dizgiler vardır. Program bütün olası kombinasyonları, gereksiz tekrarlarla birlikte aradığı için bir süre çalışır.

Hocanın önceki çalıştırmalarının sonuçlarına göre Rabin-Karp en uzun tekrar eden alt dizgiyi iki indiste bulmuş ve bütün çalışma yaklaşık 562 saniye sürmüştü; naif aramayla aynı iş yaklaşık 232 saniye sürmüştü. Rabin-Karp'ın daha uzun sürmesini hash hesabının maliyetine ve o sırada bilgisayarda başka programların da çalışmasına bağladı. Yani orta düzey, birkaç yıllık bir masaüstü bilgisayarda bu iş 4-5 dakika sürer.

<!-- BELİRSİZ: süreler ve bulunan indisler (altyazıda "2034-3495" gibi duyuluyor) yalnız altyazıdan alındı; çıktı ekranı karelerde görünmüyor. -->

## 7. Optimizasyon Üzerine Tartışma

**Soru:** Alt dizgileri ararken uzunluğu yarıdan azaltarak gitsek ve birden fazla tekrar bulduğumuz yerde dursak daha hızlı olmaz mıydı? **Cevap:** Olur, yapılabilir. Hoca kendi kodunun düz yazıldığını, çok fazla optimizasyon içermediğini söyledi; bağlı liste de yalnız çıktı daha düzgün görünsün diye sonradan eklendi, ödevi yaparkenki hâlinde o da yoktu.

**Soru:** Daha büyük bir asal sayı seçmek Rabin-Karp'ı hızlandırır mıydı? **Cevap:** Mod aritmetiğinde belki birkaç saat çevrimi kazanılır, ama hoca çok belirgin bir fark yaratacağını düşünmüyor.

Hoca, Boyer-Moore ile de yapılabileceğini, ancak tabloların oluşturulması gerektiği için kodun daha karmaşık hâle geleceğini, bu yüzden brute force ile düz yürüdüğünü söyledi.

> **Hocanın vurgusu:** Kısa süreli ödevlerde aşırı optimizasyon yerine akılcı düşünüp en hızlı şekilde sonuca ulaşmak beklenir; kendinizi ödevlerde aşırı kasmayın. Aynı problem iki haftalık bir ödev olarak verilseydi çok daha optimize bir kod beklenirdi: alt dizgi kombinasyonlarının önce tekil hâle getirilmesi, her birinin yalnız bir kez aranması gibi bütün optimizasyonlar.

### 7.1 Deneylerde çalışma süresi

Bir öğrenci, ikili arama ağacında ortalama arama derinliğini ölçen önceki çalışmanın çok uzun sürdüğünü, bunun normal olup olmadığını sordu. Deney 10 000 boyutlu ağaçlarla 100 tekrar içeriyordu, yani toplamda yaklaşık bir milyon işlem tekrarlanıyordu. Hoca uzun sürmesinin normal olduğunu söyledi ve şunu vurguladı: derste sürekli $O(n^2)$ karmaşıklıktan söz ediliyor; $10\,000 \times 100$ gibi döngüler tekrar tekrar döndüğünde ne kadar uzun sürdüğü, en kötü durum senaryolarının pratikteki karşılığı bu tür deneylerde açıkça görülür.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:04:52; kod ekrandan, 00:25:00): A, C, G, T harflerinden oluşan bir genom dizisinde birden fazla tekrar eden en uzun alt dizgiyi, tekrar sayısını ve geçtiği indisleri bulan bir C programı yazınız (örtüşen tekrarlar sayılır).

> **Çözüm (derste verilen):** Bütün alt dizgiler kısadan uzuna doğru üretilir; her biri naif arama ya da Rabin-Karp ile metinde aranıp sayılır. Sayısı 1'den büyük olanlar, listede yoksa, bağlı listenin başına eklenir. Sonunda `head` en uzun tekrar eden alt dizgidir; `indices` ile konumları yazdırılır (Bölüm 2-6).

**Soru 2** (ekrandan, 00:25:00; çıktı derste sözlü, 00:30:41): `ATATAT` girdisi için program ne yazdırır?

> **Çözüm (derste verilen):** `ATA` 2, `TAT` 2, `ATAT` 2 kez; "Longest repeating string: ATAT with 2 repeats"; `ATAT` 0 ve 2 indislerinde bulunur. Tam liste Bölüm 6.4'teki tablodadır.

**Soru 3** (derste sözlü, 00:09:05): Naif arama kodunda örtüşmeyen tekrarları saymak için ne değiştirilmelidir?

> **Çözüm (derste verilen):** Eşleşme bulunduğunda $i$ bir yerine $M$ (örüntü uzunluğu) kadar ilerletilir; bunun için `for` yerine `while` döngüsü kullanılabilir.

**Soru 4** (derste sözlü, 00:37:18): Rabin-Karp'ta daha büyük bir asal sayı seçmek aramayı hızlandırır mı?

> **Çözüm (derste verilen):** Mod işleminde belki birkaç saat çevrimi kazanılır; belirgin bir fark beklenmez.

> **Ek bilgi (derste anlatılmadı):** Büyük $q$, hash çakışmalarını (hash'i eşit ama karakterleri farklı pencereleri) azaltarak gereksiz karakter karşılaştırmalarını da azaltır; ancak $d \cdot q$ çarpımlarının `int` sınırını aşmamasına dikkat etmek gerekir.

## Dersin Toparlaması

Bu uygulama saatinde, en uzun tekrar eden alt dizgi ödevinin C ile nasıl çözüldüğü baştan sona incelendi. Çözüm iki parçadan oluşur: metnin bütün alt dizgilerini üretmek ve her birini derste öğrenilen dizgi arama algoritmalarıyla (naif arama ve Rabin-Karp) metinde aramak. Sonuçları tekil tutmak için başa ekleme yapan, değişken boyutlu düğümlerden oluşan bir bağlı liste kuruldu; kısadan uzuna gidildiği için en uzun sonuç listenin başında kaldı. Değişken uzunluklu elemanın yapının sonunda olması, `malloc` boyutunun doğru hesaplanması ve `strcmp`'nin dönüş değeri gibi C ayrıntıları da konuşuldu.

Kodun verimsiz yanı aynı alt dizginin tekrar sayısı kadar yeniden aranmasıdır; alt dizgileri önce tekilleştirmek ya da suffix tree kullanmak daha iyi sonuç verir. Sonraki teori dersinde böl ve yönet konusuna quick sort ile devam edileceği, özellikle partitioning (bölme) mantığının merge sort ile temel farkından yola çıkılarak örneklerle oturtulacağı ve böl ve yönet ile çözülen bir problemle derse başlanacağı söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
