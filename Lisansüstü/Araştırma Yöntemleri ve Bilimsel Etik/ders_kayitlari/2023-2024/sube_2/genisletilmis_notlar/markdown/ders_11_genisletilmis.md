# Ders 11 Genişletilmiş Notu: Konuk Seminer: Veri Mühendisliğinde Dosya Biçimleri, Delta Lake ve Apache Spark

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- BELİRSİZ: Bu kayıt konuk bir konuşmacının İngilizce verdiği veri mühendisliği seminerinin ikinci oturumudur. Altyazının büyük bölümü Whisper tarafından bozuk Türkçeye çevrilmiştir. Not, anlaşılır İngilizce bölümlerden ve slayt karelerinden hazırlanmıştır; altyazıda kaybolan anlatımlar yazılmamıştır. -->

## İçindekiler

- 1. Seminerin Kapsamı
- 2. Verinin Dosyada Saklanma Düzenleri
- 3. ORC (Optimized Record Columnar)
- 4. Parquet
- 5. Avro ve Biçimlerin Karşılaştırması
- 6. Veri Göl Evi (Lakehouse) Tasarımı
- 7. Delta Lake
- 8. Apache Spark
- 9. Spark Catalyst Optimizer, Dönüşümler ve Tembel Değerlendirme
- Örnek Sorular
- Dersin Toparlaması

## 1. Seminerin Kapsamı

Bu derste konuk bir öğretim üyesi, veri mühendisliği üzerine verdiği seminerin ikinci oturumunu sundu. İlk oturumda Hadoop kümesinin nasıl çalıştığı, HDFS ve Hive anlatılmıştı; bu oturum dosya biçimleri ve Apache Spark üzerinedir.

Gündem slaytındaki başlıklar şunlardır (ekrandan, 00:05:00):

- Veri mühendisliği (Data Engineering)
- Veri ambarı → veri gölü → veri göl evi (Data Warehouse → Data Lake → Data Lakehouse)
- Apache Hadoop
- Hadoop Dağıtık Dosya Sistemi (HDFS)
- Apache Hive
- Dosya biçimleri: ORC, Parquet, Avro, Delta Lake
- Apache Spark

Konuşmacı, büyük veri derken tek bir diske sığmayan veri miktarından söz edildiğini hatırlattı. Bu durumda dağıtık bir yaklaşım, yani küme gerekir. Veri mühendisliğinin alt alanları olarak veri yönetimi, DataOps, veri mimarileri, orkestrasyon (çok sayıda farklı sunucunun işini düzenlemek) ve yazılım mühendisliği sayıldı. Veri mimarisine bu oturumda yalnız birkaç cümleyle değinileceği söylendi.

## 2. Verinin Dosyada Saklanma Düzenleri

### 2.1 Üç düzenin karşılaştırması

Slaytta aynı küçük tablonun üç biçimde nasıl saklandığı gösterildi (ekrandan, 00:10:00). Tablonun üç sütunu vardır:

| String | Int | Date |
|---|---|---|
| a | 1 | 2020-01 |
| b | 2 | 2020-02 |
| c | 3 | 2020-03 |

- **CSV, satır tabanlı düzen (Row-Based Storage Layout):** dosyaya satırlar art arda yazılır: `a, 1, 2020-01, b, 2, 2020-02, c, 3, 2020-03`.
- **ORC, sütun tabanlı düzen (Column-Based Storage Layout):** önce bir sütunun bütün değerleri, sonra ötekinin değerleri yazılır: `a, b, c, 1, 2, 3, 2020-01, 2020-02, 2020-03`.
- **Parquet, karma düzen (Hybrid-Based Storage Layout, satır grubu boyutu = 2):** satırlar ikişer ikişer gruplanır ve her grubun içinde sütunlar ayrı tutulur. Slayttaki dizilim `a, b, 2020-01, 2020-02, 1, 2, c, 3, 2020-03` biçimindedir; slayttaki nota göre son grupta yalnız bir satır vardır.

### 2.2 Satır tabanlı düzen

