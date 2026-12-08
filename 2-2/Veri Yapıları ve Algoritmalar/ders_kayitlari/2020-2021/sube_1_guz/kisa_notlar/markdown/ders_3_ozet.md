# Ders 3 Çalışma Özeti: Diziler, Linkli Listeler, Çift Linkli ve Dairesel Listeler, Josephus Problemi

## Genel Konular

- Diziler (arrays)
  - Dizi, aynı türden verileri ardışık olarak tutan ve her elemanına bir indisle erişilen bir veri öbeğidir.
  - Vektör ve matris oluşturmada kullanılır; iki boyutlu dizi bir $m \times n$ matris, üç boyutlu dizi kübik bir yapı gibi düşünülebilir. Daha fazla boyut tanımlanabilir ama üçten sonrası görselleştirilemez.
  - Listeler, yığıtlar (stack), kuyruklar (queue), yığınlar (heap) ve stringler gibi daha karmaşık veri yapıları dizilerle kurulabilir.
  - İndisleme yaklaşımları: 0 tabanlı (C ve benzeri dillerde, son eleman $n-1$), 1 tabanlı (son eleman $n$; bazı dillerde 0. gözde boyut tutulur) ve N tabanlı (negatif, enümerasyon ya da karakter indisler).
  - Statik tanım: `int a[10];` 0'dan 9'a kadar indislenen 10 elemanlı dizi; `char b[] = "dizi";` ilk değerle tanım. Dinamik tanım: `malloc(10 * sizeof(int))` ile ayrılan bellek, gerekirse `realloc` ile büyütülüp küçültülebilir.
- Dizilerin kısıtları
  - Dinamik boyutlu değilse diziye eleman eklenemez.
  - Dinamik boyutlu olsa bile araya eleman eklemek ve aradan eleman silmek maliyetlidir; o noktadan sona kadar bütün elemanlar kaydırılmak (kopyalanmak) zorundadır.
  - Çözüm olarak linkli listeler önerilir.
- Linkli listeler (linked lists, bağlantılı listeler)
  - İşletme sırasında değiştirilebilen dinamik bir veri yapısıdır; ardarda gelen elemanlar işaretçilerle (pointer) birbirine bağlanır.
  - İstenen boyutta oluşturulabilir, boş ya da tek elemanla başlayıp "oluştur, ekle" adımlarıyla büyütülebilir; bu yüzden gereksiz bellek alanı kaplamaz.
  - Düğümler, işaretçiler değiştirilerek etkin biçimde yeniden düzenlenebilir (ekleme, silme, tersine çevirme).
  - İndis bilgisine gerek yoktur; yalnız ilk düğümün işaretçisini (`head`) bilmek yeterlidir. Son düğümün `next` alanı `NULL`'dır.
  - Son eleman ilk elemanı gösterirse döngüsel (dairesel, circular) linkli liste elde edilir.
