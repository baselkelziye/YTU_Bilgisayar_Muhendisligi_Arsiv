# Ders 16 Genişletilmiş Notu: Sıralama Algoritmaları: Bubble Sort, Selection Sort ve Insertion Sort

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki konudan bağlantı: sıralı dizide arama
- 2. Sıralama probleminin tanımı
- 3. Sıralama algoritmalarının değerlendirilmesi
- 4. Bubble Sort (kabarcık sıralama)
- 5. Selection Sort (seçmeli sıralama)
- 6. Insertion Sort (eklemeli sıralama)
- 7. Kararlılık karşılaştırması
- 8. Daha hızlı yöntemler ve ödünleşimler
- 9. Akış diyagramı ve sözde kod yazımında sık yapılan hatalar
- Örnek Sorular

## 1. Önceki konudan bağlantı: sıralı dizide arama

Önceki haftalarda dizi işlemleri, özellikle listelerde arama ve ekleme konuşulmuştu. Arama yaparken girdinin sıralı olması bir avantaja çevrilebiliyordu ve bunun en etkili örneği ikili arama (binary search) idi. Hoca, ikili aramanın $\log_2 n$ mertebesinde çalıştığını hatırlattı ve algoritma analizi düzeyine gelindiğinde, sıralı bir dizide arama için asimptotik olarak inilebilecek alt sınırın da bu mertebe olduğunun gösterileceğini söyledi. Bu nedenle ikili arama, von Neumann mimarisinde sıralı (ardışık) çalışan algoritmalar arasında arama için olabilecek en etkili çözümlerden biridir.

Bu bağlantı yeni problemi de hazırlar: aramayı hızlandırmak için verinin önce sıralı olması gerekir. Sıralama, bilgisayar bilimlerinde çok sık karşılaşılan ve pek çok algoritmanın içinde mutlaka yapılması gereken bir işlemdir.

## 2. Sıralama probleminin tanımı

### 2.1 Resmi tanım

Bir şeyleri masanın üzerinde sıraya dizmek gündelik anlamda sıralamadır, ama bilgisayar bilimlerinde problemin resmi bir tanımı gerekir. Slayttaki tanım şöyledir (ekrandan, 00:10:00):

