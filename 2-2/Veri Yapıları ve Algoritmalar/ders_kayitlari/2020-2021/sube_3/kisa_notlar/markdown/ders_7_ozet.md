# Ders 7 Çalışma Özeti

## Genel Konular

- Tek yönlü bağlı listede silme (delete) işlemi
  - Silmeden önce silinecek eleman aranmalıdır. Bağlı listede rastgele erişim (random access) yoktur, elemanlara sırayla (sequential) bakılır; en kötü durumda (eleman yoksa ya da sondaysa) bütün liste gezilir.
  - Silmenin özü "atlatmak"tır (bypass): silinecek elemanı gösteren bir önceki düğümün `next` alanına, silinen düğümün `next` değeri yazılır. Dizideki gibi kaydırma gerekmez; bağlı listenin silme ve eklemede diziye göre avantajı buradan gelir.
  - Ele alınan durumlar: liste boş, silinecek eleman ilk eleman (head), silinecek eleman arada ya da sonda, eleman listede yok.
  - Örnek liste (ekrandan, 00:10:00): `head = 600`; 600 adresinde 5 (next 1000), 1000 adresinde 9 (next 1200), 1200 adresinde 11 (next NULL). 9 silinirken 5'in next alanı 1000 yerine 1200 olur; 5 silinirken head 600 yerine 1000 olur.
- Silme akış diyagramı (ekrandan, 00:15:00, 00:20:00, 00:25:00)
  - Değer alınır; `head == NULL` ise "List is empty".
  - `head->value == value` ise: `tmp = head`, `head = head->next`, `free(tmp)`.
  - Değilse: `prev = head`, `current = head->next`; `(current != NULL) and (current->value != value)` olduğu sürece `prev = current`, `current = current->next`.
  - Döngüden sonra `current == NULL` ise "not found"; değilse `prev->next = current->next` (kodda ayrıca `free(current)`).
  - Sıralı (sorted) bağlı listede döngü koşulundaki `!=` yerine `<` yazılır: `current->value < value` olduğu sürece ilerlenir, daha büyük bir değer görülünce arama durur.
- Bağlı liste türleri (ekrandan, 00:40:00)
  - Tek yönlü bağlı liste (single linked list): her düğüm yalnız sonraki düğümün adresini tutar; son düğümün next'i NULL'dır.
  - Çift yönlü bağlı liste (double/doubly linked list): her düğüm `prev` ve `next` olmak üzere iki adres tutar. İlk düğümün `prev`'i, son düğümün `next`'i NULL'dır.
  - Dairesel bağlı liste (circular linked list): son düğümün next'i ilk düğümü gösterir, NULL yoktur; listenin bittiği başa dönülünce anlaşılır.
  - Dairesel çift yönlü bağlı liste (circular doubly linked list): ilk düğümün prev'i son düğümü, son düğümün next'i ilk düğümü gösterir.
- Yığıt (stack, yığın) soyut veri tipi (ekrandan, 00:55:00)
  - Son giren ilk çıkar (LIFO) ya da ilk giren son çıkar (FILO). A, B, C, D sırasıyla konan elemanlar D, C, B, A sırasıyla alınır.
  - Hem dizi (array) hem bağlı liste üzerinde gerçeklenebilir.
- Yığıtın uygulama alanları (ekrandan, 01:00:00, 01:05:00, 01:10:00)
  - Aritmetik ifadelerin değerlendirilmesi (infix/postfix dönüşümü), örnek ifade: `A+(B+C-(D/E*F)*G)*H`.
  - Özyinelemeli fonksiyonlar ve fonksiyon çağrıları: dönüş adresleri yığıtta tutulur.
  - Dizgiyi (string) ters çevirme, geri izleme (backtracking, labirent), parantez eşleme, ondalık sayıyı başka tabanlara çevirme.
  - Web tarayıcısında geri gitme, web tarama (crawling) ve derinlik öncelikli arama (DFS), geri al (undo).
- Yığıt işlemleri (ekrandan, 01:15:00)
  - `push()`: yığıtın üstüne eleman koyma; `pop()`: üstteki elemanı çıkarma; `peek()`/`top()`: üstteki elemanın değerini çıkarmadan okuma; `isFull()` ve `isEmpty()` kontrolleri.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bağlı listede ekleme ve silmede baş (head) için ayrı bir kontrol beklenir.
  - Genel mantık iki işlemde de aynıdır, ama ilk elemanla ilgili durum her zaman ayrıca düşünülmelidir.
- Döngü koşulunda önce sınır kontrolü yapılır.
  - Dizilerde olduğu gibi önce `current != NULL` kontrol edilir, sonra değer karşılaştırılır; aksi halde NULL üzerinden değer okunmaya çalışılır.
