# Ders 14 Genişletilmiş Notu: Dosya Organizasyonu, Basit İndeksleme ve B+ Ağacı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ödev Sorusu Üzerine: SSDM Grafı ve DTD'de ID/IDREF
- 2. Mantıksal Tasarımdan Fiziksel Tasarıma
- 3. Arama Problemi
- 4. Dosya Organizasyonu Türleri
- 5. Arama Yöntemlerinin Maliyeti
- 6. Nokta Sorgusu ve Aralık Sorgusu
- 7. Basit İndeks
- 8. Birincil İndeks
- 9. İkincil İndeks ve İki İndeksin Birlikte Kullanımı
- 10. İndeksin Bedeli ve Faydası
- 11. Seçicilik: İndeks Her Zaman Kullanılmaz
- 12. Disk Sayfalarıyla İndeksin Faydası
- 13. Ağaç Yapılı İndekslere Giriş
- 14. B+ Ağacı
- 15. B+ Ağacında Arama
- 16. Pratikte B+ Ağacı
- 17. B+ Ağacına Ekleme
- 18. Yeniden Dağıtım
- 19. B+ Ağacından Silme
- 20. İndeksleme Bir Araştırma Alanı
- Örnek Sorular

## 1. Ödev Sorusu Üzerine: SSDM Grafı ve DTD'de ID/IDREF

Ders, bir öğrencinin yarı yapılandırılmış veri (SSDM) ve XML konusundaki sorularıyla başladı. Bu kısım önceki haftaların konularıyla ilgilidir, ama akademik içeriği olduğu için burada özetlenir.

**Soru:** Bir ER tasarımı ilişkisel tablolarla gösterilmek zorunda; aynı veriyi SSDM grafıyla daha basit gösterebilir miyiz, illa ER'e uymak zorunda mıyız?

**Cevap:** SSDM grafı çok büyük de çizilebilir, küçük de. Önemli olan, verilen kısıtları sağlayan orta büyüklükte örnek veriden (sample) oluşan bir graf çizmektir. Örneğin anne, baba ve çocuk ilişkilerini anlatan bir senaryoda iki üç aile kurulup bağlantılar gösterilir. Tek bir aile çizmek kısıtları göstermeye yetmez.

**Soru:** DTD'de bir nitelik ID gibi görünüyor ama ona başvuran bir IDREF yok. Bu niteliği CDATA olarak yazabilir miyiz?

**Cevap:** Bir nitelik ID olarak ilan edildiyse ona başvuran bir IDREF bulunmak zorunda değildir. Örneğin yazar adı ID olsun, kitaplar yazarlara IDREF ile işaret etsin. Hiç kitap yazmamış bir yazara işaret eden kayıt olmayabilir; yine de yazar adı ID'dir. Tersi durumda, kitap adı ID ise ve her kitabın bir yazarı olmak zorundaysa o ID'ye mutlaka bir başvuru olur. Ama bu tür ayrıntılar DTD'de ifade edilemez. XML Schema daha ayrıntılıdır: işaretçilerin hangi tipe başvurduğu, kaç kez başvurulduğu gibi bilgiler tanımlanabilir. Bu yüzden bu karar, verinin anlamına bakılarak verilir; deterministik bir kural yoktur.

## 2. Mantıksal Tasarımdan Fiziksel Tasarıma

Dönem boyunca olaya mantıksal tasarım açısından bakıldı: küçük bir dünyayı tablolarla nasıl temsil edeceğimiz, bu tablolar üzerinde SQL sorguları ve prosedürler yazmak. Bu derste perdenin arkasına bakılır: bir sorgu gönderdiğimizde arkada nasıl çalışır, veri dosyalarda nasıl saklanır?

Veritabanı ana hafızaya sığmadığı için veriler diskte tutulur. Klasik bir veritabanında bu ya HDD ya da SSD'dir. İkisi de ana hafızadan çok yavaştır. Hoca, HDD'nin ana hafızaya göre $10^6$ kat ve daha fazla, SSD'nin ise yaklaşık 100 kat yavaş olduğunu söyledi. Disk erişimi milisaniye, ana hafıza erişimi nanosaniye mertebesindedir.

Disk ile ana hafıza arasında veri tek tek bayt olarak değil, büyük parçalar halinde taşınır. Bu parçalara blok ya da sayfa (page) denir.

Burada "büyük veri" ile dağıtık veri kastedilmiyor. Kastedilen, kendi bilgisayarımızda ana hafızaya sığmayan büyüklükteki veridir. Bu veri yığınında verinin düzenli saklanması ve düzenli erişilmesi gerekir. Bunun için disk tabanlı veri yapıları kullanılır. Bu yapıların işlenmesi konusunun başında indeksleme gelir. Hoca'ya göre "indeks" denince akla iki şey gelmelidir: verinin diskte düzenli saklanması ve hızlı erişilmesi.

Hoca soruyu tersinden de sordu: Birkaç tabloyu birleştiren, iç içe sorgular içeren karmaşık bir sorgu yazıyoruz. Arkada gigabaytlarca dosya, hatta birçok bilgisayara dağılmış veri olabilir. Tuşa basıyoruz ve cevap çok hızlı geliyor. Disk bellekten $10^6$ kat yavaş olduğu halde bunu sağlayan yapıya indeks denir.

> **Hocanın vurgusu:** Bugün kullanılan bütün veri sistemlerinde, SQL ya da NoSQL bütün veritabanlarında, işletim sistemlerinde, hatta cep telefonlarında hızlı veri erişimini sağlayan temel veri yapısı B-tree'dir. Her yerde bulunduğu için "ubiquitous" denir.

B-tree de ana hafızada gördüğümüz ağaçlar gibi hiyerarşik ve özyinelemeli bir yapıdır. Ama disk tabanlı olduğu için bazı noktaların dikkate alınarak tasarlanması gerekir.

## 3. Arama Problemi

Bir sorgu gönderdiğimizde arka planda bir arama problemi vardır. Ekrandaki örnek tabloda (ekrandan, 00:20:00) çalışanlar ve şu alanlar bulunur: Employee name, Number, Title, Department, Manager, Salary.

| Employee name | Number | Title | Department | Manager | Salary |
|---|---|---|---|---|---|
| Scott Matthews | 0123 | Programmer | Accounting | Melissa Jones | 0026000 |
| Tammy Boger | 0240 | Analyst | Data proc. | Morris Lancaster | 0032000 |
| Morris Lancaster | 0067 | Manager | Data proc. | Charles Hall | 0045000 |
| Larry Cookman | 0189 | Programmer | Security | John Bittle | 0025000 |
| David Caudle | 0423 | Analyst | Accounting | Melissa Jones | 0047000 |
| Richard Lehner | 0847 | Instructor | Training | Tom Nelson | 0031000 |
| Robert Blom | 1002 | Programmer | Accounting | George Steel | 0027000 |
| Nancy White | 0417 | Programmer | Operations | Curt Alexander | 0028000 |
| Randy Wheeler | 0293 | Analyst | Data proc. | William Crocker | 0031500 |
| John Bittle | 0367 | Manager | Security | Robert Wilson | 0043000 |

