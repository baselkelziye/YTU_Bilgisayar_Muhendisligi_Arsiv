# Ders 2 Genişletilmiş Notu: Doğrusal Arama ve Algoritma Analizine Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. Doğrusal (Sıralı) Arama
- 3. Algoritma Analizi: Zaman ve Yer Karmaşıklığı
- 4. Doğrusal Aramada En İyi ve En Kötü Durum
- 5. Sıralı Dizi İçin Akış Diyagramı
- 6. İzleme Tablosu ile Analiz
- 7. Sınır Hatası ve Düzeltilmesi
- 8. Döngünün Sınırını Doğru Okumak
- 9. Örnek Sorular

## 1. Dersin Planı

Bu kayıt haftanın yaklaşık yarım saatlik kısa oturumudur. Hoca bu sürede soruları yanıtlayacağını ve "çok basit ama önümüzdeki haftaya hazırlık olacak" bir örnek yapacağını söyledi. Ders bir not uygulamasında elle yazılan bir sayfa üzerinden işlendi; başlık "Search Algorithms" ve ilk alt başlık "Linear (Sequential Search)" idi (ekrandan, 00:05:00). Ders boyunca hoca adım adım öğrencilere soru sordu ve akış diyagramını onların cevaplarıyla kurdu.

## 2. Doğrusal (Sıralı) Arama

Doğrusal arama (linear search), diğer adıyla sıralı arama (sequential search), bir dizinin elemanlarına baştan başlayarak tek tek bakıp aranan sayının dizide olup olmadığını, varsa hangi konumda olduğunu bulma yöntemidir. Hoca üç farklı dizi üzerinden bu yöntemin davranışının nasıl değiştiğini gösterdi (ekrandan, 00:10:00).

### 2.1 Sırasız ve tekrarsız dizi

İlk dizi `5 7 1 2 8 9` idi. Bu dizi sıralı değildir ve her eleman bir kez geçer (unique). 1 aranırsa bulunur, 3 aranırsa bulunamaz. Burada aranan değer bulunduğu anda iş biter; bulunamadığı sürece dizinin sonuna kadar bakmak gerekir.

### 2.2 Sırasız ve tekrarlı dizi

İkinci dizi `5 7 1 1 2 8` idi. Dizi yine sırasızdır ama 1 iki kez geçer. Bu durumda soru "1 var mı?" değil, "1 kaç kez geçiyor ve nerelerde?" olabilir. O zaman uygulanacak arama stratejisi farklıdır: 1'i ilk bulduğunuzda duramazsınız, veri setinin sonuna kadar bakmanız gerekir. Doğal olarak bu algoritmanın karmaşıklığı da farklı olur.

### 2.3 Sıralı dizi

Üçüncü dizi `1 2 3 5 7 8` idi (sorted array). Bu dizide 4 arandığını düşünelim. 3'ten sonra 5 geldiğinde 4'ün dizinin geri kalanında bulunma olasılığı ortadan kalkar; o yüzden geri kalan elemanlara bakmak anlamlı değildir. Burada sıralı veri setinin avantajı kullanılır ve algoritma "geri kalanına bakmamak" üzerine kurulur.

> **Hocanın vurgusu:** Bu tür "trikleri" yakalamanız gerekiyor. Veri yapıları dersinde bunları kendi algoritmalarınızda rahatça uygulayabiliyor olmanız önemlidir.

## 3. Algoritma Analizi: Zaman ve Yer Karmaşıklığı

Algoritmik akışa geçmeden önce hoca algoritma analizini kısaca tanıttı (ekrandan, 00:10:00). Algoritma analizi denince iki temel başlık akla gelmelidir:

- **Zaman karmaşıklığı (time complexity):** İki algoritma, işlemi yapma süreleri ya da işlemi tamamlamak için attıkları adım sayıları üzerinden karşılaştırılır.
- **Yer karmaşıklığı (space complexity):** Algoritmanın ne kadar bellek kullandığı hesaplanır.

Bu iki ölçüt arasında bir denge vardır: bazı algoritmalar daha kısa sürede sonuçlanır ama daha fazla bellek kullanır, bazıları ise daha az bellek kullanıp daha uzun sürede sonuçlanır. Ayrıntılar ilerideki algoritma derslerinde görülecektir.

Zaman karmaşıklığı ifade edilirken üç durumdan söz edilir:

- En iyi durum (best case)
- Ortalama durum (average case)
- En kötü durum (worst case)

