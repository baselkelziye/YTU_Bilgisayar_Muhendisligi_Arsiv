# Ders 17 Çalışma Özeti

## Genel Konular

- Öncelikli kuyruk (priority queue) kavramı
  - Normal kuyrukta (FIFO) sıraya ilk giren ilk hizmet alır. Öncelikli kuyrukta ise önceliği yüksek olan eleman, sıraya daha sonra girmiş olsa bile önce hizmet alır.
  - Günlük hayattan örnekler: bankada bankanın kendi müşterisine, maaş hesabı olana, yaşlı ya da hamile müşteriye öncelik verilmesi; eğlence parkında ek ücretle öncelikli sıra; uçağa binişte business class yolcularının önce binmesi.
  - Bilgisayardan örnekler: işletim sisteminde süreç (process) yönetimi ve kesme (interrupt) yönetimi; video konferans paketlerinin servis kalitesi (Quality of Service) gereği dosya indirme ya da e-posta paketlerinin önüne geçmesi.
  - Ağa bağlı ortak bir yazıcı, herkes eşit hizmet alıyorsa öncelikli kuyruk değil, sıradan bir kuyruktur.
- Öncelikli kuyruğun uygulama alanları (ekrandan, 00:20:00)
  - Process management and interrupt handling.
  - Dijkstra algoritması (en kısa yol algoritması; graf konusunda işlenecek).
  - Veri sıkıştırma: Huffman kodlama.
  - Bankacılık işlemlerindeki kuyruklar.
  - Uçak biniş kuyrukları (business class, economy class).
- Öncelikli kuyruğu gerçeklemek için kullanılan veri yapıları (ekrandan, 00:20:00)
  - Bağlı liste (linked list); çok boyutlu dizi de olabilir ama pek karşılaşılmaz.
  - Heap ağacı (binary heap).
  - İkili arama ağacı (binary search tree, BST).
- Öncelikli kuyruk işlemleri
  - Insert (ekleme), delete (çıkarma, normal kuyruktaki dequeue işlemine karşılık gelir) ve peek (en öncelikli elemanın değerini okuma; elemanı kuyruktan çıkarmaz).
- Binary heap ile öncelikli kuyruk
  - Heap bir dizide tutulur. Yeni eleman dizinin sonuna eklenir, sonra heapify ile yukarı doğru yerine taşınır.
  - Bir eleman çıkacağında o eleman dizinin son elemanıyla yer değiştirir, eleman sayısı bir azaltılır ve ağaç yeniden heapify edilir.
  - Peek kökteki elemanı okur: max heap'te en büyük, min heap'te en küçük değer köktedir.
  - Tahtada insert, heapify ve deleteRoot fonksiyonlarının C kodu yazıldı.
- Huffman kodlama ile öncelikli kuyruk ilişkisi
  - Karakter sıklıkları bulunur ve küçükten büyüğe sıralanır. En küçük iki sıklık toplanır, toplam sırayı bozmayacak yere yerleştirilir. Kökte toplam sıklık kalana kadar bu sürer.
  - Sola gidiş 0, sağa gidiş 1 sayılır. Sık kullanılan karakter kısa, seyrek kullanılan karakter uzun kod alır.
- Gerçeklemelerin karmaşıklık karşılaştırması
  - Bağlı liste (önceliğe göre sıralı): peek $O(1)$, insert $O(n)$, delete (baştan çıkarma) $O(1)$.
  - Binary heap: peek $O(1)$, insert $O(\log n)$, delete $O(\log n)$.
  - BST: tahtada peek $O(1)$, insert $O(\log n)$, delete $O(\log n)$ yazıldı (bkz. ders sonrası not).
- Vize sorularının çözümü
  - Bağlı liste ile dizi karşılaştırması, sıralı diziden dengeli ve dengesiz BST, işlemlere uygun veri yapısı seçimi, kuyruk ve yığıt kod izleme, BST'de arama yolu, heap'te silme karmaşıklığı, parantez dengesi kontrolünde yığıt, iç içe döngü karmaşıklığı, üçlü (ternary) min heap'te silme, sıralama algoritmalarını ara çıktıdan tanıma.
  - Kodlama soruları: bağlı listeyle saklanan seyrek (sparse) matriste tamamen sıfır olan sütunları bulma; yazıcı kuyruğunda yazdırma ve iki kuyrukla aradaki bir işi silme.
