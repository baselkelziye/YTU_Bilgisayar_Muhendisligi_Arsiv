# Ders 4 Çalışma Özeti

## Genel Konular

- Uygulamanın amacı: bağlı liste ile çalışan kayıt sistemi
  - Bir şirkete yeni çalışan ekleme, çalışan çıkarma ve çalışanları numara, ad ve soyada göre sıralama işlemleri yapıldı (ekrandan, 00:10:00).
  - Her çalışanın adı, soyadı ve kimlik numarası (id) tutulur. Aynı yapı bir öğrenci kayıt sistemi gibi de düşünülebilir.
  - Kod Dev-C++ üzerinde adım adım yazıldı, derlenip çalıştırıldı.
- Bağlı liste (linked list) hatırlatması
  - Her düğüm (node) bir veri alanı ve sonraki düğümün adresini tutan bir `next` işaretçisi içerir.
  - Slaytta iki tasarım gösterildi (ekrandan, 00:15:00): üstte `head` ilk eklenen D1'i gösterir ve liste D1 → D2 → D3 diye uzar; altta ("Bizim Tasarımımız") her yeni düğüm başa eklenir, `head` en son eklenen D3'ü gösterir ve liste D3 → D2 → D1 olur.
  - Uygulamada ikinci tasarım kullanıldı: yeni eklenen düğüm her zaman `head` olur. İki tasarım da geçerlidir; önemli olan düğümlerin birbirinin adresini doğru göstermesidir.
- İç içe yapı (struct içinde struct)
  - `DATA` yapısı `name[20]`, `surname[20]` ve `id[12]` karakter dizilerini tutar. `EMPLOYEE` yapısı bir `DATA *d` işaretçisi ve `struct Employee *next` işaretçisi içerir (ekrandan, 00:20:00).
  - Verinin ayrı bir yapıda tutulmasının sebebi sıralamada yalnız veri işaretçisinin takas edilebilmesidir.
- Fonksiyon işaretçileri
  - `printRecords(EMPLOYEE *head, void (*fptr)(EMPLOYEE*))` listeyi gezer ve her düğüm için kendisine verilen yazdırma fonksiyonunu çağırır (ekrandan, 00:35:00).
  - Üç yazdırma fonksiyonu vardır: `printNameFirst`, `printSurNameFirst`, `printIDFirst`. Bunlar sıralama yapmaz, yalnız alanları hangi sırayla yazacağını belirler.
  - `bubbleSort(EMPLOYEE** head, int count, int feature, int (*fptr)(EMPLOYEE*, EMPLOYEE*, int))` karşılaştırma fonksiyonunu parametre olarak alır.
  - `AscComp` ve `DescComp` karşılaştırma fonksiyonları `main` içinde bir fonksiyon işaretçisi dizisine konur; kullanıcının seçtiği `sortType` (1 artan, 2 azalan) ile `ftpr[sortType-1]` seçilir.
- `strcmp` ile karşılaştırma
  - Slayttaki örnekler (ekrandan, 00:10:00): `strcmp("a","a")` 0, `strcmp("a","b")` -1 ("a" 97 < "b" 98), `strcmp("a","c")` -1, `strcmp("z","d")` 1 ("z" 122 > "d" 100).
  - `feature` 0 ise id, 1 ise ad, diğer durumda soyad karşılaştırılır. Azalan karşılaştırmada argümanların yeri değiştirilir: `strcmp(ptr2->d->id, ptr1->d->id)` (ekrandan, 00:30:00).
- Ekleme (`addRecord`)
  - `EMPLOYEE` ve `DATA` için ayrı ayrı `malloc` ile yer açılır; ikisinden biri `NULL` ise -1 döndürülür (ekrandan, 00:40:00).
  - Ad, soyad ve id `scanf` ile alınır, `emp->next = *head; *head = emp;` ile düğüm başa eklenir, 0 döndürülür (ekrandan, 00:45:00).
  - `head` değişebileceği için fonksiyona çift işaretçi (`&head`) gönderilir.
- Silme (`removeRecord`)
  - Kullanıcıdan id alınır, `tmp = *head` ve `prev = NULL` ile başlanır (ekrandan, 01:00:00).
  - Eşleşme bulunursa: `prev == NULL` ise silinen `head`'dir ve `*head = tmp->next` yapılır; değilse `prev->next = tmp->next` ile silinen düğüm atlanır, sonra `free(tmp)`.
  - Bulunamazsa `prev = tmp; tmp = tmp->next;` ile bir adım ilerlenir.
- Takas (`swap`) ve kabarcık sıralaması (bubble sort)
  - Düğümlerin yerini değiştirmek yerine yalnız `d` işaretçileri takas edilir (ekrandan, 01:15:00).
  - Bubble sort yan yana iki düğümü karşılaştırır (`p1` ve `p2 = p1->next`), `fptr(p1,p2,feature) > 0` ise takas eder (ekrandan, 01:30:00).
  - Bir geçişte hiç takas olmazsa liste sıralıdır ve fonksiyon erken döner.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bağlantıları kağıt üzerinde çizerek çalışmak
  - Ekleme ve silmede `head`, `tmp`, `prev` ve `next` atamalarını D1, D2, D3 kutuları üzerinde çizerek izlemek konuyu oturtur. Kodu uygulamadan sonra kendi başınıza yeniden yazmanız önerildi.
- `head`'in `prev`'i her zaman `NULL`'dur
  - Bu tasarımda son eklenen düğüm `head` olduğu için onun öncesinde düğüm yoktur. Silme döngüsüne `prev = NULL` ile başlanmasının sebebi budur.
- Veriyi ayrı yapıda tutmanın amacı
  - Düğüm yerlerini değiştirmek bağlantıların yeniden kurulmasını gerektirir ve daha zahmetlidir. Veri işaretçisini takas etmek aynı sonucu daha basit verir.