Birinci soru: "Numarası 0847 olan çalışanın unvanı (title) nedir?" Bu, tek tablolu ve tek koşullu basit bir SQL sorgusuna karşılık gelir. Arama anahtarı (search key) numaradır. Arama numara üzerinde yapılır, unvan üzerinde yapılmaz. Bu yüzden numara üzerinde bir veri yapısına ihtiyaç vardır. Bulunan satırdaki diğer nitelik (unvan) sonuç olarak döndürülür. Slayt bu tür aramayı "birincil anahtar üzerinde, daha az yaygın arama" olarak gösterir.

Bir arama yapısı genel olarak iki türlüdür:

- **Ağaç organizasyonları:** B-tree adı altında toplanır.
- **Hash organizasyonları:** Aramanın ve kayıtların yerleştirilmesinin adrese dayalı yapılması.

Bu yapıların hepsi iki işi birlikte düzenler: verinin yerleştirilmesi ve verinin erişimi.

## 4. Dosya Organizasyonu Türleri

Örnek tabloda kayıtlar numaraya göre sıralı değildir. Bir dosya yerleşim açısından dört farklı biçimde olabilir:

- **Heap (serbest) dosya:** Kayıtlar hiçbir düzen olmadan yazılır. Sona eklenebilir (append-only) ya da silmelerden kalan boşluklar sonradan doldurulabilir.
- **Sıralı dosya:** Kayıtlar bir niteliğe göre, örneğin numaraya göre sıralıdır.
- **Hash dosyası:** Kayıtların yeri bir hash fonksiyonuna göre belirlenir.
- **B-tree dosyası:** Kayıtlar B-tree yapısına uygun şekilde tutulur.

Arama numaraya göre yapıldığına göre, numara üzerinde bir B-tree, numara üzerinde bir hash yapısı ya da numaraya göre sıralama bu sorguyu hızlandırır.

Buradaki hızlanma iki üç kat değildir. Diskte bir noktaya erişim milisaniye, ana hafızada nanosaniye mertebesindedir. İndeks kullanarak erişim yüz binlerce kat hızlandırılır.

> **Hocanın vurgusu:** İndeks olmazsa büyük bir veri dosyası üzerinde gerçek zamanlı işlem yapmak mümkün değildir. "Şaka gibi, ama şaka değil, gerçek."

## 5. Arama Yöntemlerinin Maliyeti

Hoca sınıfa şunu sordu: Numara üzerinde hiçbir organizasyon yoksa ve hiçbir şey bilmiyorsak 847 numaralı kaydı nasıl buluruz? Cevap gelmeyince kendisi cevapladı: sıralı aramadan başka çare yoktur. Dosyadaki kayıtlara tek tek bakılır. Bu, diskteki dosyanın tamamını taramak demektir ve erişimde çok büyük gecikme yaratır.

Dosya numaraya göre sıralıysa ikili arama (binary search) yapılabilir. Ana hafızadaki sıralı listede olduğu gibi dosyanın ortasına gidilir. Ortaya gitmek kolaydır: dosya 10 MB ise 5. megabayta, kayıtlar sabit uzunlukluysa ve 10.000 kayıt varsa 5.000. kayda gidilir. Ortadaki değer aranandan büyükse küçük tarafa geçilir. İkili arama, kayıt sayısının $\log_2$'si oranında iyileşme sağlar.

Ama disk için $\log_2$ yeterli değildir. B-tree, her adımda iki yerine $k$ yoldan birine gittiği için $\log_2 n$ yerine $\log_k n$ maliyet verir. $k$, 2'ye göre çok daha büyük bir sayıdır. Hedefe ağacın yüksekliği kadar adımda ulaşılır.

Hash fonksiyonu ise numarayı alıp bir fiziksel konuma eşler: "Kayıt dosyanın şu bloğunda, şu baytında" der. Böylece tek adımda doğrudan hedefe ulaşılır.

## 6. Nokta Sorgusu ve Aralık Sorgusu

Hash, tek adımda hedefe gittiği için B-tree'den daha avantajlı görünür. Ama B-tree aralık sorgularına da imkan verir, hash vermez. Gerçek hayatta hem nokta sorguları hem de birçok kayda erişmeyi gerektiren aralık sorguları vardır.

İkinci slayt sorusu (ekrandan, 00:20:00): "Analistlerin adları nedir?" Burada arama benzersiz bir nitelik üzerinde değildir; unvanı "Analyst" olan birçok kayıt vardır. Slayt bunu "ikincil (birincil olmayan) anahtar üzerinde, daha yaygın arama" olarak gösterir. Birçok kayda erişilir, ama bu yine bir nokta sorgusudur. "Analyst" değeri hash fonksiyonuna verilirse bu değeri içeren kayıtların ofset adresleri hızla bulunur.

Üçüncü örnek: maaşı 30.000 ile 40.000 arasında olanlar. Bu bir aralık sorgusudur. Hash fonksiyonu bir değeri alıp o değeri içeren kayda götürür. Aralık için 30.000, 31.000, 32.000 gibi her değer için ayrı ayrı hash hesaplamak gerekir; bu "komik bir arama" olur.

> **Hocanın vurgusu:** Aralık sorguları için elimizdeki tek veri yapısı B-tree'dir. B-tree nokta sorgularında da çok iyidir: hash doğrudan hedefe gider, B-tree ağacın yüksekliği kadar birkaç adımda gider; aradaki fark çok büyük değildir.

Hoca bu kısmı şöyle özetledi:

- Numaraya göre arama tek kayda erişen bir nokta sorgusudur (eşitlik sorgusu, equality search).
- Unvana göre arama ikincil anahtarda bir nokta sorgusudur ve birçok kayda erişir.
- Bu iki durumda hash ve B-tree kullanılabilir. Dosya ilgili niteliğe göre sıralıysa ikili arama da kullanılabilir. Aksi halde bütün kayıtlara bakmak gerekir.
- Aralık sorgusunda B-tree kullanılır. Dosya sıralıysa ikili arama da aynı mantıkla iş görür. Hash kullanılamaz.

## 7. Basit İndeks

Slayttaki tanım (ekrandan, 00:35:00): İndeks, veri dosyasına "anahtar ve referans (<K,P>)" bilgisini kullanarak erişmeyi sağlayan bir dizi yapısıdır. Bu bilgiye data entry denir. İki sınıf indeks vardır:

- **Basit indeksleme (simple indexing):** Anahtar ve referans çiftlerini içeren basit bir dizi.
- **Çok seviyeli indeksleme (multilevel indexing):** Anahtar ve referans çiftlerini sağlayan karmaşık veri yapıları (B-tree, B+-tree, R-tree gibi).

Basit indeks bir kez anlaşılınca çok seviyeli indeksleri anlamak kolaylaşır.

Slaytın ana maddesi şudur: **İndeks, dosyayı düzenlemeden dosya üzerinde sıralama sağlar** (veri dosyası giriş sırasıyla bırakılır). Ana dosya çoğunlukla heap dosyasıdır. Ekleme ve silmeler sona ekleme ya da boşlukları doldurma şeklinde yapılır, bu yüzden ucuzdur. Ana dosyayı sıralı tutmaya kalksak her eklemede araya yer açmak için alttaki kayıtları kaydırmak (shift) gerekir; bu çok pahalıdır. Bunun yerine heap dosyası serbest bırakılır ve üzerine birçok indeks kurulur.

