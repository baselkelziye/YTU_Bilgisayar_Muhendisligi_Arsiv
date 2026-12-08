# Ders 5 Lab Genişletilmiş Notu: Sağ ve Aşağı İşaretçili Bağlı Liste ile Büyüyen Matris

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun niteliği
- 2. Bağlı listelerde farklı bağlantı yönleri
- 3. Problem: bağlı düğümlerle büyüyen matris
- 4. Bir öğrenci kodu üzerinden hata ayıklama
- 5. Çözüm fikri: maksimumları tutup eksik düğümleri yaratmak
- 6. Örnek Sorular
- 7. Dersin Toparlaması

## 1. Oturumun niteliği

Bu kayıt, haftalık uygulama saatine aittir. Oturum bir değerlendirme uygulaması olarak planlanmıştı, ancak yapılmadı. Kaydın büyük bölümü idari konuşmalardan oluşur ve bu notta yer almaz. Akademik kısım iki yerde toplanır: hocanın bir önceki uygulamada sorulan bağlı liste sorusunun amacını açıklaması (yaklaşık 00:04:57–00:05:51) ve bir öğrencinin bu soru için yazdığı kodun birlikte incelenip hocanın çözüm fikrini anlatması (yaklaşık 00:19:09–00:27:24).

## 2. Bağlı listelerde farklı bağlantı yönleri

Hoca, derslerde tek yönlü ve ikili (çift yönlü) bağlı listelerin üzerinde ayrıntılı durulduğunu hatırlatarak sorunun asıl amacını şöyle açıkladı: bir bağlı listede düğümün mutlaka "bir sonraki" düğüme gitmesi gerekmez. Düğümler farklı yönlerde bağlanacak biçimde tasarlanabilir.

İkili bağlı listede her düğümün bir ileri ve bir geri işaretçisi vardır. Aynı fikirle ileri ve geri yerine **ileri (sağ)** ve **aşağı** işaretçileri kullanılırsa düğümler satırlar ve sütunlar hâlinde bağlanır; ortaya bir ızgara, yani matrise benzeyen bir yapı çıkar. Bunun bir adım ötesinde ileri, geri, aşağı ve yukarı giden dört işaretçili bir yapı da kurulabilir. Hoca bu durumda yapılması gereken kontrollerin sayısının iki katına çıkacağını belirtti: her yeni bağlantıda ve her ilerlemede iki yön yerine dört yön denetlenir.

Hoca ayrıca soruda çok büyük boyutların düşünülmesine gerek olmadığını, ekrana sığacak boyutta bir yapının yeterli olduğunu, önemli olanın mantığı kurmak olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** Satır ve sütun yönünde işaretçilerle bağlanan bu tür düğüm yapıları, özellikle çoğu elemanı sıfır olan seyrek (sparse) matrisleri saklamak için kullanılan "ortogonal bağlı liste" yapısına benzer. Derste yapı seyrek matris olarak değil, ihtiyaç oldukça büyüyen tam bir ızgara olarak ele alındı.

## 3. Problem: bağlı düğümlerle büyüyen matris

Sorunun tam metni kayıtta okunmuyor ve ekranda gösterilmiyor. Konuşmalardan anlaşılan tanım şöyledir:

- Kullanıcı bir koordinat çifti $(x, y)$ ve bu konuma yazılacak bir $z$ değeri girer.
- Okuma, $-1$ girilince sona erer.
- Değerler bir dizi ya da sabit boyutlu bir matris içinde değil, her düğümünde bir değer, bir sağ (`right`) ve bir aşağı (`down`) işaretçisi bulunan bağlı düğümlerde tutulur.
- Girilen koordinat yapının o anki boyutunu aşıyorsa yapı o koordinata kadar büyütülür.

<!-- BELİRSİZ: Problem tanımı hocanın ve öğrencilerin sözlü anlatımından kurulmuştur; koordinatların hangisinin satır hangisinin sütun olduğu, sonuçta ekrana ne yazdırılacağı kayıtta net değildir. -->

Hoca, incelediği bazı çözümlerde bağlı liste düğümü hiç bulunmadığını; bunun yerine düz dizi ya da örneğin $50 \times 50$ boyutlu bir matris tanımlanıp değerin ilgili gözüne yazıldığını belirtti. Bu çözümler sorunun amacını karşılamaz: istenen, dizi değil, bağlantıları elle kurulan dinamik bir düğüm yapısıdır.

## 4. Bir öğrenci kodu üzerinden hata ayıklama

