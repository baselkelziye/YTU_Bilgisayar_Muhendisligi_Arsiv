# Ders 2 Genişletilmiş Notu: Sınıflar, Nesneler ve Üyeler: Kapsülleme, UML Gösterimi, Görünürlük, static/final ve Kurucular

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. UML çizim aracı: Violet UML
- 2. Nesne, öznitelik, metot ve kapsülleme
- 3. Sınıf kavramı ve yorumlar
- 4. Örnek nesne: belirli bir araba
- 5. Terminoloji ve UML gösterimi
- 6. Her nesne ayrı bir bireydir
- 7. Nesnelere mesaj göndermek ve üye erişimi
- 8. Paketler
- 9. Görünürlük kuralları ve bilgi gizleme
- 10. Erişim metotları: getter ve setter
- 11. Üyelerin özel durumları: static ve final
- 12. Kurucu ve sonlandırıcı metotlar
- Örnek Sorular

## 1. UML çizim aracı: Violet UML

Ders, bir önceki hafta kurulumu anlatılan araçların tamamlanmasıyla başlıyor. JDK doğru kurulduysa komut satırında `java -version` yazıldığında anlamlı bir yanıt alınır. Hoca ders notlarındaki UML şemalarını çizerken Violet UML adlı hafif bir araç kullandığını söylüyor ve kısa bir gösterim yapıyor.

Violet UML kendisi de bir Java uygulamasıdır ve çalıştırılabilir bir `.jar` dosyası olarak gelir. Bir `.jar` dosyası birden çok `.class` dosyasını tek dosyada birleştirir; bu sınıflardan biri ana uygulama olarak belirlenir. Dosyaya çift tıklanınca o sınıfın `main` metodu çalışır ve denetim akışı oradan başlar. Hoca dosyayı bir arşiv programıyla açıp içindeki klasör yapısını gösteriyor: sınıf dosyaları paket düzenine göre iç içe klasörlerde durur. Paketler bu dersin ilerleyen kısmında anlatılıyor.

Araçta yeni bir şema yaratıldığında sağda bileşen paneli açılır. Bir bileşen seçilip tuvale tıklanarak istenen sayıda bileşen eklenir. Seçme aracıyla tek tek öğe seçilebilir ya da kutu çizilerek toplu seçim yapılabilir; bir öğeye çift tıklanınca özellikleri açılır. Gösterimde bir ders sınıfı ve bir öğrenci sınıfı çizilip aralarına bir ilişki (association) konuyor. Hoca, ok uçlarının farklı anlamları olduğunu ve farklı ilişki türlerinin ileride işleneceğini söylüyor. Şema aracın kendi biçiminde kaydedilip sonra açılabilir, ayrıca resim olarak dışa aktarılabilir. Araçla yapılamayan küçük düzeltmeler için resim herhangi bir resim düzenleyiciyle düzenlenebilir.

Violet UML koddan şema çizemez, şemadan kod da üretemez; yalnız şema çizip resim olarak dışa aktarmak içindir. Daha kapsamlı bir araç isteyenler için hoca açık kaynak ArgoUML'i anıyor; onun kod dönüştürme özellikleri vardır, ama bu ders için Violet UML yeterlidir.

## 2. Nesne, öznitelik, metot ve kapsülleme

### 2.1 Nesne gerçek dünya varlığıdır

Nesneye yönelik programlamada temel programlama öğesi nesnedir. Kod her zaman gerçek bir problemi, bir iş akışını ya da süreci çözmek ve yönetmek için yazılır. Bu yüzden problem alanındaki her gerçek dünya varlığı programda bir yapıya eşlenir ve nesne olarak ele alınır. Slaytta bunun için şu ifade geçiyor: nesne değişkenlere benzer, "ama Süpermen de sıradan ölümlülere benzer" (ekrandan, 00:25:00); yani benzerlik yüzeyseldir.

Nesnenin öznitelikleri (attributes) gerçek dünya varlığına ait verilerdir. Varlığın yapabildiği ya da varlık üzerinde yapılabilen eylemler nesneye yönelimde "görev" değil metot (method) diye adlandırılır. Metotlar fonksiyonlara çok benzer, ama kodlanırken ve çağrılırken nesneye yönelimin ek kurallarına uyulur.

### 2.2 Kapsülleme

Hoca slaytta iki boyutlu bir çizim kullanıyor (bu bir UML şeması değildir): ortada nesnenin verisi, çevresinde dört dilim hâlinde metotlar vardır (ekrandan, 00:25:00). Dışarıdan veriye nereden çizgi çekilirse çekilsin, çizgi mutlaka bir metodun içinden geçer. Bu, nesnenin verisine doğrudan erişilmemesi gerektiğini anlatır.

Bu ilkeye kapsülleme (encapsulation) denir: bir nesnenin verisi ile metotları birbirinden ayrılamaz bir bütündür ve veriye metotlar üzerinden erişilir.

### 2.3 Yapısal programlamayla karşılaştırma

Yapısal programlamada veri ve fonksiyonlar birbirinden ayrıdır. C'de bir `struct` türü tanımlanıp alanlarına değer verilebilir ve yapı bir bütün olarak bir varlığın verisini temsil eder. Ama yazılan fonksiyonlar o yapıya ait değildir; en fazla yapı öğelerini parametre olarak alır ya da fonksiyon içinde yapı yaratırlar. Veri ve fonksiyonlar ilişkilidir ama bütün olarak ele alınmaz.

Nesneye yönelimde nesnenin verisi ve metotları birbirine bağlıdır. Başka türden nesneler bu veriye ancak nesneye yönelim kurallarının izin verdiği ölçüde erişebilir ve erişim istenildiği kadar kısıtlanabilir. Ders boyunca bu kurallar ve nesneler arasındaki ilişkilerin tasarımı ve kodlanması öğrenilecek.

### 2.4 Metotlar ve parametreler

Parametresi olmayan bir metot kendi nesnesinin verisiyle çalışır. Parametre verilirse parametreler de metot içinde kullanılabilir. Parametre bir tam sayı gibi ilkel bir değer olabileceği gibi başka bir nesne de olabilir. Hatırlanması gereken temel kural şudur: aksi belirtilmedikçe bir nesnenin metodu kendi nesnesinin verisiyle çalışır.

## 3. Sınıf kavramı ve yorumlar

Sınıf, nesneleri tanımlayan bir kalıptır. Program sınıflar olarak kodlanır, ama asıl işi nesneler yapar. Hoca bunu hamurdan kesilen ev yapımı kurabiyelerle anlatıyor: asıl ilgilendiğimiz, pişirip yediğimiz kurabiyelerdir, yani nesnelerdir; hamuru kesmekte kullanılan kalıp ise sınıftır (ekrandan, 00:30:00).

Sınıf `class` anahtar sözcüğüyle yazılır, ardından sınıfa bir ad verilir ve süslü parantezler arasına sınıfın kodu yazılır (ekrandan, 00:30:00):

```java
class MyClass {
   //program code
}
```

Yorumlar C dilindeki gibidir: `//` tek satırlık, `/*` ile `*/` çifti çok satırlık yorum içindir. Yorumlar derleyici için bir anlam taşımaz; kodu okuyan kişiye yöneliktir. Kodun ne yaptığını ve teknik ayrıntılarını açıklar, belgeleme için kullanılır; koda bir süre sonra geri dönüldüğünde neyin yapılıp neyin kaldığını hatırlamayı kolaylaştırır. Slaytta ayrıca yorumların bazı kod satırlarını silmek yerine geçici olarak devre dışı bırakmak için de kullanılabileceği yazıyor (ekrandan, 00:30:00).

