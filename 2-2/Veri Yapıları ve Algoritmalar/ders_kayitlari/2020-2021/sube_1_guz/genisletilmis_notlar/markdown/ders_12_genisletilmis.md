# Ders 12 Genişletilmiş Notu: Graflar, Graf Gösterimi, Önce Genişlemesine Arama (BFS) ve Önce Derinlemesine Arama (DFS)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Graf Nedir?
- 2. Graf Kullanım Alanları
- 3. Graf Terminolojisi
- 4. Graf Tipleri
- 5. Çevrimsiz Graflar ve Ağaçlar
- 6. Graf Gösterimi: Komşuluk Listesi ve Komşuluk Matrisi
- 7. Önce Genişlemesine Arama (BFS)
- 8. Renkli BFS ve BFS Karmaşıklığı
- 9. Labirent Benzetmesi: Tremaux Keşfi
- 10. Önce Derinlemesine Arama (DFS)
- 11. DFS ile Yol Bulma
- 12. Renkli DFS: Keşif ve Bitiş Zamanları
- Örnek Sorular
- Dersin Toparlaması

## 1. Graf Nedir?

Dersin konusu graflardır. "Graf" İngilizce "graph" kelimesinden gelir; öz Türkçe karşılığı **çizge**dir ve Türkçe kaynaklarda "çizge" olarak da geçer. Hoca, İngilizce kaynaklarla uyum için hep "graf" kelimesini kullanıyor.

Grafın tanımı çok geneldir: **birbirine bağlı elemanlar kümesine graf adı verilir.** Tanımdaki "küme" kelimesi önemlidir: elemanlar bir küme oluşturduğu için aynı eleman birden fazla kez bulunmaz, her eleman tekildir.

Bir grafı tanımlamak için iki şey gerekir: elemanlar ve onları birbirine bağlayan bağlar. Matematiksel notasyon (ekrandan, 00:10:00):

- $G(V, E)$
- $V$ (vertex): düğüm; $|V|$ düğüm sayısı.
- $E$ (edge): kenar; $|E|$ kenar sayısı.

Yani düğümler ve kenarlardan oluşan, birbirine bağlı bir eleman kümesine graf denir; bu yapı bir veri yapısı olarak da kullanılır.

Graf algoritmalarında karmaşıklık, şimdiye kadar kullanılan $n$ (ya da dizgilerdeki gibi $m$ ve $n$) yerine düğüm ve kenar sayılarıyla ifade edilir. Slayttaki gösterim $O(VE) \rightarrow O(|V||E|)$ biçimindedir: aslında düğüm ve kenar *sayıları* kastedilir, ama mutlak değer işaretleri genellikle atılır. Bu yüzden $O(V+E)$, $O(V \log V)$, $O(E \log V)$ gibi ifadelerle karşılaşılır.

## 2. Graf Kullanım Alanları

Hoca, grafların hayatın her yerinde olduğunu bir dizi örnekle gösterdi (ekrandan, 00:25:00).

### 2.1 Ulaşım haritaları

İstanbul raylı sistem haritasında her durak bir düğüm, duraklar arasındaki raylı bağlantılar kenardır. Birkaç dakika yürüyerek aktarma yapılan noktalar tek düğüm gibi değerlendirilir. Bu modelde "üniversite durağından başka bir semte en kısa nasıl gidilir?" sorusu, iki düğüm arasındaki en kısa yol sorusuna dönüşür.

Benzer şekilde iller ve kara yolu komşulukları da bir graf oluşturur. Slaytta ABD eyaletlerinin sınır komşulukları gösterildi: örneğin Maine yalnız New Hampshire'a bağlıdır; Alaska ise kara yoluyla başka eyalete bağlanmadığı için grafta yer almaz. "Bir ilden başka bir ile en kısa ya da en hızlı nasıl gidilir?" ve "bir yerden başka bir yere erişilebilir mi?" soruları bu modelle çözülür.

Yollara uzunluk ya da süre gibi değerler atanabilir. Hoca, iki şehir arasının 10 km olup bir saatte, başka iki şehir arasının da yine 10 km olup on dakikada gidilebileceğini örnek verdi: kilometre ve süre her zaman aynı şeyi söylemez. Kenarların "kalınlıkları" ya da **ağırlıkları** farklı olabilir.

Kara yolunda her kavşak bir düğüm, kavşaklar arası yollar kenar olarak modellenince **yön** kavramı da ortaya çıkar: A'dan B'ye gidilen yoldan B'den A'ya dönülemeyebilir (tek yönlü trafik). Bu durumda yönlü kenarlar kullanılır.

Slayttaki örnek sorular:

- İki semt arası en kısa yol nedir? (Shortest Path). Bütün kombinasyonları tek tek denemek (brute force) çok pahalıdır; tek kaynaktan en kısa yol (single source shortest path) problemi ileriki derslerde görülecek.
- İki semt arası en hızlı yol nedir? (Max Flow). Kilometre olarak en kısa yol trafikte çok yavaş olabilir; daha uzun ama daha yüksek akış kapasiteli bir yol daha hızlı olabilir. Max flow özellikle ağlarda (bant genişliği yüksekse daha uzun yol tercih edilebilir) ve akışkanlar dinamiği, makine mühendisliği gibi alanlarda kullanılır.

### 2.2 Biyoinformatik, bilimsel konular ve sosyal ağlar

- **Protein-protein etkileşim ağları:** amino asitlerin ve proteinlerin birbirleriyle etkileşimi graf olarak modellenir. Bir virüs genomunda bir proteinin (örneğin koronavirüsteki spike proteini) nerede durduğu, mutasyonunun neleri etkilediği gibi sorular bu ağlar üzerinde incelenir.
- **Bilimsel konu başlıkları:** Web of Science'taki konu başlıkları ve aralarındaki disiplinler arası ilişkiler bir graf oluşturur. Birbirine yakın başlıklar kümelenir (aynı renkte görünür); ilgisiz başlıklar (örneğin malzeme bilimi ile arkeoloji) arasında yol bulunabilir ama çok uzaktır.
- **Facebook arkadaşlık bağlantıları:** dünya haritası üzerinde her hesap konumuna göre bir nokta, her arkadaşlık bir çizgidir. Bağlantının yoğun olduğu yerler beyaz parlar, seyrek yerler mavi kalır.

### 2.3 Web, devreler, planlama ve diğerleri

- **Web içeriği / arama motorları:** her URL bir düğümdür; bir sayfadan başka bir sayfaya hyperlink varsa aralarında kenar vardır. Trilyonlarca düğüm ve kenardan oluşan dev bir graf ortaya çıkar. Bir aramada ilgili başlıkların (aralarında çok bağlantı olan düğümlerin) önce, ilgisizlerin çok sonra gelmesi bu yapı üzerindeki analizle sağlanır. Google'ın temel sıralama algoritması PageRank de graf üzerindeki gezinti algoritmalarını kullanır.
- **Devreler:** devre elemanları düğüm, bağlantılar kenardır. Kısa devre var mı, bağlantılar çaprazlamadan tek bir düzlemde gerçeklenebilir mi gibi sorular sorulur. Çaprazlama çözülemezse baskılı devrenin alt ve üst yüzü, daha fazlası gerekirse ek katmanlar kullanılır (anakartlarda 7-8 katman gibi); her katman üretimi pahalılaştırır. Çaprazlamaları en aza indirmek bir graf problemidir.
- **Zaman planlaması / tarife:** birbirine bağlı işler düğüm, aralarındaki bağımlılıklar kenardır. Kısıtlar altında bir işten başlayıp ara işleri yaparak sonuca en kısa sürede nasıl ulaşılacağı haritadaki en kısa yol problemine benzer biçimde modellenir. Endüstri mühendisleri bunu sıkça kullanır.
- **Ticaret:** alıcı-satıcı-ürün ağları.
- **Eşleştirme:** bir yanda öğrenciler, öbür yanda kulüpler ya da staj olanakları; en iyi eşleştirme graflarla bulunur.
- **Bilgisayar ağları:** ağın kendisi bir graftır. Bir yayından çıkan video paketlerinin izleyicilere hangi yollardan dağıtılacağı (yönlendirme, routing) graf modelleriyle çözülür; max flow burada da kullanılır.
- **Yazılım:** derleyicilerde modüller arası statik/dinamik fonksiyon çağrılarının ve kaynaklara erişimin modellenmesi.
- **Sosyal ağlar:** anomali tespiti (olmaması gereken bir bağlantı ya da bir kümeye ait olmayan bir düğümün oraya bağlanması), Twitter gibi yönlü takip ağlarında bir gündemi kimin başlattığının (kanaat önderi) bulunması ve otomatik paylaşım yapan bot ağlarının (gündemi yukarı taşımaya çalışan özel alt graflar) tespiti.

