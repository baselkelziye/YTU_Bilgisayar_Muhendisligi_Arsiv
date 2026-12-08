# Ders 3 Genişletilmiş Notu: Diziler, Linkli Listeler, Çift Linkli ve Dairesel Listeler, Josephus Problemi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dizilere Kısa Bir Dönüş
- 2. Dizilerin Kısıtları ve Linkli Listelere Geçiş
- 3. Linkli Liste Nedir?
- 4. Linkli Liste Bir Soyut Veri Tipidir
- 5. Linkli Listelerde Temel İşlemler
- 6. C'de Linkli Liste: Tip Tanımı, Düğüm Yaratma ve Gezinti
- 7. Linkli Listeye Eleman Eklemek
- 8. Sıralı Linkli Listeye Ekleme: Dizi Gerçekleştirmesi ve Akış Diyagramı
- 9. insert_before Fonksiyonu
- 10. Linkli Listeden Eleman Silmek
- 11. Sıralı Linkli Listeden Silme: Akış Diyagramı ve Örnek
- 12. Çift Linkli Liste
- 13. Dairesel Linkli Liste ve Josephus Problemi
- 14. Dizi mi, Linkli Liste mi?
- Örnek Sorular

## 1. Dizilere Kısa Bir Dönüş

Dersin konusu linkli listelerdi. Hoca, linkli listelerle dizilerin benzerlik ve farklarının önemli olacağını söyleyerek önce dizileri kısaca hatırlattı.

Dizi (array), bir veri öbeği oluşturan bir veri yapısıdır. Aynı türden verileri ardışık olarak tutar ve her elemanına bir indis ile erişilir (ekrandan, 00:10:00). Diziler tek boyutlu olmak zorunda değildir. İki boyutlu bir dizi aslında $m \times n$ boyutlu bir matristir; üç boyutlu dizi kübik bir yapı gibi düşünülebilir. Dört ve daha fazla boyutlu diziler de tanımlanabilir, ama üçten fazla boyutu görselleştiremeyiz.

Dizilerin bu kadar temel olmasının nedeni, daha karmaşık veri yapılarının çoğunun dizilerle kurulmasıdır. Slayttaki liste: listeler, yığıtlar, kuyruklar, yığınlar, stringler. Hoca heap'lerin dizilerle ne kadar hızlı ve kolay kurulduğunu ileride göreceğimizi, kuyrukların ve sabit boyutlu yığıtların da dizilerle yapılabileceğini, ama bunların bir kısmının linkli listelerle de kurulabileceğini söyledi.

### 1.1 İndisleme yaklaşımları

Slaytta üç yaklaşım vardı (ekrandan, 00:10:00):

- **0 tabanlı indisleme:** C ve benzeri dillerde dizinin ilk elemanı 0. gözdedir; $n$ elemanlı bir dizinin son elemanı $n-1$ indisindedir.
- **1 tabanlı indisleme:** Bazı dillerde ilk eleman 1. gözdedir, son eleman $n$ indisindedir. Bazı gerçekleştirmelerde 0. gözde dizinin boyutu tutulur.
- **N tabanlı indisleme:** Negatif indisler, enümerasyon indisleri (örneğin bir gün dizisinde "pazartesi" ilk değeri, "salı" ikinci değeri alır) ya da A, B, C, D gibi karakter indisler kullanılabilir.

Bu farkın pratik önemi döngülerdedir: Bitiş koşulunun `< n` mi `<= n` mi olacağı, kullanılan dilin indis tabanına göre doğru seçilmelidir. Biz C kullandığımız için 0 tabanlı indislemeyle devam ediyoruz. Dizinin $i$. indisindeki elemana `a[i]` ile erişilir: `a[0]` birinci eleman, `a[n-1]` sonuncu elemandır.

> **Hocanın vurgusu:** C'de bir dizi gözünü kullanmadan önce ona anlamlı bir değer atamak tamamen programcının sorumluluğudur. Derleyiciye ve seçeneklerine göre hata alabilirsiniz, ama hiçbir uyarı almadan o gözde kalmış rastgele bir değeri gerçek değermiş gibi okuyabilirsiniz de. Aynı şekilde `a[n]` gibi dizi sınırı dışındaki bir gözü okumak da mümkündür; bellek sanki uzun bir diziymiş gibi erişilebilir. İndis sınırları içinde kalmazsanız hatalı ve tehlikeli sonuçlarla karşılaşırsınız.

### 1.2 Statik ve dinamik dizi tanımı

Statik tanımda tip, ad ve köşeli parantez içinde boyut verilir: `int a[10];` 0'dan 9'a kadar indislenen 10 elemanlı bir dizidir. Boyutu vermeden ilk değerle de tanım yapılabilir: `"dizi"` değeriyle tanımlanan bir karakter dizisi `b` için `b[0]`, `b[1]`, `b[2]`, `b[3]` sırasıyla d, i, z, i karakterleridir. Hoca derste kodu sade tutmak için statik tanımlar kullanabileceğini, ama genellikle dizilerin statik olmasının mantıklı olmadığını, dinamik dizinin asıl kullanılması gereken yol olduğunu söyledi.

Dinamik dizi için bir tip ve ad verilir, sonra `malloc` ile bellekte yer ayrılır ve tipe dönüştürülür (cast). Örneğin 10 elemanlı bir tamsayı dizisi için `10 * sizeof(int)` kadar yer istenir; dönen işaretçi `c` ise elemanlara `c[0]`, `c[1]`, `c[2]` diye erişilir.

**Soru:** Dinamik dizide uzunluğu belirlemiyoruz dedik, ama `malloc` ile zaten belli bir sınırda yer vermedik mi?
**Cevap:** Verdik, ama ayrılan alan `realloc` ile istenildiği gibi küçültülüp büyütülebilir; dinamiklik buradan gelir. Bir elemanla başlayıp ayırmayı büyüte büyüte devam edebilirsiniz; linkli listelerde de böyle yapacağız.

## 2. Dizilerin Kısıtları ve Linkli Listelere Geçiş

Slayttaki kısıtlar (ekrandan, 00:15:00):

- Dizi dinamik boyutlu değilse ona eleman ekleyemeyiz, boyutunu değiştiremeyiz.
- Dinamik boyutlu olduğunda da araya bir eleman eklemek ve aradan bir eleman silmek maliyetlidir.

