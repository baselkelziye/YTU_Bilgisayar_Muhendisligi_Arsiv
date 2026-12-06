# Ders 2 Genişletilmiş Notu: Özyineleme ve Özyinelemeli Algoritmaların Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri
- 2. Özyineleme Nedir?
- 3. Özyinelemenin Şartları
- 4. Özyineleme Örnekleri
- 5. Özyinelemeli Algoritmaların Analizi
- 6. Örnek Yinelemeler ve İkili Arama
- 7. Yineleme Bağıntısını Çözme Yöntemleri
- 8. İterasyon Yöntemiyle İkili Arama
- 9. İterasyon Yöntemiyle Fibonacci
- 10. Fibonacci Çağrı Ağacı
- Örnek Sorular

## 1. Dersin Yeri

Bu kayıt, haftanın uygulama saatinde yapılan ve Zoom üzerinden slaytlarla anlatılan bir derstir. Hoca bu saati, özyinelemeli (rekürsif) algoritmaların üzerinde biraz daha durmak ve özellikle bunların karmaşıklık analizinin nasıl yapıldığını göstermek için ayırdığını söyledi. Ders, aynı haftanın pazartesi gününde anlatılan algoritma tasarım teknikleri (böl ve yönet) ve algoritma karmaşıklığı (her işlemin bir maliyetinin olması, büyük-O gösterimi, ikili arama) konularının üzerine kurulur.

Hoca slaytlarda bilinçli olarak "rekürsif" yerine "özyineleme" terimini kullandığını, Türkçede bu terimin daha uygun olduğunu belirtti. Bu notta da "özyineleme" kullanılır.

## 2. Özyineleme Nedir?

Elimizde bir problem olsun. Özyineleme, bu problemi **aynı türden** (problemin türünü değiştirmeden) daha küçük alt problemlere parçalamak, indirgemek ve sonra birebir aynı algoritmik çözümü, yani kendi algoritmamızı, küçültülmüş problem üzerinde tekrar tekrar işletmek esasına dayanan bir algoritmik çözüm yaklaşımıdır.

Hoca, pazartesi günü anlatılan tasarım tekniklerinden **böl ve yönet** yaklaşımını hatırlattı. Böl ve yönet algoritmalarının çok büyük bir kısmı özyineleme kullanır, çünkü bu algoritmalar problemi parçalara böler ve sonra parçaları birleştirir. Bu yüzden özyineleme böl ve yönet tarzı çözümlerde çok sık görülür.

Özyineleme güçlü bir programlama aracıdır:

- Kısa ve "zarif" (elegant) kod yazmayı sağlar; çok kısa bir kodla etkili çözümler geliştirilebilir.
- Genellikle kodlamayı kolaylaştırır.
- Ancak her zaman en iyi çözüm değildir. Özellikle karmaşıklık açısından ciddi sorunlar çıkabilir; bunun neden ve nasıl oluştuğu dersin sonundaki Fibonacci örneğinde görülür.
- Bu yüzden bazen dinamik programlama gibi alternatif tasarım tekniklerine başvurmak gerekir; amaç algoritmik karmaşıklığı azaltmaktır.
- Öte yandan bazı önemli problemlerin çözümü için özyineleme neredeyse tek doğal yoldur (Hanoi kuleleri örneği).

## 3. Özyinelemenin Şartları

Hoca özyinelemenin üç temel şartı olduğunu ve bunların "olmazsa olmaz" olduğunu söyledi. Slayttaki ifadeler şöyledir (ekrandan, 00:10:00):

- 1. Tüm geçerli girdileri karşılayacak **bir durum** mutlaka olmalıdır.
- 2. Hiç özyineleme olmayan **temel bir durum** mutlaka olmalıdır.
- 3. Yapılan özyineleme çağrısı **daha basit bir örneğe** olmalıdır ve **temel duruma doğru** ilerleme göstermelidir.

Birinci şart, size verilen verinin tamamının algoritma tarafından işlenmesi demektir. Örneğin bir dizi üzerinde işlem yapılıyorsa "ilk elemanı atladım" denemez; bütün elemanları karşılayan, onları işleyen bir parça özyinelemenin içinde mutlaka bulunmalıdır.

İkinci şart durma noktasıyla ilgilidir. Fonksiyon kendini girdi boyutunu küçülterek tekrar tekrar çağırır, ama bir yerde durması gerekir. Bu son noktaya **temel durum** (base case) denir. Özyinelemeli bir algoritmada temel durum mutlaka tanımlanmalıdır.

Üçüncü şart, her özyinelemeli çağrının boyutu küçültmesi ve özyinelemenin hiç olmadığı temel duruma doğru yakınsaması (convergence) gerektiğini söyler.

> **Hocanın vurgusu:** Bu şartlardan biri bile sağlanmıyorsa ortada bir özyineleme ya da özyinelemeli algoritma yoktur; kurgu yanlıştır ve düzeltilmelidir.

## 4. Özyineleme Örnekleri

### 4.1 Hatalı örnek: `main` içinde `main`

