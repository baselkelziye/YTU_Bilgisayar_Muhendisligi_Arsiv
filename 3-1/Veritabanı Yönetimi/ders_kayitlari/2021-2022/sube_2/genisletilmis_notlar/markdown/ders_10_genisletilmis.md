# Ders 10 Genişletilmiş Notu: PL/pgSQL ile Fonksiyon Tanımlama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Çerçevesi
- 2. Fonksiyonlar Neden Kullanılır?
- 3. Dönüş Biçimleri
- 4. Fonksiyon Tanımının İskeleti
- 5. Değişken Tanımları
- 6. Örnek 1: İki Sayının Toplamı
- 7. Fonksiyonun Çalıştırılması ve Silinmesi
- 8. Örnek 2: Departmanın Ortalama Maaşı ve INTO
- 9. Parametre Almayan Fonksiyonlar
- 10. IF ile Koşullu Güncelleme
- 11. Denetim Yapıları ve Döngüler
- 12. Çok Koşullu Zam Fonksiyonu
- Örnek Sorular

## 1. Oturumun Çerçevesi

Bu kayıt dersin laboratuvar oturumudur. Konu anlatımı bir laboratuvar sunusunun slaytları üzerinden yürüdü; zaman zaman pgAdmin'in sorgu editörüne geçilip örnekler önceki laboratuvarlarda kullanılan şirket veritabanında (EMPLOYEE, DEPARTMENT, WORKS_ON tabloları) çalıştırıldı. Bugünün konusu PostgreSQL'in yordamsal dili (Procedural Language) PL/pgSQL ile fonksiyon tanımlamaktır. Aynı dille tetikleyiciler (trigger) de yazılır, ama onlar bir sonraki laboratuvarın konusudur; bu oturumda yalnız fonksiyonlara bakıldı.

## 2. Fonksiyonlar Neden Kullanılır?

Hangi programlama dili düşünülürse düşünülsün, hepsinde fonksiyon vardır; fonksiyonsuz bir program düşünmek zordur. Fonksiyonlar işi kolaylaştırır: Tekrar tekrar yapılan bir işlem bir kez yazılır, sonra çağrılır.

PL/pgSQL fonksiyonlarının veritabanı açısından asıl kazancı, düz SQL ile yapılamayan şeyleri yapabilmektir. Düz SQL'de çok karmaşık, iç içe sorgular yazılabilir; ama `for`, `if`, `while` ve değişken ataması olan bir programlama diliyle neler yapılabildiği ortadadır. Bu yüzden karmaşık işler için bu dil tercih edilir. Hatta basit bir işlem bile, bir döngü ya da koşul gerektiriyorsa, fonksiyon içinde yazılmayı tercih edilebilir. SQL'in kendi içinde hazır tanımlı fonksiyonları da vardır (AVG, MAX gibi); PL/pgSQL ile ise yapılacak işe özel fonksiyonlar yazılır.

Bu dilin seçilmesinin sebebi SQL ile tümleşik olmasıdır: SQL'de tanımlı bütün veri tipleri ve hazır fonksiyonlar yazılan kodun içinde doğrudan kullanılabilir.

## 3. Dönüş Biçimleri

C'de bir fonksiyon tanımlanırken dönüş tipi yazılır (`int` ya da `void`); fonksiyon ya bir şey döndürür ya hiçbir şey döndürmez. PL/pgSQL'de çok daha fazla seçenek vardır:

- Tek bir değer döndürülebilir. Bu değer basit bir tip (integer, metin vb.) olabilir.
- Birden çok değer döndürülebilir.
- Tablo gibi birden fazla alan içeren bir yapı döndürülebilir.
- Bir tablonun işaretçisi (cursor) döndürülebilir.
- Hiçbir şey döndürülmeyebilir.

Tek bir değerin döndürülmesi bile farklı sözdizimleriyle yazılabilir; hangisinin kullanılacağı biraz tercih meselesidir. Slayttaki kurala göre birden fazla değer döndürülecekse `OUT` kullanılır; tek bir değer döndürülecekse `OUT` kullanılabilir de kullanılmayabilir de.

