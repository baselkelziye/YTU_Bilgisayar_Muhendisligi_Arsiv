# Ders 2 Çalışma Özeti

## Genel Konular

- Java platformu ve sürümleri
  - Java SE (Standard Edition) dersin temelidir. Dört programlama metodolojisini destekler: prosedürel, nesneye yönelik, jenerik ve fonksiyonel programlama (ekrandan, 00:15:00).
  - Java EE (Enterprise Edition), SE'ye ek olarak büyük ölçekli projelerde sık kullanılan kütüphaneleri (ör. veri tabanı bağlantısı) çerçevenin içinde sunar.
  - Java ME (Micro Edition), gömülü sistemler, IoT ve eski mobil telefonlar gibi düşük donanım kapasiteli cihazlar için tasarlanmıştır.
- Nesneye yönelik programlamanın (NYP) temel kavramları (ekrandan, 00:35:00)
  - Niye NYP: nesneler ve yazılan kod tekrar kullanılabilir (reusability); daha az eforla aynı iş yapılır.
  - Sınıf (class): üye alanları (attribute) ve metotları olan, karmaşık bir veri tipi tanımı gibi düşünülen kalıp. Örnek: cep telefonu sınıfının marka, model, ekran boyutu gibi özellikleri ve arama yapma, SMS gönderme gibi metotları vardır.
  - Nesne (object) ve örnek (instance): sınıftan üretilen somut varlık. `int a;` tanımında `int` sınıfa, `a` nesneye benzetilir.
  - Metot: sınıfın içinde tanımlanır, nesneler tarafından çağrılır (insan sınıfında "yürü" metodu).
  - Üye alan (attribute, behavior): sınıfı o sınıf yapan özellikler; çoğunlukla ilkel tiplerle (yaş için `int`), bazen bileşik tiplerle (doğum tarihi için `Date`, ad için `String`) tutulur.
  - Kapsülleme (encapsulation): sınıfın bazı alan ve metotları dışarıdan gizlenebilir; kullanan, nasıl çalıştığını bilmeden metodu kullanabilir.
  - Kalıtım (inheritance): elektronik cihaz → cep telefonu, bilgisayar, akıllı saat; personel → akademik personel, idari personel. Türetilen sınıftan yeniden türetme yapılabilir.
  - Arayüzler ve soyut sınıflar: metodun prototipi üst sınıfta, gövdesi alt sınıflarda tanımlanır.
  - UML (Unified Modeling Language): akış diyagramının NYP karşılığı; program yazılmadan önce sınıflar, alanlar ve ilişkiler UML ile tasarlanır.
  - JRE ve JDK: Java programı çalıştırmak için JRE, Java programı geliştirmek (derlemek) için JDK gerekir.
- Java çalışma ortamı (ekrandan, 01:00:00)
  - Kaynak kod (`.java`) → derleyici (`javac.exe`) → derlenmiş kod (`.class`) → bağlama → çalıştırılabilir kod → işletim sistemi → çalıştırma.
  - Derleme JDK ile, çalıştırma JRE içindeki Java Sanal Makinesi (JVM) ile yapılır. Java hem derlenen hem yorumlanan bir dildir.
- UML gösterimi
  - Sınıf: dikdörtgen içinde büyük harfle başlayan ad (`Car`). Nesne: altı çizili, küçük harfle başlayan ad, iki noktadan sonra sınıf adı (`kitt : Car`) (ekrandan, 01:05:00).
  - Sıralama (sequence/interaction) diyagramı: dikey dikdörtgenler nesnelerin yaşam süresidir; düz ok metot çağrısı (`getPlate()`), kesikli ok dönüş değeridir (`plate`).
  - Paket: klasör gibidir; `package1` içinde `ClassA`, `ClassB` ve `package2`, `package2` içinde `ClassC` vardır (ekrandan, 01:10:00).
  - Görünürlük kuralları: `+` public, `-` private, `#` protected, `~` package (ekrandan, 01:10:00).
  - Sınıf kutusu üç bölmedir: ad, alanlar, metotlar. `Car` örneği: `- plate : String`, `+ getPlate() : String`, `+ setPlate( String )` (ekrandan, 01:15:00).