İndeksler ilişkisel şemadaki nitelikler üzerine kurulur. Tablo 10 nitelik içeriyorsa 10 ayrı tekil indeks oluşturulabilir. Bu indeksler yardımcı (auxiliary) dosyalardır, yer kaplar ve ana dosyadaki bazı verileri tekrar eder. Dönemin başında kontrollü veri tekrarından söz edilmişti; yabancı anahtarlar bunun bir örneğiydi. İndeks de fiziksel tarafta, kullanıcının çoğu zaman haberi olmadan yapılan bir veri tekrarıdır. İndeks dosyası ana hafızaya sığıyorsa basit indeks olabilir, sığmıyorsa çok seviyeli indeks kullanılır. Çok seviyeli indekslerde ağaç yapıları ya da hash organizasyonları vardır.

B-tree'de düzen sıralama esaslıdır. Hash ise sıralama esaslı değildir: hash fonksiyonu kayıtları rastgele dağıtır, erişirken de aynı fonksiyonla hedefe gidilir.

Slaytın bir diğer maddesi: **İndeks bir dosyaya birden çok erişim yolu sağlar.** Bir dosya üzerinde 10 indeks varsa dosyaya 10 farklı kanaldan erişilebilir. Hangi kanalın kullanılacağı sorguya bağlıdır. Sorgu ada göre arama yapıyorsa ve ad üzerinde indeks varsa o kullanılır; yoksa bütün dosya taranır. Çalışan örneğinde birinci sorgu için numara üzerindeki indeks (hash ya da B-tree), ikinci sorgu için unvan üzerindeki indeks kullanılır. Sonuçta istenen nitelikler (ad, unvan) arama anahtarı değildir; arama anahtarı birinci sorguda numara, ikincisinde "Analyst" değeridir.

Slaytta ayrıca indeksin değişken uzunluklu kayıt dosyalarına anahtarla erişim sağladığı yazılıdır (değişken uzunluklu kayıtlarda ikili arama uygulanamaz); hoca bu maddeyi ayrıca açmadı.

## 8. Birincil İndeks

Ekrandaki örnek (ekrandan, 00:40:00) bir müzik kayıtları dosyasıdır. RecAdd sütunu kaydın dosyadaki bayt ofsetidir:

| RecAdd | Label | ID | Title | Composer | Artist |
|---|---|---|---|---|---|
| 17 | LON | 2312 | Romeo-Juliet | Prokofiev | Maazel |
| 62 | RCA | 2626 | Quertet in C | Beethoven | Julliard |
| 117 | WAR | 23699 | Touchstone | Corea | Corea |
| 152 | ANG | 3795 | Symphony9 | Beethoven | Giulini |
| 196 | COL | 38358 | Nebraska | Springstee | Springsteen |
| 241 | DG | 18807 | Symphony9 | Beethoven | Karajan |
| 285 | MER | 75016 | Coq Suite | Rimsky | Leinsdorf |
| 338 | COL | 31809 | Symphony9 | Dvorak | Berstein |
| 382 | DG | 139201 | Violin Con. | Beethoven | Ferras |
| 427 | FF | 245 | GoodNews | Sweet | Sweet |

Slayt, Label'ın benzersiz bir nitelik, belki birincil anahtar olduğunu varsayar. O zaman Label üzerindeki indekse birincil indeks (primary index) denir.

LABEL_IDX indeksinin içeriği (ekrandan, 00:40:00):

| Label | offset |
|---|---|
| ANG | 152 |
| COL | 338 |
| COL | 196 |
| DG | 382 |
| DG | 241 |
| FF | 427 |
| LON | 17 |
| MER | 285 |
| RCA | 62 |
| WAR | 117 |

İndeks dosyasında Label'daki bütün değerler vardır; tek fark Label'a göre sıralanmış olmalarıdır. Ana dosya değiştirilmeden daha küçük bir dosya oluşturulup sıralanır. Hoca bunun "bu kadar basit" olduğunu söyledi.

İndekste iki alan vardır: üzerinde indeks kurulan nitelik (Label) ve ana dosyadaki kaydın ofseti. Ofset, dosyanın başından itibaren kaydın başladığı bayttır. Örneğin ANG 152. bayttadır. Ana dosyadaki RecAdd sütunu gerçekte bir nitelik değildir. Kayıtların yeri arka planda değişebildiği için bu değerleri dosyaya yazmanın anlamı yoktur; slaytta yalnız okların doğruluğunu kontrol etmek için yazılmıştır. Her indeks satırı, ofset aracılığıyla ana dosyadaki bir kayda işaret eder.

Sorgu örneği: DG aranıyor. İndeks sıralı olduğu için ikili aramayla $\log_2 n$ adımda DG bulunur ve 241. ofsete gidilir. Büyük dosyada başka hiçbir yerde dolaşılmaz, "nokta vuruşu" yapılır. Ardından kaydın diğer nitelikleri, örneğin bestecisi okunur. Hoca, pratikte Label'a göre aramanın pek yapılmadığını, "Symphony 9'un bestecisi kim?" gibi ikincil niteliklere göre aramaların daha yaygın olduğunu da belirtti.

> **Ders sonrası not:** Hoca ikinci COL kaydının ofsetini okurken "388" dedi; slayttaki indekste COL için 338 ve 196 vardır. Ayrıca slayt Label'ı benzersiz varsayar, ama örnek verilerde COL ve DG ikişer kez geçer. Bu nedenle indekste aynı değer iki satırda görünür.

## 9. İkincil İndeks ve İki İndeksin Birlikte Kullanımı

Arama birincil anahtar olan Label'a göre değil de besteciye (Composer) göre yapılacaksa indeks besteci üzerine kurulur. İşlem aynıdır: besteci değerleri alınır, sıralanır, yanlarına ofset adresleri yazılır.

> **Hocanın vurgusu:** Bunu sınavda sorsak herhalde yapabilirsiniz: Bir dosyada bir nitelik üzerine basit indeks oluşturmak için niteliğin değerleri alınır, sıralanır ve yanlarına ofset adresleri yazılır.

Besteci benzersiz değildir. Beethoven dört kayıtta geçer: 62, 152, 241, 382. Birincil anahtar olmayan nitelikler üzerine kurulan bu tür indekslere ikincil indeks (secondary index) denir. Yine sıralama yapılır, çünkü sıralama ikili aramaya imkan verir.

Aynı şekilde eser adına (Title) göre bir ikincil indeks kurulabilir. Symphony9 üç kayıtta geçer: 152, 241, 338.

Bu indekslerle farklı sorgular yapılabilir:

- **Beethoven'ın kaç eseri var?** Besteci indeksindeki satırlar sayılarak 4 olduğu hemen görülür. Ana dosyaya gitmeye gerek kalmaz. Büyük dosyada dolaşmak çok pahalı olduğu için bu önemlidir.
- **Symphony 9'un bestecileri kim?** Eser adı indeksinde ikili aramayla Symphony9 bulunur, 152, 241 ve 338. ofsetlere gidilir. İkisi Beethoven, biri Dvorak'tır.
- **Beethoven'ın 9. Senfonisi'nin bütün kayıtları:** Burada arama anahtarı hem besteci hem eser adıdır.

Son sorgu için olasılıklar şunlardır:

- **İki indeks de varsa:** İki indeksten gelen ofset kümelerinin kesişimi alınır. Besteci indeksinden {62, 152, 241, 382}, eser adı indeksinden {152, 241, 338} gelir. Kesişim {152, 241}'dir. Ana dosyada yalnız bu iki noktaya gidilir. Hoca slaytta bunu sarı ve mavi bölgelerin kesişimi olarak gösterdi.
- **Yalnız besteci indeksi varsa:** Beethoven'ın dört kaydına gidilir, eser adı Symphony9 olmayanlar elenir.
- **Yalnız eser adı indeksi varsa:** Üç Symphony9 kaydına gidilir, bestecisi Beethoven olmayan (Dvorak) elenir; 152 ve 241 kalır.
- **Hiç indeks yoksa:** Ana dosyanın tamamı taranır.

