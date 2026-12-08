# Ders 13 Genişletilmiş Notu: Topolojik Sıralama, Güçlü Bağlı Bileşenler, Minimum Yayılan Ağaç (MST) ve Kruskal Algoritması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Graf uygulamalarına giriş
- 2. Topolojik sıralama
- 3. Güçlü bağlı bileşenler
- 4. Minimum yayılan ağaç problemi
- 5. Genel (generic) MST algoritması ve güvenli kenar
- 6. Kruskal'ın MST algoritması
- 7. Kruskal algoritmasının karmaşıklığı
- 8. Prim algoritmasına geçiş ve arada bulunma ölçütü
- Örnek Sorular
- Dersin Toparlaması

## 1. Graf uygulamalarına giriş

Bir önceki derste graflarda gezinti ve keşif yöntemleri olarak önce genişlemesine arama (BFS) ve önce derinlemesine arama (DFS) görülmüştü. Bu derste önce "graflarla ne gibi işler yapabilirim?" sorusuna iki kısa uygulamayla cevap verilir: topolojik sıralama ve güçlü bağlı bileşenler. Hoca bu iki konuyu ayrıntılı sorumluluk beklemeden, pratikte sık karşılaşılan örnekler olarak tanıttığını söyler. Dersin asıl konusu ise minimum yayılan ağaç (minimum spanning tree, MST) kavramı ve Kruskal algoritmasıdır.

## 2. Topolojik sıralama

### 2.1 Tanım

Elimizde yönlü ve çevrimsiz bir graf (Directed Acyclic Graph, DAG) $G=(V,E)$ olsun. Graf yönlü olmalıdır, çünkü yönsüz bir grafta "önce/sonra" ilişkisinden, yani bir topolojiden söz etmek doğru olmaz. Çevrimsiz de olmalıdır; çevrim varsa zaman ya da mantıksal akış gibi ileriye doğru giden bir yapı modellenemez. Topolojik sıralama, grafta $(u,v)$ kenarı varsa $u$'nun $v$'den önce gelmesini sağlayan bir düğüm sıralamasıdır (ekrandan, 00:15:00).

Görsel olarak şöyle düşünülebilir: olaylar bir zaman ekseninde soldan sağa akar. Graf öyle doğrusal bir hale getirilir ki bütün kenarlar soldan sağa doğru gider. Slayttaki ifadeyle "grafın tüm kenarlarını soldan sağa doğru dizmek gibidir".

### 2.2 DFS ile çözüm

Bunu çözmenin en kolay yolu bir önceki derste görülen DFS gezintisidir. DFS bir başlangıç düğümünden yola çıkıp gidebildiği kadar derine gider, keşfedebildiği her şeyi keşfeder. Gezinti sırasında bir sayaç (timer) tutulur ve her düğümün ilk ziyaret (keşif) zamanı ile son ziyaret (bitiş) zamanı düğüme yazılır; bunlar bir struct içinde iki tamsayı olarak tutulabilir. Düğümler bitiş zamanlarına göre sıralanırsa mantıksal bir sıraya dizilmiş olur.

Slayttaki algoritma (ekrandan, 00:15:00):

```text
TOPOLOGICAL-SORT(G)
1 call DFS(G) to compute finishing times v.f for each vertex
2 as each vertex is finished, insert it onto the front of a linked list
3 return the linked list of vertices
```

Her düğüm bittiği anda bağlı listenin başına eklendiği için liste, bitiş zamanına göre azalan sırada oluşur. Hoca bu "listenin başına ekleme" işleminin daha önce bir uygulamanın kodunda da gösterildiğini hatırlatır.

Kullanım alanı olarak olayların oluş sırasının modellenmesi verilir. Örneğin bir simülasyon ya da canlandırma motoru yazılıyorsa her olay bir düğüm olarak modellenir, olaylar arası bağımlılıklar kenar olarak bir grafta tutulur ve topolojik sıralamayla olaylar oluş sırasına dizilir.

### 2.3 Giyinme örneği

Örnek bir giyinme sırasıdır (ekrandan, 00:20:00). Düğümler: iç çamaşırı (undershorts), pantolon (pants), kemer (belt), gömlek (shirt), kravat (tie), ceket (jacket), çorap (socks), ayakkabı (shoes) ve saat (watch). Kenarlar "önce bunu giymeden şunu giyemem" ilişkisini gösterir:

- iç çamaşırı → pantolon, iç çamaşırı → ayakkabı
- pantolon → ayakkabı, pantolon → kemer
- çorap → ayakkabı
- gömlek → kemer (gömlek pantolonun içine sokulduğu için), gömlek → kravat
- kravat → ceket, kemer → ceket
- saat hiçbir şeye bağlı değildir; önce de sonra da takılabilir.

