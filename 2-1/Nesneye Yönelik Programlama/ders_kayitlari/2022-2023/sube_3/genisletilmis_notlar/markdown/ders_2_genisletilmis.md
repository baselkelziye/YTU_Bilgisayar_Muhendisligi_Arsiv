# Ders 2 Genişletilmiş Notu: Java'ya Giriş, NYP Kavramları ve UML Gösterimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yaklaşımı: Dil Değil Kavram
- 2. Java Platformu ve Sürümleri
- 3. Nesneye Yönelik Programlamanın Temel Kavramları
- 4. JRE, JDK ve Geliştirme Ortamı
- 5. Java Çalışma Ortamı: Derleme ve Yorumlama
- 6. UML Gösterimi: Sınıf, Nesne ve Sıralama Diyagramı
- 7. Paketler ve Görünürlük Kuralları
- 8. UML Sınıf Kutusu ve İsimlendirme Teamülleri
- 9. Üyelerin Özel Durumları: static ve final
- 10. Kurucular, Aşırı Yükleme ve Sonlandırıcılar
- 11. İlkel Tipler, Sarmalayıcılar ve Hazır Sınıflar
- Örnek Sorular

## 1. Dersin Yaklaşımı: Dil Değil Kavram

Dersin programlama dili Java'dır. Bütün uygulamalar, laboratuvarlar ve derste yazılacak kodlar Java ile yapılır. Buna rağmen ders "Java dersi" olarak düşünülmemelidir. Anlatılan kavramlar (sınıf, nesne, kapsülleme, kalıtım, arayüz vb.) bütün nesneye yönelik programlama (NYP) dilleri için ortaktır. Hocanın beklentisi, hangi NYP dili kullanılırsa kullanılsın öğrencinin bu kavramlarla çalışabilmesidir.

Hoca, eski eğitim planında bu konunun iki ayrı derse bölündüğünü anlattı: önce kavramlar, sonra programlama. Yeni müfredatta iki ders birleştiği için kavramların tanımları zaman zaman ayrıca anlatılır. Java'nın yapısı, öğrencilerin şimdiye kadar gördüğü C ve Assembly gibi dillerden farklıdır.

Hoca, C'de birkaç dönem çalışıp kendini rahat hisseden öğrencilerin Java'yı başta gereksiz ve zor bulabileceğini söyledi. Ona göre NYP dilleri, mezuniyetten sonra iş hayatında en çok kullanılacak diller arasındadır.

## 2. Java Platformu ve Sürümleri

Slaytta Java'nın üç sürümü listelenir (ekrandan, 00:15:00):

```text
JAVA
  JAVA SE
    Programlama Metodolojisi Desteği
      Procedural programming
      Object-oriented programming
      Generic programming
      Functional programming
  JAVA EE
  JAVA ME
```

### 2.1 Java SE (Standard Edition)

Ders kapsamında genellikle Standard Edition'ın sunduğu özellikler kullanılır. SE dört metodolojiyi destekler:

- Prosedürel programlama: C ve Pascal gibi dillerdeki yaklaşım. Java'da bu biçimde de kod yazılabilir.
- Nesneye yönelik programlama: dersin asıl odağı.
- Jenerik programlama: parametrik yapılar üzerinden ön tanımlı algoritmaların gerçekleştirildiği yapılar. Derste ilerleyen haftalarda görülecek.
- Fonksiyonel programlama: Scala ve kısmen Python gibi dillerdeki yaklaşım. Java'nın bu tarzda çalışabilen özellikleri de vardır.

### 2.2 Java EE (Enterprise Edition)

Standard Edition'a ek olarak, büyük şirketlerin sıkça kullandığı ikinci ve üçüncü taraf kütüphaneleri, sanki birinci taraf kütüphaneymiş gibi çerçevenin içinde sunar. Örneğin veri tabanı bağlantısı gibi işlemleri hızlıca yapmayı sağlayan arayüzler ve kütüphaneler içerir. Kapsamlı ve büyük projelerde tercih edilir.

### 2.3 Java ME (Micro Edition)

Gömülü sistemler, IoT ve eski mobil telefon platformları gibi daha küçük donanım kapasitesine sahip işlem birimlerinde çalışmak üzere tasarlanmıştır. Daha hafif bir çalışma ortamı kullanır.

Ders için Standard Edition yeterlidir. Java açık kaynaklı olduğu için bütün sürümlere erişmek mümkündür.

## 3. Nesneye Yönelik Programlamanın Temel Kavramları

Slayttaki kavram listesi (ekrandan, 00:35:00):

- Niye NYP? Nesneler tekrar kullanılabilir.
- Sınıf (Class)
- Nesne (Object)
- Metot (Method)
- Üye Alan (Attribute - Behaviors)
- Instance
- Encapsulation
- Kalıtım (Inheritance)
- Arayüzler (Interfaces)
- The UML (Unified Modeling Language)
- JRE
- JDK

### 3.1 Sınıf (Class)

NYP dillerinde her şey sınıflardan oluşur ve nesneler sınıflardan üretilir. Sınıf, içinde üye alanları (attribute) ve metotları olan bir yapıdır.

Hocanın ilk örneği cep telefonu sınıfıdır. Cep telefonunun bataryası, ekran boyutu, markası, modeli gibi birçok özelliği vardır. Ayrıca gerçekleştirebildiği işlevler vardır: birini arama (numarayı girip tuşa basınca bağlantı kurulur), internette gezinme (telefon akıllıysa), SMS gönderme. NYP tarafında bu işlevlere metot denir.

