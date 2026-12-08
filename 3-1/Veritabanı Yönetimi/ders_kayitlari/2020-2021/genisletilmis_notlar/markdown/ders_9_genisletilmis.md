# Ders 9 Genişletilmiş Notu: Yetkilendirme (GRANT/REVOKE, Grant Diyagramları), Zorunlu Erişim Kontrolü, Örtülü Kanallar ve Veritabanı Programlamaya Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Güvenlik Konusuna Dönüş: Yönetim Bakışı
- 2. İki Yetkilendirme Yöntemi: Takdire Dayalı ve Zorunlu
- 3. SQL Yetkileri, GRANT/REVOKE ve Roller
- 4. İnce Ayar: Sütun Yetkileri ve Görünümler
- 5. Kısıtlar Üzerindeki Yetkiler: Assertion ve References
- 6. WITH GRANT OPTION ve Grant Diyagramları
- 7. REVOKE: CASCADE, RESTRICT ve GRANT OPTION FOR
- 8. Zorunlu Erişim Kontrolü ve Bell-LaPadula Modeli
- 9. Örtülü Kanallar, OLTP/OLAP ve İstatistiksel Çıkarım
- 10. Veritabanı Programlamaya Giriş
- Örnek Sorular

## 1. Güvenlik Konusuna Dönüş: Yönetim Bakışı

Bu derste altıncı sunumun güvenlikle ilgili kalan kısmı bitirildi, ardından yedinci sunum olan veritabanı programlamaya başlandı. Hoca güvenlik konularının "administration" yani veritabanı yönetimi başlığı altında geçtiğini hatırlattı: artık son kullanıcı değil, yönetici konumundayız. Kullanıcıların ve rollerin tanımlanması, güvenlik ayarlarının yapılması bu konunun parçasıdır. Önceki derste assertion ve trigger'lar bitirilmişti.

Hoca bu dersteki konuları bir eve benzetti: her odaya girip şöyle bir dolaşıyoruz ama odada uzun kalmıyoruz. Bunlar konuların girişleridir; uzmanlaşmak, pratik yapıp meleke kazanmak zaman ister ve öğrencinin gayretine kalır.

Güvenliğin iki ana başlığı kimlik doğrulama (authentication) ve yetkilendirmedir (authorization). Veritabanı açısından bizi ilgilendiren yetkilendirmedir. Gerçek sistemlerde yüzlerce, binlerce, belki milyonlarca kullanıcı olduğu için bu işler ayrı sunucularla yürütülür: kimlik doğrulama sunucusu, yetkilendirme sunucusu, denetim (auditing) sunucusu gibi. Bu sunucular hem bilgileri güvenli ve sürekli tutar hem de bakımın sürekliliğini sağlar.

## 2. İki Yetkilendirme Yöntemi: Takdire Dayalı ve Zorunlu

Hoca, rol tabanlı yetkilendirme gibi yeni yaklaşımların da olduğunu, ama dersin kapsamında iki yöntem üzerinde durulduğunu söyledi (ekrandan, 00:10:00):

- **Discretionary access control (takdire dayalı).** Hoca "discretionary" kelimesinin Türkçesi olarak "takdire dayalı" ifadesini seçtiğini söyledi.
  - Yetkiler tablolarla ilişkilidir.
  - Kullanıcıların güvenilir olduğu varsayımına dayanır.
  - Yetki bir özneden diğerine yayılabilir (grant option).
  - SQL tarafından sağlanır ve esnektir.
- **Mandatory access control (zorlayıcı, zorunlu).**
  - Yetkiler veriyle ilişkilidir. Hem kullanıcılar hem de objeler sınıflandırılır (classification), yani yetki hem veriye hem kullanıcıya tahsis edilir.
  - Takdire dayalı yöntemin açıklarını (loophole) kapatır; askeri sistemler gibi yüksek güvenlik gerektiren yerlere uygundur.
  - Daha az esnektir.

Takdire dayalı yöntemde kullanıcıya güvenme zorunluluğu tehlikeli bir noktadır; zorunlu yöntemde bu tehlike "biraz" hafifler. Hoca burada kesin konuşmanın doğru olmadığını, mutlaka bir açık kalacağını vurguladı. Zorunlu yöntem SQL gramerinde hazır (built-in) değildir; bir virüs programı kurar gibi ayrı bir güvenlik sistemi kurmak gerekir. SQL'in takdire dayalı araçlarıyla birlikte çalıştığında daha güçlü bir güvenlik duvarı oluşur. Bu yöntem yalnız veritabanında değil, genel olarak bilgi sistemlerinde kullanılan bir metottur.

## 3. SQL Yetkileri, GRANT/REVOKE ve Roller

### 3.1 Yetki türleri

Slayttaki yetki listesi şöyledir (ekrandan, 00:15:00):

- Select, Insert, Delete, Update: tabloda okuma, ekleme, silme ve değiştirme.
- References, Usage, Trigger, Execute, Under.

Hoca bunların çoğunun sezgisel olduğunu söyledi. References, tabloya referans verebilmek, yani ona yabancı anahtar tanımlayabilmek demektir; Select'ten farkı ilerleyen bölümde ayrıca ele alındı. Trigger, tablo üzerinde tetikleyici oluşturma yetkisidir. Burada bir incelik var: tetikleyicinin koşul (condition) ve eylem (action) kısımlarında başka tablolar geçebilir. Tetikleyiciyi yazanın ya da tetikleyen başka kullanıcının o tablolarda da yetkisinin olması gerekir. Yani trigger'ın arka planındaki başka nesnelerde de yetkilendirme şekillenmelidir. Bu ayrıntılar ihtiyaç halinde kullanıcı kılavuzlarından bakılabilir.

### 3.2 GRANT ve REVOKE

Yetkiler, nesneye sahip olan kişi tarafından başkalarına verilebilir. GRANT yetki verme, REVOKE yetkiyi geri alma komutudur. Sözdizimi (ekrandan, 00:15:00):

```sql
GRANT <priv list> ON <DB element> TO <users/roles>
```

Yani hangi yetkiler, hangi nesne üzerinde ve kime (kullanıcı ya da rol) verildiği belirtilir. Örnek:

```sql
GRANT select ON COURSE TO public
```

Bu komutla herkes `COURSE` tablosunu okuyabilir, ama yalnız okuyabilir.

### 3.3 Öğrenci kayıt veritabanında bir yetkilendirme şeması

Hoca, derste kullanılan küçük dünya (öğrenci kayıt veritabanı) için kurulmuş bir yetkilendirme şemasını yorumladı. Şemanın gerçek hayatta istenen şeyleri karşılaması, her yetkinin bir anlamı olması gerekir:

- Kayıt ofisi (registrar) `COURSE` tablosunda ekleme, silme ve güncelleme yapabilir; dersleri dönemlere kaydeder.
- Kayıt ofisi `ENROLL` tablosuna öğrenci ekleyip silebilir, ama güncelleme yapamaz. `ENROLL` üzerindeki güncelleme yetkisi profesöre verilmiştir; yani notu dersin hocası girer, kayıt ofisindeki biri not giremez.
- Bölüm (`DEPT`) bilgisi `public` yapılmıştır: hangi bölümlerin olduğu herkesin bilmesi gereken, gizliliği olmayan bir bilgidir. Ama değiştirme yetkisi kimseye verilmemiştir. Hoca, yeni bölüm açılırken son onay dekandan geldiği için bu yetkinin belki dekana verilebileceğini söyledi.

<!-- BELİRSİZ: Bu şemanın yer aldığı slaydın karesi yok; tablo ve yetki eşleşmeleri hocanın sözlü anlatımından aktarıldı. -->

### 3.4 Roller

Yetkiler doğrudan tek tek kişilere verilebilir, ama çoğunlukla kullanım kolaylığı için rollere verilir. Rol, kullanıcıların bir kategorisidir. Bir kişinin birden çok rolü olabilir. Hoca bunu günlük hayattan örnekledi: bir kişinin ailede bir rolü, belediye otobüsüne bindiğinde yolcu rolü vardır; bir role girdiğinde o rolün yetkileri kendisine otomatik olarak atanmış olur.

Bu yüzden bir yöneticinin veritabanını kurarken ilk yapması gereken şey, veritabanını hangi rollerin kullanacağını belirlemektir. Rol sayısı kısıtlıdır (10-15 gibi), kullanıcı sayısı ise yüzlerce olabilir. Birden çok rolü olan kişiye, bütün rollerinin yetkilerinin **birleşimi** verilmiş olur (hoca önce "kesişimi" deyip hemen "birleşimi" diye düzeltti).