Slaytta üç satırlık bir kod gösterildi: bir `main` fonksiyonu tanımlanır, içinde yeniden `main` çağrılır, ardından `return 0` gelir. <!-- BELİRSİZ: bu slayt karede yok; kodun biçimi altyazıdan kuruldu -->

```c
int main() {
    main();
    return 0;
}
```

Hoca burada bir özyineleme olup olmadığını sordu. Cevap: özyineleme yoktur, çünkü temel durum tanımlı değildir ve her çağrı aynı problemle yapılır; temel duruma doğru hiçbir ilerleme olmaz. Fonksiyon kendini sürekli çağırır, fonksiyon çağrı yığıtı (function call stack) dolar ve program **segmentation fault** ile sonlanır. Öğrencilerin verdiği "sonsuz döngü" ve "stack overflow" cevaplarını hoca da bu anlamda kabul etti.

### 4.2 Üs alma: `power(x, exp)`

Üs almanın tanımı özyinelemelidir (ekrandan, 00:15:00):

$$x^0 = 1, \qquad x^n = x \cdot x^{n-1}$$

Birinci satır temel durumdur: her sayının sıfırıncı kuvveti 1'dir. İkinci satır genel durumdur. Slayttaki kod şöyledir (ekrandan, 00:15:00):

```c
int power(int x, int exp){
    if (exp==0){
        return 1;
    } else {
        return x * power(x, exp-1);
    }
}
```

Program `printf("%d\n", power(5,3));` satırıyla çağrılır. Hesaplama adım adım şöyledir:

- $5^3 = 5 \cdot 5^2$, bunun için $5^2$ bilinmelidir.
- $5^2 = 5 \cdot 5^1$, bunun için $5^1$ bilinmelidir.
- $5^1 = 5 \cdot 5^0$, bunun için $5^0$ bilinmelidir.
- $5^0 = 1$ zaten bilinir; bu temel durumdur.

Böylece slaytta üst üste kutular olarak gösterilen dört çağrı yapılır: ilk çağrı `power(5,3)`, ikinci çağrı `power(5,2)`, üçüncü çağrı `power(5,1)`, dördüncü çağrı `power(5,0)` (ekrandan, 00:15:00).

Dönüş sırası tersidir:

- `power(5,0)` çağrısında `exp==0` kolu çalışır ve 1 döner.
- `power(5,1)` çağrısında `else` kolu çalışır: $5 \cdot 1 = 5$ döner.
- `power(5,2)` çağrısında $5 \cdot 5 = 25$ döner.
- `power(5,3)` çağrısında "çağrıdan 25 geldi" ve $5 \cdot 25 = 125$ döndürülür (ekrandan, 00:20:00).

Ekranda 125 yazdırılır.

Hoca buradan genel ilkeyi çıkardı: girdi boyutu her adımda eksiltilerek, bölünerek ya da başka bir yolla küçültülmeli ve küçülen problem eninde sonunda temel duruma doğru gitmelidir.

### 4.3 `mystery` fonksiyonu

Slaytta `mystery` adlı bir fonksiyon ve 648 girdisi verildi. Altyazıdaki anlatıma göre fonksiyon şöyle çalışır: $n < 10$ ise $n$'i doğrudan döndürür (temel durum); değilse $a = n / 10$ (tamsayı bölmesi) ve $b = n \bmod 10$ hesaplanıp fonksiyon $a + b$ ile yeniden çağrılır. <!-- BELİRSİZ: fonksiyonun slaytı karede yok; aşağıdaki kod anlatımdan kuruldu, değişken adları kesin değil -->

```c
int mystery(int n) {
    if (n < 10)
        return n;
    else {
        int a = n / 10;
        int b = n % 10;
        return mystery(a + b);
    }
}
```

`mystery(648)` adım adım:

- $648 \ge 10$: $a = 64$, $b = 8$, `mystery(72)` çağrılır.
- $72 \ge 10$: $a = 7$, $b = 2$, `mystery(9)` çağrılır.
- $9 < 10$: 9 döner.

Sonuç 9'dur (ajan tarafından Python ile doğrulandı). Hoca küçülmenin garanti olduğunu şöyle açıkladı: sayı 10'a bölünür ve buna en fazla 9 olabilecek bir sayı eklenir; bu yüzden değer her adımda küçülür ve 10'un altına doğru ilerler. Bu örnekte de fonksiyon kendini tek kez çağırır; ama özyinelemeli bir fonksiyon kendini tek bir kez çağırmak zorunda değildir.

### 4.4 Hanoi kuleleri

Hanoi kuleleri, hoca tarafından "önemli problemlerin özyinelemeli çözümüne" örnek olarak verildi (ekrandan, 00:25:00). Slaytta A, B ve C adlı üç çubuk ve boyutları yukarı doğru küçülen beş disk vardır. Amaç A'daki diskleri C'ye taşımaktır. Kurallar:

- Her adımda yalnız tek bir disk taşınabilir.
- Büyük disk küçük diskin üzerine konamaz; her zaman büyük altta, küçük üstte olmalıdır.

