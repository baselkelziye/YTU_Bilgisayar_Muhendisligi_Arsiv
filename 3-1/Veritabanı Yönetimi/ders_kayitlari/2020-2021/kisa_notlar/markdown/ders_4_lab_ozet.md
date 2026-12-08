# Ders 4 Lab Çalışma Özeti: SQL'e Giriş, DDL ve DML Komutları, PostgreSQL ve pgAdmin

<!-- BELİRSİZ: Bu kayda eşlenen ekran kareleri başka bir lab oturumuna (çok tablolu sorgular) ait; bu oturumun slaytları görülemedi. Aşağıdaki SQL ifadeleri anlatımdan kurulmuştur; sütun adları, varchar uzunlukları ve örnek değerler slayttakiyle birebir aynı olmayabilir. -->

## Genel Konular

- Veritabanı ve tablo kavramı
  - Veritabanı, verilerin ve bu veriler arasındaki ilişkilerin tablolar halinde tutulduğu yapıdır. Veriler özel komutlarla tablolara yazılır, tablolardan geri çekilir ve sorgulanır.
  - Bir üniversitedeki bütün bilgiler (öğrenci, personel, öğretim üyesi, dersler) tek bir büyük tabloya konmaz. Öğrenciler bir tabloda, dersler başka bir tabloda tutulur; hangi öğrencinin hangi dersi aldığı da ayrı bir ilişki tablosunda yalnız öğrenci numarası ve ders koduyla tutulur. Böylece erişim kolaylaşır ve hızlanır.
  - Tablo bir Excel sayfası gibi düşünülebilir: dikey sütunların (column) adları vardır, her yatay satıra kayıt (record) denir.
- SQL ve veritabanı yönetim sistemleri
  - SQL (Structured Query Language), veritabanına kayıt eklemek, kayıtları silmek, güncellemek ve belli şartı sağlayan kayıtları sorgulamak için kullanılan sorgu dilidir.
  - SQL komutlarını çalıştırmak için bir veritabanı yönetim sistemi gerekir: PostgreSQL, MySQL, Microsoft SQL Server (MSSQL) gibi. Labda PostgreSQL kullanılır.
  - PostgreSQL ile birlikte gelen pgAdmin, tarayıcıda açılan grafik bir arayüzdür ve yerel veritabanı sunucusuna bağlanır.
- SQL komutlarının iki grubu
  - DDL (Data Definition Language): veritabanını ve tabloları tanımlarken kullanılır. CREATE, DROP, ALTER, RENAME.
  - DML (Data Manipulation Language): var olan tablodaki kayıtlar üzerinde işlem yaparken kullanılır. INSERT, DELETE, UPDATE (ve sorgu için SELECT).
- DDL komutları
  - `CREATE DATABASE university;` ile veritabanı, `CREATE TABLE student (...)` ile tablo oluşturulur. Parantez içine her sütun adı, veri tipi ve varsa özellikleri virgülle ayrılarak yazılır.
  - `DROP TABLE student;` tabloyu tamamen siler.
  - `ALTER TABLE` tablonun adını ve sütunlarını değiştirir: tabloyu yeniden adlandırma, sütun ekleme, sütun silme, sütun adını değiştirme.
- Veri tipleri ve sütun özellikleri
  - Sayısal tipler: `int` (integer), `bigint`, `smallint`, ondalıklı sayılar için `float`; tarih için `date`.
  - Karakter tipleri: `char(n)` ve `varchar(n)`.
  - `NOT NULL`: sütun yeni kayıt girilirken boş bırakılamaz.
  - `PRIMARY KEY`: sütundaki değer her kayıt için tektir, iki kayıtta aynı olamaz (öğrenci numarası, kimlik numarası gibi).
- DML komutları
  - `INSERT INTO ... VALUES (...)` yeni kayıt (satır) ekler; istenirse yalnız belli sütunlar verilir.
  - `DELETE FROM ... WHERE ...` şartı sağlayan kayıtları siler.
  - `UPDATE ... SET ... WHERE ...` var olan kayıtların belli alanlarını değiştirir.
- SELECT ile sorgulama
  - `SELECT sütunlar FROM tablo WHERE koşul` yapısı; `*` bütün sütunları getirir.
  - `LIKE '%r%'` ile bir harf geçen değerleri arama; `<`, `>` ve `BETWEEN` ile aralık sorgusu.
