# Ders 3 Genişletilmiş Notu: Birden Fazla Tablo Üzerinde Sorgulama (Kartezyen Çarpım, JOIN Türleri ve company_db Örnekleri)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Başlangıç: Sütunun Veri Tipini Değiştirmek
- 2. Tek Tablodan Birden Fazla Tabloya
- 3. Kartezyen Çarpım ve Eşitlik Koşulu
- 4. company_db Örnek Veritabanı
- 5. company_db Üzerinde Örnek Sorgular
- 6. Tablo Tanımlarındaki Yıldız İşareti Üzerine Bir Soru
- 7. JOIN Türleri
- Örnek Sorular

## 1. Başlangıç: Sütunun Veri Tipini Değiştirmek

Ders, bir önceki derste sorulan bir soruyla açıldı: bir tabloyu oluşturduktan sonra bir sütunun veri tipini değiştirebilir miyiz? Cevap evet. Komut `ALTER TABLE` ile başlar, değiştirilecek sütun `ALTER COLUMN` ile seçilir ve yeni tip `TYPE` ile verilir. Önceki derste oluşturulan `student` tablosu üzerinde, `varchar(4)` olan bir sütun `varchar(12)` yapıldı ve komut başarıyla çalıştı.

Sonra tersi denendi. Ekranda şu komut vardı (ekrandan, 00:10:00):

```sql
ALTER TABLE student
ALTER COLUMN ad
TYPE int ;

SELECT *
FROM STUDENT
```

İçinde öğrenci adları duran bir metin sütununu tamsayıya çevirmek mümkün olmadığı için PostgreSQL şu hatayı verdi (ekrandan, 00:10:00):

```text
ERROR:  invalid input syntax for type integer: "Ali"
SQL state: 22P02
```

Buradan çıkan kural şudur: sütunun tipi, içindeki mevcut değerler yeni tipe dönüştürülebiliyorsa (cast edilebiliyorsa) değiştirilebilir. Tamsayı bir sütunu metne çevirmek mümkündür; "Ali" gibi bir metni tamsayıya çevirmek mümkün değildir. Hata mesajı da dönüştürme önerisi sunsa bile böyle bir değer için dönüşüm yapılamaz.

> **Ek bilgi (derste anlatılmadı):** PostgreSQL'de otomatik dönüştürülemeyen durumlar için `ALTER COLUMN ... TYPE int USING <ifade>` biçimi vardır; `USING` ile her satırın nasıl çevrileceği açıkça verilir. Ama değer gerçekten sayıya çevrilemiyorsa (örneğin "Ali") bu da hata verir.

## 2. Tek Tablodan Birden Fazla Tabloya

Önceki derste veritabanı ve tablo oluşturuldu, kayıt eklendi, silindi, güncellendi; ama hep tek bir tabloyla çalışıldı. Hatırlatma olarak `student (no, first_name, last_name)` tablosunda adı Ali olan öğrencilerin numaralarını getiren sorgu düşünüldü: `SELECT no FROM student WHERE first_name = 'Ali'`. `SELECT` ve `FROM` tek başına bütün satırları getirir; belirli bir koşula göre süzmek için koşul `WHERE`'den sonra yazılır.

Bu derste bir sorunun cevabı tek bir tabloda bulunmuyor. Slayttaki örnek (ekrandan, 00:15:00):

`employee` tablosu:

| ssn | fname | lname | dno |
|---|---|---|---|
| 3334 | Franklin | Wong | 5 |
| 9876 | Jennifer | Wallace | 4 |
| 1110 | Jared | James | 6 |

`department` tablosu:

| dname | dnumber |
|---|---|
| Headquarters | 1 |
| Administration | 4 |
| Research | 5 |
| Software | 6 |
| Hardware | 7 |
| Sales | 8 |

Soru: Jared James'in çalıştığı departmanın adı nedir? Yalnız `employee` tablosuna bakarsak Jared James'in 6 numaralı departmanda çalıştığını buluruz, ama 6'nın adını bilmeyiz. Elle çözerken ne yaparız? 6'yı alır, `department` tablosuna gider, yanında Software yazdığını görürüz. Yani soruyu cevaplamak için iki tablodan bilgi almamız ve bu iki tabloyu `dno` ile `dnumber` sütunları üzerinden ilişkilendirmemiz gerekir. `dno` kendi başına bir anlam taşımaz; `department` tablosuna gönderme yapan bir numaradır.

