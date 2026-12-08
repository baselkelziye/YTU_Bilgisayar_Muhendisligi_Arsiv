# Ders 11 Genişletilmiş Notu: Böl ve Yönet ile Substring Arama, Tromino Bulmacası ve Quick Sort

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki dersin kısa tekrarı
- 2. Böl ve yönet ile substring arama
- 3. İkiden fazla parçaya bölmek
- 4. Tromino bulmacası
- 5. Quick sort: tarihçe ve temel fikir
- 6. Değere göre bölme: ilk örnek
- 7. Quick sort algoritması ve Hoare bölümlemesi
- 8. Küçük bölümlerde insertion sort
- 9. Rekürsif çağrı ağacı
- 10. Quick sort rekürsiyonsuz yazılabilir mi?
- 11. Son elemanı pivot alan bölümleme
- 12. Pivot seçimi ve karmaşıklık
- 13. Quick sort'un C kodu
- 14. C'de diziyi fonksiyona geçirirken boyut sorunu
- 15. Örnek Sorular

## 1. Önceki dersin kısa tekrarı

Bir önceki derste algoritmik çözüm yaklaşımları gözden geçirilmişti. Önce açgözlü (greedy) algoritmalara ve örneklerine bakılmış, sonra böl ve yönet (divide and conquer) yaklaşımına geçilmişti. Böl ve yönet, merge sort üzerinden anlatılmıştı: girdi işlem yapılabilecek en küçük parçaya kadar bölünür, sonra "conquer" denen yönetme, yani parçaları bir araya getirme aşaması yapılır.

Merge sort'un iki biçimi görülmüştü. Top-down biçim diziyi rekürsif olarak ortadan böler. Bottom-up biçim ise doğrudan en küçük parçalardan başlar ve adım adım büyüterek birleştirir. Bunların dışında kaba kuvvet (brute force), açgözlü yaklaşım ve problemin boyutunu azaltarak çözüme ilerleme (en güzel örneği insertion sort) yöntemleri de hatırlatıldı. Bu derste böl ve yönet konusuna kalınan yerden devam edildi.

## 2. Böl ve yönet ile substring arama

Hoca, son ödevde de üzerinde durulan substring arama problemini, yani bir metin (text) içinde bir örüntü (pattern) arama problemini böl ve yönet ile çözüp çözemeyeceğimizi sordu. İlk akla gelen, merge sort'ta olduğu gibi girdiyi, yani metni bölmektir.

### 2.1 Metni bölmek

**Soru:** Metni bölerek böl ve yönet ile substring arama yapabilir miyiz? **Cevap:** Bir öğrenci bunun karmaşık geldiğini, çünkü bir harfin sonra tekrar denk gelebileceğini söyledi. Hoca bunun Boyer-Moore konusunda da büyük sıkıntı olduğunu hatırlattı: örüntü boyu kadar büyük adımlarla kaydırmak istenir, ama özellikle örtüşen örüntülerde bu yapılamaz ve yeri gelince bir karakter kaydırmaya kadar düşülür.

Hoca bir düşünce deneyi yaptı. 100 karakterlik bir metin olsun. Metin 50'ye 50 bölünüp iki yarı iki farklı işlemcide ya da çekirdekte paralel olarak, örneğin aynı kaba kuvvet algoritmasıyla aranabilir. **Soru:** Nerede eşleştirme sorunu yaşarız? **Cevap:** Bir öğrenci, örüntü tam bölünen yere düşerse sorun yaşanacağını söyledi. Örneğin örüntü 48. karakterden 52. karaktere kadar uzanıyorsa iki yarıdan hiçbiri onu bulamaz. Bu yüzden metin bölünürse, birleştirme aşamasından sonra yaklaşık $n/2 - m$ ile $n/2 + m$ arasındaki bölge için ayrıca özel bir kontrol yapmak gerekir ($n$ metin, $m$ örüntü uzunluğu).

### 2.2 Örüntüyü bölmek

**Soru:** Örüntüyü bölebilir miyiz? **Cevap:** Bir öğrenci bunun çok faydalı görünmediğini söyledi. Hoca da ilk bakışta öyle olduğunu kabul etti. Örneğin Boyer-Moore'un $m \cdot n$ karmaşıklığındaki $m$, örüntü yarıya bölünerek $m/2$'ye indirilebilir ve $\frac{m}{2} \cdot n$ elde edilir. Ama Big-O açısından bakınca bu "attığın taş ürküttüğün kuşa değmez": $1/2$ katsayısı atılınca yine $O(mn)$ mertebesinde kalınır.

Hoca buna karşın yakın zamanda yayımlanmış (derste "bir buçuk iki yıl önce" denildi) bir makalede tam olarak bunun yapıldığını gösterdi. Bunun yalnız bilgi amaçlı paylaşıldığını belirtti. Ekrandaki akış şeması şöyledir (ekrandan, 00:15:00):

```text
1. Örüntüyü al.
2. Örüntüyü iki yarıya böl: P1 (sol) ve P2 (sağ).
3. P2'nin en sağdaki karakterini T metninde sona kadar ara.
4. En sağdaki karakter metnin bir kısmıyla eşleşti mi?
     Hayır -> 3. adıma dön (aramaya devam).
     Evet  -> 5. adıma geç.
5. P2'nin bütün karakterlerini o kısımda ara.
6. P2'nin tamamı eşleşti mi?
     Hayır -> 3. adıma dön.
     Evet  -> 7. adıma geç.
7. P1'i, P2'nin ilk karakterinin hemen önüne yerleştir.
8. P1 de eşleşti mi?
     Hayır -> 3. adıma dön.
     Evet  -> Arama tamamlandı, bitir.
```

Yani örüntü "ortadan karpuz gibi" ikiye bölünür. Sağ yarı $P_2$ bilinen Boyer-Moore yöntemiyle aranır. $P_2$ eşleşirse, örneğin 8 karakterlik bir örüntünün son 4 karakterinin eşleştiği biliniyorsa, ilk 4 karakter ($P_1$) kaba kuvvetle karşılaştırılır. $P_1$ de eşleşirse örüntü bulunmuştur. Eşleşmezse Boyer-Moore'daki büyük kaydırmayla yola devam edilir.

Slayttaki örnekte dört karakterlik bir örüntü sol iki ve sağ iki karakter olarak bölünmüştür. Yalnız sağdaki iki karakter (E ve M) Boyer-Moore ile metin üzerinde kaydırılarak aranır. Bu parça metindeki E-M karakterlerine oturduğu anda kalan sol yarı birebir karşılaştırılır ve eşleşme bulunur (ekrandan, 00:15:00).

<!-- BELİRSİZ: Karede örnek metnin ve örüntünün harfleri çok silik; örüntünün "O G E M", P2'nin "E M" olduğu okunuyor, metnin harfleri kesin okunamadı. Hoca da "harfler çok silik çıkmış" dedi. -->

> **Ders sonrası not:** Hoca $P_1$ için "n bölü iki tane karşılaştırma yapmış" dedi. $P_1$ örüntünün yarısı olduğundan, bir konumda $P_1$ için en çok $m/2$ karşılaştırma yapılır ($m$ örüntü uzunluğu).

### 2.3 Kuram ve pratik

