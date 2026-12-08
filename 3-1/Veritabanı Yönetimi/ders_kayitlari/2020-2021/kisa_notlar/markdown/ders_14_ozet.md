# Ders 14 Çalışma Özeti: Dosya Organizasyonu, Basit İndeksleme ve B+ Ağacı

## Genel Konular

- Veritabanının fiziksel tarafı ve disk
  - Şimdiye kadar mantıksal tasarım (tablolar, SQL, prosedürler) görüldü. Bu derste bir sorgunun arka planda nasıl çalıştığına ve verinin diskte nasıl saklandığına bakılır.
  - Veritabanı ana hafızaya sığmadığı için HDD ya da SSD üzerinde dosyalarda tutulur. Disk, ana hafızaya göre çok yavaştır: HDD erişimi milisaniye, ana hafıza nanosaniye mertebesindedir (yaklaşık $10^6$ kat). SSD için hoca yaklaşık 100 kat yavaşlık verdi.
  - Disk ile ana hafıza arasındaki iletişim birimi blok ya da sayfadır (page, tipik 4 KB, 8 KB). Bir bayt bile okunacaksa onu içeren sayfanın tamamı belleğe getirilir.
  - Büyük verinin diskte düzenli saklanması ve hızlı erişilmesi için disk tabanlı veri yapıları kullanılır. Bu konunun adı indekslemedir.
- Arama problemi (ekrandan, 00:20:00)
  - Örnek tablo: çalışan adı, numara, unvan, bölüm, yönetici, maaş.
  - "Numarası 0847 olan çalışanın unvanı nedir?" sorgusunda arama anahtarı (search key) numaradır. Veri yapısı numara üzerinde gerekir, unvan üzerinde değil.
  - "Analistlerin adları nedir?" sorgusu birincil olmayan (ikincil) anahtar üzerinde aramadır ve daha yaygındır. Birden çok kayda erişilir.
- Dosya organizasyonu türleri
  - Heap dosyası: kayıtlar sırasız, sona eklenir ya da silinmeden kalan boşluklara yazılır.
  - Sıralı dosya: kayıtlar bir niteliğe göre sıralıdır.
  - Hash dosyası: kaydın yeri bir hash fonksiyonuyla belirlenir.
  - B-tree dosyası: kayıtlar ağaç yapısına göre yerleştirilir.
  - Her organizasyon hem verinin yerleştirilmesini hem de erişimini düzenler.
- Arama yöntemlerinin maliyeti
  - Hiçbir organizasyon yoksa tek çare sıralı taramadır (tüm dosya okunur).
  - Dosya arama anahtarına göre sıralıysa ikili arama ile $\log_2 n$ adım yeterlidir. Ama disk için bu yeterince iyi değildir.
  - B-tree her adımda $k$ (fan-out) yoldan birine giderek $\log_k n$ adımda hedefe ulaşır.
  - Hash, anahtarı doğrudan fiziksel konuma eşler, nokta sorgusunu tek adımda çözer.
- Nokta sorgusu ve aralık sorgusu
  - Nokta sorgusu (point query, equality search): tek bir değere eşitlik. Hash ve B-tree ikisi de uygundur.
  - Aralık sorgusu (range query): örneğin maaşı 30.000 ile 40.000 arasında olanlar. Hash burada işe yaramaz, her değer için ayrı ayrı hash hesaplamak gerekir. Aralık sorgularında kullanılabilen tek indeks yapısı B-tree'dir (sıralı dosyada ikili arama da aynı mantıkla çalışır).
- Basit indeks (simple index) (ekrandan, 00:35:00)
  - İndeks, veri dosyasına anahtar ve referans (<K,P>) çiftleriyle erişmeyi sağlayan bir yapıdır. Bu çiftlere data entry denir.
  - İki sınıf: basit indeksleme (anahtar-referans çiftlerinden oluşan sıralı dizi) ve çok seviyeli indeksleme (B-tree, B+-tree, R-tree gibi).
  - İndeks, dosyayı düzenlemeden dosya üzerinde sıralama sağlar. Ana dosya heap olarak serbest kalır, ekleme ve silme ucuzlar.
  - Bir dosya üzerinde birçok indeks olabilir. Bu, dosyaya birden çok erişim yolu demektir. Hangi indeksin kullanılacağı sorgudaki arama anahtarına bağlıdır.
