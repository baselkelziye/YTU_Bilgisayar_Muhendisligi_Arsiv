# Ders 2 Genişletilmiş Notu: Kabarcık ve Eklemeli Sıralama, Algoritma Analizi, Büyüme Oranları, Büyük-O Gösterimi, Özyinelemeli Algoritmalar ve Arama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersin Özeti ve Kabarcık Sıralama
- 2. Eklemeli Sıralama
- 3. Algoritma Analizi Nedir, Neden Yapılır?
- 4. Empirik ve Teorik Analiz
- 5. Algoritmaların İşletim Süresi ve Maliyet Hesabı
- 6. Genel Öngörü Kuralları
- 7. Algoritmalarda Büyüme Oranları
- 8. Döngülerin Büyüme Oranları
- 9. Büyük-O, Büyük-Omega ve Büyük-Teta
- 10. Büyük-O Özellikleri
- 11. Büyük-O Örnekleri
- 12. Özyinelemeli Algoritmalarda Büyük-O: Fibonacci
- 13. En Kötü, En İyi ve Ortalama Durum
- 14. Sıralı Arama
- 15. İkili Arama
- Örnek Sorular

## 1. Önceki Dersin Özeti ve Kabarcık Sıralama

Önceki derste algoritmanın, verinin ve veri yapısının ne olduğu, algoritmaların nasıl ifade edildiği ve temel algoritmik çözüm yaklaşımları görülmüş; sıralama problemi için kaba kuvvet (brute force) yaklaşımı olan seçmeli sıralama (selection sort) incelenmişti. Yetişmeyen iki temel sıralama algoritması, kabarcık sıralama ve eklemeli sıralama, bu derse kaldı. Hoca bu slaytları algoritmanın analizini de içerecek biçimde hazırladığını söyledi.

### 1.1 Algoritmanın Fikri

Kabarcık sıralama (bubble sort) seçmeli sıralamaya çok benzer. Seçmeli sıralama her turda kalan elemanlar arasından tek bir minimumu (ya da maksimumu) bulup başa ya da sona atıyordu. Kabarcık sıralama şu soruyla ortaya çıkar: madem iki elemanı zaten karşılaştırıyorum, aralarındaki büyüklük ilişkisi yanlışsa takası (swap, exchange) hemen yapamaz mıyım? Böylece büyük eleman bir kabarcık gibi "pıt pıt" dizinin sonuna doğru, küçük elemanlar da başa doğru taşınır.

Slayttaki tanım ve sözde kod şöyledir (ekrandan, 00:10:00):

- Dizi elemanlarını baştan sona ikişer ikişer karşılaştır, büyük olanı sona taşı.
- En büyük eleman kabarcık gibi dizinin en sonuna doğru taşınır.

```text
for i <- 0 to n - 2 do
    for j <- 0 to n - 2 - i do
        if A[j + 1] < A[j]
            tmp <- A[j]
            A[j] <- A[j + 1]
            A[j + 1] <- tmp
O(n^2)
```

Dış döngü $0$'dan $n-2$'ye gider, çünkü elemanlar ikişer ikişer karşılaştırılır. İç döngünün üst sınırındaki $n-2-i$, iç döngünün dış döngüye göre hep $i$ kadar geride kalmasını sağlar. Böylece her turda sona yerleşmiş elemanlara bir daha bakılmaz ve `A[j+1]` erişimi dizinin dışına taşmaz.

> **Hocanın vurgusu:** Bu ders kapsamında döngülerdeki uç nokta kontrollerini çok dikkatli yapmak gerekir. `j+1` gibi bir indiste sınır doğru kurulmazsa dizinin $n+1$'inci gözüne erişilmeye çalışılabilir; C'de bu bazen hata vermez, bazen verir. Algoritmanın uç noktalarda doğru yerde durduğu analiz edilerek test edilmelidir.

İç içe iki döngü görüldüğünde algoritmanın $n$ elemanlı bir dizi için kabaca $n^2$ mertebesinde bir karmaşıklığa sahip olduğu söylenebilir. Hoca bunun ne anlama geldiğinin dersin sonunda netleşeceğini belirtti.

### 1.2 Adım Adım Örnek

Başlangıç dizisi `8 5 2 6 9 3 1 4 0 7`'dir (10 eleman). İlk turun ($i = 0$) bütün karşılaştırmaları slaytta tablo olarak verildi (ekrandan, 00:15:00):

- 8 ile 5: 5 küçük, takas. `5 8 2 6 9 3 1 4 0 7`
- 8 ile 2: takas. `5 2 8 6 9 3 1 4 0 7`
- 8 ile 6: takas. `5 2 6 8 9 3 1 4 0 7`
- 8 ile 9: takas yok; 8 burada kalır, bundan sonra 9 taşınır.
- 9 ile 3: takas. `5 2 6 8 3 9 1 4 0 7`
- 9 ile 1: takas. `5 2 6 8 3 1 9 4 0 7`
- 9 ile 4: takas. `5 2 6 8 3 1 4 9 0 7`
- 9 ile 0: takas. `5 2 6 8 3 1 4 0 9 7`
- 9 ile 7: takas. `5 2 6 8 3 1 4 0 7 9`

İlk turun sonunda en büyük eleman olan 9 en sondaki gerçek yerini bulur. 8 önce sona doğru ilerlemeye başlamış, kendisinden büyük 9'a gelince durmuştur. Hoca bunun iki türlü okunabileceğini söyledi: büyük değerler sona doğru, küçük değerler başa doğru taşınır. Dizinin sonlarındaki 0 gibi küçük elemanların konumu, eklemeli sıralamada da görüleceği gibi maliyetli olur.

Sonraki turlarda iç döngü her seferinde bir eleman kısa tutulur. Turların sonundaki diziler şöyledir (ilk tur ekrandan, sonrakiler altyazıdaki anlatımdan; python ile doğrulandı):

| Tur ($i$) | Tur sonundaki dizi | Takas sayısı |
|---|---|---|
| 0 | `5 2 6 8 3 1 4 0 7 9` | 8 |
| 1 | `2 5 6 3 1 4 0 7 8 9` | 6 |
| 2 | `2 5 3 1 4 0 6 7 8 9` | 4 |
| 3 | `2 3 1 4 0 5 6 7 8 9` | 4 |
| 4 | `2 1 3 0 4 5 6 7 8 9` | 2 |
| 5 | `1 2 0 3 4 5 6 7 8 9` | 2 |
| 6 | `1 0 2 3 4 5 6 7 8 9` | 1 |
| 7 | `0 1 2 3 4 5 6 7 8 9` | 1 |
| 8 | `0 1 2 3 4 5 6 7 8 9` | 0 |

İkinci turda kalan en büyük elemanın 8 olduğu tablodan görülür, ama algoritma bunu bilmez; işlemler "körlemesine" adım adım yürütülür. Her turda bir eleman (9, 8, 7, 6, ...) kesin yerine oturur; en sonda tek kalan eleman zaten en küçük elemandır.

> **Ders sonrası not:** Hoca 10 elemanlı dizi için "8 ana iterasyon" dedi. Dış döngü $i = 0 \ldots n-2$ olduğundan 9 tur vardır. Bu örnekte dizi 8. turun sonunda sıralanmış olur, 9. turda hiç takas yapılmaz.

Hoca, kabarcık sıralamanın bir adım daha iyileştirilmiş hâli olarak kabuk sıralamayı (shell sort) andı ama ayrıntısına girmedi. Bir öğrencinin sohbetten yazdığı yoruma karşılık, en kötü sıralama örneklerinden biri olarak $n!$ karmaşıklıklı "bogo sort"tan söz edildi.

**Soru:** Kabarcık sıralamada iç döngü her turda bir azalıyor; o hâlde neden karmaşıklığa $n^2$ deniyor, $n!$ gibi azalan bir şey olmaz mı? **Cevap:** Faktöriyel artan bir fonksiyondur, burada söz konusu değildir. Toplam işlem sayısı gerçekten $n^2$'den azdır, ama yine $n^2$ mertebesindedir; nasıl hesaplandığı derste algoritma analizi anlatılınca görülecektir (bkz. 8. bölüm, bağımlı kuadratik döngü).

## 2. Eklemeli Sıralama

### 2.1 Algoritmanın Fikri

Eklemeli sıralama (insertion sort) iskambil kâğıtlarını elde sıralamaya benzer (ekrandan, 00:20:00): yeni çekilen kart, elde zaten sıralı duran kartların arasına ait olduğu yere yerleştirilir. Algoritmada dış döngü $1$'den $n-1$'e gider. Her adımda o gözdeki değer anahtar (key) olarak alınır ve daha önce sıralandığı garanti edilen $0 \ldots i-1$ parçasında olması gereken yere konur. Bunun için bir `while` döngüsüyle, anahtardan büyük olan elemanlar birer sağa kaydırılır.

<!-- BELİRSİZ: Eklemeli sıralamanın kod slaydının karesi yok; algoritma altyazıdaki anlatımdan (dış döngü 1..n-1, anahtar, while ile kaydırma) aktarıldı. -->

Hoca, eklemeli sıralamanın yaklaşık $n^2/2$ karşılaştırma ve ortalama durumda yaklaşık $n^2/2$ yer değiştirme yaptığını, karmaşıklık mertebesi seçmeli sıralamayla aynı olsa da pratikte daha hızlı çalıştığının bilindiğini söyledi. Bu üç algoritmanın analizini, ödev olarak değil kendini geliştirmek amacıyla öğrencilerin yapmasını önerdi.