- Sıralama: aynı türden nesnelerden oluşan bir koleksiyonu, birbirini büyüklük-küçüklük açısından mantıksal bir düzene sokmak.
- Girdi: $\{a_1, a_2, \dots, a_n\}$
- Çıktı: girdinin $\{a_1', a_2', \dots, a_n'\}$ permütasyonu; öyle ki $a_1' \le a_2' \le \dots \le a_n'$

Hoca "büyüklük" ve "küçüklük" sözcüklerinin aynı kavrama iki farklı bakış olduğunu belirtti. Koleksiyon bizim için şimdilik bir dizi olabilir: bir sayı dizisi ya da bir karakter dizisi.

Çıktının girdinin bir **permütasyonu** olması üç şey demektir: çıktıdaki bütün elemanlar girdiden gelir, her eleman girdideki kadar tekrar eder ve dışarıdan hiçbir değer eklenmez. Bu permütasyon ayrıca her elemanın kendisinden sonra gelenden küçük ya da ona eşit olması koşulunu sağlamalıdır. Bu iki şartı sağlayan çıktıyı üreten algoritma, sıralama problemini çözmüş olur.

### 2.2 Örnek: tekrar eden elemanlar

Slayttaki örnekte girdi `8 2 4 4 4 9 3 6` dizisidir; üç 4 farklı renklerle (siyah, kırmızı, gri) yazılmıştır (ekrandan, 00:10:00). Üç farklı çıktı gösterildi:

- `2 3 4 4 4 6 8 9` (siyah, kırmızı, gri)
- `2 3 4 4 4 6 8 9` (kırmızı, gri, siyah)
- `2 3 4 4 4 6 8 9` (kırmızı, siyah, gri)

Üçü de girdinin permütasyonudur ve sıralama koşulunu sağlar; dolayısıyla üçü de geçerli sıralanmış çıktıdır. Aralarındaki tek fark, tekrar eden elemanların diziliş sırasıdır. Bu fark, ilerideki "kararlılık" ölçütünün çıkış noktasıdır.

### 2.3 Kullanım alanları

Sıralama algoritmaları işlemlerin sıraya konması (transaction processing), pek çok kombinatoryal optimizasyon problemi ve farklı bilim dallarındaki problemlerin bilgisayar yöntemleriyle çözülmesinde kullanılır. Slaytta astrofizik, moleküler dinamik, dilbilim, genbilim ve hava tahmini sayılıyor (ekrandan, 00:10:00). Slaytın son satırı da 20. yüzyılın en iyi 10 algoritmasından birinin bir sıralama algoritması, QuickSort, olduğunu söylüyor. Hoca QuickSort'un ileride Veri Yapıları dersinde ayrıntılı inceleneceğini; orada önemli olanın sıralamanın kendisinden çok algoritmanın tasarımı olacağını belirtti.

## 3. Sıralama algoritmalarının değerlendirilmesi

Literatürde aynı işi yapan pek çok sıralama algoritması vardır; her birinin kendine özgü bir kullanım amacı ya da işimize yarayan bir özelliği olabilir. Bunları karşılaştırmak için üç temel ölçüt kullanılır (ekrandan, 00:15:00).

### 3.1 Performans

Performans (başarım), en kaba anlamıyla algoritmanın çalışma zamanıdır. Büyük O gösteriminde olduğu gibi, genellikle en kötü durumdaki toplam işlem sayısıyla ifade edilir. Sıralama algoritmalarının çok büyük çoğunluğu elemanları birbiriyle karşılaştırarak (küçüktür, büyüktür gibi mantıksal işlemlerle) karar verir. Bu yüzden ilk ölçüt **karşılaştırma sayısıdır**. Karşılaştırmaların sonucunda dizi üzerinde yer değiştirmeler de yapılır; bu nedenle **yer değiştirme sayısı** da en az onun kadar önemlidir. Adil bir karşılaştırma için çalışma zamanı, toplam karşılaştırma sayısı ve toplam yer değiştirme sayısı cinsinden ifade edilmelidir.

Karşılaştırma ya da yer değiştirme yapmayan sıralama algoritmaları da vardır; hoca bunların ileriki derslerde görüleceğini söyledi. Onlarda çalışma zamanı, diziye kaç kez erişildiği (dizi erişim sayısı) üzerinden değerlendirilir.

### 3.2 Ekstra bellek

İkinci ölçüt, algoritmanın sonucu üretmek için ne kadar ek alana ihtiyaç duyduğudur. İki yaklaşım vardır:

- **Yerinde sıralama (in-place sort):** Ek alan gerekmez ya da gereken ek alan sabittir. Az sayıda fonksiyon çağrısı için bir yığıt (stack) ya da sabit sayıda geçici değişken sayılmaz. Örneğin iki elemanın yerini değiştirmek için en az bir geçici bellek gözü gerekir; hoca bunun "ekstra bellek kullandı" sayılmayacağını vurguladı.
- **Harici bellekte sıralama (out-of-place sort):** Çıktıyı oluşturmak için girdi kadar ek alan gerekir.

Hocanın benzetmesi bir kitap rafıdır. Raftaki $n$ kitabı yazar adına göre A'dan Z'ye dizmek istiyorsunuz. Oda o kadar dolu ki kitapları indirip koyacak hiçbir yer yok: elinizde tek bir kitap tutabilirsiniz. En küçük kitabı bulur, birinci sıradaki kitabı elinize alır, en küçüğü birinci sıraya koyar, elinizdekini boşalan yere yerleştirirsiniz. Bu, yerinde sıralamadır; "sabit sayıda değişken" tek eldeki kitaptır. Oda boşsa bütün kitapları yere indirip oradan önce A'yı, sonra B'yi bulup rafa dizebilirsiniz; bu da harici bellekle sıralamadır, çünkü yere indirilen kitaplar $n$ kitaplık yer kaplar.

### 3.3 Tekrar eden değerler: kararlılık

Üçüncü ölçüt, algoritmanın tekrar eden değerlere nasıl davrandığıdır:

- **İstikrarlı (stable) sıralama:** Girdide tekrar eden değerler çıktıda aynı sırayla yer alır. Birinci tekrar ilk, ikinci tekrar ikinci, son tekrar en sonda olur. Bölüm 2.2'deki örnekte siyah, kırmızı, gri sırası çıktıda da korunur.
- **İstikrarsız (unstable) sıralama:** Tekrarların yeri garanti edilmez; algoritma yalnız değerlerin sıralanmasını sağlar.

Hoca Türkçe karşılıkların biraz garip durduğunu, İngilizce "stable" ve "unstable" terimlerinin daha anlaşılır olduğunu söyledi.

Kararlılığa neden ihtiyaç duyulabileceğini bir kuyruk örneğiyle anlattı. İnsanlar bir kuyruğa giriyor ve yaşlarına göre küçükten büyüğe sıralanmaları isteniyor: önce 20 yaşındaki, sonra 30 yaşındaki kişi öne alınıyor. Sonra 40 yaşında birkaç kişi var. Bunları karışık bir sırayla mı alacağız, yoksa kuyruğa geliş sıralarını (önce siyah saçlı, sonra kırmızı elbiseli, sonra gri montlu kişi) mi koruyacağız? Geliş sırası korunmak isteniyorsa kararlı çalışan bir sıralama algoritması gerekir. Böyle bir gereksinim yoksa kararsız bir algoritma kullanmak uygundur, çünkü büyük olasılıkla daha hızlı yöntemler bulunabilir.

### 3.4 Dersin planı

Hoca bu derste şu yöntemlerin işleneceğini söyledi: önce akla ilk gelen en basit çözüm olan kabarcık sıralama (Bubble Sort) ve onun nasıl iyileştirileceği; sonra yer değiştirme sayısını azaltmayı hedefleyen seçmeli sıralama (Selection Sort); son olarak eklemeli sıralama (Insertion Sort). Shell Sort'un bu derste işlenmeyeceğini belirtti.

## 4. Bubble Sort (kabarcık sıralama)

### 4.1 Fikir

Akla gelen ilk yol, elemanları bir döngüyle gezip ikişer ikişer karşılaştırmaktır. Bölüm 2.2'deki dizinin ilk iki elemanı 8 ve 2'dir. 2 küçük olduğu için solda, 8 ise sağda olmalıdır; ikisinin yerini değiştiririz: `2 8 4 4 4 9 3 6`. Sonra 8 ile 4'e bakarız; 8 yine sağa geçmelidir. Böyle devam ederken 9'a geldiğimizde 9'un 8'den büyük olduğunu görürüz; bundan sonra taşınan 9 olur. Bir tur sonunda en büyük sayı sona taşınmıştır.

Bir eleman yerini bulduktan sonra aynı işlem kalan $n-1$ eleman için, sonra $n-2$ eleman için tekrarlanır ve bu $n-1$ tur sürer. Her turda kalanların en büyüğü, köpüren bir gazozdaki kabarcık gibi sona doğru yükselir. Algoritmanın adı buradan gelir. Slayttaki özet (ekrandan, 00:25:00):

- Dizi elemanlarını baştan sona iki iki karşılaştır, büyük olanı sona taşı.
- En büyük eleman kabarcık gibi dizinin en sonuna doğru taşınır.

### 4.2 Sözde kod ve akış diyagramı

Slayttaki sözde kod (ekrandan, 00:25:00):

```text
input: n, A[n]
for i <- 1 to n-1 do
  for j <- 1 to n-i do
    if A[j+1] < A[j]
      tmp    <- A[j]
      A[j]   <- A[j+1]
      A[j+1] <- tmp
```

Hoca derste bunu akış diyagramına da dönüştürdü (ekrandan, 00:30:00). Akış şöyledir:

```text
Başla
  -> Oku: n, A[n]
  -> Dış döngü: i = 1'den n-1'e, birer artarak
       -> İç döngü: j = 1'den n-i'ye, birer artarak
            -> Karar: A[j+1] < A[j] ?
                 Evet: tmp <- A[j]; A[j] <- A[j+1]; A[j+1] <- tmp
                 Hayır: devam
            -> iç döngünün başına dön
       -> dış döngünün başına dön
  -> Diziyi yazdır
Dur
```

İç döngünün sınırı $n-i$'dir. İlk turda en büyük eleman sona taşındığı için ikinci turda sona kadar gitmeye gerek yoktur; her turda bir eleman daha yerini bulur ve iç döngü bir kısalır. Ayrıca karşılaştırma her zaman bir sonraki elemanla yapıldığından ($A[j]$ ile $A[j+1]$), $j$'nin son değeri $n-1$ olduğunda son karşılaştırma $A[n]$ ile $A[n-1]$ arasında olur.

Yani Bubble Sort bir okuma, iç içe iki döngü, bir yer değiştirme (swap) işlemi ve bir yazdırma işleminden oluşur.

### 4.3 Karşılaştırma sayısı

Karşılaştırma `if` satırında yapılır. Dış döngü $n-1$ kez döner. İç döngü $i = 1$ iken $n-1$, $i = 2$ iken $n-2$ ve en sonunda 1 kez döner. Hoca bunu bir $n \times n$ matrisin yalnız üçgen biçimindeki yarısını taramaya benzetti:

$$(n-1) + (n-2) + \dots + 1 = \frac{n(n-1)}{2}$$

Bu yaklaşık $n^2/2$, yani $n^2$ mertebesinde karşılaştırma demektir. Bunlara ek olarak, `if` doğru çıktığında yer değiştirmeler de yapılır.

### 4.4 C kodu

Hoca ardından aynı algoritmanın C kodunu gösterdi: `#define n 5` ile 5 elemanlı `{62, 25, 8, 23, 17}` dizisi (kullanıcıdan okumak yerine hız için doğrudan atanmış), döngü değişkenleri `i`, `j` ve geçici değişken `tmp`. Dış döngü `0`'dan `n-1`'e, iç döngü `0`'dan `n-i-1`'e gider; karşılaştırma doğruysa swap yapılır ve sonunda dizi yazdırılır. C'de indisler 0'dan başladığı için sınırlar sözde koda göre birer kaymıştır. <!-- BELİRSİZ: Bubble Sort C kodu slaytı karelerde yok (00:33:03 civarı); kodun tam metni altyazıdan kurulamadı. Yapısı, karelerde görünen Selection Sort koduyla aynı iskelettedir. -->

### 4.5 Adım adım örnek

Derste kullanılan dizi `8 5 2 6 9 3 1 4 0 7` idi; 0-9 arasındaki rakamların her biri bir kez geçer (ekrandan, 00:35:00). İndisler 0'dan 9'a kadardır.

**Tur i = 0.** 8 ile 5 karşılaştırılır; önceki büyük olduğu için yer değiştirirler: `5 8 2 6 9 3 1 4 0 7`. 8, bir kabarcık gibi bir sağa yükselmiştir. Sonra 8 ile 2: yer değiştirir. 8 ile 6: yer değiştirir. Böylece 8 en baştan dördüncü göze kadar taşınmıştır. Sonra 8 ile 9: soldaki büyük değil, değişme yok. Hoca bunu "bu kabarcığın gazı buraya kadarmış; artık daha büyük bir baloncuk var" diye anlattı. Bundan sonra 9 taşınır: 9 ile 3, 9 ile 1, 9 ile 4, 9 ile 0, 9 ile 7 karşılaştırılır ve hepsinde yer değiştirir. Tur sonunda:

```text
5 2 6 8 3 1 4 0 7 | 9
```

**Tur i = 1.** İç döngü artık bir eksik gider; 9'a dokunulmaz. 5 ile 2 yer değiştirir; 5 ile 6 değişmez (artık 6 taşınır); 6 ile 8 değişmez (8 taşınır); 8 sırasıyla 3, 1, 4, 0 ve 7 ile yer değiştirerek sona varır:

```text
2 5 6 3 1 4 0 7 | 8 9
```

**Tur i = 2.** 2-5 ve 5-6 değişmez; 6 sırasıyla 3, 1, 4, 0 ile yer değiştirir; 6 ile 7 değişmez:

```text
2 5 3 1 4 0 6 | 7 8 9
```

**Tur i = 3** (ekrandan, 00:40:00). 2-5 değişmez; 5 sırasıyla 3, 1, 4, 0 ile yer değiştirir; 5-6 değişmez:

```text
2 3 1 4 0 5 | 6 7 8 9
```

**Tur i = 4.** 2-3 değişmez; 3-1 değişir; 3-4 değişmez; 4-0 değişir; 4-5 değişmez:

```text
2 1 3 0 4 | 5 6 7 8 9
```

**Tur i = 5.** 2-1 değişir; 2-3 değişmez; 3-0 değişir; 3-4 değişmez:

```text
1 2 0 3 | 4 5 6 7 8 9
```

**Tur i = 6.** 1-2 değişmez; 2-0 değişir; 2-3 değişmez:

```text
1 0 2 | 3 4 5 6 7 8 9
```

**Tur i = 7.** 1-0 değişir; 1-2 değişmez:

```text
0 1 | 2 3 4 5 6 7 8 9
```

**Tur i = 8** (ekrandan, 00:45:00). Yalnız 0 ile 1 karşılaştırılır, değişme olmaz. Tek kalan eleman kendi içinde zaten sıralıdır. Sonuç `0 1 2 3 4 5 6 7 8 9`.

Hoca 0'ın başa doğru her turda yalnız bir göz ilerleyebildiğine dikkat çekti: büyük elemanlar bir turda sona kadar gidebilir, küçük elemanlar ise her turda ancak bir adım sola kayar. Her turda yapılan karşılaştırma bir azalır ve toplam iş üçgen biçimini alır. Bu dizide toplam $9 + 8 + \dots + 1 = 45$ karşılaştırma yapılır (python ile doğrulandı; yer değiştirme sayısı 28'dir, derste sayılmadı).

