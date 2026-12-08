# Ders 8 Çalışma Özeti: Veri Bütünlüğü için Assertion ve Trigger'lar; Veritabanı Güvenliği ve Yetkilendirme

## Genel Konular

- Veritabanı yönetimine geçiş
  - Son kullanıcı sorgulaması (SQL) bölümü bitti; artık yönetim, koordinasyon, bütünlük ve güvenlik konuları ele alınıyor ("Veri Bütünlüğü Programlama ve Güvenlik" sunumu, ekrandan, 00:05:00).
  - SQL'in orta zorlukta sorgularını yazabilmek bu dersin hedefi; daha ileri seviye için ücretsiz eğitimler ve sertifika programlarıyla çalışmak gerekir.
- Veri bütünlüğü (data integrity)
  - Veritabanının tutarlılığını ve doğruluğunu korumak demektir; ilişkisel modelin ve o "küçük dünyanın" kurallarının her an sağlanması.
  - Sistemin hazır (built-in) kısıtları: domain kısıtı, birincil anahtar (varlık bütünlüğü) kısıtı, referans bütünlüğü (yabancı anahtar) kısıtı.
  - Bu temel SQL kategorilerine (unique, primary key, not null, foreign key) uymayan genel kısıtlar assertion ve trigger ile tanımlanır.
- Assertion (sağlama)
  - Genel biçim: `CREATE ASSERTION <ad> CHECK (<koşul>)`; koşul çoğunlukla `NOT EXISTS (...)` ya da `EXISTS (...)` içerir.
  - Koşulu bozan bir ekleme ya da güncelleme reddedilir, sistem hata mesajı verir.
  - Örnekler: işçinin maaşı departman yöneticisinin maaşını geçemez; bir section'a en fazla 30 öğrenci kaydolabilir; mezuniyet yılı en az 1863 olmalıdır; bir öğrenci aynı dersin birden çok section'ına kaydolamaz.
- Trigger (tetikleyici)
  - Amaç: veritabanını izlemek ve bir koşul oluştuğunda eylem başlatmak; trigger'lar bu koşullara göre otomatik çalışır.
  - Olay-Koşul-Eylem (Event-Condition-Action) yapısı; slayta göre koşul isteğe bağlıdır.
  - Olaylar yalnız yazma işlemleridir: `INSERT`, `DELETE`, `UPDATE` (okuma tetiklemez).
  - Zamanlama: `BEFORE`, `AFTER`, `INSTEAD OF` (en çok BEFORE/AFTER kullanılır).
  - Düzey: `FOR EACH ROW` (değişen her satır için bir kez) ve `FOR EACH STATEMENT` (ifade başına bir kez).
  - `CREATE TRIGGER`, `ALTER TRIGGER` ve `CREATE OR ALTER TRIGGER` (yoksa oluşturur, varsa değiştirir).
- Trigger örnekleri
  - Not değişikliğini loglama (`LogGradeChange`), uygunsuz mezuniyet yılını NULL yapma (`FixBadGradYear`).
  - Company veritabanında işçinin maaşını amirininkiyle karşılaştıran `INFORM_SUPERVISOR` trigger'ı ve eksik yanı.
  - Department tablosundaki `TOTAL_SAL` türetilmiş niteliğini tutarlı tutan dört trigger (T1-T4); T2'nin satır ve ifade düzeyli iki yazımı.
- Veritabanı güvenliği
  - Kimlik doğrulama (authentication) ve yetkilendirme (authorization); kimlik doğrulama, yetkilendirmenin önkoşuludur.
  - Takdire dayalı erişim denetimi (DAC) ve zorunlu (zorlayıcı) erişim denetimi (MAC).
  - Yetkiler, `GRANT`/`REVOKE`, üniversite veritabanı için örnek yetki tablosu ve roller.

## Hocanın Özellikle Vurguladığı Kısımlar

- Assertion ve trigger'ı okuyup ne yaptığını çıkarabilmek
  - Sınavda adı "X" diye gizlenmiş bir trigger ya da assertion verilip ne yaptığı ve uygun adı sorulabilir; bu çıkarımı yapabilmek gerekir.
