# Ders 2 Genişletilmiş Notu: Enum Sınıfları, Kalıtım, Çok Biçimlilik ve super

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Konuların Sırası
- 2. Primitif Enum
- 3. Enum Sınıfları
- 4. Tarife Örneği: Tariff, Subscription, Person
- 5. Kalıtıma Giriş
- 6. Kalıtımın Kuralları ve Kalıtım Hiyerarşisi
- 7. Kalıtımın Etkileri: Genelleme-Özelleme ve IS-A
- 8. Kalıtımın Yanlış Kullanımı
- 9. Çok Biçimlilik (Polymorphism) ve super
- 10. Uygulama: Person, Employee, Manager, Company
- 11. Overloading, Overriding ve final Sınıflar
- 12. Object Sınıfı ve toString
- Örnek Sorular

## 1. Konuların Sırası

Ders, kalıtım konusunun işlenip bitirileceği hafta olarak açıldı. Hoca dersin bu kısmını İngilizce anlattı ve Türkçe sorulan sorulara Türkçe cevap vereceğini söyledi.

Hoca, programlama derslerinde her konunun bir öncekinin üzerine kurulduğunu, bu yüzden konuların sırasının kolay değiştirilemeyeceğini vurguladı. Soyut sınıflar ve arayüzler (interface) birbirinin üzerine kuruludur: önce soyut sınıflar, sonra arayüzler öğrenilir. İstisna yakalama (exception handling) temel ama zor olmayan bir konudur. Birim testi (unit testing) ise kalıtım, soyut sınıf, arayüz ve istisnalar öğrenildikten sonra anlaşılabilir. Bu nedenle derse kalıtıma bağımlı olmayan enum konusuyla başlandı.

## 2. Primitif Enum

Yapısal programlama derslerinden bilinen basit enum, nesneye yönelik dillerde de vardır. Ancak nesneye yönelikte enum'lar, birkaç küçük farkla tam birer sınıftır. Önce basit (primitif) hâli hatırlatıldı.

Bazen bir değişkenin yalnız sınırlı bir değer kümesinden değer alması gerekir. Slayttaki örnekte pizza yalnız dört boyutta satılır: small, medium, large ve extra large (ekrandan, 00:15:00). Bu boyutlar `1, 2, 3, 4` gibi tamsayılarla ya da `S, M, L, X` gibi karakterlerle kodlanabilir. Ancak bu düzen hataya açıktır; bir değişkenin yanlış bir değer (`0` ya da `m` gibi) tutması çok kolaydır.

Hoca bunu şöyle açıkladı: boyut tamsayı olarak tutulursa ve değişkene ilk değer verilmeyi unutulursa, tamsayının varsayılan değeri 0 olduğu için boyut geçersiz olur. Saymaya 0'dan başlamak hatanın etkisini azaltabilir, ama bu sefer hatayı fark etmek daha da zorlaşır.

Bu tür bir problemi modellemenin doğru yolu enum kullanmaktır. Enum tipi, sınıf tanımına benzer biçimde kendi Java dosyasında tanımlanır (ekrandan, 00:20:00):

```java
// Size.java
public enum Size {
    SMALL, MEDIUM, LARGE, EXTRA_LARGE;
}
```

Kullanımı:

```java
Size s = Size.MEDIUM;
```

Enum değerlerini tamamen büyük harfle yazmak bir gelenektir; bu aynı zamanda bu değerlerin değiştirilemez olduğunu da anlatır. Enum projeye ya da pakete eklendikten sonra `Size s = Size.MEDIUM;` gibi bir atama yapılabilir. Bu dört değer dışında bir şey yazılırsa derleme hatası alınır.

Aslında burada `Size` adlı bir sınıf tanımlanmış ve bu sınıftan yalnız dört statik örnek oluşturulabileceği zorlanmıştır. Bu yüzden `Size s = Size.Medium`, `MEDIUM` ya da `M` yazılamaz (ekrandan, 00:20:00). Değerler büyük-küçük harfe duyarlıdır ve her zaman enum tipinin adıyla (`Size.`) birlikte yazılır, çünkü her biri enum sınıfının statik bir örneğidir.

## 3. Enum Sınıfları

Öğrenilen primitif enum aslında bir sınıf tanımıdır. Slayttaki maddeler (ekrandan, 00:25:00):

- Enum'un her üyesi o sınıfın bir örneğidir.
- Tanımlanmış olanlar dışında enum'un başka üyesi olamaz.
- Enum tipinin, diğer sınıflar gibi üye alanları, metotları ve kurucuları olabilir.
- Enum sınıfının kurucusu `private` olmak zorundadır.

Hoca, bu dersin kapsamında `private` kurucunun kullanıldığı tek yerin enum olduğunu söyledi. Tasarım kalıpları gibi bazı özel durumlarda da `private` kurucu kullanılır, ama bu ders için önemli değildir.

Enum tanımlarken `class` yerine `enum` yazılır ve tipe bir ad verilir. Slayttaki örnek (ekrandan, 00:25:00):

```java
package nyp08;
public enum Tariff {
    NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40);
    private int quota, speed, fee;
    private Tariff( int quota, int speed, int fee ) {
        this.quota = quota; this.speed = speed; this.fee = fee;
    }
    public int getQuota() { return quota; }
    public int getSpeed() { return speed; }
    public int getFee() { return fee; }
}
```

Bu örnekte üç örnek vardır: `NETFREE`, `NET4` ve `NET6`. Örneklere verilen parametreler kurucu çağrısı anlamına gelir. Aşağıda yazılan `private` kurucunun üç parametresi, örnekler yazılırken verilen üç değerle bire bir eşleşir.

> **Hocanın vurgusu:** Örneklerin listelendiği satır (slaytta kırmızı çerçeveyle "This must be the first line of code!" diye işaretli) her zaman enum'un ilk satırı olmalıdır. Diğer üyelerin sırası değiştirilebilir, bu satırınki değiştirilemez.

Örnek listesinden sonra üye alanlar her zamanki gibi tanımlanır. Burada üç üye alan vardır, çünkü `Tariff` bir internet aboneliğinin tarifesini temsil eder ve bir tarifenin kotası, hız sınırı ve ücreti vardır. Kurucu bu üç alana ilk değer verir; sıradan bir kurucudan tek farkı `private` olmasıdır. Ardından sıradan getter metotları gelir. İhtiyaç olduğu kadar başka metot eklenebilir.

## 4. Tarife Örneği: Tariff, Subscription, Person

### 4.1 Tarifeler

Örnekte her kişi bir internet paketine abone olur. Slayttaki değerler kota, hız ve ücret sırasıyladır (ekrandan, 00:25:00):

| Tarife | Kota | Hız | Aylık ücret |
|---|---|---|---|
| `NETFREE` | 0 (kotasız) | 4 | 60 |
| `NET4` | 4 GB | 8 | 30 |
| `NET6` | 6 GB | 8 | 40 |

Hocanın anlatımına göre hız megabit cinsinden, ücret lira cinsindendir. `NETFREE` kotasız ama yavaş bir pakettir. `NET4` 4 GB trafikle sınırlıdır ama daha hızlı ve daha ucuzdur. `NET6` 6 GB kotalıdır.

### 4.2 Sınıf şeması

Slayttaki UML şeması (ekrandan, 00:30:00):

```text
+---------------------------------------------+
|                  «enum»                     |
|                  Tariff                     |
+---------------------------------------------+
| NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40);|
| - quota, speed, fee : int                   |
+---------------------------------------------+
| - Tariff( quota, speed, fee : int )         |
| + getQuota( ) : int                         |
| + getSpeed( ) : int                         |
| + getFee( ) : int                           |
+---------------------------------------------+

Subscription --1-----------1--> Tariff
Person       --1-----------1--> Subscription
```

Hoca, kişi ile tarife arasında doğrudan ilişki kurmamak gerektiğini açıkladı. Abonelik başlangıç ve bitiş tarihleri tutulacaktır. Kişi zamanla ek paketler de alabilir; örneğin `NET4` kotasını bitirdikten sonra aynı paketten ya da başka bir paketten bir tane daha alabilir. Bütün bu ayrıntılar, bu bilgiye aracılık eden bir sınıfta tanımlanmalıdır. Bir aboneliğin ayrıntıları problemde kendi başına bir varlıktır, bu yüzden ayrı bir sınıfla modellenir. Bir kişi bir aboneliğe sahiptir, her abonelik yalnız bir tarifeyle ilişkilidir.