Bir SQL nesnesi `CREATE` ile oluşturulur (`CREATE TABLE`, `CREATE DATABASE`). Slayta göre standart PostgreSQL'de bu dil kullanılmadan önce `CREATE LANGUAGE plpgsql` ile oluşturulmalıdır. pgAdmin kurulumunda dil kendiliğinden geldiği için bu komutu yazmaya gerek yoktur; yazılırsa dilin zaten var olduğu söylenir.

## 4. Fonksiyon Tanımının İskeleti

Fonksiyonlar da `CREATE FUNCTION` ile oluşturulur. Slayttaki şablon şöyledir (ekrandan, 00:10:00):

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

Şablon çok anahtar sözcük içerdiği için karmaşık görünür, ama bu bir iskelettir; yazılan fonksiyonların hepsini içermesi gerekmez, çoğu bundan daha kısadır. Parçalar sırayla şunlardır:

- `CREATE FUNCTION` ve fonksiyonun adı.
- Parantez içinde parametreler (varsa). C'de önce tip sonra ad yazılırken (`int a`), burada önce ad sonra tip yazılır (`num1 NUMERIC`).
- Döndürülecek değer parametre listesinde belirtilmek istenirse, parametrenin başına `out` konur. Bu, fonksiyonun o değişkeni döndüreceğini ifade eder.
- Dönüş parametre listesinde yazılmadıysa `RETURNS` sözcüğünden sonra çıktının tipi yazılır (numeric, integer vb.).
- `AS` sözcüğü; buraya kadarki kısım fonksiyonun imzasıdır (tipler, ne döneceği).
- Gövdeyi sınırlayan işaret. C'de gövde süslü parantezle açılıp kapanır; burada parantez yoktur. Gövde ya başına ve sonuna konan iki dolar işareti `$$` arasına ya da tek tırnak `'` arasına yazılır. Gövdenin içinde tırnak kullanılıyorsa `$$` seçmek daha mantıklıdır; böylece kaçış karakteriyle uğraşılmaz. Gövdede tırnak yoksa tek tırnak da kullanılabilir.
- `DECLARE` bölümü isteğe bağlıdır. Fonksiyon içinde değişken kullanılacaksa hepsi burada, baştan tanımlanır; gövdenin ortasında "aklıma geldi, şimdi tanımlayayım" denemez.
- `BEGIN` ve `END` arası, süslü parantezin açılıp kapanması gibidir. Asıl mantık burada kurulur.
- `RETURNS` ile tip verildiyse gövdede `RETURN` ile değer döndürülür; diğer dillerdeki `return` gibi.
- `EXCEPTION` bölümünde kural dışı durumlar yazılabilir; bu laboratuvarın konusu değildir.
- Son olarak gövde sınırlayıcısı kapatılır ve `LANGUAGE plpgsql` yazılır.

## 5. Değişken Tanımları

`DECLARE` bölümündeki tanımlar ad ve tip sırasıyla yazılır. Slayttaki örneklerde `user_id` adlı değişkenin tipi `INTEGER`, `quantity` adlı değişkenin tipi `NUMERIC`'tir. <!-- BELİRSİZ: DECLARE slaytı karede görülmedi; altyazıda "URL, BARÇA" diye geçen satır büyük olasılıkla VARCHAR tipli bir url değişkenidir. -->

Önemli bir olanak, değişkenin tipini doğrudan yazmak yerine veritabanındaki bir tablo sütununa bağlamaktır: `tablo.sutun%TYPE` yazılırsa değişkenin tipi o sütunun tipi neyse o olur. Bu, Örnek 2'de kullanılacaktır.

## 6. Örnek 1: İki Sayının Toplamı

En basit örnek, iki sayıyı toplayan fonksiyondur. Slayttaki soru ve kod şöyledir (ekrandan, 00:15:00):

> Girdi olarak verilen 2 sayının toplamını bulan fonksiyonu yazınız ve (22,63) parametreleri için çalıştırınız.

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

İki sayı toplanacağı için iki parametre gerekir: `num1` ve `num2`, ikisi de `NUMERIC`. İki sayının toplamı yine sayı olacağı için dönüş tipi `numeric`'tir. `AS`'den sonra gövde tek tırnakla açılır. Doğrudan `RETURN num1 + num2;` de yazılabilirdi; burada sonucu bir değişkene atayıp onu döndürmek gösterilmek istendiği için `DECLARE` altında `toplam NUMERIC;` tanımlanır. `BEGIN` ile `END` arasında iki sayı toplanıp `toplam`'a atanır. Atama `=` ile değil, akış diyagramlarındaki gibi `:=` ile yapılır. Sonra `RETURN toplam;` ile değer döndürülür.

`SELECT ornek1(22, 63);` çağrısı $22 + 63 = 85$ sonucunu verir (ara adım eklendi).

### 6.1 CREATE OR REPLACE

Bir tablo ikinci kez oluşturulmaya çalışıldığında "bu tablo zaten var" hatası alınıyordu. Fonksiyonlar için de durum aynıdır: `CREATE FUNCTION ornek1` ikinci kez çalıştırılırsa `ornek1` adında bir fonksiyon zaten olduğu söylenir ve yeni hâli kaydedilmez. Fonksiyon yazarken genelde biraz yazılır, denenir, biraz daha eklenir; yani aynı fonksiyon defalarca değiştirilir. Bu yüzden "oluştur ya da varsa değiştir" anlamındaki `CREATE OR REPLACE FUNCTION` yazılır. İlk oluşturmada `CREATE FUNCTION` da yeter, ama pratikte hep `CREATE OR REPLACE` kullanılır.

### 6.2 RETURN'süz Yazım

Aynı fonksiyon `OUT` parametresiyle de yazılabilir. Parametre listesi `num1 NUMERIC, num2 NUMERIC` olarak kalır ve listeye `OUT num3 NUMERIC` eklenir; döndürülecek değişken böylece parantez içinde tanımlanmış olur. Tipi ve ne olduğu belli olduğu için `DECLARE` ile yeniden tanımlamaya gerek yoktur. Gövdede yalnız iki sayının toplamı `num3`'e atanır. `OUT` denildiği için `END`'e gelindiğinde bu değişkende ne varsa o döner; ayrıca `RETURN num3` yazmaya gerek yoktur. İlk yazımda yalnız tip belirtilip `RETURN` ile hangi değerin döneceği yazılıyordu; bu yazımda dönecek değer baştan kesindir. <!-- BELİRSİZ: RETURN'süz yazım slaytının kodu karede görülmedi; anlatım altyazıdan alındı. -->

Bu yazımın bir kolaylığı, birden fazla değer döndürebilmesidir: Listeye bir de `OUT num4` eklenip gövdede ona da bir değer (örneğin 0) atanırsa fonksiyon hem `num3`'ü hem `num4`'ü döndürür.

## 7. Fonksiyonun Çalıştırılması ve Silinmesi

Fonksiyon için ayrı bir yer yoktur: `SELECT`, `FROM`, `WHERE` sorgularının yazıldığı pgAdmin sorgu aracına (Query Tool) yazılıp çalıştırılır. `CREATE FUNCTION` çalıştırıldığında fonksiyon, veritabanının ağacında tabloların yanındaki "Functions" düğümünde görünür. PL/pgSQL dili de pgAdmin'de kendiliğinden yüklüdür.

Fonksiyon `SELECT` ile çağrılır: `SELECT` yazılır, ardından fonksiyonun adı ve varsa parametreleri. Aslında önceki laboratuvarlarda kullanılan AVG, MAX, MIN gibi fonksiyonlar da `SELECT` içinde çağrılıyordu.

Yazılan bir fonksiyonu silmek için SQL'in alışılmış `DROP` komutu kullanılır: `DROP FUNCTION` yazılır, ardından fonksiyonun adı ve parametre tipleri. Parametre tiplerinin de yazılması gerekir, çünkü programlamadaki aşırı yükleme (overload) bu dilde de vardır: Aynı adla, farklı parametreler alan birden çok fonksiyon yazılabilir. Hangisinin silineceği ancak parametre tipleriyle belirlenir.

## 8. Örnek 2: Departmanın Ortalama Maaşı ve INTO

İkinci örnek, normal bir sorguyla da bulunabilecek bir bilgiyi fonksiyon içinde hesaplar (ekrandan, 00:20:00):

> Adı verilen bir departmandaki çalışanların ortalama maaşını bulan bir fonksiyon yazınız.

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

Parametre `depname`'in tipi `department.dname%type`'tır: DEPARTMENT tablosundaki `dname` sütununun tipi neyse o. Departman adının hangi tipte tutulduğu bilinmeyebilir ya da ileride değişebilir; böyle yazmak bu yüzden daha iyidir. Ortalama maaş gerçel bir sayı olduğu için dönüş tipi `real` seçilmiştir. Gövde tek tırnakla açılır ve sonucu tutmak için `maas` değişkeni tanımlanır.

`BEGIN` ile `END` arasındaki sorgu, EMPLOYEE ile DEPARTMENT tablolarını birleştirir (`e.dno = d.dnumber`), adı parametreye eşit olan departmanı seçer ve ortalama maaşı alır. `INTO maas` dışında bu, şimdiye kadar yazılan sorguların aynısıdır. `INTO`, sorgunun sonucunu değişkene atar; bir değişken atamasına benzer. Ardından `maas` döndürülür.

Slayttaki not: "real veri tipi, virgülden sonra 7 basamak tutar."

> **Ders sonrası not:** Slaytta `real` için "virgülden sonra 7 basamak" yazıyor. PostgreSQL'de `real` 4 baytlık kayan noktalı tiptir; büyük olasılıkla doğru ifade "toplamda yaklaşık 6 anlamlı basamak duyarlılık"tır, ondalık kısım için sabit bir basamak sayısı yoktur.

### 8.1 INTO'nun Fonksiyon Dışındaki Anlamı

Derste `INTO` sözcüğünün davranışı pgAdmin'de gösterildi. Sorgu önce `INTO` olmadan çalıştırıldı; departman adı yerine bir değer yazmak gerektiği için `Research` departmanı kullanıldı ve ortalama sütununa `AS` ile `ortalama` adı verildi. Sonra aynı sorgu `SELECT AVG(salary) INTO ortalama FROM ...` biçiminde, fonksiyon dışında düz SQL olarak çalıştırıldı. Ekranda bir sonuç görünmedi; ama sorgu ikinci kez çalıştırılınca "ortalama adlı ilişki (relation) zaten var" hatası geldi. Yani düz SQL'de `INTO`, sorgunun sonucuyla yeni bir tablo oluşturur. Bu örnekte sonuç tek sayı olduğu için tablo da tek değerlidir.

Kısacası `INTO` fonksiyon içinde değişkene atama yaparken, fonksiyon dışında sorgu sonucundan yeni bir tablo oluşturur. Ardından `ornek2` fonksiyonu da `SELECT` ile çağrılıp sonucu görüldü ve silme komutu yeniden hatırlatıldı.

## 9. Parametre Almayan Fonksiyonlar

### 9.1 Örnek 3: En Küçük ve En Büyük Departman Numarası

Önceki fonksiyonlar hep parametre alıyordu; bu örnek hiçbir parametre almaz, çağrılırken bir şey verilmez. Soru: "Departman tablosundaki minimum ve maksimum departman numarasını bulup iki değişkene atayan fonksiyonu yazınız." Bu iki değişken döndürülmek istendiği için ikisi de `OUT` ile, ad ve tipleriyle parametre listesinde tanımlanır. `DECLARE` ile tanımlanacak başka bir şey yoktur.

`INTO`, birden çok değeri birden çok değişkene atamak için de kullanılabilir: "şunu şuna, şunu şuna ata". Sorgu DEPARTMENT tablosundaki en küçük ve en büyük departman numarasını bulur, `INTO` ile iki `OUT` değişkenine atar. `OUT` kullanıldığı için `RETURN` yazılmaz. Örnek 2'de sonuç tek değerliydi; bu fonksiyonun sonucunda iki alan bulunur. <!-- BELİRSİZ: Örnek 3 kodunun değişken adları karede görülmedi. -->

### 9.2 Yardımcı Örnek: 6 Numaralı Departmanın Çalışan Sayısı

Bir sonraki örneğe hazırlık olarak şu slayt gösterildi (ekrandan, 00:25:00):

> 6 no'lu departmanda çalışanların sayısını bulunuz.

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

Sorguyu yazmayı zaten biliyoruz. Fonksiyon parametre almaz: Departman numarası soruda sabit (6) verilmiştir, kullanıcıya sorulacak bir şey yoktur. "Numarası verilen departman" denseydi departman numarası parametre olarak alınırdı. `count(*)` sonucu `INTO` ile `OUT` değişkeni `calisan_sayisi`'na atanır.

## 10. IF ile Koşullu Güncelleme

Örnek 4: "6 numaralı departmanda çalışanların sayısı 10'dan azsa, departmandaki çalışanların maaşına %5 zam yapalım." Bu örneğin amacı işin içine "şöyleyse böyle yap" yapısını, yani `if`'i sokmaktır.

Fonksiyon maaşlara zam yapar; özellikle döndürmesi gereken bir şey yoktur. Hiçbir şey döndürmeyen fonksiyonda `RETURNS void` yazılır. `DECLARE` altında çalışan sayısını tutacak değişken tanımlanır ve 0 başlangıç değeri verilir. Gövdede önce yardımcı örnekteki sorguyla 6 numaralı departmanın çalışan sayısı bulunup bu değişkene atanır.

`IF` sözdizimi şöyledir: `IF` yazılır, koşul yazılır, ardından diğer dillerde parantez açılacak yerde `THEN` denir; `THEN` bloğun başladığını gösterir. Blok `END IF;` ile biter. Bloğun içinde EMPLOYEE tablosundaki maaşları güncelleyen `UPDATE` yazılır: maaş, maaş çarpı 1,05 yapılır ve yalnız 6 numaralı departmandakiler güncellenir. Yapı aşağıdaki gibidir. <!-- BELİRSİZ: Örnek 4 kodu karede görülmedi; yapı altyazıdan kuruldu, değişken adı ve çarpanın yazılışı slayttakinden farklı olabilir. -->

```sql
-- altyazıdan kurulmuş yapı; slayt kodu doğrulanmadı
CREATE OR REPLACE FUNCTION ornek4()
RETURNS void AS '
DECLARE
    calisan_sayisi NUMERIC := 0;