Bir kullanıcı bir tablonun sahibi ise, o nesne üzerindeki bütün yetkilere (select, delete, update, execute, trigger, references vb.) otomatik olarak sahiptir. Bundan sonrası, sahibin bu yetkileri başkalarına devredip devretmemesi meselesidir. Sahip yönetici olmak zorunda değildir; başka bir kullanıcı da tablo oluşturup yöneticiden onay almadan o tablonun yetkisini başkasına verebilir.

## 4. İnce Ayar: Sütun Yetkileri ve Görünümler

### 4.1 Sütun yetkileri

`GRANT select ON ENROLL TO dean, professor` yetkisinin amacı öğrenci kayıtlarını ve notları gizli tutmaktı. Ama bu "ya hep ya hiç" (all or nothing) bir yaklaşımdır: bütün tablo paldır küldür verilir. Bunun yerine sütun yetkileri kullanmak daha iyidir (ekrandan, 00:20:00):

```sql
GRANT select(StudentId, grade) ON ENROLL TO dean, professor
GRANT update(Grade) ON ENROLL TO professor
GRANT insert(Sname, MajorId) ON STUDENT TO admissions
```

- Dekan ve profesör `ENROLL` tablosunda yalnız `StudentId` ve `grade` sütunlarını okuyabilir. `EId` ve `SectionId` gibi sütunlara dokunmalarına gerek yoktur; yanlışlıkla değiştirmeleri basit bir güvenlik açığı olurdu.
- Profesör yalnız `Grade` sütununu güncelleyebilir; `StudentId` sütununu güncelleyemez.
- Kabul ofisi (admissions) `STUDENT` tablosuna satır eklerken yalnız `Sname` ve `MajorId` değerlerini girebilir. Diğer nitelikler NULL kalır ya da varsayılan değer alır. Öğrenci numarası, örneğin bir sequence ile ya da sistemin kayıt sırasına göre otomatik atanıyor olabilir; bu yüzden ona dokunma yetkisi verilmez.

### 4.2 Blind write: okuma gerektiren ve gerektirmeyen güncelleme

Hoca, SQL cümlelerinin gerektirdiği yetkileri gösteren slayttan bir örneği "biraz antika" diye ayrıca ele aldı. Profesörün `ENROLL` tablosunda `Grade` üzerinde update yetkisi var.

- `UPDATE ENROLL SET Grade = 100` komutunu çalıştırabilir mi? Evet. Bu komut eski değeri okumaz; orada NULL da olsa 1000 de olsa doğrudan 100 yazar. Buna **blind write (kör yazma)** denir.
- `UPDATE ENROLL e SET e.Grade = e.Grade + 1` (ekrandan, 00:30:00) komutunu çalıştırabilir mi? Bu daha fazla dikkat ister. Komut önce mevcut notu okuyup sonra bir artırır; arka planda bir select vardır. Bu yüzden profesörün `ENROLL` üzerinde select yetkisi de olmalıdır. Şemada profesöre `ENROLL` üzerinde select yetkisi verilmiş olduğu için bu komutu da çalıştırabilir.

<!-- BELİRSİZ: "Grade = 100" komutu altyazıdan alındı; karede yalnız "UPDATE ENROLL e SET e.Grade=e.Grade+1" satırı görünüyor. -->

### 4.3 Görünüm (view) üzerinden yetki

Hoca derste öğrencilerden katkı istedi ve kendisi bir soru sordu: profesöre `Grade` sütununun tamamı üzerinde update yetkisi verdik. Oysa profesör yalnız kendi verdiği şubelerin notlarını girebilmeli, başka profesörün notunu girememelidir. Profesör "koca adam" olmuştur, girmez belki; ama güvenlik yetkilendirmesi bütün tedbirleri almalıdır. Slayttaki ifadeyle, sütun yetkileri rollere fazla güç verir (ekrandan, 00:30:00).

Çözüm: profesörün `ENROLL` üzerindeki önceki yetkileri geri alınır ve yetkiler şu görünüm üzerinden verilir:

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

`current_user`, tablodaki bir nitelik değildir; `date` gibi sistemin yerleşik (built-in) bir fonksiyonudur ve o anda bağlı olan kullanıcıyı verir. Böylece görünüm, o anda bağlı profesörün şubelerine ait `ENROLL` satırlarını içerir. Profesör yalnız bu satırları okuyabilir ve yalnız bunların notunu değiştirebilir.

Genelleştirirsek: nitelik üzerine yetki verilebilir; niteliğin yalnız bazı değerleri üzerinde yetki verilmek istendiğinde **view** akla gelmelidir. Hoca ayrıca görünümlere işlevini hatırlatan anlamlı isimler vermenin önemini vurguladı.

İkinci örnek, yalnız bu yılın notlarını gösteren görünümdür (ekrandan, 00:30:00):

```sql
Create view CurrYearGrades AS
  S YearOffered, Grades
  F ENROLL e, SECTION s
  W e.SectionId = s.SectId and YearOffered = extract(YEAR, current_date);

GRANT select ON CurrYearGrades to DEAN
```

Slayttaki `S`, `F`, `W` kısaltmaları `SELECT`, `FROM`, `WHERE` anlamındadır. Dekanın geçmiş yıllara bakmasına gerek yoktur; geçmiş yıllara örneğin kayıt ofisi bakar. Bu yüzden dekandan tablo üzerindeki yetki alınıp bu görünüm üzerinden select verilmiştir.

<!-- BELİRSİZ: Karede "GRANT select ON CurrYearGrades to DEAN" satırının altı kesik; slayttaki tam metin görülemedi. -->

## 5. Kısıtlar Üzerindeki Yetkiler: Assertion ve References

### 5.1 Tabloyu işe yaramaz hale getiren assertion

Assertion'lar tablonun içeriğini kısıtlar, kullanıcının yapabileceklerini sınırlar. Assertion ve trigger tanımlamak için yetki ayarı yapılmazsa kontrolsüz şeyler olabilir. Slayttaki örnek (ekrandan, 00:35:00): kötü niyetli (malicious) bir kullanıcı şu assertion'ı tanımlayabilir:

```sql
create assertion MakeTableUseless
check (not exist
       select s.*
       from STUDENT
       where SName != 'abc' and GradYear != 0)
```

İki olumsuzluk iç içe olduğu için mantık tersine döner: adı 'abc' ve mezuniyet yılı 0 olmayan hiçbir satır var olamaz. Yani tablo yalnız anlamsız kayıtları kabul eder ve çöp haline gelir. Demek ki assertion tanımlama da yetki altında olmalıdır; `STUDENT` tablosunu anan kısıtların (assertion, yabancı anahtar) kullanımı kontrol edilmelidir:

```sql
GRANT references ON STUDENT TO dean
```

