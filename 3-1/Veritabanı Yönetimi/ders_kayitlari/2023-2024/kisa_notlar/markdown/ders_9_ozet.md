# Ders 9 Çalışma Özeti

## Genel Konular

- Verinin fiziksel olarak saklanması ve erişimi
  - Ders, "Database System Concepts" (Silberschatz, Korth, Sudarshan, 7. baskı) kitabının "Chapter 13: Data Storage Structures" ve "Chapter 14: Indexing" sunularıyla işlendi (ekrandan, 00:10:00 ve 01:15:00).
  - Veritabanları veriyi kalıcı (persistent) ama yavaş olan diskte (HDD, SSD) tutar. Okuma ya da yazma için veri ana belleğe alınır, işlenir, değiştiyse diske geri yazılır. Ana bellek uçucudur, bu yüzden kalıcı saklama disktedir.
  - Bellek içi veritabanları (in-memory database) bütün veriyi ana bellekte tutabilir; geleneksel yaklaşımda veri ana belleğe sığmaz.
  - Bellekte veri yapısı ve algoritma ne ise diskte de aynı mesele vardır: dosyalar belli bir düzende tutulmalıdır ki erişim hızlı olsun. Disk esaslı veri yapıları gerekir.
- Dosya organizasyonu (ekrandan, 00:15:00)
  - Veritabanı dosyalardan, dosya kayıtlardan (record), kayıt alanlardan (field) oluşur.
  - Alt sorular: kayıtlar sabit mi değişken uzunluklu mu, dosya sıralı mı rastgele mi, tek parça mı bölünmüş mü. Bu kararlar performansı çok etkiler.
  - Satır esaslı (row-oriented) saklama: kayıtlar peş peşe dosyaya yazılır (PostgreSQL, Oracle ve geleneksel veritabanlarının çoğu). Sütun esaslı (column-oriented) saklama: her nitelik ayrı bir dosyada tutulur (MonetDB gibi, daha çok OLAP tarzı veritabanları).
  - Basit yaklaşım: kayıt boyu sabit, her dosyada tek bir tablonun kayıtları (homojen), farklı tablolar farklı dosyalarda, kayıtlar bir disk bloğundan küçük.
- Disk bloğu (disk page)
  - Ana bellek ile disk arasındaki aktarım birimidir (unit of transfer). Tek bir bayt değişse bile bütün sayfa belleğe getirilir ve geri yazılır.
  - Linux'ta sayfa tipik olarak 4 KB, PostgreSQL ve Oracle'da varsayılan 8 KB'dir. Slaytta da bloklar tipik olarak 4 KB diye geçer (ekrandan, 01:10:00).
  - Sebep: disk çok uzak ve çok yavaştır; hocaya göre disk esaslı bir işlem bellekteki aynı işlemden yaklaşık 100.000 kat yavaştır.
- Sabit uzunluklu kayıtlar (ekrandan, 00:35:00)
  - $i$. kayıt $n \cdot (i-1)$. bayttan başlar ($n$ kayıt boyu). Kayda erişim adres hesabıyla doğrudan yapılır. Değişken uzunluklu kayıtlarda bu hesap mümkün olmaz.
  - Kayıtların blok sınırını aşmasına izin verilmez: bloğa sığmayan son kayıt bir sonraki bloğa yazılır, bloğun sonu boş kalır.
  - Silme seçenekleri (ekrandan, 00:40:00): (1) sonraki bütün kayıtları geri kaydırmak, (2) son kaydı silinenin yerine taşımak, (3) kayıt taşımadan boş kayıtları başlıktan (header) başlayan bir boş listede (free list) bağlamak. Üçüncüsü disk G/Ç'sini en aza indirir.
- Değişken uzunluklu kayıtlar ve büyük nesneler
  - VARCHAR gibi tiplerde kayıt boyu değişir; nitelik erişimi için ek düzenleme gerekir. Sayfa içi düzen için yuvalı sayfa yapısı (slotted page structure) kullanılır. Ayrıntıya girilmedi.
  - Büyük ikili nesneler (BLOB) ve büyük karakter nesneleri (CLOB) ayrı bir alanda saklanır; PostgreSQL'de bunun için TOAST kullanılır.
