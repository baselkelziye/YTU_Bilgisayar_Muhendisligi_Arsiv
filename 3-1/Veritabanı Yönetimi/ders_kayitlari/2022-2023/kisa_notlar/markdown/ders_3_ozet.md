# Ders 3 Çalışma Özeti

<!-- Kayıt iki parçadan oluşuyor ve parçalar ters sırada birleşmiş. Kaydın ikinci yarısı (yaklaşık 01:05-02:12) dersin ilk bölümü, ilk yarısı (00:00-01:03) aradan sonraki ikinci bölümüdür. Bu özet dersin gerçek anlatım sırasını izler. -->

## Genel Konular

- SQL'in genel yapısının tekrarı
  - SQL iki alt dilden oluşur: veri tanımlama dili (DDL; şema, tip ve kısıt tanımlama, `alter table`, `drop table`) ve veri işleme dili (DML; sorgu, ekleme, silme, güncelleme).
  - Gösterilen komutlar standarttır; veritabanları çoğunlukla standarda uyar ama kendi uzantılarını (extension) ekleyebilir. Bir komutun her veritabanında çalışması garanti değildir.
  - Temel sorgu yapısı `select A1, ..., An from r1, ..., rm where P` biçimindedir. Asıl yük `from` (tabloların açılıp taranması) ve `where` (yüklemin değerlendirilmesi) kısmındadır; `select` yalnız sonuçtaki nitelikleri seçer.
  - Sorgu işlenirken `from` altındaki tabloların bütün satırları taranır (enumeration), yüklemden geçenler çıktıya yazılır. `select 'A' from instructor` sorgusunun tablodaki satır sayısı kadar `A` basması, arkada bir iterasyon olduğunu gösterir.
- `from` deyimi ve Kartezyen çarpım
  - `from instructor, teaches` iki tablonun Kartezyen çarpımını üretir (ekrandan, 01:20:00). Ortak nitelikler tablo adıyla ayrılır (`instructor.ID`).
  - Kartezyen çarpım tek başına anlamlı değildir; iki tablonun niteliklerini karşılaştıran bir `where` koşuluyla (birleştirme koşulu) birlikte kullanılır. Bu, ilişkisel cebirdeki seçme işlemine karşılık gelir.
  - Yeniden adlandırma: `instructor as T` ya da `as` olmadan `instructor T`.
  - İşlem sırası: önce `from`, sonra `where`, en son `select`.
- Özyinelemeli sorgu örneği
  - Bir kişinin yöneticisi tek birleştirmeyle, yöneticisinin yöneticisi iki birleştirmeyle bulunur. Bir kişinin bütün yöneticileri ya da herkesin yönetici listesi ise özyinelemeli (recursive) sorgu gerektirir; bu konu dersin kapsamı dışında bırakıldı.
- Metin işlemleri (`like`)
  - `%` herhangi bir alt dizgiyle, `_` tek bir karakterle eşleşir (ekrandan, 01:25:00).
  - `where name like '%dar%'` adında "dar" geçen hocaları bulur. `%` karakterinin kendisini aramak için kaçış karakteri tanımlanır: `like '100 \%' escape '\'`.
- `order by` ve `distinct` maliyeti
  - Sıralama maliyetli bir işlemdir: bellekte $O(n \log n)$. Filtresiz büyük bir tabloyu sıralamak pahalıdır; filtreden geçen birkaç on satırı sıralamak ucuzdur.
  - `distinct` tekrarları bulmak için ya sıralama ya da hash kullanır. `order by` zaten sıraladıysa tekrarlar yan yana gelir ve `distinct` ek maliyet getirmez.
  - Bu tür veritabanı algoritmaları genel olarak ya sıralama esaslı ya da hash esaslıdır.
- Küme işlemleri ve `null`
  - `union`, `intersect`, `except` tekrarları otomatik atar; tekrarların kalması için `union all`, `intersect all` yazılır. İşlenen tabloların tip uyumlu (type compatible) olması gerekir.
  - `null` içeren ifadeler çoğunlukla bilinmeyen sonuç verir (`5 + null`, `null = null`). Ama `false and null` gibi bazı durumlarda sonuç belirlidir (`false`).
