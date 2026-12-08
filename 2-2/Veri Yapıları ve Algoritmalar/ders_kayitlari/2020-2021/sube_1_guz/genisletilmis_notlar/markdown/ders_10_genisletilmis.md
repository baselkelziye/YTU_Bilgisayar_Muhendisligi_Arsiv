# Ders 10 Genişletilmiş Notu: Açgözlü Algoritmalar, Böl ve Yönet ve Merge Sort

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki ödev sorusunun çözüm mantığı
- 2. Açgözlü (greedy) algoritmalar
- 3. Açgözlü algoritma örnekleri
- 4. Bozuk para üstü verme problemi
- 5. Huffman kodlama (tekrar)
- 6. Satranç tahtasında at problemi
- 7. Algoritmik çözüm yaklaşımları
- 8. Böl ve yönet (divide and conquer)
- 9. Top-down merge sort
- 10. Merge sort'un karmaşıklığı
- 11. Bottom-up merge sort
- 12. Örnek Sorular

## 1. Önceki ödev sorusunun çözüm mantığı

Dersin başında bir öğrenci, bir önceki gün verilen ödev sorusunun çözümünü sordu. Soru bir metinde örtüşmeden tekrar eden en uzun alt dizeyi bulmakla ilgiliydi. Hoca kodu yazmadı, yalnız çözüm mantığını anlattı.

<!-- BELİRSİZ: Ödev sorusunun tam metni altyazıda ve karelerde yok; yalnız hocanın sözlü anlattığı çözüm mantığı aktarıldı. -->

Tekrarlar örtüşmediğine göre, $n$ uzunluğundaki bir metinde tekrar eden bir alt dize en fazla $n/2$ uzunluğunda olabilir. Bu yüzden aramaya $n/2$ uzunluğundan başlanır ve uzunluk 1'e doğru azaltılır. Hoca, örtüşme olmadığı için uzunluğun $n/2$, $n/4$ gibi daha hızlı azaltılabileceğini de söyledi. Her uzunluk için alt dizeler, daha önce görülen bir dize arama algoritmasıyla (örneğin Boyer-Moore ya da brute force) metinde aranır. Örtüşmeyen geçişler bir dizide ya da başka bir yapıda sayılır. Sonuç olarak, olası en büyük uzunluktakiler içinde sayısı 1'den büyük olan alt dize döndürülür.

Bir öğrenci ödevdeki örnekte üçlü değil dörtlü bir tekrar olduğunu fark etti. Hoca da kontrol edince örnekte dört karakterlik bir alt dizenin iki kez tekrar ettiğini doğruladı. Hoca, sorunun bir hazır kod sitesindeki benzer bir sorudan farkını da açıkladı. Biyoinformatik çalışmalarında genellikle tam eşleşen alt dize (substring) değil, birbirine yakın alt diziler (subsequence) aranır. Bu ödevde ise birebir eşleşen alt dize aranıyordu.

## 2. Açgözlü (greedy) algoritmalar

"Greedy" kelimesi hırslı, her şeyi "benim olsun" diye toplamaya çalışan kişiler için kullanılan bir sıfattır. Türkçede açgözlü ya da hırslı diye çevrilir. Açgözlü algoritmalar daha önce kısmen görülmüştü, bu derste toplu olarak tekrar ele alındı.

Açgözlü yöntemler genellikle optimizasyon problemlerine uygulanır. Bir problemi çözerken her aşamada yapılabilecek birkaç hamle vardır. Hoca bunu satranca benzetti: bir anda atı da oynayabilirsiniz, fili de. Açgözlü yaklaşım, bu seçeneklerden belli bir ölçüte göre birini seçer, uygular ve bir sonraki adıma geçer. Orada da yine aynı şekilde seçim yapar. Slayttaki tanım şöyledir (ekrandan, 00:30:00):

- Probleme, bir dizi seçimden geçerek parça parça çözüm oluştururlar.
- Bu seçimler şunları sağlamalıdır:
  - **Yapılabilir (feasible):** Yapılamaz bir hamleyi seçmek anlamsızdır.
  - **Yerel en iyi (locally optimal):** Algoritmanın o anki aşamasında eldeki seçeneklerin en iyisi seçilir.
  - **Geri alınamaz (irrevocable):** Adım işletildikten sonra "bunu beğenmedim, geri dönüp şunu yapayım" denemez.
- Bazı problemlerin tüm örnekleri için optimal çözüm sunarlar.
- Çoğu problem için bunu başaramasalar da hızlı yakınsama nedeniyle tercih edilirler.

Seçim geri alınamaz olduğu için açgözlü algoritmanın geleceğe dair bir bilgisi yoktur. Yalnız o andaki seçeneklerin en iyisini seçer. Sonradan bakıldığında "şu üç hamleyi şu sırayla yapsaydım daha iyi sonuca giderdim" denebilir, ama yöntem geri dönmediği için çoğu problemde optimal çözümü yakalayamayabilir. Buna karşılık her adımda en kârlı olanı yaparak sürekli ileri gittiği için çözüme hızlı yakınsar. Optimal ya da optimale yakın bir çözümü kısa sürede verir.

## 3. Açgözlü algoritma örnekleri

Slayttaki örnekler iki gruba ayrılır (ekrandan, 00:35:00).

**Optimal çözüm verdiği problemler:**

- **Bozuk para üstü vermek:** Bir sonraki bölümde ayrıntılı anlatılıyor.
- **Minimum spanning tree (en küçük yayılan ağaç):** İlerleyen haftalarda iki farklı yöntemle, Prim ve Kruskal algoritmalarıyla görülecek. Bunun için önce graflar ve graf gezintileri öğrenilecek.
- **Single-source shortest paths (tek kaynaklı en kısa yol):** Bir kaynaktan hedefe giden en kısa yolu bulma problemi. Dijkstra algoritması da açgözlü çalışır, çünkü her adımda mümkün olan en iyi hamleyi yapar.
- **Basit çizelgeleme problemleri:** İşçi-iş ya da iş-makine eşleştirme gibi problemler.
- **Huffman kodlama:** Veri sıkıştırmada kullanılan bit düzeyinde kodlama.

**Optimale yakın çözüm (yaklaşım) verdiği problemler:** Bunlar genellikle kombinatoryal optimizasyon problemleridir. Bu alan yöneylem araştırmasının konusudur.

