# Ders 8 Genişletilmiş Notu: SQL'de Gruplama ve Sıralama (Toplama Fonksiyonları, GROUP BY, HAVING, ORDER BY, LIMIT/OFFSET)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Çerçevesi ve Örnek Veritabanı
- 2. Toplama Fonksiyonları
- 3. Sütun Takma Adları
- 4. Çok Tablolu Toplama Sorguları
- 5. Toplama Fonksiyonları WHERE İçinde Kullanılamaz
- 6. GROUP BY
- 7. ORDER BY
- 8. Uygulama: Projelere Göre Ortalama Maaş
- 9. Birden Çok Sütuna Göre Gruplama
- 10. HAVING
- 11. Anahtar Sözcüklerin Sırası
- 12. LIMIT ve OFFSET
- 13. NULL Değerler
- 14. Satır Fonksiyonları: EXTRACT
- Örnek Sorular

## 1. Oturumun Çerçevesi ve Örnek Veritabanı

Bu kayıt dersin laboratuvar oturumudur. Konu anlatımı bir laboratuvar sunusunun slaytları üzerinden yürüdü; örnekler PostgreSQL 14 üzerinde pgAdmin 4 sorgu editöründe, `company_db` adlı veritabanında canlı olarak çalıştırıldı (ekrandan, 00:10:00). Bugünün konusu gruplama ve sıralamadır; bunun temelinde toplama (aggregate) fonksiyonları vardır.

Kullanılan şirket veritabanının tabloları ekranda bir şema görüntüsüyle birlikte açık tutuldu (ekrandan, 00:35:00):

| Tablo | Sütunlar (`*` anahtar) | Ne tutar |
|---|---|---|
| DEPARTMENT | DNAME\*, DNUMBER\*, MGRSSN\*, MGRSTARTDATE | Departmanlar |
| DEPT_LOCATIONS | DNUMBER\*, DLOCATION\* | Departmanların yerleri |
| EMPLOYEE | FNAME, MINIT, LNAME, SSN\*, BDATE, ADDRESS, SEX, SALARY, SUPERSSN, DNO | Çalışanlar |
| PROJECT | PNAME\*, PNUMBER\*, PLOCATION, DNUM\* | Projeler |
| WORKS_ON | ESSN\*, PNO\*, HOURS | Hangi çalışan hangi projede kaç saat çalışıyor |
| DEPENDENT | ESSN\*, DEPENDENT_NAME\*, SEX, BDATE, RELATIONSHIP | Çalışanların aile bilgileri |

PROJECT tablosunun içeriği (ekrandan, 00:35:00), sonraki örneklerde sık kullanıldığı için burada verilir:

| PNAME | PNUMBER | PLOCATION | DNUM |
|---|---|---|---|
| ProductX | 1 | Bellaire | 5 |
| ProductY | 2 | Sugarland | 5 |
| ProductZ | 3 | Houston | 5 |
| Computerization | 10 | Stafford | 4 |
| Reorganization | 20 | Houston | 1 |
| Newbenefits | 30 | Stafford | 4 |
| OperatingSystems | 61 | Jacksonville | 6 |
| DatabaseSystems | 62 | Birmingham | 6 |
| Middleware | 63 | Jackson | 6 |
| InkjetPrinters | 91 | Phoenix | 7 |
| LaserPrinters | 92 | LasVegas | 7 |

Önceki laboratuvarlardaki sorgular, tablolara bakarak gözle de cevaplanabilecek türdendi: şurada yaşayanın adı soyadı, 5 numaralı departmanda çalışanlar gibi. Bu derste ise doğrudan tabloda yazmayan, üzerinde işlem yapılarak elde edilen bilgiler (toplam, ortalama, sayı) sorgulanacaktır.

## 2. Toplama Fonksiyonları

Toplama fonksiyonları `AVG`, `COUNT`, `MIN`, `MAX` ve `SUM`'dır; bir önceki laboratuvarın son slaytında da kısaca görülmüşlerdi. Örnek (ekrandan, 00:10:00):

```sql
SELECT count(*), max(salary)
FROM employee
```

| count | max |
|---|---|
| 40 | 96000 |

`count(*)` tablodaki satır sayısını (40 çalışan), `max(salary)` en yüksek maaşı verir. Tablo 40 satır olsa da bu sorgu tek satır döndürür. Sorgu yazılırken bu düşünülmelidir: `SELECT` listesine bir de `fname` eklenirse sorgu hata verir. Çünkü toplama fonksiyonları tek satır döndürürken `fname` 40 satır döndürmek ister; ikisi aynı sonuç tablosunda bir araya gelemez.

