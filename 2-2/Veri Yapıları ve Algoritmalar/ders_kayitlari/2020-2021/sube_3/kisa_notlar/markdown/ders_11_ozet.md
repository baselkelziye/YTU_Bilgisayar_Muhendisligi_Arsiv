# Ders 11 Çalışma Özeti

## Genel Konular

- Ağaç terminolojisinin tekrarı (ekrandan, 00:10:00)
  - Kök (root) düzey 0'dan başlar, her alt düzey bir artar. Çocuğu olmayan düğüme yaprak (leaf) denir.
  - İkili ağaçta her düğümün 0, 1 ya da 2 çocuğu olur; genel ağaçta ikiden fazla çocuk olabilir.
  - Ağaç doğrusal olmayan (non-linear) bir veri yapısıdır ve kapalı çevrim içermez; bu, onu çizgeden (graph) ayıran temel farktır.
  - Düğümleri bağlayan çizgilere kenar (edge) denir. Bir düğüm ve altındaki tüm düğümler bir alt ağaç (subtree) oluşturur.
- Orman (forest)
  - Birden fazla bağımsız ağacın oluşturduğu yapıdır; yalnız kökten oluşan tek düğümlü bir ağaç da ormanın parçası olabilir.
  - Makine öğrenmesindeki Random Forest, birden fazla karar ağacının kararını ortak bir noktada birleştirir.
- Ağaçların kullanım alanları (ekrandan, 00:25:00)
  - Dosya yönetimi (dizin yapısı), sıkıştırma algoritmaları (Huffman), veritabanları (B-tree vb.), derleyiciler (sözdizimi ağacı), öncelikli kuyruk (heap), yapay zeka (karar ağacı), coğrafi koordinatlar gibi çok boyutlu bilginin indekslenmesi.
  - Ağaç türleri: binary tree, binary search tree, AVL tree, B-tree, R-tree, interval tree, d-ary heap, heap tree.
- Ağaç gezintileri (traversal) (ekrandan, 00:35:00)
  - Düzey düzey (yukarıdan ya da aşağıdan, soldan sağa) gezinti mümkündür ama hiyerarşik yapıyı kullanmaz; elemanlar doğrusal bir yapıdaymış gibi sırayla gezilir.
  - Inorder: sol alt ağaç, düğüm, sağ alt ağaç.
  - Preorder: düğüm, sol alt ağaç, sağ alt ağaç.
  - Postorder: sol alt ağaç, sağ alt ağaç, düğüm.
- Gezintilerin özyinelemeli C kodu (ekrandan, 00:50:00)
  - `struct node` yapısı: `int data` ve sol/sağ çocuk için iki `struct node *` işaretçi.
  - Her fonksiyon `if (root == NULL) return;` durma koşuluyla başlar; yalnız `printf` satırının yeri değişir.
- İkili ağacın özel türleri (ekrandan, 01:10:00, 01:20:00, 01:30:00)
  - Full binary tree: her düğümün 0 ya da 2 çocuğu vardır.
  - Perfect binary tree: her iç düğümün 2 çocuğu vardır ve bütün yapraklar aynı düzeydedir.
  - Complete binary tree: düğümler sola yaslıdır; tek çocuklu düğümün çocuğu sol çocuk olmalıdır.
  - Balanced binary tree: sol ve sağ alt ağaçlardaki düzey farkı birden fazla değildir; dengesiz ağaçta arama $O(n)$'e kayar.
  - Degenerate (pathological) tree: her düğümün tek çocuğu vardır. Skewed tree: bütün düğümler sola (left-skewed) ya da sağa (right-skewed) yığılmıştır.
- İkili arama ağacı (BST)
  - Sol alt ağaçtaki tüm düğümler kökten küçük, sağ alt ağaçtakiler kökten büyüktür.
  - Örnek ekleme sırası 8, 4, 12, 1, 6, 5 (ekrandan, 01:30:00).
  - Arama maliyeti dengeli ağaçta $O(\log n)$, sıralı veriyle oluşan çarpık ağaçta $O(n)$.