### 4.6 En kötü durum

**Soru:** Bubble Sort için en kötü durumdaki girdi nasıl olur? **Cevap:** Bir öğrenci "ters sıralanmış olursa" diye cevap verdi; hoca onayladı. En kötü durumda her karşılaştırmanın ardından mutlaka yer değiştirme yapılır.

Örnek: `6 4 2 1` (ekrandan, 00:45:00).

- Tur 1: 6-4 değişir (`4 6 2 1`), 6-2 değişir (`4 2 6 1`), 6-1 değişir (`4 2 1 | 6`). Kalan `4 2 1` olduğu gibi sola kaymıştır.
- Tur 2: 4-2 değişir (`2 4 1 6`), 4-1 değişir (`2 1 | 4 6`).
- Tur 3: 2-1 değişir (`1 | 2 4 6`).

Toplam 3 + 2 + 1 = 6 karşılaştırma ve 6 yer değiştirme. Her adımda yapılabilecek en fazla karşılaştırma ve üstüne yer değiştirme yapılmıştır; yine $n^2$ mertebesinde işlem.

### 4.7 En iyi durum

**Soru:** Bubble Sort için en iyi girdi nedir? **Cevap:** Bir öğrenci "zaten sıralı olması" dedi.

Örnek: `1 2 4 6`. Tur 1'de 1-2, 2-4, 4-6 karşılaştırılır, hiç yer değiştirme yok; tur 2'de 1-2, 2-4; tur 3'te 1-2. Yine 6 karşılaştırma, ama 0 yer değiştirme. Hoca, algoritmanın çalışma prensibi gereği en iyi durumda da $n^2$ mertebesinde karşılaştırma yapmak zorunda kalındığını vurguladı.

> **Ders sonrası not:** Hoca bu noktada sayıyı bir an "$n-1$ kare olduğu için 9'a yakın" diye yorumladı. Doğrusu: 4 elemanlı dizide bayraksız Bubble Sort'un karşılaştırma sayısı $\frac{n(n-1)}{2} = \frac{4 \cdot 3}{2} = 6$'dır; bu da $n^2$ mertebesindedir.

> **Hocanın vurgusu:** Bubble Sort kullandığınızda en iyi durumda da en kötü durumda da $n^2$ mertebesinde karşılaştırmayı muhakkak yapmak zorundasınız.

### 4.8 İyileştirilmiş Bubble Sort

**Soru:** İç döngü bir tur boyunca hiç yer değiştirme yapmıyorsa, kalan elemanların sıralı olduğunu söyleyebilir miyiz? **Cevap:** Evet. Bu durumda algoritma erken durdurulabilir.

Bunun için iki değişiklik gerekir. Birincisi, `for` döngüsü her zaman sona kadar gittiği için döngüler `while` ile kurulur. İkincisi, iç döngüye girmeden önce bir bayrak (flag) değişkeni sıfırlanır; iç döngüde hiç yer değiştirme olmazsa bayrak 1 yapılır. Dış `while` döngüsünün şartı bayrağı da kontrol ettiği için bayrak 1 olunca döngüden çıkılır. Hoca bunu "iyileştirilmiş (enhanced) Bubble Sort" diye adlandırdı.

> **Hocanın vurgusu:** Ne yaparsanız yapın, en kötü durumda yine $n^2$ mertebesinde karşılaştırma yapmak zorunda kalırsınız.

Derste kullanılan `8 5 2 6 9 3 1 4 0 7` örneğinde erken durma kazancı yoktur, çünkü 0 her turda yalnız bir göz sola ilerleyebilir ve son tura kadar yer değiştirmeler sürer.

> **Ek bilgi (derste anlatılmadı):** Bayraklı sürümde sıralı bir girdi için ilk turda hiç yer değiştirme olmaz ve algoritma $n-1$ karşılaştırmayla durur. Bu yüzden iyileştirilmiş Bubble Sort'un en iyi durumu doğrusal mertebeye iner.

