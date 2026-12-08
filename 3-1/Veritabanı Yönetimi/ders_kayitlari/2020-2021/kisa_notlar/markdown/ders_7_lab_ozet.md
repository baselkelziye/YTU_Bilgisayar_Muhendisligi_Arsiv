# Ders 7 Lab Çalışma Özeti: SQL'de Aggregate Fonksiyonları, GROUP BY, HAVING, ORDER BY ve LIMIT

<!-- BELİRSİZ: Bu kaydın eşleşen videosu ve ekran karesi yok. Slaytlardaki sorgu metinleri, tablo içerikleri ve sonuç tabloları görülemedi; aşağıdaki SQL ifadeleri anlatımdan kurulmuştur, ekrandaki yazımla birebir aynı olmayabilir. -->

## Genel Konular

- Aggregate (gruplama) fonksiyonları
  - `AVG` ortalamayı, `COUNT` dönen satır sayısını, `MIN`/`MAX` sütundaki en küçük/en büyük değeri, `SUM` sütundaki değerlerin toplamını verir.
  - `COUNT(*)` sorgu sonucunda dönen bütün satırları sayar.
  - Bu fonksiyonlar `SELECT` listesinde ve `HAVING` ifadesinde kullanılabilir; `WHERE` koşulunda doğrudan kullanılamaz.
- Sütunları yeniden adlandırma (`AS`)
  - Fonksiyon sonuçları varsayılan olarak `avg`, `sum` gibi sütun adlarıyla gelir; `AVG(salary) AS ortalama` ile istenen ad verilir.
  - `AS` yazılmadan, ifadenin yanına doğrudan ad yazmak da aynı işi görür; tablolara kısa takma ad vermeye benzer.
- `WHERE` içinde aggregate kullanmak yerine iç içe sorgu
  - `WHERE bdate = MAX(bdate)` hata verir.
  - Doğru yol: `WHERE bdate = (SELECT MAX(bdate) FROM employee)`; `=` yerine `IN` de kullanılabilir.
- Çok tabloyu birleştirerek aggregate hesaplama (COMPANY veritabanı)
  - `PROJECT` - `WORKS_ON` - `EMPLOYEE` zinciri: proje numarası (`Pnumber = Pno`) ve kimlik numarası (`Essn = Ssn`) üzerinden eşleme.
  - `DEPARTMENT` - `EMPLOYEE`: `Dnumber = Dno` eşlemesi.
- `GROUP BY`
  - Kayıtları bir sütunun değerlerine göre gruplar; aggregate fonksiyon her gruba ayrı uygulanır.
  - Birden fazla sütunla gruplama: `GROUP BY dno, sex` önce departmana, sonra her departman içinde cinsiyete göre gruplar.
- `ORDER BY`
  - Sorgu sonucunu bir sütuna göre sıralar; `GROUP BY`'dan bağımsızdır.
  - Varsayılan `ASC` (küçükten büyüğe); `DESC` büyükten küçüğe sıralar.
  - Birden çok sütun: `ORDER BY id DESC, kod ASC` önce `id`'ye göre, eşit `id`'ler içinde `kod`'a göre sıralar.
- `HAVING`
  - Gruplar üzerinde aggregate koşulu yazmayı sağlar (`HAVING AVG(salary) > 40000`).
  - Tek başına kullanılamaz; öncesinde `GROUP BY` gerekir.
- `LIMIT` ve `OFFSET`
  - `LIMIT 3`: sonucun ilk 3 satırı.
  - `LIMIT 3 OFFSET 5`: ilk 5 satırı atlayıp 6. satırdan itibaren 3 satır.
  - `ORDER BY salary DESC LIMIT 1` ile en yüksek maaşlı çalışan bulunur.
- `IS NULL`
  - Değeri boş olan kayıtları seçer; örneğin yöneticisi olmayan çalışanlar `Super_ssn IS NULL`.
