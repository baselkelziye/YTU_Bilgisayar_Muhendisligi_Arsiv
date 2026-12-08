# Ders 4 Lab Genişletilmiş Notu: SQL'e Giriş, DDL ve DML Komutları, PostgreSQL ve pgAdmin

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- BELİRSİZ: Bu kayda eşlenen ekran kareleri başka bir lab oturumuna (çok tablolu sorgular, company veritabanı) ait; bu oturumun slaytları ve pgAdmin ekranı görülemedi. Not yalnız altyazıdan yazıldı. SQL ifadeleri anlatımdan kuruldu; sütun adları, varchar uzunlukları ve örnek değerler slayttakiyle birebir aynı olmayabilir. -->

## İçindekiler

- 1. Labın İşleyişi ve Kullanılacak Araçlar
- 2. Veritabanı ve Tablo Kavramı
- 3. SQL ve Veritabanı Yönetim Sistemleri
- 4. DDL ve DML: SQL Komutlarının İki Grubu
- 5. CREATE TABLE, Veri Tipleri ve Sütun Özellikleri
- 6. DROP ve ALTER TABLE
- 7. Kayıt İşlemleri: INSERT, DELETE, UPDATE
- 8. Slayttaki Alıştırmalar
- 9. pgAdmin'de Uygulama
- 10. SELECT ile Sorgulama
- 11. Ders Sonu Soru-Cevaplar
- Örnek Sorular
- Dersin Toparlaması

## 1. Labın İşleyişi ve Kullanılacak Araçlar

Bu oturum, Veritabanı Yönetimi dersinin SQL'e giriş labıdır. Lab, teorik derste ayrıntısıyla görülmeyen SQL komutlarını anlatmak için vardır: konu slayttan anlatılır, ardından örnekler uygulamalı olarak çözülür. Öğrencilerin kendi bilgisayarlarına PostgreSQL kurup aynı komutları denemeleri beklenir.

Labda veritabanı sistemi olarak PostgreSQL, arayüz olarak da onunla birlikte gelen pgAdmin kullanılır. pgAdmin tarayıcıda açılan ve yerel veritabanına bağlanan bir arayüzdür. Dönem içinde bir hafta, Java uygulamasından veritabanına JDBC ile nasıl bağlanıldığı da gösterilecektir. Bunun dışında labın içeriği tamamen SQL sorgularını öğrenmeye yöneliktir.

**Soru:** Bu bağlantı için hangi düzeyde Java bilgisi gerekir? **Cevap:** Çok basit düzeyde. Örneğin bir hastane otomasyonu düşünülebilir: hasta kaydedilir, kimlik numarası girilince hastanın bilgileri çekilir. Arayüz basittir; asıl önemli olan arka planda veritabanına bağlanıp INSERT gibi SQL komutlarını kullanmaktır.

## 2. Veritabanı ve Tablo Kavramı

Kaba tanımıyla veritabanı, verilerin ve bu veriler arasındaki ilişkilerin tutulduğu yerdir. Veriler tablolar halinde tutulur; özel komutlarla tablolara yazılır, tablolardan geri çekilir ve sorgulanır.

Neden tablolara bölündüğünü anlamak için bir üniversite düşünülebilir. Üniversitenin öğrencisi, personeli, öğretim üyesi, dersleri vardır ve bunların hepsini tek bir Excel sayfasına koymak mümkün değildir. Bunun yerine:

- Bir tabloda yalnız öğrenciler tutulur: ad, soyad, numara, adres vb.
- Başka bir tabloda dersler tutulur: ders kodu, dersi veren öğretim üyesi, dersle ilgili bilgiler.
- Üçüncü bir tabloda da "şu numaralı öğrenci şu kodlu dersi alıyor" bilgisi tutulur.

Böylece "şu öğrenci şu isimli dersi şu hocadan aldı" gibi uzun bilgiler her seferinde tek tabloya tekrar tekrar yazılmaz. Bilgiler ayrı tablolarda durur, aralarındaki ilişki tablosu üzerinden hızlıca erişilir. Bu ilişkilerin ayrıntısı ilerleyen haftalarda görülecektir.

