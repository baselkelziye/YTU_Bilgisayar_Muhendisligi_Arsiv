# Ders 12 Genişletilmiş Notu: Birliktelik Kuralı Madenciliği: Destek, Güven, Lift, Apriori ve ECLAT

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın. Ders büyük ölçüde İngilizce anlatıldı; altyazının Türkçe kısımlarının çoğu anlamsız Whisper tekrarlarından oluştuğu için bu yerlerdeki içerik slayt ve tahta karelerinden tamamlandı.

## İçindekiler

- 1. Yeni Problem Türü: Birliktelik Kuralı Madenciliği
- 2. Birliktelik Kurallarının Kullanım Alanları
- 3. Pazar Sepeti Analizinde Stratejiler ve Walmart Örneği
- 4. Kural Biçimi ve Öğe Kümesi Kavramları
- 5. Destek ve Güven
- 6. Lift
- 7. Minimum Destek ile Sık Öğe Kümeleri
- 8. Kaba Kuvvet ve Aday Sayısı
- 9. Apriori İlkesi ve Apriori Örneği
- 10. Dikey Veri Düzeni ve TID Listesi Kesişimi
- 11. ECLAT Algoritması
- 12. Maksimal ve Kapalı Sık Öğe Kümeleri
- Örnek Sorular

## 1. Yeni Problem Türü: Birliktelik Kuralı Madenciliği

Önceki haftalarda sınıflandırma ve kümeleme algoritmaları ile bunların nasıl uygulandığı ele alınmıştı. Bu derste yeni bir problem türüne ve buna ait algoritmalara geçildi: birliktelik kuralı madenciliği (association rule mining) (00:03:05).

Slayttaki çıkış noktası, birçok ürünle dolu bir alışveriş sepetidir (ekrandan, 00:05:00). Pazar sepeti analizi (market basket analysis) şu sorulara cevap arar:

- Kim satın alıyor?
- Müşteriler neleri birlikte satın alıyor?
- Müşteriler ürünleri hangi sırayla satın alıyor?

Hoca, pazar sepeti analizinin birliktelik kuralı madenciliğinin pazarlamadaki özel adı olduğunu vurguladı (00:04:29). Yöntem aynıdır; fark yalnız belirli bir alana uygulanmasıdır. Aynı yaklaşım banka ürünlerine ya da biyolojik süreçlere de uygulanabilir. Bu tür analizlerde hangi ürünlerin birlikte pazarlanması ya da bir araya konması gerektiği sorusu öne çıkar.

Birliktelik kuralı madenciliği bu örüntüleri satın alma işlemlerinin listesinden bulur (00:07:01). İşlemlerde müşterinin adı gerekmez; gereken tek bilgi birlikte satılan ürünlerin listesidir. Bunun yanında, bir öğe kümesinin "sık" sayılması için bir eşik değeri de belirlenmelidir.

### 1.1 Raf düzeni üzerine bir soru

Hoca, öğrencilere bir markette kahve almak istediklerinde nasıl davrandıklarını sordu (00:10:44): Rafta aynı üründen çok sayıda görmek mi, az sayıda görmek mi satın almaya daha çok teşvik eder?

**Soru:** Rafta aynı türden çok ürün olması mı, az ürün olması mı tercih edilir? **Cevap:** Bir öğrenci "ne kadar çok o kadar iyi" dedi. Hoca bunu doğruladı: tek bir ürüne ihtiyaç duyulsa bile müşteriler rafta bir marka ya da üründen bolca gördüklerinde onu satın almaya daha yatkın oluyor (00:13:06).

## 2. Birliktelik Kurallarının Kullanım Alanları

Slayta göre birliktelik kuralları müşteri satın alma davranışını kategorize etmek ve harekete geçirilebilir (actionable) bilgi bulmak için kullanılır (ekrandan, 00:10:00):

- Satın alma profilleri
- Her satın alma profilinin kârlılığı
- Pazarlamada kullanım:
  - Mağaza yerleşimi ya da kataloglar
  - Promosyon için ürün seçimi
  - Raf alanı ayırma, ürün yerleşimi

Faydalar slaytı (ekrandan, 00:15:00) üç başlık verir:

- Promosyon ve ürün stratejisi (merchandising strategy) seçimi. Fiyata duyarlı ürünler örneği: İtalyan yemekleri, pizza, turta, Uzak Doğu yemekleri, portakal suyu.
- Tüketici harcama örüntülerini ortaya çıkarma. Korelasyon örneği: portakal suyu ve waffle.
- Ortak promosyon fırsatları.