- **Gezgin satıcı problemi (traveling salesman):** Bir haritada birbirine bağlı iller, ilçeler ya da müşteriler vardır. Satıcı hepsini en az eforla gezecek şekilde hangi sırayla dolaşmalıdır?
- **Sırt çantası problemi (knapsack):** Her paketin bir ağırlığı ve değeri vardır. Örneğin bir yüzük çok küçük ama çok değerli, 5 kiloluk bir un paketi ağır ama ucuz olabilir. Verilen paketlerle çanta en yüksek değeri verecek şekilde nasıl doldurulmalıdır? Hoca bu problemin polinom zamanda çözülebilen ve çözülemeyen problemlere en güzel örneklerden biri olduğunu söyledi. Problemin tam sürümü NP-complete tiptedir. Açgözlü yaklaşımla optimal olmasa da optimale yakın bir çözüm en azından polinom zamanda bulunabilir.
- Diğer kombinatoryal optimizasyon problemleri.

> **Ek bilgi (derste anlatılmadı):** Sırt çantası probleminin iki yaygın sürümü vardır. Paketlerin bölünebildiği kesirli (fractional) sürümde, değer/ağırlık oranına göre açgözlü seçim optimal sonuç verir. Paketlerin ya tamamen alındığı ya da hiç alınmadığı 0-1 sürümünde ise açgözlü seçim optimumu garanti etmez.

## 4. Bozuk para üstü verme problemi

Slayttaki soru şudur (ekrandan, 00:40:00): Bozuk paralarımız 1 TL, 50 Kr, 25 Kr, 10 Kr, 5 Kr ve 1 Kr olsun. Hoca 1 kuruşun pratikte "var ama yok" olduğunu, teoride var sayılacağını söyledi. 48 kuruş para üstü verilecek.

Senaryo şöyledir: 52 kuruşluk bir alışverişte kasiyere 1 lira verildi ve kasiyer 48 kuruş para üstü verecek. 48 tane 1 kuruş da verilebilir, ama amaç mümkün olan en az sayıda bozuk para vermektir. Marketlerde kasanın altında her bozuk para türü ayrı bir gözde durur. Kasiyer de sezgisel olarak açgözlü davranır.

Açgözlü kural: her adımda kalan miktarı en az yapacak olan bozuk parayı ver. Yani verilebilecek en büyük kupür seçilir. Adım adım:

- 50 Kr verilemez, çünkü 50 > 48 olduğundan kasa cebinden vermiş olur. Verilebilecek en büyük para 25 Kr'dir. **1 tane 25 Kr** verilir, 23 Kr kalır. Problem tek hamlede 48'den 23'e küçülmüş olur.
- 25 Kr yine verilemez. **1 tane 10 Kr** verilir, 13 Kr kalır.
- 5 Kr verilebilir, ama 10 Kr kalanı daha çok azaltır. **1 tane 10 Kr** daha verilir, 3 Kr kalır.
- 5 Kr verilemez. Başka seçenek olmadığı için **3 tane 1 Kr** verilir, kalan 0 olur.

Toplam 6 bozuk para verilir: 25 + 10 + 10 + 1 + 1 + 1 = 48.

Hoca, günümüz Türkiye'sinde 48 kuruş para üstü yerine büyük olasılıkla 50 kuruş verileceğini söyledi. Örnek, sentlerin bile önemli olduğu bir ortam düşünülerek kuruldu.

**Soru:** Elimizde 24 kuruşluk paralar da olsaydı ne olurdu? **Cevap:** Açgözlü yaklaşımda yine önce 25 kuruş verilirdi, çünkü kalanı en çok o düşürür. Sonra 23 kuruş için aynı şekilde devam edilirdi. Geri dönme şansı olsaydı, en yüksek kupür yerine ikinciyi vermek daha iyi olurdu: iki tane 24 kuruşla 48 kuruş iki parayla ödenirdi. Açgözlü yöntem 25 ile başladığı için bu şansı kaçırır.

Hoca, yöntemin burada neden optimal olduğunu da açıkladı. Dünyadaki bozuk paraların çoğu gibi bizim paralarımız da 1, 5, 10, 25 şeklinde katlanarak gider. Bu yapı sayesinde açgözlü seçim en az parayı verir. Arada 24'lük gibi başka değerler olsaydı başka türlü davranmak gerekebilirdi. Avrupa'daki 2 euro cent gibi bir para olsaydı, 3 kuruş kaldığında bir 2'lik ve bir 1'lik vermek, üç tane 1'lik vermekten daha az para demek olurdu.

## 5. Huffman kodlama (tekrar)

Huffman kodlama daha önce öncelik kuyrukları (max heap, min heap) konusunda ayrıntılı işlenmişti. Bu derste açgözlü yöntemin bir örneği olarak hızlıca tekrar edildi.

Elimizde karakterler ve bunların metinde geçme sıklıkları (frekansları) vardır. Slayttaki örnekte 4 harf ve boşluk karakteri vardır, frekansların toplamı 1'dir (ekrandan, 00:45:00):

| Karakter | A | B | C | D | boşluk |
|---|---|---|---|---|---|
| Frekans | 0,35 | 0,1 | 0,2 | 0,2 | 0,15 |
| Kod | 11 | 100 | 00 | 01 | 101 |

Fikir şudur: Çok sık geçen bir karakter (A) kısa bir kodla kodlanırsa kazanç sağlanır. Az geçenler (B 0,1, boşluk 0,15) daha uzun kodlarla kodlanabilir. Ağaç şu adımlarla kurulur:

1. En az geçen iki düğüm birleştirilir: B (0,1) ve boşluk (0,15) birleşip 0,25'lik bir ara düğüm olur.
2. Elde 0,2, 0,2, 0,25 ve 0,35 kalır. En küçük ikisi C (0,2) ve D (0,2) birleşip 0,4'lük bir ara düğüm olur.
3. Elde 0,25, 0,35 ve 0,4 kalır. En küçük ikisi 0,25 ile A (0,35) birleşip 0,6'lık bir düğüm olur.
4. Elde 0,4 ve 0,6 kalır. Bunlar birleşip 1,0'lık kök düğüm olur.

Ağaçta sol dallar 0, sağ dallar 1 ile etiketlenir. Kökten 0-0 diye gidilirse C, 0-1 ile D, 1-1 ile A kodlanır. B ve boşluk üç bitle kodlanır: B = 100, boşluk = 101. En yüksek frekanslı A'nın yanı sıra, frekans dağılımı nedeniyle C ve D de iki bitle kodlanmış olur.

Karakter başına ortalama bit, frekanslarla ağırlıklı ortalama olarak hesaplanır:

$$0{,}35 \cdot 2 + 0{,}1 \cdot 3 + 0{,}2 \cdot 2 + 0{,}2 \cdot 2 + 0{,}15 \cdot 3 = 0{,}7 + 0{,}3 + 0{,}4 + 0{,}4 + 0{,}45 = 2{,}25 \text{ bit}$$

Sabit uzunlukta kodlamada 5 karakter için 2 bit yetmez ($2^2 = 4$). 3 bit gerekir ($2^3 = 8$ karaktere kadar kodlanabilir). Sıkıştırma oranı:

$$\frac{3 - 2{,}25}{3} \cdot 100\% = 25\%$$

