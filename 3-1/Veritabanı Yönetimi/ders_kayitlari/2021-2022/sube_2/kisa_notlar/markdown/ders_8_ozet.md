# Ders 8 Çalışma Özeti

## Genel Konular

- Oturumun niteliği
  - Bu kayıt bir laboratuvar oturumudur. Örnekler PostgreSQL 14 üzerinde pgAdmin 4 sorgu editöründe, `company_db` adlı şirket veritabanında (DEPARTMENT, DEPT_LOCATIONS, EMPLOYEE, PROJECT, WORKS_ON, DEPENDENT tabloları) çalıştırıldı. Konu anlatımı bir laboratuvar sunusunun slaytları üzerinden yapıldı.
  - Bugünün konusu: gruplama ve sıralama; toplama (aggregate) fonksiyonları, `GROUP BY`, `HAVING`, `ORDER BY`, `LIMIT`/`OFFSET`, `IS NULL` ve `EXTRACT`.
- Toplama (aggregate) fonksiyonları
  - `AVG`, `COUNT`, `MIN`, `MAX`, `SUM`. Tablodaki değerleri doğrudan okumak yerine onlar üzerinde işlem yapıp tek bir özet değer üretirler.
  - `SELECT count(*), max(salary) FROM employee` tek satır döndürür: 40 çalışan, en yüksek maaş 96000 (ekrandan, 00:10:00).
  - Aynı `SELECT` listesine gruplanmamış sıradan bir sütun (örneğin `fname`) eklenirse sorgu hata verir: Toplama fonksiyonu tek satır, sütun 40 satır döndürmek ister.
- Sütun takma adları (`AS`)
  - `SELECT avg(salary) ORTALAMA_MAAS, sum(salary) AS TOPLAM_MAAS FROM employee e WHERE e.dno = 8` (ekrandan, 00:20:00). `AS` yazılsa da yazılmasa da aynı sonuç elde edilir; virgülden sonra boşlukla verilen ad takma ad sayılır.
  - 8 numaralı departman için sonuç: ortalama 40821, toplam 571500 (ekrandan, 00:15:00).
  - Tırnaksız takma adlar büyük harfle yazılsa da sütun başlığında küçük harfle görünür.
- Toplama fonksiyonları ve `WHERE`
  - `WHERE bdate = MAX(bdate)` yazılamaz: Toplama fonksiyonu `WHERE` koşulunda doğrudan kullanılmaz.
  - Çözüm iç içe sorgudur: `WHERE bdate = (SELECT MAX(bdate) FROM employee)`. Bir öğrencinin önerdiği `IN` de aynı sonucu verir.
  - Birden çok tablo birleştirilirken birleştirme koşulu (`essn = ssn`) unutulmamalıdır.
- `GROUP BY`
  - Belirtilen sütunda aynı değeri taşıyan satırları bir grup yapar, toplama fonksiyonunu her gruba ayrı uygular.
  - `SELECT dnum, count(*) FROM project GROUP BY dnum`: 11 projenin departmanlara göre dağılımı (5→3, 4→2, 6→3, 7→2, 1→1) (ekrandan, 00:25:00).
  - Birden çok sütuna göre gruplanabilir (örneğin `dno, sex`): Her departman ve cinsiyet birleşimi için ayrı satır oluşur.
- `HAVING`
  - Gruplardan sonra grupları filtreler; toplama fonksiyonu burada kullanılabilir.
  - `SELECT dno AS departman_no, avg(salary) AS ortalama_maas FROM employee GROUP BY dno HAVING avg(salary) > 40000 AND dno <> 5` (ekrandan, 00:55:00).
- `ORDER BY`
  - Varsayılan sıralama artandır (`ASC`); azalan için `DESC` yazılır. Birden çok sütuna göre sıralanabilir: `ORDER BY id DESC, code ASC` ile `ORDER BY id DESC, code` aynıdır (ekrandan, 00:30:00).
- `LIMIT` ve `OFFSET`
  - `LIMIT a`: ilk a satır; `OFFSET b`: ilk b satır atlanıp sonraki satırlar.
  - `ORDER BY salary DESC LIMIT 1` en çok maaş alan çalışanı `MAX` kullanmadan bulur.
- `NULL` ve `IS NULL`
  - Boş alanlar `NULL`'dur; `= NULL` yerine `IS NULL` yazılır. Örnek: yöneticisi olmayan çalışanlar (`superssn IS NULL`).
