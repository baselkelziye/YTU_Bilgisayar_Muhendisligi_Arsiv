# Ders 8 Genişletilmiş Notu: Enum, İstisna Yönetimi ve JUnit ile Birim Testi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İleri Konulara Giriş
- 2. Basit (Primitive) Enum Türleri
- 3. Enum Sınıfları
- 4. Tarife, Abonelik ve Kişi Örneği
- 5. İstisna Yönetimine Giriş
- 6. İstisna Sınıf Hiyerarşisi
- 7. try-catch ve throws
- 8. Birden Çok catch ve finally Bloğu
- 9. Örnek: CAD Dosyası Okuma
- 10. Kendi İstisna Sınıfımızı Yazmak
- 11. Örnek: ImpossibleInfo ve Person
- 12. JUnit ile Birim Testi
- 13. JUnit 4 ve Annotation'lar
- 14. Örnek: Film Kiralama Uygulaması
- 15. Film Kiralama Uygulamasının Testleri
- 16. Elle Test Etmenin Sakıncaları
- Örnek Sorular

## 1. İleri Konulara Giriş

Bir önceki ders arayüzlerle (interface) bitmişti. Bu derste enum türleriyle başlandı. Hoca, enum'dan sonraki konuların Java dilinin daha ileri özellikleri olduğunu belirtti. Özellikler ilerledikçe farklı programlama dilleri arasında daha az ortak olurlar. Nesneye yönelik her dilde enum türü vardır, ama ayrıntılar dilden dile değişir; örneğin derste gösterilen enum kodu C#'a doğrudan taşınamayabilir. Buraya kadar işlenen konular ise C# gibi benzer dillerle büyük ölçüde ortaktır.

Ders, önceki derslerde olduğu gibi büyük ölçüde İngilizce anlatıldı; bazı kısımlar ve dersin sonundaki film kiralama örneğinin açıklaması Türkçe yapıldı. Kayıt bir Zoom oturumudur; hoca slaytları PowerPoint'te, kodları Eclipse'te gösterdi.

## 2. Basit (Primitive) Enum Türleri

Enum, İngilizce "enumeration" (numaralandırma) sözcüğünün kısaltmasıdır. Enum, örnekleri yalnız birkaç farklı durumda olabilen özel bir sınıftır.

Bazen bir değişken yalnız sınırlı bir değer kümesinden değer almalıdır (ekrandan, 00:15:00). Örneğin pizza dört boyda satılıyor olabilir: küçük, orta, büyük ve çok büyük. Giysi satıyorsanız boylar XS, S, M, L, XL, XXL olabilir. Ama örneğin "T" diye bir boy yoktur.

Enum bilmeyen biri bu boyları tam sayılarla (`1, 2, 3, 4`) ya da tek karakterle (`S, M, L, X`) kodlayabilir. Çok küçük ya da XXL gibi boylar da varsa tek karakter yetmez ve string'e geçmek gerekir. Bu düzen hataya çok açıktır: bir değişkene `0` ya da küçük harfli `m` gibi yanlış bir değer kolayca atanabilir. Java büyük-küçük harfe duyarlı bir dildir; boyut için büyük `M` kullanılırken bir kullanıcı ya da programcı farkında olmadan küçük `m` girerse bu bir hatadır.

Java'da enum iki biçimde tanımlanabilir: basit (primitive) enum ve nesne olarak enum. Enum yalnız bir tür tanımlayıcısı olarak kullanılacaksa basit biçim yeterlidir (ekrandan, 00:15:00):

```java
public enum Size {
    SMALL, MEDIUM, LARGE, EXTRA_LARGE;
}
```

Kullanımı:

```java
Size s = Size.MEDIUM;
```

Enum değerlerine istediğiniz adı verebilirsiniz, ama geleneksel olarak tamamen büyük harf kullanılır. `Size` türünde bir değişkene değer verirken önce enum'un adı (aslında bir sınıf adı), sonra nokta, sonra olası değerlerden biri yazılır. Bunlar büyük-küçük harfe duyarlıdır: `Size.Medium` yazılamaz. Yalnız `MEDIUM` ya da `M` de yazılamaz, çünkü `MEDIUM` aslında `Size` enum'unun bir örneğidir. Slayttaki ifadeyle, aslında `Size` adlı bir sınıf tanımlanmış ve bu sınıftan yalnız dört statik örnek oluşturulabileceği zorunlu kılınmıştır.

## 3. Enum Sınıfları

Bu örnekte `SMALL`, `MEDIUM`, `LARGE` ve `EXTRA_LARGE` aslında örnektir, yani nesnedir. Nesne oldukları için üye alanları, kurucuları ve metotları olabilir (ekrandan, 00:20:00):

- Öğrendiğimiz basit enum aslında bir sınıf tanımıdır.
- Enum'un her üyesi o sınıfın bir örneğidir.
- Enum'un, önceden tanımlanmış olanlar dışında başka üyesi olamaz.
- Enum türünün de diğer sınıflar gibi üye alanları, metotları ve kurucuları olabilir.
- Enum sınıfının kurucusu `private` olmalıdır.

Kurucunun private olması, derste karşılaşılan tek private kurucu durumudur. Gerekçesi şudur: ilk satırda tanımlananlar dışında hiçbir değer tanımlanabilmemelidir. İkinci kural, örnek tanımlarının kodun ilk satırı olmasıdır.

Hoca bir telekom operatörü örneği verdi. Operatör son kullanıcılara erişim paketleri satıyor ve farklı seçenekleri olan bir tarife tanımlamak istiyor (ekrandan, 00:20:00):

```java
package nyp08;
public enum Tariff {
    NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40);   // Bu, kodun ilk satırı olmalı!
    private int quota, speed, fee;
    private Tariff( int quota, int speed, int fee ) {
        this.quota = quota; this.speed = speed; this.fee = fee;
    }
    public int getQuota() { return quota; }
    public int getSpeed() { return speed; }
    public int getFee() { return fee; }
}
```

`NETFREE`, `NET4` ve `NET6` verilen adlardır; adlardan sonraki değerler aslında üç parametreli private kurucuya yapılan çağrılardır. Birinci parametre aboneliğin kotası, ikincisi hızı, üçüncüsü ücretidir. Buna göre:

| Tarife | Kota (GB) | Hız (Mbps) | Ücret |
|---|---|---|---|
| `NETFREE` | 0 (kota yok) | 4 | 60 |
| `NET4` | 4 | 8 | 30 |
| `NET6` | 6 | 8 | 40 |

<!-- BELİRSİZ: Hoca NET6 ücretinin birimini bir yerde "40 EUR" diye söyledi; diğer tarifelerde lira dedi. Slaytta birim yok. -->

İsterseniz getter ekleyebilirsiniz. Hoca setter eklemeyi önerilmeyen bir şey olarak andı: her tarifeden yalnız bir nesne olduğu için bir tarifenin durumu değiştirilirse o tarifeyi kullanan her yer değişir. İstenen buysa yapılabilir, değilse yapılmamalıdır.

## 4. Tarife, Abonelik ve Kişi Örneği

Örnekte tarifeler kişilere (`Person` örneklerine) satılacak. Farklı kişiler farklı tarifelere abone olabilir ve bir aboneliğin başlangıç ve bitiş tarihi olmalıdır. Bu yüzden kişi doğrudan tarifeyle ilişkilendirilmez; araya bir `Subscription` (abonelik) sınıfı konur. Her kişinin bir aboneliği olur ve her abonelik bir tarifeyle ilişkilidir.

Test sınıfının `main` metodunda önce bir tarife nesnesi tanımlanır. Değişkene istenen ad verilebilir, ama değer enum değerlerinden biri olmalıdır; örnekte `Tariff.NET4` olduğu için değişkenin adı `tariff4` yapılmıştır. Sonra bir kişi tanımlanıp bu tarifeye abone edilir, bir başka kişi de başka bir tarifeye abone edilir ve kişilerin `toString` metotları çalıştırılır.

Hoca slayttaki örnekle biraz oynamak için Eclipse'te koda eklemeler yaptı. Ücreti artırmak gerekebileceği için `Tariff`'e bir ücret setter'ı ve her üyenin değerini yazan bir `toString` ekledi. `Subscription` sınıfı şöyledir (ekrandan, 00:25:00):

```java
package nyp08;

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

Abonelikte bir başlangıç tarihi var, bitiş tarihi yok. `Date` sınıfı `java.util` paketindedir ve ileride ayrıntılı işlenecek. Varsayılan kurucuyla oluşturulan bir `Date` nesnesi oluşturulma anının tam tarih ve saatini gösterir. Adı "date" olsa da Java'daki `Date` sınıfı saat, dakika, saniye ve milisaniyeyi de tutar; yani aslında tarih ve saattir.

Test kodu şöyledir (ekrandan, 00:30:00; örnekteki kişi adları burada genel adlarla değiştirildi):

```java
package nyp08;

