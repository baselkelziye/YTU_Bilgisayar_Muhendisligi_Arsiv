# Ders 11 Genişletilmiş Notu: Ağaç Gezintileri, İkili Ağaç Türleri ve İkili Arama Ağacı İşlemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ağaç Terminolojisinin Tekrarı ve Orman
- 2. Ağaçların Kullanım Alanları ve Ağaç Türleri
- 3. Ağaç Gezintileri
- 4. Gezintilerin Özyinelemeli Kodu
- 5. İkili Ağacın Özel Türleri
- 6. Dengeli, Dejenere ve Çarpık Ağaçlar
- 7. İkili Arama Ağacı
- 8. BST'de Arama: Dizi Gösterimi ve Akış Diyagramı
- 9. BST'ye Ekleme
- 10. BST'den Silme
- 11. BST Karmaşıklıkları
- 12. Quiz 1 Sorusu: Görüntü Histogramı
- Örnek Sorular
- Dersin Toparlaması

## 1. Ağaç Terminolojisinin Tekrarı ve Orman

### 1.1 Temel kavramlar

Ders, bir önceki haftanın son dakikalarında başlanan ağaç konusunun kısa bir tekrarıyla açıldı. Ekrandaki "Tree Data Structure" sayfasında A kökünde, B ve C çocuklu, D, E, F, G üçüncü sırada ve H, I, J en altta olan bir ağaç çizilidir; yanında path, root, parent, child, leaf, subtree, visiting, traversing ve level kavramları listelenmiştir (ekrandan, 00:10:00).

- Ağacın en üstteki düğümü köktür (root). Kökün düzeyi 0'dır, sonraki her düzey bir artar.
- İkili ağaçta her düğümün 0, 1 ya da 2 çocuğu (child node) olabilir. Genel bir ağaçta bir düğümün ikiden fazla çocuğu olabilir.
- Hiç çocuğu olmayan düğüme yaprak (leaf node) denir.
- Aynı ebeveynin çocukları kardeş düğümdür (sibling node).
- Bir düğüm ve altındaki tüm düğümler bir alt ağaç oluşturur. Örnekte D, H, I bir alt ağaçtır; B, D, E, H, I, J de başka bir alt ağaçtır.

Ağaç doğrusal olmayan (non-linear) bir veri yapısıdır. Sağladığı en önemli avantaj, elemanlara sırayla değil atlayarak ulaşmayı mümkün kılmasıdır. Bu sayede birçok problemde $O(n)$'lik çözüme karşı $O(\log n)$'lik, $O(n^2)$'lik çözüme karşı $O(n \log n)$'lik çözümler elde edilir. İkili arama ağacında küçük elemanlar düğümün soluna, büyükler sağına yerleşir. Ancak her ağaç dengeli oluşmaz: elemanların tamamen bir tarafa yığıldığı ağaç en kötü durumdur ve bir diziden farkı kalmaz. Bu yüzden elemanları mümkün olduğunca dengeli dağıtacak bir yapı kurmak gerekir. Ağaçtaki temel işlemler ekleme (insert), silme (delete) ve aramadır (search); bazı durumlarda güncelleme (update) de eklenir.

Hoca ayrıca düğümleri bağlayan çizgilere kenar (edge) dendiğini hatırlattı. Bu yapı bir çizgeyi (graph) andırır; ağacı çizgeden ayıran en önemli fark, ağacın kapalı bir çevrim (cycle) oluşturmamasıdır.

### 1.2 Orman (forest)

Birbirinden bağımsız birden fazla ağacın oluşturduğu yapıya orman (forest) denir; ağaçların bir araya gelip ormanı oluşturması gibi. Hoca tahtaya üç ağaç çizdi; üçüncüsü yalnız kökten oluşuyordu. Tek düğümlü bir ağaç da ormanın bir parçası olabilir.

Hoca bu kavramın makine öğrenmesindeki karşılığına da değindi. Karar ağacı (decision tree) genelde tek bir ağacın karar vermesiyle çalışır. Random Forest algoritması ise birden fazla ağaçtan dönen kararları ortak bir noktada birleştirir. Birden fazla ağaç olduğu için "forest" adı kullanılır.

## 2. Ağaçların Kullanım Alanları ve Ağaç Türleri

### 2.1 Kullanım alanları

Hoca "Ağaçları nerelerde kullanıyoruz?" sorusunu sınıfa sordu ve gelen cevapları ekrana yazdı (ekrandan, 00:25:00):

- Dosya yönetimi (dosya ve dizin yapısı).
- Sıkıştırma algoritmaları; bilinen örneği Huffman algoritmasıdır. Bir öğrenci MP3 ve JPEG gibi sıkıştırma algoritmalarını örnek verdi.
- Veritabanları; veriyi saklamak için B-tree gibi ağaçlar kullanılır.
- Derleyiciler; sözdizimi kontrolü için sözdizimi ağacı (syntax tree) oluşturulur.
- Öncelikli kuyruk (priority queue); burada heap ağacı kullanılacak.
- Yapay zeka; karar ağacı (decision tree) ve rastgele orman.
- Coğrafi koordinatlar, dikdörtgenler ya da çokgenler gibi çok boyutlu bilginin indekslenmesi.

**Soru:** En kısa yolu bulmada da ağaç kullanılıyor mu? **Cevap:** Bu daha çok çizge problemidir; çizge ağacın üst kavramı olduğu için bu düşünce yanlış değildir ve bu alanda bazı özel ağaç algoritmaları vardır.

### 2.2 Karar ağacı nasıl karar verir?

Bir öğrenci, sıfırdan beşe bir ya da iki adımla ilerleyen bir çekirgenin bütün olasılıklarını bir ağaca yerleştirme örneğini verdi. Hoca bunun yanlış olmadığını ama sorduğu şeyin sınıflandırmadaki karar ağacı olduğunu belirtti. Sınıflandırma probleminde birçok öznitelik vardır (örneğin 10 tane). Karar ağacının kökünde genelde en ayırt edici öznitelik bulunur; bu öznitelikle karar verildiğinde olasılıkların önemli bir kısmı elenir. İkinci düğümde başka bir özniteliğe bakılır ve yine dallanılır. Öznitelikler "şu değerden küçük olanlar ve büyük olanlar" gibi eşiklerle kullanılabilir. Her karar noktasında dallanılır ve en sonunda ulaşılan yaprak hangi sınıfı gösteriyorsa ağaç o sınıfı karar olarak üretir.

### 2.3 Coğrafi bilgi ve adres benzetmesi

Hoca coğrafi konumun ağaçla nasıl ifade edilebileceğini sordu. Bir öğrencinin cevabıyla şu benzetme kuruldu: dünyadaki bir adrese ulaşmak için önce kıtaya, sonra ülkeye, şehre, ilçeye, mahalleye ve sokağa bakılır. Her adımda olasılıklar daraltılır ve adrese birkaç adımda ulaşılır. Ağaç kullanılmasaydı, örneğin adresler alfabetik bir listede tutulsaydı, dünyadaki milyarlarca adresin tamamını tek tek taramak gerekebilirdi. Ağaç yapısı problemi her adımda sıkıştırarak işi çok hızlandırır.

