# Ders 5 Çalışma Özeti

## Genel Konular

- Algoritma analizi: zaman ve yer karmaşıklığı
  - Bir algoritmanın analizinde iki karmaşıklık hesaplanır: zaman karmaşıklığı (time complexity, işlem karmaşıklığı) ve yer karmaşıklığı (space complexity) (ekrandan, 00:10:00).
  - Derste ağırlık zaman karmaşıklığındadır; iki algoritma karşılaştırılırken ilk öncelik hangisinin daha hızlı çalıştığıdır. Bellek kısıtı olan ortamlarda yer karmaşıklığı da tasarımda dikkate alınır.
  - Bir problemin birden çok algoritmik çözümü olabilir (sıralama ve arama algoritmalarında olduğu gibi); amaç hangisinin daha az adımda sonuca ulaştığını göstermektir.
- Temel işlemler (primitive / basic operations)
  - Atama (assignment), aritmetik işlemler ve karşılaştırma işlemleri (döngüler dahil) (ekrandan, 00:10:00).
  - Karmaşıklık bu işlemlerin sayılmasıyla bulunur. Bunun için sözde kod (pseudo code), bir programlama dilinde yazılmış kod ya da akış diyagramı (flowchart) yeterlidir (ekrandan, 00:20:00).
  - Bellekteki bir elemana erişmek de (ör. `A[0]`) bir işlem olarak sayılabilir.
- Karmaşıklığı belirleyen etkenler
  - Girdi sayısı (number of inputs, $N$): karmaşıklık $N$ cinsinden ifade edilir ($O(N)$, $O(\log N)$, $O(2^N)$ gibi).
  - Girdinin türü/yapısı (type of input): verinin nasıl verildiği de karmaşıklığı etkiler. Örnek: binary search sıralı veride $O(\log_2 n)$'dir; veri sırasızsa önce sıralamak gerekir ve toplam iş $O(n\log n)$ olur.
  - Kayan noktalı işlemlerin tam sayı işlemlerinden yavaş olması doğrudur, ama algoritmadan bağımsızdır; çalışılan ortama ve veri türüne bağlıdır.
- En iyi, ortalama ve en kötü durum (best / average / worst case)
  - Linear search (ekrandan, 00:20:00): `1 3 5 2 4` (Input 1) ve `1 2 3 4 5` (Input 2) için en iyi durum $O(1)$ (aranan ilk elemandır), en kötü durum $O(N)$ (aranan dizide yoktur ya da sondadır).
  - Bir dizide en büyük ve en küçük elemanı bulma (ekrandan, 00:25:00): sırasız dizide (`4 3 5 2 1`) hem en iyi hem en kötü durum $O(N)$'dir, çünkü en küçük ve en büyüğün yeri bilinmez ve bütün dizi taranır. Sıralı dizide (`1 2 3 4 5`) ilk eleman en küçük, son eleman en büyüktür; iki durumda da $O(1)$'dir.
  - Ortalama durum, farklı aramalarda ortalama kaç adımda sonuca ulaşıldığını söyler; ortaya koyması daha zordur.
- Asimptotik gösterim (asymptotic notation)
  - İç içe iki döngü ($1$'den $N$'e birer adım) $O(N^2)$; arka arkaya üç döngü $O(3N) \to O(N)$ (ekrandan, 00:40:00).
  - Polinom biçimindeki karmaşıklıkta sabit katsayılar ve düşük dereceli terimler atılır: $O(N^2+5N+3) \to O(N^2)$, $O(3N^3+4N^2+N+2) \to O(N^3)$.
  - Üç temel gösterim: Big O ($O$) üst sınır (upper bound), Big Theta ($\Theta$) sıkı sınır (tight bound), Big Omega ($\Omega$) alt sınır (lower bound) (ekrandan, 00:40:00).
  - Grafikte $f_1(N)$, belli bir $c$ noktasından sonra $f_2(N)$'nin hep üstünde kalıyorsa $f_2$'nin üst sınırıdır; altta kalan $f_3(N)$ ise alt sınırdır.
