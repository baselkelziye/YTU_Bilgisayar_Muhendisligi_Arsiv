# Ders 6 Genişletilmiş Notu: Self Join, Kısıtlar, Görünümler, Diziler ve Küme İşlemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Laboratuvar Ortamı ve Şirket Veritabanı
- 2. Aynı Tabloyu Bir Sorguda İki Kez Kullanmak
- 3. Kısıtlar (Constraints)
- 4. Görünümler (VIEW)
- 5. Diziler (SEQUENCE)
- 6. Küme İşlemleri: UNION, INTERSECT, EXCEPT, UNION ALL
- 7. NOT EXISTS ve IN ile Alt Sorgular
- 8. Toplama Fonksiyonları
- Örnek Sorular

## 1. Laboratuvar Ortamı ve Şirket Veritabanı

Bu oturum, dersin laboratuvar saatidir. Konular slaytın kapağında kısıtlar, görünümler, diziler ve `union`, `intersect`, `except` olarak sıralanır. Örnekler PostgreSQL üzerinde pgAdmin 4 arayüzüyle çalıştırılır. Kullanılan veritabanı, önceki laboratuvarlardan bilinen `company_db` şirket veritabanıdır. Tablolarının şeması ve verileri dersin paylaşılan dosyalarından indirilebilir.

Ekranda gösterilen tablo şemaları şunlardır (ekrandan, 00:05:00; yıldızlı sütunlar anahtar alanlardır):

| Tablo | Sütunlar |
|---|---|
| DEPARTMENT | DNAME*, DNUMBER*, MGRSSN*, MGRSTARTDATE |
| DEPT_LOCATIONS | DNUMBER*, DLOCATION* |
| EMPLOYEE | FNAME*, MINIT, LNAME*, SSN*, BDATE, ADDRESS, SEX, SALARY, SUPERSSN, DNO |
| PROJECT | PNAME*, PNUMBER*, PLOCATION, DNUM* |
| WORKS_ON | ESSN*, PNO*, HOURS |
| DEPENDENT | ESSN*, DEPENDENT_NAME*, SEX, BDATE, RELATIONSHIP |

DEPARTMENT tablosundaki departmanlar ve numaraları: Headquarters 1, Administration 4, Research 5, Software 6, Hardware 7, Sales 8. PROJECT tablosunda örneğin OperatingSystems projesi 61 numaralı, 6 numaralı departmana bağlıdır. DEPENDENT tablosunda Elizabeth adlı akraba, SSN'i 123456789 olan çalışanın eşidir (Spouse) (ekrandan, 00:05:00).

Derse bir soruyla başlandı ve öğrencilere çözmeleri için birkaç dakika verildi; bu soru 2. bölümde çözülen Elizabeth sorusudur.

## 2. Aynı Tabloyu Bir Sorguda İki Kez Kullanmak

### 2.1 Tablonun kendisiyle kartezyen çarpımı

Önceki haftada `left_table` adında, 4 satırlı (`id`, `val`) basit bir tabloyla birleştirmeler (left join, right join) incelenmişti. `FROM` kısmına iki tablo yazılınca kartezyen çarpım oluşur. Soru şudur: Aynı tabloyu iki kez yazabilir miyiz? Takma ad vermeden yazamayız, çünkü iki ad da aynı tabloya işaret eder ve hangisinin kastedildiği anlaşılmaz. Takma ad verilirse yazılabilir (ekrandan, 00:10:00):

```sql
SELECT *
FROM left_table l1, left_table l2;
```

Mantık iki farklı tablodaki gibidir: `l1`'in ilk satırı `l2`'nin 4 satırıyla, ikinci satırı yine 4 satırla eşleşir ve sonuçta $4 \times 4 = 16$ satır çıkar. Ekrandaki çıktıda ilk satırlar `(1, left_1, 1, left_1)`, `(1, left_1, 2, left_2)`, ... biçimindedir ve pgAdmin "16 rows affected" der. Buradan çıkan ders: Bir sorguda aynı tabloyu birden fazla kez kullanabiliriz.

### 2.2 Bir tablodan alınan bilgiyi başka tabloda aramak

Geçen haftanın sorguları hatırlatıldı. "Jared James'in çalıştığı departmanın adı" sorusunda EMPLOYEE tablosunda Jared James'in satırına gidilir, `DNO` değeri (örneğin 5) akılda tutulur, DEPARTMENT tablosunda `DNUMBER = 5` olan satırın adı (Research) okunur. "Research departmanında çalışanların adı soyadı" sorusunda ise tersine, önce Research'ün numarası (5) bulunur, sonra EMPLOYEE'de `DNO = 5` olan satırlar yazdırılır. İki tabloyu birleştirirken yapılan iş, bir tablodan bir bilgiyi alıp diğer tabloda kullanmaktır.

