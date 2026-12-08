# Ders 10 Lab Genişletilmiş Notu: PL/pgSQL'de Kayıt Tipi, Cursor, Dizi ve Trigger Tanımları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Geçen Haftanın Tekrarı: PL/pgSQL Fonksiyonları
- 2. RAISE ile Mesaj Yazdırma
- 3. Yeni Tip Tanımlama (CREATE TYPE)
- 4. Cursor (İmleç) Kullanımı
- 5. Kayıt Tipi, Cursor ve Dizi Bir Arada
- 6. Trigger (Tetikleyici) Tanımları
- 7. Trigger Örnekleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Geçen Haftanın Tekrarı: PL/pgSQL Fonksiyonları

Bu laboratuvar oturumunun konusu kayıt (record) tipi, cursor ve trigger tanımlarıdır. Bunlara geçmeden önce bir önceki haftada giriş yapılan PL/pgSQL fonksiyonlarının yazım biçimi hatırlatıldı.

Bir fonksiyon `CREATE` ile başlar. Pratikte `CREATE OR REPLACE FUNCTION` yazılır. Yalnız `CREATE FUNCTION` ile oluşturulmuş bir fonksiyon, gövdesi değiştirildikten sonra yeniden çalıştırılırsa "aynı fonksiyon zaten var" hatası alınır. `REPLACE` sayesinde kodun tamamı seçilip yeniden çalıştırıldığında fonksiyon güncellenir.

Fonksiyona bir ad verilir. Kullanıcıdan parametre alan fonksiyonlarda parametreler, alışılmış programlama dillerinde olduğu gibi parantez içine yazılır. Tek fark sıradır: C ya da Java'da önce tip sonra değişken adı yazılırken burada önce değişken adı, sonra tipi yazılır (`num1 NUMERIC`). Dönüş değeri iki biçimde verilebilir: parantezden sonra `RETURNS tip` yazmak ya da aynı parantez içinde bir virgül daha koyup `OUT` ile döndürülecek değişkeni ve tipini belirtmek.

### 1.1 İki sayının toplamı örneği

Geçen haftaki basit örnek, verilen iki sayının toplamını döndürür (ekrandan, 00:05:00):

```sql
CREATE or REPLACE FUNCTION ornek1 (num1 NUMERIC, num2 NUMERIC)
RETURNS numeric AS $$
DECLARE
toplam NUMERIC;
BEGIN
    toplam :=num1+num2;
    RAISE NOTICE 'sayi1:% , sayi2:%', num1, num2;
    RETURN toplam;
END;
$$ LANGUAGE 'plpgsql';
```

Burada `OUT` kullanılmadığı için dönüş tipi `RETURNS numeric` ile verildi. `AS` sonrasında gövde başlar. Gövde tek tırnak ya da `$$` ile açılıp kapanabilir. Bu fonksiyonun gövdesinde `RAISE NOTICE` metni tek tırnak içinde yazıldığı için gövdeyi tek tırnakla açıp kapamak hata verir; slayttaki not da bunu söyler: "Tek tırnak işaretini (') burada kullanırsak hata verir. Çünkü fonksiyon gövdesinde ' kullanılmış." Bu yüzden `$$` kullanmak daha güvenlidir.

`DECLARE` bölümü, `BEGIN` ile `END` arasındaki asıl işte kullanılacak değişkenlerin tanımlandığı yerdir. Bu örnekte `toplam` adında `NUMERIC` bir değişken tanımlandı. İstenirse burada ilk değer de atanabilir, atanmasa da olur. Gövdede `toplam`, `num1` ile `num2`'nin toplamına eşitlenir ve `RETURN toplam;` ile döndürülür.

## 2. RAISE ile Mesaj Yazdırma

`RAISE` ifadesi ekrana mesaj yazdırır. pgAdmin'de fonksiyon `select ornek1(20,30);` gibi çağrıldığında sonuç Data Output sekmesinde, `RAISE` ile yazılan mesaj ise Messages sekmesinde görünür. Mesaj metnindeki her `%` işaretinin yerine, metinden sonra virgülle sıralanan değişkenler sırayla konur: `'sayi1:% , sayi2:%', num1, num2` ifadesi gönderilen iki değeri yazar.

`RAISE`'den sonra mesajın seviyesi yazılır: `NOTICE`, `INFO`, `WARNING`, `EXCEPTION` gibi. `EXCEPTION` bir hata mesajı döndürür ve çıktıda `ERROR` olarak görünür. `INFO` yazılırsa mesajın başında `INFO`, `WARNING` yazılırsa `WARNING` görünür. Seviye hiç yazılmazsa varsayılan `EXCEPTION`'dır. Derste `NOTICE` kelimesi silinip `RAISE 'sayi1:% , sayi2:%', num1, num2;` çalıştırıldığında Messages sekmesinde `ERROR: sayi1:20 , sayi2:30` ve `SQL state: P0001` görüldü (ekrandan, 00:10:00).

> **Ek bilgi (derste anlatılmadı):** `RAISE EXCEPTION` yalnız mesaj yazdırmaz, fonksiyonun çalışmasını durdurur ve içinde bulunduğu işlemi (transaction) geri alır. Bu yüzden `RAISE EXCEPTION` satırından sonra gelen komutlar çalışmaz.

## 3. Yeni Tip Tanımlama (CREATE TYPE)