- Graflara giriş
  - Graf düğümlerden (vertex) ve kenarlardan (edge) oluşur: $G = \langle V, E \rangle$ (ekrandan, 02:30:00).
  - Kullanım alanları: yol bulma, haritalar, en kısa yol, minimum spanning tree, gezgin satıcı problemi, sosyal ağlar, bilgisayar ağlarında paket yönlendirme, moleküler ve fiziksel simülasyonlar.
  - Ağaç, kapalı döngü içermeyen ve kök düğümü olan özel bir graftır. Birden fazla ağaç bir orman (forest) oluşturur.
  - Yönsüz (undirected), yönlü (directed, digraph) ve ağırlıklı (weighted) graflar.
  - Gösterim: komşuluk matrisi (adjacency matrix) ve komşuluk listesi (adjacency list).

## Hocanın Özellikle Vurguladığı Kısımlar

- Peek ile delete farkı
  - Peek yalnız en öncelikli elemanın kim olduğunu söyler, onu kuyruktan çıkarmaz. En öncelikli eleman hizmet alıp kuyruktan ayrılacaksa delete işlemi uygulanmalı ve ardından heapify yapılmalıdır.
- Silmede son elemanla yer değiştirme
  - Heap'te silinecek eleman doğrudan çıkarılıp alt eleman yukarı çekilmez. Ağacın dengesinin bozulmaması için silinecek eleman dizinin son elemanıyla yer değiştirir, eleman sayısı azaltılır, sonra heapify yapılır.
- Aşağı doğru heapify
  - Aşağı inerken iki çocuğun büyüğü bulunur ve yukarı taşınır. Küçük çocuk yukarı çıkarılırsa heap kuralı bozulur.
- Neden heap tercih edilir
  - Bağlı listede insert $O(n)$ olduğu için, insert ve delete dengesi düşünüldüğünde öncelikli kuyruk gerçeklemelerinde genellikle heap ağacı tercih edilir.
- Dengeli BST kurma
  - Sıralı diziden dengeli ağaç kurarken köke dizinin ortadaki elemanı konur. Sonra sağ ve sol yarılarda aynı işlem tekrarlanır.
- Kodlama sorularında önce mantık
  - Sınavda hazır kabul edilen temel fonksiyonların (enQueue, deQueue, isEmpty) içini yazmakla vakit kaybedilmemeli. Önce algoritmanın mantığı doğru kurulmalıdır.
- Seyrek ve yoğun graflarda gösterim seçimi
  - Kenar sayısı azsa (sparse) komşuluk listesi, kenar sayısı çoksa (dense) komşuluk matrisi daha uygundur.

## Kısa Tekrar Notları

- Öncelikli kuyrukta öncelikli eleman, sıraya sonra girse de önce hizmet alır.
- İşlemler: insert, delete (dequeue), peek.
- Binary heap: peek $O(1)$, insert $O(\log n)$, delete $O(\log n)$.
- Sıralı bağlı liste: peek $O(1)$, delete $O(1)$, insert $O(n)$.
- Heap insert: sona ekle, yukarı doğru heapify.
- Heap delete: son elemanla yer değiştir, boyutu azalt, heapify.
- Dizide 0'dan başlayan indekslemede sol çocuk $2i+1$, sağ çocuk $2i+2$; tüm ağaç için heapify $i = size/2 - 1$'den 0'a kadar yapılır.
- Huffman: sıklıkları sırala, en küçük ikisini topla, sola 0, sağa 1.
- $N$ elemanlı heap'te sabit sayıda (örneğin 3) elemanı silmek $O(\log N)$'dir.
- Dizide ekleme ve silme kaydırma ister; bağlı listede bu iki işlem daha avantajlıdır.
- Grafı saklamak için komşuluk matrisi ya da komşuluk listesi kullanılır. Yönsüz grafta matris simetriktir.

## Detaylı Açıklamalar

- **Binary heap ile ekleme örneği (ekrandan, 00:35:00).** Max heap dizisi `9 3 5 1 4 2` olsun. 11 önceliğine sahip yeni bir eleman gelince dizinin sonuna, yani 5'in çocuğu olarak eklenir. 11, ebeveyni 5'ten büyük olduğu için yer değiştirir: `9 3 11 1 4 2 5`. Sonra ebeveyni 9'dan da büyük olduğu için yine yer değiştirir: `11 3 9 1 4 2 5`. Artık ilk hizmet alacak eleman 11'dir.
- **Binary heap ile silme örneği (ekrandan, 00:35:00).** Aynı ağaçta 3 önceliğine sahip eleman kuyruktan ayrılsın. 3, son eleman 5 ile yer değiştirir ve eleman sayısı bir azaltılır: `11 5 9 1 4 2`. 5 çocukları 1 ve 4'ten büyük olduğu için heapify sonrası yerinde kalır. Son elemanın yerine 0 gelmiş olsaydı, 0 iki çocuğun büyüğü olan 4 ile yer değiştirecekti.
- **Tahtadaki kod (ekrandan, 00:45:00 ve 01:00:00).** `insert` fonksiyonu kuyruk boşsa elemanı `array[0]`'a koyar. Değilse `array[size]`'a koyar, `size`'ı artırır ve `i = size/2 - 1`'den 0'a kadar `heapify(array, size, i)` çağırır. `heapify` sol ($2i+1$) ve sağ ($2i+2$) çocuktan büyük olanı bulur, gerekirse `swap` yapar ve kendini `largest` ile yeniden çağırır. `deleteRoot` ise `array[0]` ile `array[size-1]`'i yer değiştirir, `size`'ı azaltır ve aynı döngüyle heapify yapar.
  - Ders sonrası not: Tahtadaki `insert` her eklemede bütün ağacı yeniden heapify ettiği için bu kodun maliyeti büyük olasılıkla $O(n)$'dir. Tabloda yazılan $O(\log n)$, yalnız yeni elemanın ebeveynleri boyunca yukarı doğru yapılan heapify için geçerlidir.
