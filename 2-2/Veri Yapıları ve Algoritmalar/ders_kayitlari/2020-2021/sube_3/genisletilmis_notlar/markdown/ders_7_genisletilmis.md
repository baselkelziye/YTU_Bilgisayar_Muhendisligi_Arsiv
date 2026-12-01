# Ders 7 Genişletilmiş Notu: Bağlı Listede Silme, Bağlı Liste Türleri ve Yığıt (Stack)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersten Bağlantı
- 2. Tek Yönlü Bağlı Listede Silme İşlemi
- 3. Silme İşleminin Akış Diyagramı
- 4. Bağlı Liste Türleri
- 5. Bağlı Listede İkili Arama
- 6. Yığıt (Stack) Soyut Veri Tipi
- 7. Yığıtın Uygulama Alanları
- 8. Yığıt İşlemleri ve Gerçekleme
- 9. Örnek Sorular

## 1. Önceki Dersten Bağlantı

Ders Zoom üzerinden yapıldı; hoca kamerayla başladı, sonra tablet üzerindeki el yazısı not sayfasını paylaştı (ekrandan, 00:05:00, 00:10:00). Bir önceki derste bağlı listelerin (linked list) nerede ve neden kullanıldığı, her zaman işe yarayıp yaramadığı konuşulmuş, ardından bağlı liste işlemlerine geçilmişti: düğüm (node) üretme, head ataması ve ekleme (insert). Eklemede elemanın başa, sona ya da araya eklenmesi ayrı ayrı ele alınmıştı. Bağlı liste türlerinden (dairesel, çift yönlü) de kısaca söz edilmişti.

Bu derste bir veri kümesi üzerinde yapılan en temel işlerden biri olan silme (delete) işlemine geçildi. Ardından bağlı liste türleri ayrıntılandırıldı ve yeni bir soyut veri tipi olan yığıta (stack) başlandı.

## 2. Tek Yönlü Bağlı Listede Silme İşlemi

### 2.1 Önce arama

Hoca silmeden önce ne yapılması gerektiğini sordu. Bir öğrenci önce arama (search) yapılması gerektiğini söyledi. Silinecek elemanı bulmak, bağlı liste üzerinde düğümlere tek tek bakmak demektir. Bağlı listede rastgele erişim (random access) yoktur; elemanlara sırayla (sequential) erişilir. En kötü durum, elemanın listede olmaması ya da en sonda olmasıdır; bu durumda bütün liste gezilir.

### 2.2 Örnek liste

Hoca tahtaya bir önceki derstekine benzer bir liste çizdi (ekrandan, 00:10:00):

| Adres | Değer | next |
|---|---|---|
| 600 | 5 | 1000 |
| 1000 | 9 | 1200 |
| 1200 | 11 | NULL |

Head 600'ü, yani ilk düğümü gösterir. Son düğüm 11'dir; next alanı NULL'dır.

### 2.3 Kaç durum var?

Hoca silme algoritması tasarlanırken kaç durumun (case) ele alınması gerektiğini sordu.

- Bir öğrenci silinecek elemanın ilk eleman olması durumunun özel olarak kontrol edilmesi gerektiğini söyledi. Arada ya da sonda olması fark etmez, çünkü her adımda bir sonraki düğüme bakılarak ilerlenir ve sınırların dışına çıkılmaz; yalnız aranan elemanın head'in gösterdiği eleman olması sorun yaratır.
- Hoca bir durum daha olup olmadığını sordu; cevap aranan elemanın listede bulunmamasıydı.
- Akış diyagramında bunlara bir de listenin boş olması eklendi (bkz. Bölüm 3).

### 2.4 Silmenin özü: atlatma (bypass)

9 silinmek istendiğinde, 1000 adresini gösteren 5'in artık doğrudan 11'i göstermesi gerekir. Yani 5'in next alanına 1000 yerine 1200 yazılır (ekrandan, 00:15:00). Böylece aradaki eleman atlatılmış olur.

Hoca bağlı listede silme ve eklemenin diziye göre bu kadar avantajlı olmasının en önemli sebebinin bu olduğunu vurguladı: eleman bulunduktan sonra hiçbir kaydırma yapılmaz; silinecek elemanı gösteren bir önceki elemanın adres alanı, silinen elemanın gösterdiği adrese ayarlanır.

> **Hocanın vurgusu:** Bağlı listede silmenin mantığı basittir: elemanı bulduktan sonra kaydırma yapmadan, bir önceki elemanın adresini silinen elemanın gösterdiği adrese set edersiniz ve aradaki elemanı atlatırsınız.

## 3. Silme İşleminin Akış Diyagramı

