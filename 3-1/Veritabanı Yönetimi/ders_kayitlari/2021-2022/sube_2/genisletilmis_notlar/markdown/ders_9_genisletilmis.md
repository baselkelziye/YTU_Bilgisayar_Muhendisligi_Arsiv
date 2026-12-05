# Ders 9 Genişletilmiş Notu: JDBC ile Java'dan PostgreSQL'e Bağlanma (Statement, PreparedStatement, ResultSet)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Çerçevesi ve Örnek Veritabanı
- 2. Önceki Laboratuvarın Tekrarı: GROUP BY ve HAVING
- 3. İstemci-Sunucu Yapısı ve JDBC
- 4. Sürücüyü Projeye Eklemek ve Bağlantı Kurmak
- 5. Statement ile Sorgu Çalıştırmak
- 6. ResultSet ve next() Metodu
- 7. Benzer Statement Örnekleri
- 8. PreparedStatement
- 9. Hata Yönetimi: throws ve try-catch
- 10. Arayüzlü Örnek Uygulama
- 11. executeUpdate, Autocommit ve Üst Veri
- Örnek Sorular

## 1. Oturumun Çerçevesi ve Örnek Veritabanı

Bu kayıt dersin laboratuvar oturumudur. Şimdiye kadar sorgular pgAdmin 4'ün sorgu editöründe yazılıp sonuçlar alttaki tabloda görülüyordu. Bu oturumda aynı işin bir programlama dilinin içinden nasıl yapılacağı gösterildi. Bir programlama dilinin esnekliği (döngüler, koşullar, kullanıcıdan girdi alma, arayüz) veritabanıyla birleştirilince çok daha güçlü uygulamalar yazılabilir. Ama pgAdmin'de çalışan veritabanı ile derlenip çalıştırılan bir program arasında kendiliğinden bir bağlantı yoktur; bu bağlantıyı kurmanın yolu Java dilinde JDBC ile gösterildi.

Örnekler PostgreSQL 14 üzerindeki `company_db` veritabanında yapıldı (ekrandan, 00:15:00). Tabloların şeması ekranda açık tutuldu:

| Tablo | Sütunlar (`*` anahtar) | Ne tutar |
|---|---|---|
| DEPARTMENT | DNAME*, DNUMBER*, MGRSSN*, MGRSTARTDATE | Şirketin departmanları |
| DEPT_LOCATIONS | DNUMBER*, DLOCATION* | Departmanların bulunduğu yerler |
| EMPLOYEE | FNAME, MINIT, LNAME, SSN*, BDATE, ADDRESS, SEX, SALARY, SUPERSSN, DNO | Çalışanlar |
| PROJECT | PNAME*, PNUMBER*, PLOCATION, DNUM* | Şirketin yürüttüğü projeler |
| WORKS_ON | ESSN*, PNO*, HOURS | Hangi çalışanın hangi projede kaç saat çalıştığı |
| DEPENDENT | ESSN*, DEPENDENT_NAME*, SEX, BDATE, RELATIONSHIP | Çalışanların aile bilgileri |

Java tarafı Eclipse IDE'de, `Lab5` adlı bir projede yazıldı (ekrandan, 00:25:00).

## 2. Önceki Laboratuvarın Tekrarı: GROUP BY ve HAVING

Konuya geçmeden önce birkaç hafta önceki laboratuvardan bir soru tekrar çözüldü: "Ortalama 30 saatten fazla çalışılan projelerin isimlerini alfabetik olarak listeleyen sorguyu yazınız." (ekrandan, 00:20:00)

Çözüm adım adım şöyle kuruldu:

- İstenen şey proje isimleri olduğu için `SELECT pname` yazılır. Proje isimleri PROJECT tablosundadır.
- "30 saatten fazla" koşulu için çalışma saati gerekir; bu bilgi WORKS_ON tablosundaki HOURS sütunundadır. Dolayısıyla iki tablo kullanılır.
- İki tablo kullanıldığına göre birleştirilmeleri gerekir. Ortak alan proje numarasıdır: PROJECT'te `pnumber`, WORKS_ON'da `pno`. Koşul `WHERE pnumber = pno`.
- WORKS_ON'da bir proje için birden fazla satır vardır. Örneğin 61 numaralı projede birkaç çalışan 40'ar saat çalışmıştır, başka projelerde 30 gibi değerler vardır. Soru her projenin bu satırlarının ortalamasından söz ediyor. Bu yüzden projeye göre gruplanır: `GROUP BY pname`.
- Ortalama koşulu `WHERE`'den sonra `AVG` ile yazılamaz. Toplama fonksiyonu içeren koşul gruplamadan sonra `HAVING` ile yazılır: `HAVING avg(hours) > 30`.
- Alfabetik sıralama için `ORDER BY pname` eklenir. Varsayılan sıralama zaten artandır (alfabetik); ters sıra istenseydi `DESC` yazılırdı.

```sql
SELECT pname
FROM project, works_on
WHERE pnumber = pno
GROUP BY pname
HAVING avg(hours) > 30
ORDER BY pname;
```

Ekranda görülen sonuç beş satırdır: DatabaseSystems, InkjetPrinters, LaserPrinters, Middleware, OperatingSystems (ekrandan, 00:20:00). Sorgunun sözdizimi küçük bir örnek veriyle sqlite3 üzerinde denendi.

> **Hocanın vurgusu:** Toplama fonksiyonu (`AVG` gibi) `WHERE` koşulunda doğrudan kullanılamaz; gruplamadan sonra `HAVING` içinde yazılır.

## 3. İstemci-Sunucu Yapısı ve JDBC

JDBC, Java istemcisi ile veritabanı sunucusu arasında bağlantı kurmayı ve iletişimi sağlar.

- **İstemci (client):** Bizim yazdığımız Java programıdır; konsolda çıktısına bakılan, `for`, `if`, atama gibi işlemlerin yapıldığı taraf.
- **Sunucu (server):** Veritabanıdır; burada PostgreSQL. pgAdmin'in sol tarafında da "Servers" altında görünür.

İstemci sunucuya bir istek gönderir, bilgi alır ve bu bilgiyi işler. Sunucu tektir ama istemci birden fazla olabilir; aynı sunucuya birçok istemci istek gönderebilir. Laboratuvarda sunucu aynı bilgisayarda çalışıyordu, ama sunucu ağdaki başka bir bilgisayarda, hatta internette başka bir ülkede de olabilir; istemci ona internet üzerinden istek gönderir. Her durumda iki ayrı parça vardır: bizim programımız ve veritabanı sunucusu.

Bu iki parça arasındaki bağlantı, PostgreSQL için yazılmış açık kaynaklı JDBC sürücüsüyle kurulur. Sürücünün sağladığı sınıflar ve metotlar kullanılarak veritabanına erişilir. Sürücü PostgreSQL JDBC sürücüsünün indirme sayfasından güncel sürüm seçilerek `.jar` dosyası olarak indirilir. Tarayıcı çalıştırılabilir dosya olduğu için uyarı verebilir, ama açık kaynaklı ve güvenilir bir dosyadır.

> **Ek bilgi (derste anlatılmadı):** JDBC (Java Database Connectivity), Java'nın standart veritabanı erişim arayüzüdür (`java.sql` paketi). Arayüz her veritabanı için aynıdır; her veritabanı üreticisi bu arayüzü gerçekleyen kendi sürücüsünü sağlar. Bu yüzden aynı kod, sürücü ve bağlantı dizesi değiştirilerek büyük olasılıkla başka bir veritabanında da çalışabilir.

## 4. Sürücüyü Projeye Eklemek ve Bağlantı Kurmak

### 4.1 Bağlantı dizesi

