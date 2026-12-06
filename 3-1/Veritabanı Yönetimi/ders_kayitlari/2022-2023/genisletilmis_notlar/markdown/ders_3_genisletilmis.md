# Ders 3 Genişletilmiş Notu: SQL'e Giriş (Devam): Kümeleme Fonksiyonları, İç İçe Sorgular ve Veritabanında Değişiklik

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- Kayıt iki parçadan oluşuyor ve parçalar ters sırada birleşmiş: kaydın ikinci yarısı (yaklaşık 01:05-02:12) dersin aradan önceki bölümü, ilk yarısı (00:00-01:03) aradan sonraki bölümüdür. Bu not dersin gerçek anlatım sırasını izler; saat damgaları kayıttaki konumu gösterir. -->

## İçindekiler

- 1. SQL'in Genel Yapısının Tekrarı
- 2. from Deyimi, Kartezyen Çarpım ve Yeniden Adlandırma
- 3. Metin İşlemleri, Sıralama ve Tekrarların Atılması
- 4. Küme İşlemleri ve null
- 5. Kümeleme Fonksiyonları ve group by
- 6. having Deyimi
- 7. İç İçe Sorgular ve Küme Üyeliği
- 8. Küme Karşılaştırması: some ve all
- 9. exists ve İlişkili Alt Sorgular
- 10. "Hepsi" Sorguları ve unique
- 11. from İçinde Alt Sorgu, with Deyimi ve Skaler Alt Sorgu
- 12. Veritabanında Değişiklik: delete, insert, update
- Örnek Sorular

## 1. SQL'in Genel Yapısının Tekrarı

Ders, kitabın "Introduction to SQL" bölümünün (Bölüm 3) devamıdır. Hoca, derste kitabın sırasının izlendiğini, Bölüm 3'te tek tablo sorgularının, Bölüm 4'te ("Intermediate SQL") birleştirme (join) ve türevlerinin işleneceğini hatırlattı. Bu derste kümeleme fonksiyonları, iç içe sorgular ve veritabanında değişiklik komutları işlenecekti. Birleştirmenin anlamı ilişkisel cebirde görülmüştü; SQL'de iki ya da üç tablo üzerinde nasıl yazıldığı sonraki derste görülecekti.

SQL iki dil olarak hizmet verir. Veri tanımlama dili (Data Definition Language, DDL) ile şema, tipler ve kısıtlar tanımlanır, `alter table` ile değiştirilir. Veri işleme dili (Data Manipulation Language, DML) ile sorgu, ekleme, silme ve güncelleme yapılır. Hoca SQL'in tarihi eski, yaygın ve çok kapsamlı bir dil olduğunu, derste onu orta seviyeye getirmeye çalıştıklarını söyledi.

Slaytlardaki komutlar standarttır. Veritabanlarının çoğu bu standartlara uyar ama küçük farklar ve uzantılar (extension) olabilir: Oracle'da olup PostgreSQL'de olmayan ya da tersi olan komutlar vardır. Bu yüzden her komutun her veritabanında çalışması garanti değildir.

Önceki derste anahtarlar (primary key, foreign key), `null` ve `not null` kısıtı, tablo şemasında değişiklik (`alter table r add A D` ile `D` alanlı yeni bir `A` niteliği eklemek, şemayı `drop table` ile silmek, içindeki veriyi silmek, yeni kayıt eklemek) görülmüştü.

### 1.1 Temel sorgu yapısı ve maliyeti

Temel sorgu `select A1, A2, ..., An from r1, r2, ..., rm where P` biçimindedir. Arama `where` içindeki yüklem (predicate) üzerinde yapılır, `from` hangi tablolar üzerinde çalışılacağını, `select` ise hedefi, yani erişilmek istenen nitelikleri belirtir. Hocaya göre sorgunun yoğun kısmı `from` ve `where`'dir: `from` altındaki tablolar açılır ve bütün satırları taranır (enumeration), yüklemden geçen satırlar çıktıya yazılır. `select` kısmı iş bittikten sonra yalnız istenen nitelikleri alır.

Arkada bir iterasyon döndüğünü göstermek için hoca slayttaki ilginç bir örneğe dikkat çekti: `select 'A' from instructor` sorgusu tek bir `A` değil, `instructor` tablosundaki satır sayısı kadar `A` basar. Sorgu satırların hiçbir niteliğine erişmez ama her satır için bir kez çalışır. Normalde bunun yerine `select name from instructor` yazılır ve her satırın adı basılır.

`where` içindeki yüklem `and`, `or` ile bağlanan mantıksal koşullardan oluşabilir. Hoca bu filtrenin basit görünse de büyük tablolarda zor bir iş olduğunu anlattı: tablo gigabaytlarca, terabaytlarca olabilir ya da dağıtık saklanabilir; milyonlarca satır arasında bir kişiyi bulmak denizde kum tanesi aramaya benzer. Veritabanı bunu sırayla tek tek bakarak değil, arkadaki veri yapılarıyla yapar.

Hoca, kitabın örnek veritabanının (üniversite şeması ve küçük bir örnek veri) şemasının ve verisinin kitabın sitesinden indirilebileceğini, oradaki laboratuvar alıştırmalarını yapmanın verimli olacağını söyledi.

## 2. from Deyimi, Kartezyen Çarpım ve Yeniden Adlandırma

### 2.1 Kartezyen çarpım

`from` deyimi sorguda kullanılan ilişkileri listeler ve ilişkisel cebirdeki Kartezyen çarpıma karşılık gelir (ekrandan, 01:20:00):

```sql
select *
from instructor, teaches;
```

Bu sorgu her olası (hoca, ders verme kaydı) çiftini, iki ilişkinin bütün nitelikleriyle üretir. Ortak nitelikler (ör. `ID`) sonuç tablosunda ilişki adıyla ayrılır (`instructor.ID`). Tabloları virgülle ayırmak SQL'in en eski, klasik yazım biçimidir.

Kartezyen çarpım tek başına pek anlamlı değildir, çünkü bir satırı kendisiyle ilgisiz bütün satırlarla eşleştirir. Anlamlı olan, iki tablodaki satırların eşleşmesinin bir anlam taşıdığı satırları seçmektir. Bu da `where` içinde bir birleştirme koşuluyla yapılır. Bu koşul bir niteliği bir değerle karşılaştırmaz; biri birinci tablodan, diğeri ikinci tablodan gelen iki niteliği karşılaştırır (çoğunlukla eşitlik, ama başka ifadeler de olabilir). Slaytta da belirtildiği gibi Kartezyen çarpım `where` koşuluyla (ilişkisel cebirde seçme işlemiyle) birleşince yararlı olur.

### 2.2 Yeniden adlandırma ve işlem sırası

Tablolar `as` ile yeniden adlandırılabilir: `instructor as T`. SQL bu konuda esnektir; `as` yazılmadan `instructor T` de denebilir. Sonraki kullanımda tabloya hep `T` ile erişilir.

İşlem sırası önemlidir: önce `from` içindeki tablolar açılır (planlama düzeyinde işlenir), sonra `where` içindeki yüklemler uygulanır, en son `select` yapılır. `group by` ve `having` gelince bu sıra yeniden ele alınacaktır.

### 2.3 Özyinelemeli sorgu örneği

Önceki derste bir çalışan-yönetici tablosu üzerinde zorluk derecesi farklı sorgular görülmüştü. Bob'un yöneticisini bulmak kolaydır. Bob'un yöneticisinin yöneticisi bir birleştirme (kendisiyle birleştirme) gerektirir. Bu yukarı doğru (forward) bir aramadır; Bob'un yönettiklerini bulmak da aşağı doğru (backward) aramadır. Bob'un bütün yöneticileri ya da herkesin (Bob, Mary, Alice ...) bütün yönetici listesi ise ayrı bir SQL yapısı, özyinelemeli (recursive) sorgu gerektirir. Bu konu kitabın "Advanced SQL" bölümünün (Bölüm 5) sonlarındadır ve derse dahil edilmedi; merak edenler bakabilir.