- Fonksiyonların büyüme dereceleri (functions growth rate)
  - $1 < \log N < N < N\log N < N^2 < N^3 < 2^n < n!$ (ekrandan, 00:40:00). En makbulü $O(1)$, en istenmeyenleri $O(2^n)$ ve $O(n!)$'dir (ekrandan, 00:45:00).
  - $2^n$, $n$ elemanlı bir kümenin alt küme sayısıdır. Örnek: `1, 3, 2, 8, 6, 4` sayılarından toplamı 12 olanları bulmak; kaba kuvvetle bütün alt kümeler denenir, karmaşıklık $O(2^n)$'dir (ekrandan, 00:45:00). $n=5$ için 32, $n=10$ için 1024, $n=20$ için yaklaşık bir milyon alt küme vardır.
  - $3^n$, $4^n$ gibi tabanlar da üstel büyüme sınıfındadır; teoride benzer büyüme derecesinde sayılır, pratikte daha yavaştır.
- Örnek sözde kod: en büyük elemanı bulma (ekrandan, 01:05:00)
  - `currentMax ← A[0]` (2 işlem), `for i ← 1 to n-1 do` (2+n), `if A[i] > currentMax then` (2(n-1)), `currentMax ← A[i]` (2(n-1)), sayaç artırma (2(n-1)), `return currentMax` (1). Toplam $7n-1$, yani $O(n)$.
  - Sözde kod gösterimi: atama için `←`, döngüler için `for ... to ... do` ve `while ... do`, koşul için `if ... then`, dönüş için `return`, dizilere köşeli parantezle erişim.
- Zaman karmaşıklığını belirlemenin iki yolu (ekrandan, 01:15:00)
  - Teorik analiz (theoretical analysis): büyüme derecesinin hesaplanması; sözde kod ya da akış diyagramı yeterlidir.
  - Deneysel değerlendirme (experimental evaluation): iki algoritma aynı donanım ve yazılımda, aynı girdilerle çalıştırılıp süreleri ölçülür; girdi boyutu–süre (ms) grafiği çizilir. Derste çizilen eğri $O(N^2)$'yi çağrıştırıyordu.
  - Ölçümler her girdi boyutu için birçok kez tekrarlanıp ortalaması alınmalıdır. Dezavantajı: kodun yazılması ve bir deney düzeneği kurulması gerekir.
- Bağlı listeler (linked lists)
  - Dizide elemanlar bellekte arka arkaya (contiguous) yerleşir: `0x1000, 0x1004, 0x1008, 0x100C, 0x1010` adreslerinde `A[0]..A[4]` (ekrandan, 01:25:00). Bağlı listede elemanlar bellekteki uygun boşluklara dağılır.
  - Her düğüm iki bilgi tutar: elemanın kendisi ve bir sonraki elemanın adresi. Liste `head` ile başlar, son düğümün `next`'i `NULL` (null pointer) olur (ekrandan, 01:30:00).
  - Avantajlar: ekleme ve silme kolaydır (dizideki kaydırma gerekmez); her eleman eklendikçe yer ayrılır; bellekte yeterli büyüklükte bitişik boşluk olmasa da parçalı boşluklar kullanılabilir.
  - Dezavantajlar: adres saklandığı için daha fazla bellek; indeks olmadığından doğrudan (rastgele) erişim yoktur, $k$'ıncı elemana baştan gezilerek ulaşılır; binary search dizideki gibi uygulanamaz; tek bağlı listede geri gidilemez; elemanlar dağınık olduğu için önbellek (cache) avantajı kaybolur.
  - Türler: tek yönlü (single), iki yönlü (double: `next` ve `previous`, düğüm başına bir eleman ve iki adres) ve dairesel (circular: son düğüm baştaki düğümü gösterir) bağlı liste.
  - `head`'e ek olarak son düğümün adresi (`tail`) tutulursa sona ekleme $O(n)$'den $O(1)$'e iner.
