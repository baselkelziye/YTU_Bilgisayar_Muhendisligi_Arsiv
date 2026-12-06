# Ders 3 Genişletilmiş Notu: Ayrık Zincirleme, Universal Hashing ve Yük Faktörü Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ayrık Zincirleme (Separate Chaining)
- 2. Ayrık Zincirlemenin C ile Uygulanması
- 3. Universal Hashing
- 4. Yük Faktörü ve Yöntem Seçimi
- 5. Ortalama Deneme Sayısının Analizi
- 6. Hashing'in Uygulama Alanları
- 7. Dengeli Arama Ağacıyla Karşılaştırma
- 8. Genişletilebilir Hashing (Extendible Hashing)
- Örnek Sorular
- Dersin Toparlaması

## 1. Ayrık Zincirleme (Separate Chaining)

Ders, hashing konusunun kalan kısmıyla devam etti. Önceki derste açık adresleme (open addressing) yöntemleri tamamlanmış, ayrık zincirlemeye (separate chaining) geçilecekti. Bu derste ayrık zincirlemenin bağlı listelerle nasıl kurulduğu anlatıldı. Hoca anlatımı bir çizim tabletinde, yazarak yürüttü.

### 1.1 Çakışmanın zincirle çözülmesi

Elimizde belirli büyüklükte bir tablo vardır. Farklı anahtarlar aynı göze düştüğünde çakışma (collision) olur. Ayrık zincirlemede çakışan eleman tabloda başka bir göz aramaz; o gözdeki bağlı listeye bağlanır. Elemanlar geldikçe zincir uzar.

Ekrandaki örnekte tablonun gözleri 0'dan 5'e kadardır, yani tablo boyutu 6'dır ve hash fonksiyonu $h(key) = key \bmod 6$'dır (ekrandan, 00:10:00 ve 00:15:00):

| Anahtar | Hesap | Göz |
|---|---|---|
| 13 | $13 \bmod 6$ | 1 |
| 1 | $1 \bmod 6$ | 1 |
| 19 | $19 \bmod 6$ | 1 |
| 25 | $25 \bmod 6$ | 1 |

Dört anahtarın hepsi 1 numaralı göze düşer. 13 yerleştikten sonra gelen 1 için çakışma olur ve 1 zincire bağlanır. 19 da aynı göze düşer ve zincir uzar.

**Soru:** Tablo 7 gözlü gibi görünüyor; $\bmod 7$ alınması gerekmez mi? **Cevap:** Hoca çizimde fazladan bir satır açtığını söyleyip düzeltti. Tablo 6 gözlüdür (0-5), bu yüzden $\bmod 6$ doğrudur.

### 1.2 Zincirin başına mı sonuna mı eklenmeli?

Hoca, zincire eleman eklenirken elemanın sona mı başa mı eklenmesi gerektiğini sordu. Bir öğrenci başa eklemenin daha hızlı olacağını söyledi; hoca bunu onayladı. Sona eklemek için her seferinde zincirin tamamını dolaşmak gerekir. Başa eklemek ise zincirin uzunluğundan bağımsız, sabit zamanda biter.

Çizimde 13 gözün içinde durur ve sonra gelen her eleman 13'ün hemen arkasına alınır. Önce 1 gelir ve zincir 13 → 1 olur. Sonra 19 gelir ve 13 ile 1 arasına girer: 13 → 19 → 1. Ardından 25 gelir ve 13 ile 19 arasına alınır (ekrandan, 00:15:00).

> **Ders sonrası not:** Çizimde yeni elemanlar gözdeki 13'ün arkasına giriyor. Bir sonraki bölümde yazılan kodda ise yeni düğüm doğrudan `head` yapılıyor; bu kodla 25, 13'ün de önüne geçer ve zincir 25 → 19 → 1 → 13 olur (kod derlenip denendi). İki gösterimde de ekleme sabit zamanlıdır; fark, gözün ilk elemanı tutup tutmamasıdır.

Ayrık zincirlemenin üç temel işlemi vardır: ekleme (insert), silme (delete) ve arama (search).

## 2. Ayrık Zincirlemenin C ile Uygulanması

Hoca yapıyı göstermek için kısa C kod parçaları yazdı. Kodlar ekrandan aktarılmıştır.

### 2.1 Yapılar ve tablonun açılması

İki yapıya ihtiyaç vardır. `node` yapısı zincirdeki bir düğümdür: saklanan anahtar, saklanan veri (örnekte bir isim) ve bir sonraki düğümü gösteren işaretçi. `hash` yapısı tablonun bir gözüdür: zincirin başını gösteren `head` ve zincirdeki eleman sayısı `count` (ekrandan, 00:15:00).