### 2.4 Ağaç türleri

Hoca ekranın sağına farklı ağaç türlerini yazdı (ekrandan, 00:25:00): binary tree, binary search tree, AVL tree, B-tree, R-tree, interval tree, d-ary heap ve heap tree. Bu türlerin hepsinin ayrıntısı derste verilmeyecek; ikili ağacın bir türevi olan heap ağacı ileride görülecek.

## 3. Ağaç Gezintileri

### 3.1 Düzey düzey gezinti neden yetmez?

Kuyrukta, yığıtta ya da bağlı listede ilerlerken genel olarak iki yön vardır: ileri ve geri. Ağaç doğrusal bir yapı olmadığı için durum farklıdır. Hoca örnek olarak kökü 5, sol çocuğu 15, sağ çocuğu 8 olan ve 15'in çocukları 7 ve 9 olan bir ağaç çizdi (ekrandan, 00:35:00).

```text
        5
       / \
     15   8
    /  \
   7    9
```

Bu ağaç iki şekilde düzey düzey gezilebilir:

- Yukarıdan, soldan sağa (from top, left to right): 5, 15, 8, 7, 9.
- Aşağıdan, soldan sağa (from bottom, left to right): 7, 9, 15, 8, 5.

Hoca böyle gezmenin bir sakıncası olmadığını ama ağacı kullanma amacımıza uygun olmadığını söyledi.

**Soru:** Böyle gezersek ağaçtaki hangi ilişkiyi kaçırırız? **Cevap (öğrenci):** Adres örneğindeki gibi her adrese tek tek bakmış oluruz; ağacın kolay bulma özelliğini kullanamayız. Hoca bu cevabı onayladı: elimizde doğrusal bir yapı varmış gibi elemanları sırayla gezmiş oluruz; oysa istenen, hiyerarşik yapıyı kullanmaktır.

### 3.2 Üç derinlik öncelikli gezinti

Bir düğümün solundan aşağıya kadar uzanan kısım sol alt ağaç (left subtree), sağındaki kısım sağ alt ağaçtır (right subtree). Ağacı hiyerarşiyi kullanarak gezmek için üç yol tanımlanır. Öğrencilerin cevaplarıyla ekrana şu tablo yazıldı (ekrandan, 00:35:00):

| Gezinti | Sıra |
|---|---|
| Inorder traversal | sol alt ağaç, düğüm, sağ alt ağaç |
| Preorder traversal | düğüm, sol alt ağaç, sağ alt ağaç |
| Postorder traversal | sol alt ağaç, sağ alt ağaç, düğüm |

Hoca akılda tutmak için şu yolu önerdi: her zaman soldan başlanır. "Pre" önce demektir, yani düğüm önce gelir. "Post" sonra demektir, yani düğüm en sonda gelir. "In" ise düğümün sol ve sağın arasında olduğunu gösterir.

### 3.3 Örnek ağaç üzerinde gezintiler

**Inorder:** Önce sol alt ağaç bitirilmelidir. Sol alt ağaç 15, 7, 9'dan oluşur; onun da en solundaki düğüm 7'dir. Bu alt ağaç için sıra 7, 15, 9 olur ve sol alt ağaç biter. Sonra asıl ağacın kökü 5 alınır, ardından sağ alt ağaç 8. Sonuç: 7, 15, 9, 5, 8 (ekrandan, 00:35:00).

Bir öğrenci önce "7, 15, 9" deyip devam edince hoca "orada duralım" diyerek şu noktayı vurguladı: kök ancak sol alt ağacın tamamı bittikten sonra yazılır.

**Preorder:** Önce kök 5, sonra sol alt ağaca geçilir: 15, onun solu 7, sağı 9; en son sağ alt ağaç 8. Sonuç: 5, 15, 7, 9, 8.

**Postorder:** Sol alttan başlanır: 7, sonra sağdaki 9, sonra bunların ebeveyni 15, sonra kökün sağındaki 8, en son kök 5. Sonuç: 7, 9, 15, 8, 5.

Bu sonuçlar python ile kontrol edildi.

## 4. Gezintilerin Özyinelemeli Kodu

### 4.1 Yaklaşım seçimi

Gezintileri kâğıt üzerinde elle yapmak kolaydır ama algoritmasının tasarlanması, akış diyagramının çizilmesi ve kodunun yazılması gerekir. Hoca problem çözmede iki temel bakış açısını hatırlattı: yinelemeli (iterative) ve özyinelemeli (recursive) yaklaşım. Sohbetten gelen cevapla özyinelemeli yaklaşımın bu probleme daha uygun olduğu kabul edildi.

### 4.2 Düğüm yapısı

Bir öğrencinin önerisiyle düğüm yapısı şöyle tanımlandı: bir tamsayı veri, bir sol çocuk ve bir sağ çocuk; çocuklar `struct node` işaretçisi türündedir, çünkü yapı kendisine referans verir (ekrandan, 00:50:00).

```c
struct node {
    int data;
    struct node *leftc;
    struct node *rightc;
};
```

**Soru:** Bu sol-sağ-veri tanımı bütün gezinti türleri için aynı mı, yoksa gezinti türüne göre değişiyor mu? **Cevap:** Değişmez; bu yapı ağacın genel bağlantı yapısını temsil ettiği için her gezintide aynı şekilde kullanılır.

### 4.3 Inorder kodu

Bir öğrencinin önerisiyle önce sol alt ağaç için fonksiyonun kendisi çağrıldı, sonra sağ alt ağaç için. Öğrenci kökü kontrol etmeyi unuttuğunu fark etti ve `NULL` kontrolü eklendi; veriyi ekranda görmek için iki çağrının arasına `printf` kondu (ekrandan, 00:50:00).

```c
void inorderTraversal(struct node *root) {
    if (root == NULL) return;
    inorderTraversal(root->left);
    printf("%d", root->data);
    inorderTraversal(root->right);
}
```

> **Ders sonrası not:** Tahtadaki yapıda alanların adı `leftc` ve `rightc` olarak yazıldı, fonksiyonlarda ise `root->left` ve `root->right` kullanıldı. Kodun derlenmesi için alan adları tutarlı olmalıdır (ya yapıda `left`/`right` ya da fonksiyonlarda `root->leftc`/`root->rightc`).

