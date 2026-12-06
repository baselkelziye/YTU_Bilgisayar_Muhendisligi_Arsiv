# Ders 15 Genişletilmiş Notu: Özyinelemeli String Ters Yazdırma, İkili Arama Ağacı, Dosyadan Yapı Dizisine Okuma ve Thread'lere Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Özyinelemeli String Ters Yazdırma ve Çağrı Yığını
- 2. İkili Arama Ağacı (BST) Kavramı
- 3. Düğüm Yapısı, Fonksiyon Prototipleri ve main
- 4. createNode Fonksiyonu
- 5. İteratif Ekleme (insert)
- 6. Ağaç Gezinme: Inorder, Preorder, Postorder
- 7. Örnek Ağaç Üzerinde Çalıştırma
- 8. Özyinelemeli Ekleme (insertR)
- 9. Dosyadan Yapı Dizisine Okuma: Nokta ve Ok Operatörü
- 10. Her Kişi İçin Ayrı Dosya Oluşturma
- 11. Process ve Thread Kavramları
- 12. Thread'lerin Sorunları: Bağlam Değiştirme, Senkronizasyon, Açlık, Kilitlenme
- 13. C'de POSIX Thread'leri (pthread)
- 14. Thread Örnekleri: Karışık Çıktı, İki Thread, join ve exit
- Örnek Sorular

## 1. Özyinelemeli String Ters Yazdırma ve Çağrı Yığını

Ders, thread konusuna geçmeden önce birkaç örnekle başladı. İlk örnek, bir string'i özyinelemeli (recursive) olarak tersten yazdırmaktır. Burada string terse çevrilip başka bir değişkene aktarılmıyor; yalnızca karakterler sondan başa doğru ekrana yazılıyor. Ekrandaki kod şudur (ekrandan, 00:10:00):

```c
#include <stdio.h>

void reverse(char *str){
    if(*str){
        reverse(str+1);
        printf("%c",*str);
    }
}

int main(){
    char str[]="Deneme";
    reverse(str);
}
```

<!-- BELİRSİZ: Karede 4. satırın koşulu bir ipucu kutusunun altında kalıyor; anlatıma göre koşul "str'nin gösterdiği değer boş karakter değilse" biçimindedir, burada `if(*str)` olarak yazıldı. -->

Hoca önce bir string'in sonuna gelindiğini nasıl anladığımızı sordu: string'in sonunda boş karakter (`'\0'`, null karakter) vardır. `str`'nin gösterdiği yerdeki değer `'\0'` değilse orada bir karakter vardır; fonksiyon kendini bir sonraki karakterin adresiyle (`str+1`) yeniden çağırır. Bu zincir `'\0'`'a gelince durur ve ardından çağrılar geri döner. En son yapılan çağrı ilk tamamlandığı için karakterler sondan başa doğru yazılır. Program `emeneD` yazar (ajan tarafından `gcc -Wall` ile derlenip çalıştırıldı).

### 1.1 Çağrı yığınındaki adımlar

Hoca bunu ekrandaki beyaz tahtada bir yığın (stack) çizerek anlattı (ekrandan, 00:10:00). Programcı yığını kendisi kullanmıyor; özyinelemeli çağrılar arka planda çağrı yığınını kullanıyor.

- Program açılınca `main` yığına konur; `main`'in değişkenleri burada durur.
- `main` 12. satırda `reverse("Deneme")` çağırır. Yeni çerçeve yığına eklenir ve dönüş noktası olarak 12. satır not edilir.
- 4. satırda `*str` `'D'`'dir, boş karakter değildir; 5. satırda `reverse(str+1)` çağrılır. Bu çağrı da yığına eklenir ve dönüş noktası 5. satırdır.
- Aynı işlem `e`, `n`, `e`, `m`, `e` için tekrarlanır. En sonunda `reverse` boş karakterin adresiyle çağrılır.
- Boş karakterde `if` gövdesine girilmez, fonksiyon 7. ve 8. satıra gelip biter. Fonksiyonun tamamlanması, onun yığından çıkarılması demektir.
- Kontrol bir alttaki çerçevenin 5. satırına döner ve 6. satırdaki `printf("%c",*str)` çalışır. O çerçevede `str` son `e`'yi gösterdiği için `e` yazılır.
- Bu çerçeve de biter, bir alttakine dönülür ve `m` yazılır; böylece sırayla `e`, `n`, `e` ve en sonda `D` yazılır.
- En son `main`'in 12. satırına dönülür ve program biter.

Hoca, bir önceki hafta paylaşılan, programın bellek bölgelerinin kullanımını anlatan bir kitap taramasına da değindi; yığın yapısının ayrıntısı orada anlatılıyor. Tersten yazılan karakterlerin başka bir karakter dizisine aktarılıp saklanmasının da yapılabileceğini, bunun öğrencilere bırakıldığını söyledi.

## 2. İkili Arama Ağacı (BST) Kavramı

İkinci örnek, ayrık matematik dersinden bilinen bir veri yapısının C'de kurulmasıdır: ikili arama ağacı (Binary Search Tree). Sıradan ikili ağaçtan farkı, ebeveyn (parent) ile sol çocuk (left child) ve sağ çocuk (right child) arasında değer ilişkisi bulunmasıdır: küçük değerler sola, büyük değerler sağa yerleşir (ekrandan, 00:15:00).

Bu yüzden veri geldiği sırayla eklenir ve ağaç dengesiz hale gelebilir. Tahtadaki örnekte 1, 2, 3, 4, 5 sırayla eklendi: 1 köke yerleşti, 2 ondan büyük olduğu için sağına, 3 hem 1'den hem 2'den büyük olduğu için 2'nin sağına, 4 ve 5 de aynı şekilde hep sağa eklendi. Sonuçta ağaç tek kollu, liste gibi bir yapıya dönüştü.

> **Hocanın vurgusu:** İkili arama ağacı oluşturmak, ağacı dengeli hale getirmek demek değildir. Bu ikisi karıştırılmamalı; dengeli ağaç oluşturma ayrı bir konudur.

