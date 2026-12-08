# Ders 8 Lab Genişletilmiş Notu: Java ile Veritabanı Bağlantısı (JDBC), Statement, PreparedStatement ve Arayüzlü Uygulama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tekrar: Aggregate Fonksiyonlar, GROUP BY, HAVING ve ORDER BY
- 2. JDBC Nedir, Sürücü Projeye Nasıl Eklenir
- 3. İlk Konsol Uygulaması: Connection, Statement, ResultSet
- 4. Diğer Konsol Örnekleri: Yalnız Sorgu Değişir
- 5. SQLException ve Hata Yönetimi
- 6. PreparedStatement ile Kullanıcıdan Parametre Almak
- 7. Arayüzlü Uygulama: Department Information
- 8. executeQuery, executeUpdate ve Commit

## 1. Tekrar: Aggregate Fonksiyonlar, GROUP BY, HAVING ve ORDER BY

Lab, bir önceki labda işlenen konuyu hatırlatan bir soruyla açıldı. Önceki labda `AVG`, `MAX`, `MIN`, `SUM`, `COUNT` gibi aggregate fonksiyonlar görülmüştü. Bu fonksiyonlar genelde bir gruplamadan sonra kullanılır: belli bir grup altındaki kayıtların toplamını, ortalamasını, en büyüğünü ya da sayısını verir.

Soru şuydu: ortalama 30 saatten fazla çalışılan projelerin adlarını alfabetik sırayla listeleyin. Çözüm COMPANY veritabanı üzerinden kuruldu. Projelerle ilgili iki tablo vardır: `PROJECT` ve `WORKS_ON`. Bir projede kaç saat çalışıldığı `WORKS_ON` tablosundaki `Hours` sütunundadır. Bu tabloda `Essn` çalışanın kimlik (sigorta) numarası, `Pno` proje numarasıdır; yani her satır "şu kişi şu projede şu kadar saat çalıştı" bilgisini taşır. Proje adı ise `PROJECT` tablosundadır. Örneğin `WORKS_ON`'daki 61 numaralı proje, `PROJECT` tablosunda adını bulduğumuz bir projeyi gösterir (tablo listesinde 61 numaralı proje OperatingSystems'dir; ekrandan, 00:20:00).

Soru proje adını istediği için önce iki tablo proje numarası (`Pnumber = Pno`) üzerinden birleştirilir. Sonra proje adına göre gruplanır; her projenin grubunda o projeye ait saat satırları (40, 40, 30, 20 gibi) toplanmış olur. İstenen ortalama olduğundan koşul `AVG(Hours) > 30` biçimindedir. Bu koşul `WHERE` içine yazılamaz, çünkü `WHERE` koşulunda aggregate fonksiyon kullanımına izin verilmez; bunun yerine `HAVING` kullanılır.

> **Hocanın vurgusu:** `HAVING` asla tek başına kullanılmaz, mutlaka bir `GROUP BY`'dan sonra gelir. Mantığı da budur: önce gruplanır, sonra grup üzerinde bir fonksiyon çalıştırılır.

Alfabetik sıralama `ORDER BY Pname` ile yapılır. Varsayılan sıralama A'dan Z'yedir; Z'den A'ya sıralamak için sütunun yanına `DESC` yazılır.

Slayttaki çözüm ve sonucu (ekrandan, 00:10:00):

```sql
select pname
from project, works_on
where pnumber=pno
group by pname
having avg(hours)>30
order by pname
```

Sonuç tablosu (`pname`, `character varying(25)`): DatabaseSystems, InkjetPrinters, LaserPrinters, Middleware, OperatingSystems.

Labda kullanılan COMPANY veritabanının sütun adları alt çizgisizdir (ekrandan, 00:20:00): `employee(fname, minit, lname, ssn, bdate, address, sex, salary, superssn, dno)`, `department(dname, dnumber, mgrssn, mgrstartdate)`, `dept_locations(dnumber, dlocation)`, `project(pname, pnumber, plocation, dnum)`, `works_on(essn, pno, hours)`.

## 2. JDBC Nedir, Sürücü Projeye Nasıl Eklenir

Labın asıl konusu, bir Java uygulamasından veritabanına bağlanmak, sorgu göndermek ve sonucu almaktı. Bu, dönem projesinde de gerekecek bir beceridir.

JDBC, Java Database Connectivity'nin kısaltmasıdır. Elimizde Java'da yazılmış, belki bir arayüzü ve veri almaya uygun bileşenleri olan bir uygulama, öbür yanda da verileri tutan bir veritabanı vardır. Veritabanındaki verileri çekip uygulamanın ekranında göstermek ya da ekrandan gelen veriyi veritabanına kaydetmek isteyebiliriz. Bu ikisi arasında köprü görevini bir sürücü (driver) görür; JDBC budur.

Kullanılan veritabanı PostgreSQL olduğu için PostgreSQL'in sitesinden uygun JDBC sürücüsü indirilir. Sürücü bir JAR dosyasıdır. Projeye eklemek için Eclipse'te projeye sağ tıklanıp Properties açılır, Build Path bölümünde Libraries sekmesine gelinir, ek JAR dosyası eklenir (dosya yolu seçilir) ve Apply denir. Bundan sonra kodda şu satır yazılarak JDBC'nin bütün sınıfları ve metotları kullanılabilir:

```java
import java.sql.*;
```

## 3. İlk Konsol Uygulaması: Connection, Statement, ResultSet

İlk örnek soru (`Soru_1.java` dosyasının açıklamasında): "DatabaseSystems" projesinde çalışan kadın işçilerin ad, soyad ve maaşlarını listeleyin (ekrandan, 00:15:00).

### 3.1 Bağlantı nesnesi

Projede bir `main` metodu açılır. Bağlantıyı sağlayan sınıflardan biri `Connection`'dır. Bir `Connection` nesnesi `DriverManager.getConnection` ile oluşturulur. Bu metoda önce veritabanının adresi verilir: sırasıyla `jdbc`, `postgresql`, yerelde çalışıldığı için `localhost`, port numarası ve veritabanının adı.

Bu bilgiler pgAdmin'den bulunabilir. pgAdmin'de veritabanları oluşturulurken onlara ad verilmişti (örnekte `company_db`). Sunucunun Properties penceresinin Connection kısmında host adı, port numarası (`5432`) ve kullanıcı adı (`postgres`) görülür. Kullanıcı adı değiştirilmediyse herkeste `postgres`'tir. Adresten sonra virgülle kullanıcı adı ve şifre verilir. Örnekte kullanıcı adı ve şifre önce birer `String` değişkene atanıp oradan verildi; doğrudan tırnak içinde de yazılabilirdi. Şifre, kurulumda herkesin kendi verdiği şifredir.

### 3.2 Sorgu

Sorgu önce bir `String` değişkene atanır. Doğrudan metot parantezinin içine de yazılabilirdi, ama değişkene atamak kodu derli toplu tutar.

Sorgunun mantığı tablolar üzerinden kuruldu: proje adından proje numarası bulunur (`PROJECT`), `WORKS_ON`'da proje numarası eşlenip o projede çalışanların `Essn`'leri alınır, bunlar `EMPLOYEE`'deki `Ssn` ile eşlenip çalışan bilgilerine (ad, soyad, maaş, cinsiyet) ulaşılır. İki koşul vardır: proje adı istenen proje olacak ve cinsiyet kadın (`F`) olacak.

```java
String query = "SELECT fname, lname, salary FROM employee e, works_on w, project p"
             + " WHERE w.essn=e.ssn AND w.pno=p.pnumber AND e.sex='F' AND"
             + " pname='DatabaseSystems'";
```

(ekrandan, 00:15:00)

### 3.3 Statement ve executeQuery

Bağlantı kurulduktan sonra bağlantıdan bir `Statement` nesnesi oluşturulur (`createStatement`). Mantığı "sana bir sorgu göndereceğim, buna hazırlan"dır. `Statement`'ın `executeQuery` metodu verilen sorguyu çalıştırır ve sonucu bir `ResultSet` nesnesine koyar. Sorgu sonucu nasıl satırları ve sütunları olan bir tablo olarak geliyorsa, `ResultSet` de aynı şekilde bir tablo tutar.

Kısacası üç adım vardır: bir `Connection` nesnesi, bir `Statement` nesnesi ve sonuçları almak için bir `ResultSet` nesnesi.

### 3.4 ResultSet'i okumak

`ResultSet`'in bir imleci (cursor) vardır. `next()` metodu sırada bir satır varsa ona geçer ve `true` döner; satır kalmayınca `false` döner. Bu yüzden okuma bir `while` döngüsüne konur.

Sorgunun döndüreceği tablonun üç sütunu vardır: ad, soyad ve maaş. Her satırda birinci eleman `Fname` olduğu için `getString(1)` adı verir; ikinci sıradaki `getString(2)` soyadı verir; üçüncü sıradaki maaş `double` bir değişkene `getDouble(3)` ile alınır. İndeks yerine sütunun adı da yazılabilir: `getString("fname")` aynı sonucu verir. Değişkenlere verilen adlar (`fname`, `lname`, `salary`) önemli değildir. Okunan değerler `System.out.println` ile aralarında boşluk bırakılarak konsola yazılır.

Çıkışta iyi bir alışkanlık olarak önce `Statement`, sonra `Connection` kapatılır.

`Soru_1.java`'nın tamamı (ekrandan, 00:15:00 ve 00:25:00; şifre değeri yer tutucuyla değiştirildi, kapatma satırları anlatımdan):

```java
import java.sql.*;

public class Soru_1 {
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
}
```

Program çalıştırıldığında konsola iki satır (ad, soyad, maaş) geldi (ekrandan, 00:25:00).

> **Hocanın vurgusu:** Bağlantı oluştururken URL'yi doğru vermek önemlidir. Yerelde olunduğu için `localhost` yazıldı; internete bağlı başka bir sunucuda olunsaydı farklı bir adres yazılırdı.

## 4. Diğer Konsol Örnekleri: Yalnız Sorgu Değişir

