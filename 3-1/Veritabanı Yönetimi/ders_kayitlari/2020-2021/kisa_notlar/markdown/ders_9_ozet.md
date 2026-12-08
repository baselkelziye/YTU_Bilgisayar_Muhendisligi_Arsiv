# Ders 9 Çalışma Özeti: Yetkilendirme (GRANT/REVOKE, Grant Diyagramları), Zorunlu Erişim Kontrolü, Örtülü Kanallar ve Veritabanı Programlamaya Giriş

## Genel Konular

- Yetkilendirme yöntemlerine dönüş
  - Takdire dayalı erişim kontrolü (discretionary): yetkiler tablolarla ilişkilidir, kullanıcıların güvenilir olduğu varsayılır, yetki bir kullanıcıdan diğerine devredilebilir, SQL tarafından doğrudan sağlanır ve esnektir.
  - Zorunlu erişim kontrolü (mandatory): yetkiler veriyle ilişkilidir, takdire dayalı yöntemin açıklarını (loophole) kapatır, askeri sistemler gibi yüksek güvenlik gerektiren yerlere uygundur, daha az esnektir. SQL gramerinde hazır yoktur; ek güvenlik yazılımıyla kurulur.
- SQL yetki türleri ve GRANT/REVOKE
  - Yetkiler: Select, Insert, Delete, Update, References, Usage, Trigger, Execute, Under.
  - Sözdizimi: `GRANT <yetki listesi> ON <veritabanı nesnesi> TO <kullanıcılar/roller>`; örnek: `GRANT select ON COURSE TO public` (ekrandan, 00:15:00).
  - Tablonun sahibi o tablo üzerindeki bütün yetkilere sahiptir ve bunları başkalarına verebilir. REVOKE verilen yetkiyi geri alır.
- Roller
  - Yetkiler genelde tek tek kullanıcılara değil rollere verilir; kullanıcı rollere atanır. Rol sayısı az, kullanıcı sayısı çoktur.
  - Birden çok rolü olan kullanıcının yetkileri, rollerinin yetkilerinin birleşimidir.
- İnce ayar (fine-tuning)
  - Sütun yetkileri: "ya hep ya hiç" yerine belirli niteliklere yetki verilir (ekrandan, 00:20:00):
    - `GRANT select(StudentId, grade) ON ENROLL TO dean, professor`
    - `GRANT update(Grade) ON ENROLL TO professor`
    - `GRANT insert(Sname, MajorId) ON STUDENT TO admissions`
  - Görünüm (view) yetkileri: satır düzeyinde kısıt gerekirse yetki view üzerinden verilir. `PROF_ENROLLMENTS` görünümü, `current_user` ile yalnız o profesörün şubelerindeki kayıtları seçer; select ve `update(Grade)` bu görünüm üzerinden verilir (ekrandan, 00:30:00).
  - `CurrYearGrades` görünümü yalnız bu yılın notlarını gösterir ve dekana bu görünüm üzerinden select verilir (ekrandan, 00:30:00).
- Kısıtlar üzerindeki yetkiler ve References
  - Kötü niyetli bir kullanıcı, tabloyu işe yaramaz hale getiren bir assertion tanımlayabilir; bu yüzden assertion ve yabancı anahtar tanımlamak da yetkiye bağlanmalıdır: `GRANT references ON STUDENT TO dean` (ekrandan, 00:35:00).
  - Select yetkisi yabancı anahtar tanımlamaya yetmez; References yetkisi gerekir.
- WITH GRANT OPTION ve grant diyagramları
  - `WITH GRANT OPTION` alınan yetkiyi başkasına devretme hakkı da verir; güçlü ve tehlikeli bir yetkidir.
  - Grant diyagramı düğümü: kullanıcı, yetki ve sahiplik durumu. `**` yetki sahiplikten gelir; `*` yetki başkasından grant option ile alınmıştır; yıldız yoksa yetki devredilemez (ekrandan, 01:05:00).
- REVOKE: CASCADE, RESTRICT ve GRANT OPTION FOR
  - CASCADE: geri alınan yetkiyle zincirleme verilmiş yetkiler de kalkar; sahibinden artık ulaşılamayan düğümler yetkiyi kaybeder.
  - RESTRICT: yetki başkalarına devredilmişse REVOKE reddedilir.
  - `REVOKE GRANT OPTION FOR ...`: yetki kalır, yalnız devretme hakkı alınır.
