# Ders 7 Lab Genişletilmiş Notu: SQL'de Aggregate Fonksiyonları, GROUP BY, HAVING, ORDER BY ve LIMIT

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- BELİRSİZ: Bu kaydın eşleşen videosu ve ekran karesi yok. Slaytlardaki sorgu metinleri, COMPANY DB tablolarının içerikleri ve sonuç tabloları görülemedi. Nottaki SQL ifadeleri anlatımdan kurulmuştur; ekrandaki yazımla birebir aynı olmayabilir. Sorgular sözdizimi açısından küçük bir deneme tablosunda denenmiştir. -->

## İçindekiler

- 1. Isınma Sorusu: En Genç Çalışan
- 2. Aggregate Fonksiyonlarını Hatırlama
- 3. Aggregate Fonksiyonlarla Örnekler ve Sütun Adlandırma
- 4. Üç Tabloyu Birleştirerek Sayma ve Ortalama: Middleware Projesi
- 5. İç İçe Sorgu ile En Genç Çalışanın Projeleri
- 6. GROUP BY ile Gruplama
- 7. ORDER BY ile Sıralama
- 8. Gruplama ve Sıralamayı Birlikte Kullanmak
- 9. İki Sütuna Göre Gruplama
- 10. HAVING ile Gruplar Üzerinde Koşul
- 11. Anahtar Kelimelerin Sırası
- 12. LIMIT ve OFFSET
- 13. IS NULL ile Boş Değer Kontrolü
- 14. EXTRACT ile Tarihten Parça Çekmek
- Örnek Sorular
- Dersin Toparlaması

## 1. Isınma Sorusu: En Genç Çalışan

Oturum, katılımcılar toplanırken ekrana konan bir soruyla başladı: COMPANY veritabanında en genç çalışana nasıl ulaşılır? Bir önceki laboratuvarın son slaytında `MAX` ve `MIN` gibi fonksiyonlar görülmüştü. Bu fonksiyonlar bir sütundaki en büyük ve en küçük değeri bulur.

Mantık şöyle kurulur: `EMPLOYEE` tablosunda çalışanların doğum tarihleri (`Bdate`) tutulur. En genç çalışan, doğum tarihi en büyük (en ileri tarihli) olan çalışandır. Dolayısıyla doğum tarihi sütununa `MAX` fonksiyonunu uygulamak gerekir. Ancak bu fonksiyon `WHERE` koşulunda doğrudan kullanılamadığı için çözüm bir iç içe sorguyla yazılır. Sohbetten gelen bir cevap, `SSN` ve `MAX(bdate)` değerlerini seçip iç içe sorgularla eşleyen doğru bir çözümdü. Sorunun tam çözümü dersin ilerleyen kısmında (Bölüm 5) gösterildi.

## 2. Aggregate Fonksiyonlarını Hatırlama

Bu laboratuvarda fonksiyonlarla birlikte kayıtları gruplamak ve istenen biçimde sıralamak işlendi. Önce gruplama fonksiyonları, yani aggregate fonksiyonları hatırlatıldı. En sık kullanılanlar:

- `AVG`: Bir sütundaki değerlerin ortalamasını bulur.
- `COUNT`: Sorgu sonucunda dönen kayıtların (satırların) sayısını bulur. `COUNT(*)` bütün satırları sayar.
- `MIN` / `MAX`: Sütundaki en küçük ve en büyük değeri bulur.
- `SUM`: Parantez içine yazılan sütundaki değerleri toplar. Örneğin `SUM(salary)` bütün maaşları toplar.

Bu fonksiyonlar iki yerde kullanılabilir: `SELECT` ifadesinden sonra (`SELECT AVG(salary)`, `SELECT COUNT(*)` gibi) ve birazdan görülecek `HAVING` ifadesinden sonra. `WHERE` ifadesinden hemen sonra kullanılamazlar. Örneğin ısınma sorusu için `WHERE bdate = MAX(bdate)` biçiminde bir eşitlemeye izin verilmez. Bunun yerine `bdate =` dedikten sonra parantez açıp `SELECT MAX(bdate) ...` yazmak, yani bir iç içe sorgu oluşturmak gerekir.