Ortalama durum daha derin incelenmesi gereken bir konudur ve bu derste ayrıntısına girilmedi. Hocaya göre şimdilik en iyi ve en kötü durumu bilmek yeterlidir; bunlar bir algoritmanın en iyi ihtimalle ve en kötü ihtimalle kaç adımda sonuçlandığını ifade eder.

## 4. Doğrusal Aramada En İyi ve En Kötü Durum

### 4.1 En iyi durum

Hoca en iyi durumu sordu. Bir öğrenci önce bunun algoritmanın en kısa sürede sonuca ulaştığı hal olduğunu söyledi, sonra örnek üzerinden "aradığımızı ilk denemede bulursak tek seferde halletmiş oluruz" diye açıkladı. Hoca bunu genelleştirdi: bir arama işinde aranan elemanı ilk adımda bulma ihtimali her zaman vardır. Yani tasarlanan arama algoritması hangisi olursa olsun, en iyi durumda eleman birinci adımda bulunur.

### 4.2 En kötü durum

Bir öğrenci en kötü durumu, aranan elemanın dizide bulunmaması olarak açıkladı: bütün elemanlara tek tek bakılır, son elemana da bakılıp çıkılır; yani bir `for` döngüsüyle $n$ kez dönülür.

Hoca diziyi $n$ elemanlı kabul etti. Sırasız dizide 9 aranıyorsa ya da sıralı dizide 8 aranıyorsa, dizi sıralı da olsa sırasız da olsa bütün dizi kontrol edilmek zorundadır. En kötü durumdaki karmaşıklık Big-O gösterimiyle $O(N)$ olarak yazılır (ekrandan, 00:15:00). Big-O değeri büyük ölçüde döngülerin sayısıyla ve iç içe kaç döngü olduğuyla belirlenir; ayrıntısı sonraki hafta verilecektir.

### 4.3 Sıralı dizide en kötü durum nedir?

Hoca 4'ü arama örneğine döndü. Sırasız dizide 4 aranırsa sonuna kadar gidilir, mutlaka $n$ kontrol yapılır. Sıralı dizide 4 arandığında ise yalnız ilk üç eleman (1, 2, 3) geçilir ve 5'te durulur. Bu yüzden 4'ü aramak sıralı dizi için en kötü durum değildir.

> **Ders sonrası not:** Hoca sıralı dizide 4 aranırken "3 kontrol" yapıldığını söyledi. Döngü koşuluyla sayılırsa 1, 2, 3 ile yapılan üç karşılaştırmaya ek olarak 5 ile yapılan ve aramayı durduran dördüncü bir karşılaştırma da vardır. Fikir değişmez: dizinin geri kalanına bakılmaz.