Bu şema, anlatılan problemin sadeleştirilmiş bir hâlidir. Kişi ile abonelik arasındaki çokluk bire-çok (`1` yerine `*`) yapılırsa, anlatılan her şeyi destekleyen bir modele ulaşılır. Örneği basit tutmak için her ilişkide bire bir çokluk kullanıldı.

### 4.3 Enum'un sağladığı yarar

**Soru:** Sıradan bir sınıf oluşturmak yerine enum kullanmakla ne kazanıldı?
**Cevap:** Bu durumda pazarlama ekibinin ya da üst yönetimin "üç tür ürünümüz, üç kampanyamız var, yapabileceğimiz bu" kararına uyulmuş olur. Bir müşteri temsilcisi kafasından yeni bir abonelik ya da tarife tanımlayamaz, örneğin daha ucuz yeni bir paket oluşturarak birine kayırma yapamaz. Yapılan şey kuralları ve sınırları zorlamak ve böylece yapılabilecek hataları ortadan kaldırmaktır. Üst yönetim yalnız bu üç kademe var diyorsa, ne fazlası ne eksiği olur.

### 4.4 Eclipse'teki kod

Derste çalıştırılan `Tariff` sürümünde slayttakine ek olarak ücreti değiştiren bir `setFee` metodu ve bir `toString` metodu vardı.

`toString` metodu henüz kalıtım öğrenilmediği için kısaca açıklandı. Şimdiye kadar aynı işi yapan `introduceSelf` metotları kullanılmıştı. `toString`, o sınıfın nesnelerini ekrana yazdırmak için kullanılacak, nesne hakkında bilgi veren bir metin oluşturur. Adının farklı olmasının nedeni, bu metodun aslında bütün Java sınıflarının üst sınıfı olan `Object` sınıfında tanımlı olmasıdır. Bir sınıfa bu metot yazılırsa, o sınıfın örnekleri tek bir `print` ya da `println` ile yazdırılabilir; metodu açıkça çağırmaya gerek yoktur, nesnenin adını yazmak yeterlidir. Java sanal makinesi `toString`'i otomatik çağırır; bunun nasıl olduğu kalıtım bölümünde görüldü.

`Person` sınıfında bir ad ve yalnız bir abonelik vardır. Kurucu yalnız adı alır. `subscribeTo` metodu bir setter'a benzer ama farklıdır. Sınıf şemasında kişiye doğrudan tarife atanmaz; bir abonelik oluşturulup kişiye verilir ve her abonelik yalnız bir tarifeyle ilişkilidir. Seçilen gerçekleştirme şöyledir: metoda bir tarife verilir ve bu bilgiyle bir abonelik oluşturulur.

Hoca bunun alternatifini de anlattı: `Subscription` üyesi için basit bir setter yazılabilir; `main` içinde bir abonelik nesnesi oluşturulup setter ile atanabilir. Diğer yol ise bir metoda, üye alanın kurucusunu çağırmaya yetecek kadar bilgi vermek ve o kurucuyu metodun içinde çağırmaktır. Böylece önceden oluşturulmuş bir nesneyi atamak yerine, nesne bir tür setter metodunun içinde kurulur. Bu atama aslında bir aboneliğin başlangıcı anlamına geldiği için metodun adı `subscribeTo` seçildi.

`Subscription` sınıfında bir tarife ve bir başlangıç tarihi vardır (ekrandan, 00:40:00):

```java
package week07;

import java.util.*;

public class Subscription {
    private Tariff tariff;
    private Date begin;

    public Subscription(Tariff tariff) {
        this.tariff = tariff;
        begin = new Date();
    }

    public String toString() {
        return "Tariff: " + tariff.toString() + ", begin: " + begin;
    }
}
```

`Date` sınıfı henüz işlenmedi; `java.util` paketinde bulunur ve hem tarihi hem saati temsil eder. Varsayılan kurucusu çağrıldığında, o kurucunun çalıştığı andaki gün, ay, yıl, saat, dakika, saniye ve milisaniyeyi gösteren bir nesne elde edilir. Yani abonelik, kodun çalıştığı anda başlar.

### 4.5 Test programı ve çıktısı

`main` metodunda `NET4` örneği `tariff4` adlı bir değişkene atanır. Bir kişi oluşturulup bu tarifeye abone edilir, sonra ikinci bir kişi de aynı tarifeye abone edilir. Ardından yönetimin ücreti artırmaya karar verdiği varsayılır. Ücret artırıldığı anda değişiklik o tarifenin bütün abonelerine hemen yansır, çünkü hepsi aynı statik örneğe bağlıdır. Kişi `toString` ile yazdırıldığında adı ve abonelik ayrıntıları, abonelik ayrıntılarında da tarifenin bilgileri ve başlangıç tarihi görülür. Bir süre sonra ücret yeniden artırılır, ardından `NETFREE` tarifesine abone olan üçüncü bir kişi oluşturulur ve bütün kişiler yeniden yazdırılır.

Konsol çıktısının yapısı şöyledir (ekrandan, 02:25:00; kişi adları ve tarih genel ifadeyle değiştirildi):

```text
<kişi 1>, Tariff: Quota: 4, speed: 8, fee: 35, begin: <tarih ve saat>
<kişi 1>, Tariff: Quota: 4, speed: 8, fee: 40, begin: <tarih ve saat>
<kişi 2>, Tariff: Quota: 4, speed: 8, fee: 40, begin: <tarih ve saat>
<kişi 3>, Tariff: Quota: 0, speed: 4, fee: 60, begin: <tarih ve saat>
```

`NET4`'ün ücreti başlangıçta 30'dur; ilk artışla 35'e, ikinci artışla 40'a çıkar. `NETFREE` abonesinin kotası sınırsız olduğu için 0 görünür. Bütün başlangıç tarihleri aynı dakika ve saniyededir, çünkü kod bir saniyeden kısa sürede çalışıp biter.

<!-- BELİRSİZ: Test ve Person sınıflarının tam kaynak kodu karelerde okunmadı. Ücret artışlarının setFee ile yapıldığı altyazıdan ve çıktıdan çıkarıldı; Tariff.toString'in "Quota: ..., speed: ..., fee: ..." metnini döndürdüğü konsol çıktısından anlaşılıyor. -->

> **Ders sonrası not:** Altyazıda `NETFREE` için hız ve ücret "4 megabit, 6 lira" ve "400 megabit, 60" gibi farklı biçimlerde geçiyor. Slayt ve konsol çıktısına göre doğru değerler hız 4, ücret 60'tır.

Hoca bu arada saat uygulamasıyla ilgili kısa bir parantez açtı: Java, Türkiye saatinin (TRT) değişikliğini sorunsuz uyguladı. Hoca bunu, yazılım mesleğinde tarih ve saat gibi konulardaki sorunların ne kadar büyük çaplı olabileceğine ve düzeltilmesinin ne kadar emek isteyebileceğine bir örnek olarak verdi; 2000 yılı geçişini de benzer bir örnek olarak andı.

### 4.6 Çokluk (multiplicity) üzerine soru

**Soru:** UML şeması bir aboneliğin yalnız bir kişiye atanabileceğini göstermiyor muydu? Oradaki `1`'ler ne anlama geliyor?
**Cevap:** Sınıf şemasındaki çokluklar şunu söyler: her kişi yalnız bir abonelikle ilişkilidir, her abonelik de yalnız bir tarifeyle ilişkilidir. Ama bu, bir tarifenin yalnız tek bir abonelikle ilişkili olabileceği anlamına gelmez. Yüz ya da daha fazla kişi ve yüz ya da daha fazla abonelik olabilir, ama yüz tane tarife yoktur. Farklı abonelikler aynı tarifeyle ilişkilendirilebilir. Çokluk yalnız ilişkinin o ucundaki nesnelerin sayısını söyler; o nesnelerin benzersiz, aynı ya da farklı olduğu hakkında bir şey söylemez.

> **Hocanın vurgusu:** Çokluğun yalnız sayı bildirdiği, nesnelerin aynılığı ya da farklılığı hakkında bilgi vermediği çok önemli bir noktadır.

## 5. Kalıtıma Giriş

### 5.1 Tanım