### 2.3 Elizabeth örneği: çalışanın yöneticisi

Soru: Elizabeth isminde akrabası olan çalışanın yöneticisinin adı ve soyadı nedir?

Dikkat edilecek nokta, sorunun Elizabeth adlı çalışanı değil, akrabasının adı Elizabeth olan çalışanı sormasıdır. Adımlar:

- DEPENDENT tablosunda `dependent_name = 'Elizabeth'` olan satırın `essn` değeri bulunur; bu, çalışanın SSN'idir.
- Bu SSN ile EMPLOYEE tablosuna gidilir (`essn = e1.ssn`). Bu, çalışanın kendi satırıdır: adı, soyadı, SSN'i ve yöneticisinin SSN'i (`superssn`) buradadır.
- `superssn` yine EMPLOYEE tablosundaki bir `ssn`'e işaret eder. Yöneticinin adını bulmak için bu değer yine EMPLOYEE tablosunda aranmalıdır.

Son adımı yapmak için EMPLOYEE tablosu sorguya ikinci kez, farklı bir takma adla (`e2`) eklenir. İlk birleştirmeden kalan tek satırın yanına kartezyen çarpımla EMPLOYEE'nin bütün satırları gelir; bunlardan `e1.superssn = e2.ssn` olan satır seçilir. Yazdırılacak ad ve soyad yöneticiye, yani `e2`'ye aittir:

```sql
SELECT e2.fname, e2.lname
FROM employee e1, dependent, employee e2
WHERE dependent_name = 'Elizabeth' AND essn = e1.ssn AND e1.superssn = e2.ssn;
```

Ekranda bir an sorgu `SELECT e1.fname, e1.lname` hâliyle ve sonuç olarak "John Smith" görünür (ekrandan, 00:15:00). Anlatımda da belirtildiği gibi `e1`'den yazdırmak yalnızca akrabası Elizabeth olan çalışanın kendisini verir ve anlamsızdır; soru yöneticinin adını istediği için `e2.fname, e2.lname` yazılmalıdır. Sorgunun mantığı python `sqlite3` ile küçük bir deneme verisinde denendi; `e2`'den yazdırınca yöneticinin adı döndü.

<!-- BELİRSİZ: e2'li hâlin ekrandaki çıktısını gösteren kare yok; şirket veritabanında yöneticinin adı karelerde görünmüyor. -->

**Soru:** İkinci EMPLOYEE tablosunu neyle bağladık? **Cevap:** İlk birleştirmede DEPENDENT ile EMPLOYEE, SSN üzerinden bağlanmıştı. İkincide ilk EMPLOYEE kopyasının `superssn`'i ile ikinci kopyanın `ssn`'i bağlandı. Çünkü `superssn` çalışanın yöneticisinin SSN'idir ve o yönetici de aynı tabloda bir satırdır.

**Soru:** Bu sonuca proje ve departman üzerinden, departman yöneticisini (`mgrssn`) bularak da ulaşılabilir mi? **Cevap:** Hayır, bunlar farklı kavramlardır. DEPARTMENT'taki `mgrssn` departmanın yöneticisidir; EMPLOYEE'deki `superssn` ise çalışanın doğrudan bağlı olduğu amiridir.

## 3. Kısıtlar (Constraints)

### 3.1 Neden kısıt?

Tablo oluştururken bazı kurallar konmak istenebilir. Örneğin yaş gibi bir alanın 300'den büyük olmaması; ya da bir öğrenci numarası birincil anahtar ise aynı numaralı iki öğrenci olmaması. Bir başka örnek şirket veritabanından verildi: EMPLOYEE'de bir çalışanın departman numarası 15 yazıyorsa ama DEPARTMENT tablosunda 15 numaralı departman yoksa, "bu kişi hangi departmanda çalışıyor?" sorusunun cevabı yoktur ve verinin bütünlüğü bozulur. Kısıtlar bu tür durumları tablolar oluşturulurken engellemeyi sağlar.

### 3.2 PRIMARY KEY tanımlamanın iki yolu

İlk laboratuvarda tablo oluşturulurken her sütunun adı ve tipi yazılıyordu. Kısıt eklemek için iki söz dizimi vardır (ekrandan, 00:20:00):

```sql
-- 1. yol: bütün sütunlardan sonra adlı kısıt
CREATE TABLE team (
    tnumber numeric(2),
    tname varchar(15),
    CONSTRAINT pk_team PRIMARY KEY (tnumber)
);

-- 2. yol: sütunun yanında, adsız
CREATE TABLE team (
    tnumber numeric(2) PRIMARY KEY,
    tname varchar(15)
);
```

