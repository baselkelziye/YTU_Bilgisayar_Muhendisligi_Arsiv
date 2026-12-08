# Ders 9 Lab Genişletilmiş Notu: PL/pgSQL ile Fonksiyon Tanımlama, Koşullar, Döngüler ve Koşullu Güncelleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veritabanında Fonksiyon Neden Yazılır
- 2. PL/pgSQL Fonksiyonunun Yapısı
- 3. DECLARE ile Değişken Tanımlama ve %TYPE
- 4. Örnek 1: İki Sayının Toplamı, CREATE OR REPLACE ve OUT
- 5. Fonksiyonu Çalıştırmak ve Silmek
- 6. Örnek 2: Departmana Göre Ortalama Maaş
- 7. Örnek 3: Parametre Almayan, OUT ile Değer Veren Fonksiyon
- 8. Örnek 4: RETURNS void ve IF ile Koşullu Güncelleme
- 9. Koşul Yapıları: IF / ELSIF / ELSE ve CASE
- 10. Döngüler: WHILE ve FOR, RAISE NOTICE
- 11. Parametreyi Doğrudan Döndürmek
- 12. Örnek 6: Koşullu Zam Fonksiyonu Adım Adım
- Örnek Sorular
- Dersin Toparlaması

## 1. Veritabanında Fonksiyon Neden Yazılır

Labın konusu PL/pgSQL ile fonksiyon tanımıdır. PostgreSQL'de şimdiye kadar klasik temel sorgular yazıldı: veritabanına veri kaydedildi, sonra istenen şartları sağlayan veriler çekildi. Ama bazen daha karmaşık işler, daha ayrıntılı hesaplamalar yapmak gerekir. Bunun için veritabanı üzerinde fonksiyonlar tanımlanır.

Bu fonksiyonların mantığı, programlama dillerinde bugüne kadar yazılan fonksiyonlarla aynıdır. İçinde koşullar (`if`/`else`), döngüler (`for`, `while`) bulunabilir. Fonksiyon veritabanına kaydedilir ve sonra tekrar tekrar çağrılarak kullanılır. Böylece veritabanından istenen veri çekilip üzerinde manipülasyonlar, düzenlemeler yapılabilir.

PostgreSQL'de dört temel prosedürel dil tanımlanmıştır; bu labda öğrenilecek olan PL/pgSQL'dir. PL/pgSQL ile:

- fonksiyon ve trigger oluşturulabilir,
- koşullu işlemler yapılabilir,
- karmaşık sorgulamalar ve hesaplamalar yapılabilir,
- amaca uygun fonksiyonlar yazılabilir.

> **Ek bilgi (derste anlatılmadı):** PostgreSQL'in standart dağıtımında gelen dört prosedürel dil büyük olasılıkla PL/pgSQL, PL/Tcl, PL/Perl ve PL/Python'dır. Bunlardan yalnız PL/pgSQL varsayılan olarak kuruludur.

Bir fonksiyon her programlama dilinde olduğu gibi parametre alır, kendi içinde işlemler yapar ve bir değer döndürür ya da döndürmez. Dönüşü belirtmenin iki yolu vardır: `RETURNS` ve `OUT` anahtar sözcükleri. Döndürülen veri tek tipte tek bir değer olabileceği gibi kayıtlardan ve sütunlardan oluşan bir tablo verisi ya da bir işaretçi (pointer) de olabilir. Fonksiyonun değer döndürmesi de şart değildir; bu durumda dönüş `void` olur.

### 1.1 Dilin tanımlanması

Standart PostgreSQL'de prosedürel bir dil kullanılmadan önce bu dil oluşturulmalıdır (ekrandan, 00:10:00):

```sql
CREATE LANGUAGE plpgsql
```

Ancak labda kullanılan ortamda buna gerek yoktur. pgAdmin'de istenen veritabanı seçilip menüsü açıldığında Languages altında `plpgsql` hazır olarak görünür. Bu yüzden pgAdmin penceresinde bu komutu yeniden yazmak gerekmez.

## 2. PL/pgSQL Fonksiyonunun Yapısı

Veritabanında yeni bir şey oluştururken sabit anahtar sözcük `CREATE`'tir: tablo da veritabanı da `CREATE` ile oluşturulur. Fonksiyon da `CREATE FUNCTION` ile başlar. Ardından fonksiyonun adı yazılır.

Addan sonra parantez açılır ve kullanıcıdan alınacak parametreler yazılır. Parametre almak şart değildir; parametre yoksa parantez açılıp kapatılır. Parametre yazılırken önce adı, sonra tipi verilir. Java ya da C gibi dillerde önce tip sonra ad yazılırdı (`int number`, `string name`); PL/pgSQL'de bunun tersi yapılır. İstenen kadar parametre bu şekilde sıralanabilir.

Dönüş iki yoldan biriyle belirtilir:

- Parantez içinde `OUT` ile: hangi değerin döneceği ve tipi parametre listesinde yazılır.
- Parantezden sonra `RETURNS tip` ile: yalnız dönüş tipi yazılır.

Hoca bu ikisinin seçmeli olduğunu, ya biri ya öteki kullanılacağını belirtti.

Başlıktan sonra `AS` yazılır ve fonksiyonun gövdesi başlar. Gövde iki dolar işareti (`$$`) ya da tek tırnak (`'`) ile açılır ve aynı işaretle kapatılır. Gövdede iki bölüm vardır:

- `DECLARE`: kullanılacak değişkenlerin tanımlandığı, ilk değerlerinin verildiği yer.
- `BEGIN ... END;`: asıl işin yapıldığı ana gövde. Değişkenler üzerinde toplama, çıkarma, koşullar burada yazılır. Sonunda `RETURN` ile ne döneceği belirtilir.

Gövde, başta hangi işaretle açıldıysa onunla kapatılır, ardından dil belirtilerek fonksiyon sonlandırılır:

```text
CREATE FUNCTION ad (param1 tip, param2 tip, ...)
RETURNS tip AS '            (ya da $$)
DECLARE
    değişken tanımları;
BEGIN
    komutlar;
    RETURN değer;
END;
' LANGUAGE plpgsql;        (ya da $$)
```

## 3. DECLARE ile Değişken Tanımlama ve %TYPE

`DECLARE` bölümünde önce değişkenin adı, sonra türü yazılır. Atama işareti iki nokta üst üste ve eşittir (`:=`) birleşimidir. İlk değer varsa atanır ve satır noktalı virgülle biter; ilk değer yoksa yalnız ad ve tür yazılıp noktalı virgül konur. Slayttaki genel biçim ve örnekler (ekrandan, 00:15:00):

```sql
DECLARE
    isim tür := ilk_değer;

    user_id    INTEGER;
    quantity   NUMERIC;
    url        VARCHAR(20);
    my_var     tablo.sutunismi%TYPE;
```

Son satırdaki tanım bir değişkenin tipini doğrudan yazmak yerine bir tablonun bir sütununun tipine bağlar. Bu, değişkenin tipi tam bilinmediğinde ya da ileride tabloda olabilecek değişikliklere karşı kullanılır. Örneğin maaş tutacak bir değişken için `employee.salary%TYPE` yazılabilir; değişken, `employee` tablosundaki `salary` sütunu hangi tipteyse o tipi alır.

## 4. Örnek 1: İki Sayının Toplamı, CREATE OR REPLACE ve OUT

### 4.1 RETURNS ile

İlk örnek basittir: girdi olarak verilen iki sayının toplamı istenir. Kullanıcıdan alınacak parametreler iki sayıdır. Fonksiyon oluşturulur, adı verilir, parametreler `num1 NUMERIC, num2 NUMERIC` olarak yazılır. Dönüş bu kez parantezin altında `RETURNS numeric` ile verilir. `AS` denip tek tırnak açılır. `DECLARE` kısmında `numeric` tipinde bir `toplam` değişkeni tanımlanır. `BEGIN`'den sonra `num1` ile `num2` toplanıp `toplam`'a atanır ve `RETURN toplam;` ile döndürülür. `END;` ile gövde biter.

pgAdmin'de yazılmış hâli (ekrandan, 00:40:00):

```sql
-----örnek 1
CREATE OR REPLACE FUNCTION ornek1 (num1 NUMERIC, num2 NUMERIC)
RETURNS numeric AS '
DECLARE
toplam NUMERIC;
BEGIN
    toplam :=num1+num2;
    RETURN toplam;
END;
' LANGUAGE  plpgsql;
```

### 4.2 CREATE OR REPLACE FUNCTION

Aynı örnekte `CREATE FUNCTION` yerine daha kullanışlı bir yazım gösterildi: `CREATE OR REPLACE FUNCTION`. Veritabanında bir şey oluşturulduktan sonra aynı adla tekrar oluşturulmaya çalışılırsa hata alınır. Fonksiyonun içi değiştirilip yeniden çalıştırıldığında veritabanı içeriğe bakmaz, yalnız ada bakar ve "böyle bir fonksiyon zaten var" der. Fonksiyon yazılırken sık sık değişiklik yapıldığı için `CREATE OR REPLACE FUNCTION` kullanmak daha iyidir: her çalıştırmada fonksiyon, içinde nasıl yazıldıysa ona göre güncellenir.

> **Hocanın vurgusu:** Bu yazım labda sıkça kullanılacak; fonksiyonlar ilk yazılırken `CREATE OR REPLACE FUNCTION` ile tanımlanmalıdır.

### 4.3 OUT ile