Bu sorunun cevabı olan sorgu slaytta şöyleydi (ekrandan, 00:15:00):

```sql
select dname
from employee, department
where dno=dnumber and fname='Jared' and lname='James'
```

Bu sorgunun nasıl çalıştığını anlamak için önce `FROM` kısmına iki tablo yazınca ne olduğuna bakıldı.

## 3. Kartezyen Çarpım ve Eşitlik Koşulu

### 3.1 İki küçük tabloyla deney

Mantığı göstermek için iki küçük tablo oluşturuldu: `left_table (left_id, val)` ve `right_table (right_id, val)`. Sol tabloda kimliği 1, 2, 3, 4 olan ve değerleri `left_1` ... `left_4` olan dört satır, sağ tabloda da aynı biçimde `right_1` ... `right_4` değerli dört satır vardı.

`FROM` kısmına iki tablo yazılınca (ekrandan, 00:50:00):

```sql
SELECT *
FROM left_table, right_table
```

iki tablonun **kartezyen çarpımı** oluşur: sol tablonun her satırı, sağ tablonun her satırıyla yan yana getirilir. Ekrandaki sonucun ilk satırları şöyleydi (ekrandan, 00:50:00):

| left_id | val | right_id | val |
|---|---|---|---|
| 1 | left_1 | 1 | right_1 |
| 1 | left_1 | 2 | right_2 |
| 1 | left_1 | 3 | right_3 |
| 1 | left_1 | 4 | right_4 |
| 2 | left_2 | 1 | right_1 |
| 2 | left_2 | 2 | right_2 |
| ... | ... | ... | ... |

Satır sayısı iki tablonun satır sayılarının çarpımıdır: $4 \cdot 4 = 16$. Üçüncü bir tablo daha eklense, örneğin 5 satırlık `student` tablosu, sonuç $16 \cdot 5 = 80$ satır olurdu.

### 3.2 Eşitlik koşuluyla süzme

Birleştirirken çoğu zaman bu satırların hepsine ihtiyaç yoktur. İki kimlik sütununun aynı şeyi ifade ettiğini varsayalım; o zaman yalnız iki kimliğin eşit olduğu satırlar anlamlıdır (ekrandan, 00:50:00):

```sql
SELECT *
FROM left_table, right_table
WHERE left_id = right_id
```

Bu sorgu, kartezyen çarpımla oluşan tablo üzerinde çalışır ve yalnız `left_id = right_id` olan satırları bırakır.

### 3.3 Jared James sorgusunun adım adım çalışması

Aynı mantık Jared James sorgusuna uygulandı:

- `FROM employee, department`: her çalışan her departmanla eşleşir (3 çalışan, 6 departman, 18 satır). Bu tabloda 5 numaralı departmanda çalışan biri Headquarters'la da, Research'le de, Sales'le de yan yana durur; bunların çoğu anlamsızdır.
- `WHERE dno = dnumber`: her çalışanın yanında yalnız kendi departmanı kalır. Artık 5'in yanında Research, 6'nın yanında Software yazar.
- `and fname = 'Jared' and lname = 'James'`: yalnız Jared James'in satırı kalır.
- `select dname`: sonuç Software'dir.

Benzer ikinci bir soruda Research departmanında çalışanların adı ve soyadı istendi. Elle çözerken Research'ün numarasının 5 olduğunu bulup `employee` tablosunda 5'leri ararız; sorguda da tablolar yine `dno = dnumber` ile bağlanır ve `dname = 'Research'` koşulu eklenir, `SELECT` listesine `fname, lname` yazılır.

### 3.4 Aynı sorgunun JOIN ile yazılması

`FROM` kısmına iki tabloyu virgülle yazmak yerine `JOIN` kullanılabilir:

```sql
select dname
from employee join department on dno = dnumber
where fname = 'Jared' and lname = 'James'
```

Bu iki yazım birebir aynı şeyi ifade eder; sonuçları da hızları da aynıdır. Laboratuvarlarda çoğunlukla `WHERE` ile yazılan biçim kullanılacak.

## 4. company_db Örnek Veritabanı