Konuşmacı satır tabanlı düzenin çok yaygın olduğunu ve ilişkisel veritabanlarının da veriyi dosyalarda gerçekte bu şekilde tuttuğunu söyledi. Yeni bir işlem geldiğinde yeni satır dosyanın sonuna eklenir; ekleme bu yüzden çok basittir. Bir şey silinecekse önce o yer bulunur, ilgili veri parçası çıkarılır ve kalan veri biraz öne kaydırılır. Bu yaklaşımda dosya kolayca yazılır ve serileştirilir; ekleme ve değişiklik için uygundur.

### 2.3 Sütun tabanlı düzenin gerekçesi

Tablolar çoğu zaman RAM'den çok daha büyüktür; her şeyi belleğe alıp rahatça çalışmak mümkün olmaz ve bellek ile disk arasında sürekli veri alışverişi gerekir. Büyük veride durum daha da karmaşıktır, çünkü veri kümedeki farklı sunuculara dağılmıştır: bir kısmı bu sunucuda, bir kısmı şu sunucudadır. Satır tabanlı düzende veriyi filtrelemek için her şeyi belleğe yüklemek gerekir; bu çok zaman alan ve hesap açısından çok ağır bir işlemdir. Sütun tabanlı biçimde ise yalnız gerçekten gereken sütunların verisi yüklenebilir.

## 3. ORC (Optimized Record Columnar)

### 3.1 Dosya yapısı

ORC, sonradan geliştirilen sütun tabanlı biçimdir. Slayttaki yapı şöyledir (ekrandan, 00:15:00):

```text
ORC dosyası
  Şerit (250 MB Stripe)
    Index Data
    Row Data   -> Column 1, Column 2, ..., Column 8
    Stripe Footer
  Şerit (250 MB Stripe)
    Index Data
    Row Data   -> Column 1, Column 2, ..., Column 8
    Stripe Footer
  Şerit (250 MB Stripe)
    Index Data
    Row Data
    Stripe Footer
  File Footer
  Postscript
```

Veri sütunlar hâlinde tutulur: birinci sütunun verisi, ikinci sütun, üçüncü sütun ve böyle devam eder. Buna ek olarak her sütun için indeks verisi bulunur. Konuşmacı bu indeksin ilişkisel veritabanlarındaki indekse benzediğini söyledi. Dosyada ayrıca istatistikler tutulur: kaç satır olduğu, kaç farklı değer olduğu, en büyük değer ve histogramlar. Bütün bu bilgiler dosyanın içinde saklanır; yani bu dosyanın bilgi yapısı ilişkisel veritabanlarına oldukça benzer, onları taklit etmeye çalışır.

<!-- BELİRSİZ: Konuşmacı "But what is missing here?" diye sordu (00:16:08); cevap altyazıda okunamıyor. -->

### 3.2 İç içe tiplerin sütun ağacı

Slaytın sağında bir tablo şeması ve onun sütun ağacı gösterildi (ekrandan, 00:15:00):

```sql
CREATE TABLE tbl (
  col1 Int,
  col2 Array<Int>,
  col4 Map<String,
          Struct<col7:String,
                 col8:Int>>,
  col9 String
)
```

Bu şemada her alan, iç içe olanlar dahil, ayrı bir sütun kimliği alır:

| Sütun kimliği | Tip | Açıklama |
|---|---|---|
| 0 | Struct | Kök (bütün satır) |
| 1 | Int | col1 |
| 2 | Array | col2 |
| 3 | Int | col2'nin elemanları |
| 4 | Map | col4 |
| 5 | String | col4'ün anahtarı |
| 6 | Struct | col4'ün değeri |
| 7 | String | col7 |
| 8 | Int | col8 |
| 9 | String | col9 |

### 3.3 Sıkıştırma