BEGIN
    SELECT count(*) INTO calisan_sayisi FROM employee WHERE dno = 6;
    IF calisan_sayisi < 10 THEN
        UPDATE employee SET salary = salary * 1.05 WHERE dno = 6;
    END IF;
END;
' LANGUAGE plpgsql;
```

## 11. Denetim Yapıları ve Döngüler

`BEGIN` ile `END` arasına C'de ya da başka bir dilde yazılabilen her şey yazılabilir: bilinen SQL komutları, bu komutlarda kullanılan fonksiyonlar, değişkenler üzerinde istenen işlemler, koşullar (`IF` ya da `CASE`), döngüler (`FOR`, `WHILE`). Tek fark, kullanılacak bütün değişkenlerin fonksiyona başlamadan önce `DECLARE` altında tanımlanmasıdır.

### 11.1 IF, ELSIF, ELSE

`IF` varsa `ELSE` ve "else if" de vardır. Python'da `elif`, başka dillerde `else if` yazılan yapı burada `ELSIF`'tir. Her `ELSIF`'ten sonra yeniden koşul yazılır ve `THEN` denir; hiçbiri sağlanmıyorsa `ELSE` bloğu çalışır. Bütün yapı yine `END IF;` ile biter; böylece `IF`'in nerede başlayıp nerede bittiği bellidir. Slayttaki örnekte bloklarda bir metin değişkenine değer atanıyordu.

```text
IF kosul1 THEN
    ...
