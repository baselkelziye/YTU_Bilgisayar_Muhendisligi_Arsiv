# Ders 11 Genişletilmiş Notu: PL/pgSQL Fonksiyonları (Bileşik Tip, Cursor, OUT, Dizi) ve Tetikleyiciler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Çerçevesi
- 2. Fonksiyonların Tekrarı
- 3. RAISE ile Mesaj Verme
- 4. Bileşik Veri Tipleri
- 5. Cursor ile Sorgu Sonucunu Satır Satır Gezme
- 6. OUT Parametresi
- 7. Dizi Döndüren Fonksiyon
- 8. Tetikleyiciler: Kavram ve Söz Dizimi
- 9. Tetikleyici Örnekleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Çerçevesi

Bu kayıt dersin laboratuvar oturumudur. Anlatım, PostgreSQL'in yordamsal dili PL/pgSQL'i konu alan 29 sayfalık bir laboratuvar sunusunun slaytları üzerinden yürüdü (ekrandan, 00:10:00). Örneklerde önceki haftalardan bilinen şirket veritabanı kullanılır: `employee` (çalışanlar; `ssn`, `fname`, `lname`, `salary`, `dno`), `department` (departmanlar; `dnumber`, `dname`), `project` (`pnumber`) ve `works_on` (`essn`, `pno`).

Oturumun ilk yarısı önceki haftanın fonksiyon konusunu tekrar edip genişletir (bileşik tip, cursor, `OUT` parametresi, dizi). İkinci yarısı yeni konu olan tetikleyicilere (trigger) ayrılmıştır.

## 2. Fonksiyonların Tekrarı

Önceki hafta PL/pgSQL'de fonksiyon tanımlamayı görmüştük. Fonksiyon `CREATE FUNCTION` ile tanımlanır. Ancak aynı betik birkaç kez çalıştırılırsa veritabanı "böyle bir fonksiyon zaten var" diyerek izin vermez. Bu yüzden genellikle `CREATE OR REPLACE FUNCTION` yazılır: Fonksiyon varsa üzerine yazılır, yoksa yeni oluşturulur.

Fonksiyon adından sonra parametreler ve tipleri gelir. Alışık olduğumuz programlama dillerinde önce tip sonra değişken adı yazılırken burada önce değişken adı, sonra tipi yazılır (`num1 NUMERIC`). Ardından dönüş tipi `RETURNS` ile belirtilir. Ardından `AS` ile fonksiyon gövdesi başlar. Gövde çift dolar (`$$`), tek tırnak ya da çift tırnak ile sınırlanabilir; hepsi aynı anlama gelir. Ancak gövdenin içinde tek tırnak kullanılıyorsa (örneğin `RAISE NOTICE` metninde) gövdeyi tek tırnakla sınırlamak karışıklığa yol açar: Gövdenin nerede başlayıp nerede bittiği anlaşılmaz ve iç tırnakları kaçış karakterleriyle kurtarmak gerekir. Bu yüzden böyle durumlarda `$$` kullanılır.

Fonksiyon içinde kullanılacak değişkenler `DECLARE` bölümünde ad ve tipleriyle tanımlanır, mantık `BEGIN ... END;` arasında yazılır. Atama işlemi düz `=` ile değil `:=` ile yapılır.

Ekrandaki ilk örnek iki sayıyı toplayan fonksiyondur (ekrandan, 00:10:00):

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

Slayttaki kutuda şu uyarı yer alır: Tek tırnak işareti (`'`) burada (gövdeyi sınırlamak için) kullanılırsa hata verir, çünkü fonksiyon gövdesinde `'` kullanılmıştır.

Dönüş biçimleri konusunda önceki haftadan şu hatırlatıldı: Tek bir değer döndüren fonksiyonda `RETURNS tip` yazılıp gövdede `RETURN deger;` denir; birden çok değerin döndüğü durumlar da vardır (bunlar bu derste `OUT` parametresi ve bileşik tiplerle yeniden ele alınır).

## 3. RAISE ile Mesaj Verme

`RAISE` programlama dillerindeki yazdırma (print) komutuna benzer: Fonksiyon çağrıldığında mesaj ekranına bir yazı çıkarmak için kullanılır. Söz dizimi `RAISE düzey 'mesaj', değişkenler;` biçimindedir. Mesajın içinde değişken değerleri gösterilecekse o yerlere `%` konur ve değişkenler virgülden sonra sırayla yazılır. Yukarıdaki örnekte `RAISE NOTICE 'sayi1:% , sayi2:%', num1, num2;` ifadesinde birinci `%` yerine `num1`, ikinci `%` yerine `num2` yazılır.

`RAISE`'in düzeyleri vardır. `DEBUG`, `LOG`, `INFO`, `NOTICE` bilgilendirme amaçlıdır; aralarındaki fark görünüşle ilgili küçük farklardır, hepsi sorgu çalıştıktan sonra mesaj ekranına bir yazı verir. `RAISE EXCEPTION` ise hata mesajı üretir; tetikleyici örneklerinde bu kullanılacaktır.

> **Ek bilgi (derste anlatılmadı):** `RAISE EXCEPTION` yalnız mesaj yazmakla kalmaz, o anki komutu (ve içinde bulunduğu işlemi) iptal eder; yani fonksiyonun geri kalanı çalışmaz. `NOTICE` ve altındaki düzeyler ise akışı durdurmaz. `INFO` ve `NOTICE` istemciye varsayılan olarak gönderilirken `DEBUG` ve `LOG` mesajlarının görünmesi sunucu ayarlarına bağlıdır.