Hoca, fiyata duyarlı müşteriler belirlenirse bunlara farklı promosyonlar sunulabileceğini söyledi (00:14:34).

Uygulama alanları birçok sektöre yayılır (00:15:08). En yaygın ve en bilinen alan market zincirleri gibi perakende satış noktalarıdır. Telekomünikasyon, bankacılık ve sigortacılık da bu yöntemleri kullanır. Tıpta belirti analizine dair birçok çalışma vardır: hangi hastalıkların ya da genetik bozuklukların benzer belirtiler gösterdiği incelenir; benzer belirtiler, benzer genlerle ya da genetik etkenlerle ilişkili olabilir (00:16:14).

Satın alma profilleri birliktelik kurallarıyla oluşturulabilirse belirli profiller hedeflenebilir (00:17:48). Örneğin promosyon ya da müşteriyle iletişim için en kârlı profillere odaklanılır, en az kârlı profillere indirim ve promosyon verilmez. <!-- BELİRSİZ: Hocanın bu noktada gösterdiği profil tablosundaki tutarlar (altyazıda "$15.24", "$13.41") karelerde görülemedi. -->

## 3. Pazar Sepeti Analizinde Stratejiler ve Walmart Örneği

Pazar sepeti analizinin pazarlamadaki iki stratejisi slaytta şöyledir (ekrandan, 00:20:00):

- **Yakınlık yerleşimi (affinity positioning):** kahve ve kahve makinesi birbirine yakın konur.
- **Çapraz satış (cross-selling):** soğuk algınlığı ilaçları, kâğıt mendil, portakal suyu.

Hoca, kâğıt havlu, portakal suyu, başka içecekler ya da sebzeler gibi farklı türden ürünlerin bile birlikte alınıyorsa daha kolay ulaşılabilecek biçimde konumlandırılabileceğini açıkladı (00:19:37).

Birliktelik kuralı madenciliğinin en ünlü örneği Walmart vakasıdır (00:20:28): Walmart'ın benzer bir analizinde bebek bezi ile bira arasında bir ilişki bulunmuştur. <!-- BELİRSİZ: Hocanın bu ilişkinin nedenine dair açıklaması ve verdiği oran ("60% likelihood", 00:21:41) altyazıda anlaşılmıyor. -->

## 4. Kural Biçimi ve Öğe Kümesi Kavramları

### 4.1 Kural biçimi

Bir birliktelik kuralı şu biçimdedir (ekrandan, 00:25:00):

$$\text{Öncül (Antecedent)} \rightarrow \text{Sonuç (Consequent)}$$

Slayttaki örnekler:

- `buys(x, "computer") → buys(x, "financial management software")`
- `age(x, "30..39") ∧ income(x, "42..48K") → buys(x, "car")`

İkinci örnekte sol taraf iki koşulun birleşimidir: yaşı 30-39 arasında ve geliri 42-48 bin arasında olan biri araba satın alıyor.

### 4.2 Öğe kümesi

Öğe kümesi (itemset) bir ya da daha fazla öğenin topluluğudur (00:25:55). $k$ öğe içeren kümeye $k$-öğe kümesi denir; örneğin {Milk, Bread, Diaper} bir 3-öğe kümesidir.

Sık öğe kümelerini belirlemek için iki kavram tanımlanır (00:26:34):

- **Destek sayısı ($\sigma$):** bir öğe kümesinin işlemlerde kaç kez geçtiği.
- **Destek ($s$):** öğe kümesini içeren işlemlerin oranı.

Bir öğe kümesinin desteği minimum destek eşiğine (minsup) eşit ya da ondan büyükse, ve yalnız bu durumda, ona **sık öğe kümesi** (frequent itemset) denir (00:28:08).

## 5. Destek ve Güven

Slayttaki işlem tablosu şöyledir (ekrandan, 00:30:00):

| TID | Items |
|---|---|
| 1 | Bread, Milk |
| 2 | Bread, Diaper, Beer, Eggs |
| 3 | Milk, Diaper, Beer, Coke |
| 4 | Bread, Milk, Diaper, Beer |
| 5 | Bread, Milk, Diaper, Coke |

Birliktelik kuralı, $X$ ve $Y$ öğe kümeleri olmak üzere $X\to Y$ biçiminde bir çıkarım ifadesidir; örnek: {Milk, Diaper} → {Beer}. Kural değerlendirme ölçütleri:

- **Destek ($s$):** hem $X$'i hem $Y$'yi içeren işlemlerin oranı.
- **Güven ($c$):** $X$'i içeren işlemlerde $Y$'nin ne sıklıkla geçtiği.

