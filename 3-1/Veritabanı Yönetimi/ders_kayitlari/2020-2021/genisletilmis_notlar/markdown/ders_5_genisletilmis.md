# Ders 5 Genişletilmiş Notu: İlişkisel Modelde Bütünlük Kısıtları, ER/EER'den İlişkisel Modele Dönüşüm ve İlişkisel Cebire Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri ve Şemaların Hatırlatılması
- 2. İlişkisel Modelin Kısıtları
- 3. Kısıtların SQL ile Tanımlanması
- 4. Tabloların Oluşturulma ve Doldurulma Sırası
- 5. Exercise-1: Şemayı Tamamlamak ve Birincil Anahtarı Yorumlamak
- 6. Güncelleme İşlemleri ve Kısıt İhlalleri
- 7. Örnek Veritabanı Üzerinde İhlal Analizi
- 8. ER'den İlişkisel Modele Dönüşüm Algoritması
- 9. X–R–Y Şablonu ile Dönüşüm Seçenekleri
- 10. N Dereceli Bağıntılar ve Çok Değerli Nitelikler
- 11. EER Yapılarının Dönüşümü
- 12. Gemi Takibi Örneği ve Diğer Örnekler
- 13. İlişkisel Cebire Giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Yeri ve Şemaların Hatırlatılması