Şimdiye kadarki fonksiyonlar tek bir değer döndürüyordu: `RETURN maas` gibi. Oysa bir dönüşte birkaç verinin birlikte olması istenebilir; örneğin bir çalışanın hem adı hem maaşı. Bunun için yeni bir veri tipi, yani bir kayıt (record) tipi tanımlanır.

`RETURNS numeric` dendiğinde dönüş tek bir sayıdır. Ama içinde bir kişinin adı, soyadı ve maaşı bulunan bir tip tanımlanırsa `RETURNS` yanına o tipin adı yazılır ve fonksiyon bu üç veriyi birlikte döndürür. Yazım şöyledir: `CREATE TYPE` yazılır, `INTEGER` ya da `TEXT` gibi hazır tiplerin yanına eklenecek yeni tipe istenen ad verilir, `AS` yazılır ve parantez içinde tipin barındıracağı alanlar ile tipleri sıralanır. Derste verilen örnekte `ürünler` adında, iki tamsayı alanı (miktar1 ve miktar2) olan bir tip tanımlandı. Bu tipte bir değişken, `sayi INTEGER` yazar gibi `depo urunler` biçiminde tanımlanır. <!-- BELİRSİZ: "ürünler" tipinin tanımlandığı slayt karelerde yok; alan adları altyazıdan alındı. -->

Böyle bir tip tanımlandığında, veritabanı sorgularının sonuçları doğrudan bu tipte döndürülebilir.

### 3.1 Hazırlık: çalışan, departman adı ve maaş sorgusu

Örneğe geçmeden önce düz SQL ile bir çalışanın SSN'i verildiğinde adını, çalıştığı departmanın adını ve maaşını bulan sorgu hatırlatıldı. `employee` ve `department` tabloları departman numaraları üzerinden birleştirilir, SSN'i verilen çalışanın adı, departman adı ve maaşı seçilir.

### 3.2 Örnek 2: kayıt tipi döndüren fonksiyon

Soru (ekrandan, 00:15:00): SSN'i parametre olarak verilen çalışanın ismini, çalıştığı departmanın ismini ve maaşını ekrana yazdıran PL/pgSQL bloğunu yazın. Bir ssn vererek fonksiyonu çağırın.

İstenen dönüş üç değerden oluştuğu için önce bu üç alanı içeren bir tip tanımlanır:

```sql
CREATE TYPE yeni_tur AS (isim VARCHAR(15), dep_isim VARCHAR(25), maas INTEGER);

CREATE or REPLACE FUNCTION ornek2 (eno employee.ssn%type)
RETURNS yeni_tur AS $$
DECLARE
    bilgi yeni_tur;
BEGIN
    SELECT fname, dname, salary INTO bilgi
    FROM   employee e, department d
    WHERE  e.dno = d.dnumber AND
           e.ssn = eno;
    RAISE NOTICE 'Calisan ismi: %, departmanin ismi: %, maasi: % TLdir. ',
        bilgi.isim, bilgi.dep_isim, bilgi.maas;
    RETURN bilgi;
END;
$$ LANGUAGE 'plpgsql';
```

Dikkat edilecek noktalar:

- `CREATE TYPE` fonksiyon bloğunun içinde değil, dışında yazılır. Bu yüzden aynı tip başka fonksiyonlarda da kullanılabilir.
- Parametre `eno` adını alır. Tipi `INTEGER` ya da `NUMERIC` diye yazmak yerine `employee.ssn%type` olarak verilir; bu, "employee tablosundaki ssn sütununun tipi neyse onu al" demektir. Tipten emin olunmayan durumlarda faydalıdır, veritabanı tipi kendisi belirler.
- Dönüş tipi `yeni_tur`'dur. `DECLARE` bölümünde sonuç için `bilgi` adında `yeni_tur` tipinde bir değişken tanımlanır.
- Gövdede iki tablo departman numarası üzerinden birleştirilir, `ssn`'i parametreye eşit olan kaydın `fname`, `dname` ve `salary` değerleri `INTO bilgi` ile bu değişkene atanır. `bilgi` artık üç değer tutabilen bir değişkendir.
- `RAISE NOTICE` metnindeki üç `%` yerine sırasıyla `bilgi.isim`, `bilgi.dep_isim`, `bilgi.maas` yazılır. Son olarak `bilgi` döndürülür.

Fonksiyon `SELECT ornek2(<ssn>);` ile çağrılır. Silmek için `DROP FUNCTION` yazılır, ardından fonksiyon adı ve parantez içinde parametre tipi verilir.

## 4. Cursor (İmleç) Kullanımı

Bir sorgunun sonucu bir tablo olarak döndüğünde, bu tablonun satırları tek tek okunup her satır üzerinde işlem yapılmak istenebilir: bir satırdaki değerin bir sınırdan küçük ya da büyük olup olmadığına bakmak gibi. Bunun için cursor kullanılır. Tanımı, `DECLARE` bölümünde cursor'a bir ad verip `CURSOR FOR` yazmak ve ardından sorguyu yazmaktır.

### 4.1 Örnek 3: departmandaki çalışanların isimleri

Soru (ekrandan, 00:20:00): Numarası verilen bir departmandaki çalışanların isimlerini bulan bir fonksiyon yazınız. Bir departman numarası vererek fonksiyonu çağırınız.