## 3. Sütun Takma Adları

Soru: 8 numaralı departmanda çalışanların ortalama ve toplam maaşlarını bulunuz. Departman numarası doğrudan verildiği için başka tabloya gerek yoktur; maaşlar EMPLOYEE tablosundadır (ekrandan, 00:20:00):

```sql
SELECT avg(salary) ORTALAMA_MAAS, sum(salary) AS TOPLAM_MAAS
FROM employee e
WHERE e.dno = 8
```

Sunudaki çözümde sonuç ortalama 40821, toplam 571500 olarak gösterildi (ekrandan, 00:15:00). Bu iki değer tutarlıdır: $571500 / 40821.43 \approx 14$, yani departmanda 14 çalışan vardır (ara adım eklendi, python ile kontrol edildi).

`AS` anahtar sözcüğü sütunlara ad vermeyi sağlar; daha önceki haftalarda da görülmüştü. Ad verilmezse sütun başlığı `avg`, `sum` olarak gelir. Sorgular karmaşıklaştıkça ya da sonuç bir rapora konacaksa anlamlı ad vermek mantıklıdır. `AS` yazmak zorunlu değildir: virgülle ayrılmış bir alandan sonra boşluk bırakılıp ad yazılırsa sistem bunun takma ad olduğunu anlar. Yukarıdaki sorguda birinci sütunda `AS` yok, ikincide var; ikisi aynı şeyi yapar. Ayrıca adlar büyük harfle yazılmasına rağmen sonuçta küçük harfle göründü.

> **Ek bilgi (derste anlatılmadı):** PostgreSQL tırnaksız tanımlayıcıları küçük harfe çevirir. Takma adın büyük harfle kalması isteniyorsa çift tırnak içinde yazılır: `AS "TOPLAM_MAAS"`.

## 4. Çok Tablolu Toplama Sorguları

Toplama fonksiyonları birleştirilmiş tablolar üzerinde de çalışır.

**Sales departmanı.** "Sales departmanında kaç kişinin çalıştığını, toplam maaşlarını, en yüksek, en düşük ve ortalama maaşı yazınız" sorusunda departman adı DEPARTMENT tablosunda, maaşlar EMPLOYEE tablosundadır; bu yüzden iki tablo birleştirilir. Ekranda görülen koşul (ekrandan, 00:20:00):

```sql
WHERE dnumber = dno and dname = 'Sales'
```

Derste bu sorgunun `SELECT` kısmında çalışan sayısı ve ortalama maaş yazdırıldı. <!-- BELİRSİZ: Sorgunun SELECT ve FROM satırları ve çıktı değerleri karelerde görünmüyor. -->

**Middleware projesi.** "Middleware projesinde kaç kişinin çalıştığını ve bu çalışanların ortalama maaşlarını bulunuz" (ekrandan, 00:15:00). Proje adı PROJECT'te, kimin çalıştığı WORKS_ON'da, maaş EMPLOYEE'dedir; üç tablo `WHERE` ile birleştirilir. Çalışan sayısı için `count`, ortalama maaş için `avg(salary)` kullanılır. Sonuca göre Middleware projesinde 4 kişi çalışmaktadır.

## 5. Toplama Fonksiyonları WHERE İçinde Kullanılamaz

Soru: En genç çalışanın çalıştığı projelerin numaralarını bulunuz. Bir kişinin yaşı doğum tarihinden anlaşılır; en büyük doğum tarihine sahip kişi en genç kişidir. Proje numarası için üç tabloya gerek yoktur; `pno` WORKS_ON tablosunda zaten vardır.

Sorun şudur: Koşul "doğum tarihi en büyük olan" demektir, ama bu en büyük değer bilinmemektedir. İlk akla gelen yazım yanlıştır:

```sql
-- YANLIŞ
WHERE bdate = MAX(bdate)
```

Bunu bir kural gibi düşünmek gerekir: Toplama fonksiyonları `WHERE` koşulunda bir değişkenmiş gibi doğrudan kullanılamaz. Çözüm iç içe sorgudur. Önce yalnız en büyük doğum tarihini bulan sorgu ayrı çalıştırıldı; bu sorgu tablodaki bütün doğum tarihleri arasından tek bir değer döndürür. Tek değer döndüğü için ana sorguda ona eşitlik yazılabilir (ekrandan, 00:20:00):

```sql
SELECT pno
FROM employee, works_on
WHERE bdate = (SELECT MAX(bdate) FROM employee) and essn = ssn
```