<!-- BELİRSİZ: Slayttaki kodda "not exist" yazıyor (standart SQL'de "not exists") ve "s" takma adı FROM kısmında tanımlanmamış; kod slayttaki haliyle aktarıldı. -->

### 5.2 References ile Select arasındaki fark

Slayttaki senaryo (ekrandan, 00:40:00), `STUDENT(SId, SName, GradYear, MajorId)` ve `ENROLL(EId, StudentId, SectionId, Grade)` şeması üzerindedir; `ENROLL.StudentId`, `STUDENT.SId` için yabancı anahtardır:

```text
U: CREATE TABLE STUDENT ( ..... )
U: GRANT SELECT (SId) on STUDENT to V
V: CREATE TABLE ENROLL (.......PK (EId), FK(StudentId) REFERENCES STUDENT,
   FK(SectionId) ....)                                        --> REJECTED !!
U: GRANT REFERENCES(SId) on STUDENT to V
V: CREATE TABLE ENROLL (.......PK (EId), FK(StudentId) REFERENCES STUDENT,
   FK(SectionId) ....)                                        --> ACCEPTED !!
```

U tablonun sahibi olduğu için bütün yetkilere ve bunları devretme hakkına sahiptir. V'ye yalnız `SId` üzerinde select verdiğinde V yabancı anahtarlı `ENROLL` tablosunu oluşturamaz. "Select ile zaten `SId` değerlerini okuyabiliyorum, ne farkı var?" sorusunu hoca şöyle cevapladı: Select, `SId` değerlerinin hepsini okuyabilmek demektir. Referans vermede ise hepsini okumak derdinde değilim; benim derdim, yazacağım öğrenci numarasının orada var olup olmadığıdır. Bu açıdan hoca, references yetkisinin ilk bakışta select'e göre biraz daha kısıtlı bir yetki gibi göründüğünü söyledi.

Asıl fark yabancı anahtar seçeneklerinde ortaya çıkar. Hoca bu konuyu araştırdığını ve şu açıklamayı bulduğunu anlattı. Yabancı anahtara CASCADE, SET NULL, SET DEFAULT ve NO ACTION seçenekleri konabilir:

- **CASCADE:** `STUDENT` tablosunda bir satır silinince ona referans veren `ENROLL` satırları da zincirleme silinir (ya da güncellemede zincirleme değiştirilir).
- **SET NULL:** referans verilen satır silinince `ENROLL`'daki değer NULL yapılır; çünkü referans bütünlüğü gereği var olmayan bir şeye işaret edilemez.
- **SET DEFAULT:** varsayılan bir değer atanır.

Bu üçünde yetki aşımı yoktur. Ama V tabloyu şöyle oluşturursa:

```text
V: CREATE TABLE ENROLL (.......PK (EId), FK(StudentId) REFERENCES STUDENT ON
   DELETE NO ACTION, FK(SectionId) ....)
```

`NO ACTION`, "referans verilen tabloda silme yapılırsa o silmeyi yapma, çünkü ben ona referans veriyorum" demektir. Böylece V, U'nun kendi tablosundan satır silme yetkisini kısıtlamış olur. Referans olmasaydı U silme yapabilirdi. Yani yalnız select yetkisi verilmiş olsaydı bu bir yetki aşımı olurdu. Bu yüzden references, select'e göre bu açıdan **kuvvetli** bir yetkidir: U, V'ye bu yetkiyi vererek kendini bir ölçüde tehlikeye atmış olur.

Hoca bu konuda öğrencilerden select ile references arasındaki başka farkları da araştırmalarını istedi. Ayrıca ders notlarında herkesin bildiği en basit şeyler yerine ince noktalara değinildiğini, orta düzeydeki boşlukları öğrencilerin alıştırma yaparak doldurması gerektiğini söyledi.

## 6. WITH GRANT OPTION ve Grant Diyagramları

### 6.1 WITH GRANT OPTION

Aradan sonra hoca, GRANT komutuyla ilgili başka bir kuvvetli yetkiye geçti. Yetkiler kuvvetlendikçe onların kontrolü de önem kazanır; yetki verdiğimizde veri kontrol dışına çıkabilir ve güvenlik açığı oluşabilir.

Normal GRANT, bir nesne üzerindeki bir yetkiyi bir kullanıcıya ya da role verir. `WITH GRANT OPTION` ile ise yetki, alıcının onu başkasına devredebilme hakkıyla birlikte verilir. Örneğin kabul ofisine (admissions) öğrenci ekleme yetkisi grant option ile verilirse, admissions bu yetkiyi başkasına da devredebilir. İlk kullanıcı yalnız admissions'a yetki vermekle kalmamış, admissions'ın yetki verebileceği herkese potansiyel olarak kapıyı açmış olur. Bu, admissions rolündeki herkese güvenmek demektir; admissions bu yetkiyi bir öğrenciye verirse ilk veren buna mani olamaz, çünkü bunu baştan düşünmesi gerekirdi. Slayttaki ifadeyle bu güçlü (powerful) bir yetkidir ve böyle yetkileri vermek kritik bir karardır.

### 6.2 Grant diyagramları

Veritabanında çok sayıda kullanıcı ve çok sayıda nesne (tablo, fonksiyon, sequence, trigger) olduğunda yetkilendirme karmaşık bir graf yapısına dönüşür. Kağıt üzerinde bu durum grant diyagramlarıyla temsil edilir. Slayttaki ifadeler (ekrandan, 01:05:00):

- Grant diyagramları, GRANT dizilerini bir GRAF ile temsil etmek için kullanışlıdır.
- SQL sistemi bütün kullanıcıların yetkilerini "erişim matrisleri" ve erişim kontrol listeleri (ACL) ile takip eder.

Hoca, gerçek sistemde böyle bir grafın oluşturulmadığını; yetkilendirme sunucusunun bunu işletim sistemlerindekine benzer erişim kontrol listeleri ve eşleştirme (map) yapılarıyla daha verimli şekilde gerçeklediğini söyledi. Diyagram, olayın kitabi tarafını şematize etmek içindir.

Diyagramdaki her düğüm üç bilgi taşır: kullanıcı adı, yetki ve sahiplik durumu (ekrandan, 01:05:00):

- `**`: yetki sahiplikten gelir. Kullanıcı nesnenin ve yetkinin asıl sahibidir ve yetkiyi devredebilir. Kendisi nesneyi silmedikçe bu yetki ondan hiçbir zaman kalkmaz.
- `*`: yetki başka birinden "with grant option" ile alınmıştır. Kullanıcı yetkiyi devredebilir, ama asıl sahibi değildir; yetkiyi veren onu REVOKE ile geri alabilir.
- Yıldız yok: kullanıcı yetkiye sahiptir ama devredemez.

Slayttaki küçük örnek: `U` düğümünde `P` yetkisi `**` ile, `V` düğümünde `Q` yetkisi `*` ile gösterilir ve U'dan V'ye ok vardır. Anlamı: U, V'ye `Q` yetkisini grant option ile vermiştir ve $Q \subset P$, yani U kendi yetkisinin bir alt kümesini (örneğin bazı sütunları) vermiştir. V artık `Q`'yu başkasına devredebilir, `P`'nin tamamını değil. Grant option olmadan verilseydi V düğümünde yıldız olmazdı.

### 6.3 Örnek: admin, prof, asistan ve sekreter

Slayttaki örnek (ekrandan, 01:10:00) şu komutlardan oluşur:

```text
User «admin» grants following privileges:
  GRANT select,insert ON ENROLL to prof,asistan WITH GRANT OPTION
User in «prof» role, grants following privileges:
  GRANT select,insert ON ENROLL to sekreter
User in «asistan» role, grants following privileges:
  GRANT select,insert(EId) ON ENROLL to sekreter
```

Hoca, ilk adımı başlatanın illa admin olmak zorunda olmadığını hatırlattı: yeni tanımlanan kullanıcı varsayılan olarak tablo oluşturma yetkisi olan asgari bir role atanır; tabloyu oluşturan kişi ilk adımı atabilir. Bu örnekte `ENROLL` tablosunun sahibi admin'dir.

Ortaya çıkan diyagram (kareden metne aktarıldı; `S` select, `I` insert, `E` ENROLL):

| Düğüm | Yetki | Durum | Nereden gelir |
|---|---|---|---|
| Admin | S on E | `**` | sahiplik |
| Admin | I on E | `**` | sahiplik |
| Prof | S on E | `*` | Admin (S) |
| Prof | I on E | `*` | Admin (I) |
| Asistan | S on E | `*` | Admin (S) |
| Asistan | I on E | `*` | Admin (I) |
| Sekreter | I on E | yıldızsız | Prof (I) |
| Sekreter | S on E | yıldızsız | Prof (S) ve Asistan (S) |
| Sekreter | I(EId) on E | yıldızsız | Asistan (I) |

Prof, notları girecek olan sekretere select ve insert yetkisini grant option olmadan verir; bu gerçek hayata da uygundur. Sekreter hem not girişi yapabilir hem de derse yeni kaydolan öğrenciyi ekleyebilir, ama bu yetkileri başkasına devredemez. Asistan da select yetkisini sekretere verir; böylece sekreterin select yetkisi iki kanaldan (prof ve asistan) gelir. Asistan insert'i yalnız `EId` sütunu üzerinde verdiği için `I(EId)`, insert'in alt kümesi olarak ayrı bir düğümle gösterilir. Prof ve asistan daha kuvvetli (devredilebilir) yetkilere sahiptir; admin ise tablonun sahibidir.

## 7. REVOKE: CASCADE, RESTRICT ve GRANT OPTION FOR

### 7.1 Tanımlar

Yeni GRANT'lar olabilir, ama ilginç durumlar REVOKE ile ortaya çıkar. Hoca slayttaki tanımı okuyarak açıkladı:

- REVOKE, belirtilen yetkileri kaldırır. **CASCADE** ile, yalnız bu yetki sayesinde verilmiş yetkiler de zincirleme kaldırılır. Yetkiler kalkınca, sahibinden artık ulaşılamayan (tek başına kalan) bir düğüm yetkiyi kaybeder.
- **RESTRICT** ile, verilen yetki başka yerlere devredilmişse REVOKE reddedilir ve geri döner.
- `REVOKE GRANT OPTION FOR <yetki> ON <nesne> FROM <kullanıcılar> CASCADE | RESTRICT`: yetkinin kendisi kalır, yalnız onu devretme hakkı alınır.

Hoca, tanımları iyi anlayınca örneklerin kolayca çözüldüğünü; her konunun kendi içinde bir mantığı olduğunu ve o mantık oturunca zor bir şey kalmadığını söyledi.

### 7.2 Örnek: asistandan CASCADE ile geri alma

Admin şu komutu çalıştırır (ekrandan, 01:15:00):

```sql
REVOKE select, insert ON ENROLL FROM asistan CASCADE
```

RESTRICT denseydi komut hemen reddedilirdi, çünkü asistan aldığı yetkileri sekretere devretmişti. CASCADE ile:

- Admin'den asistana giden select ve insert okları kalkar; asistan düğümleri sahipsiz kalır ve yetkiler kaybolur.
- Asistanın sekretere verdiği select oku ve `I(EId)` düğümü de zincirleme kalkar.
- Ancak sekreterin select yetkisi prof'tan da geldiği için ayakta kalır. Sekreterin prof'tan gelen insert yetkisi de kalır.

Sonuçta diyagramda Admin (S `**`, I `**`), Prof (S `*`, I `*`) ve Sekreter (I on E, S on E) kalır. Hoca buradan şu dersi çıkardı: bir yetki birden çok kanaldan gelebilir; ne kadar çok kanaldan gelirse o kadar kuvvetlidir, çünkü bir kanal kalksa da diğer kanallardan gelen yetkiyle ayakta kalır. Gerçek hayatta da bir yetkinin farklı kanallardan tescil edilmesinin anlamı budur. Hoca, bu tür örneklerle oynanabileceğini, internette de örnekler bulunabileceğini söyledi.

### 7.3 Örnek: insert ve insert(A)

Slayttaki komutlar (ekrandan, 01:20:00):

```text
U: GRANT insert ON R to V
U: GRANT insert(A) ON R to V
U: REVOKE insert ON R from V RESTRICT
```

U, `R` tablosunun sahibidir (`I on R`, `**`). V'ye önce `R` üzerinde insert yetkisini grant option olmadan verir (yıldızsız). Sonra yalnız `A` niteliğine değer girecek şekilde insert yetkisi verir; bu ilk yetkinin alt kümesidir. Slayttaki açıklamaya göre `INSERT(A)` yetkisi, `R`'nin `A` niteliğine değer girip diğer niteliklerin varsayılan değer ya da NULL almasına izin verir. Slaytta buna `INSERT INTO Studio(name) SELECT DISTINCT studioName FROM Movies WHERE studioName NOT IN (SELECT name FROM Studio)` örneği verilmiş; hoca bunun üzerinde zaman harcamadı.

U, V'den insert yetkisini RESTRICT ile geri alır. Yetki zaten grant option ile verilmediği için devredilme durumu yoktur; RESTRICT yazmanın bir zararı da yoktur. Bu REVOKE yalnız `I on R` düğümünü kaldırır; `I(A) on R` düğümüne dokunmaz. V'nin üzerinde daha hafif bir yetki olarak `insert(A)` kalır. V'nin hiç yetkisi kalmaması için U'nun `insert(A)` yetkisini de açıkça geri alması gerekir.

> **Ders sonrası not:** Hoca bu örnekte RESTRICT'i bir an "devredildiyse başka yerlerden de al" diye anlattı; bu tarif CASCADE'e aittir. RESTRICT, yetki devredilmişse REVOKE'u reddeder (7.1'deki tanım). Bu örnekte devretme olmadığı için sonuç değişmez.

