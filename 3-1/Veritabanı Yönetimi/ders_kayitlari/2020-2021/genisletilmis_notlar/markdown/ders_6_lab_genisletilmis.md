# Ders 6 Lab Genişletilmiş Notu: Kısıtlar (Primary Key, Foreign Key, CHECK), View, Sequence, Küme İşlemleri ve İç İçe Sorgular

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. COMPANY veritabanını pgAdmin'e yükleme
- 2. Isınma sorusu: Elizabeth isimli akrabası olan çalışanın yöneticisi
- 3. Kısıtlar ve primary key
- 4. Foreign key, ON DELETE CASCADE ve CHECK
- 5. View
- 6. Sequence
- 7. Küme işlemleri: INTERSECT, UNION, EXCEPT
- 8. İç içe sorgular: NOT EXISTS ve IN
- 9. Toplam (aggregate) fonksiyonları
- Örnek Sorular

## 1. COMPANY veritabanını pgAdmin'e yükleme

Laboratuvar derslerindeki bütün örnekler, önceki hafta tanıtılan COMPANY adlı bir şirket veritabanı üzerinde yapılır. Bu veritabanı iki SQL dosyası olarak verilir: tabloları kuran şema dosyası (`company-schema.sql`) ve tabloları dolduran veri dosyası (`company-data.sql`) (ekrandan, 00:10:00). Örnekleri derste takip edebilmek için bu tabloların önceden pgAdmin'e yüklenmesi önerilir.

Yükleme adımları şöyledir:

- pgAdmin'de Databases üzerinde Create > Database seçilir ve veritabanına bir ad verilir (derste `company_db`). Veritabanı ilk anda boştur.
- Yeni veritabanı için Query Tool açılır; boş bir editör sayfası gelir.
- Dosya simgesiyle önce şema dosyası seçilir. İçindeki `CREATE TABLE` komutları editöre gelir, çalıştırılınca 6 tablo oluşur.
- Editör temizlenir, bu kez veri dosyası açılır. İçindeki `INSERT INTO` komutları çalıştırılınca tablolar verilerle dolar.

COMPANY veritabanının 6 tablosu ve sütunları şunlardır (ekrandan, 00:15:00; yıldızlı sütunlar tablo özetinde işaretli olanlardır):

| Tablo | Sütunlar |
|---|---|
| `department` | `dname`, `dnumber`, `mgrssn`, `mgrstartdate` |
| `dept_locations` | `dnumber`, `dlocation` |
| `employee` | `fname`, `minit`, `lname`, `ssn`, `bdate`, `address`, `sex`, `salary`, `superssn`, `dno` |
| `project` | `pname`, `pnumber`, `plocation`, `dnum` |
| `works_on` | `essn`, `pno`, `hours` |
| `dependent` | `essn`, `dependent_name`, `sex`, `bdate`, `relationship` |

`department` tablosunda departmanlar şunlardır (ekrandan, 00:15:00): Headquarters (1), Administration (4), Research (5), Software (6), Hardware (7), Sales (8). `project` tablosunda örneğin OperatingSystems projesinin numarası 61'dir ve 6 numaralı departmana bağlıdır.

## 2. Isınma sorusu: Elizabeth isimli akrabası olan çalışanın yöneticisi

Ders, öğrencilere birkaç dakika süre verilen bir soruyla başlar (ekrandan, 00:05:00): "'Elizabeth' isminde akrabası olan çalışanın yöneticisinin adını ve soyadını bulunuz." Bir öğrenci soruyu iç içe sorguyla çözdüğünü ve sonucu Franklin Wong bulduğunu söyler; derste ise çözüm iç içe sorgu kullanmadan, tabloları eşleyerek gösterilir.

### 2.1 Hangi tablolar gerekir?

Akraba adları `dependent` tablosundadır. Bu tablodaki `essn`, akrabası olan çalışanın kimlik numarasıdır; satırın geri kalanı (ad, cinsiyet, doğum tarihi, yakınlık) akrabaya aittir. `employee` tablosunda çalışanın adı, soyadı, `ssn` (social security number; bir kimlik numarası gibi düşünülebilir), doğum tarihi, adresi, cinsiyeti, maaşı, `superssn` (yöneticisinin kimlik numarası) ve bağlı olduğu departmanın numarası (`dno`) vardır.

**Soru:** `dependent` tablosunda Elizabeth'in yanındaki numara, sözü edilen çalışanın numarası mı? **Cevap:** Evet, `essn` çalışan kişinin numarasıdır. Akrabalar şirkette çalışmaz; bu sütun `employee` tablosundaki `ssn` ile eşlenince ilgili çalışanın kaydına ulaşılır.

