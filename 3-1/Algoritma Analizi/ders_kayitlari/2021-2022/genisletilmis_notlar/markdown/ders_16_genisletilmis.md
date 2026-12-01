# Ders 16 Genişletilmiş Notu: Topolojik Sıralama, Geri İzleme ve Dal ve Sınır Yöntemine Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Topolojik Sıralama Problemi
- 2. DFS ile Topolojik Sıralama
- 3. Azalt ve Yönet ile Topolojik Sıralama
- 4. Geri İzleme (Backtracking) Yaklaşımı
- 5. Alt Küme Toplamı Problemi
- 6. n-Vezir Problemi
- 7. Dal ve Sınır Yöntemine Giriş: Atama Problemi
- Örnek Sorular
- Dersin Toparlaması

## 1. Topolojik Sıralama Problemi

Bu haftanın ilk konusu topolojik sıralamadır (topological sort). Bu problemde birbirine bağlı, birbirinin ön koşulu olan işlerin hangi sırayla yapılacağı bulunur. Hoca iki gündelik örnek verdi. Birincisi ders seçimidir: bazı derslerin ön koşulu vardır ve önce o dersleri almak gerekir. İkincisi yazılım kurulumudur: bir yazılımın bağımlılıkları (dependency) varsa önce onlar kurulur, sonra yazılımın kendisi. Topolojik sıralama, bu tür ön koşullu durumlar arasındaki ilişkiyi kurup hangi adımların hangi sırayla izleneceğini belirleyen yaklaşımdır.

### 1.1 Örnek: ön koşullu dersler

Hoca tahtaya şu tabloyu yazdı (ekrandan, 00:15:00):

| Ders | Ön koşul |
|---|---|
| C1 | yok |
| C2 | yok |
| C3 | C1, C2 |
| C4 | C3 |
| C5 | C4, C3 |

Birçok problemde olduğu gibi burada da bileşenler arasındaki ilişki bir graf ile temsil edilir. Her ders bir düğümdür. İlişki yönlüdür (directed): bir düğüm diğerine bağlıdır, o olmadan ilerleyemez. Ok, ön koşul olan dersten ona bağlı derse doğru çizilir. Ortaya çıkan yönlü graf (ekrandan, 00:15:00):

```text
C1 --> C3
C2 --> C3
C3 --> C4
C3 --> C5
C4 --> C5
```

Bu grafta çözülmek istenen soru şudur: dersler hangi sırayla alınırsa ders programı ön koşul sorunu yaşanmadan tamamlanır? C3, C4 ve C5 ile başlanamaz, çünkü her birinin bir ön koşulu vardır. Bu yüzden ya C1 ya da C2 ile başlamak gerekir. İkisi de geçerli bir seçenek olduğundan topolojik sıralama problemlerinde tek bir çözüm değil, birden fazla çözüm olabilir.

### 1.2 Çözümsüz durum: döngü

Hoca öğrencilere problemin çözümsüz olabileceği bir durum olup olmadığını sordu. Sohbetten "her dersin ön koşulu varsa" cevabı geldi; hoca bunun neredeyse doğru olduğunu, ama şöyle ifade etmenin daha uygun olduğunu söyledi: örnekteki graf döngüsüzdür (acyclic). Eğer C3, C4'e; C4, C5'e; C5 de C3'e bağlı olsaydı graf içinde bir döngü (cycle) oluşurdu (ekrandan, 00:20:00):

```text
C3 --> C4 --> C5 --> C3
```

Bu durumda C4 için C3, C5 için C4, C3 için de C5 tamamlanmış olmalıdır; hiçbiri ilk alınamaz ve bir kilitlenme (deadlock) oluşur.

> **Hocanın vurgusu:** Ön koşullardan oluşturulan grafta bir döngü varsa problemin çözümü yoktur. Topolojik sıralamanın çözülebilmesi için graf mutlaka yönlü ve döngüsüz (directed acyclic graph) olmalıdır.

Problem için literatürde sıkça kullanılan iki yaklaşım vardır: DFS (derinlik öncelikli arama) ve azalt ve yönet (decrease-and-conquer).

## 2. DFS ile Topolojik Sıralama

