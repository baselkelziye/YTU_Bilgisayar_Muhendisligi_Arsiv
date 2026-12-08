# Ders 5 Lab Genişletilmiş Notu: Birden Fazla Tablo Üzerinde Sorgular, Eşleme (Join) ve COMPANY Veritabanı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Labın amacı ve tek tablo sorgularının tekrarı
- 2. İki tablo üzerinden sorgu: eşleme mantığı
- 3. Arka planda ne olur: kartezyen çarpım ve WHERE ile süzme
- 4. JOIN sözdizimi ve ikinci iki tablo örneği
- 5. COMPANY DB örnek veritabanı
- 6. Veritabanını pgAdmin'e aktarma
- 7. Lab örnekleri
- 8. JOIN çeşitlerine kısa bakış
- 9. Örnek Sorular

## 1. Labın Amacı ve Tek Tablo Sorgularının Tekrarı

Lablarda sorgular PostgreSQL üzerinde, pgAdmin arayüzü kullanılarak çalıştırılır. Dönem boyunca beklenen temel beceri, veritabanına veriyi kaydetmek ve sonra istenen veriyi sorguyla geri çekmektir. İlerleyen haftalarda sorgular karmaşıklaşacak, çeşitli fonksiyonlar eklenecek. Bir hafta da Java'dan veritabanına nasıl bağlanıldığı ve Java'dan SQL sorgularının nasıl çalıştırıldığı işlenecek.

Bu labın konusu birden fazla tablo üzerinde sorgulamadır. Önceki labda tek tablo üzerinde çalışılmış; tablo oluşturma (`CREATE TABLE`), sütun ekleme, veri girme ve `SELECT` ile kayıtları listeleme görülmüştü.

### 1.1 Tek tablo örneği

Tekrar için üç sütunlu bir öğrenci tablosu (`student`) ele alınır: öğrenci numarası, ad (first name) ve soyad (last name). Tabloda örnek olarak üç kayıt vardır. Soru şudur: adı belirli bir değer olan öğrencilerin öğrenci numaralarını listeleyin.

Sorgu `SELECT ... FROM ... WHERE ...` kalıbıyla yazılır:

- `SELECT`'ten sonra seçilmek istenen sütun yazılır. İstenen öğrenci numarası olduğu için buraya öğrenci numarası sütunu gelir.
- `FROM`'dan sonra işlem yapılan tablonun adı yazılır: `student`.
- `WHERE`'den sonra koşul yazılır: ad sütununun aranan değere eşit olması.

```sql
SELECT student_no
FROM student
WHERE first_name = '<ad>';
```

<!-- BELİRSİZ: Bu tek tablo örneğinin slaytı ekran karelerine düşmedi; sütun adlarının tam yazımı ve örnekteki ad değeri görülemedi (ad altyazıda maskelenmiş). -->

Sorgu çalıştırıldığında veritabanı ilgili tabloda kayıtları sırayla gezer, koşulu sağlayanları bulur ve yalnız istenen sütunu (öğrenci numarasını) ekrana döndürür. `SELECT`'ten sonra belirli bir sütun yerine `*` yazılsaydı koşulu sağlayan iki kaydın bütün sütunları gelirdi.

## 2. İki Tablo Üzerinden Sorgu: Eşleme Mantığı

İstenen bilgiye ulaşmak için bir tablodan diğerine geçmek gerektiğinde ne yapılacağı küçük bir örnekle gösterilir. İki tablo vardır (ekrandan, 00:10:00):

- `employee` (çalışan): `ssn` (çalışana ait kimlik numarası, bir sigorta numarası gibi), `fname` (ad), `lname` (soyad), `dno` (çalıştığı departmanın numarası).
- `department` (departman): `dname` (departman adı), `dnumber` (departman numarası).

Slayttaki örnek kayıtlar:

| ssn | fname | lname | dno |
|---|---|---|---|
| 3334 | Franklin | Wong | 5 |
| 9876 | Jennifer | Wallace | 4 |
| 1110 | Jared | James | 6 |

| dname | dnumber |
|---|---|
| Headquarters | 1 |
| Administration | 4 |
| Research | 5 |
| Software | 6 |
| Hardware | 7 |
| Sales | 8 |

Soru: adı ve soyadı verilen bir çalışanın (Jared James) çalıştığı departmanın adı nedir?

Mantık şöyledir: çalışan tablosunda bu kişi bulunur. Bu satırda departmanla ilgili yalnız numara vardır, departmanın adı yoktur. Numara alınır (6), departman tablosuna gidilir ve 6 numaralı departmanın adına bakılır: Software. Cevap Software'dir.

