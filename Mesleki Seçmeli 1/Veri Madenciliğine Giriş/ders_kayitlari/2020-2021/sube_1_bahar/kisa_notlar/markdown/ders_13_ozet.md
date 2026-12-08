# Ders 13 Çalışma Özeti: Birliktelik Kuralları, Market Sepeti Analizi ve Apriori Algoritması

## Genel Konular

- Birliktelik kurallarının veri madenciliğindeki yeri
  - Veri madenciliği stratejileri denetimli öğrenme, denetimsiz öğrenme ve market sepeti analizi olarak üç kola ayrılmıştı; birliktelik kuralları bu üçüncü koldur.
  - Etiketli veriye ihtiyaç duymadığı için denetimsiz öğrenme tarafında değerlendirilebilir. Slaytta "denetimsiz öğrenme sistemlerinde yerel örüntü keşfinin en yaygın biçimi" olarak tanımlanır (ekrandan, 00:25:00).
  - E-ticaret sitelerindeki "bu ürünü alanlar şunları da aldı" önerileri birliktelik kurallarıyla üretilir. Bu kurallar kişiye özgü değildir, bütün müşterilerin alışverişlerinden çıkarılır.
- İlginç kural kavramı
  - Klasik örnek: belirli bir müşteri grubunun hafta sonu öncesi sepetlerinde bebek bezi ve biranın birlikte sık görülmesi. Akla kolay gelmeyen ürün ikilileri ya da üçlüleri aranır.
  - Slayttaki benzetme: büyük bir veri tabanında "altın" aramak; altın, veri tabanı hakkında daha önce bilinmeyen ve açıkça ifade edilmemiş ilginç bir kuraldır (ekrandan, 00:30:00).
  - Bir market verisinde en sık satılan ikili "peynir-ekmek", ikincisi "zeytin-ekmek" çıkmıştır. Bunlar ilginç değildir; temel gıdalar çıkarılarak analiz tekrarlanmalıdır.
- Market sepeti ve transaction
  - Market sepeti, bir müşterinin mağazaya bir gidişinde sepete koyduğu ürünlerin tümüdür; buna transaction denir.
  - Her transaction, mağazada satılan ürünler kümesinin bir alt kümesidir (item set).
  - Amaç, birlikte sık satılan ürünleri bularak raf yerleşimi, indirim katalogları ve web sayfası düzeni gibi kararlarla kârlılığı artırmaktır.
- Temel kavramlar ve tanımlar (ekrandan, 00:35:00 ve 00:40:00)
  - $I = \{i_1, i_2, \dots, i_m\}$: mağazadaki $m$ farklı ürünün kümesi.
  - DB: transaction'lar kümesi; her $T$ için $T \subseteq I$.
  - Ürün adetleri dikkate alınmaz; her ürün "alındı / alınmadı" biçiminde ikili (binary) bir değişkendir.
  - $T$, $X$ ürün kümesini içerir ancak ve ancak $X \subseteq T$.
  - Birliktelik kuralı: $X \Rightarrow Y$, burada $X \subseteq I$, $Y \subseteq I$ ve $X \cap Y = \emptyset$.
- Support (destek) ve confidence (güven)
  - $\text{support}(X \Rightarrow Y) = P(X \cup Y)$: $X$ ve $Y$'nin birlikte bulunduğu transaction'ların oranı.
  - $\text{confidence}(X \Rightarrow Y) = P(Y \mid X) = \dfrac{\text{support}(X \cup Y)}{\text{support}(X)}$: $X$'i alanların ne kadarının $Y$'yi de aldığı.
  - Örnek: 10 sepette $X$ alınmış, bunların 3'ünde $Y$ de varsa güven $3/10 = \%30$.
  - Kıyafet örneği (4 transaction; ayakkabı, pantolon, gömlek, kemer, şapka, atkı sütunlu ikili tablo): pantolon ve gömleğin birlikte bulunduğu 2 transaction var, destek $2/4 = \%50$; pantolon alan 3 kişinin 2'si gömlek de almış, güven $2/3 \approx \%66{,}7$.
- Güçlü kurallar (ekrandan, 00:45:00)
  - Güven, çıkarımın gücünü; destek, örüntünün sıklığını gösterir.
  - Yüksek güven ve yüksek desteğe sahip kurallara güçlü kural denir. Birliktelik kuralı madenciliğinin görevi büyük veri tabanlarında güçlü kuralları bulmaktır.
- Birliktelik kuralı madenciliğinin iki aşaması
  - 1. aşama: desteği önceden belirlenen minimum eşiğin üstünde olan ürün kümelerini (large / frequent item set) bulmak. Bu aşama Apriori algoritmasıyla yapılır.
  - 2. aşama: bu ürün kümelerinden olası kuralları yazmak, güvenlerini hesaplamak ve güveni eşiğin üstünde olanları güçlü kural olarak işaretlemek.