Hoca, DFS'yi hatırlatarak yığın (stack) üzerinden ilerledi. Önce yanlış bir yerleştirme önerdi: C1, sonra C2, sonra C3 diye yığına koymak doğru mu? Bir öğrenci bunun doğru olmadığını, C1'den C3'e gidilmesi gerektiğini, C2'nin eklenmeyeceğini söyledi. Hoca da DFS mantığında bağlantıların izlenmesi gerektiğini onayladı.

Adımlar (ekrandan, 00:20:00):

- C1'den başlanır, bağlantılar izlenerek sırayla push yapılır: C1, C3, C4, C5.
- C5'ten gidilebilecek ziyaret edilmemiş bir düğüm kalmadığı için DFS'nin pop adımı uygulanır: C5 çıkar.
- C4'e dönülür; ziyaret edilmemiş komşusu yoktur, C4 de çıkar. Sonra C3 çıkar.
- Yığında C1 kalır. Hoca C1'in mi çıkacağını, yoksa üstüne C2'nin mi ekleneceğini sordu. C1 çıkar, çünkü C1'den ulaşılabilecek ziyaret edilmemiş başka bir eleman yoktur; C2 C1'e bağlı değildir.
- Yığın boşalınca ziyaret edilmemiş C2 eklenir; gidilecek başka düğüm kalmadığı için o da çıkar.

Çıkış sırası (popping-off order) C5, C4, C3, C1, C2 olur. Bu sıranın tersi yazıldığında topolojik sıralama tamamlanır:

$$C2,\ C1,\ C3,\ C4,\ C5$$

Bu sıra, öğrenciye derslerin ön koşul sorunu yaşanmadan hangi sırayla alınacağını verir. (Sonuç python ile de doğrulandı.)

### 2.1 Karmaşıklık

Hoca DFS ile topolojik sıralamanın karmaşıklığını sordu ve cevabın girdinin nasıl verildiğine bağlı olduğunu söyledi. Bu, DFS'nin kendi karmaşıklığıyla aynıdır:

- Komşuluk matrisi (adjacency matrix) verilirse $\Theta(|V|^2)$, burada $V$ düğüm kümesidir.
- Komşuluk listesi (adjacency list) verilirse $\Theta(|V| + |E|)$, yani düğüm ve kenar sayılarının toplamı.

## 3. Azalt ve Yönet ile Topolojik Sıralama

### 3.1 Azalt ve yönet nedir

Hoca bu yaklaşımı ikili arama (binary search) üzerinden hatırlattı: ikili aramada her adımda problemin yarısı elenir. Aranan sayı baktığımız sayıdan büyükse sağ yarıya, küçükse sol yarıya gidilir ve diğer yarı artık hedef değildir. Azalt ve yönet, her adımda girişi belli bir oranda azaltarak çözüme gitmektir. Böl ve yönetten (divide-and-conquer) farkı şudur: böl ve yönette bölünen her iki parça için de iş yapılır; azalt ve yönette ise elenen, işe yaramayacak kısımla artık hiçbir iş yapılmaz.

### 3.2 Graf üzerinde uygulama

Hoca aynı grafta bu yaklaşımın nasıl uygulanacağını sordu. Bir öğrenci düğümleri tek tek çıkarmayı önerdi; hangi düğümden başlanacağı sorusuna da "ok gelmeyen düğüm" diye cevap verdi. Graf açısından içine ok girmeyen düğümler, problem açısından ön koşulu olmayan dersler başlangıç adaylarıdır.

Adımlar (ekrandan, 00:25:00):

- İçine ok girmeyen C1 seçilir, sıraya yazılır ve kenarlarıyla birlikte graftan silinir.
- Kalan grafta içine ok girmeyen C2'dir; yazılır ve silinir.
- Kalan grafta içine ok girmeyen C3'tür; yazılır ve silinir.
- C4 ve C5 kalır; içine ok girmeyen C4'tür, sonra C5 kalır.

Sonuç C1, C2, C3, C4, C5 olur. Başlangıçta C2 seçilseydi C2, C1, C3, C4, C5 elde edilirdi. Her ikisi de geçerli bir topolojik sıralamadır. Bazı problemlerde bütün seçenekler istenebilir, bazılarında tek bir sonuç yeterlidir.

### 3.3 Komşuluk matrisiyle uygulama