Algoritmik olarak bakınca bu yaklaşımın bir faydası yok gibi görünür. Ama yazarlar (hocanın aktardığına göre beş kişi) yöntemi pek çok gerçek dünya problemi üzerinde çalıştırmış ve en yakın yönteme göre neredeyse iki kat hızlı çalıştığını raporlamıştır. Örneğin bir veri setinde öteki yöntem yaklaşık 5000 ms sürerken bu yöntem 2800 ms civarında, başka birinde 4000 ms yerine 2200 ms civarında sürmüştür.

Buradan çıkan ders şudur: Her zaman Big-O ile düşünülür, ama özellikle rastgele ya da gerçek dünya girdilerindeki ortalama (amortize) süreleri, yani $\Theta$ gibi ölçüleri de düşünmek pek çok problemde faydalıdır. Böl ve yönet ile substring arama mantıklı gelmese de pratikte daha hızlı sonuç verebildiği gösterilmiştir. Hoca kendisine biraz mantıksız geldiğini, ama yazarların deneyip daha iyi sonuç raporladığını söyledi.

## 3. İkiden fazla parçaya bölmek

**Soru:** İkiye bölmek mantıklıysa daha fazla bölebilir miyiz? **Cevap:** Elbette; üçe de bölünebilir. Dörde bölmek iki kez ikiye bölmek demek olduğundan anlamsızdır, o yüzden asıl tartışılacak olan üçe bölmektir.

- **Merge sort:** Üçe bölmek bir kazanç getirmez, çünkü toplam karşılaştırma sayısı açısından karmaşıklığı düşürmez.
- **Quick sort:** Üçlü bölümleme ve başka iyileştirmelerle daha iyi karmaşıklıklar elde edilebilir.
- **Medyan arama gibi problemler:** Üçerli, beşerli bölmeler literatürde tartışılan yöntemlerdir.

> **Hocanın vurgusu:** Böl ve yönet önce düşünmeyi gerektiren bir yaklaşımdır. Bir çözüm geliştirmeden önce "Bu problem böl ve yönete uygun mu? Bu girdi uygun mu? Bölmek beni gerçekten hızlandırır mı, daha basit işlemlerle çözüme taşır mı?" diye sormak gerekir.

## 4. Tromino bulmacası

Hoca bu problemin çok sevdiği bir problem olduğunu ve çok sayıda çeşidi bulunduğunu söyledi. Kaba kuvvetle çok sayıda deneme gerektirirken böl ve yönet ile çok kolay çözülür.

### 4.1 Problem

Slayttaki tanım (ekrandan, 00:20:00):

- Elimizde $2^n \times 2^n$ boyutlarında bir kare pano var. Sadece tek bir gözü dolu.
- 3 tane $1\times1$ kareden oluşan (L şeklinde) karolarımız var.
- Karolar tüm yönlere döndürülerek yerleştirilebilir.
- Tüm panoyu karolar ile kaplayarak döşeyin.

Boyut $2^n$ seçilmiştir, çünkü pano sürekli ikiye bölünebilmelidir. $1\times1$ anlamsızdır, içine karo konamaz. Pano $2\times2$, $4\times4$, $8\times8$ gibi olabilir; bir satranç tahtası gibi düşünülebilir. Dolu gözün hangisi olduğu önemli değildir ama bize verilir. Karoların yönü de önemli değildir, her yöne döndürülebilir. Soru, panonun boşluk kalmadan nasıl döşeneceğidir.

> **Ek bilgi (derste anlatılmadı):** $2^n \times 2^n$ panoda $4^n - 1$ boş göz vardır ve bu sayı her zaman 3'e bölünür. Örneğin derste kullanılan $8\times8$ panoda $63$ boş göz vardır, yani $63/3 = 21$ tromino gerekir.

### 4.2 8×8 örnek üzerinde çözüm

Neyi böleceğimiz sorulduğunda cevap, karoları değil tahtayı bölmektir. Derste $n=3$, yani $8\times8$ bir pano kullanıldı. Aşağıda satırlar yukarıdan, sütunlar soldan 1'den başlayarak numaralandı. `X` dolu gözü, `L` ilk adımda konan karoyu gösterir (ekrandan, 00:35:00):

```text
      1 2 3 4 | 5 6 7 8
  1   . . . . | . . . .
  2   . . . . | . . . .
  3   . . . . | . . . .
  4   . X . . | L . . .
  ----------------------
  5   . . . L | L . . .
  6   . . . . | . . . .
  7   . . . . | . . . .
  8   . . . . | . . . .
```

1. **İlk bölme:** Pano X ve Y ekseninde tam ortadan ikiye, yani dört çeyreğe bölünür. Kesişme noktası 4-4 koordinatıdır. Dolu göz sol üst çeyrektedir. İlk karo merkezi çevreleyecek şekilde öteki üç çeyreğe birer göz düşecek biçimde konur: sağ üst, sağ alt ve sol alt. Artık her çeyrekte tam bir dolu göz vardır.
2. **Rekürsif adım:** Sol üst çeyrek ($4\times4$) yine tam ortasından dörde bölünür. Bu çeyreğin dolu gözü (4. satır, 2. sütun) sol alt alt-çeyrektedir. Bu yüzden karo, o alt-çeyreğe değmeyecek şekilde öteki üç alt-çeyreğin merkeze bitişik gözlerine (2-2, 2-3 ve 3-3 gözleri) konur. Hoca, dolu gözün bulunduğu alt-çeyreğe konmaması gereken yeri bir ünlemle işaretledi: oraya karo konursa o parçada iki göz boş kalır ve L karo sığmaz (ekrandan, 00:25:00).
3. Aynı işlem öteki çeyreklerde de yapılır. Her çeyreğin merkezine, o çeyrekteki dolu gözün bulunmadığı üç alt-çeyreğe birer göz düşecek şekilde bir karo konur.
4. **En küçük parça:** Bölme $2\times2$ parçalara indiğinde her parçada bir göz zaten doludur (ya baştan dolu verilmiştir ya da üst adımda konan bir karonun parçasıdır). Geriye kalan üç göz tek bir şekilde L karo ile kapatılabilir; başka şansı yoktur.

Bu şekilde parçalar boyanarak bütün pano döşenir. Hoca, yapılan tek şeyin problem uzayını bölmek olduğunu vurguladı. Merge sort'ta da dizi ortadan ikiye, en son bölünebilecek noktaya kadar rekürsif olarak bölünmüş, sonra parçalar birleştirilerek sonuç oluşturulmuştu. Burada da aynı şey olur. Bulmacanın üç kareli L dışında başka karo şekilleriyle (örneğin üçlü yatay ya da dikey) çeşitleri de vardır.

### 4.3 Karonun yönü nasıl seçilir?

**Soru:** Karoyu yerleştirirken yön değişince sistem bozuluyor; yöne nasıl karar verdik? Örneğin sağ üst çeyrekte ilk kutu altta dururken sistem bozuluyordu. **Cevap:** Hoca tahtaya dönüp bütün bölme çizgilerini çizdi ve her alt parçanın orta noktasını işaretledi. En büyük ölçekte dolu göz merkezdeki dörtlüğün içinde olmadığı için ilk karo herhangi bir yönde konabilir. Sonraki her adımda ise karo, o alt parçada dolu olan gözün bulunduğu dörtlüğe değmeyecek şekilde konmalıdır. Dolu gözün bulunduğu yere karo konursa sıkıntı çıkar; o zaman dolu olan dışındaki öteki gözler doldurulur. Hoca, daha önce bu noktayı atlamış olabileceğini belirtti. Problemin anahtarı tek gözün dolu olmasıdır: dolu göz bilindiği için karonun nereye konamayacağı hemen görülür ve yerleştirme buna göre yapılır.