Aynı fonksiyon `OUT` ile de yazılabilir. Bu kez `RETURNS` yazılmaz; parametre listesinde, parantez kapanmadan, giriş parametrelerinin ardına `OUT num3 NUMERIC` eklenir. Bu, sonuç olarak `num3` diye bir değerin çıkacağını ve tipinin `numeric` olduğunu söyler. Ardından `AS` denip tek tırnak açılır ve yine `BEGIN ... END` arasına işlem yazılır. `num3` başlıkta tanımlanmış olduğu için `DECLARE` gerekmez; `num1` ile `num2`'nin toplamı `num3`'e atanır ve ayrı bir `RETURN` da gerekmez. Hoca bunu "daha pratik bir çözüm" olarak tanıttı.

<!-- BELİRSİZ: OUT sürümünün slaytı karelerde görünmüyor; kod aşağıda altyazıdaki anlatımdan kuruldu. -->

```sql
CREATE OR REPLACE FUNCTION ornek1 (num1 NUMERIC, num2 NUMERIC, OUT num3 NUMERIC) AS '
BEGIN
    num3 := num1 + num2;
END;
' LANGUAGE plpgsql;
```

## 5. Fonksiyonu Çalıştırmak ve Silmek

Fonksiyon `SELECT` ile, adı ve parametre değerleri verilerek çalıştırılır. Silmek için de bilinen `DROP` anahtar sözcüğü kullanılır: `DROP FUNCTION`, fonksiyonun adı ve parantez içinde bu kez parametre adları değil aldığı parametrelerin tipleri yazılır. `ornek1` iki `NUMERIC` aldığı için silme komutu aşağıdaki gibidir (ekrandan, 00:20:00):

```sql
SELECT fonksiyon_adı (parametre değerleri);
SELECT ornek1(22,63);

DROP FUNCTION  fonksiyon_adı (parametre tipleri);
DROP FUNCTION ornek1 (NUMERIC, NUMERIC);
```

`SELECT ornek1(22,63);` iki sayının toplamını, yani $22 + 63 = 85$ değerini döndürür (python ile doğrulandı).

## 6. Örnek 2: Departmana Göre Ortalama Maaş

Soru: adı verilen departmanda çalışanların ortalama maaşını bulun. Kullanıcıdan bir departman adı alınacaktır.

Fonksiyon `CREATE OR REPLACE FUNCTION` ile başlatılır ve bir ad verilir. Alınacak parametrenin adı `depname` gibi bir şey olsun. Tipi için `char` ya da `varchar` yazmak yerine `department.dname%TYPE` yazılır: departman adı alınacağı için `department` tablosundaki `dname` sütununun tipi neyse o alınır.

Ortalama maaş sayısal bir değer olacağından dönüş tipi sayısaldır; örnekte `real` kullanıldı. Hoca dönüşü bu kez de `RETURNS` ile verdi (istenirse `OUT` ile de verilebilirdi); burada yalnız dönüş tipi yazılır. Sonra `AS` denip tırnak açılır. Elde edilecek sonucu tutmak için `DECLARE` içinde `real` tipinde bir `maas` değişkeni tanımlanır; en sonda `RETURN maas` denecektir.

> **Ders sonrası not:** Hoca `real` tipinin "virgülden sonra yedi basamak kadar" tuttuğunu söyledi (altyazı bu kısımda bozuk). Büyük olasılıkla doğrusu: PostgreSQL'de `real` 4 baytlık kayan noktalı sayıdır ve yaklaşık 6 anlamlı ondalık basamak hassasiyet verir; ondalık noktadan sonraki basamak sayısı sabit değildir.

`BEGIN` ile `END` arasına asıl sorgu yazılır. Hoca önce elle yazılan sorguyu düşündürdü: "Sales departmanında çalışanların ortalama maaşı" istenseydi, `department` tablosunda Sales bulunur, maaşa ulaşmak için `employee` tablosuna gidilir; iki tablo departman numaraları üzerinden birleştirilir, `dname = 'Sales'` şartı yazılır ve `AVG(salary)` seçilir. Fonksiyonda tek fark, sabit ad yerine kullanıcının gönderdiği parametrenin yazılmasıdır: `dname = depname`. Sorgunun sonucunda tek bir değer gelir; bu değer `INTO maas` ile değişkene atanır. Sonra `RETURN maas;` ve `END;` yazılıp gövde kapatılır, sona dil eklenir.

<!-- BELİRSİZ: ornek2 gövdesinin tam metni karelerde görünmüyor; kod aşağıda altyazıdaki anlatımdan kuruldu. -->

```sql
CREATE OR REPLACE FUNCTION ornek2 (depname department.dname%TYPE)
RETURNS real AS '
DECLARE
    maas real;
BEGIN
    SELECT AVG(salary) INTO maas
    FROM employee, department
    WHERE dno = dnumber AND dname = depname;
    RETURN maas;
END;
' LANGUAGE plpgsql;
```

Çalıştırırken parametre tırnak içinde gönderilir; silerken parametrenin tipi yazılır (ekrandan, 00:25:00):

