# Ders 8 Lab Çalışma Özeti: Java ile Veritabanı Bağlantısı (JDBC), Statement, PreparedStatement ve Arayüzlü Uygulama

## Genel Konular

- Tekrar: aggregate fonksiyonlar, `GROUP BY`, `HAVING`, `ORDER BY`
  - Soru: ortalama 30 saatten fazla çalışılan projelerin adlarını alfabetik olarak listeleyen sorguyu yazınız (ekrandan, 00:05:00).
  - Saatler `works_on` tablosundadır (`essn`, `pno`, `hours`); proje adı için `project` tablosuyla `pnumber = pno` üzerinden birleştirilir.
  - `pname`'e göre gruplanır, koşul `HAVING avg(hours) > 30` ile yazılır, `ORDER BY pname` ile sıralanır (ekrandan, 00:10:00).
  - `WHERE` içinde aggregate fonksiyon kullanılamaz; `HAVING` tek başına kullanılmaz, öncesinde `GROUP BY` gerekir.
  - Tersten (Z'den A'ya) sıralama için sütunun yanına `DESC` yazılır.
- JDBC (Java Database Connectivity)
  - Java uygulaması ile veritabanı arasında köprü görevi gören sürücüdür. Uygulama veritabanından veri çekip ekranda gösterebilir ya da ekrandan aldığı veriyi veritabanına yazabilir.
  - PostgreSQL kullanıldığı için PostgreSQL'in sitesinden uygun JDBC sürücüsü (JAR dosyası) indirilir.
  - Eclipse'te proje Properties > Build Path > Libraries bölümünden JAR eklenir, Apply denir.
  - Kodda `import java.sql.*;` ile JDBC sınıfları kullanılabilir olur.
- Bağlantının üç adımı: `Connection`, `Statement`, `ResultSet`
  - `Connection`: `DriverManager.getConnection(url, user, pass)`; örnekte URL `jdbc:postgresql://localhost:5432/company_db` (ekrandan, 00:15:00).
  - Bağlantı bilgileri (host, port 5432, kullanıcı adı `postgres`) pgAdmin'de sunucunun Properties > Connection bölümünden görülür.
  - `Statement`: `conn.createStatement()`; sorgu `s.executeQuery(query)` ile çalıştırılır.
  - `ResultSet`: sonuç bir tablo gibi döner; imleç (cursor) `r.next()` ile satır satır ilerler, `next()` satır varsa `true` döner.
  - Değerler sütun sırasıyla (`r.getString(2)`) ya da sütun adıyla (`r.getString("fname")`) alınır; tipine göre `getString`, `getInt`, `getDouble` kullanılır.
  - İş bitince `s.close()` ve `conn.close()` çağrılır.
- Konsol örnekleri (COMPANY veritabanı)
  - Soru 1: `DatabaseSystems` projesinde çalışan kadın çalışanların adı, soyadı ve maaşı: `employee`, `works_on`, `project` birleşimi, `e.sex = 'F'` ve proje adı koşulu.
  - Soru 2: Chicago'da bulunan departmanlarda çalışanların adı, soyadı ve maaşı: `employee` ile `dept_locations` (`e.dno = dl.dnumber`).
  - Soru 3: her departmandaki çalışan sayısı, departman adına göre alfabetik: `GROUP BY dname`, `COUNT(*)`, `ORDER BY dname`; sonuç `getString(1)` ve `getInt(2)` ile okunur.
  - Soru 4: ProductX projesinde çalışan kişi sayısı ve ortalama maaşları: üç tablo birleşimi, `COUNT(*)` ve `AVG(salary)`; sonuç `getInt` ve `getDouble` ile alınır.
- `SQLException` ve hata yönetimi
  - Sözdizimi doğru olsa da çalışma anında oluşan hatalar (yanlış şifre, bağlantı sorunu) derleyici tarafından görülemez; Java bunlar için exception fırlatır.
  - JDBC metotları `SQLException` fırlatabildiği için ya metoda `throws SQLException` yazılır (konsol örnekleri) ya da kod `try-catch` içine alınır (form uygulaması).