public class Test {
    public static void main(String[] args) {
        Tariff tariff4 = Tariff.NET4;
        Person kisiA = new Person("Kişi A");
        kisiA.subscribeTo(tariff4);
        Person kisiB = new Person("Kişi B");
        kisiB.subscribeTo(tariff4);
        tariff4.setFee(35);
        System.out.println(kisiA);
        Tariff.NET4.setFee(40);
        Tariff tariff5 = Tariff.NETFREE;
        Person kisiC = new Person("Kişi C");
        kisiC.subscribeTo(tariff5);
        System.out.println(kisiA);
        System.out.println(kisiB);
        System.out.println(kisiC);
    }
}
```

Bir enum örneğinin metodu, ona işaret eden bir referans üzerinden (`tariff4.setFee(35)`) ya da doğrudan enum adı üzerinden (`Tariff.NET4.setFee(40)`) çağrılabilir. Ücret başta 30 iken önce 35'e, sonra 40'a çıkarılır. Konsol çıktısı (ekrandan, 00:30:00):

```text
Kişi A, Tariff: Quota: 4, speed: 8, fee: 35, begin: Wed Apr 19 14:27:13 TRT 2023
Kişi A, Tariff: Quota: 4, speed: 8, fee: 40, begin: Wed Apr 19 14:27:13 TRT 2023
Kişi B, Tariff: Quota: 4, speed: 8, fee: 40, begin: Wed Apr 19 14:27:13 TRT 2023
Kişi C, Tariff: Quota: 0, speed: 4, fee: 60, begin: Wed Apr 19 14:27:13 TRT 2023
```

İlk satırda `NET4` ücreti 35'tir. Tarih alanı nesnenin oluşturulduğu anı gösterir; `TRT` Türkiye saati anlamına gelir. Hoca, yaz saati uygulaması sürseydi burada GMT'ye göre bir fark yazacağını belirtti. İkinci artıştan sonra ücret 40 olur; aynı tarifeye abone olan ikinci kişinin ücreti de 40'tır. `NETFREE`'ye abone olan kişinin ücreti 60'tır.

Buradan çıkan sonuç: bir tarife örneğinin durumu değiştirildiğinde, o örneğe işaret eden bütün referanslar güncel durumu görür.

> **Ders sonrası not:** Bu çıktı, ekrandaki `Tariff`, `Subscription` ve `Test` kodları ile anlatımdan kurulan basit bir `Person` sınıfıyla (`toString`: ad + ", " + abonelik) Java 25'te çalıştırılarak doğrulandı; tarih alanı dışında aynı çıktı elde edildi. `Person` sınıfının kodu karelerde görünmüyor.

### 4.1 Değerli Müşteri Senaryosu

Hoca şu soruyu sordu: bir müşteri çok daha uzun süredir abone ve ona indirim yapmak istiyoruz, ama aynı tarifedeki diğer müşteriye yapmak istemiyoruz. Bunu nasıl yaparız? En iyi yer `Subscription` sınıfıdır. Oraya bir indirim oranı üye alanı eklenir ve gerçek ücret hesaplanırken tarifenin ücreti doğrudan kullanılmaz, her zaman abonelik kaydı (`Subscription` örneği) kullanılır. Hoca bunu öğrencilere alıştırma olarak bıraktı (bkz. Örnek Sorular).

### 4.2 Enum Özeti

Enum C dilinden bilinen bir yapıdır; bu derste onun nesneye yönelik sürümü öğrenildi. Enum'un kurucusu olabilir ama `private` olmalıdır ve nesne tanımları ilk satırda olmalıdır. Bunun dışında enum içinde sıradan bir sınıftaki gibi her türlü nesneye yönelik kod yazılabilir.

## 5. İstisna Yönetimine Giriş

Hoca istisna yönetimini (exception handling) "ciddi bir konu" diye tanıttı. İstisna, beklenmeyen bir olayın meydana gelmesi demektir. Hoca, bilgisayar mühendisleri dahil her teknik kişinin bilmesi gereken Murphy Yasası'nı araştırmayı önerdi.

Bir yazılım çalışırken birçok farklı hata kaynağıyla karşılaşılabilir:

- **Kullanıcının yanlış girdisi:** Program kullanıcıdan tam sayı beklerken kullanıcı karakter girerse kod bu yanlış girdiyi işleyemez ve program akışı durur.
- **Programcının hatalı kodu:** Null bir nesnenin metodu çalıştırılmaya çalışıldığında null pointer exception görülmüştü. Araba ve kişi sınıfları arasında iki yönlü ilişki kurulurken bazı yerlerde stack overflow hatası alınmıştı.
- **Java sanal makinesindeki hatalar:** Olasılığı daha düşüktür ama mümkündür.
- **Kontrol edilemeyen dış etkenler:** İnternet trafiği, dosya erişim hakları gibi her şeyi kontrol edemeyiz.

Dosya erişim hakları için hoca şu örneği verdi: uygulama ayarları bir metin dosyasında tutuluyor olsun. Kodu biz çalıştırdığımızda sorun yoktur. Ama kod bizim kadar yönetici yetkisi olmayan bir kullanıcıya verilir ve program kısıtlı bir klasöre kurulursa, o kullanıcı programı çalıştırdığında bu dosyaya erişemez. Bunu biz kontrol edemeyiz. Ek kod yazabiliriz, ama öngöremediğimiz çok daha fazla senaryo olacaktır.

Bu senaryoların hepsini öngöremeyiz, ama mümkün olduklarının farkında olmalı ve onlarla başa çıkmalıyız. Her sorunu çözmek zorunda değiliz; ama en azından kullanıcıya bir şeylerin ters gittiğini ve olası nedenini bildirmeli, sonra programı güvenli biçimde sonlandırmalıyız. Hoca bunu "bizim işimiz" diye vurguladı.

Hatalarla başa çıkmanın birden fazla yolu vardır:

- **Boolean dönüş değerleri:** Daha önce kullanılan bir tekniktir; bazı metotlar işlem başarılıysa `true`, değilse `false` döndürür.
- **GUI form bileşenlerinin hazır denetimleri:** Bir metin alanının özelliği "burada tam sayı olmalı" diye tanımlanırsa, kullanıcı metin girse bile bileşen bunu kabul etmez ve örneğin varsayılan değer olan sıfıra döner. Bu derste GUI konuları işlenmeyecek.
- **İstisna yönetimi:** Bir hata algılama biçimidir. Bir hata algılandığında genellikle kullanıcıya bir şeylerin ters gittiği ve mümkünse nedeni bildirilir, sonra program güvenli biçimde sonlandırılır.

## 6. İstisna Sınıf Hiyerarşisi

Java'da her istisna bir sınıfla modellenir ve bunun için bir kalıtım hiyerarşisi vardır (ekrandan, 00:40:00):

```text
Throwable
├── Error                  (unchecked)
└── Exception
    ├── IOException        (checked)
    └── RuntimeException   (unchecked)
