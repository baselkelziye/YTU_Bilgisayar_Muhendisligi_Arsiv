# Ders 10 Lab Çalışma Özeti: PL/pgSQL'de Kayıt Tipi, Cursor, Dizi ve Trigger Tanımları

## Genel Konular

- Geçen haftanın tekrarı: PL/pgSQL fonksiyon yapısı
  - Fonksiyon `CREATE OR REPLACE FUNCTION ad(parametreler) RETURNS tip AS $$ DECLARE ... BEGIN ... END; $$ LANGUAGE 'plpgsql';` kalıbıyla yazılır.
  - `REPLACE` sayesinde gövde değiştirildiğinde fonksiyon yeniden çalıştırılarak güncellenir; yalnız `CREATE FUNCTION` ile ikinci kez oluşturmak hata verir.
  - Parametrelerde önce değişken adı, sonra tipi yazılır (`num1 NUMERIC`).
  - Dönüş değeri `RETURNS` yerine parantez içinde `OUT` parametresi olarak da tanımlanabilir.
  - Gövde `$$ ... $$` arasına yazılır; gövdede tek tırnak kullanıldığı için tek tırnakla açıp kapamak hata verir (ekrandan, 00:05:00).
  - `DECLARE` bölümünde gövdede kullanılacak değişkenler tanımlanır, atama `:=` ile yapılır.
- `RAISE` ile ekrana mesaj yazdırma
  - `RAISE NOTICE 'sayi1:% , sayi2:%', num1, num2;` biçiminde her `%` yerine sıradaki değişken konur (ekrandan, 00:05:00).
  - Mesaj seviyeleri: `NOTICE`, `INFO`, `WARNING`, `EXCEPTION` vb.
  - Seviye yazılmazsa varsayılan `EXCEPTION` olur ve mesaj `ERROR` olarak döner (ekrandan, 00:10:00).
- Yeni tip (kayıt tipi) tanımlama: `CREATE TYPE`
  - Bir `RETURN` ifadesinde birden çok değeri (ör. ad, departman adı, maaş) birlikte döndürmek için kullanılır.
  - `CREATE TYPE tip_adi AS (alan1 tip1, alan2 tip2, ...);` ile tanımlanır.
  - Fonksiyon bloğunun dışında tanımlanır, bu yüzden birden çok fonksiyonda kullanılabilir.
  - Tanımlanan tip, `INTEGER` gibi değişken ve dönüş tipi olarak yazılır (`bilgi yeni_tur;`, `RETURNS yeni_tur`).
- Cursor (imleç)
  - Bir sorgunun döndürdüğü tabloyu satır satır okumak için kullanılır.
  - `DECLARE` bölümünde `cursor_adi CURSOR FOR SELECT ...;` ile tanımlanır.
  - `FOR satir IN cursor_adi LOOP ... END LOOP;` ile her satır gezilir, sütunlara `satir.sutun` ile erişilir.
  - Satır üzerinde koşul (`IF`) kontrolü, birikimli toplama, hatta güncelleme yapılabilir.
- PL/pgSQL'de dizi
  - `cal calisan[];` gibi bir tipin dizisi tanımlanabilir, fonksiyon `RETURNS calisan[]` ile dizi döndürebilir.
  - Dizi indisleri 1'den başlar: n elemanlı dizi `array[1]` ile başlar, `array[n]` ile biter (ekrandan, 00:30:00).
- Trigger (tetikleyici)
  - Bir tabloda `INSERT`, `UPDATE`, `DELETE` olduğunda, işlemden önce (`BEFORE`) ya da sonra (`AFTER`) otomatik çalışan yapıdır.
  - PostgreSQL'de iki adımda yazılır: önce `RETURNS TRIGGER` olan bir trigger fonksiyonu, sonra `CREATE TRIGGER ... EXECUTE PROCEDURE fonksiyon();`.
  - Trigger fonksiyonları parametre almaz, `TRIGGER` döndürür; `RETURN NULL | OLD | NEW` ile biter (ekrandan, 00:40:00).
  - `FOR EACH ROW` etkilenen her satır için, `FOR EACH STATEMENT` sorgu başına bir kez çalışır.
  - `NEW` yeni değeri (insert ve update), `OLD` eski değeri (delete ve update) tutar.
  - Birden çok olaya bağlı trigger'da hangi olayın tetiklediği `TG_OP` ile anlaşılır.
  - Silme için hem `DROP TRIGGER` hem de trigger fonksiyonunun `DROP FUNCTION` ile silinmesi gerekir.