- Satır fonksiyonları: `EXTRACT`
  - `SELECT extract(YEAR FROM bdate) FROM employee` doğum tarihinden yalnız yılı alır (ekrandan, 01:00:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Toplama fonksiyonu `WHERE` içinde doğrudan kullanılamaz
  - Bunu bir kural gibi düşünmek gerekir. Ya iç içe sorgu ya da gruplardan sonra `HAVING` kullanılır.
- `SELECT` listesi ile `GROUP BY` uyumlu olmalı
  - Uygulama çözümünde `GROUP BY pno` ile `pname` yazdırılmak istendiğinde sorgu çalışmadı; `GROUP BY pnumber` ile çalıştı. Laboratuvarda varılan sonuç: listelenen sütun ile gruplama yapılan sütun aynı tablodan gelmeli; aksi istenirse iç içe sorgu yazılır.
- `WHERE` ile `HAVING` arasındaki fark
  - `WHERE` gruplamadan önce satırları, `HAVING` gruplamadan sonra grupları süzer. `dno <> 5` koşulu ikisine de yazılabilir; `WHERE`'de 5 numaralı departman hiç gruba girmez.
- Anahtar sözcüklerin sırası sabittir
  - `SELECT`, `FROM`, `WHERE`, `GROUP BY`, `HAVING`, `ORDER BY`, `LIMIT`/`OFFSET` sırası bozulamaz; iç içe sorgu ise koşulun içinde açılabilir.

## Kısa Tekrar Notları

- Toplama fonksiyonları: `AVG`, `COUNT`, `MIN`, `MAX`, `SUM`; grup yoksa tek satır döner.
- Toplama fonksiyonunun yanına gruplanmamış sütun yazılmaz.
- `WHERE x = MAX(x)` yanlış; `WHERE x = (SELECT MAX(x) FROM t)` doğru.
- `GROUP BY` aynı değerleri gruplar; birden çok sütunla da çalışır.
- `HAVING` grupları süzer, toplama fonksiyonu içerebilir.
- `ORDER BY` varsayılanı `ASC`; `DESC` ile tersine; birden çok sütun yazılabilir.
- `LIMIT a OFFSET b`: b satır atla, a satır getir.
- `NULL` karşılaştırması `IS NULL` ile yapılır.
- `EXTRACT(YEAR FROM tarih)` tarihten yıl çıkarır.

## Detaylı Açıklamalar

- Önceki laboratuvarlardaki sorgular tablolarda doğrudan görülen değerleri okuyordu: bir şartı sağlayan çalışanın adı, bir departmanda çalışanlar gibi. Bu derste, tablolara bakarak hemen görülemeyen ve üzerinde işlem yapılması gereken bilgiler (toplam, ortalama, sayı, en büyük, en küçük) elde edildi.
- Sales departmanındaki çalışan sayısı ve ortalama maaş için DEPARTMENT ve EMPLOYEE tabloları `dnumber = dno` koşuluyla birleştirildi ve `dname = 'Sales'` filtresi eklendi (ekrandan, 00:20:00). 8 numaralı departman için departman numarası doğrudan verildiğinden yalnız EMPLOYEE tablosu yetti. Middleware projesinde kaç kişinin çalıştığı ve ortalama maaşları için üç tablo (PROJECT, WORKS_ON, EMPLOYEE) birleştirildi; sonuç 4 çalışan oldu.
- En genç çalışanın çalıştığı projelerin numaraları için en büyük doğum tarihine sahip çalışan aranır. Bu değer bilinmediği için `WHERE bdate = MAX(bdate)` denendi ve kullanılamadığı gösterildi. Doğru sorgu:

  ```sql
  SELECT pno
  FROM employee, works_on
  WHERE bdate = (SELECT MAX(bdate) FROM employee)
    AND essn = ssn;
  ```

  İlk denemede birleştirme koşulu unutulduğu için bütün satırlar geldi; `essn = ssn` eklenince sonuç 1 ve 2 numaralı projeler oldu.
- `GROUP BY` mantığı ders alan öğrencileri tutan `take(code, id)` tablosuyla anlatıldı: Önce `WHERE` ile kodu BLM ile başlayanlar süzülür, sonra aynı ders koduna sahip satırlar tek bir grupta toplanır, son olarak her gruba toplama fonksiyonu (burada `count`) uygulanır. Numaraların ortalamasını almak anlamsız olduğu için sayma kullanıldı.
- Laboratuvar alıştırması: "Her bir projede çalışanların ortalama maaşını bulup proje ismine göre alfabetik olarak sıralayınız." (ekrandan, 00:35:00). Laboratuvar çözümü üç tabloyu `INNER JOIN` ile bağlayıp `GROUP BY pnumber` ve `ORDER BY pname` kullandı (ekrandan, 00:40:00). Sonuç (ekrandan, 00:40:00 ve 00:45:00), proje adına göre ilk 11 satır: Computerization 30000, DatabaseSystems 54250, InkjetPrinters 53312.5, LaserPrinters 61500, Middleware 47125, Newbenefits 31000, OperatingSystems 42166.67, ProductX 27500, ProductY 31666.67, ProductZ 39000, Reorganization 46000.
  - Ders sonrası not: PostgreSQL, gruplanan sütun bir tablonun birincil anahtarıysa (`pnumber`, PROJECT'in anahtarı) o tablonun diğer sütunlarının (`pname`) gruplanmadan `SELECT`'e yazılmasına izin verir. `pno` ise WORKS_ON'daki bir sütundur ve PROJECT'in anahtarı değildir; bu yüzden `GROUP BY pno` ile `pname` yazdırılınca sorgu hata verir. Laboratuvarda varılan "aynı tablodan olmalı" sonucu büyük olasılıkla bu kuralın gözlenen hâlidir; en güvenli yol `pname`'i de `GROUP BY`'a eklemektir.
- `HAVING` örneğinde departmanların ortalama maaşları (gruplanmış sonuç, ekrandan 00:55:00): 5→33250, 4→31000, 6→60000, 7→63450, 1→55000, 8→40821.43. `HAVING avg(salary) > 40000 AND dno <> 5` koşulunu 6, 7, 1 ve 8 numaralı departmanlar sağlar. `HAVING` içinde aritmetik işlem de yapılabilir (örneğin `avg(salary) * 1.5 > 40000`).
- `ORDER BY` örneğinde `take` tablosu önce `id`'ye göre azalan, eşit `id`'ler kendi içinde `code`'a göre artan sıralanır (ekrandan, 00:30:00). `LIMIT`/`OFFSET` ile "en genç ikinci çalışan" gibi sorular `ORDER BY bdate DESC LIMIT 1 OFFSET 1` biçiminde, toplama fonksiyonuna girmeden çözülebilir.
- SQL'de yüzlerce hazır fonksiyon vardır; `EXTRACT` bunlara bir örnektir. Metin fonksiyonlarıyla da (örneğin bir metnin ilk dört karakterini alma) benzer satır bazlı işlemler yapılabilir; ayrıntı için belgelere bakılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