- BST'nin dizi ile gösterimi ve arama algoritması (ekrandan, 01:40:00, 02:05:00)
  - İndis 0'dan başlarsa sol çocuk $2k+1$, sağ çocuk $2k+2$; 1'den başlarsa sol çocuk $2k$, sağ çocuk $2k+1$.
  - Boş gözler $-1$ ile işaretlenir. Döngü koşulu: `A[I] != -1 AND A[I] != X`.
  - Döngüden sonra `A[I] == -1` ise "not found", değilse bulunan indis `I` yazdırılır.
- BST'ye ekleme
  - Arama ile aynı yol izlenir; döngü koşulundan `A[I] != X` çıkarılır, ilk $-1$ görülen göze yeni eleman yazılır.
  - Ağaçlarda genelde tekrar eden eleman bulunmaz.
- BST'den silme durumları (ekrandan, 02:20:00, 02:35:00)
  - Durum 1: yaprak düğüm. Düğümün yerine $-1$ yazılır.
  - Durum 2: tek çocuklu iç düğüm (çocuk yaprak). Çocuğun değeri ebeveyne taşınır, çocuğun yerine $-1$ yazılır.
  - Durum 3: iki çocuklu (ya da çocuğu yaprak olmayan) iç düğüm. Silinen düğümün yerine sırayı bozmayacak bir değer getirilmelidir (örneklerde 12 yerine 16, 5 yerine 4, 8 yerine 7).
  - Durum 4: silinecek eleman ağaçta yoktur.
- BST karmaşıklıkları (ekrandan, 02:40:00)
  - Arama, ekleme, silme: en iyi durumda $O(\log n)$, en kötü durumda $O(n)$. En kötü durumda bellek $O(n)$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Özyinelemeli fonksiyonun iki kritik koşulu
  - Fonksiyon kendi kendini çağırmalıdır; kodun içinde kendi adı geçmiyorsa özyineleme yoktur.
  - Mutlaka bir durma koşulu olmalıdır; durma koşulunu belirlemek işin yarısıdır.
- Ağaç gezintileri için özyinelemeli yaklaşım
  - Gezinti problemini yinelemeli (iterative) çözmek oldukça karmaşıktır; bu tür yapılar özyinelemeli tasarıma daha uygundur.
- Dengeli ağaç kavramı
  - Dengeli ağaç her koşulda en kötü $\log n$ adımda işi bitirir; dengesiz ağaçta maliyet $n$'e kayar.
  - Verilen bir dizinin dengeli bir ağaca yerleştirilmesi istenirse bir strateji geliştirmek gerekir (örnek dizi: 1, 3, 5, 7, 8, 12, 19).
- Dizi gösteriminde indis başlangıcı
  - 0'dan ya da 1'den başlamak çocuk indislerinin formülünü değiştirir; uygulama buna göre yazılmalıdır.
  - Son yaprak düzeyinin bir altındaki gözler de $-1$ ile doldurulmalıdır; yoksa dizinin dışına çıkılabilir.
- İkili arama ağacı ile ikili arama (binary search) farklı kavramlardır.
- Complete binary tree için önemli olan değerlerin sırası değil düğümlerin konumudur; ağaç sola yaslı olmalıdır.
- Problemde verilen kısıtlara (örneğin bellek verimliliği) uygun çözüm üretilmelidir.

## Kısa Tekrar Notları

- Ağaç: kök, yaprak, düzey, alt ağaç, kenar; çevrim yoktur. Orman: birden fazla ağaç.
- Inorder: L-N-R, preorder: N-L-R, postorder: L-R-N.
- 5 kökünde, sol çocuk 15 (çocukları 7 ve 9), sağ çocuk 8 olan ağaçta: inorder 7, 15, 9, 5, 8; preorder 5, 15, 7, 9, 8; postorder 7, 9, 15, 8, 5.
- Full: 0 ya da 2 çocuk. Perfect: hepsi 2 çocuk ve yapraklar aynı düzeyde. Complete: sola yaslı.
- BST: sol < kök < sağ. Dengeli ağaçta arama $O(\log n)$, çarpık ağaçta $O(n)$.
- Dizide 0 tabanlı indiste çocuklar $2k+1$ ve $2k+2$; 1 tabanlıda $2k$ ve $2k+1$.
- Arama döngüsü: `A[I] != -1 AND A[I] != X`; küçükse sola, büyükse sağa.
- Ekleme: ilk $-1$ olan göze yaz.
- Silme: yaprak, tek çocuk, iki çocuk, bulunamadı olmak üzere dört durum.