Hoca önce birkaç geçerli hamle gösterdi: en küçük (kırmızı) disk C'ye, sonra turuncu disk boş olan B'ye konur; ardından kırmızı disk C'den alınıp turuncunun üstüne konabilir. Bu şekilde ilerleyerek dört disk bir yerde toplanır ve A'da yalnız en büyük (mavi) disk kalır. Tek disk olduğu için o artık doğrudan C'ye taşınabilir. Bundan sonra en büyük disk hep C'nin altında kalacağı için yok sayılabilir ve problem dört diskli bir probleme dönüşür.

**Soru:** Önce bütün diskleri B'ye alıp sonra C'ye taşısak olmaz mı? **Cevap:** Diskler B'ye doğrudan, topluca alınamaz; her adımda tek disk taşınır ve birden fazla disk varsa ilave bir çubuğun yedek depo olarak kullanılması gerekir. Dört diski birden alıp bir yere koymak serbest olsaydı ortada problem kalmazdı.

Bu süreçte aynı işin tekrar tekrar yapıldığı görülür: küçüğü bir yere, büyüğü boş yere, küçüğü büyüğün üstüne koymak gibi. Özyinelemeli bir algoritma kurmak için önce temel durum belirlenir: **tek disk varsa doğrudan hedefe taşınır.** Birden fazla disk varsa yardımcı çubuk geçici depo olarak kullanılır. Tüm süreç şu basit adımlara indirgenir (ekrandan, 00:30:00):

- Adım 1: Üstteki dört küçük diski ($n-1$ disk) A'dan B'ye taşı.
- Adım 2: Mavi (en büyük) diski A'dan C'ye taşı. Tek disk olduğu için bu temel durumdur.
- Adım 3: B'deki $n-1$ diski C'ye taşı.

Üçüncü adım, birinci ve ikinci adımların disk sayısı birer azaltılarak tekrar çalıştırılmasından başka bir şey değildir. Örneğin yeşil diski C'ye taşımak için üstündeki üç disk (kırmızı, turuncu, sarı) bu kez A'ya alınır, yeşil C'ye konur; sonra iki disk yeniden B'ye alınır, sarı C'ye konur ve böyle devam edilir.

Hoca algoritmanın kodlanmasını öğrencilere bıraktı: önce kendileri tasarlamaya çalışmalarını, yapamazlarsa açık kaynaklara bakmalarını istedi.

> **Ek bilgi (derste anlatılmadı):** Bu üç adımlı fikirle $n$ disk için gereken hamle sayısı $H(n) = 2H(n-1) + 1$, $H(1) = 1$ yinelemesini sağlar ve $H(n) = 2^n - 1$ bulunur. Beş disk için bu 31 hamle eder.

### 4.5 Sayıyı ikili düzende yazdırma

