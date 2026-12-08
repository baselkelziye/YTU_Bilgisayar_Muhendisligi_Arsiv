# Ders 1 Çalışma Özeti: Giriş, Veri Tabanı ve VTYS Temel Kavramları

## Genel Konular

- Dersin kapsamı ve kaynaklar
  - Ders iki ana hedefe dayanır: veri tabanının tasarlanması (gerçek dünyadaki "küçük dünyanın" ER/UML gibi diyagramlarla modellenip makineye taşınması) ve SQL'in en az orta seviyede yazılabilmesi.
  - Kaynaklar (ekrandan, 00:25:00): Ünal Yarımağan, *Veri Tabanı Sistemleri*; Elmasri & Navathe, *Fundamentals of Database Systems*; Edward Sciore, *Database Design and Implementation*. Ayrıca kapağında inekler bulunan ve birçok üniversitede ders kitabı olarak kullanılan bir kitap da gösterildi ("Cow Book").
    <!-- BELİRSİZ: "Cow Book" altyazıda "Kornel Üniversitesi'nin kitabı" ve "Kov Book" diye geçiyor; kitabın tam adı ekranda görünmüyor. -->
  - Veri tabanı kitapları genelde iki bölüme ayrılır: mantıksal tasarım (küçük dünyanın modellenmesi) ve fiziksel tasarım/sistem gerçekleme (eşzamanlılık, kurtarma, tampon havuzu, sorgu işleme ve optimizasyonu).
  - Klasik sıra: ER, ilişkisel model, ilişkisel cebir, ardından SQL. Bu ders de bu sırayı izler.
- Ders konuları (ekrandan, 00:35:00)
  - VT nedir, VTYS nedir, veri modeli nedir, örnek veri tabanı (üniversite), VT kullanıcıları, VT programlama dilleri, VTYS olanakları ve dosya işleme sisteminden farkları, VTYS ana işlevsel modülleri, VTYS 3-şema mimarisi ve veri bağımsızlığı, VT kullanım/erişim mimarileri (2-katlı, 3-katlı), VT türleri.
- Veri
  - Bir anlamı olan ve kaydedilebilen gerçeklerdir (bir kişinin ismi, adresi, telefon numarası).
  - ANSI tanımı (ekrandan, 00:40:00): veri, olguların, kavramların veya talimatların insan tarafından veya otomatik yolla, iletişim, yorumlama ve işleme amacına uygun bir biçimde ifadesidir.
  - Bilgisayarda ikili (binary) saklanır; tek bit bir şey ifade etmez, kodlanmış bit dizileri bir araya gelince bir harfi, harfler bir ismi ifade eder.
  - Veri yalnız insan tarafından değil makineler ve mobil cihazlar tarafından da otomatik üretilir. JSON gibi biçimler makineler arası ortak dil sağlar.
- Veri tabanı tanımı ve altı maddesi (ekrandan, 00:40:00)
  - Veri tabanı; birden çok uygulama tarafından kullanılan, gereksiz yinelemelerden arınmış, düzenli bir şekilde saklanan, birbiriyle ilişkili (uyumlu olarak), sürekli fakat statik olmayan, belirli bir amaç için bir araya getirilmiş veri topluluğudur ("küçük bir dünya"). Örnek: şirket, bakanlık, üniversite, market stok takip.
  - Birden çok uygulama: farklı dillerde yazılmış programlar, grafik arayüzler, konsol, IDE aynı veri tabanını kullanır. Birçok kişiye hizmet eder (öğrenci, hoca, dekan, rektör).
  - Gereksiz yinelemelerden arınma: aynı verinin çok kopyası yedek ve erişim kolaylığı sağlar ama güncellemede tutarsızlık ve hantallık doğurur. Yabancı anahtar ve indeks gibi gerekli (kontrollü) yinelemeler kabul edilir.
  - Düzenli saklama: fiziksel düzende ilk akla gelen sıralı saklamadır. Sıralı veride ikili arama logaritmik adımda sonuç verir. Hash tabloları dosya büyüklüğünden bağımsız doğrudan erişim sağlar; aralık sorguları için B-ağacı (k-yollu arama ağacı) daha yaygındır.
  - Birbiriyle ilişkili: modellenen varlıklar aynı küçük dünyaya ait, uyumlu varlıklardır.
  - Sürekli fakat statik değil: veri diskte kalıcıdır (non-volatile), makine kapansa da durur; ama arşiv (teyp) gibi değişmez de değildir, SQL ile güncellenir. Ana bellek uçucudur (volatile).
  - Belirli bir amaç: veri sorgulanmak için saklanır.