> **Ders sonrası not:** Hocanın verdiği $n^2/2$ değeri büyük olasılıkla en kötü durumu anlatır. Rastgele sıralı bir dizide eklemeli sıralamanın karşılaştırma ve kaydırma sayısı ortalamada yaklaşık $n^2/4$'tür. Hocanın "ortalamada seçmeli sıralamadan yarı yarıya daha iyi" sonucu bu değerle uyumludur, çünkü seçmeli sıralama her zaman yaklaşık $n^2/2$ karşılaştırma yapar.

### 2.2 Adım Adım Örnek

Aynı dizi `8 5 2 6 9 3 1 4 0 7` kullanıldı. Slayttaki tablo $i$, $j$ ve Key sütunlarını gösterir; gri gözler o anda ilgilenilmeyen elemanlardır (ekrandan, 00:25:00). İlk satırlar şöyledir:

| $i$ | $j$ | Key | Dizi |
|---|---|---|---|
| 1 | 0 | 5 | `8 5 ...` (5, 8 ile karşılaştırılır) |
| 1 | -1 | 5 | `5 8 2 6 9 3 1 4 0 7` |
| 2 | 1 | 2 | 2, 8 ile karşılaştırılır |
| 2 | 0 | 2 | 2, 5 ile karşılaştırılır |
| 2 | -1 | 2 | `2 5 8 6 9 3 1 4 0 7` |
| 3 | 2 | 6 | 6, 8 ile karşılaştırılır |
| 3 | 1 | 6 | `2 5 6 8 9 3 1 4 0 7` |
| 4 | - | 9 | 9 yerinde kalır |
| 5 | - | 3 | `2 3 5 6 8 9 1 4 0 7` |

Her eklemeden sonraki durum (ilk satırlar ekrandan, kalanlar altyazıdaki anlatımdan; python ile doğrulandı):

- $i = 1$, key 5: 8 sağa kayar. Sıralı parça `5 8`. Tek elemanlı dizi kendi içinde zaten sıralıdır.
- $i = 2$, key 2: önce 8, sonra 5 ile karşılaştırılır, ikisi de kayar. Sıralı parça `2 5 8`.
- $i = 3$, key 6: yalnız 8 kayar; 5 ile karşılaştırılınca durulur. 2'ye hiç bakılmaz. Sıralı parça `2 5 6 8`.
- $i = 4$, key 9: yanındaki 8'den büyük, hiç kaydırma yok. Önceki üç elemanla karşılaştırma yapılmaz.
- $i = 5$, key 3: 9, 8, 6, 5 kayar; 2'de durulur. `2 3 5 6 8 9`.
- $i = 6$, key 1: 9, 8, 6, 5, 3, 2 kayar, 1 en başa gelir. `1 2 3 5 6 8 9`.
- $i = 7$, key 4: yalnız 9, 8, 6, 5 kayar; 1, 2, 3 ile karşılaştırmaya gerek kalmaz. `1 2 3 4 5 6 8 9`.
- $i = 8$, key 0: dizinin en küçüğü olduğu için en başa kadar taşınır. `0 1 2 3 4 5 6 8 9`.
- $i = 9$, key 7: 9 ve 8 ile karşılaştırılır, yerini bulur. `0 1 2 3 4 5 6 7 8 9`.

Tablonun solunda kalan gri gözler eklemeli sıralamanın kazancıdır: bunlar seçmeli sıralamada ya da körlemesine teker teker bakan bir yöntemde karşılaştırılacak, burada ise hiç bakılmayan elemanlardır. Küçük elemanlar dizinin sonundaysa (1 ve 0 gibi) bu durum hep pahalıya mal olur.

### 2.3 En Kötü Durum ve Uygun Olduğu Veriler

En kötü durum dizinin tersine sıralı olmasıdır. Bu durumda her anahtar sıralı parçanın tamamıyla karşılaştırılır ve eklemeli sıralama seçmeli sıralamayla aynı karşılaştırma sayısına sahip olur.

Hoca bir benzetme yaptı: elinizdeki yapboz yere düşmüş ama parçalar blok blok bir arada duruyor; onları alıp yeniden diziyorsunuz. Kendi içinde küçük sıralı parçaları olan bir veride eklemeli sıralama çok iyi çalışır, çünkü bu parçalardaki gereksiz karşılaştırmalardan kurtarır.

Bir öğrenci sohbetten, kendi içinde sıralı iki diziyi tek seferde birleştirme durumunu sordu. **Cevap:** Eklemeli sıralama burada kullanılabilir, ama doğru yol birleştirmeli sıralamadır (merge sort); bu ileride böl ve yönet (divide and conquer) başlığı altında, yukarıdan aşağı ve aşağıdan yukarı örnekleriyle işlenecektir.

**Soru:** Eklemeli sıralamada 6 eklenirken 8'den küçük olduğu, ama yine de 5'ten büyük olduğu görülmek için 5 ile de karşılaştırılıyor mu? **Cevap:** Evet, nerede duracağını garanti etmek için bir karşılaştırma daha yapılır. Ama takas yapılmaz, yani takas maliyeti yoktur. Bu yüzden `if` (karşılaştırma) maliyeti takas maliyetinden hep bir fazla olur.

> **Ders sonrası not:** "Karşılaştırma sayısı kaydırma sayısından bir fazladır" kuralı, anahtar dizinin en başına kadar gitmediğinde geçerlidir. Anahtar en başa taşınırsa ($i = 1$, 2, 6, 8 adımları gibi) son karşılaştırma yapılmaz, karşılaştırma ve kaydırma sayıları eşit olur.

## 3. Algoritma Analizi Nedir, Neden Yapılır?

Bu ders, ileride alınacak Algoritma Analizi dersinin ön koşuludur. Temeller burada atılır, "esas bina" o derste kurulur. Bu derste algoritma tasarlarken bilinmesi gereken kadarıyla analiz yapmak, yani verimliliği ve performansı ölçmek amaçlanır.

Algoritma analizinin tanımı: farklı çözüm yöntemlerinin, yani farklı algoritmaların başarımını (başarım, performansın Türkçesidir) analiz etmeyi sağlayan araçları sunan teorik bir çalışma alanıdır.

Bir algoritma şu amaçlarla analiz edilir:

- Başarımını ölçmek: algoritma ne kadar hızlı çalışıyor (zaman), ne kadar az yer kaplıyor (bellek). Karmaşıklığı azaltma hedefi zaman ya da mekân (time and space) olabilir; derste genellikle zaman üzerinden gidilecek.
- Performansı daha iyi hâle getirmek. Örneğin önceki sıralama yöntemleri $n^2$ mertebesindeydi; bu $n \log n$'e, yani $n$'yi $n$ yerine daha küçük bir sayıyla çarpma mertebesine indirilse sonuç çok daha kısa sürede alınır.
- Farklı algoritmaları karşılaştırmak.
- Verilen şartlar ve kısıtlar altında daha iyisinin yapılıp yapılamayacağını ya da eldekinin olabileceklerin en iyisi olup olmadığını görmek.

## 4. Empirik ve Teorik Analiz

Aynı problemi (örneğin sıralamayı) çözen bir A ve bir B algoritması olsun; biri kabarcık, biri eklemeli sıralama gibi. Bunların başarımını karşılaştırmanın iki yolu vardır: empirik analiz ve teorik analiz.

### 4.1 Empirik Analiz

Empirik, gözleme dayalı demektir: bakılır ve ölçülür. Algoritmalar bir programlama diliyle gerçekleştirilir (implement edilir), çalıştırılır ve işletim süreleri karşılaştırılır. Ama bu yolla aslında algoritma değil yazılan program karşılaştırılmış olur. Sakıncaları:

- Algoritmanın nasıl kodlandığı sonucu etkiler. Dilin getirdiği bazı iyileştirmeler kullanılmış ya da bir kısım gereğinden karışık yazılmış olabilir. Bu durumda gerçekte programcının stili karşılaştırılmış olur.
- Kullanılan bilgisayar sonucu etkiler: bir makinede i5, ötekinde i7 işlemci olabilir; saat hızı farklıdır.
- Aynı bilgisayarda bile işlemci başka süreçleri de çalıştırır. B algoritması çalışırken arka planda örneğin Zoom da çalıştığı için ona daha az kaynak ayrılmış olabilir.
- Dil ve veri yapıları da etkiler: bazı dillerde yapılmak istenen algoritmik çözüm hazır bir veri yapısında zaten uyarlanmıştır, tek satırla hallolur. Karşılaştırma, döngü ve atama yapılarının dile göre avantajı ya da dezavantajı ölçümü artı ya da eksi yönde etkiler.

Bu yüzden algoritmaların performansı bilgisayarın özelliklerinden, kullanılan dilden ve veri yapısının özelliklerinden bağımsız hesaplanabilmelidir. Hoca empirik yöntemi anlatıp "resmen gömdüklerini" söyledi: bu işi bu yolla çözmeye çalışmamak gerekir.

### 4.2 Teorik Analiz

Teorik analizde algoritmalar, sayılan bütün etkenlerden bağımsız biçimde matematik yöntemlerle değerlendirilir. Bir çözümün ne kadar etkin çalıştığını belirlemek için önce kaç tane önemli işlem yapıldığı sayılır. Önemli işlemlerin kaç kez yapıldığı belirlendikten sonra büyüme fonksiyonları (growth function) ile algoritmanın ne kadar etkin çalıştığı ifade edilir. Yani teorik analizde algoritmanın karmaşıklığı bir fonksiyon olarak yazılır.

