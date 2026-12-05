# Ders 9 Çalışma Özeti

## Genel Konular

- Oturumun niteliği
  - Bu kayıt bir laboratuvar oturumudur. Örnekler PostgreSQL 14 üzerindeki `company_db` şirket veritabanında (DEPARTMENT, DEPT_LOCATIONS, EMPLOYEE, PROJECT, WORKS_ON, DEPENDENT tabloları) ve Eclipse IDE'de yazılmış Java programlarıyla gösterildi (ekrandan, 00:15:00 ve 00:25:00).
  - Bugünün konusu: Java programından JDBC ile PostgreSQL veritabanına bağlanmak, sorgu çalıştırmak ve sonuçları okumak.
- Önceki laboratuvarın tekrarı: `GROUP BY` ve `HAVING`
  - Soru: Ortalama 30 saatten fazla çalışılan projelerin isimlerini alfabetik olarak listeleyen sorgu (ekrandan, 00:20:00).
  - Proje adı PROJECT tablosunda, çalışma saati WORKS_ON tablosunda olduğu için iki tablo `pnumber = pno` koşuluyla birleştirilir.
  - Ortalama her proje için ayrı hesaplanacağından `GROUP BY pname` yapılır; toplama fonksiyonu `WHERE` içinde kullanılamadığı için koşul `HAVING avg(hours) > 30` olarak yazılır.
  - Varsayılan `ORDER BY` artan (alfabetik) sıralar; ters sıra için `DESC` eklenir.
- İstemci-sunucu yapısı
  - Java programı istemcidir (client); PostgreSQL veritabanı sunucusudur (server). İstemci sunucuya istek gönderir, veri alır ve işler.
  - Bir sunucuya birden fazla istemci bağlanabilir. Sunucu aynı bilgisayarda olabileceği gibi ağdaki ya da internetteki başka bir bilgisayarda da olabilir.
  - İkisi arasındaki bağlantı, PostgreSQL için yazılmış açık kaynaklı JDBC sürücüsüyle (bir `.jar` dosyası) kurulur.
- Sürücüyü projeye eklemek
  - İndirilen `.jar` dosyası projeye dahil edilmeden program "uygun sürücü bulunamadı" türünde hata verir.
  - Eclipse'te proje özelliklerinden "Add External JARs" ile eklenir, sonra "Apply and Close". Başka IDE kullanılıyorsa o IDE'de harici jar ekleme yöntemi aranmalıdır.
- Bağlantı dizesi (connection string)
  - Biçim: `jdbc:postgresql://localhost:5432/company_db` (ekrandan, 00:25:00). Sırasıyla sürücü türü, sunucu adresi, port (varsayılan 5432) ve veritabanı adı.
  - `DriverManager.getConnection(url, kullanici, sifre)` ile bir `Connection` nesnesi elde edilir. Kullanıcı adı ve şifre, PostgreSQL kurulurken verilen bilgilerdir.
  - Yanlış şifrede kimlik doğrulama (authentication) hatası, yanlış veritabanı adında "böyle bir veritabanı yok" hatası alınır.
- `Statement` ile sorgu çalıştırmak
  - `Statement s = conn.createStatement();` ve `ResultSet r = s.executeQuery(query);` (ekrandan, 00:25:00).
  - Sorgu Java'da bir `String` olarak yazılır; uzun sorgu birkaç satıra bölünüp `+` ile birleştirilebilir.
- `ResultSet` ve `next()`
  - `next()` her çağrıldığında sonraki satıra geçer; satır varsa `true`, kalmadıysa `false` döndürür. Bu yüzden sonuçlar `while (r.next())` döngüsüyle okunur.
  - Değerler sütun adıyla (`r.getString("fname")`) ya da 1'den başlayan sütun sırasıyla (`r.getString(2)`) alınır. Tipe göre `getString`, `getDouble`, `getInt` gibi metotlar kullanılır; sayısal bir sütun `getString` ile de okunabilir.
  - `next()` hiç çağrılmadan değer okunmaya çalışılırsa "ResultSet doğru konumlanmamış, next çağrılmalı" türünde hata alınır.
  - İş bitince `s.close()` ve `conn.close()` ile kaynaklar kapatılır.
- `PreparedStatement`
  - Sorgunun değişen yerleri `?` ile yazılır: `SELECT lname, salary FROM employee WHERE ssn = ?` (ekrandan, 00:30:00).
  - `conn.prepareStatement(query)` sorguyu önceden hazırlar; değer kullanıcıdan alınıp `p.setString(1, ssn)` ile birinci `?` yerine konur, ardından `p.executeQuery()` çalıştırılır.
  - Tek satır beklendiği için `while` yerine `if (r.next())` kullanılabilir; eşleşen kayıt yoksa hiçbir şey yazılmaz.
  - Aynı sorgu farklı değerlerle birçok kez çalıştırılacaksa, sorguyu her seferinde metin birleştirerek kurmaktan hem daha kolay hem daha verimlidir.
- Hata yönetimi
  - `main` metoduna `throws SQLException` yazılırsa hata olduğunda program durur ve yığın izi basılır (örneğin `relation "employeee" does not exist`, ekrandan, 00:35:00).
  - `try-catch` ile hata yakalanırsa program devam edebilir ve hataya özel önlem alınabilir.
- Arayüzlü örnek uygulama
  - Bir masaüstü (Swing) uygulaması: departman numarası girilince o departmanın adı, yöneticisinin adı ve çalışanları tabloda gösteriliyor; formdan yeni çalışan eklenebiliyor (ekrandan, 00:40:00).
  - Arka planda EMPLOYEE ve DEPARTMENT tabloları departman numarasıyla birleştiriliyor, yönetici adı yöneticinin SSN'inden bulunuyor.