Bir öğrenci sıralı dizide en kötü durumu doğru tanımladı: dizinin en sağındaki sayıdan daha büyük bir sayı aranıyorsa en kötü durum oluşur. Hoca bunu tamamladı: aşağıdaki sıralı dizide 9'u ya da 10'u aramak en kötü durumdur (son eleman 8'i aramak da bütün diziyi dolaşır). Sırasız dizide 4'ü aramak en kötü durum gibi görünse de sıralı dizide değildir.

Sonuçta iki dizinin en kötü durumu da $O(N)$'dir; ikisinde de en kötü durumda $n$ elemana bakmak gerekir.

**Soru (hocadan):** O halde sıralı olmanın avantajı nerede kullanılıyor?
**Cevap:** Aranan sayıdan daha büyük bir sayıya denk gelince işlem durdurulup "bu dizide yoktur" denebilir. Hoca bunu bir benzetmeyle büyüttü: bir milyon elemanlı bir dizide ilk beş elemana baktıktan sonra aranan değer artık geçilmişse, geri kalan elemanlara (bir milyondan beş eksiği) bakmaya gerek kalmaz. En kötü durum karmaşıklıkları eşit olsa da sıralı diziye göre tasarlanan algoritma bu avantajı kullanır.

## 5. Sıralı Dizi İçin Akış Diyagramı

Ardından hoca sıralı dizide doğrusal arama için bir akış diyagramı çizdi ve her adımı öğrencilere sordu.

### 5.1 Diyagramın kurulması

Başlangıç `START` ovaliyle yapıldı, ardından giriş kutusuna `N, A[N], X` yazıldı: $N$ elemanlı bir $A$ dizisi ve aranan eleman $X$ (ekrandan, 00:15:00). Dizinin sıralı verildiği varsayıldı.

Bir öğrenci sonraki adımda bir `while` döngüsü kurulması gerektiğini söyledi. Hoca önce `I = 0` atamasını koydu, sonra döngü koşulunu öğrenciyle birlikte belirledi. Koşulun iki parçası oldu: `I < N` ve `A[I] < X` (öğrenci "eşit değilse" ile "küçükse" arasında kaldı; sıralı dizinin avantajını kullanmak için "küçükse" seçildi). Döngünün gövdesi, öğrencinin önerisiyle, `I`'yı bir artırmaktır; akış diyagramında bu `I = I + 1` diye yazılır ve akış döngü koşuluna geri döner.

Döngüden çıkıldığında ne kontrol edileceği başka bir öğrenciye soruldu. Cevap: bir `if` ile `A[I]`'nın `X`'e eşit olup olmadığına bakılır, yani aranan sayı bulundu mu yoksa geçildi mi. Eşitse konum `I` yazdırılır, değilse `'Not found'` yazdırılır, ardından `STOP`.

Diyagramın tamamı şöyledir (ekrandan, 00:25:00):

```text
START
  |
  v
[ giriş: N, A[N], X ]
  |
  v
[ I = 0 ]
  |
  v
< I < N AND A[I] < X > --doğru--> [ I = I + 1 ] --> (koşula geri dön)
  |
 yanlış (döngüden çıkış)
  |
  v
< A[I] = X >
  |-- T --> [ yazdır: I ]
  |-- F --> [ yazdır: 'Not found' ]
  |
  v
STOP
```

## 6. İzleme Tablosu ile Analiz

Hoca önceki derste olduğu gibi değişkenleri sütun olarak yazarak (I, N, X, A[I]) algoritmayı elle izledi (ekrandan, 00:20:00). Dizi `1 2 3 5 7 8`, indisler 0-5, $N = 6$.

### 6.1 Bulunmayan eleman: X = 4

| I | $I < 6$ | A[I] | $A[I] < 4$ | Sonuç |
|---|---|---|---|---|
| 0 | evet | 1 | evet | I = 1 |
| 1 | evet | 2 | evet | I = 2 |
| 2 | evet | 3 | evet | I = 3 |
| 3 | evet | 5 | hayır | döngüden çık |

Döngüden çıkınca $A[3] = 4$ mü diye bakılır; $5 \ne 4$ olduğu için çıktı `'Not found'` olur.

### 6.2 Bulunan eleman: X = 8

Hoca aynı tabloyu $X = 8$ için yeniden işledi (ekrandan, 00:20:00 ve 00:25:00). Bu sırada tabloda yanlış yazdığı bir değeri düzeltti ($A[4]$ değeri 7'dir).

| I | $I < 6$ | A[I] | $A[I] < 8$ | Sonuç |
|---|---|---|---|---|
| 0 | evet | 1 | evet | I = 1 |
| 1 | evet | 2 | evet | I = 2 |
| 2 | evet | 3 | evet | I = 3 |
| 3 | evet | 5 | evet | I = 4 |
| 4 | evet | 7 | evet | I = 5 |
| 5 | evet | 8 | hayır | döngüden çık |

$A[5] = 8$ olduğu için çıktı bulunduğu konum olan `5` olur. Bu, elemanın dizinin sonunda olduğu durumdur.

### 6.3 En büyükten büyük eleman: X = 9

Bu kez $A[5] = 8 < 9$ olduğu için döngüye bir kez daha girilir ve `I` 6 olur. $6 < 6$ yanlış olduğu için döngüye girilmez, akış `A[I] = X` kontrolüne gider; ama bu kontrol `A[6]` gözüne bakar.

**Soru (hocadan):** Burada nasıl bir durum oluşur?
**Cevap:** Bir öğrenci, C dilinde dizinin sonunda böyle bir alan ayrılmadığı için hata verildiğini, bunun adının segmentation fault olduğunu söyledi. Hoca bunu doğruladı: kullanmak için izin alınmamış bir göze (6. göze ya da başka bir örnekte 7. göze) erişilmeye çalışılıyor. Hocaya göre bu platforma bağlıdır; ANSI standartlarına göre yazılmış bir kodda segmentation fault alınır, ama Windows gibi bazı platformlar bunu görmezden gelebilir ya da o alanı erişime açabilir.

> **Ders sonrası not:** C standardına göre dizi sınırı dışına erişim tanımsız davranıştır (undefined behavior); segmentation fault garanti değildir. Dizinin hemen bir sonrasındaki göz okunduğunda program çoğu zaman çökmez, yalnız anlamsız bir değer okur. Bu yüzden sınır hatası her zaman görünür olmaz ve özellikle dikkat ister.

## 7. Sınır Hatası ve Düzeltilmesi

Hoca, akış diyagramında neyin değiştirilmesi gerektiğini sordu. Ders boyunca birkaç öneri denendi; hoca "çok kolay dediğimiz bir algoritmayı hâlâ konuşuyoruz ve istediğimiz cevabı alamadık; bu yüzden bu tür basit algoritmalarla başladık" diyerek bu tartışmanın amacını vurguladı.

### 7.1 Öneri: döngüden sonra I'yı kontrol etmek

Bir öğrenci önce döngüden sonra `I`'nın $N$'den büyük olup olmadığının kontrol edilmesini önerdi. Hoca bunun iki ayrı koşul kontrolü gerektireceğini belirtti ve döngüden hangi koşul yüzünden çıkıldığının konuşulması gerektiğini söyledi. Bu yol tartışmada kesin bir çözüme bağlanmadı.

### 7.2 Öneri: `I <= N`

Bir başka öğrenci `I < N` yerine `I <= N` yazılmasını önerdi. Hoca öneriyi hemen denedi: $I = 6$ olduğunda $6 \le 6$ doğru olur ve koşulun ikinci kısmı `A[6] < X` yine dizi dışındaki göze erişir. Yani bu değişiklik sorunu çözmez, aksine erişimi döngü koşulunun içine taşır.

### 7.3 Kabul edilen çözüm: `I < N-1`

Bir öğrenci önce "küçük eşit $N-1$" dedi; hoca bunun $I < N$'den farkı olmadığını sordu. Öğrenci kendini düzeltti: koşul `I < N-1` olursa son elemanı yine kontrol eder ama sorun çıkaran 6. göze erişmez. Diyagramdaki koşul `I < N-1 AND A[I] < X` olarak değiştirildi (ekrandan, 00:30:00) ve hoca öneriyi örnekle sınadı.

- $X = 9$: `I` 5'e kadar artar. $I = 5$ iken $5 < 5$ yanlıştır ($6 - 1 = 5$), döngüden çıkılır. `if` kutusunda $A[5] = 9$ mu diye bakılır; $8 \ne 9$ olduğu için `'Not found'` yazılır. Sınır dışı erişim olmaz.
- $X = 8$: `I` yine 5 iken döngüden çıkılır. $A[5] = 8$ doğru olduğu için `5` yazılır ve program sonlanır.
- $X = 4$: $I = 3$ iken $A[3] = 5 < 4$ yanlış olduğu için çıkılır; $A[3] \ne 4$, `'Not found'`. Bu durum değişiklikten etkilenmez.

Değişikliğin nedeni şudur: koşul $I < N$ olsaydı, en büyükten büyük bir değer arandığında `I` değeri 6'ya çıkar ve döngüden sonraki kontrol, dizi yalnız 5. indise kadar ayrıldığı halde `A[6]`'ya erişirdi. $N-1$ sınırıyla `I` en fazla $N-1$ olur; son eleman döngüde değil, döngüden sonraki eşitlik kontrolünde sınanır.

> **Hocanın vurgusu:** Sınırlarla ilgili $N$, $N-1$, $N-2$ seçimlerine dikkat etmek gerekir. Önceki derste selection sort'un sınırları konuşulurken de aynı nokta vurgulanmıştı.

> **Ek bilgi (derste anlatılmadı):** Bu düzeltilmiş akış $N \ge 1$ varsayar. Dizi boşsa ($N = 0$) döngüye girilmez ama ardından `A[0]` okunur; böyle bir girdi ayrıca kontrol edilmelidir. Sınanan durumların hepsi (4, 8, 9, ilk eleman 1 ve ilk elemandan küçük 0) bu not hazırlanırken Python ile izlenip doğrulandı.

## 8. Döngünün Sınırını Doğru Okumak

**Soru:** İlk başta `I` sıfırdan başlatılıyor ve hemen döngüye giriliyor; sanki `A[0]` kontrol edilmiyor, `A[0] = X` için doğru/yanlış kontrolü yapılmıyor gibi. Yanlış mı görüyorum?
**Cevap:** `A[I] < X` kontrolü zaten döngü koşulunda yapılıyor ve `I` o sırada henüz değişmiyor, yani `A[0]` döngü koşulunda sınanıyor. Asıl karışıklık, döngüden çıkılan noktadan sonraki `A[I] = X` kontrolünün döngünün içinde sanılmasından kaynaklanıyor. Döngüden çıkılan yerden itibaren artık döngünün dışındayız; WHILE kutusunun nerede başlayıp nerede bittiği unutulmamalıdır.

> **Hocanın vurgusu:** Bu çok ciddi dikkat edilmesi gereken bir noktadır. Bazen yalnız dikkatsizlikten değil, çizimin görünüşü gibi başka sebeplerden de akış diyagramı yanlış yorumlanabilir.

## 9. Örnek Sorular

**Soru 1** (ekrandan, 00:10:00; derste sözlü, 00:09:05): Doğrusal aramada best case, average case ve worst case nedir? `5 7 1 2 8 9` (sırasız) ve `1 2 3 5 7 8` (sıralı) dizileri üzerinden açıklayın.

> **Çözüm (derste verildi):** En iyi durumda aranan eleman ilk adımda bulunur. En kötü durumda $n$ elemanın hepsine bakılır ve karmaşıklık $O(N)$ olur; bu iki dizi için de geçerlidir. Sırasız dizide bulunmayan bir değeri (ör. 4) ya da son elemanı (9) aramak en kötü durumdur. Ortalama durum bu derste incelenmedi.

**Soru 2** (derste sözlü, 00:12:33): Sıralı dizi `1 2 3 5 7 8` için en kötü durum nedir? 4'ü aramak neden en kötü durum değildir?

> **Çözüm (derste verildi):** 4 arandığında 5'e gelinince durulur, dizinin geri kalanına bakılmaz. En kötü durum son elemanı (8) ya da en büyük elemandan büyük bir değeri (9, 10) aramaktır; o zaman bütün dizi dolaşılır.

**Soru 3** (derste sözlü, 00:13:21): Hem sıralı hem sırasız dizide en kötü durum $O(N)$ ise sıralı olmanın avantajı nerede kullanılır?

> **Çözüm (derste verildi):** Aranan değerden büyük bir elemana gelinince arama durdurulup "yok" denebilir. Bir milyon elemanlı bir dizide ilk beş elemandan sonra durulabiliyorsa geri kalanına bakılmaz.

**Soru 4** (ekrandan, 00:20:00 ve 00:25:00): Dizi `1 2 3 5 7 8`, $N = 6$. Koşulu `I < N AND A[I] < X` olan akış diyagramını $X = 4$, $X = 8$ ve $X = 9$ için izleme tablosuyla izleyin. Hangi durumda sorun çıkar?

> **Çözüm (derste verildi):** $X = 4$ için `I = 3`'te çıkılır, `'Not found'`. $X = 8$ için `I = 5`'te çıkılır, çıktı `5`. $X = 9$ için `I` 6 olur ve döngü sonrasındaki `A[I] = X` kontrolü dizi dışındaki `A[6]` gözüne erişir (C'de segmentation fault riski).

**Soru 5** (derste sözlü, 00:23:44; ekrandan, 00:30:00): Akış diyagramında neyi değiştirirseniz sınır dışı erişim riskini ortadan kaldırırsınız?

> **Çözüm (derste verildi):** `I <= N` çözüm değildir, çünkü `A[6] < X` bu kez döngü koşulunda okunur. Doğru değişiklik koşulu `I < N-1 AND A[I] < X` yapmaktır. $X = 9$ için `I = 5`'te çıkılır, $A[5] \ne 9$, `'Not found'`; $X = 8$ için $A[5] = 8$, çıktı `5`.

## Dersin Toparlaması

Bu derste algoritma analizinin iki türü olduğu görüldü: zaman karmaşıklığı ve yer karmaşıklığı. Zaman karmaşıklığı için en iyi, ortalama ve en kötü durum tanımlandı; derste daha çok en kötü durum üzerinde durulacağı, bunun Big-O gösterimiyle ifade edileceği ve Big-O değerinin belirlenmesinde döngülerin belirleyici olduğu söylendi. Doğrusal aramanın sırasız ve sıralı dizilerdeki farkı konuşuldu: iki durumda da en kötü durum $O(N)$'dir, ama sıralı dizide aranan değer geçildiğinde arama erken bitirilebilir. Tekrarlı elemanlar varsa ve bütün geçişler isteniyorsa dizinin tamamına bakılması gerektiği belirtildi.

Sıralı dizi için kurulan akış diyagramı izleme tablosuyla sınandı ve sınır değerlerinin ne kadar kritik olduğu görüldü: `I < N` koşulu en büyükten büyük bir değer arandığında dizi dışına erişime yol açıyordu; `I < N-1` sınırı bu riski ortadan kaldırdı. Big-O gösterimi ve analiz ayrıntıları sonraki haftanın konusu olarak bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
