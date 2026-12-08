# Ders 8 Genişletilmiş Notu: Veri Bütünlüğü için Assertion ve Trigger'lar; Veritabanı Güvenliği ve Yetkilendirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sorgulamadan Yönetime Geçiş
- 2. Veri Bütünlüğü ve Hazır Kısıtlar
- 3. Assertion
- 4. Trigger'ların Genel Yapısı
- 5. Öğrenci Kayıt Veritabanında Basit Trigger'lar
- 6. Company Veritabanı: Amir Maaşı Trigger'ı
- 7. Türetilmiş Nitelik: Departmanın Toplam Maaşı
- 8. Veritabanı Güvenliği: Kimlik Doğrulama ve Yetkilendirme
- 9. DAC ve MAC
- 10. Yetkiler, GRANT/REVOKE ve Roller
- Örnek Sorular

## 1. Sorgulamadan Yönetime Geçiş

Hoca derse, SQL ile ilgili söylenmesi gerekeni hatırlatarak başladı. SQL birkaç saatlik anlatımla öğrenilecek bir konu değildir, tecrübe ister. Bu dersin hedefi, öğrencilerin orta zorlukta sorguları yazabilir hâle gelmesidir; hoca da sorguları bu düzeyde tuttu. Ancak bununla yetinmemek gerekir: SQL otuz-kırk yıllık, veritabanı dünyasında vazgeçilmez hâle gelmiş bir sorgulama dilidir ve internette çok sayıda ücretsiz eğitim ve sertifika programı vardır. Temel esaslar derste verildi; bunları ileri taşımak öğrencinin gayretine kalır.

Son kullanıcı açısından sorgulama konusu bitti. Bundan sonraki konular veritabanının yönetimi, koordinasyonu ve güvenliğidir. Derste "Veri Bütünlüğü Programlama ve Güvenlik" başlıklı sunum kullanıldı; kapakta Stanford'un "The Complete Book", Sciore'un ders kitabı (bölüm 9-10) ve Raghu & Johannes'in veritabanı kitabı kaynak olarak gösteriliyor (ekrandan, 00:05:00).

## 2. Veri Bütünlüğü ve Hazır Kısıtlar

Veri bütünlüğü, veritabanının tutarlılığını ve doğruluğunu sağlamaktır. Hocanın ifadesiyle "veri bütünlüğü" denince, modellenen o küçük dünyanın ve ilişkisel modelin şartlarının sağlanması kastedilir.

Veritabanı bazı kısıtları kendisi (built-in) sağlar:

- Domain kısıtı: niteliğin değerinin tanımlı değer kümesinden gelmesi.
- Birincil anahtar (varlık bütünlüğü) kısıtı.
- Referans bütünlüğü (yabancı anahtar) kısıtı.

Slayttaki tanımla, genel kısıtlar temel SQL kategorilerine (unique, primary key, not null, foreign key gibi) uymayan kısıtlardır (ekrandan, 00:10:00). O küçük dünyaya özgü bu kuralları sistem kendiliğinden sezemez; bunları programlama araçlarıyla tanımlamak gerekir. Bu araçlar yine SQL'e dayanır, ama olaya bir hareket katar: yalnız statik bir sorgu gönderip cevabını almayız; arka planda bazı işlemler olduğunda bazı şartların sağlanması denetlenir. Hoca bu araçları "program parçacıkları" diye andı. İki tür görüldü: assertion ve trigger.

## 3. Assertion

### 3.1 Genel biçim

Assertion (sağlama) mekanizmasında önce bir kısıt adı, ardından `CHECK`, ardından bir koşul gelir (ekrandan, 00:10:00):

```sql
CREATE ASSERTION <kısıt_adı>
CHECK (<koşul>);
```

Kısıta verilen ad, sonradan hatırlanabilecek ve kullanılabilecek anlamlı bir ad olmalıdır. Koşul çoğunlukla `NOT EXISTS (...)` ya da `EXISTS (...)` içerir: istenmeyen durumu bulan bir sorgu yazılır ve "böyle bir durum hiç olmasın" denir. Hoca, öğrencilerin proje için kurdukları kendi veritabanlarında da buna benzer kısıtlar yazabileceklerini söyledi.

### 3.2 Maaş kısıtı (Company veritabanı)

Kural: "The salary of an employee must not be greater than the salary of the manager of the department that the employee works for", yani bir işçinin maaşı, çalıştığı departmanın yöneticisinin maaşından büyük olamaz. Hoca bunun oldukça gerçekçi bir kural olduğunu belirtti. Sorguda `EMPLOYEE` tablosu iki kez (işçi için `E`, yönetici için `M`) ve `DEPARTMENT` tablosu bir kez kullanılır. İşçiden, bağlı olduğu departmana, oradan departmanın yöneticisinin SSN'ine ve böylece yöneticinin kendisine (`M`) ulaşılır:

```sql
CREATE ASSERTION SALARY_CONSTRAINT
CHECK (NOT EXISTS ( SELECT *
                    FROM EMPLOYEE E, EMPLOYEE M, DEPARTMENT D
                    WHERE E.SALARY > M.SALARY AND
                    E.DNO=D.NUMBER AND
                    D.MGRSSN=M.SSN))
```

(ekrandan, 00:10:00; slaytta anahtar kelime `CREAT` diye yazılmış, doğrusu `CREATE`.)

Hocanın vurguladığı gibi kurgu basittir: iç içe sorgu yoktur, yalnız bir birleştirme vardır. Arka planda bir eylem de yoktur; ekleme, silme ya da tablonun oluşturulması, ne olursa olsun bu durum hiçbir zaman oluşmamalıdır.

### 3.3 Öğrenci kayıt veritabanı

Örneklerde kullanılan ikinci veritabanı öğrenci kayıt veritabanıdır. Şeması (ekrandan, 00:15:00):

