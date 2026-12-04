# Ders 4 Genişletilmiş Notu: Bağlı Liste ile Çalışan Kayıt Sistemi ve Fonksiyon İşaretçileri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Uygulamanın amacı
- 2. Bağlı liste hatırlatması
- 3. Veri yapıları: struct içinde struct
- 4. Fonksiyon prototipleri ve fonksiyon işaretçileri
- 5. strcmp ve karşılaştırma fonksiyonları
- 6. main fonksiyonu ve menü
- 7. Ekleme: addRecord
- 8. Yazdırma: printRecords
- 9. Silme: removeRecord
- 10. Takas ve kabarcık sıralaması
- 11. Çalıştırma örnekleri
- 12. Kodun toplu hali ve ders sonrası düzeltmeler
- Örnek Sorular
- Dersin Toparlaması

## 1. Uygulamanın amacı

Bu oturum bir uygulama (lab) dersidir. Uygulamada bir şirketin çalışan kayıtları tutulur. Slaytta yapılacak işler şöyle sıralanır (ekrandan, 00:10:00):

1. Bir şirkete,
2. Yeni eleman ekleme,
3. Çalışan çıkarma,
4. Numara, ad ve soyadlarına göre sıralama

işlemleri gerçekleştirilecektir. Her çalışana bir ad, bir soyad ve bir kimlik numarası (id) verilir. Aynı yapı bir öğrenci kaydetme ve silme sistemi olarak da düşünülebilir; örnekte şirket seçilmiştir. Çalışanlar bir bağlı liste (linked list) üzerinde tutulur. Kod Dev-C++ ortamında adım adım yazılmış, derlenmiş ve çalıştırılmıştır.

## 2. Bağlı liste hatırlatması

Kodlamaya geçmeden önce bağlı liste bir slaytla hatırlatıldı (ekrandan, 00:15:00). Bağlı listede her eleman bir düğümdür (node). Düğüm iki kısımdan oluşur: veri ve bir sonraki düğümün adresini tutan işaretçi (`next`).

Slaytta iki tasarım vardır:

- Üstteki tasarımda `head` ilk eklenen D1'i gösterir. D1'in `next`'i D2'yi, D2'nin `next`'i D3'ü gösterir: `head → D1 → D2 → D3`. Yeni düğümler sona eklenir.
- Alttaki "Bizim Tasarımımız" diye işaretlenen tasarımda her yeni düğüm başa eklenir ve `head` olur. Üç düğüm eklenince liste `head → D3 → D2 → D1` olur.

Uygulamada ikinci tasarım kullanıldı.

**Soru:** Burada neden tersten gidiyoruz?
**Cevap:** Bu uygulamadaki tasarım böyle. Üstteki gibi de tasarlanabilirdi, fark etmez. Bu kodda yeni eleman başa eklenir ve yeni eleman `head` olur.

> **Hocanın vurgusu:** Bağlı listede önemli olan, düğümlerin birbirinin adresini doğru göstermesidir. Uygulamadan sonra bağlantıları kağıda çizerek kodu kendiniz yeniden yazarsanız konu daha iyi oturur.

## 3. Veri yapıları: struct içinde struct

İki yapı tanımlanır (ekrandan, 00:20:00):

```c
#include <stdio.h>
#include <stdlib.h>

typedef struct data{
    char name[20];
    char surname[20];
    char id[12];
}DATA;

typedef struct Employee{
    DATA *d;
    struct Employee *next;
}EMPLOYEE;
```

`DATA` yapısı çalışanın adını, soyadını ve id'sini tutar. id de karakter dizisi olarak tutulur; karşılaştırmalar bu yüzden `strcmp` ile yapılır. `EMPLOYEE` yapısı düğümdür: bir `DATA` işaretçisi (`d`) ve bir sonraki düğümü gösteren `next` işaretçisi içerir. Böylece bir yapının içinde başka bir yapı (onun işaretçisi) kullanılmış olur. Hoca bu tasarımın sebebini sıralama kısmında açıkladı (Bölüm 10): sıralamada düğümlerin yerini değiştirmek yerine yalnız `d` işaretçileri takas edilir.

