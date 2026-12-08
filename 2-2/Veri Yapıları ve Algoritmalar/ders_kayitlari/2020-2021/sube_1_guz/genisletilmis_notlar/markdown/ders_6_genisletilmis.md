# Ders 6 Genişletilmiş Notu: Ağaçlar, İkili Ağaçlar, Ağaç Gezintileri ve İkili Arama Ağacı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ağaç Nedir?
- 2. Ağaç Örnekleri ve Ağaç Türleri
- 3. Temel Kavramlar
- 4. Ağacın Boyutlarıyla İlgili Kavramlar
- 5. Ağacın Bellekte Oluşturulması
- 6. İkili Ağaçlar ve Özel Durumları
- 7. İkili Ağaçta Yaratma, Ekleme ve Silme
- 8. İkili Ağaçta Gezinti
- 9. Alternatif Gezintiler: Özyinelemesiz Inorder ve Seviye Sıralı Gezinti
- 10. İlave İşlemler: Ağaç Kopyalama ve Ağaç Eşitliği
- 11. Çok Çocuklu Ağaçların İkili Ağaç Olarak Gösterimi
- 12. İkili Arama Ağacı
- 13. İkili Arama Ağacında Yükseklik ve Karmaşıklık

## 1. Ağaç Nedir?

Bu derste yeni bir veri yapısı tanıtıldı: ağaçlar, özellikle de ikili ağaçlar. Hoca, herhangi bir ağacın ikili ağaç biçiminde modellenebileceğini de ders içinde göstereceğini söyleyerek başladı.

Bilgisayar bilimleri açısından ilk tanım şudur: **ağaç, hiyerarşik yapıda birbirine bağlı olan ve kapalı çevrim oluşturmayan, sonlu sayıda düğümden oluşan bir veri kümesidir.** "Birbirine bağlı" ifadesi akla hemen işaretçileri ve linkli listeleri getirir. Tanımın asıl belirleyici kısmı "kapalı çevrim oluşturmayan" ifadesidir: bağlantılar hiçbir şekilde bir halka oluşturmamalıdır.

İkinci, birinciye çok benzeyen bir tanım da yapılabilir: aralarında **yönlü** bağlantılar bulunan ve aşağıdaki özellikleri taşıyan düğümler topluluğuna ağaç denir. Yön kavramı, hiyerarşide bazı düğümlerin üstte, bazılarının altta olduğunu belirtir.

- Hiçbir düğüm kendisine doğru kenar içermez. Tek düğümlük bir döngü bile olmamalıdır.
- Kök (root) adı verilen özel bir düğüm vardır. Köke gelen kenar yoktur, onun üstünde düğüm bulunmaz.
- Kök dışındaki her düğüme tek bir kenar gelir. Bir düğüme iki kenarla erişilirse kapalı çevrim oluşur. Bu madde aslında ilk tanımdaki "çevrim oluşturmayan" ifadesinin başka bir söylenişidir.
- Kökten bütün düğümlere giden yollar tekildir (yol tektir). Kökten bir düğüme giderken geçilen kenar ve düğüm dizisine **yol (path)** denir.

Bağlantılar kapalı çevrim oluşturursa yapıya **graf (dizge)** denir. Graflar ilerleyen haftalarda ayrı bir veri yapısı olarak işlenecektir.

## 2. Ağaç Örnekleri ve Ağaç Türleri

Ağaçlar bilgisayar biliminde çok sevilir ve çok kullanılır. Özellikle arama yöntemlerinde, ağaç düzgün organize edilirse arama karmaşıklığı çok azalır. Hiyerarşik verileri birbirine bağlamak için de en iyi çözüm genellikle ağaçtır.

Tek bir fark vardır: bilgisayar biliminde ağaçlar ters çizilir. Doğada kök yerde, yapraklar havadadır; bizim ağaçlarımızda kök tepede, yapraklar aşağıdadır. Hoca bunu dünya haritalarında kuzeyin hep yukarıda çizilmesine benzetti: uzaydan bakıldığında yukarısı göreli bir kavramdır.

### 2.1 Gerçek hayattan örnekler

- **Soy ağacı:** Her insanın bir annesi ve bir babası vardır; onların da birer annesi ve babası vardır. Bir kişi için çizildiğinde tam bir ağaç örneğidir. Bir anne-babanın birden çok çocuğu olabilir; ağaçta bir düğümün altındaki çocuk sayısı serbesttir.
- **Organizasyon şemaları:** Örneğin üniversitede rektör, altında rektör yardımcıları ve dekanlar, onların altında bölüm başkanları, ana bilim dalı başkanları ve öğretim üyeleri.
- **Turnuvalar:** Futbol, tenis, bilardo turnuvaları. Tenis turnuvası ikili ağaçtır: iki kişi karşılaşır, kazanan bir üst tura çıkar. 64 kişiden 32, 32'den 16, 16'dan 8 (çeyrek final), 8'den 4 (yarı final), 4'ten 2 (final) ve 1 şampiyon kalır. Her düğümün altında iki düğüm vardır (1, 2, 4, 8, 16, 32).
- **İçindekiler tablosu:** 1, 1.1, 1.1.1, 1.1.2 biçiminde ilerleyen hiyerarşik bir ağaçtır.

### 2.2 Bilgisayar biliminden örnekler

- **Dosya sistemi:** Başlı başına bir ağaçtır. Linux'ta tek bir kök (`/`) vardır; altında klasörler, onların altında alt klasörler, en altta da yaprak olarak düşünülebilecek dosyalar bulunur.
- **Veritabanı indeksleri:** B-tree, B+ tree, R-tree gibi ağaçlar tablo indekslerinde yaygın kullanılır. Düzgün organize edilmiş B-tree'ler milyonlarca kaydı 2-3 seviyede tutabilir. Bu konu Dosya Organizasyonu dersinde ayrıntılı işlenmektedir.
- **İşletim sistemleri ve derleyiciler:** Kodda iç içe döngüler ve iç içe ifadeler vardır. Bunların ayrıştırılması (parse) için derleyiciler ağaçları sıkça kullanır.
- **Oyunlar:** Üç boyutlu oyunlarda ortamdaki nesnelerin birbiriyle ilişkisi, hangi odaya girilebileceği, bir nesne alındığında başka nelerin yapılabileceği ağaç yapılarıyla tutulur.

### 2.3 Ağaç türleri

Slaytta iki örnek gösterildi: her düğümden en çok iki düğüm çıkan basit bir ikili ağaç ve Hint-Avrupa dil ailesinin dağılımını gösteren bir ağaç. İkincisinde kök üç dala ayrılır (İtalik, Helen, Germen); Helen kolunun altında yalnız bir düğüm (Yunanca) vardır; Germen kolu Kuzey ve Batı olarak ikiye, bunlar da üçer kola ayrılır. Yani farklı düğümlerin farklı sayıda çocuğu olabilir.

Tek kural, yapraklardan köke doğru giderken her düğümün yalnız bir üst düğümü olmasıdır. Örneğin Kuzey Germen koluna bağlı İzlandaca düğümü bir de Yunanca düğümüne bağlanırsa kapalı bir çevrim oluşur ve yapı artık ağaç olmaz. Alt düğüm sayısının ise bir önemi yoktur.

Hoca ayrıca şu türleri gösterdi:

- **İkili ağaç:** Her düğümden en çok iki düğüm çıkar. Çocuğu olan düğümlere **iç düğüm (internal node)**, çocuğu olmayanlara **dış düğüm (external node)** denir.
- **Üçlü ağaç:** Her düğümden üç düğüm çıkar. (Hoca slayttaki şekilde küçük bir çizim hatası olduğunu söyledi.)
- **Köklü ağaç:** Düğümlerden 1, 2, 3, 4 gibi farklı sayıda çocuk çıkabilir, ama tek bir kök vardır. Nereden bakıldığına göre kök farklı seçilebilir.
- **Serbest ağaç:** Bir graf gibi görünür ama hiç kapalı çevrimi yoktur. Bu yüzden ağaç tanımını karşılar; herhangi bir düğüm kök seçilip geri kalanlar onun altında düzenlenebilir. Ağaç veri yapısında mutlaka bir kök düğüme ihtiyaç vardır.

## 3. Temel Kavramlar

Bu kavramların çoğu tanımlarda zaten kullanıldı, ama hoca bunları tek tek tekrar etti. Hepsi slayttaki ağaç üzerinden anlatıldı: A kök; A'nın çocukları B ve C; C'nin çocukları D ve E; D'nin çocukları F ve G; G'nin çocuğu H (ekrandan, 00:30:00).

- **Düğüm (node):** Veri ve diğer düğümlere bağlantı içeren yapı. "Node" adı akla hemen bir `struct` getirmelidir: içinde herhangi türden bir veri ve çocuklara olan işaretçiler tutulur. Veri ve bağlantılar bir kayıt (struct) olarak birlikte oluşturulur.
- **Kök (root):** Ağaçtaki bütün düğümlerin atası olan, hiyerarşinin en tepesindeki tek düğüm. Örnekte A.
- **Ata/ebeveyn (parent):** Alt ağaç olarak düzenlenmiş evlat düğümler içeren düğüm. Kök de bir ebeveyndir. B ebeveyn değildir, çünkü altında düğüm yoktur. C, D ve G ebeveyndir. Yani A, C, D ve G ebeveyn özelliğini taşır.
- **Çocuk/evlat (child):** Bir ebeveynin altındaki düğüm. Ağacın düğümleri sıfır ya da daha çok çocuk içerebilir. C, A'nın; D ve E, C'nin; G, D'nin çocuğudur. D hem çocuk hem ebeveyndir; bu, bakış yönüne bağlıdır.
- **Yaprak (leaf):** Alt ağacı olmayan, linkleri NULL olan düğüm. B, E, F ve H yapraktır.
- **Kardeş (sibling):** Aynı ebeveyne sahip düğümler. B ile C, D ile E, F ile G kardeştir.

