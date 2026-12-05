# Ders 11 Çalışma Özeti

## Genel Konular

- Oturumun niteliği
  - Bu kayıt bir laboratuvar oturumudur. Anlatım, PostgreSQL'in PL/pgSQL dilini konu alan bir laboratuvar sunusunun slaytları üzerinden yapıldı; örnekler şirket veritabanının (`employee`, `department`, `project`, `works_on`) tablolarını kullanır.
  - İki konu işlendi: önceki haftanın fonksiyon konusunun tekrarı ve genişletilmesi (bileşik tip, cursor, `OUT` parametresi, dizi döndürme) ve tetikleyiciler (trigger).
- PL/pgSQL fonksiyonunun yapısı (tekrar)
  - `CREATE OR REPLACE FUNCTION ad(param tip, ...) RETURNS tip AS $$ DECLARE ... BEGIN ... END; $$ LANGUAGE 'plpgsql';`
  - `OR REPLACE`: Aynı adlı fonksiyon varsa üzerine yazar; yoksa "fonksiyon zaten var" hatası alınmaz.
  - Parametrelerde önce değişken adı, sonra tipi yazılır (C'deki sıranın tersi).
  - Gövde `$$ ... $$`, tek tırnak ya da çift tırnakla sınırlanabilir; gövdede tek tırnak kullanılıyorsa `$$` seçilir, yoksa tırnaklar karışır (ekrandan, 00:10:00).
  - Atama `:=` ile yapılır; değişkenler `DECLARE` bölümünde ad ve tipiyle tanımlanır.
- `RAISE` ile mesaj verme
  - `RAISE NOTICE 'sayi1:% , sayi2:%', num1, num2;` Metindeki her `%` yerine virgülden sonra sırayla verilen değişken yazılır (ekrandan, 00:10:00).
  - Düzeyler: `DEBUG`, `LOG`, `INFO`, `NOTICE` bilgi amaçlıdır; `EXCEPTION` hata verir.
- Bileşik (composite) veri tipi
  - `CREATE TYPE yeni_tur AS (isim VARCHAR(15), dep_isim VARCHAR(25), maas INTEGER);` Birden çok alanı tek tipte toplar; nesne yönelimli dillerdeki yapılara (struct) benzer, soyutlama sağlar (ekrandan, 00:15:00).
  - `CREATE TYPE` fonksiyonun dışında, ayrı bir komut olarak çalıştırılır; sonra fonksiyonun dönüş tipi ya da değişken tipi olarak kullanılır.
  - Alanlara nokta ile erişilir: `bilgi.isim`, `bilgi.dep_isim`, `bilgi.maas`.
  - `SELECT fname, dname, salary INTO bilgi ...` sorgu sonucunu sırasıyla tipin alanlarına atar.
  - Parametre tipi `employee.ssn%type` biçiminde sütunun tipinden alınabilir; sütun tipi değişirse fonksiyonun değiştirilmesi gerekmez.
- Fonksiyonu çağırma ve silme
  - Çağırma: `SELECT ad(argümanlar);`
  - Silme: `DROP FUNCTION ad(tipler);` Aynı adlı farklı parametreli fonksiyonlar olabileceği için parametre tipleri de yazılır.
- Cursor
  - Bir sorgunun sonuç tablosunu bir değişkene bağlar; bu tablo `FOR satir IN curs LOOP ... END LOOP;` ile satır satır gezilir.
  - Tanım `DECLARE` içinde: `curs CURSOR FOR SELECT ...;`
  - Döngü değişkeninin (örneğin `satir`) adı programcı tarafından seçilir; sütunlara `satir.salary` gibi erişilir.
- `OUT` parametresi
  - `RETURNS` yerine parametre listesinde `OUT` ile çıkış değişkeni belirtilebilir; fonksiyon bittiğinde bu değişkendeki değer döner. Bu durumda gövdedeki `RETURN` bir değer taşımaz.
  - Hiçbir şey döndürmeyen fonksiyon `RETURNS void` ile tanımlanır.
- Diziler
  - `calisan[]` gibi bir tipin dizisi dönüş tipi ya da değişken olabilir.
  - PL/pgSQL dizileri 1'den başlar, n elemanlı dizi `dizi[1]`...`dizi[n]` aralığındadır; önceden boyut ayırmak gerekmez (ekrandan, 00:25:00).
- Tetikleyiciler (trigger)
  - Fonksiyonlar gibi veritabanına kaydedilirler; şartları oluştuğunda VTYS tarafından otomatik çağrılırlar; tablolar üzerinde `INSERT`, `UPDATE`, `DELETE` yapılmak istendiğinde çalışırlar (ekrandan, 00:30:00).
  - Bir tetikleyici için iki şey yazılır: tetikleyicinin kendisi ve tetiklenince çalışacak fonksiyon.
  - Söz dizimi: `CREATE TRIGGER trigger_isim { BEFORE | AFTER } { events } ON tablo_adi FOR EACH ROW EXECUTE PROCEDURE trigger_fonk_adi();`
  - Tetikleyici fonksiyonu parametre almaz ve `RETURNS TRIGGER` ile tanımlanır.
  - `NEW` ve `OLD`: `INSERT`'te yalnız `NEW`, `UPDATE`'te ikisi, `DELETE`'te yalnız `OLD` anlamlıdır.
  - Dönüş değeri: değişikliği kabul etmek için `NEW`, eski hali korumak için `OLD`, hiçbir satır işlenmeyecekse `NULL`.
  - Birden çok olay `INSERT OR UPDATE OR DELETE` ile birleştirilebilir; hangi olayın tetiklediği `TG_OP` değişkeniyle öğrenilir.
  - Silme: `DROP TRIGGER ad ON tablo;` ve ardından fonksiyonun ayrıca silinmesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- `BEFORE` ile `AFTER` seçimi
  - Bir değişikliği engelleyecek ya da kısıtlayacaksak (maaş düşürülemez, belirli oranın üstünde zam yapılamaz, mesai dışında ekleme yapılamaz) tetikleyici `BEFORE` olmalıdır; değişiklik olduktan sonra başka bir tabloyu güncelleyeceksek (toplam maaş, yabancı anahtar değerlerini taşıma) `AFTER` olmalıdır.
- Hangi değerin döndürüleceği
  - Engellenen güncellemede `OLD`, kabul edilen değişiklikte `NEW` döndürülür; işlem tümüyle reddediliyorsa `NULL`.
- `FOR EACH ROW` neredeyse her zaman yazılır: Fonksiyon etkilenen her satır için ayrı çalışır.
- Toplam maaş tetikleyicisinde her seferinde bütün maaşları baştan toplamak mümkündür ama verimsizdir; `TG_OP` ile yalnız değişen farkı eklemek ya da çıkarmak daha doğrudur.
- `DROP FUNCTION` yazarken parametre tipleri unutulmamalıdır.
- Dizi indisleri 1'den başlar.

## Kısa Tekrar Notları

- Fonksiyon: `CREATE OR REPLACE FUNCTION ... RETURNS ... AS $$ DECLARE ... BEGIN ... END; $$ LANGUAGE 'plpgsql';`
- Atama `:=`; mesaj `RAISE NOTICE '...%...', degisken;`; hata `RAISE EXCEPTION '...';`
- Bileşik tip: `CREATE TYPE ad AS (alan tip, ...)`; erişim `degisken.alan`.
- `%type`: tip bir sütundan alınır (`employee.ssn%type`).
- Cursor: `curs CURSOR FOR SELECT ...;` + `FOR satir IN curs LOOP ... END LOOP;`
- `OUT` parametresi dönüş değerini taşır; değer döndürmeyen fonksiyon `RETURNS void`.
- Diziler: `tip[]`, indis 1..n.
- Trigger = tetikleyici + `RETURNS TRIGGER` fonksiyon (parametresiz).
- `INSERT` → `NEW`; `UPDATE` → `OLD` + `NEW`; `DELETE` → `OLD`.
- Kısıtlama → `BEFORE`; sonradan başka tabloyu güncelleme → `AFTER`.
- Birden çok olay için `TG_OP` (`'INSERT'`, `'UPDATE'`, `'DELETE'`).

## Detaylı Açıklamalar

- Fonksiyon tekrarı (ekrandan, 00:10:00)
  - Önceki haftanın ilk örneği iki sayıyı toplayan `ornek1` fonksiyonudur:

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

  - Slayttaki uyarı: gövdede `'` kullanıldığı için gövdeyi sınırlamak için tek tırnak kullanılırsa hata verir; bu yüzden `$$` kullanılmıştır.
- Bileşik tip örneği (Örnek 2, ekrandan, 00:15:00)
  - Soru: SSN'i parametre olarak verilen çalışanın ismini, çalıştığı departmanın ismini ve maaşını ekrana yazdıran PL/pgSQL bloğunu yazın.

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

  - Sorgunun kendisi bilinen bir birleştirmedir: `employee` ve `department` tabloları departman numarası üzerinden birleştirilir.
- Cursor ile toplam (Örnek 4, ekrandan, 00:20:00)
  - Soru: Departman numarası verilen bir departmandaki çalışanların toplam maaşını `SUM()` fonksiyonundan yararlanmadan bulan bir fonksiyon yazınız.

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
    -- SELECT ornek4(6);
    -- DROP FUNCTION ornek4(numeric);
    ```

  - Aynı fonksiyon `OUT` parametresiyle de yazıldı; o slaydın tam metni kayıtta yakalanmadı. <!-- BELİRSİZ: OUT parametreli sürümün kodu karede yok -->
- Dizi döndüren fonksiyon (Örnek 5, ekrandan, 00:25:00)
  - Soru: Numarası verilen bir projede çalışanların maaşları verilen bir değere tam bölünebiliyorsa, o kişilerin ad, soyad ve maaş bilgilerini `HAVING` fonksiyonu kullanmadan listeleyen ve geri döndüren fonksiyonu yazınız.
  - `calisan` tipi tanımlanır, cursor projedeki çalışanları gezer, `emp_record.salary % bolen = 0` olan satırlar `cal[i]`'ye yazılıp `i` bir artırılır; sonunda dizi döndürülür. Çağrı: `SELECT calisan_listele('61',16);`
- Tetikleyici örnekleri
  - Mesai dışı eklemeyi engelleme (ekrandan, 00:35:00): `BEFORE INSERT ON employee`; fonksiyon `to_char(now(), 'DY')` ile günü, `to_char(now(), 'HH24')` ile saati alır; gün `'SAT'`/`'SUN'` ise ya da saat `'08'`-`'18'` arasında değilse `RAISE EXCEPTION 'Sadece mesai günlerinde ve mesai saatlerinde insert yapabilirsiniz.'` verir; aksi halde `RETURN new`.
  - Departman numarasını taşıma (ekrandan, 00:40:00): Önce `employee`, `project` gibi tablolardaki yabancı anahtar kısıtları kaldırılır; sonra `AFTER UPDATE ON department` tetikleyicisinin fonksiyonu `UPDATE employee SET dno = new.dnumber WHERE dno = old.dnumber;` çalıştırır. Tetikleyen komut: `UPDATE department SET dnumber = 2 WHERE dnumber = 5;`
  - %10'dan fazla zammı ve maaş düşürmeyi engelleme: `BEFORE UPDATE ON employee`; `old.salary > new.salary` ya da yeni maaş eskisinin 1,1 katından büyükse `old`, değilse `new` döndürülür. Tüm maaşlara %12 zam yapan bir `UPDATE` hiçbir satırı değiştirmez. <!-- BELİRSİZ: Bu örneğin slaydı karede yok; koşul altyazıdan kuruldu -->
  - Departman toplam maaşı (ekrandan, 00:45:00): `department` tablosuna `total_salary` sütunu eklenir ve başlangıç değerleri `employee` ile birleştirilerek hesaplanır; `AFTER INSERT OR UPDATE OR DELETE ON employee` tetikleyicisi `TG_OP`'a göre `DELETE`'te eski maaşı çıkarır, `UPDATE`'te eskiyi çıkarıp yeniyi ekler, `INSERT`'te yeniyi ekler.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
