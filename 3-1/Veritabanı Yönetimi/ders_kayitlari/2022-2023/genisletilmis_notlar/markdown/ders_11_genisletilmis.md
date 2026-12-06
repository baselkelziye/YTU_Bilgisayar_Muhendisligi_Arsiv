# Ders 11 Genişletilmiş Notu: İndeksleme (Sıralı İndeksler, B+ Ağacı, Hash İndeksleri ve Çok Anahtarlı Erişim)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Giriş: Büyük Veride Erişim ve Disk Esaslı Veri Yapıları
- 2. Temel Kavramlar: Arama Anahtarı, İndeks Dosyası ve RID
- 3. İndeks Değerlendirme Ölçütleri ve İndeksin Maliyeti
- 4. Sıralı İndeksler: Kümeleyen ve İkincil İndeks
- 5. Birincil ve Yabancı Anahtarda Otomatik İndeks
- 6. Yoğun ve Seyrek İndeks
- 7. İkincil İndeks ve Aralık Sorguları
- 8. Çok Seviyeli İndeks
- 9. B+ Ağacı
- 10. B+ Ağacında Arama ve Disk G/Ç Hesabı
- 11. Seçicilik ve Veri Tekrarı
- 12. Hash İndeksleri
- 13. Çok Anahtarlı Erişim ve Bileşik İndeks
- 14. Bu Konudan Beklenenler ve EXPLAIN
- Örnek Sorular

## 1. Giriş: Büyük Veride Erişim ve Disk Esaslı Veri Yapıları

Ders, "Database System Concepts" (Silberschatz, Korth ve Sudarshan, 7. baskı) kitabının "Chapter 14: Indexing" sunusu üzerinden işlendi (ekrandan, 00:05:00). Hoca konuyu fiziksel tasarımın en önemli kavramlarından biri olarak tanıttı: Ders boyunca temel tanımlar, indeksin kullanımına dair örnekler, avantajları ve dezavantajları ele alınacaktı. İndeks, veritabanı sisteminin olmazsa olmaz bir veri yapısıdır.

Hoca, bir önceki derste "veri yığınlarına" giriş yapıldığını hatırlattı. Veri büyüdüğünde ekleme, çıkarma, arama ve güncelleme zorlaşır. Burada "büyük veri" ile kastedilen dağıtık veri değil, büyük ölçekli (large scale) veridir. Küçük tablolarda tablonun tutulduğu dosyanın sayfaları belleğe getirilip arama yapılabilir; ama dosya büyüdükçe bu arama zaman alır ve performans sorunu başlar. Bu yüzden dosyalara erişim için disk esaslı veri yapılarına ihtiyaç vardır.

Disk esaslı veri yapısı, bellekte bilinen veri yapılarının disk G/Ç'sini (disk IO) verimli kullanan hâlidir. Hoca iki örnek verdi:

- Sıralama: Bellekte çok iyi çalışan QuickSort gibi algoritmalar disk üzerinde çok kullanışsız olur. Disk üzerindeki büyük veri için birleştirme esaslı harici sıralama (external merge sort) yapılır.
- Arama: Bellekte ikili arama (binary search) yapılır. Diskte de yine ikili arama esaslı, yani logaritmik maliyetli, ama disk G/Ç'sini en aza indirecek biçimde tasarlanmış B-ağacı ve B+ ağacı kullanılır.

İndekslemede ikinci yol hash yapılarıdır (hash dosyaları, hash indeksleri). Böylece diskte aramanın iki esası vardır: B ve B+ ağaçları verinin sıralanması üzerine kurulur; hash yapıları ise sıralı değildir, kayıtları bir hash fonksiyonuyla sepetlere dağıtır.

Önceki derste dosya yapıları (sıralı dosya, yığın dosyası) ve yığın dosyalarında sayfaların ve boş alanların takibi işlenmişti. Hoca bunların büyük ölçüde sezgiye dayandığını, bu derste ise indekslerin iç organizasyonuna ve aramanın nasıl bu kadar hızlı yapıldığına bakılacağını söyledi.

## 2. Temel Kavramlar: Arama Anahtarı, İndeks Dosyası ve RID

İlişkisel modeldeki bir tabloya karşılık gelen dosya, kullanıcının gördüğü ve adı olan dosyadır. Bu dosyada çok sayıda arama yapılacağı için bazı nitelikler ya da nitelik grupları üzerinde arka planda bir ya da birden çok indeks dosyası bulunur. Veri dosyasının bir şeması olduğu gibi indeks dosyasının da bir şeması vardır (ekrandan, 00:10:00):

- Arama anahtarı (search key): Dosyada kayıt aramak için kullanılan nitelik ya da nitelik kümesi.
- İndeks dosyası, indeks girdisi (index entry) denen kayıtlardan oluşur. Her girdi şu biçimdedir:

| search-key | pointer |
|---|---|

- İndeks dosyaları genellikle asıl dosyadan çok daha küçüktür.
- İki temel indeks türü vardır: sıralı indeksler (ordered indices), yani arama anahtarlarının sıralı saklandığı indeksler, ve hash indeksleri (hash indices), yani anahtarların bir hash fonksiyonuyla sepetlere düzgün dağıtıldığı indeksler.
- Slayttaki günlük hayat örneği: kütüphanedeki yazar kataloğu.

İndeks dosyası, ana dosyada arama anahtarının aldığı bütün değerleri içerir. Her değerin yanındaki pointer, o değeri içeren kaydın ana dosyadaki yerine doğrudan gitmeyi sağlar. Pointer, kaydın ana dosyada hangi sayfada ve o sayfanın hangi slotunda olduğunu tutar. Buna RID (record ID) ya da tuple ID denir.

Hız buradan gelir: Veri dosyası çok büyük, indeks dosyası ise şeması küçük olduğu için küçüktür. İndeks dosyasının kayıtları sabit uzunluklu olabildiği için üzerinde ikili arama yapılabilir. Ana dosyanın kayıtları çoğu zaman değişken uzunluklu olduğundan orada ikili arama yapmak sorunludur: İkili arama için ortadaki elemanı bulup sonra onun yarısına gitmek gerekir; bu ancak sabit uzunluklu bir listede mümkündür. Değişken uzunluklu kayıtlarda ortadaki eleman bulunamaz.