$$s=\frac{\sigma(\text{Milk},\text{Diaper},\text{Beer})}{|T|}=\frac{2}{5}=0.4$$

$$c=\frac{\sigma(\text{Milk},\text{Diaper},\text{Beer})}{\sigma(\text{Milk},\text{Diaper})}=\frac{2}{3}=0.67$$

Adım adım: Milk, Diaper ve Beer 3. ve 4. işlemde birlikte geçer, $\sigma=2$; işlem sayısı $|T|=5$. Milk ve Diaper 3., 4. ve 5. işlemde birlikte geçer, $\sigma=3$. (Python ile kontrol edildi.)

Hoca bunları tahtaya genel biçimde yazdı (ekrandan, 00:35:00):

$$\text{Support}=\frac{\sigma(X\cap Y)}{|T|}\in[0,1]\qquad \text{Confidence}=\frac{\sigma(X\cap Y)}{\sigma(X)}\in[0,1]$$

Burada $\sigma(X\cap Y)$, $X$ ile $Y$'nin birlikte geçtiği işlem sayısıdır (birlikte geçiş), $\sigma(X)$ ise sol tarafın geçiş sayısıdır (00:32:18). $X$ her geçtiğinde $Y$ de geçiyorsa güven yüksektir, 1'e çok yakın ya da tam 1'dir. Destek sayısı sıfırsa toplam işlem sayısı milyon da olsa yüz de olsa destek 0 olur; öğe kümesi bütün işlemlerde geçiyorsa destek tam 1'dir (00:33:03).

> **Ek bilgi (derste anlatılmadı):** Öğe kümesi olarak "X ve Y'nin birlikte bulunduğu işlemler" genelde $\sigma(X\cup Y)$ diye yazılır, çünkü kastedilen iki öğe kümesinin birleşimini içeren işlemlerdir. Tahtadaki $X\cap Y$ gösterimi, işlem kümeleri açısından okunduğunda (X'i içeren işlemler ile Y'yi içeren işlemlerin kesişimi) aynı anlama gelir.

## 6. Lift

Destek ve güvenin yanında önemli bir kavram daha vardır: lift (00:33:29). Lift, sağ tarafın olasılığını da hesaba katar. Tahtadaki tanım (ekrandan, 00:35:00 ve 00:40:00):

$$\text{lift}=\frac{\text{Conf}(X,Y)}{\sigma(Y)}=\frac{\sigma(X\cap Y)}{\sigma(X)\,\sigma(Y)}$$

> **Ders sonrası not:** Tahtadaki ifadede destek sayıları ($\sigma$) kullanılmış. Sayılarla yazıldığında bu oran doğru değildir; büyük olasılıkla kastedilen göreli desteklerdir: $\text{lift}(X\to Y)=\dfrac{c(X\to Y)}{s(Y)}=\dfrac{s(X\cup Y)}{s(X)\,s(Y)}=\dfrac{|T|\,\sigma(X\cup Y)}{\sigma(X)\,\sigma(Y)}$. Örneğin {Milk, Diaper} → {Beer} için $s(\text{Beer})=3/5$ olduğundan lift $=0.67/0.6\approx1.11$ olur (python ile hesaplandı; derste hesaplanmadı).

### 6.1 Lift yüksek mi olmalı, düşük mü?

**Soru:** Lift'in yüksek olması mı iyidir, düşük olması mı? **Cevap:** Bir öğrenci "galiba yüksek" dedi. Hoca bunu doğruladı: yüksek lift, öğelerin kendi olasılıklarına bölündükten sonra bile birbirine göre çok sık birlikte geçtiği anlamına gelir (00:36:18).

### 6.2 Lift'in değer aralığı

**Soru:** Lift 1'den büyük olabilir mi? **Cevap:** Bir öğrenci, olasılıklardan oluştuğu için 0 ile 1 arasında olması gerektiğini düşündü (00:37:17). Hoca olasılığın kendisinin 0 ile 1 arasında olduğunu, ama lift'in bu aralıkta kalmadığını açıkladı. $P(Y)$ en fazla 1 olabilir; bu durumda bölme sonucu değiştirmez. Ama $P(Y)$ çok küçük olabilir; küçüldükçe lift büyür ve işlem sayısına bağlı olarak çok büyük bir sayıya ulaşabilir. Lift'in en küçük değeri 0'dır, üst sınırı yoktur; payda 0'a giderken lift sonsuza gider (00:37:49 - 00:38:36).

### 6.3 Coca-Cola Zero ve Maserati örneği