Hoca akış diyagramını öğrencilerle birlikte, adım adım sorular sorarak kurdu. Tamamlanmış diyagram aşağıdaki gibidir (ekrandan, 00:15:00, 00:20:00, 00:25:00; döngü sonrası kısım altyazıdan):

```text
START
  |
[Girdi: value]
  |
<head == NULL ?>
  T -> "List is empty" -> STOP
  F -> <head->value == value ?>
         T -> tmp = head
              head = head->next
              free(tmp)
              -> STOP
         F -> prev = head
              current = head->next
              |
              <(current != NULL) and (current->value != value) ?>
                 T -> prev = current
                      current = current->next
                      (döngü başına dön)
                 F -> <current == NULL ?>
                        T -> "not found" -> STOP
                        F -> prev->next = current->next
                             -> STOP
```

### 3.1 Boş liste kontrolü

Değer dışarıdan alındıktan sonra yapılan ilk kontrolün ne olduğu soruldu. Bir öğrenci listenin boş olması durumunu söyledi. Hoca yığıt ve kuyruklara geçildiğinde hem boş hem dolu olma durumlarının kontrol edileceğini, çünkü o yapıların belli boyutları olacağını; bağlı listede ise dolu olmaktan çok boş olma ihtimalinin önemli olduğunu belirtti. Liste boşken silinecek eleman aranırsa doğrudan hata alınabilir. Doğru dalda "List is empty" yazdırılır.

### 3.2 İlk elemanın silinmesi

Yanlış dalda ilk kontrol, head'in gösterdiği düğümün değerinin aranan değere eşit olup olmadığıdır. Örnekte 5 silinmek istenirse head'in ilk elemanı değil ikinci elemanı göstermesi gerekir; head 600 yerine 1000'i gösterir (ekrandan, 00:20:00). Bir öğrenci bunu "head'i head'in next'i yapmak" diye ifade etti.

Hoca bunu daha düzenli göstermek için üç adım yazdı: önce head'in kendisi `tmp`'ye atanır, sonra `head = head->next` yapılır, en son `free(tmp)` ile o alan bırakılır. Doğrudan `head = head->next` yazmanın da yanlış olmayacağını söyledi.

**Soru:** Akış diyagramında bellek yönetimi (memory management) de istenecek mi? **Cevap:** Hayır. Bu yalnız özel bir durum olduğu ve vurgulamak istendiği için gösterildi; normalde akış diyagramına girmez. Kritik olan head'in artık head'in next'ini göstermesidir.

### 3.3 Aradaki ya da sondaki elemanın silinmesi

Silinecek değer head'de değilse, örneğin 11 silinmek isteniyorsa, ne yapılması gerektiği soruldu. Bir öğrenci 11 bulunup bir önceki düğümün (9'un) adres alanına 11'in adresinin değil, 11'in next değerinin (NULL) yazılması gerektiğini söyledi. Hoca bunun için iki şey tutmak gerektiğini belirtti: silinen düğümün next değeri ve bu değerin yazılacağı yerin, yani bir önceki düğümün adresi. Bir önceki derste olduğu gibi bunun için `prev` tutulur.

Başlangıçta `prev = head`, `current = head->next` atanır. 5'ten sonra hangi elemanın silineceği (9 mu, 11 mi) bilinmediğinden bir döngü gerekir; nerede durulacağı bilinmediği için bu bir `while` döngüsüdür.

### 3.4 Döngü koşulu

Bir öğrenci current'ın değeri aranan değere eşit olana ya da current'ın next'i NULL olana kadar devam edileceğini söyledi. Hoca "olana kadar" yerine while'da "olduğu sürece" düşünülmesi gerektiğini hatırlattı: current'ın değeri aranan değerden farklı olduğu sürece aramaya devam edilir. Ancak bundan önce dizilerde olduğu gibi sınır kontrolü yapılmalıdır. Sonuç koşul (ekrandan, 00:25:00):

```text
(current != NULL) and (current->value != value)
```

> **Hocanın vurgusu:** Önce eşitliği değil, sınır değeri geçip geçmediğinizi kontrol edin; dizilerde de bunu yapıyoruz.

Döngünün içinde ne yapılması gerektiği soruldu. Bir öğrenci önce `current = current->next` dedi; hoca bir şeyin atlandığını hatırlattı. Doğru sıra önce `prev = current`, sonra `current = current->next` biçimindedir; önce prev'e atama yapılır ki current'ın değeri korunsun.

### 3.5 Sıralı bağlı listede koşul