Sonuç olarak her adımda en düşük frekanslı iki düğümü bulup toplayarak yeni bir düğüm olarak ağaca ekleyen açgözlü yaklaşım, sabit uzunluklu kodlamaya göre %25 sıkıştırma sağlar. Hoca, A'yı tek bitle kodlamak gibi farklı seçeneklerin denenebileceğini, ama açgözlü yöntemde böyle bir geri dönüş olmadığını söyledi. Huffman'dan daha yüksek sıkıştırma sağlayan başka yaklaşımlar da vardır. Yine de Huffman bu problem için açgözlü olarak optimal bir çözüm üretir.

> **Ders sonrası not:** Hoca açgözlü örnekleri sayarken (00:33:46) Huffman'da "frekansı en yüksek olanlar birleştirilir" dedi. Doğrusu, her adımda frekansı **en düşük** iki düğümün birleştirilmesidir. Hoca örneği anlatırken (00:43:14) bunu doğru söyledi.

## 6. Satranç tahtasında at problemi

Hoca açgözlü düşünmeyi pekiştirmek için bir problem sordu ve beyaz tahtaya çizdi (ekrandan, 00:50:00). Normalde 8 × 8 olan satranç tahtası bu kez $100 \times 100$ boyutundadır. Bir köşede bir at vardır. Atı karşı çapraz köşeye mümkün olan en az hamleyle taşımak isteniyor. Soru "kaç adımda gidilir" değil, "hangi çözüm yöntemiyle gidilir" sorusudur.

At L şeklinde hareket eder. Hedefe doğru ilerlerken yapabileceği iki L hamlesi vardır: iki sağa bir aşağı ya da iki aşağı bir sağa. Sınırlara gelinmedikçe bu iki hamle kullanılabilir. Derste öğrencilerden şu fikirler geldi:

- Bir öğrenci hedefe ulaşmanın 33 ile 50 hamle arasında süreceğini tahmin etti.
- Bir öğrenci bütün olası L hamlelerini bir yerde tutup açgözlü seçmeyi önerdi.
- Bir öğrenci hep aynı L hamlesini bir örüntüyle yapmayı önerdi. Hoca bunun işlemeyeceğini gösterdi: hep aynı L yapılırsa bir eksende 100 adım ilerlerken diğer eksende 50 adımda kalınır ve hedefe varılamaz.
- Bir öğrenci iki L hamlesini dönüşümlü yapmayı önerdi. Hoca bunu iyi bir fikir olarak karşıladı.

Hocanın açgözlü çözümü şudur: Her adımda bulunulan koordinattan, yapılacak hamlenin atı hedefe mümkün olduğunca en çok yaklaştırması gerekir. Başlangıçta at hedeften x ekseninde 100, y ekseninde 100 uzaktadır. İlk hamlede iki seçenek büyük olasılıkla hedefe aynı uzaklığı verir, bu yüzden herhangi biri seçilir. Sonraki adımda iki hamlenin hedefe Öklid uzaklıkları farklılaşmaya başlar ve hangisi daha yakınsa o seçilir. Böylece hamleler kendiliğinden dönüşümlü hale gelir. Formül şudur: o anda hedefe en çok yaklaştıran hamle en iyi hamledir.

**Soru:** Öklid uzaklığı yerine başka bir uzaklık kullanılsa daha hızlı olmaz mı? **Cevap:** Bir öğrenci Manhattan uzaklığıyla hesaplamanın daha hızlı olacağını söyledi. Hoca da xy düzleminde geometrik uzaklık hesaplamanın sonucu değiştirmeyeceğini belirtti.

**Soru:** Tahta 99 × 99 ya da 101 × 101 olsaydı ne olurdu? **Cevap:** Önce atın hedefe gidebildiğinden emin olmak gerekir; çözümü olmayan bir problem sorulmamalıdır. Normal satrançta at birkaç hamle geri gidip tekrar ilerleyerek hedefe ulaşabilir. Açgözlü yöntem ise geri gidemez, bu yüzden problemin bu yaklaşıma uygun olması gerekir.

**Soru:** Geri gitme sayısını en aza indirmeye bakılamaz mı? **Cevap:** Bu yapılabilir, ama o zaman bir hafıza tutmak gerekir. Bu da açgözlü yöntemin doğasına terstir. Açgözlü yöntem hiçbir şey tutmaz, yalnız o anki seçeneklerin en iyisini yapar.

> **Ek bilgi (derste anlatılmadı):** Hedefe en çok yaklaştıran hamleyi seçmek bir sezgisel (heuristic) kuraldır ve büyük olasılıkla her tahta boyutu ve konum için en az hamleyi garanti etmez. Bir at için en az hamle sayısı genellikle genişlik öncelikli arama (BFS) ile kesin olarak bulunur.

## 7. Algoritmik çözüm yaklaşımları

Aradan sonra hoca, şimdiye kadar görülen çözüm yaklaşımlarını özetleyerek böl ve yönete geçti:

- **Brute force:** Hiçbir şeyi sorgulamadan, körlemesine, düz bir şekilde çözüme doğru ilerler. Örnekler: $a^n$ için $a$'yı $n$ kez çarpmak; iç içe iki döngüyle çalışan selection sort ve bubble sort; brute force dize arama. Brute force dize aramada karakterler tek tek karşılaştırılır, uyuşmazlıkta bir kaydırılıp yeniden bakılır.
- **Greedy (açgözlü):** Her adımda o adım için en iyi olan yerel optimum çözümü uygular. Huffman kodlama bunun bir örneğidir.
- **Decrease and conquer:** Bazı kaynaklarda ayrı bir yaklaşım olarak geçer, bazılarında geçmez. Böl ve yönete yakındır. Problem küçültülerek çözülür ve son çözüme doğru ilerlenir. Örnekler:
  - $a^n = a^{n-1} \cdot a$: $a^{n-1}$ elde varsa sonuç tek bir çarpımla bulunur.
  - Insertion sort: Dizinin başında sıralanmış parça büyür, aranan uzay giderek küçülür.
  - Josephus problemi: Dairesel bağlı listeyle çözülmüştü. Halkadaki kişilerden her adımda biri sayılarak çıkarılır. Halka giderek küçülür ve hangi elemanın kalacağı bu şekilde bulunur.
- **Divide and conquer (böl ve yönet):** Bu dersin konusu.

## 8. Böl ve yönet (divide and conquer)

Hoca, "böl ve yönet" ya da "parçala ve hükmet" sözünün gerçek hayattaki karşılığından yola çıktı. Önce bir bütün parçalanır, sonra küçük parçalar tek tek yönetilir. Hepsi yönetilince bütüne de hükmedilmiş olur. Bu yaklaşım algoritmik çözümlere uyarlanınca böl ve yönet yöntemi elde edilir. Slayttaki tanım şöyledir (ekrandan, 01:20:00):

