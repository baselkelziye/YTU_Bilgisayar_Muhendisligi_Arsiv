# Ders 11 Genişletilmiş Notu: XQuery ile XML Sorgulama (Lab)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. XQuery Nedir?
- 2. XML Dosyasının Yapısı
- 3. Şirket Veritabanının XML Hali
- 4. Yol İfadeleri ile Elemanlara Erişim
- 5. FLWOR İfadeleri
- 6. BaseX Programı
- 7. Tek Tablolu Sorgular
- 8. Birden Çok Tablo ile Sorgular (Join)
- 9. INTERSECT Sorgusunun XQuery Karşılığı
- Örnek Sorular

## 1. XQuery Nedir?

Bu lab oturumu, dönem boyunca kullanılan şirket (company) veritabanıyla yapılan son uygulamadır ve konusu XQuery'dir. Amaç, ileride XML verisiyle çalışmak gerektiğinde böyle bir dilin varlığını bilmek ve temel sözdizimini tanımaktır.

Şimdiye kadar veriler ilişkisel bir veritabanında, tablolar ve kayıtlar halinde tutuldu. Tabloları oluşturmak, kayıt eklemek, kayıtları çekmek ve listelemek için hep bir sorgulama dili kullanıldı: SQL. XQuery'nin XML dosyaları için gördüğü iş de aynıdır. Veritabanında SQL ne ise, XML tipindeki dosyalar için de XQuery odur: XML dosyası içindeki verileri çekmek, listelemek ve koşullu sorgulamak için kullanılır.

Slaytta XQuery'nin özellikleri şöyle sıralanır (ekrandan, 00:05:00):

- W3C (World Wide Web Consortium) standardıdır.
- Bir sorgulama dilidir (Q.L.).
- XML dosyaları içinde arama yapabilmek için geliştirilmiş yapısal bir dildir.
- `<book></book>`, `<fname></fname>` gibi tag'ler üzerinde arama yapar.
- Veritabanı için SQL ne ise, XML için de XQuery odur.
- SQL ifadelerinin tamamı XQuery'de de gerçeklenebilir.
- Web servislerinden bilgi çıkarımında çok daha kullanışlıdır.
- İlişkisel cebir (relational algebra) yoktur.
- İlişki (relation) yoktur.

## 2. XML Dosyasının Yapısı

XML dosyasını bir ağaç yapısı gibi düşünmek gerekir. Dosyada tag'ler, yani elementler vardır; her birinin altında çocukları bulunur ve bunlar eleman eleman listelenir.

Derste önce bir kitapçı (`bookstore`) örneği gösterilir. Benzetme şöyledir: `bookstore` veritabanının adı gibidir, altındaki `book` elementleri tablo gibi, `book`'un altındaki `title`, `author` gibi elementler de tablonun sütunları gibi düşünülebilir. Farkı, bunların bir hiyerarşi içinde yazılmasıdır.

Bu hiyerarşide bazı adlar kullanılır:

- **Kök element (root element):** En tepedeki element. Örnekte `bookstore`.
- **Element:** Her bir tag. Kökün altındaki her şey elementtir.
- **Parent ve child:** `book`, altındaki `title` için ebeveyndir (parent); `title` ise `book`'un çocuğudur (child).
- **Sibling:** Aynı seviyedeki elementler (ör. aynı `book` içindeki `title` ve `author`) kardeştir.
- **Attribute:** Bir tag'in içine ek bilgi olarak yazılan değer. Örnekte `book` tag'inin içine `category` attribute olarak yazılmıştır. Aynı bilgi `book`'un altında ayrı bir `category` elementi olarak da yazılabilirdi; ama attribute olarak tanımlanıp değeri tag'in içinde verilmiştir.

<!-- BELİRSİZ: bookstore örneğinin slaytı karelerde yok; element adları (bookstore, book, title, author, category) anlatımdan alındı. -->

## 3. Şirket Veritabanının XML Hali

