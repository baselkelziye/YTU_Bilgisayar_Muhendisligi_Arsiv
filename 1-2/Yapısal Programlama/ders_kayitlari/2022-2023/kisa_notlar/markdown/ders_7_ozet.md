# Ders 7 Çalışma Özeti

## Genel Konular

- Dönem tekrarı için iki kapsamlı örnek
  - Ders, dönem boyunca görülen konuları (yapılar, diziler, sıralama, işaretçiler, dinamik bellek, bağlı listeler, parametre geçişi) bir arada kullanan iki örnek üzerinden yapılan bir genel tekrardır.
  - Birinci örnek: Kruskal algoritmasıyla en küçük kapsayan ağaç (Minimum Spanning Tree, MST) bulma. İkinci örnek: tek yönlü bağlı listede başa, sona, sıralı araya ekleme ve silme.
- Kruskal algoritmasının adımları (ekrandan, 00:25:00)
  - Grafın tanımlanması: 5 düğümlü örnek graf için 5 x 5 komşuluk matrisi.
  - Kenar listesinin (edge list) çıkarılması: her kenar için kaynak (s), hedef (d) ve ağırlık (w).
  - Kenar listesinin ağırlığa göre sıralanması.
  - Kenarların sıralı listeden, çevrim (cycle) oluşturmadan ağaca eklenmesi.
- Örnek graf ve MST maliyeti (ekrandan, 00:15:00)
  - Düğümler A, B, C, D, E (kodda 0, 1, 2, 3, 4). Kenarlar: A-B 1, B-C 3, C-D 4, D-E 2, A-E 5, A-C 7, A-D 10.
  - Seçilen kenarlar 1, 2, 3, 4; MST maliyeti $1+2+3+4=10$. 5, 7 ve 10 ağırlıklı kenarlar çevrim oluşturduğu için alınmaz.
- Kenar listesini tutmak için veri yapısı seçimi
  - Üç sütunlu bir matris ya da üç ayrı dizi (kaynak, hedef, maliyet) kullanılabilir; ama değişken adlarıyla uğraşmak zorlaşır.
  - En uygun çözüm bir yapı (struct) dizisidir: `EDGE` yapısı `s, d, w` alanlarını, `EdgeList` yapısı `EDGE data[MAX]` dizisini ve kullanılan eleman sayısı `n`'i tutar (ekrandan, 00:35:00).
- Ayrık küme (disjoint set) veri yapısı
  - Kesişimi boş olan kümeler. Başlangıçta $n$ elemanın her biri kendi kümesindedir; `set[i] = i`.
  - İki temel işlem: find (bir elemanın küme numarasını bulma; derste `getSet`) ve union (iki kümeyi birleştirme; derste `unifyNodes`).
  - Kruskal'da bir kenar eklenmeden önce uç düğümlerinin kümelerine bakılır. Kümeler farklıysa kenar eklenir ve kümeler birleştirilir; aynıysa kenar çevrim oluşturacağı için atlanır.
  - Dizi ile gerçeklemede union işlemi $O(n)$'dir, çünkü birleştirilen kümenin bütün elemanlarının numarası güncellenmelidir. Ağaç ile gerçekleme bundan daha verimlidir.
- Komşuluk matrisinden kenar listesi çıkarma
  - Matris simetrik olduğu için yalnız köşegenin altı (ya da üstü) gezilir: `for(i=1;i<N;i++) for(j=0;j<i;j++)`. Sıfırdan farklı her eleman bir kenardır (ekrandan, 01:15:00).
- Kabarcık sıralaması ile yapı dizisini sıralama
  - Yapılar ağırlık alanına göre karşılaştırılır, `EDGE temp` ile bütün yapı takas edilir (ekrandan, 00:45:00).
- Algoritmanın erken bitirilmesi
  - $n$ düğümlü bir grafın kapsayan ağacında $n-1$ kenar vardır. Bu sayıya ulaşınca bütün kenar listesini gezmeye gerek kalmaz; `for` döngüsü `while` döngüsüne çevrilir.
  - Tam grafta en fazla $\frac{n(n-1)}{2}$ kenar olabilir. Örneğin 10 düğümde 45 kenar varken MST için yalnız 9 kenar gerekir.