- Problem (genellikle eşit boyutlu) aynı tipte küçük problemlere ayrıştırılır.
- Alt problemler çözülür:
  - Genellikle rekürsif olarak daha küçük problemler haline getirilir.
  - Bölünemeyecek kadar küçük problem bir yöntem ile çözülür.
- Gerektiğinde, alt problemlerin çözümleri bir araya getirilerek orijinal probleme ait nihai çözüm oluşturulur.
- Her zaman brute-force yaklaşımdan daha efektif çözüm olacak diye bir şart yoktur.
- Kolaylıkla paralel hesaplama şeklinde gerçekleştirilebilir.

Alt problemlerin aynı tipte olması önemlidir. Eşitlik farklı şekillerde tanımlanabilir: değere göre ya da boyuta göre. Bu derste ve sonraki derste görülecek merge sort ve quick sort bunun iki farklı yaklaşımını gösterir. Böl ve yönette özyineleme (recursion) sıkça kullanılır, ama zorunlu değildir. Örneğin merge sort'un bir sürümü rekürsif çözülürken, başka bir sürümü (bottom-up) adım adım ilerler.

Bu yaklaşımda çözülmesi gereken iki ayrı problem vardır:

1. Problem nasıl bölünecek?
2. Küçük problemler çözüldükten sonra bu çözümler nasıl bir araya getirilip toplam çözüm oluşturulacak?

> **Hocanın vurgusu:** Böl ve yönet her zaman iyi değildir ve her zaman optimum çözüm sağlamaz. "Brute force'tan kesinlikle daha iyidir" diye bir genelleme yapmak doğru olmaz.

Böl ve yönetin getirdiği en büyük avantaj paralelleştirmenin kolaylaşmasıdır. Problem küçük parçalara ayrılabiliyorsa her alt problem ayrı bir işlemci çekirdeğinde ya da ayrı bir işlemcide çalıştırılabilir. Örneğin 4 çekirdekte problem dörde bölünüp eş zamanlı çalıştırılırsa normalden yaklaşık dört kat hızlı olur. Birleştirme için biraz ek yük (overhead) olacaktır. Bunun için alt problemlerin birbirini beklememesi, bağımsız çözüm üretmesi temel şarttır.

Hoca bu sırada "sofistike" kelimesini kullanmayı sevmediğini söyledi ve öğrencilerden kelimenin kökenine bakmalarını istedi. Bir öğrenci kelimenin "aldatmaca" anlamıyla ilişkili olduğunu, sofistlerin önceleri bilgisini parayla satan kişiler olduğunu, sonradan küçümseyici bir anlam kazandığını aktardı. Hoca bunu, günümüzde bilginin internette kolayca bulunabildiği, önemli olanın bilgiyi kullanmayı bilmek olduğu fikrine bağladı. Bir yaklaşımı bir probleme uyarlamak, bir veriyi doğru veri yapısında tutmak gibi düşünceleri birleştirmek asıl beceridir.

## 9. Top-down merge sort

### 9.1 Fikir

Merge sort, böl ve yönet yaklaşımını anlatmak için çok uygun bir yöntemdir. Sıralama en temel problemlerden biridir. Örneğin 16 ya da 32 çekirdekli bir işlemcide dizi 32'ye bölünüp parçalar ayrı ayrı sıralanır, sonra birleştirilirse sıralama neredeyse 30 kat hızlanabilir. Bölme ve toparlama ek yükleri ise unutulmamalıdır.

Problem şudur: $0$'dan $n-1$'e indislenmiş $n$ elemanlı bir dizi bölünerek sıralanabilir mi? Dizi karpuz gibi ortadan ikiye bölünür. Amaç problemi aynı özellikte ve mümkün olduğunca aynı boyutta parçalara ayırmaktır. $n$ boyutlu dizi iki tane $n/2$'lik diziye bölünür, sonra her biri yine ikiye bölünür. Örneğin 8 elemanlı bir dizi 4 + 4'e, her dörtlü 2 + 2'ye, her ikili de 1 + 1'e bölünür.

Elde $n$ tane tek elemanlı parça kalır. Tek elemanlı bir dizi sıralıdır. Sıralı olmanın şartı her elemanın kendinden sonra gelenlerden küçük ya da eşit olmasıdır. Kendinden sonra hiçbir şey gelmiyorsa bu şart zaten sağlanır. Böylece $n$ tane alt problem hiçbir sıralama maliyeti olmadan çözülmüş olur.

Asıl soru, kendi içinde sıralı bu parçaların sıralama bozulmadan nasıl birleştirileceğidir. Bu, algoritmanın "conquer" tarafı, yani merge işlemidir. Bölme tarafında neredeyse hiçbir iş yapılmaz. Sıralı alt parçaları sıralamayı bozmadan bir araya getirmek ise emek ister.

### 9.2 Merge sort akışı

Slayttaki akış şeması şöyledir (ekrandan, 01:35:00):

```text
MergeSort(A, lo, hi)
  lo < hi ise:
    mid <- lo + (hi - lo) / 2
    MergeSort(A, lo, mid)
    MergeSort(A, mid+1, hi)
    Merge(A, lo, mid, hi)
  Stop
```

`lo` sol indis, `hi` sağ indistir. Başlangıçta `0` ve `n-1` verilir. `lo < hi` şartı sağlandığı sürece bölmeye devam edilir. Şart sağlanmadığında bölünebilecek kadar bölünmüş demektir. Her adımda önce orta nokta (`mid`) bulunur. Sonra `lo`'dan `mid`'e kadar olan kısım kendi içinde merge sort edilir. Bu kısım da kendi `lo`, `mid`, `hi` değerleriyle bölünür ve tek elemana inene kadar devam eder. Sol taraf bitince `mid+1`'den `hi`'ye kadar olan kısım aynı şekilde işlenir. Hoca tahtada 8 elemanlı bir diziyi 4-4, 2-2-2-2 ve sekiz tane 1'e bölerek gösterdi. Parçaları birleştirirken `lo`, `mid` ve `hi` noktalarının bilinmesi gerekir. Böylece birleştirilecek iki komşu parçanın sınırları bilinir.

### 9.3 Merge işlemi ve ek bellek

Slayttaki merge akış şeması şöyledir (ekrandan, 01:40:00):

```text
Merge(A, lo, mid, hi)
  i <- lo
  j <- mid + 1
  k = lo .. hi için:  Aux[k] <- A[k]          (kopyalama)
  k = lo .. hi için:
    i > mid ise          A[k] <- Aux[j];  j <- j + 1
    değilse j > hi ise   A[k] <- Aux[i];  i <- i + 1
    değilse Aux[j] < Aux[i] ise
                         A[k] <- Aux[j];  j <- j + 1
    değilse              A[k] <- Aux[i];  i <- i + 1
  Stop
```