Hoca kodun analizini şöyle yaptı. `if` için ayrı bir `else` kolu yoktur: kök `NULL` ise `return` ile fonksiyondan çıkılır, değilse yola devam edilir. Özyinelemeli fonksiyonlarda durma koşulu çok önemlidir; belirlendiği anda işin yarısı çözülmüş olur. Burada durma koşulu artık başka bir düğüme geçilemeyen, yani sol ya da sağ çocuğun bulunmadığı durumdur. Kök `NULL` değilse fonksiyon kendini sola doğru çağırır; alt düzeyde de çocuk varsa yine sola gider. Örnekteki ağaçta 7'ye kadar iner. 7'nin solu `NULL` olduğu için çağrı geri döner, `printf` ile 7 yazdırılır, sonra 7'nin sağına gidilir. Ardından üst düğüme dönülüp o düğüm yazdırılır ve fonksiyon kendi kendine tamamlanır.

### 4.4 Preorder kodu

**Soru (hoca):** Kontrol yapmaya gerek var mı, yoksa doğrudan yazdırabilir miyim? **Cevap (öğrenci):** `NULL` ise o adrese erişmeye çalışmak programı hataya düşürür; bu yüzden önce kontrol gerekir, çünkü `NULL` düğümün verisi yoktur.

```c
void preorderTraversal(struct node *root) {
    if (root == NULL) return;
    printf("%d", root->data);
    preorderTraversal(root->left);
    preorderTraversal(root->right);
}
```

(ekrandan, 00:50:00)

### 4.5 Postorder kodu

Bir öğrenci önce `NULL` kontrolü, sonra sol ve sağ çağrılar, en son verinin yazdırılmasını önerdi:

```c
void postOrderTraversal(struct node *root) {
    if (root == NULL) return;
    postorderTraversal(root->left);
    postorderTraversal(root->right);
    printf("%d", root->data);
}
```

(ekrandan, 00:50:00)

> **Ders sonrası not:** Tahtada fonksiyon adı `postOrderTraversal`, özyinelemeli çağrılar ise `postorderTraversal` olarak yazıldı. C büyük-küçük harf duyarlı olduğu için adlar aynı yazılmalıdır.

### 4.6 Özyinelemenin iki kritik noktası

Hoca, bu tür problemleri yinelemeli yaklaşımla çözmenin oldukça karmaşık olacağını, ağaç gibi yapıların özyinelemeli tasarıma daha uygun olduğunu söyledi. Özyineleme ileriki haftalarda ayrıca ayrıntılı işlenecek.

> **Hocanın vurgusu:** Özyinelemeli fonksiyonda unutulmaması gereken iki nokta vardır. Birincisi, fonksiyon kendi kendini çağırmalıdır; kodun içinde fonksiyonun kendi adı geçmiyorsa özyineleme olma ihtimali yoktur. İkincisi, kendini çağıran fonksiyonun bir durma noktası olmalıdır. Bu ikisine dikkat edilirse tasarım çok kolaylaşır.

## 5. İkili Ağacın Özel Türleri

### 5.1 İkili ağaç (binary tree)

Her ebeveyn düğümün en fazla iki çocuğu olduğu ağaca ikili ağaç denir. Tahtadaki örnekte 1 düğümünün çocukları 2 ve 3'tür; 2'nin çocukları 4 ve 5'tir; 3'ün çocuğu yoktur (ekrandan, 01:10:00). Bir düğümün tek çocuğu da olabilir; önemli olan en fazla iki çocuk olmasıdır.

### 5.2 Full binary tree

Her düğümün 0 ya da 2 çocuğu olduğu ikili ağaçtır. Tahtadaki örnek (ekrandan, 01:10:00):

```text
      1
     / \
    2   3
   / \
  4   5
     / \
    6   7
```

Burada 2 ve 5'in ikişer çocuğu vardır; 4, 3, 6 ve 7'nin hiç çocuğu yoktur. Tek çocuklu bir düğüm full binary tree şartını bozar.

### 5.3 Perfect binary tree

**Soru (hoca):** Perfect binary tree için ne söyleyebiliriz? **Cevap (öğrenciler):** Her düğümün (iç düğümün) iki çocuğu olmalıdır; ayrıca bütün yaprakların aynı düzeyde olması gerekir. Tahtaya "Leaf nodes should be at the same level" yazıldı. Örnek: 1 kökünde, 2 ve 3 çocuklu, en altta 4, 5, 6, 7 yaprakları olan ağaç (ekrandan, 01:10:00).

### 5.4 Complete binary tree

Complete binary tree full binary tree'ye benzer ama farkı şudur: yaprak düğümler sola yaslı olmalıdır. Tek çocuklu bir düğüm varsa o çocuk sol çocuk olmalıdır. Örneğin 3'ün tek çocuğu 6 sağ çocuk olsaydı ağaç complete binary tree olmazdı.

### 5.5 Sınıflandırma alıştırması

Hoca dört ağaç çizip her birinin full binary tree (FBT) ve complete binary tree (CBT) olup olmadığını sordu (ekrandan, 01:15:00 ve 01:20:00).

```text
Ağaç 1            Ağaç 2          Ağaç 3          Ağaç 4
     1               1               1               1
    / \             / \             / \             / \
   2   3           2   3           2   3           2   3
  / \   \             / \         /               / \
 6   4   5           6   4       6               6   4
```

- **Ağaç 1:** FBT değil, çünkü 3'ün tek çocuğu vardır. CBT değil, çünkü 3'ün tek çocuğu 5 sağdadır, ağaç sola yaslı değildir.
- **Ağaç 2:** FBT'dir; ara düğümler (1 ve 3) iki çocuk şartını sağlar. CBT değildir; 6 ve 4, 2'nin değil 3'ün altında olduğu için ağaç sola yaslı değildir. 6 ve 4 2'nin altına gelseydi durum yeniden düşünülürdü.
- **Ağaç 3:** FBT değil, çünkü 2'nin tek çocuğu vardır. CBT'dir, çünkü sola yaslıdır.
- **Ağaç 4:** Hem FBT hem CBT'dir. Bir öğrenci, değerlerin sırası nedeniyle (4'ün önce gelmesi gerektiğini düşünerek) tereddüt etti. Hoca, hangi değerin hangisinden önce geldiğinin önemi olmadığını, önemli olanın düğümlerin konumu olduğunu söyledi.

**Soru:** Ağaç 2'de 2'nin iki çocuğu yok; bu durumda nasıl full binary tree oluyor? **Cevap:** 2 bir yaprak düğümdür, iç (ebeveyn) düğüm değildir. Yaprağın 0 çocuğu olması şartı bozmaz.

**Soru:** Complete binary tree'nin sola yaslı olmaktan başka bir şartı var mı? **Cevap:** Hayır. Son elemanın yanında ayrıca bir sağ çocuk bulunması şart değildir; full binary tree'den en çok ayrıldığı nokta budur. Örneğin 3'ün altında solda 6 varken sağa 7 de gelseydi ağaç hem full hem complete olurdu. Ama 6 solda değil sağda olsaydı complete olmazdı. Önemli olan ağacın sola yaslı olmasıdır.

> **Ek bilgi (derste anlatılmadı):** Yaygın tanımda complete binary tree, son düzey dışındaki bütün düzeylerin tamamen dolu olduğu ve son düzeydeki düğümlerin soldan sağa boşluksuz yerleştiği ağaçtır. Derste vurgulanan "sola yaslı olma" şartı bu tanımın son düzeye ilişkin kısmıdır; üst düzeylerin dolu olması da tanımın parçasıdır.

