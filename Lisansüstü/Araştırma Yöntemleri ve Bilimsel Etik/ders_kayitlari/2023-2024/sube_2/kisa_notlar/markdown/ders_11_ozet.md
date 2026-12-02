# Ders 11 Çalışma Özeti

<!-- BELİRSİZ: Bu kayıt konuk bir konuşmacının İngilizce verdiği veri mühendisliği seminerinin ikinci oturumudur. Altyazının büyük bölümü Whisper tarafından bozuk Türkçeye çevrilmiştir; özet, anlaşılır İngilizce bölümler ve slayt karelerinden hazırlanmıştır. -->

## Genel Konular

- Seminerin kapsamı ve önceki oturumla bağlantı
  - Gündem slaytında başlıklar: veri mühendisliği, veri ambarı → veri gölü → veri göl evi (data lakehouse), Apache Hadoop, Hadoop Dağıtık Dosya Sistemi (HDFS), Apache Hive, dosya biçimleri (ORC, Parquet, Avro, Delta Lake) ve Apache Spark (ekrandan, 00:05:00).
  - Hadoop kümesinin çalışması, HDFS ve Hive önceki oturumda anlatıldı; bu oturum dosya biçimleri ve Spark üzerinedir.
  - Tek diske sığmayan büyük veri için dağıtık yaklaşım (küme) gerekir; veri mühendisliğinin alt konuları arasında veri yönetimi, DataOps, veri mimarileri, orkestrasyon (çok sayıda sunucunun işini düzenleme) ve yazılım mühendisliği sayıldı.
- Verinin dosyada saklanma düzenleri
  - CSV satır tabanlı, ORC sütun tabanlı, Parquet karma (hibrit) düzendedir (ekrandan, 00:10:00).
  - Satır tabanlı düzen yazması ve serileştirmesi kolay, ekleme ve değişiklik için uygun düzendir; ilişkisel veritabanları da veriyi dosyada bu şekilde tutar. Silmede ilgili yer bulunur, veri çıkarılır ve kalan veri kaydırılır.
  - Sütun tabanlı düzende yalnız gereken sütunlar belleğe alınır; tablolar çoğu zaman RAM'den büyük olduğu ve büyük veride parçalar farklı sunuculara dağıldığı için bu önemli bir kazançtır.
- ORC (Optimized Record Columnar)
  - Dosya yaklaşık 250 MB'lık şeritlerden (stripe) oluşur; her şerit Index Data, Row Data ve Stripe Footer içerir; dosyanın sonunda File Footer ve Postscript bulunur (ekrandan, 00:15:00).
  - Her sütun için indeks verisi ve istatistikler (satır sayısı, farklı değer sayısı, en küçük/en büyük değer, histogram) dosyanın içinde tutulur; yapı ilişkisel veritabanlarını taklit eder.
  - İç içe tipler (Array, Map, Struct) bir sütun ağacıyla temsil edilir.
  - Sıkıştırma: canlı (anlık) sıkıştırma ve açma çok hızlıdır; disk üzerinde sıkıştırılmış dosya tutulur, düğümler arasında daha küçük veri aktarılır.
- Parquet
  - Satır grupları (row group) içinde sütun parçaları (column chunk), onların içinde sayfalar (page) bulunur; dosya "PAR1" sihirli sayısıyla başlar ve biter; sondaki footer şema ve satır grubu/sütun metaverisini taşır (ekrandan, 00:20:00).
  - Karma yaklaşım sayesinde bugün veri mühendisliğinde büyük olasılıkla en yaygın biçimdir; tablo verisi için çok avantajlıdır ve çok sayıda API ile kullanılabilir.
- Avro
  - Sık kullanılan bir başka biçim; satır tabanlı yapısı ve şema evrimi (zamanla sütun ekleme, çıkarma, değiştirme) açısından karşılaştırıldı.
  - Üç biçimin karşılaştırması: ORC saf sütun tabanlı, Parquet sütun tabanlıya yakın karma; şema evrimi ORC'de idare eder, Parquet'te daha kolay, Avro'da en kolay olarak anlatıldı. <!-- BELİRSİZ: Avro karşılaştırmasının ayrıntıları altyazıda bozuk. -->
  - Hive, Spark ve Presto bu biçimlerin hepsini destekler.
- Veri ambarı, veri gölü ve göl evi (lakehouse)
  - Lakehouse tasarımı: yapılı, yarı yapılı ve yapısız veri açık biçimli dosyalar (ör. Parquet) olarak veri gölünde durur; üzerinde metaveri, önbellek ve indeksleme katmanı (işlem yönetimi, yönetişim, sürümleme, yardımcı veri yapıları), onun üstünde metaveri API'leri, SQL API'leri ve bildirimsel DataFrame API'leri; en üstte BI, raporlar, veri bilimi ve makine öğrenmesi (ekrandan, 00:25:00).
  - Bu yaklaşımda ayrı bir veri ambarını çalışır tutmaya ve veriyi ETL (Extract–Transform–Load) ile ambara taşımaya gerek kalmaz.