Hoca lift'in neden gerekli olduğunu bir örnekle anlattı (00:39:37): Coca-Cola Zero ile Maserati arasındaki ilişki. Maserati çok sık satılan bir ürün değildir. Ama Maserati satın alanların gerçekten Coca-Cola Zero içtiği, Sprite gibi başka bir içeceği tercih etmediği durumlarda çok güçlü bir ilişki olabilir (00:41:24). Lift olmasaydı bu ilişki güven ölçütüyle gözden kaçardı. <!-- BELİRSİZ: Hocanın bu örnekte verdiği sayılar (altyazıda "200" ve "0.002") karelerde görülemedi. -->

> **Hocanın vurgusu:** Güven, sık satılan büyük öğeler için uygundur, ama sağ tarafın olasılığının düşük olduğu durumları göz ardı eder. Lift, ilginç birliktelikleri bulmak için iyi bir ölçüttür (00:42:10).

## 7. Minimum Destek ile Sık Öğe Kümeleri

Slayttaki örnek (ekrandan, 00:45:00), minimum destek düzeyi %50:

| TID | Transactions |
|---|---|
| 100 | {A, B, E} |
| 200 | {B, D} |
| 300 | {A, B, E} |
| 400 | {A, C} |
| 500 | {B, C} |
| 600 | {A, C} |
| 700 | {A, B} |
| 800 | {A, B, C, E} |
| 900 | {A, B, C} |
| 1000 | {A, C, E} |

10 işlemin %50'si 5 eder; bir öğe kümesi en az 5 işlemde geçerse sıktır (00:43:11).

- **1-öğe kümeleri:** A 8 kez geçer, 8 > 5, sıktır. B 7 kez geçer, sıktır. C 6 kez geçer, sıktır. D yalnız 1 kez, E 4 kez geçer; ikisi de sık değildir.
- **2-öğe kümeleri:** AB 100, 300, 700, 800, 900 işlemlerinde, yani 5 kez geçer; minsup'a eşit olduğu için sıktır. AC 400, 600, 800, 900, 1000 işlemlerinde 5 kez geçer, sıktır.
- Hoca ardından bütün kombinasyonların bu şekilde denenmesi gerektiğini, sonra 3-öğe kümelerine (ABC, ABD, ...) ve 4-, 5-öğe kümelerine geçildiğini tahtada gösterdi.

Python kontrolüne göre bu veride sık öğe kümeleri yalnız A (8), B (7), C (6), AB (5) ve AC (5)'tir; örneğin BC 3, ABC 2 kez geçer.

## 8. Kaba Kuvvet ve Aday Sayısı

Ara sonrasında hoca, bütün olası öğe kümelerinin denenmesinin, özellikle kaba kuvvet (brute force) yaklaşımında, çok yorucu olduğunu belirtti (01:05:50). Slayttaki öğe kümesi kafesi (lattice), beş öğe (A, B, C, D, E) için bütün adayları gösterir (ekrandan, 01:05:00):

```text
Düzey 0: null
Düzey 1: A  B  C  D  E
Düzey 2: AB AC AD AE BC BD BE CD CE DE
Düzey 3: ABC ABD ABE ACD ACE ADE BCD BCE BDE CDE
Düzey 4: ABCD ABCE ABDE ACDE BCDE
Düzey 5: ABCDE
```

$d$ öğe için $2^d$ olası aday öğe kümesi vardır. Yalnız beş ürünle bile çok sayıda kombinasyon çıkar. Hoca, büyük market zincirlerinin ve Walmart ya da Amazon gibi şirketlerin çok sayıda ürünü olduğunu, bu durumda aday sayısının akıl almaz boyutlara ulaştığını belirtti (01:07:06). <!-- BELİRSİZ: Altyazıda ürün sayıları ve "300-500 ... bütün atomlar" (01:07:20) ifadesi bozuk; hocanın büyük olasılıkla birkaç yüz öğe için bile $2^d$'nin evrendeki atom sayısını aştığını söylediği düşünülüyor. -->

Kaba kuvvette işlem listesindeki her öğe taranır, kafes üzerinde her aday öğe kümesi oluşturulur, sonra her aday için destek sayılır (01:07:55). Bunun maliyeti çok yüksektir.

**Soru:** Süreci daha verimli hâle getirmek mümkün mü? (01:07:35) Cevap Apriori ilkesiyle verildi.

## 9. Apriori İlkesi ve Apriori Örneği

### 9.1 İlke

Slayt (ekrandan, 01:10:00):

- **Apriori ilkesi:** Bir öğe kümesi sıksa bütün alt kümeleri de sık olmalıdır.
- Apriori ilkesi, destek ölçütünün şu özelliğinden dolayı geçerlidir:

$$\forall X,Y:(X\subseteq Y)\Rightarrow s(X)\ge s(Y)$$

- Bir öğe kümesinin desteği, alt kümelerinin desteğini hiçbir zaman aşamaz.
- Buna desteğin **anti-monoton** özelliği denir.

Hoca ilkenin tersini de vurguladı (01:09:18): bir öğe kümesi sık değilse bütün üst kümeleri de sık değildir; bu yüzden onları aday öğe kümelerine katmaya gerek yoktur. Bir öğe kümesinin desteği en fazla kendi alt kümesinin desteği kadar olabilir.

### 9.2 Budama örneği

Beş ürünlü (A, B, C, D, E) kafeste AB'nin sık olmadığı biliniyorsa (01:10:43), AB'yi içeren hiçbir üst küme sık olamaz: ABC, ABD, ABE, ardından 4- ve 5-öğe kümeleri. Bunların hepsi otomatik olarak elenir ve çok sayıda aday hesaplanmadan atılır.

> **Hocanın vurgusu:** Bu basit fikir çok önemlidir; Apriori algoritması olası adayları budar ve aday kümesi türetirken bu ilkeyi kullanmak çok mantıklıdır (01:11:52).

### 9.3 Apriori örneği

Örnek, 5. bölümdeki beş işlemlik tablo üzerindedir (01:12:08). Tekli öğelerin sayıları: Bread 4, Coke 2, Milk 4, Beer 3, Diaper 4, Eggs 1. Minsup 3 alındığında Coke ve Eggs elenir.

| Aşama | Aday sayısı | Sık olanlar (python ile kontrol) |
|---|---|---|
| 1-öğe | 6 | Bread 4, Milk 4, Beer 3, Diaper 4 |
| 2-öğe | 6 | {Bread, Milk} 3, {Bread, Diaper} 3, {Milk, Diaper} 3, {Beer, Diaper} 3 |
| 3-öğe | 1 | {Bread, Milk, Diaper}, destek sayısı 2 |

İkili adaylar, kalan dört öğenin $\binom42=6$ ikilisidir; {Bread, Beer} ve {Milk, Beer} 2'şer kez geçtiği için elenir ve dört sık ikili kalır (01:13:10). Bu dört ikiliden, bütün alt kümeleri sık olan tek üçlü {Bread, Milk, Diaper}'dir. Üçlü aşamadan sonra 4-öğe kümesi üretmeye gerek kalmaz (01:13:25).

> **Ders sonrası not:** Hoca üçlü aşamada "minsup'a eşit ya da büyük tek bir seçenek" kaldığını söyledi. Python kontrolüne göre {Bread, Milk, Diaper} yalnız 4. ve 5. işlemde geçer, destek sayısı 2'dir ve minsup 3'ün altındadır. Doğru ifade büyük olasılıkla "tek bir üçlü aday üretilir"dir; aday sayısı hesabı bundan etkilenmez.

Apriori ile toplam $6+6+1=13$ aday incelenir. Kaba kuvvet yaklaşımında ise 1-, 2- ve 3-öğe kümelerinin bütün kombinasyonları gerekir (ekrandan, 01:15:00):

$$\binom61+\binom62+\binom63=\frac{6!}{1!\,5!}+\frac{6!}{2!\,4!}+\frac{6!}{3!\,3!}=6+15+20=41$$

Hoca hesabı tahtada $\frac{6\cdot5}{2}=15$ ve $\frac{6\cdot5\cdot4}{3\cdot2}=20$ diye sadeleştirerek yaptı (01:14:45). (Toplam 41, python ile kontrol edildi.)

## 10. Dikey Veri Düzeni ve TID Listesi Kesişimi

Apriori'ye alternatif bir algoritmaya geçmeden önce hoca işlemleri farklı bir düzende düşünmeyi önerdi (01:17:16). Apriori yatay düzen (horizontal layout) kullanır: her satır bir işlemdir. Dikey düzende (vertical data layout) ise her öğe için o öğenin geçtiği işlem kimlikleri (TID) listelenir (ekrandan, 01:20:00):

| A | B | C | D | E |
|---|---|---|---|---|
| 1 | 1 | 2 | 2 | 1 |
| 4 | 2 | 3 | 4 | 3 |
| 5 | 5 | 4 | 5 | 6 |
| 6 | 7 | 8 | 9 | |
| 7 | 8 | 9 | | |
| 8 | 10 | | | |
| 9 | | | | |

### 10.1 A ile C'nin birlikte geçiş sayısı