## 5. Selection Sort (seçmeli sıralama)

### 5.1 Fikir

Bubble Sort "karşılaştır, büyüğü sona taşı" mantığıyla körlemesine ilerler. Hoca şu soruyu sordu: Madem iç içe iki tarama yapıyoruz, problemi başka bilinen bir probleme, en küçüğü (ya da en büyüğü) bulma problemine benzetebilir miyiz?

Elimizde $n$ eleman varken bunların en küçüğünü bulup birinci elemanla yer değiştirirsek, birinci gözde en küçük eleman olduğu garanti olur. Sonra 2'den $n$'e kadar kalan $n-1$ elemanın en küçüğünü bulup ikinci gözle yer değiştiririz; sonra 3'ten $n$'e kadarki $n-2$ elemanın en küçüğünü üçüncü gözle. Böyle azalta azalta gidilir. Kazanç şudur: yer değiştirme, iç döngü bittikten sonra yalnız bir kez yapılır. Böylece toplam yer değiştirme sayısı $n$ mertebesine iner.

Slayttaki özet (ekrandan, 00:55:00):

- Her iterasyonda en küçük (ya da en büyük) eleman seçilir, baştan başlayarak yerleştirilir.
- Kalan elemanların en küçüğü (ya da büyüğü) seçilir, takip eden sıraya yerleştirilir.

Hoca, en büyüğü seçip başa yerleştirmenin büyükten küçüğe sıralama yapacağını; en büyüğü seçip sona koymanın da aynı işi göreceğini ekledi.

### 5.2 Sözde kod ve akış diyagramı

Slayttaki sözde kod (ekrandan, 00:55:00):

```text
Input: n, A[n]
for i <- 1 to n-1 do
  min <- i
  for j <- (i+1) to n do
    if A[j] < A[min]
      min <- j
  tmp    <- A[i]
  A[i]   <- A[min]
  A[min] <- tmp
```

Akış diyagramı derste şöyle kuruldu:

```text
Başla
  -> Oku: n, A[n]
  -> Dış döngü: i = 1'den n-1'e, birer artarak
       -> min <- i   (kalanların ilki şimdilik en küçük kabul edilir)
       -> İç döngü: j = i+1'den n'e, birer artarak
            -> Karar: A[j] < A[min] ?
                 Evet: min <- j
       -> Swap: A[i] ile A[min] yer değiştirir
  -> Diziyi yazdır
Dur
```

Dış döngü $n-1$ kez döner, çünkü tek eleman kaldığında o zaten sıralıdır. İç döngü, kalan elemanların en küçüğünün **indisini** bulur; asıl yer değiştirme iç döngü bittikten sonra bir kez yapılır.

### 5.3 C kodu

Slayttaki C kodu (ekrandan, 01:00:00); `mi` en küçük elemanın indisini tutar:

```c
#include <stdio.h>
#define n 5
int main(){
    int arr[n] = {62, 25, 8, 23, 17};
    int i,j,mi,tmp;
    for (i = 0; i < n-1; i++){
        mi = i;
        for (j = i+1; j < n; j++)
            if (arr[j] < arr[mi])
                mi = j;
        tmp = arr[mi];
        arr[mi] = arr[i];
        arr[i] = tmp;
    }
    for (i=0; i < n; i++)
        printf("%d ", arr[i]);
    printf("\n");
    return 0;
}
```

Bu kod `gcc -Wall` ile derlendi ve çalıştırıldı; çıktı `8 17 23 25 62` oldu. C'de indisler 0'dan başladığı için dış döngü `i < n-1` koşuluyla 0'dan $n-2$'ye kadar gider.

Hoca kısa değişken adlarını slayta sığsın diye seçtiğini, ama yazılı çalışmalarda `a, b, c, d` yerine `maxIndis`, `minIndis` gibi anlamlı adlar kullanılmasının okuyanın işini çok kolaylaştırdığını söyledi.

### 5.4 Karşılaştırma ve yer değiştirme sayısı

Dış döngü $n-1$ kez döner, iç döngü $i+1$'den $n$'e kadar gittiği için ortalama yaklaşık $n/2$ kez döner. Toplamda yine yaklaşık $n^2/2$ kez `if` satırından geçilir: en küçüğü bulmak için de aynı sayıda karşılaştırma gerekir. Ama her iç döngü bittiğinde bir kez swap yapıldığından toplam yer değiştirme sayısı garantili olarak $n-1$'dir, yani $n$ mertebesindedir. Karşılaştırmadan kaçılamaz, ama yer değiştirmelerin azalması garanti edilir.

### 5.5 Adım adım örnek

Aynı `8 5 2 6 9 3 1 4 0 7` dizisi kullanıldı (ekrandan, 01:05:00 ve 01:10:00). Tabloda her satırda `i`, bulunan en küçüğün indisi (`min`) ve swap öncesi dizi yer alır:

| i | min | swap öncesi dizi | yer değiştirenler |
|---|-----|------------------|-------------------|
| 0 | 8 | `8 5 2 6 9 3 1 4 0 7` | A[0]=8 ile A[8]=0 |
| 1 | 6 | `0 5 2 6 9 3 1 4 8 7` | A[1]=5 ile A[6]=1 |
| 2 | 2 | `0 1 2 6 9 3 5 4 8 7` | 2 kendisiyle |
| 3 | 5 | `0 1 2 6 9 3 5 4 8 7` | A[3]=6 ile A[5]=3 |
| 4 | 7 | `0 1 2 3 9 6 5 4 8 7` | A[4]=9 ile A[7]=4 |
| 5 | 6 | `0 1 2 3 4 6 5 9 8 7` | A[5]=6 ile A[6]=5 |
| 6 | 6 | `0 1 2 3 4 5 6 9 8 7` | 6 kendisiyle |
| 7 | 9 | `0 1 2 3 4 5 6 9 8 7` | A[7]=9 ile A[9]=7 |
| 8 | 8 | `0 1 2 3 4 5 6 7 8 9` | 8 kendisiyle |

Son satır `0 1 2 3 4 5 6 7 8 9`.

İlk turun ayrıntısı derste şöyle anlatıldı: başlangıçta en küçük indis 0, değeri 8. 8 ile 5 karşılaştırılır, en küçük 5 olur; 5 ile 2, en küçük 2 (indis 2); 2 ile 6, 9, 3 karşılaştırılır, değişmez; 2 ile 1, en küçük 1 (indis 6); 1 ile 4 değişmez; 1 ile 0, en küçük 0 (indis 8); 0 ile 7 değişmez. Sonra 8. gözdeki 0 ile 0. gözdeki 8 yer değiştirir: 0 en başa geçer, 8 de kaybolmasın diye boşalan 8. göze yazılır.

İkinci turda kalan dizi 1. gözden başlar: başlangıçta en küçük 5; 2 ile en küçük 2 olur; 6, 9, 3 değiştirmez; 1 ile en küçük 1 olur (indis 6); 4, 8, 7 değiştirmez. 1. gözdeki 5 ile 6. gözdeki 1 yer değiştirir. Üçüncü turda en küçük zaten 2. gözdeki 2'dir; 2 kendisiyle yer değiştirir. Hoca bunun biraz anlamsız göründüğünü ama algoritmanın gereği olduğunu söyledi. Sonraki turlarda sırasıyla 3, 4, 5, 6, 7 ve 8 seçilir. Son tek eleman kendi içinde sıralı olduğu için işlem yapılmaz.