### 7.4 Örnek: GRANT OPTION FOR

Slayttaki komutlar (ekrandan, 01:20:00):

```text
U: GRANT p to V WITH GRANT OPTION
V: GRANT p to W
U: REVOKE GRANT OPTION FOR p from V CASCADE
```

U, V'ye `p` yetkisini grant option ile verir; V düğümünde tek yıldız vardır. V, `p`'yi W'ye grant option olmadan verir; W'den sonra yetki yayılmaz ama V üzerinden yayılmaya devam edebilir. Sonra U, V'den yalnız devretme hakkını CASCADE ile alır. Sonuç:

- V hâlâ `p` yetkisine sahiptir, ama artık yıldızsızdır (devredemez).
- Devretme hakkı kalktığı için V'nin daha önce W'ye verdiği `p` de zincirleme kalkar.

Hoca, diyagramda ara durumu da çizdiğini, ama aslında önce ilk durumun, REVOKE'tan sonra ikinci durumun geçerli olduğunu, ikisinin aynı anda olmadığını belirtti.

### 7.5 Örnek: döngü oluşturan yetkiler

Slayttaki alt örnek (ekrandan, 01:25:00): U, `p` yetkisinin sahibidir (`**`). Oklar şöyledir (hepsi grant option ile, düğümlerde tek yıldız):

```text
U -> A
U -> C
C -> B
B -> A
A -> B
```