```sql
CREATE or REPLACE FUNCTION ornek3 (dnum NUMERIC)
RETURNS void AS $$
DECLARE
    yeni_cur CURSOR FOR SELECT fname, lname
                        FROM   employee
                        WHERE  dno = dnum;
BEGIN
    FOR satir IN yeni_cur LOOP
        RAISE INFO 'Employee name is % %', satir.fname, satir.lname;
    END LOOP;
END;
$$ LANGUAGE 'plpgsql';

SELECT ornek3(6);
DROP FUNCTION ornek3(numeric);
```

Fonksiyon `dnum` adında bir departman numarası alır ve sonucu mesaj olarak yazar. `DECLARE` bölümünde `yeni_cur` adında bir cursor tanımlanır. `CURSOR FOR` sonrasında yazılan sorgu, cursor'ın gezeceği tabloyu belirler: `employee` tablosundan, verilen departmandaki kişilerin ad ve soyadı, iki sütunlu bir tablo.

Satırları tek tek okumak için cursor bir `FOR` döngüsüne konur. `satir`, döngüdeki imleç gibi düşünülebilir: her turda `yeni_cur`'un bir sonraki satırını gösterir. `LOOP` ile `END LOOP` arasına her turda yapılacak iş yazılır; burada her satırdaki `fname` ve `lname` değerleri `RAISE INFO` ile yazdırılır.

Cursor'ın döndürdüğü tabloda daha çok sütun olabilir ve satırlar üzerinde daha karmaşık işler yapılabilir. Örneğin maaşlar da seçilirse `satir.salary` ile maaşa erişilir; `IF satir.salary < ...` gibi koşullarla belli satırlar listelenebilir, hatta döngü içinde güncelleme işlemleri yapılabilir.

### 4.2 Örnek 4: SUM() kullanmadan toplam maaş

Soru (ekrandan, 00:25:00): Departman numarası verilen bir departmandaki çalışanların toplam maaşını `SUM()` fonksiyonundan yararlanmadan bulan bir fonksiyon yazınız.

`SUM` ile bu iş `SELECT SUM(salary) FROM employee WHERE dno = ...` sorgusuyla tek satırda yapılırdı. Burada ise bir toplam maaş değişkeni tutulur ve ilgili departmandaki maaşlar alt alta listelenip her döngü turunda bu değişkene eklenir:

```sql
CREATE FUNCTION ornek4 (dnum NUMERIC)
RETURNS NUMERIC AS $$
DECLARE
    toplam_maas NUMERIC;
    curs CURSOR FOR SELECT salary FROM employee WHERE dno = dnum;
BEGIN
    toplam_maas := 0;
    FOR satir IN curs LOOP
        toplam_maas := toplam_maas + satir.salary;
    END LOOP;
    RETURN toplam_maas;
END;
$$ LANGUAGE 'plpgsql';

SELECT ornek4(6);
DROP FUNCTION ornek4(numeric);
```

Dönüş tipi sayısal bir toplam olduğu için `NUMERIC`'tir. `DECLARE` bölümünde hem sonuç değişkeni `toplam_maas` hem de departmandaki maaşları getiren `curs` cursor'ı tanımlanır. Gövdede önce `toplam_maas := 0` yapılır; sonra her satırda `toplam_maas`, o anki değeri artı o satırın `salary` değeri olarak güncellenir. Cursor'ın tablosu bitince döngüden çıkılır ve toplam döndürülür.

### 4.3 Aynı örnek OUT ile

`OUT`'un amacı `RETURN` yazma zahmetinden kurtarmaktır. Bir önceki sürümde parametre parantezi yalnız departman numarasıyla kapatılmış, `RETURNS NUMERIC` yazılmış, toplam değişkeni `DECLARE` bölümünde tanımlanmış ve sonda döndürülmüştü. `OUT` sürümünde ise parantez içine toplam maaşı tutacak değişken `OUT` ve tipi `NUMERIC` ile yazılır. Bu yazıldığı anda fonksiyon hangi tipte hangi değişkeni döndüreceğini bilir; değişkenin son değeri otomatik döner ve sonda `RETURN` yazmaya gerek kalmaz. Cursor ve döngü kısmı aynıdır. <!-- BELİRSİZ: OUT'lu sürümün slaytı karelerde yok; OUT değişkeninin adı altyazıda bozuk ("samsal"). -->

## 5. Kayıt Tipi, Cursor ve Dizi Bir Arada

### 5.1 Örnek 5: maaşı verilen değere tam bölünen çalışanlar

Soru (ekrandan, 00:30:00): Numarası verilen bir projede çalışanların maaşları verilen bir değere tam bölünebiliyorsa, o kişilerin ad, soyad ve maaş bilgilerini `HAVING` fonksiyonu kullanmadan listeleyen ve geri döndüren fonksiyonu yazınız.

Fonksiyon iki parametre alır: proje numarası ve bölen. Mantık şudur: `works_on` tablosunda proje numaraları vardır; verilen projede çalışan kişilerin maaşları getirilir, her maaşın verilen değere (10, 20, 30 gibi) tam bölünüp bölünmediğine bakılır, bölünüyorsa o kişi sonuca eklenir. Döndürülecek bilgi ad, soyad ve maaş olduğu için önce bir tip tanımlanır. Sonuçta birden çok çalışan olabileceği için fonksiyon tek bir `calisan` değil, `calisan` tipinde bir dizi döndürür.