- Döngüden iki farklı nedenle çıkılabilir; bu yüzden döngüden sonra hangi nedenle çıkıldığı kontrol edilmelidir (eleman bulundu mu, liste mi bitti).
- C'de çöp toplayıcı (garbage collector) yoktur.
  - Silinen düğümün belleği `free` ile bırakılmalıdır; akış diyagramında yazılması beklenmez ama kodlarken alışkanlık haline getirilmelidir.
- Çift yönlü bağlı listenin silmedeki üstünlüğü
  - Silinecek düğümün adresi biliniyorsa çift yönlü listede `prev` ve `next` üzerinden doğrudan silinebilir; tek yönlü listede bir önceki düğümün adresi olmadan silinemez.
  - Bedeli: düğüm başına iki adres saklanır, yani daha fazla bellek.
- Double ve circular bağlı listeler için insert, delete, search, update işlemlerinin algoritmaları öğrenci tarafından ayrıca çalışılmalıdır.
- Yığıtta yalnız en üstteki elemana erişilir.
  - Aradan ya da alttan eleman almak diye bir işlem yoktur; `peek` de yalnız en üstteki elemanın değerini okur.
- Yığıtın bir boyutu vardır; çok derin özyinelemeli çağrılarda yığıtın taşması (stack overflow) özyinelemeli algoritmaların çökme nedenidir.

## Kısa Tekrar Notları

- Silme = önce ara, sonra önceki düğümün next'ini atla.
- Dört durum: boş liste, ilk eleman, arada/sonda, bulunamadı.
- İlk eleman silinirken `head = head->next`.
- Arada silmek için `prev` ve `current` birlikte ilerletilir; sonra `prev->next = current->next`.
- Döngü koşulu: `(current != NULL) and (current->value != value)`; sıralı listede `<`.
- Single: 1 adres; double: 2 adres (prev, next); circular: son düğüm başa bağlı.
- Double linked list: geri gitme (tarayıcı, medya oynatıcı, undo/redo) ve adresi bilinen düğümü doğrudan silme.
- Circular linked list: işletim sisteminde zaman paylaşımlı süreç yönetimi.
- Linked listte ikili arama yapılabilir ama verimli değildir; rastgele erişim olmadığı için ortadaki elemana ulaşmak için baştan gezmek gerekir.
- Stack = LIFO/FILO; işlemler push, pop, peek/top, isFull, isEmpty.
- Stack uygulamaları: ifade değerlendirme, fonksiyon çağrıları ve özyineleme, dizgi ters çevirme, backtracking, parantez eşleme, taban dönüşümü, tarayıcı geri, undo.
- Bağlı listeyle gerçeklenen yığıt her işlemde bellek ayırıp bıraktığı için daha fazla yer ve maliyet getirir.

## Detaylı Açıklamalar