- Zorunlu erişim kontrolü ve Bell-LaPadula modeli
  - Her özne (kullanıcı, program) ve her nesne (tablo, kayıt) bir güvenlik seviyesi alır: TS > S > C > UC.
  - Okuma özelliği: $class(S) \ge class(O)$. Yazma özelliği (yıldız özelliği): $class(S) \le class(O)$. Bilgi düşük seviyeden yükseğe akmalıdır.
- Örtülü kanallar (covert channels)
  - Daha yüksek seviyedeki nesneler, istatistiksel veritabanları (OLAP) ve dağıtık veritabanları üzerinden bilgi çıkarımı.
- OLTP ve OLAP
  - OLTP: tek tek kayıtlara erişen nokta sorgular ("Who bought X?"), çok sayıda işlem, hızlı işleme, normalize veri, veri bütünlüğü öncelikli.
  - OLAP: raporlama ve analiz ("How many people bought X?"), büyük veri, yavaş sorgular, denormalize veri, istatistiksel (kümeleme) sorgular.
- Veritabanı programlamaya giriş
  - Temel adımlar: bağlantı aç, sorgu/güncelleme gönder, bağlantıyı kapat. Bağlantı havuzu (connection pooling).
  - Impedance uyumsuzluğu: SQL küme tabanlı, programlama dilleri tek kayıt/nesne tabanlıdır.
  - Üç yaklaşım: gömülü SQL, fonksiyon kütüphanesi (JDBC gibi API), tam teşekküllü yeni bir dil (saklı yordamlar).
  - Gömülü SQL: `EXEC SQL ... END-EXEC`, `:` ile başlayan paylaşılan değişkenler, `SQLCODE` ile hata kontrolü.

## Hocanın Özellikle Vurguladığı Kısımlar

- References ile Select arasındaki fark
  - Select yalnız okuma hakkıdır. References ile yabancı anahtar tanımlanır; `ON DELETE NO ACTION` yazılırsa referans verilen tablonun sahibinin silme işlemi engellenebilir. Bu yüzden References, Select'e göre "kuvvetli" ve kontrol edilmesi gereken bir yetkidir.
- Blind write ile okuma gerektiren güncelleme
  - `UPDATE ENROLL SET Grade=100` yalnız update yetkisiyle çalışır (kör yazma). `UPDATE ENROLL e SET e.Grade=e.Grade+1` önce değeri okuduğu için select yetkisi de gerektirir.
- Sütun yetkisi bile fazla güç verebilir
  - `update(Grade)` alan profesör başka profesörün notunu da değiştirebilir; çözüm, yetkileri `current_user` kullanan bir görünüm üzerinden vermektir.
- WITH GRANT OPTION'ın tehlikesi
  - Yetkiyi grant option ile vermek, alıcının ulaşabileceği herkese potansiyel olarak kapı açmak demektir.
- Bir yetki birden çok kanaldan gelebilir
  - CASCADE ile bir kanaldan gelen yetki kalksa da, başka bir kanaldan gelen aynı yetki ayakta kalır. Birbirine yetki veren iki kullanıcı (döngü), sahibinden gelen bütün bağlar kopunca yetkiyi birlikte kaybeder.
- Grant diyagramı soruları
  - Bir GRANT/REVOKE dizisinden sonra oluşan grant diyagramını çizmek, sınavda sorulabilecek tipte bir soru olarak gösterildi.
- Bell-LaPadula özelliklerinin sezgisi
  - Bilgi yalnız aşağıdan yukarı akmalıdır; okuma "aşağıyı okuyabilirsin", yazma "yalnız kendi seviyen ya da üstüne yazabilirsin" demektir.
- Güvenlikte her zaman bir açık vardır
  - Takdire dayalı ve zorunlu yöntemler birlikte kullanıldığında daha güvenli sistemler elde edilir, ama örtülü kanallar gibi açıklar yine de kalabilir.

## Kısa Tekrar Notları