Dönem boyunca kullanılan şirket veritabanının XML hali `company.xml` dosyasındadır. Kök element `company`'dir. Onun altında, tablolara karşılık gelen `employee`, `department`, `dept_locations`, `works_on`, `dependent`, `project` gibi elementler vardır. Her `employee` tag'inin içinde, tablonun sütun adlarıyla alt elementler bulunur. Dosyanın başı şöyledir (ekrandan, 00:10:00):

```xml
<company>
    <employee ssn="888665555">
        <fname>James</fname>
        <minit>E</minit>
        <lname>Borg</lname>
        <bdate>10-NOV-27</bdate>
        <address>450 Stone, Houston, TX</address>
        <sex>M</sex>
        <salary>55000</salary>
        <superssn>null</superssn>
        <dno>1</dno>
    </employee>
    <employee ssn="333445555">
        <fname>Franklin</fname>
        <minit>T</minit>
        <lname>Wong</lname>
        <bdate>08-DEC-45</bdate>
        <address>638 Voss, Houston, TX</address>
        <sex>M</sex>
        <salary>40000</salary>
        <superssn>888665555</superssn>
        <dno>5</dno>
    </employee>
    ...
```

Burada `ssn` bir alt element olarak da yazılabilecekken, `employee` tag'inin içine attribute olarak konmuştur. `department` elementinde de `dnumber` attribute olarak verilmiştir. `dept_locations`'ın iki alanı da attribute'tur. Bunlar ilişkisel modelde birincil anahtar (ya da anahtarın parçası) olan alanlardır; belki bu yüzden öne çıkarılmak için attribute yapılmışlardır.

Yine de attribute'un birincil anahtar gibi bir anlamı yoktur. Bir kayıtta `dnumber` değeri 5 verildi diye başka bir kayıtta 5 verilemez gibi bir kısıt oluşmaz.

## 4. Yol İfadeleri ile Elemanlara Erişim

XML dosyasında bir elemana ulaşmak için önce dosya belirtilir, sonra gidilecek elemanın yolu yazılır. Bu yol ifadeleri XPath'te tanımlıdır ve XQuery içinde aynen kullanılır.

- **Tek slash (`/`):** Dosya adından sonra tek slash konursa hiyerarşi sıra sıra izlenir. Şirket örneğinde `employee` elemanlarına gitmek için önce kök `company`, sonra `employee` yazılır: `doc("company.xml")/company/employee`.
- **Çift slash (`//`):** Hiyerarşiyi sırayla izlemek istenmezse çift slash atılır; yazılan isimdeki elemanlar nerede olursa olsun doğrudan bulunur. Derste gösterilen örnekte `product`, hiyerarşide `catalog`'dan sonra gelir, ama `//product` yazınca doğrudan `product` elemanlarına gidilir.
- **Attribute (`@`):** Attribute olmayan bir elemana adı doğrudan yazılarak erişilir; attribute'a erişirken başına `@` konur.
- **Yıldız (`*`):** Bütün çocuklar anlamına gelir. Kök elementten sonra `*` ve ardından bir eleman adı yazılırsa (`catalog/*/number` gibi), kökün bütün çocuklarına bakılır ve onların altındaki o isimdeki elemanlar, yani kökün torunları içindeki `number` elemanları bulunur.

<!-- BELİRSİZ: Yol ifadeleri slaytı (catalog örneği) karelerde yok; sözdizimi anlatımdan aktarıldı, slayttaki tam ifadeler doğrulanamadı. -->

BaseX'te bu ifadelerin denendiği anlatılır. `doc("company.xml")/company/employee` çalıştırılınca sonuç penceresinde bütün `employee` kayıtları tag'leriyle tek tek listelenir. Yolun sonuna `/fname` eklenirse yalnız `fname` elemanları gelir. Aynı sonuç sıra sıra inmek yerine çift slash ile, doğrudan istenen elemanın adı yazılarak da alınır.

## 5. FLWOR İfadeleri