## 4. Örnek nesne: belirli bir araba

### 4.1 Öznitelikler ve benzersiz tanımlayıcı

Örnek nesne herhangi bir araba değil, belirli bir arabadır: pencereden bakınca görülen o araba. Özniteliklerine örnek olarak model, plaka, renk, yapılan kilometre, sahibi ve fiyatı sayılabilir (ekrandan, 00:35:00).

Bu öznitelikler arasında plaka özellikle önemlidir, çünkü o nesnenin benzersiz tanımlayıcısıdır (unique identifier, UID). Benzersiz tanımlayıcı alan, aynı türden nesneleri birbirinden ayırmak için kullanılır; her arabanın plakası farklıdır. Hoca ders boyunca benzersiz tanımlayıcılara özel önem verileceğini söylüyor.

### 4.2 Problem alanına göre öznitelik seçimi

Diğer öznitelikler problem alanına göre seçilir. Bir araç tescil sistemi yazılıyorsa plakanın yanında marka, model, yıl ve motor bilgisi önem taşır, bunlar kodlanır. Bir otopark ücretlendirme uygulamasında da plaka gerekir, ama arabanın rengiyle ilgilenilmez; gereken bilgiler giriş zamanı, çıkış zamanı ve saatlik ücrettir, böylece araba çıkarken ne kadar ödeyeceği hesaplanabilir.

Eylemler de probleme göre değişir. Nesneye plakası sorulabilir; bu, benzersiz tanımlayıcıyla ilgili olduğu için önemli bir eylemdir. Daha önce söylendiği gibi nesnenin verisine doğrudan değil, erişim metotlarıyla ulaşılır. Araç tescil yazılımında araba başka bir sahibe satılabilir ya da özel/ticari araç olarak işaretlenebilir (ticari araçlarda vergiler farklıdır). Otopark uygulamasında ise yalnız giriş ve çıkış zamanı sorgulanır; araba aboneyse saatlik değil aylık ücret alınır.

### 4.3 Örnek sınıf

Bu nesnenin sınıfı `Automobile` gibi bir ad alabilir: arabaların özniteliklerini ve metotlarını tanımlayan program kodu (ekrandan, 00:35:00). Bu sınıftan nesneler, yani örnekler yaratılır ve uygulamada bu nesneler kullanılır. Bir nesneye yönelik programda istenen sayıda sınıf kodlanabilir ve bu sınıfların her birinden istenen sayıda nesne yaratılabilir.

> **Ders sonrası not:** Slaytta "You can create any number of classes from any different classes" yazıyor. Hoca da bunu fark edip cümlenin "farklı sınıflardan istenen sayıda nesne yaratılabilir" olması gerektiğini söyledi.

### 4.4 İlkel ve ilkel olmayan öznitelikler

Nesnenin öznitelikleri iki gruba ayrılır. İlkel (primitive) öznitelik tek bir bilgi birimidir: bir tam sayı, bir gerçel sayı, bir mantıksal değer ya da tek bir karakter gibi. İlkel olmayan öznitelikler ise herhangi bir sınıftan nesnelerdir.

Araç tescil sisteminde bir arabanın sahibi sorgulanabilmelidir. Araba nesnesine sahibi sorulduğunda bir kişi nesnesi döner; bu yüzden "sahip" özniteliği ilkel değildir, çünkü bir kişi (`Person`) sınıfının nesnesidir. Arabanın model yılı ise, örneğin 2015, bir tam sayıdır ve ilkel bir özniteliktir.

## 5. Terminoloji ve UML gösterimi

### 5.1 Doğru terimler

Hoca bu noktadan sonra doğru terimlerin kullanılmasını istiyor ve terimlerin Türkçe karşılıklarını da veriyor; amaç Türkçe kaynaklardan yararlanırken ya da konuyu Türkçe anlatırken doğru karşılıkları bilmektir (ekrandan, 00:45:00):

- Veri = üye alan (member field) = alan (field) = nitelik (attribute). Türkçede "üye alan" ya da kısaca "alan" denir; "attribute" için "nitelik" kullanılır.
- Durum (state): bir nesnenin kodlanmış bütün üye alanlarının herhangi bir andaki değerleri kümesi. İleride ayrıntılı kullanılacak önemli bir kavramdır.
- Görev = eylem = fonksiyon = metot = üye metot (member method). Derste "fonksiyon" denmez, çünkü fonksiyon yapısal programlamaya aittir ve nesnenin metotlarının ek kuralları vardır.
- Bir sınıfın ya da nesnenin üyeleri (members) = metotlar + alanlar.
- Sınıf = tür/tip (type). Türkçede "araba sınıfından bir nesne" ya da "araba türünden bir nesne" denebilir. Hoca bu karşılığı yerinde buluyor, çünkü sınıf o türden varlıkların genel tanımını verir.
- `o`, `C` sınıfının bir nesnesiyse "`o`, `C`'nin bir örneğidir" (instance of) da denir.

### 5.2 Sınıf şemasında sınıf, sıralama şemasında nesne

UML'de sınıfları, üyelerini ve sınıflar arasındaki ilişkileri anlatmak için sınıf şemaları (class diagram) kullanılır. Sınıf şemasında bir dikdörtgen bir sınıftır ve içine sınıf adı yazılır (ekrandan, 00:45:00).

Derste ayrıca UML sıralama şemaları (sequence diagram) öğrenilecek. Sıralama şemaları nesnelerin çalışma anındaki davranışını anlatır; bu yüzden sıralama şemasındaki dikdörtgenler nesnedir. Dikdörtgenin içine önce nesnenin adı, sonra iki nokta, sonra nesnenin türü yazılır ve altı çizilir: `kitt : Car`. Bu, `Car` türünden, başvuru adı `kitt` olan bir nesne demektir. Hoca bunu ilkel değişken tanımına benzetiyor: `int x` yazıldığında `x` değişken adı, `int` türüdür; nesne tanımlanırken de aynı biçimde sınıfı ve nesne başvurusunun adı verilir.

Aynı nesne üç biçimde gösterilebilir:

- `:Car` — nesnenin adı önemli değilse, yalnız türü yazılır.
- `aCar` — tür nesne adından anlaşılabiliyorsa yalnız ad yazılır.
- `aCar : Car` — tam gösterim.

> **Hocanın vurguladığı:** Üç durumda da nesne adının altı mutlaka çizilmelidir. Altı çizilmeden yazılan `Car` bir sınıfla karışır. Şemanın geri kalanından türü anlaşılsa da bu bir modelleme dili kuralıdır ve sınavda dikkat edilir.

### 5.3 Etkileşim şemaları

UML etkileşim (interaction) şemaları iki türdür: sıralama şemaları ve işbirliği (collaboration) şemaları (ekrandan, 00:50:00). Sıralama şemaları literatürde ve sektörde yaygındır, işbirliği şemaları seyrek kullanılır. Derste sıralama şemaları çizilecek; hoca "etkileşim şeması" dediğinde sıralama şemasını kastedecek.

İki türün de güçlü ve zayıf yanları vardır. Sıralama şemaları büyüme eğilimindedir, hem genişlik hem derinlik olarak büyür, ama metot çağrılarını izlemek çok kolaydır. İşbirliği şemaları tersidir: çok derli toplu olabilirler, ama denetim akışını ve metot çağrılarının sırasını izlemek çok zordur. Asıl ilgilenilen şey metot çağrılarının sırası olduğu için sıralama şemaları tercih edilir.