- pgAdmin'de uygulama
  - Query Tool açma, tablo oluşturma, sütun ekleme, kayıt ekleme, güncelleme, sorgulama; tabloyu arayüzden oluşturma; sorguları `.sql` dosyası olarak kaydetme.

## Hocanın Özellikle Vurguladığı Kısımlar

- Komut seçimi işlem türüne göre yapılır
  - Tablo ya da sütun düzeyinde (sütun ekleme, silme, ad değiştirme) bir değişiklik yapılacaksa `ALTER TABLE` kullanılır.
  - Kayıt düzeyinde işlemde ekleme için `INSERT`, silme için `DELETE`, değiştirme için `UPDATE` kullanılır.
  - Var olan bir kaydın boş kalan alanını doldurmak bir güncellemedir; bunun için `INSERT` değil `UPDATE` kullanılır. `INSERT` yalnız tablonun altına yepyeni bir satır eklerken kullanılır.
- `WHERE` şartı olmayan `DELETE` tehlikelidir
  - `DELETE FROM student;` tablodaki bütün satırları siler. Belli bir kaydı silmek için mutlaka `WHERE` ile şart verilir.
- `UPDATE` şartının tekil olması gerekir
  - `WHERE name = 'Veli'` gibi tekil olmayan bir sütuna göre güncelleme, o adı taşıyan bütün kayıtları değiştirir. Belli bir kaydı değiştirmek için primary key gibi tekil bir sütun kullanılmalıdır.
- Veri tipi tanımda zorunludur
  - Sütun eklerken ya da tablo oluştururken veri tipi verilmeden editör tanıma izin vermez. Tip bir kez tablo oluşturulurken belirtilir; kayıt eklerken tekrar yazılmaz, uygun olmayan tipte değer girilirse hata alınır.
- `NOT NULL` uygulamada
  - Numara sütunu `NOT NULL` tanımlanmadığı için numarasız bir kayıt eklenebildi ve o alan NULL göründü. `NOT NULL` olsaydı bu kayıt hata verirdi.
- SELECT ileride sürekli kullanılacak
  - Sonraki lablar büyük ölçüde SELECT sorguları üzerine kuruludur; komutlar ezber niteliğinde olduğu için PostgreSQL kurulup pratik yapılması önerildi.

## Kısa Tekrar Notları

- Tablo: sütunlar (alanlar) + satırlar (kayıtlar).
- DDL: CREATE, DROP, ALTER, RENAME. DML: INSERT, DELETE, UPDATE.
- `char(n)` bellekte sabit n karakter ayırır; `varchar(n)` en fazla n karakterdir ve yalnız kullanılan kadar yer kaplar.
- `NOT NULL` = boş geçilemez; `PRIMARY KEY` = tekil, tekrar etmez.
- Tablo adını değiştirme: `ALTER TABLE student RENAME TO ogrenci;`
- Sütun ekleme: `ALTER TABLE student ADD phone varchar(n);` (tip zorunlu).
- Sütun silme: `ALTER TABLE student DROP birthdate;`
- Sütun adı değiştirme: `ALTER TABLE student RENAME std_no TO stdno;`
- Kayıt ekleme: `INSERT INTO student VALUES (...);` ya da `INSERT INTO student (name) VALUES ('Veli');`
- Silme: `DELETE FROM student WHERE first_name = 'Ali';` (şartsız hepsini siler, şart sağlayan satırın tamamı silinir).
- Güncelleme: `UPDATE student SET address = 'Davutpaşa' WHERE std_no = ...;`
- Sorgu: `SELECT * FROM student;`, `SELECT std_no FROM student WHERE name = 'Ali';`
- `LIKE '%r%'`: içinde r geçen; `>` ve `<` sınırları dahil etmez, `>=`, `<=` ve `BETWEEN` dahil eder.
- SQL anahtar kelimelerinde ve tırnaksız tablo/sütun adlarında büyük/küçük harf farkı yoktur; PostgreSQL adları küçük harfe çevirir.
- pgAdmin'de bir betikte yalnız yeni yazılan satır seçilip çalıştırılmalıdır; aksi halde baştaki `CREATE TABLE` yeniden çalışır ve "tablo zaten var" hatası verir.

## Detaylı Açıklamalar

### Veritabanı, tablo ve SQL