İlk çalıştırmada birleştirme koşulu unutulduğu için çok sayıda satır geldi; laboratuvarı yürüten kişi bunun üzerine iki tablonun neye göre birleşeceğini yazmadığını fark etti. EMPLOYEE ile WORKS_ON `ssn = essn` üzerinden birleşir. Koşul eklenince en genç çalışanın 1 ve 2 numaralı projelerde çalıştığı görüldü.

> **Ders sonrası not:** Altyazıda en büyük doğum tarihi için "1962" geçiyor. Ancak tablonun doğum tarihlerinde 2045, 2058, 2062 gibi yıllar da var (ekrandan, 01:00:00); bu yüzden dönen değer büyük olasılıkla 2062 yılındaydı. Bu tarihler örnek verideki iki haneli yılların yanlış yüzyıla çevrilmesinden kaynaklanıyor olabilir; sorgunun mantığı bundan etkilenmez.

**Soru:** `=` yerine `bdate IN (...)` desek de aynı sonucu verir mi? **Cevap:** Evet. `IN`, sağdaki sorgunun sonucunu bir liste gibi düşünür, Python'da bir listede arama yapmaya benzer; bu sorguda ikisi birebir aynı sonucu verir.

Laboratuvarı yürüten kişi, aynı listede hem en genç hem en yaşlı çalışanı tek bir koşulla aramanın bu biçimde yapılamayacağını da ekledi. <!-- BELİRSİZ: 00:20:35-00:20:53 arasındaki bu ek örneğin sorgusu altyazıdan net çıkmıyor. -->

Özetle bu noktaya kadar tablodaki değerleri yalnız okumakla kalmayıp onlar üzerinde istatistiksel işlem (ortalama, en küçük, en büyük) yapılabileceği görüldü.

## 6. GROUP BY

### 6.1 Projelerin departmanlara göre sayısı

Yeni anahtar sözcük `GROUP BY`'dır. `SELECT dnum, count(*) FROM project` gruplamasız yazılırsa hata verir: Bir toplama fonksiyonu ile sıradan bir sütun yan yana kullanılmıştır. PROJECT tablosunda 11 proje vardır ve proje numaraları her proje için farklıdır, ama departman numaraları tekrar eder; örneğin üç proje birden 5 numaralı departmana aittir.

`SELECT count(*) FROM project` toplam 11 döndürür. Bu 11'in hepsini değil de 5'lerin, 4'lerin, 6'ların, 7'lerin ve 1'lerin kaç tane olduğunu ayrı ayrı bulmak için `dnum`'a göre gruplanır (ekrandan, 00:25:00):

```sql
SELECT dnum, count(*)
FROM project
GROUP BY dnum
```

| dnum | count |
|---|---|
| 5 | 3 |
| 4 | 2 |
| 6 | 3 |
| 7 | 2 |
| 1 | 1 |

Sorgu, `dnum` değeri aynı olan satırları bir grup yapar ve `count`'u her gruba ayrı uygular. Sonuçta `dnum`'ın kaç farklı değeri varsa o kadar satır döner: departman numarası 5 olan 3 proje, 4 olan 2 proje vb. Buraya diğer toplama fonksiyonları da yazılabilir, ama proje sayılarında ortalama almak anlamsız olduğu için `count` kullanıldı. Sonuç python ile de kontrol edildi.

### 6.2 Adım adım gruplama: ders alma tablosu

Gruplamanın nasıl işlediği sunudaki yeni bir tabloyla adım adım anlatıldı. `take(code, id)` tablosu hangi öğrencinin hangi dersi aldığını tutar: ders kodu ve öğrenci numarası. Aynı dersi birden çok öğrenci alabileceği için aynı ders kodu birden çok satırda görünür.

Adımlar şöyledir:

1. `WHERE` ile önce kodu BLM ile başlayan satırlar süzülür. Gruplama ve sonraki işlemler bu süzülmüş tablo üzerinde yapılır.
2. `GROUP BY code` ile aynı ders koduna sahip satırlar tek bir yerde toplanır; örneğin aynı dersi alan üç öğrencinin numarası bir kodun yanında toplanmış gibi düşünülür. Bu ara görünüm yalnız anlamak içindir, sorgu çalıştırıldığında böyle bir tablo görünmez.
3. Her gruba bir toplama fonksiyonu uygulanır. Öğrenci numaralarının ortalamasını almak anlamlı olmadığı için gruptaki satırlar sayılır (`count`).

