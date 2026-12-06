# Ders 9 Genişletilmiş Notu: Veri Saklama Yapıları ve İndekslemeye Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Verinin Fiziksel Olarak Saklanması
- 2. Dosya Organizasyonu ve Disk Bloğu
- 3. Sabit Uzunluklu Kayıtlar
- 4. Değişken Uzunluklu Kayıtlar ve Büyük Nesneler
- 5. Dosya Tipleri
- 6. Heap ve Sıralı Dosyalar
- 7. Çok Tablolu Kümeleme
- 8. Bölümleme
- 9. Veri Sözlüğü
- 10. Tampon Yönetimi
- 11. Sütun Esaslı Saklama
- 12. İndeks Temel Kavramları
- 13. Yoğun, Seyrek, Birincil ve İkincil İndeks
- 14. İndeksin Maliyeti
- 15. Çok Seviyeli İndeks ve B+ Ağacı
- 16. Hash İndeksleri
- Örnek Sorular

## 1. Verinin Fiziksel Olarak Saklanması

Ders, "Database System Concepts" (Silberschatz, Korth, Sudarshan, 7. baskı) kitabının "Chapter 13: Data Storage Structures" sunusuyla başladı (ekrandan, 00:10:00). Konu, veritabanlarında temel bir kavram olan verinin fiziksel olarak nasıl saklandığı ve ona nasıl erişildiğidir.

Hoca konuya veri yapıları dersinden bağlantı kurarak girdi. Bellekte bir veri yığınını belli bir veri yapısında saklarız ki ona belli algoritmalarla verimli erişebilelim. Aynı mesele diskte tutulan veri için de geçerlidir. Veritabanları veriyi diskte tutar. Okuma ya da yazma yapılacağı zaman veri ana belleğe alınır, işlenir ve güncellendiyse diske geri yazılır (flush). Hangi veritabanı olursa olsun, tasarım nasıl yapıldıysa veri farklı dosyalarda tutulur; okuma, ekleme, silme ve güncelleme gibi işlemler için o dosyalardaki bilgi belleğe getirilir.

Bunun sebebi disk ile ana bellek arasındaki farktır. Disk kararlı ve kalıcıdır (stable, persistent); ana bellek ise elektrik gidince içeriğini kaybeder. Disk (HDD ya da SSD) ana belleğe göre daha büyük kapasiteli ve daha ucuzdur ama çok yavaştır. Veritabanında çok veri vardır ve veri ana belleğe sığmaz.

Farklı sınıflandırmalar da vardır. Bellek içi veritabanlarında (in-memory database) bütün veri ana bellekte tutulabilir; günümüzde sunucularda ana bellek terabaytlara kadar çıkabildiği için büyük veri de bellekte tutulabilir. Ama geleneksel yaklaşımda tablo yukarıdaki gibidir.

Bellekte diziler, graflar, ikili arama ağaçları gibi belki yüzlerce veri yapısı vardır. Diskte de dosyalardaki verinin belli bir düzende tutulması gerekir; disk çok yavaş olduğu için belli bir düzen ve algoritma olmadan erişim gerçek zamanlı olamaz. Hoca bunlara "disk esaslı" veri yapıları dedi. Bugün bir sorgu verdiğimizde verinin anında gelmesinin ilk cevabı budur.

## 2. Dosya Organizasyonu ve Disk Bloğu

### 2.1 Dosya, kayıt ve alan

Slayta göre veritabanı bir dosyalar topluluğu olarak saklanır; her dosya bir kayıt (record) dizisi, her kayıt bir alan (field) dizisidir (ekrandan, 00:15:00). İlişkisel modelde dosyalar birçok kayıttan, kayıtlar da birçok nitelikten oluşacak şekilde düzenlenir.

Burada birçok alt soru ortaya çıkar: kayıtlar sabit uzunluklu mu, değişken uzunluklu mu? Kayıtlar dosyaya nasıl yerleştirilecek? Dosya sıralı mı olacak, rastgele mi? Tek parça mı olacak, parçalara mı bölünecek? Bu kararlar performansı çok etkiler ve belli bir stratejiyle verilmelidir.

### 2.2 Satır esaslı ve sütun esaslı saklama

Günümüzde iki yaygın yaklaşım vardır. Klasik olan satır esaslı (row-oriented, row-based) saklamadır: tablodaki her kayıt bütün halinde, kayıt kayıt dosyaya peş peşe yerleştirilir; kayıtlar sabit ya da değişken uzunluklu olabilir. Derste kullanılan PostgreSQL, Oracle ve geleneksel veritabanlarının çoğu böyledir.

Hocanın son on-on iki yılda yaygınlaştığını söylediği alternatif sütun esaslı (column-oriented) saklamadır. Bu yaklaşımda tablodaki her nitelik (sütun) ayrı bir dosyada tutulur; bambaşka bir tasarımdır. Daha çok OLAP tarzı veritabanlarında kullanılır; hoca örnek olarak MonetDB'yi verdi. <!-- BELİRSİZ: Altyazıda "SELECT, COLUMM, STORE" diye geçen ikinci örnek büyük olasılıkla C-Store'dur. --> Dosya organizasyonu sistemin ana mimarisi olduğu için bu karar baştan verilir.

### 2.3 Basit yaklaşım

Slayttaki "one approach" bir yaklaşımdır, en basit ve geleneksel olanı:

- Kayıt boyu sabittir.
- Her dosyada yalnız bir tipte kayıt vardır, yani dosya homojendir: üniversite veritabanındaki `student`, `department`, `takes` gibi tabloların her biri ayrı bir dosyada saklanır.
- Farklı ilişkiler (tablolar) farklı dosyalarda tutulur.
- Kayıtların bir disk bloğundan küçük olduğu varsayılır.

Bu durum gerçeklemesi en kolay olanıdır; değişken uzunluklu kayıtlar sonra ele alınır.

### 2.4 Disk bloğu: aktarım birimi

Disk bloğu ya da disk sayfası (disk page), ana bellek ile disk arasındaki aktarım birimidir (unit of transfer). Bir işlem için veriyi belleğe getiririz ama hiçbir zaman 10 bayt ya da tek bir karakter getirmeyiz; diskten belleğe her zaman bir sayfa gelir. Hoca bunu işletim sistemleri dersinden hatırlatarak tipik değerleri verdi: Linux'ta disk sayfaları 4 KB, PostgreSQL ve Oracle'da varsayılan sayfa boyu 8 KB'dir.

Bunun anlamı şudur: bir dosyadaki tek bir niteliği, hatta tek bir baytı değiştirmek istesem bile o baytın bulunduğu 8 KB'lık sayfayı belleğe getiririm, baytı değiştiririm ve 8 KB'ı diske geri yazarım. Hoca bunun "çok enteresan" göründüğünü ama ilk sebebinin diskin çok uzak ve çok yavaş olması olduğunu anlattı: oraya gitmişken yalnız tek bir niteliği getirmek anlamsızdır. Hocaya göre ana bellekte yapılacak bir işlemin disk esaslı olması onu yaklaşık 100.000 kat yavaşlatır.