DFS gezintisi gömlekten başlar (zaman 1). Gömlekten kravata (2), kravattan cekete (3) gidilir. Ceketten gidilecek yer olmadığı için ceket 4'te biter, geri dönülür; kravatın da başka komşusu olmadığından kravat 5'te biter. Gömleğe dönülür; gömleğin bir komşusu daha vardır: kemer 6'da keşfedilir. Kemerin komşusu ceket zaten görülmüştür, kemer 7'de, gömlek 8'de biter. Ardından saat 9'da keşfedilip 10'da biter. Sonra iç çamaşırı 11, pantolon 12, ayakkabı 13 ile keşfedilir; ayakkabı 14'te, pantolon 15'te, iç çamaşırı 16'da biter. En son çorap 17'de keşfedilir, komşusu ayakkabı zaten görüldüğü için 18'de biter.

| Düğüm | Keşif/Bitiş |
|---|---|
| gömlek | 1/8 |
| kravat | 2/5 |
| ceket | 3/4 |
| kemer | 6/7 |
| saat | 9/10 |
| iç çamaşırı | 11/16 |
| pantolon | 12/15 |
| ayakkabı | 13/14 |
| çorap | 17/18 |

Bitiş zamanları sırasıyla 4, 5, 7, 8, 10, 14, 15, 16, 18'dir. Her biten düğüm listenin başına eklenince liste şu olur (ekrandan, 00:20:00):

```text
çorap(17/18) iç çamaşırı(11/16) pantolon(12/15) ayakkabı(13/14) saat(9/10)
gömlek(1/8) kemer(6/7) kravat(2/5) ceket(3/4)
```

Bu dizide bütün kenarlar soldan sağa gider (python ile denetlendi). Yorumu: önce çorap giyilir; ondan bağımsız olarak iç çamaşırı, sonra pantolon, bunlar bitince ayakkabı. Saat istenen yerde takılabilir. Sonra gömlek, gömlek ve pantolondan sonra kemer, ardından kravat; kemer ve kravat bitince en son ceket. Böylece birbirini belirli bir sırayla izleyen olaylar bir akış sırasına dizilmiş olur.

**Soru:** DFS ceketten kravata, kravattan gömleğe geri dönüp sonra gömlekten kemere geçiyor. Gömlek neden tekrar sayılmıyor?

**Cevap:** Gömlek o sırada çalışmakta olan fonksiyonun kendisidir; çağrı yığınında (call stack) gömlek kendini yeniden çağırmaz. Gömlek bütün komşularına sırayla DFS yapar: önce kravatı çağırır, kravatın içinde mümkün olduğunca derine, yani cekete kadar özyinelemeli gidilir. Kravat bitince kontrol gömleğe döner ve gömlek sıradaki komşusu kemeri çağırır. "Gidebildiğin kadar özyinelemeli git" kuralı yüzünden gezinti bu şekilde ilerler.

## 3. Güçlü bağlı bileşenler

### 3.1 Tanım

Güçlü bağlı bileşenler (Strongly Connected Components, SCC) pek çok graf analiz algoritmasında kullanılan, DFS ile kolayca çözülebilen bir başka uygulamadır. Amaç, bir grafın içinde birbirine sıkı bağlı grupları ortaya çıkarmaktır; hoca bunu "bir ormanın içinde küçük ağaç parçalarını bulmaya" benzetir.

Tanım (ekrandan, 00:25:00): $G(V,E)$ yönlü grafının güçlü bağlı bileşenleri, $C \subseteq V$ olacak şekilde olası en büyük düğüm kümeleridir; öyle ki bu kümedeki bütün $u$ ve $v$ düğümleri için hem $u$'dan $v$'ye hem de $v$'den $u$'ya yol vardır, yani $u$ ve $v$ birbirinden erişilebilir durumdadır. Tek yönlü erişim varsa o düğüm aynı bileşene alınmaz.

### 3.2 İki DFS ile çözüm

Çözüm iki DFS ile yapılır: DFS($G$) ve DFS($G^T$). Burada

$$G^T = (V, E^T), \qquad E^T = \{(u,v) : (v,u) \in E\}$$

yani $G^T$, kenarların yönleri ters çevrilmiş graftır (ekrandan, 00:25:00). Graf bir matris olarak tutuluyorsa $G^T$ matrisin transpozudur; graf yönlü olduğu için matris simetrik değildir ve transpozu kendisine eşit olmaz. $G$'de "$a$'dan $b$'ye gidebiliyor muyum?" sorusuna bakılırken $G^T$'de "$b$'den $a$'ya gidebiliyor muyum?" sorusuna bakılmış olur. Tanım gereği iki gezintide de aynı güçlü bağlı bileşenler bulunur.

Adımlar:

1. DFS($G$) çağrılır ve her düğümün bitiş zamanı $u.f$ hesaplanır.
2. $G^T$ hesaplanır.
3. DFS($G^T$) çağrılır; ancak DFS'in ana döngüsünde düğümler $u.f$'ye göre azalan sırada ele alınır. Dikkat edilmesi gereken tek nokta budur.
4. Üçüncü adımdaki DFS ormanının her ağacındaki düğümler ayrı bir güçlü bağlı bileşen olarak verilir.