## 6. Her nesne ayrı bir bireydir

### 6.1 Durum farkı ve bellekteki yer

Slaydın sloganı "Her nesne ayrı bir bireydir!" (ekrandan, 01:10:00). Nesnelerle çalışmanın ve onlar hakkında düşünmenin olağan yolu budur. Aynı türden iki nesnenin öznitelik türleri aynıdır, ama değerleri farklıdır; yani durumları farklıdır. Aynı duruma sahip iki nesne yaratılsa bile bu iki nesne bilgisayar belleğinin farklı yerlerinde durur.

Java'da JVM bu amaçla her nesneye evrensel benzersiz bir tanımlayıcı (UUID) verir. Bu, programcının belirlediği benzersiz tanımlayıcıdan (örneğin plaka) farklıdır; sanal makine nesneleri izlemek ve bellek yönetimi işlerini yürütmek için kullanır. Slayta göre bu süreç, diğer bellek yönetimi süreçleri gibi programcıya saydamdır ve programcı ona müdahale edemez. Hoca, bu tanımlayıcıya doğrudan erişilemese de nesneden onun üzerinden hesaplanan, her nesne için farklı onaltılık (hexadecimal) bir sayı alınabileceğini söylüyor.

> **Ek bilgi (derste anlatılmadı):** Hocanın sözünü ettiği sayı büyük olasılıkla `Object` sınıfının `hashCode()` metodunun değeridir. `toString()` yeniden tanımlanmamış bir nesne yazdırıldığında `SınıfAdı@...` biçiminde, `@` işaretinden sonra bu değerin onaltılık karşılığı görülür.

### 6.2 Araba örneği

Sokaktaki herhangi iki arabanın modeli ve rengi büyük olasılıkla farklıdır. Ama kiralık filo araçlarının bulunduğu bir yerde aynı model, aynı yaş ve aynı renkte pek çok araba yan yana park etmiş olabilir. Aynı görünseler de plakaları, yani benzersiz tanımlayıcıları farklıdır. Slaytta da aynı renkte ve modelde iki eski yerli otomobil örneği geçiyor (ekrandan, 01:10:00).

Hoca örneği uç noktaya taşıyor: bir sahtekâr iki arabanın plakasını aynı yapmış olsun. Kaputu açınca şasi numaraları yine farklıdır; şasi numarası fabrikada verilir ve değiştirilemez. Sahtekâr şasi numaralarını da aynı yapmış olsun. Yine de birinci arabanın motoru çalıştırıldığında ikinci arabanın motoru kendiliğinden çalışmaz. Bunlar ayrı nesnelerdir. Slayttaki karşılığı: plakalar aynı olsa bile sürücüleri farklıdır.

### 6.3 Aynı mesaja farklı yanıt

Fiziksel bir sınıfta her öğrenci bir öğrenci örneğidir, ya da daha genel olarak bir kişi örneğidir. Adları farklıdır; adları aynı olan iki kişinin soyadları, onlar da aynıysa kimlik numaraları farklıdır. Hoca her öğrenciye adını sorduğunda aynı metodu çağırmış olur ama her öğrenciden farklı yanıt alır, çünkü durumları farklıdır.

Ayrıca aynı nesnenin aynı metodu iki kez, farklı parametrelerle çağrılırsa sonuçlar da büyük olasılıkla farklı olur. Sonuç olarak her nesne gerçekten ayrı bir bireydir ve aynı mesaja farklı sonuçlarla yanıt vermesi olağandır.

## 7. Nesnelere mesaj göndermek ve üye erişimi

### 7.1 Mesaj göndermenin amacı

Bir nesnenin metodunu çağırmak, o nesneye bir mesaj göndermek diye de ifade edilir. Bunun iki nedeni vardır (ekrandan, 01:15:00): nesneye bir iş yaptırmak (örneğin bir hesaplama) ya da nesnenin bir üyesine erişmek.

Bir üye alana iki amaçla erişilir: değerini değiştirmek ya da okumak. Değeri değiştirmeye setting (ayarlama), değiştirmeden okumaya getting (alma) işlemi denir. Bunun için setter ve getter metotları kodlanır. Üye alanlar doğrudan kullanılamaz; uygun ve izin verilen metotlarla erişilir. Bu metotlara erişim metotları (accessor methods) denir.

Bir üye metoda ise o metodu çalıştırmak için erişilir; isteğe bağlı olarak parametre verilir. Metot çağırmak C'de fonksiyon çağırmaya benzer. Ama slaytta da yazdığı gibi, aksi belirtilmedikçe bir nesnenin metodu o nesnenin üyeleriyle çalışır. Bunun nasıl değiştirilebileceği, nesneler arasındaki farklı ilişki türleri öğrenildiğinde anlaşılacak.

### 7.2 Nesneye yönelik terminoloji

Bir nesne başka bir nesnenin üyesine, o nesneye mesaj göndererek erişir. Nesneye yönelik bir program, nesneler arasında gönderilen mesajlar olarak çalışır (ekrandan, 01:20:00).

### 7.3 Sıralama şemasında bir metot çağrısı

Slayttaki şema şu kodu gösterir (ekrandan, 01:20:00):

```java
kitt.getPlate();
```

`kitt` adlı ve `Car` türünden nesnenin `getPlate` metodu çağrılıyor; parantezler bunun bir metot olduğunu gösterir, aradaki nokta "`kitt` nesnesinin `getPlate` metodu" anlamına gelen önemli bir gösterimdir. Şemadaki öğeler metin olarak şöyledir:

```text
 client                     kitt : Car
   |                            |
   |=====  getPlate()  =======> [#]   (dolu uçlu çağrı oku)
   | <-----   plate   - - - -  [#]   (kesikli dönüş oku)
   |                            |
   v  zaman aşağı doğru ilerler
```

- Metodu çağrılan nesne çizilir ve altından kesikli bir çizgi indirilir; bu, nesnenin yaşam çizgisidir (lifeline).
- Bir nesne bir metodu çalıştırdığı süre boyunca etkindir; bu süre yaşam çizgisi üzerinde bir dikdörtgenle gösterilir.
- Gelen çağrı oku çizilir ve üstüne metot adı yazılır.
- Metodun bitişi kesikli bir dönüş okuyla gösterilir. Metottan bilgi dönüyorsa (burada `plate`) bu bilgi dönüş okunun üstüne yazılabilir; bu isteğe bağlıdır.
- Sıralama şemalarında aşağı inmek zamanın ilerlemesi demektir.

Çağıran nesnenin türü bilinmiyor; bu yüzden şemada adı `client` olan, türü belirtilmemiş bir istemci nesne var. Bu istemci etkindir ve `kitt` nesnesinin `getPlate` metodunu çağırır. Şemanın okunuşu: `client` adlı bir nesne ve `Car` türünden `kitt` adlı bir nesne vardır; `Car` sınıfının `getPlate` adlı bir metodu olduğu için bu türden nesneler bu mesajı anlar; istemci `kitt` nesnesine `getPlate` mesajını gönderir; `kitt` yanıt olarak plaka numarasını döndürür.