- Bağlı liste işlemleri (ekrandan, 01:40:00 - 02:15:00)
  - `createNode`: `malloc(sizeof(NODE))` ile düğüm açar, veriyi yazar, düğümü döndürür.
  - `addFront`: yeni düğümün `next`'i eski baş olur, baş işaretçisi yeni düğüme geçer.
  - `addLast`: liste boşsa başa ekler; değilse son düğüme kadar gidip `tmp->next = newNode` yapar.
  - `insertNode`: veriyi sıralı konuma yerleştirir. Önce `newNode->next = tmp->next`, sonra `tmp->next = newNode`.
  - `deleteNode`: aranan veri baştaysa baş güncellenir; değilse önceki düğüm bulunup `current->next = current->next->next` yapılır ve aradaki düğüm `free` edilir.
  - `traverseList` döngüyle, `traverseList2` özyinelemeyle listeyi yazdırır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Karşılaştırmada `==` yerine `=` yazmak
  - Hem `unifyNodes` içindeki `if(set[i] = set2)` hem de `addLast` içindeki `if(*head = NULL)` hataları derste programın yanlış çalışmasına yol açtı. Bu tür hatayı derleyici yakalamaz; çıktı yanlış olur.
- Union işleminin tek satırla yapılamayacağı
  - Yalnız iki elemanın numarasını eşitlemek yetmez; önceden aynı kümeye girmiş elemanlar geride kalır. Bu yüzden dizinin tamamı gezilip `set[i] == set2` olan her eleman `set1` yapılır.
- Bağlı listede bağlantı güncelleme sırası
  - Araya eklemede önce `newNode->next = tmp->next`, sonra `tmp->next = newNode` yazılır. Ters sırada sonraki düğümün adresi kaybolur.
  - Silmede önce bağlantı kurulur (`current->next = current->next->next`), sonra düğüm `free` edilir. Önce `free` yapılırsa serbest bırakılmış düğümün `next`'ine erişilmiş olur.
- Başı değiştiren fonksiyonlarda çift işaretçi
  - `addFront`, `addLast`, `insertNode` ve `deleteNode` başı değiştirebileceği için `NODE **head` alır ve `&head` ile çağrılır. Tek işaretçi kullanılacaksa yeni baş `return` edilmelidir.
  - Yalnız gezen `traverseList` ise `NODE *head` alır; fonksiyon içinde `head`'i ilerletmek `main`'deki `head`'i değiştirmez, ayrı bir `tmp` gerekmez.
- Operatör önceliği: `(*head)->data`
  - `->` operatörünün önceliği `*` operatöründen yüksektir; bu yüzden önce `*head` paranteze alınır.
- Ekleme fonksiyonlarını ayrı yazmak
  - Başa, sona ve araya ekleme ayrı fonksiyonlar olmalıdır. Yığın (stack) ve kuyruk (queue) gibi yapılarda araya ekleme yoktur. Ortak iş için bir sarmalayıcı (wrapper) fonksiyon ve fonksiyon işaretçisi kullanılabilir.

## Kısa Tekrar Notları

- Kruskal: kenarları ağırlığa göre sırala, küçükten büyüğe ekle, çevrim oluşturanı atla, $n-1$ kenarda dur.
- Çevrim kontrolü ayrık küme ile yapılır: `getSet(set, s) != getSet(set, d)` ise kenar eklenir ve kümeler birleştirilir.
- Dizi tabanlı union $O(n)$'dir.
- Örnek grafın MST'si: (1,0,1), (4,3,2), (2,1,3), (3,2,4); maliyet 10.
- Simetrik komşuluk matrisinde yalnız alt üçgeni gezmek yeterlidir.
- Kabarcık sıralamasında iç döngü `j < n-1` olmalıdır; yoksa `j+1` dizinin dışına taşar.
- Bağlı listede ikili arama doğrudan uygulanamaz, çünkü ortadaki düğüme doğrudan erişilemez.
- Çift işaretçi: başı değiştiren fonksiyonlarda `NODE **head`.
- Silmede bağlantıyı önce kur, sonra `free` et.

## Detaylı Açıklamalar

