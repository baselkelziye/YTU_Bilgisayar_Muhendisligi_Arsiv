# Ders 10 Çalışma Özeti: Veritabanı Programlama ve XML ile Yarı Yapısal Veri

## Genel Konular

- Veritabanı programlamaya genel bakış
  - Veritabanı programlamanın temel adımları: bağlantı (connection) açmak, sorguları göndermek (submit) ve bağlantıyı kapatmak.
  - Üç katmanlı mimaride (sunum, uygulama, veritabanı katmanı) orta katmandaki bağlantı havuzu (connection pooling), veritabanının sınırlı bağlantı kapasitesini çok sayıda kullanıcının paylaşmasını sağlar.
    - Hoca bunu işletim sistemindeki süreç zamanlamasına (process scheduling) benzetti: kullanıcılar kaynağı sürekli değil, arada bir sorgu göndererek kullanır.
    - Bağlantı sayısı sınırlıdır, çünkü her bağlantı kilit, tampon havuzu gibi ana bellek kaynakları kullanır.
  - Empedans uyumsuzluğu (impedance mismatch): uygulama dili ile veritabanı arasında veri tipleri ve veri işleme tarzı farklıdır.
    - Tip dönüşümü (casting) gerekir; örneğin `VARCHAR` karşılığı uygulamada `String` olur, sayısal tiplerin boyutları sistemden sisteme değişebilir.
    - Teoride ilişkisel model küme (set) esaslıdır, gerçek sistemler ise tekrar içerebilen torba (bag) esaslı çalışır.
- Veritabanı programlamanın üç yaklaşımı
  - Gömülü SQL (Embedded SQL): SQL komutları C, Java gibi bir ana dilin içine gömülür.
  - Kütüphane/API yaklaşımı: bağlantı ve sorgu sonuçlarını işleme fonksiyonları sunan bir kütüphane (C için SQL/CLI benzeri kütüphaneler, Java için JDBC) kullanılır.
  - Saklı yordamlar (stored procedures): programı veritabanı sisteminin kendi dilinde (PL/SQL, PL/pgSQL) yazıp veritabanında saklamak.
  - Hız sıralaması (hocanın verdiği): en hızlısı saklı yordam, sonra API, en yavaşı gömülü SQL. Yapılabilecek işler bakımından ise ana dili kullanan ilk iki yaklaşım çok daha esnektir.
  - Slayttaki özet (ekrandan, 00:15:00): gömülü komutlar "yavaş ve taşınabilir değil (farklı platformlarda yeniden derleme gerekir)"; JDBC gibi kütüphaneler "hızlı ve yürütme düzeyinde taşınabilir (DBMS'e özgü sürücü üzerinden)", bir uygulama aynı anda birkaç veritabanına erişebilir; yeni ve tam teşekküllü bir dil (saklı yordam dili) "empedans uyumsuzluğunu en aza indirir, en hızlıdır ama çok esnek değildir".