Bir nesne, metodunu kimin çağırdığını bilmez. Tek sorumluluğu hizmet etmektir: metodunu kim çağırırsa ona hizmet eder. Bunun bir kuralı vardır: metot `public` ise her türden istemci çağırabilir; `private` ise yalnız aynı türden nesneler çağırabilir. `getPlate` bir `public` metottur, bu yüzden her istemci bir `Car` nesnesine bu mesajı gönderip doğru yanıt alabilir.

## 8. Paketler

### 8.1 Paket kavramı ve UML gösterimi

Java'da sınıflar paket (package) adı verilen soyut kapsayıcılarda gruplanabilir (ekrandan, 01:25:00). Amaç, ortak bir amaç için kullanılabilecek, birbiriyle ilgili sınıfları bir araya toplamaktır. Hoca bunu amaç bakımından C'nin çalışma zamanı kütüphanelerine benzetiyor.

UML sınıf şemasında paket bir klasör simgesiyle gösterilir; paket adı klasörün küçük "kulağına" yazılır. Slayttaki şemada `package1` paketi `ClassA` ve `ClassB` sınıflarını ve iç içe bir `package2` paketini içerir; `package2` içinde `ClassC` vardır:

```text
package1
├── ClassA
├── ClassB
└── package2
    └── ClassC
```

### 8.2 import ifadesi

Bir paketteki sınıfı başka bir koddan kullanmak için `import` ifadesi yazılır: önce paket adı, nokta, sonra sınıf adı. Sınıf adı yerine yıldız yazılırsa o paketteki her sınıf kullanılabilir (ekrandan, 01:25:00):

```java
import package1.ClassA;
import package1.*;
import package1.package2.*;
```

Önemli bir ayrıntı: yıldız gösterimi alt paketleri kapsamaz. Yalnız `import package1.*;` yazılırsa `ClassC` kullanılamaz, çünkü `package2` kendiliğinden içe aktarılmaz. `ClassC` için `import package1.package2.ClassC;` ya da `import package1.package2.*;` yazılmalıdır. Bu, C'deki `include`'a benzer; Java'da `import` kullanılır.

Yıldız gösteriminin yan etkisi yoktur. Örneğin yalnız `ClassA` gerekirken yıldız yazılmışsa, paketteki bütün sınıfların kodu hedef koda eklenmez. JVM, çalışma anında başvurulan sınıfları yükler; dolayısıyla kod gereğinden büyük olmaz ve yıldız gösterimi çekinmeden kullanılabilir.

### 8.3 Aynı adlı sınıflar ve dosya yolu

Farklı paketlerdeki farklı sınıflar aynı adı taşıyabilir ve çakışma olmaz. Java sınıf kütüphanesinin `java.io` paketinde dosya işlemleri için `File` adlı bir sınıf vardır (ileride işlenecek). Ek işlevler ya da farklı davranış için kendi `File` sınıfınızı başka bir pakette, örneğin `com.fileWizard.File` olarak yazabilirsiniz (ekrandan, 01:25:00). İki sınıf aynı projede sorunsuz kullanılır. Ama ikisi aynı kaynak dosyada kullanılacaksa her seferinde tam nitelikli ad (fully qualified name) yazılmalıdır; yoksa derleyici yalnız `File` yazıldığında hangisinin kastedildiğini anlayamaz.

Dosya yolu hiyerarşisi paket hiyerarşisini yansıtmalıdır. `com.fileWizard.File` sınıfı için proje klasöründe `src` klasörü, onun içinde `com`, onun içinde `fileWizard` klasörü ve en sonda `File.java` dosyası bulunur. Slayttaki gösterim: `com.fileWizard.File -> com\fileWizard\File.java`.

## 9. Görünürlük kuralları ve bilgi gizleme

### 9.1 Aynı türden nesneler

Birinci kural şudur (ekrandan, 01:40:00): bir nesne kendi bütün üyelerine ve aynı sınıftan (türden) diğer nesnelerin bütün üyelerine erişebilir. Örneğin iki `Car` nesnesi birbirinin alanlarına ve metotlarına doğrudan erişebilir ve bu kurala kısıtlama konamaz. Bir nesne aynı türden nesnelere tamamen güvenir, ama farklı türden nesnelere değil.

### 9.2 Bilgi gizleme ilkesi

Bir nesnenin bazı üyeleri, farklı türden nesnelerden erişilemeyecek biçimde gizlenebilir. Buna bilgi gizleme (information hiding) denir. Gizlenen üyeler genelde üye alanlar, bazen de nesnenin iç işleyişiyle ilgili üye metotlardır. Böylece başka nesneler bu nesneyi kara kutu ilkesiyle kullanır: bir nesne diğerini kullanmak için onun iç çalışma ayrıntılarını bilmek ya da onlara bağımlı olmak zorunda kalmaz. Aksi hâlde kullanım çok zorlaşır.

Hoca birkaç benzetme veriyor:

- Televizyon izlemek için cihazın iç ayrıntılarını bilmek gerekmez. Eski bir katot ışınlı tüplü televizyonda arkadaki elektron tabancası ekrana elektron atar, ekranın arkası fosforlu bir maddeyle kaplıdır, elektronun gücüne göre nokta beyaza ya da siyaha yaklaşır, görüntü satır satır taranır ve saniyede 50-60 kez yenilenir. Yeni teknoloji bir televizyonda her pikselde kırmızı, yeşil ve mavi öğeler vardır ve uygulanan gerilimle renkler oluşur. Bunların hiçbirini bilmek gerekmez. Kumandadaki güç, ses ve kanal tuşlarının evrensel işaretlerini bilmek yeter. Slayta göre kullanıcıların LCD, plazma gibi yeni teknolojiler için yeniden eğitilmesine de gerek kalmaz (ekrandan, 01:40:00).
- Araba sürmek için silindirleri, ateşleme türlerini bilmek, makine ya da elektrik mühendisi olmak gerekmez; direksiyon ve pedallar gibi temel denetim aygıtlarını bilmek yeter.
- Bir öğrenci cüzdanını unutmuş ve aç kalmış olsun, hocadan borç istesin. Hoca ya cüzdanını açıp biraz para verir ya da vermez. Kredi kartını ve şifresini öğrenciye verip "kullan, sonra getir" demez; bunun pek çok kötü sonucu olabilir. Slayttaki ifade: borç isteyen arkadaşınıza maaşınızı ya da kart şifrenizi söylemek zorunda değilsiniz (ekrandan, 01:40:00). Bu senaryoda yalnız bir "borç verme" metodu vardır; öğrenci bu metodu çağırır ve borcunu alır.

Hoca son örneğin tam doğru olmadığını da belirtiyor: slaydın ilk cümlesine göre aynı türden nesneler birbirinin bütün üyelerine erişebilir. Hepimiz insan olduğumuza göre, kod olsaydık birbirimizin her bilgisine erişebilirdik; gerçek hayatta durum böyle değildir. Örnek yalnız akılda kalıcı olsun diye veriliyor. Bilgi gizleme ilkesine uyulmazsa kötü sonuçlarla karşılaşılır.

> **Ders sonrası not:** Altyazıda tüplü televizyondaki satır sayısı "24 ya da 25" diye geçiyor; bu büyük olasılıkla ses tanıma hatasıdır. Analog yayın standartlarında satır sayısı büyük olasılıkla 625 (PAL) ya da 525'tir (NTSC); 50-60 değeri ise ekranın saniyedeki yenilenme sayısıdır. Hocanın "yarı iletken sıvı içinde yüzen kristaller" diye anlattığı ekran türü de büyük olasılıkla LCD (sıvı kristal) ekrandır.