- **Bağlı liste ile gerçekleme (ekrandan, 01:15:00).** Elemanlar (değer, öncelik) çiftleri olarak, en öncelikli eleman başta olacak şekilde sıralı tutulur. Baştaki elemanı okumak ve çıkarmak $O(1)$'dir. Yeni elemanın yerini bulmak için en kötü durumda bütün liste gezildiğinden insert $O(n)$'dir.
- **Huffman örneği (ekrandan, 01:05:00).** Dizgi `BCAADDDCCACACAC`. Sıklıklar: B=1, C=6, A=5, D=3. Sıralı hali: B=1, D=3, A=5, C=6. 1+3=4 (5'in önüne), 4+5=9 (6'dan sonra), 6+9=15. Ağaç: kök 15; solda C(6), sağda 9; 9'un solunda 4, sağında A(5); 4'ün solunda B(1), sağında D(3). Kodlar: C=`0`, A=`11`, B=`100`, D=`101`.
- **BST ile gerçekleme (ekrandan, 01:15:00).** Örnek ağaç 17 kökü, solda 15 (sağ çocuğu 16), sağda 28 (çocukları 20 ve 42). 45 eklenirken 17, 28 ve 42 üzerinden sağa inilir; maliyet ağacın yüksekliği kadardır.
  - Ders sonrası not: Ders sırasında 17 silinince yerine 15'in geleceği ve ardından 16'nın yukarı alınacağı konuşuldu. Standart yöntemde 17'nin yerine doğrudan sol alt ağacın en büyüğü (16) ya da sağ alt ağacın en küçüğü (20) gelir.
  - Ders sonrası not: BST'de en büyük eleman en sağdaki düğümdür. Ona işaretçi tutulmuyorsa peek $O(1)$ değil, ağaç yüksekliği kadar sürer. BST için yazılan $O(\log n)$ değerleri yalnız dengeli ağaçta geçerlidir; dengesiz ağaçta en kötü durum $O(n)$'dir.
- **Seyrek matris sorusu (ekrandan, 02:00:00).** Bağlı listede yalnız sıfırdan farklı hücrelerin satır, sütun ve değer bilgisi vardır. Çözüm: sütun sayısı kadar sayaç dizisi açılır, liste baştan sona gezilir ve her düğümün sütun sayacı bir artırılır. Sonunda sayacı 0 kalan sütunlar yazdırılır. Örnek matriste sonuç `0 3 4`'tür.
- **Yazıcı kuyruğu sorusu (ekrandan, 02:10:00).** Yazdırma fonksiyonu `isEmpty` ile kontrol eder, `deQueue` ile baştaki işi alır ve sayfa sayısı kadar dönen döngüde "sayfa basıldı" yazar. Silme fonksiyonu, aranan dosyaya kadar elemanları `deQueue` edip ikinci kuyruğa `enQueue` eder; aranan dosyayı ikinci kuyruğa koymaz, kalanları da aktarır. Sonra elemanlar ilk kuyruğa geri alınır ya da bundan sonra ikinci kuyruk aktif kuyruk sayılır. Dosya bulunamazsa uyarı verilir.
- **Graf gösterimleri (ekrandan, 02:30:00).** Komşuluk matrisinde düğümler satır ve sütunlara yazılır. İlişki varsa 1, yoksa 0 konur; yönsüz grafta $(A,B)$ ile $(B,A)$ birlikte 1 olur. Ağırlıklı grafta ilişki olmayan hücreye sonsuzu temsil eden çok büyük bir sayı ya da $-1$ konur. Komşuluk listesinde her düğüm için o düğüme bağlı düğümler bir bağlı listede tutulur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