```sql
SELECT ornek2('Hardware')

DROP FUNCTION  ornek2 (department.dname%type)
```

**Soru:** `INTO`'nun `AS`'ten farkı nedir, yalnız `SELECT`'lerde mi kullanılabilir? **Cevap:** Hoca ikisinin aynı anlama gelip aynı görevi gördüğünü, `SELECT`'lerde kullanılan ifadenin `INTO` olduğunu söyledi.

> **Ders sonrası not:** Hoca `INTO` ile `AS`'in aynı görevi gördüğünü söyledi; büyük olasılıkla doğrusu şudur: `SELECT ... INTO değişken` sorgu sonucunu bir PL/pgSQL değişkenine atar, `AS` ise sütuna ya da tabloya takma ad verir ve fonksiyon tanımında gövdeyi başlatır. İkisi aynı işi yapmaz.

## 7. Örnek 3: Parametre Almayan, OUT ile Değer Veren Fonksiyon

Soru: `department` tablosunda en küçük ve en büyük departman numaralarını bulup `min_depno` ve `max_depno` değişkenlerine atayın.

Bu soru kullanıcıdan bir şey almayı gerektirmez, ama bir atama ve sonucun gösterilmesini ister. Bu iş yalnız `OUT` ile halledilebilir. Fonksiyon oluşturulur, adı verilir, parantez içinde iki `OUT` değişkeni yazılır; tipleri departman numarası sütununun tipidir. `AS` denip tırnak açılır, `BEGIN`'den sonra `department` tablosunda `dnumber` sütununun minimumu ve maksimumu bulunur ve `INTO` ile `OUT` değişkenlerine sırasıyla atanır. Tek tablo, yani yalnız `department` kullanılır.

<!-- BELİRSİZ: Örnek 3'ün slaytı karelerde görünmüyor; fonksiyon adı ve değişken adları altyazıdan ("min depno", "max depno") kuruldu. -->

```sql
CREATE FUNCTION ornek3 (OUT min_depno department.dnumber%TYPE,
                        OUT max_depno department.dnumber%TYPE) AS '
BEGIN
    SELECT MIN(dnumber), MAX(dnumber) INTO min_depno, max_depno
    FROM department;
END;
' LANGUAGE plpgsql;
```

Parametre almadığı için çalıştırılırken fonksiyon adından sonra parantez açılıp kapatılır; silerken de `DROP FUNCTION` ile adı verilir.

## 8. Örnek 4: RETURNS void ve IF ile Koşullu Güncelleme

### 8.1 Önce basit hâli

Hoca önce bir hatırlatma sorusu sordu: 6 numaralı departmanda çalışanların sayısı nasıl bulunur? Basit bir SQL sorgusudur: `employee` tablosunda departman numarası 6 olanlar bulunur ve `COUNT` ile sayılır. Fonksiyon içinde bu sayı bir değişkene atanıp döndürülebilir.

### 8.2 Koşullu hâli

Sonra soru bir adım ileri taşındı (ekrandan, 00:30:00):

> **Örnek 4 (parametre almayan, dönüş tipi void olan örnek):** 6 no'lu departmanda çalışanların sayısı 10'dan azsa departmandaki tüm çalışanların maaşına %5 zam yapın.

Burada bir koşul sağlanırsa bir değişiklik istenir. Kullanıcıdan bir şey almak gerekmez. Bir şey döndürmek de gerekmez: istenen işlem yapılacak ve fonksiyon bitecektir, ekranda ayrıca bir şey gösterilmeyecektir. Bu yüzden dönüş `void` yazılır.

Slayttaki iskelet (ekrandan, 00:30:00):

```sql
CREATE FUNCTION ornek4 ()
RETURNS void AS '
DECLARE
    num_worker NUMERIC(3) := 0;
BEGIN
    ........
END;
' LANGUAGE  'plpgsql';
```

`DECLARE`'da `num_worker` adlı bir değişken tanımlanıp başlangıç değeri 0 verilir; bu, `BEGIN` ile `END` arasında kullanılacaktır. Gövde iki bloktan oluşur:

- Birinci blokta 6 numaralı departmanda çalışanların sayısı bulunur ve `num_worker`'a atanır.
- İkinci blokta bu değer kontrol edilir. Bunun en temel yolu `IF` ifadesidir. Şart sağlanırsa bir `UPDATE` yapılır: `UPDATE employee`, alt satırda `SET` ile maaş 1.05 ile çarpılır (%5 zam), şart olarak da yalnız departman numarası 6 olanlar seçilir. Bütün kayıtlara değil, yalnız 6 numaralı departmana zam yapılır.

`IF` bloğu, başka dillerdeki süslü parantezi kapatmak gibi, `END IF` ile kapatılır; sonra `BEGIN` bloğu `END` ile kapanır.

<!-- BELİRSİZ: Örnek 4'ün tam gövdesini gösteren slayt karelerde görünmüyor; SELECT ve UPDATE satırları altyazıdan kuruldu. -->