Bu maliyet şudur: Silinecek (ya da eklenecek) indisten dizinin sonuna kadar bütün elemanlar bir göz kaydırılmalı, yani kopyalanmalıdır. Bu da algoritmik karmaşıklık olarak geri döner. Hoca şu soruyu sordu: Arka arkaya gelen aynı tipteki veri öbeğine istediğim yere düşük maliyetle, sonrasına dokunmadan eleman eklemek ya da oradan eleman silmek istersem ne kullanabilirim? Slayttaki cevap: linkli listeler.

## 3. Linkli Liste Nedir?

Hoca, Türkçe kaynaklarda "bağlantılı liste" diye de geçen linked list için derste "linkli liste" adını kullanacağını söyledi.

Slayttaki tanım (ekrandan, 00:20:00): Linkli liste, işletme sırasında değiştirilebilen bir veri yapısıdır.

- Ardarda gelen elemanlar işaretçiler ile birbirine bağlanır. Yapının dinamikliği işaretçilerden (pointer) gelir; elemanlar bir zincir gibi birbirine bağlanır.
- Dinamik olarak boyutlandırılır, istenilen boyutta oluşturulabilir. Belli bir boyutla başlanabileceği gibi tek elemanla, hatta boş başlanıp zincire halka ekler gibi "oluştur, ekle" adımlarıyla istenildiği kadar uzatılabilir.
- Gereksiz bellek alanı kaplamaz. Hocanın örneği: Bir milyon öğrencinin notlarını işleyecek bir programda sınava kaç kişinin gireceğini bilmiyorsunuz; 3 kişi de girebilir, 800 bin kişi de. Her seferinde bir milyonluk dizi ayırmak yerine linkli liste kullanırsanız, 3 kişi girdiyse yalnız 3 kişilik yer kaplarsınız.
- Düğümler etkin bir şekilde yeniden organize edilebilir. İşaretçiler üzerinde "dans ederek" araya eleman ekleme, silme, listeyi tersine çevirme gibi işlemler hızlı ve basit yapılır.
- İlk düğümün işaretçisini bilmemiz yeterlidir. Dizideki gibi gözlerin nerede durduğunu bilmeye ve bunun için bellek tutmaya gerek yoktur. İlk düğümün adresi verilirse "next, next, next" diye bütün liste gezilebilir; fonksiyonlara da yalnız bu tek işaretçi verilir.
- Son eleman ilk elemana referans verirse döngüsel linkli liste (circular linked list) olur. Normalde son elemanın işaretçisi `NULL`'dır, yani "benden sonra kimse yok" anlamına gelir. Son eleman `head`'i gösterirse sondan başa bir daire çizilmiş olur ve liste üzerinde tekrar tekrar dönülebilir.

### 3.1 Linkli listenin çizimi ve erişim

Linkli liste resimlerde bir dikdörtgen dizisiyle çizilir. Her kutunun sol tarafında tuttuğu veri, sağ tarafında bir sonraki düğümü gösteren işaretçi bulunur. Hocanın örneğinde düğümler birer karakter tutuyordu: A, B, C. Bunların birinci, ikinci, üçüncü eleman olduğunu `head` işaretçisinden biliriz; `head` ilk düğümün bellekteki adresini gösterir.

- `head->data` A'yı verir.
- `head->next` ikinci düğümü gösterir; `head->next->data` B'dir.
- `x = head->next` dersek `x->data` B olur. `x = x->next` dersek `x` C'yi gösterir ve `x->data` C olur.
- C'nin `next`'inde `NULL` vardır; bundan sonra eleman yoktur.

`NULL` kontrolü yapılarak bütün elemanlar baştan sona teker teker gezilip işlenebilir. Hoca "linkli liste aslında bu kadar, gerisi bunun özelleşmiş gerçekleştirmeleri" dedi.

## 4. Linkli Liste Bir Soyut Veri Tipidir

Slayttaki maddeler (ekrandan, 00:25:00):

- Linkli liste soyut bir veri tipidir (Abstract Data Type). Kullanıcı tarafından tanımlanır; basit ve karmaşık veri türlerini barındırabilir. Düğümün içinde ne tutulacağını ve bağlantının tipini tamamen siz belirlersiniz; bir `struct` içinde birden fazla veri, hatta başka bir `struct` tutabilirsiniz.
- Neden soyut? Gerçekleştirme ayrıntıları kullanıcıdan gizlenmiştir. Listede bir işlem yaptığınızda (örneğin eleman eklemek) yalnız bir fonksiyon çağırırsınız. Listenin nasıl oluştuğu ya da ekleme fonksiyonunun nasıl yazıldığıyla ilgilenmezsiniz.

Hoca, başa ekleme, sona ekleme, araya ekleme, silme, tersine çevirme, eleman sayma gibi işlemleri yapan fonksiyonları yazıp bir kütüphane ya da başlık dosyası olarak sunarsanız linkli liste için soyut bir sunum yapmış olacağınızı söyledi. Bu derste ise bu işlemlerin nasıl yapıldığının ayrıntılarına bakılacak.

## 5. Linkli Listelerde Temel İşlemler

Slayttaki liste (ekrandan, 00:30:00):

- Liste yaratmak
- Listeyi gezmek
- Listeye eleman eklemek: başa, araya??, sona
- Listeden eleman silmek: baştan, aradan, sondan
- İki listeyi birleştirmek (sıralı?)
- Liste boyutu bulmak
- Listeyi tersine çevirmek
- Listede eleman aramak

Hoca slayttaki "araya??" ifadesini şöyle açıkladı: Araya ekleme için listenin bir düzeni olmalıdır. Örneğin 8, 10, 12, 14 diye çift sayılardan oluşan sıralı bir listeye 9 eklemek için kendisinden büyük ilk elemanı bulana kadar ilerleyip oraya yerleştirmek gerekir (ters sıralı listede küçük olanı ararız). Sıralı değilse "belli bir değerin önüne ekle" ya da "belli bir değerin arkasına ekle" gibi bir eşitlik kontrolüyle çalışılabilir; bunlar `insert_before`, `insert_after` gibi fonksiyonlarla yazılır.

Silmede de benzer durumlar vardır: en baştaki eleman (dizilerde en maliyetli işlem budur), aradaki bir eleman, sondaki eleman ya da belli bir değere sahip düğüm(ler) silinebilir.