- Apriori algoritması
  - Sık ürün kümelerini iteratif bulur; $k$. iterasyonda $k$ elemanlı ürün kümeleri elde edilir.
  - Her iterasyon iki adımdır: aday üretme (candidate generation), sayma ve seçme (candidate counting and selection).
  - Aday üretme kuralı (ekrandan, 01:05:00): $L_k * L_k = \{X \cup Y \mid X, Y \in L_k,\ |X \cap Y| = k-1\}$.
  - Budama (pruning): adayın bütün $(k)$ elemanlı alt kümeleri $L_k$ içinde değilse aday sayılmadan elenir.
- Itemset lattice diyagramı ve budama oranı
  - 5 ürün için lattice diyagramında $5 + 10 + 10 + 5 + 1 = 31$ düğüm vardır; Apriori kullanılmasa hepsi sayılırdı.
  - Apriori, eşiği geçemeyen kümelerin kombinasyonlarını üretmeyerek ve budamayla sayma işlemini azaltır.
- Alternatif yöntem
  - FP-Growth, Apriori'ye göre daha verimli bir sık örüntü bulma algoritmasıdır; derste yalnız adı verilip kaynak paylaşılmıştır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Budama adımı Apriori'nin özüdür
  - Budama yapılmadan çözülen soru, Apriori'nin anlaşılmadığını gösterir.
  - Çözümde budamanın açıkça yazılması ve budanan adayın saymaya hiç girmediğinin gösterilmesi beklenir.
  - Sık yapılan hata: adayı sayıp destek tutmadığı için sonradan silmek. Bu, budama değildir.
- Sayma işlemi çok maliyetlidir
  - Gerçek bir markette yüz binlerce transaction ve binlerce ürün olabilir; ikili matris çok büyüktür. Bu yüzden amaç en az sayma ile sonuca ulaşmaktır.
- Aynı transaction'da tekrar eden ürün bir kez sayılır
  - Örneğin bir sepette bir ürün iki kez geçse de "bu sepette var" diye bir kez sayılır.
- Bulunan kuralların ilginç olması gerekir
  - Market yöneticisinin zaten bildiği ilişkiler (peynir-ekmek gibi) değer üretmez; gizli ve beklenmedik ilişkiler aranır.
- Confidence simetrik bir ölçü değildir
  - Bir örnekte $X \Rightarrow Y$ ve $Y \Rightarrow X$ güvenlerinin eşit çıkması o örneğe özgüdür.
- Alfabetik sıra
  - İşlemlerde ürünleri alfabetik sırada yazmak takip etmeyi kolaylaştırır.
- Beklenen beceriler
  - Verilen transaction'lardan destek ve güven hesaplamak, Apriori ile sık ürün kümelerini bulmak, bu kümelerden kural üretip güçlü kuralları belirlemek.

## Kısa Tekrar Notları

- Birliktelik kuralı: $X \Rightarrow Y$, $X \cap Y = \emptyset$.
- Destek: $P(X \cup Y)$; güven: $P(Y \mid X) = \text{sup}(X \cup Y) / \text{sup}(X)$.
- Ürün adedi önemsiz; transaction'lar ikili tabloyla gösterilir.
- Güçlü kural: minimum destek ve minimum güven eşiklerini geçen kural.
- Apriori: $C_k$ üret, buda, say, eşikle seç, $L_k$ elde et; $C_{k+1}$'i $L_k * L_k$ ile üret.
- Budama: adayın bir alt kümesi bile $L_k$'de yoksa aday sayılmaz.
- Kurallar sık ürün kümelerinden yazılır; güven hesabı için gereken sayımlar önceki iterasyonlarda zaten yapılmıştır.
- 5 ürünlü lattice: 31 düğüm. Budama oranı, aday sayılmayan kümelerin bu düğümlere oranıdır.
- Tahta örneği (min destek %50): $L_1 = \{A, B, C, E\}$, $L_2 = \{AC, BC, BE, CE\}$, $L_3 = \{BCE\}$; $BC \Rightarrow E$ güveni %100, $BE \Rightarrow C$ güveni $2/3$.
- Örnek 1 (min destek %60, min güven %80): $L_3 = \{EKO\}$; güçlü kurallar $KO \Rightarrow E$ ve $EO \Rightarrow K$ (%100); $EK \Rightarrow O$ zayıf (%75).
- Örnek 2 (min destek %30): $L_3 = \{ade, bde\}$; $abde$ budanır; budamasız 25, budamalı 20 sayma; 31 düğümden 6 ve 11 küme sayılmaz.
- Confidence simetrik değildir.
- FP-Growth, Apriori'nin daha verimli bir alternatifidir.

## Detaylı Açıklamalar