## 4. Bileşik Veri Tipleri

### 4.1 Kavram

Şimdiye kadar `integer`, `varchar`, `numeric` gibi ilkel tipler kullandık. Nesne yönelimli programlamadaki sınıfları ya da C'deki yapıları (struct) hatırlarsak, birden çok değişkeni bir arada tutan yeni bir tip tanımlamak mümkündü. PL/pgSQL'de de birden çok alandan oluşan yeni bir tip tanımlanabilir; bunlara bileşik (composite) veri tipleri denir. Söz dizimi `CREATE TYPE tip_adi AS (alan1 tip1, alan2 tip2, ...);` şeklindedir. Örneğin iki integer'dan oluşan bir "ürün" tipi tanımlanabilir. Tek bir örnekte anlamsız gelebilir, ama bu yapı bir soyutlama sağlar ve kodu anlamayı kolaylaştırır.

`CREATE TYPE` fonksiyonun içinde yazılmaz; kendi başına ayrı bir komuttur. Önce çalıştırılıp veritabanına kaydedilir, ardından fonksiyonların dönüş tipi ya da değişken tipi olarak kullanılabilir.

### 4.2 Örnek 2: Çalışan bilgisini bileşik tiple döndürme

Soru (ekrandan, 00:15:00): SSN'i parametre olarak verilen çalışanın ismini, çalıştığı departmanın ismini ve maaşını ekrana yazdıran PL/pgSQL bloğunu yazın. Bir ssn vererek fonksiyonu çağırınız.

Önce bu bilgiyi bulan sorguyu düşünelim. İstenenler çalışanın adı, departman adı ve maaşıdır; bunlar `employee` ve `department` tablolarındadır. İki tablo departman numarası üzerinden birleştirilir (`e.dno = d.dnumber`), ardından verilen SSN ile filtrelenir. Bu artık bilinen bir sorgudur; yeni olan, sonucun bileşik bir tipte tutulmasıdır.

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

Kodun parçaları şöyle okunur:

- `eno employee.ssn%type`: Parametrenin tipi doğrudan `employee` tablosunun `ssn` sütununun tipinden alınır. SSN'in tipi açıkça yazılabilirdi, ama bu şekilde yazmak daha doğrudur: Sütunun tipi değişirse ya da tipi bilmiyorsak fonksiyon yine doğru çalışır.
- `RETURNS yeni_tur`: Fonksiyon yeni oluşturduğumuz tipi döndürür.
- `bilgi yeni_tur;`: Gövdede bu tipte bir değişken tanımlanır.
- `SELECT fname, dname, salary INTO bilgi`: `INTO` bir atama işlemidir; seçilen üç değer, tipte tanımlanan sırayla (`isim`, `dep_isim`, `maas`) değişkenin alanlarına yerleştirilir.
- Bileşik değişkenin bir alanına C'deki yapılarda olduğu gibi nokta ile erişilir: `bilgi.isim`, `bilgi.dep_isim`, `bilgi.maas`.
- `RAISE NOTICE` satırında üç `%` yer tutucusu vardır ve sırasıyla bu üç alanla doldurulur.
- Fonksiyon `yeni_tur` döndüreceğini söylediği için sonda aynı tipteki `bilgi` döndürülür.

### 4.3 Çağırma ve silme

Fonksiyon `SELECT ornek2(...)` ile, parametresi verilerek çağrılır. Silmek için `DROP FUNCTION` yazılır, ancak yalnız ad yetmez, parametre tipleri de verilmelidir; çünkü aynı adla farklı parametre tipleri alan birden fazla fonksiyon tanımlanabilir.

## 5. Cursor ile Sorgu Sonucunu Satır Satır Gezme

### 5.1 Kavram

Programlama dilinden veritabanına bağlandığımızda bir SQL sorgusunun sonucu genellikle bir `for` döngüsüyle satır satır gezilir ve her satırda aynı işlem yapılır. Cursor aynı işi SQL tarafında, fonksiyonun içinde yapmayı sağlar: Bir sorgunun sonuç tablosu bir değişkene bağlanır ve bu tablo satır satır dolaşılır.

Tanım `DECLARE` bölümünde yapılır. Örneğin `SELECT * FROM employee` sorgusunun başına `cursor_adi CURSOR FOR` eklenir. Gezme işlemi ise döngüyle yapılır:

```sql
FOR satir IN cursor_adi LOOP
  -- her satır için yapılacaklar
END LOOP;
```

Sorgu kaç satır döndürüyorsa döngü o kadar kez döner. `satir` her adımda o anki satırı temsil eder ve sütunlara `satir.fname` gibi erişilir.

### 5.2 Örnek 3: Departmandaki çalışanların isimleri

Soru (derste sözlü, 00:17:41): Numarası verilen departmandaki çalışanların isimlerini bulan fonksiyonu yazın; departman numarası vererek fonksiyonu çağırın. Departman numarası parametre olarak alınır. Fonksiyon isimleri yalnız ekrana yazdırdığı için bir şey döndürmez; dönüş tipi `void`'dir. Cursor `DECLARE` içinde ilgili departmanın çalışanlarını seçen sorguyla tanımlanır, `BEGIN` içinde `FOR ... IN ... LOOP` ile gezilir ve her satır için `RAISE INFO` ile "Employee'ın ismi şudur" biçiminde bir mesaj yazdırılır. <!-- BELİRSİZ: Örnek 3'ün slaydı karede yok; kod altyazıdaki anlatımdan özetlendi -->