- `EXTRACT`
  - Tarih tipindeki sütundan parça çeker: `EXTRACT(YEAR FROM bdate)`; `DAY`, `CENTURY`, `WEEK` gibi alanlar da vardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Aggregate fonksiyonlar `WHERE`'de kullanılamaz
  - `WHERE bdate = MAX(bdate)` gibi bir eşitleme hata verir; ya iç içe sorgu (`= (SELECT MAX(...) ...)`) ya da gruplanmış veride `HAVING` kullanılır.
- "En genç" = en büyük doğum tarihi
  - En genç çalışan, doğum tarihi (`Bdate`) en büyük olan çalışandır; bu yüzden `MAX(bdate)` aranır.
- `HAVING` mutlaka `GROUP BY` ile birlikte
  - Önce gruplama yapılır, sonra gruplar üzerinde fonksiyon koşulu uygulanır.
- Soruda "her bir ..." ifadesi gruplama ipucudur
  - "Her bir projede", "her bir departmanda" gibi ifadeler o sütuna göre `GROUP BY` yapılacağını gösterir.
- Anahtar kelimelerin sırası
  - `SELECT ... FROM ... WHERE ... GROUP BY ... HAVING ... ORDER BY ... LIMIT ...`
- Pratik öneri
  - COMPANY DB tablolarının çıktısını önde tutarak ders takip edilmeli; sorgular pgAdmin olmasa bile kâğıt üzerinde yazılarak denenebilir.

## Kısa Tekrar Notları

- `AVG`, `COUNT`, `MIN`, `MAX`, `SUM` -> `SELECT` ve `HAVING`'de; `WHERE`'de değil.
- `WHERE x = MAX(x)` yanlış; `WHERE x = (SELECT MAX(x) FROM t)` doğru.
- `AS` ile sonuç sütununa ad verilir; `AS` yazmak zorunlu değildir.
- `GROUP BY a` -> her `a` değeri için bir satır; `COUNT(*)` grup içindeki satır sayısıdır.
- `GROUP BY a, b` -> iki seviyeli gruplama.
- `ORDER BY` varsayılanı `ASC`; azalan için `DESC`; çok sütunda soldan sağa öncelik.
- `HAVING` = gruplar için koşul; önce `GROUP BY` şart.
- `LIMIT n OFFSET m` -> `m` satır atla, sonraki `n` satırı al; `LIMIT 1` en üstteki satır.
- Boş değer kontrolü `IS NULL` ile yapılır.
- `EXTRACT(YEAR FROM bdate)` tarihten yılı çeker.
- `LIKE 'BLM%'` -> `BLM` ile başlayan değerler; `LIKE '12%'` -> 12 ile başlayan öğrenci numaraları (2012 girişliler).

## Detaylı Açıklamalar

- Aggregate fonksiyonlarla özet bilgi
  - Örneğin Sales departmanındaki çalışanların sayısı, toplam, en yüksek, en düşük ve ortalama maaşı bulunurken `DEPARTMENT` ve `EMPLOYEE` tabloları `Dnumber = Dno` ile birleştirilir, `Dname = 'Sales'` koşulu verilir ve `SELECT` listesine `COUNT(*)`, `SUM(salary)`, `MAX(salary)`, `MIN(salary)`, `AVG(salary)` yazılır. Departman numarası soruda verilmişse (ör. 8 numaralı departman) yalnız `EMPLOYEE` tablosu ve `WHERE dno = 8` yeterlidir.
  - <!-- BELİRSİZ: Sales departmanının numarasının 8 olduğu ekrandaki tablodan söylendi; tablo görülemedi. -->
- İç içe sorguyla en genç çalışanın projeleri
  - En genç çalışanın çalıştığı projelerin numaraları istenir. Doğum tarihi en büyük olan çalışan iç içe sorguyla bulunur ve `WORKS_ON` tablosunda o çalışanın `Essn` değerine karşılık gelen `Pno` değerleri seçilir:

    ```sql
    SELECT pno
    FROM works_on
    WHERE essn IN (SELECT ssn
                   FROM employee
                   WHERE bdate = (SELECT MAX(bdate) FROM employee));
    ```

  - <!-- BELİRSİZ: Ekrandaki çözümün tam yazımı görülemedi; yapı anlatımdan kurulmuştur. -->