> **Hocanın vurgusu:** `WHERE` koşulundan sonra aggregate fonksiyon doğrudan yazılamaz; mutlaka bir iç içe sorgu (`SELECT` ile) kurulmalıdır. Yazılırsa sorgu "WHERE ile kullanılamaz" türünden bir hata verir.

> **Ek bilgi (derste anlatılmadı):** PostgreSQL bu durumda büyük olasılıkla "aggregate functions are not allowed in WHERE" hatası verir. Bunun nedeni `WHERE`'in satırlar tek tek süzülürken çalışması, aggregate fonksiyonun ise süzme bittikten sonra bir satır kümesi üzerinden hesaplanmasıdır.

## 3. Aggregate Fonksiyonlarla Örnekler ve Sütun Adlandırma

### 3.1 Sales departmanının maaş istatistikleri

Bir önceki laboratuvarın son slaytındaki soru yeniden ele alındı: Sales departmanında kaç kişi çalıştığı, toplam maaş, en yüksek maaş, en düşük maaş ve ortalama maaş isteniyor. Takip kolaylığı için COMPANY DB tablolarının çıktısının ders sırasında önde tutulması önerildi.

Çözüm iki tabloya dayanır: `DEPARTMENT` ve `EMPLOYEE`. Departman tablosunda Sales'in numarası bulunur (derste 8 olarak okundu), bu numara `EMPLOYEE` tablosundaki `Dno` sütunuyla eşlenir. Yani `Dnumber = Dno` eşlemesiyle tablolar birleştirilir, sonra `Dname = 'Sales'` koşulu verilir ve `SELECT` listesine istenen fonksiyonlar yazılır:

```sql
SELECT COUNT(*), SUM(salary), MAX(salary), MIN(salary), AVG(salary)
FROM employee, department
WHERE dnumber = dno AND dname = 'Sales';
```

<!-- BELİRSİZ: Sales departmanının numarası ve ekrandaki sorgunun tam yazımı görülemedi. -->

### 3.2 Departman numarası verilmişse

İkinci basit örnekte departman adı yerine numarası verilmişti: 8 numaralı departmanda çalışanların ortalama ve toplam maaşı. Bu durumda `DEPARTMENT` tablosuna gitmeye gerek kalmaz; doğrudan `EMPLOYEE` tablosunda `Dno` değeri 8 olanlara bakılır:

```sql
SELECT AVG(salary), SUM(salary)
FROM employee
WHERE dno = 8;
```

Sonuç iki sütunlu bir tablodur: birinde ortalama, diğerinde toplam maaş.

### 3.3 Sonuç sütununa ad vermek (`AS`)

Fonksiyon sonuçlarının sütun adları varsayılan olarak `avg`, `sum` gibi gelir. İstenen adı vermek için fonksiyondan sonra `AS` ve yeni ad yazılır: `AVG(salary) AS ortalama`. `AS` yazmak aslında zorunlu değildir; `AVG(salary) ortalama` da sütunu "ortalama" adıyla döndürür. Bu, tablolara verilen kısa takma adlara benzer: tablo adından sonra tek bir harf yazılıp sorgunun geri kalanında o harfle tabloya başvurulabiliyordu. Fonksiyon olmayan sıradan sütunlar da aynı şekilde adlandırılabilir: `salary AS maas`.

## 4. Üç Tabloyu Birleştirerek Sayma ve Ortalama: Middleware Projesi

Öğrencilerin birkaç dakika uğraşması için bir soru verildi: Middleware projesinde kaç kişi çalışıyor ve bu kişilerin ortalama maaşı nedir? Sorguyu pgAdmin'de tablolar yüklüyse orada, değilse kâğıt üzerinde yazmak önerildi.

Çözümün akışı:

- Proje adı `PROJECT` tablosundadır. `Pname = 'Middleware'` olan projenin numarası buradan alınır.
- Bir projede kimlerin çalıştığı `WORKS_ON` tablosunda tutulur. Bu bir ilişki tablosudur: bir sütunda çalışanın kimlik numarası (`Essn`), diğerinde proje numarası (`Pno`) vardır. Bu tabloya bakarak "şu kimlik numaralı çalışan şu numaralı projede çalışıyor" denebilir.
- Maaş bilgisi `EMPLOYEE` tablosundadır. `WORKS_ON`'daki `Essn`, `EMPLOYEE`'deki `Ssn` ile eşlenir.

Böylece `PROJECT` → `WORKS_ON` (`Pnumber = Pno`) → `EMPLOYEE` (`Essn = Ssn`) zinciri kurulur:

```sql
SELECT COUNT(*) AS calisan_sayisi, AVG(salary)
FROM project, works_on, employee
WHERE pnumber = pno AND essn = ssn AND pname = 'Middleware';
```

`WHERE` kısmı çalıştıktan sonra elimizde Middleware'de çalışan kişilerin bütün bilgileri (adı, soyadı, maaşı vb.) satır satır bulunur; hepsinin ortak noktası proje adının Middleware olmasıdır. Bu satırlar üzerinde `COUNT(*)` denince dönen satır sayısı alınır; derste sonuç 4 çıktı, yani bu projede 4 kişi çalışıyor. Sütunun "çalışan sayısı" gibi bir adla görünmesi için `AS` kullanılmıştı; kullanılmasaydı sütun `count` adıyla gelirdi. Aynı dört satırın `Salary` sütununda sıra sıra maaşlar vardır (biri 30 bin, biri 40 bin gibi); `AVG(salary)` bunların ortalamasını hesaplayıp gösterir.

<!-- BELİRSİZ: Sütun adı ve ortalama maaşın sayısal değeri ekranda görülemedi; altyazıda yalnız satır sayısının 4 olduğu net. -->

## 5. İç İçe Sorgu ile En Genç Çalışanın Projeleri

Ders başındaki soru, en genç çalışanın çalıştığı projelerin numaralarını istiyordu. Mantık: `EMPLOYEE` tablosunda doğum tarihi en büyük olan çalışan en gençtir, yani `MAX(bdate)` aranır. `MAX` yalnız `SELECT`'ten sonra kullanılabildiği için `WHERE bdate = MAX(bdate)` yazılamaz; bunun yerine iç içe sorgu kullanılır. Önceki laboratuvarda `IN` ile benzer bir iç içe sorgu örneği yapılmıştı; burada `IN` yerine doğrudan `=` de kullanılabilir.

İstenen proje numarası olduğu için çalışanın kimlik numarasından `WORKS_ON` tablosuna gidilir:

```sql
SELECT pno
FROM works_on
WHERE essn IN (SELECT ssn
               FROM employee
               WHERE bdate = (SELECT MAX(bdate) FROM employee));
```

Kabaca söylenen yine "`bdate` eşittir `MAX(bdate)`"dir, ama kabul edilen yazım biçimi bu iç içe sorgudur.

<!-- BELİRSİZ: Ekrandaki çözümün tam yazımı (IN mi = mi, kaç seviye iç içe olduğu) görülemedi; yapı anlatımdan kurulmuştur. -->

## 6. GROUP BY ile Gruplama

### 6.1 Her departmandaki proje sayısı

`GROUP BY` kayıtları gruplamaya yarar ve az önceki fonksiyonların her gruba ayrı uygulanmasını sağlar. İlk soru: `PROJECT` tablosunu `Dnum` sütununa göre gruplayıp her departmanda kaç proje olduğunu yazdırmak. İstenen sonuç "5 numaralı departmanda 3 proje, 4 numaralıda 2 proje" gibi bir tablodur.

```sql
SELECT dnum, COUNT(*)
FROM project
GROUP BY dnum;
```