Bir tablonun yapısı da bir Excel tablosuna benzer. Dikey sütunların (column) adları vardır; her yatay satıra kayıt (record) denir. Tablo kabaca sütunlar ve satırlardan oluşur.

## 3. SQL ve Veritabanı Yönetim Sistemleri

SQL, "Structured Query Language", yani yapılandırılmış sorgu dilidir. SQL komutlarıyla veritabanına kayıt eklenir, kayıtlar üzerinde değişiklik yapılır (silme, güncelleme) ve sorgular çekilir: istenen şartı sağlayan kayıtlar ekrana getirilir.

Bu komutları çalıştırmak için bir veritabanı yönetim sistemine ihtiyaç vardır. Yaygın olanlar PostgreSQL, MySQL ve Microsoft SQL Server'dır (MSSQL). Labda PostgreSQL kullanılır; Windows'ta da Mac'te de çalışır. PostgreSQL indirilip kurulduğunda pgAdmin de birlikte gelir. pgAdmin'den doğrudan sorgu yazılabilir ve veritabanına bağlantı kurulabilir.

## 4. DDL ve DML: SQL Komutlarının İki Grubu

SQL komutları temelde iki gruba ayrılır:

- **DDL (Data Definition Language):** Veriyi ilk kez tanımlarken, yani veritabanını ve tabloları oluştururken kullanılan komutlar: `CREATE`, `DROP`, `ALTER`, `RENAME`. Bunlar tablo düzeyinde işlem yapar. Örneğin hiçbir şey yokken `CREATE DATABASE <ad>` ile veritabanı oluşturulur, `DROP` ile silinir. Tablolar da `CREATE TABLE` ile oluşturulur, `DROP TABLE` ile silinir. `ALTER` ile tablonun sütunları değiştirilir: sütun eklenir, silinir, adı değiştirilir.
- **DML (Data Manipulation Language):** Var olan bir tablodaki veri üzerinde işlem yaparken kullanılan komutlar: kayıt eklerken, silerken, değiştirirken. `INSERT`, `DELETE`, `UPDATE` bu gruptadır.

## 5. CREATE TABLE, Veri Tipleri ve Sütun Özellikleri

### 5.1 Veritabanı ve tablo oluşturma

İlk adım veritabanını oluşturmaktır. Slayttaki örnekte veritabanının adı `university`'dir. Ardından bu veritabanının tabloları `CREATE TABLE` ile oluşturulur: komuttan sonra tablonun adı (örnekte `student`) yazılır, parantez açılır ve parantez içine sütunlar tek tek, aralarına virgül konarak yazılır. Slayttaki tablo dört sütunluydu ve anlatıma göre aşağıdakine benzer biçimdeydi:

```sql
CREATE DATABASE university;

CREATE TABLE student (
    std_no      int          NOT NULL PRIMARY KEY,
    first_name  varchar(20)  NOT NULL,
    last_name   varchar(20)  NOT NULL,
    address     varchar(50)
);
```

<!-- BELİRSİZ: Slayttaki sütun adlarının yazımı ve last_name ile address uzunlukları görülemedi. Altyazıda first_name için 20 karakter sınırı geçiyor; adresin daha uzun bir sınırla tanımlandığı söyleniyor. -->

Slaytta sütun adı, tip ve özellikler ayrı renklerle gösterilmişti. Bu yalnız anlatım içindir; editör kendi renklendirmesini yapar, yan yana yazılan ifadeleri doğru yorumlar.

### 5.2 Veri tipleri

Her sütun için mutlaka bir veri tipi verilir. Tip, sütuna hangi türde verinin (sayı mı, karakter mi) gireceğini ve verinin büyüklüğüne göre bellekte ne kadar yer ayrılacağını belirler. Anlatılan tipler:

- `int` (integer), `bigint`, `smallint`: tam sayılar.
- `float`: ondalıklı sayılar.
- `char(n)` ve `varchar(n)`: karakter dizileri (string).
- `date`: tarih.

