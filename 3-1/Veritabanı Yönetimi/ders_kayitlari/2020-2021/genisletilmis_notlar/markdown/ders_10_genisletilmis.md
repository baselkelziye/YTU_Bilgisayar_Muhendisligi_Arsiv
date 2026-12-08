# Ders 10 Genişletilmiş Notu: Veritabanı Programlama ve XML ile Yarı Yapısal Veri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Nerede Kaldık: İlişkisel Model ve Yönetim Konuları
- 2. Veritabanı Programlamanın Temelleri
- 3. Programlamanın Üç Yaklaşımı
- 4. Gömülü SQL
- 5. Dinamik SQL ve SQLJ
- 6. API Yaklaşımı: JDBC
- 7. Saklı Yordamlar ve Fonksiyonlar
- 8. Saklı Fonksiyon ve Tetikleyici Örnekleri
- 9. XML'e Giriş
- 10. XML Sözdizimi, İyi Biçimli ve Valid XML
- 11. XML ile İlişkisel Modelin Karşılaştırılması
- 12. Yapısal, Yarı Yapısal ve Yapısal Olmayan Veri
- 13. Yarı Yapısal Veri Modeli: SSDM Grafı
- 14. DTD ile Valid XML
- Örnek Sorular

## 1. Nerede Kaldık: İlişkisel Model ve Yönetim Konuları

Hoca derse, ilişkisel modelin genel olarak bittiğini söyleyerek başladı. Haftada üç saatlik bir derste ilişkisel modeli tam olarak oturtmak kolay değildir, çünkü çok kapsamlı bir konudur. Hocanın benzetmesiyle, derste bu konunun "kapısını açıp odaya girdik ve şöyle bir dolaştık", ama odada çok şey var. Örneğin tasarım tarafında normalizasyon hiç işlenmedi. İlişkisel cebir denince akla sistemin ilişkisel cebir ağacını nasıl optimize ettiği (sorgu planlama) gelir; bu da ayrı bir sistem tasarımı konusudur. SQL'in de çok ileri seviyeleri vardır. Hoca bu konularda kendini geliştirmek isteyenlerin internetteki eğitimlere ve sertifika programlarına başvurabileceğini söyledi.

Sonraki konular daha çok veritabanı yönetimi (administration) üzerineydi. Ders belirli bir veritabanı ürününe bağlı kalmadan bu alanın ana başlıklarını ele alıyor:

- **Veritabanı bütünlüğünün programlanması:** Tutarlılığı sağlayacak fonksiyonlar yazmak. Tetikleyiciler (triggers) ve doğrulamalar (assertions) ile işin içine "şöyle olursa ne olur" mantığı katıldı. Departman maaşıyla ilgili örnek bunlardan daha kapsamlı bir örnekti.
- **Veritabanı güvenliği:** Bilgi sistemlerinin çekirdeğindeki veritabanlarında güvenlik oradan başlar. Sistem seviyesinde yetkilendirme (isteğe bağlı erişim) ve zorunlu (mandatory) erişim denetimi görüldü; ikisi aynı anda da kullanılabilir. Bunun dışında şifreleme, SQL Injection ve Truva atı (Trojan horse) gibi saldırı türleri de bu alanın konularıdır.

Bu dersin konusu veritabanı programlamadır: gömülü SQL, JDBC ve saklı yordamlar. Hoca PHP gibi web programlama dillerini çıkardığını, daha temel yaklaşımlara odaklanacağını söyledi. Dersin ikinci yarısında ise ilişkisel modele alternatif olabilecek ve NoSQL'e geçişin ilk adımı sayılabilecek XML veritabanları işlendi.

Hoca, programlama konularının derste yalnız kod gösterilerek anlatılmasının çok verimli olmadığını vurguladı. En iyisi bir ortam kurup kodu yazmak ve çalıştırmaktır. Slayttaki kodu olduğu gibi kopyalamak çalışmaz, çünkü her ortamın kendi kuralları vardır. SQL bile sistemden sisteme değişir; Oracle'da yazılan bir sorgu PostgreSQL'de çalışmayabilir. Derste standartlar çerçevesinde bu işlerin nasıl yazıldığı ve programların ne yaptığı anlatıldı. Sözdizimi ayrıntısına çok girilmedi.

## 2. Veritabanı Programlamanın Temelleri

### 2.1 Temel adımlar ve üç katmanlı mimari

Önceki derste yapılan girişe göre veritabanı programlamanın temel adımları şunlardır (ekrandan, 00:10:00):

1. İstemci programı veritabanı sunucusuna bir bağlantı (connection) açar.
2. İstemci programı veritabanına sorgular ve/veya güncellemeler gönderir (submit).
3. Veritabanı erişimine artık gerek kalmadığında istemci programı bağlantıyı kapatır.

Hoca bu slaytın üzerine bir çizim yaptı: solda $C_1, C_2, \ldots, C_{100}$ gibi çok sayıda istemci, ortada bir ara katman ve sağda DBMS. İstemcilerin istekleri ortadaki katmanda toplanıp sınırlı sayıda bağlantıyla DBMS'e iletilir; çizimin altına "connection pooling" yazıldı.

Günümüzde üç katmanlı mimari yaygındır: sunum katmanı (presentation layer), uygulama katmanı (application layer) ve veritabanı katmanı. Bu mimarinin bize bakan en büyük avantajı, orta katmanda yapılan **bağlantı havuzudur (connection pooling)**. Böylece veritabanı, açabileceği bağlantı sayısının çok üstünde kullanıcıya aynı anda hizmet verebilir.

Bağlantı sayısının sınırlı olmasının nedeni, her bağlantının veritabanında kilitler, tampon havuzu gibi kaynaklar kullanmasıdır. Ana bellek ne kadar büyük olursa olsun milyonlarca kişiye bölünemez. Öte yandan kullanıcılar bu kaynağı sürekli kullanmaz; bir form doldurur, bir işlem yapar ve arada bir sorgu gönderir. Bu durumda bir zamanlama ortamı gerekir. Hoca bunu işletim sistemindeki süreç zamanlamasına (process scheduling) benzetti: orada sistem seviyesinde süreçler zamanlanır, burada bağlantı seviyesinde kıymetli veritabanı kaynakları kullanıcılar arasında paylaştırılır.

### 2.2 Empedans uyumsuzluğu

Veritabanı programlamada birçok farklı ortam etkileşime girdiği için **empedans uyumsuzluğu (impedance mismatch)** ortaya çıkar. Verinin üretilme tarzı, karşı tarafa iletilmesi ve karşı taraftaki programın onu işleme tarzı farklıdır.

- **Veri tipleri:** En basit fark buradadır. Bir tamsayı (`integer`) ya da `double` farklı sistemlerde farklı büyüklüklerde tutulabilir. Veritabanındaki `VARCHAR` gibi bir tip, programda `String`'e karşılık gelir. Bu dönüşümler (casting) arka planda ek yazılımlar gerektirir ve sistemin gerçeklenmesini karmaşıklaştırır.
- **Küme ve torba:** Teoride ilişkisel model küme (set) esaslıdır. Gerçek sistemler ise tekrar eden satırlara izin veren torba (bag) esaslı çalışır.

## 3. Programlamanın Üç Yaklaşımı

Veritabanını programlamanın üç ana yolu vardır:

1. **Gömülü yaklaşım (Embedded SQL):** SQL komutları C, Java gibi bir ana dilin içine gömülür.
2. **Kütüphane (API) yaklaşımı:** Veritabanına bağlanmayı ve sorgu sonuçlarını işlemeyi sağlayan fonksiyonlar içeren bir kütüphane kullanılır. C tarafında SQL/C kütüphaneleri, Java tarafında daha çok JDBC kullanılır.
3. **Saklı yordamlar (stored procedures):** C ya da Java gibi bir üst uygulama dili yerine veritabanı sisteminin kendi sağladığı dil kullanılır. Bu dilde değişken tanımlanabilir, `WHILE` ve `FOR` gibi döngülerle veri işlenebilir. Ancak C veya Java'daki gibi bellek ayırma (memory allocation) ya da işaretçilerle sistem kaynaklarını denetleme yoktur; dil daha üst seviyelidir.

Hoca karşılaştırmayı iki eksende yaptı:

- **Hız:** En hızlısı üçüncü yaklaşım (saklı yordam), sonra ikinci (API), en yavaşı birinci (gömülü SQL). Saklı yordamda empedans uyumsuzluğundan doğan dönüşümler ve gecikmeler yoktur.
- **Yapılabilecek işler:** İlk iki yaklaşımda ana dilin sağladığı her şey yapılabilir. Hoca, bütün sistemlerin ve işletim sistemi çekirdeklerinin büyük ölçüde C/C++ ile yazıldığını hatırlatarak bu dillerin yeteneğinin çok geniş olduğunu söyledi. Saklı yordamlarda yapılabilecek işler daha azdır ve dil o kadar esnek değildir.

Gömülü SQL ile API arasındaki fark da şudur: Gömülü SQL'de kodun önce bir ön işleme (preprocess) aşamasından geçmesi gerekir. Bu derleme süresini uzatır ve farklı platformlarda kodun yeniden derlenmesini gerektirir. API yaklaşımı ise daha hızlı ve daha taşınabilirdir (portable).

Slayttaki özet ("Application Programs", ekrandan, 00:15:00) şöyledir:

| Yaklaşım | Slayttaki nitelendirme |
|---|---|
| 1. Gömülü komutlar (Embedded SQL, SQLJ) | Veritabanı komutları genel amaçlı bir dile gömülür. Yavaş ve taşınabilir değil (farklı platformlarda yeniden derleme gerekir). |
| 2. Veritabanı fonksiyonları kütüphanesi (JDBC) | Ana dile veritabanı çağrıları için sunulur (API). Hızlı ve yürütme düzeyinde taşınabilir (DBMS'e özgü sürücü üzerinden). Uygulama aynı anda birkaç farklı veritabanına erişebilir. |
| 3. Yepyeni, tam teşekküllü bir dil | Empedans uyumsuzluğunu en aza indirir. En hızlıdır ama çok esnek değildir. |

## 4. Gömülü SQL

### 4.1 Gömülü bölgeler ve ortak değişkenler

API yaklaşımında yalnız bir kütüphane eklenir; C jargonuyla `include`, Java'da `import` edilir ve o kütüphanenin API'leri programın içinden kullanılır. Gömülü SQL'de ise durum farklıdır. Hocanın ifadesiyle programın içinde "yabancı bir madde" vardır ve program çalışmaya başlamadan önce bu malzemenin "hazmedilmesi", yani ön işlemeden geçirilmesi gerekir.

Bu yüzden kodun içinde gömülü bölgeleri gösteren özel bir sözdizimi kullanılır:

- Her gömülü SQL komutu `EXEC SQL` ile başlar.
- Ortak değişkenler (shared variables, host variables) `BEGIN DECLARE SECTION` ile `END DECLARE SECTION` arasında tanımlanır. Bunlar uygulama programı ile veritabanı arasında kullanılan değişkenlerdir.
- SQL komutunun içinde ortak değişkenin önüne iki nokta (`:`) konur. Gömülü bölgenin dışında aynı değişken normal bir değişken gibi, iki nokta olmadan kullanılır. Gömülü SQL'i diğer ortamlardan ayıran ve ilk bakışta tanınmasını sağlayan işaret budur.
- Bağlantı açma, kullanıcı hesabıyla yetkilendirme ve bağlantıyı kapatma için de gömülü SQL'in kendi komutları vardır.

Slaytta görülen declare bölümünün sonu ve bağlantı komutları şunlardır (ekrandan, 00:05:00):

```sql
    float salary, raise;
    int dno, dnumber, SQLCODE, ...;
EXEC SQL END DECLARE SECTION;

-- Bağlantı (birden çok bağlantı açılabilir ama yalnız biri etkindir)
CONNECT TO server-name AS connection-name
AUTHORIZATION user-account-info;
-- Etkin bağlantıdan başka birine geçiş
SET CONNECTION connection-name;
-- Bağlantıyı kapatma
DISCONNECT connection-name;
```

Hoca, bu sözdiziminin ayrıntılarının bir ürün geliştirilecekse çalışılması ve örnek kodlar denenerek öğrenilmesi gerektiğini söyledi.

### 4.2 Tek satır dönen sorgu

İlk örnek ("Example1: retrieving single tuple"), derste kullanılan çalışan (employee) veritabanı üzerindedir. Slayttaki kod şöyledir (ekrandan, 00:20:00):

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

Slaytta `WHERE` koşulu `==` ile yazılmıştır; SQL'de karşılaştırma işleci `=`'dir.
 Program bir döngü içinde kullanıcıdan bir SSN (Social Security Number, kimlik numarası) alır. Bu kimlik numarasına sahip çalışanın bilgileri, `SELECT ... INTO` ile programdaki ortak değişkenlere aktarılır: ad (`fname`), soyad (`lname`), adres ve maaş (`salary`). Bu aktarma sırasında empedans uyumsuzluğu giderilir.

Hata durumu bir bayrakla izlenir. SQL komutunun döndürdüğü `SQLCODE` değeri 0 ise komut doğru çalışmıştır ve program sonucu ekrana basar. Sıfırdan farklı değerler bağlantı hatası gibi farklı hata durumlarını gösterir. Sonra döngü devam eder.

Slaytta yalnız `SQLCODE == 0` kontrolü vardır; değilse "SSN does not exist" mesajı basılır. Hocanın andığı 10, 20, 30 gibi değerler slaytta yoktur, sözlü örnektir.

> **Ders sonrası not:** SQL standardında `SQLCODE` büyük olasılıkla şöyle yorumlanır: 0 başarı, 100 "veri bulunamadı", negatif değerler hata.

SSN birincil anahtar olduğu için sorgu yalnız bir satır döndürür. Bu yüzden sonuç kümesini işlemek için ek bir şey yapmaya gerek kalmaz.

### 4.3 Çok satır dönen sorgu ve imleç

Birden çok satır (tuple) döndüğünde bu satırların üzerinde **imleç (cursor)** ile dolaşmak gerekir. İmleç, programlama dillerindeki iterasyonun veritabanı tarafındaki adıdır.

Slayttaki özet maddeler şunlardır: birden çok satırı işlemek için bir imleç (iteratör) gerekir; `FETCH` komutları imleci bir sonraki satıra taşır; `CLOSE CURSOR` sorgu sonuçlarının işlenmesinin bittiğini gösterir. Slayttaki kod (ekrandan, 00:25:00):

```c
//Program Segment E2:
0)  prompt("Enter the Department Name: ", dname)
1)  EXEC SQL
2)  select DNUMBER into :dnumber
3)  from DEPARTMENT where DNAME = :dname ;
4)  EXEC SQL DECLARE EMP CURSOR FOR
5)  select SSN, FNAME, MINIT, LNAME, SALARY
6)  from EMPLOYEE where DNO = :dnumber
7)  FOR UPDATE OF SALARY ;
8)  EXEC SQL OPEN EMP ;
9)  EXEC SQL FETCH from EMP into :ssn, :fname, :minit, :lname, :salary
10) while (SQLCODE == 0) {
11)     printf("Employee name is:", fname, minit, lname)
12)     prompt("Enter the raise amount: ", raise)
13)     EXEC SQL
14)     update EMPLOYEE
15)     set SALARY = SALARY + :raise
16)     where CURRENT OF EMP ;
17)     EXEC SQL FETCH from EMP into :ssn, :fname, :minit, :lname, :salary
18) }
19) EXEC SQL CLOSE EMP ;
```

Hoca slayta, 4-7. satırlardaki imleç tanımının yanına "@compile time", açma ve çekme satırlarının yanına "@runtime" yazdı. Önce kullanıcının verdiği departman adından departman numarası (`DNUMBER`) bulunur.

İkinci örnekte declare bölümünde önceki tanımlara ek olarak bir imleç tanımlanır. Program kullanıcıdan bir departman adı alır. İmleç, `employee` tablosunda bu departmanda çalışanların bilgilerini seçen sorgu üzerine kurulur. Amaç bu çalışanların maaşlarını güncellemektir. Bu yüzden imleç tanımına `FOR UPDATE OF salary` ifadesi eklenir. İmleç yalnız okuma amacıyla kullanılsaydı bu ifadeye gerek olmazdı. Ancak imleç tabloda dolaşırken değişiklik de yapılacaksa bu ifade gerekir.

Akış şöyledir:

1. İmleç tanımlanır (`DECLARE`). Bu aşamada henüz hareket yoktur, yalnız bir tanım yapılmıştır.
2. İmleç açılır (`OPEN`).
3. `FETCH` komutlarıyla satırlar sırayla ortak değişkenlere (SSN, ad vb.) çekilir. Artık kod çalışma zamanındadır ve seçilen departmandaki çalışanların bilgileri ortak değişkenlere aktarılır.
4. `SQLCODE` 0 ise çekme işlemi başarılıdır ve çalışanın bilgileri `printf` ile ekrana basılır. Değilse hatanın yakalanması ve raporlanması gerekir. Hoca bunun genelde try-catch benzeri bir yapı içinde yazılacağını, slayttaki örnekte bu kısmın ayrıntılandırılmadığını söyledi.
5. Kullanıcıdan maaş artış miktarı istenir. İmlecin o anki satırındaki çalışanın maaşı bu miktar kadar artırılır (`UPDATE ... WHERE CURRENT OF EMP`). Bu güncelleme de bir sorgu gönderdiği için `EXEC SQL` içinde yazılır.
6. Bir sonraki satır `FETCH` ile çekilir; satır kalmayınca döngü biter ve imleç `CLOSE` ile kapatılır.

İlk örnekte tek bir satır vardı. Bu örnekte ise birçok satırın üzerinde imleçle dolaşılıp güncelleme de yapılır; bu yüzden daha karmaşıktır.

## 5. Dinamik SQL ve SQLJ

### 5.1 Dinamik SQL

Önceki örneklerde gönderilen SQL komutları programın içindeydi; yani derleme zamanında belliydi. Sorgu çalışma zamanında alınıyorsa buna **dinamik SQL** denir.

Dinamik SQL'in programlanması daha zordur. Güncelleme komutlarında büyük bir zorluk yoktur. Ancak `SELECT ... FROM ... WHERE` gibi veri getiren (retrieval) sorgularda, çalışma zamanında sorulan sorgunun sonuç kümesinin üst verisi (metadata) önceden bilinmez. Bu durumda daha fazla kod yazmak gerekir. Java'da JDBC ile bu iş sonuç kümesi üst verisi (`ResultSetMetaData`) nesneleriyle daha kolay yapılır. Slayttaki örnek yalnız bir güncelleme dizgisi içerdiği için basitti: bir SQL cümlesi bir değişkene atanır ve çalıştırılır.

Örnekteki `PREPARE` komutunun anlamı şudur: Bu SQL cümlesinin programın ileriki aşamalarında tekrar tekrar kullanılacağı işaretlenir. Amaç, komut her çalıştırıldığında veritabanındaki planlayıcının onu yeniden optimize etmesini önlemektir. Plan bir kez yapılır ve korunur.

### 5.2 SQLJ

Gömülü SQL'in Java'daki karşılığı **SQLJ** olarak standartlaşmıştır. Hoca SQLJ'nin bildiği kadarıyla hâlâ kullanıldığını söyledi. Kullanımı JDBC'ye göre daha kolaydır ama biraz daha yavaştır, çünkü gömülü bir yapı olarak ön işlemeden geçmesi gerekir. Arka planda yine JDBC API'sini kullanarak bağlantıyı kurar. Yani JDBC kütüphanesinin üstüne giydirilmiş bir "ambalajdır"; bu tür sınıflara sarmalayıcı (wrapper) sınıf denir. Sarmalayıcı çalışma zamanında sisteme bir yük getirir, ama kullanıcı açısından onunla çalışmak daha kolaydır.

SQLJ örneklerinde de iki durum vardır:

- **Tek satır:** Kullanıcıdan SSN alınır ve bu çalışanın bilgileri ortak değişkenlere aktarılır. Gömülü bölgede değişkenler iki nokta ile, bölgenin dışında normal biçimde kullanılır. Gömülü bölgedeki hatalar da yakalanır.
- **Çok satır (retrieving multiple tuples):** Gömülü SQL örneğindeki gibi bir departman adı alınır ve bu departmandaki çalışanların bilgileri `employee` tablosundan çekilir. Sonuç bir `while` döngüsüyle dolaşılır. Bunun için iteratör kullanılır. İki tür iteratör vardır:
  - **İsimli iteratör (named iterator):** Sütunlara isim verilerek tanımlanır.
  - **Konumsal iteratör (positional iterator):** Yalnız sütunların sırası ve tipi yazılır (birincide `String`, ikincide `String` gibi); isimlendirme yapılmaz.

Slayttaki SQLJ maddeleri şunlardır (ekrandan, 00:30:00):

- SQLJ, SQL'i Java'ya gömmek için bir standarttır.
- Gömülü SQL'de olduğu gibi ortak değişkenler statik olarak bağlanır. Derleme süresi uzun, çalışma süresi kısadır.
  - JDBC ise tamamen dinamiktir: SQL komutları çalışma zamanında oluşur. Derleme ve çalışma süresi başarımı tersinedir; SQL hataları ve optimizasyon çalışma zamanında ortaya çıkar.
- JDBC'ye göre yazması ve bakımı daha kolaydır.
- Bir SQLJ çevirici (translator) SQL komutlarını Java'ya çevirir; bunlar JDBC arayüzü üzerinden çalıştırılır.
- `java.sql` gibi bazı sınıfların import edilmesi gerekir.

Slayttaki bağlantı kurma örneği:

```java
import java.sql.* ;
import java.io.* ;
import sqlj.runtime.* ;
import sqlj.runtime.ref.* ;
import oracle.sqlj.runtime.* ;
DefaultContext cntxt = oracle.getConnection("<url name>", "<user name>",
                                            "<password>", true);
DefaultContext.setDefaultContext(cntxt);
```

Hocaya göre bu iki iteratör arasında performans farkı yoktur. Fark kullanım tarzındadır ve ayrıntıları bu ortamı kullanacak olanlar için incelenmelidir.

## 6. API Yaklaşımı: JDBC

### 6.1 JDBC sınıfları

Kütüphane yaklaşımı daha ileri seviyedeki kullanıcıya çok imkân sunar. Daha hızlı, daha verimli ve daha esnek programlar yazılabilir, ama daha çok şey bilmek gerekir.

Slayttaki maddeler şunlardır (ekrandan, 00:35:00):

- **Avantaj:** Ön işlemci gerekmez, bu yüzden daha esnektir.
- **Dezavantajlar:** SQL sözdizimi denetimi çalışma zamanında yapılır. Sorgu sonucundaki niteliklerin tipleri ve sayısı önceden bilinmeyebileceği için sonuçlara erişmek daha karmaşık programlama gerektirir.
- **SQL/CLI:** SQL standardının bir parçasıdır; aynı program içinden birkaç veritabanına kolay erişim sağlar. Bazı kütüphanelerin (C için `sqlcli.h` gibi) kurulu olması gerekir. SQL komutları dinamik olarak oluşturulur ve çağrılara dizgi parametresi olarak verilir.
- **JDBC:** Java programlama için SQL bağlantı fonksiyonu çağrılarıdır. JDBC fonksiyonlarını kullanan bir Java programı, JDBC sürücüsü olan her ilişkisel DBMS'e erişebilir (JDBC sürücüsü, JDBC API'sinin o sisteme özgü gerçeklemesidir). JDBC bir programın birkaç veritabanına (veri kaynağına, data source) bağlanmasına izin verir.