**Soru:** Dizilerin boyutunu doğrudan verdiniz; bunu dinamik yapmanın bir yolu var mı?
**Cevap:** Cevap altyazıda net değil. <!-- BELİRSİZ: 00:17:36 cevabı "A, bir tanımlayabilirsiniz" olarak düşmüş -->

## 4. Fonksiyon prototipleri ve fonksiyon işaretçileri

Yapılardan sonra bütün fonksiyonların prototipleri yazıldı (ekrandan, 00:25:00 ve 00:35:00):

```c
int addRecord(EMPLOYEE **head);
int removeRecord(EMPLOYEE **head);
void printRecords(EMPLOYEE *head, void (*fptr)(EMPLOYEE*));
void printNameFirst(EMPLOYEE *e);
void printSurNameFirst(EMPLOYEE *e);
void printIDFirst(EMPLOYEE *e);
EMPLOYEE* swap(EMPLOYEE* ptr1, EMPLOYEE* ptr2);

int bubbleSort(EMPLOYEE** head, int count, int feature, int (*fptr)(EMPLOYEE*, EMPLOYEE*,int));
```

`addRecord` ve `removeRecord` listenin başını değiştirebilir (yeni eleman `head` olur ya da `head` silinir). Bu yüzden `head`'in adresi, yani çift işaretçi (`EMPLOYEE **head`) alınır.

`printRecords` ikinci parametre olarak bir fonksiyon işaretçisi alır: `void (*fptr)(EMPLOYEE*)`. Bu tanım, "`void` döndüren ve bir `EMPLOYEE*` parametre alan bir fonksiyonun adresi" demektir. `printRecords` çağrılırken hangi yazdırma fonksiyonunun kullanılacağı (önce id mi, önce ad mı, önce soyad mı yazılacak) bu parametreyle belirlenir. Örneğin `printRecords(head, printIDFirst)` çağrısında `fptr`, `printIDFirst` fonksiyonunu gösterir. Fonksiyonun adı yazıldığında onun adresi gönderilmiş olur. İşaretçinin tanımındaki dönüş tipi ve parametre tipi, gönderilen fonksiyonunkiyle aynı olmalıdır.

`bubbleSort` fonksiyonunun parametreleri şunlardır:

- `head`: listenin başının adresi.
- `count`: listedeki eleman sayısı.
- `feature`: neye göre sıralanacağı; 0 id, 1 ad, 2 soyad.
- `fptr`: karşılaştırma fonksiyonu; artan (`AscComp`) ya da azalan (`DescComp`) sıralama buradan seçilir. Bu işaretçi iki `EMPLOYEE*` ve bir `int` alan, `int` döndüren fonksiyonları gösterir.

Bir öğrenci prototipteki işaretçi adının (`fptr`) tanımda farklı yazılmasını sordu. Hoca, parametre adının fark etmediğini, önemli olanın tip olduğunu söyledi.

## 5. strcmp ve karşılaştırma fonksiyonları

### 5.1 strcmp nasıl çalışır

Hoca `strcmp` fonksiyonunun nasıl çalıştığını sordu. Bir öğrenci, dizgiler aynıysa 0, birincisi büyükse 1, küçükse -1 gibi bir değer döndürdüğünü söyledi. Slayttaki örnekler şöyledir (ekrandan, 00:10:00):

```c
strcmp("a", "a"); // returns 0
strcmp("a", "b"); // returns -1 as ASCII value of "a" (97) is less than "b" (98)
strcmp("a", "c"); // return -1
strcmp("z", "d"); // returns 1 as ASCII value of "z" (122) is greater than "d" (100)
```

`strcmp` iki dizgiyi karakter karakter, ASCII değerleriyle karşılaştırır. İlk farklı karakterde hangisinin değeri küçükse o dizgi küçük sayılır.

> **Ek bilgi (derste anlatılmadı):** C standardı yalnız sonucun işaretini (negatif, sıfır, pozitif) garanti eder. Bazı derleyiciler -1 ve 1 yerine iki karakterin farkı gibi başka değerler döndürebilir; bu yüzden sonuç `== 1` ile değil `> 0` ya da `< 0` ile sınanmalıdır. Bu koddaki `> 0` sınaması da bu yüzden doğrudur.