`char` ile `varchar` arasındaki fark bellek kullanımındadır. `char(10)` denince bellekte her değer için sabit 10 karakterlik yer ayrılır. `varchar(10)` ise en fazla 10 karakter kabul eder ama değer ne kadar uzunsa o kadar yer kaplar; baştan sabit yer ayırmaz. Bu yüzden `varchar` daha ekonomiktir, yine de en baştan en fazla kaç karakter alınacağı belirtilir. Örnekte `first_name varchar(20)` "bu sütuna en fazla 20 karakterlik bir metin girilebilir" demektir.

### 5.3 NOT NULL

`NOT NULL` her sütuna verilmek zorunda olan bir özellik değildir. Bir sütun `NOT NULL` tanımlanırsa yeni kayıt girilirken o sütun asla boş bırakılamaz. Örnekte numara, ad ve soyad `NOT NULL` tanımlanmış, yani hiçbiri boş olamaz. Adres sütununa bu özellik yazılmamıştır; adres boş kalabilir.

### 5.4 PRIMARY KEY

Numara sütununa diğerlerinde olmayan bir özellik daha verilmiştir: `PRIMARY KEY`. Anahtarlar konusu ilerleyen haftalarda teorik derste ayrıntılı işlenecek; burada bir sütun özelliği olarak görülür. Bir sütun primary key yapılırsa, tabloya yüzlerce ya da binlerce kayıt girilse de iki kayıtta o sütunun değeri aynı olamaz. Primary key birincil ve tekil (unique) bir anahtardır. Öğrenci numaraları, id'ler, kimlik numaraları tipik primary key örnekleridir: o kayda özeldir ve asla tekrar etmez.

## 6. DROP ve ALTER TABLE

### 6.1 Tabloyu silme

```sql
DROP TABLE student;
```

`DROP TABLE` tabloyu tamamen siler.

### 6.2 Tablonun adını değiştirme

```sql
ALTER TABLE student RENAME TO ogrenci;
```

`ALTER TABLE` komutu tablonun ve sütunlarının yapısında değişiklik yapar. Önce hangi tabloda değişiklik yapılacağı, yani tablonun adı verilir. `RENAME TO` ile `student` tablosunun adı `ogrenci` olarak değiştirilir.

### 6.3 Sütun ekleme, silme ve adını değiştirme

```sql
ALTER TABLE student ADD birthdate date;        -- sütun ekleme
ALTER TABLE student DROP birthdate;            -- sütun silme
ALTER TABLE student RENAME std_no TO stdno;    -- sütun adını değiştirme
```

<!-- BELİRSİZ: Slayttaki sütun ekleme örneğinin sütun adı ve tipi ile yeni sütun adının yazımı görülemedi; silme örneğinde "birthday/birthdate" sütunu geçiyor. -->

Sütun eklerken `ADD`'den sonra sütun adı ve mutlaka tipi yazılır; tip belirtilmeden editör tanıma izin vermez. Sütun silerken `DROP`'tan sonra yalnız sütun adı yazılır. Sütun adı değiştirirken `RENAME eski_ad TO yeni_ad` biçimi kullanılır.

**Soru:** `RENAME` cümlesinde `std_no`'nun bir sütun mu yoksa satır mı olduğu nereden anlaşılıyor? **Cevap:** Komutta önce tablonun adı verilir. Sistem o tabloya gider ve sütunlarını okur; verilen ad, bu sütunlar arasındaki bir sütunun adıdır ve daha önce tanımlanmıştır. `ALTER TABLE` ile yapılan işlemler yalnız sütunlar (dikeydeki adlar) üzerindedir; satırlar, yani kayıtlar üzerindeki işlemler başka komutlarla yapılır.

## 7. Kayıt İşlemleri: INSERT, DELETE, UPDATE

Tablo ve sütunları hazır olduktan sonra sıra veri eklemeye gelir. Kayıt düzeyindeki üç komut ekleme (`INSERT`), silme (`DELETE`) ve güncellemedir (`UPDATE`).

### 7.1 INSERT

```sql
INSERT INTO student VALUES (<numara>, '<ad>', '<soyad>');
INSERT INTO student (std_no, first_name) VALUES (<numara>, '<ad>');
```

