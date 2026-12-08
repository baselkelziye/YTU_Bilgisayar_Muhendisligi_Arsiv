# Ders 13 Genişletilmiş Notu: Birliktelik Kuralları, Market Sepeti Analizi ve Apriori Algoritması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Birliktelik kurallarına giriş ve öneri sistemleri
- 2. Birliktelik kurallarının veri madenciliğindeki yeri
- 3. İlginç kural kavramı
- 4. Market sepeti ve transaction
- 5. Temel kavramlar: item set, support ve confidence
- 6. Güçlü kurallar ve birliktelik kuralı madenciliğinin iki aşaması
- 7. Apriori algoritması
- 8. Tahtada adım adım Apriori örneği
- 9. Sık ürün kümelerinden kural üretme
- 10. Itemset lattice diyagramı ve Apriori'nin kazancı
- 11. Alternatif yöntem: FP-Growth
- Örnek Sorular
- Dersin Toparlaması

## 1. Birliktelik kurallarına giriş ve öneri sistemleri

Ders, e-ticaret sitelerinden tanıdık bir örnekle açılır. Bir sitede bir ürün satın aldığınızda karşınıza "bu ürünü alanlar şunları da aldı" diye öneriler çıkar. Örneğin bir veri madenciliği kitabı seçtiğinizde, bu kitabı alan herkese makine öğrenmesi ya da veri madenciliğiyle ilgili başka kitaplar önerilir. O alanda zaten bir arayış içinde olan kişi öneriyi ilginç bulur ve ikinci ürünü de sepete ekler; böylece satış artar. Bu önerilerin arkasında **birliktelik kuralları** vardır.

Hoca burada önemli bir ayrım yapar: birliktelik kuralları **kişiye özgü değildir**. Kural, bütün müşterilerin alışverişlerinden çıkarılır ve aynı ürünü alan herkese aynı öneri gösterilir. Bu derste kuralların nasıl üretildiği, en az maliyetle, yani **en az sayma işlemiyle** nasıl bulunabileceği konuşulur.

Bunun devamı olan konu **kişiselleştirilmiş öneri sistemleri**dir (personalized recommendation systems). Film ya da müzik platformları, sizin izleyip yüksek puan verdiğiniz içeriklere benzer biçimde puan veren kullanıcıları bulur, sizin o kullanıcılara benzediğinizi varsayar ve onların izleyip sizin izlemediğiniz içerikleri size önerir. Bu da yeni keşifler yapmanızı sağlar. Dijitalleşmeyle bu sistemlere ihtiyaç artmıştır. Bu konu bir sonraki derste işlenecektir; bu derste yalnız giriş olarak anılır.

## 2. Birliktelik kurallarının veri madenciliğindeki yeri

Ders slaytlarının kapağı "Data Mining – Association Rules" başlığını taşır (ekrandan, 00:20:00). Hoca, veri madenciliği stratejilerini daha önce üç kola ayırdıklarını hatırlatır:

- Denetimli öğrenme (supervised learning)
- Denetimsiz öğrenme (unsupervised learning)
- Market sepeti analizi (market basket analysis)

Birliktelik kuralları bu üçüncü koldur. Yapı olarak bakıldığında herhangi bir **etiketli veriye ihtiyaç duymadığı** için denetimsiz öğrenme tarafında değerlendirilebilir. Slayttaki tanım şöyledir (ekrandan, 00:25:00): birliktelik kuralları, veri madenciliğinin temel tekniklerinden biridir ve belki de **denetimsiz öğrenme sistemlerinde yerel örüntü keşfinin (local-pattern discovery) en yaygın biçimidir**.

Yapılan iş, müşterilerin sepetlerine ekledikleri ürünler arasında **çok sayıda müşteri için ortak olan** ürün gruplarını bulmaktır.

### 2.1 Bebek bezi ve bira örneği

Hoca konunun klasik örneğini anlatır. Bir ülkede orta yaşlı erkeklerin cuma günleri iş çıkışı markete uğradığı, bu grubun cuma günkü sepetlerinde en sık birlikte görülen ürünlerin **bebek bezi ve bira** olduğu keşfedilmiştir. Bu ürün çifti "birlikte sık satılan ürünler" grubuna girer. Bebek bezi alana bira, bira alana bebek bezi önerilerek satış teşvik edilir; öneri hatırlatma amacıyla da işe yarar. Anlatılan açıklama şudur: hafta sonu evde bebek olduğu için bebek bezi alınıyor, kişi dışarı çıkmayacağı için de evde içmek üzere bira alıyor.

Birliktelik kurallarının hedefi, insanların aklına kolay gelmeyecek bu tür ürün ikililerini ya da üçlülerini bulmaktır.

### 2.2 Gereken veri

Bu sistemlerde her satın alınan sepette **hangi ürünlerin bulunduğunu** bilmek gerekir. Slaytta beş transaction'lık bir örnek tablo vardır: ilk sepette ekmek ve süt, ikinci sepette ekmek, bebek bezi, bira ve yumurta alınmıştır. <!-- BELİRSİZ: Slayttaki beş transaction'lık tablonun kalan satırları karelerde görünmüyor; altyazının bu bölümü (00:25:50-00:26:16) Whisper halüsinasyonu içeriyor. -->