- Üyelerin özel durumları: `static` ve `final` (ekrandan, 01:20:00)
- Kurucular (constructor), aşırı yükleme (overloading) ve sonlandırıcılar (finalizer) (ekrandan, 01:25:00)
- İlkel tipler ve sarmalayıcı (wrapper) sınıflar, `String` metotları, `Math` ve `java.util.Random` sınıfları (ekrandan, 01:35:00)

## Hocanın Özellikle Vurguladığı Kısımlar

- NYP kavramlarının iyi oturması gerekir
  - Java'da NYP yapısını hiç kullanmadan, prosedürel biçimde de kod yazılabilir. Asıl hedef, dilden bağımsız NYP kavramlarını öğrenmektir; kavramlar bütün NYP dilleri için geçerlidir.
- Sınıf ile nesne arasındaki fark
  - Sınıf bir kavram ya da tanımdır (insan), nesne o sınıftan üretilmiş belirli bir varlıktır (belirli bir kişi). Bir sınıftan N tane nesne üretilebilir.
- İsimlendirme teamülleri
  - Sınıf adları büyük harfle başlar, her yeni kelimenin ilk harfi büyüktür (`TuketiciElektronigi`). Alan ve metot adları küçük harfle başlar, sonraki kelimeler büyük harfle başlar (`aPrivateField`). Java bunu zorunlu tutmaz, ama okunabilirlik için uyulması beklenir.
- `static` ile `final` karıştırılmamalı
  - `static`: alan ya da metot nesneye değil sınıfa aittir; nesne üretmeden sınıf adıyla erişilir, değer bütün nesnelerde ortaktır.
  - `final`: değişkende sabit oluşturur, sınıfta kalıtımı engeller, metotta geçersiz kılmayı (overriding) engeller.
- Görünürlüğün UML'de değişken adından değil, öndeki sembolden anlaşılacağı
- JRE'nin güncel sürümünün kurulması
  - Yeni sürümler geriye uyumludur; bir özellik kaldırılacaksa bu birçok sürüm önceden duyurulur.

## Kısa Tekrar Notları

- Java SE: prosedürel, nesneye yönelik, jenerik, fonksiyonel programlama desteği. EE: kurumsal kütüphaneler. ME: küçük cihazlar.
- Sınıf = alanlar + metotlar. Nesne = sınıfın bir örneği (instance).
- NYP'nin temel kazancı: yeniden kullanılabilirlik.
- Kapsülleme = gizleme; kalıtım = üst sınıfın özelliklerini alt sınıfa aktarma; arayüz/soyut sınıf = gövdesi alt sınıfta yazılan metot prototipleri.
- JRE çalıştırır, JDK geliştirir (derler). `.java` → `javac` → `.class` → JVM.
- UML: `Car` sınıf, `kitt : Car` (altı çizili) nesne; `+` public, `-` private, `#` protected, `~` package.
- Sınıf kutusu: ad / alanlar (`ad : Tip`) / metotlar (`ad(parametre : Tip) : DönüşTipi`). Dönüş tipi yazılmamışsa metot bir şey döndürmez.
- Kurucu: sınıfla aynı adlı metot, `new` ile çağrılır; parametreleri farklı birden çok kurucu olabilir (overloading).
- Overloading: aynı ad, farklı parametre listesi. Overriding: alt sınıfta aynı metodu farklı çalıştırma.
- Java'da bellek yönetimi sanal makinededir; sonlandırıcıyla (`finalize()`) pek uğraşılmaz.
- `int` ilkel tip, `Integer` sarmalayıcı sınıf (`java.lang`). `String` ilkel değil, bir sınıftır.
- `Random`: `nextBoolean()`, `nextDouble()` ve `nextFloat()` [0.0, 1.0), `nextInt(bound)` [0, bound).

## Detaylı Açıklamalar

Java'nın üç sürümü vardır. Dersin kapsamı Standard Edition'dır. SE dört programlama metodolojisini destekler: C ve Pascal'daki gibi prosedürel programlama, dersin odağı olan nesneye yönelik programlama, parametrik yapılarla ön tanımlı algoritmaların kullanıldığı jenerik programlama ve Scala gibi dillerdeki fonksiyonel programlama. Enterprise Edition, büyük şirketlerin sıkça kullandığı kütüphaneleri (veri tabanı bağlantısı gibi) sanki çerçevenin kendi kütüphanesiymiş gibi sunar. Micro Edition ise düşük donanım kapasiteli işlem birimleri için tasarlanmıştır.