Diğer işlemler için hocanın kısa açıklamaları:

- **Birleştirme (merge):** İki liste kendi içinde sıralıysa küçüktür/büyüktür kontrolleriyle bir düğüm birinden, bir düğüm öbüründen alınarak linkler bağlanır.
- **Boyut bulmak:** Boyut bir değişkende tutulabilir ya da baştan `NULL`'a kadar sayılabilir.
- **Tersine çevirmek:** Örneğin küçükten büyüğe sıralı bir listeyi büyükten küçüğe çevirmek için yalnız linkler tersine çevrilir; dikkat edilmesi gereken nokta linklerin hangi sırayla çevrileceğidir.
- **Arama:** Eleman bulunana kadar ya da `NULL` görülene kadar ilerlenir; `NULL` görüldüyse ve eleman bulunamadıysa eleman listede yoktur.

Hoca, linkli liste kullanarak eklemeli sıralama (insertion sort) yapmayı ve bunun karmaşıklığını incelemeyi de merak edilebilecek bir alıştırma olarak önerdi.

## 6. C'de Linkli Liste: Tip Tanımı, Düğüm Yaratma ve Gezinti

Nesneye yönelik dillerin çoğunda linkli liste hazır tanımlıdır, ama C'de kendimiz oluşturmamız gerekir. En rahat kullanım `typedef` ile bir tip tanımı yapmaktır. Hoca iki yazım gösterdi:

- Birincisinde `struct node` tipini gösteren `link` adlı bir işaretçi tipi tanımlanır; `struct node` içinde belli bir tipte veri ve `link` tipinde `next` adlı bir alan bulunur. Alanın adı istenildiği gibi verilebilir, ama `next` okunması kolay bir addır.
- İkincisinde bir `struct link` tanımlanıp tipine `node` adı verilir; içinde veri ve kendi tipinde bir `next` işaretçisi bulunur.

İkisi de aynı sonucu verir. Hoca derste genellikle ikincisini, daha okunaklı bulduğu için kullandığını söyledi. Slayttaki tanım ve gezinti (ekrandan, 00:35:00):

```c
typedef struct link {
    [type] data;
    struct link *next;
} node;

for (t = head; t != NULL; t = t->next)
    use(t->data);
```

`data` alanına herhangi bir şey konabilir; soyutluk buradan gelir. Kütüphane fonksiyonları da buradaki veriye göre hazırlanır.

### 6.1 Düğüm yaratmak

Yeni bir düğüm yaratmak, dinamik dizi yaratmaktan farklı değildir. Bir işaretçi (`x`) tanımlanır, `malloc` ile `node` büyüklüğünde (veri artı işaretçi kadar) yer ayrılır ve düğüm işaretçisi tipine dönüştürülür. Burada boyut bir sayıyla çarpılmaz, çünkü yalnız tek bir düğüm yaratılır. Linkli listelerde genellikle "bir yarat, ekle; bir yarat, ekle" diye ilerlenir.

### 6.2 Listeyi gezmek

Gezinti `for` döngüsünde `t = head` ile başlar. `t` `NULL` olduğunda son düğüm geçilmiş demektir ve döngü biter. Her adımda `t = t->next` ile bir sonraki düğüme geçilir. Döngünün içindeki `use(t->data)` şimdilik boş bir fonksiyondur; düğümün verisiyle ne yapılacaksa orada yapılır. Dizide 0'dan $n-1$'e gezer gibi, burada `head`'den `NULL`'a gezilir: başlangıçta 0 indisi yerine `head`, bitişte `NULL` kullanılır. Bu gezinti `while` ile de yazılabilir.

## 7. Linkli Listeye Eleman Eklemek

Slayttaki örnekte A, B, C düğümlerinden oluşan bir liste ve `tmp` işaretçisiyle gösterilen, değeri X olan eklenecek eleman vardır (ekrandan, 00:40:00). X'i A'dan sonra eklemek, yani A, X, B, C sırasını elde etmek istiyoruz. Bunun için A'yı `curr` adlı bir işaretçiyle gösteririz.

Yapılması gerekenler: A'nın `next`'i şu an B'yi gösteriyor, X'i göstermeli; X'in `next`'i de B'yi göstermeli. Ama sıra önemlidir. Önce A'nın `next`'ini X'e çevirirseniz B'yi gösteren hiçbir işaretçiniz kalmaz. Elinizde yalnız A ve X'ten oluşan bir liste kalır; B, C ve sonrası bellekte durmaya devam eder ama artık erişilemez (öksüz, "orphan" durumda kalır).

Doğru sıra (ekrandan, 00:40:00):

```c
x->next = a->next; a->next = x;
```

Önce X'in `next`'i A'nın `next`'ine, yani B'ye bağlanır; sonra A'nın `next`'i X'e çevrilir.

> **Hocanın vurgusu:** İşaretçi atamalarının sırası yanlış yapılırsa listenin geri kalanı kaybolur ve bellekte erişilemez halde kalmaya devam eder.

`curr` ve `tmp` kullanılmasının nedeni, eklemenin illa ilk elemandan sonra olmak zorunda olmamasıdır. Belli bir değerden sonra eklenecekse `curr` oraya kadar ilerletilir ve atama orada yapılır.

## 8. Sıralı Linkli Listeye Ekleme: Dizi Gerçekleştirmesi ve Akış Diyagramı

Hoca, algoritmayı akış diyagramıyla gösterip analiz edebilmek için işaretçiler yerine linkli listeyi iki dizi ile tuttu. Liste sıralıdır (örneğin 1, 2, 8, 14, 26) ve yeni gelen eleman sırayı bozmayacak şekilde doğru yere eklenmelidir.

- `a[]` dizisi değerleri tutar.
- `link[]` dizisi her gözdeki elemandan sonra gelen elemanın indisini tutar.
- `head` ilk elemanın (en küçük değerin) indisidir.
- Bir gözün `link` değeri $-1$ ise ondan sonra eleman yoktur; indis negatif olamayacağı için $-1$ liste sonu anlamına gelir. Dinamik listelerde bu kontrolü `NULL` ile yaparız.

Hoca bu gerçekleştirmenin çok ilkel olduğunu ve linkli listenin dinamik yapısını yansıtmadığını, ama algoritmayı adım adım göstermek için uygun olduğunu söyledi.