- VT büyüklüğü ve Amazon örneği (ekrandan, 01:30:00)
  - VT'ye yeni bilgi en kısa zamanda yansıtılmalıdır; VT büyüklüğü için bir kısıtlama yoktur, veri birçok bilgisayara dağıtılabilir.
  - Amazon.com (yaklaşık 2010 verisi): 2 TB ($10^{12}$ B), 20 milyon kitap, 200 sunucu bilgisayar, günlük 15 milyon kullanıcı, yaklaşık 100 admin.
- NoSQL ve yeni açılımlar (sözlü soru üzerine)
  - NoSQL "not only SQL" demektir. IoT, sosyal medya, GPS gibi esnek, hızlı büyüyen ve sık güncellenen veriler için ilişkisel modelin katı şemasını esnetir.
  - Tablo yerine anahtar-değer, doküman ve graf tabanlı modeller kullanılır. SQL'in yerini almaz.
  - Veri ambarlarında sık sorgulanan bilgiler önceden hesaplanıp çok boyutlu küplerde (OLAP, çok boyutlu, hibrit küpler) saklanır.
- Bellek içi (in-memory) veri tabanları (sözlü soru üzerine)
  - Veri tabanı ana belleğe sığıyorsa tamamı belleğe alınır, disk erişim yükü azalır; süreklilik için veri yine toplu olarak diske yazılır. Hızlı raporlama (OLAP) ortamlarında yaygındır.
- VTYS tanımı ve olanakları (ekrandan, 01:40:00)
  - VTYS: veri tabanı sistemiyle ilgili her türlü işletimsel gereksinimi karşılamak için kullanılan sistem seviyesinde, karmaşık, merkezi yazılım sistemidir (dağıtık da olabilir).
  - Olanaklar: VT tanımlanması, gerçeklenmesi, kullanımı ve paylaşımı; kontrollü veri tekrarı; sorgu işlemede verimli erişim metotları; çok kullanıcılı hizmet, veri kurtarma ve yedekleme; farklı kullanıcı arayüzleri; üst seviyeli karmaşık iş kısıtlamalarının tanımlanması, gerçeklenmesi ve sağlanması; güvenlik tanımlamaları.
  - VT sistemine gerek işletim sistemi gerek diğer kullanıcılar (uygulama programları gibi) doğrudan erişemez; ancak VTYS üzerinden erişebilir.
  - İşletim sistemi ana bellek, disk ve işlemci gibi kaynakları VTYS'ye verir; VTYS bunları çok kullanıcılı ortamda paylaştırır. Sistemlerin kalite farkı bu kaynakları kullanan algoritmaların ne kadar iyi gerçeklendiğinden gelir.
- İşlem (transaction) ve kurtarma
  - Uçak ve otel rezervasyonu örneği: iki işlem bir bütündür, "ya hep ya hiç" çalışmalıdır. Elektrik kesilmesi ya da disk arızası işi yarıda bırakırsa sistem log dosyalarına bakarak geri sarmalıdır.
  - Ayrı ayrı doğru yazılmış programlar eşzamanlı çalışınca veri bozulabilir (100 lira gönderilip 50 liranın gitmesi). Eşzamanlılık ve kurtarma VTYS'nin en karmaşık iki modülüdür.
  - Transaction'lar ACID özelliklerini sağlamalıdır: atomiklik (atomicity), tutarlılık (consistency), yalıtım (isolation), kalıcılık (durability).