- Birincil ve ikincil indeks (ekrandan, 00:40:00)
  - İndeks dosyasında iki alan vardır: indekslenen nitelik ve ana dosyadaki kaydın bayt ofseti. Kayıtlar niteliğe göre sıralanır.
  - Benzersiz (birincil anahtar olabilecek) nitelik üzerindeki indekse birincil indeks (primary index) denir.
  - Birincil anahtar olmayan nitelik (örneğin besteci, eser adı) üzerindeki indekse ikincil indeks (secondary index) denir. Bir değer birden çok ofsete karşılık gelir.
  - İki koşullu sorguda iki indeksten gelen ofset kümelerinin kesişimi alınır, ana dosyada yalnız o kayıtlara gidilir.
- İndeksin bedeli ve faydası
  - Bedel: veri tekrarı (güncellemede tutarsızlık riski) ve ek yer (10 nitelikli tabloda yaklaşık onda bir).
  - Fayda: küçük indeks dosyası sıralı tutulabilir. İkili arama ya da B-tree ile yüz binlerce kat hızlanma sağlanır.
- İndeksin faydası örneği (ekrandan, 01:00:00)
  - Bir disk sayfası 2 veri kaydı ya da 5 indeks kaydı tutar. 10 kayıtlık dosya 5 veri sayfası, ad indeksi 2 sayfadır.
  - Alice: indekssiz 5, indeksle 2 disk erişimi. Cyrus (yok): indekssiz 5, indeksle 1. David (iki kayıt): indekssiz 5, indeksle 3.
  - Değer tekrarı arttıkça indeksin yararı azalır. Buna seçicilik (selectivity) denir.
- B+ ağacı (ekrandan, 01:30:00)
  - Ağaç yapılı indeksler hem eşitlik hem aralık aramalarını destekler. ISAM statik, B+ ağacı dinamiktir.
  - Data entry için üç seçenek (ekrandan, 01:25:00): kaydın kendisi, <k, rid>, <k, rid listesi>.
  - Ekleme/silme maliyeti $\log_F N$ (F: fan-out, N: yaprak sayfası sayısı). Ağaç her zaman yükseklik dengelidir.
  - Kök dışındaki her düğüm en az %50 doludur: $d \le m \le 2d$. $d$ ağacın derecesidir (order).
  - Yapraklar birbirine bağlıdır (sequence set), iç düğümler doğrudan arama içindir.
- B+ ağacında arama, ekleme, silme
  - Arama her zaman kökten başlar. Düğüm içindeki anahtarlarla karşılaştırarak doğru alt ağaca inilir.
  - Ekleme: doğru yaprak bulunur. Yer varsa yazılır. Yoksa yaprak ikiye bölünür (split), sağ kardeşin en küçük anahtarı ebeveyne kopyalanır. Ebeveyn de doluysa iç düğüm bölünür, orta anahtar yukarı itilir. Kök bölünürse yükseklik bir artar.
  - Yeniden dağıtım (redistribution): komşu yaprakta yer varsa bölmeden kayıt aktarılır, ebeveyndeki ayırıcı anahtar güncellenir.
  - Silme: yaprak alt sınırın altına düşerse kardeşle birleştirme (merge) gerekir. Birleşmeler köke kadar gidebilir ve yüksekliği azaltabilir. Bu yüzden sistemler birleştirmeyi çoğu zaman erteler, dönemsel bakım yapar.

## Hocanın Özellikle Vurguladığı Kısımlar

- B-tree her yerde (ubiquitous) kullanılan temel veri yapısıdır
  - SQL ya da NoSQL bütün veritabanlarında, işletim sistemlerinde, hatta cep telefonlarında hızlı erişimi sağlar.
  - Hoca, B-tree'nin aralık sorguları için elimizdeki tek veri yapısı olduğunu birkaç kez söyledi.