```sql
CREATE FUNCTION ornek4 ()
RETURNS void AS '
DECLARE
    num_worker NUMERIC(3) := 0;
BEGIN
    SELECT COUNT(*) INTO num_worker FROM employee WHERE dno = 6;
    IF num_worker < 10 THEN
        UPDATE employee SET salary = salary * 1.05 WHERE dno = 6;
    END IF;
END;
' LANGUAGE 'plpgsql';
```

**Soru:** `OUT` kullandığımız için `RETURN` yazmadık; `OUT` yazmadığımızda dönüşü yazmak zorunda mıyız? **Cevap:** Evet, dönüş mutlaka belirtilmelidir. Fonksiyon bir şey döndürmeyecekse bile `RETURNS void` olarak belirtilir.

## 9. Koşul Yapıları: IF / ELSIF / ELSE ve CASE

### 9.1 IF

Başka dillerdeki gibi PL/pgSQL'de de birden fazla koşul sıralanabilir. `IF` yazılır, koşul ve yapılacaklar verilir; başka bir koşul eklenecekse ara koşul anahtar sözcüğüyle yeni koşul ve yapılacaklar yazılır. En sondaki `ELSE`'e koşul verilmez; geri kalan her durumda ne yapılacaksa o yazılır. Blok `END IF;` ile kapatılır.

```text
IF koşul1 THEN
    yapılacaklar1;
ELSIF koşul2 THEN
    yapılacaklar2;
ELSE
    yapılacaklar3;
END IF;
```

> **Ders sonrası not:** Altyazıda ara koşul anahtar sözcüğü "elif" diye geçiyor. PL/pgSQL'de doğru yazım büyük olasılıkla `ELSIF` (ya da eş anlamlı `ELSEIF`) biçimindedir; `ELIF` geçerli değildir.

Slayttaki örnekte bir sayının durumu kontrol edilir: sayı sıfırsa "zero", sıfırdan büyükse "positive", sıfırdan küçükse "negative" yazdırılır; bunların hiçbiri değilse (sayı NULL demektir) "NULL" yazdırılır. Böylece `if`, `else if`, `else if`, `else` zincirinin nasıl yazıldığı görülür.

<!-- BELİRSİZ: IF örneğinin slaytı karelerde görünmüyor; aşağıdaki parça altyazıdaki anlatımdan kuruldu, değişken adları ve mesaj metinleri tahminidir. -->

```sql
IF number = 0 THEN
    result := 'zero';
ELSIF number > 0 THEN
    result := 'positive';
ELSIF number < 0 THEN
    result := 'negative';
ELSE
    result := 'NULL';
END IF;
```

Hoca bu slaytın bir fonksiyonun yalnız küçük bir parçası olduğunu, bu hâliyle çalıştırılamayacağını belirtti. Çalışması için `result` değişkeninin `DECLARE`'da `text` olarak tanımlanması ve fonksiyonun sonunda `RETURN result;` yazılması gerekir; ayrıca parantez kullanımları da düzeltilmelidir.

### 9.2 CASE

Diğer koşul yapısı `CASE`'tir; başka dillerdeki `switch case`'e karşılık gelir. `CASE`'ten sonra değişken ya da parametre (seçici) yazılır, ardından her durum için `WHEN koşul THEN yapılacaklar;` sıralanır. Hiçbir koşul tutmadığında `ELSE` ile ne yapılacağı yazılır. `CASE` ile açılan blok `END CASE;` ile kapatılır (ekrandan, 00:35:00):

```sql
CASE secici
        WHEN secici_kosulu1 THEN yapilacaklar1;
        WHEN secici_kosulu2 THEN yapilacaklar2;
        ...
        WHEN secici_kosuluN THEN yapilacaklarN;
[ELSE secici_kosulu(N+1)]
END CASE;
```

Örnekte `x` adlı integer bir değişken vardır. `x` 1 ya da 2 ise bir mesaj, 3 ya da 4 ise başka bir mesaj yazdırılır; 5, 6, 8, 10 gibi başka bir değer gönderilmişse `ELSE`'teki mesaj yazdırılır. Fonksiyonun tamamında `CREATE OR REPLACE FUNCTION` ile ad verilir, fonksiyon `integer` tipinde bir `x` alır, `RETURNS text` ile metin döndürür; mesaj `DECLARE`'da `text` olarak tanımlanır ve `BEGIN ... END` arasında `CASE` yazılır. Kullanıcı `SELECT my_function(1)` gibi bir değerle çalıştırdığında, gönderilen parametreye göre üç mesajdan biri döner.

<!-- BELİRSİZ: CASE örneğinin fonksiyon adı ve mesaj metinleri karelerde görünmüyor; aşağıdaki yapı altyazıdan kuruldu, metinler genel yer tutucudur. -->