> **Ders sonrası not:** Hoca 4 KB'ı "4000 bayt" diye söyledi; doğrusu $4 \cdot 1024 = 4096$ bayttır. Derste hesaplarda yuvarlak sayılar (8 KB için 8000 bayt) basitleştirme olarak kullanıldı.

Kayıtlar için hoca şöyle bir ölçek verdi: bir kayıtta 7-8 nitelik ve her biri 10 bayt kadar olsa kayıt 100-150 bayt olur. Slayttaki 12 kayıtlık dosya fikir vermek içindir; gerçekte milyonlarca kayıt ve gigabaytlarca dosya söz konusudur.

## 3. Sabit Uzunluklu Kayıtlar

### 3.1 Adres hesabı

Slayttaki basit yaklaşım şudur (ekrandan, 00:35:00): $n$ her kaydın boyu olmak üzere $i$. kayıt $n \cdot (i-1)$. bayttan başlayarak saklanır. Slayttaki örnek dosya `instructor` kayıtlarından oluşur:

| Kayıt | ID | name | dept_name | salary |
|---|---|---|---|---|
| record 0 | 10101 | Srinivasan | Comp. Sci. | 65000 |
| record 1 | 12121 | Wu | Finance | 90000 |
| record 2 | 15151 | Mozart | Music | 40000 |
| record 3 | 22222 | Einstein | Physics | 95000 |
| record 4 | 32343 | El Said | History | 60000 |
| record 5 | 33456 | Gold | Physics | 87000 |
| record 6 | 45565 | Katz | Comp. Sci. | 75000 |
| record 7 | 58583 | Califieri | History | 62000 |
| record 8 | 76543 | Singh | Finance | 80000 |
| record 9 | 76766 | Crick | Biology | 72000 |
| record 10 | 83821 | Brandt | Comp. Sci. | 92000 |
| record 11 | 98345 | Kim | Elec. Eng. | 80000 |

Her kaydın uzunluğu sabit olduğu için herhangi bir kayda adres (offset) hesabıyla doğrudan gidilir. Dosyada herhangi bir sıralama ya da düzen söz konusu değildir. Kayıtlar değişken uzunluklu olsaydı bu kadar basit erişilemezdi: 10. kayıt için "10 çarpı $n$" diyemezdik. Sabit uzunluk bir kolaylık sağlar.

### 3.2 Kayıtların blok sınırını aşmaması

Slayta göre kayda erişim basittir ama kayıtlar blokları aşabilir; bu yüzden bir değişiklik yapılır: kayıtların blok sınırını aşmasına izin verilmez. Hoca bunu 8 KB'ı 8000 bayt diye basitleştirerek anlattı. Kayıtlar 100 bayt ise bloğa tam otururlar. Şemadaki kayıt boyu 95 bayt olsaydı son kayıt bloğa tam sığmazdı. Kaydın bir kısmının bir bloğa, bir kısmının diğer bloğa yazılmasına izin verilmez; sığmıyorsa bloğun sonu bir miktar boş kalır.

(Ara adım eklendi.) 95 baytlık kayıtlarda bir bloğa $\lfloor 8000 / 95 \rfloor = 84$ kayıt sığar; $84 \cdot 95 = 7980$ bayt kullanılır, 20 bayt boş kalır. 100 baytlık kayıtlarda $8000 / 100 = 80$ kayıt tam oturur.

> **Ek bilgi (derste anlatılmadı):** Kayıtların blokları aşmasına izin veren düzene "spanned", izin vermeyen düzene "unspanned" organizasyon denir. Altyazıda bu terim "Spanik" diye bozulmuş görünüyor.

### 3.3 Silme seçenekleri

Bu en basit veri yapısıdır: sıralama, ikili arama, B+ ağacı ya da hashing yoktur. Yine de ekleme, silme ve arama yapılacaktır. Slayttaki $i$. kaydı silme seçenekleri şunlardır (ekrandan, 00:40:00):

- $i+1, \ldots, n$ kayıtlarını $i, \ldots, n-1$ konumlarına taşımak, yani silinenden sonraki bütün kayıtları geri kaydırmak.
- $n$. (son) kaydı $i$. konuma taşımak.
- Kayıtları taşımamak, bütün boş kayıtları bir boş listede (free list) bağlamak.

Hoca örnek olarak 3. kaydın silinmesini düşündü. Birinci strateji orası boş kalmasın diye bütün kayıtları geri kaydırır. İkinci strateji son kaydı (örnekte 11. kaydı) silinen 3. kaydın yerine getirir. Üçüncü stratejide silinen kayıtlar boş bırakılır ve yeni gelen kayıtlar bağlı listede dolaşılarak boş yerlere konur.

Bu küçük şekil bir prototiptir; gerçekte dosyanın gigabaytlarca olduğu ve milyonlarca kayıt içerdiği düşünülmelidir. O zaman her strateji performansı çok etkiler. Bütün kayıtları kaydırmak bellekte basit görünür ama kabul edilemez, çünkü her adım disk G/Ç'si gerektirir: veri diskten belleğe getirilir, değiştirilir ve diske geri yazılır.

> **Hocanın vurgusu:** Bunu görmek çok önemlidir: buradaki bütün algoritmalar disk G/Ç'sini optimize edecek şekilde düzenlenir. Bellekte basit görünen kaydırma, diskteki büyük veri için kabul edilemez.

İkinci strateji daha az düzenleme gerektirir ama dosyanın başka bir yerine gidip oradaki kaydı alıp buraya yazmak da masraflı bir işlemdir. Üçüncü strateji en makul olanıdır. Bir kayıt silindiğinde diğer boş alanlara hiç dokunulmaz. Dosyanın başındaki başlık (header) dosyayla ilgili bilgileri, bu arada ilk boş kaydın yerini tutar; her boş kayıt bir sonrakini gösterir. Yeni gelen kayıt ilk boş alana yerleşir; boş alan yoksa dosyanın sonuna eklenir (append). Böylece hem ekleme hem silme basitleşir; bu düzen disk G/Ç'sini en aza indiren (disk IO efficient) bir organizasyondur. Slayttaki şekilde record 1, record 4 ve record 6 silinmiş, başlıktan başlayarak birbirine bağlanmıştır; son boş kayıt listenin sonunu gösterir (ekrandan, 00:40:00).

Hoca bu basit örnekten şu sonucu çıkardı: dosyaların organizasyonu sistemin verimi için çok önemlidir.

## 4. Değişken Uzunluklu Kayıtlar ve Büyük Nesneler

Değişken uzunluklu kayıtlar örneğin `VARCHAR` tipinden doğar. Şemada `VARCHAR(20)` denirse bazı değerler 8 bayt, bazıları 18 bayt olabilir. Kayıt içindeki niteliklere erişebilmek için bunların ayrı bir düzenle tutulması gerekir. Sayfa içinde değişken uzunluklu kayıtların düzeni için yuvalı sayfa yapısı (slotted page structure) kullanılır; bu da sayfa içindeki kayıtlara kolay erişimi sağlar.