- İndeksin sağladığı hızlanma birkaç kat değil, yüz binlerce kattır
  - İndeks olmadan büyük veride gerçek zamanlı sorgu mümkün değildir.
- Basit indeks oluşturma sınavda sorulabilecek bir beceridir
  - Nitelik değerleri alınır, sıralanır, yanına ofset adresleri yazılır.
- İndeks varsa her zaman kullanılmaz
  - Aranan değer kayıtların büyük kısmında (%80, %90) geçiyorsa tam tablo taraması daha hızlıdır. Sistem bu kararı katalogdaki değer dağılımı istatistiklerine göre verir.
- Split ve merge pahalıdır
  - Split yer verimliliğini düşürür (dolu bir sayfa iki yarı dolu sayfa olur), ama ağacı dengede tutan tek mekanizmadır.
- İndeksleme hem klasik hem güncel bir araştırma konusudur
  - Çok nitelikli, çok boyutlu, uzamsal ve zaman-uzamsal indeksler güncel konular arasındadır.

## Kısa Tekrar Notları

- Disk erişimi milisaniye, bellek erişimi nanosaniye. Disk-bellek iletişimi sayfa (blok) ile yapılır.
- Dosya organizasyonları: heap, sıralı, hash, B-tree.
- Organizasyon yoksa sıralı tarama, sıralıysa $\log_2 n$, B-tree ile $\log_F n$, hash ile tek adım.
- Hash yalnız nokta sorgusu, B-tree nokta ve aralık sorgusu.
- İndeks = sıralı <anahtar, ofset> çiftleri. Ana dosya heap kalır.
- Birincil indeks: benzersiz nitelik. İkincil indeks: tekrarlı nitelik, bir değere birden çok ofset.
- İki koşullu sorgu: iki indeksin ofset kümelerinin kesişimi.
- İndeksin bedeli: veri tekrarı (tutarsızlık riski) ve ek yer.
- Seçicilik düşükse (değer çok tekrarlıysa) tam tarama daha iyi olabilir.
- B+ ağacı: dengeli, $d \le m \le 2d$, en az %50 doluluk, ortalama yaklaşık %67.
- Tipik değerler: fan-out 133, yükseklik 4 ile yaklaşık 312,9 milyon, yükseklik 3 ile yaklaşık 2,35 milyon kayıt.
- Üst seviyeler tamponda tutulduğu için pratikte erişim 1-2 disk okumasıdır.
- Ekleme: yer yoksa split, yaprakta anahtar kopyalanır (copy up), iç düğümde yukarı itilir (push up). Kök split olursa yükseklik artar.
- Silme: alt sınırın altına düşen düğüm kardeşiyle birleşir. Pratikte çoğu zaman ertelenir.
- Toplu yükleme (bulk loading): veri önceden sıralanıp yüklenirse doluluk %100'e yaklaşır.

## Detaylı Açıklamalar

