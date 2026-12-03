# Ders 2 Genişletilmiş Notu: Sınıflar, Nesneler ve Üyeler: Kapsülleme, Paketler, Görünürlük, static/final, Kurucular ve main

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Java'nın çalışma modeli ve araçlar (tekrar)
- 2. Nesne, öznitelik, metot ve kapsülleme
- 3. Sınıf kavramı
- 4. İlkel ve ilkel olmayan öznitelikler
- 5. Terminoloji ve UML gösterimi
- 6. Her nesne ayrı bir bireydir
- 7. Nesnelere mesaj göndermek ve üye erişimi
- 8. Paketler
- 9. Görünürlük kuralları ve bilgi gizleme
- 10. Erişim belirleyiciler ve UML sınıf şeması
- 11. Bilgi gizleme pratikte ve erişim metotları
- 12. Üyelerin özel durumları: static ve final
- 13. İlk kod örneği: Car sınıfı
- 14. Kurucu ve sonlandırıcı metotlar
- 15. Nesne yaratmak: new ve iki kodlama biçimi
- 16. this anahtar sözcüğü, varsayılan kurucu ve aşırı yükleme
- 17. main metodu ve Car örneğinin çalışması
- Örnek Sorular

## 1. Java'nın çalışma modeli ve araçlar (tekrar)

Ders İngilizce yürütülüyor ve önceki dersin kısa bir tekrarıyla başlıyor. Ekranda dersin konu listesi görünüyor: Java'ya genel bakış, nesneler ve sınıflar, UML sınıf şemaları, nesne durumu ve metotlar, ilkel türler ve sarmalayıcılar, nesne ve sınıf ilişkileri, UML etkileşim (sıralama) şemaları, kalıtım ve soyut sınıflar, arayüzler, çok biçimlilik, enum sınıfları, generic sınıflar, istisna yönetimi, tür dönüştürme, dosyalar ve akışlar, iç sınıflar ve çoklu iş parçacığı (ekrandan, 00:05:00).

Java yorumlanan bir dil olarak anlatılıyor. Süreç iki adımlıdır. İlk adımda kaynak kod derleyiciye verilir. Derleyici, Java'da `.class` uzantılı bir derlenmiş kod üretir. İkinci adımda Java Sanal Makinesi (JVM) devreye girer. JVM bir yorumlayıcıdır: derlenmiş kodu girdi olarak alır, işlemcinin çalıştırabileceği biçime dönüştürür ve işletim sistemi üzerinde çalıştırır. Derleyici `javac.exe`, sanal makine `java.exe` programıdır. Hocanın genellemesiyle, yorumlanan her dilde derleyici ile yorumlayıcı ayrı parçalardır: derleyici kaynak kodu derlenmiş koda, yorumlayıcı da derlenmiş kodu işlemcide çalışan koda çevirir.

> **Ek bilgi (derste anlatılmadı):** Java derleyicisinin ürettiği `.class` dosyası makine kodu değil, platformdan bağımsız bayt kodudur (bytecode). Güncel JVM'ler bu bayt kodunu yalnız yorumlamaz, sık çalışan kısımları çalışma anında makine koduna derler (JIT derleme).

Derste Java'nın güncel sürümü ve standart geliştirme kiti (Standard Edition JDK) kullanılacak; bu dersin amaçları için yeterli. Kod yazmak için Eclipse öneriliyor. NetBeans ve IntelliJ gibi başka editörler de kullanılabilir; önemli olan birini seçip kodlarla denemeler yapmak. Hoca, dersin sayfasına yüklediği kaynak kodları indirip Eclipse'te açarak slaytlarla birlikte denemeyi öneriyor. UML, nesneye yönelik programları tasarlamak için kullanılan bir modelleme dili olarak hatırlatılıyor; açık kaynak UML araçlarından biri olarak Violet UML anılıyor.

## 2. Nesne, öznitelik, metot ve kapsülleme

Nesneye yönelik programlamanın merkezinde nesne kavramı vardır. Slaytta bir nesne, ortasında "Data" yazan, çevresi dört "Method" diliminden oluşan bir daire olarak çiziliyor (ekrandan, 00:15:00). Bu çizim şunu anlatır: nesnenin içinde veri vardır ve bu veriyi işlemek için kullanılan metotlar verinin çevresini sarar.

Slayttaki tanımlar şöyledir:

- Nesne programın temel öğesidir; öznitelikler ve görevler içerir.
- Nesne yaklaşık olarak bir gerçek dünya varlığıdır.
- Bir nesnenin öznitelikleri, o varlık hakkındaki verilerdir.
- Görevler, eylemler ve metotlar aynı şeydir. Metotlar fonksiyonlara benzer; her metot nesnenin her özniteliğine ve kendisine verilen parametrelere erişebilir, ama bunun birçok kuralı vardır ve dersin amacı bu kuralları öğrenmektir.

Nesneye yönelik bir program tasarlanırken gerçek dünyadaki varlıklar nesne olarak düşünülür. Hocanın örneği arabadır. Arabalarla ilgili bir kod yazılıyorsa araba bir nesne olabilir. Kapı sayısı (örneğin dört) ve depoya konan yakıt miktarı bu nesnenin verisi olabilir. Arabanın yapabildiği işler ise metotlardır: hızlanmak, fren yapıp yavaşlamak, arabayı çalıştırmak, durdurmak. Yani bir nesne tasarlanırken "bu nesne hangi eylemleri yapabilir?" diye sorulur; bu eylemler metot, varlıkla ilgili bilgiler de öznitelik (veri) olur. Metotlar ayrıca nesnenin verisine erişmeyi sağlar.

Slaytın sağ tarafında kapsülleme (encapsulation) tanımı yer alıyor: nesnenin verisi ile metotları birbirinden ayrılamaz; veriye metotlar üzerinden erişilir (ekrandan, 00:15:00). Veri ve metotlar aynı varlığın içinde birlikte paketlenmiştir. Bir nesnenin verisine erişmek isteyen, o nesnenin metotlarını kullanmak zorundadır.