<!-- BELİRSİZ: algoritmanın yazılı olduğu slayt karelerde yok; adımlar altyazıdaki anlatımdan yazıldı. -->

### 3.3 Sekiz düğümlü örnek

Kitaptan alınan örnekte sekiz düğüm vardır (ekrandan, 00:30:00). a'dan b'ye, b'den e'ye, e'den a'ya gidilebildiği için a, b, e karşılıklı erişilebilir. f ve g bir döngü içindedir, c ve d de bir döngü içindedir. h'nin kendine dönen bir kenarı vardır. Birinci DFS'in zamanları slaytta şöyledir:

| Düğüm | a | b | c | d | e | f | g | h |
|---|---|---|---|---|---|---|---|---|
| Keşif/Bitiş | 13/14 | 11/16 | 1/10 | 8/9 | 12/15 | 3/4 | 2/7 | 5/6 |

Bitiş zamanına göre azalan sıra b (16), e (15), a (14), c (10), d (9), g (7), h (6), f (4) olur. $G^T$ üzerindeki ikinci DFS bu sırayla başlatılınca dört ağaç çıkar ve güçlü bağlı bileşenler şunlardır:

- $\{a, b, e\}$, kökü b
- $\{c, d\}$, kökü c
- $\{f, g\}$, kökü g
- $\{h\}$, kökü h (tek elemanlı olduğu için kendisiyle güçlü bağlıdır)

Slaytta b, c, g, h bu DFS ağaçlarının kökleri olarak gösterilir. Her bileşenin içindeki kenarlar birleştirilip her bileşen tek düğüm yapılırsa çevrimsiz bileşen grafı $G^{SCC}$ elde edilir: $abe$, $cd$, $fg$ ve $h$ düğümleri; kenarlar $abe \rightarrow cd$, $abe \rightarrow fg$, $cd \rightarrow fg$, $cd \rightarrow h$, $fg \rightarrow h$ (ekrandan, 00:30:00).

### 3.4 Kullanım alanı

Bir sosyal ağda belli bir konu hakkında sıklıkla birlikte konuşan bir hesap topluluğu (örneğin bir bot ağı) ya da bir gen ağında birbiriyle daha fazla ilişkili proteinler gibi, grafın içindeki özel ve yoğun ilişkili bölgeleri bulmak için kullanılabilecek en basit analizlerden biridir. Yapılan tek şey iki DFS gezintisi ve köklerden yola çıkarak bileşenleri çıkarmaktır. Hoca topolojik sıralama, güçlü bağlı bileşenler ve bağlı bileşenlerin graflarla çözülen pek çok problemin temelinde kullanıldığını, bu yüzden bilgi olarak anlattığını belirtir.

## 4. Minimum yayılan ağaç problemi

### 4.1 Adlandırma

"Minimum" en az ya da asgari, "span" yayılım, örtme, bir şeyi kapsama anlamındadır. Türkçede asgari tarama ağacı, asgari örtme ağacı gibi karşılıklar kullanılır; hoca kavram karmaşasını önlemek için "minimum spanning tree" ya da kısaca MST demeyi tercih eder.

### 4.2 Muhtar örneği

Problem bir köy muhtarı benzetmesiyle anlatılır (ekrandan, 00:35:00):

- Bir köyün muhtarısınız. Sorumluluğunuz gereği köydeki bütün evleri birbirine bağlamanız gerekir; bu, muhtarın ahaliye sunmak zorunda olduğu temel hizmettir.
- Bir yol parçası $w$ ile iki ev $(u,v)$ birbirine bağlanabilir.
- Yol yapmak maliyetlidir; bu yol parçasının yapım/tamir masrafı $w(u,v)$'dir.
- Hedef: herkesi birbirine bağlı tutacak (bir evden çıkan biri bütün evlere ulaşabilecek) ve bunu minimum masrafla yapacak yol ağını oluşturmaktır.

Muhtar köyün kahvesinde oturup analitik düşünür: evleri düğüm, olası yolları kenar olarak modeller; köy yönsüz bir graf $G=(V,E)$ olur (yönlü de olabilirdi, şimdilik yönsüz düşünülür). İlgili müdürlükten gelen mühendisler her olası yol için bir maliyet çıkarır; bu da her kenara bir ağırlık atanması demektir. Maliyet para, kilometre ya da süre olabilir.

Neden ağaç? Yol ağı kapalı bir çevrim içerirse fazladan yol yapılmış olur. Bu yüzden çevrim içermeyen ve bütün düğümleri kapsayan bir $T$ ağacı aranır; üstelik toplam ağırlığı, yani dökülecek asfalt, minimum olmalıdır. Bütün yayılan (örten) ağaçlar arasında toplam ağırlığı en az olana minimum spanning tree denir. Verilen bir köy ve olası bağlantılar için tek bir MST çıkmak zorunda değildir; farklı yöntemlerle ya da farklı başlangıç noktalarıyla toplam ağırlığı aynı olan farklı MST'ler bulunabilir. Tek amaç herkesi birbirine bağlamak ve bunu en az maliyetle yapmaktır.