ORC sıkıştırmayı destekler. Konuşmacı sıkıştırma ve açmanın anlık (canlı) yapılabildiğini ve çok çok hızlı olduğunu vurguladı. Diskte sıkıştırılmış dosya durur; veri gerektiğinde dosya çevrimiçi açılır ve veri okunur. Kümenin bir düğümünden diğerine veri aktarılırken de iş hızlanır, çünkü gönderilen veri sıkıştırılmış, yani daha küçüktür. <!-- BELİRSİZ: Kullanılan sıkıştırma algoritmalarının adları altyazıda bozuk ("SLEEP" gibi; büyük olasılıkla Snappy). -->

## 4. Parquet

### 4.1 Dosya yapısı

Parquet dosyasının yapısı slaytta şöyle gösterildi (ekrandan, 00:20:00):

```text
File
  Magic Number (4 bytes): "PAR1"
  Row group 0
    Column a
      Page 0
        Page header (ThriftCompactProtocol)
        Repetition levels
        Definition levels
        values
      Page 1
    Column b
  Row group 1
Footer
  FileMetaData (ThriftCompactProtocol)
    - Version (of the format)
    - Schema
    - extra key/value pairs
    Row group 0 meta data:
      Column a meta data:
        - type/path/encodings/codec
        - num values
        - offset of first data page
        - offset of first index page
        - compressed/uncompressed size
        - extra key/value pairs
      Column "b" meta data
    Row group 1 meta data
  Footer length (4 bytes)
  Magic Number (4 bytes): "PAR1"
```

Footer'daki sütun metaverisi, ilgili sütunun ilk veri sayfasının ve ilk indeks sayfasının konumunu (offset) gösterir; böylece okuyucu yalnız gereken sütun parçasına gidebilir.

### 4.2 Neden yaygın?

Konuşmacı, az önce gösterdiği gibi Parquet'in karma bir yaklaşım olduğunu hatırlattı: veri hem sütunlar hem satırlar için gruplanır. Bu özellik Parquet'i bugün veri mühendisliğinde büyük olasılıkla en popüler biçim yapar ve çok sayıda veri Parquet olarak saklanır. Konuşmacı sınıfa Parquet dosyalarını daha önce kullanıp kullanmadıklarını sordu.

> **Hocanın vurgusu:** Parquet'e dikkat edin. Tablo verisi kullanıyorsanız bu biçimi kullanmanın pek çok avantajı vardır ve Parquet dosyalarıyla çalışabilen çok sayıda API bulunur.

## 5. Avro ve Biçimlerin Karşılaştırması

Sık kullanılan bir başka biçim Avro'dur. Konuşmacıya göre Parquet ve benzerleri tablo verisi, yani iki boyutlu veri için kullanılır; Avro tablo verisini de saklayabilir ama bu iş için o kadar uygun değildir. <!-- BELİRSİZ: Avro'nun yapısını anlatan kısım altyazıda bozuk. -->

Üç biçim karşılaştırıldığında:

- ORC saf sütun tabanlıdır.
- Parquet daha çok sütun tabanlıdır, sütun tabanlıya yakındır ama tam olarak sütun tabanlı değildir.
- Şema evrimi (schema evolution), zaman içinde bazı sütunların değişmesi, yani bir şey eklemek, çıkarmak ya da değiştirmek gerektiğinde ne olacağıdır. ORC için bu idare eder, Parquet için daha kolaydır; Avro'da ise verinin düzeni nedeniyle en kolay olduğu anlatıldı. <!-- BELİRSİZ: Avro gerekçesinin sonu altyazıda kesik. -->

Bu biçimler farklı büyük veri analitiği platformlarında desteklenir. Önceki oturumda anlatılan Hive her yerdedir; bir sonraki konu olan Spark da bütün bu biçimleri destekler. Presto da bunlar arasında sayıldı.

> **Ek bilgi (derste anlatılmadı):** Avro büyük olasılıkla satır tabanlı bir serileştirme biçimidir ve şemayı JSON olarak dosyayla birlikte taşır. Bu yüzden kayıt kayıt yazma ve mesajlaşma sistemlerinde (ör. Kafka) sık kullanılır ve şema evrimini iyi destekler.

## 6. Veri Göl Evi (Lakehouse) Tasarımı

Slaytta lakehouse sisteminin katmanları gösterildi (ekrandan, 00:25:00). Aşağıdan yukarıya:

- **Kaynak veri:** yapılı, yarı yapılı ve yapısız veri (veritabanı, görüntü, video, ses, belge).
- **Veri gölü (Data Lake):** açık biçimli veri dosyaları (ör. Parquet).
- **Metaveri, önbellek ve indeksleme katmanı (Metadata, Caching, and Indexing Layer):** işlem yönetimi, yönetişim, sürümleme ve yardımcı veri yapıları; ETL bu katmanla birlikte gösterilir.
- **Metaveri API'leri (Metadata APIs).**
- **SQL API'leri** ve **bildirimsel DataFrame API'leri (Declarative DataFrame APIs).**
- **Kullanım:** BI ve raporlar (SQL API'leri üzerinden), veri bilimi ve makine öğrenmesi (DataFrame API'leri üzerinden).

Konuşmacı bu yapıda veri mühendisliği ve veri ambarı iş yüklerinin birlikte kullanıldığını, önbellekleme ve indekslemenin bu katmanda yapıldığını anlattı. Konuşmacıya göre bu senaryolarda yanıt süreleri makul olduğu için, çalışır tutması büyük yük olan veri ambarlarını ayrıca işletmek gerekmez. Veriyi Parquet'ten veri ambarına aktarmak için normalde ETL (Extract, Transform, Load) işlemleri gerekir; burada buna gerek kalmaz.

## 7. Delta Lake

### 7.1 Genel tanım

Delta Lake yaklaşık 3-4 yıl önce ortaya çıkan ve şu anda ivme kazanan en yeni biçim olarak tanıtıldı. Açık kaynaklıdır ama Databricks şirketi tarafından geliştirilmiştir; konuşmacı Databricks'i şu anda oldukça büyük, parlayan bir yıldız olarak niteledi. Delta Lake hem batch (toplu) hem akış (streaming) işleme için kullanılabilir.

### 7.2 Temel özellikler

Slayttaki temel özellikler (ekrandan, 00:30:00):

| Özellik | Slayttaki açıklama |
|---|---|
| ACID Transactions | Veriyi serileştirilebilirlikle, yani en güçlü yalıtım düzeyiyle korur |
| Scalable Metadata | Milyarlarca bölüm ve dosyadan oluşan petabayt ölçekli tabloları kolayca işler |
| Time Travel | Denetim, geri alma ya da yeniden üretme için verinin eski sürümlerine erişim/geri dönüş |
| Open Source | Topluluk odaklı, açık standartlar, açık protokol, açık tartışmalar |
| Unified Batch/Streaming | Toplu yüklemeden etkileşimli sorgulara kadar tam olarak bir kez (exactly once) alım semantiği |
| Schema Evolution / Enforcement | Hatalı verinin veri bozulmasına yol açmasını önler |
| Audit History | Delta Lake bütün değişiklik ayrıntılarını kaydederek tam bir denetim izi sağlar |
| DML Operations | Veri kümelerini birleştirmek, güncellemek ve silmek için SQL, Scala/Java ve Python API'leri |

Konuşmacı kayıtlar sayesinde belirli bir kaydın belirli bir özniteliğinin bir süre önce hangi değerde olduğunun öğrenilebileceğini söyledi. Aynı şey ilişkisel veritabanlarında da yapılabilir, ama çok zaman aldığı için kimse yapmaz.

### 7.3 Dosya yapısı

Slayttaki dosya yapısı (ekrandan, 00:35:00):

```text
mytable/date=2020-01-01/1b8a32d2ad.parquet      } veri nesneleri
                       /a2dc5244f7.parquet      } (tarih alanına göre
       /date=2020-01-02/f52312dfae.parquet      }  bölümlenmiş)
                       /ba68f6bd4f.parquet      }
       /_delta_log/000001.json                  } kayıtlar ve
                  /000002.json                  } denetim noktaları
                  /000003.json                  }
                  /000003.parquet  -> 1-3 numaralı kayıtları birleştirir
                  /000004.json     -> işlemin operasyonları, ör.
                                      add date=2020-01-01/a2dc5244f7f7.parquet
                                      add date=2020-01-02/ba68f6bd4f1e.parquet
                  /000005.json
                  /_last_checkpoint -> {version: "000003"} içerir
```

