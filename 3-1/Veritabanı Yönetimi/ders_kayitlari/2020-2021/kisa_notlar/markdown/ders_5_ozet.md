# Ders 5 Çalışma Özeti: İlişkisel Modelde Bütünlük Kısıtları, ER/EER'den İlişkisel Modele Dönüşüm ve İlişkisel Cebire Giriş

## Genel Konular

- İlişkisel modelin temel kısıtları
  - Sistemin kendiliğinden sağladığı üç kısıt: anahtar kısıtı (key constraint), varlık bütünlük kısıtı (entity integrity) ve ima bütünlük kısıtı (referential integrity). Bunlara domain kısıtı ve "küçük dünyaya" özgü anlamsal (semantic) kısıtlar eklenir.
  - Anlamsal kısıtlar o veritabanına özeldir; fonksiyon ya da trigger ile sağlanır, başka bir veritabanına taşındığında anlamı kalmaz.
- Anahtar kavramları
  - Süper anahtar satırları ayırt eden her nitelik kümesidir; anahtar minimal süper anahtardır; birden çok minimal anahtar varsa bunlar aday anahtardır (candidate key); tasarımcının seçtiği aday anahtar birincil anahtardır (primary key).
  - Birincil anahtarın tek nitelikli, olmuyorsa iki nitelikli olması tercih edilir; çünkü sistemin iç işleyişinde satırlar bu anahtarla ayırt edilir.
  - Kullanıcı sorguları çoğunlukla birincil anahtar dışındaki niteliklerle (ikincil anahtar, secondary key) yapılır.
- Varlık bütünlük kısıtı
  - Birincil anahtarın hiçbir niteliği NULL olamaz: $t[PK] \neq null$ (ekrandan, 00:10:00).
  - Birincil anahtar minimal olduğu için, üç nitelikli bir anahtarın bir niteliği NULL olabilseydi geri kalan iki nitelik zaten yeterli olurdu.
  - Anahtar dışındaki nitelikler için NULL yasağı UNIQUE / NOT NULL kısıtlarıyla ayrıca konabilir.
- İma bütünlük kısıtı ve yabancı anahtar
  - İki tablo arasındaki (ya da aynı tablo içindeki, rekürsif) mantıksal bağlantıdır; fiziksel bir işaretçi değildir. $t_1[FK] = t_2[PK]$ ise $t_1$, $t_2$'ye referans verir (ekrandan, 00:15:00).
  - Yabancı anahtarın değeri ya referans verilen tabloda var olan bir birincil anahtar değeridir ya da NULL'dır.
  - Yabancı anahtar "gerekli yineleme"dir: JOIN işlemlerinin çoğu yabancı anahtar ile birincil anahtar eşitliği üzerinden yapılır.
  - Kavramsal tasarımda katılım kısmi (partial) ise yabancı anahtar NULL olabilir; total ise yabancı anahtar `NOT NULL` ile tanımlanır.
- SQL DDL ile kısıtların tanımlanması
  - `CREATE TABLE` içinde `PRIMARY KEY`, `UNIQUE`, `FOREIGN KEY ... REFERENCES`, `DEFAULT`, `ON DELETE ...`, `ON UPDATE ...` yazılır (ekrandan, 00:20:00).
  - Referans verilen niteliğin domaini, yabancı anahtarın domainiyle uyumlu olmalıdır. `REFERENCES` yanında nitelik yazılmazsa hedef tablonun birincil anahtarı kullanılır.
  - Birbirine referans veren tablolar hangi sırayla yaratılırsa yaratılsın tek seferde oluşturulamaz; önce temel tablolar kurulur, yabancı anahtarlar sonradan `ALTER TABLE` ile eklenir. Aynı sorun `DROP TABLE` ve veri girişi (INSERT) için de geçerlidir.
- İhlaller ve tepkiler
  - INSERT dört kısıtın hepsini ihlal edebilir: domain, anahtar, ima bütünlük, varlık bütünlük (ekrandan, 00:40:00).
  - DELETE yalnız ima bütünlüğünü ihlal edebilir (silinen satıra başka satırlar referans veriyorsa).
  - UPDATE: sıradan nitelikte yalnız domain; birincil anahtarda anahtar, varlık ve ima bütünlüğü; yabancı anahtarda ima bütünlüğü ihlali olabilir.
  - Tepki seçenekleri: RESTRICT / REJECT (işlemi reddet), CASCADE (zincirleme sil ya da güncelle), SET NULL, SET DEFAULT.