## 3. İndeks Değerlendirme Ölçütleri ve İndeksin Maliyeti

Slaytta indeksleri değerlendirme ölçütleri şöyle sıralandı (ekrandan, 00:15:00):

- Verimli desteklenen erişim türleri, örneğin:
  - niteliği belirli bir değere eşit olan kayıtlar,
  - niteliği belirli bir değer aralığına düşen kayıtlar.
- Erişim süresi (access time)
- Ekleme süresi (insertion time)
- Silme süresi (deletion time)
- Yer maliyeti (space overhead)

Hoca ölçütlerin ana dosyaya yapılan eklemeler, silmeler ve güncellemelerle ilgili olduğunu vurguladı. Ana dosyaya bir kayıt eklendiğinde o dosya üzerindeki bütün indekslere de eklenmesi, bir kayıt silindiğinde indekslerden de çıkarılması, güncellendiğinde indekslerin de güncellenmesi gerekir. İndeks erişimde büyük hız kazandırır ve az yer kaplar; ama asıl endişe verici olan, ekleme, silme ve güncellemelerde çıkan ek yüktür.

Bu yüzden indeks oluşturma kararı, ister sistemin otomatik oluşturduğu ister yöneticinin oluşturduğu indeksler olsun, kritiktir.

> **Hocanın vurgusu:** "Madem indeks çok hız kazandırıyor, bütün tablolarda bütün niteliklere indeks oluşturalım, arkada dursun" demek çok büyük bir hata olur. Veritabanında çok sayıda güncelleme olacağı için her güncelleme bütün indekslerde de yapılmak zorunda kalır ve sistem çok yavaşlar.

İndeksler veritabanının kullanım biçimine, yani iş yüküne (sorgu profiline) göre oluşturulur. En çok hangi tablolarda ve hangi niteliklerde erişim varsa orada indeks oluşturmak lehine bir durum vardır. Aynı niteliklerde çok fazla güncelleme oluyorsa indeks oluşturmaktan biraz geri durulabilir. Daha ayrıntılı bakıldığında belli bir zaman aralığında ne kadar sorgu ve ne kadar güncelleme geldiği karşılaştırılır ve bu orana göre ince ayar (fine tuning) yapılır. İş yükü de sabit değildir; sabah ve gece farklı olabilir, haftalık dönemlerle değişebilir. Hoca, değişen ortamlara veritabanının da uyum sağlaması gerektiğini ve veritabanı yönetiminin otomatikleştirilmesinin birçok güncel çalışmanın konusu olduğunu söyledi.

Genel değerlendirme: İndeks, disk erişiminde logaritmik ve verimli bir hızlı erişim imkânı verdiği için çok cazip; ama güncellemeler yüzünden kullanımı dikkat gerektiriyor.

## 4. Sıralı İndeksler: Kümeleyen ve İkincil İndeks

Slayttaki tanımlar (ekrandan, 00:20:00):

- Sıralı indekste (ordered index) indeks girdileri arama anahtarının değerine göre sıralı saklanır.
- Kümeleyen indeks (clustering index): Sıralı bir dosyada, arama anahtarı dosyanın sırasını belirleyen indeks.
  - Birincil indeks (primary index) olarak da adlandırılır.
  - Birincil indeksin arama anahtarı genellikle, ama zorunlu olarak değil, birincil anahtardır.
- İkincil indeks (secondary index): Arama anahtarı, dosyanın sırasından farklı bir sırayı belirleyen indeks. Kümelemeyen indeks (nonclustering index) olarak da adlandırılır.
- İndeks-sıralı dosya (index-sequential file): Bir arama anahtarına göre sıralı olan ve o arama anahtarı üzerinde kümeleyen indeksi bulunan dosya.

Hoca ayrımı şöyle açıkladı: Ana dosya da arama anahtarına göre sıralıysa indeks kümeleyen indekstir; değilse ikincil indekstir. Kümeleyen indeks bir tablo için yalnız bir tane olabilir, çünkü bir dosya normal şartlarda yalnız bir arama anahtarına göre sıralı tutulabilir; birden çok niteliğe göre aynı anda sıralı olması ya da sıralı tutulmaya zorlanması garip bir durumdur.

Kümeleyen indeksin avantajı aralık sorgularındadır. Hem indeks dosyası hem ana dosya aynı arama anahtarına göre sıralı olduğu için indekste arama yapıldıktan sonra ana dosyaya bir kez gidilir ve orada sıralı duran aralığın tamamına erişilir. İkincil indekste ise aralık sorguları çok sayıda rastgele erişime yol açabilir.

Erişim türleri:

- Sıralı erişim (sequential access): Dosyanın belli, bitişik bir bölgesine erişim.
- Rastgele erişim (random access): Dosya içinde bir sayfaya, sonra başka bir sayfaya, sonra yine başka bir sayfaya erişim; erişilen yerler bitişik (contiguous) değildir.

Kümeleyen indeks sıralı erişime zemin hazırlar; ikincil indeks aralık sorgularında rastgele erişime sebep olur ve rastgele erişimler performansta ciddi gecikme getirir. Kümeleyen indeks hem kıymetli hem avantajlıdır ama yalnız bir tane oluşturulabilir. Bu yüzden sistem çoğu zaman onu birincil anahtar üzerinde otomatik oluşturur.

## 5. Birincil ve Yabancı Anahtarda Otomatik İndeks

Bir tablo oluşturulup birincil anahtar tanımlandığında sistem varsayılan olarak birincil anahtar üzerinde bir indeks oluşturur. Hoca, veritabanı sistemlerinde bir tablonun fiziksel özelliklerini (kaç sayfada tutulduğu, üzerindeki indeksler) gösteren yönetim komutları bulunduğunu, bunlara bakıldığında yeni oluşturulmuş bir tabloda birincil anahtar üzerinde bir indeks görüleceğini söyledi.