NYP'de her şey sınıflardan oluşur. Sınıf, kendi alanları ve metotları olan, C'de `typedef` ya da `struct` ile tanımlanan bir veri tipine benzeyen ama ondan daha kapsamlı bir tanımdır. Bu tanımdan nesneler (örnekler) üretilir. Hocanın benzetmesiyle, `int a;` yazıldığında `int` sınıfın, `a` ise nesnenin karşılığıdır. İnsan sınıfının gözü, eli, ayağı (alanlar) ve yürüme, görme, duyma gibi işlevleri (metotlar) vardır; belirli bir kişi bu sınıftan üretildiği anda bir nesne olur. "Yürü" metodunun nasıl çalıştığı insan sınıfının içinde yazılır, ama metot o kişiye "yürü" komutu verilerek, yani nesne üzerinden çağrılır. Alanlar genellikle ilkel tiplerle tutulur: yaş için `int yas`, doğum tarihi için bileşik bir tip olan `Date`, ad için `String`.

Kapsüllemede sınıfın bazı alan ve metotları diğer sınıflardan saklanabilir. Saklamak zorunlu değildir, ama saklandığında da bir metot, nasıl çalıştığı bilinmeden kullanılabilir. Kalıtımda ortak özellikler üst sınıfta toplanır. Elektronik cihaz sınıfının ağırlık, çalışma voltajı, kimlik gibi alanları vardır; cep telefonu bunları devralır ve arama yapma, SMS gönderme gibi ek özellikler ekler. Üniversite örneğinde personel sınıfı kimlik numarası, ad, soyad, doğum tarihi gibi alanları tutar. Akademik personel bunlara yayın sayısı, verdiği dersler, mezun ettiği öğrenci sayısı gibi alanları ekler. İdari personel ise çalışma yılı ve görev türü gibi alanları ekler. İdari personelden de sekreter, güvenlik görevlisi gibi yeni sınıflar türetilebilir. Arayüz ve soyut sınıflarda üst sınıf yalnız prototipi verir: insan arayüzünde "yürü" metodu vardır, ama nasıl yürüneceği alt sınıflarda tanımlanır.

UML, algoritma tasarımındaki akış diyagramının NYP'deki karşılığıdır. Bir NYP programı yazılmadan önce sınıflar, alanlar ve sınıflar arası ilişkiler UML ile tasarlanır. Bir dikdörtgende büyük harfle başlayan ad sınıftır (`Car`). Altı çizili, küçük harfle başlayan ve iki noktadan sonra sınıf adı gelen gösterim nesnedir (`kitt : Car`). Sınıfı bilinmeyen nesne yalnız altı çizili adla gösterilebilir (`client`). Sıralama diyagramında `client` nesnesi `kitt` nesnesine `getPlate()` mesajını gönderir, `kitt` de kesikli okla `plate` değerini döndürür (ekrandan, 01:05:00). Dikey dikdörtgenler nesnenin yaşam süresini, yani bellekte yer kapladığı aralığı gösterir. Paketler klasör gibidir. İç içe pakete erişirken adlar noktayla birleştirilir (`package1.package2`).

Sınıf kutusu ad, alanlar ve metotlar olmak üzere üç bölmeden oluşur (ekrandan, 01:15:00):

```text
ClassName
-------------------------------------------------------------
- aPrivateField : TypeOfField
-------------------------------------------------------------
+ aPublicVoidMethod( )
+ aPublicMethod( ) : ReturnType
+ aMethodWithOneParameter( param1 : Param1Type )
+ manyParameteredMethod( param1 : P1Type, param2 : P2Type )
```

```text
Car
--------------------------
- plate : String
--------------------------
+ getPlate( ) : String
+ setPlate( String )
```

Dönüş tipi yalnız iki noktadan sonra yazılır. Yazılmamışsa metot bir şey döndürmez (`void`). Parametre `ad : Tip` biçiminde ya da C'deki prototipte olduğu gibi yalnız tipiyle yazılabilir.