İki indis değişkeni kullanılır: `i` sol parçayı, `j` sağ parçayı izler. Hoca, merge sort'un belki de en zayıf noktasının buradaki dizi kopyalama işlemi olduğunu söyledi. Orijinal değerlerin bir yerde tutulması gerekir, çünkü değiştirme işlemleri gerçek dizi üzerinde yapılır. Hoca slayta "Space: O(n)" yazdı: $n$ elemanlı diziyi merge sort ile sıralamak için $n$ boyutunda ek bellek gerekir.

> **Hocanın vurgusu:** 16 GB'lık bir veri sıralanıyorsa 16 GB'lık bir kopya oluşturmak gerekir. Bellek kısıtı varsa merge sort doğru seçim olmayabilir. Bellek sağlanabiliyor ve mümkün olduğunca paralel çalışma isteniyorsa merge sort çok başarılı bir çözümdür. Her açıdan optimum olan tek bir yöntem yoktur ("no free lunch").

Hoca, mantığı küçük bir örnekle de anlattı. Sıralı iki parça 2, 6 ve 4, 8 olsun. Önce 2 ile 4 karşılaştırılır; küçük olan 2 yazılır ve `i` bir artırılır. Sonra 6 ile 4 karşılaştırılır; küçük olan 4 yazılır ve `j` bir artırılır. Sonra 6 ile 8 karşılaştırılır; 6 yazılır. Böylece `i`, `mid`'i geçmiş olur. Bir taraf bittiğinde diğer tarafta kalan elemanlar başka bir karşılaştırma yapmadan olduğu gibi kopyalanır (8). Bu yüzden algoritma her adımda "şu taraf geçti mi" kontrolünü yapar. Kalan taraf 8, 9, 15, 22 gibi uzun bir dizi olsaydı, hepsi doğrudan kopyalanırdı.

### 9.4 Merge izi

Slaytta 10 elemanlı bir dizinin birleştirilmesi adım adım gösterildi (ekrandan, 01:45:00). Girdi `E E G M R | A C E R T` şeklindedir: ilk beşli ve son beşli kendi içinde sıralıdır. Dizi önce `aux` dizisine kopyalanır. Başlangıçta `i = 0`, `j = 5`'tir.

| k | Karşılaştırma | Seçilen | i, j (sonra) | a[0..k] |
|---|---|---|---|---|
| 0 | E (i) / A (j) | A (sağ) | 0, 6 | A |
| 1 | E / C | C (sağ) | 0, 7 | A C |
| 2 | E / E | E (sol) | 1, 7 | A C E |
| 3 | E / E | E (sol) | 2, 7 | A C E E |
| 4 | G / E | E (sağ) | 2, 8 | A C E E E |
| 5 | G / R | G (sol) | 3, 8 | A C E E E G |
| 6 | M / R | M (sol) | 4, 8 | A C E E E G M |
| 7 | R / R | R (sol) | 5, 8 | A C E E E G M R |
| 8 | sol bitti | R (sağ) | 5, 9 | A C E E E G M R R |
| 9 | sol bitti | T (sağ) | 5, 10 | A C E E E G M R R T |

Sonuç `A C E E E G M R R T` olur. Eşit iki E karşılaştırıldığında merge sort önce soldakini, yani girdide sıfıra daha yakın olanı alır. Hoca bunu E'leri 1, 2, 3 diye numaralandırarak gösterdi. Girdide önce gelen E çıktıda da önce gelir. Sol taraf bittikten sonra kalan R ve T karşılaştırma yapılmadan kopyalanır.

> **Ders sonrası not:** Hoca eşit elemanların göreli sırasının korunmasına "in place kavramı" dedi. Bu özelliğin doğru adı **kararlılıktır (stable sorting)**. "In place" ise sıralamanın ek bir dizi kullanmadan, dizinin kendi üzerinde yapılması demektir. Ek $O(n)$ bellek kullanan bu merge sort in-place değildir, ama kararlıdır. Slayt başlığındaki "abstract in-place merge" ifadesi, birleştirmenin sonucunun yine aynı dizinin içine yazıldığı soyut bir merge işlemini anlatır.

### 9.5 Hocanın yazdığı C kodu

Hoca aradan önce algoritmanın bir C implementasyonunu yazdı ve ekranda paylaştı (ekrandan, 01:50:00):

```c
void mergesort(int a[], int l, int r){
  int m=(r+l)/2;
  if (r<=l) return;
  mergesort(a,l,m);
  mergesort(a,m+1,r);
  merge(a,l,m,r);
}

...
int aux[N];
...

void merge(int a[],int l, int m, int r){
  int i, j, k;
  for (i=m+1;i>l; i--) aux[i-1]=a[i-1];
  for (j=m;j<r; j++) aux[r+m-j]=a[j+1];
  for (k=l;k<=r; k++)
    if (aux[j]<aux[i])
      a[k]=aux[j--];
    else
      a[k]=aux[i++];
}
```

`mergesort` bir dizi ile sol (`l`) ve sağ (`r`) indislerini alır. Orta nokta `m = (r+l)/2` tam sayı bölmesiyle hesaplanır. Aralığın eleman sayısı tek ise bir taraf diğerinden bir eleman fazla olur. `r <= l` ise daha fazla bölünecek bir şey kalmamıştır. Bu durma noktasıdır ve fonksiyon döner. Aksi durumda önce sol yarı (`l..m`), sonra sağ yarı (`m+1..r`) rekürsif olarak sıralanır. Bütün özyinelemeler bitince iki yarı `merge` ile birleştirilir.

`merge` fonksiyonunda ilk döngü sol yarıyı `aux` dizisine olduğu gibi kopyalar. İkinci döngü sağ yarıyı `aux`'a ters sırada kopyalar. Döngüler bitince `i = l` (sol başı) ve `j = r` (ters kopyalanmış sağ yarının başı) olur. Üçüncü döngüde küçük olan çıktıya yazılır: `aux[j--]` ya da `aux[i++]`. Yani biri soldan, biri sağdan birbirine yaklaşır. Bu sayede "taraf bitti mi" kontrolüne gerek kalmaz. Hoca, mergesort'un 5 satırda, merge'ün yaklaşık 8 satırda, kopyalama dahil toplam 20 satır civarında yazılabildiğini vurguladı. Kod açıklamasız olduğu için çok okunur değildir, ama hızlı bir implementasyondur. Kod `main` içermeyen bir parça olduğu için ajan bir `main` ekleyerek derleyip test etti. 8 3 2 9 7 1 5 4 dizisi ve MERGESORTEXAMPLE dizgesi doğru sıralandı.

