# Ders 5 Genişletilmiş Notu: Kromatik Polinomlar ve Ağaçlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dijkstra Algoritmasına Kısa Dönüş
- 2. Graf Boyama Problemi
- 3. Kromatik Sayı
- 4. Kromatik Polinom
- 5. Bilinen Grafların Kromatik Polinomları
- 6. Kromatik Polinomun Özellikleri
- 7. Silme-Birleştirme Yöntemi (Deletion Contraction)
- 8. Ortak Nokta Yöntemi
- 9. Ağaçlar ve Temel Terimler
- 10. İkili Ağaçlar ve İfade Ağaçları
- 11. İkili Arama Ağaçları
- 12. Ağaçlarda Gezinme
- Örnek Sorular
- Dersin Toparlaması

## 1. Dijkstra Algoritmasına Kısa Dönüş

Ders, bir önceki derste anlatılan Dijkstra en kısa yol algoritmasının paylaşılan kitap slaytlarındaki adım adım gösterimiyle başladı. <!-- BELİRSİZ: hocanın adını verdiği kitap altyazıda bozuk ("Crimson"); açılan dosya bir kitabın Dijkstra demo slaytlarıydı. --> Slaytta 0'dan 7'ye numaralı sekiz düğümlü ağırlıklı bir graf vardı. Kenarlarda yön oklarına takılmamak gerekir; oklar yalnızca başlangıç düğümü 0'dan ileriye doğru gidildiğini, geri dönülmediğini göstermek için çizilmiştir.

Algoritmada her düğüm için iki bilgi tutulur: başlangıca olan en kısa uzaklık (`distTo[]`) ve o düğüme hangi kenardan gelindiği (`edgeTo[]`). Başta bütün uzaklıklar sonsuz (ya da çok büyük bir değer) kabul edilir; daha küçüğü bulunduğunda güncellenir.

Slayttaki ilk adımlar şöyle ilerler (ekrandan, 00:10:00):