`static` alanlar sınıfa aittir. Nesne üretmeden sınıf adıyla erişilebilir ve değerleri bütün nesnelerde ortaktır. Hocanın örneğinde aynı üniversitedeki bütün öğrencilerin "okuduğu üniversite" alanı aynıdır, bu yüzden `static` tanımlanabilir. `final` ise üç yerde kullanılır: değişkende sabit oluşturur, sınıfta kalıtımı engeller, metotta alt sınıfın o metodu geçersiz kılmasını (override) engeller (ekrandan, 01:20:00).

Kurucu (constructor), sınıfla aynı adı taşıyan ve `new` ile çağrılan metottur. Nesnenin yaşamı kurucu ile başlar. Bir sınıfın parametre sayısı, sırası ya da tipi farklı birden çok kurucusu olabilir; buna aşırı yükleme (overloading) denir. Bellek yönetimi programcıya bırakılan dillerde (C++'ta yıkıcı) sonlandırıcı sık kullanılır. Java'da bellek yönetimi sanal makineye bırakıldığı için `object.finalize()` ile pek uğraşılmaz (ekrandan, 01:25:00). Derste anlatılan `Car` örneğinde `- plate : String` alanı, plakayı parametre alan `Car` kurucusu, `getPlate()`, `setPlate()`, bir şey almayan ve döndürmeyen `introduceSelf()` ve `String` dizisi parametre alan `main` metodu vardır. `main` içinde `new` ile bir araba oluşturulur, `introduceSelf()` çağrılır, o da kendi `getPlate()` metodunu çağırarak plakayı öğrenir ve büyük olasılıkla ekrana yazar.
<!-- BELİRSİZ: Car sınıfının kurucu ve introduceSelf içeren UML/sıralama diyagramı karelerde yok; yapı altyazıdaki anlatımdan aktarıldı. -->

Java, C'deki ilkel tipleri (`int`, `float`, `double`, `char` vb.) destekler. Her ilkel tipin bir sarmalayıcı sınıfı vardır (`int` için `Integer`). Bu sınıflar `java.lang` paketindedir ve karşılaştırma, `parseInt` ile metni tamsayıya çevirme, `toString` ile metne çevirme gibi metotlar sunar. `String` ilkel bir tip değil, bir sınıftır. `length`, `compareTo` (tamsayı döndürür), `equals` ve `equalsIgnoreCase` (mantıksal değer döndürür), `contains`, büyük/küçük harfe çevirme gibi metotları vardır. `Math` sınıfında rastgele sayı, mutlak değer, maksimum, minimum, aşağı/yukarı/en yakına yuvarlama ve karekök metotları vardır. `java.util.Random` sınıfının slayttaki metotları (ekrandan, 01:35:00):

| Metot | Slayttaki dönüş aralığı |
|---|---|
| `public boolean nextBoolean()` | [false, true] |
| `public double nextDouble()` | [0.0, 1.0) |
| `public float nextFloat()` | [0.0, 1.0) |
| `public int nextInt()` | ($-2^{32}$, $2^{32}$) |
| `public int nextInt(int bound)` | [0, bound) |
| `public long nextLong()` | [0, $2^{48}$) |

- Ders sonrası not: Slayttaki üslü sayılar karede `232` ve `248` diye görünüyor; kastedilen $2^{32}$ ve $2^{48}$'dir. `nextInt()` aslında bütün `int` değerlerini, yani $[-2^{31}, 2^{31}-1]$ aralığını üretir. `nextLong()` da negatif değerler dahil `long` değerleri üretir; 48 bitlik tohum yüzünden bütün `long` değerlerine ulaşamaz, ama aralığı [0, $2^{48}$) değildir.
- Ders sonrası not: Hoca soru-cevapta "C kodunu Java'ya yapıştırırsanız çalışır" dedi. Java'nın sözdizimi C'ye benzer, ama işaretçiler, `struct`, sınıf dışındaki fonksiyonlar ve `#include` Java'da yoktur; C kodu genelde değiştirilmeden Java'da derlenmez.
- Ders sonrası not: Slayttaki bağlama (linker) adımı genel derleme sürecini gösterir. Java'da ayrı bir bağlayıcı ve çalıştırılabilir dosya üretilmez; `.class` dosyaları JVM tarafından çalışma anında yüklenip yorumlanır ya da anında derlenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