- Gömülü SQL
  - Gömülü kod, derlemeden önce bir ön işlemciden (preprocessor) geçer. Bu, derleme süresini uzatır ve her platformda yeniden derleme gerektirir.
  - Gömülü bölgeler `EXEC SQL` ile işaretlenir. Ortak değişkenler (shared/host variables) `BEGIN DECLARE SECTION ... END DECLARE SECTION` arasında tanımlanır (slayttaki örnekte `float salary, raise; int dno, dnumber, SQLCODE, ...;`).
  - Bağlantı komutları (ekrandan, 00:05:00): `CONNECT TO server-name AS connection-name AUTHORIZATION user-account-info;`, etkin bağlantıyı değiştirmek için `SET CONNECTION connection-name;`, kapatmak için `DISCONNECT connection-name;`. Birden çok bağlantı açılabilir ama yalnız biri etkindir.
  - Ortak değişkenler SQL içinde başlarında iki nokta (`:`) ile kullanılır; gömülü bölgenin dışında normal değişken gibi kullanılır.
  - Hata durumu `SQLCODE` gibi bir bayrakla izlenir; 0 başarı demektir. Slayttaki tek kayıt örneğinde `SQLCODE == 0` ise sonuç basılır, değilse "SSN does not exist" yazılır (ekrandan, 00:20:00).
  - Tek kayıt dönen sorgu (birincil anahtar SSN ile çalışan bilgisi çekme) ve çok kayıt dönen sorgu (bir departmandaki çalışanları imleçle dolaşma) örnekleri incelendi.
  - İmleç (cursor): çok satırlı sonuç üzerinde satır satır dolaşmayı sağlar; programlama dillerindeki iterasyonun veritabanı karşılığıdır. Dolaşırken güncelleme yapılacaksa imleç `FOR UPDATE OF salary` gibi bir ifadeyle tanımlanır.
  - Dinamik SQL: sorgunun çalışma zamanında oluşturulmasıdır. `PREPARE` ile hazırlanan komut, planlayıcının her çalıştırmada yeniden optimize etmesini önler.
  - SQLJ: gömülü SQL'in Java karşılığıdır; arka planda JDBC'yi sarmalayan (wrapper) bir yapıdır. Kullanımı kolay, JDBC'ye göre biraz yavaştır. Çok satırlı sonuçlar için isimli (named) ve konumsal (positional) iteratörler vardır.
    - Slayta göre (ekrandan, 00:30:00): SQLJ'de ortak değişkenler statik bağlanır; derleme süresi uzun, çalışma süresi kısadır. JDBC ise tamamen dinamiktir: SQL hataları ve optimizasyon çalışma zamanında ortaya çıkar. Bir SQLJ çevirici SQL komutlarını Java'ya çevirir, bunlar JDBC arayüzüyle çalıştırılır.