- `STUDENT(SId, SName, GradYear, MajorId)`
- `DEPT(DId, DName)`
- `COURSE(CId, Title, DeptId)`
- `SECTION(SectId, CourseId, Prof, YearOffered)`
- `ENROLL(EId, StudentId, SectionId, Grade)`

**Section kapasitesi.** `ENROLL` tablosu section'lara göre gruplanır ve her section'a kaç öğrencinin kaydolduğu sayılır; bu sayı 30'dan fazla olmamalıdır. Hoca, gruplayıp sayan sorguyu yazmayı zaten öğrendiğimizi; assertion için yapılan tek şeyin bu sorguyu `CREATE ASSERTION ... CHECK (NOT EXISTS (...))` kalıbına yapıştırmak olduğunu söyledi.

```sql
create assertion MaxEnrollments
  check (not exists
         select e.SectionId from ENROLL e
         group by e.SectionId
         having count(e.EId) > 30)
```

<!-- BELİRSİZ: Bu assertion'ın ve 3.5'teki assertion'ın slaytı karelerde yok; kodlar anlatımdan ve ekrandaki şemadan kuruldu, adları tahmindir. -->

### 3.4 Geçerli mezuniyet yılı

"Bir öğrencinin mezuniyet yılı en az 1863 olmalıdır" kısıtı (ekrandan, 00:15:00):

```sql
create assertion ValidGradYear
  check (not exists
         select s.*
         from STUDENT s
         where s.GradYear < 1863)
```

Bu kural veri girişindeki hataları yakalar: örneğin 1890 yazılacakken yanlışlıkla 1790 yazılabilir. Kural ihlal edildiğinde o işleme izin verilmez; sistem o operasyona karşı hata mesajı verir. Bu, ekleme de olsa güncelleme de olsa geçerlidir. Hoca bunun denenmesini önerdi: assertion'ı yazdıktan sonra ona aykırı bir `INSERT` ya da `UPDATE` yazıp hatayı görmek.

### 3.5 Bir dersin yalnız bir section'ı

Son örnekte bir öğrenci aynı dersin birden fazla section'ına kaydolamaz (birden çok farklı ders alabilir, o ayrı). `ENROLL` ile `SECTION` birleştirilir; öğrenci ve ders bazında gruplanır. Böylece her grup, bir öğrencinin aldığı bir dersi temsil eder. Her grup içindeki section kimlikleri sayılır; bu sayı birden büyük olmamalıdır:

```sql
create assertion OneSectionPerCourse
  check (not exists
         select e.StudentId, k.CourseId
         from ENROLL e, SECTION k
         where e.SectionId = k.SectId
         group by e.StudentId, k.CourseId
         having count(k.SectId) > 1)
```

Hoca benzer kurallara gerçek hayattan bir örnek de verdi: ortalaması belli bir değerin altında olan öğrencilerin en fazla beş ders alabilmesi gibi bir kural da aynı yaklaşımla yazılabilir.

> **Hocanın vurgusu:** Bu ya da benzer zorlukta assertion örnekleri yazılabilmelidir. Daha zor bir assertion verilip "burada ne yapılıyor, hangi şart sağlanıyor" diye de sorulabilir; bu çıkarımı yapabilmek gerekir.

## 4. Trigger'ların Genel Yapısı

### 4.1 Olay, koşul, eylem

Slayttaki tanıma göre trigger'ın amacı bir veritabanını izlemek ve bir koşul oluştuğunda eylem başlatmaktır; trigger'lar bu koşullara göre otomatik olarak çalışan eylemlerdir. Assertion'a benzer bir sözdizimiyle ifade edilir ve şunları içerir (ekrandan, 00:20:00):

- Olay (event): ekleme, silme ya da güncelleme gibi bir işlem.
- Koşul (condition): isteğe bağlıdır.
- Eylem (action): koşul sağlandığında yapılacak iş.

Hoca bütün bu konuyu yine veri bütünlüğü başlığı altında ele aldı: trigger'lar bütünlüğü daha ayrıntılı sağlayan program parçacıklarıdır.

### 4.2 Oluşturma ve değiştirme

Slayttaki üç biçim şunlardır (ekrandan, 00:20:00):

- `CREATE TRIGGER <name>`: trigger oluşturur.
- `ALTER TRIGGER <name>`: var olduğu varsayılan bir trigger'ı değiştirir.
- `CREATE OR ALTER TRIGGER <name>`: trigger yoksa oluşturur, varsa değiştirir.

Hocaya göre son biçim daha kullanışlıdır: arka planda trigger'ın var olup olmadığını bilmediğimiz için, bu biçimle önceden bir hatayla karşılaşmadan çalışılır. Aynı yapı fonksiyon ve prosedürler için de kullanılır.

> **Ek bilgi (derste anlatılmadı):** `CREATE OR ALTER` biçimi SQL Server'da kullanılır. PostgreSQL ve Oracle'da aynı işi `CREATE OR REPLACE` yapar.

### 4.3 Olaylar ve zamanlama

Genel yapıda trigger'ın adı, olay, tablo adı, koşul ve eylem yer alır. Olay bir tablo üzerindeki ekleme (`INSERT`), silme (`DELETE`) ya da değişiklik (`UPDATE`) olabilir. Okuma bir olay değildir; tabloda bir hareket olması gerekir. Eylemin zamanı için şu anahtar kelimeler kullanılır:

- `BEFORE`: olaydan önce.
- `AFTER`: olaydan sonra.
- `INSTEAD OF`: o işlemi yapma, onun yerine bunu yap.

En çok `BEFORE` ve `AFTER` kullanılır. Hocaya göre koşulu yazmak çoğu zaman görece kolaydır; eylemin yazılması ve bütün kurgunun hazırlanması ise karmaşıklaşabilir.