### 5.2 AscComp ve DescComp

Artan karşılaştırma fonksiyonu `feature` değerine göre id, ad ya da soyadı karşılaştırır (ekrandan, 00:30:00 ve 00:35:00):

```c
int AscComp(EMPLOYEE* ptr1, EMPLOYEE* ptr2, int feature){
    if(feature == 0){
        return strcmp(ptr1->d->id,ptr2->d->id);
    }
    else if(feature == 1){
        return strcmp(ptr1->d->name,ptr2->d->name);
    }
    return strcmp(ptr1->d->surname, ptr2->d->surname);
}
```

`feature` 0 ise id, 1 ise ad karşılaştırılır; bunların hiçbiri değilse soyad karşılaştırılır. Azalan karşılaştırma fonksiyonu kopyalanıp yalnız argümanların yeri değiştirilerek yazıldı:

```c
int DescComp(EMPLOYEE* ptr1, EMPLOYEE* ptr2, int feature){
    if(feature == 0){
        return strcmp(ptr2->d->id,ptr1->d->id);
    }
    else if(feature == 1){
        return strcmp(ptr2->d->name,ptr1->d->name);
    }
    return strcmp(ptr2->d->surname, ptr1->d->surname);
}
```

Bubble sort pozitif sonuç gelince iki düğümü takas eder. Artan karşılaştırmada `ptr1` büyükse pozitif döner ve büyük eleman sağa kayar. Azalan karşılaştırmada argümanlar ters olduğu için `ptr1` küçükse pozitif döner ve küçük eleman sağa kayar.

Hoca yazarken yanlışlarını öğrencilerin söylemesini istedi. Ekranda `AscComp` parametresinde `EMLOYEE*` diye bir yazım hatası kaldı (ekrandan, 00:35:00); derleme hatası verince bir öğrenci eksik "P" harfini gösterdi ve düzeltildi.

## 6. main fonksiyonu ve menü

`main` fonksiyonunun ilk satırında iki karşılaştırma fonksiyonunun adresleri bir fonksiyon işaretçisi dizisine konur. Satırın başı karede `int (*ftpr` olarak görünür (ekrandan, 00:30:00); tamamı karede yoktur. Anlatıma göre satır şu biçimdedir (ara adım eklendi):

```c
int (*ftpr[2])(EMPLOYEE*, EMPLOYEE*, int) = {AscComp, DescComp};
```

<!-- BELİRSİZ: fonksiyon işaretçisi dizisinin tanım satırının tamamı karede görünmüyor; yukarıdaki satır anlatımdan kuruldu -->

**Soru:** Bu ilk satırda ne yaptık? Anlamadım.
**Cevap:** İşaretçi tipinde bir dizi oluşturduk. Dizide artan ve azalan karşılaştırma fonksiyonlarımız var. Bubble sort içinde bu fonksiyonları fonksiyon işaretçisiyle çağırmak istiyoruz; hangisinin gönderileceği `main` içinde bu diziden seçilecek.

Sonra değişkenler ve menü döngüsü yazıldı (ekrandan, 00:50:00):

```c
EMPLOYEE *head = NULL;
int option = 0;
int sortType;
int count = 0;
int res;
while(option!=6){
    printf("1-Add\n2-Remove\n3-Sort id\n4-Sort Name\n5-Sort Surname: ");
    scanf("%d",&option);
    switch(option){
        case 1:
            res = addRecord(&head);
            if(res==0){
                count++;
            }
            printRecords(head,printIDFirst);
            break;
        ...
    }
}
```

- `head` başlangıçta `NULL`'dur, yani liste boştur.
- `sortType` artan ya da azalan sıralama seçimini tutar.
- `count` listedeki eleman sayısıdır. Ekleme ya da silme başarılıysa artırılır ya da azaltılır.
- `res` işlemin başarılı olup olmadığını tutar. `addRecord` başarılıysa 0 döndürür.

Silme durumunda kod şöyledir (ekrandan, 01:05:00):

```c
case 2:
    res = removeRecord(&head);
    if(res == 0){
        count -- ;
    }
    printRecords(head, printNameFirst);
    break;
```