- Dizi ve bağlı liste karşılaştırması (ekrandan, 01:45:00)
  - Dizi: benzer veri tipindeki elemanların topluluğu; indeksle rastgele erişim; bitişik bellek; ekleme/silme maliyetli; bellek ayırma ağırlıkla derleme zamanında; boyut bildirim/ilk değer atama sırasında belirtilmeli.
  - Bağlı liste: her elemanın bir sonrakine işaretçiyle bağlandığı aynı tipte elemanların sıralı topluluğu; rastgele erişim yok, sıralı erişim; yeni eleman her yere konabilir; ekleme/silme hızlı ve kolay; bellek ayırma çalışma zamanında; büyüme/küçülme kolay; diziye göre daha çok bellek tüketir.
- Bağlı listenin kullanım alanları
  - Yığıt (stack) ve kuyruk (queue) gerçeklemesi; çizgelerde komşuluk listesi (adjacency list, kenar sayısı az ise; yoğun çizgede matris tercih edilir); dinamik bellek yönetiminde boş alanların takibi.
  - Resim görüntüleyicide, müzik çalarda, web tarayıcısında ileri-geri gezinme; geri alma (undo); seyrek (çoğu sıfır olan) matrisler.
  - İşletim sisteminde CPU'yu bekleyen süreçler: zaman paylaşımında A, B, C işlerinden sonra tekrar A'ya dönüldüğü için dairesel bağlı liste kullanılır.
- C ile gerçekleme
  - Bağlı liste iki ayrı diziyle de (elemanlar ve adresler) ya da iki sütunlu bir matrisle gerçeklenebilir; derste `struct` kullanılır (ekrandan, 02:10:00).
  - `struct NODE { int value; struct NODE *next; };` ve `struct NODE *head;`. Kendine referans veren yapı olduğu için `typedef` kullanılmadı.
  - `createNode()`: `malloc(sizeof(...))` ile tek düğüm için yer ayırır, dönen değer `NULL` ise "allocation error" yazıp programı sonlandırır, değilse adresi döndürür.
  - `printList(struct NODE *head)`: `for (p = head; p != NULL; p = p->next) printf("%d\n", p->value);` (ekrandan, 02:20:00).