### 5.3 Örnek 4: SUM kullanmadan toplam maaş

Soru (ekrandan, 00:20:00): Departman numarası verilen bir departmandaki çalışanların toplam maaşını `SUM()` fonksiyonundan yararlanmadan bulan bir fonksiyon yazınız.

`SUM` bu işi zaten yapıyordu; amaç aynı sonuca fonksiyon içinde döngüyle ulaşmaktır. Fikir basittir: Bir toplam değişkenine önce 0 atanır, sonra döngüyle her çalışanın maaşı bu değişkene eklenir; döngü bittiğinde toplam bulunmuş olur.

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

Çağırma ve silme (ekrandan, 00:20:00):

```sql
SELECT ornek4(6);
DROP FUNCTION ornek4(numeric);
```

Adım adım: `toplam_maas` fonksiyon içinde kullanılacağı için `DECLARE`'da `NUMERIC` olarak tanımlanır. Maaşlar `employee` tablosunda olduğu için cursor bu tablodan, verilen departman numarasına eşit `dno` değerli satırları seçer; yalnız maaş gerektiği için yalnız `salary` sütunu alınır. Gövdede başlangıç değeri 0 verilir, döngüde her gelen maaş toplama eklenir (atama yine `:=`), döngü bitince toplam döndürülür. `RETURNS NUMERIC` ile `RETURN toplam_maas` uyumlu olmalıdır: Sayısal bir değer döndüreceğimizi söyledik, sayısal bir değer döndürüyoruz.

**Soru:** Döngüdeki `toplam_maas + satir.salary` ifadesinde geçen `satir` kelimesini kendimiz mi yazıyoruz, yoksa bir yerde tanımlanmış mı? **Cevap:** `FOR satir IN curs LOOP` satırında tanımlanıyor. Cursor'ın her satırına hangi adla erişeceğimizi orada biz seçiyoruz; `satir` yerine başka bir ad da yazılabilir.

## 6. OUT Parametresi

Aynı toplam maaş fonksiyonu `OUT` parametresiyle de yazılabilir. Şimdiye kadar dönüş değerini `RETURNS numeric` ile belirtiyorduk; değer döndürmeyen fonksiyonda `RETURNS void` yazılabiliyordu. `OUT` kullanıldığında ise çıkış değişkeni parametre listesinde baştan belirtilir: "Fonksiyon bittiğinde bu değişkenin içinde ne varsa o döndürülecek" denmiş olur. Bu durumda `RETURNS` ile ayrıca dönüş tipi yazmaya ve gövdede bir değer döndürmeye gerek kalmaz; gövdedeki `RETURN` (değersiz) yalnız fonksiyonu bitirir. Cursor ve döngü önceki örnekle birebir aynıdır, toplama işlemi `OUT` değişkeni üzerinde yapılır. <!-- BELİRSİZ: OUT parametreli sürümün slaydı karede yok; parametre ve değişken adları doğrulanamadı -->

> **Ek bilgi (derste anlatılmadı):** PostgreSQL'de `OUT` parametreli bir fonksiyonu çağırırken `OUT` parametreleri argüman olarak verilmez; örneğin `CREATE FUNCTION f(dnum NUMERIC, OUT toplam NUMERIC)` biçimindeki fonksiyon `SELECT f(6);` ile çağrılır. Birden fazla `OUT` parametresi olursa fonksiyon bunları tek bir kayıt (satır) olarak döndürür.

## 7. Dizi Döndüren Fonksiyon

### 7.1 Örnek 5

Soru (ekrandan, 00:25:00): Numarası verilen bir projede çalışanların maaşları verilen bir değere tam bölünebiliyorsa, o kişilerin ad, soyad ve maaş bilgilerini `HAVING` fonksiyonu kullanmadan listeleyen ve geri döndüren fonksiyonu yazınız.

Bu örnek biraz daha karmaşıktır. Fonksiyona girmeden önce bir çalışan tipi oluşturulur. Bu tip üç değer tutar: isim, soyisim ve maaş; yani bir çalışanın bilgisi bu tipe soyutlanmıştır. Fonksiyon bu tipte tek bir değer değil, bu tipin dizisini döndürür. Bir değişkeni `abc numeric` diye tanımlarken dizi yapmak için tipin arkasına `[]` eklenir; burada da `calisan[]` "çalışan dizisi" anlamına gelir. Dizi kullanımı ilk kez ve kendi tanımladığımız bir tiple birlikte görüldüğü için bu ayrıca vurgulandı.

Slayttaki kod (ekrandan, 00:25:00):

```sql
CREATE TYPE calisan AS (isim varchar(15), soyisim varchar(15), maas integer);
CREATE OR REPLACE FUNCTION calisan_listele(pnum project.pnumber%TYPE, bolen integer)
RETURNS calisan[] AS '
DECLARE
    emp_cursor CURSOR FOR SELECT fname, lname, salary FROM employee, works_on WHERE ssn = essn AND pno = pnum;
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
```

Çağırma ve silme (ekrandan, 00:25:00):

```sql
SELECT calisan_listele('61',16);
DROP FUNCTION calisan_listele(project.pnumber%TYPE, integer);
```

