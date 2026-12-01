# Ders 5 Genişletilmiş Notu: Algoritma Analizi, Asimptotik Gösterim ve Bağlı Listelere Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Algoritma Analizi: Zaman ve Yer Karmaşıklığı
- 2. Temel İşlemler ve Bunları Saymak
- 3. Karmaşıklığı Belirleyen Etkenler
- 4. En İyi, Ortalama ve En Kötü Durum
- 5. Asimptotik Gösterim
- 6. Fonksiyonların Büyüme Dereceleri
- 7. Örnek Sözde Kod: En Büyük Elemanı Bulma
- 8. Teorik Analiz ve Deneysel Değerlendirme
- 9. Bağlı Listeler: Neden Gerekli?
- 10. Bağlı Listenin Yapısı, Türleri ve Dezavantajları
- 11. Dizi ve Bağlı Liste Karşılaştırması
- 12. Bağlı Listenin Kullanım Alanları
- 13. C ile Bağlı Liste Gerçeklemesi
- 14. Sıralı Bağlı Listeye Ekleme
- 15. Örnek Sorular

## 1. Algoritma Analizi: Zaman ve Yer Karmaşıklığı

Ders bir not uygulamasında elle yazılan sayfalar üzerinden işlendi; ilk sayfanın başlığı "Algorithm Analysis" idi (ekrandan, 00:10:00). Hoca bu hafta asimptotik gösterimi, en iyi, ortalama ve en kötü durumu göstereceğini, ama bunların asıl ayrıntılı işlendiği yerin sonraki yılın algoritma analizi dersi olduğunu, burada yalnız bilinmesi gereken kadarının anlatılacağını söyledi.

Algoritma analizi deyince akla iki karmaşıklığın hesaplanması gelmelidir: zaman karmaşıklığı (time complexity), yani işlem karmaşıklığı ve yer karmaşıklığı (space complexity). Bu derste ve sonraki yıl ağırlık zaman karmaşıklığında olacaktır. Bunun nedeni, iki algoritmayı karşılaştırırken ilk önceliğin hangisinin daha hızlı çalıştığını ortaya koymak olmasıdır. Bazı algoritmalar belleği çok daha fazla kullanır; çalışılan ortamda bellek kullanımı önem kazanıyorsa, yani bir bellek kısıtı varsa, yer karmaşıklığına da dikkat ederek tasarım yapmak gerekir.

Bir problem için doğal olarak birden fazla algoritmik çözüm vardır. Bunun en güzel örnekleri daha önce görülen sıralama (sort) ve arama (search) algoritmalarıdır. Yapılması gereken, bu algoritmalardan hangisinin daha hızlı çalıştığını, hangisinin daha az adımda sonuca ulaştığını ortaya koymaktır. Bunun için üç durum kullanılır: en iyi durum (best case), ortalama durum (average case) ve en kötü durum (worst case).

## 2. Temel İşlemler ve Bunları Saymak

Hoca bu durumları konuşmadan önce işlem karmaşıklığını doğrudan etkileyen parametrelerin ne olduğunu sordu. Öğrencilerden "döngüler" ve "işlemler, atamalar, karşılaştırmalar" cevapları geldi. İşlem karmaşıklığını bu temel işlemlerin hepsi etkiler. Bunlara temel işlemler (primitive operations, diğer adıyla basic operations) denir (ekrandan, 00:10:00):

- Atama işlemi (assignment operation)
- Aritmetik işlemler (arithmetic operations)
- Karşılaştırma işlemleri (comparison operations); döngülerde de aslında bir karşılaştırma vardır, bu yüzden döngüler bu başlığın yanına yazıldı.

Yapılması gereken bu işlemleri saymaktır (counting primitive operations). Bunları sayabilmek için genelde sözde kod (pseudo code) ya da bir programlama dilinde yazılmış kod kullanılır; ama akış diyagramı (flowchart) da bunu belirlemek için yeterlidir (ekrandan, 00:20:00).

## 3. Karmaşıklığı Belirleyen Etkenler

### 3.1 Girdi sayısı

Hoca bir algoritmanın karmaşıklığının teorik olarak hangi parametre üzerinden ifade edileceğini sordu. Bir öğrencinin "işlem sayısı" cevabı tam doğru bulunmadı; doğru cevap girdi sayısıydı (number of inputs). Karmaşıklık girdi sayısı üzerinden, genelleştirilmiş biçimde $n$ ile ifade edilir: $O(n)$, $O(\log n)$, $O(2^n)$ gibi. Girdi sayısı artınca daha fazla, azalınca daha az iş yapılır; zaman karmaşıklığı bu ilişki üzerinden yazılır (ekrandan, 00:20:00: "Number of Inputs (N) ↔ Time complexity").

### 3.2 Girdinin türü

Girdi sayısı dışında karmaşıklığı etkileyen bir şey daha vardır: girdinin türü (type of input), yani verilen verinin nasıl bir veri olduğu.

**Soru:** Bir öğrenci büyük verileri işlemenin daha uzun sürdüğünü, örneğin `double` ile işlem yapmanın `int`'e göre daha uzun sürdüğünü söyledi. **Cevap:** Kesirli sayılarla (floating point) işlem yapmak her zaman daha uzun sürer, bu doğru bir bilgidir; ama algoritmadan bağımsızdır, tamamen çalışılan ortamla ya da veri türüyle ilgilidir.

**Soru:** Başka bir öğrenci binary search'e sıralı veri verilmesinin karmaşıklığı etkilediğini söyledi. **Cevap:** Hoca bunu "çok doğru" diye karşıladı. Veri binary search'e sıralı verilirse algoritmanın en kötü durum karmaşıklığı $O(\log_2 n)$'dir. Sırasız verilirse önce sıralamak gerekir; bu da en iyi ihtimalle $n\log n$'lik bir iştir. $n\log n$ artı $\log_2 n$ toplamı da $n\log n$ mertebesinde bir karmaşıklık verir. Demek ki yalnız girdinin sayısı değil, girdinin ne şekilde verildiği ve içeriği de zaman karmaşıklığını etkileyebilir.

## 4. En İyi, Ortalama ve En Kötü Durum

### 4.1 Linear search örneği

Öğrencilerden gelen ilk örnekler (bogosort'un tek seferde doğru sıralamayı bulması, quicksort ya da insertion sort'ta dizinin sıralı olması) hoca tarafından tartışılabilir ya da fazla karmaşık bulundu ve en basit örnekten, linear search algoritmasından başlandı. Tahtaya iki girdi yazıldı (ekrandan, 00:20:00):

- Input 1: `1 3 5 2 4`
- Input 2: `1 2 3 4 5`

Input 1 için en iyi durum, aranan elemanın 1 olmasıdır: ilk elemana bakıldığında aranan bulunur ve arama tek adımda sonlanır. Yani sırasız bir dizide linear search'ün en iyi durum karmaşıklığı $O(1)$'dir. Input 2 için de en iyi durum $O(1)$'dir; yine 1 aranıyorsa ilk adımda bulunur.

En kötü durum, aranan sayının dizide olmamasıdır. Bu durumda bütün diziye bakmak, yani $n$ kez kontrol yapmak gerekir. Her iki girdi için de en kötü durum $O(N)$'dir.

### 4.2 Hangi durum daha önemli?