Son örnekte bir tamsayının ikili düzende (0 ve 1'lerle) yazdırılması istendi. <!-- BELİRSİZ: slayttaki örnek sayı ve kod karede yok; altyazıdaki bit dizisi güvenilir değil --> Hoca, `mystery`'de 10'a bölündüğü gibi burada da 2'ye bölmeyi önerdi:

- $n / 2$ (tamsayı bölmesi), sayının son biti dışındaki kısmını verir.
- $n \bmod 2$, son basamağı (0 ya da 1) verir.

Temel durum, sayının tek basamağa inmesi yani $n < 2$ olmasıdır; bu durumda sayı doğrudan yazdırılır ve özyineleme durur. Diğer durumda fonksiyon önce $n / 2$ ile, sonra $n \bmod 2$ ile kendini çağırır; burada arka arkaya iki çağrı vardır. Böylece önce baştaki bitler, en son da son bit yazdırılır. Fonksiyonun adı slaytta `printInBinary` gibidir. <!-- BELİRSİZ: fonksiyon adı altyazıdan "print in binary" olarak duyuldu -->

```c
void printInBinary(int n) {
    if (n < 2)
        printf("%d", n);
    else {
        printInBinary(n / 2);
        printInBinary(n % 2);
    }
}
```

Bu kod anlatımdan kurulmuştur; derste yazılı hali karede görülmedi. Fonksiyon ajan tarafından küçük bir `main` ile derlenip denendi (örneğin 43 için `101011` yazdırır). Hoca bunun özyinelemesiz de yazılabileceğini, ama özyinelemeli halin daha zarif olduğunu belirtti.

## 5. Özyinelemeli Algoritmaların Analizi

Dersin ikinci başlığı özyinelemeli algoritmaların analizidir (ekrandan, 00:35:00). Hoca birkaç yöntem olduğunu, bu derste yalnız birini anlatacağını ve bunun ders kapsamında özyinelemeli bir tasarımın karmaşıklığını hesaplamaya yeteceğini söyledi.

Pazartesi günü, algoritma karmaşıklığını hesaplamak için her eylemin (karşılaştırma, döngü, iç içe döngü, sıralı işlemler) bir zaman maliyeti olduğu ve bunlar toplanarak bir karmaşıklık fonksiyonu $T(n)$ elde edildiği anlatılmıştı. Özyinelemeli bir fonksiyon kendini çağırdığı için onun $T(n)$'i de kendi cinsinden, yani $T(n-1)$, $T(n-2)$ ya da $T(n/2)$ gibi terimlerle yazılır. Slayttaki tanım şöyledir (ekrandan, 00:40:00):

- Özyineli fonksiyonların zaman karmaşıklık fonksiyonu $T(n)$, kendisi cinsinden ifade edilir ve $T(n)$ **yineleme denklemi** (recurrence equation) olarak adlandırılır.
- Özyineli bir fonksiyonun büyüme oranı fonksiyonunu çözebilmek için yineleme ilişkisini çözmek gerekir.

Bunun için özyinelemeli yapı "ilmek ilmek" çözülür, yani `power` örneğinde çağrıların tek tek yazıldığı gibi zincir bir seri halinde açılır ve sonunda $n$'e bağlı olarak ifade edilir.

### 5.1 Örnek: `f(n)`

Basit bir fonksiyon: $n > 0$ ise $n$'i yazdırır ve `f(n-1)`'i çağırır; $n = 0$ olduğunda hiçbir şey yapmaz. <!-- BELİRSİZ: bu slayt karede yok -->

```c
void f(int n) {
    if (n > 0) {
        printf("%d ", n);
        f(n - 1);
    }
}
```

`f(10)` çağrılırsa 10, 9, 8, ..., 1 yazdırılır; 0 yazdırılmaz, çünkü $n > 0$ şartı sağlanmaz ve özyineleme biter.

- Temel durum: $n = 0$. Yine de bir `if` karşılaştırması yapıldığı için bir maliyet vardır: $T(0) = a$.
- Genel durum: bir karşılaştırma, bir yazdırma ve $n-1$ ile bir özyinelemeli çağrı: $T(n) = b + T(n-1)$.

Açıldığında $T(n) = b + T(n-1) = b + b + T(n-2) = b + b + b + T(n-3) = \dots$ olur ve bu $T(0)$'a ulaşana kadar sürer. Bunun tamamı çözülünce algoritmanın karmaşıklığı rahatça ifade edilebilir. Sonuç derste açıkça yazılmadı; açılım $T(n) = nb + a$ verir, yani $\Theta(n)$ (ara adım eklendi).

### 5.2 Örnek: `g(n)`

Slayttaki ikinci fonksiyon (ekrandan, 00:40:00):

```c
int g(int n) {
    if (n == 1)
        return 2;
    else
        return 3 * g(n / 2) + g( n / 2) + 5;
}
```

- $n = 1$ temel durumdur: $T(1) = c$.
- $n > 1$ için fonksiyon sabit sayıda işlem (karşılaştırma, çarpma, toplamalar) yapar ve kendini $n/2$ ile **iki kez** çağırır: $T(n) = b + 2T(n/2)$ (ekrandan, 00:40:00).

**Soru:** Fonksiyon çağırmanın da bir maliyeti yok mu? **Cevap:** Var; o maliyet zaten çağrıyı temsil eden $T$ teriminin içindedir. İstenirse sabite bir terim daha eklenebilir, bu sonucu değiştirmez.

Bu denklem de $T(1)$'e ulaşana kadar açılır. Toplam açılım elde edilince $T(n)$'in kaç $n$, kaç $n^2$ olduğu, yani algoritmanın mertebesi bulunur.

> **Ders sonrası not:** Hoca açılımı sözlü olarak "B artı iki tane 2T(n/4)" diye anlattı; doğru açılım $T(n) = b + 2\big(b + 2T(n/4)\big) = 3b + 4T(n/4) = 7b + 8T(n/8)$ biçimindedir. Genel olarak $T(n) = (2^k - 1)b + 2^k T(n/2^k)$ olur; $n = 2^k$ alınırsa $T(n) = (n-1)b + nc = \Theta(n)$ bulunur. Bu, aşağıdaki $2T(n/2) + 1$ örneğiyle tutarlıdır.

## 6. Örnek Yinelemeler ve İkili Arama

### 6.1 Ezberlenebilecek kalıplar

Hoca, çözüm yöntemine geçmeden önce bazı sık görülen yinelemelerin sonuçlarını verdi. Slaytta $\Theta$ ile yazılmış olsalar da şimdilik büyük-O olarak okunabilirler (ekrandan, 00:45:00):

- $T(n) = T(n-1) + n \Rightarrow \Theta(n^2)$: girdide döngü ile bir elemanı işleyen bir algoritma. Fonksiyon kendini hep $n-1$ ile çağırır, ama her adımda $n$'e bağlı, girdinin tamamını gezen ek işler de yapar.
- $T(n) = T(n/2) + c \Rightarrow \Theta(\lg n)$: her adımda girdiyi yarıya indiren bir algoritma.
- $T(n) = T(n/2) + n \Rightarrow \Theta(n)$: her adımda girdiyi yarıya indiren ama girdideki tüm elemanları kontrol etmesi gereken bir algoritma.
- $T(n) = 2T(n/2) + 1 \Rightarrow \Theta(n)$: girdiyi iki yarıya bölüp her iki yarıyı da çağıran ve sabit bir miktar ilave iş yapan bir algoritma.

**Soru (hocanın):** $T(n) = T(n/2) + c$ hangi bilinen algoritmadır? **Cevap:** İkili arama (binary search). Ortadaki eleman $(low + high)/2$ ile sabit sürede bulunur; aranan sayı ortadakinden büyükse sol tarafa hiç bakılmaz ve $n/2$ boyutlu sağ yarı ile devam edilir. Slayttaki çizimde dizinin bir yarısı çarpıyla elenmiş, diğer yarısı yeniden ikiye bölünmüştür (ekrandan, 00:45:00).

Hoca, bu sonuçlara bakınca özyinelemenin pek de karmaşa yaratmadığının düşünülebileceğini, ama aslında çok tehlikeli olabileceğini; dersin son örneğinin bunu göstereceğini söyledi.

### 6.2 Özyinelemeli ikili arama

Hoca özyinelemeli ikili aramanın sözde kodunu üzerinden geçti ve her satırın maliyetini yazdı. <!-- BELİRSİZ: sözde kod slaytı karede yok; satırlar altyazıdan kuruldu -->

```text
BinarySearch(A, x, low, high)
    if low > high: return false              // temel durum, sabit maliyet c1
    mid = floor((low + high) / 2)            // sabit maliyet
    if x == A[mid]: return true              // sabit maliyet
    if x < A[mid]: return BinarySearch(A, x, low, mid-1)    // T(n/2)
    if x > A[mid]: return BinarySearch(A, x, mid+1, high)   // T(n/2)
```

- `low > high` ise aranan bulunamamıştır ve `false` döner. Bu temel durumdur ve sabit zaman alır.
- Orta indisin bulunması $n$'e bağlı değildir, sabittir.
- Bulunup bulunmadığının kontrolü de sabittir.
- Son iki `if` kolundan yalnız biri çalışabilir (hoca bunların `else` ile de yazılabileceğini söyledi). Bu yüzden $T(n/2)$'nin önünde 2 katsayısı yoktur.

Sonuç olarak ikili aramanın özyinelemeli zaman fonksiyonu $T(n) = c + T(n/2)$ olur; bu da yukarıdaki ikinci kalıbın aynısıdır.

## 7. Yineleme Bağıntısını Çözme Yöntemleri

Yineleme bağıntısı $T(n)$'i çözmek için onu özyineleme içermeyen bir hale, temel duruma doğru giden bir seri açılımına dönüştürmek gerekir. Bunun için dört yöntem vardır (ekrandan, 00:50:00):

- **Iteration method (iterasyon yöntemi):** Özyinelemeyi toplama dönüştürüp bilinen serilerle sınırları belirlemek. Temel duruma kadar özyineleme tekrarlanır; sadeleştirme yapılarak özyineleme girdi $n$ cinsinden ifade edilir. Her türlü özyinelemeli yapıya uygulanabilen genel bir yöntemdir; kötü tarafı, işlem sayısı fazla olduğu için bazen çok uzun sürmesidir. Bu derste bu yöntem işlendi.
- **Substitution method (yerine koyma yöntemi):** Önce bir karmaşıklık tahmin edilir (örneğin $\lg n$ ya da $n \lg n$), sonra bu ispatlanır. İspatlanabiliyorsa tahmin doğrudur; ispatlanamıyorsa başka bir tahminle devam edilir. Sonucu az çok bilinen algoritmalarda kullanılır.
- **Recursion tree method (özyineleme ağacı yöntemi):** Çağrılar görsel olarak bir ağaç şeklinde çizilir. Fonksiyon kendini $n/2$ ile çağırıyorsa her düğüm ikiye, $n/3$ ile çağırıyorsa üçe bölünür; bölünme temel duruma ($T(1)$ ya da $T(0)$) inene kadar sürer. Ağaç yapısının özelliklerinden toplam karmaşıklık hesaplanır.
- **Master method (ana yöntem):** En yaygın ve en bilinen yöntemdir; kendi içinde üç farklı durumu vardır. Denklemdeki katsayıların (örneğin bölme oranı ve sabit iş terimi) birbirine göre büyüklüğüne bakılarak ispatlanmış hazır sonuçlar kullanılır; denklemin hangi duruma uyduğu görülünce sonuç (örneğin $n \lg n$) doğrudan söylenebilir.

Hoca son üç yöntemin ayrıntısına bu derste girilmeyeceğini söyledi.

## 8. İterasyon Yöntemiyle İkili Arama

İkili aramanın yinelemesi açılarak çözülür (ekrandan, 00:55:00). Önce yardımcı eşitlikler yazılır:

$$T(n/2) = c + T(n/4), \qquad T(n/4) = c + T(n/8)$$

Bunlar sırayla yerine konur:

$$
\begin{aligned}
T(n) &= c + T(n/2) \\
     &= c + c + T(n/4) \\
     &= c + c + c + T(n/8)
\end{aligned}
$$

Her açılımda bir $c$ eklenir ve boyut yarıya iner: üç adımda $3c + T(n/2^3)$, dört adımda $4c + T(n/2^4)$ gibi. $n = 2^k$ olsun. Bu durumda $k$ adım sonra $T(1)$'e ulaşılır:

$$T(n) = \underbrace{c + c + \dots + c}_{k \text{ tane}} + T(1) = ck + T(1)$$

$T(1)$ temel durumun maliyetidir ve sabittir. $n = 2^k$ eşitliğinin iki tarafının logaritması alınırsa $k = \lg n$ olur. Buradan:

$$T(n) = c\lg n + T(1) = \Theta(\lg n)$$

Büyük-O'da sabit katsayı ($c$) ve sabit terim ($T(1)$) önemsizdir; önemli olan $\lg n$ mertebesidir. Sonuç olarak özyinelemeli ikili arama da $O(\lg n)$ karmaşıklığındadır; yani özyinelemeli yazılmış olması karmaşıklığını bozmaz.

## 9. İterasyon Yöntemiyle Fibonacci

### 9.1 Yinelemenin kurulması

Daha karmaşık örnek, Fibonacci sayılarının özyinelemeli hesaplanmasıdır (ekrandan, 01:00:00):

```c
int fib(int n)
{
    if (n <= 1)
        return n;
    return fib(n - 1) + fib(n - 2);
}
```

Temel durum $n \le 1$'dir; $n = 0$ ve $n = 1$ için `return n` çalışır (örneğin `fib(2)` hesaplanırken bu iki değer 1 ve 0 olarak döner). Hoca maliyetleri tahtada şöyle yazdı (ekrandan, 01:00:00):

- $n = 0$: $T(0) = c_1$
- $n = 1$: $T(1) = c_2$ (aynı satır çalıştığı için yine $c_1$ de denebilir; önemi yoktur).
- $n > 1$: temel durum kontrolünün sabiti ile iki çağrının maliyeti: $T(n) = T(n-1) + T(n-2) + c$.

Burada bir zorluk vardır: $T(n)$ yazılırken hem $T(n-1)$ hem $T(n-2)$ kullanılır; $T(n-1)$ açılırken de yine $T(n-2)$ gerekir. Tek bir seri yerine iç içe iki seri açmak gerekir, bu yüzden denklem ikili aramadaki gibi "$c + c + c + T(1)$" biçiminde kolayca yazılamaz.

### 9.2 Üst sınır kabulü: $T(n-1) \approx T(n-2)$

Denklemi basitleştirmek için bir kabul yapılır. Her zaman $T(n-1) \ge T(n-2)$'dir, çünkü $T(n-1)$ kendi içinde bir çağrı daha yapmak zorundadır ve daha fazla zaman harcar. Büyük-O'da amaç, belirli bir $n$ değerinden sonra fonksiyonu üstten sınırlayan bir fonksiyon bulmaktır. $T(n-2)$ hiçbir zaman $T(n-1)$'den uzun süremez; olabileceği en üst seviye ona eşit olmaktır (bu eşitlik $n = 0$ ve $n = 1$ durumlarında olduğu gibi). Bu yüzden üst sınır için $T(n-2) \approx T(n-1)$ alınabilir ve denklem $T(n) = 2T(n-1) + c$ olur.

### 9.3 Açılım

Slayttaki açılım (ekrandan, 01:05:00):

$$
\begin{aligned}
T(n) &= T(n-1) + T(n-2) + c \\
     &= 2T(n-1) + c && \text{(}T(n-1) \sim T(n-2)\text{ yaklaşımı ile)} \\
     &= 2\big(2T(n-2) + c\big) + c \\
     &= 4T(n-2) + 3c \\
     &= 8T(n-3) + 7c \\
     &= 2^k\, T(n-k) + (2^k - 1)\,c
\end{aligned}
$$

Hoca, $T(n-1)$ yerine $2T(n-2) + c$ yazılırken dışarıdaki 2 çarpanının unutulmaması gerektiğini vurguladı. Genel kalıp $k = 1, 2, 3, 4$ için kontrol edilebilir: $k = 3$ için $8T(n-3) + 7c$, $k = 4$ için $16T(n-4) + 15c$.

Temel duruma ulaşmak için $n - k = 0$, yani $k = n$ alınır (ekrandan, 01:05:00):

$$
\begin{aligned}
T(n) &= 2^n\, T(0) + (2^n - 1)\,c \\
     &= 2^n (1 + c) - c
\end{aligned}
$$

Buradan $T(n) \sim 2^n$ bulunur ve **algoritmanın büyüme oranı fonksiyonu $O(2^n)$ olur** (ekrandan, 01:05:00). Sonuç "yaklaşık" eşittir, çünkü yola bir yaklaşımla çıkılmıştır.

> **Ders sonrası not:** Slayttaki ikinci satıra ($2^n(1+c) - c$) geçiş, $T(0)$'ın 1 birim alınmasıyla yapılmıştır; daha önce yazılan $T(0) = c_1$ ile genel halde $T(n) = 2^n(c_1 + c) - c$ olur. Mertebe değişmez: $O(2^n)$.

Hoca, gerçek tabanın biraz daha küçük olduğunu, tam çözümde katsayının altın oranın $n$'inci kuvveti şeklinde çıkacağını söyledi. Büyük-O açısından 2 bu değerden büyük olduğu için $2^n$ yine üst sınırdır; daha sıkı asimptotu bulmak daha uzun bir çözüm gerektirir.

> **Ders sonrası not:** Hoca altın oranı "kabaca 1,65 civarı" diye andı; altın oran $\varphi = \frac{1+\sqrt{5}}{2} \approx 1{,}618$'dir.

### 9.4 $2^n$ kabul edilebilir mi?

**Soru (hocanın):** $2^n$ karmaşıklık açısından iyi midir? **Cevap:** Kabul edilebilir değildir. Küçük $n$ değerleri (10, 100 gibi) için çalışabilir, ama on binlerce, milyonlarca değerde, örneğin on bininci Fibonacci sayısında $2^{10000}$ mertebesinde işlem gerekir. Bu polinom zaman değildir; sonuç üretmesi için inanılmaz uzun bir süre geçer.

> **Hocanın vurgusu:** Çok masum görünen, kendini $n-1$ ve $n-2$ ile iki kez çağırıp sonuçları toplayan iki satırlık özyinelemeli yapının büyüme oranı $O(2^n)$'dir.

## 10. Fibonacci Çağrı Ağacı

Üstel karmaşıklığın sebebi çağrı ağacıyla görselleştirilir (ekrandan, 01:15:00). Slayttaki ağaç `fib(6)` içindir; kökün iki çocuğu `fib(4)` ve `fib(5)`'tir. Ağacın yaprakları `fib(2)` (değeri 1) ve `fib(1)` (değeri 0) olarak çizilmiştir. Ağacın yapısı metin olarak şöyledir:

```text
fib(6)
├── fib(4)
│   ├── fib(2) → 1
│   └── fib(3)
│       ├── fib(1) → 0
│       └── fib(2) → 1
└── fib(5)
    ├── fib(3)
    │   ├── fib(1) → 0
    │   └── fib(2) → 1
    └── fib(4)
        ├── fib(2) → 1
        └── fib(3)
            ├── fib(1) → 0
            └── fib(2) → 1
```

Hoca hesaplamayı soldan sağa izledi:

- `fib(6)` için `fib(4)` ve `fib(5)` çağrılmak zorundadır.
- `fib(4)` için `fib(2)` ve `fib(3)` çağrılır; `fib(2)` sabittir (yapraktır).
- `fib(3)` için `fib(1)` ve `fib(2)` çağrılır; ikisi de yapraktır, sonuçlar toplanıp `fib(3)` = 1, `fib(4)` = 2 bulunur.
- Sonra `fib(5)` tarafına geçilir; `fib(3)` ve `fib(4)` yeniden çağrılır. Bunlar daha önce hesaplanmıştır, ama değerler hiçbir yerde saklanmadığı için program bunu bilmez ve hepsini baştan hesaplar.

Slaytta mavi ile işaretlenen sol `fib(4)` alt ağacı, sağdaki `fib(4)` alt ağacıyla birebir aynıdır; yeşil ile işaretlenen `fib(3)` hesabı üç kez yapılır. Tahtadaki sayım şöyledir (ekrandan, 01:15:00):

| Çağrı | Kaç kez çağrıldı |
|---|---|
| `fib(5)` | 1 |
| `fib(4)` | 2 |
| `fib(3)` | 3 |
| `fib(2)` | 5 |
| `fib(1)` | 3 |

Toplam $1 + 2 + 3 + 5 + 3 = 14$ çağrı, `fib(6)`'nın kendisiyle birlikte 15 çağrı yapılır (ajan tarafından Python ile, yaprakları `fib(1)` ve `fib(2)` olan sürüm için doğrulandı). Aynı işlemlerin tekrar tekrar yapılması, bu üstel karmaşıklığın sebebidir.

> **Ders sonrası not:** Hoca ağacın yüksekliğinin "logaritmik" olduğunu söyledi; özyinelemeli Fibonacci ağacının yüksekliği $n$ ile doğrusal büyür (en uzun yol her adımda $n$'i 1 azaltır). Düğüm sayısının üstel olması bu doğrusal yükseklik ve her düğümün iki çocuğa dallanmasından kaynaklanır.

> **Ders sonrası not:** Slayttaki ağaç `fib(1) = 0`, `fib(2) = 1` yapraklarıyla çizilmiştir. Slayttaki `if (n <= 1) return n;` koduyla `fib(6)`, `fib(1)` ve `fib(0)`'a kadar indiği için 25 çağrı yapar (ajan tarafından Python ile sayıldı). Her iki durumda da çağrı sayısı üstel büyür.

> **Ek bilgi (derste anlatılmadı):** Hesaplanan Fibonacci değerleri bir dizide saklanırsa (memoization) ya da küçükten büyüğe döngüyle hesaplanırsa her değer bir kez hesaplanır ve karmaşıklık $O(n)$'e iner. Hocanın derste andığı dinamik programlama bu fikre dayanır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:12:47): Gövdesinde yalnız kendini çağıran ve sonra `return 0` yapan bir `main` fonksiyonunda özyineleme var mıdır? Çalıştırılırsa ne olur?

> **Çözüm:** Özyineleme yoktur; temel durum tanımlı değildir ve çağrı daha basit bir örneğe yapılmadığı için temel duruma ilerleme olmaz. Fonksiyon kendini sürekli çağırır, çağrı yığıtı dolar ve program segmentation fault (yığıt taşması) ile çöker.

**Soru 2** (ekrandan, 00:15:00): `printf("%d\n", power(5,3));` satırı çalıştırıldığında kaç çağrı yapılır ve ekrana ne yazılır?

> **Çözüm:** `power(5,3)`, `power(5,2)`, `power(5,1)`, `power(5,0)` olmak üzere 4 çağrı yapılır. Dönüş değerleri sırayla 1, $5 \cdot 1 = 5$, $5 \cdot 5 = 25$, $5 \cdot 25 = 125$'tir; ekrana 125 yazılır.

**Soru 3** (derste sözlü, 00:20:06): `mystery(648)` kaç döndürür? (Fonksiyon $n < 10$ ise $n$ döndürür; değilse $n / 10 + n \bmod 10$ ile kendini çağırır.) <!-- BELİRSİZ: fonksiyon slaytı karede yok -->

> **Çözüm:** $648 \to 64 + 8 = 72 \to 7 + 2 = 9$; $9 < 10$ olduğu için sonuç 9'dur.

**Soru 4** (ekrandan, 00:25:00): Hanoi kulelerinde A çubuğundaki beş disk, her adımda tek disk taşınarak ve büyük disk küçüğün üstüne konmadan C çubuğuna nasıl taşınır? Özyinelemeli algoritmayı tasarlayın.

> **Çözüm (derste verilmedi):** Derste yalnız üç adımlı fikir verildi ve kodlama öğrencilere bırakıldı. Fikri izleyen bir C fonksiyonu:
>
> ```c
> void hanoi(int n, char kaynak, char yardimci, char hedef) {
>     if (n == 1) {
>         printf("%c -> %c\n", kaynak, hedef);
>         return;
>     }
>     hanoi(n - 1, kaynak, hedef, yardimci);
>     printf("%c -> %c\n", kaynak, hedef);
>     hanoi(n - 1, yardimci, kaynak, hedef);
> }
> ```
>
> `hanoi(5, 'A', 'B', 'C')` çağrısı $2^5 - 1 = 31$ hamle üretir (fonksiyon ajan tarafından küçük bir `main` ile `gcc -Wall` altında derlenip çalıştırıldı).

**Soru 5** (derste sözlü, 00:43:57): $T(n) = T(n/2) + c$ yinelemesi bilinen hangi algoritmaya karşılık gelir ve karmaşıklığı nedir?

> **Çözüm:** İkili arama. İterasyon yöntemiyle $n = 2^k$ alınırsa $T(n) = ck + T(1) = c\lg n + T(1) = \Theta(\lg n)$ bulunur.

**Soru 6** (ekrandan, 01:00:00 ve 01:05:00): Özyinelemeli `fib` fonksiyonunun zaman karmaşıklığını iterasyon yöntemiyle bulun. Bu karmaşıklık kabul edilebilir mi?

> **Çözüm:** $T(n) = T(n-1) + T(n-2) + c$. Üst sınır için $T(n-2) \approx T(n-1)$ alınırsa $T(n) = 2T(n-1) + c = 2^k T(n-k) + (2^k - 1)c$. $k = n$ ile $T(n) = 2^n T(0) + (2^n - 1)c \sim 2^n$, yani $O(2^n)$. Üstel olduğu için büyük $n$ değerlerinde kabul edilebilir değildir.

**Soru 7** (ekrandan, 01:15:00): `fib(6)` çağrı ağacında (yapraklar `fib(1)` ve `fib(2)`) her alt çağrı kaç kez yapılır?

> **Çözüm:** `fib(5)` 1, `fib(4)` 2, `fib(3)` 3, `fib(2)` 5, `fib(1)` 3 kez; `fib(6)` ile birlikte toplam 15 çağrı.

## Dersin Toparlaması

Bu derste özyinelemenin tanımı, üç zorunlu şartı (tüm girdileri karşılayan durum, özyinelemesiz temel durum, temel duruma doğru küçülen çağrı) ve bu şartlara uymayan bir kendini çağırmanın neden çöktüğü görüldü. Üs alma, `mystery`, Hanoi kuleleri ve ikili düzende yazdırma örnekleriyle temel durumun ve küçülmenin nasıl kurulduğu incelendi. Ardından özyinelemeli bir algoritmanın zaman karmaşıklığının kendi cinsinden bir yineleme denklemiyle ifade edildiği, sık görülen yinelemelerin sonuçları ve bu denklemleri çözmek için dört yöntem (iterasyon, yerine koyma, özyineleme ağacı, ana yöntem) tanıtıldı.

İterasyon yöntemi iki örnekle uygulandı: özyinelemeli ikili arama $\Theta(\lg n)$'de kalırken, masum görünen özyinelemeli Fibonacci aynı alt problemleri defalarca hesapladığı için $O(2^n)$ karmaşıklığa çıktı. Bu son örnek, özyinelemenin kodu kısaltsa da karmaşıklık açısından dikkatle kurulması gerektiğini ve dinamik programlama gibi alternatif tekniklere neden ihtiyaç duyulabileceğini gösterdi. Hoca bir sonraki haftada bağlı listelere başlanacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
