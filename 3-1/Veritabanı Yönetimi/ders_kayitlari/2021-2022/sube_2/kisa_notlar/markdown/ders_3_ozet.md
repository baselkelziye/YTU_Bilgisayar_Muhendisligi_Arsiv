# Ders 3 Çalışma Özeti

## Genel Konular

- Sütun veri tipini değiştirme (`ALTER TABLE ... ALTER COLUMN ... TYPE`)
  - Var olan bir tablodaki sütunun tipi `ALTER TABLE student ALTER COLUMN ad TYPE <yeni tip>;` biçiminde değiştirilir (ekrandan, 00:10:00).
  - Değişiklik yalnız mevcut veriler yeni tipe dönüştürülebiliyorsa (cast edilebiliyorsa) yapılır. `varchar(4)` sütunu `varchar(12)` yapılabildi; tamsayı bir sütun metne çevrilebilir.
  - Metin içeren bir sütunu `int` yapmaya çalışınca PostgreSQL `invalid input syntax for type integer: "Ali"` hatası verdi (ekrandan, 00:10:00).
- Birden fazla tablo üzerinde sorgulama
  - Önceki konularda hep tek tablo ile çalışılmıştı (`SELECT ... FROM ... WHERE`). Bu derste bir sorunun cevabı için birden fazla tablodan bilgi almak gerekir.
  - Örnek: bir çalışanın hangi departmanda çalıştığı `employee` tablosunda yalnız numara (`dno`) olarak durur; departmanın adı `department` tablosundadır. İki tablo `dno = dnumber` eşitliğiyle bağlanır (ekrandan, 00:15:00).
- Kartezyen çarpım
  - `FROM` kısmına virgülle iki tablo yazılırsa iki tablonun kartezyen çarpımı oluşur: birinci tablonun her satırı ikincinin her satırıyla eşleşir.
  - 4 satırlık iki tablo için 16 satır oluşur; üçüncü olarak 5 satırlık bir tablo eklense $4 \cdot 4 \cdot 5 = 80$ satır olur.
  - `WHERE` ile ortak sütunların eşitliği yazılınca yalnız anlamlı (eşleşen) satırlar kalır.
- company_db örnek veritabanı
  - Tablolar: `employee`, `department`, `dept_locations`, `project`, `works_on`, `dependent` (ekrandan, 00:20:00).
  - Veritabanı iki SQL dosyasıyla kurulur: biri tabloları oluşturan şema dosyası (`CREATE TABLE`), diğeri verileri ekleyen veri dosyası (`INSERT INTO`).
- SQL'de yorum satırı
  - Çok satırlı yorum `/* ... */`, tek satırlık yorum `--` ile yazılır.