Hoca bu konunun ayrıntısına girmedi; ayrıntıların veritabanı sistem gerçekleme dersinin konusu olduğunu, bu derste ana fikri verip B+ ağacına yetişmek istediğini söyledi. Sonuç olarak değişken uzunluklu kayıtların organizasyonu daha karmaşıktır.

Veri tipleri tarih ya da tamsayı gibi bilinen yerleşik tipler değil de büyük ikili nesneler (binary large object, BLOB) ya da büyük karakter nesneleri (character large object, CLOB) ise başka düzenlemeler gerekir. Bir resim ya da uzun bir metin normal bir veri tipi değildir ve tabloda tutulursa tabloya erişimi verimsiz kılar. Bu yüzden büyük nesne ayrı bir alanda, optimize bir şekilde saklanır. PostgreSQL'de bu yapıya TOAST denir.

> **Ek bilgi (derste anlatılmadı):** TOAST, PostgreSQL'in "The Oversized-Attribute Storage Technique" adlı mekanizmasıdır: büyük nitelik değerleri sıkıştırılır ve gerekirse ayrı bir TOAST tablosunda parçalar halinde tutulur, ana tablodaki satırda yalnız bir başvuru kalır.

## 5. Dosya Tipleri

Slaytta beş dosya tipi vardır (ekrandan, 00:45:00). Hoca farklı kaynaklarda farklı listeler görülebileceğini ama bu kitaptaki terminolojinin yaygın olanı olduğunu söyledi:

- **Heap:** Kayıt dosyada boş yer olan her yere konabilir. Önceki bölümdeki dosyalar heap dosyasıydı. Kayıtlar hiçbir sıralama olmadan saklanır.
- **Sıralı (sequential):** Kayıtlar her kaydın arama anahtarı (search key) değerine göre sıralı saklanır. Aramayı kolaylaştıran bir niteliğe göre sıralanmış dosyaya sıralı dosya denir.
- **Çok tablolu kümeleme (multitable clustering):** Birkaç farklı ilişkinin kayıtları aynı dosyada saklanabilir. Motivasyon, ilişkili kayıtları aynı blokta tutarak G/Ç'yi en aza indirmektir.
- **B+ ağacı dosya organizasyonu:** Ekleme ve silmelerde bile sıralı saklama sağlar. Ayrıntısı Bölüm 14'tedir.
- **Hashing:** Arama anahtarı üzerinde bir hash fonksiyonu hesaplanır; sonuç kaydın dosyanın hangi bloğuna konacağını belirler. Ayrıntısı Bölüm 14'tedir.

Hoca B+ ağacını sistemin olmazsa olmaz veri yapısı olarak tanıttı: SQL ya da NoSQL, günümüzdeki bütün veritabanlarında B+ ağacı ya da türevleri vardır. NoSQL veritabanlarında log-structured merge tree gibi farklı adlar görülebileceğini ama altyapıda yine B+ ağacının bulunduğunu söyledi.

> **Ders sonrası not:** LSM ağacı (log-structured merge tree) büyük olasılıkla B+ ağacının bir türevi değil, yazmaya göre optimize edilmiş ayrı bir yapıdır; ortak noktaları anahtarları sıralı tutmalarıdır. Kitabın Bölüm 14 sunusunda da "Write-optimized indices (LSM)" ayrı bir başlıktır (ekrandan, 01:15:00).

B+ ağacı sıralama esaslı bir yapıdır; hashing ise sıralama değil dağıtma esaslıdır. Hashing'de kayıtlar bir hash fonksiyonuyla sepetlere dağıtılır; ararken de aynı hash fonksiyonuyla o sepete gidilip kayıt orada bulunur. Sıralı dosya da sıralama esaslıdır, ama kayıt eklenip silinirken sırayı korumak çok masraflıdır. B+ ağacı ise sıralama esaslı ve dengeli bir ağaçtır: kökten yapraklara bütün yollar aynı uzunluktadır. Ağacın yüksekliği 3 ise bütün kayıtlara 3 adımda erişilir ve yeni eklemelerle ağaç her zaman dengeli kalır; hocanın "adaptif" derken kastettiği budur. Hoca bunu ikili arama ağacıyla karşılaştırdı: ikili arama ağacında kayıtlar bir tarafa yığılırsa ağacı dengelemek için AVL ağacı gibi ek teknikler gerekir. B+ ağacı ağacı her zaman dengeli tutan bir organizasyondur. Hashing de ikinci planda olsa B+ ağacına alternatif bir yapıdır.

## 6. Heap ve Sıralı Dosyalar

### 6.1 Heap dosyası

Slayta göre heap dosyasında kayıtlar dosyada boş yer olan her yere konabilir, yerleştirildikten sonra genelde taşınmaz ve dosya içinde boş yeri verimli bulabilmek önemlidir. Sıralama tarzı bir düzen olmasa da ekleme ve çıkarmalarda yeni kayıtların boş alanlara konabilmesi için bir organizasyon gerekir. Bu, serbest alan haritasıyla (free space map) yapılır: hangi blokta ne kadar boş alan olduğunu, yeni kaydın bir bloğa sığıp sığmayacağını gösteren bir harita bilgisidir. Önceki örnekte boş alanlar bağlı listeyle izlenmişti; serbest alan haritası daha gerçekçi ve yaygın olan yapıdır.

### 6.2 Sıralı dosya ve ikili arama

Sıralı dosyada dosyanın göre sıralandığı niteliğe arama anahtarı denir, çünkü o nitelikte arama çok kolaydır: dosya sıralı ve kayıtlar sabit uzunluklu ise ikili arama (binary search) yapılabilir. İkili arama logaritmik karmaşıklıkta olduğu için hızı çok artırır.

Hocanın örneği (ara adımlar hocanın anlatımından):

- Verilen: 1024 kayıt.
- Doğrusal arama (teker teker bakarak): ortalama 512. adımda, en kötü durumda 1024. adımda bulunur.
- İkili arama (veri sıralıysa): $\log_2 1024 = 10$ adımda bulunur.

Bu yüzden veritabanı sistemlerinde kullanılan algoritmaların başında ikili arama gelir; disk için optimize edilmiş hali B+ ağacıdır. Slayttaki sıralı dosya ID'ye göre sıralıdır ve her kayıt bir sonrakini gösteren bir pointer taşır (ekrandan, 00:55:00). `SELECT name FROM instructor WHERE ID = 20000` gibi bir sorguda, `instructor` dosyası ID'ye göre sıralı bir dosya ise arka planda ikili arama yapılabilir.

### 6.3 Ekleme ve silme sorunu

Sıralı dosya ekleme ve silmede sorunludur. Yeni kayıt sırayı koruyacak şekilde araya sokulmak istenirse birçok kaydın kaydırılması gerekir; bu, sununun başındaki kabul edilemez kaydırma durumudur. Alternatif olarak taşma (overflow) kullanılır: ID'si 32222 olan bir kayıt geldiğinde yeri belli bir kaydın arkasıdır; kayıt başka bir yere (taşma bloğuna) yazılır, önceki kaydın pointer'ı ona, onun pointer'ı da kaldığı yerden devam edecek kayda bağlanır. Dosya mantıksal olarak yine sıralıdır ama fiziksel olarak değildir. Fiziksel sırayı korumak mümkün değil ya da çok masraflıdır; yapı adaptif değildir.