### 4.3 Biçimsel tanım

Slayttaki tanım (ekrandan, 00:40:00):

- $G(V,E)$ grafında tanımlı bir $w: E \rightarrow \mathbb{R}$ ağırlık fonksiyonu olsun.
- $G$ için tanımlı ve toplam ağırlığı en küçük ($\min w$) bir MST bulmak istiyoruz.
  - MST'nin $|V|-1$ kenarı olmalıdır.
  - Çevrim (cycle) içermemelidir. Kenar sayısı $|V|-1$'den fazla olursa kapalı çevrim var demektir.
  - $G$ için birden fazla MST bulunabilir.
- Kenarlardan oluşan bir $A$ kümesi oluşturmalıyız. Boş kümeyle başlayıp $A$'ya kenar ekleyerek büyütürüz.
  - Döngü şartı: $A$, bir MST'nin alt kümesi olmalıdır.
- Bu durumda ancak **güvenli** kenarları kümeye eklemeliyiz.
- Her adımda bir stratejiye göre davranıp eylem gerçekleştiriyoruz; bu yüzden greedy çözümler MST oluşturmak için uygundur.

Güvenli kenar, $|V|-1$ kenar şartını bozmayan ve en önemlisi kapalı çevrim oluşturmayan kenardır. Çevrim oluşturan bir kenar eklenirse muhtar parayı boşa harcamış olur; o yol güvenli değildir ve yapılmamalıdır.

Her adımda olabileceklerin en mantıklısını, en iyisini seçmek, dönem boyunca görülen açgözlü (greedy) algoritmaların özüdür. MST problemi de bu yüzden greedy yaklaşımla güzelce çözülebilir.

## 5. Genel (generic) MST algoritması ve güvenli kenar

### 5.1 Algoritma

Slayttaki genel algoritma (ekrandan, 00:45:00):

```text
GENERIC-MST(G, w)
1 A = {}
2 while A does not form a spanning tree
3     find an edge (u, v) that is safe for A
4     A = A U {(u, v)}
5 return A
```

$A$ muhtarın yapacağı, haneleri bağlayan yol kümesidir. Boş kümeyle başlanır; yayılan ağaç oluşana kadar 3. ve 4. adımlar tekrarlanır: her adımda greedy seçim kararına göre güvenli bir kenar bulunur ve $A$'ya eklenir. Sonunda bir ağaç elde edilir ve 5. adımda döndürülür. Asıl soru 3. satırdır: güvenli kenar nasıl bulunacak?

### 5.2 Güvenli kenarı seçmek

Slaytta şu soru sorulur (ekrandan, 00:45:00): "$(c,f)$ kenarı en düşük maliyetli olan. $A$ için güvenli mi?" Greedy yaklaşım "en ucuz maliyetliyi seç" der. Boş kümeden başlanırken en kısa yol, maliyeti yalnız 1 olan $c$–$f$ kenarıdır. O ana kadar oluşan ağaçta $c \in S$ olsun ama $f$ düğümü olmasın ($f \in V-S$). Herhangi bir MST'de $f$ de en az bir kenarla ağaca bağlanmak zorundadır. O halde neden en ucuz olanı seçmeyelim? Atılabilecek adımların en mantıklısı minimum maliyetli kenarı seçmektir (greedy seçim stratejisi).

Dikkat edilmesi gereken tek şey güvenli kenar şartını bozmamaktır. Örnek grafta 1 ve 2 ağırlıklı kenarlar alınmış, ağırlığı 3 olan iki kenardan biri ($e$–$f$) seçilmiş olsun (ekrandan, 00:45:00). "Diğer 3'ü ($c$–$e$) neden seçmeyeyim?" diye sorulabilir. $c$, $f$ ve $e$ zaten birbirine bağlıdır; $c$–$e$ eklenirse kapalı bir çevrim oluşur. Muhtar açısından: $c$'deki evden çıkan biri zaten $f$ üzerinden $e$'ye gidebilmektedir. Amaç herkesin herkese en kısa yoldan gitmesi değil, köyün tamamını en az toplam maliyetle asfaltlamaktır. Bu yüzden o 3 pas geçilir.

### 5.3 Kesim üzerinden düşünmek