> **Hocanın vurgusu:** Hiçbir veri yapısının kullanım alanları üzerinde bu kadar uzun durulmadı. Graflar bilgisayar biliminde çok geniş yer kaplar; büyük olasılıkla ileride sıkça kullanılacak, belki şimdiye kadar farkında olmadan kullanıldı. Hoca, tam olarak "veri yapısı"ndan çok bir "veri gösterimi" demenin daha doğru olabileceğini, ama veri depolandığı için veri yapısı da denebileceğini belirtti.

## 3. Graf Terminolojisi

Slayttaki şekil bütün temel kavramları bir arada gösterir (ekrandan, 00:35:00). Siyah noktalar düğüm, aralarındaki çizgiler kenardır. Bu çizim tamamen keyfidir: aynı graf bambaşka bir biçimde de çizilebilir.

### 3.1 Yol (path)

Kenarlarla birbirine bağlanmış düğümler silsilesine **yol** denir. Yolun uzunluğu geçilen kenar sayısıdır. Hoca şekil üzerinde iki kırmızı nokta arasında önce dört kenar geçen bir yol çizdi (uzunluk 4), sonra aynı iki nokta arasında hiç kapalı döngü yapmadan dokuz kenar geçen başka bir yol çizdi (uzunluk 9). İki düğüm arasında pek çok farklı yol olabilir.

### 3.2 Çevrim (cycle)

İlk ve son düğümü aynı olan yollara **çevrim** denir: bir düğümden yola çıkıp yine aynı düğüme dönülür, yani kapalı bir döngü oluşur. Şekilde uzunluğu 5 olan gölgeli bir çevrim vardır; aynı grafta uzunluğu 3 ya da 4 olan çevrimler de çizilebilir.

### 3.3 Derece (degree)

Bir düğümün **derecesi**, ona bağlı kenar sayısıdır; yani o düğümden çıkan kenar sayısı olarak düşünülebilir. Şekildeki "vertex of degree 3" düğümünden üç kenar çıkar, derecesi 3'tür.

### 3.4 Bağlılık ve bağlı bileşenler

İki düğüm arasında bir yol bulunabiliyorsa bu iki düğüm **bağlıdır** (connected). Birbirine bağlı, ama diğerlerine bağlı olmayan düğüm gruplarına **bağlı bileşen** (connected component) denir. Slayttaki şekilde üç bağlı bileşen vardır: büyük bileşen, dört düğümlü küçük bir bileşen ve on düğümlü, ağaç biçimli bir bileşen. Bunlar kendi içlerinde bağlıdır ama birbirlerine bağlı değildir.

**Soru:** Yönlü grafta bir düğümden diğerine bir gidiş bir geliş kenarı varsa derece 2 mi olur; birden fazla yol varsa 3 mü olur? **Cevap:** Hoca derecenin artması gerektiğini, ama bu kavramı algoritmalarda çok kullanmadığını, burada yalnız notasyon olarak verdiğini söyledi ve konuyu araştırıp cevaplayacağını belirtti. Ayrıca derecenin bazı yaklaşımlarda işe yaradığını ekledi: problemi önce az bağlantılı (düşük dereceli) düğümler için çözmek problem uzayını küçültebilir.

> **Ek bilgi (derste anlatılmadı):** Yönlü graflarda derece genellikle ikiye ayrılır: bir düğüme gelen kenar sayısı **giriş derecesi** (in-degree), düğümden çıkan kenar sayısı **çıkış derecesi** (out-degree) olarak adlandırılır. Yönsüz grafta self-loop, düğümün derecesine genellikle 2 olarak sayılır. Paralel kenarların her biri dereceye ayrı ayrı katkı yapar.

## 4. Graf Tipleri

Graflar iki ölçüte göre ayrılır (ekrandan, 00:40:00): kenarların yönü ve kenarların ağırlığı. Böylece dört tip ortaya çıkar:

- Yönsüz graf (undirected)
- Yönlü graf (digraph)
- Kenar ağırlıklı yönsüz graf
- Kenar ağırlıklı yönlü graf

### 4.1 Yönsüz ve yönlü graflar

Yönsüz grafta örneğin 0 ile 6 düğümü bağlıysa hem 0'dan 6'ya hem 6'dan 0'a gidilebilir. Bir değer varsa tektir: 0'dan 6'ya 8 birim (8 lira yol parası ya da 8 km) ise 6'dan 0'a da 8 birimdir.

Yönlü grafta işler değişir: 0'dan 6'ya 8 km'de gidilirken, örneğin arada bir tepe olduğu için 6'dan 0'a 10 km'de dönülebilir; hatta hiç dönülemeyebilir. Bu durumda kenarlar oklu çizilir. İki yönde de ok varsa çift taraflı bağlantı vardır. Kenarları bu şekilde yönlü olan graflara **yönlü graf** ya da **digraf** denir.

### 4.2 Ağırlıklı graflar

Kenarların ağırlığı olabilir ya da olmayabilir. Yukarıdaki 8 km / 10 km örneği farklı kenar ağırlıklarına sahip bir yönlü graftır.

### 4.3 Aynı graf, farklı çizimler

Slaytta aynı graf iki farklı biçimde çizilmiştir. Örneğin 7-8 bileşeni bir çizimde sağ üstte yatay, diğerinde solda dikey durur; ama her ikisinde de 7 ile 8 birbirine bağlıdır ve başka hiçbir şeye bağlı değildir. 9, 10, 11, 12 bileşeninde 9 düğümü 10, 11 ve 12'ye; 10 yalnız 9'a; 11 ve 12 hem 9'a hem birbirine bağlıdır. Bu bileşen bir çizimde ayrı, diğerinde başka bir bileşenin ortasına sığdırılmış ama hiçbir kenara değmeden çizilmiştir. 0-6 düğümlü bileşen de iki çizimde düzlemde farklı yerleştirilmiştir.

Bunun hiçbir önemi yoktur. Bir çizimde 0 düğümünün en üstte durması onu önemli yapmaz; graf döndürülürse 4 en üste çıkabilir. Anlatımı kolaylaştırmak için slaytlarda genellikle soldan sağa gidilir, ama gerçek hayatta graflar çok farklı biçimlerde gösterilebilir.

> **Hocanın vurgusu:** Grafa bakarken soldaki ya da üstteki düğümün en önemli, sağdaki ya da alttakinin de hedef olduğunu düşünmeyin. Aynı graf çok farklı düzlemsel şekillerle ifade edilebilir.

### 4.4 Self-loop ve paralel kenarlar

- **Self-loop:** düğümden yine kendisine giden kenar. Web sayfalarında sık görülür.
- **Paralel kenarlar:** örneğin 0 sayfasından 1 sayfasına üç ayrı hyperlink varsa ve bunlar ayrı ayrı gösterilirse, bu kenarlara paralel kenar denir.

## 5. Çevrimsiz Graflar ve Ağaçlar

Önemli bir graf tipi **çevrimsiz (acyclic) graflardır**: herhangi bir kapalı döngü içermeyen graflar (ekrandan, 00:45:00). Döngü içermemeleri, bazı modellerde problemleri çözerken ihtiyaç duyulan bir özelliktir.