SQL'de aynı mantık şöyle kurulur. `FROM`'dan sonra iki tablonun adı virgülle yazılır, çünkü sonuca ulaşmak için ikisi de gerekir. Yazma sırasının önemi yoktur; `department, employee` da yazılabilir. `SELECT`'e istenen sütun, yani departman adı `dname` yazılır. `WHERE`'e iki koşul girer: kişinin adının ve soyadının verilen değerler olması, ve çalışan tablosundaki `dno` ile departman tablosundaki `dnumber`'ın eşit olması.

```sql
SELECT dname
FROM employee, department
WHERE dno = dnumber AND fname = 'Jared' AND lname = 'James';
```

Sonuç olarak ekrana Software döner.

**Soru:** FROM'da tabloların sırası önemli değilse, WHERE'deki koşulların sırası da (önce ad koşulu, sonra eşleme ya da tersi) fark etmez mi?
**Cevap:** Fark etmez. `lname = 'James' AND fname = 'Jared' AND dno = dnumber` diye de yazılabilir; koşulların hepsi uygulanır, sonuç değişmez.

Bu tablodan tabloya geçerken ilgili sütunları eşleme işi bundan sonra sürekli kullanılacaktır; doğru kayıt üzerinden ilerlemek için gereklidir. SQL kaynaklarında bu işlemin adı **join** (birleştirme) işlemidir.

## 3. Arka Planda Ne Olur: Kartezyen Çarpım ve WHERE ile Süzme

`FROM employee, department` yazıldığında sorgu işleyicisi arka planda çalışan tablosundaki her kaydı departman tablosundaki her kayıtla yan yana getirir. Slaytta bu adım "1. Adım: tabloları seçme" başlığıyla `select * from employee, department` sorgusunun çıktısı olarak gösterildi (ekrandan, 00:15:00): 3 çalışan × 6 departman = 18 satır; her satırda `ssn, fname, lname, dno, dname, dnumber` sütunları vardır. İlk satırlar Franklin–Headquarters, Jennifer–Headquarters, Jared–Headquarters, sonra aynı üç çalışan Administration ile, Research ile... diye sürer. Örneğin ilk çalışan (Franklin) için önce departman tablosunun ilk kaydı, sonra ikinci kaydı, sonra üçüncü kaydı eşleştirilir; aynı işlem her çalışan için yapılır ve büyük bir tablo elde edilir. Bu tablo gerçekten oluşturulmaz, yalnız sorgu için böyle bir birleşim kurulur.

Bu büyük tabloda anlamsız satırlar da vardır. Departman numarası 5 olan bir çalışan, numarası 1 olan Headquarters departmanının satırıyla da eşleşmiştir; bu satırın kişiyle bir ilgisi yoktur. İstenen, çalışandaki departman numarasıyla departman tablosundaki numaranın aynı olduğu satırlardır, çünkü bu iki sütun aynı şeyi gösterir. Bu yüzden ikinci adım olarak `WHERE`'e `dno = dnumber` koşulu yazılır. Örneğin `dno`'su 4 olan bir çalışan (Jennifer) için `dnumber`'ı 4 olan satır doğru eşleşmedir ve alınır; diğer satırlar alınmaz.

Eşleme koşulundan sonra diğer koşullar uygulanır (adın Jared, soyadın James olması). Kalan satırdan da yalnız `SELECT`'te istenen sütun, yani departman adı döndürülür.

> **Hocanın vurgusu:** Tablodan tabloya geçerken aynı şeyi gösteren sütunlar WHERE'de mutlaka eşlenmelidir; yoksa anlamsız eşleşmeler sonuca girer.

### 3.1 Üç tablo eşlemesiz yazılırsa

**Soru:** `FROM employee, department, project` yazılıp hiçbir eşleme koşulu verilmezse ne olur?
**Cevap:** Üç tablonun her satırı birbiriyle eşlenir. Çalışan tablosunun ilk satırı, departman tablosunun ilk satırı ve proje tablosunun ilk satırı yan yana gelir; sonra aynı çalışan ve departman satırının yanına projenin ikinci satırı gelir, böyle devam eder. Bu bir kartezyen çarpımdır: sonuç tablosunun satır sayısı, çalışan satır sayısı × departman satır sayısı × proje satır sayısı kadardır. Ortak alanlar üzerinden eşleme isteniyorsa bu, `WHERE` koşulunda belirtilir.