Hoca, silmeden sonra listenin bu kez "önce ad" biçiminde yazdırıldığını belirtti; bu bir sıralama değil, yalnız alanların yazılma sırasıdır. Bu bloktaki sayaç koşulu için Bölüm 12'deki ders sonrası nota bakın.

Sıralama durumu (ekrandan, 01:05:00):

```c
case 3:
    printf(" how to sort : 1 -ASC, 2-DESC ");
    scanf("%d",&sortType);
    bubbleSort(&head, count, 0, ftpr[sortType-1]);
    ...
```

`bubbleSort` çağrısının devamı karede görünmez; anlatıma göre `head`'in adresi, `count`, `feature` için 0 ve `ftpr[sortType-1]` gönderilir (ara adım eklendi). Kullanıcı 1 girerse `1-1 = 0` olur ve dizinin 0. elemanı `AscComp` gönderilir; 2 girerse `2-1 = 1` olur ve `DescComp` gönderilir. Bubble sort içinde hangi karşılaştırmanın kullanılacağı böylece fonksiyon işaretçisiyle belirlenir. `case 4` ve `case 5`, `case 3` kopyalanıp `feature` değeri 1 (ad) ve 2 (soyad) yapılarak yazıldı.

## 7. Ekleme: addRecord

```c
int addRecord(EMPLOYEE **head){

    EMPLOYEE *emp;
    emp = (EMPLOYEE*)malloc(sizeof(EMPLOYEE));
    DATA* d = (DATA*)malloc(sizeof(DATA));

    if((emp == NULL)||(d==NULL)){
        return -1;
    }

    emp->d = d;
    printf("Enter name, surname, and id, respectively ");
    scanf("%s %s %s",emp->d->name,emp->d->surname,emp->d->id);
    emp->next = *head;
    *head = emp;
    return 0;
}
```

(ekrandan, 00:40:00 ve 00:45:00)

Yeni eklenen her çalışan için bellekte yer açmak gerekir ve bu dinamik olarak `malloc` ile yapılır. `EMPLOYEE` yapısının içinde bir `DATA` işaretçisi olduğu için iki ayrı yer açılır: biri düğüm (`EMPLOYEE`), biri veri (`DATA`) için. Yer açılamazsa (`malloc` `NULL` döndürürse) fonksiyon -1 döndürür. Sonra düğümün `d` alanına açılan veri alanı atanır ve kullanıcıdan ad, soyad ve id alınır.

Bağlantı iki satırla kurulur. Hoca bunu slayttaki kutular üzerinde gösterdi (ekrandan, 00:55:00):

- Liste boşken `*head` `NULL`'dur. İlk düğüm D1 eklenince `emp->next = NULL` olur ve `*head = emp` ile D1 `head` olur. Tek düğüm olduğu için hem `head` hem `emp` aynı düğümü gösterir.
- D2 eklenirken `emp->next = *head` ile D2'nin `next`'i D1'i gösterir. Sonra `*head = emp` ile `head` artık D2'yi gösterir. Böylece `head` D1'den D2'ye geçer.
- D3 eklenince aynı işlemle liste `head → D3 → D2 → D1` olur.

Hoca, veri yapılarında ekleme ve çıkarma işlemlerinin ilk öğrenilirken zor gelmesinin normal olduğunu, bağlantıları çizerek çalışmanın işe yaradığını söyledi.

## 8. Yazdırma: printRecords

```c
void printRecords(EMPLOYEE *head, void (*fptr)(EMPLOYEE *)){

    EMPLOYEE *tmp = head;
    while(tmp != NULL){
        fptr(tmp);
        tmp = tmp->next;
    }
}
```

(ekrandan, 00:45:00)

Fonksiyon geçici bir `tmp` işaretçisiyle listeyi baştan sona gezer; `tmp` `NULL` olunca döngü durur. Her düğüm için parametre olarak gelen fonksiyonu `fptr(tmp)` ile çağırır. `main`'de `printIDFirst` gönderilmişse her düğüm için o fonksiyon çalışır.