- **Silme işleminin mantığı.** Bağlı listede bir elemanı silmek için önce o elemanı bulmak gerekir. Bağlı listede dizideki gibi indisle doğrudan erişim olmadığından aramaya baştan başlanır ve düğümler sırayla gezilir. Eleman bulununca, onu gösteren bir önceki düğümün `next` alanı silinen düğümün gösterdiği adrese ayarlanır. Böylece silinen düğüm zincirin dışında kalır. Örnek listede (head 600, düğümler 5→9→11) 9 silinirken 5'in next alanındaki 1000 yerine 1200 yazılır ve 5 doğrudan 11'i gösterir (ekrandan, 00:15:00). Diziden farklı olarak geride kalan elemanları kaydırmaya gerek yoktur.
- **İlk elemanın silinmesi.** Silinecek değer head'in gösterdiği düğümdeyse önceki düğüm yoktur; bu yüzden ayrı bir dal gerekir. Head'in kendisi geçici bir göstericiye (`tmp`) alınır, head bir sonraki düğüme (`head->next`) taşınır, sonra `tmp` serbest bırakılır. Örnekte 5 silinirken head 600 yerine 1000'i gösterir (ekrandan, 00:20:00). Hoca doğrudan `head = head->next` yazmanın da yanlış olmayacağını, `free` adımının akış diyagramında beklenmediğini, yalnız vurgu için gösterildiğini söyledi.
- **Aradaki ya da sondaki elemanın silinmesi.** Silinecek eleman head değilse iki gösterici tutulur: `prev = head`, `current = head->next`. Silinen düğümün `next` değeri ve bu değerin yazılacağı yer, yani bir önceki düğüm gereklidir; `prev` bu yüzden tutulur. Nerede durulacağı bilinmediği için döngü `while` döngüsüdür. Koşul `(current != NULL) and (current->value != value)` biçimindedir; önce sınır, sonra değer kontrol edilir. Döngü içinde önce `prev = current` atanır ki current'ın değeri korunsun, sonra `current = current->next` yapılır (ekrandan, 00:25:00). Döngüden çıkınca `current == NULL` ise eleman bulunamamıştır ("not found"); değilse `prev->next = current->next` ile düğüm atlatılır. Örnekte 11 silinirken 9'un next alanına NULL yazılır.
- **Sıralı listede iyileştirme.** Liste küçükten büyüğe sıralıysa döngü koşulunda `current->value < value` kullanılır. Örneğin 8 aranırken 9 görülünce 8'in daha ileride olamayacağı anlaşılır ve listenin geri kalanına bakılmaz (ekrandan, 00:25:00).
  - **Ders sonrası not:** Hoca sıralı liste için yalnız döngü koşulunun değiştiğini gösterdi ve döngü sonrası kontrol için "başka bir şey yazılabilir" dedi. Sıralı sürümde döngüden `current != NULL` iken de çıkılabilir (örneğin 8 aranırken current 9'da durur). Bu yüzden döngü sonrası kontrolün `current == NULL or current->value != value` olması gerekir; yalnız `current == NULL` bakılırsa 9 yanlışlıkla silinir.
- **Bağlı liste türleri.** Tek yönlü listede düğüm yalnız bir sonraki düğümün adresini tutar. Çift yönlü listede düğüm hem önceki (`prev`) hem sonraki (`next`) düğümün adresini tutar; head 300 adresli ilk düğümü gösterir, ilk düğümün `prev`'i NULL'dır, son düğümün `next`'i NULL'dır (ekrandan, 00:35:00). Bu yapı geri yönde ilerlemeyi sağlar (tarayıcıda geri/ileri, medya oynatıcı, undo/redo). Dezavantajı düğüm başına iki adres saklamaktır; dizide hiç adres, tek yönlü listede bir adres saklanır. Hoca tek adresle çift yönlü gezinme sağlayan yapıların da bulunduğunu ama başka dezavantajları olduğunu, genel kullanımın iki adresli yapı olduğunu belirtti. Dairesel listede son düğüm (900) ilk düğümü (500) gösterir; dairesel çift yönlü listede ayrıca ilk düğümün prev'i son düğümü gösterir (ekrandan, 00:40:00). Dairesel liste, işletim sisteminin zaman paylaşımıyla süreçleri sırayla çalıştırıp en sondan yeniden başa dönmesinde kullanılır.
- **Bağlı listede ikili arama.** Yapılabilir ama verimli değildir, çünkü ortadaki elemana rastgele erişilemez. Çift yönlü liste kullanılırsa ortadan geriye gitmek için baştan başlamak gerekmez; bu yüzden ileri geri hareket gereken durumlarda çift yönlü liste daha avantajlıdır. Yine de ikili arama asıl olarak rastgele erişimin olduğu dizilerde verimlidir.
- **Yığıt (stack).** Yığıt, son konan elemanın ilk alındığı soyut bir veri tipidir (LIFO). Hoca yığıtın kuyrukla (queue) "kardeş" yapılar olduğunu söyledi. Dizi ya da bağlı listeyle gerçeklenebilir; bağlı listeyle gerçeklemede her eleman için bellek ayırıp bırakmak gerektiğinden maliyet ve yer biraz artar. Uygulamalar ekranda numaralandı (ekrandan, 01:10:00): aritmetik ifadelerin değerlendirilmesi, özyinelemeli fonksiyon kullanımı ve fonksiyon çağrıları (main → f1 → f2 → f3 çağrılarında yığıta sırayla "return to main", "return to f1", "return to f2" konur; f3 bitince önce f2'ye, sonra f1'e, sonra main'e dönülür), dizgiyi ters çevirme, geri izleme (labirent), parantez eşleme (örnek `[a+(b*c)+{(d-e)}]`) ve ondalık sayıyı diğer sayı sistemlerine çevirme (ikiye bölmede kalanlar yığıta konup ters sırayla çıkarılır). Ayrıca öğrencilerin verdiği örnek olarak assembly'de yazmaç değerlerinin push/pop ile korunması, günlük hayattan üst üste konan tabaklar ve dar otoparkta arka arkaya park eden araçlar, tarayıcının geri tuşu, web tarama ve undo konuşuldu.
- **Yığıt işlemleri.** `push` yığıta eleman koyar, `pop` en üstteki elemanı çıkarır, `peek`/`top` en üstteki elemanın değerini çıkarmadan okur (kopyalar), `isFull` ve `isEmpty` işlem öncesi kontrolleri yapar (ekrandan, 01:15:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