> **Ek bilgi (derste anlatılmadı):** Satır sayısı çarpımla büyüdüğü için eşleme koşulu unutulmuş bir çok tablolu sorgu büyük tablolarda çok uzun süren ve anlamsız sonuç üreten bir sorguya dönüşür. Veritabanı sistemleri sorguyu fiilen bu sırayla çalıştırmak zorunda değildir; sorgu iyileştirici aynı sonucu daha verimli yollarla üretebilir. Derste anlatılan çarpım-sonra-süzme modeli sonucun mantığını anlamak içindir.

## 4. JOIN Sözdizimi ve İkinci İki Tablo Örneği

Aynı sorgu `JOIN` komutuyla da yazılabilir. `SELECT` kısmı aynıdır. `FROM employee`'den sonra hangi tablonun hangi koşulla birleştirileceği yazılır: `JOIN department ON dno = dnumber`. Diğer koşullar `WHERE`'de kalır.

```sql
SELECT dname
FROM employee JOIN department ON dno = dnumber
WHERE fname = 'Jared' AND lname = 'James';
```

Lab örneklerinde `JOIN` yazılmayacaktır; eşleme koşulu doğrudan `WHERE`'e konacak, böylece kod kalabalığı azalacaktır. JOIN yazımı, aynı işi yapan bir seçenek olarak bilinmelidir.

### 4.1 Research departmanında çalışanlar

Soru: Research departmanında çalışan kişilerin adları ve soyadları. Departman adı departman tablosunda, kişilerin adları çalışan tablosundadır. Önce Research'ün numarasına (5) gidilir, sonra çalışan tablosunda `dno`'su 5 olan bütün kayıtlar bulunur. Slayttaki örnek tabloda her departmandan birer kayıt olduğu için çıktı yalnız Franklin Wong'dur (ekrandan, 00:20:00); gerçekte numarası 5 olan kaç çalışan varsa hepsi gelir. İstenen yalnız ad ve soyad olduğu için `SELECT`'e `fname, lname` yazılır.

```sql
SELECT fname, lname
FROM employee, department
WHERE dno = dnumber AND dname = 'Research';
```

Sorgu slayttan alınmıştır (ekrandan, 00:20:00).

## 5. COMPANY DB Örnek Veritabanı

Bundan sonraki lablarda COMPANY DB adlı örnek bir şirket veritabanı kullanılacaktır. Sabit bir veritabanı üzerinde çalışmak, hangi tabloda hangi sütunun olduğunu öğrenmeyi ve örnekleri izlemeyi kolaylaştırır. Veritabanının şema ve veri dosyaları ile tabloları gösteren bir PDF paylaşılmıştır; PDF'in çıktısını alıp lab sırasında önde tutmak örnekleri izlemeyi kolaylaştırır. Veritabanında 6 tablo vardır. Aşağıdaki sütun adları ve tipler tablo PDF'inden ve pgAdmin'deki sütun listesinden alınmıştır (ekrandan, 00:25:00 ve 00:35:00).

### 5.1 employee

Çalışanların bilgilerini tutar ve en sık kullanılacak tablodur. Sütunları: `fname` (ad, VARCHAR(15)), `minit` (tek karakter, VARCHAR(1); büyük olasılıkla ikinci adın baş harfi), `lname` (soyad, VARCHAR(15)), `ssn` (çalışanın kimlik numarası, CHAR(9); sık kullanılacak), `bdate` (doğum tarihi, DATE), `address` (adres, VARCHAR(50)), `sex` (cinsiyet, CHAR(1)), `salary` (maaş, NUMERIC), `superssn` (çalışanın bağlı olduğu yöneticinin kimlik numarası, CHAR(9)) ve `dno` (departman numarası, NUMERIC). Adres sütunu "638 Voss, Houston, TX" biçiminde cadde, şehir ve eyalet içerir (ekrandan, 00:35:00).

### 5.2 department

Departman adı (`dname`, VARCHAR(25)), departman numarası (`dnumber`, NUMERIC), departman yöneticisinin kimlik numarası (`mgrssn`, CHAR(9)) ve yöneticinin işe başlama tarihi (`mgrstartdate`, DATE) tutulur. Altı departman vardır: Headquarters (1), Administration (4), Research (5), Software (6), Hardware (7), Sales (8). Tablo şemasının altında veri tipleri de yazar: numerik tip tam sayı değerleri tutar, gerektiğinde ondalıklı sayıları da tutabilir; tarih sütunları `date` tipindedir. PDF'te tablonun bütün kayıtları gösterilmiştir; bir tablonun altında üç nokta varsa kayıtlarının devamı var demektir.