Slayta göre sırayı geri getirmek için dosyanın zaman zaman yeniden düzenlenmesi (reorganize) gerekir. Hoca bunun örneğin gece 2'de, kimsenin kullanmadığı bir saatte yapılabileceğini söyledi.

Sıralı dosya ikili arama açısından caziptir, ama uyarlanabilir olmadığı için çok yaygın kullanılan bir dosya tipi değildir. Hocaya göre veritabanlarında veri dosyası hiçbir zaman böyle sıralı tutulmaz: örneğin PostgreSQL'de heap dosyaları ve onların üzerinde indeks dosyaları vardır. Veri dosyaları sıralı değildir, indeks dosyaları sıralıdır. Sebebi ekleme ve silmelerle sıralılığın korunmasının masraflı olmasıdır.

## 7. Çok Tablolu Kümeleme

Diğer bir organizasyon birden çok tablonun aynı dosyada yer almasıdır. Hoca bunun Oracle tarzı bir yaklaşım olduğunu, PostgreSQL'de sistem seviyesinde görmediğini, orada her tablonun ayrı bir dosyada tutulduğunu söyledi.

Fikir açıktır: farklı tablolar aynı dosyada tutulursa bu iki tablo üzerindeki join işlemi çok verimli olur, çünkü iki ayrı dosya açmak gerekmez. Slayttaki örnek (ekrandan, 01:00:00):

`department` tablosu:

| dept_name | building | budget |
|---|---|---|
| Comp. Sci. | Taylor | 100000 |
| Physics | Watson | 70000 |

`instructor` tablosu:

| ID | name | dept_name | salary |
|---|---|---|---|
| 10101 | Srinivasan | Comp. Sci. | 65000 |
| 33456 | Gold | Physics | 87000 |
| 45565 | Katz | Comp. Sci. | 75000 |
| 83821 | Brandt | Comp. Sci. | 92000 |

İkisinin çok tablolu kümelenmesi (tek dosya):

```text
Comp. Sci. | Taylor     | 100000
10101      | Srinivasan | Comp. Sci. | 65000
45565      | Katz       | Comp. Sci. | 75000
83821      | Brandt     | Comp. Sci. | 92000
Physics    | Watson     | 70000
33456      | Gold       | Physics    | 87000
```

Her bölümdeki hocaları ya da hoca sayısını soran bir sorgu için veri hazırdır. Aksi takdirde `FROM` içinde `department, instructor` yazılır, `WHERE` içinde join koşulu verilir ve sorgu çalışırken masraflı join algoritmaları devreye girer. Bu iki tablo üzerinde sorgulama çok yaygınsa sistem arka planda iki tabloyu aynı dosyada saklayabilir.

Dezavantajı tek tablo sorgularıdır. Yalnız `department` tablosu tek dosyada olsaydı Comp. Sci. ve Physics kayıtları yan yana olurdu; şimdi araya hocalar girdiği için birbirinden uzaklaşmışlardır. Join için avantaj, tek tablo sorguları için dezavantaj vardır.

B+ ağacı dosyaları Bölüm 14 sunusunda ele alınacaktı.

## 8. Bölümleme

Dosya organizasyonunda önemli bir kavram bölümlemedir (partitioning): parçalara ayırma. Dosya büyüdükçe, organizasyonu ne kadar verimli olursa olsun, büyüklükten kaynaklanan bir verim kaybı olur. Oysa dosyanın tamamı sorgulanmaz; en çok sorgulanan kısımları yakalayabilmek için parçalama fikri doğar.

Slayttaki örnek (ekrandan, 01:05:00): banka işlemleri gibi bir `transaction` ilişkisi `transaction_2018`, `transaction_2019` gibi daha küçük ilişkilere bölünür. `transaction` üzerine yazılan sorgular bütün parçalara erişmek zorundadır; ancak sorgu `year = 2019` gibi bir seçim içeriyorsa yalnız bir parça gerekir. Hoca sorguların çoğunlukla yakın geçmişe yöneldiğini, on ya da beş yıl önceki verinin pek sorgulanmadığını, bu yüzden yalnız son yılın tablosu üzerinde çalışılabileceğini anlattı. Slayta göre bölümleme serbest alan yönetimi gibi bazı işlemlerin maliyetini de düşürür ve farklı parçaların farklı aygıtlarda saklanmasına izin verir: örneğin bu yılın işlemleri SSD'de, eski yıllarınki manyetik diskte.

Bu örnek satır esaslı, yani yatay (horizontal) bölümlemedir: bir tarih niteliğine göre 2018 tarihli kayıtlar bir dosyada, 2019 tarihliler başka bir dosyada tutulur. Bölümleme dikey (vertical) de olabilir: 20 niteliği olan bir tablo 3-4'er niteliklik gruplara ayrılıp gruplar farklı dosyalarda tutulabilir. Dikey bölümlemenin en uç noktası her niteliğin ayrı bir dosyada tutulduğu sütun esaslı saklamadır; hocaya göre bu alanda yaygınlaşan ilk sütun deposu MonetDB'dir.

Bölümlemenin önemli bir avantajı indekslerdir: kocaman bir dosya üzerindeki tek bir indeks yerine küçük dosyalar üzerindeki indeksler daha elverişlidir. Hoca 1 GB'lık bir dosya üzerindeki B+ ağacının 4-5 yüksekliğinde olacağını, aynı veri 100 MB'lık dosyalara bölünürse her küçük dosyanın daha küçük bir organizasyonla daha verimli olacağını söyledi.

## 9. Veri Sözlüğü

Şimdiye kadar anlatılanlar veri dosyalarıydı. Üst veri (metadata), yani sistem kataloğu dosyaları da benzer şekilde veri tutar; bunlar veri hakkında veridir. Türkçede veri sözlüğü, İngilizcede metadata ya da data catalog denir. İçerikleri:

- İlişkilerin (tabloların) adları, her ilişkinin nitelik sayısı.
- Her ilişkinin nitelikleri ve onlarla ilgili bilgiler.
- İstatistiksel ve tanımlayıcı veriler (statistical and descriptive data).
- Veri dosyalarının türü (sıralı, hash, B+ ağacı gibi) ve fiziksel konumları.
- İndeks bilgileri, tanımlı view'lar, kullanıcılarla ilgili bilgiler.

Veritabanında birçok tablo, hatta birçok veritabanı olabileceği için bu bilgiler de büyür; veri sözlüğü kendi başına bir "üst veritabanı" olur ve onun da organizasyonu gerekir. Slaytta bunun ilişkisel bir gösterimi (relation metadata, attribute metadata gibi tablolar) vardı.

## 10. Tampon Yönetimi

Hoca bölümün bazı kısımlarını, dersin kapsamını aşacak kadar fiziksel oldukları için atladı; tampon değiştirme algoritmalarının ayrıntısına girmedi ama tampondan kısaca bahsetti.