### 2.2 Yanlış yol: departman yöneticisi üzerinden gitmek

`department` tablosunda da yönetici numaraları (`mgrssn`) vardır, ama bunlar yalnız departman yöneticileridir. Bir kişi departman yöneticisi olmadan da birkaç çalışanın ya da bir takımın yöneticisi olabilir. Bir çalışanın bir yöneticisi, o yöneticinin de üstünde bir yöneticisi olabilir; en üstte departman yöneticileri gelir. Bu yüzden çalışanı bulup departman numarasından departman yöneticisine gitmek hatalı sonuç verebilir. Doğru bilgi çalışanın kendi kaydındaki `superssn` sütunundadır.

### 2.3 Doğru yol: employee tablosunu iki kez kullanmak

Çözüm `dependent` tablosundan başlar: `dependent_name = 'Elizabeth'` olan kayıt bulunur, onun `essn` değeri birinci `employee` kopyasının (`E1`) `ssn` değeriyle eşlenir. Böylece çalışanın kaydı bulunur ve onun `superssn` değeri, yani yöneticisinin kimlik numarası öğrenilir. Her yönetici aynı zamanda bir çalışandır; kendi kaydında adı, soyadı ve `ssn`'i vardır. Bu yüzden aynı `employee` tablosu ikinci kez `E2` takma adıyla kullanılır ve `E1.superssn = E2.ssn` eşlemesi yapılır. Seçilen `E2.fname, E2.lname` yöneticinin adı ve soyadıdır.

```sql
SELECT E2.fname, E2.lname
FROM dependent, employee E1, employee E2
WHERE dependent_name = 'Elizabeth'
  AND essn = E1.ssn
  AND E1.superssn = E2.ssn;
```

<!-- BELİRSİZ: Sorgunun ekrandaki tam metni karelerde yok; yukarıdaki yazım anlatımdan kurulmuştur (dependent, E1, E2 ve iki eşleme derste sözlü anlatıldı). -->

> **Ek bilgi (derste anlatılmadı):** Aynı tablonun bir sorguda iki farklı takma adla kullanılmasına "self join" denir. Takma adlar olmadan `ssn` ve `superssn` sütunlarının hangi kopyaya ait olduğu belirsiz kalırdı.

## 3. Kısıtlar ve primary key

Bu haftanın konuları kısıtlar, view ve sequence oluşturma ve tablolarda birleşim, kesişim, fark işlemleridir.

### 3.1 Kısıt nedir?

Kısıtlar, verilerin doğruluk ve bütünlüğünün devamı için tablolardaki sütunlar üzerinde belirlenen izinler ve sınırlamalardır (ekrandan, 00:20:00). Aynı bilgi (ör. kimlik numaraları) birden fazla tabloda yer alır; birinde yapılan değişiklik ötekindeki veriyi anlamsız bırakmamalıdır.

Slayttaki örnek: `project` tablosundaki `pnumber` alanında yapılacak bir değişiklik `works_on` tablosunu da etkiler. `works_on` bir ilişki tablosudur; `employee`'den çalışan numarasını, `project`'ten proje numarasını alır ve "şu çalışan şu projede çalışıyor" bilgisini tutar. OperatingSystems projesinin numarası keyfi olarak 61'den 65'e değiştirilirse `works_on`'da 61 numaralı projede çalışıyor görünen çalışanlar boşta kalır; hangi projede çalıştıkları artık bilinemez. Bu tür tutarsızlıkları önlemek için anahtar kısıtları konur. Bu derste anahtar kısıtlarından primary key ve foreign key görülür.

### 3.2 Primary key

Primary key (birincil anahtar), tabloya özgü olan ve başka bir kayıtta asla tekrar etmeyen alandır. COMPANY şemasında `employee` tablosunun `ssn` sütunu primary key'dir, çünkü kimlik numarası kişiye özel ve tanımlayıcıdır; farklı kayıtlarda aynı kimlik numaralı iki kişi olmamalıdır. Üniversitede öğrenci numarası, bir ülkede TC kimlik numarası da primary key örnekleridir.

Örnek senaryoda şirket çalışanları kendi aralarında basketbol takımı kurmuştur. `team` tablosunda iki sütun vardır: iki haneli takım numarası `tnumber` ve en çok 15 karakterli takım adı `tname`. Her takım numarası yalnız bir kez geçmelidir, bu yüzden `tnumber` primary key olur. İki yazım yolu vardır (ekrandan, 00:25:00):

