# Ders 7 Genişletilmiş Notu: Heap Veri Yapısı, Heapsort, Öncelikli Kuyruk ve Huffman Ağacı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Heap'e giriş: adlandırma ve kapsam
- 2. Heap'in tanımı, max-heap ve min-heap
- 3. Heap'in gerçeklenmesi: dizi ve dinamik yapı
- 4. Bottom-up heap oluşturma ve MAX-HEAPIFY
- 5. Heapsort
- 6. Öncelikli kuyruk (priority queue)
- 7. Max-priority queue C kodu
- 8. Alternatif heap oluşturma: top-down
- 9. Huffman ağacı
- 10. Örnek Sorular

## 1. Heap'e Giriş: Adlandırma ve Kapsam

Dersin tek konusu heap veri yapısı ve onun uygulamalarıdır: heap'in nasıl tanımlandığı ve oluşturulduğu, heap ile sıralama (heapsort), öncelikli kuyruk ve Huffman ağacı. Her uygulamada algoritmaların karmaşıklığı da incelenir.

### 1.1 "Yığın" mı, "yığıt" mı?

Türkçede stack için genellikle "yığın" denir, ama heap de bir yığındır. Bazı kaynaklar stack'e "yığıt", heap'e "yığın" der; bazıları tam tersini kullanır. "Yığıt" üst üste yığılmış bir öbek anlamına gelir. Hocaya göre bu konuda bir uzlaşma yoktur; karışıklığı önlemek için derste "stack" ve "heap" adları kullanılır. Daha iyi Türkçe karşılıklar yerleşirse onlar kullanılabilir.

### 1.2 İkili heap ve diğer heap türleri

Slayt başlığında "(Binary) Heap" yazar (ekrandan, 00:15:00). Bunun nedeni heap'in yalnızca derste anlatılan ikili yapıdan ibaret olmamasıdır. Fibonacci heap, binom (binomial) heap ve pairing heap gibi farklı gerçeklemeler de vardır. Ders kapsamında yalnızca temel ikili heap anlatılır; ileri heap türleri meraklı öğrencilere ya da ihtiyaç duyulduğunda keşfedilmeye bırakılır. Aksi belirtilmedikçe "heap" denince ikili heap kastedilir.

### 1.3 Veri yapısı olan heap ile "heap space" farkı

Özellikle Java yazanlar "heap space" kavramını bilir. Bu alanın boyutu JVM seçenekleriyle (`-Xms`, `-Xmx`) değiştirilebilir; çok bellek kullanan uygulamalarda büyütülür. Java ya da Lisp'teki heap space, çöp toplayıcının (garbage collector) yönettiği bir değişken saklama alanıdır: işi biten ya da artık hiçbir referansla gösterilmeyen nesneler zaman içinde ya da bir metot çağrısıyla otomatik olarak serbest bırakılır.

> **Hocanın vurgusu:** Bu derste konu edilen heap bir veri yapısıdır; Java'daki heap space ile kesinlikle karıştırılmamalıdır. İkisi çok farklı kavramlardır.

> **Ders sonrası not:** Hoca heap space için varsayılan boyutun 128 MB olduğunu söyledi. Varsayılan en büyük heap boyutu JVM sürümüne ve makinenin belleğine göre değişir; güncel JVM'lerde büyük olasılıkla fiziksel belleğin dörtte biri gibi bir oran kullanılır.

### 1.4 Heap neden önemli?

Heap kullanılarak en kötü durumda $O(n \lg n)$ süren bir sıralama (heapsort) yapılabilir. Insertion, selection, bubble ya da shell sort gibi $O(n^2)$ yöntemler yerine yalnızca bir veri yapısı kullanılarak $O(n \lg n)$'ye inilir. Heap ile, farkında olmadan kullandığımız veri sıkıştırma yöntemlerinden biri (Huffman kodlaması) gerçeklenebilir. Öncelikli kuyruklar da heap ile $O(\lg n)$ karmaşıklıkta gerçeklenir. Hoca bankadaki sıra numaratörünü örnek verdi: müşteri numarası girenler daha öncelikli (küçük) bir numara alır, normal numara alanlar daha geç çağrılır. Bu yüzden heap birçok problemde temel veri yapısı olarak kullanılır; hoca da şimdiye kadar anlattığı veri yapıları arasında en sevdiğinin heap olduğunu söyledi.

## 2. Heap'in Tanımı, Max-Heap ve Min-Heap

### 2.1 Tanım

Slayttaki tanım (ekrandan, 00:15:00): "Heap, bir düğümündeki değerin çocuklarından daha küçük (ya da daha büyük) olmasını garanti eden ağaç temelli bir veri yapısıdır. Heap'in herhangi bir düğümünü kök olarak alan alt ağaç da heap'tir."

Tanım özyinelemelidir. Heap'in herhangi bir düğümü kök kabul edilip altındaki alt ağaca bakılırsa, o alt ağaç da heap olmak zorundadır. Bu yüzden çocuğu olan bütün düğümlerde şart tek tek garanti edilirse sonuç da garanti olur. Örneğin her ebeveyn çocuklarından küçükse, yukarı doğru çıkıldıkça kökte en küçük eleman bulunur. Her ebeveyn çocuklarından büyükse kökte en büyük eleman bulunur.

İkili heap ayrıca neredeyse tam ikili ağaç (complete binary tree) olmalıdır. Önceki dersten hatırlanacağı gibi tam ikili ağaçta son düzey hariç bütün düzeyler doludur ve son düzey en soldan başlayarak doldurulur.

### 2.2 Max-heap ve min-heap

Slayttaki iki tür (ekrandan, 00:15:00):

- Max-heap: $A[\text{parent}(i)] \ge A[i]$. En büyük eleman köktedir.
- Min-heap: $A[\text{parent}(i)] \le A[i]$. En küçük eleman köktedir.

Max-heap'te ebeveynler çocuklarından büyük ya da eşittir. Bu, ikili arama ağacındaki gibi "küçük solda, büyük sağda" düzeni değildir. Tek garanti, ebeveynin çocuklarından büyük (ya da küçük) olmasıdır; bu şart köke kadar sürdürülünce heap oluşur.

### 2.3 Heap olan ve olmayan ağaç örnekleri

Derste üç ağaç incelendi. <!-- BELİRSİZ: Bu slayt karelerde görünmüyor; düğüm değerleri altyazıdaki anlatımdan alındı. -->

- Birinci ağaç bir max-heap'tir. Kök (10), çocukları 5 ve 7'den büyüktür. 7'nin yalnızca sol çocuğu vardır (1) ve 7 > 1'dir. 5'in çocukları 4 ve 2'dir ve 5 ikisinden de büyüktür. 5 ile 7'nin yer değiştirmiş olması önemli değildir; ebeveynin büyük olması yeterlidir.
- İkinci ağaçta 10, 7 ve 5 düğümlerinin hepsi çocuklarından büyüktür, ama 5'in sol çocuğu yoktur (yalnızca sağ çocuğu vardır). Ağaç tam ikili ağaç olmadığı için heap değildir.
- Üçüncü ağaçta 10 > 5, 7 ve 7 > 1 şartları sağlanır, ama 5'in çocukları 6 ve 2'dir. 6 > 5 olduğu için max-heap şartı bozulur; bu ağaç heap değildir.

## 3. Heap'in Gerçeklenmesi: Dizi ve Dinamik Yapı

### 3.1 Sabit boyutlu dizi ile gerçekleme

Heap'in boyutu sabitse tek bir dizi ile çok basit gerçeklenir. Slayttaki kurallar (ekrandan, 00:20:00):

- Her düğüm bir dizi elemanına karşılık gelir: $A[1..A.length]$.
- $0 \le A.heap\_size \le A.length$.
- Ağacın kökü $A[1]$'dir.
- $i$ gözündeki bir eleman için: düğüm $A[i]$, ebeveyn $A[\lfloor i/2 \rfloor]$, sol çocuk $A[2i]$, sağ çocuk $A[2i+1]$.

Heap boyutu, dizi uzunluğundan küçük ya da ona eşittir, çünkü işlemler sırasında heap'teki eleman sayısı azalabilir. Örneğin 10 gözlü bir diziden üç eleman (2, 4, 1) çıkarılırsa dizi hâlâ 10 gözlüdür ama heap boyutu 7'dir. Alt sınır sıfırdır: hiç eleman yoksa boş bir heap vardır.

Hoca, işlem kolaylığı için kökün sıfırıncı göze değil birinci göze yazılmasını önerdi; gerçeklemelerin çoğu da böyle yapar. Sıfırıncı göz boş bırakılabilir ya da dizi uzunluğu gibi bir bilgi tutmak için kullanılabilir. Önceki derste 0'dan başlayan dizide çocuklar $2i+1$ ve $2i+2$ ile bulunuyordu; 1'den başlayınca formüller $2i$ ve $2i+1$'e sadeleşir. Örneğin $i = 4$ ya da $i = 5$ ise ebeveyn $\lfloor 4/2 \rfloor = \lfloor 5/2 \rfloor = 2$'dir (bölme sonucu aşağı yuvarlanır). $i = 2$ için sol çocuk 4, sağ çocuk 5'tir.

Slayttaki örnek heap (ekrandan, 00:20:00) dizide 16, 14, 10, 8, 7, 9, 3, 2, 4, 1 olarak durur; ağaçta 16 kök, 14 ve 10 çocukları, 14'ün çocukları 8 ve 7, 10'un çocukları 9 ve 3, 8'in çocukları 2 ve 4, 7'nin sol çocuğu 1'dir.