Arka plandaki mantık şudur: tablo `Dnum` değerlerine göre gruplara ayrılır (derste 5, 4, 1, 6, 7 gibi gruplar sayıldı). Her gruptaki kayıtlar ayrı ayrı sayılır; örneğin 5 numaralı departmana ait 3 kayıt varsa o grubun satırına 3 yazılır.

<!-- BELİRSİZ: PROJECT tablosundaki departman numaraları ve gruplardaki kayıt sayıları ekrandan okunamadı; "4 numaralıda 2 proje" örnek olarak söylendi. -->

### 6.2 Ders alma tablosu: her BLM dersini kaç kişi almış

Gruplamanın arka planını daha ayrıntılı göstermek için COMPANY dışında bir tablo kullanıldı: `TAKE` (ders alma) tablosu. Tabloda iki sütun vardır: ders kodu (`Kod`) ve dersi alan öğrencinin numarası (`ID`). Her satır "şu kodlu dersi şu numaralı öğrenci almış" anlamına gelir.

Soru: Bilgisayar mühendisliği bölümündeki her bir dersi kaç kişi almış? Tabloda BLM ile başlayan derslerin yanında başka bölümlerin (ör. elektrik-elektronik) dersleri de vardır. Bu yüzden önce `WHERE` ile eleme yapılır:

```sql
SELECT kod, COUNT(*)
FROM take
WHERE kod LIKE 'BLM%'
GROUP BY kod;
```

`LIKE` ile bir sütunda belli bir karakter dizisini içeren değerler `%` işaretleri arasına yazılarak aranıyordu. Burada değerin BLM ile başlaması istendiği için başa `%` konmaz; sondaki `%` "devamı herhangi bir şey olabilir" demektir.

İşlem adım adım şöyle ilerler:

- `WHERE` çalıştıktan sonra BLM dışındaki iki üç kayıt elenir; yalnız BLM kodlu satırlar kalır.
- `GROUP BY kod` her kod için bir grup oluşturur. Örneğin BLM1551 kodunda üç satır (üç farklı öğrenci numarası), BLM1541'de iki satır, BLM3561'de bir satır vardır.
- `SELECT kod, COUNT(*)` her grup için kodu ve o koddaki kayıt sayısını yazar: 3, 2, 1.

Derste gösterilen gruplanmış ara tablo gerçekte oluşturulmaz; arka planda yapılan işlemi hayal edebilmek için çizilmiştir.

<!-- BELİRSİZ: Ders kodları (BLM1551, BLM1541, BLM3561) ve sayılar altyazıdan okundu; ekrandaki tablo görülemedi. -->

## 7. ORDER BY ile Sıralama

`ORDER BY` döndürülen kayıtları sıralar. `GROUP BY`'dan bağımsız bir komuttur: herhangi bir sorgu sonucu belli bir sütundaki değere göre sıralatılabilir.

### 7.1 2012 girişli öğrenciler ve aldıkları dersler

Soru: 2012 girişli öğrencileri ve aldıkları dersleri, öğrenci numarasına göre küçükten büyüğe sıralı göster. Önceki örnekte filtre ders kodları üzerindeydi; burada öğrenci numarası üzerindedir. Numarası 12 ile başlayan öğrenciler 2012 girişli kabul edilir:

```sql
SELECT id, kod
FROM take
WHERE id LIKE '12%'
ORDER BY id;
```

`WHERE` satırı çalışınca 12 ile başlamayan üç kayıt elenir, kalanlar `ID`'ye göre sıralanır. `ORDER BY id` yanına bir şey yazılmazsa varsayılan olarak küçükten büyüğe (artan) sıralar.

### 7.2 Azalan sıralama: `DESC`

Aynı soruda numaralar büyükten küçüğe istenirse `ORDER BY id DESC` yazılır. Artan sıralama için `ASC` yazılabilir, ama bu zaten varsayılandır; yazmak ya da yazmamak sonucu değiştirmez.

### 7.3 İki sütuna göre sıralama