## 6. Dengeli, Dejenere ve Çarpık Ağaçlar

### 6.1 Dengeli ikili ağaç (balanced binary tree)

Hoca dengeli ağaç kavramının çok önemli olduğunu söyledi, çünkü dengeli ağaç her koşulda en kötü ihtimalle $\log n$ adımda işi bitirmeyi sağlar; dengesiz ağaçta bu maliyet $n$'e doğru kayar.

**Soru (hoca):** Bir ağacın dengeli sayılması hangi koşulda mümkündür? **Cevap (öğrenci):** Yaprak düğümler arasındaki düzey farkı en fazla bir olmalıdır. Hoca "en az bir mi, en fazla bir mi?" diye düzeltti ve belirleyici olanın sol ve sağ alt ağaçlar olduğunu belirtti: sol ve sağ alt ağaçlardaki düğümlerin düzey farkı birden fazla olmamalıdır (not more than one).

Tahtadaki örnekte (ekrandan, 01:20:00) kök 1, çocukları 2 ve 3'tür ve 2'nin altına düğümler eklenmiştir. Hoca düzeyleri karşılaştırdı: 3'ün düzeyi 1, 4 ve 5'in düzeyi 2'dir; fark 1 olduğu için ağaç dengelidir. Daha alta 6 eklendiğinde 3'ün düzeyi 1, 6'nın düzeyi 3 olur; fark 2 olduğu için ağaç dengesiz (unbalanced) sayılır. Yapılması gereken, sol ve sağ alt ağaçlardaki düğümlerin düzey farkını kontrol etmektir; tek bir farkın bile birden büyük olması ağacın dengeli olmadığını gösterir.

<!-- BELİRSİZ: Dengeli ağaç örneğinin tam çizimi karelerde görünmüyor; 01:20:00 karesinde yalnız 1, 2, 3 düğümleri ve 2'nin altına başlanan bir dal var. 4, 5 ve 6'nın konumu altyazıdan kuruldu. -->

> **Ek bilgi (derste anlatılmadı):** Yaygın tanımda bir ikili ağaç, her düğümünün sol ve sağ alt ağaç yükseklikleri arasındaki fark en fazla 1 ise dengelidir (AVL ağaçlarındaki koşul). Bu koşul yalnız kökte değil, her düğümde ayrı ayrı sağlanmalıdır.

### 6.2 Dejenere ve çarpık ağaçlar

Dengesiz ağaçların özel halleri de vardır (ekrandan, 01:25:00 ve 01:30:00):

- **Degenerate (pathological) tree:** Her düğümün solda ya da sağda tek bir çocuğu olduğu ağaçtır. Tahtadaki örnek: 1, 2, 3, 4 düğümleri, her birinin tek çocuğu olacak şekilde zikzak bir zincir.
- **Skewed binary tree:** Bunun daha kötü bir versiyonudur; bütün elemanlar sol ya da sağ tarafa yığılmıştır. 1, 2, 3 düğümlerinin hep sola uzandığı ağaç left-skewed, 7, 8, 9 düğümlerinin hep sağa uzandığı ağaç right-skewed binary tree'dir.

Bu iki tür dengesiz ağaçlara verilebilecek iki güzel örnektir.

## 7. İkili Arama Ağacı

### 7.1 Kural

İkili arama ağacı (binary search tree, BST) aramanın hızlı yapılmasını sağlar. Bunun için ağacın özel bir kurala göre oluşturulmuş olması gerekir (ekrandan, 01:30:00):

- Sol alt ağaçtaki bütün düğümler kök düğümden küçüktür.
- Sağ alt ağaçtaki bütün düğümler kök düğümden büyüktür.

### 7.2 Örnek: 8, 4, 12, 1, 6, 5 dizisiyle ağaç kurma

Elemanlar 8, 4, 12, 1, 6, 5 sırasıyla geliyor (ekrandan, 01:30:00):

- 8 ilk geldiği için köke yerleşir.
- 4, 8'den küçük olduğu için 8'in soluna yerleşir.
- 12, 8'den büyük olduğu için sağa yerleşir.
- 1, 8'den ve 4'ten küçük; 4'ün soluna yerleşir.
- 6, 8'den küçük ama 4'ten büyük; 4'ün sağına yerleşir.
- 5, 8'den küçük, 4'ten büyük, 6'dan küçük; 6'nın soluna yerleşir.

```text
        8
       / \
      4   12
     / \
    1   6
       /
      5
```

Bu ağaç python ile aynı sırayla ekleme yapılarak doğrulandı.

### 7.3 Kuralın bozulması

Hoca 3 gelip 1'in soluna yerleştirilseydi ne olacağını sordu. 3, 8'den küçük, 4'ten küçük ama 1'den küçük değildir; 1'in sağına yerleşmesi gerekirdi. Sola yerleştirilirse BST kuralı bozulur. Bazı sorularda ağacın kurala uygun verildiği kabul edilir, ama bu belirtilmiyorsa verilen ağacın kurala uyup uymadığının kontrol edilmesi gerekebilir.

### 7.4 Arama maliyeti

**Soru (hoca):** Verilen bir BST'de arama maliyeti nedir? **Cevap (öğrenci):** $\log n$. Hoca bunun üzerine 15, 8, 5, 3, 1 sırasıyla oluşturulmuş bir ağaç örneği verdi ve bir öğrenci en kötü durumun $O(n)$ olduğunu söyledi. Ağacın nasıl oluşturulduğu çok önemlidir: elemanlar küçükten büyüğe ya da büyükten küçüğe sırayla eklenirse ağaç çarpık olur ve arama karmaşıklığı $O(n)$'e çıkar. Dengeli bir BST oluşturulduğu kabul edilirse arama ortalama $O(\log n)$'dir.

## 8. BST'de Arama: Dizi Gösterimi ve Akış Diyagramı

### 8.1 BST işlemleri

BST işlemleri arama (search), ekleme (insert) ve silmedir (delete). Güncelleme (update) daha özel bir durum olduğu için sayılmadı; yapılıp yapılmaması gerektiği ileride konuşulacak.

### 8.2 Örnek ağaç ve indisler

Arama için şu ağaç kullanıldı (ekrandan, 01:35:00 ve 01:40:00):

```text
              15
           /      \
          9        21
         / \      /  \
        8   12   16   27
           /          /
          11         25
```

Düğümler diziye 0'dan başlayarak düzey düzey numaralandı: 15 indis 0, 9 indis 1, 21 indis 2, 8 indis 3, 12 indis 4, 16 indis 5, 27 indis 6, 11 indis 9, 25 indis 13. Diğer gözler (7, 8, 10, 11, 12, 14) boştur.

### 8.3 Arama algoritmasının sözlü tasarımı