Hoca listenin sıralı (sorted) olduğu bilinseydi döngüde neyin değişeceğini sordu. Cevap, `!=` yerine `<` kullanılmasıdır: `current->value < value` olduğu sürece ilerlenir. Örneğin 8 silinmek istenirken 9 görüldükten sonra 8'in 9'dan sonra gelme ihtimali yoktur; bu yüzden listenin geri kalanına bakılmaz. Tahtada bu not "if we have sorted linked list" diye kırmızıyla eklendi (ekrandan, 00:25:00).

> **Ders sonrası not:** Hoca sıralı liste için yalnız döngü koşulunu değiştirdi ve döngü sonrası kontrole "sıralı bir dizi için belki başka bir şey yazabilirdik" diye değindi. Sıralı sürümde döngüden `current != NULL` iken de çıkılabilir: 8 aranırken döngü current 9'dayken biter. Bu yüzden döngü sonrası kontrol `current == NULL or current->value != value` olmalıdır; yalnız `current == NULL` kontrol edilirse 9 yanlışlıkla silinir. Bu durum küçük bir Python simülasyonuyla denendi.

### 3.6 Döngüden sonra kontrol

Döngüden çıkılan noktada ne yazılacağı soruldu. Hoca döngüden iki farklı koşulla çıkılabileceğini, bu yüzden neden çıkıldığının kontrol edilmesi gerektiğini hatırlattı. Bir öğrenci önce doğrudan `prev->next = current->next` yazılmasını önerdi; hoca önce bir kontrol yapılması gerekip gerekmediğini sordu. Öğrenci elemanın bulunup bulunmadığının bilinmediğini, bu yüzden kontrol gerektiğini söyledi. Öğrenci "current'ın değeri aranan değere eşit mi" diye bakmayı önerdi; hoca bunun yerine `current == NULL` kontrolünü yazdı:

- `current == NULL` ise doğru dalda "not found" yazdırılır.
- Değilse `prev->next = current->next` yapılır.

Hoca bu noktada `free(current)` da yazılabileceğini, bunu akışta yazmadığını ama kodlarken önemli olduğunu söyledi.

> **Hocanın vurgusu:** C'nin çöp toplayıcısı (garbage collector) yok. Bellekteki alanları kullanımınız bittikten sonra boşaltmanız gerekiyor. Bunu alışkanlık haline getirirseniz uzun vadede kazanırsınız.

Ardından "not found", "List is empty" ve silme dalları birleştirilerek STOP'a bağlandı.

### 3.7 Örnek üzerinde izleme (ara adım eklendi)

Tablodaki liste üzerinde algoritma izlenirse:

- 9 silinirken: head'in değeri 5 olduğu için ikinci dala geçilir; `prev = 600`, `current = 1000`. 1000'deki değer 9 olduğu için döngüye girilmez. `current != NULL` olduğundan `prev->next = current->next`, yani 600'deki düğümün next alanı 1200 olur. Liste 5 → 11 olur.
- 5 silinirken: head'in değeri aranan değere eşittir; head 1000 olur. Liste 9 → 11 olur.
- 11 silinirken: `prev = 600`, `current = 1000`; 9 ≠ 11 olduğu için `prev = 1000`, `current = 1200` olur. 1200'deki değer 11 olduğu için döngü biter. `prev->next = current->next` ile 1000'deki düğümün next alanı NULL olur. Liste 5 → 9 olur.

Bu izleme Python ile simüle edilerek doğrulandı.

Hoca bağlı listede iş yaparken hem eklemede hem silmede head ile, yani başlangıçla ilgili bir kontrol yapılmasının beklendiğini; ardından eklemede ve silmede biraz farklı yaklaşımlar uygulandığını, ama genel yapı ve mantığın aynı olduğunu söyledi.

## 4. Bağlı Liste Türleri

### 4.1 Çift yönlü listenin getirdiği

Hoca tek yönlü ve çift yönlü bağlı liste arasındaki temel farkı sordu. Öğrenciler çift yönlü listede bir önceki elemanın adresinin de bilindiğini, böylece geriye dönülebildiğini söyledi. Bu avantajın kullanıldığı uygulamalar olarak web tarayıcısında geri ve ileri gitme, medya oynatıcıda ileri geri hareket ve undo/redo verildi. Özellikle geriye gitmek için çift yönlü listeye ihtiyaç vardır; geçmiş bilginin yeri tutulmazsa bu büyük sorun olur.

Bir öğrenci önceki kısmı kaçırdığını söyleyerek tek ve çift yönlü bağlı listenin farkını sordu; hoca bunun üzerine türleri tahtada sıraladı (ekrandan, 00:30:00, 00:40:00).

### 4.2 Tek yönlü bağlı liste (single linked list)

Her düğümün next alanı bir sonraki elemanın adresini gösterir; son düğümün next'i NULL'dır (ekrandan, 00:35:00).