- Fonksiyon işaretçisinin tipi
  - İşaretçinin tanımında dönüş tipi ve parametre tipleri, çağrılacak fonksiyonla aynı olmalıdır (`void` döndüren, `EMPLOYEE*` alan gibi).

## Kısa Tekrar Notları

- Bağlı listede her düğüm veri + `next` adresi tutar; son düğümün `next`'i `NULL`'dur.
- Başa ekleme: `emp->next = *head; *head = emp;`.
- `head`'i değiştirebilen fonksiyonlara `EMPLOYEE **head` gönderilir.
- Silme: `head` siliniyorsa `*head = tmp->next`, değilse `prev->next = tmp->next`, sonra `free`.
- Fonksiyon işaretçisi: `void (*fptr)(EMPLOYEE*)`; dizisi: `ftpr[sortType-1]` ile seçim.
- `strcmp` eşitse 0, ilk dizgi küçükse negatif, büyükse pozitif döndürür; karşılaştırma ASCII değerleriyle karakter karakter yapılır.
- Azalan sıralama için karşılaştırmada argümanların yeri değiştirilir.
- Bubble sort'ta takas olmayan bir geçiş listenin sıralı olduğunu gösterir.

## Detaylı Açıklamalar

- Veri yapıları ve iç içe yapı
  - Kod `stdio.h` ve `stdlib.h` ile başlar. `typedef struct data{ char name[20]; char surname[20]; char id[12]; }DATA;` ve `typedef struct Employee{ DATA *d; struct Employee *next; }EMPLOYEE;` tanımlanır (ekrandan, 00:20:00). `EMPLOYEE` yapısı kendi türünden bir işaretçi içerir; böylece düğümler birbirine bağlanır.
  - Bir öğrenci dizi boyutlarının sabit verilmesini sordu; cevap altyazıda net değil. <!-- BELİRSİZ: 00:17:36 cevabı "A, bir tanımlayabilirsiniz" olarak düşmüş -->
- Prototipler (ekrandan, 00:25:00)
  - `int addRecord(EMPLOYEE **head);`, `int removeRecord(EMPLOYEE **head);`, `void printRecords(EMPLOYEE *head, void (*fptr)(EMPLOYEE*));`, `void printNameFirst(EMPLOYEE *e);`, `void printSurNameFirst(EMPLOYEE *e);`, `void printIDFirst(EMPLOYEE *e);`, `EMPLOYEE* swap(EMPLOYEE* ptr1, EMPLOYEE* ptr2);`, `int bubbleSort(EMPLOYEE** head, int count, int feature, int (*fptr)(EMPLOYEE*, EMPLOYEE*,int));`.
- Menü ve `main`
  - `main` içinde `head = NULL`, `option`, `sortType`, `count` (listedeki eleman sayısı) ve `res` (işlem başarılı mı) tanımlanır. `while(option!=6)` döngüsü `1-Add`, `2-Remove`, `3-Sort id`, `4-Sort Name`, `5-Sort Surname` menüsünü gösterir (ekrandan, 00:50:00).
  - `case 1`: `res = addRecord(&head); if(res==0) count++; printRecords(head, printIDFirst);`. `case 2`: silme sonrası `printRecords(head, printNameFirst)` çağrılır (ekrandan, 01:05:00).
  - `case 3`, `4`, `5`: kullanıcıdan "1 -ASC, 2-DESC" seçimi alınır, `bubbleSort` sırasıyla `feature` 0, 1 ve 2 ile çağrılır. 4 ve 5 numaralı durumlar 3'ten kopyalanıp yalnız `feature` ve yazdırma fonksiyonu değiştirildi.
- Çalıştırma örnekleri
  - Ad, soyad, id olarak "a a 2", "b b 3", "c c 4" girildi; her eklemeden sonra liste başa eklenme sırasıyla `4 c c`, `3 b b`, `2 a a` diye yazıldı. id'ye göre artan sıralama 2, 3, 4; azalan sıralama 4, 3, 2 verdi (ekrandan, 01:20:00).
  - Aynı soyadlı ve "A" ile başlayan iki ad ile "M" ile başlayan bir ad girildi; ada göre artan sıralamada ilk harfler eşit olan iki ad ikinci harflerine göre ('h' < 'y') sıralandı. Soyadlar B, C, D yapılınca soyada göre azalan sıralama D, C, B verdi.
  - Program, ekrandaki kod parçaları birleştirilerek ajan tarafından yeniden kuruldu, `gcc -Wall` ile derlendi ve aynı girdilerle aynı çıktıları verdi. `bubbleSort`'un iç döngüsünün son satırları ve fonksiyon işaretçisi dizisinin tanımı karede görünmediği için yeniden kurulurken tamamlandı.
- Ders sonrası not
  - `removeRecord` bulunursa `found` (1), bulunamazsa 0 döndürür; `main` ise `res == 0` iken `count--` yapar (ekrandan, 01:05:00). Bu yüzden başarılı silmede sayaç azalmaz. Ajanın testinde silmeden sonra yapılan sıralama, sayaç listedeki düğüm sayısından büyük kaldığı için `NULL` bir düğüme erişip çöktü. Doğrusu `if(res == 1) count--;` olmalıdır.
  - `removeRecord` içinde `free(tmp)` sonrasında döngüde `prev = tmp; tmp = tmp->next;` satırları yine çalışır; serbest bırakılmış belleğe erişilir (AddressSanitizer "heap-use-after-free" bildirdi). Eşleşme bloğunun sonunda `break;` ya da `return 1;` kullanılmalıdır. Ayrıca düğümle birlikte `tmp->d` için açılan `DATA` alanı da `free` edilmelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