Seviyeler şöyle dolar: ilk gelen eleman mecburen birinci seviyeye, köke (root) yerleşir. İkinci eleman kökün sol ya da sağ çocuğu olur. Sonrakiler alt seviyelere yerleşir. Hoca seviyeleri bilmenin yararlı olduğunu, çünkü bu sayede ağaçların dizilerle de kurulabildiğini söyledi. Bu derste yapı bağlı listelerde olduğu gibi `struct`'larla tasarlanacak. İşlemler olarak ekleme ile gezinme (traversal: preorder, inorder, postorder) yapılacak. Silme bu derste anlatılmadı; hoca silmeyi kendi kendine çalışmayı önerdi ve ekleme ile silmenin ayrıntılarının veri yapıları dersinde işleneceğini söyledi.

## 3. Düğüm Yapısı, Fonksiyon Prototipleri ve main

Ağacı kurmak için önce bir yapıya ihtiyaç var. Her yapı değişkeni bir veri (`data`) ve kendi türünden iki işaretçi (`left`, `right`) tutar. Veri burada `int`'tir; istenirse ayrı bir yapı tanımlanıp veri alanı olarak o yapı da kullanılabilir. Yapının tanımı, karede görünen kısmın üstünde kaldığı için anlatımdan kuruldu:

```c
typedef struct node{
    int data;
    struct node *left;
    struct node *right;
}NODE;
```

<!-- BELİRSİZ: Yapı tanımının satırları karelerde görünmüyor; alan ve tür adları anlatımdan ve sonraki kodlardan (NODE, data, left, right) kuruldu. -->

Fonksiyon prototipleri ve `main` karede şöyle görünüyor (ekrandan, 00:20:00):

```c
NODE* insert(NODE*, int);
NODE* insertR(NODE*, int);
void inOrder(NODE*);
void preOrder(NODE*);
void postOrder(NODE*);
NODE* createNode(int data);

int main(){
    NODE *root=NULL;
    int data;
    do{
        printf("Enter element, 0 to close");
        scanf("%d",&data);
        if(data!=0)
            root = insert(root,data);
    }while(data!=0);
}
```

> **Ders sonrası not:** Karede o anda son satır `}while(data!=0;)` biçiminde, noktalı virgül parantezin içinde yazılmış görünüyor; bu sözdizimi hatasıdır. Doğrusu `}while(data!=0);` olmalıdır. Yukarıdaki kodda düzeltilmiş hali verildi.

`insert` iteratif, `insertR` özyinelemeli ekleme fonksiyonudur. İkisi de `NODE*` döndürür. Gezinme fonksiyonları yalnızca kökün işaretçisini alır. `createNode` bir veriden düğüm üreten yardımcı fonksiyondur.

`main`'de ağacı kurmak için bağlı listelerdeki `head` gibi bir köke ihtiyaç var; başta `NULL`'dır. Kullanıcı 0 dışında bir sayı girdikçe sayı ağaca eklenir, 0 girilince döngü biter.

Kök başlangıçta hiçbir yeri göstermez ve yalnızca ilk eklemede bir kez değişir. Bunu iki yolla çözebiliriz:

- Bağlı listelerde olduğu gibi kökün adresini çift işaretçiyle göndermek.
- Kökü fonksiyondan döndürüp `root = insert(root,data);` ile atamak.

Hoca bağlı listelerde birinci yolu kullandığı için burada ikincisini kullandığını, ikisinin de bilinmesi için böyle yaptığını söyledi.

## 4. createNode Fonksiyonu

Düğüm oluşturmak, dinamik bellek ayırmak demektir. Ekrandaki kod (ekrandan, 00:25:00):

```c
NODE* createNode(int data){
    NODE *tmp;
    tmp = (NODE*) calloc(1,sizeof(NODE));
    tmp->data = data;
    tmp->left = tmp->right = NULL;
    return tmp;
}
```

Yeni düğümün `left` ve `right` alanları `NULL` yapılır, çünkü düğüm oluşturulduğu anda çocukları belli değildir. Çocuklar ancak yeni düğümler geldikçe bağlanır.

## 5. İteratif Ekleme (insert)

Hoca önce iteratif eklemeyi yazdı ve bunun özyinelemeli sürümden biraz daha zor olduğunu belirtti. Fonksiyon kökü ve veriyi alır, önce `createNode` ile yeni düğümü hazırlar.

### 5.1 Kök boşsa

Bağlı listeye eklemede olduğu gibi ilk gelen eleman kesinlikle köktür. Kök hâlâ `NULL` ise yeni düğüm döndürülür (ekrandan, 00:25:00):

```c
NODE* insert(NODE* root, int data){
    NODE *newNode=createNode(data);
    NODE *tmp, *tmp2;
    if(root == NULL){
        /*root = newNode;
        return root;*/
        return newNode;
    }
```

Bilinen genel algoritmada önce `root = newNode;` yapılıp `return root;` yazılır. Hoca bu atamanın burada bir şey değiştirmediğini, doğrudan `return newNode;` denebileceğini gösterdi: fonksiyondaki `root`, `main`'deki `root`'un kopyasıdır; değer kopyalandığı için yerel `root`'a yapılan atama dışarıdaki kökü etkilemez. Dışarıdaki kök, dönen değerin `main`'de atanmasıyla değişir.

> **Hocanın vurgusu:** `NODE *tmp, tmp2;` gibi yazınca ikisinin de işaretçi olduğu sanılıyor, ama yıldız yalnızca ilk değişkene aittir. İkisi de işaretçi olacaksa her birinin önüne ayrı yıldız konmalıdır: `NODE *tmp, *tmp2;`.

### 5.2 Eklenecek yeri bulma

Kök boş değilse yeni düğümün ekleneceği yer bulunmalıdır. Bunun için iki yardımcı işaretçi kullanılır. `tmp` ağaçta aşağı doğru gezer, eklenecek yeri bulur. `tmp2` ise eklenecek yerin bir önceki düğümünü, yani yeni düğümün ebeveynini tutar. Hoca bunu "ördek yavrusu gibi peşinden gezer, bir adım geriden gelir" diye anlattı.

`tmp` başta köke eşitlenir, `tmp2` başta `NULL`'dır. Arama yapraklara kadar, yani `tmp` `NULL` olana kadar sürer. Her adımda önce `tmp` yedeklenir (`tmp2 = tmp`), sonra `tmp` ya sola ya sağa gider.