Graf iki parçaya ayrılmış olsun: $S$ ve $V-S$ (iki bileşen). Diyelim ki iki parça bir $(x,y)$ kenarıyla bağlanmış. $(x,y)$ yerine $(u,v)$ bağlansa da üstteki parça ile alttaki parça yine birbirine bağlanmış olur. $(u,v)$ daha az maliyetliyse $(x,y)$'ye asfalt dökmeye gerek yoktur: $(x,y)$ silinir, $(u,v)$ eklenir. İki parça yine tek bir yolla bağlı kalır ve yayılan ağaç yapısı bozulmaz; bakılan şey toplam kârdır. Yani genel algoritmada olası parçaların arasındaki bağlantıları test edip aralarında minimum olanı seçmek, gerekirse öbürünü koparmak gerekebilir. İki kesim arasındaki bağlantıyı daha ucuza sağlayan bir kenar varsa greedy yöntem "daha ucuz olanı seç" der.

<!-- BELİRSİZ: kesim (cut) şeklinin bulunduğu slayt karelerde yok; bu alt bölüm altyazıdan yazıldı. -->

> **Ek bilgi (derste anlatılmadı):** Bu fikrin biçimsel adı büyük olasılıkla "kesim özelliği"dir (cut property): $A$'ya saygı duyan bir $(S, V-S)$ kesimini geçen kenarlar içinde ağırlığı en küçük olan (hafif kenar) $A$ için güvenlidir. Kruskal ve Prim algoritmaları bu özelliğin iki farklı uygulamasıdır.

### 5.4 A kümesinin yapısı

Algoritma ilerlerken $A$ kümesi bağlı bileşenlerden oluşan bir ormandır (ekrandan, 00:50:00):

- Başlangıçta her bileşen tek bir düğümdür.
- Herhangi bir güvenli kenar iki bileşeni birleştirerek tek bileşen haline getirir. Her bileşen bir ağaçtır.
- MST'de $|V|-1$ kenar olduğundan döngü $|V|-1$ kere döner. $|V|-1$ güvenli kenar eklendiğinde elimizde tek bir bileşen oluşur; bu bileşen MST'dir.

Mantık olarak: noktalar (evler) minimum maliyetle birbirine bağlanacaksa her adımda mümkün olan en ucuz çözüm yapılır; iterasyonlarla bileşenler birleştirilerek sonunda tek bir ağaç elde edilir. Bu noktadan devam edilince Kruskal'ın MST algoritmasına ulaşılır.

## 6. Kruskal'ın MST algoritması

### 6.1 Tarihçe

Algoritma Joseph Kruskal'a aittir. Hoca, Kruskal'ın 1928'de doğduğunu ve 2010'da 78 yaşında öldüğünü, kardeşlerinin de bilimle uğraşan tanınmış kişiler olduğunu anlatır. Kruskal bilgisayar bilimlerinde iki katkıyla tanınır: istatistikte de çok kullanılan bir boyut azaltma ve görselleştirme yöntemi olan çok boyutlu ölçekleme (multidimensional scaling, MDS) ve minimum spanning tree algoritması. Algoritma 1956 tarihlidir; hoca bunu "tarihi eser" diye niteler ama eski olmasına karşın çok sağlam ve iyi çalışan bir algoritmadır.

### 6.2 Çalışma fikri

Slayttaki özet (ekrandan, 00:55:00):

- Her düğüm ayrı bir bileşen olacak şekilde başlar.
- Tekrarlı olarak, iki bileşeni birbirine bağlayacak "hafif" bir kenar bularak devam eder (kesimler arasındaki hafif kenar).
- Kenarları ağırlıklarına göre artan şekilde tarar.
- Bir kenarın farklı bileşenlerdeki düğümleri bağlayıp bağlamadığını belirlemek için ayrık küme (disjoint set) şeklinde bir veri yapısı kullanır.

Genel algoritmadan çok farklı değildir. Bileşenler bir araya geldikçe ayrı ağaçlar arasındaki en hafif kenar bulunmalıdır. Bunun için bütün kenarlar ağırlıklarına göre artan sırada sıralanır ve bu sırayla taranır. Her adımda kenarın güvenli olup olmadığı, yani kapalı bir çevrim oluşturup oluşturmadığı ayrık küme yapısıyla test edilir. Çevrim oluşturuyorsa uygun bir hafif kenar değildir, oraya asfalt dökülmez. Çevrim oluşturmuyor ve iki farklı bileşeni bağlıyorsa MST'ye alınır.

> **Ek bilgi (derste anlatılmadı):** Ayrık küme yapısının üç işlemi büyük olasılıkla şöyle tanımlanır: MAKE-SET($v$) yalnız $v$'yi içeren yeni bir küme oluşturur; FIND-SET($v$) $v$'nin bulunduğu kümenin temsilcisini döndürür; UNION($u,v$) $u$ ve $v$'nin kümelerini birleştirir. İki düğümün FIND-SET sonucu aynıysa ikisi zaten aynı bileşendedir.

### 6.3 Sözde kod

Slayttaki sözde kod (ekrandan, 01:00:00), koşulu düzeltilmiş haliyle:

```text
KRUSKAL(V, E, w)
A <- {}
for each vertex v in V
    do MAKE-SET(v)
sort E into nondecreasing order by weight w
for each (u, v) taken from the sorted list
    do if FIND-SET(u) != FIND-SET(v)
        then A <- A U {(u, v)}
             UNION(u, v)
return A
```

