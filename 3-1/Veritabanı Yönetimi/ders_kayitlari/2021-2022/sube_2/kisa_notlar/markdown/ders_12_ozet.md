# Ders 12 Çalışma Özeti

## Genel Konular

- Oturumun niteliği
  - Bu kayıt kısa (yaklaşık 14 dakikalık) bir laboratuvar oturumudur. Anlatım, Zoom üzerinden paylaşılan bir laboratuvar sunusunun (XQuery konulu) slaytları üzerinden yapıldı.
  - Örnekler şirket veritabanının (`employee`, `department`, `works_on`, `dept_locations`) XML'e çevrilmiş hali olan `company.xml` dosyası üzerinde yürütüldü.
- XML nedir, neden var?
  - XML, veriyi saklamak ve taşımak için kullanılan metin tabanlı bir biçimdir. Veri Excel'de ya da PostgreSQL gibi bir veritabanında da tutulabilir, ama onları açmak için o yazılımın kurulu olması gerekir; XML ise düz metindir, not defteri gibi herhangi bir metin düzenleyiciyle açılabilir.
  - Veri, açılış ve kapanış etiketleri (tag) arasına yazılır: `<book> ... </book>`. Kapanış etiketi açılışla aynıdır, yalnız başında `/` vardır.
  - Etiketler iç içe geçebilir; bu yüzden XML ağaç (hiyerarşik) bir yapı oluşturur.
  - Web servisleri arasında ortak bir biçim olsun diye düşünülmüştür; günümüzde kullanımı azalmış, yerini büyük ölçüde JSON almıştır.
- XML'in yapı taşları
  - Kök eleman (root element): Bütün dosyayı saran en dış eleman (örneğin `bookstore`, `company`).
  - Eleman (element) ve çocuk (child) eleman: Kökün içindeki `book`, onun içindeki `title`, `author`, `year`, `price` gibi elemanlar.
  - Özellik (attribute): Açılış etiketinin içine yazılan ek bilgi (örneğin bir kitabın kategorisi). Aynı bilgi çocuk eleman olarak da yazılabilir; XML bu konuda esnektir.
  - Esneklik: İlişkisel tablodaki sabit sütunların aksine, bir kitapta tek yazar, başka bir kitapta 4-5 yazar elemanı olabilir.
- XQuery nedir? (ekrandan, 00:10:00)
  - W3C (World Wide Web Consortium) standardı olan bir sorgulama dilidir.
  - XML dosyaları içinde arama yapmak için geliştirilmiş yapısal bir dildir; `<book></book>`, `<fname></fname>` gibi etiketler üzerinde arama yapar.
  - "Veritabanı için SQL ne ise, XML için de XQuery o"; SQL ifadelerinin tamamı XQuery'de de gerçekleştirilebilir.
  - Web servislerinden bilgi çıkarmakta kullanışlıdır.
  - İlişkisel cebir ve ilişki (relation) kavramı yoktur; sorgu doğrudan yazılır.
- Sorguların yazılacağı araç
  - Sorgular, sitesinden indirilip kurulan BaseX programında yazılıp çalıştırılır. <!-- BELİRSİZ: altyazıda "Basics" geçiyor, büyük olasılıkla BaseX; hangi kurulum dosyası biçimlerinin önerildiği altyazıdan net değil -->
- FLWOR ifadeleri
  - XQuery sorguları beş anahtar kelimeyle kurulur: `for`, `let`, `where`, `order by`, `return`. Baş harflerinden "FLWOR" (okunuşu "flower") diye kısaltılır.
  - `for`: Bir yol ifadesinin döndürdüğü elemanları tek tek dolaşan döngü.
  - `let`: Değişken tanımlar (örneğin bütün dosyayı bir değişkene atamak).
  - `where`: Koşul ve birleştirme (join) koşulları.
  - `return`: Döndürülecek sonuç.
