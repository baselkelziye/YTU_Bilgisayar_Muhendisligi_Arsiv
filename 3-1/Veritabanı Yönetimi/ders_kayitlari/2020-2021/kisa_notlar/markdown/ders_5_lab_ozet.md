# Ders 5 Lab Çalışma Özeti: Birden Fazla Tablo Üzerinde Sorgular, Eşleme (Join) ve COMPANY Veritabanı

## Genel Konular

- Tek tablo sorgularının tekrarı
  - `SELECT <sütunlar> FROM <tablo> WHERE <koşul>` kalıbı: SELECT'ten sonra istenen sütunlar, FROM'dan sonra tablo adı, WHERE'den sonra koşul yazılır.
  - SELECT'ten sonra `*` yazılırsa koşulu sağlayan kayıtların bütün sütunları döner; belirli bir sütun yazılırsa yalnız o sütun döner.
- Birden fazla tablo üzerinde sorgulama
  - İstenen bilgi tek tabloda yoksa (ör. çalışanın adı `employee` tablosunda, çalıştığı departmanın adı `department` tablosunda) FROM'dan sonra iki tablonun adı virgülle yazılır.
  - Tabloların FROM'daki yazılma sırası sonucu değiştirmez.
  - WHERE'de iki tablonun aynı şeyi gösteren sütunları eşitlenir: `dno = dnumber`.
- Arka planda ne olur: kartezyen çarpım ve filtreleme
  - `FROM employee, department` yazıldığında bir tablodaki her kayıt diğer tablodaki her kayıtla yan yana getirilir. Bu birleşik tablo gerçekten oluşturulmaz, yalnız sorgu için kurulur.
  - Bu büyük tabloda anlamsız eşleşmeler de vardır (5 numaralı departmanda çalışan bir kişinin 1 numaralı departman satırıyla eşleşmesi gibi).
  - WHERE'deki `dno = dnumber` koşulu yalnız doğru eşleşmeleri bırakır; diğer koşullar (ad, soyad vb.) sonra uygulanır.
  - Üç tablo koşulsuz yazılırsa sonuç tablosunun satır sayısı üç tablonun satır sayılarının çarpımı olur.
- JOIN sözdizimi
  - Aynı sorgu `FROM employee JOIN department ON dno = dnumber WHERE ...` biçiminde de yazılabilir. Lab örneklerinde JOIN yazılmayacak, eşleme koşulu WHERE'e konacak.
  - JOIN çeşitleri kısaca anıldı: INNER JOIN (JOIN ile aynı, yalnız eşleşen kayıtlar), LEFT, RIGHT ve FULL OUTER JOIN.
- COMPANY DB örnek veritabanı
  - 6 tablo: `employee`, `department`, `dept_locations`, `project`, `works_on`, `dependent`.
  - `employee`: ad, ikinci adın baş harfi, soyad, `ssn` (kimlik/sigorta numarası), doğum tarihi, adres, cinsiyet, maaş, `superssn` (yöneticinin kimlik numarası), `dno` (departman numarası).
  - `department`: departman adı (`dname`), `dnumber`, yöneticinin kimlik numarası (`mgrssn`) ve yöneticinin işe başlama tarihi.
  - `dept_locations`: hangi departmanın hangi şehirlerde ofisi olduğu.
  - `project`: proje adı, `pnumber`, projenin yürütüldüğü şehir, bağlı olduğu departman (`dnum`).
  - `works_on`: `essn` (çalışan kimlik numarası), `pno` (proje numarası) ve çalışılan saat; çalışan ile proje arasında bir ilişki tablosudur.
  - `dependent`: çalışanın `essn`'i, akrabanın adı, cinsiyeti, doğum tarihi ve akrabalık derecesi (oğul, kız, eş).
  - `dno`, `dnumber`, `dnum` sütunlarının hepsi departman numarasını gösterir.
- Veritabanını pgAdmin'e aktarma
  - Yeni bir veritabanı (derste `company_db`) oluşturulur, Query Tool açılır, dosya simgesiyle önce şema (`CREATE TABLE` komutları), sonra veri (`INSERT` komutları) SQL dosyası açılıp çalıştırılır.
  - Şema dosyasının başındaki `DROP TABLE` satırları `--` ile yorum satırı yapılmıştır; boş veritabanında gerek olmadığı için çalıştırılmaz.