## Detaylı Açıklamalar

- Ağaç yapısının en büyük avantajı, elemanlara sırayla değil atlayarak ulaşmayı sağlamasıdır. Bu sayede doğrusal yapılarda $O(n)$ olan işlemler $O(\log n)$'e, $O(n^2)$ olanlar $O(n \log n)$'e inebilir. Hoca bunu adres bulma benzetmesiyle anlattı: dünyadaki bir adrese ulaşmak için önce kıta, sonra ülke, şehir, ilçe, mahalle ve sokak seçilir. Her adımda olasılıkların büyük kısmı elenir. Bütün adresleri tek tek taramak gerekseydi milyarlarca kayda bakmak gerekirdi.
- Karar ağacında kökte en ayırt edici öznitelik bulunur. Her düğümde bir özniteliğe göre dallanılır ve ulaşılan yaprak, ağacın verdiği sınıf kararıdır.
- Gezinti fonksiyonlarında durma koşulu `root == NULL` olur; boş alt ağaca gelindiğinde fonksiyon geri döner. Inorder fonksiyonu önce sola en alta kadar iner, oradaki düğümü yazdırır, sonra sağ alt ağaca geçer ve çağrılar geri döndükçe üst düğümleri yazdırır. Preorder'da `printf` iki çağrıdan önce, postorder'da iki çağrıdan sonra yer alır. Düğüm yapısı gezinti türüne göre değişmez.
- Arama algoritmasının akış diyagramı (ekrandan, 02:05:00):

```text
START
  -> N, A[N], X oku
  -> I = 0
  -> döngü: A[I] != -1 AND A[I] != X ?
       evet: X < A[I] ?
               evet  -> I = 2I + 1
               hayır -> I = 2I + 2
             döngü başına dön
       hayır: A[I] == -1 ?
               evet  -> "Not found"
               hayır -> I yazdır
  -> STOP
```

- Örnek ağaçta (kök 15; 9 ve 21; 8, 12, 16, 27; 12'nin sol çocuğu 11; 27'nin sol çocuğu 25) 8 arandığında indisler 0, 1, 3 olur ve 8 indis 3'te bulunur. 7 arandığında 0, 1, 3, 7 indislerinden geçilir; `A[7] = -1` olduğu için "not found" yazdırılır (ekrandan, 02:10:00).
- Silmede Durum 3 için derste birkaç öneri tartışıldı. Silinen düğümün yerine alt düğümleri sırayla yukarı kaydırmak sırayı bozabilir. Bir öğrencinin önerisiyle inorder sıradaki bir sonraki eleman (inorder successor) kullanıldı: 12 silindiğinde yerine 16 gelir, 16'nın eski yerine $-1$ yazılır. 5 silinmek istendiğinde en uygun adayın 4 olduğu, 8 silindiğinde ise 7 olduğu gösterildi. Genel algoritmanın akış diyagramı ve kodu derste verilmedi, ödev olarak bırakıldı.
- Quiz 1 değerlendirmesinde (ekrandan, 02:45:00) $N \times M$ boyutlu, renkleri 0 ile $K$ arasında olan ve yaklaşık $K/3$ farklı renk içeren bir görüntünün histogramı soruldu. `counter[image[i][j]]++` çözümü hızlıdır ama $K+1$ boyutlu dizi gerektirir; bellek kısıtı varsa verimli değildir. Bellek açısından daha iyi çözüm, yalnız görülen renkleri (renk, frekans) çiftleri olarak tutan büyüyen bir liste ya da bağlı listedir: her piksel için listede `while` ile renk aranır, bulunursa frekans artırılır, bulunmazsa sona eklenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