Koşulsuz olarak bütün `TAKE` tablosu iki sütuna göre sıralatıldı:

```sql
SELECT id, kod
FROM take
ORDER BY id DESC, kod ASC;
```

Önce `ID`'ye göre büyükten küçüğe sıralanır. Aynı `ID`'ye sahip satırlar (bir öğrencinin aldığı dersler) ise kendi içinde ders koduna göre küçükten büyüğe sıralanır. Yani ilk sıralama ölçütü tablonun genelini belirler, ikincisi eşitlik durumunda devreye girer.

<!-- BELİRSİZ: Sorgunun SELECT listesi ve sonuç tablosundaki numaralar ekrandan okunamadı. -->

## 8. Gruplama ve Sıralamayı Birlikte Kullanmak

Öğrencilere bir soru daha verildi: Her bir projede çalışanların ortalama maaşını bulup proje ismine göre sıralayın. İstenen sonuç, her satırda proje adı ve yanında ortalama maaş olan bir tablodur.

"Her bir proje" ifadesi bir ipucudur: proje adına göre gruplama yapılacaktır. Proje adından maaşa ulaşmak için yine `WORKS_ON` tablosuna uğramak gerekir: `PROJECT`'te projenin adı ve numarası, `WORKS_ON`'da o numaralı projede kimin çalıştığı, `EMPLOYEE`'de o kişinin maaşı vardır. Üç tablo `Pnumber = Pno` ve `Essn = Ssn` ile birleştirilir:

```sql
SELECT pname, AVG(salary)
FROM project, works_on, employee
WHERE pnumber = pno AND essn = ssn
GROUP BY pname
ORDER BY pname;
```

`GROUP BY pname` her proje adı için bir grup oluşturur ve `AVG(salary)` o projede çalışanların ortalama maaşını verir. Proje adına göre alfabetik sıralama istendiği için en sona `ORDER BY pname` eklenir.

## 9. İki Sütuna Göre Gruplama

Bu soruda gruplama ikiye çıkarıldı: Her bir departmanda her bir cinsiyetten kaç çalışan var? Önce departmana, sonra her departman içinde cinsiyete göre gruplanır. Beklenen sonuç: 4 numaralı departmanda kaç erkek, kaç kadın; 8 numaralı departmanda kaç kadın, kaç erkek gibi satırlar.

Bunun için tek tablo yeterlidir, çünkü `EMPLOYEE` tablosunda hem çalışılan departman numarası (`Dno`) hem cinsiyet (`Sex`) hem maaş vardır:

```sql
SELECT dno, sex, COUNT(*), AVG(salary)
FROM employee
GROUP BY dno, sex;
```

`COUNT(*)` her (departman, cinsiyet) grubundaki kişi sayısını, `AVG(salary)` bu kişilerin ortalama maaşını hesaplar. İkili gruplamada sütunlar `GROUP BY`'dan sonra virgülle sıra sıra yazılır.

<!-- BELİRSİZ: Ekrandaki sorguda AVG(salary) sütununun bulunduğu altyazıdan çıkarıldı; sonuç tablosu görülemedi. -->

## 10. HAVING ile Gruplar Üzerinde Koşul

### 10.1 HAVING'in mantığı

Bu laboratuvarda öğrenilen bir başka anahtar kelime `HAVING`'dir. `AVG`, `SUM`, `MIN`, `MAX` gibi aggregate fonksiyonlar `WHERE`'den sonra kullanılamıyordu (`bdate = MAX(bdate)` denemiyordu). `HAVING` ise bu fonksiyonların koşul içinde kullanılmasına izin verir.

`HAVING` tek başına kullanılamaz; `SELECT ... FROM ... HAVING ...` gibi bir sorgu yazılamaz. Öncesinde mutlaka bir `GROUP BY` bulunmalıdır. Mantık şudur: önce kayıtlar bir şeye göre gruplanır, sonra bu gruplar üzerinde fonksiyonlar uygulanıp koşul sınanır.