Birinci yolda `CONSTRAINT` anahtar sözcüğünden sonra kısıta bir ad verilir. Bu ad, kısıt sonradan değiştirilmek ya da silinmek istendiğinde kullanılır. Birincil anahtar birden fazla sütundan oluşacaksa parantez içinde virgülle ayrılarak yazılır. İkinci yolda ad yazılmaz; veritabanı varsayılan bir ad üretir. Birincil anahtar için varsayılan ad `tabloadı_pkey` biçimindedir. Kısıtı silmek için:

```sql
ALTER TABLE team DROP CONSTRAINT pk_team;   -- 1. yol
ALTER TABLE team DROP CONSTRAINT team_pkey; -- 2. yol, varsayılan ad
```

### 3.3 Senaryo: çalışanların basketbol takımları

Var olan şirket veritabanına yeni tablolar eklenir. Şirket çalışanları kendi aralarında basketbol takımları kurmuştur. `team` tablosu yalnızca takımın numarasını ve adını tutar (örneğin 10 numaralı takım, 11 numaralı takım, 12 numaralı takım). `team_employee` tablosu ise hangi çalışanın hangi takımda ne kadar süre oynadığını tutar. Takımın adı merak edilirse `team` tablosuna, çalışanın kim olduğu merak edilirse `employee` tablosuna gidilir.

`team_employee`'nin sütunları `tno numeric(2)`, `essn char(9)`, `play_time numeric(2)`'dir. Kısıtlar slaytta şöyle verilir (ekrandan, 00:25:00):

1. İşçilerin tek bir takımda oynama zorunluluğu yoktur. `tno` ve `essn` birlikte birincil anahtar olmalıdır.
2. `tno`, `team` tablosundaki `tnumber`'ı referans almalıdır. `team` tablosundan bir satır silindiğinde, bu satıra ait `tno`'lu satırlar da silinmelidir.
3. `essn`, `employee` tablosundaki `ssn`'i referans almalıdır. `employee` tablosundan bir satır silindiğinde, bu satıra ait `essn`'li satırlar da silinmelidir.
4. Bir çalışan bir takımda 12 haftadan uzun süre oynayamaz.

Bu kısıtlarla tablo şöyle oluşturulur (ekrandan, 00:25:00):

```sql
CREATE TABLE team_employee (
    tno numeric(2),
    essn char(9),
    play_time numeric(2),
    CONSTRAINT pk_team_employee PRIMARY KEY (tno, essn),
    CONSTRAINT fk_team FOREIGN KEY (tno) REFERENCES team (tnumber)
        ON DELETE CASCADE,
    CONSTRAINT fk_emp FOREIGN KEY (essn) REFERENCES employee (ssn)
        ON DELETE CASCADE,
    CONSTRAINT play_time_ck CHECK (play_time < 13)
);
```

### 3.4 Bileşik birincil anahtar

Bir çalışan A takımında 5, B takımında 10 süre oynayabilir. Bu durumda aynı `essn` iki satırda, farklı `tno`'larla geçer. Yalnız `essn`'e ya da yalnız `tno`'ya bakarak bir satırı ayırt edemeyiz. Bu yüzden `PRIMARY KEY` parantezine iki alan virgülle yazılır. Slaytta satır sığmadığı için iki satıra bölünmüş görünse de bu tek bir kısıt tanımıdır.

**Soru:** İki alana aynı adı verdik; değiştirmek istesek ikisi birden mi değişir? **Cevap:** İki tane birincil anahtar yok, tek bir birincil anahtar var; ama bu anahtar iki alandan oluşuyor. Satırı ayırt etmek için iki alana birden bakılır.

**Soru:** Bunu tabloda görebilecek miyiz? **Cevap:** Örneklerde genelde tek alanlı birincil anahtar verilir. Bileşik anahtarın mantığı WORKS_ON tablosu üzerinden anlatıldı: Aynı çalışan hem 61 hem 62 numaralı projede çalışıyorsa yalnız SSN'e bakıp "bu satır 61'deki çalışmayı gösteriyor" denemez; SSN ile proje numarasına birlikte bakmak gerekir.

### 3.5 Yabancı anahtar ve ON DELETE CASCADE

`fk_team` kısıtı, `tno`'nun `team` tablosundaki `tnumber`'a işaret eden bir yabancı anahtar olduğunu söyler. `fk_emp` kısıtı da `essn`'in `employee` tablosundaki `ssn`'e işaret ettiğini söyler.