### 4.3 Çift yönlü bağlı liste (double / doubly linked list)

Her düğümde iki adres vardır: biri önceki düğümü (`prev`), diğeri sonraki düğümü (`next`) gösterir. Son düğümün next'i NULL olduğunda onun son eleman (last item) olduğu anlaşılır.

Head 300 adresli ilk düğümü gösterdiğinde ilk düğümün prev alanında ne tutulacağı soruldu. Cevap NULL'dır; orada head'in adresi tutulmaz. İlk eleman (first item) olduğunu anlamanın bir yolu da prev alanında NULL bulunmasıdır. Böylece hem son elemanın next'i hem ilk elemanın prev'i NULL'ı gösterir (ekrandan, 00:35:00).

Dezavantajı, bir eleman için iki adres saklanmasıdır. Tek yönlü listede eleman başına bir adres, dizide hiç adres saklanmaz. Bu yüzden çift yönlü liste belli oranda maliyetlidir.

Bir öğrenci bazı algoritmalarda geri dönebilmenin avantajlı olduğunu, her seferinde baştan işlem yapmanın karmaşıklığı artıracağını söyledi; hoca bunun daha önce de konuşulduğunu, tekrar vurgulanmasının iyi olduğunu belirtti.

### 4.4 Çift yönlü listenin silmedeki üstünlüğü

Hoca silme işlemi açısından bir fark daha olduğunu söyledi. Silinecek elemanın adresi bir şekilde veriliyorsa, çift yönlü listede o düğümün prev ve next alanlarından yararlanılır: önceki düğüme gidilip onun next'i sonraki düğümle, sonraki düğümün prev'i önceki düğümle ilişkilendirilir. Tek yönlü listede ise silinecek düğümün adresi bilinse bile silme yapılamaz, çünkü bir önceki düğümün adresine ihtiyaç vardır.

> **Hocanın vurgusu:** Çift yönlü listede bir önceki elemanın adresi de tutulduğu için, silinecek elemanın adresini bildiğinizde doğrudan silme yapabilirsiniz; en önemli farklardan biri budur.

Hoca farklı kaynaklarda tek adres tutarak çift yönlü gezinme sağlayan yapıların da bulunabileceğini, ama bunların başka dezavantajları olduğunu, derste anlatılan iki adresli yapının genel olarak kullanılan hal olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Hocanın değindiği tek adresli yapı büyük olasılıkla XOR bağlı listedir. Bu yapıda her düğüm önceki ve sonraki düğüm adreslerinin XOR'unu saklar; gezinirken bir önceki düğümün adresiyle XOR alınarak sonraki adres bulunur. Bellek kazandırır ama gösterici aritmetiği gerektirir ve okunabilirliği, hata ayıklamayı zorlaştırır.

### 4.5 Dairesel bağlı liste (circular linked list)

Tek yönlü bir listede head 500'ü gösterir; 500'deki düğümün next'i 600'ü, 600'dekinin next'i 900'ü, 900'deki düğümün next'i yeniden 500'ü gösterir (ekrandan, 00:40:00). Hiçbir yerde NULL yoktur. Listenin bittiği, başa dönüldüğünde anlaşılır.

### 4.6 Dairesel çift yönlü bağlı liste (circular doubly linked list)

Head 500'ü gösterir. 500'deki düğümün next'i 600'ü, prev'i 900'ü; 600'deki düğümün prev'i 500'ü, next'i 900'ü; 900'deki düğümün prev'i 600'ü, next'i 500'ü gösterir (ekrandan, 00:40:00). Dairesel çift yönlü liste de bu şekilde gerçeklenebilir.

### 4.7 Dairesel listenin kullanım alanı

Hoca dairesel listenin işletim sisteminde süreç yönetiminde kritik olduğunu hatırlattı. İşletim sistemi süreçleri belli periyotlarla çalıştırır; süreçlerin kaldıkları yerden devam edebilmeleri için sürekli listede kalmaları gerekir. Zaman paylaşımı (time sharing) yapısında işlemci birinci süreçten başlar, süresi dolunca ikinci süreci devreye alır; en sona gelindiğinde sıra yeniden birinci sürece gelir ve o kaldığı yerden devam eder.

## 5. Bağlı Listede İkili Arama

Aradan sonra hoca bağlı listede ikili arama (binary search) yapılıp yapılamayacağını sordu. Bir öğrenci rastgele erişim olmadığı için listenin ortasına doğrudan erişilemeyeceğini, baştan ortaya kadar gitmek gerektiğini söyledi. Hoca hiçbir şekilde yolu olmadığını mı, yoksa yapılabilir ama verimli olmadığını mı sordu; başka bir öğrenci yapılabileceğini ama verimli olmayacağını söyledi.