- XPath ve XQuery
  - XPath, XML ağacında yol tarifi yapan ifadedir (`doc("company.xml")/company/employee`); XQuery sorgularının içinde kullanılır.
  - Yol, dosyanın adından başlar; `/` ile kök elemana, oradan çocuk elemanlara inilir. Birden çok eşleşen eleman varsa hepsi gelir.
- Derste gösterilen örnekler
  - Bütün çalışanları listeleme (SQL'de `SELECT * FROM employee`).
  - Departman adlarını listeleme (yalnız `dname` döndürme).
  - Seattle'da oturan çalışanların adı ve doğum tarihi (`matches` fonksiyonu; ekrandan, 00:15:00).
  - İki tabloyu `where` içinde eşleyerek proje numarası (`pno`) bulma.
  - Bir departmanın bulunduğu şehirleri (`dlocation`) bulma.
  - Aynı tabloyu iki farklı değişkenle (SQL'deki `E1`, `E2` takma adları gibi) kullanma.

## Hocanın Özellikle Vurguladığı Kısımlar

- XQuery, SQL'in XML karşılığıdır
  - SQL'de yazılabilen her sorgu XQuery ile de yazılabilir; dersteki örnekler önce SQL hali, sonra XQuery hali verilerek anlatıldı.
- SQL'deki `LIKE '%...%'` karşılığı `matches` fonksiyonudur
  - `matches(address, 'Seattle')`, adres alanında "Seattle" geçen elemanları seçer.
- Değişkenlerin başına `$` konur
  - `for $x in ...`, `let $c := ...` gibi; anlatıcı bunun önemli olduğunu belirtti.
- Özelliğe (attribute) erişimde `@` kullanılır
  - Elemanlara `/ad` ile, özelliklere `/@ad` ile erişilir. Primary key alanları örnek dosyada özellik olarak verilmiştir.
- `data()` ile etiketsiz çıktı
  - `return` sonucu varsayılan olarak etiketleriyle (XML olarak) döner; `data(...)` içine alınınca yalnız değerler döner.
- Aynı tabloyu iki kez kullanırken hangi değişkenden okunduğuna dikkat
  - Ad, soyad gibi alanların `E1`'den mi `E2`'den mi döndürüleceği sorunun anlamını değiştirir.

## Kısa Tekrar Notları

- XML: açılış/kapanış etiketleri, iç içe yapı, düz metin; bir kök eleman her şeyi sarar.
- Eleman = etiket arasındaki veri; özellik = açılış etiketinin içindeki `ad="değer"`.
- XQuery: W3C standardı, XML için sorgu dili; ilişkisel cebir yok.
- FLWOR: `for`, `let`, `where`, `order by`, `return`.
- Yol: `doc("company.xml")/company/employee`; özellik: `/@ssn` biçiminde `@`.
- `matches(alan, 'metin')` = SQL `LIKE '%metin%'`.
- `$x/fname | $x/bdate`: iki alanı birlikte döndürür; `data(...)` etiketleri kaldırır.
- Join: iki ayrı `for` değişkeni, eşitlik koşulu `where` içinde.
- Aynı tabloya iki ayrı `for` değişkeni = SQL'deki takma ad (alias).

## Detaylı Açıklamalar

- **XML ve ağaç yapısı:** Anlatıcı önce XML'in neden var olduğunu konuştu. Veri bilimi, veri yapıları, veritabanları gibi alanlarda iş hep veriyle ilgilidir ve verinin bir biçimde saklanması gerekir. Excel ya da PostgreSQL gibi araçlar veriyi saklar, ama o veriyi açmak için ilgili yazılım gerekir. XML ise yalnızca metindir. Veri `<etiket>` ile açılır, `</etiket>` ile kapanır; aradaki metin o etiketin değeridir. Bir renk listesinde `colors` elemanı açılıp içinde `color` elemanları sıralanır; bir kitapçı örneğinde kök eleman `bookstore`'dur, içinde `book` elemanları, onların içinde `title`, `author`, `year`, `price` vardır. Açılış etiketine `category` gibi bir özellik de yazılabilir; aynı bilgi bir alt eleman olarak da tutulabilirdi. Bu esneklik, örneğin bir kitabın birden çok `author` elemanına sahip olabilmesini sağlar; ilişkisel tabloda bunun için ayrı bir tablo gerekirdi.

- **Şirket veritabanının XML hali:** Ders boyunca kullanılan `company.xml` dosyası, ilişkisel şirket veritabanının XML'e çevrilmiş halidir. Kök eleman `company`'dir. Her `employee` elemanı bir çalışanı temsil eder; tablodaki sütunlar (`fname`, `lname`, `address`, `bdate` vb.) alt eleman olarak yazılmıştır. Anlatıcıya göre örnek dosyada primary key alanları (örneğin `ssn`) özellik olarak verilmiştir. Tablo biçiminde olmayan veriler de XML'e çevrilebilir.

- **XQuery'nin temel mantığı:** XQuery sorgusunda önce XPath ile hangi elemanların dolaşılacağı söylenir: `doc("company.xml")` dosyayı açar, `/company` kök elemana, `/employee` onun altındaki bütün çalışan elemanlarına gider. `for $x in ...` bu elemanları sırayla `$x` değişkenine atar ve `return $x` her birini döndürür. Böylece SQL'deki `SELECT * FROM employee` sorgusunun karşılığı elde edilir; çıktı her çalışanın XML elemanıdır. Yalnız departman adları istendiğinde `department` elemanları dolaşılıp `return` kısmında yalnız `dname` döndürülür.

- **Koşul: `matches` ve `data()`** (ekrandan, 00:15:00): "Seattle'da oturan işçilerin adını ve doğum tarihini listeleyen sorgu" örneğinde SQL hali

  ```sql
  SELECT fname, bdate
  FROM employee
  WHERE address LIKE '%Seattle%';
  ```

  XQuery hali ise

  ```text
  for $x in doc("company.xml")/company/employee[matches(address,'Seattle')]
  return $x/fname | $x/bdate
  ```

  biçimindedir. Köşeli parantez içindeki `matches(address,'Seattle')` koşulu, adresinde "Seattle" geçen çalışanları süzer. Çıktı etiketli gelir: `<fname>Jon</fname>`, `<bdate>22-AUG-1964</bdate>`, `<fname>Ray</fname>`, `<bdate>16-AUG-1949</bdate>`. Etiketsiz liste istenirse `return data($x/fname | $x/bdate)` yazılır ve yalnız `Jon`, `22-AUG-1964`, `Ray`, `16-AUG-1949` değerleri döner. Anlatıcı bu çıktının alt alta yığıldığı için okunaklı olmadığını da belirtti.

- **Birleştirme (join):** SQL'de iki tablo `WHERE` içinde eşitlenerek birleştirilir. XQuery'de her tablo için ayrı bir `for` değişkeni tanımlanır, gerekli alanlar `let` ile değişkenlere alınabilir ve eşitlik koşulu `where` içinde yazılır. Proje numarası örneğinde çalışan ve çalışılan proje (`works_on`) elemanları ayrı değişkenlere atanıp çalışanın `ssn` değeri `works_on` içindeki `essn` değeriyle eşlendi, sonunda `pno` döndürüldü. Departman şehirleri örneğinde ise departman ile departman konumları eşlendi, departman adına göre süzüldü ve `dlocation` döndürüldü. <!-- BELİRSİZ: bu iki örneğin tam sorgu metni karelerde yok; değişken adları ve süzülen değerler altyazıdan net değil -->

- **Aynı tabloyu iki kez kullanma:** SQL'de `employee E1, employee E2` gibi takma adlarla yapılan işlem, XQuery'de aynı yola iki ayrı değişkenle `for` yazılarak yapılır. Örnekte önce bütün dosya `let` ile bir değişkene atandı, sonra bu değişken üzerinden çalışanlara iki ayrı değişkenle gidildi; koşul bir ada göre kuruldu ve istenen ad ile soyadın doğru değişkenden okunmasına dikkat edilmesi istendi. <!-- BELİRSİZ: sorunun tam metni ve koşuldaki ad altyazıdan net değil; kare yok -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