- JDBC
  - Temel sınıflar: sürücü (driver), bağlantı (connection), ifade (statement), sonuç kümesi (result set); dinamik sorgularda ayrıca sonuç kümesi üst verisi (ResultSetMetaData). Slayttaki zincir: Driver → Connection → Statement → ResultSet (ekrandan, 00:35:00).
  - API yaklaşımının slayttaki artısı ön işlemci gerekmemesidir; eksileri SQL sözdizimi denetiminin çalışma zamanında yapılması ve sonuçtaki niteliklerin tip ve sayısı önceden bilinmediği için programlamanın karmaşıklaşmasıdır. C için standart SQL/CLI kütüphanesi (`sqlcli.h`), Java için JDBC kullanılır.
  - Akış: sürücüyü yükle, kimlik doğrulama ile bağlantı aç, ifade gönder, sonuç kümesini döngüyle işle.
  - Parametreli sorguda `?` yer tutucuları sırayla program değişkenlerine bağlanır (birinci `?`'e SSN gibi). Slayttaki örnekte sürücü `Class.forName("oracle.jdbc.driver.OracleDriver")` ile yüklenir, bağlantı `DriverManager.getConnection(...)` ile açılır, sorgu `conn.prepareStatement(stmt1)` ile hazırlanır, `p.setString(1, ssn)` ile bağlanır ve `p.executeQuery()` ile çalıştırılır (ekrandan, 00:40:00).
  - Hazır ifadeler (prepared statements) ve saklı yordam çağrıları da JDBC üzerinden yapılabilir.
- Saklı yordamlar ve fonksiyonlar
  - Program veritabanında saklanır; istemciler onu tek bir komutla çağırır. İstemci ile sunucu arasındaki etkileşim azaldığı için iletişim maliyeti düşer.
  - Slayttaki diğer avantajlar (ekrandan, 00:45:00): yordam birçok uygulamaya gerekiyorsa hepsi onu çağırabilir (tekrar azalır) ve görünümlerin (views) modelleme gücü artar.
  - Standart sözdizimi SQL/PSM'dir (ekrandan, 01:10:00): `CREATE PROCEDURE ad (params) local-declarations procedure-body;`, `CREATE FUNCTION ad (params) RETURNS return-type local-declarations function-body;`, çağırma `CALL ad (arguments);`.
  - Dezavantajı: veritabanları arasında taşınabilir değildir (Oracle'da PL/SQL, PostgreSQL'de PL/pgSQL).
  - Fonksiyon bir değer döndürür, yordam döndürmek zorunda değildir. `CREATE OR REPLACE` var olan tanımı hata vermeden yeniler.
  - Örnekler: departmandaki çalışan sayısına göre departmanı büyük/orta/küçük diye sınıflandıran fonksiyon; stokta azalan ürünleri yeniden sipariş (`reorders`) tablosuna ekleyen fonksiyon ve aynı işi satır satır yapan tetikleyici; bekleyen siparişi olan müşterinin silinmesini engelleyen tetikleyici.
- XML (Extensible Markup Language)
  - Bir işaretleme dilidir, programlama dili değildir. Verinin üstüne etiketler koyarak veriyle birlikte üst veriyi (metadata) de taşır: kendini tanımlayan (self-describing) veri.
  - Kullanım alanları: programlar arası veri iletişimi (JSON'a alternatif), farklı şemalı veritabanlarının sarmalayıcılarla tek veritabanında birleştirilmesi.
  - HTML verinin sunumu için, XML verinin saklanması, düzenlenmesi ve sorgulanması için kullanılır.
  - XML ve HTML, elektronik dokümanların yapısını ve içeriğini tanımlayan kapsamlı uluslararası standart SGML'in (Standard Generalized Markup Language) alt kümeleridir (ekrandan, 01:35:00).
  - Sözdizimi: iç içe elemanlar (elements), başlangıç ve bitiş etiketleri (ya da boş etiket), başlangıç etiketinin içine yazılan nitelikler (attributes), tek kök eleman, `<?xml version="1.0" encoding="UTF-8"?>` bildirimi; büyük/küçük harfe duyarlıdır (`<contact-info>` ile `<Contact-Info>` farklıdır).
  - İyi biçimli (well-formed) XML: tek kök, eşleşen etiketler, bir eleman içinde her niteliğin tek olması. Valid XML: ayrıca bir DTD ya da XML Schema'daki kurallara uyar.
  - Ayrıştırıcılar (parsers) DOM ve SAX biçimindedir.
- XML ile ilişkisel modelin karşılaştırılması
  - Tasarım: ilişkisel modelde ER, XML'de SSDM (yarı yapısal veri modeli, bir graf modeli).
  - Yapı: tablolar ve sabit şema yerine esnek ağaç yapısı; şema bilginin içine gömülüdür.
  - Şema esnekliği: bir kitapta `edition` varken diğerinde olmayabilir; NULL yazmak gerekmez.
  - Sorgulama: SQL yerine XPath ve XQuery; hoca bunları "sakar" (awkward) diller olarak niteledi.
  - Sıra: ilişkisel tabloda kayıtların sırası yoktur, XML dokümanı sıralıdır.
  - Gerçekleme: ilişkisel sistemler yerleşik ve başarılıdır; XML çoğunlukla SQL sistemlerine eklenti/veri tipi olarak işlenir, yalnız XML'e dayanan sistemler çoğunlukla prototiptir.
- Yapısal, yarı yapısal ve yapısal olmayan veri
  - Yapısal veri: önceden belli, katı şema (ilişkisel model).
  - Yarı yapısal veri: bir yapısı vardır ama her kaydın yapısı aynı değildir; önceden tanımlı şema yoktur (XML, iyi biçimli ve valid olarak ikiye ayrılır).
  - Yapısal olmayan veri: HTML, Word dokümanı gibi üst verisiz metin.
  - Nesnelerin interneti ve sosyal medya gibi kaynaklardan gelen, önceden tahmin edilemeyen veri ilişkisel modele uymaz.
- SSDM grafı
  - Bir kök, ara (interior) düğümler (elemanlar) ve yapraklar (değerler) vardır. Yapraktaki kenar etiketi nitelik adıdır, yaprak değeri tutar.
  - Elemanlar arasındaki ilişkiler oklarla gösterilir; ilişkisel modelin aksine ilişki varlık kümeleri arasında değil, tek tek varlıklar arasında açıkça görünür.
  - Müşteri-hesap (N:M) ve takım-oyuncu-taraftar-renk örnekleri çizildi. Aynı küçük dünya için farklı SSDM tasarımları mümkündür.
- DTD (Document Type Definition)
  - XML Schema (XSD) çok kapsamlıdır ve derse alınmadı; DTD daha kaba bir gramerdir, veri tipleri sınırlıdır.
  - Eleman tanımında iç içe elemanlar parantez içinde, yapraktaki veri `#PCDATA` olarak, içi boş eleman `EMPTY` olarak yazılır.
  - Düzenli ifade işaretleri: `*` sıfır ya da daha çok, `+` en az bir, `?` sıfır ya da bir, `|` veya.
  - Nitelik tipleri: `ID`, `IDREF`/`IDREFS`, `CDATA`, sayım (enumeration; slayttaki örnek `Genre (Comedy|drama|sci)`). `#REQUIRED` zorunlu, `#IMPLIED` isteğe bağlı nitelik demektir.
  - Kitapçı (bookstore) örneği (ekrandan, 02:30:00): `<!ELEMENT Bookstore (Book | Magazine)*>`, `<!ELEMENT Book (Title, Authors, Remark?)>`, `Book` nitelikleri `ISBN` ve `Price` (`CDATA #REQUIRED`), `Edition` (`CDATA #IMPLIED`); `Magazine (Title)` ve nitelikleri `Month`, `Year` (`CDATA #REQUIRED`); `<!ELEMENT Authors (Author+)>`, `<!ELEMENT Author (First_Name, Last_Name)>`, yapraklar `#PCDATA`.
  - İkinci örnekte (ekrandan, 02:35:00) kök `(Book*, Author*)` oldu; yazarlar köke taşınıp `Ident ID #REQUIRED` niteliği aldı; `Book`'un `ISBN`'i `ID`, `Authors` niteliği `IDREFS` oldu (ör. `Authors="HG JU JW"`). `Remark (#PCDATA | BookRef)*` içindeki boş `BookRef` elemanı `book IDREF` niteliğiyle başka bir kitabın ISBN'ine işaret eder. DTD referansları tipsizdir: bir `IDREF` aynı `ID` değerini taşıyan ilgisiz bir elemana da işaret edebilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kod parçalarını kopyalamak yetmez
  - Her veritabanının sözdizimi farklıdır; Oracle'da yazılan SQL PostgreSQL'de çalışmayabilir. En iyi öğrenme yolu bir ortam kurup kodu yazmak, çalıştırmak ve hatalarını ayıklamaktır.
- Bağlantı havuzu üç katmanlı mimarinin en büyük avantajıdır
  - Veritabanının sınırlı bağlantıları ve bellek kaynakları milyonlarca kullanıcıya bölünemez; orta katman bunları zamanlayarak paylaştırır.
- Saklı yordamlar iletişim maliyetini düşürür
  - Birçok SQL içeren işlem sunucuda yapılır, istemciye yalnız sonuç ya da başarı bilgisi gider.
- Tetikleyici ile fonksiyonun birlikte kullanımı
  - Fonksiyonu elle çağırmak statik bir ortam yaratır; tetikleyici, stok değiştikçe yeniden sipariş tablosunu adım adım ve otomatik doldurur.
- Bekleyen siparişi olan müşteriyi silme engeli
  - Bu kontrol yabancı anahtar kısıtından daha ince bir ayardır: yabancı anahtar tek başına sipariş vermiş hiçbir müşterinin silinmesine izin vermez, `ON DELETE CASCADE` ise teslim edilmemiş siparişleri de siler.
- XML'in en önemli avantajı şema esnekliğidir
  - Veriyle birlikte üst veri de gönderildiği için karşı taraf da sorgulama yapabilir; ilişkisel modeldeki gereksiz NULL değerlerinden kurtulunur.
- ER diyagramı çiziminde temel kurallar
  - Varlık kümeleri, aralarındaki bağıntı ve bağıntının eleman sayısı (1:1, 1:N, N:M) mutlaka yazılmalıdır. Hoca kendi çizimlerinde eleman sayısı yazılmadığında N'lik kabul edildiğini söyledi.
- Önemli soru tipleri
  - Bir XML dokümanının valid olmasını sağlayacak DTD yazmak ya da verilen bir XML'in bir DTD'ye uygun olup olmadığını kontrol etmek; verilen bir saklı yordamın ne yaptığını açıklamak; bir küçük dünya için SSDM çizmek.

## Kısa Tekrar Notları

- Veritabanı programlama adımları: bağlantı aç, sorgu gönder, sonucu işle, bağlantıyı kapat.
- Bağlantı havuzu = orta katmanda sınırlı veritabanı bağlantılarının kullanıcılar arasında paylaştırılması.
- Empedans uyumsuzluğu = uygulama dili ile veritabanı arasındaki tip ve işleme tarzı farkı (set ve bag farkı dahil).
- Üç yaklaşım: gömülü SQL, API (JDBC, C kütüphaneleri), saklı yordam. Hız: saklı yordam > API > gömülü SQL.
- Gömülü SQL: `EXEC SQL`, `DECLARE SECTION`, `:` ile ortak değişken, ön işlemci, `SQLCODE` = 0 başarı.
- İmleç = çok satırlı sonuç üzerinde dolaşma; güncelleme için `FOR UPDATE OF`.
- Dinamik SQL = çalışma zamanında oluşturulan sorgu; `PREPARE` planın yeniden kullanılmasını sağlar.
- SQLJ = Java'da gömülü SQL, JDBC'yi sarmalar; named ve positional iterator.
- JDBC sınıfları: Driver, Connection, Statement, ResultSet, ResultSetMetaData; `?` yer tutucuları.
- Saklı yordam: merkezi, hızlı, iletişim maliyeti düşük; taşınabilir değil. Fonksiyon değer döndürür.
- `CREATE OR REPLACE` = varsa hata vermeden yeniden tanımla.
- Stok örneği: miktarı eşiğe eşit ya da altında olan ürünler `reorders` tablosuna eklenir; `after insert or update ... for each row` tetikleyicisi bunu otomatikleştirir, eşik `tg_argv[0]` ile okunur.
- Müşteri silme tetikleyicisi: teslim tarihi NULL olan siparişi varsa silmeyi iptal eder.
- XML = genişletilebilir işaretleme dili, kendini tanımlayan veri; HTML sunum içindir.
- İyi biçimli: tek kök, eşleşen etiketler, eleman içinde tekil nitelikler. Valid: DTD/XSD'ye uygun.
- Ayrıştırıcılar: DOM, SAX.
- Veri türleri: yapısal (ilişkisel), yarı yapısal (XML), yapısal olmayan (HTML, metin).
- SSDM = kök, ara düğüm, yaprak; kenar etiketleri eleman/nitelik adları; oklar ilişkiler.
- DTD işaretleri: `*` 0+, `+` 1+, `?` 0/1, `|` veya; `#PCDATA`, `EMPTY`, `ID`, `IDREF(S)`, `CDATA`, `#REQUIRED`, `#IMPLIED`.
- DTD referansları tipsizdir.
- XML sorgulama: XPath ve XQuery.

## Detaylı Açıklamalar

- **Üç yaklaşımın karşılaştırılması.** Gömülü SQL'de program, ana dilin içine yerleştirilmiş "yabancı" SQL parçaları içerir. Program çalışmadan önce bu parçaların bir ön işlemciden geçirilip ana dilin anlayacağı çağrılara çevrilmesi gerekir. Bu, derleme süresini uzatır ve her platform için yeniden derleme gerektirir. API yaklaşımında ise yalnız bir kütüphane `include` (C) ya da `import` (Java) edilir ve kütüphanenin fonksiyonları kullanılır; bu yüzden daha taşınabilirdir. Saklı yordamlar veritabanı sisteminin kendi dilinde yazılır. Bu dillerde değişken, döngü (`WHILE`, `FOR`) gibi yapılar vardır ama bellek ve sistem üzerinde C/Java'daki kadar denetim yoktur. Buna karşılık dönüşüm ve empedans uyumsuzluğu gecikmesi olmadığı için en hızlı yaklaşım budur.
- **Gömülü SQL örnekleri (çalışan veritabanı).** İlk örnekte döngü içinde kullanıcıdan bir SSN (kimlik numarası) alınır. Bu çalışanın ad, soyad, adres ve maaş bilgisi `SELECT ... INTO` ile ortak değişkenlere aktarılır. `SQLCODE` 0 ise sonuç ekrana basılır. SSN birincil anahtar olduğu için tek satır döner ve imlece gerek yoktur. İkinci örnekte kullanıcıdan bir departman adı alınır. Bu departmandaki çalışanlar için bir imleç tanımlanır, imleç açılır (`OPEN`) ve `FETCH` ile satırlar sırayla ortak değişkenlere çekilir. Her çalışan için kullanıcıdan bir maaş artış miktarı istenir ve imlecin o anki satırı güncellenir. İmleç güncelleme amacıyla kullanılacağı için tanımında `FOR UPDATE OF salary` bulunur; yalnız okumak için kullanılsaydı bu ifade gerekmezdi. Hoca, gerçek programda `SQLCODE` sıfır değilse hatanın yakalanıp raporlanması gerektiğini, bunun genelde try-catch benzeri bir yapı içinde yapılacağını söyledi.
  - Slayttaki kod (ekrandan, 00:20:00 ve 00:25:00): birinci örnekte `EXEC SQL SELECT FNAME, LNAME, ADDRESS, SALARY INTO :fname, :lname, :address, :salary FROM EMPLOYEE WHERE SSN = :ssn;` kullanılır. İkinci örnekte önce `select DNUMBER into :dnumber from DEPARTMENT where DNAME = :dname` ile departman numarası bulunur, sonra `DECLARE EMP CURSOR FOR select SSN, FNAME, MINIT, LNAME, SALARY from EMPLOYEE where DNO = :dnumber FOR UPDATE OF SALARY` tanımlanır, `OPEN EMP` ve `FETCH from EMP into ...` ile dolaşılır ve `update EMPLOYEE set SALARY = SALARY + :raise where CURRENT OF EMP` ile güncellenir; sonunda `CLOSE EMP`. Hoca imleç tanımının derleme zamanına, açma ve çekme işlemlerinin çalışma zamanına ait olduğunu slayta not etti. Hocanın andığı "10, 20, 30" gibi hata değerleri slaytta yok; sözlü örnektir.
- **Dinamik SQL.** Sorgu derleme zamanında değil, çalışma zamanında bir dizgi olarak oluşturulur. Güncelleme komutlarında bu kolaydır. Ancak `SELECT` sorgularında sonuç kümesinin şeması (üst verisi) önceden bilinmediği için ek kod gerekir; Java/JDBC'de bu iş `ResultSetMetaData` nesneleriyle kolaylaşır. `PREPARE` ile hazırlanan komut, programın ileriki aşamalarında tekrar kullanılacağı işaretini taşır; planlayıcı aynı komutu her seferinde yeniden optimize etmez.
- **JDBC örneği.** Önce SQL kütüphanesi `import` edilir ve bağlanılacak sisteme (örneğin Oracle) uygun sürücü yüklenir. Sonra kullanıcı hesabıyla bağlantı açılır. Kimlik doğrulandıktan sonra kullanıcının yetkileri devreye girer; yetki dışı bir işlemde hata döner, bu yüzden kod try-catch içinde yazılmalıdır. Parametreli sorguda kullanıcıdan alınan SSN birinci `?`'e bağlanır, varsa başka değerler sonraki `?`'lere bağlanır. `execute` satırı tek bir satır olsa da arka planda sorgunun planlanması, çözümlenmesi, sonuç kümesinin oluşturulması ve ağ üzerinden paketler hâlinde gönderilmesi gerçekleşir. Sonuç kümesi bir `while` döngüsüyle işlenir.
  - **Ders sonrası not:** Hoca bağlantı açma adımını "yetkilendirme (authorization)" diye de andı. Doğrusu, bağlantı açılırken kimlik doğrulama (authentication) yapılır. Yetkilendirme (authorization), kimliği doğrulanan kullanıcının neler yapabileceğini belirler. Hoca da sırayı bu şekilde anlattı. Gömülü SQL'in `CONNECT TO ... AUTHORIZATION user-account-info` komutunda anahtar sözcük gerçekten `AUTHORIZATION`'dır; bu bölümde kullanıcı hesabı bilgisi verilir.
  - **Ders sonrası not:** Hoca sürücünün makinenin platformuna (Mac, Linux, Windows) göre değiştiğini söyledi. JDBC sürücüleri büyük olasılıkla platformdan çok bağlanılan veritabanı sistemine (Oracle, PostgreSQL vb.) özgüdür; Java kodu platformdan bağımsız çalışır. Slayt da JDBC'nin "DBMS'e özgü sürücü üzerinden" taşınabilir olduğunu yazar (ekrandan, 00:15:00).
- **Saklı fonksiyon: departman büyüklüğü.** Fonksiyon girdi olarak bir departman numarası alır, yerel bir değişkene bu departmandaki toplam çalışan sayısını sayar ve bu sayıya göre departmanın büyük, orta ya da küçük olduğunu bildirir.
- **Saklı fonksiyon ve tetikleyici: stok takibi.** Şemada `item` tablosu (ürün numarası birincil anahtar, açıklama, fiyat bilgileri) ve `stock` tablosu (ürün numarası hem birincil hem `item`'a yabancı anahtar, miktar) vardır. Slayttaki `reorders(min_stock int4) returns integer` fonksiyonu (ekrandan, 01:15:00), miktarı `min_stock`'a eşit ya da ondan küçük satırları sayar (`reorder_count`), sonra bu satırlar üzerinde `for stock_row in select * from stock where quantity <= min_stock loop` ile dolaşır. Her satır için `item` tablosundan ürünün satırını bulur, `'order more ' || açıklama || 's at ' || to_char(cost_price,'99.99')` biçiminde bir mesaj oluşturur ve ürün numarasıyla birlikte `reorders (item_id integer, message text)` tablosuna ekler; sonunda `reorder_count`'u döndürür. Fonksiyon elle çağrıldığında `reorders` tablosu yalnız çağrıldığı anlarda güncellenir. Tetikleyici sürümünde ayrı bir `reorder_trigger() returns trigger` fonksiyonu yazılır: eşik `mq := tg_argv[0]` ile okunur, `new.quantity <= mq` ise ürünün kaydı `item_record` değişkenine seçilir, `reorders`'a `(new.item_id, item_record.description)` eklenir ve `NULL` döndürülür. Tetikleyici `create trigger trig_reorder after insert or update ON stock for each row execute procedure reorder_trigger(3);` biçimindedir; eşik 3 argüman olarak verilir, fonksiyonun imzası boş olsa da argüman `tg_argv` ile okunur.
- **Tetikleyici: bekleyen siparişi olan müşteriyi silmeme.** Şema `orderinfo` (`orderinfo_id serial` birincil anahtar, `customer_id` `customer` tablosuna yabancı anahtar, `date_placed`, `date_shipped`, `shipping numeric(7,2)`) ve `orderline` (`orderinfo_id`, `item_id`, `quantity`; birincil anahtar `(orderinfo_id, item_id)`, iki sütun da yabancı anahtar) tablolarıyla genişletildi (ekrandan, 01:20:00). Slaytın başlığı "Example: (state what the following trigger does..)" idi ve fonksiyon `customer_trigger() returns trigger` diye başlıyordu (ekrandan, 01:25:00). Müşteri silinmeden önce (`BEFORE DELETE`) çalışan tetikleyici fonksiyonu, `OLD` kaydındaki müşteri numarasıyla `order_info` tablosunda gönderim tarihi NULL olan, yani henüz teslim edilmemiş sipariş arar. Böyle sipariş bulunmazsa müşterinin eski sipariş satırları `orderline` ve `order_info` tablolarından silinir ve `OLD` döndürülerek silmeye izin verilir. Bulunursa "deletion aborted, outstanding orders present" bildirimi verilir ve silme yapılmaz. Tetikleyicinin çağırdığı fonksiyonda `OLD` ve `NEW` değerleri kullanılabilir.
  <!-- BELİRSİZ: customer_trigger fonksiyonunun gövdesi karelerde görünmüyor; altyazıdaki "Order Rekord" büyük olasılıkla reorder_trigger'daki item_record gibi bir record değişkenidir (ör. order_record), doğrulanamadı. -->
- **XML belgesinin yapısı.** Örnek kitapçı dokümanında (ekrandan, 01:45:00) `Bookstore` kök elemandır, içinde iki `Book` elemanı vardır. Birinci kitapta `ISBN`, `Price="85"`, `Edition="3rd"` nitelikleri, ikincisinde yalnız `ISBN` ve `Price="100"` vardır. Birinci kitabın iki, ikincisinin üç yazarı vardır; yalnız ikincisinde `Remark` elemanı bulunur. Her başlangıç etiketinin bitiş etiketi vardır ve hiçbir eleman aynı niteliği iki kez içermez; dolayısıyla doküman iyi biçimlidir. Ayrıştırıcı bu kontrolleri çok hızlı yapar ve dokümanı bir graf yapısına çevirir; sorgular bu graf üzerinde çalışır. İlişkisel modelde bu esnekliği sağlamak için bütün olası nitelikleri şemaya koymak ve olmayanlara NULL yazmak gerekirdi.
- **SSDM ile ilişkisel tasarımın çizilmesi.** N:M müşteri-hesap örneğinde (ekrandan, 02:15:00) ER tarafında `Customers` (ad, adres, telefon, anahtar `ssn`) ile `Accounts` (anahtar `num`, `type`, `bal.`) arasında `owns` bağıntısı vardır. SSDM grafında kökten iki müşteri (c1, c2) ve bir hesap (a1) çıkar. Her müşterinin nitelikleri yapraklardır ve bunların hepsi bulunmak zorunda değildir. "owns" okları iki müşterinin de a1'e sahip olduğunu, yani a1'in ortak hesap olduğunu gösterir. Başka bir tasarımda a1, kökten çıkmak yerine hem c1'in hem c2'nin alt elemanı olarak yazılabilir. Takım-oyuncu-taraftar örneğinde `team`, `player` ve `fan` köke bağlanır. Renkler ise köke değil, takımların ve taraftarların altına bağlanır (takım renkleri ve taraftarın sevdiği renkler). Oklar oyuncunun oynadığı takımı (`playsFor`), taraftarın tuttuğu takımı (`favTeam`) ve favori oyuncusunu (`fav. player`) gösterir (ekrandan, 02:20:00). Bir taraftarın tuttuğu takım görünmüyorsa bu ilişki o taraftar için kısmidir.
- **DTD ile valid XML.** Kitapçı DTD'si şunu söyler: kökte `Bookstore` olmalı, altında `Book` ya da `Magazine` elemanlarından sıfır ya da daha çok bulunabilir. `(book, magazine*)` yazılsaydı tam bir `book` ve ardından sıfır ya da daha çok `magazine` gerekirdi. `book` altında `title` ve `authors` zorunlu, `remark` isteğe bağlıdır (`?`). `authors` altında en az bir `author` olmalıdır (`+`). `author` altında `firstname` ve `lastname` alt elemanları vardır; bunlar nitelik olarak da tasarlanabilirdi. Birinci örnekte `Book` için `ISBN` ve `Price` (`CDATA`, zorunlu) ile `Edition` (`CDATA #IMPLIED`, isteğe bağlı) nitelikleri tanımlanır; `Magazine`'in `Month` ve `Year` nitelikleri zorunludur. Kitap türü gibi bir nitelik `|` ile ayrılmış bir değer listesiyle (enumeration) tanımlanabilir. İkinci örnekte `Author` köke taşınır ve `Ident` adlı bir `ID` niteliği alır; `Book`'un `ISBN`'i `ID` olur. `Book`'un `Authors` niteliği `IDREFS` tipindedir ve kitabın yazarlarını kimlikleriyle gösterir (`HG`, `JU`, `JW`). İki örnek de lxml ile denetlendi: iki doküman da kendi DTD'sine göre validdir; birinci DTD'de kural `(Book, Magazine*)` yapılırsa iki kitaplı doküman geçersiz olur. Referanslar tipsiz olduğu için bir `IDREF`, aynı kimliği taşıyan ilgisiz bir elemana (hocanın örneğinde bir "araba" elemanına) da işaret edebilir; bu yüzden DTD gevşek bir gramerdir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