**Soru:** A ile C'nin kaç kez birlikte geçtiği nasıl hesaplanır, algoritması ve karmaşıklığı nedir? (01:19:09)

A'nın listesi 1, 4, 5, 6, 7, 8, 9; C'nin listesi 2, 3, 4, 8, 9'dur. TID'ler sıralı olduğu için her dizinin ilk elemanından başlanır; A için sayaç `i`, C için sayaç `j` 0'dan başlar (01:20:46). Eşleşen elemanlar ayrı bir kesişim dizisine `k` sayacıyla yazılır. Tahtadaki mantık (ekrandan, 01:25:00) şu biçimdedir:

```text
i = 0, j = 0, k = 0
while i < |A| and j < |C|:
    if A[i] == C[j]:
        inter[k] = A[i];  k++;  i++;  j++
    else if A[i] > C[j]:
        j++
    else:
        i++
```

Adım adım: 1 < 2 olduğu için `i` ilerler; 4 > 2 ve 4 > 3 olduğu için `j` iki kez ilerler; 4 = 4, eşleşme. Sonra 5, 6, 7 sırayla 8'den küçük olduğu için `i` ilerler; 8 = 8, eşleşme; 9 = 9, eşleşme. Kesişim dizisi {4, 8, 9}'dur, yani destek sayısı 3'tür (01:24:17 - 01:24:37). (Python ile kontrol edildi.)

**Soru:** Bu kesişim algoritmasının karmaşıklığı nedir? **Cevap:** Bir öğrenci $O(n)$ dedi. Hoca doğruladı: algoritma doğrusaldır, aslında $O(m+n)$'dir (01:25:12). Aynı elemana iki kez bakılmaz: küçükse ilerlenir, eşitse alınır, büyükse diğer liste ilerletilir.

### 10.2 Erken sonlandırma

**Soru:** Doğrusal algoritma daha da iyileştirilebilir mi? (01:25:47) Hoca E ile B örneğini verdi (01:26:06): E = {1, 3, 6}, B = {1, 2, 5, 7, 8, 10}. Listelerin sonuna kadar gitmek gerekir mi?

**Cevap:** Listeler sıralı olduğu için gerekmez. B'de 7'ye gelindiğinde 7 zaten E'nin en büyük elemanı olan 6'dan büyüktür; B'nin kalan elemanları da 6'dan büyük olduğu için eşleşme bulma olasılığı yoktur ve bunlar budanabilir (01:27:45). Yani küçük kümenin en büyük elemanı aşıldığında arama durdurulur. Bu örnekte kesişim yalnız {1}'dir.

## 11. ECLAT Algoritması

Bu tür öğe kümesi hesabı ECLAT algoritmasının temelidir (01:28:28). Slayt (ekrandan, 01:30:00):

- Bir $k$-öğe kümesinin desteği, iki $(k-1)$-alt kümesinin TID listeleri kesiştirilerek bulunur. Örnek: A = {1, 4, 5, 6, 7, 8, 9} ∧ B = {1, 2, 5, 7, 8, 10} → AB = {1, 5, 7, 8}. (Python ile kontrol edildi.)
- Üç dolaşma yaklaşımı: yukarıdan aşağı (top-down), aşağıdan yukarı (bottom-up) ve karma (hybrid).
- Avantaj: destek sayımı çok hızlıdır.
- Dezavantaj: ara TID listeleri belleğe sığmayacak kadar büyüyebilir.

Hoca, çok büyük veri kümelerinde bütün TID'lerin tutulmasının sorun olabileceğini belirtti (01:29:20). Süreç basittir: Apriori yaklaşımı yerine dikey düzen kullanılır, her sık öğe kümesi için TID listesi tutulur ve aynı mantık bunun üzerine uygulanır (01:30:55). Minimum destek düzeyinin altında kalan öğe kümeleri genişletilmez; yalnız minsup'a eşit ya da büyük olanlar büyütülür (01:31:47). <!-- BELİRSİZ: Hocanın bu noktada okuduğu örnek ("AC iki, AD üç, BCD iki öğe içeriyor", 01:31:38) karelerde görülemedi; hangi tabloya ait olduğu belirsiz. -->

## 12. Maksimal ve Kapalı Sık Öğe Kümeleri

Ekmek, süt gibi milyonlarca işlem ve yüz binlerce ürün olduğunda çok sayıda sık öğe kümesi ve kural çıkar (01:32:23). Bunları daha iyi yorumlamak için iki kavram kullanılır.

### 12.1 Maksimal sık öğe kümesi