## 5. Algoritmaların İşletim Süresi ve Maliyet Hesabı

### 5.1 Her İşlemin Bir Maliyeti Vardır

Bir algoritmadaki her işlem adımının, akış diyagramındaki her kutunun, her atamanın, her matematik işleminin, her döngünün, her karşılaştırmanın ve her fonksiyon çağrısının bir maliyeti (cost) vardır. Derste maliyetler $c$ ile gösterilir; $c$ "cost"un baş harfidir. Her işlem belirli bir mimaride belirli bir sürede tamamlanır (ekrandan, 00:40:00). Örneğin `count = count + 1;` işlemi için belirli bir süre gerekir ve bu süre sabittir.

**Soru:** Süre sabit derken, makine işi erken bitirip o sürenin dolmasını mı bekliyor? **Cevap:** Hayır. Assembly'de görüldüğü gibi, örneğin bir `MOV AX, BX` komutunun işlemcide kaç çevrim (cycle) süreceği bellidir; atomik bir işin kaç çevrimde yapılacağı her zaman aynıdır. Buradaki maliyet aslında çevrim sayısıdır. Örneğin `MOV` bir işlemcide 3, başka bir işlemcide 5 çevrim olabilir; `ADD` birinde 8, ötekinde 4 olabilir. Ama hepsi kendi mimarisinde sabittir.

Birden çok işlemde her işlemin maliyeti farklıdır (ekrandan, 00:40:00):

```c
count = count + 1;   // Maliyet: c1
sum = sum + count;   // Maliyet: c2
```

Toplam maliyet $c_1 + c_2$'dir. İkinci satırın maliyeti farklıdır, çünkü büyük olasılıkla başka bir yazmaçtan da okuma yapılır.

### 5.2 Karar Yapısının (if/else) Maliyeti

Hoca örnek olarak mutlak değer alan bir kod anlattı: sayı sıfırdan küçükse negatifi alınıp atanır, değilse değer kendisine atanır. Karşılaştırmanın maliyeti $c_1$'dir ve bir kez mutlaka ödenir. Koşul doğruysa negatif alıp atamanın maliyeti $c_2$, yanlışsa doğrudan atamanın maliyeti $c_3$'tür. $c_2$ ve $c_3$ birbirini dışlar (aynı anda olmaz). Toplam maliyet $c_1 + \max(c_2, c_3)$ olarak alınır.

<!-- BELİRSİZ: if/else maliyet slaydının karesi yok; kod ve maliyetler altyazıdaki anlatımdan aktarıldı. -->

### 5.3 Basit Döngünün Maliyeti

Slayttaki kod ve maliyet tablosu (ekrandan, 00:45:00):

| Kod | Maliyet | Tekrar |
|---|---|---|
| `i = 1;` | $c_1$ | 1 |
| `sum = 0;` | $c_2$ | 1 |
| `while (i <= n) {` | $c_3$ | $n+1$ |
| `i = i + 1;` | $c_4$ | $n$ |
| `sum = sum + i;` | $c_5$ | $n$ |

Döngü koşulu $n$ kez doğru çıkar ve çıkış için bir kez daha kontrol edilir; bu yüzden $c_3$ maliyetine $n+1$ kez katlanılır. Gövdedeki iki satır $n$ kez çalışır.

$$\text{Toplam Maliyet} = c_1 + c_2 + (n+1)c_3 + n c_4 + n c_5$$

Bu algoritma için gereken süre $n$ ile doğru orantılıdır. Maliyetler çok küçük alınsa bile $n = 10.000$ olduğunda maliyet 10.000'e, $n$ bir milyon olduğunda bir milyona çıkar, çünkü döngü o kadar kez döner.

**Soru:** `i = i + 1` satırında bir toplama, bir de atama var; bu maliyet $2n$ olmaz mı? **Cevap:** Hayır. C'de noktalı virgüle kadar olan satıra toplam bir maliyet atanır ($c_4$). İçinde bir artırma ve bir atama olduğu doğrudur, ama satır tek bir atomik işlem gibi düşünülür; istenirse $c_{4.1} + c_{4.2}$ diye de yazılabilirdi.

### 5.4 İç İçe Döngünün Maliyeti

Aynı kodun dış `while` döngüsünün içine $j$ ile dönen ikinci bir `while` döngüsü konur (`for` ile de yapılabilir). Hocanın anlattığı tekrar sayıları:

- $c_1$, $c_2$: 1 kez (ilk atamalar).
- $c_3$: $n+1$ kez (dış döngü koşulu).
- $c_4$: $n$ kez (dış döngü içindeki atama).
- $c_5$: $n(n+1)$ kez (iç döngü koşulu; her dış turda $n+1$ kez, $n$ dış tur).
- $c_6$, $c_7$: $n \cdot n = n^2$ kez (iç döngü gövdesi).
- $c_8$: $n$ kez (dış döngü içindeki $i$ artırımı).

<!-- BELİRSİZ: İç içe döngü slaydının karesi yok; kodun satırları görülemedi, tekrar sayıları altyazıdaki anlatımdan aktarıldı. -->

$$T(n) = c_1 + c_2 + (n+1)c_3 + n c_4 + n(n+1) c_5 + n^2 c_6 + n^2 c_7 + n c_8$$

Burada $c_5$, $c_6$ ve $c_7$'nin $n^2$ mertebesinde işletilmesi gerekir; maliyet $n$'nin karesiyle artar. Dizinin boyutu 10 ise 100 kez, 10.000 ise $10^8$ kez, bir milyon ise $10^{12}$ kez dönülür.

> **Ders sonrası not:** Derste $10.000^2$ ve $(10^6)^2$ değerleri söylenirken kısa bir karışıklık oldu ve "katrilyon" sözü geçti. Doğrusu $10.000^2 = 10^8$ (100 milyon), $(10^6)^2 = 10^{12}$ (1 trilyon) değeridir.

**Soru:** `int i` diye değişken tanımlamanın da maliyeti var mı? **Cevap:** Bellekte yer ayırmak için işlemcinin bir iş yapması, saat çevrimi harcaması gerekiyorsa evet, onun da bir maliyeti vardır; istenirse ona $c_0$ denebilir.

Bir öğrenci, kabarcık sıralamada da iç içe döngü olduğu hâlde ikinci döngü her seferinde bir azaldığı için tam $n^2$ olmadığını hatırlattı. Hoca bunun Büyük-O gösterimiyle birlikte ele alınacağını söyledi: şu aşamada yalnız her adımın neye mal olduğu ($1$ mi, $n$ mi, $n^2$ mi) hesaplanıyor.

## 6. Genel Öngörü Kuralları

Bir algoritmanın akışına ya da sözde koduna bakınca maliyeti şu kurallarla öngörülür (ekrandan, 00:50:00):

- **Döngü:** Döngü işletim süresi, azami olarak, iterasyon sayısı kere döngü içerisindeki komutların toplam işletim süresidir.
- **İç içe döngü:** İç içe döngü işletim süresi, en içte kalan döngü bloğundaki komutların toplam işletim süresinin tüm döngü iterasyon sayısı çarpımı ile bulunur.
- **Art arda komutlar:** Basitçe her bir komutun işletim süreleri toplamı ile elde edilir.
- **If/Else:** if bloğundaki ve else bloğundaki işlemlerin daha çok zaman gerektirenine, karşılaştırma için gereken işlem süresinin eklenmesiyle elde edilen toplamdan fazla olamaz.

İki iç içe döngü $n^2$, üç iç içe döngü $n^3$ mertebesine çıkar; bin eleman için üç iç içe döngü bir milyar işlem demektir. Algoritma basit görünse de karelere ve küplere gidildiğinde işletilmesi gereken toplam adım sayısı birden çok büyür.

## 7. Algoritmalarda Büyüme Oranları

### 7.1 Problem Boyutu ve Büyüme Oranı

Slayttaki ana fikirler (ekrandan, 01:05:00):

- Algoritma zaman gereksinimi, problemin boyutunun bir fonksiyonu olarak ölçülür. Problem boyutu uygulamaya bağlıdır: sıralanacak eleman sayısı, arama yapılacak listedeki kullanıcı sayısı vb.
- Problem boyutu $n$ ise, örneğin A algoritması $n^2/5$ birim zaman, B algoritması $5n$ birim zaman gerektirir.
- Anlaşılması gereken en önemli husus, problem boyutuna göre algoritmanın zaman gereksiniminin ne kadar hızlı arttığıdır: A algoritması $n^2$ ile, B algoritması $n$ ile orantılı zaman gerektirir.
- Algoritmanın oransal zaman gereksinimi **büyüme oranı** olarak adlandırılır.
- Algoritmaların başarımları büyüme oranlarına bakılarak karşılaştırılabilir.

Küçük $n$ değerlerinde A daha iyi görünebilir. Ama belli bir $n$ değerinden sonra B açık ara daha kısa sürede sonuç üretir. $n$ on milyon olduğunda $n^2/5$, bölü 5'in sağladığı iyiliğe rağmen yine trilyonlar mertebesinde işlem demektir; $5n$ ise on milyonlar mertebesinde kalır. Grafiği çizildiğinde eğri ne kadar hızlı dikleşirse algoritma o kadar kötüdür.

### 7.2 Küçük ve Büyük $n$ Değerleri

Slayttaki örnek grafikte algoritma 1 doğrusal artarken algoritma 2'nin eğimi giderek artar. $n = 1000$'e kadar algoritma 2 daha kısa sürede çalışır; $n = 1000$'de ikisinin süresi eşitlenir; bundan sonra aradaki fark hızla açılır. Hocanın okuduğu süreler şöyledir:

| $n$ | Algoritma 1 (s) | Algoritma 2 (s) |
|---|---|---|
| 10 | $10^{-2}$ | $10^{-4}$ |
| 100 | $10^{-1}$ | $10^{-2}$ |
| 1.000 | 1 | 1 |
| 10.000 | 10 | 100 |
| 100.000 | 100 | 10.000 |

<!-- BELİRSİZ: Grafik ve süre tablosu slaytlarının karesi yok; değerler altyazıdan alındı. -->

1000'in altındaki değerler zaten saniyenin küçük kesirleri mertebesindedir ve ihmal edilebilir. Büyük değerlere gidildiğinde fark "ölümcül" olur: 100 saniyede sonuç üretmekle 10.000 saniye çalışmak arasında göz ardı edilemeyecek bir fark vardır. Bu yüzden grafiğin sol tarafı (küçük $n$) genellikle ihmal edilir ve büyüme oranları büyük $n$ değerleri için karşılaştırılır.

> **Ders sonrası not:** Hoca algoritma 2'nin "üstel" arttığını söyledi. Tablodaki değerler $T_1 = n/1000$ ve $T_2 = n^2/10^6$ ile tam uyuşur; yani algoritma 2 büyük olasılıkla üstel değil karesel (kuadratik) büyümektedir.

### 7.3 Yaygın Büyüme Oranları

Slayttaki tablo (ekrandan, 01:10:00):

| Fonksiyon | Büyüme oranı ismi |
|---|---|
| $C$ | Sabit |
| $\log N$ | Logaritmik |
| $\log^2 N$ | Logaritmik kare |
| $N$ | Doğrusal |
| $N \log N$ | Doğrusal Logaritmik |
| $N^2$ | İkinci derece (Kare) |
| $N^3$ | Kübik |
| $2^N$ | Üstel |
| $N!$ | Faktöryel |

- **Sabit:** Büyümez. Zaman için pek anlamlı değildir (yalnız tek atama yapan bir algoritma gibi); daha çok mekân (bellek, değişken sayısı) karmaşıklığında görülür. Örneğin bir yöntem $n$ elemanlı dizi için $n$ tane yedek eleman kullanırken başka bir yöntem $n$'den bağımsız, örneğin 8 tane değişken kullanır; bu sabittir ve iyidir.
- **Logaritmik:** Sabitten sonra gelen en iyi büyüme oranıdır. Derste logaritma hep 2 tabanında düşünülür.
- **Doğrusal:** 45 derecelik doğru gibi, girdi sayısıyla aynı oranda artar.
- **Doğrusal logaritmik:** Doğrusaldan kötüdür ama kuadratik ve kübikten çok daha iyidir; kaynaklarda "linearitmik" diye de geçer.
- **Kare, küp:** $n$'nin karesiyle ya da küpüyle orantılı büyür.
- **Üstel ($2^n$):** Çok daha kötüdür; ileride örneği görülecektir.
- **Faktöriyel:** $n$'ye kadar bütün sayıların çarpımı kadar işlem; felaket bir büyüme oranı.

Grafikte sabit düz bir çizgi, logaritmik eğri oldukça yatık, $n$ 45 derece, $n \log n$ ve $n^2$ daha dik, $2^n$ ve $n!$ ise $n = 10$'a gelmeden "roket gibi" yukarı fırlar. Hoca ek olarak $n^n$'den söz etti: $n!$'de $n, n-1, n-2, \ldots$ çarpılırken $n^n$'de $n$ tane $n$ çarpılır; $n = 10$ için $10^{10}$ olur. Böyle bir algoritma hiç yapılmamalıdır.

> **Ders sonrası not:** Hoca $\log^2 N$ için "log log n" dedi. Doğrusu $\log^2 N = (\log N)^2$'dir. $\log \log N$ ayrı bir fonksiyondur ve $\log N$'den de yavaş büyür.

### 7.4 $N = 10.000$ İçin Karşılaştırma

Büyüme oranlarını somutlaştıran tablo (ekrandan, 01:25:00):

| Büyüme Oranı | Big-O | İterasyon Sayısı | Tahmini süre |
|---|---|---|---|
| Logaritmik | $O(\log N)$ | 13 | mikrosaniyeler |
| Doğrusal | $O(N)$ | 10.000 | saniyeler |
| Doğrusal Logaritmik | $O(N \log N)$ | 140.000 | saniyeler |
| Quadratik | $O(N^2)$ | $10.000^2$ | dakikalar |
| Polinomiyal | $O(N^k)$ | $10.000^k$ | saatler |
| Üssel | $O(c^N)$ | $2^{10.000}$ | Felaket :) |
| Faktoryel | $O(N!)$ | $10.000!$ | Ölümcül :) |

$\log_2 10.000 \approx 13{,}29$ olduğu için logaritmik satırda 13 ya da 14 denebilir; $N \log N$ satırında 14 ile 10.000 çarpılarak yaklaşık 140.000 bulunur (python ile: $\approx 132.877$). İç içe dört `for` gibi $N^4$ bir algoritma saatler, belki günler sürer.

Bir öğrenci satranç tahtası hikâyesini hatırlattı: her kareye bir öncekinin iki katı pirinç konunca 64. karede $2^{64}$'e ulaşılır ve sayılamaz hâle gelir. Hoca ayrıca kaynaktan alınmış ve $n$ = 10, 100, 1000, 10.000, 100.000 ve 1 milyon değerleri için bütün büyüme oranlarını gösteren bir tablo üzerinden geçti: $\log n$ "hiç yormaz", $n$ bir milyon için bir milyon işlemdir ve kabul edilebilir, $n \log n$ de kabul edilebilir sınırlardadır, $n^2$ artık kötüdür; $2^n$ ise $n$ bir milyon olduğunda yaklaşık $10^{301.030}$ mertebesine çıkar.

<!-- BELİRSİZ: Çok sütunlu kaynak tablosunun karesi yok; değerler altyazıdan alındı. -->

> **Ders sonrası not:** Hoca $n = 10^6$ için $n \log n$'nin "10 milyon civarı, 13 milyon civarı" olduğunu söyledi. 2 tabanında $\log_2 10^6 \approx 19{,}93$ olduğundan değer büyük olasılıkla yaklaşık 20 milyondur.

## 8. Döngülerin Büyüme Oranları

Karmaşıklığı en çok döngüler artırır, çünkü tekrar ettikleri için içlerindeki her şey bir çarpan olarak karşıya çıkar. Slayttaki tek döngü örnekleri (ekrandan, 01:15:00):

- `for (i=0; i<1000; i++)` $\to f(n) = n$ (Doğrusal). Döngü 1000 kez döner.
- `for (i=0; i<1000; i+=2)` $\to f(n) = n/2$ (Doğrusal). 500 kez döner; maliyet yarıya iner ama yine $n$ ile orantılıdır.
- `for (i=0; i<1000; i*=2)` $\to f(n) = \log n$ (Logaritmik). Sayaç 2, 4, 8, 16, ... diye katlanarak arttığı için 2 tabanında $\log n$ kez döner.

**Soru:** $i = 0$ ile başlayıp `i *= 2` yapılırsa $i$ hep 0 kalmaz mı? **Cevap:** Evet, doğru yakalanmış. Bu hâliyle döngü sonsuz döngü olur; artım şartı böyle yazılırsa algoritma patlar. Hoca slaytı derste düzeltti: sayacın 1'den başlaması gerekir. Böylece sayaç 1, 2, 4, ..., 512 değerlerini alır; 1024 olunca koşul bozulur ve döngüden çıkılır. Toplam 10 adım atılır (python ile doğrulandı).

İç içe döngü örnekleri (ekrandan, 01:20:00, slayt düzeltildikten sonra):

- `for (i=0; i<1000; i++)` içinde `for (j=0; j<1000; j++)` $\to f(n) = n^2$ (Quadratik).
- `for (i=0; i<1000; i++)` içinde `for (j=0; j<i; j++)` $\to f(n) = n\left(\frac{n+1}{2}\right)$ (Bağımlı Quadratik).
- `for (i=0; i<1000; i++)` içinde `for (j=1; j<=1000; j*=2)` $\to f(n) = n \log N$ (Doğrusal Logaritmik).

Bağımlı kuadratik döngüde iç döngü önce 0, sonra 1, 2, 3, ... kez döner. Toplam yaklaşık $n(n+1)/2 = n^2/2 + n/2$ olur. Bu tam $n^2$'den iyidir, ama içinde $n^2$'li bir terim bulunduğu için mertebe yine kareseldir. Kabarcık ve eklemeli sıralamada iç döngünün daha az dönmesine rağmen karmaşıklığın $n^2$ kalmasının nedeni budur. Son örnekte dış döngü $n$ kez, iç döngü logaritmik döner; sonuç $n \log n$'dir ve çok daha az toplam işlem gerektirir.

> **Ders sonrası not:** Slayttaki ikinci iç içe örnekte (`j < i`, $i = 0 \ldots 999$) iç döngü tam olarak $0 + 1 + \cdots + 999 = 499.500 = n(n-1)/2$ kez döner (python ile). Slayttaki $n(n+1)/2$ ($= 500.500$) ifadesi $j \le i$ biçimine karşılık gelir; iki durumda da mertebe $n^2$'dir.

## 9. Büyük-O, Büyük-Omega ve Büyük-Teta

### 9.1 Büyük-O Gösterimi