- Dosya tipleri (ekrandan, 00:45:00)
  - Heap: kayıt boş yer olan her yere konabilir, sıralama yok.
  - Sıralı (sequential): kayıtlar arama anahtarına (search key) göre sıralı.
  - Çok tablolu kümeleme (multitable clustering): birden çok tablonun kayıtları aynı dosyada.
  - B+ ağacı dosya organizasyonu: ekleme ve silmelerde bile sıralı saklama.
  - Hashing: arama anahtarı üzerinde hesaplanan hash fonksiyonu kaydın hangi bloğa konacağını belirler.
- Heap dosyası
  - Kayıt yerleştirildikten sonra genelde taşınmaz. Boş yeri verimli bulmak gerekir; bunun için serbest alan haritası (free space map) kullanılır: hangi blokta ne kadar boş yer olduğunu tutar.
- Sıralı dosya (ekrandan, 00:55:00)
  - Sıralı ve sabit uzunluklu ise arama anahtarında ikili arama yapılabilir: 1024 kayıtta doğrusal aramada ortalama 512, en kötü 1024 adım; ikili aramada $\log_2 1024 = 10$ adım.
  - Ekleme ve silmede sırayı korumak için kaydırma gerekir; bunun yerine taşma (overflow) bloklarına pointer'la yazılır. Zamanla dosya bozulur ve dönem dönem yeniden düzenlenmesi (reorganize) gerekir. Yapı uyarlanabilir (adaptive) değildir.
  - Bu yüzden PostgreSQL'de veri dosyaları sıralı tutulmaz: heap dosyaları ve üzerlerinde sıralı indeks dosyaları vardır.
- Çok tablolu kümeleme (ekrandan, 01:00:00)
  - department ve instructor kayıtları aynı dosyada, her bölümün ardından o bölümün hocaları. Join sorguları hızlanır; tek tablo sorguları yavaşlar çünkü aynı tablonun kayıtları birbirinden uzaklaşır. Oracle tarzı bir yaklaşımdır.
- Bölümleme (partitioning) (ekrandan, 01:05:00)
  - Yatay (satır esaslı) bölümleme: transaction tablosu transaction_2018, transaction_2019 gibi yıllara bölünür. Sorgular çoğunlukla yakın geçmişe yöneldiği için yalnız ilgili parça işlenir.
  - Dikey bölümleme: nitelikler gruplara ayrılıp ayrı dosyalarda tutulur. En uç hali sütun esaslı saklamadır.
  - Küçük dosyalar üzerindeki indeksler de küçük ve verimli olur.
- Veri sözlüğü (metadata, sistem kataloğu)
  - Tablo adları, nitelik adları, istatistikler, dosyaların türü ve fiziksel konumu, indeksler, view'lar ve kullanıcı bilgileri tutulur.
- Tampon (buffer) ve tampon yöneticisi (ekrandan, 01:10:00)
  - Diskten gelen sayfalar ana bellekteki tampon havuzunda tutulur. Tampon yöneticisi genelde bir hash tablosuyla hangi dosyanın hangi sayfasının havuzda olduğunu izler.
  - Zamansal yerellik (temporal locality): yakın zamanda erişilen sayfaya yakında yine erişilmesi olasıdır. LRU gibi değiştirme politikaları kullanılır.
- Sütun esaslı saklama
  - OLAP / veri ambarı tarzı raporlama sorgularına (ortalama maaş, GROUP BY, kümeleme fonksiyonları) uygundur: yalnız gereken nitelik okunur, homojen veri iyi sıkıştırılır.
  - OLTP (Online Transaction Processing) tarzı, bir kaydın birçok niteliğine erişen sorgulara uygun değildir.
- İndeks temel kavramları (Chapter 14)
  - Kitabın sonundaki dizin gibi: sıralıdır ve az bilgiyle aranan yere doğrudan gidilir.
  - İndeks girdisi `search-key | pointer` ikilisidir. İndeks dosyası ana dosyadan çok küçüktür ve sıralıdır, bu yüzden ikili arama yapılabilir.
  - İki tür: sıralı indeksler (ordered, B+ ağacı) ve hash indeksleri.
- İndeks değerlendirme ölçütleri (ekrandan, 01:20:00)
  - Desteklenen erişim türleri (belirli değer, değer aralığı), erişim süresi, ekleme süresi, silme süresi, yer maliyeti.