- **Kruskal programının yapısı.** Örnek kodda graf, kenar listesi ve MST listesi kodu kısa tutmak için global tanımlandı; hoca bunun önerilen bir tarz olmadığını, parametre geçişiyle de yazılabileceğini söyledi. Graf `int Graph[MAX][MAX]` matrisinde (`#define MAX 15`) tutulur ve `main` içinde elle doldurulur (ekrandan, 00:35:00). Gerçek uygulamada graf kullanıcıdan ya da dosyadan okunur.
- **Kenar listesinin çıkarılması.** `myKruskal(int N)` fonksiyonu matrisin alt üçgenini gezer, sıfırdan farklı her `Graph[i][j]` için `eList.data[eList.n]` elemanına `s = i`, `d = j`, `w = Graph[i][j]` yazar ve `eList.n`'i artırır (ekrandan, 01:15:00). Örnek grafta 7 kenar çıkar.
- **Sıralama ve yazdırma.** `sort()` kabarcık sıralamasıyla kenarları `w` alanına göre sıralar. `printList` bir `EdgeList` işaretçisi ve bir başlık metni alır; her kenarı yazdırırken toplam maliyeti de hesaplar. Böylece aynı fonksiyon hem kenar listesini ("Before Sorting", "After Sorting") hem MST listesini yazdırır.
- **Ayrık küme ile çevrim kontrolü.** `set` dizisinde her düğüm önce kendi kümesindedir. Sıralı listedeki her kenar için `set1 = getSet(set, s)` ve `set2 = getSet(set, d)` bulunur. Farklıysa kenar `MSTList`'e kopyalanır, `MSTList.n` artırılır ve `unifyNodes(set, set1, set2)` ile `set2` numaralı kümenin bütün elemanları `set1` numarasına geçirilir (ekrandan, 01:20:00). Derste tahtada örnek: `[0,1,2,3,4]` dizisinde önce 0 ile 3 birleştirilince `[0,1,2,0,4]`, sonra 2 ile 3 birleştirilince 3'ün kümesi 0 olduğu için 0 numaralı bütün elemanlar 2 olur: `[2,1,2,2,4]` (ekrandan, 01:10:00 ve 01:25:00).
- **Erken bitirme.** `for` döngüsü, hem kenar listesinin sonuna gelinmediği hem de MST'deki kenar sayısının yeterli olmadığı sürece dönen bir `while` döngüsüne çevrilir. Seyrek olmayan graflarda kenar sayısı düğüm sayısının karesiyle büyürken MST yalnız $n-1$ kenar ister; bu kontrol döngüyü çok kısaltır.
- **Bağlantılı bileşen sayısı.** Hoca ayrık matematik sınavındaki bir soruyu hatırlattı: bir grafın bağlantılı bileşen sayısını bulmak için DFS de, Kruskal/Prim sonunda elde edilen küme dizisi de kullanılabilir. Bütün elemanlar aynı küme numarasındaysa graf tek bileşenlidir; farklı numaralar kaldıysa her numara bir bileşendir.
- **Bağlı liste örneği.** `NODE` yapısı `int data` ve `struct node *next` alanlarından oluşur; `main` içinde `NODE *head = NULL` ile boş liste başlar. `addLast(10)`, `addFront(20)`, `addLast(30)`, `addFront(40)` çağrılarından sonra liste `40 20 10 30` olur. Bütün değerler `insertNode` ile 10, 20, 15, 30, 40, 25, 38 sırasıyla eklenince liste `10 15 20 25 30 38 40` olur. Ardından 10 (baştan), 30 (ortadan), 40 (sondan) silinir; 50 listede olmadığı için "eleman yok" yazılır (gcc ile derlenip çalıştırıldı).
- **Ders sonrası not.** Hoca `createNode` içinde `next` alanının "otomatik olarak NULL kaldığını" söyledi; `malloc` belleği sıfırlamaz, bu yüzden `newNode->next = NULL;` açıkça yazılmalıdır. Ayrıca MST listesine kenar eklerken "adresi kopyalıyorum" dedi; `MSTList.data[MSTList.n] = eList.data[i]` aslında yapının değerini kopyalar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