Sonraki sorularda bağlantı, `Statement` ve `ResultSet` iskeleti aynı kaldı; değişen yalnız sorgu ve sonuçların okunduğu tiplerdi.

### 4.1 Chicago'daki departmanlarda çalışanlar

Soru: Chicago'da bulunan departmanlarda çalışanların adını, soyadını ve maaşını listeleyin. Departmanların bulunduğu yerler `DEPT_LOCATIONS` tablosundadır. Chicago'daki departmanın numarası buradan alınır ve `EMPLOYEE` tablosunda `Dno` ile eşlenir. Böylece iki tablo departman numarası üzerinden birleştirilir, koşul olarak konumun Chicago olması yazılır ve istenen üç sütun seçilir. Sonuçlar yine `while (rs.next())` ile okunup konsola yazıldı; bu sorgunun çıktısı bir öncekinden daha çok satırlıydı.

```java
String query = "SELECT fname, lname, salary FROM employee e," +
               " dept_locations dl WHERE e.dno = dl.dnumber AND dlocation = 'Chicago'";
```

(ekrandan, 00:30:00; satırın sonu ekranda kesik). Tablo listesine göre Chicago 8 numaralı departmanın (Sales) konumlarından biridir (ekrandan, 00:20:00). Sorgunun çıktısı sekiz satırdı (ekrandan, 00:30:00).

### 4.2 Departman başına çalışan sayısı

Soru: her departmandaki çalışan sayısını bulup departman adına göre alfabetik listeleyin. Bu soru önce öğrencilere düşünmeleri için verildi, sonra çözüldü.

Sonuçta bir sütunda departman adları, yanında o departmanda kaç kişinin çalıştığı olmalıdır. Departman adı `DEPARTMENT` tablosundadır, kimin hangi departmanda çalıştığı `EMPLOYEE` tablosundadır. İki tablo `Dnumber = Dno` ile birleştirilir. `Dname`'e göre gruplanınca `COUNT(*)` her departman adı altında kaç satır olduğunu sayar. En sonda alfabetik sıralama için `ORDER BY Dname` eklenir.

```java
String query = "SELECT dname, COUNT(*) FROM department d, employee e" +
               " WHERE d.dnumber = e.dno GROUP BY dname ORDER BY dname";

Statement s = conn.createStatement();
ResultSet r = s.executeQuery(query);

while (r.next()) {
    String dname = r.getString(1);
    int count = r.getInt(2);
    System.out.println(dname + " " + count);
}

s.close();
conn.close();
```

(ekrandan, 00:35:00)

Sonuç iki sütunludur. Birinci sütun departman adıdır, `getString(1)` ile alınır. İkinci sütun sayıdır; `int` bir değişkene atandığı için bu kez `getInt(2)` kullanılır. Çalıştırıldığında departman adları alfabetik sırayla, yanlarında çalışan sayılarıyla konsola yazıldı.

### 4.3 ProductX projesindeki kişi sayısı ve ortalama maaş

Soru: ProductX projesinde kaç kişi çalışıyor ve bunların ortalama maaşı nedir? Bu soru da önce öğrencilere bırakıldı.

`SELECT` kısmı sorunun içinde söyleniyor: kaç kişi için `COUNT`, ortalama maaş için `AVG`. Kimlerin projede çalıştığını bulmak için `PROJECT` ile `WORKS_ON` proje numarası üzerinden birleştirilir. Yalnız kişi sayısı istenseydi `WORKS_ON`'daki `Essn`'ler yeterli olurdu; ama maaş da istendiği için `EMPLOYEE`'ye de gidilir ve `Essn = Ssn` ile üçüncü tablo eklenir. ProductX'te çalışan satırlar `COUNT(*)` ile sayılır, bu satırların maaşlarının ortalaması `AVG(Salary)` ile alınır.

```sql
SELECT COUNT(*), AVG(salary)
FROM project, works_on, employee
WHERE pnumber = pno AND essn = ssn AND pname = 'ProductX';
```

<!-- BELİRSİZ: Soru 4'ün kodu karelerde görülmedi; sorgu anlatımdan ve tablo şemasından kuruldu. -->

Sonuçta sayı `getInt(1)`, ortalama maaş `getDouble(2)` ile alındı ve konsola yazıldı; en sonda bağlantılar kapatıldı.

## 5. SQLException ve Hata Yönetimi

Kod incelenirken bir öğrenci `main` metodunun başına eklenen `SQLException` kısmını sordu.

**Soru:** Veritabanı zaten belirlediğimiz kurallar çerçevesinde oluşturuluyor (birincil anahtarlar boş bırakılamıyor vb.). `main` fonksiyonuna `SQLException` da eklenmiş; bu konuda ne tür hatalarla karşılaşabiliriz?