- ER'den ilişkisel modele dönüşüm algoritması (ekrandan, 01:10:00)
  - Adım 1: Her güçlü varlık için bir tablo; basit nitelikleri ve seçilen birincil anahtarı alır.
  - Adım 2: Her zayıf varlık için bir tablo; sahibin birincil anahtarı yabancı anahtar olarak eklenir; birincil anahtar = sahibin birincil anahtarı + kısmi anahtar.
  - Adım 3: 1:1 bağıntılar için üç seçenek: yabancı anahtar yaklaşımı, birleştirme (merge), ayrı bağıntı tablosu.
  - Adım 4: 1:N bağıntıda 1 tarafın birincil anahtarı N tarafına yabancı anahtar olarak eklenir.
  - Adım 5: M:N bağıntı için mutlaka yeni tablo; anahtar iki yabancı anahtarın birleşimidir.
  - Adım 6: Çok değerli nitelik için ayrı tablo.
  - Adım 7: N dereceli bağıntılar için mutlaka bir tablo; anahtar eleman sayılarına göre belirlenir.
- EER (specialization/generalization) dönüşümü
  - 8A: üst sınıf ve bütün alt sınıflar için ayrı tablolar; her durumda çalışır.
  - 8B: yalnız alt sınıflar için tablolar; katılım total olmalıdır.
  - 8C: tek tablo + tür niteliği (job type); disjoint için.
  - 8D: tek tablo + birden çok mantıksal bayrak (flag); overlap için.
- Gemi takibi (SHIP_TRACKING) örneği üzerinde kuralların uygulanması
- İlişkisel cebire giriş
  - Tek tablo işlemleri: seçim $\sigma$, izdüşüm $\pi$, sıralama, yeniden adlandırma $\rho$, genişletme (extend), kümeleme (aggregate) fonksiyonları.
  - İki tablo işlemleri: birleşim $\cup$, kesişim $\cap$, fark $-$, bölme $\div$, kartezyen çarpım $\times$, theta-join, natural join, semi-join, anti-join, outer join'ler (ekrandan, 02:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Üç kısıtın adı ve anlamı mutlaka bilinmeli
  - Anahtar kısıtı, varlık bütünlük kısıtı, ima bütünlük kısıtı: hangi işlemde hangisinin ihlal edildiği ve ihlalin nasıl çözüldüğü sorulur.
  - Tanımlar anlaşılırsa ezber gerekmez; işleme bakılıp hangi kısıtın etkilendiği çıkarılır.
- Şemayı iyi çalışmak
  - Hangi tablonun nereye referans verdiğini bilmeden ihlal analizi de sorgu yazmak da yapılamaz.
  - İsimlendirme, yabancı anahtarların şemadan çıkarılabilmesine izin verecek biçimde yapılmalıdır.
- CASCADE ve SET NULL dikkat ister
  - Tek satırlık bir silme arka planda yüzlerce satırı silebilir; en temkinli seçenek RESTRICT'tir.
  - Kısıtlar birbiriyle çelişmemeli: birincil anahtarın parçası olan bir yabancı anahtara SET NULL denemez, çünkü varlık bütünlüğü bozulur.
- Dönüşüm kuralları kolay görünür ama en çok puan kaybedilen yerdir
  - Kurallar kuru ezber yerine nedenleriyle öğrenilmeli; "en az tabloyla dönüştürün" tipi sorulara hazırlanılmalı.
  - Her şey için ayrı tablo açmak yanlış değildir ama iyi bir tasarım da değildir.
- 1:1 bağıntıda yabancı anahtar total katılımlı tarafa konur
  - Böylece NULL değer oluşmaz; iki taraf da kısmi ise yabancı anahtar daha küçük tabloya eklenir.
- İlişkisel cebirdeki seçim (σ) yatay seçimdir; SQL'deki SELECT ise dikey seçime (izdüşüme) karşılık gelir, karıştırılmamalı.

## Kısa Tekrar Notları

- Süper anahtar ⊇ anahtar (minimal) → aday anahtarlar → birincil anahtar (biri seçilir).
- Varlık bütünlük: birincil anahtarın hiçbir parçası NULL olamaz.
- İma bütünlük: yabancı anahtar ya var olan bir PK değerini gösterir ya da NULL'dır.
- Total katılım → yabancı anahtar `NOT NULL`.
- INSERT: 4 kısıt; DELETE: yalnız ima bütünlük; UPDATE: niteliğin türüne bağlı.
- Tepkiler: RESTRICT/REJECT, CASCADE, SET NULL, SET DEFAULT (SET DEFAULT için nitelikte `DEFAULT` tanımlı olmalı).
- Karşılıklı referans veren tablolar: önce `CREATE TABLE`, sonra `ALTER TABLE ... FOREIGN KEY`.
- Güçlü varlık → tablo; zayıf varlık → tablo, PK = sahibin PK'sı + kısmi anahtar.
- 1:1 → FK total tarafa (en iyi), merge (iki taraf total ve nitelik az ise), ayrı tablo (en kötü ama her zaman mümkün).
- 1:N → FK N tarafına; M:N → yeni tablo, PK = iki FK.
- Çok değerli nitelik → yeni tablo, PK = (sahip PK, değer).
- Üçlü bağıntı anahtarı: 1:1:1 herhangi ikisi; 1:1:N N tarafı + biri; 1:N:N iki N tarafı; M:N:P üçü birden.
- EER: 8A her zaman; 8B total ise; 8C disjoint (tür niteliği); 8D overlap (bayraklar). 8C/8D çok NULL üretebilir.
- SQL bildirimsel (declarative), ilişkisel cebir yordamsal (procedural); VTYS SQL'i ilişkisel cebir ağacına çevirip optimize eder.
- $|r \times s| = |r| \cdot |s|$; theta-join $r_1 \bowtie_p r_2 = \sigma_p(r_1 \times r_2)$.