> **Ders sonrası not:** Hoca yalnız besteci indeksi kullanıldığında dört kayıttan birinin (Quertet in C) elenip üçünün kaldığını söyledi. Ana tabloya göre Beethoven'ın dört kaydından ikisi elenir: 62 (Quertet in C) ve 382 (Violin Con.). Geriye 152 ve 241 kalır. Hoca da hemen ardından her iki yolla sonucun 152 ve 241 olduğunu söyledi.

Burada iki kayda gitmek az gibi görünebilir. Ama arkada kocaman bir dosya olduğunu düşünmek gerekir. Dosyada başka bir noktaya gitmek, diskin başka bir noktasına gitmek demektir ve sorgu gecikmesini önemli ölçüde artırır. Bu yüzden iki indeks varsa sorgu daha hızlı çalışır. Tek indeks bile bütün dosyayı taramaktan çok daha iyidir.

Hiçbir indeks yoksa sorgu işleyici, eğer yetişebiliyorsa, arka planda hızlıca bir indeks oluşturup sorguya hizmet verebilir. Bu kararlar veritabanı sistemindeki optimizer gibi modüllerin işidir. Ama indeks oluşturmak da zaman alır; veri büyükse bu yol da yoktur ve tek çare bütün tabloyu taramaktır.

## 10. İndeksin Bedeli ve Faydası

Hoca önce indeksin bedelini sıraladı.

**Birinci bedel, veri tekrarı.** Ana dosyadaki Label sütunu alınıp indekste tekrar edildi. Bir verinin birden çok yerde bulunması veri bütünlüğünü tehdit eder. Ana dosyada bir güncelleme yapıldığında indekse de gidip aynı güncellemeyi yapmak gerekir. Bu anlık değildir; milisaniyeler mertebesinde de olsa arada sistem tutarsızdır. Örneğin ana dosyada COL değeri değiştirildiği halde indekste hâlâ eski değer durabilir. İki seçenek vardır:

- Güncellemeler çok sıkı (tight) yapılır; bu, güncellemelerde gecikme demektir.
- Daha serbest bırakılır; bu kez doğruluk açısından kısa süreli tutarsızlığa katlanılır.

Bu bir ödünleşimdir (trade-off).

**İkinci bedel, yer kaybı.** İndeks, tablonun nitelik sayısı oranında yer kaplar. 10 nitelikli bir tabloda indeks yalnız bir niteliği ve yanında 4 ya da 8 baytlık bir ofseti içerdiği için ana dosyanın yaklaşık onda biri kadardır. Hoca yer kaybını çok büyük sorun saymadı; veri tekrarını daha büyük sorun olarak gördü.

Gerçekçi düşünmek gerekir: slayttaki 10 kayıt temsilidir, gerçek dosya 10 milyon kayıtlı olabilir. 100 MB'lık bir dosyanın onda biri kadar, 10 MB'lık ek bir dosya oluşturmak ve bunu yönetmek ayrı bir yüktür.

**Fayda.** Bu masrafa sıralama için girilir. Küçük indeks dosyası sıralanınca ikili arama ya da B-tree kullanılabilir. Bu, yüz binlerce, milyona yakın kat hızlanma demektir. Büyük ana dosyayı sıralı tutmak ise çok pahalıdır, çünkü araya kayıt eklemek için bütün kayıtları kaydırmak gerekir. İndekste de benzer masraflar vardır, ama dosya küçük olduğu için katlanılabilir düzeydedir. Ana dosyalar çok nadir durumlar dışında sırasızdır; ama işlemler hep sıralama üzerine döner. Hangi nitelik üzerinde arama yapılıyorsa yalnız o kısım sıralanır ve ofsetlerle ana dosyaya gidilir. Basit indeksin ana fikri budur.

## 11. Seçicilik: İndeks Her Zaman Kullanılmaz

Bir indeksin var olması, her zaman kullanılacağı anlamına gelmez. İndeks üzerinden ulaşılacak kayıtlar çok sayıdaysa ana tabloyu doğrudan taramak daha iyidir. Örneğin kayıtların %80'i Symphony 9 ise ve Symphony 9 aranıyorsa, indeks üzerinden tek tek ana dosyaya gitmek yerine tablo taranır.

Bu karar için gereken istatistikler veritabanının kataloğunda tutulur. Katalog, aranan niteliğin değer dağılımını bilir. Değer kayıtların %80-90'ında geçiyorsa sistem indekse hiç gitmez ve heap dosyasında tam tablo taraması (table scan) yapar. Aksi halde indeks kullanılır.

> **Hocanın vurgusu:** "İndeks var, hemen indeksi kullanalım" diye körü körüne bir yaklaşım yoktur. Bu analizler sistemi karmaşıklaştıran şeylerdir.

## 12. Disk Sayfalarıyla İndeksin Faydası

Hoca indeksin faydasını daha fiziksel bir örnekle gösterdi (ekrandan, 01:00:00).

Önce disk sayfası kavramını hatırlattı. Disk sayfası (blok), ana hafıza ile disk arasındaki iletişim birimidir. Diskten tek bir tamsayı bile okunacaksa yalnız o tamsayı getirilemez; onu içeren sayfa (4 KB, 8 KB gibi) ana hafızaya getirilir. Örneğin 4096 baytlık bir sayfaya orta boyda birçok kayıt sığar. İndeks dosyası daha az nitelik içerdiği için aynı büyüklükteki bir sayfaya ana dosyaya göre daha çok indeks kaydı sığar.

Slayttaki varsayım: Bir disk sayfası 2 veri kaydı ya da 5 indeks kaydı tutar.

Ana dosya (Personel), sayfalara bölünmüş haliyle:

| Sayfa | Kayıtlar (şehir, ad, yaş) |
|---|---|
| 1 | Alaska, bob, 12 / Alaska, george, 28 |
| 2 | Boston, david, 48 / California, hellen, 20 |
| 3 | California, jack, 37 / Florida, frank, 10 |
| 4 | Florida, charles, 4 / Indiana, joe, 12 |
| 5 | Ohio, alice, 23 / Ohio, david, 36 |

Ad indeksi: Alice, Bob, Charles, David, David (1. sayfa); Frank, George, Hellen, Jack, joe (2. sayfa). Her satır ana dosyadaki ilgili kayda işaret eder.

Üç sorgu incelendi:

- `Select age From Personel Where name="Alice"`
- `Select age From Personel Where name="Cyrus"`
- `Select age From Personel Where name="David"`

**Alice, indekssiz:** Ad niteliği benzersiz değildir; katalogdaki şema bilgisinden de bu öğrenilebilir. Bu yüzden ilk Alice bulunsa bile diğer sayfalara bakmak gerekir. Bütün tablo taranır: 5 sayfa, 5 disk erişimi.

**Alice, indeksli:** İndeksin 1. sayfası okunur. İndeks ada göre sıralı olduğu için başka Alice varsa hemen yanında olurdu; yoktur. Ofsetle ana dosyadaki tek sayfaya gidilir. Toplam 2 disk erişimi. İndeks 5'e karşı 2 ile yarıdan iyi bir kazanç sağladı.