Boş kümeyle başlanır, her düğüm için bir küme yaratılır, bütün kenarlar ağırlıklarına göre artan sırada sıralanır, sonra en küçükten en büyüğe teker teker işlenir. Kenar güvenliyse $A$'ya eklenir ve iki küme birleştirilir. Bütün kenarlar bu kontrolden geçince elde edilen $A$ kümesi bir MST'dir.

> **Ders sonrası not:** Slaytta koşul `FIND-SET(u) = FIND-SET(v)` biçiminde yazılıydı ve hoca da "find set u ve find set v birbirine eşit çıkmıyorsa bu benim için güvenli bir kenar değildir" dedi. Doğrusu tersidir: $\text{FIND-SET}(u) \neq \text{FIND-SET}(v)$ ise $u$ ve $v$ farklı bileşenlerdedir, kenar güvenlidir ve alınır; eşitse ikisi zaten aynı bileşendedir, kenar çevrim oluşturur ve atlanır.

### 6.4 Adım adım örnek

Örnek grafta dokuz düğüm vardır: a, b, c, d, e, f, g, h, i (ekrandan, 01:05:00). Kenarlar ve ağırlıkları:

| Kenar | Ağırlık | Kenar | Ağırlık |
|---|---|---|---|
| g–h | 1 | c–d | 7 |
| c–i | 2 | h–i | 7 |
| f–g | 2 | a–h | 8 |
| a–b | 4 | b–c | 8 |
| c–f | 4 | d–e | 9 |
| g–i | 6 | e–f | 10 |
| | | b–h | 11 |
| | | d–f | 14 |

Kenarlar küçükten büyüğe 1, 2, 2, 4, 4, 6, 7, 7, 8, 8, 9, 10, 11, 14 sırasıyla taranır. Hoca düğümleri köydeki evler olarak canlandırır.

1. **g–h (1):** Başta hiçbir şey birbirine bağlı değildir. En düşük maliyetli yol budur ve iki evi bağlar; seçilir.
2. **c–i (2):** İki tane 2 vardır. Sıralama algoritmasına bağlı olarak büyük olasılıkla c'li kenar önce gelir; gelmese de fark etmez. Çevrim yaratmaz; seçilir.
3. **f–g (2):** Çevrim yoktur; seçilir. f de g–h bileşenine bağlanır.
4. **a–b (4):** İki tane 4 vardır; kitaptaki sırayla önce a–b alınır. Sorun yoktur; seçilir.
5. **c–f (4):** c ve f'yi bağlar, çevrim oluşturmaz; seçilir. Bu noktada iki bileşen vardır: $\{a,b\}$ ve $\{c,f,g,h,i\}$; d ve e henüz bağlanmamıştır.
6. **g–i (6):** g ve i zaten aynı bileşendedir (i–c–f–g yolu üzerinden); eklenirse kapalı çevrim olur, boşuna asfalt dökülür. Seçilmez.
7. **c–d (7):** d henüz gezilmemişti; sorun yoktur, seçilir. Artık iki bileşen ve tek başına duran e vardır: üç bileşen.
8. **h–i (7):** h, g, f, c, i zaten birbirine bağlıdır; ekstra, üstelik daha pahalı bir yola gerek yoktur. Seçilmez.
9. **a–h (8):** $\{a,b\}$ bileşeniyle büyük bileşeni birleştirir, tek ağaç oluşur (e hariç). Seçilir.
10. **b–c (8):** b ve c artık aynı bileşendedir; eklenirse çevrim olur. Seçilmez.
11. **d–e (9):** e henüz bağlanmamıştı ve onu ağaca en az maliyetle bağlayan kenar budur; seçilir. Bu noktada bütün düğümleri kapsayan MST oluşmuştur.
12. **e–f (10), b–h (11), d–f (14):** Yine de kalan kenarlar kontrol edilir; üçü de kapalı çevrim oluşturur, geçilir.

Sonuçta seçilen kenarlar g–h 1, c–i 2, f–g 2, a–b 4, c–f 4, c–d 7, a–h 8, d–e 9'dur (ekrandan, 01:10:00). Toplam ağırlık (ara adım eklendi):

$$1 + 2 + 2 + 4 + 4 + 7 + 8 + 9 = 37$$

8 kenar, $|V|-1 = 9-1$ şartını sağlar (python ile denetlendi).

Hoca sonucu muhtar diliyle yorumlar: hangi evden çıkılırsa çıkılsın bütün komşulara gidilebilir. Örneğin g'deki evden çıkan biri h'ye, h üzerinden a'ya ve b'ye, f ve c üzerinden d'ye, e'ye ve i'ye ulaşır. Bazı yolculuklar uzun olabilir; "illa hemen erişmek istiyorum" denirse fazladan yol yapılabilir ama o artık MST olmaz, ayrı bir tartışma konusudur.