<!-- BELİRSİZ: Slayttaki INSERT değerleri görülemedi; yer tutucu olarak yazıldı. Slayttaki tablo bu örnekte üç sütunlu (numara, ad, soyad) olarak anlatılıyor. -->

`INSERT INTO`'dan sonra tablonun adı, ardından `VALUES` ve eklenecek değerler yazılır. Tablonun bütün sütunlarına değer girilecekse sütun adlarını tekrar yazmaya gerek yoktur; değerler tanımlanma sırasıyla yerleştirilir. Kayıt yalnız belli sütunlara girilecekse tablo adından sonra parantez içinde bu sütunların adları yazılır, `VALUES` içindeki değerler de bu sırayla eşleşir.

### 7.2 DELETE

```sql
DELETE FROM student WHERE std_no = <numara>;
DELETE FROM student;     -- tablodaki bütün kayıtlar silinir
```

`DELETE FROM`'dan sonra yine tablonun adı yazılır. Hangi kaydın silineceğini belirtmek için bir şart gerekir; bu şart `WHERE` ile verilir. Örnekte numarası belli olan kayıt bulunur ve bütünüyle veritabanından silinir. Şart yazılmadan yalnız `DELETE FROM student` denirse tablodaki bütün satırlar silinir.

### 7.3 UPDATE

```sql
UPDATE student SET first_name = 'Veli' WHERE std_no = <numara>;
```

Girilmiş bir kaydın sonradan belli alanları değiştirilmek istenebilir. `UPDATE`'ten sonra tablonun adı, `SET` ile değişecek alan ve yeni değeri yazılır. `WHERE` ile de hangi kaydın değişeceği verilir; örnekte numarası belli olan kişinin adı Veli olarak değiştirilir. Şart olmasaydı herhangi bir kayıt değil, bütün kayıtlar değişirdi.

## 8. Slayttaki Alıştırmalar

Alıştırmalar beş sütunlu bir `student` tablosu üzerinde yapıldı: öğrenci numarası, ad, soyad, adres ve doğum tarihi. Doğum tarihi sütununun tipi `date`'tir; tarih gün-ay-yıl ya da ay-gün-yıl düzeninde yazılır.

Bir komutun hangi gruba girdiğine karar vermek için şu kural verildi: kayıtla ilgili işlemlerde ekleme ise `INSERT`, silme ise `DELETE`, değiştirme ise `UPDATE` kullanılır. Sütunlarla ilgili işlemler (sütun ekleme, silme, adını değiştirme) tablo düzeyinde sayılır ve `ALTER TABLE` ile yapılır. Dört alıştırmanın çözümleri Örnek Sorular bölümündedir.

**Soru:** "Adı Ali olan kayıtları sil" komutu, adı Ali olanların bütün bilgilerini mi siler, yoksa yalnız "Ali" değerini mi? **Cevap:** Bütün bilgilerini siler. Tablodaki bir satır bir kayıttır; kayıt silindiğinde o satırın tamamı gider. Tabloda adı Ali olan on kişi varsa, komut bunların hepsini bulur ve on satırın tamamını siler.

> **Ders sonrası not:** Cevapta "Ali ile başlayan bütün bilgileri siliyor" ifadesi geçti. `WHERE first_name = 'Ali'` yalnız adı tam olarak "Ali" olan satırları siler; "Ali" ile başlayan adları (örneğin "Alim") silmek için `WHERE first_name LIKE 'Ali%'` gerekir.

## 9. pgAdmin'de Uygulama

### 9.1 pgAdmin arayüzü

pgAdmin çalıştırıldığında tarayıcıda bir sayfa açılır. Sol tarafta PostgreSQL sunucusu ve veritabanları görünür. Girerken bir parola istenir: PostgreSQL kurulurken belirlenen parola, veritabanına bağlanırken buraya girilir. Arayüzün amacı veritabanına hızlıca bağlanmak ve işlemleri kolaylaştırmaktır. Yeni veritabanı ya da tablo sağ tıklayarak arayüzden de oluşturulabilir, ama labda bu işler komutlarla yapılacaktır.

