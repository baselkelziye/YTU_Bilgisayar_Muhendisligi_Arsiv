# Ders 6 Çalışma Özeti

## Genel Konular

- Bu oturum bir laboratuvar dersidir
  - Örnekler, `company_db` şirket veritabanı (DEPARTMENT, DEPT_LOCATIONS, EMPLOYEE, PROJECT, WORKS_ON, DEPENDENT tabloları) üzerinde PostgreSQL (pgAdmin 4) ile çalıştırıldı (ekrandan, 00:05:00).
  - Konular: aynı tabloyu bir sorguda iki kez kullanma (takma ad, self join), kısıtlar (PRIMARY KEY, FOREIGN KEY, CHECK, NOT NULL), görünümler (VIEW), diziler (SEQUENCE), küme işlemleri (UNION, INTERSECT, EXCEPT, UNION ALL), NOT EXISTS, IN ve toplama fonksiyonları.
- Aynı tabloyu iki kez kullanma
  - `FROM left_table l1, left_table l2` yazıldığında tablo kendisiyle kartezyen çarpılır; 4 satırlık tablodan 16 satır çıkar (ekrandan, 00:10:00).
  - Aynı tablo iki kez yazılacaksa takma ad (alias) zorunludur; yoksa iki ad aynı tabloya işaret ettiği için ayırt edilemez.
  - Örnek: akrabası Elizabeth olan çalışanın yöneticisinin adı ve soyadı. `superssn` yine EMPLOYEE tablosundaki `ssn`'e işaret ettiği için EMPLOYEE ikinci kez (`e2`) eklenir ve `e1.superssn = e2.ssn` koşulu yazılır (ekrandan, 00:15:00).
- Kısıtlar (constraints)
  - Veri bütünlüğünü korur: aynı numaralı iki öğrenci olmaması, var olmayan bir departman numarasının çalışana yazılmaması, yaş gibi bir alanın mantıksız değer almaması.
  - PRIMARY KEY iki biçimde tanımlanır: tablo sonunda `CONSTRAINT pk_team PRIMARY KEY (tnumber)` (adlı) ya da sütunun yanında `tnumber numeric(2) PRIMARY KEY` (adsız) (ekrandan, 00:20:00).
  - Ad verilmezse PostgreSQL varsayılan ad üretir: birincil anahtar için `tabloadı_pkey`, yabancı anahtar için `tabloadı_sütunadı_fkey`.
  - Kısıt silme: `ALTER TABLE team DROP CONSTRAINT pk_team;`
  - `team_employee` örneği: bileşik birincil anahtar `(tno, essn)`, iki yabancı anahtar (`ON DELETE CASCADE` ile) ve `CHECK (play_time < 13)` (ekrandan, 00:25:00).
  - Yabancı anahtar üç biçimde eklenebilir: sütun yanında `REFERENCES`, tablo sonunda `FOREIGN KEY (...) REFERENCES ...`, tablo oluşturulduktan sonra `ALTER TABLE ... ADD CONSTRAINT ... FOREIGN KEY ...`.
  - `NOT NULL` da bir kısıttır: alanın boş bırakılamayacağını söyler.
- Görünüm (VIEW)
  - Bir sorgu sonucundan oluşan sanal tablodur; sık kullanılan sorgu bir kez yazılıp adlandırılır (ekrandan, 00:30:00).
  - Söz dizimi: `CREATE VIEW view_adı AS SELECT ... FROM ... WHERE ...`
  - Temel tablolar değişince görünüm sorgulandığında değişiklik de görünür.
- Dizi (SEQUENCE)
  - Belirli bir değerden başlayıp belirli adımla artan sayı üreteci; `INCREMENT BY`, `START WITH`, `MAXVALUE`, `MINVALUE`, `CYCLE` seçenekleri vardır.
  - `nextval('seq')` her çağrıldığında sıradaki değeri döndürür; `CYCLE` yoksa üst sınıra gelince biter, varsa `MINVALUE`'dan yeniden başlar.
  - Kayıt eklerken anahtar değeri üretmek için kullanılabilir: `INSERT INTO employee (fname, ssn) VALUES ('John', nextval('seq'));`
- Küme işlemleri
  - İki sorgunun sonucu `UNION`, `INTERSECT`, `EXCEPT` ile birleştirilir; SELECT listeleri uyumlu olmalıdır.
  - `UNION` tekrarları bir kez alır, `UNION ALL` tekrarları korur. Derste 9 ve 8 satırlık iki sorgunun 4 ortak satırı vardı: INTERSECT 4, UNION 13, UNION ALL 17 satır verdi.