> **Ders sonrası not:** Sağ yarıyı ters kopyalayan bu sürüm büyük olasılıkla kararlı (stable) değildir. Ajanın testinde, sağ yarıda bulunan eşit anahtarlı elemanların göreli sırası değişti. Eşit elemanların sırasının korunması isteniyorsa slayttaki dört koşullu merge (9.3) kullanılmalıdır.

Hoca slaytta bir sözde kod sürümü de gösterdi. O sürümde dizinin iki yarısı merge sort'un içinde B ve C adlı iki ayrı diziye kopyalanır. B ve C merge sort ile sıralanır, sonra A içinde birleştirilir. Bu da yine harici bir kopyalama yapar ve aynı işi görür.

<!-- BELİRSİZ: B ve C dizilerini kullanan sözde kodun satırları karelerde görünmüyor; yalnız altyazıdaki anlatım aktarıldı. -->

### 9.6 Sayısal örnek: 8 3 2 9 7 1 5 4

Slayttaki ilk örnek (ekrandan, 01:55:00), sekiz elemanlı bir dizinin sıralanmasıdır. Hoca bölme adımlarını kırmızıyla 1'den 14'e numaralandırdı: Önce sol taraf tamamen bölünür, sonra sağ taraf.

Bölme aşaması:

- 8 3 2 9 7 1 5 4 → 8 3 2 9 | 7 1 5 4
- 8 3 2 9 → 8 3 | 2 9; 8 3 → 8 | 3; 2 9 → 2 | 9
- 7 1 5 4 → 7 1 | 5 4; 7 1 → 7 | 1; 5 4 → 5 | 4

Birleştirme aşaması:

- 3 mü 8 mi? 3 alınır, sağ taraf bittiği için 8 kopyalanır: **3 8**.
- 2 mi 9 mu? 2 alınır, 9 kopyalanır: **2 9**.
- 7 mi 1 mi? 1 alınır, 7 kopyalanır: **1 7**.
- 5 mi 4 mü? 4 alınır, 5 kopyalanır: **4 5**.
- 3 8 ile 2 9: 2 (2 < 3), 3 (3 < 9), 8 (8 < 9), sonra kalan 9 kopyalanır: **2 3 8 9**.
- 1 7 ile 4 5: 1, 4, 5, sonra kalan 7: **1 4 5 7**.
- 2 3 8 9 ile 1 4 5 7: 1 (1 < 2), 2 (2 < 4), 3 (3 < 4), 4 (4 < 8), 5 (5 < 8), 7 (7 < 8), sonra kalan 8 ve 9 kopyalanır.

Sonuç: **1 2 3 4 5 7 8 9**.

### 9.7 Tek sayıda eleman

**Soru:** Hep çift sayıda elemanla örnek yapıyoruz; eleman sayısı tek olunca ortadaki eleman ne olacak? **Cevap:** Hoca ekrana 9 elemanlı bir örnek yazdı (ekrandan, 02:00:00). Orta nokta $(0+9)/2$ tam sayı bölmesiyle 4 çıkar. Hocanın yazdığı bölünme şöyledir:

```text
0,1,2,3        4,5,6,7,8
01  23         45  678
0 1  2 3       4 5  6 78
0 1  2 3  4 5  6  7 8
```

Tam sayı bölmesi yapıldığı için bir taraf bir eleman eksik, diğer taraf bir eleman fazla kalır. Fazla olan tarafta bir bölme işlemi daha yapılır. Tek ya da çift sayı olması çok fark etmez; anlatması kolay olduğu için çift sayılar kullanılır.

> **Ders sonrası not:** Hoca 9 elemanlı örnekte sol tarafa 0-3, sağ tarafa 4-8 indislerini yazdı. Ancak hem akış şemasında hem C kodunda orta nokta sol tarafa dahildir (`MergeSort(A, lo, mid)`). Son indis $hi = 8$ olduğu için $mid = (0+8)/2 = 4$ çıkar. Böylece sol taraf 0-4 (5 eleman), sağ taraf 5-8 (4 eleman) olur. Sonuç değişmez, yalnız fazladan elemanın hangi tarafta kalacağı değişir.

### 9.8 Sayısal örnek: MERGESORTEXAMPLE

İkinci örnek 16 karakterlik `M E R G E S O R T E X A M P L E` dizgesidir (ekrandan, 02:00:00 ve 02:05:00). Hoca, sıralananların illa tam sayı olması gerekmediğini, dizgelerin de aynı şekilde sıralanabileceğini söyledi. İndisler 0-15'tir.

Sol sekizli (0-7: M E R G E S O R):

| Adım | Birleştirilen | Sonuç |
|---|---|---|
| 1 | M, E (0-1) | E M |
| 2 | R, G (2-3) | G R |
| 3 | E M, G R (0-3) | E G M R |
| 4 | E, S (4-5) | E S |
| 5 | O, R (6-7) | O R |
| 6 | E S, O R (4-7) | E O R S |
| 7 | E G M R, E O R S (0-7) | E E G M O R R S |

Sağ sekizli (8-15: T E X A M P L E):

| Adım | Birleştirilen | Sonuç |
|---|---|---|
| 8 | T, E (8-9) | E T |
| 9 | X, A (10-11) | A X |
| 10 | E T, A X (8-11) | A E T X |
| 11 | M, P (12-13) | M P |
| 12 | L, E (14-15) | E L |
| 13 | M P, E L (12-15) | E L M P |
| 14 | A E T X, E L M P (8-15) | A E E L M P T X |

Son adımda iki sekizli birleştirilir. Önce A (sağ), sonra soldaki iki E, sonra sağdaki iki E, sonra G, L, M (sol), M (sağ), O, P, R, R, S, T, X alınır. Sonuç: **A E E E E G L M M O P R R S T X**.

### 9.9 Neden "top-down"?

Merge işlemleri soldan başlayıp sağa doğru yapılır. Önce en soldaki ikililer, sonra onların dörtlüsü, sonra sağ taraf, en son iki büyük yarı birleştirilir. Yukarıdan (bütün diziden) aşağıya doğru bölünüp birleştirildiği için bu yönteme top-down merge sort denir.

Özyineleme ağacı 16 elemanlı örnekte şöyle ilerler:

```text
MergeSort(0,15)
  MergeSort(0,7)
    MergeSort(0,3)
      MergeSort(0,1) -> Merge(0,0,1)
      MergeSort(2,3) -> Merge(2,2,3)
      Merge(0,1,3)
    MergeSort(4,7)
      MergeSort(4,5) -> Merge(4,4,5)
      MergeSort(6,7) -> Merge(6,6,7)
      Merge(4,5,7)
    Merge(0,3,7)
  MergeSort(8,15)
    MergeSort(8,11)
      MergeSort(8,9)   -> Merge(8,8,9)
      MergeSort(10,11) -> Merge(10,10,11)
      Merge(8,9,11)
    MergeSort(12,15)
      MergeSort(12,13) -> Merge(12,12,13)
      MergeSort(14,15) -> Merge(14,14,15)
      Merge(12,13,15)
    Merge(8,11,15)
  Merge(0,7,15)
```