```sql
-- 1. yol: isimli kısıt
CREATE TABLE team (
    tnumber numeric(2),
    tname varchar(15)
    CONSTRAINT pk_team PRIMARY KEY (tnumber)
);
-- bu kısıtı silmek istersek:
ALTER TABLE team DROP CONSTRAINT pk_team;

-- 2. yol: sütun tanımının yanında
CREATE TABLE team (
    tnumber numeric(2) PRIMARY KEY,
    tname varchar(15)
);
-- bu kısıtı silmek istersek:
ALTER TABLE team DROP CONSTRAINT team_pkey;
```

> **Ders sonrası not:** Slayttaki 1. yolda `tname varchar(15)` satırından sonra virgül görünmüyor. Tablo düzeyinde bir kısıt sütun listesinden virgülle ayrılmalıdır; çalışan yazım `tname varchar(15),` biçimindedir (büyük olasılıkla slayttaki yazım hatası).

Birinci yolda `CONSTRAINT` anahtar sözcüğünden sonra kısıta bir ad verilir (burada `pk_team`; ad serbestçe seçilir), sonra `PRIMARY KEY` ve parantez içinde hangi sütunun anahtar olacağı yazılır. Ad vermenin nedeni, kısıtı ileride kaldırmak ya da değiştirmek gerektiğinde `ALTER TABLE <tablo> DROP CONSTRAINT <ad>` ile kolayca erişebilmektir.

İkinci yol `CREATE TABLE` komutunun ilk anlatıldığı derste de gösterilmişti: sütun adı ve tipi yazıldıktan hemen sonra `PRIMARY KEY` eklenir. Bu durumda kısıta sistem otomatik bir ad verir. Primary key için varsayılan ad `tabloadı_pkey` biçimindedir; `team` tablosu için `team_pkey`. Kısıt yine `ALTER TABLE team DROP CONSTRAINT team_pkey;` ile kaldırılır.

### 3.3 Çok sütunlu primary key

Primary key tek bir sütun olmak zorunda değildir; birden fazla sütun birlikte primary key olabilir. Bu durumda tek tek sütunlar tekrar edebilir, ama sütunların birlikte oluşturduğu değer çifti farklı kayıtlarda tekrar edemez. Bu özellik sonraki `team_employee` tablosunda kullanılır.

## 4. Foreign key, ON DELETE CASCADE ve CHECK

### 4.1 team_employee ilişki tablosu

`employee` ve `team` tabloları için `team_employee` adlı bir ilişki tablosu oluşturulmak istenir. Tablo hangi çalışanın hangi takımda kaç hafta oynadığını tutar. Sütunlar: `tno numeric(2)`, `essn char(9)`, `play_time numeric(2)` (ekrandan, 00:30:00). İstenen kısıtlar şunlardır:

- İşçilerin tek bir takımda oynama zorunluluğu yoktur; `tno` ve `essn` birlikte primary key olmalıdır.
- `tno`, `team` tablosundaki `tnumber`'ı referans almalıdır. `team` tablosundan bir satır silindiğinde bu satıra ait `tno`'lu satırlar da silinmelidir.
- `essn`, `employee` tablosundaki `ssn`'i referans almalıdır. `employee`'den bir satır silindiğinde ona ait satırlar da silinmelidir.
- Bir çalışan bir takımda 12 haftadan uzun süre oynayamaz.

Örneğin bir çalışan hem 5 hem 15 numaralı takımda oynayabilir; bu yüzden ne `tno` ne de `essn` tek başına tekrar etmeyen bir alan değildir, ama ikisinin birlikte oluşturduğu çift tekrar etmez.

### 4.2 Foreign key tanımı

`tno` sıfırdan tanımlanan bir anahtar değildir; `team` tablosunun primary key'i olan `tnumber`'a başvurur. Böyle bir sütun foreign key (yabancı anahtar) olur. Tanım `CONSTRAINT`, kısıt adı, `FOREIGN KEY (sütun)`, `REFERENCES tablo (sütun)` sırasıyla yazılır; sona `ON DELETE CASCADE` eklenir. Slayttaki ilk iki kısıt şöyledir (ekrandan, 00:30:00):

```sql
CREATE TABLE team_employee (
    tno numeric(2),
    essn char(9),
    play_time numeric(2),
    CONSTRAINT pk_team_employee PRIMARY KEY (tno, essn),
    CONSTRAINT fk_team FOREIGN KEY (tno) REFERENCES team (tnumber) ON DELETE CASCADE,
    ...
);
```

`essn` için de aynı yazım kullanılır: kısıta bir ad verilir, `FOREIGN KEY (essn) REFERENCES employee (ssn) ON DELETE CASCADE` yazılır. Son kısıt `CHECK` anahtar sözcüğüyle yazılır. 12 haftadan uzun oynamamak, `play_time` değerinin 13'ten küçük olması demektir:

```sql
    CONSTRAINT <kısıt_adı> FOREIGN KEY (essn) REFERENCES employee (ssn) ON DELETE CASCADE,
    CONSTRAINT <kısıt_adı> CHECK (play_time < 13)
```

<!-- BELİRSİZ: essn foreign key'i ve CHECK kısıtı için slayttaki kısıt adları karelerde görünmüyor; yazım anlatımdan kurulmuştur. -->

Bütün bu satırlar yazılıp çalıştırıldığında tablo istenen kısıtlarla oluşur.

### 4.3 ON DELETE CASCADE ne işe yarar?

`ON DELETE CASCADE` eklenirse ana tablodan (`team`) bir satır silindiğinde, ilişki tablosunda (`team_employee`) o takıma ait satırlar da otomatik silinir. Eklenmezse, başka bir tabloda o değere başvuran satırlar varken ana tablodaki satırın silinmesine izin verilmez; sistem hata verir.

**Soru:** Foreign key tanımlıyken hangisi silinince hata alınır: ana tablodaki satır mı, foreign key tablosundaki satır mı? **Cevap:** Ana tablodaki satır silinmek istendiğinde hata alınır, `ON DELETE CASCADE` yoksa silme yapılmaz. İlişki tablosundaki satır serbestçe silinebilir, çünkü ana tabloyu etkilemez.

Öğrenci, takımın silinip oyuncu satırlarının boşta kalarak durabileceğini düşündüğünü söyler. Cevap COMPANY üzerinden verilir: `works_on` ilişki tablosunda bir kayıt silmek ya da eklemek sorun çıkarmaz. Ama `project` tablosundan bir proje silinirse `works_on`'da o numaralı projeye başvuran satırlar anlamsız kalır. Kısıt konduğu için sistem en baştan bu işleme izin vermez; veritabanının bozulması engellenir.

### 4.4 Foreign key oluşturmanın diğer yolları

Uzun ve isimli yazımın yanında üç yol daha gösterilir (ekrandan, 00:40:00):

```sql
-- 1. sütun tanımının yanında REFERENCES
CREATE TABLE team_employee (
    tno numeric(2) REFERENCES team(number)
)

-- 2. tablonun sonunda isimsiz FOREIGN KEY
CREATE TABLE team_employee (
    tno numeric(2),
    FOREIGN KEY (tno) REFERENCES team(tnumber)
)

-- 3. tablo oluşturulduktan sonra ALTER TABLE ile
ALTER TABLE team_employee ADD CONSTRAINT te_fk FOREIGN KEY (tno)
REFERENCES team(tnumber)
```

> **Ders sonrası not:** Slayttaki 1. yolda başvurulan sütun `team(number)` yazılmış; `team` tablosundaki sütunun adı `tnumber` olduğu için doğrusu `REFERENCES team(tnumber)`'dır (büyük olasılıkla slayttaki yazım hatası).

İsim verilmeden oluşturulan foreign key için varsayılan ad `tabloadı_sütunadı_fkey` biçimindedir. Örneğin bu kısıt şöyle kaldırılır:

```sql
ALTER TABLE team_employee DROP CONSTRAINT team_employee_tno_fkey;
```

Üçüncü yolun gerekçesi şudur: `CREATE TABLE` komutları sırayla okunup çalıştırılır. Bir tablo, henüz oluşturulmamış bir tabloya başvurmaya çalışırsa hata çıkar. Bu durumda önce bütün tablolar sırayla oluşturulur, sonra `ALTER TABLE <tablo> ADD CONSTRAINT <ad> FOREIGN KEY (<sütun>) REFERENCES <tablo>(<sütun>)` ile ilişkiler ve anahtarlar eklenir. Aynı komut, tablo kurulduktan sonra sonradan kısıt eklemek için de kullanılır.

> **Ek bilgi (derste anlatılmadı):** PostgreSQL'de `ON DELETE` için `CASCADE` dışında `SET NULL`, `SET DEFAULT`, `RESTRICT` ve varsayılan `NO ACTION` seçenekleri de vardır. Varsayılan davranış, derste söylendiği gibi, başvurulan satırın silinmesini reddetmektir.

## 5. View

View, bir sorgunun sonucuna ya da bir sorguya verilen ad gibi düşünülebilir. Bazı sorgular uzun olur ya da sık kullanılır; her seferinde yeniden yazmak yerine `CREATE VIEW <ad> AS <sorgu>` ile kaydedilir. Böylece sanal bir tablo oluşur; view çağrıldığında sistem hangi sorgunun kastedildiğini bilir ve sonucunu getirir.