```

Hiyerarşinin kökünde `Throwable` sınıfı vardır; alt sınıfları `Error` ve `Exception`'dır. `Error` sınıfı örneğin Java sanal makinesindeki hatalar için kullanılır. `Exception`'ın iki alt sınıfı vardır: `IOException` ve `RuntimeException`. Derste yaprak sınıflar olan `Error`, `IOException` ve `RuntimeException` kullanılacak; `Error`'ı ele almak isteğe bağlı olduğu için onunla pek uğraşılmayacak.

Diyagramdaki "unchecked" ve "checked" notları önemlidir:

- Bir istisna **denetlenmeyen (unchecked)** ise onu ele almak zorunda değiliz; istersek ele alabiliriz.
- Bir istisna **denetlenen (checked)** ise, oluşabileceği her yerde ele alınmak zorundadır.

Kendi istisnalarımızı da yazabiliriz. Bunun için uygun bir çocuk istisna sınıfı seçilip ondan kalıtım yapılır: denetlenen bir istisna istiyorsak `IOException`'dan, denetlenmeyen bir istisna istiyorsak `RuntimeException`'dan.

`Error`'ın bir alt sınıfı örneğin `java.lang.UnsupportedClassVersionError`'dır. Kodu çok eski (örneğin 10 yıllık) bir geliştirme ortamından en yenisine taşırken bu hatayla karşılaşılabilir.

Paketler de önemlidir. `Error` ve `RuntimeException` sınıfları `java.lang` paketindedir; bu yüzden kullanmak için bir şey import etmek gerekmez. `IOException` ise `java.io` paketindedir; `IOException` ya da alt sınıflarıyla veya yazacağınız denetlenen bir istisnayla çalışacaksanız `java.io` paketini import etmelisiniz.

- **`RuntimeException`:** Çoğunlukla bizim hatalı kodumuzdan kaynaklanır: null pointer exception, index out of bounds exception, stack overflow gibi.
- **`IOException`:** Bir dosya ya da ağ işlemi sırasında bir şeylerin ters gittiği anlamına gelir. Java komut satırını, dosyaları ve ağ paketlerini aynı biçimde girdi-çıktı kaynağı olarak görür. Dosya ve ağ işlemleri her zaman risklidir; bir şey ters giderse diye bir B planımız olmalıdır. Bu alternatif plan zorunluysa istisna denetlenen istisna olarak tanımlanmalıdır. Alternatif planımız, tekrar etmek gerekirse, kullanıcıyı sorun hakkında bilgilendirmek ve programdan güvenli çıkış yapmaktır.

> **Ders sonrası not:** Hoca bir yerde "stack overflow exception" dedi; Java'da bunun adı `StackOverflowError`'dır ve `RuntimeException` değil `Error` altındadır. Hocanın burada vurguladığı nokta, bu hatanın da programcının hatalı kodundan (sonsuz özyineleme) kaynaklanmasıdır.

## 7. try-catch ve throws

Bir istisna `try-catch` bloğuyla ele alınır (ekrandan, 00:45:00):

```java
try {
    /* error-prone methods */;
}
catch( AnException e ) {
    /* Dealing with error */
}
```

İstisna üretebilecek hataya açık (error-prone) metotlar vardır. Bunlar denetlenen istisna fırlatıyorsa `try-catch` kullanmak zorunludur; denetlenmeyen istisna ise isteğe bağlıdır. Hataya açık metotların hepsi bir `try` bloğuna sarılır, ardından bir `catch` bloğu açılır. `catch` bloğunun parametresi, o metotlar çalışırken oluşabilecek istisnadır; `catch` bloğunun gövdesinde bu istisna ele alınır.

Bir programcı denetlenen bir istisnayı orada ele almamayı seçebilir. Ama slayttaki ifadeyle, "biri eninde sonunda onu ele alacaktır". Bu durumda, hataya açık metotları içeren metodun imzasına, metot parantezlerinden sonra ve gövde süslü parantezinden önce `throws` ve istisnanın adı yazılır:

```java
public void aMethod() throws AnException {
    /* error-prone methods */
}
```

Bu durumda `aMethod` içinde `try-catch` kullanmak gerekmez. Ama `aMethod` nerede çağrılırsa orada `try-catch` kullanılmalı ya da çağıran metot da `throws` ile istisnayı bildirmelidir; bu durumda onu çağıran yer `try-catch` kullanmalıdır. Sonunda biri istisnayı ele almalıdır.

## 8. Birden Çok catch ve finally Bloğu

Birden fazla istisna da ele alınabilir. Tercih edilen yöntem şudur: her `try` bloğu açıldığında çalışma zamanında ek yük oluşur. Bu yüzden birden çok `try` bloğu yerine, istisna üretebilecek bütün metotlar tek bir büyük `try` bloğuna sarılır. Örneğin 10 deyim var ve yalnız birinci ve onuncu istisna üretebiliyorsa, birinciyi ve onuncuyu ayrı `try` bloklarına koymak yerine on deyimin hepsi tek bir büyük `try` bloğuna konur ve fırlatılabilecek farklı istisnalar yakalanır.

Birden çok `catch` bloğu kullanılabilir. Farklı istisnalar fırlatılabiliyorsa her biri kendi `catch` bloğunda ayrı ayrı ele alınabilir. Farklı istisnalar arasında kalıtım ilişkisi varsa, istenirse üst ve alt istisnalar tek bir `catch` ile (üst sınıfı yakalayarak) ele alınabilir. Ama farklı istisnalarda kullanıcıyı farklı biçimde bilgilendirmek istiyorsanız üst-alt sınıf ilişkisi olsa bile farklı `catch` blokları yazarsınız.

`catch` bloğunda ne yapılmalıdır? (ekrandan, 00:50:00)

- Kullanıcı, `catch` parantezinde tanımlanan istisna referansının `e.printStackTrace()` metoduyla hata hakkında bilgilendirilir.
- Hata kaydedilir (log). Derste bu, konsola yazdırarak yapılacak. İstenirse kayıtlar geçici bir dosyaya yazılabilir ya da projeye eklenen hazır kayıt (logging) kütüphaneleri kullanılabilir. Derste `printStackTrace` ile yazdırmak yeterlidir.

Bazen hata çok ciddi olabilir ve ayrılmış bazı sistem kaynakları olabilir. Bu durumda o kaynaklar serbest bırakılmalı ve istisnadan "temiz bir çıkış" yapılmalıdır. Bunun için `catch` bloklarının en sonuna `finally` bloğu eklenir. `finally` bloğu istisna fırlatılsa da fırlatılmasa da çalışır; bu yüzden kaynaklar bir şey ters gitse de gitmese de serbest bırakılabilir.

Slayttaki önemli bir uyarı: `try` bloğunun ve `finally` bloğunun kapsamları farklıdır. Bu yüzden `try` içinde tanımlanan geçici değişkenlere ve nesnelere `finally` bloğundan erişilemez; "temiz çıkış" buna göre planlanmalıdır (ekrandan, 00:50:00).

Akış şöyledir:

- **Bir şey ters giderse:** `try` bloğuna girilir, bir istisna oluşur, istisna hangisiyse uygun `catch` bloğunda ele alınır, sonra `finally` bloğu çalışır ve kaynaklar serbest bırakılır, sonra program sonlanır.
- **Her şey doğru giderse:** `try` içindeki bütün metotlar çalışır, sonra yine `finally` bloğu çalışır, kaynaklar sorunsuz serbest bırakılır ve kod `finally`'den sonraki deyimden devam eder.

> **Hocanın vurgusu:** `finally` bloğu her zaman, her zaman çalışır. Bu yüzden kaynak serbest bırakma deyimlerinizi güvenle `finally` bloğuna yazabilirsiniz.

## 9. Örnek: CAD Dosyası Okuma

Hazır bir istisnanın nasıl kullanılacağına dair örnek (ekrandan, 00:55:00):

```java
public class ExceptionExample01 {
    MyScreenRenderer graphics;
    MyCADfile myFile;
    //Other methods of this class are omitted
    public void parseMyCADfile( String fileName ) {
        try {
            graphics = new MyScreenRenderer();
            myFile = openFile( fileName );
            MyFigure figs[ ] = myFile.readFromFile( );
            drawFigures( figs );
            myFile.close();
        }
        catch( IOException e ) {
            System.out.println("An IO exception has occurred"+
                " while opening or reading from file "+fileName+":"
                + e.toString( ) );
            e.printStackTrace( );
            System.exit(1); //Multithreaded, allows finally to be run
        }
        finally {
            graphics.releaseSources();
        }
    }
}
```

Örnekte bir CAD dosyası farklı grafik öğeleri için ayrıştırılıyor ve bu öğeler üç boyutlu olarak çizilmeye çalışılıyor. Bazı sorunlar oluşabilir: dosya bozuk olabilir ya da dosya, programla uyumsuz çok eski bir dosya biçimi sürümüne ait olabilir. Ayrıca çizim için bir grafik nesnesi gerekir ve bu kıt bir sistem kaynağıdır; serbest bırakılmazsa örneğin uygulama ya da işletim sistemi çökebilir.

`try` içindeki beş deyim yapılması gereken sıradan deyimlerdir. Dosya açılırken dosya bozuk olabilir ya da gerekli dosya yetkileri olmayabilir. Bir şey ters giderse istisna yakalanır. Sorun çoğunlukla girdi-çıktı işlemleri sırasında olacağı için `IOException` yakalanır. `catch` içinde kullanıcıya dosyayı açarken ya da okurken ne olduğu bildirilir ve dosya adı gibi ek bilgi verilir. Böylece kullanıcı dosyaya gidip gerçekten var olup olmadığına bakabilir; varsa başka bir düzenleyiciyle açmayı deneyebilir. Dosya ikili değil de metin dosyasıysa (örneğin XML) not defteriyle ya da etiketlerin doğru açılıp kapandığını denetleyen bir XML aracıyla açılabilir. Kullanıcı dosya yetkilerini de kontrol edebilir. Kullanıcı soruna bir çözüm bulursa sorunu düzeltir ve kodu yeniden çalıştırır; bu sefer kod sorunsuz çalışır.

İstisna olursa grafik nesnesi yine serbest bırakılmalıdır: akış `finally` bloğuna gider, grafik nesnesi serbest bırakılır ve program sonlanır. Hiçbir şey ters gitmezse dosya kapatıldıktan sonra kod yine `finally` bloğuna gider, kaynaklar serbest bırakılır ve program devam eder.

Burada örneğin `openFile` deyimi hataya yol açabilir, dosya kapatılamayabilir de. Bu iki deyim için ayrı `try` blokları yazmak yerine beş deyimin hepsi aynı `try` bloğuna konmuştur. Hoca birinci deyimi (grafik nesnesinin oluşturulması) `try` dışına da alabileceğini, ama hepsini birbiriyle yakından ilişkili gördüğü için içeri koyduğunu belirtti. Birinci deyimin içeride olması isteğe bağlıdır; dosyayla ilgili dört deyimin aynı `try` bloğunda tutulması ise daha akıllıcadır.

> **Ek bilgi (derste anlatılmadı):** `System.exit(1)` çağrısı JVM'i sonlandırır. Tek iş parçacıklı sıradan bir programda `System.exit` çağrıldıktan sonra `finally` bloğu çalışmaz. Bu, `catch` içinde `System.exit(1)` çağrılan küçük bir Java programında denendi: "finally" satırı yazılmadı. Slayttaki yorumun ("Multithreaded, allows finally to be run") aksine temiz çıkış için `System.exit` yerine istisnayı yukarı iletmek ya da metottan dönmek daha güvenlidir.

## 10. Kendi İstisna Sınıfımızı Yazmak

Kendi istisna sınıflarımızı da oluşturabiliriz:

- İstisnanızın denetlenen olmasını istiyorsanız `IOException`'dan kalıtım yapın.
- Denetlenmeyen bir istisna istiyorsanız `RuntimeException`'dan kalıtım yapın.

Slayttaki örnek bir `MyFileFormatException` sınıfıdır ve önceki CAD örneğiyle ilişkilidir. `IOException`'dan kalıtıldığı için önceki örnekteki `catch (IOException e)` bloğu bu istisnayı da yakalar, çünkü `MyFileFormatException` `IOException`'ın alt sınıfıdır.

Adımlar:

- Uygun bir üst sınıf seçilir.
- JDK sürümünüz 5'ten eskiyse varsayılan kurucu da eklenmelidir. Derste 5 ya da daha yeni sürümler kullanılacağı için bu gerekmez.
- `String` parametreli kurucu mutlaka yazılır ve bu metin `super(...)` çağrısıyla üst sınıfın kurucusuna aktarılır.
- İstenirse ek kod da yazılabilir; ama `extends`, `String` parametreli kurucu ve `super` çağrısı zorunludur.

Yazdığınız bir sınıfta beklenmeyen bir durum oluşursa (örneğin dosyayı kontrol ettiniz ve bozuk olduğunu gördünüz) `throw` deyimiyle elle istisna fırlatabilirsiniz. `throw` bir istisna nesnesi bekler; bu nesne `new` ile, `String` parametreli kurucu çağrılarak oluşturulur ve açıklayıcı bilgi metin olarak verilir.

## 11. Örnek: ImpossibleInfo ve Person

Konunun tamamını toparlayan örnekte `ImpossibleInfo` adlı bir istisna yazılıyor. Bu istisna kişinin yaşı için uygunsuz değerleri denetlemekte kullanılacak. Ana kod belirli yaşlarda kişi örnekleri oluşturacak; yaş anlamsızsa (örneğin negatif ya da 150'den büyükse) istisna fırlatılacak.

Hoca bu bilginin denetlenmesini istediği için `IOException`'dan kalıtım yaptı (ekrandan, 01:05:00):

```java
package nyp09;
import java.io.IOException;
/* Check the needed additions
 * if we had extended this exception
 * from java.lang.RuntimeException
 */