JDBC sınıfları slayta göre "veri kaynağına bağlanma, SQL çalıştırma, sonuçları inceleme, işlem (transaction) yönetimi ve hata yakalama" yöntemlerini içerir ve şu zinciri izler: **Driver → Connection → Statement → ResultSet**. Sonuç kümesi iki boyutlu bir tablodur ve kendi imleç mekanizması vardır.

JDBC'de esas olarak dört-beş temel sınıf vardır:

- **Driver (sürücü):** Veritabanına bağlanmayı sağlayan arayüzdür. Bağlantının zeminini oluşturur.
- **Connection (bağlantı):** Sürücünün oluşturduğu zemin üzerinde açılır.
- **Statement (ifade):** Bağlantı üzerinden gönderilen SQL komutlarıdır. Bir bağlantı açıldığında birçok ifade, hatta eş zamanlı olarak gönderilebilir.
- **ResultSet (sonuç kümesi):** Sorgunun sonucunu tutar.
- **ResultSetMetaData:** Sorgu dinamikse, üretilen sonuç tablosunun şemasını tutmak için kullanılır.

> **Ders sonrası not:** Hoca sürücünün makinenin Mac, Android, Linux ya da Windows olmasına göre değiştiğini söyledi. JDBC sürücüleri büyük olasılıkla platformdan çok bağlanılan veritabanı sistemine (Oracle, PostgreSQL vb.) özgüdür; Java kodu platformdan bağımsız çalışır. Hoca da örnekte Oracle için uygun sürücünün yüklendiğini söyledi. Slayt da JDBC'nin "DBMS'e özgü sürücü üzerinden" taşınabilir olduğunu yazar (ekrandan, 00:15:00).

Hoca, tek bir kullanıcı açısından bu işlemlerin basit göründüğünü, ama arka planda farklı platformlardan çok sayıda bağlantı açıldığını ve bu bağlantılardan çok sayıda ifade gönderildiğini vurguladı. Kaynaklar sınırlı olduğu için her işlem kendi içinde karmaşıklaşır. Bağlantı tarafında bağlantı havuzu bu iş içindir. İfade ve sonuç kümesi tarafında ise eş zamanlılığın (concurrency) sistemin çekirdeğinde sağlanması ayrı ve kapsamlı bir konudur.

JDBC ile hazır ifadeler (prepared statements) de kullanılabilir, saklı yordamlar da çağrılabilir. Hazır ifade, daha önce söylendiği gibi, komutun tekrar kullanılacağının işaretidir.

### 6.2 JDBC örneği

Slayttaki örnek program ("Example1 (retrieving single tuple)") şöyledir (ekrandan, 00:40:00):

```java
import java.io.*
import java.sql.*
class getEmpInfo {
 public static void main (String args []) throws SQLException, IOException {
    try { Class.forName("oracle.jdbc.driver.OracleDriver")
    } catch (ClassNotFoundException x) {
    System.out.println ("Driver could not be loaded") ;}

  String dbacct, passwrd, ssn, lname;
  Double salary ;
  dbacct = readentry("Enter database account:");
  passwrd = readentry("Enter pasword:") ;
  Connection conn = DriverManager.getConnection
                    ("jdbc:oracle:oci8:" + dbacct + "/" + passwrd)
  String stmt1 = "select LNAME, SALARY from EMPLOYEE where SSN = ?"
  PreparedStatement p = conn.prepareStatement(stmt1) ;
  ssn = readentry("Enter a Social Security Number: ") ;
  p.clearParameters() ;
  p.setString(1, ssn) ; //bounding
  ResultSet r = p.executeQuery()
  while (r.next()) {
     lname = r.getString(1) ;
     salary = r.getDouble(2) ;
     system.out.printline(lname + salary);}
} }
```

Slayttaki kod derlenebilir bir program değildir: bazı satırlarda noktalı virgül eksiktir ve `system.out.printline` gibi yazımlar Java'da `System.out.println` olmalıdır. Kod, yapının anlaşılması için gösterilmiştir.

Örnek programın adımları şunlardır:

1. Gerekli kütüphaneler yüklenir; bizi ilgilendiren SQL kütüphanesidir.
2. Sınıf içinde bağlanılacak sisteme (örnekte Oracle) uygun sürücü yüklenir.
3. Bağlantı açılır. Bunun için kullanıcının kimliği doğrulanır. Kimliğin gerçekten o kişiye ait olduğu anlaşıldıktan sonra kullanıcının veritabanındaki yetkileri devreye girer. İşlem bu yetkilerin kapsamındaysa gerçekleşir; değilse "yetkisi yok" gibi bir hata döner. Bu yüzden bu kodlar try-catch içinde yazılmalıdır.
4. Kullanıcıdan bir kimlik numarası alınır ve bu kişiyle ilgili bilgilere erişen bir ifade gönderilir.
5. Program değişkenleri sorgudaki yer tutuculara bağlanır (binding). Sorgu metninde gerçekten `?` işareti kullanılır. Kullanıcıdan okunan SSN, `p.setString(1, ssn)` ile birinci `?`'e atanır. Başka değişkenler varsa sırasıyla ikinci, üçüncü `?`'e atanır.
6. Sorgu çalıştırılır (`execute`). Bu tek satırlık kodun arkasında çok iş döner: cümlenin planlanması, sistemde çözümlenmesi, sonuç kümesinin oluşturulması ve sonuç kümesinin ağ üzerinden, belki kıtalar arası yol kat ederek paketler hâlinde gelmesi.
7. Gelen sonuç kümesi bir `while` döngüsüyle işlenir. Hoca, bu örnekte tek çalışan döneceği için aslında döngüye gerek olmadığını belirtti.

> **Ders sonrası not:** Hoca bağlantı açma adımında "yetkilendirme ve kimlik doğrulama" ifadelerini birlikte kullandı ve bir yerde bu kısmı "authorization" diye andı. Doğrusu, bağlantı açılırken kimlik doğrulama (authentication) yapılır. Yetkilendirme (authorization), kimliği doğrulanmış kullanıcının neler yapabileceğini belirler. Hocanın anlattığı sıra da budur. Gömülü SQL'in `CONNECT TO ... AUTHORIZATION user-account-info` komutunda anahtar sözcük gerçekten `AUTHORIZATION`'dır; bu bölümde kullanıcı hesabı bilgisi verilir.

Birden çok çalışan dönen örnekte, önceki örneklerde olduğu gibi bir departmandaki bütün çalışanların bilgileri getirilir. Burada `while` döngüsü gerçekten gereklidir. Bu programda da sürücü, bağlantı, ifade ve sonuç kümesi nesneleri kullanılır.

Hoca JDBC'nin çok işlevli fonksiyonları olduğunu, bunun başlı başına bir çalışma konusu, hatta bir meslek olduğunu söyledi. Derste gösterilen kodlar klasik veritabanı kitaplarının programlama bölümlerinden alınmıştır. Gerektiğinde bu kaynaklara başvurulmalıdır.

## 7. Saklı Yordamlar ve Fonksiyonlar

### 7.1 Avantajlar ve dezavantajlar

Veritabanı programlamanın üçüncü yolu, veritabanında saklanan yordamlardır (database stored procedures). Program, tıpkı veri gibi veritabanında saklanır. Farklı platformlardaki dış kullanıcılar ve uygulama programları bu programı tek bir komutla çalıştırır. Programın merkezde tek bir yerde bulunması verimlilik ve kullanım kolaylığı sağlar.

En önemli avantajı **iletişim maliyetinin düşmesidir**. Gömülü SQL ya da JDBC gibi bir API kullanıldığında, programın akışı boyunca istemci ile sunucu arasında çok fazla etkileşim olur: bir SQL gönderilir, sonucu gelir, sonra bir başkası gönderilir. Saklı yordamın içinde ise birçok SQL olabilir. Yordam bütün işi veritabanının içinde yapar ve istemciye yalnız bir sonuç kümesi ya da sonuç kümesi yoksa yalnız yordamın doğru çalıştığı bilgisi gönderilir.

Slayttaki tanıma göre kalıcı yordamlar/fonksiyonlar (modüller) yerel olarak saklanır ve istemciler yerine veritabanı sunucusu tarafından çalıştırılır. Slaytta kırmızıyla yazılan avantajlar şunlardır (ekrandan, 00:45:00):

- Yordam birçok uygulamaya gerekiyorsa, hepsi onu çağırabilir; böylece tekrarlar azalır.
- Sunucu tarafında çalışması iletişim maliyetini düşürür.
- Görünümlerin (views) modelleme gücünü artırır.

Dezavantajları şunlardır:

- Yapılabilecek işler, ana dil kullanan yaklaşımlara göre daha azdır.
- Slaytın ifadesiyle her DBMS'in kendi sözdizimi vardır ve bu, sistemi daha az taşınabilir kılar.
- Veritabanları arasında taşınabilir değildir. Aynı sorun SQL için de geçerlidir: standartlar aynı olsa da veri tipleri değişebilir. Saklı yordam dilleri de sistemden sisteme farklıdır; Oracle'da PL/SQL, PostgreSQL'de PL/pgSQL kullanılır.

### 7.2 Yordam ve fonksiyonun yapısı

Yordam (procedure) ile fonksiyon (function) arasındaki fark, fonksiyonun bir değer döndürmek (return) zorunda olmasıdır. Tanımda genelde `CREATE OR REPLACE PROCEDURE` ya da `CREATE OR REPLACE FUNCTION` kullanılır. Var olan bir yordamı yeniden `CREATE` ile tanımlamak hata verir. `CREATE OR REPLACE` ise yordam yoksa oluşturur, varsa hata vermeden yeniden tanımlar.

Fonksiyonun içinde yerel değişkenlerin tanımlandığı bir bölüm ve işin yapıldığı gövde (procedure body) vardır. Fonksiyon uygulama ortamından ya da konsoldan `CALL` gibi komutlarla, adıyla çağrılır.

Slayttaki genel yapı ("Stored Procedure Constructs", ekrandan, 01:10:00) şöyledir. SQL/PSM, kalıcı saklı modüller (persistent stored modules) yazmak için SQL standardının bir parçasıdır. SQL'e saklı yordam/fonksiyonlar ve dallanma, döngü gibi ek programlama yapıları ekleyerek SQL'in gücünü artırır.

```sql
-- Saklı yordam
CREATE PROCEDURE procedure-name (params)
local-declarations
procedure-body;

-- Saklı fonksiyon
CREATE FUNCTION fun-name (params) RETURNS return-type
local-declarations
function-body;

-- Yordam ya da fonksiyon çağırma
CALL procedure-name/fun-name (arguments);
```

### 7.3 Basit örnek: departman büyüklüğü

Bu örnekteki fonksiyon, girdi olarak bir departman numarası alır. Toplam çalışan sayısını tutacak bir değişken tanımlar ve bu departmandaki çalışanların sayısını bu değişkene aktarır. Sonra basit bir mantıkla, bu sayıya göre departmanın büyük, orta ya da küçük bir bölüm olduğu bilgisini verir.

<!-- BELİRSİZ: Bu fonksiyonun büyük/orta/küçük eşik değerleri altyazıda geçmiyor; slayttan doğrulanamadı. -->

## 8. Saklı Fonksiyon ve Tetikleyici Örnekleri

### 8.1 Stok takibi şeması

Daha karmaşık örnek bir stok takibi uygulamasıdır. Şemada iki tablo vardır:

- **`item`:** Her ürünün (parçanın) numarası, açıklaması (description) ve fiyat bilgileri. Birincil anahtar ürün numarasıdır.
- **`stock`:** Her ürünün stoktaki miktarı (quantity). Ürün numarası burada hem birincil anahtar hem de `item` tablosuna yabancı anahtardır.

Hoca, miktarın aslında `item` tablosunda da tutulabileceğini, ama bu şemada stokların ayrı bir tabloda tutulduğunu belirtti. Tasarım bilerek minimum tutulmuştur; amaç bütün şemayı kurmak değil, örnek üzerinden programlamayı göstermektir.

<!-- BELİRSİZ: item ve stock tablolarının CREATE TABLE metni karelerde görünmüyor; fonksiyonda item_id, description ve cost_price sütunları kullanılıyor, altyazıdaki "satış fiyatı" sütununun adı doğrulanamadı. -->

### 8.2 Yeniden sipariş fonksiyonu

Fonksiyonun amacı slayttaki açıklamaya göre stok tablosunu tarayıp stoğu azalan ürünler için yeniden sipariş (reorder) kayıtları oluşturmaktır ("scan the stock table to raise re orders of item low on stock"). Miktarı belirli bir değere eşit ya da ondan az olan ürünler `reorders` tablosuna eklenir. Slayttaki kod ("Check stock condition w/ a function", ekrandan, 01:15:00):

```sql
create table reorders
(
  item_id integer,
  message text
);

-- reorders
-- scan the stock table to raise re orders of item low on stock

create function reorders(min_stock int4) returns integer as $$
declare
  reorder_item integer;
  reorder_count integer;
  stock_row stock%rowtype;
  msg text;
begin
  select count(*) into reorder_count from stock
      where quantity <= min_stock;
  for stock_row in select * from stock
          where quantity <= min_stock
  loop
    declare
      item_row item%rowtype;
    begin
      select * into item_row from item
      where item_id = stock_row.item_id;
        msg = 'order more ' ||
            item_row.description || 's at ' ||
            to_char(item_row.cost_price,'99.99');
      insert into reorders
        values (stock_row.item_id, msg);
    end;
  end loop;
  return reorder_count;
end;
$$ language plpgsql;
```

Declare bölümünde şunlar tanımlanır:

- Yeniden sipariş edilecek ürün sayısını tutan tamsayı bir değişken (`reorder_count`).
- `stock` tablosunun satırları üzerinde dolaşmayı sağlayan, satır tipinde bir değişken (`stock_row stock%rowtype`).
- `reorders` tablosuna yazılacak mesaj için bir değişken (`msg text`).

Fonksiyonun gövdesi şöyle çalışır:

1. `stock` tablosunda miktarı `min_stock` parametresine eşit ya da ondan düşük olan satırların sayısı bulunur ve `reorder_count`'a yazılır. Bu, kaç malzemenin yeniden sipariş edileceğini gösterir.
2. `FOR stock_row IN <sorgu> LOOP` ile miktarı minimumun altındaki satırlar üzerinde dolaşılır. Her adımda şartı sağlayan satır `stock_row`'a aktarılır.
3. Döngünün içinde `stock_row`'dan gelen ürün numarasıyla `item` tablosunda ürün bulunur ve açıklaması seçilir. `FROM`'dan sonra tek tablo olsa da bu aslında `item` ile bir birleştirme (join) gibidir, çünkü ürün numarası her döngü adımında `stock_row`'dan gelir. Açıklama `item` tablosundadır, bu yüzden oraya bakmak gerekir.
4. Açıklama ve maliyet fiyatıyla bir mesaj oluşturulur (örneğin "order more ...s at 12.50" biçiminde) ve bu mesaj ürün numarasıyla birlikte `reorders` tablosuna eklenir.
5. Fonksiyon sonunda yeniden sipariş edilecek ürün sayısını (`reorder_count`) döndürür.

Bu fonksiyon belirli aralıklarla (örneğin haftada ya da günde bir) çalıştırılırsa, stoktaki miktarı belli bir değerin altına düşen parçaların bilgisini içeren bir `reorder` tablosu oluşur. Hoca bu tabloyu asıl şemanın parçası olmayan ek, geçici (temporary) bir tablo olarak nitelendirdi.

### 8.3 Fonksiyonu tetikleyiciyle otomatik çağırmak

Yukarıdaki kullanımda fonksiyon açıkça çağrılır. Kullanıcı fonksiyonu çalıştırmadıkça `reorder` tablosuna hiçbir şey eklenmez; bu oldukça statik bir ortamdır.

Aynı iş, otomatik çalışan bir **tetikleyiciyle** yapılabilir. Slayttaki ikinci sürüm ("Check stock condition w/ a trigger", ekrandan, 01:15:00) ayrı bir tetikleyici fonksiyonu kullanır:

```sql
create function reorder_trigger() returns trigger AS $$
declare
  mq integer;
  item_record record;
begin
  mq := tg_argv[0];
  raise notice 'in trigger, mq is %', mq;
  if new.quantity <= mq
  then
    select * into item_record from item
    where item_id = new.item_id;
    insert into reorders
      values (new.item_id, item_record.description);
  end if;
  return NULL;
end;
$$ language plpgsql;

create trigger trig_reorder
after insert or update ON stock
for each row execute procedure reorder_trigger(3);
```

Bu sürüm bütün tabloyu taramaz; yalnız eklenen ya da güncellenen satıra (`new`) bakar. Satırın yeni miktarı eşiğe eşit ya da ondan azsa, ürünün açıklaması `reorders` tablosuna eklenir. Bu örnekte hem bir tetikleyici hem de onun tetiklediği bir fonksiyon vardır; böylece bugünkü konu ile önceki haftalarda işlenen tetikleyiciler birleşir. Veritabanı yöneticisi ya da tasarımcısı bu programı bir kez yazar ve kullanıcının artık bir şey yapmasına gerek kalmaz. Tetikleyici şöyle tanımlanır:

- `stock` tablosuna bir ekleme ya da güncelleme yapıldıktan sonra çalışır.
- Değişikliğin olduğu her satır için (`FOR EACH ROW`) o ürün için fonksiyonu çalıştırır.
- Fonksiyona bir argüman verilir. Örnekte bu argüman eşik değeri olan 3'tür: miktarı 3 ya da daha az olan ürünler `reorders` tablosuna aktarılır.

Hoca, fonksiyonun imzasının boş göründüğünü, ama PostgreSQL'in saklı yordam tanımında argümanların bu şekilde alınabildiğini söyledi.

Slayttaki kodda da görüldüğü gibi PostgreSQL'de tetikleyici fonksiyonları parametresiz tanımlanır ve `returns trigger` döndürür. `CREATE TRIGGER` içinde verilen argümanlar fonksiyonun içinde `tg_argv[]` dizisiyle okunur (`mq := tg_argv[0]`).

> **Ek bilgi (derste anlatılmadı):** `AFTER` satır tetikleyicilerinde dönüş değeri büyük olasılıkla dikkate alınmaz; bu yüzden fonksiyonun `NULL` döndürmesi sorun yaratmaz.

Bu ortamda `reorder` tablosu adım adım (gradually) oluşur. Stokta yapılan ekleme ve güncellemelerle bir ürünün miktarı sınırın altına düştükçe tabloya arada bir kayıt eklenir. Hocaya göre tetikleyiciler bu açıdan fonksiyonları tamamlar ve daha etkin, daha verimli bir kullanım ortamı sağlar.

### 8.4 Sipariş tabloları

Örnek, sipariş tablolarıyla genişletildi:

- **`orderinfo`:** Verilen bir siparişin numarası (birincil anahtar), siparişi veren müşteri, sipariş tarihi, siparişin gönderildiği (yola çıktığı) tarih ve gönderim ücreti. Müşteri sütunu, slaytta gösterilmeyen ama arka planda var olan bir `customer` tablosuna işaret eden yabancı anahtardır.
- **`orderline`:** Bir siparişin içindeki ürünler ve hangi miktarda sipariş edildikleri. Sipariş numarası `orderinfo` tablosuna, ürün numarası `item` tablosuna yabancı anahtardır.

Slayttaki tanımlar ("....additional tables are", ekrandan, 01:20:00):

```sql
create table orderinfo
(
  orderinfo_id    serial,
  customer_id     integer not null,
  date_placed     date not null,
  date_shipped    date,
  shipping        numeric(7,2) ,
  CONSTRAINT orderinfo_pk PRIMARY KEY(orderinfo_id),
  CONSTRAINT orderinfo_customer_id_fk FOREIGN KEY(customer_id) REFERENCES
    customer(customer_id)
);

create table orderline
(
  orderinfo_id    integer not null,
  item_id         integer not null,
  quantity        integer not null,
  CONSTRAINT orderline_pk PRIMARY KEY(orderinfo_id, item_id),
  CONSTRAINT orderline_orderinfo_id_fk FOREIGN KEY(orderinfo_id) REFERENCES
    orderinfo(orderinfo_id),
  CONSTRAINT orderline_item_id_fk FOREIGN KEY(item_id) REFERENCES item(item_id)
);
```

`date_shipped` sütunu `not null` değildir; henüz gönderilmemiş siparişlerde bu sütun NULL kalır. Bir sonraki örnek bu özelliği kullanır.

Sipariş bilgisinin iki tabloya bölünmesinin normalizasyon gibi nedenleri olabilir. Şemaya siparişlerin eklenmesi sisteme hareket katar: müşteriler sipariş verir, stok değerleri değişir ve tanımlanan tetikleyici sayesinde minimumun altına düşen ürünler için `reorder` tablosu oluşur.

### 8.5 Bekleyen siparişi olan müşterinin silinmesini engellemek

Veritabanı bütünlüğü için tanımlanan son örnekte bir tetikleyici ve çağırdığı fonksiyon vardır. Slaytın başlığı bir soru biçimindeydi: "Example: (state what the following trigger does..)", yani "aşağıdaki tetikleyicinin ne yaptığını açıklayınız". Fonksiyon `create function customer_trigger() returns trigger AS $$` satırıyla başlıyordu (ekrandan, 01:25:00). Hoca önce iskeletin ne zaman çağrıldığına baktı: tetikleyici bir **müşteri silinmeden önce** çalışır. Yeni müşterilerin eklenmesinde bir sorun yoktur. Ama bir müşteri silindiğinde bütünlük açısından bir sorun çıkar.

Sorun şudur: Silinmek istenen müşterinin henüz teslim edilmemiş siparişleri varsa, müşteriyi silmek makul değildir. Tetikleyici bu durumda "deletion aborted, outstanding orders present" ("silme iptal edildi, bekleyen siparişler var") bildirimi verir.

Hoca bu kontrolün veritabanının kendi sağladığı birincil anahtar ve yabancı anahtar kısıtlarından daha ince bir ayar olduğunu açıkladı:

- `orderinfo` tablosundaki müşteri sütunu `customer` tablosuna yabancı anahtar olduğu için, bu tetikleyici olmadan sipariş vermiş hiçbir müşteri silinemez. Ancak hiç sipariş vermemiş müşteri silinebilir. Bir müşteri kaydı genelde sipariş verdiği için oluştuğundan bu çok küçük bir ihtimaldir.
- Yabancı anahtar `ON DELETE CASCADE` ile tanımlanırsa, müşteri silindiğinde siparişleri de otomatik silinir. Bu da istenen şey değildir.
- İstenen şudur: Müşteri silinebilsin, ama elinde bekleyen sipariş olmasın. Bütün siparişleri hedefine ulaştıysa müşteri silinebilir. Hocanın ifadesiyle "o müşteriyle artık çalışmak istemiyorum, ama siparişini de teslim etmiş olalım".