Örnek soru: maaşı 20000 ile 40000 arasında olan çalışanların adı, soyadı ve maaşı. Bu bilgiler `employee` tablosundadır (`fname`, `lname`, `salary`). Sorgu `salary BETWEEN 20000 AND 40000` koşuluyla yazılır ve bir view'a kaydedilir:

```sql
CREATE VIEW maaslar AS
SELECT fname, lname, salary
FROM employee
WHERE salary BETWEEN 20000 AND 40000;

SELECT * FROM maaslar;
```

<!-- BELİRSİZ: View adı altyazıda "maaşlar" olarak geçiyor; slaytta Türkçe karaktersiz "maaslar" yazılmış olması büyük olasılıktır, kare yok. -->

`employee` tablosunda değişiklik yapılırsa (ör. maaşlar güncellenirse) view de otomatik güncellenir. View dinamiktir; tamamen tanımlandığı sorguya bağlıdır.

## 6. Sequence

Sequence, bazı durumlarda otomatik sayısal değerler üretmek için kullanılır; örneğin veritabanında kayıtlara birer birer ya da ikişer ikişer artan otomatik numaralar atamak gerektiğinde. Başlangıç değeri, bitiş değeri ve artış miktarı istenildiği gibi belirlenir. `CREATE VIEW`'a benzer şekilde `CREATE SEQUENCE <ad>` ile oluşturulur.

Örnek: 9'dan başlayıp 99'a kadar birer birer artan bir sequence oluşturun (ekrandan, 00:45:00).

```sql
CREATE SEQUENCE seq
MINVALUE 9
MAXVALUE 99
INCREMENT BY 1
```

Diğer seçenekler: `START WITH` ile başlangıç değeri, `MAXVALUE` ya da üst sınır istenmiyorsa `NO MAXVALUE`, dizinin bitince başa dönmesi için `CYCLE`, dönmemesi için `NO CYCLE`. İkişer ya da üçer artış için `INCREMENT BY` değeri değiştirilir.

Sequence hakkında bilgi almak için `SELECT * FROM seq` yazılır. Sonuç tek satırdır (ekrandan, 00:45:00):

| sequence_name | last_value | start_value | increment_by | max_value | min_value | cache_value | log_cnt | is_cycled | is_called |
|---|---|---|---|---|---|---|---|---|---|
| seq | 9 | 9 | 1 | 99 | 9 | 1 | 0 | false | false |

Sequence'in değeri tabloya `nextval('seq')` ile verilir. Örneğin `employee` tablosuna yalnız `fname` ve `ssn` sütunları doldurularak kayıt eklenir:

```sql
INSERT INTO employee (fname, ssn) VALUES ('John', nextval('seq'));
INSERT INTO employee (fname, ssn) VALUES ('James', nextval('seq'));
```

İlk çağrıda `nextval` 9 değerini, ikinci çağrıda 10 değerini döndürür. `SELECT nextval('seq');` her çalıştırıldığında da değer, tanımdaki artış miktarına göre ilerler.

<!-- BELİRSİZ: INSERT örneğinin slayttaki tam yazımı (sütun listesi ve ikinci kaydın adı) karelerde yok; anlatımdan kurulmuştur. -->

> **Ders sonrası not:** Anlatımda sequence'in her çağrılışında değerin arttığı söylendi; değeri ilerleten `nextval` çağrısıdır. `SELECT * FROM seq` yalnız durumu gösterir, değeri artırmaz.

## 7. Küme işlemleri: INTERSECT, UNION, EXCEPT

Bazen "şurada çalışan ama şurada oturmayan", "hem şunu yapan hem şöyle akrabası olan" gibi sonuçlar istenir. Bunlar ortaokuldan bilinen küme işlemleridir ve iki sorgunun sonuçları üzerinde yapılır:

- Birleşim: iki sorgunun bütün kayıtları, `UNION`.
- Kesişim: iki sorguda ortak olan kayıtlar, `INTERSECT`.
- Fark: birinci sorguda olup ikincide olmayan kayıtlar, `EXCEPT`.

### 7.1 Kesişim örneği

Soru: "OperatingSystems" isimli projede ve "Software" departmanında çalışanların ad, soyad bilgilerini bulunuz (ekrandan, 00:55:00). Burada iki ayrı sorgu vardır; sonuçlarının kesişimi istenir.