**Cevap:** Eclipse bazı hataları hemen gösterir: yanlış bir noktalama işareti, unutulmuş noktalı virgül ya da tanımlanmamış bir değişken. Ama bazı durumlarda kod sözdizimi açısından tamamen doğrudur ve hata ancak çalışma anında ortaya çıkar; derleyici koda bakarak bunu anlayamaz. Örneğin bağlantı için kullanıcı adı ve şifre verilir, ama şifre yanlış yazılmış olabilir. Kod tıkır tıkır doğru görünür, bağlantı ise kurulamaz ve hatanın nereden geldiğini koda bakarak anlamak mümkün olmaz. Java, giriş-çıkış işlemlerinde ve SQL bağlantılarında olası bir hataya karşı önlem alınmasını zorunlu tutar. Bu yüzden metoda `throws SQLException` yazılır; böylece hata olursa nereden kaynaklandığı görülebilir. Exception fırlatılmıyorsa Java, kodun `try-catch` bloğu içine alınmasını ister (arayüzlü örnekte bu yol kullanıldı).

## 6. PreparedStatement ile Kullanıcıdan Parametre Almak

Önceki örneklerde sorgu kodun içine sabit yazılmıştı; kullanıcıdan veri alınmamıştı. Yeni soru: Ssn'i konsoldan girilen bir çalışanın soyadını ve maaşını gösterin.

### 6.1 Sorgu ve soru işareti

Başlangıç aynıdır: `DriverManager.getConnection` ile bağlantı kurulur. Bu soru tek tabloda çözülür, çünkü soyad ve maaş `EMPLOYEE`'dedir. Ssn'i kullanıcı vereceği için sorgu yazılırken bilinmez; yerine `?` konur:

```sql
SELECT Lname, Salary FROM EMPLOYEE WHERE Ssn = ?
```

### 6.2 Statement ile PreparedStatement farkı

Bu örnekte `Statement` yerine `PreparedStatement` kullanıldı. `PreparedStatement` bağlantının `prepareStatement(query)` metoduyla oluşturulur ve sorgu oluşturma anında gönderilir.

`Statement`'ta önce boş bir statement oluşturulur (`createStatement`), sorgu ancak `executeQuery(query)` dendiğinde gönderilir. Her `executeQuery` çağrısında sorgu yeniden gönderilir, yeniden sözdizimi denetiminden geçer ve öyle çalıştırılır. `PreparedStatement`'ta ise sorgu oluşturma anında gönderilir ve bir kez derlenir gibi denetlenir: "doğru yazılmış mı, bakalım". Sonra bu hazır sorgu bir kenarda bekler; her çalıştırıldığında artık kontrolden geçmiş bir sorgu olduğu için daha hızlı işlem yapılır.

> **Hocanın vurgusu:** Tekrar tekrar çalıştırılacak bir sorgu varsa, özellikle kullanıcıdan sürekli veri alıp ekrana sonuç döndüren uygulamalarda, `PreparedStatement` kullanmak performans açısından daha iyidir.

### 6.3 Parametreyi doldurmak ve sonucu okumak

Ssn kullanıcıdan bir `Scanner` ile alınır ve bir `String` değişkene atanır. Önce `clearParameters()` ile önceden kalmış başka parametre varsa temizlenir. Sonra `setString(1, ssn)` ile alınan değer birinci `?`'e yerleştirilir. Buradaki `1`, "ilk sıradaki bilinmeyen" anlamına gelir. Sorguda ikinci bir `?` olsaydı (örneğin Ssn ile birlikte başka bir bilgi de istenseydi), onun için `setString(2, ...)` yazılırdı. Bilinmeyen kalmayınca sorgu `executeQuery()` ile çalıştırılır ve sonuç yine `ResultSet`'e alınır.

Önceki örneklerde birçok satır geldiği için `while` döngüsü kullanılmıştı. Burada tek bir `if` yeterlidir, çünkü bir Ssn `EMPLOYEE` tablosunda tek bir kayda karşılık gelir ve sonuç en fazla bir satırdır. Sonuç varsa soyad birinci sütundan (`getString(1)`), maaş da bu kez sütun adıyla (`getDouble("salary")`) alındı; indeks olarak `2` de yazılabilirdi. Çalıştırıldığında girilen Ssn'e ait soyad ve maaş hemen konsola geldi. En sonda nesneler kapatıldı.

`Ornek_1.java` (ekrandan, 00:45:00 ve 00:50:00; `if` bloğunun içi ilk satırdan sonra anlatımdan):

```java
// Soru: numarasi verilen bir calisanin isim ve maas bilgileri gosteriliyor
Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/comp...", ...);

String query = "SELECT lname, salary FROM employee WHERE ssn = ?";
PreparedStatement p = conn.prepareStatement(query);

Scanner input = new Scanner(System.in);
System.out.print("Çalışanın SSN no'sunu giriniz: ");
String ssn = input.nextLine();

input.close();

p.clearParameters();
p.setString(1, ssn);

ResultSet r = p.executeQuery();

if (r.next ()) {
    String lname = r.getString(1);
    double salary = r.getDouble("salary");   // anlatımdan
    System.out.println(lname + " " + salary); // anlatımdan
}
```

> **Ek bilgi (derste anlatılmadı):** `PreparedStatement`'ın bir başka yararı güvenliktir. Kullanıcının girdiği değer sorgu metnine elle birleştirilmediği, parametre olarak gönderildiği için, girdiye SQL parçası yazılarak sorgunun değiştirilmesi (SQL injection) büyük ölçüde önlenir.