> **Hocanın vurgusu:** `HAVING`, `GROUP BY` ile birlikte kullanılabilen bir özelliktir; önünde mutlaka bir gruplama olmalıdır.

### 10.2 Ortalama maaşı 40.000'den fazla olan departmanlar

Soru: Ortalama maaşın 40.000'den fazla olduğu departmanların numaraları. Departman numaraları istendiği için departmana göre gruplanır; her departmandaki çalışanların maaş ortalaması alınır ve 40.000'den büyük olanlar seçilir:

```sql
SELECT dno
FROM employee
GROUP BY dno
HAVING AVG(salary) > 40000;
```

`AVG(salary) > 40000` koşulu `HAVING` içinde doğrudan yazılabilir; `WHERE` içinde yazılamazdı. `WHERE`'de aggregate kullanmak için iç içe sorgu gerekirken `HAVING` bunu daha pratik biçimde yapar.

### 10.3 2012 girişliler arasında yalnız bir kişinin aldığı dersler

Yine `TAKE` tablosu üzerinden bir soru: 2012 girişli öğrenciler arasında yalnız bir kişi tarafından alınan derslerin kodları. "Yalnız bir kişi", grup içindeki satır sayısının, yani `COUNT`'un 1 olması demektir.

```sql
SELECT kod
FROM take
WHERE id LIKE '12%'
GROUP BY kod
HAVING COUNT(*) = 1;
```

Adım adım:

- `WHERE id LIKE '12%'` 12 ile başlamayan numaraları tablodan atar.
- `GROUP BY kod` her ders kodu için o dersi alan numaraları bir araya getirir. Örneğin 1551 kodlu dersi alan iki kayıt, başka bir dersi alan iki kayıt, iki dersi alan ise birer kayıt vardır.
- `HAVING COUNT(*) = 1` sayısı 2 olan grupları almaz; yalnız sayısı 1 olan grupları bırakır.

Derste sonucun ders kodlarını ve öğrenci numarasını listelediği söylendi.

> **Ders sonrası not:** Anlatımda sonucun kodla birlikte öğrenci numarasını da listelediği söylendi. `GROUP BY kod` yapılan bir sorguda `id` sütunu gruplanmadığı ve bir aggregate içinde olmadığı için PostgreSQL'de `SELECT kod, id` büyük olasılıkla hata verir. Grup başına tek kayıt olduğu bilindiği için numara da gösterilmek istenirse `MIN(id)` gibi bir aggregate kullanılabilir ya da `GROUP BY kod, id` yerine iç içe sorgu kurulabilir. Ekrandaki sorgunun tam hâli görülemedi.

### 10.4 5 numaralı departman dışındaki departmanlar

Soru: 5 numaralı departman dışındaki departmanlar arasında ortalama maaşı 40.000'den fazla olan departmanların numaraları ve ortalama maaşları. Burada yeni bir özellik olarak "eşit değil" operatörü `<>` kullanıldı: `dno <> 5` koşulu 5 numaralı departmanı dışarıda bırakır.

Ortalama maaş koşulu yine `HAVING`'e yazılır ve öncesinde `Dno`'ya göre gruplama yapılır. Departman numarası ve maaş bilgisi `EMPLOYEE` tablosunda bulunduğu için başka tabloya gitmeye gerek yoktur. Sonuç sütunlarına `AS` ile "Departman No" ve "Ortalama Maaş" adları verildi:

```sql
SELECT dno AS "Departman No", AVG(salary) AS "Ortalama Maaş"
FROM employee
WHERE dno <> 5
GROUP BY dno
HAVING AVG(salary) > 40000;
```

<!-- BELİRSİZ: Altyazıda "having count ... küçüktür büyüktür 5" deniyor; dno <> 5 koşulunun ekranda WHERE içinde mi HAVING içinde mi yazıldığı görülemedi. -->

> **Ek bilgi (derste anlatılmadı):** `Dno` gruplama sütunu olduğu için `HAVING dno <> 5` de doğru sonuç verir. Ancak gruplanmadan önce satırları eleyen `WHERE dno <> 5` genelde tercih edilir, çünkü gereksiz satırlar gruplamaya hiç girmez.