Bu örnekte gövde tek tırnakla sınırlanmıştır; gövdede tek tırnak bulunmadığı için sorun çıkmaz.

### 7.2 Kodun işleyişi

- Değişkenler: Cursor `emp_cursor`, verilen projede çalışanların ad, soyad ve maaşını `employee` ile `works_on` tablolarını `ssn = essn` üzerinden birleştirip `pno = pnum` ile filtreleyerek seçer. Maaş, bölünebilirliği kontrol etmek için; ad ve soyad da sonuçta döndürmek için gereklidir. `cal` çalışan dizisidir (tipi `calisan[]`, değişkenin adı `cal`); `cal[1]`, `cal[2]`, ... diye elemanlarına erişilir. `i` dizi indisidir.
- Döngü: Her satırda maaşın `bolen`'e tam bölünüp bölünmediğine bakılır. `%` mod (kalan) işlecidir. Kalan 0 ise o anki satır (`emp_record`, yani o anki çalışan) dizinin `i`'nci elemanına atanır ve `i` bir artırılır; böylece bir sonraki uygun çalışan bir sonraki elemana yazılır.
- Döngü bitince maaşı bölene tam bölünen bütün çalışanlar dizidedir ve dizi döndürülür.

> **Ders sonrası not:** Anlatımda "sonucu sıfırsa demek ki bölünmüyor" denildi; doğrusu tersidir: `salary % bolen = 0` ise maaş bölene **tam bölünüyor** demektir ve tam da istenen çalışanlar diziye eklenir (python ile kontrol edildi: 100, 250, 300 ve 75'in 25'e bölümünden kalan 0'dır).

### 7.3 Dizilerin 1'den başlaması

Slayttaki not: "an array of n elements starts with array[1] and ends with array[n]" (ekrandan, 00:25:00). C gibi yaygın dillerde diziler 0'dan başlarken PL/pgSQL'de 1'den başlar ve n elemanlı dizi `n`'inci indiste biter; bu yüzden `i := 1` ile başlanmıştır. Ayrıca dizi için önceden yer ayırmaya (boyut belirtmeye) gerek yoktur; elemanlar 1, 2, 3, ... diye atandıkça dizi büyür.

## 8. Tetikleyiciler: Kavram ve Söz Dizimi

### 8.1 Neden tetikleyici?

Bir tabloda çalışanların toplam maaşını da tuttuğumuzu düşünelim. Yeni bir çalışan eklendiğinde, birine zam yapıldığında ya da biri işten çıktığında bu toplam değişmelidir. Bunu her seferinde elle güncellemek (yeni kişinin maaşını bulup toplama eklemek gibi) hem zahmetli hem gereksizdir. Vergi dilimleri gibi kurallarda da benzer durum vardır: Maaş bir dilimi geçtiğinde hesap değişir. Bu tür işler otomatik yapılabiliyorsa otomatik yapılmalıdır. Tetikleyiciler (trigger) bunu sağlar: Bir SQL işleminden önce ya da sonra otomatik olarak çalışacak bir işlem tanımlanır. Tetikleyici bir kez tanımlanır; sonra her çalışan eklendiğinde, silindiğinde ya da maaşı güncellendiğinde toplam kendiliğinden güncellenir.

Slayttaki özellikler (ekrandan, 00:30:00):

1. Fonksiyonlar gibi veritabanına kaydedilirler.
2. VTYS tarafından tetikleyicinin şartları oluştuğunda otomatik olarak çağrılırlar.
3. Tablolar üzerinde değişiklik yapılmak istendiğinde çalışırlar: `INSERT`, `UPDATE`, `DELETE`.

Bir kez çalıştırılıp biten sıradan bir sorgunun aksine tetikleyiciler fonksiyonlar gibi kalıcıdır; tanımlandıktan sonra veritabanında durur ve tekrar tekrar kullanılır.

### 8.2 İki parça: tetikleyici ve fonksiyonu

Bir tetikleyici oluşturmak için iki şey yazılır: tetikleyicinin kendisi ve tetiklendiğinde çalışacak fonksiyon. Tetikleyicinin söz dizimi (ekrandan, 00:30:00):

```sql
CREATE TRIGGER trigger_isim
{ BEFORE | AFTER } { events }
ON tablo_adi
FOR EACH ROW EXECUTE PROCEDURE trigger_fonk_adi();
```

- `trigger_isim`: tetikleyicinin adı.
- `BEFORE | AFTER`: Tetikleyici, onu tetikleyen sorgudan önce mi sonra mı çalışacak? Yeni çalışan eklenince toplam maaşı güncelleme örneğinde `AFTER` gerekir: Önce çalışan ve maaşı eklenmeli, sonra o maaşla başka bir işlem yapılmalıdır. Buna karşılık "maaşlara %100 zam yapılamaz" gibi bir kısıt koyuyorsak `BEFORE` gerekir: Değişiklik gerçekleşmeden araya girip belirli şartlarda yaptırmamalıyız; yoksa değiştiren zaten değiştirmiş olur.
- `events`: Tetikleyen olay: `INSERT`, `UPDATE` ya da `DELETE`. Birden fazlası `OR` ile birlikte yazılabilir.
- `ON tablo_adi`: Tetikleyicinin bağlı olduğu tablo (örneğin `department`, `employee`).
- `FOR EACH ROW`: Zorunlu değildir ama genelde ezber gibi yazılır; "etkilenen her bir satır için fonksiyonu ayrı ayrı çalıştır" anlamına gelir.

> **Ek bilgi (derste anlatılmadı):** `FOR EACH ROW` yazılmazsa varsayılan `FOR EACH STATEMENT`'tır: Fonksiyon, komut kaç satırı etkilerse etkilesin bir kez çalışır ve bu durumda `NEW`/`OLD` satır değişkenleri kullanılamaz. PostgreSQL 11'den itibaren `EXECUTE PROCEDURE` yerine `EXECUTE FUNCTION` yazımı da kabul edilir; eski yazım geriye dönük uyumluluk için hâlâ çalışır.

### 8.3 Tetikleyici fonksiyonu

Tetikleyici fonksiyonu sıradan fonksiyonlar gibi `CREATE [OR REPLACE] FUNCTION` ile tanımlanır, ama iki önemli farkı vardır:

- Parametre almaz.
- Dönüş tipi her zaman `TRIGGER`'dır (`RETURNS TRIGGER`).

Gövdede `BEGIN ... END` arasında şartlar ve yapılacak işlemler yazılır. Sonda `NULL`, `OLD` ya da `NEW` döndürülür:

- `OLD`: Değişikliği kabul etmeyip eski hali korumak istiyorsak. Örneğin belirli bir orandan büyük zam yasaksa ve biri böyle bir zam yapmaya çalışırsa `OLD` döndürülür; satır eski haline döner.
- `NEW`: Değişikliği kabul ediyorsak, örneğin maaş güncellendi ve toplam maaş da güncellendiyse; çünkü yeni değerler gereklidir.
- `NULL`: Hiçbir değişiklik yapılmayacaksa (satır hiç işlenmeyecekse).

### 8.4 NEW ve OLD

`NEW`, tetikleyen SQL komutunun oluşturduğu yeni satırı; `OLD` ise satırın değişiklikten önceki halini gösterir. Hangisinin anlamlı olduğu olaya göre değişir:

| Olay | Kullanılan | Neden |
|---|---|---|
| `INSERT` | `NEW` | Elimizde yalnız eklenen yeni değer vardır. |
| `UPDATE` | `OLD` ve `NEW` | Hem eski hem yeni değer gerekir; örneğin "yeni eksi eski" farkı. |
| `DELETE` | `OLD` | Satır silindiği için yeni hali yoktur; silinen satırın değeriyle işlem yapılacaksa eski haline `OLD` ile erişilir. |

## 9. Tetikleyici Örnekleri

### 9.1 Örnek 6: Mesai dışında eklemeyi engelleme

Soru (derste sözlü, 00:32:40): Sadece tatil günleri dışında ve mesai saatleri içinde `employee` tablosuna ekleme (insert) yapılmasına izin veren tetikleyiciyi yazınız.

Yani cumartesi ya da pazar günü ekleme yapılamayacak, mesai saatleri dışında da yapılamayacak. Bazı durumlarda izin verip bazılarında vermeyeceğimiz, yani ekleme gerçekleşmeden araya gireceğimiz için tetikleyici `BEFORE` olmalıdır. Olay `INSERT`, tablo `employee`'dir ve fonksiyon her satır için çalışır. Tetikleyicinin adı `t_ornek6` benzeri bir addır. <!-- BELİRSİZ: Tetikleyici tanım slaydı karede yok; ad ve satır düzeni doğrulanamadı -->

Tetikleyici fonksiyonu (ekrandan, 00:35:00):

```sql
CREATE FUNCTION trig_fonk_ornek6()
RETURNS TRIGGER AS $$
BEGIN
    IF ( to_char(now(), 'DY') in ('SAT', 'SUN') OR to_char(now(), 'HH24') not between '08' and '18') THEN
        RAISE EXCEPTION 'Sadece mesai günlerinde ve mesai saatlerinde insert yapabilirsiniz.' ;
        RETURN null;
    ELSE
        RETURN new;
    END IF;

END;
$$ LANGUAGE 'plpgsql';
```

İşleyiş: `now()` o anki tarih ve saati verir. `to_char(now(), 'DY')` bunu günün kısa adına (`MON`, ..., `SAT`, `SUN`) dönüştürür. Gün `SAT` ya da `SUN` ise, ya da `to_char(now(), 'HH24')` ile çıkarılan saat `08` ile `18` arasında değilse, istenmeyen durumdayız: Bir hata mesajı verilir ve `NULL` döndürülür; kullanıcı bir `INSERT` yazmış olsa da hiçbir şey eklenmez. Bu şartlar oluşmuyorsa eklenen satır (`NEW`) döndürülür ve tablo güncellenir. Örneğin tanım yapıldıktan sonra `employee` tablosuna bir `INSERT` çalıştırıldığında, hafta sonuysa ya da saat aralık dışındaysa bu mesaj yazılır ve tablo değişmez.

> **Ders sonrası not:** Anlatımda tablonun `NULL` döndürüldüğü için değişmediği söylendi. PostgreSQL'de `RAISE EXCEPTION` komutu o anda iptal ettiği için alttaki `RETURN null;` satırına hiç ulaşılmaz; eklemeyi engelleyen asıl şey hatadır. Hata vermeden, sessizce satırı atlamak isteseydik yalnız `RETURN null;` yazmak yeterdi (`BEFORE` satır tetikleyicisinde `NULL` döndürmek o satırın işlenmesini atlar).

> **Ek bilgi (derste anlatılmadı):** `to_char(..., 'HH24')` metin döndürdüğü için `between '08' and '18'` karşılaştırması metin karşılaştırmasıdır; iki haneli saatlerde sayısal sırayla aynı sonucu verir. Saat 18:59'da `HH24` değeri `'18'` olduğundan bu koşul 18:00-18:59 arasını da mesai içinde sayar.

Tetikleyiciyi silmek için oluştururken yazılan iki şey ayrı ayrı silinir: Önce `DROP TRIGGER tetikleyici_adi ON tablo_adi;` ile tetikleyici (hangi tablodaki tetikleyici olduğu belirtilerek), sonra fonksiyon silme komutuyla fonksiyonu. Tetikleyici fonksiyonu parametre almadığı için silerken tip listesi boş kalır.

### 9.2 Örnek 7: Departman numarasını bağlı tablolarda güncelleme

`department` tablosunda departmanların numaraları ve adları vardır (Research, Software, Hardware gibi). `dnumber` bu tabloda birincil anahtardır; `employee` gibi diğer tablolarda ise yabancı anahtar olarak `dno` sütununda yer alır. Bir çalışanın yanında 6 yazıyorsa onun hangi departmanda olduğunu bu bağlantı sayesinde bulabiliyorduk.

Önceki derslerde bir departmanın numarasını (örneğin Software'in 6'sını 9 yapmayı) denediğimizde veritabanı buna izin vermiyordu, çünkü diğer tablolardaki 6 değerleri artık var olmayan bir departmanı gösterecek ve veri tutarsızlığı oluşacaktı. Bu örnekte departman numarası değiştirildiğinde ona bağlı satırların da tetikleyiciyle otomatik değiştirilmesi sağlanır.

Önce tabloların tanım kodlarındaki birincil ve yabancı anahtardan gelen kısıtlar kaldırılır (örneğin `project` tablosundaki departman numarasına ait yabancı anahtar kısıtı); bunlar varsayılan adlarıyla silinir. Kısıtlar kaldırıldıktan sonra departman numarası hata vermeden değiştirilebilir; tutarsızlık oluşur, ama tetikleyici bunu giderecektir. <!-- BELİRSİZ: Kısıt kaldırma komutlarının slaydı karede yok; kısıt adları doğrulanamadı -->

Tetikleyici `AFTER` olmalıdır, çünkü departman numarası değiştirildikten sonra bağlı satırları güncelleyeceğiz. Tablo `department`, olay `UPDATE`'tir; fonksiyon her satır için çalışır.

Tetikleyici fonksiyonu ve tetikleyen komut (ekrandan, 00:40:00):

```sql
CREATE FUNCTION trig_fonk_ornek7()
RETURNS TRIGGER AS $$
BEGIN

    UPDATE      employee
    SET  dno = new.dnumber
    WHERE       dno = old.dnumber;

    RETURN new;
END;
$$ LANGUAGE 'plpgsql';
```

```sql
-- Tetiklenmesi:
UPDATE  department
SET  dnumber = 2
WHERE  dnumber = 5;
```

Burada `OLD` ve `NEW` birlikte kullanılır. `old.dnumber` departmanın eski numarasıdır (5), `new.dnumber` yeni numarası (2). Fonksiyon `employee` tablosunda `dno` değeri eski numaraya eşit olan bütün satırları bulur ve `dno` değerlerini yeni numara yapar. Böylece `department` tablosunda 5 olan numara 2 yapıldığında, çalışanların yanındaki 5'ler de 2 olur. Fonksiyon sonunda `NEW` döndürür, çünkü yeni değer kabul edilmiştir.

> **Ders sonrası not:** Anlatımda örnek değerler "6'yı 2 yapmak" olarak geçti; slayttaki tetikleyen komut 5 numaralı departmanı 2 yapar. Ayrıca `AFTER` satır tetikleyicilerinde fonksiyonun döndürdüğü değer PostgreSQL tarafından dikkate alınmaz; `RETURN new` burada alışkanlık olarak yazılmıştır.

### 9.3 Örnek 8: %10'dan fazla zammı ve maaş düşürmeyi engelleme

Soru (derste sözlü, 00:41:05): Maaş artışlarında %10'dan fazla maaş artışına izin vermeyen tetikleyiciyi yazınız.

Maaşlar `employee` tablosunda tutulduğu için tetikleyici bu tabloya bağlanır; olay `UPDATE`'tir. Bazı durumlarda değişikliğe izin vermeyeceğimiz için (maaşın düşürülmesi ya da %10'dan fazla artırılması) değişiklik olmadan önce araya girmek gerekir; bu yüzden `BEFORE` seçilir.