## Detaylı Açıklamalar

- **Kısıtlar ve SQL tanımı.** Derste COMPANY veritabanının DEPT ve EMP tabloları üzerinden kısıtların SQL ile yazılışı gösterildi (ekrandan, 00:20:00 ve 00:30:00):

  ```sql
  CREATE TABLE DEPT (
    DNAME        VARCHAR(10) NOT NULL,
    DNUMBER      INTEGER     NOT NULL,
    MGRSSN       CHAR(9)     DEFAULT '000',
    MGRSTARTDATE CHAR(9),
    PRIMARY KEY (DNUMBER),
    UNIQUE (DNAME),
    FOREIGN KEY (MGRSSN) REFERENCES EMP
      ON DELETE SET DEFAULT ON UPDATE CASCADE);

  CREATE TABLE EMP (
    ENAME    VARCHAR(30) NOT NULL,
    ESSN     CHAR(9),
    BDATE    DATE,
    DNO      INTEGER DEFAULT 1,
    SUPERSSN CHAR(9),
    PRIMARY KEY (ESSN),
    FOREIGN KEY (DNO) REFERENCES DEPT ON DELETE SET
      DEFAULT ON UPDATE CASCADE,
    FOREIGN KEY (SUPERSSN) REFERENCES EMP ON DELETE SET
      NULL ON UPDATE CASCADE);
  ```

  - DNAME `UNIQUE` olduğu için o da birincil anahtar seçilebilirdi; birincil anahtar tanımı zaten tekliği içerir.
  - `DNO INTEGER DEFAULT 1` ve `ON DELETE SET DEFAULT`: bir departman silinirse çalışanları 1 numaralı departmana (her zaman var olan yönetim departmanı gibi) bağlanır; silme hata vermez. `REJECT` denseydi silme reddedilirdi.
  - `ON UPDATE CASCADE`: 5 numaralı departmanın numarası değişirse ona referans veren bütün çalışanlar da yeni değere güncellenir.
  - SET DEFAULT için niteliğe `DEFAULT` yazılmalıdır; yazılmazsa davranış veritabanına göre değişir, büyük olasılıkla hata verir.
  - Söz dizimi veritabanından veritabanına farklılık gösterebilir; Oracle'da yazılan bir sorgu PostgreSQL'de aynen çalışmayabilir.