Hangi dil kullanılırsa kullanılsın, bir veritabanına bağlanırken bir **bağlantı dizesi (connection string)** tanımlanır: hangi veritabanına, nerede bağlanılacağı, kullanıcı bilgileri vb. Program boyunca bu bilgilerle o veritabanına bağlanılır.

PostgreSQL için bağlantı dizesi (ekrandan, 00:25:00):

```text
jdbc:postgresql://localhost:5432/company_db
```

- `jdbc:postgresql://` kısmı sabittir.
- `localhost`, sunucunun aynı bilgisayarda olduğunu gösterir.
- `5432` port numarasıdır. Kurulumda değiştirilmediyse PostgreSQL varsayılan olarak 5432'de çalışır. Port, pgAdmin'de sunucunun "Properties" penceresindeki bağlantı (Connection) bölümünden görülebilir.
- Sonda veritabanının adı gelir. Burada `company_db`; başka bir veritabanına bağlanılacak olsaydı (örneğin `postgres`) onun adı yazılırdı.

Kullanıcı adı ve şifre, PostgreSQL kurulurken verilen bilgilerdir. Bağlantı, `DriverManager` sınıfının `getConnection` metoduyla bir `Connection` nesnesi olarak alınır (ekrandan, 00:25:00):

```java
String user, pass;
user = "postgres";
pass = "<şifre>";
Connection conn =
    DriverManager.getConnection("jdbc:postgresql://localhost:5432/company_db", user, pass);
```

Ekrandaki kodda şifre açıkça yazılıydı; burada yer tutucu ile gösterildi.

### 4.2 İlk bağlantıda alınabilecek hatalar

Program doğrudan çalışacak durumdayken bile, ilk kez veritabanına bağlanan bir proje yazarken karşılaşılabilecek basit hatalar bilerek tek tek gösterildi. Bu aşama bir kez aşıldıktan sonra gerisi kolay gelir.

1. **Sürücü bulunamadı hatası.** `.jar` dosyası yalnızca indirilmiştir; program onu nereden bilecek? Sürücünün projeye dahil edilmesi gerekir. Eclipse'te projenin özelliklerinden derleme yolu (build path) ayarlarına girilir, dışarıdan alınan bir kütüphane olduğu için "Add External JARs" seçilir, indirilen `.jar` dosyası gösterilir ve "Apply and Close" denir. Eclipse yerine başka bir IDE (örneğin NetBeans) kullanılıyorsa "o IDE'de harici jar nasıl eklenir" diye aranmalıdır. Ayrıca kodun başına kütüphane `import java.sql.*;` ile eklenir (ekrandan, 00:30:00).
2. **Kimlik doğrulama (authentication) hatası.** Şifre yanlış yazıldığında alınır.
3. **Veritabanı yok hatası.** Bağlantı dizesindeki veritabanı adı yanlış yazıldığında hata mesajı bunu açıkça söyler.

Bu hatalar düzeltilince program çalıştı. Henüz hiçbir şey yazdırılmadığı için konsolda yalnızca programın sonlandığı (terminated) görüldü; ama bu noktada veritabanına bağlanılmış oldu.

## 5. Statement ile Sorgu Çalıştırmak

pgAdmin'de bir sorgu editörü açılıp sorgu yazılıyor, sonuç altta görülüyordu. Java'da ise sorgu bir `String` olarak yazılır.

Örnek soru (ekrandan, 00:25:00): "DatabaseSystems" projesinde çalışan kadın işçilerin ad, soyad ve maaşlarını listeleyin.

- Ad, soyad ve maaş istendiği için `fname, lname, salary` seçilir; bunlar EMPLOYEE tablosundadır.
- Proje adı PROJECT tablosundadır. EMPLOYEE'den PROJECT'e gitmek için aradaki WORKS_ON kullanılır: EMPLOYEE'nin `ssn`'i WORKS_ON'un `essn`'ine, WORKS_ON'un `pno`'su PROJECT'in `pnumber`'ına bağlanır. Bu yüzden üç tablo birden yazılır.
- Tablolara `e`, `w`, `p` takma adları verilmiştir. Aynı adlı alanlar olsaydı takma ad zorunlu olurdu; bu tablolarda alan adları farklı olduğu için verilmeseydi de olurdu.
- Birleştirme koşullarından sonra "kadın" için `e.sex='F'`, proje adı için `pname='DatabaseSystems'` eklenir.

