# Ders 6 Çalışma Özeti: Ağaçlar, İkili Ağaçlar, Ağaç Gezintileri ve İkili Arama Ağacı

## Genel Konular

- Ağaç veri yapısının tanımı
  - Ağaç, hiyerarşik yapıda birbirine bağlı, kapalı çevrim oluşturmayan, sonlu sayıda düğümden oluşan bir kümedir.
  - İkinci tanım: aralarında yönlü bağlantılar bulunan düğümler topluluğu; kendisine doğru kenar içermez, kök adı verilen özel bir düğümü vardır, kök dışındaki her düğüme tek bir kenar gelir ve kökten her düğüme giden yol tektir.
  - Kapalı çevrim oluşursa yapı artık ağaç değil, graf (dizge) olur.
  - Ağaçlar bilgisayar biliminde ters çizilir: kök tepede, yapraklar aşağıdadır.
- Gerçek hayattan ve bilgisayar biliminden ağaç örnekleri
  - Soy ağacı, organizasyon şeması, turnuva tabloları (tenis turnuvası ikili ağaçtır), kitap içindekiler tablosu.
  - Dosya sistemi (kökten klasörlere, alt klasörlere ve yaprak olan dosyalara), veritabanı indeksleri (B-tree, B+ tree, R-tree), derleyiciler (iç içe ifadelerin ayrıştırılması), oyunlarda sahne ve nesne ilişkileri.
  - Ağaç türleri: ikili ağaç, üçlü ağaç, köklü ağaç (her düğümün çocuk sayısı farklı olabilir), serbest ağaç (graf gibi görünen ama çevrimi olmayan, herhangi bir düğümü kök seçilebilen yapı).
- Temel kavramlar
  - Düğüm (node): veri ve diğer düğümlere bağlantı içeren yapı; C'de `struct` ile tanımlanır.
  - Kök (root), ebeveyn (parent), çocuk/evlat (child), yaprak (leaf), kardeş (sibling), ata (ancestor), torun (descendant), alt ağaç (subtree).
  - İç düğüm (internal node): çocuğu olan düğüm. Dış düğüm (external node): yaprak.
  - Derece (degree): bir düğümün doğrudan çocuk sayısı. Ağacın derecesi düğüm derecelerinin en büyüğüdür.
  - Yükseklik (height), derinlik (depth) ve seviye (level): derinlik kökten düğüme olan kenar sayısıdır, kökün derinliği 0'dır. Seviye $= \text{derinlik} + 1$, kökün seviyesi 1'dir.
  - $h$ yükseklikli (seviye sayısı $h$ olan) bir ikili ağaçta en çok $2^h - 1$ düğüm bulunur.
- Ağacın bellekte gösterimi
  - Bağlı gösterim: `data`, `left`, `right` alanlı `struct node`. Sol/sağ yerine çocuk/kardeş (child/sibling) işaretçisi tutulursa genel ağaç elde edilir.
  - Tablo (dizi) gösterimi: her satırda veri, sol evlat indisi, sağ evlat indisi; ayrıca kök indisi ve boş göz (free list) indisi tutulur.
  - Dizi tabanlı gösterim: $j$ indisli düğümün sol çocuğu $2j+1$, sağ çocuğu $2j+2$, ebeveyni $\lfloor (j-1)/2 \rfloor$ indisindedir. Dengesiz ağaçta bellek israfı çok büyür.
- İkili ağaçlar ve özel durumları
  - İkili ağaç: hiçbir düğümün ikiden fazla çocuğu yoktur. Öz yinelemeli tanım: ya boştur ya da bir kök ve iki bağımsız ikili alt ağaçtan (sol, sağ) oluşur.
  - Full binary tree: her düğümün 0 ya da 2 çocuğu vardır.
  - Complete binary tree: son seviye hariç bütün seviyeler tam doludur, son seviye soldan dolar.
  - Perfect binary tree: bütün iç düğümlerin iki çocuğu vardır ve bütün yapraklar aynı seviyededir; $2^h - 1$ düğümlüdür.
  - Balanced (dengeli) binary tree: $n$ düğümlü ağacın yüksekliği $\log n$ mertebesindedir.
  - Degenerated (pathological) binary tree: her düğümün tek çocuğu vardır, yapı linkli listeye döner.