### 4.1 Öğrencinin yaklaşımı

Bir öğrenci soruyu sonradan kendi başına çözmeye çalıştığını, iki iç içe `for` döngüsüyle önce satır olarak aşağı inip sonra satırdaki sütunları birbirine bağlamayı denediğini anlattı. Girilen koordinat mevcut maksimumdan küçükse (örneğin yapı $3 \times 3$ iken (2, 2) girilirse) doğrudan o konuma gidip değeri yazıyor, büyükse yeni düğümler oluşturuyordu. Ancak program sonsuz döngüye giriyordu.

Hoca önce şunu söyledi: iki yoldan da gidilebilir. İster önce sağa doğru, birinci satırda gidilebildiği kadar gidilir, sonra aşağı inilir; ister tersi yapılır. Ama her iki durumda da iki yön birlikte denetlenmek zorundadır; nereye kadar bağlantı kurulduğunu izlemek için iki ayrı sayaç tutulmalıdır.

**Soru:** İki sayaç tutmama rağmen `for` döngüsü içinde sonsuz döngüye giriyor. Neden olabilir?

**Cevap:** Bir şey yanlış yapılıyor demektir. İki olası neden var: ya döngü indisleri (`i`, `j`) güncellenmiyor ya da indisler güncelleniyor ama işaretçi `NULL`a yönlendiriliyor.

### 4.2 Kodun incelenmesi

Öğrenci kodunu sohbetten paylaştı, hoca ekranda büyütüp birlikte incelediler. <!-- BELİRSİZ: Kod ekranda paylaşıldı, ancak eldeki karelerde görünmüyor; aşağıdaki ayrıntılar yalnız konuşmadan alınmıştır. -->

Kodda kullanılan değişkenler şunlardı:

- `x`, `y`: koordinatlar; `z`: o konuma yazılacak değer.
- `DP` (down pointer): `head`'den başlayıp aşağı doğru inen işaretçi.
- `RP` (right pointer): `DP`'nin bulunduğu satırdan başlayıp sağa ilerleyen işaretçi; sağ taraf boş olduğu sürece ilerler, boşsa düğüm oluşturur.
- `temp`: bir üst satırda kalan düğümü tutar; üst satır ile alt satır arasındaki `down` bağlarını kurmak için kullanılır.
- `res`: değerin yazılacağı, en sağ-aşağıdaki düğümü tutan işaretçi; sonunda `res->val = z` yapılır.
- `e`: yeni yaratılan düğüm.

**Düğüm tanımı.** Hoca önce düğümün `struct` tanımını görmek istedi, çünkü koda bakınca "aşağı düğümü" ve "sağ düğümü" diye iki ayrı düğüm tanımlanmış gibi görünüyordu. Hocaya göre hata büyük olasılıkla buradan başlıyordu: her düğümün kendisinde hem `down` hem `right` işaretçisi bulunmalıdır. Tanıma bakınca yapının doğru olduğu, yani tek bir düğüm türünde iki işaretçinin bulunduğu görüldü.

> **Hocanın vurgusu:** Her düğümün hem aşağı hem sağ işaretçisi olmalıdır; iki ayrı düğüm türü tanımlamak yanlış bir başlangıçtır.

**`NULL` denetimi.** Öğrenci `temp`'i `head`'e eşitleyip ilk satırda bir şey yapmadığını, ikinci satıra geçince `temp`'in sağına ilerleyip onun `down` işaretçisini yeni oluşturduğu düğüme bağladığını anlattı. Hoca burada mantık hatası gördü: `temp` her adımda `right` yönünde ilerletiliyor ve bir noktada mutlaka `NULL`a ulaşacak. Bunun denetlenmesi gerekir; aksi hâlde `NULL` bir işaretçinin alanına erişilmeye çalışılır.

> **Hocanın vurgusu:** `temp = temp->right` ile sağa ilerlerken `NULL`a gidilip gidilmediği her seferinde kontrol edilmelidir.

**Gereksiz ikinci düğüm.** Öğrenci önce `RP`'nin sağına yeni yarattığı düğümü ekliyor, sonra `res = RP` diyor, ardından yeniden `e = createNode()` çağırıp `DP->down = e` ile alt satıra bir düğüm daha bağlıyordu. Hoca, sağa yeni düğüm eklendikten sonra tekrar düğüm yaratılmasının akışı karıştırdığını söyledi. Öğrenci de anlatırken kendi kodundaki bazı yerlerin yanlış olduğunu fark ettiğini belirtti.