```sql
CREATE TYPE calisan AS (isim varchar(15), soyisim varchar(15), maas integer);

CREATE OR REPLACE FUNCTION calisan_listele(pnum project.pnumber%TYPE, bolen integer)
RETURNS calisan[] AS '
DECLARE
    emp_cursor CURSOR FOR SELECT fname, lname, salary FROM employee, works_on
                          WHERE ssn = essn AND pno = pnum;
    cal calisan[];
    i integer;
BEGIN
    i := 1;
    FOR emp_record IN emp_cursor LOOP
        IF emp_record.salary % bolen = 0 THEN
            cal[i] = emp_record;
            i := i + 1;
        END IF;
    END LOOP;
    RETURN cal;
END;
' LANGUAGE 'plpgsql';

SELECT calisan_listele('61',16);
DROP FUNCTION calisan_listele(project.pnumber%TYPE, integer);
```

(ekrandan, 00:30:00 ve 00:35:00)

Adım adım:

- `calisan` tipi `isim`, `soyisim` (ikisi de `varchar`) ve `maas` (`integer`) alanlarını içerir.
- `RETURNS calisan[]`, fonksiyonun `calisan` tipindeki verileri tutan bir dizi döndüreceğini söyler.
- `emp_cursor`, `employee` ve `works_on` tablolarını SSN üzerinden (`ssn = essn`) eşleyerek verilen projedeki çalışanların `fname`, `lname`, `salary` değerlerini getirir.
- `cal calisan[];` sonuç dizisidir. `i integer;` dizinin indisini tutan sayaçtır; dizinin kaçıncı elemanına yazılacağını gösterir.
- PL/pgSQL'de dizi indisleri 1'den başlar, 0'dan değil. Slayttaki not: "an array of n elements starts with array[1] and ends with array[n]". Bu yüzden `i := 1` ile başlanır.
- Döngüde her `emp_record` satırı için `salary % bolen = 0` kontrol edilir. Tam bölünmek, kalanın sıfır olması demektir.
- Koşul sağlanırsa satır `cal[i]` konumuna yazılır (ad, soyad, maaş) ve `i` bir artırılır; böylece bir sonraki uygun kayıt dizinin bir sonraki elemanına yazılır.
- Koşul sağlanmazsa hiçbir şey yazılmaz ve `i` artmaz. Cursor bir sonraki satıra geçer, ama dizide hâlâ aynı boş konum için eleman aranır.
- `IF` bloğu `END IF`, döngü `END LOOP` ile kapanır. Sonda dizi döndürülür.

Bu slaytta gövde `$$` yerine tek tırnakla açılıp kapanmıştır; gövdede tek tırnak geçmediği için bu sorun çıkarmaz.

**Soru:** `i` indisini artırma satırı `IF` bloğu bittikten sonra mı yazılmalıydı? **Cevap:** Hayır. Yalnız maaş bölene tam bölünüyorsa o kayıt dizinin sıradaki elemanına konur ve indis artırılır. Bölünmüyorsa cursor tablonun bir alt satırına geçer, ama dizinin hâlâ aynı (örneğin ikinci) konumuna eleman aranmaktadır; bu yüzden indis artırılmaz.

## 6. Trigger (Tetikleyici) Tanımları

Trigger'lar, veritabanında bir değişiklik yapıldığında, bu değişiklikten önce ya da sonra tetiklenip başka bir yerde başka bir iş yapılması istenen durumlarda kullanılır. Yani "bir işlem yaptığımda git şurada da şunu yap" demenin yoludur. Tetikleyen işlemler, tabloları değiştiren DML komutlarıdır: `INSERT`, `UPDATE`, `DELETE`. Bu işlemlerden önce ya da sonra ne olacağı trigger ile veritabanına söylenir.

### 6.1 CREATE TRIGGER

Veritabanında yeni bir şey oluştururken her zaman olduğu gibi `CREATE` ile başlanır: `CREATE TRIGGER` yazılır ve trigger'a bir ad verilir. Ardından trigger'ın ne zaman çalışacağı (`BEFORE` ya da `AFTER`), hangi olayda çalışacağı (`INSERT`, `UPDATE`, `DELETE`) ve hangi tabloda çalışacağı (`ON tablo`) yazılır. Son olarak `EXECUTE PROCEDURE` ile çalıştırılacak trigger fonksiyonu verilir. Yani her trigger'ın mutlaka bir fonksiyonu vardır ve trigger, bu fonksiyonun içindeki işi yapar.

Kalıp, derste anlatılana göre şöyledir:

```sql
CREATE TRIGGER trigger_adi
BEFORE | AFTER  INSERT | UPDATE | DELETE
ON tablo_adi
FOR EACH ROW | FOR EACH STATEMENT
EXECUTE PROCEDURE trig_fonk();
```

<!-- BELİRSİZ: CREATE TRIGGER kalıbının slaytı karelerde yok; kalıp sözlü anlatımdan kuruldu. -->

`FOR EACH STATEMENT` yazılırsa trigger SQL ifadesi başına yalnız bir kez çalışır. `FOR EACH ROW` yazılırsa etkilenen her satır için ayrı ayrı çalışır. Derste örneklerin hepsinde `FOR EACH ROW` kullanıldı, çünkü bir sorgu birden çok satırı etkileyebilir ve fonksiyonun her satır için çalışması istenir.

### 6.2 Trigger fonksiyonu