En iyi durum pek işe yaramaz, çünkü sıklıkla karşılaşılan bir durum değildir. En kötü durum ise algoritmanın en kötü durumda kaç adımda sonlanacağını söyler. Ortalama durum, bu tarz bir veri kümesinde farklı aramalar yapıldığında ortalama kaç adımda sonuca ulaşılacağını söyler; ortaya koyması daha zordur ve sonraki yıl daha yakından incelenecektir.

Durumlar değerlendirilirken algoritmalar en kötü durum üzerinden karşılaştırılır: iki algoritmanın en kötü durum senaryosu bilindiğinde hangisinin üstün olduğu ortaya konmuş olur. Öte yandan en kötü durumlar eşitse en iyi durumlara bakmak anlamlı hale gelir. Bunun en güzel örneği bubble sort ve selection sort'tur: ikisinin de en kötü durumu aynıdır, ama bubble sort'ta küçük bir değişiklik yapıldığında en iyi durumdaki karmaşıklık $O(n^2)$'den $O(n)$'e iner. Bu önemli bir avantaj olduğu için en kötü durumdan sonra en iyi durumu da dikkate almak gerekir.

> **Hocanın vurgusu:** Algoritmalar en kötü durum üzerinden karşılaştırılır; en kötü durumlar eşitse en iyi durumlara bakılır.

### 4.3 Bir dizide en büyük ve en küçük elemanı bulma

Hoca en iyi durumu $O(n)$ olan başka bir basit algoritma sordu. Bir öğrenci, bir dizideki en büyük ya da en küçük elemanı bulmak için bütün elemanları gezmek gerektiğini söyledi. Tahtaya "Max-Min Element in an Array" başlığıyla iki dizi yazıldı (ekrandan, 00:25:00): sırasız `4 3 5 2 1` ve sıralı `1 2 3 4 5`.

Sırasız dizi için önce "en iyi durum $O(N)$, en kötü durum $O(N^2)$" cevabı geldi ve tahtaya böyle yazıldı. Hoca bunun doğruluğunu sınıfa sordu. Bir öğrenci önce ilk elemanın en küçük olduğu durumu en iyi durum saydı; hoca diziyi değiştirerek en küçük elemanın sona da gidebileceğini gösterdi. Sırasız bir dizide en küçük ve en büyük elemanın nerede olduğu bilinmediği için bütün diziyi taramak zorunludur. Bu yüzden en iyi durumda da en kötü durumda da sona kadar bakılır; iki durum da $O(n)$'dir. Düzeltilmesi gereken yer $O(n^2)$ yazılan en kötü durumdu; doğrusu $O(n)$'dir.

Sıralı dizide ise ilk eleman en küçük, son eleman en büyüktür. Bir öğrencinin önerdiği gibi yalnız ilk ve son elemana bakılır. Hoca bunun "$O(2)$ mi?" diye yazılmayacağını, girdi sayısına bağlı bir karmaşıklık yoksa ve iş birkaç adımda bitiyorsa $O(1)$ denildiğini açıkladı. En iyi ve en kötü durum ikisi de $O(1)$'dir.

**Soru:** Sıralı dizide en kötü durumun da 1 olması neden? **Cevap:** Sıralı bir dizide birinci elemanın en küçük, sonuncunun en büyük olduğu bilinir. En küçük ve en büyük eleman istendiğinde ortadaki elemanlara bakmaya gerek yoktur; doğrudan `A[1]` ve `A[n]` alınır. En kötü durumda da en iyi durumda da bu iki eleman baştadır ve sondadır; döngüyle kontrol etmeden yapılan bu iş $O(1)$'dir.

> **Hocanın vurgusu:** En iyi ve en kötü durum her zaman "$O(1)$ ve $O(n)$" çıkmaz. Sırasız dizide en büyük/en küçük eleman aramasında ikisi de $O(n)$, sıralı dizide ikisi de $O(1)$'dir.

## 5. Asimptotik Gösterim

### 5.1 Döngüler ve sabitlerin atılması

Hoca daha önce anlattığı bir kuralı tekrarladı ve akış diyagramı parçalarıyla gösterdi (ekrandan, 00:40:00). $I \leftarrow 1$'den $N$'e birer artan bir döngünün içinde $J \leftarrow 1$'den $N$'e birer artan ikinci bir döngü varsa karmaşıklık $O(N^2)$'dir. Öte yandan $I$, $J$ ve $K$ döngüleri iç içe değil de arka arkaya geliyorsa toplam iş $3N$'dir ve karmaşıklık $O(3N) \to O(N)$ diye yazılır.

Kural şudur: bir işin karmaşıklığı polinom cinsinden ifade ediliyorsa sabit sayılar ve düşük dereceli terimler atılır. Sonsuza gidildiğinde düşük dereceli terimlerin karmaşıklık açısından anlamı kalmaz. Tahtadaki örnekler (ekrandan, 00:40:00):

$$O(N^2 + 5N + 3) \to O(N^2)$$

$$O(3N^3 + 4N^2 + N + 2) \to O(N^3)$$

<!-- BELİRSİZ: İlk örnekteki orta terim altyazıda "5n", tahtada üstü çizili olduğundan "5N" ya da "8N" gibi okunuyor; sonuç ikisinde de aynı. -->

### 5.2 Big O, Big Theta ve Big Omega

Asimptotik gösterim (asymptotic notation) için üç temel gösterim vardır (ekrandan, 00:40:00):

- Big O ($O$): üst sınır (upper bound)
- Big Theta ($\Theta$): sıkı sınır (tight bound); üst ve alt sınır aynı noktadaysa
- Big Omega ($\Omega$): alt sınır (lower bound)

Hoca bunu bir grafikle anlattı: yatay eksende $N$, dikey eksende fonksiyon değeri vardır; $f_1(N)$, $f_2(N)$ ve $f_3(N)$ çizilmiştir. Belli bir $c$ noktasından itibaren $f_1(N)$, $f_2(N)$'den her zaman büyük kalır; bu durumda $f_1$, $f_2$'nin üst sınırıdır. $c$'den sonra $f_2$'nin hep altında kalan $f_3(N)$ ise $f_2$'nin alt sınırıdır. Bunun daha fazla ayrıntısı sonraki yıl görülecektir; bu dönem için en kötü ve en iyi durumda algoritmanın üst sınırını Big O ile ifade edebilmek yeterlidir.

> **Ek bilgi (derste anlatılmadı):** Biçimsel tanıma göre $f(n) = O(g(n))$, ancak ve ancak bütün $n \ge n_0$ için $f(n) \le c \cdot g(n)$ olacak biçimde pozitif $c$ ve $n_0$ sabitleri varsa sağlanır. $\Omega$ için eşitsizlik ters yöndedir; $\Theta$ ise ikisinin birlikte sağlanmasıdır. Grafikteki $c$ noktası bu tanımdaki $n_0$'a karşılık gelir.

## 6. Fonksiyonların Büyüme Dereceleri

Hoca $O(1)$ ve $O(n)$ dışında hangi karmaşıklıkların olduğunu sordu ve tahtaya fonksiyonların büyüme derecelerini (functions growth rate) küçükten büyüğe yazdı (ekrandan, 00:40:00):

$$1 \quad \log N \quad N \quad N\log N \quad N^2 \quad N^3 \quad 2^n \quad n!$$

**Soru:** $n!$ mi daha büyüktür, $2^n$ mi? **Cevap:** Bir öğrenci $n!$ dedi; hoca doğruladı: $n!$ daha hızlı büyüyen bir fonksiyondur.