Bu dizide toplam 45 karşılaştırma ve 9 yer değiştirme yapılır (python ile doğrulandı).

**Soru:** Selection Sort yerinde mi çalışır? **Cevap:** Evet. Hep aynı dizi üzerinde çalışılır ve yalnız tek değeri tutmak için bir `tmp` gözü gerekir. Kitap benzetmesiyle: bir kitabı elinize alırsınız, öbürünü onun yerine koyarsınız, elinizdekini boşluğa yerleştirirsiniz.

### 5.6 Erken durma mümkün mü?

**Soru:** Bubble Sort'taki gibi bir erken durma stratejisi Selection Sort'ta da geliştirilebilir mi? **Cevap:** Hoca soruyu sınıfa yöneltti, cevap gelmeyince kendisi cevapladı: Geliştirilemez. Her turda kalanların en küçüğünü bulmak için kalan kısmın tamamına bakmak gerekir. Örnekte 7 uzun süre en sonda kaldı; 8 başta, 0 sondaydı ve yer değiştirdikten sonra 8 uzun süre aynı yerde durdu; 4 de uzun süre yerinde kaldı. Bir turda bir şeyin değişmemesi kalanların sıralı olduğunu garanti etmez. Bu yüzden Selection Sort'u `while` ile erken duracak biçimde kurgulamak doğru değildir.

### 5.7 En kötü durum ve Bubble Sort ile karşılaştırma

Ters sıralı `6 4 2 1` dizisi Selection Sort'a verildi (ekrandan, 01:10:00):

- Tur 1: en küçük önce 6, sonra 4, sonra 2, sonra 1 olur. 1 ile 6 yer değiştirir: `1 | 4 2 6`.
- Tur 2: kalan `4 2 6`'nın en küçüğü 2; 2 ile 4 yer değiştirir: `1 2 | 4 6`.
- Tur 3: 4 ile 6 karşılaştırılır, en küçük 4; 4 kendisiyle yer değiştirir: `1 2 4 | 6`.

Karşılaştırma sayısı yine 6, yani $n^2$ mertebesinde; ama yalnız 3 yer değiştirme ($n-1$) yapıldı. Aynı girdide Bubble Sort 6 yer değiştirme yapmıştı.

> **Hocanın vurgusu:** Selection Sort'un Bubble Sort'a tek üstünlüğü, toplam yer değiştirme sayısını en kötü durumda $n^2$ mertebesinden doğrusal mertebeye ($n$) indirmesidir. Başka ek bir şey getirmez, ama o da bir iyileştirmedir.

## 6. Insertion Sort (eklemeli sıralama)

### 6.1 Fikir: iskambil kağıtları

Insertion Sort, elinizdeki oyun kartlarını sıralama biçiminize benzer (ekrandan, 01:15:00). Yerde kapalı duran 5 kartlık bir deste olsun. En üstteki kartı çekip sol elinize koyarsınız; tek kart olduğu için zaten sıralıdır. İlk çektiğiniz kart 4 olsun.

- Sonra 5'i çekip yanına koyarsınız. 5, 4'ten büyük; yer değiştirme gerekmez: `4 5`.
- Sonra 2 gelir. 2'yi 5'in yanına koyup karşılaştırırsınız; 2 küçük, 5'in soluna geçer: `4 2 5`. Ama solundakiyle bir daha karşılaştırmak zorundasınız: 2 ile 4; 2 küçük, yer değiştirirler: `2 4 5`.
- Sonra 10 gelir. 5 ile 10 karşılaştırılır; yer değiştirme yok: `2 4 5 10`.
- Son kart 7'dir. 7, 10'dan küçük, sola geçer; 5 ile karşılaştırılır, 5 daha küçük olduğu için durulur: `2 4 5 7 10`. 7, araya "insert" edilmiştir.

Slayttaki özet (ekrandan, 01:15:00):

- Eklemeli Sıralama (Insertion Sort): İskambil kağıtlarını elimizde sıralar gibi bir algoritma.
- Sıradan bir yeni eleman al, önceki sıralı kısım ile karşılaştırarak olması gereken yere taşı.
- Kaç karşılaştırma? $\sim N^2/2$. Kaç yer değiştirme? $\sim N^2/2$.

### 6.2 Neden Selection Sort'tan daha iyi olabilir?

**Soru:** (Hoca öğrencinin ağzından sordu.) Selection Sort'ta $n^2/2$ karşılaştırma ve $n$ yer değiştirme vardı; burada yer değiştirmeler $n^2$ mertebesinde. O zaman Selection Sort daha iyi değil mi? **Cevap:** En kötü durumda öyle olabilir. Ama girdinin özellikleri hakkında bilginiz varsa Insertion Sort çok hızlandırır. Kart örneğinde 5 ve 10 geldiğinde tek karşılaştırmayla hiçbir şey yapmadan durduk; sıralı kısmın sonuna kadar gitmedik. Çoğu durumda hiç yer değiştirme yapmadan kurtulunabilir; ortalama durumda Selection Sort'tan daha iyi bir yer değiştirme performansı elde edilebilir.

Insertion Sort özellikle girdinin kendi içinde kısmen sıralı olduğu durumlarda çok iyi çalışır ve doğrusal zamana yakın bir performans gösterir. Hocanın örnekleri:

- Sıralı bir kart destesini yere düşürdünüz; kartlar karıştı ama blok blok sıralı parçalar duruyor. Toplayıp yeniden sıralarken Insertion Sort diğerlerinden çok daha iyi olur.
- Bölümde bir etkinlik için bütün sınıfların sıraya girmesi istensin. Birinci sınıflar birbirini tanıdığı için bir arada, ikinci sınıflar bir arada duracaktır. Aralarda karışmalar olsa da genel yapı bloklar halindedir. Böyle girdilerde Insertion Sort daha iyi performans verir.

### 6.3 Sözde kod ve akış diyagramı

Slayttaki sözde kod (ekrandan, 01:20:00):

```text
INSERTION_SORT(A, n)
1. for i <- 2 to n
2.   key <- A[i]
3.   // A[i]'yi sıralı A[1..i-1] dizisine ekle
4.   j <- i
5.   while j > 1 and A[j-1] > key
6.     A[j] <- A[j-1]
7.     j <- j - 1
8.   A[j] <- key
```

Hoca satırları şöyle açıkladı:

- Döngü 2'den başlar, çünkü ilk eleman (sol ele konan ilk kart) tek başına zaten sıralıdır.
- `key`, yeni çekilen karttır (anahtar anlamında; `tmp` gibi başka bir ad da verilebilir). Bu eleman, solda daha önce oluşmuş $A[1..i-1]$ sıralı dizisine eklenecektir.
- Ne kadar gidileceği önceden bilinmediği için en uygun döngü `while` döngüsüdür. `j`, `i`'den başlayıp aşağı doğru iner.
- Koşul: `j > 1` (dizinin dışına, negatif indise taşmamak için) **ve** bir önceki eleman `key`'den büyük. Bu doğru olduğu sürece yeni eleman sıralı kısımdaki elemanlardan küçüktür; elemanlar birer sağa kaydırılır.
- `while` bittiğinde doğru yer bulunmuştur; `key` o yere yazılır.