### 8.1 Akış diyagramı

Slayttaki el çizimi akış diyagramı (ekrandan, 00:45:00):

```text
START
oku: n, a[n], head, link[n], ekle
a[n] <- ekle
n <- n+1
a[head] < ekle ?
  F (başa ekle):
      link[n-1] <- head
      head <- n-1
  T:
      prev <- head
      next <- link[head]
      next != -1 && a[next] < ekle olduğu sürece:
          prev <- next
          next <- link[next]
      link[prev] <- n-1
      link[n-1] <- next
STOP
```

Adımların açıklaması:

- Yeni değer dizinin sonuna (`a[n]`) yazılır ve $n$ bir artırılır, çünkü eleman sayısı arttı; bir sonraki eklemede bu adım yeniden çalışır. Bundan sonra yeni elemanın indisi $n-1$'dir.
- Yeni eleman `head`'deki elemandan küçükse yeni ilk eleman olacaktır: yeni elemanın linki eski `head`'i gösterir, `head` de yeni elemanın indisi olur. Böylece eski başlangıç kaybedilmez.
- Büyükse kendisinden büyük bir eleman bulana kadar ilerlemek gerekir. İlerlerken bir önceki düğümü de kaybetmemek gerekir, çünkü ekleme o düğümün linkini kırıp araya girmektir. Bu yüzden `prev` ve `next` birlikte ilerletilir.
- Döngü iki şekilde biter: listenin sonuna gelinmiştir (`next == -1`, yani yeni eleman sona eklenecek) ya da yeni elemandan büyük bir eleman bulunmuştur. Her iki durumda da `prev`'in linki yeni elemanı, yeni elemanın linki de `next`'i gösterir.

Hoca akış diyagramındaki `if`'in okunurluk için konduğunu, istenirse kaldırılıp daha etkin yazılabileceğini de söyledi.

### 8.2 Örnek

Başlangıç (ekrandan, 00:50:00):

```text
a: 2 4 6 8      n: 4
L: 1 2 3 -1     head: 0
```

Okuma: `head=0`, `a[0]=2`; `L[0]=1` ile `a[1]=4`; `L[1]=2` ile `a[2]=6`; `L[2]=3` ile `a[3]=8`; `L[3]=-1`, liste bitti.

**1 değerini eklemek:**

- 1, 4. göze yazılır: `a: 2 4 6 8 1`, $n=5$.
- `a[head] = a[0] = 2`, 1'den küçük mü? Hayır. Bu yüzden F kolu çalışır.
- `link[4] = head = 0`, `head = n-1 = 4`.
- Sonuç: `L: 1 2 3 -1 0`, `head: 4`.
- Okuma: 4. gözden başla: 1; `L[4]=0`: 2; sonra 4, 6, 8. Dizi sırasız büyüse de `link` dizisi sayesinde sıra korunur.

**5 değerini eklemek:**

- 5, 5. göze yazılır: `a: 2 4 6 8 1 5`, $n=6$.
- `a[head] = a[4] = 1`, 5'ten küçük. T kolu: `prev = 4`, `next = link[4] = 0`.
- `next` $-1$ değil, `a[0]=2 < 5`: `prev = 0`, `next = link[0] = 1`.
- `a[1]=4 < 5`: `prev = 1`, `next = link[1] = 2`.
- `a[2]=6`, 5'ten büyük; yer bulundu, döngüden çıkılır.
- `link[1] = n-1 = 5`, `link[5] = next = 2`.
- Sonuç (ekrandan, 00:50:00): `L: 1 5 3 -1 0 2`; `prev` sırasıyla 4, 0, 1; `next` sırasıyla 0, 1, 2 oldu.
- Okuma: `head=4`: 1; 0: 2; 1: 4; 5: 5; 2: 6; 3: 8; $-1$. Yani 1, 2, 4, 5, 6, 8.

Bu iki adım python ile yeniden çalıştırılarak doğrulandı.

## 9. insert_before Fonksiyonu

Hoca aynı ekleme işinin `struct` ile, dinamik bellekle nasıl yazılacağını gösterdi. Fonksiyon, `next_num` değerini taşıyan düğümün önüne `num` değerli yeni bir düğüm ekler. Liste sıralı olmasa da çalışır; bu yüzden akış diyagramındaki algoritmadan daha basittir. Geriye `head` döndürülür ki listenin başı kaybolmasın.

Ekrandaki kod (ekrandan, 00:55:00); son iki satır kare alındığında slaytta görünmüyordu, hocanın anlatımından eklendi:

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
  current_node->next = new_node;   /* anlatımdan */
  return head;                     /* anlatımdan */
}
```

<!-- BELİRSİZ: Son iki satırın slayttaki tam yazımı karede görünmüyor; hocanın "current'ın next'ini yeni node'u gösterecek şekilde atadım" ve "head'i geri döndürdüm" sözlerinden yazıldı. -->

Akış:

- `current_node` `head`'den başlar. Sonraki düğümün verisi `next_num` olana kadar ilerlenir.
- Tek bir düğümlük yer ayrılır, verisi `num` yapılır.
- Önce yeni düğümün `next`'i `current_node->next`'e bağlanır (X'ten B'ye giden link), sonra `current_node->next` yeni düğüme çevrilir (A'dan X'e giden link).
- `head` geri döndürülür.

> **Hocanın vurgusu:** Bu kodda listenin sonuna (`NULL`'a) gelinip gelinmediği kontrolü yok. Kodu kısa ve anlaşılır tutmak için yazılmadı; `next_num` değerinin listede kesin olduğu varsayıldı. Değer listede yoksa bu kontrolü mutlaka eklemeniz gerekir.

> **Ek bilgi (derste anlatılmadı):** Gösterilen döngü `current_node->next->data` değerine baktığı için `head` düğümünün kendisini hiç kontrol etmez. `next_num` ilk düğümdeyse yeni düğümün listenin başına girmesi ve yeni `head` olarak döndürülmesi için ayrı bir kontrol gerekir.

## 10. Linkli Listeden Eleman Silmek

Aradan sonra hoca, eklemenin başa, sona, önüne, arkasına gibi çeşitlerinin yalnız kontrolleri değiştirdiğini, kodun temel yürüyüşünün aynı kaldığını hatırlattı ve silmeye geçti.

Yine A, B, C listesi olsun ve B silinmek istensin. Yapılacak iş A'nın işaretçisini C'yi gösterecek şekilde değiştirmektir: A'nın `next`'i, A'nın `next`'inin `next`'i olur. Bundan sonra B'ye erişilemez, çünkü B'ye giden tek işaretçi kaybedilmiştir. Bu yüzden B önce geçici bir işaretçide tutulmalı ve sonra bellekten kaldırılmalıdır:

```c
b = a->next;
a->next = b->next;
free(b);
```

B geçici işaretçide tutulduğu için kaybedilmez; A'nın `next`'i B'nin `next`'ine bağlanarak B "bypass" edilir ve `free(b)` ile bellekten silinir.

> **Hocanın vurgusu:** Kodu kalabalıklaştırmamak için slaytlarda bu ayrıntıya girilmese de düzgün çalışan bir kodda silinen düğüm `free` edilmeli, boşuna yer kaplaması önlenmelidir.

## 11. Sıralı Linkli Listeden Silme: Akış Diyagramı ve Örnek

Ekleme örneğindeki gibi `a` ve `link` dizileriyle tutulan sıralı bir liste ve silinecek değer `sil` verilir.

### 11.1 Akış diyagramı

Slayttaki el çizimi akış diyagramı (ekrandan, 01:15:00):

```text
START
oku: n, a[n], head, link[n], sil
sil == a[head] ?
  T (ilk elemanı sil):
      head <- link[head]
  F:
      prev <- head
      adr <- link[head]
      adr != -1 && a[adr] < sil olduğu sürece:
          prev <- adr
          adr <- link[adr]
      adr == -1 || a[adr] > sil ?
          T: yaz "listede yok"
          F: link[prev] <- link[adr]