**Cyrus, indeksli:** Cyrus olsa yalnız indeksin 1. sayfasında, Charles ile David arasında olabilirdi. Orada yoktur, demek ki tabloda da yoktur. 1 disk erişimi yeter. İndekssiz durumda Cyrus'un olmadığını anlamak için bütün dosya taranır (5 erişim). Fark 1'e 5 oldu.

**David, indeksli:** İndekste iki David vardır. İndeks sayfası (1) ve iki David'in bulunduğu iki veri sayfası (2) okunur: 3 disk erişimi. İndekssiz yine 5. Kazanç 3'e 5'e indi.

Aranan değer ne kadar çok tekrar ederse indeksin elverişliliği o kadar azalır. Bütün kayıtlar David olsaydı indeks üzerinden gereksiz yere ana dosyaya gidilirdi. Buna indeksin **seçiciliği (selectivity)** denir. Kayıtların %90'ı David ise tam tarama tercih edilir.

Bu örnekte indeks yalnız 2 sayfa olduğu için ikili aramanın katkısı görünmedi. İndeks 200 sayfa olsaydı Alice'e $\log_2 200 \approx 7{,}6$, yani 7-8 adımda ulaşılırdı. Ana dosya da o oranda (5/2 kat) daha çok sayfa olurdu.

Sonuç: İndeks kullanmak çoğu zaman, her zaman değil, sorguları hızlandırır. Niteliğin seçiciliği yüksekse, yani birincil anahtar ya da az tekrarlı bir nitelik aranıyorsa, indeks çok avantajlıdır. Veritabanlarının hızlı çalışması indeksler sayesindedir.

Slaytlarda bundan sonra indeks çeşitleri ve matematiksel örnekler vardı; hoca bunları geçti. Ekranda kısa süre görünen karşılaştırma slaytında (ekrandan, 01:05:00) seyrek (sparse) ve yoğun (dense) indeks ile kümelenmiş (clustered) ve kümelenmemiş indeks maddeleri yer alıyordu; derste açıklanmadı.

## 13. Ağaç Yapılı İndekslere Giriş

Aradan sonra hoca ağaç yapılı indekslere geçti (ekrandan, 01:25:00). Bir indeks ağacında yapraklar ve yaprakların üstünde iç (internal) düğümler vardır. Bu düğümlerin her biri bir disk sayfasıdır. İçlerinde anahtar ve kayıt kimliği (record id, rid) yani ofset bulunur. Ofset ya dosyanın başından itibaren bayt ofsetidir ya da kaydın bulunduğu sayfanın numarası ile o sayfa içindeki ofsettir. Fiziksel gerçekleme farklı olabilir.

Slayta göre herhangi bir indekste bir data entry $k^*$ için üç seçenek vardır:

- **Anahtar değeri k olan veri kaydının kendisi.** Bu durumda indeks dosyası aynı zamanda veri dosyasıdır; hem yerleşim hem erişim organizasyonudur. Dersin başındaki dört dosya türünden B-tree dosyası budur. Yapraklarda ofset değil kaydın kendisi bulunur, başka bir dosyaya gitmeye gerek kalmaz. Ama yapraklar çoğalır ve ağacın yüksekliği artar. Bu, fiziksel tasarımdaki ayarlardan biridir.
- **<k, rid>:** Anahtar ve kaydın kimliği. Birincil indekste kullanılır.
- **<k, rid listesi>:** Anahtar ve o anahtarı taşıyan kayıtların kimlik listesi. İkincil indekste kullanılır.

Bu seçim, kullanılan indeksleme tekniğinden bağımsızdır. Teknik ağaç tabanlı ya da hash tabanlı olabilir. Aynı esaslar hash için de geçerlidir, ama hash'in iç yapısı ağaçtan tamamen farklıdır. Ağaç yapılı teknikler hem aralık hem eşitlik aramalarını destekler. Bir de daha statik bir yapı olan ISAM vardır; B+ ağacı ise dinamiktir ve ekleme/silmelere uyum sağlar.

**Aralık araması örneği (slayt):** "GPA'sı 3.0'dan büyük bütün öğrencileri bul." Dosya GPA'ya göre sıralıysa indekse gerek yoktur: ikili aramayla 3.0 bulunur, sonra dosyanın sonuna kadar okunur. Ama aynı fikirle her adımda ikiye bölmek yerine $k$'ya bölmek mümkündür; B-tree bunu sağlar. İndeks dosyasından arama yolları ana veri dosyasına yönlendirir. Hoca ISAM'ı atlayarak doğrudan B+ ağacına geçti.

## 14. B+ Ağacı

Slayttaki maddeler (ekrandan, 01:30:00):

- B+ ağacı en yaygın kullanılan indekstir.
- Ekleme/silme maliyeti $\log_F N$'dir ve ağaç yükseklik dengeli tutulur. $F$ fan-out, $N$ yaprak sayfası sayısıdır.
- Kök dışında en az %50 doluluk vardır. Her düğüm $d \le m \le 2d$ kayıt içerir. $d$ parametresine ağacın derecesi (order) denir.
- Eşitlik ve aralık aramalarını verimli destekler.
- İç düğümler indeks girişleridir (doğrudan arama için), yapraklar data entry'lerdir ve birbirine bağlıdır ("sequence set").

**Fan-out.** $F$, bir disk sayfasından çıkan işaretçi sayısıdır; başka bir deyişle bir sayfadaki <anahtar, işaretçi> çiftlerinin sayısıdır. Anahtar bir tamsayı ya da varchar(10) olabilir; 4, 8, 10, 20 bayt. İşaretçi de benzer büyüklüktedir. Çift 20-30 bayt civarındadır. 4 KB yani 4096 baytlık bir sayfa 20 bayta bölünürse yaklaşık 200 çıkar. Tipik fan-out değerleri 200, 300, 400, 500'dür.

Bunun etkisi büyüktür. 10.000 kayıt için:

- $\log_2 10000 \approx 13{,}3$. $2^{10} = 1024$, $2^{11} = 2048$, $2^{12} = 4096$, $2^{13} = 8192$; yaklaşık 13-14 adım gerekir.
- $\log_{500} 10000 \approx 1{,}48$. $500^2 = 250.000$ zaten 10.000'i geçtiği için 2 adım yeter.

Fan-out'un 2 değil de 300-400 olması logaritmik ölçekte büyük bir uçurum yaratır. Gerçek zamanlı sistemleri mümkün kılan budur.

**Yer verimliliği.** Bunun bir bedeli vardır. Her düğüm $d$ ile $2d$ arasında kayıt tutar. $2d$, sayfa kapasitesidir: 4 KB'lık sayfa çift büyüklüğüne bölünerek bulunur. $d$ bunun yarısıdır. Bütün sayfalarda $m = d$ olursa doluluk %50 (en kötü durum), $m = 2d$ olursa %100'dür. Deneysel ortalama yaklaşık %67'dir. Yer kaybı ve veri tekrarının getirdiği tutarsızlık sorununa rağmen sağlanan hız bunların hepsini fazlasıyla karşılar.

**Toplu yükleme (bulk loading).** Veri önceden hazırsa önce sıralanır, sonra ağaca tek seferde yüklenir. Ağaç %100'e yakın dolulukla kurulabilir. Veri tek tek geliyorsa ağaç adım adım eklemelerle büyür ve doluluk düşer.