## 3. Metin İşlemleri, Sıralama ve Tekrarların Atılması

### 3.1 like operatörü

İnsanlar bir şeyi ararken çoğu zaman tam adını hatırlamaz; bu yüzden genel kalıplarla arama gerekir. Düzenli ifadeler (regular expression) daha kapsamlıdır; SQL'deki `like` operatörü bunun küçük bir örneğidir ve iki özel karakter kullanır (ekrandan, 01:25:00):

- `%`: herhangi bir alt dizgiyle eşleşir.
- `_`: herhangi tek bir karakterle eşleşir.

```sql
select name
from instructor
where name like '%dar%';
```

Bu sorgu adında "dar" alt dizgisi geçen hocaları bulur. `100%` dizgisini aramak için `%` karakterinin kendisi kaçış karakteriyle yazılır: `like '100 \%' escape '\'`. Burada ters bölü kaçış karakteri olarak tanımlanmıştır. Hoca ayrıntılı kuralların, gerektiğinde dokümantasyondan bakılması gereken şeyler olduğunu söyledi.

### 3.2 order by ve maliyeti

`order by` ile sonuç artan (`asc`) ya da azalan (`desc`) sırada sıralanır. Hoca bunun yüklü bir işlem olabileceğini vurguladı.

**Soru:** Bellekte quicksort gibi bir sıralamanın maliyeti nedir? **Cevap:** $O(n \log n)$; yani bir taramada sıralanamaz, $n$ değil $n \log n$ kadar iş gerekir.

Disk üzerindeki büyük bir `instructor` tablosundaki bütün adları sıralamak bu yüzden masraflıdır (nasıl yapıldığı ayrı bir algoritma konusudur). Ama kullanıcı sorguları çoğu zaman bir filtreden geçer ve milyonlarca değil 10-30 satır döndürür. Bu kadar satır ana bellekte hızla sıralanır; o durumda `order by` masraflı değildir.

### 3.3 distinct ve maliyeti

`distinct` tekrar eden satırları atar. Hoca, sorguları yazarken ne istediğimizi bilinçli olarak bildirdiğimiz (declare ettiğimiz) için maliyetlerini de düşünmek gerektiğini söyledi.

**Soru:** `order by` uygulandıktan sonra `distinct` masraflı mıdır? **Cevap:** Hayır. Sıralanmış kayıtlarda aynı olanlar yan yana gelir; tekrarlar tek geçişte atılır. `order by` yazılmasaydı bütün yük `distinct`'e binerdi.

Tekrarları büyük bir kümede bulmanın yolları şunlardır:

- Sıralama: sıralanınca tekrarlar yan yana gelir.
- Hash: aynı değerler aynı kovaya düşer, tekrar orada yakalanır.
- Karesel yol: her elemanı diğer hepsiyle karşılaştırmak; her zaman mümkündür ama $O(n^2)$'dir.

Hoca, sistem gerçekleştirme konularına göre veritabanındaki bu tür algoritmaların genel olarak ya sıralama esaslı ya da hash esaslı olduğunu belirtti.

## 4. Küme İşlemleri ve null

`where` içinde `between` gibi yüklemlerden sonra birden çok tablo üzerinde çalışan küme işlemlerine geçilmişti: `union`, `intersect` ve `except`. Bunlar anlaşılması kolay ama kullanırken dikkat gerektiren işlemlerdir. `union` ve `intersect` tekrarları otomatik olarak atar; tekrarların kalması isteniyorsa `union all`, `intersect all` yazılır.

İki tablonun küme işlemine girebilmesi için tip uyumlu (type compatible) olması, yani şemalarının ve alanlarının uyması gerekir. Hoca, alanları uyumsuz iki tablonun `union` yapılamayacağını söyledi ve aynı şemalı iki küçük tablo oluşturup `union`, `union all`, `intersect`, `intersect all` sonuçlarını makinede denemeyi önerdi.

`null` belirsiz bir durumu temsil eder. İçinde `null` geçen bir ifade çoğu zaman belirsiz olur: `5 + null` `null`'dur, `null = null` ya da `null = 5` bilinemez. Ama bazı işlemlerde işlemin doğası gereği sonuç belirli hale gelir: `false and null` her durumda `false`'tur, çünkü `false` zaten sonucu belirler. Hoca bu kuralların tek başına bakıldığında anlamsız görünebileceğini, ama küme işlemleri ve birleştirmelerde `null`'ın nasıl davranacağını tanımlamak için altyapı olduğunu söyledi.

## 5. Kümeleme Fonksiyonları ve group by

### 5.1 Kümeleme fonksiyonları

`avg`, `min`, `max`, `sum` ve `count` bir grup üzerinde çalışır. Grubun elemanları üzerinde istatistiksel bir değer bulurlar ve sonuç tek bir (skaler) değerdir: o grubun ortalaması, en küçüğü, en büyüğü gibi. Hoca, bu fonksiyonları anlamanın anahtarının, her zaman bir grup üzerinde çalıştıklarını bilmek olduğunu vurguladı.

Slayttaki örnekler (ekrandan, 01:35:00):

```sql
-- Comp. Sci. bölümündeki hocaların ortalama maaşı
select avg (salary)
from instructor
where dept_name= 'Comp. Sci.';

-- Spring 2018'de ders veren toplam hoca sayısı
select count (distinct ID)
from teaches
where semester = 'Spring' and year = 2018;

-- course ilişkisindeki satır sayısı
select count (*)
from course;
```

İlk sorguda açık bir `group by` yoktur. Gruplama yine vardır ama örtüktür: `where` filtresinden geçen bütün satırlar (Comp. Sci. hocaları) tek bir gruptur ve bu grubun maaş ortalaması bulunur.

**Soru:** Spring 2018'de ders veren hocaları sayarken `distinct` neden gerekiyor? `ID` zaten tekil değil mi? **Cevap:** `teaches` tablosunda değil. `teaches` şemasında `ID`, `course_id`, `sec_id`, `semester` ve `year`'ın hepsi anahtara dahildir, çünkü bir hoca aynı dönemde birden çok ders ya da şube verebilir. Bu yüzden aynı `ID` birden çok kez geçer; her hocayı bir kez saymak için `count(distinct ID)` yazılır. (Hoca bu sırada şemanın çıktısını almalarını önerdiğini hatırlattı; bu tasarımın gerekçesi ileride işlenecekti.)

`count(*)` içindeki yıldız herhangi bir niteliği değil satırları temsil eder; sonuç `course` tablosunun toplam satır sayısıdır. Burada grup bütün tablodur. Hoca, anlam olarak bunun "boş bir `group by`" gibi düşünülebileceğini, hatta bunu makinede denemeyi önerdi.

> **Ek bilgi (derste anlatılmadı):** `group by` sözcüğünden sonra hiçbir şey yazılmazsa standart SQL'de sözdizimi hatası olur. PostgreSQL gibi gruplama kümelerini (grouping sets) destekleyen sistemlerde ise boş gruplama kümesi büyük olasılıkla `group by ()` biçiminde yazılabilir ve bütün tabloyu tek grup yapar.

### 5.2 group by

`group by` ile tablo içinde gruplar oluşturulur. Gruplar bir ya da birden çok nitelik üzerine kurulabilir; gruplama niteliklerinde aynı değere sahip satırlar aynı gruba düşer. Hoca bunun basit ama kullanırken çok dikkat gerektiren bir yapı olduğunu söyledi.

Slayttaki örnek (ekrandan, 01:40:00):

```sql
select dept_name, avg (salary) as avg_salary
from instructor
group by dept_name;
```

Örnek `instructor` tablosu ve sonuç:

| ID | name | dept_name | salary |
|---|---|---|---|
| 76766 | Crick | Biology | 72000 |
| 45565 | Katz | Comp. Sci. | 75000 |
| 10101 | Srinivasan | Comp. Sci. | 65000 |
| 83821 | Brandt | Comp. Sci. | 92000 |
| 98345 | Kim | Elec. Eng. | 80000 |
| 12121 | Wu | Finance | 90000 |
| 76543 | Singh | Finance | 80000 |
| 32343 | El Said | History | 60000 |
| 58583 | Califieri | History | 62000 |
| 15151 | Mozart | Music | 40000 |
| 33456 | Gold | Physics | 87000 |
| 22222 | Einstein | Physics | 95000 |

| dept_name | avg_salary |
|---|---|
| Biology | 72000 |
| Comp. Sci. | 77333 |
| Elec. Eng. | 80000 |
| Finance | 85000 |
| History | 61000 |
| Music | 40000 |
| Physics | 91000 |

Gruplama niteliği `dept_name`'dir ve 7 grup çıkar. Kümeleme fonksiyonu (`avg(salary)`, `count(*)`, `count(ID)` ...) her grubun içinde ayrı çalışır; bu yüzden sonuçta 7 satır vardır. Artık bütün tablo bir grup değildir, çünkü `group by` ile açıkça bir nitelik tanımlanıp gruplar şekillendirilmiştir. Örneğin Comp. Sci. için ortalama $(75000 + 65000 + 92000)/3 = 232000/3 \approx 77333$'tür (python ile doğrulandı).

### 5.3 select listesinde ne yazılabilir?

**Soru:** Bu sorguda `dept_name`'in yanına `salary` ya da `ID` de yazılsa ne olur? **Cevap:** Sorgu hata verir. Satırlar `dept_name`'e göre gruplandıktan sonra o grup üzerinde yapılabilecek tek şey, grup içinde bir kümeleme işlemi (saymak, ortalama almak ...) yapmaktır. `salary` yazılırsa "hangi maaş?" sorusunun cevabı yoktur; grup içindeki tek tek maaşlar kaybedilmiştir. Bu yüzden diğer nitelikler ancak bir kümeleme fonksiyonunun içinde yazılabilir.

> **Hocanın vurgusu:** Gruplamalı bir sorguda `select` listesine kümeleme fonksiyonu olmadan grup dışı bir nitelik yazmak tamamen yanlıştır; hiçbir anlamı yoktur. Burası çok önemli.

Aynı mantık örtük grup için de geçerlidir. `select avg(salary) from instructor` sorgusunda gizli bir "bütün tablo" grubu vardır. Bu sorguya `avg(salary)` olmadan yalnız `salary` yazılabilir (o zaman gruplama sorgusu değildir), ama hem `salary` hem `avg(salary)` ya da `ID` ile `avg(salary)` birlikte yazılamaz; `avg` kullanılınca sorgu bir gruplama sorgusuna dönüşür. Hoca bu ince noktaları makine başında deneyerek sindirmeyi, yoksa öğrenilenin yerleşmeyeceğini söyledi.

### 5.4 Gruplama üzerine sorular

**Soru:** Bu örnek tablo maaşa göre gruplansa kaç grup çıkar? **Cevap:** 12 satırda 80000 iki kez geçtiği için 11 grup çıkar (sqlite3 ile doğrulandı).

**Soru:** `ID`'ye göre gruplamanın anlamı var mı? **Cevap:** Yok; `ID` bu tabloda tekil olduğu için her grup tek satır olur.

**Soru:** `group by name, dept_name` ile `group by dept_name, name` anlam olarak farklı mı, grup sayıları aynı mı? **Cevap:** Aynıdır; gruplama niteliklerinin sırası oluşan grupları değiştirmez.

## 6. having Deyimi

`where` içindeki filtre, ilişkisel cebirdeki seçme (selection) işlemine karşılık gelir ve `from`'dan gelen satırlara uygulanır. `having` de bir seçme işlemidir ama satırlara değil gruplara uygulanır: `group by` ile oluşan grupların bazıları bir kümeleme fonksiyonuna bağlı bir filtreden geçirilir, diğerleri elenir.

Slayttaki örnek (ekrandan, 01:45:00):

```sql
select dept_name, avg (salary) as avg_salary
from instructor
group by dept_name
having avg (salary) > 42000;
```

Sorgu, ortalama maaşı 42000'den büyük olan bölümlerin adlarını ve ortalama maaşlarını bulur. Önce her bölümün ortalama maaşı bulunmalıdır; bu yüzden `dept_name`'e göre gruplanır, sonra `having` içinde yine `avg(salary)` kullanılır. Böylece kümeleme fonksiyonlarının `select`'te olduğu gibi `having`'de de kullanılabildiği görülür. Slayttaki nota göre `having` yüklemleri gruplar oluştuktan sonra, `where` yüklemleri ise gruplar oluşmadan önce uygulanır.

Hoca özetle şu ilişkiyi kurdu: kümeleme fonksiyonları gruplama olmadan olmaz; `having` de `group by` olmadan olmaz, yalnız `group by`'dan sonra yazılabilir.

**Soru:** `having` içinde `avg(salary)` yerine `select`'teki `avg_salary` adı kullanılabilir mi? **Cevap:** Hoca PostgreSQL'de bunu denediğini ve çalıştığını hatırladığını, ama garantisi olmadığını söyledi. İşlem sırası `from`, `where`, `group by`, `having`, `select` olduğu için `select`'teki ad `having` aşamasında henüz tanımlı değildir; bazı sistemler kullanıcı dostu olmak için bunu yine de kabul edebilir.

> **Hocanın vurgusu:** Yeni bir deyim geldiğinde işlem sırası her zaman yeniden değerlendirilmelidir.

## 7. İç İçe Sorgular ve Küme Üyeliği

### 7.1 Alt sorgunun yazılabileceği yerler

Alt sorgu (subquery), başka bir sorgunun içine yerleştirilmiş bir `select-from-where` ifadesidir. Slayta göre `select A1, ..., An from r1, ..., rm where P` sorgusunda (ekrandan, 01:50:00):

- `from` deyimi: her $r_i$ geçerli herhangi bir alt sorguyla değiştirilebilir.
- `where` deyimi: $P$, `B <operation> (subquery)` biçiminde bir ifadeyle değiştirilebilir. Burada $B$ bir niteliktir, işlem ise `in`, `some`, `all`, `exists` gibi işlemlerdir.
- `select` deyimi: her $A_i$ tek bir değer üreten bir alt sorguyla değiştirilebilir.

`select` içindeki alt sorgunun neden tek değer üretmesi gerektiğini hoca şöyle açıkladı: `select` filtreden geçen her satır için $A_1$, $A_2$ gibi tek tek değerler üretir. Oraya yazılan bir alt sorgu da bir küme değil tek bir değer (ör. `select count(...)`) döndürmelidir.

Hoca bu esnekliğin iki ucu keskin bir kılıç olduğunu söyledi: aynı şeyi çok farklı biçimlerde yazmak mümkündür, ama bu yazmayı ve okumayı zorlaştırabilir. Gerçek hayatta yaygın kullanım en fazla bir-iki düzey iç içe sorgudur ve en çok `where` içinde, sonra `from` içinde, en az `select` içinde kullanılır. Çok düzeyli iç içe sorguların derlenmesi ve işlenmesi de çok daha karmaşıktır.

### 7.2 Küme üyeliği: in ve not in

Daha önce `intersect` ile yazılan "Fall 2017 ve Spring 2018'de açılan dersler" sorgusu iç içe sorguyla da yazılabilir (ekrandan, 01:55:00):

```sql
select distinct course_id
from section
where semester = 'Fall' and year= 2017 and
      course_id in (select course_id
                    from section
                    where semester = 'Spring' and year= 2018);
```