- `PreparedStatement` ve kullanıcıdan parametre alma
  - Sorguda bilinmeyen değerin yerine `?` konur: `SELECT lname, salary FROM employee WHERE ssn = ?` (ekrandan, 00:45:00).
  - `conn.prepareStatement(query)` ile sorgu baştan hazırlanır; değer `Scanner` ile konsoldan alınır, `clearParameters()` ile eski parametreler temizlenir, `setString(1, ssn)` ile birinci `?` doldurulur.
  - Tek satır beklendiği için `while` yerine `if (r.next())` yeterlidir.
  - `Statement` her `executeQuery` çağrısında sorguyu yeniden gönderip denetletir; `PreparedStatement` bir kez hazırlanır, tekrar tekrar hızlıca çalıştırılır. Kullanıcıdan sürekli veri alınan durumlarda performans açısından tercih edilir.
- Arayüzlü (Swing) örnek uygulama: "Department Information"
  - Üç sınıf: `DepInfo` (`main`, bağlantı), `TDFrame` (çerçeve), `TDPanel` (bileşenler ve sorgular) (ekrandan, 00:55:00).
  - Departman numarası girilir; "Dept. Bilgisi Goster" düğmesi departman adını, yöneticisinin adını ve departmandaki çalışanları tabloya getirir; departman yoksa "Boyle bir departman bulunmamaktadir!" yazar.
  - "Calisan Ekle" düğmesi sırayla `JOptionPane.showInputDialog` pencereleri açar ve alınan değerlerle `INSERT INTO employee(...) VALUES (...)` çalıştırır; "Kapat" düğmesi bağlantıyı kapatıp çıkar.
  - Yapı: frame → panel → bileşenler (`JLabel`, `JTextField`, `JButton`, `JTable`). Bağlantı nesnesi `new TDFrame(conn)` ve `TDPanel(Connection conn)` yapıcılarına gönderilir.
  - Tablo: sütun adları `Object[] columnNames` dizisinde tutulur, `new DefaultTableModel(columnNames, 0)` oluşturulup `JTable`'a bağlanır, tablo `JScrollPane` içine konur. Her aramadan önce `setRowCount(0)` ile tablo temizlenir, her sonuç satırı `addRow` ile eklenir.
  - "Bilgi göster" arkasında iki sorgu çalışır: departman adı ve yönetici adı için `employee` ile `department` (`ssn = mgrssn`) birleşimi; çalışanlar için `SELECT * FROM employee WHERE dno = ...`.
- `executeQuery` ve `executeUpdate`, commit
  - `SELECT` için `executeQuery` (sonuç `ResultSet`), ekleme/güncelleme/silme için `executeUpdate` kullanılır.
  - Varsayılan olarak auto-commit açıktır; her komut çalıştığı anda kaydedilir. Birkaç komutu birlikte çalıştırıp ne zaman kaydedileceğine kendiniz karar vermek için `setAutoCommit(false)` yapılır, sonra `commit()` çağrılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- `HAVING` mutlaka `GROUP BY` ile kullanılır
  - Aggregate koşulu `WHERE`'e yazılamaz; önce gruplanır, sonra grup üzerinde fonksiyon çalıştırılır.
- JDBC'nin üç temel nesnesi
  - Her örnekte aynı iskelet tekrar edilir: `Connection` → `Statement`/`PreparedStatement` → `ResultSet`; sorgu dışındaki kısımlar hep aynıdır.
- Bağlantı URL'sini doğru vermek
  - Yerel çalışıldığı için `localhost` yazılır; uzak bir sunucuda farklı bir adres yazılır. Kullanıcı adı ve şifre kendi kurulumunuzdaki değerler olmalıdır.