STOP
```

Açıklama:

- Silinecek eleman ilk elemansa `head` yalnız bir sonraki elemanın indisine taşınır. Dizideki göz yer kaplamaya devam eder; dizi küçültülmez, çünkü bu çok daha maliyetli bir iş olurdu.
- İlk eleman değilse liste gezilir. Silinecek adres arandığı için ikinci işaretçiye `next` yerine `adr` denmiştir. `prev = head`, `adr = link[head]` ile başlanır.
- Liste sonuna gelinmediği ve sıradaki eleman `sil`'den küçük olduğu sürece `prev` ve `adr` birlikte ilerletilir; bu kısım eklemedekiyle birebir aynıdır.
- Döngüden iki şarttan biriyle çıkılır. Sona gelindiyse (`adr == -1`) ya da bulunan eleman `sil`'den büyükse, silinecek değer listede yoktur ve kullanıcıya bir uyarı verilir. Hoca burada "ve" yerine "veya" kullanıldığına dikkat çekti.
- Aksi halde `a[adr]` `sil`'e eşittir; eleman bulunmuştur. `link[prev] = link[adr]` ile önceki eleman sonrakine bağlanır. Silinen göz dizide durmaya devam eder ama erişilemez hale gelir.

Hoca, bu dizi gerçekleştirmesinin etkin olmadığını (boyutlar küçülmüyor, bellekte kaplanan alan azalmıyor), ama algoritmayı izlemek için iyi bir yol olduğunu tekrarladı.

### 11.2 Örnek

Başlangıç (ekrandan, 01:20:00):

```text
a: 2 3 4 6 7 8      n: 6
L: 1 2 3 4 5 -1     head: 0
```

Okuma: 2, 3, 4, 6, 7, 8, sonra $-1$.

**2 değerini silmek:**

- `sil == a[head]`, yani `2 == a[0]`: doğru.
- `head = link[0] = 1`.
- Sonuç: 0. göz (2 değeri) artık erişilemez; slaytta griye boyanmıştır. Liste 3, 4, 6, 7, 8 olarak okunur.

**6 değerini silmek:**

- `a[head] = a[1] = 3`, 6'ya eşit değil; F kolu.
- `prev = head = 1`, `adr = link[1] = 2`.
- `adr` $-1$ değil, `a[2]=4 < 6`: `prev = 2`, `adr = link[2] = 3`.
- `a[3]=6`, 6'dan küçük değil; döngüden çıkılır.
- `adr == -1`? Hayır. `a[3] > 6`? Hayır. Eleman bulundu.
- `link[prev] = link[adr]`, yani `link[2] = link[3] = 4`.
- Sonuç (ekrandan, 01:20:00): `L: 1 2 4 4 5 -1`, `head: 1`; `prev` sırasıyla 1, 2; `adr` sırasıyla 2, 3.
- Okuma: `head=1`: 3; `L[1]=2`: 4; `L[2]=4`: 7; `L[4]=5`: 8; `L[5]=-1`, bitti. Yani 3, 4, 7, 8. 6 değeri de artık erişilemez.

Bu iki adım python ile yeniden çalıştırılarak doğrulandı.

Hoca, silme işleminin işaretçili C kodunu slaytlara koymayı unuttuğunu, eklemeden çok daha basit olduğunu söyledi ve kendi kodunu sohbet penceresine yapıştırdı. Kodun yaptığı iş, silinecek elemanı bulana kadar ilerlemek ve öncekinin işaretçisini silinen düğümün `next`'ine bağlamaktır. Hoca ayrıca `current`, `previous` gibi adlar kullanmanın okunurluğu artıracağını belirtti.

<!-- BELİRSİZ: Hocanın sohbet penceresine yapıştırdığı silme kodunun metni ekranda ya da altyazıda yer almıyor. -->

## 12. Çift Linkli Liste

Şimdiye kadar görülen listeler tek yönlüydü. Linkli listeler çok dinamik yapılardır; işaretçi mantığı istenen yöne işletilebilir. İleri gidebiliyorsak geri de gidebiliriz: çift linkli liste (double linked list).

Slayttaki tanım (ekrandan, 01:25:00):

- Linkli düğümlerde her iki yönde işaretçiler mevcuttur.
- Liste hem ileri doğru hem geri doğru gezilebilir.
- Bunun için ileri ve geri hareketi kontrol eden iki işaretçi kullanılır.

Her düğümde `prev` ve `next` olmak üzere iki işaretçi bulunur. `head` yanında listenin sonunu gösteren bir `tail` işaretçisi de tutulur. Slayttaki A, B, C listesinde `head->next` B'ye, oradan `next` C'ye (`tail`), oradan `NULL`'a gidilir. Aynı şekilde `tail`'den `prev` ile B'ye, B'den A'ya, A'dan `NULL`'a gidilir. Çizimde `prev` düğümün sol tarafında, `next` sağ tarafında gösterilir.

### 12.1 Eleman ekleme

Slaytta `curr` ile gösterilen düğümden sonra `new` düğümü eklenir (ekrandan, 01:30:00):

```c
new->next = curr->next;
curr->next->prev = new;
curr->next = new;
new->prev = curr;
```

Adımlar:

1. Bir sonraki düğümün adresini kaybetmemek için önce yeni düğümün `next`'i `curr`'ün sonrakine bağlanır. Bu yapılmazsa sonraki düğüme yalnız `tail`'den geriye giderek ulaşılabilir; hoca bunun saçma bir çözüm olacağını söyledi.
2. Sonraki düğümün `prev`'i yeni düğümü gösterecek şekilde değiştirilir. Bu adımda `curr->next` henüz değişmediği için sonraki düğüme hâlâ onunla erişilir.
3. `curr`'ün `next`'i yeni düğüme çevrilir.
4. Yeni düğümün `prev`'i `curr`'e bağlanır.

Hoca dördüncü adımı derste sordu.

**Soru:** Yeni düğümün `prev`'ini neye bağlayabiliriz?
**Cevap:** Bir öğrenci "`curr`" dedi; hoca doğruladı. `curr->next` değişti ama `curr` işaretçisinin kendisi değişmedi, hâlâ önceki düğümü gösteriyor. Bu yüzden `new->prev = curr` yazılabilir.

> **Hocanın vurgusu:** Sıraya dikkat etmek gerekir: önce yeni düğümün `next`'i, sonra takip eden düğümün `prev`'i, sonra `curr->next`, en son yeni düğümün `prev`'i. Tek yönlü listede bir ekleme iki atama ile yapılırken, çift linkli listede hem `next`'ler hem `prev`'ler güncellendiği için dört atama gerekir.

### 12.2 Eleman silme

Silme de benzer mantıktadır ama daha basittir. Üç düğümlü bir çift linkli listede ortadaki düğüm silinmek istensin. Silinecek düğüme bir işaretçi tutmak, sonradan `free` edebilmek için iyi olur. Burada da sıra önemlidir:

1. Önce geri yöndeki bağ atlanır: silinecek düğümün sonrakinin `prev`'i, silinecek düğümün `prev`'ini gösterecek şekilde güncellenir.
2. Sonra ileri yöndeki bağ atlanır: silinecek düğümün öncekinin `next`'i, silinecek düğümün `next`'ini gösterecek şekilde güncellenir.

Bundan sonra düğüm `free` edilirse geriye birinci ve üçüncü düğümden oluşan, iki yönde de doğru bağlı bir liste kalır.

> **Ek bilgi (derste anlatılmadı):** Silinecek düğüm `p` ile gösterilirse bu iki adım C'de `p->next->prev = p->prev; p->prev->next = p->next; free(p);` biçiminde yazılır. İlk ya da son düğüm silinirken `p->prev` ya da `p->next` `NULL` olacağı için ayrıca `head` ve `tail` güncellenmelidir.

Hoca, hem ileri hem geri tarama gerektiren problemlerde çift linkli listelerin işlemleri kolaylaştırdığını ve bazı algoritmalarda karmaşıklığı azalttığını söyledi.

## 13. Dairesel Linkli Liste ve Josephus Problemi

Linkli listeler nasıl bağlanırsa o şekli alır; probleme göre değiştirilerek özel çözümler geliştirilebilir. Sık kullanılan yapılardan biri dairesel (döngüsel, circular) linkli listedir. Son düğümün işaretçisi `NULL`'a değil `head`'e bağlanırsa liste üzerinde sürekli dönülebilir. Elemanları dairesel olarak sürekli dizmek gereken durumlarda böyle bir yapı kurgulanabilir. Literatürde dairesel linkli liste için en sık anlatılan örnek Josephus problemidir.

### 13.1 Problemin hikâyesi

Slayttaki hikâye (ekrandan, 01:35:00):

- Roma imparatoru Nero, Yahudi ayaklanmasının bastırılması için general Vespasian'ı görevlendirmiştir.
- Vespasian'ın emrindeki askerler ünlü Yahudi tarihçisi Flavius Josephus ve 40 arkadaşını bir mağarada esir alırlar.
- Vespasian esirlerin çember şeklinde dizilmelerini ve her kişiye belli bir yön takip edilerek 1'den 41'e kadar numara verilmesini ister.
  - 1'inciden başlayarak 3'e kadar sayıp 3'üncü kişinin öldürülmesini, sonra 4'ten başlayarak üçe kadar sayıp 6'ncının ve böylece sadece iki esir kalıncaya dek her üç kişiden birinin öldürülmesini emreder.
  - Esirler 3, 6, 9 gibi numaraları almak istemezler ama bu numaralar zorla verilir.
  - Josephus hızla yaptığı hesaplamayla sona kalacak iki numarayı bularak kendisinin ve yakın arkadaşının hayatını kurtarır.
  - Sonrasında Vespasian'ın Roma imparatoru olacağı kehanetinde bulunması sayesinde bağışlanır.

Hoca hikâyenin internetten alındığını ve doğruluğunu teyit etmediğini söyledi. Problemin özü şudur: Belli sayıda kişi diziliyor, belli aralıkla eleniyor ve sona kimin kalacağı bulunmaya çalışılıyor. Hoca daha insancıl bir örnek de verdi: $n$ kişilik bir sınıfta başkan seçmek için toplamdan küçük bir sayı belirlenir (örneğin 41 kişide beşer beşer saymak), her o sayıya gelindiğinde o kişi başkan olma hakkını kaybeder, sona kalan başkan olur.

### 13.2 N = 9, M = 5 için adım adım çözüm

Basit olsun diye 9 kişi alındı ve her 5. kişi elendi: $N = 9$, $M = 5$ (ekrandan, 01:40:00). Kişiler 1'den 9'a çembere dizilir; bunlar tek yönlü dairesel linkli listenin düğümleridir.

- 1'den başla, 5 say: 1, 2, 3, 4, 5. **5** elenir; 4, 6'ya bağlanır.
- 6'dan 5 say: 6, 7, 8, 9, 1. **1** elenir. Liste dairesel olduğu için sondan başa dönmek yalnız `next`'e gitmektir; 9, 2'ye bağlanır.
- 2'den say: 2, 3, 4, 6, 7. **7** elenir; 6, 8'e bağlanır.
- 8'den say: 8, 9, 2, 3, 4. **4** elenir; 3, 6'ya bağlanır.
- 6'dan say: 6, 8, 9, 2, 3. **3** elenir; 2, 6'ya bağlanır.
- 6'dan say: 6, 8, 9, 2, 6. Sayım kendisine döner; **6** elenir; 2, 8'e bağlanır.
- 8'den say: 8, 9, 2, 8, 9. **9** elenir; 8 sonrakine, 2'ye bağlanır.
- 2'den say: 2, 8, 2, 8, 2. **2** elenir.
- Sona **8** kalır.

Eleme sırası 5, 1, 7, 4, 3, 6, 9, 2 ve sona kalan 8'dir; bu, slayttaki çizimle ve C kodunun çıktısıyla aynıdır. Hoca, hangi sayıda durulacağının (son kişi, son dört kişi gibi; burada son dört kişi 2, 6, 8, 9'dur) probleme göre seçilebileceğini söyledi. Örneğin 8. kişi yaşatılmış ya da başkan seçilmiş sayılabilir. Dizi tabanlı (`a` ve `link` dizileriyle) bir çözüm de yapılabilirdi ama çok daha karmaşık ve anlaşılmaz olurdu.

### 13.3 Josephus kodu

Ekrandaki kod (ekrandan, 01:45:00); `struct` tanımı slaytta yoktu:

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

Hocanın anlatımı:

- İlk düğüm `t` `malloc` ile yaratılır. Geçici değişken `x` ilk olarak `t`'yi gösterir. `t->data = 1` ve `t->next = t` ile tek düğümden oluşan, kendini gösteren bir dairesel liste kurulur.
- Döngüde 2'den $N$'e kadar düğümler yaratılır, verisi `i` yapılır ve `next`'i `t`'ye (`head`'e) bağlanır. Böylece 9 düğümlü dairesel liste oluşur.
- Eleme döngüsü tek düğüm kalana kadar (`x == x->next` olana kadar) döner. Her turda $M-1$ adım ilerlenir, sonra `x->next = x->next->next` ile $M$. düğüm listeden çıkarılır ("4'e gittim, 5'i öldürdüm"). `N--` ile kalan kişi sayısı takip edilebilir.
- Döngü bitince kalan düğümün verisi yazdırılır. $N=9$, $M=5$ için sonuç 8'dir. Farklı $N$ ve $M$ değerleri için sonuç doğal olarak farklıdır.

**Soru:** Döngüde her yeni düğümün `next`'i `t`'ye bağlanıyor; böylece hepsinin `next`'i birinci düğüm olmuyor mu, düğümler birbirine nasıl bağlanıyor?
**Cevap:** Hoca kodu çalıştırıp baktı, bir satırın eksik olduğunu, kopyalarken silinmiş olabileceğini kabul etti. Düğümlerin önce birbirine bağlanması, en sonuncunun `next`'inin de `t`'ye bağlanması gerektiğini söyledi ve tam kodu dersin sayfasında paylaşacağını belirtti.

> **Ders sonrası not:** Ekrandaki kod aslında doğrudur. `x = (x->next = malloc(sizeof *x));` satırı önce önceki düğümün `next`'ini yeni düğüme bağlar, sonra `x`'i yeni düğüme taşır; her turda yalnız en yeni düğümün `next`'i `t`'yi gösterir ve bir sonraki turda bu bağ yeni düğüme çevrilir. Kod `typedef struct node *link; struct node { int data; link next; };` tanımıyla tamamlanıp `gcc -Wall` ile derlendi ve çalıştırıldı (ajan tarafından test edildi): eleme sırası 5, 1, 7, 4, 3, 6, 9, 2 ve çıktı 8 oldu. Hocanın çalıştırdığı kopya büyük olasılıkla ekrandakinden farklıydı.

### 13.4 Diğer dairesel yapılar

Çift linkli listeler de dairesel yapılabilir. Hoca bunu şifre çarklarına benzetti: Döngü üzerinde ileri geri, her yöne dairesel dönmek istiyorsanız dairesel çift linkli liste kullanabilirsiniz. Ayrıca linkli listelerde bazı koşullar yüzünden döngüler (loop) oluşabileceğini, bu döngülerin tespit edilmesinin ayrı bir problem olduğunu söyledi. Linkli listeler esnektir; probleme göre düşünülüp kurgulanmalıdır.

## 14. Dizi mi, Linkli Liste mi?

Hoca günün sonunda iki yapıyı karşılaştırdı. Bazı durumlarda diziler, bazı durumlarda linkli listeler daha avantajlıdır; tasarım buna göre yapılmalıdır.

| Durum | Uygun yapı | Neden |
|---|---|---|
| Hep sona ekleme/silme | Dinamik dizi | Linkli listede sona erişim her seferinde $O(n)$; dizide son elemana doğrudan erişilir |
| Rastgele (indisle) erişim | Dizi | Dizide $O(1)$, linkli listede bir elemana erişim $O(n)$ |
| Sıralı veride değer arama | Dizi | Dizide $O(\log n)$ ile aranabilir; linkli listede $O(n)$ |
| Boyutu bilinmeyen, sürekli ekleme/silme | Linkli liste | Gereksiz bellek ayırmadan büyür ve küçülür |
| Elemanlara sırayla erişip yeniden düzenleme | Linkli liste | İşaretçi değişiklikleriyle kaydırmasız düzenleme |

Hoca ayrıca linkli listelerle dizi gerçekleştirmelerinin de rahatlıkla yapılabileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Sıralı dizide $O(\log n)$ arama ikili arama (binary search) ile yapılır: her adımda ortadaki elemana bakılıp aranan değerin hangi yarıda olduğu belirlenir. Bu yöntem rastgele erişim gerektirdiği için tek yönlü linkli listede etkin uygulanamaz.

## Örnek Sorular

### Soru 1: Çift linkli listede ekleme

(derste sözlü, 01:28:41)

Çift linkli listede `curr`'den sonra `new` düğümü eklenirken önce `new->next = curr->next;`, sonra `curr->next->prev = new;`, sonra `curr->next = new;` atamaları yapıldı. Dördüncü adımda `new->prev` hangi işaretçiye bağlanmalıdır?

> **Çözüm:** `new->prev = curr;` Üçüncü adımda `curr->next` değişti, ama `curr` işaretçisi hâlâ önceki düğümü gösteriyor.

### Soru 2: Linkli liste ile matris (Quiz)

(derste sözlü, 01:52:14)

Sağ ve alt işaretçileri barındıran bir linkli liste veri yapısı kullanarak bir matris gerçekleştirmesi yapın. Başta matris yoktur ve boyutu önceden alınmaz. Kullanıcı her seferinde bir değer ile bir koordinat girer (örneğin değer 5, koordinat (2,2)). Matris o koordinatı içerecek kadar yoksa satır ve sütun eklenerek büyütülür; koordinat zaten varsa oraya gidilip değer yazılır, eski değer varsa üzerine yazılır. Her girdiden sonra matris ekrana yazdırılır; boş gözler `NULL` değerinde kalır ve ekrana `*` olarak basılır. Ekrana işaretçi okları değil yalnız sayılar yazılır; iki haneli değerler için hizalama yapılması istenir. Hocanın örnek girdileri sırasıyla şunlardı: 5 değeri (2,2)'ye, 4 değeri (0,2)'ye, 8 değeri (1,0)'a, 3 değeri (1,4)'e (0 tabanlı koordinatlar; son girdi matrisi 5 sütuna çıkarır).

<!-- BELİRSİZ: Quiz metni ve örnek çıktılar ekranda görünmüyor; soru hocanın sözlü açıklamasından kuruldu. Girdi sırasının "değer, satır, sütun" olduğu "5,2,2" örneğinden çıkarıldı. -->

> **Çözüm (derste verilmedi):** Aşağıdaki kod ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve hocanın dört örnek girdisiyle çalıştırıldı. Her düğüm bir değer, doluluk bayrağı ve `sag`/`alt` işaretçileri tutar. Sütun eklerken her satırın sonuna bir düğüm eklenip bu yeni düğümler yukarıdan aşağıya `alt` ile bağlanır; satır eklerken son satırın her düğümünün altına bir düğüm eklenip bunlar `sag` ile bağlanır.

```c
#include <stdio.h>
#include <stdlib.h>