- NOT EXISTS ve IN
  - `NOT EXISTS (alt sorgu)`: alt sorgu boş dönerse koşul doğrudur. Hiçbir departmanın ya da çalışanın yöneticisi olmayan çalışanlar bu yolla bulundu (ekrandan, 00:40:00).
  - `IN (alt sorgu)`: değer alt sorgunun döndürdüğü kümede ise koşul doğrudur. Alt sorgu yerine elle `IN (5, 6)` de yazılabilir.
- Toplama fonksiyonları
  - `count(*)`, `sum`, `max`, `min`, `avg` tek değer döndürür (ekrandan, 00:45:00).
  - Bunların yanına satır satır değer döndüren bir sütun (örneğin `fname`) GROUP BY olmadan yazılamaz.
  - SELECT içinde aritmetik yapılabilir (`sum(salary) / count(*)`, `count(*) * 2`); sonuca `AS` ile ad verilebilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Self join mantığı
  - Bir tablodan alınan değer (örneğin `superssn`) yine aynı tabloda aranacaksa tablo ikinci kez, farklı takma adla eklenir. Yazdırılacak sütunun hangi kopyadan (`e1` mi `e2` mi) geldiği doğru seçilmelidir; `e1`'den yazdırmak yalnızca çalışanın kendisini verir.
- Bileşik birincil anahtar tek bir anahtardır
  - `PRIMARY KEY (tno, essn)` iki ayrı anahtar değil, iki alandan oluşan tek bir anahtardır. Bir çalışan birden fazla takımda oynayabildiği için yalnız `essn` ya da yalnız `tno` satırı ayırt edemez.
- `ON DELETE CASCADE`
  - Yazılmazsa, başka tabloda kendisine bağlı satır bulunan bir satırı silmek hata verir. Yazılırsa bağlı satırlar da silinir.
- CHECK kısıtı
  - Kısıta aykırı değer (örneğin `play_time = 14`) eklenmeye çalışılınca veritabanı hata verir ve satırı eklemez.
- Küme işlemlerinde SELECT listelerinin uyumu
  - İki tarafın sütunları uyumlu değilse sorgu hata verir.
- Toplama fonksiyonlarında satır sayısı uyumu
  - Tek değer dönen `count(*)` ile 14 satır dönen `fname` aynı SELECT'te yazılamaz; sonuç tablosunun kaç satır olacağı düşünülmelidir.

## Kısa Tekrar Notları

- Aynı tablo iki kez: `FROM employee e1, employee e2` ve `e1.superssn = e2.ssn`.
- `CONSTRAINT ad PRIMARY KEY (s1, s2)` bileşik anahtar; adsız tanımda ad `tablo_pkey` olur.
- `CONSTRAINT ad FOREIGN KEY (s) REFERENCES tablo (s2) ON DELETE CASCADE`.
- `CONSTRAINT ad CHECK (koşul)`; aykırı ekleme reddedilir.
- `ALTER TABLE t DROP CONSTRAINT ad;` ve `ALTER TABLE t ADD CONSTRAINT ...;`
- `CREATE VIEW ad AS SELECT ...;` sonra `SELECT * FROM ad;`
- `CREATE SEQUENCE ad ...;` ve `nextval('ad')`.
- UNION tekrarsız, UNION ALL tekrarlı, INTERSECT ortak, EXCEPT farktır.
- `NOT EXISTS (SELECT NULL FROM ... WHERE ...)`: alt sorguda ne seçildiği önemsizdir.
- `WHERE dnumber IN (SELECT dno FROM ...)`.
- `count(*)`, `sum`, `avg`, `min`, `max`: tek değer; yanına GROUP BY'sız normal sütun yazılmaz.

## Detaylı Açıklamalar

- Self join örneği. Soru: Elizabeth adında akrabası olan çalışanın yöneticisinin adı ve soyadı. Önce DEPENDENT tablosunda `dependent_name = 'Elizabeth'` olan satırın `essn` değeri bulunur ve EMPLOYEE ile `essn = e1.ssn` üzerinden birleştirilir; bu tek satır çalışanın kendisidir. Yönetici bilgisi aynı satırdaki `superssn` alanındadır ve bu alan yine EMPLOYEE'deki bir `ssn`'i gösterir. Bu yüzden EMPLOYEE bir kez daha (`e2`) eklenir, kartezyen çarpımda `e1.superssn = e2.ssn` olan satır seçilir ve ad soyad `e2`'den yazdırılır:

  ```sql
  SELECT e2.fname, e2.lname
  FROM employee e1, dependent, employee e2
  WHERE dependent_name = 'Elizabeth' AND essn = e1.ssn AND e1.superssn = e2.ssn;
  ```

  Ekranda bir an `SELECT e1.fname, e1.lname` hâli görünür (ekrandan, 00:15:00); bu çalışanın kendisini verir, doğrusu `e2`'dir. Bir öğrencinin sorusu üzerine, departman yöneticisinin (`mgrssn`) çalışanın bağlı olduğu yöneticiden (`superssn`) farklı bir kavram olduğu belirtildi.
