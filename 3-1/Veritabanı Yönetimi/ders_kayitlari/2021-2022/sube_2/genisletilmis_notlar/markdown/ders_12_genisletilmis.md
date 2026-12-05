# Ders 12 Genişletilmiş Notu: XML ve XQuery'ye Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Çerçevesi
- 2. XML: Veriyi Düz Metinde Saklamak
- 3. XQuery Nedir?
- 4. Sorgu Aracı ve FLWOR İfadeleri
- 5. XPath ile İlk Sorgular
- 6. Koşullu Sorgu: matches ve data()
- 7. Birden Fazla Tablo: Değişkenler ve Birleştirme
- 8. Aynı Tabloyu İki Kez Kullanmak
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Çerçevesi

Bu kayıt, yaklaşık 14 dakika süren kısa bir laboratuvar oturumudur. Anlatım Zoom üzerinden, XQuery konulu bir laboratuvar sunusunun slaytları paylaşılarak yapıldı. Oturumun amacı XML dosyaları üzerinde sorgu yazmayı tanıtmaktır. Anlatıcının deyişiyle XQuery, SQL gibi bir sorgulama dili değildir ama XML dosyaları üzerinde benzer sorgulama işlemleri yapmayı sağlar; bu yüzden önce XML'in ne olduğunu görmek gerekir.

Örneklerin hepsi, önceki laboratuvarlarda kullanılan şirket veritabanının (`employee`, `department`, `works_on`, `dept_locations` tabloları) XML'e çevrilmiş hali olan `company.xml` dosyası üzerinde yürütüldü.

## 2. XML: Veriyi Düz Metinde Saklamak

### 2.1 Neden XML?

Veritabanı, veri yapıları, veri bilimi gibi alanlarda iş hep veriyle ilgilidir. Elimizdeki veri programlamadaki nesneler gibi olabilir, SQL tabloları biçiminde olabilir; bazı özellikleri olabilir, olmayabilir. Bu veriyi bir biçimde saklamak gerekir.

Veri Excel'de tutulabilir, ama Excel yoksa o dosya açılamaz. PostgreSQL gibi bir veritabanında saklanabilir, ama bunun için de PostgreSQL kurulu olmalıdır. XML ise yalnızca metindir; not defteri gibi metin açabilen her araçla açılabilir. XML'in çıkış nedeni budur: veriyi herkesin okuyabileceği ortak bir biçimde saklamak.

Anlatıcı XML'in özellikle web servislerinde, herkes aynı biçimi kullanırsa sistemler arasında kolay geçiş olsun diye düşünüldüğünü, ama günümüzde kullanımının azaldığını ve bu iş için artık daha çok JSON kullanıldığını söyledi.

### 2.2 Etiketler ve İç İçe Yapı

XML'de veri bir etiketle açılır ve kapanır. Açılış etiketi küçüktür-büyüktür işaretleri arasına adını yazarak (`<colors>`), kapanış etiketi aynı adın başına `/` koyarak (`</colors>`) yazılır. Aradaki içerik o etiketin değeridir.

Etiketler iç içe geçebilir. Anlatıcının ilk örneğinde bir `colors` elemanı açılıyor, içinde `color` elemanları (birinci renk açılıp kapanıyor ve değeri yazılıyor, ikinci renk açılıp kapanıyor ve değeri yazılıyor) sıralanıyor, sonra `colors` kapanıyordu. Başka bir örnekte bütün dosya bir "job" elemanıyla başlayıp bitiyor, içinde "production" gibi elemanlar ve onların da içinde başka elemanlar bulunuyordu. Bu iç içe yapı bir ağaç (graf) yapısı gibi düşünülebilir; tablo gibi de düşünülebilir.

### 2.3 Kitapçı Örneği: Kök, Eleman, Özellik

Slayttaki ana örnek bir kitapçıdır. Bütün içerik `bookstore` elemanı içindedir; içinde `book` elemanları, her kitabın içinde de `title`, `author`, `year`, `price` gibi elemanlar vardır. <!-- BELİRSİZ: kitapçı örneğinin tam XML metni karelerde yok; eleman adları altyazıdan alındı -->

Bu örnekte geçen terimler şunlardır:

- **Kök eleman (root element):** Bütün dosyayı saran en dış elemandır. Burada `bookstore`'dur; dosyanın onunla başlamasından anlaşılır.
- **Eleman (element):** Kökün içindeki `book` gibi yapılar ve onların içindeki `title`, `author` gibi yapılar.
- **Çocuk eleman (child):** Bir elemanın doğrudan içindeki elemanlar; örneğin `title`, `book`'un çocuğudur.
- **Özellik (attribute):** Açılış etiketinin içine, küçüktür-büyüktür işaretleri arasında yazılan ek bilgidir. Örnekte kitabın kategorisi bu şekilde verilmiştir. Özellik kullanmak zorunlu değildir; aynı bilgi doğrudan alt eleman olarak da yazılabilirdi.

Anlatıcı XML'in esnek bir yapı olduğunu vurguladı. İlişkisel bir tabloda, örneğin bir departman satırında her sütuna tek bir değer yazılır. XML'de ise bir kitapta tek bir `author` elemanı, başka bir kitapta 4-5 `author` elemanı olabilir.

Etiketler hakkında son olarak, açılış ve kapanış etiketinin aynı ada sahip olduğu, kapanışta yalnız `/` işaretinin eklendiği tekrar hatırlatıldı.

### 2.4 Şirket Veritabanının XML Hali

Ders boyunca kullanılan dosyada kök eleman `company`'dir. Her `employee` elemanı bir çalışanı temsil eder. Tablodaki diğer alanlar alt elemanlar olarak yazılmıştır; örneğin `fname` açılıp kapanır, aradaki metin çalışanın adıdır. Çalışanın `ssn` değeri ise farklı biçimde, özellik olarak verilmiştir. Anlatıcıya göre dosyada özellik olarak verilen alanlar ilişkisel şemadaki primary key alanlarına denk gelir.

Anlatıcı, yalnız tablo biçimindeki verilerin değil, istenen herhangi bir verinin XML'e çevrilebileceğini de ekledi.

> **Ek bilgi (derste anlatılmadı):** XML'de bir eleman açılış ve kapanış etiketinden oluşur (`<fname>John</fname>`); özellik ise açılış etiketinin içinde `ad="değer"` biçiminde yazılır (`<employee ssn="123456789">`). İçeriği olmayan bir eleman `<etiket/>` biçiminde tek etiketle de yazılabilir.

## 3. XQuery Nedir?

Slayttaki tanım şöyledir (ekrandan, 00:10:00):

- W3C (World Wide Web Consortium) standardı.
- Bir sorgulama dili (Q.L.).
- XML dosyaları içerisinde arama yapabilmek için geliştirilmiş yapısal bir dil.
- `<book></book>`, `<fname></fname>` gibi etiketler üzerinde arama gerçekleştiren bir yapı.
- Veritabanı için SQL ne ise, XML için de XQuery o.
- SQL ifadelerinin tamamını XQuery'de de gerçekleştirebiliyoruz.
- Web servislerinden bilgi çıkarımında çok daha kullanışlı.
- İlişkisel cebir (Relational Algebra) yok.
- İlişki (Relation) yok.

Anlatıcı bunu şöyle özetledi: verilerimizin hepsi XML dosyalarında saklanıyorsa, bu dosyaların içinde çeşitli sorgular, aramalar ve mantıksal yapılar kurmak için XQuery kullanılır. Veritabanları SQL ile sorgulanır, XML dosyaları XQuery ile sorgulanır. SQL ile yazılabilen ifadeler XQuery ile de yazılabilir; burada ilişkisel cebir ya da ilişki kavramı yoktur, sorgu doğrudan yazılır.

## 4. Sorgu Aracı ve FLWOR İfadeleri

### 4.1 Sorguların Yazılacağı Araç

Sorgular BaseX programında yazılıp çalıştırılır. Programın sitesine gidilip uygun kurulum dosyası indirilerek kurulabilir. <!-- BELİRSİZ: altyazıda "Basics" ve "basics.org" geçiyor; büyük olasılıkla BaseX ve basex.org kastediliyor. Önerilen kurulum dosyası biçimleri altyazıdan net değil. --> Anlatıcı örnek sorguları da bu programda çalıştırarak sonuçlarını gösterdi.

### 4.2 FLWOR

Arama yaparken kullanılacak ifadeler beş anahtar kelimedir: `for`, `let`, `where`, `order by` ve `return`. Akılda kalsın diye baş harflerinden "FLWOR" (İngilizce "flower" gibi okunur) diye kısaltılmıştır. Anlatıcı bunların örneklerle çok daha rahat anlaşılacağını söyledi.