**Soru:** Bu sekiz (a–h) değil de diğer sekiz (b–c) önce gelseydi ne olurdu?

**Cevap:** O zaman a–h yerine b–c seçilirdi; iki bileşen yine birbirine bağlanırdı. Birbirinden farklı iki MST elde edilmiş olurdu, ama ikisinin toplam ağırlığı aynıdır. Oluşan son ağaç, kenarlar sıralanırken eşit ağırlıklıların nasıl dizildiğine göre bile değişebilir.

## 7. Kruskal algoritmasının karmaşıklığı

Sözde kodun her satırının maliyeti toplanır:

- $A$'yı boş küme olarak başlatmak sabit zamandır.
- MAKE-SET döngüsü düğüm sayısı kadar, $|V|$ işlem yapar.
- En büyük maliyet kalemlerinden biri kenarları sıralamaktır. En ucuz sıralama yöntemleri $n \log n$ zamanda çalıştığı için bu adım $O(E \log E)$ tutar.
- FIND-SET ve UNION işlemleri her kenar için birer kez, yani kenar sayısı kadar yapılır.

Toplandığında Kruskal algoritmasının en kötü durum karmaşıklığı $O(E \log V)$ olur.

İyileştirme: kenarlar sıralı geliyorsa $E \log E$ teriminden kurtulunur. Geriye kalan, düğüm sayısına bağlı bir katsayı ile kenar sayısının çarpımıdır:

$$O(E\,\alpha(V))$$

Bu, doğrusala çok yakın bir süredir. Kenarlar sıralı değilse sıralama gerektiği için toplam yine $O(E \log V)$'dir.

> **Ek bilgi (derste anlatılmadı):** $E \log E$ ile $E \log V$'nin aynı mertebede olmasının nedeni büyük olasılıkla şudur: basit bir grafta $|E| < |V|^2$ olduğundan $\log E < 2 \log V$, yani $O(\log E) = O(\log V)$ olur. $\alpha(V)$ ise ters Ackermann fonksiyonudur ve pratikteki bütün girdi boyutları için 4'ten küçük kalır.

Kruskal algoritması böylece "o anda en iyi çözüm hangisiyse onu seç" ilkesiyle ilerleyen tam bir greedy yöntemdir; graftaki bütün düğümleri en az toplam maliyetle bağlar ve bunu doğrusal-logaritmik, kenarlar sıralıysa neredeyse doğrusal zamanda yapar.

## 8. Prim algoritmasına geçiş ve arada bulunma ölçütü

### 8.1 Prim

Sıradaki konu Prim'in MST algoritmasıdır (ekrandan, 01:15:00). Hoca bu algoritmada daha fazla analiz gerektiğini, yine DFS'e benzer bir gezinti yapılacağını söyleyerek konuyu bir sonraki teorik derse bırakır. Sonraki derste Prim'in MST algoritması ve Dijkstra'nın en kısa yol algoritmasının analizleriyle konunun tamamlanacağı belirtilir.

<!-- BELİRSİZ: altyazıda "Curgin işin içine girecek" geçiyor; büyük olasılıkla öncelikli kuyruk (priority queue) kastediliyor. -->

### 8.2 Arada bulunma ölçütü (betweenness centrality)

Dersin sonunda bir öğrenci, graf analizi içeren proje ödevindeki "bir düğümü içeren en kısa yolların oranı" ifadesini sorar.

**Soru:** Yönlü bir grafta en kısa yollar hesaplandıktan sonra istenen "d düğümünü içeren en kısa yolların oranı" ne demektir; neye oranlanır?

**Cevap:** Bu, arada bulunma merkeziliği (betweenness centrality) ölçüsüdür. Bütün düğüm çiftleri arasındaki en kısa yollar bulunur; d düğümünün bunların kaçının üzerinde yer aldığı sayılır ve toplam yol sayısına bölünür. Örneğin toplam 1000 düğüm çifti için en kısa yol varsa ve bunlardan 8'i d düğümünden geçiyorsa oran $8/1000$'dir.

> **Ek bilgi (derste anlatılmadı):** Arada bulunma merkeziliğinin yaygın tanımı büyük olasılıkla şudur: $C_B(v) = \sum_{s \neq v \neq t} \sigma_{st}(v) / \sigma_{st}$; burada $\sigma_{st}$ $s$'den $t$'ye en kısa yol sayısı, $\sigma_{st}(v)$ bunlardan $v$'den geçenlerin sayısıdır. Derste anlatılan basit oran, her çift için tek en kısa yol olduğu durumda bu tanımın normalleştirilmiş haline karşılık gelir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Giyinme grafında (iç çamaşırı → pantolon, iç çamaşırı → ayakkabı, pantolon → ayakkabı, pantolon → kemer, çorap → ayakkabı, gömlek → kemer, gömlek → kravat, kravat → ceket, kemer → ceket; saat bağımsız) DFS gömlekten başlayarak yapılırsa topolojik sıra ne olur?