### 4.4 Satır düzeyi ve ifade düzeyi

Aynı trigger iki türlü yazılabilir:

- `FOR EACH ROW` (satır esaslı): olayın değiştirdiği her satır için eylem bir kez çalışır. Satırın eski ve yeni hâline başvurulur.
- `FOR EACH STATEMENT` (ifade esaslı): bir ifade kaç satırı değiştirirse değiştirsin eylem bir kez çalışır. Bu kez işlem yapılan yapı parçası tablodur; tablonun eski ve yeni hâline başvurulur.

Satır düzeyli trigger'ı yazmak çoğu zaman (her zaman değil) daha kolaydır. İfade düzeyli trigger'ı yazmak daha zordur, ama performansta daha avantajlıdır. Hoca, arka planda sistemin bunu gerçeklemek için birçok iş yaptığını, profesyonelleştikçe ifade düzeyli trigger'larla sistemi daha az yoran fonksiyonlar yazılabileceğini söyledi. Genel sözdizimi sayfasının ANSI ya da Oracle'a göre yazıldığını belirtti; olaylar `AFTER INSERT`, `AFTER UPDATE`, `AFTER DELETE` gibi önce/sonra ve satır/ifade düzeyi seçenekleriyle birleştirilir.

## 5. Öğrenci Kayıt Veritabanında Basit Trigger'lar

### 5.1 Not değişikliğini loglama

İlk örneğin adı `LogGradeChange`'dir. Hoca, sınavda bu adın yerine "X" yazılıp trigger'ın ne yaptığına bakarak ad koymanın ya da ne yaptığını söylemenin istenebileceğini belirtti.

```sql
create trigger LogGradeChange
  after update of Grade in ENROLL
  for each row
  referencing old row as oldrow, new row as newrow
  when oldrow.Grade <> newrow.Grade
    insert into GRADE_LOG(UserName, DateChanged, EId,
                          OldGrade, NewGrade)
    values(current_user, current_date, newrow.EId,
           oldrow.Grade, newrow.Grade)
```

(ekrandan, 00:25:00.)

- Olay: `ENROLL` tablosunun `Grade` niteliğinin güncellenmesinden sonra. Değişikliğe izin verilir, değişiklikte sorun yoktur.
- Düzey: `for each row`. Satırın eski ve yeni hâli için iki değişken (`oldrow`, `newrow`) tanımlanır; ifade düzeyinde olsaydı tablonun eski ve yeni hâli tanımlanırdı. Hoca bu sözdiziminin büyük olasılıkla PostgreSQL'e uygun olduğunu söyledi.
- Koşul: eski not yeni nottan farklı ise. Satır güncellenmiş ama aynı not yeniden girilmiş olabilir; bu durumda log yazmaya gerek yoktur.
- Eylem: önceden var olan `GRADE_LOG` tablosuna, sistem fonksiyonlarıyla elde edilen kullanıcı adı (`current_user`) ve tarih (`current_date`), `ENROLL` kaydının kimliği (`EId`) ve eski/yeni not yazılır.

Hoca, sistemin bu değişiklikleri arka planda zaten log dosyalarına yazdığını hatırlattı. Ancak bu loglar geçicidir; veritabanının kapasitesine göre bir haftalık loglar silinebilir ya da arşive atılabilir ve onlara ulaşmak zorlaşır. Kalıcı bir log tablosu, yapılan değişikliklerin güvenlik amaçlı sürekli izini tutar.

### 5.2 Uygunsuz mezuniyet yılını düzeltme

İkinci örnek `FixBadGradYear`'dır (ekrandan, 00:30:00):

```sql
create trigger FixBadGradYear
  after insert in STUDENT
  for each row
  referencing new row as newrow
  when newrow.GradYear > 4 + extract(YEAR, current_date)
    set newrow.GradYear = null
```

`STUDENT` tablosuna bir ekleme olduğunda ekleme yapılır, ardından her satır için yeni satıra bakılır. Sözdizimi `referencing new row as newrow` biçimindedir; `newrow` yerine başka bir değişken adı da verilebilir. Koşulda `current_date`'ten bu yıl `extract` ile çekilir. Mezuniyet yılı bu yıldan dört yıldan daha sonra ise eylem onu NULL yapar; NULL değerler sonradan kontrol edilip düzeltilir.

> **Ders sonrası not:** Hoca örnek olarak 2020'de kaydedilen bir öğrenci için 2024 yerine yanlışlıkla 2022 girilmesini verdi. Slayttaki koşul yalnız "bu yıl + 4"ten büyük yılları yakalar; 2022 bu koşulu sağlamaz ve NULL yapılmaz. Hocanın örneği ancak koşul `<>` olsaydı geçerli olurdu.

Hoca bunun daha da şekillendirilebileceğini söyledi: `BEFORE` ile ekleme yapılmadan önce kontrol edilir; işlem sekteye uğramaz, ama hatalı girişte NULL yerine varsayılan olarak bu yılın dört fazlası yazılarak değer düzeltilir.

## 6. Company Veritabanı: Amir Maaşı Trigger'ı

### 6.1 Şema

Basitleştirilmiş company veritabanında iki tablo vardır (ekrandan, 00:35:00):

- `EMPLOYEE(NAME, SSN, SALARY, DNO, SUPERVISOR_SSN)`
- `DEPARTMENT(DNAME, DNO, TOTAL_SAL, MANAGER_SSN)`

`TOTAL_SAL` niteliği 7. bölümde ele alınır.

### 6.2 Trigger

İlk örnek (Example 1), ekleme ve güncelleme işlemlerinde bir işçinin maaşını amirininkiyle (supervisor) karşılaştıran trigger'dır. Assertion örneğindeki yapıya benzer, ama orada departman yöneticisi vardı, burada işçinin amiri vardır. İş tek tabloda kaldığı için birleştirme gerekmez.