typedef struct dugum {
    int deger;
    int dolu;                 /* 0 ise goz bos (ekranda *) */
    struct dugum *sag, *alt;
} Dugum;

Dugum *yeni_dugum(void) {
    Dugum *d = malloc(sizeof(Dugum));
    d->deger = 0; d->dolu = 0; d->sag = NULL; d->alt = NULL;
    return d;
}

void sutun_ekle(Dugum *bas) {         /* en saga bir sutun */
    Dugum *satir = bas, *ust_yeni = NULL;
    while (satir != NULL) {
        Dugum *p = satir;
        while (p->sag != NULL) p = p->sag;
        p->sag = yeni_dugum();
        if (ust_yeni != NULL) ust_yeni->alt = p->sag;
        ust_yeni = p->sag;
        satir = satir->alt;
    }
}

void satir_ekle(Dugum *bas) {         /* en alta bir satir */
    Dugum *son = bas, *p, *onceki = NULL;
    while (son->alt != NULL) son = son->alt;
    for (p = son; p != NULL; p = p->sag) {
        Dugum *d = yeni_dugum();
        p->alt = d;
        if (onceki != NULL) onceki->sag = d;
        onceki = d;
    }
}

void yazdir(Dugum *bas) {
    Dugum *satir, *p;
    for (satir = bas; satir != NULL; satir = satir->alt) {
        for (p = satir; p != NULL; p = p->sag) {
            if (p->dolu) printf("%3d", p->deger); else printf("  *");
        }
        printf("\n");
    }
    printf("\n");
}