```sql
CREATE OR REPLACE FUNCTION my_function (x integer)
RETURNS text AS '
DECLARE
    msg text;
BEGIN
    CASE x
        WHEN 1, 2 THEN msg := ''birinci mesaj'';
        WHEN 3, 4 THEN msg := ''ikinci mesaj'';
        ELSE msg := ''diğer değerler için mesaj'';
    END CASE;
    RETURN msg;
END;
' LANGUAGE plpgsql;
```

## 10. Döngüler: WHILE ve FOR, RAISE NOTICE

### 10.1 WHILE

`WHILE`'dan sonra koşul yazılır; koşul sağlandığı sürece `LOOP` içindeki işler yapılır. Döngü `END LOOP;` ile kapatılır.

```text
WHILE koşul LOOP
    yapılacaklar;
END LOOP;
```

### 10.2 FOR

`FOR`'dan sonra bir sayaç ifadesi verilir, `IN` denip başlangıç ve bitiş değerleri yazılır; başlangıç ile bitiş arasına iki nokta (`..`) konur. Örneğin `FOR x IN 1..5 LOOP` birden beşe kadar, yani beş kez döngüye girmek demektir; içerideki işler beş kez çalışır.

Örnekte her turda `x`'in o anki değeri yazdırılır. Bunun için `RAISE NOTICE` kullanılır. `RAISE NOTICE` çıktısı Data Output sekmesinde sonuç olarak değil, Messages sekmesinde bilgilendirme mesajı olarak görünür. Çalıştırılan örneğin çıktısı (ekrandan, 00:40:00):

```text
NOTICE:  Sayı: 1
NOTICE:  Sayı: 2
NOTICE:  Sayı: 3
NOTICE:  Sayı: 4
NOTICE:  Sayı: 5
DO

Query returned successfully in 135 msec.
```

<!-- BELİRSİZ: Döngü kodunun kendisi karelerde görünmüyor; aşağıdaki biçim çıktıdan ve anlatımdan kuruldu. -->

```sql
DO $$
BEGIN
    FOR x IN 1..5 LOOP
        RAISE NOTICE 'Sayı: %', x;
    END LOOP;
END $$;
```

> **Ek bilgi (derste anlatılmadı):** Çıktının sonundaki `DO` satırı, kodun bir fonksiyon olarak kaydedilmeden `DO` ile anonim bir blok olarak çalıştırıldığını gösterir. `RAISE NOTICE` biçim metnindeki `%` işareti, virgülden sonra verilen değerin yerine konacağı yerdir.

Döngü x = 1'den başlar ve 1, 2, 3, 4, 5 yazdırıp biter. Tersten, beşten bire yazdırmak için `REVERSE` sözcüğü kullanılır: `FOR x IN REVERSE 5..1` ile 5, 4, 3, ... diye geri gidilir. Birer birer değil istenen adımla artırıp azaltmak için ifadenin yanına `BY` yazılıp adım verilir.

```text
FOR x IN 1..5 LOOP ... END LOOP;            -- 1, 2, 3, 4, 5
FOR x IN REVERSE 5..1 LOOP ... END LOOP;    -- 5, 4, 3, 2, 1
FOR x IN a..b BY adım LOOP ... END LOOP;    -- adım adım ilerler
```

Hoca, döngüye verilen sayacın döngü sayısını belirlediğini vurguladı. `x`'i içeride kullanmak zorunlu değildir; içeride başka bir değişken artırılıp azaltılabilir, döngü yine beş kez döner. `WHILE` ve `FOR` döngüleri her zaman `END LOOP` ile biter. Fonksiyon yazarken ihtiyaca uygun döngü çeşidi seçilir.

## 11. Parametreyi Doğrudan Döndürmek

Şimdiye kadar sonuç döndürülürken ya bir değişken `DECLARE` edilip üzerinde işlem yapılıp `RETURN` ile döndürüldü ya da `OUT` ile dönüş belirtildi. Fonksiyon çok basitse buna gerek yoktur. Örnek soru: verilen sayıyı bir artırın. Bunun için alınan parametre doğrudan `RETURN t + 1;` ile döndürülebilir. `DECLARE` içinde bir sonuç değişkeni tanımlayıp `BEGIN`'de `sonuç := t + 1` yazıp `RETURN sonuç` demeye gerek kalmaz.

<!-- BELİRSİZ: Bu örneğin slaytı karelerde görünmüyor; fonksiyon adı ve parametre tipi tahminidir. -->

```sql
CREATE OR REPLACE FUNCTION bir_artir (t integer)
RETURNS integer AS '
BEGIN
    RETURN t + 1;
END;
' LANGUAGE plpgsql;
```

## 12. Örnek 6: Koşullu Zam Fonksiyonu Adım Adım

Labın son örneği aşamalı bir soruydu ve adım adım çözüldü (ekrandan, 00:45:00):