Üç yazdırma fonksiyonu kopyalanarak hızlıca eklendi; içleri karede görünmez. Anlatıma göre `printNameFirst` önce adı, `printSurNameFirst` önce soyadı, `printIDFirst` önce id'yi, sonra soyadı ve adı yazar. Çalıştırma ekranındaki `2 a a` satırı da önce id'nin yazıldığını gösterir (ekrandan, 01:20:00). <!-- BELİRSİZ: üç yazdırma fonksiyonunun printf satırları karede görünmüyor -->

İlk derlemede `printRecords` tanımındaki bir eksik ve `EMPLOYEE` yazımındaki bir hata düzeltildi; ikinci derlemede program çalıştı.

## 9. Silme: removeRecord

Silme fonksiyonu kullanıcıdan bir id alır ve bu id'ye sahip düğümü listeden çıkarır (ekrandan, 01:00:00 ve 01:25:00):

```c
int removeRecord(EMPLOYEE **head){
    char id[12];
    int found = 0;
    printf("Enter id :");
    scanf("%s",id);
    EMPLOYEE *tmp = *head;
    EMPLOYEE *prev = NULL;
    while(tmp !=NULL && !found){
        if (strcmp(tmp->d->id,id)==0){
            found =1;
            if(prev== NULL){
                *head = tmp->next;
            }
            else{
                prev->next= tmp->next;
            }
            free(tmp);
        }
        prev = tmp;
        tmp = tmp ->next;
    }
    return found;
}
```

`found` aranan elemanın bulunup bulunmadığını tutar. `tmp` gezinti işaretçisidir ve `head`'den başlar. `prev`, `tmp`'den önceki düğümü tutar. Ortadaki bir düğüm silinince ondan önceki ve sonraki düğümler birbirine bağlanmalıdır; bunun için önceki düğümün bilinmesi gerekir. Başlangıçta `prev` `NULL`'dur, çünkü kontrol her zaman `head`'den başlar ve `head`'in önünde düğüm yoktur.

Döngüde her düğümün id'si girilen id ile `strcmp` ile karşılaştırılır. Eşitse:

- `prev == NULL` ise silinecek düğüm `head`'dir. `*head = tmp->next` ile `head` bir sonraki düğüme kaydırılır.
- Değilse `prev->next = tmp->next` ile önceki düğüm, silinen düğümün sonrakine bağlanır.

Hoca ikinci durumu slayttaki kutularla tekrar anlattı. Liste `head → D3 → D2 → D1` iken D2 silinecek olsun. `tmp` D2'dir, `prev` D3'tür, `tmp->next` D1'dir. `prev->next = tmp->next` ataması D3'ün `next`'ini D1 yapar; D3 ile D1 arasında bağlantı kurulur ve D2 aradan çıkar.

Eşleşme yoksa `prev = tmp; tmp = tmp->next;` ile ikisi de bir adım ilerler. `tmp` `NULL` olunca döngüden çıkılır.

**Soru:** Bu programda son ekleneni `head` alıyorduk; o zaman `head`'in `prev`'i ondan önceki eleman olmaz mı?
**Cevap:** Hayır. Eklenen her eleman `head` olur ve `head`'in önünde düğüm yoktur, yani `head`'in `prev`'i her zaman `NULL`'dur. Başka tasarımlarda ilk eklenen eleman `head` olabilir; bu tasarımda yeni eklenen eleman `head` olur.

**Soru:** `prev`'i `NULL` tanımladık; hep `NULL` mı kalacak?
**Cevap:** Hayır. Eşleşme bulunamadıkça döngünün sonunda `prev = tmp` ve `tmp = tmp->next` ile ikisi de değişir.

**Soru:** Bu iki satırı her adımda yapmak mı gerekiyor?
**Cevap:** Evet. `while` döngüsünde ilerleyebilmek için her adımda bir sonraki düğüme geçilir; liste üzerinde yineleme (iterasyon) yapılmış olur.

> **Hocanın vurgusu:** Veri yapılarını henüz görmediğiniz için bu kısımda aklınızın karışması çok normal. Bağlantıları çizerek takip edin.