- company_db üzerinde altı örnek sorgu
  - Tek tablo ile çözülen soru (5 numaralı departmanın çalışanları), iki tablo (Sales departmanının şehirleri; Atlanta'da yaşayanların departmanı), üç tablo (OperatingSystems projesinde çalışanlar; kızı Alice olanların departmanı; maaşı 70.000 üzerinde olanların projeleri).
- Tablo takma adları (alias) ve aynı adlı sütunlar
  - İki tabloda aynı adlı sütun varsa (`dnumber`) hangi tablonun sütunu olduğu `tablo.sütun` biçiminde belirtilir. Uzun tablo adı yerine kısa takma ad verilebilir: `FROM department d, dept_locations dl`.
- `LIKE` ile metin içinde arama ve `DISTINCT` ile tekrarları kaldırma.
- JOIN türleri
  - `WHERE` ile yazılan eşitlik aslında bir iç birleştirmedir (INNER JOIN). Aynı sorgu `FROM A JOIN B ON koşul` ya da `INNER JOIN` ile yazılabilir; sonuç ve hız aynıdır.
  - Ortak sütunun adı iki tabloda da aynıysa `ON a.id = b.id` yerine `USING (id)` yazılabilir.
  - LEFT JOIN, RIGHT JOIN, FULL JOIN ve CROSS JOIN anlatıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Tabloları hangi sütun üzerinden bağladığınız sonucu belirler
  - "OperatingSystems projesinde çalışanlar" sorusunda çoğu kişi `project` ile `employee` tablosunu departman numarası (`dnum = dno`) üzerinden bağlar. Bu yanlıştır: bu sorgu projeyi yürüten departmanda çalışanları getirir. Oysa bir çalışan başka bir departmanda olup yine bu projede çalışıyor olabilir.
  - Doğru çözüm, projede kimin çalıştığını tutan `works_on` tablosunu araya alıp üç tabloyu birleştirmektir (`pnumber = pno` ve `essn = ssn`).
- Metin karşılaştırmasında büyük-küçük harf önemlidir
  - `dname = 'Sales'` yazılmalıdır; `'sales'` yazılırsa kayıt bulunmaz. Veride nasıl yazılıyorsa öyle yazılmalıdır.
- Adres gibi uzun bir metnin içinde şehir aramak için `=` değil `LIKE '%Atlanta%'` kullanılır.
- Bu dersin asıl amacı JOIN sözdizimini ezberlemek değil, örneklerdeki mantığı anlamaktır: hangi bilgi hangi tabloda, tablolar hangi sütunlarla birbirine bağlanıyor.

## Kısa Tekrar Notları

- `FROM A, B` kartezyen çarpımdır; satır sayısı satır sayılarının çarpımıdır.
- `WHERE A.x = B.y` ile yalnız eşleşen satırlar kalır; bu bir INNER JOIN'dir.
- `FROM A JOIN B ON A.x = B.y` ile `FROM A, B WHERE A.x = B.y` aynı sonucu verir.
- Aynı adlı ortak sütun için `USING (sütun)` kullanılabilir.
- LEFT JOIN: soldaki tablonun bütün satırları gelir, sağda karşılığı olmayanların sağ sütunları NULL olur.
- RIGHT JOIN: LEFT JOIN'in simetriği; tabloların yeri değiştirilerek LEFT JOIN ile de yazılabilir.
- FULL JOIN: iki taraftan da eşleşmeyen satırları alır.
- CROSS JOIN: hiç koşul yazılmamış kartezyen çarpımla aynıdır.
- Aynı adlı sütunlarda `tablo.sütun` ya da takma ad kullan: `d.dnumber = dl.dnumber`.
- `LIKE '%metin%'`: `%` herhangi sayıda (sıfır dahil) karakter demektir.
- `SELECT DISTINCT`: tamamen aynı olan sonuç satırlarını tek satıra indirir.
- Üç tabloyu birleştirmek için iki birleştirme koşulu gerekir.

## Detaylı Açıklamalar

- Sütun tipini değiştirme
  - Bir önceki derste sorulan "sütunun veri tipi sonradan değiştirilebilir mi?" sorusunun cevabı olarak `ALTER TABLE student ALTER COLUMN <sütun> TYPE varchar(12);` gösterildi. PostgreSQL var olan değerleri yeni tipe çevirmeye çalışır. Çeviri mümkünse (örneğin daha uzun bir `varchar` ya da sayıdan metne) işlem başarılı olur. Çeviri mümkün değilse (örneğin "Ali" metnini tamsayıya çevirmek) hata verir ve tip değişmez (ekrandan, 00:10:00).
- Kartezyen çarpımdan birleştirmeye
  - Mantığı göstermek için iki küçük tablo kullanıldı: `left_table (left_id, val)` ve `right_table (right_id, val)`, her birinde 1-4 kimlikli dört satır (`left_1` ... `left_4`, `right_1` ... `right_4`). `SELECT * FROM left_table, right_table` 16 satır döndürdü; her sol satır her sağ satırla yan yana geldi (ekrandan, 00:50:00).
  - Kimlik sütunlarının aynı şeyi ifade ettiği varsayılınca `WHERE left_id = right_id` eklendi ve yalnız kimlikleri eşit satırlar kaldı (ekrandan, 00:50:00). Yani `WHERE` koşulu kartezyen çarpım tablosu üzerinde süzme yapar.
- Jared James örneği (ekrandan, 00:15:00)
  - `employee (ssn, fname, lname, dno)` ve `department (dname, dnumber)` tabloları var. Jared James'in `dno` değeri 6'dır, ama 6'nın hangi departman olduğu `department` tablosundadır (Software).
  - Sorgu:

    ```sql
    select dname
    from employee, department
    where dno=dnumber and fname='Jared' and lname='James'
    ```

  - Önce kartezyen çarpım oluşur, `dno = dnumber` ile her çalışanın yanına kendi departmanı gelir, sonra ad-soyad koşuluyla tek satır kalır: Software.
  - Aynı sorgu JOIN ile: `from employee join department on dno = dnumber where fname='Jared' and lname='James'`. İki yazım birebir aynı sonucu ve hızı verir.
  - Benzer bir soruda Research departmanında çalışanların adı ve soyadı istendi: `dno = dnumber and dname = 'Research'`.
- company_db tabloları (ekrandan, 00:20:00)
  - `employee`: fname, minit, lname, ssn, bdate, address, sex, salary, superssn (yöneticinin ssn'i), dno.
  - `department`: dname, dnumber, mgrssn, mgrstartdate.
  - `dept_locations`: dnumber, dlocation (bir departmanın birden çok şehirde ofisi olabilir).
  - `project`: pname, pnumber, plocation, dnum (projeyi yürüten departman).
  - `works_on`: essn, pno, hours (hangi çalışan hangi projede kaç saat çalışıyor).
  - `dependent`: essn, dependent_name, sex, bdate, relationship (çalışanların yakınları).
  - Şema dosyasında `ssn` birincil anahtar, `superssn` `employee(ssn)`'e, `dno` `department(dnumber)`'a başvuran yabancı anahtar olarak tanımlı (ekrandan, 00:45:00).
- Örnek sorgular (sorular ekrandan, 00:25:00)
  - 5 numaralı departmanda çalışanların adı, soyadı: departman numarası `employee` tablosunda olduğu için tek tablo yeter: `SELECT fname, lname FROM employee WHERE dno = 5` (ekrandan, 00:25:00).
  - Sales departmanının ofislerinin bulunduğu şehirler: `SELECT dlocation FROM department d, dept_locations dl WHERE d.dnumber = dl.dnumber and dname = 'Sales'` (ekrandan, 00:30:00). Sonuç beş şehirdir.
  - Atlanta'da yaşayanların adı, soyadı ve departmanı: adres sütunu tam adresi tuttuğu için `address = 'Atlanta'` hiçbir satır döndürmez; `address like '%Atlanta%'` kullanılır (ekrandan, 00:30:00). Departman adı da `SELECT` listesine eklenmelidir.
  - OperatingSystems projesinde çalışanlar: `project`, `works_on`, `employee` üç tablosu `pnumber = pno and essn = ssn` ile bağlanır (ekrandan, 00:40:00).
  - Kızı Alice olanların departmanları: `dependent`, `employee`, `department` tabloları `essn = ssn and dnumber = dno` ile bağlanır; `dependent_name = 'Alice' and relationship = 'Daughter'` koşulu eklenir. Sonuçta iki satır Research geldi; `SELECT DISTINCT dname` ile tek satıra indi (ekrandan, 00:40:00 ve 00:55:00).
  - Maaşı 70.000 üzerinde olanların projeleri: `project`, `works_on`, `employee` birleştirilir, `salary > 70000` koşulu eklenir. <!-- BELİRSİZ: Bu sorgunun tam metni karelerde görünmüyor; yalnız sonucu (beş proje adı) ekranda. -->
- JOIN türleri
  - INNER JOIN yalnız iki tabloda da karşılığı olan satırları getirir.
  - LEFT JOIN soldaki tablonun hepsini alır; sağ tabloda karşılığı olmayan satırların sağ sütunları NULL gelir. RIGHT JOIN bunun tersidir.
  - FULL JOIN iki taraftan da eşleşmeyenleri alır.
  - CROSS JOIN koşulsuz kartezyen çarpımdır; `FROM A, B` ile aynı sonucu verir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