### 4.4 Başka yöntemlerle çözülebilir mi?

**Soru:** Bu problemi başka bir yöntemle, örneğin kaba kuvvetle çözebilir miydik? **Cevap:** Öğrenciler çözülebileceğini ama çok deneme gerekeceğini, silip başa dönmek gerekeceğini söyledi. Hoca da aynı görüşteydi: sürekli körlemesine "şu L ile mi başlasam, şöyle mi yapsam" diye bütün kombinasyonları denemek gerekir. Çözülür ama makul bir sürede çözülmez, karmaşıklık çok yüksek olur.

Hoca açgözlü bir yaklaşımı da düşündü. Her adımda en iyisini yapmak için dolu gözün çevresinde, karonun taşmayacağı olası yerleşimlerden en iyisi seçilebilir. Ama bundan sonrası yine ucu açık bir problem olur: yukarıda, solda, aşağıda kaç kutu kaldığına bakıp "şöyle doldurursam burası boş kalır" diye çok daha fazla kontrol yapmak gerekir. Bir çözüm getirilebilir, ama hiçbiri bu problem için böl ve yönet kadar etkili değildir.

## 5. Quick sort: tarihçe ve temel fikir

Dersin asıl konusu quick sort'tur. Slayttaki bilgiler (ekrandan, 00:40:00):

- 1959'da Charles Antony Richard Hoare tarafından tasarlanmıştır, 1961'de yayımlanmıştır.
- Merge sort algoritması elemanları dizideki pozisyonlarına göre bölüyordu.
- QuickSort ise elemanları değerlerine göre bölerek yönetir. Ortadan değil, değere göre bölüm yaratırız.
- Diziden bir elemanı pivot olarak seç.
- Diziyi pivottan küçükler ve büyükler olarak iki bölüme ayır (partitioning).
- Rekürsif olarak bölümleri partitioning işleminden geçir.

Hoca, Hoare'nin bilgisayar bilimlerine katkılarından dolayı "Sir" unvanı aldığını, Turing Ödülü ve Von Neumann ödülü gibi ödülleri olduğunu da anlattı.

Merge sort arama uzayını konumlara göre böler: önce $n/2$, sonra $n/4$, $n/8$ diye indisler üzerinden bire kadar iner. Quick sort ise "indislere göre bölmek yerine dizinin elemanlarının değerlerine baksam ve bölümlemeyi bu değerlere göre yapsam" diye düşünür. Bu durumda alt parçalar sabit boyutta olmak zorunda değildir; yalnız "bu değerden küçükler" ve "bu değerden büyükler" diye ayrılır. Bölümlerin boyutları dinamiktir ve birbirinden çok farklı olabilir: bir tarafta iki sayı, öbür tarafta 8-10 sayı kalabilir.

> **Hocanın vurgusu:** Değere göre bölmek quick sort'un çok akıllıca (clever) bir yanıdır, ama aynı zamanda zayıf karnıdır: kötü durum (worst case) senaryosunu çok kolay yaratabilir. Çünkü elemanları "şu değerden küçükler ve büyükler" diye bölmek için o bölme değerini bir şekilde seçmek gerekir.

Seçilen bu ayırma değerine **pivot** denir. Dizi, pivottan küçük olanlar bir tarafa, büyük olanlar öbür tarafa geçecek şekilde iki parçaya ayrılır; bu işleme **partitioning** (bölümleme) denir. Pivot bu iki parçanın arasına konduğunda bir tarafındakilerin hepsi ondan küçük, öbür tarafındakilerin hepsi büyüktür. Pivot "ben yerimi buldum" diyebilir: sıralı dizideki kesin yeri burasıdır.

Sonra sol ve sağ parçalar rekürsif olarak gezilir. Her parçada yine bir pivot seçilip bölümleme yapılır. Bu işlem bütün parçalarda bir eleman kalana kadar tekrarlanırsa, her pivotun solundakiler küçük, sağındakiler büyük olacağı için bütün dizi sıralanmış olur.

Bölümlemenin hedefi şöyle ifade edilir: pivot değeri $x$, dizide $j$ indisine taşındığında, $A[l..j-1]$ aralığında $A[j]$'den büyük eleman kalmaz ve $A[j+1..r]$ aralığında $A[j]$'den küçük eleman kalmaz.

## 6. Değere göre bölme: ilk örnek

Hoca, bölümleme yönteminin ayrıntısına girmeden önce mantığı bir sayısal örnekle gösterdi. Her adımda ortadaki eleman pivot seçildi. Slayttaki adımlar (ekrandan, 00:45:00):

```text
4 10 8 7 [6] 5 3 12 14 2          (pivot: 6)
[4 5 3 2] 6 [10 8 7 12 14]        sol: hepsi daha küçük, sağ: hepsi daha büyük
4 3 2 5 6                         (sol parçada pivot 5)
2 3 4 5 6                         (pivot 3; 2 sola, 4 sağa)
2 3 4 5 6
10 8 7 12 14                      (sağ parçada pivot 7)
7 10 8 12 14
7 10 8 12 14                      (pivot 8)
7 8 10 12 14                      (pivot 10)
7 8 10 12 14                      (pivot 12)
7 8 10 12 14
2 3 4 5 6 7 8 10 12 14            sonuç
```

Adım adım:

1. **Pivot 6:** Solunda 4, 10, 8, 7; sağında 5, 3, 12, 14, 2 vardır. Her iki tarafta hem küçük hem büyük değerler var. Yer değiştirmeler sonunda 6'nın solunda bütün küçükler (4, 5, 3, 2; turuncu), sağında bütün büyükler (10, 8, 7, 12, 14; yeşil) toplanır. 6'nın sıralı dizideki yeri artık kesindir.
2. **Sol parça 4 5 3 2, pivot 5:** 4, 3, 2 hepsi 5'ten küçük, büyük eleman yok. 5 en sağa gider ve yerini bulur.
3. **4 3 2, pivot 3:** 2 sola, 4 sağa geçer: 2 3 4. Sol ve sağda tek eleman kalır; tek eleman zaten sıralıdır. Böylece sol taraf 2 3 4 5 6 olarak garanti edilir.
4. **Sağ parça 10 8 7 12 14, pivot 7:** 7'den küçük eleman olmadığı için 7 en sola gider.
5. **10 8 12 14, pivot 8:** 10, 8'den büyük olduğu için yer değiştirir; 8 yerini bulur.
6. **10 12 14, pivot 10:** 12 ve 14 büyüktür, 10 yerini bulur. **12 14, pivot 12:** solu yok, sağında büyük var; 12 yerini bulur. 14 tek elemandır.

Sonuç 2 3 4 5 6 7 8 10 12 14'tür. Çağrı sırası rekürsiyon ağacındaki gibidir: önce pivottan küçükler bitirilir, sonra büyükler.

## 7. Quick sort algoritması ve Hoare bölümlemesi