- Tahta örneği: Apriori adım adım (ekrandan, 00:55:00, 01:00:00, 01:05:00, 01:10:00)
  - Veri: 10: {A, C, D}; 20: {B, C, E}; 30: {A, B, C, E}; 40: {B, E}. Minimum destek %50, yani 4 transaction'ın en az 2'si.
  - 1. iterasyon: tekli adaylar ve sayıları A 2 (%50), B 3 (%75), C 3 (%75), D 1 (%25), E 3 (%75). D elenir; $L_1 = \{A, B, C, E\}$.
  - 2. iterasyon: $L_1$'in ikili kombinasyonları 6 adaydır. Sayılar AB 1, AC 2, AE 1, BC 2, BE 3, CE 2. AB ve AE elenir; $L_2 = \{AC (50), BC (50), BE (75), CE (50)\}$.
  - 3. iterasyon aday üretme: $L_2 * L_2$ ile bir ortak elemanı olan ikililer birleştirilir. AC ve BC'den ABC, AC ve CE'den ACE, BC ile BE'den (ya da BE ile CE'den) BCE çıkar. Adaylar: ABC, ACE, BCE.
  - Budama: ABC'nin ikili alt kümeleri AB, AC, BC; AB $L_2$'de yok, ABC sayılmadan elenir. BCE'nin alt kümeleri BC, BE, CE hepsi $L_2$'de, aday kalır. ACE'nin alt kümesi AE $L_2$'de yok, elenir.
  - Yalnız BCE sayılır: 2 sepette var, destek %50. $L_3 = \{BCE\}$.
  - Kural üretme: $BC \Rightarrow E$ için güven $\text{sup}(BCE)/\text{sup}(BC) = 2/2 = 1$, yani %100 ve çok güçlü bir kuraldır. $BE \Rightarrow C$ için güven $2/3$. Kuralların her iki tarafındaki öğe sayısı serbesttir; $L_2$ kümelerinden de kural yazılabilir.
  - Ders sonrası not: hoca güveni bir yerde "P(BC) / P(BCE)" diye söyledi; doğrusu $P(BCE)/P(BC)$'dir. Hesaplanan sonuç (2/2) doğrudur.
  - Ders sonrası not: hocanın sözlü olarak örnek verdiği "BE'yi alanların CE'yi alması" kuralında $X \cap Y = \{E\}$ boş değildir, bu yüzden tanıma göre geçerli bir birliktelik kuralı değildir. <!-- BELİRSİZ: 01:17:21-01:17:49 arasındaki örnek kuralların bir kısmı altyazıda bozuk olabilir. -->
- Örnek 1: Apriori ve meta kural (ekrandan, 01:35:00, 01:40:00, 01:45:00)
  - Veri: T100 {M, O, N, K, E, Y}, T200 {D, O, N, K, E, Y}, T300 {M, A, K, E}, T400 {M, U, C, K, Y}, T500 {C, O, O, K, I, E}. Minimum destek %60 (en az 3 transaction), minimum güven %80.
  - $L_1$: E 4 (%80), K 5 (%100), M 3 (%60), O 3 (%60), Y 3 (%60). T500'deki iki O bir kez sayılır.
  - $L_2$: EK 4 (%80), EO 3 (%60), KM 3 (%60), KO 3 (%60), KY 3 (%60).
  - $L_3$: budamadan sonra yalnız EKO kalır, sayısı 3, destek %60.
  - Meta kural: $\forall x \in \text{transaction},\ buys(x, item_1) \wedge buys(x, item_2) \Rightarrow buys(x, item_3)$; solda iki, sağda bir öğe.
  - Kurallar: $EK \Rightarrow O$: $3/4 = \%75$ (zayıf); $KO \Rightarrow E$: $3/3 = \%100$ (güçlü); $EO \Rightarrow K$: $3/3 = \%100$ (güçlü).
- Örnek 2: Budama oranı (ekrandan, 01:50:00, 01:55:00, 02:00:00)
  - 10 transaction, 5 ürün (a-e), minimum destek 0,3 (en az 3 transaction).
  - 1. iterasyon: 5 ürünün hepsi eşiği geçer. 2. iterasyon: 10 ikili sayılır, 2'si elenir, $L_2$'de 8 ikili kalır (ab, ad, ae, bc, bd, be, cd, de).
  - 3. iterasyon: 9 üçlü aday üretilir; abc, acd, bce, cde budanır; abd, abe, ade, bcd, bde sayılır; $L_3 = \{ade, bde\}$ (her biri 4).
  - 4. iterasyon: ortak "de" ile abde üretilir; üçlü alt kümeleri (abd, abe) $L_3$'te olmadığından budanır; algoritma sayma yapmadan durur.
  - Sayma sayısı: budamasız Apriori $5 + 10 + 9 + 1 = 25$; budamalı $5 + 10 + 5 + 0 = 20$; lattice'teki 31 düğümün 6'sı ya da 11'i sayılmaz.
  - Ders sonrası not: soruda budama oranı "aday olarak ele alınmayan kümelerin yüzdesi" diye tanımlanmıştır; buna göre oranlar $6/31 \approx \%19{,}4$ ve $11/31 \approx \%35{,}5$'tir. Ekranda kutu içinde $25/31$ ve $20/31$ yazılmıştı; bunlar sayılan kümelerin oranıdır.
  - Simetri sorusu: $\{b,d\} \Rightarrow \{e\}$ ve $\{e\} \Rightarrow \{b,d\}$ güvenleri bu örnekte aynı çıkar ($4/6$), ama bu örneğe özgüdür; confidence simetrik bir ölçü değildir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