- Kümeleme (aggregate) fonksiyonları
  - `avg`, `min`, `max`, `sum`, `count` bir grup üzerinde çalışır ve tek bir (skaler) değer döndürür.
  - `group by` yoksa bütün tablo (ya da `where` filtresinden geçen satırların hepsi) tek bir gruptur.
  - `count(distinct ID)`: `teaches` tablosunun anahtarı hoca ID'sinin yanında ders, şube, dönem ve yılı da içerdiği için bir hoca birden çok kez geçebilir; hocaları bir kez saymak için `distinct` gerekir (ekrandan, 01:35:00).
  - `count(*)` tablodaki toplam satır sayısını verir.
- `group by`
  - Gruplama niteliğinde aynı değere sahip satırlar aynı gruba düşer. `instructor` tablosu `dept_name`'e göre 7 gruba ayrılır ve her grup için bir ortalama maaş çıkar (ekrandan, 01:40:00).
  - Gruplamalı bir sorguda `select` listesine gruplama niteliği dışında yalnız kümeleme fonksiyonları yazılabilir. `select dept_name, salary, avg(salary)` hatalıdır, çünkü grup içindeki tek tek maaşlar artık belirli değildir.
  - `group by A, B` ile `group by B, A` aynı grupları oluşturur.
- `having`
  - `having`, grupların üzerine uygulanan bir filtredir; `where` ise gruplar oluşmadan önce satırlara uygulanır. `having` ancak `group by` ile kullanılır (ekrandan, 01:45:00).
  - İşlem sırası: `from`, `where`, `group by`, `having`, `select`.
- İç içe sorgular (nested subqueries)
  - Alt sorgu `from` içinde geçerli bir sorgu olarak, `where` içinde `B <işlem> (alt sorgu)` biçiminde, `select` içinde ise tek değer üreten (skaler) bir sorgu olarak kullanılabilir (ekrandan, 01:50:00).
  - Kullanım sıklığı: en çok `where`, sonra `from`, en az `select` içinde.
- Küme üyeliği (`in`, `not in`)
  - Fall 2017 ve Spring 2018'de açılan dersler `in` ile, Fall 2017'de açılıp Spring 2018'de açılmayan dersler `not in` ile bulunur (ekrandan, 01:55:00). İç sorgu bir kez çalışır ve statik bir küme oluşturur; dış sorgunun her satırı bu kümede aranır (probing).
  - `intersect`, `in` ve birleştirme ile yazılan sorguların hepsi birleştirme maliyetindedir; sorgu iyileştirici (optimizer) bunları zaten en uygun biçime getirir.
- Küme karşılaştırması (`some`, `all`)
  - `F <comp> some r` en az bir $t \in r$ için `F <comp> t` doğruysa doğrudur (ekrandan, 02:05:00). `F <comp> all r` her $t \in r$ için doğruysa doğrudur (ekrandan, 02:10:00).
  - `= some` `in` ile aynıdır ama `<> some` `not in` değildir. `<> all` `not in` ile aynıdır ama `= all` `in` değildir.
- `exists` ve ilişkili (correlated) alt sorgular
  - `exists r` ancak ve ancak $r \neq \emptyset$; `not exists r` ancak ve ancak $r = \emptyset$ (ekrandan, 00:15:00).
  - İlişkili alt sorguda dış sorgunun her satırı iç sorguya gönderilir ve iç sorgu o satıra göre yeniden değerlendirilir. Dış sorgudaki takma ad (`S`) ilişki adı (correlation name), iç sorgu ilişkili alt sorgudur (ekrandan, 00:05:00).
- "Hepsi" türü sorgular (`not exists` ve `except`)
  - Biyoloji bölümünün bütün derslerini almış öğrenciler: Biyoloji derslerinden öğrencinin aldığı dersler çıkarılınca geriye bir şey kalmıyorsa öğrenci hepsini almıştır. Bu, ilişkisel cebirdeki bölme (division) işlemine karşılık gelir.
- `unique`
  - Alt sorgunun sonucunda tekrar yoksa doğrudur. 2017'de en fazla bir kez açılan dersleri bulmakta kullanılır (ekrandan, 00:20:00).
- `from` içinde alt sorgu
  - Önce gruplayan bir alt sorgu yazılıp `from` içine konursa, `having` yerine dış sorguda `where` kullanılabilir. Ortaya çıkan geçici tablonun nitelikleri adlandırılmalıdır (ekrandan, 00:25:00).