### 3.2 Ebeveynler ve yaprakların yeri

Hangi düğümlerin ebeveyn, hangilerinin yaprak olduğu dizide kolayca bilinir. Çocukları $2i$ ve $2i+1$ gözlerinde durduğu için, çocuğu olabilecek düğümler dizinin ilk $\lfloor n/2 \rfloor$ elemanıdır (ekrandan, 00:20:00). Örneğin $n = 10$ ise 1, 2, 3, 4 ve 5 numaralı düğümler ebeveyndir. Bu yüzden 10 elemanlı bir heap'te yalnızca 5 eleman üzerinde işlem yaparak, çocuklar dahil bütün düzen kontrol edilebilir. Ebeveynleri gezerken her zaman $n/2$ sınırı kullanılır.

### 3.3 Heap'in yüksekliği

Heap'in yüksekliği kökün yüksekliğidir; yani kökten en uzak yaprağa olan uzaklıktır. Heap tam ikili ağaç olduğu için yüksekliği $\lg n$ mertebesindedir ve bundan fazla olamaz. Bu bilgi algoritmaların karmaşıklığı hesaplanırken sürekli kullanılır.

> **Ders sonrası not:** Hoca 15 düğümlü dolu bir ağaç için sıfırıncı gözü de sayarak "16 düğüm, $\lg 16 = 4$" dedi. Sıfırıncı göz ağaca ait değildir; 15 düğümlü dolu bir ikili ağaçta 4 düzey vardır ve kökün yüksekliği $\lfloor \lg 15 \rfloor = 3$'tür. $n$ düğümlü bir heap'in yüksekliği $\lfloor \lg n \rfloor$'dir.

### 3.4 Dinamik gerçekleme

Heap boyutu dinamik olarak artıp azalacaksa hoca şu yaklaşımı önerdi: heap düğümü, sıradan bir ağaç düğümü gibi bir değer ile sol ve sağ çocuk işaretçisi tutan bir struct olarak tanımlanır. Bu düğümlere işaretçilerden oluşan bir dizi (işaretçinin işaretçisi) ve heap boyutunu tutan bir tamsayı başka bir struct içinde tutulur. `malloc` ile yeni çocuklar eklenerek heap büyütülebilir, çocuklar azaldıkça bellekte kaplanan yer küçültülebilir. Statik dizide $heap\_size \le length$ şartı korunur; dinamik yapıda ise her zaman $heap\_size = length$'tir. Derste sözde kodlarda bu ayrıntıya girilmez ve heap boyutu doğrudan $n$ ile gösterilir.

**Soru:** Heap boyutu 0 ile dizi boyutu arasına sıkıştırıldı. Eleman silinince bu aralıkta kalır, ama eleman eklenince aralık aşılmaz mı? **Cevap:** Dinamik yapıda eleman eklenirse uzunluk da artar; 11. eleman eklenince hem heap boyutu hem uzunluk 11 olur. Silince dinamik yapıda uzunluk da azalır. Sabit bir dizi tanımlandıysa (örneğin sıfırıncı göz dahil 11 gözlü) uzunluk sabit kalır, yalnız heap boyutu değişir.

## 4. Bottom-up Heap Oluşturma ve MAX-HEAPIFY

### 4.1 Yöntem

Hoca, heap oluşturmanın birkaç yolu olduğunu, ileride bir alternatifini de göstereceğini söyledi. Temel yöntem alttan yukarı (bottom-up) oluşturmadır. Slayttaki adımlar (ekrandan, 00:35:00):

- Adım 0: Verilen sıra ile veri yapısını (diziyi) oluşturun.
- Adım 1: En son (en sağdaki) ebeveyn düğümden başlayarak heap parçasını kontrol edip heap haline getirin (MAX_HEAPIFY). Heap şartını sağlamıyorsa, şartı sağlayana kadar en büyük çocuğuyla yer değiştirin.
- Adım 2: Bir önceki ebeveyn düğüm için Adım 1'i işletin.

En son ebeveyn, ağaçta en alt düzeyde ve en sağda bulunan, çocuğu olan düğümdür; yani $\lfloor n/2 \rfloor$ numaralı düğüm. Her adımda o düğümü kök alan alt ağacın heap olduğu garanti edilir, sonra bir önceki ebeveyne geçilir. Köke ulaşıldığında, tümevarımla en büyük elemanın kökte olduğu garanti edilmiş olur. Min-heap için aynı işlem "küçük" şartıyla yapılır.

### 4.2 Sözde kod

Slayttaki sözde kod (ekrandan, 00:35:00):

```text
BUILD-MAX-HEAP(A, n)                    -> O(N)
for i <- n/2 downto 1
    do MAX-HEAPIFY(A, i, n)

MAX-HEAPIFY(A, i, n)                    -> O(logN)
l <- LEFT(i)
r <- RIGHT(i)
if l <= n and A[l] > A[i] then largest <- l else largest <- i
if r <= n and A[r] > A[largest] then largest <- r
if largest = i then
    exchange A[i] <-> A[largest]
    MAX-HEAPIFY(A, largest, n)
```

MAX-HEAPIFY bir $i$ indisi alır ve o düğümü kök alan alt ağacın max-heap olmasını garanti eder. Önce sol ve sağ çocuğun indisleri $l$ ve $r$ bulunur. Sol çocuk varsa ve düğümden büyükse en büyük (largest) soldaki olur, değilse düğümün kendisidir. Sonra sağ çocuk, o ana kadarki en büyükten büyükse en büyük sağdaki olur. En büyük düğümün kendisi değilse takas yapılır. Takastan sonra aşağı inen değerin yeni alt ağacında da kendisinden büyük elemanlar olabileceği için MAX-HEAPIFY, largest indisinden özyinelemeli olarak tekrar çağrılır. Heap'te en sık yapılan işlem budur: heap'i heap haline getirmek ya da heap olarak kalmasını sağlamak. Min-heap için aynı işleme min-heapify denir; ya da fonksiyona yönü belirten bir parametre eklenebilir.

> **Ders sonrası not:** Slayttaki "if largest = i then" satırı hatalıdır; hoca da derste burada bir yanlışlık olduğunu ve düzelteceğini söyledi. Doğrusu "if largest ≠ i then"dir: takas ve özyinelemeli çağrı yalnızca en büyük eleman düğümün kendisi değilse yapılır. Derste gösterilen C kodu da bu doğru biçimi kullanır.

### 4.3 Örnek 1: 2, 9, 7, 6, 5, 8

Slayttaki örnek (ekrandan, 00:40:00). Dizi doğrudan ağaca yerleştirilir: indis 1'den 6'ya kadar 2, 9, 7, 6, 5, 8. Ağaçta 2 kök, 9 ve 7 çocukları, 9'un çocukları 6 ve 5, 7'nin sol çocuğu 8'dir.

- Başlangıç: $n = 6$, $\lfloor 6/2 \rfloor = 3$. Çocuğu olan en sağdaki ebeveyn, 7 değerli 3 numaralı düğümdür.
- $i = 3$: 7 ile tek çocuğu 8 karşılaştırılır. Sol çocuk daha büyüktür, sağ çocuk yoktur; takas yapılır. Alt ağaç 8 (kök) ve 7 olur. 7'nin altında çocuk olmadığı için burada durulur. Bu alt ağaç artık heap'tir.
- $i = 2$: 9, sol çocuğu 6'dan da sağ çocuğu 5'ten de büyüktür. Heap şartı zaten sağlanıyor; işlem yok.
- $i = 1$: 2'nin çocukları 9 ve 8'dir. İkisi de 2'den büyüktür; en büyüğü 9 seçilir. 8 seçilseydi 9 > 8 olduğu için şart hâlâ bozuk kalırdı; bu yüzden her zaman en büyük çocuk alınır. 9 köke çıkar, 2 sola iner.
- 2'nin hâlâ çocukları var: 6 ve 5. İkisi de 2'den büyüktür; en büyüğü 6 ile takas yapılır.
- Sonuç dizi: 9, 6, 8, 2, 5, 7 (python ile doğrulandı).

Ortaya çıkan heap'te bütün ebeveynler çocuklarından büyüktür. Kardeşlerin sırası garanti edilmez: örneğin 6'nın altında 2 ile 5'in yerleri değişse de ağaç yine heap olurdu.

> **Hocanın vurgusu:** Heap, "küçükler solda, büyükler sağda" gibi bir düzen garanti etmez. Tek bilinen, her ebeveynin iki çocuğundan büyük olduğudur. Konu bu şekilde öğrenilmemelidir.

### 4.4 Örnek 2: 4, 1, 3, 2, 16, 9, 10, 14, 8, 7