Bu adlar konuşurken kolaylık sağlamak için verilir.

## 4. Ağacın Boyutlarıyla İlgili Kavramlar

Ağacın boyutlarını ifade etmek, işlem karmaşıklığını ölçmek için de önemlidir. Hoca slaytta animasyon koymayı unuttuğunu, bu yüzden tanımların ekrana bir arada geldiğini söyledi (ekrandan, 00:30:00).

### 4.1 Derece

Bir düğümün doğrudan sahip olduğu çocuk sayısına o düğümün **derecesi (degree)** denir. Örnekte G'nin bir çocuğu olduğu için derecesi 1, C'nin iki çocuğu olduğu için derecesi 2'dir. **Ağacın derecesi**, düğümlerin dereceleri içindeki en büyük değerdir: düğümlerin hepsi 2 dereceli olup bir tanesi 3 dereceliyse ağacın derecesi 3'tür.

### 4.2 Yükseklik, derinlik ve seviye

Kökten yapraklara erişirken kaç kenardan geçildiği karmaşıklığı belirler. Örneğin F'ye erişmek için üç kenardan geçmek gerekir. Ağaç ne kadar yüksekse karmaşıklık o kadar artar.

- **Yükseklik (height):** Slayttaki tanıma göre ağaçta kök ile yapraklar arasındaki en uzun yolun kenar sayısıdır. Slaytta "kökün (çocuğu varsa) yüksekliği 1'dir" notu da vardır.
- **Derinlik (depth):** Bir düğümden köke olan kenar sayısıdır. Kökün derinliği 0'dır.
- **Seviye (level):** Bir düğümün kök düğümle arasındaki kenar sayısına göre verilen sıra; kökün seviyesi 1, çocuklarının seviyesi 2'dir. Yani $\text{Level} = \text{Depth} + 1$.

Hoca derinliği sayarken sıfırdan, yüksekliği ve seviyeyi sayarken birden başlandığını belirtti. Örnek ağaçta birinci seviye A, ikinci seviye B ve C, üçüncü seviye D ve E, dördüncü seviye F ve G, beşinci seviye H'dir. Bazı kaynaklarda yükseklik ve derinlik aynı şey gibi geçer.

> **Hocanın vurgusu:** Bu ayrıma çok takılmayın. Bizim için önemli olan yükseklik ve seviyedir; karmaşıklık hesaplarında en çok bu ikisini kullanacağız.

Her düğümün en çok iki çocuğu olan bir ikili ağaçta $h$ yükseklik için en çok

$$2^h - 1$$

düğüm bulunabilir (ekrandan, 00:30:00). Hoca "eksi bir"in kökte tek düğüm olmasından geldiğini söyledi; burada $h$ birden başlayarak sayılır.

> **Ders sonrası not:** Yükseklik kenar sayısıyla ölçülürse (kökten en uzak yaprağa giden kenar sayısı $h$), ikili ağaçta en çok düğüm sayısı $2^{h+1} - 1$ olur. $2^h - 1$ formülü $h$ seviye sayısı olduğunda doğrudur. Hoca üçlü ağaç için "$3^{h-1}$ ... eksi iki" gibi bir ifade kullandı; $h$ seviyeli üçlü ağaçta en çok düğüm sayısı doğrusu $1 + 3 + \dots + 3^{h-1} = \frac{3^h - 1}{2}$'dir.

### 4.3 Ata, torun ve alt ağaç

Slaytta ilişkiler bir kez daha toplu yazıldı:

- A'dan B'ye bir kenar varsa A, B'nin ebeveynidir; B de A'nın çocuğudur.
- Aynı ebeveynin çocukları birbirinin kardeşidir.
- A'dan B'ye bir yol varsa A, B'nin **atası (ancestor)**, B de A'nın **torunudur (descendant)**.
- Bir düğüm, bütün torunlarıyla birlikte bir **alt ağaç (subtree)** oluşturur.
- Hiç evladı olmayan düğüm yapraktır; atası olmayan düğüm ağacın köküdür.

Hoca ata-torun ilişkisini D düğümüyle anlattı: D'den yukarı doğru C'ye (ebeveyn) ve oradan A'ya gidilebilir, yani C ve A D'nin atalarıdır. Aşağı doğru G'ye (çocuk) ve oradan H'ye gidilebilir, yani G ve H D'nin torunlarıdır. Bir katmandan fazla yukarı ya da aşağı gidildiğinde ata/torun ifadeleri kullanılır.

D'den başlayıp F, G, H düğümlerini içeren parça da bir ağaçtır, ama bütün ağacın bir **alt ağacıdır**. Alt ağaç kavramı özellikle öz yinelemeli algoritmalarda çok kullanılacaktır: aynı işlemler alt ağaçlara doğru tekrar tekrar yapılır. Bir ağaca erişmek için genellikle kök düğümün referansını vermek yeterlidir; çocuklara ilerleyerek bütün düğümlere ulaşılır.

### 4.4 Derinlik ile yükseklik ilişkisi

Hoca kafa karışıklığını gidermek için başka bir kaynaktan alınmış bir şekil gösterdi. Bu ağaçta her düğümde derinlik ile yüksekliğin toplamı 3'tür. Kökün derinliği 0, yüksekliği 3'tür (aşağı doğru üç kenar gidilebilir). Ara düğümlerde örneğin derinlik 1 - yükseklik 2 ya da derinlik 2 - yükseklik 1 görülür. Yaprakların yüksekliği 0'dır; en derindeki yaprağın derinliği 3'tür. Yani en üstte ve en altta derinlik ile yükseklik birbirinin tümleyeni gibidir.

### 4.5 Örnek ağaç üzerinde kavramlar

Slayttaki ikinci örnek ağaçta (ekrandan, 00:40:00) A kök; A'nın çocukları B ve C; B'nin çocukları D ve E; C'nin çocukları F, G ve H; H'nin çocuğu I'dır. Hoca şu soruları sorup cevapladı:

- A kök düğümdür.
- B, D ve E'nin ebeveynidir; D ve E, B'nin çocuklarıdır.
- C, aynı seviyedeki B'nin kardeşidir.
- D, E, F, G ve I yapraklar (dış düğümler), A, B, C ve H iç düğümlerdir.
- E'nin seviyesi 3'tür.
- B'nin derecesi 2'dir. Ağacın derecesi 3'tür (C'nin üç çocuğu vardır).
- I'nın ataları A, C ve H'dir.
- C'nin torunları F, G, H ve I'dır.

Slaytta "ağacın yüksekliği (derinliği) 3'tür" yazar; bu değer kenar sayısıyla ölçülmüştür. Seviyeler ise 1'den 4'e kadar numaralanmıştır.

## 5. Ağacın Bellekte Oluşturulması

### 5.1 İşaretçilerle (struct ile) oluşturma

Ağaç, iki işaretçili bir `struct` ile oluşturulur. Önce `typedef` ile `struct node` tipinde bir işaretçi tanımlanır ve `tree` adı verilir; sonra `node` yapısı tanımlanır. İçinde bir veri (örnekte basit olsun diye tamsayı ya da karakter) ve sol ile sağ alt ağaçları gösteren iki `tree` işaretçisi vardır. Bu işaretçiler de `tree` tipindedir, çünkü onlar da alt ağaçlara sahip olabilir.

Bağlantılar sol/sağ (left/right) diye adlandırılırsa ikili ağaç elde edilir. Bağlantılar çocuk ve kardeş (child/sibling) diye kurulursa **genel ağaç** yapısı elde edilir. Hoca, ilk çocuk ve ilk kardeş gösterildiği sürece üçlü, beşli, sekizli her ağacın bu iki işaretçiyle oluşturulabileceğini söyledi (bkz. Bölüm 11).

`createTree` fonksiyonu bir değer alır ve bir `tree` döndürür: `malloc` ile yer ayırır, gelen veriyi yazar, `left` ve `right` alanlarını NULL yapar ve yeni düğümü döndürür. Böylece tek düğümden oluşan bir ağaç yaratılır. Hoca bellek kontrolünü (ayrılamadıysa hata verme) kısa olsun diye yazmadığını, gerektiğinde eklenmesi gerektiğini söyledi.

Düğüm ekleme için bir karar kuralı gerekir. En basit kural, ikili arama ağacında olduğu gibi küçük değerleri sola, büyük değerleri sağa yerleştirmektir. Kod linkli liste mantığıyla çalışır, yalnız iki link vardır.

### 5.2 Tablo (dizi) ile oluşturma: temel fikir

Slayttaki temel fikir (ekrandan, 00:45:00):

- İşaretçi kullanmak yerine sol ve sağ evladı göstermek için dizi indisleri kullanılabilir.
- Yeni bir eleman gerektiğinde nereye eklenebileceğini gösteren bir **boş** değişkeni kullanılabilir. Sonraki boş alan bu adresin sol ya da sağ evladında yer alabilir.
- Birlikte, dizide kullanılabilir yerlerin listesine **boş listesi (free list)** denir.

Hoca bunu linkli listeleri anlatırken önce diziyle anlattığı yönteme benzetti. Üç gözlü bir dizi (ya da matris) düşünülür: birinci gözde değer, ikinci gözde sol çocuğun indisi, üçüncü gözde sağ çocuğun indisi tutulur. Bu yöntem dizi olduğu için hızlı ve kolay görünür, ama dizinin erişim mantığı yüzünden esnek değildir. İşaretçilerle ağaç kurmak çok daha verimlidir.