Hoca, girdi bir komşuluk matrisi olduğunda bir düğüm elendikten sonra ne yapılması gerektiğini sordu. Bir öğrenci, düğümün bağlı olduğu bütün değerlerin -1 yapılabileceğini söyledi. Hoca bunu onayladı: -1 ya da 0 yapılabilir; önemli olan bağlantının koparıldığını gösteren bir işaret koymaktır. O düğümün bütün bağlantıları kopunca kalan düğümlerden hangisinin aday olduğu ortaya çıkar ve bir sonraki turda o değerlendirilir.

Hoca bu yöntemin matris ve liste için karmaşıklığını hesaplamayı ve aralarında fark olup olmadığını değerlendirmeyi öğrencilere bıraktı (bkz. Örnek Sorular).

### 3.4 Soru-cevap

**Soru:** C1 ve C2'nin ikisi birden mi C3'ün ön koşulu, yoksa biri yeterli mi? **Cevap:** C3'ü alabilmek için hem C1'in hem C2'nin tamamlanmış olması gerekir; yalnız C1 yetmez. Yazılım kurulumunda da bir yazılımdan önce birkaç başka yazılımın kurulması gerekebilir; bu özellikle işletim sistemi düzeyinde ya da Android Studio ile mobil programlamada görülür. C3'e iki ok girdiği için iki koşul da sağlanmalıdır. Aynı şey iki ok giren C5 için de geçerlidir.

Hoca ayrıca, komşuluk listesi verildiğinde bir dersin kaç ön koşulu olduğunun, bütün derslerin ön koşul sayılarının ya da en çok ön koşulu olan dersin kolayca hesaplanabileceğini ekledi.

## 4. Geri İzleme (Backtracking) Yaklaşımı

### 4.1 Labirent benzetmesi

Geri izleme, derinlik öncelikli aramanın budama (pruning) ile kullanılmasıdır (DFS with pruning). Hoca bunu bir labirentle anlattı (ekrandan, 00:30:00): fare başlangıç noktasındadır ve her adımda yeni bir konuma geçer. Bir kavşakta iki yol varsa birini seçer. Seçtiği yolda duvara (wall) çarparsa geri döner ve kavşaktaki diğer seçeneği dener; o da duvara çıkarsa seçenek kalmayan noktaya kadar geri gelir. Sonunda doğru tarafa gidince çıkışa (exit), yani çözüme ulaşır.

Labirentte duvar baştan verilir. Sonraki problemlerde ise "duvar", kısıtların (constraint) sağlanmadığı noktadır. O noktadan sonraki seçenekler çözüm olmaktan çıkar; budama orada yapılır ve ağaçta o yolun devamına bakılmaz. Böylece DFS ağacın sonuna kadar inerken, çözüm olasılığı ortadan kalkan noktalarda durulur. Bu, karşılaştırma ve kontrol sayısında önemli bir kazanç sağlar.

### 4.2 Kaba kuvvet ile karşılaştırma

Normalde bütün seçenekler kaba kuvvet aramasıyla (exhaustive search) değerlendirilir. Geri izlemede amaç bütün olasılıkları denemek yerine, belli bir noktadan sonra çözüm olma olasılığı kalmayan seçenekleri elemektir. Bunun için bir durum uzayı ağacı (state-space tree) oluşturulur. Ağaçta umut vaat eden (promising) düğümlerden ileri gidilir; umut vaat etmeyen (non-promising), yani çözüm olasılığı kalmamış düğümlerin peşinden gidilmez (ekrandan, 00:30:00).

## 5. Alt Küme Toplamı Problemi

### 5.1 Problem

Bir kümedeki sayılar kullanılarak verilen bir değerin elde edilip edilemeyeceği bulunur. Tanım (ekrandan, 00:35:00): $A = \{a_1, \dots, a_n\}$ $n$ pozitif tamsayıdan oluşur ve toplamı $d$ olan alt kümeler aranır.

İlk örnek: $A = \{1, 2, 5, 6, 8\}$, $d = 9$. İki çözüm vardır: $\{1, 2, 6\}$ ve $\{1, 8\}$ (ekrandan, 00:35:00; python ile doğrulandı). Amaç ya en az bir çözüm bulmak ya da birden fazla çözüm varsa hepsini bulmaktır.