- Linkli liste bir soyut veri tipidir (Abstract Data Type)
  - Kullanıcı tarafından tanımlanır, basit ve karmaşık veri türlerini (başka `struct`'lar dahil) barındırabilir.
  - Gerçekleştirme ayrıntıları gizlidir: ekleme, silme gibi işlemler için yalnız bir fonksiyon çağrılır; bu fonksiyonlar bir kütüphane ya da başlık dosyası olarak sunulabilir.
- Linkli listelerde temel işlemler
  - Liste yaratmak, listeyi gezmek, eleman eklemek (başa, araya, sona), eleman silmek (baştan, aradan, sondan), iki listeyi birleştirmek (sıralı olabilir), liste boyutunu bulmak, listeyi tersine çevirmek, listede eleman aramak.
  - "Araya ekleme" bir düzen gerektirir: ya liste sıralıdır ya da "belli bir değerin önüne/arkasına ekle" (`insert_before`, `insert_after`) gibi eşitlik kontrolüyle çalışılır.
- C'de linkli liste
  - Tip tanımı ve gezinti (ekrandan, 00:35:00):

    ```c
    typedef struct link {
        [type] data;
        struct link *next;
    } node;

    for (t = head; t != NULL; t = t->next)
        use(t->data);
    ```

  - Yeni düğüm `malloc` ile tek düğümlük yer ayrılarak yaratılır; dizi gibi $n$ ile çarpılmaz.
- Linkli listeye eleman ekleme
  - `curr` ile gösterilen A düğümünden sonra `tmp` ile gösterilen X düğümünü eklemek için (ekrandan, 00:40:00): `x->next = a->next; a->next = x;`
  - Sıra ters yapılırsa A'dan sonraki düğümlerin adresi kaybolur, liste kopar ve geri kalan düğümler bellekte erişilemez halde kalır.
- Dizi tabanlı sıralı linkli liste (akış diyagramı ile analiz)
  - Değerler `a[]`, sonraki elemanın indisi `link[]` dizisinde tutulur; `head` ilk elemanın indisidir; `link` değeri $-1$ ise ondan sonra eleman yoktur.
  - Ekleme ve silme algoritmaları `prev`/`next` (silmede `prev`/`adr`) indisleriyle düğüm düğüm ilerler.
  - Bu gerçekleştirme ilkeldir ve belleği küçültmez; yalnız algoritmayı adım adım izlemek için kullanılır.
- Linkli listeden eleman silme
  - A, B, C listesinde B'yi silmek için A'nın `next`'i C'ye bağlanır: `b = a->next; a->next = b->next; free(b);`
  - Silinen düğüm geçici bir işaretçide tutulup `free` edilmezse bellekte boşuna yer kaplar.
- Çift linkli liste (double linked list)
  - Her düğümde `prev` ve `next` olmak üzere iki işaretçi vardır; liste hem ileri hem geri gezilebilir. `head` yanında `tail` işaretçisi de tutulur.
  - Ekleme dört adımdır (ekrandan, 01:30:00): `new->next = curr->next; curr->next->prev = new; curr->next = new; new->prev = curr;`
  - Silme iki adımdır: silinecek düğümün sonrakinin `prev`'i silinecek düğümün `prev`'ine, öncekinin `next`'i silinecek düğümün `next`'ine bağlanır; sonra düğüm `free` edilir.
- Dairesel linkli liste ve Josephus problemi
  - Son düğümün `NULL` yerine `head`'i göstermesiyle liste üzerinde sürekli dönülebilir.
  - Josephus probleminde $N$ kişi çembere dizilir, her $M$. kişi elenir ve sona kalan bulunur. Derste $N = 9$, $M = 5$ için eleme sırası 5, 1, 7, 4, 3, 6, 9, 2 olup sona 8 kalır (ekrandan, 01:40:00).
  - Aynı fikir bir sınıfta sayarak başkan seçmek gibi eleme ya da atama problemlerinde kullanılabilir.
  - Çift yönlü dairesel liste de kurulabilir; linkli listelerde oluşabilen döngülerin (loop) tespit edilmesi ayrı bir problemdir.
- Dizi mi, linkli liste mi?
  - Hep sona ekleme/silme yapılıyorsa dinamik dizi daha uygundur; linkli listede sona erişim $O(n)$'dir.
  - Rastgele (indisle) erişim gerekiyorsa dizi uygundur: dizide $O(1)$, linkli listede $O(n)$.
  - Sıralı veride arama dizide $O(\log n)$ ile yapılabilir; linkli listede $O(n)$'dir.
  - Boyutu bilinmeyen, sürekli ekleme/silme yapılan ve elemanlara sırayla erişilip yeniden düzenlenen durumlarda linkli liste daha iyidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dizi indislerinin sınırları içinde kalmak programcının sorumluluğudur.
  - C'de atanmamış bir göz okunursa bellekte kalmış rastgele bir değer gerçek değer gibi kullanılabilir; sınır dışına taşan erişim hatalı çıktılara yol açar.
  - Döngü sonu kontrolünde `< n` mi `<= n` mi kullanılacağı dilin indis tabanına göre seçilmelidir.
- Linkli listede işaretçi güncelleme sırası kritiktir.
  - Ekleme yapılırken önce yeni düğümün `next`'i bağlanır, sonra öncekinin `next`'i yeni düğüme çevrilir; ters sırada listenin geri kalanı kaybolur.
  - Çift linkli listede de önce yeni düğümün `next`'i, sonra sonrakinin `prev`'i, sonra `curr->next`, en son `new->prev` atanır.
- `head` kaybedilmemelidir.
  - Ekleme fonksiyonu `head`'i geri döndürür; liste başına eklemede yeni düğüm yeni `head` olur.
- Silinen düğüm `free` edilmelidir.
  - Hoca kodu kısa tutmak için bunu atladığını ama düzgün bir kodda mutlaka yapılması gerektiğini söyledi.
- `insert_before` kodunda listenin sonuna (`NULL`) ulaşılıp ulaşılmadığı kontrolü yoktur; aranan değer listede yoksa bu kontrol mutlaka eklenmelidir.

## Kısa Tekrar Notları

- Dizi: ardışık bellek, indisle $O(1)$ erişim, araya ekleme/silmede kaydırma maliyeti.
- Linkli liste: düğüm = veri + `next` işaretçisi; yalnız `head` bilinir; son düğümün `next`'i `NULL`.
- Gezinti: `for (t = head; t != NULL; t = t->next)`.
- Araya ekleme: `x->next = a->next; a->next = x;` (sıra önemli).
- Silme: `b = a->next; a->next = b->next; free(b);`
- Dizi tabanlı sıralı listede `link` değeri $-1$ liste sonudur; ekleme ve silme `prev` ile bir sonraki indisi birlikte ilerleterek yapılır.
- Çift linkli liste: `prev` ve `next`, `head` ve `tail`; ekleme 4, silme 2 işaretçi ataması.
- Dairesel liste: son düğüm `head`'i gösterir; Josephus $N=9$, $M=5$ için sona 8 kalır.
- Rastgele erişim ve sıralı arama için dizi; boyutu belirsiz, sık ekleme/silme için linkli liste.

## Detaylı Açıklamalar

- **Statik ve dinamik dizi.** `int a[10];` derleme anında boyutu belli bir dizidir. Dinamik dizi için önce bir işaretçi tanımlanır, sonra `c = (int *) malloc(10 * sizeof(int));` gibi bir çağrıyla bellekte yer ayrılır ve `c[0]`, `c[1]` diye erişilir. Bir öğrencinin "malloc ile zaten belli bir boyut vermedik mi?" sorusuna hoca, ayrılan alanın `realloc` ile istenildiği gibi büyütülüp küçültülebildiğini, dinamikliğin buradan geldiğini söyledi. Linkli listelerde de tek elemanla başlayıp her yeni eleman için ayrı yer ayırarak ilerlenir.

- **Linkli listenin çizimi ve erişim.** Her düğüm bir dikdörtgenle çizilir; sol tarafta veri, sağ tarafta sonraki düğümü gösteren işaretçi bulunur. Örnek listede A, B, C değerleri vardır ve `head` A'yı gösterir. `head->data` A'yı, `head->next->data` B'yi verir. `x = head->next` denirse `x->data` B olur; `x = x->next` ile C'ye geçilir; C'nin `next`'i `NULL` olduğundan liste biter. `NULL` kontrolüyle baştan sona bütün elemanlar gezilebilir.

- **İki farklı tip tanımı.** Hoca iki yazımı gösterdi: biri `link` adında bir işaretçi tipi tanımlayıp `struct node` içinde `link next` alanı kullanmak, diğeri `typedef struct link { int data; struct link *next; } Node;` yazmak. İkisi aynı sonucu verir; hoca derste genellikle ikincisini kullandığını söyledi.

- **Sıralı listeye ekleme algoritması (dizi gerçekleştirmesi).** Girdiler $n$, `a[n]`, `head`, `link[n]` ve eklenecek değer `ekle`'dir. Akış diyagramı (ekrandan, 00:45:00):

  ```text
  START
  oku: n, a[], head, link[], ekle
  a[n] <- ekle ; n <- n+1
  a[head] < ekle ?
    F: link[n-1] <- head ; head <- n-1          (başa ekle)
    T: prev <- head ; next <- link[head]
       next != -1 && a[next] < ekle iken:
           prev <- next ; next <- link[next]
       link[prev] <- n-1 ; link[n-1] <- next    (araya/sona ekle)
  STOP
  ```

  Örnek (ekrandan, 00:50:00): `a: 2 4 6 8`, `L: 1 2 3 -1`, $n=4$, `head=0`.
  - `ekle=1`: 1 dizinin 4. gözüne yazılır, $n=5$. `a[0]=2` 1'den küçük değil, bu yüzden başa eklenir: `link[4]=0`, `head=4`. Sonuç `L: 1 2 3 -1 0`. Okuma sırası 1, 2, 4, 6, 8.
  - `ekle=5`: 5 dizinin 5. gözüne yazılır, $n=6$. `prev`/`next` çiftleri (4,0), (0,1), (1,2) olur; `a[2]=6` 5'ten büyük olduğu için döngü biter. `link[1]=5`, `link[5]=2` atanır. Sonuç `L: 1 5 3 -1 0 2`, `head=4`. Okuma sırası 1, 2, 4, 5, 6, 8.

- **`insert_before` kodu.** Ekrandaki kod (ekrandan, 00:55:00):

  ```c
  typedef struct link {
    int data;
    struct link *next;
  } Node;

  Node * insert_before(int num, int next_num, Node *head) {
    Node *current_node = head;
    Node *new_node;
    while ( current_node->next->data != next_num) {
      current_node = current_node->next;
    }
    new_node = (Node *) malloc(sizeof(Node));
    new_node->data = num;
    new_node->next= current_node->next;
    current_node->next = new_node;   /* anlatımdan; karede görünmüyor */
    return head;                     /* anlatımdan; karede görünmüyor */
  }
  ```

  Fonksiyon `next_num` değerini taşıyan düğümü bulana kadar ilerler, yeni düğümün `next`'ini onu gösterecek şekilde bağlar, sonra öncekinin `next`'ini yeni düğüme çevirir ve listenin başını kaybetmemek için `head`'i döndürür. Liste sıralı olmak zorunda değildir.
  <!-- BELİRSİZ: Son iki satır kare alındığında slaytta henüz görünmüyordu; hocanın sözlü anlatımından yazıldı. -->

- **Sıralı listeden silme algoritması.** Akış diyagramı (ekrandan, 01:15:00):

  ```text
  START
  oku: n, a[], head, link[], sil
  sil == a[head] ?
    T: head <- link[head]
    F: prev <- head ; adr <- link[head]
       adr != -1 && a[adr] < sil iken:
           prev <- adr ; adr <- link[adr]
       adr == -1 || a[adr] > sil ?
         T: yaz "listede yok"
         F: link[prev] <- link[adr]
  STOP
  ```

  Örnek (ekrandan, 01:20:00): `a: 2 3 4 6 7 8`, `L: 1 2 3 4 5 -1`, $n=6$, `head=0`.
  - `sil=2`: ilk eleman olduğundan `head=link[0]=1` olur; 0. göz bellekte kalır ama erişilemez.
  - `sil=6`: `prev`/`adr` çiftleri (1,2) ve (2,3) olur; `a[3]=6` küçük olmadığı için döngü biter. `adr` $-1$ değil ve `a[3]` 6'dan büyük değil, bu yüzden `link[2]=link[3]=4` atanır. Sonuç `L: 1 2 4 4 5 -1`, `head=1`; okuma sırası 3, 4, 7, 8.

- **Josephus problemi kodu.** Ekrandaki kod (ekrandan, 01:45:00):

  ```c
  int i, N=9, M=5;
  link t = malloc(sizeof *t), x = t;
  t->data = 1; t->next = t;
  for (i=2; i <= N; i++){
      x = (x->next = malloc(sizeof *x));
      x->data = i; x->next = t;
  }
  while (x != x->next){
      for(i=1; i<M; i++) x=x->next;
      x->next = x->next->next;
      N--;
  }
  printf("%d\n", x->data);
  ```

  Önce kendini gösteren tek düğümlü dairesel liste kurulur, sonra 2'den $N$'e kadar düğümler eklenir. Döngüde $M-1$ adım ilerlenip bir sonraki düğüm listeden çıkarılır; tek düğüm kalınca (`x == x->next`) onun verisi yazdırılır.
  - Ders sonrası not: Derste bir öğrenci her yeni düğümün `next`'inin `t`'ye bağlandığını, önceki düğümle bağ kurulmadığını söyledi; hoca da kodu çalıştırıp bir satırın eksik olduğunu kabul etti. Ancak ekrandaki haliyle `x = (x->next = malloc(...))` ifadesi önce önceki düğümün `next`'ini yeni düğüme bağlar, sonra `x`'i yeni düğüme taşır; yalnız son düğümün `next`'i `t`'yi gösterir. Kod, bir `typedef struct node *link;` tanımıyla `gcc -Wall` ile derlenip çalıştırıldı ve 8 çıktısını verdi (ajan tarafından test edildi). Hocanın çalıştırdığı kopya büyük olasılıkla ekrandakinden farklıydı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