```sql
CREATE TRIGGER INFORM_SUPERVISOR
BEFORE INSERT OR UPDATE OF
  SALARY, SUPERVISOR_SSN ON EMPLOYEE
  FOR EACH ROW
    WHEN
    NEW.SALARY> (SELECT SALARY FROM EMPLOYEE
                 WHERE SSN=NEW.SUPERVISOR_SSN))
    INFORM_SUPERVISOR (NEW.SUPERVISOR_SSN,NEW.SSN);
```

(ekrandan, 00:40:00; slayttaki parantez dengesizliği olduğu gibi aktarıldı.)

- Bu kuralı hangi olaylar tehdit eder? Silme etmez, kayıt zaten silinir. Yeni işçi eklenince eklenen kişinin maaşı amirininkiyle karşılaştırılmalıdır. Güncellemede ise maaş ya da amir (`SUPERVISOR_SSN`) değişince kural tehdit altındadır.
- Hocanın belirttiğine göre bu Oracle sözdizimidir; satır düzeyinde ayrıca adlandırma yapmadan yeni ve eski satıra `NEW` ve `OLD` ile başvurulur.
- Koşul: yeni satırın maaşı, yeni satırdaki `SUPERVISOR_SSN`'e sahip kişinin maaşından büyükse.
- Eylem: amiri bilgilendiren ayrı bir prosedür (`INFORM_SUPERVISOR`) çağrılır: "maaşı senden yüksek biri eklenmeye çalışılıyor". Hoca, böylece istenmeyen ekleme ya da değişikliğin yapılmamış olacağını söyledi.

> **Ders sonrası not:** Slayttaki eylem yalnız bir prosedür çağrısıdır. Bir `BEFORE` trigger'ının işlemi engellemesi için prosedürün büyük olasılıkla bir hata fırlatması gerekir; yalnız bilgilendirme yaparsa ekleme ya da güncelleme yine gerçekleşir.

### 6.3 Trigger kuralı tam garanti ediyor mu?

Slaytta, trigger'ın hemen altında şu not yer alıyor: "Bu VT'da bütün supervisor'ların her zaman yönetiminde bulunan çalışanlardan daha yüksek maaş almasını garanti eden trigger? Yukarıdaki bunu tam sağlamıyor!" (ekrandan, 00:45:00). Hoca bu soruyu sınıfa sordu.

Trigger yalnız yeni eklenen ya da değiştirilen işçinin maaşını onun amirininkiyle karşılaştırır. Yeni bir işçi eklenirken sorun yoktur, çünkü onun altında çalışan kimse yoktur. Ama güncellemede, maaşı değiştirilen kişi başkalarının amiri olabilir. Örneğin bir amirin maaşı 100'den 20'ye düşürülürse artık astlarından daha az kazanıyor olabilir; trigger bu kişiyi astlarıyla karşılaştırmaz.

Tam doğruluk için koşula ek bir parça yazılmalıdır: maaşı değişen kişi (`NEW.SSN`) başkalarının amiriyse ve yeni maaşı, `SUPERVISOR_SSN`'i bu kişi olan işçilerden birinin maaşından küçükse de amir bilgilendirilmelidir. Bu parça için Örnek Sorular bölümüne bakınız.

**Soru:** (aradan sonra) Eşitlik durumu olabiliyor mu? **Cevap:** Olabilir. Koşul "büyüktür" olduğu için, işçinin maaşı amirininkine eşit olduğunda trigger tetiklenmez; yalnız işçinin maaşı amirininkinden büyük olduğunda tetiklenir.

## 7. Türetilmiş Nitelik: Departmanın Toplam Maaşı

### 7.1 Bütünlük sorunu

Department tablosundaki `TOTAL_SAL`, o departmanda çalışan işçilerin toplam maaşıdır. Hoca, bunun hangi bütünlük sorununu doğurduğunu sordu.

**Soru:** `TOTAL_SAL` eklenince hangi bütünlük problemi ortaya çıkar? **Cevap (bir öğrenci):** Employee tablosunda birinin maaşı değişince diğer tarafta da değiştirmek gerekir. Hoca cevabı doğru buldu ve "sadece maaş değişince mi?" diye sordu; bir öğrenci silmede de değiştirmek gerektiğini ekledi.

Aynı anlam iki yerde saklanmaktadır (aynı veri değil, ama aynı anlam). Slayta göre amaç `DEPARTMENT.TOTAL_SAL`'ı güncel tutmaktır ve trigger'ı dört olay çalıştırır (ekrandan, 01:05:00):

- T1 (`Total_sal1`): bir departmana yeni işçi eklenmesi.
- T2 (`Total_sal2`): mevcut bir işçinin maaşının değişmesi.
- T3: bir işçinin silinmesi.
- T4: bir işçinin departmanının değişmesi: maaşı eski departmanın toplamından düşülmeli, yeni departmanınkine eklenmelidir.

### 7.2 Türetilmiş nitelik saklamanın riski

Hoca bunun riskli olduğunu, işi zorlaştırdığını vurguladı. Kavramsal tasarımda türetilmiş nitelik (derived attribute) diye bir kavram vardır: hesaplanabilen değerleri veritabanında saklamak tehlikelidir. Yaş buna örnektir. Yaşı saklarsak, doğum günü geçtikçe onu artıracak bir trigger yazmak gerekir; yoksa on yıl sonra yanlış olur. Bunun yerine doğum tarihi saklanır ve yaş istendiğinde güncel tarihten yıl çekilip doğum tarihinden çıkarılarak hesaplanır.

Toplam maaş da her an hesaplanabilir:

```sql
SELECT dno, SUM(salary)
FROM employee
GROUP BY dno;
```