Bunun nedeni birincil anahtar kısıtıdır: Her yeni kayıt eklenirken aynı birincil anahtar değerine sahip bir kaydın daha önce var olmadığı denetlenmelidir. İndeks olmasaydı birincil anahtar ihlalini (primary key violation) tespit etmek için bütün kayıtlara bakmak gerekirdi. Bu indeks istenirse kaldırılabilir, ama varsayılan olarak sisteme hız kazandırır.

Benzer durum yabancı anahtar için de geçerlidir. Sistem yabancı anahtarda indeksi otomatik oluşturmayabilir; ama oluşturmak yararlıdır. Çünkü:

- Yabancı anahtar kısıtı, yabancı anahtar niteliğindeki her değerin işaret ettiği tablonun birincil anahtarında bulunmasını gerektirir; her eklemede bu denetlenir.
- Birincil anahtar ile yabancı anahtar arasında çoğu zaman birleştirme (join) yapılır; indeks join performansını artırır.

## 6. Yoğun ve Seyrek İndeks

Hoca bu kavramlara önceki derste kısaca değinildiğini hatırlattı.

- Yoğun indeks (dense index): Arama anahtarının her değeri indekste yer alır.
- Seyrek indeks (sparse index): Yalnız bazı değerler, pratikte her bloğun başındaki değer, indekste yer alır. Aramada bu yeterlidir.

Bir değerin ana dosyada olup olmadığını soran sorgularda (var mı yok mu, lookup) yoğun indeks daha avantajlıdır: Ana dosyaya gitmeden kaydın var olup olmadığı anlaşılır. Seyrek indekste bu ancak aranan değer bir blok başı değeriyse indeksten anlaşılır; diğer durumlarda ana dosyaya gidip blok içinde arama yapmak gerekir.

Slaytta seyrek indeks şöyle tanımlandı (ekrandan, 00:25:00):

- Seyrek indeks yalnız bazı arama anahtarı değerleri için indeks kaydı içerir.
- Yalnız kayıtlar arama anahtarına göre sıralıysa uygulanabilir.
- Arama anahtarı değeri $K$ olan kaydı bulmak için:
  - $K$'den küçük en büyük arama anahtarı değerine sahip indeks kaydı bulunur,
  - dosya, o indeks kaydının gösterdiği kayıttan başlayarak sıralı olarak taranır.

Slayttaki örnekte `instructor` dosyası `ID`'ye göre sıralıdır ve seyrek indeks `10101`, `32343`, `76766` değerlerini içerir (ekrandan, 00:25:00). Her indeks değeri bir bloğun ilk kaydını gösterir.

Her ok aralığındaki bölge bir bloğa, yani bir disk sayfasına karşılık gelir. Hoca önceki dersten disk sayfasının dosya erişimindeki yapı taşı, yani aktarım birimi (unit of transfer) olduğunu hatırlattı: Bir kayda erişildiğinde yalnız o kayıt değil, o kaydı içeren sayfanın tamamı belleğe getirilir. Sayfa boyutu 4 KB, 8 KB gibi değerlerdir. Diskte disk page ya da disk block, bellekte page ya da buffer (tampon) adını alır. B+ ağacında her düğüm, hash organizasyonunda her sepet bir disk sayfasına karşılık gelir.

## 7. İkincil İndeks ve Aralık Sorguları

Hoca slayttaki ikincil indeks örneğinde arama anahtarının `salary` olduğunu ve dosyanın maaşa göre sıralı olmadığını gösterdi. Birincil indeks olsaydı dosya arama anahtarına göre sıralı olurdu. Örneğin indeks `ID` üzerinde olsaydı hem indeks hem dosya `ID`'ye göre sıralı olacağı için bu indeks birincil indeks olurdu. `ID` muhtemelen birincil anahtardır, ama indeksin "birincil" adını alması birincil anahtar olmasından değil, dosyanın sıralılığından gelir.

`salary` üzerinde bir eşitlik (lookup) sorgusu düşünelim: Maaşı 80000 olan öğretim üyeleri aranıyor ve bu değere sahip iki kayıt var. İndeks bizi iki ayrı noktaya götürür: iki rastgele erişim. Bir aralık sorgusu yapılsaydı, örneğin maaşı 60000 ile 90000 arasında olan öğretim üyeleri arandığında, pointer'lar dosyanın birçok farklı noktasına götürürdü. İndekste arama çok hızlıdır, pointer'lar hemen elde edilir; ama dosyada birçok farklı noktaya gitmek gerekir. Bu artık sıralı erişim değildir ve rastgele erişimin getirdiği zarar ortaya çıkar.

Aynı aralık sorgusu birincil indeksle yapılsaydı ana dosyaya gelindiğinde aralıktaki kayıtların hepsi o bölgede kümeli (clustered) olarak bulunurdu; dosyanın başka bir noktasına gitmek gerekmezdi. "Kümeleyen indeks" adı buradan gelir. Bu yüzden birincil indeks hem tek tanedir hem de aramaya, özellikle aralık sorgularına katkısı çok yüksektir.

## 8. Çok Seviyeli İndeks

Ana dosyanın sayfalarının hepsi belleğe sığmadığı için arama gibi işlemler pahalıdır. Basit (tek seviyeli) indeks, belleğe sığan özet bir dosya oluşturmak için kurulur. Ama dosya daha da büyüyünce bu basit indeks de belleğe sığmaz. O zaman onun üzerine bir indeks daha, gerekirse onun üzerine bir indeks daha kurulur. Böyle katmanlı indekse çok seviyeli indeks (multilevel index) denir.

Slayttaki şekilde (ekrandan, 00:30:00) dış indeks (outer index) iç indeksin bloklarını (index block 0, index block 1, ...), iç indeks (inner index) de veri bloklarını (data block 0, data block 1, ...) gösterir.

Çok seviyeli indeks bir ağaç yapısıdır: kökü (root) ve yaprakları vardır. Bütün işlemler kökten başlar. Ekleme yapılacaksa kökten başlanıp yaprağa gidilir ve yaprağa ekleme yapılır; arama yapılacaksa yine kökten başlanır ve arama yaprakta sonlanır. Hoca bu yapının, veri ne kadar büyük olursa olsun, bugünkü şartlarda olabilecek en verimli erişimi sağladığını söyledi: Bütün sayfalar doludur ve kökten başlayarak logaritmik sayıda adımda hedefe ulaşılır.