Trigger fonksiyonu normal bir fonksiyon gibi `CREATE OR REPLACE FUNCTION` ile tanımlanır, ama dönüş tipi her zaman `TRIGGER`'dır (ekrandan, 00:40:00):

```sql
CREATE OR REPLACE FUNCTION trig_fonk()
RETURNS TRIGGER AS '
BEGIN
    Statements;
    [ RETURN [NULL | OLD | NEW]; ]
END;
' LANGUAGE 'plpgsql';
```

Slayttaki nota göre trigger fonksiyonları parametre almaz ve trigger döndürür. `BEGIN` ile `END` arasına trigger tetiklendiğinde yapılacak işler yazılır. Üç dönüş seçeneği vardır: `NULL` (değişiklik yapılmaz), `OLD` (eski değer döndürülür, yani eski hâlinde bırakılır) ve `NEW` (yeni değer döndürülür). Örneğin insert işleminde şartlar sağlanıyorsa `NEW` döndürülür; bir update istenen şartları sağlamıyorsa `OLD` döndürülerek eski değerin kalması istenir.

`NEW` ve `OLD` trigger'larda kullanılan anahtar kelimelerdir. `INSERT`'te yalnız yeni değer (`NEW`), `DELETE`'te yalnız giden değer (`OLD`) vardır. `UPDATE`'te ikisi de vardır: değişmeden önceki değer `OLD`, değiştikten sonraki değer `NEW`'dir.

Trigger'ı silmek iki adımlıdır: hem `DROP TRIGGER` ile trigger, hem de `DROP FUNCTION` ile trigger fonksiyonu silinir.

> **Ek bilgi (derste anlatılmadı):** PostgreSQL'de `BEFORE ... FOR EACH ROW` trigger'ında `NULL` döndürmek o satır için işlemi sessizce atlar, `NEW` döndürmek işlemi (gerekirse değiştirilmiş satırla) sürdürür. `AFTER` trigger'larının dönüş değeri ise dikkate alınmaz; işlem zaten yapılmıştır. Yeni PostgreSQL sürümlerinde `EXECUTE PROCEDURE` yerine `EXECUTE FUNCTION` yazımı da kabul edilir.

## 7. Trigger Örnekleri

### 7.1 Örnek 6: yalnız mesai gün ve saatlerinde insert

Soru: Yalnız tatil günleri dışında ve mesai saatleri içinde `employee` tablosuna insert yapılmasına izin veren trigger'ı yazın. Yani insert'in yapıldığı an alınacak, hafta içi ve mesai saati dışında ise insert yapılmayacaktır.

Kontrol insert'ten önce yapılmalıdır: `INSERT INTO ... VALUES ...` çalıştırıldığında, kayıt daha veritabanına yazılmadan trigger çalışmalıdır. Bu yüzden trigger `BEFORE INSERT` olarak, `ON employee` ve `FOR EACH ROW EXECUTE PROCEDURE` ile tanımlanır. <!-- BELİRSİZ: Örnek 6'nın CREATE TRIGGER satırı karelerde yok; trigger adı bilinmiyor. -->

Trigger fonksiyonu (ekrandan, 00:45:00):

```sql
CREATE FUNCTION trig_fonk_ornek6()
RETURNS TRIGGER AS $$
BEGIN
    IF ( to_char(now(), 'DY') in ('SAT', 'SUN') OR
         to_char(now(), 'HH24') not between '08' and '18') THEN
        RAISE EXCEPTION 'Sadece mesai günlerinde ve mesai saatlerinde insert yapabilirsiniz.';
        RETURN null;
    ELSE
        RETURN new;
    END IF;
END;
$$ LANGUAGE 'plpgsql';
```

`now()` o anki tarih ve zamanı verir; `to_char(now(), 'DY')` günün kısaltmasını (`SAT`, `SUN` gibi), `to_char(now(), 'HH24')` 0-24 biçiminde saati verir. Bu biçim kodlarının ayrıntısı PostgreSQL belgelerinde bulunur. `IF` koşuluna istenmeyen durum yazılır: gün cumartesi ya da pazarsa veya saat 08 ile 18 arasında değilse işlem yapılmaz ve hata mesajı döndürülür. Bu durumların dışındaysa `RETURN new` ile insert gerçekleştirilir.

Trigger, bir insert ifadesi çalıştırıldığı anda tetiklenir; şartlar uygunsa insert yapılır, değilse yapılmaz.

> **Ders sonrası not:** Slaytta `RAISE EXCEPTION` satırından sonra `RETURN null;` vardır. `RAISE EXCEPTION` fonksiyonu orada durdurup insert'i hatayla iptal ettiği için `RETURN null;` satırına büyük olasılıkla hiç ulaşılmaz; işlemi engelleyen `RAISE EXCEPTION`'dır. Ayrıca `between '08' and '18'` sınırları kapsadığı için saat değeri `18` olan 18:00-18:59 aralığı da büyük olasılıkla izinli sayılır.

### 7.2 Örnek 7: departman numarası değişince çalışanları güncelleme

Soru: `department` tablosunda `dnumber` kolonundaki değer değişince `employee` tablosunda da `dno` kolonunun değişmesini sağlayan trigger'ı yazın.