### 9.3 public ve private

Bilgi gizlemeyi sağlamak için iki temel erişim belirteci (access modifier) vardır (ekrandan, 01:45:00):

- `public`: erişim kısıtlaması yoktur; her türden nesne bu üyeye erişebilir.
- `private`: farklı türden nesneler birbirinin `private` üyelerine erişemez.

Bu iki kural çoğu durum için yeterlidir.

### 9.4 UML sınıf şemasında üyeler

UML sınıf şemasında dikdörtgen artık üç bölmelidir: birinci bölme sınıf adına, ikinci bölme üye alanlara, üçüncü bölme üye metotlara ayrılmıştır. `public` artı (`+`), `private` eksi (`-`) işaretiyle gösterilir. Slayttaki genel şablon (ekrandan, 01:45:00):

| ClassName |
|---|
| `- aPrivateField : TypeOfField` |
| `+ aPublicVoidMethod( )` |
| `+ aPublicMethod( ) : ReturnType` |
| `+ aMethodWithOneParameter( param1 : Param1Type )` |
| `+ manyParameteredMethod( param1 : P1Type, param2 : P2Type )` |

Tablonun ilk satırı alan bölmesi, son dört satırı metot bölmesidir.

- Alan bölmesi: önce erişim belirteci, sonra alan adı, iki nokta ve alanın türü (sınıfı) yazılır; nesne adı ile sınıf adı gösterimindeki sıranın aynısıdır. Üye alanlar her zaman `private` tanımlanır; bunun küçük bir istisnası ileride anlatılıyor (bkz. 11.3).
- Metot bölmesi: metotlar genelde `public`'tir, çünkü nesne diğer nesnelere metotlarıyla hizmet eder. Nesnenin iç işleyişiyle ilgili, doğrudan çağrılmaması gereken metotlar ise `private` tanımlanabilir.
- `aPublicVoidMethod( )`: parametre almayan ve bir şey döndürmeyen `public` metot.
- `aPublicMethod( ) : ReturnType`: bilgi döndüren metot; parantez kapandıktan sonra iki nokta ve dönen verinin türü yazılır.
- `aMethodWithOneParameter( param1 : Param1Type )`: parametre parantez içine alan gösterimiyle, önce ad sonra tür olacak biçimde yazılır.
- Birden çok parametre virgülle ayrılır.

### 9.5 protected ve paket görünürlüğü

Hoca iki ek kuralı da gösteriyor; bunlar bu derste kullanılmayacak, ama başka konularda gerekebilir:

- `protected`: UML'de diyez (`#`) ile gösterilir. Kalıtımla ilgilidir. Kalıtımı bilenler için: üye pakete ve alt sınıflara açık, diğer bütün sınıflara kapalıdır.
- Paket görünürlüğü (package visibility): Java'ya özgüdür ve UML'de yaklaşık işareti (`~`) ile gösterilir. Böyle bir üye pakete açıktır: aynı paketteki başka sınıfların nesneleri ona doğrudan erişebilir, başka paketlerdeki sınıfların nesneleri erişemez.

Hocanın deyişiyle "ne yazık ki" Java'da varsayılan kural paket görünürlüğüdür: bir üyenin önüne `public` ya da `private` yazılmazsa üye paket üyesi olarak ele alınır. Bu istenen bir durum değildir. Temel kural: üye alanlar her zaman `private`, metotlar `public` işaretlenir; bir metot doğrudan sınıfın iç işleyişiyle ilgiliyse `private` yapılır.

<!-- BELİRSİZ: protected ve paket görünürlüğünü gösteren slaytın karesi yok; bu bölüm altyazıdan yazıldı. -->

### 9.6 Bilgi gizlemenin pratikteki sınırı

Slayta göre (ekrandan, 01:50:00) bilgi gizleme ilkesi pratikte kusursuz uygulanamaz: bir sınıfın kodundaki değişiklik yalnız o sınıfı değil, onunla ilişkili diğer sınıfları da etkiler. İlkeye ne kadar uyulursa etkilenen sınıf sayısı o kadar azalır ve değişikliği tamamlamanın yükü o kadar hafifler. İki nesne arasında bilgi gizleme uygulanmazsa, bir sınıfın kaynak kodundaki değişiklik o sınıfın iç ayrıntılarına bağımlı başka bir sınıfı olumsuz etkiler ve izlenmesi, düzeltilmesi çok zor hatalara yol açar.

> **Hocanın vurguladığı:** Bilgi gizlemeye uymak için üye alanlar `private`, gerekli erişim metotları ve diğer metotlar `public` tanımlanır. Bu kurala sınavlarda dikkat edilir.

## 10. Erişim metotları: getter ve setter

### 10.1 Adlandırma kuralı

Setter metodu bir üye alanın değerini değiştirir, getter metodu yalnız okur. Bu metotlar belirli bir adlandırma kuralıyla yazılır: önce `get` ya da `set`, ardından alanın adı büyük harfle başlayarak yazılır. `get` ve `set` ise küçük harfle başlar, çünkü Java'da adlar küçük harfle başlar; büyük harfle yalnız sınıf adları başlar. Örneğin `plate` alanının erişim metotları `getPlate` ve `setPlate` olur. Arada boşluk yoktur, tek bir sözcüktür; mantıksal olarak birleşik bir sözcüktür ve ayrı yazılırsa farklı sözcükler olarak algılanır.

### 10.2 İlk tasarım: Car sınıfı

Slayttaki örnek (ekrandan, 01:55:00):

| Car |
|---|
| `- plate : String` |
| `+ getPlate( ) : String` |
| `+ setPlate( String )` |

- `plate` alanı `String` türündedir. `String`'in büyük harfle başlaması onun bir sınıf olduğunu gösterir; dolayısıyla bu alan ilkel olmayan bir alandır. Bütün üye alanlar gibi `private`'tır.
- `getPlate()`: `public`'tir. Getter metodu parametre almaz, çünkü nesne kendi alanlarını bilir; aksi belirtilmedikçe bir nesnenin metotları o nesnenin alanlarıyla çalışır. Plakanın değerini döndürdüğü için iki noktadan sonra dönen tür, `String`, yazılır.
- `setPlate(String)`: alanın değerini değiştirmek için bir parametre alır. Parametre türü alanın türüyle aynı olmalıdır; plaka `String` olduğuna göre parametre de `String` olur. Setter bir şey döndürmez, yalnız atamayı yapar.

Hoca getter'ın neden parametre almadığını bir soru benzetmesiyle açıklıyor: bir öğrenciye "adın ne?" diye sorulduğunda bu mesajın parametresi yoktur, çünkü herkes kendi adını bilir. "Yanında oturan arkadaşının adı ne?" diye sorulursa, yanındaki kişi nesnesine bir başvuru verilmiş olur; bu bir parametredir.

Alanlara erişim izinleri kolayca değiştirilebilir. Örneğin arabanın plakasının değiştirilmesi istenmiyorsa `setPlate` metodu tamamen kaldırılır ya da `private` yapılır; böylece başka türden nesneler bir `Car` nesnesinin plakasını değiştiremez. Bu yüzden kolaya kaçıp alanlar `public` yapılmaz; alanlar `private` yapılır ve gereken getter/setter metotları yazılır.

> **Ek bilgi (derste anlatılmadı):** Şemadaki sınıfın kodu büyük olasılıkla şöyle yazılır (sınıf kodu derste bu hafta yazılmadı, ajan tarafından `java` ile çalıştırılarak denendi):
> `public class Car { private String plate; public String getPlate() { return plate; } public void setPlate(String plate) { this.plate = plate; } }`