Birinci sorgu projede çalışanları bulur. `project` tablosunda yalnız proje adı ve numarası vardır, çalışana doğrudan bağlanacak bir sütun yoktur. Bu yüzden önce proje adından numara (`pnumber`) bulunur, bu numara `works_on` tablosundaki `pno` ile eşlenir; oradaki `essn` de `employee`'deki `ssn` ile eşlenerek çalışanın ad ve soyadına ulaşılır. Üç tablo kullanılır.

İkinci sorgu departmanda çalışanları bulur. `employee` tablosunda yalnız departman numarası (`dno`) vardır; departman adı `department` tablosundadır. Software departmanının numarası 6'dır; `dnumber = dno` eşlemesiyle iki tablo birleştirilir.

```sql
SELECT fname, lname
FROM project, works_on, employee
WHERE pname='OperatingSystems' and pnumber=pno and essn=ssn

INTERSECT

SELECT fname, lname
FROM department, employee
WHERE dname='Software' and dnumber=dno
```

### 7.2 Birleşim ve fark

Soru "OperatingSystems projesinde **veya** Software departmanında çalışanlar" olsaydı iki sorgu aynen kalır, araya `UNION` yazılırdı; iki sorgunun bütün kayıtları gelir. "Ve" denince `INTERSECT`, "veya" denince `UNION` kullanılır.

"OperatingSystems projesinde çalışıp Software departmanında çalışmayanlar" istenirse yine iki sorgu yazılır ve araya `EXCEPT` konur; birinci sorgunun sonucundan ikincidekiler dışlanır.

> **Hocanın vurgusu:** Küme işlemlerinde iki sorgunun `SELECT`'ten sonraki kısmı aynı olmalıdır. Birinde `dname`, ötekinde `fname` seçilemez; kesişim bu sütunlar üzerinden aranır.

> **Ders sonrası not:** Anlatımda iki sorgunun "aynı isimli" sütunları seçmesi gerektiği söylendi. SQL'de asıl şart iki sorgunun aynı sayıda sütun seçmesi ve karşılıklı sütunların tiplerinin uyumlu olmasıdır; adların aynı olması zorunlu değildir, sonuç sütun adları birinci sorgudan alınır.

### 7.3 Aynı ad-soyadlı çalışanlar

**Soru:** Sonuç ad ve soyada göre süzülüyorsa, aynı ad-soyadlı iki çalışan varken hata olur mu? **Cevap:** Hata olmaz. İki kişi `employee` tablosunda farklı kayıtlardır, çünkü kimlik numaraları farklıdır. Yalnız ad ve soyad seçilirse sonuçta o ad-soyad bir kez görünür. Ad ve soyadla birlikte `ssn` de seçilirse iki farklı kayıt olduğu için ikisi de, yanlarında kendi `ssn`'leriyle listelenir.

> **Ek bilgi (derste anlatılmadı):** `UNION`, `INTERSECT` ve `EXCEPT` varsayılan olarak tekrarlanan satırları teke indirir. Tekrarlar korunmak istenirse `UNION ALL`, `INTERSECT ALL`, `EXCEPT ALL` kullanılır.

## 8. İç içe sorgular: NOT EXISTS ve IN

### 8.1 NOT EXISTS

`EXISTS` ve `NOT EXISTS` içerme ve içermeme durumunu sınar. Soru: hiçbir departmanın veya hiçbir çalışanın yöneticisi olmayan çalışanların isimlerini bulunuz (ekrandan, 01:05:00).

Derste baştaki uyarı burada yeniden önem kazanır: `department` tablosundaki `mgrssn`'ler yalnız departman yöneticileridir; şirkette yalnız 6 yönetici yoktur. Birkaç çalışanın yöneticisi olan kişilerin numaraları da `employee` tablosunun `superssn` sütununda geçer. İstenen çalışan ne departman yöneticisi ne de herhangi bir çalışanın yöneticisi olmalıdır; bu yüzden iki grup da dışlanır.

Dış sorgu `employee` tablosundan bütün çalışanların adını ve soyadını çeker. Tabloya `e` takma adı verilir, çünkü az sonra `employee`'nin ikinci bir kopyası gerekecektir. Birinci alt sorgu `department` tablosunda `mgrssn = e.ssn` olan satırları arar; bu satırlar o çalışanın departman yöneticisi olduğunu gösterir. Başına `NOT EXISTS` konunca bu çalışanlar sonuçtan çıkar (ekrandan, 01:05:00):

```sql
--Hiçbir departmanın veya hiçbir çalışanın yöneticisi olmayan çalışanların isimlerini bulunuz.
select fname, lname
from employee e
where not exists( select * from department where mgrssn=e.ssn)
```