```c
struct node {
    int key;
    char name[100];
    struct node *next;
};

struct hash {
    struct node *head;
    int count;
};

struct hash *hashTable = NULL;
```

`main` içinde tablo için $M$ gözlük yer açılır. Hoca bütün gözlerin sıfırla başlaması için `calloc` kullandı. Ardından yerin açılıp açılmadığı kontrol edilir; açılmadıysa devam etmenin anlamı olmadığı için program kapatılır (ekrandan, 00:15:00):

```c
int main() {
    int key; char name[100];
    hashTable = (struct hash *) calloc(M, sizeof(struct hash));
    if (hashTable == NULL) {
        printf("Yer acilmadi"); exit(0);
    }
    /* ... insertToHash(key, name, M) çağrıları ... */
}
```

Hoca, $M$'nin fonksiyonlara parametre olarak aktarılabileceğini ya da global olarak tanımlanabileceğini söyledi. Ekleme fonksiyonuna anahtar ve değer, arama ve silme fonksiyonlarına yalnız anahtar gönderilir.

### 2.2 Ekleme: `insertToHash`

Ekleme fonksiyonu indisi basit bir modüler aritmetikle, $key \bmod M$ ile hesaplar. Sonra yeni düğümü oluşturur (ekrandan, 00:20:00):

```c
void insertToHash(int key, char name[], int M) {
    int hashIndex;
    hashIndex = key % M;
    struct node *newNode = createNode(key, name);
    if (!hashTable[hashIndex].head) {
        hashTable[hashIndex].head = newNode;
        hashTable[hashIndex].count = 1;
        return;
    }
    newNode->next = (hashTable[hashIndex].head);
    hashTable[hashIndex].head = newNode;
    hashTable[hashIndex].count++;
}
```

<!-- BELİRSİZ: son iki satır karede yarım kalmıştır ("hashTa..."); "head = newNode" satırı hocanın sözlü anlatımından (00:22:42), "count++" satırı ara adım olarak eklendi. -->

Hoca, düğüm başarıyla oluşturulduktan sonra tabloda ilk yapılması gerekenin ne olduğunu sordu. Bir öğrenci `head`'in kontrol edilmesi gerektiğini söyledi. `head` NULL ise göz boştur: yeni düğüm doğrudan `head` olur, `count` 1 yapılır ve fonksiyon döner, çünkü eleman yerleşmiştir. `head` boş değilse `if` bloğuna girilmez. Bu durumda eski `head` yeni düğümün `next`'ine atanır ve yeni düğüm `head`'e konur. Böylece yeni düğüm zincirin başına yerleşir, `next`'i de eski ilk elemanı gösterir.

**Soru:** `hashTable[hashIndex].head`'e erişmeden önce `hashTable[hashIndex]`'in kendisinin NULL olup olmadığına bakılmalı değil mi? Yoksa NULL üzerinden erişim hata verir. **Cevap:** Tablo, `calloc` ile açılmış bir `struct hash` dizisidir; gözün kendisi bir işaretçi değil, yapıdır. NULL olabilecek olan yalnız gözdeki `head` işaretçisidir. Bu uygulama ayrık zincirleme için yazıldığından ilk bakılan eleman zaten `head`'dir. Öğrenci açıklamayı kabul etti.

### 2.3 Düğüm oluşturma: `createNode`

`createNode` fonksiyonu `malloc` ile bir düğüm açar, anahtarı ve ismi atar, `next`'i başlangıçta NULL yapar ve düğümü döndürür (ekrandan, 00:25:00 ve 00:30:00). Hoca, burada isim saklandığını, ama saklanan bilginin örneğin yaş gibi başka bir alan da olabileceğini söyledi; ekranda bu satır yorum olarak duruyor.

```c
struct node *createNode(int key, char *name) {
    struct node *newNode;
    newNode = (struct node *) malloc(sizeof(struct node));
    newNode->key = key;
    // newNode->age = age;
    strcpy(newNode->name, name);
    newNode->next = NULL;
    return newNode;
}
```

### 2.4 Arama: `searchInHash`

Ekranda `void searchInHash(int key)` başlığı açıldı, ama gövdesi yazılmadı; arama sözlü olarak tartışıldı (ekrandan, 00:30:00).

Hoca aramanın nasıl yapılacağını sordu. Bir öğrenci `next` NULL olana kadar `next`'leri takip etmeyi önerdi. Hoca buna ikinci bir ölçüt ekledi: aranan elemanın bulunup bulunmadığı. Yani her düğümde iki soru sorulur: "bu aranan eleman mı?" ve "zincirin sonuna gelindi mi?"