```java
String query = "SELECT fname, lname, salary FROM employee e, works_on w, project p"
             + " WHERE w.essn=e.ssn AND w.pno=p.pnumber AND e.sex='F' AND"
             + " pname='DatabaseSystems'";
```

Sorgu aslında tek bir dizedir; ekranda tek satırda sağa taşmasın diye `+` ile parçalara bölünmüştür.

Sorguyu çalıştırmak için önce bağlantı nesnesinden bir `Statement` nesnesi oluşturulur, sonra onun `executeQuery` metodu çağrılır (ekrandan, 00:25:00):

```java
Statement s = conn.createStatement();
ResultSet r = s.executeQuery(query);
```

`executeQuery` sonucu `ResultSet` tipinde döndürür.

## 6. ResultSet ve next() Metodu

### 6.1 next() nasıl çalışır?

Programı yazan kişi sorgunun kaç satır döndüreceğini bilmez: sonuç boş olabilir, 100 satır olabilir, birden fazla sütun olabilir. `ResultSet` bu durumu `next()` metoduyla yönetir.

> **Hocanın vurgusu:** `ResultSet`'in en kritik metodu `next()`'tir.

`next()` her çağrıldığında `true` ya da `false` döndürür:

- İlk çağrıda `true` dönerse birinci satırda veri vardır ve artık o satırın değerleri okunabilir.
- Bir daha çağrılıp yine `true` dönerse ikinci satır vardır, sonra üçüncü, dördüncü...
- `false` dönerse bundan sonra okunacak satır yoktur.

Bu davranış doğal olarak bir `while` döngüsüne oturur: döngü her turda bir satırı işler, satır kalmayınca `next()` `false` döndürür ve döngüden çıkılır.

### 6.2 Değerleri okumak

Bir satıra gelindikten sonra değerler iki yolla alınabilir:

- Sütun adıyla: `r.getString("fname")`.
- Sütun sırasıyla: `r.getString(2)`, yani sonuçtaki ikinci sütun. Numaralar 1'den başlar.

Değerin hangi tipte alınacağı metodun adıyla seçilir: metin için `getString`, ondalıklı sayı için `getDouble`, tamsayı için `getInt` vb. Maaş sayısal olduğu için `getDouble` ile alınabilir, ama `getString` ile de alınabilir; o zaman maaş yalnızca metin olarak yazdırılmış olur. Okunan değerler değişkenlere atanıp istenen işlem yapılabilir. Değişken adlarının sütun adlarıyla aynı olması gerekmez; burada anlaşılır olsun diye aynı verilmiştir.

```java
while (r.next()) {
    String fname = r.getString("fname");
    String lname = r.getString(2);
    double salary = r.getDouble(3);
    System.out.println(fname + " " + lname + " " + salary);
}
s.close();
conn.close();
```

(ekrandan, 00:25:00)

Program çalıştırıldığında sorgunun sonucunda iki çalışan listelendi: Jenny Vos 61000 ve Chris Carter 43000 (ekrandan, 00:30:00).

### 6.3 Kaynakları kapatmak

Sorgular çalıştırıldıktan sonra `Statement` ve `Connection` kapatılmalıdır. Veritabanına sürekli bağlı kalmanın sakıncaları vardır. Normal programlamada işi biten dosyayı kapatmak gibi, iş bitince bağlı olunan kaynaklar da kapatılır.

## 7. Benzer Statement Örnekleri

İlk örneğe çok benzeyen üç örnek hızlıca gözden geçirildi:

- **Chicago'daki departmanlar:** "Chicago'da bulunan departmanlarda çalışan işçilerin isim ve maaş bilgilerini yazdırın." Ad, soyad ve maaş EMPLOYEE tablosundan alınır; kod ilk örnekle birebir aynı kalıptadır.
- **Departman başına çalışan sayısı:** "Her bir departmandaki çalışanların sayısını bulup departman ismine göre alfabetik olarak listeleyin." DEPARTMENT ve EMPLOYEE `dnumber = dno` ile birleştirilir, departman adına göre gruplanır ve `count` alınır. Bu örnekte sayı değeri `getInt` ile okunur. Hangi tipte veri alınacaksa ona uygun metot çağrılır; `ResultSet`'in bu türden çok sayıda metodu vardır.
- Dördüncü örnekte yeni bir şey yoktur.

<!-- BELİRSİZ: Bu örneklerin sorgu metinleri karelerde görünmüyor; altyazıdaki anlatımdan özetlendi. -->

## 8. PreparedStatement

### 8.1 Neden gerekir?

Şimdiye kadarki örneklerde sorgu sabitti; program onu çalıştırıp sonucu yazdırıyordu. Bu zaten pgAdmin'de de yapılabilen bir şeydir. Programlamanın asıl gücü, kullanıcıdan bir şey alıp ona göre işlem yapmaktır. Örneğin belirli bir SSN'e sahip çalışanın soyadı ve maaşı istensin; SSN önceden bilinmiyor, kullanıcı hangisini girerse ona göre sorgu çalışsın isteniyor.

Bunun için sorgunun belli olmayan yerleri `?` (soru işareti) ile yazılır; bu yerler daha sonra kullanıcıdan alınan değerlerle doldurulur.

Aynı şey `Statement` ile de yapılabilirdi: sorgunun sonu boş bırakılır, kullanıcıdan alınan değer `query += deger` gibi metne eklenir. Ama bu hem daha zahmetlidir hem de performansı daha düşüktür.

### 8.2 Kod

`Statement` oluşturulurken `createStatement()` hiçbir parametre almıyordu; sorgu sonradan `executeQuery`'ye veriliyordu. `PreparedStatement` ise oluşturulurken sorguyu alır. Sorguya bakar, bir sorun olup olmadığını denetler ve onu çalıştırmaya hazırlar (ekrandan, 00:30:00):

```java
String query = "SELECT lname, salary FROM employee WHERE ssn = ?";
PreparedStatement p = conn.prepareStatement(query);

Scanner input = new Scanner(System.in);
System.out.print("Çalışanın SSN no'sunu giriniz: ");
String ssn = input.nextLine();
input.close();

p.clearParameters();
p.setString(1, ssn);

ResultSet r = p.executeQuery();

if (r.next()) {
    String lname = r.getString(1);
    double salary = r.getDouble("salary"); // tablodaki sütun ismini yazdık
    System.out.println(lname + " " + salary);
}
```

Adımlar:

- `Scanner` ile kullanıcıdan SSN okunur ve `ssn` değişkenine konur. Okuma işi bitince okuyucu nesne kapatılır.
- `setString(1, ssn)`: birinci soru işaretinin yerine `ssn` değişkenini koy. Birden fazla `?` varsa her biri sırasıyla 1, 2, 3... numarasıyla doldurulur.
- Sonra yine `executeQuery()` ile sorgu çalıştırılır (bu kez parametresiz).
- SSN anahtar olduğu için en fazla bir satır döner; bu yüzden `while` yerine `if` kullanılmıştır. `while`, `if`'in birden fazla satır için genelleştirilmiş hâli gibi düşünülebilir.

Çalıştırma denemeleri:

- Var olmayan bir SSN girildiğinde (`555` gibi) `next()` `false` döndürdü; program hiçbir şey yazmadan sonlandı.
- Tabloda var olan bir SSN girildiğinde o kişinin soyadı ve maaşı yazdırıldı.