## 3. Sınıf kavramı

Nesne, gerçek dünya varlığının program çalışırken bilgisayarın belleğindeki temsilidir. Peki nesneler nasıl yaratılır? Bunun için sınıf (class) kullanılır. Sınıf bir şablondur.

Hocanın benzetmesi: bir araba üretmek isteyen kişi önce kâğıt kalemle bir taslak çizer. Taslakta arabanın dört kapılı, kırmızı ve üstü açılır olacağı yazılır. Bu taslak arabanın şablonudur, yani sınıftır. Taslağa göre üretilen gerçek araba ise nesnedir. Nesneler sınıfa göre yaratılır; sınıf, nesnenin sahip olacağı bütün verileri ve metotları, yani kurallarını belirler. Slayttaki ikinci benzetme: sınıf kurabiye kalıbı, nesneler kurabiyelerdir (ekrandan, 00:20:00). Slayt ayrıca programın sınıflar olarak kodlandığını, asıl işi ise nesnelerin yaptığını belirtiyor.

Java'da sınıf şöyle yazılır (ekrandan, 00:20:00):

```java
class myClass {
   //program code
}
```

`class` anahtar sözcüğü küçük harfle yazılır, ardından sınıfın adı gelir. Süslü parantezlerin içine sınıfın bütün kodu, yani hem veri öznitelikleri hem metotlar yazılır.

Belirli bir araba nesnesinin öznitelikleri plaka numarası, rengi, modeli, üretim yılı ve kimlik numarası olabilir. Eylemleri hızlanmak, yavaşlamak, çalıştırmak, durdurmak ya da satmaktır. Bunların hepsi nesnenin içinde kapsüllenmiştir ve hepsini sınıf tanımlar. Bu nedenle sınıf, nesnelerin özniteliklerini ve metotlarını tanımlayan program kodudur. Bir programda istenen sayıda sınıf yazılabilir. Java'nın çekirdek kütüphanelerinde hazır tanımlanmış birçok sınıf vardır; programcı ya kendi sınıfını yazar ya da Java'nın sınıflarını kullanıp genişletir.

## 4. İlkel ve ilkel olmayan öznitelikler

Bir nesnenin öznitelikleri, yani veri üyeleri kavramsal olarak iki gruba ayrılır (ekrandan, 00:25:00):

- İlkel (primitive) öznitelikler: tek bir bilgi birimi; tam sayılar, gerçel sayılar ve mantıksal değerler gibi. `int`, `float`, `double`, `boolean` bu gruptadır. Bunlar birinci sınıfta C dilinde öğrenilen türlerdir.
- İlkel olmayan (non-primitive) öznitelikler: herhangi bir sayıda sınıftan herhangi bir sayıda nesne. Yani bir sınıf da bir veri özniteliğinin türü olabilir. Bu konu ileride ayrıntılı işlenecek.

## 5. Terminoloji ve UML gösterimi

### 5.1 Terimler

Farklı kitaplar ve kaynaklar aynı kavramlar için farklı adlar kullanır. Derste geçen eşdeğer terimler şunlardır:

- Nesnenin verisi: üye alan (member field), alan (field) ya da öznitelik (attribute).
- Bir nesnenin bütün özniteliklerinin o andaki değerlerinin kümesi: durum (state).
- Görev, eylem, fonksiyon, metot, üye metot (member method): hepsi aynıdır.
- Bir sınıfın ya da nesnenin üyeleri: üye metotlar ve üye alanlar.
- Sınıf: tür (type). Nesneler sınıfa göre yaratıldığı için o nesnenin türü o sınıftır.
- Bir sınıftan yaratılan nesne, o sınıfın örneğidir (instance). `C` sınıfından bir nesne için "`C` sınıfının örneği" denir.

Hoca derste veriler için "üye alan", metotlar için "üye metot", nesnelerin türü için "sınıf", bir sınıfın nesnesi için de "sınıfın örneği" terimlerini kullanacağını söylüyor.

### 5.2 UML'de sınıf ve nesne

UML'de bir sınıf, içine adı yazılmış bir dikdörtgenle gösterilir. Bir nesne de dikdörtgenle gösterilir, ama içine önce nesnenin adı, sonra iki nokta üst üste ve nesnenin türü yazılır; örneğin `kitt : Car`. Nesneye bir ad verilmesi, bunun `Car` sınıfının belirli bir örneği olduğunu gösterir; aynı sınıfın başka örnekleri de olabilir.

### 5.3 UML şema türleri

İki tür UML şeması kullanılacak. Birincisi sınıf şemasıdır; sınıfları ve aralarındaki ilişkileri gösterir. İkincisi etkileşim şemalarıdır. Slayta göre iki tür etkileşim şeması vardır: sıralama (sequence) şemaları ve işbirliği (collaboration) şemaları. Derste sıralama şemaları çizilecek; slayta göre "etkileşim" ve "sıralama" sözcükleri birbirinin yerine kullanılabilir (ekrandan, 00:30:00). Sıralama şemaları, program çalışırken nesnelerin ve kullanıcının nasıl etkileştiğini adım adım izlemeyi sağlar.

## 6. Her nesne ayrı bir bireydir

Bir sınıftan her nesne yaratıldığında o varlığın farklı bir örneği ortaya çıkar. `Car` sınıfı bir şablondur: kaç kapı olacağını, arabayla hangi eylemlerin yapılabileceğini söyler. Bu şablondan yaratılan her nesne ayrı bir bireydir.

Aynı türden iki nesnenin öznitelik türleri aynıdır, ama özniteliklerin değerleri farklıdır. Örneğin birinci arabanın rengi mavi, ikincisininki kırmızı olabilir. Bu yüzden iki nesnenin durumu farklıdır. Durum, bütün öznitelik değerlerinin bir aradaki hâlidir; tek bir özniteliğin değeri değişse bile nesnenin durumu değişir.