Hoca burada sağa mı sola mı gidileceğini sordu. Bir öğrenci sağa gidileceğini söyledi; hoca düzeltti: bulunduğumuz düğümün verisi girilen veriden büyükse, girilen veri daha küçüktür ve sola gidilir. Eşitlik durumu sağa verildi. Döngünün son kısmı karede görünüyor (ekrandan, 00:30:00); döngünün başı anlatımdan kuruldu:

```c
    tmp = root;
    tmp2 = NULL;
    while(tmp != NULL){          /* anlatımdan kuruldu */
        tmp2 = tmp;              /* anlatımdan kuruldu */
        if(tmp->data > data){    /* anlatımdan kuruldu */
            tmp = tmp->left;     /* anlatımdan kuruldu */
        }
        else{
            tmp = tmp->right;
        }
    }
```

<!-- BELİRSİZ: Döngünün başlık ve if satırları karelerde görünmüyor; anlatıma göre koşul "tmp NULL olana kadar" ve "tmp'nin verisi büyükse sola" biçimindedir. Hoca karşılaştırmada newNode->data da kullanılabileceğini söyledi. -->

### 5.3 Yeni düğümü ebeveyne bağlama

Döngü bittiğinde `tmp` `NULL`'dır, `tmp2` ise yeni düğümün bağlanacağı yaprağı (ya da tek çocuklu düğümü) gösterir. Yeni düğüm bir önceki düğüm üzerinden bağlanır (ekrandan, 00:30:00):

```c
    if(tmp2==NULL){
        tmp2=newNode;
    }
    else if(tmp2->data<data){
        tmp2->right=newNode;
    }
    else{
        tmp2->left=newNode;
    }
    return root;
}
```

`tmp2`'nin verisi girilen veriden küçükse yeni düğüm sağına, değilse soluna bağlanır. Sonunda kök değişmeden döndürülür.

> **Ders sonrası not:** `if(tmp2==NULL)` dalına bu noktada hiç girilmez, çünkü kök boşsa fonksiyon daha önce `return newNode;` ile çıkmıştır; kök boş değilse döngü en az bir kez döner ve `tmp2` kökü ya da altındaki bir düğümü gösterir. Bu dal zararsızdır ama gereksizdir. Ayrıca bu sürümde eşit değer, arama sırasında sağa gider ama bağlarken `tmp2->data<data` koşulu sağlanmadığı için sola bağlanır. Değerler farklı olduğu sürece fark oluşmaz; eşit değerlerde inorder çıktısı yine sıralı kalır, ama eşitlerin hangi tarafa konduğu arama kuralıyla tutarsız olur. Tutarlılık için bağlama koşulu da arama koşuluyla aynı yazılabilir (`tmp2->data <= data` ise sağa).

## 6. Ağaç Gezinme: Inorder, Preorder, Postorder

Eklemenin doğru olup olmadığını görmek için önce gezinme fonksiyonları yazıldı. Hoca bu fonksiyonların özyinelemeli yazıldığını, iteratif yazımlarının daha zor olduğunu söyledi.

### 6.1 Inorder

Inorder, matematikteki `a+b` gibi infix (araek) yazıma karşılık gelir: `+` kökte, `a` sol çocukta, `b` sağ çocuktadır. Sıra: sol, kök, sağ. Bu kural özyinelemeli düşünülür: düğümün altında başka düğümler varsa önce en sola kadar inilir. Tahtadaki örnekte `a`'nın altına `x` ve `y` eklendi; inorder gezinmede önce `x`, sonra `a`, sonra `y`, ardından kök `+`, en sonda `b` gelir.

Kod (ekrandan, 00:35:00):

```c
void inOrder(NODE* root){//a+b
    if(root!=NULL){
        inOrder(root->left);
        printf("%d ",root->data);
        inOrder(root->right);
    }
}
```

Kök `NULL` olmadığı sürece önce gidebildiği kadar sola gidilir. En son ulaşılan alt ağaç `NULL`'ı gösterince geri dönülür, bulunulan düğümün verisi yazılır ve ardından sağ tarafa doğru derinleşilir.

### 6.2 Preorder

Preorder `+ab` biçimindedir (prefix): önce kök, sonra sol, sonra sağ. Kök gelir gelmez verisi yazdırılır, sonra sol alt ağaca, sonra sağ alt ağaca inilir. Fonksiyonun içinde `inOrder` değil yine `preOrder` çağrılmalıdır. Ekranda başı görünüyor (ekrandan, 00:35:00); devamı aynı kalıpla yazıldı:

```c
void preOrder(NODE* root){//+ab
    if(root!=NULL){
        printf("%d ",root->data);
        preOrder(root->left);
        preOrder(root->right);
    }
}
```

### 6.3 Postorder

Hoca postorder'ın nasıl yazılacağını sınıfa sordu. Bir öğrenci sol ve sağın yerinin değişeceğini önerdi. Hoca postorder'ın `ab+` biçiminde (postfix) olduğunu açıkladı: önce sola, sonra sağa gidilir, en sonda kökteki değer yazdırılır. Aslında her durumda yazdırılan, o anki alt ağacın köküdür; sola indikçe oluşan her alt ağaç ayrı bir ağaç olarak düşünülmelidir.

```c
void postOrder(NODE* root){//ab+
    if(root!=NULL){
        postOrder(root->left);
        postOrder(root->right);
        printf("%d ",root->data);
    }
}
```

<!-- BELİRSİZ: postOrder kodunun ve preOrder'ın son satırlarının karesi yok; anlatıma göre yazıldı ve ajan tarafından derlenip çalıştırıldı. -->

Derleme sırasında `redefinition of 'inOrder'` hatası alındı (ekrandan, 00:35:00); kopyalama sırasında `inOrder` fonksiyonu iki kez yapıştırılmıştı, fazlası silinerek hata giderildi.

## 7. Örnek Ağaç Üzerinde Çalıştırma

Hoca tahtada şu sırayla ekleme yaptı: 5, 8, 3, 1, 7, 9, 4 (ekrandan, 01:00:00). Ağaç şöyle oluşur:

- 5 köke yerleşir.
- 8, 5'ten büyük: 5'in sağına.
- 3, 5'ten küçük: 5'in soluna.
- 1, 5'ten ve 3'ten küçük: 3'ün soluna.
- 7, 5'ten büyük, 8'den küçük: 8'in soluna.
- 9, 5'ten ve 8'den büyük: 8'in sağına.
- 4, 5'ten küçük, 3'ten büyük: 3'ün sağına.