Hoca dersi, bu hafta ilişkisel modeli bitirip ER diyagramlarından ilişkisel modele dönüşüm kurallarına geçileceğini söyleyerek açtı. Bu kuralların "kuru kuru" görünebileceğini, ama içlerinin büyük kısmının (yaklaşık %80-90'ının) ER ve ilişkisel model anlatılırken zaten doldurulduğunu belirtti. Dersin amacı veritabanı yönetimini bir kurs gibi baştan sona işlemek değil, konunun "köşe başlarını", yani kritik düğüm noktalarını çevrelemektir; aralarını doldurmak ve pratikte uzmanlaşmak kişisel gayret ister.

Ardından önceki derste yapılan tanımlar hatırlatıldı: ilişki şeması, domain, tek bir tablonun şeması ve bütün veritabanının şeması. COMPANY veritabanı şeması altı ilişki şemasından oluşur: EMPLOYEE, DEPARTMENT, DEPT_LOCATIONS, PROJECT, WORKS_ON ve DEPENDENT (ekrandan, 00:05:00). Hoca bir veritabanının yalnız tablolardan oluşmadığını; indeksler, sekanslar, saklı yordamlar (stored procedure), trigger'lar ve assertion'lar da içerdiğini hatırlattı. Derste veritabanı sistemi olarak PostgreSQL kullanılır; sorguların kişinin kendi makinesinde denenerek öğrenilmesi gerektiği, kâğıt üzerinde kalınca pratik kazanılmadığı vurgulandı.

## 2. İlişkisel Modelin Kısıtları

İlişkisel model, modellenen "küçük dünyayı" belirli kısıtlarla biçimlendirir. Sistemin kesin olarak sağladığı temel kısıtlar üç tanedir: anahtar kısıtı, varlık bütünlük kısıtı ve ima bütünlük kısıtı. Bunlara ek olarak o küçük dünyanın gerektirdiği kendine özgü kurallar da olur. Bu kurallar o veritabanında bir fonksiyon ya da trigger ile sağlanır; aynı fonksiyonu başka bir veritabanına taşımanın anlamı yoktur, çünkü kural o dünyaya özgüdür.

### 2.1 Anahtar kısıtı

Süper anahtar (superkey) tablodaki satırları (tuple) birbirinden ayırt eden herhangi bir nitelik kümesidir; bu yüzden süper anahtar bulmak kolaydır. Süper anahtarın minimal olanına anahtar denir. Minimal anahtarlar birden çok olabilir: tek nitelikli, iki nitelikli ya da üç nitelikli olabilirler. Sayıları birden çok olduğu için bunlara aday anahtar (candidate key) denir. Tasarımcının bunlardan seçtiği anahtar birincil anahtardır (primary key).

Birincil anahtarın tek nitelikli (singular), mümkün değilse iki nitelikli olması tercih edilir. Hoca bunun nedenini şöyle açıkladı: son kullanıcı sorgularında birincil anahtar pek kullanılmaz; arama çoğunlukla birincil anahtar dışındaki niteliklerle (genelde ikincil anahtar, secondary key, denir) yapılır, örneğin "modeli şu olan arabalar". Ama sistemin iç gerçeklenmesinde bütün satırlar birincil anahtarla tekil olarak ayırt edilir. Bu yüzden birincil anahtar kaçınılmazdır ve sisteme yük olmayacak, mümkün olduğunca küçük bir anahtar seçilmelidir.

### 2.2 Varlık bütünlük kısıtı

Her ilişki şemasındaki birincil anahtar nitelikleri hiçbir satırda NULL olamaz: $t[PK] \neq null$. Birincil anahtar birden çok nitelikten oluşuyorsa bunların hiçbirinde NULL'a izin verilmez (ekrandan, 00:10:00).

Hoca bunun mantığını minimallik üzerinden kurdu: üç nitelikli bir birincil anahtar düşünelim. Bu üç nitelikten biri NULL olabiliyorsa, satırları ayırt etmek için diğer ikisi zaten yeterli demektir; o zaman anahtar üç nitelikli olmazdı. Üç niteliği birden anahtar yaptıysak bu kümenin minimal olduğu, yani hiçbir parçasının eksik kalamayacağı anlamına gelir. Birincil anahtar dışındaki nitelikler için de NULL yasağı konabilir; slaytta bu, UNIQUE kısıtlaması olarak not edilmişti.

### 2.3 İma bütünlük kısıtı

İma bütünlük kısıtı iki ilişki arasındaki ilişkiyi tanımlar (önceki kısıtlar tek ilişkiyle ilgiliydi). Referans veren ilişki (referencing relation) $R_1$'deki yabancı anahtar FK, referans verilen ilişki (referenced relation) $R_2$'nin birincil anahtarı PK'ya işaret eder; $t_1[FK] = t_2[PK]$ ise $t_1$, $t_2$'ye referans veriyor denir. Bu kısıt şema diyagramında $R_1.FK$'den $R_2$'ye çizilen yönlü bir okla gösterilir (ekrandan, 00:15:00).

Kısıtın ifadesi şudur: $R_1$'deki yabancı anahtar değeri ya (1) $R_2$'de var olan bir birincil anahtar değeridir ya da (2) NULL'dır. İkinci durumda yabancı anahtar, kendi tablosunun birincil anahtarının parçası olmamalıdır (ekrandan, 00:15:00). Slayttaki örnekte STUDENT tablosundaki MajorId, DEPT tablosundaki DId=20 satırına işaret eder.

Hoca bu bağlantının mantıksal (logical) olduğunu vurguladı: "şu tablonun şu byte'ına işaret ediyorum" gibi fiziksel bir adres yoktur, yalnız aynı değer tekrar eder. Dönemin başında iyi bir veritabanının gereksiz yinelemelerden arınmış olması gerektiği söylenmişti; ama bazı yinelemeler gereklidir. İndeksler (sonuçta onlar da birer tablodur) ve yabancı anahtarlar bu gerekli yinelemelerdendir. Yabancı anahtar sayesinde tablolar arasında bağ kurulur ve sistemde en yoğun kullanılan birleştirme işlemi olan JOIN çoğu zaman yabancı anahtar ile birincil anahtar arasında yapılır.

Yabancı anahtarın birincil anahtar gibi "şiddetli" bir kuralı yoktur; NULL olabilir. Önemli olan, işaret ettiği kaydın var olmasıdır: 20'ye işaret ediyorsa referans verilen tabloda 20 bulunmalıdır.

### 2.4 Katılım ile NULL arasındaki bağ

Kavramsal tasarıma dönülünce, örneğin öğrenci ile bölüm arasındaki bağıntıda öğrencinin katılımı kısmi (partial) ya da total olabilir. Katılım kısmi ise bu bağıntıyı temsil eden yabancı anahtar NULL olabilir. Total ise, yani her öğrenci mutlaka bir bölümle ilişkiliyse, yabancı anahtar NULL olamaz ve `FOREIGN KEY` ile birlikte `NOT NULL` yazılır. Hoca bunları şema tasarımındaki "ince noktalar" olarak niteledi.

### 2.5 Referans verilen satır değişince ne olur?

Yabancı anahtarın işaret ettiği tabloda bir silme ya da güncelleme olursa, ona işaret eden tablo ya da tabloların (birden çok tablo aynı tabloya işaret edebilir) akıbeti ne olacaktır? Bu da şema tanımında yapılacak bir ayardır (tuning). Seçenekler şunlardır:

- **RESTRICT / REJECT:** İşlem geri çevrilir; "buna işaret eden başka yabancı anahtarlar var, silemezsin" denir.
- **CASCADE:** Değişiklik zincirleme olarak referans veren satırlara yansıtılır (silinir ya da güncellenir).
- **SET NULL:** Referans veren yabancı anahtar NULL yapılır.
- **SET DEFAULT:** Referans veren yabancı anahtar, tanımlı varsayılan değere çekilir.

Bu kurallar veritabanı bütünlüğü (database integrity), yani verinin doğruluğu ve tutarlılığı başlığı altındadır. Bunlar SQL standardında yer alır, ama söz dizimi veritabanından veritabanına değişebilir: Oracle'da yazılan bir sorgunun PostgreSQL'de %100 çalışacağının garantisi yoktur.

## 3. Kısıtların SQL ile Tanımlanması

Hoca önce şema diyagramında yabancı anahtarların (oklu çizgilerin) isimlendirmeden çıkarılabilmesi gerektiğini söyledi. Birincil anahtarlar o küçük dünyaya özgüdür ve gereksinim listesinden çıkarılır; ama yabancı anahtarların da çıkarımı yapılabilmelidir, bu yüzden isimlendirme buna uygun yapılmalıdır: DNO departmana, Super_ssn çalışana işaret eder. Bütün tablo adları, nitelik adları, birincil anahtarlar ve yabancı anahtarlar yazıldığında küçük dünya ilişkisel modele taşınmış olur.

Veritabanı durumu (state), herhangi bir andaki verilerin tümüdür. Bu durum üzerinde yapılan güncelleme işlemleri bütünlük kısıtlarını ihlal etmemelidir. Bir güncelleme, tanımlanan bütünlük kuralları gereği başka güncellemeleri otomatik olarak tetikleyebilir; yani kullanıcı tek bir değişiklik yapsa bile başka tablolarda da değişikliğe yol açmış olabilir.

Kısıtları makineye tanıtmak için SQL'in veri tanımlama dili (DDL, Data Definition Language) kısmı kullanılır. Derste gösterilen tanımlar şunlardır (ekrandan, 00:20:00 ve 00:30:00):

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

### 3.1 DEPT tablosu

`VARCHAR(10)` veri tipi ve uzunluk, niteliğin domaininin bir parçasıdır (en fazla 10 karakter). DNUMBER birincil anahtar olarak tanımlanmıştır. DNAME ise `UNIQUE` ile kısıtlanmıştır ama birincil anahtar değildir; hoca, DNAME de tekil olduğuna göre onun da birincil anahtar seçilebileceğini, birincil anahtar tanımının zaten tekliği içerdiğini belirtti.

`FOREIGN KEY (MGRSSN) REFERENCES EMP` ifadesindeki REFERENCES bir SQL anahtar kelimesidir. Yanına nitelik yazılmazsa varsayılan olarak EMP tablosunun birincil anahtarına işaret edilir; başka bir nitelik de yazılabilir. Burada yabancı anahtarın domaini, işaret edilen birincil anahtarın domainiyle uyumlu olmalıdır; yoksa tablo tanımlanamaz.

`ON DELETE SET DEFAULT`: EMP tablosunda bir silme olursa, silinen çalışana işaret eden DEPT satırlarında MGRSSN varsayılan değere çekilir. Bunun için MGRSSN'nin bir varsayılanı tanımlanmış olmalıdır; burada `DEFAULT '000'` yazılmıştır. Varsayılan tanımlanmazsa hoca, davranışın veritabanına göre değişebileceğini ve büyük olasılıkla hata verileceğini söyledi. `ON UPDATE CASCADE`: EMP'de işaret edilen birincil anahtar değeri güncellenirse DEPT'teki değer de zincirleme olarak aynı değere güncellenir ("cascade" zincir anlamındadır).

### 3.2 EMP tablosu

ESSN birincil anahtardır. DNO `INTEGER DEFAULT 1` olarak tanımlanmıştır. Hoca buradan şu çıkarımı yaptı: 1 numaralı departman (örneğin yönetim departmanı) her zaman ayaktadır; diğer departmanlar kapanabilir ama o kapanmaz. DNO'nun `ON DELETE SET DEFAULT` ile tanımlanması, örneğin 5 numaralı departman kapanırsa o departmanın bütün çalışanlarının 1 numaralı departmana bağlanacağı anlamına gelir; böylece departman silme işlemi hata vermez. `ON DELETE REJECT` denseydi, oraya referans veren kayıtlar olduğu için silme iptal edilirdi.

`ON UPDATE CASCADE` için hoca şu örneği verdi: 5 numaralı departman 5A ve 5B diye iki bölüme ayrıldı ve 5'in numarası 5A olarak güncellendi. O zaman 5'e işaret eden bütün çalışanlar 5A'ya güncellenir; 5B boş kalır.

Hoca, dersin genel tanımlar düzeyinde basit göründüğünü, ama ilişkisel cebir ve SQL'de belli bir sınırın ötesine geçildiğinde zorlaştığını belirtti.

## 4. Tabloların Oluşturulma ve Doldurulma Sırası

### 4.1 CREATE ve ALTER TABLE

Slayttaki önemli not şudur: yukarıdaki iki `CREATE TABLE` komutu ne DEPT, EMP sırasıyla ne de EMP, DEPT sırasıyla çalıştırılabilir, çünkü imalar var olmayan başka bir tabloya işaret edemez (ekrandan, 00:30:00). DEPT önce çalıştırılırsa "EMP yok" hatası alınır; EMP önce çalıştırılırsa "DEPT yok" hatası alınır. Hoca "sihirli değnek gibi ikisini aynı anda gönderemiyorum" dedi. Hatta EMP'nin kendine işaret eden SUPERSSN yabancı anahtarına bile, EMP henüz var olmadığı için büyük olasılıkla izin verilmez.

Çözüm: önce temel tablolar ima kısıtları olmadan oluşturulur, yabancı anahtarlar sonra `ALTER TABLE ...` komutuyla eklenir. İki tablo için bu kolaydır, ama birbirine referans veren çok sayıda tablosu olan bir veritabanında hangi tablonun önce oluşturulacağını bulmak zorlaşır. Bu yüzden servis sağlayıcıların bir şemayı otomatik yükleyen araçları vardır; PostgreSQL'de de vardır. Bu araçlar tabloların oluşturulma sırasını ve yabancı anahtarları arka planda kurallara uygun biçimde düzenler. Hoca, tek tuşla yapılan bu işin arka planında bu kuralların işlediğini anlamanın önemli olduğunu vurguladı.

Aynı durum `DROP TABLE` için de geçerlidir: DEPT'e işaret eden referanslar varken DEPT tablosu doğrudan silinemez; sistem izin vermez.

### 4.2 Veritabanının doldurulması (populate)

Aynı dikkat `INSERT` için de gereklidir; bu sefer eksikler `UPDATE` komutuyla tamamlanır. Tablolar oluşturulduktan sonra EMPLOYEE'ye ilk kayıt girilirken DNO'ya ne yazılacaktır? Henüz departman yoktur. Super_ssn de EMPLOYEE tablosunun kendisine işaret ettiği için ilk kayıtta gösterilecek bir süpervizör yoktur. Bu yüzden ilk kayıtta hem DNO hem Super_ssn NULL girilir. Örnekte önce en üstteki yönetici girilmiş, sonra ona süpervizör olarak işaret eden bir çalışan girilmiştir. Departmanlar eklendikten sonra her çalışanın SSN'si seçilerek DNO değerleri `UPDATE` ile doldurulur.

Veritabanları çoğu zaman Excel gibi bir biçimdeki veriyi bütünlük kurallarına uygun şekilde tek tuşla içeri alabilir; ama arka planda yine bu sıra ve kurallar uygulanır.

## 5. Exercise-1: Şemayı Tamamlamak ve Birincil Anahtarı Yorumlamak

Slaytta öğrencilerin derslere kaydını ve derslerde benimsenen kitapları tutan bir veritabanı verilmiş ve ilişkisel şema diyagramının çizilmesi istenmiştir (ekrandan, 00:35:00):

```text
STUDENT(SSN, Name, Major, Bdate)                 PK: SSN
COURSE(Course#, Cname, Dept)                     PK: Course#
ENROLL(SSN, Course#, Quarter, Grade)             PK: (SSN, Course#, Quarter)
BOOK_ADOPTION(Course#, Quarter, Book_ISBN)       PK: (Course#, Quarter)
TEXT(Book_ISBN, Book_Title, Publisher, Author)   PK: Book_ISBN
```

Yabancı anahtarlar (slayttaki oklar ve hocanın anlatımı):

- ENROLL.SSN → STUDENT.SSN
- ENROLL.Course# → COURSE.Course#
- BOOK_ADOPTION.Course# → COURSE.Course#
- BOOK_ADOPTION.Book_ISBN → TEXT.Book_ISBN
- Quarter hiçbir yere işaret etmez.

Hoca ardından birincil anahtarların neden böyle seçildiğini tartıştı. ENROLL'de bir öğrenci aynı dönemde bir derse yalnız bir kez kayıt olabilir (aynı dersin farklı şubelerine kaydolamaz). Ama dersten kalırsa aynı derse başka bir dönem tekrar kaydolabilir; o zaman SSN ve Course# aynı olan iki farklı satır oluşur. Bu yüzden (SSN, Course#) yetmez, Quarter da anahtara eklenmelidir. Küçük dünya farklı olsaydı, örneğin kalınan ders tekrar alınamasaydı, Quarter anahtara girmezdi. SSN tek başına ise asla anahtar olamaz, çünkü öğrenci birden çok ders alır.

BOOK_ADOPTION'da Book_ISBN anahtara dahil edilmemiştir. Bir ders aynı kitabı farklı dönemlerde kullanabilir (hoca, bu derste de yıllardır aynı ders kitabının kullanıldığını örnek verdi). Ama bir ders aynı dönemde birden çok resmî ders kitabı benimseyemez; yardımcı kitaplar ayrı bir konudur. Bu cümle gereksinim listesinde yer almalıdır ki (Course#, Quarter) birincil anahtar seçilebilsin. Hoca, bir birincil anahtar gördüğümüzde "bu neden üç nitelikten oluşuyor" diye arka plandaki gereksinimi düşünmemiz gerektiğini söyledi.

## 6. Güncelleme İşlemleri ve Kısıt İhlalleri

Veritabanı bir arşiv dosyası değildir; arka planda sürekli ekleme, silme ve güncelleme olur. Bu üç işlem kısıt ihlallerine yol açabilir.

### 6.1 INSERT

Ekleme, kısıtların hepsini ihlal edebilir (ekrandan, 00:40:00):

- **Domain kısıtı:** Yeni satırdaki bir nitelik değeri, niteliğin domaininde değilse.
- **Anahtar kısıtı:** Yeni satırdaki anahtar değeri tablodaki başka bir satırda zaten varsa.
- **İma bütünlük:** Yeni satırdaki yabancı anahtar değeri, referans verilen tabloda olmayan bir birincil anahtar değerine işaret ediyorsa.
- **Varlık bütünlük:** Yeni satırın birincil anahtarı (ya da bir parçası) NULL ise.

Hoca, var olan bir birincil anahtar değeriyle ekleme yapılırsa bunun "telafisi" olmadığını, yabancı anahtardaki gibi farklı seçenekler bulunmadığını; kaydın basitçe eklenemeyeceğini vurguladı.

### 6.2 DELETE

Bir satır silinirken domain kısıtı (yeni değer yoktur), anahtar kısıtı ve varlık bütünlük kısıtı sorun çıkarmaz. Yalnız ima bütünlüğü ihlal edilebilir: silinen satıra başka tablolardan referans veren satırlar varsa. Bu durumda silinen satırı içeren tabloya işaret eden tabloların yabancı anahtar tanımlarına bakılır:

- RESTRICT ile tanımlandıysa silme reddedilir.
- CASCADE ile tanımlandıysa referans veren bütün satırlar da silinir. Bunlar yüzlerce, belki daha fazla satır olabilir: kullanıcı tek satır siler, arka planda yüzlerce satır silinmiş olur.
- SET NULL ile tanımlandıysa referans veren yabancı anahtarlar NULL yapılır.

> **Hocanın vurgusu:** En güvenli ve temkinli seçenek RESTRICT'tir. CASCADE ve SET NULL yazmak dikkat gerektirir. İleride güvenlik konusunda da benzer "tehlikeli" komutlar görülecek; tek bir işlem arka planda bütün veritabanını etkileyebilir, bu yüzden hangi komutu kimin çalıştırabileceğine dair yetkilendirme önemlidir.

### 6.3 UPDATE

- Sıradan (ne birincil ne yabancı anahtar olan) bir nitelik güncellenirse yalnız domain kısıtına bakılır.
- Birincil anahtar güncellenirse, bu bir satırı silip yerine yenisini eklemeye benzer; anahtar kısıtı, varlık bütünlük ve (bu değere işaret edenler varsa) ima bütünlük ihlali olabilir.
- Yabancı anahtar güncellenirse ima bütünlük ihlali olabilir.

> **Hocanın vurgusu:** Tanımlar anlaşıldıktan sonra bunları ezberlemeye gerek yok; yapılan işleme bakıp anahtar kısıtı, varlık bütünlük kısıtı ve ima bütünlük kısıtından hangisinin ihlal edildiği çıkarılır.

## 7. Örnek Veritabanı Üzerinde İhlal Analizi

Hoca, COMPANY veritabanının doldurulmuş durumu (Populated database state, slayttaki tablolar) üzerinde soruları sınıfla birlikte çözdü (ekrandan, 00:45:00). Bu örneklerin çözümleri "Örnek Sorular" bölümünde adım adım verilmiştir; burada yalnız çıkan genel dersler özetlenir.

- WORKS_ON'a hiçbir tablo referans vermez; WORKS_ON'un yabancı anahtarları başka tablolara (EMPLOYEE ve PROJECT) işaret eder. Bu yüzden WORKS_ON'dan satır silmek hiçbir kısıtı bozmaz.
- WORKS_ON'da bir yabancı anahtarı var olmayan bir değere güncellemek reddedilir; burada başka bir seçenek yoktur.
- PROJECT'ten bir satır silmenin sonucu WORKS_ON'un yabancı anahtar tanımına bağlıdır. Kısıtlar birbirini bozmamalıdır: WORKS_ON'da Pno birincil anahtarın parçası olduğu için `ON DELETE SET NULL` denemez; bu, varlık bütünlüğünü ihlal eder ve sistem hata verir.
- EMPLOYEE'den bir satır silmek dört yabancı anahtarı ilgilendirir: DEPENDENT.Essn, WORKS_ON.Essn, DEPARTMENT.Mgr_ssn ve EMPLOYEE.Super_ssn (kendine referans).

Hoca yabancı anahtar tepkilerinin gerçek hayata uygun seçilmesi gerektiğini vurguladı. Örneğin bir çalışan sistemden çıkarsa, aile fertlerinin (DEPENDENT) başka bir çalışana atanması anlamsızdır; bunlar CASCADE ile silinmelidir. Süper_ssn için ise süpervizörü silinen çalışanları NULL'a çekmek yerine, süpervizörü olmayan (dolayısıyla en üst yönetici olan) kişiye SET DEFAULT ile bağlamak bir tasarım seçeneğidir. Bunun için Super_ssn tanımlanırken yanına o kişinin SSN'si `DEFAULT` olarak yazılır ve yabancı anahtar `ON DELETE SET DEFAULT` ile tanımlanır.

> **Hocanın vurgusu:** Şemayı iyi çalışmak gerekir: hangi tablo nereye referans veriyor, hangi tablolar var. Bu küçük dünya "hazmedilmeden" sorgu yazarken hangi tablolara ve hangi JOIN'lere ihtiyaç olduğu kurgulanamaz. Sınavlarda da buna benzer sorular çıkar; üç kısıtın adı, hangi işlemde hangisinin ihlal edildiği ve ihlalin nasıl çözüldüğü iyice öğrenilmelidir.

Hoca ileride bütünlüğün ek fonksiyonlarla programlanacağını (database integrity programming) da hatırlattı.

## 8. ER'den İlişkisel Modele Dönüşüm Algoritması

Şimdiye kadar iki konu öğrenildi: kavramsal tasarım (ER) ve mantıksal tasarım (ilişkisel model). Önceki haftalarda çizilen ER diyagramlarından tablolara ezberle değil, belirli adımlar uygulanarak geçilir. Dönüşüme, ER diyagramı gereksinim analizinden geçmiş, gereksiz yinelemelerden arındırılmış ve "belli bir kıvama gelmiş" olduğunda başlanır. Dönüşüm farklı yollarla yapılabilir; bunlar arasından tasarım ve performans bakımından en iyisini seçmek dikkat ister.

Algoritmanın adımları (ekrandan, 01:10:00):

- Adım 1: Güçlü (regular) varlık tiplerinin dönüşümü.
- Adım 2: Zayıf varlık tiplerinin dönüşümü.
- Adım 3: İkili 1:1 bağıntıların dönüşümü.
- Adım 4: İkili 1:N bağıntıların dönüşümü.
- Adım 5: İkili M:N bağıntıların dönüşümü.
- Adım 6: Çok değerli niteliklerin dönüşümü.
- Adım 7: N dereceli bağıntıların dönüşümü.
- Adım 8: Specialization / generalization için seçenekler (EER).
- Adım 9: Paylaşılan alt sınıfların (shared subclass) dönüşümü.

Dönüşüm, COMPANY veritabanının ER diyagramı ile ilişkisel şeması yan yana konarak anlatıldı (ekrandan, 01:30:00). ER diyagramında EMPLOYEE, DEPARTMENT ve PROJECT güçlü, DEPENDENT zayıf varlıktır. Bağıntılar: WORKS_FOR (EMPLOYEE N : 1 DEPARTMENT), MANAGES (1:1, Start_date nitelikli), CONTROLS (DEPARTMENT 1 : N PROJECT), WORKS_ON (M:N, Hours nitelikli), SUPERVISION (EMPLOYEE üzerinde 1:N rekürsif, Supervisor / Supervisee rolleri) ve DEPENDENTS_OF (tanımlayıcı bağıntı). DEPARTMENT'ın Locations niteliği çok değerlidir.

### 8.1 Adım 1: Güçlü varlıklar

ER şemasındaki her güçlü varlık tipi E için bir R tablosu kurulur; E'nin bütün basit nitelikleri R'ye alınır. E'nin anahtar niteliklerinden biri R'nin birincil anahtarı seçilir. ER'de tekil olan nitelikler altı çizili gösterilmişti, bunlar bileşik de olabilirdi; bu minimal süper anahtarlardan biri seçilir. Seçilen anahtar bileşikse, onu oluşturan basit niteliklerin hepsi birlikte birincil anahtarı oluşturur (ekrandan, 01:15:00).

Örnekte EMPLOYEE, DEPARTMENT ve PROJECT için tablolar oluşturulur; birincil anahtarlar SSN, DNUMBER ve PNUMBER'dır. Bu adımda yalnız varlıkların kendi nitelikleri yazılır. EMPLOYEE'deki Super_ssn ve Dno, DEPARTMENT'taki Mgr_ssn, PROJECT'teki Dnum ilk adımda yoktur; bunlar bağıntılardan gelecektir.

### 8.2 Adım 2: Zayıf varlıklar

Sahip (owner) varlık tipi E olan her zayıf varlık tipi W için bir R tablosu kurulur ve W'nin bütün basit nitelikleri (ya da bileşik niteliklerin basit bileşenleri) R'ye alınır. Sahip varlığın birincil anahtarı R'ye yabancı anahtar olarak eklenir. R'nin birincil anahtarı, sahibin birincil anahtarı ile zayıf varlığın kısmi anahtarının (partial key, ayırt edici nitelik) birleşimidir (ekrandan, 01:15:00).

Örnekte DEPENDENT zayıftır, sahibi EMPLOYEE'dir. DEPENDENT tablosuna EMPLOYEE'nin SSN'si ESSN adıyla yabancı anahtar olarak eklenir ve birincil anahtar {ESSN, DEPENDENT_NAME} olur. Hoca bunu şöyle açıkladı: fabrikada çalışan bir işçinin eşi ve çocukları için, örneğin 3 çocuğu varsa 3 kayıt olacaktır; ESSN tek başına tekrar eder, ancak ayırt edici nitelikle birlikte anahtar olur.

### 8.3 Adım 3: İkili 1:1 bağıntılar

1:1 bağıntıya katılan varlıklara karşılık gelen tablolar S ve T olsun. Üç yaklaşım vardır (ekrandan, 01:20:00):

1. **Yabancı anahtar yaklaşımı:** Tablolardan biri, örneğin S seçilir ve T'nin birincil anahtarı S'ye yabancı anahtar olarak eklenir. S rolü için R'ye total katılan varlık tipinin seçilmesi daha iyidir.
2. **Birleştirilmiş ilişki (merged relation):** İki varlık tipi ve bağıntı tek bir tabloda birleştirilir. Bu, iki katılım da total olduğunda uygun olabilir.
3. **Çapraz referans ya da bağıntı tablosu:** S ve T'nin birincil anahtarlarını çapraz referanslamak için üçüncü bir R tablosu kurulur.

Hoca bu üç seçeneği şöyle sıraladı. Üçüncü seçenek "ezbere" yoldur ve her zaman mümkündür: ER diyagramında gördüğümüz her şey için bir tablo oluşturarak da doğru bir ilişkisel tasarım yapılabilir. Ama bu verimli değildir: gereksiz tablolar, büyük veritabanlarında kocaman dosyalar, muhtemel veri tekrarı ve sisteme ek yük ortaya çıkar. Birinci seçenek bağıntıyı tek bir nitelikle halleder ve çoğu zaman tercih edilen çözümdür. İkinci seçenek belki en iyisidir, ama yalnız 1:1'de mümkündür ve şartı vardır, bu yüzden nadiren uygulanır.

Yabancı anahtarın total katılımlı tarafa konmasının nedeni NULL'dur. Hoca şu örneği verdi: bir tabloda 100, diğerinde 1000 satır olsun ve aralarında 1:1 bağıntı bulunsun. 100 satırlı taraf bağıntıya total katılıyorsa, 1000 satırlı tablonun yalnız 100 satırı bağıntıda yer alır, 900 satırı almaz. Yabancı anahtar 100 satırlı (total) tarafa konursa hiç NULL görülmez. 1000 satırlı (kısmi) tarafa konursa 900 satırda NULL oluşur. Tabloda NULL istenen bir şey değildir.

Birleştirme seçeneğinin şartları: iki varlığın da bağıntıya total katılması, aksi halde çok sayıda NULL oluşur. Hoca slaytta yazmayan ikinci bir şart daha ekledi: varlıkların nitelik sayısının az olması ya da yalnız bir tarafta nitelik bulunması; yoksa yine çok sayıda NULL oluşabilir.

Bağıntı tablosu seçeneğinde tablonun anahtarı, kavramsal tasarımda bağıntı için belirlenen anahtardır. İki dereceli 1:1 bağıntıda iki taraftan herhangi biri anahtar olmaya yeter, çünkü her kayıt bağıntıda yalnız bir kez geçer ve karşı taraftaki tek bir kayıtla eşleşir.

**COMPANY örneğinde MANAGES:** DEPARTMENT bu bağıntıya total katılır (her departmanın bir yöneticisi vardır). Bu yüzden EMPLOYEE'nin birincil anahtarı DEPARTMENT'a Mgr_ssn olarak eklenir; bağıntının Start_date niteliği de yanına Mgr_start_date olarak yazılır. Alternatif olarak EMPLOYEE'ye "yönettiği departman" diye bir nitelik eklenebilirdi; bu da yanlış olmazdı, ama o zaman departmanda çalışan işçilerden yalnız biri için değer girilir, diğer hepsi NULL olurdu.

### 8.4 Adım 4: İkili 1:N bağıntılar

1:N bağıntıda N tarafındaki varlığa karşılık gelen tablo S olsun. T'nin birincil anahtarı S'ye yabancı anahtar olarak eklenir; yani S, T'ye referans verir. Hoca, bağıntı için ayrı bir tablo kurmanın da mümkün olduğunu ama avantajlı olmadığını söyledi; o durumda tablonun anahtarı N tarafından gelen yabancı anahtardır.

> **Hocanın vurgusu:** 1:N bağıntıda yabancı anahtar mutlaka N tarafına eklenir; 1 tarafına eklenirse iş yürümez, çünkü 1 tarafındaki bir satır birden çok satırla eşleşir ve tek bir nitelikte tutulamaz.

**COMPANY örneğinde:** WORKS_FOR için EMPLOYEE (N tarafı) tablosuna DEPARTMENT'ın birincil anahtarı Dno olarak eklenir. CONTROLS için PROJECT'e Dnum eklenir. SUPERVISION rekürsif bir 1:N bağıntıdır: bir süpervizör birçok kişiyi yönetir. N tarafı yine EMPLOYEE olduğu için aynı tablonun birincil anahtarı EMPLOYEE'ye Super_ssn adıyla yabancı anahtar olarak eklenir; Super_ssn aynı tablonun SSN'sine işaret eder. DEPENDENTS_OF için zayıf varlık kuralı uygulanmıştı; hoca bunun 1:N kuralına da uyduğunu, çünkü N tarafındaki DEPENDENT'a EMPLOYEE'nin anahtarının taşındığını belirtti.

### 8.5 Adım 5: İkili M:N bağıntılar

M:N bağıntı için başka yol yoktur: bağıntı için yeni bir tablo tanımlanmalıdır. Bu tablonun anahtarı, iki taraftan gelen iki yabancı anahtarın birleşimidir. Hoca iki tarafa da birer yabancı anahtar koymayı denemeyi ve bunun neden yürümediğini görmeyi önerdi.

**COMPANY örneğinde:** WORKS_ON M:N olduğu için ayrı bir tablo kurulur: WORKS_ON(Essn, Pno, Hours). Essn EMPLOYEE'ye, Pno PROJECT'e işaret eder; ikisi birlikte birincil anahtardır, bağıntının Hours niteliği de tabloya eklenir.

> **Hocanın vurgusu:** Bu kurallar kolay görünür ama "kolay" denildiğinde çok hata yapılır. Geçmiş yıllarda bu tür dönüşüm sorularında başarı ancak %70-80 civarında kalmış. Kuralların nedenleri iyice anlaşılarak dönüşümleri eksiksiz yapmayı öğrenmek gerekir.

## 9. X–R–Y Şablonu ile Dönüşüm Seçenekleri

Hoca kuralları soyut bir şablonla toparladı (ekrandan, 01:35:00). X varlığının nitelikleri x1 (anahtar) ve x2, Y varlığının nitelikleri y1 (anahtar) ve y2, R bağıntısının niteliği r'dir. Slayttaki gösterimde altı çizili nitelikler birincil anahtar, üstü çizili nitelikler yabancı anahtardır; aşağıda yabancı anahtarlar karşı tablonun adıyla (X ya da Y) yazılmıştır.

**R 1:1 ise:**

```text
1. R(x1, y1, r)   anahtar x1        ya da   R(x1, y1, r)   anahtar y1
   -> Yeni tablo eklendiği için performans ve veri tekrarı yönünden iyi değil.
2. X(x1, x2, Y, r)   Y(y1, y2)
   -> Performans ve veri tekrarı yönünden iyi.
3. X(x1, x2)   Y(y1, y2, X, r)
   -> Performans ve veri tekrarı yönünden iyi.
```

Slayttaki yoruma göre: yalnız X'in var olma bağımlılığı total olsaydı 2. çözüm tercih edilirdi (yabancı anahtar X'e eklendiğinde X'in her satırında bir değer olur, NULL görülmez). Yalnız Y'nin var olma bağımlılığı total olsaydı 3. çözüm tercih edilirdi. İkisi de total ise ya da ikisi de kısmi ise 2 ile 3 arasında fark yoktur; ancak yer kaybı bakımından yabancı anahtar daha küçük olan tabloya eklenir.

Hoca bu son yorumu sayılarla açıkladı: bir tabloda 100, diğerinde 1000 satır olsun ve ikisi de kısmi katılımlı olsun; her iki taraftan 50'şer satır bağıntıda yer alsın. Yabancı anahtar küçük tabloya eklenirse $100 - 50 = 50$ NULL, büyük tabloya eklenirse $1000 - 50 = 950$ NULL görülür.

**R 1:N ise** (Y, N tarafı):

```text
1. Sadece R(x1, y1, r)   anahtar y1
   -> Yeni tablo eklendiği için performans ve veri tekrarı yönünden iyi değil.
2. X(x1, x2)   Y(y1, y2, X, r)
   -> Performans ve veri tekrarı yönünden iyi.
```

Hoca burada iki noktayı vurguladı: yabancı anahtar mutlaka N olan Y tarafına eklenir; ezbere bir bağıntı tablosu kurmak istenirse anahtar mutlaka y1 seçilmelidir, x1 seçilirse olmaz. Bu yol doğrudur ama "iyi bir tasarımcı" yolu değildir. Bağıntının r niteliği de yabancı anahtarın eklendiği tarafa taşınır.

**R M:N ise:**

```text
1. Sadece R(x1, y1, r)   anahtar (x1, y1)
```

## 10. N Dereceli Bağıntılar ve Çok Değerli Nitelikler

### 10.1 Adım 7: N dereceli bağıntılar

Üç (ya da daha çok) dereceli bir bağıntı için her zaman bir tablo oluşturulur; bu kesindir. Tablonun anahtarı, kavramsal tasarımda bağıntının anahtarı için çıkarılan kurala göre eleman sayılarına bağlıdır. Hoca bu kuralı hatırlattı:

- **1:1:1** ise herhangi iki tarafın anahtarı yeterlidir.
- **1:1:N** ise N tarafı ile diğer iki taraftan biri birlikte anahtardır.
- **1:N:N** ise iki N tarafının anahtarları birlikte yeterlidir: 1 tarafından bir örnek alındığında o çift bir kez geçer, bir daha tekrar etmez.
- **M:N:P** ise üçü birden anahtar olmalıdır, çünkü herhangi iki taraf, üçüncü taraf farklı olmak üzere tekrar edebilir.

Slayttaki örnekte SUPPLIER, PROJECT ve PART arasında üçlü SUPPLY bağıntısı (Quantity nitelikli) vardır. SUPPLY tablosu SNAME, PROJNAME ve PARTNO yabancı anahtarlarını ve QUANTITY'yi içerir; eleman sayıları N:N:N olduğunda birincil anahtar bu üç yabancı anahtarın birleşimidir. Slayttaki not: birincil anahtar SUPPLY'ın eleman sayılarına bağlıdır (ekrandan, 01:40:00).

### 10.2 Adım 6: Çok değerli nitelikler

Çok değerli (multi-valued) bir nitelik için yeni bir tablo oluşturulmalıdır. Hoca bunun nedenini sınıfla tartışarak açıkladı. COMPANY örneğinde çok değerli tek nitelik DEPARTMENT'ın Locations niteliğidir. Bir departman birden çok yerde bulunabilir; örneğin İstanbul, Ankara, İzmir ve Van.

**Soru (hocadan sınıfa):** Yeni tablo kurmadan, DEPARTMENT'a bir lokasyon niteliği ekleyip "İstanbul, Ankara, İzmir, Van" diye virgülle ayırarak yazsak olmaz mı?

**Cevap:** Teknik olarak olur: niteliği `VARCHAR(100)` yapıp değerleri yazarız, okuduktan sonra Python ya da Perl ile küçük bir betikle parçalara (token) ayırabiliriz; sistem çökmez. Ama ilişkisel modelin biçimsel bir tanımı vardır ve küme teorisine dayanır; bu tanım değerlerin atomik olmasını ister. Virgüllü yazım bu tanıma ve dolaylı olarak veri bütünlüğüne uygun değildir.

Hoca burada bir yan not da düştü: biçimsel tanıma göre ilişki bir kümedir, satırlar tekil olmalıdır. Ama gerçek sistemler böyle gerçeklenmemiştir; PostgreSQL'de bir tablo oluşturup aynı satırı tekrar tekrar girerseniz, birincil anahtar tanımlanmamışsa, sistem hata vermez.

Atomiklik için her lokasyon ayrı bir satıra yazılırsa (100 İstanbul, 100 Van, 100 İzmir, 100 Ankara gibi) departman numarası tekrar eder ve tek başına anahtar olma özelliğini kaybeder. Anahtar (Dnumber, Dlocation) ikilisi olur. Ama sorun bitmez: her departman için departman adı, Mgr_ssn ve Mgr_start_date de lokasyon sayısı kadar tekrar eder. 5 lokasyonlu bir departmanın adı 5 kez, 10 lokasyonlu bir departmanın adı 10 kez yazılır. Yöneticisi değiştiğinde tekrarlanan bütün satırlardaki Mgr_ssn güncellenmelidir. Bu, büyük bir veritabanı için gereksiz yer ve ek yüktür.

Çözüm, Dnumber ile lokasyonu ayrı bir tabloya, DEPT_LOCATIONS(Dnumber, Dlocation), almaktır. Böylece departmanın yöneticisi değişince yalnız bir kayıt değişir. Bu yüzden çok değerli nitelikler için ayrı tablo oluşturmak "neredeyse elzem"dir.

**Soru:** DEPARTMENT tablosunda Dname de birincil anahtar olsaydı ya da başka bir anahtar olsaydı fark eder miydi; lokasyon tablosuna üçlü bir anahtar mı gerekirdi?

**Cevap:** Hoca, birincil anahtar olarak Dnumber yerine Dname seçilse de sorunun değişmeyeceğini söyledi; aynı departman yine birden çok lokasyonda tekrar eder. İki ayrı birincil anahtarın olmasının da anlamı yoktur. Öğrenci her lokasyona ayrı bir numara verilmesini kastettiğini açıklayınca hoca, bunun küçük dünyayı değiştirdiğini belirtti: o zaman her lokasyondaki birim bir "şube" (section) gibi olur. Her şubenin ayrı bir yöneticisi varsa yöneticiler tekrar etmez ve tasarım işler. Ama burada küçük dünya için verilen karar şudur: departman her yerde aynı departmandır, yalnız lokasyonları farklıdır ve Mgr_ssn departmanın yöneticisidir. Bu durumda tekrar kaçınılmazdır ve lokasyonları ayırmak daha doğrudur.

## 11. EER Yapılarının Dönüşümü

Genişletilmiş ER (EER) modelinde üst tip (supertype) ve alt tipler (subtype) vardı. Alt tiplere ayrılma ayrık (disjoint, d) ya da örtüşmeli (overlap, o) olabilir; alt tiplere katılım total ya da kısmi olabilir. Total ise üst tipteki her varlık mutlaka alt gruplardan birindedir; kısmi ise yalnız bazı varlıklar gruplara ayrılır. Bu dört durumdan yola çıkarak dört seçenek vardır.

### 11.1 Seçenek 8A: Üst sınıf ve alt sınıflar için ayrı tablolar

Üst sınıf C için {k, a1, ..., an} nitelikli ve birincil anahtarı k olan bir L tablosu kurulur. Her alt sınıf $S_i$ için {k} ∪ {$S_i$'nin nitelikleri} nitelikli ve birincil anahtarı k olan bir $L_i$ tablosu kurulur. Bu seçenek her türlü specialization için (total ya da kısmi, ayrık ya da örtüşmeli) çalışır (ekrandan, 02:05:00).

Slayttaki örnek:

```text
EMPLOYEE(SSN, FName, MInit, LName, BirthDate, Address, JobType)
SECRETARY(SSN, TypingSpeed)
TECHNICIAN(SSN, TGrade)
ENGINEER(SSN, EngType)
```

Alt sınıf tablolarının anahtarı, üst tablonun anahtarıdır ve aynı zamanda ona yabancı anahtardır. Hoca bunun nedenini açıkladı: specialization gereği üst tipin bütün nitelikleri alt tipler için de geçerlidir (bir mühendisin de adresi vardır); bir sekreterin ya da teknisyenin bu niteliklerine yabancı anahtar üzerinden ulaşılır. 8A ezbere, en kolay yoldur; daha isabetli bir tasarım için diğer seçeneklere bakılır.

### 11.2 Seçenek 8B: Yalnız alt sınıflar için tablolar

Katılım total ise üst tipteki bütün varlıklar alt gruplardan en az birinde bulunur (ayrık ise birinde, örtüşmeli ise birden çoğunda). O zaman üst tip için ayrı tablo gerekmez; üst tipin nitelikleri her alt sınıf tablosuna taşınır. Slayttaki örnekte araçlar CAR ve TRUCK alt sınıflarına ayrılmış; Vehicle ID, Price ve License Plate numarası gibi üst tip nitelikleri iki tabloya da taşınmış, her tablo kendi özel niteliklerini almıştır.

### 11.3 Seçenek 8C: Tek tablo ve tek tür niteliği

8C ve 8D'de bütün hiyerarşi tek bir tabloyla temsil edilir. 8C ayrık (disjoint) specialization için geçerlidir; katılım total ya da kısmi olabilir. Üst tipin ve bütün alt tiplerin nitelikleri tek bir EMPLOYEE tablosuna taşınır ve bir tür niteliği (JobType) eklenir. JobType'ın değeri rollerden biridir: sekreter, teknisyen ya da mühendis.

Bu niteliğe göre hangi alt tip niteliklerinin anlamlı olduğu belirlenir: sekreter için TypingSpeed, teknisyen için TGrade, mühendis için EngType. Teknisyen olan bir satırda diğer alt tiplerin nitelikleri mutlaka NULL olmalıdır. TGrade de NULL olabilir; bu, o teknisyenin derecesinin bilinmediği anlamına gelir. Diğer tiplerin satırlarında ise TGrade zaten bir anlam ifade etmez.

### 11.4 Seçenek 8D: Tek tablo ve birden çok bayrak

Örtüşmeli (overlap) durumda tek bir tür niteliği yetmez, çünkü bir varlık birden çok alt tipte olabilir. Bu yüzden her alt tip için bir mantıksal (Boolean) bayrak (flag) tanımlanır. Slayttaki PART örneğinde MFlag ve PFlag kullanılmıştır. Bayrak doğru (true) ise o grubun nitelikleri etkindir; bunlar yine NULL olabilir, ama bu bilinmediği anlamına gelir. Bayrak yanlış ise parça o grupta değildir ve o niteliklerin NULL olması gerekir.

8C ve 8D tasarımlarında çok sayıda NULL oluşması riski vardır. Bu yüzden duruma göre 8A ve 8B tasarımları tercih edilebilir.

### 11.5 Adım 9: Paylaşılan alt sınıflar ve kapsamlı örnek

Paylaşılan alt sınıf (shared subclass), örneğin STUDENT_ASSISTANT, birden çok sınıfın alt sınıfıdır (çoklu kalıtım). Bu durumda da Adım 8'deki seçenekler, aynı kısıtlarla uygulanabilir (ekrandan, 02:10:00). Slayttaki PERSON hiyerarşisinin dönüşümü şöyledir:

```text
PERSON(SSN, Name, BirthDate, Sex, Address)
EMPLOYEE(SSN, Salary, EmployeeType, Position, Rank, PercentTime,
         RAFlag, TAFlag, Project, Course)
ALUMNUS(SSN)
ALUMNUS_DEGREES(SSN, Year, Degree)
STUDENT(SSN, MajorDept, GradFlag, UndergradFlag, DegreeProgram,
        Class, StudAssistFlag)
```

- PERSON'ın altındaki EMPLOYEE, ALUMNUS ve STUDENT için ayrı tablolar kurulmuştur.
- EMPLOYEE'nin altındaki STAFF, FACULTY ve STUDENT_ASSISTANT ayrık (disjoint) olduğu için 8C uygulanmış ve EmployeeType eklenmiştir.
- STUDENT_ASSISTANT'ın altındaki RESEARCH_ASSISTANT ve TEACHING_ASSISTANT örtüşmeli olduğu için 8D uygulanmış, RAFlag ve TAFlag eklenmiştir.
- ALUMNUS'un Degrees niteliği çok değerli olduğu için ALUMNUS_DEGREES tablosuna ayrılmış; SSN, Year ve Degree birlikte birincil anahtar olmuştur.
- STUDENT'ın altındaki GRADUATE_STUDENT ve UNDERGRADUATE_STUDENT için 8D (GradFlag, UndergradFlag) uygulanmış, STUDENT_ASSISTANT olma durumu da StudAssistFlag ile gösterilmiştir. Hoca, bir öğrencinin hem lisansüstü hem lisans öğrencisi olamayacağını, buna rağmen burada bayrak kullanıldığını not etti.

Hoca, her şey için ayrı bir tablo yapmanın en kolay yol olduğunu, ama "en az tabloyla gerçekleyin" denirse 8B, 8C ve 8D'nin uygulanıp uygulanamayacağının düşünülmesi gerektiğini söyledi. Total katılım varsa 8B kolaydır. Bu seçimlerde de NULL'ların çok fazla olması tasarımı zayıflatabilir.

## 12. Gemi Takibi Örneği ve Diğer Örnekler

> **Hocanın vurgusu:** Bu tip dönüşüm problemleri kolay olduğu için hafife alınır ve en çok puan kaybedilen yerler olur. Örnekler, şekle bakmadan kurallar akılda uygulanarak çalışılmalıdır.

### 12.1 SHIP_TRACKING ER şeması

Derste ayrıntılı çözülen örnek, gemi takibi veritabanıdır (ekrandan, 02:15:00). ER şemasında şunlar vardır:

- **SHIP** (güçlü): SName (anahtar), Owner.
- **SHIP_TYPE** (güçlü): Type (anahtar), Tonnage, Hull.
- **STATE/COUNTRY** (güçlü): Name (anahtar), Continent.
- **SEA/OCEAN/LAKE** (güçlü): Name (anahtar).
- **SHIP_MOVEMENT** (zayıf): Timestamp (kısmi anahtar; Date ve Time bileşenleri), Longitude, Latitude. Tanımlayıcı bağıntı HISTORY (SHIP 1 : N SHIP_MOVEMENT).
- **PORT** (zayıf): PName (kısmi anahtar). Tanımlayıcı bağıntı IN (PORT N : 1 STATE/COUNTRY). PORT ayrıca ON bağıntısıyla (N : 1) SEA/OCEAN/LAKE'e bağlıdır.
- **VISITS** (zayıf varlık): StartDate (kısmi anahtar), EndDate. Tanımlayıcı bağıntı VISITS üçlüdür: SHIP (N), PORT (N), VISITS varlığı (1).
- **TYPE** bağıntısı: SHIP N : 1 SHIP_TYPE. **HOME_PORT** bağıntısı: SHIP N : 1 PORT.

### 12.2 Dönüşüm

Hoca dönüşümü kuralları sırayla uygulayarak yaptı:

- SHIP, SHIP_TYPE, STATE/COUNTRY ve SEA/OCEAN/LAKE güçlü olduğu için her birine bir tablo kurulur.
- SHIP_MOVEMENT zayıftır; SHIP'in anahtarı SName yabancı anahtar olarak gelir ve kısmi anahtar Timestamp ile birlikte birincil anahtarı oluşturur. Timestamp bileşik olduğu için Date ve Time ayrı yazılır: SHIP_MOVEMENT(SName, Date, Time, Longitude, Latitude), birincil anahtar (SName, Date, Time).
- PORT zayıftır; sahibi STATE/COUNTRY'dir, onun anahtarı PORT'a gelir. PORT'un birincil anahtarı (PName, STATE/COUNTRY'nin Name niteliği) olur.
- SHIP için: SName birincil anahtardır. SHIP, TYPE bağıntısında N tarafındadır; SHIP_TYPE'ın anahtarı Type yabancı anahtar olarak gelir. SHIP, HOME_PORT bağıntısında da N tarafındadır; PORT'un anahtarı (PName ve ülke adı) yabancı anahtar olarak gelir. Sonuçta SHIP: SName, Owner, Type, PName ve ülke adı.
- VISITS üç dereceli olduğu için mutlaka bir tablo kurulur. Eleman sayıları N, N, 1 olduğu için N taraflarının (SHIP ve PORT) anahtarları alınır: SName, PName ve ülke adı. Ama bu yeterli değildir: VISITS aynı zamanda zayıf bir varlıktır ve tanımlayıcı bağıntısı üç derecelidir. Kısmi anahtar StartDate de birincil anahtara eklenir.

Derste ekranda görülen sonuç tablolar (ekrandan, 02:20:00):

```text
SHIP_TYPE[ Type, Tonnage, Hull ]                       PK: Type
VISITS[ scName, Pname, Sname, startDate, EndDate ]      PK: (scName, Pname, Sname, startDate)
```

<!-- BELİRSİZ: SHIP, PORT, SHIP_MOVEMENT, STATE/COUNTRY ve SEA/OCEAN/LAKE tablolarının slayttaki tam yazımı kareye girmedi; yukarıdaki nitelik listeleri hocanın sözlü anlatımından kuruldu. PORT'un ON bağıntısı (SEA/OCEAN/LAKE'e yabancı anahtar) derste ayrıca konuşulmadı. -->