**Adım 1:** `U: REVOKE p FROM A CASCADE`. U'dan A'ya giden ok kalkar. Ama A, `p`'yi B'den de almıştır; B ise `p`'yi C'den (C de U'dan) almaya devam eder. A ile B kendi aralarında "paslaşmış" ve A kuvvet kazanmıştır. Bu yüzden A'nın `p` yetkisi devam eder.

**Adım 2:** `U: REVOKE p FROM C CASCADE`. U'dan C'ye giden ok kalkar; C sahipsiz kalır ve C'den B'ye giden ok da kalkar. Artık A ile B yalnız birbirine destek verir (A → B, B → A), ama sahibinden (U) gelen bütün bağları kopmuştur. Sahipsiz kaldıkları için ikisi de `p` yetkisini kaybeder.

Bu sonuçlar ulaşılabilirlik kontrolüyle doğrulandı: birinci REVOKE'tan sonra U'dan A, B ve C'ye hâlâ ulaşılır; ikinci REVOKE'tan sonra U'dan hiçbir düğüme ulaşılmaz.

Hoca, bu komutların PostgreSQL gibi kullanılan veritabanında `create role`, `create user`, `create table` ve GRANT/REVOKE komutlarıyla denenebileceğini; bunun yönetici (administration) seviyesinde bir kurs gibi adım adım yapılabileceğini söyledi.

## 8. Zorunlu Erişim Kontrolü ve Bell-LaPadula Modeli

### 8.1 Takdire dayalı modelin açığı: TakeAPeek

Takdire dayalı kontroller kullanıcıların güvenilir olduğunu varsayar. Bu varsayımdan bir açık (loophole) senaryosu doğar (ekrandan, 01:30:00): kötü niyetli bir profesör gizliliği kolayca ihlal edebilir.

```sql
create table TakeAPeek(StudentId int, Title varchar(20),
                       Grade varchar(2));

grant select on TakeAPeek to public;

insert into table TakeAPeek(StudentId, Title, Grade)
  select e.StudentId, c.Title, e.Grade
  from ENROLL e, SECTION k, COURSE c
  where e.SectionId=k.SectId and k.CourseId=c.CId;
```

Profesöre okuma yetkisi verirken çok uğraştık: hangi tabloyu, hangi kısmını okuyabileceğini belirledik. Ama profesör de insandır. Bu senaryoda profesör `ENROLL`, `SECTION` ve `COURSE` tablolarının hepsine erişebiliyor; bütün öğrencilerin aldığı dersleri ve notları kendi oluşturduğu `TakeAPeek` tablosuna kopyalar. Tablonun sahibi olduğu için onu `public` yapabilir; böylece gizli olması gereken notları herkes okuyabilir. Asıl tabloların sahipleri böyle bir şeyi hiç düşünmemiştir; bu açıktan dolayı takdire dayalı modelde buna engel yoktur.

Slayttaki ifadeler:

- Zorunlu erişim kontrolü, yetkileri kullanıcılara değil veriye vererek gizliliği sağlar. (Hoca burada aslında hem kullanıcıya hem veriye seviye verildiğini ekledi.)
- Fikir: gizli veri başka tablolara kopyalandığında da gizli kalır.
- Bu fikir sınıflandırma seviyeleriyle (classification levels) gerçekleştirilir; güvenlik veritabanı yazılımı ve ek takdire dayalı SQL araçlarıyla kurulabilir.

Hoca, bir tablonun boyu ve kayıt sayısı gibi üst verilerin (metadata) tutulması gibi, verinin güvenlik seviyesinin de üst veri olarak tutulduğunu ve veri kopyalanınca seviyenin de onunla birlikte kopyalandığını anlattı. Veriyi dünyanın her yerine kopyalasam bile, ona yalnız o güvenlik seviyesindeki kişiler erişebilir.

### 8.2 Güvenlik seviyeleri

Her kullanıcıya (S, özne: kullanıcı, program) ve her nesneye (O: tablo, kayıt...) bir yetki alanı (clearance) ve güvenlik seviyesi atanır (ekrandan, 01:40:00). Ayrıntı düzeyi güvenlik sisteminin gücüne bağlıdır; kayıt düzeyinde ya da tablo düzeyinde yapılabilir. Seviyeler yukarıdan aşağıya:

- Top secret (TS)
- Secret (S)
- Classified (C)
- Unclassified (UC)

Aşağıya doğru hassasiyet azalır; unclassified veriyi herkes okuyabilir. Sistemin karmaşıklığına göre daha fazla seviye olabilir.

### 8.3 Bell-LaPadula modeli

Hoca, güvenlik üzerine çalışmayı düşünenlerin bilmesi gereken klasik bir modeli anlattı. Modelin sezgisi şudur: **bilgi düşük güvenlik seviyesinden yükseğe akmalıdır**, daha düşük seviyeye akmamalıdır. Yani bir veri daha güvenli bir noktaya taşınabilir, daha güvensiz bir noktaya taşınamaz. Hoca, çoğu modelin böyle bir sezgiden doğduğunu ve sonra kanun gibi bir şeye dönüştüğünü söyledi.

Slayttaki özellikler (ekrandan, 01:40:00):

- **Read Property:** S, O'yu okuyabilir ancak ve ancak $class(S) \ge class(O)$. Kullanıcı bir nesneyi ancak seviyesi en az nesnenin seviyesi kadar ise okuyabilir. Örneğin top secret bir kişi classified ya da unclassified veriyi okuyabilir; bilgi yukarı akmış olur.
- **Write Property (yıldız özelliği, star property):** S, O'ya yazabilir ancak ve ancak $class(S) \le class(O)$. Kullanıcı yalnız kendi seviyesinde ya da daha yüksek seviyedeki bir nesneye yazabilir. Daha düşük seviyedeki bir nesneye yazabilseydi, bilgi aşağı akmış olurdu. Örneğin classified bir kişi classified ya da top secret bir nesneye yazabilir.

Hoca, okuma özelliğini anlamanın daha kolay, yazma özelliğinin ise ilk bakışta "biraz antika" olduğunu söyledi: büyüktür-eşittir, küçüktür-eşittire döner.

> **Ders sonrası not:** Hoca derste slayttaki sözel tanımları düzeltti: okuma için "at least as HIGH" ifadesinin üstünü çizip "LOW", yazma için "at least as LOW" ifadesinin üstünü çizip "HIGH" yazdı (ekrandan, 01:40:00). Slaytın ilk hali doğruydu. Okumada kullanıcının seviyesi nesnenin seviyesi kadar ya da daha **yüksek** olmalıdır ($class(S) \ge class(O)$). Yazmada ise kullanıcının seviyesi en çok nesnenin seviyesi kadar olmalıdır, yani "at least as low as" ($class(S) \le class(O)$). Hocanın sözlü açıklaması ("yukarıdakiler aşağıdaki bilgileri okuyabilir") ve formüller doğru sonuç verir.

> **Ders sonrası not:** Hoca modelin adını telaffuz ederken "İspanyollar mı tanımlamış" diye sordu. Model, büyük olasılıkla bilindiği gibi, 1970'lerde ABD'de David Elliott Bell ve Leonard J. LaPadula tarafından geliştirilmiştir.

### 8.4 TakeAPeek senaryosunun engellenmesi

Zorunlu modelde (ekrandan, 01:40:00):

- `class(Prof) = S` ise profesörün oluşturduğu `TakeAPeek` tablosu da `class(TakeAPeek) = S` olur.
- Diğer kullanıcılar (öğrenciler gibi) `class(student) = C` ise okuma özelliği nedeniyle `TakeAPeek` tablosunu okuyamaz.

Hoca, gerçek hayatta seviyelerin baştan buna göre ayarlanacağını örnekledi: profesörler secret, dekan top secret, öğrenciler, sekreterler ve asistanlar classified olabilir. Profesör veriyi kopyalasa da classified öğrenci onu göremez. Öğrenci de secret olsaydı yapılacak bir şey olmazdı.

### 8.5 Tricky senaryosu

İkinci açık senaryosu daha profesyoneldir (ekrandan, 01:45:00):

```text
User «Tricky» : CREATE TABLE T ( .... )
«Tricky» : GRANT insert on T to Prof;
Tricky modify app code of User «Prof» that enters Student Grades by
writing(copying) grades into table T.
«Prof» enters grades that is supposed to be secret. However, it is seen by «Tricky».
```

Burada hile yapan profesör değil, Tricky'dir. Profesörün bu yetkiden haberi olmak zorunda değildir. Tricky'nin profesörün uygulama kodunu nasıl değiştirdiği (ofise girmesi, bilgisayarın güvenlik engellerini aşması) veritabanı güvenliğinin sorumluluğu dışındadır. Değiştirilen uygulama, profesör notları `ENROLL` tablosuna girerken aynı notları T tablosuna da kopyalar. Ertesi sabah profesör notları girer ve gizli olması gereken notlar Tricky'nin tablosuna aktarılır.

Zorunlu modelde:

```text
class(Prof) = S  -->  class(Application) = S
class(Tricky) = C  -->  class(T) = C
Due to Write prop. Prof's application CANNOT write to T.
```

C seviyesindeki bir kişi yalnız C seviyesinde nesne oluşturabilir. Profesörün uygulaması S seviyesinde olduğu için kendisinden daha düşük seviyedeki T tablosuna yazamaz; bu, bilginin aşağı akması demek olurdu ve yazma özelliği bunu engeller. Takdire dayalı modelde buna engel olacak hiçbir şey yoktu. Hoca, Tricky de S seviyesinde olsaydı bunun yine olabileceğini de ekledi.

### 8.6 Bir sorguyu kim çalıştırabilir?

Slayttaki kısa örnekte bir sorgu `ENROLL`, `SECTION` ve `COURSE` tablolarını birlikte okur. `ENROLL` secret, `SECTION` classified, `COURSE` unclassified ise sorguyu yalnız en yüksek seviyeli tablo kadar (en az secret) seviyesi olan biri çalıştırabilir. Sorgunun ürettiği tablonun seviyesi de secret olmalıdır; classified olsaydı secret bir veri classified hale getirilmiş ve güvenlik bozulmuş olurdu.

<!-- BELİRSİZ: Bu sorgunun slayttaki tam metni karede kesik ("select c.Title ..."); seviye değerleri hocanın sözlü anlatımından alındı. -->

## 9. Örtülü Kanallar, OLTP/OLAP ve İstatistiksel Çıkarım

### 9.1 Örtülü kanal kavramı

Aradan sonra hoca "covert" kelimesinin "örtmek" anlamındaki cover'dan geldiğini söyledi: örtülü, gizli kapaklı kanallar. Bu kanallardan bazı bilgiler dolaylı olarak çıkarılabilir (inference). Slayttaki başlıklar (ekrandan, 02:05:00):

- Daha yüksek güvenlik seviyesindeki veritabanı nesneleri hakkında bilgi çıkarımı (zorunlu model).
- İstatistiksel veritabanlarında (OLAP, veri ambarı gibi) çıkarım.
- Dağıtık veritabanları (daha karmaşık senaryolar).

Hoca, veritabanının olayın çekirdeği olduğunu; üzerinde uygulama katmanı, dağıtık sistemler gibi başka katmanlar bulunduğunu ve her katmanda ayrı güvenlik açıkları çıktığını söyledi. Ne yapılırsa yapılsın mutlaka bir açık kalır; bu yüzden daha sağlam sistemler için yeni protokol, yöntem ve algoritma arayışı yaygındır.

### 9.2 Zorunlu modelde örtülü kanal

Slayttaki tablo (ekrandan, 02:05:00):

| Eid | SectionId | StudentId | Grade | Security Class |
|---|---|---|---|---|
| 101 | 10 | 1234 | A | S |
| 102 | 11 | 1235 | B | C |

- U (unclassified) yetkisindeki kullanıcı 0 satır görür.
- S ya da TS yetkisindeki kullanıcı okuma özelliği sayesinde 2 satır görür.
- C yetkisindeki kullanıcı 1 satır görür.

Senaryo: C yetkisindeki kullanıcı `insert <101, .....>` komutunu girer.

- Kabul edilirse: birincil anahtar (PK) ihlali olur.
- Reddedilirse: örtülü kanal! Kullanıcı, göremediği 101 numaralı kaydın var olduğunu öğrenir; bilgi dışarı sızmış olur.

Hoca, bu bilginin belki işe yaramayabileceğini, ama kullanıcının göremeyeceği bir yeri "okumuş" olduğunu vurguladı. Not gibi başka niteliklerde de benzer örnekler kurulabilir. Bu sorunun zorunlu modeldeki çözümlerinin ne olduğu, merak edenler için bir araştırma konusu olarak bırakıldı.

> **Ek bilgi (derste anlatılmadı):** Bu sorun için literatürde önerilen yaklaşımlardan biri polyinstantiation'dır: aynı birincil anahtar değeriyle farklı güvenlik seviyelerinde ayrı satırların bulunmasına izin verilir. Böylece C seviyesindeki kullanıcının eklemesi reddedilmez ve gizli satırın varlığı sızmaz.

### 9.3 OLTP ve OLAP

Hoca, güvenlikle doğrudan ilgili olmasa da veri dünyasında mutlaka bilinmesi gereken iki sistem türünü anlattı (ekrandan, 02:10:00):

| | OLTP | OLAP |
|---|---|---|
| Uygulama | işlemsel uygulama (transactional app) | analiz, raporlama |
| Özellikler | çok sayıda işlem, hızlı işleme, normalize veri, çok tablo | büyük hacimli veri, yavaş sorgular, denormalize veri, az tablo |
| Tipik soru | "Who bought X?" | "How many people bought X?" |

OLTP (online transaction processing) tek tek kayıtlara erişen nokta sorgularla çalışır: bir kişinin kredi kartı numarasına erişmek, bir koltuk rezervasyonu yapmak, bir kitap satın almak gibi. İşlem esaslıdır; doğruluk ve veri bütünlüğü çok önemlidir. Kredi kartından para çekerken tek bir kişiyle ilgili hassas bir işlem yapılır.

OLAP (online analytical processing) raporlama içindir. Üniversitedeki öğrencilerin ortalaması gibi raporlarda binde birlik bir hata çok fark etmez. Bütün veriye erişip rapor çıkarılır; sorgular ortalama, en büyük, en küçük, sayım gibi kümeleme sorgularıdır. İstatistiksel veritabanları bu esasla çalışır. Derste kullanılan sistemler ikisine de izin veren karma sistemlerdir; OLAP'ta yüksek performans istenirse özel bir OLAP sunucusu, işlem esaslı bir sistem istenirse OLTP kurulur.

### 9.4 İstatistiksel veritabanında çıkarım

OLAP yalnız istatistiksel sorgulara izin verir; tek satıra erişim (random access) yasaktır. Slayttaki tablo (ekrandan, 02:15:00):

| Sid | SName | Major | Age | GPA |
|---|---|---|---|---|
| 101 | Mehmet | 10 | 24 | 2,36 |
| 102 | Ahmet | 12 | 35 | 3,7 |

Tablo gerçekte yüzlerce, binlerce satır içerir; bu yalnız temsilidir. Yaş ve GPA gizli bilgilerdir; Tricky'nin bunlara erişme yetkisi yoktur. Gerçek hayatta bilinebilecek bir varsayım yapalım: herkes Ahmet'in en yaşlı öğrenci olduğunu biliyor (veritabanının buna yapabileceği bir şey yoktur). Tricky, Ahmet'in yaşını ve GPA'sını öğrenebilir mi?

- **Q1:** "Yaşı X'ten büyük eşit kaç öğrenci var?" Tricky bu soruyu X'i artırarak tekrar tekrar sorar. Cevap 1 olduğunda (X=35) en yaşlı öğrencinin, yani Ahmet'in 35 yaşında olduğunu anlar. `select age from ... where name = ...` gibi tek satıra erişen bir sorgu yapmadı; yalnız istatistiksel sorgu kullandı.
- **Q2:** "Yaşı 35'ten büyük eşit öğrencilerin en büyük GPA'sı nedir?" Bu grupta yalnız bir kişi olduğunu biliyor; "sanki bir grup varmış gibi" en büyük değeri sorarak Ahmet'in GPA'sının 3,7 olduğunu öğrenir.

**Soru:** Ahmet 37, ikinci en yaşlı öğrenci 34 yaşında olsaydı, X=35 için de cevap 1 olurdu. Ahmet'in 35 yaşında olduğunu nereden biliyoruz? **Cevap:** Sınır değeri yakalamak için bir kontrol daha gerekir. X'i artırmaya devam ederiz; 35, 36, 37 için cevap 1, 38 için 0 çıkar. Böylece yaşın 37 olduğu anlaşılır (büyüktür ya da büyük eşit kullanılmasına göre mantık buna uyarlanır).

### 9.5 Önlem ve aşılması

İlk akla gelen çözüm, istatistiksel veritabanının her sorgunun arka planda belli sayıda satır üzerinde çalışmasını şart koşmasıdır. Bu, kullanıcının ya da yöneticinin değil, sistemin içsel bir tedbiridir; istatistiksel veritabanları genelde böyle çalışır. Ama bu engel de aşılabilir (ekrandan, 02:20:00 ve 02:25:00):

```text
«Each query MUST involve at least N rows to run»
- Q1 runs. But Q2 fails. Tricky is decisive, does not give up :)..
- Tricky repeatedly ask : Q1: «How many students are there whose age is
  greater_equal (>=) than X?» (increment X until Result is N) , Say, X=28
- Q3: «What is the sum of GPA of all students whose age is greater_equal (>=)
  than X=28?» --> The result includes «Ahmet»'s GPA.
- Q4: «What is the sum of GPA of all students other than «Ahmet», whose age is
  greater_equal (>=) than X=28 and including «himself(Tricky)?»
- Ahmet's GPA= Q3- (Q4-Tricky's own GPA) --> Tricky gets Ahmet's GPA=3,7
```

Q1 bütün tablo üzerinde çalıştığı için bu kurala rağmen çalışır; Q2 ise tek kişilik grup üzerinde çalıştığı için reddedilir. Tricky vazgeçmez:

1. Q1'i tekrarlayarak N elemanlı bir alt grup bulur; örneğin yaşı 28'den büyük eşit öğrenciler N kişidir. Bu grup sonraki sorguların üzerinde çalışacağı kümedir ve Ahmet'i içerir.
2. Q3 ile bu grubun GPA toplamını öğrenir. Bu toplam Ahmet'in GPA'sını içerir; hedefe bir adım yaklaşılmıştır.
3. Q4 ile Ahmet hariç, Tricky dahil aynı koşuldaki öğrencilerin GPA toplamını sorar. Koşul kısmına `SName <> 'Ahmet'` ya da `SName = 'Tricky'` gibi yüklemler yazılabilir; yasak olan, select kısmında tek tek satırlara erişmektir. Bu sorgu da N elemanlı bir küme üzerinde çalışır, dolayısıyla kurala takılmaz.
4. Tricky kendi GPA'sını bildiği için: Ahmet'in GPA'sı = Q3 - (Q4 - Tricky'nin GPA'sı).

Q3'te grup Ahmet ve diğer N-1 kişiden oluşur. Q4'te grup aynı N-1 kişi ve Tricky'den oluşur. Q4'ten Tricky'nin kendi GPA'sı çıkarılınca N-1 kişinin toplamı, bu da Q3'ten çıkarılınca Ahmet'in GPA'sı kalır.

Hoca, akla gelebilecek bir soruyu da cevapladı: Tricky neden önce N elemanlı bir alt grup bulmak zorunda? Çünkü sorgunun select kısmına "Ahmet'in değerini çıkar, benimkini ekle" gibi tek satıra erişen ifadeler yazamaz. Kümeleme bütün tablo üzerinde de yapılamaz, çünkü Tricky'nin grubun dışından gelip Ahmet'in yerine girmesi için Ahmet'i içeren ama Tricky'yi içermeyen bir alt grup gerekir. Hoca bu noktanın kaydı tekrar dinleyerek düşünülmesini önerdi.

### 9.6 Toparlama: güvenlik

Benzer şekilde dağıtık veritabanlarında daha karmaşık senaryolarla bilgi sızabilir. Ne kadar masraflı güvenlik sistemleri kullanılırsa kullanılsın, örtülü kanallarla bilgi sızması olabilir. Örtülü kanallar hem zorunlu modelde hem istatistiksel veritabanlarında görülür. Çok gizli sistemlerde (askeri, devletle ilgili sistemler) takdire dayalı yöntem tek başına yeterli değildir; zorunlu yöntem de kullanım esnekliği açısından tek başına yeterli değildir. İkisi birlikte, ahenk içinde çalıştığında hem esneklik hem de oldukça güvenli bir sistem elde edilir. Örtülü kanallar ise ayrı bir araştırma konusudur.

## 10. Veritabanı Programlamaya Giriş

### 10.1 Neden veritabanı programlama?

Yedinci sunumda hoca, bu konuların her birinin ayrı bir dünya ve ayrı bir kurs konusu olduğunu, derste yalnız küçük program parçaları üzerinden geçileceğini söyledi. Sözdizimi ve hata ayıklama gibi işler öğrencinin gayretine kalır; laboratuvarda yapılacak projelerde PHP, .NET, Java gibi bir dil seçilerek bu konular uygulanabilir.

Veritabanının gerçek dünyaya açılması için, veritabanının içindeki saklı yordamlar, fonksiyonlar ve trigger'ların ötesinde, üst seviyeli programlama dillerinden bağlantı kurulup verinin çekilmesi ve sorgulanması gerekir. Slayttaki ifadeyle amaç, veritabanına etkileşimli arayüzler yerine bir uygulama programından erişmektir. Etkileşimli arayüz (konsol) kullanışlıdır ama yeterli değildir. Web uygulamalarında iş mantığı, veritabanı katmanı, uygulama mantığı ve sunum katmanı gibi farklı katmanlar bulunur.

### 10.2 Temel adımlar ve bağlantı havuzu

Veritabanı programlamanın temel adımları (ekrandan, 02:35:00):

1. İstemci program, veritabanı sunucusuna bir bağlantı açar.
2. İstemci program veritabanına sorgu ve/veya güncelleme gönderir.
3. Veritabanı erişimine artık gerek kalmayınca bağlantıyı kapatır.

Veritabanı sunucusunun sağlayabileceği bağlantı sayısı sınırlıdır (100, 200, 1000 gibi); bu bilgi veritabanı kataloglarında sunucu bilgilerine bakılarak görülebilir. Sunucu sonuçta bir süreç (örneğin bir postgres süreci) olarak çalışır ve açabileceği thread sayısı sınırlıdır. Buna rağmen PostgreSQL, Oracle, MS SQL Server gibi sistemler aynı anda yüzlerce, binlerce istemciye hizmet verir. Bunu sağlayan kavram **bağlantı havuzu (connection pooling)**dur.

Kullanıcı veritabanından bir form alır, doldurur ve geri gönderir; form doldurulurken bağlantının sürekli açık kalmasına gerek yoktur. Üç katmanlı yapının uygulama sunucusu kısmında bağlantılar akıllıca paylaştırılır: mantıksal olarak binlerce kullanıcı bağlı görünse de fiziksel olarak, örneğin 100 kanal paylaşılarak veritabanına erişilir. Slayttaki çizimde C1, C2, ..., C100 istemcileri bir ara katman üzerinden DBMS'e bağlanır. Hoca bunu işletim sistemlerindeki zaman paylaşımı ve çoklu programlamaya benzetti: orada süreç zamanlaması yapıldığı gibi burada da bağlantı zamanlaması yapılır. Bu ara katman, üç katmanlı yapının yaygınlaşmasında önemli bir etkendir. Aksi halde klavye hızında doldurulan bir form süresince bağlantı boşuna meşgul edilirdi.

### 10.3 Impedance uyumsuzluğu

Veritabanı programlamanın tipik bir problemi impedance uyumsuzluğudur (impedance mismatch). Hoca bunun elektrik mühendisliğinden gelen bir terim olduğunu söyledi. SQL sistemleri küme (set) tabanlıdır; uygulama programları ise struct ya da nesne gibi veri tipleri kullanır, küme ya da torba (bag) yapısına sahip değildir. Ayrıca veri tipleri arasında da uyumsuzluk vardır. Bunların birbirine bağlanması (bind) gerekir. Bu köprüyü kuran kalıcılık (persistence) mimarileri vardır; hoca Java için JPA'yı örnek verdi, .NET için de benzerlerinin olduğunu söyledi. Bu katmanlar veritabanı ile uygulama arasındaki veri akışını hızlandırır ve uyumsuzluğu hafifletir.

### 10.4 Uygulama programı yaklaşımları

Slayttaki üç yaklaşım (ekrandan, 02:40:00):

1. **Gömülü komutlar (Embedded SQL, SQLJ):** veritabanı komutları genel amaçlı bir programlama diline gömülür. Yavaştır ve taşınabilir değildir (farklı platformlarda yeniden derlenmesi gerekir).
2. **Veritabanı fonksiyonları kütüphanesi (JDBC):** ana dilin veritabanı çağrıları için kullanabildiği bir API'dir. Çalışma düzeyinde (DBMS'e özgü sürücü üzerinden) hızlı ve taşınabilirdir. Uygulama aynı anda birden çok farklı veritabanına erişebilir.
3. **Yepyeni, tam teşekküllü bir dil:** impedance uyumsuzluğunu en aza indirir. En hızlıdır ama çok esnek değildir.