### 8.3 Ne zaman tercih edilir?

Yazılacak sorgunun kalıbı belliyse ve bu sorgu birden fazla kez çalıştırılacaksa (örneğin 10 farklı SSN alınıp 10 kişinin bilgisi yazdırılacaksa) `PreparedStatement` çok daha etkili ve avantajlıdır. `Statement` her seferinde sorguyu sıfırdan işler; `PreparedStatement` ise sorguyu bir kez hazırlayıp bellekte bir yerde tutar gibi düşünülebilir. Yazması da daha kolaydır.

> **Ek bilgi (derste anlatılmadı):** `PreparedStatement`'ın bir başka önemli avantajı güvenliktir. Kullanıcı girdisi sorgu metnine doğrudan eklendiğinde, kötü niyetli bir girdi sorgunun anlamını değiştirebilir (SQL enjeksiyonu). `?` yer tutucularına `setString` gibi metotlarla verilen değerler ise sorgunun parçası olarak değil, yalnızca veri olarak işlenir.

## 9. Hata Yönetimi: throws ve try-catch

Örneklerde `main` metodunun başına `throws SQLException, IOException` yazılmıştı. Bu, oluşan hataların hiç yönetilmeyip dışarı atılması demektir: bir hata olduğunda program o satırda durur, konsola kırmızı bir yığın izi basılır ve alttaki satırlar çalışmaz. Bağlantı aşamasındaki hatalar da bu yüzden programı sonlandırıyordu.

Örneğin tablo adı yanlış yazıldığında (`employeee`) PostgreSQL şu türde bir hata döndürür (ekrandan, 00:35:00):

```text
org.postgresql.util.PSQLException: ERROR: relation "employeee" does not exist
```

`throws` kaldırılınca Java, hata oluşabilecek yerleri tek tek gösterir ve bunları `try-catch` içine almayı önerir. `try` bloğundaki kod denenir; sorun yoksa program alttan devam eder. Hata oluşursa `catch` bloğuna geçilir ve orada hataya karşı önlem alınabilir; program sonlanmak zorunda kalmaz (ekrandan, 00:35:00):

```java
Connection conn;
try {
    conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/company_db", user, pass);
} catch (SQLException e) {
    // TODO Auto-generated catch block
    e.printStackTrace();
}
```

Laboratuvar örneklerinde hatalarla tek tek uğraşılmak istenmediği için doğrudan `throws` kullanılmıştı.

## 10. Arayüzlü Örnek Uygulama

Konsolda çalışan örneklerin yanında bir de form (masaüstü arayüzü) uygulaması gösterildi. Arayüzün kodu dersin konusu olmadığı için anlatılmadı; yalnızca uygulamanın ne yaptığı ve arkasındaki sorguların mantığı üzerinde duruldu (ekrandan, 00:40:00).

- Uygulamada "Bir departman numarası giriniz" alanı ve "Dept. Bilgisi Göster", "Çalışan Ekle", "Kapat" düğmeleri vardır.
- Var olmayan bir departman numarası (3) girildiğinde "böyle bir departman bulunamamaktadır" mesajı verdi; tabloda departman numaraları 1'den 4'e atlıyordu.
- Var olan bir numara (5, sonra 7) girildiğinde o departmanın adı, yöneticisinin adı ve çalışanları (Ad, Soyad, SSN, Doğum Tarihi, Adres, Cinsiyet, Maaş sütunlarıyla) tabloda gösterildi.
- Bu bilgi büyük olasılıkla EMPLOYEE ile DEPARTMENT tablolarının departman numarasıyla birleştirilmesiyle elde ediliyor; yöneticinin adı ise departmandaki yönetici SSN'inden bulunuyor. Uygulamanın kodunda bu sorgular yer alıyor.
- Formdan yeni çalışan eklenebiliyor. İlk denemede maaş gibi sayısal bir alana harf girildiği için ekleme başarısız oldu, ama program hata verip çökmeden devam etti. Doğru değerlerle yapılan denemede yeni çalışan eklendi ve departman yeniden listelenince tabloda görüldü.