```text
        5
      /   \
     3     8
    / \   / \
   1   4 7   9
```

Önce her eklemeden sonra inorder yazdırıldı. Inorder'da çıktı her zaman sıralıdır:

| Eklenen | Inorder çıktısı |
|---|---|
| 5 | 5 |
| 8 | 5 8 |
| 3 | 3 5 8 |
| 1 | 1 3 5 8 |
| 7 | 1 3 5 7 8 |
| 9 | 1 3 5 7 8 9 |
| 4 | 1 3 4 5 7 8 9 |

Sonra eleman ekleme bittikten sonra üç gezinme birlikte yazdırıldı (girdi: `5 8 3 1 7 9 4 0`):

- Inorder: `1 3 4 5 7 8 9`.
- Preorder: kök 5 yazılır; sola gidilir, kök 3 yazılır; sola gidilir, 1 yazılır; 1'in solu yok, sağı da yok; 3'ün sağına geçilir, 4 yazılır. Sol alt ağaç biter, sağ alt ağaca geçilir: 8, sonra 7, sonra 9. Sonuç `5 3 1 4 8 7 9`.
- Postorder: sol alt ağaçta önce 1, sonra 4, sonra kökü 3; sağ alt ağaçta önce 7, sonra 9, sonra kökü 8; en sonda kök 5. Sonuç `1 4 3 7 9 8 5`.

Bu üç çıktı ajan tarafından aynı kodla (`gcc -Wall`) derlenip çalıştırılarak doğrulandı.

Hoca gezinmelerin iteratif yazımının da mümkün olduğunu, ama en sola gidilirken geçilen düğümleri kaybetmemek için yığın benzeri yapılar gerektiğini ve kodun uzadığını söyledi; hazır kodlarına bakılabilir.

## 8. Özyinelemeli Ekleme (insertR)

Özyinelemeli ekleme, iteratif sürümden daha kısadır: döngüye gerek kalmadan eklenecek yer bulunur ve doğrudan oraya eklenir. Burada da kök kontrolü önemlidir; özyinelemeli algoritmanın temel durumu (base case) kökün `NULL` olmasıdır. Hoca iteratif fonksiyonu kopyalayıp değiştirerek yazdı (ekrandan, 00:40:00). Son hali anlatımdan şöyle kuruldu:

```c
NODE* insertR(NODE* root, int data){
    if(root == NULL){
        root = createNode(data);
        return root;
    }
    if(data >= root->data){
        root->right = insertR(root->right, data);
    }
    else{
        root->left = insertR(root->left, data);
    }
    return root;
}
```

<!-- BELİRSİZ: insertR'nin son halinin karesi yok; karede yalnız kopyalanan sürümün `root = newNode; return newNode;` kısmı görünüyor. Kod anlatımdan kuruldu ve ajan tarafından derlenip çalıştırıldı. -->

Kök `NULL` ise hiç düğüm yoktur: düğüm oluşturulur, köke aktarılır ve döndürülür. Veri kökün verisinden büyük ya da eşitse fonksiyon sağ alt ağaç için yeniden çağrılır. Fonksiyon düğüm döndürdüğü için dönen değer kökün `right` alanına atanır: sağ alt ağaç boşsa yeni düğüm oraya bağlanır, boş değilse alt ağacın kökü aynen geri gelir. Değilse, yani veri küçükse, aynı işlem sol alt ağaç için yapılır. Böylece sürekli büyük değerler geliyorsa en sağa kadar gidilir. Bu sayede yalnızca ilk çağrıda kök oluşturulur, diğer işlemler alt ağaçlarda devam eder.

`main`'de `insertR` aynı ağaçla (`5 8 3 1 7 9 4 0`) çağrıldı ve aynı inorder, preorder, postorder çıktıları elde edildi.

## 9. Dosyadan Yapı Dizisine Okuma: Nokta ve Ok Operatörü

Son örnek dosya işlemlerinden. Amaç dosya okumayı yeniden anlatmak değil, yapı alanlarına erişimde nokta (`.`) ve ok (`->`) operatörlerini ve `&` kullanımını tekrar etmektir; hoca bazı öğrencilerin bunları karıştırdığını söyledi. Dosya nasıl yazıldıysa öyle okunur.

Okunacak `lab.txt` dosyasında beş satır vardır; her satırda bir ad, bir soyad ve bir sayı bulunur (ekrandan, 00:55:00). Örnek biçim:

```text
AD1 SOYAD1 5
AD2 SOYAD2 4
AD3 SOYAD3 3
AD4 SOYAD4 8
AD5 SOYAD5 3
```

(Dosyadaki gerçek adlar yerine genel adlar yazıldı; sayılar ekrandakiyle aynıdır.)

Verileri saklamak için bir yapı tanımlandı (ekrandan, 00:45:00):

```c
#include <stdio.h>
#include <stdlib.h>

typedef struct{
    char isim[20];
    char soyisim[20];
    int no;
}PERSON;
```

Hoca `struct` kelimesinin yanına ad vermenin zorunlu olmadığını, kendi türünden işaretçi içeren (self-referential) bir yapı kurulmayacaksa orasının boş bırakılabileceğini belirtti.

### 9.1 Nokta operatörüyle okuma

Fonksiyon yapı dizisinin işaretçisini alır, dosyayı `"r+"` kipinde açar ve beş kaydı okur. Satırları okumanın iki yolu var: satırı bütün olarak okuyup (`fgets` gibi) sonra `sscanf` ile ayrıştırmak ya da doğrudan `fscanf` ile biçimli okumak. Burada ikincisi kullanıldı; biçim dizgisi dosyanın biçimine uygundur: `%s %s %d\n`. Ekranda (ekrandan, 00:50:00):

```c
void nokta(PERSON *p){
    FILE *fp;
    int i;
    fp = fopen("lab.txt","r+");
    for(i=0;i<5;i++){
        fscanf(fp, "%s %s %d\n",p[i].isim,p[i].soyisim,&p[i].no);
        printf("%s %s %d",p[i].isim, p[i].soyisim,p[i].no );
    }
    fclose(fp);
}
```

<!-- BELİRSİZ: Fonksiyonun adı ve ilk satırları karede görünmüyor; ad anlatımdan ("nokta") alındı. -->