Veri, Parquet dosyaları olarak bölüm klasörlerinde durur. Her işlem `_delta_log` altında yeni bir JSON kaydı oluşturur. Belirli aralıklarla önceki kayıtlar bir Parquet denetim noktasında birleştirilir; `_last_checkpoint` dosyası en son denetim noktasının sürümünü gösterir. Böylece bir okuyucu tablonun güncel durumunu bulmak için bütün JSON kayıtlarını baştan okumak yerine son denetim noktasından başlayıp sonraki kayıtları uygular.

Konuşmacı Delta Lake'te Hive'daki gibi bölümleme (partitioning) olduğunu anlattı: veri nasıl bölümleneceğine kullanıcı karar verir ve her bölüm ayrı dosyalardan oluşur. Kovalama (bucketing, dosyaları gruplama) kullanılıyorsa buna bir de kovalama düzeyi eklenir; bu yapı doğrudan Hive'dan alınmıştır.

### 7.4 Çalıştığı ortamlar

Delta Lake farklı ortamlarda çalışabilir. Konuşmacı Delta Lake'in Hadoop ortamında HDFS üzerinde ve Spark ile kullanılabildiğini söyledi; ayrıca veri işlemede Pandas ile de çalışılabileceğini belirtti. Sayılan diğer ortamlar: Polars, Kafka, Apache Arrow, AWS, Azure, Google, Hive ve Presto.

### 7.5 Değerlendirme ve alternatif: Iceberg

Konuşmacı farklı kaynaklardan Delta Lake'in gerçekte iyi çalıştığını duyduğunu aktardı.

> **Hocanın vurgusu:** Büyük veriniz varsa iş akışınızı Parquet'ten Delta Lake'e dönüştürmeye değer; Delta Lake şu an için büyük olasılıkla en iyi çözümdür.

Başka çözümler de vardır; bunlardan biri Iceberg'dir. Delta Lake ticari bir şirket olan Databricks tarafından geliştirilmişken, Iceberg tersine tamamen açık bir proje olarak Apache Vakfı çatısı altında geliştirilmektedir. Yetenekleri büyük ölçüde aynıdır. <!-- BELİRSİZ: Iceberg'in bulut ortamlarında (Azure vb.) kullanımıyla ilgili cümleler altyazıda bozuk. -->

## 8. Apache Spark

### 8.1 Spark nedir?

Spark, Apache Hadoop için bir yürütme motoru ya da çatısıdır. Konuşmacı önceki oturumda MapReduce yaklaşımını anlattığını hatırlattı; MapReduce'ta ara sonuçlar HDFS'e yazılır. Spark'ta ise gerçekte yalnız veri karıştırılacaksa (shuffle) diske yazmak gerekir; geri kalan her şey bellekte yapılır. <!-- BELİRSİZ: MapReduce ile karşılaştırmanın ayrıntıları altyazıda bozuk (00:40:04-00:41:37). -->

Bunun bir dezavantajı vardır: işçilerden biri bozulursa o kısmın hesabı yeniden yapılmalıdır, çünkü saklanmış ara sonuç yoktur.

Spark da YARN gibi işlemleri yerel veriyle çalıştırmaya çalışır: veri bir düğümdeyse onu o düğümde işlemeye çalışır, böylece verinin başka bir sunucuya aktarılması gereken durumlardan kaçınır.

### 8.2 Küme yapısı

Slaytta Spark kümesi gösterildi (ekrandan, 00:40:00): bir küme sürücü düğümü (Cluster Driver Node) üzerinde küme sürücü süreci (Cluster Driver Process) çalışır; üç küme işçi düğümünün (Cluster Worker Nodes) her birinde bir küme işçi süreci (Cluster Worker Process) çalışır ve sürücü bunlara bağlıdır.

### 8.3 Diller