İngilizce inheritance, Türkçede kalıtım ya da miras alma diye çevrilebilir. Hoca "kalıtım" çevirisinin daha doğru olduğunu söyledi (gerekçesi Bölüm 6.1'de).

Slayttaki tanım (ekrandan, 01:10:00):

- Gerçek dünya: Bir çocuk genetik özelliklerini ebeveynlerinden alır.
- Nesneye yönelik programlama: Var olan bir sınıftan, gerçek dünyaya benzer bir biçimde yeni sınıflar oluşturma yoludur. Kalıtım aslında sınıf düzeyinde bir ilişkidir.

Gerçek dünyadaki soy ağacı gibi, nesneye yönelikte de bir kalıtım hiyerarşisi kurulabilir. Hiyerarşi ne kadar derin olursa, var olan sınıflar üyelerini o kadar çok kuşağa aktarır.

Şimdiye kadar incelenen ilişkiler aslında tek tek nesneler üzerine kuruluydu. Örneğin bir galeri nesnesi farklı araba nesneleriyle ilişkilendirilebiliyordu; galeriye araba ekleniyor ve çıkarılıyordu. Kalıtım ilişkisi ise bir kez tanımlandığında sınıf düzeyinde etki eder; tamamen sınıf düzeyinde bir ilişkidir.

### 5.2 UML gösterimi

Var olan sınıf A'dan kalıtımla yeni bir B sınıfı oluşturulursa, UML sınıf şemasında bu düz bir çizgiyle çizilir; ok ucu var olan sınıfa doğrudur ve içi beyaz bir üçgendir (ekrandan, 01:05:00):

```text
+---+          +---+
| A |<|--------| B |
+---+          +---+
   Inheritance
```

Kalıtım tek yönlü bir ilişkidir, bu yüzden yalnız bir ok ucu vardır. Slaytta "Pay attention to the direction of the arrow!" uyarısı yer alır: ok çocuk sınıftan ebeveyn sınıfa doğrudur.

### 5.3 Adlandırma

A'ya "var olan sınıf", B'ye "yeni sınıf" demek yerine literatürde eş anlamlı birkaç ad kullanılır (ekrandan, 01:05:00):

| A | B |
|---|---|
| Parent class | Child class |
| Super class | Sub class |
| Base class | Derived class |

Hoca genellikle parent/child ya da super/sub adlarını kullandığını söyledi, çünkü `super` sözcüğü Java'da bir anahtar sözcüktür. Türkçede ebeveyn sınıf ve çocuk sınıf denebilir ama nadiren kullanılır; genelde A'ya üst sınıf, B'ye alt sınıf denir. Sınıf şemalarında üst sınıf yukarıda çizilir.

### 5.4 Kalıtım nasıl çalışır

Slayttaki maddeler (ekrandan, 01:10:00):

- Ebeveynin bütün üye alanları ve metotları çocuğa aktarılır.
  - Ancak çocuklar, miras aldıkları `private` üyelere doğrudan erişemez.
- Protected üyeler ve kalıtım:
  - Bu üyelere çocuklar erişebilir, diğer sınıflar erişemez.

Bir ebeveynin birden fazla çocuk sınıfı olabilir. `protected` üye, alt sınıflara açık, diğer tiplere kapalı bir üyedir. Bazı `private` üyelerin alt sınıf nesnelerinden erişilebilir olması istenirse, bunlar `private` yerine `protected` işaretlenebilir.

Ancak hoca bu derste buna gerek olmadığını söyledi. Ebeveynin özel kısımları bazen özel kalmalıdır; onlara `private` denmesinin nedeni de budur, öyle özeldirler ki çocuk sınıf da görmemelidir. İyi bir nesneye yönelik tasarım için `protected` kuralına özellikle ihtiyaç yoktur. İstenirse kullanılabilir ama aşırı kullanılmamalıdır. Derste kullanılacak örnekler ve sınav soruları `protected` üye tanımlamayı gerektirmez.

> **Ders sonrası not:** Hoca `protected`'ı "alt sınıflara açık, diğer bütün tiplere kapalı" diye tanımladı. Java'da `protected` üyeye aynı paketteki sınıflar da erişebilir; yani `protected`, paket erişimini de kapsar.

## 6. Kalıtımın Kuralları ve Kalıtım Hiyerarşisi

### 6.1 Kurallar

Slayttaki kurallar (ekrandan, 01:15:00):

- Alt sınıflar üst sınıftan gelen bir üyeyi reddedemez.
- Ancak miras alınan metotların gövdesi değiştirilebilir.
  - Buna overriding (geçersiz kılma) denir.
  - Dikkat: `final` metotlar override edilemez.
- Alt sınıflara yeni üyeler eklenebilir.
- Bir alt sınıf başka sınıfların ebeveyni olabilir. Böyle oluşan ağaç yapısına kalıtım hiyerarşisi ya da kalıtım ağacı denir.

Miras alınan bir üye atlanamaz ya da reddedilemez, ama değiştirilebilir. Metotların imzası değiştirilemez, gövdesi değiştirilebilir. Üye alanlar override edilemez, çünkü tanım gereği yalnız üye metotların gövdesi değiştirilebilir.

Hoca "miras" yerine "kalıtım" çevirisini bir benzetmeyle savundu. Bir kişinin gözleri kahverengidir ve kişi bundan memnun olmayabilir. Gözlerini ebeveynlerinden almayı reddedemez. Ama renkli lens kullanarak görünüşünü değiştirebilir: göz rengi üye alanı kahverengidir ve değişmez, ama kendini tanıtırken mavi ya da yeşil lens takıp "gözlerim yeşil" diyebilir. Bu genetik bir özelliktir; reddedilemez, ama görünüş değiştirilebilir. Öte yandan babasından miras olarak bir kılıç kaldığını düşünelim; kişi bunu tehlikeli bulup bir müzeye bağışlayabilir. Mirası reddetmek mümkündür, kalıtımı reddetmek mümkün değildir. Bu yüzden alt sınıfın üyeleri reddedememesi "kalıtım" sözcüğüne daha uygundur.

Alt sınıflara hem üye alanlar hem üye metotlar eklenebilir; bu tamamen normaldir ve teşvik edilir.

### 6.2 Kalıtım hiyerarşisi

Bir alt sınıftan da alt sınıflar oluşturulabilir. Böylece bir organizasyon şemasına benzeyen, bilgisayar biliminde ağaç denen bir yapı oluşur; kök en üstteki sınıftır. Slayttaki örnek (ekrandan, 01:15:00):

```text
                 Person
                   ^
        +----------+----------+
        |          |          |
     Student    Employee    Retired
                   ^
              +----+-----+
              |          |
          Director    PartTime
```

`Person` sınıfından kalıtımla `Student`, `Employee` ve `Retired` sınıfları oluşturulmuştur. `Employee`'den de `Director` ve `PartTime` adlı iki alt sınıf daha oluşturulmuştur. `Person` hiyerarşinin köküdür ve altında iki seviye daha vardır.

### 6.3 Kırılgan üst sınıf sorunu

Bu ağaç çok derin yapılmamalıdır, çünkü kırılgan üst sınıf (fragile superclass) sorununa yol açar. En üstteki sınıfın kodu değiştiğinde bu değişiklik alt sınıflarını, torunlarını ve onların torunlarını etkileyebilir. Her zaman böyle olmayabilir: alt sınıflardaki miras metotların bazıları override edilmiş, bazıları edilmemiştir. Ama kök sınıfın ya da köke yakın sınıfların önemli bir metodu değiştirildiğinde yan etkiler olabilir ve bu yan etkilerin şiddeti her yeni kalıtım seviyesinde artarak aktarılır. Hoca bunu kökü çürük bir ağaca benzetti: rüzgârla kolayca devrilebilir.

Kaç seviye olmalı sorusuna hoca beş ya da altı seviyenin kabul edilebileceğini, yedi ya da daha derine inildiğinde bu sorunun ortaya çıkacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu sorun literatürde daha çok "fragile base class problem" adıyla geçer.

## 7. Kalıtımın Etkileri: Genelleme-Özelleme ve IS-A

Slayttaki maddeler (ekrandan, 01:20:00):

- Kalıtım genelleme-özelleme (generalization-specialization) ilişkisi olarak da adlandırılır.
  - Çocuk, ebeveyninin özelleşmiş ve daha yetenekli bir hâlidir.
  - Aynı şekilde ebeveyn, çocuklarının daha az yetenekli, genelleşmiş bir hâlidir.
- Yerine geçebilirlik (substitutability):
  - Çocuk, ebeveynin beklendiği her yerde kullanılabilir.
  - Bu yüzden kalıtıma IS-A ilişkisi de denir.

Çocuk sınıfa yeni üyeler eklenebildiği için çocuk daha fazlasını yapabilir. Çocuk hiçbir üye metodu reddedemediği için ebeveynin yapabildiği her şeyi yapabilir. Bu yüzden çocuk ebeveynin daha özelleşmiş ve daha yetenekli hâlidir. Bazı kaynaklarda bu ilişki kısaca "gen-spec" diye geçer.

İkinci etki yerine geçebilirliktir. Çocuk, ebeveynin yapabildiği her şeyi yapabildiği için, ebeveyn tipinde bir nesne referansı beklenen yere çocuk tipinde bir nesne verilebilir.

Slayttaki iki hiyerarşi (ekrandan, 01:20:00):

```text
             Car                              Printer
              ^                                  ^
   +----------+---------+            +-----------+---------+
   |          |         |            |           |         |
StationWagon Racing    Jeep       DotMatrix    Laser     InkJet
```

Amaç kalabalık bir aileyi ya da çok miktarda eşyayı taşımaksa istasyon vagonu daha iyidir; normal bir arabadan daha fazla taşır. Olabildiğince hızlı gitmek ya da yarışmak isteniyorsa yarış arabası seçilir; taşımada istasyon vagonu kadar etkili değildir ama hızda daha etkilidir. Dağa, çöle, bataklığa, her yere gitmek isteniyorsa dört çeker bir cip kullanılır; diğer araba alt tipleri oraya gidemez. Ama her durumda cip bir arabadır, yarış arabası bir arabadır, istasyon vagonu bir arabadır. Başka türlü söylenemez; IS-A ilişkisi budur.

Yazıcılarda da farklı özelleşmiş tipler vardır. Nokta vuruşlu yazıcı birden fazla kopya ve antetli kâğıt basmada iyidir ama yavaştır. Lazer yazıcı hızlı ve dayanıklıdır, ofis ortamında kullanılır ve sayfa başı maliyeti düşüktür. Mürekkep püskürtmeli yazıcı renkli sayfaları daha verimli basar, ama sürekli kullanılmalıdır; yoksa mürekkep damlaları kartuş kafasında kurur. Üçü de bir yazıcıdır; aynı belge herhangi bir alt tipte basılabilir, ama sonuçlar birbirinden farklı olur.

## 8. Kalıtımın Yanlış Kullanımı

### 8.1 Kalıtım ağır bir ilişkidir

Kalıtım kullanırken çok dikkatli olunmalıdır, çünkü önceki ilişkilerden daha ağır bir ilişkidir: önceki ilişkiler nesnelerle ilgiliydi, kalıtım ise sınıfların tamamıyla ilgilidir. Bir araba cip olarak üretilirse hep cip kalır; o araba nesnesi yarış arabasına ya da istasyon vagonuna dönüştürülemez. Belki yapılabilir ama çok verimsiz olur; örneğin cipin arka kısmını kesip uzatmak gerekir ve sonuç berbat olur. Hoca, eski bir yerli otomobilin arka kısmının kesilip pikap kasasına kaynatıldığı araçları örnek verdi: hâlâ görülebilirler ama bunu yapmak çok zordur.

Kodda da bir cip nesnesi dönüştürülemez. Yapılabilecek olan, cip nesnesinin durum bilgisinin bir kısmını alıp bu bilgiyle yeni bir istasyon vagonu nesnesi oluşturmaktır. Ama bu iki nesne aslında bellekte farklı yerlerde duran farklı nesneler olur.

Bu nedenle kalıtım sınıf düzeyinde, daha ağır bir ilişkidir ve doğru, dikkatli ve genellikle tutumlu kullanılmalıdır. Deneyimli nesneye yönelik tasarımcılar çoğu zaman kalıtım yerine başka ilişki türlerini seçer. İlişki genelleme-özelleme ya da IS-A diye tarif edilebiliyorsa ve bu etiketler gerçek dünya problemine iyi oturuyorsa kalıtım tereddütsüz kullanılabilir; bunun dışında başka bir ilişki türü gerekebilir.

### 8.2 Renkli düğme örneği

Grafik kullanıcı arayüzü için yapması gereken her şeyi yapan bir düğme kodlanmış olsun. Bir etiketi vardır, üç boyutlu bir görünümü vardır. Fareyle üzerine gelinip sol tuşa basıldığında, tuş basılı kaldığı sürece düğme ekrana gömülü görünür. Tuş bırakılınca düğme grafik olarak geri çıkar ve kendisine atanan komutları çalıştırır. Bir pencereye yerleştirilebilir. Her şey çalışmaktadır.

Ancak düğme gridir ve gri müşteriye sıkıcı gelir. Müşteri, kurumsal renklerinin kırmızı, sarı ve mor olduğunu söyleyip düğmelerin bu renklerde yapılmasını ister. Akla gelen ilk çözüm, kusursuz çalışan düğme sınıfından kalıtımla kırmızı, sarı ve mor düğme sınıfları türetmektir.

Slayttaki şema (ekrandan, 01:30:00):

```text
Yanlış (incorrect use of inheritance):

              GUI Button
                  ^
       +----------+----------+
       |          |          |
      Red       Yellow     Purple

Doğru (correct modeling):

  +-------------------+
  | GUI Button        |
  | - color : RGB     |
  +-------------------+
           | 1
           v 1
  +-------------------------+
  | RGB                     |
  | - red, green, blue : int|
  +-------------------------+
```

> **Hocanın vurgusu:** Temel kural şudur: neyin değiştiğini düşün ve onu modelle. Burada yalnız renk değişiyor; o hâlde projeye yalnız renk bilgisi eklenmelidir.

Kalıtım yerine `RGB` adında bir renk sınıfı oluşturulur. Kırmızı, yeşil ve mavi bileşenleri 0 (en az) ile 255 (en yoğun) arasında değer alır. Bu üç ana renk birleştirilerek 16 milyondan fazla renk elde edilir; bu, insan gözünün ayırt edebileceğinden fazladır. Hoca başka renk uzaylarının da olduğunu, örneğin yayıncılık uygulamalarında ve donanımında CMYK'nin, bilgisayarla görmede başka renk uzaylarının kullanıldığını, ama çoğu pratik durumda RGB'nin yeteceğini söyledi.

Ardından düğmeden renk nesnesine bire bir bir sahiplik ilişkisi kurulur. Düğme sınıfının boyama (`paint`) metodunun kodu değiştirilir: önce sistemden, renk bilgisi verilerek bir fırça istenir, sonra düğme bu fırçayla o renge boyanır. Şemanın sağ tarafı doğru, sol tarafı yanlış modellemedir.

> **Ek bilgi (derste anlatılmadı):** $256^3 = 16\,777\,216$ olduğundan üç bileşenin her biri 0-255 aralığında olunca 16 milyonu biraz aşan renk elde edilir. CMYK'deki K harfi "key" anlamına gelir ve siyah mürekkebi gösterir.

### 8.3 Hasta-doktor örneği

Bir bilgi sistemi modelleniyor ve slaytta gereksinim belgesinden bir alıntı var (ekrandan, 01:35:00):

> We should keep track of the patients' names, TC ID numbers, birth dates and cell numbers. This information should be stored for doctors, too. In addition, it is required by law to keep the diploma numbers of doctors. We should keep records of treatments applied to a patient, too.

Metin cümle cümle okunarak modellendi:

1. Hastaların adı, kimlik numarası, doğum tarihi ve cep telefonu tutulmalı: `Patient` sınıfı bu alanlarla oluşturulur.
2. Bu bilgiler doktorlar için de tutulmalı: Bütün bu bilgiler doktorda da bulunduğu için `Doctor` sınıfı kalıtımla `Patient`'tan türetilebilir gibi görünür.
3. Yasa gereği doktorların diploma numarası da tutulmalı: `diplomaNr` alanı yeni `Doctor` alt sınıfına eklenir. Buraya kadar her şey yolunda görünür.
4. Hastaya uygulanan tedavilerin kaydı da tutulmalı: `Treatment` sınıfı oluşturulur. Bir hastanın birden çok tedavisi olacağı için bu bire-çok ilişkiyi modellemek üzere `Patient`'a `treatments : Treatment[]` dizisi eklenir.

Bu yapıldığı anda tedavi üyeleri doktora da miras kalır. Doktor da bu bire-çok ilişkiye ve onunla gelen bütün metotlara sahip olur. Bu yanlıştır: doktor bir hasta değildir. Bir doktor hastalanırsa doktor rolünü askıya alıp hasta olmalıdır, ama bu modelde bunu yapmak oldukça zordur.

Hoca burada başka bir ilişki türü önermediğini, kalıtımı kullanan ama daha iyi ve doğru bir modelleme önerdiğini belirtti. Sorun, tedavi ve ilgili metotların doktora miras kalmasıdır. Bu yüzden hasta ile doktor arasında doğrudan kalıtım kurulmamalı, yalnız ortak bilgi hem hastaya hem doktora miras kalmalıdır. Gereksinim metninde "kişi" gibi bir sözcük geçmese de bir `Person` tipi oluşturulur, ortak bilgi bu sınıfa üye alan olarak verilir ve kalıtımla hem `Doctor` hem `Patient` sınıfı oluşturulur. Tedavi bilgisi yalnız `Patient` sınıfında üye alan olarak bulunur. Doktor diploma numarasını tutmaya, ayrıca miras aldığı alanları ve bunlarla ilgili `public` getter ve setter'ları kullanmaya devam eder.

```text
Yanlış modelleme:

  +-------------------------------+  1        *  +-----------+
  | Patient                       |------------->| Treatment |
  | - name, TCID, cellNr : String |              +-----------+
  | - birth : Date                |
  | - treatments : Treatment[]    |
  +-------------------------------+
                 ^
                 |  (incorrect use of inheritance)
  +-----------------------+
  | Doctor                |
  | - diplomaNr : String  |
  +-----------------------+

Doğru modelleme:

            +-------------------------------+
            | Person                        |
            | - name, TCID, cellNr : String |
            | - birth : Date                |
            +-------------------------------+
                           ^
              +------------+-------------+
              |                          |
  +-----------------------+  +-----------------------------+  1      *  +-----------+
  | Doctor                |  | Patient                     |----------->| Treatment |
  | - diplomaNr : String  |  | - treatments : Treatment[]  |            +-----------+
  +-----------------------+  +-----------------------------+
```

> **Hocanın vurgusu:** Soldaki model, gereksinimlerin geri kalanı okunmadan doğrudan sonuca atlandığı için yanlıştır. Gereksinim metni sonuna kadar okunmadan kalıtım kurulmamalıdır.

### 8.4 Değerlendirme

Kalıtım, çalışma süresince değiştirilemeyen, sınıf düzeyinde bir ilişkidir. Bu yüzden deneyimli nesneye yönelik modelleyiciler kalıtımı yalnız ve yalnız açık bir genelleme-özelleme ya da IS-A ilişkisi varsa seçer. Aksi hâlde association, aggregation, composition gibi nesne düzeyindeki ilişkiler kullanılabilir. Bir alternatif de arayüz gerçekleştirmedir (interface implementation); bu, sonraki haftaların konusudur.

Kalıtımın doğru kullanımı her tasarım kalıbının (design pattern) önemli bir parçasıdır. Hoca, yazılım geliştirme alanında profesyonel olmak isteyenlerin bu dersi bitirdikten sonra tasarım kalıplarını mutlaka çalışması gerektiğini söyledi.

## 9. Çok Biçimlilik (Polymorphism) ve super

### 9.1 Problem

Slayttaki hatırlatmalar (ekrandan, 01:45:00):

- Miras alınan bir metodun gövdesinin değiştirilebildiğini ve buna overriding dendiğini öğrendik.
  - Hatırlatma: `final` metotlar override edilemez.
- Bir alt sınıf örneğinin, üst sınıf örneğinin beklendiği her yerde kullanılabildiğini de öğrendik.

Slayttaki örnek kalıtım ağacı:

```text
          +--------------------------+
          | Person                   |
          +--------------------------+
          | + introduceSelf( ):String|
          +--------------------------+
                       ^
     +-----------------+-----------------+
     |                 |                 |
  Student           Employee           Retired
  + introduceSelf( ) + introduceSelf( ) + introduceSelf( )
    : String           : String           : String
```

`Person` sınıfında her zamanki gibi `introduceSelf` metodu vardır. Kalıtımla oluşturulan `Student`, `Employee` ve `Retired` sınıfları bu metodu override etmelidir, çünkü her biri kendini farklı tanıtır. Sıradan bir kişi yalnız adını söyler. Bir öğrenci adına ek olarak nerede öğrenci olduğunu söyler. Bir çalışan nerede ve hangi unvanla çalıştığını söyler. Emekli biri de nereden emekli olduğunu söyler. Bu yüzden alt sınıfların örnekleri kendilerini tanıtırken farklı davranır ve `introduceSelf` override edilir.

Şimdi tipi `Person` olan bir dizi düşünelim; bu dizide `Person` örnekleri beklenir. Genelleme-özelleme sayesinde bu diziye `Student`, `Employee` ya da `Retired` nesneleri de konabilir. Dizideki her nesnenin kendini tanıttığı bir döngü yazılırsa ne olur? İki olasılık vardır:

1. Dizinin tipi `Person` olduğu için içindeki her nesne bir `Person` gibi davranır. Yani bir çalışan, diziden çağrıldığında kendini sıradan bir kişi gibi tanıtır.
2. Her nesne en özelleşmiş biçimiyle davranır. Dizinin tipi `Person` olsa da içindeki bir öğrenci kendini öğrenci olarak tanıtır.

### 9.2 Çok biçimlilik

İkinci durum çok biçimlilik (polymorphism) olarak adlandırılır. Koleksiyonun tipi üst sınıf olsa da, içindeki her nesne en özelleşmiş biçimiyle davranır; bu bir tür biçim değiştirme olduğu için literatürde polymorphism adını alır. Çok önemli bir mekanizmadır ve kalıtımın olağan kullanımıdır.

Sanal makine açısından düşünüldüğünde, her nesnenin `introduceSelf` metodunun doğru ve en özelleşmiş hâli çalışma zamanında belirlenerek çalıştırılır (slaytta: "The correct version of the introduceSelf method is executed in runtime").

Hoca, çok biçimliliğin birçok dilde varsayılan olarak açık olduğunu söyledi. Java'da, C++'ta ve biraz bildiği Smalltalk'ta çok biçimliliğin varsayılan olarak açık olduğunu, C#'ta ise Microsoft'un bu mekanizmayı varsayılan olarak kapattığını ve özel bir komutla açılabildiğini anlattı.

> **Ders sonrası not:** Hoca C#'ta çok biçimliliğin "annotation" denen özel bir komutla açıldığını söyledi. C#'ta metotlar varsayılan olarak sanal değildir; çok biçimli davranış için üst sınıfta metot `virtual`, alt sınıfta `override` anahtar sözcüğüyle işaretlenir. C++'ta da üye fonksiyonlar varsayılan olarak sanal değildir, `virtual` ile işaretlenmeleri gerekir; Java'da ise `final`, `static` ve `private` olmayan metotlar varsayılan olarak çok biçimlidir.

### 9.3 super referansı

Bu durum başka bir soruyu doğurur: bir öğrenci `introduceSelf` metodunu override etmiştir; ama öğrencinin ya da sanal makinenin bu metodun override edilmemiş hâline erişmesi gerekirse ne yapılır? Bu durumda `super` adlı anahtar sözcük kullanılır. Bu aslında bir işaretçidir ve override edilmiş metotların, üst sınıfta kodlanmış önceki hâline götürür (slaytta: "We can access that particular method via the super pointer!").

> **Hocanın vurgusu:** `super` çok önemlidir, çünkü alt sınıfların kurucuları yazılırken kullanılacaktır.

## 10. Uygulama: Person, Employee, Manager, Company

### 10.1 Tasarım

Hoca `super`'in ayrıntılarını bilerek atladığını ve kodlarken göstereceğini söyledi. Slayttaki sınıf şeması (ekrandan, 02:05:00):

```text
+---------------------------+
| Person                    |
| - name : String           |
| + Person( String )        |
| + getName( ) : String     |
+---------------------------+
              ^
              |
+-------------------------------------------+        +-------------------------+
| Employee                                  |<- - - -| Company                 |
| - salary : int                            |        | + main( String[] )      |
| + Employee( name: String, salary: int )   |        +-------------------------+
| + getSalary( ) : int                      |                  :
| + setSalary( int )                        |                  :
+-------------------------------------------+                  :
              ^                                                :
              |                                                :
+-------------------------------------------+                  :
| Manager                                   |<- - - - - - - - -+
| - bonus : int                             |
| + Manager( name: String, salary: int )    |
| + setBonus( int )                         |
| + getSalary( ) : int                      |
+-------------------------------------------+
```

`Person` sınıfında bir ad alanı, adı ilk değerle atayan bir kurucu ve getter vardır. Kalıtımla `Employee` sınıfı oluşturulur; her çalışanın bir maaşı vardır. Her çalışanın bir adı da vardır ve kurucuda adla birlikte maaşa da ilk değer verilmelidir. Maaş için getter ve setter vardır.

Yine kalıtımla `Manager` sınıfı oluşturulur, çünkü her yönetici aynı zamanda bir çalışandır. Her yöneticinin bir primi (bonus) vardır. Prim her ay verilebilir ama isteğe bağlıdır; her yöneticinin primi olmak zorunda değildir. Bu yüzden yöneticinin kurucusu yalnız ad ve maaş alır: her yönetici bir kişi olduğu için adı, bir çalışan olduğu için maaşı vardır. Prim için bir setter vardır. `getSalary` metodu override edilmelidir, çünkü bir yöneticinin net maaşı maaş artı prim olarak hesaplanır. `Employee`'den miras gelen bir `getSalary` vardır; alt sınıfta bu metot açıkça yeniden yazılınca override edilmiş olur.

`Company` sınıfında bire-çok ilişki kullanılmaz; `main` metodunda `Employee` tipinde bir dizi oluşturulur, diziye bir yönetici ve birkaç çalışan konur ve hepsine kendini tanıttırılır.

### 10.2 Person sınıfı

Önce en üstteki sınıf kodlanır, çünkü diğer sınıflar ona dayanarak oluşturulacaktır. `Person` çok basit bir sınıftır: `private String name;` alanı, Eclipse'in "Generate Constructor using Fields" seçeneğiyle oluşturulan kurucu ve ad için bir getter.

### 10.3 Employee sınıfı ve super(...)

`Employee`'nin `Person`'ın alt sınıfı olduğunu, yani `Person`'dan kalıtımla oluşturulduğunu belirtmek için sınıf tanımına `extends` anahtar sözcüğü yazılır: `public class Employee extends Person`. Bu noktada bir derleme hatası çıkar; hoca nedenini göstermek için hatayı bir süre bıraktı.

Çalışanın `private int salary` alanı eklenir ve kurucusu yazılır: `public Employee(String name, int salary)`. Sonra kurucuda çalışanın adı atanmaya çalışılır: `this.name = name;`. Bu çalışmaz, çünkü ad üst sınıf `Person`'dan miras alınsa da üye alanlar `private`'tır ve alt sınıftan doğrudan erişilemez.

Hoca seçenekleri tek tek değerlendirdi:

- Alan `protected` yapılabilir. O zaman atama sorunu kalkar, ama başka bir sorun vardır. Normalde `Person` sınıfı oluşturulurken alt sınıfları hakkında hiçbir şey bilmemelidir. Üst sınıftan alt sınıfa herhangi bir bağımlılık iyi bir modelleme değildir. İleride türetilecek bir alt sınıfa miras kalsın diye alanı `protected` yapmak gerekmez; öyle olsaydı `private` hiç kullanılmaz, hep `protected` kullanılırdı. Bu yanlıştır. Bu yüzden alan `private` bırakılır.
- `Person`'a ad için bir setter eklenip `Employee`'den çağrılabilir. Bu da istenen ve doğru yol değildir.
- `Person`'a varsayılan kurucu eklenip sonra `setName` çağrılabilir. Ama her kişinin bir adı olmalıdır; varsayılan kurucu çağrılmamalıdır.

Doğrusu üst sınıfın kurucusunu, alt sınıf kurucusunun ilk komutu olarak çağırmaktır. Bunun için `super` referansı kullanılır. Yalnız `super` yazmak, üst sınıfın kurucusunu çağırmak anlamına gelir. `Person` kurucusu kişinin adını beklediği için `Employee` kurucusuna verilen `name` parametresi `super` ile üst sınıf kurucusuna aktarılır: `super` yazılır, ardından parantez içinde üst sınıf kurucusunun beklediği parametreler verilir. Bu yapılınca derleme hatası da kalkar.

```java
public class Employee extends Person {
    private int salary;
    public Employee( String name, int salary ) {
        super( name );
        this.salary = salary;
    }
    public int getSalary() { return salary; }
    public void setSalary( int salary ) { this.salary = salary; }
}
```

<!-- BELİRSİZ: Employee sınıfının kodu karelerde tam görünmedi; altyazıdaki adım adım yazımdan ve slayttaki şemadan kuruldu. -->

Bir kural daha vardır: kurucu çağrısı alt sınıf kurucusunun ilk komutu olmalıdır. Hoca bunu göstermek için komutların sırasını değiştirdi; Eclipse "Constructor call must be the first statement in a constructor" derleme hatası verdi.

> **Hocanın vurgusu:** Bu kural öğrenildikten sonra sınav sorusunda `Employee`'nin kurucusu gösterilmeyebilir. Ama üst sınıfın varsayılan olmayan, adı bekleyen bir kurucusu olduğu bilinmelidir. Soruda gösterilmese bile alt sınıfa en azından bir kurucu eklenmeli ve üst sınıf kurucusunun beklediği parametre verilmelidir. Bu, sınav sorusunda fark edilmesi gereken gizli bir bilgidir.

Getter ve setter metotları Eclipse'in oluşturma seçenekleriyle hızlıca eklendi.

### 10.4 Manager sınıfı ve super.getSalary()

`Manager` sınıfı `Employee`'den kalıtımla oluşturulur: `public class Manager extends Employee`. Derleyici yine `Employee`'nin kurucusunun çağrılması gerektiğini söyler. Yöneticinin `private int bonus` alanı eklenir ve kurucusu yazılır: `public Manager(String name, int salary)`.

Burada en üstteki sınıfın değil, doğrudan ebeveynin kurucusuna erişilir. `Manager`, `Employee`'ye kalıtımla bağlı olduğu için `super` referansıyla yalnız doğrudan ebeveyni olan `Employee`'ye erişebilir. `Employee` kurucusu ad ve maaş beklediği için ikisi de `super(name, salary)` ile aktarılır. Sonra `setBonus` metodu eklenir.

Şimdi `getSalary` metodu yazılır. Yöneticinin maaşı, çalışan olarak aldığı maaş artı primdir. İlk deneme `return salary + bonus;` olur. Bu çalışmaz, çünkü `salary` alanı ebeveyn `Employee` sınıfında tanımlıdır ve doğrudan erişilemez.

> **Hocanın vurgusu:** Lütfen `salary` alanını da `protected` yapmayın; bunun daha iyi yolları var.

Alana doğrudan erişilemez, ama üst sınıfta onun için bir getter vardır. İkinci deneme `return getSalary() + bonus;` olur (ekrandan, 02:20:00). Derleme hatası kalkar, ama bir hata (bug) ortaya çıkar. Bu `getSalary` çağrısı `Manager` sınıfının kendi `getSalary` metodunu çağırır. Yani metot kendini tekrar tekrar, sonsuza kadar çağırır ve sonunda yığın taşması (stack overflow) hatası alınır.

İstenen, `Employee` sınıfında tanımlı, override edilmemiş `getSalary` metoduna erişmektir. Bunun için yine `super` referansı, bu sefer noktayla kullanılır: `super.getSalary()`. Böylece üst sınıftaki override edilmemiş hâl çağrılır ve üzerine prim eklenir. Eclipse'te Ctrl tuşu basılıyken `super.getSalary` üzerine tıklandığında üst sınıftaki `getSalary` metoduna gidilir.

Hoca bir kural daha ekledi: `super`, üst sınıf kurucusunu çağırmak için yalnız bir kez kullanılabilir. Örneğin `Employee`'de biri adı, biri maaşı alan iki kurucu olsaydı, `Manager` bunların ikisini birden çağıramazdı, yalnız birini çağırabilirdi. İki `super(...)` çağrısı içeren kod yanlıştır.

### 10.5 Company sınıfı ve çok biçimli dizi

Test kodu derste hazır örnek kodlardan kopyalandı (ekrandan, 02:25:00 ve 02:45:00; kişi adları genel ifadeyle değiştirildi):

```java
package week07b;

public class Company {

    public static void main(String[] args) {
        Employee[] staff = new Employee[3];
        Manager boss = new Manager( "<yönetici adı>", 8000 );
        boss.setBonus( 2500 );
        staff[0] = boss;
        staff[1] = new Employee( "<çalışan 1>", 7500 );
        staff[2] = new Employee( "<çalışan 2>", 7000 );
        for( Employee author : staff )
            System.out.println( author.getName() + " " + author.getSalary( ) );
    }
}
```

`staff` adlı dizinin elemanları `Employee` tipindedir ve üç elemanı vardır. İlk eleman aslında bir yöneticidir: `boss` adlı yöneticinin maaşı 8000'dir ve bu maaşa 2500 prim eklenir. Bu nesne referansı dizinin ilk elemanı yapılır. Ardından iki çalışan daha oluşturulur; bunlar ayrı nesne referanslarına konmaz, oluşturuldukları anda dizide uygun yerlere atanır.

For-each döngüsünün sözdizimi şöyledir: döngü `staff` dizisinin elemanlarını dolaşır. Dizi `Employee` tipinde olduğu için geçici `author` nesnesinin tipi de `Employee`'dir. Bu nesne 0 indisli ilk elemandan başlayarak her yinelemede sıradaki elemanı gösterir ve dizinin sonuna kadar gider.

Programın çıktısı (ekrandan, 02:35:00; adlar genel ifadeyle değiştirildi):

```text
<yönetici adı> 10500
<çalışan 1> 7500
<çalışan 2> 7000
```

Çok biçimlilik çalışmıştır. Dizinin ilk elemanı bir çalışandır, ama aslında bir yöneticidir. Dizideki her elemanın `getSalary` metodu çağrılsa da, yönetici olan ilk eleman maaşını maaş artı prim olarak bildirmiştir: $8000 + 2500 = 10500$. `getSalary`'nin override edilmiş, en özelleşmiş, çok biçimli hâli Java sanal makinesi tarafından otomatik çağrılmıştır. Bu çıktı, aynı sınıflar derlenip çalıştırılarak doğrulandı.

`getSalary` içinde `super` yazılmasaydı, `Company` çalıştırıldığında yığın taşması hatası alınırdı. Hoca bunun, daha önce kişi ve araba arasındaki çift yönlü ilişkide gösterilen durumla aynı olduğunu hatırlattı.

### 10.6 Klasik for döngüsü

For-each yerine klasik `for` döngüsü de sorunsuz kullanılabilir:

```java
for( int i = 0; i < staff.length; i++ )
    System.out.println( staff[i].getName() + " " + staff[i].getSalary() );
```

İki döngü aynı etkiyi yapar ve aynı çıktıyı iki kez üretir.

### 10.7 Alt sınıfa özgü metoda erişim ve aşırı yüklenmiş kurucu

Hoca, yöneticinin neden ayrı bir referansla tanımlandığını göstermek için kodun bir kopyasını (`Company2`) oluşturdu. `boss` referansı kaldırılıp yönetici de diğer çalışanlar gibi doğrudan diziye konunca kod derlenir, ama yöneticinin primi yoktur; çalıştırıldığında yöneticinin maaşı yalın maaş olarak hesaplanır.

Prim nasıl verilir? `staff[0].setBonus(...)` yazılmak istenir, ama böyle bir metot yoktur. Çünkü `staff` dizisi `Employee` tipindedir ve `Employee` sınıfının `setBonus` metodu yoktur; bu referansla ona erişilemez. `new Manager(...).setBonus(2500)` gibi bir yazım ya da ek parantezler de işe yaramaz.

Çözüm, `Manager` sınıfına primi de alan ikinci, aşırı yüklenmiş (overloaded) bir kurucu eklemektir (ekrandan, 02:55:00):

```java
public class Manager extends Employee {
    private int bonus;
    public Manager( String name, int salary ) {
        super( name, salary );
    }
    public Manager( String name, int salary, int bonus ) {
        super( name, salary );
        this.bonus = bonus;
    }
    public void setBonus( int bonus ) { this.bonus = bonus; }
    public int getSalary( ) {
        return super.getSalary() + bonus;
    }
}
```

Bu kurucu çağrılarak yönetici doğrudan diziye konabilir (ekrandan, 02:35:00):

```java
staff[0] = new Manager( "<yönetici adı>", 8000, 2500 );
```

Bu sefer derleme hatası yoktur ve yöneticinin maaşı primiyle birlikte 10500 olarak yazılır.

Doğru iki yol şunlardır:

- Alt sınıfa ikinci bir kurucu eklenir ve alt sınıfta tanımlanan ek üye alanlar bu kurucuyla verilir.
- Alt sınıf tipinde ayrı bir referans tanımlanır, nesne istenildiği gibi hazırlanır, sonra çok biçimli diziye konur.

Hoca tip dönüştürme (typecasting) adlı bir konunun ileride öğrenileceğini, ama bunun iyi ya da tercih edilen bir yol olmadığını söyledi. Bu yöntemin yalnız birkaç özel kullanım durumu vardır; öğrenilecek ama derste kullanılmayacaktır.

## 11. Overloading, Overriding ve final Sınıflar

> **Hocanın vurgusu:** Overriding ile overloading karıştırılmamalıdır.

Overloading (aşırı yükleme) kalıtım olmadan yapılabilir: kurucular ve diğer metotlar aynı adla farklı parametrelerle yeniden tanımlanabilir. Overriding ise kalıtımla yakından ilgilidir; yapılabilmesi için bir kalıtım hiyerarşisi olmalıdır. Overloading her sınıfta yapılabilir.

Önemli bir kural daha: `final` ve `public` metotların yanı sıra, üst sınıfın `private` metotları da override edilemez.

> **Ders sonrası not:** Hoca "final public metotlar override edilemez" dedi; kural `final` olan bütün metotlar için geçerlidir, erişim belirtecinden bağımsızdır.

Bir sınıfın kalıtımda üst sınıf olarak kullanılması istenmiyorsa, o sınıf `final` olarak işaretlenebilir; yani `final` kuralı sınıf kapsamında da geçerlidir. Hoca bunu `NonInheritable` adlı bir sınıfla gösterdi:

```java
public final class NonInheritable {
}

// Başka bir dosyada:
public class NoWay extends NonInheritable {   // derleme hatası
}
```

Eclipse yeni sınıf oluştururken bu sınıfı üst sınıf olarak seçme olanağı bile vermedi. `extends` elle yazıldığında derleyici, `final` bir sınıfın alt sınıfının oluşturulamayacağını söyleyen bir hata verdi.

## 12. Object Sınıfı ve toString

### 12.1 Kozmik üst sınıf

`java.lang` paketinde `Object` adlı bir sınıf vardır. Bu, Java'daki "kozmik üst sınıf"tır, yani bütün sınıfların örtük üst sınıfıdır. Örneğin `Person` sınıfı kodlanırken hiçbir şey yazılmasa da `Person` aslında `Object` sınıfını genişletir.

Java sanal makinesi bu sınıfa, çağrılabilecek her farklı sınıf tipini ve o sınıflardan oluşturulabilecek her farklı nesneyi yönetebilmek için ihtiyaç duyar. Nesnelere bellek ayırabilmeli, kullanılmayan nesneleri silinebilir olarak işaretleyebilmeli ve nesneleri gereken her şekilde yönetebilmelidir. Bu yüzden `Object` sınıfı dile en baştan beri dahildir.

İstenirse yazılan sınıflarda `Object`'in bazı metotları override edilebilir. Override edilmesi en yararlı olanı, bir önceki saatte görülen `toString` metodudur. `toString`, nesnenin bir insanın kolayca okuyabileceği metin gösterimini döndürür. Şimdiye kadar `introduceSelf` metodu kodlanıyordu: önce çıktıyı doğrudan konsola yazıyordu, sonra nesne hakkında metin döndürecek biçime getirildi. Bundan sonra `introduceSelf` bırakılacak ve sınıflarda `toString` override edilecektir. Böylece üye alanlara tek tek erişmek yerine nesnenin metin gösterimi kolayca oluşturulur.

### 12.2 toString override edilmezse

O ana kadar `Person`, `Employee` ve `Manager` sınıflarında `toString` yoktu; bu yüzden nesneler yazdırılırken ilgili üye alanlara tek tek erişmek gerekiyordu. Bir nesne, metin beklenen bir bağlamda verildiğinde `toString` metodu çalışır. Döngü `System.out.println( author );` olarak değiştirilip çalıştırıldı (ekrandan, 02:45:00):

```text
week07b.Manager@1c4af82c
week07b.Employee@123a439b
week07b.Employee@7de26db8
```

Her satırın ilk kısmı paket adı ve sınıf adıdır; Java terminolojisinde buna tam nitelenmiş ad (fully qualified name) denir. Ardından bir `@` karakteri ve onaltılık bir sayı gelir. Hocaya göre bu sayı nesnenin bellek adresi değil, bellek adresine dayanan benzersiz tanımlayıcıya uygulanan bir özet (hash) fonksiyonunun sonucudur.

> **Ders sonrası not:** Hoca bu fonksiyonu "birebir ve örten" diye niteledi ve her nesne için sayının benzersiz olduğunu söyledi. `Object.hashCode()`'un varsayılan değerinin farklı nesneler için farklı olması yaygındır ama Java belirtimi bunu garanti etmez; iki farklı nesnenin özet değeri aynı çıkabilir.

Hoca döngüden sonra `System.out.println(boss);` satırını ekledi. Dizinin ilk elemanı `boss` olduğu için, dizi elemanı üzerinden de `boss` referansı üzerinden de aynı nesneye ulaşılır; son satırın ilk satırla aynı olması beklenir. Çalıştırıldığında gerçekten aynı tip ve aynı sayı görüldü. Bu, hata ayıklamada yararlı olabilir. Ama kullanıcı için anlamlı bir çıktı istenirse her sınıfta `toString` override edilir.

### 12.3 toString override edildiğinde

`Person` sınıfında:

```java
public String toString() { return name; }
```

`Employee` sınıfında ada doğrudan erişilemez; bu yüzden getter'lar kullanılır:

```java
public String toString() { return getName() + " " + getSalary(); }
```

Hoca burada `salary`'ye doğrudan erişilebileceğini, ama `getSalary()` çağırmanın daha güvenli olduğunu söyledi. Aynı ifade `Manager`'da da kullanılacaktır ve orada `getSalary()`, üst sınıftaki değil, `Manager`'daki override edilmiş, en özelleşmiş hâli gösterir. Çalıştırıldığında her nesnenin `toString`'i çağrıldı ve adlar ile maaşlar yazıldı; yönetici yine 10500 ile göründü (ekrandan, 02:50:00).

### 12.4 Override zincirinden yararlanmak

`Employee`'nin `toString`'i, `Person`'ınkinin üzerine ekleme yapacak biçimde de yazılabilir:

```java
public String toString() { return super.toString() + " " + getSalary(); }
```

Böyle kaydedilip çalıştırıldığında da çalışanlar maaşlarını doğru biçimde ve bir kişi olarak adlarını söyleyerek gösterir.

Ardından hoca `Manager`'daki `toString`'i yoruma aldı (ekrandan, 02:55:00). `Manager` artık `toString`'i override etmez; `Employee`'den gelen `toString` kalıtımla `Manager`'a geçer. Bu metot çalışırken `getSalary`'nin override edilmiş hâlini çağırır. Program çalıştırıldığında yönetici yine primli maaşıyla (10500) göründü. Üst sınıftan gelen `toString` yöneticiye geçerken `getSalary` metodu override edilmiş hâliyle çağrılmıştır; çok biçimlilik en özelleşmiş hâle kadar gider.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:29:08): `Tariff` için sıradan bir sınıf oluşturmak yerine enum kullanmakla ne kazanılır?