Sonuçta altı satırlık süzülmüş tablo üç satıra iner, çünkü aynı kodun yanında birden fazla numara vardır. <!-- BELİRSİZ: Bu slaytın sorgu metni ve tabloları karelerde görünmüyor; adımlar altyazıdan kuruldu. -->

## 7. ORDER BY

Sorgu sonuçları, sıralama istenmezse tabloya eklenme sırasıyla gelir. Başka bir sırada, örneğin alfabetik olarak gelmesi isteniyorsa `ORDER BY` yazılır. Sayılar olduğu için gözle takip etmesi kolay diye PROJECT tablosu `dnum`'a göre sıralandı: Varsayılan sıralama küçükten büyüğedir (`ASC`). Büyükten küçüğe sıralamak için sütun adından sonra `DESC` (descending) yazılır.

Sıralama birden çok sütuna göre de yapılabilir. Örneğin önce `dnum`'a göre sıralanır; aynı `dnum`'a sahip satırlar (örneğin iki tane 7) kendi aralarında alfabetik olarak proje adına göre sıralanabilir.

Sunudaki örnek `take` tablosuyla verildi (ekrandan, 00:30:00):

```sql
SELECT code, id
FROM take
ORDER BY id DESC, code ASC
-- veya
ORDER BY id DESC, code
```

Önce `id`'ye göre azalan sıralanır; `id`'si aynı olan satırlar kendi içinde `code`'a göre artan sıralanır. `ASC` varsayılan olduğu için yazılması da yazılmaması da aynıdır. Slayttaki tablo ve sıralanmış sonuç (ekrandan, 00:30:00; sonuç python/sqlite ile kontrol edildi):

| Girdi: code | id | | Sonuç: code | id |
|---|---|---|---|---|
| BLM1551 | 12501105 | | BLM1551 | 15011607 |
| BLM1551 | 15011607 | | BLM3561 | 15011607 |
| BLM1551 | 12011031 | | EEM4581 | 13011705 |
| BLM1541 | 12011031 | | BLM1551 | 12501105 |
| BLM1541 | 12011067 | | EEM2501 | 12501105 |
| EEM2501 | 12501105 | | BLM1541 | 12011067 |
| BLM3561 | 15011607 | | EEM4581 | 12011067 |
| EEM4581 | 12011067 | | BLM1541 | 12011031 |
| EEM4581 | 13011705 | | BLM1551 | 12011031 |

Sonuç tablosunun son üç satırı karede görünmüyor; python ile tamamlandı.

Sunuda ayrıca, numarası 12 ile başlayan öğrencilerle süzülmüş tabloda `ORDER BY id` ile küçük numaraların, `ORDER BY id DESC` ile büyük numaraların başa geldiği gösterildi.

## 8. Uygulama: Projelere Göre Ortalama Maaş

### 8.1 Soru ve laboratuvar çözümü

Bu noktada katılımcılara 5 dakika süre verildi ve çözümü sohbete yazmaları istendi. Soru (ekrandan, 00:35:00): "Her bir projede çalışanların ortalama maaşını bulup proje ismine göre alfabetik olarak sıralayınız."

Hangi çalışanın hangi projede çalıştığını ve maaşını bulmak için üç tablo (EMPLOYEE, WORKS_ON, PROJECT) gezilmelidir. Laboratuvar çözümü bu üç tabloyu `INNER JOIN` ile bağladı, projeye göre grupladı ve proje adına göre sıraladı (ekrandan, 00:40:00):

```sql
...
    INNER JOIN works_on AS w ON e.ssn = w.essn
    INNER JOIN project AS p ON w.pno = p.pnumber
GROUP BY
    pnumber
ORDER BY
    pname
```

<!-- BELİRSİZ: Çözümün SELECT ve FROM satırları karede ekranın üstünde kalmış; büyük olasılıkla pname ve avg(salary) seçiliyor, çıktı sütunları pname ve avg. -->

Sonuç (ekrandan, 00:40:00 ve 00:45:00; karede ilk 11 satır görünüyor):

| pname | avg |
|---|---|
| Computerization | 30000 |
| DatabaseSystems | 54250 |
| InkjetPrinters | 53312.5 |
| LaserPrinters | 61500 |
| Middleware | 47125 |
| Newbenefits | 31000 |
| OperatingSystems | 42166.67 |
| ProductX | 27500 |
| ProductY | 31666.67 |
| ProductZ | 39000 |
| Reorganization | 46000 |

### 8.2 Katılımcı çözümleri

Katılımcıların sohbete yazdığı çözümler tek tek çalıştırılıp karşılaştırıldı. Birinci çözüm tabloları `WHERE` ile birleştiriyordu ve aynı sonucu verdi (ekrandan, 00:40:00):