Fonksiyonun `IF` koşulunda burada `OLD` değerin anlamı daha iyi görülür: Eski maaş yeni maaştan büyükse (yani maaş düşürülmek isteniyorsa) ya da yeni maaş eski maaşın %10 fazlasından büyükse, istenmeyen bir durum vardır ve `OLD` döndürülür; kullanıcı bir `UPDATE` yazmış olsa da tablo değişmez. Bu şartlar yoksa güncelleme kabul edilir ve `NEW` döndürülür. <!-- BELİRSİZ: Bu örneğin slaydı karede yok; koşulun tam yazımı altyazıdan kuruldu -->

Örneğin `employee` tablosundaki bütün maaşlara %12 zam yapan bir `UPDATE` çalıştırılırsa hiçbir çalışanın maaşı değişmez, çünkü her satırda koşula girilir ve eski hal korunur. %10'un altında bir zamda ise herkesin maaşı artar. <!-- BELİRSİZ: Altyazıda ikinci denemenin katsayısı "0.8" olarak geçiyor; büyük olasılıkla %8 zam (1.08 ile çarpma) kastedildi -->

(Aynı mantık SQLite tetikleyicisiyle denendi: 1.12 ile çarpma hiçbir satırı değiştirmedi, 1.08 ile çarpma bütün maaşları artırdı.)