Fonksiyonun mantığı şöyledir:

1. Tetikleyici fonksiyonu çağırdığı için fonksiyonun içinde tetikleyicinin `OLD` ve `NEW` değerleri kullanılabilir; artık o kapsamın (scope) içindeyiz. Silinmek istenen müşterinin numarası `OLD` kaydından alınır.
2. `orderinfo` tablosunda bu müşteriye ait ve gönderim tarihi (`date_shipped`) NULL olan, yani henüz teslim edilmemiş sipariş aranır.
3. **Böyle bir sipariş bulunmazsa (`IF NOT FOUND`):** Silmeye izin verilir. Müşterinin eski sipariş kayıtları `orderline` ve `orderinfo` tablolarından silinir ve `OLD` döndürülür.
4. **Bulunursa:** Silme iptal edilir ve "deletion aborted, outstanding orders present" bildirimi (`RAISE NOTICE`) verilir.

Hoca anlatım sırasında silme adımlarını önce yanlış dala bağladı, sonra düzeltti: eski kayıtların silinmesi, silmeye izin verilen daldadır.

<!-- BELİRSİZ: customer_trigger fonksiyonunun gövdesi karelerde görünmüyor; altyazıdaki "Order Rekord" büyük olasılıkla reorder_trigger'daki item_record gibi bir record değişkenidir (ör. order_record), doğrulanamadı. -->

Hoca, bu tür örneklerin tablolar oluşturulup içine veri girilerek denenmesini önerdi. Üç-dört tablo içeren bir şemada belirli bir iş mantığı ve bu iş için gereken tutarlılığı sağlayan program parçaları yazmak iyi bir alıştırmadır.

### 8.6 Tetikleyiciyi fonksiyonla mı yazmalı?

**Soru:** Bir tetikleyici sorusunda yalnız tetikleyici tanımı mı yazılmalı, ayrıca fonksiyon da yazmak gerekir mi?

**Cevap:** Ayrı bir fonksiyon yazmak şart değildir. Önemli olan, tutarlılığı (örneğin departmanların toplam maaşını doğru tutmayı) sağlayacak kodun yazılmasıdır. Tetikleyici, az önceki örneklerdeki gibi bir fonksiyonu çalıştırabilir. Ya da iş, tetikleyicinin olay-koşul-eylem (event-condition-action) yapısındaki eylem kısmında yapılabilir: olay olur, koşul sağlanır ve eylem bir SQL cümlesi olarak tetikleyicinin içinde yazılır. Hoca, yazılan kodun doğruluğunu görmek için `employee` tablosuna bir kayıt ekleyip tetikleyiciyi gerçekten denemeyi önerdi; kâğıt üzerinde yazılan SQL çoğu zaman bir sözdizimi hatası yüzünden ilk denemede çalışmaz.

> **Ek bilgi (derste anlatılmadı):** SQL standardındaki tetikleyici sözdiziminde eylem doğrudan tetikleyicinin gövdesine yazılabilir. PostgreSQL'de ise tetikleyicinin çalıştıracağı işin büyük olasılıkla her zaman ayrı bir tetikleyici fonksiyonu olarak tanımlanması gerekir.

## 9. XML'e Giriş

### 9.1 Kalan konular

İlişkisel model bittikten sonra kullanıcıyı ilgilendiren önemli bir nokta kalıyor: performans, yani indeksler. Hoca, dosya düzenleme dersinin sık açılamadığını, bu yüzden indekslerin bir kısmını bu derse dahil etmeyi düşündüklerini söyledi. Çok boyutlu indeksler (grid file, KD ağacı, R ağacı) daha ileri konulardır; bunların temelinde bugün bütün sistemlerde her yerde (ubiquitous) kullanılan B ağacı ve hash organizasyonları vardır. Bu konular dönemin son derslerinde anlatılacak. XML ise kurs tarzı, programlama ortamına dayalı bir konu olduğu için ana hatlarıyla anlatıldı.

### 9.2 XML nedir?

XML (Extensible Markup Language, genişletilebilir işaretleme dili) bir işaretleme dilidir, programlama dili değildir. Metne, yani bilginin üstüne bazı işaretler eklenerek o bilgiye üst veri (metadata) eklenir. Slayttaki tanım (ekrandan, 01:35:00): XML "text tabanlı, sıralı formatta, genişletilebilir işaretleme dili"dir; uygulamaya uygun olarak yeni işaretler eklenebilir. Slayttaki en basit örnek:

```xml
<message>
    <text>Hello, XML!</text>
</message>
```

Hoca bunu ilişkisel modelle karşılaştırdı. İlişkisel modeldeki şema, veri kataloğu ve veri sözlüğü başka bir yerde tutulur. XML'de ise bu veri sözlüğü verinin kendisiyle aynı yerde, aynı dosyadadır. XML'in ilişkisel modelden ayrıldığı nokta budur: ayrı bir yerde üst veri bilgisi yoktur; veriyi tarif eden üst veri, işaretlerle verinin yanına konur. Veri ve üst veri birlikte bulunduğu için bu dosya sorgulanabilir.

XML'in kullanım alanları şunlardır:

- **Programlar arası veri iletişimi standardı.** JavaScript tarafındaki JSON buna bir alternatiftir.
- **Veritabanlarının bütünleştirilmesi.** Aynı küçük dünyayı farklı tanımlar ve küçük şema farklarıyla anlatan veritabanları, sarmalayıcı (wrapper) programlarla XML'e dönüştürülüp tek bir veritabanı olarak birleştirilebilir.
- **İlişkisel modele alternatif bir veritabanı.** Veri ile üst veri aynı yerde saklandığı için XML dosyası üzerinde bir sorgulama diliyle sorgu yapılabilir.

XML metin tabanlıdır ve verinin bir sırası vardır; bilgi dosyada gerçekten o sırada yazılmıştır. İlişkisel modelde ise durum farklıdır: bir tablodaki satırlar arka planda sistemin en verimli bulduğu başka bir sırada saklanabilir.

### 9.3 XML ve HTML

Elektronik dokümanların yapısını ve içeriğini tanımlamak için kullanılan, uluslararası standartta kapsamlı bir işaretleme dili vardır: **SGML (Standard Generalized Markup Language)**. Slayta göre (ekrandan, 01:35:00) XML ve HTML onun alt kümeleridir: $\text{XML} \subset \text{SGML}$ ve $\text{HTML} \subset \text{SGML}$.

İkisi arasındaki fark şudur:

- **XML:** Verinin saklanması, düzenlenmesi ve sorgulanması için bir işaretleme dilidir.
- **HTML:** Yalnız verinin sunumu (presentation) içindir. Bir sayının ya da metnin hangi yazı tipiyle, hangi renkte, tablo içinde olup olmayacağı gibi ayrıntılar HTML ile belirlenir.

## 10. XML Sözdizimi, İyi Biçimli ve Valid XML

### 10.1 Elemanlar, etiketler ve nitelikler

XML iç içe elemanlardan (elements) oluşur. Elemanların etiketleri (tags) vardır:

- Her eleman bir **başlangıç etiketi** ve bir **bitiş etiketiyle** sınırlanır; ya da **boş etiket** olabilir.
- Başlangıç ve bitiş etiketleri arasındaki içerik elemandır. Bir elemanın içinde başka elemanlar da olabilir; bunlara **iç içe elemanlar (nested elements)** denir. Hocanın slaytında iç içe elemanlar kırmızıyla gösterilmişti.
- **Nitelikler (attributes)**, elemanın başlangıç etiketinin içine yazılır; slaytta yeşil bölge. Bir elemana istenen sayıda nitelik ve iç içe eleman eklenebilir.
- Bir **kök eleman** mutlaka olmalıdır. Diğer bütün elemanlar onun altında iç içe yer alır. Elemanlar, grafın düğümleridir.
- İlk satır, dosyanın bir XML dosyası olduğunu bildiren bildirimdir (declaration). Burada XML sürümü (tipik olarak 1.0) ve metnin hangi kodlamayla (encoding) yazıldığı belirtilir. Bu satır kök eleman sayılmaz.
- XML büyük/küçük harfe duyarlıdır (case sensitive): `<contact-info>` ile `<Contact-Info>` farklı etiketlerdir.

Slayttaki sözdizimi örneği şöyledir (ekrandan, 01:40:00). `contact-info` kök elemandır; `href` onun niteliği, `company` iç içe bir eleman, `empty_tag` ise boş etiketli bir elemandır:

```xml
<?xml version = "1.0" encoding = "UTF-8"?>
<contact-info href = "http://www.mycompany.com/" >
        <company> MyCompany</company>
        <empty_tag/>
</contact-info>
```

Slayt ayrıca XML elemanlarının XML düğümleri (nodes) olduğunu yazar.

> **Ders sonrası not:** Hoca sürümün bildiği kadarıyla 1.0 olduğunu, değişmiş olabileceğini söyledi. Büyük olasılıkla XML 1.1 de tanımlanmıştır, ama uygulamada en yaygın sürüm hâlâ 1.0'dır.

### 10.2 İyi biçimli ve valid XML

XML dokümanları iki gruba ayrılır:

- **İyi biçimli (well-formed) XML:** Önceden belirli bir şemaya bağlı olmak zorunda değildir. Daha esnektir ve yapısal olmayan veriye daha yakındır; ama HTML ya da tamamen yapısız veri kadar serbest değildir. En az şu şartları sağlamalıdır:
  - Tek bir kök eleman olmalıdır.
  - Başlangıç ve bitiş etiketleri eşleşmelidir.
  - Bir elemanın nitelikleri o eleman içinde tekil (biricik) olmalıdır.
- **Valid XML:** İçeriği belirli bir gramere göre yapılandırılmalıdır. Bu gramer ya bir DTD ya da bir XML Schema ile tanımlanır. Daha katıdır ve ilişkisel modele bir parça daha yakındır, ama ilişkisel model kadar katı değildir.

Geçerliliği kontrol etmek **XML ayrıştırıcılarının (parsers)** işidir. Ayrıştırıcılar dokümanın tamamını işleyen ya da akan (streaming) veri üzerinde çalışan türde olabilir; **DOM** ve **SAX** biçimleri vardır. Ayrıştırıcıya dışarıdan kurallar verilir ve doküman bu kurallara uyuyorsa valid sayılır. Dışarıdan bir şema verilmez ama doküman yukarıdaki asgari şartları sağlıyorsa iyi biçimli sayılır.

XML dokümanları, karmaşık kurallar içeren dönüştürme dilleriyle başka formatlara dönüştürülebilir. Hoca bu bağlamda CSS'i ve daha genel dönüştürme (transformation) dillerini andı.

<!-- BELİRSİZ: Bu bölümde altyazı bozuk; hocanın andığı dönüştürme dili büyük olasılıkla XSL/XSLT'dir. -->

### 10.3 Kitapçı örneği: iyi biçimli mi?

Slayttaki örnek XML dosyasında ("Örnek XML dosyası: (well formed)", ekrandan, 01:45:00) bir bildirim satırı, bir yorum satırı vardır ve doküman hiçbir DTD'ye bağlı değildir (yorumda "Bookstore with no DTD" yazar):

```xml
<?xml version="1.0" ?>
<!--Bookstore with no DTD-->
<Bookstore>
  <Book ISBN="ISBN-0-13-713526-2" Price="85" Edition="3rd">
    <Title>A First Course in Database Systems</Title>
    <Authors>
      <Author>
        <First_Name>Jeffrey</First_Name>
        <Last_Name>Ullman</Last_Name>
      </Author>
      <Author>
        <First_Name>Jennifer</First_Name>
        <Last_Name>Widom</Last_Name>
      </Author>
    </Authors>
  </Book>
  <Book ISBN="ISBN-0-13-815504-6" Price="100">
    <Remark> Buy this book bundled with "A First Course" - a great deal! </Remark>
    <Title>Database Systems: The Complete Book</Title>
    <Authors>
      <Author>
        <First_Name>Hector</First_Name>
        <Last_Name>Garcia-Molina</Last_Name>
      </Author>
      <Author>
        <First_Name>Jeffrey</First_Name>
        <Last_Name>Ullman</Last_Name>
      </Author>
      <Author>
        <First_Name>Jennifer</First_Name>
        <Last_Name>Widom</Last_Name>
      </Author>
    </Authors>
  </Book>
</Bookstore>
```