Maliyetlerden yola çıkarak bir büyüme fonksiyonu $g(n)$ (örneğin $n^2 + \ldots$ biçiminde) hesaplandığını düşünelim. Bir algoritma $g(n)$ ile doğru orantılı bir çalışma zamanı gerektiriyorsa bu algoritmanın $g(n)$ seviyesinde olduğu söylenir ve $O(g(n))$ diye gösterilir. Buradaki harf sıfır değil büyük O harfidir. Örneğin birden $n$'ye giden iki iç içe `for` döngüsü $n^2$ ile orantılı zaman gerektirir; karmaşıklığı $O(n^2)$'dir. $n$ ile orantılı zaman gerektiren bir algoritma ise $O(n)$'dir.

Yaygın büyüme oranları Büyük-O ile şöyle yorumlanır: $O(1)$ problem boyutundan bağımsızdır ve daha çok mekân karmaşıklığında karşıya çıkar. Örneğin "iki diziyi üçüncü bir dizi kullanmadan, yalnız sabit sayıda yardımcı değişkenle birleştirin" denirse mekân gereksinimi $O(1)$ olur. $O(\log n)$ boyut artışından daha yavaş, $O(n)$ boyutla paralel, $O(n \log n)$ $n$'den biraz fazla ama $n^2$'den çok daha az artar. $O(n^2)$ süratle, $O(n^3)$ yüksek süratle, $O(2^n)$ algoritmanın kullanışlı olmasını engelleyecek kadar aşırı yüksek süratle artar.

### 9.2 Algoritma Seviyesi Örneği

Slayttaki örnek (ekrandan, 01:30:00):

- Bir algoritma $n$ boyutundaki bir problemi çözmek için $f(n) = n^2 - 3n + 10$ saniye gerektiriyor.
- Her $n \ge n_0$ için $k n^2 > n^2 - 3n + 10$ olacak şekilde $k$ ve $n_0$ sabitleri bulunabiliyorsa algoritma $n^2$ seviyesindedir.
- $k = 3$ ve $n_0 = 2$ ile: $3n^2 > n^2 - 3n + 10$ ($n \ge 2$ için).
- Dolayısıyla algoritma $n \ge n_0$ olduğunda $k n^2$ birim zamandan fazlasına gerek duymaz ve seviyesi $O(n^2)$ olur.

Fonksiyon bir iç içe çift döngüyü ($n^2$), üç işlem yapan bir doğrusal döngüyü ($3n$) ve 10 tane sabit işlemi anlatıyor gibi okunabilir. Eşitsizliğin doğrulanması (ara adım eklendi): $3n^2 > n^2 - 3n + 10 \iff 2n^2 + 3n - 10 > 0$. $n = 2$ için $8 + 6 - 10 = 4 > 0$, $n = 1$ için $2 + 3 - 10 = -5 < 0$. Yani koşul $n \ge 2$ için sağlanır, $n = 1$ için sağlanmaz (python ile doğrulandı).

Bu, algoritmanın üstten sınırıdır (upper bound): $n \ge 2$ için karmaşıklık $3n^2$ eğrisinin altında kalır ve hiçbir zaman onu geçmez. $n < 2$ bölgesinde fonksiyon $3n^2$'nin üstünde olabilir, ama küçük $n$ değerleri ihmal edilir. "Algoritma seviyesi" demek bu $k$ ve $n_0$ değerlerini bulmak demektir.

### 9.3 Büyük-Omega ve Büyük-Teta

$n \ge n_0$ boyutundaki bir problemi çözmek için en az $k \cdot g(n)$ birim zamana ihtiyaç duyulacak biçimde $k$ ve $n_0$ bulunabilirse algoritma $\Omega(g(n))$ seviyesindedir (Büyük-Omega). Bu algoritmayı alttan sınırlar: bundan daha iyisi olamaz.

Teta tanımı slaytta şöyledir (ekrandan, 01:35:00): A algoritmasının $n \ge n_0$ boyutundaki problemi çözmek için asgari $k_1 \cdot g(n)$ ve azami $k_2 \cdot g(n)$ birim zamana ihtiyaç duyacağı şekilde $k_1$, $k_2$ ve $n_0$ sabitleri bulunabiliyorsa A'nın teta $g(n)$ seviyesinde olduğu söylenir ve $\Theta(g(n))$ olarak gösterilir:

$$k_2 \cdot g(n) \ge f(n) \ge k_1 \cdot g(n), \quad \text{her } n \ge n_0 \text{ için}$$

Hocanın özeti: Büyük-O "en kötü bu kadar, bundan kötüsü olmaz", Büyük-Omega "en iyi bu kadar, bundan iyisi olmaz", Teta ise "ortalama olarak bu karmaşıklıktadır" demektir. Ders kapsamında her zaman Büyük-O kullanılacak, yani karamsar tarafta kalınıp "olabilecek en kötü budur" garantisi verilecektir.

Örneğin seçmeli ve eklemeli sıralamanın ikisinin de Büyük-O'su $n^2$'dir. Ama eklemeli sıralama ortalamada seçmeli sıralamanın yarısı kadar karşılaştırma yaptığı için kabaca yarı yarıya daha hızlı çalışır; Teta'sı belki $n^2/2$ iken Büyük-O'su $n^2$ kalır. Hocaya göre günümüzde Büyük-O'lar çok farklılaşmayabilir; asıl gelişme Teta'larda olur. Belirli şartlar altında Teta'yı iyileştirdiği ispatlanan bir algoritma, kötü durumu aynı kalsa bile literatüre katkı sayılabilir, hatta yayına dönüşebilir.

> **Ders sonrası not:** Hoca $O$, $\Omega$ ve $\Theta$'yı sırasıyla en kötü, en iyi ve ortalama durumla eşleştirdi. Bu notasyonlar aslında bir fonksiyonun üst, alt ve sıkı (iki taraflı) sınırlarını anlatır. En kötü, en iyi ve ortalama durum ise ayrı kavramlardır ve her birinin $O$, $\Omega$ ya da $\Theta$ ile sınırı verilebilir. Örneğin eklemeli sıralamanın en kötü durumu $\Theta(n^2)$, en iyi durumu (sıralı dizi) $\Theta(n)$'dir. Ayrıca sabit çarpanlar Teta'da da atılır; "Teta'sı $n^2/2$" yerine $\Theta(n^2)$ yazılır.

### 9.4 Grafiklerle Üç Gösterim

Slayttaki üç grafik (ekrandan, 01:40:00):

- (a) $f(n) = \Theta(g(n))$: $n_0$'dan sonra $f(n)$, $c_1 g(n)$ ile $c_2 g(n)$ eğrilerinin arasında kalır.
- (b) $f(n) = O(g(n))$: $n_0$'dan sonra $f(n)$ hep $c\, g(n)$'nin altında kalır.
- (c) $f(n) = \Omega(g(n))$: $n_0$'dan sonra $f(n)$ hep $c\, g(n)$'nin üstünde kalır.

Slayttaki açıklamalar:

- $O$ fonksiyonu üstten, $\Omega$ alttan bağlarken $\Theta$ hem alttan hem üstten bağlamaktadır. Başka açıdan: $\Theta(n)$: $O(n) \ge f(n) \ge \Omega(n)$ olur.
- $\ge$ yerine $>$ konursa sırasıyla $o$ ve $\omega$ gösterimleri elde edilir.

Hoca örnek olarak bir algoritmanın Büyük-O'sunun $n^2$, Teta'sının $n \log n$ olabileceğini; Teta'yı $n \log n$'den $n$'ye indirmenin, Büyük-O $n^2$'de kalsa bile bir iyileştirme olduğunu söyledi. Omega ve Teta'nın hesabı ve ispatları bu dersin hedefi değildir, Algoritma Analizi dersinde ayrıntılı görülecektir.

> **Ders sonrası not:** Hoca eşitlik kaldırılınca "küçük o, küçük teta ve küçük omega" elde edildiğini söyledi. Slaytta da yazdığı gibi yalnız küçük $o$ ve küçük $\omega$ gösterimleri vardır; "küçük teta" diye standart bir gösterim yoktur.

## 10. Büyük-O Özellikleri

Büyüme oranı fonksiyonundan Büyük-O'ya geçerken yapılan sadeleştirmeler slaytta şöyledir (ekrandan, 01:45:00):

1. **Düşük seviyeli terimler göz ardı edilebilir.** Bir algoritma $O(n^3 + 4n^2 + 3n)$ ise aynı zamanda $O(n^3)$'tür. Büyüme oranı fonksiyonu olarak sadece en yüksek seviyeli terim kullanılır. Kübik bir terim varsa $n^2$'nin ve $n$'nin "esamesi okunmaz"; örneğin $n^3 + 17n^2 + 5n + 8$ de $O(n^3)$'tür.
2. **Sabit bir çarpan göz ardı edilebilir.** Bir algoritma $O(5n^3)$ ise aynı zamanda $O(n^3)$'tür. Üç iç içe `for` içinde 5 ya da 8 işlem yapılması mertebeyi değiştirmez; çarpan $n$'ye bağlı değildir.
3. **Büyüme oranı fonksiyonları birleştirilebilir.** $O(f(n)) + O(g(n)) = O(f(n) + g(n))$. Önce $O(n^3)$'lük, sonra $O(4n^2)$'lik iki parça çalışıyorsa toplam $O(n^3 + 4n^2)$ olur, bu da $O(n^3)$'e iner. Çarpma için de aynı kural geçerlidir.