> **Ders sonrası not:** Karede kapatma satırı `flose(fp);` diye yazılmış; derleme hatasından sonra `fclose(fp);` olarak düzeltildi. Ekrandaki `printf` biçiminde `\n` olmadığı için kayıtlar yan yana yazılır; alt alta görmek için büyük olasılıkla sonuna `\n` eklenmelidir.

Öğrencilerin sık sorduğu soru: parametre bir işaretçiyse ok kullanmak gerekmez mi? Hoca şöyle açıkladı: `p` bir dizinin başlangıç adresidir. `p[i]` yazmak, işaretçi aritmetiğiyle `p`'nin `i` kayıt sonrasına gitmek ve oradaki yapıyı almak demektir; dizi indisi adrese kendisi gider. Bu yüzden `p[i]`'nin alanına nokta ile erişilir (`p[i].isim`). `(p+i)` ise bir adrestir; onun gösterdiği yapının alanına ok ile erişilir.

`isim` ve `soyisim` için `&` kullanılmadı, çünkü bunlar karakter dizisidir ve dizi adı zaten bir adrestir. `no` ise `int` olduğu için `&p[i].no` yazmak zorunludur.

> **Hocanın vurgusu:** `no` alanında `&` mecburidir; buna dikkat edilmelidir.

> **Ders sonrası not:** Hoca karakter dizisi alanlarında `&` kullanılsa da olacağını söyledi. `&p[i].isim` aynı adresi verir ve uygulamada çalışır; ancak türü `char (*)[20]` olduğu için `%s` ile kullanıldığında `gcc -Wall` uyarı verir (ajan tarafından denendi). Doğru yazım `&` kullanmamaktır.

Verilerin yapı dizisine alınmasının sebebi, onları işlemektir. Örneğin isme göre sıralamak için kayıtlar diziye alınır, sıralanır, sonra yeniden kaydedilir ya da ekrana yazılır. Tek bir değişkene okuyup hemen yazdırmanın bir anlamı olmaz.

### 9.2 Ok operatörüyle okuma

Aynı iş ok operatörüyle yapıldığında yine dosya açılır ve beş kez dönülür. `p` dizinin ilk kaydını gösterir; alanlara `p->isim`, `p->soyisim`, `&p->no` ile erişilir ve her kayıttan sonra `p` bir artırılır (ekrandan, 00:50:00; karede düzenleme sürüyor, son hali anlatımdan):

```c
void ok(PERSON *p){
    FILE *fp;
    int i;
    fp = fopen("lab.txt","r+");
    for(i=0;i<5;i++){
        fscanf(fp, "%s %s %d\n",p->isim,p->soyisim,&p->no);
        printf("%s %s %d\n",p->isim, p->soyisim,p->no );
        p++;
    }
    fclose(fp);
}
```

Hoca `p` yerine `(p+i)->isim` biçiminin de yazılabileceğini, bunun da aynı sonuca çıktığını söyledi.

`main`'de beş elemanlı iki `PERSON` dizisi oluşturuldu; biri `ok`, diğeri `nokta` fonksiyonuna gönderildi:

```c
int main(){
    PERSON person[5], person2[5];
    ok(person);
    nokta(person2);
    return 0;
}
```

Bu program (`nokta` ve `ok` fonksiyonlarıyla birlikte) ajan tarafından genel adlı bir `lab.txt` ile `gcc -Wall` ile derlenip çalıştırıldı; iki fonksiyon da beş kaydı aynı biçimde okudu.

**Soru:** Ok sürümünde `p` artırılıyor; artırmadan önce başlangıç noktası nerede verildi? **Cevap:** `main`'den diziyi (`person`) gönderdik; `p` dizinin ilk elemanını göstererek başlıyor.

## 10. Her Kişi İçin Ayrı Dosya Oluşturma

Hoca okunan verilerin ister ekrana ister başka bir dosyaya yazılabileceğini gösterdi. Örnek olarak her kişinin adıyla ayrı bir dosya oluşturuldu. Bunun için ikinci bir dosya işaretçisi (`fp2`) tanımlanır. Döngüde ad ve soyad okunduktan sonra `fopen` ile dosya adı olarak kişinin adı (`p[i].isim`) verilir ve dosya yazma (`"w"`) ya da ekleme (`"a"`) kipinde açılır. Sonra `fprintf` ile dosyaya kişinin numarası ve bir metin yazılır, `fclose(fp2)` ile dosya kapatılır. Çalıştırınca klasörde her kişi için ayrı bir dosya oluştu ve her dosyada o kişinin numarası vardı.

```c
FILE *fp2;
/* döngü içinde, kayıt okunduktan sonra: */
fp2 = fopen(p[i].isim, "w");
fprintf(fp2, "%d deneme", p[i].no);
fclose(fp2);
```

<!-- BELİRSİZ: Bu bölümün karesi yok; fopen kipi ve fprintf biçim dizgisi anlatımdan kuruldu ("%d yaz, deneme yaz"). -->

## 11. Process ve Thread Kavramları

Aradan sonra hoca daha önce paylaşılan slaytın ikinci kısmına, thread konusuna geçti. Konunun bu derste anlatılma sebebi, ileride işletim sistemleri dersinde çok thread'li (multi-thread) programlamanın işlenecek olması ve büyük olasılıkla C ile kod yazılmasının istenecek olmasıdır.

### 11.1 Programdan process'e

Hoca beyaz tahtada şu akışı çizdi (ekrandan, 01:10:00):

```text
program.c --(compile)--> program.o --(link)--> program.exe
```

Yazılan `program.c` önce derlenir (compile) ve `program.o` oluşur; varsa başka `.o` dosyalarıyla birlikte bağlanır (link) ve `program.exe` elde edilir. Bu dosya çift tıklanarak ya da komut satırından çalıştırılınca process (süreç) haline gelir: "process is a running program", yani çalışır durumdaki program. Bellekte process için bir yer ayrılır; bu bölgede programın kodu, verisi gibi bölümler bulunur. Her process'in bir kimliği vardır: PID (Process ID).

### 11.2 Yürütme akışı ve thread

Şimdiye kadar yazılan programlar `main`'den başlar ve aşağıya doğru akar. Bir `f()` fonksiyonu çağrılınca akış oraya gider, fonksiyon bitince geri gelir. Herhangi bir anda tek bir şey yapılır, tek bir akış vardır. Bu akışa yürütme akışı (execution flow) denir ve aslında bu bir thread'dir (ekrandan, 01:10:00).