```sql
SELECT pname, avg(salary)
FROM works_on, employee, project
WHERE works_on.essn = employee.ssn and pnumber = pno
GROUP BY pnumber
ORDER BY pname
```

Laboratuvar çözümü proje adına göre gruplamıştı, bu çözüm ise proje numarasına göre gruplamıştı. Proje numarası ile adı birebir eşleştiği için sonuç değişmez; laboratuvarı yürüten kişi, sayı olduğu için numaraya göre gruplamanın daha doğru, belki daha hızlı olabileceğini söyledi. Bir başka çözüm de `INNER JOIN` ile yazılmıştı ve aynı sonucu verdi (ekrandan, 00:45:00):

```sql
select avg(salary), pno
FROM employee inner join works_on on essn=ssn inner join Project on pno = pnumber
group by pnumber
order by pname asc
```

<!-- BELİRSİZ: Karede SELECT listesinde pno yazıyor ama çıktı sütunları avg ve pname; sorgu metni ile gösterilen çıktı aynı ana ait olmayabilir. -->

### 8.3 GROUP BY ile SELECT uyumu

Denemeler sırasında bazı sürümler çalışmadı: Gruplama `pno` ile yapılıp `pname` yazdırılmak istendiğinde sorgu hata verdi, `pnumber` ile gruplanınca çalıştı. Laboratuvarı yürüten kişi önce nedenini kestiremedi; katılımcılarla birlikte şu sonuca varıldı: `pno` WORKS_ON tablosunda, `pname` ise PROJECT tablosundadır. Listelenmek istenen sütun ile gruplama yapılan sütun aynı tablodan gelmelidir; aksi isteniyorsa iç içe sorgu yazılmalıdır. Bir katılımcı da gruplanan sütunun yazdırılan sütunla aynı tabloda olması gerektiğini söyledi ve bir başka katılımcının araştırıp bulduğu açıklama da bu yöndeydi.

> **Ders sonrası not:** Asıl kural şudur: `SELECT` listesindeki toplama fonksiyonu dışındaki her sütun ya `GROUP BY`'da yer almalı ya da gruplanan sütuna fonksiyonel olarak bağlı olmalıdır. PostgreSQL, gruplanan sütun bir tablonun birincil anahtarıysa (`pnumber`, PROJECT'in anahtarı) o tablonun diğer sütunlarının (`pname`) yazılmasına izin verir. `pno` ise WORKS_ON'un bileşik anahtarının yalnız bir parçasıdır, PROJECT'in anahtarı değildir; `pno = pnumber` eşitliği olsa bile sistem `pname`'in `pno`'ya bağlı olduğunu çıkarmaz ve hata verir. Laboratuvarda varılan "aynı tablodan olmalı" sonucu büyük olasılıkla bu kuralın gözlenen hâlidir. En taşınabilir çözüm `GROUP BY pnumber, pname` yazmaktır.

## 9. Birden Çok Sütuna Göre Gruplama

Bu örneğin amacı birden çok sütuna göre gruplamanın da mümkün olduğunu göstermektir. EMPLOYEE tablosu açıldı (ekrandan, 00:50:00). Tabloda aynı değerleri tekrar eden sütunlar gruplamaya uygundur: cinsiyet (`sex`) ve departman numarası (`dno`).

- Yalnız `sex`'e göre gruplanınca her cinsiyetten kaç kişi olduğu yazdırılır (yalnız M ve F satırları).
- Yalnız `dno`'ya göre gruplanınca her departmanda kaç kişi çalıştığı yazdırılır.
- `GROUP BY dno, sex` ile ikisine birden göre gruplanınca her departman ve cinsiyet birleşimi için ayrı satır oluşur. Bunlara ortalama maaş da eklenince "1 numaralı departmanda çalışan erkeklerin ortalama maaşı", "7 numaralı departmanda çalışan kadınların ortalama maaşı" gibi satırlar elde edilir.

İki sütuna göre gruplanırsa iki sütunun ikisi de `GROUP BY`'a yazılmalıdır. Sonuç tablosu mantıken büyür, ama satır sayısı tam iki katına çıkmayabilir; çünkü bazı departmanlarda bir cinsiyetten çalışan yoktur (örneğin 1 numaralı departmanda kadın çalışan görünmedi).

## 10. HAVING

### 10.1 Grupları süzmek