XQuery'de veriyi listelemek, değişken tanımlamak ve koşul koymak için sıkça kullanılan beş ifade vardır. Baş harflerinden (F, L, W, O, R) "FLWOR" diye kısaltılır ve "flower" gibi okunur:

- **`for`:** Bilinen döngü mantığıyla düğümleri tek tek okur.
- **`let`:** Değişken tanımlar ve değer atar (`:=`).
- **`where`:** Koşul belirtir; SQL'deki `WHERE` ile aynı mantıktadır.
- **`order by`:** Sonuçları sıralar.
- **`return`:** Döndürülecek sonucu belirtir.

`for` ile tanımlanan değişken, klasik bir döngüdeki imleç gibidir. İmleç verilen yoldaki düğümleri sıra sıra tarar, her tur bitince bir sonrakine geçer. Değişken adlarının başına `$` işareti konur.

Yorum satırı yazmak için iki "gülen surat" arasına yazılır (ekrandan, 00:20:00):

```xquery
(: Comment :)
```

## 6. BaseX Programı

Lab'da XQuery sorguları BaseX ile yazılıp çalıştırılır. Program, sitesinden doğrudan çalışabilir halde (jar ve çalıştırılabilir dosya olarak) indirilebilir. Açılan arayüzde (ekrandan, 00:15:00):

- Bir editör penceresi vardır; sorgular buraya yazılır.
- Altta sonuç (Result) penceresi vardır; çıktılar burada görünür.
- Yeşil çalıştırma düğmesiyle sorgu çalıştırılır. Yeni sorgu dosyası açılabilir, dosya kaydedilebilir, sekme sayısı artırılabilir.

Dikkat edilecek nokta: `company.xml` dosyası ile sorgu dosyalarının kaydedildiği yer aynı olmalıdır. Derste ikisi de aynı klasördedir; bu sayede sorguda yalnız `doc("company.xml")` yazmak yeterli olur. Sorgu dosyasının nereye kaydedileceği arayüzden görülebilir.

## 7. Tek Tablolu Sorgular

### 7.1 Örnek 1: Bütün çalışanlar

İstenen, bütün çalışanların bilgilerini XPath ve XQuery ile listelemektir. SQL'de bunun karşılığı:

```sql
SELECT * FROM employee;
```

XQuery'de yol ifadesi (XPath kısmı) `employee` elemanlarını gösterir, `for` ile bu elemanlar tek tek okunur ve `return` ile okunan değer ekrana yazdırılır. Anlatılan yapı şöyledir:

```xquery
for $x in doc("company.xml")/company/employee
  return $x
```

<!-- BELİRSİZ: Örnek 1'in slaytı karelerde yok; sorgu, anlatılan yapıdan (for, $x, return) kuruldu. -->

Çalıştırılınca `employee` kayıtları, yani o düğümler ve altlarındaki bütün elemanlar ekrana döner.

### 7.2 Örnek 2: Departman adları

İstenen, şirketteki departmanların adlarıdır. SQL'de `department` tablosuna gidip yalnız adı seçeriz. XQuery'de aynı yol izlenir (ekrandan, 00:20:00):

```sql
SELECT dname FROM department;
```

```xquery
for $x in doc("company.xml")/company/department
  return $x/dname
```

Burada `$x` her turda bir `department` düğümünü tutar. Bu düğümün içinde departmanın adı, numarası, yöneticisinin SSN'i gibi bütün bilgiler vardır. Ama yalnız ad istendiği için `return $x/dname` ile yalnız `dname` elemanları döndürülür.

### 7.3 Örnek 3: Seattle'da oturan çalışanlar

İstenen, Seattle'da oturan çalışanların adı ve doğum tarihidir. SQL'de adres sütununda cadde, numara, şehir ve eyalet bilgileri bir arada durduğu için `LIKE` ile yüzde işaretleri arasında `'%Seattle%'` yazılır; böylece içinde Seattle geçen kayıtlar bulunur.