Hoca bu örneğin ilginç yanını vurguladı: şimdiye kadar zayıf bir varlığı güçlüsüne bağlayan bağıntı hep iki dereceliydi; burada üç derecelidir. Bu yüzden VISITS'in belirleyicileri iki güçlü taraftan (gemi ve liman) gelen anahtarlar ile kendi ayırt edici niteliğidir. Bu tasarımla bir geminin ziyaret ettiği limanlar ve konumları takip edilebilir. Hoca, uçak rezervasyonu ve gemi takibi gibi örneklerin çok gerçekçi olduğunu, bir şeyin konumunu takip etmek isteyen başka projelerde şablon olarak kullanılabileceğini, örneklerle doğrulanıp iyileştirilebileceğini söyledi.

### 12.3 Diğer örnekler

Slaytlarda başka örnekler de vardı; hoca bunları yapmayı öğrencilere bıraktı:

- Kitap örneğinde BOOK, ayrık alt tiplere (REFERENCE_BOOK ve TEXT) ayrılmış ve üçü için ayrı tablo tanımlanmıştı. Hoca TEXT tablosunun birincil anahtarını tartıştı ve slayttaki "birincil anahtara dikkat" notunda büyük bir sorun görmediğini söyledi. Aynı örnekte kütüphanenin katında bulunan koridor gibi zayıf varlıkların güçlüsünün, iki çizgili (tanımlayıcı) bağıntıdan bulunacağını gösterdi. <!-- BELİRSİZ: bu örneğin şeması ve tabloları kareye girmedi; TEXT tablosunun birincil anahtarı altyazıda "Semester, Course" ve "ISBN" olarak iki farklı biçimde geçiyor. -->
- Example-2'de bir üniversite veritabanının UML sınıf diyagramı (PERMIT, STUDENT, DEPT, ENROLL, SECTION, COURSE) ve iki farklı ilişkisel dönüşümü verilmiştir (ekrandan, 02:20:00). Birinci dönüşüm: PERMIT(PermitId, LicensePlate, CarModel, StudentId), STUDENT(SId, SName, GradYear, MajorId), DEPT(DId, DName), ENROLL(EId, Grade, StudentId, SectionId), SECTION(SectId, YearOffered, Prof, CourseId), COURSE(CId, Title, DeptId). İkinci dönüşümde PERMIT'in anahtarı StudentId, DEPT'in anahtarı DName ve ENROLL'ün anahtarı (StudentId, SectionId) olmuştur.