Toplama fonksiyonlarının `WHERE`'den sonra kullanılamadığı görülmüştü. Kullanılabildikleri yer `HAVING`'dir: Önce gruplama yapılır, sonra `HAVING` ile gruplar süzülür. Örneğin `dno`'ya göre gruplayıp her departmanın ortalama maaşı yazdırılırken `HAVING avg(salary) > 40000` ile yalnız ortalaması 40000'in üzerinde olan departmanlar getirilir. İç içe sorgu gerekmeden toplama fonksiyonu doğrudan koşulda kullanılır. `HAVING` içinde de istenirse yine iç içe sorgu yazılabilir.

`HAVING` koşulunda işlem de yapılabilir: Örneğin ortalamanın 1.5 katı 40000'den büyük olanlar `avg(salary) * 1.5 > 40000` biçiminde yazılabilir. Burada mantıksal değil aritmetik bir işlem yapılmaktadır.

### 10.2 Ders alma tablosunda HAVING

`take` tablosunda numarası 12 ile başlayan öğrencilerin satırları getirildi, ders koduna göre gruplandı, sonra `HAVING` ile her grubun satır sayısı (`count`) 1 olan dersler getirildi. Yani bu tabloda, numarası 12 ile başlayan öğrencilerden yalnız birinin aldığı dersler listelendi. <!-- BELİRSİZ: Bu slaytın sorgu metni ve sonucu karelerde görünmüyor. -->

### 10.3 Departmanların ortalama maaşı

Soru: 5 numaralı departman dışındaki departmanlar arasından ortalama maaşı 40.000 doların üzerinde olan departmanların numaralarını ve bu departmanların ortalama maaşlarını bulunuz. Maaş EMPLOYEE tablosunda olduğu için yalnız bu tablo kullanılır; departmanların ayrı ayrı ortalaması gerektiği için departmana göre gruplanır (ekrandan, 00:55:00):

```sql
SELECT dno AS departman_no,
 avg(salary) AS ortalama_maas
FROM employee
GROUP BY dno
HAVING avg(salary) > 40000 AND dno<>5
```

Gruplanmış ortalama maaşlar (ekrandan, 00:55:00; karede filtresiz gruplamanın çıktısı görünüyor):

| dno | avg(salary) |
|---|---|
| 5 | 33250 |
| 4 | 31000 |
| 6 | 60000 |
| 7 | 63450 |
| 1 | 55000 |
| 8 | 40821.43 |

`HAVING` koşulunu sağlayanlar: 6 (60000), 7 (63450), 1 (55000) ve 8 (40821.43). 5 numaralı departman zaten 40000'in altındadır, 4 de öyle (ara adım eklendi, python ile kontrol edildi). Laboratuvarı yürüten kişi kendi alışkanlığıyla aynı koşulu `dno != 5` biçiminde de yazdı (ekrandan, 01:00:00); `<>` ve `!=` aynı anlamdadır.

### 10.4 WHERE ile HAVING farkı

**Soru (laboratuvarı yürüten kişi sordu):** `dno <> 5` koşulunu `HAVING` yerine `WHERE`'e yazsaydık ne değişirdi? **Cevap:** `WHERE`'e yazılırsa önce departman numarası 5 olan satırlar atılır, sonra kalanlar gruplanır; 5 numaralı departman ortalamaların hesabına hiç girmez. `HAVING`'de ise bütün departmanlar gruplanır, 5 numaralı grup sonradan atılır. Bu sorguda sonuç değişmez, çünkü koşul grubun kendisini belirleyen sütun üzerindedir.

> **Ek bilgi (derste anlatılmadı):** Grup sütunu üzerindeki koşulları `WHERE`'e yazmak genelde daha verimlidir, çünkü gereksiz satırlar gruplamadan önce atılır. `HAVING` ise toplama fonksiyonu içeren koşullar için gereklidir.

## 11. Anahtar Sözcüklerin Sırası

Bu derste birçok anahtar sözcük görüldü ve bunların sırası önemlidir. Baştan beri yazılan sorgularda nasıl önce `SELECT`, sonra `FROM` yazılıyorsa ve `SELECT ... WHERE ... FROM` denemiyorsa, `GROUP BY` da istenen yere yazılamaz. Temel bir sorguda sıra şöyledir:

```text
SELECT ... FROM ... WHERE ... GROUP BY ... HAVING ... ORDER BY ... LIMIT ... OFFSET ...
```

İç içe sorgu varsa, örneğin `WHERE`'den sonra, orada açılıp kullanılabilir.

## 12. LIMIT ve OFFSET