Dış sorgu Fall 2017'de açılan dersleri üretir; her biri için iç sorgunun ürettiği Spring 2018 derslerinin kümesinde olup olmadığına bakılır. İç sorgu bir kez çalışır ve statik bir küme oluşturur; dış sorgudan gelen satırlar sırayla bu kümede aranır. Hoca bu aramaya "probing" denildiğini söyledi. Biraz sonra görülecek ilişkili sorgularda işleyiş daha dinamiktir.

Hoca `intersect` ile, `in` ile ya da birleştirmeyle yazılan sorguların hepsinin birleştirme maliyetinde olduğunu, sorgu iyileştiricinin (optimizer) bunları zaten evirip çevirip en uygun biçime soktuğunu hatırlattı. Bu farklı yazımlar yalnız kullanıcıya yöneliktir.

Fall 2017'de açılıp Spring 2018'de açılmayan dersler (daha önce `except` ile yazılmıştı) `not in` ile bulunur:

```sql
select distinct course_id
from section
where semester = 'Fall' and year= 2017 and
      course_id not in (select course_id
                        from section
                        where semester = 'Spring' and year= 2018);
```

Dış sorgudan gelen ders iç kümede yoksa çıktıya yazılır. Hoca her yapının tek başına kolay olduğunu, zor olanın hangisinin nerede kullanılacağını bir arada düşünmek olduğunu söyledi.

### 7.3 Küme üyeliğinin diğer örnekleri

Slayttaki iki örnek daha `in`/`not in` dilbilgisinin olanaklarını gösterir; hoca bunların yaygın kullanımda olmadığını, slaytta da daha basit yazılabileceklerinin belirtildiğini söyledi.

- Adı Mozart ya da Einstein olmayan hocalar: `name not in ('Mozart', 'Einstein')`. Aynı şey `name <> 'Mozart' and name <> 'Einstein'` ile de yazılabilir; küme uzunsa `not in` daha düzgün olur.
- 10101 ID'li hocanın verdiği şubelerden ders almış farklı öğrencilerin sayısı: dış sorgu `takes` tablosundaki `(course_id, sec_id, semester, year)` dörtlülerini alır, iç sorgu `teaches` tablosundan bu hocanın verdiği dörtlüleri üretir. Dış dörtlü iç kümedeyse öğrenci o hocadan ders almıştır. Bir öğrenci aynı hocadan birden çok ders alabileceği için `count(distinct ID)` kullanılır.

<!-- BELİRSİZ: Bu iki örneğin slayt karesi yok; açıklama altyazıdan kuruldu, kod yazılmadı. -->

Hoca ikinci sorgunun `takes` ve `teaches` tablolarını birleştirerek çok daha basit yazılabileceğini, birleştirme görüldükten sonra bunun denenmesini önerdi.

## 8. Küme Karşılaştırması: some ve all

### 8.1 Üç kavramın ayrımı

Hoca şu ana kadar görülen kavramları ayırdı:

- Küme işlemleri (set operations): `union`, `intersect`, `except`.
- Küme üyeliği (set membership): bir değerin kümede olup olmadığına bakmak (lookup): `in`, `not in`.
- Küme karşılaştırması (set comparison): bir değeri bir kümeyle karşılaştırmak: `some`, `all`.

### 8.2 some

"Biyoloji bölümündeki en az bir hocadan daha yüksek maaşı olan hocaların adları" sorgusu `> some` ile yazılır: dış sorgudan gelen her hocanın maaşı, iç sorgunun ürettiği Biyoloji maaşları kümesinden herhangi birinden büyükse koşul sağlanır. Hoca bu sorgunun aslında `instructor` tablosunun kendisiyle birleştirilmesiyle de kolayca yazılabileceğini, birleştirmenin sonraki derste görüleceğini söyledi. Bazen iç içe sorgu kolaylık sağlar, bazen de birleştirme çok daha kolaydır.

`some` deyiminin biçimsel tanımı (ekrandan, 02:05:00):

$$F \;\text{<comp>}\; \textbf{some}\; r \iff \exists\, t \in r \;\text{öyle ki}\; (F \;\text{<comp>}\; t)$$

Burada `<comp>` şunlardan biri olabilir: $<, \le, >, =, \ne$. Slayttaki örnekler:

| İfade | Sonuç | Açıklama |
|---|---|---|
| `5 < some {0, 5, 6}` | doğru | 5 < 6 |
| `5 < some {0, 5}` | yanlış | 5 hiçbirinden küçük değil |
| `5 = some {0, 5}` | doğru | 5 = 5 |
| `5 <> some {0, 5}` | doğru | 0 ≠ 5 |

Slayttaki sonuç: `(= some)` ≡ `in`, ama `(<> some)` $\not\equiv$ `not in`.

Hoca bunu şöyle açıkladı: `= some` "en az bir elemana eşit" demektir, yani kümede bulunmaktır. `<> some` ise "en az bir elemana eşit değil" demektir; 5, 0'a eşit olmadığı için koşul doğrudur, ama 5 kümede vardır. Yani olumsuzlamak doğruyu yanlışa çevirmedi; `<> some` `not in` anlamına gelmez. Tersten düşünmek aldatıcıdır.

### 8.3 all

"Biyoloji bölümündeki bütün hocalardan daha yüksek maaşı olan hocaların adları" `> all` ile yazılır: hocanın maaşı iç kümedeki maaşların hepsinden büyük olmalıdır; Biyoloji'deki herhangi birinden düşük olmamalıdır. Hoca bunun gerçek hayatta sorulabilecek bir sorgu olduğunu ve en zorlarının bile iki düzeyli sorgularla yazılabildiğini söyledi.

Biçimsel tanım (ekrandan, 02:10:00):

$$F \;\text{<comp>}\; \textbf{all}\; r \iff \forall\, t \in r \;(F \;\text{<comp>}\; t)$$

| İfade | Sonuç | Açıklama |
|---|---|---|
| `5 < all {0, 5, 6}` | yanlış | 5, 0'dan küçük değil |
| `5 < all {6, 10}` | doğru | 5 < 6 ve 5 < 10 |
| `5 = all {4, 5}` | yanlış | 5 ≠ 4 |
| `5 <> all {4, 6}` | doğru | 5 ≠ 4 ve 5 ≠ 6 |

Slayttaki sonuç: `(<> all)` ≡ `not in`, ama `(= all)` $\not\equiv$ `in`.

`<> all` "hiçbirine eşit değil", yani `not in` demektir. Ama `= all` "hepsine eşit" demektir; `in` ise yalnız en az birine eşit olmayı gerektirir.

> **Hocanın vurgusu:** `some` ve `all`'ın tersleri sezgimizin söylediği gibi değildir. `some` ile "eşit değil", `all` ile "eşit" kullanmak çoğu zaman yanlıştır.

Hoca bu kavramların, bir sorguyla uğraşırken "bu küme karşılaştırmasıyla mı, küme üyeliğiyle mi, küme işlemleriyle mi, birleştirmeyle mi yazılır?" diye düşünebilmek için adlarıyla birlikte kafada yerleşmesi gerektiğini söyledi. Sorguların cevaplarını kapatıp kendi başına yazmayı önerdi.

(Bu noktada derse ara verildi.)

## 9. exists ve İlişkili Alt Sorgular

### 9.1 exists'in tanımı

Aradan sonra hoca şimdiye kadar görülenleri sıraladı: küme işlemleri (`intersect`, `union`, `except`), küme karşılaştırması (`some`, `all`), küme üyeliği (`in`, `not in`); sırada `exists` ve `not exists` vardı.

Slayta göre `exists` yapısı, argümanı olan alt sorgu boş değilse doğru döndürür (ekrandan, 00:15:00):

- `exists r` $\iff r \neq \emptyset$
- `not exists r` $\iff r = \emptyset$

### 9.2 İlişkili alt sorgu

