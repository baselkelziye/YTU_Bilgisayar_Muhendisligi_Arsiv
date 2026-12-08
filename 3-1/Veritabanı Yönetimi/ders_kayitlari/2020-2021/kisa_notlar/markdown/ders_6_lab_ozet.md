# Ders 6 Lab Çalışma Özeti: Kısıtlar (Primary Key, Foreign Key, CHECK), View, Sequence, Küme İşlemleri ve İç İçe Sorgular

## Genel Konular

- COMPANY veritabanının pgAdmin'e yüklenmesi
  - pgAdmin'de Create > Database ile yeni bir veritabanı açılır (derste `company_db`).
  - Query Tool'da dosya simgesiyle önce şema dosyası (`company-schema.sql`, `CREATE TABLE` komutları), sonra veri dosyası (`company-data.sql`, `INSERT INTO` komutları) açılıp çalıştırılır (ekrandan, 00:10:00).
  - Veritabanında 6 tablo vardır: `employee`, `department`, `dept_locations`, `project`, `works_on`, `dependent` (ekrandan, 00:15:00).
- Isınma sorusu: "Elizabeth" isminde akrabası olan çalışanın yöneticisinin adı ve soyadı (ekrandan, 00:05:00)
  - Akraba adı `dependent` tablosundadır; buradaki `essn`, çalışanın `employee` tablosundaki `ssn` değeriyle eşlenir.
  - Çalışanın kaydındaki `superssn` yöneticinin kimlik numarasıdır. Yönetici de bir çalışan olduğu için `employee` tablosu ikinci kez (farklı takma adla) kullanılır ve `E1.superssn = E2.ssn` eşlenir.
  - Departman yöneticisi (`department.mgrssn`) üzerinden gitmek yanlıştır: her yönetici departman yöneticisi değildir.
- Kısıtlar (constraints)
  - Verilerin doğruluk ve bütünlüğünün korunması için sütunlar üzerinde konan izinler/kısıtlardır (ekrandan, 00:20:00).
  - Örnek: `project` tablosundaki `pnumber` değiştirilirse `works_on` tablosundaki `pno` değerleri boşta kalır; kısıt bu tutarsızlığı önler.
- Primary key (birincil anahtar)
  - Tabloda her kaydı tek başına tanımlayan, tekrar etmeyen alandır (`ssn`, öğrenci numarası, TC kimlik numarası gibi).
  - İki yazım: `CONSTRAINT pk_team PRIMARY KEY (tnumber)` (isimli) ya da sütun tanımının yanına `PRIMARY KEY` (isimsiz) (ekrandan, 00:25:00).
  - İsim verilmezse varsayılan ad `tabloadı_pkey` olur (`team_pkey`). Kaldırma: `ALTER TABLE team DROP CONSTRAINT pk_team;`
  - Birden fazla sütun birlikte primary key olabilir: `PRIMARY KEY (tno, essn)`.
- Foreign key (yabancı anahtar)
  - Başka bir tablonun primary key'ine başvuran sütundur: `CONSTRAINT fk_team FOREIGN KEY (tno) REFERENCES team (tnumber) ON DELETE CASCADE` (ekrandan, 00:30:00).
  - `ON DELETE CASCADE`: ana tablodan bir satır silinince ona bağlı satırlar da silinir. Yazılmazsa başvurulan satırın silinmesine izin verilmez.
  - Diğer yazımlar: sütun yanında `REFERENCES`, tablo sonunda isimsiz `FOREIGN KEY (...) REFERENCES ...`, tablo kurulduktan sonra `ALTER TABLE ... ADD CONSTRAINT ...` (ekrandan, 00:40:00).
  - Varsayılan ad `tabloadı_sütunadı_fkey` (`team_employee_tno_fkey`).
- CHECK kısıtı
  - Bir çalışan bir takımda 12 haftadan uzun oynayamaz: `CHECK (play_time < 13)`.
- View
  - Bir sorguya verilen isim, sanal tablodur: `CREATE VIEW <ad> AS SELECT ...`. Çağrılırken `SELECT * FROM <ad>` yazılır.
  - Alttaki tablo değişince view'un sonucu da kendiliğinden değişir.
- Sequence
  - Otomatik sayı dizisi üretir: `CREATE SEQUENCE seq MINVALUE 9 MAXVALUE 99 INCREMENT BY 1` (ekrandan, 00:45:00).
  - `START WITH`, `MAXVALUE`/`NO MAXVALUE`, `CYCLE`/`NO CYCLE` gibi seçenekler vardır. `nextval('seq')` her çağrıda sonraki değeri verir.