- İş kısıtlamaları ve güvenlik
  - Ön koşul dersi geçmeden ders alınamaması, not ortalamasına bağlı kurallar gibi kısıtlar saklı yordam (stored procedure) ve tetikleyici (trigger) olarak sisteme yüklenir.
  - Güvenlik: kim neyi görebilir, kim değiştirebilir (okuma ve yazma yetkisi ayrıdır). Banka ve devlet verisinde kısıtlar çok daha sıkıdır.
- Genel VT/VTYS yapısı ve dört dosya tipi (ekrandan, 02:10:00)
  - Kullanıcılar yalnız VTYS üzerinden, VTYS de diskteki dosyalara erişir. Dosyalar ASCII değil, biçimini yalnız sistemin bildiği ikili (random access) dosyalardır.
  - Veri dosyaları: verinin kendisi (öğrenci, bölüm kayıtları).
  - İndeks dosyaları: fiziksel erişim dosyalarıdır, hızlı erişim sağlar. Birincil anahtar üzerinde sistem otomatik indeks kurar.
  - Log dosyaları: verinin doğruluğu ve kurtarılması amaçlıdır. Yalnız sona eklenir (append-only) ve sıralı taranır.
  - Veri sözlüğü (data dictionary, metadata): veri tabanı tanımlarının saklandığı dosyalardır; tablo adları, nitelikler, veri tipleri, tablo büyüklüğü, disk sayfası sayısı, değer dağılımı ve erişim sıklıkları. Sorgu optimizasyonunda kullanılır.
- Bazı terimler
  - Uygulama programı: veri için istek veya sorgu göndererek veri tabanına erişen program (saklı yordam ya da üst seviye bir uygulama).
  - Sorgu: veri tabanından veri çekilmesi (retrieve); veri üzerinde ekleme, silme ve güncelleme de yapılabilir.
  - Transaction (hareket, iş): birden çok veri tabanı işleminin bir arada çalışması gereken program parçacığıdır.
  <!-- BELİRSİZ: "Bazı Terimler" slaytının karesi yok; tanımlar altyazıdan alındı. -->

## Hocanın Özellikle Vurguladığı Kısımlar

- Veri tabanı tanımındaki altı madde
  - Her madde veri tabanının bir özelliğine bakar; hepsi bir bütün olarak düşünülmelidir. Tanımın neden iyi olduğu dersin sonuna doğru daha iyi anlaşılır.
- Gereksiz yineleme ile gerekli yineleme farkı
  - Kopyaların asıl sorunu güncellemedir: adres değişince bütün kopyalar aynı anda değişmez, bu sürede sistem tutarsız kalır ve veri bütünlüğü (data integrity) riske girer. Yabancı anahtar ve indeksler gerekli yinelemelerdir.
- Logaritmik erişim ve doğrudan erişim
  - Sıralama ile gelen ikili arama "çok kıymetli" bir iyileşmedir; hash dosya büyüklüğünden bağımsız erişim sağlar; pratikte aralık sorguları nedeniyle B-ağacı tercih edilir.
- VTYS'ye doğrudan erişilemez
  - İşletim sistemi dahil hiçbir kullanıcı veri tabanı dosyalarına doğrudan erişemez; erişim yalnız VTYS üzerinden ve kontrollü olur.
- VT sistemindeki dosya tipleri
  - Hoca bunu sınavlarda sorduğunu söyledi: dosya tipleri nelerdir, ne işe yarar, veri sözlüğü nedir. İndeks hızla, log doğruluk ve kurtarmayla, veri sözlüğü optimizasyonla ilgilidir.
- Transaction ve kurtarma
  - Eşzamanlılık ve kurtarma sistemin karmaşıklığını katlayan iki modüldür; doğru programların birlikte çalışınca veri kaybetmesi gerçekten mümkündür.