Bir öğe kümesi kendisi sık olup hiçbir doğrudan üst kümesi sık değilse maksimaldir (01:33:25). Hocanın gösterdiği kafes örneğinde AD, ACE ve BCDE maksimal öğe kümeleridir (01:33:17).

- AD'nin üst kümeleri ABD, ACD ve ADE'dir; hiçbiri sık değildir. AD, sık öğe kümeleri için son sınır çizgisidir, dolayısıyla maksimaldir.
- AC'nin üst kümeleri ABC, ACD ve ACE'dir. ABC ve ACD sık değildir, ama ACE sıktır. AC'nin sık bir üst kümesi olduğu için maksimal değildir (01:34:09).
- ACE ise maksimaldir; üst kümelerinden hiçbiri (örneğin ACDE, ABCDE) sık değildir. <!-- BELİRSİZ: Altyazıda bu cümle "AC is maximal" diye geçiyor (01:34:22); bağlama göre kastedilen ACE'dir. Kafes slaydı karelerde görülemedi. -->

### 12.2 Kapalı öğe kümesi

Bir öğe kümesinin hiçbir doğrudan üst kümesi kendisiyle aynı desteğe sahip değilse o öğe kümesi kapalıdır (closed) (ekrandan, 01:35:00).

Hoca, minsup 2 olan bir örnekte E'nin 3 işlemde geçtiğini, dolayısıyla sık olduğunu söyledi (01:35:23). E'nin desteği CE'nin desteğinden büyüktür; eşit olsaydı E kapalı olamaz, yalnız sık öğe kümesi olurdu. Desteği kesin olarak büyük olduğunda kapalıdır. DE için de durum aynıdır: DE yalnız 2 işlemde geçer, E ise 3 işlemde. Böylece E'nin bütün üst kümelerinin desteğinin kendisinden küçük olduğu görülür (01:37:07). <!-- BELİRSİZ: Bu örneğin ait olduğu tablo karelerde görülemedi. -->

Ekrandaki kapalı öğe kümesi slaydının verisi (ekrandan, 01:35:00):

| TID | Items |
|---|---|
| 1 | {A,B} |
| 2 | {B,C,D} |
| 3 | {A,B,C,D} |
| 4 | {A,B,D} |
| 5 | {A,B,C,D} |

| Itemset | Support | Itemset | Support |
|---|---|---|---|
| {A} | 4 | {A,D} | 3 |
| {B} | 5 | {B,C} | 3 |
| {C} | 3 | {B,D} | 4 |
| {D} | 4 | {C,D} | 3 |
| {A,B} | 4 | {A,B,C} | 2 |
| {A,C} | 2 | {A,B,D} | 3 |
| | | {A,C,D} | 2 |
| | | {B,C,D} | 3 |
| | | {A,B,C,D} | 2 |

Slayttaki destek değerleri python ile kontrol edildi ve doğrudur. Tanım bu tabloya uygulandığında kapalı öğe kümeleri {B}, {A,B}, {B,D}, {A,B,D}, {B,C,D} ve {A,B,C,D} çıkar (python ile hesaplandı; bu liste derste okunmadı). Örneğin {A} kapalı değildir, çünkü üst kümesi {A,B} de 4 desteğe sahiptir.

### 12.3 Maksimal ile kapalı arasındaki ilişki

Bazı öğe kümeleri hem kapalı hem maksimal olabilir (01:37:52). Maksimal olup kapalı olmayan bir öğe kümesi olamaz.

> **Ders sonrası not:** Hoca ardından "her kapalı küme maksimaldir, ama her maksimal kapalı değildir" dedi (01:38:10). Bu, kendi önceki cümlesinin tersidir ve yanlıştır. Doğrusu: her maksimal sık öğe kümesi kapalıdır, ama her kapalı sık öğe kümesi maksimal değildir.

Hocanın gösterdiği diyagram bu kapsama ilişkisini anlatır (01:38:42):

```text
Sık öğe kümeleri  ⊇  Kapalı sık öğe kümeleri  ⊇  Maksimal sık öğe kümeleri
```

Kapalı sık öğe kümeleri, bütün sık öğe kümelerinin bir alt kümesidir ve sayıca çok daha az olabilir (01:39:01). İlginç öğe kümeleri genelde maksimal ve kapalı öğe kümeleri incelenerek aranır; bunlar ilginç durumlar içerme eğilimindedir.