Böyle bir uygulama, programlama bilmeyen bir kullanıcının da veritabanıyla bir arayüz üzerinden çalışabilmesini sağlar. Gösterilen uygulama çok basittir; internete bağlanması ya da web uygulaması olması gerekmez.

## 11. executeUpdate, Autocommit ve Üst Veri

### 11.1 executeQuery ve executeUpdate

Şimdiye kadar `executeQuery` kullanıldı. Bu metot `SELECT ... FROM ... WHERE` gibi yalnızca veriyi gösteren sorgular içindir. Veriyi değiştiren, ekleyen, güncelleyen ya da silen komutlar (`INSERT INTO`, `UPDATE`, `DELETE FROM`, `DROP` vb.) için `executeUpdate` kullanılır.

> **Ek bilgi (derste anlatılmadı):** `executeUpdate` bir `ResultSet` döndürmez; bunun yerine etkilenen satır sayısını bir tamsayı olarak döndürür (DDL komutlarında genellikle 0).

### 11.2 Autocommit

Yapılan değişikliğin (örneğin bir ekleme) çalıştırıldığı anda veritabanına işlenmesi istenebilir. Ya da bir dizi işlem yapılıp hepsi bittikten sonra birlikte işlenmesi istenebilir. İkinci durumda otomatik onay (autocommit) `false` yapılır, işlemler bitince onay (commit) verilir. Bu ayarlarla hiç uğraşılmazsa varsayılan davranışta her değişiklik hemen işlenir.

> **Ek bilgi (derste anlatılmadı):** JDBC'de bu ayar `conn.setAutoCommit(false)` ile yapılır, işlemler bitince `conn.commit()` çağrılır; bir hata olursa `conn.rollback()` ile o ana kadarki değişiklikler geri alınabilir. Bu, işlem (transaction) yönetiminin programdan yapılmasıdır.

### 11.3 Kütüphanenin eklenmesi

Laboratuvar sunusunda bir kez daha hatırlatıldığı üzere, sürücü kütüphanesi hem projeye (harici jar olarak) eklenmeli hem de kodun en üstünde içe aktarılmalıdır (`import java.sql.*;`).

### 11.4 Sütun tipini öğrenmek: üst veri

Değerler `getString(1)`, `getString(2)` gibi alınırken o sütundan hangi tipte veri geleceği bilinmiyor olabilir. Bunun için `ResultSet` üzerinden bir üst veri (metadata) nesnesi alınabilir (`getMetaData`). Bu nesneyle örneğin üçüncü sütunun tipi sorgulanıp yazdırılabilir: metinse metin, ondalıklı sayıysa ondalıklı sayı tipi görülür. Böylece sorgunun döndürdüğü sütunların tipi de programdan öğrenilebilir. <!-- BELİRSİZ: Slaytta gösterilen metot adları karelerde görünmüyor; büyük olasılıkla ResultSetMetaData ve getColumnTypeName. -->

### 11.5 next() çağrılmadan okumak

`next()`'in önemini göstermek için `next()` çağrısı kaldırılıp doğrudan değer okunmaya çalışıldı. Program "ResultSet doğru konumlanmamış, `next` çağrılmalı" türünde bir hata verdi. Yani satırda veri olduğu bilinse bile önce `next()` çağrılmalıdır; bu çağrıdan sonra birinci satırın değerleri okunabilir. Normalde dönüş değeri bir `if` ya da `while` ile denetlenir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Ortalama 30 saatten fazla çalışılan projelerin isimlerini alfabetik olarak listeleyen sorguyu yazınız.

> **Çözüm (derste verildi):**
>
> ```sql
> SELECT pname
> FROM project, works_on
> WHERE pnumber = pno
> GROUP BY pname
> HAVING avg(hours) > 30
> ORDER BY pname;
> ```
>
> Sonuç: DatabaseSystems, InkjetPrinters, LaserPrinters, Middleware, OperatingSystems.