> **Çözüm:** Enum, tanımlı örnekler (`NETFREE`, `NET4`, `NET6`) dışında yeni bir değer oluşturulmasını engeller; kurucusu `private` olduğu için dışarıdan yeni tarife tanımlanamaz. Böylece işletmenin belirlediği kurallar ve sınırlar kodla zorlanır ve hata olasılığı azalır (Bölüm 4.3).

**Soru 2** (derste sözlü, 00:44:40): `Person`-`Subscription`-`Tariff` şemasındaki `1` çoklukları, bir tarifenin yalnız bir aboneliğe atanabileceği anlamına mı gelir?

> **Çözüm:** Hayır. Çokluk, ilişkinin o ucundaki nesne sayısını söyler: her abonelik tek bir tarifeyle ilişkilidir. Farklı abonelikler aynı tarife nesnesine bağlanabilir. Çokluk nesnelerin aynı ya da farklı olduğunu söylemez (Bölüm 4.6).

**Soru 3** (ekrandan, 01:35:00): Aşağıdaki gereksinim metnini UML sınıf şemasıyla modelleyin: "We should keep track of the patients' names, TC ID numbers, birth dates and cell numbers. This information should be stored for doctors, too. In addition, it is required by law to keep the diploma numbers of doctors. We should keep records of treatments applied to a patient, too."