**Soru (hoca):** Arama nasıl ilerler? **Cevap (öğrenci):** Aranan değer kökteki değerle karşılaştırılır; küçükse sola, büyükse sağa doğru ilerlenir. Hoca ilk karşılaştırmanın küçük-büyük değil eşitlik olması gerektiğini hatırlattı: önce eşit mi diye bakılır, eşit olmadığı sürece döngü devam eder ve döngünün içinde küçük mü büyük mü diye bakılır.

Sola ya da sağa gitmek için indisin nasıl değişeceği soruldu. 8 aranırken 15'ten küçük olduğu için $k=0$'dan $k=1$'e geçilir. Bir öğrenci "$k+1$" önerdi; hoca bunun genel olmadığını gösterdi: sola gidildikçe $k$ sırasıyla 0, 1, 3, 7 olur (ekrandan, 01:40:00). Bu, "iki katının bir fazlası"dır: sol çocuk $2k+1$. Sohbetten gelen cevapla sağ çocuk $2k+2$ bulundu; sağa gidildikçe $k$ sırasıyla 0, 2, 6, 14 olur.

**Soru (hoca):** İndislemeyi başka nasıl yapabilirdik? **Cevap:** 0 yerine 1'den başlayarak. O zaman kök 1, düğümler 15'te biter; sol çocuk $2k$, sağ çocuk $2k+1$ olur.

| İndis başlangıcı | Sol çocuk | Sağ çocuk |
|---|---|---|
| 0 | $2k+1$ | $2k+2$ |
| 1 | $2k$ | $2k+1$ |

Bir BST işleminde indislemenin nereden başladığı belirleyicidir; 0'dan ya da 1'den başlamak uygulamayı değiştirir.