- Küme işlemleri: UNION, INTERSECT, EXCEPT
  - İki sorgu ayrı yazılır, araya "ve" için `INTERSECT`, "veya" için `UNION`, "olup ... olmayan" için `EXCEPT` konur (ekrandan, 00:55:00).
- İç içe sorgular: NOT EXISTS ve IN
  - Hiçbir departmanın ya da çalışanın yöneticisi olmayanlar `NOT EXISTS` ile bulunur (ekrandan, 01:05:00).
  - İsmi John olan çalışanın departman adı `dnumber IN (SELECT dno FROM employee WHERE fname = 'John')` ile bulunur.
- Toplam (aggregate) fonksiyonları
  - `SUM`, `MAX`, `MIN`, `AVG` ve `COUNT(*)`; örnek: Sales departmanındaki maaş istatistikleri ve çalışan sayısı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Yönetici bilgisi `superssn` üzerinden ve ikinci bir `employee` takma adıyla bulunur
  - `department.mgrssn` yalnız departman yöneticilerini içerir; bir kişi birkaç çalışanın ya da bir takımın yöneticisi olabilir. Bu yüzden departman üzerinden gidip yöneticiyi bulmak hatalı sonuç verir.
- Kısıta isim vermenin nedeni
  - İsim verilirse kısıt sonra `ALTER TABLE ... DROP CONSTRAINT <ad>` ile kolayca kaldırılır ya da değiştirilir. İsim verilmezse sistemin verdiği varsayılan ad kullanılmak zorundadır.
- Tablo oluşturma sırası ve ALTER TABLE
  - Komutlar sırayla çalışır. Başvurulacak tablo henüz oluşturulmadıysa önce bütün tablolar kurulur, foreign key'ler sonra `ALTER TABLE ... ADD CONSTRAINT` ile eklenir.
- Küme işlemlerinde iki sorgunun SELECT kısmı aynı olmalı
  - İki sorgu aynı sütunları seçmelidir; birinde `dname`, ötekinde `fname` seçilemez.
- Küme işlemleri tekrarları tek satıra indirir
  - Aynı ad-soyadlı iki farklı çalışan varsa sonuçta tek satır görünür; `ssn` de seçilirse iki ayrı satır olur.

## Kısa Tekrar Notları

- Kısıt = veri doğruluğu ve bütünlüğü için sütunlara konan kural.
- Primary key: tekrar etmez, kaydı tanımlar; tek ya da çok sütunlu olabilir.
- Foreign key: başka tablonun primary key'ine `REFERENCES` ile başvurur.
- `ON DELETE CASCADE` yoksa başvurulan satır silinemez; varsa bağlı satırlar da silinir.
- Varsayılan adlar: `tabloadı_pkey`, `tabloadı_sütunadı_fkey`.
- `CHECK (koşul)` sütun değerini sınırlar.
- View = isimli sorgu, sanal tablo; sonucu tablolarla birlikte güncellenir.
- Sequence = otomatik sayı dizisi; `nextval('ad')` sonraki değeri verir.
- "ve" → `INTERSECT`, "veya" → `UNION`, "olup olmayan" → `EXCEPT`.
- `NOT EXISTS (alt sorgu)`: alt sorgu satır döndürmüyorsa koşul doğrudur.
- `IN (alt sorgu)`: değer alt sorgunun döndürdüğü listede ise koşul doğrudur.
- `SUM`, `MAX`, `MIN`, `AVG`, `COUNT(*)` tek satırlık özet sonuç döndürür.

## Detaylı Açıklamalar

### Elizabeth sorusu ve ikinci employee kopyası

Soruda "Elizabeth" isminde akrabası olan çalışanın yöneticisinin adı ve soyadı istenir. Çözüm `dependent` tablosundan başlar: `dependent_name = 'Elizabeth'` olan kaydın `essn` değeri çalışanın kimlik numarasıdır. Bu değer birinci `employee` kopyasının (`E1`) `ssn` sütunuyla eşlenir ve çalışan bulunur. Çalışanın `superssn` değeri yöneticisinin kimlik numarasıdır. Yönetici de bir çalışan olduğundan kendi kaydı yine `employee` tablosundadır; bu yüzden aynı tablo ikinci kez `E2` adıyla kullanılır ve `E1.superssn = E2.ssn` eşlemesi yapılır. Sonuçta `E2.fname, E2.lname` yöneticinin adını ve soyadını verir. Bir öğrencinin bulduğu sonuç Franklin Wong'du.