## Hocanın Özellikle Vurguladığı Kısımlar

- `CREATE TYPE` fonksiyonun içinde değil, dışında yazılır
  - Böylece aynı tip farklı fonksiyonlarda yeniden kullanılabilir.
- `%TYPE` kullanımı
  - `employee.ssn%TYPE` gibi yazım, parametreye tablodaki sütunun tipini verir; tipten emin olunmadığında faydalıdır.
- PL/pgSQL dizileri 1'den başlar, 0'dan değil
  - Bu yüzden Örnek 5'te sayaç `i := 1` ile başlatılır.
- Dizi sayacı yalnız koşul sağlanınca artırılır
  - Bir öğrencinin sorusu üzerine açıklandı: koşul sağlanmazsa cursor bir sonraki satıra geçer, ama dizide hâlâ aynı boş konuma eleman aranır.
- Trigger fonksiyonu mutlaka `RETURNS TRIGGER` ile tanımlanır
- `BEFORE` ve `AFTER` seçimi işin doğasına göre yapılır
  - Kontrol edip işlemi engelleyecek trigger'lar `BEFORE`, işlemden sonra başka tabloyu güncelleyecek trigger'lar `AFTER` olur.
- Yabancı anahtar kısıtları değiştirilmek istenen sütunu korur
  - `department.dnumber` değişince `employee.dno` güncellensin isteniyorsa, önce şemadaki ilgili kısıtlar kaldırılmalıdır; yoksa veritabanı güncellemeye izin vermez.
- Maaş sütunundaki değişiklik üç farklı işlemle olabilir
  - Toplam maaşı güncel tutan trigger `INSERT OR UPDATE OR DELETE` için tanımlanmalıdır.

## Kısa Tekrar Notları

- Fonksiyon: `CREATE OR REPLACE FUNCTION ... RETURNS ... AS $$ DECLARE ... BEGIN ... END; $$ LANGUAGE 'plpgsql';`
- Çağırma: `SELECT fonksiyon(parametre);` Silme: `DROP FUNCTION fonksiyon(parametre_tipi);`
- `RAISE` seviyesi yazılmazsa `EXCEPTION` (ERROR) olur.
- `CREATE TYPE ad AS (...)` birden çok alanı tek dönüşte toplar.
- Cursor: `DECLARE c CURSOR FOR SELECT ...;` ve `FOR satir IN c LOOP ... END LOOP;`
- `SUM()` kullanmadan toplam: cursor ile satır satır `toplam := toplam + satir.salary`.
- Dizi tipi `tip[]`, indis 1'den başlar.
- Tam bölünme kontrolü: `salary % bolen = 0`.
- Trigger = trigger fonksiyonu (`RETURNS TRIGGER`) + `CREATE TRIGGER ad BEFORE|AFTER olay ON tablo FOR EACH ROW EXECUTE PROCEDURE fonk();`
- `NEW`: eklenen ya da güncellenen yeni satır; `OLD`: silinen ya da güncellenmeden önceki satır.
- Çok olaylı trigger'da `TG_OP` değeri `'DELETE'`, `'UPDATE'` ya da `'INSERT'` olur.

## Detaylı Açıklamalar

- Tekrar örneği: iki sayının toplamı
  - Ekrandaki fonksiyon (ekrandan, 00:05:00):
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
  - pgAdmin'de `NOTICE` kaldırılıp `select ornek1(20,30);` çalıştırıldığında Messages sekmesinde `ERROR: sayi1:20 , sayi2:30` görüldü (ekrandan, 00:10:00).