Slayttaki görselleştirme (ekrandan, 02:15:00), rastgele yükseklikte çubuklardan oluşan bir dizinin top-down merge sort ile sıralanmasını gösterir. Önce ilk alt dizi, sonra ikinci alt dizi sıralanır ve ilk birleştirme yapılır. Bu şekilde dizinin ilk yarısı sıralanır ("first half sorted"). Bu sırada diğer yarı hâlâ karışıktır. Sonra ikinci yarı aynı şekilde sıralanır ("second half sorted") ve iki yarı birleştirilerek sonuç elde edilir. Hoca görselleştirmenin Sedgewick'in kitabından alındığını söyledi.

## 10. Merge sort'un karmaşıklığı

8 elemanlı Örnek-1'e bakıldığında bölme işlemi bir ikili ağaç yapısı oluşturur. 8 tekil eleman vardır ve $2^3 = 8$ olduğu için ağaç 3 seviyelidir. Bölme işlemi ağacın yüksekliğiyle, yani $\log n$ ile orantılıdır. Her seviyede toplam $n$ elemanlık bir işlem yapılır; örneğin her seviyede dizi kopyalaması toplamda $n$ eleman tutar. Bu yüzden $\log n$ seviye boyunca $n$'lik işlem yapılır ve toplam $n \log n$ işlem gerekir. Merge sort'un kötü durum karmaşıklığı kabaca şudur:

$$O(n \log n)$$

Daha ayrıntılı olarak, dizi boyutu $N = 2^n$ ise seviyeler $k = 0, \dots, n-1$ diye gider. $k$. seviyede $2^k$ alt dizi vardır ve her birinin uzunluğu $2^{n-k}$'dir. Bir alt diziyi birleştirmek en fazla $2^{n-k}$ karşılaştırma gerektirir. Bu yüzden her seviyede $2^k \cdot 2^{n-k} = 2^n$ işlem yapılır. $n$ seviye için toplam $n \cdot 2^n = N \log_2 N$ olur. Hoca, aynı sonucun rekürans bağıntısı ($T(n)$ ifadeleri) yazılıp toplanarak da gösterilebileceğini, ama ispatın uzun olduğunu söyledi.

Gerçekte bu ifadenin önünde bir sabit vardır ($c \cdot n \log n$). Bu sabit 6'dır: merge sort toplamda yaklaşık $6 n \log n$ dizi erişimi yapar. Her merge işleminde $2n$ kopyalama, $2n$ geri taşıma ve $2n$ karşılaştırma için dizi erişimi yapılır; toplam $6n$ eder. Bu $\log n$ seviye boyunca tekrarlanınca $6 n \log n$ olur. Büyük O gösteriminde katsayılar atıldığı için sonuç $O(n \log n)$'dir.

> **Ek bilgi (derste anlatılmadı):** Merge sort'un zaman karmaşıklığı en iyi, ortalama ve en kötü durumda $O(n \log n)$'dir, çünkü bölme yapısı girdiden bağımsızdır. Rekürans bağıntısı $T(n) = 2T(n/2) + cn$ biçimindedir ve çözümü $T(n) = O(n \log n)$ verir.

## 11. Bottom-up merge sort

Bottom-up merge sort, top-down sürümün tam tersi gibi çalışır. Önce bölüp sonra birleştirmek yerine, doğrudan küçük parçalardan başlanır. Önce 1'lik parçalar birleştirilip 2'lik parçalar yapılır. Sonra 2'likler 4'lüklere, 4'lükler 8'liklere ve en son $n/2$'lik iki parça tüm diziye birleştirilir. Birleştirme giderek büyüyerek aşağıdan yukarıya gittiği için bu yönteme bottom-up denir. Hoca bu sürümde biraz daha kârlı olunduğunu söyledi.

<!-- BELİRSİZ: Hoca bottom-up sürüm için karşılaştırma ve dizi erişimi sayılarını söyledi ("1/2 n log n ile ... 6 n log n"), ancak altyazı bu kısımda bozuk ve ilgili slayt karelerde görünmüyor. -->

Algoritma bir alt dizi boyutu (`size`, `s`) kullanır. `size` 1'den başlar ve her turda 2 ile çarpılır (`size = size + size`). Dış döngü `size` = 1, 2, 4, 8, 16, ... için döner. İç döngü her `size` değeri için dizinin parçalarını soldan sağa kendi içinde birleştirir. Birleştirmede sağ sınır şöyle alınır:

$$hi = \min(i + 2s - 1,\ n - 1)$$

Dizi boyutu 2'nin kuvveti değilse sondaki parça tam boyda olmayabilir. Bu durumda sağ sınır olarak $n-1$ alınır. Örneğin 17 elemanlı bir dizide `size = 1` iken sonda tek bir eleman kalır. Görselleştirmede de bazı turlarda sondaki parçanın daha kısa kaldığı görülür (ekrandan, 02:25:00).

Slayttaki MERGESORTEXAMPLE örneği (ekrandan, 02:20:00) şöyle işler:

- **size = 1** (ikilileri oluştur): 0-1, 2-3, 4-5, 6-7, 8-9, 10-11, 12-13, 14-15 indisleri birleştirilir. Sonuç: `EM GR ES OR ET AX MP EL`.
- **size = 2** (dörtlüleri oluştur): 0-3, 4-7, 8-11, 12-15 birleştirilir. Sonuç: `EGMR EORS AETX ELMP`.
- **size = 4** (sekizlileri oluştur): 0-7 ve 8-15 birleştirilir. Sonuç: `EEGMORRS AEELMPTX`.
- **size = 8** (tamamını birleştir): 0-15 birleştirilir. Sonuç: `AEEEEGLMMOPRRSTX`.

Merge çağrıları şöyle sıralanır: önce `merge(0,0,1)`, `merge(2,2,3)`, `merge(4,4,5)`, ..., `merge(14,14,15)`; sonra `merge(0,1,3)`, `merge(4,5,7)`, `merge(8,9,11)`, `merge(12,13,15)`; sonra `merge(0,3,7)`, `merge(8,11,15)`; en son `merge(0,7,15)`. Her turda bir önceki turda oluşturulan sıralı parçalar birleştirilir. Hoca, bu örnekte sonuçların küçük olduğu için gözle de bulunabileceğini, ama her turun bir önceki turun parçalarından üretildiğinin unutulmaması gerektiğini söyledi.