## 13. İlişkisel Cebire Giriş

### 13.1 SQL ve ilişkisel cebir

SQL bir sorgulama dilidir. Bir programlama dilindeki gibi değişken ve döngü yazarak bir işin nasıl yapılacağını değil, ne istendiğini bildirir (declarative). Bu yüzden çok avantajlı, endüstri standardı bir dildir. İlişkisel cebir (relational algebra, RA) ise resmî bir söz dizimi olmayan, ama hayali de olmayan bir dildir: yazılan SQL arka planda ilişkisel cebire dönüştürülür, bir ilişkisel cebir ağacında temsil edilir ve orada optimize edilir. İlişkisel cebir SQL'in sisteme bakan tarafıdır; bu yüzden SQL yazabilmek için önce ilişkisel cebiri anlamak isabetli bir başlangıçtır.

Slayttaki maddeler (ekrandan, 02:30:00):

- RA'nın gücü SQL'e benzerdir.
- RA'nın resmî bir söz dizimi yoktur; SQL ise endüstri standardı bir dildir.
- RA görev odaklı (procedural), SQL sonuç odaklı (declarative) bir sorgu dilidir.
- VTYS, SQL'i yürütmek için RA'ya çevirir.
- Bir RA sorgusu, tablolar ve işleçler için düğümler içeren bir sorgu ağacı (query tree) olarak ifade edilebilir. Sorgu ağacı yürütme sırasını gösterir ve yürütmede ve optimizasyonda kullanılır.