### 7.1 Quick sort sözde kodu

Slayttaki sözde kod (ekrandan, 00:50:00):

```text
ALGORITHM Quicksort(A[l..r])
// Sorts a subarray by quicksort
// Input: Subarray of array A[0..n-1], defined by its left and right indices l and r
// Output: Subarray A[l..r] sorted in nondecreasing order
if l < r
    s <- Partition(A[l..r])   // s is a split position
    Quicksort(A[l..s-1])
    Quicksort(A[s+1..r])
```

İlk çağrı $0$'dan $n-1$'e kadar yapılır. Sol indis sağdan küçük olduğu sürece (dizide ellenmemiş yer kaldıkça) önce bölümleme yapılır. Bölümleme bir indis $s$ döndürür. Sonra $l$'den $s-1$'e kadar olan kısım, ardından $s+1$'den $r$'ye kadar olan kısım quick sort'a sokulur. Böylece algoritma önce solun solunu, sonra solun sağını, sonra sağın solunu ve sağın sağını bitirir; bunu rekürsif çağrı yığınıyla (call stack) yapar.

Hoca, quick sort'un kendisinde zor bir şey olmadığını, asıl işin bölümlemede (partition) olduğunu söyledi. Böl ve yönet açısından bakınca bölme (divide) işlemi basittir; asıl "conquer" işi bölümlemedir.

### 7.2 Pivot seçimi ve iki yönlü tarama

Pivotun nasıl seçileceği konusunda pek çok yayın ve strateji vardır. En basiti, parçanın ilk elemanını pivot almaktır. Slayttaki anlatım (ekrandan, 00:55:00):

- Soldan sağa tarama ile ($i$), pivottan **büyük** eleman bulana kadar ilerleriz.
- Sağdan sola tarama ile ($j$), pivottan **küçük** eleman bulana kadar ilerleriz.
- İkisini de bulunca yerlerini değiştirip (swap) aramaya devam ederiz.

Slayttaki şema şöyledir:

```text
| p | hepsi <= p | >= p (i burada durdu) | ... incelenmemiş ... | <= p (j burada durdu) | hepsi >= p |
```

Mantık şudur: pivot, kendini arada bir $j$ konumuna yerleştirmeye çalışır. $i$ soldan "benden büyük müsün?" diye bakarak ilerler ve büyük bir eleman bulunca durur. $j$ sağdan "benden küçük müsün?" diye bakarak gelir ve küçük bir eleman bulunca durur. Bu bir çatışmadır: sağ tarafta küçük, sol tarafta büyük bir eleman durmaktadır, yani ikisi de olmamaları gereken bölümdedir. Yerleri değiştirilir. Bir takastan sonra durulmaz; taranmamış parçalar kaldığı için $i$ ve $j$ ilerlemeye devam eder ve yeni çatışan çiftler bulundukça takas yapılır.

Slayttaki devamı (ekrandan, 01:00:00):

- Soldan sağa ve sağdan sola taramalar kesiştiğinde ($i > j$ olduğunda) pivotu yerine taşırız; solundakiler küçük, sağındakiler büyük bölümleri oluşturur.
- Pivot noktamızda $s = i = j$ olduğunda bölümler tamamdır. Şimdi onları (rekürsif olarak) partitioning işlemine tabi tutarız.

Yani indisler birbirini geçtiğinde $j$, pivotun yerleşmesi gereken nihai konumdur. Pivot buraya taşınır. Önceki takaslar sayesinde solundaki bölümde her şey pivottan küçük (turuncu alan), sağındaki bölümde her şey büyüktür (yeşil alan).

### 7.3 Hoare bölümlemesinin sözde kodu

Hoca bu sözde kodu aradan önce gösterip incelemeyi öğrencilere bıraktı (ekrandan, 01:10:00):

```text
ALGORITHM HoarePartition(A[l..r])
// Partitions a subarray by Hoare's algorithm, using the first element as a pivot
// Input: Subarray of array A[0..n-1], defined by its left and right indices l and r (l<r)
// Output: Partition of A[l..r], with the split position returned as this function's value
p <- A[l]
i <- l;  j <- r + 1
repeat
    repeat i <- i + 1 until A[i] >= p
    repeat j <- j - 1 until A[j] <= p
    swap(A[i], A[j])
until i >= j
swap(A[i], A[j])   // undo last swap when i >= j
swap(A[l], A[j])
return j
```

$i$ soldan ($l$), $j$ sağdan ($r+1$) başlar. $i$, pivottan büyük ya da eşit bir değer bulana kadar ilerler; $j$, küçük ya da eşit bir değer bulana kadar azalır. Bulunduğunda takas yapılır. Bu, $i \ge j$ olana kadar ("çakıştım, geçtim") tekrarlanır. Döngünün son turunda indisler geçtikten sonra da bir takas yapılmış olur; bu fazladan takas geri alınır. Son olarak $A[l]$'deki pivot $A[j]$ ile değiştirilir ve $j$ döndürülür. Pivot artık tam yerindedir.

> **Ek bilgi (derste anlatılmadı):** Bu sözde kodda `repeat i <- i + 1 until A[i] >= p` döngüsü, pivot parçanın en büyük elemanıysa dizinin sonunu aşabilir. Kaynak kitaplarda bu, $i$ için bir sınır denetimi eklenerek ya da dizinin sonuna bir "gözcü" (sentinel) değer konarak önlenir.

### 7.4 Hoare bölümlemesi: adım adım örnek

Dizi: `5 3 1 9 8 2 4 7` (indisler 0-7). Pivot ilk eleman, yani 5'tir. Slayttaki adımlar (ekrandan, 01:15:00):

```text
indis:  0 1 2 3 4 5 6 7
        5 3 1 9 8 2 4 7     (repeat .. until i, j)   i=3 (9), j=6 (4)
        5 3 1 9 8 2 4 7     (swap)
        5 3 1 4 8 2 9 7     (repeat .. until i, j)   i=4 (8), j=5 (2)
        5 3 1 4 8 2 9 7     (swap)
        5 3 1 4 2 8 9 7                              j=4, i=5 (kesişti)
        5 3 1 4 2 8 9 7     (exchange)
        2 3 1 4 5 8 9 7     5 yerini buldu
```

1. $i$ ilerler: 3 ve 1, 5'ten küçüktür, geçilir. 9 büyüktür; $i$ 3. indiste durur.
2. $j$ azalır: 7 büyüktür, sorun yok. 4, 5'ten küçüktür; $j$ 6. indiste durur. 9 ile 4 takas edilir: `5 3 1 4 8 2 9 7`.
3. $i$ ilerler: 8, 5'ten büyüktür; $i$ 4. indiste durur. $j$ azalır: 2, 5'ten küçüktür; $j$ 5. indiste durur. 8 ile 2 takas edilir: `5 3 1 4 2 8 9 7`.
4. $i$ ilerler ve 8'de (5. indis) durur; $j$ azalır ve 2'de (4. indis) durur. Artık $i \ge j$'dir, indisler kesişmiştir. $j = 4$, pivotun nihai yeridir.
5. Exchange: $j$'deki eleman 2, pivotun yerine; pivot 5, $j$'ye geçer: `2 3 1 4 5 8 9 7`. 5'in solundakilerin hepsi (2 3 1 4) küçük, sağındakilerin hepsi (8 9 7) büyüktür.