- Üç tabloyu birleştirerek sayma ve ortalama
  - Middleware projesinde kaç kişinin çalıştığı ve ortalama maaşları: `PROJECT`'ten projenin numarası, `WORKS_ON`'dan o projede çalışanların kimlik numaraları, `EMPLOYEE`'den maaşları alınır. `WHERE pnumber = pno AND essn = ssn AND pname = 'Middleware'` sonrası dönen satırlar üzerinde `COUNT(*)` satır sayısını (derste 4), `AVG(salary)` ortalama maaşı verir.
- `GROUP BY`'ın arka plandaki mantığı
  - `SELECT dnum, COUNT(*) FROM project GROUP BY dnum` her departman numarası için bir grup oluşturur ve her gruptaki proje sayısını yazar.
  - Ders alma (`TAKE`: `Kod`, `ID`) tablosunda `WHERE kod LIKE 'BLM%'` ile yalnız bilgisayar mühendisliği dersleri bırakılır, `GROUP BY kod` ile her ders kodu için kaç kayıt olduğu sayılır. Derste gösterilen ara tablo gerçekte oluşturulmaz; gruplamanın nasıl çalıştığını hayal etmek için çizilmiştir.
  - <!-- BELİRSİZ: Derste örnek sonuçlar BLM1551 için 3, BLM1541 için 2, BLM3561 için 1 kayıt olarak okundu; kodlar ve sayılar ekrandan doğrulanamadı. -->
- Sıralama
  - `WHERE id LIKE '12%' ORDER BY id` 2012 girişli öğrencileri ve aldıkları dersleri numaraya göre artan sırada listeler; `ORDER BY id DESC` azalan sıralar. `ORDER BY id DESC, kod ASC` önce numaraları büyükten küçüğe dizer, aynı numaralı öğrencinin dersleri kendi içinde küçükten büyüğe sıralanır.
- Gruplama ve sıralamayı birlikte kullanma
  - Her projede çalışanların ortalama maaşı, proje adına göre sıralı: üç tablo birleştirilir, `GROUP BY pname` ile gruplanır, `AVG(salary)` hesaplanır ve `ORDER BY pname` ile alfabetik sıralanır.
  - Her departmanda her cinsiyetten kaç çalışan olduğu: yalnız `EMPLOYEE` tablosu yeterlidir; `GROUP BY dno, sex` ve `COUNT(*)` (istenirse `AVG(salary)`).
- `HAVING` örnekleri
  - Ortalama maaşı 40.000'den fazla olan departmanlar: `GROUP BY dno HAVING AVG(salary) > 40000`.
  - 2012 girişli öğrenciler arasında yalnız bir kişinin aldığı dersler: `WHERE id LIKE '12%' GROUP BY kod HAVING COUNT(*) = 1`.
  - 5 numaralı departman dışındaki departmanlardan ortalama maaşı 40.000'den fazla olanların numarası ve ortalama maaşı: `<>` (eşit değil) operatörüyle 5 numaralı departman dışlanır, `GROUP BY dno HAVING AVG(salary) > 40000`, sonuç sütunlarına `AS` ile "Departman No" ve "Ortalama Maaş" adları verilir.
  - <!-- BELİRSİZ: Altyazıda "having count ... küçüktür büyüktür 5" deniyor; `dno <> 5` koşulunun ekranda WHERE içinde mi HAVING içinde mi yazıldığı görülemedi. -->
- `LIMIT`, `IS NULL` ve `EXTRACT`
  - En çok maaş alan çalışanın adı ve soyadı `MAX` yerine `ORDER BY salary DESC LIMIT 1` ile bulunabilir; `LIMIT 1` baştan başladığı için `OFFSET 0` yazmaya gerek yoktur.
  - Yöneticisi olmayan çalışanlar (en üst düzey yöneticiler) `WHERE super_ssn IS NULL` ile bulunur.
  - `EXTRACT(YEAR FROM bdate)` doğum tarihinden yılı çeker; gün, yüzyıl, yılın kaçıncı haftası gibi alanlar da çekilebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