Şirket veritabanında (company_db) `department` tablosundaki departman numaraları `employee.dno` gibi başka tablolardaki sütunlar tarafından gösterilir (ekrandan, 00:50:00). Örneğin Research departmanının numarası 5 iken, yalnız `department` tablosunda 15 yapılırsa 5 numaralı departmanda görünen çalışanların departmanı boşa düşer; öyle bir departman artık yoktur. Bunu önlemek için şemada baştan kısıtlar (constraint) tanımlanmıştır; company_db'nin şema dosyası incelendiğinde bu kısıtlar görülür ve bu yüzden veritabanı `dnumber`'ı doğrudan değiştirmeye izin vermez.

Soruda istenen, numara değişince ilgili yerlerin de güncellenmesidir. Ama önce bu kısıtlar kaldırılmalıdır, yoksa hiçbir değişiklik yaptırılmaz. Departman numarasıyla ilgili company_db'de üç tabloda tanımlı üç kısıt vardır; her birinin bir adı vardır ve `ALTER TABLE ... DROP CONSTRAINT kisit_adi;` ile tek tek silinir. Kısıtlar silinince `department.dnumber` değiştirilebilir, ama diğer tablolardaki numaralar değişmez. Soruda yalnız `employee` tablosu istendiği için trigger yalnız onu günceller. <!-- BELİRSİZ: Kısıtların adları ve hangi üç tabloda oldukları karelerde yok; altyazıda yalnız "üç tablo" deniyor (büyük olasılıkla employee, project ve dept_locations). -->

Burada yapılan işlem `department` üzerinde bir `UPDATE`'tir ve `employee`'nin güncellenmesi bu değişiklikten sonra yapılmalıdır. Bu yüzden trigger `AFTER UPDATE ON department FOR EACH ROW EXECUTE PROCEDURE ...` olarak tanımlanır. Trigger, örneğin "departman numarası şu olanın numarasını bu yap" diyen bir `UPDATE department ...` sorgusuyla tetiklenir.

Fonksiyonun gövdesi, anlatıma göre şu mantıktadır:

```sql
-- sözlü anlatımdan kuruldu, slayt karelerde yok
CREATE FUNCTION trig_fonk_ornek7()
RETURNS TRIGGER AS $$
BEGIN
    UPDATE employee
    SET    dno = new.dnumber
    WHERE  dno = old.dnumber;
    RETURN new;
END;
$$ LANGUAGE 'plpgsql';
```

<!-- BELİRSİZ: Örnek 7'nin slaytı karelerde yok; fonksiyon adı ve tam yazım doğrulanamadı. -->

`new.dnumber` set edilmek istenen yeni değer, `old.dnumber` eski değerdir. Örneğin numara 5'ten 2'ye değiştirildiyse `employee` tablosunda `dno`'su 5 olan herkesin `dno`'su 2 yapılır. Böylece `department`'a yapılan güncelleme `employee`'ye de yansır.

### 7.3 Örnek 8: maaş indirimi ve %10'dan fazla zam yasağı

Soru: Maaş inişine ve %10'dan fazla maaş artışına izin vermeyen trigger'ı yazın.

Maaşlar `employee` tablosunun `salary` sütunundadır, olay bir güncellemedir ve şartların güncellemeden önce kontrol edilmesi gerekir. Bu yüzden trigger `BEFORE UPDATE ON employee FOR EACH ROW EXECUTE PROCEDURE ...` olarak tanımlanır.

Trigger fonksiyonu (ekrandan, 00:55:00):

```sql
CREATE FUNCTION trig_fonk_ornek8()
RETURNS TRIGGER AS $$
BEGIN
    IF( old.salary > new.salary OR new.salary>1.1*old.salary) THEN
        RAISE EXCEPTION 'Maasi dusuremezsiniz ve %%10dan fazla zam yapamazsınız.';
        RETURN old;
    ELSE
        RETURN new;
    END IF;
END;
$$ LANGUAGE 'plpgsql';
```