Çalıştırmada birkaç eleman eklendi, silme seçildi ve id olarak 2 girildi; ikinci girilen kayıt id eşleşmesiyle bulunup silindi.

## 10. Takas ve kabarcık sıralaması

### 10.1 swap: yalnız veriyi takas etmek

Bubble sort sürekli takas (swap) işlemi yapar. Hoca kolaylık için düğümlerin yerini değiştirmek yerine yalnız düğümlerin içindeki verinin takas edileceğini söyledi. Örneğin D2 ile D3'ün yerini değiştirmek yerine D2'deki veri D3'e, D3'teki veri D2'ye yazılır. Düğümlerin yerini değiştirmek bağlantıların yeniden kurulmasını gerektirir ve daha karışıktır.

```c
EMPLOYEE* swap(EMPLOYEE* ptr1, EMPLOYEE* ptr2){
    DATA* tmp = ptr2->d;
    ptr2->d = ptr1->d;
    ptr1->d = tmp;

    return ptr2;
}
```

(ekrandan, 01:15:00)

Kodda bir `DATA*` türünden `tmp` oluşturulur, `ptr2`'nin verisi ona atılır, `ptr1`'in verisi `ptr2`'ye, `tmp` de `ptr1`'e atanır. Yazarken fazladan bir ifade kalınca bir öğrenci uyardı ve düzeltildi.

> **Hocanın vurgusu:** En başta iki ayrı yapı tanımlamamızın (struct içinde struct) sebebi buydu: veri ayrı bir yapıda olduğu için sıralamada yalnız `d` işaretçisini takas etmek yeterli oluyor.

### 10.2 Bubble sort

Hoca bubble sort'u slaytla hatırlattı (ekrandan, 00:10:00 slayt listesi). Bubble sort her elemanı yanındakiyle karşılaştırır; örneğin 2 ile 45 karşılaştırılır, gerekiyorsa takas edilir, sonra 45 ile yanındaki 0 karşılaştırılır ve bu böyle devam eder. Hoca bu algoritmanın elemanları teker teker kontrol eden kaba kuvvet (brute force) bir sıralama olduğunu ve maliyetinin yüksek olduğunu söyledi. <!-- BELİRSİZ: bubble sort slaytındaki dizi değerleri ve adımlar küçük görünüyor, okunamadı -->

> **Ek bilgi (derste anlatılmadı):** Bubble sort'un en kötü ve ortalama durumda zaman karmaşıklığı $O(n^2)$'dir. Bir geçişte hiç takas olmazsa durma kontrolü sayesinde zaten sıralı bir listede $O(n)$ sürede biter.

Kod (ekrandan, 01:15:00 ve 01:30:00):

```c
int bubbleSort(EMPLOYEE** head, int count, int feature, int (*fptr)(EMPLOYEE*, EMPLOYEE*,int)){
    EMPLOYEE* h ;
    int i, j, swapped;
    for (i = 0; i<=count; i++){
        h = *head;
        swapped = 0;
        for (j= 0; j< count-i-1; j++){
            EMPLOYEE* p1 = h;
            EMPLOYEE* p2 = p1->next;
            if (fptr(p1,p2,feature)>0){
                swap(p1,p2);
                swapped =1;
            }
            h = h->next;
        }
        if(swapped == 0){
            return 0;
        }
    }
    return 0;
}
```

<!-- BELİRSİZ: 180. satırdan sonrası karede görünmüyor; "h = h->next;", "if(swapped == 0) return 0;" ve son "return 0;" satırları anlatımdan kuruldu -->

Her dış döngü adımında `h` listenin başına alınır ve `swapped` 0 yapılır; henüz takas yapılmamıştır. İç döngüde `p1` o anki düğüm, `p2` onun sonraki düğümüdür; bubble sort her zaman yanındakiyle karşılaştırdığı için `p2 = p1->next` alınır. Karşılaştırma `fptr(p1,p2,feature)` ile yapılır; `fptr` `main`'den gelen `AscComp` ya da `DescComp` olur. Sonuç sıfırdan büyükse iki düğümün verisi takas edilir ve `swapped` 1 yapılır. Sonra bir sonraki düğüme ilerlenir.