"Fall 2017 ve Spring 2018'de açılan dersler" sorgusunun bir başka yazımı (ekrandan, 00:05:00):

```sql
select course_id
from section as S
where semester = 'Fall' and year = 2017 and
      exists (select *
              from section as T
              where semester = 'Spring' and year= 2018
                    and S.course_id = T.course_id);
```

- İlişki adı (correlation name): dış sorgudaki `S` değişkeni.
- İlişkili alt sorgu (correlated subquery): iç sorgu.

Önceki işlemlerde (`some`, `all`, `in`, `not in`) bir nitelik, içeride statik olarak oluşmuş bir kümeyle karşılaştırılıyordu. Burada öyle bir statik küme yoktur. Dış sorgudaki filtreden geçen her satır (Fall 2017'de açılan her şube) iç sorguya gönderilir. İç sorguda bu satır, Spring 2018'de açılan şubelerle karşılaştırılır: o şubenin `course_id`'si Spring 2018'deki bir şubenin `course_id`'sine eşit mi? Eşleşen varsa iç sorgu boş değildir ve `exists` doğrudur. "İlişkili" (korelasyon) adı buradan gelir: iç sorgunun çalışması dış sorgudan gelen satırla ilişkilidir.

Hoca bunun tek bir satırla bitmeyen bir iş olduğunu, bir satırın başka bir satırda da geçip geçmediğine bakıldığını, yani arkada aslında bir birleştirme olduğunu söyledi; bu birleştirme ilişkili iç içe sorguyla yapılmış olur. Slaytlardaki pek çok sorgunun aynı sorguyu farklı biçimlerde yazdığını, bu şablonlar iyi anlaşılırsa başka sorgularda kullanılabileceğini belirtti. SQL'in orta zorluktaki konularında olunduğunu, bu düzeyde sorguların laboratuvarda bolca çalışılması gerektiğini ekledi.

## 10. "Hepsi" Sorguları ve unique

### 10.1 Bütün Biyoloji derslerini almış öğrenciler

Hoca bunu zor bir sorgu olarak sundu, çünkü "bütün" (all) ifadesinin gerçeklenmesini ister: Biyoloji bölümünün açtığı bütün dersleri almış öğrenciler. Bu sorgu `=` ya da onun türevleriyle, `in` ile ya da tek bir birleştirmeyle yazılamaz; çünkü bunlar en az bir Biyoloji dersi almış öğrenciyi bulur, oysa hepsini almış olması istenir.

Düşünme biçimi tersten başlar: hangi öğrenciler istenmiyor? Biyoloji derslerinden en az birini almamış olanlar. Bunları dışlamak gerekir.

Sorgu şöyledir:

```sql
select distinct S.ID, S.name
from student as S
where not exists ( (select course_id
                    from course
                    where dept_name = 'Biology')
                   except
                   (select T.course_id
                    from takes as T
                    where S.ID = T.ID));
```

<!-- BELİRSİZ: Bu sorgunun slayt karesi yok. Yazım, altyazıdaki anlatıma (Biyoloji dersleri except öğrencinin aldığı dersler, S ile T'nin ID üzerinden ilişkilendirilmesi, not exists) dayanarak kitaptaki standart biçimde verildi; küçük bir örnek veriyle python/sqlite3'te denendi. -->

İşleyiş:

- Başka filtre olmadığı için `student` tablosundaki her öğrenci sırayla iç sorguya gönderilir.
- `except`'in sol tarafı statiktir: Biyoloji bölümünün bütün dersleri.
- Sağ tarafı ilişkilidir: o öğrencinin (`S.ID = T.ID`) aldığı dersler. İlişki noktası budur; `takes` tablosu öğrenciyle burada birleştirilmiş olur.
- Biyoloji derslerinden öğrencinin aldığı dersler çıkarıldığında geriye bir şey kalmıyorsa (`not exists` doğru), öğrenci bütün Biyoloji derslerini almıştır.
- Geriye bir ders kalıyorsa o ders öğrencinin almadığı bir Biyoloji dersidir; bir şey "exist" ettiği için öğrenci elenir.

Slayttaki özet: birinci iç sorgu Biyoloji'nin bütün derslerini, ikinci iç sorgu belirli bir öğrencinin aldığı bütün dersleri listeler.

Hoca bu şablonun anlaşılmasının işin %30-40'ı, ona bakarak başka sorgular yazabilmenin %70-80'i olduğunu, "bütün" içeren yeni bir sorguyla karşılaşınca şablonu kendiliğinden kullanabilmenin hedef olduğunu söyledi. Buna bir alternatif de iç içe iki `not exists` ile yazmaktır; bu biraz daha zordur. Hoca kümelerde "tersin tersinin kendisi olmadığını", ilişkisel cebir ve küme işlemlerinde en zor noktaların bunlar olduğunu ekledi.

Bu sorgu ilişkisel cebirdeki bölme (division) işlemine karşılık gelir. Bölme bu derste ve slaytlarda işlenmedi; hoca merak edenler için kapıyı açmak amacıyla söyledi.

> **Ek bilgi (derste anlatılmadı):** İlişkisel cebirde bölme $r \div s$, $s$'deki bütün değerlerle eşleşen $r$ satırlarını verir. Bu örnekte $\Pi_{ID,\,course\_id}(takes) \div \Pi_{course\_id}(\sigma_{dept\_name='Biology'}(course))$ bütün Biyoloji derslerini almış öğrencilerin ID'lerini üretir.

### 10.2 except ve unique'in desteklenmesi

Hoca `unique` ve `except` gibi işlemlerin "biraz tehlikeli" olduğunu, her veritabanının desteklemeyebileceğini söyledi. Laboratuvarda genelde PostgreSQL kullanıldığını, PostgreSQL'de `except`'in olup olmadığından emin olmadığını belirtti. Bir işlem standartta olsa bile her veritabanı onu gerçeklemek zorunda değildir; ama standart olması gerçeklenmesi için daha sağlam bir zemin sağlar. Çalışmıyorsa iç içe iki `not exists` şablonu kullanılmalıdır.

> **Ders sonrası not:** PostgreSQL `except` (ve `intersect`) işlemlerini destekler. PostgreSQL'in desteklemediği yapı `unique` alt sorgu yüklemidir; `unique (select ...)` PostgreSQL'de çalışmaz, yerine `group by`/`count` ile yazılır. Hoca `unique`'in büyük olasılıkla 2016 gibi yeni bir SQL standardıyla gelmiş olabileceğini tahmin etti; bu yüklem büyük olasılıkla SQL-92 standardından beri vardır.

### 10.3 unique

Slayta göre `unique` yapısı, bir alt sorgunun sonucunda tekrar eden satır olup olmadığını test eder; alt sorgu tekrar içermiyorsa doğru döndürür (ekrandan, 00:20:00).

"2017'de en fazla bir kez açılan dersler":

```sql
select T.course_id
from course as T
where unique ( select R.course_id
               from section as R
               where T.course_id= R.course_id
                     and R.year = 2017);
```

Bu da ilişkili bir sorgudur: dış sorgudaki `T` takma adlı her ders iç sorguya gönderilir. İç sorgu, o dersin 2017'de açılan şubelerini listeler. Bu listede `course_id` en fazla bir kez geçiyorsa `unique` doğrudur ve ders çıktıya yazılır.

Dersin birden çok şubesi olabileceği için iki durum tekilliği bozar: aynı dönemde iki şube açılması ya da aynı yıl içinde hem Fall hem Spring'de açılması. Her iki durumda da iç listede aynı `course_id` iki kez çıkar.

**Soru (öğrenci):** Ders 2017'de hem Fall hem Spring'de açılmışsa da elenir mi? **Cevap:** Evet; Fall ya da Spring'den yalnız birinde, tek şube açılması gerekir. Yalnız Fall'da iki şube açılması da tekilliği bozar.

Hoca bunun bir birleştirmeyle ya da `group by` ve `count` ile de yazılabileceğini, bunun iyi bir alıştırma olduğunu söyledi ve öğrencilerden not almalarını istedi: sorguları ezberlemek yerine her şablon için "bunu başka nasıl yazabilirim?" diye düşünmeli, alternatifleri makine başında deneyip aynı cevabı verip vermediklerine bakmalı.

Hoca `where` altındaki alt sorguları burada bitirdi: küme işlemleri, küme karşılaştırmaları, küme üyeliği ve `exists`/`not exists` ile ilişkili sorgular görüldü. Bu malzemenin zor olmadığını, ama kullanmayı öğrenmenin zaman aldığını söyledi.

## 11. from İçinde Alt Sorgu, with Deyimi ve Skaler Alt Sorgu

### 11.1 from içinde alt sorgu

Kullanımı yeni SQL standartlarıyla yaygınlaşan ikinci yer `from` içidir. `from` içine bir küme (tablo) üreten herhangi bir sorgu yazılabilir; `select` içindeki alt sorguda olduğu gibi tek değer üretme kısıtı yoktur.

"Ortalama maaşı 42000'i geçen bölümlerin ortalama hoca maaşları" daha önce `group by ... having` ile yazılmıştı. Aynı sorgu `from` içinde alt sorguyla şöyle yazılır (ekrandan, 00:25:00):

```sql
select dept_name, avg_salary
from ( select dept_name, avg (salary) as avg_salary
       from instructor
       group by dept_name)
where avg_salary > 42000;
```

İç sorgu bölümlere göre gruplayıp her bölümün ortalama maaşını içeren geçici bir tablo üretir. Dış sorgu bu tablo üzerinde `where` ile filtre yapar. Slaytta belirtildiği gibi `having` kullanmaya gerek kalmaz; `having` kullanmak zorunlu bir deyim değildir. Hoca iki sorgunun maliyetinin de, düşünülmesinin de hemen hemen aynı olduğunu, hangisine yatkınsa onun kullanılabileceğini söyledi.

Dış sorguda kullanılabilmesi için iç sorgudaki ortalamanın adlandırılması (`as avg_salary`) gerekir. Slayttaki ikinci yazımda adlandırma iç sorgunun dışında, geçici tablonun şemasıyla birlikte yapılır:

```sql
select dept_name, avg_salary
from ( select dept_name, avg (salary)
       from instructor
       group by dept_name)
       as dept_avg (dept_name, avg_salary)
where avg_salary > 42000;
```

Hocaya göre bu yazım mantıksal olarak yeni bir şey yapmaz, yalnız geçici tabloya ve niteliklerine ad verir; büyük sorgularda yararlı olabilir.

### 11.2 with deyimi

Slayta göre `with` deyimi, tanımı yalnız `with`'in geçtiği sorguda geçerli olan geçici bir ilişki tanımlamanın yolunu sağlar (ekrandan, 00:30:00). Hoca bunun, geçici tabloları açıkça oluşturup onlar üzerinde sorgu yazmak olduğunu söyledi. Bir değişken tanımlanır, ama bu değişken bir tablodur; sonra asıl sorguda kullanılır. Bu iç içe sorgu değildir.

Görünüm (view) de benzer bir iş görür ama kaydedilir: `create view` ile verilen ad ve şema saklanır ve başka sorgularda kullanılabilir. `with` ile tanımlanan tablo ise sorgu bitince kaybolur. Normal görünümler yalnız şemayı (tanımı) saklar; verinin kendisini de saklayan materialized view gibi türler ileride görülecekti.

"En yüksek bütçeye sahip bölümler" (ekrandan, 00:30:00):

```sql
with max_budget (value) as
     (select max(budget)
      from department)
select department.name
from department, max_budget
where department.budget = max_budget.value;
```

Hoca sorunun dikkatle okunmasını istedi: sorulan en yüksek bütçenin değeri değil, her bölümün en yüksek bütçesi de değil; en yüksek bütçeye sahip bölüm ya da bölümlerdir (birden çok olabilir). Önce `department` tablosundaki bütün bölümler arasında en yüksek bütçe bulunur ve `max_budget` adlı geçici tabloya konur. Bu örnekte tablo tek bir skaler değer içerir ama böyle olmak zorunda değildir. Sonra `department` tablosu bu geçici tabloyla birleştirilir; birleştirme koşulu bir yabancı anahtar eşitliği değil, bütçenin en yüksek değere eşit olmasıdır.

Hoca `with` kullanımının çok yaygın olduğunu, normal programlama dillerindeki gibi önce değişkenler tanımlanıp sonra kullanıldığını söyledi. Karmaşık sorgularda üç-dört `with` tanımıyla geçici tablolar adım adım tanımlanıp en sonda asıl sorgu yazılır. İç içe sorgulara göre okuması da yazması da daha kolaydır.

> **Ders sonrası not:** Slayttaki sorguda `select department.name` yazıyor; kitabın şemasında `department` tablosunun niteliği `dept_name`'dir. Bu büyük olasılıkla slayttaki bir yazım kaymasıdır; doğrusu `select department.dept_name` olmalıdır.

### 11.3 with ile karmaşık sorgu

"Toplam maaşı, bütün bölümlerin toplam maaşlarının ortalamasından büyük olan bölümler" (ekrandan, 00:35:00):

```sql
with dept_total (dept_name, value) as
     (select dept_name, sum(salary)
      from instructor
      group by dept_name),
dept_total_avg(value) as
     (select avg(value)
      from dept_total)
select dept_name
from dept_total, dept_total_avg
where dept_total.value > dept_total_avg.value;
```

İki `with` tanımı virgülle ayrılır. Maaş `instructor` tablosundadır. Önce `dept_total` ile bölümlere göre gruplanıp her bölümün toplam maaşı bulunur. Sonra `dept_total_avg` ile bu toplamların ortalaması (tek bir değer) bulunur. Son olarak toplamı bu ortalamadan büyük olan bölümler seçilir.

Hoca ince noktayı vurguladı: istenen, her bölümdeki maaşların ortalaması değil, bölüm toplam maaşlarının ortalamasıdır. Ne gruplamadan maaşı ortalamanın üstünde olan hocalar ne de ortalama maaşı ortalamanın üstünde olan bölümler aranıyor; toplam maaşı, toplamların ortalamasından fazla olan bölümler aranıyor. Bu yüzden bölüme göre gruplamak gerekir.

**Soru (öğrenci):** Bu sorgu tek bir `with` ile yazılamaz mı? **Cevap:** Hoca olabileceğini, tek bir `with`'ten sonra tek sorguda yapılabileceğini düşündüğünü, ama denemek gerektiğini söyledi. Bu adım adım yazımın hem yazmak hem okumak için açık ve kullanışlı bir şablon olduğunu ekledi. `with` hiç kullanılmadan da yazılabilir ama görüntü karışık, anlaşılması ve yazılması zor olur.

Örnek `instructor` tablosunda bölüm toplamları Biology 72000, Comp. Sci. 232000, Elec. Eng. 80000, Finance 170000, History 122000, Music 40000, Physics 182000'dir. Ortalamaları $898000/7 \approx 128286$'dır; bu ortalamayı geçen bölümler Comp. Sci., Finance ve Physics'tir (ara adım eklendi; python/sqlite3 ile doğrulandı).

### 11.4 Skaler alt sorgu

Skaler alt sorgu, tek bir değer beklenen yerde kullanılan alt sorgudur (ekrandan, 00:40:00). Genelde `count` gibi kümeleme fonksiyonlarıyla yazılır; tek değer döndürmezse anlamı da olmaz.

"Her bölümü, o bölümdeki hoca sayısıyla birlikte listele":

```sql
select dept_name,
       ( select count(*)
         from instructor
         where department.dept_name = instructor.dept_name)
       as num_instructors
from department;
```

Hoca bunun `with` ya da görünümle de yazılabileceğini, ama en kompakt yazımın bu olduğunu söyledi. Bu da ilişkili bir yapıdır: `department` tablosundaki her bölüm iç sorguya gönderilir, `instructor` tablosunda o bölümdeki hocalar sayılır ve tek bir skaler değer çıkar. Böylece bölüm adı ile o bölümdeki hoca sayısı birlikte bulunur. Slayta göre alt sorgu birden fazla satır döndürürse çalışma zamanı hatası oluşur.

Hoca aynı sorgunun `group by` ile de yazılabileceğini, ama ilk aklına gelen basit yazımın doğru olmadığını fark ettiğini söyledi; alternatifleri düşünmek bazen kolay değildir.

> **Ek bilgi (derste anlatılmadı):** `group by` ile yazımda `department` ile `instructor` tablolarını yalnız iç birleştirmeyle birleştirmek, hiç hocası olmayan bölümleri sonuçtan düşürür; skaler alt sorgu ise bu bölümler için 0 döndürür. Aynı sonucu `group by` ile almak için büyük olasılıkla dış birleştirme (`left outer join`) ve `count(instructor.ID)` gerekir.

## 12. Veritabanında Değişiklik: delete, insert, update

### 12.1 Silme

`delete from instructor` şemayı silmez, yalnız tablodaki bütün verileri siler. Bir `where` yüklemiyle yalnız koşulu sağlayan satırlar silinebilir.

Watson binasında yer alan bölümlerdeki hocaların silinmesi örneğinde, silme koşulunda `in`, `some`, `all` gibi küme üyeliği ve küme karşılaştırması işlemlerinin yaygın olarak kullanıldığı görüldü: koşulu sağlayan bölümlerin hocaları silinir. `where` içinde `and` ile başka koşullar da eklenebilir.

"Maaşı hocaların ortalama maaşından düşük olan bütün hocaları sil" örneği dikkat gerektirir (ekrandan, 00:45:00):

```sql
delete from instructor
where salary < (select avg (salary)
                from instructor);
```

**Soru:** Bu sorguda bir sorun görüyor musunuz? **Cevap:** `instructor` tablosundan satırlar silindikçe ortalama maaş değişir. Satırlar tek tek silinirken ortalama her seferinde yeniden hesaplansaydı, ortalamanın altındaki ilk kişi silinince ortalama yükselir, yeni kişiler ortalamanın altına düşer ve beklenenden fazla kişi silinirdi.

SQL'in kullandığı çözüm (slayttan):

1. Önce `avg(salary)` hesaplanır ve silinecek bütün satırlar bulunur.
2. Sonra bulunan bütün satırlar silinir; ortalama yeniden hesaplanmaz ve satırlar yeniden test edilmez.

> **Ders sonrası not:** Hoca önce, dinamik işlenseydi "daha az kişinin silineceğini" söyledi, sonra kendini düzelterek "beklenenden fazla kişinin silineceğini" belirtti. Doğrusu ikincisidir: ortalamanın altındakiler silindikçe ortalama yükselir ve daha çok satır koşulu sağlar. Örnek tabloda ortalama $74833$'tür; doğru işleyişte 5 hoca silinir ve 7 hoca kalır (python/sqlite3 ile doğrulandı).

Bir öğrenci, dinamik işlenseydi sonunda tek kişi kalacağını önerdi. Hoca bundan emin olamadığını, sistemin iç işleyişiyle ilgili olduğu için bunu test etmenin mümkün olmayabileceğini söyledi.

### 12.2 Ekleme

Ekleme `insert into <tablo adı> values (...)` biçimindedir; `insert into table` yazılmaz, tablonun adı yazılır. Değerler şemadaki sırayla verilmelidir. Okuma kolaylığı için tablo adından sonra nitelik adları da parantez içinde yazılabilir; o zaman değerler bu sıraya uymalıdır. Slayttaki bir örnekte bir öğrenci kaydı, toplam kredisi `null` girilerek eklenmişti.

Başka bir tablodan, koşulu sağlayan satırlar da eklenebilir (ekrandan, 00:50:00):

```sql
insert into instructor
    select ID, name, dept_name, 18000
    from student
    where dept_name = 'Music' and total_cred > 144;
```

Slayttaki soru: Music bölümünde 144'ten fazla kredi almış her öğrenciyi, 18000 maaşla Music bölümünde hoca yap. Öğrenciler mezun olmuş ve başlangıç maaşıyla hoca yapılmış gibi düşünülebilir. `student` tablosunda `ID`, `name`, `dept_name`, `tot_cred`, `instructor` tablosunda `ID`, `name`, `dept_name`, `salary` vardır; `tot_cred` yerine sabit maaş yazılarak şemalar uyumlu hale getirilir.

> **Ders sonrası not:** Hoca anlatırken kredi sınırını "244" dedi; slayttaki değer 144'tür.

Hoca bunun bir kopyalama olduğunu, taşıma olmadığını vurguladı. Tek sorguda taşıma yapılamaz: kopyaladıktan sonra aynı koşulu sağlayanları `student` tablosundan ikinci bir sorguyla silmek gerekir. SQL'de "move" diye bir işlem yoktur.

Slayta göre `select from where` ifadesi, sonuçlarından herhangi biri ilişkiye eklenmeden önce tamamen değerlendirilir. Aksi halde şu tür sorgular sorun çıkarırdı:

```sql
insert into table1 select * from table1
```

**Soru:** Bu sorgu ne sorun çıkarırdı? **Cevap:** Eklenen her satır yeniden okunup tekrar eklenirdi; 30 satır 31, 32 ... olur ve sonsuz döngü oluşurdu. Gerçekte önce 30 satır geçici olarak alınır, sonra bunlar eklenir. Bir öğrencinin önerdiği birincil anahtar meselesi de doğrudur: tabloda `ID` gibi bir birincil anahtar tanımlıysa aynı satırları tekrar eklemek zaten birincil anahtar ihlaline yol açar ve işlem yapılmaz.

### 12.3 Güncelleme

Slayttaki örnekler (ekrandan, 00:55:00):

```sql
-- Bütün hocalara %5 zam
update instructor
   set salary = salary * 1.05;

-- 70000'den az kazananlara %5 zam
update instructor
   set salary = salary * 1.05
   where salary < 70000;

-- Ortalamanın altında kazananlara %5 zam
update instructor
   set salary = salary * 1.05
   where salary < (select avg (salary)
                   from instructor);
```

**Soru:** Birinci sorguda bir sorun ihtimali var mı? **Cevap:** Yok; koşul olmadığı için bir tehlike yoktur.

**Soru:** İkinci sorguda? **Cevap:** Tehlike vardır: zam alan bir hocanın maaşı hâlâ 70000'in altındaysa yeniden zam alabilirdi. Ama sistem böyle çalışmaz; önce koşulu sağlayanları bulur, sonra onlara bir kez %5 zam yapar. Üçüncü sorguda da aynı durum vardır.

Sonraki örnek: maaşı 100000'den fazla olanlara %3, diğerlerine %5 zam. Bu iki ayrı `update` ifadesiyle yazılırsa sıra önemlidir. Önce 100000'in üstündekilere %3 zam yapılmalı, sonra 100000 ve altındakilere %5. Ters sırada yapılırsa %5 zamla 100000'i geçen hocalar ikinci ifadenin koşulunu da sağlar ve bir de %3 zam alırlardı. Hoca burada sonsuza gitme sorunu olmadığını (sistem buna izin vermez), ama istenen şeyin yapılmaması sorunu olduğunu söyledi.

Slayta göre bu iş `case` ifadesiyle daha iyi yapılır. Hoca `case`'i bir koşul deyimi (conditional clause) olarak tanıttı: maaş 100000 veya altındaysa 1.05 ile, değilse 1.03 ile çarpılır. Tek ifadede bütünleşik yazmak daha doğrudur, sıra sorunu ortadan kalkar; iki ayrı ifadeyle yazmak ise biraz "sakar" ve kırılgandır.

<!-- BELİRSİZ: İki ayrı update ifadesinin ve case ile yazılan sorgunun slayt karesi yok; yazım altyazıdan kuruldu, kod verilmedi. -->

### 12.4 Skaler alt sorguyla güncelleme: tot_cred

"Bütün öğrenciler için `tot_cred` değerini yeniden hesapla ve güncelle" (ekrandan, 01:00:00):

```sql
update student S
set tot_cred = (select sum(credits)
                from takes, course
                where takes.course_id = course.course_id and
                      S.ID= takes.ID and
                      takes.grade <> 'F' and
                      takes.grade is not null);
```

Hoca önce bu güncellemenin neden gerektiğini tartıştı. Öğrencinin toplam kredisi, aldığı ve geçtiği derslerin kredilerinin toplamına eşit olmayabilir. `tot_cred` aslında diğer tablolardan çıkarılabilen, türetilmiş (derived) bir niteliktir; ders alınıp geçildikçe artar. Bu bilgiyi ayrıca saklamak tutarsızlık riskini doğurur ve bu yüzden belli zamanlarda böyle bir güncellemeyle yeniden hesaplanması gerekir.

Sorgu yine ilişkilidir: her öğrenci (`S`) için o öğrencinin aldığı dersler `student`, `takes` ve `course` tabloları birleştirilerek bulunur. Notu `F` olmayan ve `null` olmayan dersler geçilmiş sayılır (notu `null` olan ders henüz devam ediyordur, notu belli değildir). Bu derslerin kredileri toplanır; bu, not ortalaması değil toplam kredidir.

Slayttaki notlar:

- Hiç ders almamış öğrencilerde `tot_cred` `null` olur.
- Bunu önlemek için `sum(credits)` yerine şu kullanılabilir:

```sql
case
    when sum(credits) is not null then sum(credits)
    else 0
end
```

Hoca bu güncellemenin dönem sonunda çalıştırılması gerektiğini, ya da bir öğrencinin notu girildiğinde (`null`'dan farklı olduğunda) sistemin bir tetikleyiciyle (trigger) bu toplamı otomatik güncellemesi gerektiğini söyledi. Tetikleyiciler ve saklı yordamlar (stored procedure) ileride işlenecekti; bu güncelleme onların bir alt yapı taşıdır.

## Örnek Sorular

**Soru 1** (ekrandan, 02:05:00): Aşağıdaki ifadelerin doğruluk değerlerini bulun: `5 < some {0, 5, 6}`, `5 < some {0, 5}`, `5 = some {0, 5}`, `5 <> some {0, 5}`.

> **Çözüm:** Doğru (5 < 6), yanlış, doğru (5 = 5), doğru (0 ≠ 5). Buradan `= some` ≡ `in` ama `<> some` $\not\equiv$ `not in` sonucu çıkar.

**Soru 2** (ekrandan, 02:10:00): Aşağıdaki ifadelerin doğruluk değerlerini bulun: `5 < all {0, 5, 6}`, `5 < all {6, 10}`, `5 = all {4, 5}`, `5 <> all {4, 6}`.

> **Çözüm:** Yanlış, doğru, yanlış, doğru (5 ≠ 4 ve 5 ≠ 6). Buradan `<> all` ≡ `not in` ama `= all` $\not\equiv$ `in` sonucu çıkar.

**Soru 3** (derste sözlü, 01:42:21): Örnek `instructor` tablosu maaşa göre gruplansa kaç grup çıkar?

> **Çözüm:** 12 maaştan yalnız 80000 iki kez geçer; 11 grup çıkar.

**Soru 4** (derste sözlü, 01:35:03): Spring 2018'de ders veren hocaları sayarken `count(distinct ID)` yazmak neden gerekir?

> **Çözüm:** `teaches` tablosunun anahtarı `ID`, `course_id`, `sec_id`, `semester` ve `year`'dan oluşur; bir hoca aynı dönemde birden çok şube verebileceği için aynı `ID` birden çok kez geçer.

**Soru 5** (derste sözlü, 00:44:27): `delete from instructor where salary < (select avg(salary) from instructor);` sorgusunda nasıl bir sorun olabilir ve SQL bunu nasıl çözer?

> **Çözüm:** Satırlar silindikçe ortalama yükselir; her silmede yeniden hesaplansaydı beklenenden fazla satır silinirdi. SQL önce ortalamayı hesaplayıp silinecek satırları belirler, sonra hepsini siler.

**Soru 6** (ekrandan, 00:50:00): `insert into table1 select * from table1` sorgusu, `select` kısmı ekleme başlamadan önce tamamen değerlendirilmeseydi ne sorun çıkarırdı?

> **Çözüm:** Eklenen satırlar yeniden okunup tekrar eklenir ve sonsuz döngü oluşurdu. Tabloda birincil anahtar varsa ayrıca birincil anahtar ihlali oluşur.

**Soru 7** (derste sözlü, 00:55:15): Maaşı 100000'den fazla olanlara %3, diğerlerine %5 zam iki ayrı `update` ile yapılacaksa hangi sıra doğrudur?

> **Çözüm:** Önce 100000'in üstündekilere %3 zam yapılmalıdır. Ters sırada, %5 zamla 100000'i geçen hocalar bir de %3 zam alırdı. En sağlam yol ikisini `case` ile tek ifadede yazmaktır.

**Soru 8** (derste sözlü, 00:19:21): "2017'de en fazla bir kez açılan dersler" sorgusunu `unique` kullanmadan `group by` ve `count` ile yazın.

> **Çözüm (derste verilmedi):** `section` tablosunda 2017 şubeleri derse göre gruplanıp birden fazla şubesi olanlar dışlanır. 2017'de hiç açılmayan dersler de `unique`'in tanımına göre (boş küme tekrar içermez) sonuca girdiği için `course` tablosundan başlanır:
>
> ```sql
> select course_id
> from course
> where course_id not in (select course_id
>                         from section
>                         where year = 2017
>                         group by course_id
>                         having count(*) > 1);
> ```

## Dersin Toparlaması

Bu derste SQL'in tek tablo sorgularından iç içe sorgulara ve veritabanında değişiklik komutlarına geçildi. Önce `from` deyiminin Kartezyen çarpım anlamı, `like`, `order by` ve `distinct`'in maliyeti, küme işlemleri ve `null` tekrar edildi. Ardından kümeleme fonksiyonlarının her zaman bir grup üzerinde çalıştığı, `group by` ile grupların nasıl oluşturulduğu, `select` listesinde nelerin yazılabileceği ve `having`'in gruplar üzerinde bir filtre olduğu işlendi. İç içe sorgularda `in`/`not in` ile küme üyeliği, `some`/`all` ile küme karşılaştırması, `exists`/`not exists` ile ilişkili alt sorgular, "bütün" içeren sorguların `not exists ... except` şablonu, `unique`, `from` içinde alt sorgular, `with` deyimi ve skaler alt sorgular görüldü. Son olarak `delete`, `insert` ve `update` komutlarında SQL'in etkilenecek satırları önce belirleyip sonra işlem yaptığı ve birden çok güncellemede `case` kullanmanın önemi ele alındı.

Hoca bu yapıların orta-ileri düzey olduğunu, her birinin çok sayıda sorgu üzerinde ve alternatif yazımlarıyla makine başında denenerek pekiştirilmesi gerektiğini söyledi. Sonraki derste SQL'de birleştirmeye (join) ve türevlerine geçilecek; türetilmiş niteliklerin otomatik güncellenmesi ise ileride tetikleyiciler ve saklı yordamlarla ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