Hoca hangi sorunun önce sorulması gerektiğini sordu. Öğrenciler önce eleman eşitliğinin sorulması gerektiğini söyledi. Döngüden çıkıldıktan sonra yapılması gereken şey, neden çıkıldığını sormaktır. Burada da önce "eleman bulundu mu?" diye sorulmalıdır. Hoca bunun nedenini bir soruyla açtı: Aranan eleman zincirin son düğümündeyse, o düğümün `next`'i de NULL'dır. Çıkıştan sonra yalnız "`next` NULL mı?" diye sorulursa, eleman bulunduğu halde "bulunamadı" sonucuna varılabilir. Sohbetten de aynı cevap geldi: `next` NULL olup eleman da bulunmuş olabilir.

### 2.5 Silme: `deleteFromHash`

Silme de sözlü konuşuldu. Bir öğrenci, silinecek düğümden önceki düğümün adresinin tutulması ve silinen düğümden sonrakinin bu önceki düğümün `next`'ine bağlanması gerektiğini söyledi.

Hoca silmeye başlarken ilk bakılması gereken elemanın `head` olduğunu belirtti. `head` NULL ise silinecek bir şey yoktur. Değilse `head`'in değeri aranan elemanla karşılaştırılır. Eşitse ve `head` siliniyorsa, `head`'den sonra eleman olup olmadığına göre `head` güncellenmelidir. Eşit değilse `next`'ler takip edilerek ilerlenir.

Ortadaki bir eleman bulunduğunda, örneğin 19 silinecekse, silinen düğümün `next`'i alınıp önceki düğümün `next`'ine konur. Böylece önceki düğüm doğrudan 19'dan sonraki düğümü gösterir ve 19 zincirden kopar. Hoca bunların bağlı listelerde anlatılan işlemlerle aynı olduğunu, ayrık zincirlemede ekleme ve çıkarmanın birebir bu yaklaşımla yapıldığını vurguladı.

Aşağıdaki arama ve silme kodu derste yazılmadı. Derste konuşulan adımlara göre ajan tarafından yazıldı; hocanın yapılarıyla birlikte `gcc -Wall` ile derlendi ve 13, 1, 19, 25 örneğiyle çalıştırıldı (19 ve 25 silindikten sonra zincir 1 → 13 kaldı).

```c
void searchInHash(int key, int M) {
    int hashIndex = key % M;
    struct node *p = hashTable[hashIndex].head;
    while (p != NULL && p->key != key)   /* önce eşitlik, sonra son */
        p = p->next;
    if (p != NULL)                       /* çıkış nedeni: bulundu */
        printf("%d bulundu: %s\n", key, p->name);
    else                                 /* çıkış nedeni: zincir bitti */
        printf("%d yok\n", key);
}

void deleteFromHash(int key, int M) {
    int hashIndex = key % M;
    struct node *p = hashTable[hashIndex].head, *prev = NULL;
    while (p != NULL && p->key != key) {
        prev = p;                        /* önceki düğüm tutulur */
        p = p->next;
    }
    if (p == NULL)
        return;                          /* eleman yok */
    if (prev == NULL)
        hashTable[hashIndex].head = p->next;   /* silinen head */
    else
        prev->next = p->next;
    hashTable[hashIndex].count--;
    free(p);
}
```

## 3. Universal Hashing

Hoca, şimdiye kadar görülen yaklaşımları hatırlattı: çift hashleme (double hashing), doğrusal deneme (linear probing), karesel deneme (quadratic probing) ve ayrık zincirleme. Bunlara ek olarak önemli bir yaklaşım daha vardır: universal hashing.

### 3.1 Fikir

Bu yaklaşımda birden fazla hash fonksiyonundan oluşan bir küme vardır: $h_1(), h_2(), h_3(), \dots, h_k()$. Kümeden rastgele bir hash fonksiyonu seçilir (ekrandan, 00:35:00). Temel amaç çakışma sorununu en aza indirmektir. Bunun için kümedeki fonksiyonların birbirinin "ayağına basmayacak" şekilde seçilmesi gerekir. $h_1$, $h_2$, $h_3$ aynı kalıbı izleyen benzer fonksiyonlar olursa universal hashing'in bir anlamı kalmaz; önemli olan fonksiyonların birbirinden farklı olmasıdır.

### 3.2 Fonksiyon ailesi ve örnek

Fonksiyonlar katsayılar rastgele seçilerek üretilir (ekrandan, 00:40:00):

$$h_{a,b}(key) = \big[(a \cdot k + b) \bmod p\big] \bmod m$$