Bazı uygulamalarda yürütme akışı çoklu yapılabilir: bir yere kadar tek koldan gelir, sonra iki koldan, sonra yine tek, sonra üç koldan devam eder. Buna multithreading denir. Örnekler:

- Bir web tarayıcısında birden fazla sayfanın aynı anda kullanılabilmesi.
- Kelime işlemcide yazı yazarken altta yazım denetiminin çalışması.
- Görev Yöneticisi'nde process'lerin PID'leri ve her birinin kullandığı thread sayısı görülebilir; hoca bir tarayıcı process'inin 27 thread kullandığını gösterdi.
- İki matrisin çarpımında bir satırla bir sütun çarpılırken başka bir satır-sütun çarpımı aynı anda yapılabilir.
- Oyunlarda oyuncu yürürken ve ateş ederken rakiplerin de aynı anda yürüyüp ateş edebilmesi. Multithreading olmasaydı biri ateş ederken diğeri ateş edemez, biri yürürken diğeri yürüyemezdi.

### 11.3 İşlemci, çekirdek ve zaman paylaşımı

Bunu sağlayan, işlemcinin çekirdeğinin (core) çok hızlı işlem yapabilmesidir. Tek çekirdekli bir işlemcide dört process varsa işletim sistemi işlemciyi belirli zaman aralıklarında sırasıyla P1'e, P2'ye, P3'e, P4'e verir (ekrandan, 01:10:00). Hoca bunu bir yöneticinin mikrofonu dağıtmasına benzetti: mikrofon kimdeyse o konuşur; işletim sistemi kime sıra verdiyse o çalışır. Her process'e belli bir süre verilir, o sürede işinin ne kadarı biterse o kadar ilerler. 2.4 GHz gibi saat hızlarında saniyede $10^9$ mertebesinde işlem yapıldığı için bu geçişler gözle ve kulakla fark edilmez.

Çok çekirdekli işlemcilerde (4, 8, 16 çekirdek) iş daha da kolaydır, çünkü işler birden çok çekirdekte aynı anda yürütülebilir. Hoca bunun çoklu işlemci (iki ayrı işlemci) olmadığını, tek işlemcinin içinde birden çok çekirdek olduğunu vurguladı. Komut getirme (fetch), çözme (decode) ve yürütme (execute) aşamaları çok çekirdekli ve süperskaler yapılarda daha hızlı yapılır (ekrandan, 01:15:00). Bu sayede gerçek zamana yakın, etkileşimli (interaktif) uygulamalar mümkün olur.

> **Ek bilgi (derste anlatılmadı):** 2.4 GHz, çekirdeğin saniyede $2.4 \times 10^9$ saat çevrimi yaptığı anlamına gelir. Bir çevrimde yapılan komut sayısı mimariye göre değiştiği için "saniyede $10^9$ işlem" bir mertebe tahminidir.

### 11.4 Slayttaki tanım ve process ile thread farkı

Slayttaki tanıma göre thread, farklı kod parçalarının aynı zaman aralığında işletilmesini sağlayan program parçacıklarıdır; zamanlayıcı (scheduler) tarafından bağımsız olarak yönetilebilen küçük bir komut dizisidir, yani küçük bir programdır. Ana program `main`'dir; onun dışında bir fonksiyon yazılır ve `main` ile bu fonksiyon ardışık değil, eşzamanlı (concurrent) ya da paralel çalışır. Ardışık olsaydı önce biri, sonra öbürü yapılırdı. Planlamayı işletim sisteminin çekirdeği (kernel) asenkron olarak yapar. Grafik kullanıcı arayüzleri, tarayıcılar ve çoklu ortam uygulamaları bu sayede kolaylaşır.

<!-- BELİRSİZ: Slayt sayfalarının karesi yok; slayttaki tanım hocanın sesli okumasından aktarıldı. -->

Process ile thread arasındaki fark bellek kullanımıdır: bir uygulamayı iki kez açarsanız iki ayrı process ve iki ayrı bellek bölgesi oluşur. Thread'ler ise aynı bellek bölgesini kullanır; bir process'in altında çok sayıda yürütme akışı oluşturulup yönetilebilir (ekrandan, 01:15:00). Ayrıntılar işletim sistemleri dersinde işlenecek.

## 12. Thread'lerin Sorunları: Bağlam Değiştirme, Senkronizasyon, Açlık, Kilitlenme

Thread'ler arasında ve process'ler arasında geçişler, zaman paylaşımı vardır. Bu geçişlere bağlam değiştirme (context switching) denir; mikrofonun birinden alınıp öbürüne verilmesi gibidir. Bu süre çok uzarsa gecikmelere yol açar.

İkinci sorun paylaşılan verilerdir. Bir process'in birçok thread'i aynı global değişkene erişiyorsa, örneğin bir banka hesabında biri para yatırıyor, biri para çekiyor, biri bakiye sorguluyorsa, biri erişirken diğerlerinin erişmemesi gerekir. Bu senkronizasyon sorunudur ve belli yapılarla çözülür. Ancak senkronizasyon da başka sorunlar doğurur:

- Açlık (starvation): bir thread istediği kaynağa bir türlü ulaşamaz, kaynak sürekli başkalarına verilir.
- Kilitlenme (deadlock): birden fazla kaynak vardır ve kaynak paylaşımı sorunu bir türlü çözülemez, thread'ler birbirini bekler.

## 13. C'de POSIX Thread'leri (pthread)

C'de thread kullanmak için pthread kütüphanesi kullanılır: `#include <pthread.h>` eklenir ve `pthread_t` türünden bir değişken (thread kimliği) tanımlanır. Thread oluşturmak için `pthread_create` fonksiyonu vardır. Bunlar POSIX thread'leridir.

`pthread_create`'in dört parametresi vardır:

- Thread kimliğinin adresi (`pthread_t *`).
- Thread'in özellikleri (attribute). Öncelikler, kilitlenme gibi çok ayrıntılı bir konudur; bu derste `NULL` geçilir.
- Thread'in çalıştıracağı fonksiyon. Fonksiyon işaretçisi gibi, fonksiyonun adı (adresi) verilir.
- Fonksiyona gönderilecek argüman.

