# Ders 10 Çalışma Özeti

## Genel Konular

- Oturumun niteliği
  - Bu kayıt dersin laboratuvar oturumudur. Konu, bir laboratuvar sunusunun slaytları üzerinden anlatıldı; bazı örnekler pgAdmin sorgu editöründe şirket veritabanında (EMPLOYEE, DEPARTMENT, WORKS_ON tabloları) çalıştırıldı.
  - Bugünün konusu: PostgreSQL'in yordamsal dili PL/pgSQL ile fonksiyon tanımlama.
- Fonksiyonlar neden kullanılır?
  - Her programlama dilinde olduğu gibi işi kolaylaştırır, tekrar eden işlemleri bir araya toplar.
  - Düz SQL ile yazılması zor ya da imkânsız olan işler (koşul, döngü, değişken ataması gerektiren işler) PL/pgSQL fonksiyonlarıyla yapılabilir. Aynı dille sonraki konuda tetikleyiciler (trigger) de yazılacaktır.
  - Dil SQL ile tümleşiktir: SQL'deki bütün veri tipleri ve hazır fonksiyonlar fonksiyon gövdesinde kullanılabilir.
- Dönüş biçimleri
  - Fonksiyon tek bir değer (integer, numeric, metin gibi basit bir tip), birden çok değer, tablo gibi çok alanlı bir yapı ya da bir tabloya işaretçi (cursor) döndürebilir; hiçbir şey döndürmeyebilir (`void`).
  - Birden çok değer döndürülecekse parametre listesinde `OUT` kullanılır. Tek değer için `OUT` kullanılabilir de kullanılmayabilir de.
- Dilin oluşturulması
  - Standart PostgreSQL'de dil kullanılmadan önce `CREATE LANGUAGE plpgsql` ile oluşturulması gerektiği slaytta yazıyor; pgAdmin kurulumunda dil zaten hazır geldiği için bu adım gerekmez.