Yine de bu değer saklanmak isteniyorsa, bütünlüğü sağlayacak trigger'lar yazılmalıdır. Bu, veritabanının sağladığı yabancı anahtar ve varlık bütünlüğü kısıtlarının dışında, o küçük dünyaya özgü bir durumdur; veritabanı bunu kendiliğinden sezemez.

### 7.3 T1 ve T2

Her trigger satır ya da ifade düzeyinde yazılabilir. Derste T1 satır düzeyinde, T2 hem satır hem ifade düzeyinde gösterildi; T3 ve T4 slaytta yazılmadı.

**T1 (yeni işçi).** Slayt T1'i sözle tarif eder (ekrandan, 01:05:00): trigger `EMPLOYEE` tablosunda `AFTER INSERT ON` olarak çalışır; `FOR EACH ROW` için, `NEW.Dno IS NOT NULL` ise `DEPARTMENT` güncellenir; yeni `Total_sal`, eski `Total_sal` ile `NEW.Salary`'nin toplamı yapılır; güncellenen satır `Dno`'su `NEW.Dno` ile eşleşen departmandır. Tek bir `INSERT` ile birden çok (örneğin 30) işçi eklenebilir; her biri için bu işlem yapılır. Yazıya dökülmüş hâli:

```sql
CREATE TRIGGER Total_sal1
AFTER INSERT ON EMPLOYEE
FOR EACH ROW
WHEN ( NEW.Dno IS NOT NULL )
UPDATE DEPARTMENT
SET Total_sal = Total_sal + NEW.Salary
WHERE Dno = NEW.Dno;
```

**T2 satır düzeyli (maaş değişimi).** Olay yalnız maaşın güncellenmesidir. Maaşı değişen işçinin departmanı NULL değilse, o departmanın toplamı maaş farkı kadar değiştirilir (ekrandan, 01:10:00):

```sql
CREATE TRIGGER Total_sal2
AFTER UPDATE OF Salary ON EMPLOYEE
REFERENCING OLD ROW AS O, NEW ROW AS N
FOR EACH ROW
WHEN ( N.Dno IS NOT NULL )
UPDATE DEPARTMENT
SET Total_sal = Total_sal + N.salary - O.salary
WHERE Dno = N.Dno;
```

Yalnız maaş değiştiği varsayıldığı için eski `Dno`'nun da NULL olup olmadığına ayrıca bakmaya gerek görülmez; hoca departman değişiminin T3/T4'ün işi olduğunu söyledi.

**T2 ifade düzeyli.** Gramerde `FOR EACH STATEMENT` kullanılır; `OLD` ve `NEW` artık tablodur ve adlandırılır. Bir ifadeyle birçok işçinin maaşı değişebilir; `O` değişen satırların eski hâlini, `N` yeni hâlini tutar (ekrandan, 01:15:00):

```sql
CREATE TRIGGER Total_sal2
AFTER UPDATE OF Salary ON EMPLOYEE
REFERENCING OLD TABLE AS O, NEW TABLE AS N
FOR EACH STATEMENT
WHEN EXISTS ( SELECT * FROM N WHERE N.Dno IS NOT NULL ) OR
     EXISTS ( SELECT * FROM O WHERE O.Dno IS NOT NULL )
UPDATE DEPARTMENT AS D
SET D.Total_sal = D.Total_sal
  + ( SELECT SUM (N.Salary) FROM N WHERE D.Dno=N.Dno )
  - ( SELECT SUM (O.Salary) FROM O WHERE D.Dno=O.Dno )
WHERE Dno IN ( ( SELECT Dno FROM N ) UNION ( SELECT Dno FROM O ) );
```

- Koşul: eski ya da yeni tablonun birinde departman numarası NULL olmayan en az bir satır varsa. Hoca koşulun yalnız yeni tabloya değil, eski tabloya da yazıldığına dikkat çekti.
- Eylem: değişen işçilerin eski ya da yeni departmanları arasındaki her departman için, yeni tablodaki o departmana ait maaşların toplamı eklenir, eski tablodaki toplam çıkarılır.

Hoca bunu yazmanın ve düşünmenin kolay olmadığını, bölme (division) sorgusu ya da iç içe `NOT EXISTS` sorguları kadar zor olduğunu söyledi ve slaytın yanına eski/yeni tabloları ve departman tablosunu çizerek anlattı (ekrandan, 01:15:00).

> **Ders sonrası not:** Bir departmanın `N` ya da `O` tablosunda hiç satırı yoksa `SUM` NULL döner ve `Total_sal` NULL olur. Bu yüzden büyük olasılıkla `COALESCE(SUM(...), 0)` kullanmak gerekir. Derste verilen senaryoda iki departman da iki tabloda yer aldığı için sonuç etkilenmez.

### 7.4 İki yazımın farkı

Slayttaki notlara göre satır düzeyli T2, "hem salary hem de DNO değişirse (DNO=null yapılırsa) doğru çalışmayacak"; ifade düzeyli T2 ise "hem salary hem de DNO değişirse de doğru çalışır" (ekrandan, 01:10:00). Örneğin bir kişinin hem maaşı değişip hem departmanı 5'ten NULL'a çekilirse satır düzeyli trigger'ın `N.Dno IS NOT NULL` koşulu sağlanmaz ve eski departmandan bir şey düşülmez. Departman 5'ten 3'e çekilirse de satır düzeyli trigger tüm farkı yeni departmana yazar.

Hocanın anlattığı durumlar şöyledir:

- Yalnız maaş değişir: iki işçinin maaşı 200→700 ve 300→900 olur, departmanları değişmez (birincisi 1, ikincisi 2. departmanda). Her iki trigger da bunu yakalar: 1. departmandan 200 çıkarılıp 700 eklenir, 2. departmandan 300 çıkarılıp 900 eklenir (değerler altyazıdan).
- Hem maaş hem departman değişir. Slayttaki tablolar (ekrandan, 01:20:00):