Thread fonksiyonu `void *` döndürmelidir; bu sayede thread tamamlandığında ne elde edildiği görülebilir. `pthread_create` bir tamsayı döndürür: thread başarıyla oluşturulursa 0, değilse bir hata numarası.

Hoca adlardaki alt çizgilerin (`pthread_create` gibi) POSIX gösterimi olduğunu söyledi.

> **Ders sonrası not:** "POSIX", işletim sistemi arayüzleri için bir standardın adıdır; pthread'deki "p" bu standarda işaret eder. Kelimeleri alt çizgiyle ayırma bir adlandırma biçimidir (snake_case) ve büyük olasılıkla doğrudan POSIX ile ilgili bir kural değildir.

Derlerken thread kütüphanesi bağlanmalıdır; gcc'de bu `-lpthread` ile yapılır.

> **Ek bilgi (derste anlatılmadı):** Linux'ta derleme komutu büyük olasılıkla `gcc program.c -o program -lpthread` (ya da `-pthread`) biçimindedir. Dev-C++ gibi IDE'lerde bu seçenek proje ya da derleyici ayarlarındaki bağlayıcı (linker) parametrelerine eklenir.

## 14. Thread Örnekleri: Karışık Çıktı, İki Thread, join ve exit

### 14.1 Tek thread: main ile thread fonksiyonunun karışık çıktısı

Slayttaki ilk örnekte bir thread fonksiyonu sürekli "I am thread function" yazar, `main` ise sürekli "I am main function" yazar. `main`'de bir `pthread_t` tanımlanır ve `pthread_create(&id, NULL, &threadFunction, NULL)` biçiminde thread oluşturulur: özellikler `NULL`, fonksiyonun adresi, argüman `NULL`. Dönüş değeri 0 ise başarılı, değilse hatalı mesajı yazılır.

<!-- BELİRSİZ: Bu örneğin kodunun karesi yok; fonksiyon ve değişken adları anlatımdan alındı. -->

Burada iki thread vardır: `main`'in thread'i ve thread fonksiyonunun thread'i. `main` thread fonksiyonunu hiç doğrudan çağırmadı; onu thread yoluyla çağırdı. Çalıştırınca iki mesaj karışık biçimde görüldü, çünkü iki thread işletim sistemi tarafından zaman paylaşımıyla yönetilir. Sıra belli değildir: thread oluşturulur oluşturulmaz ona sıra geldiyse önce onun mesajı, `main`'e sıra geldiyse önce `main`'in mesajı görülür. Program her çalıştırıldığında farklı sonuç verebilir; bilgisayarda birden fazla çekirdek olduğu için bilgisayardan bilgisayara da değişir.

Hoca C'de process oluşturmanın ayrı bir konu olduğunu (ör. `fork`), thread oluşturmanın bundan farklı olduğunu da belirtti.

### 14.2 İki thread ve hangi thread'in çalıştığı

İkinci örnekte iki thread oluşturulur. Thread kimlikleri global bir dizide (`tid`) tutulur ve iki thread de aynı fonksiyonu (`doSomeThing`) çalıştırır. Fonksiyon içinde `pthread_self()` ile o an çalışan thread'in kimliği alınır, `pthread_equal` ile `tid[0]`'a eşit olup olmadığına bakılır: eşitse "First thread processing", değilse "Second thread processing" yazılır. Sonra bir döngüyle gecikme verilir. `main` kısmı ekranda şöyledir (ekrandan, 01:25:00):

```c
{
    int i = 0;
    int err;

    while(i < 2)
    {
        err = pthread_create(&(tid[i]), NULL, &doSomeThing, NULL);
        if (err != 0)
            printf("\ncan't create thread :[%s]", strerror(err));
        else
            printf("\n Thread created successfully\n");

        i++;
    }

    sleep(5);
    return 0;
}
```

<!-- BELİRSİZ: doSomeThing fonksiyonunun ve dosya başının karesi yok; fonksiyonun içeriği anlatımdan aktarıldı. -->

`main`, iki thread'i oluşturduktan sonra `sleep(5)` ile bekletilir; bu, `main` thread'ini uyutmak demektir. `main` biterse diğer thread'lerin işi bitmeden program kapanır.

Hoca önce `sleep` satırı kapalıyken çalıştırdı: iki kez "Thread created successfully" görüldü, ama "First thread processing" ve "Second thread processing" hiç görülmedi, çünkü `main` hemen bitti ve program kapandı. `sleep` açılınca sıra şöyle oldu: thread oluşturuldu, "First thread processing" yazıldı, `main`'e dönüldü, ikinci thread oluşturuldu, "Second thread processing" yazıldı ve ardından beklendi. `main` sonuna bir "main is terminated" mesajı eklenince, `main` daha `sleep`'e geçmeden ikinci thread'e sıra verildiği görüldü.

Hoca programın çalışması sırasında Ctrl+C'ye basılınca thread'lerin bazen bunu hemen kabul etmediğini de gösterdi.

> **Ek bilgi (derste anlatılmadı):** Ekrandaki kodda `strerror` için `<string.h>`, `sleep` için `<unistd.h>` başlık dosyaları gerekir. Bu iki başlık ve `doSomeThing` için gecikmesiz kısa bir gövde eklenerek ajan tarafından `gcc -Wall ... -lpthread` ile derlenip çalıştırıldı; iki thread oluşturuldu ve iki mesaj da görüldü.

### 14.3 join ve exit

Asıl istenen genellikle şudur: thread 1 ve thread 2 işini bitirsin, `main` ondan sonra kapansın. `main` thread'i ana programdır, diğerleri çocuk programlar gibi düşünülebilir. Bu, `join` yöntemiyle yapılır. Thread sonlanırken iki işlem vardır:

- `pthread_exit`: thread sonlanırken bir değer döndürmek için kullanılır. Değer adresle döndürülür.
- `pthread_join`: belirtilen thread sonlanmadan devam edilmemesini sağlar; thread'in döndürdüğü değer de onunla alınır.

Üçüncü örnekte birinci thread bitirirken bir değişkenin adresini, ikinci thread başka bir değişkenin adresini döndürür. `main` kısmında (ekrandan, 01:30:00):

```c
    printf("dedneme");
    pthread_join(tid[0], (void**)&(ptr[0]));
    pthread_join(tid[1], (void**)&(ptr[1]));

    printf("\n return value from first thread is %d\n", *ptr[0]);
    printf("\n return value from second thread is %d\n", *ptr[1]);

    return 0;
}
```