Trigger örneğin tablodaki bütün maaşlara %12 zam yapan bir `UPDATE employee SET salary = ...` ifadesiyle tetiklenir. Her satır için eski maaş (`old.salary`) ve yapılmak istenen yeni maaş (`new.salary`) karşılaştırılır. Eski maaş yeniden büyükse (maaş düşürülmeye çalışılıyorsa) ya da yeni maaş eskisinin 1,1 katından büyükse (%10'dan fazla zam) hata mesajı verilir ve işlem yapılmaz; değer eski hâlinde kalır. Bunların dışında `RETURN new` ile güncelleme yapılır. Mesaj metnindeki `%%` ifadesi, `%`'nin yer tutucu değil gerçek yüzde işareti olarak yazılmasını sağlar.

Sayısal kontrol (eski maaş 1000 için, ara adım eklendi): 900 reddedilir (düşüş), 1000 ve 1050 kabul edilir, 1100 sınırda kabul edilir ($1100 > 1{,}1 \times 1000$ yanlıştır), %12 zamla 1120 reddedilir.

> **Ders sonrası not:** Slaytta `RAISE EXCEPTION`'dan sonra `RETURN old;` vardır. `RAISE EXCEPTION` işlemi hatayla iptal ettiği için güncelleme bu yüzden gerçekleşmez; `RETURN old;` satırına büyük olasılıkla hiç ulaşılmaz. Hata vermeden eski değeri korumak istenseydi `RAISE` kullanmadan yalnız `RETURN old;` (ya da satırı atlamak için `RETURN NULL;`) yazılabilirdi.

Silme işleminde trigger adı ve tanımlı olduğu tablo ile `DROP TRIGGER`, trigger fonksiyonu ile `DROP FUNCTION` yazılır.

### 7.4 Örnek 9: departmanların toplam maaşını güncel tutma

Soru (ekrandan, 01:00:00): Departman tablonuza `salary` ile aynı tipte `total_salary` kolonu ekleyin. `employee` tablosunda maaş sütununda değişiklik olduğunda `department` tablosundaki `total_salary` kolonunda gerekli güncellemeyi yapacak trigger'ı yazınız.

Amaç, her departman satırında o departmandaki çalışanların toplam maaşının tutulmasıdır. Bu bilgi, maaşları ve departman numaralarını içeren `employee` tablosundan hesaplanır. Önce sütun eklenmelidir; tablo yapısı `ALTER TABLE` ile değiştirilir. Sütun önce 0 değeriyle eklenir, sonra her departmanın toplamı yazılır:

```sql
ALTER TABLE department ADD COLUMN total_salary INTEGER default 0;

UPDATE department
SET total_salary = (SELECT SUM(salary) FROM employee WHERE dno = dnumber);
```

Alt sorgu, güncellenen her departman satırı için `dno`'su o satırın `dnumber`'ına eşit olan çalışanların maaş toplamını bulur.

Slaytta ardından şu soru soruldu: "Yazılacak triggerda insert? update? delete? hangisi veya hangileri olmalı?" Cevap üçünün de olmasıdır. Maaş sütunundaki değişiklik bir maaşın güncellenmesiyle (`UPDATE`), yeni bir çalışanın eklenmesiyle (`INSERT`, yeni bir maaş değeri gelir) ya da bir çalışanın silinmesiyle (`DELETE`) olabilir. Bu işlemler artık yapılmış olduğu için trigger `AFTER` olmalıdır:

```sql
-- sözlü anlatımdan kuruldu
CREATE TRIGGER ...
AFTER INSERT OR UPDATE OR DELETE
ON employee
FOR EACH ROW EXECUTE PROCEDURE trig_fonk_ornek9();
```

<!-- BELİRSİZ: Örnek 9'un CREATE TRIGGER slaytı karelerde yok; trigger adı bilinmiyor. -->

Trigger üç farklı yoldan tetiklenebildiği için fonksiyonun hangi işlemin geldiğini bilmesi gerekir. Bunun için `TG_OP` (trigger operation) kullanılır (ekrandan, 01:05:00):

```sql
CREATE FUNCTION trig_fonk_ornek9()
RETURNS TRIGGER AS $$
BEGIN
    IF (TG_OP = 'DELETE') THEN
        update department
        set    total_salary=total_salary-old.salary
        where  dnumber=old.dno;
    ELSIF (TG_OP = 'UPDATE') THEN
        update department
        set    total_salary=total_salary-old.salary+new.salary
        where  dnumber=old.dno;
    ELSE
        update department
        set    total_salary=total_salary+new.salary
        where  dnumber=new.dno;
    END IF;
    RETURN new;
END;
$$ LANGUAGE 'plpgsql';
```

- `DELETE`: silinen çalışanın departmanı (`old.dno`) bulunur ve giden maaş (`old.salary`) o departmanın toplamından çıkarılır. Silmede yalnız eski değer vardır.
- `UPDATE`: ilgili departmanın toplamından eski maaş çıkarılır, yeni maaş eklenir. Güncellemede hem eski hem yeni değer kullanılır.
- `ELSE` kalan tek durumdur, yani `INSERT`: yeni çalışanın departmanı (`new.dno`) bulunur ve gelen maaş (`new.salary`) toplama eklenir. Eklemede yalnız yeni değer vardır.

**Soru:** Fonksiyonun sonunda `RETURN new` yazılıyor, ama `DELETE` durumunda `OLD` kullanılacağı söylendi. `RETURN new` silme için de geçerli mi, bu dönüş hepsi için mi? **Cevap:** Hoca, `RETURN new`'ün bütün durumlar için en son yapılan işlemi uygula anlamına geldiğini, `RETURN null` denirse bu işlemlerin hiç gerçekleşmeyeceğini söyledi.

> **Ders sonrası not:** Hoca `RETURN null` denirse işlemlerin gerçekleşmeyeceğini söyledi. Bu trigger `AFTER` trigger'ı olduğu için PostgreSQL'de dönüş değeri büyük olasılıkla dikkate alınmaz: `NULL`, `OLD` ya da `NEW` döndürmek sonucu değiştirmez ve fonksiyondaki `UPDATE department` komutları her durumda çalışır. Dönüş değerinin işlemi durdurma etkisi yalnız `BEFORE ... FOR EACH ROW` trigger'larında vardır.

> **Ek bilgi (derste anlatılmadı):** `UPDATE` dalında yalnız `old.dno` departmanı güncellenir. Bir çalışanın departmanı da değiştirilirse (`old.dno` ile `new.dno` farklıysa) yeni maaş yanlış departmana eklenmiş olur; bu durumda eski departmandan `old.salary` çıkarılıp yeni departmana (`new.dno`) `new.salary` eklenmesi gerekir.

**Soru:** Teori dersinde trigger'lar ayrı bir fonksiyon olarak değil, doğrudan `CREATE TRIGGER` içinde tanımlanmış ve bir `WHEN ... IS NOT NULL` gibi koşul kontrolü yapılmıştı. Burada neden hiç kullanılmadı? **Cevap:** PostgreSQL'de yazım bu şekildedir: trigger tanımlanır, çalıştıracağı fonksiyon verilir ve işler o fonksiyonun içinde yapılır. Farklı veritabanı sistemlerinde yazım farklı olabilir.

Ders sonunda bir soru üzerine `FOR EACH STATEMENT` ile `FOR EACH ROW` farkı yeniden hatırlatıldı: örneklerde `FOR EACH ROW` kullanıldı, çünkü trigger etkilenen her satır için ayrı çalışmalıdır; `FOR EACH STATEMENT` ise ifade başına bir kez çalışır.

## Örnek Sorular

1. (ekrandan, 00:15:00) SSN'i parametre olarak verilen çalışanın ismini, çalıştığı departmanın ismini ve maaşını ekrana yazdıran PL/pgSQL bloğunu yazın. Bir ssn vererek fonksiyonu çağırın.
   > **Çözüm:** Bölüm 3.2'deki `yeni_tur` tipi ve `ornek2` fonksiyonu.

2. (ekrandan, 00:20:00) Numarası verilen bir departmandaki çalışanların isimlerini bulan bir fonksiyon yazınız. Bir departman numarası vererek fonksiyonu çağırınız.
   > **Çözüm:** Bölüm 4.1'deki `ornek3`; `yeni_cur` cursor'ı ve `RAISE INFO` ile her satırın adı ve soyadı yazdırılır, `SELECT ornek3(6);` ile çağrılır.

3. (ekrandan, 00:25:00) Departman numarası verilen bir departmandaki çalışanların toplam maaşını `SUM()` fonksiyonundan yararlanmadan bulan bir fonksiyon yazınız.
   > **Çözüm:** Bölüm 4.2'deki `ornek4`; cursor ile `toplam_maas := toplam_maas + satir.salary`.

4. (ekrandan, 00:30:00) Numarası verilen bir projede çalışanların maaşları verilen bir değere tam bölünebiliyorsa, o kişilerin ad, soyad ve maaş bilgilerini `HAVING` fonksiyonu kullanmadan listeleyen ve geri döndüren fonksiyonu yazınız.
   > **Çözüm:** Bölüm 5.1'deki `calisan` tipi ve `calisan_listele` fonksiyonu; `salary % bolen = 0` olan kayıtlar `cal[i]` dizisine yazılır.

5. (derste sözlü, 00:41:06) Yalnız tatil günleri dışında ve mesai saatleri içinde `employee` tablosuna insert yapılmasına izin veren trigger'ı yazın.
   > **Çözüm:** Bölüm 7.1; `BEFORE INSERT` trigger ve `trig_fonk_ornek6`.

6. (derste sözlü, 00:46:11) `department` tablosunda `dnumber` değeri değişince `employee` tablosunda `dno` değerinin de değişmesini sağlayan trigger'ı yazın.
   > **Çözüm:** Bölüm 7.2; önce ilgili kısıtlar kaldırılır, `AFTER UPDATE ON department` trigger'ı `UPDATE employee SET dno = new.dnumber WHERE dno = old.dnumber` yapar.

7. (derste sözlü, 00:53:29) Maaş inişine ve %10'dan fazla maaş artışına izin vermeyen trigger'ı yazın.
   > **Çözüm:** Bölüm 7.3; `BEFORE UPDATE ON employee` ve `old.salary > new.salary OR new.salary > 1.1*old.salary` koşulu.

8. (ekrandan, 01:00:00) Departman tablosuna `total_salary` kolonu ekleyip `employee` maaşları değiştiğinde bu kolonu güncelleyen trigger'ı yazınız. Yazılacak trigger'da insert, update, delete'ten hangisi ya da hangileri olmalı?
   > **Çözüm:** Üçü de: `AFTER INSERT OR UPDATE OR DELETE ON employee`; fonksiyon `TG_OP` ile durumu ayırır (Bölüm 7.4).

## Dersin Toparlaması

Bu laboratuvarda PL/pgSQL fonksiyonlarının üzerine üç yeni araç eklendi. `CREATE TYPE` ile birden çok alanı olan kayıt tipleri tanımlanarak bir fonksiyonun tek dönüşte birkaç değer, hatta `tip[]` ile bir dizi döndürmesi sağlandı; PL/pgSQL dizilerinin 1'den başladığı vurgulandı. Cursor ile bir sorgunun sonucu satır satır gezilerek koşullu işlemler ve `SUM()` kullanmadan toplama gibi işler yapıldı; `OUT` parametresinin `RETURN` yazma gereğini ortadan kaldırdığı hatırlatıldı.

Son bölümde trigger'lar anlatıldı. PostgreSQL'de bir trigger, `RETURNS TRIGGER` olan bir fonksiyon ile bu fonksiyonu `BEFORE` ya da `AFTER`, `INSERT`/`UPDATE`/`DELETE` olaylarına ve bir tabloya bağlayan `CREATE TRIGGER` ifadesinden oluşur. `NEW` ve `OLD` ile yeni ve eski satır değerlerine erişildi; işlemi engelleyen kontroller `BEFORE`, başka tabloları güncel tutan işler `AFTER` trigger'larıyla yazıldı; birden çok olaya bağlı trigger'da hangi olayın geldiği `TG_OP` ile ayırt edildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