Bir geçişte hiç takas olmamışsa (`swapped == 0`) liste zaten sıralıdır; sonraki adımlara geçip boşuna karşılaştırma yapılmadan fonksiyondan çıkılır. Hoca bunun maliyeti azalttığını söyledi.

## 11. Çalıştırma örnekleri

### 11.1 id'ye göre sıralama

Ad, soyad ve id olarak sırasıyla `a a 2`, `b b 3`, `c c 4` girildi (ekrandan, 01:20:00). Her eklemeden sonra liste `printIDFirst` ile yazdırıldı. Yeni eleman başa eklendiği için üçüncü eklemeden sonra çıktı şöyledir:

```text
4 c c
3 b b
2 a a
```

Sonra `3` (Sort id) seçildi. `1` (ASC) girilince liste id'ye göre artan sıralandı (2, 3, 4); tekrar `3` ve `2` (DESC) girilince azalan sıralandı (4, 3, 2).

### 11.2 Ada ve soyada göre sıralama

Aynı soyadlı üç kayıt girildi: "A" ile başlayan iki ad (ikinci harfleri 'h' ve 'y' olan) ve "M" ile başlayan bir ad. id'ler `150000`, `150001`, `150002` biçimindeydi. Ada göre artan sıralamada (`4` ve `1`) önce "A" ile başlayan iki ad geldi. Bu iki ad ilk harfte eşit olduğu için ikinci harfe bakıldı: 'h' (104), 'y'den (121) küçüktür, bu yüzden ikinci harfi 'h' olan ad önce geldi. Ardından "M" ile başlayan ad geldi.

Soyada göre denemek için soyadlar B, C, D yapıldı. Soyada göre azalan sıralamada (`5` ve `2`) sonuç D, C, B oldu; ASCII değeri en büyük olan D başa, en küçük olan B sona geldi.

Hoca, `case 4` ve `case 5`'in `case 3`'ten kopyalandığını, yapılan işlemin aynı olduğunu ve yalnız karşılaştırılan alanın (id, ad, soyad) değiştiğini belirtti.

## 12. Kodun toplu hali ve ders sonrası düzeltmeler

Kod, karelerdeki parçalar birleştirilerek ajan tarafından tek dosyada yeniden kuruldu. Karede görünmeyen yerler (fonksiyon işaretçisi dizisinin tanımı, `case 3-5`'in devamı, yazdırma fonksiyonlarının içi ve `bubbleSort`'un son satırları) anlatıma göre tamamlandı; derleyebilmek için ajan bir de `#include <string.h>` ekledi. Program `gcc -Wall` ile uyarısız derlendi. Bölüm 11.1'deki girdilerle aynı çıktıyı verdi: ekleme sonrası `4 c c`, `3 b b`, `2 a a`; artan sıralamada 2, 3, 4; azalan sıralamada 4, 3, 2. Ada göre artan sıralama da derstekiyle aynı çıktı.

> **Ders sonrası not:** `removeRecord`, eleman bulunursa `found` değerini (1), bulunamazsa 0 döndürür. `main` ise `res == 0` iken `count--` yapar. Yani başarılı silmede sayaç azalmaz, bulunamayan silmede azalır. Derste silmeden sonra program yeniden başlatıldığı için bu görünmedi. Ajanın testinde (üç ekleme, bir silme, sonra sıralama) sayaç düğüm sayısından büyük kaldı, `bubbleSort` `NULL` bir düğüme erişti ve program çöktü. Doğrusu `if(res == 1) count--;` olmalıdır.

> **Ders sonrası not:** `removeRecord` içinde `free(tmp)` çalıştıktan sonra aynı adımda `prev = tmp; tmp = tmp->next;` satırları da çalışır ve serbest bırakılmış belleğe erişilir. AddressSanitizer ile yapılan testte "heap-use-after-free" hatası alındı. Eşleşme bulunduğunda `free`'den sonra `break;` (ya da doğrudan `return 1;`) kullanılmalıdır. Ayrıca düğümün `d` alanı için ayrıca açılan `DATA` belleği de `free(tmp->d)` ile serbest bırakılmalıdır, yoksa bellek sızıntısı olur.