- Takma ad (alias) ve aynı adlı sütunlar
  - İki tabloda aynı adlı sütun varsa (ör. `department.dnumber` ve `dept_locations.dnumber`) tablo adı belirtilmelidir.
  - `FROM department d, dept_locations dl` yazılarak tablolara kısa ad verilir; sonra `d.dnumber = dl.dnumber` yazılır.
  - Sütun adları farklıysa (`dno` ve `dnumber`) tablo adı yazmaya gerek yoktur.
- LIKE ile metin içinde arama
  - Adres sütunu şehir dışında başka bilgiler de içerdiği için `address = 'Atlanta'` sonuç vermez; `address LIKE '%Atlanta%'` yazılır.
- DISTINCT
  - `SELECT DISTINCT dname` tekrar eden satırlardan yalnız birini döndürür.
- Karşılaştırma operatörleri
  - `salary > 70000`; iki değer arası için `salary > a AND salary < b`.

## Hocanın Özellikle Vurguladığı Kısımlar

- Eşleme, sorunun anlamına göre yapılmalıdır; adı aynı olan sütunları ezbere eşlemek yanlıştır.
  - "Operating System projesinde çalışanlar" sorusunda `project.dnum` ile `employee.dno` eşlenirse projenin bağlı olduğu departmanda çalışanlar bulunur; doğru yol `project → works_on → employee` zinciridir.
  - Sorgu sonucunda bu projede çalışanların bir kısmının başka departmanlarda olduğu görüldü.
  - Hoca bunun önceki yıllarda çok yapılan bir hata olduğunu söyledi.
- WHERE'deki eşleme koşulu unutulmamalıdır; yoksa kartezyen çarpımdaki anlamsız satırlar da sonuca girer.
- Bundan sonraki lab örnekleri hep COMPANY DB üzerinden yapılacağı için tabloların ve sütunların akılda olması (tablo şemasının çıktısını önde tutmak) sorgu yazmayı hızlandırır.
- WHERE'deki koşulların ve FROM'daki tabloların sırası sonucu değiştirmez.

## Kısa Tekrar Notları

- Çok tablolu sorgu: `FROM t1, t2 WHERE t1.ortak = t2.ortak AND <diğer koşullar>`.
- FROM'daki virgül arka planda kartezyen çarpım kurar; eşleme koşulu bunu doğru satırlara indirger.
- `JOIN ... ON ...` aynı işi yapar; INNER JOIN = JOIN.
- Aynı adlı sütunlarda `tablo.sütun` ya da takma ad (`d.dnumber`) kullan.
- `LIKE '%kelime%'`: içinde kelime geçen kayıtlar.
- `SELECT DISTINCT`: tekrar eden sonuçlar bir kez.
- Yol bulma: istenen bilgi hangi tabloda, verilen bilgi hangi tabloda, aradaki hangi tablolar ve hangi sütunlar üzerinden gidilir.
- Çalışan–proje bağlantısı `works_on` üzerinden (`ssn = essn`, `pno = pnumber`); çalışan–departman bağlantısı `dno = dnumber`; çalışan–akraba bağlantısı `ssn = essn`.

## Detaylı Açıklamalar

**İki tablolu ilk örnek.** Çalışan tablosunda yalnız departman numarası, departman tablosunda numara ve ad vardır. Adı ve soyadı verilen bir çalışanın departman adını bulmak için önce çalışan satırından departman numarası (6) alınır, sonra departman tablosunda 6 numaralı departmanın adına (Software) bakılır. SQL karşılığı (ekrandan, 00:10:00):

```sql
SELECT dname
FROM employee, department
WHERE dno = dnumber AND fname = 'Jared' AND lname = 'James';
```

JOIN ile aynı sorgu:

```sql
SELECT dname
FROM employee JOIN department ON dno = dnumber
WHERE fname = 'Jared' AND lname = 'James';
```

"Research departmanında çalışanların adı ve soyadı" sorusu da aynı eşlemeyle yazılır: `SELECT fname, lname FROM employee, department WHERE dno = dnumber AND dname = 'Research';`. Slayttaki küçük örnek tabloda sonuç yalnız Franklin Wong'dur (ekrandan, 00:20:00); gerçek veritabanında numarası 5 olan kaç çalışan varsa hepsi gelir.