- Trigger'ın gerçekten istenen kuralı sağlayıp sağlamadığı
  - Slayttaki not: "Bu VT'da bütün supervisor'ların her zaman yönetiminde bulunan çalışanlardan daha yüksek maaş almasını garanti eden trigger? Yukarıdaki bunu tam sağlamıyor!" (ekrandan, 00:45:00).
  - `INFORM_SUPERVISOR` yalnız eklenen/güncellenen işçinin maaşını amirininkiyle karşılaştırır; amirin maaşı düşürülürse astlarla karşılaştırma yapılmaz.
- Türetilmiş nitelik saklamak risklidir
  - Hesaplanabilen bir değeri (toplam maaş, yaş) tabloda saklamak yeni bir bütünlük sorunu doğurur; saklanacaksa onu güncel tutan trigger'lar yazılmalıdır.
  - Yaş yerine doğum tarihi saklanır, yaş gerektiğinde güncel tarihten hesaplanır.
- Satır düzeyi ile ifade düzeyi
  - Satır düzeyli trigger'ı yazmak çoğu zaman kolaydır; ifade düzeyli trigger daha zor yazılır ama çok satır değiştiğinde tek kez çalıştığı için performansta avantajlıdır.
  - Slayttaki notlara göre satır düzeyli T2, "hem salary hem de DNO değişirse (DNO=null yapılırsa) doğru çalışmayacak"; ifade düzeyli T2 "hem salary hem de DNO değişirse de doğru çalışır" (ekrandan, 01:10:00).
- Uygulama yapmak
  - Assertion yazdıktan sonra ona aykırı bir `INSERT`/`UPDATE` deneyip hatayı görmek; `TOTAL_SAL` trigger'larını kendi küçük veritabanında kurup denemek önerildi.

## Kısa Tekrar Notları