Sınıf bir tanımdır. Hoca bunu karmaşık bir veri tipi tanımına benzetti: `int` ya da `char` gibi basit bir tip değil, C'de `typedef` ile ya da yapı (struct) olarak tanımlanan daha kapsamlı bir tip gibi düşünülmelidir.

### 3.2 Nesne (Object) ve Örnek (Instance)

Sınıf tanımlandıktan sonra, onun özelliklerini taşıyan örnekler (instance) üretilir. Hocanın benzetmesi şudur: `int a;` yazıldığında `a` adında bir değişken üretilir ve tipi `int` olur. Burada `int` kavramı sınıfa, `a` ise örneğe karşılık gelir. Bu örneklere nesne (object) denir.

Belirli bir telefon, kendine ait kimlik numarası ve özellikleriyle bir nesnedir, ama telefon sınıfından üretilmiştir. Her telefonun farklı bir kimliği vardır; aynı fonksiyonları aynı şekilde kullanabilirler. Bir sınıftan N tane nesne üretilebilir.

İkinci örnek insan sınıfıdır. "İnsan" denince gözü, kulağı, elleri, ayakları olan, yürüyebilen, görebilen, duyabilen bir varlık akla gelir. Bunlar sınıfın özellikleri ve fonksiyonlarıdır. Belirli bir kişi bu sınıftan üretildiği anda bir nesne olur. Sınıf ile nesne arasındaki fark böyle ayırt edilmelidir.

### 3.3 Metot

Metot sınıfın içinde tanımlanır ve sınıfın hangi işlevleri yerine getirebileceğini belirler. İnsan sınıfı için "yürümek" ve "araba sürmek" birer metottur. Nasıl yüründüğü metodun kodunda yazılır. Metodun tanımı sınıftadır, ama metot nesneler tarafından kullanılır: belirli bir kişiyi yürütmek için o nesneye "yürü" komutu verilir, yani yürü metodu o nesne üzerinden çalıştırılır.

### 3.4 Üye Alan (Attribute)

Türkçede "üye alan" denir; farklı kaynaklarda attribute ya da behavior olarak geçer. Bir sınıfı o sınıf yapan özellikleri barındırır: insanın eli, beş parmağı, gözü, ayakları gibi. Üye alanlar genellikle ilkel tiplerle tanımlanır. Yaş bilgisi tutulacaksa `int` tipinde `yas` adlı bir alan tanımlanır; burada tip `int`, ad `yas` olur. Doğum tarihi için daha bileşik bir veri tipi olan `Date` kullanılabilir. Ad gibi metinler `String` ile tutulur.

### 3.5 Neden NYP?

Hocanın verdiği temel cevap yeniden kullanılabilirliktir (reusability). Yazılan bir kod tekrar tekrar kullanılabilir; böylece aynı iş daha az eforla yapılır. Hoca bu sorunun cevabına konular ilerledikçe dönüleceğini, NYP'nin başka alanlarda da faydaları olduğunu söyledi.

### 3.6 Kapsülleme (Encapsulation)

Bir sınıfın metotlarının ya da alanlarının bazıları diğer sınıflardan saklanabilir. Saklamak zorunlu değildir. Saklandığında, kullanan taraf o metotların nasıl çalıştığını bilmeden de onları kullanabilir. Buna kapsülleme denir ve bütün NYP dilleri bunu destekler. Nasıl yapıldığı ilerleyen derslerde gösterilecek.

### 3.7 Kalıtım (Inheritance)

Bazı sınıflar başka sınıfların özelliklerini barındırabilir. Hocanın örneği elektronik cihaz sınıfıdır. Bütün elektronik cihazların ortak özellikleri olabilir: ağırlık, çalıştığı voltaj, kimlik numarası gibi. Ortak metotları da olabilir. Bu ortak özellikleri taşıyan yeni cihazlar kalıtımla üretilir:

- Cep telefonu bir elektronik cihazdır; elektronik cihazın bütün özelliklerine ek olarak arama yapabilir, SMS gönderebilir.
- Bilgisayar da bir elektronik cihazdır, ama içine SIM kart takılıp arama yapılamaz; farklı özellikleri vardır.
- Akıllı saat, akıllı televizyon, kulaklık, oyun konsolu da birer elektronik cihazdır.

Ana sınıftan ayrışan özellikler, kalıtımla türetilen yeni sınıflara yerleştirilir.

İkinci örnek üniversitedeki personeldir. Personel (çalışan) sınıfı kimlik numarası, ad, soyad, doğum tarihi gibi bütün çalışanlarda ortak bilgileri tutar. Bu sınıftan iki dal ayrılır:

- Akademik personel: yaptığı yayın sayısı, verdiği dersler, mezun ettiği öğrenci sayısı gibi ek bilgiler.
- İdari personel: kaç yıldır çalıştığı, görevi (sekreter, güvenlik görevlisi vb.) gibi ek bilgiler.

Akademik personelin özellikleri tanımlanırken yaş ya da doğum tarihi yeniden tanımlanmaz, çünkü bu bilgiler zaten personel sınıfında vardır. İdari personelden de sekreter, daire başkanı, güvenlik personeli, temizlik personeli gibi sınıflar; akademik personelden de unvana göre sınıflar türetilebilir. Yani kalıtımla üretilen bir sınıftan yeniden kalıtımla başka bir sınıf üretilebilir.