XQuery'de yine `for` ile `employee` düğümleri okunur. Koşul için XQuery'ye özgü, içinde tanımlı bir fonksiyon olan `matches` kullanılır: `address` elemanında Seattle geçen düğümler seçilir. Sonunda bu düğümlerin `fname` ve `bdate` elemanları döndürülür. Derste bu sorgu iki kayıt döndürür.

<!-- BELİRSİZ: Örnek 3'ün slaytı karelerde yok; sorgunun tam metni (matches kullanımı ve return ifadesi) doğrulanamadı. -->

Ek olarak şu gösterilir: sonuçlar normalde tag'leriyle birlikte gelir. Tag'ler istenmeyip yalnız veri isteniyorsa `return` kısmı parantez içine alınıp başına `data` yazılır; o zaman yalnız veriler yazdırılır.

> **Ek bilgi (derste anlatılmadı):** Büyük olasılıkla slayttaki sorgu `where matches($x/address, "Seattle")` biçimindedir. `matches(metin, desen)` ikinci argümanı düzenli ifade olarak yorumlar; desen metnin herhangi bir yerinde geçiyorsa doğru döner. `data(...)` ise düğümlerin tipli değerini (atomize edilmiş içeriğini) verir, bu yüzden tag'ler çıktıda görünmez.

## 8. Birden Çok Tablo ile Sorgular (Join)

### 8.1 Örnek 4: Franklin Wong'un projeleri

İstenen, adı Franklin Wong olan çalışanın çalıştığı projelerin numaralarıdır (ekrandan, 00:25:00). SQL'de `employee` ve `works_on` tabloları SSN üzerinden eşlenir ve ad koşulu yazılır:

```sql
SELECT pno FROM employee, works_on
WHERE fname = 'Franklin' AND lname = 'Wong' AND essn = ssn;
```

XQuery'de iki tablo olduğu için iki `for` kullanılır:

```xquery
let $com := doc("company.xml")
for $emp in $com//employee
    let $ad := $emp/fname
    let $soyad := $emp/lname
    let $tc := $emp/@ssn
for $wo in $com//works_on
    let $etc := $wo/@essn
where
    $ad = 'Franklin' and $soyad = 'Wong' and $tc = $etc
return $wo/@pno
```

Sorgu adım adım şöyle kurulur:

- Önceki örneklerde her `for` satırında dosya yolu uzun uzun yazılıyordu. Bunun yerine dosya `let $com := doc("company.xml")` ile bir değişkene atanır. Bundan sonra yalnız değişkenin adı ve çift slash ile gidilecek tag yazılır (`$com//employee`).
- İlk `for` ile `employee` düğümleri tek tek okunur. Her düğümden ad `$ad`'a, soyad `$soyad`'a, kimlik numarası (SSN) `$tc`'ye atanır. `ssn` attribute olduğu için `@ssn` yazılır.
- İkinci `for` ile `works_on` düğümleri okunur ve oradaki `essn` (yine attribute, `@essn`) `$etc`'ye atanır.
- `where` kısmında koşullar yazılır: ad Franklin, soyad Wong ve iki SSN eşit olmalıdır. SQL'deki join burada bu eşitlikle yapılır.
- Son olarak bu koşulu sağlayan `works_on` düğümünden proje numarası istenir; `pno` da attribute olduğu için `return $wo/@pno` yazılır.

> **Hocanın vurgusu:** Attribute'lar `@` ile belirtilir. Slaytta da "NOT: attribute'ler @ ile belirtilir" notu vardır (ekrandan, 00:25:00).

### 8.2 Örnek 5: Sales departmanının şehirleri

İstenen, şirketin satış departmanının ("Sales") hangi şehirlerde ofisi olduğunu bulan ve şehirleri alfabetik sıralayan sorgudur (ekrandan, 00:30:00). SQL'de `department` ile `dept_locations` departman numarası üzerinden eşlenir:

```sql
SELECT dlocation FROM department d, dept_locations dl
WHERE dname = 'Sales' AND d.dnumber=dl.dnumber;
```