> **Çözüm:** `Doctor`'ı `Patient`'tan türetmek yanlıştır, çünkü tedavi kayıtları da doktora miras kalır. Doğru model: `Person` (`name, TCID, cellNr : String`, `birth : Date`) üst sınıfı; ondan türeyen `Doctor` (`diplomaNr : String`) ve `Patient` (`treatments : Treatment[]`); `Patient`'tan `Treatment`'a bire-çok ilişki (Bölüm 8.3).

**Soru 4** (ekrandan, 01:30:00): Gri bir GUI düğmesinin kırmızı, sarı ve mor sürümleri gerekiyor. `Red`, `Yellow`, `Purple` alt sınıflarını türetmek doğru bir modelleme midir?

> **Çözüm:** Hayır. Değişen yalnız renk olduğu için renk modellenir: `red, green, blue : int` alanlı bir `RGB` sınıfı oluşturulur ve düğmeye `color : RGB` alanıyla bire bir bağlanır; düğmenin boyama metodu bu rengi kullanır (Bölüm 8.2).

**Soru 5** (derste sözlü, 02:49:06): `Employee` tipindeki `staff` dizisi, içine konan `Manager` nesnesinin prim değerini saklayabiliyor mu?

> **Çözüm:** Nesne, `Employee` dizisine konduğunda bütünlüğünü kaybetmez; prim değeri nesnenin kendisinde saklı kalır ve çok biçimlilik sayesinde `getSalary()` primli maaşı döndürür. Ancak dizi referansı `Employee` tipinde olduğu için bu referans üzerinden `getBonus` ya da `setBonus` çağrılamaz. Prime erişmek için ya ayrı bir `Manager` referansı (`boss`) kullanılır ya da tip dönüştürme yapılır; hoca tip dönüştürmenin normalde tercih edilmemesi gerektiğini söyledi.