Slayta göre bloklar (tipik olarak 4 KB) hem saklama tahsisinin hem veri aktarımının birimidir (ekrandan, 01:10:00). Veritabanı sistemi disk ile bellek arasındaki blok aktarımlarının sayısını en aza indirmeye çalışır; bunun yolu olabildiğince çok bloğu ana bellekte tutmaktır. Tampon (buffer), ana belleğin disk bloklarının kopyalarını saklamaya ayrılmış kısmıdır. Tampon yöneticisi (buffer manager) ana bellekte tampon alanı tahsis etmekten sorumlu alt sistemdir. Slayttaki şemada bellekteki tampon, disk ve "Buffer Manager - Hash Table" kutusu vardır.

Diskteki tablo dosyaları belleğe sayfa sayfa alınır ve tamponlarda tutulur. Tampon yöneticisi genelde bir hash tablosuyla düzenlenir: şu anda tampon havuzunda hangi dosyanın hangi sayfası var, nerede, havuzda yer var mı? Tampon havuzu ana bellekte veritabanına ayrılan alandır. Hoca PostgreSQL'de bunun varsayılan olarak 2 GB olduğunu söyledi; bu durumda havuzda $2\ \text{GB} / 8\ \text{KB}$ sayfa yeri olur. Her sayfa havuzda bir yere yerleşir, veri orada işlenir, değiştiyse diske geri yazılır.

> **Ders sonrası not:** Hoca PostgreSQL'in tampon havuzunun varsayılan olarak 2 GB olduğunu söyledi; PostgreSQL'de bu ayar `shared_buffers` parametresidir ve varsayılan değeri büyük olasılıkla 128 MB'dır. Örnek hesap için 2 GB alınırsa $2 \cdot 1024^3 / (8 \cdot 1024) = 262.144$ sayfa yeri olur (ara adım eklendi).

Donanım derslerinden bilinen bellek hiyerarşisindeki önbellek (cache) ve tampon fikri burada da karşımıza çıkar. Yakın geçmişte erişilen bir sayfaya yakın gelecekte yeniden erişilme olasılığı yüksektir; buna zamansal yerellik (temporal locality) denir. On gün önce erişilen veriye yakında erişilme olasılığı küçük, on saniye önce erişilene erişilme olasılığı yüksektir; bu yüzden o sayfa tamponda tutulmalıdır. Tampon yöneticisinin algoritmaları havuzu diske gitmeyi en aza indirecek şekilde yönetir: hangi sayfalar bellekte yakalanabilir? Bunun için LRU (least recently used) gibi politikalar vardır. <!-- BELİRSİZ: Altyazıda "Most efficient" diye geçen ikinci politika büyük olasılıkla MRU (most recently used) idi. --> Bu bir işletim sistemi kavramıdır ama veritabanı kaynağı verimli kullanmak için bunu kendisi yönetir. Hoca ayrıntı için kitaba yönlendirdi.

## 11. Sütun Esaslı Saklama

Dikey bölümlemenin en uç noktası her niteliği ayrı bir dosyada saklamaktır; sütun esaslı depolar (column-oriented store) bu fikirle ortaya çıktı. Bunlar daha çok OLAP ve veri ambarı (data warehouse) tarzı, istatistiksel raporlama yapan veritabanlarında kullanılır. Böyle veritabanlarında bir nitelik üzerinde ortalama, sayım gibi işlemler yapan, `GROUP BY` ve kümeleme fonksiyonları içeren karmaşık sorgular çalışır; bunlara OLAP veritabanları denir.

Hocanın örneği: `instructor` tablosundaki hocaların ortalama maaşını bulan sorgu yalnız maaş bilgisiyle ilgilenir. Satır esaslı saklamada bütün kayıtlara erişilir; sütun esaslı saklamada yalnız `salary` dosyası okunur. Ayrıca bir niteliğin bütün değerleri bitişik ve homojen olduğu için sıkıştırma çok daha başarılı olur.

Diğer tarafta işlemsel (transactional) veritabanları, yani OLTP (Online Transaction Processing) veritabanları vardır. Bunlarda bir kayda erişip o kaydın farklı niteliklerine erişme tarzı yaygındır. Sütun esaslı saklama bunlara uygun değildir, çünkü her nitelik için başka bir dosyaya gitmek gerekir.

## 12. İndeks Temel Kavramları

Hoca ardından "Chapter 14: Indexing" sunusunu açtı (ekrandan, 01:15:00). Sununun ana hatları: temel kavramlar, sıralı indeksler (B+ ağacı ve B ağacı indeks dosyaları), hashing, yazmaya göre optimize edilmiş indeksler (LSM) ve uzay-zaman indeksleme.

### 12.1 İndeks fikri

İndeks, herhangi bir kitabın sonundaki dizinle aynı anlamdadır. Dizin sıralıdır ve çok az bilgiyle istenen noktaya doğrudan gidilir. Bu sıralılık dizin içinde ikili arama yapmaya imkân verir. Dizindeki girdiye bakıldığında aranan şey (arama anahtarı) hangi sayfadaysa oraya doğrudan gidilir. Dosyalar üzerindeki indekslerde de aynı anlam vardır.

Bir indeks dosyasındaki girdiler (index entry) `search-key | pointer` ikililerinden oluşur. Dosyada hangi nitelik üzerinde indeks kurulacaksa o niteliğin değerleri alınır, sıralı saklanır ve her değerin yanına o değeri içeren kayda bir pointer konur. Böylece ana dosyaya erişim çok hızlanır. İndeks dosyası tipik olarak ana dosyadan çok küçüktür ve sıralıdır.

Slayttaki bir örnekte `dept_name` üzerinde bir indeks vardır: bölüm adları sıralanmış ve her biri o bölümü içeren kayda pointer'la bağlanmıştır (Biology şu kayıtta, Comp. Sci. şu kayıtta gibi). Hoca bunun yerine dosyanın kendisini `dept_name`'e göre sıralamanın ne demek olacağını sordu: o zaman organizasyon yalnız `dept_name` için olurdu; `name` üzerinde arama için dosyanın bir de `name`'e göre sıralı bir kopyası gerekirdi. Bu çok verimsiz olur ve çok veri tekrarı yaratır. İndeksle ana dosya tek kalır, yalnız aranan nitelik indekste tekrar eder.

İki tür indeks vardır: sıralı indeksler (ordered indices; B+ ağacı) ve hash indeksleri. Hash indekslerinde girdiler bir hash fonksiyonuna göre dağıtılır.

### 12.2 İndeks değerlendirme ölçütleri

Slayttaki ölçütler şunlardır (ekrandan, 01:20:00):

- Verimli desteklenen erişim türleri: belirli bir nitelik değerine sahip kayıtlar; nitelik değeri belirli bir aralığa düşen kayıtlar.
- Erişim süresi (access time).
- Ekleme süresi (insertion time).
- Silme süresi (deletion time).
- Yer maliyeti (space overhead).

Erişim süresi için slaytta bir örnek vardı; bu örnek "Örnek Sorular" bölümünde adım adım çözüldü. Ana fikir, tek bir sorguda 1 saniye ile 10 milisaniye arasındaki farkın kullanıcı tarafından pek fark edilmemesi, ama gerçekçi bir yük altında belirleyici olmasıdır.

