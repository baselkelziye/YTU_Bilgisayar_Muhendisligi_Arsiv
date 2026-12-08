# Ders 9 Lab Çalışma Özeti: PL/pgSQL ile Fonksiyon Tanımlama, Koşullar, Döngüler ve Koşullu Güncelleme

## Genel Konular

- Neden veritabanı fonksiyonları
  - Şimdiye kadar temel sorgular yazıldı: veri kaydetme ve şartı sağlayan verileri çekme. Daha karmaşık işler için veritabanı üzerinde fonksiyon tanımlanır.
  - Programlama dillerindeki fonksiyon mantığının aynısıdır: parametre alır, içinde koşullar (`IF`, `CASE`) ve döngüler (`WHILE`, `FOR`) kullanır, bir değer döndürür ya da döndürmez.
  - Fonksiyon bir kez kaydedilir, sonra tekrar tekrar çağrılır.
  - PostgreSQL'de tanımlı dört temel prosedürel dil vardır; labda PL/pgSQL kullanılır. Bununla fonksiyon ve trigger oluşturma, koşullu işlemler, karmaşık sorgu ve hesaplamalar yapılabilir.
- Prosedürel dilin tanımlanması
  - Standart PostgreSQL'de prosedürel dil kullanılmadan önce `CREATE LANGUAGE plpgsql` ile oluşturulmalıdır (ekrandan, 00:10:00).
  - pgAdmin'de veritabanının Languages menüsünde `plpgsql` hazır geldiği için bu komutu yazmaya gerek yoktur.