> **Örnek 6:** İsmi verilen bir departmanda çalışanların ortalama maaşı verilen bir değerden düşük ve o departmandaki kadın çalışanların maaşlarının toplamı verilen bir limitin üstündeyse, o departmanda 1'den fazla projede çalışanların maaşlarına yine verilen bir oranda zam yapan fonksiyonu yazınız.
>
> `SELECT kosullu_zam_yap('Research', 50000, 20000, 5);`

### 12.1 Parametreleri belirlemek

Sorudan kullanıcının dört değer vereceği anlaşılır:

- ismi verilen departman: `bolum_ismi`, tipi `department.dname%TYPE`;
- ortalama maaşın karşılaştırılacağı değer: `ort_maas`, tipi `real`;
- kadın çalışanların toplam maaşının karşılaştırılacağı limit: `f_top_maas`, tipi `employee.salary%TYPE`;
- zam oranı: `zam_orani`, tipi `real`.

Örnek çağrıda bunlar sırasıyla `'Research'`, 50000, 20000 ve 5'tir. Fonksiyon ekrana bir şey döndürmeyeceği için dönüş `VOID`'dir.

### 12.2 Değişkenler ve adımlar

`DECLARE` içinde üç değişken tanımlanır: gerçek ortalama maaş için `ger_ort_maas real`, kadınların maaş toplamı için `kadin_maaslari integer`, departman numarası için `bolum_no department.dnumber%TYPE`.

Adım 1: Kullanıcı bir bölüm ismi verir; bunun hangi departman numarasına karşılık geldiği `department` tablosundan bulunur ve `bolum_no`'ya atanır. Bu numaranın bilinmesi sonraki adımlarda pratiklik sağlar, çünkü `employee` tablosunda departman adı değil numarası (`dno`) vardır.

Adım 2: O departmandaki çalışanların ortalama maaşı bulunur. Bunun için `employee` tablosu yeterlidir; `salary` sütunu orada vardır ve `dno = bolum_no` verildiği anda ortalama hesaplanabilir. Sonuç `ger_ort_maas`'a atanır.

Adım 3: Soru yalnız ortalamanın küçük olmasını değil, kadın çalışanların maaş toplamının limitin üstünde olmasını da istediği için `IF`'e geçmeden önce bu toplam da bulunur. Yine `employee` tablosunda `dno = bolum_no` şartına cinsiyetin kadın olması (`sex = 'F'`) eklenir ve bu kez maaşların toplamı (`SUM`) alınıp `kadin_maaslari`'na atanır.

Adım 4: Değerler bulunduktan sonra koşul yazılır: gerçek ortalama maaş kullanıcının gönderdiği ortalama maaştan küçükse **ve** kadınların toplam maaşı gönderilen limitten büyükse zam yapılır.

Adım 5: Zam herkese değil, o departmanda birden fazla projede çalışanlara yapılır. Birden fazla projede çalışanları bulmak için `works_on` tablosuna bakılır: her satır bir kişinin bir projede çalıştığını gösterir. Bu tablo `essn`'e göre gruplanıp her `essn`'in kaç kez geçtiği sayılırsa kişinin kaç projede çalıştığı bulunur. Örneğin bir kişi 5 projede çalışıyorsa 5 satırda, başka biri 3 projede çalışıyorsa 3 satırda görünür. `GROUP BY` ile birlikte kullanılan `HAVING` ile sayısı 1'den büyük olanlar alınır. Ayrıca yalnız o departmandakiler istendiği için `employee` ile `works_on` `ssn = essn` üzerinden birleştirilir ve `dno = bolum_no` şartı eklenir. `UPDATE`'te de `ssn IN (...)` ile bu alt sorgunun bulduğu kişiler güncellenir.

Slayttaki tam çözüm (ekrandan, 00:50:00):

```sql
CREATE OR REPLACE FUNCTION kosullu_zam_yap(bolum_ismi department.dname%TYPE, ort_maas real,
f_top_maas employee.salary%TYPE, zam_orani real) RETURNS VOID AS '
DECLARE
    ger_ort_maas real;
    kadin_maaslari integer;
    bolum_no department.dnumber%TYPE;
BEGIN
    SELECT dnumber INTO bolum_no FROM department WHERE dname = bolum_ismi;
    SELECT AVG(salary) INTO ger_ort_maas FROM employee WHERE dno = bolum_no;
    SELECT SUM(salary) INTO kadin_maaslari FROM employee WHERE dno = bolum_no AND sex = ''F'';
    IF ger_ort_maas < ort_maas AND kadin_maaslari > f_top_maas THEN
        UPDATE employee SET salary = salary*zam_orani/100 + salary WHERE ssn IN (SELECT essn
FROM employee, works_on WHERE
            ssn = essn AND dno = bolum_no GROUP BY essn HAVING COUNT(*) > 1);
    END IF;
END;
'LANGUAGE plpgsql;
```