- `for`: Bir yol ifadesinin döndürdüğü elemanları tek tek dolaşan döngü.
- `let`: Değişken tanımlar.
- `where`: Koşul yazılır; birden fazla tablo eşlenecekse eşitlik koşulları da burada yazılır.
- `order by`: Sonuçları sıralar.
- `return`: Döndürülecek sonucu belirtir.

### 4.3 XPath ve XQuery İlişkisi

XPath ve XQuery iki ayrı kavramdır. XPath, XQuery'nin içinde kullanılır; asıl yazılan sorgu XQuery'dir, XPath ise ona XML ağacında doğru yolu gösteren parçadır.

## 5. XPath ile İlk Sorgular

### 5.1 Bütün Çalışanları Listelemek

İlk örnek, tüm çalışan bilgilerini XPath ve XQuery ile bulmaktır. Normal SQL'de bu basittir:

```sql
SELECT * FROM employee;
```

XPath ile aynı iş için önce dosyanın adı verilir: bütün bilgiler `company.xml` içindedir. Bu dosyanın içinden `company` etiketine, o etiketin içinden de `employee` etiketine gidilir. `employee` elemanından birden fazla varsa hepsi gelir. XQuery biçiminde `for` ile bir döngü kurulur; döngü değişkeni sırayla her çalışanı alır ve `return` ile döndürülür. Anlatıcı, değişkenin tek bir değer gibi değil, bütün sonuçların içinde biriktiği bir yapı gibi de düşünülebileceğini söyledi.

```text
for $x in doc("company.xml")/company/employee
return $x
```

<!-- BELİRSİZ: bu sorgunun slayttaki tam yazımı karelerde yok; yapı altyazıdaki anlatıma ve 00:15:00 karesindeki aynı kalıptaki sorguya göre yazıldı -->

Sorgu çalıştırıldığında çalışanlar tek tek, XML elemanları olarak döndü. Anlatıcı yolu tekrar adım adım okudu: dosyayı aç (dosya adı değişirse burası da değişir), `company`'nin içine gir, içindeki `employee` elemanlarının her birini getir.

İleride bu elemanların içinden belirli alanları seçmenin ve `company`'den başlayıp aradaki seviyeleri atlayarak doğrudan bir elemana gitmenin de görüleceği belirtildi.

### 5.2 Departman Adlarını Listelemek

İkinci soru: "Şirketteki departmanların isimlerini bulan sorguyu yazın." SQL'de bu, `*` yerine `dname` yazılarak yapılır:

```sql
SELECT dname FROM department;
```

XQuery'de de yapı bir öncekiyle aynıdır; bu kez `department` elemanlarına gidilir ve `return` kısmında yalnız `dname` yazılır. Anlatıcı `dname` yolunun `for` kısmına da yazılabileceğini, örnekte ise `return` kısmına yazıldığını söyledi. Önceki sorguda her çalışanın bütün alanları dönerken bu sorguda yalnız departman adları döner. <!-- BELİRSİZ: sorgunun tam metni karelerde yok -->

## 6. Koşullu Sorgu: matches ve data()

### 6.1 SQL'deki LIKE'ın Karşılığı

SQL'de bir metnin içinde belirli bir dize geçiyorsa seçmek için `LIKE '%...%'` kullanılır. XQuery'de aynı iş `matches` fonksiyonuyla yapılır: adres "Seattle" ile eşleşiyorsa (içinde geçiyorsa) seç.

Slayttaki örnek (ekrandan, 00:15:00):

Soru: "'Seattle'da oturan işçinin/işçilerin adını ve doğum tarihini listeleyen XQuery sorgusunu yazınız."

SQL hali:

```sql
SELECT fname, bdate
FROM employee
WHERE address LIKE '%Seattle%';
```

XQuery hali:

```text
for $x in doc("company.xml")/company/employee[matches(address,'Seattle')]
return $x/fname | $x/bdate
```

Koşul burada `where` ile değil, yolun sonundaki köşeli parantez içinde yazılmıştır: `employee[matches(address,'Seattle')]` yalnız adresinde "Seattle" geçen çalışan elemanlarını bırakır. `return` kısmındaki `|` işareti iki alanı (`fname` ve `bdate`) birlikte döndürür.

Sonuç XML olarak, etiketleriyle döner (ekrandan, 00:15:00):

```text
<fname>Jon</fname>
<bdate>22-AUG-1964</bdate>
<fname>Ray</fname>
<bdate>16-AUG-1949</bdate>
```

### 6.2 Etiketsiz Çıktı: data()

Etiketsiz listelemek istenirse dönüş ifadesi `data` içine alınır (ekrandan, 00:15:00):