- Hazır kısıtlar: domain, birincil anahtar, referans bütünlüğü. Uygulamaya özgü kurallar: assertion ve trigger.
- `CREATE ASSERTION ad CHECK (NOT EXISTS (...))`: "böyle bir durum hiç olmasın".
- Trigger = olay + (isteğe bağlı) koşul + eylem; olaylar INSERT/DELETE/UPDATE.
- BEFORE / AFTER / INSTEAD OF.
- FOR EACH ROW: OLD/NEW satır. FOR EACH STATEMENT: OLD/NEW tablo (REFERENCING ile adlandırılır).
- `INFORM_SUPERVISOR` için eşitlik durumu tetiklemez; koşul "büyüktür" şeklindedir.
- `TOTAL_SAL` için dört olay: işçi ekleme (T1), maaş değişimi (T2), işçi silme (T3), departman değişimi (T4).
- T2 satır düzeyli: `Total_sal = Total_sal + N.salary - O.salary`.
- T2 ifade düzeyli: değişen departmanlar için yeni tablodaki maaş toplamı eklenir, eski tablodaki toplam çıkarılır; eski ya da yeni tabloda en az bir `Dno` NULL değilse tetiklenir.
- Kimlik doğrulama: kullanıcının iddia ettiği kişi olduğunun (ve DBMS'nin kullanılmak istenen sistem olduğunun) doğrulanması. Yetkilendirme: hangi kullanıcının hangi veriler üzerinde neler yapabileceği.
- Kimlik doğrulama, yetkilendirme ve denetim (auditing) sunucuları sistemin "sıcak noktaları"dır.
- DAC: yetkiler tablolarla ilişkilidir, kullanıcılar güvenilir varsayılır, yetki aktarılabilir, SQL ile sağlanır, esnektir.
- MAC: yetkiler veriyle ilişkilidir, DAC'ın açıklarını kapatır, askeri gibi yüksek güvenlikli sistemlere uygundur, daha az esnektir.
- Tablonun sahibi yetkileri başka kullanıcılara verir.
- Yetkiler: Select, Insert, Delete, Update, References, Usage, Trigger, Execute, Under.
- `GRANT <yetki listesi> ON <nesne> TO <kullanıcılar/roller>`; geri almak için `REVOKE`. Örnek: `GRANT select ON COURSE TO public`.
- Roller: önce roller, sonra kullanıcılar tanımlanır; kullanıcı birden çok rolde olabilir ve hepsinin yetkilerini alır.

## Detaylı Açıklamalar

Veritabanındaki bütünlük, ilişkisel modelin ve modellenen küçük dünyanın kurallarının her an sağlanmasıdır. Sistem bazı kuralları kendiliğinden korur: bir niteliğin değer kümesi (domain), birincil anahtarın tekliği ve boş olmaması, yabancı anahtarın var olan bir kayda işaret etmesi. Ancak "işçi yöneticisinden fazla kazanamaz" gibi o işletmeye özgü kuralları sistem kendisi sezemez; bunlar assertion ve trigger ile programlanır. Bu araçlar sorgulamanın içine bir "hareket" katar: yalnız sorgu gönderip cevap almak yerine, belirli olaylar olduğunda belirli şartların denetlenmesini sağlar.

**Assertion.** Genel biçim; bir kısıt adı, ardından `CHECK` ve bir koşuldur (ekrandan, 00:10:00). Ad, sonradan hatırlanabilecek anlamlı bir ad olmalıdır. Koşul genellikle `NOT EXISTS` ile yazılır: istenmeyen durumu bulan sorgu yazılır ve "böyle bir satır hiç olmasın" denir.

```sql
-- "Bir işçinin maaşı, çalıştığı departmanın yöneticisinin maaşından büyük olamaz"
CREATE ASSERTION SALARY_CONSTRAINT
CHECK (NOT EXISTS ( SELECT *
                    FROM EMPLOYEE E, EMPLOYEE M, DEPARTMENT D
                    WHERE E.SALARY > M.SALARY AND
                    E.DNO=D.NUMBER AND
                    D.MGRSSN=M.SSN))
```

(ekrandan, 00:10:00; slaytta `CREAT` diye yazılmış, doğrusu `CREATE`.)

Öğrenci kayıt veritabanının şeması `STUDENT(SId, SName, GradYear, MajorId)`, `DEPT(DId, DName)`, `COURSE(CId, Title, DeptId)`, `SECTION(SectId, CourseId, Prof, YearOffered)`, `ENROLL(EId, StudentId, SectionId, Grade)` biçimindedir (ekrandan, 00:15:00). Mezuniyet yılı kısıtı:

```sql
create assertion ValidGradYear
  check (not exists
         select s.*
         from STUDENT s
         where s.GradYear < 1863)
```

(ekrandan, 00:15:00.) Amaç veri girişinde yanlışlıkla çok eski bir yıl (örneğin 1890 yerine 1790) yazılmasını engellemektir. Derste ayrıca iki assertion daha anlatıldı. Birinde `ENROLL` section'a göre gruplanır ve her section'daki kayıt sayısının 30'u geçmemesi istenir. Diğerinde `ENROLL` ile `SECTION` birleştirilir, öğrenci ve derse göre gruplanır ve bir grupta birden çok section olmaması istenir; böylece öğrenci aynı dersin birden çok section'ını alamaz:

```sql
create assertion MaxEnrollments
  check (not exists
         select e.SectionId from ENROLL e
         group by e.SectionId
         having count(e.EId) > 30)

create assertion OneSectionPerCourse
  check (not exists
         select e.StudentId, k.CourseId
         from ENROLL e, SECTION k
         where e.SectionId = k.SectId
         group by e.StudentId, k.CourseId
         having count(k.SectId) > 1)
```

<!-- BELİRSİZ: Bu iki assertion'ın slaytı karelerde yok; kodlar anlatımdan ve ekrandaki şemadan kuruldu, adları tahmindir. -->

Assertion'ın hiçbir eylemi yoktur; koşulu bozan işlem hata ile reddedilir. Hocanın önerisi, assertion'ı yazdıktan sonra ona aykırı bir `INSERT` ya da `UPDATE` deneyip hatayı görmektir.

**Trigger.** Trigger'ın amacı veritabanını izlemek ve bir koşul oluştuğunda eylem başlatmaktır; assertion'a benzer bir sözdizimiyle olay, isteğe bağlı koşul ve eylem içerir (ekrandan, 00:20:00). Olay bir tablodaki ekleme, silme ya da güncellemedir; okuma bir olay sayılmaz. Eylem olaydan önce (`BEFORE`), sonra (`AFTER`) ya da olayın yerine (`INSTEAD OF`) çalışabilir. `CREATE TRIGGER` oluşturur, `ALTER TRIGGER` var olanı değiştirir, `CREATE OR ALTER TRIGGER` ise yoksa oluşturur, varsa değiştirir; böylece önceden var olup olmadığını bilmeden hata almadan çalışılır.

Trigger satır düzeyli (`FOR EACH ROW`) ya da ifade düzeyli (`FOR EACH STATEMENT`) yazılabilir. Satır düzeyinde eylem değişen her satır için bir kez çalışır ve satırın eski/yeni hâline başvurulur. İfade düzeyinde eylem bir kez çalışır ve tablonun eski/yeni hâline başvurulur. Satır düzeyli yazım genelde kolaydır; ifade düzeyli yazım zordur ama sistemi daha az yorar.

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

(ekrandan, 00:25:00.) Aynı not yeniden girildiğinde log yazılmaz. Sistem değişiklikleri arka planda zaten loglar, ama bu loglar geçicidir ve bir süre sonra silinebilir ya da arşive atılabilir; kalıcı bir log tablosu güvenlik amaçlı iz tutar.

```sql
create trigger FixBadGradYear
  after insert in STUDENT
  for each row
  referencing new row as newrow
  when newrow.GradYear > 4 + extract(YEAR, current_date)
    set newrow.GradYear = null
```

(ekrandan, 00:30:00.) Hoca, aynı işi `BEFORE` ile yapıp NULL yerine "bu yıl + 4" değerini doğrudan yazmanın da mümkün olduğunu söyledi.

- Ders sonrası not: Hoca örnek olarak 2020'de 2024 yerine 2022 girilmesini verdi. Slayttaki koşul yalnız "bu yıl + 4"ten büyük yılları yakalar; 2022 bu koşulu sağlamaz ve NULL yapılmaz.

**Company veritabanı ve amir maaşı.** Basitleştirilmiş şema `EMPLOYEE(NAME, SSN, SALARY, DNO, SUPERVISOR_SSN)` ve `DEPARTMENT(DNAME, DNO, TOTAL_SAL, MANAGER_SSN)` şeklindedir (ekrandan, 00:35:00).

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

(ekrandan, 00:40:00; slayttaki parantez dengesizliği olduğu gibi aktarıldı.) Silme bu kuralı tehdit etmez. Trigger yalnız eklenen/değişen işçiyi kontrol ettiği için, bir amirin maaşı (örneğin 100'den 20'ye) düşürülünce onun astlarıyla karşılaştırma yapılmaz; kural tam garanti edilmez. Bunun için koşula, maaşı değişen kişinin astlarından (`SUPERVISOR_SSN = NEW.SSN` olanlar) birinin maaşı yeni maaştan büyükse de amirin bilgilendirileceği ek bir parça eklenmelidir. Koşul "büyüktür" olduğu için eşit maaş trigger'ı tetiklemez.

**Türetilmiş nitelik: `TOTAL_SAL`.** Department tablosundaki `TOTAL_SAL` departmandaki işçilerin toplam maaşıdır ve dört olay onu bozabilir (ekrandan, 01:05:00): yeni işçi eklenmesi (T1), mevcut işçinin maaşının değişmesi (T2), işçinin silinmesi (T3), işçinin departman değiştirmesi (T4). Bu değer `SELECT dno, SUM(salary) FROM employee GROUP BY dno` ile her an hesaplanabildiği için saklamamak daha güvenlidir; saklanacaksa trigger'larla güncel tutulmalıdır.

T1 slaytta sözle tarif edilir: `AFTER INSERT ON EMPLOYEE`, `FOR EACH ROW`, `WHEN NEW.Dno IS NOT NULL`, `UPDATE DEPARTMENT` ile yeni `Total_sal` eski `Total_sal` ile `NEW.Salary` toplamı yapılır, `WHERE` departman numarası `NEW.Dno` ile eşleşir (ekrandan, 01:05:00). T2'nin iki yazımı (ekrandan, 01:10:00 ve 01:15:00):

```sql
-- T2, satır düzeyli
CREATE TRIGGER Total_sal2
AFTER UPDATE OF Salary ON EMPLOYEE
REFERENCING OLD ROW AS O, NEW ROW AS N
FOR EACH ROW
WHEN ( N.Dno IS NOT NULL )
UPDATE DEPARTMENT
SET Total_sal = Total_sal + N.salary - O.salary
WHERE Dno = N.Dno;

-- T2, ifade düzeyli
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

İfade düzeyli T2, maaşla birlikte departman numarası da değişirse doğru çalışır; satır düzeyli T2 farkı yeni departmana yazdığı ve yeni `Dno` NULL ise hiç tetiklenmediği için bu durumu yakalayamaz. Slayttaki senaryoda (ekrandan, 01:20:00) eski tablo O'da (200, 1) ve (300, 2), yeni tablo N'de (700, 2) ve (900, 1) vardır; yani iki işçinin hem maaşı hem departmanı değişir. Doğru sonuç departman 1 için +900 − 200 = +700, departman 2 için +700 − 300 = +400'dür (python ile doğrulandı). Değişen satırların hepsinin eski ve yeni `Dno` değeri NULL ise koşul sağlanmaz ve eylem çalışmaz. Yüzlerce satır değiştiğinde satır düzeyli trigger yüzlerce kez, ifade düzeyli trigger bir kez çalışır.

- Ders sonrası not: Slayttaki ifade düzeyli T2'de bir departmanın N ya da O tablosunda hiç satırı yoksa `SUM` NULL döner ve `Total_sal` NULL olur; büyük olasılıkla `COALESCE(SUM(...), 0)` kullanmak gerekir. Derste verilen senaryoda iki departman da iki tabloda yer aldığı için sonuç etkilenmez.

**Güvenlik.** Veritabanı güvenliği; diskten iletim hatlarına ve kişilere kadar uzanan bilgi güvenliğinin bir alt kümesidir. Kimlik doğrulama, kullanıcının iddia ettiği kişi olduğunun ve DBMS'nin de kullanılmak istenen sistem olduğunun doğrulanmasıdır; tek başına bir yetki vermez, yetkilendirmenin önkoşuludur. Yetkilendirme, hangi kullanıcının hangi veriler üzerinde neler yapabileceğinin belirlenmesidir (ekrandan, 01:25:00). Kimlik doğrulama şifre, parmak izi, göz tanıma gibi yollarla yapılır. Kimlik doğrulama, yetkilendirme ve denetim (auditing) sunucuları herkesin geçtiği sıcak noktalardır.

DAC'ta (takdire dayalı) yetkiler tablolarla ilişkilidir, kullanıcıların güvenilir olduğu varsayılır, yetki bir kullanıcıdan diğerine aktarılabilir, SQL ile sağlanır ve esnektir. Zayıf yanı, okuma yetkisi verilen kişi veriyi kopyalayıp başka kanaldan yayarsa sistemin yapabileceği bir şey olmamasıdır. MAC'ta (zorlayıcı) yetkiler veriyle ilişkilidir; DAC'ın açıklarını kapatır, askeri sistemler gibi yüksek güvenlikli sistemlere uygundur, daha az esnektir (ekrandan, 01:30:00). Verinin bir güvenlik seviyesi vardır; kullanıcı yalnız seviyesi verininkine eşit ya da büyükse veriyi açabilir, veri kopyalansa bile seviyesi onunla gider. <!-- BELİRSİZ: Güvenlik seviyelerinin adları altyazıda bozuk ("top secret, certified, public"), slaytı karelerde yok. -->

Tablonun sahibi, üzerindeki yetkileri başka kullanıcılara verir. Yetki türleri Select, Insert, Delete, Update, References, Usage, Trigger, Execute ve Under'dır. `GRANT <priv list> ON <DB element> TO <users/roles>` ile verilir, `REVOKE` ile geri alınır; örnek `GRANT select on COURSE to public` (ekrandan, 01:35:00).

Üniversite veritabanı için yetki tablosu (ekrandan, 01:40:00):

| Tablo | select | insert | delete | update |
|---|---|---|---|---|
| STUDENT | dean, admissions | admissions | dean | dean |
| COURSE | public | registrar | registrar | registrar |
| DEPT | public | | | |
| ENROLL | dean, professor | registrar | registrar | professor |
| SECTION | public | registrar | registrar | registrar |

Yeni öğrenciyi kayıt ofisi (admissions) ekler, dekanın bunu yapmasının anlamı yoktur. Öğrenci silme dekanın son kararını gerektirdiği için yalnız dekandadır; güncellemenin yalnız dekanda olması ise hocaya göre tartışmaya açıktır. Departman bilgisi herkese açıktır, zararı yoktur. Notlar (ENROLL update) yalnız profesördedir. Bu tablodaki adlar kullanıcı değil rol adlarıdır. Kullanıcı sayısı çok, rol sayısı azdır; önce roller tanımlanır, sonra kullanıcılar rollere atanır. Bir kişi birden çok rolde olabilir (örneğin hem asistan hem öğrenci) ve bütün rollerinin yetkilerini alır; görev değiştiğinde yalnız rol ataması değişir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