**Lab örnekleri (COMPANY DB).** Aşağıdaki altı örnek derste pgAdmin'de sırayla yazılıp çalıştırıldı; sorgular ekrandaki örnek dosyasından alınmıştır.

**Örnek 1.** 5 numaralı departmanda çalışanların adı ve soyadı. Tek tablo yeter, çünkü departman numarası `employee` tablosunda vardır: `SELECT fname, lname FROM employee WHERE dno = 5;` Sonuç (ekrandan, 00:40:00): Franklin Wong, John Smith, Ramesh Narayan, Joyce English.

**Örnek 2.** Sales departmanının ofislerinin bulunduğu şehirler. İki tabloda da sütun adı `dnumber` olduğu için takma ad kullanılır:

```sql
SELECT dlocation
FROM department d, dept_locations dl
WHERE d.dnumber = dl.dnumber AND d.dname = 'Sales';
```

Sales'in numarası 8'dir; sonuçta 8 numaralı departmanın beş şehri listelendi: Chicago, Dallas, Miami, Philadelphia, Seattle (tablo ekrandan, 00:45:00).

**Örnek 3.** Atlanta'da yaşayan çalışanların adı, soyadı ve çalıştığı departmanın adı:

```sql
SELECT fname, lname, dname
FROM employee, department
WHERE address LIKE '%Atlanta%' AND dno = dnumber;
```

**Örnek 4.** Operating System projesinde çalışanların adı ve soyadı. Yol: proje adından `pnumber` alınır (61), `works_on` tablosunda bu projede çalışanların `essn` değerleri bulunur, bunlar `employee.ssn` ile eşlenir:

```sql
SELECT fname, lname
FROM project, works_on, employee
WHERE pnumber = pno AND essn = ssn AND pname = 'OperatingSystems';
```

Proje adı veritabanında bitişik yazılır: `OperatingSystems`, numarası 61 (ekrandan, 00:55:00).

JOIN ile (ekrandan, 00:55:00): `SELECT fname, lname, dno FROM project JOIN works_on ON pnumber = pno JOIN employee ON essn = ssn WHERE pname = 'OperatingSystems';`. İlk denemede `essn` yerine `ess` yazıldığı için "column does not exist" hatası alındı; düzeltilince iki yazım aynı sonucu verdi.

**Örnek 5.** Kızının adı Alice olan çalışanların çalıştığı departmanın adı. Yol: `dependent → employee → department`. Yalnız ada bakmak yetmez, akrabalık derecesinin de kız olması gerekir:

```sql
SELECT DISTINCT dname
FROM dependent, employee, department
WHERE essn = ssn AND dno = dnumber
AND dependent_name = 'Alice' AND relationship = 'Daughter';
```

DISTINCT olmadan iki ayrı çalışan için iki kez "Research" geldi (ekrandan, 01:05:00); DISTINCT ile tek satır döner.

**Örnek 6.** Maaşı 70.000'in üzerinde olan çalışanların çalıştığı projelerin adı (ekrandan, 01:10:00):

```sql
SELECT pname
FROM employee, works_on, project
WHERE ssn = essn AND pno = pnumber AND salary > 70000;
```

Sonuç: OperatingSystems, DatabaseSystems, Middleware, InkjetPrinters, LaserPrinters.

**JOIN çeşitleri.** Derste INNER JOIN'in yalnız eşleşen kayıtları getirdiği küçük bir örnekle gösterildi: çalışan tablosuna departman tablosunda karşılığı olmayan bir kayıt eklendi ve JOIN sonucunda bu kayıt gelmedi. FULL OUTER JOIN'in iki tablonun bütün kayıtlarını getirdiği söylendi. Ekranda `SELECT * FROM employee RIGHT JOIN department ON dno = dnumber` da çalıştırıldı: departman tablosunun bütün kayıtları geldi, çalışanı olmayan Headquarters satırında çalışan sütunları `[null]` oldu (ekrandan, 01:00:00).

> **Ders sonrası not:** Derste RIGHT JOIN için "ilk tablonun tamamı", LEFT JOIN için "ikinci tablonun tamamı" denildi; doğrusu tersidir; ekrandaki RIGHT JOIN çıktısı da bunu gösterir. LEFT JOIN soldaki (ilk yazılan) tablonun bütün kayıtlarını, RIGHT JOIN sağdaki (ikinci) tablonun bütün kayıtlarını getirir; karşılığı olmayan sütunlar NULL olur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