**B-tree mi B+-tree mi?** Literatürde bu adlar için tam bir standart yoktur. Kitaplarda B+-tree çoğu zaman yaprak düğümleri arasında bağlantı olan yapıyı ifade eder, ama bazı kaynaklar aynı yapıya B-tree der. Hoca buna takılmamak gerektiğini söyledi. Slayttaki B+ ağacında yapraklar birbirine bağlıdır, bir bağlı listeye benzer. Ama bu listede baştan tarama yapılmaz; iç düğümler indeks görevi görür. Her adımda $k$ yoldan birine gidilerek $1/k$'lık kısma inilir; $\log_k$ maliyet buradan gelir.

## 15. B+ Ağacında Arama

Slayttaki örnek ağaç (ekrandan, 01:40:00):

```text
Kök: [13 | 17 | 24 | 30]

Yapraklar (soldan sağa, birbirine bağlı):
[2* 3* 5* 7*]  [14* 16* _ _]  [19* 20* 22* _]  [24* 27* 29* _]  [33* 34* 38* 39*]
```

Anahtar burada örneğin yaş olabilir; ağaç yaşa göre kurulmuştur. Arama, ekleme ve silme her zaman kökten başlar. Her sayfanın içindeki değerler sıralıdır, yapraklar da soldan sağa sıralıdır. Bu ağaç sıralama esaslı bir veri yapısıdır.

Gerçekte bir düğümde 3-4 değil, 300-500 kayıt bulunur. Bir düğüm ana hafızaya getirildikten sonra içinde yerel olarak ikili arama yapılır. Sonraki adım yeni bir disk erişimidir.

- **5 aranıyor:** Kökte 5, 13'ten küçüktür; 13'ün soluna inilir. Sol tarafta küçükler, sağ tarafta büyük eşitler vardır (eşitlik ya sağa ya sola verilir, tutarlı olmak gerekir). 5 ilk yaprakta bulunur. 2 disk erişimi.
- **15 aranıyor:** 13 ile 17 arasındaki yaprağa inilir.
- **24 ve üstü aranıyor (aralık sorgusu):** Kökten 24'ün yaprağına inilir, oradan yaprak bağlantılarıyla sağa doğru 24'ten büyük kayıtların hepsi okunur.

> **Ders sonrası not:** Hoca 15'in o yaprakta bulunduğunu söyledi. Slayttaki dipnotun belirttiği gibi 15 ağaçta yoktur: [14, 16] yaprağına inildiğinde 15'in olmadığı kesinleşir.

Hoca bu örnekte derecenin 5 gibi görünmesine dair kısa bir karışıklık yaşadı. Slayttaki ağaçta bir düğüm en fazla 4 kayıt tutar; yani $d = 2$, $2d = 4$'tür.

İndeksle aralık sorgusu birkaç disk erişimiyle cevaplanır. İndeks olmasaydı ana dosyanın tamamı taranırdı; bu da 3 sayfa değil, belki yüzlerce sayfa olurdu.

## 16. Pratikte B+ Ağacı

Slayttaki tipik değerler (ekrandan, 01:50:00 ve altyazı):

- Tipik derece 100, tipik doluluk %67.
- Ortalama fan-out 133.
- Yükseklik 4: $133^4 = 312.900.721$ kayıt (yaklaşık 312,9 milyon).
- Yükseklik 3: $133^3 = 2.352.637$ kayıt (yaklaşık 2,35 milyon).

Sayfa büyüklüğü veritabanı kurulurken ayarlanabilir ya da işletim sisteminin varsayılan sayfa büyüklüğüne göre belirlenir: 8, 16, 32 KB olabilir. Sayfa büyüdükçe fan-out da büyür. Yükseklik, yaprakların üstündeki seviye sayısıdır. Kökten başlayarak her seviyede 133 alt ağaca dallanılır.

> **Ders sonrası not:** Hoca yükseklik 4 için önce "312 bin kayıt" dedi. Doğrusu $133^4 \approx 312{,}9$ milyon kayıttır. Hoca hemen sonra "300 milyon kayıt" diyerek bunu düzeltti.

Yani 300 milyon kayıttan birine ya da küçük bir aralığa en fazla 3-4 disk erişimiyle ulaşılır. Bu en kötü durumdur. Arka planda bir de tampon (buffer, cache) organizasyonu vardır. Kök ve köke yakın düğümler çoğu zaman zaten tamponda, yani ana hafızadadır. Slayttaki değerler (ekrandan, 01:50:00):

| Seviye | Sayfa sayısı | Büyüklük |
|---|---|---|
| 1 | 1 | 8 KB |
| 2 | 133 | 1 MB |
| 3 | 17.689 | 133 MB |

133 MB bellek ayrılırsa ağacın üst üç seviyesinin bütün sayfaları ana hafızada tutulabilir. Yüksekliği 4 olan ağaçta bu üç adım bellekte geçer, geriye 1-2 disk erişimi kalır. Hoca ortalamanın 1-1,5 erişim civarında olacağını söyledi. Ağacın yüksekliği hiçbir zaman 10-20 olmaz; 300 milyon kayıt zaten gigabaytlar tutan bir dosyadır.

Bu imkana ek olarak B+ ağacı aralık sorgularını da destekler: 24'ün yaprağına gelindikten sonra 24'ten büyüklerin hepsi sırayla oradadır. Hash'te bu imkan yoktur; hash avantajını burada kaybeder.

## 17. B+ Ağacına Ekleme

Slayttaki algoritma (ekrandan, 01:50:00):

- Doğru yaprak $L$ bulunur.
- Data entry $L$'ye konur.
  - $L$'de yer varsa iş biter.
  - Yoksa $L$ bölünür ($L$ ve yeni düğüm $L2$). Kayıtlar eşit dağıtılır, orta anahtar yukarı kopyalanır (copy up). $L2$'ye işaret eden indeks girişi $L$'nin ebeveynine eklenir.
- Bu özyinelemeli olabilir: bir iç düğümü bölmek için kayıtlar eşit dağıtılır, ama orta anahtar yukarı itilir (push up). Yaprak bölünmesiyle farkı budur.
- Bölünmeler ağacı "büyütür"; kök bölünürse yükseklik artar. Ağaç ya genişler ya da tepeden bir seviye uzar.

**15 ekleme.** Ana dosyaya 15 yaşında biri eklendi. Yaş indeksinin ana dosyayla tutarlı olması için 15 indekse de eklenmelidir; hemen ya da biraz gecikmeli. Kökten başlanır: 15, 13 ile 17 arasındadır. [14, 16] yaprağına gelinir. Yaprakta 4 yer, 2 boşluk vardır. 15 yazılır: [14, 15, 16]. Aynı değerler de gelebilir.

**8 ekleme** (ekrandan, 01:55:00). Ana dosyaya 8 yaşında biri eklendi. Kökten başlanır, 8 ilk yaprağa gider: [2, 3, 5, 7]. Yaprakta yer yoktur.

İlk akla gelen, sıralılığı korumak için kayıtları sağa kaydırıp 8'i yerleştirmektir. Bu yerel olarak sorunu çözer, ama uzun vadede geçerli değildir. Komşu yapraklar da doluysa en kötü durumda bütün kayıtlar sağa kayar. Bu, sıralı dosyada başımızı ağrıtan sorunun aynısıdır: "İndeks kullanmayayım, dosyayı sıralı tutayım" dendiğinde yeni kayıtları araya sıkıştırmak için diğerlerini kaydırmak gerekir.