## 11. Üyelerin özel durumları: static ve final

Her nesne ayrı bir bireydir; ama bazı durumlarda bu varsayılan davranış istenmez, tersi gerekir.

### 11.1 static üye alanlar

Aynı sınıftan olsalar da her nesnenin durumu farklıdır. Ama bazen belirli bir türün bütün nesnelerinin ortak bir üye alanı paylaşması gerekir (ekrandan, 02:00:00). Slaytta "all" (hepsi) ve "share" (paylaşmak) sözcükleri vurgulanmıştır; `static` kavramının özü budur. Bu durumda alan `static` anahtar sözcüğüyle tanımlanır.

Örnek: üç boyutlu, üçüncü şahıs görünümlü bir araba yarışı oyunu yazılıyor. Arabaların hızlı çizilmesi gerekir ve çizim metodunda her arabanın tekerlekleri çizilir. Gerçekçi bir oyun değildir; kazada bir tekerleğin patlaması ya da kopması modellenmez. Her araba için her seferinde dört tekerlek çizilir. Tekerlek sayısı sıradan bir üye alan olarak tanımlanırsa her `Car` nesnesinin kendi tekerlek sayısı alanı olur; hepsinin değeri aynı olduğu hâlde belleğin farklı yerlerinde durur ve bellek boşa harcanır. Alan bir baytlık bir türle tutulsa bile 100 araba için gereksiz yere 99 kopya saklanmış olur. Global değişken kullanmak yasaktır ve bu derste hiç kullanılmaz. Çözüm, bu alanı `static` yapmaktır; böylece bütün `Car` nesneleri tek bir alanı paylaşır. `static` "ortak paylaşılan" demektir.

`static` bir alana bir nesne üzerinden erişmek gerekmez; sınıf adı üzerinden erişilir: `SınıfAdı.üyeAdı`, örneğin `Car.wheelCount`.

### 11.2 static üye metotlar

Kavram üye metotlar için de hemen hemen aynıdır (ekrandan, 02:05:00). Normalde aynı türden iki nesne aynı mesaja farklı yanıt verir. Ama bazen bir türün bütün nesnelerinin ortak bir davranışı paylaşması gerekir. Bu durumda metot `static` anahtar sözcüğüyle tanımlanır. Böyle metotlara da doğrudan sınıf adıyla erişilir: `SınıfAdı.aMethod()`. `static` bir üyeye nesne üzerinden erişilirse uyarı (warning) alınır; çok önemli değildir, ama doğru yol `SınıfAdı.üyeAdı` gösterimidir.

Hoca burada Türkçe bir benzetme yapıyor: eski bir macera filminde, düşman tarafından aranan kahraman yakalanıp zindana atılmıştır. Kale komutanı onu sorgulamak ister ve muhafız zindana inip "Hanginiz o?" diye sorar. Oradaki bütün esirler "Benim" der: aynı metot çağrısına hepsi aynı yanıtı verir. Benzer biçimde bazı törenlerde bir ad okunduğunda bütün öğrencilerin birlikte ayağa kalkması da aynı soruya aynı davranışla karşılık vermektir. Aynı türden nesnelerin aynı metot çağrısına tamamen aynı davranışı göstermesi isteniyorsa o metot `static` kodlanır: metot adının önüne `static` yazılır.

`static` metotlarla ilgili önemli bir kural vardır: `static` bir metot içinde yalnız `static` üye alanlar ve diğer `static` metotlar kullanılmalıdır. Slayttaki ifadeyle, bir nesnenin `static` metodu içinde o nesnenin yalnız `static` üyeleri kullanılabilir. Sıradan metotlar doğrudan kullanılmamalıdır, çünkü `static` metotlar bir nesne başvurusu olmadan çağrılabilir, sıradan metotlar ise her zaman bir nesne başvurusuna ihtiyaç duyar. Bu yüzden ya `static` metot içinde yalnız `static` üyeler kullanılır ya da metoda sıradan bir nesne parametre olarak verilir; o zaman metot o parametre nesnesinin metotlarını sorunsuz kullanabilir. `static` metot içinde geçici olarak sıradan bir nesne de yaratılabilir; bu nesne yalnız o metotla ilişkili olur ve normal biçimde kullanılır. Hoca bunun kod yazarken gösterileceğini söylüyor.

**Soru:** (Bir öğrencinin sohbetten sorduğu soru) Bu metotlar sınıf adı olmadan, nesne başvurusu üzerinden çağrılabilir mi? **Cevap:** İşin normali sınıf adı üzerinden çağırmaktır. Nesne başvurusu üzerinden çağrılırsa uyarı alınır; uyarı almamak için `static` metotlar doğrudan sınıf adı üzerinden kullanılmalıdır. İlk sınıflar yazıldığında bunun gösterimi yapılacak.

<!-- BELİRSİZ: Altyazıda soru "abstract metotlar sınıf adı olmadan çağrılabilir mi" diye geçiyor; hocanın yanıtı static metotlarla ilgili olduğu için sorunun static metotlar hakkında olduğu varsayıldı. -->

### 11.3 final üye alanlar ve metotlar

Bir üye alanın değerinin nesnenin bütün ömrü boyunca sabit kalması gerekiyorsa alan `final` anahtar sözcüğüyle tanımlanır (ekrandan, 02:10:00). `final` "değeri yalnız bir kez ata ve değiştirme" anlamına gelir. Bu atama genelde nesne yaratılırken yapılır. Örnek: bir araba fabrikada üretilirken, fabrikadan çıkmadan önce şasi numarası şasisine kazınır ve sonradan değiştirilemez. Alanın değeri nesne yaratılırken atanır ve ileride hiçbir zaman değiştirilemez.

`final` üye metotlar da kalıtımla ilgilidir. Kalıtımı bilenler için: `final` metotlar alt sınıflarda yeniden tanımlanamaz (override edilemez). Bu, kalıtım işlendiğinde anlam kazanacak.

Bir üye aynı anda hem `final` hem `static` olabilir; ikisi birbirini dışlamaz. Bir üye alan hem `final` hem `static` ise, yalnız bu durumda alan `public` tanımlanabilir ve erişim metodu gerekmez. Bunun nedeni, böyle alanların evrensel sabitleri modellemek için kullanılmasıdır: pi sayısı, yerçekimi ivmesi `g`, ses hızı ya da ışık hızı gibi. Bu değerler değişmez ve sınıfın her örneği için aynıdır; bu yüzden alan `public` işaretlenebilir. Diğer bütün durumlarda üye alanlar `private` tanımlanır. Bu, 9.4'te sözü edilen istisnadır.

> **Hocanın vurguladığı:** `final` ile `static` birbirine karıştırılmamalıdır. `final`: değeri yalnız bir kez ata (bir kez yaratılır ve değişmez). `static`: ortak kullanım. Hoca Türkçe karşılıklarla düşünüldüğünde ikisinin kolayca karıştırıldığını, bu yüzden amaçlarının iyi öğrenilmesi gerektiğini söylüyor.

> **Ders sonrası not:** Hoca bir yerde "static final member methods" dedi, ama anlattığı kural `final` üye metotlar içindir: `final` metotlar override edilemez.

### 11.4 UML gösterimi