**Sol parça** `2 3 1 4` (indis 0-3), pivot 2 (ekrandan, 01:20:00):

```text
indis:  0 1 2 3
        2 3 1 4     (repeat until...)   i=1 (3), j=2 (1)
        2 3 1 4     (swap)
        2 1 3 4                         j=1, i=2 (kesişti)
        2 1 3 4     (Exchange)
        1 2 3 4     2 yerini buldu
```

$i$, 3'ü bulur (2'den büyük, yanlış yerde). $j$ önce 4'ü geçer, sonra 1'i bulur (2'den küçük). 3 ile 1 takas edilir. Sonra $i$ 3'te, $j$ 1'de durur; $i \ge j$ olduğu için takas yapılmaz, $j$ pivotun yeridir. 2 ile 1 değiştirilir: `1 2 3 4`. Sol tarafta tek eleman (1) kalır; zaten sıralıdır. Sağda `3 4` kalır: pivot 3'tür, $i$ 4'te durur, ama ikinci adımda $i \ge j$ olduğundan takas istenmez, 3 yerinde kalır. Son olarak 4 tek elemandır ve sıralıdır. Böylece `1 2 3 4 5` yerlerini bulmuştur.

**Sağ parça** `8 9 7` (indis 5-7), pivot 8 (ekrandan, 01:25:00):

```text
indis:  5 6 7
        8 9 7       i=6 (9), j=7 (7)   (swap)
        8 7 9       j=6, i=7           (Exchange)
        7 8 9       8 yerini buldu
```

$i$ 9'u (8'den büyük), $j$ 7'yi (8'den küçük) bulur ve takas edilir. Sonra indisler kesişir ve pivot 8, $j$ konumuna (6. indis) yerleşir: `7 8 9`. Solundaki 7 ve sağındaki 9 tek elemandır, sıralıdır. Sonuç: `1 2 3 4 5 7 8 9`.

Hoca, 1959-60 yıllarında birinin dizileri bu şekilde bölüp takaslarla sıralamayı düşünmesinin gerçekten güzel bir yöntem olduğunu söyledi.

## 8. Küçük bölümlerde insertion sort

Bir öğrencinin sohbetten gelen yorumu üzerine hoca, quick sort'ta çok fazla takas ve karşılaştırma yapıldığına, soldan sağa ve sağdan sola yürüme işlemleri olduğuna dikkat çekti.

<!-- BELİRSİZ: Öğrencinin sorusunun tam metni altyazıda yok; yalnız hocanın cevabından anlaşılıyor. -->

Özellikle $n = 10$ ya da $15$ civarının altındaki boyutlarda quick sort aslında çok maliyetlidir. Hocanın aktardığı, deneylerle de desteklenen öneri şudur: Milyonluk, milyarlık ya da 100 binlik çok büyük diziler sıralanırken quick sort, bölüm boyutları 10-15 (ya da 20) olana kadar çalıştırılır. Sonra her bölüm kendi içinde insertion sort ile sıralanır. Neden insertion sort? Küçükler sola, büyükler sağa atandığı için bölümler kendi içinde sıralı hale çok yaklaşmıştır, bazıları belki zaten sıralıdır. Insertion sort neredeyse sıralı dizilerde çok hızlıdır.

Hoca, kodu her adımda yazdırarak (print) farklı girdilerde denemeyi önerdi. Böylece küçük parçalarda "sürekli böl, değiştirmeye çalış" mantığının iyi çalışmadığı, aslında çok az şeyin yer değiştirdiği ve pek çok işlemin boşuna yapıldığı görülür. Literatürdeki genel yaklaşım, iki ya da üç yollu (three-way) bölümlemeli quick sort'u çalıştırıp 10-15 boyutundaki küçük parçaları insertion sort ile sıralamaktır.

> **Ek bilgi (derste anlatılmadı):** Üç yollu (three-way) bölümlemede dizi pivottan küçükler, pivota eşitler ve pivottan büyükler olarak üç parçaya ayrılır. Eşit anahtarı çok olan dizilerde eşit elemanlar bir kez yerine oturduğu için tekrar tekrar işlenmez.

## 9. Rekürsif çağrı ağacı

Her adımda Partition($l$, $r$) nihai $s$ konumunu bulur; ardından $l$'den $s-1$'e ve $s+1$'den $r$'ye kadar quick sort tekrar çağrılır. Bu çağrılar bir rekürsif ağaç oluşturur. Hoare örneğinin (`5 3 1 9 8 2 4 7`) çağrı ağacı slaytta şöyledir (ekrandan, 01:30:00):

```text
                    (l=0, r=7, s=4)
                   /               \
       (l=0, r=3, s=1)          (l=5, r=7, s=6)
        /          \               /         \
 (l=0, r=0)  (l=2, r=3, s=2)  (l=5, r=5)  (l=7, r=7)
               /        \
         (l=2, r=1)  (l=3, r=3)
```

Hoca çağrı sırasını numaralandırdı:

1. $l=0$, $r=7$: bölme noktası $s=4$.
2. Sola gidilir, $l=0$, $r=3$: bölme noktası $s=1$.
3. $l=0$, $r=0$: tek eleman, zaten sıralı; geri dönülür.
4. $s+1$'den $r$'ye, yani $l=2$, $r=3$: bölme noktası $s=2$.
5. $l=2$, $r=1$: aralık ters, boş; bitti. Sonra $l=3$, $r=3$: tek eleman. Geri dönülür ve sol taraf ($0$-$3$) tamamlanır.
6. Sağ taraf, $l=5$, $r=7$: bölme noktası $s=6$.
7. $l=5$, $r=5$: tek eleman.
8. $l=7$, $r=7$: tek eleman; geri dönülür.

Yaprak düğümlerde hiçbir işlem yapılmadan geri dönülür.

## 10. Quick sort rekürsiyonsuz yazılabilir mi?

**Soru:** Quick sort'u rekürsif (öz yinelemeli) bir yöntem kullanmadan gerçekleştirebilir miyiz? **Cevap:** Öğrencilerden farklı öneriler geldi:

- Bir öğrenci while ya da for döngüsüyle yapılmasına bir engel görmediğini söyledi. Hoca, döngü türünün önemli olmadığını, asıl sorunun döngü içinde ne yapılacağı olduğunu belirtti.
- Bir öğrenci dışarıda bir struct ya da sınıf (nesne) oluşturup $l$, $r$, $s$ değerlerini orada tutarak ve değiştirerek ilerlemeyi önerdi.
- Hoca bir ipucu verdi: Rekürsif bir fonksiyon çağrıldığında derleyici fonksiyon çağrılarını nereye basıyordu?
- Bir öğrenci kuyruk önerdi; sohbetten bir başka öğrenci yığın (stack) yazdı. Hoca, yığın ile çözülebileceğini söyledi.
- Bir öğrenci, mümkün olsa da quick sort'un en doğal kullanımının rekürsif olduğunu belirtti. Hoca da rekürsif olmanın asıl güzelliğinin bölmeyi ve her küçük parçada daha basit bir problemi çözmeyi sağlaması olduğunu kabul etti.