```xquery
let $com := doc("company.xml")
for $dep in $com//department
    let $disim := $dep/dname
    let $dn1 := $dep/@dnumber
for $loc in $com//dept_locations
    let $dn2 := $loc/@dnumber
    let $dloc := $loc/@dlocation
where
    $disim = 'Sales' and $dn1 = $dn2
order by $dloc
return $dloc
```

Açıklama:

- `department` düğümlerinden departman adı alınır, çünkü `where` içinde adın Sales olduğu yazılacaktır. Departman numarası da alınır (`$dn1`), çünkü eşleme bunun üzerinden yapılacaktır.
- `dept_locations` düğümlerinden de departman numarası (`$dn2`) alınır.
- Bu örnekte döndürülecek değer de önceden bir değişkene atanır: `$dloc`. Önceki örnekte `return $wo/@pno` uzun uzun yazılmıştı; değer `let` ile değişkene alınırsa `return` kısmına yalnız değişkenin adı yazılabilir.
- `where` içinde ad Sales'e, iki departman numarası birbirine eşitlenir.
- Alfabetik sıralama `order by $dloc` ile yapılır; sonuç şehir adlarına göre sıralı listelenir.

### 8.3 Örnek 6: Elizabeth adlı yakını olan çalışanın yöneticisi

Bu örnekte tablo sayısı üçe çıkar (ekrandan, 00:35:00). İstenen, 'Elizabeth' adında yakını (dependent) olan çalışanın yöneticisinin (supervisor) adı ve soyadıdır.

SQL çözümünde `employee` tablosu iki kez kullanılır. `dependent` tablosundan `essn` ile çalışanın kaydına (`e1`) gidilir. Ama yöneticinin adına ulaşmak için o çalışanın `superssn` değerini alıp tekrar `employee` tablosunda (`e2`) bu numaraya sahip kaydı bulmak gerekir. Yönetici de sonuçta bir çalışandır, bilgileri aynı tablodadır.

```sql
SELECT e2.fname, e2.lname FROM employee e1, employee e2, dependent d
WHERE d.dependent_name = 'Elizabeth' AND d.essn = e1.ssn AND e1.superssn =e2.ssn;
```

XQuery'de de üç tablodan veri alınır, `employee` için iki ayrı `for` açılır:

```xquery
let $com := doc("company.xml")
for $emp in $com//employee
    let $etc := $emp/@ssn
    let $e_stc := $emp/superssn
for $dep in $com//dependent
    let $disim := $dep/dependent_name
    let $d_tc := $dep/essn
for $sup in $com//employee
    let $stc := $sup/@ssn
    let $sad := $sup/fname
    let $ssoyad := $sup/lname
where
    $disim = 'Elizabeth' and $d_tc = $etc and $e_stc = $stc
return $sad | $ssoyad
```

Adımlar:

- Birinci `employee` döngüsünden (`$emp`) çalışanın SSN'i (`$etc`) ve yöneticisinin SSN'i (`$e_stc`) alınır. `superssn` bir alt element olduğu için önüne `@` konmaz.
- `dependent` döngüsünden yakının adı (`$disim`) ve bağlı olduğu çalışanın SSN'i (`$d_tc`) alınır.
- İkinci `employee` döngüsünden (`$sup`) SSN (`$stc`) alınır, çünkü birinci çalışanın `superssn`'i bununla eşlenecektir. Sonuçta istenen ad ve soyad da `$sad` ve `$ssoyad` değişkenlerine alınır.
- `where` içinde üç koşul vardır: yakının adı Elizabeth, yakının bağlı olduğu SSN birinci çalışanın SSN'ine eşit, birinci çalışanın yönetici SSN'i ikinci çalışanın SSN'ine eşit.
- `return $sad | $ssoyad` ile yöneticinin adı ve soyadı döndürülür.

> **Ek bilgi (derste anlatılmadı):** XPath/XQuery'de `|` işareti `union` işlecidir; iki düğüm kümesini birleştirip belge sırasıyla tek bir dizi olarak döndürür. Bu yüzden `return $sad | $ssoyad` hem `fname` hem `lname` elemanını verir.