Bir veritabanı açıldığında altında çeşitli öğeler görünür; şemaların (Schemas) altında tabloların (Tables) listesi vardır. Sorgu yazmak için veritabanına sağ tıklanıp Query Tool seçilir ya da araç çubuğundaki düğmeyle bir sorgu sayfası açılır.

### 9.2 Tabloyu adım adım oluşturma

Önce sütunu olmayan bir tablo oluşturuldu, sütunlar sonradan `ALTER TABLE` ile eklendi:

```sql
CREATE TABLE student ();
ALTER TABLE student ADD std_no int;
ALTER TABLE student ADD name varchar(20);
```

<!-- BELİRSİZ: name sütununun tipi ve uzunluğu ekrandan doğrulanamadı; altyazıda önce char verildiği, sonra varchar düzeltmesi yapıldığı anlaşılıyor. -->

Bu denemede iki hata görüldü:

- Bir `ALTER TABLE` satırında `ADD` unutulduğu için komut hata verdi. `name` kelimesinin editörde renkli görünmesi kafa karıştırdı; bu kelime büyük olasılıkla sistemde tanımlı bir sözcük olduğu için renklendiriliyordu, normalde sütun adları renklendirilmez.
- Editör, seçim yapılmadan çalıştırıldığında betiği baştan okur. İlk satırdaki `CREATE TABLE student` daha önce çalıştırıldığı için "böyle bir tablo zaten var" hatası verir. Bu yüzden her seferinde yalnız yeni yazılan satırlar seçilip çalıştırılır.

Doğru çalıştırıldıktan sonra sol taraftaki Tables altında `student` tablosu ve altında `std_no` ile `name` sütunları göründü. Tabloya sağ tıklayıp bütün satırları görüntüleme seçildiğinde, henüz kayıt olmadığından yalnız sütun adlarını içeren boş bir tablo geldi.

### 9.3 Kayıt ekleme ve NULL

```sql
INSERT INTO student VALUES (10, 'Ali');
INSERT INTO student (name) VALUES ('Veli');
```

İlk komut iki sütunun ikisine de değer verdiği için sütun listesi yazılmadan çalıştırıldı. İkinci komut yalnız `name` sütununa değer verdi. Tabloya bakıldığında:

| std_no | name |
|---|---|
| 10 | Ali |
| NULL | Veli |

İkinci kayda numara verilmediği için `std_no` alanı NULL göründü. Sütun `NOT NULL` tanımlanmış olsaydı bu kayıt girilemez, "bu alana boş değer girilmeye çalışılıyor" diye hata verilirdi. Burada böyle bir kısıt olmadığı için kayıt kabul edildi.

### 9.4 Eksik alanı UPDATE ile doldurma

Numara o anda bilinmeyip sonradan öğrenildiyse ne yapılır? Burada yeni bir kayıt eklenmediği, var olan bir kaydın bir alanı değiştirildiği için `INSERT` değil `UPDATE` kullanılır:

```sql
UPDATE student SET std_no = 20 WHERE name = 'Veli';
```

> **Hocanın vurgusu:** `INSERT` komutu kafa karıştırmamalı. `INSERT` yalnız tabloya yepyeni bir satır eklerken kullanılır. Var olan bir kaydın boş kalan alanını doldurmak bir güncellemedir ve `UPDATE` ile yapılır.

Bu cümle örnek için çalışır ama iyi bir ifade değildir. Anlamı "tablodaki adı Veli olan bütün kayıtların numarasını 20 yap"tır. Ad ne primary key ne de tekil bir alandır; gerçek bir tabloda binlerce kayıt içinde birçok Veli olabilir ve hepsinin numarası 20 olur. Bu tabloda tek Veli olduğu için yalnız bir satır değişti ve sonuç şöyle oldu:

| std_no | name |
|---|---|
| 10 | Ali |
| 20 | Veli |

## 10. SELECT ile Sorgulama

### 10.1 SELECT'in yapısı

Dönem boyunca en sık kullanılacak komut `SELECT`'tir. Tablolar oluşturulur, veri girilir, güncellenir; ama ayrıca "şu şartı sağlayan kayıtları göster" diyerek ekrana sonuç döndürmek gerekir. Bunun için `SELECT ... FROM ... WHERE ...` yapısı kullanılır:

- `SELECT`'ten sonra her zaman görmek istenen sütunların adları yazılır.
- `FROM`'dan sonra tablonun adı yazılır.
- Bir koşul varsa `WHERE` ile verilir; bu, `DELETE` ve `UPDATE`'teki `WHERE` ile aynı anahtar kelimedir.

pgAdmin'deki tablo üzerinde şu sorgular çalıştırıldı:

```sql
SELECT name FROM student;            -- Ali, Veli
SELECT std_no, name FROM student;    -- tablonun tamamı
SELECT * FROM student;               -- yine tablonun tamamı
```

Birden fazla sütun istenirse adları virgülle yazılır. Bütün sütunlar isteniyorsa adlar tek tek yazılmaz, `*` (yıldız) konur; `SELECT * FROM student` tablonun bütün sütunlarını ve kayıtlarını getirir.

Belli bir kaydın belli bir alanı da sorgulanabilir. "Adı Ali olan kişinin öğrenci numarasını getir":

```sql
SELECT std_no
FROM student
WHERE name = 'Ali';
```

Bu sorgunun 10 döndürmesi beklenir ve sonuç gerçekten 10 oldu. Slaytta da aynı örnek vardı. `SELECT`, `FROM` ve `WHERE` yan yana da yazılabilir; ama ileride birden çok tablo ve birçok koşulla çalışılacağı için okunurluk adına alt alta yazılır.

### 10.2 LIKE ile içinde harf geçen değerler

Slayttaki örnek: soyadında "r" harfi geçen öğrencilerin ad ve soyadlarını listeleyin.

```sql
SELECT first_name, last_name
FROM student
WHERE last_name LIKE '%r%';
```

`WHERE`'den sonra soyadı sütunu, ardından `LIKE` anahtar kelimesi ve tek tırnak içinde iki yüzde işareti arasında aranan karakter yazılır. Bu sözdizimi ezberlenecek bir bilgidir; anlamı "bu sütunda bu harfi barındıran kayıtlar"dır. Sorguda bütün bilgiler değil, yalnız ad ve soyad istenmiştir.

> **Ek bilgi (derste anlatılmadı):** `LIKE` kalıbında `%` sıfır ya da daha fazla herhangi bir karakter, `_` tam olarak tek bir karakter anlamına gelir. Bu yüzden `'%r%'` içinde r geçen, `'r%'` r ile başlayan, `'%r'` r ile biten değerleri seçer. PostgreSQL'de `LIKE` büyük/küçük harfe duyarlıdır; duyarsız arama için `ILIKE` kullanılır.

**Soru:** Komutlarda büyük/küçük harf duyarlılığı yok gibi görünüyor; bu tablo ve sütun adları için de geçerli mi? Slaytta sütun adı küçük harfle yazılmış, tanımdaki gibi değil. **Cevap:** Önemli değil. pgAdmin'deki örnekte de tablo ve sütun adları oluşturulurken farklı yazılmasına rağmen sistem bunları küçük harfe çevirmişti; büyük/küçük harfe takılmaz.

> **Ders sonrası not:** Bu duyarsızlık SQL anahtar kelimeleri ve tırnaksız yazılan tablo/sütun adları için geçerlidir. Tırnak içindeki değerler (`'Ali'` ile `'ali'` gibi) büyük olasılıkla farklı kabul edilir; PostgreSQL'de çift tırnakla yazılan adlar (`"LastName"`) da büyük/küçük harfe duyarlıdır.

### 10.3 Aralık sorguları

Son örnek, numarası belli bir aralıkta olan öğrencilerin bütün bilgilerini listelemekti. Koşul `WHERE` içinde küçüktür ve büyüktür işaretleriyle, iki şart `AND` ile bağlanarak yazılır:

```sql
SELECT *
FROM student
WHERE std_no > 1044 AND std_no < <üst_sınır>;
```

<!-- BELİRSİZ: Alt sınır altyazıda "1044" olarak geçiyor, üst sınır söylenmedi; slayttan doğrulanamadı. -->