> **Ek bilgi (derste anlatılmadı):** Kapalı sık öğe kümeleri bütün sık öğe kümelerinin desteğini kayıpsız olarak geri kazanmaya yeter: bir sık kümenin desteği, onu içeren en küçük kapalı kümenin desteğine eşittir. Maksimal kümeler ise yalnız hangi kümelerin sık olduğunu söyler, destek değerlerini korumaz.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): Beş işlemlik tabloda (1: Bread, Milk; 2: Bread, Diaper, Beer, Eggs; 3: Milk, Diaper, Beer, Coke; 4: Bread, Milk, Diaper, Beer; 5: Bread, Milk, Diaper, Coke) {Milk, Diaper} → {Beer} kuralının desteğini ve güvenini bulun.

> **Çözüm (derste verildi):** $\sigma(\text{Milk},\text{Diaper},\text{Beer})=2$, $|T|=5$, $s=2/5=0.4$. $\sigma(\text{Milk},\text{Diaper})=3$, $c=2/3\approx0.67$.

**Soru 2** (derste sözlü, 00:35:50 ve 00:37:10): Lift'in yüksek olması mı iyidir, düşük olması mı? Lift 1'den büyük olabilir mi?

> **Çözüm (derste verildi):** Yüksek lift iyidir; öğeler kendi olasılıklarına göre beklenenden sık birlikte geçiyor demektir. Lift $[0,1]$ aralığında değildir: en az 0'dır; $P(Y)$ küçüldükçe büyür ve üst sınırı yoktur.

**Soru 3** (ekrandan, 00:45:00): 10 işlemlik tabloda (100: {A,B,E}, 200: {B,D}, 300: {A,B,E}, 400: {A,C}, 500: {B,C}, 600: {A,C}, 700: {A,B}, 800: {A,B,C,E}, 900: {A,B,C}, 1000: {A,C,E}) minimum destek %50 ise sık öğe kümeleri hangileridir?

> **Çözüm (derste kısmen verildi, python ile tamamlandı):** Eşik 5 işlemdir. A (8), B (7), C (6) sıktır; D (1) ve E (4) değildir. AB (5) ve AC (5) sıktır; BC (3) değildir. Daha büyük sık öğe kümesi yoktur (ABC 2 kez geçer). Sık öğe kümeleri: {A}, {B}, {C}, {A,B}, {A,C}.

**Soru 4** (derste sözlü, 01:13:50; ekrandan, 01:15:00): Altı öğeli örnekte 1-, 2- ve 3-öğe kümelerinin kaba kuvvetle aday sayısı nedir?

> **Çözüm (derste verildi):** $\binom61+\binom62+\binom63=6+15+20=41$. Apriori ile yalnız $6+6+1=13$ aday incelenir.

**Soru 5** (ekrandan, 01:20:00): Dikey düzende A = {1,4,5,6,7,8,9} ve C = {2,3,4,8,9} verildiğinde A ile C'nin birlikte geçiş sayısını hesaplayan algoritmayı yazın; karmaşıklığı nedir?

> **Çözüm (derste verildi):** İki işaretçiyle sıralı liste kesişimi (bkz. 10.1). Sonuç {4, 8, 9}, destek sayısı 3. Karmaşıklık $O(m+n)$, yani doğrusal.

**Soru 6** (derste sözlü, 01:26:06): E = {1,3,6} ve B = {1,2,5,7,8,10} kesiştirilirken listelerin sonuna kadar gitmek gerekir mi?

> **Çözüm (derste verildi):** Hayır. B'de 7'ye gelindiğinde 7 > 6 = max(E) olduğu için kalan elemanlarda eşleşme olamaz ve arama sonlandırılır. Kesişim {1}'dir.

## Dersin Toparlaması

Bu derste birliktelik kuralı madenciliği ele alındı. Pazar sepeti analizinin bu yöntemin perakendedeki uygulaması olduğu, kuralların $X\to Y$ biçiminde yazıldığı ve destek, güven ve lift ölçütleriyle değerlendirildiği görüldü. Lift'in, sağ tarafı seyrek olan ama güçlü ilişkileri yakalamak için gerekli olduğu ve değerinin $[0,1]$ ile sınırlı olmadığı vurgulandı.

Sık öğe kümelerini bulmak için kaba kuvvetin $2^d$ aday gerektirdiği, Apriori ilkesinin (desteğin anti-monoton özelliği) sık olmayan kümelerin üst kümelerini eleyerek bu sayıyı ciddi biçimde azalttığı gösterildi. Ardından dikey veri düzeni, sıralı TID listelerinin doğrusal zamanda kesişimi ve buna dayanan ECLAT algoritması anlatıldı. Son olarak sık öğe kümelerini özetlemek için maksimal ve kapalı öğe kümeleri tanıtıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