Hangi bağlı liste türünün daha akıllıca olacağı sorusuna öğrenci çift yönlü listeyi önerdi: ortaya gelindikten sonra sola, yani geriye gitmek gerekirse baştan başlamak yerine geri gidilebilir. Hoca bunu tamamladı: aranan eleman ortadakinden büyükse ve sona doğru gidilmesi gerekiyorsa baştan başlamak akıllıca olmaz. İleri geri hareketlerde daha az işlem yapmak için çift yönlü liste avantajlıdır. Yine de ikili arama asıl olarak rastgele erişim yapılabilen dizilerde çok daha verimli çalışır.

> **Ek bilgi (derste anlatılmadı):** Çift yönlü listede bile ortadaki düğüme ulaşmak için düğümler tek tek gezilir; bu yüzden bağlı listede ikili aramanın toplam gezinme maliyeti büyük olasılıkla doğrusal, yani $O(n)$ olur. Karşılaştırma sayısı $O(\log n)$'e iner ama düğüm gezinme sayısı inmez; bu nedenle doğrusal aramaya göre kayda değer bir kazanç sağlamaz.

Hoca derste ekleme ve silmenin yalnız tek yönlü bağlı liste için gösterildiğini, bunun diğer türler önemsiz olduğu için değil, daha fazla konu görebilmek için olduğunu söyledi.

> **Hocanın vurgusu:** Delete, insert, search, update gibi işlemleri çift yönlü ve dairesel bağlı listelerde de yapabiliyor olmanız lazım; bu algoritmaları kendi kendinize çizmenizi mutlaka tavsiye ediyorum.

## 6. Yığıt (Stack) Soyut Veri Tipi

### 6.1 Tanım

Bir sonraki soyut veri tipi (abstract data type) yığıttır (stack, Türkçesi yığın). Hoca yığıt ve kuyruğun (queue) birbirinin "kardeşi" olduğunu söyledi. Tahtadaki çizimde A, B, C, D sırasıyla yığıta konur; dışarı çıkarılırken D, C, B, A sırasıyla alınır (ekrandan, 00:55:00). Bu, ilk giren son çıkar (First In Last Out, FILO) ya da son giren ilk çıkar (Last In First Out, LIFO) mantığıdır.

### 6.2 Dizi mi, bağlı liste mi?

Hoca bu yapının dizi üzerinde mi, bağlı liste üzerinde mi gerçeklendiğini, ikisinde de gerçeklenip gerçeklenemeyeceğini sordu. Bir öğrenci son elemana gidileceği için dizide yapmanın mantıklı göründüğünü, ama baş ve sonu tutarak bağlı listede de yapılabileceğini söyledi. Başka bir öğrenci aradaki elemanlara erişim gerekmediği için bağlı listenin de uygun olduğunu belirtmeye çalıştı. Hoca her ikisiyle de gerçeklenebileceğini, artı ve eksilerinin ileride tartışılacağını söyledi.

## 7. Yığıtın Uygulama Alanları

Hoca ilk konanın en son alındığı bir yapının nerede işe yaradığını sordu. Ekranda uygulamalar numaralandırıldı (ekrandan, 01:00:00, 01:05:00, 01:10:00).

### 7.1 Aritmetik ifadelerin değerlendirilmesi

Bir öğrenci matematik işlemlerinde öncelik sırasını değerlendirirken yığıt kullanıldığını söyledi. Bilgisayar, parantezlere ve işlem önceliklerine göre bir değerlendirme yapmak zorundadır. İnsan ifadeye bakarak parantezleri de gözeterek hangi işlemin önce yapılacağına karar verebilir; bilgisayarda ise bir dönüşüm gerekir. Sonraki derslerde infix ve postfix ifadelerden (expression) söz edilecek. Tahtadaki örnek ifade (ekrandan, 01:00:00):

$$A + (B + C - (D / E * F) * G) * H$$

### 7.2 Özyinelemeli fonksiyonlar ve fonksiyon çağrıları

Bir öğrenci özyinelemeli (recursive) fonksiyonlarda yığıt kullanıldığını söyledi. Hoca bunu fonksiyon çağrıları (function call) olarak genelledi ve tahtada şu yapıyı çizdi (ekrandan, 01:00:00):

```c
int main() { ... f1(); ... }
void f1() { ... f2(); ... }
void f2() { ... f3(); ... }
void f3() { ... }
```