### 12.3 İndeksle ve indekssiz arama

Hoca örnek tablo üzerinde arama sayısını karşılaştırdı. `SELECT ... FROM instructor WHERE name = ...` sorgusunda arama `name` üzerindedir; `name` üzerinde bir indeksin anlamı vardır. `WHERE ID = ...` olsaydı ID üzerinde bir indeksin anlamı olurdu.

İndeks yoksa `name` üzerinde arama için dosyada bir yapı olmadığından sıralı tarama (sequential scan) yapılır. Dosyanın her sayfasında 3 kayıt olsun. Birinci sayfa belleğe alınır, kayıtların koşulu sağlayıp sağlamadığına işlemci bakar; sonra ikinci, üçüncü, dördüncü sayfa. 12 kayıtta bu 4 disk G/Ç'si demektir (örneğin "Crick" kaydını bulmak için).

ID üzerinde bir indeks olsun. İndeksin şeması (yalnız ID ve pointer) daha küçük olduğu için bir sayfaya artık 5 girdi sığar; hoca indeksin iki sayfaya, belki bir sayfaya sığdığını varsaydı. `WHERE ID = 76766` sorgusunda indeks bir sayfaya sığıyorsa 1 G/Ç ile indekste girdi bulunur, 1 G/Ç ile de veri sayfasından kayda (Crick) erişilir: toplam 2 disk G/Ç'si. İndeks olmasaydı 4 G/Ç gerekirdi.

> **Ders sonrası not:** Sayfa başına 5 girdiyle 12 girdilik indeks $\lceil 12/5 \rceil = 3$ sayfa tutar; hocanın "bir sayfaya sığıyordur" varsayımı hesabı basitleştirmek içindir (ara adım eklendi).

Hoca bu kadar az veride farkın küçük göründüğünü, ama büyük veride indeks yapılarının logaritmik ve çok hızlı bir şekilde optimize edilmiş ağaçlar olduğu için erişime çok önemli katkı sağladığını vurguladı.

## 13. Yoğun, Seyrek, Birincil ve İkincil İndeks

### 13.1 Yoğun indeks

Slayta göre yoğun indekste (dense index) dosyadaki her "farklı" arama anahtarı değeri için bir indeks girdisi bulunur (ekrandan, 01:25:00). Slayttaki örnek `instructor` ilişkisinin ID niteliği üzerindeki indekstir: 10101'den 98345'e kadar 12 ID sıralı olarak indekste yer alır ve her biri aynı ID'li kayda bağlıdır. Ana dosya da ID'ye göre sıralı olduğu için bütün pointer'lar paralel gider. Hoca, değerlerin hepsi değil, bütün farklı değerlerin indekste olmasının yoğunluk tanımı olduğunu özellikle düzeltti.

Benzer şekilde slaytta `dept_name` üzerinde bir indeks ve `salary` üzerinde ikincil bir indeks de vardır. Maaş indeksinde 40000 değeri o maaşı içeren kayda (Mozart), 75000 değeri o maaşı içeren kayda (Katz) bağlıdır. İndeks küçük ve sıralı olduğu için ikili aramayla örneğin 60000 maaşlı kaydın yeri doğrudan bulunur. Ana dosya ID'ye göre sıralıdır, maaşa göre sıralı değildir; bu yüzden ID'ye göre sıralılık maaş aramasına fayda sağlamaz, ancak maaş üzerindeki bir indeks bunu sağlar.

### 13.2 Kümeleyen indeks ve seyrek indeks

Ana dosya da indeksin arama anahtarına göre sıralıysa indekse kümeleyen indeks (clustered index) denir. Dosya arama anahtarına göre sıralıysa indekste daha az veriyle erişim sağlanabilir: her bloğun başındaki değer (örneğin 10101, sonraki bloğun ilk değeri ve böyle devam) indekste saklanır. 20000 aranıyorsa indeks onun hangi bloğun bölgesinde olabileceğini gösterir. Her değer için girdi gerekmez; daha küçük bir indeksle daha büyük bir dosya düzenlenmiş olur. Bu seyrek indekstir (sparse index).

Yoğun indeksin üstünlüğü lookup (var mı yok mu, existence) sorgularıdır. Seyrek indekste bir değerin var olup olmadığını anlamak için ana dosyaya ayrıca gidip bakmak, yani ayrı bir disk G/Ç'si gerekir. Yoğun indekste örneğin 12121 değerinin dosyada olup olmadığı dosyaya hiç gitmeden indekste görülür. Yoğun indeks biraz daha fazla yer kaplar ama lookup sorgularında daha elverişlidir.

### 13.3 Birincil ve ikincil indeks

Kümeleyen indeks ile birincil indeks (primary index) aynı anlamdadır. Hoca bunun birincil anahtarla (primary key) ilgisi olmadığını vurguladı; genelde arama anahtarı birincil anahtar olur ama bu ayrı bir konudur. Birincil indeksin tanımı, ana dosyanın da indeksteki gibi arama anahtarına göre sıralı olmasıdır.

İkincil indekste (secondary index) ana dosya arama anahtarına göre sıralı değildir. Slayttaki örnek `instructor` tablosunun `salary` niteliği üzerindeki ikincil indekstir (ekrandan, 01:40:00): indeksteki 40000, 60000, 62000, 65000, 72000, 75000, 80000, 87000, 90000, 92000, 95000 değerlerinin her biri, o maaşa sahip bütün gerçek kayıtlara pointer'lar içeren bir sepete (bucket) gider. Slayta göre ikincil indeksler yoğun olmak zorundadır.

Birincil indeksin aralık sorgularında avantajı vardır. ID'si 30000 ile 80000 arasındaki kayıtlar isteniyorsa indekste aralığın alt sınırı bulunur, ana dosyaya gidilir ve oradan sonraki kayıtlar zaten bitişiktir (contiguous). Aynı sorgu ikincil indeksle yapılırsa durum farklıdır: maaşı 60000 ile 80000 arasındaki hocaları bulmak için indekste 60000 bulunur ama bu değerler ana dosyada bir arada değildir; dosyanın farklı farklı yerlerine gitmek gerekir. Buna rastgele erişim (random access) denir. Büyük bir dosyada oraya buraya gitmek pahalıdır; kümeleyen indekste ise bir kez gidildikten sonra hiç rastgele erişim gerekmez.

Kümeleyen indeks daha kıymetlidir ama dosya yalnız bir niteliğe göre sıralı olabileceği için bir dosyada yalnız bir tane olabilir. İkincil indeks ise her nitelik üzerinde kurulabilir.

## 14. İndeksin Maliyeti

Ana dosyaya kayıt eklendiğinde, silindiğinde ya da bir nitelik güncellendiğinde, o nitelik üzerinde indeks varsa indeks de güncellenmelidir. Bu indeks bakımı (index maintenance) sistem için ayrı bir yüktür.

Hoca indekslerin erişimde olmazsa olmaz olmakla birlikte iki dezavantajı olduğunu söyledi:

- Yer kaplarlar.
- Veri tekrarı yaratırlar: nitelik başka bir dosyada tekrar eder. Veri tekrarı tutarlılığı (consistency) tehdit eder, çünkü dosyadaki her değişikliğin indekse de yansıtılması gerekir ve bu anında olmadığı için sisteme yük getirir.

Bu yüzden bir dosyada ihtiyaç dışında birçok nitelik üzerinde indeks kurulmaz. Çok güncelleme alan bir tabloda indeksten biraz uzak durmak gerekir, çünkü her güncelleme indeks güncellemesi yüzünden pahalılaşır. Tablo çok sorgulanıyor ve nadiren güncelleniyorsa bol bol indeks kurulabilir; bu sistemin genel verimini pek tehdit etmez.

## 15. Çok Seviyeli İndeks ve B+ Ağacı

### 15.1 Çok seviyeli indeks

İndeks sıralı olduğu için üzerinde logaritmik arama yapılabilir. Ama indeks dosyası da büyüyünce bu arama da pahalı olur: 1000 sayfalık bir indeks dosyasında ikili arama yaklaşık 10 sayfa erişimi sonra aranan girdiyi bulur ($\log_2 1000 \approx 10$).

Çok seviyeli indeks (multilevel index) bunu iyileştirir. Veri blokları üzerinde bir indeks vardır; bu indeksin sayfalarının ilk değerleri alınıp bir üst seviyede bir indeks daha kurulur: indeksin indeksi. Sayfaları birbirinden ayırt eden değerler (blok başındaki ya da sonundaki değerler, fark etmez) sıralı oldukları için bir sonraki seviyede kullanılabilir. Böylece alt seviyedeki indekste ikili arama yapmak yerine daha verimli bir yapı ortaya çıkar.

### 15.2 İndeks-sıralı dosyanın sorunu

Böyle bir yapıda bir girdi silinir ya da eklenirse ve kaydırma yapılırsa birçok indeks kaydının güncellenmesi gerekebilir. Bir bloğun başındaki değer değişirse üst seviyedeki indeks değeri de değişmelidir; yeni kayıt eklenince sonraki kayıtlar aşağı kayar, onları gösteren pointer'lar da değişir. Hocaya göre çok seviyeli indeks arama için olabilecek en iyi yapıdır, ama eklemeler ve silmelerle bütün kayıtların değişmesi gerekebildiği için uyarlanabilir hale getirilmelidir; B+ ağacında yapılan budur.

Slayttaki listeye göre (ekrandan, 01:45:00):

- İndeks-sıralı dosyaların dezavantajı: dosya büyüdükçe çok sayıda taşma (overflow) bloğu oluştuğu için performans düşer; bütün dosyanın dönem dönem yeniden düzenlenmesi gerekir.
- B+ ağacı indeks dosyalarının avantajı: ekleme ve silmeler karşısında kendini küçük, yerel değişikliklerle otomatik olarak yeniden düzenler; performansı korumak için bütün dosyanın yeniden düzenlenmesi gerekmez.
- B+ ağacının (küçük) dezavantajı: ek ekleme ve silme yükü, yer maliyeti.
- Avantajlar dezavantajlardan ağır basar; B+ ağaçları yaygın olarak kullanılır.

### 15.3 B+ ağacının yapısı ve araması

B+ ağacı ekleme ve çıkarma algoritmalarıyla yüksekliğini ve dengesini kendiliğinden korur; erişim karmaşıklığı logaritmiktir. Ama logaritmanın tabanı 2 değildir, yani bu bir ikili arama değildir. Ağaçtaki her düğüm bir disk sayfasına (örneğin 8 KB) karşılık gelir ve her adımda arama alanı düğümün dallanma derecesi (fan-out) oranında küçülür. Slayttaki şekilde düğümler üç yere dallanır, ama 8000 baytlık bir sayfada gerçekçi olarak yüzlerce, belki 300-500 `search-key | pointer` ikilisi olur. Her adımda arama bölgesinin 300'de ya da 500'de birine inilir; logaritmanın tabanı fan-out kadardır. Bu yüzden B+ ağacı çok elverişlidir.

Slayttaki B+ ağacının yüksekliği 3'tür (ekrandan, 01:50:00):

```text
Kök:            [Mozart]
İç düğümler:    [Einstein | Gold]          [Srinivasan]
Yapraklar:      [Brandt | Califieri | Crick] -> [Einstein | El Said] -> [Gold | Katz | Kim]
                -> [Mozart | Singh] -> [Srinivasan | Wu]
```

Yapraklardaki her ad, `instructor` dosyasındaki ilgili kayda pointer'la bağlıdır. En üstteki düğüme kök (root), aradakilere iç düğüm (internal node), en alttakilere yaprak (leaf node) denir. Her seviyede kayıtlar sıralıdır.

Arama kuralı: aranan değer düğümdeki anahtardan küçükse sola, büyük ya da eşitse sağa gidilir. "Mozart" aranırken kökteki "Mozart"a eşit olduğu için sağa, "Srinivasan" düğümüne gidilir; "Mozart" "Srinivasan"dan küçük olduğu için sola inilir ve "Mozart | Singh" yaprağında bulunur. Bu yalnız arama anahtarını bulmaktır; asıl istenen Mozart'ın bölümü ise yapraktaki pointer'la kayda gidilir. Sorgu şudur:

```sql
SELECT dept_name FROM instructor WHERE name = 'Mozart';
```

Arka planda `name` üzerinde bir indeks varsa arama bu mekanizmayla yapılır. Bu, `name` üzerinde bir B+ ağacı indeksidir ve yalnız `name` üzerindeki aramalara fayda sağlar: logaritmik (fan-out tabanlı) olarak çok hızlı biçimde Mozart bulunur, sonra bölümüne erişilir.

> **Hocanın vurgusu:** Bu sorguda arama anahtarı `name`'dir. Arama `dept_name` üzerinde değildir; Mozart bulunduktan sonra `dept_name` zaten kayıttadır. `dept_name` üzerinde bir indeksin bu sorguya anlamı yoktur. Sorguya bakınca arama anahtarı `WHERE` içinde görülür.

Hoca bu indeksi şöyle sınıflandırdı: B+ ağacı çok seviyeli bir indekstir (kök, iç düğümler ve yapraklar). Her değeri içerdiği için yoğun bir indekstir. Dosya `name`'e göre sıralı olmadığı için ikincil bir indekstir. Özetle: sıralama esaslı, ikincil, çok seviyeli ve yoğun bir indeks; sağladığı katkı logaritmik karmaşıklıktır.

B+ ağacının düzenlenmesiyle ilgili kurallara, ekleme ve silme algoritmalarına girilmedi. Hoca bunların oldukça karmaşık olduğunu ve sistem gerçekleme dersinin esas konusu olduğunu, bu derste fikir vermenin amaçlandığını söyledi.

## 16. Hash İndeksleri

Hashing'de indeks girdileri belli bir hash fonksiyonuna göre sepetlere, yani disk sayfalarına dağıtılır. Hash fonksiyonundan beklenen, girdileri mümkün olduğunca düzgün (uniform) dağıtmasıdır; düzgün dağıtırsa taşma olmaz. İndeksteki arama anahtarı hangi kayıttaysa oraya yine pointer'la erişilir.