```text
Personel
  AkademikPersonel
    (unvana göre alt sınıflar)
  IdariPersonel
    Sekreter
    DaireBaskani
    GuvenlikPersoneli
    TemizlikPersoneli
```

### 3.8 Arayüzler ve Soyut Sınıflar

Arayüz (interface) ve soyut sınıflarda (abstract class), metotları sonradan tanımlanmak üzere kalıtımla türetilebilecek üst sınıflar oluşturulur. Üst sınıfta yalnız prototip verilir; gerekli tanımlar alt sınıflarda yapılır. Hocanın örneğinde insan bir arayüzdür ve "yürü" metodu vardır, ama nasıl yürüneceği üst sınıfta değil alt sınıfta tanımlanır. Akademik personel bir şekilde, sekreter başka bir şekilde yürüyebilir. Hoca, bu örneğin yalnız kavramı canlandırmak için verildiğini vurguladı. Ayrıntılar ilgili haftada anlatılacak.

### 3.9 UML

Algoritma tasarlarken akış diyagramı (flow chart) çizilir ve verinin nereden nereye aktığı ve sonucun nasıl oluşacağı tasarlanır. NYP'de bunun karşılığı UML'dir (Unified Modeling Language). Bir NYP programı yazılmadan önce programın sınıfları, üye alanları ve sınıfların birbiriyle ilişkileri UML ile tanımlanır. Bütün tasarım bittikten sonra kod yazılmaya başlanır.

## 4. JRE, JDK ve Geliştirme Ortamı

### 4.1 Java Runtime Environment (JRE)

JRE kurulu olmadan bir bilgisayarda Java çalıştırılamaz. Bu, programlama yapmayan kullanıcı için de geçerlidir: Java ile geliştirilmiş herhangi bir uygulamayı kullanmak için bilgisayarda JRE yüklü olmalıdır. Micro Edition gibi sürümlerde daha hafif çalışma ortamları da vardır.

JRE sürekli güncellenen bir sürüm sistemine sahiptir. Hoca, öğrencilerden bilgisayarlarındaki JRE sürümünü kontrol edip en güncel sürümü kullanmalarını istedi. Gerekçesi geriye uyumluluktur: yeni çıkan sürüm, kendinden önceki sürümlerin özelliklerini de destekler. Desteklenmeyecek bir özellik olacaksa bu, birçok sürüm önceden duyurulur.

### 4.2 Java Development Kit (JDK)

JDK, Java programı geliştirmek için gereklidir. Bilgisayar mühendisleri olarak ders kapsamında Java programı yazılacağı için JDK kurulmalıdır. Hoca, önce JRE'nin, sonra JDK'nın kurulmasını tavsiye etti; bilgisayarda JRE yoksa JDK kurulumu bunu ayrıca isteyebilir. Bazı IDE'ler kurulurken JDK ve hatta JRE'yi kendileri de yükler.