### 5.3 dept_locations

Hangi departmanın hangi şehirlerde ofisi olduğunu tutar. Sütunları `dnumber` ve `dlocation`'dır. Örneğin 8 numaralı departmanın birçok şehirde ofisi vardır ve hepsi ayrı satırlarda listelenir: Chicago, Dallas, Miami, Philadelphia, Seattle.

### 5.4 project

Şirkette yürütülen projeleri tutar: proje adı (`pname`), proje numarası (`pnumber`), projenin yürütüldüğü şehir (`plocation`) ve projenin bağlı olduğu departmanın numarası (`dnum`). Örneğin `OperatingSystems` projesinin numarası 61, şehri Jacksonville, departmanı 6'dır; 6 numaralı departmana bağlı diğer projeler DatabaseSystems (62) ve Middleware (63)'tür. `dno`, `dnumber` ve `dnum` sütunlarının hepsi departman numarasını gösterir.

### 5.5 dependent

Çalışanların akraba bilgilerini tutar: çalışanın kimlik numarası (`essn`), akrabanın adı (`dependent_name`), cinsiyeti (`sex`), doğum tarihi (`bdate`) ve akrabalık derecesi (`relationship`; oğul, kız, eş).

### 5.6 works_on

Bir ilişki tablosu olarak görülebilir. Çalışanın kimlik numarası (`essn`), proje numarası (`pno`) ve çalışılan saati (`hours`) tutar; "şu numaralı çalışan şu numaralı projede çalışmış" bilgisini verir. Çalışan tablosunda yalnız kişisel bilgiler vardır; kişinin hangi projede kaç saat çalıştığı, projenin adı ve bağlı olduğu departman orada yoktur. Bilgiler ayrı tablolarda tutularak bilgi karmaşasının önüne geçilir. Bir çalışanın hangi projede çalıştığını öğrenmek için `works_on`'a gelinir, kimlik numarasıyla proje numarası alınır, sonra `project` tablosunda o projenin adı, şehri ve departmanı bulunur.

**Soru:** Aynı şeyi gösteren sütunların farklı tablolarda farklı adlandırılması (`dnumber`, `dnum`) bir sorun çıkarır mı; aynı ya da farklı adlandırmak zorunlu mu?
**Cevap:** Hoca bunun örnekler sırasında gösterileceğini söyledi. Örnek 2'de aynı adlı sütunların nasıl ayırt edildiği (takma ad), Örnek 3'te farklı adlı sütunlarda tablo adına gerek olmadığı görüldü.

## 6. Veritabanını pgAdmin'e Aktarma

pgAdmin'de sunucu bağlantısı kurulduktan sonra Databases üzerinde sağ tıklanarak yeni bir veritabanı oluşturulur; adı serbesttir (ekranda `company_db`). Veritabanı seçilip Query Tool açılır; SQL komutlarının yazılacağı sayfa gelir.

Tablolar ve veriler elle yazılmaz, çünkü 6 tablo ve çok sayıda kayıt vardır. Query Tool'daki dosya simgesiyle hazır SQL dosyaları açılır. Paylaşılan zip dosyasında iki SQL dosyası ve tabloları gösteren PDF vardır:

- **Şema dosyası:** Veritabanının tablolarıyla ilgili genel bilgileri içerir, yani `CREATE TABLE` komutlarını; tablolar, sütunları ve tipleri tanımlanır.
- **Veri dosyası:** Tablolara kayıt ekleyen `INSERT` komutlarını içerir.

Önce şema dosyası açılır. Dosyanın başında `DROP TABLE` satırları vardır ama başlarına iki çizgi (`--`) konduğu için okunmazlar. Bu satırların amacı, aynı adlı bir tablo önceden varsa onu silip yeniden oluşturmaktır; veritabanı boş olduğu için burada gerek yoktur. Çizgiler silinirse satırlar da çalışır. Şemadaki birincil ve yabancı anahtar tanımları sonraki labda ayrıntılı işlenecektir. Execute ile çalıştırılınca tablolar oluşur ve Schemas altında Tables'ta 6 tablo görünür, ama içleri boştur. Sonra aynı yolla veri dosyası açılıp çalıştırılır; kayıtlar tablolara eklenir. Kontrol için `SELECT * FROM employee;` çalıştırılınca bütün kayıtlar listelenir.