### 4.1 Tablolar

Örnekler için company_db adında basit bir şirket veritabanı kullanıldı. Ders kaynaklarında bir PDF (hangi tabloda hangi sütunların olduğunu anlatan) ve iki SQL dosyası vardır: biri tabloları oluşturan şema dosyası, diğeri verileri ekleyen veri dosyası. Slayttaki tablo açıklamaları (ekrandan, 00:20:00):

- `DEPARTMENT`: şirketin bünyesindeki departmanların bilgileri. Sütunlar: DNAME (VARCHAR(25)), DNUMBER (NUMERIC), MGRSSN (CHAR(9), departman yöneticisinin ssn'i), MGRSTARTDATE (DATE).
- `DEPT_LOCATIONS`: departmanların yerleri. Sütunlar: DNUMBER (NUMERIC), DLOCATION (VARCHAR(15)). Bir departmanın birden çok şehirde ofisi olabilir; örneğin 5 numaralı departman Bellaire, Houston ve Sugarland'de, 8 numaralı departman Chicago, Dallas, Miami, Philadephia ve Seattle'da görünür.
- `EMPLOYEE`: çalışanların bilgileri. Sütunlar: FNAME, MINIT, LNAME, SSN, BDATE, ADDRESS, SEX, SALARY, SUPERSSN (yöneticisinin ssn'i), DNO. SSN, çalışanı ayırt eden bir kimlik numarası gibi düşünülebilir.
- `PROJECT`: şirkette yürütülen projeler. Sütunlar: PNAME (VARCHAR(25)), PNUMBER (NUMERIC), PLOCATION (VARCHAR(15)), DNUM (NUMERIC, projeyi yürüten departman). Örneğin OperatingSystems projesinin numarası 61, departmanı 6'dır.
- `WORKS_ON`: hangi çalışanın hangi projede kaç saat çalıştığı. Sütunlar: ESSN (CHAR(9)), PNO (NUMERIC), HOURS (NUMERIC).
- `DEPENDENT`: çalışanların yakınları (eşi, kızı, oğlu). Sütunlar: ESSN, DEPENDENT_NAME, SEX, BDATE, RELATIONSHIP. Örnek satırlarda bir çalışanın Alice adlı kızı (Daughter), Elizabeth adlı eşi (Spouse) ve Michael adlı oğlu (Son) vardır.

Slaytta bir tablonun son satırında "..." varsa tablo aslında devam ediyordur; yalnız sayfaya sığmamıştır. "..." yoksa tablo gösterilen kadardır. Örneğin slaytta "..." ile biten bir tablonun tamamı yazdırıldığında 12 kayıt olduğu görüldü. <!-- BELİRSİZ: Altyazıda tablo adı bozuk ("Efendinin tablosu"); büyük olasılıkla dependent tablosu. -->

### 4.2 Veritabanını kurmak

pgAdmin'de yeni bir veritabanı oluşturuldu (arayüzden ya da `CREATE DATABASE` ile), sonra Query Tool açılıp şema dosyasının içeriği çalıştırıldı. Şema dosyasındaki komutlar önceki derste görülen `CREATE TABLE` komutlarıdır; sütun adları, tipleri ve bazı sütunlardaki `not null` kısıtları yazılıdır. Ekrandaki şema dosyasının başı şöyleydi (ekrandan, 00:45:00):

```sql
--DROP TABLE employee;
CREATE TABLE employee (
  fname    varchar(15) not null,
  minit    varchar(1),
  lname    varchar(15) not null,
  ssn      char(9),
  bdate    date,
  address  varchar(50),
  sex      char,
--  salary   number(10,2),
  salary   int,
  superssn char(9),
  --dno      number(4),
  dno      smallint,
  primary key (ssn),
  foreign key (superssn) references employee(ssn),
  foreign key (dno) references department(dnumber)
  ...
```

<!-- BELİRSİZ: Karede son iki satırın başı başka bir pencerenin arkasında kalıyor; "foreign key" ifadeleri satırların görünen devamından ve bağlamdan okundu. -->

Dosyanın başındaki `DROP TABLE` satırları, tablo varsa önce silmek için yazılmıştır; ilk kurulumda tablo olmadığı için yorum satırına alınmıştır. pgAdmin'de editörde bir kısım seçili bırakılırsa yalnız seçili kısım çalışır; bütün dosyayı çalıştırmak için hepsini seçmek ya da seçimi kaldırmak gerekir. Ardından veri dosyası (`INSERT INTO` komutları) çalıştırıldı ve `SELECT * FROM employee` ile veriler görüldü.

### 4.3 SQL'de yorum

C ve diğer dillerde olduğu gibi SQL'de de yorum yazılabilir:

- Çok satırlı yorum: `/*` ile `*/` arasına yazılan her şey yorumdur.
- Tek satırlık yorum: satır başına iki tire `--` konur; o satır çalıştırılmaz.

## 5. company_db Üzerinde Örnek Sorgular

Soruların metni sorgu editörüne yorum satırı olarak yazılmıştı (ekrandan, 00:25:00). Her soruda izlenen yol aynıydı: istenen bilgi hangi tabloda, koşuldaki bilgi hangi tabloda, bu tablolar hangi sütunlarla birbirine bağlanıyor?

### 5.1 Tek tabloyla çözülen soru

Soru: 5 numaralı departmanda çalışan kişilerin ad, soyad bilgilerini listeleyen sorguyu yazınız.

Ad ve soyad `employee` tablosunda; departman numarası da yine bu tabloda `dno` olarak var. Bu yüzden soru, önceki dersteki sorular gibi tek tabloyla çözülür (ekrandan, 00:25:00):

```sql
SELECT fname, lname
FROM employee
WHERE dno = 5
```

Sonuç dört satırdı: Franklin Wong, John Smith, Ramesh Narayan, Joyce English (ekrandan, 00:25:00).

### 5.2 Aynı adlı sütunlar ve takma adlar

Soru: "Sales" departmanının hangi şehirlerde ofisi olduğunu bulan sorguyu yazınız.

Elle çözerken `department` tablosunda Sales'in numarasının 8 olduğunu bulur, sonra `dept_locations` tablosunda numarası 8 olan satırlara bakarız. Yani iki tablo arasında departman numarası üzerinden bağlantı kurulur. Ama burada iki tablodaki sütunun adı da aynıdır: ikisinde de `dnumber`. `WHERE dnumber = dnumber` yazılırsa veritabanı hangi `dnumber`'ın hangi tabloya ait olduğunu bilemez. (Jared James örneğinde sütun adları farklıydı: `dno` ve `dnumber`.)

Çözüm, sütunu tablo adıyla nitelemektir: `department.dnumber = dept_locations.dnumber`. Bu uzun olduğu için tablolara kısa takma adlar verilebilir; `FROM department d` dedikten sonra `d`, `department` tablosunun yerine geçer. Ekrandaki son hali (ekrandan, 00:30:00):

```sql
SELECT dlocation
FROM department d, dept_locations dl
WHERE d.dnumber = dl.dnumber and dname = 'Sales'
```

Takma adlar kullanılmadan uzun yazılan sorgu ile bu sorgu aynıdır. `dname = 'Sales'` koşulu yazılmadan çalıştırılınca bütün departmanların şehirleri geldi; koşul eklenince Sales departmanının ofislerinin bulunduğu beş şehir kaldı (slayttaki tabloya göre Chicago, Dallas, Miami, Philadephia ve Seattle).

> **Hocanın vurgusu:** Metin karşılaştırmasında değer veride nasıl yazılıyorsa öyle yazılmalıdır. `'sales'` diye küçük harfle yazılırsa kayıt bulunmaz.

### 5.3 LIKE ile adres içinde arama

Soru: Atlanta şehrinde yaşayan çalışanların ad, soyad ve çalıştığı departmanın ismini bulan sorguyu yazınız.

Ad ve soyad `employee` tablosunda, departmanın adı `department` tablosunda; iki tablo `dnumber = dno` ile bağlanır. Peki şehir nerede? `employee` tablosunda ayrı bir şehir sütunu yok; `address` sütunu sokak, numara, şehir ve eyaletten oluşan tam adresi tutuyor. Bu yüzden `address = 'Atlanta'` yazılırsa hiçbir satır gelmez, çünkü birebir "Atlanta"ya eşit bir adres yoktur. Bu, ekranda da denendi: sorgu boş sonuç döndürdü (ekrandan, 00:30:00).

Önceki derste görülen `LIKE` burada kullanılır. `%` işareti "burada herhangi sayıda karakter olabilir, hiç karakter de olmayabilir" anlamına gelir. `'%Atlanta%'` kalıbı, başında ve sonunda ne olursa olsun içinde Atlanta geçen adresleri bulur (ekrandan, 00:30:00):

```sql
SELECT fname, lname
FROM department, employee
WHERE dnumber = dno and address like '%Atlanta%'
```

Ders sonunda bir öğrencinin uyarısıyla sorunun departman adını da istediği, `SELECT` listesine `dname` eklenmesi gerektiği fark edildi. Eklenince Atlanta'da yaşayan çalışanların Software departmanında çalıştığı görüldü.

```sql
SELECT fname, lname, dname
FROM department, employee
WHERE dnumber = dno and address like '%Atlanta%'
```

<!-- BELİRSİZ: dname eklenmiş son hal karelerde görünmüyor; altyazıdaki anlatıma göre yazıldı. -->

### 5.4 Yanlış bağlantı tuzağı: üç tablo

Soru: "OperatingSystems" projesinde çalışanların ad, soyad bilgilerini listeleyen sorguyu yazınız.

Bu soru ilk denemede çoğu kişinin (tahminen yüzde doksanının) yanlış yaptığı bir sorudur. Sık yapılan hata şudur: `project` tablosunda proje adı, `employee` tablosunda çalışan var; ikisinde de bir departman numarası var (`dnum` ve `dno`), bu iki sütun eşleştirilir ve sorgu yazılır (ekrandan, 00:40:00):

```sql
SELECT fname, lname
FROM project, employee
WHERE dnum = dno and pname = 'OperatingSystems'
```

Bu sorgu yanlıştır. Departman numarası üzerinden bağlayınca, projeyi yürüten departmana bağlı çalışanlar gelir. Ama bir çalışan o departmanda olmayıp yine de bu projede çalışıyor olabilir; tersine, o departmanda olup bu projede çalışmıyor da olabilir.

Elle doğru çözüm şöyledir: `project` tablosunda OperatingSystems'ın numarasının 61 olduğunu buluruz. 61'de kimin çalıştığını `works_on` tablosu söyler: `pno` değeri 61 olan satırların `essn` değerlerini alırız. Sonra bu ssn'lere sahip çalışanları `employee` tablosunda ararız. Yani üç tablo birleştirilir ve iki birleştirme koşulu gerekir (ekrandan, 00:40:00):

```sql
SELECT fname, lname
FROM project, works_on, employee
WHERE pnumber = pno and essn = ssn and pname = 'OperatingSystems'
```

<!-- BELİRSİZ: Karede sorgunun SELECT satırı kesik; altyazıdaki "ad, soyad" anlatımına göre "SELECT fname, lname" yazıldı. -->

İki sorgu karşılaştırıldığında farklı sayıda satır döndürdü (biri 9, diğeri 8 satır). <!-- BELİRSİZ: Hangi sorgunun 9, hangisinin 8 satır döndürdüğü altyazıdan net değil. --> Niçin yanlış olduğu anlaşılmadıysa tablolar açılıp incelenerek görülebilir.

### 5.5 Üç tablo ve DISTINCT

Soru (ÖRNEK-5): Kızının ismi 'Alice' olan çalışanların, çalıştıkları departmanların isimlerini bulan sorguyu yazınız.

Kızın adı `dependent` tablosunda; buradan `essn` ile `employee` tablosuna gidilir. Departmanın adı ise `department` tablosunda (yerini değil adını sorduğu için `dept_locations` değil). `dependent` tablosundan `department` tablosuna doğrudan gidilemez: `department` tablosundaki ssn yöneticinin ssn'idir (`mgrssn`), çalışanınki değil. Bu yüzden yol `dependent` → (`essn = ssn`) → `employee` → (`dno = dnumber`) → `department` olur. Ayrıca adı Alice olan yakının kız olması gerektiği için `relationship = 'Daughter'` koşulu da eklenir.

Slayttaki sorgu ve sonucu (ekrandan, 00:55:00):

```sql
select dname
from dependent, employee, department
where dependent_name='Alice' and relationship='Daughter' and essn=ssn and dno=dnumber
```

Sonuç iki satırdı ve ikisi de Research idi. İki farklı çalışanın Alice adında birer kızı vardır (biri 1976, diğeri 1978 doğumlu) ve bu iki çalışan aynı departmanda çalışır. Yani iki satır aynı kişiye ait değildir; ama sonuç sütunu aynı olduğu için iki kez Research görünür. Bunu bir benzetmeyle açıklamak için iki farklı babanın aynı adı taşıyan birer kızı olması örneği verildi: kızların adı aynıdır ama aynı kişi değildirler.

Sonuçta yalnız farklı değerlerin görünmesi istenirse `DISTINCT` kullanılır (ekrandan, 00:40:00 ve 00:55:00):

```sql
SELECT distinct dname
FROM dependent, employee, department
WHERE essn = ssn and dnumber = dno and dependent_name = 'Alice' and relationship = 'Daughter'
```

`DISTINCT`, sonuçta tamamen aynı olan satırları tek satıra indirir. Örneğin sonuç beş satır olsa ve bunlardan ikisi Research, diğerleri birbirinden farklı olsa, `DISTINCT` ile dört satır kalır.

### 5.6 Maaş koşullu üç tablo

Soru (ÖRNEK-6): Maaşı 70.000'in üzerinde olan çalışanların, çalıştıkları projelerin isimlerini listeleyin.

İstenen proje adları `project` tablosunda. Proje numarasından (`pnumber = pno`) `works_on` tablosuna, oradan ssn ile (`essn = ssn`) `employee` tablosuna gidilir. Maaş bilgisi `employee` tablosunda olduğu için o tabloya gelince koşul yazılabilir. Altyazıdaki anlatıma göre sorgu şu biçimdedir:

```sql
SELECT pname
FROM project, works_on, employee
WHERE pnumber = pno and essn = ssn and salary > 70000
```

<!-- BELİRSİZ: Bu sorgunun metni karelerde görünmüyor; anlatımdan kuruldu. -->

Ekrandaki sonuç beş proje adıydı: OperatingSystems, DatabaseSystems, Middleware, InkjetPrinters, LaserPrinters (ekrandan, 00:40:00). Sonuç, "bu projelerde çalışanlar 70.000'den fazla alıyor" diye değil, "maaşı 70.000'in üzerinde olan çalışanlar bu projelerde çalışıyor" diye okunmalıdır; anlatım sırasında bu düzeltme yapıldı.

## 6. Tablo Tanımlarındaki Yıldız İşareti Üzerine Bir Soru

Bir öğrenci, slayttaki tablo açıklamalarında bazı sütun adlarının yanındaki yıldızın (`*`) ne anlama geldiğini sordu. Örneğin DNAME*, DNUMBER*, MGRSSN*, SSN*, FNAME*, LNAME*, ESSN*, PNO*, DEPENDENT_NAME* yıldızlıdır; MINIT, BDATE, ADDRESS gibi sütunlar yıldızsızdır (ekrandan, 00:20:00). Öğrenci yıldızın yabancı anahtar (foreign key) olabileceğini önerdi. Ders sırasında birincil anahtar ve yabancı anahtar açıklamaları denendi ve şema dosyasına bakıldı: şemada `ssn` birincil anahtar, `superssn` ve `dno` yabancı anahtar olarak tanımlıdır. Ancak yıldızlı sütunların hepsi bu açıklamalarla uyuşmadığı için (örneğin FNAME ve LNAME başka bir tabloyla ilişkili değil) ders içinde kesin bir cevaba varılamadı ve konu bırakıldı.

> **Ek bilgi (derste anlatılmadı):** Şema dosyasında `fname` ve `lname` için `not null` yazılıdır (ekrandan, 00:45:00); yıldızsız `minit`, `bdate`, `address` için böyle bir kısıt görünmez. Bu yüzden slayttaki yıldız büyük olasılıkla "boş bırakılamaz (NOT NULL) ya da anahtarın parçası" anlamındadır. Kesin anlamı için ders kaynaklarındaki PDF'e bakmak gerekir.

## 7. JOIN Türleri

### 7.1 INNER JOIN ve USING

İki küçük tabloya geri dönüldü. Önceki bölümdeki `WHERE left_id = right_id` sorgusu aslında bir birleştirme (JOIN) işlemidir; yalnız `WHERE` ile yazılmıştır. Aynısı şöyle de yazılır:

```sql
SELECT *
FROM left_table JOIN right_table ON left_id = right_id
```

`JOIN` yerine `INNER JOIN` yazmak da aynıdır. INNER JOIN yalnız iki tabloda da karşılığı olan satırları alır.

Ardından tablolar yeniden oluşturuldu: sağ tablonun kimlikleri 1, 2, 3, 4 kaldı, sol tablonun kimlikleri yalnız bazıları sağdakiyle ortak olacak biçimde değiştirildi ve iki tablodaki kimlik sütununun adı da `id` yapıldı. <!-- BELİRSİZ: Sol tablonun yeni kimlik değerleri altyazıda "145" diye geçiyor (büyük olasılıkla 1, 4, 5); karede görünmüyor. --> Ortak sütunun adı iki tabloda da aynı olduğunda `ON l.id = r.id` yerine kısaca `USING` yazılabilir:

```sql
SELECT *
FROM left_table INNER JOIN right_table USING (id)
```

### 7.2 LEFT, RIGHT, FULL ve CROSS JOIN

Farklı JOIN türleri, hazırlanmış resimler üzerinden anlatıldı. <!-- BELİRSİZ: JOIN türlerini gösteren resimler karelerde görünmüyor. -->

- **INNER JOIN:** yalnız ortak (eşleşen) satırlar gelir.
- **LEFT JOIN:** soldaki (ilk yazılan) tablonun bütün satırları gelir, sağda karşılığı olsa da olmasa da. Sağ tablonun karşılığı olmayan satırları alınmaz. Soldaki satırın sağda karşılığı yoksa sağ tablonun sütunları NULL olarak gelir.
- **RIGHT JOIN:** LEFT JOIN'in simetriğidir; sağdaki tablonun hepsi gelir. Aslında gerekli de değildir: tabloların yeri değiştirilip LEFT JOIN yazılırsa aynı sonuç elde edilir.
- **FULL JOIN:** iki tablonun da bütün satırları gelir; solun eşleşmeyenleri de, sağın eşleşmeyenleri de alınır, eksik taraflar NULL olur.
- **CROSS JOIN:** hiç koşul yazılmamış gibi davranır, yani kartezyen çarpımdır. `FROM left_table CROSS JOIN right_table` ile `FROM left_table, right_table` aynı sonucu verir.

Farklı sorularda bu farklı türlere ihtiyaç duyulabilir.

> **Ek bilgi (derste anlatılmadı):** Ders sonrası python'daki sqlite3 ile denendi: sol kimlikler 1, 4, 5 ve sağ kimlikler 1, 2, 3, 4 iken `INNER JOIN ... USING (id)` iki satır (1 ve 4), `LEFT JOIN ... USING (id)` üç satır döndürür; 5 numaralı satırın sağ sütunu NULL olur. sqlite3 FULL JOIN'i yalnız yeni sürümlerde desteklediği için o denenmedi.

> **Hocanın vurgusu:** Bu derste asıl önemli olan JOIN türlerinin sözdizimi değil, örnek soruların mantığıdır: hangi bilgi hangi tabloda, tablolar hangi sütunlar üzerinden bağlanıyor. Örneklerin nasıl çözüldüğü anlaşıldıysa ders anlaşılmış demektir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): `employee (ssn, fname, lname, dno)` ve `department (dname, dnumber)` tabloları veriliyor. Jared James'in çalıştığı departmanın ismini bulan sorguyu yazınız.

> **Çözüm:** `select dname from employee, department where dno=dnumber and fname='Jared' and lname='James'`. Sonuç: Software. Aynısı `from employee join department on dno = dnumber` ile de yazılabilir.

**Soru 2** (derste sözlü, 00:16:26): Research departmanında çalışan kişilerin adını ve soyadını bulan sorguyu yazınız.

> **Çözüm:** `select fname, lname from employee, department where dno = dnumber and dname = 'Research'`. <!-- BELİRSİZ: Sorgunun ekrandaki tam metni karelerde görünmüyor. -->

**Soru 3** (ekrandan, 00:25:00): 5 numaralı departmanda çalışan kişilerin ad, soyad bilgilerini listeleyen sorguyu yazınız.

> **Çözüm:** `SELECT fname, lname FROM employee WHERE dno = 5`. Sonuç: Franklin Wong, John Smith, Ramesh Narayan, Joyce English.

**Soru 4** (ekrandan, 00:25:00): "Sales" departmanının hangi şehirlerde ofisi olduğunu bulan sorguyu yazınız.

> **Çözüm:** `SELECT dlocation FROM department d, dept_locations dl WHERE d.dnumber = dl.dnumber and dname = 'Sales'` (ekrandan, 00:30:00). Slayttaki verilere göre sonuç beş şehirdir: Chicago, Dallas, Miami, Philadephia, Seattle (ders sonrası python sqlite3 ile slayttaki iki tabloyla denendi).

**Soru 5** (ekrandan, 00:25:00): Atlanta şehrinde yaşayan çalışanların ad, soyad ve çalıştığı departmanın ismini bulan sorguyu yazınız.

> **Çözüm:** `SELECT fname, lname, dname FROM department, employee WHERE dnumber = dno and address like '%Atlanta%'`. `address = 'Atlanta'` boş sonuç verir, çünkü adres sütunu tam adresi tutar. Derste bulunan çalışanların departmanı Software'dir.

**Soru 6** (ekrandan, 00:25:00): "OperatingSystems" projesinde çalışanların ad, soyad bilgilerini listeleyen sorguyu yazınız.

> **Çözüm:** `SELECT fname, lname FROM project, works_on, employee WHERE pnumber = pno and essn = ssn and pname = 'OperatingSystems'` (ekrandan, 00:40:00). `project` ile `employee` tablosunu `dnum = dno` ile bağlamak yanlıştır; bu, projede çalışanları değil, projeyi yürüten departmanın çalışanlarını getirir.

**Soru 7** (ekrandan, 00:25:00): ÖRNEK-5: Kızının ismi 'Alice' olan çalışanların, çalıştıkları departmanların isimlerini bulan sorguyu yazınız.

> **Çözüm:** `select distinct dname from dependent, employee, department where dependent_name='Alice' and relationship='Daughter' and essn=ssn and dno=dnumber` (ekrandan, 00:55:00). `distinct` olmadan iki kez Research gelir; `distinct` ile tek Research kalır.

**Soru 8** (ekrandan, 00:25:00): ÖRNEK-6: Maaşı 70.000'in üzerinde olan çalışanların, çalıştıkları projelerin isimlerini listeleyin.

> **Çözüm:** `SELECT pname FROM project, works_on, employee WHERE pnumber = pno and essn = ssn and salary > 70000`. Derste görülen sonuç: OperatingSystems, DatabaseSystems, Middleware, InkjetPrinters, LaserPrinters (ekrandan, 00:40:00). <!-- BELİRSİZ: Sorgunun metni karelerde görünmüyor; anlatımdan kuruldu. -->

## Dersin Toparlaması

Bu derste tek tablo sorgularından birden fazla tablo üzerinde sorgulamaya geçildi. `FROM` kısmına birden fazla tablo yazmak kartezyen çarpım üretir; `WHERE` ile ortak sütunların eşitliği yazılınca yalnız anlamlı satırlar kalır. Bu işlem bir iç birleştirmedir ve `JOIN ... ON`, `INNER JOIN` ya da aynı adlı sütunlar için `USING` ile de yazılabilir. company_db üzerindeki örneklerde aynı adlı sütunlar için tablo takma adları, adres içinde arama için `LIKE '%...%'`, tekrarlanan sonuçları kaldırmak için `DISTINCT` kullanıldı. En önemli ders, tabloların doğru sütunlar üzerinden bağlanmasıdır: OperatingSystems sorusunda olduğu gibi kolay görünen bir bağlantı (departman numarası) yanlış sonuç verebilir; doğru yol, ilişkiyi gerçekten tutan tabloyu (`works_on`) araya almaktır.

Son olarak LEFT, RIGHT, FULL ve CROSS JOIN türleri tanıtıldı: LEFT JOIN soldaki tablonun hepsini, RIGHT JOIN sağdakinin hepsini, FULL JOIN iki tarafın da hepsini alır; CROSS JOIN ise koşulsuz kartezyen çarpımdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