Hoca gömülü SQL'in kullanımının kolay ama yavaş olduğunu, çünkü derleme sırasında veritabanına özel komutların bir ön işlemden geçmesi gerektiğini söyledi. Derleme süresinin uzaması küçük bir şey gibi görünse de ürünün ortaya çıkma sürecinde önem kazanır. Kütüphane yaklaşımında, veritabanına erişim fonksiyonları uygulamaya bağlanır (link) ve verimli kullanılır; dinamik kütüphaneler güncellendiğinde uygulamalar güncellemeyi otomatik alabilir, bu da taşınabilirlik sağlar. Üçüncü yaklaşımı hoca saklı yordamlarla (stored procedures) eşleştirdi: en hızlıdır, ama for döngüsü, değişken tanımı gibi kullanılabilecek yapısal araçlar daha kısıtlıdır. Esneklik açısından kütüphane yaklaşımı ortada kalır.

### 10.5 Gömülü SQL örneği

Gömülü SQL'de genel amaçlı dilin içinde SQL komutları görülür. SQL'in bulunduğu kod bölgesine `EXEC SQL` ile girilir ve `END-EXEC` ile çıkılır. Uygulama kodu ile bu bölge arasında köprü olarak **paylaşılan değişkenler (shared variables)** kullanılır; bu değişkenler gömülü bölgede iki nokta üst üste (`:`) ön ekiyle anılır. Değişkenler önce bir declare section içinde, kullanılan veritabanının (derste "company" veritabanı) nitelik tiplerine uygun şekilde tanımlanır. Sonra veritabanına yetkilendirme bilgisiyle bağlanılır, gerekirse başka bir bağlantıya geçilir ve iş bitince bağlantı kapatılır. Slayttaki bağlantı komutları (ekrandan, 02:45:00):