```text
return data($x/fname | $x/bdate)
```

Bu durumda yalnız değerler döner:

```text
Jon
22-AUG-1964
Ray
16-AUG-1949
```

Anlatıcı, `data` kullanınca etiketlerden kurtulunduğunu, ama değerlerin alt alta yığıldığı için çıktının çok okunaklı olmadığını söyledi. Bu bölümün iki dersi şudur: SQL'de `%` işaretleri arasına yazılan arama `matches` fonksiyonuyla sağlanır; `data` etiketleri kaldırır.

> **Ek bilgi (derste anlatılmadı):** `matches` aslında bir düzenli ifade (regular expression) eşleştirmesi yapar. Bu yüzden `matches(address,'Seattle')` metnin herhangi bir yerinde "Seattle" geçmesini yeterli sayar ve `LIKE '%Seattle%'` ile aynı sonucu verir; yalnız tam başta eşleşme isteniyorsa desen `'^Seattle'` biçiminde yazılır.

> **Ders sonrası not:** SQL halinin mantığı küçük bir örnek tabloyla sqlite3 üzerinde denendi; `LIKE '%Seattle%'` adresinde "Seattle" geçen iki satırı döndürdü.

## 7. Birden Fazla Tablo: Değişkenler ve Birleştirme

### 7.1 Proje Numaralarını Bulmak

Sonraki örnekte SQL sorgusunda birden fazla `WHERE` koşulu vardır: tablolardan `pno` getirilir, tablolar birleştirilir, bir de belirli bir isimdeki çalışana göre süzülür. XQuery'de aynı yolu tekrar tekrar yazmak yerine yol bir değişkene atanıp kullanılabilir; sorgular bu şekilde ilerleyebilir.

Anlatıcının açıkladığı kurallar şunlardır:

- **Özelliğe erişim:** Elemanlara `/ad` ile erişilirken özelliklere `@` işaretiyle erişilir (örneğin `/@ssn`).
- **İki tablo:** SQL'de iki tablo `FROM` kısmında birlikte yazılıyordu. XQuery'de bir tablonun elemanları bir değişkenle, diğer tablonunkiler başka bir değişkenle getirilir. Sonra `where` içinde ikisi eşitlenir; örnekte çalışanın `ssn` değeri bir değişkene, `works_on` içindeki `essn` değeri başka bir değişkene atanıp bunların eşit olması istenmiştir.
- **`$` işareti:** Kullanılan değişkenlerin başına dolar işareti konur; anlatıcı bunun önemli olduğunu belirtti.
- **Yol yazımı:** XML'in içindeki elemanlara doğrudan değişken, `/`, eleman adı, `/`, eleman adı biçiminde inilir.
- **Dönüş:** Hepsi bittikten sonra `pno` döndürülmek istendiği için `return` kısmına `pno` yazılır. `pno` alanı `works_on` tarafındaki değişkenin içinde olduğu için o değişken üzerinden döndürülmüştür.

<!-- BELİRSİZ: bu örneğin soru metni, süzülen çalışanın adı ve sorgunun tam yazımı karelerde yok; altyazıdan net çıkmıyor -->

### 7.2 Departmanın Bulunduğu Şehirler

Sonraki soru, belirli bir departmanın hangi şehirlerde bulunduğunu bulan sorgudur. <!-- BELİRSİZ: altyazıda "satış departmanının ... hangi şehirlerde" geçiyor; departman adı ve sorunun tam metni net değil --> Yapı bir öncekine çok benzer, yine iki tablo birleştirilir. SQL'de tablolara isim verilip birleştiriliyordu; XQuery'de `department` elemanları üzerinde `for $...` ile başlayan bir döngü, departman konumları üzerinde de bir döngü kurulur.

Döngülerde sonradan yazdırılacak ya da işlenecek bilgiler değişkenlere alınır: departman adı süzme için, departman numarası (`dnumber`) birleştirme için alınmıştır. `where` koşulunda iki tablonun departman numaraları eşlenir, istenen departman adına göre süzülür ve en sonda `dlocation` döndürülür.

### 7.3 let ile Değişken Tanımlamak

Değişken tanımlarken başına `let` yazılır. `for` döngüsünün içinde değil de sorgunun içinde normal bir değişken tanımlanacaksa `let`, ardından `$` ve değişkenin adı yazılır. Anlatıcı bunu programlamadaki `int i` tanımına benzetti: orada tip ve ad yazılır, burada `let $ad` yazılır.