@SuppressWarnings("serial")
public class ImpossibleInfo extends IOException {
    public ImpossibleInfo( String errorMessage ) {
        super(errorMessage);
    }
}
```

Yalnız bunu yazınca derleyici "serial" ile ilgili bir uyarı verir; bu uyarı dosya işlemleri işlenirken görülecek. Bu sınıf için tamamen gereksiz olduğundan `@SuppressWarnings("serial")` ile kapatılır. Buna annotation denir: derleyiciye ya da kaynak kodu kullanan başka bir yazılıma yönelik özel bir ifadedir. Annotation'lar ileride ayrıca anlatılacak; burada yalnız küçük bir giriş yapıldı.

### 11.1 Person Sınıfı

`Person` sınıfının adı ve yaşı vardır; ad alan kurucu, getter'lar ve ad ile yaşı gösteren `toString` metodu vardır. Setter metodu biraz daha karmaşıktır, çünkü imkânsız yaş değerleri ele alınmak isteniyor. Yaş negatif ya da 150'den büyük girilmişse `throw` ile yeni bir `ImpossibleInfo` nesnesi oluşturulur ve "impossible age" ile girilen değer mesaja yazılır. İstisna olmazsa atama yapılır.

Bu denetlenen bir istisna olduğu için derleyici onun burada ele alınmasını ister. Ama hoca istisnanın burada ele alınmasını istemedi: hatalı değeri atamaya çalışan taraf bu istisnayı ele almaktan sorumlu olmalıdır. Bu yüzden metot yalnızca `ImpossibleInfo` fırlatabileceğini bildirir; istisna `main` içinde ele alınır.

Eclipse'teki sürümde imkânsız bir ad için de denetim vardır. Ad nasıl imkânsız olabilir? Çok kısa olabilir. Hoca, Türkiye'de akla gelebilecek en kısa ad-soyad çiftinin bile boşlukla birlikte en az beş karakter olacağını söyledi. Bu yüzden ad `"AB"` gibi bir şeyse uygun bir ad değildir: metnin uzunluğu 5'ten küçükse `ImpossibleInfo` fırlatılır ve "Name is too short" denir.

Kurucu da önemlidir. Kurucu adı parametre olarak alıp atıyor; kurucuya verilen ad da çok kısa olabilir. Denetim kodunu kurucuya tekrar yazmak gerekmez; kurucu içinden `setName` çağrılır. Ama `setName` `ImpossibleInfo` fırlatabildiği için kurucunun da `throws ImpossibleInfo` bildirmesi gerekir.

Kurucu ve setter'ın iskeleti anlatıma göre şöyledir:

```java
public Person( String name ) throws ImpossibleInfo {
    setName( name );
}
public void setName( String name ) throws ImpossibleInfo {
    if( name.length() < 5 )
        throw new ImpossibleInfo( "Name is too short: " + name );
    this.name = name;
}
public void setAge( int age ) throws ImpossibleInfo {
    if( age < 0 || age > 150 )
        throw new ImpossibleInfo( "Impossible age: " + age );
    this.age = age;
}
```

<!-- BELİRSİZ: Person sınıfının tam kodu karelerde görünmüyor; iskelet anlatımdan ve konsol çıktısındaki "Name is too short: ..." mesajından kuruldu. Yaş mesajının tam metni doğrulanamadı. -->

> **Hocanın vurgusu:** Bir metoda bütünlük (integrity) denetimi eklerken kurucuyu da kontrol edin. Kurucu bu bütünlük denetimini atlatmanın bir yolu olabilir; buna izin vermeyin.

### 11.2 main Metodu

Test sınıfının `main` metodu şöyledir (ekrandan, 01:15:00):

```java
public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    try {
        System.out.print("Enter person's name: ");
        String name = in.nextLine();
        Person insan = new Person(name);
        System.out.print("Enter age: ");
        int age = in.nextInt();
        insan.setAge(age);
        System.out.println(insan);
    }
    catch (ImpossibleInfo e) {
        //System.out.println(e.toString());
        e.printStackTrace();
    }
    finally {
        System.out.println("scanner closing");
        in.close();
    }
}
```

Hem `IOException`'a (onu genişlettiği için) hem de `Scanner` sınıfına ihtiyaç olduğu için `java.io` ve `java.util` paketleri import edilir. `Scanner` oluşturulduktan sonra `try` bloğu başlar: kişinin adı sorulur, alınır ve kişi oluşturulur; sonra yaş sorulur, alınıp atanır ve kişi yazdırılır. Hem ad hem yaş girdisiyle ilgili deyimler `try` bloğuna sarılmıştır, çünkü `setAge` sorun çıkarabilir ve yaş girdisiyle ilgili deyimler de onunla ilişkilidir. Hoca bazı deyimleri dışarı alabileceğini, ama burasının daha iyi bir yer olduğunu belirtti.

Bir şey ters giderse `catch` bloğu çalışır ve `printStackTrace` çağrılır; bu yapılabilecek en az şeydir. Son olarak `Scanner` nesnesini kapatmayı unutmamak gerekir. `finally` kullanılmasaydı `in.close()` `try`'ın sonuna yazılırdı; ama uygunsuz bir yaş girilirse program orada durur ve `close` hiç çalışmazdı. İstenen bu değildir; bu yüzden kodun en iyi biçimi budur. Kapatmanın gerçekten yapıldığını göstermek için `finally` içinde konsola "scanner closing" yazdırılır.

### 11.3 Çalıştırma Sonuçları

- **Uygun bilgi girildiğinde:** Hata oluşmaz, kişi yazdırılır ve "scanner closing" görülür.
- **Çok kısa bir ad girildiğinde:** `ImpossibleInfo` ile "Name is too short" mesajı yazdırılır, sonra `finally` çalıştığı için "scanner closing" görülür. Ek olarak `printStackTrace` nedeniyle yığın izi satırları basılır (ekrandan, 01:50:00; girilen ad yerine `...` yazıldı):

  ```text
  Enter person's name: ...
  nyp09.ImpossibleInfo: Name is too short: ...
  nyp09.ImpossibleInfo: Name is too short: ...
      at nyp09.Person.setName(Person.java:17)
      at nyp09.Person.<init>(Person.java:8)
      at nyp09.TestExceptions.main(TestExceptions.java:12)
  scanner closing
  ```

  Yığın izi, istisnanın `setName` içinde oluştuğunu, `setName`'in kurucudan (`<init>`), kurucunun da `main`'den çağrıldığını gösterir. Bu çıktıda hem `toString` satırı hem `printStackTrace` satırları açık olduğu için mesaj iki kez görünür.
- **İmkânsız bir yaş girildiğinde:** "impossible age" mesajı görülür, gerisi aynıdır.

Hoca son olarak `printStackTrace` satırını yorum yapıp `toString` satırını açtı. İstisnanın `toString` metodu yeniden tanımlanmadığı için varsayılan davranış yalnız istisna sınıfının adını ve mesajını yazmaktır; ayrıntılı yığın izi yazılmaz. İkisi birlikte de kullanılabilir; bilgi tekrar eder ama bunun bir sakıncası yoktur. Hoca, sıradan bir kullanıcının bir şeylerin ters gittiğini daha iyi anlaması için kırmızı yığın izi satırlarının da görünmesinden yana olduğunu söyledi.

> **Hocanın vurgusu:** `catch` içinde `printStackTrace()` ya da `toString()` yöntemlerinden birini mutlaka kullanın.

## 12. JUnit ile Birim Testi

Aradan sonra birim testine (unit testing) geçildi. Birim testi, kodlamada ve yazılım geliştirmede önemli bir konudur.

Şimdiye kadar testler şöyle yapıldı: `main` metodu olan bir sınıf yazıldı, birbiriyle ilişkili nesneler oluşturuldu ve bazı metotları çalıştırıldı. Her metot çalıştığında çıktısı ya da dönüş değeri kontrol edildi ve buna göre testin başarılı olup olmadığına karar verildi. Bu aslında birim testidir, ama bu testleri otomatikleştirmenin bir yolu olmalıdır. Test yazmaya devam edilecek, ama sonuçlar değerlendirilirken bir araçtan yardım alınacak. Bunun için bir birim testi aracı gerekir; derste JUnit kütüphanesi kullanılacak.

JUnit'in farklı sürümleri vardır. Derste 3 ve 4 sürümleri işlenecek. Sürümler geriye dönük uyumlu olduğu için önce 3. sürüm, sonra onun üstüne 4. sürüm öğrenilecek.

### 12.1 JUnit 3.x

JUnit 3 ile test hazırlama (ekrandan, 01:35:00):

- `junit.framework` paketi kullanılır. Bu paketteki `TestCase` sınıfından kalıtım yapılarak test sınıfları yazılır.
- Uygulama örneğin `AppClass1` ve `AppClass2` sınıflarından oluşuyorsa, test edilmek istenen her uygulama sınıfı için bir test sınıfı yazılır.
- 3. sürümde adlar her zaman `test` sözcüğüyle başlamalıdır: `AppClass1`'in test sınıfı `TestAppClass1` olur. Test sınıfındaki metotların adları da `test` ile başlar (`testXXX()`). Uygulama sınıfının her sorumluluğu ayrı bir `testXxx` metodunda sınanır.
- Test etmeden önce uygulama mantığı nesneleri oluşturulmalı ve birbirleriyle ilişkilendirilmelidir. Bunun yeri test sınıfında `TestCase`'ten devralınan `setUp()` metodunun yeniden tanımlanmasıdır.
- Birden çok test sınıfı bir test takımında (suite) toplanabilir; bunun için `TestAll` gibi bir sınıfa statik `suite()` metodu eklenir.

> **Hocanın vurgusu:** Test sınıflarında yeniden tanımlanan `setUp()` metodu her bir `testXxx()` metodu çalışmadan önce yeniden çalıştırılır. Test senaryolarını kurarken bu önemli bir bilgidir.

Slayttaki UML diyagramı (ekrandan, 01:35:00) metin olarak şöyledir:

| Paket | Sınıf | Üyeler / ilişki |
|---|---|---|
| `junit.framework` | `TestCase` | `# setup()`; `Assert` sınıfına bağımlıdır |
| `junit.framework` | `Assert` | `+ assertEquals(beklenen, sonuc : Object)`, `+ assertNotEquals(Object, Object)`, `+ assertTrue(boolean)`, `+ assertFalse(boolean)`, `+ assertNull(Object)`, `+ assertNotNull(Object)` |
| `myPackage` | `TestAppClass1` | `+ testXXX()`; `TestCase`'ten kalıtır, `AppClass1`'e bağımlıdır |
| `myPackage` | `TestAppClass2` | `+ testYYY()`; `TestCase`'ten kalıtır, `AppClass2`'ye bağımlıdır |
| `myPackage` | `TestAll` | `+ suite() : Test`; `TestAppClass1` ve `TestAppClass2`'yi kullanır |