- Kayıt tipiyle çok değer döndürme (Örnek 2)
  - Soru: SSN'i parametre olarak verilen çalışanın ismini, çalıştığı departmanın ismini ve maaşını ekrana yazdıran PL/pgSQL bloğunu yazın (ekrandan, 00:15:00).
    ```sql
    CREATE TYPE yeni_tur AS (isim VARCHAR(15), dep_isim VARCHAR(25), maas INTEGER);

    CREATE or REPLACE FUNCTION ornek2 (eno employee.ssn%type)
    RETURNS yeni_tur AS $$
    DECLARE
        bilgi yeni_tur;
    BEGIN
        SELECT fname, dname, salary INTO bilgi
        FROM   employee e, department d
        WHERE  e.dno = d.dnumber AND e.ssn = eno;
        RAISE NOTICE 'Calisan ismi: %, departmanin ismi: %, maasi: % TLdir. ',
            bilgi.isim, bilgi.dep_isim, bilgi.maas;
        RETURN bilgi;
    END;
    $$ LANGUAGE 'plpgsql';
    ```
  - `SELECT ... INTO bilgi` ile sorgunun üç sütunu tipin üç alanına sırayla yerleşir.
- Cursor ile satır satır okuma (Örnek 3)
  - Soru: Numarası verilen departmandaki çalışanların isimlerini bulan fonksiyon (ekrandan, 00:20:00).
    ```sql
    CREATE or REPLACE FUNCTION ornek3 (dnum NUMERIC)
    RETURNS void AS $$
    DECLARE
        yeni_cur CURSOR FOR SELECT fname, lname
                            FROM employee
                            WHERE dno = dnum;
    BEGIN
        FOR satir IN yeni_cur LOOP
            RAISE INFO 'Employee name is % %', satir.fname, satir.lname;
        END LOOP;
    END;
    $$ LANGUAGE 'plpgsql';

    SELECT ornek3(6);
    DROP FUNCTION ornek3(numeric);
    ```
- `SUM()` kullanmadan toplam maaş (Örnek 4)
  - Ekrandaki çözüm (ekrandan, 00:25:00):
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
    ```
  - Aynı fonksiyonun `OUT` parametreli sürümünde toplam değişkeni parantez içinde `OUT ... NUMERIC` olarak verilir; bu durumda `RETURNS` ve sondaki `RETURN` gerekmez. <!-- BELİRSİZ: OUT'lu sürümün slaytı karelerde yok; değişken adı altyazıda bozuk ("samsal"). -->
- Kayıt tipi, cursor ve dizi birlikte (Örnek 5)
  - Soru: Numarası verilen projede çalışanların maaşları verilen bir değere tam bölünebiliyorsa, o kişilerin ad, soyad ve maaş bilgilerini `HAVING` kullanmadan listeleyen ve geri döndüren fonksiyon (ekrandan, 00:30:00).
  - Mantık: cursor projede çalışanları getirir; her satırda `salary % bolen = 0` ise kayıt `cal[i]` konumuna yazılır ve `i` bir artırılır; koşul sağlanmazsa `i` aynı kalır.
  - Tam kod genişletilmiş notta verilmiştir.
- Trigger örnekleri
  - Örnek 6: hafta sonu ya da 08-18 saatleri dışında `employee` tablosuna insert yapılmasını engelleyen `BEFORE INSERT` trigger; `to_char(now(), 'DY')` ve `to_char(now(), 'HH24')` ile gün ve saat alınır (ekrandan, 00:45:00).
  - Örnek 7: `department.dnumber` değişince `employee.dno` değerini de güncelleyen `AFTER UPDATE` trigger; gövdede `UPDATE employee SET dno = new.dnumber WHERE dno = old.dnumber;` mantığı kullanılır. <!-- BELİRSİZ: Örnek 7'nin slaytı karelerde yok; kod sözlü anlatımdan kuruldu. -->
  - Örnek 8: maaş düşürülmesine ve %10'dan fazla zamma izin vermeyen `BEFORE UPDATE` trigger; koşul `old.salary > new.salary OR new.salary > 1.1*old.salary` (ekrandan, 00:55:00).
  - Örnek 9: `department` tablosuna `total_salary` sütunu eklenir, `employee` maaşları değişince `TG_OP` ile üç durum ayrı ele alınarak toplam güncellenir (ekrandan, 01:00:00 ve 01:05:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