Slayttaki terimler (ekrandan, 01:55:00):

- Sepet (bucket): bir ya da daha çok girdi içeren saklama birimidir; tipik olarak bir disk bloğudur. Bir girdinin sepeti, arama anahtarı değerinden bir hash fonksiyonuyla bulunur. B+ ağacında düğümler nasıl birer disk sayfasıysa burada da sepetler birer disk sayfasıdır.
- Hash fonksiyonu $h$, bütün arama anahtarı değerlerinin kümesi $K$'dan bütün sepet adreslerinin kümesi $B$'ye bir fonksiyondur.
- Hash fonksiyonu girdileri bulmak için erişimde, eklemede ve silmede kullanılır.
- Farklı arama anahtarı değerli girdiler aynı sepete düşebilir; bu yüzden bir girdiyi bulmak için sepetin tamamı sırayla aranmalıdır.
- Hash indeksinde sepetler kayıtlara pointer'lı girdileri saklar. Hash dosya organizasyonunda sepetler kayıtların kendisini saklar.

Aynı ayrım B+ ağacı için de geçerlidir: B+ ağacı indeksi ya da B+ ağacı dosyası. Dosya B+ ağacı dosyası ise yapraklarda indeks girdileri değil, verinin kendisi bulunur. Hoca bu tarz organizasyonların daha çok Oracle ve MS SQL Server tarzı sistemlerde olduğunu, PostgreSQL'in ise genel olarak heap dosyaları ve B+ ağacı indeks dosyalarından oluştuğunu söyledi.

Hash ile B+ ağacının en önemli farkı, hash'in aralık sorgularında kesinlikle kullanılamamasıdır. `WHERE` içindeki yüklem maaşın 60000 ile 80000 arasında olması gibi bir aralıksa B+ ağacı kullanılmalıdır, çünkü hash'te birbirine yakın değerler aynı yerde değildir: 60000 ile 80000 arasındaki maaşlar farklı sepetlere dağılmıştır. Hash eşitlik sorgularında, yani tek bir lookup'ta kullanılır: böyle bir değer var mı ya da bu değerin başka bir niteliği nedir? Böyle durumlarda hash indeksleri yaygın olarak kullanılabilir. PostgreSQL'de ve diğer veritabanlarında B+ ağaçlarıyla birlikte hash indeksleri de vardır; hoca uyarlanabilir bir hash yapısından da söz etti. <!-- BELİRSİZ: Altyazıda "Diner hash" diye geçen yapı büyük olasılıkla dinamik (dynamic) hashing'dir. -->

> **Ek bilgi (derste anlatılmadı):** Dinamik hashing, sepet sayısını veri büyüdükçe değiştirebilen hash yöntemlerinin ortak adıdır (örneğin genişletilebilir hashing ve doğrusal hashing). Statik hashing'de sepet sayısı sabit olduğu için veri büyüyünce taşma sepetleri birikir.

## Örnek Sorular

**Soru 1** (ekrandan, 01:20:00): Bir kayıt sisteminde dosya taraması 1 saniye, indeks taraması 10 milisaniye sürsün. Aynı anda tek bir sorgu çalıştırılırsa farkın neden pek görülmeyeceğini açıklayın. Daha gerçekçi senaryoda 1000 öğrenci kayıt sistemine saatte 10'ar sorgu gönderiyor. Bir saatlik (3600 saniye) yük için dosya taramasıyla ve indeks taramasıyla toplam bekleme süresi nedir?

> **Çözüm (derste verildi):** Tek sorguda 1 saniye ile 10 milisaniye arasındaki farkı kullanıcı pek fark etmez. Yük altında: dosya taramasıyla $1000 \cdot 10 \cdot 1\ \text{s} = 10.000$ saniye; bu bir saatin 3600 saniyesini çok aşar, sistem bir saatte 1000 öğrenciye hizmet veremez ve kuyruk oluşur. İndeks taramasıyla $1000 \cdot 10 \cdot 10\ \text{ms} = 100$ saniye; bütün iş 3600 saniyenin 100 saniyesinde biter.

**Soru 2** (derste sözlü, 01:25:59): Sayfa başına 3 kayıt sığan 12 kayıtlık `instructor` dosyasında indeks olmadan bir kaydı bulmak kaç disk G/Ç'si ister? ID üzerinde, bir sayfaya sığan bir indeks varken `WHERE ID = 76766` sorgusu kaç G/Ç ister? Bu kadar küçük farkla indeks sistem için olmazsa olmaz mıdır?

> **Çözüm (derste verildi):** İndekssiz sıralı tarama $12 / 3 = 4$ sayfa, yani 4 G/Ç. İndeksle 1 G/Ç indeks sayfası, 1 G/Ç veri sayfası: 2 G/Ç. Hocanın cevabı evettir: büyük veride indeks yapıları logaritmik ve diske göre optimize edilmiş ağaçlar olduğu için erişime çok önemli katkı sağlar.

**Soru 3** (derste sözlü, 01:49:34): Slayttaki B+ ağacı `instructor` tablosunun `name` niteliği üzerinde kurulmuştur ve dosya ID'ye göre sıralıdır. Bu indeks yoğun mu seyrek mi, birincil mi ikincil mi? `SELECT dept_name FROM instructor WHERE name = 'Mozart'` sorgusunda hangi niteliğin üzerindeki indeks işe yarar?

> **Çözüm (derste verildi):** Her değeri içerdiği için yoğun; dosya `name`'e göre sıralı olmadığı için ikincil; kök, iç düğüm ve yapraklardan oluştuğu için çok seviyeli bir indekstir. Sorguda arama anahtarı `WHERE` içindeki `name`'dir; `name` üzerindeki indeks işe yarar, `dept_name` üzerindeki bir indeksin bu sorguya katkısı yoktur.

## Dersin Toparlaması

Bu derste veritabanının fiziksel katmanına giriş yapıldı. Verinin kalıcı ama yavaş diskte tutulduğu, belleğe sayfa sayfa getirildiği ve bütün fiziksel tasarımın disk G/Ç'sini en aza indirmeye göre yapıldığı görüldü. Sabit uzunluklu kayıtlarda adres hesabı ve silme seçenekleri, değişken uzunluklu kayıtlar ve büyük nesneler, beş dosya tipi (heap, sıralı, çok tablolu kümeleme, B+ ağacı, hash), bölümleme, veri sözlüğü, tampon yönetimi ve sütun esaslı saklama bu çerçevede ele alındı.

İkinci bölümde indeksin temel fikri (`search-key | pointer`), değerlendirme ölçütleri, yoğun ve seyrek indeks, kümeleyen (birincil) ve ikincil indeks, indeksin bakım maliyeti, çok seviyeli indeks ve onun uyarlanabilir hali olan B+ ağacı ile hash indeksleri anlatıldı. B+ ağacı aralık sorgularını ve sıralı erişimi desteklerken hash yalnız eşitlik sorgularına uygundur. Ekleme ve silme algoritmaları gibi ayrıntılar veritabanı sistem gerçekleme konusuna bırakıldı.
**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