**Soru 6** (derste sözlü, 02:49:00): Bir alt sınıf kurucusunda üst sınıfın kurucusu birden fazla kez çağrılabilir mi? <!-- BELİRSİZ: Sohbetten okunan sorunun ilk kısmı altyazıda bozuk ("Forundan acaba constructor'ı çağırmak olabilir mi"); hocanın "olamaz dedik" cevabı, daha önce anlattığı "super(...) yalnız bir kez ve ilk satırda" kuralına işaret ediyor. -->

> **Çözüm:** Hayır. `super(...)` alt sınıf kurucusunun ilk komutu olmalıdır ve yalnız bir kez kullanılabilir (Bölüm 10.4).

**Soru 7** (ekrandan, 02:20:00): `Manager` sınıfında `getSalary()` aşağıdaki gibi yazılırsa ne olur? Doğrusu nedir?

```java
public int getSalary( ) {
    return getSalary() + bonus;
}
```

> **Çözüm:** Derleme hatası vermez, ama çağrı `Manager`'ın kendi `getSalary` metoduna gider; metot kendini sonsuza kadar çağırır ve çalışma zamanında `StackOverflowError` alınır. Doğrusu `return super.getSalary() + bonus;` yazmaktır (Bölüm 10.4).

## Dersin Toparlaması