### 5.2 Kaba kuvvet maliyeti

Akla ilk gelen kaba kuvvet yönteminde bütün alt kümeler denenir: tek tek sayılar, ikili, üçlü, dörtlü kombinasyonlar ve hepsi. Bu $2^5 - 1 = 31$ kontrol eder; genel olarak $2^n - 1$. $n = 5$ için sorun yoktur; $n = 10$ için yaklaşık bin ($2^{10}-1 = 1023$) deneme gerekir; $n = 100$ için korkunç bir sayıya ulaşılır.

### 5.3 Sıralama ve budama

Amaç, belli bir değerden sonra $d$'yi elde etme şansı kalmadıysa o dalın peşinden gitmemek ve kontrol sayısını azaltmaktır. Sayılar karışık verildiğinde bu eleme kolay olmaz; bu yüzden önce küçükten büyüğe sıralanır: $s_1 \le s_2 \le \dots \le s_n$ (ekrandan, 00:35:00). Örneğin 1, 2, 5 toplandığında 8 olur; buna eklenecek sonraki sayılar daha büyük olduğundan 9'u geçen bütün toplamaların devamına bakmaya gerek kalmaz. Temel kısıt verilen değerdir; o değeri geçen bir durumda diğer kombinasyonları hesaplamanın anlamı yoktur.

Ekrandaki budama kuralı (ekrandan, 00:35:00): düğümdeki toplam $s$, $d$'ye eşit değilse ve aşağıdaki iki eşitsizlikten biri sağlanıyorsa düğüm umut vaat etmeyen olarak sonlandırılır:

$$s + a_{i+1} > d \quad \text{(toplam çok büyük)}$$

$$s + \sum_{j=i+1}^{n} a_j < d \quad \text{(toplam çok küçük)}$$

### 5.4 Durum uzayı ağacı örneği

Hoca ağacı ikinci örnek üzerinde kurdu: $S = \{3, 5, 6, 7\}$, $d = 15$ (ekrandan, 00:35:00). Kökte toplam 0'dır. Her düzeyde bir eleman için iki dal vardır: sol dal "bu elemanı al" (with), sağ dal "alma" (without). Düğümde o ana kadarki toplam yazılır.

```text
0
|-- 3'ü al: 3
|   |-- 5'i al: 8
|   |   |-- 6'yı al: 14   -> 14 + 7 > 15, budanır
|   |   `-- 6'yı alma: 8
|   |       |-- 7'yi al: 15   -> ÇÖZÜM {3, 5, 7}
|   |       `-- 7'yi alma: 8  -> 8 < 15, budanır
|   `-- 5'i alma: 3
|       |-- 6'yı al: 9    -> 9 + 7 > 15, budanır
|       `-- 6'yı alma: 3  -> 3 + 7 < 15, budanır
`-- 3'ü alma: 0
    |-- 5'i al: 5
    |   |-- 6'yı al: 11   -> 11 + 7 > 15, budanır
    |   `-- 6'yı alma: 5  -> 5 + 7 < 15, budanır
    `-- 5'i alma: 0       -> 0 + 13 < 15, budanır