Burada $a$, $b$ ve $p$ rastgele seçilir. Tablo boyutu $m$ rastgele değildir.

Ekrandaki örnek: $p = 17$, $m = 6$, $a = 3$, $b = 4$ için $h(8)$:

- $3 \cdot 8 + 4 = 28$
- $28 \bmod 17 = 11$ (ara adım eklendi)
- $11 \bmod 6 = 5$

Sonuç $h(8) = 5$'tir (python ile doğrulandı).

Amaç, $x \neq y$ olan anahtarlar için $h(x) = h(y)$ olma olasılığının $1/m$'den küçük ya da eşit olmasıdır. Fonksiyon havuzu buna göre oluşturulur. Her yeni eleman geldiğinde havuzdan farklı bir fonksiyon seçilerek çakışma olasılığı en aza indirilir.

> **Ek bilgi (derste anlatılmadı):** Standart tanımda fonksiyon, bir anahtar kümesi için bir kez rastgele seçilir ve o tablo boyunca aynı fonksiyon kullanılır; aksi halde arama sırasında elemanın hangi fonksiyonla yerleştirildiği bilinemez. $p$ genellikle anahtar uzayından büyük bir asal sayı, $a \in \{1, \dots, p-1\}$ ve $b \in \{0, \dots, p-1\}$ olarak seçilir. Bu aile için farklı iki anahtarın çakışma olasılığı en fazla $1/m$ olur (Carter-Wegman).

## 4. Yük Faktörü ve Yöntem Seçimi

### 4.1 Tanım

Yük faktörü (load factor) $\alpha$ ile gösterilir (ekrandan, 00:40:00):

$$\alpha = \frac{N}{M}$$

Burada $N$ eleman sayısı (number of elements), $M$ tablo boyutudur (table size).

### 4.2 Açık adresleme mi, ayrık zincirleme mi?

Hoca, $\alpha$ özelinde hangi şartlarda açık adresleme, hangi şartlarda ayrık zincirleme kullanılması gerektiğini sordu. Bir öğrenci eleman sayısı bilinmediğinde ayrık zincirleme yapılabileceğini söyledi; hoca bu durumu bir sonraki adıma bıraktı ve eleman sayısının ve tablo boyutunun bilindiği durumu sordu. Başka bir öğrenci, önceki derste $M$'yi $N$'nin iki katına en yakın asal sayı seçince yük faktörünün 0,5 olacağının söylendiğini hatırlattı. Hoca $\alpha = 0{,}5$'in ideal ve istenen şart olduğunu doğruladı; daha yukarı çıkıldıkça ortalama deneme sayısı yükselir. Ama belirleyici olan $N$ ile $M$ arasındaki ilişkidir:

- $N > M$, yani $\alpha > 1$ ise ayrık zincirleme kullanılmalıdır. Tabloda boyutundan fazla eleman vardır. Doğrusal ya da karesel deneme yapılsa da yer bulunamaz; hash fonksiyonu ne kadar iyi olursa olsun yerleşemeyen elemanlar kalır.
- $N < M$ ise açık adresleme şansı vardır. $\alpha$ 0,5'e yakınsa açık adresleme hiç şüphesiz tercih edilebilir. $\alpha$ 0,5 ile 1 arasında olsa bile açık adresleme genel hatlarıyla ayrık zincirlemeye göre iyi sonuç verir.

> **Hocanın vurgusu:** Yük faktörü 1'in üzerindeyse bütün elemanları yerleştirebilmek için mutlaka ayrık zincirleme kullanılmalıdır.

## 5. Ortalama Deneme Sayısının Analizi

### 5.1 Yük faktörüne göre deneme sayısı

Hoca, farklı $\alpha$ değerleri için bir elemana ulaşmak üzere ortalama kaç deneme (probe) gerektiğini tablo olarak verdi (ekrandan, 00:45:00):

| $\alpha$ | Ortalama deneme sayısı |
|---|---|
| 0,1 | 1,11 |
| 0,2 | 1,28 |
| 0,3 | 1,52 |
| 0,4 | 1,89 |
| 0,5 | 2,5 |
| 0,6 | 3,62 |
| 0,7 | (ekrana yazılmadı) |
| 0,8 | 13,00 |
| 0,9 | 50,5 |

Tablonun başlığı "Open Addressing"tir. 0,1 ile 0,5 arasında sorgu sayısı kabul edilebilir düzeydedir. 0,5'ten sonra daha dramatik bir yükseliş başlar; 0,7 civarında kırılma olur, 0,8'de 13'e, 0,9'da 50,5'e çıkılır. Hoca, açık adreslemede elemanın olmadığını anlamak için $n$'den bağımsız olarak çok daha fazla kez sormak gerekebileceğini daha önce konuştuklarını hatırlattı.