Akış diyagramı derste şöyle kuruldu (ekrandan, 01:20:00):

```text
Başla
  -> Oku: n, A[n]
  -> Dış döngü: i = 2'den n'e, birer artarak
       -> key <- A[i]
       -> j <- i
       -> Karar: j > 1 VE A[j-1] > key ?
            Evet: A[j] <- A[j-1]; j <- j-1; karara geri dön
            Hayır: A[j] <- key
  -> Diziyi yazdır
Dur
```

### 6.4 Karmaşıklık

Dışarıda yine $n-1$ adım vardır. İçeride, sıralı kısmın boyu büyüdükçe en fazla yaklaşık $n/2$ ortalama karşılaştırma ve kaydırma yapılır. Bu yüzden en kötü durumda yaklaşık $\frac{1}{2}n^2$ karşılaştırma ve $\frac{1}{2}n^2$ yer değiştirme gerekir. Karşılaştırma mertebesi değişmez, ama gerçekte daha az sayıda olabilir. Insertion Sort da yerinde sıralama yapar: geçici saklama için tek bir göz yeterlidir.

### 6.5 Adım adım örnek

Yine `8 5 2 6 9 3 1 4 0 7` dizisi kullanıldı (ekrandan, 01:25:00 ve 01:30:00). Slayttaki tabloda C'deki gibi 0 tabanlı indisler kullanıldı; `i` yeni elemanın indisi, `key` onun değeri, `j` ise kaydırma sırasında inen indistir.

- **i = 1, key = 5:** Sol taraf yalnız `8`. 8 > 5 olduğu için 8 sağa kayar, `j` -1'e iner ve 5 0. göze yazılır: `5 8 | 2 6 9 3 1 4 0 7`.
- **i = 2, key = 2:** 8 > 2, 8 sağa kayar; 5 > 2, 5 sağa kayar; `j` -1 olunca durulur, 2 başa yazılır: `2 5 8 | 6 9 3 1 4 0 7`.
- **i = 3, key = 6:** 8 > 6, 8 kayar; 5 > 6 değil, durulur. 6 araya "tık" diye girer: `2 5 6 8 | 9 3 1 4 0 7`.
- **i = 4, key = 9:** 8 > 9 değil; tek karşılaştırmayla yerini bulur. Hoca bunu "şansıma büyük bir kart çektim" diye anlattı: `2 5 6 8 9 | 3 1 4 0 7`.
- **i = 5, key = 3:** 9, 8, 6, 5 kayar; 2 > 3 değil, durulur: `2 3 5 6 8 9 | 1 4 0 7`.
- **i = 6, key = 1:** O ana kadarki en küçük sayı geldi; bütün elemanlar kayar ve 1 en başa gider: `1 2 3 5 6 8 9 | 4 0 7`. Hoca bunu "en kötü durumu gördünüz mü?" diye vurguladı.
- **i = 7, key = 4:** 9, 8, 6, 5 kayar; 3 > 4 değil, durulur. 3'ün solundakilerle hiç karşılaştırma yapılmaz: `1 2 3 4 5 6 8 9 | 0 7`.
- **i = 8, key = 0:** Gelebilecek en kötü değer; en başa kadar kayar: `0 1 2 3 4 5 6 8 9 | 7`.
- **i = 9, key = 7:** Son eleman da mutlaka karşılaştırılmalıdır; döngünün $n$'e kadar gitmesinin nedeni budur. 9 ve 8 kayar, 6 > 7 değil: `0 1 2 3 4 5 6 7 8 9`.

Bu dizide toplam 33 karşılaştırma ve 28 kaydırma yapılır (python ile sayıldı; derste sayı verilmedi). Aynı dizide Bubble Sort ve Selection Sort 45'er karşılaştırma yapmıştı.

### 6.6 En kötü ve en iyi durum

**En kötü durum:** `6 4 2 1` (ekrandan, 01:30:00).

- 6 tek başına sıralı.
- key 4: 6 ile karşılaştır, yer değiştir: `4 6 | 2 1`.
- key 2: 6 ile yer değiştir (`4 2 6 1`), 4 ile yer değiştir: `2 4 6 | 1`.
- key 1: 6 ile (`2 4 1 6`), 4 ile (`2 1 4 6`), 2 ile yer değiştir: `1 2 4 6`.

Toplam 1 + 2 + 3 = 6 karşılaştırma ve 6 yer değiştirme; yine $n^2$ mertebesi. (Hoca sayarken önce 7 dedi, hemen ardından 6 olarak düzeltti.)

**En iyi durum:** `1 2 4 6`. 2 ile 1, 4 ile 2, 6 ile 4 karşılaştırılır; hiçbirinde bir şey yapılmaz. Toplam 3 karşılaştırma ($n-1$) ve sıfır yer değiştirme.

> **Hocanın vurgusu:** Kendi içinde sıralı parçalar olduğunu bildiğiniz, kısmen sıralı girdileriniz varsa Insertion Sort kullanmak çok kârlı olacaktır; çok az yer değiştirme ve mümkün olan en az sayıda karşılaştırma yapar.

## 7. Kararlılık karşılaştırması

Ders sonunda üç algoritmanın kararlı (stable) olup olmadığı tekrar eden değerli bir girdiyle denendi. Girdi `4 2 2' 6`; ikinci 2 tahtada noktalı yazıldı (burada `2'` ile gösteriliyor) (ekrandan, 01:35:00 ve 01:40:00).

### 7.1 Bubble Sort

- 4 ile 2 karşılaştırılır, yer değiştirir: `2 4 2' 6`.
- 4 ile 2' karşılaştırılır, yer değiştirir: `2 2' 4 6`.
- 4 ile 6: değişme yok. 6 yerini buldu.
- 2 ile 2' karşılaştırılır. Hoca burada sınıfa "şimdi ne yapacağız?" diye sordu; cevap gelmeyince Bubble Sort slaytına dönüp koşula baktı: koşul "küçükse yer değiştir"dir. 2', 2'den küçük değil; yer değiştirme yok.
- 2' ile 4: değişme yok. Sonra 2 ile 2': yine yer değiştirme yok.

Çıktı `2 2' 4 6`. Sıra korundu; Bubble Sort kararlı çalıştı.

> **Hocanın vurgusu:** Bu sonuç, uygulamada koşulun "küçüktür" diye yazılmasından gelir. Koşul "küçük eşittir" yazılırsa eşit elemanlar da yer değiştirir ve algoritma kararlı olmaz.

(Altyazıda bu cümle "küçük eşitse yer değiştir derseniz, o zaman instable olmaz" diye geçiyor; bağlamdan hocanın "stable olmaz" demek istediği anlaşılıyor.)

### 7.2 Selection Sort

Selection Sort'ta en küçük önce kalanların ilki kabul edilir ve koşul "A[j], A[min]'den küçükse" biçimindedir (küçük eşitse değil).