Veritabanı, veriyi tek bir dev tabloda değil, konularına göre ayrılmış tablolarda tutar. Üniversite örneğinde öğrenci tablosunda yalnız öğrenciyle ilgili bilgiler (ad, soyad, numara, adres), ders tablosunda yalnız dersle ilgili bilgiler (ders kodu, veren öğretim üyesi vb.) bulunur. "Hangi öğrenci hangi dersi alıyor" bilgisi ise üçüncü bir tabloda öğrenci numarası ve ders kodu eşleşmesi olarak tutulur. Böylece her bilgi tek yerde durur ve tablolar arası ilişkiler üzerinden hızlıca erişilir. Bu ilişkilerin ayrıntısı ilerideki haftalarda işlenir.

SQL bu tabloları tanımlamak, doldurmak, değiştirmek ve sorgulamak için kullanılan bir sorgu dilidir. Komutlar PostgreSQL gibi bir veritabanı yönetim sistemi üzerinde çalışır. pgAdmin, PostgreSQL kurulumuyla birlikte gelen ve tarayıcıda açılan arayüzdür; sol taraftaki ağaçta sunucu, veritabanları, şemalar ve tablolar görünür. Kurulum sırasında belirlenen parola, pgAdmin'den veritabanına bağlanırken istenir. Yalnız pgAdmin'i indirmek yetmez; asıl veritabanı sunucusu PostgreSQL'dir, pgAdmin ona bağlanan bir istemcidir.

### Tablo oluşturma ve veri tipleri

Tablo oluşturmanın genel biçimi şöyledir (sütun uzunlukları temsilîdir):

```sql
CREATE DATABASE university;

CREATE TABLE student (
    std_no      int          NOT NULL PRIMARY KEY,
    first_name  varchar(20)  NOT NULL,
    last_name   varchar(20)  NOT NULL,
    address     varchar(50)
);
```

<!-- BELİRSİZ: Slayttaki sütun adları ve last_name/address uzunlukları görülemedi; first_name için 20 karakter altyazıda geçiyor, adresin daha uzun tutulduğu söyleniyor. -->

Her sütun için veri tipi vermek zorunludur. Tip, sütuna hangi türde değer gireceğini ve bellekte ne kadar yer ayrılacağını belirler. `int`, `bigint`, `smallint` tam sayılar, `float` ondalıklı sayılar, `date` tarih için kullanılır. `char(10)` her değer için bellekte sabit 10 karakterlik yer ayırır; `varchar(10)` ise en fazla 10 karakter kabul eder ama yalnız değerin uzunluğu kadar yer kullanır, bu yüzden daha ekonomiktir.

`NOT NULL` yazılan sütun yeni kayıt girilirken boş bırakılamaz; örnekte numara, ad ve soyad zorunlu, adres isteğe bağlıdır. `PRIMARY KEY` ise sütundaki değerin her kayıtta tekil olduğunu söyler; öğrenci numarası, kimlik numarası, id gibi alanlar tipik primary key'dir. Anahtarlar konusu derste ayrıca işlenir.

### ALTER TABLE ile tablo ve sütun değişiklikleri

```sql
DROP TABLE student;                              -- tabloyu sil
ALTER TABLE student RENAME TO ogrenci;           -- tablo adını değiştir
ALTER TABLE student ADD birthdate date;          -- sütun ekle (tip zorunlu)
ALTER TABLE student DROP birthdate;              -- sütun sil
ALTER TABLE student RENAME std_no TO stdno;      -- sütun adını değiştir
```

`ALTER TABLE` komutunda önce değişiklik yapılacak tablonun adı verilir. Sistem o tabloya gider, sütunlarını okur; `RENAME eski TO yeni` dendiğinde verilen adın bir sütun adı olduğunu bu yüzden bilir. Bu komutlar satırlara (kayıtlara) değil, sütunlara ve tablonun kendisine dokunur.

### INSERT, DELETE, UPDATE

```sql
INSERT INTO student VALUES (<numara>, '<ad>', '<soyad>');          -- bütün sütunlar sırayla
INSERT INTO student (std_no, first_name) VALUES (<numara>, '<ad>'); -- yalnız belirtilen sütunlar

DELETE FROM student WHERE std_no = 10;   -- şartı sağlayan satırı sil
DELETE FROM student;                     -- bütün satırları siler!

UPDATE student SET first_name = 'Veli' WHERE std_no = <numara>;
```

<!-- BELİRSİZ: Slayttaki INSERT, DELETE ve UPDATE örneklerinin değerleri görülemedi; numara, ad ve soyad yer tutucu olarak yazıldı. Slaytta tablo üç sütunlu (numara, ad, soyad) olarak anlatılıyor. -->