- İkili ağaç işlemleri (C kodları slayttan)
  - `createTree`: tek düğümlük ağaç yaratır (`left` ve `right` NULL).
  - `visit`: düğümün verisini yazdırır.
  - `insert`: küçük değer sola, büyük değer sağa öz yinelemeli eklenir; eşit değer eklenmez.
  - `del`: silinecek düğüm aranır; 0 ya da 1 çocuklu düğümde çocuk yukarı bağlanır, 2 çocuklu düğümde sağ alt ağacın en küçüğü kopyalanır ve o düğüm silinir.
- Ağaç gezintileri (traversal)
  - Derinlik öncelikli: L (sola git), V (ziyaret et), R (sağa git) harflerinin altı dizilişinden anlamlı olan üçü kullanılır.
  - Preorder (kök önde, VLR), inorder (kök ortada, LVR), postorder (kök sonda, LRV).
  - Özyinelemesiz inorder: yığın (stack) ile yapılır.
  - Genişlik öncelikli (seviye sıralı) gezinti: kuyruk (queue) ile yapılır.
- İlave işlemler
  - Ağaç kopyalama (`copyTree`): postorder mantığıyla önce alt ağaçlar yaratılır, sonra veri kopyalanır.
  - İki ağacın eşitliği (`isEqualTree`): preorder mantığıyla önce kökler karşılaştırılır, sonra alt ağaçlar.
  - Çok çocuklu ağaçların ikili ağaç olarak gösterimi: ilk çocuk ve sonraki kardeş işaretçileriyle her ağaç iki işaretçiyle ifade edilir.
- İkili arama ağacı (Binary Search Tree, BST)
  - Her düğümün değeri sol alt ağacındaki bütün değerlerden büyük, sağ alt ağacındaki bütün değerlerden küçüktür; sol ve sağ alt ağaçlar da birer BST'dir.
  - Arama (`find`), ekleme, silme (yaprak, tek çocuk, iki çocuk durumları), `findMin` ve `findMax`.
  - Karmaşıklık: arama, ekleme, silme $O(h)$; en kötü durumda $O(n)$, rastgele eklemelerde ortalama $O(\log_2 n)$.
  - Dengeleme yöntemleri: AVL, splay tree, B-tree (2-3, 2-3-4), red-black tree.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ağacı ağaç yapan şey kapalı çevrim olmamasıdır.
  - Bir düğümün birden çok çocuğu olabilir, ama yapraktan köke doğru giderken her düğümün yalnız bir ebeveyni vardır. İkinci bir ebeveyne bağlantı çevrim yaratır.
- Boyut kavramlarından en önemlileri yükseklik ve seviyedir.
  - Karmaşıklık hesaplarında en çok bunlar kullanılır. Derinlik ile yükseklik arasındaki sıfırdan/birden başlama farkına "çok takılmayın" dedi.
- Dizi tabanlı gösterim seyrek ya da dengesiz ağaçta belleği israf eder.
  - Sürekli sağa eklenen 4 elemanlık bir ağaç için 15 gözlük dizi gerekir; en kötü durumda yer ihtiyacı üstel büyür. İşaretçili gösterim daha verimlidir.
- Dengesiz (dejenere) ağaç linkli listeye döner.
  - Arama $\log n$'den $n$'e çıkar. Ekleme sırası kötüyse (8, 7, 5, 3, 1 gibi) bu durum kendiliğinden oluşur.
- Gezinti türü yapılacak işe göre seçilir.
  - Önce işleyip sonra alt düğümlere gidilecekse preorder (ağaç eşitliği), önce alt düğümlerin tamamlanması gerekiyorsa postorder (ağaç kopyalama) kullanılır.
- Derinlik öncelikli gezinti yığınla, genişlik öncelikli gezinti kuyrukla yapılır.
  - Bu ilişki ileride graflardaki DFS ve BFS'de yeniden kullanılacaktır.
- BST'de iki çocuklu düğüm silinirken sağ alt ağacın en küçüğü ya da sol alt ağacın en büyüğü taşınır.
  - Böylece küçüklük/büyüklük düzeni bozulmaz. Uygulamalarda genellikle sağ alt ağacın en küçüğü tercih edilir.