İç içe sorguda `employee` dış sorgunun `FROM`'unda bir kez yazıldığı için alt sorguda yeniden `FROM employee, department` yazmaya gerek yoktur; `e.ssn`'in dış sorgudan geldiği bilinir.

İkinci koşul çalışanların yöneticilerini dışlar. Bunun için `employee` tablosu ikinci kez (`e2`) kullanılır: bir kaydın `superssn` değeri, yöneticinin `ssn` değeridir. Dış sorgudaki çalışanın `ssn`'i ikinci kopyada herhangi bir satırın `superssn`'i olarak geçiyorsa bu kişi bir yöneticidir ve istenmez. Tamamlanmış sorgu şöyledir:

```sql
select fname, lname
from employee e
where not exists (select * from department where mgrssn = e.ssn)
  and not exists (select * from employee e2 where e2.superssn = e.ssn);
```

<!-- BELİRSİZ: İkinci NOT EXISTS alt sorgusu ekranda yazılırken kare yok ve bu sırada bağlantı/ekran paylaşımı kısa süre kesildi; yazım anlatımdan kurulmuş ve ajan tarafından küçük bir deneme tablosunda doğrulanmıştır. -->

Alt sorgulardaki `*` yerine `NULL` yazmak da aynı sonucu verir. `EXISTS` yalnız alt sorgunun satır döndürüp döndürmediğine bakar; satırın içeriği önemli değildir.

**Soru:** `employee`'yi `e` ve `e2` diye iki kez kullanmanın nedeni nedir; tek `e` olsaydı ne olurdu? **Cevap:** Tablonun bir kopyası daha gerekir. Bir çalışanın kaydındaki `superssn`, yöneticisinin kimlik numarasıdır. Yöneticinin kaydına ulaşmak için ikinci bir `employee` kopyasına gidip oradaki `ssn` ile bu `superssn` eşlenir; dersin başındaki Elizabeth örneğinde de aynı yapılmıştı.

### 8.2 IN

`IN` iç içe sorgularda çok kullanılan bir yapıdır. Soru: ismi John olan çalışanın çalıştığı departmanın adı. İç içe sorgu olmadan çözümde `employee`'den `dno` bulunur, `department`'taki `dnumber` ile eşlenir ve `dname` okunur (derste bu kişinin departmanı Hardware çıkar).

`IN` ile yazımda istenen bilgi departman adı olduğu için dış sorgu `SELECT dname FROM department` olur. Koşul, `dnumber`'ın alt sorgunun döndürdüğü departman numaraları içinde olmasıdır. Alt sorgu `employee` tablosundan `fname = 'John'` olan çalışanların `dno` değerlerini seçer. `IN`'in solundaki sütun ile alt sorguda seçilen sütun aynı bilgiyi (departman numarası) göstermelidir.

```sql
SELECT dname
FROM department
WHERE dnumber IN (SELECT dno
                  FROM employee
                  WHERE fname = 'John');
```

<!-- BELİRSİZ: IN sorgusunun ekrandaki tam yazımı karelerde yok; anlatımdan kurulmuştur. -->

## 9. Toplam (aggregate) fonksiyonları

Son örnekte sorgularda pratik olarak kullanılan fonksiyonlar gösterilir. Bir sorgu sonucunda listelenen kayıtların belli bir sütunundaki değerler için toplam (`SUM`), en büyük (`MAX`), en küçük (`MIN`) ve ortalama (`AVG`) hesaplanır. `COUNT(*)` ise sorgu sonucunda kaç kayıt listelendiğini verir.

Soru: Sales departmanında çalışanların maaş toplamı, en yüksek, en düşük ve ortalama maaşı ile kaç kişi çalıştığı. Departman adı `department`'ta, maaş `employee`'dedir; iki tablo `dnumber = dno` ile eşlenir ve `dname = 'Sales'` koşulu konur. `SELECT *` yazılsaydı her çalışanın bütün sütunları sırayla gelirdi; bunun yerine yalnız maaş sütunu üzerinde fonksiyonlar seçilir ve sonuç tek satır olarak döner.

```sql
SELECT SUM(salary), MAX(salary), MIN(salary), AVG(salary), COUNT(*)
FROM department, employee
WHERE dname = 'Sales' AND dnumber = dno;
```

<!-- BELİRSİZ: Slayttaki sorgunun tam yazımı ve dönen satırın değerleri karelerde yok; yazım anlatımdan kurulmuştur. -->

## Örnek Sorular

**1.** (ekrandan, 00:05:00) 'Elizabeth' isminde akrabası olan çalışanın yöneticisinin adını ve soyadını bulunuz.