- Discretionary: yetki tabloya ve kullanıcıya bağlı, esnek, SQL içinde. Mandatory: yetki veriye bağlı, sınıflandırma seviyeleri, daha az esnek.
- `GRANT <yetkiler> ON <nesne> TO <kullanıcı/rol> [WITH GRANT OPTION]`.
- Sütun yetkisi: `select(A,B)`, `update(A)`, `insert(A,B)`. Satır düzeyi kısıt için view ve `current_user`.
- `SET Grade=100` yalnız update ister; `SET Grade=Grade+1` select de ister.
- Yabancı anahtar için References gerekir; Select yetmez.
- Grant diyagramı: `**` sahip, `*` grant option ile alınmış, yıldızsız devredilemez.
- `REVOKE ... CASCADE`: zincirleme geri alma. `REVOKE ... RESTRICT`: devredilmişse reddedilir. `REVOKE GRANT OPTION FOR`: yalnız devretme hakkı gider.
- `insert(A)` yetkisi `insert` yetkisinin alt kümesidir; `insert` geri alınınca `insert(A)` ayrıca kalır.
- Bell-LaPadula: okuma $class(S) \ge class(O)$, yazma $class(S) \le class(O)$.
- Örtülü kanal örneği: C seviyesindeki kullanıcı, göremediği S seviyeli kaydın anahtarıyla ekleme yapınca ret cevabından kaydın varlığını öğrenir.
- İstatistiksel veritabanında yalnız kümeleme sorgularına izin verilse de, art arda sorgularla tek kişinin bilgisi çıkarılabilir. "Her sorgu en az N satırı kapsamalı" kuralı da Q3 - (Q4 - kendi GPA'n) hilesiyle aşılır.
- Connection pooling: az sayıda fiziksel bağlantı, uygulama sunucusunda çok sayıda istemci arasında paylaştırılır.
- Gömülü SQL yavaş ve taşınamaz; kütüphane (JDBC) hızlı ve taşınabilir; yeni dil (saklı yordam) en hızlı ama en az esnek.

## Detaylı Açıklamalar

- **Yetki türleri ve tablo sahibi.** Bir tabloyu oluşturan kullanıcı o tablonun sahibidir ve tablo üzerindeki bütün yetkilere (select, insert, delete, update, references, trigger vb.) kendiliğinden sahiptir. Bu yetkileri GRANT ile başkalarına verebilir, REVOKE ile geri alabilir. Trigger yetkisinde dikkat edilecek nokta, tetikleyicinin koşul ve eylem kısımlarında başka tablolar geçebilmesidir; o tablolarda da uygun yetkiler gerekir. Derste öğrenci kayıt veritabanı üzerinden bir yetkilendirme şeması tartışıldı: kayıt ofisi derslere öğrenci ekleyip silebilir ama not giremez; not güncelleme yalnız profesöre verilir; bölüm bilgisi herkese okunabilir (`public`) ama değiştirme yetkisi kimseye verilmemiştir. Bu tür şemaların gerçek hayattaki ihtiyaçlarla tutarlı olması gerekir.

- **Roller.** Veritabanı yöneticisinin ilk işi, veritabanını hangi rollerin kullanacağını belirlemektir. Yetkiler rollere verilir, kullanıcılar rollere atanır. Bir kişinin birden çok rolü olabilir; bu durumda yetkileri rollerinin yetkilerinin birleşimidir.

- **Sütun ve görünüm yetkileri.** `GRANT select ON ENROLL TO dean, professor` öğrenci kayıtlarını ve notları gizli tutmak için verilmiş ama bütün tabloyu açan kaba bir yetkidir. Bunun yerine sütun yetkisi verilebilir: dekan ve profesör yalnız `StudentId` ve `grade` sütunlarını okur, profesör yalnız `Grade` sütununu günceller, kabul ofisi `STUDENT` tablosuna yalnız `Sname` ve `MajorId` değerlerini ekleyebilir (diğer nitelikler NULL ya da varsayılan değer alır; öğrenci numarası örneğin sistem tarafından atanabilir). Ancak `update(Grade)` hâlâ fazla güçlüdür; profesör başka profesörün notunu değiştirebilir. Çözüm, profesörün tablo üzerindeki yetkilerini geri alıp yetkiyi şu görünüm üzerinden vermektir (ekrandan, 00:30:00):

  ```sql
  create view PROF_ENROLLMENTS as
    select e.*
    from ENROLL e
    where e.SectionId in
          (select k.SectId
           from Section k
           where k.Prof = current_user)

  grant select        on PROF_ENROLLMENTS to professor
  grant update(Grade) on PROF_ENROLLMENTS to professor
  ```

  `current_user` tablodaki bir nitelik değil, o anda bağlı kullanıcıyı döndüren yerleşik bir fonksiyondur. Benzer şekilde `CurrYearGrades` görünümü `YearOffered = extract(YEAR, current_date)` koşuluyla yalnız bu yılın notlarını seçer ve dekana select yetkisi bu görünüm üzerinden verilir.

- **Assertion ve References yetkileri.** Assertion tanımlamak serbest olsaydı, kötü niyetli bir kullanıcı şu assertion ile `STUDENT` tablosuna adı 'abc' ve `GradYear` değeri 0 olandan başka hiçbir satır girilemez hale getirebilirdi (ekrandan, 00:35:00):

  ```sql
  create assertion MakeTableUseless
  check (not exists
         select s.*
         from STUDENT
         where SName != 'abc' and GradYear != 0)
  ```

  <!-- BELİRSİZ: Slaytta "not exist" ve "select s.*" ile "from STUDENT" yazıyor (takma ad s tanımlanmamış); yukarıdaki kod slayttaki biçime yakın aktarıldı. -->
  Bu yüzden bir tabloyu anan kısıtların (assertion, yabancı anahtar) tanımlanması da yetkiye bağlanır: `GRANT references ON STUDENT TO dean`.

- **References ile Select farkı.** U kullanıcısı `STUDENT` tablosunu oluşturur ve V'ye `SELECT(SId)` verir. V, `StudentId` sütunu `STUDENT` tablosuna yabancı anahtar olan bir `ENROLL` tablosu oluşturmak istediğinde komut reddedilir. U, V'ye `REFERENCES(SId)` verdikten sonra aynı komut kabul edilir (ekrandan, 00:40:00). Select neden yetmez? Yabancı anahtar seçenekleri (CASCADE, SET NULL, SET DEFAULT, NO ACTION) hatırlanırsa, `ON DELETE NO ACTION` ile V, U'nun kendi tablosundan satır silmesini engelleyebilir. Yani yabancı anahtar, yalnız okumanın ötesinde, referans verilen tablonun sahibinin işlemlerini kısıtlar. Hoca, bu açıdan References'ın Select'e göre "kuvvetli" bir yetki olduğunu söyledi.

- **Grant diyagramları.** SQL sistemi kullanıcı yetkilerini erişim matrisleri ve erişim kontrol listeleri (ACL) ile tutar; grant diyagramı bunu kağıt üzerinde temsil eden bir graftır. Düğüm (kullanıcı, yetki, sahiplik durumu) bilgisini taşır. Örnekte (ekrandan, 01:10:00) admin, `ENROLL` üzerindeki select ve insert yetkilerini prof ve asistan rollerine WITH GRANT OPTION ile verir; prof select ve insert'i sekretere (grant option olmadan), asistan select'i ve yalnız `EId` sütunu üzerinde insert'i sekretere verir. Sekreterin select yetkisi iki kanaldan (prof ve asistan) gelir; `insert(EId)` ayrı bir düğümdür çünkü insert'in alt kümesidir.

- **REVOKE davranışı.** `REVOKE select, insert ON ENROLL FROM asistan CASCADE` sonrasında asistan düğümleri ve sekreterin yalnız asistandan gelen `insert(EId)` yetkisi kalkar; sekreterin select ve insert yetkileri prof kanalından geldiği için kalır (ekrandan, 01:15:00). RESTRICT kullanılsaydı, asistan yetkiyi devretmiş olduğu için komut reddedilirdi. `REVOKE GRANT OPTION FOR p FROM V CASCADE` örneğinde V yetkiyi korur ama devretme hakkını kaybeder; V'nin daha önce W'ye verdiği p de zincirleme kalkar.

- **Zorunlu erişim kontrolü.** Takdire dayalı modelde kötü niyetli bir profesör, okuyabildiği notları kendi oluşturduğu `TakeAPeek` tablosuna kopyalayıp `grant select on TakeAPeek to public` ile herkese açabilir (ekrandan, 01:30:00). Zorunlu modelde fikir şudur: gizli veri başka tablolara kopyalandığında da gizli kalır, çünkü güvenlik seviyesi verinin üst verisi olarak onunla birlikte taşınır. Bell-LaPadula modelinde:
  - Okuma: $class(S) \ge class(O)$; kullanıcı kendi seviyesinde ya da daha aşağıdaki nesneleri okuyabilir.
  - Yazma (yıldız özelliği): $class(S) \le class(O)$; kullanıcı yalnız kendi seviyesinde ya da daha yukarıdaki nesnelere yazabilir.
  - Böylece bilgi düşük seviyeden yükseğe akar, yüksekten aşağı sızmaz.
  - Ders sonrası not: Hoca derste slayttaki sözel tanımda okuma için "at least as HIGH" ifadesini "LOW", yazma için "at least as LOW" ifadesini "HIGH" olarak düzeltti. Slaytın ilk hali doğruydu: okumada kullanıcının seviyesi nesnenin seviyesi kadar ya da daha yüksek, yazmada ise en çok nesnenin seviyesi kadar olmalıdır. Formüller ($\ge$, $\le$) ve hocanın sözlü açıklaması da bununla uyumludur.

  `class(Prof) = S` ise `TakeAPeek` de S olur; C seviyesindeki öğrenciler okuma özelliği nedeniyle onu okuyamaz. "Tricky" senaryosunda C seviyesindeki kullanıcı bir T tablosu oluşturup profesöre insert yetkisi verir ve profesörün uygulamasını notları T'ye de kopyalayacak şekilde değiştirir; zorunlu modelde profesörün uygulaması S seviyesinde, T ise C seviyesinde olduğu için yazma özelliği bu kopyalamayı engeller (ekrandan, 01:45:00).

- **Örtülü kanallar.** `ENROLL` tablosunda 101 numaralı kayıt S, 102 numaralı kayıt C seviyesindeyse U seviyesindeki kullanıcı 0, C seviyesindeki 1, S ya da TS seviyesindeki 2 satır görür. C seviyesindeki kullanıcı `insert <101, ...>` yaparsa: kabul edilirse birincil anahtar ihlali oluşur; reddedilirse kullanıcı göremediği 101 kaydının var olduğunu öğrenir, yani örtülü kanal oluşur (ekrandan, 02:05:00).

- **İstatistiksel veritabanlarında çıkarım.** OLAP yalnız istatistiksel sorgulara izin verir, tek satıra erişim yasaktır. Ahmet'in en yaşlı öğrenci olduğu herkesçe biliniyorsa, Tricky "yaşı X'ten büyük eşit kaç öğrenci var?" (Q1) sorusunu X'i artırarak sorar; cevap 1 olduğunda X=35 bulunur. Ardından "yaşı 35'ten büyük eşit öğrencilerin en büyük GPA'sı nedir?" (Q2) sorusuyla 3,7 öğrenilir (ekrandan, 02:15:00). "Her sorgu en az N satır kapsamalı" kuralı Q2'yi engeller ama aşılabilir: Q1 ile N elemanlı bir alt grup bulunur (X=28), Q3 bu grubun GPA toplamını, Q4 Ahmet hariç ve Tricky dahil aynı grubun GPA toplamını verir. Ahmet'in GPA'sı = Q3 - (Q4 - Tricky'nin kendi GPA'sı) (ekrandan, 02:25:00).

- **Veritabanı programlama.** Etkileşimli arayüzler kullanışlı ama yeterli değildir; uygulamaların veritabanına bağlanması gerekir. Veritabanı sunucusu aynı anda sınırlı sayıda bağlantıya izin verir; uygulama sunucusundaki bağlantı havuzu sayesinde az sayıda fiziksel bağlantı, işletim sistemlerindeki zaman paylaşımına benzer şekilde çok sayıda istemci arasında paylaştırılır. Örneğin kullanıcı form doldururken bağlantıyı tutması gerekmez. Impedance uyumsuzluğu, SQL'in küme tabanlı, uygulama dillerinin ise struct ya da nesne tabanlı olmasından doğar; JPA gibi kalıcılık (persistence) katmanları bu boşluğu kapatır. Gömülü SQL örneğinde, uygulamadan okunan `ssn` değerine göre `EMPLOYEE` tablosundan ad, soyad, adres ve maaş `:fname, :lname, :address, :salary` paylaşılan değişkenlerine okunur; `SQLCODE == 0` ise sonuç yazdırılır, değilse "SSN does not exist" mesajı verilir (ekrandan, 02:45:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