> **Hocanın vurgusu:** Kritik durum 0,7-0,8 doluluk ile başlar. Tablo bu kadar doldurulmamalıdır. Bunun yolu yeniden hashleme (rehash) yapmak, yani yeni bir $M$ belirleyip tablo boyutunu büyütmektir.

> **Ders sonrası not:** Tablodaki değerler, aşağıda verilen doğrusal denemenin başarısız arama formülü $U \approx \frac{1}{2}\left(1 + \frac{1}{(1-\alpha)^2}\right)$ ile birebir aynıdır (python ile kontrol edildi). 0,6 değeri el yazısında 8,62'ye benziyor, ama formül 3,625 verir; doğrusu 3,62'dir. 0,7 için formül büyük olasılıkla 6,06 verir. Hoca aradan sonra "0,9'a geldiğimizde 7 defa bakmamız gerektiğini söylemiştik" dedi; tablodaki ve formüldeki değer 50,5'tir.

### 5.2 Başarısız arama için olasılık modeli

Aradan sonra hoca bu değerlerin nasıl hesaplandığını analiz etti. Başarısız bir aramada (unsuccessful search) bakılan ilk gözün dolu (occupied) olma olasılığı $\alpha$, boş (empty) olma olasılığı $1 - \alpha$ alınır.

- Arama ilk denemede biterse, ilk göz boştur: olasılık $1 - \alpha$.
- İkinci denemede biterse, ilk göz dolu, ikincisi boştur: olasılık $\alpha (1 - \alpha)$.
- Genel olarak $k$. denemede biterse, ilk $k-1$ göz dolu, $k$. göz boştur: olasılık $\alpha^{k-1}(1 - \alpha)$.

Ortalama adım sayısı (average number of steps) bu olasılıklarla ağırlıklı toplam olarak yazılır:

$$\sum_{k} k \cdot \alpha^{k-1}(1 - \alpha)$$

<!-- BELİRSİZ: türetmenin yazıldığı sayfa karelerde görünmüyor; toplamın sınırları ve sonucu altyazıdan net anlaşılmıyor (00:57:00-00:59:00). -->

> **Ek bilgi (derste anlatılmadı):** Toplam sonsuza kadar alınırsa $\sum_{k \ge 1} k \alpha^{k-1}(1-\alpha) = \frac{1}{1-\alpha}$ bulunur. Bu, her denemenin bağımsız rastgele bir göze baktığı varsayımında (uniform hashing) başarısız aramanın beklenen deneme sayısıdır. Doğrusal denemede dolu gözler kümelendiği için değer daha yüksektir ve aşağıdaki $\frac{1}{(1-\alpha)^2}$ terimli formül ortaya çıkar (Knuth).

### 5.3 Açık adreslemede başarılı ve başarısız arama

Yapılan analizlerin sonucunda açık adresleme (doğrusal deneme) için şu formüller elde edilir (ekrandan, 01:00:00):

$$S \approx \frac{1}{2}\left(1 + \frac{1}{1-\alpha}\right) \qquad U \approx \frac{1}{2}\left(1 + \frac{1}{(1-\alpha)^2}\right)$$

Burada $S$ başarılı arama (successful search), $U$ başarısız arama için ortalama deneme sayısıdır. Hoca üç doluluk oranı için değerleri verdi (ekrandan, 01:05:00):

| $\alpha$ | $S$ | $U$ |
|---|---|---|
| %50 | 1,5 | 2,5 |
| %75 | 2,5 | 8,5 |
| %90 | 5,5 | 50,5 |

Örneğin %50 için: $S = \frac{1}{2}(1 + \frac{1}{0{,}5}) = \frac{1}{2}(1 + 2) = 1{,}5$ ve $U = \frac{1}{2}(1 + \frac{1}{0{,}25}) = \frac{1}{2}(1 + 4) = 2{,}5$. %90 için: $S = \frac{1}{2}(1 + 10) = 5{,}5$ ve $U = \frac{1}{2}(1 + 100) = 50{,}5$ (ara adımlar eklendi; python ile doğrulandı).

Bu tablo, açık adreslemede yaklaşık ortalama ne kadar deneme gerektiğini gösterir. Kötü senaryo, elemanın olmadığı bir aramanın yapıldığı başarısız arama senaryosudur.

### 5.4 Doğrusal ve karesel denemenin karşılaştırılması