| | Old O: Salary | Old O: DNO | New N: Salary | New N: DNO |
|---|---|---|---|---|
| 1. işçi | 200 | 1 | 700 | 2 |
| 2. işçi | 300 | 2 | 900 | 1 |

  Doğru sonuç, ifade düzeyli trigger'ın yaptığı hesaptır:
  - 1. departman: N'de bu departmana ait maaş 900, O'da 200; değişim $+900 - 200 = +700$.
  - 2. departman: N'de 700, O'da 300; değişim $+700 - 300 = +400$.
- Değişen satırların hepsinin eski ve yeni `Dno` değeri NULL: koşul sağlanmaz, eylem çalışmaz. Eski ya da yeni hâlde en az bir satırın departmanı NULL değilse trigger devreye girer.

> **Ders sonrası not:** Hoca önce 1. departman için +700, 2. departman için +400 dedi, ardından hesabı sözlü olarak karıştırdı (+200, +600 gibi ara değerler söyledi). Python ile doğrulanan doğru değişimler +700 ve +400'dür. Aynı senaryoda satır düzeyli T2 çalışsaydı, farkları yeni departmanlara yazacağı için 2. departmana +500, 1. departmana +600 eklerdi (ara adım eklendi); bu da satır düzeyli yazımın neden yetersiz olduğunu gösterir.

### 7.5 Performans

Tek bir satır değiştiğinde iki yazım aynı şekilde çalışır. Ama yüzlerce satır değiştiğinde satır düzeyli trigger her satır için tetiklenir; ifade düzeyli trigger ise daha yoğun bir işlem yapsa da yalnız bir kez çalışır. Hoca bunun makine başında küçük bir deneyle ölçülebileceğini söyledi. Ayrıca bu trigger'ların bir şablon olduğunu, başka küçük dünyalarda tetikleme gereken yerlerde kullanılabileceğini belirtti. Önerdiği alıştırma: kendi company veritabanında departmanlara `TOTAL_SAL` eklemek, başlangıç değerlerini doğru doldurmak ve dört olayla toplamı doğru tutacak trigger'ları yazmak.

## 8. Veritabanı Güvenliği: Kimlik Doğrulama ve Yetkilendirme

Güvenlik çok kapsamlı ve son yıllarda daha da aktif bir çalışma konusudur. Veritabanı güvenliği bilgi güvenliğinin bir alt kümesidir: güvenlik yalnız veritabanını değil, verinin saklandığı diski, verinin aktığı iletim hatlarını ve kişileri de kapsar. Derste yalnız veritabanı tarafındaki bazı noktalar ele alındı.

Slayttaki tanımlar (ekrandan, 01:25:00):

- Kimlik doğrulama (authentication): kullanıcının iddia ettiği kişi olduğunun ve DBMS'nin de kullanılmak istenen sistem olduğunun doğrulanması. Kimlik doğrulama, belirli görevler için herhangi bir ayrıcalık ya da yetki vermez; yetkilendirme için bir önkoşuldur.
- Yetkilendirme (authorization): hangi kullanıcının, hangi veriler üzerinde, neler yapabileceğinin belirlenmesi.
- Kimlik doğrulama sunucusu, yetkilendirme sunucusu, denetim (auditing) sunucusu.

Hoca kimlik doğrulamanın genel yaklaşımının şifre olduğunu, parmak izi ya da göz tanıma gibi daha yeni teknolojik yöntemlerin de kullanılabileceğini söyledi. Dersin konusu daha çok yetkilendirmedir. Bu iş basit değildir, çünkü sistemi yüzlerce, binlerce kullanıcı aynı anda kullanır ve veriyi değiştirir. Denetim sunucusu yapılan işlemlerin loglarını ve diğer güvenlik bilgilerini tutar. Bu sunucular sistemin "sıcak noktaları"dır (hot spot), çünkü herkes bir yere erişirken buralardan geçmek zorundadır. Yetkiler veritabanı düzeyinde olabileceği gibi işletim sistemi düzeyinde de tanımlanabilir.

## 9. DAC ve MAC

Yetkilendirmede en yaygın iki yöntem anlatıldı (ekrandan, 01:30:00).

### 9.1 Takdire dayalı erişim denetimi (DAC)

Slayta göre discretionary access control'de:

- Yetkiler tablolarla ilişkilidir.
- Kullanıcıların güvenilir olduğu varsayımına dayanır.
- Yetki bir kullanıcıdan diğerine aktarılabilir (propagate).
- SQL ile sağlanır ve esnektir.

Esas olan, kimlik doğrulamanın doğru olması ve kişinin kendisine verilen yetkiler kapsamında işlem yapmasıdır. Tablolar dışında fonksiyonlar gibi diğer veritabanı nesnelerinde de benzer yetkiler tanımlanır.

Zayıf yanı, güvenilirlik varsayımından gelir: bir tablo herkese açık değildir, yalnız belirli bir kişiye okuma yetkisi verilmiştir. O kişi tabloyu alıp başka bir kanaldan yayarsa, başkasına verirse ya da kopyalarsa, DAC'ın bu noktada yapabileceği bir şey yoktur. Sistem kişiyi güvenilir olarak tanımlamıştır, ama kişi bilindiği gibi olmayabilir.

### 9.2 Zorunlu (zorlayıcı) erişim denetimi (MAC)

Slayta göre mandatory access control'de:

- Yetkiler veriyle ilişkilidir.
- DAC yönteminin açıklarını (loopholes) kapatır; bu yüzden askeri sistemler gibi yüksek güvenlikli sistemlere uygundur.
- Daha az esnektir.