## 5. Çözüm fikri: maksimumları tutup eksik düğümleri yaratmak

Hoca, bu soruyu çözmenin anahtarının sağa doğru ve aşağı doğru gidilebilecek maksimumları bilmek olduğunu söyledi. Bunlar biliniyorsa gerisi kolaydır.

### 5.1 Hocanın adım adım örneği

Başlangıçta yalnız `head` düğümü vardır; satır ve sütun maksimumları $0$'dır.

1. İlk girişte 0. satırın 2. sütununa 5 yazılmak isteniyor. $2$, elde tutulan sütun maksimumundan ($0$) büyüktür. Bu yüzden sağa doğru, `NULL`a ulaşana kadar iki kez düğüm yaratılır. Sonda `NULL`ı gösteren (yani son) düğüme 5 yazılır. Sütun maksimumu artık $2$ olur.
2. İkinci girişte (2, 2) konumuna bir değer (hocanın örneğinde 10) yazılmak isteniyor. Sütun olarak 2'ye kadar gidilebilir, ama satır maksimumu $0$ olduğu için aşağı inilemez. Bu yüzden mevcut satırdaki bütün düğümlerin `NULL` olan `down` işaretçilerine yeni düğümler bağlanır. Bu işlem bir kez daha yapılır, çünkü 2. satıra ulaşmak gerekir.
3. Artık hedef konuma `right` ve `down` bağlarıyla ilerlenip erişilebilir ve değer yazılır.

<!-- BELİRSİZ: Örnekteki koordinatların sırası altyazıda karışık ("ikiye iki" ve "sıfıra iki" birlikte geçiyor); akışa göre ilk değer (0, 2) konumuna yazılıyor gibi görünüyor. -->

Hoca bunu şöyle özetledi: matrisin o ana kadarki en büyük satır ve sütun sayısı tutulduğunda iş, yalnız oraya kadar olan düğümleri yaratıp bağlarını kurmaya kalır; bunun dışında hiçbir şey yoktur. Bu yönüyle yapının ikili bağlı listeden çok da farklı olmadığını vurguladı.

> **Hocanın vurgusu:** Maksimum satır ve sütun sayısını tutarsanız, iş o noktaya kadar eksik düğümleri yaratıp bağlamaktan ibarettir; ikili bağlı listeyle arasında büyük bir fark yoktur.

### 5.2 Büyütme işlemlerinin ayrıntısı

Hocanın anlattığı fikir iki temel işleme ayrılabilir (ara adım eklendi):

- **Sütun ekleme:** Her satırın son düğümüne kadar `right` ile gidilir, sona yeni bir düğüm eklenir. Yeni eklenen düğümler, üstteki satırda eklenen yeni düğümün `down` işaretçisine bağlanır; böylece yeni sütun yukarıdan aşağı da zincirlenir.
- **Satır ekleme:** Son satıra `down` ile inilir. Bu satırdaki her düğümün `down` işaretçisine yeni bir düğüm bağlanır ve yeni satırdaki düğümler kendi aralarında `right` ile soldan sağa bağlanır.

Bir koordinata değer yazmak için önce gerekirse sütunlar, sonra satırlar eklenir; ardından `head`'den `down` ile $x$ kez, `right` ile $y$ kez ilerlenir.

## 6. Örnek Sorular

### Soru 1: Sağ ve aşağı işaretçili bağlı yapıyla matris (derste sözlü, 00:02:24 ve 00:25:56)

Bir önceki uygulamada sorulan problem: Kullanıcıdan $(x, y)$ koordinatı ve $z$ değeri okunur; $-1$ girilince okuma biter. Değerler, her düğümünde değer, sağ ve aşağı işaretçisi bulunan bağlı düğümlerden oluşan bir yapıda tutulur. Girilen koordinat yapının boyutunu aşarsa yapı o koordinata kadar büyütülür.

<!-- BELİRSİZ: Sorunun tam metni kayıtta yok; tanım sözlü anlatımdan kurulmuştur. Çıktı biçimi ve koordinat sırası varsayılmıştır ($x$ satır, $y$ sütun). -->

Derste yalnız çözüm fikri anlatıldı (bkz. Bölüm 5); tam kod verilmedi.