```sql
... AUTHORIZATION user-account-info;   -- bağlantı kurma komutunun son satırı
SET CONNECTION connection-name;        -- etkin bağlantıdan başkasına geçme
DISCONNECT connection-name;            -- bağlantıyı kapatma
```

<!-- BELİRSİZ: Bağlantı kurma komutunun ilk satırı ve declare section slaytı karede görünmüyor; yalnız "AUTHORIZATION user-account-info;" satırı okunuyor. -->

Örnek 1, tek bir satırın okunması (ekrandan, 02:45:00):

```c
loop = 1;
while (loop) {
    prompt ("Enter SSN: ", ssn);
    EXEC SQL
        SELECT FNAME, LNAME, ADDRESS, SALARY
        INTO :fname, :lname, :address, :salary
        FROM EMPLOYEE where SSN == :ssn;

        if (SQLCODE == 0) printf(fname, ...);
        else printf("SSN does not exist: ", ssn);
        prompt("More SSN? (1=yes, 0=no): ", loop);
    END-EXEC
}
```

Program, uygulama seviyesinde kullanıcıdan (konsoldan ya da bir formdan) bir SSN (kimlik numarası) okur. Gömülü bölgede `EMPLOYEE` tablosundan o kişinin adı, soyadı, adresi ve maaşı çekilir ve `INTO` ile paylaşılan değişkenlere aktarılır. `:ssn` değişkeni yüklem (WHERE) kısmında da kullanılır. Bu değişkenler artık uygulamada istenen şekilde kullanılabilir. Komutun sonucu `SQLCODE` ile kontrol edilir: 0 ise sorgu başarıyla çalışmıştır ve sonuç yazdırılır; değilse (pozitif ya da negatif kodlarla) hata mesajı verilir. Hata türlerine (bağlantı hatası gibi) göre istisna işleme bu kodlarla şekillendirilebilir.

> **Ders sonrası not:** Slayttaki `SSN == :ssn` ifadesinde SQL karşılaştırma işleci `=` olmalıdır; `==` C diline özgüdür. Ayrıca slayttaki kod büyük olasılıkla bir sözde koddur: `if/printf/prompt` satırları C koduna aittir ve gerçek bir gömülü SQL programında SQL bloğunun dışında yer alır.

> **Ek bilgi (derste anlatılmadı):** Standart gömülü SQL'de `SQLCODE = 0` başarı, `SQLCODE = 100` "veri bulunamadı" (örneğin aranan SSN yok), negatif değerler ise hata anlamına gelir. Hocanın andığı 100 gibi kodlar bu sınıflandırmaya karşılık gelir.

Hoca, sonraki derste gömülü SQL örneklerine devam edileceğini ve temel kavramlardan bahsedileceğini söyledi. Bu örneklerin yalnız anlatılarak değil, yazılıp bağlantı kurularak çalıştırıldığında daha zevkli olduğunu ekledi.

## Örnek Sorular

**1. Blind write** (derste sözlü, 00:27:30; ekrandan, 00:30:00)

Profesörün `ENROLL` tablosunda `Grade` üzerinde update yetkisi ve `ENROLL` üzerinde select yetkisi vardır. Profesör (a) `UPDATE ENROLL SET Grade = 100` ve (b) `UPDATE ENROLL e SET e.Grade = e.Grade + 1` komutlarını çalıştırabilir mi?