Silme davranışı şirket veritabanı üzerinden açıklandı. 5 numaralı departman var ve bazı çalışanların `DNO` değeri 5. Biri durup dururken DEPARTMENT'tan 5 numaralı satırı silerse, bu çalışanların nerede çalıştığı belirsiz kalır; departman numarası 15 olan çalışan örneğindeki sorun yeniden ortaya çıkar. Çözüm iki yoldan biridir:

- Silme işlemi hata verir. Önce bu çalışanların departmanı değiştirilir ya da çalışanlar silinir, sonra departman silinebilir. `ON DELETE CASCADE` yazılmazsa davranış budur.
- `ON DELETE CASCADE` yazılırsa, departman silindiğinde ona bağlı çalışan satırları da otomatik silinir.

(Şirket veritabanındaki gerçek tabloların bu şekilde yabancı anahtarla bağlı olup olmadığı belirtilmedi; örnek yalnızca mantığı anlatmak için verildi.)

### 3.6 CHECK kısıtı

Dördüncü kısıt, yaş alanının belli bir değerden büyük olamaması örneğine benzer: `CONSTRAINT play_time_ck CHECK (play_time < 13)`. Aynı kural `play_time <= 12` diye de yazılabilirdi. Bu kısıt tanımlıyken biri `play_time` değeri 14 olan bir satır eklemeye çalışırsa veritabanı hata verir ve satırı eklemez; tabloya kısıtlara aykırı veri konamaz.

Kısıtların davranışı python `sqlite3` ile denendi: `play_time = 14` olan ekleme `CHECK constraint failed: play_time_ck` hatasıyla, aynı `(tno, essn)` ikilisinin ikinci kez eklenmesi benzersizlik hatasıyla reddedildi; `team` tablosundan bir takım silinince `team_employee`'deki o takıma ait satır da silindi.

### 3.7 Yabancı anahtarın diğer yazılışları