Bu örnek başka bir kaynaktan (Cormen'in kitabından) alınmıştır (ekrandan, 00:45:00). Dizi 10 elemanlıdır, $n = 10$, $\lfloor 10/2 \rfloor = 5$. Başlangıç ağacında 4 kök; 1 ve 3 çocukları; 1'in çocukları 2 ve 16; 3'ün çocukları 9 ve 10; 2'nin çocukları 14 ve 8; 16'nın sol çocuğu 7'dir.

- $i = 5$: 16 ile çocuğu 7 karşılaştırılır. 16 büyüktür; işlem yok.
- $i = 4$: 2'nin çocukları 14 ve 8; en büyüğü 14. 2 aşağı iner, 14 yukarı çıkar.
- $i = 3$: 3'ün çocukları 9 ve 10; bu kez en büyük sağ çocuk 10'dur. 3 ile 10 takas edilir; 3'ün altında çocuk olmadığı için durulur.
- $i = 2$: 1'in çocukları 14 ve 16; en büyük 16 ile takas edilir. 1'in yeni konumunda çocuğu 7 vardır; 7 > 1 olduğu için yine takas edilir. Bu dalda 16, 7, 1 sırası oluşur. Sol taraftaki 14'lü alt ağaca dokunulmaz; o zaten heap'tir ve 16 ondan büyüktür.
- $i = 1$: 4'ün çocukları 16 ve 10; 16 köke çıkar. 4'ün yeni çocukları 14 ve 7; 14 ile takas edilir. 4'ün yeni çocukları 2 ve 8; 8 ile takas edilir.
- Sonuç dizi: 16, 14, 10, 8, 7, 9, 3, 2, 4, 1 (python ile doğrulandı).

Sonuçta 3'ün ve 4'ün konumu, sıralı bir düzende beklenenle uyuşmayabilir; bu sorun değildir, yeter ki ebeveynler çocuklarından büyük olsun.

### 4.5 BUILD-MAX-HEAP karmaşıklığı

Hoca bu kısmı heapsort'a geçerken tamamladı. BUILD-MAX-HEAP $\lfloor n/2 \rfloor$ ebeveyn için MAX-HEAPIFY çağırır. Her MAX-HEAPIFY en fazla ağacın derinliği kadar, yani $\lg n$ kadar takas yapar. Hoca ayrıntılı ispata girmeden, kabaca $n$ mertebesinde işlem yapıldığı için BUILD-MAX-HEAP karmaşıklığının $O(n)$ olduğunu söyledi; slaytta da $O(N)$ yazar (ekrandan, 00:35:00).

> **Ek bilgi (derste anlatılmadı):** "$n/2$ çağrı, her biri en fazla $\lg n$" düşüncesi yalnızca $O(n \lg n)$ üst sınırını verir. $O(n)$ sonucu daha sıkı bir sayımdan gelir: düğümlerin yaklaşık yarısı yapraktır ve hiç inmez, dörtte biri en fazla 1 düzey, sekizde biri en fazla 2 düzey iner. Bu toplam $n \sum_{h} h/2^{h+1}$ biçimindedir ve sabit çarpı $n$ ile sınırlıdır.

### 4.6 Sözde kodun tekrarı üzerine

**Soru:** Ara vermeden önceki son dakikalarda sözde kod bir kez daha anlatılabilir mi? **Cevap:** Hoca, sözde kodu adım adım örnek üzerinde göstermiş olduğu için üzerinde uzun durmadığını, öncelikli kuyruk konusunda bunun C koduyla yazılmış halini de vereceğini söyledi. Öğrenci mantığı anladığını, kodu kendisi inceleyeceğini belirtti.

## 5. Heapsort

### 5.1 Tarihçe

Hoca, heapsort'un 1964 yılında ACM'nin bir dergisinde "Algoritma 232" olarak yayımlandığını, bundan önce buna çok benzeyen Treesort'un önerildiğini ve heap'e uyarlanmış halinin heapsort olduğunu anlattı. Hocaya göre Treesort'u ve heap'i öneren Floyd olduğu için heap konusundaki kredi Floyd'a verilebilir. Bu "1964 model, klasik araç değerinde" bir algoritmadır ama çok iyi çalışır.

> **Ders sonrası not:** Hoca dergiyi "ACM Computing Surveys" ve ayı tam hatırlamadığını söyledi. Heapsort büyük olasılıkla J. W. J. Williams tarafından Communications of the ACM'de Haziran 1964'te "Algorithm 232: Heapsort" adıyla yayımlandı; heap veri yapısını da Williams tanıttı. R. W. Floyd daha önce Treesort'u (Algorithm 113) önermişti ve 1964 sonunda yayımladığı Treesort 3 (Algorithm 245) ile heap'i $O(n)$ sürede kuran yöntemi geliştirdi.

### 5.2 Çalışma mantığı

Slayttaki açıklama (ekrandan, 01:00:00):

- $A[1..n]$ giriş dizisini ilk olarak max-heap'e yerleştiririz (BUILD_MAX_HEAP).
- En büyük eleman $A[1]$, dizinin o andaki en son elemanı ile yer değiştirir.
- Son eleman en büyük olduğu için görmezden gelip (heap boyutunu 1 küçültüp) yeni kök üzerinde MAX_HEAPIFY işlemini gerçekleştiririz.
- En küçük eleman kalana kadar işleme devam ederiz.

Max-heap'te en büyük eleman köktedir; dizinin birinci gözü okunarak en büyük elemana tek hamlede erişilir. Küçükten büyüğe sıralamada en büyük eleman dizinin sonuna gitmelidir; bu yüzden $A[1]$ son elemanla takas edilir ve heap boyutu 1 azaltılır. Dizinin uzunluğu hâlâ 10 olabilir ama heap boyutu 9'a iner. Köke bilerek küçük bir eleman konduğu için heap özelliği bilerek bozulmuştur; boyutu 1 azalmış heap üzerinde MAX-HEAPIFY yapılır. MAX-HEAPIFY en kötü durumda en alttaki çocuğa kadar, yani yükseklik ($\lg n$) kadar takas yapar ve sıradaki en büyük elemanın tekrar kökte olmasını garanti eder. Bu işlem en küçük eleman köke gelene kadar sürer; sonunda dizi küçükten büyüğe sıralanmış olur.

### 5.3 Sözde kod ve karmaşıklık

```text
HEAPSORT(A, n)
  BUILD-MAX-HEAP(A, n)
  for i <- n downto 2 do
    exchange A[1] <-> A[i]
    MAX-HEAPIFY(A, 1, i - 1)
```

Slayttaki karmaşıklık dökümü (ekrandan, 01:00:00): BUILD-MAX-HEAP $O(n)$; for döngüsü $n - 1$ tekrar; takas $O(1)$; MAX-HEAPIFY $O(\lg n)$; toplam karmaşıklık $O(n \lg n)$.

Döngü $n$'den 2'ye kadar gider; birinci elemana tekrar bakmaya gerek yoktur, çünkü son adımdan sonra orada kalan elemanın en küçük olduğu zaten garantidir. Önce $O(n)$'lik heap oluşturma, sonra $n-1$ kez $O(1)$'lik takas ve $n-1$ kez $O(\lg n)$'lik MAX-HEAPIFY vardır. En büyük maliyet kalemi $(n-1) \lg n$ olduğu için toplam karmaşıklık $O(n \lg n)$'dir. Hoca, daha ayrıntılı bir zaman fonksiyonunda bunun yaklaşık $2n \lg n$ olabileceğini, heap üzerinde yapılan iyileştirmelerle ve farklı heap gerçeklemeleriyle daha iyi sonuçlar elde edildiğini söyledi. Heapsort hem ortalama hem en kötü durumda $O(n \lg n)$'dir; $O(n^2)$'den $O(n \lg n)$'ye inmek büyük bir kazançtır.

İleride böl ve yönet yöntemleriyle görülecek quick sort da ortalamada $O(n \lg n)$'dir. Ortalama durumda katsayıları daha küçük olduğu için genellikle heapsort'tan daha verimli olduğu söylenir; gerçek hayatta katsayılara bakınca daha iyi sonuç verir.

> **Ders sonrası not:** Hoca quick sort ile heapsort'un en kötü durum karmaşıklıklarının ikisinin de $O(n \lg n)$ olduğunu söyledi. Doğrusu, quick sort'un en kötü durumu $O(n^2)$'dir; $O(n \lg n)$ onun ortalama durumudur. Heapsort ise en kötü durumda da $O(n \lg n)$ kalır.

**Soru:** Exchange satırının karmaşıklığı $n-1$ olmalı değil mi; $n-1$ kez takas yapılmıyor mu? **Cevap:** Evet, döngü $n-1$ kez döner ve her turda $O(1)$'lik bir takas yapılır. Slaytta her satırın kendi maliyeti yazılmıştır. Asıl yük, $n-1$ kez yapılan $O(\lg n)$'lik MAX-HEAPIFY'dır; bu yüzden toplam $O((n-1) \lg n)$, kabaca $O(n \lg n)$ olur. Ders bir algoritma analizi dersi olmadığı için en büyük maliyet kalemi üzerinden kabaca hesap yapılır.

### 5.4 Örnek 1: Kitaptaki 10 elemanlı heap

Kitap örneği (ekrandan, 01:10:00), önceki bölümde oluşturulan 16, 14, 10, 8, 7, 9, 3, 2, 4, 1 heap'i ile başlar. Heap zaten hazır olduğu için birinci adım tamamlanmış sayılır. Heap'in en güzel yanı, $O(1)$'de, yalnızca birinci elemana bakarak verinin en büyük (ya da en küçük) elemanına erişmektir.

- 16 en büyük elemandır; ağacın son elemanı 1 ile takas edilir, bağı koparılır (heap boyutu 9). Köke gelen 1 için MAX-HEAPIFY: 1, 14 ve 10 arasında 14 yukarı çıkar; 1, 8 ve 7 arasında 8 yukarı çıkar; 1, 2 ve 4 arasında 4 yukarı çıkar. Yeni heap'in kökü 14'tür.
- 14, son eleman 1 ile takas edilir (heap boyutu 8). 1 köke gelir; 1, 8 ve 10 arasında 10 yukarı çıkar; 1, 9 ve 3 arasında 9 yukarı çıkar. Kök 10 olur.
- 10, son eleman 2 ile takas edilir. 2 köke gelir; 2, 8 ve 9 arasında 9 çıkar; 2, 1 ve 3 arasında 3 çıkar. Kök 9 olur.
- 9 takas edilir, 2 köke gelir; 2, 8 ve 3 arasında 8 çıkar; 2, 4 ve 7 arasında 7 çıkar. Kalan heap 8, 7, 3, 4, 2, 1'dir.
- 8 takas edilir, 1 köke gelir; 7 çıkar, sonra 4 çıkar. Kalan heap 7, 4, 3, 1, 2'dir.
- 7 son eleman 2 ile takas edilir; 2, 4 ve 3 arasında 4 çıkar; 2'nin çocuğu 1'den büyük olduğu için durulur. Kalan heap 4, 2, 3, 1'dir.
- 4, 1 ile takas edilir; 1, 2 ve 3 arasında 3 çıkar. Kalan heap 3, 2, 1'dir.
- 3, 1 ile takas edilir; 1 ve 2 kalır, 2 yukarı çıkar.
- 2, 1 ile takas edilir; $i = 2$'ye gelinmiş olur. Tek kalan eleman 1'dir; kalanların hem en büyüğü hem en küçüğüdür.
- Sonuç dizi: 1, 2, 3, 4, 7, 8, 9, 10, 14, 16 (ekrandan, 01:10:00; python ile doğrulandı).

Her adımda yapılan tek şey, kökteki en büyük elemanı söküp almak, yerine en alttaki elemanı koyarak heap'i bilerek bozmak ve kalanı tekrar heapify etmektir. Aynı işlem azalan dizi boyutuyla tekrarlanır ve sonuçta sıralı dizi oluşur.

### 5.5 Örnek 2: 2, 9, 7, 6, 5, 8

Bu örnek ağaç çizilmeden, dizi üzerinden gösterildi (ekrandan, 01:20:00). Dikey çizginin sağı sıralanmış kısımdır; altı çizili eleman o adımda işlem gören elemandır.

```text
Aşama 1 (heap oluşturma)    Aşama 2 (kök/max değiştirme)
2 9 7 6 5 8                 9 6 8 2 5 7
2 9 8 6 5 7                 7 6 8 2 5 | 9
2 9 8 6 5 7                 8 6 7 2 5 | 9
9 2 8 6 5 7                 5 6 7 2 | 8 9
9 6 8 2 5 7                 7 6 5 2 | 8 9
                            2 6 5 | 7 8 9
                            6 2 5 | 7 8 9
                            5 2 | 6 7 8 9
                            5 2 | 6 7 8 9
                            2 | 5 6 7 8 9
```

Aşama 1, Bölüm 4.3'teki heap oluşturmadır: önce 7, sonra 9, sonra 2 kontrol edilir ve 9, 6, 8, 2, 5, 7 heap'i elde edilir. Aşama 2'de kökteki 9 sona atılır; kalan 7, 6, 8, 2, 5 heapify edilince 8, 6, 7, 2, 5 olur. 8 sondan bir önceki yere atılır; kalan 5, 6, 7, 2 heapify edilince 7, 6, 5, 2 olur. 7 atılınca 2, 6, 5 kalır; heapify ile 6, 2, 5 olur. 6 atılınca 5, 2 kalır; 5 zaten büyüktür. 5 atılınca tek eleman 2 kalır. Sonuç: 2, 5, 6, 7, 8, 9 (python ile doğrulandı). Dizi statik ya da dinamik olabilir; ikisinde de heapsort $O(n \lg n)$ ile çalışır.

## 6. Öncelikli Kuyruk (Priority Queue)

### 6.1 Kavram ve bankamatik benzetmesi

Öncelikli kuyruk da bir heap uygulamasıdır ve kendi başına bir veri yapısı olarak düşünülebilir. Hoca bankalardaki sıra numaratörünü örnek verdi. Bir müşteri düğmeye basıp 367 numarayı alır; sonra gelen 368'i alır, yani daha düşük önceliklidir. Sonra biri kartını geçirir, sistem onu önemli bir müşteri olarak tanır ve 115 numarayı verir. 115 daha küçük olduğu için, sonra gelmesine rağmen öne geçer. Başka biri müşteri numarasını girip 100 numarayı alırsa en öne geçer; görevli düğmeye bastığında önce o çağrılır. (Hoca burada "100 numaralı adam" filmine gönderme yaptı.)

Bu örnekte elemanların bir anahtar değeri vardır; bilet üzerindeki numara gibi bu değer, elemanın önceliğini belirtir. Eleman bir işletim sistemi süreci ya da başka bir nesne olabilir. Anahtar değerlerle ilişkilendirilen elemanları tutan ve onları bu değerlere göre önceliklendirip o sırayla işleme sokan veri yapısına öncelikli kuyruk denir. Anahtarın büyük ya da küçük olmasına göre max-priority queue ya da min-priority queue kullanılır.

Normal bir kuyrukta (iki hafta önce görülen yapı) ilk giren ilk çıkar; numaratörde öne geçmek gibi bir durum yoktur. Hoca bunu yeni telefon çıktığında sabah erkenden kuyruğa girenlere benzetti. Kuyruktaki elemanların hizmet alma sırasını değiştirebilmek için bir anahtar değerle önceliklendirme gerekir. O zaman herhangi bir anda kuyruktaki en öncelikli elemanın kim olduğu hemen bulunabilmelidir.

### 6.2 Neden heap?

Heap'te en küçük ya da en büyük anahtar birinci gözde durduğu için "sıradaki gelsin" denince gelen eleman her zaman heap'in birinci gözündeki elemandır. Normal kuyrukta ekleme $O(1)$'dir; burada çıkarma yine kolaydır ama eklemede düzenin korunması gerekir. Ekleme ya da çıkarma (örneğin bir müşterinin vazgeçmesi) en kötü durumda ağacın yüksekliği kadar, yani $O(\lg n)$ sürer.

Öncelikli kuyruk illa heap ile yapılmak zorunda değildir; bir liste ya da sıralı bağlı liste ile de yapılabilir. Ama o zaman işlem karmaşıklığı $n$ mertebesinde olur. Heap ile $\lg n$ mertebesinde kalınır. Heap öncelikli kuyruk için tek çözüm değildir ama karmaşıklığı en düşük, en uygun çözümdür; bu yüzden derste öncelikli kuyruk heap ile gerçeklenir.

### 6.3 Max-priority queue işlemleri

Slayttaki tanım (ekrandan, 01:30:00):

- Max-priority-queue, max-heap ile gerçeklenir.
- `insert(s, x)`: x önceliğine sahip bir elemanı kuyruğa ekleme.
- `max(s)`: en büyük önceliğe sahip elemanı sorgulama.
- `extract_max(s)`: en büyük öncelikli elemanı kuyruktan çıkarma.
- `increase_key(s, x, k)`: x önceliğine sahip elemanın önceliğini k'ya çıkarma ($k \ge x$).
- Örnek: işletim sisteminde işlemleri (process) sıralamak için. Her işlemin bir önceliği vardır.
- Bir iş biterse ya da kesintiye uğrarsa, zamanlayıcı (scheduler) sıradaki en yüksek önceliğe sahip işlemi `extract_max` ile devreye alır.
- Zamanlayıcı herhangi bir anda `insert` ile yeni bir iş ekleyebilir.
- Gerektiğinde bir işin önceliği artırılabilir (ya da düşürülebilir).

Örneğin en yüksek puanı alan kişinin hediyesini önce seçmesi isteniyorsa max-heap kullanılır; "sıradaki gelsin" denince en yüksek anahtar değerli eleman gelir. İşletim sisteminde süreçlere en fazla belli bir süre (örneğin 30 saniye) çalışma hakkı verilebilir; süre dolunca ya da süreç uyku moduna geçince ya da kesintiye uğrayınca, zamanlayıcı sıradaki en yüksek öncelikli süreci CPU'ya alır. Kullanıcı bir komut verdiğinde herhangi bir anda yeni bir süreç belirli bir öncelikle kuyruğa katılabilir. Windows'ta görev yöneticisinden bir sürecin önceliği birkaç seviye arasında değiştirilebilir; bu da anahtar değerini artırma ya da azaltma işlemidir. Hoca bunu bankada müdürün tanıdığı bir müşteriyi sıranın önüne almasına da benzetti.

### 6.4 Min-priority queue

Bankamatik kuyruğunda en küçük numara en önceliklidir; bu durumda min-heap kullanılır, çünkü en küçük eleman köktedir. İşlemlerin adları değişir: `insert` aynı kalır; ilk elemana bakmak için `min`; elemanı çekmek için `extract_min`; önceliği artırmak (yukarı taşımak) için `decrease_key` kullanılır.

Bir örnek de olay simülatörüdür: olayların gerçekleşme zamanları anahtar olur ve önce olan olay önce işletilir. Bir olay gelecekte başka olayları tetikleyebilir ve bunların da öncelikleri olabilir. Yeni olaylar ya da yeni müşteriler geldikçe `insert` ile önceliklerine uygun seviyede heap'e yerleştirilirler (örneğin kart geçiren biri 200, daha az öncelikli biri 250, çok öncelikli biri 120 numarayı alabilir).

### 6.5 En büyük elemanı bulmak

Slayttaki fonksiyon (ekrandan, 01:35:00):

```text
HEAP_MAXIMUM(A)
    return A[1]
```

Kökün ne olduğunu görmek tek işlemdir; karmaşıklık $O(1)$'dir.

### 6.6 En büyük elemanı kuyruktan çıkarmak (EXTRACT-MAX)

Slayttaki adımlar ve akış diyagramı (ekrandan, 01:40:00):

- Heap boş olmamalı.
- Kök elemanın kopyası çıkarılır (max).
- Son düğüm kök düğümü yapılır.
- Bir az eleman sayısı ile MAX_HEAPIFY yapılır (heap boyutu 1 azaltılır).
- max değeri işlemler için çağırana döndürülür.
- Karmaşıklık: $O(\lg N)$.

Akış diyagramı metin olarak:

```text
START
  -> girdi: A, n
  -> karar: n >= 1 ?
       hayır -> STOP
       evet  -> max = A[1]
                A[1] = A[n]
             -> alt program çağrısı: MAX_HEAPIFY(A, 1, n-1)
             -> çıktı: max
             -> STOP
```

Kökün değeri sonradan ezileceği için önce geçici bir değişkende (max) saklanır; çağırana bu değer döndürülecektir. Köke konacak eleman, heap'in en alt düzeyindeki son elemandır; bunun önceki düzeylerdeki elemanlardan küçük olduğu bilinir. $A[1] = A[n]$ ataması ile köke bilerek küçük bir eleman konur ve max-heap özelliği bozulur. Sonra $n$ bir azaltılır ve MAX-HEAPIFY çağrılır; MAX-HEAPIFY kendini özyinelemeli olarak tekrar çağırabilir. Hoca, slayttaki diyagramda MAX_HEAPIFY kutusunun alt program (fonksiyon) çağrısı sembolü olduğunu, normalde kutuda bir çizgi daha olması gerektiğini belirtti. En büyük maliyet $\lg n$'e kadar inebilen MAX-HEAPIFY'dır; bir karşılaştırma daha eklense de ($\lg n + 1$) bu ihmal edilir ve EXTRACT-MAX en kötü durumda $O(\lg n)$ olur. Yani öncelikli kuyruktan bir elemanı çekip ona hizmet vermenin maliyeti ağacın yüksekliği kadardır.

Sayısal örnek (ekrandan, 01:45:00):

- Başlangıç heap'i dizide: 20, 15, 8, 10, 5, 7, 6, 2, 9, 1. Ağaçta 20 kök; 15 ve 8 çocukları; 15'in çocukları 10 ve 5; 8'in çocukları 7 ve 6; 10'un çocukları 2 ve 9; 5'in çocuğu 1'dir.
- 20 geçici değişkene alınır. Son eleman 1 köke yazılır, heap boyutu 9 olur.
- 1, 15 ve 8 arasında 15 büyüktür; 15 köke çıkar, 1 iner.
- 1, 10 ve 5 arasında 10 büyüktür; 10 yukarı çıkar, 1 iner.
- 1, 2 ve 9 arasında 9 büyüktür; 9 yukarı çıkar, 1 en alta iner.
- Sonuç: 15, 10, 8, 9, 5, 7, 6, 2, 1 olmak üzere 9 elemanlı heap (python ile doğrulandı). Küçük bir eleman olan 1, tekrar en sona gitmiş olur. Bir sonraki çekişte gelecek eleman 15'tir.

### 6.7 Anahtar değerini artırmak (INCREASE-KEY)

Örneğin bir müşteri 300 numarayı almışken beklemek istemeyip kartıyla tekrar numara alır ve önceliği artar. (Hoca bu kısımda önce min-priority queue gibi "300'den 100'e" diye anlattı, sonra max-priority queue'dan söz ettiğini belirterek değeri büyütme olarak düzeltti.) Yeni anahtar $k$, mevcut değerden büyük ya da ona eşit olmalıdır; eşitse zaten bir şey değişmez.

Bu kez heap tersten bozulur: aşağıda bir yerde, olmaması gereken büyük bir değer oluşur. Bu yüzden aşağı değil, yukarıya, ebeveynlere doğru bakılır. Yeni anahtar atandıktan sonra, düğüm kök değilken ($i > 1$) ve ebeveyni kendisinden küçükken, düğüm ebeveyniyle yer değiştirir ve bir üst düzeye çıkılır. En fazla köke kadar gidilir. Hoca animasyonda en alttaki 2 değerini 22 yaptı; 22 sırayla 10, 15 ve 20 ile yer değiştirip köke kadar çıktı.

INCREASE-KEY, MAX-HEAPIFY'ın tam ters mantığıyla çalışır. MAX-HEAPIFY'da yukarıya bilerek küçük bir eleman konup aşağı indirilir. Burada küçük bir eleman büyütüldüğü için yalnızca ebeveynlerle karşılaştırma yapılır; diğer çocuğa bakmaya gerek yoktur, çünkü ebeveyn her zaman çocuklarından büyük olmalıdır.

Kitap örneği (ekrandan, 01:50:00):

- Başlangıç heap'i: 16, 14, 10, 8, 7, 9, 3, 2, 4, 1. 9. gözdeki 4 değeri 15 yapılır.
- 15, ebeveyni 8 ile karşılaştırılır; 15 > 8, yer değiştirir.
- 15, ebeveyni 14 ile karşılaştırılır; 15 > 14, yer değiştirir.
- 15, ebeveyni 16 ile karşılaştırılır; 16 daha büyük olduğu için durulur. 15 artık 16'nın altındadır.
- Sonuç: 16, 15, 10, 14, 7, 9, 3, 2, 8, 1 (python ile doğrulandı).

Sol taraf aynı kalıp 6. gözdeki 9 değeri 15 yapılsaydı, 15 ebeveyni 10 ile yer değiştirir ve 16'nın sağ çocuğu olurdu. Kök 16, çocukları 14 ve 15 olurdu; bu da geçerlidir, yeter ki her düğüm ebeveyninden küçük olsun.

**Soru (sohbetten):** Dizi ile heap oluşturursak "parent = i/2, left = 2i, right = 2i+1" demek daha doğru olur; $n$'yi genellikle dizi ya da heap boyutu için kullanıyoruz. Bu bilgileri heap'i dizi ile kullanmak mı daha önemli, yoksa ikili ağaç ile mi? **Cevap:** İkisi aynı şeydir. Dizi, ikili ağacın bir gerçeklemesidir. Aynı yapı iki işaretçili klasik ikili ağaç olarak da kurulabilir: her düğüm sol ve sağ çocuğa bağlantı tutan bir struct olur, olmayan çocuk NULL'dır. Derste hızlı ve kolay olsun diye dizi kullanıldı. Heap bir ikili ağaçtır, hem de tam ikili ağaçtır; tek özel durumu, max-heap'te ebeveynlerin çocuklardan büyük, min-heap'te küçük olmasıdır.

### 6.8 Yeni eleman eklemek (INSERT)

Bankada numaratörden numara alan yeni müşteri gibi, kuyruğa yeni bir anahtar değerli eleman eklenecektir. Elde zaten aşağıdan yukarı taşıyan INCREASE-KEY fonksiyonu vardır. Adımlar:

- Heap boyutu 1 artırılır, çünkü yeni bir eleman gelmiştir.
- Yeni son elemanın anahtarına $-\infty$ atanır. Bu en düşük önceliktir ve heap'te en altta, en son eleman olmasını garanti eder; heap özelliği bozulmaz.
- Sonra INCREASE-KEY ile bu gözün değeri $k$ yapılır. Yeni değer daha büyükse eleman yukarı taşınır; ebeveyninden küçükse olduğu yerde kalır.

INCREASE-KEY $O(\lg n)$ olduğu için INSERT de $O(\lg n)$'dir.

## 7. Max-Priority Queue C Kodu

### 7.1 Tanımlar ve swap

Hoca sözde kodların yeterli olduğunu ama bir de C koduna bakmak istediğini söyledi (ekrandan, 01:55:00):

```c
int tree_array_size = 20;
int heap_size = 0;
const int INF = 100000;

void swap( int *a, int *b ) {
  int t;
  t = *a;
  *a = *b;
  *b = t;
}
```

Heap boyutu 0'dan başlar, en büyük dizi boyutu 20'dir. Sonsuz için basitlik adına 100000 gibi sabit bir değer kullanılmıştır; gerçek kodda `INT_MAX` gibi bir sabit kullanılabilir. `swap`, iki adresteki değeri geçici bir değişken üzerinden değiştirir.

### 7.2 Gezinti fonksiyonları

Heap içinde aşağı ve yukarı gezinmek için üç fonksiyon gerekir (ekrandan, 02:05:00):

```c
int get_right_child(int A[], int index) {
  if((((2*index)+1) < tree_array_size) && (index >= 1))
    return (2*index)+1;
  return -1;
}

int get_left_child(int A[], int index) {
    if(((2*index) < tree_array_size) && (index >= 1))
        return 2*index;
    return -1;
}

int get_parent(int A[], int index) {
  if ((index > 1) && (index < tree_array_size)) {
    return index/2;
  }
  return -1;
}
```

Sağ çocuk $2i+1$, sol çocuk $2i$, ebeveyn $i/2$ ile bulunur; ama bu bir kontrolle yapılır. Çocuk indisi dizi sınırları içindeyse ve indis 1 ya da daha büyükse çocuğun indisi döndürülür; değilse (örneğin yaprak bir düğümün altına inilmeye çalışılıyorsa) $-1$ döndürülür. Ebeveyne çıkarken indis 1'den büyük olmalıdır; indis 1 ise düğüm köktür ve daha yukarı çıkılamaz, bu durumda da $-1$ döndürülür.

**Soru:** `get_right_child` içindeki karşılaştırma `<` değil `<=` olmalı değil mi? **Cevap:** `tree_array_size` dizinin en büyük boyutudur, yani 20. Dizi sıfırıncı gözden başladığı için geçerli son indis 19'dur; `<=` olsaydı 21. eleman olurdu. Bu yüzden `<` kontrolü doğrudur.

### 7.3 max_heapify, build_max_heap ve extract_max

Bu fonksiyonların slaytları karelerde görünmüyor; aşağıdaki anlatım altyazıdan alınmıştır. <!-- BELİRSİZ: max_heapify, build_max_heap, extract_max, insert, print_heap ve main kodlarının tam metni karelerde yok. -->

`max_heapify` önce `get_left_child` ve `get_right_child` ile sol ve sağ çocuğun yerini alır. Başta en büyük olarak düğümün kendisi atanır; sol çocuk daha büyükse largest sol olur; sağ çocuk ondan da büyükse largest sağ olur. Largest bulunulan indise eşit değilse heap bozuktur: düğüm, largest ile `swap(&A[index], &A[largest])` biçiminde, adresler verilerek takas edilir. Takas edilen çocuğun altında da düzeltme gerekebileceği için, bu `if` bloğunun sonunda `max_heapify` largest indisinden başlayarak özyinelemeli çağrılır; sözde kodda da aynı yapı vardır.

`build_max_heap`, $heap\_size/2$'den başlayıp 1'e kadar (1 dahil) inerek çocuk sahibi bütün ebeveynler için `max_heapify` çağırır. Hoca, burada yalnızca sözde kodun C diline çevrildiğini, bir `int i` tanımı dışında yeni bir şey olmadığını söyledi.

`extract_max`, dizinin 1. gözünü geçici bir değişkene (max) alır, son elemanı birinci göze yazar, heap boyutunu bir azaltır ve birinci göz için `max_heapify` çağırır. Böylece boyutu bir azalmış heap'in max-heap olduğu garanti edilir; saklanan max değeri çağırana döndürülür. Derste yalnızca anahtar değerlerle çalışılır; gerçekte bu değerin arkasında müşteri bilgileri ya da süreç kimliği (process ID) gibi alanları olan bir struct bulunur ve anahtar yalnızca önceliği belirtir.

### 7.4 increase_key ve decrease_key

Slayttaki kod (ekrandan, 02:15:00):

```c
void increase_key(int A[], int index, int key) {
  A[index] = key;
  while((index>1) && (A[get_parent(A,index)] < A[index])) {
    swap(&A[index], &A[get_parent(A, index)]);
    index = get_parent(A, index);
  }
}

void decrease_key(int A[], int index, int key) {
  A[index] = key;
  max_heapify(A, index);
}
```

`increase_key` indisteki göze yeni değeri atar; indis 1'den büyük ve ebeveyn düğümden küçük olduğu sürece düğümü ebeveyniyle takas eder ve indisi ebeveyne taşıyarak bir üstteki ataya bakar. `decrease_key` ise max-priority queue'da bir elemanın önceliğini düşürür ("ceza aldın, sana daha sonra hizmet vereceğim" gibi). Yeni değer atandıktan sonra eleman, olması gerekenden daha yukarıda küçük bir değerle durur; bu yüzden o indisten `max_heapify` çağrılır ve eleman çocukların arasında inmesi gereken yere kadar iner.

### 7.5 insert, print_heap ve main

`insert` yeni anahtar değeriyle çağrılır: heap boyutunu bir artırır, son göze `-INF` koyar (böylece heap özelliği bozulmaz), sonra `increase_key` ile bu gözü yeni anahtara çıkarır. Yeni değerin aynı yerde mi kalacağı, yoksa bir ya da birkaç ebeveynle mi yer değiştireceği bilinmez; `increase_key` gerektiği kadar yukarı taşır. `print_heap` 1'den $n$'ye kadar bütün düğümleri yazdırır. `main` içinde 20'lik bir dizi tanımlanır; ardından birkaç `insert` yapılıp yazdırılır, örneğin bir elemanın değeri 22'ye artırılıp yazdırılır, başka biri 13'e azaltılıp yazdırılır, en büyük eleman yazdırılır, bir eleman çekilip yazdırılır.

> **Hocanın vurgusu:** Bu kodda bir kontrol eksiktir: `insert` içinde heap boyutu artırılırken `tree_array_size` aşılıp aşılmadığı kontrol edilmez. Kod sözde kodun doğrudan karşılığı olsun diye basit tutulmuştur, ama gerçek kodda heap boyutunun artırıldığı noktada en büyük boyuta ulaşılıp ulaşılmadığı mutlaka kontrol edilmelidir. Uç durum kontrolleri unutulmamalıdır.

Böylece bir öncelikli kuyruk uygulaması içinde heap'in oluşturulması, heapify edilmesi, eleman eklenmesi ve eleman değerinin değiştirilmesiyle ilgili bütün fonksiyonlar, gezinti fonksiyonlarıyla birlikte gösterilmiş oldu. Kodlar parça olarak verildiği için derlenmedi.

## 8. Alternatif Heap Oluşturma: Top-down

Önceki bölümde bottom-up yöntem (BUILD-MAX-HEAP) görülmüştü: $n/2$'den 1'e doğru giderek bütün ebeveynler heapify edilir ve bütün ağacın heap olduğu garanti edilir. Öncelikli kuyrukla birlikte yeni bir işlem öğrenildi: MAX-HEAP-INSERT. Bununla ikinci bir oluşturma yöntemi kurulur. Slayttaki iki yöntem (ekrandan, 02:20:00):

```text
BUILD-MAX-HEAP(A)                    BUILD-MAX-HEAP-2(A)
1 A.heap-size = A.length             1 A.heap-size = 1
2 for i = A.length/2 downto 1        2 for i = 2 to A.length
3   MAX-HEAPIFY(A, i)                3   MAX-HEAP-INSERT(A, A[i])
```

İkinci yöntemde heap boyutu 1 ile başlar; tek eleman zaten heap'tir. Sonra 2'den $n$'ye kadar gelen elemanlar teker teker eklenir (yani INCREASE-KEY ile yukarı taşınır). Birinci yönteme bottom-up denir, çünkü alttaki ebeveynden yukarıya doğru gidilir. İkincisine top-down denir, çünkü 1'den başlayıp 2, 3, ..., $n$'ye doğru dizide aşağı inilerek eleman eklenir.

Slayttaki soru: "İki yöntem, A = 1, 2, 3 giriş dizisi için aynı çıktıyı üretir mi?" Cevap hayırdır.

- Bottom-up: dizi 1, 2, 3. $\lfloor 3/2 \rfloor = 1$, yani tek ebeveyn köktür. 1, çocukları 2 ve 3 ile karşılaştırılır; en büyük 3 ile takas edilir. Sonuç: 3, 2, 1.
- Top-down: önce 1 eklenir. Sonra 2 eklenir: $-\infty$ değerli bir çocuk eklenip 2 yazılır, 2 > 1 olduğu için yer değiştirir; 2, 1 elde edilir. Sonra 3 eklenir: yeni çocuğa 3 yazılır, ebeveyni 2'den büyük olduğu için yukarı çıkar, 2 aşağı iner. Sonuç: 3, 1, 2.

İkisi de heap'tir (3 > 2 ve 3 > 1), ama farklı heap'lerdir. Her girdi için tek bir heap oluşacağı gibi bir şart yoktur. Bottom-up ve top-down yöntemlerinin aynı girdi için aynı heap'i üreteceği garanti edilemez; tesadüfen aynı çıkabilir ama farklı çıkma olasılığı yüksektir. Garanti edilen tek şey, bütün ebeveynlerin çocuklarından büyük olması, dolayısıyla en büyük elemanın kökte olmasıdır. Min-heap için aynı şeyler "büyüktür" yerine "küçüktür" okunarak geçerlidir; karşılaştırma ve atamalarda yalnızca yön değişir.

## 9. Huffman Ağacı

### 9.1 Problem: kayıpsız sıkıştırma

Dersin son konusu, heap'in günlük hayata yakın bir uygulaması olan Huffman ağacıdır (ekrandan, 02:25:00). Hoca Huffman'ı bilgisayar bölümlerindeki ikonik isimlerden biri olarak andı; veri sıkıştırma için geliştirdiği yöntem bugün de kullanılmaktadır. Zip gibi sıkıştırma araçlarında Huffman ağaçlarının türevleri kullanılır; derste anlatılan çok daha basit bir versiyondur.

Problem şudur: verilen bir girdi, herhangi bir kayba uğramadan daha küçük boyutta bir bilgiyle ifade edilebilir mi? Basitlik için verinin 8 bitlik (birer byte'lık) karakterlerden oluştuğunu varsayalım; örneğin harflerden oluşan 500 sayfalık, kabaca 500 KB'lık bir roman. Roman daha küçük bir halde başka bir yere aktarılmak isteniyor ve açıldığında bütün karakterlerin aynı sırayla birebir geri gelmesi isteniyor. Buna kayıpsız sıkıştırma denir: sıkıştırılıp gönderilince ağ trafiği azalır, algoritmanın tersi çalıştırılınca girdi aynen yeniden oluşturulur.

Algoritmanın tek temel dayanağı bir veri yapısıdır: öncelikli kuyruk, yani heap. Heap'in en küçük ya da en büyük değeri kökte tutma özelliği kullanılarak çok geçen karakterlere kısa, az geçenlere uzun kod atanır.

### 9.2 Temel fikir

Slayttaki ilkeler (ekrandan, 02:30:00):

- Veriyi kayıpsız sıkıştırma için karakterleri kullanım sıklıklarına göre önceliklendirir. Öncelikli kuyruk ile gerçekleştirebiliriz.
- En sık kullanılan karaktere en kısa kodu, en az kullanılan karaktere en uzun kodu verirsek, sabit kod uzunluğuna göre daha kısa bir çıktı üretebiliriz.
- Denk sıklıktaki karakterler aynı uzunluktaki kodu alacaktır.

Örneğin metinde A harfi milyon kez geçiyorsa ve 8 bit yerine 1 bit ile kodlanırsa, her A için 8'de 1'e inilir. A metnin %20'sini oluşturuyorsa, 500 sayfanın 100 sayfalık kısmı 8'de birine iner. Az kullanılan karakterlerin kodu 8 bitten uzun olabilir (örneğin 10 bit), ama o kadar az geçerler ki toplamda kayıp değil kazanç olur. Benzer frekanstaki karakterler (örneğin ikisi de 380 civarında geçen b ve d) benzer uzunlukta kodlar alır; bazıları 3, bazıları 4, 6 ya da 7 bitle kodlanır. Alıcının kodu çözebilmesi için ağacın kendisi de gönderilmelidir; bu bir ek yüktür (overhead).

### 9.3 Neden min-priority queue?

Çok geçen karakterin öncelikli olması gerektiği düşünülünce akla max-priority queue gelir. Ama Huffman ağacında tersiyle yola çıkılır. Kodlama ve sonrasında kod çözme aşaması vardır; max-priority queue ile başlanırsa ağaç ters kurulur, en az kullanılan karakter en kısa kodu alır, en çok kullanılan en aşağıda kalır. Bu yüzden kullanım sıklıklarına göre bir min-priority queue oluşturulur. En az rastlanan eleman kökte olur ve ilk işlenir; böylece sonuç ağacında en dipte yer alır. En sık rastlanan karakterler en son işlenir ve sonuç ağacında köke yakın yerlerde kalır; kökten başlanarak en kısa kod uzunluklarıyla erişilir.

### 9.4 Algoritma

- Alfabedeki bütün tekil karakterler frekanslarıyla bir min-priority queue'ya konur.
- Kuyruktan iki kez EXTRACT-MIN yapılır: en küçük ve ondan sonraki en küçük frekanslı düğümler (min1 ve min2) çekilir.
- Bu iki frekans toplanır. Toplam herhangi bir karaktere ait değildir; min1 ve min2'yi sol ve sağ çocuk olarak tutan bir ara düğüm (internal node) oluşturulur ve kuyruğa eklenir.
- Kuyrukta tek bir düğüm kalana kadar 2. ve 3. adımlar tekrarlanır.
- Kalan tek düğüm en yüksek frekanslı ara düğümdür ve Huffman ağacının kökünü oluşturur.

### 9.5 Örnek: a, b, c, d, e, f

Basitlik için 6 karakterli bir alfabe ve bu karakterlerden oluşan bir mesaj alınır. Frekanslar (ekrandan, 02:35:00): a = 5, b = 9, c = 12, d = 13, e = 16, f = 45. Min-priority queue'da elemanlar 5, 9, 12, 13, 16, 45 sırasıyla durur.

Hoca, ağacı kurmadan önce frekanslara gözle bakılmasını istedi: 5 ve 9 birbirine yakındır ve 10'dan küçüktür; 12, 13 ve 16 birbirine yakındır; 45 ise tek başına çok büyüktür. 45 kez geçen f harfi 8 bit yerine 1 bitle kodlanırsa her f için 7 bit, toplamda $45 \times 7 = 315$ bit kazanılır. Diğer karakterler 3 ya da 4 bitle kodlansa da kazanç devam eder. <!-- BELİRSİZ: Hocanın diğer karakterler için sözlü kazanç hesabı (205 bit, 56 bit gibi) altyazıda karışık; sayılar doğrulanamadı. --> Ağacı kodlamak için birkaç byte harcansa da toplamda, özellikle $7 \times 45$'ten büyük bir tasarruf elde edilir. Bunun için f'nin sonuç ağacında tepeye yakın kalması gerekir.

Adımlar (ekrandan, 02:35:00 ve 02:40:00):

- EXTRACT-MIN iki kez: a (5) ve b (9). Toplam 14; ara düğüm 14 kuyruğa eklenir. Kuyruk: 12, 13, 14, 16, 45. 14'ün altında a ve b durmaya devam eder.
- EXTRACT-MIN iki kez: c (12) ve d (13). Toplam 25; ara düğüm 25 eklenir. Kuyruk: 14, 16, 25, 45. İşaretçiler sayesinde c ve d'ye hâlâ erişilebilir.
- EXTRACT-MIN iki kez: ara düğüm 14 ve e (16). Toplam 30; ara düğüm 30 eklenir. Kuyruk: 25, 30, 45.
- EXTRACT-MIN iki kez: ara düğüm 25 ve ara düğüm 30. Toplam 55; kuyruk: 45, 55. Bu anda ağaçta 55'in sol çocuğu 25 (altında c ve d), sağ çocuğu 30 (altında 14 ve e; 14'ün altında a ve b) vardır.
- EXTRACT-MIN iki kez: f (45) ve ara düğüm 55. Toplam 100; ara düğüm 100 eklenir. Kuyrukta tek düğüm kaldığı için algoritma biter.

Sonuç ağacı metin olarak (soldaki kenar 0, sağdaki 1):

```text
100
├─0─ f:45
└─1─ 55
     ├─0─ 25
     │    ├─0─ c:12
     │    └─1─ d:13
     └─1─ 30
          ├─0─ 14
          │    ├─0─ a:5
          │    └─1─ b:9
          └─1─ e:16
```

Birleştirme sırası ve sonuç python ile doğrulandı.

**Soru:** Bu bir heap olmadı sanki; tam ikili ağaç değil. **Cevap:** Evet, bu bir heap değildir. Öncelikli kuyruktan yola çıkarak, oluşturulan ara düğümler kuyruğa eklene eklene bu ağaç elde edilir. Sonuç heap değil, sıradan bir ikili ağaçtır. İkili ağaç olması sayesinde her kenara 0 ya da 1 atanabilir ve karakterler kodlanabilir.

> **Ders sonrası not:** Hoca ağacı kurmayı bitirince "yine bir max-heap oluşturan bir ağaç" ifadesini kullandı. Öğrencinin sorusu üzerine de doğruladığı gibi Huffman ağacı heap değildir; her ara düğümün frekansı çocuklarının frekansından büyük olsa da ağaç tam ikili ağaç değildir.

### 9.6 Kodlar ve sıkıştırma oranı

Ağaçta sol çocuğa (sol işaretçiye) 0, sağ çocuğa 1 atanır. Kökten bir karaktere giden yol, o karakterin kodudur. Slayttaki kod tablosu (ekrandan, 02:45:00):

| Karakter | Frekans | Kod | Bit sayısı |
|---|---|---|---|
| f | 45 | 0 | 1 |
| c | 12 | 100 | 3 |
| d | 13 | 101 | 3 |
| a | 5 | 1100 | 4 |
| b | 9 | 1101 | 4 |
| e | 16 | 111 | 3 |

Örneğin c için kökten sağa (1), sonra sola (0), sonra yine sola (0) gidilir; 100 okunduğunda c olduğu anlaşılır. 101 yolu d'ye, 111 yolu e'ye, 1100 yolu a'ya, 1101 yolu b'ye götürür. Sekiz bitlik f yerine yalnızca 0 yazılır; c, d ve e üçer bitle, a ve b dörder bitle kodlanır. 0 ve 1'ler birbirine karışmaz; hiçbir kod başka bir kodun başlangıcı olmadığı için bit dizisi tek biçimde çözülür.

"ffeac" ifadesi (ekrandan, 02:50:00):

- 8 bitlik kodlama: $5 \times 8 = 40$ bit.
- Huffman kodu: `0 0 111 1100 100` = 12 bit.
- $12/40 = 3/10$, yani %30; yaklaşık %70 kazanç.

Bu sonuç python ile doğrulandı.

> **Ders sonrası not:** Hoca sözlü anlatımda a için önce "1 0 0" dedi; slayttaki tabloya ve karedeki hesaba göre a'nın kodu 1100'dür (4 bit). Toplam 12 bit bu doğru kodla elde edilir.

Hoca, bu örneğin çok kısa bir ifade olduğunu, frekanslara göre uzun bir metinde sıkıştırma oranının daha da yüksek olabileceğini, toplam kazancın böyle bir ağaç üzerinde toplam bit sayısıyla hesaplanabileceğini söyledi. Ağaç yapısının da (burada 11 düğüm) dizi ya da başka bir biçimde paketlenip karşıya gönderilmesi gerekir, çünkü alıcı kod çözme için ona ihtiyaç duyar. Ama %70 gibi bir sıkıştırma elde edilirken başa eklenen birkaç byte'lık ek yük önemli değildir.

> **Ek bilgi (derste anlatılmadı):** Mesajın tamamı (toplam 100 karakter) için Huffman kodlamasıyla gereken bit sayısı $\sum f_i \cdot \ell_i = 45 \cdot 1 + 12 \cdot 3 + 13 \cdot 3 + 5 \cdot 4 + 9 \cdot 4 + 16 \cdot 3 = 224$ bittir. Her karakter 8 bitle kodlansaydı 800 bit, 6 karakter için yeterli olan sabit 3 bitle kodlansaydı 300 bit gerekirdi.

### 9.7 Huffman C uygulaması

Hoca kendi bilgisayarındaki bir Huffman uygulamasını da ekranda gösterdi. <!-- BELİRSİZ: Kod ekranda gösterildi ama karelerde görünmüyor; aşağıdaki yapı ve fonksiyon adları altyazıdaki anlatımdan alındı. -->

- Ağaç düğümü (min-heap düğümü) bir karakter, onun frekansı ve sol ile sağ çocuk işaretçisi tutar.
- Min-heap ayrı bir struct'tır: sabit bir dizi yerine boyut, kapasite ve min-heap düğümü işaretçilerinden oluşan bir dizi (işaretçinin işaretçisi) tutar.
- Yardımcı fonksiyonlar: yeni düğüm oluşturma, min-heap oluşturma, swap, `min_heapify` (max-heapify ile aynı mantık; largest yerine smallest, sol ve sağ çocukla karşılaştırma, gerekirse takas ve özyinelemeli çağrı), `extract_min`, `insert_min_heap` (iki elemanı toplayıp heap'e geri eklemek için), `build_min_heap` ($(n-1)/2$'den 0'a kadar `min_heapify`; bu kodda dizi 0'dan başlar), yaprak kontrolü ve yazdırma.
- `build_huffman_tree` esas işi yapar: `extract_min` ile sol, yine `extract_min` ile sağ düğüm çekilir; frekansların toplamıyla yeni bir ara düğüm oluşturulur, sol ve sağ çocukları bu iki düğüm yapılır ve ara düğüm min-heap'e tekrar eklenir. Tek düğüm kalana kadar devam edilir.
- Kodları yazdırırken sola gidilince 0, sağa gidilince 1 eklenir.
- Ana fonksiyon aynı örnekle (a, b, c, d, e, f ve 5, 9, 12, 13, 16, 45) Huffman kodlarını oluşturan fonksiyonu çağırır.

Bu en temel ve en basit gerçeklemedir; daha verimli, gelişmiş Huffman versiyonları da vardır. Kod, algoritmanın nasıl çalıştığını göstermek için kodları ekrana 0 ve 1 karakterleri olarak yazdırır. Gerçek bir sıkıştırıcıda bit düzeyinde (bitwise) işlemler de yapılmalıdır. Hocanın özetiyle bu uygulama bir minimum heap uygulamasından başka bir şey değildir: derste görülen heap işlemleri akılcı biçimde kullanılır ve elde edilen ağaç kodlamaya tabi tutularak karakterler 8 bit yerine 1, 2, 3 bitle ifade edilir.

### 9.8 Bir öğrenci sorusu: dolu aralığa eleman eklemek

**Soru:** Öncelikli kuyruğa kökün çocuğu olarak bir düğüm eklemek istediğimizi düşünelim. Kök 20, çocukları 18 ve 19, onların çocukları 17 ve 16 olsun. Kök ile çocukları arasına girebilecek bütün sayılar alınmış; oraya verebileceğim bir sayı kalmamış oluyor. **Cevap:** Heap'te bir elemanı belirli bir yere "sokmak" diye bir şey yoktur. Gelen öncelik neyse, heapify edildiğinde ait olduğu seviyeye yerleşir; büyük olasılıkla 18 ya da 19 aşağı kayar ya da yeni değer daha aşağıda uygun bir yere oturur. Heap düzeni yalnızca ebeveyn-çocuk ilişkisiyle ilgilenir; eleman ebeveyninden küçük olabildiği yere gider. Belirli bir yere koymak isteniyorsa, örneğin 18 değerli düğümün değeri azaltılıp yeni gelen 18 ile eklenebilir; o zaman yeni eleman eski 18'in seviyesine gider. Hocaya göre bu, birini cezalandırıp yerine başkasını sokmak gibidir; istenirse yapılabilir.

## 10. Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): 2, 9, 7, 6, 5, 8 dizisinden bottom-up yöntemle max-heap oluşturun.

> **Çözüm:** $n = 6$, $i = 3$'ten başlanır. $i = 3$: 7 ile 8 takas edilir (2, 9, 8, 6, 5, 7). $i = 2$: 9 çocukları 6 ve 5'ten büyük, işlem yok. $i = 1$: 2 ile 9 takas edilir (9, 2, 8, 6, 5, 7), sonra 2 ile 6 takas edilir. Sonuç: 9, 6, 8, 2, 5, 7.

**Soru 2** (ekrandan, 00:45:00): 4, 1, 3, 2, 16, 9, 10, 14, 8, 7 dizisinden bottom-up yöntemle max-heap oluşturun.

> **Çözüm:** $i = 5$'ten 1'e kadar MAX-HEAPIFY: $i = 5$ işlem yok; $i = 4$: 2 ↔ 14; $i = 3$: 3 ↔ 10; $i = 2$: 1 ↔ 16, sonra 1 ↔ 7; $i = 1$: 4 ↔ 16, 4 ↔ 14, 4 ↔ 8. Sonuç: 16, 14, 10, 8, 7, 9, 3, 2, 4, 1.

**Soru 3** (ekrandan, 01:20:00): 2, 9, 7, 6, 5, 8 dizisini heapsort ile sıralayın.

> **Çözüm:** Heap: 9, 6, 8, 2, 5, 7. Sonra sırasıyla 9, 8, 7, 6, 5 sona atılır ve her seferinde kalan heapify edilir: 8 6 7 2 5 | 9 → 7 6 5 2 | 8 9 → 6 2 5 | 7 8 9 → 5 2 | 6 7 8 9 → 2 | 5 6 7 8 9. Sonuç: 2, 5, 6, 7, 8, 9.

**Soru 4** (ekrandan, 01:45:00): 20, 15, 8, 10, 5, 7, 6, 2, 9, 1 max-heap'inden EXTRACT-MAX yapın.

> **Çözüm:** 20 döndürülür. 1 köke konur, boyut 9 olur; 1 sırasıyla 15, 10 ve 9 ile yer değiştirir. Sonuç: 15, 10, 8, 9, 5, 7, 6, 2, 1.

**Soru 5** (ekrandan, 01:50:00): 16, 14, 10, 8, 7, 9, 3, 2, 4, 1 max-heap'inde 9. gözdeki 4 değerini 15'e artırın.

> **Çözüm:** 15, ebeveyni 8 ile, sonra 14 ile yer değiştirir; 16'dan küçük olduğu için durur. Sonuç: 16, 15, 10, 14, 7, 9, 3, 2, 8, 1.

**Soru 6** (ekrandan, 02:20:00): BUILD-MAX-HEAP (bottom-up) ve BUILD-MAX-HEAP-2 (top-down, MAX-HEAP-INSERT ile) yöntemleri A = 1, 2, 3 giriş dizisi için aynı çıktıyı üretir mi?

> **Çözüm:** Hayır. Bottom-up 3, 2, 1; top-down 3, 1, 2 üretir. İkisi de geçerli max-heap'tir.

**Soru 7** (ekrandan, 02:45:00 ve 02:50:00): a = 5, b = 9, c = 12, d = 13, e = 16, f = 45 frekansları için Huffman ağacını kurun, kodları bulun ve "ffeac" ifadesinin kaç bitle gönderileceğini hesaplayın.

> **Çözüm:** Birleştirmeler: 5 + 9 = 14, 12 + 13 = 25, 14 + 16 = 30, 25 + 30 = 55, 45 + 55 = 100. Kodlar: f = 0, c = 100, d = 101, a = 1100, b = 1101, e = 111. "ffeac" = `0 0 111 1100 100` = 12 bit; 8 bitlik kodlamada 40 bit. Oran %30, kazanç yaklaşık %70.

## Dersin Toparlaması

Bu derste heap veri yapısı ve uygulamaları baştan sona işlendi. İkili heap, heap şartını sağlayan bir tam ikili ağaçtır; max-heap'te en büyük, min-heap'te en küçük eleman köktedir ve bu elemana $O(1)$'de erişilir. Heap, 1'den başlayan bir dizide ebeveyn $\lfloor i/2 \rfloor$, çocuklar $2i$ ve $2i+1$ formülleriyle kolayca gerçeklenir; yüksekliği $\lg n$ mertebesindedir. Temel işlem MAX-HEAPIFY'dır ($O(\lg n)$); bunu son ebeveynden köke kadar uygulayan bottom-up BUILD-MAX-HEAP heap'i $O(n)$'de kurar. Elemanları tek tek INSERT eden top-down yöntem de geçerli bir heap kurar ama aynı girdi için farklı bir heap üretebilir.

Heapsort, heap'in kökündeki en büyük elemanı tekrar tekrar dizinin sonuna atıp kalanı heapify ederek $O(n \lg n)$'de sıralar. Öncelikli kuyruk, heap üzerinde `max`, `extract_max`, `increase_key` ve `insert` işlemleriyle (min karşılıklarıyla birlikte) gerçeklenir; ekleme ve çıkarma $O(\lg n)$ sürer, C koduyla da gösterildi. Son olarak Huffman ağacı, bir min-priority queue'dan en küçük iki frekansı çekip birleştirerek kuruldu; sık geçen karakterlere kısa, seyrek geçenlere uzun kodlar verilerek kayıpsız sıkıştırma sağlandı. Derste anlatılanlar, bir veri yapısını doğru seçmenin sıralama ve sıkıştırma gibi problemleri ne kadar verimli hale getirebileceğini gösterdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