Sorun, yapının uyarlanabilir (adaptive) olmamasıdır. Kökten başlanıp kaydın girmesi gereken sayfaya ekleme yapılır; ama sayfa (örneğin 4 KB'lık yaprak sayfası) bir süre sonra dolar. Taşma kullanılmazsa yer açmak için kayıtları aşağı doğru kaydırmak gerekir. Bu kayma, blok başındaki değerlerin değişmesine ve üst seviyelerin de güncellenmesine yol açar. Potansiyel olarak tek bir ekleme bütün kayıtların ya da bir kısmının yerini değiştirebilir.

İlk ve en basit çare taşma blokları (overflow blocks) oluşturmaktır: Yeni kayıt sayfaya sığmıyorsa bir taşma bloğuna eklenir. Ama taşmalar çoğaldıkça yapı anlamını yitirir ve dosya sıradan bir yığın dosyası gibi olur. Bu yüzden yapının ekleme ve çıkarmalarla organizasyon özelliğini kaybetmemesi, yani uyarlanabilir olması gerekir.

## 9. B+ Ağacı

### 9.1 Neden B+ Ağacı

Hoca B+ ağacını çok seviyeli indeksin uyarlanabilir hâli olarak tanıttı. Slayttaki karşılaştırma (ekrandan, 00:35:00):

- İndeks-sıralı dosyaların dezavantajı:
  - Dosya büyüdükçe çok sayıda taşma bloğu oluştuğu için performans düşer.
  - Bütün dosyanın dönemsel olarak yeniden düzenlenmesi gerekir.
- B+ ağacı indeks dosyalarının avantajı:
  - Eklemeler ve silmeler karşısında küçük, yerel değişikliklerle kendini otomatik olarak yeniden düzenler.
  - Performansı korumak için bütün dosyanın yeniden düzenlenmesi gerekmez.
- B+ ağacının (küçük) dezavantajı: ek ekleme ve silme yükü, yer maliyeti.
- B+ ağacının avantajları dezavantajlarından ağır basar; B+ ağaçları çok yaygın kullanılır.

İndeks-sıralı dosyalarda taşmalar organizasyona dahil olmadığı için taşmalar arttıkça dosyanın dönemsel olarak (örneğin her hafta ya da gece) baştan, statik biçimde yeniden düzenlenmesi gerekir. B+ ağacında bu düzenleme otomatiktir: Yeni gelen kayıtlar ister tek tek ister toplu (bulk) gelsin, organizasyona otomatik olarak katılır.

Bunun bedeli yer verimliliğinde (space efficiency) bir miktar kayıptır. Çok seviyeli indekste bütün sayfalar doldurulabilir; B+ ağacı uyarlanabilirliği sağlarken bazı bloklarda boş yer kalır. Hoca toplam yer verimliliğinin ortalama %70 civarında olduğunu, bazı iyileştirmelerle %80'e çıkabildiğini, toplu yüklemelerde %100'e kadar çıkarılabildiğini söyledi; sonraki eklemelerle bu oran dalgalanır. Sonuçta B+ ağacı hem erişim hem uyarlanabilirlik hem de yer verimliliği bakımından çok avantajlı bir veri yapısıdır.

### 9.2 Yapı

Slayttaki örnek ağaç (ekrandan, 00:40:00), `instructor` dosyasının `name` niteliği üzerindedir:

```text
Kök düğüm:     [ Mozart ]
İç düğümler:   [ Einstein | Gold ]              [ Srinivasan ]
Yapraklar:     [ Brandt | Califieri | Crick ] -> [ Einstein | El Said ] -> [ Gold | Katz | Kim ]
               -> [ Mozart | Singh ] -> [ Srinivasan | Wu ]
```

Slayttaki veri dosyası (ekrandan, 00:40:00):

| ID | name | dept_name | salary |
|---|---|---|---|
| 10101 | Srinivasan | Comp. Sci. | 65000 |
| 12121 | Wu | Finance | 90000 |
| 15151 | Mozart | Music | 40000 |
| 22222 | Einstein | Physics | 95000 |
| 32343 | El Said | History | 80000 |
| 33456 | Gold | Physics | 87000 |
| 45565 | Katz | Comp. Sci. | 75000 |
| 58583 | Califieri | History | 60000 |
| 76543 | Singh | Finance | 80000 |
| 76766 | Crick | Biology | 72000 |
| 83821 | Brandt | Comp. Sci. | 92000 |
| 98345 | Kim | Elec. Eng. | 80000 |

Veri dosyası `name`'e göre sıralı değildir; yapraklardaki pointer'lar dosyanın farklı satırlarına gider. Bu yüzden bu ağaç bir ikincil indekstir.

Hoca, her düğümün bir disk sayfasına karşılık geldiğini, şekildeki düğümlerin temsilî olduğunu belirtti: 4 KB'lık bir sayfaya üç anahtar değil, 100, 200, 300 gibi çok daha fazla değer sığar ve arama bu değerler arasında yapılır. Her düğümün içindeki anahtarlar sıralıdır; bu yüzden düğüm içinde ikili arama yapılabilir. Aranan anahtar hangi aralığa düşüyorsa o aralığın pointer'ı bir alt ağaca götürür. Böylece arama ağacın yüksekliği kadar adımda, yani logaritmik sürede biter.

Yüksekliğin logaritmik olmasının nedeni, her seviyedeki düğüm sayısının bir düğümdeki en fazla pointer sayısı (fanout) oranında azalmasıdır. Hoca şekil üzerinde yaprak seviyesinde en fazla 8 düğüm olabileceğini, bir üst seviyede bunun fanout'a bölündüğünü ve köke kadar böyle gidildiğini anlattı. Sayısal örnek olarak 1000 yaprak sayfası ve fanout 4 için bir üst seviyede 250, onun üstünde 250/4 düğüm olacağını söyledi.

<!-- BELİRSİZ: Hocanın şekil üzerinden seviye seviye düğüm sayısı hesabı (00:38:47-00:40:27) altyazıda tutarsız geçiyor; "8'i 4'e bölün, 2 tane", "bir alt seviyede 4 tane, sonra 1 tane" ifadeleri net bir hesaba oturmuyor. -->

> **Ek bilgi (derste anlatılmadı):** Fanout'u $n$ olan bir B+ ağacında $N$ yaprak için yaprakların üstünde büyük olasılıkla yaklaşık $\lceil \log_n N \rceil$ seviye bulunur. Hocanın sayılarıyla ($N = 1000$, $n = 4$) düğüm sayıları $1000 \to 250 \to 63 \to 16 \to 4 \to 1$ biçiminde azalır; yaprakların üstünde $\lceil \log_4 1000 \rceil = 5$ seviye vardır.

Düğümlerde `pointer, key` çiftleri vardır; bu, dersin başında görülen `search-key | pointer` şemasına uygundur. Genel kural (ekrandan, 00:50:00 ve 00:40:00 şekli): Bir anahtarın solundaki pointer o anahtardan küçük değerleri, sağındaki pointer büyük-eşit değerleri içeren alt ağaca götürür. Örneğin `Einstein`'ın solundaki pointer `Einstein`'dan küçük, sağındaki pointer büyük-eşit değerlere gider; kökte `Mozart`'tan küçük değerler sola, büyük-eşit değerler sağa gider. Arama da ekleme, silme ve güncelleme de her zaman kökten başlayarak bu kurala göre yol bulur. Kök ve iç düğümler (internal nodes) yapraklara giden rotayı sağlar.

Yapraklarda da aynı `search-key | pointer` şeması vardır; buraya kadar hâlâ indeksin içindeyiz. Yapraktaki pointer bizi ana dosyaya götürür. Ana dosya da bu arama anahtarına göre sıralıysa B+ ağacı birincil (kümeleyen) indeks olur. Yani önceki bölümdeki sınıflandırma B+ ağacı için de geçerlidir; B+ ağacı sonuçta çok seviyeli ama verimli ve uyarlanabilir bir indekstir.

## 10. B+ Ağacında Arama ve Disk G/Ç Hesabı

### 10.1 Tek değer araması

`Mozart` arandığında kökte `Mozart` ve daha büyükleri sağda olduğu için sağ alt ağaca gidilir. `Srinivasan` düğümünde `Mozart` < `Srinivasan` olduğu için sol pointer izlenir ve `Mozart | Singh` yaprağına ulaşılır. Yapraktaki pointer ile büyük dosya içinde `Mozart`'ı içeren kayda doğrudan atlanır. Aynı yoldan inildiğinde Mozart ile Singh arasında sıralanan ve ağaçta olmayan bir isim de bu yaprakta bulunmaz; böylece kaydın olmadığı anlaşılır.

İndeks olmasaydı dosyada sıralı tarama yapmak, her kayda tek tek "bu mu" diye bakmak gerekirdi. Dosya isme göre sıralı olmadığı için başka yolu yoktur; sıralı olsa bile değişken uzunluklu kayıtlar yüzünden ikili arama sorunludur. B+ ağacının arka planındaki fikir, küçük ve sabit şemalı kayıtlardan oluşan düzenli bir dosyada, disk G/Ç'sini verimli kullanarak ikili arama yapmaktır.

### 10.2 Aralık sorgusu ve disk G/Ç tahmini

Hoca şu sorguyu ele aldı (derste sözlü, 00:50:12; ağaç ekrandan, 00:50:00):

```sql
SELECT salary
FROM instructor
WHERE name BETWEEN 'Einstein' AND 'Kim';
```

- Kökten başlanarak `Einstein`'ın bulunduğu yaprağa inilir: kök (1), iç düğüm `Einstein | Gold` (2), yaprak `Einstein | El Said` (3).
- `Kim`'e kadar yapraklar boyunca ilerlenir: yaprak `Gold | Katz | Kim` (4).
- Aralıktaki her kayıt için pointer izlenip ana dosyaya gidilir: Einstein, El Said, Gold, Katz, Kim, yani 5 erişim.
- Toplam en kötü durum tahmini: $4 + 5 = 9$ disk G/Ç'si.

Sorgunun sonucu slayttaki tablo üzerinde Python `sqlite3` ile denetlendi: aralıkta Einstein (95000), El Said (80000), Gold (87000), Katz (75000), Kim (80000) olmak üzere 5 kayıt vardır.

Hoca bu 9 değerinin kötümser (en kötü durum) bir tahmin olduğunu vurguladı. Erişilen sayfalar zaten bellekteki tamponda olabilir; özellikle en çok erişilen kök ve köke yakın düğümlerin tamponda bulunma olasılığı çok yüksektir. Bu yüzden pratikte disk G/Ç'sine çoğunlukla yalnız yapraklar ve ana dosyaya yapılan erişimler sebep olur.

Gerçek hayatta ağaç yüksekliği gigabaytlar mertebesindeki dosyalar için bile 2-3'ü geçmez; 10-20 gibi yükseklikler hiçbir zaman olmaz. Gerçek sistemlerde fanout 300-500 gibi çok yüksektir; düzenli yapı sayesinde sıkıştırma da yapılabilir ve çok kompakt ağaçlar oluşur. İç düğümler ve kök genellikle bellekte olduğundan erişim çoğunlukla 1-2 disk G/Ç'si tutar; hoca hash için de durumun benzer olduğunu söyledi.

Hoca slaytlarda B+ ağacında ekleme ve silme algoritmalarının da bulunduğunu, yapıyı uyarlanabilir biçimde koruyan işlemlerin bölme (split) ve birleştirme (merge) olduğunu belirtti, ama ayrıntılarına girmedi; bunların daha ileri bir derste ayrıntılı işlendiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Ekleme sırasında dolu bir yaprak ikiye bölünür ve yeni yaprağın ilk anahtarı üst düğüme eklenir; üst düğüm de dolarsa bölünme yukarı doğru yayılabilir ve kök bölünürse ağacın yüksekliği bir artar. Silmede düğüm yarıdan az dolu kalırsa komşusuyla birleştirilir ya da komşusundan anahtar ödünç alır.

## 11. Seçicilik ve Veri Tekrarı

Aranan değer (örnekte `Mozart`) dosyada çok sayıda kayıtta geçiyorsa durum değişir. Hoca bunu indeksin seçiciliği (selectivity) ile ilişkilendirdi. İndeks kümeleyen indeks değilse aynı değere sahip kayıtlar dosyada bir arada değil, farklı yerlerdedir; birçok pointer ile büyük dosyanın birçok farklı yerine gitmek gerekir ve indeksin yararı giderek azalır. Böyle bir durumda dosyayı sıralı olarak taramak da çok kayıplı olmaz, çünkü aranan değer tarama sırasında sürekli karşımıza çıkacaktır.

Böylece indeks kararında ikinci olumsuz etken ortaya çıkar: Birincisi güncellemelerin getirdiği bakım maliyetiydi; ikincisi, arama anahtarının farklı değer sayısının az olması, yani bir değerin dosyada çok sık geçmesidir. Hoca, sistemlerin bazen bu tür nedenlerle indeksleri otomatik olarak sildiğini de belirtti.

İndeksin bir başka önemli dezavantajı veri tekrarıdır. Örneğin isimler hem ana dosyada hem de `name` üzerindeki indeks dosyasında tutulur. Ana dosyada değer güncellenince indeks dosyasının da güncellenmesi gerekir. Güncelleme maliyeti buradan doğar ve indeksler tutarsızlığa (inconsistency) açık bir zemin hazırlar.

## 12. Hash İndeksleri

### 12.1 Temel fikir

Hash, kayıtların bir hash fonksiyonuyla sepetlere dağıtılmasına dayanan disk esaslı bir veri yapısıdır. Bir veri yığınındaki her kaydın hangi disk sayfasına yerleşeceğine hash fonksiyonu karar verir. Slayttaki tanımlar (ekrandan, 00:55:00):

- Sepet (bucket), bir ya da daha fazla girdi içeren saklama birimidir; genellikle bir disk bloğudur.
  - Bir girdinin sepeti, arama anahtarı değerinden bir hash fonksiyonuyla elde edilir.
- Hash fonksiyonu $h$, bütün arama anahtarı değerleri kümesi $K$'den bütün sepet adresleri kümesi $B$'ye bir fonksiyondur.
- Hash fonksiyonu erişimde, eklemede ve silmede girdinin yerini bulmak için kullanılır.
- Farklı arama anahtarı değerlerine sahip girdiler aynı sepete düşebilir; bu yüzden bir girdiyi bulmak için sepetin tamamı sıralı olarak taranmalıdır.
- Hash indeksinde sepetler kayıtlara pointer tutar.
- Hash dosya organizasyonunda sepetler kayıtların kendisini tutar.

### 12.2 Avantaj ve dezavantaj

Kayıtlar hash fonksiyonuyla sayfalara dağıtıldığı için sıralılık kaybolur. Sıralılık çok değerlidir: İndeks, özellikle kümeleyen indeks, birbirine yakın değerleri aynı fiziksel konuma koyarak aralıktaki kayıtlara erişimi kolaylaştırır. Hash'te bu özellik kaybolduğu için aralık sorgularında büyük dezavantaj ortaya çıkar.

Avantajı, maliyetin logaritmik değil $O(1)$ olmasıdır: Hash fonksiyonu doğrudan hedef sepete götürür. Hoca bunun teoride çok avantajlı göründüğünü ama pratikte her zaman mümkün olmadığını söyledi. Her sepet bir disk sayfasına (B+ ağacındaki bir düğüme) karşılık gelir; veri yığını düzgün dağılmış olsun ya da olmasın, sıkışık olsun ya da olmasın, kayıtları sepetlere düzgün (uniform) dağıtacak mükemmel bir hash fonksiyonu bulunamaz. Bu yüzden bazı sepetlerde taşma olur.

### 12.3 Taşmaların ele alınması

Slayttaki şekil ve tanımlar (ekrandan, 01:00:00):

- Taşma zincirleme (overflow chaining): Bir sepetin taşma sepetleri bağlı liste ile birbirine zincirlenir. Şekilde `bucket 0` ile `bucket 3` arasındaki dört sepetten `bucket 1`'in arkasında iki taşma sepeti zincirlenmiştir.
- Bu şemaya kapalı adresleme (closed addressing) denir; kitaba göre kapalı hash (closed hashing) ya da açık hash (open hashing) da denir.
- Alternatif olan açık adresleme (open addressing; kitaba göre açık hash ya da kapalı hash) taşma sepeti kullanmaz ve veritabanı uygulamalarına uygun değildir.

Hoca, taşmaların geçici çözüm olduğunu, hemen ardından telafi edilmeleri gerektiğini vurguladı. Telafi edecek bir yapı yoksa taşmalar büyür ve bir süre sonra dosya sıradan bir dosya hâline gelir; bu, B+ ağacından önce anlatılan uyarlanabilir olmayan çok seviyeli indeksin durumuyla aynıdır.

### 12.4 Statik hash'in sorunu ve uyarlanabilir hash

Statik hash'in sorunu, baştaki veri miktarının bilinememesidir. Bilinse bile veritabanı statik bir ortam değildir (arşiv dosyası değildir); dosya büyür. Ne kadar büyüyeceği bilinmediği için başta kaç sepet, kaç sayfa ayrılacağı da bilinemez; yeni kayıtlar geldikçe taşmalar oluşur ve aynı sepete gelen kayıtlar arttıkça taşmalar büyür.

İlk ve ilkel çözüm yeniden düzenlemedir (reorganization): Gece ya da haftada bir gün sistem kapatılıp dosya başka bir hash fonksiyonuyla yeniden düzenlenir. Örneğin `h(x) = x mod 4` yerine `x mod 8` ya da `x mod 16` kullanılarak taşmalar yapıya dahil edilir. Ama bu, sistemin sürekli çalışır olmasını bozar.

İstenen, taşmalar ortaya çıktıkça dosyanın sayfa sayısının da kademeli olarak artmasıdır: Dört sayfa ve iki taşma varken sayfa sayısı dört, beş, altı, yedi diye artmalı ve yeni sayfalar da hash fonksiyonu tarafından doğrudan indekslenebilmelidir. Bunu yapmak kolay değildir, çünkü bütün kayıtlar yeniden hash'lenmemeli ve kayıtlar yerinden edilerek büyük masrafa yol açılmamalıdır. Doğrusal hash (linear hashing) ve genişletilebilir hash (extendable hashing), B+ ağacının uyarlanabilirliğine benzer biçimde, etrafa en az zarar vererek sayfa sayısını birer birer artıran yapılardır. Hoca bunların son yıllarda gerçek veritabanlarında yaygın kullanıldığını söyledi; yine de B+ ağacının daha çok tercih edildiğini belirtti.

> **Hocanın vurgusu:** Hash de uyarlanabilir olabilir, dosyanın kademeli büyüyüp küçülmesine uyum sağlayabilir; ama aralık sorgularına hiç hizmet veremez. B+ ağacı ise uyarlanabilirliğin yanında aralık sorgularını da destekler. B+ ağacının daha çok tercih edilmesinin nedeni budur.

Doğrusal ve genişletilebilir hash'in algoritmaları bu derste işlenmedi.

## 13. Çok Anahtarlı Erişim ve Bileşik İndeks

Hoca dersi bir sorgu örneğiyle bağladı (ekrandan, 01:05:00):

```sql
select ID
from instructor
where dept_name = 'Finance' and salary = 80000;
```

Önce arama anahtarlarının doğru belirlenmesi gerekir. Bu sorguda aranan şey `ID` değildir; `ID` yalnız sonuçta istenen niteliktir. Tablodaki çok sayıda kayıt arasında bölümü Finance ve maaşı 80000 olanlar aranır; bunlar bulunduktan sonra yalnız `ID`'leri alınır. Yani arama anahtarları `dept_name` ve `salary`'dir. Hoca bu noktaya özellikle dikkat çekti.

İki nitelik üzerinde arama yapıldığı için farklı erişim yolları vardır:

- Hiç indeks yoksa `instructor` tablosu sıralı olarak taranır. Tablo çok büyük değilse ya da koşulu sağlayan kayıt sayısı çoksa (düşük seçicilik) bu kötü bir seçenek değildir.
- Yalnız `dept_name` indeksi kullanılır: İndeksten Finance kayıtlarının RID'leri gelir; bu kayıtlara gidilip `salary = 80000` denetlenir. Maaşı 80000 olmayanlara boşuna gidilmiş olur; indeks kısmen fayda sağlar.
- Yalnız `salary` indeksi kullanılır: Maaşı 80000 olan kayıtlara gidilip `dept_name = 'Finance'` denetlenir.
- İki indeksten gelen RID kümelerinin kesişimi alınır ve yalnız kesişimdeki kayıtlara gidilir.
- Bileşik indeks (composite index) kullanılır.

Slayttaki ilk üç strateji (ekrandan, 01:05:00):

- 1. `dept_name` üzerindeki indeksle bölümü Finance olan öğretim üyeleri bulunur; `salary = 80000` denetlenir.
- 2. `salary` üzerindeki indeksle maaşı 80000 olan öğretim üyeleri bulunur; `dept_name = 'Finance'` denetlenir.
- 3. `dept_name` indeksiyle Finance bölümüne ait bütün kayıtların pointer'ları bulunur; benzer şekilde `salary` indeksi kullanılır; elde edilen iki pointer kümesinin kesişimi alınır.

Hocanın temsilî sayılarla örneği (derste sözlü, 01:06:08 - 01:08:59):

- Yalnız `salary` indeksi: Maaşı 80000 olan 100 kayda gidilir. Bunlardan yalnız 30'u Finance ise 30'u filtreden geçer, 70 kayda boşuna gidilmiştir.
- İki indeks ve kesişim: `dept_name` indeksinden 200 RID, `salary` indeksinden 130 RID gelir; henüz ana dosyaya gidilmemiştir. Kesişim 100 RID'dir. Bu 100 kayda gidildiğinde hepsi gerçekten Finance ve maaşı 80000'dir; hiçbir erişim boşa gitmez. Ama iki indeksin de var olması ve kullanılması gerekir. Hoca sayıları biraz yüksek ve önceki örnekle tam uyumlu olmayan temsilî değerler olarak verdiğini belirtti.
- Bileşik indeks: Arama anahtarı `(dept_name, salary)` ya da `(salary, dept_name)` olan tek bir indekstir; dosyadaki her kayda ait bölüm ve maaş değerlerine göre sıralanmıştır. İki indeksi taramak yerine tek bir indeks taranır ve yine 100 RID elde edilir. Tek indeks kullanıldığı için tek bir indeksin bakım maliyeti (kapladığı yer, güncellemelerdeki yükü) ödenir. Bu, önceki seçeneklerin hepsinden daha avantajlıdır; ama bileşik indeksin var olması gerekir.

Slayttaki örnek tablo üzerinde bu sorgu Python `sqlite3` ile çalıştırıldığında yalnız `76543` (`Singh`) döner; `(dept_name, salary)` bileşik indeksi oluşturulduğunda SQLite'ın sorgu planı (`EXPLAIN QUERY PLAN`) bu indeksi `dept_name=? AND salary=?` koşuluyla kullanır.

Hoca indeks ayarının (index tuning) ve optimizasyonun, yönetim ve sistem iç yapısıyla ilgili, karmaşık hesapları olan ve hâlâ yeniliklere ihtiyaç duyan bir çalışma alanı olduğunu, burada gösterilenlerin yalnız ilk adımlar olduğunu söyledi.

## 14. Bu Konudan Beklenenler ve EXPLAIN

> **Hocanın vurgusu:** Bu konuda beklenen, bir sorguya bakıldığında arama anahtarının ne olduğunu, neye göre indeksleme yapılması gerektiğini, tekil mi bileşik mi, birincil mi ikincil mi indeks gerektiğini ve sorgunun eşitlik mi aralık sorgusu mu olduğunu belirleyebilmektir. Örnekteki sorguda eşitlik koşulları vardır; bu yüzden B+ ağacı da hash de kullanılabilir. Koşul büyük/küçük karşılaştırması olsaydı sorgu aralık sorgusu olurdu ve hash indeksi kullanılamazdı.

Hoca bunları denemek için bir sorgunun başına `EXPLAIN` yazmayı önerdi. `EXPLAIN` çıktısı, sistemin optimize edicisinin sorguyu fiziksel olarak hangi yoldan çalıştıracağını gösteren planı verir. Çıktıyı okumak kolay değildir; ana hatlarıyla iç içe (nested) bir yapıdır ve en içten dışa doğru okunur. En içte bir dosyanın açıldığı ve sıralı erişim yapıldığı ya da bir indeksin kullanıldığı görülür. Bazı sistemlerde planı grafik olarak gösteren araçlar da vardır.

Bazı sorgular sistem için darboğaz olur; bunları tespit etmek için `EXPLAIN` yöneticilerin çok kullandığı bir araçtır. Karmaşık sorgularda çıktı da karmaşıktır; çıktıda darboğaz bulunur ve sorgu iyileştirilir ya da başka biçimde yazılır. Hoca, veritabanı yönetiminde sistemin arka planda nasıl çalıştığını bilmenin bu yüzden gerekli olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** PostgreSQL'de `EXPLAIN SELECT ...` tahmini planı, `EXPLAIN ANALYZE SELECT ...` ise sorguyu gerçekten çalıştırıp gerçek süreleri ve satır sayılarını gösterir. Planda `Seq Scan` sıralı taramayı, `Index Scan` ya da `Bitmap Index Scan` indeks kullanımını gösterir; iki indeksin RID kesişimi büyük olasılıkla `BitmapAnd` düğümü olarak görünür.

## Örnek Sorular

1. (ekrandan, 01:05:00) Aşağıdaki sorgu için arama anahtarları nelerdir ve tek nitelikli indekslerle hangi işleme stratejileri mümkündür?

```sql
select ID
from instructor
where dept_name = 'Finance' and salary = 80000;
```

> **Çözüm (derste verildi):** Arama anahtarları `dept_name` ve `salary`'dir; `ID` arama anahtarı değil, sonuçta istenen niteliktir. Stratejiler: (1) `dept_name` indeksiyle Finance kayıtlarını bulup `salary = 80000` denetlemek; (2) `salary` indeksiyle maaşı 80000 olanları bulup `dept_name = 'Finance'` denetlemek; (3) iki indeksten gelen pointer kümelerinin kesişimini alıp yalnız kesişimdeki kayıtlara gitmek. Ayrıca hiç indeks kullanmadan sıralı tarama ve `(dept_name, salary)` bileşik indeksi de seçenektir; bileşik indeks tek indeks taramasıyla kesişimdeki RID'leri verir ve tek indeksin bakım maliyetini getirir. Koşullar eşitlik olduğu için B+ ağacı da hash de kullanılabilir.

2. (derste sözlü, 00:50:12; ağaç ekrandan, 00:50:00) Slayttaki B+ ağacı (`name` üzerinde, kök `Mozart`) kullanılarak aşağıdaki sorgu en kötü durumda kaç disk G/Ç'si gerektirir?

```sql
SELECT salary
FROM instructor
WHERE name BETWEEN 'Einstein' AND 'Kim';
```

> **Çözüm (derste verildi):** Kök (1), iç düğüm `Einstein | Gold` (2), yaprak `Einstein | El Said` (3), yaprak `Gold | Katz | Kim` (4); ardından aralıktaki beş kayıt (Einstein, El Said, Gold, Katz, Kim) için ana dosyaya beş erişim. Toplam $4 + 5 = 9$ disk G/Ç'si. Kök ve iç düğümler büyük olasılıkla tamponda olduğundan pratikte maliyet daha düşüktür.

3. (derste sözlü, 01:10:17) Bir sorgunun koşulu eşitlik yerine büyük/küçük karşılaştırması içeriyorsa hash indeksi kullanılabilir mi?

> **Çözüm (derste verildi):** Hayır. Büyük/küçük karşılaştırması aralık sorgusudur; hash fonksiyonu sıralılığı yok ettiği için hash indeksi aralık sorgularına hizmet veremez. Bu durumda B+ ağacı gibi sıralı bir indeks kullanılır.

## Dersin Toparlaması

Bu derste indeksin, büyük ve değişken uzunluklu kayıtlardan oluşan bir dosyada küçük ve sabit şemalı (`search-key | pointer`) bir yardımcı dosya üzerinden RID ile doğrudan kayda gitmeyi sağlayan disk esaslı bir veri yapısı olduğu görüldü. Sıralı indeksler kümeleyen (birincil) ve ikincil, yoğun ve seyrek olarak sınıflandırıldı; kümeleyen indeksin tek olduğu ve aralık sorgularında çok değerli olduğu, ikincil indeksin ise aralık sorgularında rastgele erişim ürettiği vurgulandı. Çok seviyeli indeksin statik yapısı taşma bloklarıyla bozulduğu için onun uyarlanabilir hâli olan B+ ağacı tanıtıldı; örnek ağaç üzerinde arama yolu ve bir aralık sorgusunun disk G/Ç tahmini yapıldı.

Hash indekslerinde eşitlik aramasının teoride $O(1)$ olduğu, ama sıralılığın kaybı yüzünden aralık sorgularına hiç hizmet veremediği; statik hash'in taşmalarla bozulduğu, doğrusal ve genişletilebilir hash'in ise uyarlanabilir olduğu anlatıldı. Son olarak iki koşullu bir sorgu üzerinden arama anahtarlarının belirlenmesi, tek indeks, iki indeks ve RID kesişimi, bileşik indeks stratejileri karşılaştırıldı ve sorgu planlarını incelemek için `EXPLAIN` aracı önerildi. Her indeksin bakım maliyeti, seçicilik ve veri tekrarı nedeniyle indeks kararının iş yüküne göre verilmesi gerektiği dersin ana mesajıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