`LIMIT` anahtar sözcüğü adından anlaşıldığı gibi dönen satır sayısını sınırlar. Bütün anahtar sözcükleri yazmak zorunlu değildir; `SELECT ... FROM ... LIMIT 3` de geçerlidir ve normalde kaç satır gelecekse onun yerine ilk 3 satırı getirir.

`OFFSET` ile başlangıç noktası kaydırılır. Kural: `LIMIT a` ilk a satırı getirir; `OFFSET b` ile ilk b satır atlanır ve sonraki ilk a satır getirilir.

Bu sayede önceki bazı sorular toplama fonksiyonuna girmeden çözülebilir. En genç çalışan için doğum tarihine göre sıralayıp `LIMIT 1` demek yeterlidir; en genç ikinci çalışan için `LIMIT 1 OFFSET 1` yazılır, yani bir kişi atlanır.

Sunudaki örnek: EMPLOYEE tablosundan ad ve soyad getirilir, maaşa göre sıralanır, `LIMIT 1` uygulanır. Böylece en çok maaş alan çalışan `MAX` kullanmadan bulunur.

```sql
SELECT fname, lname
FROM employee
ORDER BY salary DESC
LIMIT 1
```

<!-- BELİRSİZ: Bu slaytın sorgu metni karelerde görünmüyor; en çok maaş alanı bulmak için sıralamanın azalan (DESC) olması gerekir, yazım buna göre kuruldu. -->

## 13. NULL Değerler

Bazı alanlar boştur; örneğin bir çalışanın yöneticisi yoksa yöneticisinin SSN'ini tutan alan boş kalır. SQL'de boş alanlara `NULL` denir. `NULL` ile ilgili sorgulamada eşittir (`= NULL`) kullanılmaz; `IS NULL` yazılır. Örneğin yöneticisi olmayan çalışanlar, `superssn` alanı boş olanlardır:

```sql
SELECT *
FROM employee
WHERE superssn IS NULL
```

<!-- BELİRSİZ: Slayttaki sorgunun SELECT listesi karelerde görünmüyor; koşul altyazıdan kuruldu. -->

> **Ek bilgi (derste anlatılmadı):** `NULL` "bilinmeyen değer" anlamına geldiği için `x = NULL` karşılaştırması doğru ya da yanlış değil, bilinmeyen (UNKNOWN) sonuç verir ve `WHERE` bu satırı getirmez. Boş olmayanları bulmak için `IS NOT NULL` kullanılır.

## 14. Satır Fonksiyonları: EXTRACT

`SELECT` içinde `COUNT` gibi fonksiyonların kullanılabildiği görüldü. SQL'de bunlardan başka yüzlerce fonksiyon vardır; hepsi görülmeyecek, ama fonksiyon kullanılabildiğine bir örnek olarak `EXTRACT` gösterildi. `SELECT bdate FROM employee` tam doğum tarihlerini getirir. Yalnız yıl gerekiyorsa, örneğin onunla işlem yapılacaksa (ekrandan, 01:00:00):

```sql
SELECT extract(YEAR FROM bdate) FROM employee
```

`EXTRACT` bir hazır fonksiyondur ve her satır için ayrı değer döndürür. Yıl yerine başka parçalar da yazılabilir. Metinlerle ilgili fonksiyonlar da vardır; örneğin bir metnin ilk dört karakterini alıp başka bir türe çevirmek gibi. Anlaşılması gereken nokta, `SELECT` içinde fonksiyon kullanılabildiğidir; ayrıntılar için belgelere bakılır.

## Örnek Sorular

1. (ekrandan, 00:10:00) EMPLOYEE tablosundaki çalışan sayısını ve en yüksek maaşı bulunuz.

   > **Çözüm:** `SELECT count(*), max(salary) FROM employee` → 40 ve 96000.

2. (derste sözlü, 00:10:14) Sales departmanında kaç kişinin çalıştığını, toplam maaşlarını, en yüksek, en düşük ve ortalama maaşı yazınız.

   > **Çözüm (derste verilmedi, yalnız koşul ekranda görüldü):** DEPARTMENT ve EMPLOYEE `dnumber = dno` ile birleştirilir:
   > `SELECT count(*), sum(salary), max(salary), min(salary), avg(salary) FROM department, employee WHERE dnumber = dno AND dname = 'Sales'`

3. (ekrandan, 00:15:00) 8 numaralı departmanda çalışanların ortalama ve toplam maaşlarını bulunuz.

   > **Çözüm:** `SELECT avg(salary) ORTALAMA_MAAS, sum(salary) AS TOPLAM_MAAS FROM employee e WHERE e.dno = 8` → ortalama 40821, toplam 571500.