- AVL ve red-black ağaçlarına mutlaka bakın.
  - Ders kapsamına girmiyor, ama dengeleme mantığı buradaki temel üzerine kurulur.

## Kısa Tekrar Notları

- Ağaç: çevrimsiz, hiyerarşik, sonlu düğüm kümesi; tek kök, kökten her düğüme tek yol.
- Yaprak: çocuğu olmayan düğüm. Kök: atası olmayan düğüm.
- Derece: çocuk sayısı; ağacın derecesi en büyük düğüm derecesidir.
- Derinlik kökten kenar sayısıdır (kök 0); seviye = derinlik + 1 (kök 1).
- $h$ seviyeli ikili ağaçta en çok $2^h - 1$ düğüm vardır.
- Dizi gösterimi: sol $2j+1$, sağ $2j+2$, ebeveyn $\lfloor (j-1)/2 \rfloor$.
- Full: 0 ya da 2 çocuk. Complete: son seviye hariç dolu, son seviye soldan. Perfect: tamamen dolu.
- Preorder VLR, inorder LVR, postorder LRV.
- 60-20-10-40-30-50-70 ağacı: preorder 60, 20, 10, 40, 30, 50, 70; inorder 10, 20, 30, 40, 50, 60, 70; postorder 10, 30, 50, 40, 20, 70, 60.
- Özyinelemesiz inorder için yığın, seviye sıralı gezinti için kuyruk.
- Kopyalama postorder, eşitlik kontrolü preorder.
- Her ağaç ilk çocuk + sonraki kardeş işaretçileriyle ikili ağaç gibi tutulabilir.
- BST: sol < kök < sağ; eşit değer yeniden eklenmez.
- BST silme: yaprak doğrudan silinir; tek çocuk ataya bağlanır; iki çocukta sağ alt ağacın en küçüğü kopyalanıp o düğüm silinir.
- `findMin` en sola, `findMax` en sağa gider.
- BST işlemleri $O(h)$: en kötü $O(n)$, ortalama $O(\log n)$.

## Detaylı Açıklamalar

### Ağacın tanımı ve kavramları

Ağaç, düğümlerin hiyerarşik olarak birbirine bağlandığı ve hiçbir bağlantının kapalı bir halka oluşturmadığı sonlu bir yapıdır. Kök dışındaki her düğüme tam bir kenar gelir. Bu yüzden kökten herhangi bir düğüme giden yol tektir. Hoca bunu bir dil ailesi ağacı üzerinden anlattı: yapraklardan biri başka bir dala da bağlanırsa çevrim oluşur ve yapı ağaç olmaktan çıkar. Ağaçta bir düğümün çocuk sayısı serbesttir, ebeveyn sayısı ise en çok birdir.

Slayttaki örnek ağaçta (ekrandan, 00:30:00) A kök, A'nın çocukları B ve C, C'nin çocukları D ve E, D'nin çocukları F ve G, G'nin çocuğu H'dir. Burada A, C, D ve G ebeveyndir; B, E, F ve H yapraktır. D hem C'nin çocuğu hem de F ile G'nin ebeveynidir. G'nin derecesi 1, C'nin derecesi 2'dir. D'den yukarı çıkıldığında C ve A atalardır, aşağı inildiğinde G ve H torunlardır. D'den başlayıp F, G, H'yi içeren parça bir alt ağaçtır.

Slaytta yükseklik "kök ile yapraklar arasındaki en uzun yolun kenar sayısı" olarak tanımlanmış, ama "kökün (çocuğu varsa) yüksekliği 1'dir" notu da düşülmüştür. En çok düğüm sayısı formülü $2^h - 1$ bu ikinci sayımla, yani $h$ seviye sayısıyken doğrudur. Derinlik kökten düğüme olan kenar sayısıdır, kökün derinliği 0'dır. Seviye derinliğin bir fazlasıdır (ekrandan, 00:30:00). Hoca ayrıca başka bir kaynaktan aldığı bir şekille kökün derinliğinin 0 ve yüksekliğinin 3, en derindeki yaprağın ise derinliğinin 3 ve yüksekliğinin 0 olduğunu gösterdi: bu iki değer en üstte ve en altta birbirini tümler.