Hoca başarılı arama için bir grafik çizdi: yatay eksende $\alpha$ (0,2; 0,4; 0,6; 0,8; 1), dikey eksende ortalama deneme sayısı (1; 1,5; 2). İki eğri de 1'den başlar. Doğrusal deneme (linear probing) eğrisi, karesel deneme (quadratic probing) eğrisinden daha hızlı yükselir; $\alpha = 0{,}8$ civarında aradaki fark belirgindir (ekrandan, 01:05:00). Doğrusal denemede çakışmanın çözümü daha zordur. Karesel deneme ise dağılımın daha homojen olmasını sağlar ve bu sayede daha performanslı görünür.

### 5.5 Ayrık zincirlemede ortalama deneme sayısı

Ayrık zincirleme için formüller şöyledir (ekrandan, 01:05:00):

$$S \approx 1 + \frac{\alpha}{2} \qquad U \approx \alpha$$

$\alpha$'nın büyük bir değer olduğu, örneğin 2, 5 ya da 6 olduğu düşünülürse, ortalama senaryoda ilgili elemana birkaç adımda (beşinci, altıncı, yedinci adım civarında) ulaşılması beklenir.

> **Ek bilgi (derste anlatılmadı):** Ayrık zincirlemede bir zincirin ortalama uzunluğu $N/M = \alpha$'dır. Başarısız arama ilgili zincirin tamamını dolaşır, bu yüzden yaklaşık $\alpha$ düğüme bakar. Başarılı aramada aranan eleman ortalamada zincirin ortasındadır; bu da yaklaşık $1 + \alpha/2$ karşılaştırma eder.

### 5.6 Küçük $\alpha$ için neden ayrık zincirleme seçilmez?

Hoca, $N < M$ iken, örneğin $\alpha = 0{,}5$ ya da 0,6 iken ayrık zincirlemenin neden tercih edilmediğini sordu.

**Soru:** Erişim süresini uzattığı için mi? Listede gezinmek zorunda kalınıyor, diğer türlü doğrudan ulaşma imkânı daha yüksek. **Cevap:** Hoca bunun tam olarak doğru olmadığını söyledi, çünkü doğrusal ve karesel denemede de tekrar tekrar sormak gerekir. Asıl neden başkadır: $\alpha = 0{,}6$ iken tablonun %40'ı boştur. Ayrık zincirleme bu boş alanı kullanmaz, zincir düğümleri için başka yeni alanlar açmaya devam eder. Eleman sayısı tablo boyutundan çok daha azken boş gözler kullanılmadan başka alanlar tüketilir; o halde tablo bu kadar büyük açılmamalıdır. Buradaki temel ilke yer karmaşıklığıdır (space complexity): boşa harcanan alan.

## 6. Hashing'in Uygulama Alanları

Hoca, görülen yöntemlerin gerçek hayatta nerelerde kullanıldığını listeledi (ekrandan, 01:10:00 ve 01:15:00):

1. **Veritabanı indeksleme (database indexing):** Veritabanlarında daha hızlı sorgu atabilmek için indeksler oluşturulur. Dezavantajı, indeksin az değişen veritabanlarında ve `select` sorgularında performans vermesidir. Ekleme ve silmenin çok sık yapıldığı veritabanlarında indeksten fazla performans alınmaz; bu yüzden değişimin az olduğu veritabanlarında kullanılır.
2. **Parola saklama (password storage):** Parolalar okunamayacak ve geri döndürülemeyecek şekilde saklanır.
3. **Arama algoritmaları (search algorithms):** Ders boyunca zaten bunun üzerinden gidildi.
4. **Kriptografi (dijital imza):** Dijital imza oluşturmak için kullanılır.
5. **Blockchain (bütünlük):** Blockchain mekanizmasında veri bütünlüğünü (integrity) sağlamak için kullanılır.
6. **Görüntü işleme (image processing):** Kopya (duplicate) görüntüleri tespit etmek ya da görüntülerdeki değişikliği fark etmek için kullanılır.
7. **Dosya karşılaştırma (bütünlük):** Bir dosyanın değiştirilip değiştirilmediğini anlamak için kullanılır; MD5, SHA-1 gibi hash fonksiyonları vardır.
8. **Dolandırıcılık tespiti (fraud detection):** Kötü niyetli etkinlikleri tespit etmek ve önlemek amacıyla kullanılır.
9. **Rabin-Karp algoritması:** Metin örüntü eşleme (string pattern matching) algoritmalarından biridir. Bir A metninin bir B metninin içinde olup olmadığına bakarken işi daha verimli hale getirmek için ortaya konmuştur. En verimli yöntemlerden biri değildir, ama eldeki veriye bağlı olarak kullanılabilir. String eşleme ileride ayrıca ele alınacaktır.