**Soru 2** (ekrandan, 00:25:00): "DatabaseSystems" projesinde çalışan kadın işçilerin ad, soyad ve maaşlarını listeleyen Java programını JDBC ile yazınız.

> **Çözüm (derste verildi):** Sorgu `SELECT fname, lname, salary FROM employee e, works_on w, project p WHERE w.essn=e.ssn AND w.pno=p.pnumber AND e.sex='F' AND pname='DatabaseSystems'` olarak `Statement` ile çalıştırılır, sonuçlar `while (r.next())` döngüsünde `getString`/`getDouble` ile okunur (kod 5. ve 6. bölümde). Sonuç: Jenny Vos 61000, Chris Carter 43000 (ekrandan, 00:30:00).

**Soru 3** (derste sözlü, 00:27:51): Chicago'da bulunan departmanlarda çalışan işçilerin isim ve maaş bilgilerini yazdırın.

> **Çözüm (derste verilmedi):** Derste kod gösterildi ama sorgu karelerde görünmüyor. Bir çözüm: `SELECT fname, lname, salary FROM employee, dept_locations WHERE dno = dnumber AND dlocation = 'Chicago'`. Sonuçlar ilk örnekteki gibi `while (r.next())` ile okunur.

**Soru 4** (derste sözlü, 00:28:26): Her bir departmandaki çalışanların sayısını bulup departman ismine göre alfabetik olarak listeleyin.

> **Çözüm (derste verilmedi):** Altyazıda geçen öğelere göre bir çözüm: `SELECT dname, count(*) FROM department, employee WHERE dnumber = dno GROUP BY dname ORDER BY dname`. Sayı değeri `r.getInt(2)` ile okunur. (Sorgunun sözdizimi küçük bir örnek veriyle sqlite3'te denendi.)

**Soru 5** (ekrandan, 00:30:00): Kullanıcıdan alınan SSN'e sahip çalışanın soyadını ve maaşını `PreparedStatement` ile yazdırın.

> **Çözüm (derste verildi):** `SELECT lname, salary FROM employee WHERE ssn = ?` sorgusu `prepareStatement` ile hazırlanır, `Scanner` ile okunan SSN `p.setString(1, ssn)` ile yerleştirilir, `p.executeQuery()` çalıştırılır ve `if (r.next())` ile tek satır okunur (kod 8.2'de).

## Dersin Toparlaması

Bu laboratuvarda veritabanının bir programlama dilinin içinden nasıl kullanılacağı görüldü. Java programı istemci, PostgreSQL sunucudur; aralarındaki bağlantıyı JDBC sürücüsü sağlar. Sürücü projeye harici jar olarak eklenir, `DriverManager.getConnection` ile bağlantı dizesi, kullanıcı adı ve şifre verilerek bir `Connection` alınır. Sabit sorgular `Statement` ve `executeQuery` ile çalıştırılır; dönen `ResultSet` `next()` ile satır satır gezilir ve değerler sütun adı ya da numarasıyla, uygun `getXxx` metoduyla okunur. Kullanıcı girdisine bağlı ve tekrar tekrar çalışacak sorgular için `?` yer tutuculu `PreparedStatement` tercih edilir. Veriyi değiştiren komutlar `executeUpdate` ile çalıştırılır, birden çok değişikliği birlikte işlemek için autocommit kapatılıp commit kullanılır. Hatalar `throws` ile dışarı atılabilir ya da `try-catch` ile yakalanıp yönetilebilir; iş bitince bağlantılar kapatılmalıdır.

Basit bir arayüzlü uygulama örneği de gösterildi: kullanıcı departman numarası girerek çalışanları görüyor ve yeni çalışan ekleyebiliyor. Bu, veritabanını kullanan gerçek bir uygulamanın en sade hâlidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