Olayı yerel tutmak için yaprak bölünür (split):

- Hayali olarak [2, 3, 5, 7, 8] düşünülür ve ortadan ikiye bölünür: [2, 3] ve [5, 7, 8]. Ortadaki elemanın hangi tarafa gideceği bir kez kararlaştırılır ve hep öyle yapılır; bu örnekte küçükler sola, büyükler sağa gitmiştir.
- İki yaprağı ayırt edecek bir anahtar ebeveyne eklenmelidir. 4 de olabilirdi, ama sağ kardeşin en küçük değeri olan 5 seçilir. 5 yukarı kopyalanır.
- Ebeveyn (kök) [13, 17, 24, 30] doludur. Hayali olarak [5, 13, 17, 24, 30] olur ve o da bölünür: [5, 13] ve [24, 30]. İki kardeşi ayıracak anahtar 17'dir. 17 bir üste itilir ve yeni bir kök oluşur.

Sonuç ağacı (ekrandan, 01:55:00):

```text
Kök: [17]
İç düğümler: [5 | 13]            [24 | 30]
Yapraklar: [2* 3*] [5* 7* 8*] [14* 16*] [19* 20* 22*] [24* 27* 29*] [33* 34* 38* 39*]
```

Ağacın yüksekliği 2'den 3'e çıktı. Yükseklik yalnız kök bölündüğünde artar.

İç düğümde 17 yukarı çekildi ve iç düğümden silindi; iki yerde de durabilirdi, ama yer kaplamasın diye silinir. Yapraktaki 5 ise silinmedi, silinmesi de yanlış olurdu. Yapraktaki değerler verinin varlığını gösterir: 5 yaşında biri gerçekten vardır. İç düğümlerdeki anahtarlar ise yalnız arama kontrolü içindir. Çoğu zaman yaprak değerlerinin tekrarıdır, bazen de yapraktan silinmiş ama iç düğümde kalmış bir değer olabilir. İç düğümdeki 17, 17 yaşında biri olduğu anlamına gelmez.

> **Hocanın vurgusu:** B+ ağacı her zaman dengelidir. İkili arama ağacındaki gibi bir tarafa doğru meyletmez. Kökten bütün yapraklara olan uzaklık her zaman aynıdır. Bunu sağlayan split'tir.

Yükseklik 3 olunca arama biraz daha pahalılaştı: 24 aranırsa kök, iç düğüm ve yaprak olmak üzere 3 disk erişimi gerekir (tampon dikkate alınmazsa). Tampon varsa yine 1 disk erişimine iner.

## 18. Yeniden Dağıtım

8'i eklerken split yapmadan bir yol var mı? Vardır: yeniden dağıtım (redistribution). Split birçok işlem gerektirir: yeni sayfa ayırmak, yeni kök eklemek. Ayrıca yer verimliliğini düşürür: tam dolu bir sayfanın yerine iki yarı dolu sayfa çıkar. Ortalama doluluğun %67 olmasının nedeni bu split'lerdir.

Yeniden dağıtım, kaydırma ile split arasında orta bir yoldur: komşu yaprağa bakılır, müsaitse yardım eder. Örnekte sağ komşu [14, 16] yaprağında boşluk vardır. 8 oraya yazılabilir: [8, 14, 16]. Ama bu durumda ebeveyn de güncellenmelidir. Kökteki 13 ayırıcısı 8 olmalıdır, çünkü sağ taraf "büyük eşit" tarafıdır. Ayırıcı 13 kalırsa, örneğin 10 arandığında o yaprağa hiç gidilmez ve 8 kaybolur.

Yeniden dağıtım her zaman mümkün değildir. Komşu da doluysa daha uzağa bakmak ya da kaydırmak gerekir; bunun da maliyeti vardır. Bu karşılaştırmalar sistem tasarımının konusudur. Yapılamıyorsa split yapılır.

Slayttaki notlar (ekrandan, 01:55:00): Kökün bölünmesi yüksekliği artırdı. Bu örnekte split, kayıtları yeniden dağıtarak önlenebilirdi; ancak bu pratikte genellikle yapılmaz.

## 19. B+ Ağacından Silme

Silme daha karmaşıktır ve sistemler çoğu zaman hemen silme işlemini tam olarak yapmaz. Sayfa alt sınırın altına düşmüyorsa silme yalnız kaydın kaldırılmasıdır.

Senaryo: Sonuç ağacından 8 silinir; [5, 7] kalır, sınırın altına düşülmez. Ardından 7 de silinir; [5] kalır ve alt sınırın ($d = 2$) altına düşülür. Bu durumda yaprak kardeşiyle birleşmelidir (merge): 5 ya sol kardeşle birleşerek [2, 3, 5] olur ya da sağ kardeşe aktarılır. Birleşme yukarıdaki düğümlerde de birleşmelere yol açabilir. En kötü durumda kökün iki çocuğu birleşir, kök kalkar ve yükseklik bir azalır.

Birleşme yer verimliliğini artırır, boşluklar dolar. Ama split gibi pahalıdır, çünkü sayfalarla oynanır. Hoca, büyük bir veri yığınıyla çalışırken programın bazen donmasını buna benzetti: arka planda indeks sayfaları yeniden düzenleniyor olabilir.

Sorun şudur: 7 silinip birleşme yapıldıktan hemen sonra 7 yeniden eklenirse ya da birkaç kayıt eklenirse yine split gerekir ve yükseklik yeniden artar. Bu yüzden birleştirmeyi hemen yapmak yerine ertelemek tercih edilir. Düğüm biraz boş kalır, yer verimi düşer, ama tehlikeli masraflardan kaçınılır. Dönemsel olarak (örneğin 3 saatte, 5 saatte, günde bir) bakılır. Doluluk %30-40'a düşmüşse yapı kenara çekilip bakım yapılır ve doluluk yeniden %70'lere çıkarılır. Bu sırada gelen eklemeler biraz bekleyebilir.

Bu ayarlar veritabanı ince ayarının (database tuning, fine tuning) konusudur. Kararları ya veritabanı yöneticisi verir ya da veritabanındaki yardımcı araçlar (utility) otomatik yapar.

Slaytın son kısmında (ekrandan, 02:10:00) şu özet maddeler vardı: B+ ağacı dinamik bir yapıdır; ekleme ve silmeler ağacı yükseklik dengeli bırakır, maliyet $\log_F N$'dir; yüksek fan-out sayesinde derinlik nadiren 3-4'ü geçer; neredeyse her zaman sıralı dosya tutmaktan daha iyidir; ortalama doluluk %67'dir; anahtar sıkıştırma fan-out'u artırıp yüksekliği azaltır; toplu yükleme, büyük bir veri kümesi için tekrarlı eklemeden çok daha hızlıdır. Hoca bunları ayrıntılı anlatmadı ve öğrencilerin üzerinden geçmesini istedi. Toplu yüklemede doluluğun %100'e çıkabildiğini tekrar hatırlattı.

## 20. İndeksleme Bir Araştırma Alanı