## 7. Arayüzlü Uygulama: Department Information

Konsol uygulamalarından sonra arayüzü olan bir form uygulaması incelendi.

### 7.1 Uygulamanın davranışı

Pencerenin başlığı "Department Information"dır. Kullanıcıdan bir departman numarası istenir. Üç düğme vardır: departman bilgisini göster, çalışan ekle ve kapat.

Departman numarası olarak 5 girilip "bilgi göster" düğmesine basıldığında, tablo o departmanda çalışanların adı, soyadı, Ssn'i, doğum tarihi, adresi gibi bilgileriyle doldu. Ayrıca düğmenin yanında ilk açılışta boş olan bir satırda departmanın adı (research) ve yöneticisinin adı yazdı. Olmayan bir departman numarası girildiğinde ise "böyle bir departman bulunmamaktadır" mesajı çıktı.

Veritabanı açısından düşünüldüğünde arka planda iki sorgu çalışır. Tablodaki bilgiler tek tablodan gelir: `EMPLOYEE` tablosundan `Dno`'su 5 olan çalışanlar. Üstteki departman adı ve yönetici adı için ise `DEPARTMENT` tablosuna gidilir; departman numarası 5 olan departmanın adı ve yöneticisinin Ssn'i bulunur, bu Ssn `EMPLOYEE` tablosunda eşlenip yöneticinin adı ve soyadına ulaşılır.

"Çalışan ekle" düğmesine basıldığında sırayla giriş pencereleri açılır: ad, soyad, Ssn, doğum tarihi (yıl-ay-gün biçiminde) ve departman numarası istenir. Her pencerede OK'e basılınca bir sonraki gelir. Ekleme bitince çalıştırılan `INSERT` komutu konsola da yazdırıldı. Ardından 5 numaralı departman için yeniden bilgi gösterildiğinde eklenen satır tabloda göründü.

### 7.2 Sınıf yapısı ve yapıcı metotlar

`main` metodu `DepInfo` adlı bir sınıfta tanımlıdır. Burada yine `DriverManager.getConnection` ile bağlantı kurulur (bu projeye de JDBC sürücüsünün eklenmiş olması gerekir). Sonra bir frame oluşturulur.

Java'daki GUI uygulamalarında temel hiyerarşi şöyledir: en altta bir çerçeve (frame) vardır, üstüne bir panel konur, bileşenler (düğme, etiket, metin kutusu, tablo) panele yerleştirilir.

Projede üç sınıf vardır: `DepInfo`, `TDFrame` ve `TDPanel` (ekrandan, 00:55:00). Frame, `TDFrame` sınıfından oluşturulur ve oluşturulurken bağlantı nesnesi parametre olarak gönderilir:

```java
public class DepInfo {
    public static void main (String args []) throws SQLException, IOException {
        String user, pass;
        user = "postgres";
        pass = "<şifre>";
        Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/comp...", ...);

        JFrame frame = new TDFrame(conn);
        frame.setVisible(true);
    }
}
```

(ekrandan, 00:55:00; satır sonları ekranda kesik) Java'da bir sınıftan nesne oluşturulurken önce yapıcı metot (constructor) çalışır. Yapıcı metot sınıfla aynı adı taşır. Sınıfta parametre almayan ve bağlantı nesnesini parametre olarak alan iki yapıcı vardır; bağlantı gönderildiği için parametreli olan çalışır.

> **Ders sonrası not:** Derste parametreli bir yapıcı yazıldığında Java'nın parametresiz (boş) yapıcının da yazılmasını zorunlu tuttuğu söylendi. Doğrusu şudur: Java bunu zorunlu tutmaz. Sınıfta hiçbir yapıcı yazılmazsa derleyici parametresiz bir yapıcıyı kendisi ekler; parametreli bir yapıcı yazıldığında bu otomatik yapıcı artık eklenmez. Bu yüzden boş yapıcı yalnız kodda `new Sinif()` biçiminde parametresiz nesne oluşturuluyorsa (ya da bir alt sınıf ya da araç bunu gerektiriyorsa) elle yazılmalıdır.

Frame'in yapıcısında başlık "Department Information" yapılır, pencerenin çarpısına basılınca programın kapanması ayarlanır, pencerenin genişliği, yüksekliği ve ekrandaki ilk konumu belirlenir. Ardından üzerine bir panel eklenir; panel de yine bağlantı nesnesini alan kendi yapıcısıyla oluşturulur.

### 7.3 Panel ve tablo

Panelde tablo sütunlarının adları bir `Object` dizisine konur. `Object` dizisinin özelliği her türden veriyi tutabilmesidir: normal bir dizi tek tipte veri tutarken, `Object` dizisinin bir elemanı `String`, bir sonraki `Integer` olabilir. Sütun adlarının hepsi `String` olsa da, altına doldurulacak değerlerin tipleri farklı olabileceği için bu yapı seçildi.

Panelin alanları ve yapıcısının başı (ekrandan, 01:15:00):