> **Ek bilgi (derste anlatılmadı):** Şema dosyasının veri dosyasından önce çalıştırılması zorunludur, çünkü `INSERT` komutları var olan tablolara kayıt ekler. Tablolar arasında yabancı anahtar kısıtları tanımlıysa veri ekleme sırası da önemli olabilir; başvurulan tablodaki kayıt önce eklenmelidir.

## 7. Lab Örnekleri

Derste altı örnek çözüldü. Her birinde önce sorunun hangi tablolara ihtiyaç duyduğu, hangi sütunlar üzerinden geçileceği düşünüldü, sonra `SELECT ... FROM ... WHERE ...` iskeleti yazılıp sırayla dolduruldu.

### 7.1 Örnek 1: 5 numaralı departmanda çalışanlar

Soru: 5 numaralı departmanda çalışan işçilerin adı ve soyadı. Ad ve soyad `employee` tablosundadır ve bu tabloda departman numarası da vardır; başka tabloya gerek yoktur.

```sql
SELECT fname, lname
FROM employee
WHERE dno = 5;
```

Sonuç dört kişidir: Franklin Wong, John Smith, Ramesh Narayan, Joyce English (ekrandan, 00:40:00). `SELECT`'e `dno` eklenince hepsinin departman numarasının 5 olduğu görüldü.

### 7.2 Örnek 2: Sales departmanının ofislerinin bulunduğu şehirler

Soru: Sales departmanının hangi şehirlerde ofisi var? Departman adı `department` tablosunda, şehirler `dept_locations` tablosundadır. Departmanın numarası alınıp `dept_locations`'ta aranır; eşleme sütunu iki tabloda da `dnumber`'dır.

İki tabloda sütunun adı aynı olduğu için yalnız `dnumber = dnumber` yazmak sorgu işleyicisi için belirsizdir. Hangi tablonun sütunu olduğu belirtilmelidir: `department.dnumber = dept_locations.dnumber`. Tablo adını her seferinde uzun uzun yazmak yerine `FROM`'da tablolara kısa ad (takma ad) verilir: `department d`, `dept_locations dl`. Bundan sonra `d` departman tablosunu, `dl` departman konumları tablosunu gösterir. İkinci koşul departman adının Sales olmasıdır. İstenen şehir, yani `dlocation` sütunudur.

```sql
SELECT dlocation
FROM department d, dept_locations dl
WHERE d.dnumber = dl.dnumber AND d.dname = 'Sales';
```

Sales'in numarası 8'dir. Tabloda 8 numaralı departmanın beş şehri vardır (Chicago, Dallas, Miami, Philadelphia, Seattle; ekrandan, 00:45:00) ve sonuçta bu beş şehir listelendi. Bu örneğin yeni kazanımı takma addır: aynı adlı alanlar eşlenirken hangi alanın hangi tabloya ait olduğu kısaca belirtilir.

### 7.3 Örnek 3: Atlanta'da yaşayan çalışanlar ve departmanları

Soru: Atlanta şehrinde yaşayan kişilerin adı, soyadı ve çalıştığı departmanın adı. Kişinin yaşadığı yer `employee` tablosunun `address` sütunundadır. Adres sütununda yalnız şehir değil, cadde, numara, eyalet gibi başka bilgiler de vardır. Bu yüzden `address = 'Atlanta'` koşulu hiçbir kaydı getirmez; istenen, içinde "Atlanta" geçen kayıtlardır. Önceki labda "adında R harfi geçen kişiler" örneğinde görülen `LIKE` yapısı kullanılır: aranan kelime iki yüzde işaretinin arasına yazılır.

Departman adı için `department` tablosuna gidilir; eşleme `dno = dnumber` ile yapılır. Burada iki sütunun adı farklı olduğu için tablo adı yazmaya gerek yoktur. `SELECT`'e `fname, lname` ile birlikte `dname` de eklenir.

```sql
SELECT fname, lname, dname
FROM employee, department
WHERE address LIKE '%Atlanta%' AND dno = dnumber;
```

Sonuçta Atlanta'da yaşayanların adı, soyadı ve departman adı listelendi.

### 7.4 Örnek 4: Operating System projesinde çalışanlar

Soru: Operating System projesinde çalışanların adı ve soyadı. Ad ve soyad `employee`'de, proje adı `project`'tedir. Bu iki tablo arasında doğrudan geçiş yoktur.