> **Ek bilgi (derste anlatılmadı):** Dış döngüde `i<=count` kullanıldığı için son turlarda iç döngü hiç çalışmaz; bu sonucu etkilemez, yalnız gereksiz turdur. Erken çıkış kontrolü de çoğu durumda bu turlara gelinmeden fonksiyonu bitirir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:10:00; derste sözlü, 00:26:00): C'de `strcmp` fonksiyonu nasıl çalışır? Aşağıdaki çağrılar ne döndürür?

```c
strcmp("a", "a");
strcmp("a", "b");
strcmp("a", "c");
strcmp("z", "d");
```

> **Çözüm:** Derste bir öğrenci aynı dizgilerde 0, birincisi büyükse pozitif, küçükse negatif döndüğünü söyledi; slaytta değerler verildi. `strcmp("a","a")` 0; `strcmp("a","b")` -1 ('a' = 97 < 'b' = 98); `strcmp("a","c")` -1; `strcmp("z","d")` 1 ('z' = 122 > 'd' = 100). Standart yalnız işareti garanti eder.

**Soru 2** (derste sözlü, 00:15:57): Bu uygulamada liste neden "tersten" kuruluyor, yani neden yeni eleman `head` oluyor?

> **Çözüm:** Tasarım tercihi. Yeni düğüm `emp->next = *head; *head = emp;` ile başa eklendiği için en son eklenen eleman `head` olur ve liste `D3 → D2 → D1` diye ilerler. İlk ekleneni `head` tutan tasarım da geçerlidir.

**Soru 3** (derste sözlü, 00:54:29): Bu programda son eklenen eleman `head` ise `head`'in `prev`'i ondan önce eklenen eleman olmaz mı?

> **Çözüm:** Hayır. `prev`, listedeki sırada bir önceki düğümdür, ekleme zamanındaki önceki düğüm değildir. `head` listenin ilk düğümüdür, önünde düğüm yoktur; bu yüzden silmede `prev = NULL` ile başlanır ve `prev == NULL` durumu `head`'in silindiğini gösterir.

**Soru 4** (derste sözlü, 00:30:54): `main`'in ilk satırında ne yapıldı?

> **Çözüm:** İki karşılaştırma fonksiyonunun (`AscComp`, `DescComp`) adresleri bir fonksiyon işaretçisi dizisine kondu. Kullanıcının seçtiği `sortType` ile `ftpr[sortType-1]` seçilir: 1 girilirse artan, 2 girilirse azalan karşılaştırma `bubbleSort`'a gönderilir.

**Soru 5** (derste sözlü, 00:17:28): Ad, soyad ve id için dizi boyutlarını sabit verdiniz; bunu dinamik yapmanın yolu var mı?

> **Çözüm (derste verilmedi):** Yapıda sabit diziler yerine `char *name;` gibi işaretçiler tutulabilir. Girdi önce yeterince büyük bir geçici diziye okunur, sonra `malloc(strlen(gecici) + 1)` ile tam gereken kadar yer açılıp `strcpy` ile kopyalanır. Silmede bu alanlar da ayrıca `free` edilmelidir.

## Dersin Toparlaması

Bu uygulamada bağlı liste üzerinde çalışan bir kayıt sistemi baştan sona yazıldı. Veri ve düğüm ayrı yapılarda tutuldu; ekleme başa yapıldı ve yeni eleman her zaman `head` oldu. Silmede `tmp` ve `prev` işaretçileriyle listede ilerlenip silinen düğümün öncesi ve sonrası birbirine bağlandı. Fonksiyon işaretçileri iki yerde kullanıldı: yazdırma biçimini seçmek için `printRecords`'a, artan ya da azalan karşılaştırmayı seçmek için `bubbleSort`'a fonksiyon gönderildi. Sıralamada düğümlerin yeri değil, içlerindeki veri işaretçisi takas edildi.

Hoca, bağlantıların nasıl kurulduğunu (`head`'in neye atandığını, `tmp`'nin nasıl ilerlediğini) çizerek takip etmeyi ve kodu uygulamadan sonra kendi başına yeniden yazmayı önerdi; bu konular ileride veri yapılarında da temel oluşturacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