### 12.2 Assert Metotları

Bir testin başarılı olup olmadığına `junit.framework` paketindeki `Assert` sınıfının statik metotlarıyla karar verilir. Genel test mantığı şudur: önce beklenen bir sonuç vardır. Sonra bir metot çalıştırılıp üretilen sonuç elde edilir. Üretilen sonuç beklenen sonuçla aynıysa test başarılıdır.

- **`assertEquals(beklenen, sonuc)`:** `Object` türünde iki parametre bekler. `Object` Java'daki evrensel üst sınıf olduğu için her tür nesne verilebilir. Beklenen nesne elde edilene eşitse test başarılıdır.
- **`assertNotEquals`:** Ters mantıktır. Örneğin bir nesnenin null olmadığı sınanmak isteniyorsa bir parametre sınanan nesne, diğeri `null` olabilir.
- **`assertTrue`:** Bir metodun `true` döndürmesi durumunda testin başarılı olması isteniyorsa metodun dönüş değeri `assertTrue`'ya verilir. Ters mantık `assertFalse`'tur.
- **`assertNull` / `assertNotNull`:** `assertNotEquals`'a `null` vermek yerine bu iki metot kullanılabilir: `assertNull` nesne null ise, `assertNotNull` nesne null değilse testi başarılı sayar.

Eclipse'te `TestAppClass1` gibi bir sınıfa sağ tıklanıp "Run As → JUnit Test" ile çalıştırılır. Birden çok test sınıfı bir takımda gruplanacaksa `TestAll` gibi bir sınıfa `suite` metodu eklenir; ayrıntı kodda gösterildi (bkz. Bölüm 15).

## 13. JUnit 4 ve Annotation'lar

JUnit 4, 3. sürümle geriye dönük uyumludur ama iki önemli yeni özellik getirir (ekrandan, 01:45:00):

- Test sınıflarının `TestCase` sınıfından kalıtım yapması gerekmez.
- Test metotlarının adlarının `test` ile başlaması gerekmez; her test metodunun başına `@Test` annotation'ı koymak yeterlidir.
- `setUp` metodunu yeniden tanımlamak da gerekmez; hazırlık metodu `@Before` annotation'ıyla işaretlenir.

```java
@Before
public void setUp() { /*Preparations*/ }
@Test
public void testSomething() { /*Do test*/ }
```

Annotation'lar büyük-küçük harfe duyarlıdır; doğru yazım `@Before`'dur. Hoca slayttaki yazım hatasını ders sırasında düzeltti.

İstisna desteği de artık mümkündür: gerekli bir istisnanın fırlatılıp fırlatılmadığı testler durdurulmadan sınanabilir. 3. sürümde bu yapılamaz.

```java
@Test(expected=SomeException.class)
public void testTheException() throws Exception {
    doSomethingThatCreatesTheException();
}
```

Belirli bir istisna fırlatıldığında testin başarılı olması isteniyorsa `@Test` annotation'ına parametre verilir: parantez içinde `expected =` ve istisnanın `.class`'ı yazılır. Test metodu istisnayı üretecek bir şey yapar; istisna denetlenen bir istisnaysa metoda `throws` eklemek zorunludur. İstisna fırlatılırsa test başarılıdır.

Güzel olan şudur: normalde bir istisna oluştuğunda (denetlenen ya da denetlenmeyen) çalışma durur. Ama burada istisna bilerek üretilmeye çalışılır; fırlatılırsa test başarılı sayılır ve diğer testler çalışmaya devam eder.

> **Hocanın vurgusu:** 4. sürümde `test` ön eki gerekmese de, `@Test` kullanırken metot adlarını yine `testXxx` diye vermek iyi bir alışkanlıktır; test kodunu önceki sürümle daha uyumlu tutar.

### 13.1 Canlı Deneme

Hoca, `Person` ve `ImpossibleInfo` örneğinin bulunduğu paketi deneme projesine kopyalayıp JUnit 4 ile istisna testi yazmayı denedi. Projeye JUnit eklemek için iki yol gösterdi:

- Projeye sağ tıklayıp "Build Path → Configure Build Path" ya da "Properties → Java Build Path" açılır. "Libraries" sekmesinde "Classpath" kısmında "Add Library..." tıklanır ve JUnit seçilir, ardından sürüm (burada 4) seçilir. JUnit Eclipse ile birlikte gelir, ayrıca indirmek gerekmez.
- İstenirse en güncel JUnit jar dosyası indirilip "Add External JARs" ile eklenebilir; ama bu gerekli değildir.

Sonra `TestPersonInfo` adında yeni bir sınıf oluşturuldu ve `import junit.framework.*;` ile `setUp()` yazılmaya başlandı (ekrandan, 01:50:00). Ancak hoca JUnit 4 annotation'larının hangi paketten import edileceğini o an hatırlayamadı ve canlı deneme tamamlanamadı. Hoca bu kısmı geri aldı ve örneği 3. sürüme göre anlatacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** JUnit 4'te annotation'lar `org.junit` paketindedir: `import org.junit.Test;`, `import org.junit.Before;`. Assert metotları için `import static org.junit.Assert.*;` kullanılır. JUnit 3'teki `junit.framework.*` importu bu annotation'ları içermez; denemedeki sorun büyük olasılıkla buydu.

## 14. Örnek: Film Kiralama Uygulaması

Birden çok sınıfı kapsayan daha anlamlı bir birim testi için önce basit bir kod incelendi. Kod, Martin Fowler'ın *Refactoring: Improving the Design of Existing Code* (Addison-Wesley, 1999) kitabından alınmıştır (ekrandan, 02:00:00). Hoca, yeniden düzenlemenin (refactoring) ayrı bir konu olduğunu ve onun da küçük adımlarla, adım adım testlerle yapıldığını belirtti; örnek bir test kitabından değil bu kitaptan alınmıştır.

Uygulama bir film kiralama örneğidir. Eskiden VHS video kasetler kiralanırdı; Netflix de başlangıçta müşterilere fiziksel DVD gönderiyordu, sonra internet devrimi geldi.

### 14.1 Alan Modeli

Sınıf diyagramı (ekrandan, 02:00:00):

| Sınıf | Alanlar | Metotlar |
|---|---|---|
| `Movie` | `- _priceCode : int` | `+ getCharge(daysRented : int) : double`, `+ getBonus(daysRented : int) : int` |
| `Rental` | `- _daysRented : int` | `+ getCharge() : double`, `+ getBonus() : int`, `+ getMovieTitle() : String` |
| `Customer` | — | `+ statement()`, `+ getTotalCharge() : double`, `+ getTotalBonus() : int` |

İlişkiler: bir `Customer`'ın birden çok (`*`) `Rental`'ı vardır; her `Rental` tam olarak bir (`1`) `Movie` içindir.

Müşteriler ve filmler vardır. Her müşteri farklı filmleri farklı sürelerle kiralayabilir; bu yüzden bir `Rental` (kira kaydı) sınıfı da gerekir. `Customer`'ın `statement()` metodu bir makbuz üretir; aslında makbuzun içeriğini içeren bir string döndürür. `Rental` sınıfında kaç gün kiralandığı bilgisi vardır. `getCharge()` kira işleminin ücretini, `getBonus()` bu kiradan kazanılan puanı, `getMovieTitle()` makbuza yazılacak film adını döndürür. `Movie` sınıfında bir fiyat kodu vardır; uygulamada üç tür film vardır: normal filmler, yeni çıkan filmler ve çocuk filmleri. Kira ücretleri ve kazanılan puanlar her film türü için farklıdır.