- `PreparedStatement` neden tercih edilir
  - Sorgu bir kez hazırlanıp denetlendiği için tekrar eden çalıştırmalarda daha hızlıdır; kullanıcıdan veri alan uygulamalarda bu yol önerilir.
- `ResultSet` okumasında sütun sırası
  - `SELECT *` kullanıldığında sütunlar tablodaki sırayla gelir (`fname` 1, `minit` 2, `lname` 3, `ssn` 4, ...); indeksler buna göre verilmelidir.
- Bağlantıları kapatmak
  - İş bitince `Statement` ve `Connection` kapatılması iyi bir alışkanlıktır.

## Kısa Tekrar Notları

- JDBC = Java uygulaması ile veritabanı arasındaki sürücü; PostgreSQL için JAR projeye eklenir, `import java.sql.*`.
- URL: `jdbc:postgresql://localhost:5432/<db>`; varsayılan kullanıcı `postgres`.
- `getConnection` → `createStatement` → `executeQuery` → `while (r.next())` → `getString/getInt/getDouble` → `close()`.
- Sütun değeri indeksle (1'den başlar) ya da sütun adıyla alınır.
- `SQLException`: `throws` ya da `try-catch` zorunlu.
- `PreparedStatement`: `?` + `setString(i, değer)`; bir kez hazırlanır, çok kez hızlı çalışır.
- `executeQuery` → `SELECT`; `executeUpdate` → `INSERT/UPDATE/DELETE`.
- Auto-commit varsayılan olarak açık; toplu işlem için `setAutoCommit(false)` + `commit()`.
- Swing: frame → panel → bileşenler; tablo için `DefaultTableModel` + `JTable` + `JScrollPane`; yeniden doldurmadan önce `setRowCount(0)`.

## Detaylı Açıklamalar

- Lab, önceki labın konusunu tekrar eden bir soruyla başladı. Çalışma saatleri `works_on` tablosunda, proje adları `project` tablosunda olduğundan iki tablo proje numarası üzerinden birleştirilir. Proje adına göre gruplanınca her projeye ait saat satırları bir araya gelir; `HAVING avg(hours) > 30` ortalaması 30'u aşan grupları bırakır, `ORDER BY pname` sonucu A'dan Z'ye dizer. Ekrandaki sonuç: DatabaseSystems, InkjetPrinters, LaserPrinters, Middleware, OperatingSystems (ekrandan, 00:10:00).

  ```sql
  select pname
  from project, works_on
  where pnumber=pno
  group by pname
  having avg(hours)>30
  order by pname
  ```

- JDBC, Java'da yazılmış bir uygulamanın veritabanıyla konuşmasını sağlayan sürücüdür. Sürücü PostgreSQL'e özgü bir JAR dosyasıdır ve Eclipse'te projenin Build Path ayarlarına eklenir. Ardından `java.sql` paketindeki `Connection`, `DriverManager`, `Statement`, `PreparedStatement`, `ResultSet` ve `SQLException` sınıfları kullanılabilir.
- Bağlantı kurmak için `DriverManager.getConnection` metoduna üç bilgi verilir: veritabanının adresi, kullanıcı adı ve şifre. Adres `jdbc:postgresql://` ile başlar, ardından host (`localhost`), port (`5432`) ve veritabanı adı gelir. Kullanıcı adı değiştirilmediyse `postgres`'tir; şifre kurulumda kendi verdiğiniz şifredir.
- Soru 1'in kodu (ekrandan, 00:15:00 ve 00:25:00; şifre değeri yer tutucuyla değiştirildi):

  ```java
  public static void main (String args []) throws SQLException, IOException {
      String user, pass;
      user = "postgres";
      pass = "<şifre>";
      Connection conn =
          DriverManager.getConnection("jdbc:postgresql://localhost:5432/company_db", user, pass);

      String query = "SELECT fname, lname, salary FROM employee e, works_on w, project p"
                   + " WHERE w.essn=e.ssn AND w.pno=p.pnumber AND e.sex='F' AND"
                   + " pname='DatabaseSystems'";

      Statement s = conn.createStatement();
      ResultSet r = s.executeQuery(query);

      while (r.next()) {
          String fname = r.getString("fname");
          String lname = r.getString(2);
          double salary = r.getDouble(3);
          System.out.println(fname + " " + lname + " " + salary);
      }
      s.close();
      conn.close();
  }
  ```

  Çalıştırıldığında konsola iki satır (ad, soyad, maaş) geldi (ekrandan, 00:25:00).
- Konsol örneklerinde yalnız sorgu değişir. Soru 2 sorgusu `SELECT fname, lname, salary FROM employee e, dept_locations dl WHERE e.dno = dl.dnumber AND dlocation = 'Chicago'` biçimindedir (ekrandan, 00:30:00; satır sonu ekranda kesik). Soru 3 sorgusu `SELECT dname, COUNT(*) FROM department d, employee e WHERE d.dnumber = e.dno GROUP BY dname ORDER BY dname`'dir; sonuç `getString(1)` ve `getInt(2)` ile okunur (ekrandan, 00:35:00). Soru 4'te kişi sayısı `COUNT(*)`, ortalama maaş `AVG(salary)` ile bulunur; maaş `employee`'de olduğu için `project`, `works_on` ve `employee` birlikte kullanılır. <!-- BELİRSİZ: Soru 4'ün kodu karelerde görülmedi; sorgu anlatımdan kuruldu. -->
- `SQLException`, kod sözdizimsel olarak doğru olsa da çalışma anında ortaya çıkabilecek hataları (yanlış şifre, bağlantının kurulamaması) yakalamak içindir. Java bu tür işlemlerde ya `throws SQLException` ya da `try-catch` ister.
- `PreparedStatement`, sorgunun bilinmeyen kısımlarını `?` ile bırakır. Bağlantıdan `prepareStatement(query)` ile oluşturulurken sorgu baştan gönderilip hazırlanır. Kullanıcıdan `Scanner` ile alınan değer `setString(1, ssn)` ile birinci `?`'e yerleştirilir; ikinci bir `?` olsaydı `setString(2, ...)` kullanılırdı. Ssn tek bir çalışanı belirlediği için sonuç tek satırdır ve `if (r.next())` yeterlidir.
- Arayüzlü uygulamada bağlantı `DepInfo.main` içinde bir kez kurulur ve `new TDFrame(conn)` ile çerçeveye, oradan panele geçirilir. Panelde bir etiket, iki karakterlik bir metin kutusu, üç düğme, bir çıktı etiketi ve "Ad, Soyad, SSN, DTarihi, Address, Cinsiyet, Maas" sütunlu bir tablo bulunur (ekrandan, 01:15:00). "Dept. Bilgisi Goster" düğmesi iki sorgu çalıştırır: biri departman adıyla yöneticinin adını ve soyadını (`employee` ile `department`, `ssn = mgrssn`) getirir, diğeri departmandaki çalışanları tabloya doldurur. "Calisan Ekle" düğmesi giriş pencereleriyle değer toplar ve `INSERT INTO employee(fname, lname, ssn, bdate, address, sex, salary, dno)` komutunu `executeUpdate` ile çalıştırır.
- Auto-commit açıkken her komut çalıştığı anda kalıcı olur. Birkaç komutun birlikte kaydedilmesi isteniyorsa önce `setAutoCommit(false)` yapılır, komutlar çalıştırılır ve en sonda `commit()` çağrılır. Örnek kodda `setAutoCommit(false)` çağrısı `executeUpdate`'ten sonra geliyordu (ekrandan, 01:10:00); bu sırada ekleme auto-commit açıkken zaten kaydedilmiş olur, toplu işlem için `setAutoCommit(false)` komutlardan önce çağrılmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