- Yoğun, seyrek, birincil ve ikincil indeks (ekrandan, 01:25:00 ve 01:40:00)
  - Yoğun (dense) indeks: arama anahtarının her farklı değeri indekste yer alır. Var mı yok mu (lookup) sorusu ana dosyaya gitmeden cevaplanır.
  - Seyrek (sparse) indeks: dosya arama anahtarına göre sıralı ise yalnız her bloğun ilk değeri tutulur; daha küçüktür ama lookup için ana dosyaya da gitmek gerekir.
  - Kümeleyen (clustered) indeks = birincil (primary) indeks: ana dosya da arama anahtarına göre sıralıdır. Birincil anahtarla ilgisi yoktur (genelde öyle olsa da). Dosya tek bir sıraya göre tutulabildiği için yalnız bir tane olabilir.
  - İkincil (secondary) indeks: ana dosya bu anahtara göre sıralı değildir. Birçok nitelik üzerinde olabilir. Aralık sorgularında rastgele erişime (random access) yol açtığı için daha az verimlidir.
- İndeksin maliyeti
  - Yer kaplar ve veri tekrarı yaratır; ana dosyadaki her ekleme, silme ve güncellemenin indekse de yansıtılması gerekir (index maintenance).
  - Çok güncellenen tabloda az indeks, çok sorgulanan ve az güncellenen tabloda bol indeks.
- Çok seviyeli indeks ve B+ ağacı (ekrandan, 01:45:00 ve 01:50:00)
  - Çok seviyeli indeks: indeks sayfalarının ilk değerlerinden bir üst seviye indeks kurulur (indeksin indeksi).
  - İndeks-sıralı dosyanın dezavantajı: dosya büyüdükçe taşma blokları çoğalır ve bütün dosyanın dönem dönem yeniden düzenlenmesi gerekir.
  - B+ ağacı: çok seviyeli indeksin uyarlanabilir hali. Ekleme ve silmelerde kendini küçük, yerel değişikliklerle düzenler; dengelidir, kökten her yaprağa yol aynı uzunluktadır.
  - Her düğüm bir disk sayfasıdır. Arama karmaşıklığı logaritmiktir ama tabanı 2 değil, düğümün dallanma derecesidir (fan-out); 8 KB'lık bir sayfada yüzlerce `search-key | pointer` ikilisi olabilir.
- Hash indeksleri (ekrandan, 01:55:00)
  - Kayıtlar (indeks girdileri) hash fonksiyonuyla sepetlere (bucket) dağıtılır; bir sepet tipik olarak bir disk bloğudur. Hash fonksiyonundan beklenen düzgün (uniform) dağılımdır.
  - Hash indeksinde sepetler pointer'lı girdileri, hash dosya organizasyonunda kayıtların kendisini tutar. Aynı ayrım B+ ağacı indeksi ve B+ ağacı dosyası için de geçerlidir.
  - Hash aralık sorgularında kullanılamaz; eşitlik (lookup) sorgularında kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bütün fiziksel tasarım disk G/Ç'sini en aza indirmeye göre yapılır
  - Bellekte basit görünen bir işlem (örneğin bütün kayıtları kaydırmak) diskteki büyük veri için kabul edilemez, çünkü her adım disk G/Ç'si ister.
- B+ ağacı bütün veritabanlarında olmazsa olmazdır
  - SQL ve NoSQL bütün veritabanlarında B+ ağacı ya da türevleri vardır. Dengelidir ve uyarlanabilirdir.
- Arama anahtarı WHERE içindeki niteliktir
  - `SELECT dept_name FROM instructor WHERE name = 'Mozart'` sorgusunda arama anahtarı `name`'dir. `dept_name` üzerindeki bir indeksin bu sorguya katkısı yoktur.
- İndeksin katkısı tek sorguda değil, yük altında görülür
  - 1 saniye ile 10 milisaniye arasındaki fark tek sorguda hissedilmez; saatte binlerce sorguda belirleyici olur.
- Birincil (kümeleyen) indeks bir tane, ikincil indeks birden çok olabilir
  - Kümeleyen indeks aralık sorgularında bitişik erişim sağladığı için daha kıymetlidir.
- Hash ile B+ ağacının en önemli farkı
  - Hash aralık sorgularında kesinlikle kullanılamaz, çünkü yakın değerler farklı sepetlere düşer.

## Kısa Tekrar Notları