Hoca, VTYS'nin SQL'i önce sözdizimi ve dilbilgisi denetiminden geçirdiğini, ardından ilişkisel cebire dönüştürüp optimize ederek yürüttüğünü anlattı. Optimizasyon veritabanı sistemlerinin en karmaşık ve kritik tarafıdır ve ayrı bir ders konusudur. Sorgu ağacında yapraklarda tablolar, onların üzerinde işleçler vardır; dalları aşağıda, kökü yukarıda bir ağaç düşünülür. Kayıtlar işleçlerden ("filtrelerden") geçerek yukarı çıkar ve sonuç kümesi kökten çıkar. SQL'de yürütme sırası bu kadar ayrıntılı görünmez; ilişkisel cebir ağacında ise açıkça görünür. RA, SQL kadar bildirimsel değildir; sistemin hangi dosyaları açıp hangi algoritmaları kullandığını göstermese de işin adım adım nasıl döndüğünü daha yordamsal biçimde ifade eder.

### 13.2 İşleçler

Tek tablo işleçleri:

- **Seçim (select), $\sigma$:** yatay seçim; bazı satırları seçer.
- **İzdüşüm (project), $\pi$:** dikey seçim; bazı nitelikleri seçer.
- **Sıralama (sort):** çok kullanılmayacak.
- **Yeniden adlandırma (rename), $\rho$:** özellikle tabloları yeniden adlandırmak için.
- **Genişletme (extend):** tabloya yeni bir nitelik eklemek; daha çok veri tanımlamaya bakan, nadiren kullanılan bir işlem.
- **Kümeleme (aggregate) fonksiyonları:** tek tabloda çalıştıkları için bu gruptadır.