- Sıralı bağlı listeye ekleme (insert operation)
  - Örnek liste (ekrandan, 02:30:00): `head → 3 (1000) → 5 (1200) → 9 (1500) → NULL`.
  - Sona ekleme: 12 (1300'de) gelir, 9'un `next`'i `NULL` yerine 1300 olur, 12'nin `next`'i `NULL`'dır.
  - Başa ekleme: 2 (1700'de) gelir, 2'nin `next`'i 1000 olur, `head` 1700'ü gösterir.
  - Araya ekleme: 4 (1450'de) gelir, 3'ün `next`'i 1450 olur, 4'ün `next`'i 1200'ü (5'i) gösterir.
  - Akış diyagramı (ekrandan, 02:45:00): `head == NULL` ise `head = p`; değilse `p->value < head->value` ise `p->next = head`, `head = p`; değilse `prev = head`, `current = head->next`, `current != NULL && current->value < p->value` olduğu sürece `prev = current`, `current = current->next`; döngü bitince `prev->next = p`, `p->next = current`.

## Hocanın Özellikle Vurguladığı Kısımlar

- Algoritmalar en kötü durum üzerinden karşılaştırılır
  - En kötü durum, algoritmanın en fazla kaç adımda sonlanacağını söyler. En iyi durum sık karşılaşılan bir durum olmadığı için tek başına pek işe yaramaz.
  - En kötü durumlar eşitse en iyi durumlara bakmak anlamlı hale gelir: bubble sort ve selection sort'un en kötü durumu aynıdır ($O(n^2)$), ama küçük bir iyileştirmeyle bubble sort'un en iyi durumu $O(n)$'e iner.
- En iyi ve en kötü durum hep "$O(1)$ ve $O(n)$" çıkmaz
  - Sırasız dizide en büyük/en küçük eleman aramasında iki durum da $O(n)$, sıralı dizide ikisi de $O(1)$'dir. Girdi sayısına bağlı olmayan, birkaç adımda biten işlere $O(2)$ değil $O(1)$ denir.
- Sabitler ve düşük dereceli terimler atılır
  - $7n-1$ gibi bir toplamda tam işlem sayısı ($7n-2$ ya da $7n$) kritik değildir; önemli olan temel işlemleri tanımak ve büyüme derecesini doğru ifade etmektir.
- İlk akla gelen çözümün karmaşıklığı yüksekse daha iyisi aranmalıdır
  - Alt küme toplamı örneğinde kaba kuvvet $O(2^n)$'dir; sayıları sıralayıp durum uzayı ağacı (state space tree) üzerinde olası olmayan dalları eleyerek deneme sayısı çok azaltılabilir (sonraki yılın algoritma analizi dersinin konusu).
- Hiçbir veri yapısı her işte en iyi değildir
  - Dizinin indeks avantajı vardır; silme/ekleme sıksa ya da bellek kısıtlıysa bağlı liste avantajlıdır. Öğrenilmesi gereken bu farklardır.
- Bağlı listenin önbellek dezavantajı
  - Dizi bitişik olduğu için bir kısmı ya da tamamı önbelleğe taşınabilir; bağlı listede elemanlar dağınık olduğundan bu hız avantajı kaybolur.
- Sözde kod okuma ve yazma
  - Öğrencilerden sözde kodları incelemeleri ve nasıl yazıldığı konusunda fikir sahibi olmaları istendi.
- Ekleme işleminde kritik nokta
  - Araya eklerken bir önceki düğümün adresi (`prev`) her turda saklanmalıdır; yoksa bulunan yerde önceki düğümün `next`'i güncellenemez. Başa eklemede önce `p->next = head`, sonra `head = p` yapılır; sıra değişirse eski `head` kaybolur.

## Kısa Tekrar Notları

- Karmaşıklık girdi sayısı $N$ cinsinden ifade edilir; girdinin yapısı (sıralı/sırasız) da karmaşıklığı etkiler.
- Temel işlemler: atama, aritmetik, karşılaştırma (döngüler), bellek erişimi.
- Linear search: en iyi $O(1)$, en kötü $O(N)$.
- En büyük/en küçük eleman: sırasız dizide $O(N)$ / $O(N)$, sıralı dizide $O(1)$ / $O(1)$.
- Sabitler ve düşük dereceli terimler atılır: $O(3N)\to O(N)$, $O(3N^3+4N^2+N+2)\to O(N^3)$.
- $O$ üst sınır, $\Theta$ sıkı sınır, $\Omega$ alt sınır.
- Büyüme sırası: $1, \log N, N, N\log N, N^2, N^3, 2^n, n!$.
- $2^n$ alt küme sayısıdır; alt küme toplamı kaba kuvvetle $O(2^n)$.
- En büyük elemanı bulma sözde kodu: toplam $7n-1$ işlem, $O(n)$.
- Teorik analiz ve deneysel değerlendirme; deneyde ölçümler tekrar edilip ortalaması alınır.
- Bağlı liste düğümü: değer + sonraki düğümün adresi; `head` başlangıç, son düğümde `NULL`.
- Bağlı liste: kolay ekleme/silme, çalışma zamanında yer ayırma; ama doğrudan erişim yok, daha çok bellek, önbellek avantajı yok.
- Türler: single, double, circular; `tail` tutulursa sona ekleme $O(1)$.
- Sıralı listeye ekleme: boş liste, başa, araya, sona; araya eklerken `prev` saklanır.

## Detaylı Açıklamalar

Bu derste önce algoritma analizinin temel kavramları toplu olarak ele alındı. Bir algoritmanın hızını ölçmek için kullanılan işlem sayısı, atama, aritmetik ve karşılaştırma gibi temel işlemlerin sayılmasıyla bulunur ve girdi sayısı $N$ cinsinden yazılır. Aynı $N$ için bile girdinin yapısı sonucu değiştirebilir: binary search sıralı bir dizide $O(\log_2 n)$ ile çalışırken, sırasız bir dizide önce sıralama yapmak gerektiği için toplam maliyet $O(n\log n)$'e çıkar. Bu yüzden algoritmalar en iyi, ortalama ve en kötü durum olarak ayrı ayrı değerlendirilir. Linear search'te aranan eleman ilk sıradaysa iş tek adımda biter ($O(1)$), aranan eleman dizide yoksa bütün dizi taranır ($O(N)$). En büyük ve en küçük elemanı bulma örneği ise bu kalıbın her zaman geçerli olmadığını gösterdi: sırasız dizide elemanların yeri bilinmediği için en iyi durumda da bütün dizi taranır ($O(N)$); sıralı dizide ise ilk ve son elemana doğrudan bakmak yeter ($O(1)$). Tahtada ilk yazılan "en kötü durum $O(N^2)$" ifadesi derste $O(N)$ olarak düzeltildi.

Asimptotik gösterimde polinom biçiminde bir karmaşıklığın yalnız en yüksek dereceli terimi tutulur, katsayılar atılır. Big O üst sınırı, Big Omega alt sınırı, ikisi aynı olduğunda Big Theta sıkı sınırı verir. Bu dönem için en kötü ve en iyi durumun üst sınırını Big O ile ifade edebilmek yeterli görüldü; ayrıntıları sonraki yılın algoritma analizi dersindedir. Fonksiyonların büyüme sırası $1, \log N, N, N\log N, N^2, N^3, 2^n, n!$ biçimindedir. $2^n$'in bir kümenin alt küme sayısı olduğu, `1, 3, 2, 8, 6, 4` sayılarından toplamı 12 olanları bulma problemiyle gösterildi: kaba kuvvet yaklaşımı bütün alt kümeleri dener ve $n=20$ gibi küçük bir girdide bile yaklaşık bir milyon denemeye ulaşır.

En büyük elemanı bulan sözde kodda işlemler satır satır sayıldı: ilk atama 2 (dizi erişimi ve atama), döngü kontrolü $2+n$, karşılaştırma, atama ve sayaç artırma her biri $2(n-1)$, dönüş 1 işlem. Toplam $7n-1$ olur ve $O(n)$ diye yazılır. Ardından zaman karmaşıklığını belirlemenin iki yolu karşılaştırıldı: teorik analiz yalnız sözde kod ya da akış diyagramı ister; deneysel değerlendirme ise kodun yazılmasını, aynı donanım ve yazılımda aynı girdilerle ölçüm yapılmasını ve ölçümlerin tekrarlanıp ortalamasının alınmasını gerektirir.

Dersin ikinci yarısında bağlı listeler anlatıldı. Dizide elemanlar bellekte bitişik durur ve indeksle doğrudan erişilir; bağlı listede her düğüm değeri ve bir sonraki düğümün adresini tutar, liste `head` ile başlar ve son düğüm `NULL` gösterir. Bu yapı ekleme ve silmeyi kolaylaştırır, belleği parçalı boşluklarda kullanmaya izin verir ve yer ihtiyaç oldukça ayrılır. Buna karşılık adres sakladığı için daha çok bellek harcar, doğrudan erişim sunmaz, tek bağlı listede geri gidilemez ve önbellekten yararlanamaz. İki yönlü bağlı liste `previous` adresini de tutarak geri gitmeyi sağlar; dairesel bağlı listede son düğüm ilk düğümü gösterir ve bu, işletim sisteminin zaman paylaşımında süreçler arasında dönmesine uygundur. `tail` adresi tutulursa sona ekleme sabit zamanda yapılır.

C gerçeklemesinde `struct NODE` yapısı, `createNode()` ile düğüm için yer ayırma ve `printList()` ile listeyi baştan `NULL`'a kadar gezme yazıldı. Son olarak sıralı bir bağlı listeye ekleme üç senaryoyla (başa, araya, sona) adres örnekleri üzerinden gösterildi ve akış diyagramı birlikte kuruldu. Sona ekleme durumunun analizi öğrencilere bırakıldı.

> **Ders sonrası not:** Derste kurulan akış diyagramında döngü koşulu `current != NULL` içerdiği için, eklenecek değer listedeki bütün değerlerden büyükse döngü `current = NULL` iken biter ve `prev->next = p`, `p->next = NULL` olur; yani sona ekleme de aynı akışla doğru çalışır. Bu, akış diyagramının C'ye çevrilip `3, 5, 9, 12, 2, 4` girdisiyle denenmesiyle doğrulandı (çıktı `2 3 4 5 9 12`).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