### 9.4 Örnek 9: Departman toplam maaşını güncel tutma

Soru (derste sözlü, 00:43:12): `department` tablosuna `salary` ile aynı tipte `total_salary` sütununu ekleyin. `employee` tablosunda maaşlarla ilgili bir değişiklik olduğunda `department` tablosundaki `total_salary` sütununda gerekli güncellemeyi yapacak tetikleyiciyi yazınız.

Önce `department` tablosuna yeni bir sütun eklenir; adı `total_salary`'dir ve her departmandaki toplam maaşı tutacaktır. Sütun oluşturulduğunda hepsine 0 verilir. Ardından `department` ve `employee` tabloları departman numarası üzerinden birleştirilip her departmanın maaş toplamı `total_salary`'ye yazılır. <!-- BELİRSİZ: ALTER TABLE ve ilk doldurma komutlarının slaydı karede yok -->

Toplam maaş üç durumda değişir: bir çalışan eklendiğinde, bir maaş güncellendiğinde ve bir çalışan silindiğinde. Bu yüzden bu sefer tetikleyicide birden fazla olay yazılır: `AFTER INSERT OR UPDATE OR DELETE ON employee`. Olaylardan biri, ikisi ya da üçü yazılabilir. Fonksiyon her satır için çalışır.

Birden fazla olay olduğunda hangisinin tetiklediğini öğrenmek için `TG_OP` değişkeni kullanılır; ayrıca tanımlamaya gerek yoktur, doğrudan yazılarak erişilir. Tetikleyici fonksiyonu (ekrandan, 00:45:00):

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