### 5.3 Tablo gösterimi örneği

Slayttaki örnek ağaçta (ekrandan, 00:50:00) kökte Jane, onun çocukları Bob ve Tom, Bob'un çocukları Alan ve Ellen, Tom'un tek çocuğu Nancy vardır. Kök 0 indisinde durur.

| İndis | Veri | Sol evlat | Sağ evlat |
|---|---|---|---|
| 0 | Jane | 1 | 2 |
| 1 | Bob | 3 | 4 |
| 2 | Tom | 5 | -1 |
| 3 | Alan | -1 | -1 |
| 4 | Ellen | -1 | -1 |
| 5 | Nancy | -1 | -1 |

Sağ evladın -1 (ya da NULL) olması o çocuğun olmadığını gösterir. Alan, Ellen ve Nancy yapraktır. İlk boş göz 6'dır.

- **Ekleme:** Mary, Nancy'nin çocuğu olarak eklenmek istenir. Mary ilk boş göz olan 6'ya yazılır, boş göstergesi bir artırılarak 7 yapılır. Nancy'nin sol evlat alanına 6 yazılır. Tek bir indis atamasıyla Mary, Nancy'nin altına çocuk olarak eklenmiş olur.
- **Silme:** Ellen silinmek istenir. Ellen 4. gözdedir; değeri silinir. Boş göstergesi 7'yi kaybetmemek için 4. gözün sağ evlat alanına 7 yazılır ve boş göstergesi 4 yapılır. Artık ilk yazılacak değer 4. göze yazılacaktır. Slaytta silme sonrası tabloda 4. gözün verisi "?", sol evladı -1, sağ evladı 7; 7. gözün sağ evladı 8, 8. gözünki 9 görünür ve boş göstergesi 4'tür. Böylece boş gözler kendi aralarında bir liste oluşturur.
- **Yeniden ekleme:** Nancy'nin ikinci çocuğu olarak William gelirse 4. göze yazılır. 4. gözün sağ alanındaki 7 boş göstergesine geri alınır ve William'ın sağ evladı -1 yapılır. Nancy'nin sağ evladı -1'den 4'e güncellenir.

> **Ders sonrası not:** Ellen silindiğinde ebeveyni Bob'un sağ evlat alanının da -1 yapılması gerekir. Slayttaki tabloda bu alan hâlâ 4 olarak görünüyor (ekrandan, 00:50:00); aksi halde Bob'dan silinmiş bir göze ulaşılır.

Kod olarak bu gösterim için bir üst sınır tanımlanır (örneğin en çok 100 göz; dinamik dizi de kullanılabilir ama indisler karışabilir). Veri, `left` ve `right` alanlı bir düğüm yapısından `MAX` elemanlı bir dizi kurulur. Kökü ve ilk boş elemanı tutmak için iki ek tamsayı değişkene ihtiyaç vardır. Sol/sağ yerine çocuk/kardeş tutulursa aynı mantıkla genel ağaç kurulur.

### 5.4 Dizi tabanlı gösterim

Bir ikili ağaçta düğümler seviye seviye diziye yerleştirilirse çocuk ve ebeveyn indisleri hesapla bulunur:

$$\text{sol}(j) = 2j + 1, \qquad \text{sağ}(j) = 2j + 2, \qquad \text{ebeveyn}(j) = \left\lfloor \frac{j-1}{2} \right\rfloor$$

"Artı 1" ve "artı 2" yazılmasının nedeni dizinin 0. gözden başlamasıdır: kökten ($j = 0$) 1'e ve 2'ye gidebilmek gerekir. Ebeveyn hesabında $j$ tek ya da çift olabileceği için sonucun tabanı (floor) alınır.

Slayttaki bilgi (ekrandan, 00:55:00): $n$ eleman için $2^n - 1$ yere ihtiyaç duyarız. Ağaç tam dolu ise dizide boşluk olmaz; tam dolu değilse pek çok yer israf edilir.

- **Örnek 1:** 1 kökünün çocukları 2 ve 3, 3'ün sol çocuğu 6 olsun (4., 5. ve 7. konumlar boş). Dizi 1, 2, 3, boş, boş, 6, boş biçimindedir. İleride dolabilecekleri için bu gözler ayrılmak zorundadır.
- **Örnek 2:** 1'den sağa 3'e, 3'ten sağa 7'ye giden bir ağaçta (bu aslında bir linkli listedir) 7 gözlük alan ayrılır, ama içinde yalnız 3 değer vardır; 4 göz boştur. Bir seviye daha olsaydı daha da çok yer israf edilirdi.
- **Örnek 3:** Seviye seviye okunan P, G, R, B, H, V, K ağacında P 0'da, G 1'de, R 2'dedir. B 3'te, H 4'tedir. R'nin sol çocuğu olmadığı için 5. göz boştur; V 6'dadır. B'nin çocuğu olmadığı için 7 ve 8 boştur; H'nin sol çocuğu olmadığı için 9 boştur; K 10'dadır. Dizi 0'dan 14'e kadar 15 göz olmalıdır; V'nin çocukları olmadığı için kalan gözler de boştur.
- **En kötü durum:** Hep sağ çocuk eklenir: P'den R'ye, R'den V'ye, V'den Z'ye. Yine 15 gözlük dizi gerekir: 0. gözde P, 2. gözde R, 6. gözde V, 14. gözde Z vardır; 1, 3-5 ve 7-13 boştur. 4 değer için 15 göz ayrılır.

Boş göz listesiyle bir ölçüde iyileştirme yapılabilir, ama taban yaklaşımda $2^n - 1$ göz gerekir. Bu, ciddi bir bellek israfıdır.

> **Hocanın vurgusu:** Ağaçların çok verimli olduğunu söyledik, ama düzgün gerçeklenmezse belleği $2^n$ boyutunda kaplayan, yani mekân karmaşıklığı üstel olan bir yapıyla karşılaşabilirsiniz.

## 6. İkili Ağaçlar ve Özel Durumları

### 6.1 Tanım

**İkili ağaç**, hiçbir düğümünün ikiden fazla çocuğu olmayan ağaçtır. Öz yinelemeli tanımı: ikili ağaç ya boştur ya da bir kök düğüm ve buna bağlı, sol ve sağ alt ağaç adı verilen iki bağımsız ikili ağaçtan oluşan sonlu düğümler kümesidir.

Boş küme de ikili ağaç tanımını sağlar. Tek düğüm bir ikili ağaçtır; yalnız sol alt ağacı olan bir kök de ikili ağaçtır. Slaytta gösterilen diğer örnekler de (tam ikili ağaçlar dahil) ikili ağaçtır.

İkili ağaç üzerinde yapılabilecek işlemler: ikili ağaç yaratmak; iki alt ağaç ve bir kök verisinden yeni bir ağaç kurmak; sol ya da sağ alt ağacı almak; içindeki bir elemana erişmek, yani arama yapmak.

### 6.2 Full, complete ve perfect binary tree

- **Full binary tree:** Her düğümün ya 0 ya 2 çocuğu vardır. Başka bir deyişle yapraklar hariç bütün düğümlerin 2 çocuğu vardır; tek çocuklu düğüm yoktur. Slayttaki örnekte (ekrandan, 01:15:00) 18'in çocukları 15 ve 20, 15'in çocukları 40 ve 50, 40'ın çocukları 30 ve 50'dir.
- **Complete binary tree:** Son seviye hariç bütün seviyeler tam doludur ve son seviye en soldan dolmaya başlar (bir yere kadar ya da tamamen). Slayttaki örnekte 18; 15 ve 30; 40, 50, 100, 40 seviyeleri tam doludur; son seviyede 40'ın çocukları 8 ve 7, 50'nin sol çocuğu 9 vardır. 50'nin tek çocuğu olduğu için bu ağaç full değildir, ama complete tanımını karşılar.
- **Perfect binary tree:** Bütün iç düğümlerin iki çocuğu vardır ve bütün yapraklar aynı seviyededir. Slayttaki örnek (ekrandan, 01:20:00) 18; 15, 30; 40, 50, 100, 40'tır. Bu ağaç full'dür (0 ya da 2 çocuk kuralı), complete'tir (son seviye bile tamamen dolu) ve tamamen dolmuştur. $h$ seviyeli perfect ağaçta $2^h - 1$ düğüm vardır.

> **Ders sonrası not:** Hoca "bütün full binary tree'ler aslında complete binary tree'dir" dedi; bu doğru değildir. Slayttaki full örneğinde 20'nin çocuğu yokken 4. seviyede 30 ve 50 bulunur; 3. seviye tam dolu olmadığı için bu ağaç complete değildir. Her perfect ağaç ise hem full hem complete'tir.

### 6.3 Dengeli ve dejenere ikili ağaçlar

- **Balanced (dengeli) binary tree:** $n$ düğüm varken ağacın yüksekliği $\log n$ ise ağaç dengelidir. Diğer tanım: kökten bakıldığında sol alt ağacın yüksekliği ile sağ alt ağacın yüksekliği arasındaki fark küçükse ağaç dengelidir. Hoca önce "2'den fazla değilse" dedi, hemen ardından "aradaki fark 1 olacak, 2 olduğunda dengeyi bozuyoruz" diye düzeltti. Örneğin yalnız sağa uzanan 1-3-7 ağacında denge yoktur; complete örneğinde sol ve sağ alt ağaçlar arasındaki seviye farkı 1 olduğu için denge vardır.
- **Degenerated (pathological) binary tree:** Her düğümün tek çocuğu vardır (slaytta "linkli liste haline gelir" notuyla). Çocuklar hep sağa ya da hep sola gidebilir, karışık da olabilir. Aslında `left` ve `right` işaretçilerinden biri hep NULL, diğeri doludur; bu bir tekli linkli listedir.