ELSIF kosul2 THEN
    ...
ELSE
    ...
END IF;
```

Diğer dillerdeki `switch case`'in karşılığı `CASE` yapısı da vardır; derste sözdizimi gösterilip geçildi. Hocaya göre `IF` daha çok tercih edilir.

### 11.2 WHILE ve FOR

Asıl güç döngülerdedir. `WHILE` döngüsünde `WHILE` ve koşul yazılır; `IF` nasıl `END IF` ile kapanıyorsa döngüler de `LOOP` ile açılıp `END LOOP` ile kapanır, yapılacak işlemler araya yazılır.

`FOR` döngüsünün farklı türleri vardır: başlangıçtan bitişe kadar sayan bir değişken; kaçar kaçar gidileceği; artarak mı azalarak mı gidileceği. `REVERSE` denince büyükten küçüğe, denmezse küçükten büyüğe gidilir; birden fazla artırılacaksa `BY` ile adım verilir.

`RAISE NOTICE`, Python'daki `print`'in karşılığıdır; genelde hata ayıklarken ya da bir şey yazdırırken kullanılır. Çıktısı sonuç tablosunda değil, pgAdmin'in mesajlar (Messages) bölümünde görünür. Slayttaki üç örnek `DO $$ ... $$` bloğu içinde yazılmıştır (ekrandan, 00:30:00):

```sql
DO $$
BEGIN
    FOR x IN 1 .. 5
    LOOP
        RAISE NOTICE 'Sayı: %', x;
    END LOOP;