Hocanın özeti şudur: Evet, rekürsiyon kullanmadan da yapılabilir. Rekürsiyonda derleyicinin yarattığı çağrı yığınını (function call stack) elle kendimiz oluştururuz. $l$, $r$ ve $s$ değerleri oluşma sırasıyla bir yığına itilir (push), sonra sırayla çekilerek (pop) bölümleme işlemine devam edilir. Çağrı ağacında 1'den 8'e kadar numaralanan dallanma bu şekilde aynen elde edilir. Yığın, derleyicinin rekürsif fonksiyonları çağırırken zaten kullanmak zorunda olduğu yapıdır.

Hoca, dizi boyutuna göre çağrı ağacının ve arkasındaki çağrı yığınının boyutunu (kaç elemanlı yığın tutulması gerektiğini) çizdirip incelemeyi önerdi. Kaç kez dallanıldığı, kaç fonksiyon çağrısı olduğu yazdırılırsa konular daha iyi anlaşılır.

> **Ders sonrası not:** Hoca çağrı yığınının "eksponansiyele yakın şekilde büyüdüğünü" söyledi. Quick sort'ta çağrı yığınının derinliği dengeli bölünmelerde yaklaşık $\log_2 n$, en kötü durumda $n$ mertebesindedir; yani yığın boyutu üstel değil, en çok doğrusal büyür. Üstel olarak büyüyen, naif rekürsif Fibonacci gibi algoritmalardaki toplam çağrı sayısıdır.

**Soru:** Bir öğrenci rekürsif konusunu bazen kafasında oturtamadığını, unutmamak için nasıl çalışabileceğini sordu. **Cevap:** Hoca rekürsiyonun her zaman iyi olmadığını, bunun bir ödünleşim (trade-off) olduğunu anlattı: kodlama kolaylığı mı, yoksa bellek (space) verimliliği mi? En güzel örnek Fibonacci sayılarıdır. `return fibonacci(n-1) + fibonacci(n-2)` diye yazmak kolaydır, ama karmaşıklık $2^n$ mertebesine gider. Dinamik programlamayla ise $n$ mertebesinde çözülür.

> **Hocanın vurgusu:** Rekürsiyon çok etkili bir yöntemdir, ama her zaman en iyisi değildir. Özellikle bellek karmaşıklığı önemliyse, algoritmayı tasarlarken durup tekrar düşünmek gerekir.

## 11. Son elemanı pivot alan bölümleme

Hoca, pivotun ilk eleman olmak zorunda olmadığını, son elemanın da seçilebileceğini söyledi ("ben ters bir adamım, pivotu son eleman olarak da seçebilirim"). Bunun iki yolu vardır: ilk eleman pivot yaklaşımının ayna görüntüsünü uygulamak (bu durumda hiçbir şey değişmez) ya da iki indisi de baştan başlatmak. Slaytta ikinci yol gösterildi (ekrandan, 01:40:00):

```text
QuickSort(A, p, r)
if (p < r)
    q = Partition(A, p, r)
    QuickSort(A, p, q-1)
    QuickSort(A, q+1, r)

Partition(A, p, r)
v = A[r]
i = p-1
for j = p to r-1
    if A[j] <= x
        i = i+1
        A[i] <-> A[j]
A[i+1] <-> A[r]
return i+1
```

> **Ders sonrası not:** Slayttaki bölümleme kodunda pivot `v = A[r]` diye tanımlanıyor, ama karşılaştırmada `x` kullanılıyor. İkisi aynı değişkendir; doğrusu `if A[j] <= v` (ya da baştan `x = A[r]`) yazmaktır.

$i$ en soldan bir önce ($p-1$), $j$ en soldan başlar. Her adımda $j$ ilerletilir. İki indis sayesinde şu garanti edilir: $i$'nin solundakiler (dahil) pivottan küçük ya da eşittir, $i$ ile $j$ arasındakiler büyüktür, $j$'den pivota kadar olan kısma henüz bakılmamıştır. Döngü bitince en sondaki pivot $i+1$ konumuna konur ve "sen burada olmalısın" denir.

### 11.1 Adım adım örnek

Bu örnek ders kitabından alınmıştır. Dizi `8 1 6 4 0 3 9 5`, pivot son eleman 5'tir. Slayttaki bölgeler (ekrandan, 01:45:00):

- $A[r]$: pivot
- $A[j..r-1]$: henüz incelenmedi
- $A[i+1..j-1]$: pivottan büyük olduğu biliniyor (yeşil bölge)
- $A[p..i]$: pivottan küçük ya da eşit olduğu biliniyor (turuncu bölge)

```text
8 1 6 4 0 3 9 | 5     başlangıç: i = p-1, j = p
8 1 6 4 0 3 9 | 5     8 > 5: j ilerler (8 yeşil bölgede)
1 8 6 4 0 3 9 | 5     1 <= 5: i++, 1 ile 8 takas
1 8 6 4 0 3 9 | 5     6 > 5: j ilerler (8 6 yeşil)
1 4 6 8 0 3 9 | 5     4 <= 5: i++, 8 ile 4 takas
1 4 0 8 6 3 9 | 5     0 <= 5: i++, 6 ile 0 takas
1 4 0 3 6 8 9 | 5     3 <= 5: i++, 8 ile 3 takas
1 4 0 3 6 8 9 | 5     9 > 5: j ilerler, döngü biter
1 4 0 3 5 8 9 6       A[i+1] (6) ile A[r] (5) takas
```

İlk turda turuncu bölge `1 4 0 3`, yeşil bölge `6 8 9` olur. Algoritma pivotu $i+1$'e koyar, yani 5 ile 6 takas edilir. 5 yerini bulmuştur: solu küçükler, sağı büyüklerdir.

Hoca, kalan adımları öncekiler gibi öğrencilere bıraktı ve kabaca şunu söyledi: Sol tarafta (`1 4 0 3`) 3 pivot seçilir; 1 küçük, 4 büyük, 0 küçük olduğu için takaslardan sonra 3 yerine oturur. `0 1` parçası tek elemanlara inince sıralanır. Sağ tarafta (`8 9 6`) 6 pivot seçilir ve `6 9 8` olur, sonra 8 ile 9 da yer değiştirir. Sonuç `0 1 3 4 5 6 8 9` dizisidir. Kalan adımlar Örnek Sorular bölümünde tamamlanmıştır.

## 12. Pivot seçimi ve karmaşıklık

**Soru:** Madem ilk ya da son eleman seçilebiliyor, rastgele bir eleman pivot seçilemez mi? **Cevap:** Hoca, bu sorunun aslında doğru yaklaşım olduğunu söyledi. Quick sort'u gerçekten "quick" yapan, $n \log n$ mertebesinde kalmasını sağlayan şey, pivotun rastgele atanmasıdır. Gerçek uygulamalarda pivot seçimi rastgeleleştirilir. Bu, kötü duruma düşmemek için yapılan bir hiledir (trick).

Pivot hep ilk eleman gibi sabit bir konumdan seçilirse, öyle bir dizi verilebilir ki her seferinde bütün işlemleri yapmak gerekir ve $n^2$ mertebesine kadar çıkılır. Yani kağıt üzerinde sabit pivotlu quick sort'un kötü durumu $n^2$'dir. Pivot rastgele seçilirse, kötü durumu oluşturan girdi düzeni bozulur.

