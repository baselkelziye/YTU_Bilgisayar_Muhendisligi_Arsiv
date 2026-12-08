# Ders 11 Çalışma Özeti: XQuery ile XML Sorgulama (Lab)

## Genel Konular

- XQuery nedir?
  - XQuery, W3C (World Wide Web Consortium) standardı olan bir sorgulama dilidir (ekrandan, 00:05:00).
  - XML dosyaları içinde arama yapmak için geliştirilmiş yapısal bir dildir; `<book></book>`, `<fname></fname>` gibi tag'ler üzerinde arama yapar.
  - Veritabanı için SQL ne ise, XML için de XQuery odur. SQL ifadelerinin tamamı XQuery'de de gerçeklenebilir.
  - Web servislerinden bilgi çıkarımında çok daha kullanışlıdır.
  - Slaytta vurgulanan iki fark: XQuery'de ilişkisel cebir (relational algebra) ve ilişki (relation) kavramı yoktur.
- XML dosyasının yapısı
  - XML dosyası ağaç biçiminde hiyerarşik bir yapıdır. Her tag bir elementtir.
  - En tepedeki element kök elementtir (root element). Örneğin bookstore örneğinde `bookstore`, şirket veritabanında `company`.
  - İlişkisel modele benzetme: kök element veritabanının adı, onun altındaki elementler tablolar, en alttaki elementler de sütunlar gibi düşünülebilir.
  - Elementler arasında ebeveyn (parent) ve çocuk (child) ilişkisi vardır. Aynı seviyedeki elementler kardeştir (sibling).
- Attribute (öznitelik)
  - Bir tag'in içine ek bilgi olarak yazılan değerdir (ör. `<book category="...">`).
  - Aynı bilgi ayrı bir alt element olarak da yazılabilirdi; attribute olarak yazmak bir gösterim tercihidir.
  - Attribute'un birincil anahtar gibi bir kısıtı yoktur: aynı değer başka kayıtta tekrar kullanılabilir.
- Şirket (company) veritabanının XML hali
  - Kök element `company`, altında `employee`, `department`, `dept_locations`, `works_on`, `dependent`, `project` gibi elementler bulunur.
  - Örnek kayıt (ekrandan, 00:10:00): `<employee ssn="888665555">` içinde `fname`, `minit`, `lname`, `bdate`, `address`, `sex`, `salary`, `superssn`, `dno` alt elementleri vardır.
  - `employee` için `ssn`, `department` için `dnumber`, `dept_locations` için iki alan da, `works_on` için `essn` ve `pno` attribute olarak verilmiştir.
- Yol ifadeleri (XPath)
  - `doc("dosya.xml")/kök/eleman`: tek `/` ile hiyerarşi sırayla izlenir.
  - `//eleman`: çift `/` ile ara seviyeler yazılmadan o isimdeki bütün elemanlara doğrudan gidilir.
  - `@attribute`: attribute'a erişirken başına `@` konur.
  - `*`: bütün çocuklar anlamına gelir; `kök/*/eleman` torunlar içinden o isimdekileri bulur.
- FLWOR ifadeleri
  - XQuery'de sık kullanılan beş ifade: `for`, `let`, `where`, `order by`, `return` (baş harflerinden "FLWOR", "flower" diye okunur).
  - `for`: düğümleri tek tek gezen imleç gibidir. `let`: değişken tanımlar ve atar (`:=`). `where`: koşul. `order by`: sıralama. `return`: döndürülecek sonuç.
  - Değişken adlarının başına `$` konur. Yorum satırı `(: ... :)` biçimindedir (ekrandan, 00:20:00).
- BaseX programı
  - Lab'da sorgular BaseX (BaseXGUI) ile yazılıp çalıştırıldı. Editör penceresine sorgu yazılır, sonuç alt pencerede görünür.
  - XML dosyası ile sorgu dosyası aynı klasörde olmalıdır; aksi halde `doc("company.xml")` dosyayı bulamaz.
- SQL sorgularının XQuery karşılıkları (Örnek 1-7)
  - Tek tablolu sorgular: tüm çalışanlar, departman adları, adresinde Seattle geçen çalışanlar.
  - İki tablolu join: Franklin Wong'un çalıştığı projeler, Sales departmanının şehirleri (sıralı).
  - Üç tablolu join: Elizabeth adlı yakını olan çalışanın yöneticisinin adı soyadı.
  - INTERSECT içeren sorgu: hem OperatingSystems projesinde çalışan hem Software departmanında olanlar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Attribute'lar `@` ile belirtilir
  - Slaytta ayrıca "NOT: attribute'ler @ ile belirtilir" diye yazıyor (ekrandan, 00:25:00). `ssn`, `essn`, `pno`, `dnumber` gibi attribute alanlara `@` olmadan erişilemez; element alanlara (`fname`, `superssn`, `dno`) `@` konmaz.
- Uzun yolu bir değişkene atamak
  - `let $com := doc("company.xml")` ile dosya bir değişkene atanır; sonra her `for` satırında yalnız `$com//employee` yazılır.