- **Ders sonrası not:** Yükseklik tanımı kaynaklara göre değişir. Kenar sayısıyla ölçülen yükseklik $h$ ise ikili ağaçta en çok $2^{h+1} - 1$ düğüm olur. $2^h - 1$ formülü $h$ seviye sayısı olduğunda geçerlidir. Hoca üçlü ağaç için "$3^{h-1}$ ... eksi iki" gibi bir ifade kullandı; $h$ seviyeli üçlü ağaçta en çok düğüm sayısı doğrusu $\frac{3^h - 1}{2}$'dir.

### Ağacın gösterimi

Bağlı gösterimde her düğüm bir `struct` kaydıdır: veri ve sol/sağ çocuk işaretçileri. Slayttaki kod (ekrandan, 01:25:00):

```c
typedef struct node *tree;
typedef struct node{
        char data;
        tree left, right;
}node;

tree createTree(char data){
        tree T = (tree)malloc(sizeof(tree));
        T->data = data;
        T->left = NULL;
        T->right = NULL;
        return T;
}

void visit(tree t){
        printf("%c\n", t->data);
}
```

- **Ders sonrası not:** `malloc(sizeof(tree))` yalnız bir işaretçi boyutu kadar yer ayırır, düğümün tamamına yetmez. Doğrusu `malloc(sizeof(node))` ya da `malloc(sizeof(*T))` olmalıdır. Aynı hata `copyTree` kodunda da vardır. Hoca bellek kontrolünü (NULL kontrolü) kısa olsun diye yazmadığını söyledi.

Tablo gösteriminde dizinin her gözü veri, sol evlat indisi ve sağ evlat indisi tutar. Ayrıca kökün indisi ve ilk boş gözün indisi (free list başı) saklanır (ekrandan, 00:45:00). Slayttaki örnekte (ekrandan, 00:50:00) kök 0 indisindeki Jane'dir; çocukları 1'deki Bob ve 2'deki Tom'dur. Bob'un çocukları 3'teki Alan ve 4'teki Ellen, Tom'un sol çocuğu 5'teki Nancy'dir; sağ çocuğu yoktur (-1). Mary eklenince ilk boş göz olan 6'ya yazılır ve Nancy'nin sol evladı 6 yapılır. Ellen silinince 4. göz boşaltılır, sağ evlat alanına bir sonraki boş göz (7) yazılır ve boş göz göstergesi 4 olur. Böylece boş gözler kendi aralarında bir liste oluşturur.

- **Ders sonrası not:** Ellen silindikten sonra Bob'un sağ evlat alanı da -1 yapılmalıdır. Slayttaki tabloda bu alan hâlâ 4 görünüyor (ekrandan, 00:50:00).

Dizi tabanlı gösterimde düğümler seviye sırasıyla yerleştirilir: $j$ indisli düğümün sol çocuğu $2j+1$, sağ çocuğu $2j+2$, ebeveyni $\lfloor (j-1)/2 \rfloor$ indisindedir. Ağaç tam doluysa boşluk olmaz. Ama 1, 3, 7 gibi yalnız sağa ilerleyen bir ağaçta 7 gözün 4'ü boş kalır (ekrandan, 00:55:00). P, G, R, B, H, V, K örneğinde 15 gözlük dizi gerekir. En kötü durumda (hep sağ çocuk) $n$ eleman için $2^n - 1$ göz ayrılır, bu da üstel bir bellek israfıdır.

### İkili ağacın özel durumları

Slayttaki full binary tree örneğinde (ekrandan, 01:15:00) 18'in çocukları 15 ve 20, 15'in çocukları 40 ve 50, 40'ın çocukları 30 ve 50'dir; tek çocuklu düğüm yoktur. Complete örneğinde 18; 15 ve 30; 40, 50, 100, 40 seviyeleri doludur, son seviyede 8, 7 (40'ın çocukları) ve 9 (50'nin sol çocuğu) soldan dolmuştur. 50'nin tek çocuğu olduğu için bu ağaç full değildir. Perfect örneğinde (ekrandan, 01:20:00) 18; 15, 30; 40, 50, 100, 40 vardır: her iç düğümün iki çocuğu vardır ve yapraklar aynı seviyededir. Bu ağaç hem full hem complete'tir.