- Tur 1: en küçük önce 4; 2 daha küçük, en küçük 2 olur. 2' bundan küçük mü? Hayır (küçük eşit koşulu olsaydı evet denip en küçük 2' olacaktı). 6 küçük değil. En küçük, ilk 2'dir; 4 ile yer değiştirir: `2 | 4 2' 6`.
- Tur 2: kalan `4 2' 6`'nın en küçüğü 2'; 4 ile yer değiştirir: `2 2' | 4 6`.
- Tur 3: en küçük 4; kendisiyle yer değiştirir. 6 tek kaldığı için sıralıdır.

Çıktı `2 2' 4 6`; bu örnekte sıra korundu. Hoca yine, koşul "küçük eşittir" olsaydı kararlı bir sıralama elde edilemeyeceğini söyledi.

> **Ders sonrası not:** Bu örnekte Selection Sort kararlı çıktı verdi, ama Selection Sort genel olarak kararlı değildir; çünkü swap işlemi birbirinden uzak iki elemanı yer değiştirir ve aradaki eşit bir elemanın önüne geçebilir. Örneğin `4 4' 2` girdisinde ilk turda en küçük olan 2, baştaki 4 ile yer değiştirir ve sonuç `2 4' 4` olur (python ile denendi). Hoca da sonucun farklı girdilerle denenmesini önerdi.

### 7.3 Insertion Sort

- 4 tek başına sıralı: `4 | 2 2' 6`.
- key 2: 4 > 2, 4 kayar: `2 4 | 2' 6`.
- key 2': Hoca burada Insertion Sort koduna döndü; koşul "A[j-1] > key", yani büyük olduğu sürece kaydır. 4 > 2', 4 kayar. 2 > 2' mü? Hayır; durulur: `2 2' 4 | 6`.
- key 6: 4 > 6 değil; yer değiştirme yok.

Çıktı `2 2' 4 6`; Insertion Sort da kararlı çalıştı. Burada da koşulun kesin "büyüktür" olarak yazılması belirleyicidir.

## 8. Daha hızlı yöntemler ve ödünleşimler

Hoca dersin özetinde üç algoritmanın da yerinde çalıştığını, derste denenen örnekte üçünün de kararlı davrandığını ve performanslarının birbirine yakın ($n^2$ mertebesi) olduğunu hatırlattı. Daha iyileri vardır, ama onlar için henüz öğrenilmemiş algoritma tasarım yöntemleri gerekir:

- **QuickSort** $n \log n$ mertebesinde, yani $n^2$'den daha iyi çalışır ve yerinde çalışır; ama kararlı değildir, girdideki eşit elemanların sırasını korumayı garanti edemez. Ayrıca en kötü durumda $n^2$'ye çıkabilir.
- **MergeSort** $n \log n$'i garanti eder; ama yerinde çalışmaz (out-of-place): $n$ elemanlı bir diziyi sıralamak için $n$ elemanlı başka bir yedek ya da çıktı dizisine ihtiyaç duyar. Bellek sorunu varsa kullanılamaz: hızlıdır ama yer kaplar.

> **Ders sonrası not:** Hoca MergeSort'ta kararlılık sorunu olduğunu da söyledi. Standart MergeSort, birleştirme adımında eşit elemanlardan soldakini önce alırsa kararlıdır; hoca büyük olasılıkla belirli bir uygulamayı kastetti. MergeSort'un asıl dezavantajı ek bellek gerektirmesidir.

Bu yüzden "daha hızlısı varken neden Bubble Sort ya da Selection Sort kullanayım?" sorusunun cevabı duruma bağlıdır: kararlılık gerekiyorsa ya da ekstra bellek yoksa daha yavaş ama uygun bir algoritmayı kullanmak zorunda kalabilirsiniz.

> **Hocanın vurgusu:** En iyi algoritma, duruma göre en uygun çözümü getiren, yani çalışılan problemin, ortamın ve platformun kısıtlarını karşılayan algoritmadır.

## 9. Akış diyagramı ve sözde kod yazımında sık yapılan hatalar

Hoca Bubble Sort ve Selection Sort'un akış diyagramlarını çizerken, yazılı çalışmalarda sık gördüğü hatalara değindi (ekrandan, 00:30:00):

- **Okunmayan değer kullanılamaz.** Girdi kutusuna yalnız `A[n]` yazıp `n`'i okumamak hatadır; `n` nerede gelmiştir? Önce `n`, sonra `A[n]` okunmalıdır.
- **Değişken tanımı kutusu çizilmez.** Başla'dan sonra bir işlem kutusu çizip içine `i, tmp, A` gibi kullanılacak değişkenleri yazmak bir anlam ifade etmez. Atama yapılmıyorsa böyle bir kutu gerekmez. `int i` gibi tip bildirimleri de yazılmaz. Gerçekten bir ilk değer gerekiyorsa (örneğin bir `while` döngüsü için `i = 0`) o atama gösterilir.
- **For döngüsü kutusunun gösterimi.** Kutuda üç alan vardır: ilk değer ataması (`i = 1` gibi), artım (birer artıyorsa `1`, birer azalıyorsa `-1`) ve son değer (`n`, `n-k` gibi). `i++`, `i < n` gibi C'ye özgü yazımlar kullanılmaz.
- **Dile özgü notasyon kullanılmaz.** `==` ile eşitlik, `++` ile artım gibi gösterimler akış diyagramında yanlıştır.
- **Anlamlı değişken adları** kullanmak çözümün okunmasını kolaylaştırır (Bölüm 5.3).

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00 - 00:45:00): `8 5 2 6 9 3 1 4 0 7` dizisini Bubble Sort ile sıralayın ve her turun sonundaki diziyi yazın.

> **Çözüm (derste verildi, python ile doğrulandı):**
> - i = 0: `5 2 6 8 3 1 4 0 7 9`
> - i = 1: `2 5 6 3 1 4 0 7 8 9`
> - i = 2: `2 5 3 1 4 0 6 7 8 9`
> - i = 3: `2 3 1 4 0 5 6 7 8 9`
> - i = 4: `2 1 3 0 4 5 6 7 8 9`
> - i = 5: `1 2 0 3 4 5 6 7 8 9`
> - i = 6: `1 0 2 3 4 5 6 7 8 9`
> - i = 7 ve i = 8: `0 1 2 3 4 5 6 7 8 9`
>
> Toplam 45 karşılaştırma, 28 yer değiştirme.

**Soru 2** (derste sözlü, 00:43:20): Bubble Sort için en kötü durumdaki girdi nasıldır? Bu durumda kaç karşılaştırma ve kaç yer değiştirme yapılır?

> **Çözüm (derste verildi):** Ters sıralı dizi. `6 4 2 1` için 6 karşılaştırma ve 6 yer değiştirme; genelde $\frac{n(n-1)}{2}$ karşılaştırma ve aynı sayıda yer değiştirme.

**Soru 3** (derste sözlü, 00:46:10): Bubble Sort için en iyi girdi nedir? Bu durumda kaç karşılaştırma yapılır?

> **Çözüm (derste verildi):** Zaten sıralı dizi. Bayraksız sürümde `1 2 4 6` için yine 6 karşılaştırma, 0 yer değiştirme.

**Soru 4** (derste sözlü, 00:49:01): Bubble Sort'ta iç döngü bir tur boyunca hiç yer değiştirme yapmazsa kalan elemanların sıralı olduğu söylenebilir mi?

> **Çözüm (derste verildi):** Evet. Bir bayrak değişkeniyle bu durum yakalanır ve `while` döngüsüyle algoritma erken durdurulur. En kötü durum yine $n^2$ mertebesindedir.