Denge neden iyidir? Arama yapılırken çok derine inilmez; $\log n$ karşılaştırma mertebesinde kalınır. $\log n$ işaretçi takip edilerek işlem yapılıyorsa karmaşıklık $O(\log n)$, $n$ kez böyle bir şey yapılıyorsa $O(n \log n)$ olur; sürekli $n^2$'ye gidilmez. Dejenere ağaçta ise bir arama ya da gezintide $n$ düğümün hepsi gezilir: karmaşıklık $\log n$'den $n$'e çıkar. Bu yüzden dejenere ağaçlar kötü kurulmuş ağaçlardır ve yeniden düzenlenerek dengeli hale getirilmeleri gerekir.

Hoca dengeleme yöntemlerini anlatmak istediğini, ama ders kapsamına yetişmediğini söyledi:

- **AVL ağaçları** basit bir hileyle dengeyi sağlar: yükseklik farkı 2 olduğunda bir rotasyon yapılır (iki olasılık vardır: tekli ve ikili rotasyon), ağacın ya da alt ağacın o parçası yeniden dengeli hale gelir. Özellikle ekleme ve silmede kullanılır; ekleme görece kolay, silme daha maliyetlidir.
- **Splay ağaçları** silmede de daha iyi çalışır.
- İkili değil çok yollu olsun denirse **B-tree**'ler ve onların özel halleri olan 2-3 ve 2-3-4 ağaçları vardır.
- **Red-black ağaçları** dengenin otomatik sağlanması için ortaya atılmış bir başka yöntemdir.

> **Hocanın vurgusu:** Merak ediyorsanız özellikle AVL ve red-black ağaçlarına mutlaka bakın. Buradaki temeli aldıktan sonra mantığı kolayca ilerletirsiniz.

## 7. İkili Ağaçta Yaratma, Ekleme ve Silme

### 7.1 Bağlı gösterim

Bağlı gösterimde kök düğümün verisi ve `left`, `right` adlı iki linki vardır. Hocanın slaytta gösterdiği ağaçta A kökünün sol çocuğu B, sağ çocuğu C'dir. B'nin soluna inildiğinde D'ye, D'nin solunda H'ye (solu ve sağı NULL, yani yaprak), sağında I'ya (yaprak) ulaşılır. B'nin sağ çocuğu da bir yapraktır; C'nin çocukları F ve G'dir. <!-- BELİRSİZ: Altyazıda B'nin sağ çocuğu "A" diye geçiyor; büyük olasılıkla E'dir, slaytın karesi yok. -->

Dejenere örnekte A'nın sağı yoktur, soluna gidilir: B; B'nin sağı yok, solu C; C'nin solu D; D'nin solu E; E'nin iki linki de NULL'dır. İkili linkli bir yapı tanımlanıp linklerin hep biri NULL tutulduğu için aslında bir linkli liste kurulmuş olur.

### 7.2 Yaratma ve ziyaret

Hoca yaratma kodunu bu kez karakter verisiyle yeniden gösterdi; A'dan Z'ye harflerle çalışmak istediğini söyledi (ekrandan, 01:25:00):

```c
typedef struct node *tree;
typedef struct node{
        char data;
        tree left, right;
}node;

tree createTree(char data){
        tree T = (tree)malloc(sizeof(tree));
        T->data = data;
        T->left = NULL;
        T->right = NULL;
        return T;
}

void visit(tree t){
        printf("%c\n", t->data);
}
```

`createTree` tek bir düğüm yaratır: verisini koyar, solunu ve sağını NULL yapar ve çağırana döndürür. `visit` ise verilen işaretçinin (kök, ara düğüm ya da yaprak olabilir) verisini `%c` ile yazdırır. Derste ziyaret yalnız `printf` yapar, ama burada istenen işlevsel kod yazılabilir. `visit` gezintilerde kullanılacaktır.

> **Ders sonrası not:** `malloc(sizeof(tree))` yalnız bir işaretçi boyutu kadar (64 bit sistemde 8 bayt) yer ayırır; bir `node` (bir `char` ve iki işaretçi) buna sığmaz. Doğrusu `malloc(sizeof(node))` ya da `malloc(sizeof(*T))` olmalıdır. Aynı hata `copyTree` kodunda da vardır.

### 7.3 Eleman ekleme

Bir düğümün altına, soluna ya da sağına yeni bir düğüm yaratıp bağlantısını kurmak ve değerini atamak gerekir. Sola mı sağa mı konacağına karar veren algoritma tamamen tasarımcıya kalmıştır. En basit kural: yeni değer düğümdeki değerden küçükse sola, büyükse sağa eklenir. Örneğin düğümde 8 varken 5 sola, 9 sağa eklenir.

Bu kural ekleme sırasına göre kötü sonuç verebilir. 8, 7, 5, 3, 1 sırasıyla gelirse ağaç sola uzanan bir linkli listeye döner. Oysa 5 kök olsaydı, bir yanına 3, bir yanına 7, onların altına 1 ve 8 konsaydı daha dengeli bir ağaç elde edilirdi. Bunun yöntemleri AVL gibi algoritmalardan geçer.

Slayttaki ekleme kodu (ekrandan, 01:30:00):

```c
tree insert(tree node, char data){
       if (node == NULL) return createTree(data);

       if(data < node->data)
              node->left = insert(node->left, data);
       else if (data > node->data)
              node->right = insert(node->right, data);

       return node;
}
```

İlk kontrol şudur: ağaç boşsa önce bir düğüm yaratılır ve döndürülür. Ağaç boş değilse yeni veri düğümün verisinden küçükse sol alt ağaca, büyükse sağ alt ağaca öz yinelemeli olarak eklenir. Başka bir `else` yoktur: değer eşitse yeni düğüm yaratılmaz, var olan düğümün adresi döndürülür.

Hoca kalemle çizerek şu sırayla ekleme yaptı (ekrandan, 01:30:00):

- **8:** Ağaç boş; 8 kök olur.
- **5:** 5 < 8, sola gidilir. `node->left` NULL olduğu için orada 5 değerli yeni düğüm yaratılır ve döndürülür; 8'in sol işaretçisi artık bu düğümü gösterir.
- **7:** 7 < 8, sola gidilir. 5 değerli düğüm NULL değil; 7 < 5 yanlış, 7 > 5 doğru, sağa gidilir. Üçüncü çağrıda `node->right` NULL'dır; 7 değerli düğüm yaratılıp 5'in sağına bağlanır.
- **9:** 9 < 8 yanlış, 9 > 8 doğru; sağ NULL olduğu için 9 yaratılır.
- **6:** 6 < 8, sola; 6 < 5 yanlış, 6 > 5, sağa; 7 değerli düğümde 6 < 7, sola; burada 6 yaratılır.

Gelme sırasına göre ağaç kötü de olabilir, ama mekanizma hep aynıdır: dolu mu, boş mu? Boşsa düğümü yarat ve bağla.

### 7.4 Eleman silme

Silme her zamanki gibi daha karmaşıktır: önce arama yapılıp sonra silinir. Slayttaki kod (ekrandan, 01:35:00):

```c
tree del(tree root, char data){
          if (root==NULL) return root;

          // silinecek küçükse soldadır
          if(data < root->data)
                    root->left = del(root->left, data);
          //silinecek büyükse sağdadır
          else if(data > root->data)
                    root->right = del(root->right, data);
          // bu nodu sileceğiz
          else{
                    //node with 1 or 0 child
                    if (root->left == NULL){
                              tree temp = root->right;
                              free(root);
                              return temp;
                    }
                    else if (root->right == NULL){
                              tree temp = root->left;
                              free(root);
                              return temp;
                    }
                    tree temp = minValueNode(root->right);
                    root->data = temp->data;

                    root->right = del(root->right, temp->data);
          }
          return root;
}
```

Kök NULL ise silme bitmiştir ve kök döndürülür. Silinecek değer küçükse sola, büyükse sağa gidilir. Ne küçük ne büyükse eşittir; bu düğüm silinecektir. Hoca bu kodu ikili arama ağacını anlatmadan biraz erken verdiğini, ders sonunda yeniden ele alacağını söyledi (bkz. Bölüm 12.4). Mantık olarak üç durum vardır:

- **Çocuğu yok:** Eleman doğrudan silinir.
- **Tek çocuğu var:** Çocuk alınıp silinen düğümün yerine konur, düğüm `free` edilir. Örneğin 7'nin tek çocuğu 6 ise 6 yukarı taşınır ve hiyerarşi bozulmadan 7 silinir.
- **İki çocuğu var:** Yerine kimin geçeceğine karar verilmelidir. Küçüklük-büyüklük hiyerarşisini bozmamak için ya sol alt ağaçtaki en büyük eleman ya da sağ alt ağaçtaki en küçük eleman silinen düğümün yerine taşınır.

Hoca ağaca 3 (5'in solu) ve 1 (3'ün solu) ekleyip 5'i sildi. 5'in iki çocuğu vardır. Sağ alt ağacın en küçüğü, sağ alt ağaçta gidilebildiği kadar sola gidilerek bulunur: 6. 6, 5'ten büyük olduğu için soldaki değerlerden hep büyük kalır; sağ alt ağaçtaki en küçük değer olduğu için de sağdakilerden küçüktür. Yani 6'yı 5'in yerine yazmak hiyerarşiyi bozmaz. Sol alt ağacın en büyüğü (3) seçilseydi de hiyerarşi bozulmazdı, ama 3'ün yerine de 1'in yukarı alınması gerekirdi.