$n \log n$'in nereden geldiğine gelince: çağrı yığınında bir ağaç yapısı oluşur ve bu ağacın derinliği $\log n$ mertebesindedir. Her düzeyde toplam $n$ mertebesinde işlem yapıldığı için kabaca $n \log n$ elde edilir. Hoca analizin ayrıntısına girmedi ve kabaca quick sort'un karmaşıklığının $n \log n$ olduğunu bilmenin yeterli olduğunu söyledi.

> **Ders sonrası not:** Hoca rastgele pivotla $n \log n$'in "garanti" edildiğini söyledi. Doğrusu, rastgele pivotla **beklenen** (ortalama) çalışma süresinin $O(n \log n)$ olmasıdır. Kötü durum çok düşük bir olasılıkla da olsa yine $O(n^2)$'dir. Ayrıca kötü durumun nedeni takas sayısı değil, bölümlerin çok dengesiz olmasıdır; örneğin sıralı bir dizide hep ilk eleman pivot seçilirse her adımda bir bölüm boş kalır.

## 13. Quick sort'un C kodu

Hoca öğrencilerin isteği üzerine bir C kodu yazdığını, bu kodun son elemanı pivot aldığını ve ilk anlatılan iki uçtan taramalı sözde koda daha yakın olduğunu söyledi. Slayttaki kod (ekrandan, 01:50:00):

```c
#define exch(A, B) {int t=A; A=B, B=t;}

int partition(int a[], int l, int r){
        int i = l-1, j = r, v = a[r];
        for(;;){
                while(a[++i]<v);
                while(v<a[--j]) if(j==l) break;
                if (i>=j) break;
                exch(a[i],a[j]);
        }
        exch(a[i],a[r]);
        return i;
}

void quicksort(int a[], int l, int r){
        int i;
        if (r<l) return;
        i = partition(a, l, r);
        quicksort(a, l, i-1);
        quicksort(a, i+1, r);
}

int main(){
   int a[] = {8,1,6,4,0,3,9,5};
   int n = sizeof a / sizeof *a;
   quicksort(a,0,n-1);
   return 0;
}
```

- **main (driver):** Bir dizi tanımlanır, boyutu $n$ olarak hesaplanır ve quick sort $0$'dan $n-1$'e kadar çağrılır. Kodda yazdırma yoktur; ara adımları görmek için öğrencilerin print eklemesi önerildi.
- **quicksort:** Diziyi ve sol, sağ sınırları alır. Bölme noktası için bir `i` değişkeni tutulur. `r < l` ise iş bitmiştir. Değilse `partition` çağrılır; dönen `i` pivotun kesin yeridir. Sonra `l`'den `i-1`'e ve `i+1`'den `r`'ye kadar olan kısımlar rekürsif olarak sıralanır.
- **partition:** `i` soldan bir önce (`l-1`), `j` sağdan (`r`) başlar; pivot `v`, en sağdaki eleman `a[r]`'dir. Sonsuz döngü (`for(;;)`) `break` ile kırılır. Önce `i` arttırılarak pivottan büyük ya da eşit bir değer bulunana kadar soldan sağa taranır. Sonra `j` azaltılarak pivottan küçük ya da eşit bir değer bulunana kadar sağdan sola taranır; `j == l` olursa en başa gelinmiştir ve durulur. `i >= j` ise indisler geçmiştir, döngüden çıkılır. Bunlar olmadıysa takas yapılır. Döngüden sonra pivot `a[r]`, bulunan `i` konumuyla değiştirilir ve `i` döndürülür.
- **exch makrosu:** `temp = a; a = b; b = temp` biçiminde takas yapar.

Hoca, kodu slayta sığsın diye kısa yazdığını, öğrencilerin daha düzgün yazabileceğini, `break` ile döngüden çıkmayı aslında sevmediklerini, ama kodun sözde koda neredeyse birebir karşılık geldiğini söyledi. Ayrıca kodun başına standart başlık dosyasının eklenmesi gerektiğini belirtti.

<!-- BELİRSİZ: Hocanın eklenmesini söylediği satır altyazıda "standart a0 haşı" diye geçiyor; büyük olasılıkla `#include <stdio.h>`. -->

Slaytın sağındaki renkli dizi, her `partition` çağrısından sonraki durumu gösterir (ekrandan, 01:55:00):

```text
8 1 6 4 0 3 9 5     başlangıç, pivot 5
3 1 0 4 5 8 9 6     5 yerinde (indis 4)
3 1 0 4 5 8 9 6     sol parça, pivot 4: hepsi küçük, takas yok, 4 yerinde
0 1 3 4 5 8 9 6     pivot 0: 0 en sola geçti
0 1 3 4 5 8 9 6     "1 3" parçası, pivot 3: yerinde
0 1 3 4 5 8 9 6     1 tek eleman
0 1 3 4 5 6 9 8     sağ parça "8 9 6", pivot 6: 6 yerine geçti
0 1 3 4 5 6 8 9     "9 8", pivot 8: 8 ile 9 yer değiştirdi
0 1 3 4 5 6 8 9     9 tek eleman, sonuç
```

Kod, `#include <stdio.h>` ve her `partition` sonrasında diziyi yazdıran bir satır eklenerek `gcc -Wall` ile derlenip çalıştırıldı (ajan tarafından). Çıktıdaki ara diziler slayttaki satırlarla birebir aynıdır.

## 14. C'de diziyi fonksiyona geçirirken boyut sorunu

Hoca, C'yi ilk kez yazan öğrenciler için önemli bir uyarı yaptı. Bir diziyi, özellikle dinamik bir diziyi fonksiyona parametre olarak geçiriyorsanız ve fonksiyon içinde dizinin boyutuyla ilgili bir şey yapacaksanız, boyutu da parametre olarak gönderin.

Fonksiyona geçirilen dizi aslında yalnız ilk elemanının adresini taşıyan bir işaretçidir (pointer). `main` içinde `sizeof a / sizeof *a` gerçek eleman sayısını verir. Aynı ifade fonksiyonun içinde yazılırsa `sizeof a`, işaretçinin boyutunu verir. 64 bitlik bir sistemde bu $8$ bayttır; `int` $4$ bayt olduğundan $8 / 4 = 2$ bulunur. Yani fonksiyon dizinin yalnız ilk iki elemanıyla çalışır ve program beklenmedik biçimde hatalı davranır. Örneğin bir `print_array` fonksiyonu yazıp diziyi tek başına gönderirseniz diziyi doğru yazdıramazsınız.

> **Hocanın vurgusu:** C'yi ve işaretçileri çok iyi bilmek önemlidir. Fonksiyona dizi geçirmek aslında işaretçi geçirmektir; boyutu `main`'de hesaplayıp mutlaka ayrı bir parametre olarak gönderin.

Dersin sonunda hoca farkı bir kez daha özetledi: merge sort konuma göre, quick sort değere göre bölümleme yapar. Böl ve yönette uzayı konuma göre bölmek zorunlu değildir; değerlere göre dinamik alt parçalar da yaratılabilir. Quick sort'u pivot hep birinci ya da hep son eleman olacak şekilde yazmak kötü durumda $n^2$ verir; rastgele pivotla $n \log n$ mertebesinde çalışır.

## 15. Örnek Sorular