UML sınıf şemalarında bu özellikler süslü parantezlerle gösterilir: süslü parantez içine `final` ya da `static` yazılır; ikisi birden varsa virgülle ayrılır, örneğin `{static, final}`.

<!-- BELİRSİZ: Bu gösterimin örneklendiği slaytın karesi yok; gösterim altyazıdan yazıldı. -->

## 12. Kurucu ve sonlandırıcı metotlar

### 12.1 Kurucu metot

Kurucu (constructor) metot, bir nesne yaratılmak üzereyken programcı tarafından açıkça çalıştırılır (ekrandan, 02:15:00). Kurucular nesnenin üye alanlarına ilk değerleri atamak için kullanılır. Slaytta da yazdığı gibi bu derste kuruculara özellikle önem verilecek.

Bunun nedeni benzersiz tanımlayıcıdır. Aynı türden her nesnenin benzersiz tanımlayıcı değeri farklı olmalıdır; bu yüzden nesneye yaratıldığı anda benzersiz tanımlayıcısı verilmelidir. Basit problemlerde bile kodlanan varlıkların birbirinden ayrılması gerekir. Bu yüzden derste her zaman en az bir parametresi olan, bu parametre de nesnenin benzersiz tanımlayıcısı olan kurucular yazılacak.

> **Hocanın vurguladığı:** Sınavlarda bir UML sınıf şeması verilip sorular bu şemaya göre sorulabilir. Kurucular şemada bilerek gösterilmeyebilir; ama her sınıfın, benzersiz tanımlayıcı alanına ilk değer veren bir kurucusu olduğu bilinmelidir. Sınıfın kaynak kodu istenirse kurucu da yazılmalıdır. Bir soruda bir sınıfın kullanılması gerekiyorsa, o nesne önce ilgili benzersiz tanımlayıcı parametreleriyle kurucu çağrılarak yaratılmalıdır.

### 12.2 Sonlandırıcı metot

Sonlandırıcı (finalizer) metot programcı tarafından değil, bir nesne yok edilmek, yani bellekten silinmek üzereyken JVM tarafından örtük olarak çalıştırılır (ekrandan, 02:20:00). Metodun adı `finalize`'dır; parametre almaz ve bir şey döndürmez. Normalde bu metot çağrılmaz. C ve C++'tan farklı olarak Java programcıları çoğunlukla bellek yönetimiyle uğraşmak zorunda değildir; bu iş JVM tarafından kendiliğinden yapılır. Bu yüzden derste sonlandırıcı metotlar ayrıca işlenmeyecek.

Hoca yine de birkaç şey ekliyor. Bir sonlandırıcının çalıştığını görmek zordur, çünkü bellek yönetimi çöp toplayıcı (garbage collector) süreciyle birlikte yürür. Örneğin bir kayıt silindiğinde o kayıt nesnesinin bellekte kalmasına gerek yoktur. Ama çöp toplayıcı nesneyi hemen silmez, yalnız silinmeye uygun diye işaretler. Ayrılmış sistem belleği azalmaya başladığında JVM çöp toplayıcıyı çalıştırır; çöp toplayıcı belleği dolaşır ve gereksiz nesneleri o anda gerçekten siler. Hoca bir Java programına ayrılan varsayılan belleğin 256 MB olduğunu, bunun çok olduğunu, belleği doldurmak için belki bir milyon nesne yaratıp silmek gerektiğini ve bunun da kesin olmadığını söylüyor. Bir sonlandırıcı yazılacaksa adının `finalize` olduğu bilinmeli; içine istenen kod yazılabilir.

> **Ders sonrası not:** Güncel JVM'lerde varsayılan en büyük yığın (heap) boyutu sabit 256 MB değildir; büyük olasılıkla makinedeki fiziksel belleğin dörtte biri kadardır ve `-Xmx` seçeneğiyle değiştirilebilir. Ayrıca `finalize` metodu büyük olasılıkla Java 9'dan beri kullanımdan kaldırılmış (deprecated) olarak işaretlidir; derste de bu metodun yazılmayacağı söylendi.

### 12.3 Kuruculara ilişkin kurallar

Slayttaki kurallar (ekrandan, 02:25:00):

- Kurucular `public`'tir. Kurucu nesne yaratmak için kullanılır; `public` değilse çağrılamaz ve o sınıftan hiç nesne yaratılamaz. `private` kurucular çok seyrek, özel durumlarda gerekebilir.
- Kurucunun adı sınıfın adıyla aynıdır; bu yüzden büyük harfle başlar.
- Kurucu bir nesne yaratmak için kullanılsa da gövdesine `return` komutu yazılmaz ve kurucuya dönüş türü verilmez. Sıradan bir metot bir şey döndürmüyorsa `void` yazılır; kurucuda `return` olmadığı gibi `void` de yazılmaz.
- `final` üye alanlara değer atamak için en uygun yer kurucudur.
- Kurucular `new` anahtar sözcüğüyle çağrılır:

```java
kitt = new Car();
```

`kitt` bir `Car` nesnesidir. Onu yaratmak için büyük `C` ile yazılan `Car` kurucusu çağrılır. Bu kurucunun parametresi yoktur; bellekten o türde bir nesne ayırır ve `return` yazılmadığı hâlde onu döndürür. Ayrıca `new` kullanılır ve sonuç bir atamayla değişkene verilir. Parametresiz kurucu yalnız konuya girişte kullanılan, aslında seyrek bir durumdur; normalde kurucuya plaka numarası gibi bilgiler verilir.

Parametresiz kurucuya varsayılan kurucu (default constructor) denir. Bir sınıfta hiç kurucu yazılmazsa Java derleyicisi kaynak koda değil, `.class` dosyasına kendiliğinden bir varsayılan kurucu ekler.

Hoca kurucuların Türkçe adlarına da değiniyor: İngilizcede tek bir ad vardır, constructor; bütün nesneye yönelik dillerde böyle denir. Sonlandırıcı için C++'ta "destructor", Java'da "finalizer" denir. Türkçede "ilklendirici", "yapılandırıcı" ya da "kurucu" denebilir; hoca ses benzerliği nedeniyle (constructor - kurucu) "kurucu" demeyi tercih ediyor.

### 12.4 Nesnenin örneklenmesi

Bir nesneyi yalnız tanımlamak onu kullanmak için yetmez; kurucusu çalıştırılarak örneklenmesi (instantiate) gerekir (ekrandan, 02:30:00). Sıralama şemasında `kitt : Car` nesnesi altı çizili olarak bir dikdörtgende gösterilir, yaşam çizgisi başlar ve nesne yaratılırken etkin olur. Gelen okun üstünde `new` yazması, kurucunun çalıştığını gösterir. Sıradan metot çağrılarında okun üstüne metot adı yazılır; kurucu çağrısında `new` yazmak yeterlidir. Dikdörtgenin sonunda kurucu biter ve kesikli okla döner.

```text
          kitt : Car      (altı çizili)
              :
   new  ---->[ ]
             [ ]
   <- - - - -[ ]
```

Kodda nesnenin nerede yaratıldığına göre iki olasılık vardır. Sınıflar da `public` ya da `private` işaretlenebilir, ama o sınıftan nesne yaratabilmek istendiği için çoğunlukla `public` yapılır.

Birinci durumda nesne bir sınıfın üye alanıdır (ekrandan, 02:30:00):

```java
public class AClass {
   private Car kitt;

   someMethod( ) {
      kitt = new Car();
   }
}
```