Bu dokümanda `Remark` ikinci kitapta `Title`'dan önce gelir. DTD'li örnekte (Bölüm 14.3) ise `Remark`, `Authors`'tan sonra, sona yazılır; çünkü DTD sırayı `(Title, Authors, Remark?)` diye belirler.
 DTD (Document Type Definition), dokümanın katalog bilgisini tarif eder; XML Schema da aynı işi görür.

İyi biçimli olup olmadığını kontrol edelim:

- Kök var mı? Evet, `bookstore`. Başlangıç ve bitiş etiketleri vardır.
- İçinde neler var? İki `book` elemanı, yani iki kitap.
- Başlangıç ve bitiş etiketleri içeride de eşleşiyor; hata yok.
- Nitelikler eleman içinde tekil mi? Birinci kitapta bir `ISBN`, bir `price`, bir `edition` var; ikinci bir `price` ya da `ISBN` yok.

Sonuç olarak doküman iyi biçimlidir. Bu kontroller çok az olduğu için iyi biçimlilik denetimi yapan ayrıştırıcılar çok hızlıdır. Makine ayrıştırmadan sonra dokümanı bir graf yapısıyla temsil eder ve sorgular bu graf üzerinde çalışır.

Dokümanda veriyle birlikte üst veri de bulunur. Örneğin bir değerin, kitapçıda satılan bir kitabın yazarının adı (`firstname`) olduğu dokümandan okunabilir. İlişkisel modelde ise tablolar ve arka planda kataloglar ayrıydı. Veriyle birlikte üst verinin karşı tarafa gönderilebilmesi XML'i taşınabilirlik açısından bir anda çok popüler yapmıştır; karşı taraf da sorgulama yapabilir.

### 10.4 Şema esnekliği

XML'i ilişkisel modelden ayıran en önemli nokta şema esnekliğidir. Şema bilgisi dokümanın içine gömülüdür ve bu şema da esnektir. Kitapçı örneğinde:

- Birinci `Book` elemanında `ISBN`, `Price` ve `Edition` varken ikincisinde yalnız `ISBN` ve `Price` vardır. Başka bir kitapta ikisi de olmayabilir.
- Birinci kitabın iki, ikincisinin üç yazarı vardır.
- İkinci kitapta `Remark` elemanı vardır, birincisinde yoktur.

Slaytın yanındaki özet de aynıdır: "Esnek içerik organizasyonu (flexible schema): Edition bir kitapta var diğerinde yok; bir kitabın 2 yazarı var, diğerinin 3 yazarı var; bir kitabın Remark alt elemanı var, diğerinin yok."

İlişkisel modelde bunu yapmak bu kadar kolay değildi. Olabilecek bütün nitelikleri şemaya koymak ve değeri olmayan kayıtlar için NULL girmek gerekiyordu. Herkes tanımlanan şemaya uymak zorundaydı. Hocaya göre, çok az kayıtta bulunan bir nitelik için şemaya sütun eklemek başarılı bir tasarım değildir. Farklı sayıda yazar için de ilişkisel modelde ayrı bir tablo ve bir bağıntı kurmak gerekirdi. XML'de ise bilgi varsa gerçekten vardır, yoksa hiçbir şey yazılmaz; NULL derdinden kurtulunur.

## 11. XML ile İlişkisel Modelin Karşılaştırılması

Hoca iki modeli slayttaki tabloyla karşılaştırdı ("RM - XML karşılaştırması", ekrandan, 01:50:00):

| Başlık | İlişkisel model (RM) | XML |
|---|---|---|
| Tasarım | ER modeli | SSDM (yarı yapısal veri modeli): Graf |
| Yapı (structure) | Tablolar | Ağaç |
| Şema (schema) | Önceden sabit | Esnek (içerik ile beraber) |
| Sorgulama (query) | SQL (slaytta gülen yüz) | XPath, XQuery (slaytta asık yüz) |
| Sıra (ordering) | Yok | Sıralı text |
| Gerçekleme (impl.) | Yerleşik, çok başarılı | Eklenti tarzında |

Açıklamalar:

- **Şema:** İlişkisel modelde verinin tanımı için şema önceden sabit olarak oluşturulur; bu daha statik küçük dünyalar için uygundur. Gerçek hayattaki küçük dünyalar ise farklı biçimlerde olabilir; bazısı ilişkisel modele, bazısı XML'e uyar.
- **Sorgulama:** Hocaya göre SQL öğrenmesi kolay, ifade gücü yüksek ve "eğlenceli" bir dildir. XPath ve XQuery ise oldukça "sevimsiz", İngilizce kaynaklarda geçtiği şekliyle "awkward" (sakar) dillerdir ve genel kabul görmemiştir. XML'de SQL kullanılamaz; öğe dizilerine (sequence of items) dayanan bir esas üzerinden veri çekilir. Verinin saklanma şekli farklı olduğu için veri çekme mantığını bir dille ifade etmek SQL'deki kadar kolay değildir.
- **Sıra:** İlişkisel tablodaki kayıtlar arka planda herhangi bir sırada saklanabilir. XML dokümanı ise yazıldığı sırada saklanır; arka planda bir grafa dönüştürülerek temsil edilir.
- **Gerçekleme:** İlişkisel sistemler çok yerine oturmuştur. Bunun nedeni, her şeyin sabit, deterministik ve statik olduğu bir küçük dünyada her şeyin optimize edilebilmesidir. Veriyi tamamen XML üzerinde saklayıp tamamen XQuery ile sorgulayan özel XML veritabanları vardır, ama bunların çoğu prototip sistemlerdir. XML'in yaygın kullanımı, SQL sistemlerinin üstüne eklentiler ve ayrı bir veri tipi olarak dokümanların saklanmasına olanak tanınması şeklindedir.

XML'in popüler olmasının nedeni getirdiği esnekliktir. Buna karşılık bazı dezavantajları vardır: ilişkisel sistemler kadar hızlı ve doğru olmayabilir.

## 12. Yapısal, Yarı Yapısal ve Yapısal Olmayan Veri

Veriye bakıldığında üç türle karşılaşırız. Slayttaki tanımlar ("Structured, semi-structured, and unstructured data", ekrandan, 02:05:00 ve 02:10:00) şöyledir:

- **Yapısal veri:** Katı format (önceden tanımlı şema). Dezavantajı: gerçek dünyada toplanan verinin hepsi yapısal değildir. Örnek: ilişkisel model.
- **Yarı yapısal veri:** Verinin belirli bir yapısı olabilir ama toplanan bilginin hepsi aynı yapıda değildir. Tam olarak önceden tanımlı bir şema yoktur: niteliklerin, ilişkilerin ve sınıfların adları veriyle karışıktır (kendini tanımlayan veri). Bir graf olarak gösterilebilir. Bazı nitelikler belirli bir türdeki varlıkların bazılarında bulunur, bazılarında bulunmaz. Örnek: XML.
- **Yapısal olmayan veri:** Veri tipine dair çok sınırlı bir belirti vardır, şema bilgisi yoktur. Örnekler: basit bir metin dokümanı, HTML.

Hocanın açıklamaları:

- **Yapısal veri (structured data):** İlişkisel modeldir. Şeması bellidir ve format katıdır. Ancak gerçek hayata her zaman uymaz. Özellikle nesnelerin interneti ve sosyal medya ortamlarında üretilen veri her an ortaya çıkabilir, çok büyük yığınlar hâlinde gelebilir ve önceden tahmin edilemez. Böyle veri ilişkisel modele hiç uymaz. İlişkisel model ise öğrenci kayıt sistemi ya da bir fabrikanın muhasebe takibi gibi her şeyin baştan belli olduğu sistemler için uygundur. Hocaya göre bu, SQL sistemlerinin bittiği anlamına gelmez. Gerçek hayattaki çoğu sistemde hem hızlı hem doğru çalışmak gerekir; veritabanında herkesin hassas verisi tutulduğu için ikisi de önemlidir.
- **Yapısal olmayan veri (unstructured data):** İlk akla gelen örnekler HTML ve Word dosyası gibi dokümanlardır. Veriyle ilgili üst veri yoktur, istenen metin yazılabilir.
- **Yarı yapısal veri (semi-structured data):** İkisinin arasındadır. Slayttaki tanıma göre verinin belirli bir yapısı olabilir, ama toplanan bilginin hepsi aynı yapıda değildir. Bir yapı ve şema vardır ama esnektir. Önceden tanımlı (predefined) bir şema yoktur; şema, XML dokümanında görüldüğü gibi o küçük dünyaya özgü elemanlarla verinin içinde tanımlanır. Bu yüzden bu tür veriye **kendini tanımlayan veri (self-describing data)** denir.

Yarı yapısal veri de kendi içinde iki gruba ayrılır. İyi biçimli XML yapısal olmayan veriye, valid XML ise yapısal veriye daha yakındır.

Yarı yapısal veri bir grafla tanımlanabilir. Slayttaki proje örneğinde (kitaptan alınmış "Representing semistructured data as a graph" şekli, ekrandan, 02:10:00) kökten iki `Project` kenarı çıkar. Birinci projenin altında `Name` ('Product X'), `Number` (1), `Location` ('Bellaire') yaprakları ve iki `Worker` düğümü vardır. Bir projede iki çalışan, başka bir projede bir ya da on çalışan olabilir. Birinci çalışanda `Ssn`, `Last_name` ('Smith') ve `Hours` (32.5), ikincisinde `Ssn`, `First_name` ('Joyce') ve `Hours` (20.0) tutulur. Şema esnektir; olmayan bilgi için NULL yazılmaz. Hoca, gerçekleme açısından bu farkın oldukça önemli olduğunu vurguladı.

Yapısal olmayan veriye örnek olarak bir HTML verisi gösterildi: tablo satırı, tablo hücresi, yazı tipi gibi işaretler. Şema bilgisi olmadığı için HTML'in ayrıştırılması kolay değildir ve tarayıcı için daha masraflıdır. XML dokümanları yapısala daha yakın oldukları için HTML'e göre çok daha kolay ve hızlı ayrıştırılır.

## 13. Yarı Yapısal Veri Modeli: SSDM Grafı

### 13.1 Grafın öğeleri

Yarı yapısal veri modeli, ilişkisel model gibi bir veri modelidir ve bir grafla temsil edilir. Bu graf XML dokümanını temsil eder:

- **Kök (root):** XML dokümanında, iyi biçimli olsa bile, bir tane kök olmalıdır. Valid dokümanda bu kural haydi haydi geçerlidir.
- **Ara (interior) düğümler:** Elemanlardır.
- **Yapraklar:** Değerleri, yani veriyi tutar. Bu değerler ayrıştırılmış karakter verisi (parsed character data) ya da sayısal ve alfasayısal değerler olabilir.
- **Nitelikler:** Bir ara düğümden çıkan bir yaprak bir nitelikse, kenara niteliğin adı yazılır ve değer yaprağa yazılır.
- **İlişkiler:** Elemanlar arasında ilişkiler (relationships) olabilir; oklarla gösterilir.