Kasada oluşan bu bilgi çok önemsiz görünür. Aslında hepsi veri tabanlarında tutulur, ama yakın zamana kadar bundan anlamlı bilgi çıkarmak için pek çalışılmamıştır. Amaç, veri tabanında tutulan ve daha önce kullanılmayan bu veriden madencilik yaparak anlamlı bilgi çıkarmaktır.

## 3. İlginç kural kavramı

Slayttaki benzetme şudur (ekrandan, 00:30:00): birliktelik kuralı madenciliği, çoğu kişinin veri madenciliğini düşündüğünde aklına gelen sürece en çok benzeyen biçimdir; yani büyük bir veri tabanında **altın aramak**. Buradaki altın, **ilginç** bir kuraldır: veri tabanınız hakkında daha önce bilmediğiniz ve büyük olasılıkla açıkça ifade etmediğiniz bir şeyi söyleyen kural.

### 3.1 Peynir-ekmek deneyimi

Hoca, yıllar önce yapılan bir çalışmayı anlatır. Bir marketten iki kasanın birkaç günlük bütün hareketleri alınmıştır. Bu tür veriyi almak kolay değildir: veri kişisel bilgi içerdiği için, isimlerin gizleneceği belirtilse de izin süreci uzun sürmüştür. Ham veriyle uğraşmak da zordur; o dönemde bu alanda hazır veri setleri yoktu, bugün daha kolay bulunuyor.

Madencilik sonucunda en sık satılan ürün çifti **peynir-ekmek** çıkmıştır. Bu ilginç değildir; Türkçede çok satan bir şey için zaten "peynir ekmek gibi satıyor" denir. Bu iki ürünün birlikte sık satıldığını söyleyerek kimseyi yapılan işin değerine inandıramazsınız. Bu çıkarıldığında ikinci sırada **zeytin-ekmek** gelmiştir. Buradan çıkan ders şudur: bu tür analizlerde **temel gıdalar (peynir, ekmek, su gibi) dışarıda bırakılarak** analiz yapılmalıdır. Temel ürünler çıkarıldıktan sonra belirli ürün çiftleri bulunabilmiştir.

> **Hocanın vurgusu:** Bulunan kuralların ilginç olması gerekir. Market yöneticisi depodaki stokları düzenlerken neyin çok satıldığını, neyin neyle birlikte satıldığını zaten az çok bilir. Veriyi işleyerek bulduğumuz kuralların onların düşünemeyeceği, ilginç ve gizli kurallar olması gerekir; mümkünse nedeni de açıklanabilmelidir.

## 4. Market sepeti ve transaction

**Market sepeti**, bir müşterinin mağazaya girdiğinde sepete koyduğu ürünlerin tümüdür. Buna **transaction** denir: bir müşterinin mağazaya bir seferde gidip satın aldığı bütün ürünler. Transaction veri tabanındaki her transaction, o mağazada satılan ürünlerin bir **alt kümesidir**; buna ürün kümesi (set of items, item set) denir.

### 4.1 Market sepeti analizi neden yapılır?

Amaç işletmenin **kârlılığını artırmaktır**. Birlikte sık satılan ürünler bilindiğinde:

- Ürünlerin mağazada nasıl yerleştirileceğine karar verilebilir.
- Marketlerin hazırladığı indirim kataloglarında ürünlerin hangi sayfalara konacağı belirlenebilir.
- Aynı bilgi web sayfalarının düzeninde de kullanılır.

Yani üretilen kurallar pazarlama açısından önemlidir ve kullanılır.

## 5. Temel kavramlar: item set, support ve confidence

### 5.1 Item set ve item set support

Markette bulunan ürünlerden $i$ tanesi alınıp sepete konursa buna **$i$-item set** denir. Bu ürün grubu için bir **destek (support)** değeri hesaplanır. Slayttaki tanım: bir item set'i içeren transaction'ların yüzdesine **item set support** denir. Yani tüm sepetler içinde bu ürün grubunun bulunma sıklığıdır. Bir ürün grubunun ilginç bir grup sayılabilmesi için desteğinin **belirli bir eşiğin üstünde** olması beklenir.

### 5.2 Biçimsel tanımlar

Slayttaki tanımlar şöyledir (ekrandan, 00:35:00):

- $I = \{i_1, i_2, \dots, i_m\}$ öğeler (items) denen değişmezlerin kümesidir. Mağazadaki bütün ürünler bu kümededir ve $m$ farklı ürün vardır.
- DB bir transaction kümesidir; her transaction $T$ bir öğe kümesidir ve $T \subseteq I$.
- Bir transaction'da alınan öğelerin **miktarları dikkate alınmaz**; her öğe, alınıp alınmadığını gösteren **ikili (binary) bir değişkendir**.