Yanlış yol şudur: projenin bağlı olduğu departman 6'dır; `project.dnum` ile `employee.dno` eşlenir. Bu sorgu projenin bağlı olduğu departmanda çalışanları bulur, projede çalışanları değil. Bir projede başka departmanlardan kişiler de çalışabilir.

> **Hocanın vurgusu:** Sütun adları aynı ya da benzer diye ezbere eşleme yapılmaz; sorgu, sorunun istediği anlama uygun olmalıdır. Bu hata önceki yıllarda çok yapılmıştı.

Doğru yol şudur: proje adından projenin numarası (`pnumber`, 61) alınır. Bu numara `works_on` tablosunda aranır; orada kişilerin kimlik numaraları ve çalıştıkları projeler vardır. 61 numaralı projede çalışanların `essn` değerleri alınır ve `employee.ssn` ile eşlenir. Böylece kişinin bütün bilgilerine ulaşılır. Eşlemeler: `project` ile `works_on` arasında `pnumber = pno`, `works_on` ile `employee` arasında `essn = ssn`. Ek koşul proje adının Operating System olmasıdır.

```sql
SELECT fname, lname
FROM project, works_on, employee
WHERE pnumber = pno AND essn = ssn AND pname = 'OperatingSystems';
```

Sorgu ekrandaki örnek dosyasından alınmıştır (ekrandan, 00:55:00). Proje adı veritabanında bitişik yazılır: `OperatingSystems`.

Sorgu bu projede çalışanların adlarını ve soyadlarını getirdi. `SELECT`'e `dno` eklenince bir kısmının 6 numaralı departmanda (projenin bağlı olduğu departman), bir kısmının başka departmanlarda çalıştığı görüldü; bu, yanlış yolun neden yanlış sonuç vereceğini doğrular.

Aynı sorgu JOIN ile de yazıldı (ekrandan, 00:55:00). İlk denemede `essn` yerine yanlışlıkla `ess` yazıldığı için PostgreSQL `column "ess" does not exist` hatası verdi; sütun adı düzeltilince sorgu çalıştı. `FROM project`'ten başlanır, `works_on` `pnumber = pno` üzerinden, ardından `employee` `essn = ssn` üzerinden birleştirilir; proje adı koşulu `WHERE`'de kalır. Sonuç aynıdır.

```sql
SELECT fname, lname, dno
FROM project
  JOIN works_on ON pnumber = pno
  JOIN employee ON essn = ssn
WHERE pname = 'OperatingSystems';
```

### 7.5 Örnek 5: Kızının adı Alice olan çalışanların departmanı

Soru: Kızının adı Alice olan çalışanların çalıştığı departmanın adı. Önce `dependent` tablosunda akraba adı Alice olan kayıtlar bulunur. Yalnız ada bakmak yetmez: soru eşi değil kızı Alice olanı sorduğu için akrabalık derecesi de koşula girer. Bu kayıtlardaki `essn` ile `employee`'ye gidilir (`essn = ssn`), oradan `dno` ile `department`'a geçilir (`dno = dnumber`) ve departman adı alınır. Yol: `dependent → employee → department`.

```sql
SELECT dname
FROM dependent, employee, department
WHERE essn = ssn AND dno = dnumber
  AND dependent_name = 'Alice' AND relationship = 'Daughter';
```

Sonuçta iki satır geldi, ikisi de Research (ekrandan, 01:05:00). `SELECT`'e ad sütunları eklenince bunların iki farklı çalışana ait olduğu, ikisinin de Research'te çalıştığı görüldü.

Tekrarlı sonuçların yalnız bir kez görünmesi isteniyorsa `SELECT`'ten sonra `DISTINCT` yazılır. Böylece alt alta "Research, Research, Software, Software" gibi tekrarlar yerine her değer bir kez döner.

```sql
SELECT DISTINCT dname
FROM dependent, employee, department
WHERE essn = ssn AND dno = dnumber
  AND dependent_name = 'Alice' AND relationship = 'Daughter';
```

Bu sorgu ekrandaki örnek dosyasında `-- örnek-5` açıklamasıyla yer alır (ekrandan, 01:05:00).

### 7.6 Örnek 6: Maaşı 70.000'in üzerinde olanların projeleri

Soru: Maaşı 70.000'in üzerinde olan çalışanların çalıştığı projelerin adı. Maaş `employee`'dedir. Proje adına çalışan tablosundan doğrudan gidilemez; `works_on` kullanılır. Önce maaş koşulunu sağlayan kişiler bulunur, `ssn`'leri `works_on`'daki `essn` ile eşlenir, buradaki proje numarası (`pno`) ile `project` tablosuna (`pnumber`) geçilip proje adı alınır. Üç tablo gerekir.