## 11. Anahtar Kelimelerin Sırası

Şimdiye kadar öğrenilen anahtar kelimeler bir sorguda şu sırayla yer alır:

```sql
SELECT ...
FROM ...
WHERE ...
GROUP BY ...
HAVING ...
ORDER BY ...
LIMIT ...
```

Sorgu sonucu en son `ORDER BY` ile sıralanır; ardından öğrenilecek `LIMIT` gelir.

<!-- BELİRSİZ: Altyazıda sıralama "select from ver having ... gruplama ... order by" diye bozuk okunuyor; yukarıdaki sıra standart SQL sırasıdır, ekrandaki slayt görülemedi. -->

## 12. LIMIT ve OFFSET

### 12.1 LIMIT

`LIMIT`, sorgu sonucundan belli bir aralıktaki satırları almaya yarar. Bir sorgu 50 ya da 100 satır döndürse bile yalnız ilk 3 satır istenirse `LIMIT 3` yazılır. Derste `TAKE` tablosu üzerinde `LIMIT 3` ile ilk 3 kayıt listelendi; geri kalanlar ekrana gelmedi.

### 12.2 OFFSET

Üç kayıt baştan değil de belli bir noktadan sonra isteniyorsa `OFFSET` kullanılır. `LIMIT 3 OFFSET 5` ilk 5 kaydı atlar ve 6. kayıttan itibaren 3 kayıt alır. Genel olarak `LIMIT a OFFSET b`, `b` numaralı kayıttan sonra gelen `a` tane satır demektir.

### 12.3 En çok maaş alan çalışan

Bu soru aslında `MAX`'lı sorulardan biridir, ama `ORDER BY` ve `LIMIT` ile çözülür: en çok maaşı alan işçinin adı ve soyadı. Ad, soyad ve maaş `EMPLOYEE` tablosundadır. Tablo maaşa göre azalan (büyükten küçüğe) sıralanıp ilk satırı alınırsa en çok maaş alan kişi bulunur:

```sql
SELECT fname, lname
FROM employee
ORDER BY salary DESC
LIMIT 1;
```

Azalan sıralama için `DESC` belirtilmesi gerekir. `LIMIT 1` yazıldığında `OFFSET` otomatik olarak 0'dır, yani baştan başlanır; baştan alınacaksa `OFFSET` yazmaya gerek yoktur. Tabloyu bir sütuna göre sıralayıp en baştaki kaydı almak gereken sorularda bu yol işe yarar.

> **Ek bilgi (derste anlatılmadı):** En yüksek maaşı birden fazla çalışan paylaşıyorsa `LIMIT 1` bunlardan yalnız birini döndürür. Hepsi istenirse `WHERE salary = (SELECT MAX(salary) FROM employee)` biçimindeki iç içe sorgu kullanılır.

## 13. IS NULL ile Boş Değer Kontrolü

Bir sütunun değerinin boş olup olmadığı `IS NULL` ile sınanır. Soru: Yöneticisi olmayan çalışanlar. `EMPLOYEE` tablosunda her çalışanın kendi kimlik numarası (`Ssn`) ve yöneticisinin kimlik numarası (`Super_ssn`) vardır. En üst rütbeli yöneticilerin (örneğin bazı departman yöneticilerinin) üstünde kimse olmayabilir; bu kişilerin `Super_ssn` değeri boştur. Yöneticisi olmayanları bulmak için `Super_ssn` değeri `NULL` olanlar döndürülür:

```sql
SELECT *
FROM employee
WHERE super_ssn IS NULL;
```

<!-- BELİRSİZ: Sorgunun SELECT listesi ekranda görülemedi. -->

## 14. EXTRACT ile Tarihten Parça Çekmek