- `team_employee` tablosu (ekrandan, 00:25:00): Çalışanlar basketbol takımları kurmuştur. `team (tnumber, tname)` takımları, `team_employee (tno, essn, play_time)` hangi çalışanın hangi takımda ne kadar oynadığını tutar.

  ```sql
  CREATE TABLE team_employee (
      tno numeric(2),
      essn char(9),
      play_time numeric(2),
      CONSTRAINT pk_team_employee PRIMARY KEY (tno, essn),
      CONSTRAINT fk_team FOREIGN KEY (tno) REFERENCES team (tnumber) ON DELETE CASCADE,
      CONSTRAINT fk_emp FOREIGN KEY (essn) REFERENCES employee (ssn) ON DELETE CASCADE,
      CONSTRAINT play_time_ck CHECK (play_time < 13)
  );
  ```

  Kısıtlar: çalışan tek takımda oynamak zorunda değildir, bu yüzden `(tno, essn)` birlikte anahtardır; takım ya da çalışan silinince ilgili satırlar da silinir; bir çalışan bir takımda 12 haftadan uzun oynayamaz (`<= 12` de yazılabilir). Bu tablo yapısı python `sqlite3` ile denendi: CHECK'e aykırı ekleme ve tekrar eden `(tno, essn)` reddedildi, takım silinince bağlı satır da silindi.
- Görünüm örneği: maaşı 20.000 ile 40.000 arasındaki çalışanların adı, soyadı ve maaşı.

  ```sql
  CREATE VIEW maaslar AS
  SELECT fname, lname, salary
  FROM employee
  WHERE salary BETWEEN 20000 AND 40000;

  SELECT * FROM maaslar;
  ```

  `BETWEEN` yerine `salary >= 20000 AND salary <= 40000` da yazılabilir. Bir maaş güncellenince görünüm yeniden sorgulandığında yeni durum görülür.
  <!-- BELİRSİZ: Görünüm örneğinin kodu slaytın küçük önizlemesinden ve altyazıdan alındı; tam kare yok. -->
- Küme işlemleri örneği: OperatingSystems projesinde çalışıp Software departmanında olan çalışanlar (ekrandan, 00:35:00).

  ```sql
  SELECT fname, lname
  FROM project, works_on, employee
  WHERE pname = 'OperatingSystems' AND pnumber = pno AND essn = ssn
  INTERSECT
  SELECT fname, lname
  FROM department, employee
  WHERE dname = 'Software' AND dnumber = dno;
  ```

  Aynı iki sorgu `UNION`, `UNION ALL` ve `EXCEPT` ile de çalıştırıldı. `EXCEPT` üst sorguda olup alt sorguda olmayanları verir.
- NOT EXISTS örneği (ekrandan, 00:40:00): hiçbir departmanın veya hiçbir çalışanın yöneticisi olmayan çalışanlar.

  ```sql
  SELECT fname, lname
  FROM employee e
  WHERE NOT EXISTS (SELECT NULL FROM department WHERE mgrssn = e.ssn)
    AND NOT EXISTS (SELECT NULL FROM employee e2 WHERE e.ssn = e2.superssn);
  ```

  İlk koşul eklenince sonuç 40 satırdan 34 satıra düştü; departman yöneticileri elendi.
- IN örneği: adı John olan çalışanların çalıştığı departmanların adları.

  ```sql
  SELECT dname
  FROM department
  WHERE dnumber IN (SELECT dno FROM employee WHERE fname = 'John');
  ```

  Alt sorgu 5 ve 6 döndürdü; `IN (5, 6)` yazmak da aynı sonucu verdi.
  <!-- BELİRSİZ: IN örneğinin kodu slaytın küçük önizlemesinden ve altyazıdan alındı. -->
- Toplama örneği (ekrandan, 00:45:00): Sales departmanında kaç kişi çalıştığı ve maaşların toplamı, en yükseği, en düşüğü, ortalaması.

  ```sql
  SELECT count(*), sum(salary), max(salary), min(salary), avg(salary),
         sum(salary) / count(*)
  FROM department, employee
  WHERE dname = 'Sales' AND dnumber = dno;
  ```

  Ekrandaki ilk denemede `count(*)` ifadesinden sonra fazladan virgül kaldığı için `syntax error at or near "FROM"` hatası alındı. Düzeltilince `sum(salary) / count(*)` integer bölme yaptığı için `avg`'nin ondalıklı sonucunun yuvarlanmış hâlini verdi. Adı verilmeyen hesaplanmış sütun `?column?` başlığıyla görünür; `AS` ile ad verilebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