int main(void) {
    Dugum *bas = NULL;
    int deger, satir, sutun, satir_sayisi = 0, sutun_sayisi = 0, i;
    /* Girdi: deger satir sutun (0 tabanli) */
    while (scanf("%d %d %d", &deger, &satir, &sutun) == 3) {
        if (satir < 0 || sutun < 0) break;
        if (bas == NULL) { bas = yeni_dugum(); satir_sayisi = sutun_sayisi = 1; }
        while (sutun_sayisi <= sutun) { sutun_ekle(bas); sutun_sayisi++; }
        while (satir_sayisi <= satir) { satir_ekle(bas); satir_sayisi++; }
        Dugum *p = bas;
        for (i = 0; i < satir; i++) p = p->alt;
        for (i = 0; i < sutun; i++) p = p->sag;
        p->deger = deger; p->dolu = 1;   /* varsa uzerine yazilir */
        yazdir(bas);
    }
    return 0;
}
```

Örnek girdilerle son çıktı (ajanın çalıştırmasından):

```text
  *  *  4  *  *
  8  *  *  *  3
  *  *  5  *  *
```

## Dersin Toparlaması

Bu derste önce dizilerin yapısı, indisleme yaklaşımları, statik ve dinamik tanımları hatırlatıldı ve dizilerde araya ekleme ile aradan silmenin kaydırma maliyeti gösterildi. Bu maliyete çözüm olarak linkli listeler tanıtıldı: yalnız `head` işaretçisiyle erişilen, düğümleri işaretçilerle bağlı, gerektiği kadar büyüyen soyut bir veri tipi. Ekleme ve silmede işaretçi atamalarının sırasının neden kritik olduğu, sıralı liste üzerinde ekleme ve silme algoritmalarının `a`/`link` dizileriyle akış diyagramı üzerinden adım adım nasıl işlediği ve aynı fikrin C'de `malloc` ve `free` ile nasıl yazıldığı görüldü.

Ardından çift linkli listelerde dört adımlı ekleme ve iki adımlı silme, dairesel linkli listeler ve bunun klasik uygulaması olan Josephus problemi ($N=9$, $M=5$ için sona 8 kalır) işlendi. Ders, dizi ile linkli listenin hangi durumda tercih edileceğini erişim, arama ve ekleme/silme maliyetleri üzerinden karşılaştırarak kapandı. Hoca, heap'lerin dizilerle ne kadar kolay kurulduğunu ilerideki derslerde göreceğimizi söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