> **Ek bilgi (derste anlatılmadı):** XQuery'de `let` ile atama `:=` işaretiyle yapılır, örneğin `let $c := doc("company.xml")/company`. `for` değişkeni elemanları tek tek dolaşırken `let` değişkeni bütün diziyi bir kerede tutar.

## 8. Aynı Tabloyu İki Kez Kullanmak

Son örnek, aynı tablonun bir sorguda iki kez kullanılmasıdır. SQL'de bu durumda tabloya iki takma ad verilir, örneğin `employee E1, employee E2`.

XQuery'de önce bütün dosya kolaylık olsun diye `let` ile bir değişkene atandı. Sonra bu değişkenin `employee` elemanlarına bir değişkenle, yine `employee` elemanlarına ikinci bir değişkenle gidildi. Farklı değişkenler kullanılması, aynı elemanların SQL'deki gibi `E1` ve `E2` olarak ayrı ayrı işlenebilmesini sağlar. Ardından soru bir kişinin adına göre sorgulandığı için koşul buna göre yazıldı ve istenen ad ile soyad döndürüldü.

> **Hocanın vurgusu:** Döndürülen ad ve soyadın `E1`'den mi `E2`'den mi geleceğine dikkat edilmelidir; yanlış değişkenden okumak sorunun cevabını değiştirir.

Anlatıcı sorgunun mantığını şöyle özetledi: önce yol değişkenlere alınır, sonra bütün süzme koşulları uygulanır, en sonda ad ve soyad döndürülür. <!-- BELİRSİZ: sorunun tam metni, koşuldaki kişi adı ve sorgu yazımı karelerde yok -->

Anlatıcı kalan örneklerin sunudan incelenebileceğini söyleyerek oturumu kapattı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): "'Seattle'da oturan işçinin/işçilerin adını ve doğum tarihini listeleyen XQuery sorgusunu yazınız."

> **Çözüm (derste verildi):**
>
> SQL: `SELECT fname, bdate FROM employee WHERE address LIKE '%Seattle%';`
>
> XQuery: `for $x in doc("company.xml")/company/employee[matches(address,'Seattle')] return $x/fname | $x/bdate`
>
> Sonuç: `<fname>Jon</fname>`, `<bdate>22-AUG-1964</bdate>`, `<fname>Ray</fname>`, `<bdate>16-AUG-1949</bdate>`. Etiketsiz çıktı için `return data($x/fname | $x/bdate)` yazılır.

**Soru 2** (derste sözlü, 00:12:16): "Tüm çalışan bilgilerini XPath ve XQuery sorgusuyla bulun."

> **Çözüm (derste anlatıldı):** SQL'de `SELECT * FROM employee;`. XQuery'de `for $x in doc("company.xml")/company/employee return $x`. <!-- BELİRSİZ: slayttaki tam yazım karelerde yok -->

**Soru 3** (derste sözlü, 00:13:51): "Şirkette olan departmanların isimlerini bulan sorguyu yazın."

> **Çözüm (derste anlatıldı):** SQL'de `SELECT dname FROM department;`. XQuery'de `department` elemanları `for` ile dolaşılır ve `return` kısmında yalnız `dname` döndürülür. <!-- BELİRSİZ: slayttaki tam yazım karelerde yok -->

## Dersin Toparlaması

Bu kısa laboratuvar oturumunda önce XML'in neden var olduğu ve nasıl kurulduğu görüldü: veri, açılış ve kapanış etiketleri arasına düz metin olarak yazılır; elemanlar iç içe geçerek bir ağaç oluşturur; bir kök eleman bütün dosyayı sarar; ek bilgiler özellik olarak açılış etiketine yazılabilir. Ardından XQuery, W3C standardı ve "XML'in SQL'i" olarak tanıtıldı. Sorgular FLWOR anahtar kelimeleriyle (`for`, `let`, `where`, `order by`, `return`) kurulur; XPath ise sorgunun içinde XML ağacındaki yolu tarif eder.

Şirket veritabanının XML hali üzerinde SQL sorgularının XQuery karşılıkları gösterildi: bütün elemanları listeleme, tek alan döndürme, `matches` ile `LIKE` benzeri koşul, `data()` ile etiketsiz çıktı, özelliklere `@` ile erişim, iki tabloyu ayrı değişkenlerle dolaşıp `where` içinde eşleme ve aynı tabloyu iki değişkenle kullanma. Kalan örneklerin sunudan incelenmesi önerildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