```

Hocanın anlatımı: 3 alınınca 3, 5 alınınca 8, 6 eklenince 14 olur. 14'e 7 eklenince 15 geçilir; 7'den sonra 8, 12, 13 gibi daha büyük sayılar olsaydı onların da sonuca götürme olasılığı olmadığı bilindiği için ağaç bu noktadan devam ettirilmez. 6 alınmayıp 7 eklenince 15 elde edilir: 3, 5 ve 7 alınırsa 15 değerine ulaşılır. Ağaç bu biçimde taranarak hangi noktada durulacağı ya da hangi sonucun gerçekten istenen değeri verdiği bulunur. (Tek çözümün $\{3, 5, 7\}$ olduğu python ile doğrulandı.)

## 6. n-Vezir Problemi

### 6.1 Problem ve arama sayıları

Geri izlemenin kullanıldığı bir başka önemli problem $n$-vezir ($n$-Queens) problemidir: $n$ veziri satranç tahtasına birbirini almayacak biçimde yerleştirmek. Özgün problem 8×8 tahta ve 8 vezir içindir. $n = 2$ ve $n = 3$ için çözüm yoktur; üç vezir 3×3 tahtaya hangi konuma konursa konsun mutlaka birbirini alır. 4×4'ten itibaren her tahta boyu için $n$ vezir birbirini almadan yerleştirilebilir.

> **Ders sonrası not:** Altyazıda bu yer "Bunu zaten birebir için uygulayamıyoruz" diye geçiyor. $n = 1$ için tek vezir tek kareye konur ve bu büyük olasılıkla önemsiz (trivial) bir çözüm sayılır; çözümün olmadığı durumlar $n = 2$ ve $n = 3$'tür (python ile doğrulandı).

Hoca 8×8 tahta için arama sayılarını karşılaştırdı:

| Yaklaşım | Deneme sayısı |
|---|---|
| 64 kareye 8 vezir, her kombinasyon (kaba kuvvet) | $\binom{64}{8} = 4\,426\,165\,368$ (yaklaşık 4 milyar) |
| Her satıra bir vezir | $8^8 = 16\,777\,216$ (yaklaşık 16 milyon) |
| Her satıra ve her sütuna bir vezir | $8! = 40\,320$ (yaklaşık 40 bin) |
| Geri izleme (budama ile) | 2057 adım |

Son satırdaki 2057, tüm çözümleri bulmak için ağaçta gezilen umut vaat eden düğüm sayısıdır (kök dahil; python ile sayıldı, 92 çözüm bulunur).

### 6.2 4×4 tahtada durum uzayı ağacı

Hoca ağacı 4×4 tahtada kurdu (ekrandan, 00:40:00). Konumlar (satır, sütun) biçiminde ve 0'dan başlayarak yazılır.

- Başlangıçta tahta boştur. İlk vezir (0,0)'a konur.
- İkinci satırda (1,0) aynı sütunda, (1,1) çaprazda olduğu için konamaz. (1,2) denenir; iki vezir birbirini almaz.
- (1,2)'den sonra üçüncü satırda (2,0) üstteki engel, (2,1) çapraz engel, (2,2) aynı sütun, (2,3) yine çapraz yüzünden konamaz. Bu noktadan sonra üçüncü ve dördüncü satıra vezir koyma olasılığı yoktur; ağaç budanır ve kalan seçeneklere bakılmaz.
- Geri dönülüp (1,3) denenir. Üçüncü satırda yalnız (2,1)'e konabilir. Dördüncü satırda ise hiçbir kareye konamaz; bu dal da budanır.
- Ağacın sol tarafında (ilk vezir (0,0)'da) olasılık kalmamıştır. Köke dönülür ve ilk vezir (0,1)'e konur.
- İkinci satırda (1,0), (1,1), (1,2) konamaz; geriye yalnız (1,3) kalır.
- Üçüncü satırda (2,0)'a konabilir. Dördüncü satırda (3,2)'ye konur ve dört vezir birbirini almayacak biçimde yerleşir.

```text
Çözüm (Q: vezir)
satır 0:  .  Q  .  .
satır 1:  .  .  .  Q
satır 2:  Q  .  .  .
satır 3:  .  .  Q  .
```

Hoca ağacın her zaman ikili ağaç olmak zorunda olmadığını vurguladı; her satırda birden fazla sütun denenebilir. Tek bir sonuç yeterliyse bulununca kalan ağaca bakılmaz; birden fazla sonuç isteniyorsa ağacın kalan olasılıkları da budanarak, seçenek kalmayana kadar taranır. Ekranda kökten (0,2) ve (0,3) dallarının da çizildiği görülmektedir (ekrandan, 00:45:00).

> **Ders sonrası not:** Hoca 4×4 için başka bir yerleşim "belki olmayabilir" dedi. 4×4 tahtanın iki çözümü vardır: sütunlar satır sırasıyla (1, 3, 0, 2) ve bunun ayna görüntüsü (2, 0, 3, 1) (python ile doğrulandı).

### 6.3 Soru-cevap

**Soru:** $n$-vezir çok özel bir problem mi, yoksa bu çözüm başka yerlere de uygulanabilir mi? **Cevap:** Durum uzayı yaklaşımı ve durum uzayı ağacında kullanılan budamalı DFS her yere uygulanabilir; alt küme toplamı problemi de bunun bir örneğidir. Özellikle bütün alt kümelerin değerlendirilmesi gereken ve belirli bir kısıtın olduğu problemlerin hepsinde kullanılabilir. $n$-vezir ise özel bir problemdir: sekiz vezirin tahtaya birbirini almadan konup konamayacağı sorusundan çıkmış bir meydan okumadır ve bu yaklaşımın anlatımında sık kullanılan temsili bir örnektir.

Hoca özetle şunu söyledi: geri izleme, çözüm görülmeyen bir noktada bir önceki noktaya dönüp, başka bir seçenek varsa onun peşinden gitmek ve seçeneklerin sonunda istenen sonucun olup olmadığını bulmaktır.

### 6.4 Çakışmanın analitik testi

Tahtaya bakınca vezirlerin birbirini alıp almadığı görülür; ama program için analitik bir test gerekir. Vezirler yatayda ve dikeyde birbirini alır; bu doğrudan satır ve sütun karşılaştırmasıyla bulunur. Çaprazda ise (0,0), (1,1), (2,2) gibi konumlarda satır farkı ile sütun farkı eşittir. Ters yöndeki çaprazda farklar eşit büyüklükte ama zıt işaretlidir. Bu yüzden mutlak değer alınır (ekrandan, 00:50:00):

$$|col_i - col_j| = |row_i - row_j|$$

İki vezir için bu eşitlik sağlanıyorsa birbirlerini alırlar ve vezir oraya yerleştirilmez; budama koşulu sağlanmış olur.

### 6.5 Ne saklanmalı

Hoca, her düğümde 4×4 ya da 8×8'lik tahta matrisinin tamamını tutmak yerine ne tutulabileceğini sordu. Bir öğrenci her satırda yalnız tek sütun kullanıldığı için her satırın sütun numarasının yeterli olduğunu söyledi. Hoca, ilk akla gelecek şeyin vezirlerin koordinatlarını (satır ve sütun) tutmak olduğunu belirterek önce onu gösterdi (ekrandan, 00:50:00):

- Vezirler (0,0) ve (1,3) konumundadır. Üçüncü vezir (2,1)'e konunca öncekilerle karşılaştırılır: (0,0) ile sütun farkı 1, satır farkı 2; (1,3) ile sütun farkı 2, satır farkı 1. Eşit fark yoktur, yerleştirilebilir.
- Üçüncü vezir (2,2)'ye konsaydı (0,0) ile sütun farkı ve satır farkı 2'ye 2 eşit olurdu; kural bozulur, bu yerleştirme yapılmaz ve oradan budanır.

Koordinatların ikisini birden tutmak da gerekmez, çünkü satır bilgisi dizinin indisinde tutulabilir. Tek bir dizi yeterlidir: dizinin $i$. elemanı, $i$. satırdaki vezirin sütununu gösterir. Örneğin ekrandaki çözüm dizisi indis 0, 1, 2, 3 için 1, 3, 0, 2 değerlerini içerir (ekrandan, 00:50:00). Tam matris tutmak anlamsızdır; koordinat tutmak biraz daha etkilidir; ama bellek karmaşıklığı (space complexity) açısından en iyisi bu tek dizidir.

## 7. Dal ve Sınır Yöntemine Giriş: Atama Problemi

### 7.1 Geri izlemeden farkı

Geri izlemenin temel ilkesi, DFS'yi budama ile kullanıp belli bir noktadan sonrasını elemektir. Dal ve sınır (branch and bound) yönteminde ise amaç olası bir çözüme ulaşmaktan çok bir optimizasyon problemini çözmektir: belirli koşullar altında en büyükleme ya da en küçükleme yaparak geçerli sonuçlar arasından en iyisini üretmek. Ekranda strateji olarak "best-first branch and bound" yazılıdır (ekrandan, 00:55:00).

### 7.2 Atama problemi

Dört kişi (a, b, c, d) ve dört iş vardır. Her kişinin her işi yapmak için bir maliyeti (cost) vardır; her işe bir kişi atanır ve toplam maliyeti en küçük yapan eşleşme aranır. Maliyet matrisi (satır kişi, sütun iş; ekrandan, 00:55:00):

$$C = \begin{bmatrix} 9 & 2 & 7 & 8 \\ 6 & 4 & 3 & 7 \\ 5 & 8 & 1 & 8 \\ 7 & 6 & 9 & 4 \end{bmatrix}$$

### 7.3 Alt sınır

Hiçbir kısıt olmasaydı en iyi ihtimalle her satırdaki en küçük değer seçilirdi: $2 + 3 + 1 + 4 = 10$. Bundan daha düşük bir maliyet mümkün değildir. Bu, başlangıç düğümünün alt sınırıdır (lower bound, lb): $lb = 10$. Hedef, 10'a en yakın değeri elde etmektir.

Bir kişiye bir iş atandığında o kişinin satırı ve o işin sütunu elenir, çünkü aynı iş başka bir kişiye verilemez. Dalın alt sınırı, atanan maliyet ile kalan satırların (elenen sütun dışındaki) en küçük değerlerinin toplamıdır:

| Dal | Hesap | Alt sınır |
|---|---|---|
| a→1 | $9 + 3 + 1 + 4$ | 17 |
| a→2 | $2 + 3 + 1 + 4$ | 10 |
| a→3 | $7 + 4 + 5 + 4$ | 20 |
| a→4 | $8 + 3 + 1 + 6$ | 18 |

(Ekrandan, 00:55:00; değerler python ile doğrulandı.) a→3 dalında 3. sütun elendiği için b'nin en küçüğü 4, c'nin en küçüğü 5 olur. a→4 dalında 4. sütun elendiği için d'nin en küçüğü 6 olur.

En küçük alt sınır a→2 dalındadır (10), bu yüzden arama o daldan sürdürülür. Durum uzayı ağacı bu biçimde genişletilerek problem çözülmeye devam edilir. Hoca bu derste yalnız giriş yaptı; ağacın devamını sonraki derste yeniden baştan ve ayrıntılı ele alacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu matris için en küçük toplam maliyet 13'tür: a→2, b→1, c→3, d→4 ($2 + 6 + 1 + 4$). Alt sınırı 10 olan a→2 dalı genişletildiğinde bu sonuca ulaşılır (python ile tüm atamalar denenerek doğrulandı).

Hoca sonraki derste dal ve sınırın ardından P, NP, NP-tam (NP-complete) ve NP-zor (NP-hard) problem kavramlarını anlatacağını belirtti. Geri izleme ile ilgili ek çalışma olarak Hamilton (Hamiltonian) devresi problemine bakılmasını önerdi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:03): Topolojik sıralama probleminin çözümsüz olduğu bir durum var mıdır, yoksa her durumda bir çözüm üretilebilir mi?

> **Çözüm (derste verildi):** Ön koşul grafında döngü varsa (örneğin C3→C4→C5→C3) çözüm yoktur, çünkü döngüdeki hiçbir düğüm ilk olarak seçilemez. Topolojik sıralama yalnız yönlü döngüsüz graflarda vardır.

**Soru 2** (ekrandan, 00:15:00): C1 ve C2'nin ön koşulu olmadığı; C3'ün ön koşullarının C1 ve C2, C4'ün C3, C5'in C4 ve C3 olduğu derslerin alınma sırasını DFS ile bulun.

> **Çözüm (derste verildi):** Push sırası C1, C3, C4, C5; pop sırası C5, C4, C3, C1; ardından C2 push ve pop. Pop sırası C5, C4, C3, C1, C2; tersi C2, C1, C3, C4, C5 topolojik sıradır.

**Soru 3** (derste sözlü, 00:24:00): Azalt ve yönet yöntemi komşuluk matrisiyle uygulanırken bir düğüm elendikten sonra matriste ne yapılmalıdır?

> **Çözüm (derste verildi):** Elenen düğümün bağlantıları bir işaretle (0 ya da -1) koparılır. Böylece bir sonraki adımda içine bağlantı kalmayan aday düğümler ortaya çıkar.

**Soru 4** (derste sözlü, 00:25:12): DFS ile topolojik sıralamanın karmaşıklığı nedir?

> **Çözüm (derste verildi):** Komşuluk matrisiyle $\Theta(|V|^2)$, komşuluk listesiyle $\Theta(|V| + |E|)$.

**Soru 5** (derste sözlü, 00:26:29): Azalt ve yönet ile topolojik sıralamanın karmaşıklığını komşuluk matrisi ve komşuluk listesi için hesaplayın; aralarında fark var mı?

> **Çözüm (derste verilmedi):** Komşuluk matrisiyle her düğümün giriş derecesini bulmak $\Theta(|V|^2)$ sürer; her silinen düğümün satırını güncellemek $\Theta(|V|)$, toplamda yine $\Theta(|V|^2)$ olur. Komşuluk listesiyle giriş dereceleri $\Theta(|V| + |E|)$ sürede hesaplanır; giriş derecesi sıfır olan düğümler bir kuyrukta tutulursa her düğüm bir kez çıkarılır ve her kenar bir kez işlenir, toplam $\Theta(|V| + |E|)$ olur. Yani karmaşıklıklar DFS yöntemiyle aynıdır; fark yalnız girdinin gösterimden kaynaklanır. Bu sonuç, her adımda aday düğümün tüm düğümler taranarak değil, bir kuyruktan alındığı varsayımıyla geçerlidir.

**Soru 6** (ekrandan, 00:35:00): $A = \{1, 2, 5, 6, 8\}$ ve $d = 9$ için toplamı $d$ olan alt kümeleri bulun.

> **Çözüm (derste verildi):** $\{1, 2, 6\}$ ve $\{1, 8\}$.

**Soru 7** (ekrandan, 00:35:00): $S = \{3, 5, 6, 7\}$ ve $d = 15$ için alt küme toplamı problemini durum uzayı ağacı ve geri izleme ile çözün.

> **Çözüm (derste verildi):** Bölüm 5.4'teki ağaç. Tek çözüm $\{3, 5, 7\}$; diğer bütün dallar $s + a_{i+1} > d$ ya da $s + \sum a_j < d$ koşuluyla budanır.

**Soru 8** (ekrandan, 00:40:00): 4-vezir problemini geri izleme ile çözün.

> **Çözüm (derste verildi):** (0,0) ile başlayan dallar budanarak tükenir. (0,1), (1,3), (2,0), (3,2) bir çözümdür; dizi gösterimiyle [1, 3, 0, 2].

**Soru 9** (derste sözlü, 00:47:13): $n$-vezir probleminde her düğümde tüm tahta matrisi yerine ne tutulabilir?

> **Çözüm (derste verildi):** İndisi satırı, değeri o satırdaki vezirin sütununu gösteren tek boyutlu bir dizi. Çapraz çakışma $|col_i - col_j| = |row_i - row_j|$ ile sınanır.

**Soru 10** (ekrandan, 00:55:00): Bölüm 7.2'deki maliyet matrisi için başlangıç alt sınırını ve a'nın her işe atandığı dalların alt sınırlarını bulun.

> **Çözüm (derste verildi):** Başlangıç $lb = 10$; a→1: 17, a→2: 10, a→3: 20, a→4: 18. Arama a→2 dalından sürdürülür.

## Dersin Toparlaması

Bu derste önce ön koşullu işlerin sıralanması için topolojik sıralama ele alındı. Problemin yalnız yönlü döngüsüz graflarda çözülebildiği, birden fazla geçerli sıralama olabileceği gösterildi. DFS yönteminde yığından çıkış sırasının tersi, azalt ve yönet yönteminde ise içine ok girmeyen düğümün tekrar tekrar silinmesi topolojik sırayı verir. DFS yaklaşımının karmaşıklığı matrisle $\Theta(|V|^2)$, listeyle $\Theta(|V|+|E|)$'dir.

Ardından geri izleme yaklaşımı labirent benzetmesiyle tanıtıldı: durum uzayı ağacı üzerinde budamalı DFS ile umut vaat etmeyen dallar elenir. Alt küme toplamında sıralı sayılar ve iki eşitsizlikle budama, $n$-vezirde ise satır başına tek sütun tutan dizi ve mutlak değerli çapraz testi kullanıldı; 8×8 tahtada geri izleme yalnız 2057 düğüm gezer. Son olarak optimizasyon problemleri için dal ve sınır yöntemine atama problemiyle giriş yapıldı ve alt sınır hesabı gösterildi. Sonraki derste dal ve sınır örneği tamamlanacak, ardından P, NP, NP-tam ve NP-zor kavramları anlatılacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