- Veriyi değiştiren komutlar, işlem onayı ve üst veri
  - `SELECT` için `executeQuery`; `INSERT`, `UPDATE`, `DELETE`, `DROP` gibi veriyi değiştiren komutlar için `executeUpdate` kullanılır.
  - Varsayılan olarak her değişiklik hemen kalıcı olur. Birçok işlem birlikte kalıcı olsun isteniyorsa otomatik onay (autocommit) kapatılır, işlemler bitince onay (commit) verilir.
  - `ResultSet` üzerinden alınan üst veri (`getMetaData`) ile bir sütunun tipi gibi bilgiler programdan öğrenilebilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- `next()` en kritik metottur
  - Hem döngünün hem de satırdaki değerlere erişimin anahtarıdır; çağrılmadan hiçbir satır okunamaz, `false` döndüğünde okunacak satır kalmamıştır.
- Bağlantı ilk kurulduğunda alınan hatalar
  - Sürücü eklenmemesi, yanlış şifre, yanlış veritabanı adı gibi hataları bir kez görüp çözmek gerekir; bağlantı kurulduktan sonra gerisi kolaydır.
- Toplama fonksiyonu `WHERE` içinde değil, `GROUP BY` sonrasında `HAVING` içinde kullanılır.
- `PreparedStatement` tekrar eden sorgular için tercih edilir
  - Sorgu bir kez hazırlanıp bellekte tutulduğu için tekrar tekrar çalıştırmada daha verimlidir.
- Bağlantıları kapatmak
  - Veritabanına sürekli açık bağlantı tutmanın sakıncaları vardır; dosya kapatmak gibi, iş bitince `Statement` ve `Connection` kapatılmalıdır.

## Kısa Tekrar Notları

- JDBC: Java programını (istemci) veritabanı sunucusuna bağlayan arayüz; PostgreSQL için ayrı bir sürücü `.jar` dosyası gerekir.
- Bağlantı dizesi: `jdbc:postgresql://<sunucu>:<port>/<veritabanı>`, PostgreSQL'in varsayılan portu 5432.
- Akış: `DriverManager.getConnection` → `createStatement` / `prepareStatement` → `executeQuery` → `while (r.next())` → `getXxx(...)` → `close()`.
- `getXxx` metotları sütun adı ya da 1'den başlayan sütun numarası alır.
- `PreparedStatement`: `?` yer tutucuları, `setString(i, deger)` ile doldurulur.
- `executeQuery` sorgu (okuma), `executeUpdate` değişiklik (ekleme, güncelleme, silme) içindir.
- Autocommit kapatılırsa değişiklikler `commit` ile kalıcı olur.
- `throws` hatayı yukarı atar, program durur; `try-catch` hatayı yakalar, program devam eder.

## Detaylı Açıklamalar

- Önceki laboratuvar sorusu
  - Sorgu ekranda şöyleydi (ekrandan, 00:20:00):

    ```sql
    SELECT pname
    FROM project, works_on
    WHERE pnumber = pno
    GROUP BY pname
    HAVING avg(hours) > 30
    ORDER BY pname;
    ```

  - Her projede birden fazla çalışanın saat kaydı vardır (örneğin 61 numaralı projede çalışanlar 40'ar saat). Soru bu kayıtların proje bazındaki ortalamasını istediği için gruplama gerekir. Ekrandaki sonuç: DatabaseSystems, InkjetPrinters, LaserPrinters, Middleware, OperatingSystems (ekrandan, 00:20:00).
- İlk JDBC örneği
  - Soru: "DatabaseSystems" projesinde çalışan kadın işçilerin ad, soyad ve maaşlarını listeleyin (ekrandan, 00:25:00). Önce sorgu pgAdmin'de yazılabilecek biçimde kurulur, sonra Java'da `String` olarak verilir:

    ```java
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
    ```

  - Sorgu sonucunda iki çalışan listelendi (ekrandan, 00:30:00). Ad ve soyad EMPLOYEE'de, proje adı PROJECT'te olduğu için aradaki WORKS_ON tablosu üzerinden üç tablo birleştirilir.
- Benzer örnekler
  - Chicago'da bulunan departmanlarda çalışanların ad ve maaşları: EMPLOYEE tablosundan, aynı kalıpla.
  - Her departmandaki çalışan sayısını departman adına göre alfabetik listeleme: DEPARTMENT ve EMPLOYEE `dnumber = dno` ile birleştirilir, departman adına göre gruplanır; sayı değeri `getInt` ile okunur. <!-- BELİRSİZ: Bu iki örneğin sorgu metinleri karelerde görünmüyor; altyazıdan özetlendi. -->
- `PreparedStatement` örneği (ekrandan, 00:30:00)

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
      double salary = r.getDouble("salary");
      System.out.println(lname + " " + salary);
  }
  ```

  - Var olmayan bir SSN girildiğinde program hiçbir şey yazmadan sonlandı; var olan bir SSN girildiğinde o kişinin soyadı ve maaşı yazıldı.
  - Sorguyu kullanıcı girdisini metne ekleyerek (`query += deger`) kurmak da mümkündür, ama hem yazması zor hem de performansı düşüktür.
- Hata yönetimi
  - Tablo adı yanlış yazıldığında (`employeee`) PostgreSQL `relation ... does not exist` hatası döndürür (ekrandan, 00:35:00). `throws` kaldırılınca Java hata olabilecek satırları gösterir ve `try { ... } catch (SQLException e) { e.printStackTrace(); }` bloğu önerir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