Kümeleme fonksiyonları bir tablonun belli bir nitelik ya da nitelik grubu üzerinde MIN, MAX, SUM, COUNT ve AVG gibi istatistiksel değerleri hesaplar. Bütün tablo üzerinde çalışılıyorsa notasyonda bir "süslü F" işaretinin sağına fonksiyon listesi (fonksiyon adı ve uygulandığı nitelik) yazılır. Gruplama (GROUP BY) yapılıyorsa F'nin soluna gruplama nitelikleri yazılır: tablo bu niteliğin değerlerine göre alt gruplara ayrılır ve fonksiyon her grup için ayrı çalıştırılır. Hoca bunların örneklerle netleşeceğini söyledi.

İki tablo işleçleri (ekrandan, 02:35:00):

- Birleşim (union): $\cup$
- Kesişim (intersection): $\cap$
- Fark (set difference): $-$
- Bölme (division): $\div$
- Kartezyen çarpım (product): $\times$
- Theta-join: $\bowtie_p$
- Natural join: $*$ veya $\bowtie$
- Semi-join: $\ltimes$
- Anti-join: $\triangleright$
- Full outer join, left outer join, right outer join: kenarlarına çizgi eklenmiş $\bowtie$ işaretleri (sırasıyla iki yanda, solda ve sağda)