> **Çözüm (derste verilmedi):** Aşağıdaki C kodu hocanın anlattığı "maksimumları tut, eksik düğümleri yarat ve bağla" fikrine göre ajan tarafından yazılmıştır. `gcc -Wall -Wextra` ile uyarısız derlendi; `0 2 5`, `2 2 10`, `1 0 7`, `-1` girdisiyle çalıştırıldığında beklenen $3 \times 3$ matrisi yazdırdı ve sütunlar `down` bağlarıyla da doğru gezildi.

```c
#include <stdio.h>
#include <stdlib.h>

typedef struct Node {
    int val;
    struct Node *right;
    struct Node *down;
} Node;

Node *createNode(void) {
    Node *n = malloc(sizeof(Node));
    if (n == NULL) exit(1);
    n->val = 0;
    n->right = NULL;
    n->down = NULL;
    return n;
}

/* Her satırın sonuna bir düğüm ekler, yeni düğümleri yukarıdan aşağı bağlar. */
void addColumn(Node *head) {
    Node *row = head, *prevNew = NULL;
    while (row != NULL) {
        Node *p = row;
        while (p->right != NULL) p = p->right;
        p->right = createNode();
        if (prevNew != NULL) prevNew->down = p->right;
        prevNew = p->right;
        row = row->down;
    }
}

/* Son satırın altına yeni bir satır ekler, yeni satırı soldan sağa bağlar. */
void addRow(Node *head) {
    Node *last = head, *p, *prevNew = NULL;
    while (last->down != NULL) last = last->down;
    for (p = last; p != NULL; p = p->right) {
        p->down = createNode();
        if (prevNew != NULL) prevNew->right = p->down;
        prevNew = p->down;
    }
}

void setValue(Node *head, int *maxRow, int *maxCol, int x, int y, int z) {
    int i;
    Node *p = head;
    while (*maxCol < y) { addColumn(head); (*maxCol)++; }
    while (*maxRow < x) { addRow(head); (*maxRow)++; }
    for (i = 0; i < x; i++) p = p->down;
    for (i = 0; i < y; i++) p = p->right;
    p->val = z;
}

void printMatrix(Node *head) {
    Node *row, *p;
    for (row = head; row != NULL; row = row->down) {
        for (p = row; p != NULL; p = p->right) printf("%4d", p->val);
        printf("\n");
    }
}

void freeMatrix(Node *head) {
    Node *row = head;
    while (row != NULL) {
        Node *nextRow = row->down, *p = row;
        while (p != NULL) { Node *t = p->right; free(p); p = t; }
        row = nextRow;
    }
}

int main(void) {
    Node *head = createNode();
    int maxRow = 0, maxCol = 0, x, y, z;
    while (scanf("%d", &x) == 1 && x != -1) {
        if (scanf("%d %d", &y, &z) != 2 || x < 0 || y < 0) break;
        setValue(head, &maxRow, &maxCol, x, y, z);
    }
    printMatrix(head);
    freeMatrix(head);
    return 0;
}
```

Örnek çalıştırma (hocanın örneğindeki iki giriş ve bir ek giriş):

```text
Girdi:  0 2 5   2 2 10   1 0 7   -1
Çıktı:
   0   0   5
   7   0   0
   0   0  10
```

Kodda hocanın vurguladığı iki nokta karşılanır: tek bir düğüm türü hem `right` hem `down` işaretçisi taşır, ve sağa ya da aşağı ilerleyen her döngü `NULL` denetimiyle durur.

## Dersin Toparlaması

Bu uygulama oturumunda bağlı listelerin yalnız tek yönlü bir zincir olmadığı, ileri-geri yerine sağ-aşağı işaretçileriyle iki boyutlu bir ızgara kurulabileceği gösterildi. Bir önceki uygulamadaki soru üzerinden, düğüm tanımında her düğümün iki işaretçisi bulunması gerektiği, sağa ya da aşağı ilerlerken her seferinde `NULL` denetiminin şart olduğu ve gereksiz düğüm yaratmanın akışı bozduğu bir öğrenci kodu üzerinde görüldü. Çözümün özü, o ana kadarki en büyük satır ve sütun indisini tutmak ve yeni bir koordinat geldiğinde yalnız eksik düğümleri yaratıp bağlamaktır; bu açıdan yapı ikili bağlı listenin doğal bir genellemesidir.

Hoca, bağlı listelerin hemen ardından gelecek teorik derste yığıt (stack) ve kuyruk (queue) veri yapılarının, bunların gerçekleştirimlerinin, farklarının ve kullanım alanlarının işleneceğini, ikili ağaçlar ve ikili arama ağaçlarının da sonraki aşamada ele alınacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