Hoca son maddeyi açar: birisi üç paket peynir, beş kutu zeytin almış olabilir; kaç adet aldığına bakılmaz. Yalnız "bu sepette bu ürün var mı, yok mu?" sorusuna bakılır.

Slaytta dört transaction'lık bir örnek de vardır: ID'si 10 olan sepette A, C, D; 20'de B, C, E bulunur. Ürünlerin adları (bread, milk, egg gibi) yerine harfler kullanılır, çünkü algoritmalarla incelenirken bu daha pratiktir. Bir sepette bir ürün birden fazla adet alınmış olsa bile yalnız "var" diye işlenir. Amaç **sık örüntüleri (frequent patterns)**, yani birlikte sık satılan ürün gruplarını bulmaktır.

Kurala ilişkin tanımlar (ekrandan, 00:40:00):

- $X$ bir öğe kümesi olsun. Bir $T$ transaction'ı $X$'i içerir ancak ve ancak $X \subseteq T$. Örneğin $X = \{\text{Milk}, \text{Egg}\}$ olabilir.
- Bir **birliktelik kuralı** $X \Rightarrow Y$ biçimindedir; burada $X \subseteq I$, $Y \subseteq I$ ve $X \cap Y = \emptyset$.
- $X \Rightarrow Y$ kuralı DB'de **güven $c$** ile geçerlidir, eğer $X$'i içeren transaction'ların $\%c$'si $Y$'yi de içeriyorsa.

Ok işareti "$X$'i alanların $Y$'yi de alması" anlamına gelir. $X$ ve $Y$ bir, iki ya da üç öğeli ürün kümeleri olabilir. $X \cap Y = \emptyset$ koşulu, iki grubun hiç ortak ürün içermediğini söyler.

### 5.3 Confidence (güven)

Güven şöyle hesaplanır: bütün transaction'lar içinde önce $X$'i alanlar işaretlenir; sonra bunların kaçının $Y$'yi de aldığına bakılır.

Hocanın sözlü örneği: 10 sepette $X$ ürün grubu alınmış, bu 10 sepetin 3'ünde $Y$ de var. Güven:

$$c = \frac{3}{10} = \%30$$

### 5.4 Support (destek)

$X \Rightarrow Y$ kuralının desteği, $X \cup Y$'nin bütün transaction'lar içinde bulunma olasılığıdır. Örneğin 100 transaction varsa, $X$ ve $Y$ ürünlerinin hepsinin bulunduğu transaction sayısının 100'e oranıdır. Güven ise $X$'i alanlar içinde $Y$'nin alınma olasılığı olduğu için **koşullu olasılık** olarak yazılır:

$$\text{support}(X \Rightarrow Y) = P(X \cup Y), \qquad \text{confidence}(X \Rightarrow Y) = P(Y \mid X) = \frac{\text{support}(X \cup Y)}{\text{support}(X)}$$

### 5.5 Kıyafet örneği

Slayttaki küçük örnekte 4 transaction verilmiştir. Birinci transaction'da ayakkabı, pantolon, gömlek ve kemer (shoes, trousers, shirt, belt) vardır; üçüncüsünde 2 ürün vardır. Markette satılan 6 ürün (shoes, trousers, shirt, belt, hat, scarf) sütunlara, transaction'lar satırlara yerleştirilir. Her transaction'da bulunan ürün 1, bulunmayan 0 yapılır; böylece veri **ikili bir tabloya** dönüşür. <!-- BELİRSİZ: Tablonun bütün satırları karelerde görünmüyor; değerler hocanın sözlü anlatımından alındı. -->

"Pantolon alanların gömlek de alması" kuralı ($\text{trousers} \Rightarrow \text{shirt}$) için:

- Verilen: 4 transaction.
- Destek: pantolon ve gömleğin birlikte alındığı transaction'lara bakılır. Birinci ve ikinci transaction'da ikisi de var; üçüncü ve dördüncüde biri varsa diğeri yok. Destek $= 2/4 = \%50$.
- Güven: pantolon alan 3 kişi var; bunların 2'si gömlek de almış. Güven $= 2/3 \approx \%66{,}7$.

## 6. Güçlü kurallar ve birliktelik kuralı madenciliğinin iki aşaması

### 6.1 Güçlü kurallar

Slayttaki tanımlar şöyledir (ekrandan, 00:45:00):

- Güven, **çıkarımın gücünü** (strength of implication); destek, kuraldaki **örüntülerin sıklığını** gösterir.
- Genellikle yalnız makul ölçüde büyük desteğe sahip kurallarla ilgilenmek istenir.
- **Yüksek güven ve güçlü desteğe** sahip kurallara **güçlü kurallar (strong rules)** denir.
- Birliktelik kuralı madenciliğinin görevi, büyük veri tabanlarında güçlü birliktelik kurallarını bulmaktır.

Pratikte iki parametre için de bir **eşik değeri** tanımlanır; eşiğin üstünde kalan ürün grupları ve kurallar önem kazanır.

### 6.2 İki aşama

Birliktelik kurallarının çıkarılması (mining association rules) iki aşamadan oluşur:

1. **Büyük ürün kümelerini bulmak** (discover the large item sets): transaction desteği önceden belirlenmiş minimum eşiğin üstünde olan ürün kümeleri bulunur. Desteği yüksek olan ikili, üçlü ürün gruplarına **large item set** (sık ürün kümesi) denir.
2. **Kural üretmek**: bulunan büyük ürün kümelerinden olası bütün kurallar yazılır, güvenleri hesaplanır ve güveni belirli bir eşiğin üstünde olanlar **güçlü kural** olarak işaretlenir.

Birinci aşama **Apriori algoritmasıyla** yapılır. Hoca derste Apriori'yi anlatacağını, ama başka alternatif yöntemlerin de bulunduğunu belirtir.

## 7. Apriori algoritması

Slayttaki tanım: algoritma, veri tabanındaki **sık ürün kümelerini (frequent item sets) birkaç iterasyonda** hesaplar. $i$. iterasyonda $i$ elemanlı sık ürün kümeleri bulunur: ikinci iterasyonda ikili, üçüncü iterasyonda üçlü ürün grupları. Yani ürün grubunun büyüklüğü iterasyon sayısıyla ilişkilidir.

Her iterasyon iki adımdan oluşur:

- **Aday üretme** (candidate generation)
- **Adayları sayma ve seçme** (candidate counting and selection)

### 7.1 Aday üretme kuralı

İkinci iterasyondan üçüncüye geçerken aday üretme için Apriori'de $L_k * L_k$ işlemi kullanılır (ekrandan, 01:05:00):

$$L_k * L_k = \{\, X \cup Y \mid X, Y \in L_k,\ |X \cap Y| = k - 1 \,\}$$

Alt indis $k$ iterasyonu gösterir. Örneğin elde $L_2$ varsa $k = 2$'dir: $L_2$'deki iki ikilinin **bir ortak elemanı** varsa bunlardan bir üçlü aday üretilir.

### 7.2 Budama (pruning)

Aday üretmeden sonra sayma işlemine geçilir; ama sayma **çok maliyetli** bir işlemdir. Hoca örneği gözünüzde büyütmenizi ister: bir markete gelen müşterilerin haftada iki üç kez alışveriş yaptığını, her alışverişin bir satır olduğunu düşünün. Binlerce, on binlerce, yüz binlerce satır; mağazanın kapasitesine göre binlerce ürün çeşidi vardır. İkili matris çok büyüktür ve her transaction'da örneğin A, B, C'nin aynı anda alınıp alınmadığına bakıp saymak gerekir. Bu yüzden sayma işlemini olabildiğince azaltmak için **budama (pruning)** devreye girer.

Budama kuralı: bir aday $k+1$ elemanlı ise, onun bütün $k$ elemanlı alt kümelerinin $L_k$ içinde olup olmadığına bakılır. **Alt kümelerden biri bile $L_k$'de yoksa**, bu adayın desteği kesinlikle eşiğe ulaşamaz; aday hiç sayılmadan listeden çıkarılır.

> **Hocanın vurgusu:** Budama işlemini yapmanız ve öğrenmeniz çok önemlidir. Budama yapmadan çözüm yaparsanız Apriori'yi anlamamışsınız demektir.

> **Ek bilgi (derste anlatılmadı):** Budamanın dayanağı Apriori özelliği denen ilkedir: sık bir ürün kümesinin bütün alt kümeleri de sıktır. Tersinden, bir alt kümesi sık olmayan kümenin kendisi de sık olamaz; çünkü bir kümeyi içeren her transaction onun alt kümelerini de içerir, bu yüzden bir kümenin desteği alt kümelerinin desteğinden büyük olamaz.

## 8. Tahtada adım adım Apriori örneği

Hoca slayttaki örneği kapatıp çevrim içi bir beyaz tahtada birlikte çözer ve öğrencilerden tabloyu not etmelerini ister.

### 8.1 Veri

Tahtadaki veri (ekrandan, 00:55:00):

| TID | Ürünler |
|---|---|
| 10 | A, C, D |
| 20 | B, C, E |
| 30 | A, B, C, E |
| 40 | B, E |

Minimum destek: $\%50$. Toplam 4 transaction olduğu için bir ürün grubu en az 2 transaction'da bulunmalıdır.

### 8.2 Birinci iterasyon

**Aday üretme:** bütün ürünler alfabetik sırayla tek tek yazılır (1-itemset): A, B, C, D, E; 5 ürün vardır.

**Sayma:** her ürünün kaç transaction'da geçtiği sayılır ve yüzde desteği yazılır (ekrandan, 00:55:00):

| 1-itemset | Sayı | Destek (%) |
|---|---|---|
| A | 2 | 50 |
| B | 3 | 75 |
| C | 3 | 75 |
| D | 1 | 25 |
| E | 3 | 75 |

**Seçme:** eşiğe eşit ya da üstünde olanlar alınır; D elenir.

$$L_1 = \{A\ (50),\ B\ (75),\ C\ (75),\ E\ (75)\}$$