**Soru 1** (derste sözlü, 00:09:27; ekrandan, 00:10:00): Böl ve yönet yöntemiyle substring arama yapılabilir mi? Metni bölebilir miyiz? Örüntüyü bölebilir miyiz?

> **Çözüm:** Metin ortadan bölünürse, bölme noktasının üzerine düşen eşleşmeler iki yarıda da kaçırılır. Bu yüzden birleştirme aşamasında yaklaşık $n/2 - m$ ile $n/2 + m$ arasındaki bölge ayrıca kontrol edilmelidir. Örüntü bölünürse ($P_1$, $P_2$), $P_2$ Boyer-Moore ile aranıp eşleşince $P_1$ kaba kuvvetle denetlenebilir. Big-O mertebesi değişmez ($O(mn)$), ama hocanın aktardığı deneylerde pratikte neredeyse iki kat hızlanma elde edilmiştir.

**Soru 2** (ekrandan, 00:20:00): $2^n \times 2^n$ boyutlarında, yalnız tek bir gözü dolu bir kare pano veriliyor. Üç tane $1\times1$ kareden oluşan L şeklindeki karolar her yöne döndürülebiliyor. Tüm panoyu karolarla kaplayarak döşeyin. (Derste $8\times8$ pano, dolu göz 4. satır 2. sütunda.)

> **Çözüm:** Pano dört çeyreğe bölünür. Merkeze, dolu gözün bulunmadığı üç çeyreğin merkeze bitişik gözlerini kapatan bir L karo konur (derste 4-5, 5-4 ve 5-5 gözleri). Her çeyrekte artık tek bir dolu göz vardır; her çeyrek aynı yöntemle rekürsif olarak çözülür. $2\times2$ parçaya inildiğinde kalan üç göz tek bir L karo ile kapanır. $8\times8$ panoda toplam $63/3 = 21$ karo kullanılır.

**Soru 3** (derste sözlü, 00:32:31): Tromino problemini kaba kuvvetle ya da açgözlü yöntemle çözebilir miydik?

> **Çözüm:** Kaba kuvvetle çözülür, ama bütün yerleşim kombinasyonlarını deneyip yanlış yerleşimde geri dönmek gerekir; makul sürede bitmez. Açgözlü yaklaşımda dolu gözün çevresinde en iyi görünen yerleşim seçilebilir, ama sonraki her adımda çok sayıda kontrol gerekir. Hiçbiri bu problem için böl ve yönet kadar etkili değildir.

**Soru 4** (ekrandan, 00:45:00): `4 10 8 7 6 5 3 12 14 2` dizisini, her parçada ortadaki elemanı pivot seçerek değere göre bölümleme ile sıralayın.

> **Çözüm:** Çözüm 6. bölümde adım adım verildi. Pivot 6 için `4 5 3 2 | 6 | 10 8 7 12 14`; sol parça pivot 5 ve 3 ile `2 3 4 5`; sağ parça pivot 7, 8, 10, 12 ile `7 8 10 12 14`. Sonuç: `2 3 4 5 6 7 8 10 12 14`.

**Soru 5** (ekrandan, 01:15:00): `5 3 1 9 8 2 4 7` dizisini, ilk elemanı pivot alan Hoare bölümlemesiyle quick sort kullanarak sıralayın; her adımda $i$, $j$ konumlarını ve takasları gösterin.

> **Çözüm:** Çözüm 7.4 bölümünde verildi. İlk bölümleme: 9↔4, 8↔2 takasları, sonra pivot exchange ile `2 3 1 4 5 8 9 7` ($s=4$). Sol parça: 3↔1 takası ve exchange ile `1 2 3 4` ($s=1$), sonra `3 4` için $s=2$. Sağ parça: 9↔7 takası ve exchange ile `7 8 9` ($s=6$). Sonuç: `1 2 3 4 5 7 8 9`. Çağrı ağacı 9. bölümdedir.

**Soru 6** (derste sözlü, 01:28:51): Quick sort'u rekürsif bir yöntem kullanmadan gerçekleştirebilir miyiz?

> **Çözüm:** Evet. Derleyicinin rekürsif çağrılarda kullandığı çağrı yığını elle bir yığın (stack) olarak oluşturulur. Bölümlenecek aralıkların sınırları ($l$, $r$) yığına itilir; her adımda bir aralık çekilip bölümlenir ve oluşan alt aralıklar yeniden yığına itilir. Yığın boşalınca dizi sıralanmış olur.

**Soru 7** (ekrandan, 01:45:00): `8 1 6 4 0 3 9 5` dizisini, son elemanı pivot alan bölümlemeyle quick sort kullanarak sıralayın. (Derste yalnız ilk bölümleme gösterildi, kalanı öğrencilere bırakıldı.)

> **Çözüm (derste verilmedi):** İlk bölümleme sonucu `1 4 0 3 5 8 9 6` (pivot 5, indis 4).
>
> - Sol parça `1 4 0 3`, pivot 3: 1 ≤ 3 ($i$ 0'a gelir, takas kendisiyle); 4 > 3; 0 ≤ 3 ($i$ 1'e gelir, 4 ile 0 takas: `1 0 4 3`). Sonda $A[i+1]$=4 ile pivot takas: `1 0 3 4` (3 indis 2'de).
> - `1 0`, pivot 0: 1 > 0, takas yok; sonda 1 ile 0 takas: `0 1`.
> - Sağ parça `8 9 6`, pivot 6: 8 ve 9 büyüktür; sonda 8 ile 6 takas: `6 9 8` (6 indis 5'te).
> - `9 8`, pivot 8: 9 > 8; sonda 9 ile 8 takas: `8 9`.
> - Sonuç: `0 1 3 4 5 6 8 9`. Adımlar python ile doğrulandı.

## Dersin Toparlaması

Bu derste böl ve yönet yaklaşımının hem sınırları hem gücü görüldü. Substring aramada metni bölmek sınır bölgesinde ek kontrol gerektirir. Örüntüyü bölmek ise Big-O'yu değiştirmese de pratikte hızlanma sağlayabilir. Bu örnek, bir problemin böl ve yönete uygun olup olmadığını önceden düşünmenin ve kuramsal mertebenin yanında gerçek girdilerdeki davranışa da bakmanın önemini gösterdi. Tromino bulmacası ise problem uzayını bölerek, kaba kuvvetle makul sürede çözülemeyen bir yerleştirme probleminin çok basit bir rekürsif çözüme dönüştüğünü gösterdi.

Dersin ikinci yarısında quick sort işlendi. Quick sort, merge sort'tan farklı olarak diziyi konuma göre değil pivot değerine göre böler. Bölümleme sonrasında pivot kesin yerine oturur ve kalan parçalar rekürsif olarak sıralanır. İlk elemanı pivot alan Hoare bölümlemesi ve son elemanı pivot alan bölümleme adım adım izlendi; rekürsif çağrı ağacı, açık yığınla rekürsiyonsuz uygulama, küçük bölümlerde insertion sort'a geçiş ve rastgele pivot seçiminin önemi tartışıldı. Bir sonraki derste graflara ve graflarda gezinti yöntemlerine geçileceği, bunların şimdiye kadar görülen pek çok konunun bileşkesi olacağı ve ardından en kısa yol ile en küçük yayılan ağaç konularının işleneceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