Sağdaki sıralı diyagram (ekrandan, 02:00:00) `statement()` çağrısının akışını gösterir:

```text
Kullanıcı -> aCustomer : statement()
  *[for all rentals]
    aCustomer -> aRental : getMovieTitle()
      aRental -> aMovie : getTitle()
    aCustomer -> aRental : getCharge()
      aRental -> aMovie : getCharge(_daysRented)
    (tek kira için ücret hesabı ve makbuz satırı basımı tamamlanır)
  aCustomer -> aCustomer : getTotalCharge()
    *[for all rentals] aCustomer -> aRental : getCharge()
      aRental -> aMovie : getCharge(_daysRented)
  aCustomer -> aCustomer : getTotalBonus()
    *[for all rentals] aCustomer -> aRental : getBonus()
      aRental -> aMovie : getBonus(_daysRented)
  (makbuz basımı tamamlanır)
```

### 14.2 Tasarımın Eksikleri

Hoca bu tasarımın en iyi tasarım olmadığını belirtti; kitapta bu tasarım adım adım iyileştiriliyor. Örneğin `Movie` sınıfında fiyat kodu yerine enum kullanmak daha iyi olur. Daha da iyisi, `Movie` sınıfı soyut yapılıp üç film türü onun alt sınıfları olabilir.

### 14.3 Customer Sınıfı

`Customer` sınıfında bir ad alanı vardır. Alanın adı alt çizgiyle başlar (`_name`). Bu C++ dilinden gelen bir gelenektir. Geliştirme ortamı vurgulama ve renklendirme yapmadığında da işe yarar: eski geliştirme ortamlarında, örneğin tek renkli bir ekranda, bir şeyin üye alanı olup olmadığını kolayca anlamak için bütün üye alanları alt çizgiyle başlatılırdı. Gerekli değildir, ama bu örnekte böyle yapılmıştır.

Kira kayıtları bir `Vector` içinde tutulur. Generic sınıflar henüz işlenmediği için hoca bunu kısaca açıkladı. `Vector`, tek yönlü bağlı listeye (singly linked list) çok benzeyen bir veri yapısıdır. Liste düğümlerden oluşur; her düğümün bir verisi ve sonraki düğümü gösteren bir işaretçisi vardır. İlk düğüm önemlidir, çünkü veri yapısına oradan başlanır; zincirde bir düğüm kaçırılırsa sonrakilere ulaşmak mümkün olmaz.