END; $$
```

```sql
DO $$
BEGIN
    FOR x IN REVERSE 5 .. 1
    LOOP
        RAISE NOTICE 'Sayı: %', x;
    END LOOP;
END; $$
```

```sql
DO $$
BEGIN
    for x IN REVERSE 5 .. 1 BY 2
    LOOP
        RAISE NOTICE 'Sayı: %', x;
    END LOOP;
END; $$
```

Birincisi `x`'i 1'den 5'e kadar tek tek yazdırır; ikincisi 5'ten 1'e azalarak; üçüncüsü 5'ten 1'e ikişer azalarak (5, 3, 1). `'Sayı: %'` metnindeki `%` yer tutucusunun yerine `x`'in değeri yazılır. Bu bloklar herhangi bir fonksiyonun gövdesine konup incelenebilir.

> **Ek bilgi (derste anlatılmadı):** `DO $$ ... $$` PostgreSQL'de adsız (anonim) bir kod bloğu çalıştırır; fonksiyon oluşturmadan PL/pgSQL kodu denemek için kullanılır. Blok bir değer döndüremez, bu yüzden çıktı `RAISE NOTICE` ile alınır.

### 11.3 RETURN Yanında İşlem

Ardından gelen kısa örnekte fonksiyon tek bir sayı alır ve `RETURN` satırında doğrudan `t + 1` döndürür. Bu örneğin amacı, matematiksel işlemin ayrı bir değişkene atanmadan `RETURN`'ün yanında yapılabildiğini göstermektir. <!-- BELİRSİZ: Bu örneğin slaytı karede görülmedi; parametre adı ve tipi doğrulanmadı. -->

## 12. Çok Koşullu Zam Fonksiyonu

Son örnek, adım adım işlem gerektiren, biraz karmaşık bir sorudur:

> İsmi verilen bir departmanda çalışanların ortalama maaşı verilen bir değerden küçükse ve o departmandaki kadın çalışanların maaşlarının toplamı verilen bir limitin üstündeyse, o departmanda birden fazla projede çalışanların maaşlarına verilen bir oranda zam yapan fonksiyonu yazınız.

Soru ilk okumada anlaşılması zor bir sorudur; parçalara ayrılarak okunur. İsmi verilen tek bir departman vardır ve bütün işlem bu departmanda yapılır. Bu departmanda çalışanların bir ortalama maaşı vardır; bu ortalama, kullanıcının vereceği bir değerden küçük olmalıdır. Ayrıca departmandaki kadın çalışanların maaşlarının toplamı, yine kullanıcının vereceği bir limitten büyük olmalıdır. İki koşul `AND` ile bağlanır: Birincisi ortalama maaşla, ikincisi toplam maaşla ilgilidir. İkisi de sağlanırsa zam yapılır; zam oranı da parametre olarak verilir. Ama herkese değil, yalnız birden fazla projede çalışanlara zam yapılır.

Parametreler:

- Departman adı: tipi `department.dname%type`.
- Ortalama maaş sınırı: ortalama gerçel sayı olduğu için `real`.
- Toplam maaş limiti: maaş sütununun tipi neyse o (`%type`).
- Zam oranı: sayı.

Fonksiyon yalnız zam yapacağı için bir şey döndürmez; dönüş `void`'dir.

`DECLARE` altında üç değişken tanımlanır: ortalama maaş, kadın çalışanların maaş toplamı ve departman numarası (bölüm no). Departman numarası gerekir, çünkü fonksiyona departmanın adı verilir, ama EMPLOYEE tablosunda departman numarası tutulur; addan numaraya geçmek gerekir.

Gövdedeki adımlar:

1. DEPARTMENT tablosundan adı verilen departmanın `dnumber`'ı `INTO` ile bölüm no değişkenine atanır.
2. Bu bölüm numarasındaki çalışanların ortalama maaşı bulunup ortalama değişkenine atanır.
3. Aynı bölümdeki kadın çalışanların maaşlarının toplamı bulunup toplam değişkenine atanır.
4. `IF ortalama < verilen_deger AND toplam > verilen_limit THEN` ile koşul kurulur.
5. Blokta `UPDATE` ile maaşa verilen oranda zam yapılır; zam ifadesi basit bir matematiksel ifadedir. Hangi çalışanların güncelleneceği `ssn IN (...)` ile belirlenir: Parantez içindeki alt sorgu, WORKS_ON tablosundan birden fazla projede çalışanların ssn listesini döndürür. Birden fazla projede çalışanları bulmak başlı başına ayrı bir soru olarak da sorulabilir.
6. `END IF;` ile koşul, `END;` ile fonksiyon biter. Zam yapılacaksa yapılmıştır; döndürülecek bir şey yoktur.

<!-- BELİRSİZ: Bu fonksiyonun slayt kodu karede görülmedi; alt sorgunun ve zam ifadesinin tam yazılışı doğrulanmadı. -->

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Girdi olarak verilen 2 sayının toplamını bulan fonksiyonu yazınız ve (22,63) parametreleri için çalıştırınız.

> **Çözüm:** Kod Bölüm 6'dadır (`ornek1`, `RETURNS numeric`, `toplam := num1 + num2; RETURN toplam;`). `SELECT ornek1(22, 63);` sonucu $22 + 63 = 85$'tir.

**Soru 2** (ekrandan, 00:20:00): Adı verilen bir departmandaki çalışanların ortalama maaşını bulan bir fonksiyon yazınız.

> **Çözüm:** Kod Bölüm 8'dedir (`ornek2(depname department.dname%type) RETURNS real`, `SELECT AVG(salary) INTO maas FROM employee e, department d WHERE e.dno = d.dnumber AND d.dname = depname; RETURN maas;`). Çağrı: `SELECT ornek2('Research');`.

**Soru 3** (derste sözlü, 00:23:56): Departman tablosundaki minimum ve maksimum departman numarasını bulup iki değişkene atayan fonksiyonu yazınız.

> **Çözüm (slayt kodu karede görülmedi; değişken adları seçildi):**
>
> ```sql
> CREATE OR REPLACE FUNCTION ornek3(OUT min_no INTEGER, OUT max_no INTEGER)
> AS $$
> BEGIN
>     SELECT min(dnumber), max(dnumber) INTO min_no, max_no FROM department;
> END;
> $$ LANGUAGE plpgsql;
> ```
>
> Çağrı `SELECT * FROM ornek3();` iki sütunlu tek satır döndürür.

**Soru 4** (ekrandan, 00:25:00): 6 no'lu departmanda çalışanların sayısını bulunuz.

> **Çözüm:** Kod Bölüm 9.2'dedir (`OUT calisan_sayisi NUMERIC`, `SELECT count(*) into calisan_sayisi FROM employee WHERE dno=6;`).

**Soru 5** (derste sözlü, 00:25:26): 6 numaralı departmanda çalışanların sayısı 10'dan azsa, departmandaki çalışanların maaşına %5 zam yapan fonksiyonu yazınız.

> **Çözüm:** Yapı Bölüm 10'dadır: `RETURNS void`, çalışan sayısı `count(*) INTO` ile bulunur, `IF sayi < 10 THEN UPDATE employee SET salary = salary * 1.05 WHERE dno = 6; END IF;`. Slayt kodu karede görülmedi.

**Soru 6** (ekrandan, 00:30:00): Aşağıdaki üç döngü mesajlar bölümüne hangi değerleri yazar? `FOR x IN 1 .. 5`, `FOR x IN REVERSE 5 .. 1`, `for x IN REVERSE 5 .. 1 BY 2` (gövde: `RAISE NOTICE 'Sayı: %', x;`).

> **Çözüm:** Birincisi 1, 2, 3, 4, 5; ikincisi 5, 4, 3, 2, 1; üçüncüsü 5, 3, 1.

**Soru 7** (derste sözlü, 00:30:51): İsmi verilen bir departmanda çalışanların ortalama maaşı verilen bir değerden küçükse ve o departmandaki kadın çalışanların maaşlarının toplamı verilen bir limitin üstündeyse, o departmanda birden fazla projede çalışanların maaşlarına verilen oranda zam yapan fonksiyonu yazınız.

> **Çözüm (slayt kodu karede görülmedi; adımlar derste anlatıldı, yazılış ajan tarafından kuruldu ve PostgreSQL'de çalıştırılmadı):**
>
> ```sql
> CREATE OR REPLACE FUNCTION zam_yap(dep_adi department.dname%type,
>                                    ort_sinir real,
>                                    top_limit employee.salary%type,
>                                    oran numeric)
> RETURNS void AS $$
> DECLARE
>     ort_maas    real;
>     kadin_top   employee.salary%type;
>     bolum_no    department.dnumber%type;
> BEGIN
>     SELECT dnumber INTO bolum_no FROM department WHERE dname = dep_adi;
>     SELECT avg(salary) INTO ort_maas FROM employee WHERE dno = bolum_no;
>     SELECT sum(salary) INTO kadin_top FROM employee
>     WHERE dno = bolum_no AND sex = 'F';
>     IF ort_maas < ort_sinir AND kadin_top > top_limit THEN
>         UPDATE employee SET salary = salary * (1 + oran)
>         WHERE dno = bolum_no
>           AND ssn IN (SELECT essn FROM works_on
>                       GROUP BY essn HAVING count(*) > 1);
>     END IF;
> END;
> $$ LANGUAGE plpgsql;
> ```
>
> Fonksiyondaki düz SQL parçaları (addan numara, ortalama, toplam, `IN` alt sorgusu ve `UPDATE`) küçük bir deneme tablosunda sqlite ile kontrol edildi; PL/pgSQL kısmı denenmedi. Oranın `0.05` gibi kesir olarak verildiği varsayılmıştır.

## Dersin Toparlaması

Bu laboratuvarda PL/pgSQL fonksiyonlarının yapısı görüldü: `CREATE [OR REPLACE] FUNCTION` ile imza (parametreler önce ad sonra tip, isteğe bağlı `OUT` parametreleri, `RETURNS` ile dönüş tipi), `$$` ya da tek tırnakla sınırlanan gövde, `DECLARE` altında değişken tanımları (`%TYPE` ile sütun tipine bağlama), `BEGIN ... END` arasında mantık ve `LANGUAGE plpgsql`. Fonksiyonlar `SELECT` ile çağrılır, aşırı yükleme nedeniyle parametre tipleriyle birlikte `DROP FUNCTION` ile silinir. `SELECT ... INTO` fonksiyon içinde değişkene atama yapar, düz SQL'de ise yeni tablo oluşturur. `IF/ELSIF/ELSE`, `CASE`, `WHILE` ve `FOR` (REVERSE, BY) ile düz SQL'de yapılamayan koşullu ve döngülü işlemler kurulur; `RAISE NOTICE` ile ara değerler yazdırılır.

Örnekler basitten karmaşığa ilerledi: iki sayının toplamından, departman ortalamasına, parametresiz `OUT`'lu fonksiyonlara, `IF` ile koşullu zama ve sonunda çok adımlı koşullu zam fonksiyonuna. Aynı dille yazılan tetikleyiciler (trigger) bir sonraki laboratuvarın konusudur.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