Birleşim, kesişim ve fark küme işlemleridir; bunlar için iki tablonun uyumlu (compatible) olması gerekir. Hoca, bölme (division) işleminin anlaşılmasının ve kullanılmasının biraz zor olduğunu, asıl zorluğun hangi sorguda hangi işlecin kullanılacağını bilmek olduğunu ve bunun meleke gerektirdiğini söyledi. Kartezyen çarpım ve join'lerin farklı versiyonları arasında ince farklar vardır. Notasyonların iyi öğrenilmesi istendi: evrensel bir standart olmasa da çoğu kitapta bu işaretler kullanılır, sınavda da bu işaretlerle yazmak daha kullanışlıdır.

### 13.3 Seçim işlemi ($\sigma$)

> **Hocanın vurgusu:** İlişkisel cebirdeki seçim yatay seçimdir; SQL'deki SELECT ise dikey seçime karşılık gelir. İkisi karıştırılmamalı.

Notasyon $\sigma_p(r)$'dir. Seçimin hangi satırları alacağını bir yüklem (predicate) p belirler. Yüklem, tablonun bir ya da birden çok niteliği üzerinde bir şarttır. Bu şart AND, OR ve NOT ile birleştirilmiş terimlerden oluşabilir. Her terim iki nitelik arasında ya da bir nitelik ile bir sabit arasında bir karşılaştırmadır. Sonuç, r'nin p'yi sağlayan satırlarından oluşan bir alt kümedir. Hoca bunu genel cebire benzetti: gerçel sayılar üzerinde toplama ve çarpma yapıldığı gibi, burada da kümeler üzerinde yüklemler ve işlemler kullanılır.

Slayttaki örnek "Örnek Sorular" bölümünde çözülmüştür (ekrandan, 02:40:00).

### 13.4 İzdüşüm işlemi ($\pi$)

İzdüşümde tablo adı ve izdüşümü alınacak nitelikler yazılır; tablo dikey olarak "budanır". Seçim tabloyu yatay bir filtreden geçirir, izdüşüm ise dikey olarak daraltır. Slayttaki örnekte dört satırlı bir tablonun A ve C nitelikleri üzerine izdüşümü alındığında sonuç üç satır olmuştur: (α, 1), (β, 1), (β, 2). Satır sayısının azalmasının nedeni, ilişkisel cebirin küme tabanlı olması ve tekrar eden satırları elemesidir. Gerçek bir sistemde ise (birincil anahtar tanımlanmamışsa) aynı satır istendiği kadar tekrar yazılabilir. <!-- BELİRSİZ: izdüşüm, birleşim ve fark örneklerinin tabloları kareye girmedi; sonuç değerleri altyazıdan alındı. -->

### 13.5 Birleşim, kesişim ve fark

Birleşim ($r \cup s$) için iki tablonun uyumlu olması gerekir: nitelik sayıları ve domainleri, yani şemaları uyuşmalıdır. Sonuç, r'de ya da s'de olan satırlardır. Slayttaki örnekte 3 ve 2 satırlı iki tablonun birleşiminden, tekrar eden bir satır çıkarıldığı için 5 değil 4 satır elde edilmiştir. Kesişimde ($r \cap s$) hem r'de hem s'de olan satırlar seçilir.

Slaytta, bu işlemlerin başka işlemlerle de ifade edilebileceği not edilmiştir: $r \cap s = r - (r - s)$.

Fark ($r - s$): r'de olup s'de olmayan satırlardır. Slayttaki örnekte (α, 1) r'de var, s'de yok, sonuca girer; (α, 2) iki tabloda da var, girmez; (β, 1) sonuca girer.

### 13.6 Yeniden adlandırma ($\rho$)

Yeniden adlandırma join yaparken bazen gerekir; notasyonda tablo, niteliğin eski adı ve yeni adı yazılır. Slayttaki örnekte babalık (Paternity) ve annelik (Maternity) tablolarındaki father ve mother nitelikleri parent olarak yeniden adlandırılmış, sonra iki tablo parent altında birleşim ile toplanmıştır. Hoca, biçimsel tanımda uyumluluk için nitelik adlarının aynı olmasının şart olmayabileceğini, domainlerin uyumlu olmasının yeterli olduğunu düşündüğünü söyledi.

### 13.7 Kartezyen çarpım ($\times$)

Kartezyen çarpım, bir tablonun her satırını diğer tablonun bütün satırlarıyla eşleştirir. Tanım (ekrandan, 02:45:00):

$$r \times s = \{\, t\,q \mid t \in r \wedge q \in s \,\}$$

Yani t'nin r'den, q'nun s'den gelmesi dışında hiçbir şart yoktur; t ile q yan yana getirilir. Sonucun satır sayısı iki tablonun satır sayılarının çarpımıdır: $|r \times s| = |r| \cdot |s|$. Slayttaki örnek "Örnek Sorular" bölümünde çözülmüştür.

### 13.8 Theta-join

Kartezyen çarpım tablosunu anlamlı satırları bırakacak bir filtreden geçirmek join'dir. Theta-join türetilmiş bir işleçtir (ekrandan, 02:50:00):

$$r_1 \bowtie_p r_2 = \sigma_p(r_1 \times r_2)$$

p eşitliklerin birleşimi (conjunction) ise buna equi-join denir. Join yüklemi çoğu zaman bir yabancı anahtar ile bir birincil anahtarın eşitliği üzerine kurulur, çünkü küçük dünya zaten bu bağlantılarla şekillendirilmiştir. Hoca derse, join türlerinin ve sorgularda kullanımlarının bir sonraki derste işleneceğini söyleyerek son verdi. Semi-join ve anti-join'in biraz daha dikkat gerektirdiğini, bölmenin zor olduğunu belirtti ve bunlara ve kümeleme fonksiyonlarına önceden bakılmasını önerdi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Öğrencilerin derslere kaydını ve derslerde benimsenen kitapları tutan şu ilişkiler için ilişkisel şema diyagramını çizin (yabancı anahtarları bulun): STUDENT(SSN, Name, Major, Bdate), COURSE(Course#, Cname, Dept), ENROLL(SSN, Course#, Quarter, Grade), BOOK_ADOPTION(Course#, Quarter, Book_ISBN), TEXT(Book_ISBN, Book_Title, Publisher, Author).

> **Çözüm (derste verildi):** ENROLL.SSN → STUDENT.SSN; ENROLL.Course# → COURSE.Course#; BOOK_ADOPTION.Course# → COURSE.Course#; BOOK_ADOPTION.Book_ISBN → TEXT.Book_ISBN; Quarter hiçbir yere işaret etmez. ENROLL'ün birincil anahtarı (SSN, Course#, Quarter) olmalıdır, çünkü öğrenci kaldığı dersi başka dönem tekrar alabilir. BOOK_ADOPTION'ın birincil anahtarı (Course#, Quarter) olmalıdır, çünkü bir ders bir dönemde tek resmî kitap benimser ama aynı kitap farklı dönemlerde kullanılabilir.

**Soru 2** (derste sözlü, 00:44:47): COMPANY veritabanında WORKS_ON tablosundan (999887777, 10, 10.0) satırı silinirse hangi kısıt ihlal edilir, sistem nasıl cevap verir?