Spark ile çalışılabilecek diller slaytta Java, Scala, PySpark, Spark SQL ve SparkR olarak gösterildi (ekrandan, 00:45:00). Konuşmacı Scala'nın semantiğinin Python'a oldukça benzediğini, ama değişkenlerin katı ve statik olarak bildirildiğini, Python'daki gibi genişletilemediğini anlattı. Python'daki bu esneklik harikadır ama Python'u çok yavaşlatır; Scala Python gibidir ama çok daha hızlıdır. Spark ile, küçük dosyaları tek bir makinede işlemek yerine dağıtık diskteki büyük dosyaları birden çok sunucuda işlemek mümkündür.

> **Hocanın vurgusu:** Performans gerekiyorsa Java ya da Scala'ya bağlı kalmak gerekir. Spark'ın kendi hazır fonksiyonları kullanıldığında ve kullanıcı tanımlı fonksiyon yazılmadığında PySpark'ın performansı da yeterlidir; ama kendi geliştirdiğimiz özel fonksiyonlar gerekiyorsa Scala ya da Java kullanılmalıdır.

### 8.4 Çalışma kipleri

Spark üç farklı kipte çalışabilir:

- **Küme kipi (cluster mode):** sürücü programı kümeye gönderilir ve orada çalışır; iş tamamlanırken istemcinin bağlı kalması gerekmez. <!-- BELİRSİZ: Küme kipinin anlatımı altyazıda kısmen bozuk (00:47:29-00:48:04). -->
- **İstemci kipi (client mode):** kod istemcide çalışır ve kümeye görevler gönderir. Bu yüzden iş bitene kadar sürekli kümeye bağlı kalmak gerekir; görevi bırakıp sonucu beklemek mümkün değildir. Avantajı, programın sunucuya aktarılmasının gerekmemesidir.
- **Yerel kip (local mode):** küme yoktur, Spark kendi makinemizde çalışır. Genellikle öğrenciler ya da geliştirme süreci için, kod yazmak ve denemek amacıyla kullanılır; hesap yapmak için kullanılmaz, çünkü Spark'ı tek makinede çalıştırmanın geliştirme dışında anlamı yoktur.

### 8.5 Uygulama yürütme

Konuşmacı bir Spark uygulamasının yürütülmesini şöyle anlattı (ekrandan, 00:50:00): istemci Spark uygulamasını çalıştırır, uygulama sürücüye gönderilir; sürücü bu uygulama için hangi makinenin yönetici olacağına karar verir, kod o makineye aktarılır ve o makine bu uygulamanın sürücüsü olur. Her makinede gereken kaynaklara göre bir ya da daha fazla konteyner bulunabilir. Kodda Spark Context ya da Spark Session denen bir nesne oluşturulur; bu nesne üzerinden kaynaklar (ör. CPU) belirlenir. Slayttaki çizimin ilk aşamasında sürücü süreci işçilerdeki görevlere iş gönderir; ikinci aşamada işçi düğümlerdeki görevler arasında veri alışverişi görülür. <!-- BELİRSİZ: Spark Session ile kaynak ayarlarının ayrıntısı altyazıda bozuk. -->

### 8.6 Spark araç takımı

Spark ortamında altta RDD'ler (Resilient Distributed Datasets, esnek dağıtık veri kümeleri) denen özel veri yapıları bulunur. Bunların üzerinde DataFrame'ler kullanılır. Konuşmacı DataFrame kavramının R'da yaratıldığını, sonra pandas tarafından devralındığını; aynı kavramın aynı ya da hemen hemen aynı API ve işlevsellikle Spark'ta da uygulandığını anlattı. Spark'ta SQL de kullanılabilir; normal SQL ile aynı biçimde yazılır ama dağıtık sistemlerde çalışır.

## 9. Spark Catalyst Optimizer, Dönüşümler ve Tembel Değerlendirme

### 9.1 Catalyst Optimizer

Birkaç yıl önce Spark'a Catalyst Optimizer adlı bir bileşen eklendi. Konuşmacı bunun ilişkisel veritabanlarındaki sorgu optimizasyonuyla hemen hemen aynı şey olduğunu söyledi: ilişkisel cebir ifadeleri, daha hızlı yürütülecek bir işlem dizisi elde etmek için dönüşümlerle optimize edilir.