- 0'dan çıkan kenarlar 1'e 5, 7'ye 8, 4'e 9 ağırlıklıdır. Sonsuz olan bu üç değer 5, 8, 9 olarak güncellenir ve hepsinin geldiği yer 0 diye yazılır.
- Öncelikli kuyruğun başına en küçük uzaklık gelir: 1 (5). 1'den 3'e $5+15=20$, 2'ye $5+12=17$ bulunur ve güncellenir. 1'den 7'ye $5+4=9$ olur, ama 7'ye daha önce 8 ile gelinmiştir; güncellenmez.
- Sonra kuyruğun başında 7 (8) vardır. 7'den 2'ye $8+7=15$ bulunur, 17'den küçük olduğu için güncellenir. 7'den 5'e $8+6=14$ yazılır.
- Sonra 4 (9) işlenir. 4'ten 5'e $9+4=13$ (14'ten küçük, güncellenir), 6'ya $9+20=29$ bulunur.

Bu biçimde bütün düğümler bitene kadar devam edilir. Slaytta işlenen düğümler griye boyanır; bir kez işlenen düğüme tekrar bakılmaz. Kitabın kod sayfasındaki gerçeklemede de öncelikli kuyruk kullanılır.

> **Hocanın vurgusu:** Renklerle izlerken hangi değerin daha küçük olduğu karışabilir. Bunun yerine bir öncelikli kuyruk çizerek ilerlemek daha güvenlidir.

## 2. Graf Boyama Problemi

Graflar düğümlerden ve bu düğümleri bağlayan kenarlardan oluşur. Bu yüzden boyanabilecek yalnızca iki şey vardır: düğümler ya da kenarlar. İkisi için farklı problemler tanımlanır. Kenar boyamada ortak bir düğüme bağlı kenarlar farklı renklerle boyanır. Derste daha çok kullanılan düğüm boyama üzerinde duruldu.

### 2.1 Sınav programı örneği

Hoca problemi bir sınav programı örneğiyle açtı. Üç ders ve onları alan öğrencilerin numaraları şöyle olsun:

- A dersi: 1, 2, 3
- B dersi: 6, 2, 7
- C dersi: 11, 18, 7

İki dersi alan en az bir ortak öğrenci varsa bu iki dersin sınavı aynı saate konamaz, yoksa çakışma olur. Her ders bir düğüm olarak alınır ve ortak öğrencisi olan dersler kenarla bağlanır:

- A ile B: 2 numaralı öğrenci ikisinde de var, kenar çizilir.
- B ile C: 7 numaralı öğrenci ikisinde de var, kenar çizilir.
- A ile C: ortak öğrenci yok, kenar çizilmez.

Üç sınavı üç ayrı saate ya da üç ayrı sınıfa koymak mümkündür, ama her ek oturum sınıf ve gözetmen gibi ek maliyet doğurur. Grafta A'ya kırmızı dersek B kırmızı olamaz, mavi olur. C, B'ye komşu olduğu için mavi olamaz ama A'ya komşu olmadığı için yeniden kırmızı olabilir. Böylece iki renk yeter: A ile C'nin sınavı aynı saatte yapılabilir. Üç ders için bu kolaydır, ama 300 sınav ve binlerce öğrenci olduğunda en az renk sayısını bulmak en az maliyetli planı verir.

### 2.2 Tanım

Bir $G$ grafının herhangi iki komşu düğümüne aynı renk atanmayacak şekilde grafın her bir düğümüne bir renk atanmasına grafın renklendirilmesi denir. Aralarında kenar olan iki düğüm farklı renkte olmak zorundadır; amaç kullanılan renk sayısını en aza indirmektir.

Hoca tahtaya küçük bir graf çizerek bunu gösterdi: bir düğüme kırmızı, komşusuna mavi, ikisine de komşu olan üçüncüye başka bir renk (sarı) verilir. Dördüncü düğüm yalnızca ikisine komşuysa yeniden kırmızı olabilir; üçüne birden komşu olursa dördüncü bir renk gerekir.

### 2.3 Harita boyama

Problemin ortaya çıkış düşüncelerinden biri harita boyamadır. Amerika'daki eyaletler gibi bölgeler düğüm olarak alınır; sınırı ortak olan iki bölge kenarla bağlanır. Oluşan graf boyanır ve en fazla 4 renk yettiği görülür. Türkiye haritası üzerinde de aynı çalışma yapılabilir.

## 3. Kromatik Sayı

Bir grafın renklendirilmesi için gereken en az renk sayısına grafın renk sayısı ya da kromatik sayısı denir ("kroma" renk demektir). Yunan harfi chi ile $\chi(G)$ diye gösterilir.

Slaytta üç graf için kromatik sayı soruldu (ekrandan, 00:25:00):

- **Dört düğümlü tam graf ($K_4$):** Bir öğrenci 3 dedi. Hoca boyayarak gösterdi: ilk düğüme 1, ikincisine 2; üçüncü ikisine de komşu olduğu için 3; dördüncü üçüne de komşu olduğu için 4 numaralı renk gerekir. Tam grafta her düğüm her düğüme bağlı olduğundan $\chi(K_4)=4$.
- **Ortasında bir düğüm olan kare:** Karenin köşeleri birbirine çapraz olarak değil, ortadaki düğüm üzerinden bağlanır. Karşılıklı köşeler komşu olmadığı için aynı rengi alabilir; köşeler iki renkle, ortadaki düğüm üçüncü renkle boyanır: $\chi(G)=3$.
- **Altıgen ve merkezi (altıgen tekerlek):** Merkez düğüme 3 verilir; çevredeki altı düğüm 1, 2, 1, 2, ... diye sırayla boyanabilir. Toplam 7 düğüm vardır; 7 renkle de boyanabilir ama istenen en az sayıdır: $\chi(G)=3$.

Hoca burada devre teorisi derslerindeki eşdeğer direnç hesabından bir benzetme yaptı: devredeki noktalar harflendirilip paralel kenarlar sadeleştirilirken de aslında graf teorisi kullanılır.

## 4. Kromatik Polinom

Küçük ve tanıdık graflarda kromatik sayıyı gözle bulmak kolaydır. Bir ülke haritası ya da büyük bir sınav senaryosu gibi karmaşık graflarda ise kromatik polinom kullanılır.

### 4.1 Fikir: saymanın çarpma kuralı

Polinom $a x^n + b x^{n-1} + \dots$ biçiminde, katsayıları tam sayı olan bir ifadedir. Amaç öyle bir $P(x)$ polinomu kurmaktır ki $x$ yerine bir $\alpha$ renk sayısı konunca grafın kaç farklı şekilde boyanabileceğini versin. $P(\alpha) > 0$ yapan en küçük $\alpha$ değeri grafın kromatik sayısıdır (ekrandan, 00:25:00).

Bu polinomun kuruluşu saymanın temel çarpma kuralına dayanır. $A=\{1,2,3\}$ kümesinin elemanlarıyla üç basamaklı kaç sayı yazılabilir? Her basamağa 3 seçenek olduğundan $3\cdot3\cdot3=3^3$. Rakamlar farklı olacaksa her basamakta bir rakam tükenir: $3\cdot2\cdot1$. Kümenin eleman sayısı 3 yerine $x$ olursa ikinci durum $x(x-1)(x-2)$ olur.

Renklerde de aynısı geçerlidir. $K_4$'te bir düğüme $x$ renkten biri verilebilir. Komşusu aynı renk olamayacağı için $x-1$ seçenek kalır. Üçüncüye $x-2$, dördüncüye $x-3$ seçenek kalır. Çarpma kuralıyla:

$$P(x) = x(x-1)(x-2)(x-3)$$

- $x=0$: 0 (hiç renk yoksa boyanamaz).
- $x=1$, $x=2$, $x=3$: yine 0. Bu renk sayılarıyla graf boyanamaz.
- $x=4$: $4\cdot3\cdot2\cdot1 = 24$.

Demek ki $K_4$ en az 4 renk ister ve 4 renkle 24 farklı şekilde boyanabilir. Polinom hem kaç farklı boyama olduğunu hem de en az renk sayısını söyler; bu polinoma kromatik polinom denir.

<!-- BELİRSİZ: 00:27:19-00:28:16 arasında hoca beş düğümlü bir grafa x, x-1, x-2, x-1, x yazarak P(x)=x^2(x-1)^2(x-2) buldu ve P(3)=36 dedi. Hangi grafın kullanıldığı karelerden doğrulanamadı. -->

> **Ders sonrası not:** Yukarıdaki BELİRSİZ yerde yazılan $x^2(x-1)^2(x-2)$ ifadesi bağlantılı beş düğümlü bir grafın kromatik polinomu büyük olasılıkla olamaz: açılınca $x^5-4x^4+\dots$ olur ve ikinci katsayının mutlak değeri 4 çıkar; düğümlere yazılan çarpanlar birbirinden bağımsız seçilemiyor olabilir. Doğru polinom silme-birleştirme ya da ortak nokta yöntemiyle bulunmalıdır.

### 4.2 Uygulama: kurul toplantıları

Bir üniversitede profesörlerden oluşan 10 kurul olsun (staj kurulu, proje kurulu, Erasmus kurulu gibi). Her kurulda hangi akademisyenlerin bulunduğu kimlik numaralarıyla verilir. Kurullar haftada bir toplanır ve bir akademisyen birden fazla kurulda olabilir. Toplantıların en kısa sürede bitmesi ve akademisyenlerin katılacağı toplantıların çakışmaması istenir. Her kurul bir düğüm olur; $n$ kurul için $\binom{n}{2}$ ikili ilişkiye bakılır ve ortak bir kişi bile olan kurullar bağlanır. Grafın kromatik sayısı en az oturum sayısını, aynı renkteki düğümler ise paralel yürütülebilecek toplantıları verir. Slaytta büyük görünen örnek bir graf 4 renkle boyanabiliyordu (ekrandan, 00:30:00).

### 4.3 Karmaşıklık

Polinomu düğümlere tek tek $x$, $x-1$, $x-2$ yazarak kurmak küçük graflarda kolaydır. Graf büyüdükçe bu iş üstel olarak zorlaşır; bu yüzden graf boyama zor problemlerden biridir. Polinom analitik yollarla ya da algoritmik yollarla üretilebilir. Kullanılan yöntemlerden biri, karmaşık grafı bilinen graf türlerine dönüştürüp onların polinomlarından sonuca gitmektir. Bir grafa bakıp her düğüme doğrudan bir çarpan yazmak her zaman mümkün değildir ve hata riski yüksektir.

> **Hocanın vurgusu:** Bu konudan gelecek sorularda çözüm adım adım gösterilmelidir; bunun için aşağıdaki yöntemlerin ve tanımların iyi bilinmesi gerekir.

## 5. Bilinen Grafların Kromatik Polinomları

Slayttaki tanımlar (ekrandan, 00:35:00):

| Graf | Kromatik polinom | Not |
|---|---|---|
| Noktasal graf (tek düğüm) | $P(G,x)=x$ | $x=1$ için 1: bir renkle bir şekilde boyanır. |
| Çizgisel graf (iki düğüm, bir kenar) | $P(G,x)=x(x-1)$ | $x=2$ için 2: kırmızı-sarı ya da sarı-kırmızı. |
| U grafı ($n$ düğümlü yol) | $U_n = x(x-1)^{n-1}$ | $x=2$ için 2. |
| Z grafı veya K grafı (tam graf) | $K_n=\prod_{k=0}^{n-1}(x-k)$ | $K_3$: $x(x-1)(x-2)$, $x=3$ için 6. |

**Çizgisel graf.** Bir düğüme $x$ renk verilirse diğerine $x-1$ renk kalır. İki düğüm birlikte boyanacağı için çarpma kuralıyla $x(x-1)$. $x=0$ ve $x=1$ için 0, $x=2$ için 2.

**U grafı.** Çizgisel graf uzatılıp bükülürse U harfi biçimini alır. İlk düğüme $x$, ikinciye $x-1$ renk verilir. Üçüncü düğüm yalnız ikinciye komşu olduğundan ilk düğümün rengi yeniden kullanılabilir; ona da $x-2$ değil $x-1$ yazılır. Yan yana iki sayının aynı olmaması istenen sayma problemlerindeki gibi her düğüm yalnızca bir öncekinden farklı olmalıdır. Sonuç $x(x-1)^{n-1}$. $x=2$ için $2\cdot1^{n-1}=2$: kırmızı-sarı-kırmızı-sarı ya da sarı-kırmızı-sarı-kırmızı.

**Tam graf.** Herkes herkesle bağlıdır. $K_3$ için $x(x-1)(x-2)$; çarpım sembolü $\prod$ ile $\prod_{k=0}^{n-1}(x-k)$ yazılır. $K_3$ için $x=0,1,2$ değerleri 0, $x=3$ için $3\cdot2\cdot1=6$. Kromatik sayı 3, en az renkle boyama sayısı 6'dır.

**Yıldız graf.** Ortada bir düğüm, çevresinde birbirine bağlı olmayan düğümler vardır. Dört uçlu yıldızda göbeğe $x$ verilirse her uca $x-1$ kalır: $x(x-1)^4$.

> **Hocanın vurgusu:** Yıldız grafında boyamaya göbekten başlamak gerekir. Bir uçtan başlanırsa yazarken sıkıntıya düşülür. Uçlara $x-2$ yazmak sık yapılan bir hatadır: $x-2$ yazmak hem göbeğin hem bir başka ucun rengini kullanmamak anlamına gelir, oysa uçlar birbirine komşu değildir ve aynı rengi alabilir.

**İki parçalı graf.** İki parçalı (bipartite) bir grafta bir taraftaki düğüm yalnızca karşı taraftakilerle ilişkilidir, kendi tarafıyla değil. Bu yüzden doğası gereği iki renkle boyanır. Hoca bir örnekte bir tarafa $x$, karşı tarafa $x-1$ yazıp $P(x)=x^2(x-1)^3$ buldu ve $x=2$ için 4 farklı boyama olduğunu söyledi.

> **Ders sonrası not:** Bağlantılı iki parçalı bir graf 2 renkle tam olarak 2 farklı şekilde boyanır (iki tarafın renkleri ancak yer değiştirebilir). Hocanın bulduğu 4 değeri bu yüzden büyük olasılıkla hatalıdır; örneğin $K_{2,3}$ için doğru polinom $x^5-6x^4+15x^3-17x^2+7x$, $P(2)=2$ olur (python ile sayılarak doğrulandı). <!-- BELİRSİZ: derste kullanılan iki parçalı grafın tam biçimi karelerden doğrulanamadı. -->

**Petersen grafı.** Bir beşgen ve içindeki beş köşeli yıldızdan oluşan bu graf 3 renkle boyanabilir (ekrandan, 00:40:00). Slayttaki tabloya göre kromatik polinomu:

$$x(x-1)(x-2)\left(x^7-12x^6+67x^5-230x^4+529x^3-814x^2+775x-352\right)$$

Bütün düğümlere $x$, $x-1$, ... yazmaya kalkınca böyle karmaşık bir ifade çıkar; elle altından kalkmak pek mümkün değildir. Aynı tabloda kenarsız graf için $x^n$, $n$ düğümlü her ağaç için $x(x-1)^{n-1}$, $C_n$ döngüsü için $(x-1)^n+(-1)^n(x-1)$ verilir.

Hoca buradan bir çıkarım yaptırdı: parantez içindeki terimin en yüksek derecesi kaçtır? Öğrencilerden biri 5, sonra 4 dedi. Petersen için parantez dışındaki üç çarpandan $x^3$, parantez içinden $x^7$ gelir; çarpınca $x^{10}$ olur ve Petersen grafında gerçekten 10 düğüm vardır. Yani polinomun derecesi düğüm sayısını verir.

## 6. Kromatik Polinomun Özellikleri

Kromatik polinom özel bir polinomdur ve şu beş özelliği taşır:

- En yüksek dereceli terimin katsayısı 1'dir. Bulunan polinomun baş katsayısı 1 değilse bir yerde hata yapılmıştır.
- Polinomun derecesi $n$, düğüm sayısını verir.
- İkinci terimin katsayısının mutlak değeri $|a_1|$ kenar sayısını verir.
- Katsayıların işaretleri $+,-,+,-,\dots$ diye sırayla değişir.
- Sabit terim yoktur: $x$ yerine 0 konunca sonuç 0 olur.

Beş özelliğin hepsi sağlanıyorsa doğru bir polinom bulunmuş demektir.

**Örnek 1.** Üç düğümlü U grafı: $x(x-1)(x-1) = (x^2-2x+1)\,x = x^3-2x^2+x$. Derece 3: üç düğüm var. $|-2|=2$: iki kenar var. İşaretler $+,-,+$. Sabit terim yok.

**Örnek 2.** $K_4$ için çarpanlar iki gruba ayrılır: $(x^2-x)(x^2-5x+6)$. Çarpınca:

$$P(x) = x^4 - 6x^3 + 11x^2 - 6x$$

Derece 4: dört düğüm. $|-6|=6$: altı kenar. İşaretler sırayla değişiyor. Sabit terim yok. Bu polinom doğrudur (ekrandan, 01:25:00).

Hoca çarpmayı katsayı dizileriyle hızlandırmayı da gösterdi: $x^2-5x+6$ için $1\;5\;6$, $x^2-x$ için $1\;1$ yazılır. $1\;5\;6$ bir kez olduğu gibi, bir kez bir basamak kaydırılarak yazılıp toplanır: $1\;6\;11\;6$. İşaretler $+,-,+,-$ diye eklenince $x^4-6x^3+11x^2-6x$ elde edilir.

> **Hocanın vurgusu:** En az renk sayısı ya da en az renkle kaç farklı boyama yapılabileceği sorulursa polinomun çarpanlı hali, örneğin $x(x-1)(x-2)(x-3)$, yeterlidir ve en kolayıdır. "Polinomu test edin, özelliklere uygunluğunu gösterin" denirse açık hal yazılıp beş özellik tek tek gösterilmelidir.

## 7. Silme-Birleştirme Yöntemi (Deletion Contraction)

Bilinen graf türlerine benzemeyen bir grafın polinomunu bulmak için graf, kenar silme ya da ortak düğüm üzerinden işlem yapılarak bilinen graflara dönüştürülür.

### 7.1 İki işlem

Grafın içinde bir $u$ ve bir $v$ düğümü seçilsin; grafın geri kalanı önemli değildir.

- **Kenar silme ($G-e$):** $u$ ile $v$ arasındaki $e$ kenarı çıkarılır. $u$ ve $v$ yerinde kalır ama artık komşu değildir. Önceden aynı rengi alamayan bu iki düğüm artık aynı rengi alabilir.
- **Birleştirme ($G \setminus e$):** $u$ ile $v$ üst üste yapıştırılmış gibi tek düğüm yapılır. Bu başka bir graftır.

### 7.2 Teorem

Bir grafın kromatik polinomu, $uv$ kenarı silinerek elde edilen grafın polinomundan $u$ ile $v$ birleştirilerek elde edilen grafın polinomunun çıkarılmasıyla bulunur (ekrandan, 00:45:00):

$$P_k(G) = P_k(G-e) - P_k(G \setminus e)$$

Mantığı şudur: kenar silinince $u$ ve $v$ aynı renge boyanabilir hale gelir; $P(G-e)$ bu yüzden fazladan boyamalar sayar. Fazladan sayılanlar tam olarak $u$ ile $v$'nin aynı renkte olduğu boyamalardır ve bunlar birleştirilmiş grafın boyamalarıyla birebir aynıdır. Fazla sayılan kısım çıkarılarak doğru sayı bulunur.

Hoca bunu kümelerdeki içerme-dışlama (inclusion-exclusion) ilkesine benzetti. Üç kümenin Venn şemasında yalnız A'ya, B'ye, C'ye ait bölgeler $A$, $B$, $C$; ikili kesişimler $x$, $y$, $z$; üçlü kesişim $t$ olsun (ekrandan, 00:45:00). 1 numaralı küme $A+x+y+t$, 2 numaralı küme $B+y+t+z$, 3 numaralı küme $C+x+t+z$ olur. Üç kümenin toplamında ikili kesişimler iki kez, üçlü kesişim üç kez sayılır; birleşimi bulmak için fazladan sayılanlar çıkarılır. Silme-birleştirmede de kenar koparılınca birden fazla renk alabilen bağlantısız düğümlerin fazladan sayımı geri alınır.

> **Ek bilgi (derste anlatılmadı):** Teoremin ispatı şöyle özetlenebilir. $G-e$ grafının $k$ renkle her boyamasında $u$ ve $v$ ya farklı renktedir ya da aynı renktedir. Farklı renkte olanlar tam olarak $G$'nin boyamalarıdır. Aynı renkte olanlar, $u$ ile $v$ birleştirilmiş grafın boyamalarıyla birebir eşleşir. Bu yüzden $P(G-e) = P(G) + P(G\setminus e)$ olur; bu eşitlik düzenlenince teorem elde edilir.

### 7.3 İşlemin tekrarı

Bir kez silmek çoğu zaman yetmez. Oluşan yeni grafta yine bir kenar silinir, onun içinden yine bir kenar silinir; parçaların hepsi bilinen graflardan birine benzeyene kadar işlem tekrarlanır. Algoritmanın karmaşıklığı buradan gelir. Hangi kenarın silineceği serbesttir; mantıklı olan, grafı en kolay bilinen grafa dönüştürecek kenarı seçmektir. Sıra kötü seçilse de graf sonunda en basit hale gelir, yalnızca koparma sayısı artar.

### 7.4 Örnek: $K_4$'ün silme-birleştirmeyle çözümü

Hoca $K_4$'ü (düğümler 1, 2, 3, 4) çizim ekranında adım adım çözdü (ekrandan, 00:55:00 ve 01:00:00):

- **Adım 1.** Köşegenlerden biri (1-4) silinir. Silinmiş graf "bir köşegeni olan kare"dir. Birleştirilmiş grafta 1 ile 4 aynı düğüm olur; 2 ve 3 ile birlikte bir üçgen oluşur. Bu üçgene $a$ denir.
- **Adım 2.** "Bir köşegeni olan kare"den diğer köşegen (2-3) silinir. Silinmiş graf bir karedir (4 düğümlü döngü). Birleştirilmiş grafta 2 ile 3 tek düğüm olur; 1 ve 4 bu düğüme bağlı kalır ve üç düğümlü bir yol ortaya çıkar. Buna $b$ denir.
- **Adım 3.** Kareden bir kenar silinir. Silinmiş graf dört düğümlü bir yoldur ($c$). Birleştirilmiş grafta silinen kenarın iki ucu tek düğüm olur ve bir üçgen oluşur ($d$).

Yerine koyunca:

$$P(K_4) = c - d - b - a$$

Hoca polinomları öğrencilere sordu:

- $c$ dört düğümlü yoldur. Bir öğrenci $x(x-1)$ dedi; hoca bunun iki düğümlü bir graf için geçerli olduğunu, dört düğümde $x(x-1)^3$ yazılacağını gösterdi: $c = x(x-1)^3$.
- $d$ üçgendir: $d = x(x-1)(x-2)$.
- $b$ üç düğümlü yoldur: $b = x(x-1)^2$.
- $a$ üçgendir: $a = x(x-1)(x-2)$. $a$ ile $d$ aynı graftır.

$$P(K_4) = x(x-1)^3 - x(x-1)(x-2) - x(x-1)^2 - x(x-1)(x-2)$$

Ortak çarpanlar alınır. İlk ve üçüncü terimden $(x-1)^2$ parantezine alınınca $(x-1)^2\,[x(x-1) - x]$ kalır. İkinci ve dördüncü terim aynı olduğu için $-2x(x-1)(x-2)$ yazılır:

$$P(K_4) = (x-1)^2\,[x(x-1) - x] - 2x(x-1)(x-2)$$

- $x=0,1,2$ için 0.
- $x=3$: ilk kısım $2^2\cdot(3\cdot2-3)=4\cdot3=12$, ikinci kısım $2\cdot3\cdot2\cdot1=12$; fark 0. Hoca önce önündeki $-2$'yi gözden kaçırıp 24 buldu, bir öğrencinin uyarısıyla $12-12=0$ olduğunu düzeltti.
- $x=4$: ilk kısım $3^2\cdot(4\cdot3-4)=9\cdot8=72$, ikinci kısım $2\cdot4\cdot3\cdot2=48$; fark $72-48=24$.

Açık hali yine $x^4-6x^3+11x^2-6x$'tir ve sonuç doğrudan çarpma kuralıyla bulunanla aynıdır: en az 4 renk, 24 boyama (python ile doğrulandı).

## 8. Ortak Nokta Yöntemi

Kenar silme bazen uzun sürer. Toplamanın tersi çıkarmaysa çarpmanın tersi de bölmedir mantığından yola çıkan ikinci bir yöntem vardır: bir graf, iki basit grafın bir ortak noktayla birleştirilmesinden oluşmuş olabilir.

Slayttaki kural (ekrandan, 01:05:00): Eğer bir graf noktasal veya çizgisel bir graf ile ayrılırsa, kromatik polinom bu ortak noktaya göre çarpım ve bölüm cinsinden yazılabilir:

$$P(G) = \frac{P(G_1)\cdot P(G_2)}{P(\text{ortak parça})}$$

İki parçanın polinomları çarpılır; ortak parça iki kez sayıldığı için onun polinomuna bölünür. Bu da içerme-dışlama mantığıdır.

### 8.1 Örnek: ortak kenarlı iki üçgen

Düğümler 1, 2, 3, 4; kenarlar 1-2, 1-4, 2-4, 2-3, 3-4 olsun. Kenar silmeyle önce bir kenar, sonra açılan graftan bir kenar daha silinerek çözülebilir. Ama graf, 2-4 çizgisel grafı üzerinden birleşmiş iki üçgen gibidir:

- Üst üçgen (1, 2, 4): $x(x-1)(x-2)$.
- Alt üçgen (2, 3, 4): $x(x-1)(x-2)$.
- Ortak parça (2-4 kenarı): $x(x-1)$.

$$P(G) = \frac{x^2(x-1)^2(x-2)^2}{x(x-1)} = x(x-1)(x-2)^2 = x^4-5x^3+8x^2-4x$$

Kontrol: 4 düğüm var, 5 kenar var, işaretler sırayla değişiyor, sabit terim yok. En az renk sayısı için çarpanlı hal daha rahattır: $x=0,1,2$ için 0; $x=3$ için $3\cdot2\cdot1^2=6$. Yani en az 3 renk ve 6 farklı boyama.

Hoca açık hali de $x=3$ ile denetletti: $3^4 - 5\cdot3^3 + 8\cdot3^2 - 4\cdot3 = 81-135+72-12 = 6$. Ders sırasında $3^4$ önce yanlışlıkla 243 alındığı için sonuç tutmadı; 81 ile yeniden hesaplanınca 6 çıktı ve slayttaki polinomun doğru olduğu görüldü.

### 8.2 Her adımda tek hamle

> **Hocanın vurgusu:** Her seferinde tek bir hamle yapılır. Önce bir kenar çıkarılır, sonra oluşan graftan bir kenar daha çıkarılır; tek seferde birden fazla şey çıkarılmaz. En çok yapılan hata budur. Soru bir metin (senaryo) olarak da gelebilir; önce metinden graf çıkarılır, sonra ya kenar kopararak ya da ortak noktaları bularak adım adım ilerlenir.

Ortak nokta yöntemi kenar koparmaya gerek bırakmayabilir, ama burada da her adımda tek hamle yapılır. Ortak noktayla ayrılan parçalardan biri hâlâ karmaşıksa onda da kenar silmek gerekebilir. Örneğin ortak kenarlı üçgen grafına bir kenar daha eklenseydi iki üçgen daha çıkar ve yeni bir ortak kenar kullanılabilirdi.

### 8.3 Örnek: kum saati grafı

Üstte bir üçgen, altta bir üçgen vardır ve ikisi tek bir ortak noktayla tutturulmuştur (ekrandan, 01:20:00). Ortak parça noktasal graftır, polinomu $x$'tir:

$$P(G) = \frac{x^2(x-1)^2(x-2)^2}{x} = x(x-1)^2(x-2)^2 = x^5-6x^4+13x^3-12x^2+4x$$

$x^5$: 5 düğüm; $|-6|$: 6 kenar; işaretler sırayla değişiyor; sabit terim yok. $x=0,1,2$ için 0; $x=3$ için $3\cdot2^2\cdot1^2=12$. En az 3 renk ve 12 farklı boyama.

Açık hal de hesap makinesiyle denetlendi: $243 - 6\cdot81 + 13\cdot27 - 12\cdot9 + 4\cdot3 = 243-486+351-108+12 = 12$. İki hal aynı sonucu verir. Hoca önceki yıllarda slayttaki katsayılardan birinin yanlış girildiğini, bunun düzeltildiğini belirtti.

### 8.4 Örnek: tekerlek grafı $W_3$

Slayttaki bir örnekte $K_3$'ün ortasına bir düğüm konup her köşeye bağlanmıştır ($W_3$). Bir kenar koparılınca birleştirilmiş parça bir üçgendir: $x(x-1)(x-2)$. Silinmiş parça ise iki üçgenin bir çizgisel graf üzerinden birleşmesidir; onu açmak için yeniden kenar koparmaya gerek yoktur, ortak nokta formülü uygulanır. $A = x(x-1)(x-2)$ denirse silinmiş parça $A^2 / [x(x-1)]$, sonuç $A^2/[x(x-1)] - A$ olur. Sadeleştirince $x(x-1)(x-2)(x-3)$ bulunur.

Bu graf aslında $K_4$'tür: her nokta her noktaya bağlıdır. Ortadaki düğüm bir köşeye taşınıp kenarlar düzeltilirse $K_4$'ün aynısı elde edilir, yani iki graf izomorfiktir. En az 4 renk gerekir ve 4 renkle 24 boyama vardır. İkinci katsayı $-6$: 6 kenar var.

### 8.5 Beş düğümlü örnek ve küp grafı

Hoca beş düğümlü bir graf üzerinde de kenarları sırayla çıkararak ilerledi. Ortak nokta adımlarının ardından birbirinden ayrılmış bir sarkık (pendant) düğüm kalır; bu düğüme $x$ renk verilebilir. Sonuçta derecesi 5 olan, 8 kenarı gösteren, sabit terimi olmayan ve işaretleri sırayla değişen bir polinom bulunduğu söylendi. <!-- BELİRSİZ: bu örneğin grafı ve ara adımları karelerde yok (01:27:50-01:29:30); hoca ara adımları atladı. 5 düğüm ve 8 kenar büyük olasılıkla dört kenarlı tekerlek grafına (W4) karşılık gelir; onun polinomu x^5-8x^4+24x^3-31x^2+14x olur (python ile sayılarak bulundu). -->

Son örnek küp grafıdır (ekrandan, 01:30:00). Bu tür üç boyutlu bir grafta önce bir yerden, sonra başka bir yerden kenar koparılır; graf iki boyuta, sonra tek boyuta inene kadar devam edilir. Alttaki kare üsttekine dört direkle bağlıdır. Tek bir direk olsaydı ortak nokta kuralı uygulanabilirdi, ama dört ortak noktayla ilgili bir kural yoktur; ortak nokta tek olmalıdır. Bu yüzden direkler sırayla koparılır ve tek bir ortak nokta kalınca kural uygulanır. Hoca bu örneği çalışma sorusu olarak bıraktı (aşağıdaki Örnek Sorular'a bakınız).

## 9. Ağaçlar ve Temel Terimler

Graflarda yürüme yaparken yol (path) kavramı görülmüştü: bir düğümden başlayıp diğerine, ondan diğerine geçilir; başlangıç noktasına geri dönülmüyorsa bu bir yoldur, dönülüyorsa döngüdür (cycle). Başlanılan noktaya geri gelmeden oluşturulan grafın özel hali, yani döngü içermeyen graf ağaçtır. Ağaç basit bir graftır. Herhangi iki $v$ ve $w$ düğümü arasında mutlaka bir yol olmalı ve graf döngü içermemelidir.

### 9.1 Köklü ağaç, seviye ve yükseklik

Düğümlerden biri kök (root) seçilirse, yani her şey ondan türüyormuş gibi düşünülürse köklü ağaç elde edilir. Bir düğümün seviyesi, o düğümden köke kadar olan yolun uzunluğudur. Slayttaki örnekte köke üç adımla ulaşılan bir düğümün seviyesi 3, köke doğrudan bağlı düğümlerin seviyesi 1'dir. Seviyeler listelenirse (1, 1, beş tane 2, 3, 3 gibi) bunların en büyüğü ağacın yüksekliğini (derinliğini) verir.

Ağaçlar bir "eğer" kuralı gibi çalışır: değer şöyleyse bu tarafa, böyleyse öbür tarafa gidilir. En basit kullanım yeri ikili arama ağaçlarıdır.

### 9.2 Terimler

Hoca ağaç terimleriyle ilgili ayrıca bir doküman paylaştığını söyledi. Terimler:

- **Kök (root):** Ağaçta en tepede duran düğüm. Seviyesi 0'dır.
- **Kenar (edge):** İki düğümü bağlayan bağ.
- **Ebeveyn (parent):** En az bir çocuğu olan düğüm. Örneğin B ve C'nin ebeveyni A'dır.
- **Çocuk (child):** Bir ebeveynden türeyen düğüm. B ve C, A'nın çocuklarıdır.
- **Ata (ancestor) ve torun (descendant):** Çocuğun çocuğu torundur.
- **Kardeş (sibling):** Aynı ebeveynden türeyen düğümler. Aynı seviyede olmak yetmez; aynı atadan gelmeleri gerekir. Bir seviyede birden fazla kardeş ailesi olabilir.
- **Yaprak / uç düğüm (leaf, terminal):** Kendisinden çocuk çıkmayan düğüm.
- **Ara düğüm (internal):** Uç düğüm olmayan düğüm. Slayttaki örnekte 4 ara ve 4 uç düğüm vardı.
- **Alt ağaç (subtree):** Bir düğümün altındaki düğümlerden oluşan ağaç.
- **Derece:** Bir düğümün çocuk sayısı. Örneğin üç çocuğu olan B'nin derecesi 3'tür. Hoca derece ile seviyeyi önce karıştırdığını söyleyip düzeltti.
- **Yol:** A'dan B'ye, B'den E'ye, E'den J'ye gidilen bir yol olabilir.

### 9.3 Ağaçların karakterizasyonu

**Teorem.** $n$ düğümlü bir $T$ grafı için şunlar denktir:

- $T$ bir ağaçtır.
- $T$ bağlantılı ve döngüsüzdür (acyclic).
- $T$ bağlantılıdır ve $n-1$ kenarı vardır.
- $T$ döngüsüzdür ve $n-1$ kenarı vardır.

Bağlantılı olmak, düğümlerin bir şekilde birbirine bağlı olması demektir. $n$ düğümü olup hiçbiri birbirine bağlı olmayan bir graf ağaç değildir. Birden fazla ağaçtan oluşan yapıya orman (forest) denir. 4 düğümlü bir ağaçta en fazla 3 kenar olabilir; 4. kenar eklenirse bir döngü oluşur ve yapı ağaç olmaktan çıkar.

## 10. İkili Ağaçlar ve İfade Ağaçları

### 10.1 İkili ağaç

Bir ikili ağaçta her düğüm en fazla iki çocuğa sahiptir; bir düğümün 0, 1 ya da 2 çocuğu olabilir (ekrandan, 01:40:00). Bir ikili ağacın alt ağaçları da ikili ağaçtır; yapı yinelemelidir (recursive). Kökün sol tarafındaki çocuğa sol çocuk (left), sağ tarafındakine sağ çocuk (right) denir.

Slayttaki ağaçta kök $a$, çocukları $b$ ve $c$'dir. $b$'nin çocukları $d$ ve $e$; $e$'nin tek çocuğu $h$; $c$'nin çocukları $f$ ve $g$; $f$'nin tek çocuğu $i$; $g$'nin tek çocuğu $j$'dir (ekrandan, 01:40:00):

```text
a
├── b
│   ├── d
│   └── e
│       └── h
└── c
    ├── f
    │   └── i
    └── g
        └── j
```

<!-- BELİRSİZ: hoca bu bölümde "D sağ çocuk içermiyor, H sol çocuk içermiyor, B, F, G, I yapraklardır" dedi; bu ifadeler karedeki ağaçla uyuşmuyor, büyük olasılıkla başka bir slayttaki ağaçtan söz edildi. -->

### 10.2 İfade ağaçları

Önceki derslerde infix, postfix ve prefix ifadeler görülmüştü:

- **Infix:** Operatör ortadadır, günlük hayatta kullanılan biçimdir: $a+b$. İşlem önceliği gerekirse parantezle sağlanır.
- **Postfix:** Operatör sondadır: $ab+$. Parantez kullanılmaz.
- **Prefix:** Operatör baştadır: $+ab$.

Aynı ifadeler ağaçla da gösterilir; ağaçtaki karşılıkları in-order, post-order ve pre-order okumadır. Yerleştirme kuralı şudur: operatörler ara düğüm, işlenenler (operand) uç düğüm olmak zorundadır. $a+b$ hangi biçimde verilirse verilsin ağacı aynıdır: kökte $+$, solda $a$, sağda $b$. Bir infix, postfix ya da prefix ifade verildiğinde önce ağaca yerleştirilir; sonra istenen okuma doğrudan ortaya çıkar.

Ağaçta hareket imkanı yığından fazladır. Yığında yalnızca tepeye eklenir ya da tepeden çıkarılır; ağaçta ise bir düğümden birden fazla yöne gidilebilir. Programlama dillerinin derleyicilerindeki ayrıştırma ağaçları (parse tree) bu yapılardan yararlanır.

> **Hocanın vurgusu:** Kitaplarda ve internette "infix: sol-kök-sağ, prefix: kök-sol-sağ" gibi kalıplar ezberletilir. Bunun yerine $a+b$, $ab+$, $+ab$ biçimlerini bilmek, operatörleri ara düğüme, işlenenleri yapraklara yerleştirmek ve kuralı yinelemeli uygulamak yeterlidir.

### 10.3 Slayttaki örnekler

Slaytta üç ifade ağacı vardı (ekrandan, 01:45:00):

| Infix | Ağaç (kök ve çocukları) | Postfix | Prefix |
|---|---|---|---|
| $a-b$ | $-$ ; $a$, $b$ | $a\,b\,-$ | $-\,a\,b$ |
| $a-b/c$ | $-$ ; $a$, $(/ ;\, b, c)$ | $a\,b\,c\,/\,-$ | $-\,a\,/\,b\,c$ |
| $(a-b)*c$ | $*$ ; $(- ;\, a, b)$, $c$ | $a\,b\,-\,c\,*$ | $*\,-\,a\,b\,c$ |

$a-b/c$ ifadesinde bölme önce yapılacağı için $b/c$ alt ağaç olur ve kökün sağ çocuğuna yerleşir. Postfix okurken gidebildiğin kadar sola gidilir: $a$ yazılır. Sonra kökün sağına geçilir; orada yeni bir küçük ağaç vardır, aynı algoritma yinelemeli uygulanır: $b$, $c$, $/$. En sonda kök: $-$. Prefix'te önce kök ($-$), sonra sol ($a$), sonra sağ alt ağacın kökü ($/$) ve onun çocukları ($b$, $c$) yazılır. Bu prefix ifade değerlendirilirken önce $b/c$ hesaplanır, sonra $a$'dan çıkarılır.

$(a-b)*c$ ifadesinde parantez yüzünden önce $a-b$ yapılır; bu yüzden $-$ alt ağacı kökün sol çocuğudur. Postfix: sola, sola gidilir, $a$; solun sağı $b$; bir üste çıkılır $-$; kökün sağı $c$; en sonda kök $*$.

## 11. İkili Arama Ağaçları

### 11.1 Ağaç türlerinin sırası

Ders boyunca ağaç türleri adım adım özelleştirildi: ağaç, köklü ağaç, ikili ağaç, tam ikili ağaç ve ikili arama ağacı.

### 11.2 Aynı düğüm sayısı, farklı yükseklik

Aynı sayıda düğümü olan ağaçların yükseklikleri farklı olabilir. Sol ve sağ taraftaki yükseklikleri birbirine yakın olan ağaçlara dengeli ağaç denir; bunlarda veri aramak daha kolaydır. 1, 2, 3, 4, 5, 6 gibi sıralı sayılar sırayla yerleştirilirse ağaç dümdüz bir zincir olur ve bir diziden farkı kalmaz. Bu, ağaçların dezavantajlarından biridir.

### 11.3 Tam ikili ağaç

Uç düğümler dışındaki her düğümün iki çocuğu varsa ağaca tam ikili ağaç (full binary tree) denir. Heap veri yapısı buna benzer bir yapıdır.

- $i$ ara düğüm varsa $i+1$ uç düğüm vardır. Slayttaki örnekte 4 ara, 5 uç düğüm vardı.
- $i$ ara düğüm varsa toplam düğüm sayısı $2i+1$'dir. Bir düğüm ya ara düğüm ya uç düğüm olduğu için $i + (i+1) = 2i+1$.
- $t$ uç düğümlü bir ağacın yüksekliği $\log_2 t$ ile ilişkilidir. Hoca 16 uç düğüm için $\log_2 16 = 4$ örneğini verdi.

> **Ders sonrası not:** Hoca yüksekliğin "4 olabilir veya 4'ten küçük olabilir" dediğini söyledi. İkili bir ağaçta $h$ yüksekliğinde en fazla $2^h$ yaprak bulunabildiği için $t$ yapraklı bir ağacın yüksekliği büyük olasılıkla $h \ge \lceil \log_2 t \rceil$ olmalıdır; 16 yaprak için yükseklik en az 4'tür.

### 11.4 İkili arama ağacına ekleme

İkili arama ağacında (Binary Search Tree, BST) veriler belli bir algoritmaya göre yerleştirilir ve aranır. Ağaca eklenen ilk veri kök olur. Sonraki her veri kökten başlayarak karşılaştırılır: düğümdeki değerden büyükse sağa, küçükse sola gidilir ve boş bir yer bulununca oraya yerleştirilir. Ağacı dengeleme gibi bir dert yoktur, doğrudan eklenir.

Örnek dizi: 8, 17, 3, 6, 5, 15.

- 8 köke gelir.
- 17, 8'den büyük: kökün sağ çocuğu.
- 3, 8'den küçük: kökün sol çocuğu.
- 6, 8'den küçük, 3'ten büyük: 3'ün sağ çocuğu.
- 5, 8'den küçük, 3'ten büyük, 6'dan küçük: 6'nın sol çocuğu.
- 15, 8'den büyük, 17'den küçük: 17'nin sol çocuğu.

6 aranırken kökten başlanır: 6, 8'den küçük, sola gidilir; 3'ten büyük, sağa gidilir ve 6 bulunur.

**Soru:** 9 eklenirse ne olur? **Cevap:** 9, 8'den büyük, sağa gider; 17'den küçük, sola gider; 15'ten küçük, 15'in sol çocuğu olur.

**Soru:** 17 bir kez daha eklenirse ne olur? **Cevap:** Normalde büyüktür/küçüktür kuralı işler. Algoritmada eşit durum "büyük veya eşit" diye yazılırsa yeni 17 sağa gider: 8'den büyük, sağa; 17'ye büyük veya eşit, 17'nin sağ çocuğu olur. "Küçük veya eşit" diye yazılsaydı sol tarafa gönderilirdi. Sol taraflar her zaman küçükler, sağ taraflar büyükler olarak kalır.

```text
8
├── 3
│   └── (sağ) 6
│       └── (sol) 5
└── 17
    ├── (sol) 15
    │   └── (sol) 9
    └── (sağ) 17
```

BST yalnızca sayılarla kullanılmaz. Slayttaki örnekte "Computers are an important technological tool" cümlesinin kelimeleri alfabetik sırayla yerleştirildi (ekrandan, 02:10:00): COMPUTERS kök olur; ARE, C'den önce geldiği için sola; AN, ARE'den önce geldiği için ARE'nin soluna; IMPORTANT, COMPUTERS'tan sonra geldiği için sağa; TECHNOLOGICAL, IMPORTANT'ın sağına; TOOL, TECHNOLOGICAL'ın sağına yerleşir.

### 11.5 Dengesizlik ve dengeli ağaç

BST'nin tek sıkıntısı dengesiz olabilmesidir. 1, 2, 3, 4, 5 sırayla eklenirse her sayı bir öncekinin sağına gider ve diziden farksız, dümdüz bir ağaç oluşur. Diziyi önceden karıştırmak (shuffle) ağacın daha dengeli olma ihtimalini artırır ama bunu garanti etmez.

**Tanım.** Yüksekliği $h$ olan bir ağacın bütün yapraklarının seviyesi $h$ ya da $h-1$ ise ağaç dengelidir.

- Yüksekliği 3 olan ve yapraklarının seviyeleri 2 ya da 3 olan bir ağaç dengelidir.
- Yüksekliği 4 olan ve yaprakları 1, 2, 3, 4 seviyelerine dağılmış bir ağaç dengesizdir.

BST'yi dengeli tutmak için ağaç belli aralıklarla güncellenir. Bunu yapan özel türler AVL ağacı ve kırmızı-siyah (red-black) ağaçtır. Hoca bunların kodunun bu derste yazdırılmayacağını, algoritmalarının veri yapıları dersinde görüleceğini belirtti; bir görselleştirme sitesinde kısa bir gösterim yaptı:

- Düz BST'ye 1, 2, 3 sırayla eklenince ağaç sağa doğru dümdüz uzar. 3 aranırken önce köke, sonra sağ, sağ diye gidilir.
- AVL ağacında 1 ve 2 varken ağaç hâlâ dengelidir (yükseklik 2, yapraklar 1 ya da 2 seviyesinde). 3 eklenince yükseklik 3 olur, yaprak seviyeleri 1, 2, 3'e yayılır ve denge bozulur. Algoritma ortadaki düğümü (2) köke alır.
- Sonra 25 ve 30 eklendiğinde yine büyükler sağa, küçükler sola kuralıyla eklenir; denge bozulduğunda ağaç üzerinde bir döndürme (rotation) yapılarak denge yeniden kurulur.

Hoca kendi elle yaptığı bir dengeleme örneğinde (1, 3, 4, 5, 6, ... eklemeleri) hangi düğümün neden yer değiştirdiğine dair açık bir algoritma olmadığını, ağaçların göz kararı dengelendiğini, ama her adımda ağacın yine bir BST olduğunu vurguladı. Düzgün algoritmalar AVL ve kırmızı-siyah ağaçlarda tanımlıdır. <!-- BELİRSİZ: 02:16:58-02:21:01 arasındaki elle dengeleme adımları (5 ile 4'ün, 16 ile 17'nin yer değiştirmesi vb.) karelerde görülmedi; ayrıntıları nota alınmadı. -->

### 11.6 Ağacın dizide saklanması

Bir ağaç bilgisayarda ya bağlı listeyle (linked list) ya da diziyle saklanır. Dizi gösteriminde, indisler 1'den başlıyorsa (ekrandan, 02:25:00):

- Kök dizinin 1. elemanındadır.
- $i$. düğümün sol çocuğu $2i$, sağ çocuğu $2i+1$ indisindedir.
- $j$. düğümün ebeveyni $\lfloor j/2 \rfloor$ indisindedir. Örneğin 7'nin ebeveyni $\lfloor 7/2\rfloor = 3$, 3'ün ebeveyni $\lfloor 3/2\rfloor = 1$; 6, 12 ve 13 için de $\lfloor j/2 \rfloor$ alınır.
- Boş yerlere, pozitif sayılar saklanıyorsa 0, $-1$ ya da başka bir işaret konur. Örneğin 7. düğümün sağ çocuğu olmadığı için 14. indiste 0 durur.

C dilinde indisler 0'dan başladığı için formüller buna göre ayarlanır.

> **Ders sonrası not:** Hoca önce "sağ çocuk $2i$, sol çocuk $2i+1$" dedi; ekleme örneği sırasında bunun ters söylendiğini fark edip düzeltti. Doğrusu sol çocuk $2i$, sağ çocuk $2i+1$'dir (slayttaki dizi de buna uygundur).

**Örnek.** 23, 13, 19, 47, 11, 43, 7, 29, 52 dizisi sırayla BST'ye ve onun dizisine yerleştirilir (ekrandan, 02:25:00):

- 23 boş diziye, 1. indise (kök).
- 13, 23'ten küçük: kökün sol çocuğu, $2\cdot1=2$. indis.
- 19, 23'ten küçük, sola (2. indis, 13); 13'ten büyük, sağa: $2\cdot2+1=5$. indis.
- 47, 23'ten büyük: kökün sağ çocuğu, 3. indis.
- 11, 23'ten küçük (2. indis, 13), 13'ten küçük: $2\cdot2=4$. indis.
- 43, 23'ten büyük (3. indis, 47), 47'den küçük: $2\cdot3=6$. indis.
- 7, 23'ten küçük, 13'ten küçük, 11'den küçük: $2\cdot4=8$. indis.
- 29, 23'ten büyük, 47'den küçük, 43'ten küçük: $2\cdot6=12$. indis.
- 52, 23'ten büyük, 47'den büyük: $2\cdot3+1=7$. indis.

| İndis | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 | 13 | 14 | 15 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Değer | 23 | 13 | 47 | 11 | 19 | 43 | 52 | 7 | 0 | 0 | 0 | 29 | 0 | 0 | 0 |

Mantığı yinelemelidir: her adımda düğümle karşılaştırılır, ilgili çocuğun indisine gidilir; o indis doluysa onun çocuklarına bakılır, boşsa veri oraya yazılır.

**Soru:** Ortanca elemanı bulup ağacı ona göre kurmak daha kolay olmaz mı? **Cevap:** BST'nin tanımı ilk gelen verinin kök olmasıdır; tanımı değiştiremeyiz. Ortanca elemanla kurulan bir ağaç ikili arama ağacı sayılmaz. Böyle bir yöntem "optimize edilmiş" bir ağaç olarak önerilebilir ve üstünlüğü bir yayında kanıtlanırsa başkaları da kullanabilir, ama ona BST denmez.

## 12. Ağaçlarda Gezinme

### 12.1 İkili ağaçlarda gezinme

Slaytta düğümleri okunma sırasına göre numaralanmış ağaçlar vardı (ekrandan, 02:30:00 ve 02:35:00):

- **Pre-order (önden sıralı), $+ab$ mantığı:** Önce kök, sonra sol alt ağaç, sonra sağ alt ağaç. Ağaçta kök 1; sol çocuk 2 ve onun yaprakları 3, 4; sağ çocuk 5 ve onun yaprakları 6, 7. Kök 1 yazılır; sola gidilir, 2 kendisi bir kök olduğu için yazılır; 3'ün çocuğu yok, yazılır; sonra 4. Sol alt ağaç bitince sağa geçilir: 5, 6, 7. Okuma: 1 2 3 4 5 6 7.
- **In-order (içten sıralı), $a+b$ mantığı:** Gidebildiğin kadar sola gidilir. Ağaçta kök 4; sol çocuk 2 ve yaprakları 1, 3; sağ çocuk 6 ve yaprakları 5, 7. Okuma: 1 2 3 4 5 6 7.
- **Post-order (sondan sıralı), $ab+$ mantığı:** Önce sol, sonra sağ, en son kök. Slayttaki ağaçta yine okuma 1'den 7'ye çıkar.

Numaralar her ağaçta okuma sırasına göre verildiği için hepsinde 1'den 7'ye bir dizi çıkar; sonuçların aynı olması yanıltmamalıdır.

Reverse post-order, post-order'ın tersi bir okumadır. Hoca bunun çok kullanılmadığını, üzerinde durmaya gerek olmadığını söyledi. <!-- BELİRSİZ: hoca reverse post-order için önce "+AB", sonra "+BA" dedi; tanım altyazıda net değil. -->

### 12.2 Sınav sorusu örneği: $\dfrac{\sqrt a + \sqrt b}{a-b}$

Hoca daha önce gösterilen bir sınav sorusunu ağaçla çözdü (ekrandan, 02:40:00). Önce ifade infix olarak yazılır: kök almak 0,5 üssü olduğundan $(a \wedge 0.5 + b \wedge 0.5)/(a-b)$.

Ağaç:

```text
/
├── +
│   ├── ^
│   │   ├── a
│   │   └── 0.5
│   └── ^
│       ├── b
│       └── 0.5
└── -
    ├── a
    └── b
```

- **Prefix (pre-order):** $/\;+\;\hat{}\;a\;0.5\;\hat{}\;b\;0.5\;-\;a\;b$. Kökten başlanır, $/$ yazılır; sola gidilir, $+$; yine sola, $\hat{}$; onun solu $a$, sağı $0.5$. Sonra sağ taraftaki $\hat{}\;b\;0.5$; en sonda kökün sağındaki $-\;a\;b$. $1/2$ yazılsaydı o da bir bölme alt ağacı olurdu.
- **Postfix (post-order):** $a\;0.5\;\hat{}\;b\;0.5\;\hat{}\;+\;a\;b\;-\;/$.

Ağaç prefix'ten de geri kurulabilir. Prefix ifade sondan okunur: önce $-ab$ ile $a-b$, sonra $\hat{}\,b\,0.5$, sonra $\hat{}\,a\,0.5$; ikisi $+$ ile birleşir; en sonda $+$ ve $-$ alt ağaçları $/$ ile birleşir ve aynı ağaç elde edilir.

### 12.3 Sayısal prefix örneği

$+\;\hat{}\;+\;4\;2\;2\;-\;/\;9\;3\;1$ ifadesi sondan okunur (ekrandan, 02:40:00):

- $/\;9\;3$: $9/3=3$.
- $-\;(\dots)\;1$: $3-1=2$.
- $+\;4\;2$: $4+2=6$.
- $\hat{}\;(\dots)\;2$: $6^2=36$.
- $+$: $36+2=38$.

Prefix'in mantığı sondan alıp gelmektir; postfix verilseydi baştan okunarak ağaç kurulurdu. Ağaç her ifadede aynıdır, yalnızca gezinmeyle elde edilen dizgi farklıdır.

### 12.4 Çok çocuklu ağaçlarda gezinme

Ağaç ikili değilse kurallar şöyle genelleşir (kök $r$, alt ağaçlar soldan sağa $T_1, T_2, \dots, T_n$; ekrandan, 02:45:00):

$$\text{Pre-order: } r\,T_1\,T_2\dots T_n \qquad \text{In-order: } T_1\,r\,T_2\dots T_n \qquad \text{Post-order: } T_1\,T_2\dots T_n\,r$$

Örnek ağaç:

```text
a
├── b
│   ├── e
│   │   ├── j
│   │   └── k
│   │       ├── n
│   │       ├── o
│   │       └── p
│   └── f
├── c
└── d
    ├── g
    │   ├── l
    │   └── m
    ├── h
    └── i
```

- **Pre-order:** a b e j k n o p f c d g l m h i. A'dan sonra B, C, D denmez: B kendisi bir kök olduğu için önce onun alt ağacına, oradan E'ye, J'ye inilir; J'nin çocuğu yoksa kardeşi K'ya ve onun çocukları N, O, P'ye geçilir.
- **In-order:** j e n k o p b f a c l g m d h i. İlk çocuğun alt ağacı yazılır, sonra kök, sonra kalan kardeşler; kural yinelemelidir. Hoca burada önce karıştırıp sonra bu sırayı verdi.
- **Post-order:** j n o p k e f b c l m g h i d a. Önce gidebildiğin kadar sola inilir (J ile başlanır), sonra kardeşler, sonra o seviyenin ebeveyni. <!-- BELİRSİZ: hoca post-order sırasını sözlü olarak eksik okudu (J, K, ..., L, M, G, H, I, D, A); tam sıra kurala göre yazıldı ve elle denetlendi. -->

Hoca, böyle bir ağaç verilip "post-order okumada ilk uğranılacak düğüm hangisidir?" gibi test soruları gelebileceğini söyledi; cevap J'dir.

### 12.5 Prefix ve postfix ifadeden ağaç kurma

$-\;*\;+\;A\;B\;C\;/\;D\;E$ prefix ifadesi sağdan okunur (ekrandan, 02:50:00):

- Önce $/\;D\;E$: $D/E$ alt ağacı (sağ tarafa yazılır).
- Sonra $+\;A\;B$: $A+B$ alt ağacı (sol tarafa).
- $*\;(A+B)\;C$: $A+B$ sol çocuk, $C$ sağ çocuk.
- $-\;(\dots)\;(\dots)$: çarpım sol, bölüm sağ çocuk.

Infix hali $(A+B)*C - D/E$ olur. Post-order okuma: gidebildiğin kadar sola, $A$; solun sağı $B$; tepe $+$; sağı $C$; tepe $*$; sağ alt ağacın en solu $D$, $E$, $/$; en sonda $-$:

$$A\;B\;+\;C\;*\;D\;E\;/\;-$$

Bu postfix ifade verilseydi baştan okunarak aynı ağaç kurulurdu: $A\,B\,+$ ile $A+B$ ($=X$); $X\,C\,*$ okunurken ilk okunan $C$ sağ işlenen, $X$ sol işlenendir; sonra $D\,E\,/$; en sonda bölüm, çarpımdan çıkarılır. Aynı ağaç çıkar. Yığınlarla prefix'ten postfix'e dönüşüm yapılabilir ama uzundur; ağaca dizmek çok daha kolaydır.

Bu tür sorular ya ağacı kurup infix'i yazdırır ya da doğrudan bir biçimden ötekine dönüşüm ister; ikinci durumda da dolaylı olarak ağacın kurulması gerekir. Dönüşümler genelde ikili ağaçlar üzerinde yapılır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): Dört düğümlü tam grafın ($K_4$) renk (kromatik) sayısı kaçtır? $\chi(G)=3$ mü, $\chi(G)=4$ mü?

> **Çözüm:** Her düğüm diğer üçüne komşudur. Düğümlere sırayla 1, 2, 3 numaralı renkler verildikten sonra dördüncü düğüm üçüne de komşu olduğu için 4 numaralı renk gerekir. $\chi(K_4)=4$. Polinomla: $P(x)=x(x-1)(x-2)(x-3)$, $P(3)=0$, $P(4)=24$.

**Soru 2** (ekrandan, 00:25:00): Altıgen ve merkezinden oluşan (merkez her köşeye bağlı) grafın renk sayısı kaçtır?

> **Çözüm:** Merkeze 3 numaralı renk verilir. Çevredeki altı düğüm bir çift döngü oluşturduğu için 1, 2, 1, 2, 1, 2 diye boyanabilir. $\chi(G)=3$.

**Soru 3** (ekrandan, 01:05:00): Düğümleri 1, 2, 3, 4 ve kenarları 1-2, 1-4, 2-4, 2-3, 3-4 olan grafın kromatik polinomunu ortak nokta yöntemiyle bulun. En az kaç renk gerekir? En az renkle kaç farklı şekilde boyama yapılır?

> **Çözüm:** Graf, 2-4 kenarı üzerinden birleşen iki üçgendir. $P(G)=\dfrac{x^2(x-1)^2(x-2)^2}{x(x-1)} = x(x-1)(x-2)^2 = x^4-5x^3+8x^2-4x$. Kontrol: 4 düğüm, 5 kenar, işaretler sırayla değişiyor, sabit terim yok. $G(0)=G(1)=G(2)=0$, $G(3)=6$. En az 3 renkle 6 farklı şekilde boyanır.

**Soru 4** (ekrandan, 01:20:00): İki üçgenin tek bir ortak düğümle birleştiği (kum saati) grafın kromatik polinomunu bulun. En az kaç renk gerekir, kaç farklı boyama vardır?

> **Çözüm:** Ortak parça noktasal graftır ($x$). $P(G)=\dfrac{x^2(x-1)^2(x-2)^2}{x} = x^5-6x^4+13x^3-12x^2+4x$. 5 düğüm, 6 kenar. $G(0)=G(1)=G(2)=0$, $G(3)=12$. En az 3 renkle 12 farklı şekilde boyanır.

**Soru 5** (ekrandan, 01:25:00): $K_4$ grafının kromatik polinomunu açık halde yazın, özelliklerini gösterin; en az renk sayısını ve boyama sayısını bulun.

> **Çözüm:** $K_4 = x(x-1)(x-2)(x-3) = (x^2-x)(x^2-5x+6) = x^4-6x^3+11x^2-6x$. Baş katsayı 1, derece 4 (4 düğüm), $|-6|=6$ kenar, işaretler sırayla değişiyor, sabit terim yok. $x=1,2,3$ için 0, $x=4$ için 24. 4 farklı renkle 24 farklı şekilde boyanır.

**Soru 6** (ekrandan, 01:30:00): Küp grafı (8 düğüm, 12 kenar) minimum kaç renk ile boyanabilir? Adım adım kenar silerek polinomu bulmayı deneyin.

> **Çözüm (derste verilmedi):** Küpün düğümleri, her kenarın iki ucu farklı grupta kalacak şekilde iki gruba ayrılabilir (iki parçalı graf). Bu yüzden en az 2 renk yeter ve 2 renkle 2 farklı boyama vardır. Kromatik polinom $x^8-12x^7+66x^6-214x^5+441x^4-572x^3+423x^2-133x$'tir; $P(1)=0$, $P(2)=2$ (python ile bütün boyamalar sayılarak doğrulandı). Slaytta verilen polinomun $x^5$ ve sonraki terimlerinin katsayıları bu sonuçla uyuşmuyor; slayttaki polinom büyük olasılıkla hatalıdır.

**Soru 7** (derste sözlü, 02:28:23): 23, 13, 19, 47, 11, 43, 7, 29, 52 dizisi sırayla bir ikili arama ağacına (ve dizi gösterimine) eklenirken 5. eklenen eleman (11) kaç kez karşılaştırmadan geçer ve dizinin kaçıncı indisine yerleşir?

> **Çözüm (derste verilmedi):** 11 önce kökteki 23 ile karşılaştırılır (küçük, sola), sonra 2. indisteki 13 ile karşılaştırılır (küçük, sola). 13'ün sol çocuğunun yeri $2\cdot2=4$. indis boş olduğu için 11 oraya yazılır. Yani 2 karşılaştırma yapılır ve 11, 4. indise yerleşir.

**Soru 8** (ekrandan, 02:40:00): $\dfrac{\sqrt a + \sqrt b}{a-b}$ ifadesinin ağacını çizin; pre-order ve post-order görünümünü yazın.

> **Çözüm:** Ağaçta kök $/$; sol alt ağaç $+$ ($a\wedge0.5$ ve $b\wedge0.5$), sağ alt ağaç $-$ ($a$, $b$). Pre-order: $/\;+\;\hat{}\;a\;0.5\;\hat{}\;b\;0.5\;-\;a\;b$. Post-order: $a\;0.5\;\hat{}\;b\;0.5\;\hat{}\;+\;a\;b\;-\;/$.

**Soru 9** (ekrandan, 02:40:00): $+\;\hat{}\;+\;4\;2\;2\;-\;/\;9\;3\;1$ prefix ifadesinin ağacını kurun ve değerini bulun.

> **Çözüm:** Sondan okunur: $9/3=3$, $3-1=2$, $4+2=6$, $6^2=36$, $36+2=38$.

**Soru 10** (ekrandan, 02:45:00): Bölüm 12.4'teki ağaçta post-order okumada ilk uğranılan düğüm hangisidir?

> **Çözüm:** Kökten gidebildiğin kadar sola inilir: a, b, e, j. J'nin çocuğu olmadığı için ilk yazılan düğüm J'dir. Tam post-order: j n o p k e f b c l m g h i d a.

**Soru 11** (ekrandan, 02:50:00): $-\;*\;+\;A\;B\;C\;/\;D\;E$ prefix ifadesinin ağacını çizin ve postfix görünümünü yazın.

> **Çözüm:** Infix: $(A+B)*C - D/E$. Postfix: $A\;B\;+\;C\;*\;D\;E\;/\;-$.

## Dersin Toparlaması

Dersin ilk yarısında graf boyama problemi ele alındı. Sınav programı ve kurul toplantısı gibi planlama problemlerinin düğüm boyamaya nasıl dönüştüğü gösterildi; en az renk sayısı olan kromatik sayı $\chi(G)$ tanımlandı. Ardından boyama sayısını veren kromatik polinom, saymanın çarpma kuralından kuruldu. Noktasal, çizgisel, U, tam ve yıldız grafların polinomları, polinomun beş özelliği (baş katsayı 1, derece = düğüm sayısı, ikinci katsayı = kenar sayısı, sırayla değişen işaretler, sabit terim yok) ve karmaşık graflar için iki yöntem görüldü: silme-birleştirme $P(G)=P(G-e)-P(G\setminus e)$ ve ortak nokta $P(G)=P(G_1)P(G_2)/P(\text{ortak})$. Her adımda tek hamle yapılması özellikle vurgulandı.

İkinci yarıda ağaçlara geçildi: ağacın tanımı ve karakterizasyonu, köklü ağaç terimleri, ikili ve tam ikili ağaçlar, dengeli ağaç, ikili arama ağacına ekleme ve ağacın dizide saklanması ($2i$, $2i+1$, $\lfloor j/2\rfloor$), ifade ağaçları ile pre-order, in-order ve post-order gezinmeler. Sonraki derste ağaçların uygulamalarından Huffman kodlamayla devam edileceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