Kodda solu boşsa sağdaki, sağı boşsa soldaki çocuk döndürülür; iki çocuk varsa `minValueNode` ile sağ alt ağacın en küçüğü bulunur (bu fonksiyon henüz yazılmamıştır), değeri buraya taşınır ve sağ alt ağaçtaki o düğüm silinir. Sonuçta ağaç preorder sırasıyla 8, 6, 3, 1, 7, 9 olur ve hiyerarşi bozulmaz (python ile doğrulandı).

## 8. İkili Ağaçta Gezinti

### 8.1 Gezinti nedir?

İkili ağaçta küçükler sola, büyükler sağa konarak bir düzen kuruldu (tersi ya da başka bir karar mekanizması da olabilir). Düğümlerdeki değerleri algoritmalarda kullanabilmek için onlara erişen bir mekanizma gerekir. Ağaçtaki bütün düğümlere erişme ya da hepsi üzerinde işlem yapmak için bir döngü kurma yöntemine **gezinti (binary tree traversal)** denir.

Soru şudur: ikili ağaçta bütün düğümleri yalnız bir kez ziyaret ederek nasıl gezebiliriz (ekrandan, 01:40:00)? İki ana yaklaşım vardır:

- **Derinlik öncelikli (depth first) gezinti:** Graflarda ileride DFS olarak gerçeklenecektir.
- **Genişlik öncelikli (breadth first) gezinti, seviye sırası:** Graflarda BFS ile gerçeklenecektir. Hoca buna en sonda döneceğini söyledi.

### 8.2 L, V, R dizilişleri

Bir düğümde üç iş yapılabilir: sola gitmek (L, moving left), düğümü ziyaret etmek (V, visiting node) ve sağa gitmek (R, moving right). Slaytta altı diziliş yazılıdır: LVR, LRV, VLR, VRL, RVL, RLV. Hoca bunları tek tek tartıştı:

- **LVR:** Gidebildiğin kadar sola git, düğümü kullan, sonra sağ taraf varsa onu gez. Mantıklı.
- **LRV:** Önce gidebildiğin kadar sola, sonra sağa git, en sonda düğümü işle. İlk bakışta garip görünür, ama ileride bunun da gerekli olduğu görülecektir.
- **VLR:** Önce kökü işle, sonra sol alt ağacı bitir, sonra sağ alt ağacı bitir. Mantıklı.
- **VRL:** VLR'nin tersten okunuşu; gereksiz.
- **RVL:** LVR'nin aynası; gereksiz.
- **RLV:** LRV'nin tersi; gereksiz.

Geriye "önce sola, sonra sağa" giden üç gezinti kalır: **VLR preorder**, **LVR inorder**, **LRV postorder**.

### 8.3 Preorder (kök önde) gezinti

Slayttaki temel fikir (ekrandan, 01:45:00):

1. Kökü ziyaret et.
2. Öz yinelemeli olarak sol alt ağacı kök önde dolaş.
3. Öz yinelemeli olarak sağ alt ağacı kök önde dolaş.

Örnek ağaç 7 düğümlüdür: 60 kökünün sol çocuğu 20, sağ çocuğu 70; 20'nin sol çocuğu 10, sağ çocuğu 40; 40'ın sol çocuğu 30, sağ çocuğu 50.

- 60 kök olduğu için ilk ziyaret edilir.
- Sol alt ağaca geçilir. Bu alt ağaç tek düğüm değildir; kendi kökü, sol ve sağ alt ağaçları vardır. Bu yüzden aynı üç adım öz yinelemeli olarak uygulanır: önce kökü 20 işlenir.
- 20'nin sol alt ağacının kökü 10 işlenir. 10'un sol ve sağ alt ağacı yoktur; geri çıkılır.
- 20 için ikinci adım bitti; üçüncü adımda sağ alt ağaca, 40'a gidilir. 40 kök olduğu için işlenir (dördüncü işlenen düğüm).
- 40'ın solu 30 işlenir, sağı 50 işlenir. Sonra geri gelinir: 40 bitti, 20 bitti.
- 60 için ikinci adım tamamlandı. Üçüncü adımda sağ alt ağaç dolaşılır: tek düğüm 70 işlenir.

Sıra: **60, 20, 10, 40, 30, 50, 70** (ekrandan, 01:45:00).

**Soru:** Bir öğrenci sohbetten "20 köküne girdikten sonra 10, 40 gidiyoruz" diye sordu; yani 20'den sonra neden 70'e değil de 10 ve 40'a gidildiğini merak etti. **Cevap:** 20, 70, 10, 40 sırası olamaz. Öz yinelemede o anda 20 kökünün içindesiniz: 20'yi işledikten sonra önce onun sol alt ağacını (10), sonra sağ alt ağacını (40, 30, 50) bitirmeniz gerekir; ancak o zaman çağıran düğüm olan 60'a dönülüp 70'e geçilir. Çağrılar bir çağrı yığınında (call stack) tutulduğu düşünülürse bu sıranın neden zorunlu olduğu görülür.

Kodu üç satırdır (ekrandan, 01:50:00):

```c
void preTraverse(tree t){
 if (t==NULL) return;

 visit(t);
 preTraverse(t->left);
 preTraverse(t->right);
}
```

Öz yineleme NULL'a, yani yaprağın altına kadar gidip orada `return` ile kesilir. Önce `visit` yapılır, sonra sol düğüm, sonra sağ düğüm preorder gezilir.

### 8.4 Inorder (kök ortada) gezinti

Fikir: önce sol alt ağacı kök ortada gez, sonra ziyaret et (örneğimizde `printf`), sonra sağ alt ağacı öz yinelemeli gez. Üç satırlık kodda `visit` ortaya alınır.

Aynı ağaçta:

- 60'a gelinir ama ziyaret edilmez; soluna, 20'ye gidilir. 20 de ziyaret edilmez; soluna, 10'a gidilir. 10'un solu NULL olduğu için `return` edilir.
- Şu an etkin kök 10'dur; 10 ziyaret edilir (ilk değer). 10'un sağı NULL; 10 için üç adım bitti, çağırana dönülür.
- 20 için birinci adım bitti; 20 ziyaret edilir (ikinci değer). Sonra 20'nin sağ alt ağacına, 40'a gidilir.
- 40 işlenmez; önce sol alt ağacı 30 işlenir, sonra 40, sonra sağ alt ağacı 50.
- Geri gelinir; 60 için sol alt ağaç bitti. 60 ziyaret edilir. Sonra sağ alt ağaç: 70'in solu NULL, 70 ziyaret edilir, sağı NULL.

Sıra: **10, 20, 30, 40, 50, 60, 70** (python ile doğrulandı). Hoca slayttaki numaraların (1, 2, 3, 4) güncellenmediğini, onları görmezden gelmek gerektiğini söyledi.

Inorder kodu: `t == NULL` ise `return`; önce `inTraverse(t->left)`, sonra `visit(t)`, sonra `inTraverse(t->right)`.

### 8.5 Postorder (kök sonda) gezinti

Slayttaki temel fikir (ekrandan, 01:55:00):

1. Öz yinelemeli olarak sol alt ağacı kök sonda dolaş.
2. Öz yinelemeli olarak sağ alt ağacı kök sonda dolaş.
3. Kökü ziyaret et.

Aynı ağaçta:

- 60'tan sola 20'ye, oradan sola 10'a gidilir. 10'un solu ve sağı yoktur; 10 ziyaret edilir.
- 20 için birinci adım bitti; sağ alt ağaç olan 40'a gidilir. 40'tan sola 30'a gidilir; 30'un çocuğu yoktur, 30 işlenir. Sonra 40'ın sağına, 50'ye gidilir ve 50 işlenir. 40 için birinci ve ikinci adımlar bittiği için 40 işlenir.
- 20'nin solu ve sağı bitti; 20 işlenir. Şu ana kadar sıra 10, 30, 50, 40, 20'dir.
- 60 için birinci adım bitti; 60 işlenmez, önce sağı gezilir. 70'in solu ve sağı NULL; 70 işlenir.
- En sonda 60 ziyaret edilir.

Sıra: **10, 30, 50, 40, 20, 70, 60** (ekrandan, 01:55:00).

Kod: `t == NULL` ise `return`; `postTraverse(t->left)`, `postTraverse(t->right)` ve en sonda `visit(t)`.

## 9. Alternatif Gezintiler: Özyinelemesiz Inorder ve Seviye Sıralı Gezinti

### 9.1 Özyinelemesiz inorder

Ağaç çok büyükse öz yinelemede çağrı yığını yüzünden yığın taşması (stack overflow) olabilir. Öz yineleme olmadan da gezinti yapılabilir, ama bu kez açıkça bir yığın (stack) kullanmak gerekir. Hoca inorder için sözde kod verdi; diğerlerinin öğrencilere kaldığını söyledi (ekrandan, 02:00:00):

```text
Özyinelemesiz Inorder: Stack ile yapabiliriz.
1. current = root
2. while (current != NULL)
   2.1 push(current)
   2.2 current = current->left
3. while (current == NULL && !isEmpty())
   3.1 x = pop()
   3.2 print(x)
   3.3 current = x->right
4. if (current == NULL && isEmpty()) success
```