## 9. INTERSECT Sorgusunun XQuery Karşılığı

### 9.1 Örnek 7: OperatingSystems projesinde ve Software departmanında çalışanlar

Son örnek, önceki derslerde görülen kesişim (INTERSECT) sorgusudur (ekrandan, 00:40:00). İstenen, "OperatingSystems" isimli projede çalışanların ve "Software" departmanında çalışanların ad, soyad bilgileridir. SQL'de iki ayrı sorgu yazılıp kesiştirilir; bir kişi sonuçta yer almak için hem birinci hem ikinci sorgunun sonucunda bulunmalıdır:

```sql
SELECT fname, lname
FROM employee e, project p, works_on wo
WHERE pname = 'OperatingSystems'
AND p.pnumber = wo.pno AND wo.essn = e.ssn

INTERSECT

SELECT fname, lname
FROM employee e, department d
WHERE dname = 'Software' AND e.dno = d.dnumber;
```

XQuery'de ayrı bir kesişim işlemi yazılmaz. Hangi tablolardan hangi veriler gerekiyorsa hepsi sırayla çekilir ve bütün eşlemeler tek bir `where` içinde yapılır:

```xquery
let $com := doc("company.xml")
for $proje in $com//project
    let $pro_no := $proje/@pnumber
    let $pro_isim := $proje/pname
for $wo in $com//works_on
    let $wo_pno := $wo/@pno
    let $wo_tc := $wo/@essn
for $emp in $com//employee
    let $tc := $emp/@ssn
    let $ad := $emp/fname
    let $soyad := $emp/lname
    let $e_dno := $emp/dno
for $dep in $com//department
    let $d_no := $dep/@dnumber
    let $d_isim := $dep/dname
where
    $pro_isim = 'OperatingSystems' and
    $pro_no = $wo_pno and
    $tc = $wo_tc and
    $d_isim = 'Software' and
    $d_no = $e_dno
return $ad | $soyad
```

Adımlar:

- Birinci sorgu için: proje adı (`$pro_isim`) koşulda kullanılacağı için, proje numarası (`$pro_no`) ise `works_on`'a geçmek için alınır. `works_on`'dan proje numarası (`$wo_pno`) ve çalışan SSN'i (`$wo_tc`) alınır; ikisi de attribute olduğu için `@` ile yazılır. `employee`'den SSN (`$tc`) `works_on` ile eşlemek için, ad ve soyad da listelemek için alınır.
- İkinci sorgu için: bir departmanda çalışanları bulmak için `employee` ile `department` departman numarası üzerinden eşlenir. Bu yüzden `employee`'den `dno` (`$e_dno`), `department`'tan da ad (`$d_isim`, Software ile karşılaştırılacak) ve numara (`$d_no`) alınır.
- `where` içinde iki sorgunun bütün koşulları `and` ile bağlanır: proje adı OperatingSystems, departman adı Software; proje numaraları, SSN'ler ve departman numaraları eşit.
- `return $ad | $soyad` ile ad ve soyad döndürülür.

> **Ders sonrası not:** Bu XQuery, iki koşulu aynı `employee` düğümü üzerinde aradığı için "hem OperatingSystems projesinde çalışan hem de Software departmanında olan çalışanlar"ı verir. SQL'deki `INTERSECT` ise ad-soyad çiftleri üzerinden kesişim alır; büyük olasılıkla aynı ad-soyada sahip iki farklı çalışan yoksa iki sonuç aynıdır.

XQuery'de temel sorgulama bu şekildedir; daha ayrıntılı kullanım ihtiyaç duyuldukça araştırılarak öğrenilebilir.

## Örnek Sorular

Aşağıdaki sorular lab slaytlarındaki örneklerdir. Çözümler derste slaytta gösterildi.

**Soru 1** (derste sözlü, 00:17:40): Tüm çalışanların bilgilerini XPath ve XQuery ile listeleyiniz.