## 7. Dengeli Arama Ağacıyla Karşılaştırma

Hoca, hashing'in en çok karşılaştırıldığı rakibin arama algoritması olarak dengeli arama ağacı (balanced search tree) olduğunu söyledi. Karşılaştırmada iki ana başlık vardır (ekrandan, 01:15:00):

1. **Asimptotik verim (asymptotic efficiency):** Hashing ortalama durumda $\Theta(1)$ karmaşıklıktadır. En kötü durumda ise $\Theta(n)$'e düşebilir; hoca bunun teorik olarak mümkün olduğunu, ama pratikte karşılığının pek olmadığını söyledi. Dengeli arama ağacında hem en kötü hem ortalama durumda karmaşıklık $\Theta(\log n)$'dir. Bu yüzden teoride, en kötü durum senaryosunda dengeli arama ağacının bir tık daha avantajlı olduğu söylenir.
2. **Sıra koruma (ordering preservation):** Asıl farkı yaratan budur. Hash algoritması anahtarların mevcut sıralamasını gözetmez; dengeli arama ağacı ise bu sıralamayı dikkate alır.

> **Hocanın vurgusu:** Anahtarların belirli bir sıralama içinde konumlandığı bir bilgi yığınında hashing bu sırayı garanti etmez; hash sıralamayı bozar ve anahtar sırası kaybolur. Dengeli arama ağacı bunu sağlar. Sıranın önemli olduğu işlerde dengeli arama ağacı avantajlı hale gelir.

## 8. Genişletilebilir Hashing (Extendible Hashing)

Şimdiye kadar hashing hep bellek (memory) tarafında konuşuldu. Büyük sözlüklerden söz edildiğinde veriler ikincil bellekte, yani diskte saklanır. İkincil bellek disk erişimi (disk access) demektir ve bu maliyetli bir iştir. Bir hash değeri üretildikten sonra istenen değere ulaşmak için her denemede yeniden disk erişimi yapılacaksa performans düşer.

Genişletilebilir hashing şunu önerir: değerler diskte bloklar halinde tutulur. Erişim gerektiğinde ilgili bloktaki bilgi bir bucket olarak belleğe getirilir. Böylece erişimler tek tek diske değil, bellekte yapılır ve performans kazanılır. Ekrandaki şemada sağda disk (bloklar), solda bellek vardır; bir blok bucket olarak diskten belleğe taşınır ve sonraki erişimler bellekteki bucket üzerinden yapılır (ekrandan, 01:20:00).

Hoca bunu dosya okumaya benzetti: bir dosyadan okuma yapılacağı zaman bayt bayt okumak yerine bloklar halinde okumak her zaman daha avantajlıdır. Her seferinde "bir sonraki baytı oku" demek, diskin okuma kafasının her seferinde o noktaya yeniden konumlanması demektir; bu da düşük performansa yol açar. Genişletilebilir hashing de ortalama deneme işlemlerini diskte değil bellekte yaparak bir erişimde bütün bloğu belleğe alır ve sonraki karşılaştırmaları bellek hızında gerçekleştirir.

> **Ek bilgi (derste anlatılmadı):** Genişletilebilir hashing'de bellekte bir dizin (directory) tutulur; anahtarın hash değerinin ilk birkaç biti dizinde hangi bucket'a gidileceğini belirler. Bir bucket dolunca yalnız o bucket ikiye bölünür, gerekirse dizin iki katına çıkarılır. Böylece tablo bütünüyle yeniden hashlenmeden büyüyebilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:10:00 ve 00:15:00): Tablo boyutu 6 ve $h(key) = key \bmod 6$ olan bir ayrık zincirleme tablosuna sırasıyla 13, 1, 19, 25 anahtarları eklenmektedir. Her anahtar hangi göze düşer? Zincire ekleme başa mı sona mı yapılmalıdır?

> **Çözüm:** $13 \bmod 6 = 1$, $1 \bmod 6 = 1$, $19 \bmod 6 = 1$, $25 \bmod 6 = 1$; dört anahtarın hepsi 1 numaralı göze düşer. Ekleme başa yapılmalıdır, çünkü sona eklemek için zincirin tamamını dolaşmak gerekir; başa ekleme sabit zamanlıdır. Derste yazılan kodla (yeni düğüm `head` olur) zincir sonunda 25 → 19 → 1 → 13 olur.