```java
class TDPanel extends JPanel{
    private final JLabel inputLbl   = new JLabel("Bir departman numarasi giriniz: ");
    private final JTextField txt    = new JTextField(2);
    private final JButton btn1      = new JButton("Dept. Bilgisi Goster");
    private final JButton btn2      = new JButton("Calisan Ekle");
    private final JButton btn3      = new JButton("Kapat");
    private final JLabel outputLbl  = new JLabel(" ");
    private final DefaultTableModel calisanlar;
    private Connection conne;

    public TDPanel(Connection conn){
        Object[] columnNames = {"Ad", "Soyad", "SSN", "DTarihi", "Address", "Cinsiyet", "Maas"};
        calisanlar = new DefaultTableModel(columnNames, 0);
        JTable tbl = new JTable(calisanlar);
        JScrollPane sp = new JScrollPane(tbl);
        add(inputLbl);
        ...
```

Başlangıçta boş olan `outputLbl`, sorgudan sonra departman adını ve yöneticiyi gösterir.

Tablo için önce bir `DefaultTableModel` oluşturulur (örnekte adı "çalışanlar"); ona sütun adları ve başlangıç satır sayısı (sıfır) verilir. Bu model bir `JTable`'a bağlanır. Tablonun görünür olması ve satırlar çoğaldığında (örnekte 5 satır vardı, ama çok daha fazla olabilirdi) hepsinin görülebilmesi için `JTable` bir `JScrollPane` içine konur. Son olarak bütün etiketler, düğmeler ve kaydırma paneli `add` ile panele eklenir.

### 7.4 "Bilgi göster" düğmesi: göster metodu

Düğmelerin eylemleri belirlenir: birinci düğmeye tıklanınca `goster` metodu çalışır.

Metot önce departman numarasını metin kutusundan alır. İlk sorgu departman adını ve yöneticinin adını, soyadını getirir: `DEPARTMENT` ile `EMPLOYEE` yönetici Ssn'i üzerinden eşlenir, departman numarası kullanıcıdan alınan değerdir.

```java
private void goster()  {
int dnum = Integer.parseInt(txt.getText());
String query ="SELECT dname, fname, lname FROM employee, department WHERE ssn = mgrssn A...";
PreparedStatement p;

    try{
        p = conne.prepareStatement(query);
        ResultSet r;
        r = p.executeQuery();
        calisanlar.setRowCount(0);

    if (!r.next ()){
            outputLbl.setText("Boyle bir departman bulunmamaktadir! ");
        }else{
    String dname = r.getString(1);
    String y_fname = r.getString(2);
    String y_lname = r.getString(3);
    outputLbl.setText("Departman ismi: " + dname + " Yoneticisinin ismi: " + y_fname + ...);
    p.close();
```

(ekrandan, 01:05:00; sorgu satırının sonu ekranda kesik, departman numarası koşulu bu kısımda yer alır)

Bağlantının kurulup kurulamadığından emin olmak için JDBC ya exception'ın `throws` ile fırlatılmasını ya da kodun `try-catch` içine alınmasını ister. Burada `try-catch` kullanıldı: yapılmak istenen işlemler `try` bloğuna yazılır, yapılamazsa `catch` bloğu `SQLException`'ı yakalayıp hatayı bildirir.

`try` içinde bağlantıdan `prepareStatement(query)` ile sorgu hazırlanır, çalıştırılır ve sonuç `ResultSet`'e alınır. Önce tablonun içinde daha önceki bir aramadan kalan satırlar varsa `setRowCount(0)` ile temizlenir; aksi halde düğmeye her basıldığında aynı satırlar tekrar tekrar eklenirdi.

Sonuç yoksa çıktı etiketine "böyle bir departman bulunmamaktadır" yazılır. Sonuç varsa üç değer alınır: birincisi departman adı, diğerleri yöneticinin adı ve soyadı; bunlar çıktı etiketine "departman adı ..., yöneticisinin adı ..." biçiminde yazılır. Ardından bu statement kapatılır.

İkinci sorgu tabloyu doldurur ve farklı bir prepared statement ile çalışır:

```sql
SELECT * FROM employee WHERE dno = <dnum>
```

<!-- BELİRSİZ: İkinci sorgunun tam metni karelerde görülmedi; anlatımdan kuruldu. -->

`SELECT *` kullanıldığı için sütunlar veritabanındaki `EMPLOYEE` tablosunun sırasıyla gelir: birinci sırada `Fname`, ikincide `Minit` (çalışanın ikinci adının baş harfi), üçüncüde `Lname`, dördüncüde `Ssn`, sonra 5, 6, 7, 8 diye öbür sütunlar. Tablo şemasına göre sıra `fname`, `minit`, `lname`, `ssn`, `bdate`, `address`, `sex`, `salary`, `superssn`, `dno`'dur (ekrandan, 00:20:00). Tabloda gösterilecek yedi alan (Ad, Soyad, SSN, DTarihi, Address, Cinsiyet, Maas) bu sıraya bağlı kalınarak seçilir: 1, 3, 4, 5, 6, 7 ve 8. sütunlar. Alınan değerler bir `Object` dizisine konur (örnekte hepsi `String` olarak alındı) ve bu dizi `addRow` ile tablo modeline yeni bir satır olarak eklenir. Böylece her değer kendi sütun başlığının altına yerleşir. İş bitince prepared statement kapatılır.