İki nesnenin durumu tamamen aynı olsa bile Java'da bunlar bellekte farklı yerlerde tutulur ve her birinin benzersiz bir tanımlayıcısı vardır. Gerçek hayatta da sokakta giden iki arabanın modeli ve rengi aynı olabilir, ama plakaları farklıdır.

Durumları farklı olduğu için, aynı türden iki nesne aynı mesaja, yani aynı metot çağrısına farklı yanıt verebilir. Metotlar aynıdır ama taşıdıkları veri farklıdır. Çağrılan metodun parametreleri varsa, farklı parametre değerleri de sonucu değiştirir; parametreler ile nesnedeki verinin birlikte farkı, farklı yanıtlar doğurur.

## 7. Nesnelere mesaj göndermek ve üye erişimi

Nesneye yönelik bir dilde bir nesnenin metodunu çağırmaya "nesneye mesaj göndermek" denir. Program çalışırken her nesne bellekte farklı bir yerdedir ve nesneler birbirlerinin metotlarını çağırır. Hocanın örneği: bellekte bir insan nesnesi ve bir araba nesnesi olsun. İnsan nesnesi araba nesnesine sahiptir ve onun "arabayı çalıştır" metodunu çağırabilir. Araba nesnesi de belki insan nesnesinin satma ya da tescil ettirme ile ilgili bir metodunu çağırır. Bir nesne başka bir nesnenin metodunu çağırdığında ona mesaj göndermiş olur.

Slayta göre bir nesneye iki nedenle mesaj gönderilir: o nesneye bir iş yaptırmak ya da o nesnenin bir üyesine erişmek (ekrandan, 00:40:00).

Üye alana iki amaçla erişilir:

- Değerini değiştirmek (setting).
- Değerini okumak (getting).

Bu iş için her veri özniteliğine bir getter ve bir setter metodu yazılır.

Üye metoda ise bir metodu, gerekirse parametrelerle çalıştırmak için erişilir. Slayta göre metot çağırmak C'de fonksiyon çağırmaya benzer; ancak aksi belirtilmedikçe bir nesnenin metodu o nesnenin üyeleriyle çalışır. "Aksi nasıl olabilir?" sorusunun cevabı, nesneler arasındaki ilişki türleri öğrenilince verilecek (ekrandan, 00:40:00). Getter ve setter dışında nesnenin temel işleviyle ilgili metotlar da olabilir; araba için insanları bir yerden başka bir yere taşımak, arabayı çalıştırmak ya da durdurmak böyle işlevlerdir.

Slayttaki örnekte bir `client` nesnesi `kitt` nesnesinin `getPlate` metodunu çağırıyor. `client` nesnesinin türü `Person`, `kitt` nesnesinin türü `Car`'dır (şemada `client` için tür yazılmamış). `kitt` nesnesi plaka numarasını bir `String` olarak geri döndürür. Bir metot çağrısı nesne adı, nokta ve metot adıyla gösterilir: `kitt.getPlate()`.

## 8. Paketler

Programlama dillerinde yazılan kod, yani sınıflar, kategorilere ayrılarak düzenlenir ve derlenir. Slayta göre sınıflar paket (package) adı verilen soyut kapsayıcılarda toplanır; amaç, ortak bir amaç için kullanılan sınıfları gruplamaktır (ekrandan, 00:45:00). Bütün sınıflar tek bir klasöre konursa aynı adlı iki sınıf çakışır. Farklı amaçlar için farklı klasörler kullanılırsa aynı adlı sınıflar da bulunabilir.

Slayttaki paket yapısı (ekrandan, 00:45:00):

```text
package1
├── ClassA
├── ClassB
└── package2
    └── ClassC
```

Bir paketteki sınıfları kodda kullanmak için `import` deyimi yazılır:

```java
import package1.ClassA;
import package1.*;
import package1.package2.*;
```

Birinci satır `package1` içindeki `ClassA` sınıfını tek başına içe aktarır; `ClassB` için ayrıca `import package1.ClassB;` yazılabilir. İkinci satır derleyiciye `package1` altındaki her şeyi almak istendiğini söyler. Ancak slaytta altı çizili olarak belirtildiği gibi, `package1` içe aktarıldığında `package2`'nin sınıfları dahil olmaz. Bunun için üçüncü satır gerekir.

Slaytta farklı paketlerdeki farklı sınıfların aynı adı taşıyabileceği ve bunun çakışma doğurmadığı da gösteriliyor: `java.io.File` ve `com.fileWizard.File`. Ayrıca dosya yolu paket hiyerarşisini yansıtmalıdır: `com.fileWizard.File` → `com\fileWizard\File.java` (ekrandan, 00:45:00).

Konuyla ilgili iki öğrenci sorusu soruldu.

**Soru:** `package1` içe aktarıldığında `package2`'nin sınıfları neden dahil edilmiyor?
**Cevap:** `import package1.*;` yazıldığında derleyici yalnız `package1` klasörünün hemen altındaki `.java` dosyalarına bakar. `package2` bir dosya değil, ayrı bir klasördür; derleyici onun içine inmez. Derlendikten sonra her sınıf bir `.class` dosyası olur. `package2` altındakileri almak için derleyiciye açıkça `import package1.package2.*;` yazmak gerekir.

**Soru:** `package2` içinde de `ClassA` adlı bir sınıf olabilir mi?
**Cevap:** Evet, paketlerin amacı budur. Nesneye yönelik dillerde aynı adlı sınıflar olabilir. Aynı paket içinde bulunamazlar, farklı paketlerde olmaları gerekir. Kodda hangi sınıfın kullanıldığı tam konumuyla belirtildiği sürece ikisi de kullanılabilir.

## 9. Görünürlük kuralları ve bilgi gizleme

Nesneler birbirine mesaj gönderir, yani birbirlerinin metotlarını çağırır. Bu erişimin sınırlarını görünürlük kuralları belirler. Slayttaki kurallar şunlardır (ekrandan, 00:55:00):