**Soru 2** (derste sözlü, 00:26:58 ve 00:28:41): Ayrık zincirlemede arama yaparken döngüde ve döngüden çıktıktan sonra önce "`next` NULL mı?" diye mi, yoksa "eleman aranan eleman mı?" diye mi sorulmalıdır?

> **Çözüm:** Önce eleman eşitliği sorulmalıdır. Aranan eleman zincirin son düğümündeyse o düğümün `next`'i de NULL'dır; yalnız "`next` NULL mı?" sorusuna bakılırsa eleman bulunduğu halde bulunamadı sonucuna varılır.

**Soru 3** (derste sözlü, 00:30:03): Ayrık zincirlemede silme yaparken neye dikkat edilmelidir?

> **Çözüm:** Önce `head` NULL mı diye bakılır; NULL ise silinecek eleman yoktur. Silinecek eleman `head` ise `head` bir sonraki düğüme kaydırılır. Ortadaki bir eleman siliniyorsa önceki düğümün adresi tutulur ve onun `next`'ine silinen düğümün `next`'i atanır.

**Soru 4** (ekrandan, 00:40:00): $h_{a,b}(key) = [(a \cdot k + b) \bmod p] \bmod m$ universal hash fonksiyonunda $p = 17$, $m = 6$, $a = 3$, $b = 4$ için $h(8)$ kaçtır?

> **Çözüm:** $3 \cdot 8 + 4 = 28$; $28 \bmod 17 = 11$; $11 \bmod 6 = 5$. $h(8) = 5$.

**Soru 5** (derste sözlü, 00:38:11): Yük faktörü $\alpha = N/M$ açısından hangi şartlarda açık adresleme, hangi şartlarda ayrık zincirleme kullanılmalıdır?

> **Çözüm:** $N > M$ ($\alpha > 1$) ise açık adreslemede bütün elemanlar yerleşemez, ayrık zincirleme kullanılmalıdır. $N < M$ ise açık adresleme tercih edilir; ideal $\alpha$ 0,5 civarıdır, 0,5-1 arasında da açık adresleme genel olarak iyi sonuç verir.

**Soru 6** (ekrandan, 01:00:00 ve 01:05:00): Doğrusal denemeli açık adreslemede $S \approx \frac{1}{2}(1 + \frac{1}{1-\alpha})$ ve $U \approx \frac{1}{2}(1 + \frac{1}{(1-\alpha)^2})$ formüllerine göre %50, %75 ve %90 doluluk için ortalama deneme sayılarını bulunuz.

> **Çözüm:** %50: $S = 1{,}5$, $U = 2{,}5$. %75: $\frac{1}{1-0{,}75} = 4$, $S = \frac{1}{2}(1+4) = 2{,}5$; $\frac{1}{0{,}0625} = 16$, $U = \frac{1}{2}(1+16) = 8{,}5$. %90: $S = 5{,}5$, $U = 50{,}5$.

**Soru 7** (derste sözlü, 01:03:49): $N < M$ iken, örneğin $\alpha = 0{,}6$ iken ayrık zincirleme neden tercih edilmez?

> **Çözüm:** Tablonun %40'ı boş kalırken ayrık zincirleme bu gözleri kullanmaz, zincir düğümleri için yeni bellek açar. Neden erişim süresi değil, yer karmaşıklığıdır (boşa harcanan alan).

## Dersin Toparlaması

Bu derste hashing konusu tamamlandı. Önce ayrık zincirlemenin bağlı listelerle nasıl kurulduğu görüldü: çakışan elemanlar aynı gözün zincirine başa eklenir; ekleme, arama ve silme bağlı liste işlemleriyle yapılır. Aramada önce eleman eşitliğinin sorulması, silmede önceki düğümün tutulması ve `head`'in ayrıca ele alınması vurgulandı. Ardından çakışmayı azaltmak için rastgele seçilen bir fonksiyon ailesi kullanan universal hashing ve $h_{a,b}(k) = ((ak+b) \bmod p) \bmod m$ ailesi anlatıldı.

Yük faktörü $\alpha = N/M$, yöntem seçiminin ve performansın ölçütü oldu. $\alpha > 1$ iken ayrık zincirleme zorunludur; açık adreslemede deneme sayısı $\alpha$ 0,7-0,8'i geçince hızla artar ve tablo yeniden hashlenmelidir. Başarılı ve başarısız arama formülleri hem açık adresleme hem ayrık zincirleme için verildi. Son olarak hashing'in uygulama alanları, dengeli arama ağacıyla karşılaştırması (asimptotik verim ve sıra koruma) ve diskteki veriler için genişletilebilir hashing ele alındı. Rabin-Karp algoritmasının string eşleme konusunda yeniden ele alınacağı belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