İlişkisel modelde bağıntılar varlık kümeleri arasında tanımlanır; bir varlık kümesindeki bütün varlıklar o bağıntıya girer ve katılım kısmi (partial) ya da tam (total) olabilir. SSDM grafında ise her şey daha nettir: varlık kümesi değil, hangi varlığın hangi varlıkla bağıntı içinde olduğu açıkça (explicit) görünür.

### 13.2 ER çiziminde temel kurallar

Hoca burada kısa bir parantez açıp ER diyagramı çizerken kurallara dikkat edilmesi gerektiğini vurguladı. Varlık kümeleri tanımlanır, aralarına bir bağıntı çizilir ve bağıntının eleman sayısı (bire bir, bire N, N'ye M) yazılır. Bunlar en az yazılması gerekenlerdir. Hoca kendi çiziminde eleman sayısını yazmadığını, yazılmadığında bağıntının varsayılan olarak N'ye M kabul edildiğini söyledi.

> **Hocanın vurgusu:** ER diyagramında varlık kümeleri, aralarındaki bağıntı ve bağıntının eleman sayısı mutlaka gösterilmelidir. Bu kuralları anlayıp kâğıda doğru çizmek zor değildir.

### 13.3 Müşteri ve hesap örneği (N:M)

N'ye M bağıntıda bir müşterinin birden çok hesabı, bir hesabın da birden çok müşterisi olabilir. Slayttaki ER diyagramında (ekrandan, 02:15:00) `Customers` varlık kümesi (ad, adres, telefon ve anahtar `ssn`) ile `Accounts` varlık kümesi (anahtar `num`, `type`, `bal.`) arasında `owns` bağıntısı vardır. Bunun SSDM grafı şöyle çizildi:

- Kökten müşteriler (customer) ve hesaplar (account) çıkar.
- Birinci müşteri (c1) ve ikinci müşteri (c2) gösterilir. Her müşterinin nitelikleri yapraklardır; bunların hepsi bulunmak zorunda değildir.
- Bir hesap (a1) tanımlanır. Bu, büyük bir veri yığınının yalnız küçük bir parçasıdır: iki müşteri ve bir hesap. Kökten c1 ve c2'ye `customer`, a1'e `account` kenarları gider.
- c1'in yaprak kenarları `ssn`, `name`, `address` ve `phone`'dur; a1'in yaprak kenarları `num`, `type` ve `balance`'tır (ör. `type` için bir "saving" değeri).
- "owns" (sahiptir) okları iki müşteriden de a1'e gider. Demek ki a1 ortak bir hesaptır. Hesabın nitelikleri slaytta kırmızıyla çizilmişti.

Bu graf küçük dünyadaki bütün anlamı taşır ve daha esnek bir yapıdır. Hoca bir esneklik daha gösterdi: a1 köke bağlı olmak zorunda değildir. a1 hem c1'in hem c2'nin alt elemanı olarak yazılabilir. Bu durumda XML dokümanında a1 iki yerde tekrar eder. Bu tekrar görünüştedir; XML'in iç gerçeklemesinde bu dezavantaj ortadan kaldırılır ve veri bir yerde saklanır.

### 13.4 Takım, oyuncu, taraftar ve renk örneği

Daha karmaşık bir ilişkisel tasarımda takım (team), oyuncu (player), taraftar (fan) ve renk (color) vardır. Slayttaki ER diyagramında (ekrandan, 02:20:00) `Teams`, `Players`, `Fans` ve `Colors` varlık kümeleri; takım ile oyuncu arasında `plays` ve `captain` bağıntıları; taraftarla takım, taraftarla oyuncu, takımla renkler ve taraftarla renkler arasında bağıntılar vardır. Slayttaki SSDM tasarımında:

- `team`, `player` ve `fan` köke bağlanmıştır.
- Renkler köke bağlanmamıştır. Taraftarın sevdiği renkler `fan`'ın altında, takımın renkleri `team`'in altındadır.
- Diğer bağıntılar oklarla gösterilir: oyuncudan oynadığı takıma `playsFor`, taraftardan tuttuğu takıma `favTeam` ve taraftardan favori oyuncusuna `fav. player`.
- Takım düğümünün altında `name` ve renk yaprakları (ör. green, black) vardır.

Bir taraftara bakıldığında adı gibi bilgileri ve sevdiği renkler görülür. Favori oyuncusuna bir ok vardır, ama tuttuğu bir takım görünmez. Demek ki bu bağıntı kısmidir; her taraftar bu bağıntıda yer almak zorunda değildir.

Hoca, her şeyi doğrudan kökten çıkarıp birinci derece düğümler arasında bağıntı kurmanın da, bazı elemanları başka elemanların alt elemanı yapmanın da mümkün olduğunu söyledi. Aynı küçük dünya için farklı bir SSDM çizmek istenirse çizilebilir; yeter ki aynı anlamı ve kuralları taşısın. Hocaya göre bu kısım oldukça basit ve eğlencelidir.

## 14. DTD ile Valid XML

### 14.1 DTD ve XML Schema

Valid XML'de içerik belirli bir gramere ya da dile göre tanımlanır. İki seçenek vardır:

- **XML Schema (XSD):** Çok kapsamlı bir tanım dilidir. Elemanların ve niteliklerin belirlenmesi, nitelik tipleri, iç içe yapılandırma, sıralanma, adetler, zorunlu ya da seçimli olma gibi kurallar çok ayrıntılı tanımlanır. Hoca XSD'yi derse dahil etmedi.
- **DTD:** Daha kaba taslak bir gramerdir, bu yüzden daha kolaydır. Veri tipleri neredeyse yoktur. Referanslar (`IDREF`) tipsizdir: bir şeye işaret edilir, ama işaret edilen şeyin tipi belli değildir. Hoca bunu C'deki `void` işaretçisine benzetti; bir yere işaret eder ama işaret ettiği yerin tipi önemli değildir.

Yapısala yakınlık bakımından sıralandığında, valid XML'in içinde DTD ile tanımlanan daha esnek, XSD ile tanımlanan daha katıdır. İlişkisel modele en yakın olan, XSD ile tanımlanmış valid XML'dir.

### 14.2 DTD grameri

DTD, başka bir dokümanın tipi için tanımlar içerir. Slaytta siyahla yazılan anahtar sözcükler bu biçimde yazılmalıdır. DTD şunları söyler:

- Uygun bir XML dokümanında hangi elemanlar olmalıdır.
- Bir elemanın hangi nitelikleri olmalıdır.
- Bir elemanın içinde başka elemanlar varsa, bunlar parantez içinde gösterilir (iç içe elemanlar).
- Elemanın içinde başka eleman yoksa ve veri varsa, yani yapraklara inilmişse, içerik `#PCDATA` (parsed character data) olarak belirtilir.
- Elemanın içi boşsa ve bilgi yalnız niteliklerde tutuluyorsa, bu `EMPTY` ile belirtilir.

Adetler için basit düzenli ifade (regular expression) işaretleri kullanılır:

- `*`: Sıfır ya da daha çok (hiç olmayabilir).
- `+`: En az bir.
- `?`: Sıfır ya da bir.
- `|`: Veya.

Hoca bu işaretlerin derleyiciler dersinden ve programlama dillerinden tanıdık olması gerektiğini söyledi.

Nitelik tipleri şunlardır:

- **`ID`:** Tekil kimlik.
- **`CDATA`:** Karakter verisi.
- **`IDREF` / `IDREFS`:** Bir ya da birden çok `ID`'ye işaret.
- **Sayım (enumeration):** Belirli bir değer listesi. Örneğin kitabın türü bir listedeki değerlerden biri olacaksa değerler `|` ile ayrılarak yazılır; "enum" gibi bir sözcük yazılmaz. Slayttaki örnek: `Genre (Comedy|drama|sci)`.

Slayttaki özet ("DTD- içiçe elementler, attribute tipleri", ekrandan, 02:25:00):

```xml
<!ELEMENT Bookstore (Book | Magazine)*>
...
<!ELEMENT Book (Title, Authors, Remark?)>
  <!ATTLIST Book ISBN ID #REQUIRED
                 Price CDATA #REQUIRED
                 Edition CDATA #IMPLIED
                 Authors IDREFS #IMPLIED
                 Genre (Comedy|drama|sci) >
```

Ayrıca niteliğin zorunlu olduğu `#REQUIRED`, isteğe bağlı olduğu `#IMPLIED` ile belirtilir.

### 14.3 Kitapçı DTD'si

Slayttaki birinci örnek ("Örnek1", ekrandan, 02:30:00) şöyledir; sağında Bölüm 10.3'teki iki kitaplı doküman vardır:

```xml
<!DOCTYPE Bookstore [
  <!ELEMENT Bookstore (Book | Magazine)*>
  <!ELEMENT Book (Title, Authors, Remark?)>
  <!ATTLIST Book ISBN CDATA #REQUIRED
                 Price CDATA #REQUIRED
                 Edition CDATA #IMPLIED>
  <!ELEMENT Magazine (Title)>
  <!ATTLIST Magazine
            Month CDATA #REQUIRED
            Year CDATA #REQUIRED>
  <!ELEMENT Title (#PCDATA)>
  <!ELEMENT Authors (Author+)>
  <!ELEMENT Remark (#PCDATA)>
  <!ELEMENT Author (First_Name,Last_Name)>
  <!ELEMENT First_Name (#PCDATA)>
  <!ELEMENT Last_Name (#PCDATA)>
]>
```

Kitapçı örneğinin DTD'si şu kuralları koyar:

- Kökte `bookstore` olmalıdır.
- `bookstore`'un içinde `book` ya da `magazine` elemanları bulunur; bu ikisinden herhangi biri sıfır ya da daha çok kez gelebilir. Hiç kitap olmayabilir, hiç dergi olmayabilir, ikisi de olmayabilir ya da hep dergi olabilir. Hoca bir karşılaştırma yaptı: kural `book, magazine*` diye yazılsaydı, tam bir `book` olması gerekirdi.
- `book`'un altında `title` ve `authors` mutlaka bulunmalıdır; bir kitabın adı ve yazarı olmadan olmaz. `remark` (`?`) ise ya bir kez bulunur ya hiç bulunmaz. Remark kitaba eklenmiş ek bir bilgi, örneğin bir reklam gibidir.
- `Book`'un nitelikleri `ISBN` (`CDATA`, `#REQUIRED`), `Price` (`CDATA`, `#REQUIRED`) ve `Edition`'dır (`CDATA #IMPLIED`, olmayabilir). Önceki özet slaytında `ISBN` `ID` tipinde gösterilmişti; bu örnekte `CDATA`'dır.
- `Magazine`'in altında alt eleman olarak `Title` vardır. Ay (`Month`) ve yıl (`Year`) bilgisi zorunlu nitelik olarak tanımlanmıştır, ama örnek dokümanda dergi yoktur.
- `authors`'ın içinde bir ya da daha çok `author` vardır (`+`); bir kitabın en az bir yazarı olmalıdır.
- `author`'ın içinde `firstname` ve `lastname` alt elemanları vardır.

Örnek, Python'daki lxml kütüphanesiyle de denetlendi: doküman bu DTD'ye göre validdir. Kural `(Book, Magazine*)` yapıldığında ise iki kitap içeren doküman geçersiz olur; çünkü bu kural tam olarak bir `Book` ister.

Hoca tasarımın esnek olduğunu tekrar vurguladı. `firstname` ve `lastname`, `author`'ın alt elemanları yerine nitelikleri olarak da tasarlanabilirdi. Hatta `author`, `authors`'ın niteliği olarak tanımlanabilirdi. Bu örnekte `ID` ve `IDREF` kullanılmaz, çünkü bir elemanın başka bir elemana işaret etmesi söz konusu değildir.

### 14.4 İkinci örnek: ID ve IDREFS ile referans

İkinci örnekte DTD şöyle değiştirildi ("Örnek2", ekrandan, 02:35:00):

```xml
<!DOCTYPE Bookstore [
  <!ELEMENT Bookstore (Book*, Author*)>
  <!ELEMENT Book (Title, Remark?)>
  <!ATTLIST Book ISBN ID #REQUIRED
                 Price CDATA #REQUIRED
                 Authors IDREFS #REQUIRED>
  <!ELEMENT Title (#PCDATA)>
  <!ELEMENT Remark (#PCDATA | BookRef)*>
  <!ELEMENT BookRef EMPTY>
  <!ATTLIST BookRef book IDREF #REQUIRED>
  <!ELEMENT Author (First_Name, Last_Name)>
  <!ATTLIST Author Ident ID #REQUIRED>
  <!ELEMENT First_Name (#PCDATA)>
  <!ELEMENT Last_Name (#PCDATA)>]>
```

Uygun doküman:

```xml
<Bookstore>
  <Book ISBN="ISBN-0-13-713526-2" Price="100" Authors="JU JW">
    <Title>A First Course in Database Systems</Title>
  </Book>
  <Book ISBN="ISBN-0-13-815504-6" Price="85" Authors="HG JU JW">
    <Title>Database Systems: The Complete Book</Title>
    <Remark> Amazon.com says: Buy this book bundled with
      <BookRef book="ISBN-0-13-713526-2" /> - a great deal!
    </Remark>
  </Book>
  <Author Ident="HG">
    <First_Name>Hector</First_Name>
    <Last_Name>Garcia-Molina</Last_Name>
  </Author>
  <Author Ident="JU">
    <First_Name>Jeffrey</First_Name>
    <Last_Name>Ullman</Last_Name>
  </Author>
  <Author Ident="JW">
    <First_Name>Jennifer</First_Name>
    <Last_Name>Widom</Last_Name>
  </Author>
</Bookstore>
```

Değişiklikler şunlardır:

- `Author`'a `Ident` adlı bir `ID` niteliği eklendi; önceden yazarın kimliği yoktu. `Book`'un `ISBN` niteliği de `ID` oldu.
- `Author` köke bağlandı (`Bookstore (Book*, Author*)`). Böylece yazarlar ve kitaplar aynı seviyeye geldi.
- `Authors`, `Book`'un bir niteliğine taşındı ve tipi `IDREFS` oldu. Hoca, önceki örnekte söylediği "authors nitelik olarak da tasarlanabilir" seçeneğinin burada kullanıldığını belirtti.

Böylece bir kitabın `authors` niteliği, yazarların kimliklerini listeler. Slayttaki örnekte ikinci kitabın yazarları `HG`, `JU` ve `JW` kimlikli yazarlardır. Bu yazarların bilgileri, kökün altındaki `author` elemanlarında alt eleman olarak bulunur. SSDM grafındaki oklar bu şekilde sağlanmış olur. İç içe elemanlar ve yapraklardaki veriler de yine grafın alt alta elemanlarına ve yapraklarına karşılık gelir. Böylece SSDM grafını temsil eden bir DTD ve ona uygun bir XML örneği görülmüş olur.

Slaytta kırmızıyla vurgulanan yeni bir yapı daha vardır: `Remark` artık karışık içeriklidir (`(#PCDATA | BookRef)*`), yani metinle `BookRef` elemanları iç içe geçebilir. `BookRef` boş (`EMPTY`) bir elemandır; bilgisini yalnız `book` adlı `IDREF` niteliğinde taşır ve başka bir kitabın `ISBN` kimliğine işaret eder. Bu doküman da lxml ile denetlendi ve DTD'ye göre validdir.

Referanslar tipsizdir. `HG` değeri bir yazar tipine değil, `HG` kimliğini taşıyan herhangi bir elemana işaret eder. Hocanın örneğiyle, dokümana alakasız bir "araba" elemanı eklenip ona da `HG` kimliği verilirse, kitabın referansı bu elemana da işaret edebilir. (Bir doküman içinde aynı `ID` değeri iki kez kullanılamaz; yani yazar `HG` olmasaydı ve araba bu kimliği taşısaydı, referans arabaya işaret ederdi. lxml denemesinde `Authors` niteliğinin bir araba elemanının kimliğine işaret ettiği doküman da valid çıktı.) Çünkü işaret edilen elemanın tipi tutulmaz, yalnız kimlik değeri tutulur. Bu yüzden DTD oldukça gevşek bir gramerdir.

Hoca, bu tasarım kısmının oldukça anlaşılır ve zevkli olduğunu, muğlak bir yanı olmadığını söyledi. XPath ve XQuery ise "sakar" sorgulama dilleri olarak bilinir; ders bunlara girmeden burada bitirildi.

## Örnek Sorular

**Soru 1** (derste sözlü, 02:28:30): Kitapçı DTD'si şu kuralları koyuyor: kök `bookstore`; altında `book` ya da `magazine` elemanlarından sıfır ya da daha çok; `book` altında `title`, `authors` ve isteğe bağlı `remark`; `book` nitelikleri `ISBN` (zorunlu), `price` (zorunlu), `edition` (isteğe bağlı); `authors` altında en az bir `author`. Örnek dokümanda kökte `bookstore`, altında iki `book` var, `magazine` yok. İki kitapta da `title` ve `authors` var; yalnız birinde `remark` var. İki kitapta da `ISBN` ve `price` var; yalnız birinde `edition` var. Doküman bu DTD'ye uygun mu?

DTD ve doküman Bölüm 14.3 ve 10.3'tedir (ekrandan, 02:30:00).

> **Çözüm (derste verildi):** Kurallar tek tek kontrol edilir. Kök `bookstore`'dur. İki `book` elemanı `(book | magazine)*` kuralına uyar; `magazine` olmaması da uygundur. Her kitapta zorunlu `title` ve `authors` vardır. `remark` `?` ile tanımlandığı için bir kitapta olması, diğerinde olmaması uygundur. Zorunlu `ISBN` ve `price` iki kitapta da vardır. `edition` `#IMPLIED` olduğu için bir kitapta bulunmaması uygundur. Her `authors` içinde en az bir `author` vardır (iki ve üç yazar). Doküman DTD'ye uygundur, yani validdir. Bu sonuç lxml ile de doğrulandı.

**Soru 2** (derste sözlü, 02:36:28): Verilen bir XML dokümanının valid olmasını sağlayacak bir DTD yazınız. Ya da tersi: Verilen DTD'ye göre bir XML dokümanı uygun mudur?

> **Çözüm (derste verilmedi):** Hoca bu soru tipini, derste anlatılan konunun anlaşılmasını ölçen tipik bir soru olarak andı; somut doküman vermedi. Yöntem: Önce kök eleman belirlenir. Sonra her elemanın alt elemanları ve kaç kez geçtikleri (`*`, `+`, `?`) yazılır. Yaprak elemanlara `#PCDATA` verilir. Nitelikler için tip (`ID`, `IDREF(S)`, `CDATA`, sayım) ve zorunluluk (`#REQUIRED`, `#IMPLIED`) belirlenir. Bir eleman bazı örneklerde varken bazılarında yoksa `?` ya da `*`, nitelik bazı örneklerde yoksa `#IMPLIED` kullanılır. Ters yönde ise yukarıdaki Soru 1'deki gibi her kural doküman üzerinde tek tek kontrol edilir.

**Soru 3** (derste sözlü, 02:20:26): Takım, oyuncu, taraftar ve renk küçük dünyası için slayttakinden farklı bir SSDM grafı çiziniz.

> **Çözüm (derste verilmedi):** Bir seçenek şudur: `team`, `player`, `fan` ve `color` dört tür düğüm olarak doğrudan kökten çıkarılır. Renk düğümleri tek bir yerde tutulur ve takımlardan ("renkleri") ve taraftarlardan ("sevdiği renk") renklere oklar çizilir. Taraftardan takıma ("tutar") ve oyuncuya ("favori oyuncu") oklar korunur. Hocanın belirttiği koşul, yeni grafın aynı anlamı taşıması ve SSDM kurallarına (tek kök, ara düğümler, yapraklarda değerler, ilişkiler için oklar) uymasıdır.

**Soru 4** (derste sözlü, 02:40:32): Verilen bir saklı yordamın ne yaptığını açıklayınız.

> **Çözüm (derste verilmedi):** Hoca bu tip soruyu, yordam yazdırmak yerine yordamın ne yaptığını sormak için örnek verdi; somut yordam göstermedi. Bu derste incelenen yordamlar alıştırma olarak kullanılabilir. Örneğin müşteri silme tetikleyicisinin fonksiyonu için açıklama şöyledir: silinmek istenen müşterinin (`OLD`) gönderim tarihi NULL olan siparişi yoksa, müşterinin sipariş kayıtlarını `orderline` ve `orderinfo`'dan siler ve silmeye izin verir; varsa silmeyi iptal edip "bekleyen sipariş var" bildirimi verir.

**Soru 5** (ekrandan, 01:25:00): "Example: (state what the following trigger does..)": Aşağıdaki tetikleyicinin (`customer_trigger() returns trigger`) ne yaptığını açıklayınız. Şema `customer`, `orderinfo` ve `orderline` tablolarından oluşur (Bölüm 8.4).

<!-- BELİRSİZ: Fonksiyonun gövdesi karelerde görünmüyor; soru metni yalnız slayt başlığından, çözüm hocanın sözlü anlatımından alındı. -->

> **Çözüm (derste verildi):** Tetikleyici bir müşteri silinmeden önce çalışır. `OLD` kaydındaki müşteri numarasıyla `orderinfo` tablosunda `date_shipped` değeri NULL olan, yani henüz gönderilmemiş sipariş arar. Böyle sipariş yoksa müşterinin eski sipariş kayıtlarını `orderline` ve `orderinfo` tablolarından siler ve `OLD` döndürerek silmeye izin verir. Böyle sipariş varsa "deletion aborted, outstanding orders present" bildirimini verir ve silme gerçekleşmez. Amaç, yabancı anahtar kısıtından daha ince bir kural koymaktır: bekleyen siparişi olmayan müşteri silinebilsin, olan silinemesin.

## Dersin Toparlaması

Bu derste veritabanı programlamanın üç yaklaşımı karşılaştırıldı. Gömülü SQL, SQL'i ana dilin içine `EXEC SQL` bölgeleri ve `:` ile işaretlenen ortak değişkenlerle yerleştirir. Ön işlemciden geçtiği için en yavaş yaklaşımdır. İmleçlerle çok satırlı sonuçlar dolaşılır ve güncellenir, dinamik SQL ile sorgular çalışma zamanında kurulur. SQLJ bunun Java'daki karşılığıdır. JDBC gibi API'ler sürücü, bağlantı, ifade ve sonuç kümesi nesneleriyle daha esnek ve taşınabilir bir yol sunar. Saklı yordamlar programı veritabanında tutar, iletişim maliyetini en aza indirir ve en hızlı yoldur, ama taşınabilir değildir. Stok ve sipariş örnekleri, fonksiyonların tetikleyicilerle birleştirilerek veritabanı bütünlüğünün otomatik ve ince ayarlı biçimde nasıl korunabileceğini gösterdi.

Dersin ikinci yarısında ilişkisel modele alternatif olarak XML ve yarı yapısal veri işlendi. XML, veriyle üst veriyi aynı yerde tutar, şema esnekliği sağlar ve NULL ihtiyacını ortadan kaldırır. İyi biçimli ve valid XML ayrımı, SSDM grafıyla tasarım ve DTD ile gramer tanımlama ayrıntılı örneklerle anlatıldı. XPath ve XQuery ileriye bırakıldı. Dönemin kalan derslerinde performans açısından indeks yapılarına (B ağacı ve hash organizasyonları) giriş yapılması planlanıyor.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