## Kısa Tekrar Notları

- Veri: anlamı olan, kaydedilebilen gerçekler; ANSI tanımı insan ya da otomatik yolla ifade vurgular.
- Veri tabanı: çok uygulamalı, gereksiz yinelemesiz, düzenli, ilişkili, sürekli ama statik olmayan, amaca yönelik veri topluluğu ("küçük dünya").
- Gerekli yinelemeler: yabancı anahtar, indeks. Gereksiz yineleme güncellemede tutarsızlık doğurur.
- Sıralı veri → ikili arama ($O(\log n)$); hash → doğrudan erişim; B-ağacı → aralık sorguları.
- Disk non-volatile, ana bellek volatile; veri tabanı arşiv değildir, güncellenir.
- VTYS: sistem seviyesinde, karmaşık, merkezi yazılım; VT'ye yalnız VTYS üzerinden erişilir.
- VTYS olanakları: tanımlama/paylaşım, kontrollü tekrar, verimli erişim, çok kullanıcı, kurtarma/yedekleme, farklı arayüzler, iş kısıtları, güvenlik.
- Dört dosya tipi: veri dosyaları, indeks dosyaları, log dosyaları, veri sözlüğü (metadata).
- Transaction: ya hep ya hiç; ACID; log dosyalarıyla geri sarma.
- NoSQL: not only SQL; esnek şema, anahtar-değer/doküman/graf; SQL'in yerine geçmez.
- In-memory VT: veri bellekte, süreklilik için diske toplu yazılır.

## Detaylı Açıklamalar

Ders, veri tabanının ne olduğunu kurmak için önce veriyi tanımlar. Veri, bir anlamı olan ve kaydedilebilen gerçeklerdir. Bilgisayarda her şey sıfır ve birlerden oluşur; tek bir bit anlam taşımaz ama kodlanmış bit dizileri bir harfi, harfler bir ismi ifade eder. ANSI tanımı verinin yalnız insan tarafından değil otomatik yolla da üretilebildiğini vurgular. Bugün cep telefonları ve bütün bilgi işleme cihazları sürekli veri üretir; JSON gibi biçimler farklı işletim sistemlerindeki makinelerin aynı veriyi anlamasını sağlar.

Veri tabanı tanımı altı maddeden oluşur. Birden çok uygulama ve kişi tarafından kullanılması, veri tabanının herkese açık bir kaynak olduğunu söyler. Gereksiz yinelemelerden arınma maddesi derste bir soru üzerinden tartışıldı: aynı kaydın birçok dosyada tutulması veri kaybında yedek sağlar ve veriyi bulmayı kolaylaştırır (join ihtiyacını azaltabilir); ama asıl sorun güncellemedir. Bir kişinin adresi değiştiğinde on kopyanın hepsi aynı anda değişmez; bu sürede bir uygulama eski, diğeri yeni adresi görür. Veri doğruluğu riske girer, sistem de güncellemeler yüzünden hantallaşır. Bu yüzden yineleme tamamen yok edilmez, "kıvamında" tutulur: yabancı anahtar başka bir tablonun birincil anahtarının kopyasıdır ama ilişkisel modelde tabloları bağlamak için gereklidir; indeks dosyaları ana dosyadaki kayıtların bir kısmını tekrar tutar ama hızlı erişim için gereklidir.

Düzenli saklama maddesinde önce mantıksal düzen (öğrencilerin bölüm ve derse göre gruplanması) konuşuldu, sonra fiziksel düzene geçildi. Not ortalamalarından oluşan sırasız bir dizi küçükten büyüğe sıralanırsa ikili arama ile logaritmik adımda arama yapılabilir. Daha da iyisi hash tablosudur: hash fonksiyonu iyi ise ve çarpışma azsa dosya ne kadar büyük olursa olsun kayda doğrudan gidilir. Ancak veri tabanlarında yalnız nokta sorgusu değil aralık sorgusu da yapıldığı için arka planda çoğunlukla B-ağacı (k-yollu arama ağacı) kullanılır.