```sql
SELECT pname
FROM employee, works_on, project
WHERE ssn = essn AND pno = pnumber AND salary > 70000;
```

Sonuç beş proje adıdır: OperatingSystems, DatabaseSystems, Middleware, InkjetPrinters, LaserPrinters (ekrandan, 01:10:00).

Büyüktür ve küçüktür operatörleri önceki labda da görülmüştü. İki değer arasındaki maaşlar istenseydi `salary > a AND salary < b` biçiminde ikinci bir koşul eklenirdi.

Hoca, bu örneklerin ilk anda karışık gelebileceğini, hangi tabloda hangi sütunun olduğu öğrenildikçe ve pratik yapıldıkça sorgu yazmanın hızlanacağını söyledi. Ayrıca SQL'in PostgreSQL, Oracle gibi farklı veritabanı sistemlerinde ortak olduğunu, bir kez öğrenilince hepsinde kullanılabileceğini belirtti.

> **Ek bilgi (derste anlatılmadı):** SQL'in temel `SELECT ... FROM ... WHERE` yapısı ve JOIN'ler standarttır ve bütün büyük sistemlerde aynıdır. Ancak veri tipleri, bazı fonksiyonlar ve satır sınırlama gibi ayrıntılarda sistemler arasında küçük lehçe farkları bulunur.

## 8. JOIN Çeşitlerine Kısa Bakış

Örnek 4'ten sonra JOIN çeşitlerinden genel kültür olarak söz edildi. `JOIN` ile `INNER JOIN` aynı şeyi yapar: iki tablonun belirtilen ortak alanlar üzerinden kesişimini, yani eşleşen kayıtlarını getirir. Diğer çeşitler LEFT, RIGHT ve FULL OUTER JOIN'dir; bunlarda eşleşmeyen kayıtlar da sonuca girebilir, hatta alakasız kayıtlar boş (NULL) değerlerle eşleştirilebilir.

Farkı göstermek için küçük bir örnek hazırlanmıştı. Çalışan tablosunda dört kayıt vardır: ilk üçü labın başında slaytta gösterilen kayıtlar, dördüncüsü sonradan eklenmiş, departman tablosunda karşılığı olmayan bir departman numarasına sahip bir kayıttır. Departman tablosunda da birkaç kayıt vardır. `employee JOIN department ON dno = dnumber` çalıştırılınca dördüncü kayıt sonuca gelmedi, çünkü departman tablosunda eşleniği yoktu; JOIN yalnız eşleşenleri, yani kesişimi alır. FULL OUTER JOIN ile ise iki tablonun bütün kayıtları, eşleşmeyenler de dahil, sonuca geldi.

Ekranda ayrıca RIGHT JOIN çalıştırıldı (ekrandan, 01:00:00):

```sql
SELECT *
FROM employee
RIGHT JOIN department ON dno = dnumber;
```

Bu örnekteki departman tablosunda dört kayıt vardır. Çıktıda departman tablosunun dört kaydının hepsi geldi: Headquarters satırında çalışan sütunları (`ssn`, `fname`, `lname`, `dno`) `[null]`, Administration–Jennifer Wallace, Research–Franklin Wong, Software–Jared James. Departmanı karşılıksız olan dördüncü çalışan gelmedi.

Derste söylenen tanımlar şöyleydi: FULL OUTER JOIN birleşimi alır; INNER JOIN yalnız kesişimi alır.