- SQL'deki join, XQuery'de birden çok `for` ve `where` eşitliği ile yapılır
  - Her tablo (element türü) için ayrı bir `for`, eşleşecek alanlar `let` ile değişkene alınır, eşleme `where` içinde yazılır.
  - INTERSECT de ayrı bir işlemle değil, bütün koşulların aynı `where` içinde `and` ile bağlanmasıyla elde edilir.
- Döndürülecek değeri önceden `let` ile hazırlamak
  - `return $wo/@pno` gibi uzun yazmak yerine değer `let` ile değişkene atanırsa `return $dloc` gibi kısa yazılabilir.

## Kısa Tekrar Notları

- XQuery: XML için sorgu dili; SQL ne ise XML için XQuery odur.
- XML ağacı: kök element, element, parent/child, sibling, attribute.
- `/` sırayla iner, `//` doğrudan bulur, `@` attribute, `*` bütün çocuklar.
- FLWOR: `for`, `let`, `where`, `order by`, `return`.
- Değişken `$ad`, atama `:=`, yorum `(: ... :)`.
- `matches(alan, "metin")`: alanın içinde metin geçen kayıtları seçer (SQL'deki `LIKE '%...%'` karşılığı).
- `data(...)`: sonucu tag'siz, yalnız veri olarak döndürür.
- Join: birden çok `for` + `where` eşitlikleri. Sıralama: `order by`.
- `return $sad | $ssoyad`: iki değeri birlikte döndürür.

## Detaylı Açıklamalar

- XQuery ve XML ağacı
  - Şimdiye kadar ilişkisel veritabanında tablolar ve kayıtlar SQL ile oluşturulup sorgulandı. XML tipinde dosyalarda ise veriyi çekmek, listelemek ve koşullu sorgulamak için XQuery kullanılır.
  - XML dosyası bir ağaçtır. Bookstore örneğinde `bookstore` kök element, `book` onun çocuğu, `title`, `author` gibi alanlar da `book`'un çocuklarıdır; bu alanlar aynı seviyede olduğu için kardeştir. `book` tag'inin içine yazılan `category` ise attribute'tur.
  - Şirket veritabanının XML halinde her çalışan bir `employee` elementidir; `ssn` attribute olarak tag'in içinde, diğer sütunlar alt element olarak verilmiştir (ekrandan, 00:10:00). `department` için `dnumber` da attribute'tur. Bu tercih belki birincil anahtarları öne çıkarmak içindir, ama attribute tekillik kısıtı getirmez.
- Yol ifadeleri
  - `doc("company.xml")/company/employee` önce kök `company`'ye, sonra `employee` elementlerine iner. BaseX'te çalıştırıldığında bütün `employee` düğümleri tek tek listelenir. `.../employee/fname` yazılırsa yalnız `fname` elementleri gelir.
  - Çift slash ile ara seviyeler atlanabilir; aynı sonuç `doc("company.xml")//employee` ile de alınır.
  <!-- BELİRSİZ: Yol ifadeleri slaytı (catalog.xml örneği: `/`, `//`, `@`, `*` kullanımı) karelerde yok; sözdizimi anlatımdan aktarıldı. -->
- Örnek 2 (ekrandan, 00:20:00): `SELECT dname FROM department;` sorgusunun karşılığı:

  ```xquery
  for $x in doc("company.xml")/company/department
    return $x/dname
  ```

  - `$x` her adımda bir `department` düğümünü tutar; içinde ad, numara, yönetici SSN'i gibi bütün bilgiler vardır. `return $x/dname` yalnız ad elementlerini döndürür.
- Örnek 4 (ekrandan, 00:25:00): Franklin Wong'un çalıştığı projelerin numaraları. SQL'de `employee` ve `works_on` SSN üzerinden birleştirilir. XQuery'de `$com//employee` üzerinde `$ad`, `$soyad`, `$tc` (`@ssn`), `$com//works_on` üzerinde `$etc` (`@essn`) değişkenleri tanımlanır; `where $ad = 'Franklin' and $soyad = 'Wong' and $tc = $etc` koşulu ile `return $wo/@pno` döndürülür.
- Örnek 5 (ekrandan, 00:30:00): Sales departmanının ofis şehirleri, alfabetik sırayla. `department` ve `dept_locations` elementleri `dnumber` attribute'ları üzerinden eşlenir, `order by $dloc` ile sıralanır.
- Örnek 6 (ekrandan, 00:35:00): SQL'de `employee` iki kez kullanılır (çalışan ve yöneticisi için). XQuery'de de `employee` üzerinde iki ayrı `for` (`$emp` ve `$sup`) ve bir `dependent` döngüsü vardır; `$emp/superssn` değeri `$sup/@ssn` ile eşlenir.
- Örnek 7 (ekrandan, 00:40:00): SQL'deki `INTERSECT` yerine `project`, `works_on`, `employee`, `department` üzerinde dört `for` açılır ve bütün eşlemeler tek `where` içinde `and` ile birleştirilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