### 8.3 İkinci iterasyon

**Aday üretme:** $L_1$'in ikili kombinasyonları yazılır; $C_2$'de 6 aday vardır. **Sayma:** bu kısımda öğrenciler sayıları söyler, hoca yazar (ekrandan, 01:00:00):

| 2-itemset ($C_2$) | Sayı | Destek (%) |
|---|---|---|
| AB | 1 | 25 |
| AC | 2 | 50 |
| AE | 1 | 25 |
| BC | 2 | 50 |
| BE | 3 | 75 |
| CE | 2 | 50 |

**Seçme:** AB ve AE elenir.

$$L_2 = \{AC\ (50),\ BC\ (50),\ BE\ (75),\ CE\ (50)\}$$

### 8.4 Üçüncü iterasyon: aday üretme

$L_2 * L_2$ işlemiyle, kesişimi $k - 1 = 1$ elemanlı olan ikililer birleştirilir (ekrandan, 01:05:00):

- AC ile BC: ortak eleman C, aday ABC.
- AC ile BE: ortak eleman yok.
- AC ile CE: ortak eleman C, aday ACE.
- BC ile BE: ortak eleman B, aday BCE.
- BC ile CE ve BE ile CE: yine BCE çıkar.

Sonuçta 3 aday üretilir: $C_3 = \{ABC,\ ACE,\ BCE\}$.

### 8.5 Üçüncü iterasyon: budama

Tahtada "Pruning process to generate $C_3$: 2-item subsets are in $L_2$?" başlığıyla her adayın ikili alt kümeleri kontrol edilir (ekrandan, 01:10:00):

| Aday | İkili alt kümeler | $L_2$'de mi? | Sonuç |
|---|---|---|---|
| ABC | AB, AC, BC | AB yok; AC, BC var | Budanır |
| BCE | BC, BE, CE | Hepsi var | Sayılır |
| ACE | AC, AE, CE | AE yok; AC, CE var | Budanır |

ABC için alt kümelerden biri bile $L_2$'de olmadığından üçlünün desteği %50'ye ulaşamaz; bu yüzden "boş yere sayma" denir. Aday listesine yazılmıştır ama sayılmaz. Budamadan yalnız BCE geçer.

### 8.6 Üçüncü iterasyon: sayma ve seçme

BCE ürün üçlüsü 2 sepette vardır (20 ve 30). Destek $2/4 = \%50$; eşiği sağladığı için seçilir:

$$L_3 = \{BCE\ (50)\}$$

Böylece birinci aşamadaki "büyük ürün kümelerini bulma" işi Apriori ile tamamlanmış olur.

**Soru:** (Hoca, aday üretmeden sonra) Burada yaptığımız işlem anlaşıldı mı? **Cevap:** Öğrencilerden itiraz gelmez; hoca budama adımına geçer.

## 9. Sık ürün kümelerinden kural üretme

İkinci aşamada sık ürün kümeleri kullanılarak kurallar yazılır ve güvenleri hesaplanır. Tahtadaki başlık: "Generation association rules from frequent itemsets" (ekrandan, 01:15:00).

### 9.1 $BC \Rightarrow E$

$L_3$'teki BCE'den şu kural yazılabilir: BC ikilisini alanların E'yi de alması. Güven sıfırdan sayılmaz; önceki iterasyonlarda yapılan sayımlar kullanılır:

$$\text{conf}(BC \Rightarrow E) = \frac{\text{sup}(BCE)}{\text{sup}(BC)} = \frac{2}{2} = 1 = \%100$$

$\text{sup}(BC) = 2$ ikinci iterasyonda, $\text{sup}(BCE) = 2$ üçüncü iterasyonda sayılmıştı. BC'yi alanların tamamı E'yi de almıştır; güveni %100 olan bu kural **çok güçlü bir kuraldır**.

> **Ders sonrası not:** Hoca formülü sözlü olarak bir yerde "probability of BC, probability of BCE" sırasıyla söyledi; doğru oran $P(BCE)/P(BC)$'dir. Hesaplanan sonuç (2/2) doğrudur.

### 9.2 Başka kurallar

Aynı BCE kümesinden başka kurallar da yazılabilir, örneğin "BE'yi alanların C'yi de alması". Kurallar $L_2$'deki kümelerden de üretilebilir; okun iki yanında illa iki öğe olması gerekmez.

$$\text{conf}(BE \Rightarrow C) = \frac{\text{sup}(BCE)}{\text{sup}(BE)} = \frac{2}{3}$$

BE 3 sepette (20, 30, 40), BCE 2 sepette vardır.

> **Ders sonrası not:** Hoca örnek olarak "BE'yi alanların CE'yi alması" kuralını da söyledi. Bu kuralda iki taraf E'yi ortak içerir ($X \cap Y \neq \emptyset$); tanıma göre geçerli bir birliktelik kuralı değildir. Aynı kümeden yazılabilecek geçerli kurallar $BC \Rightarrow E$, $BE \Rightarrow C$, $CE \Rightarrow B$, $B \Rightarrow CE$, $C \Rightarrow BE$, $E \Rightarrow BC$'dir. <!-- BELİRSİZ: 01:17:21-01:17:49 arasında söylenen örnek kuralların bir kısmı altyazıda bozuk olabilir ("BE'yi alanların E'yi de alması" gibi). -->