`>` ve `<` sınır değerlerinin kendisini dahil etmez. Sınırlar dahil edilmek istenirse `>=` ve `<=` kullanılır. Aynı şeyin diğer bir yazımı `BETWEEN`'dir: `std_no BETWEEN a AND b` iki ucu da hesaba katarak o aralıktaki bütün kayıtları getirir. Bunlar çok sık kullanılmayacak ama bilinmesi faydalı ayrıntılardır.

> **Hocanın vurgusu:** Bu ilk konu büyük ölçüde ezber niteliğindedir. PostgreSQL kurulup bu komutlar tekrar tekrar çalıştırılmalıdır; çünkü sonraki haftalardan itibaren lab tamamen `SELECT` sorguları üzerinden ilerleyecektir.

## 11. Ders Sonu Soru-Cevaplar

**Soru:** İki tablo olduğunda bir sorgunun hangi tabloyu etkileyeceği nasıl anlaşılır? **Cevap:** Bu ilerleyen haftalarda görülecek; tablo sayısı iki, üç ve daha fazlasına çıkacak.

**Soru:** Veritabanı ve tablo pgAdmin arayüzünden de oluşturulabilir mi? **Cevap:** Evet. Veritabanı zaten arayüzden (Create > Database) oluşturulmuştu. Tablo için Schemas altındaki Tables'a sağ tıklanıp Create > Table seçilir, tabloya ad verilir. Sütunlar (Columns) sekmesinden sütun adı ve tipi (örneğin `char`) girilip kaydedilir. Tablonun özelliklerine bakıldığında sütun adı ve tipi görünür. Arayüz sütunlar için daha ayrıntılı ayarlara da izin verir.

**Soru:** Yalnız pgAdmin'i indirmek yeterli mi? **Cevap:** Hayır. Asıl veritabanı PostgreSQL'dir; pgAdmin ona bağlanan bir arayüzdür. PostgreSQL'in sitesinden kurulum indirildiğinde pgAdmin de birlikte gelir. Kurulum adımlarında bir parola istenir; pgAdmin'den veritabanına bağlanırken bu parola kullanılır.

**Soru:** Yazılan sorgular bir yere kaydedilebilir mi? **Cevap:** Evet. Query Tool'daki kaydetme düğmesiyle komutlar SQL formatında bir dosyaya kaydedilebilir. Sonraki lablarda bir şirketin veritabanı (company) hazır SQL kodlarıyla içe aktarılacak; her derste tabloları ve kayıtları sıfırdan yazmak mümkün olmadığı için sorgular bu hazır veritabanı üzerinde yazılacaktır.

**Soru:** Sütunları `ALTER TABLE` ile sonradan eklemek yerine doğrudan `CREATE TABLE` parantezinin içinde nasıl tanımlanır? **Cevap:** Parantez içine sütun adları ve tipleri sırayla yazılır. pgAdmin'de bir ders tablosu örneği yazıldı:

```sql
CREATE TABLE dersler (
    ders_adi   varchar(n),
    ders_kodu  char(n)
);
```

<!-- BELİRSİZ: Bu örnekte yazılan tablo adı, sütun adları ve uzunluklar ekrandan doğrulanamadı. -->

Ders kodu önce integer düşünüldü; ama ders kodlarının başında harfli bir önek olduğu için, harf yazılacaksa karakter tipi (`char`) seçilmesi gerektiği söylendi.

**Soru:** Hem harf hem rakam içeren bir değer (örneğin harf ve rakam karışık bir parola) için hangi tip kullanılır? **Cevap:** `char` yeterlidir. `integer` tanımlanan sütuna harf yazılamaz, ama karakter tipine rakam da harf de yazılabilir.

**Soru:** Veri tipini yalnız tablo oluştururken belirtmek yeterli mi; kayıt eklerken tekrar belirtilmezse hata alınır mı? **Cevap:** Tip yalnız tablo oluşturulurken, mutlaka belirtilir. Kayıt girilirken sistem sütunun tipini zaten bilir; tekrar belirtmeye gerek yoktur. Farklı tipte bir değer girilmeye çalışılırsa hata verir ve değeri yazmaz.

## Örnek Sorular