Slaytın üst kısmındaki mimari (ekrandan, 00:55:00):

```text
JDBC      Console      User Programs (Java, Scala, Python)
  |          |              |                  |
  v          v              v                  |
+--------------------------------------+       |
| Spark SQL          DataFrame API     |       |
| Catalyst Optimizer                   |       |
+--------------------------------------+       |
                  |                            |
                  v                            v
+--------------------------------------------------+
| Spark: Resilient Distributed Datasets            |
+--------------------------------------------------+
```

Alt kısımdaki optimizasyon aşamaları:

```text
SQL Query / DataFrame
  -> Unresolved Logical Plan
  -> [Analysis, Catalog ile] Logical Plan
  -> [Logical Optimization] Optimized Logical Plan
  -> [Physical Planning] Physical Plans (birden çok aday)
  -> Cost Model
  -> Selected Physical Plan
  -> [Code Generation] RDDs
```

Konuşmacı DataFrame işlemlerinin de aynı biçimde optimize edildiğini anlattı: sıralama, gruplama (group by), seçme ve filtreleme SQL'deki işlemlerle aynıdır. Bu yüzden Catalyst hem Spark SQL hem PySpark için çalışır ve Spark'taki hesapları hızlandırır.

### 9.2 Dar ve geniş dönüşümler

Dönüşümler yerel ya da genel olabilir. Yerel olanlara dar dönüşüm (narrow transformation) denir: tek bir düğüm üzerinde yapılabilen dönüşümlerdir ve Spark bunları yalnız bellekte yapar. Geniş dönüşümler (wide transformation) ise düğümler arasında veri aktarımı gerektirir. <!-- BELİRSİZ: Geniş dönüşüm anlatımı altyazıda bozuk (00:57:48-00:59:21). -->

Konuşmacıya göre asıl soru, bir işte kaç yerel (dar) ve kaç geniş dönüşüm olduğudur; optimizasyon burada da yardımcı olabilir.

### 9.3 Yönlü döngüsüz çizge ve tembel değerlendirme

Slaytta iki örnek gösterildi (ekrandan, 01:00:00):

- **Birinci örnek:** CSV dosyası → `Read` (dar) → DataFrame (1 bölüm) → `Sort` (geniş) → DataFrame (5 bölüm) → `take(3)` → `Array(...)`.
- **İkinci örnek:** CSV dosyası → `Read` → DataFrame → `groupBy` → Grouped DataFrame → `Sum` → DataFrame → `Rename Column` → DataFrame → `Sort` → DataFrame → `Limit` → DataFrame → `Collect` → `Array(...)`. Slaytta `groupBy` ve `Sum` birlikte "tek işlem" (One operation) olarak işaretlenmiştir.

Slaytta dönüşümler mavi, eylemler (`take(3)`, `Collect`) kırmızı yazılmıştır. Spark, dönüşümleri bir yönlü döngüsüz çizge (DAG) olarak kaydeder ve bir eylem çağrılana kadar hesabı başlatmaz; buna tembel değerlendirme (lazy evaluation) denir. <!-- BELİRSİZ: Bu slaytın sözlü anlatımı altyazıda büyük ölçüde bozuk; açıklama slayttaki işaretlemeye dayanır. -->

Konuşmacı tembel değerlendirme yaklaşımının NVIDIA kartlarıyla, yani GPU'larla çalışırken de kullanıldığını ekledi.

> **Ek bilgi (derste anlatılmadı):** Tembel değerlendirme sayesinde Spark bütün dönüşüm zincirini eylem çağrılmadan önce görür ve Catalyst gibi bir optimize edici, örneğin filtreleri okumaya yakın bir yere taşıyarak ya da gereksiz sütunları baştan atarak daha verimli bir plan seçebilir.

### 9.4 Kaynak önerisi