- Fonksiyonun genel yapısı
  - `CREATE FUNCTION ad(parametreler)` ile başlar.
  - Parametrede önce ad, sonra tip yazılır (Java/C'deki `int number` sırasının tersi).
  - Dönüş iki yoldan biriyle belirtilir: parantez içinde `OUT ad tip` ya da parantezden sonra `RETURNS tip`. İkisi seçmelidir.
  - `AS` sonrasında gövde tek tırnak (`'`) ya da çift dolar (`$$`) ile açılır ve aynı işaretle kapatılır.
  - `DECLARE` bölümünde değişkenler tanımlanır; asıl işler `BEGIN ... END;` arasındadır; `RETURN` ile değer döndürülür.
  - En sonda dil belirtilir: `LANGUAGE plpgsql`.
  - Dönüş tek bir değer, kayıt ve sütunlardan oluşan tablo verisi ya da işaretçi olabilir; hiçbir şey döndürmeyecekse `RETURNS void` yazılır.
- `DECLARE` ile değişken tanımlama (ekrandan, 00:15:00)
  - Biçim: `isim tür := ilk_değer;`. Atama işareti `:=`'dir; ilk değer yoksa yalnız `isim tür;` yazılır.
  - Slayttaki örnekler: `user_id INTEGER;`, `quantity NUMERIC;`, `url VARCHAR(20);`, `my_var tablo.sutunismi%TYPE;`.
  - `%TYPE` değişkene bir tablonun sütununun tipini verir (ör. `employee.salary%TYPE`). Tip bilinmiyorsa ya da tablo yapısı ileride değişebilecekse kullanılır.
- `CREATE OR REPLACE FUNCTION`
  - Aynı adda fonksiyon varken `CREATE FUNCTION` hata verir; veritabanı içeriğe değil ada bakar.
  - `CREATE OR REPLACE` her çalıştırmada fonksiyonu günceller; geliştirme sırasında bu yazım tercih edilir.
- Çalıştırma ve silme (ekrandan, 00:20:00)
  - Çalıştırma: `SELECT fonksiyon_adı(parametre değerleri);` ör. `SELECT ornek1(22,63);`
  - Silme: `DROP FUNCTION fonksiyon_adı(parametre tipleri);` ör. `DROP FUNCTION ornek1(NUMERIC, NUMERIC);`. Silerken parametre adları değil tipleri yazılır.
- Örnek 1: iki sayının toplamı (ekrandan, 00:40:00)
  - `ornek1(num1 NUMERIC, num2 NUMERIC) RETURNS numeric`; `DECLARE toplam NUMERIC;`; gövdede `toplam := num1+num2; RETURN toplam;`.
  - `OUT` sürümü: parametre listesine `OUT num3 NUMERIC` eklenir; `DECLARE` ve `RETURN` gerekmez, gövdede `num3 := num1+num2;` yeterlidir.
  - `SELECT ornek1(22,63);` çağrısının sonucu 85'tir (python ile doğrulandı).
- Örnek 2: adı verilen departmandaki çalışanların ortalama maaşı
  - Parametre `depname department.dname%TYPE`, dönüş `RETURNS real`, `DECLARE` içinde `maas real;`.
  - Gövde: `employee` ve `department` departman numarası üzerinden birleştirilir, `dname = depname` şartıyla `AVG(salary)` hesaplanıp `INTO maas` ile değişkene atanır, `RETURN maas;`.
  - Çağrı `SELECT ornek2('Hardware')`, silme `DROP FUNCTION ornek2(department.dname%type)` (ekrandan, 00:25:00).
- Örnek 3: parametre almayan, `OUT` ile iki değer veren fonksiyon
  - `department` tablosundaki en küçük ve en büyük departman numarası `MIN`/`MAX` ile bulunup iki `OUT` değişkenine sırasıyla `INTO` ile atanır; tipleri `department.dnumber%TYPE`'tır.
  - Çağrıda parantez boş bırakılır.
- Örnek 4: parametre almayan, `void` dönen fonksiyon (ekrandan, 00:30:00)
  - Soru: 6 no'lu departmanda çalışanların sayısı 10'dan azsa departmandaki tüm çalışanların maaşına %5 zam yapın.
  - `DECLARE num_worker NUMERIC(3) := 0;`; önce `COUNT` ile sayı `num_worker`'a atanır, sonra `IF num_worker < 10 THEN UPDATE employee SET salary = salary*1.05 WHERE dno = 6; END IF;`.
- Koşul yapıları
  - `IF koşul THEN ... ELSIF koşul THEN ... ELSE ... END IF;`. Her `IF` bloğu `END IF` ile kapanır (süslü parantez kapatma gibi).
  - Slayttaki örnek: sayı sıfırsa "zero", pozitifse "positive", negatifse "negative", hiçbiri değilse (sayı NULL'dır) "NULL" yazdırılır.
  - `CASE secici WHEN kosul1 THEN yapilacaklar1; ... [ELSE ...] END CASE;` (ekrandan, 00:35:00). Bir `WHEN` birden fazla değer alabilir (ör. `WHEN 1, 2`).
- Döngüler
  - `WHILE koşul LOOP ... END LOOP;`
  - `FOR x IN 1..5 LOOP ... END LOOP;`: başlangıç ve bitiş iki nokta ile ayrılır, döngü 5 kez döner.
  - `REVERSE` ile tersten sayılır (`FOR x IN REVERSE 5..1`), `BY` ile adım büyüklüğü verilir.
  - `RAISE NOTICE` sonucu Data Output'ta değil Messages sekmesinde bilgi mesajı olarak gösterir; örnekte `NOTICE: Sayı: 1` ... `Sayı: 5` çıktı (ekrandan, 00:40:00).
- Parametreyi doğrudan döndürmek
  - Fonksiyon basitse ayrı değişken tanımlamadan `RETURN t + 1;` gibi doğrudan dönülebilir (verilen sayıyı bir artıran örnek).
- Örnek 6: koşullu zam (ekrandan, 00:45:00 ve 00:50:00)
  - Soru: ismi verilen bir departmanda çalışanların ortalama maaşı verilen bir değerden düşük ve o departmandaki kadın çalışanların maaşlarının toplamı verilen bir limitin üstündeyse, o departmanda 1'den fazla projede çalışanların maaşlarına verilen oranda zam yapan fonksiyonu yazınız.
  - Dört parametre: `bolum_ismi department.dname%TYPE`, `ort_maas real`, `f_top_maas employee.salary%TYPE`, `zam_orani real`; `RETURNS VOID`.
  - Adımlar: departman adından numara (`bolum_no`), o departmanın ortalama maaşı (`ger_ort_maas`), kadınların maaş toplamı (`kadin_maaslari`); iki koşul `AND` ile birleştirilip `UPDATE` yapılır.
  - Birden fazla projede çalışanlar `works_on` ile birleştirip `GROUP BY essn HAVING COUNT(*) > 1` ile bulunur ve `ssn IN (...)` alt sorgusuyla güncellenir.
  - Örnek çağrı: `SELECT kosullu_zam_yap('Research', 50000, 20000, 5);`

## Hocanın Özellikle Vurguladığı Kısımlar

- `CREATE OR REPLACE FUNCTION` yazımının alışkanlık hâline getirilmesi
  - Fonksiyon geliştirilirken içi sık değişir; yalnız `CREATE` her yeniden çalıştırmada "bu adda fonksiyon var" hatası verir.
- Parametrede ad önce, tip sonra yazılır
  - Diğer dillerdeki alışkanlığın tersi olduğu için dikkat edilmesi gereken yerdir.
- `%TYPE` kullanımı
  - Değişken tipini doğrudan yazmak yerine tablodaki sütunun tipine bağlamak, tablo değişikliklerine karşı fonksiyonu korur.
- `OUT` kullanılmıyorsa `RETURNS` zorunludur
  - Bir öğrenci sorusu üzerine: `OUT` yoksa dönüş tipi mutlaka `RETURNS` ile belirtilir; hiçbir şey dönmeyecekse bile `RETURNS void` yazılır.
- Karmaşık sorgu adım adım çözülür
  - Son örnekte önce gerekli değerler tek tek değişkenlere bulunur, sonra koşul kurulur. "Sorgunun karmaşıklığı bizi korkutmasın" vurgusu yapıldı.

## Kısa Tekrar Notları

- İskelet: `CREATE OR REPLACE FUNCTION ad(p tip, ...) RETURNS tip AS ' DECLARE ... BEGIN ... RETURN ...; END; ' LANGUAGE plpgsql;`
- Gövde sınırlayıcı: tek tırnak ya da `$$`; açılan işaretle kapatılır.
- Atama `:=`; sorgu sonucunu değişkene atama `SELECT ... INTO değişken ...`.
- Dönüş: `RETURNS tip` ya da `OUT` parametresi; dönüş yoksa `RETURNS void`.
- Çalıştırma `SELECT ad(değerler);`, silme `DROP FUNCTION ad(tipler);`.
- `IF ... THEN ... ELSIF ... ELSE ... END IF;`
- `CASE x WHEN ... THEN ...; ELSE ...; END CASE;`
- `WHILE koşul LOOP ... END LOOP;`, `FOR x IN [REVERSE] a..b [BY adım] LOOP ... END LOOP;`
- `RAISE NOTICE` çıktısı Messages sekmesinde görünür.
- `%5 zam`: `salary * 1.05` ya da `salary * zam_orani/100 + salary`.
- "Birden fazla projede çalışan": `GROUP BY essn HAVING COUNT(*) > 1`.

## Detaylı Açıklamalar

- **Fonksiyonun bölümleri.** Bir PL/pgSQL fonksiyonu başlık, gövde ve dil bildiriminden oluşur. Başlıkta ad, parametreler ve dönüş bilgisi vardır. Gövde `AS` ile başlar ve tek tırnak ya da `$$` arasına yazılır; içinde `DECLARE` (değişken tanımları) ve `BEGIN ... END;` (komutlar) bulunur. Sonda `LANGUAGE plpgsql` yazılır. Labda gösterilen ilk örnek pgAdmin'de şöyle yazıldı (ekrandan, 00:40:00):

  ```sql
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

  Aynı fonksiyonun `OUT` sürümünde `num3` parametre listesinde `OUT num3 NUMERIC` olarak tanımlanır; böylece `DECLARE` ve `RETURN` satırlarına gerek kalmaz. <!-- BELİRSİZ: OUT sürümünün slaytı karelerde görünmüyor; yapı altyazıdaki anlatımdan kuruldu. -->

- **Departmana göre ortalama maaş.** İkinci örnekte kullanıcıdan departman adı alınır. Elle yazılsaydı sorgu "Sales departmanındakilerin ortalama maaşı" için `employee` ile `department` departman numarası üzerinden birleştirilip `dname = 'Sales'` şartıyla `AVG(salary)` seçilirdi. Fonksiyonda sabit ad yerine parametre (`depname`) konur ve sonuç `INTO maas` ile değişkene atanıp döndürülür. Dönüş tipi olarak `real` kullanıldı. Çağrı `SELECT ornek2('Hardware')`, silme `DROP FUNCTION ornek2 (department.dname%type)` biçimindedir (ekrandan, 00:25:00). <!-- BELİRSİZ: ornek2 gövdesinin tam metni karelerde görünmüyor; altyazıdaki anlatımdan aktarıldı. -->

- **Ders sonrası not (`real` tipi).** Hoca `real` tipinin "virgülden sonra yedi basamak kadar" tuttuğunu söyledi (altyazı bozuk). Doğrusu büyük olasılıkla şudur: PostgreSQL'de `real` 4 baytlık kayan noktalı sayıdır ve yaklaşık 6 anlamlı ondalık basamak hassasiyet verir; ondalık noktadan sonraki basamak sayısı sabit değildir.

- **`INTO` sorusu.** Bir öğrenci `INTO`'nun `AS`'ten farkını ve yalnız `SELECT`'lerde mi kullanıldığını sordu; hoca ikisinin aynı görevi gördüğünü, `SELECT`'lerde kullanılan ifadenin `INTO` olduğunu söyledi. **Ders sonrası not:** Büyük olasılıkla doğrusu şudur: `SELECT ... INTO değişken` sorgu sonucunu PL/pgSQL değişkenine atar; `AS` ise sütuna ya da tabloya takma ad verir ve fonksiyon tanımında gövdeyi başlatır. İkisi aynı işi yapmaz.

- **Örnek 4'ün mantığı.** Fonksiyon dışarıdan bir şey almaz ve bir şey döndürmez; yalnız bir işlem yapar. Bu yüzden `RETURNS void` kullanılır. Gövdenin ilk kısmında 6 numaralı departmandaki çalışan sayısı bulunup `num_worker`'a atanır, ikinci kısmında `IF` ile kontrol edilir ve şart sağlanırsa yalnız `dno = 6` olan kayıtların maaşı 1.05 ile çarpılır. `WHERE` şartı yazılmazsa bütün kayıtlar güncellenirdi. <!-- BELİRSİZ: Örnek 4'ün tam gövdesi karelerde yalnız iskelet olarak görünüyor (ekrandan, 00:30:00); SELECT ve UPDATE satırları altyazıdan kuruldu. -->

- **IF, CASE ve döngüler.** `IF` blokları `END IF` ile kapanır; ara koşullar `ELSIF` ile sıralanır, en sondaki `ELSE` koşul almaz. Hoca slayttaki `IF` örneğinin bir fonksiyonun yalnız bir parçası olduğunu, çalışması için sonucu tutan `result` değişkeninin `text` olarak tanımlanması ve sonda `RETURN result` yazılması gerektiğini belirtti. `CASE` örneğinde `x` integer parametresine göre üç farklı mesajdan biri (`msg` değişkeni, `text`) döndürülür: `x` 1 ya da 2 ise birinci, 3 ya da 4 ise ikinci, başka bir değerse `ELSE` mesajı. <!-- BELİRSİZ: CASE örneğinin mesaj metinleri karelerde görünmüyor. --> `FOR` döngüsündeki sayaç değişkeni yalnız tekrar sayısını belirler; döngü içinde başka bir değişken de artırılıp azaltılabilir. `WHILE` ve `FOR` her zaman `END LOOP` ile biter.

- **Ders sonrası not (`ELSIF`).** Altyazıda ara koşul anahtar sözcüğü "elif" diye geçiyor. PL/pgSQL'de doğru yazım büyük olasılıkla `ELSIF` (ya da eş anlamlı `ELSEIF`) biçimindedir; `ELIF` geçerli değildir.

- **Örnek 6, slayttaki çözüm (ekrandan, 00:50:00).**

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

  Önce departman numarasının bulunması, ortalama ve kadın maaş toplamı için `department` ile tekrar birleştirmeye gerek bırakmaz; `employee` tablosundaki `dno` yeterli olur. Alt sorgu `employee` ile `works_on`'u `ssn = essn` üzerinden birleştirir, yalnız o departmandakileri alır, `essn`'e göre gruplar ve birden fazla satırı (projeyi) olanları seçer. Zam formülü `salary*zam_orani/100 + salary`, `zam_orani = 5` için `salary*1.05` ile aynıdır (python ile doğrulandı). Ekranda `F` değeri iki tek tırnak arasında (`''F''`) görünüyor; bu büyük olasılıkla gövde tek tırnakla açıldığı için içerideki metin sabitinin tırnaklarının iki kez yazılmasındandır (derste açıklanmadı).

- **Ders sonrası not (blok kapanışı).** Hoca son örneği bitirirken "end if, end loop" dedi; slaytta döngü yoktur, gövde `END IF;` ve `END;` ile kapanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