Ardından aranan elemanın ağaçta olmaması durumu soruldu (örneğin 7 aranıyor). Bir öğrenci, aranandan küçük bir değere ulaşıldığında döngüden çıkılabileceğini önerdi (örneğin 14 aranırken 9'a gelindiğinde). Hoca bunun doğru olmadığını gösterdi: 9'un sağında 12, 11 vardır ve 14 de orada olabilir. Doğru koşul ikilidir: döngü, düğüm aranan elemandan farklı olduğu sürece ve düğüm boş olmadığı sürece devam eder.

### 8.4 Akış diyagramı

Hoca öğrencilere arama algoritmasının akış diyagramını çizmeleri için süre verdi, sonra bir öğrenciyle birlikte çizdi. Bu problem hem yinelemeli hem özyinelemeli çözülebilir; gezintilerden farklı olarak özyinelemeli yaklaşımın açıkça daha iyi olduğu bir problem değildir. Dizide boş gözlerde `NULL` ya da 0 yerine $-1$ bulunduğu kabul edildi (ekrandan, 02:05:00):

```text
START
  -> N, A[N], X oku
  -> I = 0
  -> karar: A[I] != -1 AND A[I] != X ?
       Doğru:
         karar: X < A[I] ?
           T -> I = 2I + 1
           F -> I = 2I + 2
         karar kutusuna (döngü başına) dön
       Yanlış (bağlantı noktası 1):
         karar: A[I] == -1 ?
           T -> "Not found" yazdır
           F -> I yazdır
  -> STOP
```

**Soru:** Eleman bulunduğunda indisi mi döndüreceğiz, yoksa yalnız "bulundu/bulunamadı" mı diyeceğiz? **Cevap:** Eleman bulunduğunda yeri de bulunmuş olur; bulunan indis `I` yazdırılabilir.

Döngüden çıkıldıktan sonra doğrudan yazdırmak yerine neden çıkıldığına bakmak gerekir: `A[I]` $-1$ ise eleman bulunamamıştır, değilse bulunmuştur.

### 8.5 Algoritmanın analizi

Bir öğrenci eşitlik durumunda $I$'nın yine $2I+2$'ye gideceğini ve elemanın kaçırılacağını düşündü. Hoca bunu bir izleme tablosuyla (N, X, I, A[I]) analiz etti (ekrandan, 02:10:00). Eşitlik durumunda döngü koşulu yanlış olduğu için döngüye girilmez; bu yüzden bu sorun oluşmaz.

**X = 8 için:**

| Adım | I | A[I] | Koşul | İşlem |
|---|---|---|---|---|
| 1 | 0 | 15 | $15 \ne -1$ ve $15 \ne 8$ | $8 < 15$, $I = 2\cdot0+1 = 1$ |
| 2 | 1 | 9 | $9 \ne -1$ ve $9 \ne 8$ | $8 < 9$, $I = 2\cdot1+1 = 3$ |
| 3 | 3 | 8 | $A[I] = X$, döngüden çık | $A[3] \ne -1$, $I = 3$ yazdırılır |

**X = 7 için:**

| Adım | I | A[I] | Koşul | İşlem |
|---|---|---|---|---|
| 1 | 0 | 15 | döngüye gir | $7 < 15$, $I = 1$ |
| 2 | 1 | 9 | döngüye gir | $7 < 9$, $I = 3$ |
| 3 | 3 | 8 | döngüye gir | $7 < 8$, $I = 2\cdot3+1 = 7$ |
| 4 | 7 | $-1$ | döngüden çık | $A[7] = -1$, "Not found" |

Hoca analiz sırasında önce sağa gidiş formülünü kullanıp yanlış indisler söyledi, sonra düzeltti. Bir öğrencinin uyarısıyla son indisin 5 değil 7 olduğu da düzeltildi. Hoca, algoritmaları ezberden değil sınıfla birlikte anında tasarladıklarını, bu yüzden hataların birlikte görülebileceğini ve uyarıların önemli olduğunu belirtti. İki izleme python ile kontrol edildi.

**Soru:** Ağacın en sağ alttaki elemanından daha büyük bir eleman aranırsa dizinin dışına çıkılmaz mı? **Cevap:** Önemli olan, son yaprak düzeyinin bir altındaki bütün gözlerin $-1$ ile doldurulmasıdır. Ağaç buna göre oluşturulmalıdır; yoksa ayrıca sınır kontrolü yapmak gerekir ve bu işi zorlaştırır. Hoca örnekteki ağacın 3. düzeyinin 15 elemana karşılık geldiğini ve 32'ye kadar olan gözlerin $-1$ yapılması gerektiğini söyledi.

> **Ders sonrası not:** Hoca "32'ye kadar olan gözler" dedi. 0 tabanlı indislemede düzey 0-3 indis 0-14'ü (15 göz) kaplar; bir alt düzey indis 15-30'dur. Bu yüzden büyük olasılıkla 31 gözlük (indis 0-30) bir dizinin boş gözlerinin $-1$ olması yeterlidir. Örneğin 26 arandığında indisler 0, 2, 6, 13, 28 olur ve 28. gözdeki $-1$ ile arama biter.

## 9. BST'ye Ekleme

**Soru (hoca):** Ekleme nasıl yapılır? **Cevap (öğrenci):** Aramadaki gibi ilerlenir; sondaki kontrolde $A[I] = -1$ ise elemanı o göze yerleştiririz.

Elemanın ağaçta olmadığı varsayıldığında döngü koşulunun nasıl değişeceği soruldu. Bir öğrenci `A[I] != X` koşulunun kaldırılabileceğini, çünkü elemanın zaten olmayan bir yere konacağını söyledi. Hoca bunu onayladı.

Ekleme algoritması şöyle özetlendi: $-1$'den farklı olduğu sürece ağaçta gezilir; küçükse sola, büyükse sağa gidilir; $-1$ görülen ilk göze yeni eleman yazılır.

**Soru (hoca):** Aynı elemanlar olabilir mi, örneğin bir 15 daha gelirse ne olur? **Cevap:** Bu tercih edilen bir durum değildir; ağaçlarda genelde eşsiz (unique) elemanlar bulunur. Bir öğrenci eşitlik kontrolünü bu yüzden kaldırmadığını, aynı değer gelirse olduğu yere yazmanın ağacı bozmayacağını söyledi. Hoca bunun gerekli bir iş olmadığını ama dışarıdan kullanıcı hatasıyla aynı değer gelebileceği için bu konuda haklı olduğunu belirtti; yine de bu tür kurgularda aynı değerler özel durumlar dışında kullanılmaz.

> **Hocanın vurgusu:** Tek bir eleman eklemek kolay görünebilir. Ama size bir dizi verilip (örneğin 1, 3, 5, 7, 8, 12, 19) bunun dengeli bir ağaca yerleştirilmesi istendiğinde bir strateji geliştirip ona göre yerleştirmeniz beklenebilir. Pratik yapmak isteyenler bunu not etmeli.

> **Hocanın vurgusu:** İkili arama ağacı (binary search tree) ile ikili arama (binary search) birbirinden farklı kavramlardır; zaman zaman karıştırılır.

## 10. BST'den Silme

### 10.1 Durumlar

**Soru (hoca):** Ağaçtan düğüm silerken kaç farklı durumla karşılaşabiliriz? Öğrencilerin cevaplarıyla ekrana dört durum yazıldı (ekrandan, 02:20:00):

- **Case IV, not found:** Silinecek eleman ağaçta olmayabilir.
- **Case III, internal node (right, left child):** Silinecek düğüm iç düğümdür ve sağ ve sol çocukları vardır.
- **Case II, internal node with a single child (leaf node):** Silinecek düğümün tek çocuğu vardır ve o çocuk yapraktır.
- **Case I, leaf node:** Silinecek düğüm yapraktır.

Hoca durumların başta, ortada ya da sonda olma gibi konumlara göre değil, düğümlerin ağaçtaki adlandırmasına göre belirlenmesini istedi. "Kök" yerine "iç düğüm" denmesini önerdi.

Örnek ağaç (ekrandan, 02:20:00):

```text
          5
        /   \
       3     12
      / \   /  \
     2   4 8    17
               /
             16
```

### 10.2 Durum 1: yaprak düğüm

Bir öğrenci örnek olarak 2'yi seçti. 2 yapraktır; başka hiçbir şey yapmaya gerek yoktur. Dizi gösteriminde 2'nin bulunduğu göze $-1$ yazılır.

### 10.3 Durum 2: tek çocuklu iç düğüm

17'nin tek çocuğu 16'dır ve 16 yapraktır. 17 silinirken 16'nın değeri 17'nin yerine yazılır, 16'nın eski gözüne $-1$ yazılır.

**Soru (hoca):** 16 yerine 17'nin tek sağ çocuğu 18 olsaydı bir şey değişir miydi? **Cevap:** Değişmezdi; 18 de 17'nin yerine taşınırdı. Bir düğümün tek çocuğu varsa ve bu çocuk yapraksa, çocuğun değeri ebeveyne aktarılır ve çocuğun yerine $-1$ yazılır (ekrandan, 02:20:00).

**Soru:** 16'nın da çocuğu olsaydı, onu silerken çocuğunun çocuklarını ne yapacağız? **Cevap:** Durum 2 yalnız tek çocuğun yaprak olduğu durumdur. 16'nın çocuğu olursa koşul değişir; tek çocuk olması yetmez, o çocuğun da yaprak olması gerekir. Tahtaya "(leaf node)" notu eklendi.

### 10.4 Durum 3: tartışma ve örnekler

Hoca ağacı yeniden kurdu: 5 kökünde, 3 ve 12; 3'ün çocukları 2 ve 4; 8 silinerek 12'nin yalnız sağ çocuğu 17 bırakıldı, 17'nin sol çocuğu 16 (ekrandan, 02:35:00).

```text
        5
       / \
      3   12
     / \    \
    2   4    17
            /
          16
```

Burada 12 silinmek istendi. 12'nin tek çocuğu 17'dir ama 17 yaprak değildir. Öğrenciler birkaç öneri yaptı:

- Bir öğrenci 12'nin altındaki düğümleri (17 ve 16) gezip bir kuyruğa almayı, sonra sırayı bozmadan yeniden yerleştirmeyi önerdi.
- Bir öğrenci 12'nin yerine 17'yi, 17'nin yerine 16'yı koymayı önerdi. Hoca bunun sırayı bozduğunu gösterdi: 16, 17'nin sağ tarafında kalır, oysa 17'den küçük olduğu için solda olmalıdır.
- Bir öğrenci işaretçili yapıda 5'in sağ çocuğu olarak doğrudan 17'nin adresinin konmasını (bağlı listelerdeki gibi) önerdi. Hoca bunun da bu durumda doğru olmadığını söyledi.
- Bir öğrenci silinen düğümden aşağı inip sonra aşağıdan yukarı elemanları çıkarmayı önerdi ve bunu heapify'a benzetti. Hoca heap ağacındaki kuralın farklı olduğunu, heapify'ın ileride görüleceğini belirtti.
- Bir öğrenci inorder gezintinin sıralı sonuç verdiğini (2, 3, 4, 5, 12, 16, 17) ve 12'nin yerine inorder sırada ondan sonra gelen elemanın alınabileceğini önerdi.

Hoca son öneriyi doğru bir yaklaşım olarak kabul etti ve inorder sıradaki bir sonraki elemanı (inorder successor) buldu: 12'nin solunda bir şey yoktur; sağına gidilir, önce 17 vardır, 17'nin altına inilince 16'ya ulaşılır. 16, 12'nin yerine yazılır ve 16'nın eski yerine $-1$ yazılır. Ağaç kurala uymaya devam eder (ekrandan, 02:25:00 ve 02:35:00).

Sonra 12 yerine 5 silinmek istendi. Bir öğrenci 12'nin yeni kök olmasını, 12'nin yerine 17'nin, 17'nin yerine 16'nın gelmesini önerdi. Hoca bunun yine yanlış olduğunu gösterdi, çünkü 16, 17'nin sağında kalır. Başka bir öğrenci yapraklara bakmayı önerdi: 4 alınırsa sıra bozulmadan devam edilebilir. Hoca 5'in yerine gelebilecek en uygun adayın 4 olduğunu, böylece sağında büyüklerin, solunda küçüklerin kaldığını gösterdi. Hareket ettirilen düğümler ağacın dengesini de bozabilir; bu yüzden tek düğüm taşıyarak daha az maliyetli bir işlem mi yapılacağı, yoksa çok düğüm taşıyan bir çözüm mü üretileceği de değerlendirilmelidir.

Bir öğrenci, uygun yaprağı bulmak için yaprakları sırayla kontrol etmeyi (her yaprağın 3 ile 12 arasında olup olmadığına bakmayı) önerdi. Hoca bunun maliyetli olacağını, sol tarafın her zaman sağ taraftan küçük olduğu bilgisinden yararlanarak gezinmenin daha uygun olduğunu söyledi.

Son olarak sol alt ağaç daha derin olacak şekilde ağaç değiştirildi (ekrandan, 02:40:00):

```text
          8
        /   \
       6     12
      / \      \
     3   7      17
    / \        /
   1   4     16
```

**Soru (hoca):** 8 silinirse yerine hangi değer geçmeli? **Cevap:** Yalnız 7. Bir öğrenci kök silinirken yapılan işlemin "soldaki alt ağacın sağına, sağdaki alt ağacın soluna bakmak" olduğunu söyledi. Hoca durumu genelleştirmek istediğini, kökün özel bir durum olduğunu belirtti; örneğin 6 silinirse yerine 4'ün taşınması mantıklıdır.

Hoca genel çözümün akış diyagramını ve kodunu derste vermedi. Öğrencilerin silme işlemini hem işaretçili yapıyla (root left, root right) hem de $-1$'li dizi gösterimiyle tasarlayıp kodlamaları istendi; çünkü iki yaklaşım farklı bakış açıları kazandırır. Çözüm bir sonraki derste birlikte yapılacak.

> **Ek bilgi (derste anlatılmadı):** Derste kullanılan değerler genel bir kuralın örnekleridir. İki çocuklu bir düğüm silinirken yerine ya inorder successor (sağ alt ağacın en küçük, yani en soldaki elemanı) ya da inorder predecessor (sol alt ağacın en büyük, yani en sağdaki elemanı) konur. 12 yerine 16 successor'dır; 5 yerine 4, 8 yerine 7 ve 6 yerine 4 ise predecessor'dır. Taşınan elemanın kendi çocuğu varsa, onun silinmesi Durum 1 ya da Durum 2'ye indirgenir.

## 11. BST Karmaşıklıkları

Hoca BST işlemlerinin karmaşıklığını en iyi ve en kötü durum için yazdı (ekrandan, 02:40:00); ortalama durumu yazmadı.

| İşlem | En iyi durum | En kötü durum |
|---|---|---|
| Search | $O(\log n)$ | $O(n)$ |
| Insert | $O(\log n)$ | $O(n)$ |
| Delete | $O(\log n)$ | $O(n)$ |

Aradaki farkın nedeni ağacın diziliş şeklidir: dengeli ağaçta işlemler $O(\log n)$, dengesiz ağaçta $O(n)$ olur. Bellek karmaşıklığı (space complexity) en kötü durumda $O(n)$'dir.

> **Ek bilgi (derste anlatılmadı):** Derste "en iyi durum" olarak yazılan $O(\log n)$, aslında dengeli bir ağaçtaki en kötü durum maliyetidir. Kitaplarda genellikle ortalama durum $O(\log n)$, en kötü durum (çarpık ağaç) $O(n)$ olarak verilir; aranan eleman kökteyse arama $O(1)$'de biter.

## 12. Quiz 1 Sorusu: Görüntü Histogramı

Dersin sonunda hoca ilk quizdeki soruyu konuştu; ayrıntılı çözümün asistanlar tarafından yapılacağını belirtti (ekrandan, 02:45:00 ve 02:50:00). Soruda renk değerleri 0 ile $K$ arasında olan, yaklaşık $K/3$ farklı renk içeren, $N \times M$ boyutlu bir görüntünün histogramının bulunması isteniyordu ve bellek açısından verimli bir çözüm istendiği belirtilmişti.

### 12.1 İlk akla gelen çözüm

Her renk için bir sayaç tutan $K+1$ elemanlı bir dizi açılır ve her pikselde `counter[image[i][j]]++` yapılır. Örneğin 1, 5 ve 255 renkleri görüldükçe ilgili gözler bir artırılır. $K = 256$ iken bu bir sorun değildir. Ama renk uzayı büyüdüğünde (örneğin bir milyon renk) bir milyonluk dizi gerekir; belleği kısıtlı bir cihazda bu verimli değildir. Zaman karmaşıklığının çok düşük olması isteniyor ve bellek kısıtı yoksa bu çözüm iyidir ve birçok yerde kullanılır.

### 12.2 Bellek açısından verimli çözüm

Bir öğrencinin önerisiyle yalnız görülen renkler (renk, frekans) çiftleri olarak tutulur. Bu bir bağlı liste ya da tek tek büyütülen bir dizi olabilir; burada bağlı liste daha akıllıcadır. İlk görülen renk listeye frekansı 1 olarak eklenir. Aynı renk yeniden gelince frekansı artırılır. Yeni bir renk gelince listenin sonuna eklenir. Örneğin görüntünün tamamı tek renk olsaydı listede yalnız bir renk ve frekansı ($N \cdot M$) saklanırdı. Görüntüde yalnız 1 ve 255 renkleri varsa (örneğin 100 tane 1, 200 tane 255) toplam yalnız dört değer saklanır.

Algoritma iki iç içe `for` ve bir `while` döngüsünden oluşur:

```text
for i = 0 .. row-1
  for j = 0 .. column-1
    listede image[i][j] rengini while ile ara
      bulunursa: o rengin frekansını 1 artır, aramayı bitir
      bulunamazsa: (image[i][j], 1) çiftini listenin sonuna ekle
```

Kötü tasarımlardan biri, her renk için bütün görüntüyü baştan sona dolaşıp o renkten kaç tane olduğunu saymaktır (0 için bütün resim, 1 için bütün resim...). Matrisi baştan $K/3$ satırlık açmak da yalnız görülen renkleri tutmaktan daha az verimlidir. Hoca listedeki aramanın `for` ile $K/3$'e kadar gitmek yerine, renk bulununca duran bir `while` ile yapılmasının daha doğru olduğunu söyledi.

> **Hocanın vurgusu:** Soruda verilen kriterlere dikkat edin. Bellek karmaşıklığına önem verilmesi isteniyorsa büyük bir dizi açıp gözleri tek tek artırmak doğru bir çözüm değildir. Kısıtlı sürede verimli çözüm akla gelmezse kaba kuvvet (brute force) en kötü ihtimalle yapılabilir; ama doğru yolda düşünüldüğünü gösteren bir çözüm yapmaya çalışmak daha anlamlıdır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Kökü 5, sol çocuğu 15, sağ çocuğu 8 olan ve 15'in çocukları 7 ile 9 olan ağacı inorder, preorder ve postorder gezin.

> **Çözüm (derste verildi):** Inorder: 7, 15, 9, 5, 8. Preorder: 5, 15, 7, 9, 8. Postorder: 7, 9, 15, 8, 5.

**Soru 2** (ekrandan, 00:50:00): Bir ikili ağaç düğümü için `struct node` tanımlayın ve inorder, preorder, postorder gezintilerini özyinelemeli olarak yazın.

> **Çözüm (derste verildi):** Bölüm 4'teki kodlar. Üç fonksiyon da `if (root == NULL) return;` ile başlar; `printf` inorder'da iki çağrının arasında, preorder'da önce, postorder'da sonra yer alır.

**Soru 3** (ekrandan, 01:15:00): Bölüm 5.5'teki dört ağacın her biri full binary tree ve complete binary tree mi?

> **Çözüm (derste verildi):** Ağaç 1: FBT değil, CBT değil. Ağaç 2: FBT, CBT değil. Ağaç 3: FBT değil, CBT. Ağaç 4: FBT ve CBT.

**Soru 4** (ekrandan, 01:30:00): 8, 4, 12, 1, 6, 5 sırasıyla gelen elemanlarla bir ikili arama ağacı kurun. Ardından 3 gelip 1'in soluna yerleştirilirse kural bozulur mu?

> **Çözüm (derste verildi):** Ağaç Bölüm 7.2'deki gibidir. 3, 1'den büyük olduğu için 1'in sağına yerleşmelidir; soluna konursa BST kuralı bozulur.

**Soru 5** (derste sözlü, 01:30:59): 15, 8, 5, 3, 1 sırasıyla oluşturulmuş bir BST'de en kötü durum arama maliyeti nedir?

> **Çözüm (derste verildi):** Elemanlar büyükten küçüğe geldiği için ağaç sola çarpık olur ve arama $O(n)$'dir.

**Soru 6** (ekrandan, 01:40:00): Dizi ile tutulan bir ikili ağaçta indisler 0'dan başlarsa sol ve sağ çocuğun indisi nedir? 1'den başlarsa?

> **Çözüm (derste verildi):** 0 tabanlı: $2k+1$ ve $2k+2$. 1 tabanlı: $2k$ ve $2k+1$.

**Soru 7** (ekrandan, 02:05:00 ve 02:10:00): Dizi ile tutulan bir BST'de arama yapan algoritmanın akış diyagramını çizin ve Bölüm 8.2'deki ağaçta 8 ve 7 için izleyin.

> **Çözüm (derste verildi):** Akış diyagramı Bölüm 8.4'te. 8 için $I$: 0, 1, 3; 8 indis 3'te bulunur. 7 için $I$: 0, 1, 3, 7; $A[7] = -1$ olduğu için "Not found".

**Soru 8** (derste sözlü, 02:13:23): 1, 3, 5, 7, 8, 12, 19 dizisini dengeli bir ikili arama ağacına yerleştirin.

> **Çözüm (derste verilmedi):** Sıralı dizide ortadaki eleman köke konur ve sol ve sağ yarılar için aynı işlem özyinelemeli olarak tekrarlanır. Ortadaki 7 kök olur; sol yarı (1, 3, 5) için 3, sağ yarı (8, 12, 19) için 12 seçilir; yapraklar 1, 5, 8, 19 olur. Ortaya çıkan ağaç perfect binary tree'dir ve yüksekliği 2'dir; inorder gezinti diziyi sıralı olarak verir.

```text
          7
        /   \
       3     12
      / \   /  \
     1   5 8    19
```

**Soru 9** (ekrandan, 02:35:00 ve 02:40:00): Bölüm 10.4'teki ağaçlarda 12, 5, 8 ve 6 silinirse yerlerine hangi değerler gelmelidir? Silme işleminin akış diyagramını çizip hem işaretçili yapıyla hem de dizi gösterimiyle kodlayın.

> **Çözüm (kısmen derste verildi):** 12 yerine 16 (inorder successor), 5 yerine 4, 8 yerine 7, 6 yerine 4 gelir. Genel algoritma ve kod derste verilmedi, ödev olarak bırakıldı.

> **Çözüm (derste verilmedi):** Genel algoritma şöyledir: önce düğüm aranır, bulunamazsa Durum 4'tür. Yapraksa silinir ($-1$ yazılır). Tek çocuğu varsa, çocuğun bütün alt ağacı düğümün yerine bir düzey yukarı taşınır (işaretçili yapıda ebeveynin işaretçisi çocuğa bağlanır). İki çocuğu varsa sağ alt ağacın en soldaki elemanı (ya da sol alt ağacın en sağdaki elemanı) bulunur, değeri silinecek düğüme yazılır ve o eleman kendi yerinden yaprak ya da tek çocuk durumuna göre silinir. Dizi gösteriminde alt ağacı bir düzey yukarı taşımak birçok gözün yer değiştirmesini gerektirir; bu yüzden işaretçili gerçekleme daha basittir.

**Soru 10** (ekrandan, 02:45:00): Renk değerleri 0 ile $K$ arasında olan, yaklaşık $K/3$ farklı renk içeren $N \times M$ boyutlu bir görüntünün histogramını bellek açısından verimli şekilde bulun.

> **Çözüm (derste kabaca verildi):** $K+1$ boyutlu sayaç dizisi yerine yalnız görülen renkleri (renk, frekans) çiftleri olarak tutan bir liste kullanılır. Her piksel için listede `while` ile renk aranır; bulunursa frekansı artırılır, bulunmazsa sona eklenir. Bellek, görüntüdeki farklı renk sayısıyla orantılıdır.

## Dersin Toparlaması

Bu derste ağaç terminolojisi ve orman kavramı tekrar edildikten sonra ağaçların kullanım alanları tartışıldı. Hiyerarşik yapıyı kullanan üç gezinti (inorder, preorder, postorder) örnek bir ağaç üzerinde yapıldı ve özyinelemeli C kodları yazıldı. Ardından full, perfect, complete, balanced, degenerate ve skewed ikili ağaçlar tanımlandı ve örneklerle ayırt edildi. İkili arama ağacının kuralı, dizi ile gösterimi ($2k+1$, $2k+2$), arama algoritmasının akış diyagramı ve izlenmesi, ekleme işlemi ve silmenin dört durumu işlendi. Dengeli ağaçta işlemlerin $O(\log n)$, çarpık ağaçta $O(n)$ olduğu vurgulandı.

İki çocuklu düğüm silme durumunun genel algoritması öğrencilere bırakıldı; çözümü bir sonraki derste birlikte yapılacak. Özyineleme ve heap ağacı (heapify) ileriki derslerde ayrıntılı olarak ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