main f1'i, f1 f2'yi, f2 f3'ü çağırdığında yığıta sırasıyla "return to main", "return to f1", "return to f2" konur. f3 çalıştıktan sonra önce f2'ye dönülür; f2 tamamlanınca f1'e, sonra main'e dönülür. İlk konan en son erişilen bilgi olduğu için özyineleme dahil fonksiyon çağrılarında yığıt büyük avantaj sağlar. Hoca bunun özyinelemeli çağrılarda da aynı biçimde düşünülebileceğini söyledi.

Bir öğrenci az sayıda değişken (yazmaç) olduğunda değerleri yığıta atarak koruyabileceğimizi, örneğin assembly'de AX, BX, CX gibi az sayıda yazmaç olduğu için AX'in değerinin push edilip işlem yapıldıktan sonra pop edildiğini söyledi. Hoca bunu güzel bir örnek olarak onayladı.

### 7.3 Dizgiyi ters çevirme

Baştaki A, B, C, D örneği aynı zamanda bir dizgiyi (string) tersten yazdırmanın yoludur: karakterler yığıta konur, sonra çıkarılarak D, C, B, A biçiminde yazdırılır (Python ile denendi: "ABCD" → "DCBA").

### 7.4 Geri izleme (backtracking)

Hoca ilerleyen yıllarda görülecek geri izleme yaklaşımında da yığıt kullanıldığını söyledi ve bir labirent (maze) çizdi (ekrandan, 01:05:00). Labirente bir yerden girilir, diğer taraftan çıkılmak istenir. Her noktada bir kontrol yapılır; ileri gidilebiliyorsa yollardan biri seçilip devam edilir. Bir öğrenci çıkışa kadar gidildiğini, bazen çıkmaz yola girildiğini ve oradan dönüldüğünü söyledi. Çıkmaz yola girildiğinde bir geri dönülür, başka yol seçeneği var mı diye bakılır, varsa oraya gidilir. Bu kontroller geri izleme ile yapıldığında yığıt kullanılır. Aynı mantık çizgelerde derinlik öncelikli aramada (depth first search) görülecek.

### 7.5 Parantez eşleme

Hoca parantez eşlemenin ne olduğunu ve nerede kullanıldığını sordu. Bir öğrenci sözdizimiyle (syntax) ilgili olduğu için derleyiciyi (compiler) önerdi. Hoca derleyicinin doğru olduğunu ama daha genel olarak yazılan ifadede her parantezin karşılığının doğru yerde kapatılıp kapatılmadığının kontrol edildiğini söyledi; bu, ifadenin doğruluğunu kontrol etmektir. Derleyici sözdizimi kontrolünde bu sayede "eksik parantez" ya da "doğru kapanmadı" hatası verir. Tahtadaki örnek (ekrandan, 01:05:00):

```text
[a+(b*c)+{(d-e)}]
```

### 7.6 Günlük hayattan benzetmeler

Hoca bir restorandaki bulaşıkları örnek verdi: en alta konan tabak en son yıkanır, en üste konan tabak ilk yıkanır. Bir öğrenci tek aracın geçebildiği küçük bir otoparkı örnek verdi: arabalar arka arkaya konur, en öndeki arabayı almak için arkadaki bütün arabaların çıkarılması gerekir. Hoca bazı asansörlü otoparklarda da yukarıdaki araca ulaşmak için diğer araçların çıkarılması gerektiğini, bunun artık eskiyen bir yaklaşım olduğunu ekledi.

### 7.7 Ondalık sayıyı diğer sayı sistemlerine çevirme

Ondalık bir sayı ikilik sisteme çevrilirken kağıt üzerinde sayı sürekli ikiye bölünür ve kalanlar sırasıyla elde edilir, ama sonuç tersten yazılır. Bir öğrenci kalanların yığıta atıldığını ve en son yığıttan çekilerek yazdırıldığını söyledi. Bilgisayarda gerçeklenseydi her kalan yığıta basılır (push), sonra yığıttan çıkarılarak (pop) yazdırılırdı (ekrandan, 01:10:00).

### 7.8 Web sayfaları, web tarama ve geri alma

Web sayfalarında linklere tıklandıkça sayfalar yığıtın üstüne basılır; geri tuşuna basınca bir öncekine gelinir. İlk girilen ana sayfa en altta kalır. Web tarama (web crawling / web scraping) yapılırken belli bir adresten başlanıp altındaki linklere girilir, aranan bilgiye ulaşmak için en alt dallara kadar inilir; geri dönüş yığıt üzerinden olur. Bu da derinlik öncelikli arama mantığıdır. Bir kelime işlemcide geri alma (undo) da aynı mantıkla çalışır: son yapılan değişiklik ilk geri alınır.

> **Hocanın vurgusu:** Bilgisayar bilimlerinin önemli problemlerinde yığıt yapısını çok sıklıkla kullanıyoruz; saydığımız uygulamalar herkes tarafından kabul görmüş, yerleşmiş problemler.