Bu örnekteki düğümler tam sayı olsun. Ondalıklı sayı içeren düğümler gerekirse ayrı bir tür yazmak gerekir. Oysa artık birçok farklı sınıfımız var: kira kayıtlarını, önceki örnekteki tarifeleri, abonelikleri tutmak isteyebiliriz. Her sınıf için bu veri yapısının kodunu tekrar tekrar yazmak gerekmemelidir. Veri yapısıyla ilgili işlemler, düğümdeki verinin türünden bağımsız olarak hep aynı biçimde kodlanır; buna uygun bir notasyon gerekir. İşte burada generic sınıflar devreye girer. `Vector<Rental>` gibi bir yazım, bu listenin içinde `Rental` türünden nesneler yer alacağının beyanıdır. Hoca, `Vector` yerine `LinkedList` yazılsa da kodun aynı biçimde çalışacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** `java.util.Vector` aslında bağlı liste değil, gerektiğinde büyüyen dizi tabanlı bir yapıdır (`ArrayList`'e benzer). Hocanın buradaki benzetmesi, generic kavramını henüz görülmemiş bir yapıyla anlatmak için yaptığı bir sadeleştirmedir; aynı arayüzü kullanan `LinkedList` gerçek bir bağlı listedir.

`Customer` sınıfında müşterinin adını alan bir kurucu, yeni bir kira kaydı eklemek için bir ekleme metodu (`addRental`) ve adı öğrenmek için `getName` vardır.

`statement()` metodu önce listenin elemanlarını alır ve makbuzu yavaş yavaş oluşturur; makbuzun içeriği bir `result` string'inde tutulur. İlk satır "falanca için kira kaydı" biçimindedir. Sonra bir döngüde iteratördeki her eleman sırayla alınır ve "şu film için şu kadar ücret" satırı eklenir. Bütün kira işlemleri için bu yapıldıktan sonra "toplam bu kadar borcunuz var" ve "toplam şu kadar puan kazandınız" satırları eklenip string döndürülür. Toplam ücret, bütün kira kayıtlarının ücretleri tek tek alınıp toplanarak bulunur: her kira kaydının `getCharge()` değeri alınır ve kümülatif toplamı döndürülür. Toplam puan da benzer biçimde kira kayıtları üzerinden hesaplanır.

### 14.4 Movie Sınıfı ve "Primitive Obsession"

`Movie` sınıfında üç tür için `public static final int` sabitleri vardır (ekrandan, 02:15:00):

```java
public static final int CHILDRENS = 2;
public static final int REGULAR = 0;
public static final int NEW_RELEASE = 1;
private String _title;
private int _priceCode;
public Movie(String title, int priceCode) {
    _title = title;
    _priceCode = priceCode;
}
public int getPriceCode() {
    return _priceCode;
}
public void setPriceCode(int arg) {
    _priceCode = arg;
}
```

Hoca, bunu enum ile yapmanın daha iyi olacağını söyledi. Böyle bir yanlış kullanıma **primitive obsession** (ilkel türlere saplantı) denir: aslında bir kod kokusudur (code smell). Daha iyi yapılabilecekken, kullanılan programlama dilinin önerilerini dinlemeden yapılmış bir tasarım ve kodlamadır. Burada ya enum kullanmak ya da soyut bir `Movie` sınıfı ve onun somut alt sınıflarını kullanmak daha doğru bir tasarımdır. Nasıl iyi tasarım yapılacağı bu derste ayrıca anlatılmıyor, ama derste yapılan tasarımlar genelde iyi tasarım türündedir.

Fiyat kodu için getter ve setter vardır. Setter gereklidir, çünkü ilk başta "yeni çıkan" olarak girilen bir film aradan birkaç ay geçince normal filme dönüşür. Ama enum kullanılmazsa burada kolayca hata yapılabilir: örneğin fiyat kodu olarak 5 verilirse koda ne olacağı belli değildir. Sabitler kullanılırsa daha az hatalı kod yazılır, ama sabitler yerine enum kullanmak daha doğrudur. Sabitler hem `final` hem `static` tanımlandığı için ayrı getter yazmak yerine `public` yapılmıştır.

### 14.5 Ücret ve Puan Hesabı

`getCharge` metodu önemlidir, çünkü testler buna göre yazılacak. Hoca burada iki test yaklaşımını andı: kara kutu (black box) ve beyaz kutu (white box) yaklaşımı. Kara kutu yaklaşımında bazı tahmini girdi değerleri verip karşılığında doğru değerlerin çıkıp çıkmadığına bakılır. Ama bu girdi değerlerinin veriliş biçimi, kaynak kodun yüzde kaçının ne kadar yoğun test edilebildiğiyle de ilgilidir. Bu yüzden kaynak koda bakılarak test yazılır.

> **Hocanın vurgusu:** Kaynak kodunuzda kendinizi bir `switch-case` kullanırken görüyorsanız, bu aslında kalıtım ve çok biçimlilik kullanmanız gerektiğinin bir işaretidir.

Kod biraz acemice yazılmış olsa da çalışıp çalışmadığı test edilmelidir. `getCharge` fiyat koduna bakar:

- **Normal film:** Bir kez kiralanınca 2 TL ödenir ve bu 2 TL ile 2 gün kiralama hakkı kazanılır. 2 günü geçen her gün için 1,5 TL ödenir.
- **Yeni çıkan film:** Her gün için 3 TL ödenir.
- **Çocuk filmi:** 1,5 TL (testlerde bir günlük kira için görülen değer).

<!-- BELİRSİZ: getCharge metodunun switch-case gövdesi karelerde görünmüyor. Hoca yeni film için "her gün 3 lira; 3 gün kiralama hakkı; 3 günü geçen her gün için 1,5 lira" dedi; son iki kısım büyük olasılıkla çocuk filmi kuralıdır. Çocuk filmi için 1,5 TL değeri test çıktısından alındı. -->

> **Ek bilgi (derste anlatılmadı):** Fowler'ın kitabındaki özgün kurallar büyük olasılıkla şöyledir: normal film 2 TL + 2 günden sonraki her gün için 1,5 TL; yeni film günde 3 TL; çocuk filmi 1,5 TL + 3 günden sonraki her gün için 1,5 TL. Derste gösterilen kısa süreli kira test değerleri (normal 2.0, çocuk 1.5, yeni 3.0) bu kurallarla tutarlıdır.

Testler buna göre yazılacak: her türden filmler tanımlanacak ve uzun süreli ve kısa süreli kiralar (yukarıdaki gün sınırlarına göre) doğru hesaplanıyor mu diye sınanacak. Yeni filmin uzun-kısa ayrımı yoktur; normal ve çocuk filmleri için uzun ve kısa süreli kiraların doğruluğu sınanacak. Amaç olabildiğince ayrıntılı test yapmaktır.

`getBonus` metodu da benzer biçimde müşterinin verdiği bir kurala göre kodlanmıştır: yeni bir film birden fazla gün kiralanmışsa 2 puan, aksi hâlde 1 puan kazanılır.

### 14.6 Rental Sınıfı

`Rental` sınıfı (ekrandan, 02:20:00):

```java
package unitTestingByFowler;

public class Rental {
    private Movie _movie;
    private int _daysRented;
    public Rental(Movie movie, int daysRented) {
        _movie = movie;
        _daysRented = daysRented;
    }
    public int getDaysRented() {
        return _daysRented;
    }
    public Movie getMovie() {
        return _movie;
    }
    public double getCharge( ) {
        return _movie.getCharge( _daysRented );
    }
    public int getBonus( ) {
        return _movie.getBonus( _daysRented );
    }
}
```

Bir film belirli bir gün sayısı kadar kiralanır. Filmin türünü film kendisi bilir; kaç gün kiralandığını kira kaydı bilir. Toplam ücreti ve toplam puanı hesaplamak için iki bilgiye de ihtiyaç vardır: biri birinde, diğeri ötekindedir. Bu yüzden `Rental`, `Movie`'ye kaç gün kiralandığı bilgisini verir; `Movie` bu bilgiyi (`daysRented`) alıp hesaplamayı yapar ve sonucu `Rental`'a geri bildirir.

## 15. Film Kiralama Uygulamasının Testleri

Ayrıntılı test için her sınıfın test metotları ayrı ayrı yazılır. `Rental` için ayrı bir test sınıfı oluşturulmamıştır: onun tek ek bilgisi kaç gün kiralandığıdır ve sorumluluklarını `Movie` ile birlikte yerine getirir. `TestCustomer` yazıldığında bir bakıma `Rental` da test edilmiş olur. `TestCustomer` ve `TestMovie` sınıfları vardır; ikisi de JUnit 3 biçimindedir (`TestCase`'ten kalıtılır).

### 15.1 TestCustomer

Mantık şudur: farklı türlerden birkaç film ve bir müşteri oluşturulur. Bu filmler müşteriye farklı sürelerle kiralanır ve doğru makbuzların basılıp basılmadığı kontrol edilir. `setUp()` metodu her `testXxx` metodundan önce otomatik çalışacağı için burada yalnız nesneler oluşturulur, henüz ilişki kurulmaz. Çünkü bütün testler ilişkiler üzerinden, yani farklı sürelerde farklı kira ilişkileri kurmak üzerinden gider. Gerekirse `setUp` içinde ilişki de kurulabilir; senaryolar oluşturulurken nasıl işe gelirse öyle yapılır.

Slayttaki kod (ekrandan, 02:05:00; müşteri adı burada genel bir adla değiştirildi):

```java
package unitTestingByFowler;
import junit.framework.TestCase;
public class TestCustomer extends TestCase {
    private Customer musteri;
    private Movie matrix, monster, surrogate, terminator;
    protected void setUp() {
        musteri = new Customer("Müşteri Adı");
        matrix = new Movie("The Matrix",Movie.REGULAR);
        monster = new Movie("Monsters, Inc.",Movie.CHILDRENS);
        surrogate = new Movie("Surrogates", Movie.NEW_RELEASE);
        terminator = new Movie("Terminator Salvation",Movie.NEW_RELEASE);
    }
    public void testGetName( ) {
        String sonuc = musteri.getName( );
        assertEquals("Müşteri Adı",sonuc);
    }
    public void testStatementWhenEmpty( ) {
        String sonuc = musteri.statement();
        String beklenen = "Rental Record for Müşteri Adı\n";
        beklenen += "Amount owed is 0.0\n";
        beklenen += "You earned 0 frequent renter points";
        assertEquals(beklenen, sonuc);
    }
    // ... uzun ve kısa süreli kira testleri, testNewReleaseRentalBonus
}
```

- **`testGetName`:** "Yalnız bunun için test yazılır mı?" diye sorulabilir. Yazılabilir; örneğin Türkçe karakterlerin doğru ele alınıp alınmadığı da sınanmış olur. `getName` çağrılır, elde edilen string `setUp`'ta verilen adla aynıysa test başarılı, değilse başarısızdır.
- **`testStatementWhenEmpty`:** Hiç kira yapılmamışsa borç da puan da sıfır olmalıdır. Hiç kira kaydı oluşturmadan makbuz basılır. Boş makbuzun nasıl olması gerektiği elle yazılır: toplam borç 0.0, puan 0. Elde edilen sonuç beklenen makbuzla aynıysa test geçer.
- **Uzun süreli kira testi:** Normal film, çocuk filmi ve yeni film farklı türlerde ama uzun sürelerle müşteriye eklenir. Makbuz elde edilir, olması gereken makbuz ayrıca hesaplanıp yazılır ve ikisi karşılaştırılır.
- **Kısa süreli kira testi:** Benzer biçimde kısa süreli kiralarla yapılır. Beklenen makbuzun satırları (ekrandan, 02:25:00):

  ```java
  beklenen += "\tThe Matrix\t2.0\n";
  beklenen += "\tMonsters, Inc.\t1.5\n";
  beklenen += "\tSurrogates\t3.0\n";
  beklenen += "Amount owed is 6.5\n";
  beklenen += "You earned 3 frequent renter points";
  assertEquals(beklenen, sonuc);
  ```

  Uzun ve kısa süreli kira testleri bir bakıma puanları da sınamış olur.
- **`testNewReleaseRentalBonus`:** Yeni filmdeki puan hesabının doğruluğu için ayrıca yazılmıştır (ekrandan, 02:25:00):

  ```java
  public void testNewReleaseRentalBonus( ) {
      musteri.addRental( new Rental(surrogate, 2) );
      musteri.addRental( new Rental(terminator, 1) );
      String sonuc = musteri.statement();
      String beklenen = "Rental Record for Müşteri Adı\n";
      beklenen += "\tSurrogates\t6.0\n";
      beklenen += "\tTerminator Salvation\t3.0\n";
      beklenen += "Amount owed is 9.0\n";
      beklenen += "You earned 3 frequent renter points";
      assertEquals(beklenen, sonuc);
  }
  ```

  Yeni film 2 gün: $2 \times 3 = 6.0$ TL ve birden fazla gün olduğu için 2 puan. Yeni film 1 gün: $1 \times 3 = 3.0$ TL ve 1 puan. Toplam $6.0 + 3.0 = 9.0$ TL, $2 + 1 = 3$ puan.

Kısa süreli kira testindeki değerler (ara adım eklendi; her film 1 gün kiralanmış varsayılarak): normal film 2.0, çocuk filmi 1.5, yeni film $1 \times 3 = 3.0$; toplam $2.0 + 1.5 + 3.0 = 6.5$ TL; her biri 1 puan, toplam 3 puan.

> **Ders sonrası not:** Kısa süreli ve yeni film testlerindeki toplamlar, anlatılan kurallarla yazılan bir `getCharge` benzeriyle Java'da yeniden hesaplandı: 6.5 ve 9.0 sonuçları tutuyor. Kısa süreli kira testindeki gün sayıları karede görünmüyor; 1 gün varsayımı büyük olasılıkla doğrudur.

### 15.2 Testleri Çalıştırmak ve Hatayı Bulmak

Test sınıfına sağ tıklanınca "Java Application" seçeneği yoktur ama "JUnit Test" vardır, çünkü sınıf `TestCase`'ten kalıtılmıştır. "Run As → JUnit Test" ile çalıştırılır. Yeşil çubuk bütün testlerin başarılı olduğunu gösterir. `TestCustomer` içinde 5 test vardır ve JUnit "5/5" gösterir; alt dallar açılınca her testin yeşil olduğu görülür.

Hoca sonra kasıtlı bir hata yaptı: normal film için kuralı yanlış anlamış gibi davranıp ücreti 2 yerine 3 TL kodladı. Testler tekrar çalıştırılınca kırmızı çubuk çıktı. Kırmızı olunca JUnit hatalı testleri otomatik olarak genişletir ve sorunlu olanları işaretler: kısa ve uzun süreli kira testlerinde sorun vardır. Hatalı teste tıklanınca altta bir "failure trace" görünür. Burada iki string karşılaştırılmıştır: beklenen makbuzda The Matrix 2.0, Monsters 1.5, Surrogates 3.0 ve toplam 6.5 varken, elde edilen makbuzda The Matrix 3.0 ve toplam 7.5 vardır.

JUnit'in güzel bir özelliği, beklenen ile elde edilen string'in farklılaşmaya başladığı yerden itibaren bir köşeli parantez açması ve farkın bittiği yerde kapatmasıdır. Uzun uzun düşünmek ya da metinleri satır satır incelemek gerekmez; fark otomatik olarak vurgulanır. Buradan ilk farkın The Matrix filmiyle başladığı anlaşılır. The Matrix normal bir filmdir; demek ki normal filmin ücret hesabında bir sorun vardır. `Movie.getCharge`'daki normal film kısmına gidilir, 2 yerine 3 yazıldığı görülüp düzeltilir. Test yeniden çalıştırılınca yeşil çubuk geri gelir.

Değerler (ara adım eklendi): hatalı kodda normal film 3.0 olunca toplam $3.0 + 1.5 + 3.0 = 7.5$ olur; beklenen $2.0 + 1.5 + 3.0 = 6.5$'tir.

### 15.3 TestMovie

`TestMovie` sınıfı (ekrandan, 02:30:00):

```java
package unitTestingByFowler;

import static org.junit.Assert.assertNotEquals;

public class TestMovie extends TestCase {
    private Movie matrix, monster, surrogate, terminator;
    protected void setUp() {
        matrix = new Movie("The Matrix",Movie.REGULAR);
        monster = new Movie("Monsters, Inc.",Movie.CHILDRENS);
        surrogate = new Movie("Surrogates", Movie.NEW_RELEASE);
        terminator = new Movie("Terminator Salvation",Movie.NEW_RELEASE);
    }
    public void testMovieTypes() {
        assertEquals(surrogate.getPriceCode(),terminator.getPriceCode());
        assertNotEquals(monster.getPriceCode(), matrix.getPriceCode());
        assertTrue(matrix.getPriceCode()!=surrogate.getPriceCode());
        assertFalse(monster.getPriceCode()==terminator.getPriceCode());
    }
}
```

<!-- BELİRSİZ: Karede import satırı katlanmış görünüyor (3. satırda "+" işareti); TestCase importu bu katlanmış bloğun içinde olabilir. -->

"Movie basit bir sınıf, bunun neyi test edilir?" denebilir; kira işlemlerinde zaten test edildi de denebilir. Ama burada farklı türden filmlerin gerçekten farklı, aynı türden filmlerin gerçekten aynı ele alınıp alınmadığı sınanıyor. `setUp` içinde dört film oluşturulur: biri normal, biri çocuk, ikisi yeni film. İki yeni filmin fiyat kodu eşit olmalıdır; çocuk filmi ile normal filmin fiyat kodu farklı olmalıdır. Aynı şey `assertTrue` ve `assertFalse` ile farklı ifadelerle de sınanmıştır.

Normalde bir test metodunda tek bir assert kullanılır, ama bir test metodunda birden fazla assert de kullanılabilir; burada bu da gösterilmiş oldu. Çalıştırınca JUnit tek test gösterir, çünkü içinde dört assert olsa da tek test metodu vardır.

### 15.4 TestAll ile Test Takımı

Tek tıklamayla hem `TestCustomer`'ı hem `TestMovie`'yi içlerindeki bütün testlerle çalıştırmak için bir test takımı (suite) oluşturulur. Bunun için `TestAll` sınıfı vardır. Yazım biçimi şöyledir: belirli imzaya sahip statik bir `suite()` metodu kodlanır. İçinde bir `TestSuite` nesnesi oluşturulur ve kurucusunda bir ad verilir. Sonra hazırlanmış birim testi sınıfları, sınıf adına `.class` eklenerek takıma eklenir ve takım geri döndürülür.

<!-- BELİRSİZ: TestAll sınıfının kodu karelerde görünmüyor; yapı anlatımdan kuruldu. -->

`TestAll` JUnit testi olarak çalıştırılınca 6 test görünür: `TestCustomer`'dan 5, `TestMovie`'den 1. Hepsi çalışır ve yeşil çubuk çıkar.

## 16. Elle Test Etmenin Sakıncaları

Elle test etmek neden daha sıkıntılıdır? Bazı şeyleri kendimiz ayrıntılı incelememiz gerekir. Hoca, daha önce galeri ve araba örneğini yaparken bir ayrıntı yüzünden test senaryosunu yanlış yazdığını ve yanlış sonuçlar aldığını hatırlattı. Test kodu hazırlamak da, değerlendirmek de kolay değildir. Bunları olabildiğince destekleyen bir araç kullanılırsa iş az da olsa kolaylaşır ve o kadarlık kolaylık bile işe yarar.

Slayttaki özet (ekrandan, 02:35:00):

- Elle test etmenin sakıncaları:
  - Test kodu, incelemesi zor, aşırı uzun tek bir fonksiyondur; neyi test ettiğimizi unutabiliriz.
  - Uzun ve ayrıntılı bir çıktı metninde "Problem" gibi bir string'i elle aramamız gerekebilir.
  - Şimdiye kadarki hata durumlarımız özellikle neyin ters gittiğini söylemiyordu. Beklenen doğru çıktıyı ve elde edilen çıktıyı yazdırabiliriz, ama aralarındaki farkları elle aramamız gerekir.
- Bu sorunlar otomatik test çalıştırma ve değerlendirme ile hafifletilebilir:
  - Test kodumuz daha modüler olur; test durumlarının iyi adlandırılması neyi test ettiğimizi unutmayı imkânsız kılar.
  - Bunun yerine bir yeşil çubuğumuz olur. Üstelik `assertEquals` iki parametresini karşılaştırır ve özellikle `String` örneklerinde aralarındaki ilk farkı vurgular.

Generic sınıflara bu dersin sonunda geçilmedi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:30:35): Tarife örneğinde bir müşteri çok uzun süredir abone ve ona indirim yapmak istiyorsunuz, ama aynı tarifedeki diğer müşterilere yapmak istemiyorsunuz. Bunu nasıl yaparsınız?

Hocanın verdiği yön: en iyi yer `Subscription` sınıfıdır. Oraya bir indirim oranı üye alanı eklenir ve ücret hesaplanırken tarifenin ücreti doğrudan değil, her zaman abonelik kaydı üzerinden kullanılır.

> **Çözüm (derste verilmedi):** `Tariff` enum'u değiştirilmez; indirim kişiye özgü olduğu için abonelikte tutulur:
>
> ```java
> public class Subscription {
>     private Tariff tariff;
>     private Date begin;
>     private double discountRate;      // 0.10 = %10 indirim
>     public Subscription(Tariff tariff) { this(tariff, 0.0); }
>     public Subscription(Tariff tariff, double discountRate) {
>         this.tariff = tariff;
>         this.discountRate = discountRate;
>         begin = new Date();
>     }
>     public double getFee() { return tariff.getFee() * (1 - discountRate); }
> }
> ```
>
> `NET4` (ücret 30) için indirimsiz abonelikte `getFee()` 30.0, %10 indirimli abonelikte 27.0 döndürür. Tarifenin ücreti değişirse iki abonelik de yeni ücretten hesaplanır, ama indirim yalnız ilgili müşteriye uygulanır. Kod Java'da çalıştırılarak denendi.

**Soru 2** (derste sözlü, 01:12:07): `Person` kurucusu adı parametre olarak alıp atıyor. Kurucuya verilen ad da çok kısa olabilir. Ne yapmalıyız? Denetim kodunu kurucuya da mı yazmalıyız?

Derste verilen cevap: Hayır. Kurucu içinden `setName` metodunu çağırmak yeterlidir. Ama `setName` `ImpossibleInfo` fırlatabildiği için kurucunun da `throws ImpossibleInfo` bildirmesi gerekir. Böylece kurucu, bütünlük denetimini atlatmanın bir yolu olmaz.

**Soru 3** (ekrandan, 00:45:00 ve 00:50:00): Bir `try` bloğunda istisna oluştuğunda ve oluşmadığında akış hangi bloklardan geçer? `try` içinde tanımlanan bir değişkene `finally` içinden erişilebilir mi?

Derste verilen cevap: İstisna oluşursa uygun `catch` bloğu, ardından `finally` çalışır; oluşmazsa `try` bloğu sonuna kadar çalışır, ardından yine `finally` çalışır ve kod devam eder. `try` ile `finally` bloklarının kapsamları farklı olduğu için `try` içinde tanımlanan geçici değişkenlere `finally` içinden erişilemez. Bu yüzden CAD örneğinde `graphics` ve `myFile` sınıfın üye alanı olarak tanımlanmış, `ImpossibleInfo` örneğinde `Scanner` `try`'dan önce oluşturulmuştur.

**Soru 4** (ekrandan, 02:30:00): `TestMovie.testMovieTypes` metodundaki dört assert'in her biri neyi sınar ve test sonucu ne olur?

Derste verilen cevap: `assertEquals` iki yeni filmin (`surrogate`, `terminator`) fiyat kodunun eşit olduğunu; `assertNotEquals` çocuk filmi ile normal filmin fiyat kodunun farklı olduğunu; `assertTrue` normal film ile yeni filmin kodlarının farklı olduğunu; `assertFalse` çocuk filmi ile yeni filmin kodlarının eşit olmadığını sınar. Kodlar `REGULAR = 0`, `NEW_RELEASE = 1`, `CHILDRENS = 2` olduğu için dördü de geçer; JUnit tek test metodu olduğu için bunu tek başarılı test olarak gösterir.

## Dersin Toparlaması

Bu derste Java'nın daha ileri özelliklerine geçildi. Önce enum türleri işlendi: enum, örnekleri yalnız önceden tanımlanmış değerler olabilen özel bir sınıftır; kurucusu private olmalı ve değer tanımları ilk satırda yer almalıdır. Tarife-abonelik-kişi örneğinde enum'a alan, getter ve setter eklenebildiği, bir enum değerinin durumunun değişmesinin onu kullanan herkesi etkilediği görüldü. Ardından istisna yönetimi anlatıldı: `Throwable` hiyerarşisi, denetlenen ve denetlenmeyen istisnalar, `try-catch`, `throws`, birden çok `catch`, kaynakları serbest bırakmak için her zaman çalışan `finally` ve `IOException`'dan kalıtım yapılarak yazılan `ImpossibleInfo` gibi kendi istisna sınıflarımız. Kurucunun da doğrulama denetiminden geçmesi gerektiği vurgulandı.

Son bölümde JUnit ile birim testine geçildi. JUnit 3'te `TestCase`'ten kalıtım, `setUp()` ve `testXxx()` metotları ile `Assert` metotları; JUnit 4'te `@Before`, `@Test` ve `@Test(expected=...)` annotation'ları öğrenildi. Fowler'ın film kiralama örneği üzerinde müşteri ve film testleri incelendi, kasıtlı bir hatanın kırmızı çubukla ve `assertEquals`'ın vurguladığı farkla nasıl bulunduğu gösterildi. Örnekteki `Vector` kullanımı ve `int` sabitleriyle tutulan film türleri, sonraki konular olan generic sınıflara ve daha iyi tasarıma (enum ya da kalıtım ve çok biçimlilik) bağlantı kurdu.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