Zam formülü `salary*zam_orani/100 + salary` biçimindedir; `zam_orani = 5` için bu, `salary * 1.05` ile aynıdır (örneğin 1000 için ikisi de 1050 verir; python ile doğrulandı).

> **Ek bilgi (derste anlatılmadı):** Slaytta `F` değeri iki tek tırnak arasında (`''F''`) görünüyor. Gövde tek tırnakla açıldığı için gövdenin içindeki bir metin sabitinin tırnakları iki kez yazılmalıdır; aksi hâlde ilk tırnak gövdeyi kapatır. Gövde `$$` ile açılsaydı `'F'` yazmak yeterli olurdu.

> **Ders sonrası not:** Hoca son örneği bitirirken "end if, end loop" dedi; slaytta döngü yoktur, gövde `END IF;` ve `END;` ile kapanır.

> **Hocanın vurgusu:** Sorgunun karmaşıklığı korkutmamalı; yapılması gerekenler adım adım, tek tek bulunur ve en sonda koşul uygulanır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:16:01): Girdi olarak verilen iki sayının toplamını döndüren fonksiyonu yazınız.

> **Çözüm:** Bölüm 4.1'deki `ornek1` (ekrandan, 00:40:00). `SELECT ornek1(22,63);` sonucu 85'tir.

**Soru 2** (derste sözlü, 00:20:40): Adı verilen departmanda çalışanların ortalama maaşını döndüren fonksiyonu yazınız.

> **Çözüm:** Bölüm 6'daki `ornek2`; parametre `department.dname%TYPE`, dönüş `real`, sorgu `employee` ile `department`'ı birleştirip `AVG(salary)`'yi `INTO maas` ile atar. Çağrı: `SELECT ornek2('Hardware')`.

**Soru 3** (derste sözlü, 00:25:28): Departman tablosunda minimum ve maksimum departman numaralarını bulup `min_depno` ve `max_depno` değişkenlerine atayınız.

> **Çözüm:** Bölüm 7'deki `ornek3`; iki `OUT` parametresi ve `SELECT MIN(dnumber), MAX(dnumber) INTO ...`.

**Soru 4** (ekrandan, 00:30:00): 6 no'lu departmanda çalışanların sayısı 10'dan azsa departmandaki tüm çalışanların maaşına %5 zam yapın.

> **Çözüm:** Bölüm 8.2; `RETURNS void`, `num_worker NUMERIC(3) := 0`, `COUNT` ile sayım, `IF num_worker < 10 THEN UPDATE employee SET salary = salary*1.05 WHERE dno = 6; END IF;`.

**Soru 5** (derste sözlü, 00:43:02): Verilen sayıyı bir artıran fonksiyonu yazınız.

> **Çözüm:** Bölüm 11; ayrı değişken tanımlamadan `RETURN t + 1;`.

**Soru 6** (ekrandan, 00:45:00): İsmi verilen bir departmanda çalışanların ortalama maaşı verilen bir değerden düşük ve o departmandaki kadın çalışanların maaşlarının toplamı verilen bir limitin üstündeyse, o departmanda 1'den fazla projede çalışanların maaşlarına yine verilen bir oranda zam yapan fonksiyonu yazınız. Örnek çağrı: `SELECT kosullu_zam_yap('Research', 50000, 20000, 5);`

> **Çözüm:** Bölüm 12'deki `kosullu_zam_yap` (ekrandan, 00:50:00).

## Dersin Toparlaması

Bu labda PostgreSQL'de PL/pgSQL ile fonksiyon yazmanın temeli kuruldu. Bir fonksiyonun başlığı (ad, önce ad sonra tip yazılan parametreler, `RETURNS` ya da `OUT` ile dönüş), tek tırnak ya da `$$` ile açılan gövdesi, `DECLARE` bölümündeki `:=` atamalı ve `%TYPE` kullanabilen değişken tanımları, `BEGIN ... END` arasındaki komutları ve sondaki `LANGUAGE plpgsql` bildirimi görüldü. Fonksiyonların `SELECT` ile çalıştırıldığı, `DROP FUNCTION` ile parametre tipleri verilerek silindiği ve geliştirirken `CREATE OR REPLACE FUNCTION`'ın tercih edildiği vurgulandı.

Ardından `IF ... ELSIF ... ELSE ... END IF`, `CASE ... WHEN ... END CASE`, `WHILE ... LOOP` ve `FOR ... IN [REVERSE] a..b [BY adım] LOOP` yapıları ile `RAISE NOTICE` çıktısı gösterildi. Son örnekte bir fonksiyonun içinde birden fazla sorgunun sonuçları değişkenlere alınıp birleşik bir koşulla `UPDATE` yapıldı; birden fazla projede çalışanlar `GROUP BY ... HAVING COUNT(*) > 1` alt sorgusuyla seçildi. Kapanışta bir öğrencinin sorusu üzerine trigger'ların da sonraki lablarda görüleceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