## 8. Yığıt İşlemleri ve Gerçekleme

### 8.1 Temel işlemler

Bir öğrenci otopark örneğiyle ilgili olarak yığıtta özel bir durumda aradan eleman çekilip çekilemeyeceğini sordu. **Cevap:** Hayır. Yığıtta temel işlemler vardır ve aradan ya da alttan eleman almak diye bir işlem yoktur.

Tahtada işlemler şöyle listelendi (ekrandan, 01:15:00):

| İşlem | Anlamı |
|---|---|
| `push()` | Bir elemanı yığıtın üstüne koyar. |
| `pop()` | En üstteki elemanı yığıttan çıkarır. |
| `peek()` / `top()` | En üstteki (son konan) elemanın değerini çıkarmadan okur ("get the value of the last element in the stack"). |
| `isFull()` | Yığıtın dolu olup olmadığını kontrol eder. |
| `isEmpty()` | Yığıtın boş olup olmadığını kontrol eder. |

Boş ve dolu kontrolleri belli işlemlerden önce yapılır. Hoca yığıtı bir tampon (buffer) gibi düşünmeyi önerdi: yığıtın belli bir boyutu vardır. Çok fazla özyinelemeli çağrı yapıldığında özyinelemeli algoritmaların "patlama" sebebi budur: yığıtın şişmesi, alanın taşması.

> **Ek bilgi (derste anlatılmadı):** Bu duruma yığıt taşması (stack overflow) denir. Fonksiyon çağrı yığıtı işletim sistemi ya da derleyici tarafından sınırlı bir bellek alanı olarak ayrılır; çok derin ya da sonlanmayan özyinelemede bu alan dolar ve program çöker.

**Soru:** Peek yapmak, değeri kopyalamak mı oluyor? **Cevap:** Evet, en üstteki elemanın değerini almak, kopyalamak da denebilir. Yığıt yapısı bozulmaz; pop'taki gibi eleman listeden çekilmez, yığıtta kalmaya devam eder. Bu yalnız en üstteki eleman için yapılabilir; aradaki ya da en alttaki eleman için yapılamaz.

### 8.2 Dizi ya da bağlı liste ile gerçekleme

Yığıt hem dizi hem bağlı liste ile gerçeklenebilir; bu konuda bir sorun yoktur (ekrandan, 01:15:00). Ancak bağlı liste kullanılırsa daha fazla yer kaplanacağı unutulmamalıdır. Ayrıca yığıttaki her işlem için bir yer açma ve o yeri yeniden bırakma (release) işlemi vardır; bu da bağlı liste tarafında maliyeti biraz artırır.

Bir sonraki derste push, pop, peek, isFull ve isEmpty fonksiyonlarının yazılacağı, ardından parantez kontrolü ile infix ve postfix dönüşümlerinin nasıl gerçeklendiği ve derleyici tarafında nasıl işlendiği anlatılacak, sonra kuyruğa geçilecek.

## 9. Örnek Sorular

**Soru 1** (derste sözlü, 00:09:03): Şekildeki tek yönlü bağlı listede (head 600; 600: 5 → 1000, 1000: 9 → 1200, 1200: 11 → NULL) silme işlemi için kaç durum ele alınmalıdır?

> **Çözüm (derste verildi):** Liste boş olabilir; silinecek eleman ilk eleman (head) olabilir; silinecek eleman arada ya da sonda olabilir (bu ikisi aynı biçimde ele alınır); eleman listede bulunmayabilir.

**Soru 2** (ekrandan, 00:15:00; derste sözlü, 00:10:15): Aynı listede 9 silinmek istenirse hangi adres alanı nasıl değişir?

> **Çözüm (derste verildi):** 9'u gösteren 5'in (600 adresli düğüm) next alanı 1000 yerine 1200 olur; 5 doğrudan 11'i gösterir.

**Soru 3** (ekrandan, 00:20:00; derste sözlü, 00:13:12): 5 silinmek istenirse ne değişir?

> **Çözüm (derste verildi):** Head ilk elemanı değil ikinci elemanı göstermelidir: `tmp = head`, `head = head->next` (head 600 yerine 1000 olur), `free(tmp)`.

**Soru 4** (derste sözlü, 00:19:04): Arada ya da sondaki elemanı silmek için kurulan while döngüsünün koşulu ve gövdesi ne olmalıdır?

> **Çözüm (derste verildi):** Koşul `(current != NULL) and (current->value != value)`; önce sınır kontrolü yapılır. Gövde: önce `prev = current`, sonra `current = current->next`.

**Soru 5** (derste sözlü, 00:22:19): Liste sıralı olsaydı döngü koşulunda ne değişirdi?