## 8. executeQuery, executeUpdate ve Commit

### 8.1 "Çalışan ekle" düğmesi: ekle metodu

İkinci düğmeye tıklanınca `ekle` metodu çalışır. Bu metot `JOptionPane` ile üretilen giriş pencerelerini (input dialog) sırayla açar; alınmak istenen her veri için bir pencere vardır. Bu yol yalnız giriş pencerelerini göstermek için seçildi; tek bir formda bütün alanları almak gibi başka seçenekler de vardır.

Alınan değerler (ad, soyad, Ssn, doğum tarihi, departman numarası) bir `INSERT INTO` komutuna yerleştirilir. Artık bir sorgu değil, bir ekleme yapılmaktadır. Sütun adları açıkça yazılmazsa değerler verildikleri sırayla tablonun sütunlarına sırayla eklenir; bu yüzden hangi sütunlara ekleme yapılacağı açıkça belirtildi, sonra `VALUES` içinde değerler verildi.

```java
String maas      = JOptionPane.showInputDialog("Calisan maasini giriniz");
String dno       = JOptionPane.showInputDialog("Calisanin departman numarasini giriniz");

String query = "INSERT INTO employee(fname, lname, ssn, bdate, address, sex, salary, dno)"
             + " VALUES( '" + ad + "', '" + soyad + "', '" + ssn + "' ,'" + dtarih + ...
             + "', '" + sex + "', " + maas + ", " + dno + " )";

System.out.println(query);

Statement s = null;
    try {
        s = conne.createStatement();
        s.executeUpdate(query);
        conne.setAutoCommit(false);
        conne.commit();
        s.close();
}catch(SQLException e){
        e.printStackTrace();
}
```

(ekrandan, 01:10:00; birkaç satır ekranda kesik). Uygulamada ad, soyad, Ssn, doğum tarihi, adres, cinsiyet, maaş ve departman numarası için ayrı giriş pencereleri açılır.

Komut, ne eklendiği görülsün diye `System.out.println` ile konsola da yazdırıldı. Asıl iş ise veritabanına yazmaktır: bunun için bağlantıdan `createStatement` ile bir statement oluşturuldu ve komut çalıştırıldı.

### 8.2 executeQuery ile executeUpdate

Önceki örneklerde `executeQuery` kullanılıyordu, çünkü hepsi `SELECT` sorgusuydu ve sonuç bir `ResultSet` olarak dönüyordu. Burada `executeUpdate` kullanıldı, çünkü veriyi değiştiren bir komut (DML) çalıştırılıyor. Ekleme, güncelleme gibi komutlarda kullanılacak metot `executeUpdate`'tir. Kısacası iki çalıştırma metodu vardır: `executeQuery` ve `executeUpdate`.

> **Ders sonrası not:** Derste `executeUpdate`'in `INSERT`, `UPDATE` ve "yeni tablo oluştururken `CREATE`" için kullanıldığı, bunların DML komutu olduğu söylendi. `executeUpdate` gerçekten `INSERT`, `UPDATE`, `DELETE` (DML) ile birlikte `CREATE TABLE` gibi komutlar için de kullanılır; ancak `CREATE` bir DML değil, DDL (veri tanımlama) komutudur. `executeUpdate` DML komutlarında etkilenen satır sayısını döndürür.

### 8.3 Commit ve auto-commit

Komut çalıştıktan sonra yapılan değişiklikler commit edildi. Commit, veritabanında yapılan değişiklikleri kalıcı olarak kaydetmektir. Normalde JDBC bağlantısında auto-commit açıktır: her komut çalıştığı anda kaydedilir. Bu örnekte commit'in gösterilmesinin nedeni şudur: bazen birkaç statement çalıştırıp hepsi bittikten sonra ne zaman kaydedileceğine kendiniz karar vermek isteyebilirsiniz. Bunun için önce `setAutoCommit(false)` yapılır, komutlar çalıştırılır ve en sonda `commit()` çağrılır. Ardından statement kapatıldı.

Örnek kodda `setAutoCommit(false)` çağrısı `executeUpdate`'ten sonra, `commit()`'ten hemen önce yer alıyordu (ekrandan, 01:10:00).

> **Ders sonrası not:** Bu sırayla `INSERT`, auto-commit henüz açıkken çalıştığı için çalıştığı anda kaydedilir; sonraki `setAutoCommit(false)` ve `commit()` ona bir şey katmaz. Birkaç komutu tek seferde kaydetmek isteniyorsa `setAutoCommit(false)` komutlardan önce çağrılmalı, `commit()` en sonda yapılmalıdır:

```java
conne.setAutoCommit(false);
Statement s = conne.createStatement();
s.executeUpdate(query1);
s.executeUpdate(query2);
conne.commit();
s.close();
```