Yığın, hangi sırayla gezildiğini tutar. Kökten başlanır. NULL görülene kadar `current` yığına itilir ve sola gidilir; inorder LVR olduğu için önce gidilebildiği kadar sola gidilir, ama geçilen düğümler yığında saklanır. `current` NULL olunca ve yığın boş değilken yığından eleman çekilir, yazdırılır (`visit`) ve onun sağına geçilir. Böylece LVR sağlanmış olur. Sağ taraf için de yine 2. adıma dönülüp soldaki düğümler yığına itilir. Sonunda `current` NULL ve yığın boşsa bütün düğümler gezilmiştir.

Hoca slaytta 3. adımdan sonra "2. adıma dön" (go to 2) ifadesinin eksik olduğunu belirtti; bu dönüş bir dış döngüyle yazılmalıdır. Burada derleyicinin kendi içinde hallettiği öz yineleme elle gerçeklenmiş olur.

### 9.2 Genişlik öncelikli (seviye sıralı) gezinti

Slaytta bu gezinti "her seviyede inorder gezinti yapılır" diye tanımlanır. Ağaç seviye sırasıyla, soldan sağa dolaşılır. Bunun için ilk giren ilk çıkar (FIFO) bir yapıya, yani bir **kuyruğa** ihtiyaç vardır. Demek ki genişlik öncelikli gezintide kuyruk, derinlik öncelikli gezintide yığın kullanılır.

Algoritma: kökü dolaş ve evlatlarını soldan sağa kuyruğa ekle. Kuyruk boşalıncaya kadar kuyruktan bir düğüm al, dolaş ve evlatlarını kuyruğa ekle.

Derste kullanılan ağaçta F kökünün çocukları C ve J; C'nin çocukları A ve D; J'nin çocukları H ve K; H'nin çocuğu I'dır. Adım adım:

| Adım | İşlenen | Kuyruğa eklenen | Kuyruk (baştan sona) |
|---|---|---|---|
| 1 | F | C, J | C, J |
| 2 | C | A, D | J, A, D |
| 3 | J | H, K | A, D, H, K |
| 4 | A | (yok) | D, H, K |
| 5 | D | (yok) | H, K |
| 6 | H | I | K, I |
| 7 | K | (yok) | I |
| 8 | I | (yok) | boş |

Sıra: **F, C, J, A, D, H, K, I** (python ile doğrulandı). Kuyruk, bir seviyedeki düğümlerin çocuklarının sırayla kuyruğa girmesini ve bir sonraki seviyenin hep önde olmasını garanti eder. A, D, H, K aslında bir alt seviyedeki bütün kardeşlerdir. Hoca bir önceki hafta işlenen kuyruk ve yığınla bu gezintilerin kolayca yapılabildiğini vurguladı.

## 10. İlave İşlemler: Ağaç Kopyalama ve Ağaç Eşitliği

### 10.1 Ağaç kopyalama

Bir ağacı başka bir ağaca kopyalamak (klonlamak) için `copyTree` fonksiyonu yazılır (ekrandan, 02:05:00):

```c
tree copyTree(tree orig){
   tree tmp;
   if (orig){
      tmp = (tree)malloc(sizeof(tree));
      // memcheck
      tmp->left = copyTree(orig->left);
      tmp->right = copyTree(orig->right);
      tmp->data = orig->data;
      return tmp;
   }
   return NULL;
}
```

Orijinal ağaç NULL ise hiçbir şey yapılmadan NULL döndürülür. Doluysa `malloc` ile bir düğüm (`tmp`) yaratılır; bellek kontrolü yine okuyucuya bırakılmıştır. Sonra `tmp->left` sol alt ağacın kopyasına, `tmp->right` sağ alt ağacın kopyasına eşitlenir; en sonda orijinal veri `tmp`'ye yazılır. Yani sıra left, right, visit'tir: postorder.

Hoca, LRV sırasının başta garip görünebileceğini ama bu örneğin onun gerekliliğini gösterdiğini söyledi. Veri kopyalanmadan önce sol ve sağ alt ağaçların gezilip düğümlerin yaratılmış olması gerekir; olmayan bir şeye veri kopyalanamaz. Önce keşif (exploration), sonra üzerinde işlem (operation) yapılacaksa postorder gezinti daha doğrudur.

> **Ders sonrası not:** Bölüm 7.2'deki gibi `malloc(sizeof(tree))` bir düğüm için yetersizdir; `malloc(sizeof(node))` yazılmalıdır.

### 10.2 İki ağacın eşitliği

`first` ve `second` diye verilen iki ağacın birebir aynı yapıya (aynı değerler ve aynı çocuk yapısı) sahip olup olmadığı kontrol edilir (ekrandan, 02:20:00):

```c
int isEqualTree(tree first, tree second){
   return( (!first && !second) ||
           (
             (first) &&
             (second) &&
             (first->data == second->data) &&
             isEqualTree(first->left, second->left) &&
             isEqualTree(first->right, second->right)
           )
   );
}
```

İki ağaç da boşsa eşittir. Aksi halde ikisi de dolu olmalı, kök verileri eşit olmalı, sol alt ağaçlar ve sağ alt ağaçlar da öz yinelemeli olarak eşit olmalıdır. Öz yineleme NULL'a kadar gider; bunların hepsi doğruysa ağaçlar birebir eşittir. Burada önce kontrol (ziyaret) yapılıp sonra sol ve sağa gidildiği için gezinti visit, left, right, yani **preorder**'dır.

Gezinti seçimi hep şu soruya dayanır: önce işleyip sonra kalanına mı gitmeliyim (preorder), önce solu bitirip işleyip sağı mı bitirmeliyim (inorder), yoksa bütün alt düğümleri bilmem gerektiği için önce sol ve sağı yapıp sonra mı işlemeliyim (postorder)? Uygulamaya göre hangi gezintinin doğru olduğuna buna göre karar verilir.

## 11. Çok Çocuklu Ağaçların İkili Ağaç Olarak Gösterimi

Çok evlatlı (çok çocuklu) ağaçların hepsi ikili ağaç olarak ifade edilebilir. Hoca Wikipedia'dan aldığı bir örnek gösterdi: kök düğüm A'dan altı çocuk çıkar; bazı çocukların üç, bazılarının iki çocuğu vardır, bazıları yapraktır. <!-- BELİRSİZ: Bu çok çocuklu ağacın tam şekli (A-Q harfleri) altyazıdan net çıkmıyor; ilgili anın karesi yok. -->

Gösterim şöyledir: A kök olduğu için kardeşi yoktur. A'nın ilk çocuğuna (B) gidilir. B'den kardeş işaretçisiyle "sonraki, sonraki" diye ilerlenirse o seviyedeki C, D, E, F, G gezilir. B'nin ilk çocuğuna (H) gidilip H'nin kardeşleri gezilirse I ve J'ye ulaşılır. Böylece her düğümde yalnız **ilk çocuk (child)** işaretçisi ve **sonraki kardeş (sibling)** işaretçisi tutmak yeterli olur: ikili ağaçtaki left/right yerine child/sibling.

Hocanın elle çizdiği örnekte çocuk işaretçisi aşağı, kardeş işaretçisi sağa çizildi. V0 kökte tutulur; kökün ilk çocuğu V1'dir. V1'den kardeş kardeş ilerlenerek V2, V3, V4'e ve sonra NULL'a varılır. V1'in ilk çocuğu V5, V5'in kardeşi V6'dır. V3'ün ilk çocuğu V7'dir; V7'nin kardeşleri V8 ve V9'dur; V7'nin çocuğu V10'dur. <!-- BELİRSİZ: Altyazıda V7'nin çocuğu V10 diye geçiyor, ama önce "V7'nin çocuğu V10" sonra "V8'in ve V9'un çocuğu yok" deniyor; elle çizimin tam şekli karesiz doğrulanamadı. --> Bu dört çocuklu ağaç da yalnız iki işaretçiyle ifade edilir ve bütün düğümlerine erişilebilir.

Hoca, Bölüm 5.1'deki `struct` tanımında yorum satırına aldığı satırın da bu child/sibling tanımı olduğunu hatırlattı: mantık birebir aynıdır. Her ağaç ikili ağaç moduna çevrilip kullanılabilir.

## 12. İkili Arama Ağacı

### 12.1 Tanım

**İkili arama ağacı (Binary Search Tree, BST)** hem çok kullanılan bir algoritma hem de bir veri yapısıdır. Slayttaki tanım (ekrandan, 02:25:00): ikili arama ağacı, her bir A düğümünün aşağıdaki özellikleri taşıdığı ağaçtır:

- A'nın değeri sol alt ağacındaki ($T_L$) düğümlerin değerlerinden büyüktür.
- A'nın değeri sağ alt ağacındaki ($T_R$) düğümlerin değerlerinden küçüktür.
- $T_L$ ve $T_R$ de birer ikili arama ağacıdır.

Tanım öz yinelemelidir: her düğüm solundakilerin hepsinden büyük, sağındakilerin hepsinden küçük değere sahiptir. Bölüm 7.3'teki "küçükler sola, büyükler sağa" ekleme fonksiyonu aslında tam bir BST ekleme fonksiyonudur.