Bütün sütunlara değer girilecekse tablo adından sonra sütun listesi yazılmaz, değerler tanım sırasıyla verilir. Yalnız bazı sütunlara değer girilecekse sütun adları parantez içinde yazılır ve `VALUES` bu sırayla eşleşir. `DELETE` ile silinen şey her zaman bütün satırdır; şart yazılmazsa tablo boşaltılır. `UPDATE` ile `SET` kısmında değişecek alan ve yeni değer, `WHERE` kısmında hangi kayıtların değişeceği verilir.

### Slayttaki alıştırmalar

Beş sütunlu (öğrenci numarası, ad, soyad, adres, doğum tarihi) bir `student` tablosu üzerinde dört alıştırma yapıldı:

- Adı Ali olan kayıtları silme: `DELETE FROM student WHERE first_name = 'Ali';`
- `birthdate` sütununun adını doğum tarihi yapma: `ALTER TABLE student RENAME birthdate TO dogum_tarihi;`
- Tabloya telefon sütunu ekleme: `ALTER TABLE student ADD phone varchar(n);`
- Belli numaralı öğrencinin adresini Davutpaşa yapma: `UPDATE student SET address = 'Davutpaşa' WHERE std_no = ...;`

<!-- BELİRSİZ: Alıştırmalardaki öğrenci numarası, telefon sütununun adı ve uzunluğu ile yeni sütun adının yazımı slayttan doğrulanamadı. -->

### pgAdmin'de adım adım uygulama

Query Tool açılıp önce sütunsuz bir `student` tablosu oluşturuldu, ardından iki sütun `ALTER TABLE` ile eklendi:

```sql
CREATE TABLE student ();
ALTER TABLE student ADD std_no int;
ALTER TABLE student ADD name varchar(20);
INSERT INTO student VALUES (10, 'Ali');
INSERT INTO student (name) VALUES ('Veli');
UPDATE student SET std_no = 20 WHERE name = 'Veli';
```

İlk denemede `ADD` unutulduğu için hata alındı. Ayrıca betik baştan çalıştırıldığında `CREATE TABLE` satırı tekrar çalışıp "tablo zaten var" hatası verdiğinden, yalnız yeni satırları seçip çalıştırmak gerekti. İkinci kayıtta numara verilmediği için `std_no` NULL göründü; sütun `NOT NULL` olsaydı bu kayıt reddedilirdi. Eksik numara sonradan `UPDATE` ile verildi. Bu `UPDATE` cümlesinin anlamı "adı Veli olan bütün kayıtların numarasını 20 yap"tır; tabloda tek Veli olduğu için yalnız bir satır değişti.

### SELECT

```sql
SELECT name FROM student;               -- yalnız ad sütunu
SELECT std_no, name FROM student;       -- iki sütun
SELECT * FROM student;                  -- bütün sütunlar
SELECT std_no FROM student WHERE name = 'Ali';   -- sonuç: 10
```

`SELECT`'ten sonra her zaman sütun adları, `FROM`'dan sonra tablo adı, `WHERE`'den sonra koşul yazılır. Okunurluk için bu üç kısım alt alta yazılır; ilerideki çok tablolu ve çok koşullu sorgularda bu düzen önem kazanır.

Slaytta iki örnek daha vardı:

```sql
SELECT first_name, last_name
FROM student
WHERE last_name LIKE '%r%';      -- soyadında r geçenler

SELECT *
FROM student
WHERE std_no > 1044 AND std_no < ...;   -- sınırlar dahil değil
```

<!-- BELİRSİZ: Aralık örneğinin alt sınırı altyazıda "1044" diye geçiyor, üst sınır söylenmedi; slayttan doğrulanamadı. -->

`>` ve `<` sınır değerlerini dahil etmez; dahil etmek için `>=` ve `<=` ya da `BETWEEN a AND b` kullanılır (`BETWEEN` iki ucu da kapsar).

- **Ders sonrası not:** Silme örneğindeki soruya "Ali ile başlayan bütün bilgilerini siliyor" diye cevap verildi; `WHERE first_name = 'Ali'` yalnız adı tam olarak Ali olan satırları siler. Ali ile başlayanlar için `LIKE 'Ali%'` gerekir.
- **Ders sonrası not:** Büyük/küçük harf duyarsızlığı SQL anahtar kelimeleri ve tırnaksız adlar için geçerlidir; tırnak içindeki değerler (`'Ali'`) ve PostgreSQL'de `LIKE` büyük olasılıkla büyük/küçük harfe duyarlıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