- **Ders sonrası not:** Hoca "bütün full binary tree'ler complete binary tree'dir" dedi; bu doğru değildir. Slayttaki full örneğinde 20'nin çocuğu yokken 4. seviyede 30 ve 50 vardır; 3. seviye tam dolu olmadığı için bu ağaç complete değildir. Doğru olan, her perfect ağacın hem full hem complete olmasıdır.
- **Ders sonrası not:** Hoca dengeyi önce "sol ve sağ alt ağaçların yükseklik farkı 2'den fazla değilse" diye tanımladı, hemen ardından "fark 1 olacak, 2 olduğunda denge bozulur" diye düzeltti. AVL anlamındaki dengede fark en çok 1'dir.

### İkili ağaçta ekleme ve silme

Ekleme kodu (ekrandan, 01:30:00) boş ağaçta yeni düğüm yaratır, küçük değeri sola, büyük değeri sağa öz yinelemeli ekler, eşit değerde bir şey yapmaz:

```c
tree insert(tree node, char data){
       if (node == NULL) return createTree(data);

       if(data < node->data)
              node->left = insert(node->left, data);
       else if (data > node->data)
              node->right = insert(node->right, data);

       return node;
}
```

Derste 8, 5, 7, 9, 6 sırasıyla eklendi: 8 kök, 5 sol çocuk, 7 5'in sağ çocuğu, 9 8'in sağ çocuğu, 6 da 7'nin sol çocuğu oldu. Sonra 3 (5'in solu) ve 1 (3'ün solu) eklendi.

Silme kodu (ekrandan, 01:35:00) önce düğümü arar. 0 ya da 1 çocuklu düğümde boş olmayan çocuğu (ya da NULL) döndürüp düğümü `free` eder. 2 çocuklu düğümde sağ alt ağacın en küçük düğümünü (`minValueNode`) bulur, verisini kopyalar ve o veriyi sağ alt ağaçtan öz yinelemeli olarak siler. Derste bu ağaçtan 5 silindi: sağ alt ağacın en küçüğü 6'dır, 6 kopyalanır ve eski 6 silinir. Sonuç preorder sırasıyla 8, 6, 3, 1, 7, 9'dur (python ile doğrulandı).

### Gezintiler

Hoca L, V, R'nin altı dizilişini (LVR, LRV, VLR, VRL, RVL, RLV) ele aldı ve sağdan başlayanların, soldan başlayanların aynası olduğu için gereksiz olduğunu söyledi (ekrandan, 01:40:00). Geriye üç gezinti kalır:

```c
void preTraverse(tree t){
 if (t==NULL) return;
 visit(t);
 preTraverse(t->left);
 preTraverse(t->right);
}
```

(ekrandan, 01:50:00). Inorder ve postorder sürümlerinde `visit` çağrısı sırasıyla ortaya ve sona taşınır. 60 kökünde, 20 (çocukları 10 ve 40, 40'ın çocukları 30 ve 50) ve 70 çocuklu ağaçta (ekrandan, 01:45:00 ve 01:55:00) sıralar şöyledir: preorder 60, 20, 10, 40, 30, 50, 70; inorder 10, 20, 30, 40, 50, 60, 70; postorder 10, 30, 50, 40, 20, 70, 60.

Özyinelemesiz inorder algoritması (ekrandan, 02:00:00):

```text
1. current = root
2. while (current != NULL)
   2.1 push(current)
   2.2 current = current->left
3. while (current == NULL && !isEmpty())
   3.1 x = pop()
   3.2 print(x)
   3.3 current = x->right
   (3. adımdan sonra 2. adıma dönülür)
4. if (current == NULL && isEmpty()) success
```

Hoca slaytta 2. adıma geri dönüşün ("go to 2") eksik olduğunu belirtti.

Seviye sıralı gezintide kök kuyruğa konur; kuyruktan alınan her düğüm işlenir ve çocukları soldan sağa kuyruğa eklenir. Derste F kökünde (F'nin çocukları C ve J, C'nin çocukları A ve D, J'nin çocukları H ve K, H'nin çocuğu I) sıra F, C, J, A, D, H, K, I çıktı.

### İlave işlemler ve genel ağaçlar

`copyTree` (ekrandan, 02:05:00) önce sol ve sağ alt ağaçları kopyalar, en sonda veriyi kopyalar. Bu bir postorder kullanımıdır: veriyi kopyalamadan önce düğümlerin yaratılmış olması gerekir. `isEqualTree` (ekrandan, 02:20:00) iki ağaç da boşsa ya da ikisi de doluysa, kök verileri eşitse ve sol ve sağ alt ağaçlar öz yinelemeli olarak eşitse doğru döndürür. Bu bir preorder kullanımıdır.

Çok çocuklu her ağaç, her düğümde "ilk çocuk" ve "sonraki kardeş" işaretçileri tutularak ikili ağaç gibi gösterilebilir. Hocanın elle çizdiği örnekte V0 kökünün ilk çocuğu V1'dir; V1'den kardeş işaretçileriyle V2, V3, V4'e gidilir; V1'in ilk çocuğu V5, V5'in kardeşi V6'dır; V3'ün ilk çocuğu V7'dir. <!-- BELİRSİZ: Elle çizilen V0-V10 örneğinin ve Wikipedia'dan alınan A-Q harfli çok çocuklu ağacın tam şekli altyazıdan net çıkmıyor; ilgili anın karesi yok. -->

### İkili arama ağacı

BST tanımı slayttadır (ekrandan, 02:25:00). Harf sırasına göre isimlerle kurulan örnekte kökteki isim K harfiyle başlar; solunda B, onun solunda A harfli isim; sağında S, onun solunda M, sağında T harfli isim vardır. Sayısal örnekte 21 kökünün solunda 3 (çocukları 2 ve 8, 8'in çocukları 5 ve 13), sağında 34 (sağ çocuğu 55) vardır. Eşit değerler aynı düğümde tutulur; gerekiyorsa düğüme bir sayaç alanı eklenebilir.

Arama kodu (ekrandan, 02:30:00):

```c
tree find(tree root, char data){
   if (root->data > data)
      return find(root->left, data);
   else if (root->data < data)
      return find(root->right, data);
   else
      return root; //ya köke eşit ya da null
}
```

- **Ders sonrası not:** Kod, `root` NULL olduğunda `root->data` erişimiyle çöker. Hocanın "bulamazsa NULL döner" dediği davranış için başa `if (root == NULL) return NULL;` eklenmelidir.

`findMin` ve `findMax` (ekrandan, 02:40:00) sırasıyla gidilebildiği kadar sola ve sağa iner. BST silmede üç durum vardır (ekrandan, 02:35:00): yaprak doğrudan silinir (94 kökündeki ağaçtan 5'in silinmesi); tek çocuklu düğümün çocuğu ataya bağlanır (24'ün silinmesinde 11, 10'a bağlanır; 11'in silinmesinde 17, 24'e bağlanır); iki çocuklu düğümde sağ alt ağacın en küçüğü kopyalanıp o düğüm silinir (10 silinince yerine 11 gelir, 17 de 24'e bağlanır).

Yükseklik açısından $N$ elemanlı bir BST $N$ yüksekliğe kadar çıkabilir; ekleme ve silmeler rastgele olursa ortalama yükseklik $O(\log_2 N)$ olur (ekrandan, 02:45:00). Arama, ekleme ve silme $O(h)$'dir; en kötü durum $O(n)$'dir. Dengelemek için AVL (yükseklik farkı 2 olunca rotasyon), splay tree, B-tree (2-3, 2-3-4) ve red-black tree kullanılır. Hoca AVL ağacında yüksekliğin en kötü durumda yaklaşık $1.44 \log n$ ile sınırlı kaldığını söyledi.

- **Ders sonrası not:** Hoca AVL'nin zayıf yanının silme olduğunu ve en kötü durumda $O(n)$ sürdüğünü söyledi. Doğrusu AVL'de silme de $O(\log n)$'dir; yalnız silmeden sonra köke kadar birden çok rotasyon gerekebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