Hoca slaytta olmayan bir noktayı da ekledi: algoritma yalnız $n$'ye bağlı olmayabilir. Dış döngü $n$'ye, iç döngü $k$'ya bağlı iç içe iki döngü (örneğin biri $n$, biri $k$ boyutlu iki dizi üzerinde çalışma) $O(nk)$ karmaşıklığındadır. Döngüler iç içe değil art arda ise $O(n + k)$ yazılır. Ama $k$'nın $n$'den çok küçük olduğu garanti ise ve döngüler iç içe değilse $k$ düşük seviyeli terim gibi atılabilir. İki değişkene birden bağlı iç içe yapılarda ise ikisi de Büyük-O içinde mutlaka gösterilmelidir. Bu tür ifadeler böl ve yönet konusunda tekrar görülecektir.

## 11. Büyük-O Örnekleri

### 11.1 Örnek 1: Basit Döngü

5.3'teki basit döngünün toplam maliyeti $c_1 + c_2 + (n+1)c_3 + n c_4 + n c_5$ idi. $n$ parantezine alınınca (ara adım eklendi):

$$T(n) = (c_3 + c_4 + c_5)\, n + (c_1 + c_2 + c_3) = a n + b$$

Büyük-O kurallarına göre önce sabit $b$ atılır, sonra katsayı $a$ atılır. Kodun karmaşıklığı yalnız $n$'ye ve doğrusal olarak bağlıdır: $O(n)$. Maliyetler hesaplandıktan sonra sadeleştirme yapılınca Büyük-O'ya kendiliğinden geçilmiş olur.

### 11.2 Örnek 2: İç İçe Döngü

5.4'teki iç içe döngüde maliyetler parantezlenince (ara adım eklendi):

$$T(n) = (c_5 + c_6 + c_7)\, n^2 + (c_3 + c_4 + c_5 + c_8)\, n + (c_1 + c_2 + c_3) = a n^2 + b n + c$$

Sabit $c$ ve $n$ mertebesindeki $bn$ atılır, kalan $a n^2$'den katsayı atılır: $O(n^2)$. Kabarcık ve eklemeli sıralamada iç döngü daha az dönse de karmaşıklığın neden $n^2$ kaldığı sorusunun cevabı da budur.

### 11.3 Örnek 3: Üç Bağımlı Döngü

Slayttaki örnek (ekrandan, 02:05:00):

```c
for (i=1; i<=n; i++)
    for (j=1; j<=i; j++)
        for (k=1; k<=j; k++)
            x=x+1;
```

$$T(n) = \sum_{i=1}^{n} \sum_{j=1}^{i} \sum_{k=1}^{j} 1$$

Algoritmanın büyüme oranı fonksiyonu $O(n^3)$ olur. Dış döngü $n$ kez döner, içteki döngüler daha az döner; toplam adım sayısı $n^3$'ten azdır ("bağımlı kübik"). Ama düşük terimler ve katsayılar atıldığında bir $n^3$ terimi kalır, yani bu yapı hiçbir zaman $n^3$'ten kötü olamaz.

Hoca, büyüme oranı fonksiyonunu bulmanın ve onu Büyük-O'ya çevirmenin zor olmadığını, Omega ve Teta'yı ve ortalama değerleri hesaplamanın ise daha karışık olduğunu söyledi; bunlar "maçın ikinci devresine", Algoritma Analizi dersine bırakıldı.

## 12. Özyinelemeli Algoritmalarda Büyük-O: Fibonacci

### 12.1 Yineleme Denklemi

Slayttaki tanımlar (ekrandan, 02:10:00):

- Özyineli fonksiyonların zaman karmaşıklık fonksiyonu $T(n)$, kendisi cinsinden ifade edilir ve $T(n)$ yineleme denklemi (recurrence equation) olarak adlandırılır.
- Özyineli bir fonksiyonun büyüme oranı fonksiyonunu çözebilmek için yineleme ilişkisini çözmek gerekir.