Önce `private Car kitt;` ile üye alan tanımlanır (sözcük sırası böyledir). Sonra sınıfın herhangi bir metodunda ya da kurucusunda bu alana `kitt = new Car();` ile değer verilir. Her iki durumda da `kitt` sınıfın bir üye alanıdır.

İkinci durumda nesne geçici bir nesne/değişkendir:

```java
public class AnotherClass {
   someMethod( ) {
      Car kitt = new Car();
   }
}
```

Burada sınıfın `kitt` adlı bir üye alanı yoktur; nesne bir metodun içinde aynı satırda hem tanımlanır hem yaratılır. Hoca, bir sıralama şemasının bu iki durumu büyük olasılıkla ayırt edemeyeceğini, ama nesnenin bu iki biçimde örneklenebileceğinin bilinmesi gerektiğini söylüyor.

> **Ders sonrası not:** Slayttaki `someMethod( )` tanımlarında dönüş türü yok; bu biçimde Java'da derlenmez. Gerçek kodda örneğin `void someMethod() { ... }` yazılmalıdır. İki örnek, `void` eklenip `Car` sınıfıyla birlikte `java` ile çalıştırılarak denendi.

### 12.5 Kurucu aşırı yüklemesi

Daha önce söylendiği gibi varsayılan kurucu parametresiz kurucudur ve programcı hiç kurucu yazmazsa JVM/derleyici onu örtük olarak tanımlar. Ama bu derste yeterli olmayacak; bir ya da birden çok parametreli kurucu yazılacak. Parametreler önemli üye alanlara, özellikle benzersiz tanımlayıcılara ilk değer vermek için kullanılır.

Programcı parametreli bir kurucuyu açıkça yazarsa varsayılan kurucu eklenmez. Hem varsayılan hem varsayılan olmayan kurucunun aynı sınıfta bulunması isteniyorsa ikisi de açıkça yazılır; bu hata ya da uyarı vermez. Ama olağan iş mantığı çoğunlukla parametreli kurucu gerektirir.

Aynı adı taşıyan (kurucunun adı sınıf adıyla aynı olmak zorunda olduğu için) ama parametre sayısı ve/veya parametre türleri farklı birden çok kurucu yazılabilir. Buna aşırı yükleme (overloading), özel olarak kurucu aşırı yüklemesi (constructor overloading) denir. Sıradan metotlar da aşırı yüklenebilir; bu konular sonraki haftalarda işlenecek.

> **Ek bilgi (derste anlatılmadı):** Aşırı yüklenmiş kurucular arasında derleyici, çağrıdaki argümanların sayısına ve türlerine bakarak hangisinin çalışacağını derleme sırasında seçer. Örneğin `new Car()` parametresiz kurucuyu, `new Car("...")` ise `String` parametreli kurucuyu çağırır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:31:01): Pencereden bakınca gördüğünüz belirli bir arabanın öznitelikleri neler olabilir? Bunlardan hangisi benzersiz tanımlayıcıdır?

> **Çözüm (derste verildi):** Model, plaka, renk, yaptığı kilometre, sahibi, fiyatı vb. Plaka benzersiz tanımlayıcıdır, çünkü her arabanın plakası farklıdır ve aynı türden nesneleri birbirinden ayırır. Hangi özniteliklerin kodlanacağı probleme bağlıdır: araç tescil sisteminde marka, model, yıl; otopark uygulamasında giriş-çıkış zamanı ve saatlik ücret.

**Soru 2** (ekrandan, 01:20:00): Aşağıdaki çağrının UML sıralama şemasını çizip yorumlayın.

```java
kitt.getPlate();
```

> **Çözüm (derste verildi):** Solda türü bilinmeyen bir `client` nesnesi, sağda altı çizili `kitt : Car` nesnesi çizilir; ikisinin altında kesikli yaşam çizgileri vardır. `client` etkin durumdadır ve `kitt`'e dolu uçlu bir okla `getPlate()` mesajını gönderir. `kitt`'in yaşam çizgisinde metodun çalıştığı süre bir dikdörtgenle gösterilir. Dönüş kesikli bir okla çizilir ve üstüne isteğe bağlı olarak `plate` yazılır. Şemada aşağı inmek zamanın ilerlemesidir. `getPlate` `public` olduğu için her istemci bu mesajı gönderebilir.

**Soru 3** (ekrandan, 01:25:00): Slayttaki paket yapısında (`package1` içinde `ClassA`, `ClassB` ve `package2`; `package2` içinde `ClassC`) yalnız `import package1.*;` yazan bir sınıf `ClassC`'yi kullanabilir mi?

> **Çözüm (derste verildi):** Kullanamaz. Yıldız gösterimi alt paketleri kapsamaz. `ClassC` için ayrıca `import package1.package2.ClassC;` ya da `import package1.package2.*;` yazılmalıdır.

**Soru 4** (ekrandan, 01:55:00): `Car` sınıfının plakası nesne yaratıldıktan sonra başka türden nesneler tarafından değiştirilememelidir. Şemada (`- plate : String`, `+ getPlate() : String`, `+ setPlate(String)`) ne değişmelidir?

> **Çözüm (derste verildi):** `setPlate` metodu tamamen kaldırılır ya da `private` yapılır. Alan zaten `private` olduğu için başka türden nesneler plakayı doğrudan değiştiremez; yalnız `getPlate` ile okuyabilir.

**Soru 5** (derste sözlü, 02:09:06): Bir öğrencinin sohbetten sorduğu soru: `static` metotlar nesne başvurusu yerine sınıf adı üzerinden çağrılabilir mi?

> **Çözüm (derste verildi):** Evet; doğru yol budur: `SınıfAdı.metot()`. Nesne başvurusu üzerinden çağrılırsa derleyici uyarı verir.

<!-- BELİRSİZ: Soru 5'in altyazıdaki metni "abstract metotlar" diye geçiyor; hocanın yanıtına göre static metotlar olarak yazıldı. -->

## Dersin Toparlaması

Bu derste nesneye yönelik programlamanın temel yapı taşları kuruldu. Nesne gerçek dünyadaki bir varlığın programdaki karşılığıdır; verisi üye alanlarda, davranışı üye metotlarda durur ve kapsülleme ilkesine göre veriye yalnız metotlar üzerinden erişilir. Sınıf bu nesnelerin kalıbıdır; her nesne ayrı bir bireydir, durumları farklı olduğu için aynı mesaja farklı yanıt verebilir. Bilgi gizleme ilkesi gereği üye alanlar `private`, erişim metotları (`getPlate`, `setPlate` gibi) `public` yazılır. Paketler sınıfları gruplar, `import` ile kullanılır. `static` ortak paylaşımı, `final` tek seferlik atamayı anlatır ve yalnız `static final` alanlar `public` olabilir. Kurucular nesneyi `new` ile yaratır ve özellikle benzersiz tanımlayıcıya ilk değer vermek için kullanılır. Bütün bu kavramlar UML sınıf şemalarında (üç bölmeli dikdörtgen, `+`/`-`/`#`/`~`, `{static}`, `{final}`) ve sıralama şemalarında (altı çizili nesne, yaşam çizgisi, mesaj okları, `new`) gösterildi.

Hoca bir sonraki derste denetim akışından (control flow) devam edileceğini, ardından ilk sınıfın ayrıntılı olarak tasarlanıp kodlanacağını ve deneneceğini söyledi; kurucu aşırı yüklemesi ve metot aşırı yüklemesi de sonraki haftalarda ayrıntılandırılacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