Ders iki ana bölümden oluştu. İlk bölümde enum'ların nesneye yönelik dillerde tam birer sınıf olduğu görüldü: sınırlı bir değer kümesi tanımlarlar, her değer sınıfın statik bir örneğidir, kurucuları `private`'tır ve değer listesi gövdenin ilk satırıdır. Tarife-abonelik-kişi örneğiyle enum'un iş kurallarını kodla zorlamaya nasıl yardım ettiği ve bir enum örneğindeki değişikliğin ona bağlı bütün nesnelere nasıl yansıdığı gösterildi.

İkinci bölümde kalıtım işlendi: sınıf düzeyinde, tek yönlü bir ilişkidir; alt sınıf üyeleri reddedemez ama metot gövdelerini override edebilir; genelleme-özelleme ve IS-A ilişkisi olarak yerine geçebilirlik sağlar. Renkli düğme ve hasta-doktor örnekleri kalıtımın ne zaman yanlış kullanıldığını gösterdi. Çok biçimlilik, üst sınıf tipindeki bir dizide her nesnenin en özelleşmiş metodunun çalışması olarak tanımlandı. `Person`-`Employee`-`Manager` uygulamasında `super(...)` ile kurucu zinciri, `super.getSalary()` ile override edilmiş metodun üst sınıftaki hâline erişim, aşırı yüklenmiş kurucu, `final` sınıflar, `Object` sınıfı ve `toString`'in override edilmesi kodla gösterildi. Hoca, kalıtımın ardından soyut sınıfların ve arayüzlerin işleneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