4. (ekrandan, 00:15:00) "Middleware" projesinde kaç kişinin çalıştığını ve bu çalışanların ortalama maaşlarını bulunuz.

   > **Çözüm:** PROJECT, WORKS_ON ve EMPLOYEE birleştirilir: `SELECT count(*), avg(salary) FROM project, works_on, employee WHERE pname = 'Middleware' AND pnumber = pno AND essn = ssn`. Derste sonuç 4 çalışan olarak bulundu. Ortalama, 8. sorudaki tabloya göre 47125'tir.

5. (derste sözlü, 00:15:22) En genç çalışanın çalıştığı projelerin numaralarını bulunuz.

   > **Çözüm:** `SELECT pno FROM employee, works_on WHERE bdate = (SELECT MAX(bdate) FROM employee) and essn = ssn` → 1 ve 2 numaralı projeler. `=` yerine `IN` de yazılabilir.

6. (ekrandan, 00:25:00) Her departmanın kaç projesi olduğunu bulunuz.

   > **Çözüm:** `SELECT dnum, count(*) FROM project GROUP BY dnum` → 5:3, 4:2, 6:3, 7:2, 1:1.

7. (ekrandan, 00:30:00) `take(code, id)` tablosunu önce `id`'ye göre azalan, eşit `id`'lerde `code`'a göre artan sıralayınız.

   > **Çözüm:** `SELECT code, id FROM take ORDER BY id DESC, code ASC` (ya da `ORDER BY id DESC, code`). Sonuç 7. bölümdeki tabloda.

8. (ekrandan, 00:35:00) Her bir projede çalışanların ortalama maaşını bulup proje ismine göre alfabetik olarak sıralayınız.

   > **Çözüm:**
   > ```sql
   > SELECT pname, avg(salary)
   > FROM works_on, employee, project
   > WHERE works_on.essn = employee.ssn and pnumber = pno
   > GROUP BY pnumber
   > ORDER BY pname
   > ```
   > Sonuç 8.1'deki tabloda (Computerization 30000, DatabaseSystems 54250, ...). `GROUP BY pno` yazılırsa `pname` yazdırılamaz (bkz. 8.3).

9. (ekrandan, 00:55:00) 5 numaralı departman dışındaki departmanlar arasından ortalama maaşı 40.000 doların üzerinde olan departmanların numaralarını ve ortalama maaşlarını bulunuz.

   > **Çözüm:** `SELECT dno AS departman_no, avg(salary) AS ortalama_maas FROM employee GROUP BY dno HAVING avg(salary) > 40000 AND dno <> 5` → 6 (60000), 7 (63450), 1 (55000), 8 (40821.43).

10. (derste sözlü, 00:55:14) 9. sorudaki `dno <> 5` koşulu `HAVING` yerine `WHERE`'e yazılırsa ne değişir?

    > **Çözüm:** `WHERE`'de 5 numaralı departmanın satırları gruplamadan önce atılır, `HAVING`'de gruplamadan sonra grup olarak atılır. Bu sorguda sonuç aynıdır.

## Dersin Toparlaması

Bu laboratuvarda SQL sorgularının tablodaki değerleri okumanın ötesine geçip onlar üzerinde özet bilgi üretmesi görüldü. Toplama fonksiyonları (`AVG`, `COUNT`, `MIN`, `MAX`, `SUM`) tek satır döndürür ve gruplanmamış sütunlarla yan yana yazılamaz. `WHERE` içinde doğrudan kullanılamazlar; en büyük ya da en küçük değere eşit olan satırlar için iç içe sorgu gerekir. `GROUP BY` aynı değerleri taşıyan satırları gruplayıp toplama fonksiyonunu her gruba ayrı uygular; bir ya da birden çok sütunla çalışır. `HAVING` gruplardan sonra süzme yapar ve toplama fonksiyonu içerebilir, `WHERE` ise gruplamadan önce satırları süzer.

Sonuç sırası `ORDER BY` ile (`ASC` varsayılan, `DESC` azalan, birden çok sütun) belirlenir; `LIMIT` ve `OFFSET` ile belirli sayıda satır alınır ve böylece "en çok maaş alan" ya da "en genç ikinci çalışan" gibi sorular toplama fonksiyonu olmadan da çözülebilir. Boş alanlar `IS NULL` ile sorgulanır, `EXTRACT` gibi hazır fonksiyonlar satır bazında işlem yapar. Uygulamada ayrıca `GROUP BY` ile `SELECT` listesinin uyumlu olması gerektiği görüldü.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