Slayttaki yönlü örnekte (A→B, B→C, B→E, B→D, C→E, D→E, G→D, E→F) bir düğümden çıkıp herhangi bir çevrim üzerinden aynı düğüme geri dönülemez. Örneğin B, C, E, B şeklinde bir döngü olsaydı graf çevrimli (cyclic) olurdu.

### 5.1 Ağaç olma şartları

Slayttaki beş şart doğruysa çevrimsiz graf bir **ağaçtır**:

1. $V-1$ kenar vardır ve döngü yoktur.
2. $V-1$ kenar vardır ve bileşenler bağlıdır: hiçbir düğüm ayrı kalmaz; bir düğümden çıkıp geri kalan $V-1$ düğümün her birine bir yolla gidilebilir.
3. Herhangi bir kenarı kaldırmak ağacı keser: iki ayrı bağlı bileşen (iki ağaç) oluşur.
4. Çevrimsizdir; bir kenar eklemek grafı çevrimli yapar, yani ağaç yapısını bozar.
5. $G$'nin her çiftini tek bir basit yol bağlar: iki düğüm birden fazla yolla (ya da paralel kenarlarla) bağlı olmamalıdır.

> **Ders sonrası not:** Slaytta ve anlatımda beşinci şart "G'nin her kenar çiftini basit bir yol bağlar" diye geçiyor. Doğrusu "her **düğüm** çiftini tam olarak bir basit yol bağlar" olmalıdır.

Slayttaki ağaç örneği: 19 düğüm, 18 kenar; döngü yok; tek bir bağlı bileşenden oluşuyor (ayrı adacık yok); her iki düğüm arasında yalnız bir bağlantı var. Bu özelliklerin hepsi bir arada sağlandığı için yapı bir ağaçtır.

## 6. Graf Gösterimi: Komşuluk Listesi ve Komşuluk Matrisi

Algoritma geliştirirken grafı bir veri yapısı olarak ifade etmek gerekir; buna **graf gösterimi** (graph representation) denir. İki yöntem vardır (ekrandan, 00:50:00):

- **Komşuluk listesi** (adjacency list): "başından beri başınıza bela ettiğim" bağlı listelerle kurulur. Seyrek (sparse) graflar için uygundur.
- **Komşuluk matrisi** (adjacency matrix): en klasik yaklaşım. $V^2$ yer kaplar; $A_{ij} = 1$ eğer $(i,j) \in E$, değilse $0$; yönsüz grafta $A^T = A$; her hücre 1 bit ile tutulabilir.

### 6.1 Yönsüz örnek: komşuluk listesi

Örnek grafın 5 düğümü ve 7 kenarı vardır: 1-2, 1-5, 2-5, 2-3, 2-4, 3-4, 4-5. **Soru (hocadan):** Bu graf çevrimli mi? **Cevap:** Evet, çevrimli; bu yüzden ağaç olamaz.

Komşuluk listesi için önce düğüm sayısı kadar gözü olan bir dizi kurulur. Her göz, bir bağlı listenin başıdır (head). Bu bağlı liste, o düğümden erişilebilen komşu düğümleri tutar. Yani bir düğümden çıkan bütün kenarlar bir liste olarak tutulur.

- 1 → 2 → 5. Bunu "1'den 2'ye, 2'den 5'e" diye okumamak gerekir; anlamı "1'den yola çıkarak 2'ye ya da 5'e erişilebilir"dir.
- 2 → 1 → 5 → 3 → 4. Graf yönsüz olduğu için her kenar iki tarafın listesine de yazılır.
- 3 → 2 → 4.
- 4 → 2 → 5 → 3.
- 5 → 4 → 1 → 2.

Listedeki sıra önemli değildir; 5'in listesi 1, 4, 2 de olabilir, yazma sırasına göre değişir. Önemli olan bütün komşuların listede bulunmasıdır (ekrandan, 00:50:00).

Graf seyrekse, yani düğüm çok, kenar azsa (protein ağları ya da web'deki konu ayrımları gibi), bu gösterim her zaman daha verimlidir ve yer avantajı sağlar.

### 6.2 Yönsüz örnek: komşuluk matrisi

Aynı graf için $5 \times 5$ bir matris kurulur. Köşegen sıfırdır, çünkü self-loop yoktur. 1. satırda 1-2 ve 1-5 komşu olduğu için o hücreler 1, 1-3 ve 1-4 komşu olmadığı için 0'dır. Graf yönsüz olduğundan bir hücre yazıldığı anda simetriği (transpozdaki karşılığı) da yazılabilir: 1'den 2'ye gidilebiliyorsa 2'den 1'e de gidilebilir. Bu yüzden matrisin yarısını gezmek, yani yaklaşık $n^2/2$ hücre doldurmak yeterlidir.

Sonuç matris (ekrandan, 00:50:00; python ile kontrol edildi):

| | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| 1 | 0 | 1 | 0 | 0 | 1 |
| 2 | 1 | 0 | 1 | 1 | 1 |
| 3 | 0 | 1 | 0 | 1 | 0 |
| 4 | 0 | 1 | 1 | 0 | 1 |
| 5 | 1 | 1 | 0 | 1 | 0 |

Matrisin düğüm sayısı kadar satırı ve sütunu vardır, yani $V^2$ yer kaplar. Düğüm sayısı çok büyükse matris de çok büyür ve karesel mertebede yer gerekir. Ağırlık yoksa hücreler 1 ve 0'dan oluşur; bu durumda tamsayı yerine bit düzeyinde işlemlerle her hücre bir bit olarak tutulabilir. Kenar ağırlıkları varsa (8 km, 10 km gibi) hücrelere bu sayılar yazılır ve bit ile tutulamaz.

Kenar sayısı az (seyrek) ise liste gösterimi daha mantıklıdır. Erişim hızı önemliyse, yani bir düğümün doğrudan komşularını hızlıca görmek isteniyorsa ve düğüm az, kenar çoksa matris gösterimi daha doğrudur. İkisi de her problemde kullanılabilir; ama bazı problemlerde biri daha mantıklı ve daha hızlı çözüm getirir.

### 6.3 Yönlü örnek

Yönlü grafta (ekrandan, 01:00:00) kenarlar 1→2, 1→4, 2→5, 3→5, 3→6, 4→2, 5→4 ve 6→6'dır (6'da self-loop vardır).

**Soru:** Liste yöntemiyle tutmayı tam anlamadım; orada grafı değil, bir listede yalnız bir düğümü mü tutuyoruz? **Cevap:** Hoca bu yönlü örnek üzerinden tekrar anlattı. 6 düğüm olduğu için 6 elemanlı bir dizi kurulur; dizinin her gözü bir düğümdür ve o düğümün bağlı listesinin başını (head) gösterir:

- head1: 1 → 2 → 4
- head2: 2 → 5
- head3: 3 → 6 → 5 (5 ile 6'nın sırası fark etmez)
- head4: 4 → 2
- head5: 5 → 4
- head6: 6 → 6

**Soru:** Bunu `malloc` ile yer ayırarak yapsaydık yine bir matris olmayacak mıydı? **Cevap:** Hayır. `malloc` ile tek boyutlu bir dizi oluşturulur; her gözü ayrı bir bağlı listenin head işaretçisidir. Matris olsaydı en uzun liste kadar sütun ayırmak gerekirdi (burada $6 \times 3$ gibi) ve birçok hücre boş kalırdı. Burada ise her düğümün kendi bağlı listesi vardır, yani düğüm sayısı kadar ayrı bağlı liste oluşur. Böylece kenar (komşuluk) sayısı kadar ek liste düğümü ve $V$ kadar dizi gözü, yani toplam $V + E$ mertebesinde yer kullanılır. Matriste ise mutlaka $V^2$ yer kaplanır.

Yönlü grafta matris köşegene göre simetrik değildir: 1'den 2'ye gidilebilir ama 2'den 1'e gidilemez, yani $A_{12} = 1$ iken $A_{21} = 0$'dır. Slayttaki ifadeyle yönlü grafta $A^T \neq A$. Yönsüz graflarda ise matris doğrudan simetriktir.

Matris (ekrandan, 01:00:00):

| | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| 1 | 0 | 1 | 0 | 1 | 0 | 0 |
| 2 | 0 | 0 | 0 | 0 | 1 | 0 |
| 3 | 0 | 0 | 0 | 0 | 1 | 1 |
| 4 | 0 | 1 | 0 | 0 | 0 | 0 |
| 5 | 0 | 0 | 0 | 1 | 0 | 0 |
| 6 | 0 | 0 | 0 | 0 | 0 | 1 |

Ağırlıklı graflarda matriste değerler yer alır. Listede ise her liste düğümüne bir alan daha eklenir: örneğin 1'den 2'ye 8 km, 1'den 4'e 3 km maliyet. Liste düğümleri bir `struct` ile kurulduğu için bu, düğüme bir `value`/`weight` alanı eklemek demektir.

### 6.4 "Bağlantı var mı?" sorgusu

Slayttaki soru: iki düğüm arasında doğrudan kenar var mı? (ekrandan, 01:00:00)

- Listede yavaş: $O(\text{degree}(v))$
- Matriste hızlı: $O(1)$

Hoca önce "1'den 6'ya gidebiliyor muyum?" diye 1'in komşularını, sonra onların komşularını gezdi: 1→2→5→4→2 ve 1→4→2→5→4 yollarında çevrim kapanıyor, 6'ya hiç ulaşılamıyor. Sonra bunun aslında daha zor bir soru (erişilebilirlik) olduğunu ve BFS/DFS'ye hazırlık sayılacağını söyleyip "demin söylediğimi unutun" dedi. Buradaki soru yalnız şudur: **1 ile 6 komşu mudur, yani 1'den 6'ya bir kenar var mı?**

- Matriste yalnız $(1,6)$ hücresine bakılır; değer 0 ise kenar yoktur. Bu $O(1)$'dir.
- Listede 1'den başlanır ve ya `NULL` görülene ya da 6 bulunana kadar listede ilerlenir. 1'in derecesi 2 olduğu için iki elemana bakılır. Yani maliyet, sorgulanan düğümün derecesi kadardır.

**Soru:** Burada karmaşıklık $V$'nin derecesi mi, yoksa sorgulanan düğümün derecesi mi? **Cevap:** Sorgulanan düğümün derecesi. Slayttaki $v$ (küçük harf) genel bir düğümü gösterir; bu grafta $|V| = 6$'dır. Kaç komşu varsa o kadar karşılaştırma yapılır. Matriste ise komşu sayısının önemi yoktur, doğrudan tek hücreye bakılır.

Sonuç bir ödünleşimdir (trade-off): matrisle yerden kaybedilip aramada hız kazanılır; listeyle yerden kazanılıp aramada hız kaybedilir. Bellek mi hız mı önemliyse ona göre gösterim seçilir.

## 7. Önce Genişlemesine Arama (BFS)

Graflar üzerindeki en temel problem **arama**, yani gezintidir: bir düğümden yola çıkarak nerelere, hangi yollarla gidilebileceğini bulmak. Graf üzerinde başka algoritmalar geliştirebilmek için önce düğümleri gezebilmek gerekir. Buna **graf arama** yöntemleri denir.

Önce, özyineleme içermediği için okunması daha kolay olan BFS görüldü (ekrandan, 01:20:00).

### 7.1 Tanım ve amaç

BFS (Breadth First Search), **önce genişlemesine arama** demektir. Slayttaki maddeler:

- En basit arama yöntemlerinden biridir.
- Pek çok algoritma BFS'ye benzer mantık kullanır: Prim'in minimum yayılan ağaç (MST) algoritması ve Dijkstra'nın en kısa yol (SP) algoritması. Bunlar da ileride görülecek.
- Girdi: $G(V,E)$ (yönlü ya da yönsüz, ikisinde de çalışır) ve bir kaynak düğüm $s \in V$.
- $s$'den ulaşılabilen tüm düğümleri "keşfetmeye" çalışır.
  - "Breadth-First Tree" ($s$ kökünden erişilebilen tüm yollar) oluşturur.
  - $s$'den erişilebilen düğümlere giden en kısa yolları içerir: her düğüme kaç kenar geçerek ulaşıldığı tutulduğu için bu en az kenarlı yoldur. Ağırlıklar işin içine girince durum değişebilir.
- $k+1$ uzaklığa geçmeden önce $k$ uzaklıktaki tüm yollar bulunur.

### 7.2 Dalga benzetmesi ve kuyruk

Hoca fikri fizikteki dalga ile anlattı: suya bir taş atılır (başlangıç düğümü), dalga önce en yakındakilere, yani doğrudan bağlı komşulara çarpar, sonra onların komşularına, böyle yayılarak devam eder. BFS'de de önce $s$, sonra $s$'nin komşuları, sonra komşuların komşuları gezilir.

**Soru (hocadan):** Önce $s$'yi, sonra komşularını, sonra komşuların komşularını gezecek biçimde düğümleri sıraya koymak için hangi yöntem ya da veri yapısı kullanılır? Hoca bir yönlü ve bir yönsüz grafta istediği sırayı örnekledi: yönsüz grafta 1'den başlanırsa önce 1, sonra komşuları 2 ve 5, sonra 2'nin komşuları 4 ve 3 (1 ve 5 zaten görülmüş), sonra 5'in komşuları (hepsi görülmüş). 3'ten başlanırsa önce 3, sonra 2 ve 4, sonra 2'nin komşuları 1 ve 5.

Öğrencilerden ağaç, dizi ya da bağlı liste önerileri geldi. **Cevap:** Bir **kuyruk** (Q) gerekir. Önce kaynak, sonra komşuları, sonra komşuların komşuları kuyruğa girer ve bu sırayla işlenir. Bu, ilk giren ilk çıkar (first in, first out, FIFO) yapısıdır. Dalga benzetmesiyle: bir düğüme dalga çarpmış ama dalga henüz onu terk etmemişse düğüm hâlâ kuyruktadır; onun komşuları da bulunup kuyruğa eklenmeye devam eder.

### 7.3 BFS algoritması

Slayttaki sözde kod (ekrandan, 01:30:00):

```text
BFS(V, E, s)
for each u in V - {s}
    do d[u] <- inf
d[s] <- 0
Q <- {}
ENQUEUE(Q, s)
while Q != {}
    do u <- DEQUEUE(Q)
       for each v in Adj[u]
           do if d[v] = inf
              then d[v] <- d[u] + 1
                   ENQUEUE(Q, v)
```

Adımların anlamı:

- Kaynak dışındaki bütün düğümlerin uzaklığı ($d$, distance) sonsuz yapılır: başlangıçta oraya yol bilinmiyor.
- Kaynağın kendine uzaklığı 0'dır: sıfır adımda kendisine gidilir.
- Boş bir kuyruk yaratılır ve kaynak kuyruğa eklenir.
- Kuyruk boş olmadığı sürece her adımda kuyruktan bir eleman çekilir (dequeue). FIFO olduğu için önce $s$ çekilir.
- Çekilen düğümün her komşusu için: komşunun uzaklığı hâlâ sonsuzsa (oraya henüz yol keşfedilmemişse) uzaklığı "kendi uzaklığım + 1" yapılır ve komşu kuyruğa eklenir. Daha önce gezilmişse bir şey yapılmaz.

Böylece önce kaynak, sonra komşuları, sonra onların komşuları işlenir. Uzaklık dizisi basit bir diziyle tutulabilir.

### 7.4 Adım adım BFS örneği

Yönlü graf (ekrandan, 01:35:00): s→a, s→c, a→e, c→e, c→g, e→b, e→h, b→a, g→f, g→h, g→i, f→c, h→g, i→h. Kaynak $s$.

1. $d[s] = 0$, diğerleri $\infty$. $Q = \{s\}$.
2. $s$ çekilir. Komşuları $a$ ve $c$; ikisi de $\infty$. $d[a] = d[c] = 0 + 1 = 1$. $Q = \{a, c\}$.
3. $a$ çekilir. Yönlü grafta $a$'dan yalnız $e$'ye gidilir. $d[e] = 1 + 1 = 2$. $Q = \{c, e\}$. Yani $s$'den $a$ ve $c$'ye bir kenarla, $e$'ye iki kenarla ulaşılır.
4. $c$ çekilir. Komşuları $e$ ve $g$. $e$ zaten keşfedildi ($s, a, e$ üzerinden); $s, c, e$ yoluna gerek yok, $e$ atlanır. $d[g] = 1 + 1 = 2$. $Q = \{e, g\}$ (ekrandan, 01:35:00).
5. $e$ çekilir. Komşuları $b$ ve $h$; ikisi de $\infty$. $d[b] = d[h] = 2 + 1 = 3$. $Q = \{g, b, h\}$.
6. $g$ çekilir. Komşuları $f$, $h$, $i$. $d[f] = 2 + 1 = 3$ ($s, c, g, f$ yolu). $h$ zaten 3 ile bulunmuş, 4'e çıkarmaya gerek yok, atlanır. $d[i] = 3$. $Q = \{b, h, f, i\}$.
7. Bu noktada gezilmemiş düğüm kalmamıştır. Hoca, bunu kontrol edip gezintiyi erken kesen bir mekanizma kurulabileceğini, ama kuyruğun işini yapmaya devam etmesine izin verdiğini söyledi.
8. $b$ çekilir: tek komşusu $a$ zaten gezilmiş. $h$ çekilir: tek komşusu $g$ gezilmiş. $f$ çekilir: komşusu $c$ gezilmiş. $i$ çekilir: komşusu $h$ gezilmiş. $Q = \{\}$, dur (ekrandan, 01:40:00).

Sonuç tablosu (ekrandan, 01:40:00; python ile doğrulandı):

| | a | b | c | e | f | g | h | i | s |
|---|---|---|---|---|---|---|---|---|---|
| d | 1 | 3 | 1 | 2 | 3 | 2 | 3 | 3 | 0 |

$s$'den $a$ ve $c$'ye 1, $e$ ve $g$'ye 2, $b$, $f$, $h$ ve $i$'ye 3 kenar geçerek ulaşılır. Başka bir kaynaktan (örneğin $g$'den) başlansaydı farklı bir uzaklık dizisi elde edilirdi.

Sonunda uzaklığı sonsuz kalan düğüm varsa, kaynaktan o düğüme yol yok demektir. Ulaşılabilen düğümlerin kaç adım uzakta olduğu da bilinir. Aynı gezinti mekanizmasıyla düğümler üzerinde başka işlemler de yapılabilir; örneğin metroda kaç istasyon geçmenin neye mal olacağı gibi hesaplar. Bu, sonraki graf algoritmalarının nasıl çalıştığına bağlıdır.

## 8. Renkli BFS ve BFS Karmaşıklığı

### 8.1 Renk kodları

Aynı algoritmaya, her anda düğümlerin durumunu izlemek için renk eklenebilir; buna **renkli BFS** denir (ekrandan, 01:45:00):

- **Beyaz:** henüz hiç görülmemiş, kuyruğa girmemiş düğüm.
- **Gri:** komşuluk yoluyla görülmüş, kuyruğa girmiş ama bütün komşuları henüz gezilmemiş düğüm.
- **Siyah:** bütün komşuları gezilmiş, işi bitmiş düğüm.

Böylece herhangi bir $t$ anında grafın ne kadarının gezildiği, kaç düğümün bütün komşularıyla bittiği, kaç düğümün kuyrukta beklediği, kaç düğüme hiç gelinmediği sayılabilir. Ek olarak her düğümde bir **ebeveyn** (parent, $p$) alanı tutulur: düğüme nereden gelindiği hatırlanmak istenirse kullanılır.

Slayttaki sözde kod (ekrandan, 01:45:00):

```text
BFS(G, s)
for each vertex u in G.V - {s}
    u.color = WHITE
    u.d = inf
    u.p = NIL
s.color = GRAY
s.d = 0
s.p = NIL
Q = {}
ENQUEUE(Q, s)
while Q != {}
    u = DEQUEUE(Q)
    for each v in G.Adj[u]
        if v.color == WHITE
            v.color = GRAY
            v.d = u.d + 1
            v.p = u
            ENQUEUE(Q, v)
    u.color = BLACK
```

Kaynak, başta ele alındığı için griye boyanır; uzaklığı 0, ebeveyni NIL'dir (başlangıç noktasıdır). Bir düğümün bütün komşuları işlenip `for` döngüsü bitince düğüm siyaha boyanır.

### 8.2 Renkli BFS örneği

Yönsüz graf (ekrandan, 01:50:00): r-s, r-v, s-w, w-t, w-x, t-x, t-u, x-u, x-y, u-y. Kaynak $s$.

1. (a) $s$ gri, $d[s] = 0$; diğerleri beyaz ve $\infty$. $Q = \{s\}$.
2. (b) $s$ çekilir. Komşuları $w$ ve $r$ griye boyanır, uzaklıkları 1 olur, kuyruğa eklenir. $s$ siyah olur. $Q = \{w, r\}$. Bu anda $v, t, u, x, y$ hiç görülmemiştir; $r$ ve $w$ görülmüş ama işleri bitmemiştir; $s$'nin işi bitmiştir.
3. (c) $w$ çekilir. $s$ zaten siyah, atlanır. $t$ ve $x$ beyazdı: griye boyanır, uzaklıkları $1 + 1 = 2$ olur. $w$ siyah. $Q = \{r, t, x\}$.
4. (d) $r$ çekilir. Beyaz komşusu yalnız $v$: $d[v] = 2$. $r$ siyah. $Q = \{t, x, v\}$.
5. (e) $t$ çekilir. Gezilmemiş komşusu yalnız $u$: $d[u] = 2 + 1 = 3$. $t$ siyah. $Q = \{x, v, u\}$. Bu anda dört düğümün işi bitmiş, üç düğüm ($x$, $v$, $u$) işlemde, $y$ hiç görülmemiştir.
6. (f) $x$ çekilir. Beyaz komşusu yalnız $y$: $d[y] = 3$. $x$ siyah. $Q = \{v, u, y\}$. Artık hiç görülmemiş düğüm kalmamıştır.
7. (g)-(i) $v$, $u$, $y$ sırayla çekilir; hiçbirinin beyaz komşusu yoktur, hepsi siyaha boyanır. $Q = \emptyset$, döngü biter.

Sonuç (python ile doğrulandı): $d$: s=0; r=1, w=1; t=2, x=2, v=2; u=3, y=3. Ebeveynler: r←s, w←s, t←w, x←w, v←r, u←t, y←x.

> **Ders sonrası not:** Hoca ebeveynleri sayarken bir yerde "R'nin ebeveyni R" dedi; slayttaki sonuca göre $v$'nin ebeveyni $r$, $r$'nin ebeveyni $s$'dir.

Ebeveynler tutulduğu için her düğüme nereden gelindiği izlenebilir. Buradan rota bulma, bir düğümden diğerine kısa yoldan gitme, olası bütün yolları değerlendirme gibi işler kolayca yapılır. Renkli BFS, düz BFS'nin birebir aynısıdır; yalnız düğümün veri yapısına bir renk kodu ve bir ebeveyn alanı eklenmiştir.

### 8.3 BFS karmaşıklık analizi

Slayttaki maddeler (ekrandan, 01:55:00):

- Enqueue / Dequeue $O(1)$.
- Her düğüm en fazla 1 kez kuyruğa girer (önceden gezilmiş komşu atlandığı için); $V$ düğüm olduğundan toplam $O(V)$.
- Her düğüm en fazla 1 kez kuyruktan çıkar ve o zaman $(u,v)$ kenarları kontrol edilir; bütün komşuluk listelerinin toplamı kadar, yani $O(E)$.
- Toplam $O(V+E)$. Başlangıçtaki `for` döngüsünde bütün düğümler beyaza ve sonsuza çekildiği için ayrıca $O(V)$'lik bir başlangıç (init) maliyeti vardır; bu genellikle ayrıca yazılmaz.
- Komşuluk listesi gösteriminde boyutunda doğrusal (lineer) zamanda çalışır.

Sonuç: BFS fazla maliyet yaratmayan, gerçeklemesi çok kolay bir keşif yöntemidir.

## 9. Labirent Benzetmesi: Tremaux Keşfi

BFS'nin alternatifi, önce en yakın komşuları gezmek yerine **önce gidebildiği kadar derine inen** aramadır: bir komşu, onun komşusu, onun komşusu... gidebildiği kadar gider, gidemediği noktada geri dönüp başka komşulardan devam eder. Buna DFS (depth first search) denir.

Hoca DFS'ye geçmeden önce mitolojik bir problem anlattı (ekrandan, 02:10:00): bir labirentin içindeyiz, elimizde bir yumak ip var. Kaybolmadan labirentten nasıl çıkarız? (Hikâyede labirente kapatılmış Minotaur'u öldürüp labirentten çıkan kahraman anlatılır.) İp, bir kesişimden daha önce geçilip geçilmediğini anlamaya yarar.

Labirent bir graf olarak modellenebilir: kesişim noktaları düğüm, aralarındaki geçitler kenardır. "Başlangıçtan çıkışa yol var mı, hangi yoldan gidilir, hatta en kısa hangisidir?" sorusu bir graf gezinti problemine dönüşür.

Tremaux yöntemi (ekrandan, 02:10:00):

1. İşaretsiz bir geçide ip döşe (bir yol seç, bir kesişime gelene kadar yürü).
2. İlk kez geçtiğin tüm geçit ve kesişimleri işaretle (ipe düğüm at).
3. İşaretli bir kesişime gelirsen ip ile geri gel.
4. Geri gelirken hiçbir işaretsiz kesişim kalmayana kadar adımları geri al (gerekirse düğümleri çöz).

Hoca bunu labirent üzerinde yürüttü: bir yol seçip ilerledi, daha önce geldiği bir kesişime ulaşınca ipi geri sardı; işaretsiz bir seçeneği kalan kesişimde başka bir yola saptı; yine takılınca geri sardı; sonunda çıkışı buldu. Başka bir yol seçilseydi çıkış daha çabuk bulunabilirdi.

DFS de bu yönteme benzer: gidebildiğin kadar git, takıldığın noktada geri gel, takılmadığın noktadan başka bir yola git. Slayttaki ifadeyle "DFS de bu yönteme benzer. Hatta daha kolaydır."

## 10. Önce Derinlemesine Arama (DFS)

### 10.1 Algoritma

Slayttaki maddeler ve sözde kod (ekrandan, 02:15:00):

- Düğümleri rekürsif olarak ziyaret et.
- Bir düğümü al, işaretle.
- Tüm (işaretsiz) komşularını rekürsif olarak ziyaret et.

```text
DepthFirstSearch(G, s)
    count = 0;
    for each vertex u in G.V
        marked[u] = FALSE
    dfs(G, s)

dfs(G, v)
    marked[v] = TRUE
    count++
    for each w in G.adj[v]
        if (!marked[w])
            dfs(G, w)
```

Başta bütün düğümlerin `marked` değeri `FALSE` yapılır: hiçbiri gezilmedi. Sonra kaynaktan başlayarak ilk özyinelemeli çağrı yapılır. Her çağrıda düğüm işaretlenir (gezildi; boyandı da denebilir), sayaç bir artırılır ve daha önce gezilmemiş her komşu için `dfs` yeniden çağrılır. Böylece önce kaynağın ilk komşusu, sonra onun ilk komşusu gezilir; uç noktalara kadar gidilir, geri gelinir, başka uç noktalara gidilir.

Hoca önce küçük bir grafı tahtaya çizdi: başlangıçtan sonra sol komşuya öncelik verilirse, önce sol komşu, sonra onun sol komşusu, sonra onun sağ komşusu gezilir; bu da bitince geri dönülüp sağdaki komşu beşinci olarak gezilir ve onun komşusu zaten gezildiği için iş biter. Mantık hep "gidebildiğin kadar derine git"tir.

DFS'yi yazmak oldukça kolaydır, ama özyinelemeli yapısı yüzünden fonksiyon çağrısı yükü (function call overhead) daha yüksek olabilir.

### 10.2 Adım adım DFS örneği

Yönsüz graf ve komşuluk listeleri (ekrandan, 02:20:00):

- 0: 2, 1, 5
- 1: 0, 2
- 2: 0, 1, 3, 4
- 3: 5, 4, 2
- 4: 3, 2
- 5: 3, 0

Kaynak 0. Listeler bağlı liste olarak tutuluyor kabul edilir. (Slaytta kitaptaki çizimden dolayı gezilen düğümler beyaz, gezilmeyenler gri görünür.)

1. `dfs(0)`: `marked[0] = TRUE`. İlk komşu 2, işaretsiz → `dfs(2)`.
2. `dfs(2)`: ilk komşu 0, işaretli, geç (check 0). Sıradaki komşu 1, işaretsiz → `dfs(1)`.
3. `dfs(1)`: komşular 0 ve 2, ikisi de işaretli (check 0, check 2). 1 bitti (1 done). 2'ye geri dönülür.
4. 2'nin sıradaki komşusu 3, işaretsiz → `dfs(3)`.
5. `dfs(3)`: ilk komşu 5, işaretsiz → `dfs(5)`.
6. `dfs(5)`: komşular 3 ve 0, işaretli (check 3, check 0). 5 bitti. 3'e geri dönülür.
7. 3'ün sıradaki komşusu 4, işaretsiz → `dfs(4)`: komşular 3 ve 2 işaretli. 4 bitti.
8. 3'ün son komşusu 2 işaretli (check 2). 3 bitti.
9. 2'nin son komşusu 4 işaretli (check 4). 2 bitti.
10. 0'ın kalan komşuları 1 ve 5 işaretli (check 1, check 5). 0 bitti. Tüm gezinti bitti; bütün `marked` değerleri `TRUE`.

Ziyaret sırası: 0, 2, 1, 3, 5, 4.

**Soru:** DFS, dinamik programlama (DP) ile ilgili mi? **Cevap:** Hoca özyinelemeli yapılarda dinamik programlamayla optimizasyonun her zaman düşünülebileceğini, ama dinamik programlamanın algoritma analizi dersinde işleneceğini, bu derste haftalar yetmediği için girilmeyeceğini söyledi.

Hoca bu gezintinin önceki özyinelemeli yöntemlerden tanıdık geldiğini belirtti.

## 11. DFS ile Yol Bulma

Slayttaki soru: "DFS ile neyi çözebiliriz?" (ekrandan, 02:25:00)

- Tek kaynaktan nerelere gidebiliriz?
- Verilen 2 düğüm birbirine bağlı mıdır? Bu, "2 düğüm arasında yol var mıdır?" sorusuyla eşdeğerdir.

Bunun için `marked` dizisinin yanında bir **`edgeTo`** dizisi tutulur. `edgeTo[w]`, $w$'ye hangi düğümden gelindiğini, yani ebeveynini tutar. Her özyinelemeli çağrıdan önce ebeveyn yazılır:

```text
DepthFirstPaths(G, s)
    for each vertex u in G.V
        marked[u] = FALSE
        edgeTo[u] = 0;
    dfs(G, s)

dfs(G, v)
    marked[v] = TRUE
    for each w in G.adj[v]
        if (!marked[w])
            edgeTo[w] = v
            dfs(G, w)

pathTo(v)
    // path is a stack
    if (!marked[v]) return NULL
    for (x = v; x != s; x = edgeTo[x])
        path.push(x)
    path.push(s)
    return path
```

Önceki örnek için `edgeTo` (ekrandan, 02:25:00): 0'ın ebeveyni yok; 1←2, 2←0, 3←2, 4←3, 5←3. Bu ilişkiler bir ağaç oluşturur: kök 0, onun altında 2; 2'nin altında 1 ve 3; 3'ün altında 4 ve 5. Bu ağaçla 0'dan 2'ye, 2'den 1'e ya da 0'dan 2'ye, 2'den 3'e, 3'ten 5'e gidildiği izlenebilir. Yani kaynaktan hangi yapraklara erişildiği yalnız bir ebeveyn dizisiyle takip edilir. BFS'de de benzeri yapılmıştı.

`pathTo(5)` örneği, yığın (stack) ile:

| x | path (yığın) |
|---|---|
| 5 | 5 |
| 3 | 3 5 |
| 2 | 2 3 5 |
| 0 | 0 2 3 5 |

5'e 3'ten, 3'e 2'den, 2'ye 0'dan gelinmiştir; 0 zaten kaynaktır, durulur. Yığından çıkarınca yol 0 → 2 → 3 → 5 sırasıyla elde edilir. Böylece bir kaynaktan nerelere gidilebileceği, iki düğüm arasında bağlantı (yol) olup olmadığı DFS ile kolayca bulunur. Algoritmaya yalnız iki satır eklemek yeter.

## 12. Renkli DFS: Keşif ve Bitiş Zamanları

### 12.1 Algoritma

Renkli BFS'deki gibi (ekrandan, 02:30:00):

- **Beyaz:** hiç gezilmemiş.
- **Gri:** gezilmeye başlanmış; özyinelemeli çağrı silsilesinin ortasında.
- **Siyah:** bütün komşuluk listesi gezilmiş, çağrıdan dönülmüş.

Ek olarak bir `time` sayacı vardır. İki yerde kullanılır: $d[u]$, düğüme hangi adımda ulaşıldığını (keşif, discover); $f[u]$, düğümle ilgili gezinti işinin hangi adımda bittiğini (bitiş, finish) tutar.

```text
DFS(V, E)
for each u in V
    do color[u] <- WHITE
time <- 0
for each u in V
    do if color[u] = WHITE
        then DFS-VISIT(u)

DFS-VISIT(u)
color[u] <- GRAY      // discover u
time <- time + 1
d[u] <- time
for each v in Adj[u]  // explore (u, v)
    do if color[v] = WHITE
        then DFS-VISIT(v)
color[u] <- BLACK
time <- time + 1
f[u] <- time          // finish u
```

İki zaman arasındaki fark, düğümden ne kadar dallanma gerektiğini gösterir. Fark 1 ise düğüm ya yapraktır ya hiçbir yere gidilemiyordur ya da bütün komşuları zaten gezilmiştir; yani az karmaşık bir düğümdür. Hoca, başka graf algoritmaları geliştirirken farkı 1 olan basit düğümlerden başlayarak problemi çözmenin bir yaklaşım olabileceğini söyledi.

Ana döngüdeki "beyaz kalan her düğümden DFS-VISIT başlat" adımı önemlidir: bir kaynaktan erişilemeyen düğümler varsa (başka bir bağlı bileşen ya da yönlü grafta girişi olmayan düğüm), ilk gezinti bitince kalan düğüm olup olmadığına bakılıp yeni bir gezinti başlatılır.

### 12.2 Yönlü graf örneği

Slayttaki yönlü graf (ekrandan, 02:35:00): u→v, u→x, v→y, y→x, x→v, w→y, w→z, z→z (self-loop). Başlangıç sol üstteki $u$. $w$'ye gelen kenar olmadığı için $u$'dan $w$'ye ve $z$'ye gidilemez.

1. $u$: time = 1, $d[u] = 1$, gri.
2. $u$'nun ilk komşusu $v$: time = 2, $d[v] = 2$, gri.
3. $v$'nin tek komşusu $y$: time = 3, $d[y] = 3$, gri.
4. $y$'nin komşusu $x$: time = 4, $d[x] = 4$, gri.
5. $x$'in komşusu $v$ zaten gri (ziyaret edilmiş). $x$'in gezilmemiş komşusu kalmadı: time = 5, $f[x] = 5$, siyah.
6. $y$'ye dönülür; başka komşusu yok: $f[y] = 6$, siyah.
7. $v$'ye dönülür: $f[v] = 7$, siyah.
8. $u$'ya dönülür; ikinci komşusu $x$ zaten siyah: $f[u] = 8$, siyah. $u$ için 1/8.
9. $u$'dan keşfedilebilenler bitti, ama $w$ ve $z$ hâlâ beyaz. Ana döngü sıradaki beyaz düğüm $w$'den yeni bir DFS-VISIT başlatır: time = 9, $d[w] = 9$.
10. $w$'nin komşusu $y$ siyah, atlanır. Komşu $z$: time = 10, $d[z] = 10$.
11. $z$'nin tek komşusu kendisi (gri). $f[z] = 11$, siyah.
12. $w$'ye dönülür: $f[w] = 12$, siyah. Beyaz düğüm kalmadı.

Sonuç (python ile doğrulandı): u 1/8, v 2/7, y 3/6, x 4/5, w 9/12, z 10/11.

Hoca bu zamanların ne kattığını şöyle yorumladı: 10/11 ve 4/5 gibi farkı küçük olan düğümlerin komşuları azdır ya da komşuları başka yerlerden gezilmiştir. 1/8 ve 2/7 gibi farkı büyük olanlar daha çok bağlantıya sahip ya da aramanın başladığı köke yakın düğümlerdir. Bazı yöntemlerde karmaşıklığı azaltmak için önce basit düğümler çözülüp sonra karmaşık olanlara geçilebilir.

### 12.3 Yönsüz graf üzerinde renkli DFS

Hoca aynı 0-5 grafını (komşuluk listeleri 0: 2 1 5; 1: 0 2; 2: 0 1 3 4; 3: 5 4 2; 4: 3 2; 5: 3 0) zaman damgalarıyla tekrar gezdi (ekrandan, 02:40:00):

1. time 1: 0'a gelinir (gri).
2. time 2: 0'ın ilk komşusu 2.
3. time 3: 2'nin komşusu 0 gezilmiş, sıradaki 1'e gidilir. 1'in komşuları 0 ve 2 gezilmiş: time 4'te 1 biter.
4. time 5: 2'nin sıradaki komşusu 3.
5. time 6: 3'ün ilk komşusu 5. 5'in komşuları 3 ve 0 gezilmiş: time 7'de 5 biter.
6. time 8: 3'ün sıradaki komşusu 4. Komşuları 3 ve 2 gezilmiş: time 9'da 4 biter.
7. 3'ün son komşusu 2 gezilmiş: time 10'da 3 biter.
8. 2'nin son komşusu 4 gezilmiş: time 11'de 2 biter.
9. 0'ın kalan komşuları 1 ve 5 siyah: time 12'de 0 biter.

Sonuç tablosu (ekrandan, 02:40:00; python ile doğrulandı):

| Düğüm | d | f | Renk | Ebeveyn |
|---|---|---|---|---|
| 0 | 1 | 12 | B | - |
| 1 | 3 | 4 | B | 2 |
| 2 | 2 | 11 | B | 0 |
| 3 | 5 | 10 | B | 2 |
| 4 | 8 | 9 | B | 3 |
| 5 | 6 | 7 | B | 3 |

Bütün düğümler gezildiği için hepsi siyahtır. Ebeveynler (`edgeTo`, predecessor) 2, 0, 2, 3, 3 biçimindedir ve önceki bölümdeki ağacı oluşturur.

> **Ders sonrası not:** Hoca $d$ değerlerinin (1, 3, 2, 5, 8, 6) "distance olarak da düşünülebileceğini, oraya gitmek için kaç adım atmak gerektiğini" söyledi. Doğrusu bunlar DFS sayacının **keşif zamanlarıdır**, kaynağa uzaklık değildir. Örneğin 1 düğümü 0'a doğrudan komşudur (uzaklık 1), ama $d[1] = 3$'tür. Kenar sayısı cinsinden en kısa uzaklık BFS ile bulunur.

**Soru:** BFS'de yaptığımız, grafı yazdırırken kullandığımız mantığın aynısı mı; sadece kuyruğa mı atıyoruz? **Cevap:** Hoca, grafın istenildiği gibi yazdırılabileceğini; grafın yalnız düğümler ve aralarındaki ilişkiler olduğunu, ya bir bağlantı matrisi ya da bağlantı dizisi ve bağlı listeler kurulduğunu söyledi. Konunun pratikle oturacağını belirtti.

> **Hocanın vurgusu:** BFS ve DFS kodları internette bulunabilir. Bunları bulup çalıştırın, değişik yönlü ve yönsüz graflarda deneyin, elinizle kurcalayın. En iyi böyle öğrenilir; mutlaka pratik yapın.

**Soru:** DFS'de derine inerken komşular arasında öncelik farkı var mı? Örneğin bir düğümün iki komşusu varsa hangisinin önce gezildiği fark eder mi? **Cevap:** Hoca, örnekteki 2, 1, 5 sırasını 5, 1, 2 gibi değiştirip denemeyi önerdi. Başlangıç ve bitiş zamanlarının ($d$ ve $f$) kesinlikle değişeceğini, ama `edgeTo` (ebeveyn) yapısının aynı kalacağını düşündüğünü söyledi.

> **Ders sonrası not:** Zamanların değişeceği doğrudur, ama ebeveyn yapısı da değişebilir. 0'ın listesi 5, 1, 2 yapılıp aynı grafta DFS çalıştırıldığında (python ile denendi) ziyaret sırası 0, 5, 3, 4, 2, 1 olur ve ebeveynler 5←0, 3←5, 4←3, 2←4, 1←2 çıkar. Bu, 2←0, 3←2, 5←3 olan önceki ağaçtan farklıdır. Yani DFS ağacı komşu sırasına bağlıdır.

## Örnek Sorular

**1. (derste sözlü, 00:48:46)** Düğümleri 1-5, kenarları 1-2, 1-5, 2-5, 2-3, 2-4, 3-4, 4-5 olan graf çevrimli midir? Ağaç mıdır?

> **Çözüm:** Graf çevrimlidir (örneğin 1-2-5-1). Ağaçta döngü olmaması gerektiği için bu graf ağaç değildir. Ayrıca 5 düğümlü bir ağacın $V - 1 = 4$ kenarı olur; burada 7 kenar vardır.

**2. (ekrandan, 01:00:00)** Bir komşuluk listesinde ve bir komşuluk matrisinde "iki düğüm arasında doğrudan bağlantı var mı?" sorusunun karmaşıklığı nedir?

> **Çözüm:** Listede sorgulanan düğümün listesi baştan sona gezilir: $O(\text{degree}(v))$. Matriste tek hücreye bakılır: $O(1)$. Örnekte "1 ile 6 komşu mu?" sorusu için listede 1'in iki komşusuna (2 ve 4) bakılır; matriste $(1,6)$ hücresinin 0 olduğu görülür.

**3. (derste sözlü, 01:22:42)** BFS'de önce kaynağı, sonra komşularını, sonra komşuların komşularını gezecek sırayı sağlamak için hangi veri yapısı kullanılır?

> **Çözüm:** Kuyruk (FIFO). Önce kaynak, sonra komşuları, sonra onların komşuları kuyruğa girer ve giriş sırasıyla işlenir.

**4. (derste sözlü, 01:25:23)** Yönsüz örnek grafta (soru 1'deki graf) 1'den ve 3'ten başlayan genişlemesine gezinti sırası nedir?

> **Çözüm (derste sözlü olarak verildi):** 1'den: 1; 2 ve 5; 2'nin yeni komşuları 3 ve 4 (listedeki sıraya göre). 3'ten: 3; 2 ve 4; 2'nin yeni komşuları 1 ve 5. Sıra, komşuluk listelerindeki sıraya bağlıdır.

**5. (ekrandan, 01:35:00)** s→a, s→c, a→e, c→e, c→g, e→b, e→h, b→a, g→f, g→h, g→i, f→c, h→g, i→h yönlü grafında $s$'den BFS uygulayın; $d$ değerlerini bulun.

> **Çözüm:** $d$: s=0, a=1, c=1, e=2, g=2, b=3, f=3, h=3, i=3. Kuyruk: {s} → {a,c} → {c,e} → {e,g} → {g,b,h} → {b,h,f,i} → ... → {}.

**6. (ekrandan, 02:40:00)** Komşuluk listeleri 0: 2 1 5; 1: 0 2; 2: 0 1 3 4; 3: 5 4 2; 4: 3 2; 5: 3 0 olan grafta 0'dan renkli DFS uygulayın; $d$, $f$ ve ebeveynleri bulun.

> **Çözüm:** $d$ = (1, 3, 2, 5, 8, 6), $f$ = (12, 4, 11, 10, 9, 7) (0'dan 5'e sırayla); ebeveynler 1←2, 2←0, 3←2, 4←3, 5←3. `pathTo(5)` = 0 → 2 → 3 → 5.

**7. (derste sözlü, 00:37:41)** Yönlü grafta bir düğümün derecesi nasıl sayılır?

> **Çözüm (derste verilmedi):** Hoca araştırıp cevaplayacağını söyledi. Yönlü graflarda genellikle giriş derecesi (düğüme gelen kenar sayısı) ve çıkış derecesi (düğümden çıkan kenar sayısı) ayrı ayrı tanımlanır; toplam derece bunların toplamı olarak alınabilir. Örneğin iki düğüm arasında bir gidiş bir geliş kenarı varsa her düğümün giriş ve çıkış derecesi 1, toplam derecesi 2'dir.

**8. (derste sözlü, 02:42:13)** DFS'de komşuların gezilme sırası değişirse sonuç değişir mi?

> **Çözüm:** Keşif ve bitiş zamanları değişir. Hoca ebeveyn yapısının değişmeyeceğini düşündüğünü söyledi, ama python ile yapılan denemede 0'ın listesi 5, 1, 2 yapılınca ebeveynler 5←0, 3←5, 4←3, 2←4, 1←2 oldu; yani DFS ağacı da değişebilir (bkz. Bölüm 12.3).

## Dersin Toparlaması

Bu derste graf veri yapısı baştan kuruldu. Graf, düğümler ($V$) ve kenarlardan ($E$) oluşan birbirine bağlı bir eleman kümesidir; graf algoritmalarının karmaşıklığı $V$ ve $E$ cinsinden yazılır. Ulaşım haritalarından web'e, devrelerden sosyal ağlara kadar pek çok alanın graf olarak modellendiği görüldü. Yol, çevrim, derece, bağlı bileşen kavramları; yönlü/yönsüz ve ağırlıklı/ağırlıksız graf tipleri; self-loop ve paralel kenarlar; çevrimsiz graflar ve ağaç olma şartları işlendi. Graf gösterimi için komşuluk listesi ($O(V+E)$ yer, seyrek graflar için) ve komşuluk matrisi ($O(V^2)$ yer, $O(1)$ komşuluk sorgusu) karşılaştırıldı; seçim bellek ile hız arasındaki ödünleşime bağlıdır.

Dersin ikinci yarısında iki temel gezinti yöntemi görüldü. BFS kuyruk kullanarak katman katman ilerler, kaynaktan her düğüme en az kenarlı uzaklığı verir ve $O(V+E)$ sürede çalışır. Prim ve Dijkstra algoritmaları da bu mantığa dayanır. DFS, labirentteki ip yöntemi gibi gidebildiği kadar derine iner ve özyinelemeyle geri döner; `edgeTo` dizisiyle iki düğüm arasındaki yol bulunur, renkli sürümünde keşif ve bitiş zamanları tutulur. Tek kaynaktan en kısa yol ve minimum yayılan ağaç gibi graf algoritmaları sonraki derslerde bu gezintilerin üzerine kurulacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