Bu karmaşıklıkta algoritma olup olmadığı sorulduğunda bir öğrenci RSA şifrelemesinde kullanılan asal çarpanlara ayırmayı örnek verdi. Hoca daha basit bir örnek üzerinden gitmeyi tercih etti: $n$ elemanlı bir kümede $2^n$, alt küme sayısını verir. Böyle bir problem şudur: elinizde $n$ tane sayı var ve bunlardan hangilerinin toplamının $x$ ettiğini bulmaya çalışıyorsunuz. Tahtaya `1, 3, 2, 8, 6, 4` sayıları ve hedef olarak 12 yazıldı (ekrandan, 00:45:00). Toplamı 12 eden sayılar iki tane de olabilir, üç ya da dört tane de.

Bir öğrenci kaba kuvvet (brute force) yaklaşımıyla bütün kombinasyonların denenmesi gerektiğini ve kombinasyon sayısının $2^n$ olduğunu söyledi; hoca doğruladı. Bu basit görünen problemde hiç düşünülmeden kurulan bir algoritma $2^n$ alt kümeyi dener: $n=5$ iken 32, $n=10$ iken 1024, $n=20$ iken yaklaşık bir milyon. Sadece 20 sayıyla olay milyon mertebesine gelir.

Buradan iki sonuç çıkar. Birincisi, bir problemin çözümü için kurulan yaklaşımın karmaşıklığını ifade etmek önemlidir. İkincisi, ilk akla gelen çözümün karmaşıklığı çok yüksekse daha uygun bir versiyonu olup olmadığına, problemin farklı bir yaklaşımla çözülüp çözülemeyeceğine bakmak gerekir. En makbulü $O(1)$'dir; en istenmeyenleri $O(2^n)$ ve $O(n!)$'dir (ekrandan, 00:45:00). Algoritmaların karmaşıklığı genelde $\log n$ ile $n^3$ ya da $n^4$ arasında gezer ve amaç $\log n$'e yaklaşmaktır. Örneğin $n^2$'lik sıralama algoritmalarından $n\log n$'e kadar inilebilir; karşılaştırma yapmayan counting sort ise $O(n)$ ile çalışır. İki algoritmadan biri $n^2$, diğeri $n^3$ ise genelde $n^2$ olan tercih edilir; ama özel durumlar da vardır.

### 6.1 Üstel tabanlar

**Soru:** $2^n$ yerine $5^n$, $6^n$ gibi herhangi bir sayının $n$'inci kuvveti de aynı kategoriye mi girer? **Cevap:** Evet. Logaritmada da genelde 2 tabanı kullanılır ama 3 tabanı da olabilir; aynı şekilde $2^n$ yerine $3^n$ ya da $4^n$ olabilir. Yaygın olarak 2 kullanıldığı için böyle ifade edilir. Hoca bunu $2^n$ ile $2^{2n}$ arasında fark olup olmadığını sorarak açtı; öğrenci üsteki katsayının atılacağını, bu yüzden fark olmadığını düşündü. Hoca bu detayın bu dönemin konusu olmadığını, teoride ikisinin de üstel büyüdüğü için eşit büyüme derecesinde sayıldığını, ama pratikte $4^n$'lik algoritmanın çalışma süresinin belli oranda daha uzun olacağını, böyle bir durumda tercihin $2^n$'den yana olacağını söyledi.