**Soru 5** (ekrandan, 01:05:00 - 01:10:00): `8 5 2 6 9 3 1 4 0 7` dizisini Selection Sort ile sıralayın; her turda bulunan en küçüğün indisini yazın.

> **Çözüm (derste verildi, python ile doğrulandı):** (i, min) çiftleri: (0, 8), (1, 6), (2, 2), (3, 5), (4, 7), (5, 6), (6, 6), (7, 9), (8, 8). Ara diziler Bölüm 5.5'teki tablodadır. Toplam 45 karşılaştırma, 9 yer değiştirme.

**Soru 6** (derste sözlü, 01:06:50): Selection Sort'ta Bubble Sort'taki gibi bir erken durma stratejisi geliştirilebilir mi?

> **Çözüm (derste verildi):** Hayır. Her turda kalanların en küçüğünü bulmak için kalan kısmın tamamı taranmalıdır; bir turda değişiklik olmaması kalanların sıralı olduğunu garanti etmez.

**Soru 7** (ekrandan, 01:10:00): Ters sıralı `6 4 2 1` dizisinde Selection Sort kaç karşılaştırma ve kaç yer değiştirme yapar? Bubble Sort ile karşılaştırın.

> **Çözüm (derste verildi):** 6 karşılaştırma ve 3 ($n-1$) yer değiştirme (`1 4 2 6` → `1 2 4 6` → 4 kendisiyle). Bubble Sort aynı girdide 6 yer değiştirme yapar.

**Soru 8** (ekrandan, 01:25:00 - 01:30:00): `8 5 2 6 9 3 1 4 0 7` dizisini Insertion Sort ile sıralayın; her yeni eleman eklendikten sonraki sıralı kısmı yazın.

> **Çözüm (derste verildi, python ile doğrulandı):**
> - key 5: `5 8`
> - key 2: `2 5 8`
> - key 6: `2 5 6 8`
> - key 9: `2 5 6 8 9`
> - key 3: `2 3 5 6 8 9`
> - key 1: `1 2 3 5 6 8 9`
> - key 4: `1 2 3 4 5 6 8 9`
> - key 0: `0 1 2 3 4 5 6 8 9`
> - key 7: `0 1 2 3 4 5 6 7 8 9`

**Soru 9** (ekrandan, 01:30:00): Insertion Sort'un en kötü ve en iyi durumlarını 4 elemanlı dizilerle gösterin.

> **Çözüm (derste verildi):** En kötü: `6 4 2 1`, 6 karşılaştırma ve 6 yer değiştirme. En iyi: `1 2 4 6`, 3 karşılaştırma ve 0 yer değiştirme.

**Soru 10** (ekrandan, 01:35:00 - 01:40:00): `4 2 2' 6` girdisini Bubble Sort, Selection Sort ve Insertion Sort ile sıralayın. Çıktıda iki 2'nin sırası korunuyor mu?

> **Çözüm (derste verildi):** Üçünde de çıktı `2 2' 4 6`; sıra korunur. Bunun nedeni koşulların kesin (`<` ya da `>`) yazılmasıdır; `<=` yazılırsa kararlılık bozulur. Selection Sort'un genel olarak kararlı olmadığına dair Bölüm 7.2'deki ders sonrası nota bakın.

**Soru 11** (derste sözlü, 01:49:39 - 01:52:08; ara sınav sorusunun hocanın anlattığı kadarıyla kurulmuş biçimi): Bir dizide ardışık `-1` değerlerinden oluşan en uzun bölgenin uzunluğunu bulan algoritmayı akış diyagramıyla verin ve analizini yapın. <!-- BELİRSİZ: Sorunun tam metni kayıtta yok; hoca yalnız sık yapılan hataları ve doğru yaklaşımı anlattı. Bellek/adres bağlamı da kesin değil. -->

> **Hocanın anlattığı doğru yaklaşım:** Dizi tek bir döngüyle gezilir. Eleman `-1` ise sayaç artırılır; değilse sayaç o ana kadarki en büyük değerle karşılaştırılır, büyükse en büyük güncellenir ve sayaç tekrar saymak için sıfırlanır. İç içe iki döngüyle ($n^2$) arama yapmak, bütün bölge uzunluklarını ayrı bir diziye yazıp sonra o dizide en büyüğü aramak ise hem zaman hem bellek açısından gereksizdir.

**Soru 12** (derste sözlü, 01:52:35 - 01:55:23; ara sınav sorusunun hocanın anlattığı kadarıyla kurulmuş biçimi): Bir metindeki küçük harflerin kullanım sıklığı dizisini bulup yazdırın (a şıkkı) ve bu sıklıkları dikey çubuklarla gösteren bir matris oluşturup yazdırın (b şıkkı). <!-- BELİRSİZ: Sorunun tam metni ve çıktı biçimi kayıtta yok; hoca yalnız sık yapılan hataları anlattı. -->

> **Hocanın anlattığı doğru yaklaşım:** Sıklık dizisinin indisi, karakterin ASCII değerinden `'a'` çıkarılarak (0-25 arası, sayısal) bulunur; doğrudan ASCII değeriyle (`'a'` = 97) indislemek dizinin 97 kaydırılmasına yol açar. Boşluk karakteri ayrıca kontrol edilmelidir. a şıkkında sıklık dizisi yazdırılmalıdır. b şıkkında önce en büyük sıklık (matrisin satır sayısı) bulunur; matris en büyük sıklık kadar satır ve 26 sütundan oluşur. Çubuklar aşağıdan yukarı doğru oluşturulmalıdır; yukarıdan aşağı çalışılıyorsa satır kontrolü buna göre yapılmalıdır, aksi halde çubuklar ters (sarkıt gibi) çıkar.

## Dersin Toparlaması

Bu derste sıralama problemi resmi olarak tanımlandı: girdinin, her elemanın kendisinden sonrakinden küçük ya da ona eşit olduğu bir permütasyonunu üretmek. Algoritmalar üç ölçütle değerlendirildi: karşılaştırma ve yer değiştirme sayısıyla ölçülen performans, yerinde (in-place) ya da harici bellekte (out-of-place) çalışma ve eşit elemanların sırasını koruma (kararlılık). Ardından üç temel yöntem aynı `8 5 2 6 9 3 1 4 0 7` dizisi üzerinde adım adım izlendi. Bubble Sort komşuları karşılaştırıp büyüğü sona taşır; her durumda $n^2$ mertebesinde karşılaştırma yapar ve bayrakla erken durdurulabilir. Selection Sort kalanların en küçüğünü seçip öne koyar; karşılaştırma sayısı aynı kalır ama yer değiştirme sayısı $n-1$'e iner. Insertion Sort yeni elemanı sıralı kısma ekler; en kötü durumda $n^2$ mertebesinde çalışsa da kısmen sıralı girdilerde doğrusal zamana yaklaşır.

Üç algoritma da yerinde çalışır ve koşullar kesin karşılaştırmayla yazıldığında derste denenen örnekte kararlı davrandı. Daha hızlı olan QuickSort ve MergeSort, ileride farklı algoritma tasarım yöntemleri öğrenildiğinde ele alınacak. Hoca, en iyi algoritmanın problemin kısıtlarını (hız, bellek, kararlılık) karşılayan algoritma olduğunu vurguladı. Bir sonraki ders için işletim sistemleri ve bilgisayar ağlarının temel kavramlarına giriş yapılacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