- Neden indeks? Gigabaytlarca veride birkaç tablo birleştiren karmaşık bir sorgu bile anında yanıt verir. Disk bellekten yaklaşık $10^6$ kat yavaş olduğu halde bunu sağlayan, arka plandaki indekslerdir. Ekrandaki çalışan tablosunda (ekrandan, 00:20:00) "numarası 0847 olan çalışanın unvanı" sorulduğunda arama numara üzerinde yapılır. Dosya numaraya göre ne sıralı ne de hash'li ise, sistemin yapabileceği tek şey bütün dosyayı baştan sona taramaktır. Dosya numaraya göre sıralıysa ortadaki kayda gidilir ve ikili arama yapılır; sabit uzunluklu kayıtlarda ortaya gitmek kolaydır. B-tree bu fikri genelleştirir: her adımda 2 yerine $F$ parçaya bölerek $\log_F n$ adımda sonuca ulaşır. Hash ise anahtarı fonksiyondan geçirip doğrudan bayt ofsetini verir.
- Nokta ve aralık sorgusu farkı. "Analistlerin adları" sorgusu hâlâ bir nokta sorgusudur; "Analyst" değeri hash fonksiyonuna verilip ilgili kayıtların ofsetleri bulunabilir. Ama "maaşı 30.000 ile 40.000 arasında olanlar" bir aralık sorgusudur. Hash ile bunu yapmak her olası maaş değeri için ayrı hash hesaplamak demektir. B-tree sıralama esaslı olduğu için aralığın başlangıcını bulup sıradaki kayıtları okumak yeterlidir. B-tree nokta sorgusunda hash kadar hızlı değildir (ağaç yüksekliği kadar adım), ama fark küçüktür.
- Basit indeksin yapısı (ekrandan, 00:40:00). Ana dosyada RecAdd (bayt ofseti), Label, ID, Title, Composer, Artist alanları vardır. LABEL indeksi, Label değerlerinin sıralanmış hali ve yanında kaydın ofsetidir: ANG 152, COL 338, COL 196, DG 382, DG 241, FF 427, LON 17, MER 285, RCA 62, WAR 117. Ofsetler dosyada saklanan bir nitelik değildir; slaytta yalnız gösterim için yazılmıştır. DG aranırsa indekste ikili arama yapılır, 241. bayta gidilir ve kayda doğrudan ulaşılır.
  - Ders sonrası not: hoca COL kayıtlarının ofsetlerini okurken "338 ve 388" dedi; slayttaki indekste ikinci COL'un ofseti 196'dır. Ayrıca slayt Label'ı benzersiz varsayıyor, ama örnek verilerde COL ve DG ikişer kez geçiyor.
- İkincil indeks ve iki indeksin birlikte kullanımı. Composer indeksinde Beethoven dört ofsete karşılık gelir: 62, 152, 241, 382. Title indeksinde Symphony9 üç ofsete karşılık gelir: 152, 241, 338. "Beethoven'ın 9. Senfonisi'nin bütün kayıtları" sorgusunda iki indeks de varsa kesişim {152, 241} bulunur ve ana dosyada yalnız bu iki kayda gidilir. Tek indeks varsa, örneğin yalnız besteci indeksi, dört kayda gidilip eser adı Symphony9 olmayanlar elenir. Hiç indeks yoksa tam tarama gerekir. Sistem bazen sorgu için anlık indeks de oluşturabilir, ama bu da zaman alır.
  - Ders sonrası not: hoca yalnız besteci indeksi kullanıldığında dört kayıttan birinin elenip üçünün kaldığını söyledi. Ana tabloya göre Beethoven'ın dört kaydından ikisi (62 Quertet in C, 382 Violin Con.) elenir, 152 ve 241 kalır. Hoca da hemen sonra sonucun 152 ve 241 olduğunu söyledi.