Üç dal şöyle çalışır:

- `DELETE`: Bir çalışan silindiyse, onun departmanının toplamından eski maaşı çıkarınca yeni toplama ulaşılır. Departman, silinen çalışanın `old.dno` değeriyle bulunur.
- `UPDATE`: Maaş güncellendiyse eski maaş çıkarılır, yeni maaş eklenir; toplam buna göre değişir.
- `ELSE` (yani `INSERT`): Yeni bir satır eklendiyse yalnız yeni maaş eklenir.

Her şey bittikten sonra `NEW` döndürülür.

Örneğin `employee` tablosuna yeni bir çalışan ekleyen bir `INSERT` çalıştırıldığında `TG_OP` ne `'DELETE'` ne `'UPDATE'` olduğu için `ELSE` dalına girilir ve yeni çalışanın maaşı departmanının toplamına eklenir. Bir `UPDATE` ile zam yapıldığında her satır için eski maaş çıkarılıp yeni maaş eklenir; silmede de silinenin maaşı düşülür. (Bu mantık SQLite'ta eşdeğer üç tetikleyiciyle denendi; ekleme, %8 zam ve silme sonrasında `total_salary` değerleri departman başına `SUM(salary)` ile aynı çıktı.)

`TG_OP` hiç kullanılmadan da çözüm yazılabilir: Tetikleyici her çağrıldığında herkesin maaşı baştan toplanır. Ancak bu verimli değildir; her değişiklikte bütün maaşları yeniden toplamak gereksizdir.

> **Ders sonrası not:** `UPDATE` dalı yalnız `old.dno` departmanını günceller. Bir çalışanın departmanı değiştirilirse (`dno` güncellenirse) eski departmandan eski maaşın çıkarılıp yeni departmana yeni maaşın eklenmesi gerekir; slayttaki kod bu durumu kapsamaz, büyük olasılıkla örnek yalnız maaş değişikliği düşünülerek yazılmıştır.

## Örnek Sorular

1. (ekrandan, 00:10:00) İki sayıyı alıp toplamını döndüren ve sayıları `RAISE NOTICE` ile yazdıran bir PL/pgSQL fonksiyonu yazınız.

   > **Çözüm:** Bölüm 2'deki `ornek1` fonksiyonu. Gövdede tek tırnak kullanıldığı için gövde `$$` ile sınırlanır.

2. (ekrandan, 00:15:00) SSN'i parametre olarak verilen çalışanın ismini, çalıştığı departmanın ismini ve maaşını ekrana yazdıran PL/pgSQL bloğunu yazın. Bir ssn vererek fonksiyonu çağırınız.

   > **Çözüm:** Bölüm 4.2'deki `yeni_tur` tipi ve `ornek2` fonksiyonu: `employee` ile `department` `e.dno = d.dnumber` üzerinden birleştirilir, sonuç `SELECT ... INTO bilgi` ile bileşik değişkene alınır, alanlar `bilgi.isim` gibi yazdırılır ve `bilgi` döndürülür.

3. (derste sözlü, 00:17:41) Numarası verilen departmandaki çalışanların isimlerini bulan fonksiyonu yazın. Departman numarası vererek fonksiyonu çağırın.

   > **Çözüm:** Departman numarasını parametre alan, `RETURNS void` bir fonksiyon; `DECLARE` içinde bu departmanın çalışanlarını seçen bir cursor tanımlanır, `FOR satir IN cursor LOOP` ile gezilir ve her satır için `RAISE INFO` ile çalışanın ismi yazdırılır. <!-- BELİRSİZ: Slayttaki kodun tam metni karede yok -->

4. (ekrandan, 00:20:00) Departman numarası verilen bir departmandaki çalışanların toplam maaşını `SUM()` fonksiyonundan yararlanmadan bulan bir fonksiyon yazınız.

   > **Çözüm:** Bölüm 5.3'teki `ornek4`: toplam 0'dan başlar, cursor ile `dno = dnum` olan maaşlar gezilip toplama eklenir, toplam döndürülür. `SELECT ornek4(6);` ile çağrılır, `DROP FUNCTION ornek4(numeric);` ile silinir.

5. (ekrandan, 00:25:00) Numarası verilen bir projede çalışanların maaşları verilen bir değere tam bölünebiliyorsa, o kişilerin ad, soyad ve maaş bilgilerini `HAVING` fonksiyonu kullanmadan listeleyen ve geri döndüren fonksiyonu yazınız.

   > **Çözüm:** Bölüm 7.1'deki `calisan` tipi ve `calisan_listele` fonksiyonu: `salary % bolen = 0` olan satırlar `cal[i]`'ye yazılır (`i` 1'den başlar), `calisan[]` dizisi döndürülür.

6. (derste sözlü, 00:32:40) Sadece tatil günleri dışında ve mesai saatleri içinde `employee` tablosuna insert yapılmasına izin veren tetikleyiciyi yazınız.

   > **Çözüm:** `BEFORE INSERT ON employee FOR EACH ROW` tetikleyicisi ve Bölüm 9.1'deki `trig_fonk_ornek6`: gün `SAT`/`SUN` ise ya da saat `08`-`18` arasında değilse `RAISE EXCEPTION`, aksi halde `RETURN new`.

7. (ekrandan, 00:40:00) `department` tablosunda bir departmanın numarası değiştirildiğinde `employee` tablosundaki ilgili `dno` değerlerini de güncelleyen tetikleyiciyi yazınız.

   > **Çözüm:** Yabancı anahtar kısıtları kaldırıldıktan sonra `AFTER UPDATE ON department FOR EACH ROW` tetikleyicisi ve Bölüm 9.2'deki `trig_fonk_ornek7`: `UPDATE employee SET dno = new.dnumber WHERE dno = old.dnumber; RETURN new;`. Tetikleyen komut: `UPDATE department SET dnumber = 2 WHERE dnumber = 5;`

8. (derste sözlü, 00:41:05) Maaş artışlarında %10'dan fazla maaş artışına izin vermeyen tetikleyiciyi yazınız.

   > **Çözüm (slaydı karede yok, anlatımdan kuruldu):** `BEFORE UPDATE ON employee FOR EACH ROW` tetikleyicisinin fonksiyonunda `IF old.salary > new.salary OR new.salary > old.salary * 1.1 THEN RETURN old; ELSE RETURN new; END IF;`

9. (derste sözlü, 00:43:12) `department` tablosuna `salary` ile aynı tipte `total_salary` sütununu ekleyin. `employee` tablosunda maaşlarla ilgili değişiklik olduğunda `total_salary` sütununu güncelleyen tetikleyiciyi yazınız.

   > **Çözüm:** `AFTER INSERT OR UPDATE OR DELETE ON employee FOR EACH ROW` tetikleyicisi ve Bölüm 9.4'teki `trig_fonk_ornek9`: `TG_OP`'a göre eski maaşı çıkarır, eskiyi çıkarıp yeniyi ekler ya da yeniyi ekler.

## Dersin Toparlaması

Bu oturumda PL/pgSQL fonksiyonları birkaç yeni araçla genişletildi. `CREATE TYPE` ile birden çok alanı bir arada tutan bileşik tipler tanımlandı ve bu tipler hem dönüş tipi hem değişken tipi olarak kullanıldı; alanlara nokta ile erişildi. `%type` ile parametre tipi doğrudan bir sütundan alındı. Cursor ile bir sorgunun sonuç tablosu bir değişkene bağlanıp `FOR ... IN ... LOOP` ile satır satır gezildi; bununla `SUM` kullanmadan toplam bulmak ve `HAVING` kullanmadan koşullu listeleme yapmak mümkün oldu. Dönüş değeri `OUT` parametresiyle de belirtilebileceği, kendi tiplerimizin dizilerinin döndürülebileceği ve PL/pgSQL dizilerinin 1'den başladığı görüldü.

İkinci bölümde tetikleyiciler işlendi. Bir tetikleyici iki parçadan oluşur: `CREATE TRIGGER` ile tanımlanan tetikleyicinin kendisi ve parametre almayıp `TRIGGER` döndüren fonksiyonu. Değişikliği kısıtlayan kurallar `BEFORE`, değişiklikten sonra başka tabloları güncelleyen işler `AFTER` ile yazılır. `NEW` ve `OLD` satır değişkenleri olaya göre kullanılır, birden çok olaylı tetikleyicide `TG_OP` ile olay ayırt edilir. Mesai dışı eklemeyi engelleme, departman numarasını bağlı tablolara taşıma, zam oranını sınırlama ve departman toplam maaşını güncel tutma örnekleri bu araçların tipik kullanımlarını gösterdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