Son slaytta konuşmacı veri mühendisliğiyle ilgilenenlere kitaplar önerdi: biri veri mühendisliğinin temelleri ve bir veri mühendisinin nasıl çalıştığı üzerine, diğeri Spark üzerine. <!-- BELİRSİZ: Kitap adları altyazıda okunamıyor ve ilgili slaytın karesi yok. --> Ardından normal kod ile yüksek performanslı kod arasındaki farka değindi: konuşmacıya göre kod normal biçimde de çalışır ama verimlilik açısından daha iyi yazılabilir. <!-- BELİRSİZ: Kapanıştaki performans anlatımı altyazıda bozuk (01:03:39-01:04:23). -->

## Örnek Sorular

**Soru 1** (derste sözlü, 00:30:16): Veriyi toplu (batch) işleme ile akış (streaming) işleme arasındaki farklar nelerdir?

<!-- BELİRSİZ: Derste verilen cevap altyazıda bozuk ("Batchı olarak, zaman..."). -->

> **Çözüm (derste verilmedi):** Toplu işlemede veri belirli bir süre boyunca birikir ve sonra büyük bir küme hâlinde, genellikle zamanlanmış olarak bir kerede işlenir; gecikme yüksektir ama verim (throughput) yüksektir. Akış işlemede ise veri geldikçe, kayıt kayıt ya da çok küçük parçalar hâlinde, sürekli işlenir; amaç düşük gecikmedir. Delta Lake'in "Unified Batch/Streaming" özelliği, aynı tablonun hem toplu hem akış işlerinde kullanılabilmesi anlamına gelir.

**Soru 2** (ekrandan, 00:10:00): Üç sütunlu (String: a, b, c; Int: 1, 2, 3; Date: 2020-01, 2020-02, 2020-03) bir tablo CSV, ORC ve Parquet (satır grubu boyutu 2) biçimlerinde dosyaya hangi sırayla yazılır?

> **Çözüm (slayttan):** CSV (satır tabanlı): `a, 1, 2020-01, b, 2, 2020-02, c, 3, 2020-03`. ORC (sütun tabanlı): `a, b, c, 1, 2, 3, 2020-01, 2020-02, 2020-03`. Parquet (karma, satır grubu = 2): ilk grup a ve b satırlarını, ikinci grup yalnız c satırını içerir; her grubun içinde sütunlar ayrı tutulur. Slayttaki dizilim `a, b, 2020-01, 2020-02, 1, 2, c, 3, 2020-03` biçimindedir.

## Dersin Toparlaması

Bu oturumda büyük verinin dosyada nasıl saklandığı ve nasıl işlendiği ele alındı. Satır tabanlı CSV'nin ekleme ve serileştirmede kolay, ama büyük tabloları filtrelemede pahalı olduğu; sütun tabanlı ORC'nin yalnız gereken sütunları okumayı, indeks ve istatistikleri dosya içinde tutmayı ve hızlı sıkıştırmayı sağladığı; Parquet'in satır grupları içinde sütun tabanlı karma düzeniyle bugün en yaygın biçim olduğu anlatıldı. Avro şema evrimi açısından karşılaştırıldı. Ardından lakehouse mimarisi ve bu mimarinin temelini oluşturan Delta Lake tanıtıldı: Parquet veri dosyaları üzerine kurulan `_delta_log` işlem kayıtları sayesinde ACID işlemler, zamanda yolculuk ve denetim geçmişi elde edilir; alternatif olarak Apache altındaki Iceberg anıldı.

Oturumun ikinci yarısında Apache Spark anlatıldı: bellekte işleme ve diske yalnız karıştırma sırasında yazma, sürücü-işçi küme yapısı, desteklenen diller ve performans farkları, küme/istemci/yerel çalışma kipleri, RDD-DataFrame-SQL araç takımı, Catalyst Optimizer'ın sorgu planlama aşamaları, dar ve geniş dönüşümler ve DAG üzerinde tembel değerlendirme. Böylece ilk oturumda anlatılan Hadoop, HDFS ve Hive temelinin üzerine modern veri mühendisliği araçları yerleştirilmiş oldu.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