- Disk bloğu (sayfa) = bellek ile disk arasındaki aktarım birimi; Linux'ta tipik 4 KB, PostgreSQL ve Oracle'da varsayılan 8 KB.
- Sabit uzunluklu kayıtta $i$. kayıt $n(i-1)$. bayttan başlar.
- Silmede en iyi seçenek: kayıt taşımadan boş liste (free list).
- Dosya tipleri: heap, sıralı, çok tablolu kümeleme, B+ ağacı, hash.
- Heap: serbest alan haritası. Sıralı: ikili arama var ama ekleme/silme pahalı, taşma blokları, dönem dönem yeniden düzenleme.
- PostgreSQL: veri dosyaları heap, indeks dosyaları sıralı.
- Çok tablolu kümeleme: join hızlanır, tek tablo sorgusu yavaşlar.
- Bölümleme: yatay (yıla göre gibi) ve dikey; en uç dikey bölümleme = sütun esaslı saklama.
- Sütun esaslı saklama OLAP'a, satır esaslı saklama OLTP'ye uygundur.
- Tampon yöneticisi: hash tablosu, zamansal yerellik, LRU.
- İndeks girdisi: `search-key | pointer`. İndeks dosyası küçük ve sıralıdır.
- Yoğun indeks: her farklı değer. Seyrek indeks: blok başı değerler, dosya sıralı olmalı.
- Kümeleyen = birincil indeks (tek); ikincil indeks (çok), aralık sorgusunda rastgele erişim.
- İndeksin maliyeti: yer, veri tekrarı, bakım yükü.
- B+ ağacı: dengeli, uyarlanabilir, her düğüm bir sayfa, logaritma tabanı = fan-out.
- Hash: eşitlik sorguları için; aralık sorgusu için B+ ağacı.

## Detaylı Açıklamalar

- Disk bloğu ve aktarım birimi
  - Veritabanı tek bir baytı değiştirmek istediğinde bile o baytın bulunduğu sayfanın tamamını belleğe getirir, değişikliği yapar ve sayfanın tamamını diske geri yazar. Disk uzak ve yavaş olduğu için oraya bir kez gidilmişken bir sayfa (örneğin 8 KB) birden getirilir. Bütün fiziksel düzenlemelerin amacı bu sayfa aktarımlarının sayısını azaltmaktır.

- Sabit uzunluklu kayıtlar ve blok sınırı
  - Kayıt boyu $n$ sabit olunca $i$. kaydın adresi $n \cdot (i-1)$ ile hesaplanır ve kayda doğrudan gidilir; dosyada sıralama yoktur. Hoca 8000 baytlık bir sayfa ve 100 baytlık kayıtlarla örnek verdi: kayıtlar bloğa tam oturur. Kayıtlar 95 bayt olsaydı son kayıt bloğa tam sığmazdı; kaydın bir kısmının bir bloğa, bir kısmının diğerine yazılmasına izin verilmez, bloğun sonu boş kalır. (Ara adım eklendi: $8000 / 95$ için bloğa 84 kayıt sığar, $84 \cdot 95 = 7980$, 20 bayt boş kalır.)
  - Slayttaki örnek tablo `instructor` kayıtlarıdır (ID, ad, bölüm, maaş), 12 kayıt: record 0 ile record 11 (ekrandan, 00:35:00).

- Sabit uzunluklu dosyada silme
  - Birinci seçenek, silinen kayıttan sonraki bütün kayıtları bir geri kaydırmaktır; milyonlarca kayıtlı bir dosyada bu çok pahalıdır. İkinci seçenek, son kaydı silinen kaydın yerine taşımaktır; daha az iş gerekir ama yine dosyanın başka bir yerine gidip yazmak gerekir. Üçüncü seçenekte hiçbir kayıt taşınmaz: dosya başlığı ilk boş kaydı gösterir, her boş kayıt bir sonrakini gösterir. Yeni kayıt ilk boş yere konur, boş yer yoksa dosyanın sonuna eklenir. Hem ekleme hem silme basitleşir; disk G/Ç'si açısından en verimli seçenek budur.
  - Slayttaki örnekte record 1, record 4 ve record 6 silinmiş, başlıktan başlayarak birbirine bağlanmıştır (ekrandan, 00:40:00).