Önce `tid[0]` tamamlanır, sonra `tid[1]`, en sonda `main` biter. Dönüş değerlerini yazdıran satırlara iki thread işini bitirmeden hiçbir şekilde gelinmez. Böylece thread'ler arasında tamamlanma sırası sağlanır. Hoca `join`'den önce bir deneme mesajı yazdırdı; bu mesaj bazen thread mesajlarından önce, bazen sonra göründü. Thread oluştururken gecikme artırılınca ya da azaltılınca sıranın değiştiği görüldü: örneğin döngü 255'e kadar sayacak kadar kısaltılınca deneme mesajı aşağıya düştü.

<!-- BELİRSİZ: ptr dizisinin tanımı, thread fonksiyonundaki pthread_exit çağrısı ve dönen değişkenler karede görünmüyor. -->

> **Ders sonrası not:** Karedeki `printf("dedneme");` satırı hocanın sınama için yazdığı geçici bir mesajdır; "deneme" yazılmak istenmiştir.

Hoca `void *` sayesinde thread fonksiyonundan adres yoluyla bir tamsayı, bir karakter ya da bir yapı döndürülebildiğini vurguladı. Bu thread'e değil `void *`'e özgü bir özelliktir. Thread'in çalışacağı fonksiyon bu biçimde olmalıdır: `void *` argüman alır, `void *` döndürür; `doSomeThing` da böyle bir fonksiyondur. `join` kapatılınca program hata verdi; `join`'in döndürülen değeri alma görevi olduğu için `join` kullanılması gerekti.

> **Ek bilgi (derste anlatılmadı):** `pthread_exit(&deger)` ile döndürülen adresin işaret ettiği değişken, thread bittikten sonra da geçerli olmalıdır (global ya da `static` olmalı, ya da `malloc` ile ayrılmalıdır). Thread fonksiyonunun yerel değişkeninin adresi döndürülürse, thread bitince o bellek geçersiz olur.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:07:21): Bir string'in sonuna geldiğimizi nasıl anlarız?

> **Çözüm:** String'in sonunda boş karakter (`'\0'`) vardır. `*str` `'\0'` olduğunda string'in sonuna gelinmiştir; `reverse` fonksiyonundaki dur koşulu budur.

**Soru 2** (ekrandan, 00:10:00): Aşağıdaki program ne yazar?

```c
void reverse(char *str){
    if(*str){
        reverse(str+1);
        printf("%c",*str);
    }
}
int main(){
    char str[]="Deneme";
    reverse(str);
}
```

> **Çözüm:** `emeneD`. Karakterler özyinelemeli çağrılardan dönüşte yazıldığı için sondan başa doğru çıkar (ajan tarafından derlenip çalıştırıldı).

**Soru 3** (derste sözlü, 00:26:14): İteratif eklemede `tmp`'nin gösterdiği düğümün verisi eklenecek veriden büyükse `tmp` hangi yöne gitmelidir?

> **Çözüm:** Sola (`tmp = tmp->left`). Bulunulan düğümün verisi daha büyükse eklenecek veri daha küçüktür ve küçükler sola gider.

**Soru 4** (derste sözlü, 00:32:56): Inorder ve preorder fonksiyonları verildiğine göre postorder nasıl yazılır?

> **Çözüm:** Postorder `ab+` biçimindedir: önce sol alt ağaç, sonra sağ alt ağaç gezilir, en sonda kökteki değer yazdırılır: `postOrder(root->left); postOrder(root->right); printf("%d ",root->data);`.

**Soru 5** (ekrandan, 01:00:00): Boş bir ikili arama ağacına sırasıyla 5, 8, 3, 1, 7, 9, 4 eklenirse ağaç nasıl olur ve inorder, preorder, postorder gezinme çıktıları nedir?

> **Çözüm:** Kök 5; 5'in solunda 3, sağında 8; 3'ün solunda 1, sağında 4; 8'in solunda 7, sağında 9. Inorder `1 3 4 5 7 8 9`, preorder `5 3 1 4 8 7 9`, postorder `1 4 3 7 9 8 5` (derste çalıştırılarak gösterildi; ajan tarafından da derlenip doğrulandı).

**Soru 6** (ekrandan, 00:15:00): Boş bir ikili arama ağacına 1, 2, 3, 4, 5 sırayla eklenirse ne olur?

> **Çözüm:** Her yeni eleman öncekilerin hepsinden büyük olduğu için hep sağa eklenir; ağaç tek kollu, dengesiz bir yapıya (liste gibi) dönüşür. Kök 1, onun sağında 2, onun sağında 3, onun sağında 4, onun sağında 5.

## Dersin Toparlaması

Bu derste önce özyinelemenin çağrı yığınıyla nasıl çalıştığı string'i tersten yazdırma örneğinde adım adım izlendi. Ardından ikili arama ağacı C'de yapılar ve dinamik bellekle kuruldu: `createNode` ile düğüm üretildi, ekleme hem iteratif (`tmp` ve onu bir adım geriden izleyen `tmp2` ile) hem özyinelemeli yazıldı, kök fonksiyondan döndürülerek güncellendi. Inorder, preorder ve postorder gezinmeler özyinelemeli yazılıp örnek bir ağaç üzerinde doğrulandı; inorder gezinmenin sıralı çıktı verdiği görüldü. Dosya örneğinde yapı dizisine `fscanf` ile okuma yapılırken nokta, ok ve `&` kullanımı tekrar edildi ve her kayıt için ayrı dosya oluşturma gösterildi.

İkinci bölümde process ve thread kavramları, zaman paylaşımı, çok çekirdekli işlemciler, bağlam değiştirme, senkronizasyon, açlık ve kilitlenme anlatıldı. C'de POSIX thread'leri ile `pthread_create`, `pthread_self`, `pthread_equal`, `pthread_exit` ve `pthread_join` örnekler üzerinden gösterildi; thread'lerin çalışma sırasının belirsiz olduğu ve `main`'in thread'leri `join` ile beklemesi gerektiği görüldü. Hoca bu konuların ayrıntısının işletim sistemleri dersinde, ağaçlardaki ekleme ve silme ayrıntılarının da veri yapıları dersinde işleneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