> **Çözüm (derste verildi):** `current->value != value` yerine `current->value < value` yazılır; aranan değerden büyük bir değer görülünce arama durur.
>
> **Ders sonrası not:** Bu durumda döngü sonrası kontrol de `current == NULL or current->value != value` biçiminde olmalıdır (bkz. Bölüm 3.5).

**Soru 6** (derste sözlü, 00:24:04): Döngüden çıktıktan sonra neden bir kontrol yapılmalıdır ve ne yapılır?

> **Çözüm (derste verildi):** Döngüden iki nedenle (eleman bulundu ya da liste bitti) çıkılabilir. `current == NULL` ise "not found" yazdırılır; değilse `prev->next = current->next` yapılır (kodda `free(current)` da eklenir).

**Soru 7** (derste sözlü, 00:27:34 ve 00:32:56): Çift yönlü bağlı listenin tek yönlüye göre avantajları ve dezavantajı nelerdir?

> **Çözüm (derste verildi):** Geri yönde ilerlenebilir (tarayıcıda geri/ileri, medya oynatıcı, undo/redo); adresi bilinen bir düğüm, önceki düğümün adresi prev'de tutulduğu için doğrudan silinebilir. Dezavantajı düğüm başına iki adres saklanması, yani daha fazla bellek kullanılmasıdır.

**Soru 8** (derste sözlü, 00:31:41): Çift yönlü listede head ilk düğümü gösterirken ilk düğümün prev alanında ne tutulur?

> **Çözüm (derste verildi):** NULL. Head'in adresi tutulmaz; ilk eleman olduğunu anlamanın bir yolu prev'de NULL bulunmasıdır.

**Soru 9** (derste sözlü, 00:47:55): Bağlı listede ikili arama yapılabilir mi?

> **Çözüm (derste verildi):** Yapılabilir ama verimli değildir, çünkü ortadaki elemana rastgele erişilemez. İleri geri hareket gerektiği için çift yönlü liste tek yönlüye göre daha avantajlıdır; ama ikili arama asıl olarak dizilerde verimlidir.

**Soru 10** (derste sözlü, 00:53:17): Yığıt dizi üzerinde mi, bağlı liste üzerinde mi gerçeklenir?

> **Çözüm (derste verildi):** Her ikisi üzerinde de gerçeklenebilir. Bağlı liste kullanılırsa daha fazla yer kaplanır ve her işlemde bellek ayırma/bırakma maliyeti olur.

**Soru 11** (derste sözlü, 01:07:08): Ondalık bir sayının ikilik sisteme çevrilmesinde yığıt nasıl kullanılır?

> **Çözüm (derste verildi):** Sayı sürekli ikiye bölünür; her kalan yığıta basılır (push). Bölme bitince kalanlar yığıttan çıkarılarak (pop) yazdırılır; böylece kağıt üzerinde tersten yazma işi yığıtla yapılmış olur.

**Soru 12** (derste sözlü, 01:07:57): Yığıtta özel bir durumda aradan bir eleman çekilebilir mi?

> **Çözüm (derste verildi):** Hayır. Yığıtta yalnız en üstteki elemana erişilir; temel işlemler push, pop, peek/top, isFull ve isEmpty'dir.

## Dersin Toparlaması

Bu derste tek yönlü bağlı listede silme işlemi akış diyagramıyla adım adım kuruldu: boş liste kontrolü, ilk elemanın silinmesi, `prev` ve `current` göstericileriyle aradaki ya da sondaki elemanın bulunup atlatılması ve elemanın bulunamaması durumu. Döngü koşulunda önce sınır kontrolünün yapılması, döngüden sonra çıkış nedeninin kontrol edilmesi ve C'de silinen düğümün belleğinin bırakılması vurgulandı. Ardından tek yönlü, çift yönlü, dairesel ve dairesel çift yönlü bağlı listeler karşılaştırıldı; çift yönlü listenin geri gitme ve adresi bilinen düğümü doğrudan silme avantajı ile bellek maliyeti, dairesel listenin süreç yönetimindeki yeri tartışıldı.

Dersin ikinci yarısında yığıt soyut veri tipine geçildi. Yığıtın LIFO mantığı, ifade değerlendirme, fonksiyon çağrıları, dizgi ters çevirme, geri izleme, parantez eşleme, taban dönüşümü, tarayıcı geçmişi ve undo gibi uygulamaları ile push, pop, peek/top, isFull ve isEmpty işlemleri tanıtıldı. Bir sonraki derste bu yığıt fonksiyonlarının yazılması, parantez kontrolü ve infix/postfix dönüşümleri, ardından kuyruk yapısı ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