Dersin son konusu "aklın bir kenarında bulunsun" diye anlatılan `EXTRACT` fonksiyonuydu. COMPANY DB'nin `EMPLOYEE` tablosundaki `Bdate` sütunu tarih (`date`) tipindedir ve yıl, ay, gün bilgisini birlikte tutar. Buradan yalnız belli bir parça çekilmek istenirse `EXTRACT` kullanılır. Örneğin doğum tarihinden yıl:

```sql
SELECT EXTRACT(YEAR FROM bdate)
FROM employee;
```

`YEAR` yerine `DAY` yazılırsa gün, `CENTURY` yazılırsa yüzyıl, `WEEK` yazılırsa yılın kaçıncı haftası olduğu çekilir; slaytta başka alanlar da listelenmişti. Bunlar ezberlenecek bilgiler değildir; ihtiyaç duyulduğunda bakılıp uygulanabilir.

<!-- BELİRSİZ: Slayttaki EXTRACT alanlarının tam listesi görülemedi. -->

## Örnek Sorular

**Soru 1** (derste sözlü ve ekranda, 00:00:32; çözüm 00:21:56): En genç çalışanın çalıştığı projelerin numaralarını bulun.

> **Çözüm:** En genç çalışan, doğum tarihi en büyük olandır. `MAX` `WHERE`'de kullanılamadığı için iç içe sorgu yazılır:
>
> `SELECT pno FROM works_on WHERE essn IN (SELECT ssn FROM employee WHERE bdate = (SELECT MAX(bdate) FROM employee));`

<!-- BELİRSİZ: Soru metni ekranda gösterildi; altyazıda yalnız "en genç çalışana nasıl ulaşacağız" ve "en genç çalışanın çalıştığı ... numaralarını" kısımları duyuluyor. -->

**Soru 2** (derste sözlü, 00:13:13; çözüm 00:17:30): Middleware projesinde kaç kişi çalışıyor ve bu kişilerin ortalama maaşı nedir?

> **Çözüm:** `SELECT COUNT(*), AVG(salary) FROM project, works_on, employee WHERE pnumber = pno AND essn = ssn AND pname = 'Middleware';` Derste çalışan sayısı 4 çıktı.

**Soru 3** (derste sözlü, 00:34:58; çözüm 00:37:24): Her bir projede çalışanların ortalama maaşını bulup proje ismine göre sıralayın.

> **Çözüm:** `SELECT pname, AVG(salary) FROM project, works_on, employee WHERE pnumber = pno AND essn = ssn GROUP BY pname ORDER BY pname;`

**Soru 4** (derste sözlü, 00:49:49): En çok maaşı alan işçinin adı ve soyadı nedir? (`ORDER BY` ve `LIMIT` ile çözün.)

> **Çözüm:** `SELECT fname, lname FROM employee ORDER BY salary DESC LIMIT 1;`

## Dersin Toparlaması

Bu laboratuvarda aggregate fonksiyonlar (`AVG`, `COUNT`, `MIN`, `MAX`, `SUM`) hatırlatıldı ve bunların yalnız `SELECT` ile `HAVING` içinde kullanılabildiği, `WHERE` içinde ise iç içe sorgu gerektirdiği gösterildi. COMPANY veritabanında `PROJECT`, `WORKS_ON` ve `EMPLOYEE` tabloları birleştirilerek proje bazında sayma ve ortalama hesaplandı. `GROUP BY` ile kayıtların tek ya da iki sütuna göre gruplanması, `ORDER BY` ile artan/azalan ve çok sütunlu sıralama, `HAVING` ile gruplar üzerinde koşul yazma işlendi.

Son bölümde sorgu sonucundan belli satırları seçen `LIMIT` ve `OFFSET`, boş değerleri yakalayan `IS NULL` ve tarih sütunlarından yıl, gün gibi parçaları çeken `EXTRACT` tanıtıldı. Böylece bir SQL sorgusunun `SELECT`, `FROM`, `WHERE`, `GROUP BY`, `HAVING`, `ORDER BY`, `LIMIT` sırasıyla kurulan tam iskeleti tamamlanmış oldu.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