- Bir nesne kendi bütün üyelerine ve aynı sınıftan (türden) diğer nesnelerin bütün üyelerine erişebilir.
- Ancak bir nesnenin bazı üyeleri, farklı türden nesnelerin erişemeyeceği biçimde gizlenebilir.
- Bilgi gizleme ilkesi: bir nesnenin iç işleyişiyle ilgili üyeleri farklı türden nesnelerden gizlenir; böylece bir nesne, başka bir nesneyi kullanmak için onun iç ayrıntılarını bilmek zorunda kalmaz.

Bir metot `private` tanımlanırsa nesnenin dışından gizlenir; `public` tanımlanırsa dışarıdan görünür. Aynısı üye alanlar için de geçerlidir: `public` bir alana nesnenin dışından erişilebilir, `private` bir alana yalnız nesnenin metotları üzerinden erişilebilir. Buna bilgi gizleme (information hiding) denir.

Nesneye yönelik programlamanın bir amacı nesnelerin karmaşıklığını gizlemektir. Hocanın ilk benzetmesi televizyondur. Televizyonu açıp kapatmak için kumanda kullanılır ve yalnız açma-kapama tuşları görülür; tuşa basınca cihazın içinde neler olduğu görülmez. Arayüz, arkasındaki karmaşıklığı gizler. Slayttaki ayrıntı: televizyon izlemek için kumandadaki güç, ses ve kanal tuşlarının evrensel işaretlerini bilmek yeterlidir; televizyonun içinde katot ışın tüpü olduğunu bilmek gerekmez. Üstelik LCD, plazma gibi yeni teknolojilerle üretilen televizyonlar için kullanıcının yeniden eğitilmesi de gerekmez (ekrandan, 00:55:00).

İkinci benzetme: bir arkadaş sizden borç para istiyor. Cüzdanınızı açıp ona parayı verirsiniz ya da vermezsiniz, ama maaşınızı ya da kart şifrenizi söylemeniz gerekmez. Paranızı nerede tuttuğunuzu, nereden kazandığınızı anlatmadan yalnız parayı verirsiniz. Kod tasarımında da yalnız dışarıdan önemli olan üyeler `public` yapılır, geri kalan her şey `private` tanımlanır.

## 10. Erişim belirleyiciler ve UML sınıf şeması

Arada verilen moladan sonra ders görünürlük konusuyla sürüyor. Bilginin görünürlüğünü sağlamak için erişim belirleyiciler (access modifiers) vardır. Bir nesnede iki tür üye olduğu hatırlatılıyor: üye alanlar ve üye metotlar. Erişim belirleyiciler ikisi için de kullanılabilir.

Slayttaki tanımlar (ekrandan, 01:00:00):

- `public`: public üyelere erişimde hiçbir kısıtlama yoktur.
- `private`: farklı türden nesneler birbirlerinin private üyelerine erişemez.

UML'de bir sınıf üç bölümlü bir dikdörtgenle gösterilir. Üst bölümde sınıfın adı, ikinci bölümde üye alanlar, üçüncü bölümde üye metotlar yer alır. Slayttaki genel şema (ekrandan, 01:00:00):

```text
ClassName
------------------------------------------------------------
- aPrivateField : TypeOfField
------------------------------------------------------------
+ aPublicVoidMethod( )
+ aPublicMethod( ) : ReturnType
+ aMethodWithOneParameter( param1 : Param1Type )
+ manyParameteredMethod( param1 : P1Type, param2 : P2Type )
```

İkinci bölümde önce alanın adı, sonra iki nokta üst üste ve alanın türü yazılır. Her veri özniteliğinin bir türü vardır: `int`, `double`, `float` gibi ilkel bir tür ya da bir sınıf gibi ilkel olmayan bir tür. Alan adının önündeki eksi (`-`) işareti alanın `private` olduğunu gösterir. Private bir alanın değerine farklı türden nesneler doğrudan erişemez; değere ancak o nesnenin metotları üzerinden ulaşılır. Bir alan `public` de tanımlanabilirdi, ama o zaman nesnenin kendisi dışındaki her nesne bu veriye erişebilirdi. Amaç, diğer nesnelerin alana yalnız o nesnenin metotları aracılığıyla erişmesidir.

Üçüncü bölümde metotların önündeki artı (`+`) işareti onların `public` olduğunu gösterir. Metotlarda parametreler `ad : Tür`, dönüş türü de parantezden sonra `: DönüşTürü` biçiminde yazılır.

Slayta göre ayrıca şu iki belirleyici vardır, ancak şimdilik bunlardan sorumlu olunmuyor:

- `protected` (UML'de `#`): kalıtımla ilgilidir; paket ve alt sınıflar tarafından görülebilir. Kalıtım konusunda işlenecek.
- Paket (package, UML'de `~`): yalnız aynı paketteki, yani aynı klasördeki nesnelerden görülebilir. Java'da varsayılan kuraldır.

Bu ve sonraki derslerin örneklerinde `public` ve `private` kullanılacağı için şimdilik bu ikisine odaklanılması isteniyor.

<!-- BELİRSİZ: altyazıda protected için "S sign" deniyor; slaytta işaret "#" olarak görünüyor, slayttaki işaret alındı. -->

## 11. Bilgi gizleme pratikte ve erişim metotları

Slayta göre bilgi gizleme ilkesi pratikte kusursuz uygulanamaz (ekrandan, 01:15:00). Bir sınıfın kodundaki bir değişiklik yalnız o sınıfı değil, onunla ilişkili diğer sınıfları da etkiler. İlkeye ne kadar uyulursa, değişiklikten etkilenen sınıf sayısı azaldığı için değişikliği tamamlama yükü de o kadar azalır.

Bu ilkeye uyulmazsa ileride sorun çıkar. Örneğin bütün üye alanlar `public` tanımlanırsa diğer nesneler bu verilere erişebilir. Programdaki sınıf ve nesne sayısı arttıkça nesneler birbirlerinin public alanlarına kolayca erişip değerlerini değiştirebilir ve kod başta planlanandan farklı davranabilir. Bu yüzden üye alanlar hemen her zaman `private` tanımlanmalıdır.

> **Hocanın vurgusu:** Bu derste üye alanların `private` tanımlanması ve her üye alan için setter ve getter metotlarının yazılması isteniyor. Bu kurala uyulmayan kodlar hatalı sayılıyor.

Bilgi gizleme ilkesine uymak için slayttaki iki kural (ekrandan, 01:15:00):

- Üye alanlar `private` tanımlanır.
- Gerekli erişim metotları `public` tanımlanır.

Erişim metotları (accessors):

- Setter metodu: bir nesnenin üye alanının değerini değiştirmek için kullanılır.
- Getter metodu: bir nesnenin üye alanının değerini okumak için kullanılır.
- Adlandırma kuralı: `getMember`, `setMember`.

Slayttaki örnek bir `Car` sınıfıdır. Tek üye alanı `plate`'tir; türü `String`, erişimi `private`. İki metodu vardır: `getPlate` ve `setPlate`, ikisi de `public`. Plakanın değerini okumak için `getPlate`, değiştirmek için `setPlate` kullanılmalıdır.

Hoca burada o ana kadar öğrenilenleri özetliyor: sınıf ve nesne kavramları, nesnelerin sınıflardan yaratılması, her nesnenin kendi durumu olan ayrı bir birey olması, bilgi gizleme için `public` ve `private` erişim belirleyicileri ve private alanlara nesnenin metotlarıyla erişilmesi.

## 12. Üyelerin özel durumları: static ve final

### 12.1 static üye alanlar

`static` anahtar sözcüğü hem üye alanlar hem üye metotlar için kullanılabilir. Her nesne ayrı bir varlıktır; her nesnenin alanları kendi içinde kapsüllenmiştir ve bellekte farklı yerlerde durur. Peki aynı sınıftan yaratılan bütün nesnelerde ortak bir alan isteniyorsa? Öyle bir alan ki bir nesnede değeri değiştirildiğinde, aynı sınıftan yaratılan bütün nesnelerde değişsin. Bu durumda alan `static` tanımlanır.

Slayttaki kurallar (ekrandan, 01:20:00):

- Aynı sınıftan olsalar da her nesnenin durumu farklıdır.
- Ancak bazı durumlarda belirli bir türün bütün nesnelerinin ortak bir üye alanı paylaşması gerekir.
- Bu durumda üye alan `static` anahtar sözcüğüyle tanımlanır.
- Statik üyelere nesneler üzerinden değil, sınıf adıyla erişilir: `ClassName.memberName`.
- Örnek: her otomobilin 4 tekerleği vardır.

Tekerlek sayısı statik bir alan için iyi bir adaydır: değeri değişecekse bütün nesneler için değişmelidir.

### 12.2 static üye metotlar

Bir metot bütün nesneler için aynı davranacaksa, yani ortak bir davranışsa `static` tanımlanabilir. Bir metodun statik olabilmesi için davranışının aynı sınıftan yaratılan bütün nesnelerde aynı olduğundan emin olmak gerekir. Slayttaki kurallar (ekrandan, 01:20:00):

- Aynı türden iki farklı nesne aynı mesaja farklı yanıt verir.
- Ancak bazı durumlarda belirli bir türün bütün nesnelerinin ortak bir davranışı paylaşması gerekir.
- Bu durumda üye metot `static` ile tanımlanır.
- Bir nesnenin statik metodu içinde o nesnenin yalnız statik üyeleri kullanılabilir.
- Statik metotlara sınıf adıyla erişilir: `ClassName.aMethod()`.

### 12.3 final üye alanlar ve metotlar

`final` da `static` gibi hem alanlar hem metotlar için kullanılır. Değeri değişmeyecek bir alan `final` tanımlanır. Hocanın örnekleri: öğrenim boyunca değişmeyen öğrenci numarası ve araba sahiplenildiği sürece değişmeyen plaka numarası. Slayttaki kurallar (ekrandan, 01:25:00):

- Bir üye alanın değerinin sabit kalması gerekebilir; bu durumda alan `final` ile tanımlanır.
- Bir nesnenin final üyesine yalnız bir kez değer atanabilir; bu atama genellikle nesne yaratılırken yapılır.
- Örnek: arabanın şasi numarası fabrikada üretilirken üzerine kazınır ve sonradan değiştirilemez.
- Final üye metotlar geçersiz kılınamaz (override edilemez); kalıtım ileride işlenecek.

Final metotlar kalıtım konusunda ayrıntılı işlenecek. Şimdilik bilinmesi gereken: bir metodun kalıtım yoluyla başka bir sınıf tarafından geçersiz kılınması istenmiyorsa metot `final` tanımlanır.

### 12.4 Dikkat edilecek noktalar

Slayttaki "dikkat edilecek noktalar" (ekrandan, 01:25:00):

- Bir üye aynı anda hem `final` hem `static` olabilir.
- `final` ile `static` karıştırılmamalıdır: `final` yalnız bir kez, `static` ortak kullanım demektir.
- UML sınıf şemalarında `aMember : Type {final,static}` biçiminde gösterilir.

`static` görüldüğünde ortak bir kullanım olduğundan emin olunmalıdır: alanın değeri birçok nesne tarafından paylaşılır. `final` ise başta yalnız bir kez değer atanacak bir değişken için kullanılır.

## 13. İlk kod örneği: Car sınıfı

Hoca bu noktada, kurucu ve `main` konularına geçmeden önce UML sınıf şeması ile koda dökülmüş bir sınıfı birlikte gösteriyor. Aynı slayta dersin sonunda yeniden dönülüyor (bkz. Bölüm 17). Slaytın başlığı "Nesneye yönelik bir program kodlamak: kendi sınıfını ve nesnelerini yaratmak"tır (ekrandan, 01:30:00).

UML sınıf şeması:

```text
Car
------------------------------
- plate : String
------------------------------
+ Car( plateNr : String )
+ getPlate( ) : String
+ setPlate( String )
+ introduceSelf( )
+ main( String[] )
```

Şemanın üç bölümü vardır: sınıf adı, veri öznitelikleri ve üye metotlar. Tek üye alan `plate`'tir; `private` ve `String` türündedir. Beş metodun hepsi `+` işaretli, yani `public`tir. Slayta göre önce sınıf şeması çizilmeli, sonra şema koda eşlenmelidir; kod düzgün girintilenmeli ve deve hörgücü (camel case) adlandırma kullanılmalıdır.

Kodda ilk satır sınıfın bulunduğu paketi belirtir: `package nyp01a;`. Sınıf başka sınıfların metotlarını kullansaydı ardından `import` deyimleri gelirdi; bu örnekte gerek yoktur. Sonra sınıf tanımı gelir: `class` sözcüğü küçük harfle yazılır, ardından sınıf adı gelir ve sınıflar genellikle `public` tanımlanır. Sınıfların başka erişim belirleyicileri de olabilir, ama şimdilik yazılan sınıfların `public` olduğu varsayılıyor.

Süslü parantezlerin içindeki ilk satır birinci bölüme, yani üye alanlara aittir. Geri kalan kod üye metotlar bölümüdür. Örneğin `getPlate` metodunun dönüş türü `String`'dir ve `public`tir; yani bu sınıftan yaratılan nesnenin bu metoduna diğer nesneler erişebilir. Bu bir getter metodudur ve `plate` alanının değerini döndürür. `setPlate` metodunun dönüş türü `void`tir, yani bir şey döndürmez. `String` türünde tek bir parametre alır ve bu değeri üye alana atar; bu bir setter metodudur. Bu metotta görülen `this` anahtar sözcüğü, parametreye üye alanla aynı ad verildiğinde ikisini ayırmaya yarar (bkz. Bölüm 16).

## 14. Kurucu ve sonlandırıcı metotlar

Bir sınıfta iki özel metot türü vardır. Slayttaki tanımlar (ekrandan, 01:35:00):

- Kurucu metot (constructor):
  - Bir nesne yaratılacağı zaman programcı tarafından açıkça çalıştırılır.
  - Kurucular, nesnenin üye alanlarına ilk değerlerini atamak için kullanılır.
  - Bu derste kuruculara özel önem verilecek.
- Sonlandırıcı metot (finalizer):
  - Bir nesne yok edileceği zaman JVM tarafından örtük olarak çalıştırılır.
  - Metodun adı `finalize`'dır; parametre almaz ve bir şey döndürmez.
  - C/C++'tan farklı olarak Java programcıları çoğunlukla bellek yönetimiyle uğraşmaz.
  - Bu nedenle sonlandırıcı metotlar bu derste ayrıca işlenmeyecek.

Bir sınıfta sıfır, bir ya da iki parametreli kurucular olabilir, ama her sınıfın bir kurucusu olmalıdır. Sınıfa kurucu yazılmazsa Java derleyicisi derleme sırasında parametresiz bir kurucu ekler, çünkü sınıftan nesne yaratmanın tek yolu kurucudur.

> **Ders sonrası not:** Hoca `finalize` metodunun, `final` anahtar sözcüğü kullanılan metot olduğunu ve kod işini bitirdiğinde JVM tarafından çalıştırıldığını söyledi. Doğrusu: `finalize` adı `final` anahtar sözcüğüyle ilgili değildir; slaytta yazdığı gibi JVM bir nesneyi yok etmeden önce (çöp toplama sırasında) örtük olarak çağrılır. Büyük olasılıkla Java 9'dan beri kullanımdan kaldırılmış (deprecated) bir mekanizmadır.

## 15. Nesne yaratmak: new ve iki kodlama biçimi

Her sınıfın bir kurucusu olmalıdır. Kurucunun adı sınıfın adıyla aynıdır ve dönüş türü yazılmaz; hocanın ifadesiyle dönüş türü nesnenin kendisidir. Kurucu `new` anahtar sözcüğüyle çağrılır: `new`, bir boşluk, sınıfın adı ve parantezler. Parametresiz kurucuda parantezler boş bırakılır. JVM bu çağrıda sınıfın kurucusunu çalıştırır ve bir nesne yaratır. Yaratılan nesnenin kimliği, yani referansı soldaki değişkene atanır. Bu değişken, o nesneyi izlemek ve kullanmak için kullanılır.

Slayta göre bir nesneyi tanımlamak onu kullanmak için yetmez; kurucusu çalıştırılarak örneklenmesi (instantiate) gerekir. Slayttaki iki kod biçimi (ekrandan, 01:40:00):

Birinci biçim, üye alan olarak:

```java
public class AClass {
   private Car kitt;

   someMethod( ) {
      kitt = new Car();
   }
}
```

İkinci biçim, geçici nesne/değişken olarak:

```java
public class AnotherClass {
   someMethod( ) {
      Car kitt = new Car();
   }
}
```

Birinci biçimde `AClass` sınıfının tek üye alanı `kitt`'tir; `private`tir ve türü `Car`'dır. Bir sınıf veri türü olarak kullanıldığı için bu ilkel olmayan bir alandır. `someMethod` adlı parametresiz metodun içinde `new Car()` ile kurucu çağrılıyor. `Car` sınıfında kurucu tanımlanmamış olsa da derleyici parametresiz kurucuyu ekleyeceği için nesne yaratılabilir. Hoca, aynı şeyin `AClass` için de geçerli olduğunu ekliyor: onda da kurucu yazılmadığı için derleyici bir kurucu ekler. JVM bir `Car` nesnesi yaratır ve referansını `kitt` değişkenine atar; bundan sonra bu nesneye `kitt` üzerinden erişilir.

İkinci biçimde `AnotherClass` sınıfında hiç üye alan yoktur, yalnız bir metot vardır. Metot içinde bir `Car` nesnesi yaratılır ve referansı `kitt` değişkenine atanır.

İki biçim arasındaki fark değişkenin kapsamıdır. Birincisinde `kitt` bir üye alandır ve bütün sınıfın kapsamında tanımlıdır; sınıfın her yerinden bu nesneye `kitt` ile erişilebilir. İkincisinde `kitt` yereldir; yalnız `someMethod`'un süslü parantezleri içinde kullanılabilir.

Slaytın sol tarafında aynı işlemin UML sıralama şeması gösterimi var (ekrandan, 01:40:00):

```text
 kitt:Car          (nesne kutusu; altından kesikli yaşam çizgisi iner)
     :
new  :
---->[ ]           (new mesajı nesnenin etkinlik kutusuna gelir)
     [ ]
<- - [ ]           (dönüş kesikli okla gösterilir)
```

Nesne `kitt:Car` biçiminde gösterilir. `new` mesajı nesnenin kurucusunu çağırır ve kurucu yaratılan nesneyi geri döndürür. Dönüş kesikli bir okla çizilir. Sıralama şemaları ileride ayrıntılı işlenecek.

Slayttaki kod parçaları ajan tarafından boş bir `Car` sınıfıyla birlikte çalıştırılarak denendi; ikisi de derleniyor ve nesneyi yaratıyor.

## 16. this anahtar sözcüğü, varsayılan kurucu ve aşırı yükleme

### 16.1 this neden bazen yazılıyor?

**Soru:** `AClass`'taki `someMethod` içinde `kitt` neden `this` ile başlamıyor?
**Cevap:** Önceki `Car` örneğinin `setPlate` metodunda `this` kullanılmıştı. `this`, aynı adı taşıyan yerel değişkeni sınıf kapsamındaki üye alandan ayırmak için kullanılır. `setPlate(String plate)` metodunda `plate` parametresi metodun kapsamında tanımlı bir yerel değişkendir; `plate` üye alanı ise sınıfın kapsamındadır. İkisine aynı ad verildiği için üye alanı belirtmek üzere `this.plate` yazılır. `this` yazılmazsa derleyici yerel değişkenin kastedildiğini düşünür. `someMethod` içinde `this.kitt` yazmak da mümkündür, ama gerekli değildir, çünkü aynı adlı bir yerel değişken yoktur ve `kitt` otomatik olarak üye alana bağlanır. Parametrelerde ya da metot içinde bu satırdan önce `kitt` adlı bir yerel değişken tanımlanmış olsaydı `this` yazmak zorunlu olurdu.

> **Ders sonrası not:** Hoca üye alan için "global değişken" ifadesini kullandı. Java'da global değişken yoktur; `this.ad` o anki nesnenin üye alanını (örnek alanını) belirtir. Ayrıca adları eşleyen ve varsayılan kurucuyu ekleyen JVM değil, derleyicidir.

### 16.2 Varsayılan kurucu ve aşırı yükleme

`AClass` örneğinde olduğu gibi sınıfta kurucu yoksa, parametresiz varsayılan kurucu otomatik oluşturulur. Parametreli kurucular da yazılabilir. Aynı sınıfta bir, iki, üç parametreli birden çok kurucu bulunabilir; hepsinin adı aynıdır. Aynı adı taşıyan ama parametreleri farklı olan metotlara aşırı yükleme (overloading) denir. Java derleyicisi aynı sınıfta aynı adlı metotlara izin verir, ama parametreleri farklı olmalıdır; parametreler aynıysa derleyici hata verir.

## 17. main metodu ve Car örneğinin çalışması

### 17.1 main metodu

Her programın bir amacı vardır: 1'den 10'a saymak, ekrana bir şey yazmak gibi. Her programın yürütülmesi gereken bir işlem sırası vardır; bu akış sınıfın `main` metoduna yazılır. Yani `main`, programın denetim akışını sağlar.

`main` metodunun özellikleri:

- `public` tanımlanır, çünkü dışarıdan erişilebilir olmalıdır.
- `static` tanımlanır, çünkü sınıfın nesnesi yaratılmadan çağrılabilmelidir.
- Bir şey döndürmez; dönüş türü `void`tir.
- Parametre olarak bir `String` dizisi alır.

```java
public static void main( String[] args )
```

> **Hocanın vurgusu:** `main` metodu çok sık kullanılacağı için nasıl tanımlandığı öğrenilmeli.

### 17.2 Car örneğinin tamamı

Hoca, daha önce gösterdiği `Car` örneğine dönerek kurucu ve `main` metodunu açıklıyor. Slayttaki kaynak kod (ekrandan, 01:55:00):

```java
package nyp01a;
public class Car {
   private String plate;
   public Car( String plateNr ) {
      plate = plateNr;
   }
   public String getPlate() {
      return plate;
   }
   public void setPlate(String plate) {
      this.plate = plate;
   }
   public void introduceSelf( ) {
      System.out.println( "My plate: " + getPlate() );
   }
   public static void main( String[] args ) {
      Car aCar;
      aCar = new Car( "34 RA 440" );
      aCar.introduceSelf( );
   }
}
```

Kurucu, sınıfla aynı adı taşır ve `public`ten sonra dönüş türü yazılmaz. Bu örnekte tek parametreli bir kurucudur; parametrenin türü `String`'dir ve kurucuya plaka numarası verilir. Kurucu yerel `plateNr` parametresini `plate` üye alanına atar. Adlar farklı olduğu için burada `this` gerekmez.

`getPlate` ve `setPlate` daha önce anlatılan getter ve setter metotlarıdır. `introduceSelf` metodu bir şey döndürmez (`void`) ve parametre almaz. İçinde `System.out.println` vardır; parantez içinde tırnak içinde bir metin, bir artı işareti ve `getPlate` çağrısı bulunur.

`System.out.println` konsola, yani ekrana yazı yazmak için kullanılır. `System`, Java kütüphanesindeki bir sınıftır. Artı işareti iki `String`'i birleştirmek için kullanılır. `getPlate` bir `String` döndürdüğü için burada iki metin vardır; ikincisi birincinin sonuna eklenir ve sonuç ekrana yazılır.

> **Ders sonrası not:** Hoca `out`'un `System`'in alt sınıflarından biri, `println`'in de sınıf adıyla çağrılan statik bir metot olduğunu söyledi. Doğrusu: `out`, `System` sınıfının `PrintStream` türünde statik bir alanıdır (bu yüzden `System.out` diye sınıf adıyla erişilir); `println` ise bu nesnenin statik olmayan bir metodudur.

`main` metodunun ilk satırında `Car` türünde `aCar` adlı bir değişken tanımlanır. İkinci satırda eşitliğin sağında `Car` sınıfından bir nesne yaratılır. Bunun için kurucu çağrılır; kurucu tek parametreli olduğu için bir `String` değeri verilmelidir. JVM bu parametreyle bir `Car` nesnesi yaratır, referansını döndürür ve `Car` türündeki değişkene atar. Artık bellekteki yeni nesneyi gösteren bir değişken vardır ve nesnenin herhangi bir metodu bu referansla çağrılabilir. Üçüncü satırda nesnenin `introduceSelf` metodu çağrılır. Metot önce "My plate: " metnini hazırlar, hemen ardından `getPlate` metodunu çağırır; `getPlate` üye alanın değerini, yani kurucuda atanan plaka numarasını getirir. Sonuçta konsola şu yazılır:

```text
My plate: 34 RA 440
```

Bu kod ajan tarafından OpenJDK 25 ile denendi (sistemde ayrı `javac` bulunmadığı için `java` tek dosya başlatıcısıyla derlenip çalıştırıldı) ve yukarıdaki çıktıyı verdi.

Bir sınıfın çalıştırılabilmesi için `main` metodu olmalıdır. Sınıf `java` komutuyla çalıştırıldığında JVM `main` metodunu yürütür; `main`'deki her şey çalışır ve sonuçlar konsola yazılır. Hoca, Eclipse'te bu örneği açıp derleyip çalıştırmayı ve sonucu Eclipse'in konsol bölümünde görmeyi öneriyor. Kurucular, `static` ve `final` anahtar sözcükleri, `private` ve `public` erişim belirleyicileri ile `main` metodunun hepsi bu `Car` örneği üzerinde incelenebilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:46:00): Slayttaki yapıda `package1` içinde `ClassA`, `ClassB` ve iç paket `package2` (içinde `ClassC`) vardır. `import package1.*;` yazıldığında `package2`'nin sınıfları neden dahil edilmez? `ClassC`'yi kullanmak için ne yazılmalıdır?

> **Çözüm:** Yıldızlı içe aktarma yalnız `package1` klasörünün hemen altındaki sınıfları kapsar. `package2` ayrı bir klasördür, derleyici onun içine inmez. `ClassC` için `import package1.package2.*;` (ya da `import package1.package2.ClassC;`) yazılmalıdır.

**Soru 2** (derste sözlü, 00:48:59): `package2` içinde de `ClassA` adlı bir sınıf bulunabilir mi?

> **Çözüm:** Evet. Aynı paket içinde aynı adlı iki sınıf olamaz, ama farklı paketlerde olabilir; paketlerin amacı budur. Kodda hangi sınıfın kullanıldığı tam konumuyla (ör. `java.io.File` ile `com.fileWizard.File`) belirtilir.

**Soru 3** (derste sözlü, 01:46:41): `AClass` içindeki `someMethod`'da `kitt = new Car();` satırında `kitt` neden `this.kitt` diye yazılmamış?

> **Çözüm:** `this` yalnız aynı adlı bir yerel değişken ya da parametre üye alanı gölgelediğinde gereklidir. `someMethod` içinde `kitt` adlı yerel bir değişken olmadığı için `kitt` doğrudan üye alanı gösterir; `this.kitt` yazmak da doğrudur ama gereksizdir.

**Soru 4** (ekrandan, 01:55:00): Bölüm 17.2'deki `Car` sınıfı çalıştırıldığında konsola ne yazılır? `setPlate` metodunda `this` neden kullanılmıştır, kurucuda neden kullanılmamıştır?

> **Çözüm:** `main` metodu `new Car("34 RA 440")` ile nesneyi yaratır ve `introduceSelf()` metodunu çağırır; bu metot `"My plate: "` metnine `getPlate()` sonucunu ekleyip yazar. Çıktı `My plate: 34 RA 440` olur (ajan tarafından çalıştırılarak doğrulandı). `setPlate` metodunda parametrenin adı üye alanla aynı (`plate`) olduğu için üye alanı belirtmek üzere `this.plate` yazılır; kurucuda parametrenin adı farklı (`plateNr`) olduğu için gerek yoktur.

## Dersin Toparlaması

Bu derste nesneye yönelik programlamanın temel yapı taşları kuruldu. Nesne, verisi ile metotları kapsüllenmiş bir gerçek dünya varlığı; sınıf ise bu nesnelerin şablonu ve türüdür. Her nesnenin kendi durumu vardır ve bellekte ayrı bir birey olarak durur; nesneler birbirlerinin metotlarını çağırarak, yani mesaj göndererek çalışır. Sınıflar paketlerde düzenlenir ve `import` ile kullanılır; iç paketler yıldızlı içe aktarmaya dahil değildir. Bilgi gizleme ilkesi gereği üye alanlar `private`, erişim metotları (getter/setter) `public` tanımlanır; UML sınıf şemasında bunlar `-` ve `+` ile gösterilir.

Ardından üyelerin özel durumları (`static` ortak kullanım, `final` bir kez atama), kurucular, `new` ile nesne yaratma, `this` anahtar sözcüğü, varsayılan kurucu, aşırı yükleme ve `main` metodu anlatıldı ve hepsi `Car` örneğinde bir araya getirildi. Ders slaytların 33. sayfasında kaldı; bir sonraki derste aynı noktadan devam edilecek. O zamana kadar Eclipse'te `Car` örneğinin derlenip çalıştırılması ve sonucun konsolda görülmesi öneriliyor.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