- **Veri girişi sırası.** EMPLOYEE'ye ilk kayıt girilirken ne departman ne de süpervizör vardır; bu yüzden DNO ve SUPERSSN önce NULL girilir, departmanlar eklendikten sonra `UPDATE` ile doldurulur. Büyük şemalarda bu sıralamayı otomatik yapan yükleme araçları vardır, ama arka planda yine bu kurallar işler.
- **Exercise-1 (BOOK_ADOPTION).** ENROLL(SSN, Course#, Quarter, Grade) tablosunda birincil anahtarın üç nitelik olması, öğrencinin kaldığı dersi başka bir dönem tekrar alabilmesinden kaynaklanır. BOOK_ADOPTION(Course#, Quarter, Book_ISBN) tablosunda anahtar (Course#, Quarter)'dır: bir ders bir dönemde tek bir resmî kitap kullanır, aynı kitap başka dönemlerde de kullanılabilir. Bu tür kararlar gereksinim listesinden gelir (ekrandan, 00:35:00).
- **İhlal analizi örnekleri** (Populated COMPANY state, ekrandan 00:45:00):
  - WORKS_ON'dan bir satır silmek hiçbir kısıtı ihlal etmez; WORKS_ON'a referans veren tablo yoktur.
  - WORKS_ON'da Pno'yu 10'dan 9'a güncellemek ima bütünlüğünü ihlal eder (PROJECT'te 9 yok) ve reddedilir.
  - 20 numaralı projeyi silmek WORKS_ON'daki üç satırı etkiler; bunların akıbetini WORKS_ON'un yabancı anahtar tanımı belirler. SET NULL denemez, çünkü Pno birincil anahtarın parçasıdır.
  - EMPLOYEE'den bir çalışanı silmek DEPENDENT (gerçekçi seçim CASCADE), WORKS_ON, DEPARTMENT.Mgr_ssn ve EMPLOYEE.Super_ssn (kendine referans) yabancı anahtarlarını ilgilendirir. Süpervizörü silinen çalışanlar, SET DEFAULT ile süpervizörü olmayan en üst yöneticiye bağlanabilir.
- **1:1 bağıntıda yabancı anahtarın yeri.** Örneğin bir tabloda 100, diğerinde 1000 satır ve aralarında 1:1 bağıntı varsa, yabancı anahtar 1000 satırlı tarafa konursa 900 satırda NULL oluşur; total katılımlı (100 satırlı) tarafa konursa hiç NULL oluşmaz. MANAGES bağıntısında DEPARTMENT total olduğu için Mgr_ssn ve Mgr_start_date DEPARTMENT'a eklenir.
- **X–R–Y şablonu** (ekrandan, 01:35:00; altı çizili birincil anahtar):
  - 1:1 → R(x1, y1, r) [yeni tablo, iyi değil]; X(x1, x2, Y, r) Y(y1, y2); X(x1, x2) Y(y1, y2, X, r).
  - 1:N → R(x1, y1, r) [anahtar y1]; ya da X(x1, x2) Y(y1, y2, X, r).
  - M:N → yalnız R(x1, y1, r), anahtar (x1, y1).
- **Çok değerli nitelik.** DEPARTMENT'a Locations'ı "İstanbul, Ankara, İzmir, Van" biçiminde virgüllü yazmak teknik olarak mümkündür ama ilişkisel modelin atomik değer şartına uymaz. Her konumu ayrı satıra yazmak ise departman adı, Mgr_ssn ve Mgr_start_date'in tekrarına ve güncelleme yüküne yol açar. Doğru çözüm DEPT_LOCATIONS(Dnumber, Dlocation) tablosudur; anahtar ikisinin birleşimidir.
- **EER örnekleri.** 8A için EMPLOYEE(SSN, FName, MInit, LName, BirthDate, Address, JobType) ve SECRETARY(SSN, TypingSpeed), TECHNICIAN(SSN, TGrade), ENGINEER(SSN, EngType) (ekrandan, 02:05:00). 8C'de tek EMPLOYEE tablosunda JobType hangi alt sınıf niteliğinin anlamlı olduğunu gösterir; 8D'de MFlag/PFlag gibi mantıksal bayraklar kullanılır. PERSON örneğinde EMPLOYEE için 8C (EmployeeType) ve 8D (RAFlag, TAFlag), STUDENT için 8D (GradFlag, UndergradFlag, StudAssistFlag) kullanılmış; çok değerli Degrees ise ALUMNUS_DEGREES(SSN, Year, Degree) tablosuna ayrılmıştır (ekrandan, 02:10:00).
- **İlişkisel cebir.** SQL sonuç odaklı ve bildirimseldir; ilişkisel cebirin resmî bir söz dizimi yoktur ve görev odaklı, yordamsaldır. VTYS SQL'i ayrıştırıp ilişkisel cebire çevirir ve bir sorgu ağacında optimize eder. Ağacın yapraklarında tablolar, iç düğümlerde işleçler bulunur; sonuç kökten çıkar ve ağaç yürütme sırasını gösterir (ekrandan, 02:30:00).
  - Seçim örneği: $\sigma_{A=B \wedge D>5}(r)$ dört satırlı r'den (α, α, 1, 7) ve (β, β, 23, 10) satırlarını seçer (ekrandan, 02:40:00).
  - İzdüşümde tekrar eden satırlar elenir, bu yüzden satır sayısı azalabilir (ilişkisel cebir küme tabanlıdır; gerçek sistemlerde ise tablo aynı satırı birden çok kez içerebilir).
  - Birleşim ve kesişim için iki tablonun şemaları uyumlu (compatible) olmalıdır; $r \cap s = r - (r - s)$.
  - Kartezyen çarpım: $r \times s = \{tq \mid t \in r \wedge q \in s\}$; 2 satırlı r ile 4 satırlı s'nin çarpımı 8 satırdır (ekrandan, 02:45:00).
  - Theta-join: $r_1 \bowtie_p r_2 = \sigma_p(r_1 \times r_2)$; p eşitliklerin birleşimiyse equi-join olur. Employees × Projects çarpımındaki "Smith, A, B, Mars" gibi satırlar anlamsızdır; $Project = Code$ yüklemi yalnız anlamlı satırları bırakır (ekrandan, 02:50:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