Hocaya göre kurgulanması ve gerçeklenmesi daha zordur. Verinin bir güvenlik seviyesi vardır. Kullanıcının yetki seviyesi verinin güvenlik seviyesine eşit ya da ondan büyükse veriyi açabilir. Veri kopyalanıp başka yere, hatta internete konsa bile, güvenlik seviyesi veriyle birlikte gider; yalnız yetkisi olanlar onu görebilir. Hocaya göre "zorlayıcı" adı da buradan gelir.

<!-- BELİRSİZ: Güvenlik seviyelerinin adları altyazıda bozuk ("top secret, certified, public"), ilgili slayt karelerde yok; büyük olasılıkla top secret, secret, confidential, unclassified gibi bir sıralamadır. -->

## 10. Yetkiler, GRANT/REVOKE ve Roller

### 10.1 Sahiplik ve yetkiler

Bir tabloyu (ya da trigger gibi başka bir nesneyi) oluşturan, onun sahibi olur ve üzerinde bütün yetkilere sahiptir: silebilir, değiştirebilir. Slayta göre tablonun sahibi, üzerindeki yetkileri başka kullanıcılara verir (ekrandan, 01:35:00). Merkezde, kullanıcıların ve rollerin tanımlanmasından ve yetkilerin tahsisinden sorumlu bir güvenlik yöneticisi (admin) bulunmalıdır.

Yetki türleri: Select, Insert, Delete, Update, References, Usage, Trigger, Execute, Under (ekrandan, 01:35:00). En yaygınları ilk dördüdür; diğerleri de adından anlaşılır (örneğin trigger oluşturma, çalıştırma).

### 10.2 GRANT ve REVOKE

SQL `GRANT`/`REVOKE` ifadeleri kullanıcılara yetki atar ya da yetkiyi kaldırır (ekrandan, 01:35:00):

```sql
GRANT <priv list> ON <DB element> TO <users/roles>
```

Örnek: `GRANT select on COURSE to public`, yani ders tablosunu herkes okuyabilir.

> **Ek bilgi (derste anlatılmadı):** Standart SQL'de yetki `REVOKE <yetki listesi> ON <nesne> FROM <kullanıcılar>` ile geri alınır. Yetkinin başkasına aktarılabilmesi için `GRANT ... WITH GRANT OPTION` biçimi kullanılır.

### 10.3 Üniversite veritabanı için yetki tablosu

Hoca, örneklerde kullanılan üniversite kayıt veritabanının tabloları üzerinde gerçek dünyaya uygun bir yetkilendirme gösterdi ve her satırın rastgele konmadığını, bir anlamı olduğunu vurguladı. Slayttaki `grant` ifadeleri (ekrandan, 01:40:00):

```sql
grant select on STUDENT to dean, admissions
grant insert on STUDENT to admissions
grant delete on STUDENT to dean
grant update on STUDENT to dean

grant select on COURSE to public
grant insert on COURSE to registrar
grant delete on COURSE to registrar
grant update on COURSE to registrar

grant select on DEPT to public

grant select on ENROLL to dean, professor
grant insert on ENROLL to registrar
grant delete on ENROLL to registrar
grant update on ENROLL to professor

grant select on SECTION to public
grant insert on SECTION to registrar
grant delete on SECTION to registrar
grant update on SECTION to registrar
```

Hocanın üzerinde durduğu gerekçeler şöyledir:

- Yeni öğrenci kaydı kayıt ofisinin (admissions) işidir; dekanın bunu yapmasının anlamı yoktur.
- Öğrencinin silinmesi (örneğin okuldan atılma) dekanın son kararını gerektiriyorsa, dekan dışında kimse `STUDENT` tablosundan silme yapamamalıdır. Güncellemenin yalnız dekanda olması ise yoruma açıktır; hocaya göre kayıt ofisinin de güncelleme yapabilmesi daha iyi olabilir.
- `DEPT` tablosunda departman numarası ve adı vardır; herkesin hangi departmanların olduğunu bilmesinde sakınca yoktur, bu yüzden okuma herkese açıktır.
- `ENROLL` tablosunda güncelleme (not girişi) yalnız ders veren profesördedir; bunu herkese açmak anlamsız olurdu. Dekan ders vermiyorsa `ENROLL` tablosunda değişiklik yapamaz.

### 10.4 Roller

Gerçek hayatta veritabanında çok sayıda kullanıcı ve onlarca tablo vardır. Her yetkiyi tek tek her kişiye tahsis etmek çok karmaşık olur. Bunun yerine roller tanımlanır. Yukarıdaki ifadelerde yazanlar da kullanıcı adları değil, rol adlarıdır (admissions, dean, professor, registrar). Dekan olan kişi değişebilir, ama dekan rolünün yetkileri bellidir. Kişi değiştiğinde eski kişi dekan rolünden çıkarılır, örneğin profesör rolüne atanır; yeni kişi dekan rolüne atanır. Bir kişi aynı anda birden çok rolde olabilir (hem dekan hem profesör).

Bir üniversitede rol sayısı kişi sayısına göre çok azdır: dekan, profesör, kayıt ofisi, asistan, öğrenci gibi. Çok sayıda öğrenci tek bir öğrenci rolüne bağlanır; öğrenci tanımlanırken hangi rolde olduğu belirlenir ve o rolün yetkileri ona doğrudan geçer. Hem asistan hem öğrenci olan bir kişi, her iki rolün yetkilerini birlikte alır. Bu yaklaşım yönetimi çok kolaylaştırır: önce roller tanımlanır, sonra kullanıcılar tanımlanır ve her kullanıcı bir ya da birden çok role atanır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:34:03): Department tablosunda departmandaki işçilerin toplam maaşını tutan `TOTAL_SAL` niteliği varsa hangi veri bütünlüğü problemi ortaya çıkar?