> **Çözüm:** `SELECT * FROM employee;` sorgusunun karşılığı `for $x in doc("company.xml")/company/employee return $x` biçimindedir; yalnız XPath ile `doc("company.xml")/company/employee` da aynı düğümleri verir. <!-- BELİRSİZ: slayt metni karelerde yok. -->

**Soru 2** (ekrandan, 00:20:00): Şirkette olan departmanların isimlerini bulan XQuery sorgusunu yazınız.

> **Çözüm:** `for $x in doc("company.xml")/company/department return $x/dname` (Bölüm 7.2).

**Soru 3** (derste sözlü, 00:21:04): Seattle'da oturan çalışanların adını ve doğum tarihini listeleyen sorguyu yazınız.

> **Çözüm:** `employee` düğümleri `for` ile okunur, `matches` ile `address` içinde Seattle geçenler seçilir, `fname` ve `bdate` döndürülür; tag'siz çıktı için `data(...)` kullanılır (Bölüm 7.3). <!-- BELİRSİZ: slayt metni karelerde yok, sorgunun tam hali doğrulanamadı. -->

**Soru 4** (ekrandan, 00:25:00): İsmi 'Franklin Wong' olan çalışanın çalıştığı projelerin numaralarını listeleyen XQuery sorgusunu yazınız.

> **Çözüm:** Bölüm 8.1'deki sorgu; `employee` ve `works_on` için iki `for`, `where $ad = 'Franklin' and $soyad = 'Wong' and $tc = $etc`, `return $wo/@pno`.

**Soru 5** (ekrandan, 00:30:00): Şirketin satış departmanının ("Sales") hangi şehir(ler)de ofisi olduğunu bulan XQuery sorgusunu yazınız. Şehirleri alfabetik olarak sıralayın.

> **Çözüm:** Bölüm 8.2'deki sorgu; `where $disim = 'Sales' and $dn1 = $dn2`, `order by $dloc`, `return $dloc`.

**Soru 6** (ekrandan, 00:35:00): 'Elizabeth' isminde akrabası olan çalışanın yöneticisinin (supervisor) adını ve soyadını bulan XQuery sorgusunu yazınız.

> **Çözüm:** Bölüm 8.3'teki sorgu; iki `employee` ve bir `dependent` döngüsü, `where $disim = 'Elizabeth' and $d_tc = $etc and $e_stc = $stc`, `return $sad | $ssoyad`.

**Soru 7** (ekrandan, 00:40:00): «OperatingSystems» isimli projede çalışanların ve «Software» departmanında çalışanların ad, soyad bilgilerini bulan XQuery sorgusunu yazınız.

> **Çözüm:** Bölüm 9.1'deki sorgu; `project`, `works_on`, `employee`, `department` için dört `for` ve bütün eşlemelerin tek `where` içinde `and` ile birleştirilmesi, `return $ad | $soyad`.

## Dersin Toparlaması

Bu lab oturumunda XML verisini sorgulamak için kullanılan XQuery dili tanıtıldı. XML dosyasının ağaç yapısı (kök element, element, parent/child, sibling, attribute) ve şirket veritabanının XML hali incelendi. Yol ifadelerinde `/` ile sıra sıra inmek, `//` ile doğrudan elemana gitmek, `@` ile attribute'a erişmek ve `*` ile bütün çocukları seçmek gösterildi. Ardından FLWOR ifadeleri (`for`, `let`, `where`, `order by`, `return`) BaseX üzerinde, dönem boyunca SQL ile yazılmış sorguların XQuery karşılıkları üzerinden uygulandı.

Örneklerden çıkan genel kalıp şudur: SQL'deki her tablo için bir `for` açılır, gereken alanlar `let` ile değişkenlere alınır, join ve seçim koşulları `where` içinde `and` ile yazılır, sıralama `order by` ile yapılır ve istenen değer `return` ile döndürülür. SQL'deki `INTERSECT` bile ayrı bir işlem gerektirmeden bütün koşulların tek `where` içinde birleştirilmesiyle elde edilir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