Slayttaki ilk örnek alfabetik sıradadır: kökte K harfiyle başlayan bir isim vardır; sol alt ağacında B harfli bir isim (B, K'den önce gelir), onun solunda A harfli bir isim; sağ alt ağacında S harfli bir isim, onun solunda M, sağında T harfli isimler vardır. Her düğüm solundakinden büyük (alfabede sonra), sağındakinden küçüktür (önce).

İkinci örnekte 21 kökünün solunda 3 (çocukları 2 ve 8; 8'in çocukları 5 ve 13), sağında 34 (sağ çocuğu 55) vardır. 21 sağındakilerden küçük, sol alt ağacındakilerin hepsinden büyüktür; 3 de sol alt ağacından büyük, sağ alt ağacından küçüktür. Bütün düğümler için bu sağlandığından ağaç bir BST'dir.

Eşit değer gelirse, ekleme fonksiyonunda olduğu gibi yeni düğüm eklenmez ve var olan düğüm döndürülür; eşit değerler aynı düğümde tutulur. Kaç tane olduğu gerekiyorsa düğüme bir sayaç (count) alanı eklenebilir; bu, gerçeklemeye bağlıdır.

### 12.2 Bir ağaç BST midir?

Hoca iki ağaç üzerinden bunu sorguladı. Birinci ağaçta 20 kökü solundakilerden büyük, sağındakilerden küçüktür. Ama 25 düğümü sağındakilerden küçük değildir; 15 düğümü de ilgili koşulu sağlamaz. Bu yüzden 10 ve 22 değerli düğümler bu ağacın BST olmasını bozar.

İkinci ağaçta her düğüm koşulu sağlar: 40'tan küçük, 5 ve 2'den büyük olan bir düğüm; 5, 2'den büyük; 60'ın solu yoktur ve 70'ten küçüktür; 70, 80'den küçük ve 65'ten büyüktür. Bu yüzden bu ağaç bir BST'dir. Ağacın sol tarafı hiç yoktur ve yükseklik farkı 2'dir; yani BST'nin dengeli olması gerekmez.

<!-- BELİRSİZ: Bu iki ağacın tam şekli altyazıdan çıkmıyor (yalnız düğüm değerlerinin bir kısmı geçiyor); ilgili anın karesi yok. -->

### 12.3 Eleman arama

Arama fonksiyonu kökü ve aranan değeri alır, bulduğu düğümün adresini döndürür (ekrandan, 02:30:00):

```c
tree find(tree root, char data){
   if (root->data > data)
      return find(root->left, data);
   else if (root->data < data)
      return find(root->right, data);
   else
      return root; //ya köke eşit ya da null
}
```

Kökteki değer aranandan büyükse aranan değer sol alt ağaçta olabilir; `find(root->left, data)` çağrılıp sonucu döndürülür. Küçükse sağ alt ağaçta aranır. İkisi de değilse `root` döndürülür: ya değer bulunmuştur (o düğümün adresi) ya da NULL'a varılmıştır (eleman yoktur).

> **Ders sonrası not:** Yazıldığı haliyle kod, `root` NULL olduğunda `root->data` erişimi yüzünden çöker. Hocanın anlattığı "bulamazsa NULL döner" davranışı için fonksiyonun başına `if (root == NULL) return NULL;` eklenmelidir.

Hoca iki arama örneği yaptı. Ağaçta 44 kök; solunda 17, 17'nin sağında 32, 32'nin solunda 28; 44'ün sağında 88, 88'in solunda 65, 65'in sağında 82, 82'nin solunda 76 vardır (yalnız arama yolundaki düğümler altyazıdan alınmıştır).

- **25'i arama:** 44 > 25, sol alt ağaca git. 17 < 25, sağ alt ağaca git (sol tarafa hiç bakılmaz). 32 > 25, sola git. 28 > 25, sola git. Burada NULL görülür ve NULL döndürülür: 25 ağaçta yoktur.
- **76'yı arama:** 44 < 76, sağa git; yeni kök 88. 88 > 76, sola git; yeni kök 65. 65 < 76, sağa git; yeni kök 82. 82 > 76, sola git. 76 ne küçük ne büyüktür; NULL olmadığı için değer bulunmuştur ve bu düğümü gösteren işaretçi çağırana döndürülür.

### 12.4 Eleman ekleme

Ekleme de aynı mantıkla yapılır: eleman küçük olduğu sürece kökten başlayarak sol alt ağaçta, büyük olduğu sürece sağ alt ağaçta uygun yer aranır. Boş bir yer bulununca orada yeni düğüm yaratılır, bağlanır ve döndürülür. Örnek, Bölüm 7.3'te kalemle yapılan örneğin birebir aynısıdır.

### 12.5 Eleman silme

Hoca silme kodunu BST'yi anlatmadan vermenin mantıklı olmadığını söyleyip konuyu yeniden ele aldı. Slaytlardaki ağaçta 94 kökünün sol çocuğu 10, sağ çocuğu 97; 10'un sol çocuğu 5, sağ çocuğu 24; 24'ün sol çocuğu 11; 11'in sağ çocuğu 17'dir (ekrandan, 02:35:00).

- **Durum 1, yaprak (çocuk yok):** 5 silinmek istenir. 5 < 94, sola; 5 < 10, sola; 5 bulunur. Çocuğu yoktur; doğrudan silinir (`free`) ve 10'un sol bağlantısı kaldırılır. Ağaç 94, 10, 97, 24, 11, 17 olarak kalır.
- **Durum 2a, tek sol çocuk:** 24 silinmek istenir. 24 < 94, sola; 24 > 10, sağa; 24 bulunur. Solu dolu, sağı boştur; tek çocuğu vardır. 11, 24'ün ebeveyni olan 10'a bağlanır ve 24 `free` edilir; 24 atlanmış (bypass) olur.
- **Durum 2b, tek sağ çocuk:** 11 silinmek istenir. 11'in tek sağ çocuğu 17 vardır; 17, 24'e bağlanır ve 11 silinir. Hoca, işaretçiyi kaybetmemek için önce çocuğu ataya bağlamak (gerekirse geçici bir değişkende tutmak), sonra düğümü serbest bırakmak gerektiğini hatırlattı.
- **Durum 3, iki çocuk:** Sağ alt ağaçtaki en küçük değer silinen düğümün yerine taşınır ve o düğüm silinir; ya da sol alt ağaçtaki en büyük değer taşınır. İkisi de olur; uygulamalarda ilk tercih genellikle sağın en küçüğüdür. Bu örnekte sol alt ağaçtaki 5'i taşımak daha kolay görünse de hoca sağın en küçüğünü kullandı. 10 silinmek istenir: 10 < 94, sola; 10 bulunur, iki çocuğu vardır. Sağ alt ağacın en küçüğü `findMin` ile bulunur: 11. 11'in değeri 10'un yerine kopyalanır. Sonra sağ alt ağaçtaki 11 silinir; 11'in tek çocuğu (17) olduğu için 17 yukarı, 24'e bağlanır. En küçük düğümün de iki çocuğu olsaydı silme öz yinelemeli olarak yeniden çağrılırdı.

Bu dört silmenin sonuçları python ile doğrulandı: 24 silinince preorder 94, 10, 5, 11, 17, 97; 11 silinince 94, 10, 5, 24, 17, 97; 10 silinince 94, 11, 5, 24, 17, 97.

### 12.6 findMin ve findMax

Silme için bu iki fonksiyona ihtiyaç vardır (ekrandan, 02:40:00):

```c
tree findMin(tree T){
   if(T && T->left)
      return findMin(T->left);
   else
      return T;
}
tree findMax(tree T){
   if(T && T->right)
      return findMax(T->right);
   else
      return T;
}
```

BST'de küçük değerler sol alt ağaçta durur. Bu yüzden ağaç NULL değilken ve soluna gidilebildiği sürece sola gidilir; en küçük eleman gidilebilen en soldaki elemandır. Aynı şekilde en büyük eleman gidilebilen en sağdaki elemandır. Organizasyon bunu gerektirir.

### 12.7 Silme kodunun daha kompakt hali

Hoca silme kodunun daha kısa bir sürümünü de gösterdi. Öz yineleme NULL görülene kadar gider ve orada NULL döndürür. Silinecek değer düğümdeki değerden küçükse sola, büyükse sağa gidilerek silme çağrılır (örneğin 94'ten başlayarak 11 aranırken sola, sağa, sola gidilir). İkisi de yanlışsa düğüm bulunmuştur:

- İki çocuğu da varsa sağ alt ağaçta `findMin` yapılır, bulunan değer bu düğüme veri olarak yazılır ve sağ alt ağaçtan o değer öz yinelemeli olarak silinir. Silinen düğümün 0, 1 ya da 2 çocuğu olması fark etmez; öz yineleme her durumda düzgün kaldırılmasını garanti eder. Örneğin 10 silinirken `findMin` 11'i bulur, 11 kopyalanır, sonra 24 kökü olan sağ alt ağaçtan 11 bulunup silinir.
- En çok bir çocuğu varsa tek bir `if` yeter: sol taraf boşsa sağ çocuk, değilse sol çocuk yukarı bağlanır. Sağ taraf da boşsa yukarıya NULL atanmış olur; bu da doğrudur.

Hoca bu kodun ilk saatteki uzun, durum durum yazılmış koda göre daha temiz ve daha optimize olduğunu söyledi. <!-- BELİRSİZ: Kompakt silme kodunun slayttaki tam metni altyazıdan ve mevcut karelerden okunamadı. -->

## 13. İkili Arama Ağacında Yükseklik ve Karmaşıklık

Slayttaki bilgiler (ekrandan, 02:45:00):

- $N$ elemanlı bir ağaç $N$ yüksekliğe erişebilir.
- Ekleme ve silmeler rastgele olursa ağaç ortalamada $O(\log_2 N)$ yüksekliğe sahip olur.
- Bunlara dengeli arama ağacı da denir.
- Arama, ekleme, silme: $O(h)$ (yükseklik). En kötü durum $O(n)$. Nasıl önlenir? Dengeleme politikaları: AVL, splay, B-tree (2-3, 2-3-4), red-black tree.

Hiçbir iyileştirme yapılmazsa en kötü durumda ağaç dejenere olur, yükseklik $n$'e çıkar ve arama $O(n)$ sürer. Hoca burada öğrencilerin şu itirazını kendisi seslendirdi: "O zaman ağaç kullanmanın ne anlamı var? Sıralı aramada da bir `for` döngüsüyle 0'dan $n-1$'e kadar bakınca $O(n)$ değil miydi?" Cevabı: bu doğrudur, ama ortalama duruma bakıldığında eklemeler ve silmeler rastgele sırayla geliyorsa ikili arama ağacı yaklaşık $\log n$ yüksekliğe sahip olur. Veri düzgün organize edilerek eklenirse $\log n$ yükseklikte düzgün bir ağaç kurulabilir.

Yüksekliğin $\log n$ olması şu demektir: her adımda "küçükse sola, büyükse sağa" diye gidildiği için yapılabilecek en çok karşılaştırma sayısı $\log n$'dir. Böylece arama karmaşıklığı $O(n)$'den $O(\log n)$'e düşer. Arama ağaçlarının sıkça kullanılmasının nedeni budur.

Dengeleme yöntemleri:

- **AVL:** Sol ve sağ alt ağaçlar arasındaki yükseklik farkı 2'yi bulduğunda alt ağacın o kısmı döndürülerek (rotate) dengelenir; kökte bulunması daha iyi olacak ara değer aşağıdan alınıp yukarı getirilir. İki rotasyon olasılığı vardır. Hoca AVL ağacının yüksekliğinin en kötü durumda yaklaşık $1.44 \log n$ ile sınırlı kaldığını, yani 1.44 katsayısıyla da olsa $\log n$ mertebesinin garanti edildiğini söyledi.
- **Splay ağaçları:** Hocaya göre silmeyi de $\log n$ mertebesine getirir.
- **B-tree ve özel halleri 2-3, 2-3-4 ağaçları:** Daha çok yollu bir hiyerarşi kurar.
- **Red-black ağaçları:** Düğümler durumlarına göre kırmızı ya da siyaha boyanarak karar verilen, gerçeklemesi daha karmaşık bir ağaç çeşididir.

> **Ders sonrası not:** Hoca AVL'nin zayıf yanının silme olduğunu ve silmenin en kötü durumda $O(n)$ sürdüğünü söyledi. Doğrusu AVL'de silme de $O(\log n)$'dir; yalnız silmeden sonra köke kadar $O(\log n)$ sayıda rotasyon gerekebilir.

> **Ek bilgi (derste anlatılmadı):** AVL ağacında yüksekliğin üst sınırı yaklaşık $1.44 \log_2(n+2)$'dir. Splay ağaçlarında işlemler tek tek $O(n)$ sürebilir, ama bir dizi işlem üzerinden ortalama (amortize) maliyet $O(\log n)$'dir.

Hoca dersi şöyle bağladı: $n$'den $\log n$'e düşmek isteniyorsa veriler hiyerarşik olarak, ikili ya da B-tree'lerde olduğu gibi daha çok yollu bir düzenle yönetilmelidir. Bu hiyerarşi temelde iki işaretçiyle gerçeklenebilen düğümlerden oluşan bir veri yapısıdır; buna ağaç denir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): Kökü A olan ağaçta A'nın çocukları B ve C; B'nin çocukları D ve E; C'nin çocukları F, G ve H; H'nin çocuğu I'dır. Kök, B'nin çocukları, B'nin kardeşi, yapraklar, iç düğümler, E'nin seviyesi, ağacın yüksekliği, B'nin ve ağacın derecesi, I'nın ataları ve C'nin torunları nelerdir?

> **Çözüm:** Kök A; B, D ve E'nin ebeveynidir; C, B'nin kardeşidir; yapraklar D, E, F, G, I; iç düğümler A, B, C, H; E'nin seviyesi 3; ağacın yüksekliği (kenar sayısıyla) 3; B'nin derecesi 2; ağacın derecesi 3; I'nın ataları A, C, H; C'nin torunları F, G, H, I.

**Soru 2** (ekrandan, 01:45:00 ve 01:55:00): 60 kökünün sol çocuğu 20, sağ çocuğu 70; 20'nin çocukları 10 ve 40; 40'ın çocukları 30 ve 50 olan ağacın preorder, inorder ve postorder gezinti sıraları nedir?

> **Çözüm:** Preorder 60, 20, 10, 40, 30, 50, 70; inorder 10, 20, 30, 40, 50, 60, 70; postorder 10, 30, 50, 40, 20, 70, 60.

**Soru 3** (derste sözlü, 01:46:14): Preorder gezintide 20'den sonra neden 70'e değil de 10'a gidilir?

> **Çözüm:** 20 işlendiğinde öz yineleme 20'nin alt ağacının içindedir; önce 20'nin sol (10) ve sağ (40, 30, 50) alt ağaçları bitirilir, ancak sonra 60'a dönülüp sağ alt ağaç (70) gezilir.

**Soru 4** (derste sözlü, 02:01:20): F kökünün çocukları C ve J; C'nin çocukları A ve D; J'nin çocukları H ve K; H'nin çocuğu I olan ağaçta seviye sıralı (genişlik öncelikli) gezinti sırası nedir?

> **Çözüm:** Kuyrukla F, C, J, A, D, H, K, I (adımlar Bölüm 9.2'deki tabloda).

**Soru 5** (ekrandan, 01:30:00): Boş bir ikili arama ağacına sırasıyla 8, 5, 7, 9, 6 eklenirse ağaç nasıl olur?

> **Çözüm:** 8 kök; 5, 8'in solu; 7, 5'in sağı; 9, 8'in sağı; 6, 7'nin solu.

**Soru 6** (ekrandan, 01:35:00): Bu ağaca 3 ve 1 de eklendikten sonra (3, 5'in solu; 1, 3'ün solu) 5 silinirse ağaç ne olur?

> **Çözüm:** 5'in iki çocuğu vardır; sağ alt ağacın en küçüğü 6, 5'in yerine kopyalanır ve eski 6 silinir. Preorder: 8, 6, 3, 1, 7, 9.

**Soru 7** (derste sözlü, 02:32:04): 44 kökünde, 17-32-28 ve 88-65-82-76 yollarını içeren BST'de 25 ve 76 aranırsa hangi düğümlerden geçilir?

> **Çözüm:** 25 için 44, 17, 32, 28 ve NULL (bulunamaz). 76 için 44, 88, 65, 82, 76 (bulunur).

**Soru 8** (ekrandan, 02:35:00): 94 kökünün sol çocuğu 10, sağ çocuğu 97; 10'un çocukları 5 ve 24; 24'ün sol çocuğu 11; 11'in sağ çocuğu 17 olan BST'den ayrı ayrı 5, 24, 11 ve 10 silinirse ne olur?

> **Çözüm:** 5 yapraktır, doğrudan silinir. 24 silinince tek çocuğu 11, 10'a bağlanır. 11 silinince tek çocuğu 17, 24'e bağlanır. 10 silinince sağ alt ağacın en küçüğü 11 kopyalanır, 11'in yerine 17 geçer; sonuç preorder 94, 11, 5, 24, 17, 97.

**Soru 9** (derste sözlü, 02:28:38): Gösterilen iki ağaçtan hangisi ikili arama ağacıdır? <!-- BELİRSİZ: Ağaçların tam şekli altyazıdan çıkmıyor. -->

> **Çözüm:** Hocaya göre 20 kökündeki ağaç BST değildir (10 ve 22 düğümleri koşulu bozar); 60-70-65-80 düğümlerini içeren ikinci ağaç BST'dir, ama dengeli değildir.

## Dersin Toparlaması

Bu derste ağaç veri yapısı tanımdan başlayarak uygulamaya kadar ele alındı. Ağacı ağaç yapan özellik kapalı çevrim olmaması, yani kök dışındaki her düğümün tek ebeveyni olmasıdır. Kök, ebeveyn, çocuk, yaprak, kardeş, ata, torun ve alt ağaç kavramları ile derece, yükseklik, derinlik ve seviye ölçüleri tanımlandı. Ağacın işaretçilerle, tablo ve boş listesiyle ve dizi indisleriyle ($2j+1$, $2j+2$) nasıl tutulabileceği gösterildi; dizi tabanlı gösterimin dengesiz ağaçlarda üstel bellek israfına yol açtığı vurgulandı. İkili ağaçların full, complete, perfect, dengeli ve dejenere özel durumları, ekleme ve silme kodları üzerinden işlendi.

Dersin ikinci yarısında preorder, inorder ve postorder gezintileri öz yinelemeli olarak, inorder gezinti yığınla, seviye sıralı gezinti kuyrukla yapıldı. Ağaç kopyalama postorder, ağaç eşitliği preorder gezintinin doğal uygulamaları olarak gösterildi; her ağacın ilk çocuk/sonraki kardeş işaretçileriyle ikili ağaç olarak tutulabileceği görüldü. Son olarak ikili arama ağacında arama, ekleme, üç durumlu silme ve `findMin`/`findMax` anlatıldı. BST işlemlerinin $O(h)$ olduğu, rastgele eklemede ortalama $O(\log n)$, en kötü durumda $O(n)$ sürdüğü ve bunu önlemek için AVL, splay, B-tree ve red-black gibi dengeleme yöntemlerinin kullanıldığı belirtildi. Bir sonraki derste heap veri yapısı ve heap sort işlenecek; derinlik öncelikli gezintide yığın, genişlik öncelikli gezintide kuyruk kullanımı ise graflarda DFS ve BFS olarak yeniden karşılaşılacak bir fikirdir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