- `with` deyimi
  - Yalnız o sorgu içinde geçerli olan geçici bir ilişki tanımlar (ekrandan, 00:30:00). Görünüm (view) ise kalıcı olarak saklanır.
  - En yüksek bütçeli bölümler ve toplam maaşı, bölüm toplam maaşlarının ortalamasından büyük olan bölümler `with` ile adım adım yazılır (ekrandan, 00:35:00).
- Skaler alt sorgu
  - Tek değer beklenen yerde kullanılır. Her bölümle birlikte o bölümdeki hoca sayısı `select` içinde ilişkili bir `count(*)` alt sorgusuyla bulunur. Alt sorgu birden fazla satır döndürürse çalışma zamanı hatası oluşur (ekrandan, 00:40:00).
- Veritabanında değişiklik: `delete`, `insert`, `update`
  - `delete from instructor` şemayı değil yalnız verileri siler; `where` ile koşullu silinir.
  - Ortalamanın altında maaş alanları silerken SQL önce ortalamayı hesaplar ve silinecek bütün satırları bulur, sonra hepsini siler (ekrandan, 00:45:00).
  - `insert into ... select ...` sorgusunda `select` kısmı ekleme başlamadan önce tamamen değerlendirilir; bu yüzden `insert into table1 select * from table1` sonsuz döngüye girmez (ekrandan, 00:50:00).
  - `update` de koşulu sağlayan satırları önce belirler, sonra günceller. Birden fazla güncelleme ifadesinde sıra önemlidir; `case` ile tek ifadede yazmak daha güvenlidir (ekrandan, 00:55:00).
  - `tot_cred` değeri, öğrencinin geçtiği derslerin kredileri toplanarak ilişkili bir skaler alt sorguyla güncellenir (ekrandan, 01:00:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Gruplamalı sorguda `select` listesi
  - Gruplama niteliği dışında bir niteliği kümeleme fonksiyonu olmadan `select`'e yazmak tamamen yanlıştır; hoca bunu "çok önemli" diye vurguladı.
- Yeni bir deyim geldiğinde işlem sırasını yeniden düşünmek
  - `from`, `where`, `group by`, `having`, `select` sırası, bir adın (ör. `avg_salary`) nerede kullanılabileceğini belirler. PostgreSQL `having` içinde `select`'teki takma adı kabul edebilir ama bu garanti değildir.
- `some` ve `all`'ın tersleri
  - Tersten düşünmek yanıltıcıdır: `<> some` `not in` değildir, `= all` `in` değildir. `some` ile "eşit değil", `all` ile "eşit" kullanmak çoğu zaman yanlıştır.
- "Hepsi" sorgularının şablonu
  - `in` ya da tek bir birleştirmeyle yazılamaz. `not exists (... except ...)` şablonu anlaşılırsa benzer sorgular bu şablonla yazılabilir. Alternatif olarak iç içe iki `not exists` de kullanılabilir.
- Değişiklik komutlarında anlık görüntü (snapshot)
  - Silme, ekleme ve güncellemede koşulu sağlayan satırlar önce belirlenir. Aksi halde koşul işlem sırasında değişir ve beklenmeyen sonuçlar çıkar.
- Türetilmiş nitelik saklamanın yükü
  - `tot_cred` başka tablolardan hesaplanabilen bir niteliktir. Saklanırsa tutarsızlık oluşabilir ve güncel tutulması gerekir; bunu otomatikleştiren tetikleyiciler (trigger) ileride işlenecek.
- Pratik yapma
  - Hoca her sorgunun alternatif yazımlarını (birleştirme, `group by`/`count`, `with`) makine başında denemeyi ve sorguyu cevabına bakmadan yazmayı önerdi.

## Kısa Tekrar Notları

- `from` içinde virgülle ayrılmış tablolar Kartezyen çarpımdır; anlamlı sonuç için `where` içinde birleştirme koşulu gerekir.
- `like`: `%` herhangi bir alt dizgi, `_` tek karakter; `escape` ile kaçış karakteri tanımlanır.
- Sıralama $O(n \log n)$; `distinct` sıralama ya da hash ile bulunur, `order by` sonrası ek maliyeti azdır.
- `union`/`intersect`/`except` tekrarları atar; `all` ile tekrarlar korunur.
- Kümeleme fonksiyonu bir grup üzerinde tek değer üretir; `group by` yoksa grup bütün tablodur.
- `having` gruplara, `where` satırlara uygulanır. Sıra: `from` → `where` → `group by` → `having` → `select`.
- Alt sorgu `from`, `where` ve (skaler olarak) `select` içinde kullanılabilir.
- `= some` ≡ `in`, `<> all` ≡ `not in`; `<> some` $\not\equiv$ `not in`, `= all` $\not\equiv$ `in`.
- `exists r` ⇔ $r \neq \emptyset$; ilişkili alt sorgu dış sorgunun her satırı için yeniden değerlendirilir.
- "Hepsini almış" sorgusu: `not exists (tüm dersler except öğrencinin aldığı dersler)`; ilişkisel cebirde bölme.
- `unique`: alt sorgu sonucunda tekrar yoksa doğru.
- `with`: yalnız o sorguda geçerli geçici ilişki; görünüm kalıcıdır.
- Skaler alt sorgu birden fazla satır döndürürse çalışma zamanı hatası verir.
- `delete`/`insert`/`update` önce etkilenecek satırları belirler, sonra işlemi uygular.
- Birden fazla `update` ifadesinde sıra önemlidir; `case` ile tek ifadede yazmak daha güvenlidir.

## Detaylı Açıklamalar

- Kartezyen çarpım ve birleştirme
  - `select * from instructor, teaches` her hoca ile her ders verme kaydını eşleştirir ve iki tablonun bütün niteliklerini içeren satırlar üretir (ekrandan, 01:20:00). Bir hocanın kendisiyle ilgisiz kayıtlarla da eşleşmesi bu çarpımı tek başına anlamsız kılar. Anlamlı eşleşmeler, iki tablonun niteliklerini birbiriyle karşılaştıran bir `where` yüklemiyle seçilir; bir niteliği bir değerle değil, iki tablodaki iki niteliği birbiriyle karşılaştıran bu yüklem birleştirme koşuludur.
- `order by` ve `distinct`
  - Hoca sorguların maliyetini düşünmeyi önerdi. Büyük bir `instructor` tablosundaki bütün adları sıralamak pahalıdır. Kullanıcı sorguları ise çoğunlukla bir filtreden geçen birkaç on satır döndürür; bunlar bellekte hızla sıralanır. `distinct` yalnız kullanıldığında tekrarları bulmak için sıralama, hash ya da karesel karşılaştırma gerekir. Önce `order by` uygulanmışsa aynı değerler yan yana geldiği için `distinct` neredeyse bedavadır. Hash kullanıldığında aynı değerler aynı kovaya düşer ve tekrar orada yakalanır.
- Kümeleme fonksiyonları ve gruplama (ekrandan, 01:35:00 ve 01:40:00)

```sql
select avg(salary)
from instructor
where dept_name = 'Comp. Sci.';

select count(distinct ID)
from teaches
where semester = 'Spring' and year = 2018;

select count(*)
from course;

select dept_name, avg(salary) as avg_salary
from instructor
group by dept_name;
```

  - Örnek `instructor` tablosunda 12 hoca ve 7 bölüm vardır; `group by dept_name` 7 satır döndürür (ör. Comp. Sci. için 75000, 65000 ve 92000'in ortalaması 77333). Hoca maaşa göre gruplansa 80000 iki kez geçtiği için 11 grup çıkacağını söyledi; bu python/sqlite3 ile doğrulandı. `ID` zaten tekil olduğundan `ID`'ye göre gruplamanın anlamı yoktur.
- `having` (ekrandan, 01:45:00)

```sql
select dept_name, avg(salary) as avg_salary
from instructor
group by dept_name
having avg(salary) > 42000;
```

  - `having` içinde kümeleme fonksiyonu kullanılabilir. Gruplardan yalnız ortalama maaşı 42000'i geçenler seçilir.
- Küme üyeliği (ekrandan, 01:55:00)

```sql
select distinct course_id
from section
where semester = 'Fall' and year = 2017 and
      course_id not in (select course_id
                        from section
                        where semester = 'Spring' and year = 2018);
```

  - İç sorgu Spring 2018'de açılan derslerin statik kümesini bir kez oluşturur. Dış sorgudan gelen her ders bu kümede aranır ve kümede yoksa çıktıya yazılır. `in` kullanıldığında ise iki dönemde de açılan dersler bulunur.
  - Aynı ilkeyle adı Mozart ya da Einstein olmayan hocalar `name not in ('Mozart', 'Einstein')` ile bulunabilir. 10101 numaralı hocadan ders almış öğrenci sayısı ise `takes` satırlarının (ders, şube, dönem, yıl) dörtlüsünün `teaches` içinde aranmasıyla `count(distinct ID)` biçiminde bulunur; aynı sorgu birleştirmeyle daha kısa yazılabilir.
- Küme karşılaştırması
  - `salary > some (select salary from instructor where dept_name = 'Biology')` Biyoloji bölümündeki en az bir hocadan fazla kazanan hocaları, `> all` ise Biyoloji bölümündeki herkesten fazla kazanan hocaları verir.
  - Slayttaki örnekler (ekrandan, 02:05:00 ve 02:10:00): `5 < some {0,5,6}` doğru, `5 < some {0,5}` yanlış, `5 = some {0,5}` doğru, `5 <> some {0,5}` doğru (çünkü 0 ≠ 5). `5 < all {0,5,6}` yanlış, `5 < all {6,10}` doğru, `5 = all {4,5}` yanlış, `5 <> all {4,6}` doğru.
- İlişkili alt sorgu ile `exists` (ekrandan, 00:05:00)

```sql
select course_id
from section as S
where semester = 'Fall' and year = 2017 and
      exists (select *
              from section as T
              where semester = 'Spring' and year = 2018
                    and S.course_id = T.course_id);
```

  - `in` örneğinden farkı, iç sorgunun statik bir küme oluşturmaması, dış sorgudaki `S` satırına bağlı olarak her satır için yeniden değerlendirilmesidir. Arka planda aslında bir birleştirme yapılır.
- "Bütün Biyoloji derslerini almış öğrenciler"
  - Sorgu, her öğrenci için Biyoloji bölümünün bütün derslerinden (statik kısım) o öğrencinin aldığı dersleri (ilişkili kısım) çıkarır. Fark boşsa (`not exists`) öğrenci bütün Biyoloji derslerini almıştır; geriye bir ders kalıyorsa o dersi almamıştır.
  - <!-- BELİRSİZ: Bu sorgunun slaytı karelerde yok; kodun ayrıntısı genişletilmiş notta kitaptaki standart biçimiyle verildi. -->
- `with` ile karmaşık sorgu (ekrandan, 00:35:00)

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

  - Önce her bölümün toplam maaşı, sonra bu toplamların ortalaması bulunur; toplamı bu ortalamadan büyük olan bölümler seçilir. Hoca, sorulanın bölümlerin ortalama maaşı ya da tek tek maaşlar olmadığını, bölüm toplam maaşları olduğunu vurguladı. Örnek tabloda bu sorgu Comp. Sci., Finance ve Physics bölümlerini döndürür (python/sqlite3 ile denendi).
- Değişikliklerde değerlendirme sırası
  - Ortalamanın altındakiler silinirken her silmede ortalama yeniden hesaplansaydı, düşük maaşlılar silindikçe ortalama yükselecek ve beklenenden fazla hoca silinecekti. SQL bu yüzden önce ortalamayı hesaplayıp silinecek satırları belirler.
  - Maaşı 100000'in üstündekilere %3, diğerlerine %5 zam yapılırken önce %5'lik güncelleme yapılsaydı, 100000'in hemen altındaki bazı hocalar zamdan sonra 100000'i geçip ikinci kez zam alacaktı. Bu yüzden önce %3'lük güncelleme yapılır, ya da ikisi `case` ile tek ifadede yazılır.
- Türetilmiş `tot_cred` niteliği (ekrandan, 01:00:00)
  - `tot_cred`, `takes` ve `course` tablolarının birleştirilmesiyle, notu `F` olmayan ve `null` olmayan derslerin kredileri toplanarak bulunur. Hiç ders almamış öğrencide `sum` `null` döndüreceği için `case when sum(credits) is not null then sum(credits) else 0 end` kullanılabilir. Bu bilgi saklandığı için dönem sonunda ya da not girildiğinde (tetikleyiciyle) güncellenmelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