> **Ek bilgi (derste anlatılmadı):** PostgreSQL JDBC sürücüsünde auto-commit açıkken `commit()` çağrılırsa sürücü büyük olasılıkla hata (`SQLException`) verir; bu yüzden `commit()` kullanılacaksa öncesinde `setAutoCommit(false)` yapılmalıdır. Auto-commit kapalıyken işlemlerden biri başarısız olursa `rollback()` ile o ana kadarki değişiklikler geri alınabilir.

### 8.4 "Kapat" düğmesi

Üçüncü düğme bağlantıyı kapatır, pencereyi görünmez yapar ve programdan çıkar.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): COMPANY veritabanında ortalama 30 saatten fazla çalışılan projelerin adlarını alfabetik sırayla listeleyin.

> **Çözüm (derste verildi):** `PROJECT` ile `WORKS_ON` proje numarası üzerinden birleştirilir, `Pname`'e göre gruplanır, `HAVING AVG(Hours) > 30`, `ORDER BY Pname`. Sonuç: DatabaseSystems, InkjetPrinters, LaserPrinters, Middleware, OperatingSystems (ekrandan, 00:10:00). Sorgu metni 1. bölümdedir.

**Soru 2** (ekrandan, 00:15:00): "DatabaseSystems" projesinde çalışan kadın çalışanların adını, soyadını ve maaşını JDBC ile listeleyen bir Java programı yazın.

> **Çözüm (derste verildi):** `PROJECT`, `WORKS_ON`, `EMPLOYEE` birleşimi; `e.sex='F'` ve `pname='DatabaseSystems'` koşulu; `Connection` → `Statement` → `executeQuery` → `while (rs.next())`. Kod iskeleti 3. bölümdedir.

**Soru 3** (derste sözlü, 00:26:03; kod ekrandan, 00:30:00): Chicago'da bulunan departmanlarda çalışanların adını, soyadını ve maaşını listeleyin.

> **Çözüm (derste verildi):** `EMPLOYEE` ile `DEPT_LOCATIONS` departman numarası üzerinden birleştirilir, konum Chicago koşulu yazılır. Sorgu 4.1'dedir.

**Soru 4** (derste sözlü, 00:27:52): Her departmandaki çalışanların sayısını bulup departman adına göre alfabetik olarak listeleyin.

> **Çözüm (derste verildi):** `SELECT dname, COUNT(*) FROM department d, employee e WHERE d.dnumber = e.dno GROUP BY dname ORDER BY dname` (ekrandan, 00:35:00). Sonuç `getString(1)` ve `getInt(2)` ile okunur.

**Soru 5** (derste sözlü, 00:35:36): ProductX projesinde kaç kişi çalışıyor ve bunların ortalama maaşı nedir?

> **Çözüm (derste verildi; kod karelerde görülmedi):** `SELECT COUNT(*), AVG(salary) FROM project, works_on, employee WHERE pnumber = pno AND essn = ssn AND pname = 'ProductX';` Sonuç `getInt(1)` ve `getDouble(2)` ile okunur.

**Soru 6** (derste sözlü, 00:41:42; kod ekrandan, 00:45:00): Ssn'i konsoldan girilen bir çalışanın soyadını ve maaşını gösteren bir program yazın.

> **Çözüm (derste verildi):** `SELECT lname, salary FROM employee WHERE ssn = ?` sorgusu `prepareStatement` ile hazırlanır, `Scanner` ile alınan değer `setString(1, ssn)` ile yerleştirilir, tek satır beklendiği için `if (rs.next())` ile okunur. Kod iskeleti 6. bölümdedir.

## Dersin Toparlaması

Lab, önceki labın `GROUP BY`/`HAVING`/`ORDER BY` konusunu bir soruyla tekrar ettikten sonra bir Java uygulamasından PostgreSQL veritabanına JDBC ile bağlanmayı gösterdi. Her örnekte aynı iskelet kullanıldı: sürücü projeye eklenir, `DriverManager.getConnection` ile URL, kullanıcı adı ve şifre verilerek bağlantı kurulur, bir `Statement` ya da `PreparedStatement` üzerinden sorgu çalıştırılır ve sonuç `ResultSet`'ten satır satır, sütun indeksi ya da adıyla, uygun tipte okunur; iş bitince nesneler kapatılır. Konsol örneklerinde yalnız sorgu değişti; kullanıcıdan parametre alınan örnekte `?` ve `setString` ile `PreparedStatement`'ın hem kullanımı hem de tekrar eden sorgulardaki performans avantajı görüldü. `SQLException` için `throws` ya da `try-catch` gerektiği açıklandı.

Son olarak Swing ile yazılmış bir departman bilgi uygulaması incelendi: frame-panel-bileşen hiyerarşisi, bağlantının yapıcı metotlarla sınıflara aktarılması, `DefaultTableModel`/`JTable`/`JScrollPane` ile tablo gösterimi, iki sorguyla departman ve çalışan bilgisinin getirilmesi, giriş pencereleriyle alınan değerlerin `INSERT` ve `executeUpdate` ile veritabanına yazılması ve auto-commit'in kapatılıp elle `commit` yapılması. Bu yapı, arayüzlü ve veritabanına bağlanan bir uygulama yazmak için temel oluşturur.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