Slayttaki görselleştirmede (ekrandan, 02:25:00) `sz = 1` turunda ikililer, `2` turunda dörtlüler, `4` turunda sekizliler, `8` turunda 16'lılar, `16` turunda 32'liler kendi içinde sıralı hale gelir. Dizi 32'den az eleman kalan bir son parça içerdiği için o parçanın sağ sınırı $n-1$ olur. En son tüm dizi birleştirilerek $0$'dan $n-1$'e sıralı dizi elde edilir.

> **Ek bilgi (derste anlatılmadı):** Bottom-up merge sort özyineleme kullanmadığı için çağrı yığını (stack) gerektirmez. İki iç içe döngüyle yazılabilir: dış döngü `size` değerini, iç döngü birleştirilecek parçanın başlangıç indisini ilerletir.

## 12. Örnek Sorular

### Soru 1: Bozuk para üstü

(ekrandan, 00:40:00) Bozuk paralarımız 1 TL, 50 Kr, 25 Kr, 10 Kr, 5 Kr ve 1 Kr olsun. 48 kuruş para üstünü açgözlü yöntemle en az sayıda bozuk parayla verin.

**Çözüm (derste verildi):** Her adımda kalan miktarı en az yapacak bozuk para verilir: 25 Kr (23 kaldı), 10 Kr (13 kaldı), 10 Kr (3 kaldı), 1 Kr (2 kaldı), 1 Kr (1 kaldı), 1 Kr (0 kaldı). Toplam 6 bozuk para.

### Soru 2: 24 kuruşluk para olsaydı

(derste sözlü, 00:40:05) Paralar arasında 24 kuruşluk bir para da olsaydı açgözlü yöntem 48 kuruşu nasıl verirdi?

**Çözüm (derste verildi):** Açgözlü yöntem yine önce 25 kuruşu seçer ve 25 + 10 + 10 + 1 + 1 + 1 ile 6 para verir. Hâlbuki 24 + 24 ile 2 para yeterdi. Seçimler geri alınamadığı için açgözlü yöntem bu durumda optimal sonucu kaçırır. Ajan bu sonucu python ile doğruladı.

### Soru 3: Huffman kodlama

(ekrandan, 00:45:00) A, B, C, D ve boşluk karakterlerinin frekansları sırasıyla 0,35; 0,1; 0,2; 0,2; 0,15'tir. Huffman kodlarını, karakter başına ortalama bit sayısını ve sabit uzunluklu kodlamaya göre sıkıştırma oranını bulun.

**Çözüm (derste verildi):** Birleştirme sırası: B + boşluk = 0,25; C + D = 0,4; 0,25 + A = 0,6; 0,4 + 0,6 = 1,0. Kodlar: A = 11, B = 100, C = 00, D = 01, boşluk = 101. Ortalama $2{,}25$ bit; sabit uzunlukta 3 bit; sıkıştırma oranı $(3-2{,}25)/3 \cdot 100\% = 25\%$.

### Soru 4: Satranç tahtasında at

(ekrandan, 00:50:00) $100 \times 100$ bir satranç tahtasının bir köşesindeki atı karşı çapraz köşeye mümkün olan en az hamleyle götürmek için nasıl bir çözüm yöntemi kullanırsınız?

**Çözüm (derste verildi):** Açgözlü yaklaşım: her adımda, olası L hamleleri içinden atı hedefe (Öklid uzaklığına göre) en çok yaklaştıran hamle seçilir. Bu kuralla iki L hamlesi kendiliğinden dönüşümlü yapılır. Hep aynı L hamlesi yapılırsa bir eksende 100 adım ilerlerken diğerinde 50'de kalınır ve hedefe varılamaz.

### Soru 5: Merge sort örneği

(ekrandan, 01:55:00) 8 3 2 9 7 1 5 4 dizisini top-down merge sort ile sıralayın; bölme ve birleştirme adımlarını gösterin.

**Çözüm (derste verildi):** Bölme: 8 3 2 9 | 7 1 5 4 → 8 3 | 2 9 | 7 1 | 5 4 → tek elemanlar. Birleştirme: 3 8, 2 9, 1 7, 4 5 → 2 3 8 9, 1 4 5 7 → 1 2 3 4 5 7 8 9. Ajan sonucu hocanın C koduyla doğruladı.

### Soru 6: Tek sayıda eleman

(derste sözlü, 01:58:23) Eleman sayısı tek olunca merge sort diziyi nasıl böler?

**Çözüm (derste verildi):** Orta nokta tam sayı bölmesiyle hesaplanır, bu yüzden bir taraf diğerinden bir eleman fazla olur ve o tarafta bir bölme işlemi daha yapılır. 9 elemanlı örnekte orta nokta 4'tür. Koddaki `mergesort(a,l,m)` çağrısına göre sol taraf 0-4, sağ taraf 5-8 olur (bkz. 9.7'deki ders sonrası not).

### Soru 7: Bottom-up merge sort örneği

(ekrandan, 02:20:00) MERGESORTEXAMPLE dizgesini bottom-up merge sort ile sıralayın; her `size` değerinden sonraki durumu yazın.

**Çözüm (derste verildi):** size = 1: `EM GR ES OR ET AX MP EL`; size = 2: `EGMR EORS AETX ELMP`; size = 4: `EEGMORRS AEELMPTX`; size = 8: `AEEEEGLMMOPRRSTX`.

## Dersin Toparlaması

Bu derste iki algoritmik çözüm yaklaşımı ele alındı. Açgözlü algoritmalar her adımda yapılabilir, o an için en iyi ve geri alınamaz bir seçim yapar. Bozuk para üstü verme, Huffman kodlama, MST ve tek kaynaklı en kısa yol gibi problemlerde optimal sonuç verir. Gezgin satıcı ve sırt çantası gibi kombinatoryal optimizasyon problemlerinde ise optimale yakın bir çözümü hızlıca üretir. Bozuk para örneği, açgözlü yöntemin optimalliğinin problemin yapısına (para değerlerine) bağlı olduğunu gösterdi. At problemi de "her adımda hedefe en çok yaklaştıran hamle" biçiminde bir açgözlü kural kurmayı örnekledi.

Böl ve yönet yaklaşımı problemi aynı tipte küçük problemlere ayırır, bunları çözer ve çözümleri birleştirir. En büyük avantajı kolay paralelleştirilmesidir. Merge sort bu yaklaşımın tipik örneğidir: bölme maliyetsizdir, asıl iş sıralı parçaları birleştiren merge adımındadır. Algoritma $O(n \log n)$ zamanda çalışır ve $O(n)$ ek bellek ister. Top-down sürüm rekürsif olarak böler ve birleştirir. Bottom-up sürüm ise size = 1, 2, 4, ... ile aşağıdan yukarı birleştirir. Bir sonraki derste böl ve yönete devam edilecek: tromino bulmacası ve quick sort ele alınacak. Zaman kalırsa counting sort ve radix sort gibi basamak sıralama yöntemleri görülüp sıralama yöntemleri karşılaştırılacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