> **Çözüm (derste verildi):** Domain ihlali yoktur (yeni değer eklenmiyor). Anahtar ve varlık bütünlük ihlali yoktur (yeni kayıt yok). İma bütünlük ihlali, silinen satıra başka bir tablo referans veriyorsa olur; ama WORKS_ON'a referans veren tablo yoktur. WORKS_ON'un yabancı anahtarları EMPLOYEE ve PROJECT'e işaret eder; buradan bir değer çıkarmak onlara zarar vermez. Sonuç: ihlal yoktur, silme yapılır.

**Soru 3** (derste sözlü, 00:47:55): Aynı satırda Pno 10'dan 9'a güncellenirse, yani çalışan 10 yerine 9 numaralı projede çalışsın denirse, ihlal olur mu?

> **Çözüm (derste verildi):** Domain, anahtar ve varlık bütünlük ihlali yoktur (değer NULL olmadı). Ama Pno bir yabancı anahtardır ve PROJECT tablosunda 9 numaralı proje yoktur (projeler 1, 2, 3, 10, 20, 30). İma bütünlük ihlal edilir ve güncelleme reddedilir (reject). Var olmayan bir şeye işaret edildiği için başka bir seçenek yoktur.

**Soru 4** (derste sözlü, 00:49:09): PROJECT tablosundan 20 numaralı proje silinirse ne olur?

> **Çözüm (derste verildi):** PROJECT'e EMPLOYEE ve DEPARTMENT referans vermez, WORKS_ON verir. WORKS_ON'da Pno = 20 olan satırlar (333445555, 987654321 ve 888665555 çalışanlarına ait üç satır; sayım python ile kontrol edildi) etkilenir. Bunların akıbetini WORKS_ON'un yabancı anahtar tanımı belirler: `ON DELETE SET DEFAULT` ise varsayılan projeye bağlanırlar, CASCADE ise silinirler, RESTRICT ise silme reddedilir. `ON DELETE SET NULL` denemez, çünkü Pno WORKS_ON'un birincil anahtarının parçasıdır ve NULL yapılırsa varlık bütünlüğü ihlal edilir; sistem hata verir.

**Soru 5** (derste sözlü, 00:51:01): EMPLOYEE tablosundan bir satır, örneğin SSN'si 123456789 olan John Smith silinirse ne olur?

> **Çözüm (derste verildi):** Bir öğrenci, DEPENDENT'ta bu çalışana ait kayıtlar varsa hata alınabileceğini söyledi. Silinen çalışana referans veren yabancı anahtarlar tek tek incelenir:
>
> - DEPENDENT.Essn: çalışanın üç bakmakla yükümlü olduğu kişi kaydı vardır. Gerçekçi tanım CASCADE'dir, çünkü aile fertlerinin başka bir çalışana atanması anlamsızdır; üç satır da silinir. DEPENDENT'a referans veren başka tablo olmadığı için zincir burada biter.
> - DEPARTMENT.Mgr_ssn: 123456789'u yönetici olarak gösteren departman yoktur; ihlal yoktur.
> - WORKS_ON.Essn: çalışan iki projede (1 ve 2) çalışmaktadır. Bu iki satırın akıbetini WORKS_ON'daki yabancı anahtar tanımı belirler: CASCADE ise silinir, SET DEFAULT ise başka bir kişiye atanır, RESTRICT ise silme reddedilir.
> - EMPLOYEE.Super_ssn (kendine referans; bunu bir öğrenci buldu): bu satırın kendi Super_ssn'si (333445555) silmeyi etkilemez. Önemli olan 123456789'u süpervizör olarak gösteren başka satır olup olmadığıdır; yoktur. Olsaydı yabancı anahtar tanımına göre SET NULL, REJECT ya da SET DEFAULT uygulanırdı. Örneğin süpervizörü olmayan en üst yönetici (SSN 888665555) varsayılan yapılabilirdi.

**Soru 6** (derste sözlü, 01:41:31): DEPARTMENT'ın çok değerli Locations niteliği için yeni tablo kurmadan, DEPARTMENT'a bir lokasyon niteliği ekleyip değerleri virgülle yazsak olur mu?

> **Çözüm (derste verildi):** Teknik olarak yazılabilir ve sonra betikle ayrıştırılabilir, ama ilişkisel modelin biçimsel tanımı atomik değer ister. Her lokasyon ayrı satıra yazılırsa anahtar (Dnumber, Dlocation) olur; Dname, Mgr_ssn ve Mgr_start_date lokasyon sayısı kadar tekrar eder ve yönetici değişince bütün kopyalar güncellenmelidir. Doğru çözüm DEPT_LOCATIONS(Dnumber, Dlocation) tablosudur.

**Soru 7** (ekrandan, 02:15:00): SHIP_TRACKING ER şemasını ilişkisel modele dönüştürün.

> **Çözüm (derste verildi, ayrıntı için 12. bölüm):** Güçlü varlıklar (SHIP, SHIP_TYPE, STATE/COUNTRY, SEA/OCEAN/LAKE) için birer tablo; SHIP_MOVEMENT(SName, Date, Time, Longitude, Latitude), birincil anahtar (SName, Date, Time); PORT'un birincil anahtarı (PName, ülke adı); SHIP'e Type ile HOME_PORT için PORT anahtarı yabancı anahtar olarak eklenir; VISITS[scName, Pname, Sname, startDate, EndDate], birincil anahtar (scName, Pname, Sname, startDate).

**Soru 8** (ekrandan, 02:40:00): Aşağıdaki r ilişkisi için $\sigma_{A=B \wedge D>5}(r)$ sonucunu bulun.

```text
A  B  C   D
α  α  1   7
α  β  5   7
β  β  12  3
β  β  23  10
```

> **Çözüm (derste verildi):** Satırlar tek tek denetlenir. 1. satırda A = B = α ve D = 7 > 5; sağlar. 2. satırda A ≠ B; sağlamaz. 3. satırda A = B ama D = 3; sağlamaz (hoca önce bu satırı seçti, bir öğrencinin uyarısıyla düzeltti). 4. satırda A = B = β ve D = 10 > 5; sağlar. Sonuç iki satırdır: (α, α, 1, 7) ve (β, β, 23, 10). Python ile kontrol edildi.

**Soru 9** (derste sözlü, 02:40:58): A ve C nitelikleri üzerine izdüşüm alındığında dört satırlı tablo neden üç satıra düştü?

> **Çözüm (derste verildi):** Öğrenciler "tekrarlar" diye cevap verdi. İlişkisel cebir küme tabanlı olduğu için izdüşümde aynı olan satırlar tek satıra iner.

**Soru 10** (ekrandan, 02:45:00): r(A, B) = {(α, 1), (β, 2)} ve s(C, D, E) = {(α, 10, a), (β, 10, a), (β, 20, b), (γ, 10, b)} için $r \times s$'yi bulun.

> **Çözüm (derste verildi):** r'nin her satırı s'nin dört satırıyla eşleştirilir; $2 \cdot 4 = 8$ satır çıkar (python ile kontrol edildi):
>
> ```text
> A  B  C  D   E
> α  1  α  10  a
> α  1  β  10  a
> α  1  β  20  b
> α  1  γ  10  b
> β  2  α  10  a
> β  2  β  10  a
> β  2  β  20  b
> β  2  γ  10  b
> ```

**Soru 11** (ekrandan, 02:50:00): Employees(Employee, Project) = {(Smith, A), (Black, A), (Black, B)} ve Projects(Code, Name) = {(A, Venus), (B, Mars)} tablolarının kartezyen çarpımındaki "Smith, A, B, Mars" satırı bir anlam ifade eder mi? Anlamlı sonucu nasıl elde ederiz?

> **Çözüm (derste verildi):** Kartezyen çarpım $3 \cdot 2 = 6$ satırdır. "Smith, A, A, Venus" satırı Smith'in A projesinde çalıştığını ve A projesinin adının Venus olduğunu söyler; anlamlıdır. "Smith, A, B, Mars" ise Smith'in A projesindeki çalışmasını ilgisiz bir projenin adıyla yan yana koyar; anlamı yoktur. Bu satırları elemek için $Project = Code$ yüklemi kullanılır: $Employees \bowtie_{Project=Code} Projects$ sonucu (Smith, A, A, Venus), (Black, A, A, Venus), (Black, B, B, Mars) satırlarıdır (python ile kontrol edildi). Burada Project, Code'a işaret eden bir yabancı anahtardır.

## Dersin Toparlaması

Bu derste ilişkisel model tamamlandı. Önce sistemin sağladığı üç temel kısıt (anahtar, varlık bütünlük, ima bütünlük) ve bunların SQL DDL ile, `ON DELETE` / `ON UPDATE` seçenekleri dahil, nasıl tanımlandığı görüldü. Ardından INSERT, DELETE ve UPDATE işlemlerinin hangi kısıtları ihlal edebileceği COMPANY veritabanı üzerinde örneklerle incelendi. Tepkilerin (RESTRICT, CASCADE, SET NULL, SET DEFAULT) gerçek hayata uygun ve birbirini bozmayacak şekilde seçilmesi gerektiği vurgulandı. Dersin ikinci büyük bölümü ER ve EER diyagramlarından tablolara geçişti: güçlü ve zayıf varlıklar, 1:1, 1:N, M:N ve N dereceli bağıntılar, çok değerli nitelikler ve specialization için 8A–8D seçenekleri. Bunların hepsinde ortak ölçüt, gereksiz tablo ve NULL üretmeyen, veri tekrarını azaltan tasarımı seçmekti.

Son bölümde SQL'in sisteme bakan yüzü olan ilişkisel cebire giriş yapıldı: sorgu ağacı, tek ve iki tablo işleçleri, seçim, izdüşüm, küme işlemleri, yeniden adlandırma, kartezyen çarpım ve theta-join. Bir sonraki derste join türleri tanımlanacak ve sorgularda nasıl kullanıldıkları görülecek; ilişkisel cebir sorgulamaya ilk adım olacak, ardından SQL'e geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