> **Çözüm (derste verildi):** (a) Evet; bu bir kör yazmadır, yalnız update yetkisi yeter. (b) Bu komut önce notu okur, bu yüzden update yetkisinin yanında `ENROLL` üzerinde select yetkisi de gerekir. Profesörün select yetkisi olduğu için bu komutu da çalıştırabilir.

**2. Satır düzeyinde yetki** (derste sözlü, 00:25:00)

Profesöre `update(Grade) ON ENROLL` verildiğinde yalnız kendi verdiği derslerin notlarını değiştirebilmesi nasıl sağlanır?

> **Çözüm (derste verildi):** Profesörün tablo üzerindeki yetkileri geri alınır; `current_user` ile yalnız o profesörün şubelerindeki `ENROLL` satırlarını seçen `PROF_ENROLLMENTS` görünümü tanımlanır ve select ile `update(Grade)` bu görünüm üzerinden verilir (bkz. 4.3).

**3. References ve Select** (ekrandan, 00:40:00)

U, V'ye yalnız `SELECT(SId) on STUDENT` verdiğinde V'nin `FK(StudentId) REFERENCES STUDENT` içeren `CREATE TABLE ENROLL` komutu neden reddedilir? Select yetkisi neden yetmez?

> **Çözüm (derste verildi):** Yabancı anahtar tanımlamak için References yetkisi gerekir. Select yetmez, çünkü `ON DELETE NO ACTION` gibi bir seçenekle V, U'nun kendi tablosundan satır silmesini engelleyebilir; yani yabancı anahtar, okuma yetkisinin ötesinde tablo sahibinin işlemlerini kısıtlar.

**4. Grant diyagramı alıştırması** (derste sözlü, 01:22:30)

<!-- BELİRSİZ: Hoca, A, B, C, D kullanıcıları arasında WITH GRANT OPTION ile yapılan üç GRANT'tan sonra D ve C'den REVOKE ile p yetkisinin alındığı daha kapsamlı bir komut dizisini alıştırma olarak bıraktı ve bunun ödev ya da sınavda sorulabilecek tipte bir soru olduğunu söyledi. Bu slaydın karesi yok; komutların tam sırası altyazıdan çıkarılamadı. -->

Verilen GRANT ve REVOKE dizisinden sonra ortaya çıkan grant diyagramı nedir; hangi kullanıcılarda hangi yetkiler kalır?

**5. Basit REVOKE örnekleri** (ekrandan, 01:25:00)

U, `p` yetkisinin sahibidir (`**`). Her durum için REVOKE'tan sonraki diyagramı bulun.

- (a) U → A, U → B, A → B oklarıyla A ve B grant option ile `p` almıştır. `U: REVOKE p FROM A CASCADE`.
- (b) U'dan A'ya iki ayrı ok vardır (A `p` yetkisine grant option ile sahiptir). `U: REVOKE p FROM A CASCADE`.
- (c) U → A (A grant option ile `p` almıştır). `U: REVOKE GRANT OPTION FOR p FROM A CASCADE`.

> **Çözüm (derste verilmedi):** (a) U'dan A'ya giden ok ve A'dan B'ye giden ok kalkar; A `p` yetkisini kaybeder. B, `p`'yi doğrudan U'dan da aldığı için yetkisini (yıldızıyla) korur. Kalan: U (`**`), B (`*`). (b) İki ok da aynı vericiden (U) geldiği için U'nun REVOKE komutu U'nun A'ya verdiği `p` yetkisini kaldırır; A'nın başka bir kaynaktan aldığı `p` olmadığı için A yetkiyi kaybeder. Kalan: yalnız U (`**`). (c) A `p` yetkisini korur ama devretme hakkını kaybeder; A düğümü yıldızsız olur. (Sonuçlar ulaşılabilirlik kontrolüyle doğrulandı.)

**6. Döngülü grant diyagramı** (ekrandan, 01:25:00)

U → A, U → C, C → B, B → A, A → B okları varken önce `U: REVOKE p FROM A CASCADE`, sonra `U: REVOKE p FROM C CASCADE` çalıştırılırsa ne olur?

> **Çözüm (derste verildi):** Birinci komuttan sonra A, `p`'yi B üzerinden (B de C üzerinden U'dan) aldığı için yetkisini korur. İkinci komutla C ve C → B bağı kalkar; A ile B yalnız birbirini destekler ve sahibine bağları koptuğu için ikisi de `p` yetkisini kaybeder (bkz. 7.5).

**7. insert ve insert(A)** (ekrandan, 01:20:00)

`U: GRANT insert ON R to V`, `U: GRANT insert(A) ON R to V`, `U: REVOKE insert ON R from V RESTRICT` komutlarından sonra V'nin hangi yetkisi kalır?

> **Çözüm (derste verildi):** Yalnız `insert` düğümü kalkar; V'nin `insert(A) on R` yetkisi kalır. V'nin hiç yetkisi kalmaması için `insert(A)` da ayrıca geri alınmalıdır.

**8. GRANT OPTION FOR** (ekrandan, 01:20:00)

`U: GRANT p to V WITH GRANT OPTION`, `V: GRANT p to W`, `U: REVOKE GRANT OPTION FOR p from V CASCADE` komutlarından sonra kimde ne kalır?

> **Çözüm (derste verildi):** V `p` yetkisini korur ama artık devredemez (yıldızsız). W'nin V'den aldığı `p` zincirleme kalkar.

**9. Sorguyu kim çalıştırabilir?** (derste sözlü, 01:50:30)

`ENROLL` secret, `SECTION` classified, `COURSE` unclassified iken bu üç tabloyu birlikte okuyan bir sorguyu kim çalıştırabilir ve sonuç tablosunun seviyesi ne olmalıdır?

> **Çözüm (derste verildi):** Okuma özelliği gereği seviyesi en az secret olan biri. Sonuç tablosu da secret olmalıdır; aksi halde secret veri daha düşük seviyeye akmış olur.

**10. Örtülü kanal** (ekrandan, 02:05:00)

101 numaralı kayıt S, 102 numaralı kayıt C seviyesindeyken C yetkisindeki bir kullanıcı `insert <101, ...>` komutunu girerse ne olur?

> **Çözüm (derste verildi):** Kabul edilirse birincil anahtar ihlali olur. Reddedilirse kullanıcı, göremediği 101 numaralı kaydın var olduğunu öğrenir; bu bir örtülü kanaldır.

**11. İstatistiksel veritabanında GPA çıkarımı** (ekrandan, 02:15:00 ve 02:25:00)

Yalnız istatistiksel sorgulara izin verilen ve her sorgunun en az N satırı kapsaması gereken bir veritabanında, en yaşlı öğrencinin Ahmet olduğunu bilen Tricky, Ahmet'in GPA'sını nasıl bulur?

> **Çözüm (derste verildi):** Q1'i X'i artırarak tekrarlayıp Ahmet'i içeren N elemanlı bir grup bulur (yaş $\ge 28$). Q3 bu grubun GPA toplamını, Q4 Ahmet hariç ve Tricky dahil aynı grubun GPA toplamını verir. Ahmet'in GPA'sı = Q3 - (Q4 - Tricky'nin GPA'sı) = 3,7.

## Dersin Toparlaması

Bu derste takdire dayalı yetkilendirmenin ayrıntıları tamamlandı. SQL'de yetkiler GRANT ile verilip REVOKE ile alınır; sütun yetkileri ve `current_user` kullanan görünümler, "ya hep ya hiç" yaklaşımını ince ayarla değiştirir. References yetkisi, yabancı anahtar seçenekleri yüzünden Select'ten daha güçlüdür; WITH GRANT OPTION ise yetkinin kontrolsüz yayılmasına kapı açar. Grant diyagramları bu yayılmayı temsil eder; CASCADE ile geri almada, sahibine bir yoldan bağlı kalan düğümler yetkisini korur, sahipsiz kalanlar kaybeder. Zorunlu erişim kontrolü, hem kullanıcıya hem veriye güvenlik seviyesi vererek takdire dayalı modelin açıklarını Bell-LaPadula'nın okuma ve yazma özellikleriyle kapatır. Ama örtülü kanallar, hem zorunlu modelde hem istatistiksel veritabanlarında bilginin dolaylı yoldan sızabileceğini gösterir.

Dersin sonunda veritabanı programlamaya geçildi: bağlantı açma, sorgu gönderme ve kapatma adımları, bağlantı havuzu, impedance uyumsuzluğu ve üç uygulama yaklaşımı (gömülü SQL, JDBC gibi kütüphaneler, saklı yordam benzeri diller) ele alındı. Gömülü SQL'in ilk örneği incelendi; sonraki derste gömülü SQL örneklerine devam edilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