> **Cevap (derste verildi):** Aynı anlam iki yerde saklandığı için `EMPLOYEE` tablosundaki değişiklikler `TOTAL_SAL` ile tutarsızlık yaratabilir. Dört olay bu değeri bozar: yeni işçi eklenmesi, maaş değişimi, işçi silinmesi ve işçinin departmanının değişmesi (eski departmandan düşülüp yenisine eklenmesi gerekir). Her biri için bir trigger yazılmalıdır.

**Soru 2** (ekrandan, 00:45:00): Bu veritabanında bütün supervisor'ların her zaman yönetiminde bulunan çalışanlardan daha yüksek maaş almasını garanti eden trigger hangisidir? `INFORM_SUPERVISOR` bunu tam sağlıyor mu?

> **Cevap (derste verildi):** Hayır. Trigger yalnız eklenen ya da güncellenen işçiyi kendi amiriyle karşılaştırır. Bir amirin maaşı düşürüldüğünde (örneğin 100'den 20'ye) onun astlarıyla karşılaştırma yapılmaz. Koşula, maaşı değişen kişinin astlarından birinin maaşı yeni maaştan büyükse de bildirim yapacak bir parça eklenmelidir.

> **Çözüm (derste verilmedi):** Eklenecek koşul parçasının bir yazımı şöyledir (derste sözlü tarif edildi, kod ajan tarafından yazıldı, çalıştırılmadı):
>
> ```sql
> WHEN (NEW.SALARY > (SELECT SALARY FROM EMPLOYEE
>                     WHERE SSN = NEW.SUPERVISOR_SSN)
>    OR NEW.SALARY < (SELECT MAX(SALARY) FROM EMPLOYEE
>                     WHERE SUPERVISOR_SSN = NEW.SSN))
> ```
>
> İkinci kısımda astı olmayan bir kişi için alt sorgu NULL döner ve karşılaştırma doğru olmadığından trigger tetiklenmez.

**Soru 3** (derste sözlü, 01:07:42; ekranda T3 ve T4 yalnız adlarıyla listeli, 01:05:00): `TOTAL_SAL` için T3 (işçi silinmesi) ve T4 (işçinin departman değiştirmesi) trigger'larını yazınız.

> **Çözüm (derste verilmedi):** Satır düzeyinde, T1 ve T2'nin kalıbıyla (kod ajan tarafından yazıldı, çalıştırılmadı):
>
> ```sql
> -- T3: işçi silinmesi
> CREATE TRIGGER Total_sal3
> AFTER DELETE ON EMPLOYEE
> REFERENCING OLD ROW AS O
> FOR EACH ROW
> WHEN ( O.Dno IS NOT NULL )
> UPDATE DEPARTMENT
> SET Total_sal = Total_sal - O.Salary
> WHERE Dno = O.Dno;
>
> -- T4: departman değişimi
> CREATE TRIGGER Total_sal4
> AFTER UPDATE OF Dno ON EMPLOYEE
> REFERENCING OLD ROW AS O, NEW ROW AS N
> FOR EACH ROW
> BEGIN
>   UPDATE DEPARTMENT SET Total_sal = Total_sal + N.Salary
>   WHERE Dno = N.Dno;
>   UPDATE DEPARTMENT SET Total_sal = Total_sal - O.Salary
>   WHERE Dno = O.Dno;
> END;
> ```
>
> T4'te `Dno` NULL ise ilgili `UPDATE` hiçbir satıra uymaz, bu yüzden ayrı NULL denetimi gerekmez. Aynı ifadede maaş da değişirse satır düzeyli T2 ile T4 birlikte çalışıp yeni departmanda çift sayım yapabilir; derste bu durumun ifade düzeyli T2 ile ele alınabildiği gösterildi.

**Soru 4** (ekrandan, 01:20:00): Bir `UPDATE` ifadesiyle iki işçinin hem maaşı hem departmanı değişiyor. Eski tablo O: (Salary 200, DNO 1), (300, 2). Yeni tablo N: (700, 2), (900, 1). İfade düzeyli T2 çalıştığında departmanların `Total_sal` değeri ne kadar değişir?

> **Cevap:** 1. departman: N'de bu departmana ait maaş 900, O'da 200, değişim $+700$. 2. departman: N'de 700, O'da 300, değişim $+400$. (Hoca önce bu değerleri söyledi, sonra hesabı sözlü olarak karıştırdı; değerler python ile doğrulandı.)

## Dersin Toparlaması

Bu derste son kullanıcı sorgulamasından veritabanı yönetimine geçildi. Veritabanının hazır kısıtları (domain, birincil anahtar, referans bütünlüğü) dışında kalan, uygulamaya özgü kuralların iki araçla programlandığı görüldü. Assertion, `NOT EXISTS` ile "bu durum hiç olmasın" diyen eylemsiz bir kısıttır. Trigger ise olay-koşul-eylem yapısıyla, belirli yazma işlemlerinden önce, sonra ya da onların yerine çalışır ve satır ya da ifade düzeyinde yazılabilir. Company veritabanındaki örnekler, bir trigger'ın istenen kuralı tam sağlayıp sağlamadığını sorgulamanın ve türetilmiş nitelik saklamanın getirdiği yükün önemini gösterdi; ifade düzeyli yazımın hem daha kapsamlı hem daha performanslı olabildiği görüldü.

Dersin son bölümünde güvenliğe giriş yapıldı: kimlik doğrulama ile yetkilendirme ayrıldı; DAC'ın esnek ama kullanıcıyı güvenilir varsaydığı için sızıntıya açık olduğu, MAC'ın yetkiyi veriye bağladığı için daha katı olduğu anlatıldı. Yetkiler, `GRANT`/`REVOKE` komutları, üniversite veritabanı için anlamlı bir yetki dağılımı ve kullanıcı yönetimini kolaylaştıran roller ele alındı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