- Sıralı dosya ve ikili arama
  - Dosya bir arama anahtarına (örnekte ID) göre sıralı ve kayıtlar sabit uzunluklu ise ikili arama yapılabilir. 1024 kayıtta doğrusal arama ortalama 512, en kötü 1024 adım sürer; ikili arama 10 adımda bitirir. `SELECT name FROM instructor WHERE ID = ...` gibi bir sorgu, dosya ID'ye göre sıralıysa ikili aramayla cevaplanabilir.
  - Yeni bir kayıt (slayttaki örnekte ID'si 32222 olan kayıt) sırayı bozmadan araya sokulmak istenirse arkasındaki kayıtların kaydırılması gerekir. Bunun yerine kayıt bir taşma bloğuna yazılır ve pointer zinciriyle mantıksal sıra korunur. Fiziksel sıra bozulur, bu yüzden dosyanın kimsenin kullanmadığı saatlerde yeniden düzenlenmesi gerekir.

- Çok tablolu kümeleme
  - Slayttaki örnekte `department` (dept_name, building, budget) ve `instructor` (ID, name, dept_name, salary) tabloları tek dosyada tutulur: önce Comp. Sci. bölümünün kaydı, ardından o bölümün hocaları; sonra Physics kaydı ve hocaları (ekrandan, 01:00:00). Her bölümün hocalarını bulan join sorgusu için veri hazırdır. Buna karşılık yalnız `department` tablosunu sorgularken kayıtlar birbirinden uzaklaşmıştır.

- Bölümleme
  - Büyük bir dosyanın tamamı nadiren sorgulanır. Bir işlem (transaction) tablosu yıllara bölünürse, `year = 2019` gibi bir seçim içeren sorgu yalnız o parçaya bakar. Slayta göre bölümleme serbest alan yönetimi gibi işlemlerin maliyetini düşürür ve farklı parçaların farklı aygıtlarda (örneğin bu yılın verisi SSD'de, eski yıllar manyetik diskte) tutulmasına izin verir (ekrandan, 01:05:00). Hoca, 1 GB'lık bir dosya üzerindeki B+ ağacının 4-5 yüksekliğinde olacağını, 100 MB'lık parçalarda her parçanın daha küçük bir indeksle daha verimli olacağını söyledi.

- Sütun esaslı saklama
  - `instructor` tablosunda ortalama maaşı bulan bir sorgu yalnız `salary` niteliğine ihtiyaç duyar. Satır esaslı saklamada bütün kayıtlar okunur; sütun esaslı saklamada yalnız maaş dosyası okunur ve homojen veri iyi sıkıştırılır. OLTP tarzı bir kaydın birçok niteliğine erişen sorgularda ise her nitelik için ayrı dosyaya gitmek gerekir.

- İndeksin katkısı: sayısal örnek (ekrandan, 01:20:00)
  - Dosya taraması 1 saniye, indeks taraması 10 milisaniye sürsün. 1000 öğrenci kayıt sistemine saatte 10'ar sorgu gönderirse dosya taramasıyla toplam süre $1000 \cdot 10 \cdot 1 = 10.000$ saniyedir; bir saat ise 3600 saniyedir, sistem yetişemez. İndeksle $1000 \cdot 10 \cdot 0{,}01 = 100$ saniyedir.

- İndeksle ve indekssiz arama
  - Sayfa başına 3 kayıt sığan 12 kayıtlık `instructor` dosyasında, indeks yoksa bir ad aramak için 4 sayfanın hepsi sırayla okunur (sequential scan): 4 disk G/Ç'si. ID üzerindeki indeksin şeması küçük olduğundan bir sayfaya daha çok girdi sığar; hoca indeksin bir sayfaya sığdığını varsaydı: ID'si 76766 olan kayıt için 1 G/Ç indekse, 1 G/Ç veri sayfasına, toplam 2 G/Ç.

- B+ ağacında arama (ekrandan, 01:50:00)
  - Slayttaki ağaçta kökte "Mozart", iç düğümlerde "Einstein, Gold" ve "Srinivasan", yapraklarda "Brandt, Califieri, Crick", "Einstein, El Said", "Gold, Katz, Kim", "Mozart, Singh", "Srinivasan, Wu" vardır; yapraklar `instructor` kayıtlarını gösterir. Küçük değerler sola, büyük ya da eşit değerler sağa gider. "Mozart" aranırken kökte eşit olduğu için sağa, "Srinivasan" düğümünde daha küçük olduğu için sola gidilir ve yaprakta bulunur; pointer'la kayda gidilip bölüm adı okunur.
  - Bu indeks `name` üzerindedir; dosya `name`'e göre sıralı olmadığından ikincildir, her değeri içerdiğinden yoğundur, ayrıca çok seviyelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