- İndeksin bedeli. İndeks, ana dosyadaki bir niteliği tekrar eder. 10 nitelikli bir tablo için indeks yaklaşık onda bir yer kaplar. Daha önemli sorun veri tekrarıdır: ana dosyada bir değer güncellendiğinde indeksin de güncellenmesi gerekir. Bu sürede (milisaniyeler) sistem tutarsızdır. Ya güncelleme sıkı yapılır ve gecikir, ya da kısa süreli tutarsızlığa izin verilir; bu bir ödünleşimdir. Buna rağmen indeks yapılır, çünkü büyük ana dosyayı sıralı tutmak (her eklemede kayıtları kaydırmak) çok pahalıdır, küçük indeks dosyasını sıralı tutmak ise yönetilebilir.
- İndeksin faydası örneği (ekrandan, 01:00:00). Bir disk sayfası 2 veri kaydı ya da 5 indeks kaydı alır. Ad niteliği benzersiz olmadığı için indekssiz aramada ilk eşleşmede durulamaz, 5 sayfanın hepsi okunur. Ad indeksiyle "Alice" için 1 indeks sayfası ve 1 veri sayfası (2 erişim), olmayan "Cyrus" için yalnız 1 indeks sayfası (1 erişim), iki kaydı olan "David" için 1 indeks ve 2 veri sayfası (3 erişim) okunur. Aranan değer ne kadar çok tekrar ediyorsa indeksin yararı o kadar azalır; kayıtların %90'ı "David" olsaydı tam tarama daha iyi olurdu. Bu ölçüye seçicilik denir. İndeks dosyası 200 sayfa olsaydı ikili arama yaklaşık $\log_2 200 \approx 8$ adım sürerdi.
- B+ ağacı ve fan-out. B+ ağacında maliyet $\log_F N$'dir. $F$, bir disk sayfasına sığan <anahtar, işaretçi> çiftlerinin sayısıdır. 4096 baytlık sayfa ve 20 baytlık çift için yaklaşık 200 çıkar. Örneğin 10.000 kayıt için $\log_2 10000 \approx 13{,}3$ adım gerekirken, $F = 500$ ile $500^2 > 10000$ olduğundan 2 adım yeter. Her düğüm $d \le m \le 2d$ kayıt tutar; en kötü durumda doluluk %50, deneysel ortalama yaklaşık %67'dir.
- Pratikte B+ ağacı (ekrandan, 01:50:00). Tipik derece 100, doluluk %67, ortalama fan-out 133'tür. Yükseklik 4 ile $133^4 \approx 312{,}9$ milyon, yükseklik 3 ile $133^3 \approx 2{,}35$ milyon kayda erişilir. Üst seviyeler tamponda tutulabilir: seviye 1 = 1 sayfa = 8 KB, seviye 2 = 133 sayfa = 1 MB, seviye 3 = 17.689 sayfa = 133 MB. 133 MB bellekle üç seviye bellekte durur; yüksekliği 4 olan ağaçta arama pratikte 1-2 disk erişimi olur.
  - Ders sonrası not: hoca yükseklik 4 için önce "312 bin kayıt" dedi; doğrusu $133^4 \approx 312{,}9$ milyon kayıttır. Hoca hemen sonra "300 milyon" diyerek bunu düzeltti.
- Arama örneği (ekrandan, 01:40:00). Kök: 13, 17, 24, 30. Yapraklar: [2, 3, 5, 7], [14, 16], [19, 20, 22], [24, 27, 29], [33, 34, 38, 39]. 5 aranırsa 13'ün soluna inilir ve 5 bulunur (2 erişim). 15 aranırsa 13 ile 17 arasındaki yaprağa inilir. 24 ve üstü arandığında 24'ün yaprağına inilir, oradan yaprak bağlantılarıyla sağa doğru okunur.
  - Ders sonrası not: hoca 15'in o yaprakta bulunduğunu söyledi. Slayttaki notun da belirttiği gibi 15 ağaçta yoktur; arama sonunda olmadığı kesinleşir.
- Ekleme örneği (ekrandan, 01:55:00). 15 eklenmek istenirse [14, 16] yaprağında yer olduğu için doğrudan yazılır. 8 eklenecek yaprak [2, 3, 5, 7] doludur. Kayıtları kaydırmak sıralı dosyadaki sorunu geri getirir, bu yüzden yaprak bölünür: [2, 3] ve [5, 7, 8]. Sağ kardeşin en küçük anahtarı 5 ebeveyne kopyalanır. Ama kök de doludur (5, 13, 17, 24, 30); o da bölünür: [5, 13] ve [24, 30], orta anahtar 17 yukarı itilir ve yeni kök olur. Yükseklik bir artar. Yapraktaki 5 silinmez, çünkü yapraktaki değerler verinin varlığını gösterir; iç düğümdeki anahtarlar ise yalnız yön gösterir. Alternatif olarak sağ komşu [14, 16] yaprağına yeniden dağıtım yapılabilir, ama bu durumda ebeveyndeki 13 de güncellenmelidir; yoksa 13'ten küçük değerler yanlış yaprağa yönlenir.
- Silme. Sonuç ağacından 8 silinirse sorun yoktur. Ardından 7 de silinirse yaprak alt sınırın altına düşer ve kardeşiyle birleşmesi gerekir. Birleşmeler yukarı doğru yayılıp kökün iki çocuğunu birleştirirse yükseklik bir azalır. Hemen ardından gelecek eklemeler yine split'e yol açabileceği için sistemler birleştirmeyi erteler. Doluluk örneğin %30-40'a düşünce dönemsel bakımla ağaç yeniden düzenlenir; bu kararlar veritabanı ince ayarının (tuning) parçasıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