$T(n)$, $T(n-1)$, $T(n-2)$ gibi kendini çağıran terimlerle yazılır. Bu ifadeler birbirinin içine yerleştirilerek (önce $T(n-2)$ $T(n-1)$'in içine, ...) fonksiyonun kendini tekrar tekrar çağırırken toplamda ne kadar maliyete maruz kaldığı çözülür.

### 12.2 Fibonacci Fonksiyonu

Fibonacci sayıları: $F(0) = 0$, $F(1) = 1$ ve sonraki her sayı kendisinden önceki iki sayının toplamıdır. $F(2) = F(1) + F(0) = 1$, $F(3) = F(2) + F(1) = 2$ ve dizi 0, 1, 1, 2, 3, 5, 8, ... diye hızla büyür. İlk akla gelen çözüm tanımı birebir koda çevirmektir (ekrandan, 02:10:00):

```c
int fib(int n)
{
   if (n <= 1)
      return n;
   return fib(n - 1) + fib(n - 2);
}
```

$n \le 1$ için tek bir `if` ile sonuç döner; maliyet sabittir. $n \ge 2$ için `if` kontrolü bir kez yapılır, fonksiyon $n-1$ ve $n-2$ ile iki kez kendini çağırır ve sonuçlar toplanır.

**Soru:** `return n` yerine `return 1` olmamalı mı? **Cevap:** Hoca kontrol etti: Fibonacci'nin 1, 1, 2, 3, 5 ve 0, 1, 1, 2, 3, 5 diye başlayan iki versiyonu vardır. Dizi 0 ile başlatıldığı için ($F(0) = 0$, $F(1) = 1$) `return n` doğrudur; dizi 1'den başlatılsaydı `return 1` yazılırdı.

### 12.3 Yineleme Denkleminin Çözümü

Maliyetler (ekrandan, 02:15:00):

- $n = 0$: $T(0) = c_1$
- $n = 1$: $T(1) = c_2$
- $n > 1$: $T(n) = c_1 + c_2 + T(n-1) + T(n-2) \;\to\; T(n-1) + T(n-2) + c$

Denklemi çözmek için bir kabul yapılır: $T(n-1) \sim T(n-2)$. Aslında $T(n-1) \ge T(n-2)$'dir, ama üstten sınırlanabilir (üstten bound). Yani $T(n-2)$ yerine $T(n-1)$ konursa sonuç bundan daha kötü olamaz. Hoca bunun kesin bir ispat yolunun da olduğunu, onu sonra söyleyeceğini belirtti.

Çözüm adımları (ekrandan, 02:20:00):

$$
\begin{aligned}
T(n) &= T(n-1) + T(n-2) + c \\
     &= 2T(n-1) + c \qquad // \; T(n-1) \sim T(n-2) \text{ yaklaşımı ile} \\
     &= 2\,(2T(n-2) + c) + c \\
     &= 4T(n-2) + 3c \\
     &= 8T(n-3) + 7c \\
     &= 2^k \, T(n-k) + (2^k - 1)\, c
\end{aligned}
$$

Örüntü açıktır: $2T(n-1)$, $4T(n-2)$, $8T(n-3)$, $16T(n-4) + 15c$, $32T(n-5) + \ldots$ biçiminde $2^k$ ile $T(n-k)$ çarpılır; sabit terim de $1, 3, 7, 15$ yani $2^k - 1$ kat büyür. Taban duruma inmek için $n - k = 0$, yani $k = n$ alınır:

$$
\begin{aligned}
T(n) &= 2^n \, T(0) + (2^n - 1)\, c \\
     &= 2^n (1 + c) - c
\end{aligned}
$$

Burada $T(0) = 1$ alınmıştır ($F(0) = 0$ değerinin hesap maliyeti tek bir işlemdir). Sabitler atılınca $T(n) \sim 2^n$ olur; algoritmanın büyüme oranı fonksiyonu $O(2^n)$'dir. Kapalı formun $T(k) = 2T(k-1) + c$ ve $T(0) = 1$ ile uyuştuğu python ile doğrulandı.

Hoca sezgi için kabaca şu değerleri söyledi: $F(3)$ için $2^3 = 8$, $F(4)$ için 16, $F(5)$ için 32, $F(10)$ için 1024 civarında işlem; $F(1000)$ için ise $2^{1000}$ mertebesinde işlem gerekir. Büyük Fibonacci sayılarıyla çalışılıyorsa problem özyinelemeli değil, dinamik programlama yaklaşımıyla döngülü (iteratif) çözülmelidir. Fibonacci burada yalnız özyinelemeli fonksiyonların analizine örnek olduğu için bu biçimde ele alındı.

### 12.4 Çağrı Ağacı

Slayttaki ağaç `fib(6)` hesaplanırken yapılan çağrıları gösterir (ekrandan, 02:25:00). Metin olarak ağaç şöyledir:

```text
fib(6)
├── fib(4)
│   ├── fib(2)
│   └── fib(3)
│       ├── fib(1)
│       └── fib(2)
└── fib(5)
    ├── fib(3)
    │   ├── fib(1)
    │   └── fib(2)
    └── fib(4)
        ├── fib(2)
        └── fib(3)
            ├── fib(1)
            └── fib(2)
```

<!-- BELİRSİZ: Slayttaki ağaçta yapraklar sadeleştirilmiş çizilmiş; bazı fib(1) ve fib(2) düğümlerinin altındaki 0 ve 1 değerleri karede tam eşleştirilemedi. -->

Hoca gezinmeyi adım adım anlattı: `fib(6)` için önce `fib(5)` ve `fib(4)` hesaplanmalıdır. `fib(5)`'e girilince `fib(4)` ve `fib(3)`, `fib(4)`'e girilince `fib(3)` ve `fib(2)` gerekir; böyle böyle taban durumlara inilir, sonuçlar toplanarak geri çıkılır. `fib(2)` daha önce hesaplanmış olsa bile özyinelemeli yapı yüzünden yeniden hesaplanır; `fib(4)` de sağ kolda hesaplandığı hâlde sol kolda bir daha hesaplanır. Slayttaki noktalı yol üzerinde hoca 15 nokta saydı. Bu örnekte `fib(2)` aynı parametreyle 5 kez çalışmak zorunda kalır.

Bu tekrar tekrar çalışmalar yüzünden özyinelemeli algoritmaların karmaşıklıkları genellikle üstel mertebede olur. Fonksiyonun kendi içinde sabit iş yapması bir şanstır; içinde örneğin bir döngü olsaydı karmaşıklık daha da büyürdü. Çağrı ağacının derinliği kadar inilir ve bu $2^n$ mertebesini getirir. Hoca, $T(n)$'lerle uğraşmak istenmese bile böyle iki dallı bir özyinelemeli çağrıda kabaca $2^n$ ile karşılaşılacağının rahatlıkla söylenebileceğini belirtti. Çağrı ağaçları ikili ağaçlar (binary tree) anlatıldıktan sonra ve Algoritma Analizi dersinde daha ayrıntılı incelenecektir.

> **Ek bilgi (derste anlatılmadı):** `fib(6)` hesaplanırken `fib` fonksiyonu toplam 25 kez çağrılır (python ile sayıldı; `fib(2)` 5, `fib(1)` 8, `fib(0)` 5 kez). Gerçek çağrı sayısı $2^n$'den daha yavaş, yaklaşık $\varphi^n$ ($\varphi \approx 1{,}618$, altın oran) hızında büyür. Bu yüzden $O(2^n)$ doğru bir üst sınırdır ama sıkı sınır değildir; derste yapılan $T(n-2) \le T(n-1)$ kabulü de bu üst sınırı verir.

> **Ek bilgi (derste anlatılmadı):** Hocanın andığı döngülü çözümde son iki değer iki değişkende tutulup $n$ kez güncellenir; böylece her Fibonacci değeri bir kez hesaplanır ve süre $O(n)$'e iner.

## 13. En Kötü, En İyi ve Ortalama Durum

Bir algoritma aynı boyuttaki farklı girdiler için farklı sürelere ihtiyaç duyabilir. Örneğin dizide bir eleman aranırken maliyet elemanın nerede olduğuna bağlıdır.

- **En kötü durum (worst case):** $n$ boyutundaki problemi çözmek için gereken azami süredir; algoritma karmaşıklığı için üst sınırdır. Genel olarak algoritmaların en kötü durum davranışları incelenir; hocaya göre Büyük-O bunun için vardır.
- **En iyi durum (best case):** Problemi en az bu kadar sürede çözebilme, daha kısa sürede çözememe durumudur; hoca bunu Omega ile eşleştirdi. Çok kullanışlı değildir, çünkü en iyi durumlar her zaman karşıya çıkmaz.
- **Ortalama durum (average case):** Ortalama süreyi verir. Belirlenmesi çoğunlukla zordur, çünkü veri dağılımlarının bilinmesi ve $k_1$, $k_2$ sabitlerinin tespit edilmesi gerekir.

Bir algoritmanın toplam maliyetini göstermek için en kötü durum analizini kullanmak daha doğrudur. Ders kapsamında bütün karmaşıklıklar Büyük-O üzerinden hesaplanacaktır.

## 14. Sıralı Arama

Aynı problemi çözen iki farklı algoritmanın karmaşıklıklarını karşılaştırmak için iki arama yöntemine bakıldı. Bir dizide bir eleman aranmaktadır. Sıralı arama (sequential search, linear search) kaba kuvvet yaklaşımıdır: birinciden başlanır, sonuncuya kadar gidilir, eleman bulunursa çıkılır. Slayttaki kod (ekrandan, 02:30:00; hoca `return -1` satırındaki eksik "1"i derste düzeltti):

```c
int sequentialSearch(int a[], int size, int x) {
   int i;

   for (i=0; i<size && a[i]!=x; i++);

   if (i==size)
      return -1;

   return i;
}
```

`for` döngüsünün gövdesi boştur, yalnız adım adım ilerler. Döngü iki koşuldan biri bozulunca biter: ya `size`'a ulaşılmıştır ya da aranan değere eşit bir eleman bulunmuştur. `i == size` ise eleman dizide yoktur ve -1 (indis yok) döner; aksi hâlde bulunan indis `i` döner.

Maliyet: en kötü durumda döngü $n$ kez döner, artı karşılaştırma ve dönüş için birkaç sabit maliyet vardır; $T(n) = n + 2$ ya da $c_1 n + c_2 + c_3$ yazılabilir. Sabitler atılınca $O(n)$ kalır. Slayttaki özet (ekrandan, 02:30:00):

- Bulunamazsa $O(n)$.
- Bulunursa:
  - En iyi durum: aranan değer ilk eleman, $O(1)$. Bu çok düşük bir ihtimaldir. Hoca, bunun aslında Omega ile yazılması gerektiğini ($\Omega(1)$), slaytta $O(1)$ kaldığını söyledi.
  - En kötü durum: aranan değer son elemandır, $O(n)$.
  - Ortalama durum: karşılaştırma sayısı $1, 2, \ldots, n$; $\left(\sum_{i=1}^{n} n\right)/n$, $O(n)$.

> **Ders sonrası not:** Slayttaki ortalama ifadesinde toplamın içinde $n$ yazıyor. Karşılaştırma sayıları $1, 2, \ldots, n$ olduğuna göre ortalama büyük olasılıkla $\left(\sum_{i=1}^{n} i\right)/n = (n+1)/2$ olarak kastedilmiştir; sonuç yine $O(n)$'dir.

## 15. İkili Arama

### 15.1 Fikir

Daha iyisi yapılabilir mi? Tek bir kabul gerekir: dizi küçükten büyüğe sıralı verilmiş olmalıdır. Bu durumda baştan sona gitmek yerine ortadan başlanır. Aranan değer ortadakinden büyükse küçüklerin hiçbirine bakmaya gerek yoktur; dizinin yarısı atılır (10 elemanın 5'i). Sonra kalan parçanın ortasına bakılır; aranan yine büyükse yine sol taraf atılır ve geriye yüzde 25 kalır. Böyle yarıya, onun yarısına, onun yarısına bakılarak devam edilir. Toplam karşılaştırma sayısı yaklaşık $\log_2 n + 1$ olur; karmaşıklık kabaca $\log n$ mertebesindedir.

Slayttaki özet (ekrandan, 02:35:00):

- Dizi sıralı ise ikili arama kullanılabilir.
- Aranılan eleman dizide yoksa döngü içerisindeki yineleme sayısı $\lfloor \log_2 n \rfloor + 1$ $\to O(\log_2 n)$.
- Başarılı arama:
  - En iyi durum: aranan değer dizinin bakılan ilk elemanıdır $\to O(1)$.
  - En kötü durum: aranan değer son bakılacak konumdadır, $\lfloor \log_2 n \rfloor + 1$ $\to O(\log_2 n)$.
  - Ortalama durum: karşılaştırma sayısı $< \log_2 n$ $\to O(\log_2 n)$.

### 15.2 Yedi Elemanlı Dizi Örneği

Dizi `0 1 2 3 4 5 6` olsun (ekrandan, 02:35:00).

- **En iyi durum:** 3 aranıyor. İlk bakılan ortadaki eleman 3'tür; bir karşılaştırmada bulunur, $O(1)$.
- **En kötü durum:** 6 aranıyor. İlk bakılan 3; 6 daha büyük olduğu için soldaki üç elemana bakmaya gerek kalmaz. Kalan `4 5 6` parçasının ortası 5; 6 yine büyük. Sağda tek eleman kalır, ortası kendisidir: 6 bulunur. Üçüncü karşılaştırmada, yani $\lfloor \log_2 7 \rfloor + 1 = 3$ adımda.

Her eleman için yineleme sayıları slaytta şöyledir:

| Eleman | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| Yineleme sayısı | 3 | 2 | 3 | 1 | 3 | 2 | 3 |

Ortalama yineleme sayısı $17/7 = 2{,}4285 < \log_2 7 \approx 2{,}81$ (python ile doğrulandı). 0, 2, 4 ve 6 değerlerini bulmak için en çok 3 karşılaştırma gerekir; 7 kez bakmak yerine en çok 3 kez bakılır. 8 elemana kadar da 3 karşılaştırma yeter. Böylece karmaşıklık $O(n)$'den $O(\log_2 n)$'e iner.

### 15.3 Logaritmik Kazancın Büyüklüğü

$\log_2 n$ değerleri: $n = 16$ için 4, 64 için 6, 256 için 8, 1024 için 10. Yani 1024 değer arasında yalnız 10 karşılaştırmayla sonuç bulunur. Bir milyon değerde yaklaşık 20, bir milyar değerde (bir milyonun yaklaşık 1024 katı) yaklaşık 30 karşılaştırma yeter. Sıralı aramada en kötü durumda bir milyon bakış gerekirdi. Hoca, karmaşıklığı logaritmik mertebeye indirebilmenin, aramada ya da sıralamada yapılan karşılaştırmalarda $n$'ye karşı çok ciddi bir kazanç olduğunu vurguladı.

### 15.4 İkili Arama Kodu

Slayttaki kod (ekrandan, 02:40:00):

```c
int binarySearch(int a[], int size, int x) {
   int low =0;
   int high = size -1;
   int mid; // aranan değer bulunursa mid konumu tutar.

   while (low <= high) {
    mid = (low + high)/2;

    if (a[mid] < x)
       low = mid + 1;
    else if (a[mid] > x)
       high = mid - 1;
    else
       return mid;
   }
   return -1;
}
```

Fonksiyon sıralı aramayla aynı parametreleri alır: dizi, boyut ve aranan değer. Arama alanının başını (`low`), sonunu (`high`) ve bakılacak orta indisi (`mid`) bilmek gerekir. Arama, `low` ile `high` yer değiştirene (ya da tek bir `mid` elemanı kalana) kadar sürer. `mid = (low + high) / 2` işlemi arama uzayını her adımda ikiye böler; dizinin önce yarısı, sonra kalanın yarısı atılır ve uzay logaritmik olarak küçülür.

- `a[mid] < x` ise aranan değer daha büyüktür; sağ tarafa bakılır ve başlangıç `mid + 1`'e çekilir.
- `a[mid] > x` ise aranan değer daha küçüktür; büyüklere bakmaya gerek yoktur ve bitiş `mid - 1`'e çekilir.
- İkisi de değilse `mid` aranan indistir ve hemen döndürülür.

Döngü $n$'ye bağlı olarak en çok yaklaşık $\log n$ kez döner; 8 eleman için en çok 3 karşılaştırma yapılır. Döngüden çıkılırsa eleman dizide yoktur ve -1 döner. Hoca, slayta sığsın diye yalnız fonksiyonun verildiğini, ödevlerde ise `main` fonksiyonu ve değişken tanımlarıyla tam çalışan kod beklediğini söyledi.

## Örnek Sorular

**1. Kabarcık sıralama izi** (ekrandan, 00:15:00)

`8 5 2 6 9 3 1 4 0 7` dizisine kabarcık sıralamanın ilk turunu ($i = 0$) uygulayın.

> **Çözüm:** Derste adım adım verildi (bkz. 1.2). Komşu çiftler soldan sağa karşılaştırılır ve yanlış sıradakiler takas edilir. Tur sonunda dizi `5 2 6 8 3 1 4 0 7 9` olur; 9 son konuma yerleşir. Turda 8 takas yapılır.

**2. Eklemeli sıralama izi** (ekrandan, 00:25:00)

Aynı diziye eklemeli sıralama uygulayın; her adımda $i$, $j$ ve anahtarı izleyin.

> **Çözüm:** Derste adım adım verildi (bkz. 2.2). $i = 1$: `5 8 ...`; $i = 2$: `2 5 8 ...`; $i = 3$: `2 5 6 8 ...`; $i = 4$: değişiklik yok; $i = 5$: `2 3 5 6 8 9 ...`; $i = 6$: `1 2 3 5 6 8 9 ...`; $i = 7$: `1 2 3 4 5 6 8 9 ...`; $i = 8$: `0 1 2 3 4 5 6 8 9 7`; $i = 9$: `0 1 2 3 4 5 6 7 8 9`.

**3. Satır maliyeti** (derste sözlü, 00:44:31)

`i = i + 1;` satırında hem toplama hem atama olduğuna göre, $n$ kez dönen döngüde bu satırın maliyeti $2n$ mi olur?

> **Çözüm:** Derste verildi. Hayır; satır tek bir atomik işlem gibi bir maliyetle ($c_4$) gösterilir ve maliyet $n c_4$ olur. İstenirse $c_{4.1} + c_{4.2}$ diye ayrılabilir, ama bu mertebeyi değiştirmez.

**4. Döngülerin büyüme oranı** (ekrandan, 01:15:00 ve 01:20:00)

Aşağıdaki döngülerin büyüme oranlarını bulun: `for(i=0; i<1000; i++)`, `for(i=0; i<1000; i+=2)`, `for(i=0; i<1000; i*=2)`, ve iç içe `j<1000`, `j<i`, `j*=2` döngüleri.

> **Çözüm:** Derste verildi. Sırasıyla $n$, $n/2$ (doğrusal), $\log n$; iç içe olanlar $n^2$, $n(n+1)/2$ (bağımlı kuadratik), $n \log n$. Bir öğrencinin yakaladığı gibi `i=0` ile başlayıp `i*=2` yapan döngü sonsuz döngüdür; sayacın 1'den başlaması gerekir (bkz. 8. bölüm).

**5. Algoritma seviyesi** (ekrandan, 01:30:00)

Bir algoritma $f(n) = n^2 - 3n + 10$ saniye gerektiriyor. Her $n \ge n_0$ için $k n^2 > f(n)$ olacak $k$ ve $n_0$ bulun; algoritmanın seviyesi nedir?

> **Çözüm:** Derste verildi. $k = 3$, $n_0 = 2$: $3n^2 > n^2 - 3n + 10 \iff 2n^2 + 3n - 10 > 0$; $n = 2$ için $4 > 0$ (ara adım eklendi). Algoritma $O(n^2)$ seviyesindedir.

**6. Büyük-O sadeleştirme** (ekrandan, 01:45:00)

$O(n^3 + 4n^2 + 3n)$, $O(5n^3)$ ve $O(n^3) + O(4n^2)$ ifadelerini sadeleştirin.

> **Çözüm:** Derste verildi. Üçü de $O(n^3)$'tür: düşük seviyeli terimler ve sabit çarpanlar atılır, toplanan fonksiyonlarda en büyük terim kalır.

**7. Üç iç içe döngü** (ekrandan, 02:05:00)

`for (i=1; i<=n; i++) for (j=1; j<=i; j++) for (k=1; k<=j; k++) x=x+1;` kodunun büyüme oranı fonksiyonunu yazın.

> **Çözüm:** Derste $T(n) = \sum_{i=1}^{n}\sum_{j=1}^{i}\sum_{k=1}^{j} 1$ yazıldı ve sonucun $O(n^3)$ olduğu söylendi.

> **Çözüm (derste verilmedi):** Toplamın kapalı hâli $T(n) = \dfrac{n(n+1)(n+2)}{6}$'dır (iç toplam $j$, ortadaki $i(i+1)/2$ verir). $n = 10$ için 220 eder (python ile doğrulandı). En büyük terim $n^3/6$ olduğundan $O(n^3)$'tür.

**8. Fibonacci'nin karmaşıklığı** (ekrandan, 02:15:00 ve 02:20:00)

`fib(n)` özyinelemeli fonksiyonu için yineleme denklemini kurun ve çözün.

> **Çözüm:** Derste verildi. $T(n) = T(n-1) + T(n-2) + c$; $T(n-1) \sim T(n-2)$ kabulüyle $T(n) = 2^k T(n-k) + (2^k - 1)c$; $k = n$ için $T(n) = 2^n(1 + c) - c$, yani $O(2^n)$ (bkz. 12.3).

**9. Fibonacci'nin başlangıç değeri** (derste sözlü, 02:11:39)

Fibonacci kodunda `return n` yerine `return 1` yazılmalı mı?

> **Çözüm:** Derste verildi. Dizi $F(0) = 0$, $F(1) = 1$ ile başlatıldığı için `return n` doğrudur; dizi 1, 1, 2, 3, 5 diye başlatılsaydı `return 1` yazılırdı.

**10. İkili aramada ortalama yineleme** (ekrandan, 02:35:00)

`0 1 2 3 4 5 6` dizisinde her eleman için ikili aramanın kaç yinelemede sonuç verdiğini bulun ve ortalamayı hesaplayın.

> **Çözüm:** Derste verildi. Yineleme sayıları sırasıyla 3, 2, 3, 1, 3, 2, 3; toplam 17, ortalama $17/7 \approx 2{,}43 < \log_2 7 \approx 2{,}81$.

## Dersin Toparlaması

Ders önceki haftadan kalan kabarcık ve eklemeli sıralamayla başladı. İkisi de iç içe iki döngüyle çalışır ve $O(n^2)$ mertebesindedir; eklemeli sıralama sıralı parçalara hiç bakmadığı için pratikte daha hızlıdır. Ardından algoritma analizinin neden teorik yapılması gerektiği anlatıldı: empirik ölçüm donanıma, dile ve kodlama biçimine bağlıdır. Teorik analizde her satıra bir maliyet ve tekrar sayısı yazılır; döngüler çarpan, art arda komutlar toplam olarak gelir. Bu maliyetlerden çıkan büyüme fonksiyonu, düşük seviyeli terimler ve sabit çarpanlar atılarak Büyük-O gösterimine çevrilir. Büyük-O bir üst sınır, Omega bir alt sınır, Teta ise iki taraflı sınırdır; ders boyunca Büyük-O kullanılacaktır.

Dersin son bölümünde özyinelemeli algoritmaların karmaşıklığı yineleme denklemiyle bulundu: özyinelemeli Fibonacci $O(2^n)$ çıktı ve bunun nedeni çağrı ağacında aynı alt problemlerin defalarca hesaplanmasıdır. Aynı problemi çözen iki algoritmanın karşılaştırması olarak sıralı arama ($O(n)$) ve sıralı dizide ikili arama ($O(\log n)$) incelendi; logaritmik mertebeye inmenin büyük girdilerde ne kadar büyük kazanç sağladığı görüldü. Hoca ileride böl ve yönet yaklaşımıyla birleştirmeli sıralamanın işleneceğini, Omega, Teta ve ortalama durum hesaplarının ayrıntısının ise Algoritma Analizi dersine kaldığını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