> **Çözüm:** Derste verildi (Bölüm 2.3). `dependent`'ta `dependent_name = 'Elizabeth'` olan satırın `essn`'i `E1.ssn` ile, `E1.superssn` de `E2.ssn` ile eşlenir; `E2.fname, E2.lname` seçilir. Bir öğrencinin bulduğu sonuç Franklin Wong'du.

**2.** (ekrandan, 00:30:00) `employee` ve `team` tabloları için `tno (numeric(2))`, `essn (char(9))`, `play_time (numeric(2))` sütunlu `team_employee` ilişki tablosunu şu kısıtlarla oluşturunuz: `tno` ve `essn` birlikte primary key; `tno`, `team.tnumber`'ı referans alır ve `team`'den satır silinince ilgili satırlar da silinir; `essn`, `employee.ssn`'i referans alır ve aynı silme davranışını gösterir; bir çalışan bir takımda 12 haftadan uzun oynayamaz.

> **Çözüm:** Derste verildi (Bölüm 4.2): `PRIMARY KEY (tno, essn)`, iki `FOREIGN KEY ... REFERENCES ... ON DELETE CASCADE` ve `CHECK (play_time < 13)`.

**3.** (ekrandan, 00:45:00) 9'dan başlayıp 99'a kadar birer birer artan bir sequence oluşturun.

> **Çözüm:** Derste verildi: `CREATE SEQUENCE seq MINVALUE 9 MAXVALUE 99 INCREMENT BY 1`.

**4.** (derste sözlü, 00:41:48) Maaşı 20000 ile 40000 arasında olan çalışanların adını, soyadını ve maaşını veren bir view oluşturunuz.

> **Çözüm:** Derste verildi (Bölüm 5): `CREATE VIEW maaslar AS SELECT fname, lname, salary FROM employee WHERE salary BETWEEN 20000 AND 40000;`

**5.** (ekrandan, 00:55:00) "OperatingSystems" isimli projede ve "Software" departmanında çalışanların ad, soyad bilgilerini bulunuz. Aynı soruyu "veya" ile ve "projede çalışıp departmanda çalışmayan" biçiminde de çözünüz.

> **Çözüm:** Derste verildi (Bölüm 7): iki sorgu arasına sırasıyla `INTERSECT`, `UNION`, `EXCEPT`.

**6.** (ekrandan, 01:05:00) Hiçbir departmanın veya hiçbir çalışanın yöneticisi olmayan çalışanların isimlerini bulunuz.

> **Çözüm:** Derste verildi (Bölüm 8.1): `employee e` üzerinde iki `NOT EXISTS` alt sorgusu; biri `department.mgrssn = e.ssn`, öteki `e2.superssn = e.ssn`.

**7.** (derste sözlü, 01:11:08) İsmi John olan çalışanın çalıştığı departmanın adını `IN` kullanarak bulunuz.

> **Çözüm:** Derste verildi (Bölüm 8.2): `SELECT dname FROM department WHERE dnumber IN (SELECT dno FROM employee WHERE fname = 'John');`

**8.** (derste sözlü, 01:14:46) Sales departmanında kaç kişi çalışıyor; bu çalışanların maaş toplamı, en yüksek, en düşük ve ortalama maaşı nedir?

> **Çözüm:** Derste verildi (Bölüm 9): `SUM`, `MAX`, `MIN`, `AVG` ve `COUNT(*)`, `dname = 'Sales' AND dnumber = dno` koşuluyla.

## Dersin Toparlaması

Bu laboratuvar dersinde önce COMPANY veritabanı pgAdmin'e yüklendi ve `employee` tablosunun iki kez kullanılmasıyla bir çalışanın yöneticisine nasıl ulaşıldığı görüldü. Ardından veri bütünlüğünü koruyan kısıtlar işlendi: primary key'in tek ve çok sütunlu tanımı, foreign key'in `REFERENCES` ile başka bir tablonun anahtarına bağlanması, `ON DELETE CASCADE` ile silmenin bağlı satırlara yayılması, `CHECK` ile değer sınırlaması, kısıt adlandırma ve `ALTER TABLE` ile kısıt ekleyip kaldırma.

Dersin ikinci yarısında sorgu yazmayı kolaylaştıran araçlar görüldü: view ile sorgulara ad vermek, sequence ile otomatik sayı üretmek, `INTERSECT`, `UNION`, `EXCEPT` ile iki sorgunun sonuçlarını küme gibi birleştirmek, `NOT EXISTS` ve `IN` ile iç içe sorgular yazmak ve `SUM`, `MAX`, `MIN`, `AVG`, `COUNT` ile özet değerler hesaplamak. Sunumun sonunda konuları tekrar etmek için çevrim içi kaynaklar önerildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