Yabancı anahtar, birincil anahtarda olduğu gibi farklı biçimlerde de yazılabilir (slayt 13'te gösterildi):

- Sütunun yanında doğrudan: `tno numeric(2) REFERENCES team (tnumber)`.
- Bütün sütunlardan sonra adsız: `FOREIGN KEY (tno) REFERENCES team (tnumber)`.
- Tablo oluşturulduktan sonra: `ALTER TABLE team_employee ADD CONSTRAINT fk_team FOREIGN KEY (tno) REFERENCES team (tnumber);`

İlk iki yazılışta ad yoktur; varsayılan ad `tabloadı_sütunadı_fkey` biçimindedir (örneğin `team_employee_tno_fkey`). Kısıt silinirken bu varsayılan ad `ALTER TABLE ... DROP CONSTRAINT` ile yazılır.

Üçüncü yazılış şu durum için kullanışlıdır: Bir tablo oluşturulurken başvurduğu öbür tablo henüz yoktur, bu yüzden kısıt o an eklenemez. Önce tablo kısıtsız oluşturulur, sonra öbür tablo oluşturulur, en sonda `ALTER TABLE ... ADD CONSTRAINT` ile yabancı anahtar eklenir. Üç yazılış da aynı işi yapar: bir yabancı anahtar ekler.

<!-- BELİRSİZ: Slayt 13'ün tam karesi yok; yazılışlar altyazıdan ve slaytın küçük önizlemesinden kuruldu. -->

### 3.8 NOT NULL

İlk derslerden hatırlanan `NOT NULL` da bir kısıttır: Sütunun yanına yazıldığında o alanın boş (null) bırakılamayacağını söyler. Paylaşılan dosyadaki tablo oluşturma kodlarında birincil anahtar ve NOT NULL örnekleri, yukarıdaki ikinci söz dizimiyle yazılmıştır.

## 4. Görünümler (VIEW)

İlk dersten beri `SELECT ... FROM ... WHERE` sorguları yazılıyor. Görünüm, böyle bir sorguya ad vermektir; bir sorgu sonucu oluşan sanal tablo da denebilir. Sık kullanılan bir sorgu bir kez yazılıp adlandırılır. Sonra bu ad hem başka sorgularda tablo gibi kullanılabilir hem de doğrudan sorgulanabilir (ekrandan, 00:30:00):

```sql
CREATE VIEW view_adı
AS
SELECT ...
FROM ...
WHERE ...
```

Örnek: Maaşı 20.000 ile 40.000 arasında olan çalışanların isimlerini ve maaşlarını gösteren bir görünüm yazınız.

```sql
CREATE VIEW maaslar
AS
SELECT fname, lname, salary
FROM employee
WHERE salary BETWEEN 20000 AND 40000;

SELECT * FROM maaslar;
```

`BETWEEN` yerine `salary >= 20000 AND salary <= 40000` da yazılabilir.

<!-- BELİRSİZ: Bu örneğin kodu slayt 15'in küçük önizlemesinden ve altyazıdan alındı; tam kare yok. -->

> **Hocanın vurgusu:** Görünüm oluşturulduktan sonra bir çalışanın maaşı güncellenirse, bir satır silinirse ya da yeni biri bu aralığa girerse görünüm de buna göre güncellenir. Görünüm yeniden sorgulandığında değişiklikler görülür.

Bu davranış python `sqlite3` ile denendi: Bir çalışanın maaşı aralığın içine düşecek biçimde güncellenince `SELECT * FROM maaslar` sonucuna o çalışan da eklendi.

## 5. Diziler (SEQUENCE)

Dizi, belirli bir değerden başlayıp belirli adımla ilerleyen bir sayı üretecidir. Anlatımda bir for döngüsünün başlığına benzetildi: Nereden başlayacağı, nereye kadar gideceği ve kaçar kaçar artacağı tanımlanır. Seçenekleri şunlardır (slayt 16):

- Dizinin adı.
- `INCREMENT BY`: kaçar kaçar artacağı.
- `START WITH`: kaçtan başlayacağı.
- `MAXVALUE` / `MINVALUE`: varsa üst ve alt sınır.
- `CYCLE` / `NO CYCLE`: sona gelince başa dönüp dönmeyeceği.

`CYCLE` tanımlıysa, son değer üretildikten sonra dizi `MINVALUE`'dan devam eder. `MINVALUE` ile `START WITH`'in farkı burada ortaya çıkar: Değerler 1-5 arasında, başlangıç 3 ise dizi 3, 4, 5 üretir; `CYCLE` varsa 5'ten sonra `START WITH` değerine değil `MINVALUE` olan 1'e döner.

Slayttaki örnek, 99'a kadar birer birer artan bir dizi oluşturmaktır: `CREATE SEQUENCE` ile dizinin adı, `MINVALUE`, `MAXVALUE` ve `INCREMENT BY 1` yazılır. Dizinin özellikleri `SELECT * FROM seq;` ile görülebilir; tanımlanmayan bazı özellikler varsayılan değerlerini alır.

<!-- BELİRSİZ: Örnekteki MINVALUE değeri altyazıda "9'dan başlayıp" diye geçiyor; slayt 17'nin tam karesi yok, kesin değer doğrulanamadı. -->

Dizi, fonksiyon çağırır gibi kullanılır:

```sql
SELECT nextval('seq');
```

İlk çağrıda 1, sonraki çağrıda 2, ardından 3 döner ve bu üst sınıra kadar sürer. Üst sınıra gelindikten sonra `CYCLE` tanımlanmadıysa dizi biter ve bir daha değer üretemez; `CYCLE` tanımlandıysa başa döner. Derste canlı denemede dizinin adı tek tırnak içinde yazılmazsa çağrının çalışmadığı görüldü.

Dizinin tipik kullanımı kayıt eklemektir. Örneğin EMPLOYEE tablosuna yalnızca ad ve SSN alanlarıyla kayıt eklenirken SSN değeri elle yazılmaz:

```sql
INSERT INTO employee (fname, ssn) VALUES ('John', nextval('seq'));
```

Altına eklenecek her yeni satırda 100, 101, 102 diye elle yazmak yerine `nextval` kullanılır ve değerler dizinin kuralına göre birer birer artar.

> **Ek bilgi (derste anlatılmadı):** `nextval` PostgreSQL'e özgü bir fonksiyondur; dizinin son ürettiği değeri değiştirmeden okumak için `currval('seq')` kullanılır. Bazı veritabanlarında (örneğin Oracle) aynı iş `seq.NEXTVAL` söz dizimiyle yapılır.

## 6. Küme İşlemleri: UNION, INTERSECT, EXCEPT, UNION ALL

İlkokuldan beri bilinen kümeler konusu sorgulara da uygulanır: İki sorgu yazılıp sonuçlarının birleşimi (`UNION`), kesişimi (`INTERSECT`) ve farkı (`EXCEPT`) alınabilir.

Örnek: OperatingSystems isimli projede çalışan ve Software departmanında olan kişilerin isimlerini bulunuz. Bu soru küme işlemi olmadan da çözülebilir; ama küme işlemlerini görmek için bu yolla çözülür (ekrandan, 00:35:00):

```sql
SELECT fname, lname
FROM project, works_on, employee
WHERE pname = 'OperatingSystems' AND pnumber = pno AND essn = ssn

INTERSECT

SELECT fname, lname
FROM department, employee
WHERE dname = 'Software' AND dnumber = dno
```

Üstteki sorgu, üç tablo birleştirilerek OperatingSystems projesinde çalışanları verir. Alttaki sorgu Software departmanında çalışanları verir. Ekranda yalnız alt sorgu çalıştırıldığında 8 satır döner: Jared James, John James, Jon Jones, Justin Mark, Brad Knight, Kim Grace, Jeff Chase, Nandita Ball (ekrandan, 00:35:00). Üstteki sorgu 9 satır döndürür ve iki sonuçta 4 ortak satır vardır.

> **Hocanın vurgusu:** İki taraftaki SELECT listeleri uyumlu olmalıdır. Örneğin bir taraftaki sütun SSN ya da departman numarası gibi farklı bir sütunla değiştirilirse sorgu hata verir.

> **Ders sonrası not:** Derste "aynı isim değilse alamaz" denildi. Doğrusu, iki taraftaki sütunların adlarının aynı olması gerekmez; sütun sayılarının eşit ve karşılıklı sütun tiplerinin uyumlu olması gerekir. Sonuç tablosu sütun adlarını ilk sorgudan alır. Python `sqlite3` denemesinde sütun sayısı farklı iki sorgunun `UNION`'ı hata verdi.

İşlemlerin anlamı:

- `INTERSECT`: iki sonuçta da olan satırlar. Örnekte 4 satır.
- `UNION`: iki sonucun birleşimi; iki sonuçta da olan satır bir kez alınır. Örnekte $9 + 8 - 4 = 13$ satır.
- `EXCEPT`: üstteki sonuçta olup alttakinde olmayan satırlar.
- `UNION ALL`: küme teorisinde karşılığı olmayan ek bir işlem. Tekrarlı satırlara izin verir; iki sonuçta da olan satır iki kez alınır. Örnekte $9 + 8 = 17$ satır. Örneğin Jared James iki sonuçta da bulunduğu için `UNION ALL` çıktısında iki kez görünür.

## 7. NOT EXISTS ve IN ile Alt Sorgular

### 7.1 NOT EXISTS

Örnek-4: Hiçbir departmanın veya hiçbir çalışanın yöneticisi olmayan çalışanların isimlerini bulunuz (ekrandan, 00:40:00).

Önce filtre olmadan bütün çalışanlar yazdırıldı (`SELECT fname, lname FROM employee`). `WHERE` aslında bir filtredir; şuna eşit olanları ya da şundan büyük olanları getir der. Yeni araç `NOT EXISTS`'tir. Anlamı: Dıştaki sorgu satır satır dolaşılırken, içteki sorgu o satır için hiçbir sonuç döndürmüyorsa koşul doğrudur. Anlatımdaki örnekle, dış sorgu Ali, Veli ve Ahmet'i dolaşıyor, iç sorgu ise yalnız Ahmet için bir satır buluyorsa sonuçta Ali ve Veli kalır. İçteki sorgunun neyi seçtiği önemli değildir; burada `NULL` seçilmiştir.

```sql
SELECT fname, lname
FROM employee e
WHERE NOT EXISTS (SELECT NULL FROM department WHERE mgrssn = e.ssn)
  AND NOT EXISTS (SELECT NULL FROM employee e2 WHERE e.ssn = e2.superssn);
```

Yalnız ilk koşul eklendiğinde sonuç 40 satırdan 34 satıra düştü. İç sorgu DEPARTMENT tablosunda `mgrssn`'i dıştaki çalışanın SSN'ine eşit olan satırı arar; böylece herhangi bir departmanın yöneticisi olanlar elenir. İkinci koşul, 2.3'teki Elizabeth sorusuna benzer: EMPLOYEE tablosu ikinci kez (`e2`) kullanılır ve `superssn`'i dıştaki çalışanın SSN'i olan bir çalışan varsa, yani dıştaki çalışan birinin yöneticisiyse, o çalışan elenir.

### 7.2 IN

Örnek: İsmi John olan işçilerin çalıştıkları departmanların isimlerini `IN` kullanarak bulunuz.

```sql
SELECT dname
FROM department
WHERE dnumber IN (SELECT dno FROM employee WHERE fname = 'John');
```

DEPARTMENT tablosunun her satırı için `dnumber`'ın alt sorgunun döndürdüğü kümede olup olmadığına bakılır. Alt sorgu tek başına çalıştırıldığında 5 ve 6 döndü; yani John adlı çalışanlar bu iki departmandadır. Alt sorgu yerine elle `IN (5, 6)` yazıldığında da aynı sonuç alındı; bu, `IN`'e doğrudan değer listesi de verilebildiğini gösterir. Olmayan bir değer yazıldığında o değer için satır dönmez. Aynı soru `IN` olmadan, iki tabloyu `WHERE` ile birleştirerek de çözülebilir.

<!-- BELİRSİZ: Bu örneğin kodu slayt 24'ün küçük önizlemesinden ve altyazıdan alındı; tam kare yok. -->

## 8. Toplama Fonksiyonları

### 8.1 count, sum, max, min, avg

Maaş gibi alanlar üzerinde basit istatistiksel fonksiyonlar doğrudan SQL'e hesaplatılabilir: `count`, `sum`, `max`, `min`, `avg`.

Önce herhangi bir sorgu düşünüldü: Bir departmanın çalışanlarını getiren sorgu 14 satır döndürüyor. Bu satırların kendisi değil yalnızca sayısı lazımsa, `count(*)` 14 satır yerine tek bir alan, yani 14 değerini döndürür. Aynı şekilde `salary` sütununun toplamı, en büyüğü, en küçüğü ve ortalaması alınabilir.

Örnek: Sales departmanında kaç kişinin çalıştığını ve maaşların toplamını, en yükseğini, en düşüğünü ve ortalamasını bulunuz (ekrandan, 00:45:00):

```sql
SELECT count(*),
       sum(salary),
       max(salary),
       min(salary),
       avg(salary),
       (sum(salary) / count(*))
FROM department, employee
WHERE dname = 'Sales' AND dnumber = dno;
```

### 8.2 Tek değer ile çok satırın karışmaması

> **Hocanın vurgusu:** Bu fonksiyonların yanına satır satır değer döndüren bir sütun yazılamaz. Örneğin `SELECT count(*), fname ...` olmaz: `fname` 14 satırdan oluşur, `count(*)` ise tek bir değerdir (14). Sonuç tablosunun kaç satır olacağı düşünülmeli ve SELECT'teki ifadelerin satır sayıları uyuşmalıdır. Yukarıdaki sorguda bütün ifadeler tek değer döndürdüğü için sorun yoktur.

> **Ek bilgi (derste anlatılmadı):** Toplama fonksiyonunun yanında normal bir sütun gösterilmek istenirse `GROUP BY` kullanılır; örneğin `SELECT dno, count(*) FROM employee GROUP BY dno` her departman için bir satır döndürür.

### 8.3 SELECT içinde aritmetik

SELECT içinde matematiksel işlemler de yazılabilir. Ortalama `avg` ile hesaplanabildiği gibi, kendimiz de `sum(salary) / count(*)` yazarak hesaplayabiliriz. Ekrandaki ilk denemede `(sum(salary) / count(*))` ifadesinden sonra fazladan virgül kaldığı için pgAdmin `ERROR: syntax error at or near "FROM"` hatası verdi (ekrandan, 00:45:00). Virgül kaldırılınca sorgu çalıştı; `count(*) * 2` gibi bir çarpım da sorunsuz hesaplandı.

Sonuçta bir fark görüldü: `avg(salary)` ondalıklı (numeric) bir değer döndürürken `sum(salary) / count(*)` yuvarlanmış bir tam sayı verdi. Anlatımdaki açıklama, iki operandın da tam sayı olduğu için sonucun da tam sayı tipinde hesaplanmasıdır. İfadeler istenildiği gibi birleştirilebilir (örneğin bir değeri 3 ile çarpıp 2'ye bölmek). Adı verilmeyen hesaplanmış sütun sonuçta `?column?` başlığıyla görünür; `AS` ile ad verilebilir.

<!-- BELİRSİZ: Derste verilen sütun takma adı altyazıda anlaşılmıyor. -->

> **Ek bilgi (derste anlatılmadı):** PostgreSQL'de iki tam sayının bölümü tam sayıdır ve kesirli kısım atılır. Ondalıklı sonuç için operandlardan biri dönüştürülür; örneğin `sum(salary)::numeric / count(*)` ya da `CAST(sum(salary) AS numeric) / count(*)`. Derste bu dönüştürmenin yolu gösterilmedi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Elizabeth isminde akrabası olan çalışanın yöneticisinin adı ve soyadını bulunuz.

> **Çözüm (derste verildi):**
>
> ```sql
> SELECT e2.fname, e2.lname
> FROM employee e1, dependent, employee e2
> WHERE dependent_name = 'Elizabeth' AND essn = e1.ssn AND e1.superssn = e2.ssn;
> ```
>
> `e1` akrabası Elizabeth olan çalışan, `e2` onun yöneticisidir. Ad ve soyad `e2`'den yazdırılır.

**Soru 2** (ekrandan, 00:25:00): `employee` ve `team` tabloları için ilişki tablosu olarak `team_employee` tablosu oluşturulmak isteniyor. Sütunlar: `tno (numeric(2))`, `essn (char(9))`, `play_time (numeric(2))`. Kısıtlar: (1) İşçilerin tek bir takımda oynama zorunluluğu yoktur, `tno` ve `essn` birlikte birincil anahtar olmalıdır. (2) `tno`, `team` tablosundaki `tnumber`'ı referans almalı; `team`'den bir satır silinince bu satıra ait `tno`'lu satırlar da silinmelidir. (3) `essn`, `employee` tablosundaki `ssn`'i referans almalı; `employee`'den bir satır silinince bu satıra ait `essn`'li satırlar da silinmelidir. (4) Bir çalışan bir takımda 12 haftadan uzun süre oynayamaz.

> **Çözüm (derste verildi):** 3.3'teki `CREATE TABLE team_employee` komutu: `PRIMARY KEY (tno, essn)`, iki `FOREIGN KEY ... ON DELETE CASCADE` ve `CHECK (play_time < 13)`.

**Soru 3** (ekrandan, 00:30:00 dolayı): Maaşı 20.000 ile 40.000 arasında olan çalışanların isimlerini ve maaşlarını gösteren bir görünüm yazınız.

> **Çözüm (derste verildi):** `CREATE VIEW maaslar AS SELECT fname, lname, salary FROM employee WHERE salary BETWEEN 20000 AND 40000;` ve ardından `SELECT * FROM maaslar;`

**Soru 4** (derste sözlü, 00:31:48): 99'a kadar birer birer artan bir dizi oluşturunuz.

> **Çözüm (derste verildi):** `CREATE SEQUENCE seq` ile `MINVALUE`, `MAXVALUE 99` ve `INCREMENT BY 1` tanımlanır; değerler `SELECT nextval('seq');` ile alınır.
<!-- BELİRSİZ: Başlangıç (MINVALUE) değeri doğrulanamadı. -->

**Soru 5** (ekrandan, 00:35:00): OperatingSystems isimli projede çalışan ve Software departmanında olan kişilerin isimlerini küme işlemiyle bulunuz.

> **Çözüm (derste verildi):** 6. bölümdeki iki sorgunun `INTERSECT`'i. Aynı iki sorguyla `UNION` (13 satır), `UNION ALL` (17 satır) ve `EXCEPT` de denendi.

**Soru 6** (ekrandan, 00:40:00): Hiçbir departmanın veya hiçbir çalışanın yöneticisi olmayan çalışanların isimlerini bulunuz.

> **Çözüm (derste verildi):**
>
> ```sql
> SELECT fname, lname
> FROM employee e
> WHERE NOT EXISTS (SELECT NULL FROM department WHERE mgrssn = e.ssn)
>   AND NOT EXISTS (SELECT NULL FROM employee e2 WHERE e.ssn = e2.superssn);
> ```

**Soru 7** (derste sözlü, 00:40:53): İsmi John olan işçilerin çalıştıkları departmanların isimlerini `IN` kullanarak bulunuz.

> **Çözüm (derste verildi):** `SELECT dname FROM department WHERE dnumber IN (SELECT dno FROM employee WHERE fname = 'John');` Alt sorgu 5 ve 6 döndürür.

**Soru 8** (ekrandan, 00:45:00): Sales departmanında kaç kişinin çalıştığını ve maaşların toplamını, en yükseğini, en düşüğünü ve ortalamasını bulunuz.

> **Çözüm (derste verildi):** 8.1'deki sorgu. `count(*)` yanına GROUP BY olmadan `fname` yazılamaz.

## Dersin Toparlaması

Bu laboratuvarda önce aynı tablonun bir sorguda takma adlarla iki kez kullanılabildiği görüldü ve bunun en tipik uygulaması olarak bir çalışanın yöneticisi, `superssn` üzerinden EMPLOYEE tablosunun kendisiyle birleştirilerek bulundu. Ardından tablolar oluşturulurken veri bütünlüğünü koruyan kısıtlar ele alındı: adlı ve adsız PRIMARY KEY tanımları, bileşik birincil anahtar, `ON DELETE CASCADE` ile yabancı anahtarlar, CHECK ve NOT NULL; kısıtların `ALTER TABLE` ile sonradan eklenip silinebildiği gösterildi.

Sonra sık kullanılan sorguları adlandıran görünümler, sıralı sayı üreten diziler, iki sorgunun sonucunu birleştiren küme işlemleri (UNION, INTERSECT, EXCEPT, UNION ALL), alt sorgularla çalışan `NOT EXISTS` ve `IN` ile tek değer döndüren toplama fonksiyonları işlendi. Bütün örnekler şirket veritabanı üzerindeydi. Laboratuvarın sonunda, ilk haftalardaki `INSERT INTO` gibi temel komutların söz dizimini ve bu laboratuvardaki örnekleri soruya bakmadan yazabilmenin iyi bir çalışma yöntemi olduğu söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