Hoca, indeks konusunun hem klasik hem de çok güncel olduğunu söyledi. SQL ya da NoSQL, günümüzün popüler veritabanlarının hız konusundaki temel araştırma konularının başında indeksler gelir. İndeks yalnız tek bir nitelik üzerinde olmayabilir. Birçok nitelik üzerine kurulan indeksler çok boyutlu (multi-dimensional), uzamsal ve zaman-uzamsal indeksler gibi yapılara yol açar; bunlar da güncel araştırma konularıdır. Hash organizasyonları da ayrı ve kapsamlı bir konudur.

Bu ders kapsamında fiziksel konulara pek girilmiyordu; bu bölüm, arka planda işlerin nasıl döndüğüne dair bir başlangıç olarak sunuldu.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Yukarıdaki çalışan tablosunda numarası 0847 olan çalışanın unvanı nedir? Arama anahtarı hangisidir?

> **Çözüm:** Arama anahtarı Number'dır. 0847 numaralı satırda Title = Instructor'dır. Numara üzerinde organizasyon yoksa bütün dosya taranır; dosya numaraya göre sıralıysa ikili arama, numara üzerinde B-tree ya da hash varsa doğrudan erişim kullanılır.

**Soru 2** (ekrandan, 00:20:00): Aynı tabloda unvanı "Analyst" olan çalışanların adları nedir? Bu sorgu hangi tür aramadır?

> **Çözüm (tablodan okundu):** Tammy Boger, David Caudle, Randy Wheeler. Bu, ikincil (birincil olmayan) anahtar üzerinde bir nokta sorgusudur ve birden çok kayda erişir. Unvan üzerinde hash ya da B-tree indeksi kullanılabilir.

**Soru 3** (derste sözlü, 00:22:17): Kayıtlar numaraya göre sıralı değilse ve hiçbir organizasyon yoksa 847 numaralı kayıt nasıl bulunur?

> **Çözüm:** Sıralı arama dışında çare yoktur. Kayıtlara tek tek bakılır ve dosyanın tamamı okunur.

**Soru 4** (derste sözlü, 00:27:34): Maaşı 30.000 ile 40.000 arasında olanları bulmak için hash mi B-tree mi kullanılmalıdır?

> **Çözüm:** B-tree. Bu bir aralık sorgusudur. Hash yalnız tek bir değeri bir konuma eşler; aralık için her değeri ayrı ayrı hash'lemek gerekir.

**Soru 5** (derste sözlü, 00:45:58; tablo ekrandan, 00:40:00): Müzik kayıtları dosyasında Composer niteliği üzerine basit indeks oluşturun.

> **Çözüm (derste yalnız Beethoven satırları okundu; tamamı tablodan çıkarıldı):** Değerler alınır, sıralanır ve yanına ofset yazılır:
>
> | Composer | offset |
> |---|---|
> | Beethoven | 62 |
> | Beethoven | 152 |
> | Beethoven | 241 |
> | Beethoven | 382 |
> | Corea | 117 |
> | Dvorak | 338 |
> | Prokofiev | 17 |
> | Rimsky | 285 |
> | Springstee | 196 |
> | Sweet | 427 |
>
> Composer benzersiz olmadığı için bu bir ikincil indekstir.

**Soru 6** (derste sözlü, 00:49:14): "Beethoven'ın Symphony 9 kayıtlarının hepsini bul" sorgusu iki indeksle nasıl yanıtlanır?

> **Çözüm:** Besteci indeksinden Beethoven için {62, 152, 241, 382}, eser adı indeksinden Symphony9 için {152, 241, 338} alınır. Kesişim {152, 241}'dir; ana dosyada yalnız bu iki ofsete gidilir (sanatçılar Giulini ve Karajan).

**Soru 7** (ekrandan, 01:00:00): Bir disk sayfası 2 veri kaydı ya da 5 indeks kaydı tutuyor. Aşağıdaki sorgular için indeksli ve indekssiz disk erişimi sayısı nedir?
`Select age From Personel Where name="Alice"`, `... name="Cyrus"`, `... name="David"`

> **Çözüm (derste verildi):** İndekssiz: ad benzersiz olmadığı için üç sorguda da 5 veri sayfasının hepsi okunur (5 erişim). İndeksli: Alice için 1 indeks + 1 veri sayfası = 2; Cyrus için yalnız 1 indeks sayfası = 1 (kayıt yok); David için 1 indeks + 2 veri sayfası = 3.

**Soru 8** (ekrandan, 01:40:00): Örnek B+ ağacında (kök 13, 17, 24, 30) 5, 15 ve 24'ten büyük eşit bütün kayıtlar nasıl aranır?

> **Çözüm:** 5: kökte 13'ün soluna inilir, ilk yaprakta bulunur (2 erişim). 15: 13 ile 17 arasındaki [14, 16] yaprağına inilir; 15 orada olmadığı için ağaçta yoktur. $\ge 24$: 24'ün yaprağına inilir ([24, 27, 29]), oradan yaprak bağlantılarıyla sağa doğru [33, 34, 38, 39] de okunur.

**Soru 9** (ekrandan, 01:55:00): Aynı ağaca 8* eklenince ağaç nasıl değişir?

> **Çözüm (derste verildi):** [2, 3, 5, 7] yaprağı dolu olduğu için [2, 3] ve [5, 7, 8] diye bölünür, 5 yukarı kopyalanır. Kök [5, 13, 17, 24, 30] olacağı için o da bölünür: [5, 13] ve [24, 30]; 17 yukarı itilir ve yeni kök olur. Yükseklik 1 artar. Yeniden dağıtımla 8 sağ komşu yaprağa ([8, 14, 16]) konup kökteki 13 ayırıcısı 8 yapılarak split önlenebilirdi; slayta göre bu pratikte genellikle yapılmaz.

**Soru 10** (derste sözlü, 01:29:50): 10.000 kayıt için ikili arama ile fan-out'u 500 olan bir B+ ağacında kaç adım gerekir?

> **Çözüm:** $\log_2 10000 \approx 13{,}3$, yani yaklaşık 13-14 adım. $\log_{500} 10000 \approx 1{,}48$; $500^2 = 250.000 > 10.000$ olduğundan 2 adım yeter.

## Dersin Toparlaması

Bu derste veritabanının fiziksel tarafına giriş yapıldı. Disk bellekten çok yavaş olduğu ve iletişim sayfalarla yapıldığı için, büyük verinin hızlı sorgulanması disk tabanlı veri yapılarına, yani indekslere dayanır. Dosyalar heap, sıralı, hash ya da B-tree olarak organize edilebilir. Basit indeks, bir niteliğin değerlerini ofsetleriyle birlikte sıralı tutan küçük bir yardımcı dosyadır. Benzersiz nitelik üzerinde birincil, tekrarlı nitelik üzerinde ikincil indeks kurulur. İndeks veri tekrarı ve yer maliyeti getirir, ama sağladığı hızlanma bunları fazlasıyla karşılar. Değer çok tekrarlıysa (seçicilik düşükse) tam tarama daha iyi olabilir; bu kararı sistem katalog istatistiklerine göre verir.

İkinci bölümde B+ ağacı ele alındı. Yüksek fan-out sayesinde yüz milyonlarca kayda 3-4, tampon yardımıyla pratikte 1-2 disk erişimiyle ulaşılır. Ağaç split ile her zaman dengede kalır. Kök bölündüğünde yükseklik artar. Silmede gereken birleştirmeler pahalı olduğu için çoğu zaman ertelenir. Hash nokta sorgularında daha hızlıdır, ama aralık sorgularını yalnız B+ ağacı destekler.
**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