- Delta Lake
  - Parquet üzerine kurulu, Databricks şirketinin geliştirdiği açık kaynak biçim; batch ve akış (streaming) işlemede kullanılabilir.
  - Temel özellikler: ACID işlemleri (serileştirilebilirlik), ölçeklenebilir metaveri, zamanda yolculuk (time travel), açık kaynak, birleşik batch/akış, şema evrimi/zorlama, denetim geçmişi, DML işlemleri (ekrandan, 00:30:00).
  - Dosya yapısı: tarih alanına göre bölümlenmiş Parquet veri nesneleri ve `_delta_log` altında JSON işlem kayıtları, Parquet denetim noktaları (checkpoint) ve `_last_checkpoint` (ekrandan, 00:35:00).
  - Kayıtlar sayesinde bir kaydın bir özniteliğinin geçmişteki değeri sorgulanabilir.
  - Hive'daki gibi bölümleme (partitioning) ve kovalama (bucketing) vardır.
  - HDFS, Pandas, Polars, Kafka, Apache Arrow, AWS, Azure, Google, Hive ve Presto gibi ortamlarla çalışır.
  - Alternatif: Apache Vakfı altında tamamen açık proje olarak geliştirilen Iceberg; yetenekleri benzerdir.
- Apache Spark
  - Hadoop için bir yürütme motoru/çatısı; MapReduce'tan farkı ara sonuçları diske yazmadan bellekte çalışmasıdır. Diske yalnız karıştırma (shuffle) için yazılır.
  - Dezavantaj: bir işçi bozulursa ara sonuç olmadığı için o kısmın hesabı tekrarlanır.
  - Veri yerelliği: Spark, YARN gibi, veriyi bulunduğu düğümde işlemeye çalışır.
  - Küme yapısı: bir sürücü (driver) düğümü ve işçi (worker) düğümleri (ekrandan, 00:40:00).
  - Diller: Java, Scala, PySpark, Spark SQL, SparkR (ekrandan, 00:45:00). Performans için Java/Scala; kullanıcı tanımlı fonksiyon gerekiyorsa Scala ya da Java'ya bağlı kalmak gerekir.
  - Çalışma kipleri: küme kipi (cluster mode), istemci kipi (client mode), yerel kip (local mode).
  - Uygulama yürütme: istemci uygulamayı gönderir, bir makine o uygulamanın sürücüsü olur, işçi makinelerde kaynak ihtiyacına göre bir ya da daha fazla konteyner açılır; kodda Spark Context ya da Spark Session oluşturulur (ekrandan, 00:50:00).
  - Araç takımı: RDD (Resilient Distributed Dataset), DataFrame (R'da doğup pandas'a geçen kavram) ve SQL.
  - Catalyst Optimizer: SQL sorgusu ya da DataFrame → çözümlenmemiş mantıksal plan → (katalog ile analiz) mantıksal plan → mantıksal optimizasyon → optimize mantıksal plan → fiziksel planlar → maliyet modeli → seçilen fiziksel plan → kod üretimi → RDD'ler (ekrandan, 00:55:00).
  - Dönüşümler: dar (narrow, tek düğümde, bellekte) ve geniş (wide, düğümler arası karıştırma gerektiren).
  - Yönlü döngüsüz çizge (DAG) ve tembel değerlendirme (lazy evaluation): dönüşümler bir eylem (ör. `take`, `collect`) çağrılana kadar çalıştırılmaz (ekrandan, 01:00:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Parquet'e dikkat
  - Konuşmacı Parquet'i bugün veri mühendisliğinde büyük olasılıkla en popüler biçim olarak tanıttı; tablo verisi kullananların bu biçimden çok fayda göreceğini söyledi.
- Büyük veride Delta Lake'e geçiş
  - Büyük veri varsa iş akışını Parquet'ten Delta Lake'e dönüştürmeye değer; konuşmacıya göre şu an için büyük olasılıkla en iyi çözüm budur.
- Sütun tabanlı saklamanın gerekçesi
  - Tablolar RAM'den büyüktür ve büyük veride sunuculara dağılmıştır; filtreleme için her şeyi belleğe almak çok pahalıdır. Sütun tabanlı düzen yalnız gereken sütunları okumayı sağlar.
- Spark'ta dil seçimi ve performans
  - Hazır fonksiyonlar kullanıldığında PySpark yeterli performans verir; kullanıcı tanımlı fonksiyonlarda Scala/Java tercih edilmelidir.
- Tembel değerlendirme
  - Tembel değerlendirme yaklaşımı NVIDIA GPU'larla çalışırken de kullanılır.

## Kısa Tekrar Notları

- CSV: satır tabanlı; ORC: sütun tabanlı; Parquet: satır grupları içinde sütun tabanlı (karma).
- ORC: ~250 MB şerit, her şeritte indeks verisi, satır verisi ve şerit altbilgisi; sütun istatistikleri dosyada.
- Parquet: dosya "PAR1" ile başlar ve biter; footer şemayı ve satır grubu metaverisini taşır.
- Şema evrimi: zamanla sütun eklemek, çıkarmak, değiştirmek.
- Lakehouse: veri gölü + metaveri/önbellek/indeks katmanı; ayrı ambar ve ETL gereği azalır.
- Delta Lake: Parquet + `_delta_log` (JSON işlem kayıtları + checkpoint); ACID, time travel, denetim geçmişi; Databricks. Alternatifi Iceberg (Apache).
- Spark: bellekte işleme; diske yalnız shuffle; sürücü + işçiler; küme/istemci/yerel kip.
- Spark API'leri: RDD, DataFrame, SQL; Catalyst Optimizer ilişkisel cebir dönüşümleriyle planı iyileştirir.
- Dar dönüşüm tek düğümde, geniş dönüşüm düğümler arası veri aktarımı ister.
- DAG + tembel değerlendirme: eylem çağrılana kadar hesap yapılmaz.

## Detaylı Açıklamalar

- Aynı küçük tablonun üç biçimde saklanması slaytta gösterildi (ekrandan, 00:10:00). Tablo üç sütunludur: String (a, b, c), Int (1, 2, 3), Date (2020-01, 2020-02, 2020-03). CSV'de dosyaya satır satır yazılır: `a 1 2020-01 b 2 2020-02 c 3 2020-03`. ORC'de sütun sütun yazılır: `a b c 1 2 3 2020-01 2020-02 2020-03`. Parquet'te satır grubu boyutu 2 iken ilk iki satır bir grup olur ve grup içinde sütunlar ayrı tutulur; son grupta yalnız bir satır (c, 3, 2020-03) kalır. Slayttaki dizilim: `a b 2020-01 2020-02 1 2 c 3 2020-03`.
- ORC dosyasında veri şeritlere bölünür ve her şerit kendi indeksini ve altbilgisini taşır. Konuşmacı bu yapının ilişkisel veritabanlarındaki indekslere benzediğini, ayrıca satır sayısı, farklı değer sayısı, en büyük değer ve histogram gibi istatistiklerin dosyada saklandığını anlattı. Slayttaki şema örneğinde (`CREATE TABLE tbl (col1 Int, col2 Array<Int>, col4 Map<String, Struct<col7:String, col8:Int>>, col9 String)`) her sütun ve her iç içe alan ağaçta ayrı bir sütun kimliği alır: kök Struct (0), col1 Int (1), col2 Array (2) ve elemanı Int (3), col4 Map (4), anahtarı String (5), değeri Struct (6), onun alanları String (7) ve Int (8), col9 String (9) (ekrandan, 00:15:00).
- Sıkıştırmanın avantajı iki yönlüdür: diskte daha az yer kaplanır ve kümede bir düğümden diğerine veri gönderilirken daha küçük veri aktarılır. Sıkıştırma ve açma anlık yapılacak kadar hızlıdır.
- Delta Lake dosya yapısında (ekrandan, 00:35:00) tablo dizini altında `date=2020-01-01/` ve `date=2020-01-02/` gibi bölüm klasörlerinde Parquet dosyaları bulunur. `_delta_log/` altında sırayla `000001.json`, `000002.json`, `000003.json`, `000003.parquet`, `000004.json`, `000005.json` ve `_last_checkpoint` vardır. `000003.parquet` 1–3 numaralı kayıtları birleştiren denetim noktasıdır; `_last_checkpoint` `{version: "000003"}` içerir; bir JSON kaydı işlemin işlemlerini tutar, örneğin `add date=2020-01-01/...parquet`. Konuşmacı geçmişteki değerleri kayıtlardan sorgulamanın ilişkisel veritabanlarında da mümkün olduğunu, ama çok zaman aldığı için pratikte yapılmadığını söyledi.
- Spark uygulama yürütmesinde (ekrandan, 00:50:00) sürücü süreci işçi düğümlerdeki görevlere iş dağıtır; ikinci aşamada işçiler arasında veri alışverişi (karıştırma) görülür. Küme kipinde sürücü programı kümeye gönderilir; istemci kipinde sürücü istemcide kalır, bu yüzden iş bitene kadar kümeye bağlı kalmak gerekir ama programı sunucuya aktarmak gerekmez; yerel kip yalnız geliştirme ve öğrenme içindir.
- DAG slaytında (ekrandan, 01:00:00) bir CSV dosyası `Read` (dar, 1 bölüm) ile DataFrame'e okunur, `Sort` (geniş, 5 bölüm) ile sıralanır ve `take(3)` eylemiyle dizi elde edilir. İkinci örnekte `Read → groupBy → sum → Rename Column → Sort → Limit → Collect` zinciri görülür; `groupBy` ve `sum` tek işlem sayılır. Konuşmacıya göre sorulması gereken soru, bir işte kaç dar ve kaç geniş dönüşüm olduğudur; optimizasyon burada da yardımcı olur.
- Konuşmacı veri mühendisliğiyle ilgilenenlere iki kitap önerdi (biri veri mühendisliğinin temelleri, diğeri Spark üzerine). <!-- BELİRSİZ: Kitap adları altyazıda okunamıyor, ilgili slayt karesi yok. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