> **Çözüm (derste verildi):** Keşif/bitiş zamanları gömlek 1/8, kravat 2/5, ceket 3/4, kemer 6/7, saat 9/10, iç çamaşırı 11/16, pantolon 12/15, ayakkabı 13/14, çorap 17/18. Bitiş zamanına göre azalan sıra: çorap, iç çamaşırı, pantolon, ayakkabı, saat, gömlek, kemer, kravat, ceket.

**Soru 2** (derste sözlü, 00:22:39): DFS ceketten kravata, kravattan gömleğe döndükten sonra gömlekten kemere geçerken gömlek neden yeniden sayılmaz?

> **Çözüm (derste verildi):** Gömlek o anda çalışan çağrıdır; komşularını sırayla çağırır. Kravat çağrısı ceket dahil derinlemesine biter, kontrol gömleğe döner ve gömlek sıradaki komşusu kemeri çağırır. Gömlek kendini yeniden yığına koymaz.

**Soru 3** (ekrandan, 00:30:00): Birinci DFS zamanları a 13/14, b 11/16, c 1/10, d 8/9, e 12/15, f 3/4, g 2/7, h 5/6 olan sekiz düğümlü grafın güçlü bağlı bileşenleri nelerdir?

> **Çözüm (derste verildi):** $G^T$ üzerinde bitiş zamanına göre azalan sırada (b, e, a, c, d, g, h, f) DFS yapılır. Bileşenler $\{a,b,e\}$, $\{c,d\}$, $\{f,g\}$, $\{h\}$; DFS ağaçlarının kökleri b, c, g, h'dir.

**Soru 4** (ekrandan, 00:45:00): $(c,f)$ kenarı en düşük maliyetli olandır. $A$ için güvenli midir?

> **Çözüm (derste verildi):** Evet. $c \in S$, $f \in V-S$ iken $f$ herhangi bir MST'de en az bir kenarla ağaca bağlanmak zorundadır; en ucuz olanı seçmek greedy seçim stratejisidir. Ancak $c$, $e$, $f$ bağlandıktan sonra ağırlığı 3 olan $(c,e)$ kenarı çevrim oluşturur ve güvenli değildir.

**Soru 5** (ekrandan, 01:05:00): Bölüm 6.4'teki dokuz düğümlü grafa Kruskal algoritmasını uygulayın.

> **Çözüm (derste verildi):** Seçilen kenarlar sırasıyla g–h 1, c–i 2, f–g 2, a–b 4, c–f 4, c–d 7, a–h 8, d–e 9. Atlananlar g–i 6, h–i 7, b–c 8, e–f 10, b–h 11, d–f 14. Toplam ağırlık 37'dir (toplam derste söylenmedi, python ile hesaplandı).

**Soru 6** (derste sözlü, 01:07:20): Kruskal örneğinde a–h (8) yerine b–c (8) önce sıralansaydı ne olurdu?

> **Çözüm (derste verildi):** b–c seçilir, a–h ise çevrim oluşturduğu için atlanırdı. Farklı ama toplam ağırlığı aynı (37) bir MST çıkardı; MST tek olmak zorunda değildir.

**Soru 7** (derste sözlü, 01:16:52): Toplam 1000 düğüm çifti arasındaki en kısa yollardan 8'i d düğümünden geçiyorsa d'nin arada bulunma oranı nedir?

> **Çözüm (derste verildi):** $8/1000 = 0{,}008$.

## Dersin Toparlaması

Bu derste DFS'in iki uygulaması görüldü. Topolojik sıralama, yönlü çevrimsiz bir grafı bütün kenarlar soldan sağa gidecek biçimde dizer; DFS'in bitiş zamanları azalan sırada okunarak, yani biten her düğüm bağlı listenin başına eklenerek elde edilir. Güçlü bağlı bileşenler ise iki DFS ile bulunur: biri $G$ üzerinde, diğeri kenar yönleri ters çevrilmiş $G^T$ üzerinde ve birinci DFS'in bitiş zamanlarına göre azalan sırada. İkinci gezintinin her ağacı bir bileşendir.

Dersin asıl konusu minimum yayılan ağaçtı. Muhtar örneğiyle bütün evleri en az toplam maliyetle bağlama problemi graf diline çevrildi: $|V|-1$ kenarlı, çevrimsiz ve toplam ağırlığı en küçük ağaç. Genel MST algoritması boş bir kümeden başlayıp her adımda güvenli bir kenar ekler; güvenli kenarın çevrim oluşturmaması gerekir ve en ucuz kenarı seçmek greedy stratejidir. Kruskal algoritması kenarları artan ağırlıkla tarayıp ayrık küme yapısıyla çevrim denetimi yaparak MST'yi $O(E \log V)$ zamanda bulur. Bir sonraki derste Prim'in MST algoritması ve Dijkstra'nın en kısa yol algoritması ele alınacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