Slaytta beş sütunlu (`std_no`, `first_name`, `last_name`, `address`, `birthdate`) bir `student` tablosu üzerinde aşağıdaki sorular soruldu ve çözüldü. Slayt görülemediği için sütun adları anlatımdan kuruldu.

**Soru 1** (derste sözlü, 00:29:41): `student` tablosundan adı Ali olan kayıtları silin.

> **Çözüm:** Kayıt silme olduğu için `DELETE` kullanılır.
>
> `DELETE FROM student WHERE first_name = 'Ali';`

**Soru 2** (derste sözlü, 00:31:12): `student` tablosundaki doğum tarihi sütununun adını "doğum tarihi" olarak değiştirin.

> **Çözüm:** Sütun düzeyinde bir değişiklik olduğu için `ALTER TABLE` ve `RENAME` kullanılır.
>
> `ALTER TABLE student RENAME birthdate TO dogum_tarihi;`

<!-- BELİRSİZ: Yeni sütun adının slayttaki yazımı görülemedi. -->

**Soru 3** (derste sözlü, 00:32:12): `student` tablosuna telefon sütunu ekleyin.

> **Çözüm:** Sütun eklemek için `ALTER TABLE ... ADD` kullanılır; sütun adının yanına tipi ve uzunluğu yazılır.
>
> `ALTER TABLE student ADD phone varchar(n);`

<!-- BELİRSİZ: Telefon sütununun adı ve uzunluğu slayttan doğrulanamadı. -->

**Soru 4** (derste sözlü, 00:33:20): Numarası verilen öğrencinin adresini "Davutpaşa" olarak güncelleyin.

> **Çözüm:** Var olan bir kaydın alanı değiştirildiği için `UPDATE` kullanılır; hangi kaydın değişeceği `WHERE` ile öğrenci numarasına göre verilir.
>
> `UPDATE student SET address = 'Davutpaşa' WHERE std_no = <numara>;`

<!-- BELİRSİZ: Slayttaki öğrenci numarası görülemedi. -->

**Soru 5** (derste sözlü, 00:50:55): Soyadında "r" harfi geçen öğrencilerin ad ve soyadlarını listeleyin.

> **Çözüm:**
>
> `SELECT first_name, last_name FROM student WHERE last_name LIKE '%r%';`

**Soru 6** (derste sözlü, 00:54:30): Öğrenci numarası belli bir aralıkta olan öğrencilerin bütün bilgilerini listeleyin.

> **Çözüm:** Sınırlar hariç: `SELECT * FROM student WHERE std_no > 1044 AND std_no < <üst_sınır>;` Sınırlar dahil: `SELECT * FROM student WHERE std_no BETWEEN 1044 AND <üst_sınır>;`

<!-- BELİRSİZ: Aralığın sınırları slayttan doğrulanamadı; alt sınır altyazıda "1044" olarak geçiyor. -->

## Dersin Toparlaması

Bu ilk SQL labında veritabanının verileri ve ilişkilerini konularına göre ayrılmış tablolarda tuttuğu, tablonun sütunlar ve kayıtlardan oluştuğu görüldü. SQL komutları iki gruba ayrıldı: tablo ve sütun tanımlayan DDL komutları (`CREATE`, `DROP`, `ALTER`, `RENAME`) ve kayıtlar üzerinde çalışan DML komutları (`INSERT`, `DELETE`, `UPDATE`). Tablo tanımında her sütuna veri tipi verildi; `char` ile `varchar` farkı, `NOT NULL` ve `PRIMARY KEY` özellikleri açıklandı. pgAdmin'de tablo oluşturma, sütun ekleme, kayıt ekleme, NULL değer, `UPDATE` ile eksik alanı doldurma ve tekil olmayan şartla güncellemenin riski uygulamalı gösterildi. Son olarak `SELECT ... FROM ... WHERE` yapısı, `*`, `LIKE` ve aralık sorguları (`<`, `>`, `BETWEEN`) işlendi.

Sonraki lablarda hazır bir şirket (company) veritabanı içe aktarılacak ve sorgular bunun üzerinde yazılacak. Birden fazla tablo üzerinde sorgulama ve tablolar arası ilişkiler de ilerleyen haftalarda görülecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