> **Ders sonrası not:** Derste RIGHT JOIN için "ilk kümenin tamamını ve ikinci kümenin kesişimini", LEFT JOIN için "birinci tablonun kesişimini ve ikinci tablonun tamamını" alır denildi; doğrusu tersidir. LEFT JOIN soldaki (FROM'da ilk yazılan) tablonun bütün kayıtlarını getirir ve sağ tabloda eşleşmesi olmayan satırların sağ sütunlarını NULL bırakır. RIGHT JOIN sağdaki (ikinci) tablonun bütün kayıtlarını getirir. Derste ekranda çalıştırılan RIGHT JOIN çıktısı da bunu doğrular: sağdaki `department` tablosunun bütün kayıtları gelmiştir.

Hoca bu konuya bu labda ayrıntılı girilmeyeceğini, örneklerde JOIN yazılmayacağını ve eşlemenin `WHERE` koşuluyla yapılacağını belirtti.

## 9. Örnek Sorular

**Soru 1** (derste sözlü, 00:10:04): Çalışan ve departman tablolarına göre Jared James'in çalıştığı departmanın adını bulan sorguyu yazınız.

> **Çözüm:** `SELECT dname FROM employee, department WHERE dno = dnumber AND fname = 'Jared' AND lname = 'James';` Sonuç: Software (tablo ekrandan, 00:10:00).

**Soru 2** (ekrandan, 00:20:00): Research departmanında çalışan kişilerin adlarını ve soyadlarını bulan sorguyu yazınız.

> **Çözüm:** `SELECT fname, lname FROM employee, department WHERE dno = dnumber AND dname = 'Research';` Slayttaki örnek tabloda sonuç: Franklin Wong.

**Soru 3** (ekrandan, 00:35:00): 5 numaralı departmanda çalışan işçilerin adlarını ve soyadlarını listeleyiniz.

> **Çözüm:** `SELECT fname, lname FROM employee WHERE dno = 5;` Sonuç: Franklin Wong, John Smith, Ramesh Narayan, Joyce English.

**Soru 4** (derste sözlü, 00:36:29): Sales departmanının hangi şehirlerde ofisi vardır?

> **Çözüm:** `SELECT dlocation FROM department d, dept_locations dl WHERE d.dnumber = dl.dnumber AND d.dname = 'Sales';` Sonuç: Chicago, Dallas, Miami, Philadelphia, Seattle.

**Soru 5** (derste sözlü, 00:42:03): Atlanta şehrinde yaşayan kişilerin adını, soyadını ve çalıştığı departmanın adını bulunuz.

> **Çözüm:** `SELECT fname, lname, dname FROM employee, department WHERE address LIKE '%Atlanta%' AND dno = dnumber;`

**Soru 6** (derste sözlü, 00:48:41): Operating System projesinde çalışanların adlarını ve soyadlarını bulunuz.

> **Çözüm:** `SELECT fname, lname FROM project, works_on, employee WHERE pnumber = pno AND essn = ssn AND pname = 'OperatingSystems';` Projenin bağlı olduğu departman üzerinden (`dnum = dno`) eşleme yapmak yanlıştır.

**Soru 7** (ekrandan, 01:05:00): Kızının adı Alice olan çalışanların çalıştığı departmanların adlarını bulunuz.

> **Çözüm:** `SELECT DISTINCT dname FROM dependent, employee, department WHERE essn = ssn AND dno = dnumber AND dependent_name = 'Alice' AND relationship = 'Daughter';` Sonuç: Research (DISTINCT olmadan iki kez).

**Soru 8** (ekrandan, 01:10:00): Maaşı 70.000'in üzerinde olan çalışanların çalıştığı projelerin adlarını bulunuz.

> **Çözüm:** `SELECT pname FROM employee, works_on, project WHERE ssn = essn AND pno = pnumber AND salary > 70000;` Sonuç: OperatingSystems, DatabaseSystems, Middleware, InkjetPrinters, LaserPrinters.

**Soru 9** (derste sözlü, 00:46:10): `FROM employee, department, project` yazılıp eşleme koşulu verilmezse sonuç tablosu kaç satır olur?

> **Çözüm:** Kartezyen çarpım oluşur; satır sayısı üç tablonun satır sayılarının çarpımıdır.

## Dersin Toparlaması

Bu labda tek tablo sorgularından birden fazla tablo üzerinde sorgulamaya geçildi. Temel fikir, istenen bilginin ve verilen bilginin hangi tablolarda olduğunu bulmak ve aradaki tablolar üzerinden aynı şeyi gösteren sütunları `WHERE`'de eşleyerek ilerlemektir. `FROM`'da virgülle yazılan tablolar arka planda kartezyen çarpım oluşturur; eşleme koşulu bu çarpımı anlamlı satırlara indirir. Aynı iş `JOIN ... ON` ile de yapılabilir, ancak lablarda `WHERE` yazımı kullanılacaktır. Aynı adlı sütunlarda takma ad, metin içinde aramada `LIKE '%...%'`, tekrarlı sonuçlarda `DISTINCT` kullanıldı.

Bundan sonraki lablarda bütün örnekler COMPANY DB'nin altı tablosu (`employee`, `department`, `dept_locations`, `project`, `works_on`, `dependent`) üzerinden yapılacaktır. Şema dosyasındaki birincil ve yabancı anahtar tanımları sonraki labda ayrıntılı işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