## 10. Itemset lattice diyagramı ve Apriori'nin kazancı

Aradan sonra hoca slaytlardaki son sayfayı, 5 öğe için **itemset lattice diyagramını** açar (ekrandan, 01:50:00). Diyagram yukarıdan aşağıya şu katmanlardan oluşur:

```text
null
a  b  c  d  e                                   (5 düğüm)   <- iterasyon 1
ab ac ad ae bc bd be cd ce de                   (10 düğüm)  <- iterasyon 2
abc abd abe acd ace ade bcd bce bde cde         (10 düğüm)
abcd abce abde acde bcde                        (5 düğüm)
abcde                                           (1 düğüm)
```

Birinci iterasyonda 5 öğenin her biri sayılır ve eşiği geçenler seçilir; 5 sayma işlemi yapılır. İkinci iterasyonda beşin ikili kombinasyonları 10 tanedir. Apriori gibi bir algoritma kullanılmasaydı her katmandaki bütün kombinasyonlar tek tek sayılmak zorunda kalınırdı. Apriori, birinci iterasyonun sonunda desteği eşiğin altında kalan öğeleri ikinci iterasyonun kombinasyonlarına katmaz; ikinci iterasyondan üçüncüye geçerken de aynı şekilde bazı üçlüleri hiç üretmez. Üçlü katmandaki 10 kombinasyonun yalnız bir kısmı sayılır.

Bütün katmanlar toplandığında:

$$5 + 10 + 10 + 5 + 1 = 31$$

kombinasyon, yani bütün transaction'larda sayılması gereken 31 düğüm vardır. Apriori burada bir avantaj sağlar. Bu avantajın ölçülmesi aşağıdaki Örnek 2'de yapılır.

## 11. Alternatif yöntem: FP-Growth

Hoca, sık ürün kümelerini bulmak için Apriori dışında **FP-Growth** adlı bir algoritmanın da olduğunu söyler; Apriori'ye göre daha verimlidir. Derste ayrıntısı anlatılmaz; yöntemi açıklayan ve Python uygulaması içeren bir kaynak (frequent pattern generation in data mining with Python implementation) sohbete paylaşılır ve öğrencilerin kendilerinin araştırması önerilir.

## Örnek Sorular

### Soru 1: Beş transaction'lı veri, Apriori ve meta kural

Kaynak: (ekrandan, 01:35:00). Hoca bunun önceki yıllarda sorulmuş bir sınav sorusu olduğunu, artık derste çözülen bir örnek olduğunu söyler.

Bir veri tabanında beş transaction var; minimum destek $\%60$, minimum güven $\%80$.

| TID | Alınan ürünler |
|---|---|
| T100 | {M, O, N, K, E, Y} |
| T200 | {D, O, N, K, E, Y} |
| T300 | {M, A, K, E} |
| T400 | {M, U, C, K, Y} |
| T500 | {C, O, O, K, I, E} |

a) Apriori algoritmasıyla bütün sık ürün kümelerini bulun.

b) Aşağıdaki meta kurala uyan bütün güçlü birliktelik kurallarını (destek $s$ ve güven $c$ ile) listeleyin; $X$ müşteriyi, $item_i$ ürünleri gösteren değişkenlerdir:

$$\forall x \in \text{transaction},\quad buys(X, item_1) \wedge buys(X, item_2) \Rightarrow buys(X, item_3) \quad [s, c]$$

Yani kuralın sol tarafında iki öğe, sağ tarafında bir öğe olacaktır.

**Çözüm (derste verildi, öğrencilerle birlikte):**

Hoca dikkat edilmesi gereken bir noktayı vurgular: T500'de O iki kez geçer, ama "bu transaction'da O var" diye bir kez sayılır. Bu yüzden O'nun sayısı 3'tür (T100, T200, T500). Ürünleri alfabetik sırada işlemek takibi kolaylaştırır.

1. iterasyon (ekrandan, 01:40:00): minimum destek $\%60$ olduğundan bir öğe en az 3 transaction'da bulunmalıdır. Bir öğrenci sonuçları söyler:

| Large 1-itemset | Sayı | Destek (%) |
|---|---|---|
| E | 4 | 80 |
| K | 5 | 100 |
| M | 3 | 60 |
| O | 3 | 60 |
| Y | 3 | 60 |

Diğer öğeler (A, C, D, I, N, U) 2 ya da 1 transaction'da geçtiği için elenir.

2. iterasyon (ekrandan, 01:45:00): $L_1$'in ikili kombinasyonları sayılır; bir öğrenci sonuçları söyler:

| Large 2-itemset | Sayı | Destek (%) |
|---|---|---|
| EK | 4 | 80 |
| EO | 3 | 60 |
| KM | 3 | 60 |
| KO | 3 | 60 |
| KY | 3 | 60 |