```sql
SELECT E2.fname, E2.lname
FROM dependent, employee E1, employee E2
WHERE dependent_name = 'Elizabeth'
  AND essn = E1.ssn
  AND E1.superssn = E2.ssn;
```

<!-- BELİRSİZ: Sorgunun tam metni ekranda okunamadı; yukarıdaki yazım anlatımdan kurulmuştur. -->

### Primary key ve foreign key: team ve team_employee örneği

Şirket çalışanlarının kendi aralarında basketbol takımı kurduğu düşünülür. `team` tablosunda iki haneli `tnumber` ve en çok 15 karakterli `tname` vardır; `tnumber` primary key'dir (ekrandan, 00:25:00):

```sql
CREATE TABLE team (
    tnumber numeric(2),
    tname varchar(15)
    CONSTRAINT pk_team PRIMARY KEY (tnumber)
);
-- ya da
CREATE TABLE team (
    tnumber numeric(2) PRIMARY KEY,
    tname varchar(15)
);
```

<!-- BELİRSİZ: Slaytta 1. yazımda tname satırından sonra virgül görünmüyor; çalışır SQL için "tname varchar(15)," yazılmalıdır. -->

`team_employee` ilişki tablosu hangi çalışanın hangi takımda kaç hafta oynadığını tutar: `tno numeric(2)`, `essn char(9)`, `play_time numeric(2)` (ekrandan, 00:30:00). Bir çalışan birden fazla takımda oynayabildiği için `tno` tek başına tekrar edebilir; primary key `(tno, essn)` çiftidir. `tno`, `team(tnumber)` sütununa, `essn` ise `employee(ssn)` sütununa başvurur ve iki foreign key de `ON DELETE CASCADE` ile tanımlanır. Son kısıt `CHECK (play_time < 13)` ile oynama süresini en çok 12 hafta yapar.

`ON DELETE CASCADE` yazılmazsa ana tablodaki (ör. `team`) bir satır, ilişki tablosunda ona başvuran satır varken silinemez; sistem hata verir. İlişki tablosundaki satırlar ise serbestçe silinebilir. Aynı durum `project` ile `works_on` arasında da vardır.

### View, sequence ve küme işlemleri

View, sık kullanılan ya da uzun bir sorguya ad verir. Maaşı 20000 ile 40000 arasındaki çalışanların ad, soyad ve maaşı `CREATE VIEW maaslar AS SELECT fname, lname, salary FROM employee WHERE salary BETWEEN 20000 AND 40000;` ile kaydedilip `SELECT * FROM maaslar;` ile çağrılır. Sequence ise otomatik sayı üretir; `SELECT * FROM seq` sequence'in durumunu tek satırda gösterir (ekranda `last_value` 9, `start_value` 9, `increment_by` 1, `max_value` 99, `min_value` 9, `is_cycled` false; ekrandan, 00:45:00). `INSERT INTO employee (fname, ssn) VALUES ('John', nextval('seq'));` ilk çağrıda 9, ikinci çağrıda 10 değerini kullanır.

Küme işlemlerinde örnek soru "OperatingSystems projesinde ve Software departmanında çalışanların ad, soyadı"dır (ekrandan, 00:55:00). Birinci sorgu `project`, `works_on`, `employee` tablolarını `pnumber = pno` ve `essn = ssn` ile bağlar; ikinci sorgu `department` ile `employee`'yi `dnumber = dno` ile bağlar. Araya `INTERSECT` konur; "veya" denirse `UNION`, "projede çalışıp departmanda çalışmayan" denirse `EXCEPT` kullanılır.

### NOT EXISTS, IN ve toplam fonksiyonları

Hiçbir departmanın ya da çalışanın yöneticisi olmayan çalışanları bulmak için dış sorgu `employee e` üzerinde çalışır. Birinci `NOT EXISTS` alt sorgusu `department` tablosunda `mgrssn = e.ssn` olan satır arar (ekrandan, 01:05:00); ikinci alt sorgu `employee` tablosunun ikinci kopyasında `superssn` değeri `e.ssn` olan satır arar. İki alt sorgu da satır döndürmüyorsa çalışan hiçbir yerde yönetici değildir. Alt sorgudaki `*` yerine `NULL` yazmak sonucu değiştirmez, çünkü yalnız satırın var olup olmadığına bakılır.

`IN` ile ismi John olan çalışanın departman adı bulunur: `SELECT dname FROM department WHERE dnumber IN (SELECT dno FROM employee WHERE fname = 'John');`. Toplam fonksiyonlarında Sales departmanındaki çalışanların maaş toplamı, en büyüğü, en küçüğü, ortalaması ve sayısı tek satırda döner.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