> **Ek bilgi (derste anlatılmadı):** Güncel Java sürümlerinde (büyük olasılıkla Java 11'den itibaren) ayrı bir JRE paketi dağıtılmaz; JDK, programı çalıştırmak için gereken bileşenleri de içerir. Bu yüzden geliştirme yapacak biri için yalnız güncel bir JDK kurmak genellikle yeterlidir.

### 4.3 IDE Seçimi

Java'yı destekleyen çok sayıda IDE vardır; kullanımı rahat gelen herhangi biri seçilebilir. Hoca derste büyük oranda Eclipse ve NetBeans kullanacağını söyledi. Java platformdan bağımsız olduğu için Linux, Mac ve Windows'ta, JRE ve JDK kurulu olması koşuluyla, farklı IDE'lerde çalışılabilir.

## 5. Java Çalışma Ortamı: Derleme ve Yorumlama

Slayttaki "Java Execution Environment" şeması (ekrandan, 01:00:00):

```text
Source Code --(Compiler / Compilation)--> Compiled Code --(Linker / Linking)--> Executable Code --(OS)--> Execution
   .java              javac.exe                .class
                                                 |                                                      ^
                                                 +------------- Interpretion / Interpreter -------------+
```

### 5.1 Kaynak koddan çalıştırılabilir koda

Java kaynak kodu genellikle `.java` uzantılı bir dosyaya yazılır. Bu dosya Java derleyicisinden (`javac`) geçirilir. IDE'de "Compile and Run" düğmesine basıldığında bütün bu adımlar arka planda otomatik yapılır; program hata yoksa doğrudan çalışır. Daha basit editörlerde yazan biri bu adımları komut satırından kendisi yapmak zorundadır.

Derleme sonucunda `.class` uzantılı derlenmiş kod ortaya çıkar. Bu dosya açıldığında Java kodu görülmez; bir çeşit nesne kodudur. Nesne kodundan Java koduna geri dönüş bazen yapılabilir, ama şifrelenmiş ya da gizlenmiş bilgiler nedeniyle her zaman mümkün olmayabilir. `.class` dosyasının üzerine tıklayınca çalışmaz. Slayttaki akışta bu kod bağlayıcıdan (linker) geçirilir; birden fazla nesne dosyası tek bir çalıştırılabilir programda birleştirilir. Son olarak işletim sistemi programı ya başarıyla ya da çalışma zamanı hatasıyla çalıştırır veya sonlandırır.

> **Ders sonrası not:** Slayttaki bağlayıcı adımı genel derleme sürecini gösterir. Java'da C'deki gibi ayrı bir bağlayıcı ve işletim sisteminin doğrudan çalıştırdığı bir dosya üretilmez. `.class` dosyaları (bytecode) çalışma anında JVM'in sınıf yükleyicisiyle yüklenir, sınıflar arası bağlantılar da bu sırada kurulur.

### 5.2 Java derlenen mi, yorumlanan mı?

Derlenen diller ve yorumlanan diller ayrımı bilinir. Java için bazı kaynaklar "derlenir", bazıları "yorumlanır", bazıları da "ikisi de" der. Hocanın açıklaması şudur:

- Kaynak koddan derlenmiş kod üretme aşaması derlemedir. Bu aşama JDK gerektirir. Derleme hatalarını görmek, düzeltmek ve yeniden derlemek isteyen biri, yani geliştirme yapan biri JDK'ya sahip olmalıdır.
- Derlenmiş koddan, Java Sanal Makinesi'nin yönetiminde çalışmaya kadar giden aşama yorumlamadır. Bu aşama JRE ile yapılır.

### 5.3 Java Sanal Makinesi (JVM)

JRE'nin içinde Java Virtual Machine bulunur. JVM, Java programının bütün akışını kontrol eder. Kullanılmayan değişkenleri temizler (çöp toplayıcı) ve sınıflar arasındaki bağlantıları kurar. Görevleri ilerleyen derslerde ayrıntılı anlatılacak.

## 6. UML Gösterimi: Sınıf, Nesne ve Sıralama Diyagramı

UML'de etkileşim (interaction) ve sıralama (sequence) diyagramları gibi farklı diyagram türleri vardır. Bu derste, ilk saatte anlatılan NYP kavramlarının nasıl sembolize edildiği gösterildi.

### 6.1 Sınıf ve nesne

Slaytta üç gösterim vardır (ekrandan, 01:05:00):

| Gösterim | Anlamı |
|---|---|
| `Car` (dikdörtgen içinde) | Sınıf (Class) |
| `kitt : Car` (altı çizili) | Nesne (Object) |
| `client` (altı çizili) | Sınıfı belirtilmemiş nesne |

Rengi ne olursa olsun, bir dikdörtgenin içinde büyük harfle başlayan bir ad görülüyorsa bu bir sınıftır. Benzer bir dikdörtgende iki noktayla ayrılmış, sağda büyük harfle başlayan, solda küçük harfle başlayan bir ad varsa bu bir nesnedir; sağdaki ad sınıfın adıdır. `kitt : Car`, `Car` (araba) sınıfından üretilmiş `kitt` adlı nesnedir. İnsan sınıfı olsaydı, insandan üretilmiş bir kişi olurdu.

Altı çizili olması da nesne olduğunu gösterir. Nesnenin sınıfı her zaman belirtilmeyebilir: `client` nesnesinin sınıfı bilinmiyor. Hoca, bazı nesnelerin sınıfını bilmeden de işlem yapılabileceğini, bunun ileride görüleceğini söyledi. Küçük harfle yazılmış ve altı çizilmişse nesne, büyük harfle yazılmışsa sınıftır.

### 6.2 Sıralama diyagramı

Slayttaki sıralama diyagramında iki nesne vardır: `client` ve `kitt : Car`. `client` nesnesinden `kitt` nesnesine düz bir ok `getPlate()` mesajını taşır; `kitt` nesnesinden `client` nesnesine kesikli bir ok `plate` değerini döndürür (ekrandan, 01:05:00).

Uzunlamasına dikdörtgenler nesnelerin yaşam döngüsünü gösterir. Dikdörtgen başladığı anda nesne oluşturulmuştur, yani bellekte yer kaplamaya başlamıştır; dikdörtgen bitince yaşamı sona erer.

Diyagram şöyle okunur. `client` nesnesinin yaşamı başlamış ve bir süre sonra `getPlate()` metodunu çağırmıştır. Okun yönü, isteğin `client` nesnesinden `Car` sınıfından üretilmiş `kitt` nesnesine gittiğini gösterir. Sorulan soru "senin plakan ne?" sorusudur. Hoca, nesneler arasında sürekli etkileşim olacağını vurguladı: bir nesne diğerine sorular sorar ve ondan cevaplar bekler. Soru geldiği anda `kitt` tarafında bir etkinlik başlar (bunu sanal makine yönetir), gerekli işlemler yapılır ve cevap olarak `plate` döndürülür. Demek ki `getPlate()` metodunun bir dönüş değeri vardır, o da plakadır. Tipler henüz konuşulmadığı için gösterim tipten bağımsızdır. Bu, sıralama diyagramının en basit gösterimidir.

## 7. Paketler ve Görünürlük Kuralları

### 7.1 Paketler

NYP dillerinde sınıflar paketlerin içinde yer alır, paketler de başka paketlerin içinde olabilir. Bu bir dizin ya da klasör sistemi gibi düşünülebilir. Bir proje yazılırken önce bir paket oluşturulur ve sınıflar paketin içine yerleştirilir. Paketin içinde başka paketler ve onların içinde başka sınıflar olabilir.

Slayttaki UML paket gösterimi (ekrandan, 01:10:00):

```text
package1
  ClassA
  ClassB
  package2
    ClassC
```

`package1` adlı paketin içinde `ClassA` ve `ClassB` sınıfları ile `package2` adlı başka bir paket vardır. `package2` paketinin içinde de `ClassC` vardır. `package2` paketine erişmek için `package1` paketinden geçmek gerekir: `package1.package2` gibi, her içeri gidişte bir nokta ve ad eklenir. Yukarı çıkmak için adlar ve aradaki noktalar silinir.

### 7.2 Görünürlük kuralları ve bilgi gizleme

Görünürlük kuralları, sınıfların ya da nesnelerin bilgiyi birbiriyle nasıl paylaşacağını ve nasıl gizleyeceğini belirler. Slayttaki liste (ekrandan, 01:10:00):

| UML sembolü | Görünürlük | Anlamı (derste anlatıldığı gibi) |
|---|---|---|
| `+` | public | Projedeki diğer sınıflar tarafından da erişilip kullanılabilir. |
| `-` | private | Yalnız tanımlandığı sınıfın içinde kullanılabilir. |
| `#` | protected | Bazı yerlere private, bazı yerlere public gibi davranan ara bir erişim düzeyi. |
| `~` | package | Aynı paketteki bütün sınıflar erişebilir. |

Örneğin ortalama hesaplayan ve birçok iş yapan bir sınıf yazılmışsa ve başka bir sınıfın onun alan ve metotlarını kullanması isteniyorsa bunlar public tanımlanır. Bir alan ya da metot yalnız kendi sınıfında kullanılacaksa private işaretlenir. Java kodunda `private` yazılır, UML'de eksi (tire) sembolü kullanılır. Hoca, protected'ın günümüzde çok sık kullanılmadığını söyledi.

> **Ek bilgi (derste anlatılmadı):** Java'da `protected` üyeye aynı paketteki bütün sınıflar ve başka paketlerde olsa bile o sınıftan kalıtımla türetilmiş alt sınıflar erişebilir. Hiçbir erişim belirteci yazılmayan üye ise "package" (paket içi, varsayılan) erişimlidir; UML'deki `~` buna karşılık gelir.

## 8. UML Sınıf Kutusu ve İsimlendirme Teamülleri

### 8.1 Sınıf kutusunun bölmeleri

Önceki slaytta `Car` sınıfı yalnız adıyla gösterilmişti, ama sınıflar genellikle böyle gösterilmez. Kutunun en üstünde sınıfın adı, altında alanlar (attribute), onun altında metotlar yazılır. Slayttaki genel şablon ve `Car` örneği (ekrandan, 01:15:00):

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

Şablonda bir alan vardır: `aPrivateField`. Private olduğu, adından değil, önündeki eksi işaretinden anlaşılır. İki noktadan önceki kısım alanın adı, sonraki kısım tipidir.

Metotlar fonksiyon gibi düşünülebilir: parametre alabilir ya da almayabilir, değer döndürebilir ya da döndürmeyebilir. Şablondaki dört public metot şöyle okunur:

- `aPublicVoidMethod( )`: parametre almaz ve bir şey döndürmez. Bir şey döndürseydi iki noktadan sonra dönüş tipi yazılırdı. Hoca bunu bir fonksiyon prototipine benzetti.
- `aPublicMethod( ) : ReturnType`: parametre almaz, dönüş tipi `ReturnType` olan bir değer döndürür.
- `aMethodWithOneParameter( param1 : Param1Type )`: bir parametre alır (adı ve tipi parantez içinde), bir şey döndürmez.
- `manyParameteredMethod( param1 : P1Type, param2 : P2Type )`: iki parametreli versiyon.

`Car` örneğinde tek alan `plate` (plaka) alanıdır. Eksi işareti olduğu için private'tır, başka bir sınıftan doğrudan erişilemez; tipi `String`'dir. İki public metot vardır. `getPlate()` parametre almaz, `String` tipinde bir değer (plakayı) döndürür. `setPlate( String )` arabanın plakasını kaydetmek, yani alana yazmak için kullanılır: parametre olarak `String` alır, bir şey döndürmez. Parametre `ad : Tip` biçiminde de, yalnız tip olarak da yazılabilir; ikisi de kabul edilir. Hoca bunu C'deki fonksiyon prototiplerine benzetti: orada da parametre için yalnız `int` ya da `int a` yazılabiliyordu.

Hoca `String` için kısaca şunu söyledi: karakter dizisinin özel bir tanım şeklidir.

Hocanın bu bölümde verdiği toplu tanım: alanlara ve metotlara birlikte üyeler (members) denir.

### 8.2 İsimlendirme teamülleri

Hoca, programlama dillerinin sözdizimi hatası vermeyen ama uyulması beklenen teamülleri olduğunu vurguladı. Herkes bu kurallara uyarsa başkasının yazdığı kodu okuyup anlamak çok daha kolay olur.

- Sınıf adı büyük harfle başlar. Ad birden fazla kelimeden oluşuyorsa her yeni kelimenin ilk harfi de büyük yazılır. Örneğin "tüketici elektroniği" sınıfında hem T hem E büyük olur.
- Alan adları küçük harfle başlar, sonraki her kelime büyük harfle başlar (`aPrivateField`).
- Java iki kelime olduğunu anlayıp harfi büyütmez; bunlar yalnız okunabilirlik için konmuş kurallardır.

> **Hocanın vurgusu:** İsimlendirme kurallarına dikkat edin ve bu yapıya yavaş yavaş alışın.

## 9. Üyelerin Özel Durumları: static ve final

Slayttaki başlıklar ve `final` anahtar sözcüğü şeması (ekrandan, 01:20:00):

- Static member fields
- Static member methods
- Final variables, Classes, Methods

```text
Final Keyword
  Variables -> To create Constants
  Classes   -> To prevent Inheritance
  Methods   -> To prevent Method overriding
```

Hoca, `static` ve `final` sözcüklerinin daha önce öğrenilen dillerde de ayrılmış sözcükler olduğunu, ama farklı anlamlarda kullanılabildiğini, burada Java'daki anlamlarına dikkat edilmesi gerektiğini söyledi.

### 9.1 static

`static` anahtar sözcüğü hem alanlar hem metotlar için kullanılabilir. Bir alan `static` ise:

- Sınıftan nesne üretmeden de o alana doğrudan sınıf üzerinden erişilip kullanılabilir.
- Alanın değeri o sınıftan üretilen bütün nesneler için ortaktır.

**Soru:** Bu ne demek?
**Cevap:** Aynı üniversitede okuyan öğrencilerin "okuduğu üniversite" diye bir alanı olsun. Bu değer herkes için aynıdır. Değer herkeste ortaksa alan doğrudan `static` tanımlanabilir. Bu alana bir nesne üzerinden değil, sınıf adı ve alanın adı yazılarak erişilir.

Metotlar için de aynısı geçerlidir: bazı metotlar nesne üretmeden doğrudan sınıf adıyla kullanılabilir ve bütün nesnelerde aynı şekilde çalışır.

### 9.2 final

`final` anahtar sözcüğü değişkenler, sınıflar ve metotlar için kullanılır ve her birinde farklı anlam taşır:

- Değişkenin başında: değeri hiç değiştirilemeyen bir sabit (constant) oluşturur. Bir `final` değişkenin değeri 17 ise program sonlanana kadar 17 kalır.
- Sınıfın başında: o sınıftan kalıtım yapılmasını engeller.
- Metodun başında: o metodun alt sınıflarda geçersiz kılınmasını (overriding) engeller.

Hoca burada aşırı yükleme kavramına da değindi: Assembly'de ya da C'de aynı adla iki farklı prosedür ya da fonksiyon yazılırsa sistemin "kafası karışır", ama NYP dillerinde aynı adla birden fazla metot yazılabilir. Bir metodun alt sınıfta farklı çalışması istenirse buna override denir; bu engellenmek istenirse `final` kullanılır.

> **Hocanın vurgusu:** `static` ile `final` çok karıştırılıyor. Sabit değişken oluşturmak için `static` değil `final` kullanılır. `static`, bir alanın değerinin o sınıftan üretilen bütün nesnelerde ortak olması için kullanılır.

> **Ders sonrası not:** Hoca `final` metodu "bu metodun adıyla farklı işlev yapan bir metot yazılamaz" diye de anlattı. `final` yalnız alt sınıfta aynı imzayla geçersiz kılmayı (override) engeller; aynı adla farklı parametre listesine sahip metotlar (overloading) yine yazılabilir.

## 10. Kurucular, Aşırı Yükleme ve Sonlandırıcılar

Slayttaki başlıklar ve diyagram (ekrandan, 01:25:00):

- Constructor Method
  - Overloading
- Finalizing Method
  - `object.finalize()`

Diyagramda `kitt:Car` nesnesine `new` oku gelir, nesnenin yaşam çubuğu başlar ve sonunda kesikli bir dönüş oku vardır.

### 10.1 Kurucu (constructor)

Hoca, kurucular bilinmeden kod yazılamayacağını söyledi. Kurucu da bir metottur. Bir sınıftan örnek (nesne) oluşturmak için o sınıfın kurucu metodu kullanılmalıdır.

Bir sınıfta çok sayıda metot varsa kurucu şöyle tanınır: sınıfın adıyla aynı ada sahip metot kurucudur. Kurucu genellikle `new` anahtar sözcüğüyle birlikte kullanılır. İnsan sınıfından belirli bir kişiyi üretmek için kullanılan metot, insan sınıfının kurucusudur.

Kurucu çağrılmadan nesnenin ömrü başlamaz. Nesne kullanılmadan önce mutlaka oluşturulmalı ve alanlarının değerleri doğru ayarlanmalıdır.

### 10.2 Aşırı yükleme (overloading)

Aynı adda birden fazla metot olabilir, ama aldıkları parametreler farklıdır. Bir sınıfın örneğin dört farklı kurucusu olabilir: dördünün adı aynıdır (sınıfın adı), ama her biri farklı sırada, farklı sayıda ya da farklı tipte parametre alır. Hoca örneklerin ilerleyen derslerde verileceğini söyledi.

### 10.3 Sonlandırıcı (finalizer)

Java'da "finalizer" (sonlandırıcı) denen yapıya C++'ta yıkıcı (destructor) denir. Nesne kurucuyla başlar, sonlandırıcıyla sona erer. Bellek yönetiminin programcının elinde olduğu dillerde yıkıcılar çok sık kullanılır. Java'da bu iş sanal makineye bırakıldığı için sonlandırıcıyla pek uğraşılmaz.

> **Ek bilgi (derste anlatılmadı):** `Object.finalize()` metodu büyük olasılıkla Java 9'da kullanımdan kaldırılmış (deprecated) olarak işaretlendi, daha sonraki sürümlerde de tamamen kaldırılmak üzere işaretlendi. Kaynakların (dosya, bağlantı vb.) serbest bırakılması için günümüzde `try-with-resources` ve `AutoCloseable` tercih edilir.

### 10.4 Car örneği

Hoca, kendi sınıfını yazıp ondan nesne üretmeyi `Car` örneği üzerinden anlattı. Altyazıdaki anlatıma göre sınıfın yapısı şöyledir:

```text
Car
-------------------------------
- plate : String
-------------------------------
+ Car( plate : String )
+ getPlate( ) : String
+ setPlate( String )
+ introduceSelf( )
+ main( String[] )
```

<!-- BELİRSİZ: Bu sınıf kutusu ve sıralama diyagramı karelerde yok; yapı altyazıdaki anlatımdan kuruldu, slayttaki tam yazım (ör. main'in static gösterimi, parametre adları) doğrulanamadı. -->

- `plate`, `String` tipinde, private tek alandır.
- `Car` adlı metot sınıfla aynı adı taşıdığı için kurucudur; plaka numarasını parametre olarak alır.
- `getPlate()` ve `setPlate()` plakanın değerini okur ve atar.
- `introduceSelf()` ne parametre alır ne değer döndürür. Hoca, bunun büyük olasılıkla komut satırına bir şeyler yazarak arabayı "tanıtacağını" söyledi.
- `main` metodunda program akışı C'deki gibi başlar. Program komut satırından ya da başka uygulamalardan çalıştırılabildiği için `main`, `String` tipinde parametre alır. Alınan değer sonradan başka tiplere (ör. tamsayıya) dönüştürülebilir.

Sıralama diyagramında arabanın yaşam döngüsü şöyle anlatıldı. Diyagramın sol kısmı `Car` sınıfının `main` metodunun içi gibi düşünülmelidir. `new` ile, plakayı alan kurucu çağrılarak bir araba oluşturulur ve nesnenin yaşam bölgesi başlar. Kurucu bir değer döndürmez; dönüş oku yalnız nesnenin oluştuğunu bildirir, üstünde bir mesaj yoktur. Sonra `introduceSelf()` çağrılır. Bu metot kendi yaşam döngüsü üzerinde, nesnenin kendi `getPlate()` metodunu çağırarak plakayı okur. `introduceSelf()` metodunun dönüş değeri yoktur, çünkü büyük olasılıkla ekrana yazar. Dönüş, `getPlate()` çağrısında gerçekleşir.

## 11. İlkel Tipler, Sarmalayıcılar ve Hazır Sınıflar

### 11.1 İlkel tipler ve sarmalayıcılar (wrappers)

Java, alt seviye dillerde görülen ilkel veri tiplerinin aynısını destekler: `float`, `int`, `double`, `char` gibi. Bunlarla birlikte her ilkel tipin bir sarmalayıcı (wrapper) sınıfı vardır. Örneğin `int` ilkel bir tiptir, ama baş harfi büyük yazılan `Integer` adlı bir sarmalayıcı da vardır. Sarmalayıcı, ilkel tipi bir sınıf gibi kullanıp ek özelliklerinden yararlanmayı sağlar.

Sarmalayıcılar `java.lang` paketinin altındadır. Hoca, birinci taraf varsayılan kütüphanelerin JDK ile birlikte geldiğini söyledi. Sarmalayıcıların sunduğu bazı işlemler:

- İki değeri karşılaştırma (compare).
- Nesnenin tamsayı değerini sorgulama.
- `parseInt` ile bir metni tamsayıya dönüştürme.
- `toString` ile değerin metin hâlini döndürme.

> **Ek bilgi (derste anlatılmadı):** `java.lang` paketi Java'da otomatik olarak içe aktarılır; `Integer`, `String` ve `Math` gibi sınıfları kullanmak için `import` yazmak gerekmez. `java.util.Random` ise `java.util` paketinde olduğu için kullanılmadan önce içe aktarılmalıdır.

### 11.2 String sınıfı

`int`, `char`, `double` ilkel tiplerdir. `String` ise bir karakter dizisi gibi görünse de ilkel değil, bir sınıftır. `String` tipinde bir değişken tanımlandığı anda birçok metot hazır gelir. Hocanın saydıkları:

- `length`: metnin uzunluğu (örneğin 17 karakterlik bir kelime için 17).
- `compareTo`: iki metni karşılaştırır ve tamsayı döndürür. Dönen farklı değerlerin farklı anlamları vardır.
- `equals`: iki metin eşit mi; doğru ya da yanlış döndürür.
- Büyük/küçük harf duyarsız karşılaştırma ve eşitlik (`equalsIgnoreCase`): mantıksal değer döndürür.
- `contains`: bir metnin içinde daha küçük bir metnin olup olmadığına bakar.
- Bütün karakterleri büyük ya da küçük harfe çevirme.

<!-- BELİRSİZ: String ve Math metotlarının listelendiği slaytlar karelerde yok; metot adları altyazıdaki anlatıma göre yazıldı. -->

### 11.3 Math sınıfı

`Math` sınıfında rastgele sayı üreten bir metot vardır. Ayrıca mutlak değer, maksimum ve minimum alınabilir; aşağı yuvarlama, yukarı yuvarlama ve en yakın tamsayıya (0,5 eşiğine göre) yuvarlama yapılabilir; karekök alınabilir.

### 11.4 java.util.Random sınıfı

Rastgele sayılarla çalışılacaksa `java.util` paketindeki `Random` sınıfı kullanılır. Slayttaki metotlar (ekrandan, 01:35:00):

| Metot | Slayttaki dönüş aralığı |
|---|---|
| `public boolean nextBoolean()` | [false, true] |
| `public double nextDouble()` | [0.0, 1.0) |
| `public float nextFloat()` | [0.0, 1.0) |
| `public int nextInt()` | ($-2^{32}$, $2^{32}$) |
| `public int nextInt(int bound)` | [0, bound) |
| `public long nextLong()` | [0, $2^{48}$) |

`nextBoolean()` sıradaki rastgele `true` ya da `false` değerini, `nextDouble()` 0.0 ile 1.0 arasında bir `double` değeri verir. `nextInt(int bound)` parametre olarak verilen değerle 0 arasında bir tamsayı üretir.

> **Ders sonrası not:** Slayttaki üslü sayılar karede `232` ve `248` olarak görünüyor; kastedilen $2^{32}$ ve $2^{48}$'dir. Ancak `nextInt()` bütün `int` değerlerini, yani $[-2^{31}, 2^{31}-1]$ aralığını üretir. `nextLong()` da negatif değerler dahil `long` değerleri üretir; sınıf 48 bitlik bir tohum kullandığı için bütün `long` değerlerine ulaşamaz, ama dönüş aralığı [0, $2^{48}$) değildir. `nextDouble()` ve `nextFloat()` için verilen [0.0, 1.0) aralığı doğrudur.

Hoca, ilkel tiplerin yanında listeler (`ArrayList`) gibi daha karmaşık veri tiplerinin de ileride görüleceğini söyledi.

## Örnek Sorular

**Soru 1 (derste sözlü, 00:36:48):** C'de derlenmiş `.exe` dosyası, bilgisayarda C kurulu olmasa da çalışabiliyor. Java programını çalıştırmak için neden JRE kurmak gerekiyor?

> **Cevap (derste verildi):** Java programları bir sanal makine üzerinde çalışır. Java'nın çalışabileceği bir ortam kurulmalıdır. Sanal makine denen yazılım arka planda sürekli bazı şeyleri kontrol eder (çöp toplama gibi). Bu yüzden Java çalıştırmak için JRE gerekir. Birçok uygulama Java tabanlı olduğu için JRE büyük olasılıkla zaten yüklüdür; sürümünü kontrol edip en güncelini kurmak yeterlidir.

**Soru 2 (derste sözlü, 00:38:19):** C ile belli bir altyapı oluşmuşken NYP neden C++ yerine Java üzerinden öğretiliyor?

> **Cevap (derste verildi):** Java ve C++'ın ikisi de C temellidir. C++'ı C'nin üzerine kurulmuş bir dil, Java'yı bambaşka bir dil gibi düşünmemek gerekir; ikisi de C'ye yakındır. C++ özellikle oyun geliştirmede yoğun kullanılır, sistem uygulamaları geliştirme tarafında ise Java daha yaygındır. Seçimin arkasında özel bir strateji yoktur.

> **Ders sonrası not:** Hoca bu cevapta "C kodunu Java'ya yapıştırırsanız çalışır" dedi. Java'nın sözdizimi C'ye benzer, ama işaretçiler, `struct`, sınıf dışında tanımlanan fonksiyonlar ve `#include` gibi önişlemci yönergeleri Java'da yoktur. Bu yüzden C kodu genelde değiştirilmeden Java'da derlenmez.

**Soru 3 (derste sözlü, 01:15:46):** `Car` sınıfının hangi paketten olduğu nasıl anlaşılır? Private eksi, public artıyla gösteriliyordu; paket de eksiyle mi gösteriliyor?

> **Cevap (derste verildi):** Paket görünürlüğü eksiyle gösterilmez. Eksi (`-`) private'tır; paket görünürlüğünün sembolü tilde (`~`) işaretidir. Bu örnekte tilde yoktur; tilde içeren örneklere ileride bakılacak.

**Soru 4 (derste sözlü, 01:18:09):** `static` alanın değerinin bütün nesnelerde ortak olması ne demek?

> **Cevap (derste verildi):** Aynı üniversitedeki öğrencilerin "okuduğu üniversite" alanı herkes için aynıdır. Böyle ortak bir alan `static` tanımlanabilir. Bu alana nesne üzerinden değil, sınıf adı üzerinden erişilir ve değeri bütün nesnelerde aynıdır.

## Dersin Toparlaması

Bu derste Java platformunun sürümleri (SE, EE, ME) ve SE'nin desteklediği programlama metodolojileri tanıtıldı. Ardından NYP'nin temel kavramları anlatıldı: sınıf, nesne (örnek), metot, üye alan, kapsülleme, kalıtım, arayüz ve soyut sınıf. Kalıtım elektronik cihaz ve üniversite personeli örnekleriyle somutlaştırıldı. JRE'nin program çalıştırmak, JDK'nın program geliştirmek için gerektiği, Java kodunun `javac` ile `.class` dosyasına derlenip JVM tarafından yorumlandığı açıklandı.

İkinci kısımda UML gösterimine geçildi: sınıf ve nesne gösterimi, sıralama diyagramı, paketler, görünürlük sembolleri (`+`, `-`, `#`, `~`) ve üç bölmeli sınıf kutusu. Ardından `static` ve `final` anahtar sözcükleri, kurucular, aşırı yükleme ve sonlandırıcılar ile ilkel tipler, sarmalayıcı sınıflar, `String`, `Math` ve `Random` sınıfları anlatıldı. Hoca, sonraki derslerde bu kavramların kod yazılarak, IDE üzerinde hatalarıyla birlikte gösterileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