3. iterasyon: hoca bu adımda saymadan önce mutlaka budama yapılması gerektiğini hatırlatır. Sonuçta yalnız bir üçlü kalır (ekrandan, 01:45:00):

| Large 3-itemset | Sayı | Destek (%) |
|---|---|---|
| EKO | 3 | 60 |

> **Ek bilgi (derste anlatılmadı):** Python ile kontrol: $L_2 * L_2$ ile 6 üçlü aday üretilir (EKM, EKO, EKY, KMO, KMY, KOY). Budamada EKM (EM yok), EKY (EY yok), KMO (MO yok), KMY (MY yok) ve KOY (OY yok) elenir; yalnız EKO sayılır.

> **Hocanın vurgusu:** Saymadan önce mutlaka budama yapılmalı; budama açıkça yazılmalı ve budanan adayın saymaya hiç girmediği gösterilmelidir. Sınavlarda sık yapılan hatalardan biri adayı saydıktan sonra "zaten desteği tutmuyor" deyip silmektir; bu tercih edilmeyen bir durumdur. Ne kadar az sayma ile sonuca ulaşılırsa işlem karmaşıklığı ve süre o kadar azalır.

b) şıkkı: meta kurala göre EKO kümesinden üç kural yazılır ve güvenleri önceki sayımlardan hesaplanır:

| Kural | Hesap | Güven | Sonuç |
|---|---|---|---|
| $EK \Rightarrow O$ | $3/4$ | $\%75$ | Zayıf |
| $KO \Rightarrow E$ | $3/3$ | $\%100$ | Güçlü |
| $EO \Rightarrow K$ | $3/3$ | $\%100$ | Güçlü |

Üç kuralın desteği de $\text{sup}(EKO) = \%60$'tır. Güveni %80 eşiğini aşan iki güçlü kural bulunur: $KO \Rightarrow E\ [60\%, 100\%]$ ve $EO \Rightarrow K\ [60\%, 100\%]$.

### Soru 2: Apriori, budama oranı ve güvenin simetrisi

Kaynak: (ekrandan, 01:55:00 ve 02:00:00). Hoca bunun da önceki yıllarda sorduğu bir sınav sorusu olduğunu söyler.

On transaction'lık bir veri verilmiştir; her sepette a, b, c, d, e ürünlerinin değişik kombinasyonları bulunur. Ekranda görünen son satırlar: 7: {c, d}; 8: {a, b, c}; 9: {a, d, e}; 10: {b, d}. <!-- BELİRSİZ: Veri tablosunun 1-6. satırları karelerde görünmüyor. -->

> **Ek bilgi (derste anlatılmadı):** Bu soru büyük olasılıkla Tan, Steinbach ve Kumar'ın veri madenciliği kitabındaki bir alıştırmadır. Oradaki tablo 1: {a,b,d,e}, 2: {b,c,d}, 3: {a,b,d,e}, 4: {a,c,d,e}, 5: {b,c,d,e}, 6: {b,d,e}, 7: {c,d}, 8: {a,b,c}, 9: {a,d,e}, 10: {b,d} biçimindedir. Ekranda görünen 7-10. satırlar ve ekrandaki bütün sayımlar (ör. ae 4, bc 3, bd 6, be 4, de 6; ade 4, bde 4) bu tabloyla Python'da birebir tutar.

a) Apriori algoritmasını uygulayın ve minimum destek 0,3 ile sık ürün kümelerini bulun.

b) Verilen lattice diyagramıyla karşılaştırıldığında Apriori algoritmasının bu veri setindeki **budama oranı** nedir? Budama oranı, (1) aday üretme sırasında hiç üretilmedikleri ya da (2) aday budama adımında budandıkları için **aday olarak ele alınmayan ürün kümelerinin yüzdesi** olarak tanımlanır.

c) (a)'daki sonuçları kullanarak $\{b,d\} \Rightarrow \{e\}$ ve $\{e\} \Rightarrow \{b,d\}$ kurallarının güvenini hesaplayın. Güven simetrik bir ölçü müdür?

**Çözüm (derste verildi, hazır çözüm üzerinden anlatıldı):**

a) Minimum destek %30, yani 10 transaction'ın en az 3'ünde bulunmak gerekir.

- 1. iterasyon: 5 öğenin hepsi eşiği geçer; $L_1 = \{a, b, c, d, e\}$.
- 2. iterasyon: beşin ikili kombinasyonları 10 adaydır; hepsi sayılır. Desteği %30'un altında kalan 2 ikili elenir ve $L_2$'de 8 ikili kalır.
- 3. iterasyon: $L_2$'deki ikililerden ortak elemanı olanlar birleştirilerek 9 üçlü aday üretilir. Saymadan önce ikili alt kümelere bakılır; abc, acd, bce ve cde budanır (4 aday). Kalan 5 aday sayılır (ekrandan, 01:55:00): abd 2, abe 2, ade 4, bcd 2, bde 4. Eşiği geçen ikisi kalır:

$$L_3 = \{ade\ (4),\ bde\ (4)\}$$

- 4. iterasyon: ade ve bde'nin ortak elemanları de olduğundan dörtlü aday abde üretilir. Üçlü alt kümeleri (abd, abe, ade, bde) $L_3$'te mi diye bakılır; abd ve abe olmadığı için abde budanır (ekrandan, 02:00:00). Hiç sayma yapılmadan algoritma durur.

> **Ek bilgi (derste anlatılmadı):** Ek bilgi bloğundaki tabloyla Python'da kontrol edildiğinde elenen iki ikili ac (2) ve ce (2) çıkar; $L_2 = \{ab, ad, ae, bc, bd, be, cd, de\}$ olur. Bu, ekrandaki üçlü adaylarla (abd, abe, bcd üretilmiş; abc ve acd ac yüzünden, bce ve cde ce yüzünden budanmış) tutarlıdır.

b) Lattice diyagramında 31 düğüm vardır (ekrandan, 02:00:00).

Budama adımı olmadan Apriori (durum 1): üretilen bütün adaylar sayılır.

$$5 + 10 + 9 + 1 = 25$$

31 kombinasyondan 25'i sayılır; 6 tanesi Apriori sayesinde hiç üretilmediği için sayılmaz.

Budama adımıyla Apriori (durum 2): üçüncü iterasyonda 9 adaydan 4'ü budanır, 5'i sayılır; dördüncü iterasyonda aday doğrudan budanır.

$$5 + 10 + 5 + 0 = 20$$

31 düğümden yalnız 20'si sayılır; 11 tanesinin sayılmasından kurtulunur.

> **Ders sonrası not:** Ekranda kutu içinde "$25/31$ = Pruning Ratio (1)" ve "$20/31$ = Pruning Ratio (2)" yazılmıştı. Soruda budama oranı "aday olarak ele alınmayan kümelerin yüzdesi" diye tanımlandığı için, bu tanıma göre oranlar $6/31 \approx \%19{,}4$ (durum 1) ve $11/31 \approx \%35{,}5$ (durum 2) olur. Ekrandaki $25/31$ ve $20/31$ sayılan kümelerin oranıdır. Hocanın sözlü anlatımı ("altı tanesini", "on bir tanesini saymaktan kurtuldum") bu düzeltmeyle uyumludur.

c) Güvenler (ekrandan, 02:00:00):

$$\text{conf}(\{b,d\} \Rightarrow \{e\}) = \frac{\text{sup}(\{b,d,e\})}{\text{sup}(\{b,d\})} = \frac{4}{6} \approx \%66{,}7$$

$$\text{conf}(\{e\} \Rightarrow \{b,d\}) = \frac{\text{sup}(\{b,d,e\})}{\text{sup}(\{e\})} = \frac{4}{6} \approx \%66{,}7$$

İki güven bu örnekte aynı çıkar, çünkü $\text{sup}(\{b,d\}) = \text{sup}(\{e\}) = 6$'dır.

**Soru:** (Hoca öğrencilere) Güven simetrik bir ölçü müdür? Okun yönünü değiştirdiğimde değer aynı kalır mı? **Cevap:** Bu örnekte aynı çıkması simetrik olduğu anlamına gelmez; bu örneğe özgü bir durumdur. **Confidence simetrik bir ölçü değildir.**

Hoca bu soruyu, algoritmanın verimini ölçmek açısından güzel bir örnek olarak niteler.

## Dersin Toparlaması

Bu derste veri madenciliği stratejilerinin üçüncü kolu olan market sepeti analizi işlendi. Bir müşterinin bir alışverişteki ürünleri bir transaction'dır; ürün adetleri önemsizdir ve transaction'lar ikili bir tabloyla gösterilir. Birliktelik kuralı $X \Rightarrow Y$ ($X \cap Y = \emptyset$) biçimindedir; desteği $X \cup Y$'nin bütün transaction'lardaki sıklığı, güveni ise $X$'i alanların $Y$'yi de alma olasılığıdır. Hem desteği hem güveni eşiğin üstünde olan kurallar güçlü kurallardır ve bulunan kuralların yalnız güçlü değil, ilginç de olması gerekir.

Kural madenciliği iki aşamada yapılır: önce Apriori algoritmasıyla sık ürün kümeleri bulunur, sonra bu kümelerden kurallar yazılıp güvenleri hesaplanır. Apriori her iterasyonda aday üretir, budar, sayar ve seçer. Budama adımı, alt kümelerinden biri sık olmayan adayı hiç saymadan elediği için maliyetli sayma işlemini azaltır; lattice diyagramıyla karşılaştırma bu kazancı sayısal olarak gösterir. Derste beklenen beceriler şunlardır: verilen transaction'lardan destek ve güveni hesaplamak, Apriori ile sık ürün kümelerini bulmak ve bu kümelerden güçlü kuralları belirlemek. Apriori'nin daha verimli bir alternatifi olarak FP-Growth anıldı. Bir sonraki derste kişiselleştirilmiş öneri sistemleri işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