> **Ders sonrası not:** Hoca teoride $2^n$ ile $4^n$'in "genelde eşit büyüme derecesine sahip" sayıldığını söyledi. Asimptotik gösterimde bu doğru değildir: $4^n = (2^n)^2$ olduğundan $4^n / 2^n = 2^n \to \infty$ olur ve $4^n \ne O(2^n)$'dir. Üsteki katsayı ($2^{2n}$'deki 2) sabit çarpan gibi atılamaz. İkisi yalnız "üstel karmaşıklık" sınıfında aynı gruptadır.

### 6.2 Alt küme toplamı daha iyi çözülebilir mi?

**Soru:** Bir öğrenci, toplamı belli bir sayı eden kombinasyonları bulma probleminin $2^n$'den daha iyi, matematiksel bir yolla çözülüp çözülemeyeceğini sordu. **Cevap:** Matematiksel değil ama algoritmik bir yaklaşım vardır. Sayılar sıralanır; her turda bir sayının toplama katılıp katılmayacağı seçenek olarak seçilir ve böylece bir ağaç oluşur. Bu ağaca durum uzayı ağacı (state space tree) denir. Ağacın belli bir koluna gelindikten sonra o koldan sonrasının kontrol edilmemesine karar verilir: sayılar küçükten büyüğe sıralı olduğu için toplam aranan sayıyı aştığında geri kalanların bu sayıyı oluşturma ihtimali ortadan kalkar. Olası durumlar oluşturulup olası olmayanlar değerlendirme dışı bırakılarak $2^n$ miktarı oldukça azaltılabilir. Bunun ayrıntısı sonraki yılın algoritma analizi dersinde görülecektir.

## 7. Örnek Sözde Kod: En Büyük Elemanı Bulma

İkinci bölümde hoca, en büyük elemanı bulan bir sözde kod yazdı ve temel işlemleri satır satır saydırdı (ekrandan, 01:05:00):

```text
currentMax ← A[0]                       2
for i ← 1 to n-1 do                     2 + n
    if A[i] > currentMax then           2(n-1)
        currentMax ← A[i]               2(n-1)
    # increment counter i               2(n-1)
return currentMax                       1
                                Total   7n - 1
```

İşlemler şöyle sayıldı:

- İlk satırda iki işlem vardır: `A[0]`'a, yani dizinin sıfırıncı gözündeki elemana erişim ve atama. Hoca bellekteki bir elemana erişmenin de bir işlem olduğunu burada ekledi.
- Döngü satırı için $2+n$ işlem yazıldı.
- Karşılaştırma ve atama satırları her biri $2(n-1)$ işlemdir.
- Sayaç $i$'nin her turda artırılması ayrı bir satır olarak yazıldı ve $2(n-1)$ işlem sayıldı. Aslında bu, `for` döngüsünün bir parçasıdır; ama döngünün sonundaki artırma noktasında ayrıca gösterildi.
- Dönüş 1 işlemdir.

Toplam (ara adım eklendi):

$$2 + (2 + n) + 3 \cdot 2(n-1) + 1 = 7n - 1$$

Bu algoritmanın karmaşıklığı $O(7n-1)$ olarak değil, katsayılar ve düşük dereceli terimler atılarak $O(n)$ olarak ifade edilir.

**Soru:** Döngü satırında $2+n$ yerine $n-2$ denmesi gerekmez miydi? 1'den $n-1$'e kadar gidince $n-2$ tur atılmış olmuyor mu? **Cevap:** 1'den başlayıp $n-1$'e kadar gidilir ve $n-1$ de dahildir, yani $n-1$ tur vardır. Ayrıca çıkış için bir kontrol daha yapılır: sayaç $n$ olduğunda $n-1$'den büyük olduğu görülüp döngüden çıkılır. Bu yüzden toplam $n$ kontrol yapılır. Baştaki 2 ise iki atamadan gelir: $i$'nin 1 olarak atanması ve son noktanın $n-1$ olarak belirlenmesi.

> **Hocanın vurgusu:** Bu detay çok önemli değildir. Önemli olan temel işlemlerin ne olduğunu bilmek ve hesabı kabaca yapabilmektir. $7n-2$ ya da tam $7n$ yazılması kritik değildir. Bazı gösterimlerde dizi erişimi ayrı bir işlem sayılmaz ve `currentMax ← A[0]` ataması 1 işlem alınır.

### 7.1 Sözde kod yazım kuralları

Sözde kodda eşittir yerine ok işareti (`←`) kullanılır; `for` ifadesinde atama yine okla yapılır, nereye kadar gidileceği ve ne yapılacağı `to` ve `do` ile gösterilir. Aynı şey `while` için de geçerlidir. `if` kontrolü aynıdır, yalnız `then` kullanılır. Dönüş için `return`, dizilere erişim için köşeli parantez kullanılır. Farklı sözde kod sözdizimleri vardır.

> **Hocanın vurgusu:** Sözde kodları inceleyin ve nasıl yazıldıkları konusunda fikir sahibi olun; öğrenim hayatınızda ve daha sonra iş hayatınızda algoritmaların daha çok bu sözdizimleriyle ifade edildiğini göreceksiniz.

## 8. Teorik Analiz ve Deneysel Değerlendirme

Hoca zaman karmaşıklığını belirlemenin iki yolunu yazdı (ekrandan, 01:15:00):

- Teorik analiz (theoretical analysis): şu ana kadar yapılan büyüme derecesi hesabı.
- Deneysel değerlendirme (experimental evaluation): donanım ve yazılım özellikleri sabit tutulur, iki algoritma aynı donanım ve yazılımda çalıştırılır ve çalışma süreleri ölçülür.

Deneysel değerlendirmede genelde algoritmanın başında ve sonunda zamanı alan ve aradaki farkı hesaplayan metotlar çağrılır, aynı sayıda girdi verilir ve sonuçlar bir grafikle gösterilir. Tahtadaki grafikte yatay eksende girdi boyutu (input size), dikey eksende süre (ms) vardı; eksende 1000, 2000, 3000, 4000 değerleri ve hızla yükselen bir eğri üzerinde ölçüm noktaları çizildi. Hoca bu grafiğin hangi karmaşıklığı çağrıştırdığını sordu; bir öğrenci $N^2$ dedi ve tahtaya $O(N^2)$ yazıldı. Ölçümler eğrinin biraz altında ya da üstünde kalabilir; bu ölçümle ilgilidir.

**Soru:** Bu ölçümlerin o andaki şartlara göre tesadüfen değil, gerçekten olması gereken değere en yakın çıkması için ne yapılmalı? **Cevap:** Bir öğrenci hiçbir test yapılmazken kullanılan kaynak durumunun bir taban çizgisi (baseline) olarak belirlenmesini önerdi; hoca bunun da iyileştirebileceğini ama aklındakinin bu olmadığını söyledi. Aklındaki, testleri tekrarlamaktı: üretilen rastgele veri grubu için, örneğin 100 girdi için en az 10 ya da 100 tekrar yapmak ve sürelerin ortalamasıyla grafiği oluşturmak. Bir seferinde 3 saniye, diğerinde 4, diğerinde 3,5, diğerinde 3,6 saniye çıkabilir; tekrar sayısı arttıkça olması gereken süreye en yakın değer elde edilir.

> **Hocanın vurgusu:** Deneysel bir ölçüm yapacaksanız tekrar sayısını her zaman yüksek tutun.

Deneysel yöntemin dezavantajı, algoritmanın kodlanması ve bir deney düzeneği (setup) kurulması gerekmesidir. Teorik analizde algoritmayı sözde kod ya da akış diyagramı olarak ifade etmek yeterlidir, kodunu yazmaya gerek yoktur.

## 9. Bağlı Listeler: Neden Gerekli?

Yeni konu bağlı listeler (linked lists) idi. Bağlı liste, belli bir ihtiyacı karşılamak için ortaya atılmış soyut bir veri tipidir (abstract data type). Normalde `1 5 3 2 4` gibi bir dizi (array) kullanıldığında elemanlar bellekte kesintisiz yerleşir (contiguous memory usage). Tahtadaki örnekte (ekrandan, 01:25:00) tamsayıların 4'er bayt yer kapladığı varsayılarak `A[0]..A[4]` elemanları sırasıyla `0x1000`, `0x1004`, `0x1008`, `0x100C`, `0x1010` adreslerine yerleşir. Bağlı listede ise elemanlar arka arkaya değil, bellekteki en uygun boşluk noktasına yerleşecek şekilde konumlanır.

Hoca dizilerle çözülemeyen ve bağlı listeye ihtiyaç doğuran şeyin ne olduğunu sordu. Öğrencilerden gelen cevaplar ve hocanın eklemeleri:

- **Ekleme ve silme:** Dizide bir elemanı çıkarınca diğerlerini kaydırmak ya da çıkarılan elemanın yerini $-1$ gibi bir işaretle kullanılmaz yapmak gerekir. Sırayı bozmadan araya eleman eklemek de kaydırma ister; dizinin başına bir eleman eklemek bütün diziyi kaydırmak demektir ve bu oldukça maliyetlidir. Bağlı listede ekleme ve silme çok daha kolaydır.
- **Ne kadar yer gerektiğini bilmemek:** Dizi belli bir boyutta açılır. C'de boyut kullanıcıdan alınıp dinamik bellek ayırmayla da açılabilir; ama bağlı listede her eleman eklendikçe yer ayırmak mümkündür. Dizide yer bittiğinde genelde dizi iki katı boyuta büyütülür; bu da ihtiyaç duyulmayan yerin de ayrılması anlamına gelir.
- **Parçalı bellek kullanımı:** Hocanın aradığı ve en belirgin bulduğu özellik buydu. Bir öğrenci, belleğin kısıtlı olduğu durumlarda dizinin arka arkaya yer istediğini, bağlı listede böyle bir zorunluluk olmadığını, boşlukların ayrı ayrı da olsa yeterli olduğunu söyledi.

Hoca bunu bir çizimle gösterdi (ekrandan, 01:25:00): uzun bir bellekte dolu bölgelerin arasında üç küçük boşluk vardır. Yerleştirilmek istenen dizi bu boşlukların hiçbirine tek parça olarak sığmaz. Dizi üç parçaya bölünürse (split) her parça bir boşluğa yerleştirilebilir. Bağlı listede elemanlar böyle gruplar halinde değil, tek tek yerleştirilir; ama arka arkaya boş yer varsa elemanlar arka arkaya da yerleşebilir. Örneğin birinci bölgede 1, 5, 3, ikinci bölgede 2, üçüncü bölgede 4 yer alabilir; bunun nasıl olacağı önceden bilinmez.

> **Hocanın vurgusu:** Bellek kısıtlıysa ve ayrılmak istenen eleman sayısı arka arkaya olan boşluklardan büyükse dizi ile çalışılamaz; bağlı liste belleği daha iyi kullanmayı sağlar. Bu, bağlı listenin en önemli artılarından biridir.

## 10. Bağlı Listenin Yapısı, Türleri ve Dezavantajları

### 10.1 Düğüm, head ve NULL

Bağlı listede her düğümde iki bilgi tutulur (ekrandan, 01:25:00): elemanın kendisi (element) ve bir sonraki elemanın bellekteki adresi (address of next element). Bunun dezavantajı sorulduğunda bir öğrenci "iki katı" dedi: adres de saklandığı için daha fazla bilgi, yani daha fazla yer gerekir. Yeri daha iyi kullanalım derken adres saklama zorunluluğu bir dezavantaj yaratır.

Dizide elimizde boyut vardır; bağlı listenin bittiği ise son düğümün `next` alanının `NULL` olup olmadığına bakılarak anlaşılır (null pointer). Hoca, öğrencilerin "null pointer nerede işimize yarayacak" sorusuna bunun bir örnek olduğunu söyledi: son elemanın gösterdiği adres `NULL` ise listenin sonuna gelinmiştir. Ayrıca listenin başlangıç noktasının, yani `head` bilgisinin saklanması gerekir; liste üzerinde ilerlemeye bu noktadan başlanır (ekrandan, 01:30:00).

### 10.2 Doğrudan erişim yok

Bağlı listede ekleme ve silmenin karmaşıklığı düşüktür; ama bir güncelleme (update) ya da arama (search) işlemi diziye göre daha maliyetlidir. Bir öğrencinin dediği gibi dizideki indeks bilgisi bağlı listede yoktur. Bir elemana ulaşmak için diğer elemanların üzerinden geçmek gerekir: sondan üçüncü elemana ulaşmak için baştan başlanır, önce 1, sonra 5, sonra 3, sonra 2 ziyaret edilir. Dizide indis sayesinde istenen elemana doğrudan erişilir (örneğin dördüncü eleman için doğrudan `A[4]`), bağlı listede doğrudan erişim (direct access) yapılamaz.

**Soru:** Binary search dizide $O(\log_2 n)$ ile çalışıyor. Bağlı listede avantajlı mıdır, nasıl çalışır? **Cevap:** Bir öğrenci çok avantajlı olmadığını söyledi: ortadaki elemana geçmek için zaten $n/2$ eleman dolaşmak gerekir; aranan solda kalıyorsa bağlı listede geri dönüş olmadığından en baştan başlamak gerekir; karmaşıklık $\log n$'den kötüdür, muhtemelen $n$'den bile büyüktür. Hoca ayrıntıya girmeden, binary search'ün dizideki gibi uygulanamadığı tespitinin doğru olduğunu söyledi.

> **Hocanın vurgusu:** Göreceğiniz veri yapılarının hiçbiri her şeyde kullanılabilecek mükemmel bir yapı değildir. Hepsinin anlamlı olduğu ve yetersiz kaldığı kullanımlar vardır; öğrenmeniz gereken bu farklılıklardır. Dizinin indeks avantajı vardır; silme ve ekleme yapıyorsanız ya da bellek kısıtınız varsa bağlı liste daha avantajlıdır.

### 10.3 Bağlı liste türleri

Bağlı listede yalnız tek yönde ilerlenebilir; dizide ise ileri ve geri hareket edilebilir. Geri gitmek için bir öğrenci bir önceki düğümün adresini de tutmayı önerdi; bu iki yönlü bağlı listedir. Temel türler:

- **Tek yönlü bağlı liste (single linked list):** Yalnız `next` tutulur, tek yönde ilerlenir; son düğüm `NULL` gösterir.
- **İki yönlü bağlı liste (double linked list):** Hem `next` hem `previous` adresi saklanır, iki yönde ilerlenebilir. Bir elemana ek olarak iki adres saklandığı için boyut birden üçe çıkar.
- **Dairesel bağlı liste (circular linked list):** Son düğüm `NULL` yerine baştaki düğümü gösterir.

### 10.4 Tail adresi

Tek yönlü listede yalnız `head` tutulduğunda sona eleman eklemek için önce baştan sona gitmek gerekir. Son düğümün adresi de saklanırsa, özellikle sürekli sona ekleme yapılan uygulamalarda bu maliyetten kurtulunur ve yeni eleman doğrudan son düğümün arkasına eklenir; karmaşıklık $O(n)$'den $O(1)$'e iner. Bu adrese kuyruk anlamında `tail` denir; ihtiyaç halinde `head` ve `tail` birlikte saklanır.

### 10.5 Önbellek dezavantajı

Hoca kodlamaya geçtikten sonra unuttuğu önemli bir noktayı ekledi. Problemler çözülürken genelde RAM'deki bilgi kullanılır; ama CPU'nun bir de önbellek (cache) mekanizması vardır. Sık erişilen bilgiler önbelleğe alınır, işlem oradan yapılır ve sonuç RAM'e yazılır; RAM'e gidip gelme azaldığı için iş hızlanır. Dizide elemanlar arka arkaya yerleştiği için dizinin bir kısmı ya da tamamı önbelleğe taşınabilir. Bağlı listede elemanlar bellekte farklı yerlere dağıldığı için bu mümkün değildir; önbelleğin veriye erişim hızında sağladığı avantaj kaybedilir.

> **Hocanın vurgusu:** Önbellek avantajının kaybı bağlı listenin en büyük dezavantajlarından biridir.

## 11. Dizi ve Bağlı Liste Karşılaştırması

Hoca iki sütunlu bir karşılaştırma tablosu yazdı (ekrandan, 01:45:00):

| Diziler (Arrays) | Bağlı Listeler (Linked Lists) |
|---|---|
| Benzer veri tipindeki elemanların topluluğudur. | Aynı tipteki elemanların, her elemanın bir sonrakine işaretçilerle bağlandığı sıralı topluluğudur. |
| Elemanlara dizi indeksiyle rastgele erişilebilir. | Rastgele erişim mümkün değildir; elemanlara sırayla erişilir. |
| Bellekte bitişik konumlarda tutulur. | Yeni elemanlar her yerde saklanabilir; her eleman için yeni bir referans adresi oluşur. |
| Ekleme ve silme maliyetlidir. | Ekleme ve silme hızlı ve kolaydır. |
| Bellek ayırma ağırlıkla derleme zamanında yapılır (dinamik ayırma da mümkündür). | Bellek ayırma çalışma zamanında yapılır. |
| Boyut, özellikle statik kullanımda, bildirim ya da ilk değer atama sırasında belirtilmelidir. | Büyüme ve küçülme kolayca yapılır. |
|  | Diziye göre daha fazla bellek tüketir. |

Dizide doğrudan erişim, indeks ve elemanların arka arkaya saklanması sayesinde mümkündür. Hoca bunun RAM'in (Random Access Memory) erişim mantığı olduğunu, istenen adrese doğrudan gidilerek kaçıncı eleman isteniyorsa ona erişilebildiğini hatırlattı. C'de bağlı liste gerçeklenirken işaretçilerden (pointer) ve `struct` yapısından yararlanılır.

## 12. Bağlı Listenin Kullanım Alanları

Hoca dersin amaçlarından birinin yapıların gerçek hayattaki uygulama karşılıklarını konuşmak olduğunu söyleyerek bağlı listenin nerelerde kullanıldığını sordu.

Bilgisayar bilimleri tarafındaki kullanımlar:

- **Yığıt (stack) ve kuyruk (queue):** Bir öğrencinin önerisiydi; önümüzdeki haftalarda görülecek bu iki yapı ağırlıklı olarak bağlı listeyle gerçeklenir.
- **Çizgeler (graph):** Düğümlerin birbiriyle ilişkisini saklamak için ya matris ya da bağlı liste kullanılır. Kenar sayısı azsa bağlı liste, yoğun bir bağlantı yapısı varsa matris tercih edilir. Çizge tarafındaki adı komşuluk listesidir (adjacency list).
- **Bellek yönetimi:** Dinamik bellek ayırmada boş alanların takibi için kullanılır.

Gerçek hayat uygulamaları:

- Resim görüntüleyicide bir sonraki ve bir önceki resme geçmek.
- Müzik çalarda bir sonraki ve bir önceki şarkıya geçmek; en başa dönmek için `head`, en sona gitmek için `tail` adresi kullanılabilir.
- Web tarayıcısında sayfalar arasında ileri geri gitmek.
- Geri alma (undo): en son yapılan işlemi geri almak, bir öncekine dönmek.
- Seyrek matrisler: çoğunluğu sıfır olan, yalnız bazı yerlerinde bilgi bulunan matrisleri ifade etmek.
- İşletim sisteminde CPU'da işlem görmeyi bekleyen süreçler.

**Soru:** CPU'da işlem görmeyi bekleyen süreçler için hangi tür bağlı liste kullanılabilir? **Cevap:** Bir öğrenci tek yönlü listeyi önerdi; başka bir öğrenci, zaman dilimleriyle A, B, C, D işleri yapıldıktan sonra tekrar A'ya dönülmesi gerektiği için dairesel listeyi önerdi. Hoca ikinci cevabı doğruladı: işletim sisteminin yapacağı işler bellidir, işlemci her turda bir zaman dilimi verir ve işin bir kısmı yapılır. A, B, C yapıldıktan sonra başka iş yoksa A'nın kaldığı yerden devam edebilmesi için C'nin tekrar A'yı göstermesi gerekir. Bu yüzden işletim sistemleri genelde dairesel bağlı liste kullanır ve süreç yönetimini (process management) kabaca bu yapıyla yürütür; başka çözümler de vardır.

## 13. C ile Bağlı Liste Gerçeklemesi

### 13.1 Alternatif: iki dizi

Hoca önce bağlı listeyi gerçeklemek için mutlaka `head`, veri ve sonraki adres alanlı bir `struct` kullanmanın zorunlu olmadığını belirtti (ekrandan, 02:10:00). İki ayrı dizi kullanılabilir: birinde elemanlar (Element), diğerinde adresler (Address) saklanır. Bu bir matris gibi de düşünülebilir: sıfırıncı sütunda elemanlar, birinci sütunda adres bilgisi tutulur. Derste ise `struct` yapısı kullanılacaktır.

### 13.2 Düğüm yapısı

Genelde `typedef struct` yazmaya alışılmıştır; ama kendi kendine referans veren bir yapı oluşturulacağı için hoca `typedef` kısmını sildi. Öğrencilerin yardımıyla yapı şöyle tanımlandı (ekrandan, 02:10:00):

```c
struct NODE {
    int value;
    struct NODE *next;
};

struct NODE *head;
```

İlk alan veri içindir; adı `value` ya da `data` olabilir. İkinci alan, bir sonraki elemanın adresini saklayan `struct NODE` türünden bir işaretçidir. Böylece hem veri yapısı hem de bu yapıyla kullanılacak `head` tanımlanmış olur.

### 13.3 Düğüm oluşturma

Yapılması gereken ilk işlerden biri bir düğümün yaratılması, yani ona yer ayrılmasıdır. Bunun için yer ayrılan düğümün adresini döndüren `createNode` fonksiyonu yazıldı. `typedef` kullanılmadığı için her yerde `struct` yazmanın doğru olduğu da belirtildi. Fonksiyonda `malloc` ve `sizeof` ile tek bir düğüm için yer ayrılır; dönen değer `NULL` ise "allocation error" hatası yazdırılıp program sonlandırılır; hata yoksa `p` döndürülür.

<!-- BELİRSİZ: createNode fonksiyonunun tamamı karelerde görünmüyor (02:10:00 karesinde yalnız ilk iki satırı var); aşağıdaki yazım altyazıdaki anlatıma göre kurulmuştur, tahtadaki tam yazım farklı olabilir. -->

```c
struct NODE *createNode() {
    struct NODE *p;
    p = (struct NODE *) malloc(sizeof(struct NODE));
    if (p == NULL) {
        printf("allocation error");
        exit(1);
    }
    return p;
}
```

### 13.4 Listeyi yazdırma

Hoca listenin bütün elemanlarını ekrana yazdıran fonksiyonu öğrencilerle birlikte yazdı. Yapılacak şey `head`'den başlayıp son düğümün `next`'i `NULL` olana kadar ilerlemektir. Bir öğrenci `head` bilgisinin fonksiyona parametre olarak aktarılması gerektiğini söyledi (global olarak tanımlamak da mümkündür). `head`'in değeri kaybedilmemesi için geçici bir işaretçi `p` kullanıldı ve döngü, `while` yerine değişiklik olsun diye `for` ile yazıldı (ekrandan, 02:20:00):

```c
void printList(struct NODE *head) {
    struct NODE *p;
    for (p = head; p != NULL; p = p->next)
        printf("%d\n", p->value);
}
```

Döngü koşulunun `p->next != NULL` değil `p != NULL` olmasının nedeni listenin boş olabilmesidir: `head` `NULL` ise hiçbir şey yazdırılmaz. Ardından `main`'in başı yazıldı: `struct NODE *p;`, `struct NODE *head = NULL;` ve `p = createNode();` (ekrandan, 02:20:00).

**Soru:** `printList`'e işaretçinin işaretçisini göndermek gerekmez mi? Şu an yalnız bir adres gönderiliyor; bir adresin `next`'i garip geliyor. **Cevap:** Fonksiyona başlangıç adresi gönderilir ve bu adresin içeriği değiştirilmez, yalnız kullanılır. `head`'in adresi `p`'ye atanır; sonra bu adresteki düğümün `next` alanına erişilir; `next`'te bir adres olduğu için tekrar `p`'ye atanır. Hep adresler üzerinden ilerlenir.

**Soru:** O zaman `p = p->next` yerine nokta mı kullanılmalı? **Cevap:** Hayır. Ok (`->`) zaten nokta kullanmamak için kullanılır. Nokta, `(*p).next` biçiminde yıldızla birlikte kullanılır; yıldız koymadan `p->next` gösterimi kullanılabilir.

## 14. Sıralı Bağlı Listeye Ekleme

### 14.1 Üç senaryo

Hoca ekleme işlemini (insert operation) önce adres örnekleriyle gösterdi (ekrandan, 02:30:00). Başlangıçtaki liste üç elemanlıdır:

```text
HEAD (1000) -> [3 | 1200] -> [5 | 1500] -> [9 | NULL]
               adres 1000    adres 1200    adres 1500
```

Bir öğrenci eklemenin başa, sona ve araya olmak üzere üç farklı senaryoda yapılabileceğini söyledi. Ekleme sırayı bozmadan yapılır.

- **Sona ekleme:** 12 gelir. 3'ten, 5'ten, 9'dan büyük olduğu görülür ve `NULL`'a gelinir. Yeni düğüm 1300 adresinde yaratılır ve `next`'i `NULL`'dır. Bir önceki düğüm (9) artık `NULL` yerine 1300'ü gösterir.
- **Başa ekleme:** 2 gelir ve 1700 adresinde yer ayrılır; yaratıldığında `next`'i `NULL`'dır. 2'nin `next`'i 1000 olur, `head` artık 1700'ü gösterir. 1700'den 2'ye, 2'den 1000 üzerinden 3'e gidilir.
- **Araya ekleme:** 4 gelir ve 1450 adresinde `NULL` ile yaratılır. 3'ün `next`'i artık 1200 yerine 1450'yi gösterir; 4'ün `next`'i de bir önceki düğümün eskiden gösterdiği 1200'ü (5'i) gösterir.

Son durum: `head → 2 (1700) → 3 (1000) → 4 (1450) → 5 (1200) → 9 (1500) → 12 (1300) → NULL`.

### 14.2 Algoritmanın sözel kurulması

Hoca öğrencilerle algoritmayı sözel olarak kurdu. Önce liste boş mu diye bakılır: `head` `NULL` gösteriyorsa liste boştur ve `head`'e yeni düğümün adresi konur. Liste doluysa gelen değer önce `head`'in gösterdiği değerle, sonra diğer düğümlerin değerleriyle karşılaştırılır; gelen değer büyük olduğu sürece ilerlenir, büyük olmadığı noktada durulur. 4'ü yerleştirirken 3'ten büyük olduğu görülüp devam edilir, 5'ten büyük olmadığı için durulur ve 3'ün `next`'ine 4'ün adresi konur. Kritik cümle, bir öğrencinin söylediği gibi "3'ün adresinin kaybolmaması gerektiği"dir: her turda bir önceki düğümün adresi saklanmalıdır ki bulunan yerde o düğümün `next`'i güncellenebilsin.

> **Hocanın vurgusu:** Ekleme yapılacak noktada önceki düğümün `next`'ini güncelleyebilmek için her turda bir önceki düğümün adresini saklamak gerekir; kritik nokta budur.

Hoca öğrencilere ekleme işlemini akış diyagramıyla tasarlamaları için birkaç dakika verdi.

**Soru:** Değerler karşılaştırılırken neden `p->value` ile değil de `p` ile karşılaştırıyoruz; bu struct'ın kendisini karşılaştırmak olmuyor mu? **Cevap:** Konu yalnız sözel konuşulduğu için yanlış anlaşılma olmuştu. Elbette değer kontrolü yapılır: gelen değer büyük olduğu sürece ilerlenir. Gelen değer listedeki en büyük değerden de büyükse (12 gibi) artık küçük olma ihtimali kalmadığı için `NULL`'a gelinip gelinmediği de kontrol edilmelidir.

### 14.3 Akış diyagramı

Hoca daha sonra akış diyagramını kendisi kurdu ve öğrencilerin katkısıyla tamamladı. Diyagramın ilk kısmı (ekrandan, 02:45:00):

```text
START
  |
[girdi: p, value]
  |
[p->value = value]
  |
<head == NULL ?>
  T: [head = p ; head->value = value]
  F: <p->value < head->value ?>
       T: [p->next = head ; head = p]
       F: bağlantı (2)
```

Değerin dışarıdan alındığı, `p`'nin yaratıldığı ve `value` alanına değerin atandığı varsayılır; yaratma kısmı kodda yapılacağı için diyagramda böyle gösterildi. `head = p` kutusuna ayrıca `head->value = value` yazılmasının nedeni, hocanın açıklamasına göre, C tarafındaki gerçeklemeye bağlıdır: orada yeniden bir düğüm yaratılıyorsa değerin de atanması gerekir.

İkinci koşul, gelen elemanın en başa eklenip eklenmeyeceğidir: `p->value < head->value` ise yeni düğüm başa gelir. Bir öğrenci önce `p->next = head`, sonra `head = p` yapılması gerektiğini söyledi. Bu sıra önemlidir: önceki örnekte 2 geldiğinde önce 2'nin `next`'ine `head`'in değeri (1000) konuldu, `NULL` 1000 oldu; ardından `head` 1700'ü gösterecek şekilde `head = p` yapıldı. `head`'in eski değeri kaybedilmedi, çünkü o değer bizi 3'e götürüyordu.

Diyagramın bağlantı (2) ile devam eden kısmı öğrencilerle şöyle kuruldu:

<!-- BELİRSİZ: Bağlantı (2)'den sonraki kısım hiçbir karede görünmüyor; aşağıdaki adımlar altyazıdaki anlatımdan kurulmuştur, tahtadaki kutu düzeni farklı olabilir. -->

```text
(2)
  |
[current = head->next ; prev = head]
  |
<current != NULL AND current->value < p->value ?> --F--> [prev->next = p ; p->next = current] --> END
  T
  |
[prev = current ; current = current->next]
  |
  +--> koşula geri dön
```

Bir öğrenci geçici bir değişkenin (`tmp`) `head->next`'i tutmasını önerdi; hoca bu değişkene `current` adını verdi ve ayrıca bir önceki düğümü tutan `prev` (previous) değişkenine başlangıçta `head` atadı. Döngü koşulunda bir öğrenci "gelen değerin `current`'ın değerinden küçük olması" dedi; hoca koşulu, `current` `NULL`'dan farklı olduğu ve `current->value`, `p->value`'dan küçük olduğu sürece dönmeye devam edilecek biçimde yazdı. Döngünün içinde önce `prev` güncellenir (`prev = current`), sonra `current` bir sonraki düğüme geçer (`current = current->next`); böylece liste üzerinde tek tek ilerlenir. Sıra burada da önemlidir: `current` önce değişirse `prev` yanlış düğümü gösterir.

### 14.4 Örnek üzerinde izleme

Hoca 4'ün eklenmesini izledi. Başlangıçta liste `2 (1700) → 3 (1000) → 5 (1200) → ...` biçimindedir; `prev = head` 1700'ü, `current = head->next` 1000'i gösterir. `current` `NULL` değildir ve `current->value = 3`; gelen değer 4 bundan büyüktür, döngü devam eder: `prev` 1000 olur, `current` 1200 olur. Şimdi `current->value = 5`; 4 bundan büyük değildir ve döngüden çıkılır.

Döngüden çıkınca `prev`'in `next`'i değiştirilir: bir öğrencinin cevabıyla `prev->next = p` yapılır, yani 1000 adresindeki düğümün `next` alanına yeni düğümün adresi 1450 yazılır. Sonra `p`'nin şu anda `NULL` olan `next`'i `current`'ı göstermelidir: `p->next = current`, yani 1200. Böylece 4, 3 ile 5'in arasına girer ve akış tamamlanır.

Hoca son olarak hangi durumun henüz analiz edilmediğini sordu; bir öğrenci yerleştirilecek elemanın sonda olma durumunun kontrol edilmediğini söyledi. Hoca bu durumun analizini öğrencilere bıraktı ve bir sonraki derste konuşulacağını, silme (delete) işlemi de yapıldıkça bu işlemlerin daha iyi anlaşılacağını söyledi.

> **Ders sonrası not:** Kurulan akışta döngü koşulu `current != NULL` içerdiği için, gelen değer listedeki bütün değerlerden büyükse döngü `current = NULL` iken biter; ardından `prev->next = p` ve `p->next = NULL` olur. Yani sona ekleme de aynı akışla doğru yapılır. Bu, akış diyagramının C'ye çevrilip `3, 5, 9, 12, 2, 4` sırasıyla eklenmesiyle denendi; liste `2 3 4 5 9 12` olarak yazdırıldı. Aşağıdaki fonksiyon derste yazılmadı; akış diyagramından ajan tarafından çevrilip `gcc -Wall` ile derlenerek test edildi. `head` değişebildiği için yeni `head`'i döndürecek biçimde yazıldı.

```c
struct NODE *insert(struct NODE *head, int value) {
    struct NODE *p = createNode(), *current, *prev;
    p->value = value;
    p->next = NULL;
    if (head == NULL)
        return p;                       /* liste boş */
    if (p->value < head->value) {       /* başa ekleme */
        p->next = head;
        return p;
    }
    prev = head;
    current = head->next;
    while (current != NULL && current->value < p->value) {
        prev = current;
        current = current->next;
    }
    prev->next = p;                     /* araya ya da sona ekleme */
    p->next = current;
    return head;
}
```

## 15. Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): `1 3 5 2 4` ve `1 2 3 4 5` dizilerinde linear search için en iyi ve en kötü durum karmaşıklığı nedir?

> **Çözüm:** İki dizide de en iyi durum aranan elemanın ilk sırada olmasıdır: $O(1)$. En kötü durum aranan elemanın dizide olmamasıdır; bütün dizi taranır: $O(N)$.

**Soru 2** (ekrandan, 00:25:00): Sırasız `4 3 5 2 1` ve sıralı `1 2 3 4 5` dizilerinde en büyük ve en küçük elemanı bulmanın en iyi ve en kötü durum karmaşıklığı nedir? Tahtaya ilk yazılan "sırasız dizide en kötü durum $O(N^2)$" doğru mu?

> **Çözüm:** Sırasız dizide en küçük ve en büyüğün yeri bilinmediği için her durumda bütün dizi taranır; en iyi ve en kötü durum $O(N)$'dir. $O(N^2)$ yanlıştır. Sıralı dizide ilk ve son elemana doğrudan bakılır; en iyi ve en kötü durum $O(1)$'dir.

**Soru 3** (ekrandan, 00:40:00): $O(N^2 + 5N + 3)$ ve $O(3N^3 + 4N^2 + N + 2)$ nasıl sadeleştirilir? Arka arkaya üç tane $1..N$ döngüsünün karmaşıklığı nedir?

> **Çözüm:** Katsayılar ve düşük dereceli terimler atılır: $O(N^2)$ ve $O(N^3)$. Arka arkaya üç döngü $O(3N) \to O(N)$'dir; iç içe iki döngü ise $O(N^2)$'dir.

**Soru 4** (derste sözlü, 00:37:00): $n!$ mi daha hızlı büyür, $2^n$ mi?

> **Çözüm:** $n!$ daha hızlı büyür.

**Soru 5** (ekrandan, 00:45:00): `1, 3, 2, 8, 6, 4` sayılarından hangilerinin toplamı 12 eder? Kaba kuvvet yaklaşımının karmaşıklığı nedir?

> **Çözüm:** Derste karmaşıklık soruldu: bütün alt kümeler denenir, $O(2^n)$; burada $n = 6$ için $2^6 = 64$ alt küme vardır.

> **Çözüm (derste verilmedi):** Python ile bütün alt kümeler denendiğinde toplamı 12 olan dört alt küme bulunur: $\{8, 4\}$, $\{1, 3, 8\}$, $\{2, 6, 4\}$, $\{1, 3, 2, 6\}$.

**Soru 6** (ekrandan, 01:05:00): En büyük elemanı bulan sözde kodda (`currentMax ← A[0]`, `for i ← 1 to n-1 do`, `if A[i] > currentMax then currentMax ← A[i]`, `return currentMax`) temel işlemleri sayın ve karmaşıklığı bulun.

> **Çözüm:** $2 + (2+n) + 2(n-1) + 2(n-1) + 2(n-1) + 1 = 7n - 1$; karmaşıklık $O(n)$'dir. ($n = 5$ için iki ifade de 34 verir; python ile kontrol edildi.)

**Soru 7** (ekrandan, 01:15:00): Girdi boyutu–süre (ms) grafiğinde ölçüm noktaları hızla yükselen bir eğri üzerinde. Bu hangi karmaşıklığı çağrıştırır ve ölçümlerin güvenilirliği nasıl artırılır?

> **Çözüm:** Derste $O(N^2)$ dendi. Her girdi boyutu için ölçüm çok kez tekrarlanır ve sürelerin ortalaması alınır.

**Soru 8** (derste sözlü, 02:00:24): CPU'da işlem görmeyi bekleyen süreçler için hangi tür bağlı liste uygundur?

> **Çözüm:** Dairesel bağlı liste; son işten sonra tekrar ilk işe dönülmesi gerekir.

**Soru 9** (ekrandan, 02:30:00): `HEAD → 3 (1000) → 5 (1200) → 9 (1500) → NULL` listesine sırayı bozmadan 12 (1300), 2 (1700) ve 4 (1450) eklenirse hangi işaretçiler değişir?

> **Çözüm:** 12 için 9'un `next`'i 1300 olur, 12'nin `next`'i `NULL`'dır. 2 için 2'nin `next`'i 1000 olur, `head` 1700 olur. 4 için 3'ün `next`'i 1450 olur, 4'ün `next`'i 1200 olur. Son liste: `2 → 3 → 4 → 5 → 9 → 12 → NULL`.

**Soru 10** (derste sözlü, 02:29:43): Sıralı bir bağlı listeye ekleme işlemini akış diyagramıyla tasarlayın.

> **Çözüm:** Derste kurulan akış Bölüm 14.3'tedir: boş liste kontrolü (`head == NULL`), başa ekleme (`p->value < head->value` ise `p->next = head`, `head = p`), aksi halde `prev` ve `current` ile ilerleme ve döngü sonunda `prev->next = p`, `p->next = current`.

## Dersin Toparlaması

Bu derste algoritma analizinin temel araçları bir araya getirildi. Karmaşıklık temel işlemlerin sayılmasıyla bulunur ve girdi sayısı $n$ cinsinden yazılır; girdinin yapısı da sonucu etkiler. Algoritmalar en kötü durum üzerinden karşılaştırılır, en kötü durumlar eşitse en iyi durumlara bakılır. Asimptotik gösterimde sabitler ve düşük dereceli terimler atılır; $O$ üst, $\Omega$ alt, $\Theta$ sıkı sınırı verir. Büyüme dereceleri $1$'den $n!$'e sıralandı; $2^n$'lik kaba kuvvet çözümlerin küçük girdilerde bile ne kadar pahalı olduğu alt küme toplamı örneğiyle gösterildi. En büyük elemanı bulan sözde kodda işlemler sayılarak $7n-1$, yani $O(n)$ bulundu; teorik analiz ile deneysel değerlendirme karşılaştırıldı.

İkinci yarıda bağlı listeler dizilerle karşılaştırılarak tanıtıldı: kolay ekleme ve silme, çalışma zamanında yer ayırma ve parçalı bellek kullanımı avantajlarına karşılık doğrudan erişimin olmaması, ek bellek ve önbellek avantajının kaybı. Tek yönlü, iki yönlü ve dairesel türler ile `tail` adresinin faydası, çeşitli kullanım alanları konuşuldu. C'de düğüm yapısı, düğüm oluşturma ve listeyi yazdırma kodları yazıldı; sıralı listeye ekleme işleminin akış diyagramı kuruldu. Bir sonraki derste ekleme akışının sona ekleme durumu ve silme işlemi ele alınacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