- Fonksiyon tanımının iskeleti (ekrandan, 00:10:00)
  - Şablon:

    ```sql
    CREATE FUNCTION fonksiyon_adi (parametre1 tipi, parametre2 tipi, ..., [out] parametreN tipi)
    [RETURNS ciktinin_veri_tipi] AS [$$] [']
    DECLARE
        tanimlamalar;
    BEGIN
        komutlar;
        [RETURN] [cikti_degeri;] ..
    EXCEPTION
        kural_disi_durumlar;
    END;
    [$$] ['] LANGUAGE plpgsql;
    ```

  - Parametrelerde önce ad, sonra tip yazılır (C'nin tersi).
  - Gövde `$$ ... $$` ya da tek tırnak `' ... '` arasına yazılır. Gövdede tırnak kullanılıyorsa `$$` seçmek, kaçış karakterleriyle uğraşmamak için daha rahattır.
  - `DECLARE` bölümü isteğe bağlıdır; gövdede kullanılacak bütün değişkenler `BEGIN`'den önce burada tanımlanır.
  - Asıl mantık `BEGIN` ile `END` arasına yazılır. `EXCEPTION` bölümü bu laboratuvarda işlenmedi.
- Değişken tanımları
  - Biçim: `ad tip;` (örneğin `user_id INTEGER;`, `quantity NUMERIC;`).
  - `tablo.sutun%TYPE` ile değişkenin tipi bir tablo sütununun tipi neyse o yapılır. <!-- BELİRSİZ: DECLARE slaytının tam içeriği karede görülmedi; altyazıda "URL, BARÇA" diye geçen satır büyük olasılıkla VARCHAR tipli bir url değişkenidir. -->
  - Atama `:=` ile yapılır.
- `CREATE OR REPLACE FUNCTION`
  - `CREATE FUNCTION` aynı adla ikinci kez çalıştırılırsa "fonksiyon zaten var" hatası verir. Fonksiyon deneme yanılmayla geliştirilirken `CREATE OR REPLACE` yazılır; varsa üzerine yazar.
- Çalıştırma ve silme
  - Fonksiyon sorgu editörüne yazılıp çalıştırılır; tanımlanan fonksiyon pgAdmin'de veritabanının "Functions" düğümünde görünür.
  - Çağırma: `SELECT fonksiyon_adi(parametreler);` (AVG, MAX gibi hazır fonksiyonlar da aslında aynı biçimde `SELECT` ile çağrılıyordu).
  - Silme: `DROP FUNCTION fonksiyon_adi(parametre tipleri);`. Parametre tiplerinin yazılmasının sebebi aşırı yüklemedir (overload): aynı adla farklı parametreli birden çok fonksiyon olabilir.
- `SELECT ... INTO`
  - Fonksiyon içinde sorgu sonucunu bir değişkene atar; birden çok sütun birden çok değişkene atanabilir (`SELECT min(...), max(...) INTO a, b ...`).
  - Fonksiyon dışında düz SQL olarak çalıştırılırsa sorgu sonucuyla yeni bir tablo oluşturur; aynı sorgu ikinci kez çalıştırılınca "bu ilişki zaten var" hatası alınır (derste denendi).
- Denetim yapıları
  - `IF koşul THEN ... ELSIF koşul THEN ... ELSE ... END IF;`
  - `CASE` yapısı da vardır, derste ayrıntısına girilmedi.
  - Döngüler: `WHILE koşul LOOP ... END LOOP;` ve `FOR x IN baslangic .. bitis LOOP ... END LOOP;` (`REVERSE` ile azalan, `BY n` ile n'er adım).
  - `RAISE NOTICE 'Sayı: %', x;` ekrana yazdırma ve hata ayıklama içindir; çıktı sonuç tablosunda değil mesajlar bölümünde görünür.
- Örnekler (şirket veritabanı)
  - Örnek 1: İki sayıyı toplayan fonksiyon; önce `RETURNS numeric` ve `DECLARE`'da `toplam` değişkeniyle, sonra `OUT num3` ile `RETURN`'süz biçimde.
  - Örnek 2: Adı verilen departmandaki çalışanların ortalama maaşı (`AVG(salary) INTO maas`, `RETURNS real`).
  - Örnek 3: Parametre almayan fonksiyon: DEPARTMENT tablosundaki en küçük ve en büyük departman numarasını iki `OUT` değişkenine atar.
  - Yardımcı örnek: 6 numaralı departmanda çalışan sayısı (`OUT calisan_sayisi`, `count(*) INTO`).
  - Örnek 4: 6 numaralı departmanda çalışan sayısı 10'dan azsa o departmandakilerin maaşına %5 zam yapar (`RETURNS void`, `IF`).
  - Son örnek: Koşullu, çok adımlı zam fonksiyonu (departman adından numara bulma, ortalama maaş, kadın çalışanların toplam maaşı, birden çok projede çalışanlara zam).

## Hocanın Özellikle Vurguladığı Kısımlar

- Şablondaki her öğe zorunlu değildir
  - İskelet çok anahtar sözcük içerir, ama gerçek fonksiyonlar bundan çok daha kısa olabilir; `DECLARE`, `RETURNS`, `EXCEPTION` gerektiğinde yazılır.
- `OUT` parametresi kullanılınca `RETURN` gerekmez
  - `OUT` olarak tanımlanan değişkenin `END`'e gelindiğindeki değeri kendiliğinden döner; ayrıca `DECLARE`'da tanımlanması da gerekmez. Birden çok `OUT` ile birden çok değer döndürülebilir.
- `CREATE OR REPLACE` alışkanlığı
  - Fonksiyon adım adım geliştirilirken her denemede `CREATE FUNCTION` hata verir; bu yüzden pratikte hep `CREATE OR REPLACE` yazılır.
- `INTO`'nun iki farklı anlamı
  - Fonksiyon içinde değişkene atama, fonksiyon dışında yeni tablo oluşturma.
- Silmede parametre tipleri
  - Aşırı yükleme nedeniyle `DROP FUNCTION` yalnız adla değil parametre tipleriyle yazılır.

## Kısa Tekrar Notları

- PL/pgSQL = PostgreSQL'in yordamsal dili; SQL tipleri ve fonksiyonlarıyla tümleşik.
- `CREATE [OR REPLACE] FUNCTION ad(p1 tip, ..., OUT pN tip) RETURNS tip AS $$ DECLARE ... BEGIN ... END; $$ LANGUAGE plpgsql;`
- Parametre: önce ad, sonra tip. Atama: `:=`.
- Gövde sınırlayıcı: `$$` ya da tek tırnak.
- `tablo.sutun%TYPE`: sütunun tipini kullan.
- Hiçbir şey dönmüyorsa `RETURNS void`.
- Çağırma `SELECT ad(...)`, silme `DROP FUNCTION ad(tipler)`.
- `SELECT ... INTO degisken` (fonksiyon içinde); düz SQL'de `SELECT ... INTO ad` yeni tablo oluşturur.
- `IF ... THEN ... ELSIF ... ELSE ... END IF;`
- `WHILE ... LOOP ... END LOOP;`, `FOR x IN 1..5 LOOP`, `FOR x IN REVERSE 5..1 BY 2 LOOP` (5, 3, 1).
- `RAISE NOTICE` çıktısı mesajlar bölümünde görünür.

## Detaylı Açıklamalar

- Fonksiyon iskeleti ve ilk örnek
  - Örnek 1 slaytında (ekrandan, 00:15:00) soru "Girdi olarak verilen 2 sayının toplamını bulan fonksiyonu yazınız ve (22,63) parametreleri için çalıştırınız." şeklindedir. Kod:

    ```sql
    CREATE FUNCTION ornek1 (num1 NUMERIC, num2 NUMERIC)
    RETURNS numeric AS '
    DECLARE
    toplam NUMERIC;
    BEGIN
        toplam :=num1+num2;
        RETURN toplam;
    END;
    ' LANGUAGE plpgsql;
    ```

  - Burada `RETURNS numeric` dönüş tipini verir, `toplam` değişkeni `DECLARE`'da tanımlanır, toplam `:=` ile atanıp `RETURN` ile döndürülür. `SELECT ornek1(22, 63);` çağrısı 85 döndürür.
  - Aynı fonksiyonun `RETURN`'süz yazımında parametre listesine `OUT num3 NUMERIC` eklenir, gövdede yalnız `num3 := num1 + num2;` yazılır; `DECLARE` ve `RETURN` gerekmez. Listeye `OUT num4` de eklenirse fonksiyon iki değer döndürür. <!-- BELİRSİZ: return'süz yazım slaytının kodu karede görülmedi; anlatım altyazıdan alındı. -->
- Departman ortalaması ve `%TYPE`
  - Örnek 2 (ekrandan, 00:20:00):

    ```sql
    CREATE or REPLACE FUNCTION ornek2 (depname department.dname%type)
    RETURNS real AS '
    DECLARE
        maas NUMERIC;
    BEGIN
        SELECT AVG(salary) INTO maas
        FROM   employee e, department d
        WHERE  e.dno = d.dnumber AND
               d.dname = depname;
        RETURN maas;
    END;
    ' LANGUAGE plpgsql;
    ```

  - Parametrenin tipi `department.dname%type` ile departman adı sütununun tipine bağlanmıştır; sütunun tipi bilinmese ya da ileride değişse bile fonksiyon uyumlu kalır. Sorgu EMPLOYEE ile DEPARTMENT'ı birleştirir, ortalamayı `INTO` ile `maas` değişkenine atar.
  - Slayttaki not: "real veri tipi virgülden sonra 7 basamak tutar."
  - Ders sonrası not: Slaytta "virgülden sonra 7 basamak" yazıyor; PostgreSQL'de `real` 4 baytlık kayan noktalı tiptir ve büyük olasılıkla doğru ifade "toplam yaklaşık 6 anlamlı basamak duyarlılık"tır, ondalık kısım için sabit basamak sayısı yoktur.
  - Derste sorgu `INTO` olmadan pgAdmin'de `Research` departmanı için çalıştırıldı, sonra `INTO ortalama` eklenerek düz SQL olarak çalıştırıldı: İlk çalıştırmada `ortalama` adlı yeni bir tablo oluştu, ikinci çalıştırmada "relation already exists" hatası geldi.
- Parametresiz ve `OUT`'lu örnekler
  - Örnek 3: "Departman tablosundaki minimum ve maksimum departman numarasını bulup iki değişkene atayan fonksiyon". İki değer döneceği için iki `OUT` parametresi tanımlanır, `SELECT min(dnumber), max(dnumber) INTO ... FROM department` ile atanır; parametre de `DECLARE` de `RETURN` de yoktur. Sonuç iki sütunlu tek satırdır. <!-- BELİRSİZ: Örnek 3 kodunun değişken adları karede görülmedi. -->
  - Yardımcı örnek (ekrandan, 00:25:00): "6 no'lu departmanda çalışanların sayısını bulunuz."

    ```sql
    CREATE OR REPLACE FUNCTION ornek(OUT calisan_sayisi NUMERIC)
    AS '
    BEGIN
        SELECT count(*) into calisan_sayisi
        FROM employee
        WHERE dno=6;
    END;
    ' LANGUAGE plpgsql;
    ```

  - Departman numarası soruda sabit (6) verildiği için parametre alınmaz; "numarası verilen departman" denseydi numara parametre olurdu.
- `IF` ile zam örneği
  - Örnek 4: 6 numaralı departmanda çalışan sayısı 10'dan azsa, o departmandaki çalışanların maaşına %5 zam yapılır. Fonksiyon bir şey döndürmediği için `RETURNS void` yazılır. `DECLARE`'da çalışan sayısı değişkeni 0 başlangıç değeriyle tanımlanır, `count(*)` ile bulunur; `IF sayi < 10 THEN UPDATE employee SET salary = salary * 1.05 WHERE dno = 6; END IF;` yapısı kurulur. <!-- BELİRSİZ: Örnek 4 kodu karede görülmedi; yapı altyazıdan kuruldu, değişken adı ve çarpanın yazılışı slayttakinden farklı olabilir. -->
- Döngü örnekleri (ekrandan, 00:30:00)
  - `DO $$ BEGIN ... END; $$` bloğu içinde üç `FOR` döngüsü gösterildi:

    ```sql
    DO $$
    BEGIN
        FOR x IN 1 .. 5
        LOOP
            RAISE NOTICE 'Sayı: %', x;
        END LOOP;
    END; $$
    ```

  - `FOR x IN REVERSE 5 .. 1` 5'ten 1'e azalarak, `for x IN REVERSE 5 .. 1 BY 2` 5, 3, 1 değerleriyle döner. `%` yer tutucusunun yerine `x` yazılır.
- Çok koşullu zam fonksiyonu
  - Soru: "İsmi verilen bir departmanda çalışanların ortalama maaşı verilen bir değerden küçükse ve o departmandaki kadın çalışanların maaşlarının toplamı verilen bir limitin üstündeyse, o departmanda birden fazla projede çalışanların maaşlarına verilen oranda zam yapan fonksiyonu yazınız."
  - Parametreler: departman adı (`department.dname%type`), ortalama maaş sınırı (`real`), toplam maaş sınırı (maaş sütununun tipi), zam oranı (sayı). Dönüş `void`.
  - Değişkenler: ortalama maaş, kadın maaşlarının toplamı ve departman numarası (bölüm no). Önce addan numara bulunur (`SELECT dnumber INTO bolumno ...`), sonra o bölümün ortalama maaşı ve kadın çalışanların maaş toplamı `INTO` ile değişkenlere alınır.
  - `IF ortalama < sinir AND toplam > limit THEN UPDATE employee SET salary = salary * (1 + oran) WHERE ssn IN (birden çok projede çalışanların ssn'leri) ...; END IF;`. Birden çok projede çalışanlar WORKS_ON tablosundan bir alt sorguyla bulunur. <!-- BELİRSİZ: Bu fonksiyonun slayt kodu karede görülmedi; alt sorgunun ve zam ifadesinin tam yazılışı doğrulanmadı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