> Ders sonrası not: Hoca 10 milyon kayıtta ikili aramanın 16-17 adım süreceğini söyledi. $\log_2(10^7) \approx 23{,}3$ olduğu için doğrusu yaklaşık 23-24 adımdır; 16-17 adım yaklaşık 100 bin kayda karşılık gelir ($\log_2(10^5) \approx 16{,}6$). 10 bin kayıt için söylediği 13-14 adım doğrudur ($\log_2(10^4) \approx 13{,}3$).

Süreklilik maddesi saklama ortamlarıyla açıklandı: ana bellek uçucudur, disk uçucu değildir ve veri makine kapansa da yıllarca durabilir. Teyp gibi yalnız arşiv amaçlı bir ortam ise değişmez. Veri tabanı ikisinin arasındadır: kalıcıdır ama SQL ile değiştirilebilir. Son madde verinin bir amaç için, yani sorgulanmak için saklandığını söyler.

VTYS, sistem seviyesinde karmaşık bir yazılımdır çünkü ana bellek, disk ve işlemci gibi ortak kaynakları birçok kullanıcı ve sorgu arasında adil ve verimli paylaştırmak zorundadır. İşletim sistemi kaynakları VTYS'ye bir bütün olarak verir; Oracle, SQL Server gibi sistemlerin farkı da bu kaynakları kullanan algoritmaları ne kadar iyi gerçeklediklerinden gelir. Veri tabanı dosyalarına ne işletim sistemi ne de kullanıcılar doğrudan erişebilir. Bu dosyalar ASCII değil, kayıt biçimini yalnız sistemin bildiği, çoğu zaman sıkıştırılmış ikili dosyalardır. Bir C programının random access dosyaya yazdığı kayıtların biçimini yalnız o programın bilmesi bu duruma benzetildi.

Sistemin içinde dört dosya tipi vardır. Veri dosyaları verinin kendisini tutar. İndeks dosyaları hızlı erişim içindir; birincil anahtar üzerinde sistem otomatik indeks kurar, kullanıcı başka nitelikler için de indeks ekleyebilir. Log dosyaları ekleme, silme, güncelleme ve okuma işlemlerini sırayla kaydeder; elektrik kesilmesi ya da disk arızasından sonra sistem bunlara bakarak veri tabanını tutarlı bir duruma taşır. Log dosyaları yalnız sona eklenir ve sıralı taranır, üzerlerinde indeks yoktur. Veri sözlüğü ise metadata tutar: tablo ve nitelik adları, veri tipleri (ör. isim için `varchar(10)`, ortalama için `double`), tablonun boyutu ve kaç disk sayfası kapladığı, nitelik değerlerinin dağılımı, erişim sıklıkları. Disk erişimi bayt bayt değil 4-8 KB'lık sayfalarla yapılır. Bu istatistikler sorgu planı oluşturulurken hangi indeksin kullanılacağına karar vermek için gereklidir; yanlış indeks seçimi sorguyu binlerce kat yavaşlatabilir. Kullanılmayan indeksler de güncelleme yükü getirdiği için kaldırılmalıdır.

Transaction kavramı uçak ve otel rezervasyonu örneğiyle anlatıldı. İki rezervasyon bir bütün olarak ya birlikte yapılmalı ya hiç yapılmamalıdır. Program anlık çalışmaz; disk erişimi milisaniye, ana bellek erişimi nanosaniye mertebesindedir ve aradaki fark $10^6$ kattır. Bu süre içinde elektrik kesilirse işlem yarıda kalır ve sistem log dosyalarıyla geri sarmalıdır. Transaction'lar ACID (atomiklik, tutarlılık, yalıtım, kalıcılık) özelliklerini sağlamalıdır; bu konular dersin değil sistem gerçekleme dersinin kapsamındadır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
